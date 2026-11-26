package persistencia;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import excepciones.MaterialNoDisponibleException;
import modelo.Prestamo;
import patron.Politicas;
import patron.factory.CreadoresPrestamo;
public class PrestamoJDBC implements PrestamoDAO {
    private Prestamo leer(ResultSet r)throws SQLException{
        String dev=r.getString("devolucion");
        return CreadoresPrestamo.seleccionar(r.getString("tipo")).crear(r.getInt("id"),r.getString("codigo"),r.getString("nombre"),r.getString("documento"),LocalDate.parse(r.getString("inicio")),LocalDate.parse(r.getString("limite")),dev==null?null:LocalDate.parse(dev),Politicas.seleccionar(r.getString("politica")),r.getDouble("valor"),r.getInt("componentes"),r.getInt("faltantes"));
        //damn
    }
    
    public List<Prestamo> listar()throws SQLException{
        return consultar("SELECT * FROM prestamos ORDER BY id",null);
    }
    private List<Prestamo> consultar(String sql,String fecha)
        throws SQLException{List<Prestamo> lista=new ArrayList<>();
        try(var c=Conexion.abrir();var s=c.prepareStatement(sql)){
            if(fecha!=null)s.setString(1,fecha);try(var r=s.executeQuery()){
                while(r.next())lista.add(leer(r));
            }   
        }
    return lista;
    }


    public List<Prestamo> vencidos(LocalDate f)throws SQLException{
        return consultar("SELECT * FROM prestamos WHERE devolucion IS NULL AND limite < ? ORDER BY limite",f.toString());
    }

    public Map<String,Double> multas()throws SQLException{Map<String,Double> m=new LinkedHashMap<>();
        for(String t:List.of("Libro","Portátil","Kit"))m.put(t,0.0);for(Prestamo p:consultar("SELECT * FROM prestamos WHERE devolucion IS NOT NULL",null))m.merge(p.getTipo(),p.calcularMultaFinal(),Double::sum);return m;
    }

    @Override
    public void guardar(Prestamo p) throws SQLException {
        DatosMaterial datos = new DatosMaterial(p);
        String sql = p.getId() == 0
                ? "INSERT INTO prestamos(tipo,codigo,nombre,documento,inicio,limite,devolucion,valor,componentes,faltantes,politica) VALUES(?,?,?,?,?,?,?,?,?,?,?)"
                : "UPDATE prestamos SET tipo=?,codigo=?,nombre=?,documento=?,inicio=?,limite=?,devolucion=?,valor=?,componentes=?,faltantes=?,politica=? WHERE id=?";
        try (var c = Conexion.abrir()) {
            try (var q = c.prepareStatement("SELECT id FROM prestamos WHERE codigo=? AND devolucion IS NULL AND id<>?")) {
                q.setString(1, p.getCodigo());
                q.setInt(2, p.getId());
                try (var r = q.executeQuery()) {
                    if (r.next()) {
                        throw new MaterialNoDisponibleException("Material con préstamo sin devolver");
                    }
                }
            }
            try (var s = c.prepareStatement(sql)) {
                s.setString(1, p.getTipo());
                s.setString(2, p.getCodigo());
                s.setString(3, p.getNombre());
                s.setString(4, p.getDocumento());
                s.setString(5, p.getInicio().toString());
                s.setString(6, p.getLimite().toString());
                s.setString(7, p.getDevolucion() == null ? null : p.getDevolucion().toString());
                s.setDouble(8, datos.getValor());
                s.setInt(9, datos.getComponentes());
                s.setInt(10, datos.getFaltantes());
                s.setString(11, p.getPolitica().getNombre());
                if (p.getId() != 0) s.setInt(12, p.getId());
                try {
                    s.executeUpdate();
                } catch (SQLException e) {
                    if (e.getErrorCode() == 1062) {
                        throw new MaterialNoDisponibleException("Material con préstamo sin devolver");
                    }
                    throw e;
                }
            }
        }
    }

        public void eliminar(int id)throws SQLException{
            try(var c=Conexion.abrir();var s=c.prepareStatement("DELETE FROM prestamos WHERE id=?")){
                s.setInt(1,id);s.executeUpdate();
            }
        }
}

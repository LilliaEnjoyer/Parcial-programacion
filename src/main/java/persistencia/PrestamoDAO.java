package persistencia; 
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import modelo.Prestamo;
public interface PrestamoDAO {
    List<Prestamo> listar() throws SQLException;
    void guardar(Prestamo p) throws SQLException; 
    void eliminar(int id) throws SQLException; 
    List<Prestamo> vencidos(LocalDate fecha) throws SQLException;
    Map<String,Double> multas() throws SQLException;
}

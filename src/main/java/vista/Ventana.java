package vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.time.LocalDate;
import java.util.List;
import modelo.*;
import patron.factory.CreadoresPrestamo;
import patron.*;
import persistencia.*;

public class Ventana extends JFrame {
    private final PrestamoDAO dao = new PrestamoJDBC();
    private final DefaultTableModel tablaModelo = new DefaultTableModel(
        new String[]{"ID", "Tipo", "Código", "Nombre", "Documento", "Préstamo", "Límite", "Devolución", "Política", "Seguro", "Multa base", "Multa final"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private List<Prestamo> registros = List.of();
    private int id = 0;

    public Ventana() {
        initComponents();
        setSize(1250, 650);
        setLocationRelativeTo(null);
        fechaConsulta.setText(LocalDate.now().toString());
        tabla.setModel(tablaModelo);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getSelectionModel().addListSelectionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (!e.getValueIsAdjusting() && fila >= 0 && fila < registros.size()) {
                cargar(registros.get(fila));
            }
        });
        tipo.addActionListener(e -> habilitar());
        btnLimpiar.addActionListener(e -> ejecutar(this::limpiar));
        btnGuardar.addActionListener(e -> ejecutar(this::guardar));
        btnEliminar.addActionListener(e -> ejecutar(this::eliminar));
        btnRecargar.addActionListener(e -> ejecutar(this::recargar));
        btnVencidos.addActionListener(e -> ejecutar(this::vencidos));
        btnMultas.addActionListener(e -> ejecutar(this::multas));
        limpiar();
        ejecutar(() -> { Conexion.iniciar(); recargar(); });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        panelNorte = new javax.swing.JPanel();
        formulario = new javax.swing.JPanel();
        etiqueta1 = new javax.swing.JLabel();
        tipo = new javax.swing.JComboBox<>();
        etiqueta2 = new javax.swing.JLabel();
        codigo = new javax.swing.JTextField();
        etiqueta3 = new javax.swing.JLabel();
        nombre = new javax.swing.JTextField();
        etiqueta4 = new javax.swing.JLabel();
        documento = new javax.swing.JTextField();
        etiqueta5 = new javax.swing.JLabel();
        inicio = new javax.swing.JTextField();
        etiqueta6 = new javax.swing.JLabel();
        limite = new javax.swing.JTextField();
        etiqueta7 = new javax.swing.JLabel();
        devolucion = new javax.swing.JTextField();
        etiqueta8 = new javax.swing.JLabel();
        valor = new javax.swing.JTextField();
        etiqueta9 = new javax.swing.JLabel();
        componentes = new javax.swing.JTextField();
        etiqueta10 = new javax.swing.JLabel();
        faltantes = new javax.swing.JTextField();
        etiqueta11 = new javax.swing.JLabel();
        politica = new javax.swing.JComboBox<>();
        acciones = new javax.swing.JPanel();
        btnLimpiar = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnRecargar = new javax.swing.JButton();
        scrollTabla = new javax.swing.JScrollPane();
        tabla = new javax.swing.JTable();
        panelSur = new javax.swing.JPanel();
        consultas = new javax.swing.JPanel();
        etiquetaFecha = new javax.swing.JLabel();
        fechaConsulta = new javax.swing.JTextField();
        btnVencidos = new javax.swing.JButton();
        btnMultas = new javax.swing.JButton();
        mensaje = new javax.swing.JLabel();
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("LabLibre — Préstamos de laboratorio");
        getContentPane().setLayout(new java.awt.BorderLayout(8, 8));
        formulario.setLayout(new java.awt.GridLayout(0, 4, 8, 6));
        etiqueta1.setText("Tipo");
        formulario.add(etiqueta1);
        tipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {"Libro", "Portátil", "Kit"}));
        formulario.add(tipo);
        etiqueta2.setText("Código");
        formulario.add(etiqueta2);
        formulario.add(codigo);
        etiqueta3.setText("Nombre del material");
        formulario.add(etiqueta3);
        formulario.add(nombre);
        etiqueta4.setText("Documento");
        formulario.add(etiqueta4);
        formulario.add(documento);
        etiqueta5.setText("Fecha préstamo (AAAA-MM-DD)");
        formulario.add(etiqueta5);
        formulario.add(inicio);
        etiqueta6.setText("Fecha límite (AAAA-MM-DD)");
        formulario.add(etiqueta6);
        formulario.add(limite);
        etiqueta7.setText("Devolución (opcional)");
        formulario.add(etiqueta7);
        formulario.add(devolucion);
        etiqueta8.setText("Valor comercial");
        formulario.add(etiqueta8);
        formulario.add(valor);
        etiqueta9.setText("Componentes");
        formulario.add(etiqueta9);
        formulario.add(componentes);
        etiqueta10.setText("Faltantes");
        formulario.add(etiqueta10);
        formulario.add(faltantes);
        etiqueta11.setText("Política de multa");
        formulario.add(etiqueta11);
        politica.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {"Normal", "Docente", "Semana de exámenes"}));
        formulario.add(politica);
        btnLimpiar.setText("Limpiar");
        acciones.add(btnLimpiar);
        btnGuardar.setText("Guardar / actualizar");
        acciones.add(btnGuardar);
        btnEliminar.setText("Eliminar");
        acciones.add(btnEliminar);
        btnRecargar.setText("Recargar");
        acciones.add(btnRecargar);
        panelNorte.setLayout(new java.awt.BorderLayout());
        panelNorte.add(formulario, java.awt.BorderLayout.CENTER);
        panelNorte.add(acciones, java.awt.BorderLayout.SOUTH);
        getContentPane().add(panelNorte, java.awt.BorderLayout.NORTH);
        tabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object[][] {},
            new String[] {"ID", "Tipo", "Código", "Nombre", "Documento", "Préstamo", "Límite", "Devolución", "Política", "Seguro", "Multa base", "Multa final"}
        ) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        });
        scrollTabla.setViewportView(tabla);
        getContentPane().add(scrollTabla, java.awt.BorderLayout.CENTER);
        etiquetaFecha.setText("Fecha de consulta:");
        consultas.add(etiquetaFecha);
        fechaConsulta.setColumns(10);
        consultas.add(fechaConsulta);
        btnVencidos.setText("Préstamos vencidos");
        consultas.add(btnVencidos);
        btnMultas.setText("Multas por tipo");
        consultas.add(btnMultas);
        mensaje.setText("Listo");
        panelSur.setLayout(new java.awt.BorderLayout());
        panelSur.add(consultas, java.awt.BorderLayout.NORTH);
        panelSur.add(mensaje, java.awt.BorderLayout.SOUTH);
        getContentPane().add(panelSur, java.awt.BorderLayout.SOUTH);
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private interface Accion { void hacer() throws Exception; }

    private void ejecutar(Accion a) {
        try {
            a.hacer();
            mensaje.setText("Operación realizada");
        } catch (Exception e) {
            mensaje.setText("Error: " + e.getMessage());
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
 private void habilitar(){String t=(String)tipo.getSelectedItem();valor.setEnabled("Portátil".equals(t));componentes.setEnabled("Kit".equals(t));faltantes.setEnabled("Kit".equals(t));}
 private void limpiar(){id=0;tabla.clearSelection();tipo.setSelectedIndex(0);politica.setSelectedIndex(0);for(JTextField f:new JTextField[]{codigo,nombre,documento,limite,devolucion})f.setText("");inicio.setText(LocalDate.now().toString());valor.setText("0");componentes.setText("0");faltantes.setText("0");habilitar();}
 private void cargar(Prestamo p){DatosMaterial datos=new DatosMaterial(p);id=p.getId();tipo.setSelectedItem(p.getTipo());codigo.setText(p.getCodigo());nombre.setText(p.getNombre());documento.setText(p.getDocumento());inicio.setText(p.getInicio().toString());limite.setText(p.getLimite().toString());devolucion.setText(p.getDevolucion()==null?"":p.getDevolucion().toString());valor.setText(Double.toString(datos.getValor()));componentes.setText(Integer.toString(datos.getComponentes()));faltantes.setText(Integer.toString(datos.getFaltantes()));politica.setSelectedItem(p.getPolitica().getNombre());habilitar();}
 private LocalDate fecha(JTextField f){return LocalDate.parse(f.getText().trim());} private void guardar()throws Exception{Prestamo p=CreadoresPrestamo.seleccionar((String)tipo.getSelectedItem()).crear(id,codigo.getText(),nombre.getText(),documento.getText(),fecha(inicio),fecha(limite),devolucion.getText().isBlank()?null:fecha(devolucion),Politicas.seleccionar((String)politica.getSelectedItem()),valor.isEnabled()?Double.parseDouble(valor.getText()):0,componentes.isEnabled()?Integer.parseInt(componentes.getText()):0,faltantes.isEnabled()?Integer.parseInt(faltantes.getText()):0);dao.guardar(p);recargar();limpiar();}
 private void recargar()throws Exception{List<Prestamo> nuevos=dao.listar();tabla.clearSelection();id=0;tablaModelo.setRowCount(0);registros=nuevos;for(Prestamo p:registros)tablaModelo.addRow(new Object[]{p.getId(),p.getTipo(),p.getCodigo(),p.getNombre(),p.getDocumento(),p.getInicio(),p.getLimite(),p.getDevolucion(),p.getPolitica().getNombre(),Seguros.calcular(p),p.calcularMultaBase(),p.calcularMultaFinal()});}
 private void eliminar()throws Exception{if(id==0)throw new IllegalArgumentException("Seleccione un préstamo");if(JOptionPane.showConfirmDialog(this,"¿Eliminar el préstamo?","Confirmar",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION){dao.eliminar(id);recargar();limpiar();}}
 private void vencidos()throws Exception{LocalDate f=fecha(fechaConsulta);StringBuilder s=new StringBuilder();for(Prestamo p:dao.vencidos(f))s.append(p.getCodigo()).append(" | ").append(p.getTipo()).append(" | ").append(p.calcularRetraso(f)).append(" días\n");mostrar("Vencidos",s.toString());}
 private void multas()throws Exception{StringBuilder s=new StringBuilder();dao.multas().forEach((t,m)->s.append(t).append(": $").append(m).append('\n'));mostrar("Multas cobradas",s.toString());}
 private void mostrar(String titulo,String contenido){JTextArea a=new JTextArea(contenido.isBlank()?"Sin registros":contenido,10,45);a.setEditable(false);JOptionPane.showMessageDialog(this,new JScrollPane(a),titulo,JOptionPane.INFORMATION_MESSAGE);}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel panelNorte;
    private javax.swing.JPanel formulario;
    private javax.swing.JLabel etiqueta1;
    private javax.swing.JComboBox<String> tipo;
    private javax.swing.JLabel etiqueta2;
    private javax.swing.JTextField codigo;
    private javax.swing.JLabel etiqueta3;
    private javax.swing.JTextField nombre;
    private javax.swing.JLabel etiqueta4;
    private javax.swing.JTextField documento;
    private javax.swing.JLabel etiqueta5;
    private javax.swing.JTextField inicio;
    private javax.swing.JLabel etiqueta6;
    private javax.swing.JTextField limite;
    private javax.swing.JLabel etiqueta7;
    private javax.swing.JTextField devolucion;
    private javax.swing.JLabel etiqueta8;
    private javax.swing.JTextField valor;
    private javax.swing.JLabel etiqueta9;
    private javax.swing.JTextField componentes;
    private javax.swing.JLabel etiqueta10;
    private javax.swing.JTextField faltantes;
    private javax.swing.JLabel etiqueta11;
    private javax.swing.JComboBox<String> politica;
    private javax.swing.JPanel acciones;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnRecargar;
    private javax.swing.JScrollPane scrollTabla;
    private javax.swing.JTable tabla;
    private javax.swing.JPanel panelSur;
    private javax.swing.JPanel consultas;
    private javax.swing.JLabel etiquetaFecha;
    private javax.swing.JTextField fechaConsulta;
    private javax.swing.JButton btnVencidos;
    private javax.swing.JButton btnMultas;
    private javax.swing.JLabel mensaje;
    // End of variables declaration//GEN-END:variables
}

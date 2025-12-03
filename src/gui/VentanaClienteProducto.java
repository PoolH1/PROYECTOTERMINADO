package gui;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import Arreglo.*;
import Clase.*;

public class VentanaClienteProducto extends JFrame implements ActionListener, MouseListener {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    
    // Componentes principales
    private JComboBox<String> cboCliente, cboProducto;
    private JTextField txtCantidadComprada;
    private JCheckBox chkFavorito;
    private JButton btnAgregar, btnEliminar, btnRefrescar, btnMarcarFavorito;
    
    // Tablas
    private JTable tbRelaciones, tbProductosCliente, tbClientesProducto;
    private JScrollPane scrollRelaciones, scrollProductos, scrollClientes;
    
    // Labels de contadores
    private JLabel lblTotalRelaciones, lblProductosCliente, lblClientesProducto;
    
    // Arreglos
    private ArrayClienteProducto acp;
    private ArrayCliente ac;
    private ArrayProducto ap;

    public VentanaClienteProducto() {
        setTitle("Gestión de Historial Cliente-Producto");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 1100, 750);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        // Inicializar arreglos
        acp = new ArrayClienteProducto();
        ac = new ArrayCliente();
        ap = new ArrayProducto();

        // ===== PANEL SUPERIOR: FORMULARIO =====
        JPanel panelFormulario = new JPanel();
        panelFormulario.setBorder(new TitledBorder("Registrar Compra de Cliente"));
        panelFormulario.setBounds(10, 10, 1070, 180);
        panelFormulario.setLayout(null);
        contentPane.add(panelFormulario);

        // Cliente
        JLabel lblCliente = new JLabel("Cliente:");
        lblCliente.setFont(new Font("Arial", Font.BOLD, 12));
        lblCliente.setBounds(20, 30, 80, 25);
        panelFormulario.add(lblCliente);

        cboCliente = new JComboBox<>();
        cboCliente.setBounds(110, 30, 350, 25);
        cboCliente.addActionListener(this);
        panelFormulario.add(cboCliente);

        JButton btnRefrescarCli = new JButton("↻");
        btnRefrescarCli.setBounds(465, 30, 45, 25);
        btnRefrescarCli.addActionListener(e -> cargarClientes());
        panelFormulario.add(btnRefrescarCli);

        lblProductosCliente = new JLabel("Productos comprados: 0");
        lblProductosCliente.setForeground(Color.BLUE);
        lblProductosCliente.setFont(new Font("Arial", Font.BOLD, 11));
        lblProductosCliente.setBounds(520, 30, 200, 25);
        panelFormulario.add(lblProductosCliente);

        JButton btnVerFavoritos = new JButton("Ver Favoritos ★");
        btnVerFavoritos.setBounds(730, 30, 140, 25);
        btnVerFavoritos.setBackground(new Color(255, 215, 0));
        btnVerFavoritos.addActionListener(e -> verFavoritos());
        panelFormulario.add(btnVerFavoritos);

        // Producto
        JLabel lblProducto = new JLabel("Producto:");
        lblProducto.setFont(new Font("Arial", Font.BOLD, 12));
        lblProducto.setBounds(20, 65, 80, 25);
        panelFormulario.add(lblProducto);

        cboProducto = new JComboBox<>();
        cboProducto.setBounds(110, 65, 350, 25);
        cboProducto.addActionListener(this);
        panelFormulario.add(cboProducto);

        JButton btnRefrescarProd = new JButton("↻");
        btnRefrescarProd.setBounds(465, 65, 45, 25);
        btnRefrescarProd.addActionListener(e -> cargarProductos());
        panelFormulario.add(btnRefrescarProd);

        lblClientesProducto = new JLabel("Clientes que lo compraron: 0");
        lblClientesProducto.setForeground(Color.BLUE);
        lblClientesProducto.setFont(new Font("Arial", Font.BOLD, 11));
        lblClientesProducto.setBounds(520, 65, 250, 25);
        panelFormulario.add(lblClientesProducto);

        // Cantidad comprada
        JLabel lblCantidad = new JLabel("Cantidad:");
        lblCantidad.setFont(new Font("Arial", Font.BOLD, 12));
        lblCantidad.setBounds(20, 100, 80, 25);
        panelFormulario.add(lblCantidad);

        txtCantidadComprada = new JTextField("1");
        txtCantidadComprada.setBounds(110, 100, 80, 25);
        panelFormulario.add(txtCantidadComprada);

        // Checkbox Favorito
        chkFavorito = new JCheckBox("Marcar como Favorito ★");
        chkFavorito.setFont(new Font("Arial", Font.BOLD, 11));
        chkFavorito.setBounds(210, 100, 180, 25);
        panelFormulario.add(chkFavorito);

        // Botones
        btnAgregar = new JButton("Registrar Compra");
        btnAgregar.setBackground(new Color(46, 204, 113));
        btnAgregar.setForeground(Color.BLACK);
        btnAgregar.setFont(new Font("Arial", Font.BOLD, 12));
        btnAgregar.setBounds(20, 140, 160, 30);
        btnAgregar.addActionListener(this);
        panelFormulario.add(btnAgregar);

        btnEliminar = new JButton("Eliminar Registro");
        btnEliminar.setBackground(new Color(231, 76, 60));
        btnEliminar.setForeground(Color.BLACK);
        btnEliminar.setFont(new Font("Arial", Font.BOLD, 12));
        btnEliminar.setBounds(190, 140, 160, 30);
        btnEliminar.addActionListener(this);
        panelFormulario.add(btnEliminar);

        btnMarcarFavorito = new JButton("Cambiar Favorito");
        btnMarcarFavorito.setBackground(new Color(241, 196, 15));
        btnMarcarFavorito.setForeground(Color.BLACK);
        btnMarcarFavorito.setFont(new Font("Arial", Font.BOLD, 12));
        btnMarcarFavorito.setBounds(360, 140, 160, 30);
        btnMarcarFavorito.addActionListener(this);
        panelFormulario.add(btnMarcarFavorito);

        btnRefrescar = new JButton("Refrescar Todo");
        btnRefrescar.setBackground(new Color(52, 152, 219));
        btnRefrescar.setForeground(Color.BLACK);
        btnRefrescar.setFont(new Font("Arial", Font.BOLD, 12));
        btnRefrescar.setBounds(530, 140, 150, 30);
        btnRefrescar.addActionListener(this);
        panelFormulario.add(btnRefrescar);

        // ===== PANEL CENTRAL: TODAS LAS RELACIONES =====
        JPanel panelRelaciones = new JPanel();
        panelRelaciones.setBorder(new TitledBorder("Historial de Compras Cliente-Producto"));
        panelRelaciones.setBounds(10, 200, 700, 500);
        panelRelaciones.setLayout(new BorderLayout());
        contentPane.add(panelRelaciones);

        lblTotalRelaciones = new JLabel("Total de registros: 0");
        lblTotalRelaciones.setFont(new Font("Arial", Font.BOLD, 12));
        lblTotalRelaciones.setForeground(Color.BLUE);
        panelRelaciones.add(lblTotalRelaciones, BorderLayout.NORTH);

        tbRelaciones = new JTable();
        tbRelaciones.addMouseListener(this);
        scrollRelaciones = new JScrollPane(tbRelaciones);
        panelRelaciones.add(scrollRelaciones, BorderLayout.CENTER);

        // ===== PANEL DERECHO SUPERIOR: PRODUCTOS DEL CLIENTE =====
        JPanel panelProductos = new JPanel();
        panelProductos.setBorder(new TitledBorder("Productos del Cliente Seleccionado"));
        panelProductos.setBounds(720, 200, 360, 245);
        panelProductos.setLayout(new BorderLayout());
        contentPane.add(panelProductos);

        tbProductosCliente = new JTable();
        scrollProductos = new JScrollPane(tbProductosCliente);
        panelProductos.add(scrollProductos, BorderLayout.CENTER);

        // ===== PANEL DERECHO INFERIOR: CLIENTES DEL PRODUCTO =====
        JPanel panelClientes = new JPanel();
        panelClientes.setBorder(new TitledBorder("Clientes del Producto Seleccionado"));
        panelClientes.setBounds(720, 455, 360, 245);
        panelClientes.setLayout(new BorderLayout());
        contentPane.add(panelClientes);

        tbClientesProducto = new JTable();
        scrollClientes = new JScrollPane(tbClientesProducto);
        panelClientes.add(scrollClientes, BorderLayout.CENTER);

        // Cargar datos iniciales
        cargarClientes();
        cargarProductos();
        listarTodasRelaciones();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnAgregar) {
            registrarCompra();
        } else if (e.getSource() == btnEliminar) {
            eliminarRegistro();
        } else if (e.getSource() == btnMarcarFavorito) {
            cambiarFavorito();
        } else if (e.getSource() == btnRefrescar) {
            refrescarTodo();
        } else if (e.getSource() == cboCliente) {
            actualizarProductosCliente();
        } else if (e.getSource() == cboProducto) {
            actualizarClientesProducto();
        }
    }

    private void cargarClientes() {
        cboCliente.removeAllItems();
        cboCliente.addItem("-- Seleccione un cliente --");
        
        ArrayList<Cliente> clientes = ac.listarClientes();
        for (Cliente cli : clientes) {
            cboCliente.addItem(cli.getCodCliente() + " - " + cli.getNombreCompleto());
        }
    }

    private void cargarProductos() {
        cboProducto.removeAllItems();
        cboProducto.addItem("-- Seleccione un producto --");
        
        ArrayList<Producto> productos = ap.listarProductos();
        for (Producto prod : productos) {
            cboProducto.addItem(prod.getCodProd() + " - " + prod.getNombre());
        }
    }

    private void actualizarProductosCliente() {
        String seleccion = (String) cboCliente.getSelectedItem();
        if (seleccion != null && !seleccion.startsWith("--")) {
            String codCliente = seleccion.split(" - ")[0];
            
            // Contar productos
            int total = acp.contarProductosPorCliente(codCliente);
            lblProductosCliente.setText("Productos comprados: " + total);
            
            // Listar productos en tabla
            ArrayList<Producto> productos = acp.listarProductosDeCliente(codCliente);
            DefaultTableModel modelo = new DefaultTableModel();
            modelo.addColumn("Código");
            modelo.addColumn("Producto");
            modelo.addColumn("Marca");
            modelo.addColumn("Precio");
            
            for (Producto p : productos) {
                modelo.addRow(new Object[]{
                    p.getCodProd(),
                    p.getNombre(),
                    p.getMarca(),
                    String.format("S/ %.2f", p.getPrecio())
                });
            }
            tbProductosCliente.setModel(modelo);
        } else {
            lblProductosCliente.setText("Productos comprados: 0");
            tbProductosCliente.setModel(new DefaultTableModel());
        }
    }

    private void actualizarClientesProducto() {
        String seleccion = (String) cboProducto.getSelectedItem();
        if (seleccion != null && !seleccion.startsWith("--")) {
            String codProducto = seleccion.split(" - ")[0];
            
            // Contar clientes
            int total = acp.contarClientesPorProducto(codProducto);
            lblClientesProducto.setText("Clientes que lo compraron: " + total);
            
            // Listar clientes en tabla
            ArrayList<Cliente> clientes = acp.listarClientesDeProducto(codProducto);
            DefaultTableModel modelo = new DefaultTableModel();
            modelo.addColumn("Código");
            modelo.addColumn("Cliente");
            modelo.addColumn("DNI");
            modelo.addColumn("Teléfono");
            
            for (Cliente c : clientes) {
                modelo.addRow(new Object[]{
                    c.getCodCliente(),
                    c.getNombreCompleto(),
                    c.getDni(),
                    c.getTelefono()
                });
            }
            tbClientesProducto.setModel(modelo);
        } else {
            lblClientesProducto.setText("Clientes que lo compraron: 0");
            tbClientesProducto.setModel(new DefaultTableModel());
        }
    }

    private void registrarCompra() {
        String selCli = (String) cboCliente.getSelectedItem();
        String selProd = (String) cboProducto.getSelectedItem();
        String cantidad = txtCantidadComprada.getText().trim();

        if (selCli == null || selCli.startsWith("--") || 
            selProd == null || selProd.startsWith("--") || cantidad.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos");
            return;
        }

        String codCliente = selCli.split(" - ")[0];
        String codProducto = selProd.split(" - ")[0];

        // Verificar si ya existe la relación
        if (acp.existeRelacion(codCliente, codProducto)) {
            int respuesta = JOptionPane.showConfirmDialog(this,
                "Este cliente ya tiene registrado este producto.\n¿Desea actualizar la cantidad comprada?",
                "Registro existente",
                JOptionPane.YES_NO_OPTION);
            
            if (respuesta == JOptionPane.YES_OPTION) {
                try {
                    int cant = Integer.parseInt(cantidad);
                    acp.actualizarTotalComprado(codCliente, codProducto, cant);
                    JOptionPane.showMessageDialog(this, "Cantidad actualizada correctamente");
                    refrescarTodo();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "La cantidad debe ser un número válido");
                }
            }
            return;
        }

        try {
            int cant = Integer.parseInt(cantidad);
            boolean esFavorito = chkFavorito.isSelected();
            
            ClienteProducto cp = new ClienteProducto(codCliente, codProducto, esFavorito, cant);
            acp.insertar(cp);
            JOptionPane.showMessageDialog(this, "Compra registrada correctamente");
            
            refrescarTodo();
            limpiar();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La cantidad debe ser un número válido");
        }
    }

    private void eliminarRegistro() {
        int fila = tbRelaciones.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un registro de la tabla");
            return;
        }

        String codCliente = (String) tbRelaciones.getValueAt(fila, 1);
        String codProducto = (String) tbRelaciones.getValueAt(fila, 3);

        int confirm = JOptionPane.showConfirmDialog(this,
            "¿Eliminar este registro?", "Confirmar", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            acp.eliminar(codCliente, codProducto);
            JOptionPane.showMessageDialog(this, "Registro eliminado correctamente");
            refrescarTodo();
        }
    }

    private void cambiarFavorito() {
        int fila = tbRelaciones.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un registro de la tabla");
            return;
        }

        String codCliente = (String) tbRelaciones.getValueAt(fila, 1);
        String codProducto = (String) tbRelaciones.getValueAt(fila, 3);
        String favActual = (String) tbRelaciones.getValueAt(fila, 5);
        
        boolean nuevoEstado = !favActual.contains("★");
        
        acp.marcarFavorito(codCliente, codProducto, nuevoEstado);
        JOptionPane.showMessageDialog(this, 
            nuevoEstado ? "Marcado como favorito ★" : "Desmarcado como favorito");
        refrescarTodo();
    }

    private void verFavoritos() {
        String selCli = (String) cboCliente.getSelectedItem();
        if (selCli == null || selCli.startsWith("--")) {
            JOptionPane.showMessageDialog(this, "Seleccione un cliente primero");
            return;
        }

        String codCliente = selCli.split(" - ")[0];
        ArrayList<Producto> favoritos = acp.listarProductosFavoritos(codCliente);
        
        if (favoritos.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Este cliente no tiene productos favoritos");
            return;
        }

        StringBuilder sb = new StringBuilder("Productos Favoritos ★:\n\n");
        for (Producto p : favoritos) {
            sb.append("• ").append(p.getNombre())
              .append(" - ").append(p.getMarca())
              .append(" (S/ ").append(String.format("%.2f", p.getPrecio())).append(")\n");
        }
        
        JOptionPane.showMessageDialog(this, sb.toString(), 
            "Productos Favoritos", JOptionPane.INFORMATION_MESSAGE);
    }

    private void listarTodasRelaciones() {
        ArrayList<ClienteProducto> lista = acp.listarTodasRelaciones();
        DefaultTableModel modelo = new DefaultTableModel();
        
        modelo.addColumn("ID");
        modelo.addColumn("Cód. Cliente");
        modelo.addColumn("Cliente");
        modelo.addColumn("Cód. Producto");
        modelo.addColumn("Producto");
        modelo.addColumn("Favorito");
        modelo.addColumn("Total Comprado");
        modelo.addColumn("Primera Compra");
        modelo.addColumn("Estado");

        for (ClienteProducto cp : lista) {
            modelo.addRow(new Object[]{
                cp.getIdRelacion(),
                cp.getCodCliente(),
                cp.getNombreCliente(),
                cp.getCodProducto(),
                cp.getNombreProducto(),
                cp.isProductoFavorito() ? "★ Sí" : "No",
                cp.getTotalComprado(),
                cp.getFechaPrimeraCompra(),
                cp.getEstado()
            });
        }
        
        tbRelaciones.setModel(modelo);
        lblTotalRelaciones.setText("Total de registros: " + lista.size());
    }

    private void refrescarTodo() {
        listarTodasRelaciones();
        actualizarProductosCliente();
        actualizarClientesProducto();
        cargarClientes();
        cargarProductos();
    }

    private void limpiar() {
        cboCliente.setSelectedIndex(0);
        cboProducto.setSelectedIndex(0);
        txtCantidadComprada.setText("1");
        chkFavorito.setSelected(false);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (e.getSource() == tbRelaciones) {
            int fila = tbRelaciones.getSelectedRow();
            String codCliente = (String) tbRelaciones.getValueAt(fila, 1);
            String nombreCliente = (String) tbRelaciones.getValueAt(fila, 2);
            String codProducto = (String) tbRelaciones.getValueAt(fila, 3);
            String nombreProducto = (String) tbRelaciones.getValueAt(fila, 4);
            String favorito = (String) tbRelaciones.getValueAt(fila, 5);
            
            cboCliente.setSelectedItem(codCliente + " - " + nombreCliente);
            cboProducto.setSelectedItem(codProducto + " - " + nombreProducto);
            txtCantidadComprada.setText(tbRelaciones.getValueAt(fila, 6).toString());
            chkFavorito.setSelected(favorito.contains("★"));
        }
    }

    public void mousePressed(MouseEvent e) {}
    public void mouseReleased(MouseEvent e) {}
    public void mouseEntered(MouseEvent e) {}
    public void mouseExited(MouseEvent e) {}

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                VentanaClienteProducto frame = new VentanaClienteProducto();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}
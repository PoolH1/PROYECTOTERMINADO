package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;
import java.util.regex.Pattern;

/**
 * Ventana de Login profesional para el sistema de gestión de ferretería
 * Incluye sistema de registro con validaciones completas
 * @author Sistema de Gestión
 * @version 2.0
 */
public class VentanaLogin extends JFrame implements ActionListener {
    
    private static final long serialVersionUID = 1L;
    
    // Componentes de Login
    private JTextField txtUsuarioLogin;
    private JPasswordField txtPasswordLogin;
    private JButton btnIngresar, btnRegistrar, btnRecuperarPassword;
    private JLabel lblTitulo, lblSubtitulo;
    
    // Base de datos simulada de usuarios
    private static HashMap<String, Usuario> usuarios = new HashMap<>();
    
    // Clase interna para almacenar información de usuario
    static class Usuario {
        String nombreCompleto;
        String email;
        String password;
        String cargo;
        
        Usuario(String nombreCompleto, String email, String password, String cargo) {
            this.nombreCompleto = nombreCompleto;
            this.email = email;
            this.password = password;
            this.cargo = cargo;
        }
    }
    
    // Usuario de prueba inicial
    static {
        usuarios.put("admin", new Usuario("Administrador", "admin@ferreteria.com", "admin123", "Administrador"));
        usuarios.put("vendedor1", new Usuario("Juan Pérez", "juan.perez@ferreteria.com", "vend123", "Vendedor"));
    }
    
    public VentanaLogin() {
        super("Sistema de Gestión - Ferretería");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(500, 600);
        setLayout(null);
        setLocationRelativeTo(null);
        setResizable(false);
        getContentPane().setBackground(new Color(245, 245, 250));
        
        crearInterfazLogin();
    }
    
    private void crearInterfazLogin() {
        // ===== PANEL SUPERIOR CON LOGO Y TÍTULO =====
        JPanel panelSuperior = new JPanel();
        panelSuperior.setBounds(0, 0, 500, 150);
        panelSuperior.setBackground(new Color(41, 128, 185));
        panelSuperior.setLayout(null);
        add(panelSuperior);
        
        // Icono/Logo (puedes reemplazar con una imagen)
        JLabel lblLogo = new JLabel("⚒");
        lblLogo.setFont(new Font("Segoe UI Emoji", Font.BOLD, 50));
        lblLogo.setForeground(Color.WHITE);
        lblLogo.setBounds(0, 20, 500, 60);
        lblLogo.setHorizontalAlignment(SwingConstants.CENTER);
        panelSuperior.add(lblLogo);
        
        lblTitulo = new JLabel("SISTEMA DE GESTIÓN");
        lblTitulo.setBounds(0, 85, 500, 30);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setForeground(Color.WHITE);
        panelSuperior.add(lblTitulo);
        
        lblSubtitulo = new JLabel("Ferretería Empresarial");
        lblSubtitulo.setBounds(0, 115, 500, 20);
        lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSubtitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblSubtitulo.setForeground(new Color(230, 240, 250));
        panelSuperior.add(lblSubtitulo);
        
        // ===== PANEL CENTRAL - FORMULARIO DE LOGIN =====
        JPanel panelFormulario = new JPanel();
        panelFormulario.setBounds(50, 180, 400, 280);
        panelFormulario.setBackground(Color.WHITE);
        panelFormulario.setLayout(null);
        panelFormulario.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
            BorderFactory.createEmptyBorder(20, 30, 20, 30)
        ));
        add(panelFormulario);
        
        // Título del formulario
        JLabel lblIniciarSesion = new JLabel("Iniciar Sesión");
        lblIniciarSesion.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblIniciarSesion.setForeground(new Color(52, 73, 94));
        lblIniciarSesion.setBounds(30, 20, 340, 30);
        lblIniciarSesion.setHorizontalAlignment(SwingConstants.CENTER);
        panelFormulario.add(lblIniciarSesion);
        
        // Usuario
        JLabel lblUsuario = new JLabel("Usuario o Email");
        lblUsuario.setBounds(30, 70, 340, 20);
        lblUsuario.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblUsuario.setForeground(new Color(100, 100, 100));
        panelFormulario.add(lblUsuario);
        
        txtUsuarioLogin = new JTextField();
        txtUsuarioLogin.setBounds(30, 92, 340, 38);
        txtUsuarioLogin.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtUsuarioLogin.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        panelFormulario.add(txtUsuarioLogin);
        
        // Contraseña
        JLabel lblPassword = new JLabel("Contraseña");
        lblPassword.setBounds(30, 140, 340, 20);
        lblPassword.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblPassword.setForeground(new Color(100, 100, 100));
        panelFormulario.add(lblPassword);
        
        txtPasswordLogin = new JPasswordField();
        txtPasswordLogin.setBounds(30, 162, 340, 38);
        txtPasswordLogin.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtPasswordLogin.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        panelFormulario.add(txtPasswordLogin);
        
        // Link recuperar contraseña
        btnRecuperarPassword = new JButton("¿Olvidó su contraseña?");
        btnRecuperarPassword.setBounds(210, 205, 160, 25);
        btnRecuperarPassword.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        btnRecuperarPassword.setForeground(new Color(41, 128, 185));
        btnRecuperarPassword.setBorderPainted(false);
        btnRecuperarPassword.setContentAreaFilled(false);
        btnRecuperarPassword.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnRecuperarPassword.addActionListener(this);
        panelFormulario.add(btnRecuperarPassword);
        
        // Botón Ingresar
        btnIngresar = new JButton("INGRESAR");
        btnIngresar.setBounds(30, 230, 340, 42);
        btnIngresar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnIngresar.setBackground(new Color(46, 204, 113));
        btnIngresar.setForeground(Color.WHITE);
        btnIngresar.setFocusPainted(false);
        btnIngresar.setBorderPainted(false);
        btnIngresar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnIngresar.addActionListener(this);
        panelFormulario.add(btnIngresar);
        
        // ===== PANEL INFERIOR - REGISTRO =====
        JPanel panelRegistro = new JPanel();
        panelRegistro.setBounds(50, 480, 400, 80);
        panelRegistro.setBackground(Color.WHITE);
        panelRegistro.setLayout(null);
        panelRegistro.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220), 1));
        add(panelRegistro);
        
        JLabel lblNoTieneCuenta = new JLabel("¿No tiene una cuenta?");
        lblNoTieneCuenta.setBounds(0, 15, 400, 25);
        lblNoTieneCuenta.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblNoTieneCuenta.setHorizontalAlignment(SwingConstants.CENTER);
        lblNoTieneCuenta.setForeground(new Color(100, 100, 100));
        panelRegistro.add(lblNoTieneCuenta);
        
        btnRegistrar = new JButton("CREAR CUENTA NUEVA");
        btnRegistrar.setBounds(100, 42, 200, 30);
        btnRegistrar.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnRegistrar.setBackground(new Color(52, 152, 219));
        btnRegistrar.setForeground(Color.WHITE);
        btnRegistrar.setFocusPainted(false);
        btnRegistrar.setBorderPainted(false);
        btnRegistrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnRegistrar.addActionListener(this);
        panelRegistro.add(btnRegistrar);
        
        // Enter para ingresar
        txtPasswordLogin.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    validarIngreso();
                }
            }
        });
        
        txtUsuarioLogin.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    txtPasswordLogin.requestFocus();
                }
            }
        });
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnIngresar) {
            validarIngreso();
        } else if (e.getSource() == btnRegistrar) {
            mostrarVentanaRegistro();
        } else if (e.getSource() == btnRecuperarPassword) {
            recuperarPassword();
        }
    }
    
    private void validarIngreso() {

        String usuarioOEmail = txtUsuarioLogin.getText().trim();
        String password = new String(txtPasswordLogin.getPassword());

        // Validar campos vacíos
        if (usuarioOEmail.isEmpty() || password.isEmpty()) {
            mostrarError("Por favor complete todos los campos");
            return;
        }

        // Buscar por usuario o email
        Usuario usuario = null;
        String nombreUsuario = null;

        for (String key : usuarios.keySet()) {
            Usuario u = usuarios.get(key);

            if (key.equalsIgnoreCase(usuarioOEmail) ||
                u.email.equalsIgnoreCase(usuarioOEmail)) {

                if (u.password.equals(password)) {
                    usuario = u;
                    nombreUsuario = key;
                    break;
                }
            }
        }

        if (usuario != null) {
            JOptionPane.showMessageDialog(this, 
                "¡Bienvenido, " + usuario.nombreCompleto + "!", 
                "Acceso exitoso", 
                JOptionPane.INFORMATION_MESSAGE);
            
            // Cerrar ventana de login
            this.dispose();
            
            // Abrir ventana principal
            SwingUtilities.invokeLater(() -> {
                VentanaPrincipal vp = new VentanaPrincipal();
                vp.setVisible(true);
            
            });
        } else {
            JOptionPane.showMessageDialog(this, 
                "Usuario/Email o contraseña incorrectos", 
                "Error de acceso", 
                JOptionPane.ERROR_MESSAGE);
            txtPasswordLogin.setText("");
            txtPasswordLogin.requestFocus(); }
        }
        
    
        
        
        
        
    private void mostrarVentanaRegistro() {
        JDialog dialogRegistro = new JDialog(this, "Registro de Nuevo Usuario", true);
        dialogRegistro.setSize(550, 650);
        dialogRegistro.setLayout(null);
        dialogRegistro.setLocationRelativeTo(this);
        dialogRegistro.setResizable(false);
        dialogRegistro.getContentPane().setBackground(new Color(245, 245, 250));
        
        // ===== PANEL SUPERIOR =====
        JPanel panelSuperior = new JPanel();
        panelSuperior.setBounds(0, 0, 550, 100);
        panelSuperior.setBackground(new Color(52, 152, 219));
        panelSuperior.setLayout(null);
        dialogRegistro.add(panelSuperior);
        
        JLabel lblTituloReg = new JLabel("Crear Nueva Cuenta");
        lblTituloReg.setBounds(0, 30, 550, 35);
        lblTituloReg.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTituloReg.setHorizontalAlignment(SwingConstants.CENTER);
        lblTituloReg.setForeground(Color.WHITE);
        panelSuperior.add(lblTituloReg);
        
        JLabel lblSubtituloReg = new JLabel("Complete el formulario para registrarse");
        lblSubtituloReg.setBounds(0, 65, 550, 20);
        lblSubtituloReg.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblSubtituloReg.setHorizontalAlignment(SwingConstants.CENTER);
        lblSubtituloReg.setForeground(new Color(230, 240, 250));
        panelSuperior.add(lblSubtituloReg);
        
        // ===== PANEL FORMULARIO =====
        JPanel panelFormulario = new JPanel();
        panelFormulario.setBounds(40, 130, 470, 420);
        panelFormulario.setBackground(Color.WHITE);
        panelFormulario.setLayout(null);
        panelFormulario.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        dialogRegistro.add(panelFormulario);
        
        int yPos = 20;
        
        // Nombre Completo
        JLabel lblNombre = new JLabel("Nombre Completo *");
        lblNombre.setBounds(20, yPos, 410, 20);
        lblNombre.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblNombre.setForeground(new Color(100, 100, 100));
        panelFormulario.add(lblNombre);
        
        JTextField txtNombre = new JTextField();
        txtNombre.setBounds(20, yPos + 22, 410, 35);
        txtNombre.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtNombre.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        panelFormulario.add(txtNombre);
        
        yPos += 67;
        
        // Email
        JLabel lblEmail = new JLabel("Correo Electrónico *");
        lblEmail.setBounds(20, yPos, 410, 20);
        lblEmail.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblEmail.setForeground(new Color(100, 100, 100));
        panelFormulario.add(lblEmail);
        
        JTextField txtEmail = new JTextField();
        txtEmail.setBounds(20, yPos + 22, 410, 35);
        txtEmail.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtEmail.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        panelFormulario.add(txtEmail);
        
        yPos += 67;
        
        // Usuario
        JLabel lblUsuario = new JLabel("Nombre de Usuario *");
        lblUsuario.setBounds(20, yPos, 410, 20);
        lblUsuario.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblUsuario.setForeground(new Color(100, 100, 100));
        panelFormulario.add(lblUsuario);
        
        JTextField txtUsuario = new JTextField();
        txtUsuario.setBounds(20, yPos + 22, 410, 35);
        txtUsuario.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtUsuario.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        panelFormulario.add(txtUsuario);
        
        yPos += 67;
        
        // Cargo
        JLabel lblCargo = new JLabel("Cargo / Puesto *");
        lblCargo.setBounds(20, yPos, 410, 20);
        lblCargo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblCargo.setForeground(new Color(100, 100, 100));
        panelFormulario.add(lblCargo);
        
        String[] cargos = {"Seleccione un cargo", "Administrador", "Gerente", "Vendedor", "Almacenero", "Contador"};
        JComboBox<String> cboCargo = new JComboBox<>(cargos);
        cboCargo.setBounds(20, yPos + 22, 410, 35);
        cboCargo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        panelFormulario.add(cboCargo);
        
        yPos += 67;
        
        // Contraseña
        JLabel lblPassword = new JLabel("Contraseña *");
        lblPassword.setBounds(20, yPos, 200, 20);
        lblPassword.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblPassword.setForeground(new Color(100, 100, 100));
        panelFormulario.add(lblPassword);
        
        JPasswordField txtPassword = new JPasswordField();
        txtPassword.setBounds(20, yPos + 22, 200, 35);
        txtPassword.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtPassword.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        panelFormulario.add(txtPassword);
        
        // Confirmar Contraseña
        JLabel lblConfirmar = new JLabel("Confirmar Contraseña *");
        lblConfirmar.setBounds(230, yPos, 200, 20);
        lblConfirmar.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblConfirmar.setForeground(new Color(100, 100, 100));
        panelFormulario.add(lblConfirmar);
        
        JPasswordField txtConfirmar = new JPasswordField();
        txtConfirmar.setBounds(230, yPos + 22, 200, 35);
        txtConfirmar.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtConfirmar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        panelFormulario.add(txtConfirmar);
        
        yPos += 67;
        
        // Nota de campos obligatorios
        JLabel lblObligatorio = new JLabel("* Campos obligatorios");
        lblObligatorio.setBounds(20, yPos, 410, 20);
        lblObligatorio.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        lblObligatorio.setForeground(new Color(150, 150, 150));
        panelFormulario.add(lblObligatorio);
        
        // ===== BOTONES =====
        JButton btnGuardar = new JButton("REGISTRAR CUENTA");
        btnGuardar.setBounds(160, 565, 230, 40);
        btnGuardar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnGuardar.setBackground(new Color(46, 204, 113));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFocusPainted(false);
        btnGuardar.setBorderPainted(false);
        btnGuardar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        dialogRegistro.add(btnGuardar);
        
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(200, 610, 150, 25);
        btnCancelar.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        btnCancelar.setForeground(new Color(52, 73, 94));
        btnCancelar.setBorderPainted(false);
        btnCancelar.setContentAreaFilled(false);
        btnCancelar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        dialogRegistro.add(btnCancelar);
        
        // Eventos
        btnGuardar.addActionListener(e -> {
            String nombre = txtNombre.getText().trim();
            String email = txtEmail.getText().trim();
            String usuario = txtUsuario.getText().trim();
            String cargo = (String) cboCargo.getSelectedItem();
            String password = new String(txtPassword.getPassword());
            String confirmar = new String(txtConfirmar.getPassword());
            
            // Validaciones
            if (nombre.isEmpty() || email.isEmpty() || usuario.isEmpty() || 
                cargo.equals("Seleccione un cargo") || password.isEmpty() || confirmar.isEmpty()) {
                mostrarError("Por favor complete todos los campos obligatorios");
                return;
            }
            
            if (nombre.length() < 3) {
                mostrarError("El nombre debe tener al menos 3 caracteres");
                return;
            }
            
            if (!validarEmail(email)) {
                mostrarError("Por favor ingrese un email válido\nEjemplo: usuario@empresa.com");
                return;
            }
            
            if (usuario.length() < 4) {
                mostrarError("El usuario debe tener al menos 4 caracteres");
                return;
            }
            
            if (!usuario.matches("[a-zA-Z0-9_]+")) {
                mostrarError("El usuario solo puede contener letras, números y guión bajo");
                return;
            }
            
            if (password.length() < 6) {
                mostrarError("La contraseña debe tener al menos 6 caracteres");
                return;
            }
            
            if (!password.equals(confirmar)) {
                mostrarError("Las contraseñas no coinciden");
                txtPassword.setText("");
                txtConfirmar.setText("");
                return;
            }
            
            if (usuarios.containsKey(usuario)) {
                mostrarError("El nombre de usuario ya está en uso\nPor favor elija otro");
                return;
            }
            
            // Verificar si el email ya está registrado
            for (Usuario u : usuarios.values()) {
                if (u.email.equalsIgnoreCase(email)) {
                    mostrarError("Este correo electrónico ya está registrado");
                    return;
                }
            }
            
            // Registrar usuario
            usuarios.put(usuario, new Usuario(nombre, email, password, cargo));
            mostrarExito("¡Cuenta creada exitosamente!\n\nYa puede iniciar sesión con:\nUsuario: " + usuario + "\nEmail: " + email);
            dialogRegistro.dispose();
        });
        
        btnCancelar.addActionListener(e -> dialogRegistro.dispose());
        
        dialogRegistro.setVisible(true);
    }
    
    private void recuperarPassword() {
        JDialog dialogRecuperar = new JDialog(this, "Recuperar Contraseña", true);
        dialogRecuperar.setSize(450, 300);
        dialogRecuperar.setLayout(null);
        dialogRecuperar.setLocationRelativeTo(this);
        dialogRecuperar.setResizable(false);
        dialogRecuperar.getContentPane().setBackground(Color.WHITE);
        
        JLabel lblTitulo = new JLabel("Recuperar Contraseña");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitulo.setBounds(0, 30, 450, 30);
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        dialogRecuperar.add(lblTitulo);
        
        JLabel lblInstruccion = new JLabel("<html><center>Ingrese su correo electrónico o nombre de usuario<br>para recuperar su contraseña</center></html>");
        lblInstruccion.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblInstruccion.setForeground(new Color(100, 100, 100));
        lblInstruccion.setBounds(50, 70, 350, 50);
        lblInstruccion.setHorizontalAlignment(SwingConstants.CENTER);
        dialogRecuperar.add(lblInstruccion);
        
        JTextField txtRecuperar = new JTextField();
        txtRecuperar.setBounds(75, 140, 300, 38);
        txtRecuperar.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtRecuperar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        dialogRecuperar.add(txtRecuperar);
        
        JButton btnRecuperar = new JButton("ENVIAR");
        btnRecuperar.setBounds(125, 200, 200, 38);
        btnRecuperar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnRecuperar.setBackground(new Color(52, 152, 219));
        btnRecuperar.setForeground(Color.WHITE);
        btnRecuperar.setFocusPainted(false);
        btnRecuperar.setBorderPainted(false);
        btnRecuperar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        dialogRecuperar.add(btnRecuperar);
        
        btnRecuperar.addActionListener(e -> {
            String input = txtRecuperar.getText().trim();
            if (input.isEmpty()) {
                mostrarError("Ingrese su usuario o email");
                return;
            }
            
            // Buscar usuario
            Usuario usuario = null;
            for (String key : usuarios.keySet()) {
                Usuario u = usuarios.get(key);
                if (key.equalsIgnoreCase(input) || u.email.equalsIgnoreCase(input)) {
                    usuario = u;
                    break;
                }
            }
            
            if (usuario != null) {
                mostrarExito("Instrucciones de recuperación enviadas a:\n" + usuario.email + 
                           "\n\n(Simulación - En producción se enviaría un email real)");
                dialogRecuperar.dispose();
            } else {
                mostrarError("No se encontró ninguna cuenta con ese usuario o email");
            }
        });
        
        dialogRecuperar.setVisible(true);
    }
    
    private boolean validarEmail(String email) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return Pattern.compile(emailRegex).matcher(email).matches();
    }
    
    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
    
    private void mostrarExito(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            VentanaLogin login = new VentanaLogin();
            login.setVisible(true);
        });
    }
}
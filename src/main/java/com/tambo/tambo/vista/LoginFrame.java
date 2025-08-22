package com.tambo.tambo.vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import com.tambo.tambo.modelo.Usuario;
import com.tambo.tambo.servicio.UsuarioServicio;
import com.tambo.tambo.util.ColorPalette;

public class LoginFrame extends JFrame {
    private JTextField txtEmail;
    private JPasswordField txtContrasena;
    private UsuarioServicio usuarioServicio;
    private JPanel leftPanel;
    private JPanel rightPanel;
    private JButton btnLogin;
    private JLabel forgotPasswordLabel;

    private static final Color PRIMARY_COLOR = ColorPalette.PRIMARY_PURPLE;
    private static final Color ACCENT_COLOR = ColorPalette.ACCENT_GOLD;
    private static final Color HOVER_COLOR = ColorPalette.HOVER_PURPLE;
    private static final Color BACKGROUND_COLOR = ColorPalette.CREAM_WHITE;

    public LoginFrame() {
        setTitle("Login - Sistema Tambo");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        usuarioServicio = new UsuarioServicio();
        
        initializeComponents();
        setupLayout();
        setupEventListeners();
    }

    private void initializeComponents() {
        leftPanel = createLeftPanel();
        rightPanel = createRightPanel();
    }

    private JPanel createLeftPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(PRIMARY_COLOR);
        panel.setLayout(new BorderLayout());
        panel.setPreferredSize(new Dimension(450, 600));

        JLabel backgroundImageLabel = loadBackgroundImage();
        panel.add(backgroundImageLabel, BorderLayout.CENTER);

        return panel;
    }

    private JLabel loadBackgroundImage() {
        String imagePath = "/com/tambo/tambo/img/Tambo.jpg";
        
        try {
            System.out.println("Intentando cargar imagen de fondo desde: " + imagePath);
            
            java.net.URL imageUrl = getClass().getResource(imagePath);
            if (imageUrl == null) {
                System.err.println("No se pudo encontrar la imagen en: " + imagePath);
                return createTextBackground();
            }
            
            System.out.println("URL de la imagen: " + imageUrl);
            
            ImageIcon icon = new ImageIcon(imageUrl);
            if (icon.getImageLoadStatus() != MediaTracker.COMPLETE) {
                System.err.println("Error al cargar la imagen: " + icon.getImageLoadStatus());
                return createTextBackground();
            }
            
            Image img = icon.getImage().getScaledInstance(450, 600, Image.SCALE_SMOOTH);
            JLabel backgroundLabel = new JLabel(new ImageIcon(img));
            backgroundLabel.setOpaque(false);
            return backgroundLabel;
            
        } catch (Exception e) {
            System.err.println("Error cargando imagen de fondo: " + e.getMessage());
            e.printStackTrace();
            return createTextBackground();
        }
    }

    private JLabel loadLogoImage() {
        String imagePath = "/com/tambo/tambo/img/Tambo.jpg";
        
        try {
            System.out.println("Intentando cargar imagen desde: " + imagePath);
            
            java.net.URL imageUrl = getClass().getResource(imagePath);
            if (imageUrl == null) {
                System.err.println("No se pudo encontrar la imagen en: " + imagePath);
                return createTextLogo();
            }
            
            System.out.println("URL de la imagen: " + imageUrl);
            
            ImageIcon icon = new ImageIcon(imageUrl);
            if (icon.getImageLoadStatus() != MediaTracker.COMPLETE) {
                System.err.println("Error al cargar la imagen: " + icon.getImageLoadStatus());
                return createTextLogo();
            }
            
            Image img = icon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
            return new JLabel(new ImageIcon(img));
            
        } catch (Exception e) {
            System.err.println("Error cargando imagen: " + e.getMessage());
            e.printStackTrace();
            return createTextLogo();
        }
    }

    private JLabel createTextBackground() {
        JLabel backgroundLabel = new JLabel();
        backgroundLabel.setBackground(PRIMARY_COLOR);
        backgroundLabel.setOpaque(true);
        return backgroundLabel;
    }

    private JLabel createTextLogo() {
        JLabel logoLabel = new JLabel("TAMBO");
        logoLabel.setFont(new Font("Arial", Font.BOLD, 48));
        logoLabel.setForeground(Color.WHITE);
        return logoLabel;
    }

    private JPanel createRightPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(BACKGROUND_COLOR);
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(60, 60, 60, 60));

        JLabel loginLabel = new JLabel("Iniciar Sesión");
        loginLabel.setFont(new Font("Arial", Font.BOLD, 32));
        loginLabel.setForeground(PRIMARY_COLOR);
        loginLabel.setHorizontalAlignment(SwingConstants.CENTER);
        loginLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 40, 0));

        JPanel formPanel = new JPanel();
        formPanel.setBackground(BACKGROUND_COLOR);
        formPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 0, 15, 0);
        gbc.anchor = GridBagConstraints.WEST;

        JLabel emailLabel = new JLabel("Correo Electrónico");
        emailLabel.setFont(new Font("Arial", Font.BOLD, 14));
        emailLabel.setForeground(PRIMARY_COLOR);
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(emailLabel, gbc);

        txtEmail = new JTextField(25);
        txtEmail.setFont(new Font("Arial", Font.PLAIN, 16));
        txtEmail.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(PRIMARY_COLOR, 2),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        gbc.gridx = 0; gbc.gridy = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(txtEmail, gbc);

        JLabel passwordLabel = new JLabel("Contraseña");
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 14));
        passwordLabel.setForeground(PRIMARY_COLOR);
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.fill = GridBagConstraints.NONE;
        formPanel.add(passwordLabel, gbc);

        txtContrasena = new JPasswordField(25);
        txtContrasena.setFont(new Font("Arial", Font.PLAIN, 16));
        txtContrasena.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(PRIMARY_COLOR, 2),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(txtContrasena, gbc);

        btnLogin = new JButton("INICIAR SESIÓN");
        btnLogin.setFont(new Font("Arial", Font.BOLD, 16));
        btnLogin.setBackground(ACCENT_COLOR);
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));
        btnLogin.setFocusPainted(false);
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        gbc.gridx = 0; gbc.gridy = 4;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(30, 0, 20, 0);
        formPanel.add(btnLogin, gbc);

        forgotPasswordLabel = new JLabel("¿Olvidaste tu usuario o contraseña?");
        forgotPasswordLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        forgotPasswordLabel.setForeground(PRIMARY_COLOR);
        forgotPasswordLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        forgotPasswordLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0; gbc.gridy = 5;
        gbc.insets = new Insets(10, 0, 0, 0);
        formPanel.add(forgotPasswordLabel, gbc);

        panel.add(loginLabel, BorderLayout.NORTH);
        panel.add(formPanel, BorderLayout.CENTER);

        return panel;
    }

    private void setupLayout() {
        setLayout(new BorderLayout());
        add(leftPanel, BorderLayout.WEST);
        add(rightPanel, BorderLayout.CENTER);
    }

    private void setupEventListeners() {
        btnLogin.addActionListener(e -> login());
        
        txtEmail.addActionListener(e -> txtContrasena.requestFocus());
        txtContrasena.addActionListener(e -> login());

        btnLogin.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btnLogin.setBackground(HOVER_COLOR);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btnLogin.setBackground(ACCENT_COLOR);
            }
        });

        forgotPasswordLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                JOptionPane.showMessageDialog(LoginFrame.this,
                    "Contacte al administrador del sistema para recuperar sus credenciales.",
                    "Recuperar Credenciales",
                    JOptionPane.INFORMATION_MESSAGE);
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                forgotPasswordLabel.setForeground(ACCENT_COLOR);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                forgotPasswordLabel.setForeground(PRIMARY_COLOR);
            }
        });
    }

    private void login() {
        String email = txtEmail.getText().trim();
        String contrasena = new String(txtContrasena.getPassword());

        if (email.isEmpty() || contrasena.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Por favor, complete todos los campos.",
                "Campos Vacíos",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        Usuario usuario = usuarioServicio.buscarPorEmail(email);
        if (usuario != null && usuario.getContrasena().equals(contrasena) && usuario.isActivo()) {
            this.dispose();
            new MainFrame(usuario).setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this,
                "Usuario o contraseña incorrectos o usuario inactivo.",
                "Error de Autenticación",
                JOptionPane.ERROR_MESSAGE);
            txtContrasena.setText("");
            txtContrasena.requestFocus();
        }
    }
} 
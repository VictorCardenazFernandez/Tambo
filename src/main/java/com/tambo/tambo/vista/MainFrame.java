package com.tambo.tambo.vista;

import com.tambo.tambo.modelo.Usuario;
import com.tambo.tambo.util.ColorPalette;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.IOException;

public class MainFrame extends JFrame {
    private JPanel sidebar;
    private JPanel contentArea;
    private JPanel headerPanel;
    private CardLayout cardLayout;
    private Usuario usuario;
    
    private static final Color SIDEBAR_COLOR = ColorPalette.PRIMARY_PURPLE;
    private static final Color HOVER_COLOR = ColorPalette.HOVER_PURPLE;
    private static final Color TEXT_COLOR = Color.WHITE;
    private static final int SIDEBAR_WIDTH = 250;

    public MainFrame(Usuario usuario) {
        this.usuario = usuario;
        initializeFrame();
        createSidebar();
        createHeader();
        createContentArea();
        setupLayout();
        loadInitialContent();
    }

    private void initializeFrame() {
        setTitle("Sistema Tambo - " + usuario.getNombre());
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(1000, 600));
    }

    private void createSidebar() {
        sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(SIDEBAR_WIDTH, getHeight()));
        sidebar.setBackground(SIDEBAR_COLOR);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        
        JPanel logoPanel = createLogoPanel();
        sidebar.add(logoPanel);
        
        sidebar.add(Box.createVerticalStrut(20));
        
        addSidebarButton("Productos por Vencer", "proximo a vencer.png", e -> showProductosPorVencer());
        addSidebarButton("Ventas", "venta.png", e -> showVentas());
        addSidebarButton("Descuentos", "descuento.png", e -> showDescuentos());
        addSidebarButton("Almacén", "building-warehouse.png", e -> showAlmacen());
        
        if (usuario.getTipoUsuario().equalsIgnoreCase("admin")) {
            addSidebarButton("Configuración", "Configuracion.png", e -> showConfiguracion());
        }
        
        sidebar.add(Box.createVerticalGlue());
        addSidebarButton("Cerrar Sesión", "salida.png", e -> cerrarSesion());
    }

    private JPanel createLogoPanel() {
        JPanel logoPanel = new JPanel();
        logoPanel.setBackground(SIDEBAR_COLOR);
        logoPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        logoPanel.setMaximumSize(new Dimension(SIDEBAR_WIDTH, 120));
        
        try {
            ImageIcon icon = new ImageIcon(getClass().getResource("/com/tambo/tambo/img/head tambo.png"));
            Image img = icon.getImage().getScaledInstance(200, 80, Image.SCALE_SMOOTH);
            JLabel logoLabel = new JLabel(new ImageIcon(img));
            logoPanel.add(logoLabel);
        } catch (Exception e) {
            System.err.println("Error cargando imagen del sidebar: " + e.getMessage());
            JLabel logoLabel = new JLabel("SISTEMA TAMBO");
            logoLabel.setFont(new Font("Arial", Font.BOLD, 24));
            logoLabel.setForeground(TEXT_COLOR);
            logoPanel.add(logoLabel);
        }
        
        return logoPanel;
    }

    private void addSidebarButton(String text, String iconName, java.awt.event.ActionListener action) {
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(SIDEBAR_COLOR);
        buttonPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 10));
        buttonPanel.setMaximumSize(new Dimension(SIDEBAR_WIDTH, 50));
        buttonPanel.setPreferredSize(new Dimension(SIDEBAR_WIDTH, 50));
        
        try {
            ImageIcon icon = new ImageIcon(getClass().getResource("/com/tambo/tambo/img/" + iconName));
            Image img = icon.getImage().getScaledInstance(24, 24, Image.SCALE_SMOOTH);
            JLabel iconLabel = new JLabel(new ImageIcon(img));
            iconLabel.setForeground(TEXT_COLOR);
            buttonPanel.add(iconLabel);
        } catch (Exception e) {
            JLabel iconLabel = new JLabel("•");
            iconLabel.setForeground(TEXT_COLOR);
            iconLabel.setFont(new Font("Arial", Font.BOLD, 16));
            buttonPanel.add(iconLabel);
        }
        
        JLabel textLabel = new JLabel(text);
        textLabel.setForeground(TEXT_COLOR);
        textLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        buttonPanel.add(textLabel);
        
        buttonPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                action.actionPerformed(null);
            }
            
            @Override
            public void mouseEntered(MouseEvent e) {
                buttonPanel.setBackground(HOVER_COLOR);
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                buttonPanel.setBackground(SIDEBAR_COLOR);
            }
        });
        
        sidebar.add(buttonPanel);
    }

    private void createHeader() {
        headerPanel = new JPanel();
        headerPanel.setPreferredSize(new Dimension(getWidth() - SIDEBAR_WIDTH, 80));
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setBackground(ColorPalette.PRIMARY_PURPLE);
        
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 0));
        rightPanel.setBackground(ColorPalette.PRIMARY_PURPLE);
        
        try {
            ImageIcon icon = new ImageIcon(getClass().getResource("/com/tambo/tambo/img/campana.png"));
            Image img = icon.getImage().getScaledInstance(24, 24, Image.SCALE_SMOOTH);
            JLabel historialLabel = new JLabel(new ImageIcon(img));
            historialLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
            historialLabel.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseClicked(java.awt.event.MouseEvent e) {
                    showHistorial();
                }
            });
            rightPanel.add(historialLabel);
        } catch (Exception e) {
            JLabel historialLabel = new JLabel("📋");
            historialLabel.setFont(new Font("Arial", Font.BOLD, 20));
            historialLabel.setForeground(Color.WHITE);
            historialLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
            historialLabel.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseClicked(java.awt.event.MouseEvent e) {
                    showHistorial();
                }
            });
            rightPanel.add(historialLabel);
        }
        
        JLabel userLabel = new JLabel("Usuario: " + usuario.getNombre());
        userLabel.setFont(new Font("Arial", Font.BOLD, 14));
        userLabel.setForeground(Color.WHITE);
        userLabel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        rightPanel.add(userLabel);
        
        headerPanel.add(rightPanel, BorderLayout.EAST);
    }

    private void createContentArea() {
        cardLayout = new CardLayout();
        contentArea = new JPanel(cardLayout);
        contentArea.setBackground(ColorPalette.CREAM_WHITE);
    }

    private void setupLayout() {
        setLayout(new BorderLayout());
        add(sidebar, BorderLayout.WEST);
        
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.add(headerPanel, BorderLayout.NORTH);
        rightPanel.add(contentArea, BorderLayout.CENTER);
        add(rightPanel, BorderLayout.CENTER);
    }

    private void loadInitialContent() {
        showProductosPorVencer();
    }

    private void showProductosPorVencer() {
        JPanel panel = new ProductosPorVencerPanel(usuario.getIdUsuario());
        contentArea.add(panel, "productos");
        cardLayout.show(contentArea, "productos");
    }

    private void showHistorial() {
        JPanel panel = new HistorialPanel(usuario.getIdUsuario());
        contentArea.add(panel, "historial");
        cardLayout.show(contentArea, "historial");
    }

    private void showVentas() {
        JPanel panel = new VentasPanel();
        contentArea.add(panel, "ventas");
        cardLayout.show(contentArea, "ventas");
    }

    private void showDescuentos() {
        JPanel panel = new DescuentosPanel();
        contentArea.add(panel, "descuentos");
        cardLayout.show(contentArea, "descuentos");
    }

    private void showAlmacen() {
        JPanel panel = new AlmacenPanel();
        contentArea.add(panel, "almacen");
        cardLayout.show(contentArea, "almacen");
    }



    private void showConfiguracion() {
        JPanel panel = new ConfiguracionPanel();
        contentArea.add(panel, "configuracion");
        cardLayout.show(contentArea, "configuracion");
    }

    private void cerrarSesion() {
        int confirm = JOptionPane.showConfirmDialog(this, 
            "¿Está seguro que desea cerrar sesión?", 
            "Confirmar cierre de sesión", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            dispose();
            new LoginFrame().setVisible(true);
        }
    }
} 
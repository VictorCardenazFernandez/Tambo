package com.tambo.tambo.vista;

import javax.swing.*;
import java.awt.*;
import com.tambo.tambo.util.ColorPalette;

public class SalidasPanel extends JPanel {
    
    public SalidasPanel() {
        initializePanel();
    }

    private void initializePanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setBackground(ColorPalette.CREAM_WHITE);

        JLabel tituloLabel = new JLabel("Gestión de Salidas");
        tituloLabel.setFont(new Font("Arial", Font.BOLD, 24));
        tituloLabel.setForeground(ColorPalette.PRIMARY_PURPLE);
        tituloLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        JPanel contentPanel = new JPanel(new GridBagLayout());
        contentPanel.setBackground(ColorPalette.CREAM_WHITE);
        
        JLabel mensajeLabel = new JLabel("Módulo de Salidas en Desarrollo");
        mensajeLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        mensajeLabel.setForeground(ColorPalette.PRIMARY_PURPLE);
        
        contentPanel.add(mensajeLabel);

        add(tituloLabel, BorderLayout.NORTH);
        add(contentPanel, BorderLayout.CENTER);
    }
} 
package views;

import javax.swing.*;
import java.awt.*;

public class AgregarFondos extends javax.swing.JFrame {

    public AgregarFondos() {
        initComponents();
        configurarVentana();
    }

    Font tituloCampos = new Font("Segoe UI", Font.BOLD, 15);
    Font textoInputs = new Font("Segoe UI", Font.PLAIN, 14);

    private void configurarVentana() {
        setTitle("Neo Jacket - Agregar Fondos");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        getContentPane().setLayout(null);

        // ==========================================
        // PANEL MENÚ LATERAL (Estructura Base)
        // ==========================================
        JPanel menu = new JPanel();
        menu.setBounds(0, 0, 220, 700);
        menu.setBackground(new Color(23, 35, 31)); 
        menu.setLayout(null);
        add(menu);

        JLabel lblLogo = new JLabel("NEO JACKET");
        lblLogo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblLogo.setForeground(Color.WHITE);
        lblLogo.setBounds(20, 30, 180, 25);
        menu.add(lblLogo);
        
        JLabel lblSubLogo = new JLabel("BANCA EN LÍNEA");
        lblSubLogo.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        lblSubLogo.setForeground(new Color(150, 150, 150));
        lblSubLogo.setBounds(20, 50, 180, 15);
        menu.add(lblSubLogo);

        // Botón Saldos (Activo)
        JButton btnSaldos = new JButton("Saldos");
        btnSaldos.setBounds(20, 120, 180, 50);
        btnSaldos.setBackground(new Color(254, 237, 142)); 
        btnSaldos.setForeground(new Color(23, 35, 31));    
        btnSaldos.setFocusPainted(false);
        btnSaldos.setBorder(BorderFactory.createEmptyBorder());
        btnSaldos.setFont(new Font("Segoe UI", Font.BOLD, 14));
        menu.add(btnSaldos);       

        String[] botonesMenu = {"Bancos conectados", "Transferencias", "Divisas", "Historial"};
        int yPos = 190;
        for (String textoBtn : botonesMenu) {
            JButton btn = new JButton(textoBtn);
            btn.setBounds(20, yPos, 180, 50);
            btn.setBackground(new Color(57, 74, 55)); 
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
            btn.setBorder(BorderFactory.createEmptyBorder());
            btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
            
            btn.addActionListener(e -> {
                new Dashboard().setVisible(true);
                dispose();
            });
            
            menu.add(btn);
            yPos += 70;
        }

        // ==========================================
        // PANEL PRINCIPAL
        // ==========================================
        JPanel contenido = new JPanel();
        contenido.setBounds(220, 0, 980, 700);
        contenido.setBackground(new Color(28, 41, 37)); 
        contenido.setLayout(null);
        add(contenido);

        // BARRA SUPERIOR DE PESTAÑAS (Agregar Fondos seleccionada en amarillo)
        JPanel barraSuperior = new JPanel();
        barraSuperior.setBounds(0, 0, 980, 50);
        barraSuperior.setBackground(new Color(47, 65, 50)); 
        barraSuperior.setLayout(null);
        contenido.add(barraSuperior);

        // Pestaña Activa
        JButton btnTab1 = new JButton("Agregar Fondos");
        btnTab1.setBounds(0, 0, 326, 50);
        btnTab1.setBackground(new Color(254, 237, 142)); // Amarillo exacto de selección
        btnTab1.setForeground(new Color(23, 35, 31));
        btnTab1.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnTab1.setFocusPainted(false);
        btnTab1.setBorder(BorderFactory.createEmptyBorder());
        barraSuperior.add(btnTab1);

        // Pestaña Inactiva 1
        JButton btnTab2 = crearBotonPestaña("Actualizar Saldos", 326);
        barraSuperior.add(btnTab2);

        // Pestaña Inactiva 2
        JButton btnTab3 = crearBotonPestaña("Consultar Saldos", 652);
        barraSuperior.add(btnTab3);

        // ==========================================
        // FORMULARIO CENTRAL (Tarjeta translúcida)
        // ==========================================
        PanelFormularioRedondeado panelForm = new PanelFormularioRedondeado();
        panelForm.setBounds(180, 90, 420, 480);
        panelForm.setLayout(null);
        contenido.add(panelForm);

        // 1. Selecciona tu banco
        JLabel lblBanco = new JLabel("Selecciona tu banco");
        lblBanco.setForeground(Color.WHITE);
        lblBanco.setFont(tituloCampos);
        lblBanco.setBounds(25, 20, 370, 25);
        panelForm.add(lblBanco);

        String[] opcionesBancos = {" -- Elige un banco disponible -- ", "Banco Industrial", "Banrural", "BAC Credomatic", "G&T Continental"};
        JComboBox<String> cbBancos = new JComboBox<>(opcionesBancos);
        cbBancos.setBounds(25, 50, 370, 45);
        cbBancos.setFont(textoInputs);
        cbBancos.setBackground(Color.WHITE);
        panelForm.add(cbBancos);

        // 2. Monto a ingresar
        JLabel lblMonto = new JLabel("Monto a ingresar");
        lblMonto.setForeground(Color.WHITE);
        lblMonto.setFont(tituloCampos);
        lblMonto.setBounds(25, 115, 370, 25);
        panelForm.add(lblMonto);

        JTextFieldRedondeado txtMonto = new JTextFieldRedondeado();
        txtMonto.setBounds(25, 145, 370, 45);
        txtMonto.setFont(textoInputs);
        panelForm.add(txtMonto);

        // 3. Número de tarjeta
        JLabel lblTarjeta = new JLabel("Número de tarjeta");
        lblTarjeta.setForeground(Color.WHITE);
        lblTarjeta.setFont(tituloCampos);
        lblTarjeta.setBounds(25, 210, 370, 25);
        panelForm.add(lblTarjeta);

        JTextFieldRedondeado txtTarjeta = new JTextFieldRedondeado();
        txtTarjeta.setBounds(25, 240, 370, 45);
        txtTarjeta.setFont(textoInputs);
        panelForm.add(txtTarjeta);

        // 4. Descripción
        JLabel lblDescripcion = new JLabel("Descripción");
        lblDescripcion.setForeground(Color.WHITE);
        lblDescripcion.setFont(tituloCampos);
        lblDescripcion.setBounds(25, 305, 370, 25);
        panelForm.add(lblDescripcion);

        JTextFieldRedondeado txtDescripcion = new JTextFieldRedondeado();
        txtDescripcion.setBounds(25, 335, 370, 55); // Un poco más alto para asemejarse al diseño
        txtDescripcion.setFont(textoInputs);
        panelForm.add(txtDescripcion);

        // ==========================================
        // BOTÓN GUARDAR (Esquina inferior derecha)
        // ==========================================
        JButton btnGuardar = new JButton("Guardar") {
            // Reutilizamos redondeado rápido para el botón
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btnGuardar.setBounds(660, 550, 200, 55);
        btnGuardar.setBackground(new Color(254, 237, 142)); // Amarillo exacto
        btnGuardar.setForeground(new Color(23, 35, 31));
        btnGuardar.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnGuardar.setFocusPainted(false);
        btnGuardar.setContentAreaFilled(false);
        btnGuardar.setBorderPainted(false);
        btnGuardar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btnGuardar.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "¡Fondos registrados con éxito!");
            // Aquí puedes agregar tu lógica para registrar los datos
        });
        
        contenido.add(btnGuardar);
    }

    // Método auxiliar para crear las pestañas inactivas
    private JButton crearBotonPestaña(String texto, int xPos) {
        JButton btn = new JButton(texto);
        btn.setBounds(xPos, 0, 326, 50);
        btn.setBackground(new Color(47, 65, 50));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder());
        btn.setContentAreaFilled(false);
        btn.setOpaque(true);
        
        btn.addActionListener(e -> {
            if (texto.equals("Actualizar Saldos") || texto.equals("Consultar Saldos")) {
                new Saldos().setVisible(true); // Regresa al menú principal de saldos
                dispose();
            }
        });
        return btn;
    }

    // Clase interna para construir el contenedor del formulario del diseño
    class PanelFormularioRedondeado extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // Fondo semitransparente verde botella oscuro
            g2.setColor(new Color(44, 59, 49, 160));
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 15, 15);

            // Borde muy sutil claro
            g2.setColor(new Color(100, 120, 105, 100));
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 15, 15);

            g2.dispose();
        }
    }

    // Clase interna para emular los inputs redondeados blancos impecables de la captura
    class JTextFieldRedondeado extends JTextField {
        public JTextFieldRedondeado() {
            setOpaque(false);
            setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15)); // Margen interno del texto
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(Color.WHITE);
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(AgregarFondos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AgregarFondos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AgregarFondos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AgregarFondos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        SwingUtilities.invokeLater(() -> {
            new AgregarFondos().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}

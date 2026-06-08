package views;

import javax.swing.*;
import java.awt.*;

public class ActualizarSaldos extends javax.swing.JFrame {

    public ActualizarSaldos() {
        initComponents();
        configurarVentana();
    }

    Font tituloCampos = new Font("Segoe UI", Font.BOLD, 15);
    Font textoInputs = new Font("Segoe UI", Font.PLAIN, 14);

    private void configurarVentana() {
        setTitle("Neo Jacket - Actualizar Saldos");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        getContentPane().setLayout(null);

        // ==========================================
        // PANEL MENÚ LATERAL (Mismo diseño base)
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

        // BARRA SUPERIOR DE PESTAÑAS (Actualizar Saldos seleccionada en amarillo)
        JPanel barraSuperior = new JPanel();
        barraSuperior.setBounds(0, 0, 980, 50);
        barraSuperior.setBackground(new Color(47, 65, 50)); 
        barraSuperior.setLayout(null);
        contenido.add(barraSuperior);

        // Pestaña Inactiva 1: Redirige a Agregar Fondos
        JButton btnTab1 = crearBotonPestaña("Agregar Fondos", 0);
        btnTab1.addActionListener(e -> {
            new AgregarFondos().setVisible(true);
            dispose();
        });
        barraSuperior.add(btnTab1);

        // Pestaña Activa: Actualizar Saldos
        JButton btnTab2 = new JButton("Actualizar Saldos");
        btnTab2.setBounds(326, 0, 326, 50);
        btnTab2.setBackground(new Color(254, 237, 142)); // Amarillo de selección
        btnTab2.setForeground(new Color(23, 35, 31));
        btnTab2.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnTab2.setFocusPainted(false);
        btnTab2.setBorder(BorderFactory.createEmptyBorder());
        barraSuperior.add(btnTab2);

        // Pestaña Inactiva 2: Volver al menú de Saldos general
        JButton btnTab3 = crearBotonPestaña("Consultar Saldos", 652);
        btnTab3.addActionListener(e -> {
            new Saldos().setVisible(true);
            dispose();
        });
        barraSuperior.add(btnTab3);

        // ==========================================
        // FORMULARIO CENTRAL (Caja translúcida extendida)
        // ==========================================
        PanelFormularioRedondeado panelForm = new PanelFormularioRedondeado();
        panelForm.setBounds(40, 90, 820, 480); // Ancho expandido a 820px para calzar el diseño
        panelForm.setLayout(null);
        contenido.add(panelForm);

        // 1. Selecciona tu banco
        JLabel lblBanco = new JLabel("Selecciona tu banco");
        lblBanco.setForeground(Color.WHITE);
        lblBanco.setFont(tituloCampos);
        lblBanco.setBounds(25, 20, 770, 25);
        panelForm.add(lblBanco);

        String[] opcionesBancos = {" -- Selecciona una entidad financiera -- ", "Banco Industrial", "Banrural", "BAC Credomatic", "G&T Continental"};
        JComboBox<String> cbBancos = new JComboBox<>(opcionesBancos);
        cbBancos.setBounds(25, 50, 770, 45);
        cbBancos.setFont(textoInputs);
        cbBancos.setBackground(Color.WHITE);
        panelForm.add(cbBancos);

        // 2. Saldo Disponible
        JLabel lblSaldoDisp = new JLabel("Saldo Disponible");
        lblSaldoDisp.setForeground(Color.WHITE);
        lblSaldoDisp.setFont(tituloCampos);
        lblSaldoDisp.setBounds(25, 115, 770, 25);
        panelForm.add(lblSaldoDisp);

        JTextFieldRedondeado txtSaldoDisp = new JTextFieldRedondeado();
        txtSaldoDisp.setBounds(25, 145, 770, 45);
        txtSaldoDisp.setFont(textoInputs);
        txtSaldoDisp.setEditable(false); // Por seguridad suele ser de solo lectura
        panelForm.add(txtSaldoDisp);

        // 3. Monto gastado (Lado Izquierdo)
        JLabel lblMontoGastado = new JLabel("Monto gastado");
        lblMontoGastado.setForeground(Color.WHITE);
        lblMontoGastado.setFont(tituloCampos);
        lblMontoGastado.setBounds(25, 210, 365, 25);
        panelForm.add(lblMontoGastado);

        JTextFieldRedondeado txtMontoGastado = new JTextFieldRedondeado();
        txtMontoGastado.setBounds(25, 240, 365, 45);
        txtMontoGastado.setFont(textoInputs);
        panelForm.add(txtMontoGastado);

        // 4. Nuevo saldo después del gasto (Lado Derecho)
        JLabel lblNuevoSaldo = new JLabel("Nuevo saldo después del gasto");
        lblNuevoSaldo.setForeground(Color.WHITE);
        lblNuevoSaldo.setFont(tituloCampos);
        lblNuevoSaldo.setBounds(430, 210, 365, 25);
        panelForm.add(lblNuevoSaldo);

        JTextFieldRedondeado txtNuevoSaldo = new JTextFieldRedondeado();
        txtNuevoSaldo.setBounds(430, 240, 365, 45);
        txtNuevoSaldo.setFont(textoInputs);
        panelForm.add(txtNuevoSaldo);

        // 5. Descripción (Abajo, ancho completo)
        JLabel lblDescripcion = new JLabel("Descripción");
        lblDescripcion.setForeground(Color.WHITE);
        lblDescripcion.setFont(tituloCampos);
        lblDescripcion.setBounds(25, 305, 770, 25);
        panelForm.add(lblDescripcion);

        JTextFieldRedondeado txtDescripcion = new JTextFieldRedondeado();
        txtDescripcion.setBounds(25, 335, 770, 55);
        txtDescripcion.setFont(textoInputs);
        panelForm.add(txtDescripcion);

        // ==========================================
        // BOTÓN GUARDAR (Esquina inferior derecha)
        // ==========================================
        JButton btnGuardar = new JButton("Guardar") {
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
        btnGuardar.setBounds(660, 580, 200, 55);
        btnGuardar.setBackground(new Color(254, 237, 142)); 
        btnGuardar.setForeground(new Color(23, 35, 31));
        btnGuardar.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnGuardar.setFocusPainted(false);
        btnGuardar.setContentAreaFilled(false);
        btnGuardar.setBorderPainted(false);
        btnGuardar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btnGuardar.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "¡Saldo actualizado correctamente!");
        });
        
        contenido.add(btnGuardar);
    }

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
        return btn;
    }

    class PanelFormularioRedondeado extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(44, 59, 49, 160));
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 15, 15);
            g2.setColor(new Color(100, 120, 105, 100));
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 15, 15);
            g2.dispose();
        }
    }

    class JTextFieldRedondeado extends JTextField {
        public JTextFieldRedondeado() {
            setOpaque(false);
            setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15)); 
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
            java.util.logging.Logger.getLogger(ActualizarSaldos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ActualizarSaldos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ActualizarSaldos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ActualizarSaldos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
            SwingUtilities.invokeLater(() -> {
            new ActualizarSaldos().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}

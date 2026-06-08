package views;

import javax.swing.*;
import java.awt.*;

public class Transferencias extends javax.swing.JFrame {

    public Transferencias() {
        initComponents();
        configurarVentana();
    }

    // Fuentes estables del proyecto Neo Jacket
    Font tituloSeccion = new Font("Segoe UI", Font.BOLD, 15);
    Font etiquetaCampos = new Font("Segoe UI", Font.PLAIN, 14);
    Font textoInputs = new Font("Segoe UI", Font.PLAIN, 14);

    private void configurarVentana() {
        setTitle("Neo Jacket - Transferencias");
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

        // Botón Saldos (Enlace a la de las tarjetas principales)
        JButton btnSaldos = new JButton("Saldos");
        btnSaldos.setBounds(20, 120, 180, 50);
        btnSaldos.setBackground(new Color(57, 74, 55)); 
        btnSaldos.setForeground(Color.WHITE);    
        btnSaldos.setFocusPainted(false);
        btnSaldos.setBorder(BorderFactory.createEmptyBorder());
        btnSaldos.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnSaldos.addActionListener(e -> { new Saldos().setVisible(true); dispose(); });
        menu.add(btnSaldos);       

        // Botón Bancos Conectados
        JButton btnBancos = new JButton("Bancos conectados");
        btnBancos.setBounds(20, 190, 180, 50);
        btnBancos.setBackground(new Color(57, 74, 55));
        btnBancos.setForeground(Color.WHITE);
        btnBancos.setFocusPainted(false);
        btnBancos.setBorder(BorderFactory.createEmptyBorder());
        btnBancos.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnBancos.addActionListener(e -> { new BancosConectados().setVisible(true); dispose(); });
        menu.add(btnBancos);

        // Botón Transferencias (¡ACTIVO EN AMARILLO!)
        JButton btnTransferencias = new JButton("Transferencias");
        btnTransferencias.setBounds(20, 260, 180, 50);
        btnTransferencias.setBackground(new Color(254, 237, 142)); 
        btnTransferencias.setForeground(new Color(23, 35, 31));
        btnTransferencias.setFocusPainted(false);
        btnTransferencias.setBorder(BorderFactory.createEmptyBorder());
        btnTransferencias.setFont(new Font("Segoe UI", Font.BOLD, 14));
        menu.add(btnTransferencias);

        // Botones restantes
        String[] restoMenu = {"Divisas", "Historial"};
        int yPos = 330;
        for (String textoBtn : restoMenu) {
            JButton btn = new JButton(textoBtn);
            btn.setBounds(20, yPos, 180, 50);
            btn.setBackground(new Color(57, 74, 55)); 
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
            btn.setBorder(BorderFactory.createEmptyBorder());
            btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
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

        // Variables de alineación para las 3 columnas internas de los bloques
        int colWidth = 230;
        int colHeight = 40;
        int xCol1 = 25, xCol2 = 275, xCol3 = 525;

        // ------------------------------------------
        // BLOQUE 1: BANCOS DE ORIGEN
        // ------------------------------------------
        PanelFormularioRedondeado pOrigen = new PanelFormularioRedondeado();
        pOrigen.setBounds(40, 35, 780, 145);
        pOrigen.setLayout(null);
        contenido.add(pOrigen);

        JLabel lblOrigenTit = new JLabel("Bancos de Origen");
        lblOrigenTit.setForeground(Color.WHITE);
        lblOrigenTit.setFont(tituloSeccion);
        lblOrigenTit.setBounds(25, 12, 300, 22);
        pOrigen.add(lblOrigenTit);

        // Fila de Etiquetas
        JLabel lblNumCuentaO = new JLabel("Número de Cuenta");
        lblNumCuentaO.setForeground(Color.WHITE);
        lblNumCuentaO.setFont(etiquetaCampos);
        lblNumCuentaO.setBounds(xCol1, 42, colWidth, 20);
        pOrigen.add(lblNumCuentaO);

        JLabel lblTipoCuentaO = new JLabel("Tipo de Cuenta");
        lblTipoCuentaO.setForeground(Color.WHITE);
        lblTipoCuentaO.setFont(etiquetaCampos);
        lblTipoCuentaO.setBounds(xCol2, 42, colWidth, 20);
        pOrigen.add(lblTipoCuentaO);

        JLabel lblSelBancoO = new JLabel("Seleccione su Banco");
        lblSelBancoO.setForeground(Color.WHITE);
        lblSelBancoO.setFont(etiquetaCampos);
        lblSelBancoO.setBounds(xCol3, 42, colWidth, 20);
        pOrigen.add(lblSelBancoO);

        // Fila de Campos
        JTextFieldRedondeado txtNumCuentaO = new JTextFieldRedondeado();
        txtNumCuentaO.setBounds(xCol1, 70, colWidth, colHeight);
        txtNumCuentaO.setFont(textoInputs);
        pOrigen.add(txtNumCuentaO);

        JTextFieldRedondeado txtTipoCuentaO = new JTextFieldRedondeado();
        txtTipoCuentaO.setBounds(xCol2, 70, colWidth, colHeight);
        txtTipoCuentaO.setFont(textoInputs);
        pOrigen.add(txtTipoCuentaO);

        JTextFieldRedondeado txtSelBancoO = new JTextFieldRedondeado();
        txtSelBancoO.setBounds(xCol3, 70, colWidth, colHeight);
        txtSelBancoO.setFont(textoInputs);
        pOrigen.add(txtSelBancoO);


        // ------------------------------------------
        // BLOQUE 2: BANCO DIRIGIDO
        // ------------------------------------------
        PanelFormularioRedondeado pDirigido = new PanelFormularioRedondeado();
        pDirigido.setBounds(40, 200, 780, 145);
        pDirigido.setLayout(null);
        contenido.add(pDirigido);

        JLabel lblDirigidoTit = new JLabel("Banco Dirigido");
        lblDirigidoTit.setForeground(Color.WHITE);
        lblDirigidoTit.setFont(tituloSeccion);
        lblDirigidoTit.setBounds(25, 12, 300, 22);
        pDirigido.add(lblDirigidoTit);

        // Fila de Etiquetas
        JLabel lblNumCuentaD = new JLabel("Número de Cuenta");
        lblNumCuentaD.setForeground(Color.WHITE);
        lblNumCuentaD.setFont(etiquetaCampos);
        lblNumCuentaD.setBounds(xCol1, 42, colWidth, 20);
        pDirigido.add(lblNumCuentaD);

        JLabel lblTipoCuentaD = new JLabel("Tipo de Cuenta");
        lblTipoCuentaD.setForeground(Color.WHITE);
        lblTipoCuentaD.setFont(etiquetaCampos);
        lblTipoCuentaD.setBounds(xCol2, 42, colWidth, 20);
        pDirigido.add(lblTipoCuentaD);

        JLabel lblSelBancoD = new JLabel("Seleccione su Banco");
        lblSelBancoD.setForeground(Color.WHITE);
        lblSelBancoD.setFont(etiquetaCampos);
        lblSelBancoD.setBounds(xCol3, 42, colWidth, 20);
        pDirigido.add(lblSelBancoD);

        // Fila de Campos
        JTextFieldRedondeado txtNumCuentaD = new JTextFieldRedondeado();
        txtNumCuentaD.setBounds(xCol1, 70, colWidth, colHeight);
        txtNumCuentaD.setFont(textoInputs);
        pDirigido.add(txtNumCuentaD);

        JTextFieldRedondeado txtTipoCuentaD = new JTextFieldRedondeado();
        txtTipoCuentaD.setBounds(xCol2, 70, colWidth, colHeight);
        txtTipoCuentaD.setFont(textoInputs);
        pDirigido.add(txtTipoCuentaD);

        JTextFieldRedondeado txtSelBancoD = new JTextFieldRedondeado();
        txtSelBancoD.setBounds(xCol3, 70, colWidth, colHeight);
        txtSelBancoD.setFont(textoInputs);
        pDirigido.add(txtSelBancoD);


        // ------------------------------------------
        // BLOQUE 3: MONTO Y CONFIRMACIÓN
        // ------------------------------------------
        PanelFormularioRedondeado pConfirmacion = new PanelFormularioRedondeado();
        pConfirmacion.setBounds(40, 365, 540, 220);
        pConfirmacion.setLayout(null);
        contenido.add(pConfirmacion);

        // Campo: Ingrese el monto a transferir
        JLabel lblMonto = new JLabel("Ingrese el monto a transferir");
        lblMonto.setForeground(Color.WHITE);
        lblMonto.setFont(tituloSeccion);
        lblMonto.setBounds(25, 20, 300, 22);
        pConfirmacion.add(lblMonto);

        JTextFieldRedondeado txtMonto = new JTextFieldRedondeado();
        txtMonto.setBounds(25, 50, 330, 45);
        txtMonto.setFont(textoInputs);
        pConfirmacion.add(txtMonto);

        // Botón Divisas integrado al lado del monto
        JButton btnDivisasInline = new JButton("Divisas") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(23, 35, 31)); // Fondo oscuro del botón inline
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btnDivisasInline.setBounds(375, 50, 140, 45);
        btnDivisasInline.setForeground(Color.WHITE);
        btnDivisasInline.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnDivisasInline.setFocusPainted(false);
        btnDivisasInline.setContentAreaFilled(false);
        btnDivisasInline.setBorderPainted(false);
        btnDivisasInline.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btnDivisasInline.addActionListener(e -> {
            new Divisas().setVisible(true); // Abre la pantalla de Divisas
            dispose();                      // Cierra la pantalla de Transferencias
        });
        
        pConfirmacion.add(btnDivisasInline);

        // Campo: Confirme su contraseña
        JLabel lblPassword = new JLabel("Confirme su contraseña");
        lblPassword.setForeground(Color.WHITE);
        lblPassword.setFont(tituloSeccion);
        lblPassword.setBounds(25, 115, 300, 22);
        pConfirmacion.add(lblPassword);

        // Usamos JPasswordField con diseño redondeado para proteger la clave
        JPasswordFieldRedondeado txtPassword = new JPasswordFieldRedondeado();
        txtPassword.setBounds(25, 145, 490, 45);
        pConfirmacion.add(txtPassword);


        // ==========================================
        // BOTÓN REALIZAR TRANSFERENCIA (Abajo a la derecha)
        // ==========================================
        JButton btnTransferir = new JButton("<html><center>Realizar<br>Transferencia</center></html>") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btnTransferir.setBounds(600, 500, 220, 65);
        btnTransferir.setBackground(new Color(254, 237, 142)); // Amarillo corporativo
        btnTransferir.setForeground(new Color(23, 35, 31));
        btnTransferir.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnTransferir.setFocusPainted(false);
        btnTransferir.setContentAreaFilled(false);
        btnTransferir.setBorderPainted(false);
        btnTransferir.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btnTransferir.addActionListener(e -> {
            new ResumenTransferencia().setVisible(true);
            dispose(); // Cierra el formulario y abre el resumen
        });
        
        contenido.add(btnTransferir);
    }

    // Clases estéticas personalizadas (Coherencia visual)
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

    class JPasswordFieldRedondeado extends JPasswordField {
        public JPasswordFieldRedondeado() {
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
            java.util.logging.Logger.getLogger(Transferencias.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Transferencias.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Transferencias.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Transferencias.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        SwingUtilities.invokeLater(() -> {
            new Transferencias().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}

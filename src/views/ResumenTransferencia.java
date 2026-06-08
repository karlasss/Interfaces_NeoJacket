package views;

import javax.swing.*;
import java.awt.*;

public class ResumenTransferencia extends javax.swing.JFrame {

    public ResumenTransferencia() {
        initComponents();
        configurarVentana();
    }

    Font tituloPanel = new Font("Segoe UI", Font.BOLD, 16);
    Font etiquetaCampos = new Font("Segoe UI", Font.PLAIN, 13);
    Font textoInputs = new Font("Segoe UI", Font.BOLD, 13);

    private void configurarVentana() {
        setTitle("Neo Jacket - Resumen de Transferencia");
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

        // Botón Transferencias (Se mantiene ACTIVO en amarillo)
        JButton btnTransferencias = new JButton("Transferencias");
        btnTransferencias.setBounds(20, 260, 180, 50);
        btnTransferencias.setBackground(new Color(254, 237, 142)); 
        btnTransferencias.setForeground(new Color(23, 35, 31));
        btnTransferencias.setFocusPainted(false);
        btnTransferencias.setBorder(BorderFactory.createEmptyBorder());
        btnTransferencias.setFont(new Font("Segoe UI", Font.BOLD, 14));
        menu.add(btnTransferencias);

        // Otros botones (Simplificados para esta vista)
        String[] nombresMenu = {"Saldos", "Bancos conectados", "Divisas", "Historial"};
        int[] yPosiciones = {120, 190, 330, 400};
        for (int i = 0; i < nombresMenu.length; i++) {
            JButton btn = new JButton(nombresMenu[i]);
            btn.setBounds(20, yPosiciones[i], 180, 50);
            btn.setBackground(new Color(57, 74, 55)); 
            btn.setForeground(Color.WHITE);
            btn.setBorder(BorderFactory.createEmptyBorder());
            btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
            menu.add(btn);
        }

        // ==========================================
        // PANEL PRINCIPAL
        // ==========================================
        JPanel contenido = new JPanel();
        contenido.setBounds(220, 0, 980, 700);
        contenido.setBackground(new Color(28, 41, 37)); 
        contenido.setLayout(null);
        add(contenido);

        // ------------------------------------------
        // PANEL IZQUIERDO: BANCOS DE ORIGEN
        // ------------------------------------------
        PanelRedondeado pOrigen = new PanelRedondeado();
        pOrigen.setBounds(30, 30, 430, 500);
        pOrigen.setLayout(null);
        contenido.add(pOrigen);

        JLabel lblOtit = new JLabel("Bancos de Origen");
        lblOtit.setForeground(Color.WHITE);
        lblOtit.setFont(tituloPanel);
        lblOtit.setBounds(20, 15, 200, 25);
        pOrigen.add(lblOtit);

        String[] etiquetasO = {"Número de Cuenta", "Nombre", "Tipo de Cuenta", "Banco", "Monto Enviado"};
        // Datos de ejemplo
        String[] datosO = {"012-345678-9", "Juan Alberto Pérez", "Monetaria", "Banco Industrial", "Q. 1,500.00"};
        
        int yOffset = 50;
        for (int i = 0; i < etiquetasO.length; i++) {
            JLabel lbl = new JLabel(etiquetasO[i]);
            lbl.setForeground(Color.WHITE);
            lbl.setFont(etiquetaCampos);
            lbl.setBounds(25, yOffset, 200, 20);
            pOrigen.add(lbl);

            JTextFieldRedondeado txt = new JTextFieldRedondeado();
            txt.setBounds(25, yOffset + 25, 380, 40);
            txt.setText(datosO[i]);
            txt.setEditable(false); // Solo lectura en el resumen
            pOrigen.add(txt);
            yOffset += 85;
        }

        // ------------------------------------------
        // PANEL DERECHO: BANCOS DIRIGIDO
        // ------------------------------------------
        PanelRedondeado pDirigido = new PanelRedondeado();
        pDirigido.setBounds(480, 30, 430, 500);
        pDirigido.setLayout(null);
        contenido.add(pDirigido);

        JLabel lblDtit = new JLabel("Bancos Dirigido");
        lblDtit.setForeground(Color.WHITE);
        lblDtit.setFont(tituloPanel);
        lblDtit.setBounds(20, 15, 200, 25);
        pDirigido.add(lblDtit);

        String[] etiquetasD = {"Número de Cuenta", "Nombre", "Tipo de Cuenta", "Monto Enviado"};
        String[] datosD = {"987-654321-0", "María del Carmen López", "Ahorro", "Q. 1,500.00"};

        yOffset = 50;
        for (int i = 0; i < etiquetasD.length; i++) {
            JLabel lbl = new JLabel(etiquetasD[i]);
            lbl.setForeground(Color.WHITE);
            lbl.setFont(etiquetaCampos);
            lbl.setBounds(25, yOffset, 200, 20);
            pDirigido.add(lbl);

            JTextFieldRedondeado txt = new JTextFieldRedondeado();
            txt.setBounds(25, yOffset + 25, 380, 40);
            txt.setText(datosD[i]);
            txt.setEditable(false);
            pDirigido.add(txt);
            yOffset += 85;
        }

        // ==========================================
        // BOTONES DE ACCIÓN (Inferiores)
        // ==========================================
        
        // Botón Regresar
        JButton btnRegresar = new JButton("Regresar") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(60, 75, 65)); // Color gris verdoso oscuro
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btnRegresar.setBounds(30, 560, 180, 50);
        btnRegresar.setForeground(Color.WHITE);
        btnRegresar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnRegresar.setFocusPainted(false);
        btnRegresar.setContentAreaFilled(false);
        btnRegresar.setBorderPainted(false);
        btnRegresar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnRegresar.addActionListener(e -> {
            new Transferencias().setVisible(true);
            dispose();
        });
        contenido.add(btnRegresar);

        // Botón Aceptar
        JButton btnAceptar = new JButton("Aceptar") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(254, 237, 142)); 
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btnAceptar.setBounds(730, 560, 180, 50);
        btnAceptar.setForeground(new Color(23, 35, 31));
        btnAceptar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnAceptar.setFocusPainted(false);
        btnAceptar.setContentAreaFilled(false);
        btnAceptar.setBorderPainted(false);
        btnAceptar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnAceptar.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "¡Transferencia realizada con éxito!");
            new Transferencias().setVisible(true);
            dispose();
        });
        contenido.add(btnAceptar);
    }

    // Clases de diseño (Coherencia visual)
    class PanelRedondeado extends JPanel {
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

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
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
            java.util.logging.Logger.getLogger(ResumenTransferencia.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ResumenTransferencia.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ResumenTransferencia.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ResumenTransferencia.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        SwingUtilities.invokeLater(() -> {
            new ResumenTransferencia().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}

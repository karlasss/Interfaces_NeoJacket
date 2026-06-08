package views;

import javax.swing.*;
import java.awt.*;

public class Historial extends javax.swing.JFrame {

    public Historial() {
        initComponents();
        configurarVentana();
    }

    // Fuentes corporativas de Neo Jacket
    Font tituloPanel = new Font("Segoe UI", Font.BOLD, 16);
    Font textoMuestra = new Font("Segoe UI", Font.PLAIN, 13);

    private void configurarVentana() {
        setTitle("Neo Jacket - Historial");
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

        // Botones de navegación (Conectando el ecosistema)
        String[] nombresBotones = {"Saldos", "Bancos conectados", "Transferencias", "Divisas", "Historial"};
        int yPos = 120;
        for (String nombre : nombresBotones) {
            JButton btn = new JButton(nombre);
            btn.setBounds(20, yPos, 180, 50);
            
            // ¡HISTORIAL ACTIVO EN AMARILLO!
            if (nombre.equals("Historial")) {
                btn.setBackground(new Color(254, 237, 142));
                btn.setForeground(new Color(23, 35, 31));
            } else {
                btn.setBackground(new Color(57, 74, 55));
                btn.setForeground(Color.WHITE);
            }
            
            btn.setFocusPainted(false);
            btn.setBorder(BorderFactory.createEmptyBorder());
            btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            
            // Eventos de enrutamiento sutiles entre pantallas
            btn.addActionListener(e -> {
                if (nombre.equals("Saldos")) { new Saldos().setVisible(true); dispose(); }
                if (nombre.equals("Bancos conectados")) { new BancosConectados().setVisible(true); dispose(); }
                if (nombre.equals("Transferencias")) { new Transferencias().setVisible(true); dispose(); }
                if (nombre.equals("Divisas")) { new Divisas().setVisible(true); dispose(); }
            });

            menu.add(btn);
            yPos += 70;
        }

        // ==========================================
        // PANEL PRINCIPAL DE CONTENIDO
        // ==========================================
        JPanel contenido = new JPanel();
        contenido.setBounds(220, 0, 980, 700);
        contenido.setBackground(new Color(28, 41, 37)); 
        contenido.setLayout(null);
        add(contenido);

        // ------------------------------------------
        // PANEL 1: Tus Cuentas (Superior Largo)
        // ------------------------------------------
        PanelRedondeado pTusCuentas = new PanelRedondeado();
        pTusCuentas.setBounds(40, 35, 870, 180);
        pTusCuentas.setLayout(null);
        contenido.add(pTusCuentas);

        JLabel lblCuentasTit = new JLabel("Tus Cuentas");
        lblCuentasTit.setForeground(Color.WHITE);
        lblCuentasTit.setFont(tituloPanel);
        lblCuentasTit.setBounds(25, 15, 200, 25);
        pTusCuentas.add(lblCuentasTit);
        
        // Simulación de marcador de posición (placeholder) para mantener limpia la UI
        JLabel lblCuentasSub = new JLabel("No hay cuentas inactivas o archivadas registradas recientemente.");
        lblCuentasSub.setForeground(new Color(170, 185, 175));
        lblCuentasSub.setFont(textoMuestra);
        lblCuentasSub.setBounds(25, 55, 500, 20);
        pTusCuentas.add(lblCuentasSub);

        // ------------------------------------------
        // PANEL 2: Bancos Conectados (Centro Izquierda)
        // ------------------------------------------
        PanelRedondeado pBancosCon = new PanelRedondeado();
        pBancosCon.setBounds(40, 240, 260, 180);
        pBancosCon.setLayout(null);
        contenido.add(pBancosCon);

        JLabel lblBancosTit = new JLabel("Bancos Conectados");
        lblBancosTit.setForeground(Color.WHITE);
        lblBancosTit.setFont(tituloPanel);
        lblBancosTit.setBounds(20, 15, 220, 25);
        pBancosCon.add(lblBancosTit);

        // ------------------------------------------
        // PANEL 3: Transferencias Recientes (Centro Derecha)
        // ------------------------------------------
        PanelRedondeado pTransRecientes = new PanelRedondeado();
        pTransRecientes.setBounds(330, 240, 580, 180);
        pTransRecientes.setLayout(null);
        contenido.add(pTransRecientes);

        JLabel lblTransTit = new JLabel("Transferencias Recientes");
        lblTransTit.setForeground(Color.WHITE);
        lblTransTit.setFont(tituloPanel);
        lblTransTit.setBounds(20, 15, 300, 25);
        pTransRecientes.add(lblTransTit);

        // ------------------------------------------
        // PANEL 4: Historial de Actividad (Inferior Izquierda)
        // ------------------------------------------
        PanelRedondeado pHistActividad = new PanelRedondeado();
        pHistActividad.setBounds(40, 445, 410, 200);
        pHistActividad.setLayout(null);
        contenido.add(pHistActividad);

        JLabel lblHistActTit = new JLabel("Historial de Actividad");
        lblHistActTit.setForeground(Color.WHITE);
        lblHistActTit.setFont(tituloPanel);
        lblHistActTit.setBounds(20, 15, 300, 25);
        pHistActividad.add(lblHistActTit);

        // ------------------------------------------
        // PANEL 5: Cambio de Divisas (Inferior Derecha)
        // ------------------------------------------
        PanelRedondeado pCambioDivisas = new PanelRedondeado();
        pCambioDivisas.setBounds(480, 445, 430, 200);
        pCambioDivisas.setLayout(null);
        contenido.add(pCambioDivisas);

        JLabel lblDivisasTit = new JLabel("Cambio de Divisas");
        lblDivisasTit.setForeground(Color.WHITE);
        lblDivisasTit.setFont(tituloPanel);
        lblDivisasTit.setBounds(20, 15, 300, 25);
        pCambioDivisas.add(lblDivisasTit);
    }

    // El componente personalizado característico de Neo Jacket
    class PanelRedondeado extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            // Fondo verde translúcido para que respete tu paleta
            g2.setColor(new Color(44, 59, 49, 160)); 
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 15, 15);
            // Borde sutil elegante
            g2.setColor(new Color(100, 120, 105, 110)); 
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 15, 15);
            g2.dispose();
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
            java.util.logging.Logger.getLogger(Historial.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Historial.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Historial.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Historial.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        SwingUtilities.invokeLater(() -> {
            new Historial().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}

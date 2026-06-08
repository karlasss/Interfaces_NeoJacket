package views;

import javax.swing.*;
import java.awt.*;

public class Divisas extends javax.swing.JFrame {

    public Divisas() {
        initComponents();
        configurarVentana();
    }

    Font tituloSeccion = new Font("Segoe UI", Font.BOLD, 18);
    Font tituloCampos = new Font("Segoe UI", Font.BOLD, 15);
    Font textoInputs = new Font("Segoe UI", Font.PLAIN, 14);

    private void configurarVentana() {
        setTitle("Neo Jacket - Divisas");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        getContentPane().setLayout(null);

        // ==========================================
        // PANEL MENÚ LATERAL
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

        // Botones de navegación
        String[] nombresBotones = {"Saldos", "Bancos conectados", "Transferencias", "Divisas", "Historial"};
        int yPos = 120;
        for (String nombre : nombresBotones) {
            JButton btn = new JButton(nombre);
            btn.setBounds(20, yPos, 180, 50);
            
            // Si es Divisas, ponerlo en AMARILLO (Activo)
            if (nombre.equals("Divisas")) {
                btn.setBackground(new Color(254, 237, 142));
                btn.setForeground(new Color(23, 35, 31));
            } else {
                btn.setBackground(new Color(57, 74, 55));
                btn.setForeground(Color.WHITE);
            }
            
            btn.setFocusPainted(false);
            btn.setBorder(BorderFactory.createEmptyBorder());
            btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
            
            // Navegación básica
            btn.addActionListener(e -> {
                if (nombre.equals("Saldos")) { new Saldos().setVisible(true); dispose(); }
                if (nombre.equals("Transferencias")) { new Transferencias().setVisible(true); dispose(); }
                if (nombre.equals("Bancos conectados")) { new BancosConectados().setVisible(true); dispose(); }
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

        // Título superior "Divisas"
        JLabel lblHeader = new JLabel("Divisas");
        lblHeader.setForeground(Color.WHITE);
        lblHeader.setFont(tituloSeccion);
        lblHeader.setBounds(60, 40, 200, 30);
        contenido.add(lblHeader);

        // ==========================================
        // TARJETA DEL FORMULARIO (Verde translúcido)
        // ==========================================
        PanelRedondeado pForm = new PanelRedondeado();
        pForm.setBounds(400, 80, 420, 520);
        pForm.setLayout(null);
        contenido.add(pForm);

        // 1. Moneda origen
        JLabel lblOrigen = new JLabel("Moneda origen");
        lblOrigen.setForeground(Color.WHITE);
        lblOrigen.setFont(tituloCampos);
        lblOrigen.setBounds(30, 30, 300, 25);
        pForm.add(lblOrigen);

        JTextFieldRedondeado txtOrigen = new JTextFieldRedondeado();
        txtOrigen.setBounds(30, 65, 360, 45);
        txtOrigen.setFont(textoInputs);
        pForm.add(txtOrigen);

        // 2. Moneda destino
        JLabel lblDestino = new JLabel("Moneda destino");
        lblDestino.setForeground(Color.WHITE);
        lblDestino.setFont(tituloCampos);
        lblDestino.setBounds(30, 140, 300, 25);
        pForm.add(lblDestino);

        JTextFieldRedondeado txtDestino = new JTextFieldRedondeado();
        txtDestino.setBounds(30, 175, 360, 45);
        txtDestino.setFont(textoInputs);
        pForm.add(txtDestino);

        // 3. Cantidad
        JLabel lblCantidad = new JLabel("Cantidad");
        lblCantidad.setForeground(Color.WHITE);
        lblCantidad.setFont(tituloCampos);
        lblCantidad.setBounds(30, 250, 300, 25);
        pForm.add(lblCantidad);

        JTextFieldRedondeado txtCantidad = new JTextFieldRedondeado();
        txtCantidad.setBounds(30, 285, 360, 45);
        txtCantidad.setFont(textoInputs);
        pForm.add(txtCantidad);

        // 4. Botón Convertir
        JButton btnConvertir = new JButton("Convertir") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btnConvertir.setBounds(110, 380, 200, 50);
        btnConvertir.setBackground(new Color(254, 237, 142)); // Amarillo Neo Jacket
        btnConvertir.setForeground(new Color(23, 35, 31));
        btnConvertir.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnConvertir.setFocusPainted(false);
        btnConvertir.setContentAreaFilled(false);
        btnConvertir.setBorderPainted(false);
        btnConvertir.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btnConvertir.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Procesando conversión de divisas...");
        });
        
        pForm.add(btnConvertir);
    }

    // Clases internas para el diseño
    class PanelRedondeado extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(44, 59, 49, 160)); // Fondo verde translúcido
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);
            g2.setColor(new Color(100, 120, 105, 100)); // Borde
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);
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
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 25, 25);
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
            java.util.logging.Logger.getLogger(Divisas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Divisas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Divisas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Divisas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Divisas().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}

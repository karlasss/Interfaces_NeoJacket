package views;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class ConsultarSaldos extends javax.swing.JFrame {

    public ConsultarSaldos() {
        initComponents();
        configurarVentana();
    }

    Font tituloCampos = new Font("Segoe UI", Font.BOLD, 15);
    Font textoInputs = new Font("Segoe UI", Font.PLAIN, 14);

    private void configurarVentana() {
        setTitle("Neo Jacket - Consultar Saldos");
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
            btn.addActionListener(e -> { new Dashboard().setVisible(true); dispose(); });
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

        // BARRA SUPERIOR DE PESTAÑAS (Consultar Saldos seleccionada)
        JPanel barraSuperior = new JPanel();
        barraSuperior.setBounds(0, 0, 980, 50);
        barraSuperior.setBackground(new Color(47, 65, 50)); 
        barraSuperior.setLayout(null);
        contenido.add(barraSuperior);

        JButton btnTab1 = crearBotonPestaña("Agregar Fondos", 0);
        btnTab1.addActionListener(e -> { new AgregarFondos().setVisible(true); dispose(); });
        barraSuperior.add(btnTab1);

        JButton btnTab2 = crearBotonPestaña("Actualizar Saldos", 326);
        btnTab2.addActionListener(e -> { new ActualizarSaldos().setVisible(true); dispose(); });
        barraSuperior.add(btnTab2);

        JButton btnTab3 = new JButton("Consultar Saldos");
        btnTab3.setBounds(652, 0, 326, 50);
        btnTab3.setBackground(new Color(254, 237, 142)); 
        btnTab3.setForeground(new Color(23, 35, 31));
        btnTab3.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnTab3.setFocusPainted(false);
        btnTab3.setBorder(BorderFactory.createEmptyBorder());
        barraSuperior.add(btnTab3);

        // ==========================================
        // FORMULARIO Y TABLA (Tarjeta translúcida)
        // ==========================================
        PanelFormularioRedondeado panelTabla = new PanelFormularioRedondeado();
        panelTabla.setBounds(40, 90, 850, 450);
        panelTabla.setLayout(null);
        contenido.add(panelTabla);

        JLabel lblBanco = new JLabel("Selecciona tu banco");
        lblBanco.setForeground(Color.WHITE);
        lblBanco.setFont(tituloCampos);
        lblBanco.setBounds(30, 20, 300, 25);
        panelTabla.add(lblBanco);

        JTextFieldRedondeado cbBancosEmulado = new JTextFieldRedondeado(); // Usamos el diseño redondeado blanco
        cbBancosEmulado.setBounds(30, 50, 790, 45);
        cbBancosEmulado.setText(" Banco Industrial");
        cbBancosEmulado.setEditable(false);
        panelTabla.add(cbBancosEmulado);

        // CONFIGURACIÓN DE LA TABLA
        String[] columnas = {"Fecha", "Actividad / Descripción", "Monto", "Saldo Restante"};
        Object[][] datos = {
            {"01/10/2023", "Pago de Planilla", "Q5,000.00", "Q15,430.50"},
            {"05/10/2023", "Compra Supermercado", "-Q450.00", "Q14,980.50"},
            {"10/10/2023", "Transferencia Recibida", "Q1,200.00", "Q16,180.50"},
            {"", "", "", ""}, // Filas vacías para estética
            {"", "", "", ""}
        };

        DefaultTableModel model = new DefaultTableModel(datos, columnas);
        JTable tabla = new JTable(model);
        
        // Estilo de la tabla
        tabla.setBackground(new Color(44, 59, 49)); // Verde muy oscuro
        tabla.setForeground(Color.WHITE);
        tabla.setGridColor(new Color(100, 120, 105));
        tabla.setRowHeight(40);
        tabla.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabla.setSelectionBackground(new Color(254, 237, 142, 100));

        // Estilo del encabezado
        JTableHeader header = tabla.getTableHeader();
        header.setBackground(new Color(35, 50, 40));
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBorder(BorderFactory.createLineBorder(new Color(100, 120, 105)));

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(30, 130, 790, 280);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(100, 120, 105)));
        panelTabla.add(scroll);

        // ==========================================
        // BOTÓN CONSULTAR DETALLES
        // ==========================================
        JButton btnDetalles = new JButton("Consultar Detalles") {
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
        btnDetalles.setBounds(40, 560, 220, 45);
        btnDetalles.setBackground(new Color(254, 237, 142)); 
        btnDetalles.setForeground(new Color(23, 35, 31));
        btnDetalles.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnDetalles.setFocusPainted(false);
        btnDetalles.setContentAreaFilled(false);
        btnDetalles.setBorderPainted(false);
        btnDetalles.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btnDetalles.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Mostrando historial detallado...");
        });
        
        contenido.add(btnDetalles);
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

    // Reutilizamos las clases de diseño redondeado blanco y verde translúcido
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
            java.util.logging.Logger.getLogger(ConsultarSaldos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ConsultarSaldos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ConsultarSaldos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ConsultarSaldos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        SwingUtilities.invokeLater(() -> {
            new ConsultarSaldos().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}

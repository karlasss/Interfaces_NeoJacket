package views;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class BancosConectados extends javax.swing.JFrame {

    public BancosConectados() {
        initComponents();
        configurarVentana();
    }

    // Fuentes globales para mantener la coherencia visual
    Font tituloPanel = new Font("Segoe UI", Font.BOLD, 16);
    Font textoNormal = new Font("Segoe UI", Font.PLAIN, 14);
    Font textoDestacado = new Font("Segoe UI", Font.BOLD, 14);

    private void configurarVentana() {
        setTitle("Neo Jacket - Bancos Conectados");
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

        // Botón Saldos (Inactivo en esta vista)
        JButton btnSaldos = new JButton("Saldos");
        btnSaldos.setBounds(20, 120, 180, 50);
        btnSaldos.setBackground(new Color(57, 74, 55)); 
        btnSaldos.setForeground(Color.WHITE);    
        btnSaldos.setFocusPainted(false);
        btnSaldos.setBorder(BorderFactory.createEmptyBorder());
        btnSaldos.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnSaldos.addActionListener(e -> {
            new Saldos().setVisible(true);
            dispose();
        });
        menu.add(btnSaldos);       

        // Botón Bancos Conectados (¡ACTIVO EN AMARILLO!)
        JButton btnBancos = new JButton("Bancos conectados");
        btnBancos.setBounds(20, 190, 180, 50);
        btnBancos.setBackground(new Color(254, 237, 142)); // Amarillo exacto
        btnBancos.setForeground(new Color(23, 35, 31));
        btnBancos.setFocusPainted(false);
        btnBancos.setBorder(BorderFactory.createEmptyBorder());
        btnBancos.setFont(new Font("Segoe UI", Font.BOLD, 14));
        menu.add(btnBancos);

        // Resto de botones del menú
        String[] botonesMenu = {"Transferencias", "Divisas", "Historial"};
        int yPos = 260;
        for (String textoBtn : botonesMenu) {
            JButton btn = new JButton(textoBtn);
            btn.setBounds(20, yPos, 180, 50);
            btn.setBackground(new Color(57, 74, 55)); 
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
            btn.setBorder(BorderFactory.createEmptyBorder());
            btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
            
            btn.addActionListener(e -> {
                // Aquí conectarías a tus otras vistas
                JOptionPane.showMessageDialog(this, "Navegando a " + textoBtn);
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
        // PANEL 1: BANCOS CONECTADOS (Superior Izquierda)
        // ------------------------------------------
        PanelRedondeado p1Lista = new PanelRedondeado();
        p1Lista.setBounds(40, 40, 360, 180);
        p1Lista.setLayout(null);
        contenido.add(p1Lista);

        JLabel lblP1Titulo = new JLabel("Bancos Conectados");
        lblP1Titulo.setForeground(Color.WHITE);
        lblP1Titulo.setFont(tituloPanel);
        lblP1Titulo.setBounds(20, 15, 320, 25);
        p1Lista.add(lblP1Titulo);

        // Lista de bancos usando viñetas simuladas
        String[] listaBancos = {"• Banco Banrural", "• Banco G&T", "• Banco Industrial"};
        int yLista = 55;
        for (String banco : listaBancos) {
            JLabel lblBancoItem = new JLabel(banco);
            lblBancoItem.setForeground(Color.WHITE);
            lblBancoItem.setFont(textoNormal);
            lblBancoItem.setBounds(40, yLista, 300, 22);
            p1Lista.add(lblBancoItem);
            yLista += 28;
        }

        // ------------------------------------------
        // PANEL 2: DETALLE DE SALDOS (Superior Derecha)
        // ------------------------------------------
        PanelRedondeado p2Saldos = new PanelRedondeado();
        p2Saldos.setBounds(430, 40, 360, 180);
        p2Saldos.setLayout(null);
        contenido.add(p2Saldos);

        JLabel lblP2Titulo = new JLabel("Saldos");
        lblP2Titulo.setForeground(Color.WHITE);
        lblP2Titulo.setFont(tituloPanel);
        lblP2Titulo.setBounds(0, 15, 360, 25);
        lblP2Titulo.setHorizontalAlignment(SwingConstants.CENTER); // Centrado como la captura
        p2Saldos.add(lblP2Titulo);

        JLabel lblSaldoDisp = new JLabel("Saldo Disponible:");
        lblSaldoDisp.setForeground(Color.WHITE);
        lblSaldoDisp.setFont(textoDestacado);
        lblSaldoDisp.setBounds(30, 60, 150, 25);
        p2Saldos.add(lblSaldoDisp);

        JLabel lblMontoSald = new JLabel("Q. 500.00");
        lblMontoSald.setForeground(Color.WHITE);
        lblMontoSald.setFont(textoNormal);
        lblMontoSald.setBounds(230, 60, 100, 25);
        p2Saldos.add(lblMontoSald);

        JLabel lblUltimaAct = new JLabel("Última Actualización:");
        lblUltimaAct.setForeground(Color.WHITE);
        lblUltimaAct.setFont(textoDestacado);
        lblUltimaAct.setBounds(30, 110, 180, 25);
        p2Saldos.add(lblUltimaAct);

        JLabel lblFechaAct = new JLabel("7/06/2026");
        lblFechaAct.setForeground(Color.WHITE);
        lblFechaAct.setFont(textoNormal);
        lblFechaAct.setBounds(230, 110, 100, 25);
        p2Saldos.add(lblFechaAct);

        // ------------------------------------------
        // PANEL 3: SELECCIÓN Y ESTADO (Inferior Izquierda)
        // ------------------------------------------
        // Sub-panel de selección
        PanelRedondeado p3Seleccion = new PanelRedondeado();
        p3Seleccion.setBounds(40, 250, 360, 130);
        p3Seleccion.setLayout(null);
        contenido.add(p3Seleccion);

        JLabel lblSelBanco = new JLabel("Seleccione su banco");
        lblSelBanco.setForeground(Color.WHITE);
        lblSelBanco.setFont(tituloPanel);
        lblSelBanco.setBounds(20, 15, 320, 25);
        p3Seleccion.add(lblSelBanco);

        JTextFieldRedondeado txtSelComboEmulado = new JTextFieldRedondeado();
        txtSelComboEmulado.setBounds(15, 55, 330, 45);
        txtSelComboEmulado.setEditable(false);
        p3Seleccion.add(txtSelComboEmulado);

        // Sub-panel de estado e información detallada
        PanelRedondeado p3Info = new PanelRedondeado();
        p3Info.setBounds(40, 400, 360, 190);
        p3Info.setLayout(null);
        contenido.add(p3Info);

        String[][] infoDetalle = {
            {"Nombre del Banco:", "Banco Banrural"},
            {"Tipo de Cuenta:", "Monetaria"},
            {"Estado:", "Conectado"}
        };
        int yInfo = 20;
        for (String[] fila : infoDetalle) {
            JLabel lblTituloFila = new JLabel(fila[0]);
            lblTituloFila.setForeground(Color.WHITE);
            lblTituloFila.setFont(textoDestacado);
            lblTituloFila.setBounds(20, yInfo, 150, 25);
            p3Info.add(lblTituloFila);

            JLabel lblValorFila = new JLabel(fila[1]);
            lblValorFila.setForeground(Color.WHITE);
            lblValorFila.setFont(textoNormal);
            lblValorFila.setBounds(180, yInfo, 160, 25);
            p3Info.add(lblValorFila);
            
            yInfo += 45;
        }

        // ------------------------------------------
        // PANEL 4: TABLA DE MOVIMIENTOS (Inferior Derecha)
        // ------------------------------------------
        PanelRedondeado p4Movimientos = new PanelRedondeado();
        p4Movimientos.setBounds(430, 250, 360, 340);
        p4Movimientos.setLayout(null);
        contenido.add(p4Movimientos);

        JLabel lblMovimientos = new JLabel("Movimientos");
        lblMovimientos.setForeground(Color.WHITE);
        lblMovimientos.setFont(tituloPanel);
        lblMovimientos.setBounds(0, 15, 360, 25);
        lblMovimientos.setHorizontalAlignment(SwingConstants.CENTER);
        p4Movimientos.add(lblMovimientos);

        // Tabla simplificada de 3 columnas (Fecha, Tipo, Monto)
        String[] columnas = {"Fecha", "Tipo", "Monto"};
        Object[][] datos = {
            {"", "", ""},
            {"", "", ""},
            {"", "", ""},
            {"", "", ""},
            {"", "", ""}
        };

        DefaultTableModel model = new DefaultTableModel(datos, columnas);
        JTable tablaMovs = new JTable(model);
        tablaMovs.setBackground(new Color(44, 59, 49));
        tablaMovs.setForeground(Color.WHITE);
        tablaMovs.setGridColor(new Color(100, 120, 105));
        tablaMovs.setRowHeight(35);
        tablaMovs.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        JTableHeader header = tablaMovs.getTableHeader();
        header.setBackground(new Color(35, 50, 40));
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Segoe UI", Font.BOLD, 12));

        JScrollPane scrollTabla = new JScrollPane(tablaMovs);
        scrollTabla.setBounds(20, 60, 320, 250);
        scrollTabla.setOpaque(false);
        scrollTabla.getViewport().setOpaque(false);
        scrollTabla.setBorder(BorderFactory.createLineBorder(new Color(100, 120, 105)));
        p4Movimientos.add(scrollTabla);
    }

    // Estilo común para todos los bloques/tarjetas de la vista
    class PanelRedondeado extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(44, 59, 49, 160)); // Translúcido característico
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 15, 15);
            g2.setColor(new Color(100, 120, 105, 100)); // Borde sutil
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 15, 15);
            g2.dispose();
        }
    }

    // Caja blanca redondeada para la selección del banco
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
            java.util.logging.Logger.getLogger(BancosConectados.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(BancosConectados.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(BancosConectados.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(BancosConectados.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        SwingUtilities.invokeLater(() -> {
            new BancosConectados().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}

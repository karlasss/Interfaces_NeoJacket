package views;

import javax.swing.*;
import java.awt.*;

public class Dashboard extends javax.swing.JFrame {

    public Dashboard() {
        initComponents();
        configurarVentana();
    }

    Font titulo = new Font("Segoe UI", Font.BOLD, 18);
    Font texto = new Font("Segoe UI", Font.PLAIN, 14);

    private void configurarVentana() {

        setTitle("Neo Jacket");
        setSize(1200, 700);
        setLocationRelativeTo(null);

        getContentPane().setLayout(null);

        // PANEL MENÚ
        JPanel menu = new JPanel();
        menu.setBounds(0, 0, 220, 700);
        menu.setBackground(new Color(7, 24, 24));
        menu.setLayout(null);

        add(menu);

        JButton btnSaldos = new JButton("Saldos");
        btnSaldos.setBounds(20, 120, 180, 50);
        btnSaldos.setBackground(new Color(84, 107, 71));
        btnSaldos.setForeground(Color.WHITE);
        btnSaldos.setFocusPainted(false);
        
        btnSaldos.addActionListener(e -> {
            new Saldos().setVisible(true);
            dispose();
        });
        
        menu.add(btnSaldos);       

        JButton btnBancos = new JButton("Bancos");
        btnBancos.setBounds(20, 190, 180, 50);
        btnBancos.setBackground(new Color(84, 107, 71));
        btnBancos.setForeground(Color.WHITE);
        btnBancos.setFocusPainted(false);
        btnBancos.setBorder(BorderFactory.createEmptyBorder());
        
        btnBancos.addActionListener(e -> {
            new BancosConectados().setVisible(true);
            dispose(); 
        });
        menu.add(btnBancos);

        JButton btnTransferencias = new JButton("Transferencias");
        btnTransferencias.setBounds(20, 260, 180, 50);
        btnTransferencias.setBackground(new Color(84, 107, 71));
        btnTransferencias.setForeground(Color.WHITE);
        btnTransferencias.setFocusPainted(false);
        btnTransferencias.setBorder(BorderFactory.createEmptyBorder());
        
        btnTransferencias.addActionListener(e -> {
            new Transferencias().setVisible(true);
            dispose();
        });
        
        menu.add(btnTransferencias);

        JButton btnDivisas = new JButton("Divisas");
        btnDivisas.setBounds(20, 330, 180, 50);
        btnDivisas.setBackground(new Color(84, 107, 71));
        btnDivisas.setForeground(Color.WHITE);
        btnDivisas.setFocusPainted(false);
        btnDivisas.setBorder(BorderFactory.createEmptyBorder());
        
        btnDivisas.addActionListener(e -> {
            new Divisas().setVisible(true);
            dispose();
        });
        menu.add(btnDivisas);

        JButton btnHistorial = new JButton("Historial");
        btnHistorial.setBounds(20, 400, 180, 50);
        btnHistorial.setBackground(new Color(84, 107, 71));
        btnHistorial.setForeground(Color.WHITE);
        btnHistorial.setFocusPainted(false);
        btnHistorial.setBorder(BorderFactory.createEmptyBorder());
        
        btnHistorial.addActionListener(e -> {
            new Historial().setVisible(true);
            dispose();
        });
        
        menu.add(btnHistorial);

        // PANEL PRINCIPAL
        JPanel contenido = new JPanel();
        contenido.setBounds(220, 0, 960, 660);
        contenido.setBackground(new Color(20, 35, 35));
        contenido.setLayout(null);

        add(contenido);

        // BARRA SUPERIOR
        JPanel barraSuperior = new JPanel();
        barraSuperior.setBounds(0, 0, 960, 60);
        barraSuperior.setBackground(new Color(197, 188, 116));

        contenido.add(barraSuperior);

        // TARJETA CUENTAS
        RoundedPanel cuentas = new RoundedPanel();
        cuentas.setBounds(40, 90, 850, 120);
        cuentas.setBackground(new Color(50, 70, 50));
        cuentas.setLayout(null);

        contenido.add(cuentas);

        JLabel lblCuentas = new JLabel("Tus Cuentas");
        lblCuentas.setForeground(Color.WHITE);
        lblCuentas.setFont(titulo);
        lblCuentas.setBounds(20, 10, 200, 30);

        JLabel saldo = new JLabel("Saldo Disponible: Q25,430.50");
        saldo.setForeground(Color.WHITE);
        saldo.setFont(texto);
        saldo.setBounds(20, 50, 250, 30);

        cuentas.add(lblCuentas);
        cuentas.add(saldo);

        // TARJETA BANCOS
        JPanel bancos = new JPanel();
        bancos.setBounds(40, 240, 250, 150);
        bancos.setBackground(new Color(50, 70, 50));
        bancos.setLayout(null);

        contenido.add(bancos);

        JLabel lblBancos = new JLabel("Bancos Conectados");
        lblBancos.setForeground(Color.WHITE);
        lblBancos.setFont(texto);
        lblBancos.setBounds(10, 10, 200, 20);

        bancos.add(lblBancos);

        JLabel banco1 = new JLabel("• Banco Industrial");
        banco1.setForeground(Color.WHITE);
        banco1.setBounds(15, 40, 200, 20);

        bancos.add(banco1);

        JLabel banco2 = new JLabel("• Banrural");
        banco2.setForeground(Color.WHITE);
        banco2.setBounds(15, 70, 200, 20);

        bancos.add(banco2);

        // TARJETA TRANSFERENCIAS
        JPanel transferencias = new JPanel();
        transferencias.setBounds(330, 240, 560, 150);
        transferencias.setBackground(new Color(50, 70, 50));
        transferencias.setLayout(null);

        contenido.add(transferencias);

        JLabel lblTransfer = new JLabel("Transferencias Recientes");
        lblTransfer.setForeground(Color.WHITE);
        lblTransfer.setFont(texto);
        lblTransfer.setBounds(10, 10, 200, 20);

        transferencias.add(lblTransfer);

        JLabel t1 = new JLabel("Ana López - Q250");
        t1.setForeground(Color.WHITE);
        t1.setBounds(20, 50, 200, 20);

        transferencias.add(t1);

        JLabel t2 = new JLabel("Carlos Ruiz - Q800");
        t2.setForeground(Color.WHITE);
        t2.setBounds(20, 80, 200, 20);

        transferencias.add(t2);

        // TARJETA HISTORIAL
        JPanel historial = new JPanel();
        historial.setBounds(40, 420, 250, 180);
        historial.setBackground(new Color(50, 70, 50));
        historial.setLayout(null);

        contenido.add(historial);

        JLabel lblHistorial = new JLabel("Historial");
        lblHistorial.setForeground(Color.WHITE);
        lblHistorial.setFont(texto);
        lblHistorial.setBounds(10, 10, 100, 20);

        historial.add(lblHistorial);

        JLabel h1 = new JLabel("✓ Inicio de sesión");
        h1.setForeground(Color.WHITE);
        h1.setBounds(10, 50, 200, 20);

        historial.add(h1);

        JLabel h2 = new JLabel("✓ Transferencia");
        h2.setForeground(Color.WHITE);
        h2.setBounds(10, 80, 200, 20);

        historial.add(h2);

        // TARJETA DIVISAS
        JPanel divisas = new JPanel();
        divisas.setBounds(330, 420, 560, 180);
        divisas.setBackground(new Color(50, 70, 50));
        divisas.setLayout(null);

        contenido.add(divisas);

        JLabel lblDivisas = new JLabel("Cambio de Divisas");
        lblDivisas.setForeground(Color.WHITE);
        lblDivisas.setFont(texto);
        lblDivisas.setBounds(10, 10, 200, 20);

        divisas.add(lblDivisas);

        JTextField txtCantidad = new JTextField();
        txtCantidad.setBounds(20, 50, 150, 30);

        divisas.add(txtCantidad);

        JButton btnConvertir = new JButton("Convertir");
        btnConvertir.setBounds(200, 50, 120, 30);

        divisas.add(btnConvertir);

        JLabel resultado = new JLabel("1 USD = Q7.72");
        resultado.setForeground(Color.WHITE);
        resultado.setBounds(20, 100, 200, 20);

        divisas.add(resultado);
    }
    
    class RoundedPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g;
            g2.setColor(getBackground());

            g2.fillRoundRect(
                0, 0,
                getWidth(),
                getHeight(),
                30, 30
            );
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
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Dashboard().setVisible(true);
        });
        
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}

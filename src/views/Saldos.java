package views;

import javax.swing.*;
import java.awt.*;

public class Saldos extends javax.swing.JFrame {

    public Saldos() {
        initComponents();
        configurarVentana();
    }

    Font tituloSeccion = new Font("Segoe UI", Font.BOLD, 22);
    Font subTitulo = new Font("Segoe UI", Font.PLAIN, 14);
    Font tituloTarjeta = new Font("Segoe UI", Font.BOLD, 15);
    Font textoTarjeta = new Font("Segoe UI", Font.PLAIN, 13);

    private void configurarVentana() {
        setTitle("Neo Jacket - Saldos");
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

        // BARRA SUPERIOR DE PESTAÑAS (Botones de arriba)
        JPanel barraSuperior = new JPanel();
        barraSuperior.setBounds(0, 0, 980, 50);
        barraSuperior.setBackground(new Color(47, 65, 50)); 
        barraSuperior.setLayout(null);
        contenido.add(barraSuperior);

        // Pestaña 1: Abre Agregar Fondos
        JButton btnTab1 = crearBotonPestaña("Agregar Fondos", 0);
        btnTab1.addActionListener(e -> {
            new AgregarFondos().setVisible(true);
            dispose();
        });
        barraSuperior.add(btnTab1);

        // Pestaña 2: Abre Actualizar Saldos
        JButton btnTab2 = crearBotonPestaña("Actualizar Saldos", 326);
        btnTab2.addActionListener(e -> {
            new ActualizarSaldos().setVisible(true);
            dispose();
            
        });
        barraSuperior.add(btnTab2);

        // Pestaña 3: Abre Consultar Saldos
        JButton btnTab3 = crearBotonPestaña("Consultar Saldos", 652);
        btnTab3.addActionListener(e -> {
            new ConsultarSaldos().setVisible(true);
            dispose();
            
        });
        barraSuperior.add(btnTab3);

        // TEXTOS PRINCIPALES
        JLabel lblControlSaldos = new JLabel("Control de Saldos");
        lblControlSaldos.setForeground(Color.WHITE);
        lblControlSaldos.setFont(tituloSeccion);
        lblControlSaldos.setBounds(40, 90, 400, 30);
        contenido.add(lblControlSaldos);

        JLabel lblDescripcion = new JLabel("En este apartado puedes gestionar y mantener al día el dinero de tu cuenta a través de tres funciones principales:");
        lblDescripcion.setForeground(new Color(210, 210, 210));
        lblDescripcion.setFont(subTitulo);
        lblDescripcion.setBounds(40, 125, 850, 30);
        contenido.add(lblDescripcion);

        // ==========================================
        // TARJETAS INTERACTIVAS COMO BOTONES (Botones de abajo)
        // ==========================================
        int cardWidth = 270;
        int cardHeight = 220;
        int cardY = 200;

        // Tarjeta/Botón 1: Agregar Fondos
        BotonRedondeadoTransparente btnCardAgregar = new BotonRedondeadoTransparente();
        btnCardAgregar.setBounds(40, cardY, cardWidth, cardHeight);
        btnCardAgregar.setLayout(null);
        contenido.add(btnCardAgregar);

        JLabel t1Titulo = new JLabel("Agregar Fondos:");
        t1Titulo.setForeground(Color.WHITE);
        t1Titulo.setFont(tituloTarjeta);
        t1Titulo.setBounds(15, 15, 240, 25);
        btnCardAgregar.add(t1Titulo);

        JTextArea t1Texto = crearAreaTexto("Utiliza esta opción cada vez que realices una recarga con tu tarjeta o desees inyectar nuevo capital a tu cuenta.");
        t1Texto.setBounds(15, 50, 240, 150);
        btnCardAgregar.add(t1Texto);
        
        // Acción del botón de abajo (Misma que la pestaña superior)
        btnCardAgregar.addActionListener(e -> {
            new AgregarFondos().setVisible(true);
            dispose(); 
        });

        // Tarjeta/Botón 2: Actualizar Saldos (Botón de abajo)
        BotonRedondeadoTransparente btnCardActualizar = new BotonRedondeadoTransparente();
        btnCardActualizar.setBounds(335, cardY, cardWidth, cardHeight);
        btnCardActualizar.setLayout(null);
        contenido.add(btnCardActualizar);

        JLabel t2Titulo = new JLabel("Actualizar Saldos:");
        t2Titulo.setForeground(Color.WHITE);
        t2Titulo.setFont(tituloTarjeta);
        t2Titulo.setBounds(15, 15, 240, 25);
        btnCardActualizar.add(t2Titulo);

        JTextArea t2Texto = crearAreaTexto("Para mantener tu información financiera al día, registra aquí de forma manual cada uno de los gastos o compras que vayas realizando.");
        t2Texto.setBounds(15, 50, 240, 150);
        btnCardActualizar.add(t2Texto);

        // ACCIÓN ASIGNADA: Hace exactamente lo mismo que la pestaña de arriba
        btnCardActualizar.addActionListener(e -> {
            new ActualizarSaldos().setVisible(true);
            dispose(); // Cierra la ventana actual de Saldos
        });

        // Tarjeta/Botón 3: Consultar Saldos
        BotonRedondeadoTransparente btnCardConsultar = new BotonRedondeadoTransparente();
        btnCardConsultar.setBounds(630, cardY, cardWidth, cardHeight);
        btnCardConsultar.setLayout(null);
        contenido.add(btnCardConsultar);

        JLabel t3Titulo = new JLabel("Consultar Saldos:");
        t3Titulo.setForeground(Color.WHITE);
        t3Titulo.setFont(tituloTarjeta);
        t3Titulo.setBounds(15, 15, 240, 25);
        btnCardConsultar.add(t3Titulo);

        JTextArea t3Texto = crearAreaTexto("Accede de forma rápida para revisar las fechas exactas en las que agregaste fondos o actualizaste tus saldos.");
        t3Texto.setBounds(15, 50, 240, 150);
        btnCardConsultar.add(t3Texto);
        
        btnCardConsultar.addActionListener(e -> {
            new ConsultarSaldos().setVisible(true);
            dispose();
            
        });
    }

    // Método auxiliar para crear las pestañas superiores de navegación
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
        
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(60, 85, 65));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(47, 65, 50));
            }
        });
        
        return btn;
    }

    // Método auxiliar para formatear los bloques de texto (Transfiere clics al botón contenedor)
    private JTextArea crearAreaTexto(String contenido) {
        JTextArea area = new JTextArea(contenido);
        area.setFont(textoTarjeta);
        area.setForeground(new Color(220, 225, 220));
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setEditable(false);
        area.setOpaque(false);
        area.setFocusable(false);
        
        area.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                Component p = area.getParent();
                if (p instanceof JButton) {
                    ((JButton) p).doClick();
                }
            }
        });
        return area;
    }

    // Clase interna para el diseño de las tarjetas tipo botón
    class BotonRedondeadoTransparente extends JButton {
        public BotonRedondeadoTransparente() {
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            if (getModel().isPressed()) {
                g2.setColor(new Color(70, 95, 75, 180));
            } else if (getModel().isRollover()) {
                g2.setColor(new Color(55, 78, 62, 150));
            } else {
                g2.setColor(new Color(50, 68, 55, 120));
            }
            
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 15, 15);
            g2.setColor(new Color(120, 140, 125, 150));
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 15, 15);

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
            java.util.logging.Logger.getLogger(Saldos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Saldos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Saldos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Saldos.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        SwingUtilities.invokeLater(() -> {
            new Saldos().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables

}

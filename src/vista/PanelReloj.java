package vista;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.Timer;

public class PanelReloj extends JPanel {
    
    private JLabel lblHora;
    private JLabel lblFecha;
    private Timer timer;

    public PanelReloj() {
        inicializarDiseño();
        iniciarReloj();
    }

    private void inicializarDiseño() {
        // Configuración del Panel
        this.setLayout(new GridLayout(2, 1));
        this.setOpaque(false);

        // 1. Etiqueta de la HORA (Grande y negrita)
        lblHora = new JLabel();
        lblHora.setHorizontalAlignment(SwingConstants.RIGHT);
        lblHora.setForeground(new Color(255, 255, 255)); // Color Blanco
        // Fuente Segoe UI (Estándar moderno de Windows), Negrita, Tamaño 28
        lblHora.setFont(new Font("Segoe UI", Font.BOLD, 28)); 
        
        // 2. Etiqueta de la FECHA (Más pequeña y delgada)
        lblFecha = new JLabel();
        lblFecha.setHorizontalAlignment(SwingConstants.RIGHT);
        lblFecha.setForeground(new Color(220, 220, 220)); // Gris muy claro
        // Fuente Segoe UI, Normal, Tamaño 14
        lblFecha.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        // Agregar etiquetas al panel
        this.add(lblHora);
        this.add(lblFecha);
    }

    private void iniciarReloj() {
        timer = new Timer(1000, e -> actualizarTiempo());
        timer.setInitialDelay(0); // Iniciar inmediatamente
        timer.start();
    }

    private void actualizarTiempo() {
        LocalDateTime ahora = LocalDateTime.now();
        
        // Formato de Hora: 08:30:45 PM
        lblHora.setText(ahora.format(DateTimeFormatter.ofPattern("hh:mm:ss a")));
        
        // Formato de Fecha: lunes, 14 de noviembre de 2025
        // "EEEE" es el día de la semana completo, "dd" día, "MMMM" mes completo
        String fechaFormateada = ahora.format(DateTimeFormatter.ofPattern("EEEE, d 'de' MMMM 'de' yyyy"));
        
        // Capitalizar la primera letra (Lunes en vez de lunes)
        fechaFormateada = fechaFormateada.substring(0, 1).toUpperCase() + fechaFormateada.substring(1);
        
        lblFecha.setText(fechaFormateada);
    }
}
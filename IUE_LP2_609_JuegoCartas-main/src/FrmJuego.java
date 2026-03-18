import java.awt.Color;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

public class FrmJuego extends JFrame {
    private JPanel pnlJugador1, pnlJugador2;
    private Jugador jugador1 = new Jugador();
    private Jugador jugador2 = new Jugador();
    private JTabbedPane tpJugadores;

    public FrmJuego() {
        setSize(500, 300);
        setTitle("Juguemos al Apuntado!");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JButton btnRepartir = new JButton("Repartir");
        btnRepartir.setBounds(10, 10, 100, 25);
        add(btnRepartir);

        JButton btnVerificar = new JButton("Verificar");
        btnVerificar.setBounds(120, 10, 100, 25);
        add(btnVerificar);

        tpJugadores = new JTabbedPane();
        tpJugadores.setBounds(10, 50, 470, 200);
        add(tpJugadores);

        pnlJugador1 = new JPanel();
        pnlJugador1.setBackground(new Color(0, 255, 0));
        pnlJugador2 = new JPanel();
        pnlJugador2.setBackground(new Color(0, 255, 255));

        tpJugadores.addTab("Martín Estrada Contreras", pnlJugador1);
        tpJugadores.addTab("Raúl Vidal", pnlJugador2);

        // eventos
        
        btnRepartir.addActionListener(e -> {
            repartir();
        });
        /* 
        btnRepartir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
               repartir();
            }
            
        });
        */

        btnVerificar.addActionListener(e -> {
            verificar();
        });

    }

    private void repartir() {
        jugador1.repartir();
        jugador2.repartir();
        jugador1.mostrar(pnlJugador1);
        jugador2.mostrar(pnlJugador2);
    }

    private void verificar(){
        // si no han repartido todavia no hago nada
        if (!jugador1.fueRepartido()) {
            JOptionPane.showMessageDialog(null, "primero toca repartir jeje");
            return;
        }

        Jugador jugador = (tpJugadores.getSelectedIndex() == 0) ? jugador1 : jugador2;
        String nombre = tpJugadores.getTitleAt(tpJugadores.getSelectedIndex());

        String grupos    = jugador.getGrupos();
        String escaleras = jugador.getEscaleras();
        int puntaje      = jugador.getPuntaje();

        String mensaje = "=== " + nombre + " ===\n\n";

        mensaje += "-- Grupos --\n";
        mensaje += grupos.isEmpty() ? "Ninguno\n" : grupos;

        mensaje += "\n-- Escaleras de color --\n";
        mensaje += escaleras.isEmpty() ? "Ninguna\n" : escaleras;

        mensaje += "\n-- Puntaje (cartas sueltas) --\n";
        mensaje += puntaje + " puntos\n";

        // comparo los dos puntajes y digo quien va ganando
        int p1 = jugador1.getPuntaje();
        int p2 = jugador2.getPuntaje();
        String nom1 = tpJugadores.getTitleAt(0);
        String nom2 = tpJugadores.getTitleAt(1);

        mensaje += "\n-- Quien va ganando --\n";
        if (p1 > p2)
            mensaje += nom1 + " va ganando con " + p1 + " puntos";
        else if (p2 > p1)
            mensaje += nom2 + " va ganando con " + p2 + " puntos";
        else
            mensaje += "van empatados con " + p1 + " puntos cada uno";

        JOptionPane.showMessageDialog(null, mensaje, "Verificar mano", JOptionPane.INFORMATION_MESSAGE);
    }

}

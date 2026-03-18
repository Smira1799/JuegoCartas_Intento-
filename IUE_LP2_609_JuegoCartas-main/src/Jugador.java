import java.util.Random;

import javax.swing.JPanel;

public class Jugador {

    private final int TOTAL_CARTAS = 10;
    private final int MARGEN_SUPERIOR = 10;
    private final int MARGEN_IZQUIERDA = 10;
    private final int DISTANCIA = 40;

    private Carta[] cartas = new Carta[TOTAL_CARTAS];
    private Random r = new Random();

    public void repartir() {
        // uso un arreglo pa llevar cuales indices ya saque y no repetir esto lo arregle 
        // pq en un mazo real no se puede repartir la misma carta dos veces, y con el metodo anterior a veces se quedaba 
        // repartiendo para siempre porque seguia saliendo la misma carta  
        boolean[] yaUsada = new boolean[52];
        int i = 0;
        while (i < cartas.length) {
            Carta c = new Carta(r);
            int idx = c.getIndice();
            if (!yaUsada[idx - 1]) {
                yaUsada[idx - 1] = true;
                cartas[i] = c;
                i++;
            }
        }
    }

    public boolean fueRepartido() {
        return cartas[0] != null;
    }

    public void mostrar(JPanel pnl) {
        pnl.setLayout(null);
        pnl.removeAll();
        int posicion = MARGEN_IZQUIERDA + DISTANCIA * (TOTAL_CARTAS - 1);
        for (Carta carta : cartas) {
            carta.mostrar(pnl, posicion, MARGEN_SUPERIOR);
            posicion -= DISTANCIA;
        }
        pnl.repaint();
    }

    public String getGrupos(){
        int[] contadores=new int[NombreCarta.values().length];

        for(Carta carta:cartas){
            contadores[carta.getNombre().ordinal()]++;
        }

        String resultado="";
        for(int i=0;i<contadores.length;i++){
            if(contadores[i]>=2){
                resultado+=Grupo.values()[contadores[i]]+" de "+NombreCarta.values()[i]+"\n";
            }
        }

        return resultado;
    }

    // esto me sirve para saber si una carta ya esta en una escalera
    private boolean estaEnEscalera(int nombreOrdinal, Pinta pinta) {
        // armo el arreglo con las cartas que hay de esa pinta
        boolean[] presente = new boolean[NombreCarta.values().length];
        for (Carta carta : cartas) {
            if (carta.getPinta() == pinta) {
                presente[carta.getNombre().ordinal()] = true;
            }
        }
        // recorro a ver si el ordinal cae dentro de una racha de 4 o mas
        for (int inicio = 0; inicio <= NombreCarta.values().length - 4; inicio++) {
            int largo = 0;
            for (int j = inicio; j < NombreCarta.values().length; j++) {
                if (presente[j]) largo++;
                else break;
            }
            if (largo >= 4 && nombreOrdinal >= inicio && nombreOrdinal < inicio + largo) {
                return true;
            }
        }
        return false;
    }

    public String getEscaleras() {
        String resultado = "";

        for (Pinta pinta : Pinta.values()) {
            // marco cuales cartas de esta pinta tengo
            boolean[] presente = new boolean[NombreCarta.values().length];
            for (Carta carta : cartas) {
                if (carta.getPinta() == pinta) {
                    presente[carta.getNombre().ordinal()] = true;
                }
            }

            // busco seguidas de 4 o mas pa ver si hay escalera
            int i = 0;
            while (i < presente.length) {
                if (presente[i]) {
                    int inicio = i;
                    while (i < presente.length && presente[i]) i++;
                    int largo = i - inicio;
                    if (largo >= 4) {
                        // armo el texto con los nombres de las cartas de la escalera
                        String cartas = "";
                        for (int j = inicio; j < inicio + largo; j++) {
                            cartas += NombreCarta.values()[j] + " ";
                        }
                        resultado += Grupo.values()[largo] + " de " + pinta +
                                     " (" + cartas.trim() + ")\n";
                    }
                } else {
                    i++;
                }
            }
        }

        return resultado;
    }

    public int getPuntaje() {
        // cuento cuantas veces aparece cada nombre pa saber si estan en grupo
        int[] contadores = new int[NombreCarta.values().length];
        for (Carta carta : cartas) {
            contadores[carta.getNombre().ordinal()]++;
        }

        int puntaje = 0;
        for (Carta carta : cartas) {
            int nombreOrdinal = carta.getNombre().ordinal();

            // si el contador es 2 o mas esta en grupo
            boolean enGrupo = contadores[nombreOrdinal] >= 2;

            // tambien reviso si esta en escalera con el metodo de arriba
            boolean enEscalera = estaEnEscalera(nombreOrdinal, carta.getPinta());

            if (!enGrupo && !enEscalera) {
                // las que no estan en nada les sumo el valor 
                switch (carta.getNombre()) {
                    case AS:
                    case JACK:
                    case QUEEN:
                    case KING:
                        puntaje += 10;
                        break;
                    case DOS:   puntaje += 2;  break;
                    case TRES:  puntaje += 3;  break;
                    case CUATRO: puntaje += 4; break;
                    case CINCO: puntaje += 5;  break;
                    case SEIS:  puntaje += 6;  break;
                    case SIETE: puntaje += 7;  break;
                    case OCHO:  puntaje += 8;  break;
                    case NUEVE: puntaje += 9;  break;
                    case DIEZ:  puntaje += 10; break;
                    default:    puntaje += 10; break;
                }
            }
        }
        return puntaje;
    }
}

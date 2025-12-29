package es.masanz.ut5.iceslide.model;

public class IceSlide {
    int[][] escenario;
    int filaJugador;
    int colJugador;
    boolean nivelCompletado;

    // TODO 01: Definicion de atributos

    public IceSlide(int altura, int anchura){
        // TODO 02: conscructor 1
        escenario= new int[altura][anchura];
        filaJugador=-1;
        colJugador=-1;
        nivelCompletado=false;
    }

    public IceSlide(int[][] escenario){
        // TODO 03: conscructor 2
        clonarEscenario(escenario);
        filaJugador=-1;
        colJugador=-1;
        nivelCompletado=false;
    }

    private void clonarEscenario(int[][] escenario) {
        // TODO 04: clonar la matriz facilitada sobre el atributo escenario
        int filas=escenario.length;
        int columnas=escenario[0].length;
        this.escenario=new int[filas][columnas];

        for (int i = 0; i <filas ; i++) {
            for (int j = 0; j <columnas ; j++) {
                this.escenario[i][j]=escenario[i][j];

            }

        }
    }

    private boolean encontrarJugador() {
        // TODO 05: localizar la celda tipo JUGADOR en el atributo escenario
        for (int i = 0; i <escenario.length ; i++) {
            for (int j = 0; j < escenario[0].length ; j++) {
                if (escenario[i][j]==Celda.JUGADOR.getValor()){
                    filaJugador=i;
                    colJugador=j;
                    return true;
                }
            }
        }
        return false;
    }

    public void moverJugador(int despFila, int despCol) {
        // TODO 06: desplazar el jugador siguiendo las reglas indicadas
        encontrarJugador();
        int newFila= filaJugador+despFila;
        int newCol= colJugador+despCol;

        if (newFila >= escenario.length || newCol >= escenario[0].length || newFila < 0 || newCol < 0){
            return;
        }
        int celdaDestino= escenario[newFila][newCol];
        if (celdaDestino==Celda.PARED.getValor()){
            return;
        }
        if (celdaDestino==Celda.HIELO.getValor()){
            if (!desplazarHielo(newFila,newCol,despFila,despCol)){
                return;
            }
        }
        escenario[filaJugador][colJugador]=Celda.VACIO.getValor();

        filaJugador = newFila;
        colJugador = newCol;

        if (escenario[filaJugador][colJugador]==Celda.CHARCO.getValor()){
            nivelCompletado=true;
        }

        escenario[filaJugador][colJugador] = Celda.JUGADOR.getValor();
    }

    private boolean desplazarHielo(int filaHielo, int colHielo, int despFila, int despCol) {
        // TODO 07: desplazar el bloque de hielo siguiendo las reglas indicadas
        int newFila= filaHielo+despFila;
        int newCol= colHielo+despCol;
        boolean movido= false;
        while(newFila>=0 && newFila<escenario.length && newCol >=0 && newCol <escenario[0].length && (escenario[newFila][newCol]==0 || escenario[newFila][newCol]==Celda.FUEGO.getValor())){
            boolean hayFuego = (escenario[newFila][newCol] == Celda.FUEGO.getValor());

            escenario[filaHielo][colHielo]=Celda.VACIO.getValor();
            if (hayFuego){
                escenario[newFila][newCol]=Celda.CHARCO.getValor();
                return true;
            }
            escenario[newFila][newCol]=Celda.HIELO.getValor();
            filaHielo=newFila;
            colHielo=newCol;
            newFila= filaHielo+despFila;
            newCol= colHielo+despCol;
            movido = true;

        }
        return movido;
    }

    public boolean completado(){
        // TODO 08: indicar si el nivel ha sido resuelto
        return nivelCompletado;
    }

    public int[][] getEscenario() {
        // TODO 09: devolver el objeto correspondiente

        return escenario;
    }
}

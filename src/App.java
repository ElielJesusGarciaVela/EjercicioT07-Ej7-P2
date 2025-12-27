public class App {
    public static final int FILAS = 4;
    public static final int COLUMNAS = 5;
    public static boolean gana = false;
    public static boolean pierde = false;

    public static void impirimirMapa(int[][] array) {
        for (int i = FILAS - 1; i >= 0; i--) {
            System.out.print(i + " |");
            for (int j = 0; j < COLUMNAS; j++) {
                if ((array[i][j] == 0))
                    System.out.print("  ");
                else if (array[i][j] == 1)
                    System.out.print("X");
                else if (gana || pierde && array[i][j] == 2)
                    System.out.print("*");
                else if (gana || pierde && array[i][j] == 3)
                    System.out.print("€");
            }
            System.out.println();
        }
        System.out.println("   -----------");
        System.out.print("   ");
        for (int j = 0; j < COLUMNAS; j++) {
            System.out.print(j + " ");
        }
        System.out.println();
    }
    public static boolean estaMinaCerca (int[][]array, int posicionX, int posicionY){
        if (/*Izquierda y derecha*/ array[posicionX-1][posicionY] == 2 || array[posicionX+1][posicionY] == 2 ||
            /*Arriba y abajo*/ array[posicionX][posicionY+1] == 2 || array[posicionX][posicionY-1] == 2 ||
            /*Esquinas arriba */ array[posicionX-1][posicionY+1] == 2 || array[posicionX+1][posicionY+1] == 2||
            /*Esquinas abajo */ array[posicionX-1][posicionY-1] == 2 || array[posicionX+1][posicionY-1] == 2)
            return true;
        return false;
    }
    public static void main(String[] args) throws Exception {
        // 1 = Nada
        // 2 = Mina
        // 3 = Tesoro
        System.out.println("¡BUSCA EL TESORO!");
        int[][] array;
        array = new int[FILAS][COLUMNAS];
        int filaMina = (int) (Math.random() * FILAS);
        int columnaMina = (int) (Math.random() * COLUMNAS);
        int filaTesoro = 0;
        int columnaTesoro = 0;
        do {
            filaTesoro = (int) (Math.random() * FILAS);
            columnaTesoro = (int) (Math.random() * COLUMNAS);
        } while (filaTesoro == filaMina && columnaTesoro == columnaMina);
        array[filaMina][columnaMina] = 2;
        array[filaTesoro][filaTesoro] = 3;
        impirimirMapa(array);
        
        int filaCasilla = 0;
        int columnaCasilla = 0;
        while (!gana && !pierde) {
            columnaCasilla = Integer.parseInt(System.console().readLine("Coordenada x: "));
            filaCasilla = Integer.parseInt(System.console().readLine("Coordenada y: "));
            if (array[filaCasilla][columnaCasilla] < 1) {
                array[filaCasilla][columnaCasilla] = 1;
                impirimirMapa(array);
                if (estaMinaCerca(array, filaCasilla, columnaCasilla)){
                    System.out.println("Cuidado, hay una mina cerca");
                }
            } else if (array[filaCasilla][columnaCasilla] == 1) {
                System.out.println("¡Ya has buscado aquí! Prueba otra casilla.");
                impirimirMapa(array);
            } else if (array[filaCasilla][columnaCasilla] == 2) {
                pierde = true;
                System.out.println("¡Mala suerte! Has pisado la mina y has perdido...");
                impirimirMapa(array);
            } else if (array[filaCasilla][columnaCasilla] == 3) {
                gana = true;
                System.out.println("¡Enhorabuena! Has encontrado el tesoro.");
                impirimirMapa(array);
            }
        }
    }
}

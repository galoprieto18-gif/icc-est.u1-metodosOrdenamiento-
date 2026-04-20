public class App {
    Run/Debug
        public static void main(String[] args) throws Exception {
            int [] numeros = {-5,10,2,0,7};
            runBubbleSort();
    }

    public stactic void runBubbleSort(){
        System.out.println("Metodo Burbuja");
        int [] numeros = {-5,10,2,0,7};
        //Instancia de la clase;
        BubbleSort bubblesort  = new BubbleSort();
        bubblesort.printArreglo(numeros);
        // bubblesort.sortAscendente(numeros);
        // bubblesort.sortDescendente(numeros);
        // bubblesort.printArreglo(numeros);
        bubblesort.printArreglo(numeros);


    }
}

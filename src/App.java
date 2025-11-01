public class App {
    public static void main(String[] args) throws Exception {
        //Numero por teclado y que muestre el num al reves
        //definir posicion para cada nunero y luego cambiarlos
        System.out.print("Por favor introduzca un numero ");
        int numero = Integer.parseInt(System.console().readLine());
        int al_reves=0;
        int numero_op= numero;

        while (numero_op > 0){  
        al_reves = (al_reves *10) + (numero_op % 10);
        numero_op/= 10;
        }

        System.out.println("----------------------------");
        System.out.println("Si le damos la vuelta al "+numero);
        System.out.println("Tenemos el "+al_reves);

    }
}

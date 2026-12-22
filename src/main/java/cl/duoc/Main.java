package cl.duoc;

import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        GestionVinilos listaMaestra = new GestionVinilos();
        List<Vinilo> lista = listaMaestra.listar();

        Vinilo vin = new Vinilo(1234, "Paramore", "Riot!", "Rock alternativo", 21990, 4);
        Vinilo vin1 = new Vinilo(1232, "Daft Punk", "Discovery", "Electrónica", 25990, 2);

        String menu = """
                *=*=*=* DISQUERA *=*=*=*
                
                1. Registrar nuevo vinilo
                2. Buscar por código
                3. Ver todo el catálogo
                4. Salir
                
                *=*=*=*=*=*=*=*=*=*=*=*=*
                """;
        boolean continuar = true;
        while(continuar){
            System.out.println(menu);
            int opcion = Integer.parseInt(scan.nextLine());

            switch (opcion){
                case 1:

            }
        }

    }
}
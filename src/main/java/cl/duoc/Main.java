package cl.duoc;

import cl.duoc.model.GestionVinilos;
import cl.duoc.model.Vinilo;
import jdk.swing.interop.SwingInterOpUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        GestionVinilos listaMaestra = new GestionVinilos();


        Vinilo vin = new Vinilo(1234, "Paramore", "Riot!", "Rock alternativo", 21990, 4);
        Vinilo vin1 = new Vinilo(1232, "Daft Punk", "Discovery", "Electrónica", 25990, 2);


        listaMaestra.añadirEnLista(vin);

        listaMaestra.añadirEnLista(vin1);
        String menu1 = """
                *=*=*=* DISQUERA *=*=*=*
                
                1. Registrar nuevo vinilo
                2. Buscar por código
                3. Ver todo el catálogo
                4. Actualizar Campos
                5. Revisar Stock
                6. Eliminar Vinilo
                7. Búsqueda avanzada
                
                0. Salir
                
                *=*=*=*=*=*=*=*=*=*=*=*=*
                
                Ingrese una opción: 
                """;

        String menu2 = """ 
            
            *=*=*=* ACTUALIZAR CAMPOS *=*=*=*
            
            Ingrese el código del Vinilo que desea actualizar:
    
            """;
        String menu3 = """ 
            *=*=*=* ACTUALIZAR CAMPOS *=*=*=*
    
            1. Código
            2. Artista
            3. Album
            4. Género
            5. Precio 
            6. Stock
    
            0. Volver al menú principal
    
            *=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*
            Seleccione el campo que desea actualizar:
                    
            """;
        String menu4 = """
                *=*=*=*=*=* BÚSQUEDA AVANZADA *=*=*=*=*=*
                
                1. Búsqueda por Artista
                2. Búsqueda por Album
                3. Búsqueda por Género
                
                0. Volver al menú principal
                
                Ingrese una opción:
                """;

            boolean continuar = true;
            while(continuar){
                System.out.println(menu1);

                try {

                    int opcion = Integer.parseInt(scan.nextLine());
                    switch (opcion) {
                        case 0:
                            System.out.println("BYE BYE");
                            continuar = false;
                            break;

                        case 1:

                            System.out.println("*=*=*=*=*=* Bienvenido al sistema de registro de Vinilos *=*=*=*=*=*");
                            System.out.println("Ingrese los datos solicitados a continuación: ");
                            System.out.println("Código: ");

                            int codigo = Integer.parseInt(scan.nextLine());
                                        System.out.println("Artista: ");
                            String artista = scan.nextLine();
                                        System.out.println("Album: ");
                            String nombreAlbum = scan.nextLine();
                                        System.out.println("Género: ");
                            String generoMusical = scan.nextLine();
                                        System.out.println("Precio: ");
                            double precioVenta = Double.parseDouble(scan.nextLine());
                                        System.out.println("Stock: ");
                            int stockDisp = Integer.parseInt(scan.nextLine());


                            if(listaMaestra.registrarNuevo(codigo, artista, nombreAlbum, generoMusical, precioVenta, stockDisp)){
                                System.out.println("*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*");
                                System.out.println("Vinilo registrado con éxito. ");
                                System.out.println("*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*");
                            }else{
                                System.out.println("*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*");
                                System.out.println("No se ha podido realizar el registro. ");
                                System.out.println("*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*");
                            }

                            break;

                        case 2:
                            System.out.println("Ingrese código para buscar: ");
                            int codigo2 = Integer.parseInt(scan.nextLine());
                            Vinilo vin2 = listaMaestra.buscarCod(codigo2);
                            if(vin2 != null){
                                System.out.println("*=*=* Vinilo encontrado *=*=*");
                                System.out.println(vin2);
                            }else{
                                System.out.println("No se ha encontrado el código solicitado.");
                            }
                            break;
                        case 3:

                            for(Vinilo vinilo : listaMaestra.verCatalogo()){
                                System.out.println();
                                System.out.println(vinilo);
                                System.out.println();
                            }
                            break;

                        case 4:
                            System.out.println(menu2);
                            int codigoBuscar = Integer.parseInt(scan.nextLine());
                            Vinilo vin3 = listaMaestra.buscarCod(codigoBuscar);
                            if(vin3 == null){
                                System.out.println("Error de Búsqueda. Inténtelo nuevamente.");
                                break;
                            }

                            System.out.println("Vinilo Encontrado: \n"+vin3.getNombreAlbum());
                            boolean continuar2 = true;
                            while(continuar2) {

                                System.out.println(menu3);
                                int opcion2 = Integer.parseInt(scan.nextLine());
                                switch (opcion2) {
                                    case 1:

                                        System.out.println("Nuevo código: ");
                                        int codigo3 = Integer.parseInt(scan.nextLine());
                                        listaMaestra.actualizarCodigo(vin3, codigo3);
                                        break;

                                    case 2:
                                        System.out.println("Nuevo Artista: ");
                                        System.out.println(listaMaestra.actualizarArtista(vin3, scan.nextLine())
                                                ?"Artista actualizado correctamente."
                                                :"No se ha podido realizar la actualización. Inténtelo nuevamente");
                                        break;

                                    case 3:
                                        System.out.println("Nuevo Album: ");
                                        System.out.println(listaMaestra.actualizarAlbum(vin3, scan.nextLine())
                                                ?"Album actualizado correctamente."
                                                :"No se ha podido realizar la actualización. Inténtelo nuevamente");
                                        break;

                                    case 4:
                                        System.out.println("Nuevo Género: ");
                                        System.out.println(listaMaestra.actualizarGenero(vin3, scan.nextLine())
                                                ?"Género actualizado correctamente."
                                                :"No se ha podido realizar la actualización. Inténtelo nuevamente");
                                        break;

                                    case 5:
                                        System.out.println("Nuevo Precio: ");
                                        System.out.println(listaMaestra.actualizarPrecio(vin3, Double.parseDouble(scan.nextLine()))
                                                ?"Precio actualizado correctamente."
                                                :"No se ha podido realizar la actualización. Inténtelo nuevamente");
                                        break;

                                    case 6:
                                        System.out.println("Nuevo Stock: ");
                                        System.out.println(listaMaestra.actualizarStock(vin3, Integer.parseInt(scan.nextLine()))
                                                ?"Stock actualizado correctamente"
                                                :"No se ha podido realizar la actualización. Inténtelo nuevamente");
                                        break;

                                    case 0:
                                        continuar2 = false;
                                        break;
                                }
                            }
                            break;

                        case 5:
                            List<Vinilo> revisarStock = listaMaestra.revisarStock();
                            if(!revisarStock.isEmpty()){
                                for(Vinilo vinilos : revisarStock){

                                    System.out.println("NECESITA REPOSICIÓN: \nArtista: "+vinilos.getArtista()+
                                            "\nAlbum: "+vinilos.getNombreAlbum()+
                                            "\nStock actual: "+vinilos.getStockDisp());
                                }
                            }else{
                                System.out.println("Ningún disco necesita reposición.");
                            }
                            break;
                        case 6:
                            System.out.println("*=*=*=*=*=*=*=*=*=*=*=*");
                            System.out.println("     ELIMINAR VINILO");
                            System.out.println("*=*=*=*=*=*=*=*=*=*=*=*");
                            System.out.println("Ingrese el código del vinilo que desea eliminar: ");
                            int codigo3 = Integer.parseInt(scan.nextLine());
                            listaMaestra.eliminarVinilo(listaMaestra.buscarCod(codigo3));
                            break;

                        case 7:
                            boolean continuar3 = true;
                            while(continuar3){
                                System.out.println(menu4);
                                int opcion2 = Integer.parseInt(scan.nextLine());
                                switch(opcion2){
                                    case 1:
                                        System.out.println("Ingrese el nombre del artista: ");
                                        List<Vinilo> encontrado = listaMaestra.buscarPorArtista(scan.nextLine());
                                        if(encontrado.isEmpty()){
                                            System.out.println("No se ha encontrado material relacionado a ese artista.");
                                            break;
                                        }
                                        System.out.println("Vinilos encontrados: ");
                                        for(Vinilo vin4 : encontrado){
                                            System.out.println(vin4);
                                        }break;

                                    case 2:
                                        System.out.println("Ingrese el nombre del album: ");
                                        List<Vinilo> encontrado2 = listaMaestra.buscarPorAlbum(scan.nextLine());
                                        if(encontrado2.isEmpty()){
                                            System.out.println("No se ha encontrado un album con ese nombre.");
                                            break;
                                        }
                                        for(Vinilo vin4 : encontrado2){
                                            System.out.println("Album hallado: ");
                                            System.out.println(vin4);
                                        }
                                        break;
                                    case 3:
                                        System.out.println("Ingrese género: ");
                                        List<Vinilo> encontrado3 = listaMaestra.buscarPorGenero(scan.nextLine());
                                        if(encontrado3.isEmpty()){
                                            System.out.println("No se ha encontrado un album relacionado a ese género.");
                                            break;
                                        }
                                        for(Vinilo vin4 : encontrado3){
                                            System.out.println("Album hallado: ");
                                            System.out.println(vin4);
                                        }
                                        break;
                                    case 0:
                                        continuar3 = false;
                                        break;
                                }

                            }
                    }
                }catch(NumberFormatException e ){
                    System.out.println("ERROR. Solo se admite formato numérico.");
                }catch(IllegalArgumentException ex){
                    System.out.println("ERROR. Valor ingresado inválido.\nVerifique que cumple con las condiciones y vuelva a intentarlo.");
                }
            }

        }
}

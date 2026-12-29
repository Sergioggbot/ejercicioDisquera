package cl.duoc;

import cl.duoc.model.GestionVinilos;
import cl.duoc.model.Vinilo;
import jdk.swing.interop.SwingInterOpUtils;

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
                
                0. Salir
                
                *=*=*=*=*=*=*=*=*=*=*=*=*
                """;

        boolean continuar = true;
        while(continuar){
            System.out.println(menu1);
            System.out.println("Ingrese una opcion: ");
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
                            System.out.println("*=*=* Vinilo encontrado *=*=*\nArtista: " + vin2.getArtista() + "\nAlmbum: " + vin2.getNombreAlbum() +
                                    "\nGénero: " + vin2.getGeneroMusical() + "\nPrecio: "+ vin2.getPrecioVenta() + "\nStock disponible: " + vin2.getStockDisp());
                        }else{
                            System.out.println("No se ha encontrado el código solicitado.");
                        }
                        break;
                    case 3:

                        for(Vinilo vinilo : listaMaestra.verCatalogo()){
                            System.out.println("");
                            System.out.println("=*=*=*=*=*=*=*==*=*=*=*=*" +
                                    "\nArtista: " + vinilo.getArtista() +
                                    "\nAlmbum: " + vinilo.getNombreAlbum() +
                                    "\nGénero: " + vinilo.getGeneroMusical() +
                                    "\nPrecio: " + vinilo.getPrecioVenta() +
                                    "\nStock disponible: " + vinilo.getStockDisp()+
                                    "\nCódigo: " + vinilo.getCodigo()+
                                    "\n*=*=*=*=*=*=*=*=*=*=*");
                            System.out.println("");
                        }
                        break;

                    case 4:
                        /*
                        System.out.println("Ingresa el código del disco que quieres actualizar: ");
                        int codigoB = Integer.parseInt(scan.nextLine());
                        Vinilo actualizar = listaMaestra.buscarCod(codigoB);
                        if(actualizar == null) {
                            System.out.println("No se ha encontrado el vinilo solicitado.");
                            break;
                        }else{

                            System.out.println("Ingresa el nuevo stock disponible: ");
                            int stockNuevo = Integer.parseInt(scan.nextLine());

                            if(!listaMaestra.actualizarStock(actualizar, stockNuevo)){
                                System.out.println("El stock ingresado es debe ser mayor a 0.");
                                break;
                            }
                            System.out.println("Stock actualizado correctamente.");
                        }
                        break;

                         */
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
                }
            }catch(NumberFormatException e ){
                System.out.println("ERROR. Solo se admite formato numérico.");
            }catch(IllegalArgumentException ex){
                System.out.println("ERROR. Valor ingresado inválido.\nVerifique que cumple con las condiciones y vuelva a intentarlo.");
            }
        }

    }
}

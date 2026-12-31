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

	String menu2 = """ 
		
		*=*=*=* Actualizar Campos *=*=*=*
		
		Ingrese el código del Vinilo que desea actualizar:

		""";
	String menu3 = """ 
		*=*=*=* Actualizar Campos *=*=*=*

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
                                    String artista2 = scan.nextLine();
                                    listaMaestra.actualizarArtista(vin3, artista2);
                                    break;

                                case 3:
                                    System.out.println("Nuevo Album: ");
                                    String album = scan.nextLine();
                                    listaMaestra.actualizarAlbum(vin3, album);
                                    break;

                                case 4:
                                    System.out.println("Nuevo Género: ");
                                    String genero = scan.nextLine();
                                    listaMaestra.actualizarGenero(vin3, genero);
                                    break;

                                case 5:
                                    System.out.println("Nuevo Precio: ");
                                    double precio = Double.parseDouble(scan.nextLine());
                                    listaMaestra.actualizarPrecio(vin3, precio);
                                    break;

                                case 6:
                                    System.out.println("Nuevo Stock: ");
                                    int stock = Integer.parseInt(scan.nextLine());
                                    listaMaestra.actualizarStock(vin3, stock);
                                    break;

                                case 0:
                                    continuar2 = false;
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
                }
            }catch(NumberFormatException e ){
                System.out.println("ERROR. Solo se admite formato numérico.");
            }catch(IllegalArgumentException ex){
                System.out.println("ERROR. Valor ingresado inválido.\nVerifique que cumple con las condiciones y vuelva a intentarlo.");
            }
        }

    }
}

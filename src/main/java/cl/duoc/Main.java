package cl.duoc;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        GestionVinilos listaMaestra = new GestionVinilos();
        List<Vinilo> lista = listaMaestra.listar();

        Vinilo vin = new Vinilo(1234, "Paramore", "Riot!", "Rock alternativo", 21990, 4);
        Vinilo vin1 = new Vinilo(1232, "Daft Punk", "Discovery", "Electrónica", 25990, 2);

        listaMaestra.registrarVinilo(vin);
        listaMaestra.registrarVinilo(vin1);


        for(Vinilo vini : lista){
            System.out.println("Nombre Album: "+vini.getNombreAlbum()+"\nArtista: "+vini.getArtista()+" \n");
        }

    }
}
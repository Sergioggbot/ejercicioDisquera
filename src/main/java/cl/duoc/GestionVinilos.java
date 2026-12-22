package cl.duoc;

import java.util.ArrayList;
import java.util.List;

public class GestionVinilos{
    List<Vinilo> lista = new ArrayList<>();




    public void registrarVinilo(Vinilo vin){
        for(Vinilo vinilo: lista){
            if(vinilo.getCodigo() == vin.getCodigo())throw new IllegalArgumentException("ERROR. El código ya se encuentra registrado");
        }
        lista.add(vin);
    }
    public List<Vinilo> listar(){
        return this.lista;
    }

    public void eliminarPorCod(int codigo){
        List<Vinilo> encontrado = new ArrayList<>();
        for(Vinilo vin : lista){
            if(vin.getCodigo() != codigo) {
                encontrado.add(vin);
            }
        }
        lista = encontrado;

    }
    public boolean buscarPorCod(int codigo){
        boolean encontrado = false;
        for (Vinilo vinilo : lista){
            if(vinilo.getCodigo() == codigo) {
                System.out.println("*=*=* Vinilo encontrado *=*=* \n" + vinilo.getArtista() + "Artista: " + vinilo.getArtista() + "\nAlmbum: " + vinilo.getNombreAlbum() +
                        "\nGénero: " + vinilo.getGeneroMusical() + "\nPrecio: " + vinilo.getPrecioVenta() + "\nStock disponible: " + vinilo.getStockDisp());
                encontrado = true;
            }
        }
        if(!encontrado)System.out.println("*=*=* VINILO NO ENCONTRADO *=*=*\nVerifica que el código esté bien escrito.");
        return encontrado;
    }
    public Vinilo buscarCod(int codigo){
        for(Vinilo vinilo : lista){
            if(vinilo.getCodigo() == codigo){
                System.out.println("*=*=* Vinilo encontrado *=*=*\nArtista: " + vinilo.getArtista() + "\nAlmbum: " + vinilo.getNombreAlbum() +
                        "\nGénero: " + vinilo.getGeneroMusical() + "\nPrecio: " + vinilo.getPrecioVenta() + "\nStock disponible: " + vinilo.getStockDisp());
                return vinilo;
            }
        }return null;
    }
    public void verCatalogo(){
        for(Vinilo vinilo : lista){
            System.out.println("");
            System.out.println("=*=*=*=*=*=*=*==*=*=*=*=*\nArtista: " + vinilo.getArtista() + "\nAlmbum: " + vinilo.getNombreAlbum() +
                    "\nGénero: " + vinilo.getGeneroMusical() + "\nPrecio: " + vinilo.getPrecioVenta() + "\nStock disponible: " + vinilo.getStockDisp()+"\n*=*=*=*=*=*=*=*=*=*=*");
            System.out.println("");
        }
    }
    public void actualizarPorCod(int codigo, int stockDisp){
        Vinilo vin = buscarCod(codigo);
        if(vin != null) {
            vin.setStockDisp(stockDisp);
        }
        else{
            System.out.println("ERROR. Código inválido");
        }

    }



}

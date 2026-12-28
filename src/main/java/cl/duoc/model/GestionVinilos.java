package cl.duoc.model;

import java.util.ArrayList;
import java.util.List;

public class GestionVinilos{
    List<Vinilo> lista = new ArrayList<>();



    public void registrarNuevo(int codigo, String artista, String nombreAlbum, String generoMusical, double precioVenta, int stockDisp){
	    Vinilo newVin = new Vinilo(int codigo, String artista, String nombreAlbum, String generoMusical, double preicoVenta, int stockDisp);
	    añadirEnLista(newVin);
    }

    public void añadirEnLista(Vinilo vin){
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

    public Vinilo buscarCod(int codigo){
        for(Vinilo vinilo : lista){
            if(vinilo.getCodigo() == codigo){
                System.out.println("*=*=* Vinilo encontrado *=*=*\nArtista: " + vinilo.getArtista() + "\nAlmbum: " + vinilo.getNombreAlbum() +
                        "\nGénero: " + vinilo.getGeneroMusical() + "\nPrecio: " + vinilo.getPrecioVenta() + "\nStock disponible: " + vinilo.getStockDisp());
                return vinilo;
            }
        }return null;
    }
    public List<Vinilo> verCatalogo(){
        return lista;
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
    public List<Vinilo> revisarStock(){
        List<Vinilo> reponer = new ArrayList<>();
        for(Vinilo vin : lista){
            if(vin.getStockDisp() <= 2){
                reponer.add(vin);
            }
        }return reponer;
    }
}

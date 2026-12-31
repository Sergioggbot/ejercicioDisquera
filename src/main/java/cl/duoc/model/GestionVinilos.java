package cl.duoc.model;

import java.util.ArrayList;
import java.util.List;

public class GestionVinilos{
    List<Vinilo> lista = new ArrayList<>();



    public boolean registrarNuevo(int codigo, String artista, String nombreAlbum, String generoMusical, double precioVenta, int stockDisp){
	    Vinilo newVin = new Vinilo(codigo, artista, nombreAlbum, generoMusical, precioVenta, stockDisp);
        if(newVin != null){
            añadirEnLista(newVin);
            return true;
        }else{
            return false;
        }

    }
    public boolean eliminarVinilo(Vinilo vin){
        if(vin == null){
            return false;
        }else{
        lista.remove(vin);
        return true;
        }
    }



    public boolean añadirEnLista(Vinilo vin) {
        if(vin == null)return false;
        for(Vinilo vin2 : lista){
            if(vin2.getCodigo() == vin.getCodigo())return false;
        }
        lista.add(vin);
        return true;
    }
    public List<Vinilo> listar(){
        return this.lista;
    }

    public List<Vinilo> verCatalogo(){
        return lista;
    }


    public List<Vinilo> revisarStock(){
        List<Vinilo> reponer = new ArrayList<>();
        for(Vinilo vin : lista){
            if(vin.getStockDisp() <= 2){
                reponer.add(vin);
            }
        }return reponer;
    }

    //ACTUALIZAR CAMPOS
    public boolean actualizarStock(Vinilo vin, int stockDisp) {
        if(vin == null)return false;
        if(stockDisp <= 0)return false;
        vin.setStockDisp(stockDisp);
        return true;
    }
    public boolean actualizarArtista(Vinilo vin, String artista){
        if(vin == null)return false;
        if(artista.isBlank())return false;
        vin.setArtista(artista);
        return true;
    }
    public boolean actualizarCodigo(Vinilo vin, int codigo){
        if(vin == null)return false;
        if(codigo <= 0)return false;
        vin.setCodigo(codigo);
        return true;
    }
    public boolean actualizarAlbum(Vinilo vin, String album){
        if(vin == null)return false;
        if(album.isBlank())return false;
        vin.setNombreAlbum(album);
        return true;
    }
    public boolean actualizarGenero(Vinilo vin, String genero){
        if(vin == null)return false;
        if(genero.isBlank())return false;
        vin.setNombreAlbum(genero);
        return true;
    }
    public boolean actualizarPrecio(Vinilo vin, double precio){
        if(vin == null)return false;
        if(precio <= 0)return false;
        vin.setPrecioVenta(precio);
        return true;
    }
    //ACTUALIZAR CAMPOS
    //BÚSQUEDA SEGUN ATRIBUTO
    
    public Vinilo buscarCod(int codigo){
        for(Vinilo vinilo : lista){
            if(vinilo.getCodigo() == codigo){
                return vinilo;
            }
        }return null;
    }
    public List<Vinilo> buscarPorArtista(String artista){
        List<Vinilo>artistaEncontrado= new ArrayList<>();
        if(artista == null || artista.isBlank())return artistaEncontrado;
        for(Vinilo vin : lista){
            if(vin.getArtista().equalsIgnoreCase(artista.trim())){
                artistaEncontrado.add(vin);
            }
        }
        return artistaEncontrado;
    }
    public List<Vinilo> buscarPorAlbum(String album){
    	List<Vinilo> albumEncontrado = new ArrayList<>();
	    if(album == null || album.isBlank())return albumEncontrado;
	    for(Vinilo vin : lista){
		    if(vin.getNombreAlbum().equalsIgnoreCase(album.trim())){
			    albumEncontrado.add(vin);
		    }
	    }return albumEncontrado;
    }
    public List<Vinilo> buscarPorGenero(String genero){
    	List<Vinilo> generoEncontrado = new ArrayList<>();
	    if(genero == null || genero.isBlank())return generoEncontrado;
	    for(Vinilo vin : lista){
		    if(vin.getGeneroMusical().equalsIgnoreCase(genero.trim())){
			    generoEncontrado.add(vin);
		    }
	    }return generoEncontrado;
    }

    //BÚSQUEDA SEGUN ATRIBUTO

}


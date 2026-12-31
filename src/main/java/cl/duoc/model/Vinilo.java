package cl.duoc.model;

public class Vinilo {
    private int codigo;
    private String artista;
    private String nombreAlbum;
    private String generoMusical;
    private double precioVenta;
    private int stockDisp;

    public Vinilo(int codigo, String artista, String nombreAlbum, String generoMusical, double precioVenta, int stockDisp){
        setCodigo(codigo);
        setArtista(artista);
        setNombreAlbum(nombreAlbum);
        setGeneroMusical(generoMusical);
        setPrecioVenta(precioVenta);
        setStockDisp(stockDisp);
    }
    public Vinilo(){}
    public int getCodigo(){
        return this.codigo;
    }
    public String getArtista(){
        return this.artista;
    }
    public String getNombreAlbum(){
        return this.nombreAlbum;
    }
    public String getGeneroMusical(){
        return this.generoMusical;
    }
    public double getPrecioVenta(){
        return this.precioVenta;
    }
    public int getStockDisp(){
        return this.stockDisp;
    }
    public void setCodigo(int codigo){
        if(codigo < 0)throw new IllegalArgumentException("ERROR. Formato de código inválido. Debe ser mayor a 0");
        this.codigo = codigo;
    }
    public void setArtista(String artista){
        if(artista == null || artista.isBlank())throw new IllegalArgumentException("ERROR. Campo de texto inválido.");
        this.artista = artista;
    }
    public void setNombreAlbum(String nombreAlbum){
        if(nombreAlbum == null || nombreAlbum.isBlank())throw new IllegalArgumentException("ERROR. Campo de texto inválido.");
        this.nombreAlbum = nombreAlbum;
    }
    public void setGeneroMusical(String generoMusical){
        if(generoMusical == null || generoMusical.isBlank())throw new IllegalArgumentException("ERROR. Campo de texto inválido.");
        this.generoMusical = generoMusical;
    }
    public void setPrecioVenta(double precio){
        if(precio < 0)throw new IllegalArgumentException("ERROR. Precio de venta inválido.");
        this.precioVenta = precio;
    }
    public void setStockDisp(int stock){
        if(stock < 0)throw new IllegalArgumentException("ERROR. Stock inválido.");
        this.stockDisp = stock;
    }

    @Override
    public String toString() {
        return  "*=*=*=*=*=*=*=*=*=*=*=*=*=*=*"+
                "\nCódigo: " + codigo +
                "\nArtista: " + artista +
                "\nAlbum: " + nombreAlbum +
                "\nGénero: " + generoMusical +
                "\nPrecio: " + precioVenta +
                "\nStock: " + stockDisp+
                "\n*=*=*=*=*=*=*=*=*=*=*=*=*=*=*";
    }
}

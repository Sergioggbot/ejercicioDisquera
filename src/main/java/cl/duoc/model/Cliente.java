package cl.duoc.model;

public abstract class Cliente {
    private int rut;
    private String nombre;
    private String apellido;
    private String ciudad;

    public Cliente(int rut, String nombre, String apellido, String ciudad){
        setRut(rut);
        setNombre(nombre);
        setApellido(apellido);
        setCiudad(ciudad);
    }

    public int getRut() {
        return rut;
    }

    public void setRut(int rut) {
        if(rut > 0) this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if(nombre == null || nombre.isBlank()) System.out.println("Nombre inválido.");
        else{
            this.nombre = nombre;
        }
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        if(apellido == null || apellido.isBlank()){
            System.out.println("Apellido inválido.");
        }else{
        this.apellido = apellido;
        }
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        if(ciudad == null || ciudad.isBlank()){
            System.out.println("Ciudad inválida");
        }else{
            this.ciudad = ciudad;
        }
    }
}

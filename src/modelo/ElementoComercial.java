package modelo;

public abstract class ElementoComercial <K> implements Identificable <K> {

    protected String codigo;
    protected String nombre;
    protected double precioBase;
    protected K categoria;

    public ElementoComercial(String codigo, String nombre, double precioBase, K categoria){

        this.codigo=codigo;
        this.categoria=categoria;
        this.nombre=nombre;
        this.precioBase=precioBase;


    }

    @Override
    public String getCodigo() {
        return codigo;
    }

    @Override
    public K getCategoria() {
        return categoria;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    public double getPrecioBase() {
        return precioBase;
    }


    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setCategoria(K categoria) {
        this.categoria = categoria;
    }

    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }





}

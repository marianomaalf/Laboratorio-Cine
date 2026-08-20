package modelo;

public class FuncionPelicula extends ElementoComercial <TipoFormato> {

    private int sala;
    private int duracionMinutos;
    private int capacidadTotal;
    private int asientosOcupados;


    public FuncionPelicula(String codigo, String nombre, double precioBase, TipoFormato categoria, int sala, int capacidadTotal, int duracionMinutos) {
        super(codigo, nombre, precioBase, categoria);
        this.sala = sala;
        this.capacidadTotal = capacidadTotal;
        this.duracionMinutos = duracionMinutos;
        this.asientosOcupados = 0;
    }


    public int getSala() {
        return sala;
    }

    public void setSala(int sala) {
        this.sala = sala;
    }

    public int getAsientosOcupados() {
        return asientosOcupados;
    }

    public void setAsientosOcupados(int asientosOcupados) {
        this.asientosOcupados = asientosOcupados;
    }

    public int getCapacidadTotal() {
        return capacidadTotal;
    }

    public void setCapacidadTotal(int capacidadTotal) {
        this.capacidadTotal = capacidadTotal;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(int duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }

    public int getAsientosDisponibles(){

        return capacidadTotal-asientosOcupados;

    }



    public boolean venderBoletos(int cantidad) {

        if (cantidad > 0 && cantidad <= getAsientosDisponibles()) {
            this.asientosOcupados += cantidad;
            return true;
        }

        return false;

    }


    @Override
    public double calcularPrecio() {

        return switch (categoria) {
            case DOS_D -> precioBase;
            case TRED_D -> precioBase + 1000;
            case IMAX -> precioBase + 2000;
            case VIP -> precioBase + 3000;
        };

    }


        @Override
    public String getDetalle(){

        return String.format("Codigo: %s\n Pelicula: %s\n Formato: %s\n Sala: %d\n Duracion: %d minutos \n Butacas: %d / %d\n Precio: $%.2f",
         codigo, nombre, categoria, sala, duracionMinutos, getAsientosDisponibles(), capacidadTotal, calcularPrecio());

        }



}




package Backend;

import java.util.*;


public class Restaurante {
    private String nombre;
    private List<Producto> menu;
    private List<Comanda> comandasActivas;
    private List<Mesero> plantillaMeseros;

    public Restaurante(String nombre){
        menu = new ArrayList<>();
        comandasActivas = new ArrayList<>();
        plantillaMeseros = new ArrayList<>();
        this.nombre=nombre;
        System.out.println("Restaurante creado");
    }

    public String getNombre(){
        return nombre;
    }
    public List<Comanda> getComandasActivas() {
        return comandasActivas;
    }

    public void darDeAltaProducto(Producto producto){
        menu.add(producto);
        System.out.println("producto dado de alta");
    }

    public void darDeBajaProducto(Producto producto){
        menu.remove(producto);
    }

    public void registrarMesero(Mesero mesero){
        plantillaMeseros.add(mesero);
    }

    public Comanda abrirNuevaComanda (Mesero mesero){
        Comanda nueva = new Comanda(mesero);
        comandasActivas.add(nueva);
        return nueva;
    }

    public boolean mandarComandaACaja(int idComanda){
        System.out.println("Buscando ID: " + idComanda + " | Comandas activas en lista: " + this.comandasActivas.size());
        Optional<Comanda> encontrada = this.comandasActivas.stream().filter(c->c.getIdComanda() == idComanda).findFirst();
        System.out.println("0");
        if (encontrada.isPresent()) {
            Comanda c = encontrada.get();
            System.out.println("1");
            c.cerrarComanda();
            System.out.println("2");
            //Caja.getInstance().cobrarComanda(c);
            System.out.println("3");
            //this.comandasActivas.remove(c);
            System.out.println("4");
            return true;
            
        }
        return false;

    }


    public List<Producto> getMenuClonado(){
        List<Producto> duplicado = new ArrayList<>();
        duplicado.addAll(menu);
        return duplicado;
    }
}

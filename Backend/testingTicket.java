package Backend;

public class testingTicket {

    public static void main(String[] args) {
        
        Restaurante test = new Restaurante("Papoi");
        Mesero mesero1 = new Mesero("Pedrito");
        Producto p1 = new Platillo("pollo", 150, 20, 250);
        Producto p2 = new Bebida("coca", 35, 125, false);

        test.darDeAltaProducto(p1);
        test.darDeAltaProducto(p2);

        test.registrarMesero(mesero1);
        Comanda c1 = test.abrirNuevaComanda(mesero1);
        c1.agregarProducto(p1);
        c1.agregarProducto(p2);
        c1.agregarProducto(p2);

        test.mandarComandaACaja(c1.getIdComanda());
        System.out.println("Comanda impresa y cerrada");
        
    }
    
}

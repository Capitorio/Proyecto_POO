package Backend;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
public class Caja {
    private static Caja instance=null;
    private ArrayList<Comanda>comandasCobradas;
    private double totalCaja;


    private Caja(){
        this.comandasCobradas= new ArrayList<>();
        this.totalCaja=0.0;
    }

    public double getTotalCaja() {
        return totalCaja;
    }

    public static Caja getInstance(){
        if(instance ==null){
            instance = new Caja();
        }
        return instance;
    }

    public void cobrarComanda(Comanda comanda){
    
        comandasCobradas.add(comanda);
        this.totalCaja+=comanda.calcularTotal();
    
        StringBuilder sb = new StringBuilder();
    

        
            sb.append("========================================\n");
            sb.append("          RESTAURANTE PRUEBA            \n");
            sb.append("          RFC: RGU123456789             \n");
            sb.append("========================================\n");
            sb.append(String.format("Comanda #: %-5d   Fecha: %s\n", comanda.getIdComanda(), LocalDate.now()));
            sb.append(String.format("Mesero:    %-20s\n", comanda.getMesero()));
            sb.append("----------------------------------------\n");

            
            sb.append(String.format("%-27s %11s\n", "CANT PRODUCTO", "TOTAL"));
            for (Producto p : comanda.getProductosClonados()) {
            sb.append(String.format("1x %-23s $%8.2f\n", p.getNombre(), p.getPrecio()));
            }
            sb.append("----------------------------------------\n");    
            sb.append(String.format("%-25s $%10.2f\n", "SUBTOTAL:", comanda.calcularTotal()));
            sb.append(String.format("%-25s $%10.2f\n", "IVA (16%):", comanda.calcularTotal()*0.16));
            sb.append(String.format("%-25s $%10.2f\n", "TOTAL A PAGAR:", comanda.calcularTotal()*1.16));
            sb.append("========================================\n");
            sb.append("      ¡Gracias por su visita!           \n");
            sb.append("     Conserve este ticket de consumo    \n");
            sb.append("----------------------------------------\n");

            sb.append("   |||| ||| | |||| | ||| || |||| |||\n");
            sb.append(String.format("                *CMD-%05d*\n", comanda.getIdComanda()));
            sb.append("========================================\n");
            

            Recibo r1 = new Recibo();
            r1.escribir(sb.toString());

            }

            

            



    public double realizarCorteDeCaja(){
        return totalCaja;
    }


    public List<Comanda> getComandasCobradasClonadas(){
        return new ArrayList<>(this.comandasCobradas);
    }




    
}

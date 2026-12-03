package UI;

import javax.swing.JOptionPane;

import Backend.Caja;
import Backend.Comanda;
import Backend.Mesero;
import Backend.Platillo;
import Backend.Producto;
import Backend.Restaurante;

//Version 1.0 Solo contiene la pantalla principal y los botones
//Se necesitan trabajar el area de precio, nombre de cliente y orden actual
//Tambien se deben implementar los otros menus


import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.Label;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class app extends Application{
    //El stage es la ventana principal en la que corre el programa
    private Stage primaryStage;
    //Botones de las escenas
    private Comanda comandaActual;
    private Caja cajaPrincipal;
    private Mesero mesero;
    private Restaurante restaurante;
    


    private Platillo HamburguesaQueso = new Platillo("Hamburguesa con Queso", 200, 10, 250);
    private void setPane(GridPane pane){
        //Posicion (En pixeles) entre columnas
            pane.setHgap(10);
            //Posicion entre filas
            pane.setVgap(10);
            //Tamaño de las columnas, se espera un layout tipo matriz 3x3
            //Crearlas es mas eficiente con un for
            //Tambien permite crear el tamaño de las filas
            for (int i = 0; i < 3; i++) {
                ColumnConstraints columna = new ColumnConstraints();
                columna.setPercentWidth(33);
                RowConstraints fila = new RowConstraints();
                fila.setPercentHeight(33);
                pane.getColumnConstraints().addAll(columna);
                pane.getRowConstraints().add(fila);
                
            }
            //Se añaden al gridpane, se necesita getColumnConstraints para usar addAll y lo mismo con rows
            //Para formatear se utiliza add del pane, no de constraints
            //El primer numero es columna, el segundo fila, empieza en 0
    }

    private void setLabels(VBox box){
        for (Producto p : this.comandaActual.getProductosClonados()) {
        Label info = new Label(p.getNombre());
        
        //Context menu, click derecho para borrar
        ContextMenu menuBorrar = new ContextMenu();
        //Crea un item del context menu
        MenuItem borrar = new MenuItem("Borrar");
        //getChildren consigue todo lo que esta adentro de la box (el contendor)
        borrar.setOnAction(e-> {
            //Consigue el index del producto que se dio borrar
            int producto = box.getChildren().indexOf(info);
            //elimina el producto de la comanda y de la box
            this.comandaActual.eliminarProducto(p);
            box.getChildren().remove(producto);
            cambiarEscena(setMenuPrincipal());
            //refresca el precio


        });
        //se añade la opcion al menu y a la label
        menuBorrar.getItems().add(borrar);
        info.setContextMenu(menuBorrar);
        //se añade a la box
        box.getChildren().add(info);
        }
    }

    private Scene setMenuPrincipal(){
        //Botones que se van a utilizar para el menu principal
        Button Platillos = new Button("Platillos");
        Platillos.setPrefSize(200, 80);
        Platillos.setOnAction(event->cambiarEscena(setPlatillos()));
        //Se le asigna una accion a el boton, cambiar a el menu de platillos
        Button Bebidas = new Button("Bebidas");
        Bebidas.setPrefSize(200, 80);
        Bebidas.setOnAction(event->cambiarEscena(setBebidas()));

        Button Postres = new Button("Postres");
        Postres.setPrefSize(200, 80);
        Postres.setOnAction(event->cambiarEscena(setPostres()));

        Button Cobrar = new Button("Cobrar");
        Cobrar.setPrefSize(200, 80);
        Cobrar.setOnAction(event->{this.cajaPrincipal.cobrarComanda(comandaActual); this.restaurante.mandarComandaACaja(this.comandaActual.getIdComanda());});

        Button ComandasSC = new Button("Comandas sin cobrar");
        ComandasSC.setPrefSize(200, 80);
        ComandasSC.setOnAction(event->System.out.println(this.cajaPrincipal.realizarCorteDeCaja()));
        Button NuevaComanda = new Button("Nueva Comanda");
        NuevaComanda.setPrefSize(200, 80); 
        NuevaComanda.setOnAction(event->{this.comandaActual = new Comanda(this.mesero); cambiarEscena(setMenuPrincipal());});
        //Refresca el precio
        //Gridpane es lo optimo para agregar los botones.
        GridPane pane = new GridPane();
        setPane(pane);

        //VBox crea una columna para agregar la informacion de la comanda
        VBox informacion = new VBox();
        setLabels(informacion);







        Label totalPrecio = new Label("Precio actual: "+String.valueOf(this.comandaActual.calcularTotal()));
        
        //--Primer columna--
        pane.add(informacion, 0, 0);
        pane.add(totalPrecio, 0, 2);

        //--Segunda columna--
        pane.add(ComandasSC, 1, 0);
        pane.add(Cobrar, 1, 1);
        pane.add(NuevaComanda,1,2);

        //--Tercera columna--
        pane.add(Platillos,2,0);
        pane.add(Bebidas,2,1);
        pane.add(Postres,2,2);
        //La escena donde se muestra el fondo blanco y los botones.
        //700x700 es el tamaño de la ventana.
        Scene fondo = new Scene(pane, 700, 700);
        return fondo;
    }


    private Scene setPlatillos(){
        
        Button changeMenuprincipal = new Button("Regresar al menu principal");
        changeMenuprincipal.setPrefSize(200, 80);
        changeMenuprincipal.setOnAction(evento->cambiarEscena(setMenuPrincipal()));
        //Debe de aceptar un lambda debido a como esta construido el metodo setonaction
        //Sin lambda se deberia de instanciar eventHandler
        Button HamburguesCQueso = new Button("Hamburguesa con queso");
        HamburguesCQueso.setPrefSize(200, 80);
        HamburguesCQueso.setOnAction(event->this.comandaActual.agregarProducto(HamburguesaQueso));
        //HamburguesCQueso.setOnAction(event-> System.out.println(this.comandaActual.toString()));



        GridPane gp =new GridPane();
        setPane(gp);
        gp.add(changeMenuprincipal, 0, 0);
        gp.add(HamburguesCQueso, 1, 0);
        Scene menuPlatillos = new Scene(gp,700,700);
        return menuPlatillos;
    }

    private Scene setBebidas(){
        Button changeMenuprincipal = new Button("Regresar al menu principal");
        changeMenuprincipal.setPrefSize(200, 80);
        changeMenuprincipal.setOnAction(evento->cambiarEscena(setMenuPrincipal()));
        //Debe de aceptar un lambda debido a como esta construido el metodo setonaction
        //Sin lambda se deberia de instanciar eventHandler
        
        


        GridPane gp =new GridPane();
        setPane(gp);
        gp.add(changeMenuprincipal, 0, 0);

        Scene menuBebidas = new Scene(gp,700,700);
        return menuBebidas;
    }

    private Scene setPostres(){
        Button changeMenuprincipal = new Button("Regresar al menu principal");
        changeMenuprincipal.setPrefSize(200, 80);
        changeMenuprincipal.setOnAction(evento->cambiarEscena(setMenuPrincipal()));
        //Debe de aceptar un lambda debido a como esta construido el metodo setonaction
        //Sin lambda se deberia de instanciar eventHandler
        
        GridPane gp =new GridPane();
        setPane(gp);
        gp.add(changeMenuprincipal, 0, 0);

        Scene menuPostres = new Scene(gp,700,700);
        return menuPostres;
    }


    //Metodo para cambiar de menu
    private void cambiarEscena(Scene escena){
        primaryStage.setScene(escena);
    }





    @Override 
        public void start(Stage primaryStage){
            this.restaurante = new Restaurante("Prueba");
            String nombre = JOptionPane.showInputDialog("Nombre del mesero");
            this.mesero = new Mesero(nombre);
            System.out.println(mesero.getNombre());
            this.cajaPrincipal = Caja.getInstance();
            this.comandaActual = new Comanda(mesero);
            this.primaryStage = primaryStage;
            Scene menuPrincipal = setMenuPrincipal();
            //Titulo de la ventana, por ahora menu, se puede cambiar mas adelante.
            primaryStage.setTitle("Menú");
            
            //Se deben quedar al final ya que causan la ejecucion
            primaryStage.setScene(menuPrincipal);
            primaryStage.show();
        }
        
        public static void main(String[] args) {
            launch(args);
        }
}

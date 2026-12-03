package UI;


import javax.swing.JOptionPane;

import Backend.Bebida;
import Backend.Caja;
import Backend.Comanda;
import Backend.Mesero;
import Backend.Platillo;
import Backend.Postre;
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
        Cobrar.setOnAction(event->{this.cajaPrincipal.cobrarComanda(this.comandaActual); this.restaurante.mandarComandaACaja(this.comandaActual.getIdComanda()); System.out.println(this.comandaActual.calcularTotal());System.out.println(this.cajaPrincipal.getTotalCaja());});

        Button ComandasSC = new Button("Comandas cobradas");
        ComandasSC.setPrefSize(200, 80);
        ComandasSC.setOnAction(event->cambiarEscena(setInfoComandas()));
        Button NuevaComanda = new Button("Nueva Comanda");
        NuevaComanda.setPrefSize(200, 80); 
        NuevaComanda.setOnAction(event->{this.comandaActual = this.restaurante.abrirNuevaComanda(mesero); cambiarEscena(setMenuPrincipal());});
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


    private Scene setInfoComandas(){
        Button changeMenuprincipal = new Button("Regresar al menu principal");
        changeMenuprincipal.setPrefSize(200, 80);
        changeMenuprincipal.setOnAction(evento->cambiarEscena(setMenuPrincipal()));
        
        VBox comandas = new VBox();
        for (Comanda comanda : this.restaurante.getComandasActivas()) {
            Label infoComanda = new Label("Comanda "+ comanda.getIdComanda() + " Total " + String.valueOf(comanda.calcularTotal()));
            comandas.getChildren().add(infoComanda);
            
        }

        Button agregarProducto = new Button("Agregar producto");
        agregarProducto.setPrefSize(200, 80);
        agregarProducto.setOnAction(e->{
        String[] productos = {"Platillo", "Bebida", "Postre"};
        String option = (String) JOptionPane.showInputDialog(
            null, 
            "Alta de productos", 
            "Elija producto", 
            JOptionPane.INFORMATION_MESSAGE, 
            null, 
            productos, 
            productos[0]);
        
        switch (option) {
            case "Platillo":
                String nombrePlatillo = JOptionPane.showInputDialog("Nombre del platillo");
                String precioPlatillo = JOptionPane.showInputDialog("Precio");
                //Joption pane recibe la input como string, parseDouble lo convierte a double, lo mismo con int
                double pr = Double.parseDouble(precioPlatillo);
                String tiempoPreparacion = JOptionPane.showInputDialog("Tiempo de preparacion");
                int tp = Integer.parseInt(tiempoPreparacion);
                String gramos = JOptionPane.showInputDialog("Gramos del producto");
                int g = Integer.parseInt(gramos);
                Platillo p = new Platillo(nombrePlatillo, pr, tp, g);
                this.restaurante.darDeAltaProducto(p);
                break;

            case "Bebida":

                String nombreBebida = JOptionPane.showInputDialog("Nombre de la bebida");
                String precioBebida = JOptionPane.showInputDialog("Precio");
                double prB = Double.parseDouble(precioBebida);
                String mililitros = JOptionPane.showInputDialog("Mililitros");
                int ml = Integer.parseInt(mililitros);
                int respuesta = JOptionPane.showConfirmDialog(null, "Contiene alcohol","Bebida",JOptionPane.YES_NO_OPTION);//Muestra una opcion de si o no
                Boolean conAlcohol = (respuesta == JOptionPane.YES_OPTION);
                Bebida b = new Bebida(nombreBebida, prB, ml, conAlcohol);
                this.restaurante.darDeAltaProducto(b);
                break;
            case "Postre":
                String nombrePostre = JOptionPane.showInputDialog("Nombre del postre");
                String precioPostre = JOptionPane.showInputDialog("Precio");
                //Joption pane recibe la input como string, parseDouble lo convierte a double, lo mismo con int
                double prPostre = Double.parseDouble(precioPostre);
                String tiempoPreparacionPostre = JOptionPane.showInputDialog("Tiempo de preparacion");
                int tpp = Integer.parseInt(tiempoPreparacionPostre);
                String gramosPostre = JOptionPane.showInputDialog("Gramos del producto");
                int gramosP = Integer.parseInt(gramosPostre);
                Postre postre = new Postre(nombrePostre, prPostre, tpp, gramosP);
                this.restaurante.darDeAltaProducto(postre);
                break;

            default:
                break;
        }
        });
        Label totaLabel = new Label("Total de la caja: "+String.valueOf(this.cajaPrincipal.getTotalCaja()));

        GridPane gp =new GridPane();
        setPane(gp);
        gp.add(changeMenuprincipal, 0, 0);
        gp.add(comandas, 1, 1);
        gp.add(agregarProducto,2,0);
        gp.add(totaLabel,0,1);
        Scene infoComandas =  new Scene(gp,700,700);
        return infoComandas;
        
    }
    
    private Scene setPlatillos(){
        
        Button changeMenuprincipal = new Button("Regresar al menu principal");
        changeMenuprincipal.setPrefSize(200, 80);
        changeMenuprincipal.setOnAction(evento->cambiarEscena(setMenuPrincipal()));
        //Debe de aceptar un lambda debido a como esta construido el metodo setonaction
        //Sin lambda se deberia de instanciar eventHandler
        GridPane gp =new GridPane();
        setPane(gp);

        int columna = 0;
        int fila = 0;
        for (Producto p : this.restaurante.getMenuClonado()) {
            //Separa las instancias de productos para que no haya postres o bebidas en platillos
            if (p instanceof Platillo) {
                fila++; //el la primera columna inicia en 1, evita el boton de regresar al menu
                if (fila>2) {
                    fila = 0;
                    columna++;
                }
                //Revisa que no pase de el maximo de columnas
            if (columna>2) {
                System.out.println("Limite de productos alcanzado");
                break;
            }
            Button botonPlatillo = new Button(p.getNombre());
            botonPlatillo.setPrefSize(200, 80);
            botonPlatillo.setOnAction(event->this.comandaActual.agregarProducto(p));
            gp.add(botonPlatillo,columna,fila);
            }
            
        }



        gp.add(changeMenuprincipal, 0, 0);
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


        int columna = 0;
        int fila = 0;
        for (Producto p : this.restaurante.getMenuClonado()) {
            if (p instanceof Bebida) {
                fila++;
                if (fila>2) {
                    fila = 0;
                    columna++;
                }
            if (columna>2) {
                System.out.println("Limite de productos alcanzado");
                break;
            }
            Button botonBebida = new Button(p.getNombre());
            botonBebida.setPrefSize(200, 80);
            botonBebida.setOnAction(event->this.comandaActual.agregarProducto(p));
            gp.add(botonBebida,columna,fila);
            }
            
        }
        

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


        int columna = 0;
        int fila = 0;
        for (Producto p : this.restaurante.getMenuClonado()) {
            if (p instanceof Postre) {
                fila++;
                if (fila>2) {
                    fila = 0;
                    columna++;
                }
            if (columna>2) {
                System.out.println("Limite de productos alcanzado");
                break;
            }
            Button botonPostre = new Button(p.getNombre());
            botonPostre.setPrefSize(200, 80);
            botonPostre.setOnAction(event->this.comandaActual.agregarProducto(p));
            gp.add(botonPostre,columna,fila);
            }
            
        }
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
            this.comandaActual = this.restaurante.abrirNuevaComanda(mesero);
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

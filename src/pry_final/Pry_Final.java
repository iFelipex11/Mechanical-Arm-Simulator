package pry_final;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;


public class Pry_Final extends Application{
    
    //Atributos de la clase principal
    private escenario panelinicial;
    private brazo Brazomecanico;
    
    @Override
    public void start(Stage PrimaryStage){
        
        //El panel inicial lo nombra como Pane
        Pane root = new Pane();
        //Inicializa el panel y el brazo mecanico como objeto
        panelinicial = new escenario(10, 10);
        Brazomecanico = new brazo(panelinicial);
        
        //Agrega los cubos
        panelinicial.agregarcubo(0,Color.LIGHTBLUE);
        panelinicial.agregarcubo(3,Color.LIGHTSEAGREEN);
        panelinicial.agregarcubo(3,Color.LIGHTSKYBLUE);
        panelinicial.agregarcubo(3,Color.LIGHTCYAN);
        panelinicial.agregarcubo(3,Color.LIGHTBLUE);
        panelinicial.agregarcubo(3,Color.LIGHTSEAGREEN);
        panelinicial.agregarcubo(3,Color.LIGHTSKYBLUE);
        panelinicial.agregarcubo(3,Color.LIGHTBLUE);
        panelinicial.agregarcubo(5,Color.LIGHTCYAN);
        panelinicial.agregarcubo(5,Color.LIGHTSLATEGREY);
        
        //Invocacion de funciones para graficar
        panelinicial.dibujarescenario(root);
        Brazomecanico.dibujar(root);
        Cruceta(root);
        
        //Parametros del escenario
        Scene scene = new Scene(root,800,600);
        PrimaryStage.setTitle("Brazo Mecánico");
        PrimaryStage.setScene(scene);
        PrimaryStage.setResizable(false);
        
        //Teclas para moverse, recoger y soltar el cubo
        scene.setOnKeyPressed(event -> {
            switch (event.getCode()) {
                
                //Arriba
                case UP:
                    Brazomecanico.MoverCubo(Brazomecanico.getposX(), Brazomecanico.getposY()- 1);
                    break;
                //Abajo    
                case DOWN:
                    Brazomecanico.MoverCubo(Brazomecanico.getposX(), Brazomecanico.getposY() + 1);
                    break;
                //Izquierda    
                case LEFT:
                    Brazomecanico.MoverCubo(Brazomecanico.getposX() - 1, Brazomecanico.getposY());
                    break;
                //Derecha
                case RIGHT:
                    Brazomecanico.MoverCubo(Brazomecanico.getposX() + 1, Brazomecanico.getposY());
                    break;
                //Recoger
                case R:
                    Brazomecanico.RecogerCubo(panelinicial);
                    break;
                //Soltar
                case SPACE:
                    Brazomecanico.SoltarCubo(panelinicial);
                    break;
            }
            actualizarVista(root);
        });
        PrimaryStage.show();
    }
    
    
    
    //Actualizacion del panel
    private void actualizarVista(Pane root) {
        root.getChildren().clear();
        panelinicial.dibujarescenario(root);
        Brazomecanico.dibujar(root);
    }
    
    
//Funcionamiento de la cruceta
    public void Cruceta(Pane root) {
        
    //Boton para recoger    
    panelinicial.btnpk.setOnMouseClicked(event -> {
        
        Brazomecanico.RecogerCubo(panelinicial);
        actualizarVista(root); // Actualiza la vista después de recoger
    });
    
    //Boton para soltar
    panelinicial.btndrp.setOnMouseClicked(event -> {
        Brazomecanico.SoltarCubo(panelinicial);
        actualizarVista(root); // Actualiza la vista después de soltar
    });

    //Boton para subir
    panelinicial.btnup.setOnMouseClicked(event -> {
        Brazomecanico.MoverCubo(Brazomecanico.getposX(), Brazomecanico.getposY() - 1);
        actualizarVista(root); // Actualiza la vista después de mover
    });

    //Boton para bajar
    panelinicial.btndwn.setOnMouseClicked(event -> {
        Brazomecanico.MoverCubo(Brazomecanico.getposX(), Brazomecanico.getposY() + 1);
        actualizarVista(root); // Actualiza la vista después de mover
    });

    //Boton para moverse a la izquierda
    panelinicial.btnlf.setOnMouseClicked(event -> {
        Brazomecanico.MoverCubo(Brazomecanico.getposX() - 1, Brazomecanico.getposY());
        actualizarVista(root); // Actualiza la vista después de mover
    });

    //Boton para moverse a la derecha
    panelinicial.btnrg.setOnMouseClicked(event -> {
        Brazomecanico.MoverCubo(Brazomecanico.getposX() + 1, Brazomecanico.getposY());
        actualizarVista(root); // Actualiza la vista después de mover
    });
}

//Metodo inicializador del escenario                
    public static void main(String[] args) {
        launch(args);
    }
    

    
}

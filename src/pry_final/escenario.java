
package pry_final;

import java.util.ArrayList;
import java.util.List;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;


public class escenario {
    //Atributos de la clase
    private int columnas;
    private int altura;
    protected List<cubo>[] cubos;

    //Metodo constructor
    public escenario(int columnas, int altura) {
        this.columnas = columnas;
        this.altura = altura;
        cubos = new ArrayList[columnas];
        for (int i = 0; i < columnas; i++) {
            cubos[i] = new ArrayList<>();
        }
    }
    
    //Agrega un cubo en cada columna
    public void agregarcubo(int columna,Color color){
        if(columna < columnas && cubos[columna].size()<altura){
            cubos[columna].add(new cubo(color,cubos[columna].size()));
        }
    
    }
    
    //Verifica si la columna esta vacia
    public boolean ExisteCubo(int columna) {
        return !cubos[columna].isEmpty();
    }
    
    
    //Si la columna no esta vacia entonces quita el ultimo cubo
    public cubo quitarCubo(int columna) {
        if (!cubos[columna].isEmpty()) {
            return cubos[columna].remove(cubos[columna].size() - 1);
        }
        return null;
    }
    
    //Creacion de botones
    Button btndwn = new Button("↓");
    Button btnup = new Button("↑");
    Button btnrg = new Button("→");
    Button btnlf = new Button("←");
    Button btnpk = new Button("Pick");
    Button btndrp = new Button("Drop");
    Label Titulo = new Label("Brazo Mecanico");
    
    //Dibuja el escenario
    public void dibujarescenario(Pane pane){
        Rectangle fondo = new Rectangle(0,0,800,600);
        fondo.setFill(Color.rgb(171, 178, 185));
        pane.getChildren().add(fondo);
        
        btndwn.setFocusTraversable(false);
        btnup.setFocusTraversable(false);
        btnrg.setFocusTraversable(false);
        btnlf.setFocusTraversable(false);
        btnpk.setFocusTraversable(false);
        btndrp.setFocusTraversable(false);
        
      //Decoracion y posicionamiento de los botones
        
        Titulo.setLayoutX(540);
        Titulo.setLayoutY(35);
        Titulo.setStyle(
        "-fx-font-size: 30px;" +
        "-fx-font-weight: bold;" +
        "-fx-text-fill: white;" +
        "-fx-background-color: linear-gradient(to right, #85929e, #5d6d7e);" + // degradado
        "-fx-padding: 10px;" +
        "-fx-alignment: center;" +
        "-fx-background-radius: 10;" // bordes redondeados
        );

        String buttonStyle = 
        "-fx-font-size: 22px;" +
        "-fx-text-fill: white;" +
        "-fx-background-color: linear-gradient(to right, #85929e, #5d6d7e);" +
        "-fx-background-radius: 20;" + // bordes redondeados
        "-fx-padding: 10px 20px;" + // padding para el tamaño del botón
        "-fx-effect: dropshadow(three-pass-box, rgba(0, 0, 0, 0.3), 10, 0, 0, 5);"; // sombra
        
       
 
        btndwn.setStyle(buttonStyle);
        btnup.setStyle(buttonStyle);
        btnrg.setStyle(buttonStyle);
        btnlf.setStyle(buttonStyle);
        btnpk.setStyle(buttonStyle);
        btndrp.setStyle(buttonStyle);
        
        btndwn.setLayoutX(640);
        btndwn.setLayoutY(325);
        
        btnup.setLayoutX(640);
        btnup.setLayoutY(255);
        
        btnrg.setLayoutX(710);
        btnrg.setLayoutY(325);
        
        btnlf.setLayoutX(560);
        btnlf.setLayoutY(325);
        
        btnpk.setLayoutX(570);
        btnpk.setLayoutY(400);
       
        btndrp.setLayoutX(675);
        btndrp.setLayoutY(400);
        pane.getChildren().addAll(btndwn,btnrg,btnlf,btnup,btndrp,btnpk,Titulo);
        
        //Cubos
        
        for (int x = 0; x < columnas; x++) {
            for (int y = 0; y < cubos[x].size(); y++) {
                cubo cubo = cubos[x].get(y);
                Rectangle rect = new Rectangle(x * (50 + 1), (altura - 1 - y) * (50 + 1), 50, 50);
                rect.setFill(cubo.getColor());
                pane.getChildren().add(rect);
            }
        }
        
        
        //Lineas verticales
        for (int i = 0; i <= columnas; i++) {
            Line lineaVertical = new Line(i * (50 + 1), 0, i * (50 + 1), 510);
            lineaVertical.setStroke(Color.BEIGE);
            pane.getChildren().add(lineaVertical);
        }
        
        //Lineas horizontales
        for (int j = 0; j <= altura; j++) {
            Line lineaHorizontal = new Line(0, j * (50 + 1), 510, j * (50 + 1));
            lineaHorizontal.setStroke(Color.BEIGE);
            pane.getChildren().add(lineaHorizontal);
        }
        
        
        
        
        //Linea del suelo
        Line suelo = new Line(0, altura * (50 + 1), columnas * (80 + 1), altura * (50 + 1));
        suelo.setStroke(Color.BLACK);
        suelo.setStrokeWidth(2);
        pane.getChildren().add(suelo);
        
    }
    
    
}

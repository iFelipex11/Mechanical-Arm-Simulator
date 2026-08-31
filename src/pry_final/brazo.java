package pry_final;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;

public class brazo {
    //Atributos
    private int PosicionX;
    private int PosicionY;
    private cubo CuboActual;
    //Variable para enlazar el escenario con el brazo
    private escenario esn;
    
    //Metodo constructor
    public brazo(escenario esn){
        this.esn = esn;
        PosicionX = 0;
        PosicionY = 0;
    }
    
    //Retorna la posicion X
    public int getposX(){
        return PosicionX;
    }
    
    //Retorna la posicion Y
    public int getposY(){
        return PosicionY;
    }
    
  
    
    //Mueve el cubo
public void MoverCubo(int x, int y) {
    // Limita el movimiento dentro del rango de la cuadrícula
    this.PosicionX = Math.max(0, Math.min(x, 9));
    this.PosicionY = Math.max(0, Math.min(y, 9));
    
    //Verifica si la columna esta vacía, sino limita el movimiento en Y
    if(!esn.cubos[PosicionX].isEmpty()){
        //verifica el numero de cubos de cada columna
        int ncubs = esn.cubos[PosicionX].size();
        //Si agarro un cubo entonces la posicion sera un cubo por encima del ultimo, para respetar la posicion
        if(CuboActual!=null){
            this.PosicionY = Math.max(0, Math.min(y, (9-(ncubs)-1)));
        }else{ //Si no ha agarrado un cubo entonces puede bajar hasta la posicion del ultimo cubo
            this.PosicionY = Math.max(0, Math.min(y, (9-ncubs)));
        }
    }
}
 
    //Quita el cubo actual
    public void RecogerCubo(escenario escenario){
        //Verifica si el cubo actual no existe y si existe algun cubo en la columna
        if(CuboActual == null && escenario.ExisteCubo(PosicionX)){
            //Extrae las propiedades del cubo eliminado
            CuboActual = escenario.quitarCubo(PosicionX);
        }
    }
    
    //Agrega un cubo en la nueva posicion
    public void SoltarCubo(escenario escenario){
        //verifica el numero de cubos de cada columna
        int ncubs = esn.cubos[PosicionX].size();
        //Si tiene un cubo y el numero de cubos de la columna actual es distinto de 9 entonces suelta el cubo
        if(CuboActual!=null&&ncubs!=9){
            escenario.agregarcubo(PosicionX, CuboActual.getColor());
            CuboActual = null;
        }
    }
    
    //Dibuja el brazo
   public void dibujar(Pane pane) {
    double brazoY = 50 + (PosicionY * 50);

    // Dibuja el rectangulo central
    Rectangle rectangulo = new Rectangle(PosicionX * 50 + 15, brazoY - 49, 20, 50);
    rectangulo.setFill(Color.rgb(44, 62, 80));
    pane.getChildren().add(rectangulo);

    // Dibuja las líneas que simulan los dedos del brazo
    Line line1 = new Line(PosicionX * 50 -5, brazoY, PosicionX * 50 + 15, brazoY + 25);
    
    Line line2 = new Line(PosicionX * 50 + 35, brazoY + 25, PosicionX * 50 + 55, brazoY);
    
    Line line3 = new Line(PosicionX * 50 -5, brazoY, PosicionX * 50 + 15, brazoY - 20);
    
    Line line4 = new Line(PosicionX * 50 + 35, brazoY-20, PosicionX * 50 + 55, brazoY);
    
    Line cuerda = new Line(PosicionX * 50 + 25, 0, PosicionX * 50 + 25, brazoY - 50);

    line1.setStroke(Color.BLACK);
    line2.setStroke(Color.BLACK);
    line3.setStroke(Color.BLACK);
    line4.setStroke(Color.BLACK);
    cuerda.setStroke(Color.BLACK);
    pane.getChildren().addAll(line1, line2, line3,line4, cuerda);
    
//Si existe el cubo actual se dibuja un cubo mas pequeño con el color del cubo removido
    if (CuboActual != null) {
        Rectangle cuboRect = new Rectangle(PosicionX * 50 + 16, brazoY + 20, 18, 17); // Cubo más pequeño
        cuboRect.setFill(CuboActual.getColor());
        pane.getChildren().add(cuboRect);
    }
}
   
}

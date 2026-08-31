
package pry_final;

import javafx.scene.paint.Color;

public class cubo {
    //Atributos
    private Color Color;
    private int altura;
    
    //Metodo constructor
    public cubo(Color color, int altura){
        this.Color = color;
        this.altura = altura;
    }
    
    //Metodo get para el color
    public Color getColor(){
        return Color;
    }
    
    //Altura de los cubos
    public int getAltura() {
        return altura;
    }
    
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package triangulo;

public class Triangulo {

    int lado1;
    int lado2;
    int lado3;
//Constructor

    public Triangulo() {
        lado1 = 1;
        lado2 = 1;
        lado3 = 1;

    }

    public Triangulo(int lado1, int lado2, int l3) {
        this.lado1 = lado1;
        this.lado2 = lado2;
        lado3=l3;
    }

    int perimetro() {
        return lado1 + lado2 + lado3;
    }

    double area() {
        double s, rdo;
        s = perimetro() / 2;
        rdo = Math.sqrt(s * (s - lado1) * (s - lado2) * (s - lado3));
        return rdo;
    }

    public int getLado1() {
        return lado1;
    }

    public int getLado2() {
        return lado2;
    }

    public int getLado3() {
        return lado3;
    }

    boolean esEquilatero() {
        if (lado1 == lado2 && lado1 == lado3) 
            return true;
         else 
            return false;
        
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package triangulo;

/**
 *
 * @author 6DAWT
 */
public class AppTriangulo {

    public static void main(String[] args) {
        Triangulo t1, t2, t3;   //declaro 3 identificadores.
        t1 = new Triangulo();     //t1 es un objeto triangulo, con valores default.
        t2 = new Triangulo(5, 5, 5);
        t3 = new Triangulo(6, 9, 6);
        
        
        if (t1.esEquilatero()) {
            imprime(t1);
        }
        if (t2.esEquilatero()) {
            imprime(t2);
        }
        if (t3.esEquilatero()) {
            imprime(t3);
        }

    }

    private static void imprime(Triangulo obj) {
        System.out.println(obj.getClass());
        System.out.println("Lado uno= " + obj.getLado1());
        System.out.println("Lado dos= " + obj.getLado2());
        System.out.println("Lado tres= " + obj.getLado3());
    }

}

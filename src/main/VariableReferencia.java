package main;

import javax.swing.*;
import java.util.Scanner;

public class VariableReferencia

{
    public static void main(String[] args)
    {
        //Scanner leer = new Scanner(System.in);
        //System.out.print("Dime tu nombre");
        //String nombre= leer.nextLine();
        //System.out.println("Tu nombre es: "+nombre);
        String nombre= JOptionPane.showInputDialog("¿Cual es tu nombre?");
        String msj= "Holaaa "+ nombre;

        JOptionPane.showMessageDialog(null,msj+ "  Bienvenido a la UAM");

    }




}

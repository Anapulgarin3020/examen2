package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
       String rojo="\u001B[31m";

        System.out.println(rojo+"Lujuria😈");
        System.out.println(rojo+"---------------------------");
        String correoGuardadoBD="valery";
        String contraseñaGuardadaBD="valery";
        String cedula;
        String planDeEjercicios;
        String salir;

        Integer contador=0;
        while (contador<4){
            Scanner leerTeclado= new Scanner((System.in));
            System.out.println("Digita tu correo✏:");
            String correoDigitado= leerTeclado.nextLine();
            System.out.println("Digita tu contraseña🔒:");
            String contraseñaDigitada= leerTeclado.nextLine();
            if (correoGuardadoBD.equals(correoDigitado) && contraseñaGuardadaBD.equals(contraseñaDigitada)){
                System.out.println("Bienvenido a Lujuria🎭");

                Integer opcionSeleccionada=100;
                while (opcionSeleccionada !=3){

                    System.out.println("***Menu de opciones***");
                    System.out.println("Selecciona una opcion:");
                    opcionSeleccionada=leerTeclado.nextInt();



                    if (opcionSeleccionada==1){
                        System.out.println("1. Digita tu cedula#️⃣");
                        cedula=leerTeclado.nextLine();

                        System.out.println("¿cual es tu cedula?");
                        cedula=leerTeclado.nextLine();
                    } else if (opcionSeleccionada==2) {
                        System.out.println("2. Elige un plan de ejercicios🏋️‍♀️");
                        System.out.println("¿cual es tu plan de ejercicios?");
                        System.out.println("-pierna" +
                                "-brazo" +
                                "-abdomen" +
                                "gluteo");
                        planDeEjercicios=leerTeclado.nextLine();
                    } else if (opcionSeleccionada==3) {
                        System.out.println("3. SALIR❌");
                        salir=leerTeclado.nextLine();
                        System.out.println("Has elegido la opcion SALIR");
                        break;
                    }
                    {


                    }

                }

            } else {

                System.out.println("Debes revisar los campos ingresados");
                contador++;
            }

        }
        }
    }

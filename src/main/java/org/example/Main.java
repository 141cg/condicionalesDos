package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner leerTeclado=new Scanner(System.in);
        Integer opcionJugador;
        String nombreJugador;
        String ciudad;
        Integer edad;

        String azul="\u001B[34m";
        String purpura="\u001B[35m";

        System.out.println(purpura+"*****Bienvenido al juego de la S*****");

        System.out.println("cuál es tu nombre?");
        nombreJugador=leerTeclado.nextLine();

        System.out.println("ingresa tu ciudad");
        ciudad=leerTeclado.nextLine();

        System.out.println("ingresa tu edad");
        edad= leerTeclado.nextInt();

        //RUTINA PARA VALIDAR SI EL JUGADOR ES MAYOR DE 15 AÑOS
        //SI ES MENOR NO PUEDE JUGAR

        if(edad>=15){
            System.out.println(azul+"eres mayor, juega");
            System.out.println("preparate");
            System.out.println("digita tu opción de juego");

            opcionJugador=leerTeclado.nextInt();
            System.out.println("elegiste: "+opcionJugador);
            if(opcionJugador==1){
                System.out.println("tu elección es PIEDRA🪨");
            }
            else if(opcionJugador==2){
                System.out.println("tu elección es PAPEL🧻");
            }
            else if(opcionJugador==3){
                System.out.println("tu elección es TIJERA✂️");
            }
            else{
                System.out.println("elección INVALIDA🚫");
            }


        }else{
            System.out.println(azul+"lo siento, aun no juega");
        }



        }


    }

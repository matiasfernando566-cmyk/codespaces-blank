package edificio1;

import java.util.Scanner;

public class Edificio1 {

    public static void main(String[] args) {
        Scanner dato = new Scanner(System.in);
        int pisoOrigen = 0;
        int pisoDestino = 0;
        String direccion = "";
        //CREAR EL ASCENSOR
        Ascensor a1 = new Ascensor();

        //CREAR 11 PISOS - NO SE USA EL PISO 0
        Piso[] p = new Piso[11];
        for (int i = 0; i <= 10; i++) {
            p[i] = new Piso(i);
        }

        //DAÑAR UN BOTON DE PISO (subir bajar)
        p[4].getControlPiso().setDamage(true);
        //DAÑAR UN BOTON DEL ASCENSOR  
        p[7].setDamageButton(true);

        String op = "si";
        while (op.equals("si")) {
            System.out.println("\nNUEVA SOLICITUD");
            if (a1.isBlocked() == true) {
                System.out.println("El ascensor se encuentra bloqueado en el piso " + pisoOrigen);
                System.out.println("El usuario del piso " + pisoOrigen + " debe desbloquearlo");

            } else {
                System.out.println("En que piso te encuentras?  [1 - 10]");
                pisoOrigen = dato.nextInt();
                if (p[pisoOrigen].getControlPiso().isDamage()) {
                    System.out.println("El boton del piso " + pisoOrigen + " esta inservible, no se puede prestar el servicio");
                    continue;
                }

                System.out.println("Sube?  [si/no]");
                direccion = dato.next();

                //SE REALIZAN VALIDACIONES 
                if (pisoOrigen < 0 || pisoOrigen > 10) {
                    System.out.println("Error: Piso origen no existe");
                    System.exit(0);//finalizar el programa
                }

                //REUBICAR EL ASENSOR 
                if (direccion.equals("si")) {
                    direccion = "up";
                } else {
                    direccion = "down";
                }

                //MOVIMIENTO ASCENSOR 
                System.out.println("REPOSICIONANDO EL ASCENSOR");
                if (a1.getPisoActual() < pisoOrigen) {
                    a1.reposicionar(a1.getPisoActual(), p[pisoOrigen], "up");
                } else if (a1.getPisoActual() > pisoOrigen) {
                    a1.reposicionar(a1.getPisoActual(), p[pisoOrigen], "down");
                }
            }
            //Bloquea o desbloquea al ascensor
            System.out.println("Desea bloquear el ascensor [si - no]?");
            String respuesta = dato.next();
            if (respuesta.equals("si")) {
                a1.setBlocked(true);
            } else {
                a1.setBlocked(false);
            }

            if (a1.isBlocked() == false) {
                //SOLICITAR PISO A DONDE VÁ
                System.out.println("A que piso va? [1 a 10]");
                pisoDestino = dato.nextInt();
                if (pisoDestino < 0 || pisoDestino > 10) {
                    System.out.println("Error: Piso destino no existe");
                    System.exit(0);//finalizar el programa
                }

                if (p[pisoDestino].isButtonDamaged()) {//valida si el boton del ascensor esta dañado
                    System.out.println("El boton del piso " + pisoDestino + " se encuentra inservible");
                    //System.exit(0);//finalizar el programa
                    continue;//continuar con el ciclo
                }

                //CERRARSE LA PUERTA 
                //APAGARSE EL BOTON DE PISO
                //MOVIMIENTO FINAL
                a1.move(p[pisoOrigen], p[pisoDestino], direccion);
            }
            System.out.println("Desea continuar? [si / no]");
            op = dato.next();
        }
        dato.close();
    }

}

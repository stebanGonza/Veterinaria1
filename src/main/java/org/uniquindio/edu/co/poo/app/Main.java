package org.uniquindio.edu.co.poo.app;
//clase main va todo lo relacionado con el usuario

//importar de otro paquete

import org.uniquindio.edu.co.poo.model.Mascota;
import org.uniquindio.edu.co.poo.model.Veterinaria;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        String nombre = JOptionPane.showInputDialog(null,"Por favor ingrese el nombre de la mascota");
        String especie = "perro";
        String raza = "pincher";
        String id = "1109188194";
        String nombrePropietario = "Steban";
        String numeroPropietario = "3043672538";


        Veterinaria veterinaria =  new Veterinaria("Los peludos",
                "uq","234567",5);
        Mascota mascota = new Mascota(nombre,especie,raza,id,nombrePropietario,numeroPropietario);

        veterinaria.registrarMascota(mascota);

        veterinaria.buscarMascota("zeus");

        // mascota.setNombre("Luna");

        //System.out.println(mascota.getNombre());

        //JOptionPane.showMessageDialog(null,mascota);


    }
}

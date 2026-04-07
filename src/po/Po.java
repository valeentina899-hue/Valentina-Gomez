/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package po;

import javax.management.loading.PrivateMLet;

/**
 *
 * @author Estudiante
 */
public class Po {
    //atriburto
    String nombre;
    String rasa;
    
    //Constructoe

    public Po(String nombre, String rasa) {
        this.nombre = nombre;
        this.rasa = rasa;
    }

    void ladrar(){
        System.out.println(nombre+"Guao guao");
    }
    
    }
    


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.informacionpersonal2;
import java.util.HashMap; 
/**
 *
 * @author GUEVARA VERA
 */
public class Informacionpersonal2 {

public static void main(String[] args) {
    // Creamos un mapa para guardar la información personal
    HashMap<String, Object> informacionPersonal = new HashMap<>();
    //Colocamos la información personal 
    informacionPersonal.put("nombre", "Carlos Guevara");
    informacionPersonal.put("edad", 18);
    informacionPersonal.put("ciudad", "Manta");
    // Modificamos algunos datos, cambiamos el dato de la ciudad por el de otra ciudad
    informacionPersonal.put("ciudad", "Guayaquil");
    // Añadimos un dato nuevo que es la profesión
    informacionPersonal.put("profesion", "Ingeniero");
    // Actualizamos la ciudad y agregamos la profesión.

    // Colocamos un dato llamado teléfono 
     if(!informacionPersonal.containsKey("telefono")) {
    //Colocamos un numero ficticio 
        informacionPersonal.putIfAbsent("telefono", "0961804594");
    }

    // Eliminamos el dato de la edad del mapa ya que no sera necesario
    informacionPersonal.remove("edad");
    
    // Finalmente, imprimimos por consola el mapa con todos los datos actualizados
    // de la persona.
    System.out.println(informacionPersonal);

}
}
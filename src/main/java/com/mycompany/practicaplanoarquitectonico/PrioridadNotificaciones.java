/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.practicaplanoarquitectonico;

/**
 *
 * @author Cursos
 */

   public enum Prioridad {
            BAJA("[INFO]"),
            MEDIA("[WARN]"),
            ALTA("[ALERT]"),
            CRITICA("[URGENT]");
           private final String prefijo;
           Prioridad(String prefijo) {
           this.prefijo = prefijo;
           }
           public String getPrefijo() {
               return prefijo;
           }
           }

prueba de modificacion git

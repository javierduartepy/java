package comerEscenario.beans;

   import java.io.Serializable;

   public class Fuente implements Serializable {   
       private String contenido;

       public Fuente() {                            // 1) agregado: constructor vacío
       }

       public Fuente(String contenido) {            
           this.contenido = contenido;
       }

       public String getContenido() {               // 1) agregado: getter
           return contenido;
       }

       public void setContenido(String contenido) { // 2) agregado: setter
           this.contenido = contenido;
       }
   }
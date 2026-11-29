
package utilitario;

public class ErrorBaseDatosException extends RuntimeException{

    /*
     HERENCIA DE LA EXCEPTION "RuntimeException" no comprobada.
    */
    public ErrorBaseDatosException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }   
}

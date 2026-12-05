
package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.*;

public class ElRegistro {

    public static Question<String> titulo() {
        return Question.about("el título de bienvenida")
                .answeredBy(actor ->
                        MENSAJE_BIENVENIDA.resolveFor(actor)
                                .waitUntilVisible()
                                .getText()
                );
    }

    public static Question<String> mensaje() {
        return Question.about("el mensaje de registro")
                .answeredBy(actor ->
                        MENSAJE_REGISTRO.resolveFor(actor)
                                .waitUntilVisible()
                                .getText()
                );
    }

    public static Question<String> errorNombre() {
        return Question.about("error del nombre")
                .answeredBy(actor -> ERROR_NOMBRE.resolveFor(actor)
                        .waitUntilVisible().getText());
    }

    public static Question<String> errorSsn() {
        return Question.about("error del SSN")
                .answeredBy(actor -> ERROR_SSN.resolveFor(actor)
                        .waitUntilVisible().getText());
    }

    public static Question<String> errorConfirmacion() {
        return Question.about("error de confirmación")
                .answeredBy(actor -> ERROR_CONFIRMACION.resolveFor(actor)
                        .waitUntilVisible().getText());
    }

    private ElRegistro() {
    }
}


package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuenta.TITULO_CUENTA_ABIERTA;

public class ElTituloCuenta {

    public static Question<String> obtener() {
        return Question.about("el título de apertura de cuenta")
                .answeredBy(actor ->
                        TITULO_CUENTA_ABIERTA.resolveFor(actor)
                                .waitUntilVisible()
                                .getText()
                );
    }

    private ElTituloCuenta() {
    }
}

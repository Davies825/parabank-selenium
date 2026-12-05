
package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuenta.NUMERO_CUENTA_PRINCIPAL;

public class ElNumeroCuentaPrincipal {

    public static Question<String> obtener() {
        return Question.about("el número de la cuenta principal")
                .answeredBy(actor ->
                        NUMERO_CUENTA_PRINCIPAL.resolveFor(actor)
                                .waitUntilVisible()
                                .getText()
                );
    }

    private ElNumeroCuentaPrincipal() {
    }
}


package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuenta.NUMERO_CUENTA_NUEVA;

public class ElNumeroDeCuenta {

    public static Question<String> nuevaCuenta() {
        return Question.about("el número de la nueva cuenta")
                .answeredBy(actor ->
                        NUMERO_CUENTA_NUEVA.resolveFor(actor)
                                .waitUntilVisible()
                                .getText()
                );
    }

    private ElNumeroDeCuenta() {
    }
}

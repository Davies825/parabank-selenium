
package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuenta.SALDO_NUEVA_CUENTA;

public class ElSaldoNuevaCuenta {

    public static Question<String> obtener() {
        return Question.about("el saldo de la nueva cuenta")
                .answeredBy(actor ->
                        SALDO_NUEVA_CUENTA.resolveFor(actor)
                                .waitUntilVisible()
                                .getText()
                );
    }

    private ElSaldoNuevaCuenta() {
    }
}

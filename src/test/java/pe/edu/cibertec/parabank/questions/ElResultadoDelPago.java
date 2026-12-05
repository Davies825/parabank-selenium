
package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.*;

public class ElResultadoDelPago {

    public static Question<String> titulo() {
        return Question.about("el título de confirmación del pago")
                .answeredBy(actor ->
                        TITULO_CONFIRMACION.resolveFor(actor)
                                .waitUntilVisible()
                                .getText()
                );
    }

    public static Question<String> beneficiario() {
        return Question.about("el beneficiario del pago")
                .answeredBy(actor ->
                        NOMBRE_RESULTADO.resolveFor(actor).getText()
                );
    }

    public static Question<String> monto() {
        return Question.about("el monto del pago")
                .answeredBy(actor ->
                        MONTO_RESULTADO.resolveFor(actor).getText()
                );
    }

    public static Question<String> cuenta() {
        return Question.about("la cuenta utilizada para el pago")
                .answeredBy(actor ->
                        CUENTA_RESULTADO.resolveFor(actor).getText()
                );
    }

    public static Question<String> mensaje() {
        return Question.about("el mensaje de confirmación del pago")
                .answeredBy(actor ->
                        MENSAJE_CONFIRMACION.resolveFor(actor)
                                .getText()
                );
    }

    private ElResultadoDelPago() {
    }
}

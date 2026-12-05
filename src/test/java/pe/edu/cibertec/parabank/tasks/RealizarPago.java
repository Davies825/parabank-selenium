
package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.*;

public class RealizarPago {

    public static Performable a(String beneficiario, String monto, String cuenta) {

        return Task.where("{0} realiza un pago a " + beneficiario,

                Click.on(ENLACE_BILL_PAY),

                WaitUntil.the(NOMBRE_BENEFICIARIO, isVisible())
                        .forNoMoreThan(Duration.ofSeconds(15)),

                WaitUntil.the(CUENTA_ORIGEN, isVisible())
                        .forNoMoreThan(Duration.ofSeconds(15)),

                Enter.theValue(beneficiario).into(NOMBRE_BENEFICIARIO),
                Enter.theValue("Av. Lima 123").into(DIRECCION),
                Enter.theValue("Lima").into(CIUDAD),
                Enter.theValue("Lima").into(ESTADO),
                Enter.theValue("15001").into(CODIGO_POSTAL),
                Enter.theValue("987654321").into(TELEFONO),

                Enter.theValue(cuenta).into(NUMERO_CUENTA),
                Enter.theValue(cuenta).into(VERIFICAR_CUENTA),

                Enter.theValue(monto).into(MONTO),

                SelectFromOptions.byValue(cuenta).from(CUENTA_ORIGEN),

                Click.on(BOTON_ENVIAR)
        );
    }

    private RealizarPago() {
    }
}

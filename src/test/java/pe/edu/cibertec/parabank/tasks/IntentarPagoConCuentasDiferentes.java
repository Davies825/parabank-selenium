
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

public class IntentarPagoConCuentasDiferentes {

    public static Performable realizar() {
        return Task.where("{0} intenta pagar con cuentas diferentes",

                Click.on(ENLACE_BILL_PAY),

                WaitUntil.the(NOMBRE_BENEFICIARIO, isVisible())
                        .forNoMoreThan(Duration.ofSeconds(15)),

                Enter.theValue("Beneficiario de prueba").into(NOMBRE_BENEFICIARIO),
                Enter.theValue("Av. Lima 123").into(DIRECCION),
                Enter.theValue("Lima").into(CIUDAD),
                Enter.theValue("Lima").into(ESTADO),
                Enter.theValue("15001").into(CODIGO_POSTAL),
                Enter.theValue("987654321").into(TELEFONO),

                Enter.theValue("123456").into(NUMERO_CUENTA),
                Enter.theValue("654321").into(VERIFICAR_CUENTA),

                Enter.theValue("45").into(MONTO),

                SelectFromOptions.byIndex(0).from(CUENTA_ORIGEN),

                Click.on(BOTON_ENVIAR),

                WaitUntil.the(ERROR_CUENTAS, isVisible())
                        .forNoMoreThan(Duration.ofSeconds(15))
        );
    }

    private IntentarPagoConCuentasDiferentes() {
    }
}


package pe.edu.cibertec.parabank.tasks;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuenta.*;

public class AbrirCuentaAhorros {

    public static Performable nuevaCuenta() {
        return Task.where("{0} abre una cuenta de ahorros",
                Click.on(ENLACE_ABRIR_CUENTA),
                WaitUntil.the(TIPO_CUENTA, isVisible())
                        .forNoMoreThan(Duration.ofSeconds(15)),
                SelectFromOptions.byValue("1").from(TIPO_CUENTA),
                SelectFromOptions.byIndex(0).from(CUENTA_ORIGEN),
                Click.on(BOTON_ABRIR_CUENTA),
                WaitUntil.the(NUMERO_CUENTA_NUEVA, isVisible())
                        .forNoMoreThan(Duration.ofSeconds(15))
        );
    }

    private AbrirCuentaAhorros() {
    }
}

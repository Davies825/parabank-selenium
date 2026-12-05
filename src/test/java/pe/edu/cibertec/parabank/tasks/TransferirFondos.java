
package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.Tasks.instrumented;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaTransferencia.*;

public class TransferirFondos implements Task {

    private final String monto;

    public TransferirFondos(String monto) {
        this.monto = monto;
    }

    public static TransferirFondos por(String monto) {
        return instrumented(TransferirFondos.class, monto);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        String cuentaPrincipal = actor.recall("cuentaPrincipal");
        String cuentaNueva = actor.recall("cuentaNueva");

        actor.attemptsTo(
                Click.on(ENLACE_TRANSFERIR),
                WaitUntil.the(MONTO, isVisible())
                        .forNoMoreThan(Duration.ofSeconds(15)),
                Enter.theValue(monto).into(MONTO),
                SelectFromOptions.byValue(cuentaPrincipal).from(CUENTA_ORIGEN),
                SelectFromOptions.byValue(cuentaNueva).from(CUENTA_DESTINO),
                Click.on(BOTON_TRANSFERIR),
                WaitUntil.the(TITULO_TRANSFERENCIA, isVisible())
                        .forNoMoreThan(Duration.ofSeconds(15))
        );
    }
}

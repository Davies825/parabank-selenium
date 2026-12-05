
package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.questions.*;
import pe.edu.cibertec.parabank.tasks.AbrirParaBank;
import pe.edu.cibertec.parabank.tasks.IrAlRegistro;
import pe.edu.cibertec.parabank.tasks.RegistrarCliente;
import pe.edu.cibertec.parabank.utils.DatosDePrueba;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import java.time.Duration;
import pe.edu.cibertec.parabank.tasks.TransferirFondos;
import pe.edu.cibertec.parabank.tasks.AbrirCuentaAhorros;
import java.math.BigDecimal;
import pe.edu.cibertec.parabank.tasks.RealizarPago;
import pe.edu.cibertec.parabank.tasks.IntentarPagoConCuentasDiferentes;

import java.math.RoundingMode;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.ENLACE_BILL_PAY;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.ERROR_CUENTAS;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuenta.*;

import java.util.Map;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaTransferencia.*;

public class InicioStepDefinitions {

    @Given("{actor} está en la página principal de ParaBank")
    public void estaEnLaPaginaPrincipal(Actor actor) {
        actor.wasAbleTo(AbrirParaBank.enLaPaginaPrincipal());
    }

    @When("elige la opción de registrarse")
    public void eligeLaOpcionDeRegistrarse() {
        theActorInTheSpotlight().attemptsTo(
                IrAlRegistro.desdeLaPaginaPrincipal()
        );
    }

    @When("completa el formulario con datos válidos")
    public void completaFormularioConDatosValidos() {
        String usuario = DatosDePrueba.usuarioAleatorio();

        Cliente cliente = new Cliente(
                "Carlos", "Perez", "Av. Lima 123",
                "Lima", "Lima", "15001", "987654321",
                "123456789", usuario, "clave123", "clave123"
        );

        theActorInTheSpotlight().remember("usuarioRegistrado", usuario);

        theActorInTheSpotlight().attemptsTo(
                RegistrarCliente.conDatos(cliente)
        );

        System.out.println("Usuario registrado: " + usuario);
    }

    @When("completa el formulario con los siguientes datos:")
    public void completaFormularioConLosDatos(DataTable tabla) {
        Map<String, String> datos = tabla.asMap(String.class, String.class);

        Cliente cliente = new Cliente(
                datos.get("nombre"),
                datos.get("apellido"),
                datos.get("direccion"),
                datos.get("ciudad"),
                datos.get("estado"),
                datos.get("codigoPostal"),
                datos.get("telefono"),
                datos.get("ssn"),
                datos.get("usuario"),
                datos.get("clave"),
                datos.get("confirmacion")
        );

        theActorInTheSpotlight().attemptsTo(
                RegistrarCliente.conDatos(cliente)
        );
    }

    @Then("ve el título {string}")
    public void veElTitulo(String titulo) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElTitulo.deLaPagina()).isEqualTo(titulo)
        );
    }

    @Then("ve el título de bienvenida")
    public void veElTituloDeBienvenida() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElRegistro.titulo())
                        .isEqualTo("Welcome " + obtenerUsuarioRegistrado())
        );
    }

    @Then("ve el mensaje de registro exitoso")
    public void veElMensajeDeRegistroExitoso() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElRegistro.mensaje())
                        .isEqualTo("Your account was created successfully. You are now logged in.")
        );
    }

    @Then("ve el mensaje de error {string}")
    public void veElMensajeDeError(String mensaje) {

        if (mensaje.equals("First name is required.")) {
            theActorInTheSpotlight().attemptsTo(
                    Ensure.that(ElRegistro.errorNombre()).isEqualTo(mensaje)
            );

        } else if (mensaje.equals("Social Security Number is required.")) {
            theActorInTheSpotlight().attemptsTo(
                    Ensure.that(ElRegistro.errorSsn()).isEqualTo(mensaje)
            );

        } else if (mensaje.equals("Passwords did not match.")) {
            theActorInTheSpotlight().attemptsTo(
                    Ensure.that(ElRegistro.errorConfirmacion()).isEqualTo(mensaje)
            );
        }
    }

    @Given("que {actor} es un cliente registrado en ParaBank")
    public void registrarNuevoCliente(Actor actor) {

        String usuario = DatosDePrueba.usuarioAleatorio();

        Cliente cliente = new Cliente(
                "Carlos", "Perez", "Av. Lima 123",
                "Lima", "Lima", "15001", "987654321",
                "123456789", usuario, "clave123", "clave123"
        );

        actor.wasAbleTo(
                AbrirParaBank.enLaPaginaPrincipal(),
                IrAlRegistro.desdeLaPaginaPrincipal(),
                RegistrarCliente.conDatos(cliente)
        );

        actor.remember("usuarioRegistrado", usuario);

        System.out.println("Usuario registrado para Pregunta 2: " + usuario);
    }

    @When("abre una nueva cuenta de tipo {string}")
    public void abreNuevaCuenta(String tipo) {

        Actor actor = theActorInTheSpotlight();

        // Obtener y guardar la cuenta principal
        actor.attemptsTo(
                Click.on(ENLACE_RESUMEN_CUENTAS),
                WaitUntil.the(TABLA_CUENTAS, isVisible())
                        .forNoMoreThan(Duration.ofSeconds(15))
        );

        String cuentaPrincipal = actor.asksFor(
                ElNumeroCuentaPrincipal.obtener()
        );

        actor.remember("cuentaPrincipal", cuentaPrincipal);

        // Abrir la nueva cuenta de ahorros
        actor.attemptsTo(AbrirCuentaAhorros.nuevaCuenta());

        String cuentaNueva = actor.asksFor(
                ElNumeroDeCuenta.nuevaCuenta()
        );

        actor.remember("cuentaNueva", cuentaNueva);

        System.out.println("Cuenta principal: " + cuentaPrincipal);
        System.out.println("Nueva cuenta: " + cuentaNueva);
    }



    @Then("debería ver el mensaje {string}")
    public void verificarMensaje(String mensaje) {

        if (mensaje.equals("Account Opened!")) {

            // Verificar que la cuenta se abrió correctamente
            theActorInTheSpotlight().attemptsTo(
                    Ensure.that(ElTituloCuenta.obtener())
                            .isEqualTo(mensaje)
            );

            // Consultar el saldo inicial
            theActorInTheSpotlight().attemptsTo(
                    Click.on(ENLACE_RESUMEN_CUENTAS),
                    WaitUntil.the(TABLA_CUENTAS, isVisible())
                            .forNoMoreThan(Duration.ofSeconds(15))
            );

            String saldoInicial = theActorInTheSpotlight()
                    .asksFor(ElSaldoNuevaCuenta.obtener());

            theActorInTheSpotlight()
                    .remember("saldoInicialNuevaCuenta", saldoInicial);

            System.out.println("Saldo inicial: " + saldoInicial);

        } else if (mensaje.equals("Transfer Complete!")) {

            // Verificar que la transferencia se completó
            theActorInTheSpotlight().attemptsTo(
                    Ensure.that(TITULO_TRANSFERENCIA)
                            .textContent()
                            .isEqualTo(mensaje)
            );
        }
    }


    @When("transfiere {string} dólares de su cuenta principal a la nueva cuenta")
    public void transferirDinero(String monto) {

        theActorInTheSpotlight().attemptsTo(
                TransferirFondos.por(monto)
        );
    }


    @Then("debería ver que se transfirieron {string} de su cuenta principal a la nueva cuenta")
    public void verificarTransferencia(String monto) {

        Actor actor = theActorInTheSpotlight();

        String cuentaPrincipal = actor.recall("cuentaPrincipal");
        String cuentaNueva = actor.recall("cuentaNueva");

        actor.attemptsTo(
                Ensure.that(MONTO_RESULTADO)
                        .textContent()
                        .isEqualTo(monto),
                Ensure.that(CUENTA_ORIGEN_RESULTADO)
                        .textContent()
                        .isEqualTo(cuentaPrincipal),
                Ensure.that(CUENTA_DESTINO_RESULTADO)
                        .textContent()
                        .isEqualTo(cuentaNueva)
        );
    }


    @Then("el saldo de la nueva cuenta en el resumen de cuentas debería aumentar en {string}")
    public void verificarAumentoSaldo(String aumento) {

        Actor actor = theActorInTheSpotlight();

        // Recuperar el saldo anterior
        String saldoInicialTexto = actor.recall("saldoInicialNuevaCuenta");

        // Consultar el saldo actualizado
        actor.attemptsTo(
                Click.on(ENLACE_RESUMEN_CUENTAS),
                WaitUntil.the(TABLA_CUENTAS, isVisible())
                        .forNoMoreThan(Duration.ofSeconds(15))
        );

        String saldoFinalTexto = actor.asksFor(
                ElSaldoNuevaCuenta.obtener()
        );

        // Convertir los importes a números
        BigDecimal saldoInicial = new BigDecimal(
                saldoInicialTexto.replace("$", "").replace(",", "").trim()
        );

        BigDecimal saldoFinal = new BigDecimal(
                saldoFinalTexto.replace("$", "").replace(",", "").trim()
        );

        BigDecimal incremento = new BigDecimal(
                aumento.replace("$", "").replace(",", "").trim()
        );

        BigDecimal saldoEsperado = saldoInicial.add(incremento);

        actor.attemptsTo(
                Ensure.that(saldoFinal).isEqualTo(saldoEsperado)
        );

        System.out.println("Saldo inicial: " + saldoInicialTexto);
        System.out.println("Saldo final: " + saldoFinalTexto);
    }


    @When("realiza un pago a {string} por {string} dólares desde su cuenta principal")
    public void realizarPago(String beneficiario, String monto) {

        Actor actor = theActorInTheSpotlight();

        // Obtener la cuenta principal del cliente registrado
        actor.attemptsTo(
                Click.on(ENLACE_RESUMEN_CUENTAS),
                WaitUntil.the(TABLA_CUENTAS, isVisible())
                        .forNoMoreThan(Duration.ofSeconds(15))
        );

        String cuenta = actor.asksFor(ElNumeroCuentaPrincipal.obtener());
        actor.remember("cuentaPrincipalPago", cuenta);

        // Realizar el pago
        actor.attemptsTo(
                RealizarPago.a(beneficiario, monto, cuenta)
        );

        System.out.println("Cuenta utilizada para el pago: " + cuenta);
    }

    @Then("debería ver el título {string}")
    public void verificarTituloPago(String titulo) {

        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElResultadoDelPago.titulo())
                        .isEqualTo(titulo)
        );
    }

    @Then("debería ver el mensaje de pago exitoso para {string} por {string}")
    public void verificarMensajePago(String beneficiario, String monto) {

        Actor actor = theActorInTheSpotlight();

        String cuenta = actor.recall("cuentaPrincipalPago");

        String montoFormateado = new BigDecimal(monto)
                .setScale(2, RoundingMode.HALF_UP)
                .toPlainString();

        String mensajeEsperado = "Bill Payment to " + beneficiario
                + " in the amount of $" + montoFormateado
                + " from account " + cuenta
                + " was successful.";

        actor.attemptsTo(
                Ensure.that(ElResultadoDelPago.beneficiario())
                        .isEqualTo(beneficiario),

                Ensure.that(ElResultadoDelPago.monto())
                        .isEqualTo("$" + montoFormateado),

                Ensure.that(ElResultadoDelPago.cuenta())
                        .isEqualTo(cuenta),

                Ensure.that(ElResultadoDelPago.mensaje())
                        .isEqualTo(mensajeEsperado)
        );
    }

    @When("intenta realizar un pago con números de cuenta diferentes")
    public void intentarPagoConCuentasDiferentes() {

        theActorInTheSpotlight().attemptsTo(
                IntentarPagoConCuentasDiferentes.realizar()
        );
    }

    @Then("debería ver el mensaje de error {string}")
    public void verificarErrorPago(String mensaje) {

        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ERROR_CUENTAS)
                        .textContent()
                        .isEqualTo(mensaje)
        );
    }


    private String obtenerUsuarioRegistrado() {
        return theActorInTheSpotlight().recall("usuarioRegistrado");
    }
}

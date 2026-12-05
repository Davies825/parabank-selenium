
package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import pe.edu.cibertec.parabank.models.Cliente;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.*;

public class RegistrarCliente {

    public static Performable conDatos(Cliente cliente) {
        return Task.where("{0} completa el formulario de registro",
                Enter.theValue(cliente.nombre()).into(NOMBRE),
                Enter.theValue(cliente.apellido()).into(APELLIDO),
                Enter.theValue(cliente.direccion()).into(DIRECCION),
                Enter.theValue(cliente.ciudad()).into(CIUDAD),
                Enter.theValue(cliente.estado()).into(ESTADO),
                Enter.theValue(cliente.codigoPostal()).into(CODIGO_POSTAL),
                Enter.theValue(cliente.telefono()).into(TELEFONO),
                Enter.theValue(cliente.ssn()).into(SSN),
                Enter.theValue(cliente.usuario()).into(USUARIO),
                Enter.theValue(cliente.clave()).into(CONTRASENA),
                Enter.theValue(cliente.confirmacion()).into(CONFIRMAR_CONTRASENA),
                Click.on(BOTON_REGISTRAR)
        );
    }

    private RegistrarCliente() {
    }
}


package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.DataTableType;
import io.cucumber.java.ParameterType;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import pe.edu.cibertec.parabank.models.Cliente;

import java.util.Map;

public class ParameterDefinitions {

    @ParameterType(".*")
    public Actor actor(String nombre) {
        return OnStage.theActorCalled(nombre);
    }

    // TODO Pregunta 1: agrega un @DataTableType que convierta la tabla del formulario en un Cliente.

    @DataTableType
    public Cliente cliente(Map<String, String> datos) {
        return new Cliente(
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
    }
}

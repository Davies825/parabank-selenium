
package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaRegistro {

    public static final Target NOMBRE = Target.the("nombre")
            .locatedBy("#customer\\.firstName");

    public static final Target APELLIDO = Target.the("apellido")
            .locatedBy("#customer\\.lastName");

    public static final Target DIRECCION = Target.the("dirección")
            .locatedBy("#customer\\.address\\.street");

    public static final Target CIUDAD = Target.the("ciudad")
            .locatedBy("#customer\\.address\\.city");

    public static final Target ESTADO = Target.the("estado")
            .locatedBy("#customer\\.address\\.state");

    public static final Target CODIGO_POSTAL = Target.the("código postal")
            .locatedBy("#customer\\.address\\.zipCode");

    public static final Target TELEFONO = Target.the("teléfono")
            .locatedBy("#customer\\.phoneNumber");

    public static final Target SSN = Target.the("SSN")
            .locatedBy("#customer\\.ssn");

    public static final Target USUARIO = Target.the("usuario")
            .locatedBy("#customer\\.username");

    public static final Target CONTRASENA = Target.the("contraseña")
            .locatedBy("#customer\\.password");

    public static final Target CONFIRMAR_CONTRASENA = Target.the("confirmar contraseña")
            .locatedBy("#repeatedPassword");

    public static final Target BOTON_REGISTRAR = Target.the("botón Register")
            .locatedBy("//input[@type='submit' and @value='Register']");

    public static final Target MENSAJE_BIENVENIDA = Target.the("mensaje de bienvenida")
            .locatedBy("#rightPanel h1.title");

    public static final Target MENSAJE_REGISTRO = Target.the("mensaje de registro")
            .locatedBy("#rightPanel p");

    public static final Target ERROR_NOMBRE = Target.the("error del nombre")
            .locatedBy("//*[@id='customer.firstName.errors']");

    public static final Target ERROR_SSN = Target.the("error del SSN")
            .locatedBy("//*[@id='customer.ssn.errors']");

    public static final Target ERROR_CONFIRMACION = Target.the("error de confirmación")
            .locatedBy("//*[@id='repeatedPassword.errors']");

    private PaginaRegistro() {
    }
}

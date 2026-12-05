
package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaPagos {

    public static final Target NOMBRE_BENEFICIARIO = Target.the("nombre del beneficiario")
            .locatedBy("[name='payee.name']");

    public static final Target DIRECCION = Target.the("dirección del beneficiario")
            .locatedBy("[name='payee.address.street']");

    public static final Target CIUDAD = Target.the("ciudad")
            .locatedBy("[name='payee.address.city']");

    public static final Target ESTADO = Target.the("estado")
            .locatedBy("[name='payee.address.state']");

    public static final Target CODIGO_POSTAL = Target.the("código postal")
            .locatedBy("[name='payee.address.zipCode']");

    public static final Target TELEFONO = Target.the("teléfono")
            .locatedBy("[name='payee.phoneNumber']");

    public static final Target NUMERO_CUENTA = Target.the("número de cuenta del beneficiario")
            .locatedBy("[name='payee.accountNumber']");

    public static final Target VERIFICAR_CUENTA = Target.the("verificación del número de cuenta")
            .locatedBy("[name='verifyAccount']");

    public static final Target MONTO = Target.the("monto del pago")
            .locatedBy("[name='amount']");

    public static final Target CUENTA_ORIGEN = Target.the("cuenta desde la que se paga")
            .locatedBy("[name='fromAccountId']");

    public static final Target BOTON_ENVIAR = Target.the("botón enviar pago")
            .locatedBy("//input[@type='button' and @value='Send Payment']");
    public static final Target ENLACE_BILL_PAY = Target.the("enlace Bill Pay")
            .locatedBy("//a[@href='billpay.htm']");

    public static final Target TITULO_CONFIRMACION = Target.the("título de confirmación del pago")
            .locatedBy("//div[@id='rightPanel']//h1[normalize-space()='Bill Payment Complete']");

    public static final Target NOMBRE_RESULTADO = Target.the("beneficiario del pago realizado")
            .locatedBy("#payeeName");

    public static final Target MONTO_RESULTADO = Target.the("monto del pago realizado")
            .locatedBy("#amount");

    public static final Target CUENTA_RESULTADO = Target.the("cuenta utilizada para el pago")
            .locatedBy("#fromAccountId");

    public static final Target ERROR_CUENTAS = Target.the("error por números de cuenta diferentes")
            .locatedBy("#validationModel-verifyAccount-mismatch");

    public static final Target MENSAJE_CONFIRMACION = Target.the("mensaje de confirmación del pago")
            .locatedBy("//div[@id='rightPanel']//p[.//span[@id='payeeName']]");

    private PaginaPagos() {
    }
}

package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaCuenta {

    public static final Target TIPO_CUENTA = Target.the("tipo de cuenta")
            .locatedBy("#type");

    public static final Target CUENTA_ORIGEN = Target.the("cuenta de origen")
            .locatedBy("#fromAccountId");

    public static final Target BOTON_ABRIR_CUENTA = Target.the("botón abrir cuenta")
            .locatedBy("//input[@type='button' and @value='Open New Account']");

    public static final Target TITULO_CUENTA_ABIERTA = Target.the("título de cuenta abierta")
            .locatedBy("//div[@id='rightPanel']//h1[normalize-space()='Account Opened!']");

    public static final Target NUMERO_CUENTA_NUEVA = Target.the("número de cuenta nueva")
            .locatedBy("#newAccountId");

    public static final Target SALDO_CUENTA = Target.the("saldo de la cuenta")
            .locatedBy("#balance");

    public static final Target TABLA_CUENTAS = Target.the("tabla de cuentas")
            .locatedBy("#accountTable");

    public static final Target ENLACE_ABRIR_CUENTA = Target.the("enlace Open New Account")
            .locatedBy("//a[@href='openaccount.htm']");

    public static final Target ENLACE_RESUMEN_CUENTAS = Target.the("enlace Accounts Overview")
            .locatedBy("//a[@href='overview.htm']");

    public static final Target NUMERO_CUENTA_PRINCIPAL = Target.the("número de la cuenta principal")
            .locatedBy("#accountTable tbody tr:first-child td:first-child a");

    public static final Target SALDO_NUEVA_CUENTA = Target.the("saldo inicial de la nueva cuenta")
            .locatedBy("#accountTable tbody tr:nth-child(2) td:nth-child(2)");
    private PaginaCuenta() {
    }
}
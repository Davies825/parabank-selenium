package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaTransferencia {

    public static final Target MONTO = Target.the("monto a transferir")
            .locatedBy("#amount");

    public static final Target CUENTA_ORIGEN = Target.the("cuenta de origen")
            .locatedBy("#fromAccountId");

    public static final Target CUENTA_DESTINO = Target.the("cuenta de destino")
            .locatedBy("#toAccountId");

    public static final Target BOTON_TRANSFERIR = Target.the("botón transferir")
            .locatedBy("//input[@type='submit' and @value='Transfer']");

    public static final Target TITULO_TRANSFERENCIA = Target.the("título de transferencia")
            .locatedBy("//div[@id='rightPanel']//h1[normalize-space()='Transfer Complete!']");

    public static final Target MONTO_RESULTADO = Target.the("monto transferido")
            .locatedBy("#amountResult");

    public static final Target CUENTA_ORIGEN_RESULTADO = Target.the("cuenta de origen del resultado")
            .locatedBy("#fromAccountIdResult");

    public static final Target CUENTA_DESTINO_RESULTADO = Target.the("cuenta de destino del resultado")
            .locatedBy("#toAccountIdResult");

    public static final Target ENLACE_TRANSFERIR = Target.the("enlace Transfer Funds")
            .locatedBy("//a[@href='transfer.htm']");
    private PaginaTransferencia() {
    }
}
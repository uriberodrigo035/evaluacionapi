package com.nttdata.glue;

import com.nttdata.steps.ConsultarMascota;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import net.thucydides.core.annotations.Steps;

public class MascotaStepDef {

    @Steps  // mascota = new ConsultarMascota();
    ConsultarMascota mascota;


    @Given("defino la URL {string}")
    public void definoLaURL(String url) {
        mascota.setURL_BASE(url);
    }

    @Then("valido el codigo de respuesta sea {int}")
    public void validoElCodigoDeRespuestaSea(int statusCodeEsperado) {
        mascota.validarStatusCode(statusCodeEsperado);
    }

    @And("valido el cuerpo contiene el {string}, el {string} y la {int} correcta")
    public void validoElCuerpoContieneElStatusElCompleteYLaQuantityCorrecta(String status,String complete, int quantity) {
      mascota.validardatosorden(status,complete,quantity);

    }


    @When("envio una orden de compra con {int} y {int}")
    public void envioUnaOrdenDeCompraConPetIdYQuantity(int petId, int quantity) {
        mascota.envioOrdendecompra(petId,quantity);

    }
    @When("consulto la orden de ID {int}")
    public void consultoLaOdenDeID(int arg0) {
        mascota.consultoordendecompra(arg0);
    }


    @And("valido en el cuerpo de la orden que quantity no sea {int}")
    public void validoEnElCuerpoDeLaOrdenQueQuantityNoSea(int arg0) {
        // Write code here that turns the phrase above into concrete actions
        mascota.validocuerpodeorden();
    }
}

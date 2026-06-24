package com.newton;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

@QuarkusTest
class TarefaResourceTest {

    @Test
    void deveCriarBuscarAtualizarEExcluirUmaTarefa() {
        Integer id = given()
                .contentType("application/json")
                .body("{\"titulo\":\"Estudar Quarkus\",\"descricao\":\"Criar o CRUD\",\"concluida\":false}")
                .when().post("/tarefas")
                .then().statusCode(201)
                .body("titulo", equalTo("Estudar Quarkus"))
                .extract().path("id");

        given().when().get("/tarefas/{id}", id)
                .then().statusCode(200)
                .body("concluida", equalTo(false));

        given()
                .contentType("application/json")
                .body("{\"titulo\":\"Estudar Quarkus\",\"descricao\":\"CRUD finalizado\",\"concluida\":true}")
                .when().put("/tarefas/{id}", id)
                .then().statusCode(200)
                .body("concluida", equalTo(true));

        given().when().delete("/tarefas/{id}", id)
                .then().statusCode(204);
    }
}

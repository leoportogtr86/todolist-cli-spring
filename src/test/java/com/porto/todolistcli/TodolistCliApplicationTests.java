package com.porto.todolistcli;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import com.porto.todolistcli.model.Tarefa;
import com.porto.todolistcli.service.TarefaService;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE, properties = {
    "spring.datasource.url=jdbc:h2:mem:security_test",
    "spring.datasource.username=sa",
    "spring.datasource.password=",
    "spring.jpa.hibernate.ddl-auto=create-drop",
    "spring.h2.console.enabled=false",
    "app.cli.enabled=false"
})
class TodolistCliApplicationTests {
    @Autowired TarefaService service;

    @Test
    void createsAndDeletesSyntheticTask() {
        Tarefa tarefa = new Tarefa();
        tarefa.setDescricao("synthetic-task");
        tarefa.setConcluida(false);
        var created = service.criarTarefa(tarefa);
        assertNotNull(created.getId());
        assertEquals("synthetic-task", service.buscarTarefa(created.getId()).orElseThrow().getDescricao());
        service.excluirTarefa(created.getId());
        assertTrue(service.buscarTarefa(created.getId()).isEmpty());
    }
}

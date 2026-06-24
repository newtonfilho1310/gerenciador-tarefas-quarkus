package com.newton;

import jakarta.transaction.Transactional;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.net.URI;
import java.util.List;

@Path("/tarefas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TarefaResource {

    @GET
    public List<Tarefa> listar() {
        return Tarefa.listAll();
    }

    @GET
    @Path("/{id}")
    public Tarefa buscarPorId(@PathParam("id") Long id) {
        return Tarefa.<Tarefa>findByIdOptional(id)
                .orElseThrow(() -> new NotFoundException("Tarefa não encontrada."));
    }

    @POST
    @Transactional
    public Response criar(Tarefa tarefa) {
        tarefa.id = null;
        tarefa.persist();
        return Response.created(URI.create("/tarefas/" + tarefa.id))
                .entity(tarefa)
                .build();
    }

    @PUT
    @Path("/{id}")
    @Transactional
    public Tarefa atualizar(@PathParam("id") Long id, Tarefa dadosAtualizados) {
        Tarefa tarefa = Tarefa.<Tarefa>findByIdOptional(id)
                .orElseThrow(() -> new NotFoundException("Tarefa não encontrada."));

        tarefa.titulo = dadosAtualizados.titulo;
        tarefa.descricao = dadosAtualizados.descricao;
        tarefa.concluida = dadosAtualizados.concluida;
        return tarefa;
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public Response excluir(@PathParam("id") Long id) {
        boolean removida = Tarefa.deleteById(id);
        if (!removida) {
            throw new NotFoundException("Tarefa não encontrada.");
        }
        return Response.noContent().build();
    }
}

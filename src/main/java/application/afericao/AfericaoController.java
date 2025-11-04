package application.afericao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;


@RestController
@RequestMapping("/afericoes")
@Tag(name = "Aferições", description = "Gerencia is registros de aferições de sensores")
public class AfericaoController {
    @Autowired
    private AfericaoService afericaoService;

    @PostMapping
    @Operation(summary = "Insere uma nova aferição", 
        description = "Cria um novo registro na base de dados de aferição com dados enviados")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Aferição enviada com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos")
    })
    public AfericaoDTO insert(@RequestBody AfericaoInsertDTO novaAfericao) {
        return afericaoService.insert(novaAfericao);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtem os dados de uma aferição específica", 
        description = "Retorna os dados da aferição pelo ID informado.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Aferição encontrada"),
        @ApiResponse(responseCode = "404", description = "Aferição não encontrada")
    })
    public AfericaoDTO getOne(
        @Parameter(description = "Id da aferição a ser concluida")
        @PathVariable long id
        ) {
        return afericaoService.getOne(id);
    }

    @GetMapping
    @Operation(summary = "Obtem os dados de uma aferição específica", 
        description = "Retorna uma lista com todas as aferições registradas.")
    @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
    public Iterable<AfericaoDTO> getAll() {
        return afericaoService.getAll();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza aferição existente", 
        description = "altera os dados de uma aferição registrada, identificada pelo ID.")
     @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Aferição Alterada"),
        @ApiResponse(responseCode = "404", description = "Aferição não Alterada")
    })
    public AfericaoDTO update(
        @Parameter(description = "ID da aferção a ser atualizada")
        @PathVariable long id, @RequestBody AfericaoInsertDTO novosDados) {
        return afericaoService.update(id, novosDados);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remove uma aferição", description="Exclui uma aferição com base no ID informado")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Aferição Excluída"),
        @ApiResponse(responseCode = "404", description = "Aferição não Excluída")
    })
    public void remove( 
        @Parameter(description = "ID da aferição a ser removida")
        @PathVariable long id) {
       
        afericaoService.delete(id);
    }
}
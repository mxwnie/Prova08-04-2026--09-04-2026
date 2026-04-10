package crud.prova.Controller;

import crud.prova.Model.Veiculo;
import crud.prova.Service.VeiculoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/veiculo")
public class VeiculoController {
    private final VeiculoService service;

    public VeiculoController(VeiculoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Veiculo> listVeiculo(){
        return service.listVeiculo();
    }

    @GetMapping("/{id}")
    public Optional<Veiculo> searchVeiculo(Long id){
        return service.searchVeiculo(id);
    }

    @PostMapping
    public Veiculo createVeiculo(@RequestBody Veiculo veiculo){
        return service.createVeiculo(veiculo);
    }

    @PutMapping("/{id}")
    public Veiculo updateVeiculo(@PathVariable Long id, @RequestBody Veiculo veiculo){
        return service.updateVeiculo(id, veiculo);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVeiculo(@PathVariable Long id){
        service.deleteVeiculo(id);
        return ResponseEntity.noContent().build();
    }
}

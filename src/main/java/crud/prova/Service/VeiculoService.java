package crud.prova.Service;

import crud.prova.Model.Veiculo;
import crud.prova.Repository.VeiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VeiculoService {
    @Autowired
    VeiculoRepository veiculoRepo;

    public VeiculoRepository getVeiculoRepo() {
        return veiculoRepo;
    }

    public void setVeiculoRepo(VeiculoRepository veiculoRepo) {
        this.veiculoRepo = veiculoRepo;
    }

    public VeiculoService(VeiculoRepository veiculoRepo) {
        this.veiculoRepo = veiculoRepo;
    }

    public Veiculo createVeiculo(Veiculo veiculo){
        return veiculoRepo.save(veiculo);
    }

    public List<Veiculo> listVeiculo(){
        return veiculoRepo.findAll();
    }

    public Optional<Veiculo> searchVeiculo(Long id){
        return veiculoRepo.findById(id);
    }

    public Veiculo updateVeiculo(Long id, Veiculo veiculoEditado){
        return veiculoRepo.findById(id).map(Veiculo -> {
            Veiculo.setModelo(veiculoEditado.getModelo());
            Veiculo.setAnoFabricacao(veiculoEditado.getAnoFabricacao());
            Veiculo.setPlaca(veiculoEditado.getPlaca());
            return veiculoRepo.save(Veiculo);
        }).orElseThrow(() -> new RuntimeException("Veiculo nao encontrado."));
    }

    public void deleteVeiculo(Long id){
        veiculoRepo.deleteById(id);
    }

}

package crud.prova.Service;

import crud.prova.Model.VeiculoModel;
import crud.prova.Repository.VeiculoRepository;

import java.util.List;
import java.util.Optional;

public class VeiculoService {
    VeiculoRepository veiculoRepository;

    public VeiculoRepository getVeiculoRepository() {
        return veiculoRepository;
    }

    public void setVeiculoRepository(VeiculoRepository veiculoRepository) {
        this.veiculoRepository = veiculoRepository;
    }

    public VeiculoModel createVeiculo(){
        VeiculoModel v = new VeiculoModel();
        v.setModelo(v.getModelo());
        v.setAnoFabricacao(v.getAnoFabricacao());
        v.setPlaca(v.getPlaca());

        return veiculoRepository.save(v);
    }

    public List<VeiculoModel> listVeiculo(){
        return veiculoRepository.findAll();
    }

    public VeiculoModel updateVeiculo(Long id, VeiculoModel veiculoEditado){
        return veiculoRepository.findById(id).map(VeiculoModel -> {
            VeiculoModel.setModelo(veiculoEditado.getModelo());
            VeiculoModel.setAnoFabricacao(veiculoEditado.getAnoFabricacao());
            VeiculoModel.setPlaca(veiculoEditado.getPlaca());
            return veiculoRepository.save(VeiculoModel);
        }).orElseThrow(() -> new RuntimeException("Veiculo nao encontrado."));
    }


}

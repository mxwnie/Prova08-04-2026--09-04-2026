package crud.prova.Service;

import crud.prova.Model.AcessorioModel;
import crud.prova.Repository.AcessorioRepository;
import crud.prova.Repository.VeiculoRepository;

public class AcessorioService {
    AcessorioRepository acessorioRepository;

    public AcessorioRepository getAcessorioRepository() {
        return acessorioRepository;
    }

    public void setAcessorioRepository(AcessorioRepository acessorioRepository) {
        this.acessorioRepository = acessorioRepository;
    }

    public AcessorioModel addAcessorio(Long id){
        AcessorioModel a = new AcessorioModel();
        a.setNome(a.getNome());
        return acessorioRepository.save(a);
    }

    public void removeAcessorio(Long id){
        acessorioRepository.deleteById(id);
    }

}

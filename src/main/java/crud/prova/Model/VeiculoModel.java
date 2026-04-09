package crud.prova.Model;

import jakarta.persistence.*;

@Entity(name = "Veiculo")
@Table(name = "tb_veiculo")
public class VeiculoModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String modelo;
    private int anoFabricacao;
    private String placa;
    @OneToMany
    private AcessorioModel item;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnoFabricacao() {
        return anoFabricacao;
    }

    public void setAnoFabricacao(int anoFabricacao) {
        this.anoFabricacao = anoFabricacao;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public AcessorioModel getItem() {
        return item;
    }

    public void setItem(AcessorioModel item) {
        this.item = item;
    }
}

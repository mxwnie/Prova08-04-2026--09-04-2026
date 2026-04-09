package crud.prova.Model;

import jakarta.persistence.*;

@Entity(name = "Acessorio")
@Table(name = "tb_acessorio")
public class AcessorioModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}

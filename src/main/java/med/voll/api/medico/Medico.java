package med.voll.api.medico;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Table(name = "medicos")
@Entity(name = "Medico")
public class Medico {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String nome;
  private String email;
  private String crm;

  @Enumerated(EnumType.STRING)
  private Especialidade especialidade;

  public Medico(String nome, String email, String crm, Especialidade especialidade) {
    this.nome = nome;
    this.email = email;
    this.crm = crm;
    this.especialidade = especialidade;
  }

  public Medico() {

  }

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

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getCrm() {
    return crm;
  }

  public void setCrm(String crm) {
    this.crm = crm;
  }

  public Especialidade getEspecialidade() {
    return especialidade;
  }

  public void setEspecialidade(Especialidade especialidade) {
    this.especialidade = especialidade;
  }

  public void atualizarInformacoes(AtualizacaoMedicoDTO dados) {
    if (dados.nome() != null) {
      this.nome = dados.nome();
    }

    if (dados.email() != null) {
      this.email = dados.email();
    }
  }

}

package med.voll.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import med.voll.api.medico.AtualizacaoMedicoDTO;
import med.voll.api.medico.CadastroMedicoDTO;
import med.voll.api.medico.ListagemMedicoDTO;
import med.voll.api.medico.Medico;
import med.voll.api.medico.MedicoRepository;

@RestController
@RequestMapping("/medicos")
public class MedicoController {

  @Autowired
  private MedicoRepository repository;

  @PostMapping
  @Transactional
  public void cadastrar(@RequestBody @Valid CadastroMedicoDTO dados) {
    repository.save(new Medico(dados.nome(), dados.email(), dados.crm(), dados.especialidade()));
  }

  @GetMapping
  public List<ListagemMedicoDTO> listar() {
    return repository.findAll().stream().map(ListagemMedicoDTO::new).toList();
  }

  @PatchMapping("/{id}")
  @Transactional
  public void atualizar(@PathVariable Long id, @RequestBody AtualizacaoMedicoDTO dados) {
    var medico = repository.getReferenceById(id);
    medico.atualizarInformacoes(dados);
  }

  @DeleteMapping("/{id}")
  @Transactional
  public void excluir(@PathVariable Long id) {
    repository.deleteById(id);
  }

}

package com.example.emprestimos.service;

import com.example.emprestimos.model.Equipamento;
import com.example.emprestimos.model.TipoEquipamento;
import com.example.emprestimos.repository.EquipamentoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipamentoService {

    private final EquipamentoRepository equipamentoRepository;

    public EquipamentoService(EquipamentoRepository equipamentoRepository){
        this.equipamentoRepository = equipamentoRepository;
    }

    public List<Equipamento> listar(TipoEquipamento tipo, Boolean disponivel){
        if ( tipo != null && disponivel != null){
            return equipamentoRepository.findByTipoAndDisponivel(tipo, disponivel);

        }
        if (tipo != null){
            return equipamentoRepository.findByTipo(tipo);

        }
        if (disponivel != null){
            return equipamentoRepository.findByDisponivel(disponivel);

        }
        return equipamentoRepository.findAll();
    }
    public Equipamento buscar(Long id){
        return equipamentoRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Equipamento não encontrado"));
    }

    public Equipamento cadastrar(Equipamento equipamento){
        if (equipamentoRepository.existsByPatrimonio(equipamento.getPatrimonio())){
            throw new IllegalStateException("Patrimônio já cadastrado");
        }
        equipamento.setDísponivel(true);
        return equipamentoRepository.save(equipamento);
    }
    public Equipamento atualizar(Long id, Equipamento dados){
        Equipamento equipamento = buscar(id);
        equipamento.setNome(dados.getNome());
        equipamento.setTipo(dados.getTipo());
        return equipamentoRepository.save(equipamento);
    }

    public void remover(Long id){
        Equipamento equipamento = buscar(id);
        equipamentoRepository.delete(equipamento);
    }
}

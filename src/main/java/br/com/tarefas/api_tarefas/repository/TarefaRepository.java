/**
 * Trabalho de Desenvolvimento Web Back-end: Implementação de uma API de Tarefas
 *
 * @author Luiz Guilherme Alves de Faria
 * @ru 4428402
 */
package br.com.tarefas.api_tarefas.repository;

import br.com.tarefas.api_tarefas.model.Tarefa; // <-- A CORREÇÃO ESTÁ AQUI
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {

}
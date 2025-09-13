package com.jfontinele.dao;

import com.jfontinele.excecao.AlunoNaoEncontradoException;
import com.jfontinele.modelo.Aluno;
import java.util.List;


public interface AlunoDAO
{
	String inclui(Aluno umAluno);
	void altera(Aluno umAluno) throws AlunoNaoEncontradoException;
	void exclui(String id) throws AlunoNaoEncontradoException;
	Aluno recuperaUmAluno(String numero) throws AlunoNaoEncontradoException;
	List<Aluno> recuperaAlunos();
}
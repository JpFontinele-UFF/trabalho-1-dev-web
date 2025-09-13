package com.jfontinele;

import com.jfontinele.dao.AlunoDAO;
import com.jfontinele.excecao.AlunoNaoEncontradoException;
import com.jfontinele.modelo.Aluno;
import com.jfontinele.util.FabricaDeDAOs;
import com.jfontinele.util.Util;
import java.util.List;
import java.util.Scanner;

public class Main
{	public static void main (String[] args) 
	{
		String matricula;
		String nome;
		String dataIngresso;
		String email;
		double cr;

		Aluno umAluno;

		AlunoDAO alunoDAO = FabricaDeDAOs.getDAO(AlunoDAO.class);

		Scanner scanner = new Scanner(System.in);
		boolean continua = true;
		while (continua)
		{	System.out.println('\n' + "O que você deseja fazer?");
			System.out.println('\n' + "1. Cadastrar um aluno");
			System.out.println("2. Alterar um aluno");
			System.out.println("3. Remover um aluno");
			System.out.println("4. Listar todos os alunos");
			System.out.println("5. Sair");
						
			System.out.print('\n' + "Digite um número entre 1 e 5: ");
			int opcao = Integer.parseInt(scanner.nextLine());
					
			switch (opcao)
			{ case 1:
				{
					System.out.print('\n' + "Informe a matrícula do aluno: ");
					matricula = scanner.nextLine();

					System.out.print('\n' + "Informe o nome do aluno: ");
					nome = scanner.nextLine();

					System.out.print('\n' + "Informe a data de ingresso do aluno [DD-MM-AAAA] : ");
					dataIngresso = scanner.nextLine();

					System.out.print('\n' +"Informe o e-mail do aluno: ");
					email = scanner.nextLine();

					System.out.print('\n' + "Informe o CR do aluno: ");
					cr = Double.parseDouble(scanner.nextLine());

					umAluno = new Aluno(matricula, nome, email, Util.strToLocalDate(dataIngresso), cr);

					String id = alunoDAO.inclui(umAluno);

					System.out.println('\n' + "Aluno com matrícula " + id + " incluído com sucesso!");

					break;
				}

				case 2:
				{
					System.out.print('\n' + "Digite a matrícula do aluno que você deseja alterar: ");
					String resposta = scanner.nextLine();

					try
					{
						umAluno = alunoDAO.recuperaUmAluno(resposta);
					}
					catch(AlunoNaoEncontradoException e)
					{    System.out.println('\n' + e.getMessage());
						break;
					}

					System.out.println('\n' +
						"Matrícula = " + umAluno.getMatricula() +
						"    Nome = " + umAluno.getNome() +
						"    Email = " + umAluno.getEmail() +
						"    CR = " + umAluno.getCr());

					System.out.println('\n' + "O que você deseja alterar?");
					System.out.println('\n' + "1. Nome");
					System.out.println("2. Email");
					System.out.println("3. CR");

					System.out.print('\n' + "Digite um número de 1 a 3: ");
					int opcaoAlteracao = Integer.parseInt(scanner.nextLine());

					switch (opcaoAlteracao)
					{    case 1:
							System.out.print('\n' + "Digite o novo nome: ");
							String novoNome = scanner.nextLine();

							umAluno.setNome(novoNome);

							try
							{
								alunoDAO.altera(umAluno);

								System.out.println('\n' +
									"Alteração de nome efetuada com sucesso!");
							}
							catch(AlunoNaoEncontradoException e)
							{    System.out.println('\n' + e.getMessage());
							}

							break;

						case 2:
							System.out.print('\n' + "Digite o novo email: ");
							String novoEmail = scanner.nextLine();

							umAluno.setEmail(novoEmail);

							try
							{
								alunoDAO.altera(umAluno);

								System.out.println('\n' +
									"Alteração de email efetuada com sucesso!");
							}
							catch(AlunoNaoEncontradoException e)
							{    System.out.println('\n' + e.getMessage());
							}

							break;

						case 3:
							System.out.print('\n' + "Digite o novo CR: ");
							double novoCr = Double.parseDouble(scanner.nextLine());

							umAluno.setCr(novoCr);

							try
							{
								alunoDAO.altera(umAluno);

								System.out.println('\n' +
									"Alteração de CR efetuada com sucesso!");
							}
							catch(AlunoNaoEncontradoException e)
							{    System.out.println('\n' + e.getMessage());
							}

							break;

						default:
							System.out.println('\n' + "Opção inválida!");
					}

					break;
				}

				case 3:
				{
					System.out.print('\n' + "Digite a matrícula do aluno que você deseja remover: ");
					String resposta = scanner.nextLine();

					try
					{
						umAluno = alunoDAO.recuperaUmAluno(resposta);
					}
					catch(AlunoNaoEncontradoException e)
					{    System.out.println('\n' + e.getMessage());
						break;
					}

					System.out.println('\n' +
						"Matrícula = " + umAluno.getMatricula() +
						"    Nome = " + umAluno.getNome());

					System.out.print('\n' + "Confirma a remoção do aluno? (s/n): ");
					String resp = scanner.nextLine();

					if(resp.equalsIgnoreCase("s"))
					{    try
						{
							alunoDAO.exclui (umAluno.getMatricula());
							System.out.println('\n' +
								"Aluno removido com sucesso!");
						}
						catch(AlunoNaoEncontradoException e)
						{    System.out.println('\n' + e.getMessage());
						}
					}
					else
					{    System.out.println('\n' + "Aluno não removido.");
					}

					break;
				}

				case 4:
				{
					List<Aluno> alunos = alunoDAO.recuperaAlunos();

					for (Aluno aluno : alunos)
					{
						System.out.println('\n' +
							"Matrícula = " + aluno.getMatricula() +
							"  Nome = " + aluno.getNome() +
							"  Email = " + aluno.getEmail() +
							"  Data Ingresso = " + Util.dateToStr(aluno.getDataIngresso()) +
							"  CR = " + aluno.getCr());
					}

					break;
				}

				case 5:
				{	continua = false;
					break;
				}

				default:
					System.out.println('\n' + "Opção inválida!");
			}
		}		
	}
}

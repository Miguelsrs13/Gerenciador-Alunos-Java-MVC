package controller;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JLabel;

import model.Aluno;
import view.AlunoComponent;
import view.JanelaPrincipal;

public class AlunoController {

    /**
     * @author Raphael
     */
    
    private JanelaPrincipal view;
    private Aluno model;

    public AlunoController(Aluno model, JanelaPrincipal view) {
        this.view = view;
        this.model = model;
        
        setListeners();
    }
    
    // Adiciona escutadores para todos os componentes das views necessarios
    public void setListeners() {
        
        // Listener para o botao adicionar aluno    
        view.addListenerAddButton(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent arg0) {
                
                /*
                 * 
                 * TODO Slide 11
                 * 
                 */
                
                try {
                    //valida dados
                    if (validate()) {
                        //salva na base de dados
                        salvarAluno();
                        //atualiza na tela
                        loadAlunos();
                        //vai limpar os text 
                        view.clear();
                        //mostrar q foi salvo
                        view.showMessage("Aluno foi salvo");
                    }else{
                        view.showMessage("Matricula ja existe");
                    }
                } catch (NumberFormatException e) {
                    // TODO: handle exception
                    view.showMessage("matricula invalida");
                }


            }
        });

        // Lista com todos os AlunoComponents da view
        ArrayList<AlunoComponent> lista = view.getComponentList();
        
        // Listener para atualizar os dados do aluno
        for (int aux = 0; aux < lista.size(); aux++) {
            
            final int i = aux;
            lista.get(i).addListenerUpdateButton(new ActionListener() {
                private int id;

                @Override
                public void actionPerformed(ActionEvent e) {    
                    /*
                     * 
                     * TODO Slide 15
                     * 
                     */

                    if (lista.get(i).getButtonEditar().getText().equals("Editar")) {
                        this.id = lista.get(i).getMatricula();
                        
                        lista.get(i).getButtonEditar().setText("Salvar");
                        lista.get(i).setBackground(Color.CYAN);

                        //ativa o formulario
                        lista.get(i).setEnableComponents(true);

                    } else if (lista.get(i).getButtonEditar().getText().equals("Salvar")) {
                    
                        lista.get(i).getButtonEditar().setText("Editar");
                        lista.get(i).setBackground(lista.get(i).getParent().getBackground());

                        //atualiza as informacoes 
                        updateAluno(id, lista.get(i).getMatricula(), lista.get(i).getName());

                        //desativa 
                        lista.get(i).setEnableComponents(false);

                    }
                }
            });
        }

        // Listener para deletar um aluno
        for (int aux = 0; aux < lista.size(); aux++) {

            final int i = aux;
            lista.get(i).addListenerDeleteButton(new ActionListener() {
                
                @Override
                public void actionPerformed(ActionEvent e) {
                    /*
                     * 
                     * TODO Slide 13
                     * 
                     */

					view.showMessage("Aluno " + lista.get(i).getName()+ "removido!");
					deleteAluno(lista.get(i).getMatricula());
				}
            });
        }
    
    }

    // Verifica se os dados de matrícula e nome do aluno são válidos
    public boolean validate() {

        // Pega os dados da view
        int matricula = view.getMatricula();
        String nome = view.getNameAluno();

        // Verifica se a matricula é válida
        ArrayList<Aluno> alunos = model.getAlunos();
        for (int i = 0; i < alunos.size(); i++) {
            if (alunos.get(i).getMatricula() == matricula) {
                return false;
            }
        }

        return true;
    }

    public void salvarAluno() {
        /*
         * 
         * TODO Slide 10
         * 
         */

		//pega dados do view
		int matricula = view.getMatricula();
		String nome = view.getNameAluno();

		//passa dados pro modelo
		model.addAluno(matricula, nome);
    }

    // Atualiza o modelo de acordo com os dados da view
    public void updateAluno(int id, int matricula, String nome) {
        /*
         * 
         * TODO Slide 14
         * 
         */

		ArrayList<Aluno> alunos = model.getAlunos();

		for (int i = 0; i < alunos.size(); i++) {
			if (alunos.get(i).getMatricula() == id) {
				alunos.get(i).setMatricula(matricula);
				alunos.get(i).setNome(nome);
				loadAlunos();
				return;
			}
		}
    }

    // Deleta o aluno na base de dados
    public void deleteAluno(int matricula) {
        /*
         * 
         * TODO Slide 12
         * 
         */

		ArrayList<Aluno> alunos = model.getAlunos();
		for (int i = 0; i < alunos.size(); i++) {
			
			if (alunos.get(i).getMatricula() == matricula) {
				alunos.remove(i);
				loadAlunos();
				return;
			}

		}
    }
    
    // Atualiza a view com os dados do modelo
    private void loadAlunos() {
        // Recria toda a lista de alunos do painel
        view.getPanelAlunos().removeAll();
        view.getPanelAlunos().repaint();
        
        ArrayList<AlunoComponent> lista = view.getComponentList();
        
        // Cabeçalho 
        JLabel labelMatricula = new JLabel("Matricula");
        labelMatricula.setPreferredSize(new Dimension(80, 20));
        view.getPanelAlunos().add(labelMatricula);
        
        JLabel labelNome = new JLabel("Nome");
        labelNome.setPreferredSize(new Dimension(380, 20));
        view.getPanelAlunos().add(labelNome);
        
        // Acessa as informações do modelo
        ArrayList<Aluno> alunos = model.getAlunos();
        lista.clear();
        
        // Cria um AlunoComponent para cada aluno da lista
        for(int i=0; i<alunos.size(); i++) {
            lista.add(new AlunoComponent(alunos.get(i).getMatricula()+"", alunos.get(i).getNome()));
        }
        
        for(int i=0; i<lista.size(); i++) {
            view.getPanelAlunos().add(lista.get(i));
        }
        
        // Atualiza o tamanho do painel de acordo com o número de alunos
        view.getPanelAlunos().setPreferredSize(new Dimension(200, alunos.size()*50));
        
        view.repaint();
        view.validate();
        
        // Adiciona um escutador para cada botão das views
        setListeners();
    }

}

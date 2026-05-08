package classe;

public class Turma {
	
	private String nomeTurma;
	
    private String turno;
    
    private int quantidadeAlunos;
	
    public Turma(String nomeTurma, String turno, int quantidadeAlunos) {
    	
    	this.nomeTurma = nomeTurma;
    	
        this.turno = turno;
        
        this.quantidadeAlunos = quantidadeAlunos;
	}

	public String getNomeTurma() {
		return nomeTurma;
	}
    
	public void setNomeTurma(String nomeTurma) {
		this.nomeTurma = nomeTurma;
	}
	
	public String getTurno() {
		return turno;
	}
	
	public void setTurno(String turno) {
		this.turno = turno;
	}
	
	public int getQuantidadeAlunos() {
		return quantidadeAlunos;
	}
	
	public void setQuantidadeAlunos(int quantidadeAlunos) {
		this.quantidadeAlunos = quantidadeAlunos;
	}
	
	public void adicionarAluno() {

	    quantidadeAlunos++;

	}
	
	public void removerAluno() {

	    quantidadeAlunos--;
	}
	
	public void mostrarTurma() {
		System.out.println("Turma: " + nomeTurma);
	    System.out.println("Turno: " + turno);
	    System.out.println("Quantidade de alunos: " + quantidadeAlunos);

	    }
}

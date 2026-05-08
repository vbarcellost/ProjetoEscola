package classe;

public class Main {
	public static void main(String[] args) {

        Turma turma1 = new Turma("EBAC2026", "Noite", 30);

        turma1.mostrarTurma();
        
        Professor professor1 = new Professor("Carlos", "Matemática");

        Aluno aluno1 = new Aluno("Vivi", 18, "2026001");

        Materia1 materia1 = new Materia1("Matemática");

        Materia2 materia2 = new Materia2("Português");

        Boletim boletim1 = new Boletim(8.5, 7.0);

        professor1.mostrarProfessor();

        System.out.println();

        aluno1.mostrarAluno();

        System.out.println();

        materia1.mostrarMateria();

        materia2.mostrarMateria();

        System.out.println();

        boletim1.mostrarBoletim();


    }
}

package classe;

public class Boletim {

    private double nota1;
    private double nota2;

    public Boletim(double nota1, double nota2) {

        this.nota1 = nota1;
        this.nota2 = nota2;

    }

    public double calcularMedia() {

        return (nota1 + nota2) / 2;

    }

    public void mostrarBoletim() {

        System.out.println("Nota 1: " + nota1);
        System.out.println("Nota 2: " + nota2);
        System.out.println("Média: " + calcularMedia());

    }

}
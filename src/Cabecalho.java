
public class Cabecalho {

    private String faculdade;
    private String aluno;
    private String professor;
    private String tema;

    public Cabecalho(String faculdade, String aluno,
                     String professor, String tema) {

        this.faculdade = faculdade;
        this.aluno = aluno;
        this.professor = professor;
        this.tema = tema;
    }

    public void exibirCabecalho() {

        System.out.println("==========================================");
        System.out.println("                 QUIZ                     ");
        System.out.println("==========================================");

        System.out.println("Faculdade: " + faculdade);
        System.out.println("Aluno: " + aluno);
        System.out.println("Professor: " + professor);
        System.out.println("Tema: " + tema);

        System.out.println("==========================================");
    }
}


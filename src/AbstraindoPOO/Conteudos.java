package AbstraindoPOO;

public class Conteudos {
    protected static final double XP_Padrao = 10d;
    private String titulo;
    private String descrição;

    public double calcularXP(){
        return XP_Padrao;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescrição() {
        return descrição;
    }

    public void setDescrição(String descrição) {
        this.descrição = descrição;
    }
}

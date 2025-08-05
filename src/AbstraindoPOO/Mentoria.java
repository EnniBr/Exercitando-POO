package AbstraindoPOO;

import java.time.LocalDate;

public class Mentoria extends Conteudos {
    private int cargaHoraria;
    private LocalDate data;

//    public Mentoria(String titulo, String descrição, int cargaHoraria) {
//        this.titulo = titulo;
//        this.descrição = descrição;
//        this.cargaHoraria = cargaHoraria;
//    }

    @Override
    public double calcularXP() {
        return XP_Padrao + (cargaHoraria*10);
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "Mentoria{" +
                "titulo=" + getTitulo() +
                ", descrição=" + getDescrição() +
                ", data=" + data +
                ", cargaHoraria=" + cargaHoraria +
                ", XP=" + calcularXP() +
                '}';
    }
}

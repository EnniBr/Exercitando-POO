package AbstraindoPOO;

import java.time.LocalDate;

public class Curso extends Conteudos {
    private LocalDate data;
    private int cargaHoraria;

    @Override
    public double calcularXP() {
        return XP_Padrao + (cargaHoraria*5);
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    @Override
    public String toString() {
        return "Curso{" +
                "titulo=" + getTitulo() +
                ", descrição=" + getDescrição() +
                ", data=" + data +
                ", cargaHoraria=" + cargaHoraria +
                ", XP=" + calcularXP() +
                '}';
    }
}

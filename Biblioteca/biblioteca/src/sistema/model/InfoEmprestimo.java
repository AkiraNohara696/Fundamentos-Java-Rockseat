package sistema.emprestimo;

import java.time.LocalDate;

public class InfoEmprestimo {
    private Integer id;
    private LocalDate dataSaida;
    private Integer dataRetorno;

    public InfoEmprestimo(Integer id, LocalDate dataSaida, Integer dataRetorno) {
        this.id = id;
        this.dataSaida = dataSaida;
        this.dataRetorno = dataRetorno;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDate getDataSaida() {
        return dataSaida;
    }

    public void setDataSaida(LocalDate dataSaida) {
        this.dataSaida = dataSaida;
    }

    public Integer getDataRetorno() {
        return dataRetorno;
    }

    public void setDataRetorno(Integer dataRetorno) {
        this.dataRetorno = dataRetorno;
    }

    @Override
    public String toString() {
        return "InfoEmprestimo{" +
                "id=" + id +
                ", dataSaida=" + dataSaida +
                ", dataRetorno=" + dataRetorno +
                '}';
    }
}

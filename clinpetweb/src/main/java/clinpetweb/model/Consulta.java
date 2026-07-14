package clinpetweb.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class Consulta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nomeMedico;
    private String nomePet;
    private String nomeTutor;
    private String dataConsulta;
    private String horaConsulta;
    private String observacoes;


    public Consulta() {
    }


    public Long getId() {
        return id;
    }


    // IMPORTANTE PARA EDITAR
    public void setId(Long id) {
        this.id = id;
    }


    public String getNomeMedico() {
        return nomeMedico;
    }


    public void setNomeMedico(String nomeMedico) {
        this.nomeMedico = nomeMedico;
    }


    public String getNomePet() {
        return nomePet;
    }


    public void setNomePet(String nomePet) {
        this.nomePet = nomePet;
    }


    public String getNomeTutor() {
        return nomeTutor;
    }


    public void setNomeTutor(String nomeTutor) {
        this.nomeTutor = nomeTutor;
    }


    public String getDataConsulta() {
        return dataConsulta;
    }


    public void setDataConsulta(String dataConsulta) {
        this.dataConsulta = dataConsulta;
    }


    public String getHoraConsulta() {
        return horaConsulta;
    }


    public void setHoraConsulta(String horaConsulta) {
        this.horaConsulta = horaConsulta;
    }


    public String getObservacoes() {
        return observacoes;
    }


    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

}
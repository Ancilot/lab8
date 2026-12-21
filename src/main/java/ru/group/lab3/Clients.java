package ru.group.lab3;

import jakarta.persistence.*;

@Entity
@Table(name = "clients")
public class Clients {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_client")
    private Long idClient;

    @Column(name = "surname")
    private String surname;

    @Column(name = "name_client")
    private String nameClient;

    @Column(name = "patrontmic")
    private String patrontmic;

    @Column(name = "number_client")
    private String numberClient;

    @Column(name = "email")
    private String email;

    public Clients() {
    }

    public Long getIdClient() {
        return idClient;
    }

    public void setIdClient(Long idClient) {
        this.idClient = idClient;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getNameClient() {
        return nameClient;
    }

    public void setNameClient(String nameClient) {
        this.nameClient = nameClient;
    }

    public String getPatrontmic() {
        return patrontmic;
    }

    public void setPatrontmic(String patrontmic) {
        this.patrontmic = patrontmic;
    }

    public String getNumberClient() {
        return numberClient;
    }

    public void setNumberClient(String numberClient) {
        this.numberClient = numberClient;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}


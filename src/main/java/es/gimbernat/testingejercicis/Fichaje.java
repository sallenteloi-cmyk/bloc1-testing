package es.gimbernat.testingejercicis;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Fichaje {

    public enum Tipo {
        ENTRADA, SALIDA
    }

    private Tipo tipo;
    private LocalDateTime fechaHora;


    public Fichaje(Tipo tipo) {
        this.tipo = tipo;
        this.fechaHora = LocalDateTime.now();
    }


    public Tipo getTipo() {
        return tipo;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }


    @Override
    public String toString() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return "Fichaje [" + tipo + "] - " + fechaHora.format(formato);
    }
}




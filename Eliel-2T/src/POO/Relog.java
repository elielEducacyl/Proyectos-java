package POO;

public class Relog {
    /*
      crear clase que se llame relog, que almacene h:m:s
      con los metodos habituales y con 2 constructores, uno con hora en
      formato de 12 h y otro con formato 24
     */
    private int hora;
    private int minutos;
    private int segundos;
    private String horario;
    private boolean esMilitar;

    // Verifica que la el tiempo ingresado sea correcto
    public Relog(int segundos, int minutos, int hora) {
        if (hora > 0 && hora < 25)
            this.hora = hora;
        else
            this.hora = 24;
        if (minutos > 0 && minutos < 60)
            this.minutos = minutos;
        else
            this.minutos = 60;
        if (segundos > 0 && segundos < 60)
            this.segundos = segundos;
        else
            this.segundos = 60;

        if (hora > 12)
            this.horario = "PM";
        else
            this.horario = "AM";

        esMilitar = true;
    }

    // verifica que el tiempo ingresado sea correcto y
    // convierte el formato a 12H
    public Relog(int segundos, int minutos, int hora, String horario) {
        if (hora > 0 && hora < 25)
            this.hora = hora;
        else {
            this.hora = 1;
            this.horario = "PM";
        }

        if (minutos > 0 && minutos < 60)
            this.minutos = minutos;
        else
            this.minutos = 60;
        if (segundos > 0 && segundos < 60)
            this.segundos = segundos;
        else
            this.segundos = 60;

        if (horario.equalsIgnoreCase("PM")) {
            this.horario = "PM";
        } else if (horario.equalsIgnoreCase("AM")) {
            this.horario = "AM";
        }
        esMilitar = false;
    }

    public Relog (Relog relog) {
        this.hora = relog.hora;
        this.minutos = relog.minutos;
        this.segundos = relog.segundos;
        this.horario = relog.horario;
        this.esMilitar = relog.esMilitar;
    }

    public int getHora() {
        return hora;
    }

    public void setHora(int hora) {
        this.hora = hora;
    }

    public int getMinutos() {
        return minutos;
    }

    public void setMinutos(int minutos) {
        this.minutos = minutos;
    }

    public int getSegundos() {
        return segundos;
    }

    public void setSegundos(int segundos) {
        this.segundos = segundos;
    }

    public void setEsMilitar(boolean esMilitar) {
        this.esMilitar = esMilitar;
    }

    public boolean getEsMilitar() {
        return esMilitar;
    }

    // Si es militar, lo convierte a 12h y devuelve
    public String mostrarHora12(Relog relog) {
        Relog temp = new Relog(relog);
        if (temp.esMilitar && temp.hora > 12) {
            int horaFinal = temp.hora-12;
            return horaFinal+":"+temp.minutos+":"+temp.segundos+" "+temp.horario;
        }
        return temp.hora+":"+temp.minutos+":"+temp.segundos+" "+temp.horario;
    }

    // Si no es militar, lo convierte a militar y devuelve
    public String mostrarHora24(Relog relog) {
        Relog temp = new Relog(relog);
        if  (!temp.esMilitar && temp.horario.equals("PM")) {
            int horaFinal = hora += 12;
            if (horaFinal > 24)
                horaFinal -=24;
            return horaFinal+":"+temp.minutos+":"+temp.segundos;
        }
        return temp.hora+":"+temp.minutos+":"+temp.segundos;
    }
}

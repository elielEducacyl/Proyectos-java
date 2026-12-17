package AcOrdenadores;

import java.util.Arrays;

public class Ordenador {

    // Atributos
    private String ID;
    private String cpu;
    private int ram;
    private String gpu;
    private boolean activo;
    private String[] disk;

    // Constructor general
    public Ordenador(
            String ID, String cpu, int ram, String gpu,
            boolean activo, String... disk) {
        this.ID = ID;
        this.cpu = cpu;
        this.ram = ram;
        this.gpu = gpu;
        this.activo = activo;
        this.disk = disk;
    }

    // Constructor de copia
    public Ordenador (Ordenador ordenador) {
        this.ID = ordenador.ID;
        this.cpu = ordenador.cpu;
        this.ram = ordenador.ram;
        this.gpu = ordenador.gpu;
        this.activo = ordenador.activo;
        this.disk =  Arrays.copyOf(ordenador.disk, ordenador.disk.length);
    }

    //Getters y Setters
    public String[] getDisk() {
        return disk;
    }

    public void setDisk(String[] disk) {
        this.disk = disk;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public String getGpu() {
        return gpu;
    }

    public void setGpu(String gpu) {
        this.gpu = gpu;
    }

    public int getRam() {
        return ram;
    }

    public void setRam(int ram) {
        this.ram = ram;
    }

    public String getCpu() {
        return cpu;
    }

    public void setCpu(String cpu) {
        this.cpu = cpu;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    // Metodos de clase
    public void mostrar () {
        System.out.println("ID: " + this.ID);
        System.out.println("CPU: " + this.cpu);
        System.out.println("RAM: " + this.ram);
        System.out.println("GPU: " + this.gpu);
        System.out.println("Activo: " + this.activo);
        System.out.println("DISK: " + Arrays.toString(this.disk));
    }
}

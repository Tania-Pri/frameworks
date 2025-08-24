package org.hibernate_onetoonemapping;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
@Entity
public class Laptop {

    @Id int laptop_id;
    int generation;
    String ram;
    int processor;

    public int getLaptop_id() {
        return laptop_id;
    }

    public void setLaptop_id(int laptop_id) {
        this.laptop_id = laptop_id;
    }

    public int getGeneration() {
        return generation;
    }

    public void setGeneration(int generation) {
        this.generation = generation;
    }

    public String getRam() {
        return ram;
    }

    public void setRam(String ram) {
        this.ram = ram;
    }

    public int getProcessor() {
        return processor;
    }

    public void setProcessor(int processor) {
        this.processor = processor;
    }

    @Override
    public String toString() {
        return "Laptop{" + "Laptop id" + laptop_id +
                "generation=" + generation +
                ", ram='" + ram + '\'' +
                ", processor=" + processor +
                '}';
    }
}

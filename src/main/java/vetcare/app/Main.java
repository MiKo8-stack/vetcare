package vetcare.app;

import java.time.LocalDate;

import vetcare.domain.Mascota;

public class Main {
    public static void main(String[] args) {
        Mascota mascota1 = new Mascota("12345", "Mía", "Gato", LocalDate.now().minusYears(2));
        System.out.println("=======================================================================================");
        System.out.println(mascota1);
        System.out.println("=======================================================================================");
    
        Mascota mascota2 = new Mascota("123441", "Jere", "", LocalDate.now().plusDays(1)); // Esto lanzará una excepción debido a los valores inválidos
        System.out.println("=======================================================================================");
        System.out.println(mascota2);
        System.out.println(mascota2.getChip());
        System.out.println(mascota2.getNombre());
        System.out.println(mascota2.getEspecie());
        System.out.println(mascota2.getFechaNacimiento());
        System.out.println("=======================================================================================");
    }
}

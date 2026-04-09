import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Estudiante e1 = new Estudiante("Juan", "Martinez", 20, "Ingeniería", 9.5);
        Estudiante e2 = new Estudiante("Martin", "Urtizberea", 22, "Programador", 8.2);
        
        Estudiante e3 = new Estudiante();
        e3.setNombre("Sofia");
        e3.setPromedio(9.8);

        ArrayList<Estudiante> listaEstudiantes = new ArrayList<>();
        
        listaEstudiantes.add(e1);
        listaEstudiantes.add(e2);
        listaEstudiantes.add(e3);

        System.out.println("Lista de Estudiantes usando ArrayList:");
    
        for (Estudiante est : listaEstudiantes) {
            System.out.println("Nombre: " + est.getNombre() + " | Promedio: " + est.getPromedio());
        }
    }
}
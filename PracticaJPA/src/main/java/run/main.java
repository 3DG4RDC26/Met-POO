package run;
import dao.FacultadDao;
import models.Facultad;

public class main {
    public static void main(String[] args) {
        FacultadDao facultadDao = new FacultadDao();

        Facultad facultad = new Facultad();
        facultad.setNombre("Ingenieria");
        facultadDao.guardar(facultad);
        System.out.println("Facultad guardada: " + facultad);
    }
}

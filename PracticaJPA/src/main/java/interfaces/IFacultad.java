package interfaces;

import models.Facultad;

import java.util.List;

public interface IFacultad {
   public void guardar(Facultad facultad);
   public List<Facultad> listar();
}

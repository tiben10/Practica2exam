package com.example.demo.Models.Service;

import java.util.List;
import com.example.demo.Models.entity.MPractica;

public interface IMPracticaService {
	public List<MPractica>findAll();
	   public void save(MPractica mmarycielo);
	   //public void saveEdit(MMarycielo mmarycielo);
	   public MPractica findOne(long id);
	   public void delete(Long id);
}

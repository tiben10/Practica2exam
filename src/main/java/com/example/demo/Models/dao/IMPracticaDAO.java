package com.example.demo.Models.dao;

import org.springframework.data.repository.CrudRepository;
//import java.util.List;
import com.example.demo.Models.entity.MPractica;

public interface IMPracticaDAO extends CrudRepository<MPractica,Long> {
	
}

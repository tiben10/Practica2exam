package com.example.demo.Models.Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.Models.dao.IMPracticaDAO;
import com.example.demo.Models.entity.MPractica;
import jakarta.transaction.Transactional;
@Service
public class PracticaServiceImlp implements IMPracticaService{
	@Autowired
    private IMPracticaDAO mMarycieloDAO;
	
	@Override
	@Transactional
	public List<MPractica> findAll() {
		// TODO Auto-generated method stub
		return (List<MPractica>) mMarycieloDAO.findAll();
	}

	@Override
	@Transactional
	public void save(MPractica mmarycielo) {
		mMarycieloDAO.save(mmarycielo);
		
	}

	//@Override
	//@Transactional
	//public void saveEdit(MOperaciones mmarycielo) {
		//mOperacionDAO.saveEdit(mmarycielo);
		
	//}

	@Override
	@Transactional
	public MPractica findOne(long id) {
		// TODO Auto-generated method stub
		return mMarycieloDAO.findById(id).orElse(null);
	}

	@Override
	@Transactional
	public void delete(Long id) {
		// TODO Auto-generated method stub
		mMarycieloDAO.deleteById(id);
	}
}

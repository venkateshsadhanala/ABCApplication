package com.example.ABCApplication.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.ABCApplication.dao.ABC;
import com.example.ABCApplication.repo.ABCRepo;

@Service
public class ABCServiceImpl implements ABCService {

	@Autowired
	private ABCRepo repo;

	@Override
	public ABC CreateData(ABC abc) {
		ABC save = repo.save(abc);
		return save;
	}

	@Override
	public List<ABC> getAllData() {
		List<ABC> all = repo.findAll();
		return all;
	}

	@Override
	public ABC getIdData(int id) {
		Optional<ABC> byId = repo.findById(id);
		if (byId.isEmpty()) {
			throw new RuntimeException("Data not found");
		}
		ABC abc = byId.get();
		return abc;
	}

	@Override
	public ABC updateData(ABC abc, int id) {
		Optional<ABC> byId = repo.findById(id);
		if (byId.isPresent()) {
			ABC abc2 = byId.get();
			if (abc.getName() != null && !(abc.getName().isEmpty())) {
				abc2.setName(abc.getName());
			}
			if (abc.getAddress() != null && !(abc.getAddress().isEmpty())) {
				abc2.setAddress(abc.getAddress());
			}
			if (abc.getEmail() != null && !(abc.getEmail().isEmpty())) {
				abc2.setEmail(abc.getEmail());
			}
			if (abc.getStreet() != null && !(abc.getStreet().isEmpty())) {
				abc2.setStreet(abc.getStreet());
			}
			if (abc.getVillage() != null && !(abc.getVillage().isEmpty())) {
				abc2.setVillage(abc.getVillage());
			}
			if (abc.getPhno() != null && !(abc.getPhno().isEmpty())) {
				abc2.setPhno(abc.getPhno());
			}
			return repo.save(abc2);
		} else {
			throw new RuntimeException("data not found");
		}
	}

	@Override
	public void DeleteData(int id) {
		repo.deleteById(id);
	}

}

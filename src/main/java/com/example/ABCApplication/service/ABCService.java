package com.example.ABCApplication.service;

import java.util.List;

import com.example.ABCApplication.dao.ABC;

public interface ABCService {

	public ABC CreateData(ABC abc);

	public List<ABC> getAllData();

	public ABC getIdData(int id);

	public ABC updateData(ABC abc, int id);

	public void DeleteData(int id);
}

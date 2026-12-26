package com.example.ABCApplication.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ABCApplication.dao.ABC;
import com.example.ABCApplication.service.ABCServiceImpl;

@RestController
@RequestMapping("/abc")
public class ABCController {

	@Autowired
	private ABCServiceImpl impl;

	@PostMapping("/putting")
	public ResponseEntity<ABC> CreateData(@RequestBody ABC abc) {
		ABC createData = impl.CreateData(abc);
		return new ResponseEntity<ABC>(createData, HttpStatus.OK);
	}

	@GetMapping("/getall")
	public List<ABC> getAllData() {
		List<ABC> allData = impl.getAllData();
		return allData;
	}

	@GetMapping("/getting/{id}")
	public ResponseEntity<ABC> getIdData(@PathVariable int id) {
		ABC idData = impl.getIdData(id);
		return new ResponseEntity<ABC>(idData, HttpStatus.OK);
	}

	@PutMapping("/putting/{id}")
	public ResponseEntity<ABC> updateData(@RequestBody ABC abc, @PathVariable int id) {
		ABC updateData = impl.updateData(abc, id);
		return new ResponseEntity<ABC>(updateData, HttpStatus.OK);
	}

	@DeleteMapping("/delete/{id}")
	public void DeleteData(@PathVariable int id) {
		impl.DeleteData(id);
	}
}

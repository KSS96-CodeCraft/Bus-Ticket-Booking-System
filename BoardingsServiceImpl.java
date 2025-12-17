package com.luminar.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.luminar.entity.Boardings;
import com.luminar.repository.BoardingsRepository;

import jakarta.persistence.EntityNotFoundException;
@Service
public class BoardingsServiceImpl implements BoardingsService {

	@Autowired
	private BoardingsRepository boardingsRepository;

	@Override
	public List<Boardings> findAllBoardings() {
		return boardingsRepository.findAll();
	}

	@Override
	public Optional<Boardings> findBoardingsById(Long id) {
		return boardingsRepository.findById(id);
	}

	@Override
	public void saveBoardings(Boardings boardings) {
		boardingsRepository.save(boardings);

	}

	@Override
	public void deleteBoardings(Long id) {
		boardingsRepository.deleteById(id);

	}

	@Override
	public Boardings getBoardingsById(Long id) {
		return boardingsRepository.findById(id).get();
	}

	@Override
	public void updateBoardings(Long id, Boardings boardings) {
		if (boardingsRepository.existsById(id)) {
			boardings.setBoardingId(id);
			boardingsRepository.save(boardings);
		} else {
			throw new EntityNotFoundException("Boarding Points Not Found with Id : " + id);
		}

	}

}

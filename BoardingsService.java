package com.luminar.service;

import java.util.List;
import java.util.Optional;

import com.luminar.entity.Boardings;


public interface BoardingsService {

	List<Boardings> findAllBoardings();

	Optional<Boardings> findBoardingsById(Long id);

	void saveBoardings(Boardings boardings);

	void deleteBoardings(Long id);

	Boardings getBoardingsById(Long id);

	void updateBoardings(Long id, Boardings boardings);
}

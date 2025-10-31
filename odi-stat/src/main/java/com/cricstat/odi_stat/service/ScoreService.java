package com.cricstat.odi_stat.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.cricstat.odi_stat.entity.ScoreData;
import com.cricstat.odi_stat.repository.ScoreRepo;

@Service
public class ScoreService {
	
	@Autowired
	ScoreRepo repo;
	
	public ScoreData addPlayer(@RequestBody ScoreData data)
	{
		return repo.save(data);
	}
	
	public List<ScoreData> playerStat()
	{
		return repo.findAll();
	}
	
	public void deletePlayer(int batterPosition)
	{
		repo.deleteById(batterPosition);
	}

}

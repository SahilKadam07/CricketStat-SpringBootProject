package com.cricstat.odi_stat.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cricstat.odi_stat.entity.ScoreData;
import com.cricstat.odi_stat.service.ScoreService;

@RestController
@RequestMapping("/api")
public class ScoreController {
	
	@Autowired
	ScoreService service;
	
	@PostMapping("/addplayer")
	public void addPlayer(@RequestBody ScoreData data)
	{
		this.service.addPlayer(data);
	}
	
	@GetMapping("/playerstat")
	public List<ScoreData> playerStat()
	{
		return this.service.playerStat();
	}
	
	@PutMapping("/updatestat")
	public void updateStat(@RequestBody ScoreData scoreData)
	{
		this.service.addPlayer(scoreData);	
	}
	
	@DeleteMapping("/deleteplayer/{batterPosition}")
	public void deletePlayer(@PathVariable("batterPosition") int batterPosition)
	{
		this.service.deletePlayer(batterPosition);
	}

}

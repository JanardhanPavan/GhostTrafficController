package com.gtc.trafficController.config.service;

import java.util.concurrent.ConcurrentHashMap;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.gtc.trafficController.model.Vehicle;

@Service
public class TrafficEngine {
	private final SimpMessagingTemplate messagingTemplate;
	
	//ConcurrentHashMap handles multiple threads accessing the cars
	private final ConcurrentHashMap<String, Vehicle> vehicles = new ConcurrentHashMap<>();
	
	public TrafficEngine(SimpMessagingTemplate messagingTemplate) {
		this.messagingTemplate = messagingTemplate;
		
		for(int i = 0; i < 20; i++) {
			String id = "GHOST-" + i;
			double startX = Math.random() * 900;
			double startY = 250;
			double randomSpeed = 2 + (Math.random() * 8);
			vehicles.put(id, new Vehicle(id, startX, startY, randomSpeed, "00FF00"));
		}
	}
	@Scheduled(fixedRate = 100) // Runs every 100 milliseconds
	public void runSimulation() {
		vehicles.values().forEach(vehicle ->{
			//Updating position based on velocity
			vehicle.setX(vehicle.getX() + vehicle.getVelocity());
			
			//Loop the car back to the start if it exits the "Screen"
			if(vehicle.getX() > 1000) {
				vehicle.setX(0);
			}
		});
		//Broadcast the live positions to the "/topic/traffic" WebSocket
		messagingTemplate.convertAndSend("/topic/traffic", vehicles.values());
	}
}

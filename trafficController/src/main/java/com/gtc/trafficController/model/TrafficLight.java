package com.gtc.trafficController.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TrafficLight {
	private String color;
	private double xPosition;
}

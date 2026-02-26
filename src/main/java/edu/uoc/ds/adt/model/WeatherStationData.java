package edu.uoc.ds.adt.model;

import java.time.LocalDateTime;

public class WeatherStationData {

    private LocalDateTime lastUpdated;
    private String stationName;
    private String province;
    private double coordinateX;
    private double coordinateY;
    private double avgAirTemperature;
    private double precipitation;
    private double minAirTemperature;
    private double maxAirTemperature;

    public WeatherStationData(LocalDateTime lastUpdated, String stationName, String province,
                              double coordinateX, double coordinateY,
                              double avgAirTemperature, double precipitation,
                              double minAirTemperature, double maxAirTemperature) {
        this.lastUpdated = lastUpdated;
        this.stationName = stationName;
        this.province = province;
        this.coordinateX = coordinateX;
        this.coordinateY = coordinateY;
        this.avgAirTemperature = avgAirTemperature;
        this.precipitation = precipitation;
        this.minAirTemperature = minAirTemperature;
        this.maxAirTemperature = maxAirTemperature;
    }

    public LocalDateTime getLastUpdated() {
        return lastUpdated;
    }

    public String getStationName() {
        return stationName;
    }

    public String getProvince() {
        return province;
    }

    public double getCoordinateX() {
        return coordinateX;
    }

    public double getCoordinateY() {
        return coordinateY;
    }

    public double getAvgAirTemperature() {
        return avgAirTemperature;
    }

    public double getPrecipitation() {
        return precipitation;
    }

    public double getMinAirTemperature() {
        return minAirTemperature;
    }

    public double getMaxAirTemperature() {
        return maxAirTemperature;
    }
}

package edu.uoc.ds.adt.model;

public class WeatherStationDataSummaryItem {

    private double accumulatedPrecipitation;
    private double sumAvgAirTemperature;
    private int numRows;

    public WeatherStationDataSummaryItem() {
        this.accumulatedPrecipitation = 0;
        this.sumAvgAirTemperature = 0;
        this.numRows = 0;
    }

    public void addRow(double precipitation, double avgAirTemperature) {
        this.accumulatedPrecipitation += precipitation;
        this.sumAvgAirTemperature += avgAirTemperature;
        this.numRows++;
    }

    public double getAccumulatedPrecipitation() {
        return accumulatedPrecipitation;
    }

    public double getMeanAvgAirTemperature() {
        if (numRows == 0) return 0;
        return sumAvgAirTemperature / numRows;
    }

    public int numRows() {
        return numRows;
    }
}

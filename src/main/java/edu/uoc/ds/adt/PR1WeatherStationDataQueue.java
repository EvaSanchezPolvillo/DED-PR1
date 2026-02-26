package edu.uoc.ds.adt;

import edu.uoc.ds.adt.model.WeatherStationData;
import edu.uoc.ds.adt.model.WeatherStationDataSummaryItem;
import edu.uoc.ds.adt.sequential.Queue;
import edu.uoc.ds.adt.sequential.QueueArrayImpl;
import edu.uoc.ds.traversal.Iterator;

public class PR1WeatherStationDataQueue {

    private Queue<WeatherStationData> queue;
    private int[] years;
    private WeatherStationDataSummaryItem[] summaryItems;

    public PR1WeatherStationDataQueue(int size, int[] years) {
        this.queue = new QueueArrayImpl<>(size);
        this.years = years;
        this.summaryItems = new WeatherStationDataSummaryItem[years.length];
        for (int i = 0; i < years.length; i++) {
            summaryItems[i] = new WeatherStationDataSummaryItem();
        }
    }

    public Queue<WeatherStationData> getQueue() {
        return this.queue;
    }

    public void add(WeatherStationData weatherData) {
        this.queue.add(weatherData);
        int year = weatherData.getLastUpdated().getYear();
        for (int i = 0; i < years.length; i++) {
            if (years[i] == year) {
                summaryItems[i].addRow(weatherData.getPrecipitation(),
                        weatherData.getAvgAirTemperature());
                break;
            }
        }
    }

    public double getMeanPrecipitation() {
        double sum = 0;
        int count = 0;
        Iterator<WeatherStationData> it = queue.values();
        while (it.hasNext()) {
            WeatherStationData data = it.next();
            sum += data.getPrecipitation();
            count++;
        }
        if (count == 0) return 0;
        return sum / count;
    }

    public double getMeanAvgAirTemperature() {
        double sum = 0;
        int count = 0;
        Iterator<WeatherStationData> it = queue.values();
        while (it.hasNext()) {
            WeatherStationData data = it.next();
            sum += data.getAvgAirTemperature();
            count++;
        }
        if (count == 0) return 0;
        return sum / count;
    }

    public WeatherStationDataSummaryItem getWeatherStationDataSumaryItem(int year) {
        for (int i = 0; i < years.length; i++) {
            if (years[i] == year) {
                return summaryItems[i];
            }
        }
        return null;
    }
}

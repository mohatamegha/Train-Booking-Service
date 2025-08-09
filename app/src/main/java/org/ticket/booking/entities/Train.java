package org.ticket.booking.entities;

import java.sql.Time;
import java.util.List;
import java.util.Map;

public class Train {
    private String trainId;
    private String trainNo;
    private List<List<Integer>> seatsAvailable;
    private Map<String, String> stationTimes;
    private List<String> stations; //all the stations that the train would stop at

    public String getTrainId() {
        return trainId;
    }

    public String getTrainInfo() {
        return "Train{" +
                "trainId='" + trainId + '\'' +
                ", trainNo='" + trainNo + '\'' +
                '}';
    }

    public void setTrainId(String trainId) {
        this.trainId = trainId;
    }

    public String getTrainNo() {
        return trainNo;
    }

    public void setTrainNo(String trainNo) {
        this.trainNo = trainNo;
    }

    public List<List<Integer>> getSeatsAvailable() {
        return seatsAvailable;
    }

    public void setSeatsAvailable(List<List<Integer>> seatsAvailable) {
        this.seatsAvailable = seatsAvailable;
    }

    public Map<String, String> getStationTimes() {
        return stationTimes;
    }

    public void setStationTimes(Map<String, String> stationTimes) {
        this.stationTimes = stationTimes;
    }

    public List<String> getStations() {
        return stations;
    }

    public void setStations(List<String> stations) {
        this.stations = stations;
    }

    public void bookSeat(int row, int col) {
        if(seatsAvailable.get(row).get(col) == 0){
            seatsAvailable.get(row).set(col, 1);
            return;
        }
        throw new RuntimeException("Seat already occupied! ");
    }
}

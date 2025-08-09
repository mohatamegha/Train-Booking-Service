package org.ticket.booking.services;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.ticket.booking.entities.Train;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class TrainService {
    private List<Train> trains;
    private ObjectMapper objectMapper = new ObjectMapper();
    private static final String TRAINS_PATH = "../localDB/trains.json";

    public TrainService() throws IOException{
        trains = loadTrains();
    }

    public Train getTrainById(String trainId) {
        return trains.stream().filter( train -> train.getTrainId().equalsIgnoreCase(trainId))
                .findFirst()
                .orElseThrow(()->new RuntimeException("Train not found! "));
    }

    public List<Train> loadTrains() throws IOException {
        File trainsFile = new File(TRAINS_PATH);
        return objectMapper.readValue(trainsFile, new TypeReference<List<Train>>() {});
    }

    public List<Train> searchTrains(String source, String destination) {

    }

    public void addTrain(Train newTrain){

    }

    public void updateTrain(Train updatedTrain){

    }

    public void saveTrainListToFile() throws IOException{
        try{
            objectMapper.writeValue(new File(TRAINS_PATH), trains);
        }
        catch (IOException e){
            System.out.println(e.getMessage());
        }
    }

    public boolean validTrain(String source, String destination){
        for(int i=0; i<trains.size(); i++){
            Train train = trains.get(i);
            if(train.getStations().contains(source) && train.getStations().contains(destination)){
                int sourceIndex = train.getStations().indexOf(source);
                int destIndex = train.getStations().indexOf(destination);
                if(sourceIndex<destIndex)
                    return true;
                else
                    return false;
            }
            else
                return false;
        }
        return false; //ideally shouldn't reach here
    }

}

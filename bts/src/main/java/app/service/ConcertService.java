package app.service;

import app.model.Concert;
import app.repository.ConcertRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ConcertService {
    @Autowired
    private ConcertRepository concertRepository;
    
    public List<Concert> getAllConcerts() {
        return concertRepository.findAll();
    }
    
    public Optional<Concert> getConcertById(Long id) {
        return concertRepository.findById(id);
    }
    
    public Concert saveConcert(Concert concert) {
        return concertRepository.save(concert);
    }
    
    public void deleteConcert(Long id) {
        concertRepository.deleteById(id);
    }
}

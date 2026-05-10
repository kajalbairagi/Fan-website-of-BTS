package app.service;

import app.model.History;
import app.repository.HistoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class HistoryService {
    @Autowired
    private HistoryRepository historyRepository;
    
    public List<History> getAllHistory() {
        return historyRepository.findAll();
    }
    
    public Optional<History> getHistoryById(Long id) {
        return historyRepository.findById(id);
    }
    
    public History saveHistory(History history) {
        return historyRepository.save(history);
    }
    
    public void deleteHistory(Long id) {
        historyRepository.deleteById(id);
    }
}

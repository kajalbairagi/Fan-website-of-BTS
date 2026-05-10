package app.service;

import app.model.Award;
import app.repository.AwardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class AwardService {
    @Autowired
    private AwardRepository awardRepository;
    
    public List<Award> getAllAwards() {
        return awardRepository.findAll();
    }
    
    public Optional<Award> getAwardById(Long id) {
        return awardRepository.findById(id);
    }
    
    public Award saveAward(Award award) {
        return awardRepository.save(award);
    }
    
    public void deleteAward(Long id) {
        awardRepository.deleteById(id);
    }
}

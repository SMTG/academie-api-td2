package sn.supdeco.academieapi.repository;

import org.springframework.stereotype.Repository;
import sn.supdeco.academieapi.entity.Cours;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryCoursRepository implements CoursRepository{

    private final Map<Long, Cours> store = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    @Override
    public List<Cours> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public Optional<Cours> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public boolean existsByCode(String code) {
        return store.values().stream().anyMatch(c ->c.getCode().equals(code) );
    }

    // Étape 6 – Bonus
    // 1. Verifier la modification
    @Override
    public boolean existsByCodeAndIdNot(String code, Long id) {
        return store.values().stream()
                .anyMatch(c -> c.getCode().equals(code) && !c.getId().equals(id));
    }
    // 2. trouver par credits
    @Override
    public List<Cours> findByCredits(int credits) {
        return store.values().stream()
                .filter(c -> c.getCredits() == credits)
                .toList();
    }
    @Override
    public Cours save(Cours cours) {
        if (cours.getId() == null) {
            cours.setId(sequence.incrementAndGet());
        }
        store.put(cours.getId(), cours);
        return cours;
    }

    @Override
    public void deletById(Long id) {
        store.remove(id);
    }
}

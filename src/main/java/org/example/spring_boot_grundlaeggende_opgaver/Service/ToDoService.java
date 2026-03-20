package org.example.spring_boot_grundlaeggende_opgaver.Service;

import org.example.spring_boot_grundlaeggende_opgaver.Bruger.Opgave;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ToDoService {
    private final List<Opgave> opgaver = new ArrayList<>();
    private int nextId = 1;

    public void tilfoejOpgave(Opgave opgave) {
        opgave.setId(nextId++);
        opgaver.add(opgave);
    }

    public List<Opgave> hentAlleOpgaver() {
        return opgaver;
    }
}
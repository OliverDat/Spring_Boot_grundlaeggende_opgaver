    package org.example.spring_boot_grundlaeggende_opgaver.Service;

import org.example.spring_boot_grundlaeggende_opgaver.Bruger.Bruger;
import org.springframework.stereotype.Service;

    @Service
public class HomeService {
    private Bruger bruger = new Bruger();

    public Bruger hentBruger() {
        return bruger;
    }

    public void opdaterBruger(Bruger opdateretBruger) {
        bruger.setNavn(opdateretBruger.getNavn());
        bruger.setEmail(opdateretBruger.getEmail());
    }
}

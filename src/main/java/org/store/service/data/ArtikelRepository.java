package org.store.service.data;

import org.store.service.model.Artikel;

import java.util.ArrayList;
import java.util.List;

public class ArtikelRepository {

    private static final List<Artikel> artikelListe = new ArrayList<>();

    static {
        artikelListe.add(new Artikel(
                "Webdesign Service",
                "Moderne Webseiten Erstellung",
                "https://imgs.search.brave.com/O9zJHW6m9xBUjQmZBIacQR4sQ2CbStPZzguYLoq_LXY/rs:fit:860:0:0:0/g:ce/aHR0cHM6Ly9tZWRp/YS5nZXR0eWltYWdl/cy5jb20vaWQvMTY1/NzY3NzQ4L2RlL2Zv/dG8vc3RhcGVsLW1p/dC1iaWxkZXIuanBn/P3M9NjEyeDYxMiZ3/PTAmaz0yMCZjPWxY/b0hRb1NzMXRxMV90/Q3lYckVyYjlpUlU2/SkJraWQ0YTB1alR6/YW9RSFU9",
                "123456789",
                "500€",
                "Essen",
                "service"
        ));

        artikelListe.add(new Artikel(
                "Grafik Design",
                "Logo und Branding Design",
                "https://imgs.search.brave.com/O9zJHW6m9xBUjQmZBIacQR4sQ2CbStPZzguYLoq_LXY/rs:fit:860:0:0:0/g:ce/aHR0cHM6Ly9tZWRp/YS5nZXR0eWltYWdl/cy5jb20vaWQvMTY1/NzY3NzQ4L2RlL2Zv/dG8vc3RhcGVsLW1p/dC1iaWxkZXIuanBn/P3M9NjEyeDYxMiZ3/PTAmaz0yMCZjPWxY/b0hRb1NzMXRxMV90/Q3lYckVyYjlpUlU2/SkJraWQ0YTB1alR6/YW9RSFU9",
                "987654321",
                "300€",
                "Duisburg",
                "service"
        ));

        artikelListe.add(new Artikel(
                "IT Beratung",
                "Beratung für Unternehmen",
                "https://imgs.search.brave.com/O9zJHW6m9xBUjQmZBIacQR4sQ2CbStPZzguYLoq_LXY/rs:fit:860:0:0:0/g:ce/aHR0cHM6Ly9tZWRp/YS5nZXR0eWltYWdl/cy5jb20vaWQvMTY1/NzY3NzQ4L2RlL2Zv/dG8vc3RhcGVsLW1p/dC1iaWxkZXIuanBn/P3M9NjEyeDYxMiZ3/PTAmaz0yMCZjPWxY/b0hRb1NzMXRxMV90/Q3lYckVyYjlpUlU2/SkJraWQ0YTB1alR6/YW9RSFU9",
                "555555555",
                "800€",
                "Bochum",
                "anbieter"
        ));
    }
    public static void addArtikel(Artikel artikel) {
        artikelListe.add(artikel);
    }
    public static List<Artikel> getAll() {
        return artikelListe;
    }
}

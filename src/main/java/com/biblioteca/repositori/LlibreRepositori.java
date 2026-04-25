package com.biblioteca.repositori;

import com.biblioteca.model.Llibre;

import java.util.Optional;

public class LlibreRepositori {
    public interface LlibreRepository extends JpaRepository<Llibre, Long> {
        Optional<Llibre> findByIsbn(String isbn);
    }
}

package de.hup.home.data;

import java.util.List;

public interface Persistable <T> {
    void saveAll(List<T> tList);
    List<T> loadAll();
}

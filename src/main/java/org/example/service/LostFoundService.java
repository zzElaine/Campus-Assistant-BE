package org.example.service;

import org.example.pojo.LostFound;

import java.util.List;

public interface LostFoundService {
    List<LostFound> findAll();

    void update(LostFound lostfound);

    List<LostFound> search(String name, Integer categoryCode);

    void add(LostFound lostfound);

    void delete(Integer id);
//
//    void update(Guaxiang guaxiang);
//
//    List<Guaxiang> search(String id, String guaName, String shortName, Integer status);
}
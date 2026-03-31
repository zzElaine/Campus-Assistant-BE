package org.example.service.impl;


import org.example.mapper.LostFoundMapper;
import org.example.pojo.LostFound;
import org.example.service.LostFoundService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class LostFoundServiceImpl implements LostFoundService {
    @Autowired
    private LostFoundMapper lostfoundMapper;
    @Override
    public List<LostFound> findAll() {
        return lostfoundMapper.findAll();
    }

    @Override
    public void update(LostFound lostfound){
        //补全基础属性-updateTime
        lostfound.setUpdateTime(LocalDateTime.now());
        lostfoundMapper.update(lostfound);
    }

    @Override
    public List<LostFound> search(String name,Integer categoryCode) {
        return lostfoundMapper.search(name, categoryCode);
    }

    @Override
    public void add(LostFound lostfound) {
        //补全基础属性-updateTime
        lostfound.setUpdateTime(LocalDateTime.now());
        lostfoundMapper.add(lostfound);
    }

    @Override
    public void delete(Integer id) {
        lostfoundMapper.delete(id);
    }

}

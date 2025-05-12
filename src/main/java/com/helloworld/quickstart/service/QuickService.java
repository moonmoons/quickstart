package com.helloworld.quickstart.service;

import com.helloworld.quickstart.dto.ItemDto;
import com.helloworld.quickstart.mapper.QuickMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;

@Service
@Slf4j
public class QuickService {

    @Autowired
    private QuickMapper quickMapper;


    public boolean registerItem(@org.jetbrains.annotations.NotNull ItemDto itemDto){
        //TODO: DB insert
        HashMap<String, Object> paramMap = new HashMap<>();

        paramMap.put("id", itemDto.getId());
        paramMap.put("name", itemDto.getName());

        quickMapper.registerItem(paramMap);

        log.info("service ...");

        return true;
    }

    public ItemDto getItemById(String id){
        HashMap<String, Object> paramMap = new HashMap<>();
        paramMap.put("id", id);

        HashMap<String, Object> res = quickMapper.findById(paramMap);

        ItemDto itemdto = new ItemDto();
        itemdto.setId((String)res.get("ID"));
        itemdto.setName((String)res.get("NAME"));

        return itemdto;
    }
}

package com.helloworld.quickstart.mapper;


import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Mapper;

import java.util.HashMap;

@Mapper

public interface QuickMapper {

    HashMap<String, Object> findById(HashMap<String, Object> paramMap);


    void registerItem(HashMap<String, Object> paramMap);
}

package com.example.demo.mapper.karinushi;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.demo.entity.karinushi.Karinushi;
import com.example.demo.entity.karinushi.KarinushiExample;

@Mapper
public interface KarinushiMapper {
	
	
	int countAll();
	
	List<Karinushi> findAll();
	
	List<String> selectDistinctKokuseki();
	
	List<Karinushi> findWithFilters(Map<String,Object> params);


    long countByExample(KarinushiExample example);

    int deleteByExample(KarinushiExample example);

    int deleteByPrimaryKey(Integer karinushiId);

    int insert(Karinushi row);

    int insertSelective(Karinushi row);

    List<Karinushi> selectByExample(KarinushiExample example);

    Karinushi selectByPrimaryKey(Integer karinushiId);

    int updateByExampleSelective(@Param("row") Karinushi row, @Param("example") KarinushiExample example);

    int updateByExample(@Param("row") Karinushi row, @Param("example") KarinushiExample example);

    int updateByPrimaryKeySelective(Karinushi row);

    int updateByPrimaryKey(Karinushi row);
}
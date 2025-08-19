package com.example.demo.service.karinushi;

import java.util.List;

import com.example.demo.entity.karinushi.Karinushi;
import com.example.demo.entity.karinushi.KarinushiExample;



public interface KarinushiService {
	
	int countAll();
	
	List<Karinushi> findAllWithAge();
	
	int insertSelective (Karinushi row);
	
	List<Karinushi> findAllWithAgeAndFilters(
	        String karinushimei, Integer seibetu, String kokuseki, String jusyo, String kinmusaki
	    );
	
	List<Karinushi> findByExampleWithAge(KarinushiExample example);
	List<String> findDistinctKokuseki();
	
	void deleteById(Integer id);
	
	Karinushi findById(Integer id);
    int updateSelective(Karinushi k);

}

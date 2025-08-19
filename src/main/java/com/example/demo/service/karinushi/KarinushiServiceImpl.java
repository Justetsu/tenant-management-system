package com.example.demo.service.karinushi;


import java.time.LocalDate;
import java.time.Period;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.entity.karinushi.Karinushi;
import com.example.demo.entity.karinushi.KarinushiExample;
import com.example.demo.mapper.karinushi.KarinushiMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class KarinushiServiceImpl implements KarinushiService {
	
private final KarinushiMapper mapper;

@Override
public int countAll() {
return mapper.countAll();
}

@Override
public List<Karinushi> findAllWithAge() {
List<Karinushi> list = mapper.findAll();
list.forEach(k->k.setAge(calcAge(k.getTanjyoubi())));
return list;
}

private int calcAge(LocalDate dob) {
    if (dob == null) return 0;
    return Period.between(dob, LocalDate.now()).getYears();
}

@Override
public int insertSelective(Karinushi row) {
	
	return mapper.insertSelective(row);
}

@Override
public List<Karinushi> findByExampleWithAge(KarinushiExample example){
    var list = mapper.selectByExample(example);
    list.forEach(k -> k.setAge(calcAge(k.getTanjyoubi())));
    return list;
}

@Override
public List<String> findDistinctKokuseki(){
    return mapper.selectDistinctKokuseki();
}

private static String emptyToNull(String s) {
    return (s == null || s.isBlank()) ? null : s;
}

private void fillAge(Karinushi k) {
    LocalDate dob = k.getTanjyoubi(); // field type LocalDate
    if (dob == null) return;
    k.setAge(Period.between(dob, LocalDate.now()).getYears());
}

@Override
public List<Karinushi> findAllWithAgeAndFilters(
        String karinushimei, Integer seibetu, String kokuseki, String jusyo, String kinmusaki) {

    Map<String,Object> p = new HashMap<>();
    p.put("karinushimei", emptyToNull(karinushimei));
    p.put("seibetu", seibetu);
    p.put("kokuseki", emptyToNull(kokuseki));
    p.put("jusyo", emptyToNull(jusyo));
    p.put("kinmusaki", emptyToNull(kinmusaki));

    List<Karinushi> list = mapper.findWithFilters(p);
    list.forEach(this::fillAge);   // 年齢は同じ計算で付与
    return list;
}


@Override
@Transactional
public void deleteById(Integer id) {
    mapper.deleteByPrimaryKey(id);
}

public Karinushi findById(Integer id) {
    return mapper.selectByPrimaryKey(id);
}

@Transactional
public int updateSelective(Karinushi k) {
    // age は transient にしておき、DBへは出さない
    return mapper.updateByPrimaryKeySelective(k);
}


}
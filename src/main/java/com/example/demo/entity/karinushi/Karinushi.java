package com.example.demo.entity.karinushi;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class Karinushi {
	
private Integer karinushiId;

@NotBlank
private String karinushimei;


@NotBlank(message="借主氏名(ﾌﾘｶﾞﾅ)が未入力です。")
@Pattern(
  regexp = "^[\\u30A1-\\u30F6\\u30FC\\u30FB\\s　]+$",   // 全角カタカナ + 長音・中点・空白
  message = "借主氏名(ﾌﾘｶﾞﾅ)は全角カタカナで入力してください。"
)
private String meifurikana;

private Integer seibetu;

@NotBlank
private String kokuseki;

@DateTimeFormat(pattern = "yyyy-MM-dd")
private LocalDate tanjyoubi;

private String syokugyou;

private String kinmusaki;

@NotBlank
@Pattern(regexp="\\d{3}-?\\d{4}")
private String yubinbango;

@NotBlank
private String jusyo;


@NotBlank
@Pattern(regexp="(?:\\d{10,11}|\\d{2,4}-\\d{2,4}-\\d{3,4})")
private String denwabango;

private String mail;

private String mibunsyoumesyo;

private String kinkyurenrakusaki;

private String kinkyurenrakudenwa;

private Integer ronrisakujyoFlag;
private Integer age;

public Integer getKarinushiId() {
return karinushiId;
}

public void setKarinushiId(Integer karinushiId) {
this.karinushiId = karinushiId;
}

public String getKarinushimei() {
return karinushimei;
}

public void setKarinushimei(String karinushimei) {
this.karinushimei = karinushimei;
}


public String getMeifurikana() {
return meifurikana;
}

public void setMeifurikana(String meifurikana) {
this.meifurikana = meifurikana;
}

public Integer getSeibetu() {
return seibetu;
}

public void setSeibetu(Integer seibetu) {
this.seibetu = seibetu;
}


public String getKokuseki() {
return kokuseki;
}


public void setKokuseki(String kokuseki) {
this.kokuseki = kokuseki;
}

public LocalDate getTanjyoubi() {
return tanjyoubi;
}

public void setTanjyoubi(LocalDate tanjyoubi) {
this.tanjyoubi = tanjyoubi;
}


public String getSyokugyou() {
return syokugyou;
}

public void setSyokugyou(String syokugyou) {
this.syokugyou = syokugyou;
}

public String getKinmusaki() {
return kinmusaki;
}

public void setKinmusaki(String kinmusaki) {
this.kinmusaki = kinmusaki;
}

public String getYubinbango() {
return yubinbango;
}


public void setYubinbango(String yubinbango) {
this.yubinbango = yubinbango;
}

public String getJusyo() {
return jusyo;
}


public void setJusyo(String jusyo) {
this.jusyo = jusyo;
}


public String getDenwabango() {
return denwabango;
}

public void setDenwabango(String denwabango) {
this.denwabango = denwabango;
}


public String getMail() {
return mail;
}

public void setMail(String mail) {
this.mail = mail;
}


public String getMibunsyoumesyo() {
return mibunsyoumesyo;
}


public void setMibunsyoumesyo(String mibunsyoumesyo) {
this.mibunsyoumesyo = mibunsyoumesyo;
}


public String getKinkyurenrakusaki() {
return kinkyurenrakusaki;
}


public void setKinkyurenrakusaki(String kinkyurenrakusaki) {
this.kinkyurenrakusaki = kinkyurenrakusaki;
}


public String getKinkyurenrakudenwa() {
return kinkyurenrakudenwa;
}

public void setKinkyurenrakudenwa(String kinkyurenrakudenwa) {
this.kinkyurenrakudenwa = kinkyurenrakudenwa;
}


public Integer getRonrisakujyoFlag() {
return ronrisakujyoFlag;
}

public void setRonrisakujyoFlag(Integer ronrisakujyoFlag) {
this.ronrisakujyoFlag = ronrisakujyoFlag;
}
public Integer getAge() {
return age;
}
public void setAge(Integer age) {
this.age = age;
}
}

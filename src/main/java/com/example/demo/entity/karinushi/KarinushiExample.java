package com.example.demo.entity.karinushi;

import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

public class KarinushiExample {
 
    protected String orderByClause;


    protected boolean distinct;


    protected List<Criteria> oredCriteria;

    public KarinushiExample() {
        oredCriteria = new ArrayList<>();
    }


    public void setOrderByClause(String orderByClause) {
        this.orderByClause = orderByClause;
    }

   
    public String getOrderByClause() {
        return orderByClause;
    }

    public void setDistinct(boolean distinct) {
        this.distinct = distinct;
    }

    public boolean isDistinct() {
        return distinct;
    }

    public List<Criteria> getOredCriteria() {
        return oredCriteria;
    }


    public void or(Criteria criteria) {
        oredCriteria.add(criteria);
    }

 
    public Criteria or() {
        Criteria criteria = createCriteriaInternal();
        oredCriteria.add(criteria);
        return criteria;
    }

 
    public Criteria createCriteria() {
        Criteria criteria = createCriteriaInternal();
        if (oredCriteria.size() == 0) {
            oredCriteria.add(criteria);
        }
        return criteria;
    }


    protected Criteria createCriteriaInternal() {
        Criteria criteria = new Criteria();
        return criteria;
    }

 
    public void clear() {
        oredCriteria.clear();
        orderByClause = null;
        distinct = false;
    }

  
    protected abstract static class GeneratedCriteria {
        protected List<Criterion> criteria;

        protected GeneratedCriteria() {
            super();
            criteria = new ArrayList<>();
        }

        public boolean isValid() {
            return criteria.size() > 0;
        }

        public List<Criterion> getAllCriteria() {
            return criteria;
        }

        public List<Criterion> getCriteria() {
            return criteria;
        }

        protected void addCriterion(String condition) {
            if (condition == null) {
                throw new RuntimeException("Value for condition cannot be null");
            }
            criteria.add(new Criterion(condition));
        }

        protected void addCriterion(String condition, Object value, String property) {
            if (value == null) {
                throw new RuntimeException("Value for " + property + " cannot be null");
            }
            criteria.add(new Criterion(condition, value));
        }

        protected void addCriterion(String condition, Object value1, Object value2, String property) {
            if (value1 == null || value2 == null) {
                throw new RuntimeException("Between values for " + property + " cannot be null");
            }
            criteria.add(new Criterion(condition, value1, value2));
        }

        protected void addCriterionForJDBCDate(String condition, Date value, String property) {
            if (value == null) {
                throw new RuntimeException("Value for " + property + " cannot be null");
            }
            addCriterion(condition, new java.sql.Date(value.getTime()), property);
        }

        protected void addCriterionForJDBCDate(String condition, List<Date> values, String property) {
            if (values == null || values.size() == 0) {
                throw new RuntimeException("Value list for " + property + " cannot be null or empty");
            }
            List<java.sql.Date> dateList = new ArrayList<>();
            Iterator<Date> iter = values.iterator();
            while (iter.hasNext()) {
                dateList.add(new java.sql.Date(iter.next().getTime()));
            }
            addCriterion(condition, dateList, property);
        }

        protected void addCriterionForJDBCDate(String condition, Date value1, Date value2, String property) {
            if (value1 == null || value2 == null) {
                throw new RuntimeException("Between values for " + property + " cannot be null");
            }
            addCriterion(condition, new java.sql.Date(value1.getTime()), new java.sql.Date(value2.getTime()), property);
        }

        public Criteria andKarinushiIdIsNull() {
            addCriterion("KARINUSHI_ID is null");
            return (Criteria) this;
        }

        public Criteria andKarinushiIdIsNotNull() {
            addCriterion("KARINUSHI_ID is not null");
            return (Criteria) this;
        }

        public Criteria andKarinushiIdEqualTo(Integer value) {
            addCriterion("KARINUSHI_ID =", value, "karinushiId");
            return (Criteria) this;
        }

        public Criteria andKarinushiIdNotEqualTo(Integer value) {
            addCriterion("KARINUSHI_ID <>", value, "karinushiId");
            return (Criteria) this;
        }

        public Criteria andKarinushiIdGreaterThan(Integer value) {
            addCriterion("KARINUSHI_ID >", value, "karinushiId");
            return (Criteria) this;
        }

        public Criteria andKarinushiIdGreaterThanOrEqualTo(Integer value) {
            addCriterion("KARINUSHI_ID >=", value, "karinushiId");
            return (Criteria) this;
        }

        public Criteria andKarinushiIdLessThan(Integer value) {
            addCriterion("KARINUSHI_ID <", value, "karinushiId");
            return (Criteria) this;
        }

        public Criteria andKarinushiIdLessThanOrEqualTo(Integer value) {
            addCriterion("KARINUSHI_ID <=", value, "karinushiId");
            return (Criteria) this;
        }

        public Criteria andKarinushiIdIn(List<Integer> values) {
            addCriterion("KARINUSHI_ID in", values, "karinushiId");
            return (Criteria) this;
        }

        public Criteria andKarinushiIdNotIn(List<Integer> values) {
            addCriterion("KARINUSHI_ID not in", values, "karinushiId");
            return (Criteria) this;
        }

        public Criteria andKarinushiIdBetween(Integer value1, Integer value2) {
            addCriterion("KARINUSHI_ID between", value1, value2, "karinushiId");
            return (Criteria) this;
        }

        public Criteria andKarinushiIdNotBetween(Integer value1, Integer value2) {
            addCriterion("KARINUSHI_ID not between", value1, value2, "karinushiId");
            return (Criteria) this;
        }

        public Criteria andKarinushimeiIsNull() {
            addCriterion("KARINUSHIMEI is null");
            return (Criteria) this;
        }

        public Criteria andKarinushimeiIsNotNull() {
            addCriterion("KARINUSHIMEI is not null");
            return (Criteria) this;
        }

        public Criteria andKarinushimeiEqualTo(String value) {
            addCriterion("KARINUSHIMEI =", value, "karinushimei");
            return (Criteria) this;
        }

        public Criteria andKarinushimeiNotEqualTo(String value) {
            addCriterion("KARINUSHIMEI <>", value, "karinushimei");
            return (Criteria) this;
        }

        public Criteria andKarinushimeiGreaterThan(String value) {
            addCriterion("KARINUSHIMEI >", value, "karinushimei");
            return (Criteria) this;
        }

        public Criteria andKarinushimeiGreaterThanOrEqualTo(String value) {
            addCriterion("KARINUSHIMEI >=", value, "karinushimei");
            return (Criteria) this;
        }

        public Criteria andKarinushimeiLessThan(String value) {
            addCriterion("KARINUSHIMEI <", value, "karinushimei");
            return (Criteria) this;
        }

        public Criteria andKarinushimeiLessThanOrEqualTo(String value) {
            addCriterion("KARINUSHIMEI <=", value, "karinushimei");
            return (Criteria) this;
        }

        public Criteria andKarinushimeiLike(String value) {
            addCriterion("KARINUSHIMEI like", value, "karinushimei");
            return (Criteria) this;
        }

        public Criteria andKarinushimeiNotLike(String value) {
            addCriterion("KARINUSHIMEI not like", value, "karinushimei");
            return (Criteria) this;
        }

        public Criteria andKarinushimeiIn(List<String> values) {
            addCriterion("KARINUSHIMEI in", values, "karinushimei");
            return (Criteria) this;
        }

        public Criteria andKarinushimeiNotIn(List<String> values) {
            addCriterion("KARINUSHIMEI not in", values, "karinushimei");
            return (Criteria) this;
        }

        public Criteria andKarinushimeiBetween(String value1, String value2) {
            addCriterion("KARINUSHIMEI between", value1, value2, "karinushimei");
            return (Criteria) this;
        }

        public Criteria andKarinushimeiNotBetween(String value1, String value2) {
            addCriterion("KARINUSHIMEI not between", value1, value2, "karinushimei");
            return (Criteria) this;
        }

        public Criteria andMeifurikanaIsNull() {
            addCriterion("MEIFURIKANA is null");
            return (Criteria) this;
        }

        public Criteria andMeifurikanaIsNotNull() {
            addCriterion("MEIFURIKANA is not null");
            return (Criteria) this;
        }

        public Criteria andMeifurikanaEqualTo(String value) {
            addCriterion("MEIFURIKANA =", value, "meifurikana");
            return (Criteria) this;
        }

        public Criteria andMeifurikanaNotEqualTo(String value) {
            addCriterion("MEIFURIKANA <>", value, "meifurikana");
            return (Criteria) this;
        }

        public Criteria andMeifurikanaGreaterThan(String value) {
            addCriterion("MEIFURIKANA >", value, "meifurikana");
            return (Criteria) this;
        }

        public Criteria andMeifurikanaGreaterThanOrEqualTo(String value) {
            addCriterion("MEIFURIKANA >=", value, "meifurikana");
            return (Criteria) this;
        }

        public Criteria andMeifurikanaLessThan(String value) {
            addCriterion("MEIFURIKANA <", value, "meifurikana");
            return (Criteria) this;
        }

        public Criteria andMeifurikanaLessThanOrEqualTo(String value) {
            addCriterion("MEIFURIKANA <=", value, "meifurikana");
            return (Criteria) this;
        }

        public Criteria andMeifurikanaLike(String value) {
            addCriterion("MEIFURIKANA like", value, "meifurikana");
            return (Criteria) this;
        }

        public Criteria andMeifurikanaNotLike(String value) {
            addCriterion("MEIFURIKANA not like", value, "meifurikana");
            return (Criteria) this;
        }

        public Criteria andMeifurikanaIn(List<String> values) {
            addCriterion("MEIFURIKANA in", values, "meifurikana");
            return (Criteria) this;
        }

        public Criteria andMeifurikanaNotIn(List<String> values) {
            addCriterion("MEIFURIKANA not in", values, "meifurikana");
            return (Criteria) this;
        }

        public Criteria andMeifurikanaBetween(String value1, String value2) {
            addCriterion("MEIFURIKANA between", value1, value2, "meifurikana");
            return (Criteria) this;
        }

        public Criteria andMeifurikanaNotBetween(String value1, String value2) {
            addCriterion("MEIFURIKANA not between", value1, value2, "meifurikana");
            return (Criteria) this;
        }

        public Criteria andSeibetuIsNull() {
            addCriterion("SEIBETU is null");
            return (Criteria) this;
        }

        public Criteria andSeibetuIsNotNull() {
            addCriterion("SEIBETU is not null");
            return (Criteria) this;
        }

        public Criteria andSeibetuEqualTo(Integer value) {
            addCriterion("SEIBETU =", value, "seibetu");
            return (Criteria) this;
        }

        public Criteria andSeibetuNotEqualTo(Integer value) {
            addCriterion("SEIBETU <>", value, "seibetu");
            return (Criteria) this;
        }

        public Criteria andSeibetuGreaterThan(Integer value) {
            addCriterion("SEIBETU >", value, "seibetu");
            return (Criteria) this;
        }

        public Criteria andSeibetuGreaterThanOrEqualTo(Integer value) {
            addCriterion("SEIBETU >=", value, "seibetu");
            return (Criteria) this;
        }

        public Criteria andSeibetuLessThan(Integer value) {
            addCriterion("SEIBETU <", value, "seibetu");
            return (Criteria) this;
        }

        public Criteria andSeibetuLessThanOrEqualTo(Integer value) {
            addCriterion("SEIBETU <=", value, "seibetu");
            return (Criteria) this;
        }

        public Criteria andSeibetuIn(List<Integer> values) {
            addCriterion("SEIBETU in", values, "seibetu");
            return (Criteria) this;
        }

        public Criteria andSeibetuNotIn(List<Integer> values) {
            addCriterion("SEIBETU not in", values, "seibetu");
            return (Criteria) this;
        }

        public Criteria andSeibetuBetween(Integer value1, Integer value2) {
            addCriterion("SEIBETU between", value1, value2, "seibetu");
            return (Criteria) this;
        }

        public Criteria andSeibetuNotBetween(Integer value1, Integer value2) {
            addCriterion("SEIBETU not between", value1, value2, "seibetu");
            return (Criteria) this;
        }

        public Criteria andKokusekiIsNull() {
            addCriterion("KOKUSEKI is null");
            return (Criteria) this;
        }

        public Criteria andKokusekiIsNotNull() {
            addCriterion("KOKUSEKI is not null");
            return (Criteria) this;
        }

        public Criteria andKokusekiEqualTo(String value) {
            addCriterion("KOKUSEKI =", value, "kokuseki");
            return (Criteria) this;
        }

        public Criteria andKokusekiNotEqualTo(String value) {
            addCriterion("KOKUSEKI <>", value, "kokuseki");
            return (Criteria) this;
        }

        public Criteria andKokusekiGreaterThan(String value) {
            addCriterion("KOKUSEKI >", value, "kokuseki");
            return (Criteria) this;
        }

        public Criteria andKokusekiGreaterThanOrEqualTo(String value) {
            addCriterion("KOKUSEKI >=", value, "kokuseki");
            return (Criteria) this;
        }

        public Criteria andKokusekiLessThan(String value) {
            addCriterion("KOKUSEKI <", value, "kokuseki");
            return (Criteria) this;
        }

        public Criteria andKokusekiLessThanOrEqualTo(String value) {
            addCriterion("KOKUSEKI <=", value, "kokuseki");
            return (Criteria) this;
        }

        public Criteria andKokusekiLike(String value) {
            addCriterion("KOKUSEKI like", value, "kokuseki");
            return (Criteria) this;
        }

        public Criteria andKokusekiNotLike(String value) {
            addCriterion("KOKUSEKI not like", value, "kokuseki");
            return (Criteria) this;
        }

        public Criteria andKokusekiIn(List<String> values) {
            addCriterion("KOKUSEKI in", values, "kokuseki");
            return (Criteria) this;
        }

        public Criteria andKokusekiNotIn(List<String> values) {
            addCriterion("KOKUSEKI not in", values, "kokuseki");
            return (Criteria) this;
        }

        public Criteria andKokusekiBetween(String value1, String value2) {
            addCriterion("KOKUSEKI between", value1, value2, "kokuseki");
            return (Criteria) this;
        }

        public Criteria andKokusekiNotBetween(String value1, String value2) {
            addCriterion("KOKUSEKI not between", value1, value2, "kokuseki");
            return (Criteria) this;
        }

        public Criteria andTanjyoubiIsNull() {
            addCriterion("TANJYOUBI is null");
            return (Criteria) this;
        }

        public Criteria andTanjyoubiIsNotNull() {
            addCriterion("TANJYOUBI is not null");
            return (Criteria) this;
        }

        public Criteria andTanjyoubiEqualTo(Date value) {
            addCriterionForJDBCDate("TANJYOUBI =", value, "tanjyoubi");
            return (Criteria) this;
        }

        public Criteria andTanjyoubiNotEqualTo(Date value) {
            addCriterionForJDBCDate("TANJYOUBI <>", value, "tanjyoubi");
            return (Criteria) this;
        }

        public Criteria andTanjyoubiGreaterThan(Date value) {
            addCriterionForJDBCDate("TANJYOUBI >", value, "tanjyoubi");
            return (Criteria) this;
        }

        public Criteria andTanjyoubiGreaterThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("TANJYOUBI >=", value, "tanjyoubi");
            return (Criteria) this;
        }

        public Criteria andTanjyoubiLessThan(Date value) {
            addCriterionForJDBCDate("TANJYOUBI <", value, "tanjyoubi");
            return (Criteria) this;
        }

        public Criteria andTanjyoubiLessThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("TANJYOUBI <=", value, "tanjyoubi");
            return (Criteria) this;
        }

        public Criteria andTanjyoubiIn(List<Date> values) {
            addCriterionForJDBCDate("TANJYOUBI in", values, "tanjyoubi");
            return (Criteria) this;
        }

        public Criteria andTanjyoubiNotIn(List<Date> values) {
            addCriterionForJDBCDate("TANJYOUBI not in", values, "tanjyoubi");
            return (Criteria) this;
        }

        public Criteria andTanjyoubiBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("TANJYOUBI between", value1, value2, "tanjyoubi");
            return (Criteria) this;
        }

        public Criteria andTanjyoubiNotBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("TANJYOUBI not between", value1, value2, "tanjyoubi");
            return (Criteria) this;
        }

        public Criteria andSyokugyouIsNull() {
            addCriterion("SYOKUGYOU is null");
            return (Criteria) this;
        }

        public Criteria andSyokugyouIsNotNull() {
            addCriterion("SYOKUGYOU is not null");
            return (Criteria) this;
        }

        public Criteria andSyokugyouEqualTo(String value) {
            addCriterion("SYOKUGYOU =", value, "syokugyou");
            return (Criteria) this;
        }

        public Criteria andSyokugyouNotEqualTo(String value) {
            addCriterion("SYOKUGYOU <>", value, "syokugyou");
            return (Criteria) this;
        }

        public Criteria andSyokugyouGreaterThan(String value) {
            addCriterion("SYOKUGYOU >", value, "syokugyou");
            return (Criteria) this;
        }

        public Criteria andSyokugyouGreaterThanOrEqualTo(String value) {
            addCriterion("SYOKUGYOU >=", value, "syokugyou");
            return (Criteria) this;
        }

        public Criteria andSyokugyouLessThan(String value) {
            addCriterion("SYOKUGYOU <", value, "syokugyou");
            return (Criteria) this;
        }

        public Criteria andSyokugyouLessThanOrEqualTo(String value) {
            addCriterion("SYOKUGYOU <=", value, "syokugyou");
            return (Criteria) this;
        }

        public Criteria andSyokugyouLike(String value) {
            addCriterion("SYOKUGYOU like", value, "syokugyou");
            return (Criteria) this;
        }

        public Criteria andSyokugyouNotLike(String value) {
            addCriterion("SYOKUGYOU not like", value, "syokugyou");
            return (Criteria) this;
        }

        public Criteria andSyokugyouIn(List<String> values) {
            addCriterion("SYOKUGYOU in", values, "syokugyou");
            return (Criteria) this;
        }

        public Criteria andSyokugyouNotIn(List<String> values) {
            addCriterion("SYOKUGYOU not in", values, "syokugyou");
            return (Criteria) this;
        }

        public Criteria andSyokugyouBetween(String value1, String value2) {
            addCriterion("SYOKUGYOU between", value1, value2, "syokugyou");
            return (Criteria) this;
        }

        public Criteria andSyokugyouNotBetween(String value1, String value2) {
            addCriterion("SYOKUGYOU not between", value1, value2, "syokugyou");
            return (Criteria) this;
        }

        public Criteria andKinmusakiIsNull() {
            addCriterion("KINMUSAKI is null");
            return (Criteria) this;
        }

        public Criteria andKinmusakiIsNotNull() {
            addCriterion("KINMUSAKI is not null");
            return (Criteria) this;
        }

        public Criteria andKinmusakiEqualTo(String value) {
            addCriterion("KINMUSAKI =", value, "kinmusaki");
            return (Criteria) this;
        }

        public Criteria andKinmusakiNotEqualTo(String value) {
            addCriterion("KINMUSAKI <>", value, "kinmusaki");
            return (Criteria) this;
        }

        public Criteria andKinmusakiGreaterThan(String value) {
            addCriterion("KINMUSAKI >", value, "kinmusaki");
            return (Criteria) this;
        }

        public Criteria andKinmusakiGreaterThanOrEqualTo(String value) {
            addCriterion("KINMUSAKI >=", value, "kinmusaki");
            return (Criteria) this;
        }

        public Criteria andKinmusakiLessThan(String value) {
            addCriterion("KINMUSAKI <", value, "kinmusaki");
            return (Criteria) this;
        }

        public Criteria andKinmusakiLessThanOrEqualTo(String value) {
            addCriterion("KINMUSAKI <=", value, "kinmusaki");
            return (Criteria) this;
        }

        public Criteria andKinmusakiLike(String value) {
            addCriterion("KINMUSAKI like", value, "kinmusaki");
            return (Criteria) this;
        }

        public Criteria andKinmusakiNotLike(String value) {
            addCriterion("KINMUSAKI not like", value, "kinmusaki");
            return (Criteria) this;
        }

        public Criteria andKinmusakiIn(List<String> values) {
            addCriterion("KINMUSAKI in", values, "kinmusaki");
            return (Criteria) this;
        }

        public Criteria andKinmusakiNotIn(List<String> values) {
            addCriterion("KINMUSAKI not in", values, "kinmusaki");
            return (Criteria) this;
        }

        public Criteria andKinmusakiBetween(String value1, String value2) {
            addCriterion("KINMUSAKI between", value1, value2, "kinmusaki");
            return (Criteria) this;
        }

        public Criteria andKinmusakiNotBetween(String value1, String value2) {
            addCriterion("KINMUSAKI not between", value1, value2, "kinmusaki");
            return (Criteria) this;
        }

        public Criteria andYubinbangoIsNull() {
            addCriterion("YUBINBANGO is null");
            return (Criteria) this;
        }

        public Criteria andYubinbangoIsNotNull() {
            addCriterion("YUBINBANGO is not null");
            return (Criteria) this;
        }

        public Criteria andYubinbangoEqualTo(Integer value) {
            addCriterion("YUBINBANGO =", value, "yubinbango");
            return (Criteria) this;
        }

        public Criteria andYubinbangoNotEqualTo(Integer value) {
            addCriterion("YUBINBANGO <>", value, "yubinbango");
            return (Criteria) this;
        }

        public Criteria andYubinbangoGreaterThan(Integer value) {
            addCriterion("YUBINBANGO >", value, "yubinbango");
            return (Criteria) this;
        }

        public Criteria andYubinbangoGreaterThanOrEqualTo(Integer value) {
            addCriterion("YUBINBANGO >=", value, "yubinbango");
            return (Criteria) this;
        }

        public Criteria andYubinbangoLessThan(Integer value) {
            addCriterion("YUBINBANGO <", value, "yubinbango");
            return (Criteria) this;
        }

        public Criteria andYubinbangoLessThanOrEqualTo(Integer value) {
            addCriterion("YUBINBANGO <=", value, "yubinbango");
            return (Criteria) this;
        }

        public Criteria andYubinbangoIn(List<Integer> values) {
            addCriterion("YUBINBANGO in", values, "yubinbango");
            return (Criteria) this;
        }

        public Criteria andYubinbangoNotIn(List<Integer> values) {
            addCriterion("YUBINBANGO not in", values, "yubinbango");
            return (Criteria) this;
        }

        public Criteria andYubinbangoBetween(Integer value1, Integer value2) {
            addCriterion("YUBINBANGO between", value1, value2, "yubinbango");
            return (Criteria) this;
        }

        public Criteria andYubinbangoNotBetween(Integer value1, Integer value2) {
            addCriterion("YUBINBANGO not between", value1, value2, "yubinbango");
            return (Criteria) this;
        }

        public Criteria andJusyoIsNull() {
            addCriterion("JUSYO is null");
            return (Criteria) this;
        }

        public Criteria andJusyoIsNotNull() {
            addCriterion("JUSYO is not null");
            return (Criteria) this;
        }

        public Criteria andJusyoEqualTo(String value) {
            addCriterion("JUSYO =", value, "jusyo");
            return (Criteria) this;
        }

        public Criteria andJusyoNotEqualTo(String value) {
            addCriterion("JUSYO <>", value, "jusyo");
            return (Criteria) this;
        }

        public Criteria andJusyoGreaterThan(String value) {
            addCriterion("JUSYO >", value, "jusyo");
            return (Criteria) this;
        }

        public Criteria andJusyoGreaterThanOrEqualTo(String value) {
            addCriterion("JUSYO >=", value, "jusyo");
            return (Criteria) this;
        }

        public Criteria andJusyoLessThan(String value) {
            addCriterion("JUSYO <", value, "jusyo");
            return (Criteria) this;
        }

        public Criteria andJusyoLessThanOrEqualTo(String value) {
            addCriterion("JUSYO <=", value, "jusyo");
            return (Criteria) this;
        }

        public Criteria andJusyoLike(String value) {
            addCriterion("JUSYO like", value, "jusyo");
            return (Criteria) this;
        }

        public Criteria andJusyoNotLike(String value) {
            addCriterion("JUSYO not like", value, "jusyo");
            return (Criteria) this;
        }

        public Criteria andJusyoIn(List<String> values) {
            addCriterion("JUSYO in", values, "jusyo");
            return (Criteria) this;
        }

        public Criteria andJusyoNotIn(List<String> values) {
            addCriterion("JUSYO not in", values, "jusyo");
            return (Criteria) this;
        }

        public Criteria andJusyoBetween(String value1, String value2) {
            addCriterion("JUSYO between", value1, value2, "jusyo");
            return (Criteria) this;
        }

        public Criteria andJusyoNotBetween(String value1, String value2) {
            addCriterion("JUSYO not between", value1, value2, "jusyo");
            return (Criteria) this;
        }

        public Criteria andDenwabangoIsNull() {
            addCriterion("DENWABANGO is null");
            return (Criteria) this;
        }

        public Criteria andDenwabangoIsNotNull() {
            addCriterion("DENWABANGO is not null");
            return (Criteria) this;
        }

        public Criteria andDenwabangoEqualTo(Integer value) {
            addCriterion("DENWABANGO =", value, "denwabango");
            return (Criteria) this;
        }

        public Criteria andDenwabangoNotEqualTo(Integer value) {
            addCriterion("DENWABANGO <>", value, "denwabango");
            return (Criteria) this;
        }

        public Criteria andDenwabangoGreaterThan(Integer value) {
            addCriterion("DENWABANGO >", value, "denwabango");
            return (Criteria) this;
        }

        public Criteria andDenwabangoGreaterThanOrEqualTo(Integer value) {
            addCriterion("DENWABANGO >=", value, "denwabango");
            return (Criteria) this;
        }

        public Criteria andDenwabangoLessThan(Integer value) {
            addCriterion("DENWABANGO <", value, "denwabango");
            return (Criteria) this;
        }

        public Criteria andDenwabangoLessThanOrEqualTo(Integer value) {
            addCriterion("DENWABANGO <=", value, "denwabango");
            return (Criteria) this;
        }

        public Criteria andDenwabangoIn(List<Integer> values) {
            addCriterion("DENWABANGO in", values, "denwabango");
            return (Criteria) this;
        }

        public Criteria andDenwabangoNotIn(List<Integer> values) {
            addCriterion("DENWABANGO not in", values, "denwabango");
            return (Criteria) this;
        }

        public Criteria andDenwabangoBetween(Integer value1, Integer value2) {
            addCriterion("DENWABANGO between", value1, value2, "denwabango");
            return (Criteria) this;
        }

        public Criteria andDenwabangoNotBetween(Integer value1, Integer value2) {
            addCriterion("DENWABANGO not between", value1, value2, "denwabango");
            return (Criteria) this;
        }

        public Criteria andMailIsNull() {
            addCriterion("MAIL is null");
            return (Criteria) this;
        }

        public Criteria andMailIsNotNull() {
            addCriterion("MAIL is not null");
            return (Criteria) this;
        }

        public Criteria andMailEqualTo(String value) {
            addCriterion("MAIL =", value, "mail");
            return (Criteria) this;
        }

        public Criteria andMailNotEqualTo(String value) {
            addCriterion("MAIL <>", value, "mail");
            return (Criteria) this;
        }

        public Criteria andMailGreaterThan(String value) {
            addCriterion("MAIL >", value, "mail");
            return (Criteria) this;
        }

        public Criteria andMailGreaterThanOrEqualTo(String value) {
            addCriterion("MAIL >=", value, "mail");
            return (Criteria) this;
        }

        public Criteria andMailLessThan(String value) {
            addCriterion("MAIL <", value, "mail");
            return (Criteria) this;
        }

        public Criteria andMailLessThanOrEqualTo(String value) {
            addCriterion("MAIL <=", value, "mail");
            return (Criteria) this;
        }

        public Criteria andMailLike(String value) {
            addCriterion("MAIL like", value, "mail");
            return (Criteria) this;
        }

        public Criteria andMailNotLike(String value) {
            addCriterion("MAIL not like", value, "mail");
            return (Criteria) this;
        }

        public Criteria andMailIn(List<String> values) {
            addCriterion("MAIL in", values, "mail");
            return (Criteria) this;
        }

        public Criteria andMailNotIn(List<String> values) {
            addCriterion("MAIL not in", values, "mail");
            return (Criteria) this;
        }

        public Criteria andMailBetween(String value1, String value2) {
            addCriterion("MAIL between", value1, value2, "mail");
            return (Criteria) this;
        }

        public Criteria andMailNotBetween(String value1, String value2) {
            addCriterion("MAIL not between", value1, value2, "mail");
            return (Criteria) this;
        }

        public Criteria andMibunsyoumesyoIsNull() {
            addCriterion("MIBUNSYOUMESYO is null");
            return (Criteria) this;
        }

        public Criteria andMibunsyoumesyoIsNotNull() {
            addCriterion("MIBUNSYOUMESYO is not null");
            return (Criteria) this;
        }

        public Criteria andMibunsyoumesyoEqualTo(String value) {
            addCriterion("MIBUNSYOUMESYO =", value, "mibunsyoumesyo");
            return (Criteria) this;
        }

        public Criteria andMibunsyoumesyoNotEqualTo(String value) {
            addCriterion("MIBUNSYOUMESYO <>", value, "mibunsyoumesyo");
            return (Criteria) this;
        }

        public Criteria andMibunsyoumesyoGreaterThan(String value) {
            addCriterion("MIBUNSYOUMESYO >", value, "mibunsyoumesyo");
            return (Criteria) this;
        }

        public Criteria andMibunsyoumesyoGreaterThanOrEqualTo(String value) {
            addCriterion("MIBUNSYOUMESYO >=", value, "mibunsyoumesyo");
            return (Criteria) this;
        }

        public Criteria andMibunsyoumesyoLessThan(String value) {
            addCriterion("MIBUNSYOUMESYO <", value, "mibunsyoumesyo");
            return (Criteria) this;
        }

        public Criteria andMibunsyoumesyoLessThanOrEqualTo(String value) {
            addCriterion("MIBUNSYOUMESYO <=", value, "mibunsyoumesyo");
            return (Criteria) this;
        }

        public Criteria andMibunsyoumesyoLike(String value) {
            addCriterion("MIBUNSYOUMESYO like", value, "mibunsyoumesyo");
            return (Criteria) this;
        }

        public Criteria andMibunsyoumesyoNotLike(String value) {
            addCriterion("MIBUNSYOUMESYO not like", value, "mibunsyoumesyo");
            return (Criteria) this;
        }

        public Criteria andMibunsyoumesyoIn(List<String> values) {
            addCriterion("MIBUNSYOUMESYO in", values, "mibunsyoumesyo");
            return (Criteria) this;
        }

        public Criteria andMibunsyoumesyoNotIn(List<String> values) {
            addCriterion("MIBUNSYOUMESYO not in", values, "mibunsyoumesyo");
            return (Criteria) this;
        }

        public Criteria andMibunsyoumesyoBetween(String value1, String value2) {
            addCriterion("MIBUNSYOUMESYO between", value1, value2, "mibunsyoumesyo");
            return (Criteria) this;
        }

        public Criteria andMibunsyoumesyoNotBetween(String value1, String value2) {
            addCriterion("MIBUNSYOUMESYO not between", value1, value2, "mibunsyoumesyo");
            return (Criteria) this;
        }

        public Criteria andKinkyurenrakusakiIsNull() {
            addCriterion("KINKYURENRAKUSAKI is null");
            return (Criteria) this;
        }

        public Criteria andKinkyurenrakusakiIsNotNull() {
            addCriterion("KINKYURENRAKUSAKI is not null");
            return (Criteria) this;
        }

        public Criteria andKinkyurenrakusakiEqualTo(String value) {
            addCriterion("KINKYURENRAKUSAKI =", value, "kinkyurenrakusaki");
            return (Criteria) this;
        }

        public Criteria andKinkyurenrakusakiNotEqualTo(String value) {
            addCriterion("KINKYURENRAKUSAKI <>", value, "kinkyurenrakusaki");
            return (Criteria) this;
        }

        public Criteria andKinkyurenrakusakiGreaterThan(String value) {
            addCriterion("KINKYURENRAKUSAKI >", value, "kinkyurenrakusaki");
            return (Criteria) this;
        }

        public Criteria andKinkyurenrakusakiGreaterThanOrEqualTo(String value) {
            addCriterion("KINKYURENRAKUSAKI >=", value, "kinkyurenrakusaki");
            return (Criteria) this;
        }

        public Criteria andKinkyurenrakusakiLessThan(String value) {
            addCriterion("KINKYURENRAKUSAKI <", value, "kinkyurenrakusaki");
            return (Criteria) this;
        }

        public Criteria andKinkyurenrakusakiLessThanOrEqualTo(String value) {
            addCriterion("KINKYURENRAKUSAKI <=", value, "kinkyurenrakusaki");
            return (Criteria) this;
        }

        public Criteria andKinkyurenrakusakiLike(String value) {
            addCriterion("KINKYURENRAKUSAKI like", value, "kinkyurenrakusaki");
            return (Criteria) this;
        }

        public Criteria andKinkyurenrakusakiNotLike(String value) {
            addCriterion("KINKYURENRAKUSAKI not like", value, "kinkyurenrakusaki");
            return (Criteria) this;
        }

        public Criteria andKinkyurenrakusakiIn(List<String> values) {
            addCriterion("KINKYURENRAKUSAKI in", values, "kinkyurenrakusaki");
            return (Criteria) this;
        }

        public Criteria andKinkyurenrakusakiNotIn(List<String> values) {
            addCriterion("KINKYURENRAKUSAKI not in", values, "kinkyurenrakusaki");
            return (Criteria) this;
        }

        public Criteria andKinkyurenrakusakiBetween(String value1, String value2) {
            addCriterion("KINKYURENRAKUSAKI between", value1, value2, "kinkyurenrakusaki");
            return (Criteria) this;
        }

        public Criteria andKinkyurenrakusakiNotBetween(String value1, String value2) {
            addCriterion("KINKYURENRAKUSAKI not between", value1, value2, "kinkyurenrakusaki");
            return (Criteria) this;
        }

        public Criteria andKinkyurenrakudenwaIsNull() {
            addCriterion("KINKYURENRAKUDENWA is null");
            return (Criteria) this;
        }

        public Criteria andKinkyurenrakudenwaIsNotNull() {
            addCriterion("KINKYURENRAKUDENWA is not null");
            return (Criteria) this;
        }

        public Criteria andKinkyurenrakudenwaEqualTo(Integer value) {
            addCriterion("KINKYURENRAKUDENWA =", value, "kinkyurenrakudenwa");
            return (Criteria) this;
        }

        public Criteria andKinkyurenrakudenwaNotEqualTo(Integer value) {
            addCriterion("KINKYURENRAKUDENWA <>", value, "kinkyurenrakudenwa");
            return (Criteria) this;
        }

        public Criteria andKinkyurenrakudenwaGreaterThan(Integer value) {
            addCriterion("KINKYURENRAKUDENWA >", value, "kinkyurenrakudenwa");
            return (Criteria) this;
        }

        public Criteria andKinkyurenrakudenwaGreaterThanOrEqualTo(Integer value) {
            addCriterion("KINKYURENRAKUDENWA >=", value, "kinkyurenrakudenwa");
            return (Criteria) this;
        }

        public Criteria andKinkyurenrakudenwaLessThan(Integer value) {
            addCriterion("KINKYURENRAKUDENWA <", value, "kinkyurenrakudenwa");
            return (Criteria) this;
        }

        public Criteria andKinkyurenrakudenwaLessThanOrEqualTo(Integer value) {
            addCriterion("KINKYURENRAKUDENWA <=", value, "kinkyurenrakudenwa");
            return (Criteria) this;
        }

        public Criteria andKinkyurenrakudenwaIn(List<Integer> values) {
            addCriterion("KINKYURENRAKUDENWA in", values, "kinkyurenrakudenwa");
            return (Criteria) this;
        }

        public Criteria andKinkyurenrakudenwaNotIn(List<Integer> values) {
            addCriterion("KINKYURENRAKUDENWA not in", values, "kinkyurenrakudenwa");
            return (Criteria) this;
        }

        public Criteria andKinkyurenrakudenwaBetween(Integer value1, Integer value2) {
            addCriterion("KINKYURENRAKUDENWA between", value1, value2, "kinkyurenrakudenwa");
            return (Criteria) this;
        }

        public Criteria andKinkyurenrakudenwaNotBetween(Integer value1, Integer value2) {
            addCriterion("KINKYURENRAKUDENWA not between", value1, value2, "kinkyurenrakudenwa");
            return (Criteria) this;
        }

        public Criteria andRonrisakujyoFlagIsNull() {
            addCriterion("RONRISAKUJYO_FLAG is null");
            return (Criteria) this;
        }

        public Criteria andRonrisakujyoFlagIsNotNull() {
            addCriterion("RONRISAKUJYO_FLAG is not null");
            return (Criteria) this;
        }

        public Criteria andRonrisakujyoFlagEqualTo(Integer value) {
            addCriterion("RONRISAKUJYO_FLAG =", value, "ronrisakujyoFlag");
            return (Criteria) this;
        }

        public Criteria andRonrisakujyoFlagNotEqualTo(Integer value) {
            addCriterion("RONRISAKUJYO_FLAG <>", value, "ronrisakujyoFlag");
            return (Criteria) this;
        }

        public Criteria andRonrisakujyoFlagGreaterThan(Integer value) {
            addCriterion("RONRISAKUJYO_FLAG >", value, "ronrisakujyoFlag");
            return (Criteria) this;
        }

        public Criteria andRonrisakujyoFlagGreaterThanOrEqualTo(Integer value) {
            addCriterion("RONRISAKUJYO_FLAG >=", value, "ronrisakujyoFlag");
            return (Criteria) this;
        }

        public Criteria andRonrisakujyoFlagLessThan(Integer value) {
            addCriterion("RONRISAKUJYO_FLAG <", value, "ronrisakujyoFlag");
            return (Criteria) this;
        }

        public Criteria andRonrisakujyoFlagLessThanOrEqualTo(Integer value) {
            addCriterion("RONRISAKUJYO_FLAG <=", value, "ronrisakujyoFlag");
            return (Criteria) this;
        }

        public Criteria andRonrisakujyoFlagIn(List<Integer> values) {
            addCriterion("RONRISAKUJYO_FLAG in", values, "ronrisakujyoFlag");
            return (Criteria) this;
        }

        public Criteria andRonrisakujyoFlagNotIn(List<Integer> values) {
            addCriterion("RONRISAKUJYO_FLAG not in", values, "ronrisakujyoFlag");
            return (Criteria) this;
        }

        public Criteria andRonrisakujyoFlagBetween(Integer value1, Integer value2) {
            addCriterion("RONRISAKUJYO_FLAG between", value1, value2, "ronrisakujyoFlag");
            return (Criteria) this;
        }

        public Criteria andRonrisakujyoFlagNotBetween(Integer value1, Integer value2) {
            addCriterion("RONRISAKUJYO_FLAG not between", value1, value2, "ronrisakujyoFlag");
            return (Criteria) this;
        }
    }

    /**
     * This class was generated by MyBatis Generator.
     * This class corresponds to the database table karinushi
     *
     * @mbg.generated do_not_delete_during_merge Tue Aug 12 16:30:23 JST 2025
     */
    public static class Criteria extends GeneratedCriteria {
        protected Criteria() {
            super();
        }
    }

    /**
     * This class was generated by MyBatis Generator.
     * This class corresponds to the database table karinushi
     *
     * @mbg.generated Tue Aug 12 16:30:23 JST 2025
     */
    public static class Criterion {
        private String condition;

        private Object value;

        private Object secondValue;

        private boolean noValue;

        private boolean singleValue;

        private boolean betweenValue;

        private boolean listValue;

        private String typeHandler;

        public String getCondition() {
            return condition;
        }

        public Object getValue() {
            return value;
        }

        public Object getSecondValue() {
            return secondValue;
        }

        public boolean isNoValue() {
            return noValue;
        }

        public boolean isSingleValue() {
            return singleValue;
        }

        public boolean isBetweenValue() {
            return betweenValue;
        }

        public boolean isListValue() {
            return listValue;
        }

        public String getTypeHandler() {
            return typeHandler;
        }

        protected Criterion(String condition) {
            super();
            this.condition = condition;
            this.typeHandler = null;
            this.noValue = true;
        }

        protected Criterion(String condition, Object value, String typeHandler) {
            super();
            this.condition = condition;
            this.value = value;
            this.typeHandler = typeHandler;
            if (value instanceof List<?>) {
                this.listValue = true;
            } else {
                this.singleValue = true;
            }
        }

        protected Criterion(String condition, Object value) {
            this(condition, value, null);
        }

        protected Criterion(String condition, Object value, Object secondValue, String typeHandler) {
            super();
            this.condition = condition;
            this.value = value;
            this.secondValue = secondValue;
            this.typeHandler = typeHandler;
            this.betweenValue = true;
        }

        protected Criterion(String condition, Object value, Object secondValue) {
            this(condition, value, secondValue, null);
        }
    }
}
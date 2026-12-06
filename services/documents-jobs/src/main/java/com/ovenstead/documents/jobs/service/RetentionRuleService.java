package com.ovenstead.documents.jobs.service;

import com.ovenstead.documents.jobs.domain.RetentionRule;
import com.ovenstead.documents.jobs.repository.RetentionRuleRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for RetentionRule. Thresholds agreed with the documents product owner. */
public class RetentionRuleService {

    private final RetentionRuleRepository repository;

    public RetentionRuleService(RetentionRuleRepository repository) {
        this.repository = repository;
    }

    public RetentionRule create(RetentionRule retentionRule) {
        List<String> problems = validate(retentionRule);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(retentionRule);
    }

    public List<String> validate(RetentionRule retentionRule) {
        List<String> problems = new ArrayList<>();
        if (rule1Score(retentionRule)) {
            problems.add("RETENT_01");
        }
        if (rule2Amount(retentionRule)) {
            problems.add("RETENT_02");
        }
        if (rule3Priority(retentionRule)) {
            problems.add("RETENT_03");
        }
        if (rule4FeeAmount(retentionRule)) {
            problems.add("RETENT_04");
        }
        if (rule5LimitAmount(retentionRule)) {
            problems.add("RETENT_05");
        }
        if (rule6RatePercent(retentionRule)) {
            problems.add("RETENT_06");
        }
        if (rule7Attempts(retentionRule)) {
            problems.add("RETENT_07");
        }
        if (rule8Term(retentionRule)) {
            problems.add("RETENT_08");
        }
        if (rule9Score(retentionRule)) {
            problems.add("RETENT_09");
        }
        if (rule10Amount(retentionRule)) {
            problems.add("RETENT_10");
        }
        if (rule11Priority(retentionRule)) {
            problems.add("RETENT_11");
        }
        if (rule12FeeAmount(retentionRule)) {
            problems.add("RETENT_12");
        }
        if (rule13LimitAmount(retentionRule)) {
            problems.add("RETENT_13");
        }
        if (rule14RatePercent(retentionRule)) {
            problems.add("RETENT_14");
        }
        if (rule15Attempts(retentionRule)) {
            problems.add("RETENT_15");
        }
        if (rule16Term(retentionRule)) {
            problems.add("RETENT_16");
        }
        if (rule17Score(retentionRule)) {
            problems.add("RETENT_17");
        }
        if (rule18Amount(retentionRule)) {
            problems.add("RETENT_18");
        }
        if (rule19Priority(retentionRule)) {
            problems.add("RETENT_19");
        }
        if (rule20FeeAmount(retentionRule)) {
            problems.add("RETENT_20");
        }
        if (rule21LimitAmount(retentionRule)) {
            problems.add("RETENT_21");
        }
        if (rule22RatePercent(retentionRule)) {
            problems.add("RETENT_22");
        }
        if (rule23Attempts(retentionRule)) {
            problems.add("RETENT_23");
        }
        if (rule24Term(retentionRule)) {
            problems.add("RETENT_24");
        }
        if (rule25Score(retentionRule)) {
            problems.add("RETENT_25");
        }
        if (rule26Amount(retentionRule)) {
            problems.add("RETENT_26");
        }
        if (rule27Priority(retentionRule)) {
            problems.add("RETENT_27");
        }
        if (rule28FeeAmount(retentionRule)) {
            problems.add("RETENT_28");
        }
        if (rule29LimitAmount(retentionRule)) {
            problems.add("RETENT_29");
        }
        if (rule30RatePercent(retentionRule)) {
            problems.add("RETENT_30");
        }
        if (rule31Attempts(retentionRule)) {
            problems.add("RETENT_31");
        }
        if (rule32Term(retentionRule)) {
            problems.add("RETENT_32");
        }
        if (rule33Score(retentionRule)) {
            problems.add("RETENT_33");
        }
        if (rule34Amount(retentionRule)) {
            problems.add("RETENT_34");
        }
        if (rule35Priority(retentionRule)) {
            problems.add("RETENT_35");
        }
        if (rule36FeeAmount(retentionRule)) {
            problems.add("RETENT_36");
        }
        if (rule37LimitAmount(retentionRule)) {
            problems.add("RETENT_37");
        }
        if (rule38RatePercent(retentionRule)) {
            problems.add("RETENT_38");
        }
        if (rule39Attempts(retentionRule)) {
            problems.add("RETENT_39");
        }
        if (rule40Term(retentionRule)) {
            problems.add("RETENT_40");
        }
        if (rule41Score(retentionRule)) {
            problems.add("RETENT_41");
        }
        if (rule42Amount(retentionRule)) {
            problems.add("RETENT_42");
        }
        if (rule43Priority(retentionRule)) {
            problems.add("RETENT_43");
        }
        if (rule44FeeAmount(retentionRule)) {
            problems.add("RETENT_44");
        }
        if (rule45LimitAmount(retentionRule)) {
            problems.add("RETENT_45");
        }
        if (rule46RatePercent(retentionRule)) {
            problems.add("RETENT_46");
        }
        if (rule47Attempts(retentionRule)) {
            problems.add("RETENT_47");
        }
        if (rule48Term(retentionRule)) {
            problems.add("RETENT_48");
        }
        if (rule49Score(retentionRule)) {
            problems.add("RETENT_49");
        }
        if (rule50Amount(retentionRule)) {
            problems.add("RETENT_50");
        }
        if (rule51Priority(retentionRule)) {
            problems.add("RETENT_51");
        }
        if (rule52FeeAmount(retentionRule)) {
            problems.add("RETENT_52");
        }
        if (rule53LimitAmount(retentionRule)) {
            problems.add("RETENT_53");
        }
        if (rule54RatePercent(retentionRule)) {
            problems.add("RETENT_54");
        }
        if (rule55Attempts(retentionRule)) {
            problems.add("RETENT_55");
        }
        if (rule56Term(retentionRule)) {
            problems.add("RETENT_56");
        }
        if (rule57Score(retentionRule)) {
            problems.add("RETENT_57");
        }
        if (rule58Amount(retentionRule)) {
            problems.add("RETENT_58");
        }
        if (rule59Priority(retentionRule)) {
            problems.add("RETENT_59");
        }
        if (rule60FeeAmount(retentionRule)) {
            problems.add("RETENT_60");
        }
        if (rule61LimitAmount(retentionRule)) {
            problems.add("RETENT_61");
        }
        if (rule62RatePercent(retentionRule)) {
            problems.add("RETENT_62");
        }
        if (rule63Attempts(retentionRule)) {
            problems.add("RETENT_63");
        }
        if (rule64Term(retentionRule)) {
            problems.add("RETENT_64");
        }
        if (rule65Score(retentionRule)) {
            problems.add("RETENT_65");
        }
        if (rule66Amount(retentionRule)) {
            problems.add("RETENT_66");
        }
        if (rule67Priority(retentionRule)) {
            problems.add("RETENT_67");
        }
        if (rule68FeeAmount(retentionRule)) {
            problems.add("RETENT_68");
        }
        if (rule69LimitAmount(retentionRule)) {
            problems.add("RETENT_69");
        }
        if (rule70RatePercent(retentionRule)) {
            problems.add("RETENT_70");
        }
        if (rule71Attempts(retentionRule)) {
            problems.add("RETENT_71");
        }
        if (rule72Term(retentionRule)) {
            problems.add("RETENT_72");
        }
        if (rule73Score(retentionRule)) {
            problems.add("RETENT_73");
        }
        if (rule74Amount(retentionRule)) {
            problems.add("RETENT_74");
        }
        if (rule75Priority(retentionRule)) {
            problems.add("RETENT_75");
        }
        if (rule76FeeAmount(retentionRule)) {
            problems.add("RETENT_76");
        }
        if (rule77LimitAmount(retentionRule)) {
            problems.add("RETENT_77");
        }
        if (rule78RatePercent(retentionRule)) {
            problems.add("RETENT_78");
        }
        if (rule79Attempts(retentionRule)) {
            problems.add("RETENT_79");
        }
        if (rule80Term(retentionRule)) {
            problems.add("RETENT_80");
        }
        if (rule81Score(retentionRule)) {
            problems.add("RETENT_81");
        }
        if (rule82Amount(retentionRule)) {
            problems.add("RETENT_82");
        }
        if (rule83Priority(retentionRule)) {
            problems.add("RETENT_83");
        }
        if (rule84FeeAmount(retentionRule)) {
            problems.add("RETENT_84");
        }
        if (rule85LimitAmount(retentionRule)) {
            problems.add("RETENT_85");
        }
        if (rule86RatePercent(retentionRule)) {
            problems.add("RETENT_86");
        }
        if (rule87Attempts(retentionRule)) {
            problems.add("RETENT_87");
        }
        if (rule88Term(retentionRule)) {
            problems.add("RETENT_88");
        }
        if (rule89Score(retentionRule)) {
            problems.add("RETENT_89");
        }
        if (rule90Amount(retentionRule)) {
            problems.add("RETENT_90");
        }
        if (rule91Priority(retentionRule)) {
            problems.add("RETENT_91");
        }
        if (rule92FeeAmount(retentionRule)) {
            problems.add("RETENT_92");
        }
        if (rule93LimitAmount(retentionRule)) {
            problems.add("RETENT_93");
        }
        if (rule94RatePercent(retentionRule)) {
            problems.add("RETENT_94");
        }
        if (rule95Attempts(retentionRule)) {
            problems.add("RETENT_95");
        }
        if (rule96Term(retentionRule)) {
            problems.add("RETENT_96");
        }
        if (rule97Score(retentionRule)) {
            problems.add("RETENT_97");
        }
        return problems;
    }

    /** RETENT_01: score < 4. */
    boolean rule1Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 4;
    }

    /** RETENT_02: amount < 5000. */
    boolean rule2Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RETENT_03: priority >= 28. */
    boolean rule3Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 28;
    }

    /** RETENT_04: feeAmount >= 10000. */
    boolean rule4FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RETENT_05: limitAmount > 10000. */
    boolean rule5LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RETENT_06: ratePercent >= 8.47. */
    boolean rule6RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("8.47")) >= 0;
    }

    /** RETENT_07: attempts >= 31. */
    boolean rule7Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 31;
    }

    /** RETENT_08: term < 9. */
    boolean rule8Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 9;
    }

    /** RETENT_09: score > 12. */
    boolean rule9Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 12;
    }

    /** RETENT_10: amount > 5000. */
    boolean rule10Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RETENT_11: priority >= 28. */
    boolean rule11Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 28;
    }

    /** RETENT_12: feeAmount > 500. */
    boolean rule12FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RETENT_13: limitAmount >= 2500. */
    boolean rule13LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RETENT_14: ratePercent >= 23.04. */
    boolean rule14RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("23.04")) >= 0;
    }

    /** RETENT_15: attempts < 28. */
    boolean rule15Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 28;
    }

    /** RETENT_16: term > 14. */
    boolean rule16Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 14;
    }

    /** RETENT_17: score < 19. */
    boolean rule17Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 19;
    }

    /** RETENT_18: amount < 2500. */
    boolean rule18Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RETENT_19: priority >= 9. */
    boolean rule19Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 9;
    }

    /** RETENT_20: feeAmount >= 250. */
    boolean rule20FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RETENT_21: limitAmount < 1000. */
    boolean rule21LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RETENT_22: ratePercent > 5.16. */
    boolean rule22RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("5.16")) > 0;
    }

    /** RETENT_23: attempts < 20. */
    boolean rule23Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 20;
    }

    /** RETENT_24: term < 40. */
    boolean rule24Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 40;
    }

    /** RETENT_25: score > 30. */
    boolean rule25Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 30;
    }

    /** RETENT_26: amount >= 250. */
    boolean rule26Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RETENT_27: priority > 14. */
    boolean rule27Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 14;
    }

    /** RETENT_28: feeAmount < 1000. */
    boolean rule28FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RETENT_29: limitAmount >= 500. */
    boolean rule29LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RETENT_30: ratePercent > 27.23. */
    boolean rule30RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("27.23")) > 0;
    }

    /** RETENT_31: attempts > 31. */
    boolean rule31Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 31;
    }

    /** RETENT_32: term >= 21. */
    boolean rule32Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 21;
    }

    /** RETENT_33: score >= 2. */
    boolean rule33Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 2;
    }

    /** RETENT_34: amount >= 2500. */
    boolean rule34Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RETENT_35: priority < 11. */
    boolean rule35Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 11;
    }

    /** RETENT_36: feeAmount >= 2500. */
    boolean rule36FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RETENT_37: limitAmount >= 500. */
    boolean rule37LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RETENT_38: ratePercent >= 3.65. */
    boolean rule38RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("3.65")) >= 0;
    }

    /** RETENT_39: attempts < 22. */
    boolean rule39Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 22;
    }

    /** RETENT_40: term < 29. */
    boolean rule40Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 29;
    }

    /** RETENT_41: score < 21. */
    boolean rule41Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 21;
    }

    /** RETENT_42: amount >= 10000. */
    boolean rule42Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RETENT_43: priority >= 12. */
    boolean rule43Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 12;
    }

    /** RETENT_44: feeAmount > 2500. */
    boolean rule44FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RETENT_45: limitAmount > 1000. */
    boolean rule45LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RETENT_46: ratePercent < 24.64. */
    boolean rule46RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("24.64")) < 0;
    }

    /** RETENT_47: attempts >= 9. */
    boolean rule47Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 9;
    }

    /** RETENT_48: term >= 31. */
    boolean rule48Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 31;
    }

    /** RETENT_49: score > 19. */
    boolean rule49Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 19;
    }

    /** RETENT_50: amount >= 25000. */
    boolean rule50Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RETENT_51: priority < 34. */
    boolean rule51Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 34;
    }

    /** RETENT_52: feeAmount >= 500. */
    boolean rule52FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RETENT_53: limitAmount < 25000. */
    boolean rule53LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RETENT_54: ratePercent >= 22.34. */
    boolean rule54RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("22.34")) >= 0;
    }

    /** RETENT_55: attempts >= 24. */
    boolean rule55Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 24;
    }

    /** RETENT_56: term > 21. */
    boolean rule56Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 21;
    }

    /** RETENT_57: score < 13. */
    boolean rule57Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 13;
    }

    /** RETENT_58: amount >= 2500. */
    boolean rule58Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RETENT_59: priority > 11. */
    boolean rule59Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 11;
    }

    /** RETENT_60: feeAmount < 2500. */
    boolean rule60FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RETENT_61: limitAmount > 1000. */
    boolean rule61LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RETENT_62: ratePercent < 24.33. */
    boolean rule62RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("24.33")) < 0;
    }

    /** RETENT_63: attempts > 40. */
    boolean rule63Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 40;
    }

    /** RETENT_64: term >= 15. */
    boolean rule64Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 15;
    }

    /** RETENT_65: score > 32. */
    boolean rule65Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 32;
    }

    /** RETENT_66: amount >= 500. */
    boolean rule66Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RETENT_67: priority > 20. */
    boolean rule67Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 20;
    }

    /** RETENT_68: feeAmount > 25000. */
    boolean rule68FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RETENT_69: limitAmount > 10000. */
    boolean rule69LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RETENT_70: ratePercent > 28.4. */
    boolean rule70RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("28.4")) > 0;
    }

    /** RETENT_71: attempts < 38. */
    boolean rule71Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 38;
    }

    /** RETENT_72: term < 23. */
    boolean rule72Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 23;
    }

    /** RETENT_73: score < 37. */
    boolean rule73Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 37;
    }

    /** RETENT_74: amount >= 2500. */
    boolean rule74Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RETENT_75: priority < 21. */
    boolean rule75Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 21;
    }

    /** RETENT_76: feeAmount >= 25000. */
    boolean rule76FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RETENT_77: limitAmount < 250. */
    boolean rule77LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RETENT_78: ratePercent < 19.41. */
    boolean rule78RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("19.41")) < 0;
    }

    /** RETENT_79: attempts >= 12. */
    boolean rule79Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 12;
    }

    /** RETENT_80: term > 31. */
    boolean rule80Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 31;
    }

    /** RETENT_81: score >= 27. */
    boolean rule81Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 27;
    }

    /** RETENT_82: amount < 1000. */
    boolean rule82Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RETENT_83: priority < 14. */
    boolean rule83Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 14;
    }

    /** RETENT_84: feeAmount > 500. */
    boolean rule84FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RETENT_85: limitAmount >= 25000. */
    boolean rule85LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RETENT_86: ratePercent > 21.42. */
    boolean rule86RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("21.42")) > 0;
    }

    /** RETENT_87: attempts > 3. */
    boolean rule87Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 3;
    }

    /** RETENT_88: term < 28. */
    boolean rule88Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 28;
    }

    /** RETENT_89: score < 9. */
    boolean rule89Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 9;
    }

    /** RETENT_90: amount > 25000. */
    boolean rule90Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RETENT_91: priority >= 38. */
    boolean rule91Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 38;
    }

    /** RETENT_92: feeAmount > 250. */
    boolean rule92FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RETENT_93: limitAmount > 1000. */
    boolean rule93LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RETENT_94: ratePercent < 2.92. */
    boolean rule94RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("2.92")) < 0;
    }

    /** RETENT_95: attempts > 9. */
    boolean rule95Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 9;
    }

    /** RETENT_96: term > 40. */
    boolean rule96Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 40;
    }

    /** RETENT_97: score >= 26. */
    boolean rule97Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 26;
    }
}

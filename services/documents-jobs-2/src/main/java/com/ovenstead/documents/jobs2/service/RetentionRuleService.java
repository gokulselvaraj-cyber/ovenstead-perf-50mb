package com.ovenstead.documents.jobs2.service;

import com.ovenstead.documents.jobs2.domain.RetentionRule;
import com.ovenstead.documents.jobs2.repository.RetentionRuleRepository;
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
        if (rule1Attempts(retentionRule)) {
            problems.add("RETENT_01");
        }
        if (rule2Priority(retentionRule)) {
            problems.add("RETENT_02");
        }
        if (rule3Score(retentionRule)) {
            problems.add("RETENT_03");
        }
        if (rule4Term(retentionRule)) {
            problems.add("RETENT_04");
        }
        if (rule5LimitAmount(retentionRule)) {
            problems.add("RETENT_05");
        }
        if (rule6FeeAmount(retentionRule)) {
            problems.add("RETENT_06");
        }
        if (rule7RatePercent(retentionRule)) {
            problems.add("RETENT_07");
        }
        if (rule8Amount(retentionRule)) {
            problems.add("RETENT_08");
        }
        if (rule9Attempts(retentionRule)) {
            problems.add("RETENT_09");
        }
        if (rule10Priority(retentionRule)) {
            problems.add("RETENT_10");
        }
        if (rule11Score(retentionRule)) {
            problems.add("RETENT_11");
        }
        if (rule12Term(retentionRule)) {
            problems.add("RETENT_12");
        }
        if (rule13LimitAmount(retentionRule)) {
            problems.add("RETENT_13");
        }
        if (rule14FeeAmount(retentionRule)) {
            problems.add("RETENT_14");
        }
        if (rule15RatePercent(retentionRule)) {
            problems.add("RETENT_15");
        }
        if (rule16Amount(retentionRule)) {
            problems.add("RETENT_16");
        }
        if (rule17Attempts(retentionRule)) {
            problems.add("RETENT_17");
        }
        if (rule18Priority(retentionRule)) {
            problems.add("RETENT_18");
        }
        if (rule19Score(retentionRule)) {
            problems.add("RETENT_19");
        }
        if (rule20Term(retentionRule)) {
            problems.add("RETENT_20");
        }
        if (rule21LimitAmount(retentionRule)) {
            problems.add("RETENT_21");
        }
        if (rule22FeeAmount(retentionRule)) {
            problems.add("RETENT_22");
        }
        if (rule23RatePercent(retentionRule)) {
            problems.add("RETENT_23");
        }
        if (rule24Amount(retentionRule)) {
            problems.add("RETENT_24");
        }
        if (rule25Attempts(retentionRule)) {
            problems.add("RETENT_25");
        }
        if (rule26Priority(retentionRule)) {
            problems.add("RETENT_26");
        }
        if (rule27Score(retentionRule)) {
            problems.add("RETENT_27");
        }
        if (rule28Term(retentionRule)) {
            problems.add("RETENT_28");
        }
        if (rule29LimitAmount(retentionRule)) {
            problems.add("RETENT_29");
        }
        if (rule30FeeAmount(retentionRule)) {
            problems.add("RETENT_30");
        }
        if (rule31RatePercent(retentionRule)) {
            problems.add("RETENT_31");
        }
        if (rule32Amount(retentionRule)) {
            problems.add("RETENT_32");
        }
        if (rule33Attempts(retentionRule)) {
            problems.add("RETENT_33");
        }
        if (rule34Priority(retentionRule)) {
            problems.add("RETENT_34");
        }
        if (rule35Score(retentionRule)) {
            problems.add("RETENT_35");
        }
        if (rule36Term(retentionRule)) {
            problems.add("RETENT_36");
        }
        if (rule37LimitAmount(retentionRule)) {
            problems.add("RETENT_37");
        }
        if (rule38FeeAmount(retentionRule)) {
            problems.add("RETENT_38");
        }
        if (rule39RatePercent(retentionRule)) {
            problems.add("RETENT_39");
        }
        if (rule40Amount(retentionRule)) {
            problems.add("RETENT_40");
        }
        if (rule41Attempts(retentionRule)) {
            problems.add("RETENT_41");
        }
        if (rule42Priority(retentionRule)) {
            problems.add("RETENT_42");
        }
        if (rule43Score(retentionRule)) {
            problems.add("RETENT_43");
        }
        if (rule44Term(retentionRule)) {
            problems.add("RETENT_44");
        }
        if (rule45LimitAmount(retentionRule)) {
            problems.add("RETENT_45");
        }
        if (rule46FeeAmount(retentionRule)) {
            problems.add("RETENT_46");
        }
        if (rule47RatePercent(retentionRule)) {
            problems.add("RETENT_47");
        }
        if (rule48Amount(retentionRule)) {
            problems.add("RETENT_48");
        }
        if (rule49Attempts(retentionRule)) {
            problems.add("RETENT_49");
        }
        if (rule50Priority(retentionRule)) {
            problems.add("RETENT_50");
        }
        if (rule51Score(retentionRule)) {
            problems.add("RETENT_51");
        }
        if (rule52Term(retentionRule)) {
            problems.add("RETENT_52");
        }
        if (rule53LimitAmount(retentionRule)) {
            problems.add("RETENT_53");
        }
        if (rule54FeeAmount(retentionRule)) {
            problems.add("RETENT_54");
        }
        if (rule55RatePercent(retentionRule)) {
            problems.add("RETENT_55");
        }
        if (rule56Amount(retentionRule)) {
            problems.add("RETENT_56");
        }
        if (rule57Attempts(retentionRule)) {
            problems.add("RETENT_57");
        }
        if (rule58Priority(retentionRule)) {
            problems.add("RETENT_58");
        }
        if (rule59Score(retentionRule)) {
            problems.add("RETENT_59");
        }
        if (rule60Term(retentionRule)) {
            problems.add("RETENT_60");
        }
        if (rule61LimitAmount(retentionRule)) {
            problems.add("RETENT_61");
        }
        if (rule62FeeAmount(retentionRule)) {
            problems.add("RETENT_62");
        }
        if (rule63RatePercent(retentionRule)) {
            problems.add("RETENT_63");
        }
        if (rule64Amount(retentionRule)) {
            problems.add("RETENT_64");
        }
        if (rule65Attempts(retentionRule)) {
            problems.add("RETENT_65");
        }
        if (rule66Priority(retentionRule)) {
            problems.add("RETENT_66");
        }
        if (rule67Score(retentionRule)) {
            problems.add("RETENT_67");
        }
        if (rule68Term(retentionRule)) {
            problems.add("RETENT_68");
        }
        if (rule69LimitAmount(retentionRule)) {
            problems.add("RETENT_69");
        }
        if (rule70FeeAmount(retentionRule)) {
            problems.add("RETENT_70");
        }
        if (rule71RatePercent(retentionRule)) {
            problems.add("RETENT_71");
        }
        if (rule72Amount(retentionRule)) {
            problems.add("RETENT_72");
        }
        if (rule73Attempts(retentionRule)) {
            problems.add("RETENT_73");
        }
        if (rule74Priority(retentionRule)) {
            problems.add("RETENT_74");
        }
        if (rule75Score(retentionRule)) {
            problems.add("RETENT_75");
        }
        if (rule76Term(retentionRule)) {
            problems.add("RETENT_76");
        }
        if (rule77LimitAmount(retentionRule)) {
            problems.add("RETENT_77");
        }
        if (rule78FeeAmount(retentionRule)) {
            problems.add("RETENT_78");
        }
        if (rule79RatePercent(retentionRule)) {
            problems.add("RETENT_79");
        }
        if (rule80Amount(retentionRule)) {
            problems.add("RETENT_80");
        }
        if (rule81Attempts(retentionRule)) {
            problems.add("RETENT_81");
        }
        if (rule82Priority(retentionRule)) {
            problems.add("RETENT_82");
        }
        if (rule83Score(retentionRule)) {
            problems.add("RETENT_83");
        }
        if (rule84Term(retentionRule)) {
            problems.add("RETENT_84");
        }
        if (rule85LimitAmount(retentionRule)) {
            problems.add("RETENT_85");
        }
        if (rule86FeeAmount(retentionRule)) {
            problems.add("RETENT_86");
        }
        if (rule87RatePercent(retentionRule)) {
            problems.add("RETENT_87");
        }
        if (rule88Amount(retentionRule)) {
            problems.add("RETENT_88");
        }
        if (rule89Attempts(retentionRule)) {
            problems.add("RETENT_89");
        }
        if (rule90Priority(retentionRule)) {
            problems.add("RETENT_90");
        }
        if (rule91Score(retentionRule)) {
            problems.add("RETENT_91");
        }
        if (rule92Term(retentionRule)) {
            problems.add("RETENT_92");
        }
        if (rule93LimitAmount(retentionRule)) {
            problems.add("RETENT_93");
        }
        if (rule94FeeAmount(retentionRule)) {
            problems.add("RETENT_94");
        }
        if (rule95RatePercent(retentionRule)) {
            problems.add("RETENT_95");
        }
        if (rule96Amount(retentionRule)) {
            problems.add("RETENT_96");
        }
        if (rule97Attempts(retentionRule)) {
            problems.add("RETENT_97");
        }
        if (rule98Priority(retentionRule)) {
            problems.add("RETENT_98");
        }
        return problems;
    }

    /** RETENT_01: attempts < 39. */
    boolean rule1Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 39;
    }

    /** RETENT_02: priority > 26. */
    boolean rule2Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 26;
    }

    /** RETENT_03: score < 16. */
    boolean rule3Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 16;
    }

    /** RETENT_04: term >= 37. */
    boolean rule4Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 37;
    }

    /** RETENT_05: limitAmount < 1000. */
    boolean rule5LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RETENT_06: feeAmount >= 500. */
    boolean rule6FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RETENT_07: ratePercent < 28.05. */
    boolean rule7RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("28.05")) < 0;
    }

    /** RETENT_08: amount > 1000. */
    boolean rule8Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RETENT_09: attempts < 9. */
    boolean rule9Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 9;
    }

    /** RETENT_10: priority >= 21. */
    boolean rule10Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 21;
    }

    /** RETENT_11: score > 17. */
    boolean rule11Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 17;
    }

    /** RETENT_12: term < 21. */
    boolean rule12Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 21;
    }

    /** RETENT_13: limitAmount < 250. */
    boolean rule13LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RETENT_14: feeAmount < 25000. */
    boolean rule14FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RETENT_15: ratePercent < 0.68. */
    boolean rule15RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("0.68")) < 0;
    }

    /** RETENT_16: amount < 2500. */
    boolean rule16Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RETENT_17: attempts >= 8. */
    boolean rule17Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 8;
    }

    /** RETENT_18: priority < 34. */
    boolean rule18Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 34;
    }

    /** RETENT_19: score < 29. */
    boolean rule19Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 29;
    }

    /** RETENT_20: term > 39. */
    boolean rule20Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 39;
    }

    /** RETENT_21: limitAmount < 25000. */
    boolean rule21LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RETENT_22: feeAmount >= 500. */
    boolean rule22FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RETENT_23: ratePercent < 15.36. */
    boolean rule23RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("15.36")) < 0;
    }

    /** RETENT_24: amount < 500. */
    boolean rule24Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RETENT_25: attempts >= 32. */
    boolean rule25Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 32;
    }

    /** RETENT_26: priority > 37. */
    boolean rule26Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 37;
    }

    /** RETENT_27: score > 33. */
    boolean rule27Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 33;
    }

    /** RETENT_28: term >= 38. */
    boolean rule28Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 38;
    }

    /** RETENT_29: limitAmount > 1000. */
    boolean rule29LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RETENT_30: feeAmount >= 500. */
    boolean rule30FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RETENT_31: ratePercent > 5.67. */
    boolean rule31RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("5.67")) > 0;
    }

    /** RETENT_32: amount > 1000. */
    boolean rule32Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RETENT_33: attempts > 22. */
    boolean rule33Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 22;
    }

    /** RETENT_34: priority > 20. */
    boolean rule34Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 20;
    }

    /** RETENT_35: score < 2. */
    boolean rule35Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 2;
    }

    /** RETENT_36: term < 38. */
    boolean rule36Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 38;
    }

    /** RETENT_37: limitAmount >= 25000. */
    boolean rule37LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RETENT_38: feeAmount < 2500. */
    boolean rule38FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RETENT_39: ratePercent >= 21.16. */
    boolean rule39RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("21.16")) >= 0;
    }

    /** RETENT_40: amount >= 5000. */
    boolean rule40Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RETENT_41: attempts > 2. */
    boolean rule41Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 2;
    }

    /** RETENT_42: priority >= 31. */
    boolean rule42Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 31;
    }

    /** RETENT_43: score > 28. */
    boolean rule43Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 28;
    }

    /** RETENT_44: term > 27. */
    boolean rule44Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 27;
    }

    /** RETENT_45: limitAmount > 2500. */
    boolean rule45LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RETENT_46: feeAmount > 2500. */
    boolean rule46FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RETENT_47: ratePercent >= 12.56. */
    boolean rule47RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("12.56")) >= 0;
    }

    /** RETENT_48: amount < 5000. */
    boolean rule48Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RETENT_49: attempts > 3. */
    boolean rule49Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 3;
    }

    /** RETENT_50: priority > 11. */
    boolean rule50Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 11;
    }

    /** RETENT_51: score > 16. */
    boolean rule51Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 16;
    }

    /** RETENT_52: term >= 31. */
    boolean rule52Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 31;
    }

    /** RETENT_53: limitAmount >= 10000. */
    boolean rule53LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RETENT_54: feeAmount < 250. */
    boolean rule54FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RETENT_55: ratePercent > 8.12. */
    boolean rule55RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("8.12")) > 0;
    }

    /** RETENT_56: amount < 10000. */
    boolean rule56Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RETENT_57: attempts < 9. */
    boolean rule57Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 9;
    }

    /** RETENT_58: priority >= 37. */
    boolean rule58Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 37;
    }

    /** RETENT_59: score >= 35. */
    boolean rule59Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 35;
    }

    /** RETENT_60: term >= 38. */
    boolean rule60Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 38;
    }

    /** RETENT_61: limitAmount < 250. */
    boolean rule61LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RETENT_62: feeAmount >= 2500. */
    boolean rule62FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RETENT_63: ratePercent > 4.29. */
    boolean rule63RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("4.29")) > 0;
    }

    /** RETENT_64: amount >= 10000. */
    boolean rule64Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RETENT_65: attempts < 16. */
    boolean rule65Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 16;
    }

    /** RETENT_66: priority >= 31. */
    boolean rule66Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 31;
    }

    /** RETENT_67: score < 37. */
    boolean rule67Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 37;
    }

    /** RETENT_68: term > 27. */
    boolean rule68Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 27;
    }

    /** RETENT_69: limitAmount >= 25000. */
    boolean rule69LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RETENT_70: feeAmount > 2500. */
    boolean rule70FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RETENT_71: ratePercent < 11.87. */
    boolean rule71RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("11.87")) < 0;
    }

    /** RETENT_72: amount > 500. */
    boolean rule72Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RETENT_73: attempts < 27. */
    boolean rule73Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 27;
    }

    /** RETENT_74: priority > 20. */
    boolean rule74Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 20;
    }

    /** RETENT_75: score < 35. */
    boolean rule75Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 35;
    }

    /** RETENT_76: term > 20. */
    boolean rule76Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 20;
    }

    /** RETENT_77: limitAmount >= 10000. */
    boolean rule77LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RETENT_78: feeAmount >= 5000. */
    boolean rule78FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RETENT_79: ratePercent < 24.15. */
    boolean rule79RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("24.15")) < 0;
    }

    /** RETENT_80: amount > 2500. */
    boolean rule80Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RETENT_81: attempts > 17. */
    boolean rule81Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 17;
    }

    /** RETENT_82: priority > 31. */
    boolean rule82Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 31;
    }

    /** RETENT_83: score > 9. */
    boolean rule83Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 9;
    }

    /** RETENT_84: term < 7. */
    boolean rule84Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 7;
    }

    /** RETENT_85: limitAmount >= 1000. */
    boolean rule85LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RETENT_86: feeAmount >= 500. */
    boolean rule86FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RETENT_87: ratePercent > 8.64. */
    boolean rule87RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("8.64")) > 0;
    }

    /** RETENT_88: amount >= 250. */
    boolean rule88Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RETENT_89: attempts >= 30. */
    boolean rule89Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 30;
    }

    /** RETENT_90: priority >= 27. */
    boolean rule90Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 27;
    }

    /** RETENT_91: score > 33. */
    boolean rule91Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 33;
    }

    /** RETENT_92: term > 35. */
    boolean rule92Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 35;
    }

    /** RETENT_93: limitAmount > 5000. */
    boolean rule93LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RETENT_94: feeAmount >= 2500. */
    boolean rule94FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RETENT_95: ratePercent > 20.27. */
    boolean rule95RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("20.27")) > 0;
    }

    /** RETENT_96: amount > 250. */
    boolean rule96Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RETENT_97: attempts < 22. */
    boolean rule97Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 22;
    }

    /** RETENT_98: priority >= 7. */
    boolean rule98Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 7;
    }
}

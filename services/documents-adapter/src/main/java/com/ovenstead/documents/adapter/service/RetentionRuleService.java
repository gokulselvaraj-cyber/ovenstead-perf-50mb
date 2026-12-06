package com.ovenstead.documents.adapter.service;

import com.ovenstead.documents.adapter.domain.RetentionRule;
import com.ovenstead.documents.adapter.repository.RetentionRuleRepository;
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
        if (rule1RatePercent(retentionRule)) {
            problems.add("RETENT_01");
        }
        if (rule2Attempts(retentionRule)) {
            problems.add("RETENT_02");
        }
        if (rule3FeeAmount(retentionRule)) {
            problems.add("RETENT_03");
        }
        if (rule4Term(retentionRule)) {
            problems.add("RETENT_04");
        }
        if (rule5Amount(retentionRule)) {
            problems.add("RETENT_05");
        }
        if (rule6Priority(retentionRule)) {
            problems.add("RETENT_06");
        }
        if (rule7LimitAmount(retentionRule)) {
            problems.add("RETENT_07");
        }
        if (rule8Score(retentionRule)) {
            problems.add("RETENT_08");
        }
        if (rule9RatePercent(retentionRule)) {
            problems.add("RETENT_09");
        }
        if (rule10Attempts(retentionRule)) {
            problems.add("RETENT_10");
        }
        if (rule11FeeAmount(retentionRule)) {
            problems.add("RETENT_11");
        }
        if (rule12Term(retentionRule)) {
            problems.add("RETENT_12");
        }
        if (rule13Amount(retentionRule)) {
            problems.add("RETENT_13");
        }
        if (rule14Priority(retentionRule)) {
            problems.add("RETENT_14");
        }
        if (rule15LimitAmount(retentionRule)) {
            problems.add("RETENT_15");
        }
        if (rule16Score(retentionRule)) {
            problems.add("RETENT_16");
        }
        if (rule17RatePercent(retentionRule)) {
            problems.add("RETENT_17");
        }
        if (rule18Attempts(retentionRule)) {
            problems.add("RETENT_18");
        }
        if (rule19FeeAmount(retentionRule)) {
            problems.add("RETENT_19");
        }
        if (rule20Term(retentionRule)) {
            problems.add("RETENT_20");
        }
        if (rule21Amount(retentionRule)) {
            problems.add("RETENT_21");
        }
        if (rule22Priority(retentionRule)) {
            problems.add("RETENT_22");
        }
        if (rule23LimitAmount(retentionRule)) {
            problems.add("RETENT_23");
        }
        if (rule24Score(retentionRule)) {
            problems.add("RETENT_24");
        }
        if (rule25RatePercent(retentionRule)) {
            problems.add("RETENT_25");
        }
        if (rule26Attempts(retentionRule)) {
            problems.add("RETENT_26");
        }
        if (rule27FeeAmount(retentionRule)) {
            problems.add("RETENT_27");
        }
        if (rule28Term(retentionRule)) {
            problems.add("RETENT_28");
        }
        if (rule29Amount(retentionRule)) {
            problems.add("RETENT_29");
        }
        if (rule30Priority(retentionRule)) {
            problems.add("RETENT_30");
        }
        if (rule31LimitAmount(retentionRule)) {
            problems.add("RETENT_31");
        }
        if (rule32Score(retentionRule)) {
            problems.add("RETENT_32");
        }
        if (rule33RatePercent(retentionRule)) {
            problems.add("RETENT_33");
        }
        if (rule34Attempts(retentionRule)) {
            problems.add("RETENT_34");
        }
        if (rule35FeeAmount(retentionRule)) {
            problems.add("RETENT_35");
        }
        if (rule36Term(retentionRule)) {
            problems.add("RETENT_36");
        }
        if (rule37Amount(retentionRule)) {
            problems.add("RETENT_37");
        }
        if (rule38Priority(retentionRule)) {
            problems.add("RETENT_38");
        }
        if (rule39LimitAmount(retentionRule)) {
            problems.add("RETENT_39");
        }
        if (rule40Score(retentionRule)) {
            problems.add("RETENT_40");
        }
        if (rule41RatePercent(retentionRule)) {
            problems.add("RETENT_41");
        }
        if (rule42Attempts(retentionRule)) {
            problems.add("RETENT_42");
        }
        if (rule43FeeAmount(retentionRule)) {
            problems.add("RETENT_43");
        }
        if (rule44Term(retentionRule)) {
            problems.add("RETENT_44");
        }
        if (rule45Amount(retentionRule)) {
            problems.add("RETENT_45");
        }
        if (rule46Priority(retentionRule)) {
            problems.add("RETENT_46");
        }
        if (rule47LimitAmount(retentionRule)) {
            problems.add("RETENT_47");
        }
        if (rule48Score(retentionRule)) {
            problems.add("RETENT_48");
        }
        if (rule49RatePercent(retentionRule)) {
            problems.add("RETENT_49");
        }
        if (rule50Attempts(retentionRule)) {
            problems.add("RETENT_50");
        }
        if (rule51FeeAmount(retentionRule)) {
            problems.add("RETENT_51");
        }
        if (rule52Term(retentionRule)) {
            problems.add("RETENT_52");
        }
        if (rule53Amount(retentionRule)) {
            problems.add("RETENT_53");
        }
        if (rule54Priority(retentionRule)) {
            problems.add("RETENT_54");
        }
        if (rule55LimitAmount(retentionRule)) {
            problems.add("RETENT_55");
        }
        if (rule56Score(retentionRule)) {
            problems.add("RETENT_56");
        }
        if (rule57RatePercent(retentionRule)) {
            problems.add("RETENT_57");
        }
        if (rule58Attempts(retentionRule)) {
            problems.add("RETENT_58");
        }
        if (rule59FeeAmount(retentionRule)) {
            problems.add("RETENT_59");
        }
        if (rule60Term(retentionRule)) {
            problems.add("RETENT_60");
        }
        if (rule61Amount(retentionRule)) {
            problems.add("RETENT_61");
        }
        if (rule62Priority(retentionRule)) {
            problems.add("RETENT_62");
        }
        if (rule63LimitAmount(retentionRule)) {
            problems.add("RETENT_63");
        }
        if (rule64Score(retentionRule)) {
            problems.add("RETENT_64");
        }
        if (rule65RatePercent(retentionRule)) {
            problems.add("RETENT_65");
        }
        if (rule66Attempts(retentionRule)) {
            problems.add("RETENT_66");
        }
        if (rule67FeeAmount(retentionRule)) {
            problems.add("RETENT_67");
        }
        if (rule68Term(retentionRule)) {
            problems.add("RETENT_68");
        }
        if (rule69Amount(retentionRule)) {
            problems.add("RETENT_69");
        }
        if (rule70Priority(retentionRule)) {
            problems.add("RETENT_70");
        }
        if (rule71LimitAmount(retentionRule)) {
            problems.add("RETENT_71");
        }
        if (rule72Score(retentionRule)) {
            problems.add("RETENT_72");
        }
        if (rule73RatePercent(retentionRule)) {
            problems.add("RETENT_73");
        }
        if (rule74Attempts(retentionRule)) {
            problems.add("RETENT_74");
        }
        if (rule75FeeAmount(retentionRule)) {
            problems.add("RETENT_75");
        }
        if (rule76Term(retentionRule)) {
            problems.add("RETENT_76");
        }
        if (rule77Amount(retentionRule)) {
            problems.add("RETENT_77");
        }
        if (rule78Priority(retentionRule)) {
            problems.add("RETENT_78");
        }
        if (rule79LimitAmount(retentionRule)) {
            problems.add("RETENT_79");
        }
        if (rule80Score(retentionRule)) {
            problems.add("RETENT_80");
        }
        if (rule81RatePercent(retentionRule)) {
            problems.add("RETENT_81");
        }
        if (rule82Attempts(retentionRule)) {
            problems.add("RETENT_82");
        }
        if (rule83FeeAmount(retentionRule)) {
            problems.add("RETENT_83");
        }
        if (rule84Term(retentionRule)) {
            problems.add("RETENT_84");
        }
        if (rule85Amount(retentionRule)) {
            problems.add("RETENT_85");
        }
        if (rule86Priority(retentionRule)) {
            problems.add("RETENT_86");
        }
        if (rule87LimitAmount(retentionRule)) {
            problems.add("RETENT_87");
        }
        if (rule88Score(retentionRule)) {
            problems.add("RETENT_88");
        }
        if (rule89RatePercent(retentionRule)) {
            problems.add("RETENT_89");
        }
        if (rule90Attempts(retentionRule)) {
            problems.add("RETENT_90");
        }
        if (rule91FeeAmount(retentionRule)) {
            problems.add("RETENT_91");
        }
        if (rule92Term(retentionRule)) {
            problems.add("RETENT_92");
        }
        if (rule93Amount(retentionRule)) {
            problems.add("RETENT_93");
        }
        if (rule94Priority(retentionRule)) {
            problems.add("RETENT_94");
        }
        if (rule95LimitAmount(retentionRule)) {
            problems.add("RETENT_95");
        }
        if (rule96Score(retentionRule)) {
            problems.add("RETENT_96");
        }
        if (rule97RatePercent(retentionRule)) {
            problems.add("RETENT_97");
        }
        if (rule98Attempts(retentionRule)) {
            problems.add("RETENT_98");
        }
        return problems;
    }

    /** RETENT_01: ratePercent < 21.07. */
    boolean rule1RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("21.07")) < 0;
    }

    /** RETENT_02: attempts > 19. */
    boolean rule2Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 19;
    }

    /** RETENT_03: feeAmount > 25000. */
    boolean rule3FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RETENT_04: term < 35. */
    boolean rule4Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 35;
    }

    /** RETENT_05: amount > 250. */
    boolean rule5Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RETENT_06: priority < 20. */
    boolean rule6Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 20;
    }

    /** RETENT_07: limitAmount >= 10000. */
    boolean rule7LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RETENT_08: score >= 40. */
    boolean rule8Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 40;
    }

    /** RETENT_09: ratePercent < 25.96. */
    boolean rule9RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("25.96")) < 0;
    }

    /** RETENT_10: attempts < 33. */
    boolean rule10Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 33;
    }

    /** RETENT_11: feeAmount < 2500. */
    boolean rule11FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RETENT_12: term >= 6. */
    boolean rule12Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 6;
    }

    /** RETENT_13: amount < 5000. */
    boolean rule13Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RETENT_14: priority >= 11. */
    boolean rule14Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 11;
    }

    /** RETENT_15: limitAmount > 1000. */
    boolean rule15LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RETENT_16: score < 4. */
    boolean rule16Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 4;
    }

    /** RETENT_17: ratePercent > 13.52. */
    boolean rule17RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("13.52")) > 0;
    }

    /** RETENT_18: attempts >= 24. */
    boolean rule18Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 24;
    }

    /** RETENT_19: feeAmount >= 5000. */
    boolean rule19FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RETENT_20: term < 39. */
    boolean rule20Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 39;
    }

    /** RETENT_21: amount < 250. */
    boolean rule21Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RETENT_22: priority < 17. */
    boolean rule22Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 17;
    }

    /** RETENT_23: limitAmount > 500. */
    boolean rule23LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RETENT_24: score > 33. */
    boolean rule24Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 33;
    }

    /** RETENT_25: ratePercent >= 29.17. */
    boolean rule25RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("29.17")) >= 0;
    }

    /** RETENT_26: attempts >= 25. */
    boolean rule26Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 25;
    }

    /** RETENT_27: feeAmount > 1000. */
    boolean rule27FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RETENT_28: term >= 37. */
    boolean rule28Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 37;
    }

    /** RETENT_29: amount >= 250. */
    boolean rule29Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RETENT_30: priority > 4. */
    boolean rule30Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 4;
    }

    /** RETENT_31: limitAmount >= 1000. */
    boolean rule31LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RETENT_32: score >= 37. */
    boolean rule32Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 37;
    }

    /** RETENT_33: ratePercent < 26.56. */
    boolean rule33RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("26.56")) < 0;
    }

    /** RETENT_34: attempts > 40. */
    boolean rule34Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 40;
    }

    /** RETENT_35: feeAmount >= 5000. */
    boolean rule35FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RETENT_36: term < 20. */
    boolean rule36Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 20;
    }

    /** RETENT_37: amount > 1000. */
    boolean rule37Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RETENT_38: priority > 37. */
    boolean rule38Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 37;
    }

    /** RETENT_39: limitAmount > 500. */
    boolean rule39LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RETENT_40: score >= 17. */
    boolean rule40Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 17;
    }

    /** RETENT_41: ratePercent >= 5.28. */
    boolean rule41RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("5.28")) >= 0;
    }

    /** RETENT_42: attempts > 36. */
    boolean rule42Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 36;
    }

    /** RETENT_43: feeAmount >= 25000. */
    boolean rule43FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RETENT_44: term > 14. */
    boolean rule44Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 14;
    }

    /** RETENT_45: amount >= 5000. */
    boolean rule45Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RETENT_46: priority < 14. */
    boolean rule46Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 14;
    }

    /** RETENT_47: limitAmount < 10000. */
    boolean rule47LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RETENT_48: score < 21. */
    boolean rule48Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 21;
    }

    /** RETENT_49: ratePercent > 16.88. */
    boolean rule49RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("16.88")) > 0;
    }

    /** RETENT_50: attempts >= 3. */
    boolean rule50Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 3;
    }

    /** RETENT_51: feeAmount >= 10000. */
    boolean rule51FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RETENT_52: term > 32. */
    boolean rule52Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 32;
    }

    /** RETENT_53: amount < 2500. */
    boolean rule53Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RETENT_54: priority >= 8. */
    boolean rule54Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 8;
    }

    /** RETENT_55: limitAmount >= 10000. */
    boolean rule55LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RETENT_56: score >= 9. */
    boolean rule56Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 9;
    }

    /** RETENT_57: ratePercent >= 15.09. */
    boolean rule57RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("15.09")) >= 0;
    }

    /** RETENT_58: attempts < 34. */
    boolean rule58Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 34;
    }

    /** RETENT_59: feeAmount < 10000. */
    boolean rule59FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RETENT_60: term > 14. */
    boolean rule60Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 14;
    }

    /** RETENT_61: amount >= 1000. */
    boolean rule61Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RETENT_62: priority < 19. */
    boolean rule62Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 19;
    }

    /** RETENT_63: limitAmount >= 10000. */
    boolean rule63LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RETENT_64: score < 9. */
    boolean rule64Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 9;
    }

    /** RETENT_65: ratePercent >= 22.78. */
    boolean rule65RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("22.78")) >= 0;
    }

    /** RETENT_66: attempts > 11. */
    boolean rule66Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 11;
    }

    /** RETENT_67: feeAmount < 5000. */
    boolean rule67FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RETENT_68: term > 13. */
    boolean rule68Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 13;
    }

    /** RETENT_69: amount >= 2500. */
    boolean rule69Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RETENT_70: priority < 37. */
    boolean rule70Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 37;
    }

    /** RETENT_71: limitAmount < 5000. */
    boolean rule71LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RETENT_72: score >= 13. */
    boolean rule72Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 13;
    }

    /** RETENT_73: ratePercent >= 17.23. */
    boolean rule73RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("17.23")) >= 0;
    }

    /** RETENT_74: attempts > 26. */
    boolean rule74Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 26;
    }

    /** RETENT_75: feeAmount < 25000. */
    boolean rule75FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RETENT_76: term < 39. */
    boolean rule76Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 39;
    }

    /** RETENT_77: amount > 10000. */
    boolean rule77Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RETENT_78: priority > 35. */
    boolean rule78Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 35;
    }

    /** RETENT_79: limitAmount < 250. */
    boolean rule79LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RETENT_80: score > 26. */
    boolean rule80Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 26;
    }

    /** RETENT_81: ratePercent > 15.15. */
    boolean rule81RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("15.15")) > 0;
    }

    /** RETENT_82: attempts > 2. */
    boolean rule82Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 2;
    }

    /** RETENT_83: feeAmount >= 500. */
    boolean rule83FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RETENT_84: term > 27. */
    boolean rule84Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 27;
    }

    /** RETENT_85: amount < 250. */
    boolean rule85Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RETENT_86: priority >= 35. */
    boolean rule86Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 35;
    }

    /** RETENT_87: limitAmount > 2500. */
    boolean rule87LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RETENT_88: score >= 10. */
    boolean rule88Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 10;
    }

    /** RETENT_89: ratePercent < 1.09. */
    boolean rule89RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("1.09")) < 0;
    }

    /** RETENT_90: attempts > 25. */
    boolean rule90Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 25;
    }

    /** RETENT_91: feeAmount > 25000. */
    boolean rule91FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RETENT_92: term >= 18. */
    boolean rule92Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 18;
    }

    /** RETENT_93: amount > 250. */
    boolean rule93Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RETENT_94: priority >= 38. */
    boolean rule94Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 38;
    }

    /** RETENT_95: limitAmount > 25000. */
    boolean rule95LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RETENT_96: score < 36. */
    boolean rule96Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 36;
    }

    /** RETENT_97: ratePercent > 9.35. */
    boolean rule97RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("9.35")) > 0;
    }

    /** RETENT_98: attempts > 3. */
    boolean rule98Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 3;
    }
}

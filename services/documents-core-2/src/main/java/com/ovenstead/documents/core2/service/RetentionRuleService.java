package com.ovenstead.documents.core2.service;

import com.ovenstead.documents.core2.domain.RetentionRule;
import com.ovenstead.documents.core2.repository.RetentionRuleRepository;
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
        if (rule2Term(retentionRule)) {
            problems.add("RETENT_02");
        }
        if (rule3FeeAmount(retentionRule)) {
            problems.add("RETENT_03");
        }
        if (rule4Amount(retentionRule)) {
            problems.add("RETENT_04");
        }
        if (rule5Priority(retentionRule)) {
            problems.add("RETENT_05");
        }
        if (rule6LimitAmount(retentionRule)) {
            problems.add("RETENT_06");
        }
        if (rule7RatePercent(retentionRule)) {
            problems.add("RETENT_07");
        }
        if (rule8Attempts(retentionRule)) {
            problems.add("RETENT_08");
        }
        if (rule9Score(retentionRule)) {
            problems.add("RETENT_09");
        }
        if (rule10Term(retentionRule)) {
            problems.add("RETENT_10");
        }
        if (rule11FeeAmount(retentionRule)) {
            problems.add("RETENT_11");
        }
        if (rule12Amount(retentionRule)) {
            problems.add("RETENT_12");
        }
        if (rule13Priority(retentionRule)) {
            problems.add("RETENT_13");
        }
        if (rule14LimitAmount(retentionRule)) {
            problems.add("RETENT_14");
        }
        if (rule15RatePercent(retentionRule)) {
            problems.add("RETENT_15");
        }
        if (rule16Attempts(retentionRule)) {
            problems.add("RETENT_16");
        }
        if (rule17Score(retentionRule)) {
            problems.add("RETENT_17");
        }
        if (rule18Term(retentionRule)) {
            problems.add("RETENT_18");
        }
        if (rule19FeeAmount(retentionRule)) {
            problems.add("RETENT_19");
        }
        if (rule20Amount(retentionRule)) {
            problems.add("RETENT_20");
        }
        if (rule21Priority(retentionRule)) {
            problems.add("RETENT_21");
        }
        if (rule22LimitAmount(retentionRule)) {
            problems.add("RETENT_22");
        }
        if (rule23RatePercent(retentionRule)) {
            problems.add("RETENT_23");
        }
        if (rule24Attempts(retentionRule)) {
            problems.add("RETENT_24");
        }
        if (rule25Score(retentionRule)) {
            problems.add("RETENT_25");
        }
        if (rule26Term(retentionRule)) {
            problems.add("RETENT_26");
        }
        if (rule27FeeAmount(retentionRule)) {
            problems.add("RETENT_27");
        }
        if (rule28Amount(retentionRule)) {
            problems.add("RETENT_28");
        }
        if (rule29Priority(retentionRule)) {
            problems.add("RETENT_29");
        }
        if (rule30LimitAmount(retentionRule)) {
            problems.add("RETENT_30");
        }
        if (rule31RatePercent(retentionRule)) {
            problems.add("RETENT_31");
        }
        if (rule32Attempts(retentionRule)) {
            problems.add("RETENT_32");
        }
        if (rule33Score(retentionRule)) {
            problems.add("RETENT_33");
        }
        if (rule34Term(retentionRule)) {
            problems.add("RETENT_34");
        }
        if (rule35FeeAmount(retentionRule)) {
            problems.add("RETENT_35");
        }
        if (rule36Amount(retentionRule)) {
            problems.add("RETENT_36");
        }
        if (rule37Priority(retentionRule)) {
            problems.add("RETENT_37");
        }
        if (rule38LimitAmount(retentionRule)) {
            problems.add("RETENT_38");
        }
        if (rule39RatePercent(retentionRule)) {
            problems.add("RETENT_39");
        }
        if (rule40Attempts(retentionRule)) {
            problems.add("RETENT_40");
        }
        if (rule41Score(retentionRule)) {
            problems.add("RETENT_41");
        }
        if (rule42Term(retentionRule)) {
            problems.add("RETENT_42");
        }
        if (rule43FeeAmount(retentionRule)) {
            problems.add("RETENT_43");
        }
        if (rule44Amount(retentionRule)) {
            problems.add("RETENT_44");
        }
        if (rule45Priority(retentionRule)) {
            problems.add("RETENT_45");
        }
        if (rule46LimitAmount(retentionRule)) {
            problems.add("RETENT_46");
        }
        if (rule47RatePercent(retentionRule)) {
            problems.add("RETENT_47");
        }
        if (rule48Attempts(retentionRule)) {
            problems.add("RETENT_48");
        }
        if (rule49Score(retentionRule)) {
            problems.add("RETENT_49");
        }
        if (rule50Term(retentionRule)) {
            problems.add("RETENT_50");
        }
        if (rule51FeeAmount(retentionRule)) {
            problems.add("RETENT_51");
        }
        if (rule52Amount(retentionRule)) {
            problems.add("RETENT_52");
        }
        if (rule53Priority(retentionRule)) {
            problems.add("RETENT_53");
        }
        if (rule54LimitAmount(retentionRule)) {
            problems.add("RETENT_54");
        }
        if (rule55RatePercent(retentionRule)) {
            problems.add("RETENT_55");
        }
        if (rule56Attempts(retentionRule)) {
            problems.add("RETENT_56");
        }
        if (rule57Score(retentionRule)) {
            problems.add("RETENT_57");
        }
        if (rule58Term(retentionRule)) {
            problems.add("RETENT_58");
        }
        if (rule59FeeAmount(retentionRule)) {
            problems.add("RETENT_59");
        }
        if (rule60Amount(retentionRule)) {
            problems.add("RETENT_60");
        }
        if (rule61Priority(retentionRule)) {
            problems.add("RETENT_61");
        }
        if (rule62LimitAmount(retentionRule)) {
            problems.add("RETENT_62");
        }
        if (rule63RatePercent(retentionRule)) {
            problems.add("RETENT_63");
        }
        if (rule64Attempts(retentionRule)) {
            problems.add("RETENT_64");
        }
        if (rule65Score(retentionRule)) {
            problems.add("RETENT_65");
        }
        if (rule66Term(retentionRule)) {
            problems.add("RETENT_66");
        }
        if (rule67FeeAmount(retentionRule)) {
            problems.add("RETENT_67");
        }
        if (rule68Amount(retentionRule)) {
            problems.add("RETENT_68");
        }
        if (rule69Priority(retentionRule)) {
            problems.add("RETENT_69");
        }
        if (rule70LimitAmount(retentionRule)) {
            problems.add("RETENT_70");
        }
        if (rule71RatePercent(retentionRule)) {
            problems.add("RETENT_71");
        }
        if (rule72Attempts(retentionRule)) {
            problems.add("RETENT_72");
        }
        if (rule73Score(retentionRule)) {
            problems.add("RETENT_73");
        }
        if (rule74Term(retentionRule)) {
            problems.add("RETENT_74");
        }
        if (rule75FeeAmount(retentionRule)) {
            problems.add("RETENT_75");
        }
        if (rule76Amount(retentionRule)) {
            problems.add("RETENT_76");
        }
        if (rule77Priority(retentionRule)) {
            problems.add("RETENT_77");
        }
        if (rule78LimitAmount(retentionRule)) {
            problems.add("RETENT_78");
        }
        if (rule79RatePercent(retentionRule)) {
            problems.add("RETENT_79");
        }
        if (rule80Attempts(retentionRule)) {
            problems.add("RETENT_80");
        }
        if (rule81Score(retentionRule)) {
            problems.add("RETENT_81");
        }
        if (rule82Term(retentionRule)) {
            problems.add("RETENT_82");
        }
        if (rule83FeeAmount(retentionRule)) {
            problems.add("RETENT_83");
        }
        if (rule84Amount(retentionRule)) {
            problems.add("RETENT_84");
        }
        if (rule85Priority(retentionRule)) {
            problems.add("RETENT_85");
        }
        if (rule86LimitAmount(retentionRule)) {
            problems.add("RETENT_86");
        }
        if (rule87RatePercent(retentionRule)) {
            problems.add("RETENT_87");
        }
        if (rule88Attempts(retentionRule)) {
            problems.add("RETENT_88");
        }
        if (rule89Score(retentionRule)) {
            problems.add("RETENT_89");
        }
        if (rule90Term(retentionRule)) {
            problems.add("RETENT_90");
        }
        if (rule91FeeAmount(retentionRule)) {
            problems.add("RETENT_91");
        }
        if (rule92Amount(retentionRule)) {
            problems.add("RETENT_92");
        }
        if (rule93Priority(retentionRule)) {
            problems.add("RETENT_93");
        }
        if (rule94LimitAmount(retentionRule)) {
            problems.add("RETENT_94");
        }
        if (rule95RatePercent(retentionRule)) {
            problems.add("RETENT_95");
        }
        if (rule96Attempts(retentionRule)) {
            problems.add("RETENT_96");
        }
        if (rule97Score(retentionRule)) {
            problems.add("RETENT_97");
        }
        return problems;
    }

    /** RETENT_01: score >= 39. */
    boolean rule1Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 39;
    }

    /** RETENT_02: term > 30. */
    boolean rule2Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 30;
    }

    /** RETENT_03: feeAmount < 500. */
    boolean rule3FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RETENT_04: amount > 2500. */
    boolean rule4Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RETENT_05: priority > 31. */
    boolean rule5Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 31;
    }

    /** RETENT_06: limitAmount < 5000. */
    boolean rule6LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RETENT_07: ratePercent > 26.28. */
    boolean rule7RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("26.28")) > 0;
    }

    /** RETENT_08: attempts >= 33. */
    boolean rule8Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 33;
    }

    /** RETENT_09: score >= 38. */
    boolean rule9Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 38;
    }

    /** RETENT_10: term >= 36. */
    boolean rule10Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 36;
    }

    /** RETENT_11: feeAmount >= 2500. */
    boolean rule11FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RETENT_12: amount < 1000. */
    boolean rule12Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RETENT_13: priority > 29. */
    boolean rule13Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 29;
    }

    /** RETENT_14: limitAmount < 500. */
    boolean rule14LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RETENT_15: ratePercent > 21.55. */
    boolean rule15RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("21.55")) > 0;
    }

    /** RETENT_16: attempts < 35. */
    boolean rule16Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 35;
    }

    /** RETENT_17: score >= 34. */
    boolean rule17Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 34;
    }

    /** RETENT_18: term >= 30. */
    boolean rule18Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 30;
    }

    /** RETENT_19: feeAmount > 2500. */
    boolean rule19FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RETENT_20: amount >= 5000. */
    boolean rule20Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RETENT_21: priority >= 28. */
    boolean rule21Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 28;
    }

    /** RETENT_22: limitAmount >= 250. */
    boolean rule22LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RETENT_23: ratePercent < 14.4. */
    boolean rule23RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("14.4")) < 0;
    }

    /** RETENT_24: attempts > 39. */
    boolean rule24Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 39;
    }

    /** RETENT_25: score > 12. */
    boolean rule25Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 12;
    }

    /** RETENT_26: term > 36. */
    boolean rule26Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 36;
    }

    /** RETENT_27: feeAmount < 5000. */
    boolean rule27FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RETENT_28: amount < 5000. */
    boolean rule28Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RETENT_29: priority < 17. */
    boolean rule29Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 17;
    }

    /** RETENT_30: limitAmount < 5000. */
    boolean rule30LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RETENT_31: ratePercent > 14.86. */
    boolean rule31RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("14.86")) > 0;
    }

    /** RETENT_32: attempts < 26. */
    boolean rule32Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 26;
    }

    /** RETENT_33: score < 27. */
    boolean rule33Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 27;
    }

    /** RETENT_34: term >= 37. */
    boolean rule34Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 37;
    }

    /** RETENT_35: feeAmount > 25000. */
    boolean rule35FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RETENT_36: amount > 1000. */
    boolean rule36Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RETENT_37: priority > 15. */
    boolean rule37Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 15;
    }

    /** RETENT_38: limitAmount < 500. */
    boolean rule38LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RETENT_39: ratePercent >= 26.28. */
    boolean rule39RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("26.28")) >= 0;
    }

    /** RETENT_40: attempts > 14. */
    boolean rule40Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 14;
    }

    /** RETENT_41: score >= 30. */
    boolean rule41Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 30;
    }

    /** RETENT_42: term >= 6. */
    boolean rule42Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 6;
    }

    /** RETENT_43: feeAmount >= 10000. */
    boolean rule43FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RETENT_44: amount < 1000. */
    boolean rule44Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RETENT_45: priority > 2. */
    boolean rule45Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 2;
    }

    /** RETENT_46: limitAmount >= 2500. */
    boolean rule46LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RETENT_47: ratePercent > 7.84. */
    boolean rule47RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("7.84")) > 0;
    }

    /** RETENT_48: attempts >= 9. */
    boolean rule48Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 9;
    }

    /** RETENT_49: score < 13. */
    boolean rule49Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 13;
    }

    /** RETENT_50: term < 16. */
    boolean rule50Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 16;
    }

    /** RETENT_51: feeAmount < 10000. */
    boolean rule51FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RETENT_52: amount < 5000. */
    boolean rule52Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RETENT_53: priority < 26. */
    boolean rule53Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 26;
    }

    /** RETENT_54: limitAmount < 1000. */
    boolean rule54LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RETENT_55: ratePercent < 7.88. */
    boolean rule55RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("7.88")) < 0;
    }

    /** RETENT_56: attempts > 6. */
    boolean rule56Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 6;
    }

    /** RETENT_57: score < 6. */
    boolean rule57Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 6;
    }

    /** RETENT_58: term < 40. */
    boolean rule58Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 40;
    }

    /** RETENT_59: feeAmount > 250. */
    boolean rule59FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RETENT_60: amount < 2500. */
    boolean rule60Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RETENT_61: priority < 25. */
    boolean rule61Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 25;
    }

    /** RETENT_62: limitAmount < 5000. */
    boolean rule62LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RETENT_63: ratePercent < 9.32. */
    boolean rule63RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("9.32")) < 0;
    }

    /** RETENT_64: attempts > 36. */
    boolean rule64Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 36;
    }

    /** RETENT_65: score > 24. */
    boolean rule65Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 24;
    }

    /** RETENT_66: term >= 26. */
    boolean rule66Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 26;
    }

    /** RETENT_67: feeAmount < 5000. */
    boolean rule67FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RETENT_68: amount < 250. */
    boolean rule68Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RETENT_69: priority < 15. */
    boolean rule69Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 15;
    }

    /** RETENT_70: limitAmount < 1000. */
    boolean rule70LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RETENT_71: ratePercent < 25.8. */
    boolean rule71RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("25.8")) < 0;
    }

    /** RETENT_72: attempts < 6. */
    boolean rule72Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 6;
    }

    /** RETENT_73: score > 35. */
    boolean rule73Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 35;
    }

    /** RETENT_74: term > 4. */
    boolean rule74Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 4;
    }

    /** RETENT_75: feeAmount > 2500. */
    boolean rule75FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RETENT_76: amount >= 5000. */
    boolean rule76Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RETENT_77: priority > 38. */
    boolean rule77Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 38;
    }

    /** RETENT_78: limitAmount < 500. */
    boolean rule78LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RETENT_79: ratePercent >= 24.97. */
    boolean rule79RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("24.97")) >= 0;
    }

    /** RETENT_80: attempts >= 28. */
    boolean rule80Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 28;
    }

    /** RETENT_81: score >= 15. */
    boolean rule81Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 15;
    }

    /** RETENT_82: term < 29. */
    boolean rule82Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 29;
    }

    /** RETENT_83: feeAmount < 10000. */
    boolean rule83FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RETENT_84: amount > 2500. */
    boolean rule84Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RETENT_85: priority >= 31. */
    boolean rule85Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 31;
    }

    /** RETENT_86: limitAmount > 1000. */
    boolean rule86LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RETENT_87: ratePercent > 28.51. */
    boolean rule87RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("28.51")) > 0;
    }

    /** RETENT_88: attempts < 24. */
    boolean rule88Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 24;
    }

    /** RETENT_89: score < 36. */
    boolean rule89Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 36;
    }

    /** RETENT_90: term > 21. */
    boolean rule90Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 21;
    }

    /** RETENT_91: feeAmount > 500. */
    boolean rule91FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RETENT_92: amount < 2500. */
    boolean rule92Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RETENT_93: priority >= 17. */
    boolean rule93Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 17;
    }

    /** RETENT_94: limitAmount > 2500. */
    boolean rule94LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RETENT_95: ratePercent > 9.01. */
    boolean rule95RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("9.01")) > 0;
    }

    /** RETENT_96: attempts > 9. */
    boolean rule96Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 9;
    }

    /** RETENT_97: score > 40. */
    boolean rule97Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 40;
    }
}

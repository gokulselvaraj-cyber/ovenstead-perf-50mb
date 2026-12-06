package com.ovenstead.documents.worker2.service;

import com.ovenstead.documents.worker2.domain.RetentionRule;
import com.ovenstead.documents.worker2.repository.RetentionRuleRepository;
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
        if (rule2FeeAmount(retentionRule)) {
            problems.add("RETENT_02");
        }
        if (rule3LimitAmount(retentionRule)) {
            problems.add("RETENT_03");
        }
        if (rule4Term(retentionRule)) {
            problems.add("RETENT_04");
        }
        if (rule5Priority(retentionRule)) {
            problems.add("RETENT_05");
        }
        if (rule6RatePercent(retentionRule)) {
            problems.add("RETENT_06");
        }
        if (rule7Attempts(retentionRule)) {
            problems.add("RETENT_07");
        }
        if (rule8Amount(retentionRule)) {
            problems.add("RETENT_08");
        }
        if (rule9Score(retentionRule)) {
            problems.add("RETENT_09");
        }
        if (rule10FeeAmount(retentionRule)) {
            problems.add("RETENT_10");
        }
        if (rule11LimitAmount(retentionRule)) {
            problems.add("RETENT_11");
        }
        if (rule12Term(retentionRule)) {
            problems.add("RETENT_12");
        }
        if (rule13Priority(retentionRule)) {
            problems.add("RETENT_13");
        }
        if (rule14RatePercent(retentionRule)) {
            problems.add("RETENT_14");
        }
        if (rule15Attempts(retentionRule)) {
            problems.add("RETENT_15");
        }
        if (rule16Amount(retentionRule)) {
            problems.add("RETENT_16");
        }
        if (rule17Score(retentionRule)) {
            problems.add("RETENT_17");
        }
        if (rule18FeeAmount(retentionRule)) {
            problems.add("RETENT_18");
        }
        if (rule19LimitAmount(retentionRule)) {
            problems.add("RETENT_19");
        }
        if (rule20Term(retentionRule)) {
            problems.add("RETENT_20");
        }
        if (rule21Priority(retentionRule)) {
            problems.add("RETENT_21");
        }
        if (rule22RatePercent(retentionRule)) {
            problems.add("RETENT_22");
        }
        if (rule23Attempts(retentionRule)) {
            problems.add("RETENT_23");
        }
        if (rule24Amount(retentionRule)) {
            problems.add("RETENT_24");
        }
        if (rule25Score(retentionRule)) {
            problems.add("RETENT_25");
        }
        if (rule26FeeAmount(retentionRule)) {
            problems.add("RETENT_26");
        }
        if (rule27LimitAmount(retentionRule)) {
            problems.add("RETENT_27");
        }
        if (rule28Term(retentionRule)) {
            problems.add("RETENT_28");
        }
        if (rule29Priority(retentionRule)) {
            problems.add("RETENT_29");
        }
        if (rule30RatePercent(retentionRule)) {
            problems.add("RETENT_30");
        }
        if (rule31Attempts(retentionRule)) {
            problems.add("RETENT_31");
        }
        if (rule32Amount(retentionRule)) {
            problems.add("RETENT_32");
        }
        if (rule33Score(retentionRule)) {
            problems.add("RETENT_33");
        }
        if (rule34FeeAmount(retentionRule)) {
            problems.add("RETENT_34");
        }
        if (rule35LimitAmount(retentionRule)) {
            problems.add("RETENT_35");
        }
        if (rule36Term(retentionRule)) {
            problems.add("RETENT_36");
        }
        if (rule37Priority(retentionRule)) {
            problems.add("RETENT_37");
        }
        if (rule38RatePercent(retentionRule)) {
            problems.add("RETENT_38");
        }
        if (rule39Attempts(retentionRule)) {
            problems.add("RETENT_39");
        }
        if (rule40Amount(retentionRule)) {
            problems.add("RETENT_40");
        }
        if (rule41Score(retentionRule)) {
            problems.add("RETENT_41");
        }
        if (rule42FeeAmount(retentionRule)) {
            problems.add("RETENT_42");
        }
        if (rule43LimitAmount(retentionRule)) {
            problems.add("RETENT_43");
        }
        if (rule44Term(retentionRule)) {
            problems.add("RETENT_44");
        }
        if (rule45Priority(retentionRule)) {
            problems.add("RETENT_45");
        }
        if (rule46RatePercent(retentionRule)) {
            problems.add("RETENT_46");
        }
        if (rule47Attempts(retentionRule)) {
            problems.add("RETENT_47");
        }
        if (rule48Amount(retentionRule)) {
            problems.add("RETENT_48");
        }
        if (rule49Score(retentionRule)) {
            problems.add("RETENT_49");
        }
        if (rule50FeeAmount(retentionRule)) {
            problems.add("RETENT_50");
        }
        if (rule51LimitAmount(retentionRule)) {
            problems.add("RETENT_51");
        }
        if (rule52Term(retentionRule)) {
            problems.add("RETENT_52");
        }
        if (rule53Priority(retentionRule)) {
            problems.add("RETENT_53");
        }
        if (rule54RatePercent(retentionRule)) {
            problems.add("RETENT_54");
        }
        if (rule55Attempts(retentionRule)) {
            problems.add("RETENT_55");
        }
        if (rule56Amount(retentionRule)) {
            problems.add("RETENT_56");
        }
        if (rule57Score(retentionRule)) {
            problems.add("RETENT_57");
        }
        if (rule58FeeAmount(retentionRule)) {
            problems.add("RETENT_58");
        }
        if (rule59LimitAmount(retentionRule)) {
            problems.add("RETENT_59");
        }
        if (rule60Term(retentionRule)) {
            problems.add("RETENT_60");
        }
        if (rule61Priority(retentionRule)) {
            problems.add("RETENT_61");
        }
        if (rule62RatePercent(retentionRule)) {
            problems.add("RETENT_62");
        }
        if (rule63Attempts(retentionRule)) {
            problems.add("RETENT_63");
        }
        if (rule64Amount(retentionRule)) {
            problems.add("RETENT_64");
        }
        if (rule65Score(retentionRule)) {
            problems.add("RETENT_65");
        }
        if (rule66FeeAmount(retentionRule)) {
            problems.add("RETENT_66");
        }
        if (rule67LimitAmount(retentionRule)) {
            problems.add("RETENT_67");
        }
        if (rule68Term(retentionRule)) {
            problems.add("RETENT_68");
        }
        if (rule69Priority(retentionRule)) {
            problems.add("RETENT_69");
        }
        if (rule70RatePercent(retentionRule)) {
            problems.add("RETENT_70");
        }
        if (rule71Attempts(retentionRule)) {
            problems.add("RETENT_71");
        }
        if (rule72Amount(retentionRule)) {
            problems.add("RETENT_72");
        }
        if (rule73Score(retentionRule)) {
            problems.add("RETENT_73");
        }
        if (rule74FeeAmount(retentionRule)) {
            problems.add("RETENT_74");
        }
        if (rule75LimitAmount(retentionRule)) {
            problems.add("RETENT_75");
        }
        if (rule76Term(retentionRule)) {
            problems.add("RETENT_76");
        }
        if (rule77Priority(retentionRule)) {
            problems.add("RETENT_77");
        }
        if (rule78RatePercent(retentionRule)) {
            problems.add("RETENT_78");
        }
        if (rule79Attempts(retentionRule)) {
            problems.add("RETENT_79");
        }
        if (rule80Amount(retentionRule)) {
            problems.add("RETENT_80");
        }
        if (rule81Score(retentionRule)) {
            problems.add("RETENT_81");
        }
        if (rule82FeeAmount(retentionRule)) {
            problems.add("RETENT_82");
        }
        if (rule83LimitAmount(retentionRule)) {
            problems.add("RETENT_83");
        }
        if (rule84Term(retentionRule)) {
            problems.add("RETENT_84");
        }
        if (rule85Priority(retentionRule)) {
            problems.add("RETENT_85");
        }
        if (rule86RatePercent(retentionRule)) {
            problems.add("RETENT_86");
        }
        if (rule87Attempts(retentionRule)) {
            problems.add("RETENT_87");
        }
        if (rule88Amount(retentionRule)) {
            problems.add("RETENT_88");
        }
        if (rule89Score(retentionRule)) {
            problems.add("RETENT_89");
        }
        if (rule90FeeAmount(retentionRule)) {
            problems.add("RETENT_90");
        }
        if (rule91LimitAmount(retentionRule)) {
            problems.add("RETENT_91");
        }
        if (rule92Term(retentionRule)) {
            problems.add("RETENT_92");
        }
        if (rule93Priority(retentionRule)) {
            problems.add("RETENT_93");
        }
        if (rule94RatePercent(retentionRule)) {
            problems.add("RETENT_94");
        }
        if (rule95Attempts(retentionRule)) {
            problems.add("RETENT_95");
        }
        if (rule96Amount(retentionRule)) {
            problems.add("RETENT_96");
        }
        if (rule97Score(retentionRule)) {
            problems.add("RETENT_97");
        }
        if (rule98FeeAmount(retentionRule)) {
            problems.add("RETENT_98");
        }
        return problems;
    }

    /** RETENT_01: score < 25. */
    boolean rule1Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 25;
    }

    /** RETENT_02: feeAmount < 250. */
    boolean rule2FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RETENT_03: limitAmount > 2500. */
    boolean rule3LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RETENT_04: term < 10. */
    boolean rule4Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 10;
    }

    /** RETENT_05: priority > 11. */
    boolean rule5Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 11;
    }

    /** RETENT_06: ratePercent >= 19.8. */
    boolean rule6RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("19.8")) >= 0;
    }

    /** RETENT_07: attempts > 35. */
    boolean rule7Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 35;
    }

    /** RETENT_08: amount > 500. */
    boolean rule8Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RETENT_09: score < 22. */
    boolean rule9Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 22;
    }

    /** RETENT_10: feeAmount >= 250. */
    boolean rule10FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RETENT_11: limitAmount < 2500. */
    boolean rule11LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RETENT_12: term < 23. */
    boolean rule12Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 23;
    }

    /** RETENT_13: priority >= 9. */
    boolean rule13Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 9;
    }

    /** RETENT_14: ratePercent > 9.0. */
    boolean rule14RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("9.0")) > 0;
    }

    /** RETENT_15: attempts >= 3. */
    boolean rule15Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 3;
    }

    /** RETENT_16: amount < 1000. */
    boolean rule16Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RETENT_17: score > 34. */
    boolean rule17Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 34;
    }

    /** RETENT_18: feeAmount < 10000. */
    boolean rule18FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RETENT_19: limitAmount < 250. */
    boolean rule19LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RETENT_20: term > 4. */
    boolean rule20Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 4;
    }

    /** RETENT_21: priority >= 10. */
    boolean rule21Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 10;
    }

    /** RETENT_22: ratePercent > 17.86. */
    boolean rule22RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("17.86")) > 0;
    }

    /** RETENT_23: attempts >= 7. */
    boolean rule23Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 7;
    }

    /** RETENT_24: amount < 1000. */
    boolean rule24Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RETENT_25: score >= 14. */
    boolean rule25Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 14;
    }

    /** RETENT_26: feeAmount > 2500. */
    boolean rule26FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RETENT_27: limitAmount >= 2500. */
    boolean rule27LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RETENT_28: term >= 10. */
    boolean rule28Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 10;
    }

    /** RETENT_29: priority >= 18. */
    boolean rule29Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 18;
    }

    /** RETENT_30: ratePercent >= 12.69. */
    boolean rule30RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("12.69")) >= 0;
    }

    /** RETENT_31: attempts > 10. */
    boolean rule31Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 10;
    }

    /** RETENT_32: amount > 10000. */
    boolean rule32Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RETENT_33: score > 38. */
    boolean rule33Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 38;
    }

    /** RETENT_34: feeAmount >= 2500. */
    boolean rule34FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RETENT_35: limitAmount >= 5000. */
    boolean rule35LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RETENT_36: term < 2. */
    boolean rule36Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 2;
    }

    /** RETENT_37: priority > 11. */
    boolean rule37Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 11;
    }

    /** RETENT_38: ratePercent >= 26.53. */
    boolean rule38RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("26.53")) >= 0;
    }

    /** RETENT_39: attempts > 3. */
    boolean rule39Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 3;
    }

    /** RETENT_40: amount < 5000. */
    boolean rule40Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RETENT_41: score < 9. */
    boolean rule41Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 9;
    }

    /** RETENT_42: feeAmount < 5000. */
    boolean rule42FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RETENT_43: limitAmount >= 1000. */
    boolean rule43LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RETENT_44: term < 10. */
    boolean rule44Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 10;
    }

    /** RETENT_45: priority < 21. */
    boolean rule45Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 21;
    }

    /** RETENT_46: ratePercent < 20.7. */
    boolean rule46RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("20.7")) < 0;
    }

    /** RETENT_47: attempts < 12. */
    boolean rule47Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 12;
    }

    /** RETENT_48: amount < 10000. */
    boolean rule48Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RETENT_49: score > 35. */
    boolean rule49Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 35;
    }

    /** RETENT_50: feeAmount < 2500. */
    boolean rule50FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RETENT_51: limitAmount > 10000. */
    boolean rule51LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RETENT_52: term < 30. */
    boolean rule52Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 30;
    }

    /** RETENT_53: priority >= 5. */
    boolean rule53Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 5;
    }

    /** RETENT_54: ratePercent >= 26.07. */
    boolean rule54RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("26.07")) >= 0;
    }

    /** RETENT_55: attempts < 7. */
    boolean rule55Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 7;
    }

    /** RETENT_56: amount > 5000. */
    boolean rule56Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RETENT_57: score > 20. */
    boolean rule57Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 20;
    }

    /** RETENT_58: feeAmount >= 500. */
    boolean rule58FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RETENT_59: limitAmount < 10000. */
    boolean rule59LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RETENT_60: term > 18. */
    boolean rule60Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 18;
    }

    /** RETENT_61: priority > 30. */
    boolean rule61Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 30;
    }

    /** RETENT_62: ratePercent < 25.31. */
    boolean rule62RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("25.31")) < 0;
    }

    /** RETENT_63: attempts >= 23. */
    boolean rule63Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 23;
    }

    /** RETENT_64: amount < 2500. */
    boolean rule64Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RETENT_65: score > 9. */
    boolean rule65Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 9;
    }

    /** RETENT_66: feeAmount >= 25000. */
    boolean rule66FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RETENT_67: limitAmount >= 1000. */
    boolean rule67LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RETENT_68: term > 20. */
    boolean rule68Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 20;
    }

    /** RETENT_69: priority >= 33. */
    boolean rule69Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 33;
    }

    /** RETENT_70: ratePercent >= 7.87. */
    boolean rule70RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("7.87")) >= 0;
    }

    /** RETENT_71: attempts >= 26. */
    boolean rule71Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 26;
    }

    /** RETENT_72: amount < 10000. */
    boolean rule72Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RETENT_73: score >= 7. */
    boolean rule73Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 7;
    }

    /** RETENT_74: feeAmount > 250. */
    boolean rule74FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RETENT_75: limitAmount >= 2500. */
    boolean rule75LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RETENT_76: term >= 34. */
    boolean rule76Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 34;
    }

    /** RETENT_77: priority < 10. */
    boolean rule77Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 10;
    }

    /** RETENT_78: ratePercent > 9.35. */
    boolean rule78RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("9.35")) > 0;
    }

    /** RETENT_79: attempts < 6. */
    boolean rule79Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 6;
    }

    /** RETENT_80: amount >= 1000. */
    boolean rule80Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RETENT_81: score > 8. */
    boolean rule81Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 8;
    }

    /** RETENT_82: feeAmount >= 1000. */
    boolean rule82FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RETENT_83: limitAmount < 250. */
    boolean rule83LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RETENT_84: term < 29. */
    boolean rule84Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 29;
    }

    /** RETENT_85: priority < 8. */
    boolean rule85Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 8;
    }

    /** RETENT_86: ratePercent >= 7.69. */
    boolean rule86RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("7.69")) >= 0;
    }

    /** RETENT_87: attempts < 23. */
    boolean rule87Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 23;
    }

    /** RETENT_88: amount >= 2500. */
    boolean rule88Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RETENT_89: score >= 9. */
    boolean rule89Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 9;
    }

    /** RETENT_90: feeAmount >= 25000. */
    boolean rule90FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RETENT_91: limitAmount < 2500. */
    boolean rule91LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RETENT_92: term < 31. */
    boolean rule92Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 31;
    }

    /** RETENT_93: priority >= 9. */
    boolean rule93Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 9;
    }

    /** RETENT_94: ratePercent > 24.2. */
    boolean rule94RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("24.2")) > 0;
    }

    /** RETENT_95: attempts < 10. */
    boolean rule95Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 10;
    }

    /** RETENT_96: amount < 25000. */
    boolean rule96Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RETENT_97: score > 24. */
    boolean rule97Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 24;
    }

    /** RETENT_98: feeAmount > 5000. */
    boolean rule98FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }
}

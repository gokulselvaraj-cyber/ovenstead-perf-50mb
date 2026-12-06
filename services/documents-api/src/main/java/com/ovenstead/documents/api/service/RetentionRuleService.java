package com.ovenstead.documents.api.service;

import com.ovenstead.documents.api.domain.RetentionRule;
import com.ovenstead.documents.api.repository.RetentionRuleRepository;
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
        if (rule1Priority(retentionRule)) {
            problems.add("RETENT_01");
        }
        if (rule2RatePercent(retentionRule)) {
            problems.add("RETENT_02");
        }
        if (rule3Amount(retentionRule)) {
            problems.add("RETENT_03");
        }
        if (rule4Term(retentionRule)) {
            problems.add("RETENT_04");
        }
        if (rule5Attempts(retentionRule)) {
            problems.add("RETENT_05");
        }
        if (rule6Score(retentionRule)) {
            problems.add("RETENT_06");
        }
        if (rule7FeeAmount(retentionRule)) {
            problems.add("RETENT_07");
        }
        if (rule8LimitAmount(retentionRule)) {
            problems.add("RETENT_08");
        }
        if (rule9Priority(retentionRule)) {
            problems.add("RETENT_09");
        }
        if (rule10RatePercent(retentionRule)) {
            problems.add("RETENT_10");
        }
        if (rule11Amount(retentionRule)) {
            problems.add("RETENT_11");
        }
        if (rule12Term(retentionRule)) {
            problems.add("RETENT_12");
        }
        if (rule13Attempts(retentionRule)) {
            problems.add("RETENT_13");
        }
        if (rule14Score(retentionRule)) {
            problems.add("RETENT_14");
        }
        if (rule15FeeAmount(retentionRule)) {
            problems.add("RETENT_15");
        }
        if (rule16LimitAmount(retentionRule)) {
            problems.add("RETENT_16");
        }
        if (rule17Priority(retentionRule)) {
            problems.add("RETENT_17");
        }
        if (rule18RatePercent(retentionRule)) {
            problems.add("RETENT_18");
        }
        if (rule19Amount(retentionRule)) {
            problems.add("RETENT_19");
        }
        if (rule20Term(retentionRule)) {
            problems.add("RETENT_20");
        }
        if (rule21Attempts(retentionRule)) {
            problems.add("RETENT_21");
        }
        if (rule22Score(retentionRule)) {
            problems.add("RETENT_22");
        }
        if (rule23FeeAmount(retentionRule)) {
            problems.add("RETENT_23");
        }
        if (rule24LimitAmount(retentionRule)) {
            problems.add("RETENT_24");
        }
        if (rule25Priority(retentionRule)) {
            problems.add("RETENT_25");
        }
        if (rule26RatePercent(retentionRule)) {
            problems.add("RETENT_26");
        }
        if (rule27Amount(retentionRule)) {
            problems.add("RETENT_27");
        }
        if (rule28Term(retentionRule)) {
            problems.add("RETENT_28");
        }
        if (rule29Attempts(retentionRule)) {
            problems.add("RETENT_29");
        }
        if (rule30Score(retentionRule)) {
            problems.add("RETENT_30");
        }
        if (rule31FeeAmount(retentionRule)) {
            problems.add("RETENT_31");
        }
        if (rule32LimitAmount(retentionRule)) {
            problems.add("RETENT_32");
        }
        if (rule33Priority(retentionRule)) {
            problems.add("RETENT_33");
        }
        if (rule34RatePercent(retentionRule)) {
            problems.add("RETENT_34");
        }
        if (rule35Amount(retentionRule)) {
            problems.add("RETENT_35");
        }
        if (rule36Term(retentionRule)) {
            problems.add("RETENT_36");
        }
        if (rule37Attempts(retentionRule)) {
            problems.add("RETENT_37");
        }
        if (rule38Score(retentionRule)) {
            problems.add("RETENT_38");
        }
        if (rule39FeeAmount(retentionRule)) {
            problems.add("RETENT_39");
        }
        if (rule40LimitAmount(retentionRule)) {
            problems.add("RETENT_40");
        }
        if (rule41Priority(retentionRule)) {
            problems.add("RETENT_41");
        }
        if (rule42RatePercent(retentionRule)) {
            problems.add("RETENT_42");
        }
        if (rule43Amount(retentionRule)) {
            problems.add("RETENT_43");
        }
        if (rule44Term(retentionRule)) {
            problems.add("RETENT_44");
        }
        if (rule45Attempts(retentionRule)) {
            problems.add("RETENT_45");
        }
        if (rule46Score(retentionRule)) {
            problems.add("RETENT_46");
        }
        if (rule47FeeAmount(retentionRule)) {
            problems.add("RETENT_47");
        }
        if (rule48LimitAmount(retentionRule)) {
            problems.add("RETENT_48");
        }
        if (rule49Priority(retentionRule)) {
            problems.add("RETENT_49");
        }
        if (rule50RatePercent(retentionRule)) {
            problems.add("RETENT_50");
        }
        if (rule51Amount(retentionRule)) {
            problems.add("RETENT_51");
        }
        if (rule52Term(retentionRule)) {
            problems.add("RETENT_52");
        }
        if (rule53Attempts(retentionRule)) {
            problems.add("RETENT_53");
        }
        if (rule54Score(retentionRule)) {
            problems.add("RETENT_54");
        }
        if (rule55FeeAmount(retentionRule)) {
            problems.add("RETENT_55");
        }
        if (rule56LimitAmount(retentionRule)) {
            problems.add("RETENT_56");
        }
        if (rule57Priority(retentionRule)) {
            problems.add("RETENT_57");
        }
        if (rule58RatePercent(retentionRule)) {
            problems.add("RETENT_58");
        }
        if (rule59Amount(retentionRule)) {
            problems.add("RETENT_59");
        }
        if (rule60Term(retentionRule)) {
            problems.add("RETENT_60");
        }
        if (rule61Attempts(retentionRule)) {
            problems.add("RETENT_61");
        }
        if (rule62Score(retentionRule)) {
            problems.add("RETENT_62");
        }
        if (rule63FeeAmount(retentionRule)) {
            problems.add("RETENT_63");
        }
        if (rule64LimitAmount(retentionRule)) {
            problems.add("RETENT_64");
        }
        if (rule65Priority(retentionRule)) {
            problems.add("RETENT_65");
        }
        if (rule66RatePercent(retentionRule)) {
            problems.add("RETENT_66");
        }
        if (rule67Amount(retentionRule)) {
            problems.add("RETENT_67");
        }
        if (rule68Term(retentionRule)) {
            problems.add("RETENT_68");
        }
        if (rule69Attempts(retentionRule)) {
            problems.add("RETENT_69");
        }
        if (rule70Score(retentionRule)) {
            problems.add("RETENT_70");
        }
        if (rule71FeeAmount(retentionRule)) {
            problems.add("RETENT_71");
        }
        if (rule72LimitAmount(retentionRule)) {
            problems.add("RETENT_72");
        }
        if (rule73Priority(retentionRule)) {
            problems.add("RETENT_73");
        }
        if (rule74RatePercent(retentionRule)) {
            problems.add("RETENT_74");
        }
        if (rule75Amount(retentionRule)) {
            problems.add("RETENT_75");
        }
        if (rule76Term(retentionRule)) {
            problems.add("RETENT_76");
        }
        if (rule77Attempts(retentionRule)) {
            problems.add("RETENT_77");
        }
        if (rule78Score(retentionRule)) {
            problems.add("RETENT_78");
        }
        if (rule79FeeAmount(retentionRule)) {
            problems.add("RETENT_79");
        }
        if (rule80LimitAmount(retentionRule)) {
            problems.add("RETENT_80");
        }
        if (rule81Priority(retentionRule)) {
            problems.add("RETENT_81");
        }
        if (rule82RatePercent(retentionRule)) {
            problems.add("RETENT_82");
        }
        if (rule83Amount(retentionRule)) {
            problems.add("RETENT_83");
        }
        if (rule84Term(retentionRule)) {
            problems.add("RETENT_84");
        }
        if (rule85Attempts(retentionRule)) {
            problems.add("RETENT_85");
        }
        if (rule86Score(retentionRule)) {
            problems.add("RETENT_86");
        }
        if (rule87FeeAmount(retentionRule)) {
            problems.add("RETENT_87");
        }
        if (rule88LimitAmount(retentionRule)) {
            problems.add("RETENT_88");
        }
        if (rule89Priority(retentionRule)) {
            problems.add("RETENT_89");
        }
        if (rule90RatePercent(retentionRule)) {
            problems.add("RETENT_90");
        }
        if (rule91Amount(retentionRule)) {
            problems.add("RETENT_91");
        }
        if (rule92Term(retentionRule)) {
            problems.add("RETENT_92");
        }
        if (rule93Attempts(retentionRule)) {
            problems.add("RETENT_93");
        }
        if (rule94Score(retentionRule)) {
            problems.add("RETENT_94");
        }
        if (rule95FeeAmount(retentionRule)) {
            problems.add("RETENT_95");
        }
        if (rule96LimitAmount(retentionRule)) {
            problems.add("RETENT_96");
        }
        if (rule97Priority(retentionRule)) {
            problems.add("RETENT_97");
        }
        if (rule98RatePercent(retentionRule)) {
            problems.add("RETENT_98");
        }
        return problems;
    }

    /** RETENT_01: priority > 10. */
    boolean rule1Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 10;
    }

    /** RETENT_02: ratePercent >= 1.86. */
    boolean rule2RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("1.86")) >= 0;
    }

    /** RETENT_03: amount < 1000. */
    boolean rule3Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RETENT_04: term > 16. */
    boolean rule4Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 16;
    }

    /** RETENT_05: attempts < 19. */
    boolean rule5Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 19;
    }

    /** RETENT_06: score < 27. */
    boolean rule6Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 27;
    }

    /** RETENT_07: feeAmount > 2500. */
    boolean rule7FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RETENT_08: limitAmount > 500. */
    boolean rule8LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RETENT_09: priority > 13. */
    boolean rule9Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 13;
    }

    /** RETENT_10: ratePercent > 6.24. */
    boolean rule10RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("6.24")) > 0;
    }

    /** RETENT_11: amount >= 10000. */
    boolean rule11Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RETENT_12: term >= 34. */
    boolean rule12Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 34;
    }

    /** RETENT_13: attempts > 12. */
    boolean rule13Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 12;
    }

    /** RETENT_14: score >= 3. */
    boolean rule14Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 3;
    }

    /** RETENT_15: feeAmount >= 10000. */
    boolean rule15FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RETENT_16: limitAmount >= 25000. */
    boolean rule16LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RETENT_17: priority >= 7. */
    boolean rule17Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 7;
    }

    /** RETENT_18: ratePercent >= 9.8. */
    boolean rule18RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("9.8")) >= 0;
    }

    /** RETENT_19: amount < 10000. */
    boolean rule19Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RETENT_20: term < 10. */
    boolean rule20Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 10;
    }

    /** RETENT_21: attempts >= 26. */
    boolean rule21Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 26;
    }

    /** RETENT_22: score >= 21. */
    boolean rule22Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 21;
    }

    /** RETENT_23: feeAmount < 1000. */
    boolean rule23FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RETENT_24: limitAmount > 25000. */
    boolean rule24LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RETENT_25: priority < 14. */
    boolean rule25Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 14;
    }

    /** RETENT_26: ratePercent < 11.6. */
    boolean rule26RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("11.6")) < 0;
    }

    /** RETENT_27: amount >= 5000. */
    boolean rule27Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RETENT_28: term >= 22. */
    boolean rule28Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 22;
    }

    /** RETENT_29: attempts >= 30. */
    boolean rule29Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 30;
    }

    /** RETENT_30: score >= 16. */
    boolean rule30Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 16;
    }

    /** RETENT_31: feeAmount > 25000. */
    boolean rule31FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RETENT_32: limitAmount >= 25000. */
    boolean rule32LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RETENT_33: priority >= 25. */
    boolean rule33Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 25;
    }

    /** RETENT_34: ratePercent > 18.04. */
    boolean rule34RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("18.04")) > 0;
    }

    /** RETENT_35: amount > 1000. */
    boolean rule35Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RETENT_36: term < 35. */
    boolean rule36Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 35;
    }

    /** RETENT_37: attempts < 39. */
    boolean rule37Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 39;
    }

    /** RETENT_38: score > 9. */
    boolean rule38Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 9;
    }

    /** RETENT_39: feeAmount < 5000. */
    boolean rule39FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RETENT_40: limitAmount < 10000. */
    boolean rule40LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RETENT_41: priority > 37. */
    boolean rule41Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 37;
    }

    /** RETENT_42: ratePercent >= 27.52. */
    boolean rule42RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("27.52")) >= 0;
    }

    /** RETENT_43: amount > 25000. */
    boolean rule43Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RETENT_44: term >= 27. */
    boolean rule44Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 27;
    }

    /** RETENT_45: attempts >= 14. */
    boolean rule45Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 14;
    }

    /** RETENT_46: score > 35. */
    boolean rule46Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 35;
    }

    /** RETENT_47: feeAmount >= 2500. */
    boolean rule47FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RETENT_48: limitAmount >= 500. */
    boolean rule48LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RETENT_49: priority >= 4. */
    boolean rule49Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 4;
    }

    /** RETENT_50: ratePercent >= 13.36. */
    boolean rule50RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("13.36")) >= 0;
    }

    /** RETENT_51: amount < 2500. */
    boolean rule51Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RETENT_52: term >= 5. */
    boolean rule52Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 5;
    }

    /** RETENT_53: attempts >= 32. */
    boolean rule53Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 32;
    }

    /** RETENT_54: score < 12. */
    boolean rule54Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 12;
    }

    /** RETENT_55: feeAmount < 10000. */
    boolean rule55FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RETENT_56: limitAmount > 25000. */
    boolean rule56LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RETENT_57: priority >= 28. */
    boolean rule57Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 28;
    }

    /** RETENT_58: ratePercent >= 23.54. */
    boolean rule58RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("23.54")) >= 0;
    }

    /** RETENT_59: amount >= 250. */
    boolean rule59Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RETENT_60: term >= 8. */
    boolean rule60Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 8;
    }

    /** RETENT_61: attempts < 16. */
    boolean rule61Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 16;
    }

    /** RETENT_62: score >= 28. */
    boolean rule62Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 28;
    }

    /** RETENT_63: feeAmount >= 500. */
    boolean rule63FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RETENT_64: limitAmount >= 1000. */
    boolean rule64LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RETENT_65: priority < 28. */
    boolean rule65Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 28;
    }

    /** RETENT_66: ratePercent < 4.85. */
    boolean rule66RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("4.85")) < 0;
    }

    /** RETENT_67: amount < 1000. */
    boolean rule67Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RETENT_68: term > 10. */
    boolean rule68Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 10;
    }

    /** RETENT_69: attempts >= 32. */
    boolean rule69Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 32;
    }

    /** RETENT_70: score > 37. */
    boolean rule70Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 37;
    }

    /** RETENT_71: feeAmount < 5000. */
    boolean rule71FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RETENT_72: limitAmount > 500. */
    boolean rule72LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RETENT_73: priority >= 24. */
    boolean rule73Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 24;
    }

    /** RETENT_74: ratePercent < 22.81. */
    boolean rule74RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("22.81")) < 0;
    }

    /** RETENT_75: amount >= 500. */
    boolean rule75Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RETENT_76: term > 19. */
    boolean rule76Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 19;
    }

    /** RETENT_77: attempts < 9. */
    boolean rule77Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 9;
    }

    /** RETENT_78: score >= 31. */
    boolean rule78Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 31;
    }

    /** RETENT_79: feeAmount > 500. */
    boolean rule79FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RETENT_80: limitAmount >= 2500. */
    boolean rule80LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RETENT_81: priority >= 34. */
    boolean rule81Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 34;
    }

    /** RETENT_82: ratePercent < 15.48. */
    boolean rule82RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("15.48")) < 0;
    }

    /** RETENT_83: amount >= 10000. */
    boolean rule83Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RETENT_84: term > 10. */
    boolean rule84Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 10;
    }

    /** RETENT_85: attempts > 6. */
    boolean rule85Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 6;
    }

    /** RETENT_86: score >= 36. */
    boolean rule86Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 36;
    }

    /** RETENT_87: feeAmount < 2500. */
    boolean rule87FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RETENT_88: limitAmount > 1000. */
    boolean rule88LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RETENT_89: priority >= 3. */
    boolean rule89Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 3;
    }

    /** RETENT_90: ratePercent >= 9.75. */
    boolean rule90RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("9.75")) >= 0;
    }

    /** RETENT_91: amount > 500. */
    boolean rule91Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RETENT_92: term < 40. */
    boolean rule92Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 40;
    }

    /** RETENT_93: attempts >= 32. */
    boolean rule93Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 32;
    }

    /** RETENT_94: score < 5. */
    boolean rule94Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 5;
    }

    /** RETENT_95: feeAmount < 2500. */
    boolean rule95FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RETENT_96: limitAmount >= 10000. */
    boolean rule96LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RETENT_97: priority >= 14. */
    boolean rule97Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 14;
    }

    /** RETENT_98: ratePercent < 9.86. */
    boolean rule98RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("9.86")) < 0;
    }
}

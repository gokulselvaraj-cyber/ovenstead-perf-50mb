package com.ovenstead.documents.store4.service;

import com.ovenstead.documents.store4.domain.RetentionRule;
import com.ovenstead.documents.store4.repository.RetentionRuleRepository;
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
        if (rule1FeeAmount(retentionRule)) {
            problems.add("RETENT_01");
        }
        if (rule2Amount(retentionRule)) {
            problems.add("RETENT_02");
        }
        if (rule3Attempts(retentionRule)) {
            problems.add("RETENT_03");
        }
        if (rule4LimitAmount(retentionRule)) {
            problems.add("RETENT_04");
        }
        if (rule5Term(retentionRule)) {
            problems.add("RETENT_05");
        }
        if (rule6Priority(retentionRule)) {
            problems.add("RETENT_06");
        }
        if (rule7Score(retentionRule)) {
            problems.add("RETENT_07");
        }
        if (rule8RatePercent(retentionRule)) {
            problems.add("RETENT_08");
        }
        if (rule9FeeAmount(retentionRule)) {
            problems.add("RETENT_09");
        }
        if (rule10Amount(retentionRule)) {
            problems.add("RETENT_10");
        }
        if (rule11Attempts(retentionRule)) {
            problems.add("RETENT_11");
        }
        if (rule12LimitAmount(retentionRule)) {
            problems.add("RETENT_12");
        }
        if (rule13Term(retentionRule)) {
            problems.add("RETENT_13");
        }
        if (rule14Priority(retentionRule)) {
            problems.add("RETENT_14");
        }
        if (rule15Score(retentionRule)) {
            problems.add("RETENT_15");
        }
        if (rule16RatePercent(retentionRule)) {
            problems.add("RETENT_16");
        }
        if (rule17FeeAmount(retentionRule)) {
            problems.add("RETENT_17");
        }
        if (rule18Amount(retentionRule)) {
            problems.add("RETENT_18");
        }
        if (rule19Attempts(retentionRule)) {
            problems.add("RETENT_19");
        }
        if (rule20LimitAmount(retentionRule)) {
            problems.add("RETENT_20");
        }
        if (rule21Term(retentionRule)) {
            problems.add("RETENT_21");
        }
        if (rule22Priority(retentionRule)) {
            problems.add("RETENT_22");
        }
        if (rule23Score(retentionRule)) {
            problems.add("RETENT_23");
        }
        if (rule24RatePercent(retentionRule)) {
            problems.add("RETENT_24");
        }
        if (rule25FeeAmount(retentionRule)) {
            problems.add("RETENT_25");
        }
        if (rule26Amount(retentionRule)) {
            problems.add("RETENT_26");
        }
        if (rule27Attempts(retentionRule)) {
            problems.add("RETENT_27");
        }
        if (rule28LimitAmount(retentionRule)) {
            problems.add("RETENT_28");
        }
        if (rule29Term(retentionRule)) {
            problems.add("RETENT_29");
        }
        if (rule30Priority(retentionRule)) {
            problems.add("RETENT_30");
        }
        if (rule31Score(retentionRule)) {
            problems.add("RETENT_31");
        }
        if (rule32RatePercent(retentionRule)) {
            problems.add("RETENT_32");
        }
        if (rule33FeeAmount(retentionRule)) {
            problems.add("RETENT_33");
        }
        if (rule34Amount(retentionRule)) {
            problems.add("RETENT_34");
        }
        if (rule35Attempts(retentionRule)) {
            problems.add("RETENT_35");
        }
        if (rule36LimitAmount(retentionRule)) {
            problems.add("RETENT_36");
        }
        if (rule37Term(retentionRule)) {
            problems.add("RETENT_37");
        }
        if (rule38Priority(retentionRule)) {
            problems.add("RETENT_38");
        }
        if (rule39Score(retentionRule)) {
            problems.add("RETENT_39");
        }
        if (rule40RatePercent(retentionRule)) {
            problems.add("RETENT_40");
        }
        if (rule41FeeAmount(retentionRule)) {
            problems.add("RETENT_41");
        }
        if (rule42Amount(retentionRule)) {
            problems.add("RETENT_42");
        }
        if (rule43Attempts(retentionRule)) {
            problems.add("RETENT_43");
        }
        if (rule44LimitAmount(retentionRule)) {
            problems.add("RETENT_44");
        }
        if (rule45Term(retentionRule)) {
            problems.add("RETENT_45");
        }
        if (rule46Priority(retentionRule)) {
            problems.add("RETENT_46");
        }
        if (rule47Score(retentionRule)) {
            problems.add("RETENT_47");
        }
        if (rule48RatePercent(retentionRule)) {
            problems.add("RETENT_48");
        }
        if (rule49FeeAmount(retentionRule)) {
            problems.add("RETENT_49");
        }
        if (rule50Amount(retentionRule)) {
            problems.add("RETENT_50");
        }
        if (rule51Attempts(retentionRule)) {
            problems.add("RETENT_51");
        }
        if (rule52LimitAmount(retentionRule)) {
            problems.add("RETENT_52");
        }
        if (rule53Term(retentionRule)) {
            problems.add("RETENT_53");
        }
        if (rule54Priority(retentionRule)) {
            problems.add("RETENT_54");
        }
        if (rule55Score(retentionRule)) {
            problems.add("RETENT_55");
        }
        if (rule56RatePercent(retentionRule)) {
            problems.add("RETENT_56");
        }
        if (rule57FeeAmount(retentionRule)) {
            problems.add("RETENT_57");
        }
        if (rule58Amount(retentionRule)) {
            problems.add("RETENT_58");
        }
        if (rule59Attempts(retentionRule)) {
            problems.add("RETENT_59");
        }
        if (rule60LimitAmount(retentionRule)) {
            problems.add("RETENT_60");
        }
        if (rule61Term(retentionRule)) {
            problems.add("RETENT_61");
        }
        if (rule62Priority(retentionRule)) {
            problems.add("RETENT_62");
        }
        if (rule63Score(retentionRule)) {
            problems.add("RETENT_63");
        }
        if (rule64RatePercent(retentionRule)) {
            problems.add("RETENT_64");
        }
        if (rule65FeeAmount(retentionRule)) {
            problems.add("RETENT_65");
        }
        if (rule66Amount(retentionRule)) {
            problems.add("RETENT_66");
        }
        if (rule67Attempts(retentionRule)) {
            problems.add("RETENT_67");
        }
        if (rule68LimitAmount(retentionRule)) {
            problems.add("RETENT_68");
        }
        if (rule69Term(retentionRule)) {
            problems.add("RETENT_69");
        }
        if (rule70Priority(retentionRule)) {
            problems.add("RETENT_70");
        }
        if (rule71Score(retentionRule)) {
            problems.add("RETENT_71");
        }
        if (rule72RatePercent(retentionRule)) {
            problems.add("RETENT_72");
        }
        if (rule73FeeAmount(retentionRule)) {
            problems.add("RETENT_73");
        }
        if (rule74Amount(retentionRule)) {
            problems.add("RETENT_74");
        }
        if (rule75Attempts(retentionRule)) {
            problems.add("RETENT_75");
        }
        if (rule76LimitAmount(retentionRule)) {
            problems.add("RETENT_76");
        }
        if (rule77Term(retentionRule)) {
            problems.add("RETENT_77");
        }
        if (rule78Priority(retentionRule)) {
            problems.add("RETENT_78");
        }
        if (rule79Score(retentionRule)) {
            problems.add("RETENT_79");
        }
        if (rule80RatePercent(retentionRule)) {
            problems.add("RETENT_80");
        }
        if (rule81FeeAmount(retentionRule)) {
            problems.add("RETENT_81");
        }
        if (rule82Amount(retentionRule)) {
            problems.add("RETENT_82");
        }
        if (rule83Attempts(retentionRule)) {
            problems.add("RETENT_83");
        }
        if (rule84LimitAmount(retentionRule)) {
            problems.add("RETENT_84");
        }
        if (rule85Term(retentionRule)) {
            problems.add("RETENT_85");
        }
        if (rule86Priority(retentionRule)) {
            problems.add("RETENT_86");
        }
        if (rule87Score(retentionRule)) {
            problems.add("RETENT_87");
        }
        if (rule88RatePercent(retentionRule)) {
            problems.add("RETENT_88");
        }
        if (rule89FeeAmount(retentionRule)) {
            problems.add("RETENT_89");
        }
        if (rule90Amount(retentionRule)) {
            problems.add("RETENT_90");
        }
        if (rule91Attempts(retentionRule)) {
            problems.add("RETENT_91");
        }
        if (rule92LimitAmount(retentionRule)) {
            problems.add("RETENT_92");
        }
        if (rule93Term(retentionRule)) {
            problems.add("RETENT_93");
        }
        if (rule94Priority(retentionRule)) {
            problems.add("RETENT_94");
        }
        if (rule95Score(retentionRule)) {
            problems.add("RETENT_95");
        }
        if (rule96RatePercent(retentionRule)) {
            problems.add("RETENT_96");
        }
        if (rule97FeeAmount(retentionRule)) {
            problems.add("RETENT_97");
        }
        return problems;
    }

    /** RETENT_01: feeAmount > 5000. */
    boolean rule1FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RETENT_02: amount > 25000. */
    boolean rule2Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RETENT_03: attempts >= 16. */
    boolean rule3Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 16;
    }

    /** RETENT_04: limitAmount > 25000. */
    boolean rule4LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RETENT_05: term < 2. */
    boolean rule5Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 2;
    }

    /** RETENT_06: priority >= 25. */
    boolean rule6Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 25;
    }

    /** RETENT_07: score >= 30. */
    boolean rule7Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 30;
    }

    /** RETENT_08: ratePercent >= 9.15. */
    boolean rule8RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("9.15")) >= 0;
    }

    /** RETENT_09: feeAmount >= 10000. */
    boolean rule9FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RETENT_10: amount >= 25000. */
    boolean rule10Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RETENT_11: attempts >= 39. */
    boolean rule11Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 39;
    }

    /** RETENT_12: limitAmount > 5000. */
    boolean rule12LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RETENT_13: term < 6. */
    boolean rule13Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 6;
    }

    /** RETENT_14: priority > 19. */
    boolean rule14Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 19;
    }

    /** RETENT_15: score < 5. */
    boolean rule15Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 5;
    }

    /** RETENT_16: ratePercent < 9.09. */
    boolean rule16RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("9.09")) < 0;
    }

    /** RETENT_17: feeAmount > 500. */
    boolean rule17FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RETENT_18: amount >= 5000. */
    boolean rule18Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RETENT_19: attempts < 10. */
    boolean rule19Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 10;
    }

    /** RETENT_20: limitAmount > 25000. */
    boolean rule20LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RETENT_21: term < 11. */
    boolean rule21Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 11;
    }

    /** RETENT_22: priority >= 35. */
    boolean rule22Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 35;
    }

    /** RETENT_23: score < 6. */
    boolean rule23Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 6;
    }

    /** RETENT_24: ratePercent < 29.74. */
    boolean rule24RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("29.74")) < 0;
    }

    /** RETENT_25: feeAmount >= 500. */
    boolean rule25FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RETENT_26: amount > 250. */
    boolean rule26Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RETENT_27: attempts < 40. */
    boolean rule27Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 40;
    }

    /** RETENT_28: limitAmount < 250. */
    boolean rule28LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RETENT_29: term > 34. */
    boolean rule29Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 34;
    }

    /** RETENT_30: priority > 9. */
    boolean rule30Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 9;
    }

    /** RETENT_31: score < 22. */
    boolean rule31Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 22;
    }

    /** RETENT_32: ratePercent >= 6.74. */
    boolean rule32RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("6.74")) >= 0;
    }

    /** RETENT_33: feeAmount < 5000. */
    boolean rule33FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RETENT_34: amount < 2500. */
    boolean rule34Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RETENT_35: attempts < 17. */
    boolean rule35Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 17;
    }

    /** RETENT_36: limitAmount >= 10000. */
    boolean rule36LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RETENT_37: term > 9. */
    boolean rule37Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 9;
    }

    /** RETENT_38: priority > 23. */
    boolean rule38Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 23;
    }

    /** RETENT_39: score >= 21. */
    boolean rule39Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 21;
    }

    /** RETENT_40: ratePercent > 20.09. */
    boolean rule40RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("20.09")) > 0;
    }

    /** RETENT_41: feeAmount >= 250. */
    boolean rule41FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RETENT_42: amount < 250. */
    boolean rule42Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RETENT_43: attempts > 10. */
    boolean rule43Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 10;
    }

    /** RETENT_44: limitAmount > 250. */
    boolean rule44LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RETENT_45: term > 2. */
    boolean rule45Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 2;
    }

    /** RETENT_46: priority < 40. */
    boolean rule46Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 40;
    }

    /** RETENT_47: score > 37. */
    boolean rule47Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 37;
    }

    /** RETENT_48: ratePercent < 6.59. */
    boolean rule48RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("6.59")) < 0;
    }

    /** RETENT_49: feeAmount >= 25000. */
    boolean rule49FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RETENT_50: amount > 25000. */
    boolean rule50Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RETENT_51: attempts >= 9. */
    boolean rule51Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 9;
    }

    /** RETENT_52: limitAmount < 250. */
    boolean rule52LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RETENT_53: term < 24. */
    boolean rule53Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 24;
    }

    /** RETENT_54: priority < 28. */
    boolean rule54Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 28;
    }

    /** RETENT_55: score > 29. */
    boolean rule55Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 29;
    }

    /** RETENT_56: ratePercent >= 18.77. */
    boolean rule56RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("18.77")) >= 0;
    }

    /** RETENT_57: feeAmount < 2500. */
    boolean rule57FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RETENT_58: amount >= 10000. */
    boolean rule58Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RETENT_59: attempts >= 23. */
    boolean rule59Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 23;
    }

    /** RETENT_60: limitAmount > 5000. */
    boolean rule60LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RETENT_61: term >= 35. */
    boolean rule61Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 35;
    }

    /** RETENT_62: priority < 27. */
    boolean rule62Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 27;
    }

    /** RETENT_63: score < 29. */
    boolean rule63Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 29;
    }

    /** RETENT_64: ratePercent >= 15.17. */
    boolean rule64RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("15.17")) >= 0;
    }

    /** RETENT_65: feeAmount > 250. */
    boolean rule65FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RETENT_66: amount > 250. */
    boolean rule66Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RETENT_67: attempts > 7. */
    boolean rule67Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 7;
    }

    /** RETENT_68: limitAmount < 1000. */
    boolean rule68LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RETENT_69: term >= 37. */
    boolean rule69Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 37;
    }

    /** RETENT_70: priority >= 34. */
    boolean rule70Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 34;
    }

    /** RETENT_71: score > 15. */
    boolean rule71Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 15;
    }

    /** RETENT_72: ratePercent > 21.43. */
    boolean rule72RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("21.43")) > 0;
    }

    /** RETENT_73: feeAmount < 5000. */
    boolean rule73FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RETENT_74: amount >= 1000. */
    boolean rule74Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RETENT_75: attempts >= 33. */
    boolean rule75Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 33;
    }

    /** RETENT_76: limitAmount >= 25000. */
    boolean rule76LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RETENT_77: term < 39. */
    boolean rule77Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 39;
    }

    /** RETENT_78: priority > 36. */
    boolean rule78Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 36;
    }

    /** RETENT_79: score < 3. */
    boolean rule79Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 3;
    }

    /** RETENT_80: ratePercent < 2.49. */
    boolean rule80RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("2.49")) < 0;
    }

    /** RETENT_81: feeAmount < 5000. */
    boolean rule81FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RETENT_82: amount >= 5000. */
    boolean rule82Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RETENT_83: attempts >= 8. */
    boolean rule83Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 8;
    }

    /** RETENT_84: limitAmount >= 250. */
    boolean rule84LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RETENT_85: term < 39. */
    boolean rule85Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 39;
    }

    /** RETENT_86: priority > 16. */
    boolean rule86Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 16;
    }

    /** RETENT_87: score > 3. */
    boolean rule87Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 3;
    }

    /** RETENT_88: ratePercent > 18.92. */
    boolean rule88RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("18.92")) > 0;
    }

    /** RETENT_89: feeAmount > 10000. */
    boolean rule89FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RETENT_90: amount > 500. */
    boolean rule90Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RETENT_91: attempts > 17. */
    boolean rule91Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 17;
    }

    /** RETENT_92: limitAmount < 10000. */
    boolean rule92LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RETENT_93: term < 40. */
    boolean rule93Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 40;
    }

    /** RETENT_94: priority > 32. */
    boolean rule94Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 32;
    }

    /** RETENT_95: score < 15. */
    boolean rule95Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 15;
    }

    /** RETENT_96: ratePercent >= 25.22. */
    boolean rule96RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("25.22")) >= 0;
    }

    /** RETENT_97: feeAmount > 1000. */
    boolean rule97FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }
}

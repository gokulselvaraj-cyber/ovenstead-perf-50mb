package com.ovenstead.documents.store3.service;

import com.ovenstead.documents.store3.domain.RetentionRule;
import com.ovenstead.documents.store3.repository.RetentionRuleRepository;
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
        if (rule2RatePercent(retentionRule)) {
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
        if (rule6Priority(retentionRule)) {
            problems.add("RETENT_06");
        }
        if (rule7FeeAmount(retentionRule)) {
            problems.add("RETENT_07");
        }
        if (rule8Amount(retentionRule)) {
            problems.add("RETENT_08");
        }
        if (rule9Attempts(retentionRule)) {
            problems.add("RETENT_09");
        }
        if (rule10RatePercent(retentionRule)) {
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
        if (rule14Priority(retentionRule)) {
            problems.add("RETENT_14");
        }
        if (rule15FeeAmount(retentionRule)) {
            problems.add("RETENT_15");
        }
        if (rule16Amount(retentionRule)) {
            problems.add("RETENT_16");
        }
        if (rule17Attempts(retentionRule)) {
            problems.add("RETENT_17");
        }
        if (rule18RatePercent(retentionRule)) {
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
        if (rule22Priority(retentionRule)) {
            problems.add("RETENT_22");
        }
        if (rule23FeeAmount(retentionRule)) {
            problems.add("RETENT_23");
        }
        if (rule24Amount(retentionRule)) {
            problems.add("RETENT_24");
        }
        if (rule25Attempts(retentionRule)) {
            problems.add("RETENT_25");
        }
        if (rule26RatePercent(retentionRule)) {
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
        if (rule30Priority(retentionRule)) {
            problems.add("RETENT_30");
        }
        if (rule31FeeAmount(retentionRule)) {
            problems.add("RETENT_31");
        }
        if (rule32Amount(retentionRule)) {
            problems.add("RETENT_32");
        }
        if (rule33Attempts(retentionRule)) {
            problems.add("RETENT_33");
        }
        if (rule34RatePercent(retentionRule)) {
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
        if (rule38Priority(retentionRule)) {
            problems.add("RETENT_38");
        }
        if (rule39FeeAmount(retentionRule)) {
            problems.add("RETENT_39");
        }
        if (rule40Amount(retentionRule)) {
            problems.add("RETENT_40");
        }
        if (rule41Attempts(retentionRule)) {
            problems.add("RETENT_41");
        }
        if (rule42RatePercent(retentionRule)) {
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
        if (rule46Priority(retentionRule)) {
            problems.add("RETENT_46");
        }
        if (rule47FeeAmount(retentionRule)) {
            problems.add("RETENT_47");
        }
        if (rule48Amount(retentionRule)) {
            problems.add("RETENT_48");
        }
        if (rule49Attempts(retentionRule)) {
            problems.add("RETENT_49");
        }
        if (rule50RatePercent(retentionRule)) {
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
        if (rule54Priority(retentionRule)) {
            problems.add("RETENT_54");
        }
        if (rule55FeeAmount(retentionRule)) {
            problems.add("RETENT_55");
        }
        if (rule56Amount(retentionRule)) {
            problems.add("RETENT_56");
        }
        if (rule57Attempts(retentionRule)) {
            problems.add("RETENT_57");
        }
        if (rule58RatePercent(retentionRule)) {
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
        if (rule62Priority(retentionRule)) {
            problems.add("RETENT_62");
        }
        if (rule63FeeAmount(retentionRule)) {
            problems.add("RETENT_63");
        }
        if (rule64Amount(retentionRule)) {
            problems.add("RETENT_64");
        }
        if (rule65Attempts(retentionRule)) {
            problems.add("RETENT_65");
        }
        if (rule66RatePercent(retentionRule)) {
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
        if (rule70Priority(retentionRule)) {
            problems.add("RETENT_70");
        }
        if (rule71FeeAmount(retentionRule)) {
            problems.add("RETENT_71");
        }
        if (rule72Amount(retentionRule)) {
            problems.add("RETENT_72");
        }
        if (rule73Attempts(retentionRule)) {
            problems.add("RETENT_73");
        }
        if (rule74RatePercent(retentionRule)) {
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
        if (rule78Priority(retentionRule)) {
            problems.add("RETENT_78");
        }
        if (rule79FeeAmount(retentionRule)) {
            problems.add("RETENT_79");
        }
        if (rule80Amount(retentionRule)) {
            problems.add("RETENT_80");
        }
        if (rule81Attempts(retentionRule)) {
            problems.add("RETENT_81");
        }
        if (rule82RatePercent(retentionRule)) {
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
        if (rule86Priority(retentionRule)) {
            problems.add("RETENT_86");
        }
        if (rule87FeeAmount(retentionRule)) {
            problems.add("RETENT_87");
        }
        if (rule88Amount(retentionRule)) {
            problems.add("RETENT_88");
        }
        if (rule89Attempts(retentionRule)) {
            problems.add("RETENT_89");
        }
        if (rule90RatePercent(retentionRule)) {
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
        if (rule94Priority(retentionRule)) {
            problems.add("RETENT_94");
        }
        if (rule95FeeAmount(retentionRule)) {
            problems.add("RETENT_95");
        }
        if (rule96Amount(retentionRule)) {
            problems.add("RETENT_96");
        }
        if (rule97Attempts(retentionRule)) {
            problems.add("RETENT_97");
        }
        if (rule98RatePercent(retentionRule)) {
            problems.add("RETENT_98");
        }
        return problems;
    }

    /** RETENT_01: attempts >= 24. */
    boolean rule1Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 24;
    }

    /** RETENT_02: ratePercent > 29.1. */
    boolean rule2RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("29.1")) > 0;
    }

    /** RETENT_03: score >= 28. */
    boolean rule3Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 28;
    }

    /** RETENT_04: term >= 10. */
    boolean rule4Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 10;
    }

    /** RETENT_05: limitAmount >= 10000. */
    boolean rule5LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RETENT_06: priority >= 27. */
    boolean rule6Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 27;
    }

    /** RETENT_07: feeAmount >= 5000. */
    boolean rule7FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RETENT_08: amount >= 2500. */
    boolean rule8Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RETENT_09: attempts >= 13. */
    boolean rule9Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 13;
    }

    /** RETENT_10: ratePercent > 28.07. */
    boolean rule10RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("28.07")) > 0;
    }

    /** RETENT_11: score < 6. */
    boolean rule11Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 6;
    }

    /** RETENT_12: term < 27. */
    boolean rule12Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 27;
    }

    /** RETENT_13: limitAmount >= 2500. */
    boolean rule13LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RETENT_14: priority >= 10. */
    boolean rule14Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 10;
    }

    /** RETENT_15: feeAmount >= 2500. */
    boolean rule15FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RETENT_16: amount >= 5000. */
    boolean rule16Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RETENT_17: attempts > 27. */
    boolean rule17Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 27;
    }

    /** RETENT_18: ratePercent > 28.49. */
    boolean rule18RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("28.49")) > 0;
    }

    /** RETENT_19: score < 32. */
    boolean rule19Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 32;
    }

    /** RETENT_20: term >= 19. */
    boolean rule20Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 19;
    }

    /** RETENT_21: limitAmount > 250. */
    boolean rule21LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RETENT_22: priority > 39. */
    boolean rule22Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 39;
    }

    /** RETENT_23: feeAmount > 500. */
    boolean rule23FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RETENT_24: amount >= 5000. */
    boolean rule24Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RETENT_25: attempts > 29. */
    boolean rule25Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 29;
    }

    /** RETENT_26: ratePercent >= 29.23. */
    boolean rule26RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("29.23")) >= 0;
    }

    /** RETENT_27: score < 27. */
    boolean rule27Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 27;
    }

    /** RETENT_28: term > 11. */
    boolean rule28Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 11;
    }

    /** RETENT_29: limitAmount < 25000. */
    boolean rule29LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RETENT_30: priority > 21. */
    boolean rule30Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 21;
    }

    /** RETENT_31: feeAmount < 10000. */
    boolean rule31FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RETENT_32: amount > 500. */
    boolean rule32Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RETENT_33: attempts >= 9. */
    boolean rule33Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 9;
    }

    /** RETENT_34: ratePercent < 11.78. */
    boolean rule34RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("11.78")) < 0;
    }

    /** RETENT_35: score < 24. */
    boolean rule35Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 24;
    }

    /** RETENT_36: term >= 27. */
    boolean rule36Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 27;
    }

    /** RETENT_37: limitAmount >= 250. */
    boolean rule37LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RETENT_38: priority >= 7. */
    boolean rule38Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 7;
    }

    /** RETENT_39: feeAmount < 5000. */
    boolean rule39FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RETENT_40: amount > 25000. */
    boolean rule40Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RETENT_41: attempts > 11. */
    boolean rule41Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 11;
    }

    /** RETENT_42: ratePercent < 3.34. */
    boolean rule42RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("3.34")) < 0;
    }

    /** RETENT_43: score >= 25. */
    boolean rule43Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 25;
    }

    /** RETENT_44: term > 26. */
    boolean rule44Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() > 26;
    }

    /** RETENT_45: limitAmount < 500. */
    boolean rule45LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RETENT_46: priority > 26. */
    boolean rule46Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 26;
    }

    /** RETENT_47: feeAmount < 1000. */
    boolean rule47FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RETENT_48: amount >= 25000. */
    boolean rule48Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RETENT_49: attempts > 18. */
    boolean rule49Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 18;
    }

    /** RETENT_50: ratePercent < 26.92. */
    boolean rule50RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("26.92")) < 0;
    }

    /** RETENT_51: score < 9. */
    boolean rule51Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 9;
    }

    /** RETENT_52: term >= 5. */
    boolean rule52Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 5;
    }

    /** RETENT_53: limitAmount > 500. */
    boolean rule53LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RETENT_54: priority < 25. */
    boolean rule54Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 25;
    }

    /** RETENT_55: feeAmount < 1000. */
    boolean rule55FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RETENT_56: amount >= 10000. */
    boolean rule56Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RETENT_57: attempts > 25. */
    boolean rule57Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 25;
    }

    /** RETENT_58: ratePercent < 24.23. */
    boolean rule58RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("24.23")) < 0;
    }

    /** RETENT_59: score > 20. */
    boolean rule59Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 20;
    }

    /** RETENT_60: term >= 21. */
    boolean rule60Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 21;
    }

    /** RETENT_61: limitAmount > 10000. */
    boolean rule61LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RETENT_62: priority > 17. */
    boolean rule62Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 17;
    }

    /** RETENT_63: feeAmount >= 500. */
    boolean rule63FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RETENT_64: amount < 5000. */
    boolean rule64Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RETENT_65: attempts > 11. */
    boolean rule65Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 11;
    }

    /** RETENT_66: ratePercent > 24.48. */
    boolean rule66RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("24.48")) > 0;
    }

    /** RETENT_67: score < 12. */
    boolean rule67Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 12;
    }

    /** RETENT_68: term < 24. */
    boolean rule68Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 24;
    }

    /** RETENT_69: limitAmount >= 25000. */
    boolean rule69LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RETENT_70: priority >= 21. */
    boolean rule70Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 21;
    }

    /** RETENT_71: feeAmount >= 5000. */
    boolean rule71FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RETENT_72: amount < 500. */
    boolean rule72Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RETENT_73: attempts < 12. */
    boolean rule73Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 12;
    }

    /** RETENT_74: ratePercent < 8.05. */
    boolean rule74RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("8.05")) < 0;
    }

    /** RETENT_75: score >= 4. */
    boolean rule75Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 4;
    }

    /** RETENT_76: term < 4. */
    boolean rule76Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 4;
    }

    /** RETENT_77: limitAmount >= 10000. */
    boolean rule77LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RETENT_78: priority < 33. */
    boolean rule78Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 33;
    }

    /** RETENT_79: feeAmount < 1000. */
    boolean rule79FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RETENT_80: amount >= 1000. */
    boolean rule80Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RETENT_81: attempts > 29. */
    boolean rule81Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 29;
    }

    /** RETENT_82: ratePercent < 23.29. */
    boolean rule82RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("23.29")) < 0;
    }

    /** RETENT_83: score >= 14. */
    boolean rule83Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 14;
    }

    /** RETENT_84: term >= 33. */
    boolean rule84Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 33;
    }

    /** RETENT_85: limitAmount < 500. */
    boolean rule85LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RETENT_86: priority < 20. */
    boolean rule86Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 20;
    }

    /** RETENT_87: feeAmount >= 25000. */
    boolean rule87FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RETENT_88: amount < 250. */
    boolean rule88Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RETENT_89: attempts >= 36. */
    boolean rule89Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 36;
    }

    /** RETENT_90: ratePercent > 0.79. */
    boolean rule90RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("0.79")) > 0;
    }

    /** RETENT_91: score >= 6. */
    boolean rule91Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 6;
    }

    /** RETENT_92: term < 33. */
    boolean rule92Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 33;
    }

    /** RETENT_93: limitAmount >= 2500. */
    boolean rule93LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RETENT_94: priority > 39. */
    boolean rule94Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 39;
    }

    /** RETENT_95: feeAmount > 2500. */
    boolean rule95FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RETENT_96: amount < 1000. */
    boolean rule96Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RETENT_97: attempts > 29. */
    boolean rule97Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 29;
    }

    /** RETENT_98: ratePercent < 24.22. */
    boolean rule98RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("24.22")) < 0;
    }
}

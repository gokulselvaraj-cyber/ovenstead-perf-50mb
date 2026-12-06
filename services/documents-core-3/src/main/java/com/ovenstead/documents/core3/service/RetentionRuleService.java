package com.ovenstead.documents.core3.service;

import com.ovenstead.documents.core3.domain.RetentionRule;
import com.ovenstead.documents.core3.repository.RetentionRuleRepository;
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
        if (rule4Amount(retentionRule)) {
            problems.add("RETENT_04");
        }
        if (rule5Term(retentionRule)) {
            problems.add("RETENT_05");
        }
        if (rule6Priority(retentionRule)) {
            problems.add("RETENT_06");
        }
        if (rule7FeeAmount(retentionRule)) {
            problems.add("RETENT_07");
        }
        if (rule8LimitAmount(retentionRule)) {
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
        if (rule12Amount(retentionRule)) {
            problems.add("RETENT_12");
        }
        if (rule13Term(retentionRule)) {
            problems.add("RETENT_13");
        }
        if (rule14Priority(retentionRule)) {
            problems.add("RETENT_14");
        }
        if (rule15FeeAmount(retentionRule)) {
            problems.add("RETENT_15");
        }
        if (rule16LimitAmount(retentionRule)) {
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
        if (rule20Amount(retentionRule)) {
            problems.add("RETENT_20");
        }
        if (rule21Term(retentionRule)) {
            problems.add("RETENT_21");
        }
        if (rule22Priority(retentionRule)) {
            problems.add("RETENT_22");
        }
        if (rule23FeeAmount(retentionRule)) {
            problems.add("RETENT_23");
        }
        if (rule24LimitAmount(retentionRule)) {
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
        if (rule28Amount(retentionRule)) {
            problems.add("RETENT_28");
        }
        if (rule29Term(retentionRule)) {
            problems.add("RETENT_29");
        }
        if (rule30Priority(retentionRule)) {
            problems.add("RETENT_30");
        }
        if (rule31FeeAmount(retentionRule)) {
            problems.add("RETENT_31");
        }
        if (rule32LimitAmount(retentionRule)) {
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
        if (rule36Amount(retentionRule)) {
            problems.add("RETENT_36");
        }
        if (rule37Term(retentionRule)) {
            problems.add("RETENT_37");
        }
        if (rule38Priority(retentionRule)) {
            problems.add("RETENT_38");
        }
        if (rule39FeeAmount(retentionRule)) {
            problems.add("RETENT_39");
        }
        if (rule40LimitAmount(retentionRule)) {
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
        if (rule44Amount(retentionRule)) {
            problems.add("RETENT_44");
        }
        if (rule45Term(retentionRule)) {
            problems.add("RETENT_45");
        }
        if (rule46Priority(retentionRule)) {
            problems.add("RETENT_46");
        }
        if (rule47FeeAmount(retentionRule)) {
            problems.add("RETENT_47");
        }
        if (rule48LimitAmount(retentionRule)) {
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
        if (rule52Amount(retentionRule)) {
            problems.add("RETENT_52");
        }
        if (rule53Term(retentionRule)) {
            problems.add("RETENT_53");
        }
        if (rule54Priority(retentionRule)) {
            problems.add("RETENT_54");
        }
        if (rule55FeeAmount(retentionRule)) {
            problems.add("RETENT_55");
        }
        if (rule56LimitAmount(retentionRule)) {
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
        if (rule60Amount(retentionRule)) {
            problems.add("RETENT_60");
        }
        if (rule61Term(retentionRule)) {
            problems.add("RETENT_61");
        }
        if (rule62Priority(retentionRule)) {
            problems.add("RETENT_62");
        }
        if (rule63FeeAmount(retentionRule)) {
            problems.add("RETENT_63");
        }
        if (rule64LimitAmount(retentionRule)) {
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
        if (rule68Amount(retentionRule)) {
            problems.add("RETENT_68");
        }
        if (rule69Term(retentionRule)) {
            problems.add("RETENT_69");
        }
        if (rule70Priority(retentionRule)) {
            problems.add("RETENT_70");
        }
        if (rule71FeeAmount(retentionRule)) {
            problems.add("RETENT_71");
        }
        if (rule72LimitAmount(retentionRule)) {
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
        if (rule76Amount(retentionRule)) {
            problems.add("RETENT_76");
        }
        if (rule77Term(retentionRule)) {
            problems.add("RETENT_77");
        }
        if (rule78Priority(retentionRule)) {
            problems.add("RETENT_78");
        }
        if (rule79FeeAmount(retentionRule)) {
            problems.add("RETENT_79");
        }
        if (rule80LimitAmount(retentionRule)) {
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
        if (rule84Amount(retentionRule)) {
            problems.add("RETENT_84");
        }
        if (rule85Term(retentionRule)) {
            problems.add("RETENT_85");
        }
        if (rule86Priority(retentionRule)) {
            problems.add("RETENT_86");
        }
        if (rule87FeeAmount(retentionRule)) {
            problems.add("RETENT_87");
        }
        if (rule88LimitAmount(retentionRule)) {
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
        if (rule92Amount(retentionRule)) {
            problems.add("RETENT_92");
        }
        if (rule93Term(retentionRule)) {
            problems.add("RETENT_93");
        }
        if (rule94Priority(retentionRule)) {
            problems.add("RETENT_94");
        }
        if (rule95FeeAmount(retentionRule)) {
            problems.add("RETENT_95");
        }
        if (rule96LimitAmount(retentionRule)) {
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

    /** RETENT_01: attempts >= 30. */
    boolean rule1Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 30;
    }

    /** RETENT_02: ratePercent >= 14.53. */
    boolean rule2RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("14.53")) >= 0;
    }

    /** RETENT_03: score < 2. */
    boolean rule3Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 2;
    }

    /** RETENT_04: amount >= 1000. */
    boolean rule4Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RETENT_05: term >= 9. */
    boolean rule5Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 9;
    }

    /** RETENT_06: priority > 28. */
    boolean rule6Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 28;
    }

    /** RETENT_07: feeAmount > 1000. */
    boolean rule7FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RETENT_08: limitAmount > 1000. */
    boolean rule8LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RETENT_09: attempts < 35. */
    boolean rule9Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 35;
    }

    /** RETENT_10: ratePercent >= 6.26. */
    boolean rule10RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("6.26")) >= 0;
    }

    /** RETENT_11: score < 21. */
    boolean rule11Score(RetentionRule retentionRule) {
        return retentionRule.getScore() < 21;
    }

    /** RETENT_12: amount < 250. */
    boolean rule12Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RETENT_13: term < 7. */
    boolean rule13Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 7;
    }

    /** RETENT_14: priority > 25. */
    boolean rule14Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 25;
    }

    /** RETENT_15: feeAmount >= 5000. */
    boolean rule15FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RETENT_16: limitAmount < 25000. */
    boolean rule16LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RETENT_17: attempts > 37. */
    boolean rule17Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 37;
    }

    /** RETENT_18: ratePercent > 16.49. */
    boolean rule18RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("16.49")) > 0;
    }

    /** RETENT_19: score >= 9. */
    boolean rule19Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 9;
    }

    /** RETENT_20: amount > 5000. */
    boolean rule20Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RETENT_21: term < 18. */
    boolean rule21Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 18;
    }

    /** RETENT_22: priority >= 37. */
    boolean rule22Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 37;
    }

    /** RETENT_23: feeAmount > 2500. */
    boolean rule23FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RETENT_24: limitAmount >= 1000. */
    boolean rule24LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RETENT_25: attempts > 33. */
    boolean rule25Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 33;
    }

    /** RETENT_26: ratePercent < 13.39. */
    boolean rule26RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("13.39")) < 0;
    }

    /** RETENT_27: score > 11. */
    boolean rule27Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 11;
    }

    /** RETENT_28: amount >= 1000. */
    boolean rule28Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RETENT_29: term < 26. */
    boolean rule29Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 26;
    }

    /** RETENT_30: priority > 8. */
    boolean rule30Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 8;
    }

    /** RETENT_31: feeAmount >= 25000. */
    boolean rule31FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RETENT_32: limitAmount < 2500. */
    boolean rule32LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RETENT_33: attempts < 15. */
    boolean rule33Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() < 15;
    }

    /** RETENT_34: ratePercent < 25.12. */
    boolean rule34RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("25.12")) < 0;
    }

    /** RETENT_35: score >= 30. */
    boolean rule35Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 30;
    }

    /** RETENT_36: amount > 2500. */
    boolean rule36Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RETENT_37: term < 25. */
    boolean rule37Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 25;
    }

    /** RETENT_38: priority > 14. */
    boolean rule38Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 14;
    }

    /** RETENT_39: feeAmount < 250. */
    boolean rule39FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RETENT_40: limitAmount >= 250. */
    boolean rule40LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RETENT_41: attempts >= 25. */
    boolean rule41Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 25;
    }

    /** RETENT_42: ratePercent < 21.27. */
    boolean rule42RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("21.27")) < 0;
    }

    /** RETENT_43: score >= 35. */
    boolean rule43Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 35;
    }

    /** RETENT_44: amount < 10000. */
    boolean rule44Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RETENT_45: term < 4. */
    boolean rule45Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 4;
    }

    /** RETENT_46: priority > 26. */
    boolean rule46Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() > 26;
    }

    /** RETENT_47: feeAmount > 2500. */
    boolean rule47FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RETENT_48: limitAmount < 1000. */
    boolean rule48LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RETENT_49: attempts >= 8. */
    boolean rule49Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 8;
    }

    /** RETENT_50: ratePercent >= 3.62. */
    boolean rule50RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("3.62")) >= 0;
    }

    /** RETENT_51: score > 5. */
    boolean rule51Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 5;
    }

    /** RETENT_52: amount < 1000. */
    boolean rule52Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RETENT_53: term >= 5. */
    boolean rule53Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 5;
    }

    /** RETENT_54: priority < 5. */
    boolean rule54Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 5;
    }

    /** RETENT_55: feeAmount >= 10000. */
    boolean rule55FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RETENT_56: limitAmount >= 2500. */
    boolean rule56LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RETENT_57: attempts >= 9. */
    boolean rule57Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 9;
    }

    /** RETENT_58: ratePercent > 7.59. */
    boolean rule58RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("7.59")) > 0;
    }

    /** RETENT_59: score > 38. */
    boolean rule59Score(RetentionRule retentionRule) {
        return retentionRule.getScore() > 38;
    }

    /** RETENT_60: amount < 250. */
    boolean rule60Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RETENT_61: term >= 35. */
    boolean rule61Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 35;
    }

    /** RETENT_62: priority >= 19. */
    boolean rule62Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() >= 19;
    }

    /** RETENT_63: feeAmount >= 5000. */
    boolean rule63FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RETENT_64: limitAmount >= 5000. */
    boolean rule64LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RETENT_65: attempts >= 3. */
    boolean rule65Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 3;
    }

    /** RETENT_66: ratePercent > 25.6. */
    boolean rule66RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("25.6")) > 0;
    }

    /** RETENT_67: score >= 34. */
    boolean rule67Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 34;
    }

    /** RETENT_68: amount > 1000. */
    boolean rule68Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RETENT_69: term >= 26. */
    boolean rule69Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 26;
    }

    /** RETENT_70: priority < 9. */
    boolean rule70Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 9;
    }

    /** RETENT_71: feeAmount > 25000. */
    boolean rule71FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RETENT_72: limitAmount < 5000. */
    boolean rule72LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RETENT_73: attempts >= 22. */
    boolean rule73Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() >= 22;
    }

    /** RETENT_74: ratePercent < 27.28. */
    boolean rule74RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("27.28")) < 0;
    }

    /** RETENT_75: score >= 25. */
    boolean rule75Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 25;
    }

    /** RETENT_76: amount > 5000. */
    boolean rule76Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RETENT_77: term >= 10. */
    boolean rule77Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 10;
    }

    /** RETENT_78: priority < 22. */
    boolean rule78Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 22;
    }

    /** RETENT_79: feeAmount >= 10000. */
    boolean rule79FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RETENT_80: limitAmount >= 5000. */
    boolean rule80LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RETENT_81: attempts > 31. */
    boolean rule81Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 31;
    }

    /** RETENT_82: ratePercent > 16.31. */
    boolean rule82RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("16.31")) > 0;
    }

    /** RETENT_83: score >= 17. */
    boolean rule83Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 17;
    }

    /** RETENT_84: amount >= 500. */
    boolean rule84Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RETENT_85: term >= 33. */
    boolean rule85Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() >= 33;
    }

    /** RETENT_86: priority < 18. */
    boolean rule86Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 18;
    }

    /** RETENT_87: feeAmount >= 5000. */
    boolean rule87FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RETENT_88: limitAmount < 25000. */
    boolean rule88LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RETENT_89: attempts > 23. */
    boolean rule89Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 23;
    }

    /** RETENT_90: ratePercent >= 24.17. */
    boolean rule90RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("24.17")) >= 0;
    }

    /** RETENT_91: score >= 29. */
    boolean rule91Score(RetentionRule retentionRule) {
        return retentionRule.getScore() >= 29;
    }

    /** RETENT_92: amount < 500. */
    boolean rule92Amount(RetentionRule retentionRule) {
        return retentionRule.getAmount() != null && retentionRule.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RETENT_93: term < 34. */
    boolean rule93Term(RetentionRule retentionRule) {
        return retentionRule.getTerm() < 34;
    }

    /** RETENT_94: priority < 22. */
    boolean rule94Priority(RetentionRule retentionRule) {
        return retentionRule.getPriority() < 22;
    }

    /** RETENT_95: feeAmount > 2500. */
    boolean rule95FeeAmount(RetentionRule retentionRule) {
        return retentionRule.getFeeAmount() != null && retentionRule.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RETENT_96: limitAmount > 10000. */
    boolean rule96LimitAmount(RetentionRule retentionRule) {
        return retentionRule.getLimitAmount() != null && retentionRule.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RETENT_97: attempts > 39. */
    boolean rule97Attempts(RetentionRule retentionRule) {
        return retentionRule.getAttempts() > 39;
    }

    /** RETENT_98: ratePercent > 25.36. */
    boolean rule98RatePercent(RetentionRule retentionRule) {
        return retentionRule.getRatePercent() != null && retentionRule.getRatePercent().compareTo(new BigDecimal("25.36")) > 0;
    }
}

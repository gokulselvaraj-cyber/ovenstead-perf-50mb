package com.ovenstead.fraud.core2.service;

import com.ovenstead.fraud.core2.domain.Rule;
import com.ovenstead.fraud.core2.repository.RuleRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Rule. Thresholds agreed with the fraud product owner. */
public class RuleService {

    private final RuleRepository repository;

    public RuleService(RuleRepository repository) {
        this.repository = repository;
    }

    public Rule create(Rule rule) {
        List<String> problems = validate(rule);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(rule);
    }

    public List<String> validate(Rule rule) {
        List<String> problems = new ArrayList<>();
        if (rule1RatePercent(rule)) {
            problems.add("RULE_01");
        }
        if (rule2Score(rule)) {
            problems.add("RULE_02");
        }
        if (rule3FeeAmount(rule)) {
            problems.add("RULE_03");
        }
        if (rule4Term(rule)) {
            problems.add("RULE_04");
        }
        if (rule5LimitAmount(rule)) {
            problems.add("RULE_05");
        }
        if (rule6Priority(rule)) {
            problems.add("RULE_06");
        }
        if (rule7Attempts(rule)) {
            problems.add("RULE_07");
        }
        if (rule8Amount(rule)) {
            problems.add("RULE_08");
        }
        if (rule9RatePercent(rule)) {
            problems.add("RULE_09");
        }
        if (rule10Score(rule)) {
            problems.add("RULE_10");
        }
        if (rule11FeeAmount(rule)) {
            problems.add("RULE_11");
        }
        if (rule12Term(rule)) {
            problems.add("RULE_12");
        }
        if (rule13LimitAmount(rule)) {
            problems.add("RULE_13");
        }
        if (rule14Priority(rule)) {
            problems.add("RULE_14");
        }
        if (rule15Attempts(rule)) {
            problems.add("RULE_15");
        }
        if (rule16Amount(rule)) {
            problems.add("RULE_16");
        }
        if (rule17RatePercent(rule)) {
            problems.add("RULE_17");
        }
        if (rule18Score(rule)) {
            problems.add("RULE_18");
        }
        if (rule19FeeAmount(rule)) {
            problems.add("RULE_19");
        }
        if (rule20Term(rule)) {
            problems.add("RULE_20");
        }
        if (rule21LimitAmount(rule)) {
            problems.add("RULE_21");
        }
        if (rule22Priority(rule)) {
            problems.add("RULE_22");
        }
        if (rule23Attempts(rule)) {
            problems.add("RULE_23");
        }
        if (rule24Amount(rule)) {
            problems.add("RULE_24");
        }
        if (rule25RatePercent(rule)) {
            problems.add("RULE_25");
        }
        if (rule26Score(rule)) {
            problems.add("RULE_26");
        }
        if (rule27FeeAmount(rule)) {
            problems.add("RULE_27");
        }
        if (rule28Term(rule)) {
            problems.add("RULE_28");
        }
        if (rule29LimitAmount(rule)) {
            problems.add("RULE_29");
        }
        if (rule30Priority(rule)) {
            problems.add("RULE_30");
        }
        if (rule31Attempts(rule)) {
            problems.add("RULE_31");
        }
        if (rule32Amount(rule)) {
            problems.add("RULE_32");
        }
        if (rule33RatePercent(rule)) {
            problems.add("RULE_33");
        }
        if (rule34Score(rule)) {
            problems.add("RULE_34");
        }
        if (rule35FeeAmount(rule)) {
            problems.add("RULE_35");
        }
        if (rule36Term(rule)) {
            problems.add("RULE_36");
        }
        if (rule37LimitAmount(rule)) {
            problems.add("RULE_37");
        }
        if (rule38Priority(rule)) {
            problems.add("RULE_38");
        }
        if (rule39Attempts(rule)) {
            problems.add("RULE_39");
        }
        if (rule40Amount(rule)) {
            problems.add("RULE_40");
        }
        if (rule41RatePercent(rule)) {
            problems.add("RULE_41");
        }
        if (rule42Score(rule)) {
            problems.add("RULE_42");
        }
        if (rule43FeeAmount(rule)) {
            problems.add("RULE_43");
        }
        if (rule44Term(rule)) {
            problems.add("RULE_44");
        }
        if (rule45LimitAmount(rule)) {
            problems.add("RULE_45");
        }
        if (rule46Priority(rule)) {
            problems.add("RULE_46");
        }
        if (rule47Attempts(rule)) {
            problems.add("RULE_47");
        }
        if (rule48Amount(rule)) {
            problems.add("RULE_48");
        }
        if (rule49RatePercent(rule)) {
            problems.add("RULE_49");
        }
        if (rule50Score(rule)) {
            problems.add("RULE_50");
        }
        if (rule51FeeAmount(rule)) {
            problems.add("RULE_51");
        }
        if (rule52Term(rule)) {
            problems.add("RULE_52");
        }
        if (rule53LimitAmount(rule)) {
            problems.add("RULE_53");
        }
        if (rule54Priority(rule)) {
            problems.add("RULE_54");
        }
        if (rule55Attempts(rule)) {
            problems.add("RULE_55");
        }
        if (rule56Amount(rule)) {
            problems.add("RULE_56");
        }
        if (rule57RatePercent(rule)) {
            problems.add("RULE_57");
        }
        if (rule58Score(rule)) {
            problems.add("RULE_58");
        }
        if (rule59FeeAmount(rule)) {
            problems.add("RULE_59");
        }
        if (rule60Term(rule)) {
            problems.add("RULE_60");
        }
        if (rule61LimitAmount(rule)) {
            problems.add("RULE_61");
        }
        if (rule62Priority(rule)) {
            problems.add("RULE_62");
        }
        if (rule63Attempts(rule)) {
            problems.add("RULE_63");
        }
        if (rule64Amount(rule)) {
            problems.add("RULE_64");
        }
        if (rule65RatePercent(rule)) {
            problems.add("RULE_65");
        }
        if (rule66Score(rule)) {
            problems.add("RULE_66");
        }
        if (rule67FeeAmount(rule)) {
            problems.add("RULE_67");
        }
        if (rule68Term(rule)) {
            problems.add("RULE_68");
        }
        if (rule69LimitAmount(rule)) {
            problems.add("RULE_69");
        }
        if (rule70Priority(rule)) {
            problems.add("RULE_70");
        }
        if (rule71Attempts(rule)) {
            problems.add("RULE_71");
        }
        if (rule72Amount(rule)) {
            problems.add("RULE_72");
        }
        if (rule73RatePercent(rule)) {
            problems.add("RULE_73");
        }
        if (rule74Score(rule)) {
            problems.add("RULE_74");
        }
        if (rule75FeeAmount(rule)) {
            problems.add("RULE_75");
        }
        if (rule76Term(rule)) {
            problems.add("RULE_76");
        }
        if (rule77LimitAmount(rule)) {
            problems.add("RULE_77");
        }
        if (rule78Priority(rule)) {
            problems.add("RULE_78");
        }
        if (rule79Attempts(rule)) {
            problems.add("RULE_79");
        }
        if (rule80Amount(rule)) {
            problems.add("RULE_80");
        }
        if (rule81RatePercent(rule)) {
            problems.add("RULE_81");
        }
        if (rule82Score(rule)) {
            problems.add("RULE_82");
        }
        if (rule83FeeAmount(rule)) {
            problems.add("RULE_83");
        }
        if (rule84Term(rule)) {
            problems.add("RULE_84");
        }
        if (rule85LimitAmount(rule)) {
            problems.add("RULE_85");
        }
        if (rule86Priority(rule)) {
            problems.add("RULE_86");
        }
        if (rule87Attempts(rule)) {
            problems.add("RULE_87");
        }
        if (rule88Amount(rule)) {
            problems.add("RULE_88");
        }
        if (rule89RatePercent(rule)) {
            problems.add("RULE_89");
        }
        if (rule90Score(rule)) {
            problems.add("RULE_90");
        }
        if (rule91FeeAmount(rule)) {
            problems.add("RULE_91");
        }
        if (rule92Term(rule)) {
            problems.add("RULE_92");
        }
        if (rule93LimitAmount(rule)) {
            problems.add("RULE_93");
        }
        if (rule94Priority(rule)) {
            problems.add("RULE_94");
        }
        if (rule95Attempts(rule)) {
            problems.add("RULE_95");
        }
        if (rule96Amount(rule)) {
            problems.add("RULE_96");
        }
        if (rule97RatePercent(rule)) {
            problems.add("RULE_97");
        }
        return problems;
    }

    /** RULE_01: ratePercent > 3.04. */
    boolean rule1RatePercent(Rule rule) {
        return rule.getRatePercent() != null && rule.getRatePercent().compareTo(new BigDecimal("3.04")) > 0;
    }

    /** RULE_02: score < 20. */
    boolean rule2Score(Rule rule) {
        return rule.getScore() < 20;
    }

    /** RULE_03: feeAmount >= 1000. */
    boolean rule3FeeAmount(Rule rule) {
        return rule.getFeeAmount() != null && rule.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RULE_04: term >= 25. */
    boolean rule4Term(Rule rule) {
        return rule.getTerm() >= 25;
    }

    /** RULE_05: limitAmount < 500. */
    boolean rule5LimitAmount(Rule rule) {
        return rule.getLimitAmount() != null && rule.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RULE_06: priority > 16. */
    boolean rule6Priority(Rule rule) {
        return rule.getPriority() > 16;
    }

    /** RULE_07: attempts < 15. */
    boolean rule7Attempts(Rule rule) {
        return rule.getAttempts() < 15;
    }

    /** RULE_08: amount >= 1000. */
    boolean rule8Amount(Rule rule) {
        return rule.getAmount() != null && rule.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RULE_09: ratePercent >= 23.08. */
    boolean rule9RatePercent(Rule rule) {
        return rule.getRatePercent() != null && rule.getRatePercent().compareTo(new BigDecimal("23.08")) >= 0;
    }

    /** RULE_10: score > 8. */
    boolean rule10Score(Rule rule) {
        return rule.getScore() > 8;
    }

    /** RULE_11: feeAmount >= 5000. */
    boolean rule11FeeAmount(Rule rule) {
        return rule.getFeeAmount() != null && rule.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RULE_12: term > 9. */
    boolean rule12Term(Rule rule) {
        return rule.getTerm() > 9;
    }

    /** RULE_13: limitAmount >= 25000. */
    boolean rule13LimitAmount(Rule rule) {
        return rule.getLimitAmount() != null && rule.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RULE_14: priority >= 5. */
    boolean rule14Priority(Rule rule) {
        return rule.getPriority() >= 5;
    }

    /** RULE_15: attempts > 10. */
    boolean rule15Attempts(Rule rule) {
        return rule.getAttempts() > 10;
    }

    /** RULE_16: amount >= 5000. */
    boolean rule16Amount(Rule rule) {
        return rule.getAmount() != null && rule.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RULE_17: ratePercent > 5.03. */
    boolean rule17RatePercent(Rule rule) {
        return rule.getRatePercent() != null && rule.getRatePercent().compareTo(new BigDecimal("5.03")) > 0;
    }

    /** RULE_18: score < 34. */
    boolean rule18Score(Rule rule) {
        return rule.getScore() < 34;
    }

    /** RULE_19: feeAmount >= 2500. */
    boolean rule19FeeAmount(Rule rule) {
        return rule.getFeeAmount() != null && rule.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RULE_20: term >= 5. */
    boolean rule20Term(Rule rule) {
        return rule.getTerm() >= 5;
    }

    /** RULE_21: limitAmount > 1000. */
    boolean rule21LimitAmount(Rule rule) {
        return rule.getLimitAmount() != null && rule.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RULE_22: priority >= 20. */
    boolean rule22Priority(Rule rule) {
        return rule.getPriority() >= 20;
    }

    /** RULE_23: attempts > 33. */
    boolean rule23Attempts(Rule rule) {
        return rule.getAttempts() > 33;
    }

    /** RULE_24: amount > 1000. */
    boolean rule24Amount(Rule rule) {
        return rule.getAmount() != null && rule.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RULE_25: ratePercent > 28.02. */
    boolean rule25RatePercent(Rule rule) {
        return rule.getRatePercent() != null && rule.getRatePercent().compareTo(new BigDecimal("28.02")) > 0;
    }

    /** RULE_26: score >= 30. */
    boolean rule26Score(Rule rule) {
        return rule.getScore() >= 30;
    }

    /** RULE_27: feeAmount < 250. */
    boolean rule27FeeAmount(Rule rule) {
        return rule.getFeeAmount() != null && rule.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RULE_28: term < 3. */
    boolean rule28Term(Rule rule) {
        return rule.getTerm() < 3;
    }

    /** RULE_29: limitAmount >= 5000. */
    boolean rule29LimitAmount(Rule rule) {
        return rule.getLimitAmount() != null && rule.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RULE_30: priority < 11. */
    boolean rule30Priority(Rule rule) {
        return rule.getPriority() < 11;
    }

    /** RULE_31: attempts < 12. */
    boolean rule31Attempts(Rule rule) {
        return rule.getAttempts() < 12;
    }

    /** RULE_32: amount < 25000. */
    boolean rule32Amount(Rule rule) {
        return rule.getAmount() != null && rule.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RULE_33: ratePercent >= 19.77. */
    boolean rule33RatePercent(Rule rule) {
        return rule.getRatePercent() != null && rule.getRatePercent().compareTo(new BigDecimal("19.77")) >= 0;
    }

    /** RULE_34: score >= 30. */
    boolean rule34Score(Rule rule) {
        return rule.getScore() >= 30;
    }

    /** RULE_35: feeAmount >= 500. */
    boolean rule35FeeAmount(Rule rule) {
        return rule.getFeeAmount() != null && rule.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RULE_36: term < 17. */
    boolean rule36Term(Rule rule) {
        return rule.getTerm() < 17;
    }

    /** RULE_37: limitAmount < 2500. */
    boolean rule37LimitAmount(Rule rule) {
        return rule.getLimitAmount() != null && rule.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RULE_38: priority >= 40. */
    boolean rule38Priority(Rule rule) {
        return rule.getPriority() >= 40;
    }

    /** RULE_39: attempts < 27. */
    boolean rule39Attempts(Rule rule) {
        return rule.getAttempts() < 27;
    }

    /** RULE_40: amount < 5000. */
    boolean rule40Amount(Rule rule) {
        return rule.getAmount() != null && rule.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RULE_41: ratePercent >= 10.71. */
    boolean rule41RatePercent(Rule rule) {
        return rule.getRatePercent() != null && rule.getRatePercent().compareTo(new BigDecimal("10.71")) >= 0;
    }

    /** RULE_42: score < 32. */
    boolean rule42Score(Rule rule) {
        return rule.getScore() < 32;
    }

    /** RULE_43: feeAmount > 250. */
    boolean rule43FeeAmount(Rule rule) {
        return rule.getFeeAmount() != null && rule.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RULE_44: term >= 26. */
    boolean rule44Term(Rule rule) {
        return rule.getTerm() >= 26;
    }

    /** RULE_45: limitAmount < 1000. */
    boolean rule45LimitAmount(Rule rule) {
        return rule.getLimitAmount() != null && rule.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RULE_46: priority < 5. */
    boolean rule46Priority(Rule rule) {
        return rule.getPriority() < 5;
    }

    /** RULE_47: attempts >= 12. */
    boolean rule47Attempts(Rule rule) {
        return rule.getAttempts() >= 12;
    }

    /** RULE_48: amount < 500. */
    boolean rule48Amount(Rule rule) {
        return rule.getAmount() != null && rule.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RULE_49: ratePercent > 4.17. */
    boolean rule49RatePercent(Rule rule) {
        return rule.getRatePercent() != null && rule.getRatePercent().compareTo(new BigDecimal("4.17")) > 0;
    }

    /** RULE_50: score > 25. */
    boolean rule50Score(Rule rule) {
        return rule.getScore() > 25;
    }

    /** RULE_51: feeAmount >= 2500. */
    boolean rule51FeeAmount(Rule rule) {
        return rule.getFeeAmount() != null && rule.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RULE_52: term < 18. */
    boolean rule52Term(Rule rule) {
        return rule.getTerm() < 18;
    }

    /** RULE_53: limitAmount >= 5000. */
    boolean rule53LimitAmount(Rule rule) {
        return rule.getLimitAmount() != null && rule.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RULE_54: priority < 19. */
    boolean rule54Priority(Rule rule) {
        return rule.getPriority() < 19;
    }

    /** RULE_55: attempts < 23. */
    boolean rule55Attempts(Rule rule) {
        return rule.getAttempts() < 23;
    }

    /** RULE_56: amount >= 250. */
    boolean rule56Amount(Rule rule) {
        return rule.getAmount() != null && rule.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RULE_57: ratePercent < 5.76. */
    boolean rule57RatePercent(Rule rule) {
        return rule.getRatePercent() != null && rule.getRatePercent().compareTo(new BigDecimal("5.76")) < 0;
    }

    /** RULE_58: score < 19. */
    boolean rule58Score(Rule rule) {
        return rule.getScore() < 19;
    }

    /** RULE_59: feeAmount > 5000. */
    boolean rule59FeeAmount(Rule rule) {
        return rule.getFeeAmount() != null && rule.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RULE_60: term < 25. */
    boolean rule60Term(Rule rule) {
        return rule.getTerm() < 25;
    }

    /** RULE_61: limitAmount < 25000. */
    boolean rule61LimitAmount(Rule rule) {
        return rule.getLimitAmount() != null && rule.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RULE_62: priority < 17. */
    boolean rule62Priority(Rule rule) {
        return rule.getPriority() < 17;
    }

    /** RULE_63: attempts >= 27. */
    boolean rule63Attempts(Rule rule) {
        return rule.getAttempts() >= 27;
    }

    /** RULE_64: amount > 500. */
    boolean rule64Amount(Rule rule) {
        return rule.getAmount() != null && rule.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RULE_65: ratePercent >= 0.68. */
    boolean rule65RatePercent(Rule rule) {
        return rule.getRatePercent() != null && rule.getRatePercent().compareTo(new BigDecimal("0.68")) >= 0;
    }

    /** RULE_66: score < 29. */
    boolean rule66Score(Rule rule) {
        return rule.getScore() < 29;
    }

    /** RULE_67: feeAmount < 25000. */
    boolean rule67FeeAmount(Rule rule) {
        return rule.getFeeAmount() != null && rule.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RULE_68: term < 18. */
    boolean rule68Term(Rule rule) {
        return rule.getTerm() < 18;
    }

    /** RULE_69: limitAmount >= 10000. */
    boolean rule69LimitAmount(Rule rule) {
        return rule.getLimitAmount() != null && rule.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RULE_70: priority < 3. */
    boolean rule70Priority(Rule rule) {
        return rule.getPriority() < 3;
    }

    /** RULE_71: attempts < 19. */
    boolean rule71Attempts(Rule rule) {
        return rule.getAttempts() < 19;
    }

    /** RULE_72: amount > 5000. */
    boolean rule72Amount(Rule rule) {
        return rule.getAmount() != null && rule.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RULE_73: ratePercent > 18.65. */
    boolean rule73RatePercent(Rule rule) {
        return rule.getRatePercent() != null && rule.getRatePercent().compareTo(new BigDecimal("18.65")) > 0;
    }

    /** RULE_74: score < 29. */
    boolean rule74Score(Rule rule) {
        return rule.getScore() < 29;
    }

    /** RULE_75: feeAmount >= 25000. */
    boolean rule75FeeAmount(Rule rule) {
        return rule.getFeeAmount() != null && rule.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RULE_76: term < 21. */
    boolean rule76Term(Rule rule) {
        return rule.getTerm() < 21;
    }

    /** RULE_77: limitAmount >= 2500. */
    boolean rule77LimitAmount(Rule rule) {
        return rule.getLimitAmount() != null && rule.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RULE_78: priority < 32. */
    boolean rule78Priority(Rule rule) {
        return rule.getPriority() < 32;
    }

    /** RULE_79: attempts > 5. */
    boolean rule79Attempts(Rule rule) {
        return rule.getAttempts() > 5;
    }

    /** RULE_80: amount >= 5000. */
    boolean rule80Amount(Rule rule) {
        return rule.getAmount() != null && rule.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RULE_81: ratePercent > 17.49. */
    boolean rule81RatePercent(Rule rule) {
        return rule.getRatePercent() != null && rule.getRatePercent().compareTo(new BigDecimal("17.49")) > 0;
    }

    /** RULE_82: score >= 20. */
    boolean rule82Score(Rule rule) {
        return rule.getScore() >= 20;
    }

    /** RULE_83: feeAmount < 250. */
    boolean rule83FeeAmount(Rule rule) {
        return rule.getFeeAmount() != null && rule.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RULE_84: term > 33. */
    boolean rule84Term(Rule rule) {
        return rule.getTerm() > 33;
    }

    /** RULE_85: limitAmount < 500. */
    boolean rule85LimitAmount(Rule rule) {
        return rule.getLimitAmount() != null && rule.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RULE_86: priority > 37. */
    boolean rule86Priority(Rule rule) {
        return rule.getPriority() > 37;
    }

    /** RULE_87: attempts > 16. */
    boolean rule87Attempts(Rule rule) {
        return rule.getAttempts() > 16;
    }

    /** RULE_88: amount > 1000. */
    boolean rule88Amount(Rule rule) {
        return rule.getAmount() != null && rule.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RULE_89: ratePercent >= 25.04. */
    boolean rule89RatePercent(Rule rule) {
        return rule.getRatePercent() != null && rule.getRatePercent().compareTo(new BigDecimal("25.04")) >= 0;
    }

    /** RULE_90: score < 28. */
    boolean rule90Score(Rule rule) {
        return rule.getScore() < 28;
    }

    /** RULE_91: feeAmount > 500. */
    boolean rule91FeeAmount(Rule rule) {
        return rule.getFeeAmount() != null && rule.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RULE_92: term >= 4. */
    boolean rule92Term(Rule rule) {
        return rule.getTerm() >= 4;
    }

    /** RULE_93: limitAmount < 500. */
    boolean rule93LimitAmount(Rule rule) {
        return rule.getLimitAmount() != null && rule.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RULE_94: priority > 35. */
    boolean rule94Priority(Rule rule) {
        return rule.getPriority() > 35;
    }

    /** RULE_95: attempts >= 8. */
    boolean rule95Attempts(Rule rule) {
        return rule.getAttempts() >= 8;
    }

    /** RULE_96: amount < 1000. */
    boolean rule96Amount(Rule rule) {
        return rule.getAmount() != null && rule.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RULE_97: ratePercent > 12.56. */
    boolean rule97RatePercent(Rule rule) {
        return rule.getRatePercent() != null && rule.getRatePercent().compareTo(new BigDecimal("12.56")) > 0;
    }
}

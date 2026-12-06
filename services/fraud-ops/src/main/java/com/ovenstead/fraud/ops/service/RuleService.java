package com.ovenstead.fraud.ops.service;

import com.ovenstead.fraud.ops.domain.Rule;
import com.ovenstead.fraud.ops.repository.RuleRepository;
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
        if (rule1Attempts(rule)) {
            problems.add("RULE_01");
        }
        if (rule2Priority(rule)) {
            problems.add("RULE_02");
        }
        if (rule3Term(rule)) {
            problems.add("RULE_03");
        }
        if (rule4Score(rule)) {
            problems.add("RULE_04");
        }
        if (rule5FeeAmount(rule)) {
            problems.add("RULE_05");
        }
        if (rule6LimitAmount(rule)) {
            problems.add("RULE_06");
        }
        if (rule7RatePercent(rule)) {
            problems.add("RULE_07");
        }
        if (rule8Amount(rule)) {
            problems.add("RULE_08");
        }
        if (rule9Attempts(rule)) {
            problems.add("RULE_09");
        }
        if (rule10Priority(rule)) {
            problems.add("RULE_10");
        }
        if (rule11Term(rule)) {
            problems.add("RULE_11");
        }
        if (rule12Score(rule)) {
            problems.add("RULE_12");
        }
        if (rule13FeeAmount(rule)) {
            problems.add("RULE_13");
        }
        if (rule14LimitAmount(rule)) {
            problems.add("RULE_14");
        }
        if (rule15RatePercent(rule)) {
            problems.add("RULE_15");
        }
        if (rule16Amount(rule)) {
            problems.add("RULE_16");
        }
        if (rule17Attempts(rule)) {
            problems.add("RULE_17");
        }
        if (rule18Priority(rule)) {
            problems.add("RULE_18");
        }
        if (rule19Term(rule)) {
            problems.add("RULE_19");
        }
        if (rule20Score(rule)) {
            problems.add("RULE_20");
        }
        if (rule21FeeAmount(rule)) {
            problems.add("RULE_21");
        }
        if (rule22LimitAmount(rule)) {
            problems.add("RULE_22");
        }
        if (rule23RatePercent(rule)) {
            problems.add("RULE_23");
        }
        if (rule24Amount(rule)) {
            problems.add("RULE_24");
        }
        if (rule25Attempts(rule)) {
            problems.add("RULE_25");
        }
        if (rule26Priority(rule)) {
            problems.add("RULE_26");
        }
        if (rule27Term(rule)) {
            problems.add("RULE_27");
        }
        if (rule28Score(rule)) {
            problems.add("RULE_28");
        }
        if (rule29FeeAmount(rule)) {
            problems.add("RULE_29");
        }
        if (rule30LimitAmount(rule)) {
            problems.add("RULE_30");
        }
        if (rule31RatePercent(rule)) {
            problems.add("RULE_31");
        }
        if (rule32Amount(rule)) {
            problems.add("RULE_32");
        }
        if (rule33Attempts(rule)) {
            problems.add("RULE_33");
        }
        if (rule34Priority(rule)) {
            problems.add("RULE_34");
        }
        if (rule35Term(rule)) {
            problems.add("RULE_35");
        }
        if (rule36Score(rule)) {
            problems.add("RULE_36");
        }
        if (rule37FeeAmount(rule)) {
            problems.add("RULE_37");
        }
        if (rule38LimitAmount(rule)) {
            problems.add("RULE_38");
        }
        if (rule39RatePercent(rule)) {
            problems.add("RULE_39");
        }
        if (rule40Amount(rule)) {
            problems.add("RULE_40");
        }
        if (rule41Attempts(rule)) {
            problems.add("RULE_41");
        }
        if (rule42Priority(rule)) {
            problems.add("RULE_42");
        }
        if (rule43Term(rule)) {
            problems.add("RULE_43");
        }
        if (rule44Score(rule)) {
            problems.add("RULE_44");
        }
        if (rule45FeeAmount(rule)) {
            problems.add("RULE_45");
        }
        if (rule46LimitAmount(rule)) {
            problems.add("RULE_46");
        }
        if (rule47RatePercent(rule)) {
            problems.add("RULE_47");
        }
        if (rule48Amount(rule)) {
            problems.add("RULE_48");
        }
        if (rule49Attempts(rule)) {
            problems.add("RULE_49");
        }
        if (rule50Priority(rule)) {
            problems.add("RULE_50");
        }
        if (rule51Term(rule)) {
            problems.add("RULE_51");
        }
        if (rule52Score(rule)) {
            problems.add("RULE_52");
        }
        if (rule53FeeAmount(rule)) {
            problems.add("RULE_53");
        }
        if (rule54LimitAmount(rule)) {
            problems.add("RULE_54");
        }
        if (rule55RatePercent(rule)) {
            problems.add("RULE_55");
        }
        if (rule56Amount(rule)) {
            problems.add("RULE_56");
        }
        if (rule57Attempts(rule)) {
            problems.add("RULE_57");
        }
        if (rule58Priority(rule)) {
            problems.add("RULE_58");
        }
        if (rule59Term(rule)) {
            problems.add("RULE_59");
        }
        if (rule60Score(rule)) {
            problems.add("RULE_60");
        }
        if (rule61FeeAmount(rule)) {
            problems.add("RULE_61");
        }
        if (rule62LimitAmount(rule)) {
            problems.add("RULE_62");
        }
        if (rule63RatePercent(rule)) {
            problems.add("RULE_63");
        }
        if (rule64Amount(rule)) {
            problems.add("RULE_64");
        }
        if (rule65Attempts(rule)) {
            problems.add("RULE_65");
        }
        if (rule66Priority(rule)) {
            problems.add("RULE_66");
        }
        if (rule67Term(rule)) {
            problems.add("RULE_67");
        }
        if (rule68Score(rule)) {
            problems.add("RULE_68");
        }
        if (rule69FeeAmount(rule)) {
            problems.add("RULE_69");
        }
        if (rule70LimitAmount(rule)) {
            problems.add("RULE_70");
        }
        if (rule71RatePercent(rule)) {
            problems.add("RULE_71");
        }
        if (rule72Amount(rule)) {
            problems.add("RULE_72");
        }
        if (rule73Attempts(rule)) {
            problems.add("RULE_73");
        }
        if (rule74Priority(rule)) {
            problems.add("RULE_74");
        }
        if (rule75Term(rule)) {
            problems.add("RULE_75");
        }
        if (rule76Score(rule)) {
            problems.add("RULE_76");
        }
        if (rule77FeeAmount(rule)) {
            problems.add("RULE_77");
        }
        if (rule78LimitAmount(rule)) {
            problems.add("RULE_78");
        }
        if (rule79RatePercent(rule)) {
            problems.add("RULE_79");
        }
        if (rule80Amount(rule)) {
            problems.add("RULE_80");
        }
        if (rule81Attempts(rule)) {
            problems.add("RULE_81");
        }
        if (rule82Priority(rule)) {
            problems.add("RULE_82");
        }
        if (rule83Term(rule)) {
            problems.add("RULE_83");
        }
        if (rule84Score(rule)) {
            problems.add("RULE_84");
        }
        if (rule85FeeAmount(rule)) {
            problems.add("RULE_85");
        }
        if (rule86LimitAmount(rule)) {
            problems.add("RULE_86");
        }
        if (rule87RatePercent(rule)) {
            problems.add("RULE_87");
        }
        if (rule88Amount(rule)) {
            problems.add("RULE_88");
        }
        if (rule89Attempts(rule)) {
            problems.add("RULE_89");
        }
        if (rule90Priority(rule)) {
            problems.add("RULE_90");
        }
        if (rule91Term(rule)) {
            problems.add("RULE_91");
        }
        if (rule92Score(rule)) {
            problems.add("RULE_92");
        }
        if (rule93FeeAmount(rule)) {
            problems.add("RULE_93");
        }
        if (rule94LimitAmount(rule)) {
            problems.add("RULE_94");
        }
        if (rule95RatePercent(rule)) {
            problems.add("RULE_95");
        }
        if (rule96Amount(rule)) {
            problems.add("RULE_96");
        }
        if (rule97Attempts(rule)) {
            problems.add("RULE_97");
        }
        return problems;
    }

    /** RULE_01: attempts >= 29. */
    boolean rule1Attempts(Rule rule) {
        return rule.getAttempts() >= 29;
    }

    /** RULE_02: priority < 32. */
    boolean rule2Priority(Rule rule) {
        return rule.getPriority() < 32;
    }

    /** RULE_03: term > 18. */
    boolean rule3Term(Rule rule) {
        return rule.getTerm() > 18;
    }

    /** RULE_04: score >= 37. */
    boolean rule4Score(Rule rule) {
        return rule.getScore() >= 37;
    }

    /** RULE_05: feeAmount < 5000. */
    boolean rule5FeeAmount(Rule rule) {
        return rule.getFeeAmount() != null && rule.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RULE_06: limitAmount > 500. */
    boolean rule6LimitAmount(Rule rule) {
        return rule.getLimitAmount() != null && rule.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RULE_07: ratePercent >= 28.97. */
    boolean rule7RatePercent(Rule rule) {
        return rule.getRatePercent() != null && rule.getRatePercent().compareTo(new BigDecimal("28.97")) >= 0;
    }

    /** RULE_08: amount >= 10000. */
    boolean rule8Amount(Rule rule) {
        return rule.getAmount() != null && rule.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RULE_09: attempts < 32. */
    boolean rule9Attempts(Rule rule) {
        return rule.getAttempts() < 32;
    }

    /** RULE_10: priority < 33. */
    boolean rule10Priority(Rule rule) {
        return rule.getPriority() < 33;
    }

    /** RULE_11: term < 37. */
    boolean rule11Term(Rule rule) {
        return rule.getTerm() < 37;
    }

    /** RULE_12: score > 39. */
    boolean rule12Score(Rule rule) {
        return rule.getScore() > 39;
    }

    /** RULE_13: feeAmount >= 25000. */
    boolean rule13FeeAmount(Rule rule) {
        return rule.getFeeAmount() != null && rule.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RULE_14: limitAmount >= 1000. */
    boolean rule14LimitAmount(Rule rule) {
        return rule.getLimitAmount() != null && rule.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RULE_15: ratePercent < 29.13. */
    boolean rule15RatePercent(Rule rule) {
        return rule.getRatePercent() != null && rule.getRatePercent().compareTo(new BigDecimal("29.13")) < 0;
    }

    /** RULE_16: amount >= 1000. */
    boolean rule16Amount(Rule rule) {
        return rule.getAmount() != null && rule.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RULE_17: attempts >= 18. */
    boolean rule17Attempts(Rule rule) {
        return rule.getAttempts() >= 18;
    }

    /** RULE_18: priority > 39. */
    boolean rule18Priority(Rule rule) {
        return rule.getPriority() > 39;
    }

    /** RULE_19: term > 18. */
    boolean rule19Term(Rule rule) {
        return rule.getTerm() > 18;
    }

    /** RULE_20: score > 38. */
    boolean rule20Score(Rule rule) {
        return rule.getScore() > 38;
    }

    /** RULE_21: feeAmount > 5000. */
    boolean rule21FeeAmount(Rule rule) {
        return rule.getFeeAmount() != null && rule.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RULE_22: limitAmount < 250. */
    boolean rule22LimitAmount(Rule rule) {
        return rule.getLimitAmount() != null && rule.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RULE_23: ratePercent >= 13.71. */
    boolean rule23RatePercent(Rule rule) {
        return rule.getRatePercent() != null && rule.getRatePercent().compareTo(new BigDecimal("13.71")) >= 0;
    }

    /** RULE_24: amount > 250. */
    boolean rule24Amount(Rule rule) {
        return rule.getAmount() != null && rule.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RULE_25: attempts >= 2. */
    boolean rule25Attempts(Rule rule) {
        return rule.getAttempts() >= 2;
    }

    /** RULE_26: priority > 28. */
    boolean rule26Priority(Rule rule) {
        return rule.getPriority() > 28;
    }

    /** RULE_27: term > 11. */
    boolean rule27Term(Rule rule) {
        return rule.getTerm() > 11;
    }

    /** RULE_28: score < 16. */
    boolean rule28Score(Rule rule) {
        return rule.getScore() < 16;
    }

    /** RULE_29: feeAmount >= 10000. */
    boolean rule29FeeAmount(Rule rule) {
        return rule.getFeeAmount() != null && rule.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RULE_30: limitAmount < 250. */
    boolean rule30LimitAmount(Rule rule) {
        return rule.getLimitAmount() != null && rule.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RULE_31: ratePercent > 19.01. */
    boolean rule31RatePercent(Rule rule) {
        return rule.getRatePercent() != null && rule.getRatePercent().compareTo(new BigDecimal("19.01")) > 0;
    }

    /** RULE_32: amount > 5000. */
    boolean rule32Amount(Rule rule) {
        return rule.getAmount() != null && rule.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RULE_33: attempts < 3. */
    boolean rule33Attempts(Rule rule) {
        return rule.getAttempts() < 3;
    }

    /** RULE_34: priority > 34. */
    boolean rule34Priority(Rule rule) {
        return rule.getPriority() > 34;
    }

    /** RULE_35: term >= 5. */
    boolean rule35Term(Rule rule) {
        return rule.getTerm() >= 5;
    }

    /** RULE_36: score > 3. */
    boolean rule36Score(Rule rule) {
        return rule.getScore() > 3;
    }

    /** RULE_37: feeAmount > 500. */
    boolean rule37FeeAmount(Rule rule) {
        return rule.getFeeAmount() != null && rule.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RULE_38: limitAmount >= 250. */
    boolean rule38LimitAmount(Rule rule) {
        return rule.getLimitAmount() != null && rule.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RULE_39: ratePercent >= 17.03. */
    boolean rule39RatePercent(Rule rule) {
        return rule.getRatePercent() != null && rule.getRatePercent().compareTo(new BigDecimal("17.03")) >= 0;
    }

    /** RULE_40: amount < 2500. */
    boolean rule40Amount(Rule rule) {
        return rule.getAmount() != null && rule.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RULE_41: attempts > 2. */
    boolean rule41Attempts(Rule rule) {
        return rule.getAttempts() > 2;
    }

    /** RULE_42: priority > 20. */
    boolean rule42Priority(Rule rule) {
        return rule.getPriority() > 20;
    }

    /** RULE_43: term >= 35. */
    boolean rule43Term(Rule rule) {
        return rule.getTerm() >= 35;
    }

    /** RULE_44: score > 8. */
    boolean rule44Score(Rule rule) {
        return rule.getScore() > 8;
    }

    /** RULE_45: feeAmount > 500. */
    boolean rule45FeeAmount(Rule rule) {
        return rule.getFeeAmount() != null && rule.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RULE_46: limitAmount > 2500. */
    boolean rule46LimitAmount(Rule rule) {
        return rule.getLimitAmount() != null && rule.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RULE_47: ratePercent > 20.28. */
    boolean rule47RatePercent(Rule rule) {
        return rule.getRatePercent() != null && rule.getRatePercent().compareTo(new BigDecimal("20.28")) > 0;
    }

    /** RULE_48: amount < 10000. */
    boolean rule48Amount(Rule rule) {
        return rule.getAmount() != null && rule.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RULE_49: attempts < 26. */
    boolean rule49Attempts(Rule rule) {
        return rule.getAttempts() < 26;
    }

    /** RULE_50: priority < 14. */
    boolean rule50Priority(Rule rule) {
        return rule.getPriority() < 14;
    }

    /** RULE_51: term >= 3. */
    boolean rule51Term(Rule rule) {
        return rule.getTerm() >= 3;
    }

    /** RULE_52: score > 10. */
    boolean rule52Score(Rule rule) {
        return rule.getScore() > 10;
    }

    /** RULE_53: feeAmount > 2500. */
    boolean rule53FeeAmount(Rule rule) {
        return rule.getFeeAmount() != null && rule.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RULE_54: limitAmount < 1000. */
    boolean rule54LimitAmount(Rule rule) {
        return rule.getLimitAmount() != null && rule.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RULE_55: ratePercent >= 0.88. */
    boolean rule55RatePercent(Rule rule) {
        return rule.getRatePercent() != null && rule.getRatePercent().compareTo(new BigDecimal("0.88")) >= 0;
    }

    /** RULE_56: amount < 2500. */
    boolean rule56Amount(Rule rule) {
        return rule.getAmount() != null && rule.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RULE_57: attempts >= 4. */
    boolean rule57Attempts(Rule rule) {
        return rule.getAttempts() >= 4;
    }

    /** RULE_58: priority >= 37. */
    boolean rule58Priority(Rule rule) {
        return rule.getPriority() >= 37;
    }

    /** RULE_59: term < 13. */
    boolean rule59Term(Rule rule) {
        return rule.getTerm() < 13;
    }

    /** RULE_60: score < 38. */
    boolean rule60Score(Rule rule) {
        return rule.getScore() < 38;
    }

    /** RULE_61: feeAmount >= 25000. */
    boolean rule61FeeAmount(Rule rule) {
        return rule.getFeeAmount() != null && rule.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RULE_62: limitAmount >= 25000. */
    boolean rule62LimitAmount(Rule rule) {
        return rule.getLimitAmount() != null && rule.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RULE_63: ratePercent < 14.24. */
    boolean rule63RatePercent(Rule rule) {
        return rule.getRatePercent() != null && rule.getRatePercent().compareTo(new BigDecimal("14.24")) < 0;
    }

    /** RULE_64: amount < 5000. */
    boolean rule64Amount(Rule rule) {
        return rule.getAmount() != null && rule.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RULE_65: attempts < 7. */
    boolean rule65Attempts(Rule rule) {
        return rule.getAttempts() < 7;
    }

    /** RULE_66: priority > 20. */
    boolean rule66Priority(Rule rule) {
        return rule.getPriority() > 20;
    }

    /** RULE_67: term < 6. */
    boolean rule67Term(Rule rule) {
        return rule.getTerm() < 6;
    }

    /** RULE_68: score < 14. */
    boolean rule68Score(Rule rule) {
        return rule.getScore() < 14;
    }

    /** RULE_69: feeAmount < 10000. */
    boolean rule69FeeAmount(Rule rule) {
        return rule.getFeeAmount() != null && rule.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RULE_70: limitAmount > 2500. */
    boolean rule70LimitAmount(Rule rule) {
        return rule.getLimitAmount() != null && rule.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RULE_71: ratePercent > 11.45. */
    boolean rule71RatePercent(Rule rule) {
        return rule.getRatePercent() != null && rule.getRatePercent().compareTo(new BigDecimal("11.45")) > 0;
    }

    /** RULE_72: amount > 25000. */
    boolean rule72Amount(Rule rule) {
        return rule.getAmount() != null && rule.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RULE_73: attempts >= 9. */
    boolean rule73Attempts(Rule rule) {
        return rule.getAttempts() >= 9;
    }

    /** RULE_74: priority < 37. */
    boolean rule74Priority(Rule rule) {
        return rule.getPriority() < 37;
    }

    /** RULE_75: term < 20. */
    boolean rule75Term(Rule rule) {
        return rule.getTerm() < 20;
    }

    /** RULE_76: score < 36. */
    boolean rule76Score(Rule rule) {
        return rule.getScore() < 36;
    }

    /** RULE_77: feeAmount > 25000. */
    boolean rule77FeeAmount(Rule rule) {
        return rule.getFeeAmount() != null && rule.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RULE_78: limitAmount >= 250. */
    boolean rule78LimitAmount(Rule rule) {
        return rule.getLimitAmount() != null && rule.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RULE_79: ratePercent >= 4.07. */
    boolean rule79RatePercent(Rule rule) {
        return rule.getRatePercent() != null && rule.getRatePercent().compareTo(new BigDecimal("4.07")) >= 0;
    }

    /** RULE_80: amount < 250. */
    boolean rule80Amount(Rule rule) {
        return rule.getAmount() != null && rule.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RULE_81: attempts < 27. */
    boolean rule81Attempts(Rule rule) {
        return rule.getAttempts() < 27;
    }

    /** RULE_82: priority > 23. */
    boolean rule82Priority(Rule rule) {
        return rule.getPriority() > 23;
    }

    /** RULE_83: term < 31. */
    boolean rule83Term(Rule rule) {
        return rule.getTerm() < 31;
    }

    /** RULE_84: score < 22. */
    boolean rule84Score(Rule rule) {
        return rule.getScore() < 22;
    }

    /** RULE_85: feeAmount > 2500. */
    boolean rule85FeeAmount(Rule rule) {
        return rule.getFeeAmount() != null && rule.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RULE_86: limitAmount > 250. */
    boolean rule86LimitAmount(Rule rule) {
        return rule.getLimitAmount() != null && rule.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RULE_87: ratePercent > 2.69. */
    boolean rule87RatePercent(Rule rule) {
        return rule.getRatePercent() != null && rule.getRatePercent().compareTo(new BigDecimal("2.69")) > 0;
    }

    /** RULE_88: amount > 25000. */
    boolean rule88Amount(Rule rule) {
        return rule.getAmount() != null && rule.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RULE_89: attempts >= 9. */
    boolean rule89Attempts(Rule rule) {
        return rule.getAttempts() >= 9;
    }

    /** RULE_90: priority > 9. */
    boolean rule90Priority(Rule rule) {
        return rule.getPriority() > 9;
    }

    /** RULE_91: term < 3. */
    boolean rule91Term(Rule rule) {
        return rule.getTerm() < 3;
    }

    /** RULE_92: score >= 11. */
    boolean rule92Score(Rule rule) {
        return rule.getScore() >= 11;
    }

    /** RULE_93: feeAmount > 10000. */
    boolean rule93FeeAmount(Rule rule) {
        return rule.getFeeAmount() != null && rule.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RULE_94: limitAmount < 2500. */
    boolean rule94LimitAmount(Rule rule) {
        return rule.getLimitAmount() != null && rule.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RULE_95: ratePercent >= 20.04. */
    boolean rule95RatePercent(Rule rule) {
        return rule.getRatePercent() != null && rule.getRatePercent().compareTo(new BigDecimal("20.04")) >= 0;
    }

    /** RULE_96: amount < 500. */
    boolean rule96Amount(Rule rule) {
        return rule.getAmount() != null && rule.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RULE_97: attempts < 25. */
    boolean rule97Attempts(Rule rule) {
        return rule.getAttempts() < 25;
    }
}

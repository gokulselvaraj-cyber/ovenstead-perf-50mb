package com.ovenstead.insurance.rules.service;

import com.ovenstead.insurance.rules.domain.Policy;
import com.ovenstead.insurance.rules.repository.PolicyRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Policy. Thresholds agreed with the insurance product owner. */
public class PolicyService {

    private final PolicyRepository repository;

    public PolicyService(PolicyRepository repository) {
        this.repository = repository;
    }

    public Policy create(Policy policy) {
        List<String> problems = validate(policy);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(policy);
    }

    public List<String> validate(Policy policy) {
        List<String> problems = new ArrayList<>();
        if (rule1Term(policy)) {
            problems.add("POLICY_01");
        }
        if (rule2FeeAmount(policy)) {
            problems.add("POLICY_02");
        }
        if (rule3Priority(policy)) {
            problems.add("POLICY_03");
        }
        if (rule4Score(policy)) {
            problems.add("POLICY_04");
        }
        if (rule5RatePercent(policy)) {
            problems.add("POLICY_05");
        }
        if (rule6Attempts(policy)) {
            problems.add("POLICY_06");
        }
        if (rule7Amount(policy)) {
            problems.add("POLICY_07");
        }
        if (rule8LimitAmount(policy)) {
            problems.add("POLICY_08");
        }
        if (rule9Term(policy)) {
            problems.add("POLICY_09");
        }
        if (rule10FeeAmount(policy)) {
            problems.add("POLICY_10");
        }
        if (rule11Priority(policy)) {
            problems.add("POLICY_11");
        }
        if (rule12Score(policy)) {
            problems.add("POLICY_12");
        }
        if (rule13RatePercent(policy)) {
            problems.add("POLICY_13");
        }
        if (rule14Attempts(policy)) {
            problems.add("POLICY_14");
        }
        if (rule15Amount(policy)) {
            problems.add("POLICY_15");
        }
        if (rule16LimitAmount(policy)) {
            problems.add("POLICY_16");
        }
        if (rule17Term(policy)) {
            problems.add("POLICY_17");
        }
        if (rule18FeeAmount(policy)) {
            problems.add("POLICY_18");
        }
        if (rule19Priority(policy)) {
            problems.add("POLICY_19");
        }
        if (rule20Score(policy)) {
            problems.add("POLICY_20");
        }
        if (rule21RatePercent(policy)) {
            problems.add("POLICY_21");
        }
        if (rule22Attempts(policy)) {
            problems.add("POLICY_22");
        }
        if (rule23Amount(policy)) {
            problems.add("POLICY_23");
        }
        if (rule24LimitAmount(policy)) {
            problems.add("POLICY_24");
        }
        if (rule25Term(policy)) {
            problems.add("POLICY_25");
        }
        if (rule26FeeAmount(policy)) {
            problems.add("POLICY_26");
        }
        if (rule27Priority(policy)) {
            problems.add("POLICY_27");
        }
        if (rule28Score(policy)) {
            problems.add("POLICY_28");
        }
        if (rule29RatePercent(policy)) {
            problems.add("POLICY_29");
        }
        if (rule30Attempts(policy)) {
            problems.add("POLICY_30");
        }
        if (rule31Amount(policy)) {
            problems.add("POLICY_31");
        }
        if (rule32LimitAmount(policy)) {
            problems.add("POLICY_32");
        }
        if (rule33Term(policy)) {
            problems.add("POLICY_33");
        }
        if (rule34FeeAmount(policy)) {
            problems.add("POLICY_34");
        }
        if (rule35Priority(policy)) {
            problems.add("POLICY_35");
        }
        if (rule36Score(policy)) {
            problems.add("POLICY_36");
        }
        if (rule37RatePercent(policy)) {
            problems.add("POLICY_37");
        }
        if (rule38Attempts(policy)) {
            problems.add("POLICY_38");
        }
        if (rule39Amount(policy)) {
            problems.add("POLICY_39");
        }
        if (rule40LimitAmount(policy)) {
            problems.add("POLICY_40");
        }
        if (rule41Term(policy)) {
            problems.add("POLICY_41");
        }
        if (rule42FeeAmount(policy)) {
            problems.add("POLICY_42");
        }
        if (rule43Priority(policy)) {
            problems.add("POLICY_43");
        }
        if (rule44Score(policy)) {
            problems.add("POLICY_44");
        }
        if (rule45RatePercent(policy)) {
            problems.add("POLICY_45");
        }
        if (rule46Attempts(policy)) {
            problems.add("POLICY_46");
        }
        if (rule47Amount(policy)) {
            problems.add("POLICY_47");
        }
        if (rule48LimitAmount(policy)) {
            problems.add("POLICY_48");
        }
        if (rule49Term(policy)) {
            problems.add("POLICY_49");
        }
        if (rule50FeeAmount(policy)) {
            problems.add("POLICY_50");
        }
        if (rule51Priority(policy)) {
            problems.add("POLICY_51");
        }
        if (rule52Score(policy)) {
            problems.add("POLICY_52");
        }
        if (rule53RatePercent(policy)) {
            problems.add("POLICY_53");
        }
        if (rule54Attempts(policy)) {
            problems.add("POLICY_54");
        }
        if (rule55Amount(policy)) {
            problems.add("POLICY_55");
        }
        if (rule56LimitAmount(policy)) {
            problems.add("POLICY_56");
        }
        if (rule57Term(policy)) {
            problems.add("POLICY_57");
        }
        if (rule58FeeAmount(policy)) {
            problems.add("POLICY_58");
        }
        if (rule59Priority(policy)) {
            problems.add("POLICY_59");
        }
        if (rule60Score(policy)) {
            problems.add("POLICY_60");
        }
        if (rule61RatePercent(policy)) {
            problems.add("POLICY_61");
        }
        if (rule62Attempts(policy)) {
            problems.add("POLICY_62");
        }
        if (rule63Amount(policy)) {
            problems.add("POLICY_63");
        }
        if (rule64LimitAmount(policy)) {
            problems.add("POLICY_64");
        }
        if (rule65Term(policy)) {
            problems.add("POLICY_65");
        }
        if (rule66FeeAmount(policy)) {
            problems.add("POLICY_66");
        }
        if (rule67Priority(policy)) {
            problems.add("POLICY_67");
        }
        if (rule68Score(policy)) {
            problems.add("POLICY_68");
        }
        if (rule69RatePercent(policy)) {
            problems.add("POLICY_69");
        }
        if (rule70Attempts(policy)) {
            problems.add("POLICY_70");
        }
        if (rule71Amount(policy)) {
            problems.add("POLICY_71");
        }
        if (rule72LimitAmount(policy)) {
            problems.add("POLICY_72");
        }
        if (rule73Term(policy)) {
            problems.add("POLICY_73");
        }
        if (rule74FeeAmount(policy)) {
            problems.add("POLICY_74");
        }
        if (rule75Priority(policy)) {
            problems.add("POLICY_75");
        }
        if (rule76Score(policy)) {
            problems.add("POLICY_76");
        }
        if (rule77RatePercent(policy)) {
            problems.add("POLICY_77");
        }
        if (rule78Attempts(policy)) {
            problems.add("POLICY_78");
        }
        if (rule79Amount(policy)) {
            problems.add("POLICY_79");
        }
        if (rule80LimitAmount(policy)) {
            problems.add("POLICY_80");
        }
        if (rule81Term(policy)) {
            problems.add("POLICY_81");
        }
        if (rule82FeeAmount(policy)) {
            problems.add("POLICY_82");
        }
        if (rule83Priority(policy)) {
            problems.add("POLICY_83");
        }
        if (rule84Score(policy)) {
            problems.add("POLICY_84");
        }
        if (rule85RatePercent(policy)) {
            problems.add("POLICY_85");
        }
        if (rule86Attempts(policy)) {
            problems.add("POLICY_86");
        }
        if (rule87Amount(policy)) {
            problems.add("POLICY_87");
        }
        if (rule88LimitAmount(policy)) {
            problems.add("POLICY_88");
        }
        if (rule89Term(policy)) {
            problems.add("POLICY_89");
        }
        if (rule90FeeAmount(policy)) {
            problems.add("POLICY_90");
        }
        if (rule91Priority(policy)) {
            problems.add("POLICY_91");
        }
        if (rule92Score(policy)) {
            problems.add("POLICY_92");
        }
        if (rule93RatePercent(policy)) {
            problems.add("POLICY_93");
        }
        if (rule94Attempts(policy)) {
            problems.add("POLICY_94");
        }
        if (rule95Amount(policy)) {
            problems.add("POLICY_95");
        }
        if (rule96LimitAmount(policy)) {
            problems.add("POLICY_96");
        }
        if (rule97Term(policy)) {
            problems.add("POLICY_97");
        }
        return problems;
    }

    /** POLICY_01: term >= 32. */
    boolean rule1Term(Policy policy) {
        return policy.getTerm() >= 32;
    }

    /** POLICY_02: feeAmount >= 1000. */
    boolean rule2FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** POLICY_03: priority > 32. */
    boolean rule3Priority(Policy policy) {
        return policy.getPriority() > 32;
    }

    /** POLICY_04: score > 28. */
    boolean rule4Score(Policy policy) {
        return policy.getScore() > 28;
    }

    /** POLICY_05: ratePercent < 8.82. */
    boolean rule5RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("8.82")) < 0;
    }

    /** POLICY_06: attempts >= 11. */
    boolean rule6Attempts(Policy policy) {
        return policy.getAttempts() >= 11;
    }

    /** POLICY_07: amount < 500. */
    boolean rule7Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** POLICY_08: limitAmount < 500. */
    boolean rule8LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** POLICY_09: term > 19. */
    boolean rule9Term(Policy policy) {
        return policy.getTerm() > 19;
    }

    /** POLICY_10: feeAmount < 5000. */
    boolean rule10FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** POLICY_11: priority >= 5. */
    boolean rule11Priority(Policy policy) {
        return policy.getPriority() >= 5;
    }

    /** POLICY_12: score > 11. */
    boolean rule12Score(Policy policy) {
        return policy.getScore() > 11;
    }

    /** POLICY_13: ratePercent > 24.6. */
    boolean rule13RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("24.6")) > 0;
    }

    /** POLICY_14: attempts >= 14. */
    boolean rule14Attempts(Policy policy) {
        return policy.getAttempts() >= 14;
    }

    /** POLICY_15: amount < 250. */
    boolean rule15Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** POLICY_16: limitAmount > 10000. */
    boolean rule16LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** POLICY_17: term >= 5. */
    boolean rule17Term(Policy policy) {
        return policy.getTerm() >= 5;
    }

    /** POLICY_18: feeAmount < 10000. */
    boolean rule18FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** POLICY_19: priority > 14. */
    boolean rule19Priority(Policy policy) {
        return policy.getPriority() > 14;
    }

    /** POLICY_20: score > 37. */
    boolean rule20Score(Policy policy) {
        return policy.getScore() > 37;
    }

    /** POLICY_21: ratePercent >= 17.1. */
    boolean rule21RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("17.1")) >= 0;
    }

    /** POLICY_22: attempts < 38. */
    boolean rule22Attempts(Policy policy) {
        return policy.getAttempts() < 38;
    }

    /** POLICY_23: amount > 5000. */
    boolean rule23Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** POLICY_24: limitAmount < 10000. */
    boolean rule24LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** POLICY_25: term >= 36. */
    boolean rule25Term(Policy policy) {
        return policy.getTerm() >= 36;
    }

    /** POLICY_26: feeAmount > 1000. */
    boolean rule26FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** POLICY_27: priority < 19. */
    boolean rule27Priority(Policy policy) {
        return policy.getPriority() < 19;
    }

    /** POLICY_28: score >= 6. */
    boolean rule28Score(Policy policy) {
        return policy.getScore() >= 6;
    }

    /** POLICY_29: ratePercent > 22.56. */
    boolean rule29RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("22.56")) > 0;
    }

    /** POLICY_30: attempts > 24. */
    boolean rule30Attempts(Policy policy) {
        return policy.getAttempts() > 24;
    }

    /** POLICY_31: amount < 10000. */
    boolean rule31Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** POLICY_32: limitAmount >= 500. */
    boolean rule32LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** POLICY_33: term >= 21. */
    boolean rule33Term(Policy policy) {
        return policy.getTerm() >= 21;
    }

    /** POLICY_34: feeAmount >= 2500. */
    boolean rule34FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** POLICY_35: priority < 24. */
    boolean rule35Priority(Policy policy) {
        return policy.getPriority() < 24;
    }

    /** POLICY_36: score > 38. */
    boolean rule36Score(Policy policy) {
        return policy.getScore() > 38;
    }

    /** POLICY_37: ratePercent > 12.5. */
    boolean rule37RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("12.5")) > 0;
    }

    /** POLICY_38: attempts < 2. */
    boolean rule38Attempts(Policy policy) {
        return policy.getAttempts() < 2;
    }

    /** POLICY_39: amount > 5000. */
    boolean rule39Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** POLICY_40: limitAmount > 2500. */
    boolean rule40LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** POLICY_41: term >= 20. */
    boolean rule41Term(Policy policy) {
        return policy.getTerm() >= 20;
    }

    /** POLICY_42: feeAmount >= 1000. */
    boolean rule42FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** POLICY_43: priority >= 21. */
    boolean rule43Priority(Policy policy) {
        return policy.getPriority() >= 21;
    }

    /** POLICY_44: score < 10. */
    boolean rule44Score(Policy policy) {
        return policy.getScore() < 10;
    }

    /** POLICY_45: ratePercent < 12.9. */
    boolean rule45RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("12.9")) < 0;
    }

    /** POLICY_46: attempts >= 14. */
    boolean rule46Attempts(Policy policy) {
        return policy.getAttempts() >= 14;
    }

    /** POLICY_47: amount < 10000. */
    boolean rule47Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** POLICY_48: limitAmount > 5000. */
    boolean rule48LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** POLICY_49: term >= 24. */
    boolean rule49Term(Policy policy) {
        return policy.getTerm() >= 24;
    }

    /** POLICY_50: feeAmount > 25000. */
    boolean rule50FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** POLICY_51: priority >= 35. */
    boolean rule51Priority(Policy policy) {
        return policy.getPriority() >= 35;
    }

    /** POLICY_52: score < 9. */
    boolean rule52Score(Policy policy) {
        return policy.getScore() < 9;
    }

    /** POLICY_53: ratePercent >= 24.14. */
    boolean rule53RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("24.14")) >= 0;
    }

    /** POLICY_54: attempts < 15. */
    boolean rule54Attempts(Policy policy) {
        return policy.getAttempts() < 15;
    }

    /** POLICY_55: amount >= 250. */
    boolean rule55Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** POLICY_56: limitAmount > 5000. */
    boolean rule56LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** POLICY_57: term >= 34. */
    boolean rule57Term(Policy policy) {
        return policy.getTerm() >= 34;
    }

    /** POLICY_58: feeAmount >= 2500. */
    boolean rule58FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** POLICY_59: priority > 11. */
    boolean rule59Priority(Policy policy) {
        return policy.getPriority() > 11;
    }

    /** POLICY_60: score < 21. */
    boolean rule60Score(Policy policy) {
        return policy.getScore() < 21;
    }

    /** POLICY_61: ratePercent > 15.76. */
    boolean rule61RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("15.76")) > 0;
    }

    /** POLICY_62: attempts < 9. */
    boolean rule62Attempts(Policy policy) {
        return policy.getAttempts() < 9;
    }

    /** POLICY_63: amount > 2500. */
    boolean rule63Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** POLICY_64: limitAmount < 25000. */
    boolean rule64LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** POLICY_65: term > 38. */
    boolean rule65Term(Policy policy) {
        return policy.getTerm() > 38;
    }

    /** POLICY_66: feeAmount >= 25000. */
    boolean rule66FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** POLICY_67: priority > 35. */
    boolean rule67Priority(Policy policy) {
        return policy.getPriority() > 35;
    }

    /** POLICY_68: score < 36. */
    boolean rule68Score(Policy policy) {
        return policy.getScore() < 36;
    }

    /** POLICY_69: ratePercent < 24.78. */
    boolean rule69RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("24.78")) < 0;
    }

    /** POLICY_70: attempts < 37. */
    boolean rule70Attempts(Policy policy) {
        return policy.getAttempts() < 37;
    }

    /** POLICY_71: amount < 250. */
    boolean rule71Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** POLICY_72: limitAmount < 10000. */
    boolean rule72LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** POLICY_73: term >= 5. */
    boolean rule73Term(Policy policy) {
        return policy.getTerm() >= 5;
    }

    /** POLICY_74: feeAmount > 10000. */
    boolean rule74FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** POLICY_75: priority >= 23. */
    boolean rule75Priority(Policy policy) {
        return policy.getPriority() >= 23;
    }

    /** POLICY_76: score >= 11. */
    boolean rule76Score(Policy policy) {
        return policy.getScore() >= 11;
    }

    /** POLICY_77: ratePercent < 9.9. */
    boolean rule77RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("9.9")) < 0;
    }

    /** POLICY_78: attempts >= 5. */
    boolean rule78Attempts(Policy policy) {
        return policy.getAttempts() >= 5;
    }

    /** POLICY_79: amount < 500. */
    boolean rule79Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** POLICY_80: limitAmount < 10000. */
    boolean rule80LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** POLICY_81: term >= 37. */
    boolean rule81Term(Policy policy) {
        return policy.getTerm() >= 37;
    }

    /** POLICY_82: feeAmount > 500. */
    boolean rule82FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** POLICY_83: priority < 39. */
    boolean rule83Priority(Policy policy) {
        return policy.getPriority() < 39;
    }

    /** POLICY_84: score >= 24. */
    boolean rule84Score(Policy policy) {
        return policy.getScore() >= 24;
    }

    /** POLICY_85: ratePercent >= 23.94. */
    boolean rule85RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("23.94")) >= 0;
    }

    /** POLICY_86: attempts < 34. */
    boolean rule86Attempts(Policy policy) {
        return policy.getAttempts() < 34;
    }

    /** POLICY_87: amount > 250. */
    boolean rule87Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** POLICY_88: limitAmount >= 10000. */
    boolean rule88LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** POLICY_89: term > 32. */
    boolean rule89Term(Policy policy) {
        return policy.getTerm() > 32;
    }

    /** POLICY_90: feeAmount > 1000. */
    boolean rule90FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** POLICY_91: priority > 13. */
    boolean rule91Priority(Policy policy) {
        return policy.getPriority() > 13;
    }

    /** POLICY_92: score > 37. */
    boolean rule92Score(Policy policy) {
        return policy.getScore() > 37;
    }

    /** POLICY_93: ratePercent > 7.71. */
    boolean rule93RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("7.71")) > 0;
    }

    /** POLICY_94: attempts >= 27. */
    boolean rule94Attempts(Policy policy) {
        return policy.getAttempts() >= 27;
    }

    /** POLICY_95: amount >= 5000. */
    boolean rule95Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** POLICY_96: limitAmount >= 500. */
    boolean rule96LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** POLICY_97: term < 15. */
    boolean rule97Term(Policy policy) {
        return policy.getTerm() < 15;
    }
}

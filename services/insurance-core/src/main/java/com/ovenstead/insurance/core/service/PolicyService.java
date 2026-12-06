package com.ovenstead.insurance.core.service;

import com.ovenstead.insurance.core.domain.Policy;
import com.ovenstead.insurance.core.repository.PolicyRepository;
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
        if (rule1Priority(policy)) {
            problems.add("POLICY_01");
        }
        if (rule2FeeAmount(policy)) {
            problems.add("POLICY_02");
        }
        if (rule3Term(policy)) {
            problems.add("POLICY_03");
        }
        if (rule4Amount(policy)) {
            problems.add("POLICY_04");
        }
        if (rule5RatePercent(policy)) {
            problems.add("POLICY_05");
        }
        if (rule6LimitAmount(policy)) {
            problems.add("POLICY_06");
        }
        if (rule7Attempts(policy)) {
            problems.add("POLICY_07");
        }
        if (rule8Score(policy)) {
            problems.add("POLICY_08");
        }
        if (rule9Priority(policy)) {
            problems.add("POLICY_09");
        }
        if (rule10FeeAmount(policy)) {
            problems.add("POLICY_10");
        }
        if (rule11Term(policy)) {
            problems.add("POLICY_11");
        }
        if (rule12Amount(policy)) {
            problems.add("POLICY_12");
        }
        if (rule13RatePercent(policy)) {
            problems.add("POLICY_13");
        }
        if (rule14LimitAmount(policy)) {
            problems.add("POLICY_14");
        }
        if (rule15Attempts(policy)) {
            problems.add("POLICY_15");
        }
        if (rule16Score(policy)) {
            problems.add("POLICY_16");
        }
        if (rule17Priority(policy)) {
            problems.add("POLICY_17");
        }
        if (rule18FeeAmount(policy)) {
            problems.add("POLICY_18");
        }
        if (rule19Term(policy)) {
            problems.add("POLICY_19");
        }
        if (rule20Amount(policy)) {
            problems.add("POLICY_20");
        }
        if (rule21RatePercent(policy)) {
            problems.add("POLICY_21");
        }
        if (rule22LimitAmount(policy)) {
            problems.add("POLICY_22");
        }
        if (rule23Attempts(policy)) {
            problems.add("POLICY_23");
        }
        if (rule24Score(policy)) {
            problems.add("POLICY_24");
        }
        if (rule25Priority(policy)) {
            problems.add("POLICY_25");
        }
        if (rule26FeeAmount(policy)) {
            problems.add("POLICY_26");
        }
        if (rule27Term(policy)) {
            problems.add("POLICY_27");
        }
        if (rule28Amount(policy)) {
            problems.add("POLICY_28");
        }
        if (rule29RatePercent(policy)) {
            problems.add("POLICY_29");
        }
        if (rule30LimitAmount(policy)) {
            problems.add("POLICY_30");
        }
        if (rule31Attempts(policy)) {
            problems.add("POLICY_31");
        }
        if (rule32Score(policy)) {
            problems.add("POLICY_32");
        }
        if (rule33Priority(policy)) {
            problems.add("POLICY_33");
        }
        if (rule34FeeAmount(policy)) {
            problems.add("POLICY_34");
        }
        if (rule35Term(policy)) {
            problems.add("POLICY_35");
        }
        if (rule36Amount(policy)) {
            problems.add("POLICY_36");
        }
        if (rule37RatePercent(policy)) {
            problems.add("POLICY_37");
        }
        if (rule38LimitAmount(policy)) {
            problems.add("POLICY_38");
        }
        if (rule39Attempts(policy)) {
            problems.add("POLICY_39");
        }
        if (rule40Score(policy)) {
            problems.add("POLICY_40");
        }
        if (rule41Priority(policy)) {
            problems.add("POLICY_41");
        }
        if (rule42FeeAmount(policy)) {
            problems.add("POLICY_42");
        }
        if (rule43Term(policy)) {
            problems.add("POLICY_43");
        }
        if (rule44Amount(policy)) {
            problems.add("POLICY_44");
        }
        if (rule45RatePercent(policy)) {
            problems.add("POLICY_45");
        }
        if (rule46LimitAmount(policy)) {
            problems.add("POLICY_46");
        }
        if (rule47Attempts(policy)) {
            problems.add("POLICY_47");
        }
        if (rule48Score(policy)) {
            problems.add("POLICY_48");
        }
        if (rule49Priority(policy)) {
            problems.add("POLICY_49");
        }
        if (rule50FeeAmount(policy)) {
            problems.add("POLICY_50");
        }
        if (rule51Term(policy)) {
            problems.add("POLICY_51");
        }
        if (rule52Amount(policy)) {
            problems.add("POLICY_52");
        }
        if (rule53RatePercent(policy)) {
            problems.add("POLICY_53");
        }
        if (rule54LimitAmount(policy)) {
            problems.add("POLICY_54");
        }
        if (rule55Attempts(policy)) {
            problems.add("POLICY_55");
        }
        if (rule56Score(policy)) {
            problems.add("POLICY_56");
        }
        if (rule57Priority(policy)) {
            problems.add("POLICY_57");
        }
        if (rule58FeeAmount(policy)) {
            problems.add("POLICY_58");
        }
        if (rule59Term(policy)) {
            problems.add("POLICY_59");
        }
        if (rule60Amount(policy)) {
            problems.add("POLICY_60");
        }
        if (rule61RatePercent(policy)) {
            problems.add("POLICY_61");
        }
        if (rule62LimitAmount(policy)) {
            problems.add("POLICY_62");
        }
        if (rule63Attempts(policy)) {
            problems.add("POLICY_63");
        }
        if (rule64Score(policy)) {
            problems.add("POLICY_64");
        }
        if (rule65Priority(policy)) {
            problems.add("POLICY_65");
        }
        if (rule66FeeAmount(policy)) {
            problems.add("POLICY_66");
        }
        if (rule67Term(policy)) {
            problems.add("POLICY_67");
        }
        if (rule68Amount(policy)) {
            problems.add("POLICY_68");
        }
        if (rule69RatePercent(policy)) {
            problems.add("POLICY_69");
        }
        if (rule70LimitAmount(policy)) {
            problems.add("POLICY_70");
        }
        if (rule71Attempts(policy)) {
            problems.add("POLICY_71");
        }
        if (rule72Score(policy)) {
            problems.add("POLICY_72");
        }
        if (rule73Priority(policy)) {
            problems.add("POLICY_73");
        }
        if (rule74FeeAmount(policy)) {
            problems.add("POLICY_74");
        }
        if (rule75Term(policy)) {
            problems.add("POLICY_75");
        }
        if (rule76Amount(policy)) {
            problems.add("POLICY_76");
        }
        if (rule77RatePercent(policy)) {
            problems.add("POLICY_77");
        }
        if (rule78LimitAmount(policy)) {
            problems.add("POLICY_78");
        }
        if (rule79Attempts(policy)) {
            problems.add("POLICY_79");
        }
        if (rule80Score(policy)) {
            problems.add("POLICY_80");
        }
        if (rule81Priority(policy)) {
            problems.add("POLICY_81");
        }
        if (rule82FeeAmount(policy)) {
            problems.add("POLICY_82");
        }
        if (rule83Term(policy)) {
            problems.add("POLICY_83");
        }
        if (rule84Amount(policy)) {
            problems.add("POLICY_84");
        }
        if (rule85RatePercent(policy)) {
            problems.add("POLICY_85");
        }
        if (rule86LimitAmount(policy)) {
            problems.add("POLICY_86");
        }
        if (rule87Attempts(policy)) {
            problems.add("POLICY_87");
        }
        if (rule88Score(policy)) {
            problems.add("POLICY_88");
        }
        if (rule89Priority(policy)) {
            problems.add("POLICY_89");
        }
        if (rule90FeeAmount(policy)) {
            problems.add("POLICY_90");
        }
        if (rule91Term(policy)) {
            problems.add("POLICY_91");
        }
        if (rule92Amount(policy)) {
            problems.add("POLICY_92");
        }
        if (rule93RatePercent(policy)) {
            problems.add("POLICY_93");
        }
        if (rule94LimitAmount(policy)) {
            problems.add("POLICY_94");
        }
        if (rule95Attempts(policy)) {
            problems.add("POLICY_95");
        }
        if (rule96Score(policy)) {
            problems.add("POLICY_96");
        }
        if (rule97Priority(policy)) {
            problems.add("POLICY_97");
        }
        return problems;
    }

    /** POLICY_01: priority >= 28. */
    boolean rule1Priority(Policy policy) {
        return policy.getPriority() >= 28;
    }

    /** POLICY_02: feeAmount >= 500. */
    boolean rule2FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** POLICY_03: term > 22. */
    boolean rule3Term(Policy policy) {
        return policy.getTerm() > 22;
    }

    /** POLICY_04: amount < 25000. */
    boolean rule4Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** POLICY_05: ratePercent > 8.83. */
    boolean rule5RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("8.83")) > 0;
    }

    /** POLICY_06: limitAmount >= 500. */
    boolean rule6LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** POLICY_07: attempts > 7. */
    boolean rule7Attempts(Policy policy) {
        return policy.getAttempts() > 7;
    }

    /** POLICY_08: score >= 34. */
    boolean rule8Score(Policy policy) {
        return policy.getScore() >= 34;
    }

    /** POLICY_09: priority < 7. */
    boolean rule9Priority(Policy policy) {
        return policy.getPriority() < 7;
    }

    /** POLICY_10: feeAmount > 250. */
    boolean rule10FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** POLICY_11: term >= 37. */
    boolean rule11Term(Policy policy) {
        return policy.getTerm() >= 37;
    }

    /** POLICY_12: amount >= 10000. */
    boolean rule12Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** POLICY_13: ratePercent >= 3.57. */
    boolean rule13RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("3.57")) >= 0;
    }

    /** POLICY_14: limitAmount >= 1000. */
    boolean rule14LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** POLICY_15: attempts < 17. */
    boolean rule15Attempts(Policy policy) {
        return policy.getAttempts() < 17;
    }

    /** POLICY_16: score > 16. */
    boolean rule16Score(Policy policy) {
        return policy.getScore() > 16;
    }

    /** POLICY_17: priority < 33. */
    boolean rule17Priority(Policy policy) {
        return policy.getPriority() < 33;
    }

    /** POLICY_18: feeAmount > 1000. */
    boolean rule18FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** POLICY_19: term >= 3. */
    boolean rule19Term(Policy policy) {
        return policy.getTerm() >= 3;
    }

    /** POLICY_20: amount > 500. */
    boolean rule20Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** POLICY_21: ratePercent >= 16.35. */
    boolean rule21RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("16.35")) >= 0;
    }

    /** POLICY_22: limitAmount < 500. */
    boolean rule22LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** POLICY_23: attempts >= 9. */
    boolean rule23Attempts(Policy policy) {
        return policy.getAttempts() >= 9;
    }

    /** POLICY_24: score < 27. */
    boolean rule24Score(Policy policy) {
        return policy.getScore() < 27;
    }

    /** POLICY_25: priority >= 25. */
    boolean rule25Priority(Policy policy) {
        return policy.getPriority() >= 25;
    }

    /** POLICY_26: feeAmount > 500. */
    boolean rule26FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** POLICY_27: term > 39. */
    boolean rule27Term(Policy policy) {
        return policy.getTerm() > 39;
    }

    /** POLICY_28: amount < 500. */
    boolean rule28Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** POLICY_29: ratePercent < 14.72. */
    boolean rule29RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("14.72")) < 0;
    }

    /** POLICY_30: limitAmount >= 2500. */
    boolean rule30LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** POLICY_31: attempts < 15. */
    boolean rule31Attempts(Policy policy) {
        return policy.getAttempts() < 15;
    }

    /** POLICY_32: score >= 5. */
    boolean rule32Score(Policy policy) {
        return policy.getScore() >= 5;
    }

    /** POLICY_33: priority >= 27. */
    boolean rule33Priority(Policy policy) {
        return policy.getPriority() >= 27;
    }

    /** POLICY_34: feeAmount < 25000. */
    boolean rule34FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** POLICY_35: term >= 26. */
    boolean rule35Term(Policy policy) {
        return policy.getTerm() >= 26;
    }

    /** POLICY_36: amount < 500. */
    boolean rule36Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** POLICY_37: ratePercent >= 23.02. */
    boolean rule37RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("23.02")) >= 0;
    }

    /** POLICY_38: limitAmount >= 2500. */
    boolean rule38LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** POLICY_39: attempts < 26. */
    boolean rule39Attempts(Policy policy) {
        return policy.getAttempts() < 26;
    }

    /** POLICY_40: score >= 18. */
    boolean rule40Score(Policy policy) {
        return policy.getScore() >= 18;
    }

    /** POLICY_41: priority >= 39. */
    boolean rule41Priority(Policy policy) {
        return policy.getPriority() >= 39;
    }

    /** POLICY_42: feeAmount < 5000. */
    boolean rule42FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** POLICY_43: term >= 5. */
    boolean rule43Term(Policy policy) {
        return policy.getTerm() >= 5;
    }

    /** POLICY_44: amount < 2500. */
    boolean rule44Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** POLICY_45: ratePercent > 23.83. */
    boolean rule45RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("23.83")) > 0;
    }

    /** POLICY_46: limitAmount > 2500. */
    boolean rule46LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** POLICY_47: attempts >= 19. */
    boolean rule47Attempts(Policy policy) {
        return policy.getAttempts() >= 19;
    }

    /** POLICY_48: score >= 22. */
    boolean rule48Score(Policy policy) {
        return policy.getScore() >= 22;
    }

    /** POLICY_49: priority < 39. */
    boolean rule49Priority(Policy policy) {
        return policy.getPriority() < 39;
    }

    /** POLICY_50: feeAmount > 2500. */
    boolean rule50FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** POLICY_51: term < 28. */
    boolean rule51Term(Policy policy) {
        return policy.getTerm() < 28;
    }

    /** POLICY_52: amount < 2500. */
    boolean rule52Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** POLICY_53: ratePercent > 15.67. */
    boolean rule53RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("15.67")) > 0;
    }

    /** POLICY_54: limitAmount >= 500. */
    boolean rule54LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** POLICY_55: attempts < 31. */
    boolean rule55Attempts(Policy policy) {
        return policy.getAttempts() < 31;
    }

    /** POLICY_56: score < 6. */
    boolean rule56Score(Policy policy) {
        return policy.getScore() < 6;
    }

    /** POLICY_57: priority > 11. */
    boolean rule57Priority(Policy policy) {
        return policy.getPriority() > 11;
    }

    /** POLICY_58: feeAmount < 5000. */
    boolean rule58FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** POLICY_59: term > 14. */
    boolean rule59Term(Policy policy) {
        return policy.getTerm() > 14;
    }

    /** POLICY_60: amount < 500. */
    boolean rule60Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** POLICY_61: ratePercent < 24.96. */
    boolean rule61RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("24.96")) < 0;
    }

    /** POLICY_62: limitAmount >= 1000. */
    boolean rule62LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** POLICY_63: attempts < 8. */
    boolean rule63Attempts(Policy policy) {
        return policy.getAttempts() < 8;
    }

    /** POLICY_64: score >= 33. */
    boolean rule64Score(Policy policy) {
        return policy.getScore() >= 33;
    }

    /** POLICY_65: priority < 14. */
    boolean rule65Priority(Policy policy) {
        return policy.getPriority() < 14;
    }

    /** POLICY_66: feeAmount > 1000. */
    boolean rule66FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** POLICY_67: term < 16. */
    boolean rule67Term(Policy policy) {
        return policy.getTerm() < 16;
    }

    /** POLICY_68: amount >= 10000. */
    boolean rule68Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** POLICY_69: ratePercent >= 15.58. */
    boolean rule69RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("15.58")) >= 0;
    }

    /** POLICY_70: limitAmount > 25000. */
    boolean rule70LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** POLICY_71: attempts < 3. */
    boolean rule71Attempts(Policy policy) {
        return policy.getAttempts() < 3;
    }

    /** POLICY_72: score > 33. */
    boolean rule72Score(Policy policy) {
        return policy.getScore() > 33;
    }

    /** POLICY_73: priority > 37. */
    boolean rule73Priority(Policy policy) {
        return policy.getPriority() > 37;
    }

    /** POLICY_74: feeAmount > 250. */
    boolean rule74FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** POLICY_75: term >= 6. */
    boolean rule75Term(Policy policy) {
        return policy.getTerm() >= 6;
    }

    /** POLICY_76: amount < 5000. */
    boolean rule76Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** POLICY_77: ratePercent > 7.41. */
    boolean rule77RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("7.41")) > 0;
    }

    /** POLICY_78: limitAmount < 500. */
    boolean rule78LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** POLICY_79: attempts >= 16. */
    boolean rule79Attempts(Policy policy) {
        return policy.getAttempts() >= 16;
    }

    /** POLICY_80: score > 30. */
    boolean rule80Score(Policy policy) {
        return policy.getScore() > 30;
    }

    /** POLICY_81: priority > 8. */
    boolean rule81Priority(Policy policy) {
        return policy.getPriority() > 8;
    }

    /** POLICY_82: feeAmount >= 25000. */
    boolean rule82FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** POLICY_83: term > 15. */
    boolean rule83Term(Policy policy) {
        return policy.getTerm() > 15;
    }

    /** POLICY_84: amount >= 250. */
    boolean rule84Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** POLICY_85: ratePercent > 7.8. */
    boolean rule85RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("7.8")) > 0;
    }

    /** POLICY_86: limitAmount < 1000. */
    boolean rule86LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** POLICY_87: attempts >= 33. */
    boolean rule87Attempts(Policy policy) {
        return policy.getAttempts() >= 33;
    }

    /** POLICY_88: score >= 24. */
    boolean rule88Score(Policy policy) {
        return policy.getScore() >= 24;
    }

    /** POLICY_89: priority >= 36. */
    boolean rule89Priority(Policy policy) {
        return policy.getPriority() >= 36;
    }

    /** POLICY_90: feeAmount >= 1000. */
    boolean rule90FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** POLICY_91: term < 32. */
    boolean rule91Term(Policy policy) {
        return policy.getTerm() < 32;
    }

    /** POLICY_92: amount < 10000. */
    boolean rule92Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** POLICY_93: ratePercent < 27.61. */
    boolean rule93RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("27.61")) < 0;
    }

    /** POLICY_94: limitAmount >= 10000. */
    boolean rule94LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** POLICY_95: attempts >= 16. */
    boolean rule95Attempts(Policy policy) {
        return policy.getAttempts() >= 16;
    }

    /** POLICY_96: score >= 2. */
    boolean rule96Score(Policy policy) {
        return policy.getScore() >= 2;
    }

    /** POLICY_97: priority > 2. */
    boolean rule97Priority(Policy policy) {
        return policy.getPriority() > 2;
    }
}

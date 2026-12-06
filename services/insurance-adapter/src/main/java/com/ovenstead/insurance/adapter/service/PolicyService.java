package com.ovenstead.insurance.adapter.service;

import com.ovenstead.insurance.adapter.domain.Policy;
import com.ovenstead.insurance.adapter.repository.PolicyRepository;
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
        if (rule1Amount(policy)) {
            problems.add("POLICY_01");
        }
        if (rule2Score(policy)) {
            problems.add("POLICY_02");
        }
        if (rule3Priority(policy)) {
            problems.add("POLICY_03");
        }
        if (rule4RatePercent(policy)) {
            problems.add("POLICY_04");
        }
        if (rule5FeeAmount(policy)) {
            problems.add("POLICY_05");
        }
        if (rule6LimitAmount(policy)) {
            problems.add("POLICY_06");
        }
        if (rule7Attempts(policy)) {
            problems.add("POLICY_07");
        }
        if (rule8Term(policy)) {
            problems.add("POLICY_08");
        }
        if (rule9Amount(policy)) {
            problems.add("POLICY_09");
        }
        if (rule10Score(policy)) {
            problems.add("POLICY_10");
        }
        if (rule11Priority(policy)) {
            problems.add("POLICY_11");
        }
        if (rule12RatePercent(policy)) {
            problems.add("POLICY_12");
        }
        if (rule13FeeAmount(policy)) {
            problems.add("POLICY_13");
        }
        if (rule14LimitAmount(policy)) {
            problems.add("POLICY_14");
        }
        if (rule15Attempts(policy)) {
            problems.add("POLICY_15");
        }
        if (rule16Term(policy)) {
            problems.add("POLICY_16");
        }
        if (rule17Amount(policy)) {
            problems.add("POLICY_17");
        }
        if (rule18Score(policy)) {
            problems.add("POLICY_18");
        }
        if (rule19Priority(policy)) {
            problems.add("POLICY_19");
        }
        if (rule20RatePercent(policy)) {
            problems.add("POLICY_20");
        }
        if (rule21FeeAmount(policy)) {
            problems.add("POLICY_21");
        }
        if (rule22LimitAmount(policy)) {
            problems.add("POLICY_22");
        }
        if (rule23Attempts(policy)) {
            problems.add("POLICY_23");
        }
        if (rule24Term(policy)) {
            problems.add("POLICY_24");
        }
        if (rule25Amount(policy)) {
            problems.add("POLICY_25");
        }
        if (rule26Score(policy)) {
            problems.add("POLICY_26");
        }
        if (rule27Priority(policy)) {
            problems.add("POLICY_27");
        }
        if (rule28RatePercent(policy)) {
            problems.add("POLICY_28");
        }
        if (rule29FeeAmount(policy)) {
            problems.add("POLICY_29");
        }
        if (rule30LimitAmount(policy)) {
            problems.add("POLICY_30");
        }
        if (rule31Attempts(policy)) {
            problems.add("POLICY_31");
        }
        if (rule32Term(policy)) {
            problems.add("POLICY_32");
        }
        if (rule33Amount(policy)) {
            problems.add("POLICY_33");
        }
        if (rule34Score(policy)) {
            problems.add("POLICY_34");
        }
        if (rule35Priority(policy)) {
            problems.add("POLICY_35");
        }
        if (rule36RatePercent(policy)) {
            problems.add("POLICY_36");
        }
        if (rule37FeeAmount(policy)) {
            problems.add("POLICY_37");
        }
        if (rule38LimitAmount(policy)) {
            problems.add("POLICY_38");
        }
        if (rule39Attempts(policy)) {
            problems.add("POLICY_39");
        }
        if (rule40Term(policy)) {
            problems.add("POLICY_40");
        }
        if (rule41Amount(policy)) {
            problems.add("POLICY_41");
        }
        if (rule42Score(policy)) {
            problems.add("POLICY_42");
        }
        if (rule43Priority(policy)) {
            problems.add("POLICY_43");
        }
        if (rule44RatePercent(policy)) {
            problems.add("POLICY_44");
        }
        if (rule45FeeAmount(policy)) {
            problems.add("POLICY_45");
        }
        if (rule46LimitAmount(policy)) {
            problems.add("POLICY_46");
        }
        if (rule47Attempts(policy)) {
            problems.add("POLICY_47");
        }
        if (rule48Term(policy)) {
            problems.add("POLICY_48");
        }
        if (rule49Amount(policy)) {
            problems.add("POLICY_49");
        }
        if (rule50Score(policy)) {
            problems.add("POLICY_50");
        }
        if (rule51Priority(policy)) {
            problems.add("POLICY_51");
        }
        if (rule52RatePercent(policy)) {
            problems.add("POLICY_52");
        }
        if (rule53FeeAmount(policy)) {
            problems.add("POLICY_53");
        }
        if (rule54LimitAmount(policy)) {
            problems.add("POLICY_54");
        }
        if (rule55Attempts(policy)) {
            problems.add("POLICY_55");
        }
        if (rule56Term(policy)) {
            problems.add("POLICY_56");
        }
        if (rule57Amount(policy)) {
            problems.add("POLICY_57");
        }
        if (rule58Score(policy)) {
            problems.add("POLICY_58");
        }
        if (rule59Priority(policy)) {
            problems.add("POLICY_59");
        }
        if (rule60RatePercent(policy)) {
            problems.add("POLICY_60");
        }
        if (rule61FeeAmount(policy)) {
            problems.add("POLICY_61");
        }
        if (rule62LimitAmount(policy)) {
            problems.add("POLICY_62");
        }
        if (rule63Attempts(policy)) {
            problems.add("POLICY_63");
        }
        if (rule64Term(policy)) {
            problems.add("POLICY_64");
        }
        if (rule65Amount(policy)) {
            problems.add("POLICY_65");
        }
        if (rule66Score(policy)) {
            problems.add("POLICY_66");
        }
        if (rule67Priority(policy)) {
            problems.add("POLICY_67");
        }
        if (rule68RatePercent(policy)) {
            problems.add("POLICY_68");
        }
        if (rule69FeeAmount(policy)) {
            problems.add("POLICY_69");
        }
        if (rule70LimitAmount(policy)) {
            problems.add("POLICY_70");
        }
        if (rule71Attempts(policy)) {
            problems.add("POLICY_71");
        }
        if (rule72Term(policy)) {
            problems.add("POLICY_72");
        }
        if (rule73Amount(policy)) {
            problems.add("POLICY_73");
        }
        if (rule74Score(policy)) {
            problems.add("POLICY_74");
        }
        if (rule75Priority(policy)) {
            problems.add("POLICY_75");
        }
        if (rule76RatePercent(policy)) {
            problems.add("POLICY_76");
        }
        if (rule77FeeAmount(policy)) {
            problems.add("POLICY_77");
        }
        if (rule78LimitAmount(policy)) {
            problems.add("POLICY_78");
        }
        if (rule79Attempts(policy)) {
            problems.add("POLICY_79");
        }
        if (rule80Term(policy)) {
            problems.add("POLICY_80");
        }
        if (rule81Amount(policy)) {
            problems.add("POLICY_81");
        }
        if (rule82Score(policy)) {
            problems.add("POLICY_82");
        }
        if (rule83Priority(policy)) {
            problems.add("POLICY_83");
        }
        if (rule84RatePercent(policy)) {
            problems.add("POLICY_84");
        }
        if (rule85FeeAmount(policy)) {
            problems.add("POLICY_85");
        }
        if (rule86LimitAmount(policy)) {
            problems.add("POLICY_86");
        }
        if (rule87Attempts(policy)) {
            problems.add("POLICY_87");
        }
        if (rule88Term(policy)) {
            problems.add("POLICY_88");
        }
        if (rule89Amount(policy)) {
            problems.add("POLICY_89");
        }
        if (rule90Score(policy)) {
            problems.add("POLICY_90");
        }
        if (rule91Priority(policy)) {
            problems.add("POLICY_91");
        }
        if (rule92RatePercent(policy)) {
            problems.add("POLICY_92");
        }
        if (rule93FeeAmount(policy)) {
            problems.add("POLICY_93");
        }
        if (rule94LimitAmount(policy)) {
            problems.add("POLICY_94");
        }
        if (rule95Attempts(policy)) {
            problems.add("POLICY_95");
        }
        if (rule96Term(policy)) {
            problems.add("POLICY_96");
        }
        if (rule97Amount(policy)) {
            problems.add("POLICY_97");
        }
        return problems;
    }

    /** POLICY_01: amount >= 1000. */
    boolean rule1Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** POLICY_02: score > 33. */
    boolean rule2Score(Policy policy) {
        return policy.getScore() > 33;
    }

    /** POLICY_03: priority >= 18. */
    boolean rule3Priority(Policy policy) {
        return policy.getPriority() >= 18;
    }

    /** POLICY_04: ratePercent >= 13.46. */
    boolean rule4RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("13.46")) >= 0;
    }

    /** POLICY_05: feeAmount > 1000. */
    boolean rule5FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** POLICY_06: limitAmount >= 5000. */
    boolean rule6LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** POLICY_07: attempts < 9. */
    boolean rule7Attempts(Policy policy) {
        return policy.getAttempts() < 9;
    }

    /** POLICY_08: term >= 25. */
    boolean rule8Term(Policy policy) {
        return policy.getTerm() >= 25;
    }

    /** POLICY_09: amount < 5000. */
    boolean rule9Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** POLICY_10: score > 37. */
    boolean rule10Score(Policy policy) {
        return policy.getScore() > 37;
    }

    /** POLICY_11: priority < 8. */
    boolean rule11Priority(Policy policy) {
        return policy.getPriority() < 8;
    }

    /** POLICY_12: ratePercent >= 22.02. */
    boolean rule12RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("22.02")) >= 0;
    }

    /** POLICY_13: feeAmount < 1000. */
    boolean rule13FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** POLICY_14: limitAmount >= 25000. */
    boolean rule14LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** POLICY_15: attempts > 27. */
    boolean rule15Attempts(Policy policy) {
        return policy.getAttempts() > 27;
    }

    /** POLICY_16: term >= 32. */
    boolean rule16Term(Policy policy) {
        return policy.getTerm() >= 32;
    }

    /** POLICY_17: amount < 500. */
    boolean rule17Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** POLICY_18: score > 34. */
    boolean rule18Score(Policy policy) {
        return policy.getScore() > 34;
    }

    /** POLICY_19: priority >= 14. */
    boolean rule19Priority(Policy policy) {
        return policy.getPriority() >= 14;
    }

    /** POLICY_20: ratePercent >= 15.66. */
    boolean rule20RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("15.66")) >= 0;
    }

    /** POLICY_21: feeAmount >= 1000. */
    boolean rule21FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** POLICY_22: limitAmount >= 500. */
    boolean rule22LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** POLICY_23: attempts < 19. */
    boolean rule23Attempts(Policy policy) {
        return policy.getAttempts() < 19;
    }

    /** POLICY_24: term < 5. */
    boolean rule24Term(Policy policy) {
        return policy.getTerm() < 5;
    }

    /** POLICY_25: amount > 25000. */
    boolean rule25Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** POLICY_26: score > 26. */
    boolean rule26Score(Policy policy) {
        return policy.getScore() > 26;
    }

    /** POLICY_27: priority < 33. */
    boolean rule27Priority(Policy policy) {
        return policy.getPriority() < 33;
    }

    /** POLICY_28: ratePercent < 25.44. */
    boolean rule28RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("25.44")) < 0;
    }

    /** POLICY_29: feeAmount > 2500. */
    boolean rule29FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** POLICY_30: limitAmount > 5000. */
    boolean rule30LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** POLICY_31: attempts < 16. */
    boolean rule31Attempts(Policy policy) {
        return policy.getAttempts() < 16;
    }

    /** POLICY_32: term < 21. */
    boolean rule32Term(Policy policy) {
        return policy.getTerm() < 21;
    }

    /** POLICY_33: amount >= 10000. */
    boolean rule33Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** POLICY_34: score < 13. */
    boolean rule34Score(Policy policy) {
        return policy.getScore() < 13;
    }

    /** POLICY_35: priority > 4. */
    boolean rule35Priority(Policy policy) {
        return policy.getPriority() > 4;
    }

    /** POLICY_36: ratePercent > 21.05. */
    boolean rule36RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("21.05")) > 0;
    }

    /** POLICY_37: feeAmount > 5000. */
    boolean rule37FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** POLICY_38: limitAmount < 1000. */
    boolean rule38LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** POLICY_39: attempts < 12. */
    boolean rule39Attempts(Policy policy) {
        return policy.getAttempts() < 12;
    }

    /** POLICY_40: term > 9. */
    boolean rule40Term(Policy policy) {
        return policy.getTerm() > 9;
    }

    /** POLICY_41: amount < 5000. */
    boolean rule41Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** POLICY_42: score > 17. */
    boolean rule42Score(Policy policy) {
        return policy.getScore() > 17;
    }

    /** POLICY_43: priority < 6. */
    boolean rule43Priority(Policy policy) {
        return policy.getPriority() < 6;
    }

    /** POLICY_44: ratePercent >= 7.96. */
    boolean rule44RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("7.96")) >= 0;
    }

    /** POLICY_45: feeAmount < 10000. */
    boolean rule45FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** POLICY_46: limitAmount >= 250. */
    boolean rule46LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** POLICY_47: attempts >= 7. */
    boolean rule47Attempts(Policy policy) {
        return policy.getAttempts() >= 7;
    }

    /** POLICY_48: term < 12. */
    boolean rule48Term(Policy policy) {
        return policy.getTerm() < 12;
    }

    /** POLICY_49: amount > 2500. */
    boolean rule49Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** POLICY_50: score >= 24. */
    boolean rule50Score(Policy policy) {
        return policy.getScore() >= 24;
    }

    /** POLICY_51: priority >= 26. */
    boolean rule51Priority(Policy policy) {
        return policy.getPriority() >= 26;
    }

    /** POLICY_52: ratePercent < 12.74. */
    boolean rule52RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("12.74")) < 0;
    }

    /** POLICY_53: feeAmount >= 25000. */
    boolean rule53FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** POLICY_54: limitAmount < 250. */
    boolean rule54LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** POLICY_55: attempts < 16. */
    boolean rule55Attempts(Policy policy) {
        return policy.getAttempts() < 16;
    }

    /** POLICY_56: term < 29. */
    boolean rule56Term(Policy policy) {
        return policy.getTerm() < 29;
    }

    /** POLICY_57: amount > 500. */
    boolean rule57Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** POLICY_58: score < 17. */
    boolean rule58Score(Policy policy) {
        return policy.getScore() < 17;
    }

    /** POLICY_59: priority > 7. */
    boolean rule59Priority(Policy policy) {
        return policy.getPriority() > 7;
    }

    /** POLICY_60: ratePercent < 9.26. */
    boolean rule60RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("9.26")) < 0;
    }

    /** POLICY_61: feeAmount > 500. */
    boolean rule61FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** POLICY_62: limitAmount > 5000. */
    boolean rule62LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** POLICY_63: attempts >= 12. */
    boolean rule63Attempts(Policy policy) {
        return policy.getAttempts() >= 12;
    }

    /** POLICY_64: term > 27. */
    boolean rule64Term(Policy policy) {
        return policy.getTerm() > 27;
    }

    /** POLICY_65: amount < 1000. */
    boolean rule65Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** POLICY_66: score > 32. */
    boolean rule66Score(Policy policy) {
        return policy.getScore() > 32;
    }

    /** POLICY_67: priority > 35. */
    boolean rule67Priority(Policy policy) {
        return policy.getPriority() > 35;
    }

    /** POLICY_68: ratePercent > 10.41. */
    boolean rule68RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("10.41")) > 0;
    }

    /** POLICY_69: feeAmount > 250. */
    boolean rule69FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** POLICY_70: limitAmount > 500. */
    boolean rule70LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** POLICY_71: attempts < 16. */
    boolean rule71Attempts(Policy policy) {
        return policy.getAttempts() < 16;
    }

    /** POLICY_72: term > 20. */
    boolean rule72Term(Policy policy) {
        return policy.getTerm() > 20;
    }

    /** POLICY_73: amount >= 1000. */
    boolean rule73Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** POLICY_74: score > 11. */
    boolean rule74Score(Policy policy) {
        return policy.getScore() > 11;
    }

    /** POLICY_75: priority > 36. */
    boolean rule75Priority(Policy policy) {
        return policy.getPriority() > 36;
    }

    /** POLICY_76: ratePercent >= 20.21. */
    boolean rule76RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("20.21")) >= 0;
    }

    /** POLICY_77: feeAmount >= 25000. */
    boolean rule77FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** POLICY_78: limitAmount < 10000. */
    boolean rule78LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** POLICY_79: attempts < 27. */
    boolean rule79Attempts(Policy policy) {
        return policy.getAttempts() < 27;
    }

    /** POLICY_80: term < 15. */
    boolean rule80Term(Policy policy) {
        return policy.getTerm() < 15;
    }

    /** POLICY_81: amount > 25000. */
    boolean rule81Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** POLICY_82: score >= 4. */
    boolean rule82Score(Policy policy) {
        return policy.getScore() >= 4;
    }

    /** POLICY_83: priority < 32. */
    boolean rule83Priority(Policy policy) {
        return policy.getPriority() < 32;
    }

    /** POLICY_84: ratePercent >= 25.66. */
    boolean rule84RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("25.66")) >= 0;
    }

    /** POLICY_85: feeAmount > 500. */
    boolean rule85FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** POLICY_86: limitAmount >= 2500. */
    boolean rule86LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** POLICY_87: attempts < 27. */
    boolean rule87Attempts(Policy policy) {
        return policy.getAttempts() < 27;
    }

    /** POLICY_88: term > 17. */
    boolean rule88Term(Policy policy) {
        return policy.getTerm() > 17;
    }

    /** POLICY_89: amount > 1000. */
    boolean rule89Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** POLICY_90: score > 26. */
    boolean rule90Score(Policy policy) {
        return policy.getScore() > 26;
    }

    /** POLICY_91: priority < 2. */
    boolean rule91Priority(Policy policy) {
        return policy.getPriority() < 2;
    }

    /** POLICY_92: ratePercent >= 14.09. */
    boolean rule92RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("14.09")) >= 0;
    }

    /** POLICY_93: feeAmount > 250. */
    boolean rule93FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** POLICY_94: limitAmount < 25000. */
    boolean rule94LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** POLICY_95: attempts < 31. */
    boolean rule95Attempts(Policy policy) {
        return policy.getAttempts() < 31;
    }

    /** POLICY_96: term >= 20. */
    boolean rule96Term(Policy policy) {
        return policy.getTerm() >= 20;
    }

    /** POLICY_97: amount < 25000. */
    boolean rule97Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }
}

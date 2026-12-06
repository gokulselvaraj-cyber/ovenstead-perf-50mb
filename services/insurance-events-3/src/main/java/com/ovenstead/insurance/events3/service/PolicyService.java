package com.ovenstead.insurance.events3.service;

import com.ovenstead.insurance.events3.domain.Policy;
import com.ovenstead.insurance.events3.repository.PolicyRepository;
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
        if (rule1RatePercent(policy)) {
            problems.add("POLICY_01");
        }
        if (rule2Score(policy)) {
            problems.add("POLICY_02");
        }
        if (rule3FeeAmount(policy)) {
            problems.add("POLICY_03");
        }
        if (rule4Term(policy)) {
            problems.add("POLICY_04");
        }
        if (rule5LimitAmount(policy)) {
            problems.add("POLICY_05");
        }
        if (rule6Priority(policy)) {
            problems.add("POLICY_06");
        }
        if (rule7Attempts(policy)) {
            problems.add("POLICY_07");
        }
        if (rule8Amount(policy)) {
            problems.add("POLICY_08");
        }
        if (rule9RatePercent(policy)) {
            problems.add("POLICY_09");
        }
        if (rule10Score(policy)) {
            problems.add("POLICY_10");
        }
        if (rule11FeeAmount(policy)) {
            problems.add("POLICY_11");
        }
        if (rule12Term(policy)) {
            problems.add("POLICY_12");
        }
        if (rule13LimitAmount(policy)) {
            problems.add("POLICY_13");
        }
        if (rule14Priority(policy)) {
            problems.add("POLICY_14");
        }
        if (rule15Attempts(policy)) {
            problems.add("POLICY_15");
        }
        if (rule16Amount(policy)) {
            problems.add("POLICY_16");
        }
        if (rule17RatePercent(policy)) {
            problems.add("POLICY_17");
        }
        if (rule18Score(policy)) {
            problems.add("POLICY_18");
        }
        if (rule19FeeAmount(policy)) {
            problems.add("POLICY_19");
        }
        if (rule20Term(policy)) {
            problems.add("POLICY_20");
        }
        if (rule21LimitAmount(policy)) {
            problems.add("POLICY_21");
        }
        if (rule22Priority(policy)) {
            problems.add("POLICY_22");
        }
        if (rule23Attempts(policy)) {
            problems.add("POLICY_23");
        }
        if (rule24Amount(policy)) {
            problems.add("POLICY_24");
        }
        if (rule25RatePercent(policy)) {
            problems.add("POLICY_25");
        }
        if (rule26Score(policy)) {
            problems.add("POLICY_26");
        }
        if (rule27FeeAmount(policy)) {
            problems.add("POLICY_27");
        }
        if (rule28Term(policy)) {
            problems.add("POLICY_28");
        }
        if (rule29LimitAmount(policy)) {
            problems.add("POLICY_29");
        }
        if (rule30Priority(policy)) {
            problems.add("POLICY_30");
        }
        if (rule31Attempts(policy)) {
            problems.add("POLICY_31");
        }
        if (rule32Amount(policy)) {
            problems.add("POLICY_32");
        }
        if (rule33RatePercent(policy)) {
            problems.add("POLICY_33");
        }
        if (rule34Score(policy)) {
            problems.add("POLICY_34");
        }
        if (rule35FeeAmount(policy)) {
            problems.add("POLICY_35");
        }
        if (rule36Term(policy)) {
            problems.add("POLICY_36");
        }
        if (rule37LimitAmount(policy)) {
            problems.add("POLICY_37");
        }
        if (rule38Priority(policy)) {
            problems.add("POLICY_38");
        }
        if (rule39Attempts(policy)) {
            problems.add("POLICY_39");
        }
        if (rule40Amount(policy)) {
            problems.add("POLICY_40");
        }
        if (rule41RatePercent(policy)) {
            problems.add("POLICY_41");
        }
        if (rule42Score(policy)) {
            problems.add("POLICY_42");
        }
        if (rule43FeeAmount(policy)) {
            problems.add("POLICY_43");
        }
        if (rule44Term(policy)) {
            problems.add("POLICY_44");
        }
        if (rule45LimitAmount(policy)) {
            problems.add("POLICY_45");
        }
        if (rule46Priority(policy)) {
            problems.add("POLICY_46");
        }
        if (rule47Attempts(policy)) {
            problems.add("POLICY_47");
        }
        if (rule48Amount(policy)) {
            problems.add("POLICY_48");
        }
        if (rule49RatePercent(policy)) {
            problems.add("POLICY_49");
        }
        if (rule50Score(policy)) {
            problems.add("POLICY_50");
        }
        if (rule51FeeAmount(policy)) {
            problems.add("POLICY_51");
        }
        if (rule52Term(policy)) {
            problems.add("POLICY_52");
        }
        if (rule53LimitAmount(policy)) {
            problems.add("POLICY_53");
        }
        if (rule54Priority(policy)) {
            problems.add("POLICY_54");
        }
        if (rule55Attempts(policy)) {
            problems.add("POLICY_55");
        }
        if (rule56Amount(policy)) {
            problems.add("POLICY_56");
        }
        if (rule57RatePercent(policy)) {
            problems.add("POLICY_57");
        }
        if (rule58Score(policy)) {
            problems.add("POLICY_58");
        }
        if (rule59FeeAmount(policy)) {
            problems.add("POLICY_59");
        }
        if (rule60Term(policy)) {
            problems.add("POLICY_60");
        }
        if (rule61LimitAmount(policy)) {
            problems.add("POLICY_61");
        }
        if (rule62Priority(policy)) {
            problems.add("POLICY_62");
        }
        if (rule63Attempts(policy)) {
            problems.add("POLICY_63");
        }
        if (rule64Amount(policy)) {
            problems.add("POLICY_64");
        }
        if (rule65RatePercent(policy)) {
            problems.add("POLICY_65");
        }
        if (rule66Score(policy)) {
            problems.add("POLICY_66");
        }
        if (rule67FeeAmount(policy)) {
            problems.add("POLICY_67");
        }
        if (rule68Term(policy)) {
            problems.add("POLICY_68");
        }
        if (rule69LimitAmount(policy)) {
            problems.add("POLICY_69");
        }
        if (rule70Priority(policy)) {
            problems.add("POLICY_70");
        }
        if (rule71Attempts(policy)) {
            problems.add("POLICY_71");
        }
        if (rule72Amount(policy)) {
            problems.add("POLICY_72");
        }
        if (rule73RatePercent(policy)) {
            problems.add("POLICY_73");
        }
        if (rule74Score(policy)) {
            problems.add("POLICY_74");
        }
        if (rule75FeeAmount(policy)) {
            problems.add("POLICY_75");
        }
        if (rule76Term(policy)) {
            problems.add("POLICY_76");
        }
        if (rule77LimitAmount(policy)) {
            problems.add("POLICY_77");
        }
        if (rule78Priority(policy)) {
            problems.add("POLICY_78");
        }
        if (rule79Attempts(policy)) {
            problems.add("POLICY_79");
        }
        if (rule80Amount(policy)) {
            problems.add("POLICY_80");
        }
        if (rule81RatePercent(policy)) {
            problems.add("POLICY_81");
        }
        if (rule82Score(policy)) {
            problems.add("POLICY_82");
        }
        if (rule83FeeAmount(policy)) {
            problems.add("POLICY_83");
        }
        if (rule84Term(policy)) {
            problems.add("POLICY_84");
        }
        if (rule85LimitAmount(policy)) {
            problems.add("POLICY_85");
        }
        if (rule86Priority(policy)) {
            problems.add("POLICY_86");
        }
        if (rule87Attempts(policy)) {
            problems.add("POLICY_87");
        }
        if (rule88Amount(policy)) {
            problems.add("POLICY_88");
        }
        if (rule89RatePercent(policy)) {
            problems.add("POLICY_89");
        }
        if (rule90Score(policy)) {
            problems.add("POLICY_90");
        }
        if (rule91FeeAmount(policy)) {
            problems.add("POLICY_91");
        }
        if (rule92Term(policy)) {
            problems.add("POLICY_92");
        }
        if (rule93LimitAmount(policy)) {
            problems.add("POLICY_93");
        }
        if (rule94Priority(policy)) {
            problems.add("POLICY_94");
        }
        if (rule95Attempts(policy)) {
            problems.add("POLICY_95");
        }
        if (rule96Amount(policy)) {
            problems.add("POLICY_96");
        }
        if (rule97RatePercent(policy)) {
            problems.add("POLICY_97");
        }
        return problems;
    }

    /** POLICY_01: ratePercent >= 27.86. */
    boolean rule1RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("27.86")) >= 0;
    }

    /** POLICY_02: score > 14. */
    boolean rule2Score(Policy policy) {
        return policy.getScore() > 14;
    }

    /** POLICY_03: feeAmount > 25000. */
    boolean rule3FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** POLICY_04: term < 7. */
    boolean rule4Term(Policy policy) {
        return policy.getTerm() < 7;
    }

    /** POLICY_05: limitAmount < 5000. */
    boolean rule5LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** POLICY_06: priority > 12. */
    boolean rule6Priority(Policy policy) {
        return policy.getPriority() > 12;
    }

    /** POLICY_07: attempts >= 39. */
    boolean rule7Attempts(Policy policy) {
        return policy.getAttempts() >= 39;
    }

    /** POLICY_08: amount >= 1000. */
    boolean rule8Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** POLICY_09: ratePercent < 9.18. */
    boolean rule9RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("9.18")) < 0;
    }

    /** POLICY_10: score > 30. */
    boolean rule10Score(Policy policy) {
        return policy.getScore() > 30;
    }

    /** POLICY_11: feeAmount < 250. */
    boolean rule11FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** POLICY_12: term >= 37. */
    boolean rule12Term(Policy policy) {
        return policy.getTerm() >= 37;
    }

    /** POLICY_13: limitAmount >= 5000. */
    boolean rule13LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** POLICY_14: priority > 22. */
    boolean rule14Priority(Policy policy) {
        return policy.getPriority() > 22;
    }

    /** POLICY_15: attempts > 9. */
    boolean rule15Attempts(Policy policy) {
        return policy.getAttempts() > 9;
    }

    /** POLICY_16: amount > 500. */
    boolean rule16Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** POLICY_17: ratePercent < 1.87. */
    boolean rule17RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("1.87")) < 0;
    }

    /** POLICY_18: score < 20. */
    boolean rule18Score(Policy policy) {
        return policy.getScore() < 20;
    }

    /** POLICY_19: feeAmount >= 250. */
    boolean rule19FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** POLICY_20: term < 36. */
    boolean rule20Term(Policy policy) {
        return policy.getTerm() < 36;
    }

    /** POLICY_21: limitAmount < 250. */
    boolean rule21LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** POLICY_22: priority < 16. */
    boolean rule22Priority(Policy policy) {
        return policy.getPriority() < 16;
    }

    /** POLICY_23: attempts >= 33. */
    boolean rule23Attempts(Policy policy) {
        return policy.getAttempts() >= 33;
    }

    /** POLICY_24: amount >= 250. */
    boolean rule24Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** POLICY_25: ratePercent > 23.02. */
    boolean rule25RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("23.02")) > 0;
    }

    /** POLICY_26: score >= 13. */
    boolean rule26Score(Policy policy) {
        return policy.getScore() >= 13;
    }

    /** POLICY_27: feeAmount < 25000. */
    boolean rule27FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** POLICY_28: term > 22. */
    boolean rule28Term(Policy policy) {
        return policy.getTerm() > 22;
    }

    /** POLICY_29: limitAmount > 1000. */
    boolean rule29LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** POLICY_30: priority >= 8. */
    boolean rule30Priority(Policy policy) {
        return policy.getPriority() >= 8;
    }

    /** POLICY_31: attempts >= 14. */
    boolean rule31Attempts(Policy policy) {
        return policy.getAttempts() >= 14;
    }

    /** POLICY_32: amount > 5000. */
    boolean rule32Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** POLICY_33: ratePercent < 18.44. */
    boolean rule33RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("18.44")) < 0;
    }

    /** POLICY_34: score < 3. */
    boolean rule34Score(Policy policy) {
        return policy.getScore() < 3;
    }

    /** POLICY_35: feeAmount < 250. */
    boolean rule35FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** POLICY_36: term > 33. */
    boolean rule36Term(Policy policy) {
        return policy.getTerm() > 33;
    }

    /** POLICY_37: limitAmount < 2500. */
    boolean rule37LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** POLICY_38: priority > 35. */
    boolean rule38Priority(Policy policy) {
        return policy.getPriority() > 35;
    }

    /** POLICY_39: attempts < 40. */
    boolean rule39Attempts(Policy policy) {
        return policy.getAttempts() < 40;
    }

    /** POLICY_40: amount >= 1000. */
    boolean rule40Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** POLICY_41: ratePercent < 25.24. */
    boolean rule41RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("25.24")) < 0;
    }

    /** POLICY_42: score < 35. */
    boolean rule42Score(Policy policy) {
        return policy.getScore() < 35;
    }

    /** POLICY_43: feeAmount < 2500. */
    boolean rule43FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** POLICY_44: term >= 4. */
    boolean rule44Term(Policy policy) {
        return policy.getTerm() >= 4;
    }

    /** POLICY_45: limitAmount > 1000. */
    boolean rule45LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** POLICY_46: priority < 9. */
    boolean rule46Priority(Policy policy) {
        return policy.getPriority() < 9;
    }

    /** POLICY_47: attempts < 16. */
    boolean rule47Attempts(Policy policy) {
        return policy.getAttempts() < 16;
    }

    /** POLICY_48: amount > 1000. */
    boolean rule48Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** POLICY_49: ratePercent > 6.4. */
    boolean rule49RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("6.4")) > 0;
    }

    /** POLICY_50: score >= 30. */
    boolean rule50Score(Policy policy) {
        return policy.getScore() >= 30;
    }

    /** POLICY_51: feeAmount > 250. */
    boolean rule51FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** POLICY_52: term < 3. */
    boolean rule52Term(Policy policy) {
        return policy.getTerm() < 3;
    }

    /** POLICY_53: limitAmount < 500. */
    boolean rule53LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** POLICY_54: priority > 38. */
    boolean rule54Priority(Policy policy) {
        return policy.getPriority() > 38;
    }

    /** POLICY_55: attempts >= 7. */
    boolean rule55Attempts(Policy policy) {
        return policy.getAttempts() >= 7;
    }

    /** POLICY_56: amount > 250. */
    boolean rule56Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** POLICY_57: ratePercent < 7.44. */
    boolean rule57RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("7.44")) < 0;
    }

    /** POLICY_58: score > 34. */
    boolean rule58Score(Policy policy) {
        return policy.getScore() > 34;
    }

    /** POLICY_59: feeAmount > 5000. */
    boolean rule59FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** POLICY_60: term >= 15. */
    boolean rule60Term(Policy policy) {
        return policy.getTerm() >= 15;
    }

    /** POLICY_61: limitAmount >= 500. */
    boolean rule61LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** POLICY_62: priority >= 39. */
    boolean rule62Priority(Policy policy) {
        return policy.getPriority() >= 39;
    }

    /** POLICY_63: attempts >= 28. */
    boolean rule63Attempts(Policy policy) {
        return policy.getAttempts() >= 28;
    }

    /** POLICY_64: amount < 1000. */
    boolean rule64Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** POLICY_65: ratePercent < 20.83. */
    boolean rule65RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("20.83")) < 0;
    }

    /** POLICY_66: score >= 16. */
    boolean rule66Score(Policy policy) {
        return policy.getScore() >= 16;
    }

    /** POLICY_67: feeAmount < 5000. */
    boolean rule67FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** POLICY_68: term > 40. */
    boolean rule68Term(Policy policy) {
        return policy.getTerm() > 40;
    }

    /** POLICY_69: limitAmount >= 1000. */
    boolean rule69LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** POLICY_70: priority < 16. */
    boolean rule70Priority(Policy policy) {
        return policy.getPriority() < 16;
    }

    /** POLICY_71: attempts > 18. */
    boolean rule71Attempts(Policy policy) {
        return policy.getAttempts() > 18;
    }

    /** POLICY_72: amount > 250. */
    boolean rule72Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** POLICY_73: ratePercent < 10.92. */
    boolean rule73RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("10.92")) < 0;
    }

    /** POLICY_74: score < 24. */
    boolean rule74Score(Policy policy) {
        return policy.getScore() < 24;
    }

    /** POLICY_75: feeAmount < 500. */
    boolean rule75FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** POLICY_76: term > 3. */
    boolean rule76Term(Policy policy) {
        return policy.getTerm() > 3;
    }

    /** POLICY_77: limitAmount >= 2500. */
    boolean rule77LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** POLICY_78: priority >= 16. */
    boolean rule78Priority(Policy policy) {
        return policy.getPriority() >= 16;
    }

    /** POLICY_79: attempts < 24. */
    boolean rule79Attempts(Policy policy) {
        return policy.getAttempts() < 24;
    }

    /** POLICY_80: amount < 2500. */
    boolean rule80Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** POLICY_81: ratePercent > 5.4. */
    boolean rule81RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("5.4")) > 0;
    }

    /** POLICY_82: score >= 35. */
    boolean rule82Score(Policy policy) {
        return policy.getScore() >= 35;
    }

    /** POLICY_83: feeAmount >= 10000. */
    boolean rule83FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** POLICY_84: term > 32. */
    boolean rule84Term(Policy policy) {
        return policy.getTerm() > 32;
    }

    /** POLICY_85: limitAmount < 250. */
    boolean rule85LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** POLICY_86: priority > 36. */
    boolean rule86Priority(Policy policy) {
        return policy.getPriority() > 36;
    }

    /** POLICY_87: attempts > 38. */
    boolean rule87Attempts(Policy policy) {
        return policy.getAttempts() > 38;
    }

    /** POLICY_88: amount > 25000. */
    boolean rule88Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** POLICY_89: ratePercent > 19.67. */
    boolean rule89RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("19.67")) > 0;
    }

    /** POLICY_90: score < 38. */
    boolean rule90Score(Policy policy) {
        return policy.getScore() < 38;
    }

    /** POLICY_91: feeAmount >= 500. */
    boolean rule91FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** POLICY_92: term >= 9. */
    boolean rule92Term(Policy policy) {
        return policy.getTerm() >= 9;
    }

    /** POLICY_93: limitAmount >= 2500. */
    boolean rule93LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** POLICY_94: priority < 5. */
    boolean rule94Priority(Policy policy) {
        return policy.getPriority() < 5;
    }

    /** POLICY_95: attempts > 16. */
    boolean rule95Attempts(Policy policy) {
        return policy.getAttempts() > 16;
    }

    /** POLICY_96: amount > 2500. */
    boolean rule96Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** POLICY_97: ratePercent < 6.02. */
    boolean rule97RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("6.02")) < 0;
    }
}

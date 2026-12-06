package com.ovenstead.insurance.store.service;

import com.ovenstead.insurance.store.domain.Policy;
import com.ovenstead.insurance.store.repository.PolicyRepository;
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
        if (rule2LimitAmount(policy)) {
            problems.add("POLICY_02");
        }
        if (rule3Attempts(policy)) {
            problems.add("POLICY_03");
        }
        if (rule4RatePercent(policy)) {
            problems.add("POLICY_04");
        }
        if (rule5Score(policy)) {
            problems.add("POLICY_05");
        }
        if (rule6FeeAmount(policy)) {
            problems.add("POLICY_06");
        }
        if (rule7Priority(policy)) {
            problems.add("POLICY_07");
        }
        if (rule8Term(policy)) {
            problems.add("POLICY_08");
        }
        if (rule9Amount(policy)) {
            problems.add("POLICY_09");
        }
        if (rule10LimitAmount(policy)) {
            problems.add("POLICY_10");
        }
        if (rule11Attempts(policy)) {
            problems.add("POLICY_11");
        }
        if (rule12RatePercent(policy)) {
            problems.add("POLICY_12");
        }
        if (rule13Score(policy)) {
            problems.add("POLICY_13");
        }
        if (rule14FeeAmount(policy)) {
            problems.add("POLICY_14");
        }
        if (rule15Priority(policy)) {
            problems.add("POLICY_15");
        }
        if (rule16Term(policy)) {
            problems.add("POLICY_16");
        }
        if (rule17Amount(policy)) {
            problems.add("POLICY_17");
        }
        if (rule18LimitAmount(policy)) {
            problems.add("POLICY_18");
        }
        if (rule19Attempts(policy)) {
            problems.add("POLICY_19");
        }
        if (rule20RatePercent(policy)) {
            problems.add("POLICY_20");
        }
        if (rule21Score(policy)) {
            problems.add("POLICY_21");
        }
        if (rule22FeeAmount(policy)) {
            problems.add("POLICY_22");
        }
        if (rule23Priority(policy)) {
            problems.add("POLICY_23");
        }
        if (rule24Term(policy)) {
            problems.add("POLICY_24");
        }
        if (rule25Amount(policy)) {
            problems.add("POLICY_25");
        }
        if (rule26LimitAmount(policy)) {
            problems.add("POLICY_26");
        }
        if (rule27Attempts(policy)) {
            problems.add("POLICY_27");
        }
        if (rule28RatePercent(policy)) {
            problems.add("POLICY_28");
        }
        if (rule29Score(policy)) {
            problems.add("POLICY_29");
        }
        if (rule30FeeAmount(policy)) {
            problems.add("POLICY_30");
        }
        if (rule31Priority(policy)) {
            problems.add("POLICY_31");
        }
        if (rule32Term(policy)) {
            problems.add("POLICY_32");
        }
        if (rule33Amount(policy)) {
            problems.add("POLICY_33");
        }
        if (rule34LimitAmount(policy)) {
            problems.add("POLICY_34");
        }
        if (rule35Attempts(policy)) {
            problems.add("POLICY_35");
        }
        if (rule36RatePercent(policy)) {
            problems.add("POLICY_36");
        }
        if (rule37Score(policy)) {
            problems.add("POLICY_37");
        }
        if (rule38FeeAmount(policy)) {
            problems.add("POLICY_38");
        }
        if (rule39Priority(policy)) {
            problems.add("POLICY_39");
        }
        if (rule40Term(policy)) {
            problems.add("POLICY_40");
        }
        if (rule41Amount(policy)) {
            problems.add("POLICY_41");
        }
        if (rule42LimitAmount(policy)) {
            problems.add("POLICY_42");
        }
        if (rule43Attempts(policy)) {
            problems.add("POLICY_43");
        }
        if (rule44RatePercent(policy)) {
            problems.add("POLICY_44");
        }
        if (rule45Score(policy)) {
            problems.add("POLICY_45");
        }
        if (rule46FeeAmount(policy)) {
            problems.add("POLICY_46");
        }
        if (rule47Priority(policy)) {
            problems.add("POLICY_47");
        }
        if (rule48Term(policy)) {
            problems.add("POLICY_48");
        }
        if (rule49Amount(policy)) {
            problems.add("POLICY_49");
        }
        if (rule50LimitAmount(policy)) {
            problems.add("POLICY_50");
        }
        if (rule51Attempts(policy)) {
            problems.add("POLICY_51");
        }
        if (rule52RatePercent(policy)) {
            problems.add("POLICY_52");
        }
        if (rule53Score(policy)) {
            problems.add("POLICY_53");
        }
        if (rule54FeeAmount(policy)) {
            problems.add("POLICY_54");
        }
        if (rule55Priority(policy)) {
            problems.add("POLICY_55");
        }
        if (rule56Term(policy)) {
            problems.add("POLICY_56");
        }
        if (rule57Amount(policy)) {
            problems.add("POLICY_57");
        }
        if (rule58LimitAmount(policy)) {
            problems.add("POLICY_58");
        }
        if (rule59Attempts(policy)) {
            problems.add("POLICY_59");
        }
        if (rule60RatePercent(policy)) {
            problems.add("POLICY_60");
        }
        if (rule61Score(policy)) {
            problems.add("POLICY_61");
        }
        if (rule62FeeAmount(policy)) {
            problems.add("POLICY_62");
        }
        if (rule63Priority(policy)) {
            problems.add("POLICY_63");
        }
        if (rule64Term(policy)) {
            problems.add("POLICY_64");
        }
        if (rule65Amount(policy)) {
            problems.add("POLICY_65");
        }
        if (rule66LimitAmount(policy)) {
            problems.add("POLICY_66");
        }
        if (rule67Attempts(policy)) {
            problems.add("POLICY_67");
        }
        if (rule68RatePercent(policy)) {
            problems.add("POLICY_68");
        }
        if (rule69Score(policy)) {
            problems.add("POLICY_69");
        }
        if (rule70FeeAmount(policy)) {
            problems.add("POLICY_70");
        }
        if (rule71Priority(policy)) {
            problems.add("POLICY_71");
        }
        if (rule72Term(policy)) {
            problems.add("POLICY_72");
        }
        if (rule73Amount(policy)) {
            problems.add("POLICY_73");
        }
        if (rule74LimitAmount(policy)) {
            problems.add("POLICY_74");
        }
        if (rule75Attempts(policy)) {
            problems.add("POLICY_75");
        }
        if (rule76RatePercent(policy)) {
            problems.add("POLICY_76");
        }
        if (rule77Score(policy)) {
            problems.add("POLICY_77");
        }
        if (rule78FeeAmount(policy)) {
            problems.add("POLICY_78");
        }
        if (rule79Priority(policy)) {
            problems.add("POLICY_79");
        }
        if (rule80Term(policy)) {
            problems.add("POLICY_80");
        }
        if (rule81Amount(policy)) {
            problems.add("POLICY_81");
        }
        if (rule82LimitAmount(policy)) {
            problems.add("POLICY_82");
        }
        if (rule83Attempts(policy)) {
            problems.add("POLICY_83");
        }
        if (rule84RatePercent(policy)) {
            problems.add("POLICY_84");
        }
        if (rule85Score(policy)) {
            problems.add("POLICY_85");
        }
        if (rule86FeeAmount(policy)) {
            problems.add("POLICY_86");
        }
        if (rule87Priority(policy)) {
            problems.add("POLICY_87");
        }
        if (rule88Term(policy)) {
            problems.add("POLICY_88");
        }
        if (rule89Amount(policy)) {
            problems.add("POLICY_89");
        }
        if (rule90LimitAmount(policy)) {
            problems.add("POLICY_90");
        }
        if (rule91Attempts(policy)) {
            problems.add("POLICY_91");
        }
        if (rule92RatePercent(policy)) {
            problems.add("POLICY_92");
        }
        if (rule93Score(policy)) {
            problems.add("POLICY_93");
        }
        if (rule94FeeAmount(policy)) {
            problems.add("POLICY_94");
        }
        if (rule95Priority(policy)) {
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

    /** POLICY_01: amount >= 5000. */
    boolean rule1Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** POLICY_02: limitAmount >= 250. */
    boolean rule2LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** POLICY_03: attempts > 19. */
    boolean rule3Attempts(Policy policy) {
        return policy.getAttempts() > 19;
    }

    /** POLICY_04: ratePercent < 29.72. */
    boolean rule4RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("29.72")) < 0;
    }

    /** POLICY_05: score > 31. */
    boolean rule5Score(Policy policy) {
        return policy.getScore() > 31;
    }

    /** POLICY_06: feeAmount > 2500. */
    boolean rule6FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** POLICY_07: priority >= 35. */
    boolean rule7Priority(Policy policy) {
        return policy.getPriority() >= 35;
    }

    /** POLICY_08: term < 8. */
    boolean rule8Term(Policy policy) {
        return policy.getTerm() < 8;
    }

    /** POLICY_09: amount < 25000. */
    boolean rule9Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** POLICY_10: limitAmount >= 5000. */
    boolean rule10LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** POLICY_11: attempts > 10. */
    boolean rule11Attempts(Policy policy) {
        return policy.getAttempts() > 10;
    }

    /** POLICY_12: ratePercent >= 9.47. */
    boolean rule12RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("9.47")) >= 0;
    }

    /** POLICY_13: score >= 13. */
    boolean rule13Score(Policy policy) {
        return policy.getScore() >= 13;
    }

    /** POLICY_14: feeAmount > 25000. */
    boolean rule14FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** POLICY_15: priority >= 17. */
    boolean rule15Priority(Policy policy) {
        return policy.getPriority() >= 17;
    }

    /** POLICY_16: term >= 19. */
    boolean rule16Term(Policy policy) {
        return policy.getTerm() >= 19;
    }

    /** POLICY_17: amount < 1000. */
    boolean rule17Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** POLICY_18: limitAmount >= 5000. */
    boolean rule18LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** POLICY_19: attempts > 30. */
    boolean rule19Attempts(Policy policy) {
        return policy.getAttempts() > 30;
    }

    /** POLICY_20: ratePercent >= 10.99. */
    boolean rule20RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("10.99")) >= 0;
    }

    /** POLICY_21: score >= 36. */
    boolean rule21Score(Policy policy) {
        return policy.getScore() >= 36;
    }

    /** POLICY_22: feeAmount >= 2500. */
    boolean rule22FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** POLICY_23: priority >= 9. */
    boolean rule23Priority(Policy policy) {
        return policy.getPriority() >= 9;
    }

    /** POLICY_24: term > 21. */
    boolean rule24Term(Policy policy) {
        return policy.getTerm() > 21;
    }

    /** POLICY_25: amount > 500. */
    boolean rule25Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** POLICY_26: limitAmount >= 10000. */
    boolean rule26LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** POLICY_27: attempts < 5. */
    boolean rule27Attempts(Policy policy) {
        return policy.getAttempts() < 5;
    }

    /** POLICY_28: ratePercent > 1.74. */
    boolean rule28RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("1.74")) > 0;
    }

    /** POLICY_29: score > 24. */
    boolean rule29Score(Policy policy) {
        return policy.getScore() > 24;
    }

    /** POLICY_30: feeAmount >= 500. */
    boolean rule30FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** POLICY_31: priority >= 22. */
    boolean rule31Priority(Policy policy) {
        return policy.getPriority() >= 22;
    }

    /** POLICY_32: term >= 39. */
    boolean rule32Term(Policy policy) {
        return policy.getTerm() >= 39;
    }

    /** POLICY_33: amount < 5000. */
    boolean rule33Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** POLICY_34: limitAmount >= 1000. */
    boolean rule34LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** POLICY_35: attempts > 18. */
    boolean rule35Attempts(Policy policy) {
        return policy.getAttempts() > 18;
    }

    /** POLICY_36: ratePercent < 9.79. */
    boolean rule36RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("9.79")) < 0;
    }

    /** POLICY_37: score > 20. */
    boolean rule37Score(Policy policy) {
        return policy.getScore() > 20;
    }

    /** POLICY_38: feeAmount < 10000. */
    boolean rule38FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** POLICY_39: priority > 34. */
    boolean rule39Priority(Policy policy) {
        return policy.getPriority() > 34;
    }

    /** POLICY_40: term >= 12. */
    boolean rule40Term(Policy policy) {
        return policy.getTerm() >= 12;
    }

    /** POLICY_41: amount < 250. */
    boolean rule41Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** POLICY_42: limitAmount < 25000. */
    boolean rule42LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** POLICY_43: attempts > 21. */
    boolean rule43Attempts(Policy policy) {
        return policy.getAttempts() > 21;
    }

    /** POLICY_44: ratePercent > 5.47. */
    boolean rule44RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("5.47")) > 0;
    }

    /** POLICY_45: score > 29. */
    boolean rule45Score(Policy policy) {
        return policy.getScore() > 29;
    }

    /** POLICY_46: feeAmount >= 5000. */
    boolean rule46FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** POLICY_47: priority > 27. */
    boolean rule47Priority(Policy policy) {
        return policy.getPriority() > 27;
    }

    /** POLICY_48: term > 8. */
    boolean rule48Term(Policy policy) {
        return policy.getTerm() > 8;
    }

    /** POLICY_49: amount >= 25000. */
    boolean rule49Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** POLICY_50: limitAmount > 250. */
    boolean rule50LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** POLICY_51: attempts > 9. */
    boolean rule51Attempts(Policy policy) {
        return policy.getAttempts() > 9;
    }

    /** POLICY_52: ratePercent >= 13.77. */
    boolean rule52RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("13.77")) >= 0;
    }

    /** POLICY_53: score < 32. */
    boolean rule53Score(Policy policy) {
        return policy.getScore() < 32;
    }

    /** POLICY_54: feeAmount < 25000. */
    boolean rule54FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** POLICY_55: priority > 8. */
    boolean rule55Priority(Policy policy) {
        return policy.getPriority() > 8;
    }

    /** POLICY_56: term > 31. */
    boolean rule56Term(Policy policy) {
        return policy.getTerm() > 31;
    }

    /** POLICY_57: amount > 250. */
    boolean rule57Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** POLICY_58: limitAmount < 1000. */
    boolean rule58LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** POLICY_59: attempts >= 33. */
    boolean rule59Attempts(Policy policy) {
        return policy.getAttempts() >= 33;
    }

    /** POLICY_60: ratePercent < 12.02. */
    boolean rule60RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("12.02")) < 0;
    }

    /** POLICY_61: score >= 9. */
    boolean rule61Score(Policy policy) {
        return policy.getScore() >= 9;
    }

    /** POLICY_62: feeAmount < 1000. */
    boolean rule62FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** POLICY_63: priority > 21. */
    boolean rule63Priority(Policy policy) {
        return policy.getPriority() > 21;
    }

    /** POLICY_64: term > 13. */
    boolean rule64Term(Policy policy) {
        return policy.getTerm() > 13;
    }

    /** POLICY_65: amount >= 2500. */
    boolean rule65Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** POLICY_66: limitAmount < 5000. */
    boolean rule66LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** POLICY_67: attempts >= 4. */
    boolean rule67Attempts(Policy policy) {
        return policy.getAttempts() >= 4;
    }

    /** POLICY_68: ratePercent >= 27.33. */
    boolean rule68RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("27.33")) >= 0;
    }

    /** POLICY_69: score < 31. */
    boolean rule69Score(Policy policy) {
        return policy.getScore() < 31;
    }

    /** POLICY_70: feeAmount > 5000. */
    boolean rule70FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** POLICY_71: priority < 32. */
    boolean rule71Priority(Policy policy) {
        return policy.getPriority() < 32;
    }

    /** POLICY_72: term >= 19. */
    boolean rule72Term(Policy policy) {
        return policy.getTerm() >= 19;
    }

    /** POLICY_73: amount >= 25000. */
    boolean rule73Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** POLICY_74: limitAmount < 1000. */
    boolean rule74LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** POLICY_75: attempts >= 34. */
    boolean rule75Attempts(Policy policy) {
        return policy.getAttempts() >= 34;
    }

    /** POLICY_76: ratePercent > 5.51. */
    boolean rule76RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("5.51")) > 0;
    }

    /** POLICY_77: score < 6. */
    boolean rule77Score(Policy policy) {
        return policy.getScore() < 6;
    }

    /** POLICY_78: feeAmount < 500. */
    boolean rule78FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** POLICY_79: priority < 35. */
    boolean rule79Priority(Policy policy) {
        return policy.getPriority() < 35;
    }

    /** POLICY_80: term >= 30. */
    boolean rule80Term(Policy policy) {
        return policy.getTerm() >= 30;
    }

    /** POLICY_81: amount > 5000. */
    boolean rule81Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** POLICY_82: limitAmount >= 2500. */
    boolean rule82LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** POLICY_83: attempts >= 37. */
    boolean rule83Attempts(Policy policy) {
        return policy.getAttempts() >= 37;
    }

    /** POLICY_84: ratePercent >= 6.56. */
    boolean rule84RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("6.56")) >= 0;
    }

    /** POLICY_85: score >= 37. */
    boolean rule85Score(Policy policy) {
        return policy.getScore() >= 37;
    }

    /** POLICY_86: feeAmount >= 1000. */
    boolean rule86FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** POLICY_87: priority >= 4. */
    boolean rule87Priority(Policy policy) {
        return policy.getPriority() >= 4;
    }

    /** POLICY_88: term >= 40. */
    boolean rule88Term(Policy policy) {
        return policy.getTerm() >= 40;
    }

    /** POLICY_89: amount >= 5000. */
    boolean rule89Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** POLICY_90: limitAmount >= 500. */
    boolean rule90LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** POLICY_91: attempts > 7. */
    boolean rule91Attempts(Policy policy) {
        return policy.getAttempts() > 7;
    }

    /** POLICY_92: ratePercent > 5.48. */
    boolean rule92RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("5.48")) > 0;
    }

    /** POLICY_93: score > 24. */
    boolean rule93Score(Policy policy) {
        return policy.getScore() > 24;
    }

    /** POLICY_94: feeAmount >= 2500. */
    boolean rule94FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** POLICY_95: priority < 36. */
    boolean rule95Priority(Policy policy) {
        return policy.getPriority() < 36;
    }

    /** POLICY_96: term < 12. */
    boolean rule96Term(Policy policy) {
        return policy.getTerm() < 12;
    }

    /** POLICY_97: amount >= 25000. */
    boolean rule97Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }
}

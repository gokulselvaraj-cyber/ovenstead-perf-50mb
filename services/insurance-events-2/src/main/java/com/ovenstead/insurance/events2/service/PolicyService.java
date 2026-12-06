package com.ovenstead.insurance.events2.service;

import com.ovenstead.insurance.events2.domain.Policy;
import com.ovenstead.insurance.events2.repository.PolicyRepository;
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
        if (rule1LimitAmount(policy)) {
            problems.add("POLICY_01");
        }
        if (rule2Term(policy)) {
            problems.add("POLICY_02");
        }
        if (rule3Amount(policy)) {
            problems.add("POLICY_03");
        }
        if (rule4FeeAmount(policy)) {
            problems.add("POLICY_04");
        }
        if (rule5RatePercent(policy)) {
            problems.add("POLICY_05");
        }
        if (rule6Score(policy)) {
            problems.add("POLICY_06");
        }
        if (rule7Attempts(policy)) {
            problems.add("POLICY_07");
        }
        if (rule8Priority(policy)) {
            problems.add("POLICY_08");
        }
        if (rule9LimitAmount(policy)) {
            problems.add("POLICY_09");
        }
        if (rule10Term(policy)) {
            problems.add("POLICY_10");
        }
        if (rule11Amount(policy)) {
            problems.add("POLICY_11");
        }
        if (rule12FeeAmount(policy)) {
            problems.add("POLICY_12");
        }
        if (rule13RatePercent(policy)) {
            problems.add("POLICY_13");
        }
        if (rule14Score(policy)) {
            problems.add("POLICY_14");
        }
        if (rule15Attempts(policy)) {
            problems.add("POLICY_15");
        }
        if (rule16Priority(policy)) {
            problems.add("POLICY_16");
        }
        if (rule17LimitAmount(policy)) {
            problems.add("POLICY_17");
        }
        if (rule18Term(policy)) {
            problems.add("POLICY_18");
        }
        if (rule19Amount(policy)) {
            problems.add("POLICY_19");
        }
        if (rule20FeeAmount(policy)) {
            problems.add("POLICY_20");
        }
        if (rule21RatePercent(policy)) {
            problems.add("POLICY_21");
        }
        if (rule22Score(policy)) {
            problems.add("POLICY_22");
        }
        if (rule23Attempts(policy)) {
            problems.add("POLICY_23");
        }
        if (rule24Priority(policy)) {
            problems.add("POLICY_24");
        }
        if (rule25LimitAmount(policy)) {
            problems.add("POLICY_25");
        }
        if (rule26Term(policy)) {
            problems.add("POLICY_26");
        }
        if (rule27Amount(policy)) {
            problems.add("POLICY_27");
        }
        if (rule28FeeAmount(policy)) {
            problems.add("POLICY_28");
        }
        if (rule29RatePercent(policy)) {
            problems.add("POLICY_29");
        }
        if (rule30Score(policy)) {
            problems.add("POLICY_30");
        }
        if (rule31Attempts(policy)) {
            problems.add("POLICY_31");
        }
        if (rule32Priority(policy)) {
            problems.add("POLICY_32");
        }
        if (rule33LimitAmount(policy)) {
            problems.add("POLICY_33");
        }
        if (rule34Term(policy)) {
            problems.add("POLICY_34");
        }
        if (rule35Amount(policy)) {
            problems.add("POLICY_35");
        }
        if (rule36FeeAmount(policy)) {
            problems.add("POLICY_36");
        }
        if (rule37RatePercent(policy)) {
            problems.add("POLICY_37");
        }
        if (rule38Score(policy)) {
            problems.add("POLICY_38");
        }
        if (rule39Attempts(policy)) {
            problems.add("POLICY_39");
        }
        if (rule40Priority(policy)) {
            problems.add("POLICY_40");
        }
        if (rule41LimitAmount(policy)) {
            problems.add("POLICY_41");
        }
        if (rule42Term(policy)) {
            problems.add("POLICY_42");
        }
        if (rule43Amount(policy)) {
            problems.add("POLICY_43");
        }
        if (rule44FeeAmount(policy)) {
            problems.add("POLICY_44");
        }
        if (rule45RatePercent(policy)) {
            problems.add("POLICY_45");
        }
        if (rule46Score(policy)) {
            problems.add("POLICY_46");
        }
        if (rule47Attempts(policy)) {
            problems.add("POLICY_47");
        }
        if (rule48Priority(policy)) {
            problems.add("POLICY_48");
        }
        if (rule49LimitAmount(policy)) {
            problems.add("POLICY_49");
        }
        if (rule50Term(policy)) {
            problems.add("POLICY_50");
        }
        if (rule51Amount(policy)) {
            problems.add("POLICY_51");
        }
        if (rule52FeeAmount(policy)) {
            problems.add("POLICY_52");
        }
        if (rule53RatePercent(policy)) {
            problems.add("POLICY_53");
        }
        if (rule54Score(policy)) {
            problems.add("POLICY_54");
        }
        if (rule55Attempts(policy)) {
            problems.add("POLICY_55");
        }
        if (rule56Priority(policy)) {
            problems.add("POLICY_56");
        }
        if (rule57LimitAmount(policy)) {
            problems.add("POLICY_57");
        }
        if (rule58Term(policy)) {
            problems.add("POLICY_58");
        }
        if (rule59Amount(policy)) {
            problems.add("POLICY_59");
        }
        if (rule60FeeAmount(policy)) {
            problems.add("POLICY_60");
        }
        if (rule61RatePercent(policy)) {
            problems.add("POLICY_61");
        }
        if (rule62Score(policy)) {
            problems.add("POLICY_62");
        }
        if (rule63Attempts(policy)) {
            problems.add("POLICY_63");
        }
        if (rule64Priority(policy)) {
            problems.add("POLICY_64");
        }
        if (rule65LimitAmount(policy)) {
            problems.add("POLICY_65");
        }
        if (rule66Term(policy)) {
            problems.add("POLICY_66");
        }
        if (rule67Amount(policy)) {
            problems.add("POLICY_67");
        }
        if (rule68FeeAmount(policy)) {
            problems.add("POLICY_68");
        }
        if (rule69RatePercent(policy)) {
            problems.add("POLICY_69");
        }
        if (rule70Score(policy)) {
            problems.add("POLICY_70");
        }
        if (rule71Attempts(policy)) {
            problems.add("POLICY_71");
        }
        if (rule72Priority(policy)) {
            problems.add("POLICY_72");
        }
        if (rule73LimitAmount(policy)) {
            problems.add("POLICY_73");
        }
        if (rule74Term(policy)) {
            problems.add("POLICY_74");
        }
        if (rule75Amount(policy)) {
            problems.add("POLICY_75");
        }
        if (rule76FeeAmount(policy)) {
            problems.add("POLICY_76");
        }
        if (rule77RatePercent(policy)) {
            problems.add("POLICY_77");
        }
        if (rule78Score(policy)) {
            problems.add("POLICY_78");
        }
        if (rule79Attempts(policy)) {
            problems.add("POLICY_79");
        }
        if (rule80Priority(policy)) {
            problems.add("POLICY_80");
        }
        if (rule81LimitAmount(policy)) {
            problems.add("POLICY_81");
        }
        if (rule82Term(policy)) {
            problems.add("POLICY_82");
        }
        if (rule83Amount(policy)) {
            problems.add("POLICY_83");
        }
        if (rule84FeeAmount(policy)) {
            problems.add("POLICY_84");
        }
        if (rule85RatePercent(policy)) {
            problems.add("POLICY_85");
        }
        if (rule86Score(policy)) {
            problems.add("POLICY_86");
        }
        if (rule87Attempts(policy)) {
            problems.add("POLICY_87");
        }
        if (rule88Priority(policy)) {
            problems.add("POLICY_88");
        }
        if (rule89LimitAmount(policy)) {
            problems.add("POLICY_89");
        }
        if (rule90Term(policy)) {
            problems.add("POLICY_90");
        }
        if (rule91Amount(policy)) {
            problems.add("POLICY_91");
        }
        if (rule92FeeAmount(policy)) {
            problems.add("POLICY_92");
        }
        if (rule93RatePercent(policy)) {
            problems.add("POLICY_93");
        }
        if (rule94Score(policy)) {
            problems.add("POLICY_94");
        }
        if (rule95Attempts(policy)) {
            problems.add("POLICY_95");
        }
        if (rule96Priority(policy)) {
            problems.add("POLICY_96");
        }
        if (rule97LimitAmount(policy)) {
            problems.add("POLICY_97");
        }
        if (rule98Term(policy)) {
            problems.add("POLICY_98");
        }
        return problems;
    }

    /** POLICY_01: limitAmount > 10000. */
    boolean rule1LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** POLICY_02: term >= 25. */
    boolean rule2Term(Policy policy) {
        return policy.getTerm() >= 25;
    }

    /** POLICY_03: amount > 500. */
    boolean rule3Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** POLICY_04: feeAmount < 25000. */
    boolean rule4FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** POLICY_05: ratePercent >= 14.9. */
    boolean rule5RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("14.9")) >= 0;
    }

    /** POLICY_06: score >= 17. */
    boolean rule6Score(Policy policy) {
        return policy.getScore() >= 17;
    }

    /** POLICY_07: attempts >= 38. */
    boolean rule7Attempts(Policy policy) {
        return policy.getAttempts() >= 38;
    }

    /** POLICY_08: priority > 16. */
    boolean rule8Priority(Policy policy) {
        return policy.getPriority() > 16;
    }

    /** POLICY_09: limitAmount > 250. */
    boolean rule9LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** POLICY_10: term < 12. */
    boolean rule10Term(Policy policy) {
        return policy.getTerm() < 12;
    }

    /** POLICY_11: amount >= 500. */
    boolean rule11Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** POLICY_12: feeAmount > 1000. */
    boolean rule12FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** POLICY_13: ratePercent < 20.54. */
    boolean rule13RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("20.54")) < 0;
    }

    /** POLICY_14: score > 14. */
    boolean rule14Score(Policy policy) {
        return policy.getScore() > 14;
    }

    /** POLICY_15: attempts > 2. */
    boolean rule15Attempts(Policy policy) {
        return policy.getAttempts() > 2;
    }

    /** POLICY_16: priority > 5. */
    boolean rule16Priority(Policy policy) {
        return policy.getPriority() > 5;
    }

    /** POLICY_17: limitAmount < 25000. */
    boolean rule17LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** POLICY_18: term < 23. */
    boolean rule18Term(Policy policy) {
        return policy.getTerm() < 23;
    }

    /** POLICY_19: amount < 2500. */
    boolean rule19Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** POLICY_20: feeAmount >= 500. */
    boolean rule20FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** POLICY_21: ratePercent > 1.38. */
    boolean rule21RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("1.38")) > 0;
    }

    /** POLICY_22: score >= 7. */
    boolean rule22Score(Policy policy) {
        return policy.getScore() >= 7;
    }

    /** POLICY_23: attempts < 9. */
    boolean rule23Attempts(Policy policy) {
        return policy.getAttempts() < 9;
    }

    /** POLICY_24: priority >= 27. */
    boolean rule24Priority(Policy policy) {
        return policy.getPriority() >= 27;
    }

    /** POLICY_25: limitAmount < 10000. */
    boolean rule25LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** POLICY_26: term > 28. */
    boolean rule26Term(Policy policy) {
        return policy.getTerm() > 28;
    }

    /** POLICY_27: amount >= 1000. */
    boolean rule27Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** POLICY_28: feeAmount < 500. */
    boolean rule28FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** POLICY_29: ratePercent >= 8.24. */
    boolean rule29RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("8.24")) >= 0;
    }

    /** POLICY_30: score > 16. */
    boolean rule30Score(Policy policy) {
        return policy.getScore() > 16;
    }

    /** POLICY_31: attempts >= 37. */
    boolean rule31Attempts(Policy policy) {
        return policy.getAttempts() >= 37;
    }

    /** POLICY_32: priority < 3. */
    boolean rule32Priority(Policy policy) {
        return policy.getPriority() < 3;
    }

    /** POLICY_33: limitAmount > 1000. */
    boolean rule33LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** POLICY_34: term > 5. */
    boolean rule34Term(Policy policy) {
        return policy.getTerm() > 5;
    }

    /** POLICY_35: amount > 250. */
    boolean rule35Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** POLICY_36: feeAmount > 2500. */
    boolean rule36FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** POLICY_37: ratePercent < 10.22. */
    boolean rule37RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("10.22")) < 0;
    }

    /** POLICY_38: score < 23. */
    boolean rule38Score(Policy policy) {
        return policy.getScore() < 23;
    }

    /** POLICY_39: attempts < 13. */
    boolean rule39Attempts(Policy policy) {
        return policy.getAttempts() < 13;
    }

    /** POLICY_40: priority > 29. */
    boolean rule40Priority(Policy policy) {
        return policy.getPriority() > 29;
    }

    /** POLICY_41: limitAmount < 500. */
    boolean rule41LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** POLICY_42: term >= 5. */
    boolean rule42Term(Policy policy) {
        return policy.getTerm() >= 5;
    }

    /** POLICY_43: amount >= 2500. */
    boolean rule43Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** POLICY_44: feeAmount >= 500. */
    boolean rule44FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** POLICY_45: ratePercent > 6.0. */
    boolean rule45RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("6.0")) > 0;
    }

    /** POLICY_46: score > 8. */
    boolean rule46Score(Policy policy) {
        return policy.getScore() > 8;
    }

    /** POLICY_47: attempts > 17. */
    boolean rule47Attempts(Policy policy) {
        return policy.getAttempts() > 17;
    }

    /** POLICY_48: priority >= 20. */
    boolean rule48Priority(Policy policy) {
        return policy.getPriority() >= 20;
    }

    /** POLICY_49: limitAmount < 2500. */
    boolean rule49LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** POLICY_50: term < 11. */
    boolean rule50Term(Policy policy) {
        return policy.getTerm() < 11;
    }

    /** POLICY_51: amount < 250. */
    boolean rule51Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** POLICY_52: feeAmount >= 500. */
    boolean rule52FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** POLICY_53: ratePercent < 14.01. */
    boolean rule53RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("14.01")) < 0;
    }

    /** POLICY_54: score >= 20. */
    boolean rule54Score(Policy policy) {
        return policy.getScore() >= 20;
    }

    /** POLICY_55: attempts < 38. */
    boolean rule55Attempts(Policy policy) {
        return policy.getAttempts() < 38;
    }

    /** POLICY_56: priority < 14. */
    boolean rule56Priority(Policy policy) {
        return policy.getPriority() < 14;
    }

    /** POLICY_57: limitAmount < 5000. */
    boolean rule57LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** POLICY_58: term < 36. */
    boolean rule58Term(Policy policy) {
        return policy.getTerm() < 36;
    }

    /** POLICY_59: amount < 250. */
    boolean rule59Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** POLICY_60: feeAmount >= 25000. */
    boolean rule60FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** POLICY_61: ratePercent < 18.98. */
    boolean rule61RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("18.98")) < 0;
    }

    /** POLICY_62: score > 4. */
    boolean rule62Score(Policy policy) {
        return policy.getScore() > 4;
    }

    /** POLICY_63: attempts > 39. */
    boolean rule63Attempts(Policy policy) {
        return policy.getAttempts() > 39;
    }

    /** POLICY_64: priority < 6. */
    boolean rule64Priority(Policy policy) {
        return policy.getPriority() < 6;
    }

    /** POLICY_65: limitAmount < 2500. */
    boolean rule65LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** POLICY_66: term > 22. */
    boolean rule66Term(Policy policy) {
        return policy.getTerm() > 22;
    }

    /** POLICY_67: amount > 25000. */
    boolean rule67Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** POLICY_68: feeAmount < 250. */
    boolean rule68FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** POLICY_69: ratePercent < 21.9. */
    boolean rule69RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("21.9")) < 0;
    }

    /** POLICY_70: score > 26. */
    boolean rule70Score(Policy policy) {
        return policy.getScore() > 26;
    }

    /** POLICY_71: attempts >= 10. */
    boolean rule71Attempts(Policy policy) {
        return policy.getAttempts() >= 10;
    }

    /** POLICY_72: priority > 9. */
    boolean rule72Priority(Policy policy) {
        return policy.getPriority() > 9;
    }

    /** POLICY_73: limitAmount > 250. */
    boolean rule73LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** POLICY_74: term > 37. */
    boolean rule74Term(Policy policy) {
        return policy.getTerm() > 37;
    }

    /** POLICY_75: amount >= 250. */
    boolean rule75Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** POLICY_76: feeAmount >= 500. */
    boolean rule76FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** POLICY_77: ratePercent < 9.89. */
    boolean rule77RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("9.89")) < 0;
    }

    /** POLICY_78: score < 4. */
    boolean rule78Score(Policy policy) {
        return policy.getScore() < 4;
    }

    /** POLICY_79: attempts < 17. */
    boolean rule79Attempts(Policy policy) {
        return policy.getAttempts() < 17;
    }

    /** POLICY_80: priority >= 25. */
    boolean rule80Priority(Policy policy) {
        return policy.getPriority() >= 25;
    }

    /** POLICY_81: limitAmount >= 5000. */
    boolean rule81LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** POLICY_82: term >= 14. */
    boolean rule82Term(Policy policy) {
        return policy.getTerm() >= 14;
    }

    /** POLICY_83: amount < 5000. */
    boolean rule83Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** POLICY_84: feeAmount >= 500. */
    boolean rule84FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** POLICY_85: ratePercent > 16.32. */
    boolean rule85RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("16.32")) > 0;
    }

    /** POLICY_86: score >= 6. */
    boolean rule86Score(Policy policy) {
        return policy.getScore() >= 6;
    }

    /** POLICY_87: attempts < 40. */
    boolean rule87Attempts(Policy policy) {
        return policy.getAttempts() < 40;
    }

    /** POLICY_88: priority > 38. */
    boolean rule88Priority(Policy policy) {
        return policy.getPriority() > 38;
    }

    /** POLICY_89: limitAmount < 25000. */
    boolean rule89LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** POLICY_90: term < 36. */
    boolean rule90Term(Policy policy) {
        return policy.getTerm() < 36;
    }

    /** POLICY_91: amount >= 250. */
    boolean rule91Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** POLICY_92: feeAmount > 250. */
    boolean rule92FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** POLICY_93: ratePercent >= 9.85. */
    boolean rule93RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("9.85")) >= 0;
    }

    /** POLICY_94: score >= 34. */
    boolean rule94Score(Policy policy) {
        return policy.getScore() >= 34;
    }

    /** POLICY_95: attempts > 19. */
    boolean rule95Attempts(Policy policy) {
        return policy.getAttempts() > 19;
    }

    /** POLICY_96: priority > 28. */
    boolean rule96Priority(Policy policy) {
        return policy.getPriority() > 28;
    }

    /** POLICY_97: limitAmount > 500. */
    boolean rule97LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** POLICY_98: term < 3. */
    boolean rule98Term(Policy policy) {
        return policy.getTerm() < 3;
    }
}

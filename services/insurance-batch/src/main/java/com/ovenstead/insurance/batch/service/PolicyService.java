package com.ovenstead.insurance.batch.service;

import com.ovenstead.insurance.batch.domain.Policy;
import com.ovenstead.insurance.batch.repository.PolicyRepository;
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
        if (rule2LimitAmount(policy)) {
            problems.add("POLICY_02");
        }
        if (rule3Attempts(policy)) {
            problems.add("POLICY_03");
        }
        if (rule4Score(policy)) {
            problems.add("POLICY_04");
        }
        if (rule5Amount(policy)) {
            problems.add("POLICY_05");
        }
        if (rule6Priority(policy)) {
            problems.add("POLICY_06");
        }
        if (rule7RatePercent(policy)) {
            problems.add("POLICY_07");
        }
        if (rule8FeeAmount(policy)) {
            problems.add("POLICY_08");
        }
        if (rule9Term(policy)) {
            problems.add("POLICY_09");
        }
        if (rule10LimitAmount(policy)) {
            problems.add("POLICY_10");
        }
        if (rule11Attempts(policy)) {
            problems.add("POLICY_11");
        }
        if (rule12Score(policy)) {
            problems.add("POLICY_12");
        }
        if (rule13Amount(policy)) {
            problems.add("POLICY_13");
        }
        if (rule14Priority(policy)) {
            problems.add("POLICY_14");
        }
        if (rule15RatePercent(policy)) {
            problems.add("POLICY_15");
        }
        if (rule16FeeAmount(policy)) {
            problems.add("POLICY_16");
        }
        if (rule17Term(policy)) {
            problems.add("POLICY_17");
        }
        if (rule18LimitAmount(policy)) {
            problems.add("POLICY_18");
        }
        if (rule19Attempts(policy)) {
            problems.add("POLICY_19");
        }
        if (rule20Score(policy)) {
            problems.add("POLICY_20");
        }
        if (rule21Amount(policy)) {
            problems.add("POLICY_21");
        }
        if (rule22Priority(policy)) {
            problems.add("POLICY_22");
        }
        if (rule23RatePercent(policy)) {
            problems.add("POLICY_23");
        }
        if (rule24FeeAmount(policy)) {
            problems.add("POLICY_24");
        }
        if (rule25Term(policy)) {
            problems.add("POLICY_25");
        }
        if (rule26LimitAmount(policy)) {
            problems.add("POLICY_26");
        }
        if (rule27Attempts(policy)) {
            problems.add("POLICY_27");
        }
        if (rule28Score(policy)) {
            problems.add("POLICY_28");
        }
        if (rule29Amount(policy)) {
            problems.add("POLICY_29");
        }
        if (rule30Priority(policy)) {
            problems.add("POLICY_30");
        }
        if (rule31RatePercent(policy)) {
            problems.add("POLICY_31");
        }
        if (rule32FeeAmount(policy)) {
            problems.add("POLICY_32");
        }
        if (rule33Term(policy)) {
            problems.add("POLICY_33");
        }
        if (rule34LimitAmount(policy)) {
            problems.add("POLICY_34");
        }
        if (rule35Attempts(policy)) {
            problems.add("POLICY_35");
        }
        if (rule36Score(policy)) {
            problems.add("POLICY_36");
        }
        if (rule37Amount(policy)) {
            problems.add("POLICY_37");
        }
        if (rule38Priority(policy)) {
            problems.add("POLICY_38");
        }
        if (rule39RatePercent(policy)) {
            problems.add("POLICY_39");
        }
        if (rule40FeeAmount(policy)) {
            problems.add("POLICY_40");
        }
        if (rule41Term(policy)) {
            problems.add("POLICY_41");
        }
        if (rule42LimitAmount(policy)) {
            problems.add("POLICY_42");
        }
        if (rule43Attempts(policy)) {
            problems.add("POLICY_43");
        }
        if (rule44Score(policy)) {
            problems.add("POLICY_44");
        }
        if (rule45Amount(policy)) {
            problems.add("POLICY_45");
        }
        if (rule46Priority(policy)) {
            problems.add("POLICY_46");
        }
        if (rule47RatePercent(policy)) {
            problems.add("POLICY_47");
        }
        if (rule48FeeAmount(policy)) {
            problems.add("POLICY_48");
        }
        if (rule49Term(policy)) {
            problems.add("POLICY_49");
        }
        if (rule50LimitAmount(policy)) {
            problems.add("POLICY_50");
        }
        if (rule51Attempts(policy)) {
            problems.add("POLICY_51");
        }
        if (rule52Score(policy)) {
            problems.add("POLICY_52");
        }
        if (rule53Amount(policy)) {
            problems.add("POLICY_53");
        }
        if (rule54Priority(policy)) {
            problems.add("POLICY_54");
        }
        if (rule55RatePercent(policy)) {
            problems.add("POLICY_55");
        }
        if (rule56FeeAmount(policy)) {
            problems.add("POLICY_56");
        }
        if (rule57Term(policy)) {
            problems.add("POLICY_57");
        }
        if (rule58LimitAmount(policy)) {
            problems.add("POLICY_58");
        }
        if (rule59Attempts(policy)) {
            problems.add("POLICY_59");
        }
        if (rule60Score(policy)) {
            problems.add("POLICY_60");
        }
        if (rule61Amount(policy)) {
            problems.add("POLICY_61");
        }
        if (rule62Priority(policy)) {
            problems.add("POLICY_62");
        }
        if (rule63RatePercent(policy)) {
            problems.add("POLICY_63");
        }
        if (rule64FeeAmount(policy)) {
            problems.add("POLICY_64");
        }
        if (rule65Term(policy)) {
            problems.add("POLICY_65");
        }
        if (rule66LimitAmount(policy)) {
            problems.add("POLICY_66");
        }
        if (rule67Attempts(policy)) {
            problems.add("POLICY_67");
        }
        if (rule68Score(policy)) {
            problems.add("POLICY_68");
        }
        if (rule69Amount(policy)) {
            problems.add("POLICY_69");
        }
        if (rule70Priority(policy)) {
            problems.add("POLICY_70");
        }
        if (rule71RatePercent(policy)) {
            problems.add("POLICY_71");
        }
        if (rule72FeeAmount(policy)) {
            problems.add("POLICY_72");
        }
        if (rule73Term(policy)) {
            problems.add("POLICY_73");
        }
        if (rule74LimitAmount(policy)) {
            problems.add("POLICY_74");
        }
        if (rule75Attempts(policy)) {
            problems.add("POLICY_75");
        }
        if (rule76Score(policy)) {
            problems.add("POLICY_76");
        }
        if (rule77Amount(policy)) {
            problems.add("POLICY_77");
        }
        if (rule78Priority(policy)) {
            problems.add("POLICY_78");
        }
        if (rule79RatePercent(policy)) {
            problems.add("POLICY_79");
        }
        if (rule80FeeAmount(policy)) {
            problems.add("POLICY_80");
        }
        if (rule81Term(policy)) {
            problems.add("POLICY_81");
        }
        if (rule82LimitAmount(policy)) {
            problems.add("POLICY_82");
        }
        if (rule83Attempts(policy)) {
            problems.add("POLICY_83");
        }
        if (rule84Score(policy)) {
            problems.add("POLICY_84");
        }
        if (rule85Amount(policy)) {
            problems.add("POLICY_85");
        }
        if (rule86Priority(policy)) {
            problems.add("POLICY_86");
        }
        if (rule87RatePercent(policy)) {
            problems.add("POLICY_87");
        }
        if (rule88FeeAmount(policy)) {
            problems.add("POLICY_88");
        }
        if (rule89Term(policy)) {
            problems.add("POLICY_89");
        }
        if (rule90LimitAmount(policy)) {
            problems.add("POLICY_90");
        }
        if (rule91Attempts(policy)) {
            problems.add("POLICY_91");
        }
        if (rule92Score(policy)) {
            problems.add("POLICY_92");
        }
        if (rule93Amount(policy)) {
            problems.add("POLICY_93");
        }
        if (rule94Priority(policy)) {
            problems.add("POLICY_94");
        }
        if (rule95RatePercent(policy)) {
            problems.add("POLICY_95");
        }
        if (rule96FeeAmount(policy)) {
            problems.add("POLICY_96");
        }
        if (rule97Term(policy)) {
            problems.add("POLICY_97");
        }
        return problems;
    }

    /** POLICY_01: term > 19. */
    boolean rule1Term(Policy policy) {
        return policy.getTerm() > 19;
    }

    /** POLICY_02: limitAmount < 250. */
    boolean rule2LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** POLICY_03: attempts >= 15. */
    boolean rule3Attempts(Policy policy) {
        return policy.getAttempts() >= 15;
    }

    /** POLICY_04: score > 24. */
    boolean rule4Score(Policy policy) {
        return policy.getScore() > 24;
    }

    /** POLICY_05: amount < 1000. */
    boolean rule5Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** POLICY_06: priority >= 22. */
    boolean rule6Priority(Policy policy) {
        return policy.getPriority() >= 22;
    }

    /** POLICY_07: ratePercent < 18.08. */
    boolean rule7RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("18.08")) < 0;
    }

    /** POLICY_08: feeAmount > 2500. */
    boolean rule8FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** POLICY_09: term < 22. */
    boolean rule9Term(Policy policy) {
        return policy.getTerm() < 22;
    }

    /** POLICY_10: limitAmount > 2500. */
    boolean rule10LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** POLICY_11: attempts < 12. */
    boolean rule11Attempts(Policy policy) {
        return policy.getAttempts() < 12;
    }

    /** POLICY_12: score < 29. */
    boolean rule12Score(Policy policy) {
        return policy.getScore() < 29;
    }

    /** POLICY_13: amount >= 1000. */
    boolean rule13Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** POLICY_14: priority < 3. */
    boolean rule14Priority(Policy policy) {
        return policy.getPriority() < 3;
    }

    /** POLICY_15: ratePercent > 26.08. */
    boolean rule15RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("26.08")) > 0;
    }

    /** POLICY_16: feeAmount > 500. */
    boolean rule16FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** POLICY_17: term < 27. */
    boolean rule17Term(Policy policy) {
        return policy.getTerm() < 27;
    }

    /** POLICY_18: limitAmount > 25000. */
    boolean rule18LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** POLICY_19: attempts > 11. */
    boolean rule19Attempts(Policy policy) {
        return policy.getAttempts() > 11;
    }

    /** POLICY_20: score < 29. */
    boolean rule20Score(Policy policy) {
        return policy.getScore() < 29;
    }

    /** POLICY_21: amount >= 500. */
    boolean rule21Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** POLICY_22: priority < 9. */
    boolean rule22Priority(Policy policy) {
        return policy.getPriority() < 9;
    }

    /** POLICY_23: ratePercent < 11.41. */
    boolean rule23RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("11.41")) < 0;
    }

    /** POLICY_24: feeAmount >= 1000. */
    boolean rule24FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** POLICY_25: term > 27. */
    boolean rule25Term(Policy policy) {
        return policy.getTerm() > 27;
    }

    /** POLICY_26: limitAmount >= 25000. */
    boolean rule26LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** POLICY_27: attempts < 19. */
    boolean rule27Attempts(Policy policy) {
        return policy.getAttempts() < 19;
    }

    /** POLICY_28: score < 37. */
    boolean rule28Score(Policy policy) {
        return policy.getScore() < 37;
    }

    /** POLICY_29: amount >= 10000. */
    boolean rule29Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** POLICY_30: priority < 40. */
    boolean rule30Priority(Policy policy) {
        return policy.getPriority() < 40;
    }

    /** POLICY_31: ratePercent < 3.65. */
    boolean rule31RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("3.65")) < 0;
    }

    /** POLICY_32: feeAmount >= 500. */
    boolean rule32FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** POLICY_33: term > 8. */
    boolean rule33Term(Policy policy) {
        return policy.getTerm() > 8;
    }

    /** POLICY_34: limitAmount > 1000. */
    boolean rule34LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** POLICY_35: attempts > 5. */
    boolean rule35Attempts(Policy policy) {
        return policy.getAttempts() > 5;
    }

    /** POLICY_36: score > 39. */
    boolean rule36Score(Policy policy) {
        return policy.getScore() > 39;
    }

    /** POLICY_37: amount > 500. */
    boolean rule37Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** POLICY_38: priority < 11. */
    boolean rule38Priority(Policy policy) {
        return policy.getPriority() < 11;
    }

    /** POLICY_39: ratePercent > 27.75. */
    boolean rule39RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("27.75")) > 0;
    }

    /** POLICY_40: feeAmount < 250. */
    boolean rule40FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** POLICY_41: term > 13. */
    boolean rule41Term(Policy policy) {
        return policy.getTerm() > 13;
    }

    /** POLICY_42: limitAmount >= 1000. */
    boolean rule42LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** POLICY_43: attempts < 4. */
    boolean rule43Attempts(Policy policy) {
        return policy.getAttempts() < 4;
    }

    /** POLICY_44: score >= 27. */
    boolean rule44Score(Policy policy) {
        return policy.getScore() >= 27;
    }

    /** POLICY_45: amount > 1000. */
    boolean rule45Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** POLICY_46: priority < 39. */
    boolean rule46Priority(Policy policy) {
        return policy.getPriority() < 39;
    }

    /** POLICY_47: ratePercent >= 22.66. */
    boolean rule47RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("22.66")) >= 0;
    }

    /** POLICY_48: feeAmount > 250. */
    boolean rule48FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** POLICY_49: term < 4. */
    boolean rule49Term(Policy policy) {
        return policy.getTerm() < 4;
    }

    /** POLICY_50: limitAmount < 1000. */
    boolean rule50LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** POLICY_51: attempts < 17. */
    boolean rule51Attempts(Policy policy) {
        return policy.getAttempts() < 17;
    }

    /** POLICY_52: score < 9. */
    boolean rule52Score(Policy policy) {
        return policy.getScore() < 9;
    }

    /** POLICY_53: amount < 250. */
    boolean rule53Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** POLICY_54: priority >= 13. */
    boolean rule54Priority(Policy policy) {
        return policy.getPriority() >= 13;
    }

    /** POLICY_55: ratePercent > 13.57. */
    boolean rule55RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("13.57")) > 0;
    }

    /** POLICY_56: feeAmount < 25000. */
    boolean rule56FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** POLICY_57: term < 4. */
    boolean rule57Term(Policy policy) {
        return policy.getTerm() < 4;
    }

    /** POLICY_58: limitAmount > 500. */
    boolean rule58LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** POLICY_59: attempts >= 18. */
    boolean rule59Attempts(Policy policy) {
        return policy.getAttempts() >= 18;
    }

    /** POLICY_60: score < 8. */
    boolean rule60Score(Policy policy) {
        return policy.getScore() < 8;
    }

    /** POLICY_61: amount > 5000. */
    boolean rule61Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** POLICY_62: priority >= 29. */
    boolean rule62Priority(Policy policy) {
        return policy.getPriority() >= 29;
    }

    /** POLICY_63: ratePercent < 19.76. */
    boolean rule63RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("19.76")) < 0;
    }

    /** POLICY_64: feeAmount >= 1000. */
    boolean rule64FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** POLICY_65: term < 5. */
    boolean rule65Term(Policy policy) {
        return policy.getTerm() < 5;
    }

    /** POLICY_66: limitAmount >= 500. */
    boolean rule66LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** POLICY_67: attempts > 31. */
    boolean rule67Attempts(Policy policy) {
        return policy.getAttempts() > 31;
    }

    /** POLICY_68: score < 12. */
    boolean rule68Score(Policy policy) {
        return policy.getScore() < 12;
    }

    /** POLICY_69: amount >= 250. */
    boolean rule69Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** POLICY_70: priority < 11. */
    boolean rule70Priority(Policy policy) {
        return policy.getPriority() < 11;
    }

    /** POLICY_71: ratePercent > 6.23. */
    boolean rule71RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("6.23")) > 0;
    }

    /** POLICY_72: feeAmount >= 10000. */
    boolean rule72FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** POLICY_73: term > 2. */
    boolean rule73Term(Policy policy) {
        return policy.getTerm() > 2;
    }

    /** POLICY_74: limitAmount < 250. */
    boolean rule74LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** POLICY_75: attempts > 28. */
    boolean rule75Attempts(Policy policy) {
        return policy.getAttempts() > 28;
    }

    /** POLICY_76: score >= 10. */
    boolean rule76Score(Policy policy) {
        return policy.getScore() >= 10;
    }

    /** POLICY_77: amount < 250. */
    boolean rule77Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** POLICY_78: priority > 12. */
    boolean rule78Priority(Policy policy) {
        return policy.getPriority() > 12;
    }

    /** POLICY_79: ratePercent >= 3.52. */
    boolean rule79RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("3.52")) >= 0;
    }

    /** POLICY_80: feeAmount > 5000. */
    boolean rule80FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** POLICY_81: term < 29. */
    boolean rule81Term(Policy policy) {
        return policy.getTerm() < 29;
    }

    /** POLICY_82: limitAmount > 250. */
    boolean rule82LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** POLICY_83: attempts > 30. */
    boolean rule83Attempts(Policy policy) {
        return policy.getAttempts() > 30;
    }

    /** POLICY_84: score > 28. */
    boolean rule84Score(Policy policy) {
        return policy.getScore() > 28;
    }

    /** POLICY_85: amount > 25000. */
    boolean rule85Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** POLICY_86: priority >= 15. */
    boolean rule86Priority(Policy policy) {
        return policy.getPriority() >= 15;
    }

    /** POLICY_87: ratePercent >= 29.02. */
    boolean rule87RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("29.02")) >= 0;
    }

    /** POLICY_88: feeAmount >= 25000. */
    boolean rule88FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** POLICY_89: term >= 5. */
    boolean rule89Term(Policy policy) {
        return policy.getTerm() >= 5;
    }

    /** POLICY_90: limitAmount < 250. */
    boolean rule90LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** POLICY_91: attempts > 4. */
    boolean rule91Attempts(Policy policy) {
        return policy.getAttempts() > 4;
    }

    /** POLICY_92: score < 14. */
    boolean rule92Score(Policy policy) {
        return policy.getScore() < 14;
    }

    /** POLICY_93: amount >= 1000. */
    boolean rule93Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** POLICY_94: priority < 11. */
    boolean rule94Priority(Policy policy) {
        return policy.getPriority() < 11;
    }

    /** POLICY_95: ratePercent >= 23.19. */
    boolean rule95RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("23.19")) >= 0;
    }

    /** POLICY_96: feeAmount > 10000. */
    boolean rule96FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** POLICY_97: term < 18. */
    boolean rule97Term(Policy policy) {
        return policy.getTerm() < 18;
    }
}

package com.ovenstead.insurance.api3.service;

import com.ovenstead.insurance.api3.domain.Policy;
import com.ovenstead.insurance.api3.repository.PolicyRepository;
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
        if (rule2Priority(policy)) {
            problems.add("POLICY_02");
        }
        if (rule3Score(policy)) {
            problems.add("POLICY_03");
        }
        if (rule4RatePercent(policy)) {
            problems.add("POLICY_04");
        }
        if (rule5Term(policy)) {
            problems.add("POLICY_05");
        }
        if (rule6Attempts(policy)) {
            problems.add("POLICY_06");
        }
        if (rule7Amount(policy)) {
            problems.add("POLICY_07");
        }
        if (rule8FeeAmount(policy)) {
            problems.add("POLICY_08");
        }
        if (rule9LimitAmount(policy)) {
            problems.add("POLICY_09");
        }
        if (rule10Priority(policy)) {
            problems.add("POLICY_10");
        }
        if (rule11Score(policy)) {
            problems.add("POLICY_11");
        }
        if (rule12RatePercent(policy)) {
            problems.add("POLICY_12");
        }
        if (rule13Term(policy)) {
            problems.add("POLICY_13");
        }
        if (rule14Attempts(policy)) {
            problems.add("POLICY_14");
        }
        if (rule15Amount(policy)) {
            problems.add("POLICY_15");
        }
        if (rule16FeeAmount(policy)) {
            problems.add("POLICY_16");
        }
        if (rule17LimitAmount(policy)) {
            problems.add("POLICY_17");
        }
        if (rule18Priority(policy)) {
            problems.add("POLICY_18");
        }
        if (rule19Score(policy)) {
            problems.add("POLICY_19");
        }
        if (rule20RatePercent(policy)) {
            problems.add("POLICY_20");
        }
        if (rule21Term(policy)) {
            problems.add("POLICY_21");
        }
        if (rule22Attempts(policy)) {
            problems.add("POLICY_22");
        }
        if (rule23Amount(policy)) {
            problems.add("POLICY_23");
        }
        if (rule24FeeAmount(policy)) {
            problems.add("POLICY_24");
        }
        if (rule25LimitAmount(policy)) {
            problems.add("POLICY_25");
        }
        if (rule26Priority(policy)) {
            problems.add("POLICY_26");
        }
        if (rule27Score(policy)) {
            problems.add("POLICY_27");
        }
        if (rule28RatePercent(policy)) {
            problems.add("POLICY_28");
        }
        if (rule29Term(policy)) {
            problems.add("POLICY_29");
        }
        if (rule30Attempts(policy)) {
            problems.add("POLICY_30");
        }
        if (rule31Amount(policy)) {
            problems.add("POLICY_31");
        }
        if (rule32FeeAmount(policy)) {
            problems.add("POLICY_32");
        }
        if (rule33LimitAmount(policy)) {
            problems.add("POLICY_33");
        }
        if (rule34Priority(policy)) {
            problems.add("POLICY_34");
        }
        if (rule35Score(policy)) {
            problems.add("POLICY_35");
        }
        if (rule36RatePercent(policy)) {
            problems.add("POLICY_36");
        }
        if (rule37Term(policy)) {
            problems.add("POLICY_37");
        }
        if (rule38Attempts(policy)) {
            problems.add("POLICY_38");
        }
        if (rule39Amount(policy)) {
            problems.add("POLICY_39");
        }
        if (rule40FeeAmount(policy)) {
            problems.add("POLICY_40");
        }
        if (rule41LimitAmount(policy)) {
            problems.add("POLICY_41");
        }
        if (rule42Priority(policy)) {
            problems.add("POLICY_42");
        }
        if (rule43Score(policy)) {
            problems.add("POLICY_43");
        }
        if (rule44RatePercent(policy)) {
            problems.add("POLICY_44");
        }
        if (rule45Term(policy)) {
            problems.add("POLICY_45");
        }
        if (rule46Attempts(policy)) {
            problems.add("POLICY_46");
        }
        if (rule47Amount(policy)) {
            problems.add("POLICY_47");
        }
        if (rule48FeeAmount(policy)) {
            problems.add("POLICY_48");
        }
        if (rule49LimitAmount(policy)) {
            problems.add("POLICY_49");
        }
        if (rule50Priority(policy)) {
            problems.add("POLICY_50");
        }
        if (rule51Score(policy)) {
            problems.add("POLICY_51");
        }
        if (rule52RatePercent(policy)) {
            problems.add("POLICY_52");
        }
        if (rule53Term(policy)) {
            problems.add("POLICY_53");
        }
        if (rule54Attempts(policy)) {
            problems.add("POLICY_54");
        }
        if (rule55Amount(policy)) {
            problems.add("POLICY_55");
        }
        if (rule56FeeAmount(policy)) {
            problems.add("POLICY_56");
        }
        if (rule57LimitAmount(policy)) {
            problems.add("POLICY_57");
        }
        if (rule58Priority(policy)) {
            problems.add("POLICY_58");
        }
        if (rule59Score(policy)) {
            problems.add("POLICY_59");
        }
        if (rule60RatePercent(policy)) {
            problems.add("POLICY_60");
        }
        if (rule61Term(policy)) {
            problems.add("POLICY_61");
        }
        if (rule62Attempts(policy)) {
            problems.add("POLICY_62");
        }
        if (rule63Amount(policy)) {
            problems.add("POLICY_63");
        }
        if (rule64FeeAmount(policy)) {
            problems.add("POLICY_64");
        }
        if (rule65LimitAmount(policy)) {
            problems.add("POLICY_65");
        }
        if (rule66Priority(policy)) {
            problems.add("POLICY_66");
        }
        if (rule67Score(policy)) {
            problems.add("POLICY_67");
        }
        if (rule68RatePercent(policy)) {
            problems.add("POLICY_68");
        }
        if (rule69Term(policy)) {
            problems.add("POLICY_69");
        }
        if (rule70Attempts(policy)) {
            problems.add("POLICY_70");
        }
        if (rule71Amount(policy)) {
            problems.add("POLICY_71");
        }
        if (rule72FeeAmount(policy)) {
            problems.add("POLICY_72");
        }
        if (rule73LimitAmount(policy)) {
            problems.add("POLICY_73");
        }
        if (rule74Priority(policy)) {
            problems.add("POLICY_74");
        }
        if (rule75Score(policy)) {
            problems.add("POLICY_75");
        }
        if (rule76RatePercent(policy)) {
            problems.add("POLICY_76");
        }
        if (rule77Term(policy)) {
            problems.add("POLICY_77");
        }
        if (rule78Attempts(policy)) {
            problems.add("POLICY_78");
        }
        if (rule79Amount(policy)) {
            problems.add("POLICY_79");
        }
        if (rule80FeeAmount(policy)) {
            problems.add("POLICY_80");
        }
        if (rule81LimitAmount(policy)) {
            problems.add("POLICY_81");
        }
        if (rule82Priority(policy)) {
            problems.add("POLICY_82");
        }
        if (rule83Score(policy)) {
            problems.add("POLICY_83");
        }
        if (rule84RatePercent(policy)) {
            problems.add("POLICY_84");
        }
        if (rule85Term(policy)) {
            problems.add("POLICY_85");
        }
        if (rule86Attempts(policy)) {
            problems.add("POLICY_86");
        }
        if (rule87Amount(policy)) {
            problems.add("POLICY_87");
        }
        if (rule88FeeAmount(policy)) {
            problems.add("POLICY_88");
        }
        if (rule89LimitAmount(policy)) {
            problems.add("POLICY_89");
        }
        if (rule90Priority(policy)) {
            problems.add("POLICY_90");
        }
        if (rule91Score(policy)) {
            problems.add("POLICY_91");
        }
        if (rule92RatePercent(policy)) {
            problems.add("POLICY_92");
        }
        if (rule93Term(policy)) {
            problems.add("POLICY_93");
        }
        if (rule94Attempts(policy)) {
            problems.add("POLICY_94");
        }
        if (rule95Amount(policy)) {
            problems.add("POLICY_95");
        }
        if (rule96FeeAmount(policy)) {
            problems.add("POLICY_96");
        }
        if (rule97LimitAmount(policy)) {
            problems.add("POLICY_97");
        }
        return problems;
    }

    /** POLICY_01: limitAmount >= 250. */
    boolean rule1LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** POLICY_02: priority >= 29. */
    boolean rule2Priority(Policy policy) {
        return policy.getPriority() >= 29;
    }

    /** POLICY_03: score > 7. */
    boolean rule3Score(Policy policy) {
        return policy.getScore() > 7;
    }

    /** POLICY_04: ratePercent < 16.8. */
    boolean rule4RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("16.8")) < 0;
    }

    /** POLICY_05: term < 33. */
    boolean rule5Term(Policy policy) {
        return policy.getTerm() < 33;
    }

    /** POLICY_06: attempts > 29. */
    boolean rule6Attempts(Policy policy) {
        return policy.getAttempts() > 29;
    }

    /** POLICY_07: amount < 250. */
    boolean rule7Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** POLICY_08: feeAmount > 250. */
    boolean rule8FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** POLICY_09: limitAmount < 5000. */
    boolean rule9LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** POLICY_10: priority >= 35. */
    boolean rule10Priority(Policy policy) {
        return policy.getPriority() >= 35;
    }

    /** POLICY_11: score < 26. */
    boolean rule11Score(Policy policy) {
        return policy.getScore() < 26;
    }

    /** POLICY_12: ratePercent > 14.26. */
    boolean rule12RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("14.26")) > 0;
    }

    /** POLICY_13: term > 27. */
    boolean rule13Term(Policy policy) {
        return policy.getTerm() > 27;
    }

    /** POLICY_14: attempts < 36. */
    boolean rule14Attempts(Policy policy) {
        return policy.getAttempts() < 36;
    }

    /** POLICY_15: amount < 500. */
    boolean rule15Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** POLICY_16: feeAmount > 500. */
    boolean rule16FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** POLICY_17: limitAmount < 250. */
    boolean rule17LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** POLICY_18: priority > 32. */
    boolean rule18Priority(Policy policy) {
        return policy.getPriority() > 32;
    }

    /** POLICY_19: score >= 30. */
    boolean rule19Score(Policy policy) {
        return policy.getScore() >= 30;
    }

    /** POLICY_20: ratePercent < 7.65. */
    boolean rule20RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("7.65")) < 0;
    }

    /** POLICY_21: term > 15. */
    boolean rule21Term(Policy policy) {
        return policy.getTerm() > 15;
    }

    /** POLICY_22: attempts >= 6. */
    boolean rule22Attempts(Policy policy) {
        return policy.getAttempts() >= 6;
    }

    /** POLICY_23: amount > 5000. */
    boolean rule23Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** POLICY_24: feeAmount > 5000. */
    boolean rule24FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** POLICY_25: limitAmount > 5000. */
    boolean rule25LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** POLICY_26: priority < 4. */
    boolean rule26Priority(Policy policy) {
        return policy.getPriority() < 4;
    }

    /** POLICY_27: score >= 39. */
    boolean rule27Score(Policy policy) {
        return policy.getScore() >= 39;
    }

    /** POLICY_28: ratePercent > 6.91. */
    boolean rule28RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("6.91")) > 0;
    }

    /** POLICY_29: term > 15. */
    boolean rule29Term(Policy policy) {
        return policy.getTerm() > 15;
    }

    /** POLICY_30: attempts > 20. */
    boolean rule30Attempts(Policy policy) {
        return policy.getAttempts() > 20;
    }

    /** POLICY_31: amount >= 500. */
    boolean rule31Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** POLICY_32: feeAmount >= 250. */
    boolean rule32FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** POLICY_33: limitAmount >= 500. */
    boolean rule33LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** POLICY_34: priority > 27. */
    boolean rule34Priority(Policy policy) {
        return policy.getPriority() > 27;
    }

    /** POLICY_35: score > 3. */
    boolean rule35Score(Policy policy) {
        return policy.getScore() > 3;
    }

    /** POLICY_36: ratePercent < 16.01. */
    boolean rule36RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("16.01")) < 0;
    }

    /** POLICY_37: term > 11. */
    boolean rule37Term(Policy policy) {
        return policy.getTerm() > 11;
    }

    /** POLICY_38: attempts > 13. */
    boolean rule38Attempts(Policy policy) {
        return policy.getAttempts() > 13;
    }

    /** POLICY_39: amount >= 25000. */
    boolean rule39Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** POLICY_40: feeAmount < 5000. */
    boolean rule40FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** POLICY_41: limitAmount < 500. */
    boolean rule41LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** POLICY_42: priority >= 22. */
    boolean rule42Priority(Policy policy) {
        return policy.getPriority() >= 22;
    }

    /** POLICY_43: score < 39. */
    boolean rule43Score(Policy policy) {
        return policy.getScore() < 39;
    }

    /** POLICY_44: ratePercent > 17.22. */
    boolean rule44RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("17.22")) > 0;
    }

    /** POLICY_45: term >= 11. */
    boolean rule45Term(Policy policy) {
        return policy.getTerm() >= 11;
    }

    /** POLICY_46: attempts >= 34. */
    boolean rule46Attempts(Policy policy) {
        return policy.getAttempts() >= 34;
    }

    /** POLICY_47: amount >= 2500. */
    boolean rule47Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** POLICY_48: feeAmount >= 500. */
    boolean rule48FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** POLICY_49: limitAmount >= 250. */
    boolean rule49LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** POLICY_50: priority >= 9. */
    boolean rule50Priority(Policy policy) {
        return policy.getPriority() >= 9;
    }

    /** POLICY_51: score >= 33. */
    boolean rule51Score(Policy policy) {
        return policy.getScore() >= 33;
    }

    /** POLICY_52: ratePercent > 10.15. */
    boolean rule52RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("10.15")) > 0;
    }

    /** POLICY_53: term < 34. */
    boolean rule53Term(Policy policy) {
        return policy.getTerm() < 34;
    }

    /** POLICY_54: attempts > 39. */
    boolean rule54Attempts(Policy policy) {
        return policy.getAttempts() > 39;
    }

    /** POLICY_55: amount > 1000. */
    boolean rule55Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** POLICY_56: feeAmount > 5000. */
    boolean rule56FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** POLICY_57: limitAmount > 250. */
    boolean rule57LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** POLICY_58: priority > 3. */
    boolean rule58Priority(Policy policy) {
        return policy.getPriority() > 3;
    }

    /** POLICY_59: score < 32. */
    boolean rule59Score(Policy policy) {
        return policy.getScore() < 32;
    }

    /** POLICY_60: ratePercent >= 21.81. */
    boolean rule60RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("21.81")) >= 0;
    }

    /** POLICY_61: term > 38. */
    boolean rule61Term(Policy policy) {
        return policy.getTerm() > 38;
    }

    /** POLICY_62: attempts >= 38. */
    boolean rule62Attempts(Policy policy) {
        return policy.getAttempts() >= 38;
    }

    /** POLICY_63: amount < 1000. */
    boolean rule63Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** POLICY_64: feeAmount >= 500. */
    boolean rule64FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** POLICY_65: limitAmount >= 2500. */
    boolean rule65LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** POLICY_66: priority >= 33. */
    boolean rule66Priority(Policy policy) {
        return policy.getPriority() >= 33;
    }

    /** POLICY_67: score >= 18. */
    boolean rule67Score(Policy policy) {
        return policy.getScore() >= 18;
    }

    /** POLICY_68: ratePercent >= 8.34. */
    boolean rule68RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("8.34")) >= 0;
    }

    /** POLICY_69: term > 3. */
    boolean rule69Term(Policy policy) {
        return policy.getTerm() > 3;
    }

    /** POLICY_70: attempts < 31. */
    boolean rule70Attempts(Policy policy) {
        return policy.getAttempts() < 31;
    }

    /** POLICY_71: amount > 25000. */
    boolean rule71Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** POLICY_72: feeAmount > 10000. */
    boolean rule72FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** POLICY_73: limitAmount >= 250. */
    boolean rule73LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** POLICY_74: priority >= 11. */
    boolean rule74Priority(Policy policy) {
        return policy.getPriority() >= 11;
    }

    /** POLICY_75: score < 37. */
    boolean rule75Score(Policy policy) {
        return policy.getScore() < 37;
    }

    /** POLICY_76: ratePercent < 26.38. */
    boolean rule76RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("26.38")) < 0;
    }

    /** POLICY_77: term >= 37. */
    boolean rule77Term(Policy policy) {
        return policy.getTerm() >= 37;
    }

    /** POLICY_78: attempts < 17. */
    boolean rule78Attempts(Policy policy) {
        return policy.getAttempts() < 17;
    }

    /** POLICY_79: amount < 5000. */
    boolean rule79Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** POLICY_80: feeAmount >= 10000. */
    boolean rule80FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** POLICY_81: limitAmount >= 10000. */
    boolean rule81LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** POLICY_82: priority > 20. */
    boolean rule82Priority(Policy policy) {
        return policy.getPriority() > 20;
    }

    /** POLICY_83: score >= 20. */
    boolean rule83Score(Policy policy) {
        return policy.getScore() >= 20;
    }

    /** POLICY_84: ratePercent > 9.44. */
    boolean rule84RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("9.44")) > 0;
    }

    /** POLICY_85: term >= 40. */
    boolean rule85Term(Policy policy) {
        return policy.getTerm() >= 40;
    }

    /** POLICY_86: attempts > 33. */
    boolean rule86Attempts(Policy policy) {
        return policy.getAttempts() > 33;
    }

    /** POLICY_87: amount >= 2500. */
    boolean rule87Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** POLICY_88: feeAmount > 500. */
    boolean rule88FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** POLICY_89: limitAmount < 5000. */
    boolean rule89LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** POLICY_90: priority >= 10. */
    boolean rule90Priority(Policy policy) {
        return policy.getPriority() >= 10;
    }

    /** POLICY_91: score >= 25. */
    boolean rule91Score(Policy policy) {
        return policy.getScore() >= 25;
    }

    /** POLICY_92: ratePercent > 7.12. */
    boolean rule92RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("7.12")) > 0;
    }

    /** POLICY_93: term > 27. */
    boolean rule93Term(Policy policy) {
        return policy.getTerm() > 27;
    }

    /** POLICY_94: attempts > 29. */
    boolean rule94Attempts(Policy policy) {
        return policy.getAttempts() > 29;
    }

    /** POLICY_95: amount > 250. */
    boolean rule95Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** POLICY_96: feeAmount < 25000. */
    boolean rule96FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** POLICY_97: limitAmount < 2500. */
    boolean rule97LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }
}

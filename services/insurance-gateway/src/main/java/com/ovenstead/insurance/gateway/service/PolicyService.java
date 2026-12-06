package com.ovenstead.insurance.gateway.service;

import com.ovenstead.insurance.gateway.domain.Policy;
import com.ovenstead.insurance.gateway.repository.PolicyRepository;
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
        if (rule2LimitAmount(policy)) {
            problems.add("POLICY_02");
        }
        if (rule3Attempts(policy)) {
            problems.add("POLICY_03");
        }
        if (rule4FeeAmount(policy)) {
            problems.add("POLICY_04");
        }
        if (rule5Term(policy)) {
            problems.add("POLICY_05");
        }
        if (rule6RatePercent(policy)) {
            problems.add("POLICY_06");
        }
        if (rule7Score(policy)) {
            problems.add("POLICY_07");
        }
        if (rule8Amount(policy)) {
            problems.add("POLICY_08");
        }
        if (rule9Priority(policy)) {
            problems.add("POLICY_09");
        }
        if (rule10LimitAmount(policy)) {
            problems.add("POLICY_10");
        }
        if (rule11Attempts(policy)) {
            problems.add("POLICY_11");
        }
        if (rule12FeeAmount(policy)) {
            problems.add("POLICY_12");
        }
        if (rule13Term(policy)) {
            problems.add("POLICY_13");
        }
        if (rule14RatePercent(policy)) {
            problems.add("POLICY_14");
        }
        if (rule15Score(policy)) {
            problems.add("POLICY_15");
        }
        if (rule16Amount(policy)) {
            problems.add("POLICY_16");
        }
        if (rule17Priority(policy)) {
            problems.add("POLICY_17");
        }
        if (rule18LimitAmount(policy)) {
            problems.add("POLICY_18");
        }
        if (rule19Attempts(policy)) {
            problems.add("POLICY_19");
        }
        if (rule20FeeAmount(policy)) {
            problems.add("POLICY_20");
        }
        if (rule21Term(policy)) {
            problems.add("POLICY_21");
        }
        if (rule22RatePercent(policy)) {
            problems.add("POLICY_22");
        }
        if (rule23Score(policy)) {
            problems.add("POLICY_23");
        }
        if (rule24Amount(policy)) {
            problems.add("POLICY_24");
        }
        if (rule25Priority(policy)) {
            problems.add("POLICY_25");
        }
        if (rule26LimitAmount(policy)) {
            problems.add("POLICY_26");
        }
        if (rule27Attempts(policy)) {
            problems.add("POLICY_27");
        }
        if (rule28FeeAmount(policy)) {
            problems.add("POLICY_28");
        }
        if (rule29Term(policy)) {
            problems.add("POLICY_29");
        }
        if (rule30RatePercent(policy)) {
            problems.add("POLICY_30");
        }
        if (rule31Score(policy)) {
            problems.add("POLICY_31");
        }
        if (rule32Amount(policy)) {
            problems.add("POLICY_32");
        }
        if (rule33Priority(policy)) {
            problems.add("POLICY_33");
        }
        if (rule34LimitAmount(policy)) {
            problems.add("POLICY_34");
        }
        if (rule35Attempts(policy)) {
            problems.add("POLICY_35");
        }
        if (rule36FeeAmount(policy)) {
            problems.add("POLICY_36");
        }
        if (rule37Term(policy)) {
            problems.add("POLICY_37");
        }
        if (rule38RatePercent(policy)) {
            problems.add("POLICY_38");
        }
        if (rule39Score(policy)) {
            problems.add("POLICY_39");
        }
        if (rule40Amount(policy)) {
            problems.add("POLICY_40");
        }
        if (rule41Priority(policy)) {
            problems.add("POLICY_41");
        }
        if (rule42LimitAmount(policy)) {
            problems.add("POLICY_42");
        }
        if (rule43Attempts(policy)) {
            problems.add("POLICY_43");
        }
        if (rule44FeeAmount(policy)) {
            problems.add("POLICY_44");
        }
        if (rule45Term(policy)) {
            problems.add("POLICY_45");
        }
        if (rule46RatePercent(policy)) {
            problems.add("POLICY_46");
        }
        if (rule47Score(policy)) {
            problems.add("POLICY_47");
        }
        if (rule48Amount(policy)) {
            problems.add("POLICY_48");
        }
        if (rule49Priority(policy)) {
            problems.add("POLICY_49");
        }
        if (rule50LimitAmount(policy)) {
            problems.add("POLICY_50");
        }
        if (rule51Attempts(policy)) {
            problems.add("POLICY_51");
        }
        if (rule52FeeAmount(policy)) {
            problems.add("POLICY_52");
        }
        if (rule53Term(policy)) {
            problems.add("POLICY_53");
        }
        if (rule54RatePercent(policy)) {
            problems.add("POLICY_54");
        }
        if (rule55Score(policy)) {
            problems.add("POLICY_55");
        }
        if (rule56Amount(policy)) {
            problems.add("POLICY_56");
        }
        if (rule57Priority(policy)) {
            problems.add("POLICY_57");
        }
        if (rule58LimitAmount(policy)) {
            problems.add("POLICY_58");
        }
        if (rule59Attempts(policy)) {
            problems.add("POLICY_59");
        }
        if (rule60FeeAmount(policy)) {
            problems.add("POLICY_60");
        }
        if (rule61Term(policy)) {
            problems.add("POLICY_61");
        }
        if (rule62RatePercent(policy)) {
            problems.add("POLICY_62");
        }
        if (rule63Score(policy)) {
            problems.add("POLICY_63");
        }
        if (rule64Amount(policy)) {
            problems.add("POLICY_64");
        }
        if (rule65Priority(policy)) {
            problems.add("POLICY_65");
        }
        if (rule66LimitAmount(policy)) {
            problems.add("POLICY_66");
        }
        if (rule67Attempts(policy)) {
            problems.add("POLICY_67");
        }
        if (rule68FeeAmount(policy)) {
            problems.add("POLICY_68");
        }
        if (rule69Term(policy)) {
            problems.add("POLICY_69");
        }
        if (rule70RatePercent(policy)) {
            problems.add("POLICY_70");
        }
        if (rule71Score(policy)) {
            problems.add("POLICY_71");
        }
        if (rule72Amount(policy)) {
            problems.add("POLICY_72");
        }
        if (rule73Priority(policy)) {
            problems.add("POLICY_73");
        }
        if (rule74LimitAmount(policy)) {
            problems.add("POLICY_74");
        }
        if (rule75Attempts(policy)) {
            problems.add("POLICY_75");
        }
        if (rule76FeeAmount(policy)) {
            problems.add("POLICY_76");
        }
        if (rule77Term(policy)) {
            problems.add("POLICY_77");
        }
        if (rule78RatePercent(policy)) {
            problems.add("POLICY_78");
        }
        if (rule79Score(policy)) {
            problems.add("POLICY_79");
        }
        if (rule80Amount(policy)) {
            problems.add("POLICY_80");
        }
        if (rule81Priority(policy)) {
            problems.add("POLICY_81");
        }
        if (rule82LimitAmount(policy)) {
            problems.add("POLICY_82");
        }
        if (rule83Attempts(policy)) {
            problems.add("POLICY_83");
        }
        if (rule84FeeAmount(policy)) {
            problems.add("POLICY_84");
        }
        if (rule85Term(policy)) {
            problems.add("POLICY_85");
        }
        if (rule86RatePercent(policy)) {
            problems.add("POLICY_86");
        }
        if (rule87Score(policy)) {
            problems.add("POLICY_87");
        }
        if (rule88Amount(policy)) {
            problems.add("POLICY_88");
        }
        if (rule89Priority(policy)) {
            problems.add("POLICY_89");
        }
        if (rule90LimitAmount(policy)) {
            problems.add("POLICY_90");
        }
        if (rule91Attempts(policy)) {
            problems.add("POLICY_91");
        }
        if (rule92FeeAmount(policy)) {
            problems.add("POLICY_92");
        }
        if (rule93Term(policy)) {
            problems.add("POLICY_93");
        }
        if (rule94RatePercent(policy)) {
            problems.add("POLICY_94");
        }
        if (rule95Score(policy)) {
            problems.add("POLICY_95");
        }
        if (rule96Amount(policy)) {
            problems.add("POLICY_96");
        }
        if (rule97Priority(policy)) {
            problems.add("POLICY_97");
        }
        return problems;
    }

    /** POLICY_01: priority > 30. */
    boolean rule1Priority(Policy policy) {
        return policy.getPriority() > 30;
    }

    /** POLICY_02: limitAmount >= 25000. */
    boolean rule2LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** POLICY_03: attempts >= 38. */
    boolean rule3Attempts(Policy policy) {
        return policy.getAttempts() >= 38;
    }

    /** POLICY_04: feeAmount < 500. */
    boolean rule4FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** POLICY_05: term < 9. */
    boolean rule5Term(Policy policy) {
        return policy.getTerm() < 9;
    }

    /** POLICY_06: ratePercent > 14.09. */
    boolean rule6RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("14.09")) > 0;
    }

    /** POLICY_07: score > 38. */
    boolean rule7Score(Policy policy) {
        return policy.getScore() > 38;
    }

    /** POLICY_08: amount >= 1000. */
    boolean rule8Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** POLICY_09: priority < 34. */
    boolean rule9Priority(Policy policy) {
        return policy.getPriority() < 34;
    }

    /** POLICY_10: limitAmount >= 500. */
    boolean rule10LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** POLICY_11: attempts >= 11. */
    boolean rule11Attempts(Policy policy) {
        return policy.getAttempts() >= 11;
    }

    /** POLICY_12: feeAmount > 25000. */
    boolean rule12FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** POLICY_13: term >= 5. */
    boolean rule13Term(Policy policy) {
        return policy.getTerm() >= 5;
    }

    /** POLICY_14: ratePercent > 5.46. */
    boolean rule14RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("5.46")) > 0;
    }

    /** POLICY_15: score > 2. */
    boolean rule15Score(Policy policy) {
        return policy.getScore() > 2;
    }

    /** POLICY_16: amount >= 500. */
    boolean rule16Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** POLICY_17: priority < 8. */
    boolean rule17Priority(Policy policy) {
        return policy.getPriority() < 8;
    }

    /** POLICY_18: limitAmount > 1000. */
    boolean rule18LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** POLICY_19: attempts < 9. */
    boolean rule19Attempts(Policy policy) {
        return policy.getAttempts() < 9;
    }

    /** POLICY_20: feeAmount > 500. */
    boolean rule20FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** POLICY_21: term >= 3. */
    boolean rule21Term(Policy policy) {
        return policy.getTerm() >= 3;
    }

    /** POLICY_22: ratePercent < 16.97. */
    boolean rule22RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("16.97")) < 0;
    }

    /** POLICY_23: score < 7. */
    boolean rule23Score(Policy policy) {
        return policy.getScore() < 7;
    }

    /** POLICY_24: amount > 250. */
    boolean rule24Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** POLICY_25: priority > 20. */
    boolean rule25Priority(Policy policy) {
        return policy.getPriority() > 20;
    }

    /** POLICY_26: limitAmount >= 1000. */
    boolean rule26LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** POLICY_27: attempts > 10. */
    boolean rule27Attempts(Policy policy) {
        return policy.getAttempts() > 10;
    }

    /** POLICY_28: feeAmount < 1000. */
    boolean rule28FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** POLICY_29: term > 12. */
    boolean rule29Term(Policy policy) {
        return policy.getTerm() > 12;
    }

    /** POLICY_30: ratePercent < 4.09. */
    boolean rule30RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("4.09")) < 0;
    }

    /** POLICY_31: score >= 30. */
    boolean rule31Score(Policy policy) {
        return policy.getScore() >= 30;
    }

    /** POLICY_32: amount >= 2500. */
    boolean rule32Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** POLICY_33: priority < 32. */
    boolean rule33Priority(Policy policy) {
        return policy.getPriority() < 32;
    }

    /** POLICY_34: limitAmount >= 10000. */
    boolean rule34LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** POLICY_35: attempts < 2. */
    boolean rule35Attempts(Policy policy) {
        return policy.getAttempts() < 2;
    }

    /** POLICY_36: feeAmount >= 25000. */
    boolean rule36FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** POLICY_37: term > 31. */
    boolean rule37Term(Policy policy) {
        return policy.getTerm() > 31;
    }

    /** POLICY_38: ratePercent >= 4.57. */
    boolean rule38RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("4.57")) >= 0;
    }

    /** POLICY_39: score > 27. */
    boolean rule39Score(Policy policy) {
        return policy.getScore() > 27;
    }

    /** POLICY_40: amount >= 250. */
    boolean rule40Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** POLICY_41: priority < 22. */
    boolean rule41Priority(Policy policy) {
        return policy.getPriority() < 22;
    }

    /** POLICY_42: limitAmount >= 5000. */
    boolean rule42LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** POLICY_43: attempts > 7. */
    boolean rule43Attempts(Policy policy) {
        return policy.getAttempts() > 7;
    }

    /** POLICY_44: feeAmount >= 1000. */
    boolean rule44FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** POLICY_45: term >= 17. */
    boolean rule45Term(Policy policy) {
        return policy.getTerm() >= 17;
    }

    /** POLICY_46: ratePercent >= 14.38. */
    boolean rule46RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("14.38")) >= 0;
    }

    /** POLICY_47: score > 19. */
    boolean rule47Score(Policy policy) {
        return policy.getScore() > 19;
    }

    /** POLICY_48: amount >= 500. */
    boolean rule48Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** POLICY_49: priority >= 7. */
    boolean rule49Priority(Policy policy) {
        return policy.getPriority() >= 7;
    }

    /** POLICY_50: limitAmount < 500. */
    boolean rule50LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** POLICY_51: attempts >= 31. */
    boolean rule51Attempts(Policy policy) {
        return policy.getAttempts() >= 31;
    }

    /** POLICY_52: feeAmount > 500. */
    boolean rule52FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** POLICY_53: term > 38. */
    boolean rule53Term(Policy policy) {
        return policy.getTerm() > 38;
    }

    /** POLICY_54: ratePercent >= 1.69. */
    boolean rule54RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("1.69")) >= 0;
    }

    /** POLICY_55: score < 23. */
    boolean rule55Score(Policy policy) {
        return policy.getScore() < 23;
    }

    /** POLICY_56: amount < 1000. */
    boolean rule56Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** POLICY_57: priority > 36. */
    boolean rule57Priority(Policy policy) {
        return policy.getPriority() > 36;
    }

    /** POLICY_58: limitAmount > 5000. */
    boolean rule58LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** POLICY_59: attempts >= 29. */
    boolean rule59Attempts(Policy policy) {
        return policy.getAttempts() >= 29;
    }

    /** POLICY_60: feeAmount < 5000. */
    boolean rule60FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** POLICY_61: term > 10. */
    boolean rule61Term(Policy policy) {
        return policy.getTerm() > 10;
    }

    /** POLICY_62: ratePercent > 21.2. */
    boolean rule62RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("21.2")) > 0;
    }

    /** POLICY_63: score > 5. */
    boolean rule63Score(Policy policy) {
        return policy.getScore() > 5;
    }

    /** POLICY_64: amount < 1000. */
    boolean rule64Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** POLICY_65: priority >= 3. */
    boolean rule65Priority(Policy policy) {
        return policy.getPriority() >= 3;
    }

    /** POLICY_66: limitAmount > 25000. */
    boolean rule66LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** POLICY_67: attempts < 21. */
    boolean rule67Attempts(Policy policy) {
        return policy.getAttempts() < 21;
    }

    /** POLICY_68: feeAmount < 25000. */
    boolean rule68FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** POLICY_69: term < 39. */
    boolean rule69Term(Policy policy) {
        return policy.getTerm() < 39;
    }

    /** POLICY_70: ratePercent >= 24.71. */
    boolean rule70RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("24.71")) >= 0;
    }

    /** POLICY_71: score < 40. */
    boolean rule71Score(Policy policy) {
        return policy.getScore() < 40;
    }

    /** POLICY_72: amount < 500. */
    boolean rule72Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** POLICY_73: priority >= 16. */
    boolean rule73Priority(Policy policy) {
        return policy.getPriority() >= 16;
    }

    /** POLICY_74: limitAmount < 2500. */
    boolean rule74LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** POLICY_75: attempts < 15. */
    boolean rule75Attempts(Policy policy) {
        return policy.getAttempts() < 15;
    }

    /** POLICY_76: feeAmount < 2500. */
    boolean rule76FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** POLICY_77: term >= 36. */
    boolean rule77Term(Policy policy) {
        return policy.getTerm() >= 36;
    }

    /** POLICY_78: ratePercent < 11.33. */
    boolean rule78RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("11.33")) < 0;
    }

    /** POLICY_79: score > 23. */
    boolean rule79Score(Policy policy) {
        return policy.getScore() > 23;
    }

    /** POLICY_80: amount < 500. */
    boolean rule80Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** POLICY_81: priority > 38. */
    boolean rule81Priority(Policy policy) {
        return policy.getPriority() > 38;
    }

    /** POLICY_82: limitAmount > 2500. */
    boolean rule82LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** POLICY_83: attempts >= 14. */
    boolean rule83Attempts(Policy policy) {
        return policy.getAttempts() >= 14;
    }

    /** POLICY_84: feeAmount >= 10000. */
    boolean rule84FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** POLICY_85: term > 27. */
    boolean rule85Term(Policy policy) {
        return policy.getTerm() > 27;
    }

    /** POLICY_86: ratePercent > 17.49. */
    boolean rule86RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("17.49")) > 0;
    }

    /** POLICY_87: score < 29. */
    boolean rule87Score(Policy policy) {
        return policy.getScore() < 29;
    }

    /** POLICY_88: amount >= 10000. */
    boolean rule88Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** POLICY_89: priority < 25. */
    boolean rule89Priority(Policy policy) {
        return policy.getPriority() < 25;
    }

    /** POLICY_90: limitAmount >= 500. */
    boolean rule90LimitAmount(Policy policy) {
        return policy.getLimitAmount() != null && policy.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** POLICY_91: attempts > 23. */
    boolean rule91Attempts(Policy policy) {
        return policy.getAttempts() > 23;
    }

    /** POLICY_92: feeAmount < 250. */
    boolean rule92FeeAmount(Policy policy) {
        return policy.getFeeAmount() != null && policy.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** POLICY_93: term >= 5. */
    boolean rule93Term(Policy policy) {
        return policy.getTerm() >= 5;
    }

    /** POLICY_94: ratePercent < 28.23. */
    boolean rule94RatePercent(Policy policy) {
        return policy.getRatePercent() != null && policy.getRatePercent().compareTo(new BigDecimal("28.23")) < 0;
    }

    /** POLICY_95: score >= 2. */
    boolean rule95Score(Policy policy) {
        return policy.getScore() >= 2;
    }

    /** POLICY_96: amount < 500. */
    boolean rule96Amount(Policy policy) {
        return policy.getAmount() != null && policy.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** POLICY_97: priority >= 19. */
    boolean rule97Priority(Policy policy) {
        return policy.getPriority() >= 19;
    }
}

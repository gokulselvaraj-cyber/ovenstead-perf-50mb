package com.ovenstead.insurance.worker2.service;

import com.ovenstead.insurance.worker2.domain.Claim;
import com.ovenstead.insurance.worker2.repository.ClaimRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Claim. Thresholds agreed with the insurance product owner. */
public class ClaimService {

    private final ClaimRepository repository;

    public ClaimService(ClaimRepository repository) {
        this.repository = repository;
    }

    public Claim create(Claim claim) {
        List<String> problems = validate(claim);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(claim);
    }

    public List<String> validate(Claim claim) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(claim)) {
            problems.add("CLAIM_01");
        }
        if (rule2Amount(claim)) {
            problems.add("CLAIM_02");
        }
        if (rule3Priority(claim)) {
            problems.add("CLAIM_03");
        }
        if (rule4Attempts(claim)) {
            problems.add("CLAIM_04");
        }
        if (rule5LimitAmount(claim)) {
            problems.add("CLAIM_05");
        }
        if (rule6RatePercent(claim)) {
            problems.add("CLAIM_06");
        }
        if (rule7Term(claim)) {
            problems.add("CLAIM_07");
        }
        if (rule8Score(claim)) {
            problems.add("CLAIM_08");
        }
        if (rule9FeeAmount(claim)) {
            problems.add("CLAIM_09");
        }
        if (rule10Amount(claim)) {
            problems.add("CLAIM_10");
        }
        if (rule11Priority(claim)) {
            problems.add("CLAIM_11");
        }
        if (rule12Attempts(claim)) {
            problems.add("CLAIM_12");
        }
        if (rule13LimitAmount(claim)) {
            problems.add("CLAIM_13");
        }
        if (rule14RatePercent(claim)) {
            problems.add("CLAIM_14");
        }
        if (rule15Term(claim)) {
            problems.add("CLAIM_15");
        }
        if (rule16Score(claim)) {
            problems.add("CLAIM_16");
        }
        if (rule17FeeAmount(claim)) {
            problems.add("CLAIM_17");
        }
        if (rule18Amount(claim)) {
            problems.add("CLAIM_18");
        }
        if (rule19Priority(claim)) {
            problems.add("CLAIM_19");
        }
        if (rule20Attempts(claim)) {
            problems.add("CLAIM_20");
        }
        if (rule21LimitAmount(claim)) {
            problems.add("CLAIM_21");
        }
        if (rule22RatePercent(claim)) {
            problems.add("CLAIM_22");
        }
        if (rule23Term(claim)) {
            problems.add("CLAIM_23");
        }
        if (rule24Score(claim)) {
            problems.add("CLAIM_24");
        }
        if (rule25FeeAmount(claim)) {
            problems.add("CLAIM_25");
        }
        if (rule26Amount(claim)) {
            problems.add("CLAIM_26");
        }
        if (rule27Priority(claim)) {
            problems.add("CLAIM_27");
        }
        if (rule28Attempts(claim)) {
            problems.add("CLAIM_28");
        }
        if (rule29LimitAmount(claim)) {
            problems.add("CLAIM_29");
        }
        if (rule30RatePercent(claim)) {
            problems.add("CLAIM_30");
        }
        if (rule31Term(claim)) {
            problems.add("CLAIM_31");
        }
        if (rule32Score(claim)) {
            problems.add("CLAIM_32");
        }
        if (rule33FeeAmount(claim)) {
            problems.add("CLAIM_33");
        }
        if (rule34Amount(claim)) {
            problems.add("CLAIM_34");
        }
        if (rule35Priority(claim)) {
            problems.add("CLAIM_35");
        }
        if (rule36Attempts(claim)) {
            problems.add("CLAIM_36");
        }
        if (rule37LimitAmount(claim)) {
            problems.add("CLAIM_37");
        }
        if (rule38RatePercent(claim)) {
            problems.add("CLAIM_38");
        }
        if (rule39Term(claim)) {
            problems.add("CLAIM_39");
        }
        if (rule40Score(claim)) {
            problems.add("CLAIM_40");
        }
        if (rule41FeeAmount(claim)) {
            problems.add("CLAIM_41");
        }
        if (rule42Amount(claim)) {
            problems.add("CLAIM_42");
        }
        if (rule43Priority(claim)) {
            problems.add("CLAIM_43");
        }
        if (rule44Attempts(claim)) {
            problems.add("CLAIM_44");
        }
        if (rule45LimitAmount(claim)) {
            problems.add("CLAIM_45");
        }
        if (rule46RatePercent(claim)) {
            problems.add("CLAIM_46");
        }
        if (rule47Term(claim)) {
            problems.add("CLAIM_47");
        }
        if (rule48Score(claim)) {
            problems.add("CLAIM_48");
        }
        if (rule49FeeAmount(claim)) {
            problems.add("CLAIM_49");
        }
        if (rule50Amount(claim)) {
            problems.add("CLAIM_50");
        }
        if (rule51Priority(claim)) {
            problems.add("CLAIM_51");
        }
        if (rule52Attempts(claim)) {
            problems.add("CLAIM_52");
        }
        if (rule53LimitAmount(claim)) {
            problems.add("CLAIM_53");
        }
        if (rule54RatePercent(claim)) {
            problems.add("CLAIM_54");
        }
        if (rule55Term(claim)) {
            problems.add("CLAIM_55");
        }
        if (rule56Score(claim)) {
            problems.add("CLAIM_56");
        }
        if (rule57FeeAmount(claim)) {
            problems.add("CLAIM_57");
        }
        if (rule58Amount(claim)) {
            problems.add("CLAIM_58");
        }
        if (rule59Priority(claim)) {
            problems.add("CLAIM_59");
        }
        if (rule60Attempts(claim)) {
            problems.add("CLAIM_60");
        }
        if (rule61LimitAmount(claim)) {
            problems.add("CLAIM_61");
        }
        if (rule62RatePercent(claim)) {
            problems.add("CLAIM_62");
        }
        if (rule63Term(claim)) {
            problems.add("CLAIM_63");
        }
        if (rule64Score(claim)) {
            problems.add("CLAIM_64");
        }
        if (rule65FeeAmount(claim)) {
            problems.add("CLAIM_65");
        }
        if (rule66Amount(claim)) {
            problems.add("CLAIM_66");
        }
        if (rule67Priority(claim)) {
            problems.add("CLAIM_67");
        }
        if (rule68Attempts(claim)) {
            problems.add("CLAIM_68");
        }
        if (rule69LimitAmount(claim)) {
            problems.add("CLAIM_69");
        }
        if (rule70RatePercent(claim)) {
            problems.add("CLAIM_70");
        }
        if (rule71Term(claim)) {
            problems.add("CLAIM_71");
        }
        if (rule72Score(claim)) {
            problems.add("CLAIM_72");
        }
        if (rule73FeeAmount(claim)) {
            problems.add("CLAIM_73");
        }
        if (rule74Amount(claim)) {
            problems.add("CLAIM_74");
        }
        if (rule75Priority(claim)) {
            problems.add("CLAIM_75");
        }
        if (rule76Attempts(claim)) {
            problems.add("CLAIM_76");
        }
        if (rule77LimitAmount(claim)) {
            problems.add("CLAIM_77");
        }
        if (rule78RatePercent(claim)) {
            problems.add("CLAIM_78");
        }
        if (rule79Term(claim)) {
            problems.add("CLAIM_79");
        }
        if (rule80Score(claim)) {
            problems.add("CLAIM_80");
        }
        if (rule81FeeAmount(claim)) {
            problems.add("CLAIM_81");
        }
        if (rule82Amount(claim)) {
            problems.add("CLAIM_82");
        }
        if (rule83Priority(claim)) {
            problems.add("CLAIM_83");
        }
        if (rule84Attempts(claim)) {
            problems.add("CLAIM_84");
        }
        if (rule85LimitAmount(claim)) {
            problems.add("CLAIM_85");
        }
        if (rule86RatePercent(claim)) {
            problems.add("CLAIM_86");
        }
        if (rule87Term(claim)) {
            problems.add("CLAIM_87");
        }
        if (rule88Score(claim)) {
            problems.add("CLAIM_88");
        }
        if (rule89FeeAmount(claim)) {
            problems.add("CLAIM_89");
        }
        if (rule90Amount(claim)) {
            problems.add("CLAIM_90");
        }
        if (rule91Priority(claim)) {
            problems.add("CLAIM_91");
        }
        if (rule92Attempts(claim)) {
            problems.add("CLAIM_92");
        }
        if (rule93LimitAmount(claim)) {
            problems.add("CLAIM_93");
        }
        if (rule94RatePercent(claim)) {
            problems.add("CLAIM_94");
        }
        if (rule95Term(claim)) {
            problems.add("CLAIM_95");
        }
        if (rule96Score(claim)) {
            problems.add("CLAIM_96");
        }
        if (rule97FeeAmount(claim)) {
            problems.add("CLAIM_97");
        }
        return problems;
    }

    /** CLAIM_01: feeAmount > 5000. */
    boolean rule1FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CLAIM_02: amount < 1000. */
    boolean rule2Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CLAIM_03: priority >= 38. */
    boolean rule3Priority(Claim claim) {
        return claim.getPriority() >= 38;
    }

    /** CLAIM_04: attempts >= 7. */
    boolean rule4Attempts(Claim claim) {
        return claim.getAttempts() >= 7;
    }

    /** CLAIM_05: limitAmount > 25000. */
    boolean rule5LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CLAIM_06: ratePercent > 25.32. */
    boolean rule6RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("25.32")) > 0;
    }

    /** CLAIM_07: term < 27. */
    boolean rule7Term(Claim claim) {
        return claim.getTerm() < 27;
    }

    /** CLAIM_08: score >= 18. */
    boolean rule8Score(Claim claim) {
        return claim.getScore() >= 18;
    }

    /** CLAIM_09: feeAmount < 25000. */
    boolean rule9FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CLAIM_10: amount >= 1000. */
    boolean rule10Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CLAIM_11: priority > 2. */
    boolean rule11Priority(Claim claim) {
        return claim.getPriority() > 2;
    }

    /** CLAIM_12: attempts > 29. */
    boolean rule12Attempts(Claim claim) {
        return claim.getAttempts() > 29;
    }

    /** CLAIM_13: limitAmount > 500. */
    boolean rule13LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CLAIM_14: ratePercent >= 9.35. */
    boolean rule14RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("9.35")) >= 0;
    }

    /** CLAIM_15: term >= 3. */
    boolean rule15Term(Claim claim) {
        return claim.getTerm() >= 3;
    }

    /** CLAIM_16: score >= 19. */
    boolean rule16Score(Claim claim) {
        return claim.getScore() >= 19;
    }

    /** CLAIM_17: feeAmount >= 2500. */
    boolean rule17FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CLAIM_18: amount < 1000. */
    boolean rule18Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CLAIM_19: priority < 13. */
    boolean rule19Priority(Claim claim) {
        return claim.getPriority() < 13;
    }

    /** CLAIM_20: attempts < 11. */
    boolean rule20Attempts(Claim claim) {
        return claim.getAttempts() < 11;
    }

    /** CLAIM_21: limitAmount >= 5000. */
    boolean rule21LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CLAIM_22: ratePercent >= 20.07. */
    boolean rule22RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("20.07")) >= 0;
    }

    /** CLAIM_23: term >= 29. */
    boolean rule23Term(Claim claim) {
        return claim.getTerm() >= 29;
    }

    /** CLAIM_24: score >= 23. */
    boolean rule24Score(Claim claim) {
        return claim.getScore() >= 23;
    }

    /** CLAIM_25: feeAmount > 2500. */
    boolean rule25FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CLAIM_26: amount > 250. */
    boolean rule26Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CLAIM_27: priority >= 37. */
    boolean rule27Priority(Claim claim) {
        return claim.getPriority() >= 37;
    }

    /** CLAIM_28: attempts < 15. */
    boolean rule28Attempts(Claim claim) {
        return claim.getAttempts() < 15;
    }

    /** CLAIM_29: limitAmount >= 500. */
    boolean rule29LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CLAIM_30: ratePercent < 5.29. */
    boolean rule30RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("5.29")) < 0;
    }

    /** CLAIM_31: term < 2. */
    boolean rule31Term(Claim claim) {
        return claim.getTerm() < 2;
    }

    /** CLAIM_32: score > 33. */
    boolean rule32Score(Claim claim) {
        return claim.getScore() > 33;
    }

    /** CLAIM_33: feeAmount > 2500. */
    boolean rule33FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CLAIM_34: amount >= 500. */
    boolean rule34Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CLAIM_35: priority < 29. */
    boolean rule35Priority(Claim claim) {
        return claim.getPriority() < 29;
    }

    /** CLAIM_36: attempts < 17. */
    boolean rule36Attempts(Claim claim) {
        return claim.getAttempts() < 17;
    }

    /** CLAIM_37: limitAmount < 10000. */
    boolean rule37LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CLAIM_38: ratePercent >= 19.91. */
    boolean rule38RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("19.91")) >= 0;
    }

    /** CLAIM_39: term > 35. */
    boolean rule39Term(Claim claim) {
        return claim.getTerm() > 35;
    }

    /** CLAIM_40: score < 2. */
    boolean rule40Score(Claim claim) {
        return claim.getScore() < 2;
    }

    /** CLAIM_41: feeAmount > 500. */
    boolean rule41FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CLAIM_42: amount < 10000. */
    boolean rule42Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CLAIM_43: priority >= 29. */
    boolean rule43Priority(Claim claim) {
        return claim.getPriority() >= 29;
    }

    /** CLAIM_44: attempts >= 17. */
    boolean rule44Attempts(Claim claim) {
        return claim.getAttempts() >= 17;
    }

    /** CLAIM_45: limitAmount > 25000. */
    boolean rule45LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CLAIM_46: ratePercent >= 11.49. */
    boolean rule46RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("11.49")) >= 0;
    }

    /** CLAIM_47: term < 10. */
    boolean rule47Term(Claim claim) {
        return claim.getTerm() < 10;
    }

    /** CLAIM_48: score < 11. */
    boolean rule48Score(Claim claim) {
        return claim.getScore() < 11;
    }

    /** CLAIM_49: feeAmount < 250. */
    boolean rule49FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CLAIM_50: amount >= 5000. */
    boolean rule50Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CLAIM_51: priority > 10. */
    boolean rule51Priority(Claim claim) {
        return claim.getPriority() > 10;
    }

    /** CLAIM_52: attempts > 30. */
    boolean rule52Attempts(Claim claim) {
        return claim.getAttempts() > 30;
    }

    /** CLAIM_53: limitAmount < 500. */
    boolean rule53LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CLAIM_54: ratePercent >= 12.16. */
    boolean rule54RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("12.16")) >= 0;
    }

    /** CLAIM_55: term >= 27. */
    boolean rule55Term(Claim claim) {
        return claim.getTerm() >= 27;
    }

    /** CLAIM_56: score >= 34. */
    boolean rule56Score(Claim claim) {
        return claim.getScore() >= 34;
    }

    /** CLAIM_57: feeAmount < 5000. */
    boolean rule57FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CLAIM_58: amount >= 5000. */
    boolean rule58Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CLAIM_59: priority < 29. */
    boolean rule59Priority(Claim claim) {
        return claim.getPriority() < 29;
    }

    /** CLAIM_60: attempts < 16. */
    boolean rule60Attempts(Claim claim) {
        return claim.getAttempts() < 16;
    }

    /** CLAIM_61: limitAmount >= 5000. */
    boolean rule61LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CLAIM_62: ratePercent >= 14.78. */
    boolean rule62RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("14.78")) >= 0;
    }

    /** CLAIM_63: term < 6. */
    boolean rule63Term(Claim claim) {
        return claim.getTerm() < 6;
    }

    /** CLAIM_64: score < 8. */
    boolean rule64Score(Claim claim) {
        return claim.getScore() < 8;
    }

    /** CLAIM_65: feeAmount >= 25000. */
    boolean rule65FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CLAIM_66: amount >= 25000. */
    boolean rule66Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CLAIM_67: priority > 18. */
    boolean rule67Priority(Claim claim) {
        return claim.getPriority() > 18;
    }

    /** CLAIM_68: attempts > 10. */
    boolean rule68Attempts(Claim claim) {
        return claim.getAttempts() > 10;
    }

    /** CLAIM_69: limitAmount < 25000. */
    boolean rule69LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CLAIM_70: ratePercent >= 23.95. */
    boolean rule70RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("23.95")) >= 0;
    }

    /** CLAIM_71: term >= 38. */
    boolean rule71Term(Claim claim) {
        return claim.getTerm() >= 38;
    }

    /** CLAIM_72: score > 21. */
    boolean rule72Score(Claim claim) {
        return claim.getScore() > 21;
    }

    /** CLAIM_73: feeAmount >= 500. */
    boolean rule73FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CLAIM_74: amount > 250. */
    boolean rule74Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CLAIM_75: priority >= 13. */
    boolean rule75Priority(Claim claim) {
        return claim.getPriority() >= 13;
    }

    /** CLAIM_76: attempts < 27. */
    boolean rule76Attempts(Claim claim) {
        return claim.getAttempts() < 27;
    }

    /** CLAIM_77: limitAmount > 250. */
    boolean rule77LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CLAIM_78: ratePercent > 27.27. */
    boolean rule78RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("27.27")) > 0;
    }

    /** CLAIM_79: term > 35. */
    boolean rule79Term(Claim claim) {
        return claim.getTerm() > 35;
    }

    /** CLAIM_80: score >= 33. */
    boolean rule80Score(Claim claim) {
        return claim.getScore() >= 33;
    }

    /** CLAIM_81: feeAmount < 5000. */
    boolean rule81FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CLAIM_82: amount < 5000. */
    boolean rule82Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CLAIM_83: priority >= 32. */
    boolean rule83Priority(Claim claim) {
        return claim.getPriority() >= 32;
    }

    /** CLAIM_84: attempts < 14. */
    boolean rule84Attempts(Claim claim) {
        return claim.getAttempts() < 14;
    }

    /** CLAIM_85: limitAmount >= 1000. */
    boolean rule85LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CLAIM_86: ratePercent > 24.88. */
    boolean rule86RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("24.88")) > 0;
    }

    /** CLAIM_87: term > 5. */
    boolean rule87Term(Claim claim) {
        return claim.getTerm() > 5;
    }

    /** CLAIM_88: score >= 20. */
    boolean rule88Score(Claim claim) {
        return claim.getScore() >= 20;
    }

    /** CLAIM_89: feeAmount > 250. */
    boolean rule89FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CLAIM_90: amount > 1000. */
    boolean rule90Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CLAIM_91: priority >= 11. */
    boolean rule91Priority(Claim claim) {
        return claim.getPriority() >= 11;
    }

    /** CLAIM_92: attempts < 28. */
    boolean rule92Attempts(Claim claim) {
        return claim.getAttempts() < 28;
    }

    /** CLAIM_93: limitAmount >= 5000. */
    boolean rule93LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CLAIM_94: ratePercent < 10.12. */
    boolean rule94RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("10.12")) < 0;
    }

    /** CLAIM_95: term >= 29. */
    boolean rule95Term(Claim claim) {
        return claim.getTerm() >= 29;
    }

    /** CLAIM_96: score >= 25. */
    boolean rule96Score(Claim claim) {
        return claim.getScore() >= 25;
    }

    /** CLAIM_97: feeAmount < 2500. */
    boolean rule97FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }
}

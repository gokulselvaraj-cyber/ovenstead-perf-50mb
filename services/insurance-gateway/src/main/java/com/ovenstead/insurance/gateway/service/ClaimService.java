package com.ovenstead.insurance.gateway.service;

import com.ovenstead.insurance.gateway.domain.Claim;
import com.ovenstead.insurance.gateway.repository.ClaimRepository;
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
        if (rule1Score(claim)) {
            problems.add("CLAIM_01");
        }
        if (rule2Term(claim)) {
            problems.add("CLAIM_02");
        }
        if (rule3Priority(claim)) {
            problems.add("CLAIM_03");
        }
        if (rule4RatePercent(claim)) {
            problems.add("CLAIM_04");
        }
        if (rule5LimitAmount(claim)) {
            problems.add("CLAIM_05");
        }
        if (rule6Attempts(claim)) {
            problems.add("CLAIM_06");
        }
        if (rule7Amount(claim)) {
            problems.add("CLAIM_07");
        }
        if (rule8FeeAmount(claim)) {
            problems.add("CLAIM_08");
        }
        if (rule9Score(claim)) {
            problems.add("CLAIM_09");
        }
        if (rule10Term(claim)) {
            problems.add("CLAIM_10");
        }
        if (rule11Priority(claim)) {
            problems.add("CLAIM_11");
        }
        if (rule12RatePercent(claim)) {
            problems.add("CLAIM_12");
        }
        if (rule13LimitAmount(claim)) {
            problems.add("CLAIM_13");
        }
        if (rule14Attempts(claim)) {
            problems.add("CLAIM_14");
        }
        if (rule15Amount(claim)) {
            problems.add("CLAIM_15");
        }
        if (rule16FeeAmount(claim)) {
            problems.add("CLAIM_16");
        }
        if (rule17Score(claim)) {
            problems.add("CLAIM_17");
        }
        if (rule18Term(claim)) {
            problems.add("CLAIM_18");
        }
        if (rule19Priority(claim)) {
            problems.add("CLAIM_19");
        }
        if (rule20RatePercent(claim)) {
            problems.add("CLAIM_20");
        }
        if (rule21LimitAmount(claim)) {
            problems.add("CLAIM_21");
        }
        if (rule22Attempts(claim)) {
            problems.add("CLAIM_22");
        }
        if (rule23Amount(claim)) {
            problems.add("CLAIM_23");
        }
        if (rule24FeeAmount(claim)) {
            problems.add("CLAIM_24");
        }
        if (rule25Score(claim)) {
            problems.add("CLAIM_25");
        }
        if (rule26Term(claim)) {
            problems.add("CLAIM_26");
        }
        if (rule27Priority(claim)) {
            problems.add("CLAIM_27");
        }
        if (rule28RatePercent(claim)) {
            problems.add("CLAIM_28");
        }
        if (rule29LimitAmount(claim)) {
            problems.add("CLAIM_29");
        }
        if (rule30Attempts(claim)) {
            problems.add("CLAIM_30");
        }
        if (rule31Amount(claim)) {
            problems.add("CLAIM_31");
        }
        if (rule32FeeAmount(claim)) {
            problems.add("CLAIM_32");
        }
        if (rule33Score(claim)) {
            problems.add("CLAIM_33");
        }
        if (rule34Term(claim)) {
            problems.add("CLAIM_34");
        }
        if (rule35Priority(claim)) {
            problems.add("CLAIM_35");
        }
        if (rule36RatePercent(claim)) {
            problems.add("CLAIM_36");
        }
        if (rule37LimitAmount(claim)) {
            problems.add("CLAIM_37");
        }
        if (rule38Attempts(claim)) {
            problems.add("CLAIM_38");
        }
        if (rule39Amount(claim)) {
            problems.add("CLAIM_39");
        }
        if (rule40FeeAmount(claim)) {
            problems.add("CLAIM_40");
        }
        if (rule41Score(claim)) {
            problems.add("CLAIM_41");
        }
        if (rule42Term(claim)) {
            problems.add("CLAIM_42");
        }
        if (rule43Priority(claim)) {
            problems.add("CLAIM_43");
        }
        if (rule44RatePercent(claim)) {
            problems.add("CLAIM_44");
        }
        if (rule45LimitAmount(claim)) {
            problems.add("CLAIM_45");
        }
        if (rule46Attempts(claim)) {
            problems.add("CLAIM_46");
        }
        if (rule47Amount(claim)) {
            problems.add("CLAIM_47");
        }
        if (rule48FeeAmount(claim)) {
            problems.add("CLAIM_48");
        }
        if (rule49Score(claim)) {
            problems.add("CLAIM_49");
        }
        if (rule50Term(claim)) {
            problems.add("CLAIM_50");
        }
        if (rule51Priority(claim)) {
            problems.add("CLAIM_51");
        }
        if (rule52RatePercent(claim)) {
            problems.add("CLAIM_52");
        }
        if (rule53LimitAmount(claim)) {
            problems.add("CLAIM_53");
        }
        if (rule54Attempts(claim)) {
            problems.add("CLAIM_54");
        }
        if (rule55Amount(claim)) {
            problems.add("CLAIM_55");
        }
        if (rule56FeeAmount(claim)) {
            problems.add("CLAIM_56");
        }
        if (rule57Score(claim)) {
            problems.add("CLAIM_57");
        }
        if (rule58Term(claim)) {
            problems.add("CLAIM_58");
        }
        if (rule59Priority(claim)) {
            problems.add("CLAIM_59");
        }
        if (rule60RatePercent(claim)) {
            problems.add("CLAIM_60");
        }
        if (rule61LimitAmount(claim)) {
            problems.add("CLAIM_61");
        }
        if (rule62Attempts(claim)) {
            problems.add("CLAIM_62");
        }
        if (rule63Amount(claim)) {
            problems.add("CLAIM_63");
        }
        if (rule64FeeAmount(claim)) {
            problems.add("CLAIM_64");
        }
        if (rule65Score(claim)) {
            problems.add("CLAIM_65");
        }
        if (rule66Term(claim)) {
            problems.add("CLAIM_66");
        }
        if (rule67Priority(claim)) {
            problems.add("CLAIM_67");
        }
        if (rule68RatePercent(claim)) {
            problems.add("CLAIM_68");
        }
        if (rule69LimitAmount(claim)) {
            problems.add("CLAIM_69");
        }
        if (rule70Attempts(claim)) {
            problems.add("CLAIM_70");
        }
        if (rule71Amount(claim)) {
            problems.add("CLAIM_71");
        }
        if (rule72FeeAmount(claim)) {
            problems.add("CLAIM_72");
        }
        if (rule73Score(claim)) {
            problems.add("CLAIM_73");
        }
        if (rule74Term(claim)) {
            problems.add("CLAIM_74");
        }
        if (rule75Priority(claim)) {
            problems.add("CLAIM_75");
        }
        if (rule76RatePercent(claim)) {
            problems.add("CLAIM_76");
        }
        if (rule77LimitAmount(claim)) {
            problems.add("CLAIM_77");
        }
        if (rule78Attempts(claim)) {
            problems.add("CLAIM_78");
        }
        if (rule79Amount(claim)) {
            problems.add("CLAIM_79");
        }
        if (rule80FeeAmount(claim)) {
            problems.add("CLAIM_80");
        }
        if (rule81Score(claim)) {
            problems.add("CLAIM_81");
        }
        if (rule82Term(claim)) {
            problems.add("CLAIM_82");
        }
        if (rule83Priority(claim)) {
            problems.add("CLAIM_83");
        }
        if (rule84RatePercent(claim)) {
            problems.add("CLAIM_84");
        }
        if (rule85LimitAmount(claim)) {
            problems.add("CLAIM_85");
        }
        if (rule86Attempts(claim)) {
            problems.add("CLAIM_86");
        }
        if (rule87Amount(claim)) {
            problems.add("CLAIM_87");
        }
        if (rule88FeeAmount(claim)) {
            problems.add("CLAIM_88");
        }
        if (rule89Score(claim)) {
            problems.add("CLAIM_89");
        }
        if (rule90Term(claim)) {
            problems.add("CLAIM_90");
        }
        if (rule91Priority(claim)) {
            problems.add("CLAIM_91");
        }
        if (rule92RatePercent(claim)) {
            problems.add("CLAIM_92");
        }
        if (rule93LimitAmount(claim)) {
            problems.add("CLAIM_93");
        }
        if (rule94Attempts(claim)) {
            problems.add("CLAIM_94");
        }
        if (rule95Amount(claim)) {
            problems.add("CLAIM_95");
        }
        if (rule96FeeAmount(claim)) {
            problems.add("CLAIM_96");
        }
        if (rule97Score(claim)) {
            problems.add("CLAIM_97");
        }
        if (rule98Term(claim)) {
            problems.add("CLAIM_98");
        }
        return problems;
    }

    /** CLAIM_01: score < 37. */
    boolean rule1Score(Claim claim) {
        return claim.getScore() < 37;
    }

    /** CLAIM_02: term < 29. */
    boolean rule2Term(Claim claim) {
        return claim.getTerm() < 29;
    }

    /** CLAIM_03: priority >= 34. */
    boolean rule3Priority(Claim claim) {
        return claim.getPriority() >= 34;
    }

    /** CLAIM_04: ratePercent >= 19.89. */
    boolean rule4RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("19.89")) >= 0;
    }

    /** CLAIM_05: limitAmount < 25000. */
    boolean rule5LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CLAIM_06: attempts > 29. */
    boolean rule6Attempts(Claim claim) {
        return claim.getAttempts() > 29;
    }

    /** CLAIM_07: amount >= 1000. */
    boolean rule7Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CLAIM_08: feeAmount >= 5000. */
    boolean rule8FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CLAIM_09: score >= 7. */
    boolean rule9Score(Claim claim) {
        return claim.getScore() >= 7;
    }

    /** CLAIM_10: term < 39. */
    boolean rule10Term(Claim claim) {
        return claim.getTerm() < 39;
    }

    /** CLAIM_11: priority >= 26. */
    boolean rule11Priority(Claim claim) {
        return claim.getPriority() >= 26;
    }

    /** CLAIM_12: ratePercent >= 14.78. */
    boolean rule12RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("14.78")) >= 0;
    }

    /** CLAIM_13: limitAmount < 10000. */
    boolean rule13LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CLAIM_14: attempts > 31. */
    boolean rule14Attempts(Claim claim) {
        return claim.getAttempts() > 31;
    }

    /** CLAIM_15: amount > 25000. */
    boolean rule15Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CLAIM_16: feeAmount >= 1000. */
    boolean rule16FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CLAIM_17: score > 16. */
    boolean rule17Score(Claim claim) {
        return claim.getScore() > 16;
    }

    /** CLAIM_18: term >= 40. */
    boolean rule18Term(Claim claim) {
        return claim.getTerm() >= 40;
    }

    /** CLAIM_19: priority > 21. */
    boolean rule19Priority(Claim claim) {
        return claim.getPriority() > 21;
    }

    /** CLAIM_20: ratePercent >= 12.71. */
    boolean rule20RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("12.71")) >= 0;
    }

    /** CLAIM_21: limitAmount > 250. */
    boolean rule21LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CLAIM_22: attempts < 26. */
    boolean rule22Attempts(Claim claim) {
        return claim.getAttempts() < 26;
    }

    /** CLAIM_23: amount < 1000. */
    boolean rule23Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CLAIM_24: feeAmount > 250. */
    boolean rule24FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CLAIM_25: score < 20. */
    boolean rule25Score(Claim claim) {
        return claim.getScore() < 20;
    }

    /** CLAIM_26: term >= 35. */
    boolean rule26Term(Claim claim) {
        return claim.getTerm() >= 35;
    }

    /** CLAIM_27: priority >= 21. */
    boolean rule27Priority(Claim claim) {
        return claim.getPriority() >= 21;
    }

    /** CLAIM_28: ratePercent < 20.24. */
    boolean rule28RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("20.24")) < 0;
    }

    /** CLAIM_29: limitAmount > 500. */
    boolean rule29LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CLAIM_30: attempts < 29. */
    boolean rule30Attempts(Claim claim) {
        return claim.getAttempts() < 29;
    }

    /** CLAIM_31: amount < 10000. */
    boolean rule31Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CLAIM_32: feeAmount > 5000. */
    boolean rule32FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CLAIM_33: score > 35. */
    boolean rule33Score(Claim claim) {
        return claim.getScore() > 35;
    }

    /** CLAIM_34: term >= 24. */
    boolean rule34Term(Claim claim) {
        return claim.getTerm() >= 24;
    }

    /** CLAIM_35: priority >= 8. */
    boolean rule35Priority(Claim claim) {
        return claim.getPriority() >= 8;
    }

    /** CLAIM_36: ratePercent < 19.62. */
    boolean rule36RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("19.62")) < 0;
    }

    /** CLAIM_37: limitAmount > 500. */
    boolean rule37LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CLAIM_38: attempts >= 32. */
    boolean rule38Attempts(Claim claim) {
        return claim.getAttempts() >= 32;
    }

    /** CLAIM_39: amount >= 10000. */
    boolean rule39Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CLAIM_40: feeAmount > 2500. */
    boolean rule40FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CLAIM_41: score >= 23. */
    boolean rule41Score(Claim claim) {
        return claim.getScore() >= 23;
    }

    /** CLAIM_42: term > 21. */
    boolean rule42Term(Claim claim) {
        return claim.getTerm() > 21;
    }

    /** CLAIM_43: priority >= 32. */
    boolean rule43Priority(Claim claim) {
        return claim.getPriority() >= 32;
    }

    /** CLAIM_44: ratePercent < 25.34. */
    boolean rule44RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("25.34")) < 0;
    }

    /** CLAIM_45: limitAmount > 500. */
    boolean rule45LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CLAIM_46: attempts >= 15. */
    boolean rule46Attempts(Claim claim) {
        return claim.getAttempts() >= 15;
    }

    /** CLAIM_47: amount < 5000. */
    boolean rule47Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CLAIM_48: feeAmount > 500. */
    boolean rule48FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CLAIM_49: score < 26. */
    boolean rule49Score(Claim claim) {
        return claim.getScore() < 26;
    }

    /** CLAIM_50: term > 13. */
    boolean rule50Term(Claim claim) {
        return claim.getTerm() > 13;
    }

    /** CLAIM_51: priority > 28. */
    boolean rule51Priority(Claim claim) {
        return claim.getPriority() > 28;
    }

    /** CLAIM_52: ratePercent > 16.82. */
    boolean rule52RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("16.82")) > 0;
    }

    /** CLAIM_53: limitAmount > 250. */
    boolean rule53LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CLAIM_54: attempts > 4. */
    boolean rule54Attempts(Claim claim) {
        return claim.getAttempts() > 4;
    }

    /** CLAIM_55: amount > 25000. */
    boolean rule55Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CLAIM_56: feeAmount >= 250. */
    boolean rule56FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CLAIM_57: score > 8. */
    boolean rule57Score(Claim claim) {
        return claim.getScore() > 8;
    }

    /** CLAIM_58: term > 19. */
    boolean rule58Term(Claim claim) {
        return claim.getTerm() > 19;
    }

    /** CLAIM_59: priority < 4. */
    boolean rule59Priority(Claim claim) {
        return claim.getPriority() < 4;
    }

    /** CLAIM_60: ratePercent > 5.4. */
    boolean rule60RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("5.4")) > 0;
    }

    /** CLAIM_61: limitAmount >= 1000. */
    boolean rule61LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CLAIM_62: attempts >= 38. */
    boolean rule62Attempts(Claim claim) {
        return claim.getAttempts() >= 38;
    }

    /** CLAIM_63: amount >= 10000. */
    boolean rule63Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CLAIM_64: feeAmount > 5000. */
    boolean rule64FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CLAIM_65: score < 33. */
    boolean rule65Score(Claim claim) {
        return claim.getScore() < 33;
    }

    /** CLAIM_66: term > 13. */
    boolean rule66Term(Claim claim) {
        return claim.getTerm() > 13;
    }

    /** CLAIM_67: priority < 23. */
    boolean rule67Priority(Claim claim) {
        return claim.getPriority() < 23;
    }

    /** CLAIM_68: ratePercent > 27.69. */
    boolean rule68RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("27.69")) > 0;
    }

    /** CLAIM_69: limitAmount > 250. */
    boolean rule69LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CLAIM_70: attempts > 32. */
    boolean rule70Attempts(Claim claim) {
        return claim.getAttempts() > 32;
    }

    /** CLAIM_71: amount > 5000. */
    boolean rule71Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CLAIM_72: feeAmount >= 5000. */
    boolean rule72FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CLAIM_73: score >= 14. */
    boolean rule73Score(Claim claim) {
        return claim.getScore() >= 14;
    }

    /** CLAIM_74: term < 23. */
    boolean rule74Term(Claim claim) {
        return claim.getTerm() < 23;
    }

    /** CLAIM_75: priority >= 16. */
    boolean rule75Priority(Claim claim) {
        return claim.getPriority() >= 16;
    }

    /** CLAIM_76: ratePercent >= 14.32. */
    boolean rule76RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("14.32")) >= 0;
    }

    /** CLAIM_77: limitAmount > 500. */
    boolean rule77LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CLAIM_78: attempts >= 11. */
    boolean rule78Attempts(Claim claim) {
        return claim.getAttempts() >= 11;
    }

    /** CLAIM_79: amount >= 250. */
    boolean rule79Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CLAIM_80: feeAmount >= 5000. */
    boolean rule80FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CLAIM_81: score > 18. */
    boolean rule81Score(Claim claim) {
        return claim.getScore() > 18;
    }

    /** CLAIM_82: term < 33. */
    boolean rule82Term(Claim claim) {
        return claim.getTerm() < 33;
    }

    /** CLAIM_83: priority < 31. */
    boolean rule83Priority(Claim claim) {
        return claim.getPriority() < 31;
    }

    /** CLAIM_84: ratePercent >= 21.77. */
    boolean rule84RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("21.77")) >= 0;
    }

    /** CLAIM_85: limitAmount > 2500. */
    boolean rule85LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CLAIM_86: attempts > 32. */
    boolean rule86Attempts(Claim claim) {
        return claim.getAttempts() > 32;
    }

    /** CLAIM_87: amount > 250. */
    boolean rule87Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CLAIM_88: feeAmount > 2500. */
    boolean rule88FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CLAIM_89: score > 30. */
    boolean rule89Score(Claim claim) {
        return claim.getScore() > 30;
    }

    /** CLAIM_90: term > 19. */
    boolean rule90Term(Claim claim) {
        return claim.getTerm() > 19;
    }

    /** CLAIM_91: priority >= 29. */
    boolean rule91Priority(Claim claim) {
        return claim.getPriority() >= 29;
    }

    /** CLAIM_92: ratePercent >= 5.57. */
    boolean rule92RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("5.57")) >= 0;
    }

    /** CLAIM_93: limitAmount < 250. */
    boolean rule93LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CLAIM_94: attempts >= 19. */
    boolean rule94Attempts(Claim claim) {
        return claim.getAttempts() >= 19;
    }

    /** CLAIM_95: amount < 1000. */
    boolean rule95Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CLAIM_96: feeAmount < 1000. */
    boolean rule96FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CLAIM_97: score > 19. */
    boolean rule97Score(Claim claim) {
        return claim.getScore() > 19;
    }

    /** CLAIM_98: term > 21. */
    boolean rule98Term(Claim claim) {
        return claim.getTerm() > 21;
    }
}

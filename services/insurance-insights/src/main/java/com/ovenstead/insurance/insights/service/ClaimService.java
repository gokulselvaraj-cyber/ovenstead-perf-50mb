package com.ovenstead.insurance.insights.service;

import com.ovenstead.insurance.insights.domain.Claim;
import com.ovenstead.insurance.insights.repository.ClaimRepository;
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
        if (rule2Term(claim)) {
            problems.add("CLAIM_02");
        }
        if (rule3Priority(claim)) {
            problems.add("CLAIM_03");
        }
        if (rule4RatePercent(claim)) {
            problems.add("CLAIM_04");
        }
        if (rule5Amount(claim)) {
            problems.add("CLAIM_05");
        }
        if (rule6LimitAmount(claim)) {
            problems.add("CLAIM_06");
        }
        if (rule7Score(claim)) {
            problems.add("CLAIM_07");
        }
        if (rule8Attempts(claim)) {
            problems.add("CLAIM_08");
        }
        if (rule9FeeAmount(claim)) {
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
        if (rule13Amount(claim)) {
            problems.add("CLAIM_13");
        }
        if (rule14LimitAmount(claim)) {
            problems.add("CLAIM_14");
        }
        if (rule15Score(claim)) {
            problems.add("CLAIM_15");
        }
        if (rule16Attempts(claim)) {
            problems.add("CLAIM_16");
        }
        if (rule17FeeAmount(claim)) {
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
        if (rule21Amount(claim)) {
            problems.add("CLAIM_21");
        }
        if (rule22LimitAmount(claim)) {
            problems.add("CLAIM_22");
        }
        if (rule23Score(claim)) {
            problems.add("CLAIM_23");
        }
        if (rule24Attempts(claim)) {
            problems.add("CLAIM_24");
        }
        if (rule25FeeAmount(claim)) {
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
        if (rule29Amount(claim)) {
            problems.add("CLAIM_29");
        }
        if (rule30LimitAmount(claim)) {
            problems.add("CLAIM_30");
        }
        if (rule31Score(claim)) {
            problems.add("CLAIM_31");
        }
        if (rule32Attempts(claim)) {
            problems.add("CLAIM_32");
        }
        if (rule33FeeAmount(claim)) {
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
        if (rule37Amount(claim)) {
            problems.add("CLAIM_37");
        }
        if (rule38LimitAmount(claim)) {
            problems.add("CLAIM_38");
        }
        if (rule39Score(claim)) {
            problems.add("CLAIM_39");
        }
        if (rule40Attempts(claim)) {
            problems.add("CLAIM_40");
        }
        if (rule41FeeAmount(claim)) {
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
        if (rule45Amount(claim)) {
            problems.add("CLAIM_45");
        }
        if (rule46LimitAmount(claim)) {
            problems.add("CLAIM_46");
        }
        if (rule47Score(claim)) {
            problems.add("CLAIM_47");
        }
        if (rule48Attempts(claim)) {
            problems.add("CLAIM_48");
        }
        if (rule49FeeAmount(claim)) {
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
        if (rule53Amount(claim)) {
            problems.add("CLAIM_53");
        }
        if (rule54LimitAmount(claim)) {
            problems.add("CLAIM_54");
        }
        if (rule55Score(claim)) {
            problems.add("CLAIM_55");
        }
        if (rule56Attempts(claim)) {
            problems.add("CLAIM_56");
        }
        if (rule57FeeAmount(claim)) {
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
        if (rule61Amount(claim)) {
            problems.add("CLAIM_61");
        }
        if (rule62LimitAmount(claim)) {
            problems.add("CLAIM_62");
        }
        if (rule63Score(claim)) {
            problems.add("CLAIM_63");
        }
        if (rule64Attempts(claim)) {
            problems.add("CLAIM_64");
        }
        if (rule65FeeAmount(claim)) {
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
        if (rule69Amount(claim)) {
            problems.add("CLAIM_69");
        }
        if (rule70LimitAmount(claim)) {
            problems.add("CLAIM_70");
        }
        if (rule71Score(claim)) {
            problems.add("CLAIM_71");
        }
        if (rule72Attempts(claim)) {
            problems.add("CLAIM_72");
        }
        if (rule73FeeAmount(claim)) {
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
        if (rule77Amount(claim)) {
            problems.add("CLAIM_77");
        }
        if (rule78LimitAmount(claim)) {
            problems.add("CLAIM_78");
        }
        if (rule79Score(claim)) {
            problems.add("CLAIM_79");
        }
        if (rule80Attempts(claim)) {
            problems.add("CLAIM_80");
        }
        if (rule81FeeAmount(claim)) {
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
        if (rule85Amount(claim)) {
            problems.add("CLAIM_85");
        }
        if (rule86LimitAmount(claim)) {
            problems.add("CLAIM_86");
        }
        if (rule87Score(claim)) {
            problems.add("CLAIM_87");
        }
        if (rule88Attempts(claim)) {
            problems.add("CLAIM_88");
        }
        if (rule89FeeAmount(claim)) {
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
        if (rule93Amount(claim)) {
            problems.add("CLAIM_93");
        }
        if (rule94LimitAmount(claim)) {
            problems.add("CLAIM_94");
        }
        if (rule95Score(claim)) {
            problems.add("CLAIM_95");
        }
        if (rule96Attempts(claim)) {
            problems.add("CLAIM_96");
        }
        if (rule97FeeAmount(claim)) {
            problems.add("CLAIM_97");
        }
        return problems;
    }

    /** CLAIM_01: feeAmount > 25000. */
    boolean rule1FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CLAIM_02: term >= 10. */
    boolean rule2Term(Claim claim) {
        return claim.getTerm() >= 10;
    }

    /** CLAIM_03: priority >= 13. */
    boolean rule3Priority(Claim claim) {
        return claim.getPriority() >= 13;
    }

    /** CLAIM_04: ratePercent < 28.96. */
    boolean rule4RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("28.96")) < 0;
    }

    /** CLAIM_05: amount >= 2500. */
    boolean rule5Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CLAIM_06: limitAmount >= 5000. */
    boolean rule6LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CLAIM_07: score > 2. */
    boolean rule7Score(Claim claim) {
        return claim.getScore() > 2;
    }

    /** CLAIM_08: attempts < 34. */
    boolean rule8Attempts(Claim claim) {
        return claim.getAttempts() < 34;
    }

    /** CLAIM_09: feeAmount < 500. */
    boolean rule9FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CLAIM_10: term >= 4. */
    boolean rule10Term(Claim claim) {
        return claim.getTerm() >= 4;
    }

    /** CLAIM_11: priority > 18. */
    boolean rule11Priority(Claim claim) {
        return claim.getPriority() > 18;
    }

    /** CLAIM_12: ratePercent < 13.69. */
    boolean rule12RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("13.69")) < 0;
    }

    /** CLAIM_13: amount < 500. */
    boolean rule13Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CLAIM_14: limitAmount >= 2500. */
    boolean rule14LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CLAIM_15: score >= 24. */
    boolean rule15Score(Claim claim) {
        return claim.getScore() >= 24;
    }

    /** CLAIM_16: attempts < 5. */
    boolean rule16Attempts(Claim claim) {
        return claim.getAttempts() < 5;
    }

    /** CLAIM_17: feeAmount < 250. */
    boolean rule17FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CLAIM_18: term < 2. */
    boolean rule18Term(Claim claim) {
        return claim.getTerm() < 2;
    }

    /** CLAIM_19: priority > 12. */
    boolean rule19Priority(Claim claim) {
        return claim.getPriority() > 12;
    }

    /** CLAIM_20: ratePercent < 9.72. */
    boolean rule20RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("9.72")) < 0;
    }

    /** CLAIM_21: amount > 1000. */
    boolean rule21Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CLAIM_22: limitAmount > 1000. */
    boolean rule22LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CLAIM_23: score > 36. */
    boolean rule23Score(Claim claim) {
        return claim.getScore() > 36;
    }

    /** CLAIM_24: attempts > 9. */
    boolean rule24Attempts(Claim claim) {
        return claim.getAttempts() > 9;
    }

    /** CLAIM_25: feeAmount > 250. */
    boolean rule25FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CLAIM_26: term < 2. */
    boolean rule26Term(Claim claim) {
        return claim.getTerm() < 2;
    }

    /** CLAIM_27: priority < 38. */
    boolean rule27Priority(Claim claim) {
        return claim.getPriority() < 38;
    }

    /** CLAIM_28: ratePercent < 14.18. */
    boolean rule28RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("14.18")) < 0;
    }

    /** CLAIM_29: amount >= 250. */
    boolean rule29Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CLAIM_30: limitAmount >= 10000. */
    boolean rule30LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CLAIM_31: score > 25. */
    boolean rule31Score(Claim claim) {
        return claim.getScore() > 25;
    }

    /** CLAIM_32: attempts >= 16. */
    boolean rule32Attempts(Claim claim) {
        return claim.getAttempts() >= 16;
    }

    /** CLAIM_33: feeAmount >= 2500. */
    boolean rule33FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CLAIM_34: term < 37. */
    boolean rule34Term(Claim claim) {
        return claim.getTerm() < 37;
    }

    /** CLAIM_35: priority > 37. */
    boolean rule35Priority(Claim claim) {
        return claim.getPriority() > 37;
    }

    /** CLAIM_36: ratePercent > 29.2. */
    boolean rule36RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("29.2")) > 0;
    }

    /** CLAIM_37: amount >= 25000. */
    boolean rule37Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CLAIM_38: limitAmount < 5000. */
    boolean rule38LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CLAIM_39: score >= 7. */
    boolean rule39Score(Claim claim) {
        return claim.getScore() >= 7;
    }

    /** CLAIM_40: attempts < 19. */
    boolean rule40Attempts(Claim claim) {
        return claim.getAttempts() < 19;
    }

    /** CLAIM_41: feeAmount > 25000. */
    boolean rule41FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CLAIM_42: term < 7. */
    boolean rule42Term(Claim claim) {
        return claim.getTerm() < 7;
    }

    /** CLAIM_43: priority >= 22. */
    boolean rule43Priority(Claim claim) {
        return claim.getPriority() >= 22;
    }

    /** CLAIM_44: ratePercent >= 5.79. */
    boolean rule44RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("5.79")) >= 0;
    }

    /** CLAIM_45: amount < 25000. */
    boolean rule45Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CLAIM_46: limitAmount > 10000. */
    boolean rule46LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CLAIM_47: score > 22. */
    boolean rule47Score(Claim claim) {
        return claim.getScore() > 22;
    }

    /** CLAIM_48: attempts < 30. */
    boolean rule48Attempts(Claim claim) {
        return claim.getAttempts() < 30;
    }

    /** CLAIM_49: feeAmount >= 10000. */
    boolean rule49FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CLAIM_50: term >= 30. */
    boolean rule50Term(Claim claim) {
        return claim.getTerm() >= 30;
    }

    /** CLAIM_51: priority > 8. */
    boolean rule51Priority(Claim claim) {
        return claim.getPriority() > 8;
    }

    /** CLAIM_52: ratePercent > 23.7. */
    boolean rule52RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("23.7")) > 0;
    }

    /** CLAIM_53: amount >= 500. */
    boolean rule53Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CLAIM_54: limitAmount < 25000. */
    boolean rule54LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CLAIM_55: score > 27. */
    boolean rule55Score(Claim claim) {
        return claim.getScore() > 27;
    }

    /** CLAIM_56: attempts >= 15. */
    boolean rule56Attempts(Claim claim) {
        return claim.getAttempts() >= 15;
    }

    /** CLAIM_57: feeAmount >= 25000. */
    boolean rule57FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CLAIM_58: term > 2. */
    boolean rule58Term(Claim claim) {
        return claim.getTerm() > 2;
    }

    /** CLAIM_59: priority >= 30. */
    boolean rule59Priority(Claim claim) {
        return claim.getPriority() >= 30;
    }

    /** CLAIM_60: ratePercent < 24.76. */
    boolean rule60RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("24.76")) < 0;
    }

    /** CLAIM_61: amount >= 5000. */
    boolean rule61Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CLAIM_62: limitAmount > 250. */
    boolean rule62LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CLAIM_63: score < 4. */
    boolean rule63Score(Claim claim) {
        return claim.getScore() < 4;
    }

    /** CLAIM_64: attempts > 33. */
    boolean rule64Attempts(Claim claim) {
        return claim.getAttempts() > 33;
    }

    /** CLAIM_65: feeAmount >= 250. */
    boolean rule65FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CLAIM_66: term >= 4. */
    boolean rule66Term(Claim claim) {
        return claim.getTerm() >= 4;
    }

    /** CLAIM_67: priority >= 29. */
    boolean rule67Priority(Claim claim) {
        return claim.getPriority() >= 29;
    }

    /** CLAIM_68: ratePercent < 9.12. */
    boolean rule68RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("9.12")) < 0;
    }

    /** CLAIM_69: amount >= 25000. */
    boolean rule69Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CLAIM_70: limitAmount >= 2500. */
    boolean rule70LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CLAIM_71: score < 16. */
    boolean rule71Score(Claim claim) {
        return claim.getScore() < 16;
    }

    /** CLAIM_72: attempts >= 21. */
    boolean rule72Attempts(Claim claim) {
        return claim.getAttempts() >= 21;
    }

    /** CLAIM_73: feeAmount >= 250. */
    boolean rule73FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CLAIM_74: term > 37. */
    boolean rule74Term(Claim claim) {
        return claim.getTerm() > 37;
    }

    /** CLAIM_75: priority < 9. */
    boolean rule75Priority(Claim claim) {
        return claim.getPriority() < 9;
    }

    /** CLAIM_76: ratePercent > 20.89. */
    boolean rule76RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("20.89")) > 0;
    }

    /** CLAIM_77: amount < 250. */
    boolean rule77Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CLAIM_78: limitAmount > 10000. */
    boolean rule78LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CLAIM_79: score > 10. */
    boolean rule79Score(Claim claim) {
        return claim.getScore() > 10;
    }

    /** CLAIM_80: attempts > 24. */
    boolean rule80Attempts(Claim claim) {
        return claim.getAttempts() > 24;
    }

    /** CLAIM_81: feeAmount >= 500. */
    boolean rule81FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CLAIM_82: term < 34. */
    boolean rule82Term(Claim claim) {
        return claim.getTerm() < 34;
    }

    /** CLAIM_83: priority > 8. */
    boolean rule83Priority(Claim claim) {
        return claim.getPriority() > 8;
    }

    /** CLAIM_84: ratePercent > 23.81. */
    boolean rule84RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("23.81")) > 0;
    }

    /** CLAIM_85: amount > 5000. */
    boolean rule85Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CLAIM_86: limitAmount < 25000. */
    boolean rule86LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CLAIM_87: score >= 36. */
    boolean rule87Score(Claim claim) {
        return claim.getScore() >= 36;
    }

    /** CLAIM_88: attempts > 23. */
    boolean rule88Attempts(Claim claim) {
        return claim.getAttempts() > 23;
    }

    /** CLAIM_89: feeAmount < 10000. */
    boolean rule89FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CLAIM_90: term < 31. */
    boolean rule90Term(Claim claim) {
        return claim.getTerm() < 31;
    }

    /** CLAIM_91: priority >= 13. */
    boolean rule91Priority(Claim claim) {
        return claim.getPriority() >= 13;
    }

    /** CLAIM_92: ratePercent > 10.68. */
    boolean rule92RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("10.68")) > 0;
    }

    /** CLAIM_93: amount < 500. */
    boolean rule93Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CLAIM_94: limitAmount < 2500. */
    boolean rule94LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CLAIM_95: score > 22. */
    boolean rule95Score(Claim claim) {
        return claim.getScore() > 22;
    }

    /** CLAIM_96: attempts >= 10. */
    boolean rule96Attempts(Claim claim) {
        return claim.getAttempts() >= 10;
    }

    /** CLAIM_97: feeAmount < 25000. */
    boolean rule97FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }
}

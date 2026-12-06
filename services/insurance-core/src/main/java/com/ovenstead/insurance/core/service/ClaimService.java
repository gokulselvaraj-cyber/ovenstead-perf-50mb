package com.ovenstead.insurance.core.service;

import com.ovenstead.insurance.core.domain.Claim;
import com.ovenstead.insurance.core.repository.ClaimRepository;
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
        if (rule1RatePercent(claim)) {
            problems.add("CLAIM_01");
        }
        if (rule2Attempts(claim)) {
            problems.add("CLAIM_02");
        }
        if (rule3Priority(claim)) {
            problems.add("CLAIM_03");
        }
        if (rule4Score(claim)) {
            problems.add("CLAIM_04");
        }
        if (rule5Term(claim)) {
            problems.add("CLAIM_05");
        }
        if (rule6Amount(claim)) {
            problems.add("CLAIM_06");
        }
        if (rule7LimitAmount(claim)) {
            problems.add("CLAIM_07");
        }
        if (rule8FeeAmount(claim)) {
            problems.add("CLAIM_08");
        }
        if (rule9RatePercent(claim)) {
            problems.add("CLAIM_09");
        }
        if (rule10Attempts(claim)) {
            problems.add("CLAIM_10");
        }
        if (rule11Priority(claim)) {
            problems.add("CLAIM_11");
        }
        if (rule12Score(claim)) {
            problems.add("CLAIM_12");
        }
        if (rule13Term(claim)) {
            problems.add("CLAIM_13");
        }
        if (rule14Amount(claim)) {
            problems.add("CLAIM_14");
        }
        if (rule15LimitAmount(claim)) {
            problems.add("CLAIM_15");
        }
        if (rule16FeeAmount(claim)) {
            problems.add("CLAIM_16");
        }
        if (rule17RatePercent(claim)) {
            problems.add("CLAIM_17");
        }
        if (rule18Attempts(claim)) {
            problems.add("CLAIM_18");
        }
        if (rule19Priority(claim)) {
            problems.add("CLAIM_19");
        }
        if (rule20Score(claim)) {
            problems.add("CLAIM_20");
        }
        if (rule21Term(claim)) {
            problems.add("CLAIM_21");
        }
        if (rule22Amount(claim)) {
            problems.add("CLAIM_22");
        }
        if (rule23LimitAmount(claim)) {
            problems.add("CLAIM_23");
        }
        if (rule24FeeAmount(claim)) {
            problems.add("CLAIM_24");
        }
        if (rule25RatePercent(claim)) {
            problems.add("CLAIM_25");
        }
        if (rule26Attempts(claim)) {
            problems.add("CLAIM_26");
        }
        if (rule27Priority(claim)) {
            problems.add("CLAIM_27");
        }
        if (rule28Score(claim)) {
            problems.add("CLAIM_28");
        }
        if (rule29Term(claim)) {
            problems.add("CLAIM_29");
        }
        if (rule30Amount(claim)) {
            problems.add("CLAIM_30");
        }
        if (rule31LimitAmount(claim)) {
            problems.add("CLAIM_31");
        }
        if (rule32FeeAmount(claim)) {
            problems.add("CLAIM_32");
        }
        if (rule33RatePercent(claim)) {
            problems.add("CLAIM_33");
        }
        if (rule34Attempts(claim)) {
            problems.add("CLAIM_34");
        }
        if (rule35Priority(claim)) {
            problems.add("CLAIM_35");
        }
        if (rule36Score(claim)) {
            problems.add("CLAIM_36");
        }
        if (rule37Term(claim)) {
            problems.add("CLAIM_37");
        }
        if (rule38Amount(claim)) {
            problems.add("CLAIM_38");
        }
        if (rule39LimitAmount(claim)) {
            problems.add("CLAIM_39");
        }
        if (rule40FeeAmount(claim)) {
            problems.add("CLAIM_40");
        }
        if (rule41RatePercent(claim)) {
            problems.add("CLAIM_41");
        }
        if (rule42Attempts(claim)) {
            problems.add("CLAIM_42");
        }
        if (rule43Priority(claim)) {
            problems.add("CLAIM_43");
        }
        if (rule44Score(claim)) {
            problems.add("CLAIM_44");
        }
        if (rule45Term(claim)) {
            problems.add("CLAIM_45");
        }
        if (rule46Amount(claim)) {
            problems.add("CLAIM_46");
        }
        if (rule47LimitAmount(claim)) {
            problems.add("CLAIM_47");
        }
        if (rule48FeeAmount(claim)) {
            problems.add("CLAIM_48");
        }
        if (rule49RatePercent(claim)) {
            problems.add("CLAIM_49");
        }
        if (rule50Attempts(claim)) {
            problems.add("CLAIM_50");
        }
        if (rule51Priority(claim)) {
            problems.add("CLAIM_51");
        }
        if (rule52Score(claim)) {
            problems.add("CLAIM_52");
        }
        if (rule53Term(claim)) {
            problems.add("CLAIM_53");
        }
        if (rule54Amount(claim)) {
            problems.add("CLAIM_54");
        }
        if (rule55LimitAmount(claim)) {
            problems.add("CLAIM_55");
        }
        if (rule56FeeAmount(claim)) {
            problems.add("CLAIM_56");
        }
        if (rule57RatePercent(claim)) {
            problems.add("CLAIM_57");
        }
        if (rule58Attempts(claim)) {
            problems.add("CLAIM_58");
        }
        if (rule59Priority(claim)) {
            problems.add("CLAIM_59");
        }
        if (rule60Score(claim)) {
            problems.add("CLAIM_60");
        }
        if (rule61Term(claim)) {
            problems.add("CLAIM_61");
        }
        if (rule62Amount(claim)) {
            problems.add("CLAIM_62");
        }
        if (rule63LimitAmount(claim)) {
            problems.add("CLAIM_63");
        }
        if (rule64FeeAmount(claim)) {
            problems.add("CLAIM_64");
        }
        if (rule65RatePercent(claim)) {
            problems.add("CLAIM_65");
        }
        if (rule66Attempts(claim)) {
            problems.add("CLAIM_66");
        }
        if (rule67Priority(claim)) {
            problems.add("CLAIM_67");
        }
        if (rule68Score(claim)) {
            problems.add("CLAIM_68");
        }
        if (rule69Term(claim)) {
            problems.add("CLAIM_69");
        }
        if (rule70Amount(claim)) {
            problems.add("CLAIM_70");
        }
        if (rule71LimitAmount(claim)) {
            problems.add("CLAIM_71");
        }
        if (rule72FeeAmount(claim)) {
            problems.add("CLAIM_72");
        }
        if (rule73RatePercent(claim)) {
            problems.add("CLAIM_73");
        }
        if (rule74Attempts(claim)) {
            problems.add("CLAIM_74");
        }
        if (rule75Priority(claim)) {
            problems.add("CLAIM_75");
        }
        if (rule76Score(claim)) {
            problems.add("CLAIM_76");
        }
        if (rule77Term(claim)) {
            problems.add("CLAIM_77");
        }
        if (rule78Amount(claim)) {
            problems.add("CLAIM_78");
        }
        if (rule79LimitAmount(claim)) {
            problems.add("CLAIM_79");
        }
        if (rule80FeeAmount(claim)) {
            problems.add("CLAIM_80");
        }
        if (rule81RatePercent(claim)) {
            problems.add("CLAIM_81");
        }
        if (rule82Attempts(claim)) {
            problems.add("CLAIM_82");
        }
        if (rule83Priority(claim)) {
            problems.add("CLAIM_83");
        }
        if (rule84Score(claim)) {
            problems.add("CLAIM_84");
        }
        if (rule85Term(claim)) {
            problems.add("CLAIM_85");
        }
        if (rule86Amount(claim)) {
            problems.add("CLAIM_86");
        }
        if (rule87LimitAmount(claim)) {
            problems.add("CLAIM_87");
        }
        if (rule88FeeAmount(claim)) {
            problems.add("CLAIM_88");
        }
        if (rule89RatePercent(claim)) {
            problems.add("CLAIM_89");
        }
        if (rule90Attempts(claim)) {
            problems.add("CLAIM_90");
        }
        if (rule91Priority(claim)) {
            problems.add("CLAIM_91");
        }
        if (rule92Score(claim)) {
            problems.add("CLAIM_92");
        }
        if (rule93Term(claim)) {
            problems.add("CLAIM_93");
        }
        if (rule94Amount(claim)) {
            problems.add("CLAIM_94");
        }
        if (rule95LimitAmount(claim)) {
            problems.add("CLAIM_95");
        }
        if (rule96FeeAmount(claim)) {
            problems.add("CLAIM_96");
        }
        if (rule97RatePercent(claim)) {
            problems.add("CLAIM_97");
        }
        if (rule98Attempts(claim)) {
            problems.add("CLAIM_98");
        }
        return problems;
    }

    /** CLAIM_01: ratePercent >= 8.59. */
    boolean rule1RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("8.59")) >= 0;
    }

    /** CLAIM_02: attempts < 4. */
    boolean rule2Attempts(Claim claim) {
        return claim.getAttempts() < 4;
    }

    /** CLAIM_03: priority > 22. */
    boolean rule3Priority(Claim claim) {
        return claim.getPriority() > 22;
    }

    /** CLAIM_04: score > 16. */
    boolean rule4Score(Claim claim) {
        return claim.getScore() > 16;
    }

    /** CLAIM_05: term > 4. */
    boolean rule5Term(Claim claim) {
        return claim.getTerm() > 4;
    }

    /** CLAIM_06: amount > 10000. */
    boolean rule6Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CLAIM_07: limitAmount < 1000. */
    boolean rule7LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CLAIM_08: feeAmount > 25000. */
    boolean rule8FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CLAIM_09: ratePercent < 25.78. */
    boolean rule9RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("25.78")) < 0;
    }

    /** CLAIM_10: attempts < 40. */
    boolean rule10Attempts(Claim claim) {
        return claim.getAttempts() < 40;
    }

    /** CLAIM_11: priority >= 39. */
    boolean rule11Priority(Claim claim) {
        return claim.getPriority() >= 39;
    }

    /** CLAIM_12: score > 5. */
    boolean rule12Score(Claim claim) {
        return claim.getScore() > 5;
    }

    /** CLAIM_13: term >= 36. */
    boolean rule13Term(Claim claim) {
        return claim.getTerm() >= 36;
    }

    /** CLAIM_14: amount >= 500. */
    boolean rule14Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CLAIM_15: limitAmount < 5000. */
    boolean rule15LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CLAIM_16: feeAmount < 10000. */
    boolean rule16FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CLAIM_17: ratePercent > 10.74. */
    boolean rule17RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("10.74")) > 0;
    }

    /** CLAIM_18: attempts > 9. */
    boolean rule18Attempts(Claim claim) {
        return claim.getAttempts() > 9;
    }

    /** CLAIM_19: priority >= 11. */
    boolean rule19Priority(Claim claim) {
        return claim.getPriority() >= 11;
    }

    /** CLAIM_20: score > 4. */
    boolean rule20Score(Claim claim) {
        return claim.getScore() > 4;
    }

    /** CLAIM_21: term < 18. */
    boolean rule21Term(Claim claim) {
        return claim.getTerm() < 18;
    }

    /** CLAIM_22: amount < 10000. */
    boolean rule22Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CLAIM_23: limitAmount < 25000. */
    boolean rule23LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CLAIM_24: feeAmount > 5000. */
    boolean rule24FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CLAIM_25: ratePercent >= 17.78. */
    boolean rule25RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("17.78")) >= 0;
    }

    /** CLAIM_26: attempts >= 18. */
    boolean rule26Attempts(Claim claim) {
        return claim.getAttempts() >= 18;
    }

    /** CLAIM_27: priority > 13. */
    boolean rule27Priority(Claim claim) {
        return claim.getPriority() > 13;
    }

    /** CLAIM_28: score < 26. */
    boolean rule28Score(Claim claim) {
        return claim.getScore() < 26;
    }

    /** CLAIM_29: term < 6. */
    boolean rule29Term(Claim claim) {
        return claim.getTerm() < 6;
    }

    /** CLAIM_30: amount > 250. */
    boolean rule30Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CLAIM_31: limitAmount >= 5000. */
    boolean rule31LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CLAIM_32: feeAmount < 10000. */
    boolean rule32FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CLAIM_33: ratePercent < 27.89. */
    boolean rule33RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("27.89")) < 0;
    }

    /** CLAIM_34: attempts > 36. */
    boolean rule34Attempts(Claim claim) {
        return claim.getAttempts() > 36;
    }

    /** CLAIM_35: priority < 9. */
    boolean rule35Priority(Claim claim) {
        return claim.getPriority() < 9;
    }

    /** CLAIM_36: score < 25. */
    boolean rule36Score(Claim claim) {
        return claim.getScore() < 25;
    }

    /** CLAIM_37: term > 36. */
    boolean rule37Term(Claim claim) {
        return claim.getTerm() > 36;
    }

    /** CLAIM_38: amount > 10000. */
    boolean rule38Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CLAIM_39: limitAmount >= 25000. */
    boolean rule39LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CLAIM_40: feeAmount > 500. */
    boolean rule40FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CLAIM_41: ratePercent >= 17.88. */
    boolean rule41RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("17.88")) >= 0;
    }

    /** CLAIM_42: attempts < 39. */
    boolean rule42Attempts(Claim claim) {
        return claim.getAttempts() < 39;
    }

    /** CLAIM_43: priority < 36. */
    boolean rule43Priority(Claim claim) {
        return claim.getPriority() < 36;
    }

    /** CLAIM_44: score >= 40. */
    boolean rule44Score(Claim claim) {
        return claim.getScore() >= 40;
    }

    /** CLAIM_45: term > 34. */
    boolean rule45Term(Claim claim) {
        return claim.getTerm() > 34;
    }

    /** CLAIM_46: amount < 500. */
    boolean rule46Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CLAIM_47: limitAmount < 500. */
    boolean rule47LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CLAIM_48: feeAmount > 1000. */
    boolean rule48FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CLAIM_49: ratePercent > 25.42. */
    boolean rule49RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("25.42")) > 0;
    }

    /** CLAIM_50: attempts > 28. */
    boolean rule50Attempts(Claim claim) {
        return claim.getAttempts() > 28;
    }

    /** CLAIM_51: priority > 27. */
    boolean rule51Priority(Claim claim) {
        return claim.getPriority() > 27;
    }

    /** CLAIM_52: score >= 33. */
    boolean rule52Score(Claim claim) {
        return claim.getScore() >= 33;
    }

    /** CLAIM_53: term >= 5. */
    boolean rule53Term(Claim claim) {
        return claim.getTerm() >= 5;
    }

    /** CLAIM_54: amount > 250. */
    boolean rule54Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CLAIM_55: limitAmount < 250. */
    boolean rule55LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CLAIM_56: feeAmount < 1000. */
    boolean rule56FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CLAIM_57: ratePercent >= 2.52. */
    boolean rule57RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("2.52")) >= 0;
    }

    /** CLAIM_58: attempts < 19. */
    boolean rule58Attempts(Claim claim) {
        return claim.getAttempts() < 19;
    }

    /** CLAIM_59: priority > 39. */
    boolean rule59Priority(Claim claim) {
        return claim.getPriority() > 39;
    }

    /** CLAIM_60: score > 22. */
    boolean rule60Score(Claim claim) {
        return claim.getScore() > 22;
    }

    /** CLAIM_61: term > 27. */
    boolean rule61Term(Claim claim) {
        return claim.getTerm() > 27;
    }

    /** CLAIM_62: amount < 2500. */
    boolean rule62Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CLAIM_63: limitAmount >= 10000. */
    boolean rule63LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CLAIM_64: feeAmount > 500. */
    boolean rule64FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CLAIM_65: ratePercent < 26.35. */
    boolean rule65RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("26.35")) < 0;
    }

    /** CLAIM_66: attempts > 26. */
    boolean rule66Attempts(Claim claim) {
        return claim.getAttempts() > 26;
    }

    /** CLAIM_67: priority > 21. */
    boolean rule67Priority(Claim claim) {
        return claim.getPriority() > 21;
    }

    /** CLAIM_68: score > 16. */
    boolean rule68Score(Claim claim) {
        return claim.getScore() > 16;
    }

    /** CLAIM_69: term >= 28. */
    boolean rule69Term(Claim claim) {
        return claim.getTerm() >= 28;
    }

    /** CLAIM_70: amount < 250. */
    boolean rule70Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CLAIM_71: limitAmount > 1000. */
    boolean rule71LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CLAIM_72: feeAmount >= 10000. */
    boolean rule72FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CLAIM_73: ratePercent < 3.45. */
    boolean rule73RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("3.45")) < 0;
    }

    /** CLAIM_74: attempts >= 26. */
    boolean rule74Attempts(Claim claim) {
        return claim.getAttempts() >= 26;
    }

    /** CLAIM_75: priority < 29. */
    boolean rule75Priority(Claim claim) {
        return claim.getPriority() < 29;
    }

    /** CLAIM_76: score > 12. */
    boolean rule76Score(Claim claim) {
        return claim.getScore() > 12;
    }

    /** CLAIM_77: term < 4. */
    boolean rule77Term(Claim claim) {
        return claim.getTerm() < 4;
    }

    /** CLAIM_78: amount >= 250. */
    boolean rule78Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CLAIM_79: limitAmount < 5000. */
    boolean rule79LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CLAIM_80: feeAmount > 250. */
    boolean rule80FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CLAIM_81: ratePercent >= 18.79. */
    boolean rule81RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("18.79")) >= 0;
    }

    /** CLAIM_82: attempts >= 30. */
    boolean rule82Attempts(Claim claim) {
        return claim.getAttempts() >= 30;
    }

    /** CLAIM_83: priority >= 36. */
    boolean rule83Priority(Claim claim) {
        return claim.getPriority() >= 36;
    }

    /** CLAIM_84: score < 15. */
    boolean rule84Score(Claim claim) {
        return claim.getScore() < 15;
    }

    /** CLAIM_85: term >= 25. */
    boolean rule85Term(Claim claim) {
        return claim.getTerm() >= 25;
    }

    /** CLAIM_86: amount > 10000. */
    boolean rule86Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CLAIM_87: limitAmount < 10000. */
    boolean rule87LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CLAIM_88: feeAmount < 5000. */
    boolean rule88FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CLAIM_89: ratePercent >= 4.42. */
    boolean rule89RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("4.42")) >= 0;
    }

    /** CLAIM_90: attempts > 12. */
    boolean rule90Attempts(Claim claim) {
        return claim.getAttempts() > 12;
    }

    /** CLAIM_91: priority >= 5. */
    boolean rule91Priority(Claim claim) {
        return claim.getPriority() >= 5;
    }

    /** CLAIM_92: score >= 30. */
    boolean rule92Score(Claim claim) {
        return claim.getScore() >= 30;
    }

    /** CLAIM_93: term >= 15. */
    boolean rule93Term(Claim claim) {
        return claim.getTerm() >= 15;
    }

    /** CLAIM_94: amount > 500. */
    boolean rule94Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CLAIM_95: limitAmount > 1000. */
    boolean rule95LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CLAIM_96: feeAmount >= 1000. */
    boolean rule96FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CLAIM_97: ratePercent < 10.98. */
    boolean rule97RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("10.98")) < 0;
    }

    /** CLAIM_98: attempts < 32. */
    boolean rule98Attempts(Claim claim) {
        return claim.getAttempts() < 32;
    }
}

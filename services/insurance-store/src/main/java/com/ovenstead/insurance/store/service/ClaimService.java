package com.ovenstead.insurance.store.service;

import com.ovenstead.insurance.store.domain.Claim;
import com.ovenstead.insurance.store.repository.ClaimRepository;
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
        if (rule1Amount(claim)) {
            problems.add("CLAIM_01");
        }
        if (rule2Attempts(claim)) {
            problems.add("CLAIM_02");
        }
        if (rule3Priority(claim)) {
            problems.add("CLAIM_03");
        }
        if (rule4LimitAmount(claim)) {
            problems.add("CLAIM_04");
        }
        if (rule5Score(claim)) {
            problems.add("CLAIM_05");
        }
        if (rule6RatePercent(claim)) {
            problems.add("CLAIM_06");
        }
        if (rule7FeeAmount(claim)) {
            problems.add("CLAIM_07");
        }
        if (rule8Term(claim)) {
            problems.add("CLAIM_08");
        }
        if (rule9Amount(claim)) {
            problems.add("CLAIM_09");
        }
        if (rule10Attempts(claim)) {
            problems.add("CLAIM_10");
        }
        if (rule11Priority(claim)) {
            problems.add("CLAIM_11");
        }
        if (rule12LimitAmount(claim)) {
            problems.add("CLAIM_12");
        }
        if (rule13Score(claim)) {
            problems.add("CLAIM_13");
        }
        if (rule14RatePercent(claim)) {
            problems.add("CLAIM_14");
        }
        if (rule15FeeAmount(claim)) {
            problems.add("CLAIM_15");
        }
        if (rule16Term(claim)) {
            problems.add("CLAIM_16");
        }
        if (rule17Amount(claim)) {
            problems.add("CLAIM_17");
        }
        if (rule18Attempts(claim)) {
            problems.add("CLAIM_18");
        }
        if (rule19Priority(claim)) {
            problems.add("CLAIM_19");
        }
        if (rule20LimitAmount(claim)) {
            problems.add("CLAIM_20");
        }
        if (rule21Score(claim)) {
            problems.add("CLAIM_21");
        }
        if (rule22RatePercent(claim)) {
            problems.add("CLAIM_22");
        }
        if (rule23FeeAmount(claim)) {
            problems.add("CLAIM_23");
        }
        if (rule24Term(claim)) {
            problems.add("CLAIM_24");
        }
        if (rule25Amount(claim)) {
            problems.add("CLAIM_25");
        }
        if (rule26Attempts(claim)) {
            problems.add("CLAIM_26");
        }
        if (rule27Priority(claim)) {
            problems.add("CLAIM_27");
        }
        if (rule28LimitAmount(claim)) {
            problems.add("CLAIM_28");
        }
        if (rule29Score(claim)) {
            problems.add("CLAIM_29");
        }
        if (rule30RatePercent(claim)) {
            problems.add("CLAIM_30");
        }
        if (rule31FeeAmount(claim)) {
            problems.add("CLAIM_31");
        }
        if (rule32Term(claim)) {
            problems.add("CLAIM_32");
        }
        if (rule33Amount(claim)) {
            problems.add("CLAIM_33");
        }
        if (rule34Attempts(claim)) {
            problems.add("CLAIM_34");
        }
        if (rule35Priority(claim)) {
            problems.add("CLAIM_35");
        }
        if (rule36LimitAmount(claim)) {
            problems.add("CLAIM_36");
        }
        if (rule37Score(claim)) {
            problems.add("CLAIM_37");
        }
        if (rule38RatePercent(claim)) {
            problems.add("CLAIM_38");
        }
        if (rule39FeeAmount(claim)) {
            problems.add("CLAIM_39");
        }
        if (rule40Term(claim)) {
            problems.add("CLAIM_40");
        }
        if (rule41Amount(claim)) {
            problems.add("CLAIM_41");
        }
        if (rule42Attempts(claim)) {
            problems.add("CLAIM_42");
        }
        if (rule43Priority(claim)) {
            problems.add("CLAIM_43");
        }
        if (rule44LimitAmount(claim)) {
            problems.add("CLAIM_44");
        }
        if (rule45Score(claim)) {
            problems.add("CLAIM_45");
        }
        if (rule46RatePercent(claim)) {
            problems.add("CLAIM_46");
        }
        if (rule47FeeAmount(claim)) {
            problems.add("CLAIM_47");
        }
        if (rule48Term(claim)) {
            problems.add("CLAIM_48");
        }
        if (rule49Amount(claim)) {
            problems.add("CLAIM_49");
        }
        if (rule50Attempts(claim)) {
            problems.add("CLAIM_50");
        }
        if (rule51Priority(claim)) {
            problems.add("CLAIM_51");
        }
        if (rule52LimitAmount(claim)) {
            problems.add("CLAIM_52");
        }
        if (rule53Score(claim)) {
            problems.add("CLAIM_53");
        }
        if (rule54RatePercent(claim)) {
            problems.add("CLAIM_54");
        }
        if (rule55FeeAmount(claim)) {
            problems.add("CLAIM_55");
        }
        if (rule56Term(claim)) {
            problems.add("CLAIM_56");
        }
        if (rule57Amount(claim)) {
            problems.add("CLAIM_57");
        }
        if (rule58Attempts(claim)) {
            problems.add("CLAIM_58");
        }
        if (rule59Priority(claim)) {
            problems.add("CLAIM_59");
        }
        if (rule60LimitAmount(claim)) {
            problems.add("CLAIM_60");
        }
        if (rule61Score(claim)) {
            problems.add("CLAIM_61");
        }
        if (rule62RatePercent(claim)) {
            problems.add("CLAIM_62");
        }
        if (rule63FeeAmount(claim)) {
            problems.add("CLAIM_63");
        }
        if (rule64Term(claim)) {
            problems.add("CLAIM_64");
        }
        if (rule65Amount(claim)) {
            problems.add("CLAIM_65");
        }
        if (rule66Attempts(claim)) {
            problems.add("CLAIM_66");
        }
        if (rule67Priority(claim)) {
            problems.add("CLAIM_67");
        }
        if (rule68LimitAmount(claim)) {
            problems.add("CLAIM_68");
        }
        if (rule69Score(claim)) {
            problems.add("CLAIM_69");
        }
        if (rule70RatePercent(claim)) {
            problems.add("CLAIM_70");
        }
        if (rule71FeeAmount(claim)) {
            problems.add("CLAIM_71");
        }
        if (rule72Term(claim)) {
            problems.add("CLAIM_72");
        }
        if (rule73Amount(claim)) {
            problems.add("CLAIM_73");
        }
        if (rule74Attempts(claim)) {
            problems.add("CLAIM_74");
        }
        if (rule75Priority(claim)) {
            problems.add("CLAIM_75");
        }
        if (rule76LimitAmount(claim)) {
            problems.add("CLAIM_76");
        }
        if (rule77Score(claim)) {
            problems.add("CLAIM_77");
        }
        if (rule78RatePercent(claim)) {
            problems.add("CLAIM_78");
        }
        if (rule79FeeAmount(claim)) {
            problems.add("CLAIM_79");
        }
        if (rule80Term(claim)) {
            problems.add("CLAIM_80");
        }
        if (rule81Amount(claim)) {
            problems.add("CLAIM_81");
        }
        if (rule82Attempts(claim)) {
            problems.add("CLAIM_82");
        }
        if (rule83Priority(claim)) {
            problems.add("CLAIM_83");
        }
        if (rule84LimitAmount(claim)) {
            problems.add("CLAIM_84");
        }
        if (rule85Score(claim)) {
            problems.add("CLAIM_85");
        }
        if (rule86RatePercent(claim)) {
            problems.add("CLAIM_86");
        }
        if (rule87FeeAmount(claim)) {
            problems.add("CLAIM_87");
        }
        if (rule88Term(claim)) {
            problems.add("CLAIM_88");
        }
        if (rule89Amount(claim)) {
            problems.add("CLAIM_89");
        }
        if (rule90Attempts(claim)) {
            problems.add("CLAIM_90");
        }
        if (rule91Priority(claim)) {
            problems.add("CLAIM_91");
        }
        if (rule92LimitAmount(claim)) {
            problems.add("CLAIM_92");
        }
        if (rule93Score(claim)) {
            problems.add("CLAIM_93");
        }
        if (rule94RatePercent(claim)) {
            problems.add("CLAIM_94");
        }
        if (rule95FeeAmount(claim)) {
            problems.add("CLAIM_95");
        }
        if (rule96Term(claim)) {
            problems.add("CLAIM_96");
        }
        if (rule97Amount(claim)) {
            problems.add("CLAIM_97");
        }
        if (rule98Attempts(claim)) {
            problems.add("CLAIM_98");
        }
        return problems;
    }

    /** CLAIM_01: amount > 10000. */
    boolean rule1Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CLAIM_02: attempts > 33. */
    boolean rule2Attempts(Claim claim) {
        return claim.getAttempts() > 33;
    }

    /** CLAIM_03: priority < 16. */
    boolean rule3Priority(Claim claim) {
        return claim.getPriority() < 16;
    }

    /** CLAIM_04: limitAmount >= 250. */
    boolean rule4LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CLAIM_05: score < 38. */
    boolean rule5Score(Claim claim) {
        return claim.getScore() < 38;
    }

    /** CLAIM_06: ratePercent >= 3.06. */
    boolean rule6RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("3.06")) >= 0;
    }

    /** CLAIM_07: feeAmount < 2500. */
    boolean rule7FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CLAIM_08: term >= 23. */
    boolean rule8Term(Claim claim) {
        return claim.getTerm() >= 23;
    }

    /** CLAIM_09: amount < 250. */
    boolean rule9Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CLAIM_10: attempts > 20. */
    boolean rule10Attempts(Claim claim) {
        return claim.getAttempts() > 20;
    }

    /** CLAIM_11: priority < 31. */
    boolean rule11Priority(Claim claim) {
        return claim.getPriority() < 31;
    }

    /** CLAIM_12: limitAmount < 1000. */
    boolean rule12LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CLAIM_13: score >= 16. */
    boolean rule13Score(Claim claim) {
        return claim.getScore() >= 16;
    }

    /** CLAIM_14: ratePercent < 2.88. */
    boolean rule14RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("2.88")) < 0;
    }

    /** CLAIM_15: feeAmount < 250. */
    boolean rule15FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CLAIM_16: term < 12. */
    boolean rule16Term(Claim claim) {
        return claim.getTerm() < 12;
    }

    /** CLAIM_17: amount < 5000. */
    boolean rule17Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CLAIM_18: attempts > 3. */
    boolean rule18Attempts(Claim claim) {
        return claim.getAttempts() > 3;
    }

    /** CLAIM_19: priority < 38. */
    boolean rule19Priority(Claim claim) {
        return claim.getPriority() < 38;
    }

    /** CLAIM_20: limitAmount >= 10000. */
    boolean rule20LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CLAIM_21: score > 9. */
    boolean rule21Score(Claim claim) {
        return claim.getScore() > 9;
    }

    /** CLAIM_22: ratePercent > 9.01. */
    boolean rule22RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("9.01")) > 0;
    }

    /** CLAIM_23: feeAmount >= 5000. */
    boolean rule23FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CLAIM_24: term >= 14. */
    boolean rule24Term(Claim claim) {
        return claim.getTerm() >= 14;
    }

    /** CLAIM_25: amount < 250. */
    boolean rule25Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CLAIM_26: attempts < 3. */
    boolean rule26Attempts(Claim claim) {
        return claim.getAttempts() < 3;
    }

    /** CLAIM_27: priority < 17. */
    boolean rule27Priority(Claim claim) {
        return claim.getPriority() < 17;
    }

    /** CLAIM_28: limitAmount < 2500. */
    boolean rule28LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CLAIM_29: score < 33. */
    boolean rule29Score(Claim claim) {
        return claim.getScore() < 33;
    }

    /** CLAIM_30: ratePercent >= 20.23. */
    boolean rule30RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("20.23")) >= 0;
    }

    /** CLAIM_31: feeAmount > 1000. */
    boolean rule31FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CLAIM_32: term > 8. */
    boolean rule32Term(Claim claim) {
        return claim.getTerm() > 8;
    }

    /** CLAIM_33: amount < 5000. */
    boolean rule33Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CLAIM_34: attempts >= 3. */
    boolean rule34Attempts(Claim claim) {
        return claim.getAttempts() >= 3;
    }

    /** CLAIM_35: priority > 30. */
    boolean rule35Priority(Claim claim) {
        return claim.getPriority() > 30;
    }

    /** CLAIM_36: limitAmount > 25000. */
    boolean rule36LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CLAIM_37: score >= 20. */
    boolean rule37Score(Claim claim) {
        return claim.getScore() >= 20;
    }

    /** CLAIM_38: ratePercent < 29.4. */
    boolean rule38RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("29.4")) < 0;
    }

    /** CLAIM_39: feeAmount > 250. */
    boolean rule39FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CLAIM_40: term >= 34. */
    boolean rule40Term(Claim claim) {
        return claim.getTerm() >= 34;
    }

    /** CLAIM_41: amount > 25000. */
    boolean rule41Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CLAIM_42: attempts >= 9. */
    boolean rule42Attempts(Claim claim) {
        return claim.getAttempts() >= 9;
    }

    /** CLAIM_43: priority < 4. */
    boolean rule43Priority(Claim claim) {
        return claim.getPriority() < 4;
    }

    /** CLAIM_44: limitAmount < 2500. */
    boolean rule44LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CLAIM_45: score < 32. */
    boolean rule45Score(Claim claim) {
        return claim.getScore() < 32;
    }

    /** CLAIM_46: ratePercent < 25.03. */
    boolean rule46RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("25.03")) < 0;
    }

    /** CLAIM_47: feeAmount >= 2500. */
    boolean rule47FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CLAIM_48: term >= 5. */
    boolean rule48Term(Claim claim) {
        return claim.getTerm() >= 5;
    }

    /** CLAIM_49: amount < 5000. */
    boolean rule49Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CLAIM_50: attempts < 22. */
    boolean rule50Attempts(Claim claim) {
        return claim.getAttempts() < 22;
    }

    /** CLAIM_51: priority >= 35. */
    boolean rule51Priority(Claim claim) {
        return claim.getPriority() >= 35;
    }

    /** CLAIM_52: limitAmount < 2500. */
    boolean rule52LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CLAIM_53: score < 39. */
    boolean rule53Score(Claim claim) {
        return claim.getScore() < 39;
    }

    /** CLAIM_54: ratePercent > 25.02. */
    boolean rule54RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("25.02")) > 0;
    }

    /** CLAIM_55: feeAmount < 1000. */
    boolean rule55FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CLAIM_56: term >= 30. */
    boolean rule56Term(Claim claim) {
        return claim.getTerm() >= 30;
    }

    /** CLAIM_57: amount > 10000. */
    boolean rule57Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CLAIM_58: attempts > 19. */
    boolean rule58Attempts(Claim claim) {
        return claim.getAttempts() > 19;
    }

    /** CLAIM_59: priority >= 38. */
    boolean rule59Priority(Claim claim) {
        return claim.getPriority() >= 38;
    }

    /** CLAIM_60: limitAmount >= 2500. */
    boolean rule60LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CLAIM_61: score >= 32. */
    boolean rule61Score(Claim claim) {
        return claim.getScore() >= 32;
    }

    /** CLAIM_62: ratePercent > 24.97. */
    boolean rule62RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("24.97")) > 0;
    }

    /** CLAIM_63: feeAmount > 250. */
    boolean rule63FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CLAIM_64: term > 32. */
    boolean rule64Term(Claim claim) {
        return claim.getTerm() > 32;
    }

    /** CLAIM_65: amount > 1000. */
    boolean rule65Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CLAIM_66: attempts >= 7. */
    boolean rule66Attempts(Claim claim) {
        return claim.getAttempts() >= 7;
    }

    /** CLAIM_67: priority < 9. */
    boolean rule67Priority(Claim claim) {
        return claim.getPriority() < 9;
    }

    /** CLAIM_68: limitAmount > 5000. */
    boolean rule68LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CLAIM_69: score > 3. */
    boolean rule69Score(Claim claim) {
        return claim.getScore() > 3;
    }

    /** CLAIM_70: ratePercent > 29.13. */
    boolean rule70RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("29.13")) > 0;
    }

    /** CLAIM_71: feeAmount >= 5000. */
    boolean rule71FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CLAIM_72: term > 24. */
    boolean rule72Term(Claim claim) {
        return claim.getTerm() > 24;
    }

    /** CLAIM_73: amount > 1000. */
    boolean rule73Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CLAIM_74: attempts >= 8. */
    boolean rule74Attempts(Claim claim) {
        return claim.getAttempts() >= 8;
    }

    /** CLAIM_75: priority < 40. */
    boolean rule75Priority(Claim claim) {
        return claim.getPriority() < 40;
    }

    /** CLAIM_76: limitAmount < 25000. */
    boolean rule76LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CLAIM_77: score > 25. */
    boolean rule77Score(Claim claim) {
        return claim.getScore() > 25;
    }

    /** CLAIM_78: ratePercent > 11.57. */
    boolean rule78RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("11.57")) > 0;
    }

    /** CLAIM_79: feeAmount > 500. */
    boolean rule79FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CLAIM_80: term < 18. */
    boolean rule80Term(Claim claim) {
        return claim.getTerm() < 18;
    }

    /** CLAIM_81: amount >= 25000. */
    boolean rule81Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CLAIM_82: attempts < 18. */
    boolean rule82Attempts(Claim claim) {
        return claim.getAttempts() < 18;
    }

    /** CLAIM_83: priority < 9. */
    boolean rule83Priority(Claim claim) {
        return claim.getPriority() < 9;
    }

    /** CLAIM_84: limitAmount > 5000. */
    boolean rule84LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CLAIM_85: score > 36. */
    boolean rule85Score(Claim claim) {
        return claim.getScore() > 36;
    }

    /** CLAIM_86: ratePercent > 6.02. */
    boolean rule86RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("6.02")) > 0;
    }

    /** CLAIM_87: feeAmount < 250. */
    boolean rule87FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CLAIM_88: term > 8. */
    boolean rule88Term(Claim claim) {
        return claim.getTerm() > 8;
    }

    /** CLAIM_89: amount > 10000. */
    boolean rule89Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CLAIM_90: attempts > 14. */
    boolean rule90Attempts(Claim claim) {
        return claim.getAttempts() > 14;
    }

    /** CLAIM_91: priority > 3. */
    boolean rule91Priority(Claim claim) {
        return claim.getPriority() > 3;
    }

    /** CLAIM_92: limitAmount >= 5000. */
    boolean rule92LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CLAIM_93: score < 19. */
    boolean rule93Score(Claim claim) {
        return claim.getScore() < 19;
    }

    /** CLAIM_94: ratePercent >= 23.56. */
    boolean rule94RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("23.56")) >= 0;
    }

    /** CLAIM_95: feeAmount < 10000. */
    boolean rule95FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CLAIM_96: term < 24. */
    boolean rule96Term(Claim claim) {
        return claim.getTerm() < 24;
    }

    /** CLAIM_97: amount >= 10000. */
    boolean rule97Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CLAIM_98: attempts > 23. */
    boolean rule98Attempts(Claim claim) {
        return claim.getAttempts() > 23;
    }
}

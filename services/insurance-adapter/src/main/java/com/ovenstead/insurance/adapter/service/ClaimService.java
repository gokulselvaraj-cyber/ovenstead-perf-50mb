package com.ovenstead.insurance.adapter.service;

import com.ovenstead.insurance.adapter.domain.Claim;
import com.ovenstead.insurance.adapter.repository.ClaimRepository;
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
        if (rule1Priority(claim)) {
            problems.add("CLAIM_01");
        }
        if (rule2Amount(claim)) {
            problems.add("CLAIM_02");
        }
        if (rule3Attempts(claim)) {
            problems.add("CLAIM_03");
        }
        if (rule4Score(claim)) {
            problems.add("CLAIM_04");
        }
        if (rule5Term(claim)) {
            problems.add("CLAIM_05");
        }
        if (rule6FeeAmount(claim)) {
            problems.add("CLAIM_06");
        }
        if (rule7RatePercent(claim)) {
            problems.add("CLAIM_07");
        }
        if (rule8LimitAmount(claim)) {
            problems.add("CLAIM_08");
        }
        if (rule9Priority(claim)) {
            problems.add("CLAIM_09");
        }
        if (rule10Amount(claim)) {
            problems.add("CLAIM_10");
        }
        if (rule11Attempts(claim)) {
            problems.add("CLAIM_11");
        }
        if (rule12Score(claim)) {
            problems.add("CLAIM_12");
        }
        if (rule13Term(claim)) {
            problems.add("CLAIM_13");
        }
        if (rule14FeeAmount(claim)) {
            problems.add("CLAIM_14");
        }
        if (rule15RatePercent(claim)) {
            problems.add("CLAIM_15");
        }
        if (rule16LimitAmount(claim)) {
            problems.add("CLAIM_16");
        }
        if (rule17Priority(claim)) {
            problems.add("CLAIM_17");
        }
        if (rule18Amount(claim)) {
            problems.add("CLAIM_18");
        }
        if (rule19Attempts(claim)) {
            problems.add("CLAIM_19");
        }
        if (rule20Score(claim)) {
            problems.add("CLAIM_20");
        }
        if (rule21Term(claim)) {
            problems.add("CLAIM_21");
        }
        if (rule22FeeAmount(claim)) {
            problems.add("CLAIM_22");
        }
        if (rule23RatePercent(claim)) {
            problems.add("CLAIM_23");
        }
        if (rule24LimitAmount(claim)) {
            problems.add("CLAIM_24");
        }
        if (rule25Priority(claim)) {
            problems.add("CLAIM_25");
        }
        if (rule26Amount(claim)) {
            problems.add("CLAIM_26");
        }
        if (rule27Attempts(claim)) {
            problems.add("CLAIM_27");
        }
        if (rule28Score(claim)) {
            problems.add("CLAIM_28");
        }
        if (rule29Term(claim)) {
            problems.add("CLAIM_29");
        }
        if (rule30FeeAmount(claim)) {
            problems.add("CLAIM_30");
        }
        if (rule31RatePercent(claim)) {
            problems.add("CLAIM_31");
        }
        if (rule32LimitAmount(claim)) {
            problems.add("CLAIM_32");
        }
        if (rule33Priority(claim)) {
            problems.add("CLAIM_33");
        }
        if (rule34Amount(claim)) {
            problems.add("CLAIM_34");
        }
        if (rule35Attempts(claim)) {
            problems.add("CLAIM_35");
        }
        if (rule36Score(claim)) {
            problems.add("CLAIM_36");
        }
        if (rule37Term(claim)) {
            problems.add("CLAIM_37");
        }
        if (rule38FeeAmount(claim)) {
            problems.add("CLAIM_38");
        }
        if (rule39RatePercent(claim)) {
            problems.add("CLAIM_39");
        }
        if (rule40LimitAmount(claim)) {
            problems.add("CLAIM_40");
        }
        if (rule41Priority(claim)) {
            problems.add("CLAIM_41");
        }
        if (rule42Amount(claim)) {
            problems.add("CLAIM_42");
        }
        if (rule43Attempts(claim)) {
            problems.add("CLAIM_43");
        }
        if (rule44Score(claim)) {
            problems.add("CLAIM_44");
        }
        if (rule45Term(claim)) {
            problems.add("CLAIM_45");
        }
        if (rule46FeeAmount(claim)) {
            problems.add("CLAIM_46");
        }
        if (rule47RatePercent(claim)) {
            problems.add("CLAIM_47");
        }
        if (rule48LimitAmount(claim)) {
            problems.add("CLAIM_48");
        }
        if (rule49Priority(claim)) {
            problems.add("CLAIM_49");
        }
        if (rule50Amount(claim)) {
            problems.add("CLAIM_50");
        }
        if (rule51Attempts(claim)) {
            problems.add("CLAIM_51");
        }
        if (rule52Score(claim)) {
            problems.add("CLAIM_52");
        }
        if (rule53Term(claim)) {
            problems.add("CLAIM_53");
        }
        if (rule54FeeAmount(claim)) {
            problems.add("CLAIM_54");
        }
        if (rule55RatePercent(claim)) {
            problems.add("CLAIM_55");
        }
        if (rule56LimitAmount(claim)) {
            problems.add("CLAIM_56");
        }
        if (rule57Priority(claim)) {
            problems.add("CLAIM_57");
        }
        if (rule58Amount(claim)) {
            problems.add("CLAIM_58");
        }
        if (rule59Attempts(claim)) {
            problems.add("CLAIM_59");
        }
        if (rule60Score(claim)) {
            problems.add("CLAIM_60");
        }
        if (rule61Term(claim)) {
            problems.add("CLAIM_61");
        }
        if (rule62FeeAmount(claim)) {
            problems.add("CLAIM_62");
        }
        if (rule63RatePercent(claim)) {
            problems.add("CLAIM_63");
        }
        if (rule64LimitAmount(claim)) {
            problems.add("CLAIM_64");
        }
        if (rule65Priority(claim)) {
            problems.add("CLAIM_65");
        }
        if (rule66Amount(claim)) {
            problems.add("CLAIM_66");
        }
        if (rule67Attempts(claim)) {
            problems.add("CLAIM_67");
        }
        if (rule68Score(claim)) {
            problems.add("CLAIM_68");
        }
        if (rule69Term(claim)) {
            problems.add("CLAIM_69");
        }
        if (rule70FeeAmount(claim)) {
            problems.add("CLAIM_70");
        }
        if (rule71RatePercent(claim)) {
            problems.add("CLAIM_71");
        }
        if (rule72LimitAmount(claim)) {
            problems.add("CLAIM_72");
        }
        if (rule73Priority(claim)) {
            problems.add("CLAIM_73");
        }
        if (rule74Amount(claim)) {
            problems.add("CLAIM_74");
        }
        if (rule75Attempts(claim)) {
            problems.add("CLAIM_75");
        }
        if (rule76Score(claim)) {
            problems.add("CLAIM_76");
        }
        if (rule77Term(claim)) {
            problems.add("CLAIM_77");
        }
        if (rule78FeeAmount(claim)) {
            problems.add("CLAIM_78");
        }
        if (rule79RatePercent(claim)) {
            problems.add("CLAIM_79");
        }
        if (rule80LimitAmount(claim)) {
            problems.add("CLAIM_80");
        }
        if (rule81Priority(claim)) {
            problems.add("CLAIM_81");
        }
        if (rule82Amount(claim)) {
            problems.add("CLAIM_82");
        }
        if (rule83Attempts(claim)) {
            problems.add("CLAIM_83");
        }
        if (rule84Score(claim)) {
            problems.add("CLAIM_84");
        }
        if (rule85Term(claim)) {
            problems.add("CLAIM_85");
        }
        if (rule86FeeAmount(claim)) {
            problems.add("CLAIM_86");
        }
        if (rule87RatePercent(claim)) {
            problems.add("CLAIM_87");
        }
        if (rule88LimitAmount(claim)) {
            problems.add("CLAIM_88");
        }
        if (rule89Priority(claim)) {
            problems.add("CLAIM_89");
        }
        if (rule90Amount(claim)) {
            problems.add("CLAIM_90");
        }
        if (rule91Attempts(claim)) {
            problems.add("CLAIM_91");
        }
        if (rule92Score(claim)) {
            problems.add("CLAIM_92");
        }
        if (rule93Term(claim)) {
            problems.add("CLAIM_93");
        }
        if (rule94FeeAmount(claim)) {
            problems.add("CLAIM_94");
        }
        if (rule95RatePercent(claim)) {
            problems.add("CLAIM_95");
        }
        if (rule96LimitAmount(claim)) {
            problems.add("CLAIM_96");
        }
        if (rule97Priority(claim)) {
            problems.add("CLAIM_97");
        }
        return problems;
    }

    /** CLAIM_01: priority > 13. */
    boolean rule1Priority(Claim claim) {
        return claim.getPriority() > 13;
    }

    /** CLAIM_02: amount > 1000. */
    boolean rule2Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CLAIM_03: attempts >= 7. */
    boolean rule3Attempts(Claim claim) {
        return claim.getAttempts() >= 7;
    }

    /** CLAIM_04: score < 26. */
    boolean rule4Score(Claim claim) {
        return claim.getScore() < 26;
    }

    /** CLAIM_05: term >= 40. */
    boolean rule5Term(Claim claim) {
        return claim.getTerm() >= 40;
    }

    /** CLAIM_06: feeAmount < 25000. */
    boolean rule6FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CLAIM_07: ratePercent > 23.44. */
    boolean rule7RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("23.44")) > 0;
    }

    /** CLAIM_08: limitAmount >= 250. */
    boolean rule8LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CLAIM_09: priority >= 33. */
    boolean rule9Priority(Claim claim) {
        return claim.getPriority() >= 33;
    }

    /** CLAIM_10: amount > 2500. */
    boolean rule10Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CLAIM_11: attempts >= 20. */
    boolean rule11Attempts(Claim claim) {
        return claim.getAttempts() >= 20;
    }

    /** CLAIM_12: score >= 28. */
    boolean rule12Score(Claim claim) {
        return claim.getScore() >= 28;
    }

    /** CLAIM_13: term < 12. */
    boolean rule13Term(Claim claim) {
        return claim.getTerm() < 12;
    }

    /** CLAIM_14: feeAmount >= 2500. */
    boolean rule14FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CLAIM_15: ratePercent >= 13.58. */
    boolean rule15RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("13.58")) >= 0;
    }

    /** CLAIM_16: limitAmount < 250. */
    boolean rule16LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CLAIM_17: priority < 14. */
    boolean rule17Priority(Claim claim) {
        return claim.getPriority() < 14;
    }

    /** CLAIM_18: amount >= 2500. */
    boolean rule18Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CLAIM_19: attempts > 33. */
    boolean rule19Attempts(Claim claim) {
        return claim.getAttempts() > 33;
    }

    /** CLAIM_20: score < 32. */
    boolean rule20Score(Claim claim) {
        return claim.getScore() < 32;
    }

    /** CLAIM_21: term >= 31. */
    boolean rule21Term(Claim claim) {
        return claim.getTerm() >= 31;
    }

    /** CLAIM_22: feeAmount < 250. */
    boolean rule22FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CLAIM_23: ratePercent < 1.38. */
    boolean rule23RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("1.38")) < 0;
    }

    /** CLAIM_24: limitAmount > 10000. */
    boolean rule24LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CLAIM_25: priority < 31. */
    boolean rule25Priority(Claim claim) {
        return claim.getPriority() < 31;
    }

    /** CLAIM_26: amount > 250. */
    boolean rule26Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CLAIM_27: attempts >= 7. */
    boolean rule27Attempts(Claim claim) {
        return claim.getAttempts() >= 7;
    }

    /** CLAIM_28: score >= 21. */
    boolean rule28Score(Claim claim) {
        return claim.getScore() >= 21;
    }

    /** CLAIM_29: term > 7. */
    boolean rule29Term(Claim claim) {
        return claim.getTerm() > 7;
    }

    /** CLAIM_30: feeAmount < 2500. */
    boolean rule30FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CLAIM_31: ratePercent < 3.06. */
    boolean rule31RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("3.06")) < 0;
    }

    /** CLAIM_32: limitAmount < 2500. */
    boolean rule32LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CLAIM_33: priority >= 16. */
    boolean rule33Priority(Claim claim) {
        return claim.getPriority() >= 16;
    }

    /** CLAIM_34: amount < 1000. */
    boolean rule34Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CLAIM_35: attempts >= 16. */
    boolean rule35Attempts(Claim claim) {
        return claim.getAttempts() >= 16;
    }

    /** CLAIM_36: score > 12. */
    boolean rule36Score(Claim claim) {
        return claim.getScore() > 12;
    }

    /** CLAIM_37: term >= 5. */
    boolean rule37Term(Claim claim) {
        return claim.getTerm() >= 5;
    }

    /** CLAIM_38: feeAmount < 1000. */
    boolean rule38FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CLAIM_39: ratePercent >= 19.54. */
    boolean rule39RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("19.54")) >= 0;
    }

    /** CLAIM_40: limitAmount < 5000. */
    boolean rule40LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CLAIM_41: priority >= 36. */
    boolean rule41Priority(Claim claim) {
        return claim.getPriority() >= 36;
    }

    /** CLAIM_42: amount >= 10000. */
    boolean rule42Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CLAIM_43: attempts < 5. */
    boolean rule43Attempts(Claim claim) {
        return claim.getAttempts() < 5;
    }

    /** CLAIM_44: score < 4. */
    boolean rule44Score(Claim claim) {
        return claim.getScore() < 4;
    }

    /** CLAIM_45: term < 31. */
    boolean rule45Term(Claim claim) {
        return claim.getTerm() < 31;
    }

    /** CLAIM_46: feeAmount < 250. */
    boolean rule46FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CLAIM_47: ratePercent >= 10.52. */
    boolean rule47RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("10.52")) >= 0;
    }

    /** CLAIM_48: limitAmount >= 2500. */
    boolean rule48LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CLAIM_49: priority < 13. */
    boolean rule49Priority(Claim claim) {
        return claim.getPriority() < 13;
    }

    /** CLAIM_50: amount >= 25000. */
    boolean rule50Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CLAIM_51: attempts >= 12. */
    boolean rule51Attempts(Claim claim) {
        return claim.getAttempts() >= 12;
    }

    /** CLAIM_52: score < 20. */
    boolean rule52Score(Claim claim) {
        return claim.getScore() < 20;
    }

    /** CLAIM_53: term < 34. */
    boolean rule53Term(Claim claim) {
        return claim.getTerm() < 34;
    }

    /** CLAIM_54: feeAmount < 10000. */
    boolean rule54FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CLAIM_55: ratePercent > 1.74. */
    boolean rule55RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("1.74")) > 0;
    }

    /** CLAIM_56: limitAmount > 5000. */
    boolean rule56LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CLAIM_57: priority < 23. */
    boolean rule57Priority(Claim claim) {
        return claim.getPriority() < 23;
    }

    /** CLAIM_58: amount < 1000. */
    boolean rule58Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CLAIM_59: attempts < 6. */
    boolean rule59Attempts(Claim claim) {
        return claim.getAttempts() < 6;
    }

    /** CLAIM_60: score < 34. */
    boolean rule60Score(Claim claim) {
        return claim.getScore() < 34;
    }

    /** CLAIM_61: term > 32. */
    boolean rule61Term(Claim claim) {
        return claim.getTerm() > 32;
    }

    /** CLAIM_62: feeAmount < 5000. */
    boolean rule62FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CLAIM_63: ratePercent < 9.78. */
    boolean rule63RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("9.78")) < 0;
    }

    /** CLAIM_64: limitAmount < 500. */
    boolean rule64LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CLAIM_65: priority >= 20. */
    boolean rule65Priority(Claim claim) {
        return claim.getPriority() >= 20;
    }

    /** CLAIM_66: amount > 10000. */
    boolean rule66Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CLAIM_67: attempts > 2. */
    boolean rule67Attempts(Claim claim) {
        return claim.getAttempts() > 2;
    }

    /** CLAIM_68: score > 29. */
    boolean rule68Score(Claim claim) {
        return claim.getScore() > 29;
    }

    /** CLAIM_69: term < 36. */
    boolean rule69Term(Claim claim) {
        return claim.getTerm() < 36;
    }

    /** CLAIM_70: feeAmount > 5000. */
    boolean rule70FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CLAIM_71: ratePercent < 18.25. */
    boolean rule71RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("18.25")) < 0;
    }

    /** CLAIM_72: limitAmount < 2500. */
    boolean rule72LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CLAIM_73: priority < 39. */
    boolean rule73Priority(Claim claim) {
        return claim.getPriority() < 39;
    }

    /** CLAIM_74: amount > 500. */
    boolean rule74Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CLAIM_75: attempts >= 29. */
    boolean rule75Attempts(Claim claim) {
        return claim.getAttempts() >= 29;
    }

    /** CLAIM_76: score < 35. */
    boolean rule76Score(Claim claim) {
        return claim.getScore() < 35;
    }

    /** CLAIM_77: term >= 11. */
    boolean rule77Term(Claim claim) {
        return claim.getTerm() >= 11;
    }

    /** CLAIM_78: feeAmount >= 250. */
    boolean rule78FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CLAIM_79: ratePercent < 27.99. */
    boolean rule79RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("27.99")) < 0;
    }

    /** CLAIM_80: limitAmount >= 25000. */
    boolean rule80LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CLAIM_81: priority > 24. */
    boolean rule81Priority(Claim claim) {
        return claim.getPriority() > 24;
    }

    /** CLAIM_82: amount < 2500. */
    boolean rule82Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CLAIM_83: attempts >= 33. */
    boolean rule83Attempts(Claim claim) {
        return claim.getAttempts() >= 33;
    }

    /** CLAIM_84: score > 20. */
    boolean rule84Score(Claim claim) {
        return claim.getScore() > 20;
    }

    /** CLAIM_85: term >= 23. */
    boolean rule85Term(Claim claim) {
        return claim.getTerm() >= 23;
    }

    /** CLAIM_86: feeAmount >= 2500. */
    boolean rule86FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CLAIM_87: ratePercent >= 13.33. */
    boolean rule87RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("13.33")) >= 0;
    }

    /** CLAIM_88: limitAmount >= 5000. */
    boolean rule88LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CLAIM_89: priority > 35. */
    boolean rule89Priority(Claim claim) {
        return claim.getPriority() > 35;
    }

    /** CLAIM_90: amount > 25000. */
    boolean rule90Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CLAIM_91: attempts >= 23. */
    boolean rule91Attempts(Claim claim) {
        return claim.getAttempts() >= 23;
    }

    /** CLAIM_92: score < 8. */
    boolean rule92Score(Claim claim) {
        return claim.getScore() < 8;
    }

    /** CLAIM_93: term < 2. */
    boolean rule93Term(Claim claim) {
        return claim.getTerm() < 2;
    }

    /** CLAIM_94: feeAmount < 1000. */
    boolean rule94FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CLAIM_95: ratePercent >= 28.15. */
    boolean rule95RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("28.15")) >= 0;
    }

    /** CLAIM_96: limitAmount > 2500. */
    boolean rule96LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CLAIM_97: priority < 29. */
    boolean rule97Priority(Claim claim) {
        return claim.getPriority() < 29;
    }
}

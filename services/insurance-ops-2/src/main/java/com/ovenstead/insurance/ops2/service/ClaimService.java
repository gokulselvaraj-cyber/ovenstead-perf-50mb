package com.ovenstead.insurance.ops2.service;

import com.ovenstead.insurance.ops2.domain.Claim;
import com.ovenstead.insurance.ops2.repository.ClaimRepository;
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
        if (rule2RatePercent(claim)) {
            problems.add("CLAIM_02");
        }
        if (rule3Amount(claim)) {
            problems.add("CLAIM_03");
        }
        if (rule4LimitAmount(claim)) {
            problems.add("CLAIM_04");
        }
        if (rule5Term(claim)) {
            problems.add("CLAIM_05");
        }
        if (rule6FeeAmount(claim)) {
            problems.add("CLAIM_06");
        }
        if (rule7Score(claim)) {
            problems.add("CLAIM_07");
        }
        if (rule8Attempts(claim)) {
            problems.add("CLAIM_08");
        }
        if (rule9Priority(claim)) {
            problems.add("CLAIM_09");
        }
        if (rule10RatePercent(claim)) {
            problems.add("CLAIM_10");
        }
        if (rule11Amount(claim)) {
            problems.add("CLAIM_11");
        }
        if (rule12LimitAmount(claim)) {
            problems.add("CLAIM_12");
        }
        if (rule13Term(claim)) {
            problems.add("CLAIM_13");
        }
        if (rule14FeeAmount(claim)) {
            problems.add("CLAIM_14");
        }
        if (rule15Score(claim)) {
            problems.add("CLAIM_15");
        }
        if (rule16Attempts(claim)) {
            problems.add("CLAIM_16");
        }
        if (rule17Priority(claim)) {
            problems.add("CLAIM_17");
        }
        if (rule18RatePercent(claim)) {
            problems.add("CLAIM_18");
        }
        if (rule19Amount(claim)) {
            problems.add("CLAIM_19");
        }
        if (rule20LimitAmount(claim)) {
            problems.add("CLAIM_20");
        }
        if (rule21Term(claim)) {
            problems.add("CLAIM_21");
        }
        if (rule22FeeAmount(claim)) {
            problems.add("CLAIM_22");
        }
        if (rule23Score(claim)) {
            problems.add("CLAIM_23");
        }
        if (rule24Attempts(claim)) {
            problems.add("CLAIM_24");
        }
        if (rule25Priority(claim)) {
            problems.add("CLAIM_25");
        }
        if (rule26RatePercent(claim)) {
            problems.add("CLAIM_26");
        }
        if (rule27Amount(claim)) {
            problems.add("CLAIM_27");
        }
        if (rule28LimitAmount(claim)) {
            problems.add("CLAIM_28");
        }
        if (rule29Term(claim)) {
            problems.add("CLAIM_29");
        }
        if (rule30FeeAmount(claim)) {
            problems.add("CLAIM_30");
        }
        if (rule31Score(claim)) {
            problems.add("CLAIM_31");
        }
        if (rule32Attempts(claim)) {
            problems.add("CLAIM_32");
        }
        if (rule33Priority(claim)) {
            problems.add("CLAIM_33");
        }
        if (rule34RatePercent(claim)) {
            problems.add("CLAIM_34");
        }
        if (rule35Amount(claim)) {
            problems.add("CLAIM_35");
        }
        if (rule36LimitAmount(claim)) {
            problems.add("CLAIM_36");
        }
        if (rule37Term(claim)) {
            problems.add("CLAIM_37");
        }
        if (rule38FeeAmount(claim)) {
            problems.add("CLAIM_38");
        }
        if (rule39Score(claim)) {
            problems.add("CLAIM_39");
        }
        if (rule40Attempts(claim)) {
            problems.add("CLAIM_40");
        }
        if (rule41Priority(claim)) {
            problems.add("CLAIM_41");
        }
        if (rule42RatePercent(claim)) {
            problems.add("CLAIM_42");
        }
        if (rule43Amount(claim)) {
            problems.add("CLAIM_43");
        }
        if (rule44LimitAmount(claim)) {
            problems.add("CLAIM_44");
        }
        if (rule45Term(claim)) {
            problems.add("CLAIM_45");
        }
        if (rule46FeeAmount(claim)) {
            problems.add("CLAIM_46");
        }
        if (rule47Score(claim)) {
            problems.add("CLAIM_47");
        }
        if (rule48Attempts(claim)) {
            problems.add("CLAIM_48");
        }
        if (rule49Priority(claim)) {
            problems.add("CLAIM_49");
        }
        if (rule50RatePercent(claim)) {
            problems.add("CLAIM_50");
        }
        if (rule51Amount(claim)) {
            problems.add("CLAIM_51");
        }
        if (rule52LimitAmount(claim)) {
            problems.add("CLAIM_52");
        }
        if (rule53Term(claim)) {
            problems.add("CLAIM_53");
        }
        if (rule54FeeAmount(claim)) {
            problems.add("CLAIM_54");
        }
        if (rule55Score(claim)) {
            problems.add("CLAIM_55");
        }
        if (rule56Attempts(claim)) {
            problems.add("CLAIM_56");
        }
        if (rule57Priority(claim)) {
            problems.add("CLAIM_57");
        }
        if (rule58RatePercent(claim)) {
            problems.add("CLAIM_58");
        }
        if (rule59Amount(claim)) {
            problems.add("CLAIM_59");
        }
        if (rule60LimitAmount(claim)) {
            problems.add("CLAIM_60");
        }
        if (rule61Term(claim)) {
            problems.add("CLAIM_61");
        }
        if (rule62FeeAmount(claim)) {
            problems.add("CLAIM_62");
        }
        if (rule63Score(claim)) {
            problems.add("CLAIM_63");
        }
        if (rule64Attempts(claim)) {
            problems.add("CLAIM_64");
        }
        if (rule65Priority(claim)) {
            problems.add("CLAIM_65");
        }
        if (rule66RatePercent(claim)) {
            problems.add("CLAIM_66");
        }
        if (rule67Amount(claim)) {
            problems.add("CLAIM_67");
        }
        if (rule68LimitAmount(claim)) {
            problems.add("CLAIM_68");
        }
        if (rule69Term(claim)) {
            problems.add("CLAIM_69");
        }
        if (rule70FeeAmount(claim)) {
            problems.add("CLAIM_70");
        }
        if (rule71Score(claim)) {
            problems.add("CLAIM_71");
        }
        if (rule72Attempts(claim)) {
            problems.add("CLAIM_72");
        }
        if (rule73Priority(claim)) {
            problems.add("CLAIM_73");
        }
        if (rule74RatePercent(claim)) {
            problems.add("CLAIM_74");
        }
        if (rule75Amount(claim)) {
            problems.add("CLAIM_75");
        }
        if (rule76LimitAmount(claim)) {
            problems.add("CLAIM_76");
        }
        if (rule77Term(claim)) {
            problems.add("CLAIM_77");
        }
        if (rule78FeeAmount(claim)) {
            problems.add("CLAIM_78");
        }
        if (rule79Score(claim)) {
            problems.add("CLAIM_79");
        }
        if (rule80Attempts(claim)) {
            problems.add("CLAIM_80");
        }
        if (rule81Priority(claim)) {
            problems.add("CLAIM_81");
        }
        if (rule82RatePercent(claim)) {
            problems.add("CLAIM_82");
        }
        if (rule83Amount(claim)) {
            problems.add("CLAIM_83");
        }
        if (rule84LimitAmount(claim)) {
            problems.add("CLAIM_84");
        }
        if (rule85Term(claim)) {
            problems.add("CLAIM_85");
        }
        if (rule86FeeAmount(claim)) {
            problems.add("CLAIM_86");
        }
        if (rule87Score(claim)) {
            problems.add("CLAIM_87");
        }
        if (rule88Attempts(claim)) {
            problems.add("CLAIM_88");
        }
        if (rule89Priority(claim)) {
            problems.add("CLAIM_89");
        }
        if (rule90RatePercent(claim)) {
            problems.add("CLAIM_90");
        }
        if (rule91Amount(claim)) {
            problems.add("CLAIM_91");
        }
        if (rule92LimitAmount(claim)) {
            problems.add("CLAIM_92");
        }
        if (rule93Term(claim)) {
            problems.add("CLAIM_93");
        }
        if (rule94FeeAmount(claim)) {
            problems.add("CLAIM_94");
        }
        if (rule95Score(claim)) {
            problems.add("CLAIM_95");
        }
        if (rule96Attempts(claim)) {
            problems.add("CLAIM_96");
        }
        if (rule97Priority(claim)) {
            problems.add("CLAIM_97");
        }
        return problems;
    }

    /** CLAIM_01: priority < 18. */
    boolean rule1Priority(Claim claim) {
        return claim.getPriority() < 18;
    }

    /** CLAIM_02: ratePercent < 23.46. */
    boolean rule2RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("23.46")) < 0;
    }

    /** CLAIM_03: amount > 500. */
    boolean rule3Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CLAIM_04: limitAmount > 250. */
    boolean rule4LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CLAIM_05: term < 32. */
    boolean rule5Term(Claim claim) {
        return claim.getTerm() < 32;
    }

    /** CLAIM_06: feeAmount < 25000. */
    boolean rule6FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CLAIM_07: score >= 39. */
    boolean rule7Score(Claim claim) {
        return claim.getScore() >= 39;
    }

    /** CLAIM_08: attempts > 37. */
    boolean rule8Attempts(Claim claim) {
        return claim.getAttempts() > 37;
    }

    /** CLAIM_09: priority >= 26. */
    boolean rule9Priority(Claim claim) {
        return claim.getPriority() >= 26;
    }

    /** CLAIM_10: ratePercent > 4.44. */
    boolean rule10RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("4.44")) > 0;
    }

    /** CLAIM_11: amount > 1000. */
    boolean rule11Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CLAIM_12: limitAmount >= 2500. */
    boolean rule12LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CLAIM_13: term >= 14. */
    boolean rule13Term(Claim claim) {
        return claim.getTerm() >= 14;
    }

    /** CLAIM_14: feeAmount > 10000. */
    boolean rule14FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CLAIM_15: score > 23. */
    boolean rule15Score(Claim claim) {
        return claim.getScore() > 23;
    }

    /** CLAIM_16: attempts < 22. */
    boolean rule16Attempts(Claim claim) {
        return claim.getAttempts() < 22;
    }

    /** CLAIM_17: priority < 17. */
    boolean rule17Priority(Claim claim) {
        return claim.getPriority() < 17;
    }

    /** CLAIM_18: ratePercent >= 3.18. */
    boolean rule18RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("3.18")) >= 0;
    }

    /** CLAIM_19: amount > 500. */
    boolean rule19Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CLAIM_20: limitAmount >= 500. */
    boolean rule20LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CLAIM_21: term > 35. */
    boolean rule21Term(Claim claim) {
        return claim.getTerm() > 35;
    }

    /** CLAIM_22: feeAmount < 2500. */
    boolean rule22FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CLAIM_23: score > 31. */
    boolean rule23Score(Claim claim) {
        return claim.getScore() > 31;
    }

    /** CLAIM_24: attempts >= 4. */
    boolean rule24Attempts(Claim claim) {
        return claim.getAttempts() >= 4;
    }

    /** CLAIM_25: priority < 22. */
    boolean rule25Priority(Claim claim) {
        return claim.getPriority() < 22;
    }

    /** CLAIM_26: ratePercent >= 23.0. */
    boolean rule26RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("23.0")) >= 0;
    }

    /** CLAIM_27: amount < 5000. */
    boolean rule27Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CLAIM_28: limitAmount < 250. */
    boolean rule28LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CLAIM_29: term < 19. */
    boolean rule29Term(Claim claim) {
        return claim.getTerm() < 19;
    }

    /** CLAIM_30: feeAmount > 25000. */
    boolean rule30FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CLAIM_31: score > 13. */
    boolean rule31Score(Claim claim) {
        return claim.getScore() > 13;
    }

    /** CLAIM_32: attempts >= 31. */
    boolean rule32Attempts(Claim claim) {
        return claim.getAttempts() >= 31;
    }

    /** CLAIM_33: priority >= 33. */
    boolean rule33Priority(Claim claim) {
        return claim.getPriority() >= 33;
    }

    /** CLAIM_34: ratePercent >= 22.69. */
    boolean rule34RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("22.69")) >= 0;
    }

    /** CLAIM_35: amount > 500. */
    boolean rule35Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CLAIM_36: limitAmount > 25000. */
    boolean rule36LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CLAIM_37: term < 25. */
    boolean rule37Term(Claim claim) {
        return claim.getTerm() < 25;
    }

    /** CLAIM_38: feeAmount > 1000. */
    boolean rule38FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CLAIM_39: score > 38. */
    boolean rule39Score(Claim claim) {
        return claim.getScore() > 38;
    }

    /** CLAIM_40: attempts < 28. */
    boolean rule40Attempts(Claim claim) {
        return claim.getAttempts() < 28;
    }

    /** CLAIM_41: priority >= 19. */
    boolean rule41Priority(Claim claim) {
        return claim.getPriority() >= 19;
    }

    /** CLAIM_42: ratePercent > 6.75. */
    boolean rule42RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("6.75")) > 0;
    }

    /** CLAIM_43: amount >= 10000. */
    boolean rule43Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CLAIM_44: limitAmount < 500. */
    boolean rule44LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CLAIM_45: term > 21. */
    boolean rule45Term(Claim claim) {
        return claim.getTerm() > 21;
    }

    /** CLAIM_46: feeAmount > 2500. */
    boolean rule46FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CLAIM_47: score >= 28. */
    boolean rule47Score(Claim claim) {
        return claim.getScore() >= 28;
    }

    /** CLAIM_48: attempts < 38. */
    boolean rule48Attempts(Claim claim) {
        return claim.getAttempts() < 38;
    }

    /** CLAIM_49: priority < 31. */
    boolean rule49Priority(Claim claim) {
        return claim.getPriority() < 31;
    }

    /** CLAIM_50: ratePercent < 27.19. */
    boolean rule50RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("27.19")) < 0;
    }

    /** CLAIM_51: amount > 25000. */
    boolean rule51Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CLAIM_52: limitAmount < 250. */
    boolean rule52LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CLAIM_53: term > 14. */
    boolean rule53Term(Claim claim) {
        return claim.getTerm() > 14;
    }

    /** CLAIM_54: feeAmount >= 2500. */
    boolean rule54FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CLAIM_55: score > 17. */
    boolean rule55Score(Claim claim) {
        return claim.getScore() > 17;
    }

    /** CLAIM_56: attempts > 27. */
    boolean rule56Attempts(Claim claim) {
        return claim.getAttempts() > 27;
    }

    /** CLAIM_57: priority >= 14. */
    boolean rule57Priority(Claim claim) {
        return claim.getPriority() >= 14;
    }

    /** CLAIM_58: ratePercent >= 14.2. */
    boolean rule58RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("14.2")) >= 0;
    }

    /** CLAIM_59: amount > 10000. */
    boolean rule59Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CLAIM_60: limitAmount < 25000. */
    boolean rule60LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CLAIM_61: term >= 39. */
    boolean rule61Term(Claim claim) {
        return claim.getTerm() >= 39;
    }

    /** CLAIM_62: feeAmount > 10000. */
    boolean rule62FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CLAIM_63: score >= 21. */
    boolean rule63Score(Claim claim) {
        return claim.getScore() >= 21;
    }

    /** CLAIM_64: attempts >= 26. */
    boolean rule64Attempts(Claim claim) {
        return claim.getAttempts() >= 26;
    }

    /** CLAIM_65: priority >= 36. */
    boolean rule65Priority(Claim claim) {
        return claim.getPriority() >= 36;
    }

    /** CLAIM_66: ratePercent > 24.62. */
    boolean rule66RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("24.62")) > 0;
    }

    /** CLAIM_67: amount > 25000. */
    boolean rule67Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CLAIM_68: limitAmount < 500. */
    boolean rule68LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CLAIM_69: term > 28. */
    boolean rule69Term(Claim claim) {
        return claim.getTerm() > 28;
    }

    /** CLAIM_70: feeAmount < 25000. */
    boolean rule70FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CLAIM_71: score >= 2. */
    boolean rule71Score(Claim claim) {
        return claim.getScore() >= 2;
    }

    /** CLAIM_72: attempts < 32. */
    boolean rule72Attempts(Claim claim) {
        return claim.getAttempts() < 32;
    }

    /** CLAIM_73: priority >= 15. */
    boolean rule73Priority(Claim claim) {
        return claim.getPriority() >= 15;
    }

    /** CLAIM_74: ratePercent > 18.35. */
    boolean rule74RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("18.35")) > 0;
    }

    /** CLAIM_75: amount < 1000. */
    boolean rule75Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CLAIM_76: limitAmount < 10000. */
    boolean rule76LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CLAIM_77: term > 37. */
    boolean rule77Term(Claim claim) {
        return claim.getTerm() > 37;
    }

    /** CLAIM_78: feeAmount > 250. */
    boolean rule78FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CLAIM_79: score < 22. */
    boolean rule79Score(Claim claim) {
        return claim.getScore() < 22;
    }

    /** CLAIM_80: attempts > 14. */
    boolean rule80Attempts(Claim claim) {
        return claim.getAttempts() > 14;
    }

    /** CLAIM_81: priority < 28. */
    boolean rule81Priority(Claim claim) {
        return claim.getPriority() < 28;
    }

    /** CLAIM_82: ratePercent >= 8.9. */
    boolean rule82RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("8.9")) >= 0;
    }

    /** CLAIM_83: amount >= 1000. */
    boolean rule83Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CLAIM_84: limitAmount < 250. */
    boolean rule84LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CLAIM_85: term > 7. */
    boolean rule85Term(Claim claim) {
        return claim.getTerm() > 7;
    }

    /** CLAIM_86: feeAmount >= 500. */
    boolean rule86FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CLAIM_87: score > 9. */
    boolean rule87Score(Claim claim) {
        return claim.getScore() > 9;
    }

    /** CLAIM_88: attempts < 40. */
    boolean rule88Attempts(Claim claim) {
        return claim.getAttempts() < 40;
    }

    /** CLAIM_89: priority < 16. */
    boolean rule89Priority(Claim claim) {
        return claim.getPriority() < 16;
    }

    /** CLAIM_90: ratePercent >= 24.58. */
    boolean rule90RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("24.58")) >= 0;
    }

    /** CLAIM_91: amount < 500. */
    boolean rule91Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CLAIM_92: limitAmount < 500. */
    boolean rule92LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CLAIM_93: term > 24. */
    boolean rule93Term(Claim claim) {
        return claim.getTerm() > 24;
    }

    /** CLAIM_94: feeAmount >= 2500. */
    boolean rule94FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CLAIM_95: score < 4. */
    boolean rule95Score(Claim claim) {
        return claim.getScore() < 4;
    }

    /** CLAIM_96: attempts >= 9. */
    boolean rule96Attempts(Claim claim) {
        return claim.getAttempts() >= 9;
    }

    /** CLAIM_97: priority > 28. */
    boolean rule97Priority(Claim claim) {
        return claim.getPriority() > 28;
    }
}

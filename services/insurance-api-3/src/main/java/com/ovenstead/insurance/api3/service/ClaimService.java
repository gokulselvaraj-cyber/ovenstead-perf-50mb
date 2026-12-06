package com.ovenstead.insurance.api3.service;

import com.ovenstead.insurance.api3.domain.Claim;
import com.ovenstead.insurance.api3.repository.ClaimRepository;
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
        if (rule3Term(claim)) {
            problems.add("CLAIM_03");
        }
        if (rule4Score(claim)) {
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
        if (rule9Priority(claim)) {
            problems.add("CLAIM_09");
        }
        if (rule10RatePercent(claim)) {
            problems.add("CLAIM_10");
        }
        if (rule11Term(claim)) {
            problems.add("CLAIM_11");
        }
        if (rule12Score(claim)) {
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
        if (rule17Priority(claim)) {
            problems.add("CLAIM_17");
        }
        if (rule18RatePercent(claim)) {
            problems.add("CLAIM_18");
        }
        if (rule19Term(claim)) {
            problems.add("CLAIM_19");
        }
        if (rule20Score(claim)) {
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
        if (rule25Priority(claim)) {
            problems.add("CLAIM_25");
        }
        if (rule26RatePercent(claim)) {
            problems.add("CLAIM_26");
        }
        if (rule27Term(claim)) {
            problems.add("CLAIM_27");
        }
        if (rule28Score(claim)) {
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
        if (rule33Priority(claim)) {
            problems.add("CLAIM_33");
        }
        if (rule34RatePercent(claim)) {
            problems.add("CLAIM_34");
        }
        if (rule35Term(claim)) {
            problems.add("CLAIM_35");
        }
        if (rule36Score(claim)) {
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
        if (rule41Priority(claim)) {
            problems.add("CLAIM_41");
        }
        if (rule42RatePercent(claim)) {
            problems.add("CLAIM_42");
        }
        if (rule43Term(claim)) {
            problems.add("CLAIM_43");
        }
        if (rule44Score(claim)) {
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
        if (rule49Priority(claim)) {
            problems.add("CLAIM_49");
        }
        if (rule50RatePercent(claim)) {
            problems.add("CLAIM_50");
        }
        if (rule51Term(claim)) {
            problems.add("CLAIM_51");
        }
        if (rule52Score(claim)) {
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
        if (rule57Priority(claim)) {
            problems.add("CLAIM_57");
        }
        if (rule58RatePercent(claim)) {
            problems.add("CLAIM_58");
        }
        if (rule59Term(claim)) {
            problems.add("CLAIM_59");
        }
        if (rule60Score(claim)) {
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
        if (rule65Priority(claim)) {
            problems.add("CLAIM_65");
        }
        if (rule66RatePercent(claim)) {
            problems.add("CLAIM_66");
        }
        if (rule67Term(claim)) {
            problems.add("CLAIM_67");
        }
        if (rule68Score(claim)) {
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
        if (rule73Priority(claim)) {
            problems.add("CLAIM_73");
        }
        if (rule74RatePercent(claim)) {
            problems.add("CLAIM_74");
        }
        if (rule75Term(claim)) {
            problems.add("CLAIM_75");
        }
        if (rule76Score(claim)) {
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
        if (rule81Priority(claim)) {
            problems.add("CLAIM_81");
        }
        if (rule82RatePercent(claim)) {
            problems.add("CLAIM_82");
        }
        if (rule83Term(claim)) {
            problems.add("CLAIM_83");
        }
        if (rule84Score(claim)) {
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
        if (rule89Priority(claim)) {
            problems.add("CLAIM_89");
        }
        if (rule90RatePercent(claim)) {
            problems.add("CLAIM_90");
        }
        if (rule91Term(claim)) {
            problems.add("CLAIM_91");
        }
        if (rule92Score(claim)) {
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
        if (rule97Priority(claim)) {
            problems.add("CLAIM_97");
        }
        if (rule98RatePercent(claim)) {
            problems.add("CLAIM_98");
        }
        return problems;
    }

    /** CLAIM_01: priority >= 32. */
    boolean rule1Priority(Claim claim) {
        return claim.getPriority() >= 32;
    }

    /** CLAIM_02: ratePercent > 29.18. */
    boolean rule2RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("29.18")) > 0;
    }

    /** CLAIM_03: term > 3. */
    boolean rule3Term(Claim claim) {
        return claim.getTerm() > 3;
    }

    /** CLAIM_04: score >= 24. */
    boolean rule4Score(Claim claim) {
        return claim.getScore() >= 24;
    }

    /** CLAIM_05: limitAmount > 25000. */
    boolean rule5LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CLAIM_06: attempts >= 33. */
    boolean rule6Attempts(Claim claim) {
        return claim.getAttempts() >= 33;
    }

    /** CLAIM_07: amount >= 500. */
    boolean rule7Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CLAIM_08: feeAmount > 1000. */
    boolean rule8FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CLAIM_09: priority < 19. */
    boolean rule9Priority(Claim claim) {
        return claim.getPriority() < 19;
    }

    /** CLAIM_10: ratePercent > 13.82. */
    boolean rule10RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("13.82")) > 0;
    }

    /** CLAIM_11: term > 15. */
    boolean rule11Term(Claim claim) {
        return claim.getTerm() > 15;
    }

    /** CLAIM_12: score >= 22. */
    boolean rule12Score(Claim claim) {
        return claim.getScore() >= 22;
    }

    /** CLAIM_13: limitAmount < 2500. */
    boolean rule13LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CLAIM_14: attempts > 7. */
    boolean rule14Attempts(Claim claim) {
        return claim.getAttempts() > 7;
    }

    /** CLAIM_15: amount >= 250. */
    boolean rule15Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CLAIM_16: feeAmount < 500. */
    boolean rule16FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CLAIM_17: priority < 30. */
    boolean rule17Priority(Claim claim) {
        return claim.getPriority() < 30;
    }

    /** CLAIM_18: ratePercent >= 22.55. */
    boolean rule18RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("22.55")) >= 0;
    }

    /** CLAIM_19: term < 27. */
    boolean rule19Term(Claim claim) {
        return claim.getTerm() < 27;
    }

    /** CLAIM_20: score > 30. */
    boolean rule20Score(Claim claim) {
        return claim.getScore() > 30;
    }

    /** CLAIM_21: limitAmount >= 250. */
    boolean rule21LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CLAIM_22: attempts > 6. */
    boolean rule22Attempts(Claim claim) {
        return claim.getAttempts() > 6;
    }

    /** CLAIM_23: amount >= 10000. */
    boolean rule23Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CLAIM_24: feeAmount < 500. */
    boolean rule24FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CLAIM_25: priority >= 5. */
    boolean rule25Priority(Claim claim) {
        return claim.getPriority() >= 5;
    }

    /** CLAIM_26: ratePercent < 26.14. */
    boolean rule26RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("26.14")) < 0;
    }

    /** CLAIM_27: term > 36. */
    boolean rule27Term(Claim claim) {
        return claim.getTerm() > 36;
    }

    /** CLAIM_28: score < 35. */
    boolean rule28Score(Claim claim) {
        return claim.getScore() < 35;
    }

    /** CLAIM_29: limitAmount < 500. */
    boolean rule29LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CLAIM_30: attempts > 18. */
    boolean rule30Attempts(Claim claim) {
        return claim.getAttempts() > 18;
    }

    /** CLAIM_31: amount >= 25000. */
    boolean rule31Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CLAIM_32: feeAmount < 2500. */
    boolean rule32FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CLAIM_33: priority >= 29. */
    boolean rule33Priority(Claim claim) {
        return claim.getPriority() >= 29;
    }

    /** CLAIM_34: ratePercent > 19.7. */
    boolean rule34RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("19.7")) > 0;
    }

    /** CLAIM_35: term >= 9. */
    boolean rule35Term(Claim claim) {
        return claim.getTerm() >= 9;
    }

    /** CLAIM_36: score >= 8. */
    boolean rule36Score(Claim claim) {
        return claim.getScore() >= 8;
    }

    /** CLAIM_37: limitAmount < 5000. */
    boolean rule37LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CLAIM_38: attempts < 40. */
    boolean rule38Attempts(Claim claim) {
        return claim.getAttempts() < 40;
    }

    /** CLAIM_39: amount >= 25000. */
    boolean rule39Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CLAIM_40: feeAmount < 5000. */
    boolean rule40FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CLAIM_41: priority > 30. */
    boolean rule41Priority(Claim claim) {
        return claim.getPriority() > 30;
    }

    /** CLAIM_42: ratePercent >= 22.19. */
    boolean rule42RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("22.19")) >= 0;
    }

    /** CLAIM_43: term > 2. */
    boolean rule43Term(Claim claim) {
        return claim.getTerm() > 2;
    }

    /** CLAIM_44: score < 38. */
    boolean rule44Score(Claim claim) {
        return claim.getScore() < 38;
    }

    /** CLAIM_45: limitAmount >= 2500. */
    boolean rule45LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CLAIM_46: attempts >= 39. */
    boolean rule46Attempts(Claim claim) {
        return claim.getAttempts() >= 39;
    }

    /** CLAIM_47: amount > 500. */
    boolean rule47Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CLAIM_48: feeAmount < 1000. */
    boolean rule48FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CLAIM_49: priority < 6. */
    boolean rule49Priority(Claim claim) {
        return claim.getPriority() < 6;
    }

    /** CLAIM_50: ratePercent < 3.93. */
    boolean rule50RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("3.93")) < 0;
    }

    /** CLAIM_51: term > 19. */
    boolean rule51Term(Claim claim) {
        return claim.getTerm() > 19;
    }

    /** CLAIM_52: score >= 17. */
    boolean rule52Score(Claim claim) {
        return claim.getScore() >= 17;
    }

    /** CLAIM_53: limitAmount >= 2500. */
    boolean rule53LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CLAIM_54: attempts >= 11. */
    boolean rule54Attempts(Claim claim) {
        return claim.getAttempts() >= 11;
    }

    /** CLAIM_55: amount > 1000. */
    boolean rule55Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CLAIM_56: feeAmount > 2500. */
    boolean rule56FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CLAIM_57: priority < 31. */
    boolean rule57Priority(Claim claim) {
        return claim.getPriority() < 31;
    }

    /** CLAIM_58: ratePercent >= 12.57. */
    boolean rule58RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("12.57")) >= 0;
    }

    /** CLAIM_59: term < 16. */
    boolean rule59Term(Claim claim) {
        return claim.getTerm() < 16;
    }

    /** CLAIM_60: score >= 3. */
    boolean rule60Score(Claim claim) {
        return claim.getScore() >= 3;
    }

    /** CLAIM_61: limitAmount > 25000. */
    boolean rule61LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CLAIM_62: attempts > 11. */
    boolean rule62Attempts(Claim claim) {
        return claim.getAttempts() > 11;
    }

    /** CLAIM_63: amount > 250. */
    boolean rule63Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CLAIM_64: feeAmount < 500. */
    boolean rule64FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CLAIM_65: priority >= 28. */
    boolean rule65Priority(Claim claim) {
        return claim.getPriority() >= 28;
    }

    /** CLAIM_66: ratePercent >= 10.9. */
    boolean rule66RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("10.9")) >= 0;
    }

    /** CLAIM_67: term > 23. */
    boolean rule67Term(Claim claim) {
        return claim.getTerm() > 23;
    }

    /** CLAIM_68: score < 34. */
    boolean rule68Score(Claim claim) {
        return claim.getScore() < 34;
    }

    /** CLAIM_69: limitAmount > 2500. */
    boolean rule69LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CLAIM_70: attempts < 23. */
    boolean rule70Attempts(Claim claim) {
        return claim.getAttempts() < 23;
    }

    /** CLAIM_71: amount > 1000. */
    boolean rule71Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CLAIM_72: feeAmount >= 25000. */
    boolean rule72FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CLAIM_73: priority >= 12. */
    boolean rule73Priority(Claim claim) {
        return claim.getPriority() >= 12;
    }

    /** CLAIM_74: ratePercent < 1.09. */
    boolean rule74RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("1.09")) < 0;
    }

    /** CLAIM_75: term >= 22. */
    boolean rule75Term(Claim claim) {
        return claim.getTerm() >= 22;
    }

    /** CLAIM_76: score < 36. */
    boolean rule76Score(Claim claim) {
        return claim.getScore() < 36;
    }

    /** CLAIM_77: limitAmount > 2500. */
    boolean rule77LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CLAIM_78: attempts < 8. */
    boolean rule78Attempts(Claim claim) {
        return claim.getAttempts() < 8;
    }

    /** CLAIM_79: amount < 25000. */
    boolean rule79Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CLAIM_80: feeAmount >= 5000. */
    boolean rule80FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CLAIM_81: priority > 17. */
    boolean rule81Priority(Claim claim) {
        return claim.getPriority() > 17;
    }

    /** CLAIM_82: ratePercent >= 20.86. */
    boolean rule82RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("20.86")) >= 0;
    }

    /** CLAIM_83: term < 9. */
    boolean rule83Term(Claim claim) {
        return claim.getTerm() < 9;
    }

    /** CLAIM_84: score >= 6. */
    boolean rule84Score(Claim claim) {
        return claim.getScore() >= 6;
    }

    /** CLAIM_85: limitAmount > 25000. */
    boolean rule85LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CLAIM_86: attempts > 4. */
    boolean rule86Attempts(Claim claim) {
        return claim.getAttempts() > 4;
    }

    /** CLAIM_87: amount > 5000. */
    boolean rule87Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CLAIM_88: feeAmount > 250. */
    boolean rule88FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CLAIM_89: priority < 11. */
    boolean rule89Priority(Claim claim) {
        return claim.getPriority() < 11;
    }

    /** CLAIM_90: ratePercent > 21.34. */
    boolean rule90RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("21.34")) > 0;
    }

    /** CLAIM_91: term > 4. */
    boolean rule91Term(Claim claim) {
        return claim.getTerm() > 4;
    }

    /** CLAIM_92: score >= 22. */
    boolean rule92Score(Claim claim) {
        return claim.getScore() >= 22;
    }

    /** CLAIM_93: limitAmount < 25000. */
    boolean rule93LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CLAIM_94: attempts >= 25. */
    boolean rule94Attempts(Claim claim) {
        return claim.getAttempts() >= 25;
    }

    /** CLAIM_95: amount >= 500. */
    boolean rule95Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CLAIM_96: feeAmount < 10000. */
    boolean rule96FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CLAIM_97: priority > 36. */
    boolean rule97Priority(Claim claim) {
        return claim.getPriority() > 36;
    }

    /** CLAIM_98: ratePercent > 5.33. */
    boolean rule98RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("5.33")) > 0;
    }
}

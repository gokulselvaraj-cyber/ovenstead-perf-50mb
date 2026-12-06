package com.ovenstead.insurance.events2.service;

import com.ovenstead.insurance.events2.domain.Claim;
import com.ovenstead.insurance.events2.repository.ClaimRepository;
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
        if (rule3Term(claim)) {
            problems.add("CLAIM_03");
        }
        if (rule4Score(claim)) {
            problems.add("CLAIM_04");
        }
        if (rule5Priority(claim)) {
            problems.add("CLAIM_05");
        }
        if (rule6LimitAmount(claim)) {
            problems.add("CLAIM_06");
        }
        if (rule7RatePercent(claim)) {
            problems.add("CLAIM_07");
        }
        if (rule8Attempts(claim)) {
            problems.add("CLAIM_08");
        }
        if (rule9FeeAmount(claim)) {
            problems.add("CLAIM_09");
        }
        if (rule10Amount(claim)) {
            problems.add("CLAIM_10");
        }
        if (rule11Term(claim)) {
            problems.add("CLAIM_11");
        }
        if (rule12Score(claim)) {
            problems.add("CLAIM_12");
        }
        if (rule13Priority(claim)) {
            problems.add("CLAIM_13");
        }
        if (rule14LimitAmount(claim)) {
            problems.add("CLAIM_14");
        }
        if (rule15RatePercent(claim)) {
            problems.add("CLAIM_15");
        }
        if (rule16Attempts(claim)) {
            problems.add("CLAIM_16");
        }
        if (rule17FeeAmount(claim)) {
            problems.add("CLAIM_17");
        }
        if (rule18Amount(claim)) {
            problems.add("CLAIM_18");
        }
        if (rule19Term(claim)) {
            problems.add("CLAIM_19");
        }
        if (rule20Score(claim)) {
            problems.add("CLAIM_20");
        }
        if (rule21Priority(claim)) {
            problems.add("CLAIM_21");
        }
        if (rule22LimitAmount(claim)) {
            problems.add("CLAIM_22");
        }
        if (rule23RatePercent(claim)) {
            problems.add("CLAIM_23");
        }
        if (rule24Attempts(claim)) {
            problems.add("CLAIM_24");
        }
        if (rule25FeeAmount(claim)) {
            problems.add("CLAIM_25");
        }
        if (rule26Amount(claim)) {
            problems.add("CLAIM_26");
        }
        if (rule27Term(claim)) {
            problems.add("CLAIM_27");
        }
        if (rule28Score(claim)) {
            problems.add("CLAIM_28");
        }
        if (rule29Priority(claim)) {
            problems.add("CLAIM_29");
        }
        if (rule30LimitAmount(claim)) {
            problems.add("CLAIM_30");
        }
        if (rule31RatePercent(claim)) {
            problems.add("CLAIM_31");
        }
        if (rule32Attempts(claim)) {
            problems.add("CLAIM_32");
        }
        if (rule33FeeAmount(claim)) {
            problems.add("CLAIM_33");
        }
        if (rule34Amount(claim)) {
            problems.add("CLAIM_34");
        }
        if (rule35Term(claim)) {
            problems.add("CLAIM_35");
        }
        if (rule36Score(claim)) {
            problems.add("CLAIM_36");
        }
        if (rule37Priority(claim)) {
            problems.add("CLAIM_37");
        }
        if (rule38LimitAmount(claim)) {
            problems.add("CLAIM_38");
        }
        if (rule39RatePercent(claim)) {
            problems.add("CLAIM_39");
        }
        if (rule40Attempts(claim)) {
            problems.add("CLAIM_40");
        }
        if (rule41FeeAmount(claim)) {
            problems.add("CLAIM_41");
        }
        if (rule42Amount(claim)) {
            problems.add("CLAIM_42");
        }
        if (rule43Term(claim)) {
            problems.add("CLAIM_43");
        }
        if (rule44Score(claim)) {
            problems.add("CLAIM_44");
        }
        if (rule45Priority(claim)) {
            problems.add("CLAIM_45");
        }
        if (rule46LimitAmount(claim)) {
            problems.add("CLAIM_46");
        }
        if (rule47RatePercent(claim)) {
            problems.add("CLAIM_47");
        }
        if (rule48Attempts(claim)) {
            problems.add("CLAIM_48");
        }
        if (rule49FeeAmount(claim)) {
            problems.add("CLAIM_49");
        }
        if (rule50Amount(claim)) {
            problems.add("CLAIM_50");
        }
        if (rule51Term(claim)) {
            problems.add("CLAIM_51");
        }
        if (rule52Score(claim)) {
            problems.add("CLAIM_52");
        }
        if (rule53Priority(claim)) {
            problems.add("CLAIM_53");
        }
        if (rule54LimitAmount(claim)) {
            problems.add("CLAIM_54");
        }
        if (rule55RatePercent(claim)) {
            problems.add("CLAIM_55");
        }
        if (rule56Attempts(claim)) {
            problems.add("CLAIM_56");
        }
        if (rule57FeeAmount(claim)) {
            problems.add("CLAIM_57");
        }
        if (rule58Amount(claim)) {
            problems.add("CLAIM_58");
        }
        if (rule59Term(claim)) {
            problems.add("CLAIM_59");
        }
        if (rule60Score(claim)) {
            problems.add("CLAIM_60");
        }
        if (rule61Priority(claim)) {
            problems.add("CLAIM_61");
        }
        if (rule62LimitAmount(claim)) {
            problems.add("CLAIM_62");
        }
        if (rule63RatePercent(claim)) {
            problems.add("CLAIM_63");
        }
        if (rule64Attempts(claim)) {
            problems.add("CLAIM_64");
        }
        if (rule65FeeAmount(claim)) {
            problems.add("CLAIM_65");
        }
        if (rule66Amount(claim)) {
            problems.add("CLAIM_66");
        }
        if (rule67Term(claim)) {
            problems.add("CLAIM_67");
        }
        if (rule68Score(claim)) {
            problems.add("CLAIM_68");
        }
        if (rule69Priority(claim)) {
            problems.add("CLAIM_69");
        }
        if (rule70LimitAmount(claim)) {
            problems.add("CLAIM_70");
        }
        if (rule71RatePercent(claim)) {
            problems.add("CLAIM_71");
        }
        if (rule72Attempts(claim)) {
            problems.add("CLAIM_72");
        }
        if (rule73FeeAmount(claim)) {
            problems.add("CLAIM_73");
        }
        if (rule74Amount(claim)) {
            problems.add("CLAIM_74");
        }
        if (rule75Term(claim)) {
            problems.add("CLAIM_75");
        }
        if (rule76Score(claim)) {
            problems.add("CLAIM_76");
        }
        if (rule77Priority(claim)) {
            problems.add("CLAIM_77");
        }
        if (rule78LimitAmount(claim)) {
            problems.add("CLAIM_78");
        }
        if (rule79RatePercent(claim)) {
            problems.add("CLAIM_79");
        }
        if (rule80Attempts(claim)) {
            problems.add("CLAIM_80");
        }
        if (rule81FeeAmount(claim)) {
            problems.add("CLAIM_81");
        }
        if (rule82Amount(claim)) {
            problems.add("CLAIM_82");
        }
        if (rule83Term(claim)) {
            problems.add("CLAIM_83");
        }
        if (rule84Score(claim)) {
            problems.add("CLAIM_84");
        }
        if (rule85Priority(claim)) {
            problems.add("CLAIM_85");
        }
        if (rule86LimitAmount(claim)) {
            problems.add("CLAIM_86");
        }
        if (rule87RatePercent(claim)) {
            problems.add("CLAIM_87");
        }
        if (rule88Attempts(claim)) {
            problems.add("CLAIM_88");
        }
        if (rule89FeeAmount(claim)) {
            problems.add("CLAIM_89");
        }
        if (rule90Amount(claim)) {
            problems.add("CLAIM_90");
        }
        if (rule91Term(claim)) {
            problems.add("CLAIM_91");
        }
        if (rule92Score(claim)) {
            problems.add("CLAIM_92");
        }
        if (rule93Priority(claim)) {
            problems.add("CLAIM_93");
        }
        if (rule94LimitAmount(claim)) {
            problems.add("CLAIM_94");
        }
        if (rule95RatePercent(claim)) {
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

    /** CLAIM_01: feeAmount < 250. */
    boolean rule1FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CLAIM_02: amount > 10000. */
    boolean rule2Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CLAIM_03: term >= 31. */
    boolean rule3Term(Claim claim) {
        return claim.getTerm() >= 31;
    }

    /** CLAIM_04: score >= 32. */
    boolean rule4Score(Claim claim) {
        return claim.getScore() >= 32;
    }

    /** CLAIM_05: priority > 12. */
    boolean rule5Priority(Claim claim) {
        return claim.getPriority() > 12;
    }

    /** CLAIM_06: limitAmount > 1000. */
    boolean rule6LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CLAIM_07: ratePercent > 7.32. */
    boolean rule7RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("7.32")) > 0;
    }

    /** CLAIM_08: attempts > 40. */
    boolean rule8Attempts(Claim claim) {
        return claim.getAttempts() > 40;
    }

    /** CLAIM_09: feeAmount >= 250. */
    boolean rule9FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CLAIM_10: amount < 5000. */
    boolean rule10Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CLAIM_11: term >= 8. */
    boolean rule11Term(Claim claim) {
        return claim.getTerm() >= 8;
    }

    /** CLAIM_12: score < 11. */
    boolean rule12Score(Claim claim) {
        return claim.getScore() < 11;
    }

    /** CLAIM_13: priority > 8. */
    boolean rule13Priority(Claim claim) {
        return claim.getPriority() > 8;
    }

    /** CLAIM_14: limitAmount >= 2500. */
    boolean rule14LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CLAIM_15: ratePercent < 12.24. */
    boolean rule15RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("12.24")) < 0;
    }

    /** CLAIM_16: attempts >= 27. */
    boolean rule16Attempts(Claim claim) {
        return claim.getAttempts() >= 27;
    }

    /** CLAIM_17: feeAmount > 250. */
    boolean rule17FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CLAIM_18: amount > 5000. */
    boolean rule18Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CLAIM_19: term > 10. */
    boolean rule19Term(Claim claim) {
        return claim.getTerm() > 10;
    }

    /** CLAIM_20: score < 21. */
    boolean rule20Score(Claim claim) {
        return claim.getScore() < 21;
    }

    /** CLAIM_21: priority > 19. */
    boolean rule21Priority(Claim claim) {
        return claim.getPriority() > 19;
    }

    /** CLAIM_22: limitAmount < 5000. */
    boolean rule22LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CLAIM_23: ratePercent < 22.25. */
    boolean rule23RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("22.25")) < 0;
    }

    /** CLAIM_24: attempts > 15. */
    boolean rule24Attempts(Claim claim) {
        return claim.getAttempts() > 15;
    }

    /** CLAIM_25: feeAmount >= 10000. */
    boolean rule25FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CLAIM_26: amount > 250. */
    boolean rule26Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CLAIM_27: term > 14. */
    boolean rule27Term(Claim claim) {
        return claim.getTerm() > 14;
    }

    /** CLAIM_28: score > 34. */
    boolean rule28Score(Claim claim) {
        return claim.getScore() > 34;
    }

    /** CLAIM_29: priority >= 19. */
    boolean rule29Priority(Claim claim) {
        return claim.getPriority() >= 19;
    }

    /** CLAIM_30: limitAmount >= 2500. */
    boolean rule30LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CLAIM_31: ratePercent < 9.94. */
    boolean rule31RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("9.94")) < 0;
    }

    /** CLAIM_32: attempts > 4. */
    boolean rule32Attempts(Claim claim) {
        return claim.getAttempts() > 4;
    }

    /** CLAIM_33: feeAmount < 500. */
    boolean rule33FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CLAIM_34: amount >= 25000. */
    boolean rule34Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CLAIM_35: term < 10. */
    boolean rule35Term(Claim claim) {
        return claim.getTerm() < 10;
    }

    /** CLAIM_36: score >= 14. */
    boolean rule36Score(Claim claim) {
        return claim.getScore() >= 14;
    }

    /** CLAIM_37: priority < 15. */
    boolean rule37Priority(Claim claim) {
        return claim.getPriority() < 15;
    }

    /** CLAIM_38: limitAmount >= 250. */
    boolean rule38LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CLAIM_39: ratePercent >= 13.16. */
    boolean rule39RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("13.16")) >= 0;
    }

    /** CLAIM_40: attempts > 13. */
    boolean rule40Attempts(Claim claim) {
        return claim.getAttempts() > 13;
    }

    /** CLAIM_41: feeAmount > 250. */
    boolean rule41FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CLAIM_42: amount < 250. */
    boolean rule42Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CLAIM_43: term > 28. */
    boolean rule43Term(Claim claim) {
        return claim.getTerm() > 28;
    }

    /** CLAIM_44: score > 2. */
    boolean rule44Score(Claim claim) {
        return claim.getScore() > 2;
    }

    /** CLAIM_45: priority < 29. */
    boolean rule45Priority(Claim claim) {
        return claim.getPriority() < 29;
    }

    /** CLAIM_46: limitAmount >= 500. */
    boolean rule46LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CLAIM_47: ratePercent < 8.0. */
    boolean rule47RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("8.0")) < 0;
    }

    /** CLAIM_48: attempts >= 23. */
    boolean rule48Attempts(Claim claim) {
        return claim.getAttempts() >= 23;
    }

    /** CLAIM_49: feeAmount > 1000. */
    boolean rule49FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CLAIM_50: amount < 2500. */
    boolean rule50Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CLAIM_51: term > 16. */
    boolean rule51Term(Claim claim) {
        return claim.getTerm() > 16;
    }

    /** CLAIM_52: score >= 20. */
    boolean rule52Score(Claim claim) {
        return claim.getScore() >= 20;
    }

    /** CLAIM_53: priority >= 13. */
    boolean rule53Priority(Claim claim) {
        return claim.getPriority() >= 13;
    }

    /** CLAIM_54: limitAmount >= 2500. */
    boolean rule54LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CLAIM_55: ratePercent < 4.06. */
    boolean rule55RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("4.06")) < 0;
    }

    /** CLAIM_56: attempts >= 7. */
    boolean rule56Attempts(Claim claim) {
        return claim.getAttempts() >= 7;
    }

    /** CLAIM_57: feeAmount >= 500. */
    boolean rule57FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CLAIM_58: amount >= 250. */
    boolean rule58Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CLAIM_59: term > 24. */
    boolean rule59Term(Claim claim) {
        return claim.getTerm() > 24;
    }

    /** CLAIM_60: score < 11. */
    boolean rule60Score(Claim claim) {
        return claim.getScore() < 11;
    }

    /** CLAIM_61: priority > 17. */
    boolean rule61Priority(Claim claim) {
        return claim.getPriority() > 17;
    }

    /** CLAIM_62: limitAmount < 5000. */
    boolean rule62LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CLAIM_63: ratePercent >= 8.8. */
    boolean rule63RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("8.8")) >= 0;
    }

    /** CLAIM_64: attempts > 23. */
    boolean rule64Attempts(Claim claim) {
        return claim.getAttempts() > 23;
    }

    /** CLAIM_65: feeAmount > 1000. */
    boolean rule65FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CLAIM_66: amount > 2500. */
    boolean rule66Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CLAIM_67: term > 39. */
    boolean rule67Term(Claim claim) {
        return claim.getTerm() > 39;
    }

    /** CLAIM_68: score < 31. */
    boolean rule68Score(Claim claim) {
        return claim.getScore() < 31;
    }

    /** CLAIM_69: priority >= 31. */
    boolean rule69Priority(Claim claim) {
        return claim.getPriority() >= 31;
    }

    /** CLAIM_70: limitAmount < 500. */
    boolean rule70LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CLAIM_71: ratePercent < 1.09. */
    boolean rule71RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("1.09")) < 0;
    }

    /** CLAIM_72: attempts >= 9. */
    boolean rule72Attempts(Claim claim) {
        return claim.getAttempts() >= 9;
    }

    /** CLAIM_73: feeAmount > 250. */
    boolean rule73FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CLAIM_74: amount < 1000. */
    boolean rule74Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CLAIM_75: term >= 38. */
    boolean rule75Term(Claim claim) {
        return claim.getTerm() >= 38;
    }

    /** CLAIM_76: score >= 20. */
    boolean rule76Score(Claim claim) {
        return claim.getScore() >= 20;
    }

    /** CLAIM_77: priority >= 3. */
    boolean rule77Priority(Claim claim) {
        return claim.getPriority() >= 3;
    }

    /** CLAIM_78: limitAmount < 250. */
    boolean rule78LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CLAIM_79: ratePercent < 2.8. */
    boolean rule79RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("2.8")) < 0;
    }

    /** CLAIM_80: attempts < 39. */
    boolean rule80Attempts(Claim claim) {
        return claim.getAttempts() < 39;
    }

    /** CLAIM_81: feeAmount > 25000. */
    boolean rule81FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CLAIM_82: amount > 10000. */
    boolean rule82Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CLAIM_83: term < 14. */
    boolean rule83Term(Claim claim) {
        return claim.getTerm() < 14;
    }

    /** CLAIM_84: score >= 4. */
    boolean rule84Score(Claim claim) {
        return claim.getScore() >= 4;
    }

    /** CLAIM_85: priority > 2. */
    boolean rule85Priority(Claim claim) {
        return claim.getPriority() > 2;
    }

    /** CLAIM_86: limitAmount < 500. */
    boolean rule86LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CLAIM_87: ratePercent < 3.05. */
    boolean rule87RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("3.05")) < 0;
    }

    /** CLAIM_88: attempts >= 30. */
    boolean rule88Attempts(Claim claim) {
        return claim.getAttempts() >= 30;
    }

    /** CLAIM_89: feeAmount < 1000. */
    boolean rule89FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CLAIM_90: amount < 5000. */
    boolean rule90Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CLAIM_91: term >= 14. */
    boolean rule91Term(Claim claim) {
        return claim.getTerm() >= 14;
    }

    /** CLAIM_92: score >= 23. */
    boolean rule92Score(Claim claim) {
        return claim.getScore() >= 23;
    }

    /** CLAIM_93: priority < 4. */
    boolean rule93Priority(Claim claim) {
        return claim.getPriority() < 4;
    }

    /** CLAIM_94: limitAmount > 1000. */
    boolean rule94LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CLAIM_95: ratePercent > 27.68. */
    boolean rule95RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("27.68")) > 0;
    }

    /** CLAIM_96: attempts > 27. */
    boolean rule96Attempts(Claim claim) {
        return claim.getAttempts() > 27;
    }

    /** CLAIM_97: feeAmount < 5000. */
    boolean rule97FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }
}

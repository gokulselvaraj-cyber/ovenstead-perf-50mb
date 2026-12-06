package com.ovenstead.insurance.rules.service;

import com.ovenstead.insurance.rules.domain.Claim;
import com.ovenstead.insurance.rules.repository.ClaimRepository;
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
        if (rule3FeeAmount(claim)) {
            problems.add("CLAIM_03");
        }
        if (rule4LimitAmount(claim)) {
            problems.add("CLAIM_04");
        }
        if (rule5RatePercent(claim)) {
            problems.add("CLAIM_05");
        }
        if (rule6Attempts(claim)) {
            problems.add("CLAIM_06");
        }
        if (rule7Amount(claim)) {
            problems.add("CLAIM_07");
        }
        if (rule8Priority(claim)) {
            problems.add("CLAIM_08");
        }
        if (rule9Score(claim)) {
            problems.add("CLAIM_09");
        }
        if (rule10Term(claim)) {
            problems.add("CLAIM_10");
        }
        if (rule11FeeAmount(claim)) {
            problems.add("CLAIM_11");
        }
        if (rule12LimitAmount(claim)) {
            problems.add("CLAIM_12");
        }
        if (rule13RatePercent(claim)) {
            problems.add("CLAIM_13");
        }
        if (rule14Attempts(claim)) {
            problems.add("CLAIM_14");
        }
        if (rule15Amount(claim)) {
            problems.add("CLAIM_15");
        }
        if (rule16Priority(claim)) {
            problems.add("CLAIM_16");
        }
        if (rule17Score(claim)) {
            problems.add("CLAIM_17");
        }
        if (rule18Term(claim)) {
            problems.add("CLAIM_18");
        }
        if (rule19FeeAmount(claim)) {
            problems.add("CLAIM_19");
        }
        if (rule20LimitAmount(claim)) {
            problems.add("CLAIM_20");
        }
        if (rule21RatePercent(claim)) {
            problems.add("CLAIM_21");
        }
        if (rule22Attempts(claim)) {
            problems.add("CLAIM_22");
        }
        if (rule23Amount(claim)) {
            problems.add("CLAIM_23");
        }
        if (rule24Priority(claim)) {
            problems.add("CLAIM_24");
        }
        if (rule25Score(claim)) {
            problems.add("CLAIM_25");
        }
        if (rule26Term(claim)) {
            problems.add("CLAIM_26");
        }
        if (rule27FeeAmount(claim)) {
            problems.add("CLAIM_27");
        }
        if (rule28LimitAmount(claim)) {
            problems.add("CLAIM_28");
        }
        if (rule29RatePercent(claim)) {
            problems.add("CLAIM_29");
        }
        if (rule30Attempts(claim)) {
            problems.add("CLAIM_30");
        }
        if (rule31Amount(claim)) {
            problems.add("CLAIM_31");
        }
        if (rule32Priority(claim)) {
            problems.add("CLAIM_32");
        }
        if (rule33Score(claim)) {
            problems.add("CLAIM_33");
        }
        if (rule34Term(claim)) {
            problems.add("CLAIM_34");
        }
        if (rule35FeeAmount(claim)) {
            problems.add("CLAIM_35");
        }
        if (rule36LimitAmount(claim)) {
            problems.add("CLAIM_36");
        }
        if (rule37RatePercent(claim)) {
            problems.add("CLAIM_37");
        }
        if (rule38Attempts(claim)) {
            problems.add("CLAIM_38");
        }
        if (rule39Amount(claim)) {
            problems.add("CLAIM_39");
        }
        if (rule40Priority(claim)) {
            problems.add("CLAIM_40");
        }
        if (rule41Score(claim)) {
            problems.add("CLAIM_41");
        }
        if (rule42Term(claim)) {
            problems.add("CLAIM_42");
        }
        if (rule43FeeAmount(claim)) {
            problems.add("CLAIM_43");
        }
        if (rule44LimitAmount(claim)) {
            problems.add("CLAIM_44");
        }
        if (rule45RatePercent(claim)) {
            problems.add("CLAIM_45");
        }
        if (rule46Attempts(claim)) {
            problems.add("CLAIM_46");
        }
        if (rule47Amount(claim)) {
            problems.add("CLAIM_47");
        }
        if (rule48Priority(claim)) {
            problems.add("CLAIM_48");
        }
        if (rule49Score(claim)) {
            problems.add("CLAIM_49");
        }
        if (rule50Term(claim)) {
            problems.add("CLAIM_50");
        }
        if (rule51FeeAmount(claim)) {
            problems.add("CLAIM_51");
        }
        if (rule52LimitAmount(claim)) {
            problems.add("CLAIM_52");
        }
        if (rule53RatePercent(claim)) {
            problems.add("CLAIM_53");
        }
        if (rule54Attempts(claim)) {
            problems.add("CLAIM_54");
        }
        if (rule55Amount(claim)) {
            problems.add("CLAIM_55");
        }
        if (rule56Priority(claim)) {
            problems.add("CLAIM_56");
        }
        if (rule57Score(claim)) {
            problems.add("CLAIM_57");
        }
        if (rule58Term(claim)) {
            problems.add("CLAIM_58");
        }
        if (rule59FeeAmount(claim)) {
            problems.add("CLAIM_59");
        }
        if (rule60LimitAmount(claim)) {
            problems.add("CLAIM_60");
        }
        if (rule61RatePercent(claim)) {
            problems.add("CLAIM_61");
        }
        if (rule62Attempts(claim)) {
            problems.add("CLAIM_62");
        }
        if (rule63Amount(claim)) {
            problems.add("CLAIM_63");
        }
        if (rule64Priority(claim)) {
            problems.add("CLAIM_64");
        }
        if (rule65Score(claim)) {
            problems.add("CLAIM_65");
        }
        if (rule66Term(claim)) {
            problems.add("CLAIM_66");
        }
        if (rule67FeeAmount(claim)) {
            problems.add("CLAIM_67");
        }
        if (rule68LimitAmount(claim)) {
            problems.add("CLAIM_68");
        }
        if (rule69RatePercent(claim)) {
            problems.add("CLAIM_69");
        }
        if (rule70Attempts(claim)) {
            problems.add("CLAIM_70");
        }
        if (rule71Amount(claim)) {
            problems.add("CLAIM_71");
        }
        if (rule72Priority(claim)) {
            problems.add("CLAIM_72");
        }
        if (rule73Score(claim)) {
            problems.add("CLAIM_73");
        }
        if (rule74Term(claim)) {
            problems.add("CLAIM_74");
        }
        if (rule75FeeAmount(claim)) {
            problems.add("CLAIM_75");
        }
        if (rule76LimitAmount(claim)) {
            problems.add("CLAIM_76");
        }
        if (rule77RatePercent(claim)) {
            problems.add("CLAIM_77");
        }
        if (rule78Attempts(claim)) {
            problems.add("CLAIM_78");
        }
        if (rule79Amount(claim)) {
            problems.add("CLAIM_79");
        }
        if (rule80Priority(claim)) {
            problems.add("CLAIM_80");
        }
        if (rule81Score(claim)) {
            problems.add("CLAIM_81");
        }
        if (rule82Term(claim)) {
            problems.add("CLAIM_82");
        }
        if (rule83FeeAmount(claim)) {
            problems.add("CLAIM_83");
        }
        if (rule84LimitAmount(claim)) {
            problems.add("CLAIM_84");
        }
        if (rule85RatePercent(claim)) {
            problems.add("CLAIM_85");
        }
        if (rule86Attempts(claim)) {
            problems.add("CLAIM_86");
        }
        if (rule87Amount(claim)) {
            problems.add("CLAIM_87");
        }
        if (rule88Priority(claim)) {
            problems.add("CLAIM_88");
        }
        if (rule89Score(claim)) {
            problems.add("CLAIM_89");
        }
        if (rule90Term(claim)) {
            problems.add("CLAIM_90");
        }
        if (rule91FeeAmount(claim)) {
            problems.add("CLAIM_91");
        }
        if (rule92LimitAmount(claim)) {
            problems.add("CLAIM_92");
        }
        if (rule93RatePercent(claim)) {
            problems.add("CLAIM_93");
        }
        if (rule94Attempts(claim)) {
            problems.add("CLAIM_94");
        }
        if (rule95Amount(claim)) {
            problems.add("CLAIM_95");
        }
        if (rule96Priority(claim)) {
            problems.add("CLAIM_96");
        }
        if (rule97Score(claim)) {
            problems.add("CLAIM_97");
        }
        return problems;
    }

    /** CLAIM_01: score >= 37. */
    boolean rule1Score(Claim claim) {
        return claim.getScore() >= 37;
    }

    /** CLAIM_02: term > 22. */
    boolean rule2Term(Claim claim) {
        return claim.getTerm() > 22;
    }

    /** CLAIM_03: feeAmount < 5000. */
    boolean rule3FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CLAIM_04: limitAmount >= 25000. */
    boolean rule4LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CLAIM_05: ratePercent < 17.65. */
    boolean rule5RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("17.65")) < 0;
    }

    /** CLAIM_06: attempts >= 22. */
    boolean rule6Attempts(Claim claim) {
        return claim.getAttempts() >= 22;
    }

    /** CLAIM_07: amount >= 1000. */
    boolean rule7Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CLAIM_08: priority >= 23. */
    boolean rule8Priority(Claim claim) {
        return claim.getPriority() >= 23;
    }

    /** CLAIM_09: score < 24. */
    boolean rule9Score(Claim claim) {
        return claim.getScore() < 24;
    }

    /** CLAIM_10: term >= 10. */
    boolean rule10Term(Claim claim) {
        return claim.getTerm() >= 10;
    }

    /** CLAIM_11: feeAmount < 1000. */
    boolean rule11FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CLAIM_12: limitAmount > 1000. */
    boolean rule12LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CLAIM_13: ratePercent < 14.94. */
    boolean rule13RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("14.94")) < 0;
    }

    /** CLAIM_14: attempts < 37. */
    boolean rule14Attempts(Claim claim) {
        return claim.getAttempts() < 37;
    }

    /** CLAIM_15: amount < 500. */
    boolean rule15Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CLAIM_16: priority > 29. */
    boolean rule16Priority(Claim claim) {
        return claim.getPriority() > 29;
    }

    /** CLAIM_17: score < 40. */
    boolean rule17Score(Claim claim) {
        return claim.getScore() < 40;
    }

    /** CLAIM_18: term >= 10. */
    boolean rule18Term(Claim claim) {
        return claim.getTerm() >= 10;
    }

    /** CLAIM_19: feeAmount >= 250. */
    boolean rule19FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CLAIM_20: limitAmount > 2500. */
    boolean rule20LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CLAIM_21: ratePercent > 9.86. */
    boolean rule21RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("9.86")) > 0;
    }

    /** CLAIM_22: attempts > 6. */
    boolean rule22Attempts(Claim claim) {
        return claim.getAttempts() > 6;
    }

    /** CLAIM_23: amount > 25000. */
    boolean rule23Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CLAIM_24: priority >= 5. */
    boolean rule24Priority(Claim claim) {
        return claim.getPriority() >= 5;
    }

    /** CLAIM_25: score < 15. */
    boolean rule25Score(Claim claim) {
        return claim.getScore() < 15;
    }

    /** CLAIM_26: term >= 21. */
    boolean rule26Term(Claim claim) {
        return claim.getTerm() >= 21;
    }

    /** CLAIM_27: feeAmount >= 1000. */
    boolean rule27FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CLAIM_28: limitAmount >= 500. */
    boolean rule28LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CLAIM_29: ratePercent < 16.27. */
    boolean rule29RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("16.27")) < 0;
    }

    /** CLAIM_30: attempts >= 36. */
    boolean rule30Attempts(Claim claim) {
        return claim.getAttempts() >= 36;
    }

    /** CLAIM_31: amount < 10000. */
    boolean rule31Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CLAIM_32: priority < 17. */
    boolean rule32Priority(Claim claim) {
        return claim.getPriority() < 17;
    }

    /** CLAIM_33: score < 30. */
    boolean rule33Score(Claim claim) {
        return claim.getScore() < 30;
    }

    /** CLAIM_34: term >= 29. */
    boolean rule34Term(Claim claim) {
        return claim.getTerm() >= 29;
    }

    /** CLAIM_35: feeAmount < 2500. */
    boolean rule35FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CLAIM_36: limitAmount < 10000. */
    boolean rule36LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CLAIM_37: ratePercent < 10.91. */
    boolean rule37RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("10.91")) < 0;
    }

    /** CLAIM_38: attempts < 7. */
    boolean rule38Attempts(Claim claim) {
        return claim.getAttempts() < 7;
    }

    /** CLAIM_39: amount < 500. */
    boolean rule39Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CLAIM_40: priority > 8. */
    boolean rule40Priority(Claim claim) {
        return claim.getPriority() > 8;
    }

    /** CLAIM_41: score >= 40. */
    boolean rule41Score(Claim claim) {
        return claim.getScore() >= 40;
    }

    /** CLAIM_42: term > 31. */
    boolean rule42Term(Claim claim) {
        return claim.getTerm() > 31;
    }

    /** CLAIM_43: feeAmount < 5000. */
    boolean rule43FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CLAIM_44: limitAmount < 25000. */
    boolean rule44LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CLAIM_45: ratePercent >= 24.9. */
    boolean rule45RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("24.9")) >= 0;
    }

    /** CLAIM_46: attempts > 27. */
    boolean rule46Attempts(Claim claim) {
        return claim.getAttempts() > 27;
    }

    /** CLAIM_47: amount >= 25000. */
    boolean rule47Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CLAIM_48: priority >= 5. */
    boolean rule48Priority(Claim claim) {
        return claim.getPriority() >= 5;
    }

    /** CLAIM_49: score < 33. */
    boolean rule49Score(Claim claim) {
        return claim.getScore() < 33;
    }

    /** CLAIM_50: term > 3. */
    boolean rule50Term(Claim claim) {
        return claim.getTerm() > 3;
    }

    /** CLAIM_51: feeAmount < 500. */
    boolean rule51FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CLAIM_52: limitAmount >= 10000. */
    boolean rule52LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CLAIM_53: ratePercent >= 0.81. */
    boolean rule53RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("0.81")) >= 0;
    }

    /** CLAIM_54: attempts >= 9. */
    boolean rule54Attempts(Claim claim) {
        return claim.getAttempts() >= 9;
    }

    /** CLAIM_55: amount < 2500. */
    boolean rule55Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CLAIM_56: priority >= 36. */
    boolean rule56Priority(Claim claim) {
        return claim.getPriority() >= 36;
    }

    /** CLAIM_57: score < 24. */
    boolean rule57Score(Claim claim) {
        return claim.getScore() < 24;
    }

    /** CLAIM_58: term > 12. */
    boolean rule58Term(Claim claim) {
        return claim.getTerm() > 12;
    }

    /** CLAIM_59: feeAmount >= 250. */
    boolean rule59FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CLAIM_60: limitAmount >= 2500. */
    boolean rule60LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CLAIM_61: ratePercent >= 29.87. */
    boolean rule61RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("29.87")) >= 0;
    }

    /** CLAIM_62: attempts > 5. */
    boolean rule62Attempts(Claim claim) {
        return claim.getAttempts() > 5;
    }

    /** CLAIM_63: amount >= 250. */
    boolean rule63Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CLAIM_64: priority < 6. */
    boolean rule64Priority(Claim claim) {
        return claim.getPriority() < 6;
    }

    /** CLAIM_65: score > 36. */
    boolean rule65Score(Claim claim) {
        return claim.getScore() > 36;
    }

    /** CLAIM_66: term < 23. */
    boolean rule66Term(Claim claim) {
        return claim.getTerm() < 23;
    }

    /** CLAIM_67: feeAmount < 1000. */
    boolean rule67FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CLAIM_68: limitAmount > 500. */
    boolean rule68LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CLAIM_69: ratePercent > 22.97. */
    boolean rule69RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("22.97")) > 0;
    }

    /** CLAIM_70: attempts < 19. */
    boolean rule70Attempts(Claim claim) {
        return claim.getAttempts() < 19;
    }

    /** CLAIM_71: amount > 2500. */
    boolean rule71Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CLAIM_72: priority > 12. */
    boolean rule72Priority(Claim claim) {
        return claim.getPriority() > 12;
    }

    /** CLAIM_73: score > 13. */
    boolean rule73Score(Claim claim) {
        return claim.getScore() > 13;
    }

    /** CLAIM_74: term < 35. */
    boolean rule74Term(Claim claim) {
        return claim.getTerm() < 35;
    }

    /** CLAIM_75: feeAmount >= 10000. */
    boolean rule75FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CLAIM_76: limitAmount < 10000. */
    boolean rule76LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CLAIM_77: ratePercent > 13.13. */
    boolean rule77RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("13.13")) > 0;
    }

    /** CLAIM_78: attempts >= 35. */
    boolean rule78Attempts(Claim claim) {
        return claim.getAttempts() >= 35;
    }

    /** CLAIM_79: amount >= 2500. */
    boolean rule79Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CLAIM_80: priority < 4. */
    boolean rule80Priority(Claim claim) {
        return claim.getPriority() < 4;
    }

    /** CLAIM_81: score >= 29. */
    boolean rule81Score(Claim claim) {
        return claim.getScore() >= 29;
    }

    /** CLAIM_82: term > 30. */
    boolean rule82Term(Claim claim) {
        return claim.getTerm() > 30;
    }

    /** CLAIM_83: feeAmount > 10000. */
    boolean rule83FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CLAIM_84: limitAmount > 5000. */
    boolean rule84LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CLAIM_85: ratePercent > 17.49. */
    boolean rule85RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("17.49")) > 0;
    }

    /** CLAIM_86: attempts >= 22. */
    boolean rule86Attempts(Claim claim) {
        return claim.getAttempts() >= 22;
    }

    /** CLAIM_87: amount < 10000. */
    boolean rule87Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CLAIM_88: priority < 38. */
    boolean rule88Priority(Claim claim) {
        return claim.getPriority() < 38;
    }

    /** CLAIM_89: score > 18. */
    boolean rule89Score(Claim claim) {
        return claim.getScore() > 18;
    }

    /** CLAIM_90: term < 32. */
    boolean rule90Term(Claim claim) {
        return claim.getTerm() < 32;
    }

    /** CLAIM_91: feeAmount < 1000. */
    boolean rule91FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CLAIM_92: limitAmount > 5000. */
    boolean rule92LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CLAIM_93: ratePercent < 22.47. */
    boolean rule93RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("22.47")) < 0;
    }

    /** CLAIM_94: attempts > 25. */
    boolean rule94Attempts(Claim claim) {
        return claim.getAttempts() > 25;
    }

    /** CLAIM_95: amount < 10000. */
    boolean rule95Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CLAIM_96: priority > 29. */
    boolean rule96Priority(Claim claim) {
        return claim.getPriority() > 29;
    }

    /** CLAIM_97: score < 16. */
    boolean rule97Score(Claim claim) {
        return claim.getScore() < 16;
    }
}

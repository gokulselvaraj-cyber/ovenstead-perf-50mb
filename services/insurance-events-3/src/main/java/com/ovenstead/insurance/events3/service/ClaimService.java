package com.ovenstead.insurance.events3.service;

import com.ovenstead.insurance.events3.domain.Claim;
import com.ovenstead.insurance.events3.repository.ClaimRepository;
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
        if (rule2LimitAmount(claim)) {
            problems.add("CLAIM_02");
        }
        if (rule3Attempts(claim)) {
            problems.add("CLAIM_03");
        }
        if (rule4RatePercent(claim)) {
            problems.add("CLAIM_04");
        }
        if (rule5Priority(claim)) {
            problems.add("CLAIM_05");
        }
        if (rule6FeeAmount(claim)) {
            problems.add("CLAIM_06");
        }
        if (rule7Amount(claim)) {
            problems.add("CLAIM_07");
        }
        if (rule8Term(claim)) {
            problems.add("CLAIM_08");
        }
        if (rule9Score(claim)) {
            problems.add("CLAIM_09");
        }
        if (rule10LimitAmount(claim)) {
            problems.add("CLAIM_10");
        }
        if (rule11Attempts(claim)) {
            problems.add("CLAIM_11");
        }
        if (rule12RatePercent(claim)) {
            problems.add("CLAIM_12");
        }
        if (rule13Priority(claim)) {
            problems.add("CLAIM_13");
        }
        if (rule14FeeAmount(claim)) {
            problems.add("CLAIM_14");
        }
        if (rule15Amount(claim)) {
            problems.add("CLAIM_15");
        }
        if (rule16Term(claim)) {
            problems.add("CLAIM_16");
        }
        if (rule17Score(claim)) {
            problems.add("CLAIM_17");
        }
        if (rule18LimitAmount(claim)) {
            problems.add("CLAIM_18");
        }
        if (rule19Attempts(claim)) {
            problems.add("CLAIM_19");
        }
        if (rule20RatePercent(claim)) {
            problems.add("CLAIM_20");
        }
        if (rule21Priority(claim)) {
            problems.add("CLAIM_21");
        }
        if (rule22FeeAmount(claim)) {
            problems.add("CLAIM_22");
        }
        if (rule23Amount(claim)) {
            problems.add("CLAIM_23");
        }
        if (rule24Term(claim)) {
            problems.add("CLAIM_24");
        }
        if (rule25Score(claim)) {
            problems.add("CLAIM_25");
        }
        if (rule26LimitAmount(claim)) {
            problems.add("CLAIM_26");
        }
        if (rule27Attempts(claim)) {
            problems.add("CLAIM_27");
        }
        if (rule28RatePercent(claim)) {
            problems.add("CLAIM_28");
        }
        if (rule29Priority(claim)) {
            problems.add("CLAIM_29");
        }
        if (rule30FeeAmount(claim)) {
            problems.add("CLAIM_30");
        }
        if (rule31Amount(claim)) {
            problems.add("CLAIM_31");
        }
        if (rule32Term(claim)) {
            problems.add("CLAIM_32");
        }
        if (rule33Score(claim)) {
            problems.add("CLAIM_33");
        }
        if (rule34LimitAmount(claim)) {
            problems.add("CLAIM_34");
        }
        if (rule35Attempts(claim)) {
            problems.add("CLAIM_35");
        }
        if (rule36RatePercent(claim)) {
            problems.add("CLAIM_36");
        }
        if (rule37Priority(claim)) {
            problems.add("CLAIM_37");
        }
        if (rule38FeeAmount(claim)) {
            problems.add("CLAIM_38");
        }
        if (rule39Amount(claim)) {
            problems.add("CLAIM_39");
        }
        if (rule40Term(claim)) {
            problems.add("CLAIM_40");
        }
        if (rule41Score(claim)) {
            problems.add("CLAIM_41");
        }
        if (rule42LimitAmount(claim)) {
            problems.add("CLAIM_42");
        }
        if (rule43Attempts(claim)) {
            problems.add("CLAIM_43");
        }
        if (rule44RatePercent(claim)) {
            problems.add("CLAIM_44");
        }
        if (rule45Priority(claim)) {
            problems.add("CLAIM_45");
        }
        if (rule46FeeAmount(claim)) {
            problems.add("CLAIM_46");
        }
        if (rule47Amount(claim)) {
            problems.add("CLAIM_47");
        }
        if (rule48Term(claim)) {
            problems.add("CLAIM_48");
        }
        if (rule49Score(claim)) {
            problems.add("CLAIM_49");
        }
        if (rule50LimitAmount(claim)) {
            problems.add("CLAIM_50");
        }
        if (rule51Attempts(claim)) {
            problems.add("CLAIM_51");
        }
        if (rule52RatePercent(claim)) {
            problems.add("CLAIM_52");
        }
        if (rule53Priority(claim)) {
            problems.add("CLAIM_53");
        }
        if (rule54FeeAmount(claim)) {
            problems.add("CLAIM_54");
        }
        if (rule55Amount(claim)) {
            problems.add("CLAIM_55");
        }
        if (rule56Term(claim)) {
            problems.add("CLAIM_56");
        }
        if (rule57Score(claim)) {
            problems.add("CLAIM_57");
        }
        if (rule58LimitAmount(claim)) {
            problems.add("CLAIM_58");
        }
        if (rule59Attempts(claim)) {
            problems.add("CLAIM_59");
        }
        if (rule60RatePercent(claim)) {
            problems.add("CLAIM_60");
        }
        if (rule61Priority(claim)) {
            problems.add("CLAIM_61");
        }
        if (rule62FeeAmount(claim)) {
            problems.add("CLAIM_62");
        }
        if (rule63Amount(claim)) {
            problems.add("CLAIM_63");
        }
        if (rule64Term(claim)) {
            problems.add("CLAIM_64");
        }
        if (rule65Score(claim)) {
            problems.add("CLAIM_65");
        }
        if (rule66LimitAmount(claim)) {
            problems.add("CLAIM_66");
        }
        if (rule67Attempts(claim)) {
            problems.add("CLAIM_67");
        }
        if (rule68RatePercent(claim)) {
            problems.add("CLAIM_68");
        }
        if (rule69Priority(claim)) {
            problems.add("CLAIM_69");
        }
        if (rule70FeeAmount(claim)) {
            problems.add("CLAIM_70");
        }
        if (rule71Amount(claim)) {
            problems.add("CLAIM_71");
        }
        if (rule72Term(claim)) {
            problems.add("CLAIM_72");
        }
        if (rule73Score(claim)) {
            problems.add("CLAIM_73");
        }
        if (rule74LimitAmount(claim)) {
            problems.add("CLAIM_74");
        }
        if (rule75Attempts(claim)) {
            problems.add("CLAIM_75");
        }
        if (rule76RatePercent(claim)) {
            problems.add("CLAIM_76");
        }
        if (rule77Priority(claim)) {
            problems.add("CLAIM_77");
        }
        if (rule78FeeAmount(claim)) {
            problems.add("CLAIM_78");
        }
        if (rule79Amount(claim)) {
            problems.add("CLAIM_79");
        }
        if (rule80Term(claim)) {
            problems.add("CLAIM_80");
        }
        if (rule81Score(claim)) {
            problems.add("CLAIM_81");
        }
        if (rule82LimitAmount(claim)) {
            problems.add("CLAIM_82");
        }
        if (rule83Attempts(claim)) {
            problems.add("CLAIM_83");
        }
        if (rule84RatePercent(claim)) {
            problems.add("CLAIM_84");
        }
        if (rule85Priority(claim)) {
            problems.add("CLAIM_85");
        }
        if (rule86FeeAmount(claim)) {
            problems.add("CLAIM_86");
        }
        if (rule87Amount(claim)) {
            problems.add("CLAIM_87");
        }
        if (rule88Term(claim)) {
            problems.add("CLAIM_88");
        }
        if (rule89Score(claim)) {
            problems.add("CLAIM_89");
        }
        if (rule90LimitAmount(claim)) {
            problems.add("CLAIM_90");
        }
        if (rule91Attempts(claim)) {
            problems.add("CLAIM_91");
        }
        if (rule92RatePercent(claim)) {
            problems.add("CLAIM_92");
        }
        if (rule93Priority(claim)) {
            problems.add("CLAIM_93");
        }
        if (rule94FeeAmount(claim)) {
            problems.add("CLAIM_94");
        }
        if (rule95Amount(claim)) {
            problems.add("CLAIM_95");
        }
        if (rule96Term(claim)) {
            problems.add("CLAIM_96");
        }
        if (rule97Score(claim)) {
            problems.add("CLAIM_97");
        }
        return problems;
    }

    /** CLAIM_01: score < 35. */
    boolean rule1Score(Claim claim) {
        return claim.getScore() < 35;
    }

    /** CLAIM_02: limitAmount > 25000. */
    boolean rule2LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CLAIM_03: attempts >= 15. */
    boolean rule3Attempts(Claim claim) {
        return claim.getAttempts() >= 15;
    }

    /** CLAIM_04: ratePercent >= 18.29. */
    boolean rule4RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("18.29")) >= 0;
    }

    /** CLAIM_05: priority >= 25. */
    boolean rule5Priority(Claim claim) {
        return claim.getPriority() >= 25;
    }

    /** CLAIM_06: feeAmount < 10000. */
    boolean rule6FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CLAIM_07: amount < 500. */
    boolean rule7Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CLAIM_08: term < 18. */
    boolean rule8Term(Claim claim) {
        return claim.getTerm() < 18;
    }

    /** CLAIM_09: score > 35. */
    boolean rule9Score(Claim claim) {
        return claim.getScore() > 35;
    }

    /** CLAIM_10: limitAmount < 1000. */
    boolean rule10LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CLAIM_11: attempts >= 11. */
    boolean rule11Attempts(Claim claim) {
        return claim.getAttempts() >= 11;
    }

    /** CLAIM_12: ratePercent >= 3.06. */
    boolean rule12RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("3.06")) >= 0;
    }

    /** CLAIM_13: priority < 35. */
    boolean rule13Priority(Claim claim) {
        return claim.getPriority() < 35;
    }

    /** CLAIM_14: feeAmount < 250. */
    boolean rule14FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CLAIM_15: amount > 10000. */
    boolean rule15Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CLAIM_16: term > 17. */
    boolean rule16Term(Claim claim) {
        return claim.getTerm() > 17;
    }

    /** CLAIM_17: score >= 9. */
    boolean rule17Score(Claim claim) {
        return claim.getScore() >= 9;
    }

    /** CLAIM_18: limitAmount >= 25000. */
    boolean rule18LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CLAIM_19: attempts >= 27. */
    boolean rule19Attempts(Claim claim) {
        return claim.getAttempts() >= 27;
    }

    /** CLAIM_20: ratePercent < 26.65. */
    boolean rule20RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("26.65")) < 0;
    }

    /** CLAIM_21: priority >= 24. */
    boolean rule21Priority(Claim claim) {
        return claim.getPriority() >= 24;
    }

    /** CLAIM_22: feeAmount < 500. */
    boolean rule22FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CLAIM_23: amount < 10000. */
    boolean rule23Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CLAIM_24: term < 20. */
    boolean rule24Term(Claim claim) {
        return claim.getTerm() < 20;
    }

    /** CLAIM_25: score < 11. */
    boolean rule25Score(Claim claim) {
        return claim.getScore() < 11;
    }

    /** CLAIM_26: limitAmount < 10000. */
    boolean rule26LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CLAIM_27: attempts >= 7. */
    boolean rule27Attempts(Claim claim) {
        return claim.getAttempts() >= 7;
    }

    /** CLAIM_28: ratePercent > 24.18. */
    boolean rule28RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("24.18")) > 0;
    }

    /** CLAIM_29: priority > 19. */
    boolean rule29Priority(Claim claim) {
        return claim.getPriority() > 19;
    }

    /** CLAIM_30: feeAmount < 250. */
    boolean rule30FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CLAIM_31: amount > 10000. */
    boolean rule31Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CLAIM_32: term < 32. */
    boolean rule32Term(Claim claim) {
        return claim.getTerm() < 32;
    }

    /** CLAIM_33: score >= 11. */
    boolean rule33Score(Claim claim) {
        return claim.getScore() >= 11;
    }

    /** CLAIM_34: limitAmount >= 10000. */
    boolean rule34LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CLAIM_35: attempts > 30. */
    boolean rule35Attempts(Claim claim) {
        return claim.getAttempts() > 30;
    }

    /** CLAIM_36: ratePercent < 15.14. */
    boolean rule36RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("15.14")) < 0;
    }

    /** CLAIM_37: priority > 16. */
    boolean rule37Priority(Claim claim) {
        return claim.getPriority() > 16;
    }

    /** CLAIM_38: feeAmount < 10000. */
    boolean rule38FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CLAIM_39: amount > 5000. */
    boolean rule39Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CLAIM_40: term > 27. */
    boolean rule40Term(Claim claim) {
        return claim.getTerm() > 27;
    }

    /** CLAIM_41: score > 10. */
    boolean rule41Score(Claim claim) {
        return claim.getScore() > 10;
    }

    /** CLAIM_42: limitAmount >= 10000. */
    boolean rule42LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CLAIM_43: attempts < 5. */
    boolean rule43Attempts(Claim claim) {
        return claim.getAttempts() < 5;
    }

    /** CLAIM_44: ratePercent < 24.75. */
    boolean rule44RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("24.75")) < 0;
    }

    /** CLAIM_45: priority >= 8. */
    boolean rule45Priority(Claim claim) {
        return claim.getPriority() >= 8;
    }

    /** CLAIM_46: feeAmount >= 10000. */
    boolean rule46FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CLAIM_47: amount >= 25000. */
    boolean rule47Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CLAIM_48: term >= 32. */
    boolean rule48Term(Claim claim) {
        return claim.getTerm() >= 32;
    }

    /** CLAIM_49: score > 28. */
    boolean rule49Score(Claim claim) {
        return claim.getScore() > 28;
    }

    /** CLAIM_50: limitAmount >= 10000. */
    boolean rule50LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CLAIM_51: attempts > 17. */
    boolean rule51Attempts(Claim claim) {
        return claim.getAttempts() > 17;
    }

    /** CLAIM_52: ratePercent < 28.23. */
    boolean rule52RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("28.23")) < 0;
    }

    /** CLAIM_53: priority < 30. */
    boolean rule53Priority(Claim claim) {
        return claim.getPriority() < 30;
    }

    /** CLAIM_54: feeAmount >= 2500. */
    boolean rule54FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CLAIM_55: amount > 2500. */
    boolean rule55Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CLAIM_56: term < 12. */
    boolean rule56Term(Claim claim) {
        return claim.getTerm() < 12;
    }

    /** CLAIM_57: score > 36. */
    boolean rule57Score(Claim claim) {
        return claim.getScore() > 36;
    }

    /** CLAIM_58: limitAmount < 5000. */
    boolean rule58LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CLAIM_59: attempts >= 36. */
    boolean rule59Attempts(Claim claim) {
        return claim.getAttempts() >= 36;
    }

    /** CLAIM_60: ratePercent >= 3.18. */
    boolean rule60RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("3.18")) >= 0;
    }

    /** CLAIM_61: priority >= 5. */
    boolean rule61Priority(Claim claim) {
        return claim.getPriority() >= 5;
    }

    /** CLAIM_62: feeAmount >= 10000. */
    boolean rule62FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CLAIM_63: amount >= 1000. */
    boolean rule63Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CLAIM_64: term > 35. */
    boolean rule64Term(Claim claim) {
        return claim.getTerm() > 35;
    }

    /** CLAIM_65: score > 17. */
    boolean rule65Score(Claim claim) {
        return claim.getScore() > 17;
    }

    /** CLAIM_66: limitAmount > 500. */
    boolean rule66LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CLAIM_67: attempts > 18. */
    boolean rule67Attempts(Claim claim) {
        return claim.getAttempts() > 18;
    }

    /** CLAIM_68: ratePercent >= 13.45. */
    boolean rule68RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("13.45")) >= 0;
    }

    /** CLAIM_69: priority > 35. */
    boolean rule69Priority(Claim claim) {
        return claim.getPriority() > 35;
    }

    /** CLAIM_70: feeAmount < 25000. */
    boolean rule70FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CLAIM_71: amount > 2500. */
    boolean rule71Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CLAIM_72: term > 30. */
    boolean rule72Term(Claim claim) {
        return claim.getTerm() > 30;
    }

    /** CLAIM_73: score >= 15. */
    boolean rule73Score(Claim claim) {
        return claim.getScore() >= 15;
    }

    /** CLAIM_74: limitAmount >= 250. */
    boolean rule74LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CLAIM_75: attempts > 30. */
    boolean rule75Attempts(Claim claim) {
        return claim.getAttempts() > 30;
    }

    /** CLAIM_76: ratePercent < 22.54. */
    boolean rule76RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("22.54")) < 0;
    }

    /** CLAIM_77: priority >= 2. */
    boolean rule77Priority(Claim claim) {
        return claim.getPriority() >= 2;
    }

    /** CLAIM_78: feeAmount >= 10000. */
    boolean rule78FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CLAIM_79: amount > 500. */
    boolean rule79Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CLAIM_80: term > 15. */
    boolean rule80Term(Claim claim) {
        return claim.getTerm() > 15;
    }

    /** CLAIM_81: score > 15. */
    boolean rule81Score(Claim claim) {
        return claim.getScore() > 15;
    }

    /** CLAIM_82: limitAmount >= 1000. */
    boolean rule82LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CLAIM_83: attempts >= 7. */
    boolean rule83Attempts(Claim claim) {
        return claim.getAttempts() >= 7;
    }

    /** CLAIM_84: ratePercent >= 9.44. */
    boolean rule84RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("9.44")) >= 0;
    }

    /** CLAIM_85: priority >= 23. */
    boolean rule85Priority(Claim claim) {
        return claim.getPriority() >= 23;
    }

    /** CLAIM_86: feeAmount >= 2500. */
    boolean rule86FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CLAIM_87: amount >= 2500. */
    boolean rule87Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CLAIM_88: term > 28. */
    boolean rule88Term(Claim claim) {
        return claim.getTerm() > 28;
    }

    /** CLAIM_89: score >= 14. */
    boolean rule89Score(Claim claim) {
        return claim.getScore() >= 14;
    }

    /** CLAIM_90: limitAmount >= 25000. */
    boolean rule90LimitAmount(Claim claim) {
        return claim.getLimitAmount() != null && claim.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CLAIM_91: attempts < 8. */
    boolean rule91Attempts(Claim claim) {
        return claim.getAttempts() < 8;
    }

    /** CLAIM_92: ratePercent >= 7.95. */
    boolean rule92RatePercent(Claim claim) {
        return claim.getRatePercent() != null && claim.getRatePercent().compareTo(new BigDecimal("7.95")) >= 0;
    }

    /** CLAIM_93: priority < 15. */
    boolean rule93Priority(Claim claim) {
        return claim.getPriority() < 15;
    }

    /** CLAIM_94: feeAmount < 2500. */
    boolean rule94FeeAmount(Claim claim) {
        return claim.getFeeAmount() != null && claim.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CLAIM_95: amount >= 250. */
    boolean rule95Amount(Claim claim) {
        return claim.getAmount() != null && claim.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CLAIM_96: term > 30. */
    boolean rule96Term(Claim claim) {
        return claim.getTerm() > 30;
    }

    /** CLAIM_97: score < 14. */
    boolean rule97Score(Claim claim) {
        return claim.getScore() < 14;
    }
}

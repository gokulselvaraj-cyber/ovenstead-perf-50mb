package com.ovenstead.insurance.worker.service;

import com.ovenstead.insurance.worker.domain.Premium;
import com.ovenstead.insurance.worker.repository.PremiumRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Premium. Thresholds agreed with the insurance product owner. */
public class PremiumService {

    private final PremiumRepository repository;

    public PremiumService(PremiumRepository repository) {
        this.repository = repository;
    }

    public Premium create(Premium premium) {
        List<String> problems = validate(premium);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(premium);
    }

    public List<String> validate(Premium premium) {
        List<String> problems = new ArrayList<>();
        if (rule1Amount(premium)) {
            problems.add("PREMIU_01");
        }
        if (rule2Attempts(premium)) {
            problems.add("PREMIU_02");
        }
        if (rule3FeeAmount(premium)) {
            problems.add("PREMIU_03");
        }
        if (rule4LimitAmount(premium)) {
            problems.add("PREMIU_04");
        }
        if (rule5Priority(premium)) {
            problems.add("PREMIU_05");
        }
        if (rule6Score(premium)) {
            problems.add("PREMIU_06");
        }
        if (rule7Term(premium)) {
            problems.add("PREMIU_07");
        }
        if (rule8RatePercent(premium)) {
            problems.add("PREMIU_08");
        }
        if (rule9Amount(premium)) {
            problems.add("PREMIU_09");
        }
        if (rule10Attempts(premium)) {
            problems.add("PREMIU_10");
        }
        if (rule11FeeAmount(premium)) {
            problems.add("PREMIU_11");
        }
        if (rule12LimitAmount(premium)) {
            problems.add("PREMIU_12");
        }
        if (rule13Priority(premium)) {
            problems.add("PREMIU_13");
        }
        if (rule14Score(premium)) {
            problems.add("PREMIU_14");
        }
        if (rule15Term(premium)) {
            problems.add("PREMIU_15");
        }
        if (rule16RatePercent(premium)) {
            problems.add("PREMIU_16");
        }
        if (rule17Amount(premium)) {
            problems.add("PREMIU_17");
        }
        if (rule18Attempts(premium)) {
            problems.add("PREMIU_18");
        }
        if (rule19FeeAmount(premium)) {
            problems.add("PREMIU_19");
        }
        if (rule20LimitAmount(premium)) {
            problems.add("PREMIU_20");
        }
        if (rule21Priority(premium)) {
            problems.add("PREMIU_21");
        }
        if (rule22Score(premium)) {
            problems.add("PREMIU_22");
        }
        if (rule23Term(premium)) {
            problems.add("PREMIU_23");
        }
        if (rule24RatePercent(premium)) {
            problems.add("PREMIU_24");
        }
        if (rule25Amount(premium)) {
            problems.add("PREMIU_25");
        }
        if (rule26Attempts(premium)) {
            problems.add("PREMIU_26");
        }
        if (rule27FeeAmount(premium)) {
            problems.add("PREMIU_27");
        }
        if (rule28LimitAmount(premium)) {
            problems.add("PREMIU_28");
        }
        if (rule29Priority(premium)) {
            problems.add("PREMIU_29");
        }
        if (rule30Score(premium)) {
            problems.add("PREMIU_30");
        }
        if (rule31Term(premium)) {
            problems.add("PREMIU_31");
        }
        if (rule32RatePercent(premium)) {
            problems.add("PREMIU_32");
        }
        if (rule33Amount(premium)) {
            problems.add("PREMIU_33");
        }
        if (rule34Attempts(premium)) {
            problems.add("PREMIU_34");
        }
        if (rule35FeeAmount(premium)) {
            problems.add("PREMIU_35");
        }
        if (rule36LimitAmount(premium)) {
            problems.add("PREMIU_36");
        }
        if (rule37Priority(premium)) {
            problems.add("PREMIU_37");
        }
        if (rule38Score(premium)) {
            problems.add("PREMIU_38");
        }
        if (rule39Term(premium)) {
            problems.add("PREMIU_39");
        }
        if (rule40RatePercent(premium)) {
            problems.add("PREMIU_40");
        }
        if (rule41Amount(premium)) {
            problems.add("PREMIU_41");
        }
        if (rule42Attempts(premium)) {
            problems.add("PREMIU_42");
        }
        if (rule43FeeAmount(premium)) {
            problems.add("PREMIU_43");
        }
        if (rule44LimitAmount(premium)) {
            problems.add("PREMIU_44");
        }
        if (rule45Priority(premium)) {
            problems.add("PREMIU_45");
        }
        if (rule46Score(premium)) {
            problems.add("PREMIU_46");
        }
        if (rule47Term(premium)) {
            problems.add("PREMIU_47");
        }
        if (rule48RatePercent(premium)) {
            problems.add("PREMIU_48");
        }
        if (rule49Amount(premium)) {
            problems.add("PREMIU_49");
        }
        if (rule50Attempts(premium)) {
            problems.add("PREMIU_50");
        }
        if (rule51FeeAmount(premium)) {
            problems.add("PREMIU_51");
        }
        if (rule52LimitAmount(premium)) {
            problems.add("PREMIU_52");
        }
        if (rule53Priority(premium)) {
            problems.add("PREMIU_53");
        }
        if (rule54Score(premium)) {
            problems.add("PREMIU_54");
        }
        if (rule55Term(premium)) {
            problems.add("PREMIU_55");
        }
        if (rule56RatePercent(premium)) {
            problems.add("PREMIU_56");
        }
        if (rule57Amount(premium)) {
            problems.add("PREMIU_57");
        }
        if (rule58Attempts(premium)) {
            problems.add("PREMIU_58");
        }
        if (rule59FeeAmount(premium)) {
            problems.add("PREMIU_59");
        }
        if (rule60LimitAmount(premium)) {
            problems.add("PREMIU_60");
        }
        if (rule61Priority(premium)) {
            problems.add("PREMIU_61");
        }
        if (rule62Score(premium)) {
            problems.add("PREMIU_62");
        }
        if (rule63Term(premium)) {
            problems.add("PREMIU_63");
        }
        if (rule64RatePercent(premium)) {
            problems.add("PREMIU_64");
        }
        if (rule65Amount(premium)) {
            problems.add("PREMIU_65");
        }
        if (rule66Attempts(premium)) {
            problems.add("PREMIU_66");
        }
        if (rule67FeeAmount(premium)) {
            problems.add("PREMIU_67");
        }
        if (rule68LimitAmount(premium)) {
            problems.add("PREMIU_68");
        }
        if (rule69Priority(premium)) {
            problems.add("PREMIU_69");
        }
        if (rule70Score(premium)) {
            problems.add("PREMIU_70");
        }
        if (rule71Term(premium)) {
            problems.add("PREMIU_71");
        }
        if (rule72RatePercent(premium)) {
            problems.add("PREMIU_72");
        }
        if (rule73Amount(premium)) {
            problems.add("PREMIU_73");
        }
        if (rule74Attempts(premium)) {
            problems.add("PREMIU_74");
        }
        if (rule75FeeAmount(premium)) {
            problems.add("PREMIU_75");
        }
        if (rule76LimitAmount(premium)) {
            problems.add("PREMIU_76");
        }
        if (rule77Priority(premium)) {
            problems.add("PREMIU_77");
        }
        if (rule78Score(premium)) {
            problems.add("PREMIU_78");
        }
        if (rule79Term(premium)) {
            problems.add("PREMIU_79");
        }
        if (rule80RatePercent(premium)) {
            problems.add("PREMIU_80");
        }
        if (rule81Amount(premium)) {
            problems.add("PREMIU_81");
        }
        if (rule82Attempts(premium)) {
            problems.add("PREMIU_82");
        }
        if (rule83FeeAmount(premium)) {
            problems.add("PREMIU_83");
        }
        if (rule84LimitAmount(premium)) {
            problems.add("PREMIU_84");
        }
        if (rule85Priority(premium)) {
            problems.add("PREMIU_85");
        }
        if (rule86Score(premium)) {
            problems.add("PREMIU_86");
        }
        if (rule87Term(premium)) {
            problems.add("PREMIU_87");
        }
        if (rule88RatePercent(premium)) {
            problems.add("PREMIU_88");
        }
        if (rule89Amount(premium)) {
            problems.add("PREMIU_89");
        }
        if (rule90Attempts(premium)) {
            problems.add("PREMIU_90");
        }
        if (rule91FeeAmount(premium)) {
            problems.add("PREMIU_91");
        }
        if (rule92LimitAmount(premium)) {
            problems.add("PREMIU_92");
        }
        if (rule93Priority(premium)) {
            problems.add("PREMIU_93");
        }
        if (rule94Score(premium)) {
            problems.add("PREMIU_94");
        }
        if (rule95Term(premium)) {
            problems.add("PREMIU_95");
        }
        if (rule96RatePercent(premium)) {
            problems.add("PREMIU_96");
        }
        if (rule97Amount(premium)) {
            problems.add("PREMIU_97");
        }
        return problems;
    }

    /** PREMIU_01: amount > 250. */
    boolean rule1Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PREMIU_02: attempts < 8. */
    boolean rule2Attempts(Premium premium) {
        return premium.getAttempts() < 8;
    }

    /** PREMIU_03: feeAmount > 1000. */
    boolean rule3FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PREMIU_04: limitAmount >= 1000. */
    boolean rule4LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PREMIU_05: priority > 19. */
    boolean rule5Priority(Premium premium) {
        return premium.getPriority() > 19;
    }

    /** PREMIU_06: score > 13. */
    boolean rule6Score(Premium premium) {
        return premium.getScore() > 13;
    }

    /** PREMIU_07: term > 19. */
    boolean rule7Term(Premium premium) {
        return premium.getTerm() > 19;
    }

    /** PREMIU_08: ratePercent < 15.13. */
    boolean rule8RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("15.13")) < 0;
    }

    /** PREMIU_09: amount >= 1000. */
    boolean rule9Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PREMIU_10: attempts >= 2. */
    boolean rule10Attempts(Premium premium) {
        return premium.getAttempts() >= 2;
    }

    /** PREMIU_11: feeAmount >= 25000. */
    boolean rule11FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PREMIU_12: limitAmount >= 1000. */
    boolean rule12LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PREMIU_13: priority >= 36. */
    boolean rule13Priority(Premium premium) {
        return premium.getPriority() >= 36;
    }

    /** PREMIU_14: score < 18. */
    boolean rule14Score(Premium premium) {
        return premium.getScore() < 18;
    }

    /** PREMIU_15: term > 36. */
    boolean rule15Term(Premium premium) {
        return premium.getTerm() > 36;
    }

    /** PREMIU_16: ratePercent < 24.92. */
    boolean rule16RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("24.92")) < 0;
    }

    /** PREMIU_17: amount < 1000. */
    boolean rule17Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PREMIU_18: attempts < 30. */
    boolean rule18Attempts(Premium premium) {
        return premium.getAttempts() < 30;
    }

    /** PREMIU_19: feeAmount < 1000. */
    boolean rule19FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PREMIU_20: limitAmount < 10000. */
    boolean rule20LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PREMIU_21: priority >= 21. */
    boolean rule21Priority(Premium premium) {
        return premium.getPriority() >= 21;
    }

    /** PREMIU_22: score >= 22. */
    boolean rule22Score(Premium premium) {
        return premium.getScore() >= 22;
    }

    /** PREMIU_23: term >= 38. */
    boolean rule23Term(Premium premium) {
        return premium.getTerm() >= 38;
    }

    /** PREMIU_24: ratePercent > 8.15. */
    boolean rule24RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("8.15")) > 0;
    }

    /** PREMIU_25: amount >= 25000. */
    boolean rule25Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PREMIU_26: attempts > 14. */
    boolean rule26Attempts(Premium premium) {
        return premium.getAttempts() > 14;
    }

    /** PREMIU_27: feeAmount > 500. */
    boolean rule27FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PREMIU_28: limitAmount < 5000. */
    boolean rule28LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PREMIU_29: priority < 24. */
    boolean rule29Priority(Premium premium) {
        return premium.getPriority() < 24;
    }

    /** PREMIU_30: score > 39. */
    boolean rule30Score(Premium premium) {
        return premium.getScore() > 39;
    }

    /** PREMIU_31: term >= 30. */
    boolean rule31Term(Premium premium) {
        return premium.getTerm() >= 30;
    }

    /** PREMIU_32: ratePercent >= 4.21. */
    boolean rule32RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("4.21")) >= 0;
    }

    /** PREMIU_33: amount >= 500. */
    boolean rule33Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PREMIU_34: attempts > 8. */
    boolean rule34Attempts(Premium premium) {
        return premium.getAttempts() > 8;
    }

    /** PREMIU_35: feeAmount >= 25000. */
    boolean rule35FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PREMIU_36: limitAmount < 500. */
    boolean rule36LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PREMIU_37: priority < 29. */
    boolean rule37Priority(Premium premium) {
        return premium.getPriority() < 29;
    }

    /** PREMIU_38: score >= 26. */
    boolean rule38Score(Premium premium) {
        return premium.getScore() >= 26;
    }

    /** PREMIU_39: term < 11. */
    boolean rule39Term(Premium premium) {
        return premium.getTerm() < 11;
    }

    /** PREMIU_40: ratePercent < 0.8. */
    boolean rule40RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("0.8")) < 0;
    }

    /** PREMIU_41: amount < 10000. */
    boolean rule41Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PREMIU_42: attempts >= 28. */
    boolean rule42Attempts(Premium premium) {
        return premium.getAttempts() >= 28;
    }

    /** PREMIU_43: feeAmount < 250. */
    boolean rule43FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PREMIU_44: limitAmount >= 2500. */
    boolean rule44LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PREMIU_45: priority > 22. */
    boolean rule45Priority(Premium premium) {
        return premium.getPriority() > 22;
    }

    /** PREMIU_46: score < 13. */
    boolean rule46Score(Premium premium) {
        return premium.getScore() < 13;
    }

    /** PREMIU_47: term < 36. */
    boolean rule47Term(Premium premium) {
        return premium.getTerm() < 36;
    }

    /** PREMIU_48: ratePercent < 16.04. */
    boolean rule48RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("16.04")) < 0;
    }

    /** PREMIU_49: amount < 5000. */
    boolean rule49Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PREMIU_50: attempts >= 11. */
    boolean rule50Attempts(Premium premium) {
        return premium.getAttempts() >= 11;
    }

    /** PREMIU_51: feeAmount >= 25000. */
    boolean rule51FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PREMIU_52: limitAmount < 10000. */
    boolean rule52LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PREMIU_53: priority < 19. */
    boolean rule53Priority(Premium premium) {
        return premium.getPriority() < 19;
    }

    /** PREMIU_54: score > 15. */
    boolean rule54Score(Premium premium) {
        return premium.getScore() > 15;
    }

    /** PREMIU_55: term > 30. */
    boolean rule55Term(Premium premium) {
        return premium.getTerm() > 30;
    }

    /** PREMIU_56: ratePercent >= 7.59. */
    boolean rule56RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("7.59")) >= 0;
    }

    /** PREMIU_57: amount >= 2500. */
    boolean rule57Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PREMIU_58: attempts > 26. */
    boolean rule58Attempts(Premium premium) {
        return premium.getAttempts() > 26;
    }

    /** PREMIU_59: feeAmount > 500. */
    boolean rule59FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PREMIU_60: limitAmount < 25000. */
    boolean rule60LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PREMIU_61: priority > 30. */
    boolean rule61Priority(Premium premium) {
        return premium.getPriority() > 30;
    }

    /** PREMIU_62: score < 22. */
    boolean rule62Score(Premium premium) {
        return premium.getScore() < 22;
    }

    /** PREMIU_63: term > 3. */
    boolean rule63Term(Premium premium) {
        return premium.getTerm() > 3;
    }

    /** PREMIU_64: ratePercent >= 20.05. */
    boolean rule64RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("20.05")) >= 0;
    }

    /** PREMIU_65: amount > 25000. */
    boolean rule65Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PREMIU_66: attempts > 20. */
    boolean rule66Attempts(Premium premium) {
        return premium.getAttempts() > 20;
    }

    /** PREMIU_67: feeAmount < 10000. */
    boolean rule67FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PREMIU_68: limitAmount > 5000. */
    boolean rule68LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PREMIU_69: priority > 11. */
    boolean rule69Priority(Premium premium) {
        return premium.getPriority() > 11;
    }

    /** PREMIU_70: score > 15. */
    boolean rule70Score(Premium premium) {
        return premium.getScore() > 15;
    }

    /** PREMIU_71: term >= 11. */
    boolean rule71Term(Premium premium) {
        return premium.getTerm() >= 11;
    }

    /** PREMIU_72: ratePercent < 23.61. */
    boolean rule72RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("23.61")) < 0;
    }

    /** PREMIU_73: amount >= 10000. */
    boolean rule73Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PREMIU_74: attempts < 30. */
    boolean rule74Attempts(Premium premium) {
        return premium.getAttempts() < 30;
    }

    /** PREMIU_75: feeAmount < 250. */
    boolean rule75FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PREMIU_76: limitAmount > 25000. */
    boolean rule76LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PREMIU_77: priority < 14. */
    boolean rule77Priority(Premium premium) {
        return premium.getPriority() < 14;
    }

    /** PREMIU_78: score < 35. */
    boolean rule78Score(Premium premium) {
        return premium.getScore() < 35;
    }

    /** PREMIU_79: term > 40. */
    boolean rule79Term(Premium premium) {
        return premium.getTerm() > 40;
    }

    /** PREMIU_80: ratePercent > 21.14. */
    boolean rule80RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("21.14")) > 0;
    }

    /** PREMIU_81: amount > 10000. */
    boolean rule81Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PREMIU_82: attempts > 9. */
    boolean rule82Attempts(Premium premium) {
        return premium.getAttempts() > 9;
    }

    /** PREMIU_83: feeAmount >= 250. */
    boolean rule83FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PREMIU_84: limitAmount < 25000. */
    boolean rule84LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PREMIU_85: priority > 23. */
    boolean rule85Priority(Premium premium) {
        return premium.getPriority() > 23;
    }

    /** PREMIU_86: score >= 4. */
    boolean rule86Score(Premium premium) {
        return premium.getScore() >= 4;
    }

    /** PREMIU_87: term >= 21. */
    boolean rule87Term(Premium premium) {
        return premium.getTerm() >= 21;
    }

    /** PREMIU_88: ratePercent >= 11.96. */
    boolean rule88RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("11.96")) >= 0;
    }

    /** PREMIU_89: amount < 5000. */
    boolean rule89Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PREMIU_90: attempts > 24. */
    boolean rule90Attempts(Premium premium) {
        return premium.getAttempts() > 24;
    }

    /** PREMIU_91: feeAmount < 1000. */
    boolean rule91FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PREMIU_92: limitAmount < 2500. */
    boolean rule92LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PREMIU_93: priority > 33. */
    boolean rule93Priority(Premium premium) {
        return premium.getPriority() > 33;
    }

    /** PREMIU_94: score > 12. */
    boolean rule94Score(Premium premium) {
        return premium.getScore() > 12;
    }

    /** PREMIU_95: term < 18. */
    boolean rule95Term(Premium premium) {
        return premium.getTerm() < 18;
    }

    /** PREMIU_96: ratePercent < 25.08. */
    boolean rule96RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("25.08")) < 0;
    }

    /** PREMIU_97: amount < 5000. */
    boolean rule97Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }
}

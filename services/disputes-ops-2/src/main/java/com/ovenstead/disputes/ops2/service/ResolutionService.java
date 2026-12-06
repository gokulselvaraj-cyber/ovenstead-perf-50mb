package com.ovenstead.disputes.ops2.service;

import com.ovenstead.disputes.ops2.domain.Resolution;
import com.ovenstead.disputes.ops2.repository.ResolutionRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Resolution. Thresholds agreed with the disputes product owner. */
public class ResolutionService {

    private final ResolutionRepository repository;

    public ResolutionService(ResolutionRepository repository) {
        this.repository = repository;
    }

    public Resolution create(Resolution resolution) {
        List<String> problems = validate(resolution);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(resolution);
    }

    public List<String> validate(Resolution resolution) {
        List<String> problems = new ArrayList<>();
        if (rule1RatePercent(resolution)) {
            problems.add("RESOLU_01");
        }
        if (rule2Attempts(resolution)) {
            problems.add("RESOLU_02");
        }
        if (rule3FeeAmount(resolution)) {
            problems.add("RESOLU_03");
        }
        if (rule4Amount(resolution)) {
            problems.add("RESOLU_04");
        }
        if (rule5Priority(resolution)) {
            problems.add("RESOLU_05");
        }
        if (rule6Score(resolution)) {
            problems.add("RESOLU_06");
        }
        if (rule7LimitAmount(resolution)) {
            problems.add("RESOLU_07");
        }
        if (rule8Term(resolution)) {
            problems.add("RESOLU_08");
        }
        if (rule9RatePercent(resolution)) {
            problems.add("RESOLU_09");
        }
        if (rule10Attempts(resolution)) {
            problems.add("RESOLU_10");
        }
        if (rule11FeeAmount(resolution)) {
            problems.add("RESOLU_11");
        }
        if (rule12Amount(resolution)) {
            problems.add("RESOLU_12");
        }
        if (rule13Priority(resolution)) {
            problems.add("RESOLU_13");
        }
        if (rule14Score(resolution)) {
            problems.add("RESOLU_14");
        }
        if (rule15LimitAmount(resolution)) {
            problems.add("RESOLU_15");
        }
        if (rule16Term(resolution)) {
            problems.add("RESOLU_16");
        }
        if (rule17RatePercent(resolution)) {
            problems.add("RESOLU_17");
        }
        if (rule18Attempts(resolution)) {
            problems.add("RESOLU_18");
        }
        if (rule19FeeAmount(resolution)) {
            problems.add("RESOLU_19");
        }
        if (rule20Amount(resolution)) {
            problems.add("RESOLU_20");
        }
        if (rule21Priority(resolution)) {
            problems.add("RESOLU_21");
        }
        if (rule22Score(resolution)) {
            problems.add("RESOLU_22");
        }
        if (rule23LimitAmount(resolution)) {
            problems.add("RESOLU_23");
        }
        if (rule24Term(resolution)) {
            problems.add("RESOLU_24");
        }
        if (rule25RatePercent(resolution)) {
            problems.add("RESOLU_25");
        }
        if (rule26Attempts(resolution)) {
            problems.add("RESOLU_26");
        }
        if (rule27FeeAmount(resolution)) {
            problems.add("RESOLU_27");
        }
        if (rule28Amount(resolution)) {
            problems.add("RESOLU_28");
        }
        if (rule29Priority(resolution)) {
            problems.add("RESOLU_29");
        }
        if (rule30Score(resolution)) {
            problems.add("RESOLU_30");
        }
        if (rule31LimitAmount(resolution)) {
            problems.add("RESOLU_31");
        }
        if (rule32Term(resolution)) {
            problems.add("RESOLU_32");
        }
        if (rule33RatePercent(resolution)) {
            problems.add("RESOLU_33");
        }
        if (rule34Attempts(resolution)) {
            problems.add("RESOLU_34");
        }
        if (rule35FeeAmount(resolution)) {
            problems.add("RESOLU_35");
        }
        if (rule36Amount(resolution)) {
            problems.add("RESOLU_36");
        }
        if (rule37Priority(resolution)) {
            problems.add("RESOLU_37");
        }
        if (rule38Score(resolution)) {
            problems.add("RESOLU_38");
        }
        if (rule39LimitAmount(resolution)) {
            problems.add("RESOLU_39");
        }
        if (rule40Term(resolution)) {
            problems.add("RESOLU_40");
        }
        if (rule41RatePercent(resolution)) {
            problems.add("RESOLU_41");
        }
        if (rule42Attempts(resolution)) {
            problems.add("RESOLU_42");
        }
        if (rule43FeeAmount(resolution)) {
            problems.add("RESOLU_43");
        }
        if (rule44Amount(resolution)) {
            problems.add("RESOLU_44");
        }
        if (rule45Priority(resolution)) {
            problems.add("RESOLU_45");
        }
        if (rule46Score(resolution)) {
            problems.add("RESOLU_46");
        }
        if (rule47LimitAmount(resolution)) {
            problems.add("RESOLU_47");
        }
        if (rule48Term(resolution)) {
            problems.add("RESOLU_48");
        }
        if (rule49RatePercent(resolution)) {
            problems.add("RESOLU_49");
        }
        if (rule50Attempts(resolution)) {
            problems.add("RESOLU_50");
        }
        if (rule51FeeAmount(resolution)) {
            problems.add("RESOLU_51");
        }
        if (rule52Amount(resolution)) {
            problems.add("RESOLU_52");
        }
        if (rule53Priority(resolution)) {
            problems.add("RESOLU_53");
        }
        if (rule54Score(resolution)) {
            problems.add("RESOLU_54");
        }
        if (rule55LimitAmount(resolution)) {
            problems.add("RESOLU_55");
        }
        if (rule56Term(resolution)) {
            problems.add("RESOLU_56");
        }
        if (rule57RatePercent(resolution)) {
            problems.add("RESOLU_57");
        }
        if (rule58Attempts(resolution)) {
            problems.add("RESOLU_58");
        }
        if (rule59FeeAmount(resolution)) {
            problems.add("RESOLU_59");
        }
        if (rule60Amount(resolution)) {
            problems.add("RESOLU_60");
        }
        if (rule61Priority(resolution)) {
            problems.add("RESOLU_61");
        }
        if (rule62Score(resolution)) {
            problems.add("RESOLU_62");
        }
        if (rule63LimitAmount(resolution)) {
            problems.add("RESOLU_63");
        }
        if (rule64Term(resolution)) {
            problems.add("RESOLU_64");
        }
        if (rule65RatePercent(resolution)) {
            problems.add("RESOLU_65");
        }
        if (rule66Attempts(resolution)) {
            problems.add("RESOLU_66");
        }
        if (rule67FeeAmount(resolution)) {
            problems.add("RESOLU_67");
        }
        if (rule68Amount(resolution)) {
            problems.add("RESOLU_68");
        }
        if (rule69Priority(resolution)) {
            problems.add("RESOLU_69");
        }
        if (rule70Score(resolution)) {
            problems.add("RESOLU_70");
        }
        if (rule71LimitAmount(resolution)) {
            problems.add("RESOLU_71");
        }
        if (rule72Term(resolution)) {
            problems.add("RESOLU_72");
        }
        if (rule73RatePercent(resolution)) {
            problems.add("RESOLU_73");
        }
        if (rule74Attempts(resolution)) {
            problems.add("RESOLU_74");
        }
        if (rule75FeeAmount(resolution)) {
            problems.add("RESOLU_75");
        }
        if (rule76Amount(resolution)) {
            problems.add("RESOLU_76");
        }
        if (rule77Priority(resolution)) {
            problems.add("RESOLU_77");
        }
        if (rule78Score(resolution)) {
            problems.add("RESOLU_78");
        }
        if (rule79LimitAmount(resolution)) {
            problems.add("RESOLU_79");
        }
        if (rule80Term(resolution)) {
            problems.add("RESOLU_80");
        }
        if (rule81RatePercent(resolution)) {
            problems.add("RESOLU_81");
        }
        if (rule82Attempts(resolution)) {
            problems.add("RESOLU_82");
        }
        if (rule83FeeAmount(resolution)) {
            problems.add("RESOLU_83");
        }
        if (rule84Amount(resolution)) {
            problems.add("RESOLU_84");
        }
        if (rule85Priority(resolution)) {
            problems.add("RESOLU_85");
        }
        if (rule86Score(resolution)) {
            problems.add("RESOLU_86");
        }
        if (rule87LimitAmount(resolution)) {
            problems.add("RESOLU_87");
        }
        if (rule88Term(resolution)) {
            problems.add("RESOLU_88");
        }
        if (rule89RatePercent(resolution)) {
            problems.add("RESOLU_89");
        }
        if (rule90Attempts(resolution)) {
            problems.add("RESOLU_90");
        }
        if (rule91FeeAmount(resolution)) {
            problems.add("RESOLU_91");
        }
        if (rule92Amount(resolution)) {
            problems.add("RESOLU_92");
        }
        if (rule93Priority(resolution)) {
            problems.add("RESOLU_93");
        }
        if (rule94Score(resolution)) {
            problems.add("RESOLU_94");
        }
        if (rule95LimitAmount(resolution)) {
            problems.add("RESOLU_95");
        }
        if (rule96Term(resolution)) {
            problems.add("RESOLU_96");
        }
        if (rule97RatePercent(resolution)) {
            problems.add("RESOLU_97");
        }
        return problems;
    }

    /** RESOLU_01: ratePercent >= 7.26. */
    boolean rule1RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("7.26")) >= 0;
    }

    /** RESOLU_02: attempts >= 18. */
    boolean rule2Attempts(Resolution resolution) {
        return resolution.getAttempts() >= 18;
    }

    /** RESOLU_03: feeAmount >= 250. */
    boolean rule3FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RESOLU_04: amount < 5000. */
    boolean rule4Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RESOLU_05: priority >= 23. */
    boolean rule5Priority(Resolution resolution) {
        return resolution.getPriority() >= 23;
    }

    /** RESOLU_06: score >= 5. */
    boolean rule6Score(Resolution resolution) {
        return resolution.getScore() >= 5;
    }

    /** RESOLU_07: limitAmount > 2500. */
    boolean rule7LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RESOLU_08: term >= 16. */
    boolean rule8Term(Resolution resolution) {
        return resolution.getTerm() >= 16;
    }

    /** RESOLU_09: ratePercent >= 14.81. */
    boolean rule9RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("14.81")) >= 0;
    }

    /** RESOLU_10: attempts < 40. */
    boolean rule10Attempts(Resolution resolution) {
        return resolution.getAttempts() < 40;
    }

    /** RESOLU_11: feeAmount > 1000. */
    boolean rule11FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RESOLU_12: amount < 5000. */
    boolean rule12Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RESOLU_13: priority > 18. */
    boolean rule13Priority(Resolution resolution) {
        return resolution.getPriority() > 18;
    }

    /** RESOLU_14: score > 12. */
    boolean rule14Score(Resolution resolution) {
        return resolution.getScore() > 12;
    }

    /** RESOLU_15: limitAmount > 1000. */
    boolean rule15LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RESOLU_16: term > 5. */
    boolean rule16Term(Resolution resolution) {
        return resolution.getTerm() > 5;
    }

    /** RESOLU_17: ratePercent >= 13.36. */
    boolean rule17RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("13.36")) >= 0;
    }

    /** RESOLU_18: attempts > 8. */
    boolean rule18Attempts(Resolution resolution) {
        return resolution.getAttempts() > 8;
    }

    /** RESOLU_19: feeAmount >= 1000. */
    boolean rule19FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RESOLU_20: amount > 10000. */
    boolean rule20Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RESOLU_21: priority > 31. */
    boolean rule21Priority(Resolution resolution) {
        return resolution.getPriority() > 31;
    }

    /** RESOLU_22: score > 18. */
    boolean rule22Score(Resolution resolution) {
        return resolution.getScore() > 18;
    }

    /** RESOLU_23: limitAmount > 250. */
    boolean rule23LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RESOLU_24: term > 27. */
    boolean rule24Term(Resolution resolution) {
        return resolution.getTerm() > 27;
    }

    /** RESOLU_25: ratePercent >= 29.38. */
    boolean rule25RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("29.38")) >= 0;
    }

    /** RESOLU_26: attempts < 25. */
    boolean rule26Attempts(Resolution resolution) {
        return resolution.getAttempts() < 25;
    }

    /** RESOLU_27: feeAmount >= 500. */
    boolean rule27FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RESOLU_28: amount > 5000. */
    boolean rule28Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RESOLU_29: priority < 2. */
    boolean rule29Priority(Resolution resolution) {
        return resolution.getPriority() < 2;
    }

    /** RESOLU_30: score >= 3. */
    boolean rule30Score(Resolution resolution) {
        return resolution.getScore() >= 3;
    }

    /** RESOLU_31: limitAmount < 250. */
    boolean rule31LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RESOLU_32: term > 29. */
    boolean rule32Term(Resolution resolution) {
        return resolution.getTerm() > 29;
    }

    /** RESOLU_33: ratePercent > 4.49. */
    boolean rule33RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("4.49")) > 0;
    }

    /** RESOLU_34: attempts >= 17. */
    boolean rule34Attempts(Resolution resolution) {
        return resolution.getAttempts() >= 17;
    }

    /** RESOLU_35: feeAmount > 1000. */
    boolean rule35FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RESOLU_36: amount > 500. */
    boolean rule36Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RESOLU_37: priority < 6. */
    boolean rule37Priority(Resolution resolution) {
        return resolution.getPriority() < 6;
    }

    /** RESOLU_38: score > 2. */
    boolean rule38Score(Resolution resolution) {
        return resolution.getScore() > 2;
    }

    /** RESOLU_39: limitAmount >= 250. */
    boolean rule39LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RESOLU_40: term >= 34. */
    boolean rule40Term(Resolution resolution) {
        return resolution.getTerm() >= 34;
    }

    /** RESOLU_41: ratePercent >= 20.55. */
    boolean rule41RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("20.55")) >= 0;
    }

    /** RESOLU_42: attempts >= 19. */
    boolean rule42Attempts(Resolution resolution) {
        return resolution.getAttempts() >= 19;
    }

    /** RESOLU_43: feeAmount > 1000. */
    boolean rule43FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RESOLU_44: amount >= 1000. */
    boolean rule44Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RESOLU_45: priority > 11. */
    boolean rule45Priority(Resolution resolution) {
        return resolution.getPriority() > 11;
    }

    /** RESOLU_46: score < 4. */
    boolean rule46Score(Resolution resolution) {
        return resolution.getScore() < 4;
    }

    /** RESOLU_47: limitAmount >= 1000. */
    boolean rule47LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RESOLU_48: term < 8. */
    boolean rule48Term(Resolution resolution) {
        return resolution.getTerm() < 8;
    }

    /** RESOLU_49: ratePercent > 27.71. */
    boolean rule49RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("27.71")) > 0;
    }

    /** RESOLU_50: attempts >= 39. */
    boolean rule50Attempts(Resolution resolution) {
        return resolution.getAttempts() >= 39;
    }

    /** RESOLU_51: feeAmount > 5000. */
    boolean rule51FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RESOLU_52: amount > 5000. */
    boolean rule52Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RESOLU_53: priority >= 19. */
    boolean rule53Priority(Resolution resolution) {
        return resolution.getPriority() >= 19;
    }

    /** RESOLU_54: score > 17. */
    boolean rule54Score(Resolution resolution) {
        return resolution.getScore() > 17;
    }

    /** RESOLU_55: limitAmount >= 5000. */
    boolean rule55LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RESOLU_56: term > 12. */
    boolean rule56Term(Resolution resolution) {
        return resolution.getTerm() > 12;
    }

    /** RESOLU_57: ratePercent >= 25.66. */
    boolean rule57RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("25.66")) >= 0;
    }

    /** RESOLU_58: attempts < 21. */
    boolean rule58Attempts(Resolution resolution) {
        return resolution.getAttempts() < 21;
    }

    /** RESOLU_59: feeAmount < 2500. */
    boolean rule59FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RESOLU_60: amount >= 25000. */
    boolean rule60Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RESOLU_61: priority < 16. */
    boolean rule61Priority(Resolution resolution) {
        return resolution.getPriority() < 16;
    }

    /** RESOLU_62: score < 38. */
    boolean rule62Score(Resolution resolution) {
        return resolution.getScore() < 38;
    }

    /** RESOLU_63: limitAmount >= 25000. */
    boolean rule63LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RESOLU_64: term > 3. */
    boolean rule64Term(Resolution resolution) {
        return resolution.getTerm() > 3;
    }

    /** RESOLU_65: ratePercent >= 14.6. */
    boolean rule65RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("14.6")) >= 0;
    }

    /** RESOLU_66: attempts >= 23. */
    boolean rule66Attempts(Resolution resolution) {
        return resolution.getAttempts() >= 23;
    }

    /** RESOLU_67: feeAmount >= 10000. */
    boolean rule67FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RESOLU_68: amount >= 250. */
    boolean rule68Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RESOLU_69: priority < 26. */
    boolean rule69Priority(Resolution resolution) {
        return resolution.getPriority() < 26;
    }

    /** RESOLU_70: score >= 29. */
    boolean rule70Score(Resolution resolution) {
        return resolution.getScore() >= 29;
    }

    /** RESOLU_71: limitAmount < 25000. */
    boolean rule71LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RESOLU_72: term > 35. */
    boolean rule72Term(Resolution resolution) {
        return resolution.getTerm() > 35;
    }

    /** RESOLU_73: ratePercent >= 29.77. */
    boolean rule73RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("29.77")) >= 0;
    }

    /** RESOLU_74: attempts > 2. */
    boolean rule74Attempts(Resolution resolution) {
        return resolution.getAttempts() > 2;
    }

    /** RESOLU_75: feeAmount > 1000. */
    boolean rule75FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RESOLU_76: amount < 2500. */
    boolean rule76Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RESOLU_77: priority >= 6. */
    boolean rule77Priority(Resolution resolution) {
        return resolution.getPriority() >= 6;
    }

    /** RESOLU_78: score >= 22. */
    boolean rule78Score(Resolution resolution) {
        return resolution.getScore() >= 22;
    }

    /** RESOLU_79: limitAmount < 250. */
    boolean rule79LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RESOLU_80: term < 24. */
    boolean rule80Term(Resolution resolution) {
        return resolution.getTerm() < 24;
    }

    /** RESOLU_81: ratePercent >= 6.81. */
    boolean rule81RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("6.81")) >= 0;
    }

    /** RESOLU_82: attempts > 7. */
    boolean rule82Attempts(Resolution resolution) {
        return resolution.getAttempts() > 7;
    }

    /** RESOLU_83: feeAmount < 5000. */
    boolean rule83FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RESOLU_84: amount >= 250. */
    boolean rule84Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RESOLU_85: priority < 15. */
    boolean rule85Priority(Resolution resolution) {
        return resolution.getPriority() < 15;
    }

    /** RESOLU_86: score >= 17. */
    boolean rule86Score(Resolution resolution) {
        return resolution.getScore() >= 17;
    }

    /** RESOLU_87: limitAmount < 2500. */
    boolean rule87LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RESOLU_88: term > 8. */
    boolean rule88Term(Resolution resolution) {
        return resolution.getTerm() > 8;
    }

    /** RESOLU_89: ratePercent > 1.41. */
    boolean rule89RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("1.41")) > 0;
    }

    /** RESOLU_90: attempts < 23. */
    boolean rule90Attempts(Resolution resolution) {
        return resolution.getAttempts() < 23;
    }

    /** RESOLU_91: feeAmount < 500. */
    boolean rule91FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RESOLU_92: amount < 10000. */
    boolean rule92Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RESOLU_93: priority > 25. */
    boolean rule93Priority(Resolution resolution) {
        return resolution.getPriority() > 25;
    }

    /** RESOLU_94: score >= 40. */
    boolean rule94Score(Resolution resolution) {
        return resolution.getScore() >= 40;
    }

    /** RESOLU_95: limitAmount >= 1000. */
    boolean rule95LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RESOLU_96: term > 13. */
    boolean rule96Term(Resolution resolution) {
        return resolution.getTerm() > 13;
    }

    /** RESOLU_97: ratePercent < 21.33. */
    boolean rule97RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("21.33")) < 0;
    }
}

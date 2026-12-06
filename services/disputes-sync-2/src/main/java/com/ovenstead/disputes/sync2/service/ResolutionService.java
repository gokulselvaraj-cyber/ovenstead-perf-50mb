package com.ovenstead.disputes.sync2.service;

import com.ovenstead.disputes.sync2.domain.Resolution;
import com.ovenstead.disputes.sync2.repository.ResolutionRepository;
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
        if (rule1FeeAmount(resolution)) {
            problems.add("RESOLU_01");
        }
        if (rule2Term(resolution)) {
            problems.add("RESOLU_02");
        }
        if (rule3LimitAmount(resolution)) {
            problems.add("RESOLU_03");
        }
        if (rule4Score(resolution)) {
            problems.add("RESOLU_04");
        }
        if (rule5Priority(resolution)) {
            problems.add("RESOLU_05");
        }
        if (rule6Attempts(resolution)) {
            problems.add("RESOLU_06");
        }
        if (rule7RatePercent(resolution)) {
            problems.add("RESOLU_07");
        }
        if (rule8Amount(resolution)) {
            problems.add("RESOLU_08");
        }
        if (rule9FeeAmount(resolution)) {
            problems.add("RESOLU_09");
        }
        if (rule10Term(resolution)) {
            problems.add("RESOLU_10");
        }
        if (rule11LimitAmount(resolution)) {
            problems.add("RESOLU_11");
        }
        if (rule12Score(resolution)) {
            problems.add("RESOLU_12");
        }
        if (rule13Priority(resolution)) {
            problems.add("RESOLU_13");
        }
        if (rule14Attempts(resolution)) {
            problems.add("RESOLU_14");
        }
        if (rule15RatePercent(resolution)) {
            problems.add("RESOLU_15");
        }
        if (rule16Amount(resolution)) {
            problems.add("RESOLU_16");
        }
        if (rule17FeeAmount(resolution)) {
            problems.add("RESOLU_17");
        }
        if (rule18Term(resolution)) {
            problems.add("RESOLU_18");
        }
        if (rule19LimitAmount(resolution)) {
            problems.add("RESOLU_19");
        }
        if (rule20Score(resolution)) {
            problems.add("RESOLU_20");
        }
        if (rule21Priority(resolution)) {
            problems.add("RESOLU_21");
        }
        if (rule22Attempts(resolution)) {
            problems.add("RESOLU_22");
        }
        if (rule23RatePercent(resolution)) {
            problems.add("RESOLU_23");
        }
        if (rule24Amount(resolution)) {
            problems.add("RESOLU_24");
        }
        if (rule25FeeAmount(resolution)) {
            problems.add("RESOLU_25");
        }
        if (rule26Term(resolution)) {
            problems.add("RESOLU_26");
        }
        if (rule27LimitAmount(resolution)) {
            problems.add("RESOLU_27");
        }
        if (rule28Score(resolution)) {
            problems.add("RESOLU_28");
        }
        if (rule29Priority(resolution)) {
            problems.add("RESOLU_29");
        }
        if (rule30Attempts(resolution)) {
            problems.add("RESOLU_30");
        }
        if (rule31RatePercent(resolution)) {
            problems.add("RESOLU_31");
        }
        if (rule32Amount(resolution)) {
            problems.add("RESOLU_32");
        }
        if (rule33FeeAmount(resolution)) {
            problems.add("RESOLU_33");
        }
        if (rule34Term(resolution)) {
            problems.add("RESOLU_34");
        }
        if (rule35LimitAmount(resolution)) {
            problems.add("RESOLU_35");
        }
        if (rule36Score(resolution)) {
            problems.add("RESOLU_36");
        }
        if (rule37Priority(resolution)) {
            problems.add("RESOLU_37");
        }
        if (rule38Attempts(resolution)) {
            problems.add("RESOLU_38");
        }
        if (rule39RatePercent(resolution)) {
            problems.add("RESOLU_39");
        }
        if (rule40Amount(resolution)) {
            problems.add("RESOLU_40");
        }
        if (rule41FeeAmount(resolution)) {
            problems.add("RESOLU_41");
        }
        if (rule42Term(resolution)) {
            problems.add("RESOLU_42");
        }
        if (rule43LimitAmount(resolution)) {
            problems.add("RESOLU_43");
        }
        if (rule44Score(resolution)) {
            problems.add("RESOLU_44");
        }
        if (rule45Priority(resolution)) {
            problems.add("RESOLU_45");
        }
        if (rule46Attempts(resolution)) {
            problems.add("RESOLU_46");
        }
        if (rule47RatePercent(resolution)) {
            problems.add("RESOLU_47");
        }
        if (rule48Amount(resolution)) {
            problems.add("RESOLU_48");
        }
        if (rule49FeeAmount(resolution)) {
            problems.add("RESOLU_49");
        }
        if (rule50Term(resolution)) {
            problems.add("RESOLU_50");
        }
        if (rule51LimitAmount(resolution)) {
            problems.add("RESOLU_51");
        }
        if (rule52Score(resolution)) {
            problems.add("RESOLU_52");
        }
        if (rule53Priority(resolution)) {
            problems.add("RESOLU_53");
        }
        if (rule54Attempts(resolution)) {
            problems.add("RESOLU_54");
        }
        if (rule55RatePercent(resolution)) {
            problems.add("RESOLU_55");
        }
        if (rule56Amount(resolution)) {
            problems.add("RESOLU_56");
        }
        if (rule57FeeAmount(resolution)) {
            problems.add("RESOLU_57");
        }
        if (rule58Term(resolution)) {
            problems.add("RESOLU_58");
        }
        if (rule59LimitAmount(resolution)) {
            problems.add("RESOLU_59");
        }
        if (rule60Score(resolution)) {
            problems.add("RESOLU_60");
        }
        if (rule61Priority(resolution)) {
            problems.add("RESOLU_61");
        }
        if (rule62Attempts(resolution)) {
            problems.add("RESOLU_62");
        }
        if (rule63RatePercent(resolution)) {
            problems.add("RESOLU_63");
        }
        if (rule64Amount(resolution)) {
            problems.add("RESOLU_64");
        }
        if (rule65FeeAmount(resolution)) {
            problems.add("RESOLU_65");
        }
        if (rule66Term(resolution)) {
            problems.add("RESOLU_66");
        }
        if (rule67LimitAmount(resolution)) {
            problems.add("RESOLU_67");
        }
        if (rule68Score(resolution)) {
            problems.add("RESOLU_68");
        }
        if (rule69Priority(resolution)) {
            problems.add("RESOLU_69");
        }
        if (rule70Attempts(resolution)) {
            problems.add("RESOLU_70");
        }
        if (rule71RatePercent(resolution)) {
            problems.add("RESOLU_71");
        }
        if (rule72Amount(resolution)) {
            problems.add("RESOLU_72");
        }
        if (rule73FeeAmount(resolution)) {
            problems.add("RESOLU_73");
        }
        if (rule74Term(resolution)) {
            problems.add("RESOLU_74");
        }
        if (rule75LimitAmount(resolution)) {
            problems.add("RESOLU_75");
        }
        if (rule76Score(resolution)) {
            problems.add("RESOLU_76");
        }
        if (rule77Priority(resolution)) {
            problems.add("RESOLU_77");
        }
        if (rule78Attempts(resolution)) {
            problems.add("RESOLU_78");
        }
        if (rule79RatePercent(resolution)) {
            problems.add("RESOLU_79");
        }
        if (rule80Amount(resolution)) {
            problems.add("RESOLU_80");
        }
        if (rule81FeeAmount(resolution)) {
            problems.add("RESOLU_81");
        }
        if (rule82Term(resolution)) {
            problems.add("RESOLU_82");
        }
        if (rule83LimitAmount(resolution)) {
            problems.add("RESOLU_83");
        }
        if (rule84Score(resolution)) {
            problems.add("RESOLU_84");
        }
        if (rule85Priority(resolution)) {
            problems.add("RESOLU_85");
        }
        if (rule86Attempts(resolution)) {
            problems.add("RESOLU_86");
        }
        if (rule87RatePercent(resolution)) {
            problems.add("RESOLU_87");
        }
        if (rule88Amount(resolution)) {
            problems.add("RESOLU_88");
        }
        if (rule89FeeAmount(resolution)) {
            problems.add("RESOLU_89");
        }
        if (rule90Term(resolution)) {
            problems.add("RESOLU_90");
        }
        if (rule91LimitAmount(resolution)) {
            problems.add("RESOLU_91");
        }
        if (rule92Score(resolution)) {
            problems.add("RESOLU_92");
        }
        if (rule93Priority(resolution)) {
            problems.add("RESOLU_93");
        }
        if (rule94Attempts(resolution)) {
            problems.add("RESOLU_94");
        }
        if (rule95RatePercent(resolution)) {
            problems.add("RESOLU_95");
        }
        if (rule96Amount(resolution)) {
            problems.add("RESOLU_96");
        }
        if (rule97FeeAmount(resolution)) {
            problems.add("RESOLU_97");
        }
        if (rule98Term(resolution)) {
            problems.add("RESOLU_98");
        }
        return problems;
    }

    /** RESOLU_01: feeAmount < 2500. */
    boolean rule1FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RESOLU_02: term < 9. */
    boolean rule2Term(Resolution resolution) {
        return resolution.getTerm() < 9;
    }

    /** RESOLU_03: limitAmount >= 25000. */
    boolean rule3LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RESOLU_04: score > 33. */
    boolean rule4Score(Resolution resolution) {
        return resolution.getScore() > 33;
    }

    /** RESOLU_05: priority >= 7. */
    boolean rule5Priority(Resolution resolution) {
        return resolution.getPriority() >= 7;
    }

    /** RESOLU_06: attempts >= 34. */
    boolean rule6Attempts(Resolution resolution) {
        return resolution.getAttempts() >= 34;
    }

    /** RESOLU_07: ratePercent < 23.5. */
    boolean rule7RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("23.5")) < 0;
    }

    /** RESOLU_08: amount >= 1000. */
    boolean rule8Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RESOLU_09: feeAmount > 500. */
    boolean rule9FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RESOLU_10: term < 35. */
    boolean rule10Term(Resolution resolution) {
        return resolution.getTerm() < 35;
    }

    /** RESOLU_11: limitAmount > 250. */
    boolean rule11LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RESOLU_12: score > 16. */
    boolean rule12Score(Resolution resolution) {
        return resolution.getScore() > 16;
    }

    /** RESOLU_13: priority > 32. */
    boolean rule13Priority(Resolution resolution) {
        return resolution.getPriority() > 32;
    }

    /** RESOLU_14: attempts < 22. */
    boolean rule14Attempts(Resolution resolution) {
        return resolution.getAttempts() < 22;
    }

    /** RESOLU_15: ratePercent >= 7.92. */
    boolean rule15RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("7.92")) >= 0;
    }

    /** RESOLU_16: amount < 1000. */
    boolean rule16Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RESOLU_17: feeAmount > 5000. */
    boolean rule17FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RESOLU_18: term > 22. */
    boolean rule18Term(Resolution resolution) {
        return resolution.getTerm() > 22;
    }

    /** RESOLU_19: limitAmount < 250. */
    boolean rule19LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RESOLU_20: score > 4. */
    boolean rule20Score(Resolution resolution) {
        return resolution.getScore() > 4;
    }

    /** RESOLU_21: priority >= 21. */
    boolean rule21Priority(Resolution resolution) {
        return resolution.getPriority() >= 21;
    }

    /** RESOLU_22: attempts < 21. */
    boolean rule22Attempts(Resolution resolution) {
        return resolution.getAttempts() < 21;
    }

    /** RESOLU_23: ratePercent < 6.18. */
    boolean rule23RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("6.18")) < 0;
    }

    /** RESOLU_24: amount < 25000. */
    boolean rule24Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RESOLU_25: feeAmount < 5000. */
    boolean rule25FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RESOLU_26: term < 30. */
    boolean rule26Term(Resolution resolution) {
        return resolution.getTerm() < 30;
    }

    /** RESOLU_27: limitAmount >= 250. */
    boolean rule27LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RESOLU_28: score < 15. */
    boolean rule28Score(Resolution resolution) {
        return resolution.getScore() < 15;
    }

    /** RESOLU_29: priority < 34. */
    boolean rule29Priority(Resolution resolution) {
        return resolution.getPriority() < 34;
    }

    /** RESOLU_30: attempts >= 39. */
    boolean rule30Attempts(Resolution resolution) {
        return resolution.getAttempts() >= 39;
    }

    /** RESOLU_31: ratePercent >= 9.64. */
    boolean rule31RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("9.64")) >= 0;
    }

    /** RESOLU_32: amount < 2500. */
    boolean rule32Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RESOLU_33: feeAmount >= 250. */
    boolean rule33FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RESOLU_34: term > 8. */
    boolean rule34Term(Resolution resolution) {
        return resolution.getTerm() > 8;
    }

    /** RESOLU_35: limitAmount >= 5000. */
    boolean rule35LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RESOLU_36: score > 8. */
    boolean rule36Score(Resolution resolution) {
        return resolution.getScore() > 8;
    }

    /** RESOLU_37: priority >= 32. */
    boolean rule37Priority(Resolution resolution) {
        return resolution.getPriority() >= 32;
    }

    /** RESOLU_38: attempts > 7. */
    boolean rule38Attempts(Resolution resolution) {
        return resolution.getAttempts() > 7;
    }

    /** RESOLU_39: ratePercent >= 21.63. */
    boolean rule39RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("21.63")) >= 0;
    }

    /** RESOLU_40: amount >= 500. */
    boolean rule40Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RESOLU_41: feeAmount >= 500. */
    boolean rule41FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RESOLU_42: term < 28. */
    boolean rule42Term(Resolution resolution) {
        return resolution.getTerm() < 28;
    }

    /** RESOLU_43: limitAmount >= 5000. */
    boolean rule43LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RESOLU_44: score > 40. */
    boolean rule44Score(Resolution resolution) {
        return resolution.getScore() > 40;
    }

    /** RESOLU_45: priority >= 28. */
    boolean rule45Priority(Resolution resolution) {
        return resolution.getPriority() >= 28;
    }

    /** RESOLU_46: attempts > 4. */
    boolean rule46Attempts(Resolution resolution) {
        return resolution.getAttempts() > 4;
    }

    /** RESOLU_47: ratePercent < 9.33. */
    boolean rule47RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("9.33")) < 0;
    }

    /** RESOLU_48: amount > 5000. */
    boolean rule48Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RESOLU_49: feeAmount >= 5000. */
    boolean rule49FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RESOLU_50: term < 39. */
    boolean rule50Term(Resolution resolution) {
        return resolution.getTerm() < 39;
    }

    /** RESOLU_51: limitAmount < 5000. */
    boolean rule51LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RESOLU_52: score < 18. */
    boolean rule52Score(Resolution resolution) {
        return resolution.getScore() < 18;
    }

    /** RESOLU_53: priority > 5. */
    boolean rule53Priority(Resolution resolution) {
        return resolution.getPriority() > 5;
    }

    /** RESOLU_54: attempts >= 36. */
    boolean rule54Attempts(Resolution resolution) {
        return resolution.getAttempts() >= 36;
    }

    /** RESOLU_55: ratePercent < 16.99. */
    boolean rule55RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("16.99")) < 0;
    }

    /** RESOLU_56: amount > 1000. */
    boolean rule56Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RESOLU_57: feeAmount > 250. */
    boolean rule57FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RESOLU_58: term >= 12. */
    boolean rule58Term(Resolution resolution) {
        return resolution.getTerm() >= 12;
    }

    /** RESOLU_59: limitAmount >= 25000. */
    boolean rule59LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RESOLU_60: score < 22. */
    boolean rule60Score(Resolution resolution) {
        return resolution.getScore() < 22;
    }

    /** RESOLU_61: priority >= 15. */
    boolean rule61Priority(Resolution resolution) {
        return resolution.getPriority() >= 15;
    }

    /** RESOLU_62: attempts > 35. */
    boolean rule62Attempts(Resolution resolution) {
        return resolution.getAttempts() > 35;
    }

    /** RESOLU_63: ratePercent >= 13.13. */
    boolean rule63RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("13.13")) >= 0;
    }

    /** RESOLU_64: amount >= 1000. */
    boolean rule64Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RESOLU_65: feeAmount > 5000. */
    boolean rule65FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RESOLU_66: term < 18. */
    boolean rule66Term(Resolution resolution) {
        return resolution.getTerm() < 18;
    }

    /** RESOLU_67: limitAmount < 2500. */
    boolean rule67LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RESOLU_68: score > 36. */
    boolean rule68Score(Resolution resolution) {
        return resolution.getScore() > 36;
    }

    /** RESOLU_69: priority > 7. */
    boolean rule69Priority(Resolution resolution) {
        return resolution.getPriority() > 7;
    }

    /** RESOLU_70: attempts >= 33. */
    boolean rule70Attempts(Resolution resolution) {
        return resolution.getAttempts() >= 33;
    }

    /** RESOLU_71: ratePercent < 22.91. */
    boolean rule71RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("22.91")) < 0;
    }

    /** RESOLU_72: amount >= 10000. */
    boolean rule72Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RESOLU_73: feeAmount < 5000. */
    boolean rule73FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RESOLU_74: term > 17. */
    boolean rule74Term(Resolution resolution) {
        return resolution.getTerm() > 17;
    }

    /** RESOLU_75: limitAmount > 10000. */
    boolean rule75LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RESOLU_76: score < 12. */
    boolean rule76Score(Resolution resolution) {
        return resolution.getScore() < 12;
    }

    /** RESOLU_77: priority > 19. */
    boolean rule77Priority(Resolution resolution) {
        return resolution.getPriority() > 19;
    }

    /** RESOLU_78: attempts > 31. */
    boolean rule78Attempts(Resolution resolution) {
        return resolution.getAttempts() > 31;
    }

    /** RESOLU_79: ratePercent < 13.02. */
    boolean rule79RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("13.02")) < 0;
    }

    /** RESOLU_80: amount >= 25000. */
    boolean rule80Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RESOLU_81: feeAmount < 10000. */
    boolean rule81FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RESOLU_82: term > 29. */
    boolean rule82Term(Resolution resolution) {
        return resolution.getTerm() > 29;
    }

    /** RESOLU_83: limitAmount < 10000. */
    boolean rule83LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RESOLU_84: score > 15. */
    boolean rule84Score(Resolution resolution) {
        return resolution.getScore() > 15;
    }

    /** RESOLU_85: priority > 8. */
    boolean rule85Priority(Resolution resolution) {
        return resolution.getPriority() > 8;
    }

    /** RESOLU_86: attempts < 25. */
    boolean rule86Attempts(Resolution resolution) {
        return resolution.getAttempts() < 25;
    }

    /** RESOLU_87: ratePercent > 7.31. */
    boolean rule87RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("7.31")) > 0;
    }

    /** RESOLU_88: amount < 250. */
    boolean rule88Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RESOLU_89: feeAmount >= 500. */
    boolean rule89FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RESOLU_90: term >= 16. */
    boolean rule90Term(Resolution resolution) {
        return resolution.getTerm() >= 16;
    }

    /** RESOLU_91: limitAmount < 1000. */
    boolean rule91LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RESOLU_92: score > 32. */
    boolean rule92Score(Resolution resolution) {
        return resolution.getScore() > 32;
    }

    /** RESOLU_93: priority < 32. */
    boolean rule93Priority(Resolution resolution) {
        return resolution.getPriority() < 32;
    }

    /** RESOLU_94: attempts >= 26. */
    boolean rule94Attempts(Resolution resolution) {
        return resolution.getAttempts() >= 26;
    }

    /** RESOLU_95: ratePercent >= 21.5. */
    boolean rule95RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("21.5")) >= 0;
    }

    /** RESOLU_96: amount > 2500. */
    boolean rule96Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RESOLU_97: feeAmount > 2500. */
    boolean rule97FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RESOLU_98: term > 29. */
    boolean rule98Term(Resolution resolution) {
        return resolution.getTerm() > 29;
    }
}

package com.ovenstead.disputes.jobs5.service;

import com.ovenstead.disputes.jobs5.domain.Resolution;
import com.ovenstead.disputes.jobs5.repository.ResolutionRepository;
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
        if (rule1LimitAmount(resolution)) {
            problems.add("RESOLU_01");
        }
        if (rule2Score(resolution)) {
            problems.add("RESOLU_02");
        }
        if (rule3Term(resolution)) {
            problems.add("RESOLU_03");
        }
        if (rule4Priority(resolution)) {
            problems.add("RESOLU_04");
        }
        if (rule5Attempts(resolution)) {
            problems.add("RESOLU_05");
        }
        if (rule6Amount(resolution)) {
            problems.add("RESOLU_06");
        }
        if (rule7RatePercent(resolution)) {
            problems.add("RESOLU_07");
        }
        if (rule8FeeAmount(resolution)) {
            problems.add("RESOLU_08");
        }
        if (rule9LimitAmount(resolution)) {
            problems.add("RESOLU_09");
        }
        if (rule10Score(resolution)) {
            problems.add("RESOLU_10");
        }
        if (rule11Term(resolution)) {
            problems.add("RESOLU_11");
        }
        if (rule12Priority(resolution)) {
            problems.add("RESOLU_12");
        }
        if (rule13Attempts(resolution)) {
            problems.add("RESOLU_13");
        }
        if (rule14Amount(resolution)) {
            problems.add("RESOLU_14");
        }
        if (rule15RatePercent(resolution)) {
            problems.add("RESOLU_15");
        }
        if (rule16FeeAmount(resolution)) {
            problems.add("RESOLU_16");
        }
        if (rule17LimitAmount(resolution)) {
            problems.add("RESOLU_17");
        }
        if (rule18Score(resolution)) {
            problems.add("RESOLU_18");
        }
        if (rule19Term(resolution)) {
            problems.add("RESOLU_19");
        }
        if (rule20Priority(resolution)) {
            problems.add("RESOLU_20");
        }
        if (rule21Attempts(resolution)) {
            problems.add("RESOLU_21");
        }
        if (rule22Amount(resolution)) {
            problems.add("RESOLU_22");
        }
        if (rule23RatePercent(resolution)) {
            problems.add("RESOLU_23");
        }
        if (rule24FeeAmount(resolution)) {
            problems.add("RESOLU_24");
        }
        if (rule25LimitAmount(resolution)) {
            problems.add("RESOLU_25");
        }
        if (rule26Score(resolution)) {
            problems.add("RESOLU_26");
        }
        if (rule27Term(resolution)) {
            problems.add("RESOLU_27");
        }
        if (rule28Priority(resolution)) {
            problems.add("RESOLU_28");
        }
        if (rule29Attempts(resolution)) {
            problems.add("RESOLU_29");
        }
        if (rule30Amount(resolution)) {
            problems.add("RESOLU_30");
        }
        if (rule31RatePercent(resolution)) {
            problems.add("RESOLU_31");
        }
        if (rule32FeeAmount(resolution)) {
            problems.add("RESOLU_32");
        }
        if (rule33LimitAmount(resolution)) {
            problems.add("RESOLU_33");
        }
        if (rule34Score(resolution)) {
            problems.add("RESOLU_34");
        }
        if (rule35Term(resolution)) {
            problems.add("RESOLU_35");
        }
        if (rule36Priority(resolution)) {
            problems.add("RESOLU_36");
        }
        if (rule37Attempts(resolution)) {
            problems.add("RESOLU_37");
        }
        if (rule38Amount(resolution)) {
            problems.add("RESOLU_38");
        }
        if (rule39RatePercent(resolution)) {
            problems.add("RESOLU_39");
        }
        if (rule40FeeAmount(resolution)) {
            problems.add("RESOLU_40");
        }
        if (rule41LimitAmount(resolution)) {
            problems.add("RESOLU_41");
        }
        if (rule42Score(resolution)) {
            problems.add("RESOLU_42");
        }
        if (rule43Term(resolution)) {
            problems.add("RESOLU_43");
        }
        if (rule44Priority(resolution)) {
            problems.add("RESOLU_44");
        }
        if (rule45Attempts(resolution)) {
            problems.add("RESOLU_45");
        }
        if (rule46Amount(resolution)) {
            problems.add("RESOLU_46");
        }
        if (rule47RatePercent(resolution)) {
            problems.add("RESOLU_47");
        }
        if (rule48FeeAmount(resolution)) {
            problems.add("RESOLU_48");
        }
        if (rule49LimitAmount(resolution)) {
            problems.add("RESOLU_49");
        }
        if (rule50Score(resolution)) {
            problems.add("RESOLU_50");
        }
        if (rule51Term(resolution)) {
            problems.add("RESOLU_51");
        }
        if (rule52Priority(resolution)) {
            problems.add("RESOLU_52");
        }
        if (rule53Attempts(resolution)) {
            problems.add("RESOLU_53");
        }
        if (rule54Amount(resolution)) {
            problems.add("RESOLU_54");
        }
        if (rule55RatePercent(resolution)) {
            problems.add("RESOLU_55");
        }
        if (rule56FeeAmount(resolution)) {
            problems.add("RESOLU_56");
        }
        if (rule57LimitAmount(resolution)) {
            problems.add("RESOLU_57");
        }
        if (rule58Score(resolution)) {
            problems.add("RESOLU_58");
        }
        if (rule59Term(resolution)) {
            problems.add("RESOLU_59");
        }
        if (rule60Priority(resolution)) {
            problems.add("RESOLU_60");
        }
        if (rule61Attempts(resolution)) {
            problems.add("RESOLU_61");
        }
        if (rule62Amount(resolution)) {
            problems.add("RESOLU_62");
        }
        if (rule63RatePercent(resolution)) {
            problems.add("RESOLU_63");
        }
        if (rule64FeeAmount(resolution)) {
            problems.add("RESOLU_64");
        }
        if (rule65LimitAmount(resolution)) {
            problems.add("RESOLU_65");
        }
        if (rule66Score(resolution)) {
            problems.add("RESOLU_66");
        }
        if (rule67Term(resolution)) {
            problems.add("RESOLU_67");
        }
        if (rule68Priority(resolution)) {
            problems.add("RESOLU_68");
        }
        if (rule69Attempts(resolution)) {
            problems.add("RESOLU_69");
        }
        if (rule70Amount(resolution)) {
            problems.add("RESOLU_70");
        }
        if (rule71RatePercent(resolution)) {
            problems.add("RESOLU_71");
        }
        if (rule72FeeAmount(resolution)) {
            problems.add("RESOLU_72");
        }
        if (rule73LimitAmount(resolution)) {
            problems.add("RESOLU_73");
        }
        if (rule74Score(resolution)) {
            problems.add("RESOLU_74");
        }
        if (rule75Term(resolution)) {
            problems.add("RESOLU_75");
        }
        if (rule76Priority(resolution)) {
            problems.add("RESOLU_76");
        }
        if (rule77Attempts(resolution)) {
            problems.add("RESOLU_77");
        }
        if (rule78Amount(resolution)) {
            problems.add("RESOLU_78");
        }
        if (rule79RatePercent(resolution)) {
            problems.add("RESOLU_79");
        }
        if (rule80FeeAmount(resolution)) {
            problems.add("RESOLU_80");
        }
        if (rule81LimitAmount(resolution)) {
            problems.add("RESOLU_81");
        }
        if (rule82Score(resolution)) {
            problems.add("RESOLU_82");
        }
        if (rule83Term(resolution)) {
            problems.add("RESOLU_83");
        }
        if (rule84Priority(resolution)) {
            problems.add("RESOLU_84");
        }
        if (rule85Attempts(resolution)) {
            problems.add("RESOLU_85");
        }
        if (rule86Amount(resolution)) {
            problems.add("RESOLU_86");
        }
        if (rule87RatePercent(resolution)) {
            problems.add("RESOLU_87");
        }
        if (rule88FeeAmount(resolution)) {
            problems.add("RESOLU_88");
        }
        if (rule89LimitAmount(resolution)) {
            problems.add("RESOLU_89");
        }
        if (rule90Score(resolution)) {
            problems.add("RESOLU_90");
        }
        if (rule91Term(resolution)) {
            problems.add("RESOLU_91");
        }
        if (rule92Priority(resolution)) {
            problems.add("RESOLU_92");
        }
        if (rule93Attempts(resolution)) {
            problems.add("RESOLU_93");
        }
        if (rule94Amount(resolution)) {
            problems.add("RESOLU_94");
        }
        if (rule95RatePercent(resolution)) {
            problems.add("RESOLU_95");
        }
        if (rule96FeeAmount(resolution)) {
            problems.add("RESOLU_96");
        }
        if (rule97LimitAmount(resolution)) {
            problems.add("RESOLU_97");
        }
        if (rule98Score(resolution)) {
            problems.add("RESOLU_98");
        }
        return problems;
    }

    /** RESOLU_01: limitAmount >= 250. */
    boolean rule1LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RESOLU_02: score > 16. */
    boolean rule2Score(Resolution resolution) {
        return resolution.getScore() > 16;
    }

    /** RESOLU_03: term >= 16. */
    boolean rule3Term(Resolution resolution) {
        return resolution.getTerm() >= 16;
    }

    /** RESOLU_04: priority > 10. */
    boolean rule4Priority(Resolution resolution) {
        return resolution.getPriority() > 10;
    }

    /** RESOLU_05: attempts > 20. */
    boolean rule5Attempts(Resolution resolution) {
        return resolution.getAttempts() > 20;
    }

    /** RESOLU_06: amount < 2500. */
    boolean rule6Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RESOLU_07: ratePercent > 14.26. */
    boolean rule7RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("14.26")) > 0;
    }

    /** RESOLU_08: feeAmount >= 25000. */
    boolean rule8FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RESOLU_09: limitAmount >= 5000. */
    boolean rule9LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RESOLU_10: score >= 38. */
    boolean rule10Score(Resolution resolution) {
        return resolution.getScore() >= 38;
    }

    /** RESOLU_11: term >= 5. */
    boolean rule11Term(Resolution resolution) {
        return resolution.getTerm() >= 5;
    }

    /** RESOLU_12: priority < 24. */
    boolean rule12Priority(Resolution resolution) {
        return resolution.getPriority() < 24;
    }

    /** RESOLU_13: attempts >= 38. */
    boolean rule13Attempts(Resolution resolution) {
        return resolution.getAttempts() >= 38;
    }

    /** RESOLU_14: amount >= 1000. */
    boolean rule14Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RESOLU_15: ratePercent > 18.73. */
    boolean rule15RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("18.73")) > 0;
    }

    /** RESOLU_16: feeAmount > 1000. */
    boolean rule16FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RESOLU_17: limitAmount > 250. */
    boolean rule17LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RESOLU_18: score < 23. */
    boolean rule18Score(Resolution resolution) {
        return resolution.getScore() < 23;
    }

    /** RESOLU_19: term > 24. */
    boolean rule19Term(Resolution resolution) {
        return resolution.getTerm() > 24;
    }

    /** RESOLU_20: priority > 18. */
    boolean rule20Priority(Resolution resolution) {
        return resolution.getPriority() > 18;
    }

    /** RESOLU_21: attempts > 31. */
    boolean rule21Attempts(Resolution resolution) {
        return resolution.getAttempts() > 31;
    }

    /** RESOLU_22: amount >= 2500. */
    boolean rule22Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RESOLU_23: ratePercent >= 19.07. */
    boolean rule23RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("19.07")) >= 0;
    }

    /** RESOLU_24: feeAmount < 500. */
    boolean rule24FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RESOLU_25: limitAmount >= 10000. */
    boolean rule25LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RESOLU_26: score < 26. */
    boolean rule26Score(Resolution resolution) {
        return resolution.getScore() < 26;
    }

    /** RESOLU_27: term >= 29. */
    boolean rule27Term(Resolution resolution) {
        return resolution.getTerm() >= 29;
    }

    /** RESOLU_28: priority < 19. */
    boolean rule28Priority(Resolution resolution) {
        return resolution.getPriority() < 19;
    }

    /** RESOLU_29: attempts < 2. */
    boolean rule29Attempts(Resolution resolution) {
        return resolution.getAttempts() < 2;
    }

    /** RESOLU_30: amount < 1000. */
    boolean rule30Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RESOLU_31: ratePercent < 23.33. */
    boolean rule31RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("23.33")) < 0;
    }

    /** RESOLU_32: feeAmount >= 1000. */
    boolean rule32FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RESOLU_33: limitAmount < 25000. */
    boolean rule33LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RESOLU_34: score > 28. */
    boolean rule34Score(Resolution resolution) {
        return resolution.getScore() > 28;
    }

    /** RESOLU_35: term < 16. */
    boolean rule35Term(Resolution resolution) {
        return resolution.getTerm() < 16;
    }

    /** RESOLU_36: priority >= 15. */
    boolean rule36Priority(Resolution resolution) {
        return resolution.getPriority() >= 15;
    }

    /** RESOLU_37: attempts < 27. */
    boolean rule37Attempts(Resolution resolution) {
        return resolution.getAttempts() < 27;
    }

    /** RESOLU_38: amount >= 500. */
    boolean rule38Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RESOLU_39: ratePercent < 9.17. */
    boolean rule39RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("9.17")) < 0;
    }

    /** RESOLU_40: feeAmount >= 1000. */
    boolean rule40FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RESOLU_41: limitAmount < 250. */
    boolean rule41LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RESOLU_42: score >= 26. */
    boolean rule42Score(Resolution resolution) {
        return resolution.getScore() >= 26;
    }

    /** RESOLU_43: term >= 29. */
    boolean rule43Term(Resolution resolution) {
        return resolution.getTerm() >= 29;
    }

    /** RESOLU_44: priority >= 9. */
    boolean rule44Priority(Resolution resolution) {
        return resolution.getPriority() >= 9;
    }

    /** RESOLU_45: attempts > 9. */
    boolean rule45Attempts(Resolution resolution) {
        return resolution.getAttempts() > 9;
    }

    /** RESOLU_46: amount > 25000. */
    boolean rule46Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RESOLU_47: ratePercent > 19.75. */
    boolean rule47RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("19.75")) > 0;
    }

    /** RESOLU_48: feeAmount >= 25000. */
    boolean rule48FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RESOLU_49: limitAmount > 2500. */
    boolean rule49LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RESOLU_50: score > 30. */
    boolean rule50Score(Resolution resolution) {
        return resolution.getScore() > 30;
    }

    /** RESOLU_51: term >= 12. */
    boolean rule51Term(Resolution resolution) {
        return resolution.getTerm() >= 12;
    }

    /** RESOLU_52: priority > 11. */
    boolean rule52Priority(Resolution resolution) {
        return resolution.getPriority() > 11;
    }

    /** RESOLU_53: attempts >= 17. */
    boolean rule53Attempts(Resolution resolution) {
        return resolution.getAttempts() >= 17;
    }

    /** RESOLU_54: amount >= 1000. */
    boolean rule54Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RESOLU_55: ratePercent < 28.8. */
    boolean rule55RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("28.8")) < 0;
    }

    /** RESOLU_56: feeAmount < 25000. */
    boolean rule56FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RESOLU_57: limitAmount < 500. */
    boolean rule57LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RESOLU_58: score > 34. */
    boolean rule58Score(Resolution resolution) {
        return resolution.getScore() > 34;
    }

    /** RESOLU_59: term >= 13. */
    boolean rule59Term(Resolution resolution) {
        return resolution.getTerm() >= 13;
    }

    /** RESOLU_60: priority >= 11. */
    boolean rule60Priority(Resolution resolution) {
        return resolution.getPriority() >= 11;
    }

    /** RESOLU_61: attempts >= 3. */
    boolean rule61Attempts(Resolution resolution) {
        return resolution.getAttempts() >= 3;
    }

    /** RESOLU_62: amount >= 25000. */
    boolean rule62Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RESOLU_63: ratePercent >= 10.08. */
    boolean rule63RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("10.08")) >= 0;
    }

    /** RESOLU_64: feeAmount >= 5000. */
    boolean rule64FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RESOLU_65: limitAmount > 10000. */
    boolean rule65LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RESOLU_66: score > 22. */
    boolean rule66Score(Resolution resolution) {
        return resolution.getScore() > 22;
    }

    /** RESOLU_67: term < 2. */
    boolean rule67Term(Resolution resolution) {
        return resolution.getTerm() < 2;
    }

    /** RESOLU_68: priority >= 9. */
    boolean rule68Priority(Resolution resolution) {
        return resolution.getPriority() >= 9;
    }

    /** RESOLU_69: attempts >= 11. */
    boolean rule69Attempts(Resolution resolution) {
        return resolution.getAttempts() >= 11;
    }

    /** RESOLU_70: amount >= 10000. */
    boolean rule70Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RESOLU_71: ratePercent > 9.18. */
    boolean rule71RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("9.18")) > 0;
    }

    /** RESOLU_72: feeAmount >= 25000. */
    boolean rule72FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RESOLU_73: limitAmount > 10000. */
    boolean rule73LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RESOLU_74: score > 17. */
    boolean rule74Score(Resolution resolution) {
        return resolution.getScore() > 17;
    }

    /** RESOLU_75: term < 39. */
    boolean rule75Term(Resolution resolution) {
        return resolution.getTerm() < 39;
    }

    /** RESOLU_76: priority > 14. */
    boolean rule76Priority(Resolution resolution) {
        return resolution.getPriority() > 14;
    }

    /** RESOLU_77: attempts > 36. */
    boolean rule77Attempts(Resolution resolution) {
        return resolution.getAttempts() > 36;
    }

    /** RESOLU_78: amount < 2500. */
    boolean rule78Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RESOLU_79: ratePercent < 4.02. */
    boolean rule79RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("4.02")) < 0;
    }

    /** RESOLU_80: feeAmount > 250. */
    boolean rule80FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RESOLU_81: limitAmount < 500. */
    boolean rule81LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RESOLU_82: score > 4. */
    boolean rule82Score(Resolution resolution) {
        return resolution.getScore() > 4;
    }

    /** RESOLU_83: term >= 12. */
    boolean rule83Term(Resolution resolution) {
        return resolution.getTerm() >= 12;
    }

    /** RESOLU_84: priority >= 20. */
    boolean rule84Priority(Resolution resolution) {
        return resolution.getPriority() >= 20;
    }

    /** RESOLU_85: attempts < 36. */
    boolean rule85Attempts(Resolution resolution) {
        return resolution.getAttempts() < 36;
    }

    /** RESOLU_86: amount > 10000. */
    boolean rule86Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RESOLU_87: ratePercent >= 18.16. */
    boolean rule87RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("18.16")) >= 0;
    }

    /** RESOLU_88: feeAmount < 500. */
    boolean rule88FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RESOLU_89: limitAmount > 10000. */
    boolean rule89LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RESOLU_90: score > 25. */
    boolean rule90Score(Resolution resolution) {
        return resolution.getScore() > 25;
    }

    /** RESOLU_91: term >= 22. */
    boolean rule91Term(Resolution resolution) {
        return resolution.getTerm() >= 22;
    }

    /** RESOLU_92: priority > 16. */
    boolean rule92Priority(Resolution resolution) {
        return resolution.getPriority() > 16;
    }

    /** RESOLU_93: attempts >= 23. */
    boolean rule93Attempts(Resolution resolution) {
        return resolution.getAttempts() >= 23;
    }

    /** RESOLU_94: amount > 2500. */
    boolean rule94Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RESOLU_95: ratePercent < 25.95. */
    boolean rule95RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("25.95")) < 0;
    }

    /** RESOLU_96: feeAmount > 25000. */
    boolean rule96FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RESOLU_97: limitAmount < 500. */
    boolean rule97LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RESOLU_98: score < 25. */
    boolean rule98Score(Resolution resolution) {
        return resolution.getScore() < 25;
    }
}

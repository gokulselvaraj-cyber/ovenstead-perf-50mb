package com.ovenstead.disputes.portal2.service;

import com.ovenstead.disputes.portal2.domain.Resolution;
import com.ovenstead.disputes.portal2.repository.ResolutionRepository;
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
        if (rule1Attempts(resolution)) {
            problems.add("RESOLU_01");
        }
        if (rule2LimitAmount(resolution)) {
            problems.add("RESOLU_02");
        }
        if (rule3FeeAmount(resolution)) {
            problems.add("RESOLU_03");
        }
        if (rule4RatePercent(resolution)) {
            problems.add("RESOLU_04");
        }
        if (rule5Term(resolution)) {
            problems.add("RESOLU_05");
        }
        if (rule6Amount(resolution)) {
            problems.add("RESOLU_06");
        }
        if (rule7Priority(resolution)) {
            problems.add("RESOLU_07");
        }
        if (rule8Score(resolution)) {
            problems.add("RESOLU_08");
        }
        if (rule9Attempts(resolution)) {
            problems.add("RESOLU_09");
        }
        if (rule10LimitAmount(resolution)) {
            problems.add("RESOLU_10");
        }
        if (rule11FeeAmount(resolution)) {
            problems.add("RESOLU_11");
        }
        if (rule12RatePercent(resolution)) {
            problems.add("RESOLU_12");
        }
        if (rule13Term(resolution)) {
            problems.add("RESOLU_13");
        }
        if (rule14Amount(resolution)) {
            problems.add("RESOLU_14");
        }
        if (rule15Priority(resolution)) {
            problems.add("RESOLU_15");
        }
        if (rule16Score(resolution)) {
            problems.add("RESOLU_16");
        }
        if (rule17Attempts(resolution)) {
            problems.add("RESOLU_17");
        }
        if (rule18LimitAmount(resolution)) {
            problems.add("RESOLU_18");
        }
        if (rule19FeeAmount(resolution)) {
            problems.add("RESOLU_19");
        }
        if (rule20RatePercent(resolution)) {
            problems.add("RESOLU_20");
        }
        if (rule21Term(resolution)) {
            problems.add("RESOLU_21");
        }
        if (rule22Amount(resolution)) {
            problems.add("RESOLU_22");
        }
        if (rule23Priority(resolution)) {
            problems.add("RESOLU_23");
        }
        if (rule24Score(resolution)) {
            problems.add("RESOLU_24");
        }
        if (rule25Attempts(resolution)) {
            problems.add("RESOLU_25");
        }
        if (rule26LimitAmount(resolution)) {
            problems.add("RESOLU_26");
        }
        if (rule27FeeAmount(resolution)) {
            problems.add("RESOLU_27");
        }
        if (rule28RatePercent(resolution)) {
            problems.add("RESOLU_28");
        }
        if (rule29Term(resolution)) {
            problems.add("RESOLU_29");
        }
        if (rule30Amount(resolution)) {
            problems.add("RESOLU_30");
        }
        if (rule31Priority(resolution)) {
            problems.add("RESOLU_31");
        }
        if (rule32Score(resolution)) {
            problems.add("RESOLU_32");
        }
        if (rule33Attempts(resolution)) {
            problems.add("RESOLU_33");
        }
        if (rule34LimitAmount(resolution)) {
            problems.add("RESOLU_34");
        }
        if (rule35FeeAmount(resolution)) {
            problems.add("RESOLU_35");
        }
        if (rule36RatePercent(resolution)) {
            problems.add("RESOLU_36");
        }
        if (rule37Term(resolution)) {
            problems.add("RESOLU_37");
        }
        if (rule38Amount(resolution)) {
            problems.add("RESOLU_38");
        }
        if (rule39Priority(resolution)) {
            problems.add("RESOLU_39");
        }
        if (rule40Score(resolution)) {
            problems.add("RESOLU_40");
        }
        if (rule41Attempts(resolution)) {
            problems.add("RESOLU_41");
        }
        if (rule42LimitAmount(resolution)) {
            problems.add("RESOLU_42");
        }
        if (rule43FeeAmount(resolution)) {
            problems.add("RESOLU_43");
        }
        if (rule44RatePercent(resolution)) {
            problems.add("RESOLU_44");
        }
        if (rule45Term(resolution)) {
            problems.add("RESOLU_45");
        }
        if (rule46Amount(resolution)) {
            problems.add("RESOLU_46");
        }
        if (rule47Priority(resolution)) {
            problems.add("RESOLU_47");
        }
        if (rule48Score(resolution)) {
            problems.add("RESOLU_48");
        }
        if (rule49Attempts(resolution)) {
            problems.add("RESOLU_49");
        }
        if (rule50LimitAmount(resolution)) {
            problems.add("RESOLU_50");
        }
        if (rule51FeeAmount(resolution)) {
            problems.add("RESOLU_51");
        }
        if (rule52RatePercent(resolution)) {
            problems.add("RESOLU_52");
        }
        if (rule53Term(resolution)) {
            problems.add("RESOLU_53");
        }
        if (rule54Amount(resolution)) {
            problems.add("RESOLU_54");
        }
        if (rule55Priority(resolution)) {
            problems.add("RESOLU_55");
        }
        if (rule56Score(resolution)) {
            problems.add("RESOLU_56");
        }
        if (rule57Attempts(resolution)) {
            problems.add("RESOLU_57");
        }
        if (rule58LimitAmount(resolution)) {
            problems.add("RESOLU_58");
        }
        if (rule59FeeAmount(resolution)) {
            problems.add("RESOLU_59");
        }
        if (rule60RatePercent(resolution)) {
            problems.add("RESOLU_60");
        }
        if (rule61Term(resolution)) {
            problems.add("RESOLU_61");
        }
        if (rule62Amount(resolution)) {
            problems.add("RESOLU_62");
        }
        if (rule63Priority(resolution)) {
            problems.add("RESOLU_63");
        }
        if (rule64Score(resolution)) {
            problems.add("RESOLU_64");
        }
        if (rule65Attempts(resolution)) {
            problems.add("RESOLU_65");
        }
        if (rule66LimitAmount(resolution)) {
            problems.add("RESOLU_66");
        }
        if (rule67FeeAmount(resolution)) {
            problems.add("RESOLU_67");
        }
        if (rule68RatePercent(resolution)) {
            problems.add("RESOLU_68");
        }
        if (rule69Term(resolution)) {
            problems.add("RESOLU_69");
        }
        if (rule70Amount(resolution)) {
            problems.add("RESOLU_70");
        }
        if (rule71Priority(resolution)) {
            problems.add("RESOLU_71");
        }
        if (rule72Score(resolution)) {
            problems.add("RESOLU_72");
        }
        if (rule73Attempts(resolution)) {
            problems.add("RESOLU_73");
        }
        if (rule74LimitAmount(resolution)) {
            problems.add("RESOLU_74");
        }
        if (rule75FeeAmount(resolution)) {
            problems.add("RESOLU_75");
        }
        if (rule76RatePercent(resolution)) {
            problems.add("RESOLU_76");
        }
        if (rule77Term(resolution)) {
            problems.add("RESOLU_77");
        }
        if (rule78Amount(resolution)) {
            problems.add("RESOLU_78");
        }
        if (rule79Priority(resolution)) {
            problems.add("RESOLU_79");
        }
        if (rule80Score(resolution)) {
            problems.add("RESOLU_80");
        }
        if (rule81Attempts(resolution)) {
            problems.add("RESOLU_81");
        }
        if (rule82LimitAmount(resolution)) {
            problems.add("RESOLU_82");
        }
        if (rule83FeeAmount(resolution)) {
            problems.add("RESOLU_83");
        }
        if (rule84RatePercent(resolution)) {
            problems.add("RESOLU_84");
        }
        if (rule85Term(resolution)) {
            problems.add("RESOLU_85");
        }
        if (rule86Amount(resolution)) {
            problems.add("RESOLU_86");
        }
        if (rule87Priority(resolution)) {
            problems.add("RESOLU_87");
        }
        if (rule88Score(resolution)) {
            problems.add("RESOLU_88");
        }
        if (rule89Attempts(resolution)) {
            problems.add("RESOLU_89");
        }
        if (rule90LimitAmount(resolution)) {
            problems.add("RESOLU_90");
        }
        if (rule91FeeAmount(resolution)) {
            problems.add("RESOLU_91");
        }
        if (rule92RatePercent(resolution)) {
            problems.add("RESOLU_92");
        }
        if (rule93Term(resolution)) {
            problems.add("RESOLU_93");
        }
        if (rule94Amount(resolution)) {
            problems.add("RESOLU_94");
        }
        if (rule95Priority(resolution)) {
            problems.add("RESOLU_95");
        }
        if (rule96Score(resolution)) {
            problems.add("RESOLU_96");
        }
        if (rule97Attempts(resolution)) {
            problems.add("RESOLU_97");
        }
        return problems;
    }

    /** RESOLU_01: attempts >= 30. */
    boolean rule1Attempts(Resolution resolution) {
        return resolution.getAttempts() >= 30;
    }

    /** RESOLU_02: limitAmount > 250. */
    boolean rule2LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RESOLU_03: feeAmount >= 500. */
    boolean rule3FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RESOLU_04: ratePercent > 3.89. */
    boolean rule4RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("3.89")) > 0;
    }

    /** RESOLU_05: term >= 22. */
    boolean rule5Term(Resolution resolution) {
        return resolution.getTerm() >= 22;
    }

    /** RESOLU_06: amount < 250. */
    boolean rule6Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RESOLU_07: priority > 14. */
    boolean rule7Priority(Resolution resolution) {
        return resolution.getPriority() > 14;
    }

    /** RESOLU_08: score > 36. */
    boolean rule8Score(Resolution resolution) {
        return resolution.getScore() > 36;
    }

    /** RESOLU_09: attempts >= 22. */
    boolean rule9Attempts(Resolution resolution) {
        return resolution.getAttempts() >= 22;
    }

    /** RESOLU_10: limitAmount > 10000. */
    boolean rule10LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RESOLU_11: feeAmount > 2500. */
    boolean rule11FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RESOLU_12: ratePercent >= 17.76. */
    boolean rule12RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("17.76")) >= 0;
    }

    /** RESOLU_13: term >= 22. */
    boolean rule13Term(Resolution resolution) {
        return resolution.getTerm() >= 22;
    }

    /** RESOLU_14: amount > 5000. */
    boolean rule14Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RESOLU_15: priority >= 33. */
    boolean rule15Priority(Resolution resolution) {
        return resolution.getPriority() >= 33;
    }

    /** RESOLU_16: score >= 5. */
    boolean rule16Score(Resolution resolution) {
        return resolution.getScore() >= 5;
    }

    /** RESOLU_17: attempts > 28. */
    boolean rule17Attempts(Resolution resolution) {
        return resolution.getAttempts() > 28;
    }

    /** RESOLU_18: limitAmount < 5000. */
    boolean rule18LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RESOLU_19: feeAmount < 2500. */
    boolean rule19FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RESOLU_20: ratePercent > 22.77. */
    boolean rule20RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("22.77")) > 0;
    }

    /** RESOLU_21: term >= 24. */
    boolean rule21Term(Resolution resolution) {
        return resolution.getTerm() >= 24;
    }

    /** RESOLU_22: amount > 10000. */
    boolean rule22Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RESOLU_23: priority < 36. */
    boolean rule23Priority(Resolution resolution) {
        return resolution.getPriority() < 36;
    }

    /** RESOLU_24: score > 9. */
    boolean rule24Score(Resolution resolution) {
        return resolution.getScore() > 9;
    }

    /** RESOLU_25: attempts < 21. */
    boolean rule25Attempts(Resolution resolution) {
        return resolution.getAttempts() < 21;
    }

    /** RESOLU_26: limitAmount >= 2500. */
    boolean rule26LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RESOLU_27: feeAmount > 500. */
    boolean rule27FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RESOLU_28: ratePercent < 21.0. */
    boolean rule28RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("21.0")) < 0;
    }

    /** RESOLU_29: term >= 35. */
    boolean rule29Term(Resolution resolution) {
        return resolution.getTerm() >= 35;
    }

    /** RESOLU_30: amount < 2500. */
    boolean rule30Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RESOLU_31: priority > 22. */
    boolean rule31Priority(Resolution resolution) {
        return resolution.getPriority() > 22;
    }

    /** RESOLU_32: score > 22. */
    boolean rule32Score(Resolution resolution) {
        return resolution.getScore() > 22;
    }

    /** RESOLU_33: attempts > 31. */
    boolean rule33Attempts(Resolution resolution) {
        return resolution.getAttempts() > 31;
    }

    /** RESOLU_34: limitAmount > 1000. */
    boolean rule34LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RESOLU_35: feeAmount >= 2500. */
    boolean rule35FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RESOLU_36: ratePercent >= 4.09. */
    boolean rule36RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("4.09")) >= 0;
    }

    /** RESOLU_37: term >= 33. */
    boolean rule37Term(Resolution resolution) {
        return resolution.getTerm() >= 33;
    }

    /** RESOLU_38: amount < 10000. */
    boolean rule38Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RESOLU_39: priority < 25. */
    boolean rule39Priority(Resolution resolution) {
        return resolution.getPriority() < 25;
    }

    /** RESOLU_40: score > 15. */
    boolean rule40Score(Resolution resolution) {
        return resolution.getScore() > 15;
    }

    /** RESOLU_41: attempts < 12. */
    boolean rule41Attempts(Resolution resolution) {
        return resolution.getAttempts() < 12;
    }

    /** RESOLU_42: limitAmount > 5000. */
    boolean rule42LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RESOLU_43: feeAmount < 1000. */
    boolean rule43FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RESOLU_44: ratePercent < 5.34. */
    boolean rule44RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("5.34")) < 0;
    }

    /** RESOLU_45: term > 38. */
    boolean rule45Term(Resolution resolution) {
        return resolution.getTerm() > 38;
    }

    /** RESOLU_46: amount > 250. */
    boolean rule46Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RESOLU_47: priority > 31. */
    boolean rule47Priority(Resolution resolution) {
        return resolution.getPriority() > 31;
    }

    /** RESOLU_48: score < 18. */
    boolean rule48Score(Resolution resolution) {
        return resolution.getScore() < 18;
    }

    /** RESOLU_49: attempts >= 22. */
    boolean rule49Attempts(Resolution resolution) {
        return resolution.getAttempts() >= 22;
    }

    /** RESOLU_50: limitAmount >= 10000. */
    boolean rule50LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RESOLU_51: feeAmount >= 500. */
    boolean rule51FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RESOLU_52: ratePercent >= 10.38. */
    boolean rule52RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("10.38")) >= 0;
    }

    /** RESOLU_53: term > 5. */
    boolean rule53Term(Resolution resolution) {
        return resolution.getTerm() > 5;
    }

    /** RESOLU_54: amount >= 10000. */
    boolean rule54Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RESOLU_55: priority > 17. */
    boolean rule55Priority(Resolution resolution) {
        return resolution.getPriority() > 17;
    }

    /** RESOLU_56: score > 18. */
    boolean rule56Score(Resolution resolution) {
        return resolution.getScore() > 18;
    }

    /** RESOLU_57: attempts < 28. */
    boolean rule57Attempts(Resolution resolution) {
        return resolution.getAttempts() < 28;
    }

    /** RESOLU_58: limitAmount > 500. */
    boolean rule58LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RESOLU_59: feeAmount > 10000. */
    boolean rule59FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RESOLU_60: ratePercent >= 1.4. */
    boolean rule60RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("1.4")) >= 0;
    }

    /** RESOLU_61: term < 37. */
    boolean rule61Term(Resolution resolution) {
        return resolution.getTerm() < 37;
    }

    /** RESOLU_62: amount > 25000. */
    boolean rule62Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RESOLU_63: priority >= 4. */
    boolean rule63Priority(Resolution resolution) {
        return resolution.getPriority() >= 4;
    }

    /** RESOLU_64: score < 21. */
    boolean rule64Score(Resolution resolution) {
        return resolution.getScore() < 21;
    }

    /** RESOLU_65: attempts > 28. */
    boolean rule65Attempts(Resolution resolution) {
        return resolution.getAttempts() > 28;
    }

    /** RESOLU_66: limitAmount < 500. */
    boolean rule66LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RESOLU_67: feeAmount >= 25000. */
    boolean rule67FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RESOLU_68: ratePercent > 4.84. */
    boolean rule68RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("4.84")) > 0;
    }

    /** RESOLU_69: term >= 17. */
    boolean rule69Term(Resolution resolution) {
        return resolution.getTerm() >= 17;
    }

    /** RESOLU_70: amount >= 250. */
    boolean rule70Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RESOLU_71: priority < 17. */
    boolean rule71Priority(Resolution resolution) {
        return resolution.getPriority() < 17;
    }

    /** RESOLU_72: score >= 31. */
    boolean rule72Score(Resolution resolution) {
        return resolution.getScore() >= 31;
    }

    /** RESOLU_73: attempts < 20. */
    boolean rule73Attempts(Resolution resolution) {
        return resolution.getAttempts() < 20;
    }

    /** RESOLU_74: limitAmount > 250. */
    boolean rule74LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RESOLU_75: feeAmount > 1000. */
    boolean rule75FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RESOLU_76: ratePercent < 11.59. */
    boolean rule76RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("11.59")) < 0;
    }

    /** RESOLU_77: term > 14. */
    boolean rule77Term(Resolution resolution) {
        return resolution.getTerm() > 14;
    }

    /** RESOLU_78: amount > 2500. */
    boolean rule78Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RESOLU_79: priority >= 25. */
    boolean rule79Priority(Resolution resolution) {
        return resolution.getPriority() >= 25;
    }

    /** RESOLU_80: score >= 7. */
    boolean rule80Score(Resolution resolution) {
        return resolution.getScore() >= 7;
    }

    /** RESOLU_81: attempts > 5. */
    boolean rule81Attempts(Resolution resolution) {
        return resolution.getAttempts() > 5;
    }

    /** RESOLU_82: limitAmount < 10000. */
    boolean rule82LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RESOLU_83: feeAmount > 1000. */
    boolean rule83FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RESOLU_84: ratePercent >= 18.44. */
    boolean rule84RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("18.44")) >= 0;
    }

    /** RESOLU_85: term < 31. */
    boolean rule85Term(Resolution resolution) {
        return resolution.getTerm() < 31;
    }

    /** RESOLU_86: amount >= 25000. */
    boolean rule86Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RESOLU_87: priority < 35. */
    boolean rule87Priority(Resolution resolution) {
        return resolution.getPriority() < 35;
    }

    /** RESOLU_88: score < 9. */
    boolean rule88Score(Resolution resolution) {
        return resolution.getScore() < 9;
    }

    /** RESOLU_89: attempts < 15. */
    boolean rule89Attempts(Resolution resolution) {
        return resolution.getAttempts() < 15;
    }

    /** RESOLU_90: limitAmount >= 1000. */
    boolean rule90LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RESOLU_91: feeAmount < 1000. */
    boolean rule91FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RESOLU_92: ratePercent > 25.4. */
    boolean rule92RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("25.4")) > 0;
    }

    /** RESOLU_93: term > 8. */
    boolean rule93Term(Resolution resolution) {
        return resolution.getTerm() > 8;
    }

    /** RESOLU_94: amount > 250. */
    boolean rule94Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RESOLU_95: priority >= 14. */
    boolean rule95Priority(Resolution resolution) {
        return resolution.getPriority() >= 14;
    }

    /** RESOLU_96: score >= 5. */
    boolean rule96Score(Resolution resolution) {
        return resolution.getScore() >= 5;
    }

    /** RESOLU_97: attempts >= 18. */
    boolean rule97Attempts(Resolution resolution) {
        return resolution.getAttempts() >= 18;
    }
}

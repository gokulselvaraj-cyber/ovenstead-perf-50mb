package com.ovenstead.reconciliation.batch.service;

import com.ovenstead.reconciliation.batch.domain.Adjustment;
import com.ovenstead.reconciliation.batch.repository.AdjustmentRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Adjustment. Thresholds agreed with the reconciliation product owner. */
public class AdjustmentService {

    private final AdjustmentRepository repository;

    public AdjustmentService(AdjustmentRepository repository) {
        this.repository = repository;
    }

    public Adjustment create(Adjustment adjustment) {
        List<String> problems = validate(adjustment);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(adjustment);
    }

    public List<String> validate(Adjustment adjustment) {
        List<String> problems = new ArrayList<>();
        if (rule1Amount(adjustment)) {
            problems.add("ADJUST_01");
        }
        if (rule2LimitAmount(adjustment)) {
            problems.add("ADJUST_02");
        }
        if (rule3RatePercent(adjustment)) {
            problems.add("ADJUST_03");
        }
        if (rule4Priority(adjustment)) {
            problems.add("ADJUST_04");
        }
        if (rule5Attempts(adjustment)) {
            problems.add("ADJUST_05");
        }
        if (rule6Score(adjustment)) {
            problems.add("ADJUST_06");
        }
        if (rule7Term(adjustment)) {
            problems.add("ADJUST_07");
        }
        if (rule8FeeAmount(adjustment)) {
            problems.add("ADJUST_08");
        }
        if (rule9Amount(adjustment)) {
            problems.add("ADJUST_09");
        }
        if (rule10LimitAmount(adjustment)) {
            problems.add("ADJUST_10");
        }
        if (rule11RatePercent(adjustment)) {
            problems.add("ADJUST_11");
        }
        if (rule12Priority(adjustment)) {
            problems.add("ADJUST_12");
        }
        if (rule13Attempts(adjustment)) {
            problems.add("ADJUST_13");
        }
        if (rule14Score(adjustment)) {
            problems.add("ADJUST_14");
        }
        if (rule15Term(adjustment)) {
            problems.add("ADJUST_15");
        }
        if (rule16FeeAmount(adjustment)) {
            problems.add("ADJUST_16");
        }
        if (rule17Amount(adjustment)) {
            problems.add("ADJUST_17");
        }
        if (rule18LimitAmount(adjustment)) {
            problems.add("ADJUST_18");
        }
        if (rule19RatePercent(adjustment)) {
            problems.add("ADJUST_19");
        }
        if (rule20Priority(adjustment)) {
            problems.add("ADJUST_20");
        }
        if (rule21Attempts(adjustment)) {
            problems.add("ADJUST_21");
        }
        if (rule22Score(adjustment)) {
            problems.add("ADJUST_22");
        }
        if (rule23Term(adjustment)) {
            problems.add("ADJUST_23");
        }
        if (rule24FeeAmount(adjustment)) {
            problems.add("ADJUST_24");
        }
        if (rule25Amount(adjustment)) {
            problems.add("ADJUST_25");
        }
        if (rule26LimitAmount(adjustment)) {
            problems.add("ADJUST_26");
        }
        if (rule27RatePercent(adjustment)) {
            problems.add("ADJUST_27");
        }
        if (rule28Priority(adjustment)) {
            problems.add("ADJUST_28");
        }
        if (rule29Attempts(adjustment)) {
            problems.add("ADJUST_29");
        }
        if (rule30Score(adjustment)) {
            problems.add("ADJUST_30");
        }
        if (rule31Term(adjustment)) {
            problems.add("ADJUST_31");
        }
        if (rule32FeeAmount(adjustment)) {
            problems.add("ADJUST_32");
        }
        if (rule33Amount(adjustment)) {
            problems.add("ADJUST_33");
        }
        if (rule34LimitAmount(adjustment)) {
            problems.add("ADJUST_34");
        }
        if (rule35RatePercent(adjustment)) {
            problems.add("ADJUST_35");
        }
        if (rule36Priority(adjustment)) {
            problems.add("ADJUST_36");
        }
        if (rule37Attempts(adjustment)) {
            problems.add("ADJUST_37");
        }
        if (rule38Score(adjustment)) {
            problems.add("ADJUST_38");
        }
        if (rule39Term(adjustment)) {
            problems.add("ADJUST_39");
        }
        if (rule40FeeAmount(adjustment)) {
            problems.add("ADJUST_40");
        }
        if (rule41Amount(adjustment)) {
            problems.add("ADJUST_41");
        }
        if (rule42LimitAmount(adjustment)) {
            problems.add("ADJUST_42");
        }
        if (rule43RatePercent(adjustment)) {
            problems.add("ADJUST_43");
        }
        if (rule44Priority(adjustment)) {
            problems.add("ADJUST_44");
        }
        if (rule45Attempts(adjustment)) {
            problems.add("ADJUST_45");
        }
        if (rule46Score(adjustment)) {
            problems.add("ADJUST_46");
        }
        if (rule47Term(adjustment)) {
            problems.add("ADJUST_47");
        }
        if (rule48FeeAmount(adjustment)) {
            problems.add("ADJUST_48");
        }
        if (rule49Amount(adjustment)) {
            problems.add("ADJUST_49");
        }
        if (rule50LimitAmount(adjustment)) {
            problems.add("ADJUST_50");
        }
        if (rule51RatePercent(adjustment)) {
            problems.add("ADJUST_51");
        }
        if (rule52Priority(adjustment)) {
            problems.add("ADJUST_52");
        }
        if (rule53Attempts(adjustment)) {
            problems.add("ADJUST_53");
        }
        if (rule54Score(adjustment)) {
            problems.add("ADJUST_54");
        }
        if (rule55Term(adjustment)) {
            problems.add("ADJUST_55");
        }
        if (rule56FeeAmount(adjustment)) {
            problems.add("ADJUST_56");
        }
        if (rule57Amount(adjustment)) {
            problems.add("ADJUST_57");
        }
        if (rule58LimitAmount(adjustment)) {
            problems.add("ADJUST_58");
        }
        if (rule59RatePercent(adjustment)) {
            problems.add("ADJUST_59");
        }
        if (rule60Priority(adjustment)) {
            problems.add("ADJUST_60");
        }
        if (rule61Attempts(adjustment)) {
            problems.add("ADJUST_61");
        }
        if (rule62Score(adjustment)) {
            problems.add("ADJUST_62");
        }
        if (rule63Term(adjustment)) {
            problems.add("ADJUST_63");
        }
        if (rule64FeeAmount(adjustment)) {
            problems.add("ADJUST_64");
        }
        if (rule65Amount(adjustment)) {
            problems.add("ADJUST_65");
        }
        if (rule66LimitAmount(adjustment)) {
            problems.add("ADJUST_66");
        }
        if (rule67RatePercent(adjustment)) {
            problems.add("ADJUST_67");
        }
        if (rule68Priority(adjustment)) {
            problems.add("ADJUST_68");
        }
        if (rule69Attempts(adjustment)) {
            problems.add("ADJUST_69");
        }
        if (rule70Score(adjustment)) {
            problems.add("ADJUST_70");
        }
        if (rule71Term(adjustment)) {
            problems.add("ADJUST_71");
        }
        if (rule72FeeAmount(adjustment)) {
            problems.add("ADJUST_72");
        }
        if (rule73Amount(adjustment)) {
            problems.add("ADJUST_73");
        }
        if (rule74LimitAmount(adjustment)) {
            problems.add("ADJUST_74");
        }
        if (rule75RatePercent(adjustment)) {
            problems.add("ADJUST_75");
        }
        if (rule76Priority(adjustment)) {
            problems.add("ADJUST_76");
        }
        if (rule77Attempts(adjustment)) {
            problems.add("ADJUST_77");
        }
        if (rule78Score(adjustment)) {
            problems.add("ADJUST_78");
        }
        if (rule79Term(adjustment)) {
            problems.add("ADJUST_79");
        }
        if (rule80FeeAmount(adjustment)) {
            problems.add("ADJUST_80");
        }
        if (rule81Amount(adjustment)) {
            problems.add("ADJUST_81");
        }
        if (rule82LimitAmount(adjustment)) {
            problems.add("ADJUST_82");
        }
        if (rule83RatePercent(adjustment)) {
            problems.add("ADJUST_83");
        }
        if (rule84Priority(adjustment)) {
            problems.add("ADJUST_84");
        }
        if (rule85Attempts(adjustment)) {
            problems.add("ADJUST_85");
        }
        if (rule86Score(adjustment)) {
            problems.add("ADJUST_86");
        }
        if (rule87Term(adjustment)) {
            problems.add("ADJUST_87");
        }
        if (rule88FeeAmount(adjustment)) {
            problems.add("ADJUST_88");
        }
        if (rule89Amount(adjustment)) {
            problems.add("ADJUST_89");
        }
        if (rule90LimitAmount(adjustment)) {
            problems.add("ADJUST_90");
        }
        if (rule91RatePercent(adjustment)) {
            problems.add("ADJUST_91");
        }
        if (rule92Priority(adjustment)) {
            problems.add("ADJUST_92");
        }
        if (rule93Attempts(adjustment)) {
            problems.add("ADJUST_93");
        }
        if (rule94Score(adjustment)) {
            problems.add("ADJUST_94");
        }
        if (rule95Term(adjustment)) {
            problems.add("ADJUST_95");
        }
        if (rule96FeeAmount(adjustment)) {
            problems.add("ADJUST_96");
        }
        if (rule97Amount(adjustment)) {
            problems.add("ADJUST_97");
        }
        if (rule98LimitAmount(adjustment)) {
            problems.add("ADJUST_98");
        }
        return problems;
    }

    /** ADJUST_01: amount < 25000. */
    boolean rule1Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ADJUST_02: limitAmount > 1000. */
    boolean rule2LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ADJUST_03: ratePercent > 17.65. */
    boolean rule3RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("17.65")) > 0;
    }

    /** ADJUST_04: priority > 34. */
    boolean rule4Priority(Adjustment adjustment) {
        return adjustment.getPriority() > 34;
    }

    /** ADJUST_05: attempts >= 19. */
    boolean rule5Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() >= 19;
    }

    /** ADJUST_06: score >= 6. */
    boolean rule6Score(Adjustment adjustment) {
        return adjustment.getScore() >= 6;
    }

    /** ADJUST_07: term >= 23. */
    boolean rule7Term(Adjustment adjustment) {
        return adjustment.getTerm() >= 23;
    }

    /** ADJUST_08: feeAmount >= 10000. */
    boolean rule8FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** ADJUST_09: amount > 1000. */
    boolean rule9Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ADJUST_10: limitAmount > 1000. */
    boolean rule10LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ADJUST_11: ratePercent < 5.39. */
    boolean rule11RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("5.39")) < 0;
    }

    /** ADJUST_12: priority > 21. */
    boolean rule12Priority(Adjustment adjustment) {
        return adjustment.getPriority() > 21;
    }

    /** ADJUST_13: attempts < 24. */
    boolean rule13Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() < 24;
    }

    /** ADJUST_14: score > 35. */
    boolean rule14Score(Adjustment adjustment) {
        return adjustment.getScore() > 35;
    }

    /** ADJUST_15: term > 23. */
    boolean rule15Term(Adjustment adjustment) {
        return adjustment.getTerm() > 23;
    }

    /** ADJUST_16: feeAmount > 250. */
    boolean rule16FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** ADJUST_17: amount >= 25000. */
    boolean rule17Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ADJUST_18: limitAmount >= 250. */
    boolean rule18LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** ADJUST_19: ratePercent > 10.11. */
    boolean rule19RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("10.11")) > 0;
    }

    /** ADJUST_20: priority >= 30. */
    boolean rule20Priority(Adjustment adjustment) {
        return adjustment.getPriority() >= 30;
    }

    /** ADJUST_21: attempts < 21. */
    boolean rule21Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() < 21;
    }

    /** ADJUST_22: score > 16. */
    boolean rule22Score(Adjustment adjustment) {
        return adjustment.getScore() > 16;
    }

    /** ADJUST_23: term > 20. */
    boolean rule23Term(Adjustment adjustment) {
        return adjustment.getTerm() > 20;
    }

    /** ADJUST_24: feeAmount < 250. */
    boolean rule24FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ADJUST_25: amount > 1000. */
    boolean rule25Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ADJUST_26: limitAmount < 1000. */
    boolean rule26LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ADJUST_27: ratePercent >= 13.22. */
    boolean rule27RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("13.22")) >= 0;
    }

    /** ADJUST_28: priority >= 14. */
    boolean rule28Priority(Adjustment adjustment) {
        return adjustment.getPriority() >= 14;
    }

    /** ADJUST_29: attempts > 15. */
    boolean rule29Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() > 15;
    }

    /** ADJUST_30: score >= 19. */
    boolean rule30Score(Adjustment adjustment) {
        return adjustment.getScore() >= 19;
    }

    /** ADJUST_31: term > 37. */
    boolean rule31Term(Adjustment adjustment) {
        return adjustment.getTerm() > 37;
    }

    /** ADJUST_32: feeAmount > 1000. */
    boolean rule32FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ADJUST_33: amount >= 5000. */
    boolean rule33Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** ADJUST_34: limitAmount > 1000. */
    boolean rule34LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ADJUST_35: ratePercent > 19.71. */
    boolean rule35RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("19.71")) > 0;
    }

    /** ADJUST_36: priority >= 19. */
    boolean rule36Priority(Adjustment adjustment) {
        return adjustment.getPriority() >= 19;
    }

    /** ADJUST_37: attempts < 8. */
    boolean rule37Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() < 8;
    }

    /** ADJUST_38: score < 21. */
    boolean rule38Score(Adjustment adjustment) {
        return adjustment.getScore() < 21;
    }

    /** ADJUST_39: term >= 34. */
    boolean rule39Term(Adjustment adjustment) {
        return adjustment.getTerm() >= 34;
    }

    /** ADJUST_40: feeAmount > 5000. */
    boolean rule40FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ADJUST_41: amount < 5000. */
    boolean rule41Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** ADJUST_42: limitAmount > 500. */
    boolean rule42LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ADJUST_43: ratePercent >= 3.63. */
    boolean rule43RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("3.63")) >= 0;
    }

    /** ADJUST_44: priority > 33. */
    boolean rule44Priority(Adjustment adjustment) {
        return adjustment.getPriority() > 33;
    }

    /** ADJUST_45: attempts > 26. */
    boolean rule45Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() > 26;
    }

    /** ADJUST_46: score > 2. */
    boolean rule46Score(Adjustment adjustment) {
        return adjustment.getScore() > 2;
    }

    /** ADJUST_47: term > 32. */
    boolean rule47Term(Adjustment adjustment) {
        return adjustment.getTerm() > 32;
    }

    /** ADJUST_48: feeAmount > 250. */
    boolean rule48FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** ADJUST_49: amount >= 250. */
    boolean rule49Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** ADJUST_50: limitAmount < 25000. */
    boolean rule50LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ADJUST_51: ratePercent > 19.08. */
    boolean rule51RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("19.08")) > 0;
    }

    /** ADJUST_52: priority >= 23. */
    boolean rule52Priority(Adjustment adjustment) {
        return adjustment.getPriority() >= 23;
    }

    /** ADJUST_53: attempts > 16. */
    boolean rule53Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() > 16;
    }

    /** ADJUST_54: score >= 30. */
    boolean rule54Score(Adjustment adjustment) {
        return adjustment.getScore() >= 30;
    }

    /** ADJUST_55: term >= 27. */
    boolean rule55Term(Adjustment adjustment) {
        return adjustment.getTerm() >= 27;
    }

    /** ADJUST_56: feeAmount < 1000. */
    boolean rule56FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ADJUST_57: amount < 5000. */
    boolean rule57Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** ADJUST_58: limitAmount < 25000. */
    boolean rule58LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ADJUST_59: ratePercent > 7.61. */
    boolean rule59RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("7.61")) > 0;
    }

    /** ADJUST_60: priority < 37. */
    boolean rule60Priority(Adjustment adjustment) {
        return adjustment.getPriority() < 37;
    }

    /** ADJUST_61: attempts > 27. */
    boolean rule61Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() > 27;
    }

    /** ADJUST_62: score >= 18. */
    boolean rule62Score(Adjustment adjustment) {
        return adjustment.getScore() >= 18;
    }

    /** ADJUST_63: term > 11. */
    boolean rule63Term(Adjustment adjustment) {
        return adjustment.getTerm() > 11;
    }

    /** ADJUST_64: feeAmount >= 1000. */
    boolean rule64FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** ADJUST_65: amount < 25000. */
    boolean rule65Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ADJUST_66: limitAmount >= 2500. */
    boolean rule66LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ADJUST_67: ratePercent < 21.69. */
    boolean rule67RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("21.69")) < 0;
    }

    /** ADJUST_68: priority > 19. */
    boolean rule68Priority(Adjustment adjustment) {
        return adjustment.getPriority() > 19;
    }

    /** ADJUST_69: attempts > 10. */
    boolean rule69Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() > 10;
    }

    /** ADJUST_70: score >= 39. */
    boolean rule70Score(Adjustment adjustment) {
        return adjustment.getScore() >= 39;
    }

    /** ADJUST_71: term >= 25. */
    boolean rule71Term(Adjustment adjustment) {
        return adjustment.getTerm() >= 25;
    }

    /** ADJUST_72: feeAmount > 2500. */
    boolean rule72FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ADJUST_73: amount >= 5000. */
    boolean rule73Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** ADJUST_74: limitAmount < 5000. */
    boolean rule74LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** ADJUST_75: ratePercent >= 17.13. */
    boolean rule75RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("17.13")) >= 0;
    }

    /** ADJUST_76: priority < 18. */
    boolean rule76Priority(Adjustment adjustment) {
        return adjustment.getPriority() < 18;
    }

    /** ADJUST_77: attempts > 18. */
    boolean rule77Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() > 18;
    }

    /** ADJUST_78: score < 26. */
    boolean rule78Score(Adjustment adjustment) {
        return adjustment.getScore() < 26;
    }

    /** ADJUST_79: term < 39. */
    boolean rule79Term(Adjustment adjustment) {
        return adjustment.getTerm() < 39;
    }

    /** ADJUST_80: feeAmount < 5000. */
    boolean rule80FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** ADJUST_81: amount > 250. */
    boolean rule81Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** ADJUST_82: limitAmount >= 2500. */
    boolean rule82LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ADJUST_83: ratePercent >= 17.01. */
    boolean rule83RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("17.01")) >= 0;
    }

    /** ADJUST_84: priority > 32. */
    boolean rule84Priority(Adjustment adjustment) {
        return adjustment.getPriority() > 32;
    }

    /** ADJUST_85: attempts >= 23. */
    boolean rule85Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() >= 23;
    }

    /** ADJUST_86: score > 29. */
    boolean rule86Score(Adjustment adjustment) {
        return adjustment.getScore() > 29;
    }

    /** ADJUST_87: term > 23. */
    boolean rule87Term(Adjustment adjustment) {
        return adjustment.getTerm() > 23;
    }

    /** ADJUST_88: feeAmount >= 500. */
    boolean rule88FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** ADJUST_89: amount < 25000. */
    boolean rule89Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ADJUST_90: limitAmount < 1000. */
    boolean rule90LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ADJUST_91: ratePercent < 1.5. */
    boolean rule91RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("1.5")) < 0;
    }

    /** ADJUST_92: priority >= 31. */
    boolean rule92Priority(Adjustment adjustment) {
        return adjustment.getPriority() >= 31;
    }

    /** ADJUST_93: attempts > 25. */
    boolean rule93Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() > 25;
    }

    /** ADJUST_94: score > 2. */
    boolean rule94Score(Adjustment adjustment) {
        return adjustment.getScore() > 2;
    }

    /** ADJUST_95: term > 12. */
    boolean rule95Term(Adjustment adjustment) {
        return adjustment.getTerm() > 12;
    }

    /** ADJUST_96: feeAmount > 2500. */
    boolean rule96FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ADJUST_97: amount >= 500. */
    boolean rule97Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** ADJUST_98: limitAmount > 500. */
    boolean rule98LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }
}

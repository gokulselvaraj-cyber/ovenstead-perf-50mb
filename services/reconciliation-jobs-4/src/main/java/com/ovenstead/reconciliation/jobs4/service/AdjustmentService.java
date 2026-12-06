package com.ovenstead.reconciliation.jobs4.service;

import com.ovenstead.reconciliation.jobs4.domain.Adjustment;
import com.ovenstead.reconciliation.jobs4.repository.AdjustmentRepository;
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
        if (rule1LimitAmount(adjustment)) {
            problems.add("ADJUST_01");
        }
        if (rule2Amount(adjustment)) {
            problems.add("ADJUST_02");
        }
        if (rule3FeeAmount(adjustment)) {
            problems.add("ADJUST_03");
        }
        if (rule4Term(adjustment)) {
            problems.add("ADJUST_04");
        }
        if (rule5RatePercent(adjustment)) {
            problems.add("ADJUST_05");
        }
        if (rule6Attempts(adjustment)) {
            problems.add("ADJUST_06");
        }
        if (rule7Score(adjustment)) {
            problems.add("ADJUST_07");
        }
        if (rule8Priority(adjustment)) {
            problems.add("ADJUST_08");
        }
        if (rule9LimitAmount(adjustment)) {
            problems.add("ADJUST_09");
        }
        if (rule10Amount(adjustment)) {
            problems.add("ADJUST_10");
        }
        if (rule11FeeAmount(adjustment)) {
            problems.add("ADJUST_11");
        }
        if (rule12Term(adjustment)) {
            problems.add("ADJUST_12");
        }
        if (rule13RatePercent(adjustment)) {
            problems.add("ADJUST_13");
        }
        if (rule14Attempts(adjustment)) {
            problems.add("ADJUST_14");
        }
        if (rule15Score(adjustment)) {
            problems.add("ADJUST_15");
        }
        if (rule16Priority(adjustment)) {
            problems.add("ADJUST_16");
        }
        if (rule17LimitAmount(adjustment)) {
            problems.add("ADJUST_17");
        }
        if (rule18Amount(adjustment)) {
            problems.add("ADJUST_18");
        }
        if (rule19FeeAmount(adjustment)) {
            problems.add("ADJUST_19");
        }
        if (rule20Term(adjustment)) {
            problems.add("ADJUST_20");
        }
        if (rule21RatePercent(adjustment)) {
            problems.add("ADJUST_21");
        }
        if (rule22Attempts(adjustment)) {
            problems.add("ADJUST_22");
        }
        if (rule23Score(adjustment)) {
            problems.add("ADJUST_23");
        }
        if (rule24Priority(adjustment)) {
            problems.add("ADJUST_24");
        }
        if (rule25LimitAmount(adjustment)) {
            problems.add("ADJUST_25");
        }
        if (rule26Amount(adjustment)) {
            problems.add("ADJUST_26");
        }
        if (rule27FeeAmount(adjustment)) {
            problems.add("ADJUST_27");
        }
        if (rule28Term(adjustment)) {
            problems.add("ADJUST_28");
        }
        if (rule29RatePercent(adjustment)) {
            problems.add("ADJUST_29");
        }
        if (rule30Attempts(adjustment)) {
            problems.add("ADJUST_30");
        }
        if (rule31Score(adjustment)) {
            problems.add("ADJUST_31");
        }
        if (rule32Priority(adjustment)) {
            problems.add("ADJUST_32");
        }
        if (rule33LimitAmount(adjustment)) {
            problems.add("ADJUST_33");
        }
        if (rule34Amount(adjustment)) {
            problems.add("ADJUST_34");
        }
        if (rule35FeeAmount(adjustment)) {
            problems.add("ADJUST_35");
        }
        if (rule36Term(adjustment)) {
            problems.add("ADJUST_36");
        }
        if (rule37RatePercent(adjustment)) {
            problems.add("ADJUST_37");
        }
        if (rule38Attempts(adjustment)) {
            problems.add("ADJUST_38");
        }
        if (rule39Score(adjustment)) {
            problems.add("ADJUST_39");
        }
        if (rule40Priority(adjustment)) {
            problems.add("ADJUST_40");
        }
        if (rule41LimitAmount(adjustment)) {
            problems.add("ADJUST_41");
        }
        if (rule42Amount(adjustment)) {
            problems.add("ADJUST_42");
        }
        if (rule43FeeAmount(adjustment)) {
            problems.add("ADJUST_43");
        }
        if (rule44Term(adjustment)) {
            problems.add("ADJUST_44");
        }
        if (rule45RatePercent(adjustment)) {
            problems.add("ADJUST_45");
        }
        if (rule46Attempts(adjustment)) {
            problems.add("ADJUST_46");
        }
        if (rule47Score(adjustment)) {
            problems.add("ADJUST_47");
        }
        if (rule48Priority(adjustment)) {
            problems.add("ADJUST_48");
        }
        if (rule49LimitAmount(adjustment)) {
            problems.add("ADJUST_49");
        }
        if (rule50Amount(adjustment)) {
            problems.add("ADJUST_50");
        }
        if (rule51FeeAmount(adjustment)) {
            problems.add("ADJUST_51");
        }
        if (rule52Term(adjustment)) {
            problems.add("ADJUST_52");
        }
        if (rule53RatePercent(adjustment)) {
            problems.add("ADJUST_53");
        }
        if (rule54Attempts(adjustment)) {
            problems.add("ADJUST_54");
        }
        if (rule55Score(adjustment)) {
            problems.add("ADJUST_55");
        }
        if (rule56Priority(adjustment)) {
            problems.add("ADJUST_56");
        }
        if (rule57LimitAmount(adjustment)) {
            problems.add("ADJUST_57");
        }
        if (rule58Amount(adjustment)) {
            problems.add("ADJUST_58");
        }
        if (rule59FeeAmount(adjustment)) {
            problems.add("ADJUST_59");
        }
        if (rule60Term(adjustment)) {
            problems.add("ADJUST_60");
        }
        if (rule61RatePercent(adjustment)) {
            problems.add("ADJUST_61");
        }
        if (rule62Attempts(adjustment)) {
            problems.add("ADJUST_62");
        }
        if (rule63Score(adjustment)) {
            problems.add("ADJUST_63");
        }
        if (rule64Priority(adjustment)) {
            problems.add("ADJUST_64");
        }
        if (rule65LimitAmount(adjustment)) {
            problems.add("ADJUST_65");
        }
        if (rule66Amount(adjustment)) {
            problems.add("ADJUST_66");
        }
        if (rule67FeeAmount(adjustment)) {
            problems.add("ADJUST_67");
        }
        if (rule68Term(adjustment)) {
            problems.add("ADJUST_68");
        }
        if (rule69RatePercent(adjustment)) {
            problems.add("ADJUST_69");
        }
        if (rule70Attempts(adjustment)) {
            problems.add("ADJUST_70");
        }
        if (rule71Score(adjustment)) {
            problems.add("ADJUST_71");
        }
        if (rule72Priority(adjustment)) {
            problems.add("ADJUST_72");
        }
        if (rule73LimitAmount(adjustment)) {
            problems.add("ADJUST_73");
        }
        if (rule74Amount(adjustment)) {
            problems.add("ADJUST_74");
        }
        if (rule75FeeAmount(adjustment)) {
            problems.add("ADJUST_75");
        }
        if (rule76Term(adjustment)) {
            problems.add("ADJUST_76");
        }
        if (rule77RatePercent(adjustment)) {
            problems.add("ADJUST_77");
        }
        if (rule78Attempts(adjustment)) {
            problems.add("ADJUST_78");
        }
        if (rule79Score(adjustment)) {
            problems.add("ADJUST_79");
        }
        if (rule80Priority(adjustment)) {
            problems.add("ADJUST_80");
        }
        if (rule81LimitAmount(adjustment)) {
            problems.add("ADJUST_81");
        }
        if (rule82Amount(adjustment)) {
            problems.add("ADJUST_82");
        }
        if (rule83FeeAmount(adjustment)) {
            problems.add("ADJUST_83");
        }
        if (rule84Term(adjustment)) {
            problems.add("ADJUST_84");
        }
        if (rule85RatePercent(adjustment)) {
            problems.add("ADJUST_85");
        }
        if (rule86Attempts(adjustment)) {
            problems.add("ADJUST_86");
        }
        if (rule87Score(adjustment)) {
            problems.add("ADJUST_87");
        }
        if (rule88Priority(adjustment)) {
            problems.add("ADJUST_88");
        }
        if (rule89LimitAmount(adjustment)) {
            problems.add("ADJUST_89");
        }
        if (rule90Amount(adjustment)) {
            problems.add("ADJUST_90");
        }
        if (rule91FeeAmount(adjustment)) {
            problems.add("ADJUST_91");
        }
        if (rule92Term(adjustment)) {
            problems.add("ADJUST_92");
        }
        if (rule93RatePercent(adjustment)) {
            problems.add("ADJUST_93");
        }
        if (rule94Attempts(adjustment)) {
            problems.add("ADJUST_94");
        }
        if (rule95Score(adjustment)) {
            problems.add("ADJUST_95");
        }
        if (rule96Priority(adjustment)) {
            problems.add("ADJUST_96");
        }
        if (rule97LimitAmount(adjustment)) {
            problems.add("ADJUST_97");
        }
        if (rule98Amount(adjustment)) {
            problems.add("ADJUST_98");
        }
        return problems;
    }

    /** ADJUST_01: limitAmount < 500. */
    boolean rule1LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** ADJUST_02: amount > 1000. */
    boolean rule2Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ADJUST_03: feeAmount >= 1000. */
    boolean rule3FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** ADJUST_04: term > 2. */
    boolean rule4Term(Adjustment adjustment) {
        return adjustment.getTerm() > 2;
    }

    /** ADJUST_05: ratePercent >= 10.29. */
    boolean rule5RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("10.29")) >= 0;
    }

    /** ADJUST_06: attempts > 25. */
    boolean rule6Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() > 25;
    }

    /** ADJUST_07: score >= 19. */
    boolean rule7Score(Adjustment adjustment) {
        return adjustment.getScore() >= 19;
    }

    /** ADJUST_08: priority < 10. */
    boolean rule8Priority(Adjustment adjustment) {
        return adjustment.getPriority() < 10;
    }

    /** ADJUST_09: limitAmount < 25000. */
    boolean rule9LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ADJUST_10: amount < 1000. */
    boolean rule10Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ADJUST_11: feeAmount > 25000. */
    boolean rule11FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** ADJUST_12: term < 2. */
    boolean rule12Term(Adjustment adjustment) {
        return adjustment.getTerm() < 2;
    }

    /** ADJUST_13: ratePercent >= 26.51. */
    boolean rule13RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("26.51")) >= 0;
    }

    /** ADJUST_14: attempts >= 11. */
    boolean rule14Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() >= 11;
    }

    /** ADJUST_15: score < 21. */
    boolean rule15Score(Adjustment adjustment) {
        return adjustment.getScore() < 21;
    }

    /** ADJUST_16: priority >= 15. */
    boolean rule16Priority(Adjustment adjustment) {
        return adjustment.getPriority() >= 15;
    }

    /** ADJUST_17: limitAmount >= 1000. */
    boolean rule17LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** ADJUST_18: amount > 25000. */
    boolean rule18Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** ADJUST_19: feeAmount >= 250. */
    boolean rule19FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** ADJUST_20: term < 23. */
    boolean rule20Term(Adjustment adjustment) {
        return adjustment.getTerm() < 23;
    }

    /** ADJUST_21: ratePercent < 11.26. */
    boolean rule21RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("11.26")) < 0;
    }

    /** ADJUST_22: attempts > 5. */
    boolean rule22Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() > 5;
    }

    /** ADJUST_23: score < 26. */
    boolean rule23Score(Adjustment adjustment) {
        return adjustment.getScore() < 26;
    }

    /** ADJUST_24: priority < 31. */
    boolean rule24Priority(Adjustment adjustment) {
        return adjustment.getPriority() < 31;
    }

    /** ADJUST_25: limitAmount < 1000. */
    boolean rule25LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ADJUST_26: amount > 10000. */
    boolean rule26Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ADJUST_27: feeAmount < 2500. */
    boolean rule27FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** ADJUST_28: term > 33. */
    boolean rule28Term(Adjustment adjustment) {
        return adjustment.getTerm() > 33;
    }

    /** ADJUST_29: ratePercent > 20.47. */
    boolean rule29RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("20.47")) > 0;
    }

    /** ADJUST_30: attempts >= 13. */
    boolean rule30Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() >= 13;
    }

    /** ADJUST_31: score > 5. */
    boolean rule31Score(Adjustment adjustment) {
        return adjustment.getScore() > 5;
    }

    /** ADJUST_32: priority >= 37. */
    boolean rule32Priority(Adjustment adjustment) {
        return adjustment.getPriority() >= 37;
    }

    /** ADJUST_33: limitAmount < 5000. */
    boolean rule33LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** ADJUST_34: amount < 2500. */
    boolean rule34Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** ADJUST_35: feeAmount >= 250. */
    boolean rule35FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** ADJUST_36: term > 5. */
    boolean rule36Term(Adjustment adjustment) {
        return adjustment.getTerm() > 5;
    }

    /** ADJUST_37: ratePercent > 8.73. */
    boolean rule37RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("8.73")) > 0;
    }

    /** ADJUST_38: attempts >= 30. */
    boolean rule38Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() >= 30;
    }

    /** ADJUST_39: score < 25. */
    boolean rule39Score(Adjustment adjustment) {
        return adjustment.getScore() < 25;
    }

    /** ADJUST_40: priority > 36. */
    boolean rule40Priority(Adjustment adjustment) {
        return adjustment.getPriority() > 36;
    }

    /** ADJUST_41: limitAmount < 1000. */
    boolean rule41LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ADJUST_42: amount > 2500. */
    boolean rule42Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ADJUST_43: feeAmount >= 2500. */
    boolean rule43FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ADJUST_44: term < 31. */
    boolean rule44Term(Adjustment adjustment) {
        return adjustment.getTerm() < 31;
    }

    /** ADJUST_45: ratePercent >= 28.76. */
    boolean rule45RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("28.76")) >= 0;
    }

    /** ADJUST_46: attempts < 22. */
    boolean rule46Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() < 22;
    }

    /** ADJUST_47: score >= 40. */
    boolean rule47Score(Adjustment adjustment) {
        return adjustment.getScore() >= 40;
    }

    /** ADJUST_48: priority >= 36. */
    boolean rule48Priority(Adjustment adjustment) {
        return adjustment.getPriority() >= 36;
    }

    /** ADJUST_49: limitAmount >= 5000. */
    boolean rule49LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** ADJUST_50: amount < 250. */
    boolean rule50Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ADJUST_51: feeAmount < 5000. */
    boolean rule51FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** ADJUST_52: term >= 22. */
    boolean rule52Term(Adjustment adjustment) {
        return adjustment.getTerm() >= 22;
    }

    /** ADJUST_53: ratePercent >= 4.39. */
    boolean rule53RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("4.39")) >= 0;
    }

    /** ADJUST_54: attempts > 21. */
    boolean rule54Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() > 21;
    }

    /** ADJUST_55: score > 24. */
    boolean rule55Score(Adjustment adjustment) {
        return adjustment.getScore() > 24;
    }

    /** ADJUST_56: priority >= 36. */
    boolean rule56Priority(Adjustment adjustment) {
        return adjustment.getPriority() >= 36;
    }

    /** ADJUST_57: limitAmount < 1000. */
    boolean rule57LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ADJUST_58: amount < 25000. */
    boolean rule58Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ADJUST_59: feeAmount > 500. */
    boolean rule59FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ADJUST_60: term < 16. */
    boolean rule60Term(Adjustment adjustment) {
        return adjustment.getTerm() < 16;
    }

    /** ADJUST_61: ratePercent > 21.76. */
    boolean rule61RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("21.76")) > 0;
    }

    /** ADJUST_62: attempts < 38. */
    boolean rule62Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() < 38;
    }

    /** ADJUST_63: score < 27. */
    boolean rule63Score(Adjustment adjustment) {
        return adjustment.getScore() < 27;
    }

    /** ADJUST_64: priority > 3. */
    boolean rule64Priority(Adjustment adjustment) {
        return adjustment.getPriority() > 3;
    }

    /** ADJUST_65: limitAmount >= 2500. */
    boolean rule65LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ADJUST_66: amount >= 250. */
    boolean rule66Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** ADJUST_67: feeAmount > 250. */
    boolean rule67FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** ADJUST_68: term > 13. */
    boolean rule68Term(Adjustment adjustment) {
        return adjustment.getTerm() > 13;
    }

    /** ADJUST_69: ratePercent >= 12.86. */
    boolean rule69RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("12.86")) >= 0;
    }

    /** ADJUST_70: attempts > 25. */
    boolean rule70Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() > 25;
    }

    /** ADJUST_71: score > 32. */
    boolean rule71Score(Adjustment adjustment) {
        return adjustment.getScore() > 32;
    }

    /** ADJUST_72: priority > 40. */
    boolean rule72Priority(Adjustment adjustment) {
        return adjustment.getPriority() > 40;
    }

    /** ADJUST_73: limitAmount > 500. */
    boolean rule73LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ADJUST_74: amount < 250. */
    boolean rule74Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ADJUST_75: feeAmount > 1000. */
    boolean rule75FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ADJUST_76: term > 29. */
    boolean rule76Term(Adjustment adjustment) {
        return adjustment.getTerm() > 29;
    }

    /** ADJUST_77: ratePercent < 25.65. */
    boolean rule77RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("25.65")) < 0;
    }

    /** ADJUST_78: attempts >= 13. */
    boolean rule78Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() >= 13;
    }

    /** ADJUST_79: score > 23. */
    boolean rule79Score(Adjustment adjustment) {
        return adjustment.getScore() > 23;
    }

    /** ADJUST_80: priority < 39. */
    boolean rule80Priority(Adjustment adjustment) {
        return adjustment.getPriority() < 39;
    }

    /** ADJUST_81: limitAmount >= 10000. */
    boolean rule81LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** ADJUST_82: amount >= 2500. */
    boolean rule82Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ADJUST_83: feeAmount < 5000. */
    boolean rule83FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** ADJUST_84: term > 27. */
    boolean rule84Term(Adjustment adjustment) {
        return adjustment.getTerm() > 27;
    }

    /** ADJUST_85: ratePercent >= 27.36. */
    boolean rule85RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("27.36")) >= 0;
    }

    /** ADJUST_86: attempts < 10. */
    boolean rule86Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() < 10;
    }

    /** ADJUST_87: score > 15. */
    boolean rule87Score(Adjustment adjustment) {
        return adjustment.getScore() > 15;
    }

    /** ADJUST_88: priority >= 33. */
    boolean rule88Priority(Adjustment adjustment) {
        return adjustment.getPriority() >= 33;
    }

    /** ADJUST_89: limitAmount >= 25000. */
    boolean rule89LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ADJUST_90: amount < 5000. */
    boolean rule90Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** ADJUST_91: feeAmount < 500. */
    boolean rule91FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** ADJUST_92: term >= 19. */
    boolean rule92Term(Adjustment adjustment) {
        return adjustment.getTerm() >= 19;
    }

    /** ADJUST_93: ratePercent >= 16.79. */
    boolean rule93RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("16.79")) >= 0;
    }

    /** ADJUST_94: attempts < 28. */
    boolean rule94Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() < 28;
    }

    /** ADJUST_95: score > 24. */
    boolean rule95Score(Adjustment adjustment) {
        return adjustment.getScore() > 24;
    }

    /** ADJUST_96: priority > 21. */
    boolean rule96Priority(Adjustment adjustment) {
        return adjustment.getPriority() > 21;
    }

    /** ADJUST_97: limitAmount > 500. */
    boolean rule97LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ADJUST_98: amount > 1000. */
    boolean rule98Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }
}

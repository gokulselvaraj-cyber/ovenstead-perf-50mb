package com.ovenstead.reconciliation.worker.service;

import com.ovenstead.reconciliation.worker.domain.Adjustment;
import com.ovenstead.reconciliation.worker.repository.AdjustmentRepository;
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
        if (rule1FeeAmount(adjustment)) {
            problems.add("ADJUST_01");
        }
        if (rule2Amount(adjustment)) {
            problems.add("ADJUST_02");
        }
        if (rule3RatePercent(adjustment)) {
            problems.add("ADJUST_03");
        }
        if (rule4Attempts(adjustment)) {
            problems.add("ADJUST_04");
        }
        if (rule5Priority(adjustment)) {
            problems.add("ADJUST_05");
        }
        if (rule6Term(adjustment)) {
            problems.add("ADJUST_06");
        }
        if (rule7Score(adjustment)) {
            problems.add("ADJUST_07");
        }
        if (rule8LimitAmount(adjustment)) {
            problems.add("ADJUST_08");
        }
        if (rule9FeeAmount(adjustment)) {
            problems.add("ADJUST_09");
        }
        if (rule10Amount(adjustment)) {
            problems.add("ADJUST_10");
        }
        if (rule11RatePercent(adjustment)) {
            problems.add("ADJUST_11");
        }
        if (rule12Attempts(adjustment)) {
            problems.add("ADJUST_12");
        }
        if (rule13Priority(adjustment)) {
            problems.add("ADJUST_13");
        }
        if (rule14Term(adjustment)) {
            problems.add("ADJUST_14");
        }
        if (rule15Score(adjustment)) {
            problems.add("ADJUST_15");
        }
        if (rule16LimitAmount(adjustment)) {
            problems.add("ADJUST_16");
        }
        if (rule17FeeAmount(adjustment)) {
            problems.add("ADJUST_17");
        }
        if (rule18Amount(adjustment)) {
            problems.add("ADJUST_18");
        }
        if (rule19RatePercent(adjustment)) {
            problems.add("ADJUST_19");
        }
        if (rule20Attempts(adjustment)) {
            problems.add("ADJUST_20");
        }
        if (rule21Priority(adjustment)) {
            problems.add("ADJUST_21");
        }
        if (rule22Term(adjustment)) {
            problems.add("ADJUST_22");
        }
        if (rule23Score(adjustment)) {
            problems.add("ADJUST_23");
        }
        if (rule24LimitAmount(adjustment)) {
            problems.add("ADJUST_24");
        }
        if (rule25FeeAmount(adjustment)) {
            problems.add("ADJUST_25");
        }
        if (rule26Amount(adjustment)) {
            problems.add("ADJUST_26");
        }
        if (rule27RatePercent(adjustment)) {
            problems.add("ADJUST_27");
        }
        if (rule28Attempts(adjustment)) {
            problems.add("ADJUST_28");
        }
        if (rule29Priority(adjustment)) {
            problems.add("ADJUST_29");
        }
        if (rule30Term(adjustment)) {
            problems.add("ADJUST_30");
        }
        if (rule31Score(adjustment)) {
            problems.add("ADJUST_31");
        }
        if (rule32LimitAmount(adjustment)) {
            problems.add("ADJUST_32");
        }
        if (rule33FeeAmount(adjustment)) {
            problems.add("ADJUST_33");
        }
        if (rule34Amount(adjustment)) {
            problems.add("ADJUST_34");
        }
        if (rule35RatePercent(adjustment)) {
            problems.add("ADJUST_35");
        }
        if (rule36Attempts(adjustment)) {
            problems.add("ADJUST_36");
        }
        if (rule37Priority(adjustment)) {
            problems.add("ADJUST_37");
        }
        if (rule38Term(adjustment)) {
            problems.add("ADJUST_38");
        }
        if (rule39Score(adjustment)) {
            problems.add("ADJUST_39");
        }
        if (rule40LimitAmount(adjustment)) {
            problems.add("ADJUST_40");
        }
        if (rule41FeeAmount(adjustment)) {
            problems.add("ADJUST_41");
        }
        if (rule42Amount(adjustment)) {
            problems.add("ADJUST_42");
        }
        if (rule43RatePercent(adjustment)) {
            problems.add("ADJUST_43");
        }
        if (rule44Attempts(adjustment)) {
            problems.add("ADJUST_44");
        }
        if (rule45Priority(adjustment)) {
            problems.add("ADJUST_45");
        }
        if (rule46Term(adjustment)) {
            problems.add("ADJUST_46");
        }
        if (rule47Score(adjustment)) {
            problems.add("ADJUST_47");
        }
        if (rule48LimitAmount(adjustment)) {
            problems.add("ADJUST_48");
        }
        if (rule49FeeAmount(adjustment)) {
            problems.add("ADJUST_49");
        }
        if (rule50Amount(adjustment)) {
            problems.add("ADJUST_50");
        }
        if (rule51RatePercent(adjustment)) {
            problems.add("ADJUST_51");
        }
        if (rule52Attempts(adjustment)) {
            problems.add("ADJUST_52");
        }
        if (rule53Priority(adjustment)) {
            problems.add("ADJUST_53");
        }
        if (rule54Term(adjustment)) {
            problems.add("ADJUST_54");
        }
        if (rule55Score(adjustment)) {
            problems.add("ADJUST_55");
        }
        if (rule56LimitAmount(adjustment)) {
            problems.add("ADJUST_56");
        }
        if (rule57FeeAmount(adjustment)) {
            problems.add("ADJUST_57");
        }
        if (rule58Amount(adjustment)) {
            problems.add("ADJUST_58");
        }
        if (rule59RatePercent(adjustment)) {
            problems.add("ADJUST_59");
        }
        if (rule60Attempts(adjustment)) {
            problems.add("ADJUST_60");
        }
        if (rule61Priority(adjustment)) {
            problems.add("ADJUST_61");
        }
        if (rule62Term(adjustment)) {
            problems.add("ADJUST_62");
        }
        if (rule63Score(adjustment)) {
            problems.add("ADJUST_63");
        }
        if (rule64LimitAmount(adjustment)) {
            problems.add("ADJUST_64");
        }
        if (rule65FeeAmount(adjustment)) {
            problems.add("ADJUST_65");
        }
        if (rule66Amount(adjustment)) {
            problems.add("ADJUST_66");
        }
        if (rule67RatePercent(adjustment)) {
            problems.add("ADJUST_67");
        }
        if (rule68Attempts(adjustment)) {
            problems.add("ADJUST_68");
        }
        if (rule69Priority(adjustment)) {
            problems.add("ADJUST_69");
        }
        if (rule70Term(adjustment)) {
            problems.add("ADJUST_70");
        }
        if (rule71Score(adjustment)) {
            problems.add("ADJUST_71");
        }
        if (rule72LimitAmount(adjustment)) {
            problems.add("ADJUST_72");
        }
        if (rule73FeeAmount(adjustment)) {
            problems.add("ADJUST_73");
        }
        if (rule74Amount(adjustment)) {
            problems.add("ADJUST_74");
        }
        if (rule75RatePercent(adjustment)) {
            problems.add("ADJUST_75");
        }
        if (rule76Attempts(adjustment)) {
            problems.add("ADJUST_76");
        }
        if (rule77Priority(adjustment)) {
            problems.add("ADJUST_77");
        }
        if (rule78Term(adjustment)) {
            problems.add("ADJUST_78");
        }
        if (rule79Score(adjustment)) {
            problems.add("ADJUST_79");
        }
        if (rule80LimitAmount(adjustment)) {
            problems.add("ADJUST_80");
        }
        if (rule81FeeAmount(adjustment)) {
            problems.add("ADJUST_81");
        }
        if (rule82Amount(adjustment)) {
            problems.add("ADJUST_82");
        }
        if (rule83RatePercent(adjustment)) {
            problems.add("ADJUST_83");
        }
        if (rule84Attempts(adjustment)) {
            problems.add("ADJUST_84");
        }
        if (rule85Priority(adjustment)) {
            problems.add("ADJUST_85");
        }
        if (rule86Term(adjustment)) {
            problems.add("ADJUST_86");
        }
        if (rule87Score(adjustment)) {
            problems.add("ADJUST_87");
        }
        if (rule88LimitAmount(adjustment)) {
            problems.add("ADJUST_88");
        }
        if (rule89FeeAmount(adjustment)) {
            problems.add("ADJUST_89");
        }
        if (rule90Amount(adjustment)) {
            problems.add("ADJUST_90");
        }
        if (rule91RatePercent(adjustment)) {
            problems.add("ADJUST_91");
        }
        if (rule92Attempts(adjustment)) {
            problems.add("ADJUST_92");
        }
        if (rule93Priority(adjustment)) {
            problems.add("ADJUST_93");
        }
        if (rule94Term(adjustment)) {
            problems.add("ADJUST_94");
        }
        if (rule95Score(adjustment)) {
            problems.add("ADJUST_95");
        }
        if (rule96LimitAmount(adjustment)) {
            problems.add("ADJUST_96");
        }
        if (rule97FeeAmount(adjustment)) {
            problems.add("ADJUST_97");
        }
        if (rule98Amount(adjustment)) {
            problems.add("ADJUST_98");
        }
        return problems;
    }

    /** ADJUST_01: feeAmount > 10000. */
    boolean rule1FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ADJUST_02: amount < 25000. */
    boolean rule2Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ADJUST_03: ratePercent < 18.0. */
    boolean rule3RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("18.0")) < 0;
    }

    /** ADJUST_04: attempts >= 8. */
    boolean rule4Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() >= 8;
    }

    /** ADJUST_05: priority >= 33. */
    boolean rule5Priority(Adjustment adjustment) {
        return adjustment.getPriority() >= 33;
    }

    /** ADJUST_06: term >= 35. */
    boolean rule6Term(Adjustment adjustment) {
        return adjustment.getTerm() >= 35;
    }

    /** ADJUST_07: score > 7. */
    boolean rule7Score(Adjustment adjustment) {
        return adjustment.getScore() > 7;
    }

    /** ADJUST_08: limitAmount >= 500. */
    boolean rule8LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** ADJUST_09: feeAmount < 250. */
    boolean rule9FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ADJUST_10: amount > 25000. */
    boolean rule10Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** ADJUST_11: ratePercent > 18.65. */
    boolean rule11RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("18.65")) > 0;
    }

    /** ADJUST_12: attempts >= 7. */
    boolean rule12Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() >= 7;
    }

    /** ADJUST_13: priority < 8. */
    boolean rule13Priority(Adjustment adjustment) {
        return adjustment.getPriority() < 8;
    }

    /** ADJUST_14: term >= 40. */
    boolean rule14Term(Adjustment adjustment) {
        return adjustment.getTerm() >= 40;
    }

    /** ADJUST_15: score > 31. */
    boolean rule15Score(Adjustment adjustment) {
        return adjustment.getScore() > 31;
    }

    /** ADJUST_16: limitAmount < 10000. */
    boolean rule16LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ADJUST_17: feeAmount < 5000. */
    boolean rule17FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** ADJUST_18: amount < 5000. */
    boolean rule18Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** ADJUST_19: ratePercent > 3.18. */
    boolean rule19RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("3.18")) > 0;
    }

    /** ADJUST_20: attempts >= 23. */
    boolean rule20Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() >= 23;
    }

    /** ADJUST_21: priority > 37. */
    boolean rule21Priority(Adjustment adjustment) {
        return adjustment.getPriority() > 37;
    }

    /** ADJUST_22: term < 38. */
    boolean rule22Term(Adjustment adjustment) {
        return adjustment.getTerm() < 38;
    }

    /** ADJUST_23: score < 27. */
    boolean rule23Score(Adjustment adjustment) {
        return adjustment.getScore() < 27;
    }

    /** ADJUST_24: limitAmount >= 500. */
    boolean rule24LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** ADJUST_25: feeAmount < 5000. */
    boolean rule25FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** ADJUST_26: amount > 250. */
    boolean rule26Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** ADJUST_27: ratePercent > 11.75. */
    boolean rule27RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("11.75")) > 0;
    }

    /** ADJUST_28: attempts > 26. */
    boolean rule28Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() > 26;
    }

    /** ADJUST_29: priority < 4. */
    boolean rule29Priority(Adjustment adjustment) {
        return adjustment.getPriority() < 4;
    }

    /** ADJUST_30: term >= 2. */
    boolean rule30Term(Adjustment adjustment) {
        return adjustment.getTerm() >= 2;
    }

    /** ADJUST_31: score >= 17. */
    boolean rule31Score(Adjustment adjustment) {
        return adjustment.getScore() >= 17;
    }

    /** ADJUST_32: limitAmount > 10000. */
    boolean rule32LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ADJUST_33: feeAmount < 2500. */
    boolean rule33FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** ADJUST_34: amount > 500. */
    boolean rule34Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ADJUST_35: ratePercent < 1.11. */
    boolean rule35RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("1.11")) < 0;
    }

    /** ADJUST_36: attempts < 35. */
    boolean rule36Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() < 35;
    }

    /** ADJUST_37: priority >= 39. */
    boolean rule37Priority(Adjustment adjustment) {
        return adjustment.getPriority() >= 39;
    }

    /** ADJUST_38: term > 27. */
    boolean rule38Term(Adjustment adjustment) {
        return adjustment.getTerm() > 27;
    }

    /** ADJUST_39: score >= 14. */
    boolean rule39Score(Adjustment adjustment) {
        return adjustment.getScore() >= 14;
    }

    /** ADJUST_40: limitAmount >= 2500. */
    boolean rule40LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ADJUST_41: feeAmount >= 5000. */
    boolean rule41FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** ADJUST_42: amount > 2500. */
    boolean rule42Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ADJUST_43: ratePercent > 6.0. */
    boolean rule43RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("6.0")) > 0;
    }

    /** ADJUST_44: attempts < 18. */
    boolean rule44Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() < 18;
    }

    /** ADJUST_45: priority >= 39. */
    boolean rule45Priority(Adjustment adjustment) {
        return adjustment.getPriority() >= 39;
    }

    /** ADJUST_46: term > 10. */
    boolean rule46Term(Adjustment adjustment) {
        return adjustment.getTerm() > 10;
    }

    /** ADJUST_47: score >= 12. */
    boolean rule47Score(Adjustment adjustment) {
        return adjustment.getScore() >= 12;
    }

    /** ADJUST_48: limitAmount >= 250. */
    boolean rule48LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** ADJUST_49: feeAmount >= 5000. */
    boolean rule49FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** ADJUST_50: amount >= 10000. */
    boolean rule50Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** ADJUST_51: ratePercent < 26.11. */
    boolean rule51RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("26.11")) < 0;
    }

    /** ADJUST_52: attempts >= 38. */
    boolean rule52Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() >= 38;
    }

    /** ADJUST_53: priority > 31. */
    boolean rule53Priority(Adjustment adjustment) {
        return adjustment.getPriority() > 31;
    }

    /** ADJUST_54: term > 19. */
    boolean rule54Term(Adjustment adjustment) {
        return adjustment.getTerm() > 19;
    }

    /** ADJUST_55: score >= 10. */
    boolean rule55Score(Adjustment adjustment) {
        return adjustment.getScore() >= 10;
    }

    /** ADJUST_56: limitAmount >= 25000. */
    boolean rule56LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ADJUST_57: feeAmount < 5000. */
    boolean rule57FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** ADJUST_58: amount >= 25000. */
    boolean rule58Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ADJUST_59: ratePercent >= 19.15. */
    boolean rule59RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("19.15")) >= 0;
    }

    /** ADJUST_60: attempts >= 8. */
    boolean rule60Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() >= 8;
    }

    /** ADJUST_61: priority > 12. */
    boolean rule61Priority(Adjustment adjustment) {
        return adjustment.getPriority() > 12;
    }

    /** ADJUST_62: term > 11. */
    boolean rule62Term(Adjustment adjustment) {
        return adjustment.getTerm() > 11;
    }

    /** ADJUST_63: score >= 26. */
    boolean rule63Score(Adjustment adjustment) {
        return adjustment.getScore() >= 26;
    }

    /** ADJUST_64: limitAmount > 500. */
    boolean rule64LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ADJUST_65: feeAmount > 2500. */
    boolean rule65FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ADJUST_66: amount >= 500. */
    boolean rule66Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** ADJUST_67: ratePercent > 6.92. */
    boolean rule67RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("6.92")) > 0;
    }

    /** ADJUST_68: attempts >= 24. */
    boolean rule68Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() >= 24;
    }

    /** ADJUST_69: priority > 8. */
    boolean rule69Priority(Adjustment adjustment) {
        return adjustment.getPriority() > 8;
    }

    /** ADJUST_70: term >= 5. */
    boolean rule70Term(Adjustment adjustment) {
        return adjustment.getTerm() >= 5;
    }

    /** ADJUST_71: score < 21. */
    boolean rule71Score(Adjustment adjustment) {
        return adjustment.getScore() < 21;
    }

    /** ADJUST_72: limitAmount >= 5000. */
    boolean rule72LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** ADJUST_73: feeAmount >= 500. */
    boolean rule73FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** ADJUST_74: amount >= 1000. */
    boolean rule74Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** ADJUST_75: ratePercent < 25.33. */
    boolean rule75RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("25.33")) < 0;
    }

    /** ADJUST_76: attempts < 32. */
    boolean rule76Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() < 32;
    }

    /** ADJUST_77: priority > 37. */
    boolean rule77Priority(Adjustment adjustment) {
        return adjustment.getPriority() > 37;
    }

    /** ADJUST_78: term < 9. */
    boolean rule78Term(Adjustment adjustment) {
        return adjustment.getTerm() < 9;
    }

    /** ADJUST_79: score > 18. */
    boolean rule79Score(Adjustment adjustment) {
        return adjustment.getScore() > 18;
    }

    /** ADJUST_80: limitAmount >= 5000. */
    boolean rule80LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** ADJUST_81: feeAmount >= 1000. */
    boolean rule81FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** ADJUST_82: amount >= 500. */
    boolean rule82Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** ADJUST_83: ratePercent >= 11.99. */
    boolean rule83RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("11.99")) >= 0;
    }

    /** ADJUST_84: attempts > 8. */
    boolean rule84Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() > 8;
    }

    /** ADJUST_85: priority > 8. */
    boolean rule85Priority(Adjustment adjustment) {
        return adjustment.getPriority() > 8;
    }

    /** ADJUST_86: term > 20. */
    boolean rule86Term(Adjustment adjustment) {
        return adjustment.getTerm() > 20;
    }

    /** ADJUST_87: score > 4. */
    boolean rule87Score(Adjustment adjustment) {
        return adjustment.getScore() > 4;
    }

    /** ADJUST_88: limitAmount < 2500. */
    boolean rule88LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** ADJUST_89: feeAmount < 10000. */
    boolean rule89FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ADJUST_90: amount > 500. */
    boolean rule90Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ADJUST_91: ratePercent >= 16.76. */
    boolean rule91RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("16.76")) >= 0;
    }

    /** ADJUST_92: attempts >= 24. */
    boolean rule92Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() >= 24;
    }

    /** ADJUST_93: priority < 29. */
    boolean rule93Priority(Adjustment adjustment) {
        return adjustment.getPriority() < 29;
    }

    /** ADJUST_94: term < 26. */
    boolean rule94Term(Adjustment adjustment) {
        return adjustment.getTerm() < 26;
    }

    /** ADJUST_95: score >= 21. */
    boolean rule95Score(Adjustment adjustment) {
        return adjustment.getScore() >= 21;
    }

    /** ADJUST_96: limitAmount < 500. */
    boolean rule96LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** ADJUST_97: feeAmount < 10000. */
    boolean rule97FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ADJUST_98: amount > 250. */
    boolean rule98Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("250")) > 0;
    }
}

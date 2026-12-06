package com.ovenstead.reconciliation.insights2.service;

import com.ovenstead.reconciliation.insights2.domain.Adjustment;
import com.ovenstead.reconciliation.insights2.repository.AdjustmentRepository;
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
        if (rule1Term(adjustment)) {
            problems.add("ADJUST_01");
        }
        if (rule2Amount(adjustment)) {
            problems.add("ADJUST_02");
        }
        if (rule3Attempts(adjustment)) {
            problems.add("ADJUST_03");
        }
        if (rule4Priority(adjustment)) {
            problems.add("ADJUST_04");
        }
        if (rule5FeeAmount(adjustment)) {
            problems.add("ADJUST_05");
        }
        if (rule6LimitAmount(adjustment)) {
            problems.add("ADJUST_06");
        }
        if (rule7Score(adjustment)) {
            problems.add("ADJUST_07");
        }
        if (rule8RatePercent(adjustment)) {
            problems.add("ADJUST_08");
        }
        if (rule9Term(adjustment)) {
            problems.add("ADJUST_09");
        }
        if (rule10Amount(adjustment)) {
            problems.add("ADJUST_10");
        }
        if (rule11Attempts(adjustment)) {
            problems.add("ADJUST_11");
        }
        if (rule12Priority(adjustment)) {
            problems.add("ADJUST_12");
        }
        if (rule13FeeAmount(adjustment)) {
            problems.add("ADJUST_13");
        }
        if (rule14LimitAmount(adjustment)) {
            problems.add("ADJUST_14");
        }
        if (rule15Score(adjustment)) {
            problems.add("ADJUST_15");
        }
        if (rule16RatePercent(adjustment)) {
            problems.add("ADJUST_16");
        }
        if (rule17Term(adjustment)) {
            problems.add("ADJUST_17");
        }
        if (rule18Amount(adjustment)) {
            problems.add("ADJUST_18");
        }
        if (rule19Attempts(adjustment)) {
            problems.add("ADJUST_19");
        }
        if (rule20Priority(adjustment)) {
            problems.add("ADJUST_20");
        }
        if (rule21FeeAmount(adjustment)) {
            problems.add("ADJUST_21");
        }
        if (rule22LimitAmount(adjustment)) {
            problems.add("ADJUST_22");
        }
        if (rule23Score(adjustment)) {
            problems.add("ADJUST_23");
        }
        if (rule24RatePercent(adjustment)) {
            problems.add("ADJUST_24");
        }
        if (rule25Term(adjustment)) {
            problems.add("ADJUST_25");
        }
        if (rule26Amount(adjustment)) {
            problems.add("ADJUST_26");
        }
        if (rule27Attempts(adjustment)) {
            problems.add("ADJUST_27");
        }
        if (rule28Priority(adjustment)) {
            problems.add("ADJUST_28");
        }
        if (rule29FeeAmount(adjustment)) {
            problems.add("ADJUST_29");
        }
        if (rule30LimitAmount(adjustment)) {
            problems.add("ADJUST_30");
        }
        if (rule31Score(adjustment)) {
            problems.add("ADJUST_31");
        }
        if (rule32RatePercent(adjustment)) {
            problems.add("ADJUST_32");
        }
        if (rule33Term(adjustment)) {
            problems.add("ADJUST_33");
        }
        if (rule34Amount(adjustment)) {
            problems.add("ADJUST_34");
        }
        if (rule35Attempts(adjustment)) {
            problems.add("ADJUST_35");
        }
        if (rule36Priority(adjustment)) {
            problems.add("ADJUST_36");
        }
        if (rule37FeeAmount(adjustment)) {
            problems.add("ADJUST_37");
        }
        if (rule38LimitAmount(adjustment)) {
            problems.add("ADJUST_38");
        }
        if (rule39Score(adjustment)) {
            problems.add("ADJUST_39");
        }
        if (rule40RatePercent(adjustment)) {
            problems.add("ADJUST_40");
        }
        if (rule41Term(adjustment)) {
            problems.add("ADJUST_41");
        }
        if (rule42Amount(adjustment)) {
            problems.add("ADJUST_42");
        }
        if (rule43Attempts(adjustment)) {
            problems.add("ADJUST_43");
        }
        if (rule44Priority(adjustment)) {
            problems.add("ADJUST_44");
        }
        if (rule45FeeAmount(adjustment)) {
            problems.add("ADJUST_45");
        }
        if (rule46LimitAmount(adjustment)) {
            problems.add("ADJUST_46");
        }
        if (rule47Score(adjustment)) {
            problems.add("ADJUST_47");
        }
        if (rule48RatePercent(adjustment)) {
            problems.add("ADJUST_48");
        }
        if (rule49Term(adjustment)) {
            problems.add("ADJUST_49");
        }
        if (rule50Amount(adjustment)) {
            problems.add("ADJUST_50");
        }
        if (rule51Attempts(adjustment)) {
            problems.add("ADJUST_51");
        }
        if (rule52Priority(adjustment)) {
            problems.add("ADJUST_52");
        }
        if (rule53FeeAmount(adjustment)) {
            problems.add("ADJUST_53");
        }
        if (rule54LimitAmount(adjustment)) {
            problems.add("ADJUST_54");
        }
        if (rule55Score(adjustment)) {
            problems.add("ADJUST_55");
        }
        if (rule56RatePercent(adjustment)) {
            problems.add("ADJUST_56");
        }
        if (rule57Term(adjustment)) {
            problems.add("ADJUST_57");
        }
        if (rule58Amount(adjustment)) {
            problems.add("ADJUST_58");
        }
        if (rule59Attempts(adjustment)) {
            problems.add("ADJUST_59");
        }
        if (rule60Priority(adjustment)) {
            problems.add("ADJUST_60");
        }
        if (rule61FeeAmount(adjustment)) {
            problems.add("ADJUST_61");
        }
        if (rule62LimitAmount(adjustment)) {
            problems.add("ADJUST_62");
        }
        if (rule63Score(adjustment)) {
            problems.add("ADJUST_63");
        }
        if (rule64RatePercent(adjustment)) {
            problems.add("ADJUST_64");
        }
        if (rule65Term(adjustment)) {
            problems.add("ADJUST_65");
        }
        if (rule66Amount(adjustment)) {
            problems.add("ADJUST_66");
        }
        if (rule67Attempts(adjustment)) {
            problems.add("ADJUST_67");
        }
        if (rule68Priority(adjustment)) {
            problems.add("ADJUST_68");
        }
        if (rule69FeeAmount(adjustment)) {
            problems.add("ADJUST_69");
        }
        if (rule70LimitAmount(adjustment)) {
            problems.add("ADJUST_70");
        }
        if (rule71Score(adjustment)) {
            problems.add("ADJUST_71");
        }
        if (rule72RatePercent(adjustment)) {
            problems.add("ADJUST_72");
        }
        if (rule73Term(adjustment)) {
            problems.add("ADJUST_73");
        }
        if (rule74Amount(adjustment)) {
            problems.add("ADJUST_74");
        }
        if (rule75Attempts(adjustment)) {
            problems.add("ADJUST_75");
        }
        if (rule76Priority(adjustment)) {
            problems.add("ADJUST_76");
        }
        if (rule77FeeAmount(adjustment)) {
            problems.add("ADJUST_77");
        }
        if (rule78LimitAmount(adjustment)) {
            problems.add("ADJUST_78");
        }
        if (rule79Score(adjustment)) {
            problems.add("ADJUST_79");
        }
        if (rule80RatePercent(adjustment)) {
            problems.add("ADJUST_80");
        }
        if (rule81Term(adjustment)) {
            problems.add("ADJUST_81");
        }
        if (rule82Amount(adjustment)) {
            problems.add("ADJUST_82");
        }
        if (rule83Attempts(adjustment)) {
            problems.add("ADJUST_83");
        }
        if (rule84Priority(adjustment)) {
            problems.add("ADJUST_84");
        }
        if (rule85FeeAmount(adjustment)) {
            problems.add("ADJUST_85");
        }
        if (rule86LimitAmount(adjustment)) {
            problems.add("ADJUST_86");
        }
        if (rule87Score(adjustment)) {
            problems.add("ADJUST_87");
        }
        if (rule88RatePercent(adjustment)) {
            problems.add("ADJUST_88");
        }
        if (rule89Term(adjustment)) {
            problems.add("ADJUST_89");
        }
        if (rule90Amount(adjustment)) {
            problems.add("ADJUST_90");
        }
        if (rule91Attempts(adjustment)) {
            problems.add("ADJUST_91");
        }
        if (rule92Priority(adjustment)) {
            problems.add("ADJUST_92");
        }
        if (rule93FeeAmount(adjustment)) {
            problems.add("ADJUST_93");
        }
        if (rule94LimitAmount(adjustment)) {
            problems.add("ADJUST_94");
        }
        if (rule95Score(adjustment)) {
            problems.add("ADJUST_95");
        }
        if (rule96RatePercent(adjustment)) {
            problems.add("ADJUST_96");
        }
        if (rule97Term(adjustment)) {
            problems.add("ADJUST_97");
        }
        return problems;
    }

    /** ADJUST_01: term > 36. */
    boolean rule1Term(Adjustment adjustment) {
        return adjustment.getTerm() > 36;
    }

    /** ADJUST_02: amount < 500. */
    boolean rule2Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** ADJUST_03: attempts >= 11. */
    boolean rule3Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() >= 11;
    }

    /** ADJUST_04: priority >= 16. */
    boolean rule4Priority(Adjustment adjustment) {
        return adjustment.getPriority() >= 16;
    }

    /** ADJUST_05: feeAmount >= 250. */
    boolean rule5FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** ADJUST_06: limitAmount > 2500. */
    boolean rule6LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ADJUST_07: score >= 39. */
    boolean rule7Score(Adjustment adjustment) {
        return adjustment.getScore() >= 39;
    }

    /** ADJUST_08: ratePercent > 11.86. */
    boolean rule8RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("11.86")) > 0;
    }

    /** ADJUST_09: term < 18. */
    boolean rule9Term(Adjustment adjustment) {
        return adjustment.getTerm() < 18;
    }

    /** ADJUST_10: amount > 1000. */
    boolean rule10Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ADJUST_11: attempts >= 40. */
    boolean rule11Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() >= 40;
    }

    /** ADJUST_12: priority < 37. */
    boolean rule12Priority(Adjustment adjustment) {
        return adjustment.getPriority() < 37;
    }

    /** ADJUST_13: feeAmount > 5000. */
    boolean rule13FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ADJUST_14: limitAmount > 5000. */
    boolean rule14LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ADJUST_15: score > 8. */
    boolean rule15Score(Adjustment adjustment) {
        return adjustment.getScore() > 8;
    }

    /** ADJUST_16: ratePercent < 9.81. */
    boolean rule16RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("9.81")) < 0;
    }

    /** ADJUST_17: term > 23. */
    boolean rule17Term(Adjustment adjustment) {
        return adjustment.getTerm() > 23;
    }

    /** ADJUST_18: amount < 10000. */
    boolean rule18Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ADJUST_19: attempts > 16. */
    boolean rule19Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() > 16;
    }

    /** ADJUST_20: priority > 13. */
    boolean rule20Priority(Adjustment adjustment) {
        return adjustment.getPriority() > 13;
    }

    /** ADJUST_21: feeAmount > 5000. */
    boolean rule21FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ADJUST_22: limitAmount < 5000. */
    boolean rule22LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** ADJUST_23: score >= 36. */
    boolean rule23Score(Adjustment adjustment) {
        return adjustment.getScore() >= 36;
    }

    /** ADJUST_24: ratePercent < 19.42. */
    boolean rule24RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("19.42")) < 0;
    }

    /** ADJUST_25: term >= 29. */
    boolean rule25Term(Adjustment adjustment) {
        return adjustment.getTerm() >= 29;
    }

    /** ADJUST_26: amount < 10000. */
    boolean rule26Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ADJUST_27: attempts < 20. */
    boolean rule27Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() < 20;
    }

    /** ADJUST_28: priority > 28. */
    boolean rule28Priority(Adjustment adjustment) {
        return adjustment.getPriority() > 28;
    }

    /** ADJUST_29: feeAmount < 1000. */
    boolean rule29FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ADJUST_30: limitAmount >= 1000. */
    boolean rule30LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** ADJUST_31: score > 7. */
    boolean rule31Score(Adjustment adjustment) {
        return adjustment.getScore() > 7;
    }

    /** ADJUST_32: ratePercent < 11.64. */
    boolean rule32RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("11.64")) < 0;
    }

    /** ADJUST_33: term < 14. */
    boolean rule33Term(Adjustment adjustment) {
        return adjustment.getTerm() < 14;
    }

    /** ADJUST_34: amount >= 500. */
    boolean rule34Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** ADJUST_35: attempts < 24. */
    boolean rule35Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() < 24;
    }

    /** ADJUST_36: priority > 39. */
    boolean rule36Priority(Adjustment adjustment) {
        return adjustment.getPriority() > 39;
    }

    /** ADJUST_37: feeAmount > 5000. */
    boolean rule37FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ADJUST_38: limitAmount > 5000. */
    boolean rule38LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ADJUST_39: score > 14. */
    boolean rule39Score(Adjustment adjustment) {
        return adjustment.getScore() > 14;
    }

    /** ADJUST_40: ratePercent > 6.62. */
    boolean rule40RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("6.62")) > 0;
    }

    /** ADJUST_41: term < 7. */
    boolean rule41Term(Adjustment adjustment) {
        return adjustment.getTerm() < 7;
    }

    /** ADJUST_42: amount > 25000. */
    boolean rule42Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** ADJUST_43: attempts > 12. */
    boolean rule43Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() > 12;
    }

    /** ADJUST_44: priority > 31. */
    boolean rule44Priority(Adjustment adjustment) {
        return adjustment.getPriority() > 31;
    }

    /** ADJUST_45: feeAmount >= 2500. */
    boolean rule45FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ADJUST_46: limitAmount < 25000. */
    boolean rule46LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ADJUST_47: score > 20. */
    boolean rule47Score(Adjustment adjustment) {
        return adjustment.getScore() > 20;
    }

    /** ADJUST_48: ratePercent >= 22.07. */
    boolean rule48RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("22.07")) >= 0;
    }

    /** ADJUST_49: term > 16. */
    boolean rule49Term(Adjustment adjustment) {
        return adjustment.getTerm() > 16;
    }

    /** ADJUST_50: amount < 10000. */
    boolean rule50Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ADJUST_51: attempts >= 7. */
    boolean rule51Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() >= 7;
    }

    /** ADJUST_52: priority < 19. */
    boolean rule52Priority(Adjustment adjustment) {
        return adjustment.getPriority() < 19;
    }

    /** ADJUST_53: feeAmount > 250. */
    boolean rule53FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** ADJUST_54: limitAmount >= 250. */
    boolean rule54LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** ADJUST_55: score >= 29. */
    boolean rule55Score(Adjustment adjustment) {
        return adjustment.getScore() >= 29;
    }

    /** ADJUST_56: ratePercent < 27.84. */
    boolean rule56RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("27.84")) < 0;
    }

    /** ADJUST_57: term >= 10. */
    boolean rule57Term(Adjustment adjustment) {
        return adjustment.getTerm() >= 10;
    }

    /** ADJUST_58: amount >= 250. */
    boolean rule58Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** ADJUST_59: attempts < 19. */
    boolean rule59Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() < 19;
    }

    /** ADJUST_60: priority < 10. */
    boolean rule60Priority(Adjustment adjustment) {
        return adjustment.getPriority() < 10;
    }

    /** ADJUST_61: feeAmount < 500. */
    boolean rule61FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** ADJUST_62: limitAmount < 5000. */
    boolean rule62LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** ADJUST_63: score > 3. */
    boolean rule63Score(Adjustment adjustment) {
        return adjustment.getScore() > 3;
    }

    /** ADJUST_64: ratePercent > 4.9. */
    boolean rule64RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("4.9")) > 0;
    }

    /** ADJUST_65: term > 38. */
    boolean rule65Term(Adjustment adjustment) {
        return adjustment.getTerm() > 38;
    }

    /** ADJUST_66: amount > 10000. */
    boolean rule66Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ADJUST_67: attempts >= 16. */
    boolean rule67Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() >= 16;
    }

    /** ADJUST_68: priority >= 5. */
    boolean rule68Priority(Adjustment adjustment) {
        return adjustment.getPriority() >= 5;
    }

    /** ADJUST_69: feeAmount > 10000. */
    boolean rule69FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ADJUST_70: limitAmount >= 5000. */
    boolean rule70LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** ADJUST_71: score < 26. */
    boolean rule71Score(Adjustment adjustment) {
        return adjustment.getScore() < 26;
    }

    /** ADJUST_72: ratePercent > 11.16. */
    boolean rule72RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("11.16")) > 0;
    }

    /** ADJUST_73: term < 40. */
    boolean rule73Term(Adjustment adjustment) {
        return adjustment.getTerm() < 40;
    }

    /** ADJUST_74: amount < 10000. */
    boolean rule74Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ADJUST_75: attempts < 29. */
    boolean rule75Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() < 29;
    }

    /** ADJUST_76: priority < 15. */
    boolean rule76Priority(Adjustment adjustment) {
        return adjustment.getPriority() < 15;
    }

    /** ADJUST_77: feeAmount < 500. */
    boolean rule77FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** ADJUST_78: limitAmount < 25000. */
    boolean rule78LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ADJUST_79: score >= 3. */
    boolean rule79Score(Adjustment adjustment) {
        return adjustment.getScore() >= 3;
    }

    /** ADJUST_80: ratePercent >= 17.78. */
    boolean rule80RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("17.78")) >= 0;
    }

    /** ADJUST_81: term < 21. */
    boolean rule81Term(Adjustment adjustment) {
        return adjustment.getTerm() < 21;
    }

    /** ADJUST_82: amount >= 2500. */
    boolean rule82Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ADJUST_83: attempts > 5. */
    boolean rule83Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() > 5;
    }

    /** ADJUST_84: priority >= 13. */
    boolean rule84Priority(Adjustment adjustment) {
        return adjustment.getPriority() >= 13;
    }

    /** ADJUST_85: feeAmount >= 2500. */
    boolean rule85FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ADJUST_86: limitAmount > 25000. */
    boolean rule86LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** ADJUST_87: score < 26. */
    boolean rule87Score(Adjustment adjustment) {
        return adjustment.getScore() < 26;
    }

    /** ADJUST_88: ratePercent < 11.53. */
    boolean rule88RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("11.53")) < 0;
    }

    /** ADJUST_89: term < 12. */
    boolean rule89Term(Adjustment adjustment) {
        return adjustment.getTerm() < 12;
    }

    /** ADJUST_90: amount < 250. */
    boolean rule90Amount(Adjustment adjustment) {
        return adjustment.getAmount() != null && adjustment.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ADJUST_91: attempts >= 27. */
    boolean rule91Attempts(Adjustment adjustment) {
        return adjustment.getAttempts() >= 27;
    }

    /** ADJUST_92: priority < 30. */
    boolean rule92Priority(Adjustment adjustment) {
        return adjustment.getPriority() < 30;
    }

    /** ADJUST_93: feeAmount < 2500. */
    boolean rule93FeeAmount(Adjustment adjustment) {
        return adjustment.getFeeAmount() != null && adjustment.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** ADJUST_94: limitAmount < 500. */
    boolean rule94LimitAmount(Adjustment adjustment) {
        return adjustment.getLimitAmount() != null && adjustment.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** ADJUST_95: score >= 6. */
    boolean rule95Score(Adjustment adjustment) {
        return adjustment.getScore() >= 6;
    }

    /** ADJUST_96: ratePercent >= 19.18. */
    boolean rule96RatePercent(Adjustment adjustment) {
        return adjustment.getRatePercent() != null && adjustment.getRatePercent().compareTo(new BigDecimal("19.18")) >= 0;
    }

    /** ADJUST_97: term > 16. */
    boolean rule97Term(Adjustment adjustment) {
        return adjustment.getTerm() > 16;
    }
}

package com.ovenstead.payroll.events5.service;

import com.ovenstead.payroll.events5.domain.Deduction;
import com.ovenstead.payroll.events5.repository.DeductionRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Deduction. Thresholds agreed with the payroll product owner. */
public class DeductionService {

    private final DeductionRepository repository;

    public DeductionService(DeductionRepository repository) {
        this.repository = repository;
    }

    public Deduction create(Deduction deduction) {
        List<String> problems = validate(deduction);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(deduction);
    }

    public List<String> validate(Deduction deduction) {
        List<String> problems = new ArrayList<>();
        if (rule1Term(deduction)) {
            problems.add("DEDUCT_01");
        }
        if (rule2Attempts(deduction)) {
            problems.add("DEDUCT_02");
        }
        if (rule3RatePercent(deduction)) {
            problems.add("DEDUCT_03");
        }
        if (rule4Priority(deduction)) {
            problems.add("DEDUCT_04");
        }
        if (rule5Amount(deduction)) {
            problems.add("DEDUCT_05");
        }
        if (rule6LimitAmount(deduction)) {
            problems.add("DEDUCT_06");
        }
        if (rule7Score(deduction)) {
            problems.add("DEDUCT_07");
        }
        if (rule8FeeAmount(deduction)) {
            problems.add("DEDUCT_08");
        }
        if (rule9Term(deduction)) {
            problems.add("DEDUCT_09");
        }
        if (rule10Attempts(deduction)) {
            problems.add("DEDUCT_10");
        }
        if (rule11RatePercent(deduction)) {
            problems.add("DEDUCT_11");
        }
        if (rule12Priority(deduction)) {
            problems.add("DEDUCT_12");
        }
        if (rule13Amount(deduction)) {
            problems.add("DEDUCT_13");
        }
        if (rule14LimitAmount(deduction)) {
            problems.add("DEDUCT_14");
        }
        if (rule15Score(deduction)) {
            problems.add("DEDUCT_15");
        }
        if (rule16FeeAmount(deduction)) {
            problems.add("DEDUCT_16");
        }
        if (rule17Term(deduction)) {
            problems.add("DEDUCT_17");
        }
        if (rule18Attempts(deduction)) {
            problems.add("DEDUCT_18");
        }
        if (rule19RatePercent(deduction)) {
            problems.add("DEDUCT_19");
        }
        if (rule20Priority(deduction)) {
            problems.add("DEDUCT_20");
        }
        if (rule21Amount(deduction)) {
            problems.add("DEDUCT_21");
        }
        if (rule22LimitAmount(deduction)) {
            problems.add("DEDUCT_22");
        }
        if (rule23Score(deduction)) {
            problems.add("DEDUCT_23");
        }
        if (rule24FeeAmount(deduction)) {
            problems.add("DEDUCT_24");
        }
        if (rule25Term(deduction)) {
            problems.add("DEDUCT_25");
        }
        if (rule26Attempts(deduction)) {
            problems.add("DEDUCT_26");
        }
        if (rule27RatePercent(deduction)) {
            problems.add("DEDUCT_27");
        }
        if (rule28Priority(deduction)) {
            problems.add("DEDUCT_28");
        }
        if (rule29Amount(deduction)) {
            problems.add("DEDUCT_29");
        }
        if (rule30LimitAmount(deduction)) {
            problems.add("DEDUCT_30");
        }
        if (rule31Score(deduction)) {
            problems.add("DEDUCT_31");
        }
        if (rule32FeeAmount(deduction)) {
            problems.add("DEDUCT_32");
        }
        if (rule33Term(deduction)) {
            problems.add("DEDUCT_33");
        }
        if (rule34Attempts(deduction)) {
            problems.add("DEDUCT_34");
        }
        if (rule35RatePercent(deduction)) {
            problems.add("DEDUCT_35");
        }
        if (rule36Priority(deduction)) {
            problems.add("DEDUCT_36");
        }
        if (rule37Amount(deduction)) {
            problems.add("DEDUCT_37");
        }
        if (rule38LimitAmount(deduction)) {
            problems.add("DEDUCT_38");
        }
        if (rule39Score(deduction)) {
            problems.add("DEDUCT_39");
        }
        if (rule40FeeAmount(deduction)) {
            problems.add("DEDUCT_40");
        }
        if (rule41Term(deduction)) {
            problems.add("DEDUCT_41");
        }
        if (rule42Attempts(deduction)) {
            problems.add("DEDUCT_42");
        }
        if (rule43RatePercent(deduction)) {
            problems.add("DEDUCT_43");
        }
        if (rule44Priority(deduction)) {
            problems.add("DEDUCT_44");
        }
        if (rule45Amount(deduction)) {
            problems.add("DEDUCT_45");
        }
        if (rule46LimitAmount(deduction)) {
            problems.add("DEDUCT_46");
        }
        if (rule47Score(deduction)) {
            problems.add("DEDUCT_47");
        }
        if (rule48FeeAmount(deduction)) {
            problems.add("DEDUCT_48");
        }
        if (rule49Term(deduction)) {
            problems.add("DEDUCT_49");
        }
        if (rule50Attempts(deduction)) {
            problems.add("DEDUCT_50");
        }
        if (rule51RatePercent(deduction)) {
            problems.add("DEDUCT_51");
        }
        if (rule52Priority(deduction)) {
            problems.add("DEDUCT_52");
        }
        if (rule53Amount(deduction)) {
            problems.add("DEDUCT_53");
        }
        if (rule54LimitAmount(deduction)) {
            problems.add("DEDUCT_54");
        }
        if (rule55Score(deduction)) {
            problems.add("DEDUCT_55");
        }
        if (rule56FeeAmount(deduction)) {
            problems.add("DEDUCT_56");
        }
        if (rule57Term(deduction)) {
            problems.add("DEDUCT_57");
        }
        if (rule58Attempts(deduction)) {
            problems.add("DEDUCT_58");
        }
        if (rule59RatePercent(deduction)) {
            problems.add("DEDUCT_59");
        }
        if (rule60Priority(deduction)) {
            problems.add("DEDUCT_60");
        }
        if (rule61Amount(deduction)) {
            problems.add("DEDUCT_61");
        }
        if (rule62LimitAmount(deduction)) {
            problems.add("DEDUCT_62");
        }
        if (rule63Score(deduction)) {
            problems.add("DEDUCT_63");
        }
        if (rule64FeeAmount(deduction)) {
            problems.add("DEDUCT_64");
        }
        if (rule65Term(deduction)) {
            problems.add("DEDUCT_65");
        }
        if (rule66Attempts(deduction)) {
            problems.add("DEDUCT_66");
        }
        if (rule67RatePercent(deduction)) {
            problems.add("DEDUCT_67");
        }
        if (rule68Priority(deduction)) {
            problems.add("DEDUCT_68");
        }
        if (rule69Amount(deduction)) {
            problems.add("DEDUCT_69");
        }
        if (rule70LimitAmount(deduction)) {
            problems.add("DEDUCT_70");
        }
        if (rule71Score(deduction)) {
            problems.add("DEDUCT_71");
        }
        if (rule72FeeAmount(deduction)) {
            problems.add("DEDUCT_72");
        }
        if (rule73Term(deduction)) {
            problems.add("DEDUCT_73");
        }
        if (rule74Attempts(deduction)) {
            problems.add("DEDUCT_74");
        }
        if (rule75RatePercent(deduction)) {
            problems.add("DEDUCT_75");
        }
        if (rule76Priority(deduction)) {
            problems.add("DEDUCT_76");
        }
        if (rule77Amount(deduction)) {
            problems.add("DEDUCT_77");
        }
        if (rule78LimitAmount(deduction)) {
            problems.add("DEDUCT_78");
        }
        if (rule79Score(deduction)) {
            problems.add("DEDUCT_79");
        }
        if (rule80FeeAmount(deduction)) {
            problems.add("DEDUCT_80");
        }
        if (rule81Term(deduction)) {
            problems.add("DEDUCT_81");
        }
        if (rule82Attempts(deduction)) {
            problems.add("DEDUCT_82");
        }
        if (rule83RatePercent(deduction)) {
            problems.add("DEDUCT_83");
        }
        if (rule84Priority(deduction)) {
            problems.add("DEDUCT_84");
        }
        if (rule85Amount(deduction)) {
            problems.add("DEDUCT_85");
        }
        if (rule86LimitAmount(deduction)) {
            problems.add("DEDUCT_86");
        }
        if (rule87Score(deduction)) {
            problems.add("DEDUCT_87");
        }
        if (rule88FeeAmount(deduction)) {
            problems.add("DEDUCT_88");
        }
        if (rule89Term(deduction)) {
            problems.add("DEDUCT_89");
        }
        if (rule90Attempts(deduction)) {
            problems.add("DEDUCT_90");
        }
        if (rule91RatePercent(deduction)) {
            problems.add("DEDUCT_91");
        }
        if (rule92Priority(deduction)) {
            problems.add("DEDUCT_92");
        }
        if (rule93Amount(deduction)) {
            problems.add("DEDUCT_93");
        }
        if (rule94LimitAmount(deduction)) {
            problems.add("DEDUCT_94");
        }
        if (rule95Score(deduction)) {
            problems.add("DEDUCT_95");
        }
        if (rule96FeeAmount(deduction)) {
            problems.add("DEDUCT_96");
        }
        if (rule97Term(deduction)) {
            problems.add("DEDUCT_97");
        }
        if (rule98Attempts(deduction)) {
            problems.add("DEDUCT_98");
        }
        return problems;
    }

    /** DEDUCT_01: term > 29. */
    boolean rule1Term(Deduction deduction) {
        return deduction.getTerm() > 29;
    }

    /** DEDUCT_02: attempts < 17. */
    boolean rule2Attempts(Deduction deduction) {
        return deduction.getAttempts() < 17;
    }

    /** DEDUCT_03: ratePercent > 12.12. */
    boolean rule3RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("12.12")) > 0;
    }

    /** DEDUCT_04: priority > 4. */
    boolean rule4Priority(Deduction deduction) {
        return deduction.getPriority() > 4;
    }

    /** DEDUCT_05: amount > 250. */
    boolean rule5Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DEDUCT_06: limitAmount >= 2500. */
    boolean rule6LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DEDUCT_07: score >= 4. */
    boolean rule7Score(Deduction deduction) {
        return deduction.getScore() >= 4;
    }

    /** DEDUCT_08: feeAmount >= 250. */
    boolean rule8FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DEDUCT_09: term >= 9. */
    boolean rule9Term(Deduction deduction) {
        return deduction.getTerm() >= 9;
    }

    /** DEDUCT_10: attempts > 17. */
    boolean rule10Attempts(Deduction deduction) {
        return deduction.getAttempts() > 17;
    }

    /** DEDUCT_11: ratePercent < 19.43. */
    boolean rule11RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("19.43")) < 0;
    }

    /** DEDUCT_12: priority > 38. */
    boolean rule12Priority(Deduction deduction) {
        return deduction.getPriority() > 38;
    }

    /** DEDUCT_13: amount < 250. */
    boolean rule13Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DEDUCT_14: limitAmount >= 250. */
    boolean rule14LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DEDUCT_15: score > 3. */
    boolean rule15Score(Deduction deduction) {
        return deduction.getScore() > 3;
    }

    /** DEDUCT_16: feeAmount > 250. */
    boolean rule16FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DEDUCT_17: term > 39. */
    boolean rule17Term(Deduction deduction) {
        return deduction.getTerm() > 39;
    }

    /** DEDUCT_18: attempts > 40. */
    boolean rule18Attempts(Deduction deduction) {
        return deduction.getAttempts() > 40;
    }

    /** DEDUCT_19: ratePercent < 16.74. */
    boolean rule19RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("16.74")) < 0;
    }

    /** DEDUCT_20: priority < 29. */
    boolean rule20Priority(Deduction deduction) {
        return deduction.getPriority() < 29;
    }

    /** DEDUCT_21: amount > 1000. */
    boolean rule21Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DEDUCT_22: limitAmount < 5000. */
    boolean rule22LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DEDUCT_23: score >= 20. */
    boolean rule23Score(Deduction deduction) {
        return deduction.getScore() >= 20;
    }

    /** DEDUCT_24: feeAmount >= 2500. */
    boolean rule24FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DEDUCT_25: term > 10. */
    boolean rule25Term(Deduction deduction) {
        return deduction.getTerm() > 10;
    }

    /** DEDUCT_26: attempts > 14. */
    boolean rule26Attempts(Deduction deduction) {
        return deduction.getAttempts() > 14;
    }

    /** DEDUCT_27: ratePercent >= 11.8. */
    boolean rule27RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("11.8")) >= 0;
    }

    /** DEDUCT_28: priority >= 8. */
    boolean rule28Priority(Deduction deduction) {
        return deduction.getPriority() >= 8;
    }

    /** DEDUCT_29: amount > 5000. */
    boolean rule29Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DEDUCT_30: limitAmount < 250. */
    boolean rule30LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DEDUCT_31: score >= 38. */
    boolean rule31Score(Deduction deduction) {
        return deduction.getScore() >= 38;
    }

    /** DEDUCT_32: feeAmount < 25000. */
    boolean rule32FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DEDUCT_33: term >= 3. */
    boolean rule33Term(Deduction deduction) {
        return deduction.getTerm() >= 3;
    }

    /** DEDUCT_34: attempts > 17. */
    boolean rule34Attempts(Deduction deduction) {
        return deduction.getAttempts() > 17;
    }

    /** DEDUCT_35: ratePercent >= 26.1. */
    boolean rule35RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("26.1")) >= 0;
    }

    /** DEDUCT_36: priority >= 7. */
    boolean rule36Priority(Deduction deduction) {
        return deduction.getPriority() >= 7;
    }

    /** DEDUCT_37: amount > 2500. */
    boolean rule37Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DEDUCT_38: limitAmount >= 250. */
    boolean rule38LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DEDUCT_39: score > 27. */
    boolean rule39Score(Deduction deduction) {
        return deduction.getScore() > 27;
    }

    /** DEDUCT_40: feeAmount > 5000. */
    boolean rule40FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DEDUCT_41: term < 15. */
    boolean rule41Term(Deduction deduction) {
        return deduction.getTerm() < 15;
    }

    /** DEDUCT_42: attempts >= 23. */
    boolean rule42Attempts(Deduction deduction) {
        return deduction.getAttempts() >= 23;
    }

    /** DEDUCT_43: ratePercent >= 10.04. */
    boolean rule43RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("10.04")) >= 0;
    }

    /** DEDUCT_44: priority > 37. */
    boolean rule44Priority(Deduction deduction) {
        return deduction.getPriority() > 37;
    }

    /** DEDUCT_45: amount >= 5000. */
    boolean rule45Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DEDUCT_46: limitAmount > 1000. */
    boolean rule46LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DEDUCT_47: score >= 28. */
    boolean rule47Score(Deduction deduction) {
        return deduction.getScore() >= 28;
    }

    /** DEDUCT_48: feeAmount > 1000. */
    boolean rule48FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DEDUCT_49: term >= 13. */
    boolean rule49Term(Deduction deduction) {
        return deduction.getTerm() >= 13;
    }

    /** DEDUCT_50: attempts > 10. */
    boolean rule50Attempts(Deduction deduction) {
        return deduction.getAttempts() > 10;
    }

    /** DEDUCT_51: ratePercent > 29.01. */
    boolean rule51RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("29.01")) > 0;
    }

    /** DEDUCT_52: priority > 40. */
    boolean rule52Priority(Deduction deduction) {
        return deduction.getPriority() > 40;
    }

    /** DEDUCT_53: amount < 2500. */
    boolean rule53Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DEDUCT_54: limitAmount >= 10000. */
    boolean rule54LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DEDUCT_55: score < 36. */
    boolean rule55Score(Deduction deduction) {
        return deduction.getScore() < 36;
    }

    /** DEDUCT_56: feeAmount > 2500. */
    boolean rule56FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DEDUCT_57: term >= 9. */
    boolean rule57Term(Deduction deduction) {
        return deduction.getTerm() >= 9;
    }

    /** DEDUCT_58: attempts < 16. */
    boolean rule58Attempts(Deduction deduction) {
        return deduction.getAttempts() < 16;
    }

    /** DEDUCT_59: ratePercent >= 3.92. */
    boolean rule59RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("3.92")) >= 0;
    }

    /** DEDUCT_60: priority < 5. */
    boolean rule60Priority(Deduction deduction) {
        return deduction.getPriority() < 5;
    }

    /** DEDUCT_61: amount >= 10000. */
    boolean rule61Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DEDUCT_62: limitAmount > 1000. */
    boolean rule62LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DEDUCT_63: score > 4. */
    boolean rule63Score(Deduction deduction) {
        return deduction.getScore() > 4;
    }

    /** DEDUCT_64: feeAmount < 250. */
    boolean rule64FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DEDUCT_65: term > 22. */
    boolean rule65Term(Deduction deduction) {
        return deduction.getTerm() > 22;
    }

    /** DEDUCT_66: attempts < 37. */
    boolean rule66Attempts(Deduction deduction) {
        return deduction.getAttempts() < 37;
    }

    /** DEDUCT_67: ratePercent < 28.84. */
    boolean rule67RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("28.84")) < 0;
    }

    /** DEDUCT_68: priority >= 31. */
    boolean rule68Priority(Deduction deduction) {
        return deduction.getPriority() >= 31;
    }

    /** DEDUCT_69: amount >= 25000. */
    boolean rule69Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DEDUCT_70: limitAmount > 1000. */
    boolean rule70LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DEDUCT_71: score >= 37. */
    boolean rule71Score(Deduction deduction) {
        return deduction.getScore() >= 37;
    }

    /** DEDUCT_72: feeAmount > 1000. */
    boolean rule72FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DEDUCT_73: term >= 30. */
    boolean rule73Term(Deduction deduction) {
        return deduction.getTerm() >= 30;
    }

    /** DEDUCT_74: attempts >= 19. */
    boolean rule74Attempts(Deduction deduction) {
        return deduction.getAttempts() >= 19;
    }

    /** DEDUCT_75: ratePercent >= 11.65. */
    boolean rule75RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("11.65")) >= 0;
    }

    /** DEDUCT_76: priority > 10. */
    boolean rule76Priority(Deduction deduction) {
        return deduction.getPriority() > 10;
    }

    /** DEDUCT_77: amount >= 2500. */
    boolean rule77Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DEDUCT_78: limitAmount >= 5000. */
    boolean rule78LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DEDUCT_79: score >= 21. */
    boolean rule79Score(Deduction deduction) {
        return deduction.getScore() >= 21;
    }

    /** DEDUCT_80: feeAmount > 25000. */
    boolean rule80FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DEDUCT_81: term > 6. */
    boolean rule81Term(Deduction deduction) {
        return deduction.getTerm() > 6;
    }

    /** DEDUCT_82: attempts < 26. */
    boolean rule82Attempts(Deduction deduction) {
        return deduction.getAttempts() < 26;
    }

    /** DEDUCT_83: ratePercent < 10.36. */
    boolean rule83RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("10.36")) < 0;
    }

    /** DEDUCT_84: priority > 10. */
    boolean rule84Priority(Deduction deduction) {
        return deduction.getPriority() > 10;
    }

    /** DEDUCT_85: amount >= 250. */
    boolean rule85Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DEDUCT_86: limitAmount < 2500. */
    boolean rule86LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DEDUCT_87: score > 40. */
    boolean rule87Score(Deduction deduction) {
        return deduction.getScore() > 40;
    }

    /** DEDUCT_88: feeAmount < 10000. */
    boolean rule88FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DEDUCT_89: term >= 31. */
    boolean rule89Term(Deduction deduction) {
        return deduction.getTerm() >= 31;
    }

    /** DEDUCT_90: attempts >= 34. */
    boolean rule90Attempts(Deduction deduction) {
        return deduction.getAttempts() >= 34;
    }

    /** DEDUCT_91: ratePercent > 7.23. */
    boolean rule91RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("7.23")) > 0;
    }

    /** DEDUCT_92: priority >= 25. */
    boolean rule92Priority(Deduction deduction) {
        return deduction.getPriority() >= 25;
    }

    /** DEDUCT_93: amount >= 5000. */
    boolean rule93Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DEDUCT_94: limitAmount < 25000. */
    boolean rule94LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DEDUCT_95: score >= 17. */
    boolean rule95Score(Deduction deduction) {
        return deduction.getScore() >= 17;
    }

    /** DEDUCT_96: feeAmount >= 25000. */
    boolean rule96FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DEDUCT_97: term >= 15. */
    boolean rule97Term(Deduction deduction) {
        return deduction.getTerm() >= 15;
    }

    /** DEDUCT_98: attempts >= 18. */
    boolean rule98Attempts(Deduction deduction) {
        return deduction.getAttempts() >= 18;
    }
}

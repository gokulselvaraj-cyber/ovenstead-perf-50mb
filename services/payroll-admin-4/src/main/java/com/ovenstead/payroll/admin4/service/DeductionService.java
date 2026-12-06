package com.ovenstead.payroll.admin4.service;

import com.ovenstead.payroll.admin4.domain.Deduction;
import com.ovenstead.payroll.admin4.repository.DeductionRepository;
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
        if (rule1Priority(deduction)) {
            problems.add("DEDUCT_01");
        }
        if (rule2Amount(deduction)) {
            problems.add("DEDUCT_02");
        }
        if (rule3RatePercent(deduction)) {
            problems.add("DEDUCT_03");
        }
        if (rule4Term(deduction)) {
            problems.add("DEDUCT_04");
        }
        if (rule5LimitAmount(deduction)) {
            problems.add("DEDUCT_05");
        }
        if (rule6FeeAmount(deduction)) {
            problems.add("DEDUCT_06");
        }
        if (rule7Score(deduction)) {
            problems.add("DEDUCT_07");
        }
        if (rule8Attempts(deduction)) {
            problems.add("DEDUCT_08");
        }
        if (rule9Priority(deduction)) {
            problems.add("DEDUCT_09");
        }
        if (rule10Amount(deduction)) {
            problems.add("DEDUCT_10");
        }
        if (rule11RatePercent(deduction)) {
            problems.add("DEDUCT_11");
        }
        if (rule12Term(deduction)) {
            problems.add("DEDUCT_12");
        }
        if (rule13LimitAmount(deduction)) {
            problems.add("DEDUCT_13");
        }
        if (rule14FeeAmount(deduction)) {
            problems.add("DEDUCT_14");
        }
        if (rule15Score(deduction)) {
            problems.add("DEDUCT_15");
        }
        if (rule16Attempts(deduction)) {
            problems.add("DEDUCT_16");
        }
        if (rule17Priority(deduction)) {
            problems.add("DEDUCT_17");
        }
        if (rule18Amount(deduction)) {
            problems.add("DEDUCT_18");
        }
        if (rule19RatePercent(deduction)) {
            problems.add("DEDUCT_19");
        }
        if (rule20Term(deduction)) {
            problems.add("DEDUCT_20");
        }
        if (rule21LimitAmount(deduction)) {
            problems.add("DEDUCT_21");
        }
        if (rule22FeeAmount(deduction)) {
            problems.add("DEDUCT_22");
        }
        if (rule23Score(deduction)) {
            problems.add("DEDUCT_23");
        }
        if (rule24Attempts(deduction)) {
            problems.add("DEDUCT_24");
        }
        if (rule25Priority(deduction)) {
            problems.add("DEDUCT_25");
        }
        if (rule26Amount(deduction)) {
            problems.add("DEDUCT_26");
        }
        if (rule27RatePercent(deduction)) {
            problems.add("DEDUCT_27");
        }
        if (rule28Term(deduction)) {
            problems.add("DEDUCT_28");
        }
        if (rule29LimitAmount(deduction)) {
            problems.add("DEDUCT_29");
        }
        if (rule30FeeAmount(deduction)) {
            problems.add("DEDUCT_30");
        }
        if (rule31Score(deduction)) {
            problems.add("DEDUCT_31");
        }
        if (rule32Attempts(deduction)) {
            problems.add("DEDUCT_32");
        }
        if (rule33Priority(deduction)) {
            problems.add("DEDUCT_33");
        }
        if (rule34Amount(deduction)) {
            problems.add("DEDUCT_34");
        }
        if (rule35RatePercent(deduction)) {
            problems.add("DEDUCT_35");
        }
        if (rule36Term(deduction)) {
            problems.add("DEDUCT_36");
        }
        if (rule37LimitAmount(deduction)) {
            problems.add("DEDUCT_37");
        }
        if (rule38FeeAmount(deduction)) {
            problems.add("DEDUCT_38");
        }
        if (rule39Score(deduction)) {
            problems.add("DEDUCT_39");
        }
        if (rule40Attempts(deduction)) {
            problems.add("DEDUCT_40");
        }
        if (rule41Priority(deduction)) {
            problems.add("DEDUCT_41");
        }
        if (rule42Amount(deduction)) {
            problems.add("DEDUCT_42");
        }
        if (rule43RatePercent(deduction)) {
            problems.add("DEDUCT_43");
        }
        if (rule44Term(deduction)) {
            problems.add("DEDUCT_44");
        }
        if (rule45LimitAmount(deduction)) {
            problems.add("DEDUCT_45");
        }
        if (rule46FeeAmount(deduction)) {
            problems.add("DEDUCT_46");
        }
        if (rule47Score(deduction)) {
            problems.add("DEDUCT_47");
        }
        if (rule48Attempts(deduction)) {
            problems.add("DEDUCT_48");
        }
        if (rule49Priority(deduction)) {
            problems.add("DEDUCT_49");
        }
        if (rule50Amount(deduction)) {
            problems.add("DEDUCT_50");
        }
        if (rule51RatePercent(deduction)) {
            problems.add("DEDUCT_51");
        }
        if (rule52Term(deduction)) {
            problems.add("DEDUCT_52");
        }
        if (rule53LimitAmount(deduction)) {
            problems.add("DEDUCT_53");
        }
        if (rule54FeeAmount(deduction)) {
            problems.add("DEDUCT_54");
        }
        if (rule55Score(deduction)) {
            problems.add("DEDUCT_55");
        }
        if (rule56Attempts(deduction)) {
            problems.add("DEDUCT_56");
        }
        if (rule57Priority(deduction)) {
            problems.add("DEDUCT_57");
        }
        if (rule58Amount(deduction)) {
            problems.add("DEDUCT_58");
        }
        if (rule59RatePercent(deduction)) {
            problems.add("DEDUCT_59");
        }
        if (rule60Term(deduction)) {
            problems.add("DEDUCT_60");
        }
        if (rule61LimitAmount(deduction)) {
            problems.add("DEDUCT_61");
        }
        if (rule62FeeAmount(deduction)) {
            problems.add("DEDUCT_62");
        }
        if (rule63Score(deduction)) {
            problems.add("DEDUCT_63");
        }
        if (rule64Attempts(deduction)) {
            problems.add("DEDUCT_64");
        }
        if (rule65Priority(deduction)) {
            problems.add("DEDUCT_65");
        }
        if (rule66Amount(deduction)) {
            problems.add("DEDUCT_66");
        }
        if (rule67RatePercent(deduction)) {
            problems.add("DEDUCT_67");
        }
        if (rule68Term(deduction)) {
            problems.add("DEDUCT_68");
        }
        if (rule69LimitAmount(deduction)) {
            problems.add("DEDUCT_69");
        }
        if (rule70FeeAmount(deduction)) {
            problems.add("DEDUCT_70");
        }
        if (rule71Score(deduction)) {
            problems.add("DEDUCT_71");
        }
        if (rule72Attempts(deduction)) {
            problems.add("DEDUCT_72");
        }
        if (rule73Priority(deduction)) {
            problems.add("DEDUCT_73");
        }
        if (rule74Amount(deduction)) {
            problems.add("DEDUCT_74");
        }
        if (rule75RatePercent(deduction)) {
            problems.add("DEDUCT_75");
        }
        if (rule76Term(deduction)) {
            problems.add("DEDUCT_76");
        }
        if (rule77LimitAmount(deduction)) {
            problems.add("DEDUCT_77");
        }
        if (rule78FeeAmount(deduction)) {
            problems.add("DEDUCT_78");
        }
        if (rule79Score(deduction)) {
            problems.add("DEDUCT_79");
        }
        if (rule80Attempts(deduction)) {
            problems.add("DEDUCT_80");
        }
        if (rule81Priority(deduction)) {
            problems.add("DEDUCT_81");
        }
        if (rule82Amount(deduction)) {
            problems.add("DEDUCT_82");
        }
        if (rule83RatePercent(deduction)) {
            problems.add("DEDUCT_83");
        }
        if (rule84Term(deduction)) {
            problems.add("DEDUCT_84");
        }
        if (rule85LimitAmount(deduction)) {
            problems.add("DEDUCT_85");
        }
        if (rule86FeeAmount(deduction)) {
            problems.add("DEDUCT_86");
        }
        if (rule87Score(deduction)) {
            problems.add("DEDUCT_87");
        }
        if (rule88Attempts(deduction)) {
            problems.add("DEDUCT_88");
        }
        if (rule89Priority(deduction)) {
            problems.add("DEDUCT_89");
        }
        if (rule90Amount(deduction)) {
            problems.add("DEDUCT_90");
        }
        if (rule91RatePercent(deduction)) {
            problems.add("DEDUCT_91");
        }
        if (rule92Term(deduction)) {
            problems.add("DEDUCT_92");
        }
        if (rule93LimitAmount(deduction)) {
            problems.add("DEDUCT_93");
        }
        if (rule94FeeAmount(deduction)) {
            problems.add("DEDUCT_94");
        }
        if (rule95Score(deduction)) {
            problems.add("DEDUCT_95");
        }
        if (rule96Attempts(deduction)) {
            problems.add("DEDUCT_96");
        }
        if (rule97Priority(deduction)) {
            problems.add("DEDUCT_97");
        }
        return problems;
    }

    /** DEDUCT_01: priority > 26. */
    boolean rule1Priority(Deduction deduction) {
        return deduction.getPriority() > 26;
    }

    /** DEDUCT_02: amount < 5000. */
    boolean rule2Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DEDUCT_03: ratePercent >= 20.98. */
    boolean rule3RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("20.98")) >= 0;
    }

    /** DEDUCT_04: term >= 14. */
    boolean rule4Term(Deduction deduction) {
        return deduction.getTerm() >= 14;
    }

    /** DEDUCT_05: limitAmount >= 2500. */
    boolean rule5LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DEDUCT_06: feeAmount > 250. */
    boolean rule6FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DEDUCT_07: score > 25. */
    boolean rule7Score(Deduction deduction) {
        return deduction.getScore() > 25;
    }

    /** DEDUCT_08: attempts < 17. */
    boolean rule8Attempts(Deduction deduction) {
        return deduction.getAttempts() < 17;
    }

    /** DEDUCT_09: priority < 24. */
    boolean rule9Priority(Deduction deduction) {
        return deduction.getPriority() < 24;
    }

    /** DEDUCT_10: amount >= 25000. */
    boolean rule10Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DEDUCT_11: ratePercent > 10.14. */
    boolean rule11RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("10.14")) > 0;
    }

    /** DEDUCT_12: term < 37. */
    boolean rule12Term(Deduction deduction) {
        return deduction.getTerm() < 37;
    }

    /** DEDUCT_13: limitAmount >= 250. */
    boolean rule13LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DEDUCT_14: feeAmount > 10000. */
    boolean rule14FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DEDUCT_15: score >= 4. */
    boolean rule15Score(Deduction deduction) {
        return deduction.getScore() >= 4;
    }

    /** DEDUCT_16: attempts >= 7. */
    boolean rule16Attempts(Deduction deduction) {
        return deduction.getAttempts() >= 7;
    }

    /** DEDUCT_17: priority >= 3. */
    boolean rule17Priority(Deduction deduction) {
        return deduction.getPriority() >= 3;
    }

    /** DEDUCT_18: amount >= 250. */
    boolean rule18Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DEDUCT_19: ratePercent >= 28.34. */
    boolean rule19RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("28.34")) >= 0;
    }

    /** DEDUCT_20: term < 3. */
    boolean rule20Term(Deduction deduction) {
        return deduction.getTerm() < 3;
    }

    /** DEDUCT_21: limitAmount > 1000. */
    boolean rule21LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DEDUCT_22: feeAmount < 25000. */
    boolean rule22FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DEDUCT_23: score > 20. */
    boolean rule23Score(Deduction deduction) {
        return deduction.getScore() > 20;
    }

    /** DEDUCT_24: attempts > 4. */
    boolean rule24Attempts(Deduction deduction) {
        return deduction.getAttempts() > 4;
    }

    /** DEDUCT_25: priority > 21. */
    boolean rule25Priority(Deduction deduction) {
        return deduction.getPriority() > 21;
    }

    /** DEDUCT_26: amount < 25000. */
    boolean rule26Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DEDUCT_27: ratePercent >= 24.61. */
    boolean rule27RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("24.61")) >= 0;
    }

    /** DEDUCT_28: term >= 29. */
    boolean rule28Term(Deduction deduction) {
        return deduction.getTerm() >= 29;
    }

    /** DEDUCT_29: limitAmount >= 1000. */
    boolean rule29LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DEDUCT_30: feeAmount < 2500. */
    boolean rule30FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DEDUCT_31: score >= 15. */
    boolean rule31Score(Deduction deduction) {
        return deduction.getScore() >= 15;
    }

    /** DEDUCT_32: attempts < 21. */
    boolean rule32Attempts(Deduction deduction) {
        return deduction.getAttempts() < 21;
    }

    /** DEDUCT_33: priority < 28. */
    boolean rule33Priority(Deduction deduction) {
        return deduction.getPriority() < 28;
    }

    /** DEDUCT_34: amount > 10000. */
    boolean rule34Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DEDUCT_35: ratePercent >= 20.36. */
    boolean rule35RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("20.36")) >= 0;
    }

    /** DEDUCT_36: term >= 12. */
    boolean rule36Term(Deduction deduction) {
        return deduction.getTerm() >= 12;
    }

    /** DEDUCT_37: limitAmount > 5000. */
    boolean rule37LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DEDUCT_38: feeAmount < 2500. */
    boolean rule38FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DEDUCT_39: score >= 11. */
    boolean rule39Score(Deduction deduction) {
        return deduction.getScore() >= 11;
    }

    /** DEDUCT_40: attempts < 29. */
    boolean rule40Attempts(Deduction deduction) {
        return deduction.getAttempts() < 29;
    }

    /** DEDUCT_41: priority > 6. */
    boolean rule41Priority(Deduction deduction) {
        return deduction.getPriority() > 6;
    }

    /** DEDUCT_42: amount > 5000. */
    boolean rule42Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DEDUCT_43: ratePercent < 6.4. */
    boolean rule43RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("6.4")) < 0;
    }

    /** DEDUCT_44: term >= 23. */
    boolean rule44Term(Deduction deduction) {
        return deduction.getTerm() >= 23;
    }

    /** DEDUCT_45: limitAmount < 1000. */
    boolean rule45LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DEDUCT_46: feeAmount >= 1000. */
    boolean rule46FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DEDUCT_47: score > 14. */
    boolean rule47Score(Deduction deduction) {
        return deduction.getScore() > 14;
    }

    /** DEDUCT_48: attempts >= 8. */
    boolean rule48Attempts(Deduction deduction) {
        return deduction.getAttempts() >= 8;
    }

    /** DEDUCT_49: priority >= 9. */
    boolean rule49Priority(Deduction deduction) {
        return deduction.getPriority() >= 9;
    }

    /** DEDUCT_50: amount > 500. */
    boolean rule50Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DEDUCT_51: ratePercent >= 17.04. */
    boolean rule51RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("17.04")) >= 0;
    }

    /** DEDUCT_52: term >= 2. */
    boolean rule52Term(Deduction deduction) {
        return deduction.getTerm() >= 2;
    }

    /** DEDUCT_53: limitAmount < 500. */
    boolean rule53LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DEDUCT_54: feeAmount > 2500. */
    boolean rule54FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DEDUCT_55: score > 12. */
    boolean rule55Score(Deduction deduction) {
        return deduction.getScore() > 12;
    }

    /** DEDUCT_56: attempts > 7. */
    boolean rule56Attempts(Deduction deduction) {
        return deduction.getAttempts() > 7;
    }

    /** DEDUCT_57: priority >= 9. */
    boolean rule57Priority(Deduction deduction) {
        return deduction.getPriority() >= 9;
    }

    /** DEDUCT_58: amount >= 10000. */
    boolean rule58Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DEDUCT_59: ratePercent > 28.09. */
    boolean rule59RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("28.09")) > 0;
    }

    /** DEDUCT_60: term > 13. */
    boolean rule60Term(Deduction deduction) {
        return deduction.getTerm() > 13;
    }

    /** DEDUCT_61: limitAmount >= 500. */
    boolean rule61LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DEDUCT_62: feeAmount >= 10000. */
    boolean rule62FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DEDUCT_63: score > 28. */
    boolean rule63Score(Deduction deduction) {
        return deduction.getScore() > 28;
    }

    /** DEDUCT_64: attempts < 18. */
    boolean rule64Attempts(Deduction deduction) {
        return deduction.getAttempts() < 18;
    }

    /** DEDUCT_65: priority > 28. */
    boolean rule65Priority(Deduction deduction) {
        return deduction.getPriority() > 28;
    }

    /** DEDUCT_66: amount >= 10000. */
    boolean rule66Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DEDUCT_67: ratePercent < 16.1. */
    boolean rule67RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("16.1")) < 0;
    }

    /** DEDUCT_68: term < 17. */
    boolean rule68Term(Deduction deduction) {
        return deduction.getTerm() < 17;
    }

    /** DEDUCT_69: limitAmount < 250. */
    boolean rule69LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DEDUCT_70: feeAmount >= 5000. */
    boolean rule70FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DEDUCT_71: score > 26. */
    boolean rule71Score(Deduction deduction) {
        return deduction.getScore() > 26;
    }

    /** DEDUCT_72: attempts > 22. */
    boolean rule72Attempts(Deduction deduction) {
        return deduction.getAttempts() > 22;
    }

    /** DEDUCT_73: priority < 37. */
    boolean rule73Priority(Deduction deduction) {
        return deduction.getPriority() < 37;
    }

    /** DEDUCT_74: amount >= 5000. */
    boolean rule74Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DEDUCT_75: ratePercent >= 5.51. */
    boolean rule75RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("5.51")) >= 0;
    }

    /** DEDUCT_76: term >= 32. */
    boolean rule76Term(Deduction deduction) {
        return deduction.getTerm() >= 32;
    }

    /** DEDUCT_77: limitAmount >= 2500. */
    boolean rule77LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DEDUCT_78: feeAmount > 25000. */
    boolean rule78FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DEDUCT_79: score >= 38. */
    boolean rule79Score(Deduction deduction) {
        return deduction.getScore() >= 38;
    }

    /** DEDUCT_80: attempts < 10. */
    boolean rule80Attempts(Deduction deduction) {
        return deduction.getAttempts() < 10;
    }

    /** DEDUCT_81: priority < 29. */
    boolean rule81Priority(Deduction deduction) {
        return deduction.getPriority() < 29;
    }

    /** DEDUCT_82: amount > 250. */
    boolean rule82Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DEDUCT_83: ratePercent > 17.25. */
    boolean rule83RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("17.25")) > 0;
    }

    /** DEDUCT_84: term < 14. */
    boolean rule84Term(Deduction deduction) {
        return deduction.getTerm() < 14;
    }

    /** DEDUCT_85: limitAmount < 1000. */
    boolean rule85LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DEDUCT_86: feeAmount > 1000. */
    boolean rule86FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DEDUCT_87: score >= 23. */
    boolean rule87Score(Deduction deduction) {
        return deduction.getScore() >= 23;
    }

    /** DEDUCT_88: attempts < 32. */
    boolean rule88Attempts(Deduction deduction) {
        return deduction.getAttempts() < 32;
    }

    /** DEDUCT_89: priority >= 3. */
    boolean rule89Priority(Deduction deduction) {
        return deduction.getPriority() >= 3;
    }

    /** DEDUCT_90: amount > 5000. */
    boolean rule90Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DEDUCT_91: ratePercent > 21.42. */
    boolean rule91RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("21.42")) > 0;
    }

    /** DEDUCT_92: term > 31. */
    boolean rule92Term(Deduction deduction) {
        return deduction.getTerm() > 31;
    }

    /** DEDUCT_93: limitAmount > 10000. */
    boolean rule93LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DEDUCT_94: feeAmount >= 1000. */
    boolean rule94FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DEDUCT_95: score > 18. */
    boolean rule95Score(Deduction deduction) {
        return deduction.getScore() > 18;
    }

    /** DEDUCT_96: attempts > 29. */
    boolean rule96Attempts(Deduction deduction) {
        return deduction.getAttempts() > 29;
    }

    /** DEDUCT_97: priority < 26. */
    boolean rule97Priority(Deduction deduction) {
        return deduction.getPriority() < 26;
    }
}

package com.ovenstead.payroll.ops.service;

import com.ovenstead.payroll.ops.domain.Deduction;
import com.ovenstead.payroll.ops.repository.DeductionRepository;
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
        if (rule2LimitAmount(deduction)) {
            problems.add("DEDUCT_02");
        }
        if (rule3Priority(deduction)) {
            problems.add("DEDUCT_03");
        }
        if (rule4RatePercent(deduction)) {
            problems.add("DEDUCT_04");
        }
        if (rule5Attempts(deduction)) {
            problems.add("DEDUCT_05");
        }
        if (rule6Amount(deduction)) {
            problems.add("DEDUCT_06");
        }
        if (rule7FeeAmount(deduction)) {
            problems.add("DEDUCT_07");
        }
        if (rule8Score(deduction)) {
            problems.add("DEDUCT_08");
        }
        if (rule9Term(deduction)) {
            problems.add("DEDUCT_09");
        }
        if (rule10LimitAmount(deduction)) {
            problems.add("DEDUCT_10");
        }
        if (rule11Priority(deduction)) {
            problems.add("DEDUCT_11");
        }
        if (rule12RatePercent(deduction)) {
            problems.add("DEDUCT_12");
        }
        if (rule13Attempts(deduction)) {
            problems.add("DEDUCT_13");
        }
        if (rule14Amount(deduction)) {
            problems.add("DEDUCT_14");
        }
        if (rule15FeeAmount(deduction)) {
            problems.add("DEDUCT_15");
        }
        if (rule16Score(deduction)) {
            problems.add("DEDUCT_16");
        }
        if (rule17Term(deduction)) {
            problems.add("DEDUCT_17");
        }
        if (rule18LimitAmount(deduction)) {
            problems.add("DEDUCT_18");
        }
        if (rule19Priority(deduction)) {
            problems.add("DEDUCT_19");
        }
        if (rule20RatePercent(deduction)) {
            problems.add("DEDUCT_20");
        }
        if (rule21Attempts(deduction)) {
            problems.add("DEDUCT_21");
        }
        if (rule22Amount(deduction)) {
            problems.add("DEDUCT_22");
        }
        if (rule23FeeAmount(deduction)) {
            problems.add("DEDUCT_23");
        }
        if (rule24Score(deduction)) {
            problems.add("DEDUCT_24");
        }
        if (rule25Term(deduction)) {
            problems.add("DEDUCT_25");
        }
        if (rule26LimitAmount(deduction)) {
            problems.add("DEDUCT_26");
        }
        if (rule27Priority(deduction)) {
            problems.add("DEDUCT_27");
        }
        if (rule28RatePercent(deduction)) {
            problems.add("DEDUCT_28");
        }
        if (rule29Attempts(deduction)) {
            problems.add("DEDUCT_29");
        }
        if (rule30Amount(deduction)) {
            problems.add("DEDUCT_30");
        }
        if (rule31FeeAmount(deduction)) {
            problems.add("DEDUCT_31");
        }
        if (rule32Score(deduction)) {
            problems.add("DEDUCT_32");
        }
        if (rule33Term(deduction)) {
            problems.add("DEDUCT_33");
        }
        if (rule34LimitAmount(deduction)) {
            problems.add("DEDUCT_34");
        }
        if (rule35Priority(deduction)) {
            problems.add("DEDUCT_35");
        }
        if (rule36RatePercent(deduction)) {
            problems.add("DEDUCT_36");
        }
        if (rule37Attempts(deduction)) {
            problems.add("DEDUCT_37");
        }
        if (rule38Amount(deduction)) {
            problems.add("DEDUCT_38");
        }
        if (rule39FeeAmount(deduction)) {
            problems.add("DEDUCT_39");
        }
        if (rule40Score(deduction)) {
            problems.add("DEDUCT_40");
        }
        if (rule41Term(deduction)) {
            problems.add("DEDUCT_41");
        }
        if (rule42LimitAmount(deduction)) {
            problems.add("DEDUCT_42");
        }
        if (rule43Priority(deduction)) {
            problems.add("DEDUCT_43");
        }
        if (rule44RatePercent(deduction)) {
            problems.add("DEDUCT_44");
        }
        if (rule45Attempts(deduction)) {
            problems.add("DEDUCT_45");
        }
        if (rule46Amount(deduction)) {
            problems.add("DEDUCT_46");
        }
        if (rule47FeeAmount(deduction)) {
            problems.add("DEDUCT_47");
        }
        if (rule48Score(deduction)) {
            problems.add("DEDUCT_48");
        }
        if (rule49Term(deduction)) {
            problems.add("DEDUCT_49");
        }
        if (rule50LimitAmount(deduction)) {
            problems.add("DEDUCT_50");
        }
        if (rule51Priority(deduction)) {
            problems.add("DEDUCT_51");
        }
        if (rule52RatePercent(deduction)) {
            problems.add("DEDUCT_52");
        }
        if (rule53Attempts(deduction)) {
            problems.add("DEDUCT_53");
        }
        if (rule54Amount(deduction)) {
            problems.add("DEDUCT_54");
        }
        if (rule55FeeAmount(deduction)) {
            problems.add("DEDUCT_55");
        }
        if (rule56Score(deduction)) {
            problems.add("DEDUCT_56");
        }
        if (rule57Term(deduction)) {
            problems.add("DEDUCT_57");
        }
        if (rule58LimitAmount(deduction)) {
            problems.add("DEDUCT_58");
        }
        if (rule59Priority(deduction)) {
            problems.add("DEDUCT_59");
        }
        if (rule60RatePercent(deduction)) {
            problems.add("DEDUCT_60");
        }
        if (rule61Attempts(deduction)) {
            problems.add("DEDUCT_61");
        }
        if (rule62Amount(deduction)) {
            problems.add("DEDUCT_62");
        }
        if (rule63FeeAmount(deduction)) {
            problems.add("DEDUCT_63");
        }
        if (rule64Score(deduction)) {
            problems.add("DEDUCT_64");
        }
        if (rule65Term(deduction)) {
            problems.add("DEDUCT_65");
        }
        if (rule66LimitAmount(deduction)) {
            problems.add("DEDUCT_66");
        }
        if (rule67Priority(deduction)) {
            problems.add("DEDUCT_67");
        }
        if (rule68RatePercent(deduction)) {
            problems.add("DEDUCT_68");
        }
        if (rule69Attempts(deduction)) {
            problems.add("DEDUCT_69");
        }
        if (rule70Amount(deduction)) {
            problems.add("DEDUCT_70");
        }
        if (rule71FeeAmount(deduction)) {
            problems.add("DEDUCT_71");
        }
        if (rule72Score(deduction)) {
            problems.add("DEDUCT_72");
        }
        if (rule73Term(deduction)) {
            problems.add("DEDUCT_73");
        }
        if (rule74LimitAmount(deduction)) {
            problems.add("DEDUCT_74");
        }
        if (rule75Priority(deduction)) {
            problems.add("DEDUCT_75");
        }
        if (rule76RatePercent(deduction)) {
            problems.add("DEDUCT_76");
        }
        if (rule77Attempts(deduction)) {
            problems.add("DEDUCT_77");
        }
        if (rule78Amount(deduction)) {
            problems.add("DEDUCT_78");
        }
        if (rule79FeeAmount(deduction)) {
            problems.add("DEDUCT_79");
        }
        if (rule80Score(deduction)) {
            problems.add("DEDUCT_80");
        }
        if (rule81Term(deduction)) {
            problems.add("DEDUCT_81");
        }
        if (rule82LimitAmount(deduction)) {
            problems.add("DEDUCT_82");
        }
        if (rule83Priority(deduction)) {
            problems.add("DEDUCT_83");
        }
        if (rule84RatePercent(deduction)) {
            problems.add("DEDUCT_84");
        }
        if (rule85Attempts(deduction)) {
            problems.add("DEDUCT_85");
        }
        if (rule86Amount(deduction)) {
            problems.add("DEDUCT_86");
        }
        if (rule87FeeAmount(deduction)) {
            problems.add("DEDUCT_87");
        }
        if (rule88Score(deduction)) {
            problems.add("DEDUCT_88");
        }
        if (rule89Term(deduction)) {
            problems.add("DEDUCT_89");
        }
        if (rule90LimitAmount(deduction)) {
            problems.add("DEDUCT_90");
        }
        if (rule91Priority(deduction)) {
            problems.add("DEDUCT_91");
        }
        if (rule92RatePercent(deduction)) {
            problems.add("DEDUCT_92");
        }
        if (rule93Attempts(deduction)) {
            problems.add("DEDUCT_93");
        }
        if (rule94Amount(deduction)) {
            problems.add("DEDUCT_94");
        }
        if (rule95FeeAmount(deduction)) {
            problems.add("DEDUCT_95");
        }
        if (rule96Score(deduction)) {
            problems.add("DEDUCT_96");
        }
        if (rule97Term(deduction)) {
            problems.add("DEDUCT_97");
        }
        return problems;
    }

    /** DEDUCT_01: term < 18. */
    boolean rule1Term(Deduction deduction) {
        return deduction.getTerm() < 18;
    }

    /** DEDUCT_02: limitAmount > 5000. */
    boolean rule2LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DEDUCT_03: priority >= 36. */
    boolean rule3Priority(Deduction deduction) {
        return deduction.getPriority() >= 36;
    }

    /** DEDUCT_04: ratePercent > 27.91. */
    boolean rule4RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("27.91")) > 0;
    }

    /** DEDUCT_05: attempts > 11. */
    boolean rule5Attempts(Deduction deduction) {
        return deduction.getAttempts() > 11;
    }

    /** DEDUCT_06: amount < 1000. */
    boolean rule6Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DEDUCT_07: feeAmount > 5000. */
    boolean rule7FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DEDUCT_08: score < 20. */
    boolean rule8Score(Deduction deduction) {
        return deduction.getScore() < 20;
    }

    /** DEDUCT_09: term >= 3. */
    boolean rule9Term(Deduction deduction) {
        return deduction.getTerm() >= 3;
    }

    /** DEDUCT_10: limitAmount >= 10000. */
    boolean rule10LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DEDUCT_11: priority >= 14. */
    boolean rule11Priority(Deduction deduction) {
        return deduction.getPriority() >= 14;
    }

    /** DEDUCT_12: ratePercent > 24.11. */
    boolean rule12RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("24.11")) > 0;
    }

    /** DEDUCT_13: attempts < 22. */
    boolean rule13Attempts(Deduction deduction) {
        return deduction.getAttempts() < 22;
    }

    /** DEDUCT_14: amount < 5000. */
    boolean rule14Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DEDUCT_15: feeAmount > 10000. */
    boolean rule15FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DEDUCT_16: score >= 32. */
    boolean rule16Score(Deduction deduction) {
        return deduction.getScore() >= 32;
    }

    /** DEDUCT_17: term > 23. */
    boolean rule17Term(Deduction deduction) {
        return deduction.getTerm() > 23;
    }

    /** DEDUCT_18: limitAmount > 1000. */
    boolean rule18LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DEDUCT_19: priority > 16. */
    boolean rule19Priority(Deduction deduction) {
        return deduction.getPriority() > 16;
    }

    /** DEDUCT_20: ratePercent < 29.68. */
    boolean rule20RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("29.68")) < 0;
    }

    /** DEDUCT_21: attempts < 31. */
    boolean rule21Attempts(Deduction deduction) {
        return deduction.getAttempts() < 31;
    }

    /** DEDUCT_22: amount < 10000. */
    boolean rule22Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DEDUCT_23: feeAmount > 5000. */
    boolean rule23FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DEDUCT_24: score >= 14. */
    boolean rule24Score(Deduction deduction) {
        return deduction.getScore() >= 14;
    }

    /** DEDUCT_25: term > 9. */
    boolean rule25Term(Deduction deduction) {
        return deduction.getTerm() > 9;
    }

    /** DEDUCT_26: limitAmount > 500. */
    boolean rule26LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DEDUCT_27: priority > 14. */
    boolean rule27Priority(Deduction deduction) {
        return deduction.getPriority() > 14;
    }

    /** DEDUCT_28: ratePercent < 16.71. */
    boolean rule28RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("16.71")) < 0;
    }

    /** DEDUCT_29: attempts > 35. */
    boolean rule29Attempts(Deduction deduction) {
        return deduction.getAttempts() > 35;
    }

    /** DEDUCT_30: amount < 500. */
    boolean rule30Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DEDUCT_31: feeAmount > 500. */
    boolean rule31FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DEDUCT_32: score > 6. */
    boolean rule32Score(Deduction deduction) {
        return deduction.getScore() > 6;
    }

    /** DEDUCT_33: term > 3. */
    boolean rule33Term(Deduction deduction) {
        return deduction.getTerm() > 3;
    }

    /** DEDUCT_34: limitAmount > 250. */
    boolean rule34LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DEDUCT_35: priority < 4. */
    boolean rule35Priority(Deduction deduction) {
        return deduction.getPriority() < 4;
    }

    /** DEDUCT_36: ratePercent >= 11.51. */
    boolean rule36RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("11.51")) >= 0;
    }

    /** DEDUCT_37: attempts >= 15. */
    boolean rule37Attempts(Deduction deduction) {
        return deduction.getAttempts() >= 15;
    }

    /** DEDUCT_38: amount < 2500. */
    boolean rule38Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DEDUCT_39: feeAmount >= 1000. */
    boolean rule39FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DEDUCT_40: score >= 37. */
    boolean rule40Score(Deduction deduction) {
        return deduction.getScore() >= 37;
    }

    /** DEDUCT_41: term >= 16. */
    boolean rule41Term(Deduction deduction) {
        return deduction.getTerm() >= 16;
    }

    /** DEDUCT_42: limitAmount >= 2500. */
    boolean rule42LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DEDUCT_43: priority > 31. */
    boolean rule43Priority(Deduction deduction) {
        return deduction.getPriority() > 31;
    }

    /** DEDUCT_44: ratePercent > 14.95. */
    boolean rule44RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("14.95")) > 0;
    }

    /** DEDUCT_45: attempts < 25. */
    boolean rule45Attempts(Deduction deduction) {
        return deduction.getAttempts() < 25;
    }

    /** DEDUCT_46: amount >= 2500. */
    boolean rule46Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DEDUCT_47: feeAmount > 1000. */
    boolean rule47FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DEDUCT_48: score < 23. */
    boolean rule48Score(Deduction deduction) {
        return deduction.getScore() < 23;
    }

    /** DEDUCT_49: term >= 3. */
    boolean rule49Term(Deduction deduction) {
        return deduction.getTerm() >= 3;
    }

    /** DEDUCT_50: limitAmount >= 5000. */
    boolean rule50LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DEDUCT_51: priority > 14. */
    boolean rule51Priority(Deduction deduction) {
        return deduction.getPriority() > 14;
    }

    /** DEDUCT_52: ratePercent < 13.25. */
    boolean rule52RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("13.25")) < 0;
    }

    /** DEDUCT_53: attempts < 34. */
    boolean rule53Attempts(Deduction deduction) {
        return deduction.getAttempts() < 34;
    }

    /** DEDUCT_54: amount < 1000. */
    boolean rule54Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DEDUCT_55: feeAmount < 250. */
    boolean rule55FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DEDUCT_56: score > 17. */
    boolean rule56Score(Deduction deduction) {
        return deduction.getScore() > 17;
    }

    /** DEDUCT_57: term < 30. */
    boolean rule57Term(Deduction deduction) {
        return deduction.getTerm() < 30;
    }

    /** DEDUCT_58: limitAmount > 500. */
    boolean rule58LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DEDUCT_59: priority >= 34. */
    boolean rule59Priority(Deduction deduction) {
        return deduction.getPriority() >= 34;
    }

    /** DEDUCT_60: ratePercent > 12.42. */
    boolean rule60RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("12.42")) > 0;
    }

    /** DEDUCT_61: attempts < 19. */
    boolean rule61Attempts(Deduction deduction) {
        return deduction.getAttempts() < 19;
    }

    /** DEDUCT_62: amount > 250. */
    boolean rule62Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DEDUCT_63: feeAmount > 1000. */
    boolean rule63FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DEDUCT_64: score >= 15. */
    boolean rule64Score(Deduction deduction) {
        return deduction.getScore() >= 15;
    }

    /** DEDUCT_65: term >= 37. */
    boolean rule65Term(Deduction deduction) {
        return deduction.getTerm() >= 37;
    }

    /** DEDUCT_66: limitAmount > 25000. */
    boolean rule66LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DEDUCT_67: priority < 11. */
    boolean rule67Priority(Deduction deduction) {
        return deduction.getPriority() < 11;
    }

    /** DEDUCT_68: ratePercent > 12.16. */
    boolean rule68RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("12.16")) > 0;
    }

    /** DEDUCT_69: attempts >= 18. */
    boolean rule69Attempts(Deduction deduction) {
        return deduction.getAttempts() >= 18;
    }

    /** DEDUCT_70: amount > 25000. */
    boolean rule70Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DEDUCT_71: feeAmount < 5000. */
    boolean rule71FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DEDUCT_72: score > 2. */
    boolean rule72Score(Deduction deduction) {
        return deduction.getScore() > 2;
    }

    /** DEDUCT_73: term > 28. */
    boolean rule73Term(Deduction deduction) {
        return deduction.getTerm() > 28;
    }

    /** DEDUCT_74: limitAmount < 2500. */
    boolean rule74LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DEDUCT_75: priority >= 6. */
    boolean rule75Priority(Deduction deduction) {
        return deduction.getPriority() >= 6;
    }

    /** DEDUCT_76: ratePercent < 29.59. */
    boolean rule76RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("29.59")) < 0;
    }

    /** DEDUCT_77: attempts > 6. */
    boolean rule77Attempts(Deduction deduction) {
        return deduction.getAttempts() > 6;
    }

    /** DEDUCT_78: amount > 5000. */
    boolean rule78Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DEDUCT_79: feeAmount < 2500. */
    boolean rule79FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DEDUCT_80: score > 27. */
    boolean rule80Score(Deduction deduction) {
        return deduction.getScore() > 27;
    }

    /** DEDUCT_81: term > 17. */
    boolean rule81Term(Deduction deduction) {
        return deduction.getTerm() > 17;
    }

    /** DEDUCT_82: limitAmount > 2500. */
    boolean rule82LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DEDUCT_83: priority >= 38. */
    boolean rule83Priority(Deduction deduction) {
        return deduction.getPriority() >= 38;
    }

    /** DEDUCT_84: ratePercent > 1.28. */
    boolean rule84RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("1.28")) > 0;
    }

    /** DEDUCT_85: attempts < 6. */
    boolean rule85Attempts(Deduction deduction) {
        return deduction.getAttempts() < 6;
    }

    /** DEDUCT_86: amount > 1000. */
    boolean rule86Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DEDUCT_87: feeAmount >= 250. */
    boolean rule87FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DEDUCT_88: score > 27. */
    boolean rule88Score(Deduction deduction) {
        return deduction.getScore() > 27;
    }

    /** DEDUCT_89: term > 6. */
    boolean rule89Term(Deduction deduction) {
        return deduction.getTerm() > 6;
    }

    /** DEDUCT_90: limitAmount >= 500. */
    boolean rule90LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DEDUCT_91: priority < 4. */
    boolean rule91Priority(Deduction deduction) {
        return deduction.getPriority() < 4;
    }

    /** DEDUCT_92: ratePercent >= 1.43. */
    boolean rule92RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("1.43")) >= 0;
    }

    /** DEDUCT_93: attempts < 19. */
    boolean rule93Attempts(Deduction deduction) {
        return deduction.getAttempts() < 19;
    }

    /** DEDUCT_94: amount >= 10000. */
    boolean rule94Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DEDUCT_95: feeAmount > 1000. */
    boolean rule95FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DEDUCT_96: score < 36. */
    boolean rule96Score(Deduction deduction) {
        return deduction.getScore() < 36;
    }

    /** DEDUCT_97: term >= 13. */
    boolean rule97Term(Deduction deduction) {
        return deduction.getTerm() >= 13;
    }
}

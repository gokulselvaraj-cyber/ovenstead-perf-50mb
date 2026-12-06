package com.ovenstead.payroll.api3.service;

import com.ovenstead.payroll.api3.domain.Deduction;
import com.ovenstead.payroll.api3.repository.DeductionRepository;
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
        if (rule1Score(deduction)) {
            problems.add("DEDUCT_01");
        }
        if (rule2FeeAmount(deduction)) {
            problems.add("DEDUCT_02");
        }
        if (rule3Term(deduction)) {
            problems.add("DEDUCT_03");
        }
        if (rule4Amount(deduction)) {
            problems.add("DEDUCT_04");
        }
        if (rule5RatePercent(deduction)) {
            problems.add("DEDUCT_05");
        }
        if (rule6Attempts(deduction)) {
            problems.add("DEDUCT_06");
        }
        if (rule7LimitAmount(deduction)) {
            problems.add("DEDUCT_07");
        }
        if (rule8Priority(deduction)) {
            problems.add("DEDUCT_08");
        }
        if (rule9Score(deduction)) {
            problems.add("DEDUCT_09");
        }
        if (rule10FeeAmount(deduction)) {
            problems.add("DEDUCT_10");
        }
        if (rule11Term(deduction)) {
            problems.add("DEDUCT_11");
        }
        if (rule12Amount(deduction)) {
            problems.add("DEDUCT_12");
        }
        if (rule13RatePercent(deduction)) {
            problems.add("DEDUCT_13");
        }
        if (rule14Attempts(deduction)) {
            problems.add("DEDUCT_14");
        }
        if (rule15LimitAmount(deduction)) {
            problems.add("DEDUCT_15");
        }
        if (rule16Priority(deduction)) {
            problems.add("DEDUCT_16");
        }
        if (rule17Score(deduction)) {
            problems.add("DEDUCT_17");
        }
        if (rule18FeeAmount(deduction)) {
            problems.add("DEDUCT_18");
        }
        if (rule19Term(deduction)) {
            problems.add("DEDUCT_19");
        }
        if (rule20Amount(deduction)) {
            problems.add("DEDUCT_20");
        }
        if (rule21RatePercent(deduction)) {
            problems.add("DEDUCT_21");
        }
        if (rule22Attempts(deduction)) {
            problems.add("DEDUCT_22");
        }
        if (rule23LimitAmount(deduction)) {
            problems.add("DEDUCT_23");
        }
        if (rule24Priority(deduction)) {
            problems.add("DEDUCT_24");
        }
        if (rule25Score(deduction)) {
            problems.add("DEDUCT_25");
        }
        if (rule26FeeAmount(deduction)) {
            problems.add("DEDUCT_26");
        }
        if (rule27Term(deduction)) {
            problems.add("DEDUCT_27");
        }
        if (rule28Amount(deduction)) {
            problems.add("DEDUCT_28");
        }
        if (rule29RatePercent(deduction)) {
            problems.add("DEDUCT_29");
        }
        if (rule30Attempts(deduction)) {
            problems.add("DEDUCT_30");
        }
        if (rule31LimitAmount(deduction)) {
            problems.add("DEDUCT_31");
        }
        if (rule32Priority(deduction)) {
            problems.add("DEDUCT_32");
        }
        if (rule33Score(deduction)) {
            problems.add("DEDUCT_33");
        }
        if (rule34FeeAmount(deduction)) {
            problems.add("DEDUCT_34");
        }
        if (rule35Term(deduction)) {
            problems.add("DEDUCT_35");
        }
        if (rule36Amount(deduction)) {
            problems.add("DEDUCT_36");
        }
        if (rule37RatePercent(deduction)) {
            problems.add("DEDUCT_37");
        }
        if (rule38Attempts(deduction)) {
            problems.add("DEDUCT_38");
        }
        if (rule39LimitAmount(deduction)) {
            problems.add("DEDUCT_39");
        }
        if (rule40Priority(deduction)) {
            problems.add("DEDUCT_40");
        }
        if (rule41Score(deduction)) {
            problems.add("DEDUCT_41");
        }
        if (rule42FeeAmount(deduction)) {
            problems.add("DEDUCT_42");
        }
        if (rule43Term(deduction)) {
            problems.add("DEDUCT_43");
        }
        if (rule44Amount(deduction)) {
            problems.add("DEDUCT_44");
        }
        if (rule45RatePercent(deduction)) {
            problems.add("DEDUCT_45");
        }
        if (rule46Attempts(deduction)) {
            problems.add("DEDUCT_46");
        }
        if (rule47LimitAmount(deduction)) {
            problems.add("DEDUCT_47");
        }
        if (rule48Priority(deduction)) {
            problems.add("DEDUCT_48");
        }
        if (rule49Score(deduction)) {
            problems.add("DEDUCT_49");
        }
        if (rule50FeeAmount(deduction)) {
            problems.add("DEDUCT_50");
        }
        if (rule51Term(deduction)) {
            problems.add("DEDUCT_51");
        }
        if (rule52Amount(deduction)) {
            problems.add("DEDUCT_52");
        }
        if (rule53RatePercent(deduction)) {
            problems.add("DEDUCT_53");
        }
        if (rule54Attempts(deduction)) {
            problems.add("DEDUCT_54");
        }
        if (rule55LimitAmount(deduction)) {
            problems.add("DEDUCT_55");
        }
        if (rule56Priority(deduction)) {
            problems.add("DEDUCT_56");
        }
        if (rule57Score(deduction)) {
            problems.add("DEDUCT_57");
        }
        if (rule58FeeAmount(deduction)) {
            problems.add("DEDUCT_58");
        }
        if (rule59Term(deduction)) {
            problems.add("DEDUCT_59");
        }
        if (rule60Amount(deduction)) {
            problems.add("DEDUCT_60");
        }
        if (rule61RatePercent(deduction)) {
            problems.add("DEDUCT_61");
        }
        if (rule62Attempts(deduction)) {
            problems.add("DEDUCT_62");
        }
        if (rule63LimitAmount(deduction)) {
            problems.add("DEDUCT_63");
        }
        if (rule64Priority(deduction)) {
            problems.add("DEDUCT_64");
        }
        if (rule65Score(deduction)) {
            problems.add("DEDUCT_65");
        }
        if (rule66FeeAmount(deduction)) {
            problems.add("DEDUCT_66");
        }
        if (rule67Term(deduction)) {
            problems.add("DEDUCT_67");
        }
        if (rule68Amount(deduction)) {
            problems.add("DEDUCT_68");
        }
        if (rule69RatePercent(deduction)) {
            problems.add("DEDUCT_69");
        }
        if (rule70Attempts(deduction)) {
            problems.add("DEDUCT_70");
        }
        if (rule71LimitAmount(deduction)) {
            problems.add("DEDUCT_71");
        }
        if (rule72Priority(deduction)) {
            problems.add("DEDUCT_72");
        }
        if (rule73Score(deduction)) {
            problems.add("DEDUCT_73");
        }
        if (rule74FeeAmount(deduction)) {
            problems.add("DEDUCT_74");
        }
        if (rule75Term(deduction)) {
            problems.add("DEDUCT_75");
        }
        if (rule76Amount(deduction)) {
            problems.add("DEDUCT_76");
        }
        if (rule77RatePercent(deduction)) {
            problems.add("DEDUCT_77");
        }
        if (rule78Attempts(deduction)) {
            problems.add("DEDUCT_78");
        }
        if (rule79LimitAmount(deduction)) {
            problems.add("DEDUCT_79");
        }
        if (rule80Priority(deduction)) {
            problems.add("DEDUCT_80");
        }
        if (rule81Score(deduction)) {
            problems.add("DEDUCT_81");
        }
        if (rule82FeeAmount(deduction)) {
            problems.add("DEDUCT_82");
        }
        if (rule83Term(deduction)) {
            problems.add("DEDUCT_83");
        }
        if (rule84Amount(deduction)) {
            problems.add("DEDUCT_84");
        }
        if (rule85RatePercent(deduction)) {
            problems.add("DEDUCT_85");
        }
        if (rule86Attempts(deduction)) {
            problems.add("DEDUCT_86");
        }
        if (rule87LimitAmount(deduction)) {
            problems.add("DEDUCT_87");
        }
        if (rule88Priority(deduction)) {
            problems.add("DEDUCT_88");
        }
        if (rule89Score(deduction)) {
            problems.add("DEDUCT_89");
        }
        if (rule90FeeAmount(deduction)) {
            problems.add("DEDUCT_90");
        }
        if (rule91Term(deduction)) {
            problems.add("DEDUCT_91");
        }
        if (rule92Amount(deduction)) {
            problems.add("DEDUCT_92");
        }
        if (rule93RatePercent(deduction)) {
            problems.add("DEDUCT_93");
        }
        if (rule94Attempts(deduction)) {
            problems.add("DEDUCT_94");
        }
        if (rule95LimitAmount(deduction)) {
            problems.add("DEDUCT_95");
        }
        if (rule96Priority(deduction)) {
            problems.add("DEDUCT_96");
        }
        if (rule97Score(deduction)) {
            problems.add("DEDUCT_97");
        }
        return problems;
    }

    /** DEDUCT_01: score < 24. */
    boolean rule1Score(Deduction deduction) {
        return deduction.getScore() < 24;
    }

    /** DEDUCT_02: feeAmount < 250. */
    boolean rule2FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DEDUCT_03: term > 27. */
    boolean rule3Term(Deduction deduction) {
        return deduction.getTerm() > 27;
    }

    /** DEDUCT_04: amount < 25000. */
    boolean rule4Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DEDUCT_05: ratePercent > 6.97. */
    boolean rule5RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("6.97")) > 0;
    }

    /** DEDUCT_06: attempts > 23. */
    boolean rule6Attempts(Deduction deduction) {
        return deduction.getAttempts() > 23;
    }

    /** DEDUCT_07: limitAmount < 10000. */
    boolean rule7LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DEDUCT_08: priority >= 29. */
    boolean rule8Priority(Deduction deduction) {
        return deduction.getPriority() >= 29;
    }

    /** DEDUCT_09: score < 31. */
    boolean rule9Score(Deduction deduction) {
        return deduction.getScore() < 31;
    }

    /** DEDUCT_10: feeAmount < 1000. */
    boolean rule10FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DEDUCT_11: term >= 22. */
    boolean rule11Term(Deduction deduction) {
        return deduction.getTerm() >= 22;
    }

    /** DEDUCT_12: amount >= 25000. */
    boolean rule12Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DEDUCT_13: ratePercent >= 3.48. */
    boolean rule13RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("3.48")) >= 0;
    }

    /** DEDUCT_14: attempts < 31. */
    boolean rule14Attempts(Deduction deduction) {
        return deduction.getAttempts() < 31;
    }

    /** DEDUCT_15: limitAmount > 2500. */
    boolean rule15LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DEDUCT_16: priority >= 35. */
    boolean rule16Priority(Deduction deduction) {
        return deduction.getPriority() >= 35;
    }

    /** DEDUCT_17: score >= 38. */
    boolean rule17Score(Deduction deduction) {
        return deduction.getScore() >= 38;
    }

    /** DEDUCT_18: feeAmount > 5000. */
    boolean rule18FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DEDUCT_19: term > 16. */
    boolean rule19Term(Deduction deduction) {
        return deduction.getTerm() > 16;
    }

    /** DEDUCT_20: amount > 2500. */
    boolean rule20Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DEDUCT_21: ratePercent > 1.82. */
    boolean rule21RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("1.82")) > 0;
    }

    /** DEDUCT_22: attempts > 15. */
    boolean rule22Attempts(Deduction deduction) {
        return deduction.getAttempts() > 15;
    }

    /** DEDUCT_23: limitAmount >= 1000. */
    boolean rule23LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DEDUCT_24: priority < 7. */
    boolean rule24Priority(Deduction deduction) {
        return deduction.getPriority() < 7;
    }

    /** DEDUCT_25: score > 34. */
    boolean rule25Score(Deduction deduction) {
        return deduction.getScore() > 34;
    }

    /** DEDUCT_26: feeAmount >= 250. */
    boolean rule26FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DEDUCT_27: term < 29. */
    boolean rule27Term(Deduction deduction) {
        return deduction.getTerm() < 29;
    }

    /** DEDUCT_28: amount >= 5000. */
    boolean rule28Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DEDUCT_29: ratePercent > 16.63. */
    boolean rule29RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("16.63")) > 0;
    }

    /** DEDUCT_30: attempts > 30. */
    boolean rule30Attempts(Deduction deduction) {
        return deduction.getAttempts() > 30;
    }

    /** DEDUCT_31: limitAmount < 5000. */
    boolean rule31LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DEDUCT_32: priority >= 23. */
    boolean rule32Priority(Deduction deduction) {
        return deduction.getPriority() >= 23;
    }

    /** DEDUCT_33: score < 19. */
    boolean rule33Score(Deduction deduction) {
        return deduction.getScore() < 19;
    }

    /** DEDUCT_34: feeAmount < 500. */
    boolean rule34FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DEDUCT_35: term > 24. */
    boolean rule35Term(Deduction deduction) {
        return deduction.getTerm() > 24;
    }

    /** DEDUCT_36: amount < 2500. */
    boolean rule36Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DEDUCT_37: ratePercent > 6.47. */
    boolean rule37RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("6.47")) > 0;
    }

    /** DEDUCT_38: attempts < 6. */
    boolean rule38Attempts(Deduction deduction) {
        return deduction.getAttempts() < 6;
    }

    /** DEDUCT_39: limitAmount >= 2500. */
    boolean rule39LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DEDUCT_40: priority >= 17. */
    boolean rule40Priority(Deduction deduction) {
        return deduction.getPriority() >= 17;
    }

    /** DEDUCT_41: score > 13. */
    boolean rule41Score(Deduction deduction) {
        return deduction.getScore() > 13;
    }

    /** DEDUCT_42: feeAmount > 10000. */
    boolean rule42FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DEDUCT_43: term < 25. */
    boolean rule43Term(Deduction deduction) {
        return deduction.getTerm() < 25;
    }

    /** DEDUCT_44: amount > 2500. */
    boolean rule44Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DEDUCT_45: ratePercent > 11.9. */
    boolean rule45RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("11.9")) > 0;
    }

    /** DEDUCT_46: attempts > 8. */
    boolean rule46Attempts(Deduction deduction) {
        return deduction.getAttempts() > 8;
    }

    /** DEDUCT_47: limitAmount > 25000. */
    boolean rule47LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DEDUCT_48: priority < 9. */
    boolean rule48Priority(Deduction deduction) {
        return deduction.getPriority() < 9;
    }

    /** DEDUCT_49: score >= 37. */
    boolean rule49Score(Deduction deduction) {
        return deduction.getScore() >= 37;
    }

    /** DEDUCT_50: feeAmount < 1000. */
    boolean rule50FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DEDUCT_51: term >= 18. */
    boolean rule51Term(Deduction deduction) {
        return deduction.getTerm() >= 18;
    }

    /** DEDUCT_52: amount < 1000. */
    boolean rule52Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DEDUCT_53: ratePercent > 22.95. */
    boolean rule53RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("22.95")) > 0;
    }

    /** DEDUCT_54: attempts >= 6. */
    boolean rule54Attempts(Deduction deduction) {
        return deduction.getAttempts() >= 6;
    }

    /** DEDUCT_55: limitAmount >= 10000. */
    boolean rule55LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DEDUCT_56: priority > 23. */
    boolean rule56Priority(Deduction deduction) {
        return deduction.getPriority() > 23;
    }

    /** DEDUCT_57: score >= 30. */
    boolean rule57Score(Deduction deduction) {
        return deduction.getScore() >= 30;
    }

    /** DEDUCT_58: feeAmount < 10000. */
    boolean rule58FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DEDUCT_59: term >= 39. */
    boolean rule59Term(Deduction deduction) {
        return deduction.getTerm() >= 39;
    }

    /** DEDUCT_60: amount < 500. */
    boolean rule60Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DEDUCT_61: ratePercent > 6.92. */
    boolean rule61RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("6.92")) > 0;
    }

    /** DEDUCT_62: attempts >= 20. */
    boolean rule62Attempts(Deduction deduction) {
        return deduction.getAttempts() >= 20;
    }

    /** DEDUCT_63: limitAmount > 1000. */
    boolean rule63LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DEDUCT_64: priority > 2. */
    boolean rule64Priority(Deduction deduction) {
        return deduction.getPriority() > 2;
    }

    /** DEDUCT_65: score < 32. */
    boolean rule65Score(Deduction deduction) {
        return deduction.getScore() < 32;
    }

    /** DEDUCT_66: feeAmount > 2500. */
    boolean rule66FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DEDUCT_67: term >= 19. */
    boolean rule67Term(Deduction deduction) {
        return deduction.getTerm() >= 19;
    }

    /** DEDUCT_68: amount > 1000. */
    boolean rule68Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DEDUCT_69: ratePercent >= 2.23. */
    boolean rule69RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("2.23")) >= 0;
    }

    /** DEDUCT_70: attempts > 17. */
    boolean rule70Attempts(Deduction deduction) {
        return deduction.getAttempts() > 17;
    }

    /** DEDUCT_71: limitAmount < 25000. */
    boolean rule71LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DEDUCT_72: priority < 22. */
    boolean rule72Priority(Deduction deduction) {
        return deduction.getPriority() < 22;
    }

    /** DEDUCT_73: score < 11. */
    boolean rule73Score(Deduction deduction) {
        return deduction.getScore() < 11;
    }

    /** DEDUCT_74: feeAmount > 250. */
    boolean rule74FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DEDUCT_75: term < 14. */
    boolean rule75Term(Deduction deduction) {
        return deduction.getTerm() < 14;
    }

    /** DEDUCT_76: amount > 1000. */
    boolean rule76Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DEDUCT_77: ratePercent >= 10.36. */
    boolean rule77RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("10.36")) >= 0;
    }

    /** DEDUCT_78: attempts > 40. */
    boolean rule78Attempts(Deduction deduction) {
        return deduction.getAttempts() > 40;
    }

    /** DEDUCT_79: limitAmount < 1000. */
    boolean rule79LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DEDUCT_80: priority >= 11. */
    boolean rule80Priority(Deduction deduction) {
        return deduction.getPriority() >= 11;
    }

    /** DEDUCT_81: score < 8. */
    boolean rule81Score(Deduction deduction) {
        return deduction.getScore() < 8;
    }

    /** DEDUCT_82: feeAmount > 500. */
    boolean rule82FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DEDUCT_83: term < 29. */
    boolean rule83Term(Deduction deduction) {
        return deduction.getTerm() < 29;
    }

    /** DEDUCT_84: amount < 500. */
    boolean rule84Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DEDUCT_85: ratePercent < 27.15. */
    boolean rule85RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("27.15")) < 0;
    }

    /** DEDUCT_86: attempts < 37. */
    boolean rule86Attempts(Deduction deduction) {
        return deduction.getAttempts() < 37;
    }

    /** DEDUCT_87: limitAmount > 5000. */
    boolean rule87LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DEDUCT_88: priority >= 27. */
    boolean rule88Priority(Deduction deduction) {
        return deduction.getPriority() >= 27;
    }

    /** DEDUCT_89: score > 29. */
    boolean rule89Score(Deduction deduction) {
        return deduction.getScore() > 29;
    }

    /** DEDUCT_90: feeAmount < 10000. */
    boolean rule90FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DEDUCT_91: term < 22. */
    boolean rule91Term(Deduction deduction) {
        return deduction.getTerm() < 22;
    }

    /** DEDUCT_92: amount < 500. */
    boolean rule92Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DEDUCT_93: ratePercent >= 27.59. */
    boolean rule93RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("27.59")) >= 0;
    }

    /** DEDUCT_94: attempts >= 33. */
    boolean rule94Attempts(Deduction deduction) {
        return deduction.getAttempts() >= 33;
    }

    /** DEDUCT_95: limitAmount > 2500. */
    boolean rule95LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DEDUCT_96: priority < 22. */
    boolean rule96Priority(Deduction deduction) {
        return deduction.getPriority() < 22;
    }

    /** DEDUCT_97: score > 22. */
    boolean rule97Score(Deduction deduction) {
        return deduction.getScore() > 22;
    }
}

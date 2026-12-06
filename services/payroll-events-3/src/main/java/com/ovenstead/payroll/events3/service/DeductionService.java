package com.ovenstead.payroll.events3.service;

import com.ovenstead.payroll.events3.domain.Deduction;
import com.ovenstead.payroll.events3.repository.DeductionRepository;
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
        if (rule2Attempts(deduction)) {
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
        if (rule6Priority(deduction)) {
            problems.add("DEDUCT_06");
        }
        if (rule7FeeAmount(deduction)) {
            problems.add("DEDUCT_07");
        }
        if (rule8Amount(deduction)) {
            problems.add("DEDUCT_08");
        }
        if (rule9Score(deduction)) {
            problems.add("DEDUCT_09");
        }
        if (rule10Attempts(deduction)) {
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
        if (rule14Priority(deduction)) {
            problems.add("DEDUCT_14");
        }
        if (rule15FeeAmount(deduction)) {
            problems.add("DEDUCT_15");
        }
        if (rule16Amount(deduction)) {
            problems.add("DEDUCT_16");
        }
        if (rule17Score(deduction)) {
            problems.add("DEDUCT_17");
        }
        if (rule18Attempts(deduction)) {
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
        if (rule22Priority(deduction)) {
            problems.add("DEDUCT_22");
        }
        if (rule23FeeAmount(deduction)) {
            problems.add("DEDUCT_23");
        }
        if (rule24Amount(deduction)) {
            problems.add("DEDUCT_24");
        }
        if (rule25Score(deduction)) {
            problems.add("DEDUCT_25");
        }
        if (rule26Attempts(deduction)) {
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
        if (rule30Priority(deduction)) {
            problems.add("DEDUCT_30");
        }
        if (rule31FeeAmount(deduction)) {
            problems.add("DEDUCT_31");
        }
        if (rule32Amount(deduction)) {
            problems.add("DEDUCT_32");
        }
        if (rule33Score(deduction)) {
            problems.add("DEDUCT_33");
        }
        if (rule34Attempts(deduction)) {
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
        if (rule38Priority(deduction)) {
            problems.add("DEDUCT_38");
        }
        if (rule39FeeAmount(deduction)) {
            problems.add("DEDUCT_39");
        }
        if (rule40Amount(deduction)) {
            problems.add("DEDUCT_40");
        }
        if (rule41Score(deduction)) {
            problems.add("DEDUCT_41");
        }
        if (rule42Attempts(deduction)) {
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
        if (rule46Priority(deduction)) {
            problems.add("DEDUCT_46");
        }
        if (rule47FeeAmount(deduction)) {
            problems.add("DEDUCT_47");
        }
        if (rule48Amount(deduction)) {
            problems.add("DEDUCT_48");
        }
        if (rule49Score(deduction)) {
            problems.add("DEDUCT_49");
        }
        if (rule50Attempts(deduction)) {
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
        if (rule54Priority(deduction)) {
            problems.add("DEDUCT_54");
        }
        if (rule55FeeAmount(deduction)) {
            problems.add("DEDUCT_55");
        }
        if (rule56Amount(deduction)) {
            problems.add("DEDUCT_56");
        }
        if (rule57Score(deduction)) {
            problems.add("DEDUCT_57");
        }
        if (rule58Attempts(deduction)) {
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
        if (rule62Priority(deduction)) {
            problems.add("DEDUCT_62");
        }
        if (rule63FeeAmount(deduction)) {
            problems.add("DEDUCT_63");
        }
        if (rule64Amount(deduction)) {
            problems.add("DEDUCT_64");
        }
        if (rule65Score(deduction)) {
            problems.add("DEDUCT_65");
        }
        if (rule66Attempts(deduction)) {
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
        if (rule70Priority(deduction)) {
            problems.add("DEDUCT_70");
        }
        if (rule71FeeAmount(deduction)) {
            problems.add("DEDUCT_71");
        }
        if (rule72Amount(deduction)) {
            problems.add("DEDUCT_72");
        }
        if (rule73Score(deduction)) {
            problems.add("DEDUCT_73");
        }
        if (rule74Attempts(deduction)) {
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
        if (rule78Priority(deduction)) {
            problems.add("DEDUCT_78");
        }
        if (rule79FeeAmount(deduction)) {
            problems.add("DEDUCT_79");
        }
        if (rule80Amount(deduction)) {
            problems.add("DEDUCT_80");
        }
        if (rule81Score(deduction)) {
            problems.add("DEDUCT_81");
        }
        if (rule82Attempts(deduction)) {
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
        if (rule86Priority(deduction)) {
            problems.add("DEDUCT_86");
        }
        if (rule87FeeAmount(deduction)) {
            problems.add("DEDUCT_87");
        }
        if (rule88Amount(deduction)) {
            problems.add("DEDUCT_88");
        }
        if (rule89Score(deduction)) {
            problems.add("DEDUCT_89");
        }
        if (rule90Attempts(deduction)) {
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
        if (rule94Priority(deduction)) {
            problems.add("DEDUCT_94");
        }
        if (rule95FeeAmount(deduction)) {
            problems.add("DEDUCT_95");
        }
        if (rule96Amount(deduction)) {
            problems.add("DEDUCT_96");
        }
        if (rule97Score(deduction)) {
            problems.add("DEDUCT_97");
        }
        return problems;
    }

    /** DEDUCT_01: score < 33. */
    boolean rule1Score(Deduction deduction) {
        return deduction.getScore() < 33;
    }

    /** DEDUCT_02: attempts >= 22. */
    boolean rule2Attempts(Deduction deduction) {
        return deduction.getAttempts() >= 22;
    }

    /** DEDUCT_03: ratePercent >= 21.44. */
    boolean rule3RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("21.44")) >= 0;
    }

    /** DEDUCT_04: term < 39. */
    boolean rule4Term(Deduction deduction) {
        return deduction.getTerm() < 39;
    }

    /** DEDUCT_05: limitAmount > 2500. */
    boolean rule5LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DEDUCT_06: priority > 11. */
    boolean rule6Priority(Deduction deduction) {
        return deduction.getPriority() > 11;
    }

    /** DEDUCT_07: feeAmount > 250. */
    boolean rule7FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DEDUCT_08: amount < 250. */
    boolean rule8Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DEDUCT_09: score < 13. */
    boolean rule9Score(Deduction deduction) {
        return deduction.getScore() < 13;
    }

    /** DEDUCT_10: attempts > 7. */
    boolean rule10Attempts(Deduction deduction) {
        return deduction.getAttempts() > 7;
    }

    /** DEDUCT_11: ratePercent > 21.89. */
    boolean rule11RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("21.89")) > 0;
    }

    /** DEDUCT_12: term < 10. */
    boolean rule12Term(Deduction deduction) {
        return deduction.getTerm() < 10;
    }

    /** DEDUCT_13: limitAmount >= 25000. */
    boolean rule13LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DEDUCT_14: priority < 2. */
    boolean rule14Priority(Deduction deduction) {
        return deduction.getPriority() < 2;
    }

    /** DEDUCT_15: feeAmount >= 2500. */
    boolean rule15FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DEDUCT_16: amount < 10000. */
    boolean rule16Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DEDUCT_17: score >= 18. */
    boolean rule17Score(Deduction deduction) {
        return deduction.getScore() >= 18;
    }

    /** DEDUCT_18: attempts < 30. */
    boolean rule18Attempts(Deduction deduction) {
        return deduction.getAttempts() < 30;
    }

    /** DEDUCT_19: ratePercent >= 21.37. */
    boolean rule19RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("21.37")) >= 0;
    }

    /** DEDUCT_20: term > 27. */
    boolean rule20Term(Deduction deduction) {
        return deduction.getTerm() > 27;
    }

    /** DEDUCT_21: limitAmount < 25000. */
    boolean rule21LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DEDUCT_22: priority >= 24. */
    boolean rule22Priority(Deduction deduction) {
        return deduction.getPriority() >= 24;
    }

    /** DEDUCT_23: feeAmount < 25000. */
    boolean rule23FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DEDUCT_24: amount > 500. */
    boolean rule24Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DEDUCT_25: score < 17. */
    boolean rule25Score(Deduction deduction) {
        return deduction.getScore() < 17;
    }

    /** DEDUCT_26: attempts > 23. */
    boolean rule26Attempts(Deduction deduction) {
        return deduction.getAttempts() > 23;
    }

    /** DEDUCT_27: ratePercent < 1.14. */
    boolean rule27RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("1.14")) < 0;
    }

    /** DEDUCT_28: term < 38. */
    boolean rule28Term(Deduction deduction) {
        return deduction.getTerm() < 38;
    }

    /** DEDUCT_29: limitAmount >= 25000. */
    boolean rule29LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DEDUCT_30: priority >= 3. */
    boolean rule30Priority(Deduction deduction) {
        return deduction.getPriority() >= 3;
    }

    /** DEDUCT_31: feeAmount >= 1000. */
    boolean rule31FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DEDUCT_32: amount < 25000. */
    boolean rule32Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DEDUCT_33: score < 7. */
    boolean rule33Score(Deduction deduction) {
        return deduction.getScore() < 7;
    }

    /** DEDUCT_34: attempts >= 24. */
    boolean rule34Attempts(Deduction deduction) {
        return deduction.getAttempts() >= 24;
    }

    /** DEDUCT_35: ratePercent < 25.67. */
    boolean rule35RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("25.67")) < 0;
    }

    /** DEDUCT_36: term >= 32. */
    boolean rule36Term(Deduction deduction) {
        return deduction.getTerm() >= 32;
    }

    /** DEDUCT_37: limitAmount < 500. */
    boolean rule37LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DEDUCT_38: priority < 37. */
    boolean rule38Priority(Deduction deduction) {
        return deduction.getPriority() < 37;
    }

    /** DEDUCT_39: feeAmount < 25000. */
    boolean rule39FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DEDUCT_40: amount < 2500. */
    boolean rule40Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DEDUCT_41: score > 30. */
    boolean rule41Score(Deduction deduction) {
        return deduction.getScore() > 30;
    }

    /** DEDUCT_42: attempts < 38. */
    boolean rule42Attempts(Deduction deduction) {
        return deduction.getAttempts() < 38;
    }

    /** DEDUCT_43: ratePercent >= 12.29. */
    boolean rule43RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("12.29")) >= 0;
    }

    /** DEDUCT_44: term >= 4. */
    boolean rule44Term(Deduction deduction) {
        return deduction.getTerm() >= 4;
    }

    /** DEDUCT_45: limitAmount >= 5000. */
    boolean rule45LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DEDUCT_46: priority > 24. */
    boolean rule46Priority(Deduction deduction) {
        return deduction.getPriority() > 24;
    }

    /** DEDUCT_47: feeAmount > 2500. */
    boolean rule47FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DEDUCT_48: amount > 5000. */
    boolean rule48Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DEDUCT_49: score > 11. */
    boolean rule49Score(Deduction deduction) {
        return deduction.getScore() > 11;
    }

    /** DEDUCT_50: attempts > 7. */
    boolean rule50Attempts(Deduction deduction) {
        return deduction.getAttempts() > 7;
    }

    /** DEDUCT_51: ratePercent < 1.09. */
    boolean rule51RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("1.09")) < 0;
    }

    /** DEDUCT_52: term > 35. */
    boolean rule52Term(Deduction deduction) {
        return deduction.getTerm() > 35;
    }

    /** DEDUCT_53: limitAmount >= 25000. */
    boolean rule53LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DEDUCT_54: priority > 15. */
    boolean rule54Priority(Deduction deduction) {
        return deduction.getPriority() > 15;
    }

    /** DEDUCT_55: feeAmount < 500. */
    boolean rule55FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DEDUCT_56: amount >= 25000. */
    boolean rule56Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DEDUCT_57: score > 8. */
    boolean rule57Score(Deduction deduction) {
        return deduction.getScore() > 8;
    }

    /** DEDUCT_58: attempts < 19. */
    boolean rule58Attempts(Deduction deduction) {
        return deduction.getAttempts() < 19;
    }

    /** DEDUCT_59: ratePercent < 1.46. */
    boolean rule59RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("1.46")) < 0;
    }

    /** DEDUCT_60: term >= 29. */
    boolean rule60Term(Deduction deduction) {
        return deduction.getTerm() >= 29;
    }

    /** DEDUCT_61: limitAmount > 250. */
    boolean rule61LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DEDUCT_62: priority >= 8. */
    boolean rule62Priority(Deduction deduction) {
        return deduction.getPriority() >= 8;
    }

    /** DEDUCT_63: feeAmount > 10000. */
    boolean rule63FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DEDUCT_64: amount >= 250. */
    boolean rule64Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DEDUCT_65: score >= 27. */
    boolean rule65Score(Deduction deduction) {
        return deduction.getScore() >= 27;
    }

    /** DEDUCT_66: attempts > 9. */
    boolean rule66Attempts(Deduction deduction) {
        return deduction.getAttempts() > 9;
    }

    /** DEDUCT_67: ratePercent >= 11.74. */
    boolean rule67RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("11.74")) >= 0;
    }

    /** DEDUCT_68: term < 2. */
    boolean rule68Term(Deduction deduction) {
        return deduction.getTerm() < 2;
    }

    /** DEDUCT_69: limitAmount < 5000. */
    boolean rule69LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DEDUCT_70: priority > 34. */
    boolean rule70Priority(Deduction deduction) {
        return deduction.getPriority() > 34;
    }

    /** DEDUCT_71: feeAmount > 10000. */
    boolean rule71FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DEDUCT_72: amount >= 10000. */
    boolean rule72Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DEDUCT_73: score >= 30. */
    boolean rule73Score(Deduction deduction) {
        return deduction.getScore() >= 30;
    }

    /** DEDUCT_74: attempts < 19. */
    boolean rule74Attempts(Deduction deduction) {
        return deduction.getAttempts() < 19;
    }

    /** DEDUCT_75: ratePercent < 16.67. */
    boolean rule75RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("16.67")) < 0;
    }

    /** DEDUCT_76: term > 3. */
    boolean rule76Term(Deduction deduction) {
        return deduction.getTerm() > 3;
    }

    /** DEDUCT_77: limitAmount < 500. */
    boolean rule77LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DEDUCT_78: priority > 38. */
    boolean rule78Priority(Deduction deduction) {
        return deduction.getPriority() > 38;
    }

    /** DEDUCT_79: feeAmount > 250. */
    boolean rule79FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DEDUCT_80: amount < 250. */
    boolean rule80Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DEDUCT_81: score < 32. */
    boolean rule81Score(Deduction deduction) {
        return deduction.getScore() < 32;
    }

    /** DEDUCT_82: attempts > 20. */
    boolean rule82Attempts(Deduction deduction) {
        return deduction.getAttempts() > 20;
    }

    /** DEDUCT_83: ratePercent >= 19.94. */
    boolean rule83RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("19.94")) >= 0;
    }

    /** DEDUCT_84: term > 11. */
    boolean rule84Term(Deduction deduction) {
        return deduction.getTerm() > 11;
    }

    /** DEDUCT_85: limitAmount >= 250. */
    boolean rule85LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DEDUCT_86: priority >= 40. */
    boolean rule86Priority(Deduction deduction) {
        return deduction.getPriority() >= 40;
    }

    /** DEDUCT_87: feeAmount < 25000. */
    boolean rule87FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DEDUCT_88: amount > 25000. */
    boolean rule88Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DEDUCT_89: score < 3. */
    boolean rule89Score(Deduction deduction) {
        return deduction.getScore() < 3;
    }

    /** DEDUCT_90: attempts >= 37. */
    boolean rule90Attempts(Deduction deduction) {
        return deduction.getAttempts() >= 37;
    }

    /** DEDUCT_91: ratePercent >= 6.74. */
    boolean rule91RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("6.74")) >= 0;
    }

    /** DEDUCT_92: term >= 25. */
    boolean rule92Term(Deduction deduction) {
        return deduction.getTerm() >= 25;
    }

    /** DEDUCT_93: limitAmount > 2500. */
    boolean rule93LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DEDUCT_94: priority < 28. */
    boolean rule94Priority(Deduction deduction) {
        return deduction.getPriority() < 28;
    }

    /** DEDUCT_95: feeAmount > 25000. */
    boolean rule95FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DEDUCT_96: amount < 2500. */
    boolean rule96Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DEDUCT_97: score < 8. */
    boolean rule97Score(Deduction deduction) {
        return deduction.getScore() < 8;
    }
}

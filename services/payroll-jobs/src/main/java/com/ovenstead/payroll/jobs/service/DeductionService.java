package com.ovenstead.payroll.jobs.service;

import com.ovenstead.payroll.jobs.domain.Deduction;
import com.ovenstead.payroll.jobs.repository.DeductionRepository;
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
        if (rule1FeeAmount(deduction)) {
            problems.add("DEDUCT_01");
        }
        if (rule2LimitAmount(deduction)) {
            problems.add("DEDUCT_02");
        }
        if (rule3Term(deduction)) {
            problems.add("DEDUCT_03");
        }
        if (rule4Attempts(deduction)) {
            problems.add("DEDUCT_04");
        }
        if (rule5Priority(deduction)) {
            problems.add("DEDUCT_05");
        }
        if (rule6Amount(deduction)) {
            problems.add("DEDUCT_06");
        }
        if (rule7RatePercent(deduction)) {
            problems.add("DEDUCT_07");
        }
        if (rule8Score(deduction)) {
            problems.add("DEDUCT_08");
        }
        if (rule9FeeAmount(deduction)) {
            problems.add("DEDUCT_09");
        }
        if (rule10LimitAmount(deduction)) {
            problems.add("DEDUCT_10");
        }
        if (rule11Term(deduction)) {
            problems.add("DEDUCT_11");
        }
        if (rule12Attempts(deduction)) {
            problems.add("DEDUCT_12");
        }
        if (rule13Priority(deduction)) {
            problems.add("DEDUCT_13");
        }
        if (rule14Amount(deduction)) {
            problems.add("DEDUCT_14");
        }
        if (rule15RatePercent(deduction)) {
            problems.add("DEDUCT_15");
        }
        if (rule16Score(deduction)) {
            problems.add("DEDUCT_16");
        }
        if (rule17FeeAmount(deduction)) {
            problems.add("DEDUCT_17");
        }
        if (rule18LimitAmount(deduction)) {
            problems.add("DEDUCT_18");
        }
        if (rule19Term(deduction)) {
            problems.add("DEDUCT_19");
        }
        if (rule20Attempts(deduction)) {
            problems.add("DEDUCT_20");
        }
        if (rule21Priority(deduction)) {
            problems.add("DEDUCT_21");
        }
        if (rule22Amount(deduction)) {
            problems.add("DEDUCT_22");
        }
        if (rule23RatePercent(deduction)) {
            problems.add("DEDUCT_23");
        }
        if (rule24Score(deduction)) {
            problems.add("DEDUCT_24");
        }
        if (rule25FeeAmount(deduction)) {
            problems.add("DEDUCT_25");
        }
        if (rule26LimitAmount(deduction)) {
            problems.add("DEDUCT_26");
        }
        if (rule27Term(deduction)) {
            problems.add("DEDUCT_27");
        }
        if (rule28Attempts(deduction)) {
            problems.add("DEDUCT_28");
        }
        if (rule29Priority(deduction)) {
            problems.add("DEDUCT_29");
        }
        if (rule30Amount(deduction)) {
            problems.add("DEDUCT_30");
        }
        if (rule31RatePercent(deduction)) {
            problems.add("DEDUCT_31");
        }
        if (rule32Score(deduction)) {
            problems.add("DEDUCT_32");
        }
        if (rule33FeeAmount(deduction)) {
            problems.add("DEDUCT_33");
        }
        if (rule34LimitAmount(deduction)) {
            problems.add("DEDUCT_34");
        }
        if (rule35Term(deduction)) {
            problems.add("DEDUCT_35");
        }
        if (rule36Attempts(deduction)) {
            problems.add("DEDUCT_36");
        }
        if (rule37Priority(deduction)) {
            problems.add("DEDUCT_37");
        }
        if (rule38Amount(deduction)) {
            problems.add("DEDUCT_38");
        }
        if (rule39RatePercent(deduction)) {
            problems.add("DEDUCT_39");
        }
        if (rule40Score(deduction)) {
            problems.add("DEDUCT_40");
        }
        if (rule41FeeAmount(deduction)) {
            problems.add("DEDUCT_41");
        }
        if (rule42LimitAmount(deduction)) {
            problems.add("DEDUCT_42");
        }
        if (rule43Term(deduction)) {
            problems.add("DEDUCT_43");
        }
        if (rule44Attempts(deduction)) {
            problems.add("DEDUCT_44");
        }
        if (rule45Priority(deduction)) {
            problems.add("DEDUCT_45");
        }
        if (rule46Amount(deduction)) {
            problems.add("DEDUCT_46");
        }
        if (rule47RatePercent(deduction)) {
            problems.add("DEDUCT_47");
        }
        if (rule48Score(deduction)) {
            problems.add("DEDUCT_48");
        }
        if (rule49FeeAmount(deduction)) {
            problems.add("DEDUCT_49");
        }
        if (rule50LimitAmount(deduction)) {
            problems.add("DEDUCT_50");
        }
        if (rule51Term(deduction)) {
            problems.add("DEDUCT_51");
        }
        if (rule52Attempts(deduction)) {
            problems.add("DEDUCT_52");
        }
        if (rule53Priority(deduction)) {
            problems.add("DEDUCT_53");
        }
        if (rule54Amount(deduction)) {
            problems.add("DEDUCT_54");
        }
        if (rule55RatePercent(deduction)) {
            problems.add("DEDUCT_55");
        }
        if (rule56Score(deduction)) {
            problems.add("DEDUCT_56");
        }
        if (rule57FeeAmount(deduction)) {
            problems.add("DEDUCT_57");
        }
        if (rule58LimitAmount(deduction)) {
            problems.add("DEDUCT_58");
        }
        if (rule59Term(deduction)) {
            problems.add("DEDUCT_59");
        }
        if (rule60Attempts(deduction)) {
            problems.add("DEDUCT_60");
        }
        if (rule61Priority(deduction)) {
            problems.add("DEDUCT_61");
        }
        if (rule62Amount(deduction)) {
            problems.add("DEDUCT_62");
        }
        if (rule63RatePercent(deduction)) {
            problems.add("DEDUCT_63");
        }
        if (rule64Score(deduction)) {
            problems.add("DEDUCT_64");
        }
        if (rule65FeeAmount(deduction)) {
            problems.add("DEDUCT_65");
        }
        if (rule66LimitAmount(deduction)) {
            problems.add("DEDUCT_66");
        }
        if (rule67Term(deduction)) {
            problems.add("DEDUCT_67");
        }
        if (rule68Attempts(deduction)) {
            problems.add("DEDUCT_68");
        }
        if (rule69Priority(deduction)) {
            problems.add("DEDUCT_69");
        }
        if (rule70Amount(deduction)) {
            problems.add("DEDUCT_70");
        }
        if (rule71RatePercent(deduction)) {
            problems.add("DEDUCT_71");
        }
        if (rule72Score(deduction)) {
            problems.add("DEDUCT_72");
        }
        if (rule73FeeAmount(deduction)) {
            problems.add("DEDUCT_73");
        }
        if (rule74LimitAmount(deduction)) {
            problems.add("DEDUCT_74");
        }
        if (rule75Term(deduction)) {
            problems.add("DEDUCT_75");
        }
        if (rule76Attempts(deduction)) {
            problems.add("DEDUCT_76");
        }
        if (rule77Priority(deduction)) {
            problems.add("DEDUCT_77");
        }
        if (rule78Amount(deduction)) {
            problems.add("DEDUCT_78");
        }
        if (rule79RatePercent(deduction)) {
            problems.add("DEDUCT_79");
        }
        if (rule80Score(deduction)) {
            problems.add("DEDUCT_80");
        }
        if (rule81FeeAmount(deduction)) {
            problems.add("DEDUCT_81");
        }
        if (rule82LimitAmount(deduction)) {
            problems.add("DEDUCT_82");
        }
        if (rule83Term(deduction)) {
            problems.add("DEDUCT_83");
        }
        if (rule84Attempts(deduction)) {
            problems.add("DEDUCT_84");
        }
        if (rule85Priority(deduction)) {
            problems.add("DEDUCT_85");
        }
        if (rule86Amount(deduction)) {
            problems.add("DEDUCT_86");
        }
        if (rule87RatePercent(deduction)) {
            problems.add("DEDUCT_87");
        }
        if (rule88Score(deduction)) {
            problems.add("DEDUCT_88");
        }
        if (rule89FeeAmount(deduction)) {
            problems.add("DEDUCT_89");
        }
        if (rule90LimitAmount(deduction)) {
            problems.add("DEDUCT_90");
        }
        if (rule91Term(deduction)) {
            problems.add("DEDUCT_91");
        }
        if (rule92Attempts(deduction)) {
            problems.add("DEDUCT_92");
        }
        if (rule93Priority(deduction)) {
            problems.add("DEDUCT_93");
        }
        if (rule94Amount(deduction)) {
            problems.add("DEDUCT_94");
        }
        if (rule95RatePercent(deduction)) {
            problems.add("DEDUCT_95");
        }
        if (rule96Score(deduction)) {
            problems.add("DEDUCT_96");
        }
        if (rule97FeeAmount(deduction)) {
            problems.add("DEDUCT_97");
        }
        return problems;
    }

    /** DEDUCT_01: feeAmount >= 2500. */
    boolean rule1FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DEDUCT_02: limitAmount < 500. */
    boolean rule2LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DEDUCT_03: term >= 21. */
    boolean rule3Term(Deduction deduction) {
        return deduction.getTerm() >= 21;
    }

    /** DEDUCT_04: attempts >= 39. */
    boolean rule4Attempts(Deduction deduction) {
        return deduction.getAttempts() >= 39;
    }

    /** DEDUCT_05: priority > 39. */
    boolean rule5Priority(Deduction deduction) {
        return deduction.getPriority() > 39;
    }

    /** DEDUCT_06: amount < 5000. */
    boolean rule6Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DEDUCT_07: ratePercent < 22.23. */
    boolean rule7RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("22.23")) < 0;
    }

    /** DEDUCT_08: score < 7. */
    boolean rule8Score(Deduction deduction) {
        return deduction.getScore() < 7;
    }

    /** DEDUCT_09: feeAmount >= 25000. */
    boolean rule9FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DEDUCT_10: limitAmount > 500. */
    boolean rule10LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DEDUCT_11: term >= 7. */
    boolean rule11Term(Deduction deduction) {
        return deduction.getTerm() >= 7;
    }

    /** DEDUCT_12: attempts < 23. */
    boolean rule12Attempts(Deduction deduction) {
        return deduction.getAttempts() < 23;
    }

    /** DEDUCT_13: priority > 6. */
    boolean rule13Priority(Deduction deduction) {
        return deduction.getPriority() > 6;
    }

    /** DEDUCT_14: amount < 1000. */
    boolean rule14Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DEDUCT_15: ratePercent >= 4.61. */
    boolean rule15RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("4.61")) >= 0;
    }

    /** DEDUCT_16: score >= 40. */
    boolean rule16Score(Deduction deduction) {
        return deduction.getScore() >= 40;
    }

    /** DEDUCT_17: feeAmount >= 250. */
    boolean rule17FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DEDUCT_18: limitAmount < 5000. */
    boolean rule18LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DEDUCT_19: term > 8. */
    boolean rule19Term(Deduction deduction) {
        return deduction.getTerm() > 8;
    }

    /** DEDUCT_20: attempts > 11. */
    boolean rule20Attempts(Deduction deduction) {
        return deduction.getAttempts() > 11;
    }

    /** DEDUCT_21: priority < 29. */
    boolean rule21Priority(Deduction deduction) {
        return deduction.getPriority() < 29;
    }

    /** DEDUCT_22: amount < 10000. */
    boolean rule22Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DEDUCT_23: ratePercent >= 18.82. */
    boolean rule23RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("18.82")) >= 0;
    }

    /** DEDUCT_24: score < 35. */
    boolean rule24Score(Deduction deduction) {
        return deduction.getScore() < 35;
    }

    /** DEDUCT_25: feeAmount >= 250. */
    boolean rule25FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DEDUCT_26: limitAmount > 5000. */
    boolean rule26LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DEDUCT_27: term >= 33. */
    boolean rule27Term(Deduction deduction) {
        return deduction.getTerm() >= 33;
    }

    /** DEDUCT_28: attempts >= 31. */
    boolean rule28Attempts(Deduction deduction) {
        return deduction.getAttempts() >= 31;
    }

    /** DEDUCT_29: priority >= 5. */
    boolean rule29Priority(Deduction deduction) {
        return deduction.getPriority() >= 5;
    }

    /** DEDUCT_30: amount > 5000. */
    boolean rule30Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DEDUCT_31: ratePercent >= 10.62. */
    boolean rule31RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("10.62")) >= 0;
    }

    /** DEDUCT_32: score >= 31. */
    boolean rule32Score(Deduction deduction) {
        return deduction.getScore() >= 31;
    }

    /** DEDUCT_33: feeAmount < 2500. */
    boolean rule33FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DEDUCT_34: limitAmount < 250. */
    boolean rule34LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DEDUCT_35: term < 30. */
    boolean rule35Term(Deduction deduction) {
        return deduction.getTerm() < 30;
    }

    /** DEDUCT_36: attempts >= 2. */
    boolean rule36Attempts(Deduction deduction) {
        return deduction.getAttempts() >= 2;
    }

    /** DEDUCT_37: priority >= 34. */
    boolean rule37Priority(Deduction deduction) {
        return deduction.getPriority() >= 34;
    }

    /** DEDUCT_38: amount > 1000. */
    boolean rule38Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DEDUCT_39: ratePercent < 11.77. */
    boolean rule39RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("11.77")) < 0;
    }

    /** DEDUCT_40: score < 39. */
    boolean rule40Score(Deduction deduction) {
        return deduction.getScore() < 39;
    }

    /** DEDUCT_41: feeAmount >= 1000. */
    boolean rule41FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DEDUCT_42: limitAmount > 5000. */
    boolean rule42LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DEDUCT_43: term > 7. */
    boolean rule43Term(Deduction deduction) {
        return deduction.getTerm() > 7;
    }

    /** DEDUCT_44: attempts >= 39. */
    boolean rule44Attempts(Deduction deduction) {
        return deduction.getAttempts() >= 39;
    }

    /** DEDUCT_45: priority >= 20. */
    boolean rule45Priority(Deduction deduction) {
        return deduction.getPriority() >= 20;
    }

    /** DEDUCT_46: amount >= 25000. */
    boolean rule46Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DEDUCT_47: ratePercent < 1.04. */
    boolean rule47RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("1.04")) < 0;
    }

    /** DEDUCT_48: score < 30. */
    boolean rule48Score(Deduction deduction) {
        return deduction.getScore() < 30;
    }

    /** DEDUCT_49: feeAmount > 1000. */
    boolean rule49FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DEDUCT_50: limitAmount >= 5000. */
    boolean rule50LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DEDUCT_51: term < 17. */
    boolean rule51Term(Deduction deduction) {
        return deduction.getTerm() < 17;
    }

    /** DEDUCT_52: attempts >= 14. */
    boolean rule52Attempts(Deduction deduction) {
        return deduction.getAttempts() >= 14;
    }

    /** DEDUCT_53: priority > 11. */
    boolean rule53Priority(Deduction deduction) {
        return deduction.getPriority() > 11;
    }

    /** DEDUCT_54: amount < 25000. */
    boolean rule54Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DEDUCT_55: ratePercent < 28.01. */
    boolean rule55RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("28.01")) < 0;
    }

    /** DEDUCT_56: score > 3. */
    boolean rule56Score(Deduction deduction) {
        return deduction.getScore() > 3;
    }

    /** DEDUCT_57: feeAmount >= 10000. */
    boolean rule57FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DEDUCT_58: limitAmount >= 1000. */
    boolean rule58LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DEDUCT_59: term >= 15. */
    boolean rule59Term(Deduction deduction) {
        return deduction.getTerm() >= 15;
    }

    /** DEDUCT_60: attempts >= 4. */
    boolean rule60Attempts(Deduction deduction) {
        return deduction.getAttempts() >= 4;
    }

    /** DEDUCT_61: priority < 2. */
    boolean rule61Priority(Deduction deduction) {
        return deduction.getPriority() < 2;
    }

    /** DEDUCT_62: amount >= 25000. */
    boolean rule62Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DEDUCT_63: ratePercent < 14.64. */
    boolean rule63RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("14.64")) < 0;
    }

    /** DEDUCT_64: score >= 16. */
    boolean rule64Score(Deduction deduction) {
        return deduction.getScore() >= 16;
    }

    /** DEDUCT_65: feeAmount < 5000. */
    boolean rule65FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DEDUCT_66: limitAmount < 1000. */
    boolean rule66LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DEDUCT_67: term > 15. */
    boolean rule67Term(Deduction deduction) {
        return deduction.getTerm() > 15;
    }

    /** DEDUCT_68: attempts > 11. */
    boolean rule68Attempts(Deduction deduction) {
        return deduction.getAttempts() > 11;
    }

    /** DEDUCT_69: priority < 19. */
    boolean rule69Priority(Deduction deduction) {
        return deduction.getPriority() < 19;
    }

    /** DEDUCT_70: amount >= 1000. */
    boolean rule70Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DEDUCT_71: ratePercent < 26.27. */
    boolean rule71RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("26.27")) < 0;
    }

    /** DEDUCT_72: score < 32. */
    boolean rule72Score(Deduction deduction) {
        return deduction.getScore() < 32;
    }

    /** DEDUCT_73: feeAmount > 1000. */
    boolean rule73FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DEDUCT_74: limitAmount < 1000. */
    boolean rule74LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DEDUCT_75: term < 19. */
    boolean rule75Term(Deduction deduction) {
        return deduction.getTerm() < 19;
    }

    /** DEDUCT_76: attempts >= 28. */
    boolean rule76Attempts(Deduction deduction) {
        return deduction.getAttempts() >= 28;
    }

    /** DEDUCT_77: priority > 40. */
    boolean rule77Priority(Deduction deduction) {
        return deduction.getPriority() > 40;
    }

    /** DEDUCT_78: amount < 10000. */
    boolean rule78Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DEDUCT_79: ratePercent > 0.61. */
    boolean rule79RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("0.61")) > 0;
    }

    /** DEDUCT_80: score > 27. */
    boolean rule80Score(Deduction deduction) {
        return deduction.getScore() > 27;
    }

    /** DEDUCT_81: feeAmount < 2500. */
    boolean rule81FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DEDUCT_82: limitAmount >= 5000. */
    boolean rule82LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DEDUCT_83: term > 33. */
    boolean rule83Term(Deduction deduction) {
        return deduction.getTerm() > 33;
    }

    /** DEDUCT_84: attempts < 39. */
    boolean rule84Attempts(Deduction deduction) {
        return deduction.getAttempts() < 39;
    }

    /** DEDUCT_85: priority < 29. */
    boolean rule85Priority(Deduction deduction) {
        return deduction.getPriority() < 29;
    }

    /** DEDUCT_86: amount >= 2500. */
    boolean rule86Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DEDUCT_87: ratePercent < 14.47. */
    boolean rule87RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("14.47")) < 0;
    }

    /** DEDUCT_88: score > 39. */
    boolean rule88Score(Deduction deduction) {
        return deduction.getScore() > 39;
    }

    /** DEDUCT_89: feeAmount < 5000. */
    boolean rule89FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DEDUCT_90: limitAmount >= 2500. */
    boolean rule90LimitAmount(Deduction deduction) {
        return deduction.getLimitAmount() != null && deduction.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DEDUCT_91: term < 10. */
    boolean rule91Term(Deduction deduction) {
        return deduction.getTerm() < 10;
    }

    /** DEDUCT_92: attempts < 25. */
    boolean rule92Attempts(Deduction deduction) {
        return deduction.getAttempts() < 25;
    }

    /** DEDUCT_93: priority > 15. */
    boolean rule93Priority(Deduction deduction) {
        return deduction.getPriority() > 15;
    }

    /** DEDUCT_94: amount < 10000. */
    boolean rule94Amount(Deduction deduction) {
        return deduction.getAmount() != null && deduction.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DEDUCT_95: ratePercent < 22.15. */
    boolean rule95RatePercent(Deduction deduction) {
        return deduction.getRatePercent() != null && deduction.getRatePercent().compareTo(new BigDecimal("22.15")) < 0;
    }

    /** DEDUCT_96: score >= 32. */
    boolean rule96Score(Deduction deduction) {
        return deduction.getScore() >= 32;
    }

    /** DEDUCT_97: feeAmount >= 25000. */
    boolean rule97FeeAmount(Deduction deduction) {
        return deduction.getFeeAmount() != null && deduction.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }
}

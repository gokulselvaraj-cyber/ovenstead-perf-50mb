package com.ovenstead.lending.events.service;

import com.ovenstead.lending.events.domain.Repayment;
import com.ovenstead.lending.events.repository.RepaymentRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Repayment. Thresholds agreed with the lending product owner. */
public class RepaymentService {

    private final RepaymentRepository repository;

    public RepaymentService(RepaymentRepository repository) {
        this.repository = repository;
    }

    public Repayment create(Repayment repayment) {
        List<String> problems = validate(repayment);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(repayment);
    }

    public List<String> validate(Repayment repayment) {
        List<String> problems = new ArrayList<>();
        if (rule1Priority(repayment)) {
            problems.add("REPAYM_01");
        }
        if (rule2Term(repayment)) {
            problems.add("REPAYM_02");
        }
        if (rule3FeeAmount(repayment)) {
            problems.add("REPAYM_03");
        }
        if (rule4Amount(repayment)) {
            problems.add("REPAYM_04");
        }
        if (rule5Attempts(repayment)) {
            problems.add("REPAYM_05");
        }
        if (rule6Score(repayment)) {
            problems.add("REPAYM_06");
        }
        if (rule7RatePercent(repayment)) {
            problems.add("REPAYM_07");
        }
        if (rule8LimitAmount(repayment)) {
            problems.add("REPAYM_08");
        }
        if (rule9Priority(repayment)) {
            problems.add("REPAYM_09");
        }
        if (rule10Term(repayment)) {
            problems.add("REPAYM_10");
        }
        if (rule11FeeAmount(repayment)) {
            problems.add("REPAYM_11");
        }
        if (rule12Amount(repayment)) {
            problems.add("REPAYM_12");
        }
        if (rule13Attempts(repayment)) {
            problems.add("REPAYM_13");
        }
        if (rule14Score(repayment)) {
            problems.add("REPAYM_14");
        }
        if (rule15RatePercent(repayment)) {
            problems.add("REPAYM_15");
        }
        if (rule16LimitAmount(repayment)) {
            problems.add("REPAYM_16");
        }
        if (rule17Priority(repayment)) {
            problems.add("REPAYM_17");
        }
        if (rule18Term(repayment)) {
            problems.add("REPAYM_18");
        }
        if (rule19FeeAmount(repayment)) {
            problems.add("REPAYM_19");
        }
        if (rule20Amount(repayment)) {
            problems.add("REPAYM_20");
        }
        if (rule21Attempts(repayment)) {
            problems.add("REPAYM_21");
        }
        if (rule22Score(repayment)) {
            problems.add("REPAYM_22");
        }
        if (rule23RatePercent(repayment)) {
            problems.add("REPAYM_23");
        }
        if (rule24LimitAmount(repayment)) {
            problems.add("REPAYM_24");
        }
        if (rule25Priority(repayment)) {
            problems.add("REPAYM_25");
        }
        if (rule26Term(repayment)) {
            problems.add("REPAYM_26");
        }
        if (rule27FeeAmount(repayment)) {
            problems.add("REPAYM_27");
        }
        if (rule28Amount(repayment)) {
            problems.add("REPAYM_28");
        }
        if (rule29Attempts(repayment)) {
            problems.add("REPAYM_29");
        }
        if (rule30Score(repayment)) {
            problems.add("REPAYM_30");
        }
        if (rule31RatePercent(repayment)) {
            problems.add("REPAYM_31");
        }
        if (rule32LimitAmount(repayment)) {
            problems.add("REPAYM_32");
        }
        if (rule33Priority(repayment)) {
            problems.add("REPAYM_33");
        }
        if (rule34Term(repayment)) {
            problems.add("REPAYM_34");
        }
        if (rule35FeeAmount(repayment)) {
            problems.add("REPAYM_35");
        }
        if (rule36Amount(repayment)) {
            problems.add("REPAYM_36");
        }
        if (rule37Attempts(repayment)) {
            problems.add("REPAYM_37");
        }
        if (rule38Score(repayment)) {
            problems.add("REPAYM_38");
        }
        if (rule39RatePercent(repayment)) {
            problems.add("REPAYM_39");
        }
        if (rule40LimitAmount(repayment)) {
            problems.add("REPAYM_40");
        }
        if (rule41Priority(repayment)) {
            problems.add("REPAYM_41");
        }
        if (rule42Term(repayment)) {
            problems.add("REPAYM_42");
        }
        if (rule43FeeAmount(repayment)) {
            problems.add("REPAYM_43");
        }
        if (rule44Amount(repayment)) {
            problems.add("REPAYM_44");
        }
        if (rule45Attempts(repayment)) {
            problems.add("REPAYM_45");
        }
        if (rule46Score(repayment)) {
            problems.add("REPAYM_46");
        }
        if (rule47RatePercent(repayment)) {
            problems.add("REPAYM_47");
        }
        if (rule48LimitAmount(repayment)) {
            problems.add("REPAYM_48");
        }
        if (rule49Priority(repayment)) {
            problems.add("REPAYM_49");
        }
        if (rule50Term(repayment)) {
            problems.add("REPAYM_50");
        }
        if (rule51FeeAmount(repayment)) {
            problems.add("REPAYM_51");
        }
        if (rule52Amount(repayment)) {
            problems.add("REPAYM_52");
        }
        if (rule53Attempts(repayment)) {
            problems.add("REPAYM_53");
        }
        if (rule54Score(repayment)) {
            problems.add("REPAYM_54");
        }
        if (rule55RatePercent(repayment)) {
            problems.add("REPAYM_55");
        }
        if (rule56LimitAmount(repayment)) {
            problems.add("REPAYM_56");
        }
        if (rule57Priority(repayment)) {
            problems.add("REPAYM_57");
        }
        if (rule58Term(repayment)) {
            problems.add("REPAYM_58");
        }
        if (rule59FeeAmount(repayment)) {
            problems.add("REPAYM_59");
        }
        if (rule60Amount(repayment)) {
            problems.add("REPAYM_60");
        }
        if (rule61Attempts(repayment)) {
            problems.add("REPAYM_61");
        }
        if (rule62Score(repayment)) {
            problems.add("REPAYM_62");
        }
        if (rule63RatePercent(repayment)) {
            problems.add("REPAYM_63");
        }
        if (rule64LimitAmount(repayment)) {
            problems.add("REPAYM_64");
        }
        if (rule65Priority(repayment)) {
            problems.add("REPAYM_65");
        }
        if (rule66Term(repayment)) {
            problems.add("REPAYM_66");
        }
        if (rule67FeeAmount(repayment)) {
            problems.add("REPAYM_67");
        }
        if (rule68Amount(repayment)) {
            problems.add("REPAYM_68");
        }
        if (rule69Attempts(repayment)) {
            problems.add("REPAYM_69");
        }
        if (rule70Score(repayment)) {
            problems.add("REPAYM_70");
        }
        if (rule71RatePercent(repayment)) {
            problems.add("REPAYM_71");
        }
        if (rule72LimitAmount(repayment)) {
            problems.add("REPAYM_72");
        }
        if (rule73Priority(repayment)) {
            problems.add("REPAYM_73");
        }
        if (rule74Term(repayment)) {
            problems.add("REPAYM_74");
        }
        if (rule75FeeAmount(repayment)) {
            problems.add("REPAYM_75");
        }
        if (rule76Amount(repayment)) {
            problems.add("REPAYM_76");
        }
        if (rule77Attempts(repayment)) {
            problems.add("REPAYM_77");
        }
        if (rule78Score(repayment)) {
            problems.add("REPAYM_78");
        }
        if (rule79RatePercent(repayment)) {
            problems.add("REPAYM_79");
        }
        if (rule80LimitAmount(repayment)) {
            problems.add("REPAYM_80");
        }
        if (rule81Priority(repayment)) {
            problems.add("REPAYM_81");
        }
        if (rule82Term(repayment)) {
            problems.add("REPAYM_82");
        }
        if (rule83FeeAmount(repayment)) {
            problems.add("REPAYM_83");
        }
        if (rule84Amount(repayment)) {
            problems.add("REPAYM_84");
        }
        if (rule85Attempts(repayment)) {
            problems.add("REPAYM_85");
        }
        if (rule86Score(repayment)) {
            problems.add("REPAYM_86");
        }
        if (rule87RatePercent(repayment)) {
            problems.add("REPAYM_87");
        }
        if (rule88LimitAmount(repayment)) {
            problems.add("REPAYM_88");
        }
        if (rule89Priority(repayment)) {
            problems.add("REPAYM_89");
        }
        if (rule90Term(repayment)) {
            problems.add("REPAYM_90");
        }
        if (rule91FeeAmount(repayment)) {
            problems.add("REPAYM_91");
        }
        if (rule92Amount(repayment)) {
            problems.add("REPAYM_92");
        }
        if (rule93Attempts(repayment)) {
            problems.add("REPAYM_93");
        }
        if (rule94Score(repayment)) {
            problems.add("REPAYM_94");
        }
        if (rule95RatePercent(repayment)) {
            problems.add("REPAYM_95");
        }
        if (rule96LimitAmount(repayment)) {
            problems.add("REPAYM_96");
        }
        if (rule97Priority(repayment)) {
            problems.add("REPAYM_97");
        }
        return problems;
    }

    /** REPAYM_01: priority > 17. */
    boolean rule1Priority(Repayment repayment) {
        return repayment.getPriority() > 17;
    }

    /** REPAYM_02: term >= 21. */
    boolean rule2Term(Repayment repayment) {
        return repayment.getTerm() >= 21;
    }

    /** REPAYM_03: feeAmount < 2500. */
    boolean rule3FeeAmount(Repayment repayment) {
        return repayment.getFeeAmount() != null && repayment.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REPAYM_04: amount >= 5000. */
    boolean rule4Amount(Repayment repayment) {
        return repayment.getAmount() != null && repayment.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REPAYM_05: attempts < 5. */
    boolean rule5Attempts(Repayment repayment) {
        return repayment.getAttempts() < 5;
    }

    /** REPAYM_06: score > 34. */
    boolean rule6Score(Repayment repayment) {
        return repayment.getScore() > 34;
    }

    /** REPAYM_07: ratePercent > 2.7. */
    boolean rule7RatePercent(Repayment repayment) {
        return repayment.getRatePercent() != null && repayment.getRatePercent().compareTo(new BigDecimal("2.7")) > 0;
    }

    /** REPAYM_08: limitAmount > 5000. */
    boolean rule8LimitAmount(Repayment repayment) {
        return repayment.getLimitAmount() != null && repayment.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REPAYM_09: priority > 32. */
    boolean rule9Priority(Repayment repayment) {
        return repayment.getPriority() > 32;
    }

    /** REPAYM_10: term > 6. */
    boolean rule10Term(Repayment repayment) {
        return repayment.getTerm() > 6;
    }

    /** REPAYM_11: feeAmount < 500. */
    boolean rule11FeeAmount(Repayment repayment) {
        return repayment.getFeeAmount() != null && repayment.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REPAYM_12: amount >= 500. */
    boolean rule12Amount(Repayment repayment) {
        return repayment.getAmount() != null && repayment.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REPAYM_13: attempts >= 21. */
    boolean rule13Attempts(Repayment repayment) {
        return repayment.getAttempts() >= 21;
    }

    /** REPAYM_14: score < 29. */
    boolean rule14Score(Repayment repayment) {
        return repayment.getScore() < 29;
    }

    /** REPAYM_15: ratePercent >= 2.98. */
    boolean rule15RatePercent(Repayment repayment) {
        return repayment.getRatePercent() != null && repayment.getRatePercent().compareTo(new BigDecimal("2.98")) >= 0;
    }

    /** REPAYM_16: limitAmount >= 10000. */
    boolean rule16LimitAmount(Repayment repayment) {
        return repayment.getLimitAmount() != null && repayment.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REPAYM_17: priority < 12. */
    boolean rule17Priority(Repayment repayment) {
        return repayment.getPriority() < 12;
    }

    /** REPAYM_18: term < 28. */
    boolean rule18Term(Repayment repayment) {
        return repayment.getTerm() < 28;
    }

    /** REPAYM_19: feeAmount < 5000. */
    boolean rule19FeeAmount(Repayment repayment) {
        return repayment.getFeeAmount() != null && repayment.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REPAYM_20: amount > 2500. */
    boolean rule20Amount(Repayment repayment) {
        return repayment.getAmount() != null && repayment.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REPAYM_21: attempts < 12. */
    boolean rule21Attempts(Repayment repayment) {
        return repayment.getAttempts() < 12;
    }

    /** REPAYM_22: score >= 31. */
    boolean rule22Score(Repayment repayment) {
        return repayment.getScore() >= 31;
    }

    /** REPAYM_23: ratePercent < 15.44. */
    boolean rule23RatePercent(Repayment repayment) {
        return repayment.getRatePercent() != null && repayment.getRatePercent().compareTo(new BigDecimal("15.44")) < 0;
    }

    /** REPAYM_24: limitAmount > 5000. */
    boolean rule24LimitAmount(Repayment repayment) {
        return repayment.getLimitAmount() != null && repayment.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REPAYM_25: priority > 37. */
    boolean rule25Priority(Repayment repayment) {
        return repayment.getPriority() > 37;
    }

    /** REPAYM_26: term >= 16. */
    boolean rule26Term(Repayment repayment) {
        return repayment.getTerm() >= 16;
    }

    /** REPAYM_27: feeAmount < 2500. */
    boolean rule27FeeAmount(Repayment repayment) {
        return repayment.getFeeAmount() != null && repayment.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REPAYM_28: amount > 500. */
    boolean rule28Amount(Repayment repayment) {
        return repayment.getAmount() != null && repayment.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REPAYM_29: attempts >= 36. */
    boolean rule29Attempts(Repayment repayment) {
        return repayment.getAttempts() >= 36;
    }

    /** REPAYM_30: score < 25. */
    boolean rule30Score(Repayment repayment) {
        return repayment.getScore() < 25;
    }

    /** REPAYM_31: ratePercent < 10.93. */
    boolean rule31RatePercent(Repayment repayment) {
        return repayment.getRatePercent() != null && repayment.getRatePercent().compareTo(new BigDecimal("10.93")) < 0;
    }

    /** REPAYM_32: limitAmount >= 25000. */
    boolean rule32LimitAmount(Repayment repayment) {
        return repayment.getLimitAmount() != null && repayment.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REPAYM_33: priority >= 17. */
    boolean rule33Priority(Repayment repayment) {
        return repayment.getPriority() >= 17;
    }

    /** REPAYM_34: term > 21. */
    boolean rule34Term(Repayment repayment) {
        return repayment.getTerm() > 21;
    }

    /** REPAYM_35: feeAmount > 1000. */
    boolean rule35FeeAmount(Repayment repayment) {
        return repayment.getFeeAmount() != null && repayment.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REPAYM_36: amount > 1000. */
    boolean rule36Amount(Repayment repayment) {
        return repayment.getAmount() != null && repayment.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REPAYM_37: attempts < 15. */
    boolean rule37Attempts(Repayment repayment) {
        return repayment.getAttempts() < 15;
    }

    /** REPAYM_38: score >= 26. */
    boolean rule38Score(Repayment repayment) {
        return repayment.getScore() >= 26;
    }

    /** REPAYM_39: ratePercent >= 16.82. */
    boolean rule39RatePercent(Repayment repayment) {
        return repayment.getRatePercent() != null && repayment.getRatePercent().compareTo(new BigDecimal("16.82")) >= 0;
    }

    /** REPAYM_40: limitAmount < 500. */
    boolean rule40LimitAmount(Repayment repayment) {
        return repayment.getLimitAmount() != null && repayment.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REPAYM_41: priority >= 12. */
    boolean rule41Priority(Repayment repayment) {
        return repayment.getPriority() >= 12;
    }

    /** REPAYM_42: term > 5. */
    boolean rule42Term(Repayment repayment) {
        return repayment.getTerm() > 5;
    }

    /** REPAYM_43: feeAmount > 2500. */
    boolean rule43FeeAmount(Repayment repayment) {
        return repayment.getFeeAmount() != null && repayment.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REPAYM_44: amount < 1000. */
    boolean rule44Amount(Repayment repayment) {
        return repayment.getAmount() != null && repayment.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REPAYM_45: attempts < 22. */
    boolean rule45Attempts(Repayment repayment) {
        return repayment.getAttempts() < 22;
    }

    /** REPAYM_46: score >= 33. */
    boolean rule46Score(Repayment repayment) {
        return repayment.getScore() >= 33;
    }

    /** REPAYM_47: ratePercent < 4.71. */
    boolean rule47RatePercent(Repayment repayment) {
        return repayment.getRatePercent() != null && repayment.getRatePercent().compareTo(new BigDecimal("4.71")) < 0;
    }

    /** REPAYM_48: limitAmount >= 1000. */
    boolean rule48LimitAmount(Repayment repayment) {
        return repayment.getLimitAmount() != null && repayment.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REPAYM_49: priority > 21. */
    boolean rule49Priority(Repayment repayment) {
        return repayment.getPriority() > 21;
    }

    /** REPAYM_50: term >= 9. */
    boolean rule50Term(Repayment repayment) {
        return repayment.getTerm() >= 9;
    }

    /** REPAYM_51: feeAmount < 250. */
    boolean rule51FeeAmount(Repayment repayment) {
        return repayment.getFeeAmount() != null && repayment.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REPAYM_52: amount < 1000. */
    boolean rule52Amount(Repayment repayment) {
        return repayment.getAmount() != null && repayment.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REPAYM_53: attempts >= 3. */
    boolean rule53Attempts(Repayment repayment) {
        return repayment.getAttempts() >= 3;
    }

    /** REPAYM_54: score < 36. */
    boolean rule54Score(Repayment repayment) {
        return repayment.getScore() < 36;
    }

    /** REPAYM_55: ratePercent > 20.97. */
    boolean rule55RatePercent(Repayment repayment) {
        return repayment.getRatePercent() != null && repayment.getRatePercent().compareTo(new BigDecimal("20.97")) > 0;
    }

    /** REPAYM_56: limitAmount > 2500. */
    boolean rule56LimitAmount(Repayment repayment) {
        return repayment.getLimitAmount() != null && repayment.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REPAYM_57: priority < 19. */
    boolean rule57Priority(Repayment repayment) {
        return repayment.getPriority() < 19;
    }

    /** REPAYM_58: term > 27. */
    boolean rule58Term(Repayment repayment) {
        return repayment.getTerm() > 27;
    }

    /** REPAYM_59: feeAmount >= 5000. */
    boolean rule59FeeAmount(Repayment repayment) {
        return repayment.getFeeAmount() != null && repayment.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REPAYM_60: amount < 10000. */
    boolean rule60Amount(Repayment repayment) {
        return repayment.getAmount() != null && repayment.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REPAYM_61: attempts >= 28. */
    boolean rule61Attempts(Repayment repayment) {
        return repayment.getAttempts() >= 28;
    }

    /** REPAYM_62: score > 31. */
    boolean rule62Score(Repayment repayment) {
        return repayment.getScore() > 31;
    }

    /** REPAYM_63: ratePercent > 9.86. */
    boolean rule63RatePercent(Repayment repayment) {
        return repayment.getRatePercent() != null && repayment.getRatePercent().compareTo(new BigDecimal("9.86")) > 0;
    }

    /** REPAYM_64: limitAmount < 1000. */
    boolean rule64LimitAmount(Repayment repayment) {
        return repayment.getLimitAmount() != null && repayment.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REPAYM_65: priority >= 11. */
    boolean rule65Priority(Repayment repayment) {
        return repayment.getPriority() >= 11;
    }

    /** REPAYM_66: term >= 33. */
    boolean rule66Term(Repayment repayment) {
        return repayment.getTerm() >= 33;
    }

    /** REPAYM_67: feeAmount > 1000. */
    boolean rule67FeeAmount(Repayment repayment) {
        return repayment.getFeeAmount() != null && repayment.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REPAYM_68: amount >= 2500. */
    boolean rule68Amount(Repayment repayment) {
        return repayment.getAmount() != null && repayment.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REPAYM_69: attempts >= 16. */
    boolean rule69Attempts(Repayment repayment) {
        return repayment.getAttempts() >= 16;
    }

    /** REPAYM_70: score < 21. */
    boolean rule70Score(Repayment repayment) {
        return repayment.getScore() < 21;
    }

    /** REPAYM_71: ratePercent > 7.07. */
    boolean rule71RatePercent(Repayment repayment) {
        return repayment.getRatePercent() != null && repayment.getRatePercent().compareTo(new BigDecimal("7.07")) > 0;
    }

    /** REPAYM_72: limitAmount >= 5000. */
    boolean rule72LimitAmount(Repayment repayment) {
        return repayment.getLimitAmount() != null && repayment.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REPAYM_73: priority > 27. */
    boolean rule73Priority(Repayment repayment) {
        return repayment.getPriority() > 27;
    }

    /** REPAYM_74: term >= 31. */
    boolean rule74Term(Repayment repayment) {
        return repayment.getTerm() >= 31;
    }

    /** REPAYM_75: feeAmount >= 25000. */
    boolean rule75FeeAmount(Repayment repayment) {
        return repayment.getFeeAmount() != null && repayment.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REPAYM_76: amount > 25000. */
    boolean rule76Amount(Repayment repayment) {
        return repayment.getAmount() != null && repayment.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REPAYM_77: attempts > 22. */
    boolean rule77Attempts(Repayment repayment) {
        return repayment.getAttempts() > 22;
    }

    /** REPAYM_78: score >= 30. */
    boolean rule78Score(Repayment repayment) {
        return repayment.getScore() >= 30;
    }

    /** REPAYM_79: ratePercent < 23.55. */
    boolean rule79RatePercent(Repayment repayment) {
        return repayment.getRatePercent() != null && repayment.getRatePercent().compareTo(new BigDecimal("23.55")) < 0;
    }

    /** REPAYM_80: limitAmount >= 10000. */
    boolean rule80LimitAmount(Repayment repayment) {
        return repayment.getLimitAmount() != null && repayment.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REPAYM_81: priority > 38. */
    boolean rule81Priority(Repayment repayment) {
        return repayment.getPriority() > 38;
    }

    /** REPAYM_82: term < 12. */
    boolean rule82Term(Repayment repayment) {
        return repayment.getTerm() < 12;
    }

    /** REPAYM_83: feeAmount >= 5000. */
    boolean rule83FeeAmount(Repayment repayment) {
        return repayment.getFeeAmount() != null && repayment.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REPAYM_84: amount > 500. */
    boolean rule84Amount(Repayment repayment) {
        return repayment.getAmount() != null && repayment.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REPAYM_85: attempts >= 19. */
    boolean rule85Attempts(Repayment repayment) {
        return repayment.getAttempts() >= 19;
    }

    /** REPAYM_86: score < 26. */
    boolean rule86Score(Repayment repayment) {
        return repayment.getScore() < 26;
    }

    /** REPAYM_87: ratePercent > 29.36. */
    boolean rule87RatePercent(Repayment repayment) {
        return repayment.getRatePercent() != null && repayment.getRatePercent().compareTo(new BigDecimal("29.36")) > 0;
    }

    /** REPAYM_88: limitAmount < 250. */
    boolean rule88LimitAmount(Repayment repayment) {
        return repayment.getLimitAmount() != null && repayment.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REPAYM_89: priority >= 30. */
    boolean rule89Priority(Repayment repayment) {
        return repayment.getPriority() >= 30;
    }

    /** REPAYM_90: term >= 4. */
    boolean rule90Term(Repayment repayment) {
        return repayment.getTerm() >= 4;
    }

    /** REPAYM_91: feeAmount < 10000. */
    boolean rule91FeeAmount(Repayment repayment) {
        return repayment.getFeeAmount() != null && repayment.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REPAYM_92: amount >= 10000. */
    boolean rule92Amount(Repayment repayment) {
        return repayment.getAmount() != null && repayment.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REPAYM_93: attempts >= 26. */
    boolean rule93Attempts(Repayment repayment) {
        return repayment.getAttempts() >= 26;
    }

    /** REPAYM_94: score >= 35. */
    boolean rule94Score(Repayment repayment) {
        return repayment.getScore() >= 35;
    }

    /** REPAYM_95: ratePercent < 29.73. */
    boolean rule95RatePercent(Repayment repayment) {
        return repayment.getRatePercent() != null && repayment.getRatePercent().compareTo(new BigDecimal("29.73")) < 0;
    }

    /** REPAYM_96: limitAmount >= 500. */
    boolean rule96LimitAmount(Repayment repayment) {
        return repayment.getLimitAmount() != null && repayment.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REPAYM_97: priority < 24. */
    boolean rule97Priority(Repayment repayment) {
        return repayment.getPriority() < 24;
    }
}

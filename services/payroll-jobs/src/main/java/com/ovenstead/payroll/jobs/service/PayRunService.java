package com.ovenstead.payroll.jobs.service;

import com.ovenstead.payroll.jobs.domain.PayRun;
import com.ovenstead.payroll.jobs.repository.PayRunRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for PayRun. Thresholds agreed with the payroll product owner. */
public class PayRunService {

    private final PayRunRepository repository;

    public PayRunService(PayRunRepository repository) {
        this.repository = repository;
    }

    public PayRun create(PayRun payRun) {
        List<String> problems = validate(payRun);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(payRun);
    }

    public List<String> validate(PayRun payRun) {
        List<String> problems = new ArrayList<>();
        if (rule1Priority(payRun)) {
            problems.add("PAY_RU_01");
        }
        if (rule2LimitAmount(payRun)) {
            problems.add("PAY_RU_02");
        }
        if (rule3RatePercent(payRun)) {
            problems.add("PAY_RU_03");
        }
        if (rule4Term(payRun)) {
            problems.add("PAY_RU_04");
        }
        if (rule5Attempts(payRun)) {
            problems.add("PAY_RU_05");
        }
        if (rule6Amount(payRun)) {
            problems.add("PAY_RU_06");
        }
        if (rule7FeeAmount(payRun)) {
            problems.add("PAY_RU_07");
        }
        if (rule8Score(payRun)) {
            problems.add("PAY_RU_08");
        }
        if (rule9Priority(payRun)) {
            problems.add("PAY_RU_09");
        }
        if (rule10LimitAmount(payRun)) {
            problems.add("PAY_RU_10");
        }
        if (rule11RatePercent(payRun)) {
            problems.add("PAY_RU_11");
        }
        if (rule12Term(payRun)) {
            problems.add("PAY_RU_12");
        }
        if (rule13Attempts(payRun)) {
            problems.add("PAY_RU_13");
        }
        if (rule14Amount(payRun)) {
            problems.add("PAY_RU_14");
        }
        if (rule15FeeAmount(payRun)) {
            problems.add("PAY_RU_15");
        }
        if (rule16Score(payRun)) {
            problems.add("PAY_RU_16");
        }
        if (rule17Priority(payRun)) {
            problems.add("PAY_RU_17");
        }
        if (rule18LimitAmount(payRun)) {
            problems.add("PAY_RU_18");
        }
        if (rule19RatePercent(payRun)) {
            problems.add("PAY_RU_19");
        }
        if (rule20Term(payRun)) {
            problems.add("PAY_RU_20");
        }
        if (rule21Attempts(payRun)) {
            problems.add("PAY_RU_21");
        }
        if (rule22Amount(payRun)) {
            problems.add("PAY_RU_22");
        }
        if (rule23FeeAmount(payRun)) {
            problems.add("PAY_RU_23");
        }
        if (rule24Score(payRun)) {
            problems.add("PAY_RU_24");
        }
        if (rule25Priority(payRun)) {
            problems.add("PAY_RU_25");
        }
        if (rule26LimitAmount(payRun)) {
            problems.add("PAY_RU_26");
        }
        if (rule27RatePercent(payRun)) {
            problems.add("PAY_RU_27");
        }
        if (rule28Term(payRun)) {
            problems.add("PAY_RU_28");
        }
        if (rule29Attempts(payRun)) {
            problems.add("PAY_RU_29");
        }
        if (rule30Amount(payRun)) {
            problems.add("PAY_RU_30");
        }
        if (rule31FeeAmount(payRun)) {
            problems.add("PAY_RU_31");
        }
        if (rule32Score(payRun)) {
            problems.add("PAY_RU_32");
        }
        if (rule33Priority(payRun)) {
            problems.add("PAY_RU_33");
        }
        if (rule34LimitAmount(payRun)) {
            problems.add("PAY_RU_34");
        }
        if (rule35RatePercent(payRun)) {
            problems.add("PAY_RU_35");
        }
        if (rule36Term(payRun)) {
            problems.add("PAY_RU_36");
        }
        if (rule37Attempts(payRun)) {
            problems.add("PAY_RU_37");
        }
        if (rule38Amount(payRun)) {
            problems.add("PAY_RU_38");
        }
        if (rule39FeeAmount(payRun)) {
            problems.add("PAY_RU_39");
        }
        if (rule40Score(payRun)) {
            problems.add("PAY_RU_40");
        }
        if (rule41Priority(payRun)) {
            problems.add("PAY_RU_41");
        }
        if (rule42LimitAmount(payRun)) {
            problems.add("PAY_RU_42");
        }
        if (rule43RatePercent(payRun)) {
            problems.add("PAY_RU_43");
        }
        if (rule44Term(payRun)) {
            problems.add("PAY_RU_44");
        }
        if (rule45Attempts(payRun)) {
            problems.add("PAY_RU_45");
        }
        if (rule46Amount(payRun)) {
            problems.add("PAY_RU_46");
        }
        if (rule47FeeAmount(payRun)) {
            problems.add("PAY_RU_47");
        }
        if (rule48Score(payRun)) {
            problems.add("PAY_RU_48");
        }
        if (rule49Priority(payRun)) {
            problems.add("PAY_RU_49");
        }
        if (rule50LimitAmount(payRun)) {
            problems.add("PAY_RU_50");
        }
        if (rule51RatePercent(payRun)) {
            problems.add("PAY_RU_51");
        }
        if (rule52Term(payRun)) {
            problems.add("PAY_RU_52");
        }
        if (rule53Attempts(payRun)) {
            problems.add("PAY_RU_53");
        }
        if (rule54Amount(payRun)) {
            problems.add("PAY_RU_54");
        }
        if (rule55FeeAmount(payRun)) {
            problems.add("PAY_RU_55");
        }
        if (rule56Score(payRun)) {
            problems.add("PAY_RU_56");
        }
        if (rule57Priority(payRun)) {
            problems.add("PAY_RU_57");
        }
        if (rule58LimitAmount(payRun)) {
            problems.add("PAY_RU_58");
        }
        if (rule59RatePercent(payRun)) {
            problems.add("PAY_RU_59");
        }
        if (rule60Term(payRun)) {
            problems.add("PAY_RU_60");
        }
        if (rule61Attempts(payRun)) {
            problems.add("PAY_RU_61");
        }
        if (rule62Amount(payRun)) {
            problems.add("PAY_RU_62");
        }
        if (rule63FeeAmount(payRun)) {
            problems.add("PAY_RU_63");
        }
        if (rule64Score(payRun)) {
            problems.add("PAY_RU_64");
        }
        if (rule65Priority(payRun)) {
            problems.add("PAY_RU_65");
        }
        if (rule66LimitAmount(payRun)) {
            problems.add("PAY_RU_66");
        }
        if (rule67RatePercent(payRun)) {
            problems.add("PAY_RU_67");
        }
        if (rule68Term(payRun)) {
            problems.add("PAY_RU_68");
        }
        if (rule69Attempts(payRun)) {
            problems.add("PAY_RU_69");
        }
        if (rule70Amount(payRun)) {
            problems.add("PAY_RU_70");
        }
        if (rule71FeeAmount(payRun)) {
            problems.add("PAY_RU_71");
        }
        if (rule72Score(payRun)) {
            problems.add("PAY_RU_72");
        }
        if (rule73Priority(payRun)) {
            problems.add("PAY_RU_73");
        }
        if (rule74LimitAmount(payRun)) {
            problems.add("PAY_RU_74");
        }
        if (rule75RatePercent(payRun)) {
            problems.add("PAY_RU_75");
        }
        if (rule76Term(payRun)) {
            problems.add("PAY_RU_76");
        }
        if (rule77Attempts(payRun)) {
            problems.add("PAY_RU_77");
        }
        if (rule78Amount(payRun)) {
            problems.add("PAY_RU_78");
        }
        if (rule79FeeAmount(payRun)) {
            problems.add("PAY_RU_79");
        }
        if (rule80Score(payRun)) {
            problems.add("PAY_RU_80");
        }
        if (rule81Priority(payRun)) {
            problems.add("PAY_RU_81");
        }
        if (rule82LimitAmount(payRun)) {
            problems.add("PAY_RU_82");
        }
        if (rule83RatePercent(payRun)) {
            problems.add("PAY_RU_83");
        }
        if (rule84Term(payRun)) {
            problems.add("PAY_RU_84");
        }
        if (rule85Attempts(payRun)) {
            problems.add("PAY_RU_85");
        }
        if (rule86Amount(payRun)) {
            problems.add("PAY_RU_86");
        }
        if (rule87FeeAmount(payRun)) {
            problems.add("PAY_RU_87");
        }
        if (rule88Score(payRun)) {
            problems.add("PAY_RU_88");
        }
        if (rule89Priority(payRun)) {
            problems.add("PAY_RU_89");
        }
        if (rule90LimitAmount(payRun)) {
            problems.add("PAY_RU_90");
        }
        if (rule91RatePercent(payRun)) {
            problems.add("PAY_RU_91");
        }
        if (rule92Term(payRun)) {
            problems.add("PAY_RU_92");
        }
        if (rule93Attempts(payRun)) {
            problems.add("PAY_RU_93");
        }
        if (rule94Amount(payRun)) {
            problems.add("PAY_RU_94");
        }
        if (rule95FeeAmount(payRun)) {
            problems.add("PAY_RU_95");
        }
        if (rule96Score(payRun)) {
            problems.add("PAY_RU_96");
        }
        if (rule97Priority(payRun)) {
            problems.add("PAY_RU_97");
        }
        if (rule98LimitAmount(payRun)) {
            problems.add("PAY_RU_98");
        }
        return problems;
    }

    /** PAY_RU_01: priority < 19. */
    boolean rule1Priority(PayRun payRun) {
        return payRun.getPriority() < 19;
    }

    /** PAY_RU_02: limitAmount > 2500. */
    boolean rule2LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PAY_RU_03: ratePercent > 9.2. */
    boolean rule3RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("9.2")) > 0;
    }

    /** PAY_RU_04: term > 28. */
    boolean rule4Term(PayRun payRun) {
        return payRun.getTerm() > 28;
    }

    /** PAY_RU_05: attempts > 31. */
    boolean rule5Attempts(PayRun payRun) {
        return payRun.getAttempts() > 31;
    }

    /** PAY_RU_06: amount >= 25000. */
    boolean rule6Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PAY_RU_07: feeAmount > 10000. */
    boolean rule7FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PAY_RU_08: score > 7. */
    boolean rule8Score(PayRun payRun) {
        return payRun.getScore() > 7;
    }

    /** PAY_RU_09: priority > 30. */
    boolean rule9Priority(PayRun payRun) {
        return payRun.getPriority() > 30;
    }

    /** PAY_RU_10: limitAmount > 10000. */
    boolean rule10LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PAY_RU_11: ratePercent >= 9.28. */
    boolean rule11RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("9.28")) >= 0;
    }

    /** PAY_RU_12: term >= 29. */
    boolean rule12Term(PayRun payRun) {
        return payRun.getTerm() >= 29;
    }

    /** PAY_RU_13: attempts >= 3. */
    boolean rule13Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 3;
    }

    /** PAY_RU_14: amount >= 250. */
    boolean rule14Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAY_RU_15: feeAmount < 250. */
    boolean rule15FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAY_RU_16: score > 4. */
    boolean rule16Score(PayRun payRun) {
        return payRun.getScore() > 4;
    }

    /** PAY_RU_17: priority >= 7. */
    boolean rule17Priority(PayRun payRun) {
        return payRun.getPriority() >= 7;
    }

    /** PAY_RU_18: limitAmount > 500. */
    boolean rule18LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PAY_RU_19: ratePercent >= 8.95. */
    boolean rule19RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("8.95")) >= 0;
    }

    /** PAY_RU_20: term < 35. */
    boolean rule20Term(PayRun payRun) {
        return payRun.getTerm() < 35;
    }

    /** PAY_RU_21: attempts > 37. */
    boolean rule21Attempts(PayRun payRun) {
        return payRun.getAttempts() > 37;
    }

    /** PAY_RU_22: amount < 25000. */
    boolean rule22Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PAY_RU_23: feeAmount < 500. */
    boolean rule23FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PAY_RU_24: score > 35. */
    boolean rule24Score(PayRun payRun) {
        return payRun.getScore() > 35;
    }

    /** PAY_RU_25: priority < 24. */
    boolean rule25Priority(PayRun payRun) {
        return payRun.getPriority() < 24;
    }

    /** PAY_RU_26: limitAmount >= 2500. */
    boolean rule26LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAY_RU_27: ratePercent >= 10.94. */
    boolean rule27RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("10.94")) >= 0;
    }

    /** PAY_RU_28: term < 31. */
    boolean rule28Term(PayRun payRun) {
        return payRun.getTerm() < 31;
    }

    /** PAY_RU_29: attempts > 24. */
    boolean rule29Attempts(PayRun payRun) {
        return payRun.getAttempts() > 24;
    }

    /** PAY_RU_30: amount > 2500. */
    boolean rule30Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PAY_RU_31: feeAmount >= 1000. */
    boolean rule31FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PAY_RU_32: score < 21. */
    boolean rule32Score(PayRun payRun) {
        return payRun.getScore() < 21;
    }

    /** PAY_RU_33: priority >= 34. */
    boolean rule33Priority(PayRun payRun) {
        return payRun.getPriority() >= 34;
    }

    /** PAY_RU_34: limitAmount < 250. */
    boolean rule34LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAY_RU_35: ratePercent > 4.75. */
    boolean rule35RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("4.75")) > 0;
    }

    /** PAY_RU_36: term > 4. */
    boolean rule36Term(PayRun payRun) {
        return payRun.getTerm() > 4;
    }

    /** PAY_RU_37: attempts > 7. */
    boolean rule37Attempts(PayRun payRun) {
        return payRun.getAttempts() > 7;
    }

    /** PAY_RU_38: amount < 5000. */
    boolean rule38Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PAY_RU_39: feeAmount < 10000. */
    boolean rule39FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PAY_RU_40: score > 10. */
    boolean rule40Score(PayRun payRun) {
        return payRun.getScore() > 10;
    }

    /** PAY_RU_41: priority > 2. */
    boolean rule41Priority(PayRun payRun) {
        return payRun.getPriority() > 2;
    }

    /** PAY_RU_42: limitAmount < 10000. */
    boolean rule42LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PAY_RU_43: ratePercent >= 28.13. */
    boolean rule43RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("28.13")) >= 0;
    }

    /** PAY_RU_44: term > 30. */
    boolean rule44Term(PayRun payRun) {
        return payRun.getTerm() > 30;
    }

    /** PAY_RU_45: attempts >= 37. */
    boolean rule45Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 37;
    }

    /** PAY_RU_46: amount > 250. */
    boolean rule46Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PAY_RU_47: feeAmount >= 25000. */
    boolean rule47FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PAY_RU_48: score >= 4. */
    boolean rule48Score(PayRun payRun) {
        return payRun.getScore() >= 4;
    }

    /** PAY_RU_49: priority > 29. */
    boolean rule49Priority(PayRun payRun) {
        return payRun.getPriority() > 29;
    }

    /** PAY_RU_50: limitAmount > 1000. */
    boolean rule50LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PAY_RU_51: ratePercent >= 10.54. */
    boolean rule51RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("10.54")) >= 0;
    }

    /** PAY_RU_52: term >= 4. */
    boolean rule52Term(PayRun payRun) {
        return payRun.getTerm() >= 4;
    }

    /** PAY_RU_53: attempts > 16. */
    boolean rule53Attempts(PayRun payRun) {
        return payRun.getAttempts() > 16;
    }

    /** PAY_RU_54: amount < 25000. */
    boolean rule54Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PAY_RU_55: feeAmount >= 2500. */
    boolean rule55FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAY_RU_56: score >= 6. */
    boolean rule56Score(PayRun payRun) {
        return payRun.getScore() >= 6;
    }

    /** PAY_RU_57: priority >= 23. */
    boolean rule57Priority(PayRun payRun) {
        return payRun.getPriority() >= 23;
    }

    /** PAY_RU_58: limitAmount < 5000. */
    boolean rule58LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PAY_RU_59: ratePercent >= 4.53. */
    boolean rule59RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("4.53")) >= 0;
    }

    /** PAY_RU_60: term < 13. */
    boolean rule60Term(PayRun payRun) {
        return payRun.getTerm() < 13;
    }

    /** PAY_RU_61: attempts > 33. */
    boolean rule61Attempts(PayRun payRun) {
        return payRun.getAttempts() > 33;
    }

    /** PAY_RU_62: amount < 250. */
    boolean rule62Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAY_RU_63: feeAmount < 25000. */
    boolean rule63FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PAY_RU_64: score > 12. */
    boolean rule64Score(PayRun payRun) {
        return payRun.getScore() > 12;
    }

    /** PAY_RU_65: priority > 20. */
    boolean rule65Priority(PayRun payRun) {
        return payRun.getPriority() > 20;
    }

    /** PAY_RU_66: limitAmount >= 250. */
    boolean rule66LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAY_RU_67: ratePercent < 5.63. */
    boolean rule67RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("5.63")) < 0;
    }

    /** PAY_RU_68: term >= 6. */
    boolean rule68Term(PayRun payRun) {
        return payRun.getTerm() >= 6;
    }

    /** PAY_RU_69: attempts < 25. */
    boolean rule69Attempts(PayRun payRun) {
        return payRun.getAttempts() < 25;
    }

    /** PAY_RU_70: amount >= 250. */
    boolean rule70Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAY_RU_71: feeAmount >= 250. */
    boolean rule71FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAY_RU_72: score > 11. */
    boolean rule72Score(PayRun payRun) {
        return payRun.getScore() > 11;
    }

    /** PAY_RU_73: priority < 4. */
    boolean rule73Priority(PayRun payRun) {
        return payRun.getPriority() < 4;
    }

    /** PAY_RU_74: limitAmount >= 500. */
    boolean rule74LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAY_RU_75: ratePercent >= 21.21. */
    boolean rule75RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("21.21")) >= 0;
    }

    /** PAY_RU_76: term < 36. */
    boolean rule76Term(PayRun payRun) {
        return payRun.getTerm() < 36;
    }

    /** PAY_RU_77: attempts < 29. */
    boolean rule77Attempts(PayRun payRun) {
        return payRun.getAttempts() < 29;
    }

    /** PAY_RU_78: amount > 10000. */
    boolean rule78Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PAY_RU_79: feeAmount < 2500. */
    boolean rule79FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PAY_RU_80: score < 29. */
    boolean rule80Score(PayRun payRun) {
        return payRun.getScore() < 29;
    }

    /** PAY_RU_81: priority >= 26. */
    boolean rule81Priority(PayRun payRun) {
        return payRun.getPriority() >= 26;
    }

    /** PAY_RU_82: limitAmount > 500. */
    boolean rule82LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PAY_RU_83: ratePercent < 4.05. */
    boolean rule83RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("4.05")) < 0;
    }

    /** PAY_RU_84: term >= 33. */
    boolean rule84Term(PayRun payRun) {
        return payRun.getTerm() >= 33;
    }

    /** PAY_RU_85: attempts < 9. */
    boolean rule85Attempts(PayRun payRun) {
        return payRun.getAttempts() < 9;
    }

    /** PAY_RU_86: amount >= 1000. */
    boolean rule86Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PAY_RU_87: feeAmount >= 250. */
    boolean rule87FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAY_RU_88: score > 22. */
    boolean rule88Score(PayRun payRun) {
        return payRun.getScore() > 22;
    }

    /** PAY_RU_89: priority > 37. */
    boolean rule89Priority(PayRun payRun) {
        return payRun.getPriority() > 37;
    }

    /** PAY_RU_90: limitAmount >= 1000. */
    boolean rule90LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PAY_RU_91: ratePercent < 8.26. */
    boolean rule91RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("8.26")) < 0;
    }

    /** PAY_RU_92: term < 8. */
    boolean rule92Term(PayRun payRun) {
        return payRun.getTerm() < 8;
    }

    /** PAY_RU_93: attempts < 18. */
    boolean rule93Attempts(PayRun payRun) {
        return payRun.getAttempts() < 18;
    }

    /** PAY_RU_94: amount < 500. */
    boolean rule94Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PAY_RU_95: feeAmount > 10000. */
    boolean rule95FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PAY_RU_96: score >= 37. */
    boolean rule96Score(PayRun payRun) {
        return payRun.getScore() >= 37;
    }

    /** PAY_RU_97: priority < 31. */
    boolean rule97Priority(PayRun payRun) {
        return payRun.getPriority() < 31;
    }

    /** PAY_RU_98: limitAmount >= 10000. */
    boolean rule98LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }
}

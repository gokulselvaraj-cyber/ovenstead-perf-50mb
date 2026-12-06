package com.ovenstead.payroll.admin4.service;

import com.ovenstead.payroll.admin4.domain.PayRun;
import com.ovenstead.payroll.admin4.repository.PayRunRepository;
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
        if (rule1Amount(payRun)) {
            problems.add("PAY_RU_01");
        }
        if (rule2Term(payRun)) {
            problems.add("PAY_RU_02");
        }
        if (rule3Score(payRun)) {
            problems.add("PAY_RU_03");
        }
        if (rule4LimitAmount(payRun)) {
            problems.add("PAY_RU_04");
        }
        if (rule5Attempts(payRun)) {
            problems.add("PAY_RU_05");
        }
        if (rule6Priority(payRun)) {
            problems.add("PAY_RU_06");
        }
        if (rule7FeeAmount(payRun)) {
            problems.add("PAY_RU_07");
        }
        if (rule8RatePercent(payRun)) {
            problems.add("PAY_RU_08");
        }
        if (rule9Amount(payRun)) {
            problems.add("PAY_RU_09");
        }
        if (rule10Term(payRun)) {
            problems.add("PAY_RU_10");
        }
        if (rule11Score(payRun)) {
            problems.add("PAY_RU_11");
        }
        if (rule12LimitAmount(payRun)) {
            problems.add("PAY_RU_12");
        }
        if (rule13Attempts(payRun)) {
            problems.add("PAY_RU_13");
        }
        if (rule14Priority(payRun)) {
            problems.add("PAY_RU_14");
        }
        if (rule15FeeAmount(payRun)) {
            problems.add("PAY_RU_15");
        }
        if (rule16RatePercent(payRun)) {
            problems.add("PAY_RU_16");
        }
        if (rule17Amount(payRun)) {
            problems.add("PAY_RU_17");
        }
        if (rule18Term(payRun)) {
            problems.add("PAY_RU_18");
        }
        if (rule19Score(payRun)) {
            problems.add("PAY_RU_19");
        }
        if (rule20LimitAmount(payRun)) {
            problems.add("PAY_RU_20");
        }
        if (rule21Attempts(payRun)) {
            problems.add("PAY_RU_21");
        }
        if (rule22Priority(payRun)) {
            problems.add("PAY_RU_22");
        }
        if (rule23FeeAmount(payRun)) {
            problems.add("PAY_RU_23");
        }
        if (rule24RatePercent(payRun)) {
            problems.add("PAY_RU_24");
        }
        if (rule25Amount(payRun)) {
            problems.add("PAY_RU_25");
        }
        if (rule26Term(payRun)) {
            problems.add("PAY_RU_26");
        }
        if (rule27Score(payRun)) {
            problems.add("PAY_RU_27");
        }
        if (rule28LimitAmount(payRun)) {
            problems.add("PAY_RU_28");
        }
        if (rule29Attempts(payRun)) {
            problems.add("PAY_RU_29");
        }
        if (rule30Priority(payRun)) {
            problems.add("PAY_RU_30");
        }
        if (rule31FeeAmount(payRun)) {
            problems.add("PAY_RU_31");
        }
        if (rule32RatePercent(payRun)) {
            problems.add("PAY_RU_32");
        }
        if (rule33Amount(payRun)) {
            problems.add("PAY_RU_33");
        }
        if (rule34Term(payRun)) {
            problems.add("PAY_RU_34");
        }
        if (rule35Score(payRun)) {
            problems.add("PAY_RU_35");
        }
        if (rule36LimitAmount(payRun)) {
            problems.add("PAY_RU_36");
        }
        if (rule37Attempts(payRun)) {
            problems.add("PAY_RU_37");
        }
        if (rule38Priority(payRun)) {
            problems.add("PAY_RU_38");
        }
        if (rule39FeeAmount(payRun)) {
            problems.add("PAY_RU_39");
        }
        if (rule40RatePercent(payRun)) {
            problems.add("PAY_RU_40");
        }
        if (rule41Amount(payRun)) {
            problems.add("PAY_RU_41");
        }
        if (rule42Term(payRun)) {
            problems.add("PAY_RU_42");
        }
        if (rule43Score(payRun)) {
            problems.add("PAY_RU_43");
        }
        if (rule44LimitAmount(payRun)) {
            problems.add("PAY_RU_44");
        }
        if (rule45Attempts(payRun)) {
            problems.add("PAY_RU_45");
        }
        if (rule46Priority(payRun)) {
            problems.add("PAY_RU_46");
        }
        if (rule47FeeAmount(payRun)) {
            problems.add("PAY_RU_47");
        }
        if (rule48RatePercent(payRun)) {
            problems.add("PAY_RU_48");
        }
        if (rule49Amount(payRun)) {
            problems.add("PAY_RU_49");
        }
        if (rule50Term(payRun)) {
            problems.add("PAY_RU_50");
        }
        if (rule51Score(payRun)) {
            problems.add("PAY_RU_51");
        }
        if (rule52LimitAmount(payRun)) {
            problems.add("PAY_RU_52");
        }
        if (rule53Attempts(payRun)) {
            problems.add("PAY_RU_53");
        }
        if (rule54Priority(payRun)) {
            problems.add("PAY_RU_54");
        }
        if (rule55FeeAmount(payRun)) {
            problems.add("PAY_RU_55");
        }
        if (rule56RatePercent(payRun)) {
            problems.add("PAY_RU_56");
        }
        if (rule57Amount(payRun)) {
            problems.add("PAY_RU_57");
        }
        if (rule58Term(payRun)) {
            problems.add("PAY_RU_58");
        }
        if (rule59Score(payRun)) {
            problems.add("PAY_RU_59");
        }
        if (rule60LimitAmount(payRun)) {
            problems.add("PAY_RU_60");
        }
        if (rule61Attempts(payRun)) {
            problems.add("PAY_RU_61");
        }
        if (rule62Priority(payRun)) {
            problems.add("PAY_RU_62");
        }
        if (rule63FeeAmount(payRun)) {
            problems.add("PAY_RU_63");
        }
        if (rule64RatePercent(payRun)) {
            problems.add("PAY_RU_64");
        }
        if (rule65Amount(payRun)) {
            problems.add("PAY_RU_65");
        }
        if (rule66Term(payRun)) {
            problems.add("PAY_RU_66");
        }
        if (rule67Score(payRun)) {
            problems.add("PAY_RU_67");
        }
        if (rule68LimitAmount(payRun)) {
            problems.add("PAY_RU_68");
        }
        if (rule69Attempts(payRun)) {
            problems.add("PAY_RU_69");
        }
        if (rule70Priority(payRun)) {
            problems.add("PAY_RU_70");
        }
        if (rule71FeeAmount(payRun)) {
            problems.add("PAY_RU_71");
        }
        if (rule72RatePercent(payRun)) {
            problems.add("PAY_RU_72");
        }
        if (rule73Amount(payRun)) {
            problems.add("PAY_RU_73");
        }
        if (rule74Term(payRun)) {
            problems.add("PAY_RU_74");
        }
        if (rule75Score(payRun)) {
            problems.add("PAY_RU_75");
        }
        if (rule76LimitAmount(payRun)) {
            problems.add("PAY_RU_76");
        }
        if (rule77Attempts(payRun)) {
            problems.add("PAY_RU_77");
        }
        if (rule78Priority(payRun)) {
            problems.add("PAY_RU_78");
        }
        if (rule79FeeAmount(payRun)) {
            problems.add("PAY_RU_79");
        }
        if (rule80RatePercent(payRun)) {
            problems.add("PAY_RU_80");
        }
        if (rule81Amount(payRun)) {
            problems.add("PAY_RU_81");
        }
        if (rule82Term(payRun)) {
            problems.add("PAY_RU_82");
        }
        if (rule83Score(payRun)) {
            problems.add("PAY_RU_83");
        }
        if (rule84LimitAmount(payRun)) {
            problems.add("PAY_RU_84");
        }
        if (rule85Attempts(payRun)) {
            problems.add("PAY_RU_85");
        }
        if (rule86Priority(payRun)) {
            problems.add("PAY_RU_86");
        }
        if (rule87FeeAmount(payRun)) {
            problems.add("PAY_RU_87");
        }
        if (rule88RatePercent(payRun)) {
            problems.add("PAY_RU_88");
        }
        if (rule89Amount(payRun)) {
            problems.add("PAY_RU_89");
        }
        if (rule90Term(payRun)) {
            problems.add("PAY_RU_90");
        }
        if (rule91Score(payRun)) {
            problems.add("PAY_RU_91");
        }
        if (rule92LimitAmount(payRun)) {
            problems.add("PAY_RU_92");
        }
        if (rule93Attempts(payRun)) {
            problems.add("PAY_RU_93");
        }
        if (rule94Priority(payRun)) {
            problems.add("PAY_RU_94");
        }
        if (rule95FeeAmount(payRun)) {
            problems.add("PAY_RU_95");
        }
        if (rule96RatePercent(payRun)) {
            problems.add("PAY_RU_96");
        }
        if (rule97Amount(payRun)) {
            problems.add("PAY_RU_97");
        }
        if (rule98Term(payRun)) {
            problems.add("PAY_RU_98");
        }
        return problems;
    }

    /** PAY_RU_01: amount > 250. */
    boolean rule1Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PAY_RU_02: term >= 28. */
    boolean rule2Term(PayRun payRun) {
        return payRun.getTerm() >= 28;
    }

    /** PAY_RU_03: score > 34. */
    boolean rule3Score(PayRun payRun) {
        return payRun.getScore() > 34;
    }

    /** PAY_RU_04: limitAmount >= 10000. */
    boolean rule4LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PAY_RU_05: attempts >= 14. */
    boolean rule5Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 14;
    }

    /** PAY_RU_06: priority >= 35. */
    boolean rule6Priority(PayRun payRun) {
        return payRun.getPriority() >= 35;
    }

    /** PAY_RU_07: feeAmount < 5000. */
    boolean rule7FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PAY_RU_08: ratePercent >= 3.12. */
    boolean rule8RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("3.12")) >= 0;
    }

    /** PAY_RU_09: amount > 500. */
    boolean rule9Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PAY_RU_10: term > 4. */
    boolean rule10Term(PayRun payRun) {
        return payRun.getTerm() > 4;
    }

    /** PAY_RU_11: score >= 36. */
    boolean rule11Score(PayRun payRun) {
        return payRun.getScore() >= 36;
    }

    /** PAY_RU_12: limitAmount >= 5000. */
    boolean rule12LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PAY_RU_13: attempts < 16. */
    boolean rule13Attempts(PayRun payRun) {
        return payRun.getAttempts() < 16;
    }

    /** PAY_RU_14: priority > 18. */
    boolean rule14Priority(PayRun payRun) {
        return payRun.getPriority() > 18;
    }

    /** PAY_RU_15: feeAmount > 1000. */
    boolean rule15FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PAY_RU_16: ratePercent > 20.23. */
    boolean rule16RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("20.23")) > 0;
    }

    /** PAY_RU_17: amount < 1000. */
    boolean rule17Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAY_RU_18: term > 14. */
    boolean rule18Term(PayRun payRun) {
        return payRun.getTerm() > 14;
    }

    /** PAY_RU_19: score > 28. */
    boolean rule19Score(PayRun payRun) {
        return payRun.getScore() > 28;
    }

    /** PAY_RU_20: limitAmount >= 5000. */
    boolean rule20LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PAY_RU_21: attempts < 34. */
    boolean rule21Attempts(PayRun payRun) {
        return payRun.getAttempts() < 34;
    }

    /** PAY_RU_22: priority >= 21. */
    boolean rule22Priority(PayRun payRun) {
        return payRun.getPriority() >= 21;
    }

    /** PAY_RU_23: feeAmount > 250. */
    boolean rule23FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PAY_RU_24: ratePercent >= 10.4. */
    boolean rule24RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("10.4")) >= 0;
    }

    /** PAY_RU_25: amount >= 1000. */
    boolean rule25Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PAY_RU_26: term > 26. */
    boolean rule26Term(PayRun payRun) {
        return payRun.getTerm() > 26;
    }

    /** PAY_RU_27: score < 6. */
    boolean rule27Score(PayRun payRun) {
        return payRun.getScore() < 6;
    }

    /** PAY_RU_28: limitAmount > 5000. */
    boolean rule28LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PAY_RU_29: attempts < 3. */
    boolean rule29Attempts(PayRun payRun) {
        return payRun.getAttempts() < 3;
    }

    /** PAY_RU_30: priority > 4. */
    boolean rule30Priority(PayRun payRun) {
        return payRun.getPriority() > 4;
    }

    /** PAY_RU_31: feeAmount < 250. */
    boolean rule31FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAY_RU_32: ratePercent > 6.86. */
    boolean rule32RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("6.86")) > 0;
    }

    /** PAY_RU_33: amount < 10000. */
    boolean rule33Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PAY_RU_34: term >= 25. */
    boolean rule34Term(PayRun payRun) {
        return payRun.getTerm() >= 25;
    }

    /** PAY_RU_35: score < 17. */
    boolean rule35Score(PayRun payRun) {
        return payRun.getScore() < 17;
    }

    /** PAY_RU_36: limitAmount < 5000. */
    boolean rule36LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PAY_RU_37: attempts >= 35. */
    boolean rule37Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 35;
    }

    /** PAY_RU_38: priority > 33. */
    boolean rule38Priority(PayRun payRun) {
        return payRun.getPriority() > 33;
    }

    /** PAY_RU_39: feeAmount < 10000. */
    boolean rule39FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PAY_RU_40: ratePercent > 29.2. */
    boolean rule40RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("29.2")) > 0;
    }

    /** PAY_RU_41: amount < 1000. */
    boolean rule41Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAY_RU_42: term >= 16. */
    boolean rule42Term(PayRun payRun) {
        return payRun.getTerm() >= 16;
    }

    /** PAY_RU_43: score < 18. */
    boolean rule43Score(PayRun payRun) {
        return payRun.getScore() < 18;
    }

    /** PAY_RU_44: limitAmount > 250. */
    boolean rule44LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PAY_RU_45: attempts < 13. */
    boolean rule45Attempts(PayRun payRun) {
        return payRun.getAttempts() < 13;
    }

    /** PAY_RU_46: priority > 29. */
    boolean rule46Priority(PayRun payRun) {
        return payRun.getPriority() > 29;
    }

    /** PAY_RU_47: feeAmount < 250. */
    boolean rule47FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAY_RU_48: ratePercent >= 17.08. */
    boolean rule48RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("17.08")) >= 0;
    }

    /** PAY_RU_49: amount > 25000. */
    boolean rule49Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PAY_RU_50: term >= 12. */
    boolean rule50Term(PayRun payRun) {
        return payRun.getTerm() >= 12;
    }

    /** PAY_RU_51: score < 22. */
    boolean rule51Score(PayRun payRun) {
        return payRun.getScore() < 22;
    }

    /** PAY_RU_52: limitAmount >= 5000. */
    boolean rule52LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PAY_RU_53: attempts < 6. */
    boolean rule53Attempts(PayRun payRun) {
        return payRun.getAttempts() < 6;
    }

    /** PAY_RU_54: priority >= 40. */
    boolean rule54Priority(PayRun payRun) {
        return payRun.getPriority() >= 40;
    }

    /** PAY_RU_55: feeAmount < 250. */
    boolean rule55FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAY_RU_56: ratePercent >= 7.1. */
    boolean rule56RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("7.1")) >= 0;
    }

    /** PAY_RU_57: amount >= 25000. */
    boolean rule57Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PAY_RU_58: term > 16. */
    boolean rule58Term(PayRun payRun) {
        return payRun.getTerm() > 16;
    }

    /** PAY_RU_59: score >= 23. */
    boolean rule59Score(PayRun payRun) {
        return payRun.getScore() >= 23;
    }

    /** PAY_RU_60: limitAmount < 500. */
    boolean rule60LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PAY_RU_61: attempts < 35. */
    boolean rule61Attempts(PayRun payRun) {
        return payRun.getAttempts() < 35;
    }

    /** PAY_RU_62: priority > 12. */
    boolean rule62Priority(PayRun payRun) {
        return payRun.getPriority() > 12;
    }

    /** PAY_RU_63: feeAmount >= 5000. */
    boolean rule63FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PAY_RU_64: ratePercent > 3.91. */
    boolean rule64RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("3.91")) > 0;
    }

    /** PAY_RU_65: amount < 10000. */
    boolean rule65Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PAY_RU_66: term > 3. */
    boolean rule66Term(PayRun payRun) {
        return payRun.getTerm() > 3;
    }

    /** PAY_RU_67: score < 4. */
    boolean rule67Score(PayRun payRun) {
        return payRun.getScore() < 4;
    }

    /** PAY_RU_68: limitAmount > 500. */
    boolean rule68LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PAY_RU_69: attempts < 35. */
    boolean rule69Attempts(PayRun payRun) {
        return payRun.getAttempts() < 35;
    }

    /** PAY_RU_70: priority > 15. */
    boolean rule70Priority(PayRun payRun) {
        return payRun.getPriority() > 15;
    }

    /** PAY_RU_71: feeAmount >= 1000. */
    boolean rule71FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PAY_RU_72: ratePercent < 21.57. */
    boolean rule72RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("21.57")) < 0;
    }

    /** PAY_RU_73: amount >= 10000. */
    boolean rule73Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PAY_RU_74: term > 5. */
    boolean rule74Term(PayRun payRun) {
        return payRun.getTerm() > 5;
    }

    /** PAY_RU_75: score < 39. */
    boolean rule75Score(PayRun payRun) {
        return payRun.getScore() < 39;
    }

    /** PAY_RU_76: limitAmount < 5000. */
    boolean rule76LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PAY_RU_77: attempts >= 33. */
    boolean rule77Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 33;
    }

    /** PAY_RU_78: priority > 24. */
    boolean rule78Priority(PayRun payRun) {
        return payRun.getPriority() > 24;
    }

    /** PAY_RU_79: feeAmount >= 25000. */
    boolean rule79FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PAY_RU_80: ratePercent >= 20.7. */
    boolean rule80RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("20.7")) >= 0;
    }

    /** PAY_RU_81: amount < 2500. */
    boolean rule81Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PAY_RU_82: term > 4. */
    boolean rule82Term(PayRun payRun) {
        return payRun.getTerm() > 4;
    }

    /** PAY_RU_83: score < 25. */
    boolean rule83Score(PayRun payRun) {
        return payRun.getScore() < 25;
    }

    /** PAY_RU_84: limitAmount > 5000. */
    boolean rule84LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PAY_RU_85: attempts > 10. */
    boolean rule85Attempts(PayRun payRun) {
        return payRun.getAttempts() > 10;
    }

    /** PAY_RU_86: priority < 17. */
    boolean rule86Priority(PayRun payRun) {
        return payRun.getPriority() < 17;
    }

    /** PAY_RU_87: feeAmount < 2500. */
    boolean rule87FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PAY_RU_88: ratePercent < 25.85. */
    boolean rule88RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("25.85")) < 0;
    }

    /** PAY_RU_89: amount < 250. */
    boolean rule89Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAY_RU_90: term >= 2. */
    boolean rule90Term(PayRun payRun) {
        return payRun.getTerm() >= 2;
    }

    /** PAY_RU_91: score > 2. */
    boolean rule91Score(PayRun payRun) {
        return payRun.getScore() > 2;
    }

    /** PAY_RU_92: limitAmount > 2500. */
    boolean rule92LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PAY_RU_93: attempts >= 27. */
    boolean rule93Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 27;
    }

    /** PAY_RU_94: priority >= 28. */
    boolean rule94Priority(PayRun payRun) {
        return payRun.getPriority() >= 28;
    }

    /** PAY_RU_95: feeAmount > 5000. */
    boolean rule95FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PAY_RU_96: ratePercent > 17.31. */
    boolean rule96RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("17.31")) > 0;
    }

    /** PAY_RU_97: amount >= 10000. */
    boolean rule97Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PAY_RU_98: term >= 15. */
    boolean rule98Term(PayRun payRun) {
        return payRun.getTerm() >= 15;
    }
}

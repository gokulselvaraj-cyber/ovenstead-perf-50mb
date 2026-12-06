package com.ovenstead.payroll.gateway2.service;

import com.ovenstead.payroll.gateway2.domain.PayRun;
import com.ovenstead.payroll.gateway2.repository.PayRunRepository;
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
        if (rule3FeeAmount(payRun)) {
            problems.add("PAY_RU_03");
        }
        if (rule4RatePercent(payRun)) {
            problems.add("PAY_RU_04");
        }
        if (rule5Attempts(payRun)) {
            problems.add("PAY_RU_05");
        }
        if (rule6Priority(payRun)) {
            problems.add("PAY_RU_06");
        }
        if (rule7Score(payRun)) {
            problems.add("PAY_RU_07");
        }
        if (rule8LimitAmount(payRun)) {
            problems.add("PAY_RU_08");
        }
        if (rule9Amount(payRun)) {
            problems.add("PAY_RU_09");
        }
        if (rule10Term(payRun)) {
            problems.add("PAY_RU_10");
        }
        if (rule11FeeAmount(payRun)) {
            problems.add("PAY_RU_11");
        }
        if (rule12RatePercent(payRun)) {
            problems.add("PAY_RU_12");
        }
        if (rule13Attempts(payRun)) {
            problems.add("PAY_RU_13");
        }
        if (rule14Priority(payRun)) {
            problems.add("PAY_RU_14");
        }
        if (rule15Score(payRun)) {
            problems.add("PAY_RU_15");
        }
        if (rule16LimitAmount(payRun)) {
            problems.add("PAY_RU_16");
        }
        if (rule17Amount(payRun)) {
            problems.add("PAY_RU_17");
        }
        if (rule18Term(payRun)) {
            problems.add("PAY_RU_18");
        }
        if (rule19FeeAmount(payRun)) {
            problems.add("PAY_RU_19");
        }
        if (rule20RatePercent(payRun)) {
            problems.add("PAY_RU_20");
        }
        if (rule21Attempts(payRun)) {
            problems.add("PAY_RU_21");
        }
        if (rule22Priority(payRun)) {
            problems.add("PAY_RU_22");
        }
        if (rule23Score(payRun)) {
            problems.add("PAY_RU_23");
        }
        if (rule24LimitAmount(payRun)) {
            problems.add("PAY_RU_24");
        }
        if (rule25Amount(payRun)) {
            problems.add("PAY_RU_25");
        }
        if (rule26Term(payRun)) {
            problems.add("PAY_RU_26");
        }
        if (rule27FeeAmount(payRun)) {
            problems.add("PAY_RU_27");
        }
        if (rule28RatePercent(payRun)) {
            problems.add("PAY_RU_28");
        }
        if (rule29Attempts(payRun)) {
            problems.add("PAY_RU_29");
        }
        if (rule30Priority(payRun)) {
            problems.add("PAY_RU_30");
        }
        if (rule31Score(payRun)) {
            problems.add("PAY_RU_31");
        }
        if (rule32LimitAmount(payRun)) {
            problems.add("PAY_RU_32");
        }
        if (rule33Amount(payRun)) {
            problems.add("PAY_RU_33");
        }
        if (rule34Term(payRun)) {
            problems.add("PAY_RU_34");
        }
        if (rule35FeeAmount(payRun)) {
            problems.add("PAY_RU_35");
        }
        if (rule36RatePercent(payRun)) {
            problems.add("PAY_RU_36");
        }
        if (rule37Attempts(payRun)) {
            problems.add("PAY_RU_37");
        }
        if (rule38Priority(payRun)) {
            problems.add("PAY_RU_38");
        }
        if (rule39Score(payRun)) {
            problems.add("PAY_RU_39");
        }
        if (rule40LimitAmount(payRun)) {
            problems.add("PAY_RU_40");
        }
        if (rule41Amount(payRun)) {
            problems.add("PAY_RU_41");
        }
        if (rule42Term(payRun)) {
            problems.add("PAY_RU_42");
        }
        if (rule43FeeAmount(payRun)) {
            problems.add("PAY_RU_43");
        }
        if (rule44RatePercent(payRun)) {
            problems.add("PAY_RU_44");
        }
        if (rule45Attempts(payRun)) {
            problems.add("PAY_RU_45");
        }
        if (rule46Priority(payRun)) {
            problems.add("PAY_RU_46");
        }
        if (rule47Score(payRun)) {
            problems.add("PAY_RU_47");
        }
        if (rule48LimitAmount(payRun)) {
            problems.add("PAY_RU_48");
        }
        if (rule49Amount(payRun)) {
            problems.add("PAY_RU_49");
        }
        if (rule50Term(payRun)) {
            problems.add("PAY_RU_50");
        }
        if (rule51FeeAmount(payRun)) {
            problems.add("PAY_RU_51");
        }
        if (rule52RatePercent(payRun)) {
            problems.add("PAY_RU_52");
        }
        if (rule53Attempts(payRun)) {
            problems.add("PAY_RU_53");
        }
        if (rule54Priority(payRun)) {
            problems.add("PAY_RU_54");
        }
        if (rule55Score(payRun)) {
            problems.add("PAY_RU_55");
        }
        if (rule56LimitAmount(payRun)) {
            problems.add("PAY_RU_56");
        }
        if (rule57Amount(payRun)) {
            problems.add("PAY_RU_57");
        }
        if (rule58Term(payRun)) {
            problems.add("PAY_RU_58");
        }
        if (rule59FeeAmount(payRun)) {
            problems.add("PAY_RU_59");
        }
        if (rule60RatePercent(payRun)) {
            problems.add("PAY_RU_60");
        }
        if (rule61Attempts(payRun)) {
            problems.add("PAY_RU_61");
        }
        if (rule62Priority(payRun)) {
            problems.add("PAY_RU_62");
        }
        if (rule63Score(payRun)) {
            problems.add("PAY_RU_63");
        }
        if (rule64LimitAmount(payRun)) {
            problems.add("PAY_RU_64");
        }
        if (rule65Amount(payRun)) {
            problems.add("PAY_RU_65");
        }
        if (rule66Term(payRun)) {
            problems.add("PAY_RU_66");
        }
        if (rule67FeeAmount(payRun)) {
            problems.add("PAY_RU_67");
        }
        if (rule68RatePercent(payRun)) {
            problems.add("PAY_RU_68");
        }
        if (rule69Attempts(payRun)) {
            problems.add("PAY_RU_69");
        }
        if (rule70Priority(payRun)) {
            problems.add("PAY_RU_70");
        }
        if (rule71Score(payRun)) {
            problems.add("PAY_RU_71");
        }
        if (rule72LimitAmount(payRun)) {
            problems.add("PAY_RU_72");
        }
        if (rule73Amount(payRun)) {
            problems.add("PAY_RU_73");
        }
        if (rule74Term(payRun)) {
            problems.add("PAY_RU_74");
        }
        if (rule75FeeAmount(payRun)) {
            problems.add("PAY_RU_75");
        }
        if (rule76RatePercent(payRun)) {
            problems.add("PAY_RU_76");
        }
        if (rule77Attempts(payRun)) {
            problems.add("PAY_RU_77");
        }
        if (rule78Priority(payRun)) {
            problems.add("PAY_RU_78");
        }
        if (rule79Score(payRun)) {
            problems.add("PAY_RU_79");
        }
        if (rule80LimitAmount(payRun)) {
            problems.add("PAY_RU_80");
        }
        if (rule81Amount(payRun)) {
            problems.add("PAY_RU_81");
        }
        if (rule82Term(payRun)) {
            problems.add("PAY_RU_82");
        }
        if (rule83FeeAmount(payRun)) {
            problems.add("PAY_RU_83");
        }
        if (rule84RatePercent(payRun)) {
            problems.add("PAY_RU_84");
        }
        if (rule85Attempts(payRun)) {
            problems.add("PAY_RU_85");
        }
        if (rule86Priority(payRun)) {
            problems.add("PAY_RU_86");
        }
        if (rule87Score(payRun)) {
            problems.add("PAY_RU_87");
        }
        if (rule88LimitAmount(payRun)) {
            problems.add("PAY_RU_88");
        }
        if (rule89Amount(payRun)) {
            problems.add("PAY_RU_89");
        }
        if (rule90Term(payRun)) {
            problems.add("PAY_RU_90");
        }
        if (rule91FeeAmount(payRun)) {
            problems.add("PAY_RU_91");
        }
        if (rule92RatePercent(payRun)) {
            problems.add("PAY_RU_92");
        }
        if (rule93Attempts(payRun)) {
            problems.add("PAY_RU_93");
        }
        if (rule94Priority(payRun)) {
            problems.add("PAY_RU_94");
        }
        if (rule95Score(payRun)) {
            problems.add("PAY_RU_95");
        }
        if (rule96LimitAmount(payRun)) {
            problems.add("PAY_RU_96");
        }
        if (rule97Amount(payRun)) {
            problems.add("PAY_RU_97");
        }
        return problems;
    }

    /** PAY_RU_01: amount >= 25000. */
    boolean rule1Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PAY_RU_02: term >= 28. */
    boolean rule2Term(PayRun payRun) {
        return payRun.getTerm() >= 28;
    }

    /** PAY_RU_03: feeAmount < 500. */
    boolean rule3FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PAY_RU_04: ratePercent < 27.14. */
    boolean rule4RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("27.14")) < 0;
    }

    /** PAY_RU_05: attempts >= 19. */
    boolean rule5Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 19;
    }

    /** PAY_RU_06: priority > 18. */
    boolean rule6Priority(PayRun payRun) {
        return payRun.getPriority() > 18;
    }

    /** PAY_RU_07: score >= 19. */
    boolean rule7Score(PayRun payRun) {
        return payRun.getScore() >= 19;
    }

    /** PAY_RU_08: limitAmount > 250. */
    boolean rule8LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PAY_RU_09: amount >= 5000. */
    boolean rule9Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PAY_RU_10: term > 13. */
    boolean rule10Term(PayRun payRun) {
        return payRun.getTerm() > 13;
    }

    /** PAY_RU_11: feeAmount < 2500. */
    boolean rule11FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PAY_RU_12: ratePercent >= 1.83. */
    boolean rule12RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("1.83")) >= 0;
    }

    /** PAY_RU_13: attempts >= 7. */
    boolean rule13Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 7;
    }

    /** PAY_RU_14: priority < 33. */
    boolean rule14Priority(PayRun payRun) {
        return payRun.getPriority() < 33;
    }

    /** PAY_RU_15: score < 3. */
    boolean rule15Score(PayRun payRun) {
        return payRun.getScore() < 3;
    }

    /** PAY_RU_16: limitAmount >= 5000. */
    boolean rule16LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PAY_RU_17: amount >= 10000. */
    boolean rule17Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PAY_RU_18: term > 39. */
    boolean rule18Term(PayRun payRun) {
        return payRun.getTerm() > 39;
    }

    /** PAY_RU_19: feeAmount < 500. */
    boolean rule19FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PAY_RU_20: ratePercent < 24.79. */
    boolean rule20RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("24.79")) < 0;
    }

    /** PAY_RU_21: attempts < 25. */
    boolean rule21Attempts(PayRun payRun) {
        return payRun.getAttempts() < 25;
    }

    /** PAY_RU_22: priority >= 12. */
    boolean rule22Priority(PayRun payRun) {
        return payRun.getPriority() >= 12;
    }

    /** PAY_RU_23: score >= 28. */
    boolean rule23Score(PayRun payRun) {
        return payRun.getScore() >= 28;
    }

    /** PAY_RU_24: limitAmount > 1000. */
    boolean rule24LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PAY_RU_25: amount > 1000. */
    boolean rule25Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PAY_RU_26: term > 22. */
    boolean rule26Term(PayRun payRun) {
        return payRun.getTerm() > 22;
    }

    /** PAY_RU_27: feeAmount > 5000. */
    boolean rule27FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PAY_RU_28: ratePercent > 0.9. */
    boolean rule28RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("0.9")) > 0;
    }

    /** PAY_RU_29: attempts >= 7. */
    boolean rule29Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 7;
    }

    /** PAY_RU_30: priority > 17. */
    boolean rule30Priority(PayRun payRun) {
        return payRun.getPriority() > 17;
    }

    /** PAY_RU_31: score >= 39. */
    boolean rule31Score(PayRun payRun) {
        return payRun.getScore() >= 39;
    }

    /** PAY_RU_32: limitAmount >= 500. */
    boolean rule32LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAY_RU_33: amount >= 2500. */
    boolean rule33Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAY_RU_34: term >= 20. */
    boolean rule34Term(PayRun payRun) {
        return payRun.getTerm() >= 20;
    }

    /** PAY_RU_35: feeAmount < 10000. */
    boolean rule35FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PAY_RU_36: ratePercent < 26.22. */
    boolean rule36RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("26.22")) < 0;
    }

    /** PAY_RU_37: attempts < 18. */
    boolean rule37Attempts(PayRun payRun) {
        return payRun.getAttempts() < 18;
    }

    /** PAY_RU_38: priority >= 38. */
    boolean rule38Priority(PayRun payRun) {
        return payRun.getPriority() >= 38;
    }

    /** PAY_RU_39: score >= 39. */
    boolean rule39Score(PayRun payRun) {
        return payRun.getScore() >= 39;
    }

    /** PAY_RU_40: limitAmount < 250. */
    boolean rule40LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAY_RU_41: amount < 25000. */
    boolean rule41Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PAY_RU_42: term >= 15. */
    boolean rule42Term(PayRun payRun) {
        return payRun.getTerm() >= 15;
    }

    /** PAY_RU_43: feeAmount >= 25000. */
    boolean rule43FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PAY_RU_44: ratePercent < 11.02. */
    boolean rule44RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("11.02")) < 0;
    }

    /** PAY_RU_45: attempts >= 24. */
    boolean rule45Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 24;
    }

    /** PAY_RU_46: priority < 11. */
    boolean rule46Priority(PayRun payRun) {
        return payRun.getPriority() < 11;
    }

    /** PAY_RU_47: score >= 32. */
    boolean rule47Score(PayRun payRun) {
        return payRun.getScore() >= 32;
    }

    /** PAY_RU_48: limitAmount < 10000. */
    boolean rule48LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PAY_RU_49: amount > 1000. */
    boolean rule49Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PAY_RU_50: term > 13. */
    boolean rule50Term(PayRun payRun) {
        return payRun.getTerm() > 13;
    }

    /** PAY_RU_51: feeAmount < 1000. */
    boolean rule51FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAY_RU_52: ratePercent < 23.07. */
    boolean rule52RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("23.07")) < 0;
    }

    /** PAY_RU_53: attempts >= 25. */
    boolean rule53Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 25;
    }

    /** PAY_RU_54: priority < 16. */
    boolean rule54Priority(PayRun payRun) {
        return payRun.getPriority() < 16;
    }

    /** PAY_RU_55: score < 12. */
    boolean rule55Score(PayRun payRun) {
        return payRun.getScore() < 12;
    }

    /** PAY_RU_56: limitAmount > 10000. */
    boolean rule56LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PAY_RU_57: amount >= 250. */
    boolean rule57Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAY_RU_58: term >= 11. */
    boolean rule58Term(PayRun payRun) {
        return payRun.getTerm() >= 11;
    }

    /** PAY_RU_59: feeAmount >= 1000. */
    boolean rule59FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PAY_RU_60: ratePercent >= 28.33. */
    boolean rule60RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("28.33")) >= 0;
    }

    /** PAY_RU_61: attempts > 3. */
    boolean rule61Attempts(PayRun payRun) {
        return payRun.getAttempts() > 3;
    }

    /** PAY_RU_62: priority >= 12. */
    boolean rule62Priority(PayRun payRun) {
        return payRun.getPriority() >= 12;
    }

    /** PAY_RU_63: score >= 23. */
    boolean rule63Score(PayRun payRun) {
        return payRun.getScore() >= 23;
    }

    /** PAY_RU_64: limitAmount >= 2500. */
    boolean rule64LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAY_RU_65: amount > 25000. */
    boolean rule65Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PAY_RU_66: term > 39. */
    boolean rule66Term(PayRun payRun) {
        return payRun.getTerm() > 39;
    }

    /** PAY_RU_67: feeAmount > 1000. */
    boolean rule67FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PAY_RU_68: ratePercent >= 5.3. */
    boolean rule68RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("5.3")) >= 0;
    }

    /** PAY_RU_69: attempts > 17. */
    boolean rule69Attempts(PayRun payRun) {
        return payRun.getAttempts() > 17;
    }

    /** PAY_RU_70: priority > 36. */
    boolean rule70Priority(PayRun payRun) {
        return payRun.getPriority() > 36;
    }

    /** PAY_RU_71: score < 9. */
    boolean rule71Score(PayRun payRun) {
        return payRun.getScore() < 9;
    }

    /** PAY_RU_72: limitAmount < 1000. */
    boolean rule72LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAY_RU_73: amount >= 10000. */
    boolean rule73Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PAY_RU_74: term >= 10. */
    boolean rule74Term(PayRun payRun) {
        return payRun.getTerm() >= 10;
    }

    /** PAY_RU_75: feeAmount >= 5000. */
    boolean rule75FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PAY_RU_76: ratePercent > 29.47. */
    boolean rule76RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("29.47")) > 0;
    }

    /** PAY_RU_77: attempts > 35. */
    boolean rule77Attempts(PayRun payRun) {
        return payRun.getAttempts() > 35;
    }

    /** PAY_RU_78: priority >= 34. */
    boolean rule78Priority(PayRun payRun) {
        return payRun.getPriority() >= 34;
    }

    /** PAY_RU_79: score >= 28. */
    boolean rule79Score(PayRun payRun) {
        return payRun.getScore() >= 28;
    }

    /** PAY_RU_80: limitAmount >= 1000. */
    boolean rule80LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PAY_RU_81: amount > 250. */
    boolean rule81Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PAY_RU_82: term > 28. */
    boolean rule82Term(PayRun payRun) {
        return payRun.getTerm() > 28;
    }

    /** PAY_RU_83: feeAmount >= 25000. */
    boolean rule83FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PAY_RU_84: ratePercent >= 3.72. */
    boolean rule84RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("3.72")) >= 0;
    }

    /** PAY_RU_85: attempts > 17. */
    boolean rule85Attempts(PayRun payRun) {
        return payRun.getAttempts() > 17;
    }

    /** PAY_RU_86: priority < 18. */
    boolean rule86Priority(PayRun payRun) {
        return payRun.getPriority() < 18;
    }

    /** PAY_RU_87: score >= 5. */
    boolean rule87Score(PayRun payRun) {
        return payRun.getScore() >= 5;
    }

    /** PAY_RU_88: limitAmount > 500. */
    boolean rule88LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PAY_RU_89: amount > 2500. */
    boolean rule89Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PAY_RU_90: term >= 32. */
    boolean rule90Term(PayRun payRun) {
        return payRun.getTerm() >= 32;
    }

    /** PAY_RU_91: feeAmount >= 1000. */
    boolean rule91FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PAY_RU_92: ratePercent >= 18.78. */
    boolean rule92RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("18.78")) >= 0;
    }

    /** PAY_RU_93: attempts < 8. */
    boolean rule93Attempts(PayRun payRun) {
        return payRun.getAttempts() < 8;
    }

    /** PAY_RU_94: priority > 5. */
    boolean rule94Priority(PayRun payRun) {
        return payRun.getPriority() > 5;
    }

    /** PAY_RU_95: score < 4. */
    boolean rule95Score(PayRun payRun) {
        return payRun.getScore() < 4;
    }

    /** PAY_RU_96: limitAmount > 250. */
    boolean rule96LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PAY_RU_97: amount >= 1000. */
    boolean rule97Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }
}

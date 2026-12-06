package com.ovenstead.payroll.events5.service;

import com.ovenstead.payroll.events5.domain.PayRun;
import com.ovenstead.payroll.events5.repository.PayRunRepository;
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
        if (rule2Attempts(payRun)) {
            problems.add("PAY_RU_02");
        }
        if (rule3Score(payRun)) {
            problems.add("PAY_RU_03");
        }
        if (rule4Term(payRun)) {
            problems.add("PAY_RU_04");
        }
        if (rule5Priority(payRun)) {
            problems.add("PAY_RU_05");
        }
        if (rule6RatePercent(payRun)) {
            problems.add("PAY_RU_06");
        }
        if (rule7LimitAmount(payRun)) {
            problems.add("PAY_RU_07");
        }
        if (rule8FeeAmount(payRun)) {
            problems.add("PAY_RU_08");
        }
        if (rule9Amount(payRun)) {
            problems.add("PAY_RU_09");
        }
        if (rule10Attempts(payRun)) {
            problems.add("PAY_RU_10");
        }
        if (rule11Score(payRun)) {
            problems.add("PAY_RU_11");
        }
        if (rule12Term(payRun)) {
            problems.add("PAY_RU_12");
        }
        if (rule13Priority(payRun)) {
            problems.add("PAY_RU_13");
        }
        if (rule14RatePercent(payRun)) {
            problems.add("PAY_RU_14");
        }
        if (rule15LimitAmount(payRun)) {
            problems.add("PAY_RU_15");
        }
        if (rule16FeeAmount(payRun)) {
            problems.add("PAY_RU_16");
        }
        if (rule17Amount(payRun)) {
            problems.add("PAY_RU_17");
        }
        if (rule18Attempts(payRun)) {
            problems.add("PAY_RU_18");
        }
        if (rule19Score(payRun)) {
            problems.add("PAY_RU_19");
        }
        if (rule20Term(payRun)) {
            problems.add("PAY_RU_20");
        }
        if (rule21Priority(payRun)) {
            problems.add("PAY_RU_21");
        }
        if (rule22RatePercent(payRun)) {
            problems.add("PAY_RU_22");
        }
        if (rule23LimitAmount(payRun)) {
            problems.add("PAY_RU_23");
        }
        if (rule24FeeAmount(payRun)) {
            problems.add("PAY_RU_24");
        }
        if (rule25Amount(payRun)) {
            problems.add("PAY_RU_25");
        }
        if (rule26Attempts(payRun)) {
            problems.add("PAY_RU_26");
        }
        if (rule27Score(payRun)) {
            problems.add("PAY_RU_27");
        }
        if (rule28Term(payRun)) {
            problems.add("PAY_RU_28");
        }
        if (rule29Priority(payRun)) {
            problems.add("PAY_RU_29");
        }
        if (rule30RatePercent(payRun)) {
            problems.add("PAY_RU_30");
        }
        if (rule31LimitAmount(payRun)) {
            problems.add("PAY_RU_31");
        }
        if (rule32FeeAmount(payRun)) {
            problems.add("PAY_RU_32");
        }
        if (rule33Amount(payRun)) {
            problems.add("PAY_RU_33");
        }
        if (rule34Attempts(payRun)) {
            problems.add("PAY_RU_34");
        }
        if (rule35Score(payRun)) {
            problems.add("PAY_RU_35");
        }
        if (rule36Term(payRun)) {
            problems.add("PAY_RU_36");
        }
        if (rule37Priority(payRun)) {
            problems.add("PAY_RU_37");
        }
        if (rule38RatePercent(payRun)) {
            problems.add("PAY_RU_38");
        }
        if (rule39LimitAmount(payRun)) {
            problems.add("PAY_RU_39");
        }
        if (rule40FeeAmount(payRun)) {
            problems.add("PAY_RU_40");
        }
        if (rule41Amount(payRun)) {
            problems.add("PAY_RU_41");
        }
        if (rule42Attempts(payRun)) {
            problems.add("PAY_RU_42");
        }
        if (rule43Score(payRun)) {
            problems.add("PAY_RU_43");
        }
        if (rule44Term(payRun)) {
            problems.add("PAY_RU_44");
        }
        if (rule45Priority(payRun)) {
            problems.add("PAY_RU_45");
        }
        if (rule46RatePercent(payRun)) {
            problems.add("PAY_RU_46");
        }
        if (rule47LimitAmount(payRun)) {
            problems.add("PAY_RU_47");
        }
        if (rule48FeeAmount(payRun)) {
            problems.add("PAY_RU_48");
        }
        if (rule49Amount(payRun)) {
            problems.add("PAY_RU_49");
        }
        if (rule50Attempts(payRun)) {
            problems.add("PAY_RU_50");
        }
        if (rule51Score(payRun)) {
            problems.add("PAY_RU_51");
        }
        if (rule52Term(payRun)) {
            problems.add("PAY_RU_52");
        }
        if (rule53Priority(payRun)) {
            problems.add("PAY_RU_53");
        }
        if (rule54RatePercent(payRun)) {
            problems.add("PAY_RU_54");
        }
        if (rule55LimitAmount(payRun)) {
            problems.add("PAY_RU_55");
        }
        if (rule56FeeAmount(payRun)) {
            problems.add("PAY_RU_56");
        }
        if (rule57Amount(payRun)) {
            problems.add("PAY_RU_57");
        }
        if (rule58Attempts(payRun)) {
            problems.add("PAY_RU_58");
        }
        if (rule59Score(payRun)) {
            problems.add("PAY_RU_59");
        }
        if (rule60Term(payRun)) {
            problems.add("PAY_RU_60");
        }
        if (rule61Priority(payRun)) {
            problems.add("PAY_RU_61");
        }
        if (rule62RatePercent(payRun)) {
            problems.add("PAY_RU_62");
        }
        if (rule63LimitAmount(payRun)) {
            problems.add("PAY_RU_63");
        }
        if (rule64FeeAmount(payRun)) {
            problems.add("PAY_RU_64");
        }
        if (rule65Amount(payRun)) {
            problems.add("PAY_RU_65");
        }
        if (rule66Attempts(payRun)) {
            problems.add("PAY_RU_66");
        }
        if (rule67Score(payRun)) {
            problems.add("PAY_RU_67");
        }
        if (rule68Term(payRun)) {
            problems.add("PAY_RU_68");
        }
        if (rule69Priority(payRun)) {
            problems.add("PAY_RU_69");
        }
        if (rule70RatePercent(payRun)) {
            problems.add("PAY_RU_70");
        }
        if (rule71LimitAmount(payRun)) {
            problems.add("PAY_RU_71");
        }
        if (rule72FeeAmount(payRun)) {
            problems.add("PAY_RU_72");
        }
        if (rule73Amount(payRun)) {
            problems.add("PAY_RU_73");
        }
        if (rule74Attempts(payRun)) {
            problems.add("PAY_RU_74");
        }
        if (rule75Score(payRun)) {
            problems.add("PAY_RU_75");
        }
        if (rule76Term(payRun)) {
            problems.add("PAY_RU_76");
        }
        if (rule77Priority(payRun)) {
            problems.add("PAY_RU_77");
        }
        if (rule78RatePercent(payRun)) {
            problems.add("PAY_RU_78");
        }
        if (rule79LimitAmount(payRun)) {
            problems.add("PAY_RU_79");
        }
        if (rule80FeeAmount(payRun)) {
            problems.add("PAY_RU_80");
        }
        if (rule81Amount(payRun)) {
            problems.add("PAY_RU_81");
        }
        if (rule82Attempts(payRun)) {
            problems.add("PAY_RU_82");
        }
        if (rule83Score(payRun)) {
            problems.add("PAY_RU_83");
        }
        if (rule84Term(payRun)) {
            problems.add("PAY_RU_84");
        }
        if (rule85Priority(payRun)) {
            problems.add("PAY_RU_85");
        }
        if (rule86RatePercent(payRun)) {
            problems.add("PAY_RU_86");
        }
        if (rule87LimitAmount(payRun)) {
            problems.add("PAY_RU_87");
        }
        if (rule88FeeAmount(payRun)) {
            problems.add("PAY_RU_88");
        }
        if (rule89Amount(payRun)) {
            problems.add("PAY_RU_89");
        }
        if (rule90Attempts(payRun)) {
            problems.add("PAY_RU_90");
        }
        if (rule91Score(payRun)) {
            problems.add("PAY_RU_91");
        }
        if (rule92Term(payRun)) {
            problems.add("PAY_RU_92");
        }
        if (rule93Priority(payRun)) {
            problems.add("PAY_RU_93");
        }
        if (rule94RatePercent(payRun)) {
            problems.add("PAY_RU_94");
        }
        if (rule95LimitAmount(payRun)) {
            problems.add("PAY_RU_95");
        }
        if (rule96FeeAmount(payRun)) {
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

    /** PAY_RU_02: attempts >= 36. */
    boolean rule2Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 36;
    }

    /** PAY_RU_03: score >= 12. */
    boolean rule3Score(PayRun payRun) {
        return payRun.getScore() >= 12;
    }

    /** PAY_RU_04: term >= 34. */
    boolean rule4Term(PayRun payRun) {
        return payRun.getTerm() >= 34;
    }

    /** PAY_RU_05: priority > 23. */
    boolean rule5Priority(PayRun payRun) {
        return payRun.getPriority() > 23;
    }

    /** PAY_RU_06: ratePercent > 7.19. */
    boolean rule6RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("7.19")) > 0;
    }

    /** PAY_RU_07: limitAmount >= 500. */
    boolean rule7LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAY_RU_08: feeAmount > 2500. */
    boolean rule8FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PAY_RU_09: amount > 25000. */
    boolean rule9Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PAY_RU_10: attempts > 22. */
    boolean rule10Attempts(PayRun payRun) {
        return payRun.getAttempts() > 22;
    }

    /** PAY_RU_11: score < 8. */
    boolean rule11Score(PayRun payRun) {
        return payRun.getScore() < 8;
    }

    /** PAY_RU_12: term > 3. */
    boolean rule12Term(PayRun payRun) {
        return payRun.getTerm() > 3;
    }

    /** PAY_RU_13: priority < 22. */
    boolean rule13Priority(PayRun payRun) {
        return payRun.getPriority() < 22;
    }

    /** PAY_RU_14: ratePercent >= 1.91. */
    boolean rule14RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("1.91")) >= 0;
    }

    /** PAY_RU_15: limitAmount < 500. */
    boolean rule15LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PAY_RU_16: feeAmount > 2500. */
    boolean rule16FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PAY_RU_17: amount < 10000. */
    boolean rule17Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PAY_RU_18: attempts < 4. */
    boolean rule18Attempts(PayRun payRun) {
        return payRun.getAttempts() < 4;
    }

    /** PAY_RU_19: score < 37. */
    boolean rule19Score(PayRun payRun) {
        return payRun.getScore() < 37;
    }

    /** PAY_RU_20: term < 38. */
    boolean rule20Term(PayRun payRun) {
        return payRun.getTerm() < 38;
    }

    /** PAY_RU_21: priority > 12. */
    boolean rule21Priority(PayRun payRun) {
        return payRun.getPriority() > 12;
    }

    /** PAY_RU_22: ratePercent > 9.74. */
    boolean rule22RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("9.74")) > 0;
    }

    /** PAY_RU_23: limitAmount < 25000. */
    boolean rule23LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PAY_RU_24: feeAmount >= 500. */
    boolean rule24FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAY_RU_25: amount > 1000. */
    boolean rule25Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PAY_RU_26: attempts >= 12. */
    boolean rule26Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 12;
    }

    /** PAY_RU_27: score > 9. */
    boolean rule27Score(PayRun payRun) {
        return payRun.getScore() > 9;
    }

    /** PAY_RU_28: term > 19. */
    boolean rule28Term(PayRun payRun) {
        return payRun.getTerm() > 19;
    }

    /** PAY_RU_29: priority > 39. */
    boolean rule29Priority(PayRun payRun) {
        return payRun.getPriority() > 39;
    }

    /** PAY_RU_30: ratePercent >= 21.28. */
    boolean rule30RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("21.28")) >= 0;
    }

    /** PAY_RU_31: limitAmount < 5000. */
    boolean rule31LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PAY_RU_32: feeAmount >= 10000. */
    boolean rule32FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PAY_RU_33: amount < 500. */
    boolean rule33Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PAY_RU_34: attempts < 24. */
    boolean rule34Attempts(PayRun payRun) {
        return payRun.getAttempts() < 24;
    }

    /** PAY_RU_35: score > 2. */
    boolean rule35Score(PayRun payRun) {
        return payRun.getScore() > 2;
    }

    /** PAY_RU_36: term < 16. */
    boolean rule36Term(PayRun payRun) {
        return payRun.getTerm() < 16;
    }

    /** PAY_RU_37: priority < 34. */
    boolean rule37Priority(PayRun payRun) {
        return payRun.getPriority() < 34;
    }

    /** PAY_RU_38: ratePercent >= 28.36. */
    boolean rule38RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("28.36")) >= 0;
    }

    /** PAY_RU_39: limitAmount < 5000. */
    boolean rule39LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PAY_RU_40: feeAmount > 1000. */
    boolean rule40FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PAY_RU_41: amount >= 2500. */
    boolean rule41Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PAY_RU_42: attempts >= 20. */
    boolean rule42Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 20;
    }

    /** PAY_RU_43: score < 34. */
    boolean rule43Score(PayRun payRun) {
        return payRun.getScore() < 34;
    }

    /** PAY_RU_44: term >= 25. */
    boolean rule44Term(PayRun payRun) {
        return payRun.getTerm() >= 25;
    }

    /** PAY_RU_45: priority > 12. */
    boolean rule45Priority(PayRun payRun) {
        return payRun.getPriority() > 12;
    }

    /** PAY_RU_46: ratePercent < 8.79. */
    boolean rule46RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("8.79")) < 0;
    }

    /** PAY_RU_47: limitAmount > 5000. */
    boolean rule47LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PAY_RU_48: feeAmount < 25000. */
    boolean rule48FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PAY_RU_49: amount > 10000. */
    boolean rule49Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PAY_RU_50: attempts > 25. */
    boolean rule50Attempts(PayRun payRun) {
        return payRun.getAttempts() > 25;
    }

    /** PAY_RU_51: score < 3. */
    boolean rule51Score(PayRun payRun) {
        return payRun.getScore() < 3;
    }

    /** PAY_RU_52: term > 33. */
    boolean rule52Term(PayRun payRun) {
        return payRun.getTerm() > 33;
    }

    /** PAY_RU_53: priority >= 6. */
    boolean rule53Priority(PayRun payRun) {
        return payRun.getPriority() >= 6;
    }

    /** PAY_RU_54: ratePercent >= 10.26. */
    boolean rule54RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("10.26")) >= 0;
    }

    /** PAY_RU_55: limitAmount > 25000. */
    boolean rule55LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PAY_RU_56: feeAmount < 10000. */
    boolean rule56FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PAY_RU_57: amount > 250. */
    boolean rule57Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PAY_RU_58: attempts < 31. */
    boolean rule58Attempts(PayRun payRun) {
        return payRun.getAttempts() < 31;
    }

    /** PAY_RU_59: score > 3. */
    boolean rule59Score(PayRun payRun) {
        return payRun.getScore() > 3;
    }

    /** PAY_RU_60: term >= 4. */
    boolean rule60Term(PayRun payRun) {
        return payRun.getTerm() >= 4;
    }

    /** PAY_RU_61: priority < 36. */
    boolean rule61Priority(PayRun payRun) {
        return payRun.getPriority() < 36;
    }

    /** PAY_RU_62: ratePercent > 7.66. */
    boolean rule62RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("7.66")) > 0;
    }

    /** PAY_RU_63: limitAmount > 1000. */
    boolean rule63LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PAY_RU_64: feeAmount < 2500. */
    boolean rule64FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PAY_RU_65: amount < 250. */
    boolean rule65Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAY_RU_66: attempts < 13. */
    boolean rule66Attempts(PayRun payRun) {
        return payRun.getAttempts() < 13;
    }

    /** PAY_RU_67: score < 19. */
    boolean rule67Score(PayRun payRun) {
        return payRun.getScore() < 19;
    }

    /** PAY_RU_68: term >= 34. */
    boolean rule68Term(PayRun payRun) {
        return payRun.getTerm() >= 34;
    }

    /** PAY_RU_69: priority < 6. */
    boolean rule69Priority(PayRun payRun) {
        return payRun.getPriority() < 6;
    }

    /** PAY_RU_70: ratePercent >= 10.06. */
    boolean rule70RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("10.06")) >= 0;
    }

    /** PAY_RU_71: limitAmount < 10000. */
    boolean rule71LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PAY_RU_72: feeAmount > 25000. */
    boolean rule72FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PAY_RU_73: amount > 500. */
    boolean rule73Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PAY_RU_74: attempts >= 3. */
    boolean rule74Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 3;
    }

    /** PAY_RU_75: score > 27. */
    boolean rule75Score(PayRun payRun) {
        return payRun.getScore() > 27;
    }

    /** PAY_RU_76: term > 8. */
    boolean rule76Term(PayRun payRun) {
        return payRun.getTerm() > 8;
    }

    /** PAY_RU_77: priority >= 31. */
    boolean rule77Priority(PayRun payRun) {
        return payRun.getPriority() >= 31;
    }

    /** PAY_RU_78: ratePercent >= 19.47. */
    boolean rule78RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("19.47")) >= 0;
    }

    /** PAY_RU_79: limitAmount >= 500. */
    boolean rule79LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAY_RU_80: feeAmount < 5000. */
    boolean rule80FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PAY_RU_81: amount < 250. */
    boolean rule81Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAY_RU_82: attempts > 13. */
    boolean rule82Attempts(PayRun payRun) {
        return payRun.getAttempts() > 13;
    }

    /** PAY_RU_83: score < 15. */
    boolean rule83Score(PayRun payRun) {
        return payRun.getScore() < 15;
    }

    /** PAY_RU_84: term > 11. */
    boolean rule84Term(PayRun payRun) {
        return payRun.getTerm() > 11;
    }

    /** PAY_RU_85: priority > 21. */
    boolean rule85Priority(PayRun payRun) {
        return payRun.getPriority() > 21;
    }

    /** PAY_RU_86: ratePercent >= 3.05. */
    boolean rule86RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("3.05")) >= 0;
    }

    /** PAY_RU_87: limitAmount >= 5000. */
    boolean rule87LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PAY_RU_88: feeAmount >= 250. */
    boolean rule88FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAY_RU_89: amount > 2500. */
    boolean rule89Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PAY_RU_90: attempts > 7. */
    boolean rule90Attempts(PayRun payRun) {
        return payRun.getAttempts() > 7;
    }

    /** PAY_RU_91: score >= 37. */
    boolean rule91Score(PayRun payRun) {
        return payRun.getScore() >= 37;
    }

    /** PAY_RU_92: term < 7. */
    boolean rule92Term(PayRun payRun) {
        return payRun.getTerm() < 7;
    }

    /** PAY_RU_93: priority >= 3. */
    boolean rule93Priority(PayRun payRun) {
        return payRun.getPriority() >= 3;
    }

    /** PAY_RU_94: ratePercent > 28.1. */
    boolean rule94RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("28.1")) > 0;
    }

    /** PAY_RU_95: limitAmount >= 250. */
    boolean rule95LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAY_RU_96: feeAmount < 2500. */
    boolean rule96FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PAY_RU_97: amount < 1000. */
    boolean rule97Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }
}

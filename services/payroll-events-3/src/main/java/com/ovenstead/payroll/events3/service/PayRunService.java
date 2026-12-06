package com.ovenstead.payroll.events3.service;

import com.ovenstead.payroll.events3.domain.PayRun;
import com.ovenstead.payroll.events3.repository.PayRunRepository;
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
        if (rule1FeeAmount(payRun)) {
            problems.add("PAY_RU_01");
        }
        if (rule2RatePercent(payRun)) {
            problems.add("PAY_RU_02");
        }
        if (rule3Attempts(payRun)) {
            problems.add("PAY_RU_03");
        }
        if (rule4Amount(payRun)) {
            problems.add("PAY_RU_04");
        }
        if (rule5Priority(payRun)) {
            problems.add("PAY_RU_05");
        }
        if (rule6Score(payRun)) {
            problems.add("PAY_RU_06");
        }
        if (rule7LimitAmount(payRun)) {
            problems.add("PAY_RU_07");
        }
        if (rule8Term(payRun)) {
            problems.add("PAY_RU_08");
        }
        if (rule9FeeAmount(payRun)) {
            problems.add("PAY_RU_09");
        }
        if (rule10RatePercent(payRun)) {
            problems.add("PAY_RU_10");
        }
        if (rule11Attempts(payRun)) {
            problems.add("PAY_RU_11");
        }
        if (rule12Amount(payRun)) {
            problems.add("PAY_RU_12");
        }
        if (rule13Priority(payRun)) {
            problems.add("PAY_RU_13");
        }
        if (rule14Score(payRun)) {
            problems.add("PAY_RU_14");
        }
        if (rule15LimitAmount(payRun)) {
            problems.add("PAY_RU_15");
        }
        if (rule16Term(payRun)) {
            problems.add("PAY_RU_16");
        }
        if (rule17FeeAmount(payRun)) {
            problems.add("PAY_RU_17");
        }
        if (rule18RatePercent(payRun)) {
            problems.add("PAY_RU_18");
        }
        if (rule19Attempts(payRun)) {
            problems.add("PAY_RU_19");
        }
        if (rule20Amount(payRun)) {
            problems.add("PAY_RU_20");
        }
        if (rule21Priority(payRun)) {
            problems.add("PAY_RU_21");
        }
        if (rule22Score(payRun)) {
            problems.add("PAY_RU_22");
        }
        if (rule23LimitAmount(payRun)) {
            problems.add("PAY_RU_23");
        }
        if (rule24Term(payRun)) {
            problems.add("PAY_RU_24");
        }
        if (rule25FeeAmount(payRun)) {
            problems.add("PAY_RU_25");
        }
        if (rule26RatePercent(payRun)) {
            problems.add("PAY_RU_26");
        }
        if (rule27Attempts(payRun)) {
            problems.add("PAY_RU_27");
        }
        if (rule28Amount(payRun)) {
            problems.add("PAY_RU_28");
        }
        if (rule29Priority(payRun)) {
            problems.add("PAY_RU_29");
        }
        if (rule30Score(payRun)) {
            problems.add("PAY_RU_30");
        }
        if (rule31LimitAmount(payRun)) {
            problems.add("PAY_RU_31");
        }
        if (rule32Term(payRun)) {
            problems.add("PAY_RU_32");
        }
        if (rule33FeeAmount(payRun)) {
            problems.add("PAY_RU_33");
        }
        if (rule34RatePercent(payRun)) {
            problems.add("PAY_RU_34");
        }
        if (rule35Attempts(payRun)) {
            problems.add("PAY_RU_35");
        }
        if (rule36Amount(payRun)) {
            problems.add("PAY_RU_36");
        }
        if (rule37Priority(payRun)) {
            problems.add("PAY_RU_37");
        }
        if (rule38Score(payRun)) {
            problems.add("PAY_RU_38");
        }
        if (rule39LimitAmount(payRun)) {
            problems.add("PAY_RU_39");
        }
        if (rule40Term(payRun)) {
            problems.add("PAY_RU_40");
        }
        if (rule41FeeAmount(payRun)) {
            problems.add("PAY_RU_41");
        }
        if (rule42RatePercent(payRun)) {
            problems.add("PAY_RU_42");
        }
        if (rule43Attempts(payRun)) {
            problems.add("PAY_RU_43");
        }
        if (rule44Amount(payRun)) {
            problems.add("PAY_RU_44");
        }
        if (rule45Priority(payRun)) {
            problems.add("PAY_RU_45");
        }
        if (rule46Score(payRun)) {
            problems.add("PAY_RU_46");
        }
        if (rule47LimitAmount(payRun)) {
            problems.add("PAY_RU_47");
        }
        if (rule48Term(payRun)) {
            problems.add("PAY_RU_48");
        }
        if (rule49FeeAmount(payRun)) {
            problems.add("PAY_RU_49");
        }
        if (rule50RatePercent(payRun)) {
            problems.add("PAY_RU_50");
        }
        if (rule51Attempts(payRun)) {
            problems.add("PAY_RU_51");
        }
        if (rule52Amount(payRun)) {
            problems.add("PAY_RU_52");
        }
        if (rule53Priority(payRun)) {
            problems.add("PAY_RU_53");
        }
        if (rule54Score(payRun)) {
            problems.add("PAY_RU_54");
        }
        if (rule55LimitAmount(payRun)) {
            problems.add("PAY_RU_55");
        }
        if (rule56Term(payRun)) {
            problems.add("PAY_RU_56");
        }
        if (rule57FeeAmount(payRun)) {
            problems.add("PAY_RU_57");
        }
        if (rule58RatePercent(payRun)) {
            problems.add("PAY_RU_58");
        }
        if (rule59Attempts(payRun)) {
            problems.add("PAY_RU_59");
        }
        if (rule60Amount(payRun)) {
            problems.add("PAY_RU_60");
        }
        if (rule61Priority(payRun)) {
            problems.add("PAY_RU_61");
        }
        if (rule62Score(payRun)) {
            problems.add("PAY_RU_62");
        }
        if (rule63LimitAmount(payRun)) {
            problems.add("PAY_RU_63");
        }
        if (rule64Term(payRun)) {
            problems.add("PAY_RU_64");
        }
        if (rule65FeeAmount(payRun)) {
            problems.add("PAY_RU_65");
        }
        if (rule66RatePercent(payRun)) {
            problems.add("PAY_RU_66");
        }
        if (rule67Attempts(payRun)) {
            problems.add("PAY_RU_67");
        }
        if (rule68Amount(payRun)) {
            problems.add("PAY_RU_68");
        }
        if (rule69Priority(payRun)) {
            problems.add("PAY_RU_69");
        }
        if (rule70Score(payRun)) {
            problems.add("PAY_RU_70");
        }
        if (rule71LimitAmount(payRun)) {
            problems.add("PAY_RU_71");
        }
        if (rule72Term(payRun)) {
            problems.add("PAY_RU_72");
        }
        if (rule73FeeAmount(payRun)) {
            problems.add("PAY_RU_73");
        }
        if (rule74RatePercent(payRun)) {
            problems.add("PAY_RU_74");
        }
        if (rule75Attempts(payRun)) {
            problems.add("PAY_RU_75");
        }
        if (rule76Amount(payRun)) {
            problems.add("PAY_RU_76");
        }
        if (rule77Priority(payRun)) {
            problems.add("PAY_RU_77");
        }
        if (rule78Score(payRun)) {
            problems.add("PAY_RU_78");
        }
        if (rule79LimitAmount(payRun)) {
            problems.add("PAY_RU_79");
        }
        if (rule80Term(payRun)) {
            problems.add("PAY_RU_80");
        }
        if (rule81FeeAmount(payRun)) {
            problems.add("PAY_RU_81");
        }
        if (rule82RatePercent(payRun)) {
            problems.add("PAY_RU_82");
        }
        if (rule83Attempts(payRun)) {
            problems.add("PAY_RU_83");
        }
        if (rule84Amount(payRun)) {
            problems.add("PAY_RU_84");
        }
        if (rule85Priority(payRun)) {
            problems.add("PAY_RU_85");
        }
        if (rule86Score(payRun)) {
            problems.add("PAY_RU_86");
        }
        if (rule87LimitAmount(payRun)) {
            problems.add("PAY_RU_87");
        }
        if (rule88Term(payRun)) {
            problems.add("PAY_RU_88");
        }
        if (rule89FeeAmount(payRun)) {
            problems.add("PAY_RU_89");
        }
        if (rule90RatePercent(payRun)) {
            problems.add("PAY_RU_90");
        }
        if (rule91Attempts(payRun)) {
            problems.add("PAY_RU_91");
        }
        if (rule92Amount(payRun)) {
            problems.add("PAY_RU_92");
        }
        if (rule93Priority(payRun)) {
            problems.add("PAY_RU_93");
        }
        if (rule94Score(payRun)) {
            problems.add("PAY_RU_94");
        }
        if (rule95LimitAmount(payRun)) {
            problems.add("PAY_RU_95");
        }
        if (rule96Term(payRun)) {
            problems.add("PAY_RU_96");
        }
        if (rule97FeeAmount(payRun)) {
            problems.add("PAY_RU_97");
        }
        return problems;
    }

    /** PAY_RU_01: feeAmount > 500. */
    boolean rule1FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PAY_RU_02: ratePercent >= 16.84. */
    boolean rule2RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("16.84")) >= 0;
    }

    /** PAY_RU_03: attempts > 23. */
    boolean rule3Attempts(PayRun payRun) {
        return payRun.getAttempts() > 23;
    }

    /** PAY_RU_04: amount < 1000. */
    boolean rule4Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAY_RU_05: priority < 29. */
    boolean rule5Priority(PayRun payRun) {
        return payRun.getPriority() < 29;
    }

    /** PAY_RU_06: score >= 27. */
    boolean rule6Score(PayRun payRun) {
        return payRun.getScore() >= 27;
    }

    /** PAY_RU_07: limitAmount >= 5000. */
    boolean rule7LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PAY_RU_08: term >= 8. */
    boolean rule8Term(PayRun payRun) {
        return payRun.getTerm() >= 8;
    }

    /** PAY_RU_09: feeAmount > 25000. */
    boolean rule9FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PAY_RU_10: ratePercent < 14.25. */
    boolean rule10RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("14.25")) < 0;
    }

    /** PAY_RU_11: attempts > 10. */
    boolean rule11Attempts(PayRun payRun) {
        return payRun.getAttempts() > 10;
    }

    /** PAY_RU_12: amount > 1000. */
    boolean rule12Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PAY_RU_13: priority >= 7. */
    boolean rule13Priority(PayRun payRun) {
        return payRun.getPriority() >= 7;
    }

    /** PAY_RU_14: score >= 21. */
    boolean rule14Score(PayRun payRun) {
        return payRun.getScore() >= 21;
    }

    /** PAY_RU_15: limitAmount < 250. */
    boolean rule15LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PAY_RU_16: term > 9. */
    boolean rule16Term(PayRun payRun) {
        return payRun.getTerm() > 9;
    }

    /** PAY_RU_17: feeAmount < 1000. */
    boolean rule17FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAY_RU_18: ratePercent < 21.53. */
    boolean rule18RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("21.53")) < 0;
    }

    /** PAY_RU_19: attempts < 4. */
    boolean rule19Attempts(PayRun payRun) {
        return payRun.getAttempts() < 4;
    }

    /** PAY_RU_20: amount >= 500. */
    boolean rule20Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAY_RU_21: priority < 34. */
    boolean rule21Priority(PayRun payRun) {
        return payRun.getPriority() < 34;
    }

    /** PAY_RU_22: score > 35. */
    boolean rule22Score(PayRun payRun) {
        return payRun.getScore() > 35;
    }

    /** PAY_RU_23: limitAmount < 5000. */
    boolean rule23LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PAY_RU_24: term < 15. */
    boolean rule24Term(PayRun payRun) {
        return payRun.getTerm() < 15;
    }

    /** PAY_RU_25: feeAmount < 500. */
    boolean rule25FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PAY_RU_26: ratePercent > 17.26. */
    boolean rule26RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("17.26")) > 0;
    }

    /** PAY_RU_27: attempts > 28. */
    boolean rule27Attempts(PayRun payRun) {
        return payRun.getAttempts() > 28;
    }

    /** PAY_RU_28: amount < 10000. */
    boolean rule28Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PAY_RU_29: priority > 28. */
    boolean rule29Priority(PayRun payRun) {
        return payRun.getPriority() > 28;
    }

    /** PAY_RU_30: score < 12. */
    boolean rule30Score(PayRun payRun) {
        return payRun.getScore() < 12;
    }

    /** PAY_RU_31: limitAmount >= 250. */
    boolean rule31LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAY_RU_32: term < 19. */
    boolean rule32Term(PayRun payRun) {
        return payRun.getTerm() < 19;
    }

    /** PAY_RU_33: feeAmount < 1000. */
    boolean rule33FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PAY_RU_34: ratePercent > 19.73. */
    boolean rule34RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("19.73")) > 0;
    }

    /** PAY_RU_35: attempts < 38. */
    boolean rule35Attempts(PayRun payRun) {
        return payRun.getAttempts() < 38;
    }

    /** PAY_RU_36: amount < 2500. */
    boolean rule36Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PAY_RU_37: priority < 2. */
    boolean rule37Priority(PayRun payRun) {
        return payRun.getPriority() < 2;
    }

    /** PAY_RU_38: score >= 32. */
    boolean rule38Score(PayRun payRun) {
        return payRun.getScore() >= 32;
    }

    /** PAY_RU_39: limitAmount >= 25000. */
    boolean rule39LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PAY_RU_40: term >= 22. */
    boolean rule40Term(PayRun payRun) {
        return payRun.getTerm() >= 22;
    }

    /** PAY_RU_41: feeAmount < 2500. */
    boolean rule41FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PAY_RU_42: ratePercent >= 19.63. */
    boolean rule42RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("19.63")) >= 0;
    }

    /** PAY_RU_43: attempts < 14. */
    boolean rule43Attempts(PayRun payRun) {
        return payRun.getAttempts() < 14;
    }

    /** PAY_RU_44: amount >= 250. */
    boolean rule44Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAY_RU_45: priority >= 7. */
    boolean rule45Priority(PayRun payRun) {
        return payRun.getPriority() >= 7;
    }

    /** PAY_RU_46: score < 4. */
    boolean rule46Score(PayRun payRun) {
        return payRun.getScore() < 4;
    }

    /** PAY_RU_47: limitAmount > 1000. */
    boolean rule47LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PAY_RU_48: term >= 33. */
    boolean rule48Term(PayRun payRun) {
        return payRun.getTerm() >= 33;
    }

    /** PAY_RU_49: feeAmount >= 250. */
    boolean rule49FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PAY_RU_50: ratePercent > 8.53. */
    boolean rule50RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("8.53")) > 0;
    }

    /** PAY_RU_51: attempts >= 23. */
    boolean rule51Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 23;
    }

    /** PAY_RU_52: amount > 1000. */
    boolean rule52Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PAY_RU_53: priority > 23. */
    boolean rule53Priority(PayRun payRun) {
        return payRun.getPriority() > 23;
    }

    /** PAY_RU_54: score >= 12. */
    boolean rule54Score(PayRun payRun) {
        return payRun.getScore() >= 12;
    }

    /** PAY_RU_55: limitAmount > 25000. */
    boolean rule55LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PAY_RU_56: term >= 19. */
    boolean rule56Term(PayRun payRun) {
        return payRun.getTerm() >= 19;
    }

    /** PAY_RU_57: feeAmount > 5000. */
    boolean rule57FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PAY_RU_58: ratePercent >= 15.91. */
    boolean rule58RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("15.91")) >= 0;
    }

    /** PAY_RU_59: attempts < 13. */
    boolean rule59Attempts(PayRun payRun) {
        return payRun.getAttempts() < 13;
    }

    /** PAY_RU_60: amount > 1000. */
    boolean rule60Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PAY_RU_61: priority > 2. */
    boolean rule61Priority(PayRun payRun) {
        return payRun.getPriority() > 2;
    }

    /** PAY_RU_62: score > 13. */
    boolean rule62Score(PayRun payRun) {
        return payRun.getScore() > 13;
    }

    /** PAY_RU_63: limitAmount > 10000. */
    boolean rule63LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PAY_RU_64: term >= 26. */
    boolean rule64Term(PayRun payRun) {
        return payRun.getTerm() >= 26;
    }

    /** PAY_RU_65: feeAmount < 10000. */
    boolean rule65FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PAY_RU_66: ratePercent > 3.32. */
    boolean rule66RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("3.32")) > 0;
    }

    /** PAY_RU_67: attempts > 20. */
    boolean rule67Attempts(PayRun payRun) {
        return payRun.getAttempts() > 20;
    }

    /** PAY_RU_68: amount < 25000. */
    boolean rule68Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PAY_RU_69: priority < 35. */
    boolean rule69Priority(PayRun payRun) {
        return payRun.getPriority() < 35;
    }

    /** PAY_RU_70: score < 17. */
    boolean rule70Score(PayRun payRun) {
        return payRun.getScore() < 17;
    }

    /** PAY_RU_71: limitAmount < 5000. */
    boolean rule71LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PAY_RU_72: term > 27. */
    boolean rule72Term(PayRun payRun) {
        return payRun.getTerm() > 27;
    }

    /** PAY_RU_73: feeAmount >= 500. */
    boolean rule73FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PAY_RU_74: ratePercent > 12.64. */
    boolean rule74RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("12.64")) > 0;
    }

    /** PAY_RU_75: attempts >= 39. */
    boolean rule75Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 39;
    }

    /** PAY_RU_76: amount > 10000. */
    boolean rule76Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PAY_RU_77: priority < 26. */
    boolean rule77Priority(PayRun payRun) {
        return payRun.getPriority() < 26;
    }

    /** PAY_RU_78: score > 28. */
    boolean rule78Score(PayRun payRun) {
        return payRun.getScore() > 28;
    }

    /** PAY_RU_79: limitAmount > 25000. */
    boolean rule79LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PAY_RU_80: term < 5. */
    boolean rule80Term(PayRun payRun) {
        return payRun.getTerm() < 5;
    }

    /** PAY_RU_81: feeAmount >= 25000. */
    boolean rule81FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PAY_RU_82: ratePercent < 26.87. */
    boolean rule82RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("26.87")) < 0;
    }

    /** PAY_RU_83: attempts >= 23. */
    boolean rule83Attempts(PayRun payRun) {
        return payRun.getAttempts() >= 23;
    }

    /** PAY_RU_84: amount >= 1000. */
    boolean rule84Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PAY_RU_85: priority > 16. */
    boolean rule85Priority(PayRun payRun) {
        return payRun.getPriority() > 16;
    }

    /** PAY_RU_86: score > 4. */
    boolean rule86Score(PayRun payRun) {
        return payRun.getScore() > 4;
    }

    /** PAY_RU_87: limitAmount >= 25000. */
    boolean rule87LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PAY_RU_88: term >= 9. */
    boolean rule88Term(PayRun payRun) {
        return payRun.getTerm() >= 9;
    }

    /** PAY_RU_89: feeAmount < 25000. */
    boolean rule89FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PAY_RU_90: ratePercent >= 25.92. */
    boolean rule90RatePercent(PayRun payRun) {
        return payRun.getRatePercent() != null && payRun.getRatePercent().compareTo(new BigDecimal("25.92")) >= 0;
    }

    /** PAY_RU_91: attempts > 9. */
    boolean rule91Attempts(PayRun payRun) {
        return payRun.getAttempts() > 9;
    }

    /** PAY_RU_92: amount > 500. */
    boolean rule92Amount(PayRun payRun) {
        return payRun.getAmount() != null && payRun.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PAY_RU_93: priority >= 16. */
    boolean rule93Priority(PayRun payRun) {
        return payRun.getPriority() >= 16;
    }

    /** PAY_RU_94: score > 10. */
    boolean rule94Score(PayRun payRun) {
        return payRun.getScore() > 10;
    }

    /** PAY_RU_95: limitAmount > 2500. */
    boolean rule95LimitAmount(PayRun payRun) {
        return payRun.getLimitAmount() != null && payRun.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PAY_RU_96: term > 4. */
    boolean rule96Term(PayRun payRun) {
        return payRun.getTerm() > 4;
    }

    /** PAY_RU_97: feeAmount >= 500. */
    boolean rule97FeeAmount(PayRun payRun) {
        return payRun.getFeeAmount() != null && payRun.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }
}

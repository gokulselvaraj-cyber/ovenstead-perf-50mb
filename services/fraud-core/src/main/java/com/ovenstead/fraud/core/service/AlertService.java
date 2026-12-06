package com.ovenstead.fraud.core.service;

import com.ovenstead.fraud.core.domain.Alert;
import com.ovenstead.fraud.core.repository.AlertRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Alert. Thresholds agreed with the fraud product owner. */
public class AlertService {

    private final AlertRepository repository;

    public AlertService(AlertRepository repository) {
        this.repository = repository;
    }

    public Alert create(Alert alert) {
        List<String> problems = validate(alert);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(alert);
    }

    public List<String> validate(Alert alert) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(alert)) {
            problems.add("ALERT_01");
        }
        if (rule2LimitAmount(alert)) {
            problems.add("ALERT_02");
        }
        if (rule3Priority(alert)) {
            problems.add("ALERT_03");
        }
        if (rule4Score(alert)) {
            problems.add("ALERT_04");
        }
        if (rule5Amount(alert)) {
            problems.add("ALERT_05");
        }
        if (rule6Attempts(alert)) {
            problems.add("ALERT_06");
        }
        if (rule7Term(alert)) {
            problems.add("ALERT_07");
        }
        if (rule8RatePercent(alert)) {
            problems.add("ALERT_08");
        }
        if (rule9FeeAmount(alert)) {
            problems.add("ALERT_09");
        }
        if (rule10LimitAmount(alert)) {
            problems.add("ALERT_10");
        }
        if (rule11Priority(alert)) {
            problems.add("ALERT_11");
        }
        if (rule12Score(alert)) {
            problems.add("ALERT_12");
        }
        if (rule13Amount(alert)) {
            problems.add("ALERT_13");
        }
        if (rule14Attempts(alert)) {
            problems.add("ALERT_14");
        }
        if (rule15Term(alert)) {
            problems.add("ALERT_15");
        }
        if (rule16RatePercent(alert)) {
            problems.add("ALERT_16");
        }
        if (rule17FeeAmount(alert)) {
            problems.add("ALERT_17");
        }
        if (rule18LimitAmount(alert)) {
            problems.add("ALERT_18");
        }
        if (rule19Priority(alert)) {
            problems.add("ALERT_19");
        }
        if (rule20Score(alert)) {
            problems.add("ALERT_20");
        }
        if (rule21Amount(alert)) {
            problems.add("ALERT_21");
        }
        if (rule22Attempts(alert)) {
            problems.add("ALERT_22");
        }
        if (rule23Term(alert)) {
            problems.add("ALERT_23");
        }
        if (rule24RatePercent(alert)) {
            problems.add("ALERT_24");
        }
        if (rule25FeeAmount(alert)) {
            problems.add("ALERT_25");
        }
        if (rule26LimitAmount(alert)) {
            problems.add("ALERT_26");
        }
        if (rule27Priority(alert)) {
            problems.add("ALERT_27");
        }
        if (rule28Score(alert)) {
            problems.add("ALERT_28");
        }
        if (rule29Amount(alert)) {
            problems.add("ALERT_29");
        }
        if (rule30Attempts(alert)) {
            problems.add("ALERT_30");
        }
        if (rule31Term(alert)) {
            problems.add("ALERT_31");
        }
        if (rule32RatePercent(alert)) {
            problems.add("ALERT_32");
        }
        if (rule33FeeAmount(alert)) {
            problems.add("ALERT_33");
        }
        if (rule34LimitAmount(alert)) {
            problems.add("ALERT_34");
        }
        if (rule35Priority(alert)) {
            problems.add("ALERT_35");
        }
        if (rule36Score(alert)) {
            problems.add("ALERT_36");
        }
        if (rule37Amount(alert)) {
            problems.add("ALERT_37");
        }
        if (rule38Attempts(alert)) {
            problems.add("ALERT_38");
        }
        if (rule39Term(alert)) {
            problems.add("ALERT_39");
        }
        if (rule40RatePercent(alert)) {
            problems.add("ALERT_40");
        }
        if (rule41FeeAmount(alert)) {
            problems.add("ALERT_41");
        }
        if (rule42LimitAmount(alert)) {
            problems.add("ALERT_42");
        }
        if (rule43Priority(alert)) {
            problems.add("ALERT_43");
        }
        if (rule44Score(alert)) {
            problems.add("ALERT_44");
        }
        if (rule45Amount(alert)) {
            problems.add("ALERT_45");
        }
        if (rule46Attempts(alert)) {
            problems.add("ALERT_46");
        }
        if (rule47Term(alert)) {
            problems.add("ALERT_47");
        }
        if (rule48RatePercent(alert)) {
            problems.add("ALERT_48");
        }
        if (rule49FeeAmount(alert)) {
            problems.add("ALERT_49");
        }
        if (rule50LimitAmount(alert)) {
            problems.add("ALERT_50");
        }
        if (rule51Priority(alert)) {
            problems.add("ALERT_51");
        }
        if (rule52Score(alert)) {
            problems.add("ALERT_52");
        }
        if (rule53Amount(alert)) {
            problems.add("ALERT_53");
        }
        if (rule54Attempts(alert)) {
            problems.add("ALERT_54");
        }
        if (rule55Term(alert)) {
            problems.add("ALERT_55");
        }
        if (rule56RatePercent(alert)) {
            problems.add("ALERT_56");
        }
        if (rule57FeeAmount(alert)) {
            problems.add("ALERT_57");
        }
        if (rule58LimitAmount(alert)) {
            problems.add("ALERT_58");
        }
        if (rule59Priority(alert)) {
            problems.add("ALERT_59");
        }
        if (rule60Score(alert)) {
            problems.add("ALERT_60");
        }
        if (rule61Amount(alert)) {
            problems.add("ALERT_61");
        }
        if (rule62Attempts(alert)) {
            problems.add("ALERT_62");
        }
        if (rule63Term(alert)) {
            problems.add("ALERT_63");
        }
        if (rule64RatePercent(alert)) {
            problems.add("ALERT_64");
        }
        if (rule65FeeAmount(alert)) {
            problems.add("ALERT_65");
        }
        if (rule66LimitAmount(alert)) {
            problems.add("ALERT_66");
        }
        if (rule67Priority(alert)) {
            problems.add("ALERT_67");
        }
        if (rule68Score(alert)) {
            problems.add("ALERT_68");
        }
        if (rule69Amount(alert)) {
            problems.add("ALERT_69");
        }
        if (rule70Attempts(alert)) {
            problems.add("ALERT_70");
        }
        if (rule71Term(alert)) {
            problems.add("ALERT_71");
        }
        if (rule72RatePercent(alert)) {
            problems.add("ALERT_72");
        }
        if (rule73FeeAmount(alert)) {
            problems.add("ALERT_73");
        }
        if (rule74LimitAmount(alert)) {
            problems.add("ALERT_74");
        }
        if (rule75Priority(alert)) {
            problems.add("ALERT_75");
        }
        if (rule76Score(alert)) {
            problems.add("ALERT_76");
        }
        if (rule77Amount(alert)) {
            problems.add("ALERT_77");
        }
        if (rule78Attempts(alert)) {
            problems.add("ALERT_78");
        }
        if (rule79Term(alert)) {
            problems.add("ALERT_79");
        }
        if (rule80RatePercent(alert)) {
            problems.add("ALERT_80");
        }
        if (rule81FeeAmount(alert)) {
            problems.add("ALERT_81");
        }
        if (rule82LimitAmount(alert)) {
            problems.add("ALERT_82");
        }
        if (rule83Priority(alert)) {
            problems.add("ALERT_83");
        }
        if (rule84Score(alert)) {
            problems.add("ALERT_84");
        }
        if (rule85Amount(alert)) {
            problems.add("ALERT_85");
        }
        if (rule86Attempts(alert)) {
            problems.add("ALERT_86");
        }
        if (rule87Term(alert)) {
            problems.add("ALERT_87");
        }
        if (rule88RatePercent(alert)) {
            problems.add("ALERT_88");
        }
        if (rule89FeeAmount(alert)) {
            problems.add("ALERT_89");
        }
        if (rule90LimitAmount(alert)) {
            problems.add("ALERT_90");
        }
        if (rule91Priority(alert)) {
            problems.add("ALERT_91");
        }
        if (rule92Score(alert)) {
            problems.add("ALERT_92");
        }
        if (rule93Amount(alert)) {
            problems.add("ALERT_93");
        }
        if (rule94Attempts(alert)) {
            problems.add("ALERT_94");
        }
        if (rule95Term(alert)) {
            problems.add("ALERT_95");
        }
        if (rule96RatePercent(alert)) {
            problems.add("ALERT_96");
        }
        if (rule97FeeAmount(alert)) {
            problems.add("ALERT_97");
        }
        return problems;
    }

    /** ALERT_01: feeAmount > 500. */
    boolean rule1FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ALERT_02: limitAmount > 500. */
    boolean rule2LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ALERT_03: priority < 2. */
    boolean rule3Priority(Alert alert) {
        return alert.getPriority() < 2;
    }

    /** ALERT_04: score < 33. */
    boolean rule4Score(Alert alert) {
        return alert.getScore() < 33;
    }

    /** ALERT_05: amount < 10000. */
    boolean rule5Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ALERT_06: attempts >= 20. */
    boolean rule6Attempts(Alert alert) {
        return alert.getAttempts() >= 20;
    }

    /** ALERT_07: term < 25. */
    boolean rule7Term(Alert alert) {
        return alert.getTerm() < 25;
    }

    /** ALERT_08: ratePercent < 26.27. */
    boolean rule8RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("26.27")) < 0;
    }

    /** ALERT_09: feeAmount < 500. */
    boolean rule9FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** ALERT_10: limitAmount >= 500. */
    boolean rule10LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** ALERT_11: priority < 16. */
    boolean rule11Priority(Alert alert) {
        return alert.getPriority() < 16;
    }

    /** ALERT_12: score >= 38. */
    boolean rule12Score(Alert alert) {
        return alert.getScore() >= 38;
    }

    /** ALERT_13: amount < 1000. */
    boolean rule13Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ALERT_14: attempts < 12. */
    boolean rule14Attempts(Alert alert) {
        return alert.getAttempts() < 12;
    }

    /** ALERT_15: term >= 30. */
    boolean rule15Term(Alert alert) {
        return alert.getTerm() >= 30;
    }

    /** ALERT_16: ratePercent < 12.77. */
    boolean rule16RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("12.77")) < 0;
    }

    /** ALERT_17: feeAmount > 2500. */
    boolean rule17FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ALERT_18: limitAmount < 10000. */
    boolean rule18LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ALERT_19: priority < 5. */
    boolean rule19Priority(Alert alert) {
        return alert.getPriority() < 5;
    }

    /** ALERT_20: score >= 8. */
    boolean rule20Score(Alert alert) {
        return alert.getScore() >= 8;
    }

    /** ALERT_21: amount < 25000. */
    boolean rule21Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ALERT_22: attempts >= 26. */
    boolean rule22Attempts(Alert alert) {
        return alert.getAttempts() >= 26;
    }

    /** ALERT_23: term > 31. */
    boolean rule23Term(Alert alert) {
        return alert.getTerm() > 31;
    }

    /** ALERT_24: ratePercent >= 22.2. */
    boolean rule24RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("22.2")) >= 0;
    }

    /** ALERT_25: feeAmount >= 500. */
    boolean rule25FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** ALERT_26: limitAmount > 250. */
    boolean rule26LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** ALERT_27: priority >= 7. */
    boolean rule27Priority(Alert alert) {
        return alert.getPriority() >= 7;
    }

    /** ALERT_28: score < 12. */
    boolean rule28Score(Alert alert) {
        return alert.getScore() < 12;
    }

    /** ALERT_29: amount < 25000. */
    boolean rule29Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ALERT_30: attempts > 36. */
    boolean rule30Attempts(Alert alert) {
        return alert.getAttempts() > 36;
    }

    /** ALERT_31: term >= 20. */
    boolean rule31Term(Alert alert) {
        return alert.getTerm() >= 20;
    }

    /** ALERT_32: ratePercent >= 10.83. */
    boolean rule32RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("10.83")) >= 0;
    }

    /** ALERT_33: feeAmount > 1000. */
    boolean rule33FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ALERT_34: limitAmount < 2500. */
    boolean rule34LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** ALERT_35: priority > 2. */
    boolean rule35Priority(Alert alert) {
        return alert.getPriority() > 2;
    }

    /** ALERT_36: score > 16. */
    boolean rule36Score(Alert alert) {
        return alert.getScore() > 16;
    }

    /** ALERT_37: amount > 5000. */
    boolean rule37Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ALERT_38: attempts > 9. */
    boolean rule38Attempts(Alert alert) {
        return alert.getAttempts() > 9;
    }

    /** ALERT_39: term < 26. */
    boolean rule39Term(Alert alert) {
        return alert.getTerm() < 26;
    }

    /** ALERT_40: ratePercent >= 25.22. */
    boolean rule40RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("25.22")) >= 0;
    }

    /** ALERT_41: feeAmount < 25000. */
    boolean rule41FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ALERT_42: limitAmount > 10000. */
    boolean rule42LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ALERT_43: priority < 25. */
    boolean rule43Priority(Alert alert) {
        return alert.getPriority() < 25;
    }

    /** ALERT_44: score >= 11. */
    boolean rule44Score(Alert alert) {
        return alert.getScore() >= 11;
    }

    /** ALERT_45: amount < 1000. */
    boolean rule45Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ALERT_46: attempts < 26. */
    boolean rule46Attempts(Alert alert) {
        return alert.getAttempts() < 26;
    }

    /** ALERT_47: term < 17. */
    boolean rule47Term(Alert alert) {
        return alert.getTerm() < 17;
    }

    /** ALERT_48: ratePercent < 6.39. */
    boolean rule48RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("6.39")) < 0;
    }

    /** ALERT_49: feeAmount > 1000. */
    boolean rule49FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ALERT_50: limitAmount >= 1000. */
    boolean rule50LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** ALERT_51: priority < 5. */
    boolean rule51Priority(Alert alert) {
        return alert.getPriority() < 5;
    }

    /** ALERT_52: score < 20. */
    boolean rule52Score(Alert alert) {
        return alert.getScore() < 20;
    }

    /** ALERT_53: amount > 500. */
    boolean rule53Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ALERT_54: attempts > 2. */
    boolean rule54Attempts(Alert alert) {
        return alert.getAttempts() > 2;
    }

    /** ALERT_55: term > 4. */
    boolean rule55Term(Alert alert) {
        return alert.getTerm() > 4;
    }

    /** ALERT_56: ratePercent >= 29.26. */
    boolean rule56RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("29.26")) >= 0;
    }

    /** ALERT_57: feeAmount > 500. */
    boolean rule57FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ALERT_58: limitAmount < 250. */
    boolean rule58LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ALERT_59: priority >= 31. */
    boolean rule59Priority(Alert alert) {
        return alert.getPriority() >= 31;
    }

    /** ALERT_60: score >= 5. */
    boolean rule60Score(Alert alert) {
        return alert.getScore() >= 5;
    }

    /** ALERT_61: amount < 500. */
    boolean rule61Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** ALERT_62: attempts >= 32. */
    boolean rule62Attempts(Alert alert) {
        return alert.getAttempts() >= 32;
    }

    /** ALERT_63: term < 39. */
    boolean rule63Term(Alert alert) {
        return alert.getTerm() < 39;
    }

    /** ALERT_64: ratePercent >= 23.98. */
    boolean rule64RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("23.98")) >= 0;
    }

    /** ALERT_65: feeAmount > 250. */
    boolean rule65FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** ALERT_66: limitAmount > 2500. */
    boolean rule66LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ALERT_67: priority > 8. */
    boolean rule67Priority(Alert alert) {
        return alert.getPriority() > 8;
    }

    /** ALERT_68: score >= 36. */
    boolean rule68Score(Alert alert) {
        return alert.getScore() >= 36;
    }

    /** ALERT_69: amount < 250. */
    boolean rule69Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ALERT_70: attempts > 13. */
    boolean rule70Attempts(Alert alert) {
        return alert.getAttempts() > 13;
    }

    /** ALERT_71: term > 25. */
    boolean rule71Term(Alert alert) {
        return alert.getTerm() > 25;
    }

    /** ALERT_72: ratePercent < 1.65. */
    boolean rule72RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("1.65")) < 0;
    }

    /** ALERT_73: feeAmount < 500. */
    boolean rule73FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** ALERT_74: limitAmount < 250. */
    boolean rule74LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ALERT_75: priority >= 27. */
    boolean rule75Priority(Alert alert) {
        return alert.getPriority() >= 27;
    }

    /** ALERT_76: score < 23. */
    boolean rule76Score(Alert alert) {
        return alert.getScore() < 23;
    }

    /** ALERT_77: amount > 5000. */
    boolean rule77Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ALERT_78: attempts >= 24. */
    boolean rule78Attempts(Alert alert) {
        return alert.getAttempts() >= 24;
    }

    /** ALERT_79: term > 29. */
    boolean rule79Term(Alert alert) {
        return alert.getTerm() > 29;
    }

    /** ALERT_80: ratePercent >= 3.77. */
    boolean rule80RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("3.77")) >= 0;
    }

    /** ALERT_81: feeAmount > 1000. */
    boolean rule81FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ALERT_82: limitAmount < 10000. */
    boolean rule82LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ALERT_83: priority < 36. */
    boolean rule83Priority(Alert alert) {
        return alert.getPriority() < 36;
    }

    /** ALERT_84: score >= 12. */
    boolean rule84Score(Alert alert) {
        return alert.getScore() >= 12;
    }

    /** ALERT_85: amount < 1000. */
    boolean rule85Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ALERT_86: attempts >= 13. */
    boolean rule86Attempts(Alert alert) {
        return alert.getAttempts() >= 13;
    }

    /** ALERT_87: term > 4. */
    boolean rule87Term(Alert alert) {
        return alert.getTerm() > 4;
    }

    /** ALERT_88: ratePercent >= 22.49. */
    boolean rule88RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("22.49")) >= 0;
    }

    /** ALERT_89: feeAmount > 5000. */
    boolean rule89FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ALERT_90: limitAmount >= 2500. */
    boolean rule90LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ALERT_91: priority < 35. */
    boolean rule91Priority(Alert alert) {
        return alert.getPriority() < 35;
    }

    /** ALERT_92: score > 30. */
    boolean rule92Score(Alert alert) {
        return alert.getScore() > 30;
    }

    /** ALERT_93: amount < 250. */
    boolean rule93Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ALERT_94: attempts > 27. */
    boolean rule94Attempts(Alert alert) {
        return alert.getAttempts() > 27;
    }

    /** ALERT_95: term > 28. */
    boolean rule95Term(Alert alert) {
        return alert.getTerm() > 28;
    }

    /** ALERT_96: ratePercent > 6.88. */
    boolean rule96RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("6.88")) > 0;
    }

    /** ALERT_97: feeAmount > 500. */
    boolean rule97FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }
}

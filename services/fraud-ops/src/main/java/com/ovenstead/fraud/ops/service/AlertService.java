package com.ovenstead.fraud.ops.service;

import com.ovenstead.fraud.ops.domain.Alert;
import com.ovenstead.fraud.ops.repository.AlertRepository;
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
        if (rule1Attempts(alert)) {
            problems.add("ALERT_01");
        }
        if (rule2FeeAmount(alert)) {
            problems.add("ALERT_02");
        }
        if (rule3Score(alert)) {
            problems.add("ALERT_03");
        }
        if (rule4LimitAmount(alert)) {
            problems.add("ALERT_04");
        }
        if (rule5Amount(alert)) {
            problems.add("ALERT_05");
        }
        if (rule6Term(alert)) {
            problems.add("ALERT_06");
        }
        if (rule7RatePercent(alert)) {
            problems.add("ALERT_07");
        }
        if (rule8Priority(alert)) {
            problems.add("ALERT_08");
        }
        if (rule9Attempts(alert)) {
            problems.add("ALERT_09");
        }
        if (rule10FeeAmount(alert)) {
            problems.add("ALERT_10");
        }
        if (rule11Score(alert)) {
            problems.add("ALERT_11");
        }
        if (rule12LimitAmount(alert)) {
            problems.add("ALERT_12");
        }
        if (rule13Amount(alert)) {
            problems.add("ALERT_13");
        }
        if (rule14Term(alert)) {
            problems.add("ALERT_14");
        }
        if (rule15RatePercent(alert)) {
            problems.add("ALERT_15");
        }
        if (rule16Priority(alert)) {
            problems.add("ALERT_16");
        }
        if (rule17Attempts(alert)) {
            problems.add("ALERT_17");
        }
        if (rule18FeeAmount(alert)) {
            problems.add("ALERT_18");
        }
        if (rule19Score(alert)) {
            problems.add("ALERT_19");
        }
        if (rule20LimitAmount(alert)) {
            problems.add("ALERT_20");
        }
        if (rule21Amount(alert)) {
            problems.add("ALERT_21");
        }
        if (rule22Term(alert)) {
            problems.add("ALERT_22");
        }
        if (rule23RatePercent(alert)) {
            problems.add("ALERT_23");
        }
        if (rule24Priority(alert)) {
            problems.add("ALERT_24");
        }
        if (rule25Attempts(alert)) {
            problems.add("ALERT_25");
        }
        if (rule26FeeAmount(alert)) {
            problems.add("ALERT_26");
        }
        if (rule27Score(alert)) {
            problems.add("ALERT_27");
        }
        if (rule28LimitAmount(alert)) {
            problems.add("ALERT_28");
        }
        if (rule29Amount(alert)) {
            problems.add("ALERT_29");
        }
        if (rule30Term(alert)) {
            problems.add("ALERT_30");
        }
        if (rule31RatePercent(alert)) {
            problems.add("ALERT_31");
        }
        if (rule32Priority(alert)) {
            problems.add("ALERT_32");
        }
        if (rule33Attempts(alert)) {
            problems.add("ALERT_33");
        }
        if (rule34FeeAmount(alert)) {
            problems.add("ALERT_34");
        }
        if (rule35Score(alert)) {
            problems.add("ALERT_35");
        }
        if (rule36LimitAmount(alert)) {
            problems.add("ALERT_36");
        }
        if (rule37Amount(alert)) {
            problems.add("ALERT_37");
        }
        if (rule38Term(alert)) {
            problems.add("ALERT_38");
        }
        if (rule39RatePercent(alert)) {
            problems.add("ALERT_39");
        }
        if (rule40Priority(alert)) {
            problems.add("ALERT_40");
        }
        if (rule41Attempts(alert)) {
            problems.add("ALERT_41");
        }
        if (rule42FeeAmount(alert)) {
            problems.add("ALERT_42");
        }
        if (rule43Score(alert)) {
            problems.add("ALERT_43");
        }
        if (rule44LimitAmount(alert)) {
            problems.add("ALERT_44");
        }
        if (rule45Amount(alert)) {
            problems.add("ALERT_45");
        }
        if (rule46Term(alert)) {
            problems.add("ALERT_46");
        }
        if (rule47RatePercent(alert)) {
            problems.add("ALERT_47");
        }
        if (rule48Priority(alert)) {
            problems.add("ALERT_48");
        }
        if (rule49Attempts(alert)) {
            problems.add("ALERT_49");
        }
        if (rule50FeeAmount(alert)) {
            problems.add("ALERT_50");
        }
        if (rule51Score(alert)) {
            problems.add("ALERT_51");
        }
        if (rule52LimitAmount(alert)) {
            problems.add("ALERT_52");
        }
        if (rule53Amount(alert)) {
            problems.add("ALERT_53");
        }
        if (rule54Term(alert)) {
            problems.add("ALERT_54");
        }
        if (rule55RatePercent(alert)) {
            problems.add("ALERT_55");
        }
        if (rule56Priority(alert)) {
            problems.add("ALERT_56");
        }
        if (rule57Attempts(alert)) {
            problems.add("ALERT_57");
        }
        if (rule58FeeAmount(alert)) {
            problems.add("ALERT_58");
        }
        if (rule59Score(alert)) {
            problems.add("ALERT_59");
        }
        if (rule60LimitAmount(alert)) {
            problems.add("ALERT_60");
        }
        if (rule61Amount(alert)) {
            problems.add("ALERT_61");
        }
        if (rule62Term(alert)) {
            problems.add("ALERT_62");
        }
        if (rule63RatePercent(alert)) {
            problems.add("ALERT_63");
        }
        if (rule64Priority(alert)) {
            problems.add("ALERT_64");
        }
        if (rule65Attempts(alert)) {
            problems.add("ALERT_65");
        }
        if (rule66FeeAmount(alert)) {
            problems.add("ALERT_66");
        }
        if (rule67Score(alert)) {
            problems.add("ALERT_67");
        }
        if (rule68LimitAmount(alert)) {
            problems.add("ALERT_68");
        }
        if (rule69Amount(alert)) {
            problems.add("ALERT_69");
        }
        if (rule70Term(alert)) {
            problems.add("ALERT_70");
        }
        if (rule71RatePercent(alert)) {
            problems.add("ALERT_71");
        }
        if (rule72Priority(alert)) {
            problems.add("ALERT_72");
        }
        if (rule73Attempts(alert)) {
            problems.add("ALERT_73");
        }
        if (rule74FeeAmount(alert)) {
            problems.add("ALERT_74");
        }
        if (rule75Score(alert)) {
            problems.add("ALERT_75");
        }
        if (rule76LimitAmount(alert)) {
            problems.add("ALERT_76");
        }
        if (rule77Amount(alert)) {
            problems.add("ALERT_77");
        }
        if (rule78Term(alert)) {
            problems.add("ALERT_78");
        }
        if (rule79RatePercent(alert)) {
            problems.add("ALERT_79");
        }
        if (rule80Priority(alert)) {
            problems.add("ALERT_80");
        }
        if (rule81Attempts(alert)) {
            problems.add("ALERT_81");
        }
        if (rule82FeeAmount(alert)) {
            problems.add("ALERT_82");
        }
        if (rule83Score(alert)) {
            problems.add("ALERT_83");
        }
        if (rule84LimitAmount(alert)) {
            problems.add("ALERT_84");
        }
        if (rule85Amount(alert)) {
            problems.add("ALERT_85");
        }
        if (rule86Term(alert)) {
            problems.add("ALERT_86");
        }
        if (rule87RatePercent(alert)) {
            problems.add("ALERT_87");
        }
        if (rule88Priority(alert)) {
            problems.add("ALERT_88");
        }
        if (rule89Attempts(alert)) {
            problems.add("ALERT_89");
        }
        if (rule90FeeAmount(alert)) {
            problems.add("ALERT_90");
        }
        if (rule91Score(alert)) {
            problems.add("ALERT_91");
        }
        if (rule92LimitAmount(alert)) {
            problems.add("ALERT_92");
        }
        if (rule93Amount(alert)) {
            problems.add("ALERT_93");
        }
        if (rule94Term(alert)) {
            problems.add("ALERT_94");
        }
        if (rule95RatePercent(alert)) {
            problems.add("ALERT_95");
        }
        if (rule96Priority(alert)) {
            problems.add("ALERT_96");
        }
        if (rule97Attempts(alert)) {
            problems.add("ALERT_97");
        }
        if (rule98FeeAmount(alert)) {
            problems.add("ALERT_98");
        }
        return problems;
    }

    /** ALERT_01: attempts > 15. */
    boolean rule1Attempts(Alert alert) {
        return alert.getAttempts() > 15;
    }

    /** ALERT_02: feeAmount > 2500. */
    boolean rule2FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ALERT_03: score < 7. */
    boolean rule3Score(Alert alert) {
        return alert.getScore() < 7;
    }

    /** ALERT_04: limitAmount >= 250. */
    boolean rule4LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** ALERT_05: amount >= 25000. */
    boolean rule5Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ALERT_06: term > 35. */
    boolean rule6Term(Alert alert) {
        return alert.getTerm() > 35;
    }

    /** ALERT_07: ratePercent < 4.48. */
    boolean rule7RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("4.48")) < 0;
    }

    /** ALERT_08: priority >= 10. */
    boolean rule8Priority(Alert alert) {
        return alert.getPriority() >= 10;
    }

    /** ALERT_09: attempts > 15. */
    boolean rule9Attempts(Alert alert) {
        return alert.getAttempts() > 15;
    }

    /** ALERT_10: feeAmount >= 10000. */
    boolean rule10FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** ALERT_11: score > 31. */
    boolean rule11Score(Alert alert) {
        return alert.getScore() > 31;
    }

    /** ALERT_12: limitAmount < 250. */
    boolean rule12LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ALERT_13: amount < 500. */
    boolean rule13Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** ALERT_14: term >= 15. */
    boolean rule14Term(Alert alert) {
        return alert.getTerm() >= 15;
    }

    /** ALERT_15: ratePercent < 23.29. */
    boolean rule15RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("23.29")) < 0;
    }

    /** ALERT_16: priority > 18. */
    boolean rule16Priority(Alert alert) {
        return alert.getPriority() > 18;
    }

    /** ALERT_17: attempts >= 9. */
    boolean rule17Attempts(Alert alert) {
        return alert.getAttempts() >= 9;
    }

    /** ALERT_18: feeAmount > 500. */
    boolean rule18FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ALERT_19: score < 34. */
    boolean rule19Score(Alert alert) {
        return alert.getScore() < 34;
    }

    /** ALERT_20: limitAmount >= 500. */
    boolean rule20LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** ALERT_21: amount < 250. */
    boolean rule21Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ALERT_22: term >= 18. */
    boolean rule22Term(Alert alert) {
        return alert.getTerm() >= 18;
    }

    /** ALERT_23: ratePercent < 20.98. */
    boolean rule23RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("20.98")) < 0;
    }

    /** ALERT_24: priority > 4. */
    boolean rule24Priority(Alert alert) {
        return alert.getPriority() > 4;
    }

    /** ALERT_25: attempts >= 10. */
    boolean rule25Attempts(Alert alert) {
        return alert.getAttempts() >= 10;
    }

    /** ALERT_26: feeAmount > 10000. */
    boolean rule26FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ALERT_27: score >= 26. */
    boolean rule27Score(Alert alert) {
        return alert.getScore() >= 26;
    }

    /** ALERT_28: limitAmount < 10000. */
    boolean rule28LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ALERT_29: amount > 250. */
    boolean rule29Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** ALERT_30: term >= 16. */
    boolean rule30Term(Alert alert) {
        return alert.getTerm() >= 16;
    }

    /** ALERT_31: ratePercent > 19.72. */
    boolean rule31RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("19.72")) > 0;
    }

    /** ALERT_32: priority < 2. */
    boolean rule32Priority(Alert alert) {
        return alert.getPriority() < 2;
    }

    /** ALERT_33: attempts > 10. */
    boolean rule33Attempts(Alert alert) {
        return alert.getAttempts() > 10;
    }

    /** ALERT_34: feeAmount < 5000. */
    boolean rule34FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** ALERT_35: score >= 19. */
    boolean rule35Score(Alert alert) {
        return alert.getScore() >= 19;
    }

    /** ALERT_36: limitAmount < 5000. */
    boolean rule36LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** ALERT_37: amount > 250. */
    boolean rule37Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** ALERT_38: term > 10. */
    boolean rule38Term(Alert alert) {
        return alert.getTerm() > 10;
    }

    /** ALERT_39: ratePercent >= 0.81. */
    boolean rule39RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("0.81")) >= 0;
    }

    /** ALERT_40: priority < 26. */
    boolean rule40Priority(Alert alert) {
        return alert.getPriority() < 26;
    }

    /** ALERT_41: attempts >= 32. */
    boolean rule41Attempts(Alert alert) {
        return alert.getAttempts() >= 32;
    }

    /** ALERT_42: feeAmount < 5000. */
    boolean rule42FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** ALERT_43: score >= 19. */
    boolean rule43Score(Alert alert) {
        return alert.getScore() >= 19;
    }

    /** ALERT_44: limitAmount >= 500. */
    boolean rule44LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** ALERT_45: amount > 10000. */
    boolean rule45Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ALERT_46: term >= 14. */
    boolean rule46Term(Alert alert) {
        return alert.getTerm() >= 14;
    }

    /** ALERT_47: ratePercent >= 26.9. */
    boolean rule47RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("26.9")) >= 0;
    }

    /** ALERT_48: priority > 22. */
    boolean rule48Priority(Alert alert) {
        return alert.getPriority() > 22;
    }

    /** ALERT_49: attempts >= 24. */
    boolean rule49Attempts(Alert alert) {
        return alert.getAttempts() >= 24;
    }

    /** ALERT_50: feeAmount < 25000. */
    boolean rule50FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** ALERT_51: score < 32. */
    boolean rule51Score(Alert alert) {
        return alert.getScore() < 32;
    }

    /** ALERT_52: limitAmount >= 1000. */
    boolean rule52LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** ALERT_53: amount > 5000. */
    boolean rule53Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ALERT_54: term < 27. */
    boolean rule54Term(Alert alert) {
        return alert.getTerm() < 27;
    }

    /** ALERT_55: ratePercent >= 24.82. */
    boolean rule55RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("24.82")) >= 0;
    }

    /** ALERT_56: priority > 4. */
    boolean rule56Priority(Alert alert) {
        return alert.getPriority() > 4;
    }

    /** ALERT_57: attempts < 8. */
    boolean rule57Attempts(Alert alert) {
        return alert.getAttempts() < 8;
    }

    /** ALERT_58: feeAmount > 1000. */
    boolean rule58FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ALERT_59: score > 37. */
    boolean rule59Score(Alert alert) {
        return alert.getScore() > 37;
    }

    /** ALERT_60: limitAmount < 2500. */
    boolean rule60LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** ALERT_61: amount >= 1000. */
    boolean rule61Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** ALERT_62: term < 25. */
    boolean rule62Term(Alert alert) {
        return alert.getTerm() < 25;
    }

    /** ALERT_63: ratePercent > 5.53. */
    boolean rule63RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("5.53")) > 0;
    }

    /** ALERT_64: priority >= 26. */
    boolean rule64Priority(Alert alert) {
        return alert.getPriority() >= 26;
    }

    /** ALERT_65: attempts >= 25. */
    boolean rule65Attempts(Alert alert) {
        return alert.getAttempts() >= 25;
    }

    /** ALERT_66: feeAmount >= 2500. */
    boolean rule66FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ALERT_67: score >= 6. */
    boolean rule67Score(Alert alert) {
        return alert.getScore() >= 6;
    }

    /** ALERT_68: limitAmount < 250. */
    boolean rule68LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ALERT_69: amount > 500. */
    boolean rule69Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ALERT_70: term > 13. */
    boolean rule70Term(Alert alert) {
        return alert.getTerm() > 13;
    }

    /** ALERT_71: ratePercent < 23.29. */
    boolean rule71RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("23.29")) < 0;
    }

    /** ALERT_72: priority > 36. */
    boolean rule72Priority(Alert alert) {
        return alert.getPriority() > 36;
    }

    /** ALERT_73: attempts < 19. */
    boolean rule73Attempts(Alert alert) {
        return alert.getAttempts() < 19;
    }

    /** ALERT_74: feeAmount >= 1000. */
    boolean rule74FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** ALERT_75: score >= 33. */
    boolean rule75Score(Alert alert) {
        return alert.getScore() >= 33;
    }

    /** ALERT_76: limitAmount > 250. */
    boolean rule76LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** ALERT_77: amount < 500. */
    boolean rule77Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** ALERT_78: term < 35. */
    boolean rule78Term(Alert alert) {
        return alert.getTerm() < 35;
    }

    /** ALERT_79: ratePercent < 12.12. */
    boolean rule79RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("12.12")) < 0;
    }

    /** ALERT_80: priority > 40. */
    boolean rule80Priority(Alert alert) {
        return alert.getPriority() > 40;
    }

    /** ALERT_81: attempts >= 8. */
    boolean rule81Attempts(Alert alert) {
        return alert.getAttempts() >= 8;
    }

    /** ALERT_82: feeAmount < 250. */
    boolean rule82FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ALERT_83: score >= 11. */
    boolean rule83Score(Alert alert) {
        return alert.getScore() >= 11;
    }

    /** ALERT_84: limitAmount > 25000. */
    boolean rule84LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** ALERT_85: amount > 1000. */
    boolean rule85Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ALERT_86: term < 5. */
    boolean rule86Term(Alert alert) {
        return alert.getTerm() < 5;
    }

    /** ALERT_87: ratePercent < 18.31. */
    boolean rule87RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("18.31")) < 0;
    }

    /** ALERT_88: priority < 11. */
    boolean rule88Priority(Alert alert) {
        return alert.getPriority() < 11;
    }

    /** ALERT_89: attempts < 33. */
    boolean rule89Attempts(Alert alert) {
        return alert.getAttempts() < 33;
    }

    /** ALERT_90: feeAmount >= 5000. */
    boolean rule90FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** ALERT_91: score >= 40. */
    boolean rule91Score(Alert alert) {
        return alert.getScore() >= 40;
    }

    /** ALERT_92: limitAmount >= 25000. */
    boolean rule92LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ALERT_93: amount > 1000. */
    boolean rule93Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ALERT_94: term > 18. */
    boolean rule94Term(Alert alert) {
        return alert.getTerm() > 18;
    }

    /** ALERT_95: ratePercent >= 16.71. */
    boolean rule95RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("16.71")) >= 0;
    }

    /** ALERT_96: priority < 39. */
    boolean rule96Priority(Alert alert) {
        return alert.getPriority() < 39;
    }

    /** ALERT_97: attempts < 32. */
    boolean rule97Attempts(Alert alert) {
        return alert.getAttempts() < 32;
    }

    /** ALERT_98: feeAmount >= 2500. */
    boolean rule98FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }
}

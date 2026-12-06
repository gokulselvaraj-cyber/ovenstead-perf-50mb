package com.ovenstead.fraud.core2.service;

import com.ovenstead.fraud.core2.domain.Alert;
import com.ovenstead.fraud.core2.repository.AlertRepository;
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
        if (rule1Term(alert)) {
            problems.add("ALERT_01");
        }
        if (rule2LimitAmount(alert)) {
            problems.add("ALERT_02");
        }
        if (rule3RatePercent(alert)) {
            problems.add("ALERT_03");
        }
        if (rule4FeeAmount(alert)) {
            problems.add("ALERT_04");
        }
        if (rule5Attempts(alert)) {
            problems.add("ALERT_05");
        }
        if (rule6Amount(alert)) {
            problems.add("ALERT_06");
        }
        if (rule7Score(alert)) {
            problems.add("ALERT_07");
        }
        if (rule8Priority(alert)) {
            problems.add("ALERT_08");
        }
        if (rule9Term(alert)) {
            problems.add("ALERT_09");
        }
        if (rule10LimitAmount(alert)) {
            problems.add("ALERT_10");
        }
        if (rule11RatePercent(alert)) {
            problems.add("ALERT_11");
        }
        if (rule12FeeAmount(alert)) {
            problems.add("ALERT_12");
        }
        if (rule13Attempts(alert)) {
            problems.add("ALERT_13");
        }
        if (rule14Amount(alert)) {
            problems.add("ALERT_14");
        }
        if (rule15Score(alert)) {
            problems.add("ALERT_15");
        }
        if (rule16Priority(alert)) {
            problems.add("ALERT_16");
        }
        if (rule17Term(alert)) {
            problems.add("ALERT_17");
        }
        if (rule18LimitAmount(alert)) {
            problems.add("ALERT_18");
        }
        if (rule19RatePercent(alert)) {
            problems.add("ALERT_19");
        }
        if (rule20FeeAmount(alert)) {
            problems.add("ALERT_20");
        }
        if (rule21Attempts(alert)) {
            problems.add("ALERT_21");
        }
        if (rule22Amount(alert)) {
            problems.add("ALERT_22");
        }
        if (rule23Score(alert)) {
            problems.add("ALERT_23");
        }
        if (rule24Priority(alert)) {
            problems.add("ALERT_24");
        }
        if (rule25Term(alert)) {
            problems.add("ALERT_25");
        }
        if (rule26LimitAmount(alert)) {
            problems.add("ALERT_26");
        }
        if (rule27RatePercent(alert)) {
            problems.add("ALERT_27");
        }
        if (rule28FeeAmount(alert)) {
            problems.add("ALERT_28");
        }
        if (rule29Attempts(alert)) {
            problems.add("ALERT_29");
        }
        if (rule30Amount(alert)) {
            problems.add("ALERT_30");
        }
        if (rule31Score(alert)) {
            problems.add("ALERT_31");
        }
        if (rule32Priority(alert)) {
            problems.add("ALERT_32");
        }
        if (rule33Term(alert)) {
            problems.add("ALERT_33");
        }
        if (rule34LimitAmount(alert)) {
            problems.add("ALERT_34");
        }
        if (rule35RatePercent(alert)) {
            problems.add("ALERT_35");
        }
        if (rule36FeeAmount(alert)) {
            problems.add("ALERT_36");
        }
        if (rule37Attempts(alert)) {
            problems.add("ALERT_37");
        }
        if (rule38Amount(alert)) {
            problems.add("ALERT_38");
        }
        if (rule39Score(alert)) {
            problems.add("ALERT_39");
        }
        if (rule40Priority(alert)) {
            problems.add("ALERT_40");
        }
        if (rule41Term(alert)) {
            problems.add("ALERT_41");
        }
        if (rule42LimitAmount(alert)) {
            problems.add("ALERT_42");
        }
        if (rule43RatePercent(alert)) {
            problems.add("ALERT_43");
        }
        if (rule44FeeAmount(alert)) {
            problems.add("ALERT_44");
        }
        if (rule45Attempts(alert)) {
            problems.add("ALERT_45");
        }
        if (rule46Amount(alert)) {
            problems.add("ALERT_46");
        }
        if (rule47Score(alert)) {
            problems.add("ALERT_47");
        }
        if (rule48Priority(alert)) {
            problems.add("ALERT_48");
        }
        if (rule49Term(alert)) {
            problems.add("ALERT_49");
        }
        if (rule50LimitAmount(alert)) {
            problems.add("ALERT_50");
        }
        if (rule51RatePercent(alert)) {
            problems.add("ALERT_51");
        }
        if (rule52FeeAmount(alert)) {
            problems.add("ALERT_52");
        }
        if (rule53Attempts(alert)) {
            problems.add("ALERT_53");
        }
        if (rule54Amount(alert)) {
            problems.add("ALERT_54");
        }
        if (rule55Score(alert)) {
            problems.add("ALERT_55");
        }
        if (rule56Priority(alert)) {
            problems.add("ALERT_56");
        }
        if (rule57Term(alert)) {
            problems.add("ALERT_57");
        }
        if (rule58LimitAmount(alert)) {
            problems.add("ALERT_58");
        }
        if (rule59RatePercent(alert)) {
            problems.add("ALERT_59");
        }
        if (rule60FeeAmount(alert)) {
            problems.add("ALERT_60");
        }
        if (rule61Attempts(alert)) {
            problems.add("ALERT_61");
        }
        if (rule62Amount(alert)) {
            problems.add("ALERT_62");
        }
        if (rule63Score(alert)) {
            problems.add("ALERT_63");
        }
        if (rule64Priority(alert)) {
            problems.add("ALERT_64");
        }
        if (rule65Term(alert)) {
            problems.add("ALERT_65");
        }
        if (rule66LimitAmount(alert)) {
            problems.add("ALERT_66");
        }
        if (rule67RatePercent(alert)) {
            problems.add("ALERT_67");
        }
        if (rule68FeeAmount(alert)) {
            problems.add("ALERT_68");
        }
        if (rule69Attempts(alert)) {
            problems.add("ALERT_69");
        }
        if (rule70Amount(alert)) {
            problems.add("ALERT_70");
        }
        if (rule71Score(alert)) {
            problems.add("ALERT_71");
        }
        if (rule72Priority(alert)) {
            problems.add("ALERT_72");
        }
        if (rule73Term(alert)) {
            problems.add("ALERT_73");
        }
        if (rule74LimitAmount(alert)) {
            problems.add("ALERT_74");
        }
        if (rule75RatePercent(alert)) {
            problems.add("ALERT_75");
        }
        if (rule76FeeAmount(alert)) {
            problems.add("ALERT_76");
        }
        if (rule77Attempts(alert)) {
            problems.add("ALERT_77");
        }
        if (rule78Amount(alert)) {
            problems.add("ALERT_78");
        }
        if (rule79Score(alert)) {
            problems.add("ALERT_79");
        }
        if (rule80Priority(alert)) {
            problems.add("ALERT_80");
        }
        if (rule81Term(alert)) {
            problems.add("ALERT_81");
        }
        if (rule82LimitAmount(alert)) {
            problems.add("ALERT_82");
        }
        if (rule83RatePercent(alert)) {
            problems.add("ALERT_83");
        }
        if (rule84FeeAmount(alert)) {
            problems.add("ALERT_84");
        }
        if (rule85Attempts(alert)) {
            problems.add("ALERT_85");
        }
        if (rule86Amount(alert)) {
            problems.add("ALERT_86");
        }
        if (rule87Score(alert)) {
            problems.add("ALERT_87");
        }
        if (rule88Priority(alert)) {
            problems.add("ALERT_88");
        }
        if (rule89Term(alert)) {
            problems.add("ALERT_89");
        }
        if (rule90LimitAmount(alert)) {
            problems.add("ALERT_90");
        }
        if (rule91RatePercent(alert)) {
            problems.add("ALERT_91");
        }
        if (rule92FeeAmount(alert)) {
            problems.add("ALERT_92");
        }
        if (rule93Attempts(alert)) {
            problems.add("ALERT_93");
        }
        if (rule94Amount(alert)) {
            problems.add("ALERT_94");
        }
        if (rule95Score(alert)) {
            problems.add("ALERT_95");
        }
        if (rule96Priority(alert)) {
            problems.add("ALERT_96");
        }
        if (rule97Term(alert)) {
            problems.add("ALERT_97");
        }
        if (rule98LimitAmount(alert)) {
            problems.add("ALERT_98");
        }
        return problems;
    }

    /** ALERT_01: term >= 33. */
    boolean rule1Term(Alert alert) {
        return alert.getTerm() >= 33;
    }

    /** ALERT_02: limitAmount < 500. */
    boolean rule2LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** ALERT_03: ratePercent < 29.25. */
    boolean rule3RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("29.25")) < 0;
    }

    /** ALERT_04: feeAmount > 10000. */
    boolean rule4FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ALERT_05: attempts > 20. */
    boolean rule5Attempts(Alert alert) {
        return alert.getAttempts() > 20;
    }

    /** ALERT_06: amount > 2500. */
    boolean rule6Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** ALERT_07: score >= 25. */
    boolean rule7Score(Alert alert) {
        return alert.getScore() >= 25;
    }

    /** ALERT_08: priority < 21. */
    boolean rule8Priority(Alert alert) {
        return alert.getPriority() < 21;
    }

    /** ALERT_09: term > 24. */
    boolean rule9Term(Alert alert) {
        return alert.getTerm() > 24;
    }

    /** ALERT_10: limitAmount >= 25000. */
    boolean rule10LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ALERT_11: ratePercent > 26.32. */
    boolean rule11RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("26.32")) > 0;
    }

    /** ALERT_12: feeAmount > 250. */
    boolean rule12FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** ALERT_13: attempts > 38. */
    boolean rule13Attempts(Alert alert) {
        return alert.getAttempts() > 38;
    }

    /** ALERT_14: amount > 250. */
    boolean rule14Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** ALERT_15: score >= 33. */
    boolean rule15Score(Alert alert) {
        return alert.getScore() >= 33;
    }

    /** ALERT_16: priority > 20. */
    boolean rule16Priority(Alert alert) {
        return alert.getPriority() > 20;
    }

    /** ALERT_17: term >= 33. */
    boolean rule17Term(Alert alert) {
        return alert.getTerm() >= 33;
    }

    /** ALERT_18: limitAmount > 250. */
    boolean rule18LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** ALERT_19: ratePercent > 3.32. */
    boolean rule19RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("3.32")) > 0;
    }

    /** ALERT_20: feeAmount > 500. */
    boolean rule20FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** ALERT_21: attempts < 34. */
    boolean rule21Attempts(Alert alert) {
        return alert.getAttempts() < 34;
    }

    /** ALERT_22: amount >= 500. */
    boolean rule22Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** ALERT_23: score > 11. */
    boolean rule23Score(Alert alert) {
        return alert.getScore() > 11;
    }

    /** ALERT_24: priority > 40. */
    boolean rule24Priority(Alert alert) {
        return alert.getPriority() > 40;
    }

    /** ALERT_25: term > 36. */
    boolean rule25Term(Alert alert) {
        return alert.getTerm() > 36;
    }

    /** ALERT_26: limitAmount > 250. */
    boolean rule26LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** ALERT_27: ratePercent > 9.33. */
    boolean rule27RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("9.33")) > 0;
    }

    /** ALERT_28: feeAmount >= 10000. */
    boolean rule28FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** ALERT_29: attempts < 2. */
    boolean rule29Attempts(Alert alert) {
        return alert.getAttempts() < 2;
    }

    /** ALERT_30: amount >= 25000. */
    boolean rule30Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ALERT_31: score > 24. */
    boolean rule31Score(Alert alert) {
        return alert.getScore() > 24;
    }

    /** ALERT_32: priority < 36. */
    boolean rule32Priority(Alert alert) {
        return alert.getPriority() < 36;
    }

    /** ALERT_33: term < 14. */
    boolean rule33Term(Alert alert) {
        return alert.getTerm() < 14;
    }

    /** ALERT_34: limitAmount > 5000. */
    boolean rule34LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ALERT_35: ratePercent >= 12.92. */
    boolean rule35RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("12.92")) >= 0;
    }

    /** ALERT_36: feeAmount < 250. */
    boolean rule36FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ALERT_37: attempts >= 11. */
    boolean rule37Attempts(Alert alert) {
        return alert.getAttempts() >= 11;
    }

    /** ALERT_38: amount >= 5000. */
    boolean rule38Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** ALERT_39: score > 11. */
    boolean rule39Score(Alert alert) {
        return alert.getScore() > 11;
    }

    /** ALERT_40: priority < 13. */
    boolean rule40Priority(Alert alert) {
        return alert.getPriority() < 13;
    }

    /** ALERT_41: term >= 35. */
    boolean rule41Term(Alert alert) {
        return alert.getTerm() >= 35;
    }

    /** ALERT_42: limitAmount < 250. */
    boolean rule42LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ALERT_43: ratePercent > 11.73. */
    boolean rule43RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("11.73")) > 0;
    }

    /** ALERT_44: feeAmount > 1000. */
    boolean rule44FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ALERT_45: attempts > 28. */
    boolean rule45Attempts(Alert alert) {
        return alert.getAttempts() > 28;
    }

    /** ALERT_46: amount >= 2500. */
    boolean rule46Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** ALERT_47: score > 24. */
    boolean rule47Score(Alert alert) {
        return alert.getScore() > 24;
    }

    /** ALERT_48: priority > 12. */
    boolean rule48Priority(Alert alert) {
        return alert.getPriority() > 12;
    }

    /** ALERT_49: term >= 19. */
    boolean rule49Term(Alert alert) {
        return alert.getTerm() >= 19;
    }

    /** ALERT_50: limitAmount >= 25000. */
    boolean rule50LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ALERT_51: ratePercent >= 26.57. */
    boolean rule51RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("26.57")) >= 0;
    }

    /** ALERT_52: feeAmount >= 25000. */
    boolean rule52FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ALERT_53: attempts >= 19. */
    boolean rule53Attempts(Alert alert) {
        return alert.getAttempts() >= 19;
    }

    /** ALERT_54: amount > 250. */
    boolean rule54Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** ALERT_55: score < 14. */
    boolean rule55Score(Alert alert) {
        return alert.getScore() < 14;
    }

    /** ALERT_56: priority > 31. */
    boolean rule56Priority(Alert alert) {
        return alert.getPriority() > 31;
    }

    /** ALERT_57: term < 12. */
    boolean rule57Term(Alert alert) {
        return alert.getTerm() < 12;
    }

    /** ALERT_58: limitAmount > 1000. */
    boolean rule58LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** ALERT_59: ratePercent > 3.54. */
    boolean rule59RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("3.54")) > 0;
    }

    /** ALERT_60: feeAmount >= 500. */
    boolean rule60FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** ALERT_61: attempts < 29. */
    boolean rule61Attempts(Alert alert) {
        return alert.getAttempts() < 29;
    }

    /** ALERT_62: amount >= 25000. */
    boolean rule62Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ALERT_63: score < 20. */
    boolean rule63Score(Alert alert) {
        return alert.getScore() < 20;
    }

    /** ALERT_64: priority < 8. */
    boolean rule64Priority(Alert alert) {
        return alert.getPriority() < 8;
    }

    /** ALERT_65: term < 31. */
    boolean rule65Term(Alert alert) {
        return alert.getTerm() < 31;
    }

    /** ALERT_66: limitAmount > 10000. */
    boolean rule66LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** ALERT_67: ratePercent > 26.03. */
    boolean rule67RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("26.03")) > 0;
    }

    /** ALERT_68: feeAmount < 10000. */
    boolean rule68FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ALERT_69: attempts > 21. */
    boolean rule69Attempts(Alert alert) {
        return alert.getAttempts() > 21;
    }

    /** ALERT_70: amount >= 25000. */
    boolean rule70Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** ALERT_71: score < 21. */
    boolean rule71Score(Alert alert) {
        return alert.getScore() < 21;
    }

    /** ALERT_72: priority < 27. */
    boolean rule72Priority(Alert alert) {
        return alert.getPriority() < 27;
    }

    /** ALERT_73: term < 2. */
    boolean rule73Term(Alert alert) {
        return alert.getTerm() < 2;
    }

    /** ALERT_74: limitAmount < 250. */
    boolean rule74LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** ALERT_75: ratePercent > 16.51. */
    boolean rule75RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("16.51")) > 0;
    }

    /** ALERT_76: feeAmount < 10000. */
    boolean rule76FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** ALERT_77: attempts > 40. */
    boolean rule77Attempts(Alert alert) {
        return alert.getAttempts() > 40;
    }

    /** ALERT_78: amount >= 250. */
    boolean rule78Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** ALERT_79: score >= 28. */
    boolean rule79Score(Alert alert) {
        return alert.getScore() >= 28;
    }

    /** ALERT_80: priority > 19. */
    boolean rule80Priority(Alert alert) {
        return alert.getPriority() > 19;
    }

    /** ALERT_81: term >= 4. */
    boolean rule81Term(Alert alert) {
        return alert.getTerm() >= 4;
    }

    /** ALERT_82: limitAmount > 25000. */
    boolean rule82LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** ALERT_83: ratePercent >= 8.79. */
    boolean rule83RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("8.79")) >= 0;
    }

    /** ALERT_84: feeAmount > 25000. */
    boolean rule84FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** ALERT_85: attempts > 3. */
    boolean rule85Attempts(Alert alert) {
        return alert.getAttempts() > 3;
    }

    /** ALERT_86: amount > 5000. */
    boolean rule86Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** ALERT_87: score < 5. */
    boolean rule87Score(Alert alert) {
        return alert.getScore() < 5;
    }

    /** ALERT_88: priority >= 36. */
    boolean rule88Priority(Alert alert) {
        return alert.getPriority() >= 36;
    }

    /** ALERT_89: term > 36. */
    boolean rule89Term(Alert alert) {
        return alert.getTerm() > 36;
    }

    /** ALERT_90: limitAmount > 250. */
    boolean rule90LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** ALERT_91: ratePercent < 10.96. */
    boolean rule91RatePercent(Alert alert) {
        return alert.getRatePercent() != null && alert.getRatePercent().compareTo(new BigDecimal("10.96")) < 0;
    }

    /** ALERT_92: feeAmount < 1000. */
    boolean rule92FeeAmount(Alert alert) {
        return alert.getFeeAmount() != null && alert.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** ALERT_93: attempts > 35. */
    boolean rule93Attempts(Alert alert) {
        return alert.getAttempts() > 35;
    }

    /** ALERT_94: amount >= 1000. */
    boolean rule94Amount(Alert alert) {
        return alert.getAmount() != null && alert.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** ALERT_95: score >= 37. */
    boolean rule95Score(Alert alert) {
        return alert.getScore() >= 37;
    }

    /** ALERT_96: priority >= 26. */
    boolean rule96Priority(Alert alert) {
        return alert.getPriority() >= 26;
    }

    /** ALERT_97: term >= 3. */
    boolean rule97Term(Alert alert) {
        return alert.getTerm() >= 3;
    }

    /** ALERT_98: limitAmount < 500. */
    boolean rule98LimitAmount(Alert alert) {
        return alert.getLimitAmount() != null && alert.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }
}

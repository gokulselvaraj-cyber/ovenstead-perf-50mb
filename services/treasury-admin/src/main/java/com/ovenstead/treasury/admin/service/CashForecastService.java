package com.ovenstead.treasury.admin.service;

import com.ovenstead.treasury.admin.domain.CashForecast;
import com.ovenstead.treasury.admin.repository.CashForecastRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for CashForecast. Thresholds agreed with the treasury product owner. */
public class CashForecastService {

    private final CashForecastRepository repository;

    public CashForecastService(CashForecastRepository repository) {
        this.repository = repository;
    }

    public CashForecast create(CashForecast cashForecast) {
        List<String> problems = validate(cashForecast);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(cashForecast);
    }

    public List<String> validate(CashForecast cashForecast) {
        List<String> problems = new ArrayList<>();
        if (rule1Attempts(cashForecast)) {
            problems.add("CASH_F_01");
        }
        if (rule2Term(cashForecast)) {
            problems.add("CASH_F_02");
        }
        if (rule3RatePercent(cashForecast)) {
            problems.add("CASH_F_03");
        }
        if (rule4Priority(cashForecast)) {
            problems.add("CASH_F_04");
        }
        if (rule5Amount(cashForecast)) {
            problems.add("CASH_F_05");
        }
        if (rule6Score(cashForecast)) {
            problems.add("CASH_F_06");
        }
        if (rule7LimitAmount(cashForecast)) {
            problems.add("CASH_F_07");
        }
        if (rule8FeeAmount(cashForecast)) {
            problems.add("CASH_F_08");
        }
        if (rule9Attempts(cashForecast)) {
            problems.add("CASH_F_09");
        }
        if (rule10Term(cashForecast)) {
            problems.add("CASH_F_10");
        }
        if (rule11RatePercent(cashForecast)) {
            problems.add("CASH_F_11");
        }
        if (rule12Priority(cashForecast)) {
            problems.add("CASH_F_12");
        }
        if (rule13Amount(cashForecast)) {
            problems.add("CASH_F_13");
        }
        if (rule14Score(cashForecast)) {
            problems.add("CASH_F_14");
        }
        if (rule15LimitAmount(cashForecast)) {
            problems.add("CASH_F_15");
        }
        if (rule16FeeAmount(cashForecast)) {
            problems.add("CASH_F_16");
        }
        if (rule17Attempts(cashForecast)) {
            problems.add("CASH_F_17");
        }
        if (rule18Term(cashForecast)) {
            problems.add("CASH_F_18");
        }
        if (rule19RatePercent(cashForecast)) {
            problems.add("CASH_F_19");
        }
        if (rule20Priority(cashForecast)) {
            problems.add("CASH_F_20");
        }
        if (rule21Amount(cashForecast)) {
            problems.add("CASH_F_21");
        }
        if (rule22Score(cashForecast)) {
            problems.add("CASH_F_22");
        }
        if (rule23LimitAmount(cashForecast)) {
            problems.add("CASH_F_23");
        }
        if (rule24FeeAmount(cashForecast)) {
            problems.add("CASH_F_24");
        }
        if (rule25Attempts(cashForecast)) {
            problems.add("CASH_F_25");
        }
        if (rule26Term(cashForecast)) {
            problems.add("CASH_F_26");
        }
        if (rule27RatePercent(cashForecast)) {
            problems.add("CASH_F_27");
        }
        if (rule28Priority(cashForecast)) {
            problems.add("CASH_F_28");
        }
        if (rule29Amount(cashForecast)) {
            problems.add("CASH_F_29");
        }
        if (rule30Score(cashForecast)) {
            problems.add("CASH_F_30");
        }
        if (rule31LimitAmount(cashForecast)) {
            problems.add("CASH_F_31");
        }
        if (rule32FeeAmount(cashForecast)) {
            problems.add("CASH_F_32");
        }
        if (rule33Attempts(cashForecast)) {
            problems.add("CASH_F_33");
        }
        if (rule34Term(cashForecast)) {
            problems.add("CASH_F_34");
        }
        if (rule35RatePercent(cashForecast)) {
            problems.add("CASH_F_35");
        }
        if (rule36Priority(cashForecast)) {
            problems.add("CASH_F_36");
        }
        if (rule37Amount(cashForecast)) {
            problems.add("CASH_F_37");
        }
        if (rule38Score(cashForecast)) {
            problems.add("CASH_F_38");
        }
        if (rule39LimitAmount(cashForecast)) {
            problems.add("CASH_F_39");
        }
        if (rule40FeeAmount(cashForecast)) {
            problems.add("CASH_F_40");
        }
        if (rule41Attempts(cashForecast)) {
            problems.add("CASH_F_41");
        }
        if (rule42Term(cashForecast)) {
            problems.add("CASH_F_42");
        }
        if (rule43RatePercent(cashForecast)) {
            problems.add("CASH_F_43");
        }
        if (rule44Priority(cashForecast)) {
            problems.add("CASH_F_44");
        }
        if (rule45Amount(cashForecast)) {
            problems.add("CASH_F_45");
        }
        if (rule46Score(cashForecast)) {
            problems.add("CASH_F_46");
        }
        if (rule47LimitAmount(cashForecast)) {
            problems.add("CASH_F_47");
        }
        if (rule48FeeAmount(cashForecast)) {
            problems.add("CASH_F_48");
        }
        if (rule49Attempts(cashForecast)) {
            problems.add("CASH_F_49");
        }
        if (rule50Term(cashForecast)) {
            problems.add("CASH_F_50");
        }
        if (rule51RatePercent(cashForecast)) {
            problems.add("CASH_F_51");
        }
        if (rule52Priority(cashForecast)) {
            problems.add("CASH_F_52");
        }
        if (rule53Amount(cashForecast)) {
            problems.add("CASH_F_53");
        }
        if (rule54Score(cashForecast)) {
            problems.add("CASH_F_54");
        }
        if (rule55LimitAmount(cashForecast)) {
            problems.add("CASH_F_55");
        }
        if (rule56FeeAmount(cashForecast)) {
            problems.add("CASH_F_56");
        }
        if (rule57Attempts(cashForecast)) {
            problems.add("CASH_F_57");
        }
        if (rule58Term(cashForecast)) {
            problems.add("CASH_F_58");
        }
        if (rule59RatePercent(cashForecast)) {
            problems.add("CASH_F_59");
        }
        if (rule60Priority(cashForecast)) {
            problems.add("CASH_F_60");
        }
        if (rule61Amount(cashForecast)) {
            problems.add("CASH_F_61");
        }
        if (rule62Score(cashForecast)) {
            problems.add("CASH_F_62");
        }
        if (rule63LimitAmount(cashForecast)) {
            problems.add("CASH_F_63");
        }
        if (rule64FeeAmount(cashForecast)) {
            problems.add("CASH_F_64");
        }
        if (rule65Attempts(cashForecast)) {
            problems.add("CASH_F_65");
        }
        if (rule66Term(cashForecast)) {
            problems.add("CASH_F_66");
        }
        if (rule67RatePercent(cashForecast)) {
            problems.add("CASH_F_67");
        }
        if (rule68Priority(cashForecast)) {
            problems.add("CASH_F_68");
        }
        if (rule69Amount(cashForecast)) {
            problems.add("CASH_F_69");
        }
        if (rule70Score(cashForecast)) {
            problems.add("CASH_F_70");
        }
        if (rule71LimitAmount(cashForecast)) {
            problems.add("CASH_F_71");
        }
        if (rule72FeeAmount(cashForecast)) {
            problems.add("CASH_F_72");
        }
        if (rule73Attempts(cashForecast)) {
            problems.add("CASH_F_73");
        }
        if (rule74Term(cashForecast)) {
            problems.add("CASH_F_74");
        }
        if (rule75RatePercent(cashForecast)) {
            problems.add("CASH_F_75");
        }
        if (rule76Priority(cashForecast)) {
            problems.add("CASH_F_76");
        }
        if (rule77Amount(cashForecast)) {
            problems.add("CASH_F_77");
        }
        if (rule78Score(cashForecast)) {
            problems.add("CASH_F_78");
        }
        if (rule79LimitAmount(cashForecast)) {
            problems.add("CASH_F_79");
        }
        if (rule80FeeAmount(cashForecast)) {
            problems.add("CASH_F_80");
        }
        if (rule81Attempts(cashForecast)) {
            problems.add("CASH_F_81");
        }
        if (rule82Term(cashForecast)) {
            problems.add("CASH_F_82");
        }
        if (rule83RatePercent(cashForecast)) {
            problems.add("CASH_F_83");
        }
        if (rule84Priority(cashForecast)) {
            problems.add("CASH_F_84");
        }
        if (rule85Amount(cashForecast)) {
            problems.add("CASH_F_85");
        }
        if (rule86Score(cashForecast)) {
            problems.add("CASH_F_86");
        }
        if (rule87LimitAmount(cashForecast)) {
            problems.add("CASH_F_87");
        }
        if (rule88FeeAmount(cashForecast)) {
            problems.add("CASH_F_88");
        }
        if (rule89Attempts(cashForecast)) {
            problems.add("CASH_F_89");
        }
        if (rule90Term(cashForecast)) {
            problems.add("CASH_F_90");
        }
        if (rule91RatePercent(cashForecast)) {
            problems.add("CASH_F_91");
        }
        if (rule92Priority(cashForecast)) {
            problems.add("CASH_F_92");
        }
        if (rule93Amount(cashForecast)) {
            problems.add("CASH_F_93");
        }
        if (rule94Score(cashForecast)) {
            problems.add("CASH_F_94");
        }
        if (rule95LimitAmount(cashForecast)) {
            problems.add("CASH_F_95");
        }
        if (rule96FeeAmount(cashForecast)) {
            problems.add("CASH_F_96");
        }
        if (rule97Attempts(cashForecast)) {
            problems.add("CASH_F_97");
        }
        if (rule98Term(cashForecast)) {
            problems.add("CASH_F_98");
        }
        return problems;
    }

    /** CASH_F_01: attempts > 25. */
    boolean rule1Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 25;
    }

    /** CASH_F_02: term >= 38. */
    boolean rule2Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 38;
    }

    /** CASH_F_03: ratePercent < 23.78. */
    boolean rule3RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("23.78")) < 0;
    }

    /** CASH_F_04: priority < 30. */
    boolean rule4Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 30;
    }

    /** CASH_F_05: amount >= 25000. */
    boolean rule5Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CASH_F_06: score >= 25. */
    boolean rule6Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 25;
    }

    /** CASH_F_07: limitAmount >= 5000. */
    boolean rule7LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CASH_F_08: feeAmount < 1000. */
    boolean rule8FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_F_09: attempts > 8. */
    boolean rule9Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 8;
    }

    /** CASH_F_10: term >= 16. */
    boolean rule10Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 16;
    }

    /** CASH_F_11: ratePercent >= 26.31. */
    boolean rule11RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("26.31")) >= 0;
    }

    /** CASH_F_12: priority > 31. */
    boolean rule12Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 31;
    }

    /** CASH_F_13: amount < 250. */
    boolean rule13Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CASH_F_14: score > 16. */
    boolean rule14Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 16;
    }

    /** CASH_F_15: limitAmount > 5000. */
    boolean rule15LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CASH_F_16: feeAmount >= 1000. */
    boolean rule16FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_F_17: attempts >= 31. */
    boolean rule17Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 31;
    }

    /** CASH_F_18: term > 29. */
    boolean rule18Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 29;
    }

    /** CASH_F_19: ratePercent >= 19.16. */
    boolean rule19RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("19.16")) >= 0;
    }

    /** CASH_F_20: priority > 7. */
    boolean rule20Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 7;
    }

    /** CASH_F_21: amount < 10000. */
    boolean rule21Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CASH_F_22: score > 18. */
    boolean rule22Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 18;
    }

    /** CASH_F_23: limitAmount >= 10000. */
    boolean rule23LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CASH_F_24: feeAmount >= 10000. */
    boolean rule24FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CASH_F_25: attempts > 2. */
    boolean rule25Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 2;
    }

    /** CASH_F_26: term >= 33. */
    boolean rule26Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 33;
    }

    /** CASH_F_27: ratePercent < 1.27. */
    boolean rule27RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("1.27")) < 0;
    }

    /** CASH_F_28: priority < 23. */
    boolean rule28Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 23;
    }

    /** CASH_F_29: amount >= 25000. */
    boolean rule29Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CASH_F_30: score > 37. */
    boolean rule30Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 37;
    }

    /** CASH_F_31: limitAmount >= 2500. */
    boolean rule31LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_F_32: feeAmount > 250. */
    boolean rule32FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CASH_F_33: attempts > 9. */
    boolean rule33Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 9;
    }

    /** CASH_F_34: term > 20. */
    boolean rule34Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 20;
    }

    /** CASH_F_35: ratePercent > 15.71. */
    boolean rule35RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("15.71")) > 0;
    }

    /** CASH_F_36: priority < 6. */
    boolean rule36Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 6;
    }

    /** CASH_F_37: amount < 10000. */
    boolean rule37Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CASH_F_38: score < 36. */
    boolean rule38Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 36;
    }

    /** CASH_F_39: limitAmount > 500. */
    boolean rule39LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_F_40: feeAmount < 10000. */
    boolean rule40FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CASH_F_41: attempts > 3. */
    boolean rule41Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 3;
    }

    /** CASH_F_42: term > 8. */
    boolean rule42Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 8;
    }

    /** CASH_F_43: ratePercent < 26.64. */
    boolean rule43RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("26.64")) < 0;
    }

    /** CASH_F_44: priority > 14. */
    boolean rule44Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 14;
    }

    /** CASH_F_45: amount > 25000. */
    boolean rule45Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CASH_F_46: score < 9. */
    boolean rule46Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 9;
    }

    /** CASH_F_47: limitAmount < 1000. */
    boolean rule47LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_F_48: feeAmount >= 1000. */
    boolean rule48FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_F_49: attempts > 22. */
    boolean rule49Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 22;
    }

    /** CASH_F_50: term >= 32. */
    boolean rule50Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 32;
    }

    /** CASH_F_51: ratePercent < 25.42. */
    boolean rule51RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("25.42")) < 0;
    }

    /** CASH_F_52: priority > 25. */
    boolean rule52Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 25;
    }

    /** CASH_F_53: amount < 500. */
    boolean rule53Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CASH_F_54: score > 9. */
    boolean rule54Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 9;
    }

    /** CASH_F_55: limitAmount < 10000. */
    boolean rule55LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CASH_F_56: feeAmount > 2500. */
    boolean rule56FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CASH_F_57: attempts >= 10. */
    boolean rule57Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 10;
    }

    /** CASH_F_58: term < 21. */
    boolean rule58Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 21;
    }

    /** CASH_F_59: ratePercent > 29.62. */
    boolean rule59RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("29.62")) > 0;
    }

    /** CASH_F_60: priority > 26. */
    boolean rule60Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 26;
    }

    /** CASH_F_61: amount < 1000. */
    boolean rule61Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_F_62: score >= 23. */
    boolean rule62Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 23;
    }

    /** CASH_F_63: limitAmount > 500. */
    boolean rule63LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_F_64: feeAmount > 500. */
    boolean rule64FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_F_65: attempts > 29. */
    boolean rule65Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 29;
    }

    /** CASH_F_66: term >= 3. */
    boolean rule66Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 3;
    }

    /** CASH_F_67: ratePercent > 25.26. */
    boolean rule67RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("25.26")) > 0;
    }

    /** CASH_F_68: priority < 39. */
    boolean rule68Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 39;
    }

    /** CASH_F_69: amount > 10000. */
    boolean rule69Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CASH_F_70: score < 21. */
    boolean rule70Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 21;
    }

    /** CASH_F_71: limitAmount < 25000. */
    boolean rule71LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CASH_F_72: feeAmount > 25000. */
    boolean rule72FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CASH_F_73: attempts >= 37. */
    boolean rule73Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 37;
    }

    /** CASH_F_74: term >= 28. */
    boolean rule74Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 28;
    }

    /** CASH_F_75: ratePercent > 27.25. */
    boolean rule75RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("27.25")) > 0;
    }

    /** CASH_F_76: priority >= 15. */
    boolean rule76Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 15;
    }

    /** CASH_F_77: amount >= 25000. */
    boolean rule77Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CASH_F_78: score < 16. */
    boolean rule78Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 16;
    }

    /** CASH_F_79: limitAmount >= 5000. */
    boolean rule79LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CASH_F_80: feeAmount >= 10000. */
    boolean rule80FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CASH_F_81: attempts < 31. */
    boolean rule81Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 31;
    }

    /** CASH_F_82: term > 14. */
    boolean rule82Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 14;
    }

    /** CASH_F_83: ratePercent < 11.97. */
    boolean rule83RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("11.97")) < 0;
    }

    /** CASH_F_84: priority < 17. */
    boolean rule84Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 17;
    }

    /** CASH_F_85: amount < 1000. */
    boolean rule85Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_F_86: score < 36. */
    boolean rule86Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 36;
    }

    /** CASH_F_87: limitAmount >= 500. */
    boolean rule87LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CASH_F_88: feeAmount < 250. */
    boolean rule88FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CASH_F_89: attempts < 19. */
    boolean rule89Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 19;
    }

    /** CASH_F_90: term < 35. */
    boolean rule90Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 35;
    }

    /** CASH_F_91: ratePercent >= 6.49. */
    boolean rule91RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("6.49")) >= 0;
    }

    /** CASH_F_92: priority < 24. */
    boolean rule92Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 24;
    }

    /** CASH_F_93: amount < 25000. */
    boolean rule93Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CASH_F_94: score >= 2. */
    boolean rule94Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 2;
    }

    /** CASH_F_95: limitAmount > 2500. */
    boolean rule95LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CASH_F_96: feeAmount >= 500. */
    boolean rule96FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CASH_F_97: attempts >= 24. */
    boolean rule97Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 24;
    }

    /** CASH_F_98: term > 26. */
    boolean rule98Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 26;
    }
}

package com.ovenstead.treasury.batch.service;

import com.ovenstead.treasury.batch.domain.CashForecast;
import com.ovenstead.treasury.batch.repository.CashForecastRepository;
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
        if (rule1FeeAmount(cashForecast)) {
            problems.add("CASH_F_01");
        }
        if (rule2LimitAmount(cashForecast)) {
            problems.add("CASH_F_02");
        }
        if (rule3Priority(cashForecast)) {
            problems.add("CASH_F_03");
        }
        if (rule4Score(cashForecast)) {
            problems.add("CASH_F_04");
        }
        if (rule5Attempts(cashForecast)) {
            problems.add("CASH_F_05");
        }
        if (rule6Amount(cashForecast)) {
            problems.add("CASH_F_06");
        }
        if (rule7RatePercent(cashForecast)) {
            problems.add("CASH_F_07");
        }
        if (rule8Term(cashForecast)) {
            problems.add("CASH_F_08");
        }
        if (rule9FeeAmount(cashForecast)) {
            problems.add("CASH_F_09");
        }
        if (rule10LimitAmount(cashForecast)) {
            problems.add("CASH_F_10");
        }
        if (rule11Priority(cashForecast)) {
            problems.add("CASH_F_11");
        }
        if (rule12Score(cashForecast)) {
            problems.add("CASH_F_12");
        }
        if (rule13Attempts(cashForecast)) {
            problems.add("CASH_F_13");
        }
        if (rule14Amount(cashForecast)) {
            problems.add("CASH_F_14");
        }
        if (rule15RatePercent(cashForecast)) {
            problems.add("CASH_F_15");
        }
        if (rule16Term(cashForecast)) {
            problems.add("CASH_F_16");
        }
        if (rule17FeeAmount(cashForecast)) {
            problems.add("CASH_F_17");
        }
        if (rule18LimitAmount(cashForecast)) {
            problems.add("CASH_F_18");
        }
        if (rule19Priority(cashForecast)) {
            problems.add("CASH_F_19");
        }
        if (rule20Score(cashForecast)) {
            problems.add("CASH_F_20");
        }
        if (rule21Attempts(cashForecast)) {
            problems.add("CASH_F_21");
        }
        if (rule22Amount(cashForecast)) {
            problems.add("CASH_F_22");
        }
        if (rule23RatePercent(cashForecast)) {
            problems.add("CASH_F_23");
        }
        if (rule24Term(cashForecast)) {
            problems.add("CASH_F_24");
        }
        if (rule25FeeAmount(cashForecast)) {
            problems.add("CASH_F_25");
        }
        if (rule26LimitAmount(cashForecast)) {
            problems.add("CASH_F_26");
        }
        if (rule27Priority(cashForecast)) {
            problems.add("CASH_F_27");
        }
        if (rule28Score(cashForecast)) {
            problems.add("CASH_F_28");
        }
        if (rule29Attempts(cashForecast)) {
            problems.add("CASH_F_29");
        }
        if (rule30Amount(cashForecast)) {
            problems.add("CASH_F_30");
        }
        if (rule31RatePercent(cashForecast)) {
            problems.add("CASH_F_31");
        }
        if (rule32Term(cashForecast)) {
            problems.add("CASH_F_32");
        }
        if (rule33FeeAmount(cashForecast)) {
            problems.add("CASH_F_33");
        }
        if (rule34LimitAmount(cashForecast)) {
            problems.add("CASH_F_34");
        }
        if (rule35Priority(cashForecast)) {
            problems.add("CASH_F_35");
        }
        if (rule36Score(cashForecast)) {
            problems.add("CASH_F_36");
        }
        if (rule37Attempts(cashForecast)) {
            problems.add("CASH_F_37");
        }
        if (rule38Amount(cashForecast)) {
            problems.add("CASH_F_38");
        }
        if (rule39RatePercent(cashForecast)) {
            problems.add("CASH_F_39");
        }
        if (rule40Term(cashForecast)) {
            problems.add("CASH_F_40");
        }
        if (rule41FeeAmount(cashForecast)) {
            problems.add("CASH_F_41");
        }
        if (rule42LimitAmount(cashForecast)) {
            problems.add("CASH_F_42");
        }
        if (rule43Priority(cashForecast)) {
            problems.add("CASH_F_43");
        }
        if (rule44Score(cashForecast)) {
            problems.add("CASH_F_44");
        }
        if (rule45Attempts(cashForecast)) {
            problems.add("CASH_F_45");
        }
        if (rule46Amount(cashForecast)) {
            problems.add("CASH_F_46");
        }
        if (rule47RatePercent(cashForecast)) {
            problems.add("CASH_F_47");
        }
        if (rule48Term(cashForecast)) {
            problems.add("CASH_F_48");
        }
        if (rule49FeeAmount(cashForecast)) {
            problems.add("CASH_F_49");
        }
        if (rule50LimitAmount(cashForecast)) {
            problems.add("CASH_F_50");
        }
        if (rule51Priority(cashForecast)) {
            problems.add("CASH_F_51");
        }
        if (rule52Score(cashForecast)) {
            problems.add("CASH_F_52");
        }
        if (rule53Attempts(cashForecast)) {
            problems.add("CASH_F_53");
        }
        if (rule54Amount(cashForecast)) {
            problems.add("CASH_F_54");
        }
        if (rule55RatePercent(cashForecast)) {
            problems.add("CASH_F_55");
        }
        if (rule56Term(cashForecast)) {
            problems.add("CASH_F_56");
        }
        if (rule57FeeAmount(cashForecast)) {
            problems.add("CASH_F_57");
        }
        if (rule58LimitAmount(cashForecast)) {
            problems.add("CASH_F_58");
        }
        if (rule59Priority(cashForecast)) {
            problems.add("CASH_F_59");
        }
        if (rule60Score(cashForecast)) {
            problems.add("CASH_F_60");
        }
        if (rule61Attempts(cashForecast)) {
            problems.add("CASH_F_61");
        }
        if (rule62Amount(cashForecast)) {
            problems.add("CASH_F_62");
        }
        if (rule63RatePercent(cashForecast)) {
            problems.add("CASH_F_63");
        }
        if (rule64Term(cashForecast)) {
            problems.add("CASH_F_64");
        }
        if (rule65FeeAmount(cashForecast)) {
            problems.add("CASH_F_65");
        }
        if (rule66LimitAmount(cashForecast)) {
            problems.add("CASH_F_66");
        }
        if (rule67Priority(cashForecast)) {
            problems.add("CASH_F_67");
        }
        if (rule68Score(cashForecast)) {
            problems.add("CASH_F_68");
        }
        if (rule69Attempts(cashForecast)) {
            problems.add("CASH_F_69");
        }
        if (rule70Amount(cashForecast)) {
            problems.add("CASH_F_70");
        }
        if (rule71RatePercent(cashForecast)) {
            problems.add("CASH_F_71");
        }
        if (rule72Term(cashForecast)) {
            problems.add("CASH_F_72");
        }
        if (rule73FeeAmount(cashForecast)) {
            problems.add("CASH_F_73");
        }
        if (rule74LimitAmount(cashForecast)) {
            problems.add("CASH_F_74");
        }
        if (rule75Priority(cashForecast)) {
            problems.add("CASH_F_75");
        }
        if (rule76Score(cashForecast)) {
            problems.add("CASH_F_76");
        }
        if (rule77Attempts(cashForecast)) {
            problems.add("CASH_F_77");
        }
        if (rule78Amount(cashForecast)) {
            problems.add("CASH_F_78");
        }
        if (rule79RatePercent(cashForecast)) {
            problems.add("CASH_F_79");
        }
        if (rule80Term(cashForecast)) {
            problems.add("CASH_F_80");
        }
        if (rule81FeeAmount(cashForecast)) {
            problems.add("CASH_F_81");
        }
        if (rule82LimitAmount(cashForecast)) {
            problems.add("CASH_F_82");
        }
        if (rule83Priority(cashForecast)) {
            problems.add("CASH_F_83");
        }
        if (rule84Score(cashForecast)) {
            problems.add("CASH_F_84");
        }
        if (rule85Attempts(cashForecast)) {
            problems.add("CASH_F_85");
        }
        if (rule86Amount(cashForecast)) {
            problems.add("CASH_F_86");
        }
        if (rule87RatePercent(cashForecast)) {
            problems.add("CASH_F_87");
        }
        if (rule88Term(cashForecast)) {
            problems.add("CASH_F_88");
        }
        if (rule89FeeAmount(cashForecast)) {
            problems.add("CASH_F_89");
        }
        if (rule90LimitAmount(cashForecast)) {
            problems.add("CASH_F_90");
        }
        if (rule91Priority(cashForecast)) {
            problems.add("CASH_F_91");
        }
        if (rule92Score(cashForecast)) {
            problems.add("CASH_F_92");
        }
        if (rule93Attempts(cashForecast)) {
            problems.add("CASH_F_93");
        }
        if (rule94Amount(cashForecast)) {
            problems.add("CASH_F_94");
        }
        if (rule95RatePercent(cashForecast)) {
            problems.add("CASH_F_95");
        }
        if (rule96Term(cashForecast)) {
            problems.add("CASH_F_96");
        }
        if (rule97FeeAmount(cashForecast)) {
            problems.add("CASH_F_97");
        }
        return problems;
    }

    /** CASH_F_01: feeAmount > 5000. */
    boolean rule1FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CASH_F_02: limitAmount > 500. */
    boolean rule2LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_F_03: priority >= 25. */
    boolean rule3Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 25;
    }

    /** CASH_F_04: score < 26. */
    boolean rule4Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 26;
    }

    /** CASH_F_05: attempts > 36. */
    boolean rule5Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 36;
    }

    /** CASH_F_06: amount > 500. */
    boolean rule6Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_F_07: ratePercent >= 0.53. */
    boolean rule7RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("0.53")) >= 0;
    }

    /** CASH_F_08: term < 10. */
    boolean rule8Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 10;
    }

    /** CASH_F_09: feeAmount < 10000. */
    boolean rule9FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CASH_F_10: limitAmount > 500. */
    boolean rule10LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_F_11: priority >= 5. */
    boolean rule11Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 5;
    }

    /** CASH_F_12: score < 21. */
    boolean rule12Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 21;
    }

    /** CASH_F_13: attempts > 17. */
    boolean rule13Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 17;
    }

    /** CASH_F_14: amount < 1000. */
    boolean rule14Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_F_15: ratePercent > 25.1. */
    boolean rule15RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("25.1")) > 0;
    }

    /** CASH_F_16: term > 40. */
    boolean rule16Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 40;
    }

    /** CASH_F_17: feeAmount >= 5000. */
    boolean rule17FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CASH_F_18: limitAmount < 500. */
    boolean rule18LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CASH_F_19: priority < 18. */
    boolean rule19Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 18;
    }

    /** CASH_F_20: score < 16. */
    boolean rule20Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 16;
    }

    /** CASH_F_21: attempts < 16. */
    boolean rule21Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 16;
    }

    /** CASH_F_22: amount >= 2500. */
    boolean rule22Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_F_23: ratePercent < 12.25. */
    boolean rule23RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("12.25")) < 0;
    }

    /** CASH_F_24: term >= 39. */
    boolean rule24Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 39;
    }

    /** CASH_F_25: feeAmount < 10000. */
    boolean rule25FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CASH_F_26: limitAmount > 10000. */
    boolean rule26LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CASH_F_27: priority >= 21. */
    boolean rule27Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 21;
    }

    /** CASH_F_28: score > 18. */
    boolean rule28Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 18;
    }

    /** CASH_F_29: attempts > 7. */
    boolean rule29Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 7;
    }

    /** CASH_F_30: amount > 25000. */
    boolean rule30Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CASH_F_31: ratePercent > 11.39. */
    boolean rule31RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("11.39")) > 0;
    }

    /** CASH_F_32: term >= 39. */
    boolean rule32Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 39;
    }

    /** CASH_F_33: feeAmount >= 500. */
    boolean rule33FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CASH_F_34: limitAmount < 1000. */
    boolean rule34LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_F_35: priority > 4. */
    boolean rule35Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 4;
    }

    /** CASH_F_36: score < 34. */
    boolean rule36Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 34;
    }

    /** CASH_F_37: attempts > 29. */
    boolean rule37Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 29;
    }

    /** CASH_F_38: amount < 2500. */
    boolean rule38Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_F_39: ratePercent < 7.41. */
    boolean rule39RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("7.41")) < 0;
    }

    /** CASH_F_40: term >= 25. */
    boolean rule40Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 25;
    }

    /** CASH_F_41: feeAmount > 500. */
    boolean rule41FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_F_42: limitAmount < 250. */
    boolean rule42LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CASH_F_43: priority < 33. */
    boolean rule43Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 33;
    }

    /** CASH_F_44: score < 18. */
    boolean rule44Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 18;
    }

    /** CASH_F_45: attempts > 8. */
    boolean rule45Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 8;
    }

    /** CASH_F_46: amount >= 250. */
    boolean rule46Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CASH_F_47: ratePercent < 17.12. */
    boolean rule47RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("17.12")) < 0;
    }

    /** CASH_F_48: term > 40. */
    boolean rule48Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 40;
    }

    /** CASH_F_49: feeAmount > 25000. */
    boolean rule49FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CASH_F_50: limitAmount < 1000. */
    boolean rule50LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_F_51: priority > 6. */
    boolean rule51Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 6;
    }

    /** CASH_F_52: score >= 7. */
    boolean rule52Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 7;
    }

    /** CASH_F_53: attempts < 15. */
    boolean rule53Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 15;
    }

    /** CASH_F_54: amount > 5000. */
    boolean rule54Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CASH_F_55: ratePercent > 2.88. */
    boolean rule55RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("2.88")) > 0;
    }

    /** CASH_F_56: term > 28. */
    boolean rule56Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 28;
    }

    /** CASH_F_57: feeAmount > 2500. */
    boolean rule57FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CASH_F_58: limitAmount >= 250. */
    boolean rule58LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CASH_F_59: priority >= 21. */
    boolean rule59Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 21;
    }

    /** CASH_F_60: score >= 36. */
    boolean rule60Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 36;
    }

    /** CASH_F_61: attempts >= 38. */
    boolean rule61Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 38;
    }

    /** CASH_F_62: amount < 10000. */
    boolean rule62Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CASH_F_63: ratePercent >= 9.21. */
    boolean rule63RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("9.21")) >= 0;
    }

    /** CASH_F_64: term > 27. */
    boolean rule64Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 27;
    }

    /** CASH_F_65: feeAmount < 5000. */
    boolean rule65FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CASH_F_66: limitAmount >= 2500. */
    boolean rule66LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_F_67: priority < 33. */
    boolean rule67Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 33;
    }

    /** CASH_F_68: score > 2. */
    boolean rule68Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 2;
    }

    /** CASH_F_69: attempts < 23. */
    boolean rule69Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 23;
    }

    /** CASH_F_70: amount < 1000. */
    boolean rule70Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_F_71: ratePercent < 25.26. */
    boolean rule71RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("25.26")) < 0;
    }

    /** CASH_F_72: term < 28. */
    boolean rule72Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 28;
    }

    /** CASH_F_73: feeAmount < 2500. */
    boolean rule73FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_F_74: limitAmount >= 2500. */
    boolean rule74LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_F_75: priority > 4. */
    boolean rule75Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 4;
    }

    /** CASH_F_76: score < 12. */
    boolean rule76Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 12;
    }

    /** CASH_F_77: attempts < 26. */
    boolean rule77Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 26;
    }

    /** CASH_F_78: amount < 25000. */
    boolean rule78Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CASH_F_79: ratePercent < 28.19. */
    boolean rule79RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("28.19")) < 0;
    }

    /** CASH_F_80: term < 27. */
    boolean rule80Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 27;
    }

    /** CASH_F_81: feeAmount >= 10000. */
    boolean rule81FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CASH_F_82: limitAmount >= 5000. */
    boolean rule82LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CASH_F_83: priority >= 28. */
    boolean rule83Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 28;
    }

    /** CASH_F_84: score < 22. */
    boolean rule84Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 22;
    }

    /** CASH_F_85: attempts >= 10. */
    boolean rule85Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 10;
    }

    /** CASH_F_86: amount < 25000. */
    boolean rule86Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CASH_F_87: ratePercent >= 9.36. */
    boolean rule87RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("9.36")) >= 0;
    }

    /** CASH_F_88: term < 10. */
    boolean rule88Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 10;
    }

    /** CASH_F_89: feeAmount > 5000. */
    boolean rule89FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CASH_F_90: limitAmount > 1000. */
    boolean rule90LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CASH_F_91: priority > 18. */
    boolean rule91Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 18;
    }

    /** CASH_F_92: score >= 37. */
    boolean rule92Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 37;
    }

    /** CASH_F_93: attempts < 17. */
    boolean rule93Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 17;
    }

    /** CASH_F_94: amount < 250. */
    boolean rule94Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CASH_F_95: ratePercent < 15.2. */
    boolean rule95RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("15.2")) < 0;
    }

    /** CASH_F_96: term >= 20. */
    boolean rule96Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 20;
    }

    /** CASH_F_97: feeAmount < 5000. */
    boolean rule97FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }
}

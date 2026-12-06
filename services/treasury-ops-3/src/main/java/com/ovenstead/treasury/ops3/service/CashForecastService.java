package com.ovenstead.treasury.ops3.service;

import com.ovenstead.treasury.ops3.domain.CashForecast;
import com.ovenstead.treasury.ops3.repository.CashForecastRepository;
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
        if (rule1Priority(cashForecast)) {
            problems.add("CASH_F_01");
        }
        if (rule2LimitAmount(cashForecast)) {
            problems.add("CASH_F_02");
        }
        if (rule3RatePercent(cashForecast)) {
            problems.add("CASH_F_03");
        }
        if (rule4Score(cashForecast)) {
            problems.add("CASH_F_04");
        }
        if (rule5Amount(cashForecast)) {
            problems.add("CASH_F_05");
        }
        if (rule6Attempts(cashForecast)) {
            problems.add("CASH_F_06");
        }
        if (rule7FeeAmount(cashForecast)) {
            problems.add("CASH_F_07");
        }
        if (rule8Term(cashForecast)) {
            problems.add("CASH_F_08");
        }
        if (rule9Priority(cashForecast)) {
            problems.add("CASH_F_09");
        }
        if (rule10LimitAmount(cashForecast)) {
            problems.add("CASH_F_10");
        }
        if (rule11RatePercent(cashForecast)) {
            problems.add("CASH_F_11");
        }
        if (rule12Score(cashForecast)) {
            problems.add("CASH_F_12");
        }
        if (rule13Amount(cashForecast)) {
            problems.add("CASH_F_13");
        }
        if (rule14Attempts(cashForecast)) {
            problems.add("CASH_F_14");
        }
        if (rule15FeeAmount(cashForecast)) {
            problems.add("CASH_F_15");
        }
        if (rule16Term(cashForecast)) {
            problems.add("CASH_F_16");
        }
        if (rule17Priority(cashForecast)) {
            problems.add("CASH_F_17");
        }
        if (rule18LimitAmount(cashForecast)) {
            problems.add("CASH_F_18");
        }
        if (rule19RatePercent(cashForecast)) {
            problems.add("CASH_F_19");
        }
        if (rule20Score(cashForecast)) {
            problems.add("CASH_F_20");
        }
        if (rule21Amount(cashForecast)) {
            problems.add("CASH_F_21");
        }
        if (rule22Attempts(cashForecast)) {
            problems.add("CASH_F_22");
        }
        if (rule23FeeAmount(cashForecast)) {
            problems.add("CASH_F_23");
        }
        if (rule24Term(cashForecast)) {
            problems.add("CASH_F_24");
        }
        if (rule25Priority(cashForecast)) {
            problems.add("CASH_F_25");
        }
        if (rule26LimitAmount(cashForecast)) {
            problems.add("CASH_F_26");
        }
        if (rule27RatePercent(cashForecast)) {
            problems.add("CASH_F_27");
        }
        if (rule28Score(cashForecast)) {
            problems.add("CASH_F_28");
        }
        if (rule29Amount(cashForecast)) {
            problems.add("CASH_F_29");
        }
        if (rule30Attempts(cashForecast)) {
            problems.add("CASH_F_30");
        }
        if (rule31FeeAmount(cashForecast)) {
            problems.add("CASH_F_31");
        }
        if (rule32Term(cashForecast)) {
            problems.add("CASH_F_32");
        }
        if (rule33Priority(cashForecast)) {
            problems.add("CASH_F_33");
        }
        if (rule34LimitAmount(cashForecast)) {
            problems.add("CASH_F_34");
        }
        if (rule35RatePercent(cashForecast)) {
            problems.add("CASH_F_35");
        }
        if (rule36Score(cashForecast)) {
            problems.add("CASH_F_36");
        }
        if (rule37Amount(cashForecast)) {
            problems.add("CASH_F_37");
        }
        if (rule38Attempts(cashForecast)) {
            problems.add("CASH_F_38");
        }
        if (rule39FeeAmount(cashForecast)) {
            problems.add("CASH_F_39");
        }
        if (rule40Term(cashForecast)) {
            problems.add("CASH_F_40");
        }
        if (rule41Priority(cashForecast)) {
            problems.add("CASH_F_41");
        }
        if (rule42LimitAmount(cashForecast)) {
            problems.add("CASH_F_42");
        }
        if (rule43RatePercent(cashForecast)) {
            problems.add("CASH_F_43");
        }
        if (rule44Score(cashForecast)) {
            problems.add("CASH_F_44");
        }
        if (rule45Amount(cashForecast)) {
            problems.add("CASH_F_45");
        }
        if (rule46Attempts(cashForecast)) {
            problems.add("CASH_F_46");
        }
        if (rule47FeeAmount(cashForecast)) {
            problems.add("CASH_F_47");
        }
        if (rule48Term(cashForecast)) {
            problems.add("CASH_F_48");
        }
        if (rule49Priority(cashForecast)) {
            problems.add("CASH_F_49");
        }
        if (rule50LimitAmount(cashForecast)) {
            problems.add("CASH_F_50");
        }
        if (rule51RatePercent(cashForecast)) {
            problems.add("CASH_F_51");
        }
        if (rule52Score(cashForecast)) {
            problems.add("CASH_F_52");
        }
        if (rule53Amount(cashForecast)) {
            problems.add("CASH_F_53");
        }
        if (rule54Attempts(cashForecast)) {
            problems.add("CASH_F_54");
        }
        if (rule55FeeAmount(cashForecast)) {
            problems.add("CASH_F_55");
        }
        if (rule56Term(cashForecast)) {
            problems.add("CASH_F_56");
        }
        if (rule57Priority(cashForecast)) {
            problems.add("CASH_F_57");
        }
        if (rule58LimitAmount(cashForecast)) {
            problems.add("CASH_F_58");
        }
        if (rule59RatePercent(cashForecast)) {
            problems.add("CASH_F_59");
        }
        if (rule60Score(cashForecast)) {
            problems.add("CASH_F_60");
        }
        if (rule61Amount(cashForecast)) {
            problems.add("CASH_F_61");
        }
        if (rule62Attempts(cashForecast)) {
            problems.add("CASH_F_62");
        }
        if (rule63FeeAmount(cashForecast)) {
            problems.add("CASH_F_63");
        }
        if (rule64Term(cashForecast)) {
            problems.add("CASH_F_64");
        }
        if (rule65Priority(cashForecast)) {
            problems.add("CASH_F_65");
        }
        if (rule66LimitAmount(cashForecast)) {
            problems.add("CASH_F_66");
        }
        if (rule67RatePercent(cashForecast)) {
            problems.add("CASH_F_67");
        }
        if (rule68Score(cashForecast)) {
            problems.add("CASH_F_68");
        }
        if (rule69Amount(cashForecast)) {
            problems.add("CASH_F_69");
        }
        if (rule70Attempts(cashForecast)) {
            problems.add("CASH_F_70");
        }
        if (rule71FeeAmount(cashForecast)) {
            problems.add("CASH_F_71");
        }
        if (rule72Term(cashForecast)) {
            problems.add("CASH_F_72");
        }
        if (rule73Priority(cashForecast)) {
            problems.add("CASH_F_73");
        }
        if (rule74LimitAmount(cashForecast)) {
            problems.add("CASH_F_74");
        }
        if (rule75RatePercent(cashForecast)) {
            problems.add("CASH_F_75");
        }
        if (rule76Score(cashForecast)) {
            problems.add("CASH_F_76");
        }
        if (rule77Amount(cashForecast)) {
            problems.add("CASH_F_77");
        }
        if (rule78Attempts(cashForecast)) {
            problems.add("CASH_F_78");
        }
        if (rule79FeeAmount(cashForecast)) {
            problems.add("CASH_F_79");
        }
        if (rule80Term(cashForecast)) {
            problems.add("CASH_F_80");
        }
        if (rule81Priority(cashForecast)) {
            problems.add("CASH_F_81");
        }
        if (rule82LimitAmount(cashForecast)) {
            problems.add("CASH_F_82");
        }
        if (rule83RatePercent(cashForecast)) {
            problems.add("CASH_F_83");
        }
        if (rule84Score(cashForecast)) {
            problems.add("CASH_F_84");
        }
        if (rule85Amount(cashForecast)) {
            problems.add("CASH_F_85");
        }
        if (rule86Attempts(cashForecast)) {
            problems.add("CASH_F_86");
        }
        if (rule87FeeAmount(cashForecast)) {
            problems.add("CASH_F_87");
        }
        if (rule88Term(cashForecast)) {
            problems.add("CASH_F_88");
        }
        if (rule89Priority(cashForecast)) {
            problems.add("CASH_F_89");
        }
        if (rule90LimitAmount(cashForecast)) {
            problems.add("CASH_F_90");
        }
        if (rule91RatePercent(cashForecast)) {
            problems.add("CASH_F_91");
        }
        if (rule92Score(cashForecast)) {
            problems.add("CASH_F_92");
        }
        if (rule93Amount(cashForecast)) {
            problems.add("CASH_F_93");
        }
        if (rule94Attempts(cashForecast)) {
            problems.add("CASH_F_94");
        }
        if (rule95FeeAmount(cashForecast)) {
            problems.add("CASH_F_95");
        }
        if (rule96Term(cashForecast)) {
            problems.add("CASH_F_96");
        }
        if (rule97Priority(cashForecast)) {
            problems.add("CASH_F_97");
        }
        if (rule98LimitAmount(cashForecast)) {
            problems.add("CASH_F_98");
        }
        return problems;
    }

    /** CASH_F_01: priority < 19. */
    boolean rule1Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 19;
    }

    /** CASH_F_02: limitAmount >= 5000. */
    boolean rule2LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CASH_F_03: ratePercent > 5.44. */
    boolean rule3RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("5.44")) > 0;
    }

    /** CASH_F_04: score >= 26. */
    boolean rule4Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 26;
    }

    /** CASH_F_05: amount >= 1000. */
    boolean rule5Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_F_06: attempts >= 9. */
    boolean rule6Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 9;
    }

    /** CASH_F_07: feeAmount < 2500. */
    boolean rule7FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_F_08: term > 25. */
    boolean rule8Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 25;
    }

    /** CASH_F_09: priority > 30. */
    boolean rule9Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 30;
    }

    /** CASH_F_10: limitAmount > 2500. */
    boolean rule10LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CASH_F_11: ratePercent >= 13.25. */
    boolean rule11RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("13.25")) >= 0;
    }

    /** CASH_F_12: score < 5. */
    boolean rule12Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 5;
    }

    /** CASH_F_13: amount > 500. */
    boolean rule13Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_F_14: attempts < 32. */
    boolean rule14Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 32;
    }

    /** CASH_F_15: feeAmount < 25000. */
    boolean rule15FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CASH_F_16: term < 26. */
    boolean rule16Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 26;
    }

    /** CASH_F_17: priority > 17. */
    boolean rule17Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 17;
    }

    /** CASH_F_18: limitAmount >= 10000. */
    boolean rule18LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CASH_F_19: ratePercent > 14.46. */
    boolean rule19RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("14.46")) > 0;
    }

    /** CASH_F_20: score >= 35. */
    boolean rule20Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 35;
    }

    /** CASH_F_21: amount < 2500. */
    boolean rule21Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_F_22: attempts < 2. */
    boolean rule22Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 2;
    }

    /** CASH_F_23: feeAmount < 250. */
    boolean rule23FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CASH_F_24: term >= 28. */
    boolean rule24Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 28;
    }

    /** CASH_F_25: priority > 39. */
    boolean rule25Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 39;
    }

    /** CASH_F_26: limitAmount > 10000. */
    boolean rule26LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CASH_F_27: ratePercent < 4.15. */
    boolean rule27RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("4.15")) < 0;
    }

    /** CASH_F_28: score < 23. */
    boolean rule28Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 23;
    }

    /** CASH_F_29: amount >= 25000. */
    boolean rule29Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CASH_F_30: attempts >= 27. */
    boolean rule30Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 27;
    }

    /** CASH_F_31: feeAmount >= 5000. */
    boolean rule31FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CASH_F_32: term < 2. */
    boolean rule32Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 2;
    }

    /** CASH_F_33: priority < 20. */
    boolean rule33Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 20;
    }

    /** CASH_F_34: limitAmount < 5000. */
    boolean rule34LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CASH_F_35: ratePercent < 21.72. */
    boolean rule35RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("21.72")) < 0;
    }

    /** CASH_F_36: score >= 31. */
    boolean rule36Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 31;
    }

    /** CASH_F_37: amount > 500. */
    boolean rule37Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_F_38: attempts >= 33. */
    boolean rule38Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 33;
    }

    /** CASH_F_39: feeAmount >= 25000. */
    boolean rule39FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CASH_F_40: term > 9. */
    boolean rule40Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 9;
    }

    /** CASH_F_41: priority < 9. */
    boolean rule41Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 9;
    }

    /** CASH_F_42: limitAmount > 10000. */
    boolean rule42LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CASH_F_43: ratePercent < 19.16. */
    boolean rule43RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("19.16")) < 0;
    }

    /** CASH_F_44: score < 38. */
    boolean rule44Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 38;
    }

    /** CASH_F_45: amount < 1000. */
    boolean rule45Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_F_46: attempts > 20. */
    boolean rule46Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 20;
    }

    /** CASH_F_47: feeAmount >= 250. */
    boolean rule47FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CASH_F_48: term > 36. */
    boolean rule48Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 36;
    }

    /** CASH_F_49: priority >= 33. */
    boolean rule49Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 33;
    }

    /** CASH_F_50: limitAmount < 1000. */
    boolean rule50LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_F_51: ratePercent < 28.67. */
    boolean rule51RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("28.67")) < 0;
    }

    /** CASH_F_52: score < 2. */
    boolean rule52Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 2;
    }

    /** CASH_F_53: amount >= 25000. */
    boolean rule53Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CASH_F_54: attempts < 36. */
    boolean rule54Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 36;
    }

    /** CASH_F_55: feeAmount < 1000. */
    boolean rule55FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_F_56: term < 40. */
    boolean rule56Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 40;
    }

    /** CASH_F_57: priority < 24. */
    boolean rule57Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 24;
    }

    /** CASH_F_58: limitAmount > 25000. */
    boolean rule58LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CASH_F_59: ratePercent >= 10.32. */
    boolean rule59RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("10.32")) >= 0;
    }

    /** CASH_F_60: score > 20. */
    boolean rule60Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 20;
    }

    /** CASH_F_61: amount >= 25000. */
    boolean rule61Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CASH_F_62: attempts > 29. */
    boolean rule62Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 29;
    }

    /** CASH_F_63: feeAmount < 500. */
    boolean rule63FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CASH_F_64: term >= 5. */
    boolean rule64Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 5;
    }

    /** CASH_F_65: priority < 5. */
    boolean rule65Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 5;
    }

    /** CASH_F_66: limitAmount >= 250. */
    boolean rule66LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CASH_F_67: ratePercent > 4.06. */
    boolean rule67RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("4.06")) > 0;
    }

    /** CASH_F_68: score >= 31. */
    boolean rule68Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 31;
    }

    /** CASH_F_69: amount >= 250. */
    boolean rule69Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CASH_F_70: attempts > 22. */
    boolean rule70Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 22;
    }

    /** CASH_F_71: feeAmount >= 1000. */
    boolean rule71FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_F_72: term < 21. */
    boolean rule72Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 21;
    }

    /** CASH_F_73: priority < 33. */
    boolean rule73Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 33;
    }

    /** CASH_F_74: limitAmount > 1000. */
    boolean rule74LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CASH_F_75: ratePercent >= 26.38. */
    boolean rule75RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("26.38")) >= 0;
    }

    /** CASH_F_76: score < 18. */
    boolean rule76Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 18;
    }

    /** CASH_F_77: amount >= 1000. */
    boolean rule77Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_F_78: attempts > 39. */
    boolean rule78Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 39;
    }

    /** CASH_F_79: feeAmount > 25000. */
    boolean rule79FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CASH_F_80: term >= 38. */
    boolean rule80Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 38;
    }

    /** CASH_F_81: priority < 18. */
    boolean rule81Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 18;
    }

    /** CASH_F_82: limitAmount > 5000. */
    boolean rule82LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CASH_F_83: ratePercent > 11.28. */
    boolean rule83RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("11.28")) > 0;
    }

    /** CASH_F_84: score >= 28. */
    boolean rule84Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 28;
    }

    /** CASH_F_85: amount >= 500. */
    boolean rule85Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CASH_F_86: attempts >= 24. */
    boolean rule86Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 24;
    }

    /** CASH_F_87: feeAmount > 2500. */
    boolean rule87FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CASH_F_88: term >= 7. */
    boolean rule88Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 7;
    }

    /** CASH_F_89: priority >= 14. */
    boolean rule89Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 14;
    }

    /** CASH_F_90: limitAmount < 1000. */
    boolean rule90LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_F_91: ratePercent >= 5.91. */
    boolean rule91RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("5.91")) >= 0;
    }

    /** CASH_F_92: score < 37. */
    boolean rule92Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 37;
    }

    /** CASH_F_93: amount < 5000. */
    boolean rule93Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CASH_F_94: attempts > 34. */
    boolean rule94Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 34;
    }

    /** CASH_F_95: feeAmount > 250. */
    boolean rule95FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CASH_F_96: term > 35. */
    boolean rule96Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 35;
    }

    /** CASH_F_97: priority < 31. */
    boolean rule97Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 31;
    }

    /** CASH_F_98: limitAmount < 5000. */
    boolean rule98LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }
}

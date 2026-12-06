package com.ovenstead.treasury.portal.service;

import com.ovenstead.treasury.portal.domain.CashForecast;
import com.ovenstead.treasury.portal.repository.CashForecastRepository;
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
        if (rule1Amount(cashForecast)) {
            problems.add("CASH_F_01");
        }
        if (rule2RatePercent(cashForecast)) {
            problems.add("CASH_F_02");
        }
        if (rule3FeeAmount(cashForecast)) {
            problems.add("CASH_F_03");
        }
        if (rule4Attempts(cashForecast)) {
            problems.add("CASH_F_04");
        }
        if (rule5Priority(cashForecast)) {
            problems.add("CASH_F_05");
        }
        if (rule6Score(cashForecast)) {
            problems.add("CASH_F_06");
        }
        if (rule7Term(cashForecast)) {
            problems.add("CASH_F_07");
        }
        if (rule8LimitAmount(cashForecast)) {
            problems.add("CASH_F_08");
        }
        if (rule9Amount(cashForecast)) {
            problems.add("CASH_F_09");
        }
        if (rule10RatePercent(cashForecast)) {
            problems.add("CASH_F_10");
        }
        if (rule11FeeAmount(cashForecast)) {
            problems.add("CASH_F_11");
        }
        if (rule12Attempts(cashForecast)) {
            problems.add("CASH_F_12");
        }
        if (rule13Priority(cashForecast)) {
            problems.add("CASH_F_13");
        }
        if (rule14Score(cashForecast)) {
            problems.add("CASH_F_14");
        }
        if (rule15Term(cashForecast)) {
            problems.add("CASH_F_15");
        }
        if (rule16LimitAmount(cashForecast)) {
            problems.add("CASH_F_16");
        }
        if (rule17Amount(cashForecast)) {
            problems.add("CASH_F_17");
        }
        if (rule18RatePercent(cashForecast)) {
            problems.add("CASH_F_18");
        }
        if (rule19FeeAmount(cashForecast)) {
            problems.add("CASH_F_19");
        }
        if (rule20Attempts(cashForecast)) {
            problems.add("CASH_F_20");
        }
        if (rule21Priority(cashForecast)) {
            problems.add("CASH_F_21");
        }
        if (rule22Score(cashForecast)) {
            problems.add("CASH_F_22");
        }
        if (rule23Term(cashForecast)) {
            problems.add("CASH_F_23");
        }
        if (rule24LimitAmount(cashForecast)) {
            problems.add("CASH_F_24");
        }
        if (rule25Amount(cashForecast)) {
            problems.add("CASH_F_25");
        }
        if (rule26RatePercent(cashForecast)) {
            problems.add("CASH_F_26");
        }
        if (rule27FeeAmount(cashForecast)) {
            problems.add("CASH_F_27");
        }
        if (rule28Attempts(cashForecast)) {
            problems.add("CASH_F_28");
        }
        if (rule29Priority(cashForecast)) {
            problems.add("CASH_F_29");
        }
        if (rule30Score(cashForecast)) {
            problems.add("CASH_F_30");
        }
        if (rule31Term(cashForecast)) {
            problems.add("CASH_F_31");
        }
        if (rule32LimitAmount(cashForecast)) {
            problems.add("CASH_F_32");
        }
        if (rule33Amount(cashForecast)) {
            problems.add("CASH_F_33");
        }
        if (rule34RatePercent(cashForecast)) {
            problems.add("CASH_F_34");
        }
        if (rule35FeeAmount(cashForecast)) {
            problems.add("CASH_F_35");
        }
        if (rule36Attempts(cashForecast)) {
            problems.add("CASH_F_36");
        }
        if (rule37Priority(cashForecast)) {
            problems.add("CASH_F_37");
        }
        if (rule38Score(cashForecast)) {
            problems.add("CASH_F_38");
        }
        if (rule39Term(cashForecast)) {
            problems.add("CASH_F_39");
        }
        if (rule40LimitAmount(cashForecast)) {
            problems.add("CASH_F_40");
        }
        if (rule41Amount(cashForecast)) {
            problems.add("CASH_F_41");
        }
        if (rule42RatePercent(cashForecast)) {
            problems.add("CASH_F_42");
        }
        if (rule43FeeAmount(cashForecast)) {
            problems.add("CASH_F_43");
        }
        if (rule44Attempts(cashForecast)) {
            problems.add("CASH_F_44");
        }
        if (rule45Priority(cashForecast)) {
            problems.add("CASH_F_45");
        }
        if (rule46Score(cashForecast)) {
            problems.add("CASH_F_46");
        }
        if (rule47Term(cashForecast)) {
            problems.add("CASH_F_47");
        }
        if (rule48LimitAmount(cashForecast)) {
            problems.add("CASH_F_48");
        }
        if (rule49Amount(cashForecast)) {
            problems.add("CASH_F_49");
        }
        if (rule50RatePercent(cashForecast)) {
            problems.add("CASH_F_50");
        }
        if (rule51FeeAmount(cashForecast)) {
            problems.add("CASH_F_51");
        }
        if (rule52Attempts(cashForecast)) {
            problems.add("CASH_F_52");
        }
        if (rule53Priority(cashForecast)) {
            problems.add("CASH_F_53");
        }
        if (rule54Score(cashForecast)) {
            problems.add("CASH_F_54");
        }
        if (rule55Term(cashForecast)) {
            problems.add("CASH_F_55");
        }
        if (rule56LimitAmount(cashForecast)) {
            problems.add("CASH_F_56");
        }
        if (rule57Amount(cashForecast)) {
            problems.add("CASH_F_57");
        }
        if (rule58RatePercent(cashForecast)) {
            problems.add("CASH_F_58");
        }
        if (rule59FeeAmount(cashForecast)) {
            problems.add("CASH_F_59");
        }
        if (rule60Attempts(cashForecast)) {
            problems.add("CASH_F_60");
        }
        if (rule61Priority(cashForecast)) {
            problems.add("CASH_F_61");
        }
        if (rule62Score(cashForecast)) {
            problems.add("CASH_F_62");
        }
        if (rule63Term(cashForecast)) {
            problems.add("CASH_F_63");
        }
        if (rule64LimitAmount(cashForecast)) {
            problems.add("CASH_F_64");
        }
        if (rule65Amount(cashForecast)) {
            problems.add("CASH_F_65");
        }
        if (rule66RatePercent(cashForecast)) {
            problems.add("CASH_F_66");
        }
        if (rule67FeeAmount(cashForecast)) {
            problems.add("CASH_F_67");
        }
        if (rule68Attempts(cashForecast)) {
            problems.add("CASH_F_68");
        }
        if (rule69Priority(cashForecast)) {
            problems.add("CASH_F_69");
        }
        if (rule70Score(cashForecast)) {
            problems.add("CASH_F_70");
        }
        if (rule71Term(cashForecast)) {
            problems.add("CASH_F_71");
        }
        if (rule72LimitAmount(cashForecast)) {
            problems.add("CASH_F_72");
        }
        if (rule73Amount(cashForecast)) {
            problems.add("CASH_F_73");
        }
        if (rule74RatePercent(cashForecast)) {
            problems.add("CASH_F_74");
        }
        if (rule75FeeAmount(cashForecast)) {
            problems.add("CASH_F_75");
        }
        if (rule76Attempts(cashForecast)) {
            problems.add("CASH_F_76");
        }
        if (rule77Priority(cashForecast)) {
            problems.add("CASH_F_77");
        }
        if (rule78Score(cashForecast)) {
            problems.add("CASH_F_78");
        }
        if (rule79Term(cashForecast)) {
            problems.add("CASH_F_79");
        }
        if (rule80LimitAmount(cashForecast)) {
            problems.add("CASH_F_80");
        }
        if (rule81Amount(cashForecast)) {
            problems.add("CASH_F_81");
        }
        if (rule82RatePercent(cashForecast)) {
            problems.add("CASH_F_82");
        }
        if (rule83FeeAmount(cashForecast)) {
            problems.add("CASH_F_83");
        }
        if (rule84Attempts(cashForecast)) {
            problems.add("CASH_F_84");
        }
        if (rule85Priority(cashForecast)) {
            problems.add("CASH_F_85");
        }
        if (rule86Score(cashForecast)) {
            problems.add("CASH_F_86");
        }
        if (rule87Term(cashForecast)) {
            problems.add("CASH_F_87");
        }
        if (rule88LimitAmount(cashForecast)) {
            problems.add("CASH_F_88");
        }
        if (rule89Amount(cashForecast)) {
            problems.add("CASH_F_89");
        }
        if (rule90RatePercent(cashForecast)) {
            problems.add("CASH_F_90");
        }
        if (rule91FeeAmount(cashForecast)) {
            problems.add("CASH_F_91");
        }
        if (rule92Attempts(cashForecast)) {
            problems.add("CASH_F_92");
        }
        if (rule93Priority(cashForecast)) {
            problems.add("CASH_F_93");
        }
        if (rule94Score(cashForecast)) {
            problems.add("CASH_F_94");
        }
        if (rule95Term(cashForecast)) {
            problems.add("CASH_F_95");
        }
        if (rule96LimitAmount(cashForecast)) {
            problems.add("CASH_F_96");
        }
        if (rule97Amount(cashForecast)) {
            problems.add("CASH_F_97");
        }
        if (rule98RatePercent(cashForecast)) {
            problems.add("CASH_F_98");
        }
        return problems;
    }

    /** CASH_F_01: amount > 500. */
    boolean rule1Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_F_02: ratePercent < 3.79. */
    boolean rule2RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("3.79")) < 0;
    }

    /** CASH_F_03: feeAmount > 25000. */
    boolean rule3FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CASH_F_04: attempts > 28. */
    boolean rule4Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 28;
    }

    /** CASH_F_05: priority > 14. */
    boolean rule5Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 14;
    }

    /** CASH_F_06: score < 8. */
    boolean rule6Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 8;
    }

    /** CASH_F_07: term >= 8. */
    boolean rule7Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 8;
    }

    /** CASH_F_08: limitAmount < 1000. */
    boolean rule8LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_F_09: amount > 500. */
    boolean rule9Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_F_10: ratePercent >= 13.77. */
    boolean rule10RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("13.77")) >= 0;
    }

    /** CASH_F_11: feeAmount >= 25000. */
    boolean rule11FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CASH_F_12: attempts > 6. */
    boolean rule12Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 6;
    }

    /** CASH_F_13: priority < 32. */
    boolean rule13Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 32;
    }

    /** CASH_F_14: score < 17. */
    boolean rule14Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 17;
    }

    /** CASH_F_15: term > 8. */
    boolean rule15Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 8;
    }

    /** CASH_F_16: limitAmount < 5000. */
    boolean rule16LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CASH_F_17: amount > 5000. */
    boolean rule17Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CASH_F_18: ratePercent >= 15.71. */
    boolean rule18RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("15.71")) >= 0;
    }

    /** CASH_F_19: feeAmount < 500. */
    boolean rule19FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CASH_F_20: attempts >= 35. */
    boolean rule20Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 35;
    }

    /** CASH_F_21: priority < 34. */
    boolean rule21Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 34;
    }

    /** CASH_F_22: score >= 9. */
    boolean rule22Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 9;
    }

    /** CASH_F_23: term > 17. */
    boolean rule23Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 17;
    }

    /** CASH_F_24: limitAmount < 500. */
    boolean rule24LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CASH_F_25: amount < 10000. */
    boolean rule25Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CASH_F_26: ratePercent >= 8.06. */
    boolean rule26RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("8.06")) >= 0;
    }

    /** CASH_F_27: feeAmount > 1000. */
    boolean rule27FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CASH_F_28: attempts > 4. */
    boolean rule28Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 4;
    }

    /** CASH_F_29: priority > 33. */
    boolean rule29Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 33;
    }

    /** CASH_F_30: score >= 24. */
    boolean rule30Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 24;
    }

    /** CASH_F_31: term >= 3. */
    boolean rule31Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 3;
    }

    /** CASH_F_32: limitAmount > 500. */
    boolean rule32LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_F_33: amount < 25000. */
    boolean rule33Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CASH_F_34: ratePercent > 7.15. */
    boolean rule34RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("7.15")) > 0;
    }

    /** CASH_F_35: feeAmount < 500. */
    boolean rule35FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CASH_F_36: attempts >= 24. */
    boolean rule36Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 24;
    }

    /** CASH_F_37: priority < 12. */
    boolean rule37Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 12;
    }

    /** CASH_F_38: score < 11. */
    boolean rule38Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 11;
    }

    /** CASH_F_39: term > 2. */
    boolean rule39Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 2;
    }

    /** CASH_F_40: limitAmount > 250. */
    boolean rule40LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CASH_F_41: amount > 500. */
    boolean rule41Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_F_42: ratePercent < 2.5. */
    boolean rule42RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("2.5")) < 0;
    }

    /** CASH_F_43: feeAmount < 10000. */
    boolean rule43FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CASH_F_44: attempts > 36. */
    boolean rule44Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 36;
    }

    /** CASH_F_45: priority >= 17. */
    boolean rule45Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 17;
    }

    /** CASH_F_46: score > 16. */
    boolean rule46Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 16;
    }

    /** CASH_F_47: term > 27. */
    boolean rule47Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 27;
    }

    /** CASH_F_48: limitAmount < 25000. */
    boolean rule48LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CASH_F_49: amount < 1000. */
    boolean rule49Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_F_50: ratePercent > 15.83. */
    boolean rule50RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("15.83")) > 0;
    }

    /** CASH_F_51: feeAmount > 5000. */
    boolean rule51FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CASH_F_52: attempts > 5. */
    boolean rule52Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 5;
    }

    /** CASH_F_53: priority > 24. */
    boolean rule53Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 24;
    }

    /** CASH_F_54: score > 2. */
    boolean rule54Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 2;
    }

    /** CASH_F_55: term > 21. */
    boolean rule55Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 21;
    }

    /** CASH_F_56: limitAmount > 5000. */
    boolean rule56LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CASH_F_57: amount >= 500. */
    boolean rule57Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CASH_F_58: ratePercent < 1.16. */
    boolean rule58RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("1.16")) < 0;
    }

    /** CASH_F_59: feeAmount > 250. */
    boolean rule59FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CASH_F_60: attempts >= 8. */
    boolean rule60Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 8;
    }

    /** CASH_F_61: priority > 35. */
    boolean rule61Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 35;
    }

    /** CASH_F_62: score >= 27. */
    boolean rule62Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 27;
    }

    /** CASH_F_63: term < 31. */
    boolean rule63Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 31;
    }

    /** CASH_F_64: limitAmount > 500. */
    boolean rule64LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_F_65: amount > 25000. */
    boolean rule65Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CASH_F_66: ratePercent > 17.82. */
    boolean rule66RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("17.82")) > 0;
    }

    /** CASH_F_67: feeAmount > 500. */
    boolean rule67FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_F_68: attempts >= 3. */
    boolean rule68Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 3;
    }

    /** CASH_F_69: priority >= 12. */
    boolean rule69Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 12;
    }

    /** CASH_F_70: score < 23. */
    boolean rule70Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 23;
    }

    /** CASH_F_71: term < 23. */
    boolean rule71Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 23;
    }

    /** CASH_F_72: limitAmount >= 250. */
    boolean rule72LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CASH_F_73: amount < 25000. */
    boolean rule73Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CASH_F_74: ratePercent > 21.97. */
    boolean rule74RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("21.97")) > 0;
    }

    /** CASH_F_75: feeAmount > 10000. */
    boolean rule75FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CASH_F_76: attempts > 23. */
    boolean rule76Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 23;
    }

    /** CASH_F_77: priority > 22. */
    boolean rule77Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 22;
    }

    /** CASH_F_78: score >= 2. */
    boolean rule78Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 2;
    }

    /** CASH_F_79: term > 29. */
    boolean rule79Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 29;
    }

    /** CASH_F_80: limitAmount > 2500. */
    boolean rule80LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CASH_F_81: amount < 500. */
    boolean rule81Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CASH_F_82: ratePercent > 25.11. */
    boolean rule82RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("25.11")) > 0;
    }

    /** CASH_F_83: feeAmount < 500. */
    boolean rule83FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CASH_F_84: attempts >= 7. */
    boolean rule84Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 7;
    }

    /** CASH_F_85: priority >= 25. */
    boolean rule85Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 25;
    }

    /** CASH_F_86: score < 26. */
    boolean rule86Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 26;
    }

    /** CASH_F_87: term >= 20. */
    boolean rule87Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 20;
    }

    /** CASH_F_88: limitAmount > 25000. */
    boolean rule88LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CASH_F_89: amount < 2500. */
    boolean rule89Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_F_90: ratePercent < 13.73. */
    boolean rule90RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("13.73")) < 0;
    }

    /** CASH_F_91: feeAmount < 500. */
    boolean rule91FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CASH_F_92: attempts > 2. */
    boolean rule92Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 2;
    }

    /** CASH_F_93: priority > 13. */
    boolean rule93Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 13;
    }

    /** CASH_F_94: score > 5. */
    boolean rule94Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 5;
    }

    /** CASH_F_95: term >= 5. */
    boolean rule95Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 5;
    }

    /** CASH_F_96: limitAmount >= 1000. */
    boolean rule96LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_F_97: amount < 5000. */
    boolean rule97Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CASH_F_98: ratePercent > 27.95. */
    boolean rule98RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("27.95")) > 0;
    }
}

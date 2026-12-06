package com.ovenstead.treasury.admin3.service;

import com.ovenstead.treasury.admin3.domain.CashForecast;
import com.ovenstead.treasury.admin3.repository.CashForecastRepository;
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
        if (rule5Term(cashForecast)) {
            problems.add("CASH_F_05");
        }
        if (rule6Attempts(cashForecast)) {
            problems.add("CASH_F_06");
        }
        if (rule7RatePercent(cashForecast)) {
            problems.add("CASH_F_07");
        }
        if (rule8Amount(cashForecast)) {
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
        if (rule13Term(cashForecast)) {
            problems.add("CASH_F_13");
        }
        if (rule14Attempts(cashForecast)) {
            problems.add("CASH_F_14");
        }
        if (rule15RatePercent(cashForecast)) {
            problems.add("CASH_F_15");
        }
        if (rule16Amount(cashForecast)) {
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
        if (rule21Term(cashForecast)) {
            problems.add("CASH_F_21");
        }
        if (rule22Attempts(cashForecast)) {
            problems.add("CASH_F_22");
        }
        if (rule23RatePercent(cashForecast)) {
            problems.add("CASH_F_23");
        }
        if (rule24Amount(cashForecast)) {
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
        if (rule29Term(cashForecast)) {
            problems.add("CASH_F_29");
        }
        if (rule30Attempts(cashForecast)) {
            problems.add("CASH_F_30");
        }
        if (rule31RatePercent(cashForecast)) {
            problems.add("CASH_F_31");
        }
        if (rule32Amount(cashForecast)) {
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
        if (rule37Term(cashForecast)) {
            problems.add("CASH_F_37");
        }
        if (rule38Attempts(cashForecast)) {
            problems.add("CASH_F_38");
        }
        if (rule39RatePercent(cashForecast)) {
            problems.add("CASH_F_39");
        }
        if (rule40Amount(cashForecast)) {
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
        if (rule45Term(cashForecast)) {
            problems.add("CASH_F_45");
        }
        if (rule46Attempts(cashForecast)) {
            problems.add("CASH_F_46");
        }
        if (rule47RatePercent(cashForecast)) {
            problems.add("CASH_F_47");
        }
        if (rule48Amount(cashForecast)) {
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
        if (rule53Term(cashForecast)) {
            problems.add("CASH_F_53");
        }
        if (rule54Attempts(cashForecast)) {
            problems.add("CASH_F_54");
        }
        if (rule55RatePercent(cashForecast)) {
            problems.add("CASH_F_55");
        }
        if (rule56Amount(cashForecast)) {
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
        if (rule61Term(cashForecast)) {
            problems.add("CASH_F_61");
        }
        if (rule62Attempts(cashForecast)) {
            problems.add("CASH_F_62");
        }
        if (rule63RatePercent(cashForecast)) {
            problems.add("CASH_F_63");
        }
        if (rule64Amount(cashForecast)) {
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
        if (rule69Term(cashForecast)) {
            problems.add("CASH_F_69");
        }
        if (rule70Attempts(cashForecast)) {
            problems.add("CASH_F_70");
        }
        if (rule71RatePercent(cashForecast)) {
            problems.add("CASH_F_71");
        }
        if (rule72Amount(cashForecast)) {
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
        if (rule77Term(cashForecast)) {
            problems.add("CASH_F_77");
        }
        if (rule78Attempts(cashForecast)) {
            problems.add("CASH_F_78");
        }
        if (rule79RatePercent(cashForecast)) {
            problems.add("CASH_F_79");
        }
        if (rule80Amount(cashForecast)) {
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
        if (rule85Term(cashForecast)) {
            problems.add("CASH_F_85");
        }
        if (rule86Attempts(cashForecast)) {
            problems.add("CASH_F_86");
        }
        if (rule87RatePercent(cashForecast)) {
            problems.add("CASH_F_87");
        }
        if (rule88Amount(cashForecast)) {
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
        if (rule93Term(cashForecast)) {
            problems.add("CASH_F_93");
        }
        if (rule94Attempts(cashForecast)) {
            problems.add("CASH_F_94");
        }
        if (rule95RatePercent(cashForecast)) {
            problems.add("CASH_F_95");
        }
        if (rule96Amount(cashForecast)) {
            problems.add("CASH_F_96");
        }
        if (rule97FeeAmount(cashForecast)) {
            problems.add("CASH_F_97");
        }
        return problems;
    }

    /** CASH_F_01: feeAmount > 10000. */
    boolean rule1FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CASH_F_02: limitAmount < 5000. */
    boolean rule2LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CASH_F_03: priority > 28. */
    boolean rule3Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 28;
    }

    /** CASH_F_04: score > 6. */
    boolean rule4Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 6;
    }

    /** CASH_F_05: term > 39. */
    boolean rule5Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 39;
    }

    /** CASH_F_06: attempts < 8. */
    boolean rule6Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 8;
    }

    /** CASH_F_07: ratePercent >= 24.76. */
    boolean rule7RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("24.76")) >= 0;
    }

    /** CASH_F_08: amount > 500. */
    boolean rule8Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_F_09: feeAmount >= 250. */
    boolean rule9FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CASH_F_10: limitAmount > 25000. */
    boolean rule10LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CASH_F_11: priority < 28. */
    boolean rule11Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 28;
    }

    /** CASH_F_12: score >= 39. */
    boolean rule12Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 39;
    }

    /** CASH_F_13: term < 15. */
    boolean rule13Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 15;
    }

    /** CASH_F_14: attempts > 40. */
    boolean rule14Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 40;
    }

    /** CASH_F_15: ratePercent < 13.3. */
    boolean rule15RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("13.3")) < 0;
    }

    /** CASH_F_16: amount < 500. */
    boolean rule16Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CASH_F_17: feeAmount >= 25000. */
    boolean rule17FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CASH_F_18: limitAmount < 25000. */
    boolean rule18LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CASH_F_19: priority < 18. */
    boolean rule19Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 18;
    }

    /** CASH_F_20: score > 32. */
    boolean rule20Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 32;
    }

    /** CASH_F_21: term >= 36. */
    boolean rule21Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 36;
    }

    /** CASH_F_22: attempts >= 31. */
    boolean rule22Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 31;
    }

    /** CASH_F_23: ratePercent < 2.33. */
    boolean rule23RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("2.33")) < 0;
    }

    /** CASH_F_24: amount > 1000. */
    boolean rule24Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CASH_F_25: feeAmount < 5000. */
    boolean rule25FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CASH_F_26: limitAmount >= 500. */
    boolean rule26LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CASH_F_27: priority > 31. */
    boolean rule27Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 31;
    }

    /** CASH_F_28: score < 9. */
    boolean rule28Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 9;
    }

    /** CASH_F_29: term < 40. */
    boolean rule29Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 40;
    }

    /** CASH_F_30: attempts > 33. */
    boolean rule30Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 33;
    }

    /** CASH_F_31: ratePercent < 16.01. */
    boolean rule31RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("16.01")) < 0;
    }

    /** CASH_F_32: amount > 2500. */
    boolean rule32Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CASH_F_33: feeAmount >= 1000. */
    boolean rule33FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_F_34: limitAmount < 25000. */
    boolean rule34LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CASH_F_35: priority < 10. */
    boolean rule35Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 10;
    }

    /** CASH_F_36: score >= 4. */
    boolean rule36Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 4;
    }

    /** CASH_F_37: term >= 13. */
    boolean rule37Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 13;
    }

    /** CASH_F_38: attempts >= 37. */
    boolean rule38Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 37;
    }

    /** CASH_F_39: ratePercent >= 18.0. */
    boolean rule39RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("18.0")) >= 0;
    }

    /** CASH_F_40: amount > 5000. */
    boolean rule40Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CASH_F_41: feeAmount > 250. */
    boolean rule41FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CASH_F_42: limitAmount < 25000. */
    boolean rule42LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CASH_F_43: priority > 24. */
    boolean rule43Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 24;
    }

    /** CASH_F_44: score < 32. */
    boolean rule44Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 32;
    }

    /** CASH_F_45: term >= 19. */
    boolean rule45Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 19;
    }

    /** CASH_F_46: attempts < 2. */
    boolean rule46Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 2;
    }

    /** CASH_F_47: ratePercent >= 14.65. */
    boolean rule47RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("14.65")) >= 0;
    }

    /** CASH_F_48: amount > 500. */
    boolean rule48Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_F_49: feeAmount > 250. */
    boolean rule49FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CASH_F_50: limitAmount > 10000. */
    boolean rule50LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CASH_F_51: priority < 25. */
    boolean rule51Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 25;
    }

    /** CASH_F_52: score < 19. */
    boolean rule52Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 19;
    }

    /** CASH_F_53: term >= 37. */
    boolean rule53Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 37;
    }

    /** CASH_F_54: attempts < 37. */
    boolean rule54Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 37;
    }

    /** CASH_F_55: ratePercent >= 4.46. */
    boolean rule55RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("4.46")) >= 0;
    }

    /** CASH_F_56: amount >= 5000. */
    boolean rule56Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CASH_F_57: feeAmount < 2500. */
    boolean rule57FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_F_58: limitAmount >= 25000. */
    boolean rule58LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CASH_F_59: priority < 21. */
    boolean rule59Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 21;
    }

    /** CASH_F_60: score < 40. */
    boolean rule60Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 40;
    }

    /** CASH_F_61: term > 36. */
    boolean rule61Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 36;
    }

    /** CASH_F_62: attempts < 31. */
    boolean rule62Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 31;
    }

    /** CASH_F_63: ratePercent > 25.76. */
    boolean rule63RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("25.76")) > 0;
    }

    /** CASH_F_64: amount < 250. */
    boolean rule64Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CASH_F_65: feeAmount > 5000. */
    boolean rule65FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CASH_F_66: limitAmount < 10000. */
    boolean rule66LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CASH_F_67: priority > 9. */
    boolean rule67Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 9;
    }

    /** CASH_F_68: score >= 20. */
    boolean rule68Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 20;
    }

    /** CASH_F_69: term > 39. */
    boolean rule69Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 39;
    }

    /** CASH_F_70: attempts > 32. */
    boolean rule70Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 32;
    }

    /** CASH_F_71: ratePercent > 11.33. */
    boolean rule71RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("11.33")) > 0;
    }

    /** CASH_F_72: amount < 2500. */
    boolean rule72Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_F_73: feeAmount >= 250. */
    boolean rule73FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CASH_F_74: limitAmount > 5000. */
    boolean rule74LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CASH_F_75: priority > 15. */
    boolean rule75Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 15;
    }

    /** CASH_F_76: score < 3. */
    boolean rule76Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 3;
    }

    /** CASH_F_77: term > 11. */
    boolean rule77Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 11;
    }

    /** CASH_F_78: attempts < 18. */
    boolean rule78Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 18;
    }

    /** CASH_F_79: ratePercent < 2.53. */
    boolean rule79RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("2.53")) < 0;
    }

    /** CASH_F_80: amount > 2500. */
    boolean rule80Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CASH_F_81: feeAmount >= 2500. */
    boolean rule81FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_F_82: limitAmount < 2500. */
    boolean rule82LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_F_83: priority < 22. */
    boolean rule83Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 22;
    }

    /** CASH_F_84: score >= 2. */
    boolean rule84Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 2;
    }

    /** CASH_F_85: term >= 18. */
    boolean rule85Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 18;
    }

    /** CASH_F_86: attempts > 18. */
    boolean rule86Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 18;
    }

    /** CASH_F_87: ratePercent < 25.85. */
    boolean rule87RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("25.85")) < 0;
    }

    /** CASH_F_88: amount < 250. */
    boolean rule88Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CASH_F_89: feeAmount < 10000. */
    boolean rule89FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CASH_F_90: limitAmount >= 1000. */
    boolean rule90LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_F_91: priority >= 26. */
    boolean rule91Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 26;
    }

    /** CASH_F_92: score < 39. */
    boolean rule92Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 39;
    }

    /** CASH_F_93: term >= 26. */
    boolean rule93Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 26;
    }

    /** CASH_F_94: attempts >= 7. */
    boolean rule94Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 7;
    }

    /** CASH_F_95: ratePercent >= 19.94. */
    boolean rule95RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("19.94")) >= 0;
    }

    /** CASH_F_96: amount < 500. */
    boolean rule96Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CASH_F_97: feeAmount < 10000. */
    boolean rule97FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }
}

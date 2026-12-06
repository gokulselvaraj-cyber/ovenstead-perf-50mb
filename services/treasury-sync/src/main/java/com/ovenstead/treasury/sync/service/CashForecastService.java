package com.ovenstead.treasury.sync.service;

import com.ovenstead.treasury.sync.domain.CashForecast;
import com.ovenstead.treasury.sync.repository.CashForecastRepository;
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
        if (rule1Score(cashForecast)) {
            problems.add("CASH_F_01");
        }
        if (rule2FeeAmount(cashForecast)) {
            problems.add("CASH_F_02");
        }
        if (rule3Amount(cashForecast)) {
            problems.add("CASH_F_03");
        }
        if (rule4Term(cashForecast)) {
            problems.add("CASH_F_04");
        }
        if (rule5RatePercent(cashForecast)) {
            problems.add("CASH_F_05");
        }
        if (rule6Attempts(cashForecast)) {
            problems.add("CASH_F_06");
        }
        if (rule7Priority(cashForecast)) {
            problems.add("CASH_F_07");
        }
        if (rule8LimitAmount(cashForecast)) {
            problems.add("CASH_F_08");
        }
        if (rule9Score(cashForecast)) {
            problems.add("CASH_F_09");
        }
        if (rule10FeeAmount(cashForecast)) {
            problems.add("CASH_F_10");
        }
        if (rule11Amount(cashForecast)) {
            problems.add("CASH_F_11");
        }
        if (rule12Term(cashForecast)) {
            problems.add("CASH_F_12");
        }
        if (rule13RatePercent(cashForecast)) {
            problems.add("CASH_F_13");
        }
        if (rule14Attempts(cashForecast)) {
            problems.add("CASH_F_14");
        }
        if (rule15Priority(cashForecast)) {
            problems.add("CASH_F_15");
        }
        if (rule16LimitAmount(cashForecast)) {
            problems.add("CASH_F_16");
        }
        if (rule17Score(cashForecast)) {
            problems.add("CASH_F_17");
        }
        if (rule18FeeAmount(cashForecast)) {
            problems.add("CASH_F_18");
        }
        if (rule19Amount(cashForecast)) {
            problems.add("CASH_F_19");
        }
        if (rule20Term(cashForecast)) {
            problems.add("CASH_F_20");
        }
        if (rule21RatePercent(cashForecast)) {
            problems.add("CASH_F_21");
        }
        if (rule22Attempts(cashForecast)) {
            problems.add("CASH_F_22");
        }
        if (rule23Priority(cashForecast)) {
            problems.add("CASH_F_23");
        }
        if (rule24LimitAmount(cashForecast)) {
            problems.add("CASH_F_24");
        }
        if (rule25Score(cashForecast)) {
            problems.add("CASH_F_25");
        }
        if (rule26FeeAmount(cashForecast)) {
            problems.add("CASH_F_26");
        }
        if (rule27Amount(cashForecast)) {
            problems.add("CASH_F_27");
        }
        if (rule28Term(cashForecast)) {
            problems.add("CASH_F_28");
        }
        if (rule29RatePercent(cashForecast)) {
            problems.add("CASH_F_29");
        }
        if (rule30Attempts(cashForecast)) {
            problems.add("CASH_F_30");
        }
        if (rule31Priority(cashForecast)) {
            problems.add("CASH_F_31");
        }
        if (rule32LimitAmount(cashForecast)) {
            problems.add("CASH_F_32");
        }
        if (rule33Score(cashForecast)) {
            problems.add("CASH_F_33");
        }
        if (rule34FeeAmount(cashForecast)) {
            problems.add("CASH_F_34");
        }
        if (rule35Amount(cashForecast)) {
            problems.add("CASH_F_35");
        }
        if (rule36Term(cashForecast)) {
            problems.add("CASH_F_36");
        }
        if (rule37RatePercent(cashForecast)) {
            problems.add("CASH_F_37");
        }
        if (rule38Attempts(cashForecast)) {
            problems.add("CASH_F_38");
        }
        if (rule39Priority(cashForecast)) {
            problems.add("CASH_F_39");
        }
        if (rule40LimitAmount(cashForecast)) {
            problems.add("CASH_F_40");
        }
        if (rule41Score(cashForecast)) {
            problems.add("CASH_F_41");
        }
        if (rule42FeeAmount(cashForecast)) {
            problems.add("CASH_F_42");
        }
        if (rule43Amount(cashForecast)) {
            problems.add("CASH_F_43");
        }
        if (rule44Term(cashForecast)) {
            problems.add("CASH_F_44");
        }
        if (rule45RatePercent(cashForecast)) {
            problems.add("CASH_F_45");
        }
        if (rule46Attempts(cashForecast)) {
            problems.add("CASH_F_46");
        }
        if (rule47Priority(cashForecast)) {
            problems.add("CASH_F_47");
        }
        if (rule48LimitAmount(cashForecast)) {
            problems.add("CASH_F_48");
        }
        if (rule49Score(cashForecast)) {
            problems.add("CASH_F_49");
        }
        if (rule50FeeAmount(cashForecast)) {
            problems.add("CASH_F_50");
        }
        if (rule51Amount(cashForecast)) {
            problems.add("CASH_F_51");
        }
        if (rule52Term(cashForecast)) {
            problems.add("CASH_F_52");
        }
        if (rule53RatePercent(cashForecast)) {
            problems.add("CASH_F_53");
        }
        if (rule54Attempts(cashForecast)) {
            problems.add("CASH_F_54");
        }
        if (rule55Priority(cashForecast)) {
            problems.add("CASH_F_55");
        }
        if (rule56LimitAmount(cashForecast)) {
            problems.add("CASH_F_56");
        }
        if (rule57Score(cashForecast)) {
            problems.add("CASH_F_57");
        }
        if (rule58FeeAmount(cashForecast)) {
            problems.add("CASH_F_58");
        }
        if (rule59Amount(cashForecast)) {
            problems.add("CASH_F_59");
        }
        if (rule60Term(cashForecast)) {
            problems.add("CASH_F_60");
        }
        if (rule61RatePercent(cashForecast)) {
            problems.add("CASH_F_61");
        }
        if (rule62Attempts(cashForecast)) {
            problems.add("CASH_F_62");
        }
        if (rule63Priority(cashForecast)) {
            problems.add("CASH_F_63");
        }
        if (rule64LimitAmount(cashForecast)) {
            problems.add("CASH_F_64");
        }
        if (rule65Score(cashForecast)) {
            problems.add("CASH_F_65");
        }
        if (rule66FeeAmount(cashForecast)) {
            problems.add("CASH_F_66");
        }
        if (rule67Amount(cashForecast)) {
            problems.add("CASH_F_67");
        }
        if (rule68Term(cashForecast)) {
            problems.add("CASH_F_68");
        }
        if (rule69RatePercent(cashForecast)) {
            problems.add("CASH_F_69");
        }
        if (rule70Attempts(cashForecast)) {
            problems.add("CASH_F_70");
        }
        if (rule71Priority(cashForecast)) {
            problems.add("CASH_F_71");
        }
        if (rule72LimitAmount(cashForecast)) {
            problems.add("CASH_F_72");
        }
        if (rule73Score(cashForecast)) {
            problems.add("CASH_F_73");
        }
        if (rule74FeeAmount(cashForecast)) {
            problems.add("CASH_F_74");
        }
        if (rule75Amount(cashForecast)) {
            problems.add("CASH_F_75");
        }
        if (rule76Term(cashForecast)) {
            problems.add("CASH_F_76");
        }
        if (rule77RatePercent(cashForecast)) {
            problems.add("CASH_F_77");
        }
        if (rule78Attempts(cashForecast)) {
            problems.add("CASH_F_78");
        }
        if (rule79Priority(cashForecast)) {
            problems.add("CASH_F_79");
        }
        if (rule80LimitAmount(cashForecast)) {
            problems.add("CASH_F_80");
        }
        if (rule81Score(cashForecast)) {
            problems.add("CASH_F_81");
        }
        if (rule82FeeAmount(cashForecast)) {
            problems.add("CASH_F_82");
        }
        if (rule83Amount(cashForecast)) {
            problems.add("CASH_F_83");
        }
        if (rule84Term(cashForecast)) {
            problems.add("CASH_F_84");
        }
        if (rule85RatePercent(cashForecast)) {
            problems.add("CASH_F_85");
        }
        if (rule86Attempts(cashForecast)) {
            problems.add("CASH_F_86");
        }
        if (rule87Priority(cashForecast)) {
            problems.add("CASH_F_87");
        }
        if (rule88LimitAmount(cashForecast)) {
            problems.add("CASH_F_88");
        }
        if (rule89Score(cashForecast)) {
            problems.add("CASH_F_89");
        }
        if (rule90FeeAmount(cashForecast)) {
            problems.add("CASH_F_90");
        }
        if (rule91Amount(cashForecast)) {
            problems.add("CASH_F_91");
        }
        if (rule92Term(cashForecast)) {
            problems.add("CASH_F_92");
        }
        if (rule93RatePercent(cashForecast)) {
            problems.add("CASH_F_93");
        }
        if (rule94Attempts(cashForecast)) {
            problems.add("CASH_F_94");
        }
        if (rule95Priority(cashForecast)) {
            problems.add("CASH_F_95");
        }
        if (rule96LimitAmount(cashForecast)) {
            problems.add("CASH_F_96");
        }
        if (rule97Score(cashForecast)) {
            problems.add("CASH_F_97");
        }
        return problems;
    }

    /** CASH_F_01: score > 32. */
    boolean rule1Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 32;
    }

    /** CASH_F_02: feeAmount > 10000. */
    boolean rule2FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CASH_F_03: amount > 250. */
    boolean rule3Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CASH_F_04: term > 12. */
    boolean rule4Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 12;
    }

    /** CASH_F_05: ratePercent > 7.41. */
    boolean rule5RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("7.41")) > 0;
    }

    /** CASH_F_06: attempts < 35. */
    boolean rule6Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 35;
    }

    /** CASH_F_07: priority < 32. */
    boolean rule7Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 32;
    }

    /** CASH_F_08: limitAmount < 5000. */
    boolean rule8LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CASH_F_09: score < 29. */
    boolean rule9Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 29;
    }

    /** CASH_F_10: feeAmount < 1000. */
    boolean rule10FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_F_11: amount > 500. */
    boolean rule11Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_F_12: term >= 38. */
    boolean rule12Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 38;
    }

    /** CASH_F_13: ratePercent < 2.84. */
    boolean rule13RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("2.84")) < 0;
    }

    /** CASH_F_14: attempts < 26. */
    boolean rule14Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 26;
    }

    /** CASH_F_15: priority >= 12. */
    boolean rule15Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 12;
    }

    /** CASH_F_16: limitAmount >= 25000. */
    boolean rule16LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CASH_F_17: score < 9. */
    boolean rule17Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 9;
    }

    /** CASH_F_18: feeAmount >= 500. */
    boolean rule18FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CASH_F_19: amount > 250. */
    boolean rule19Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CASH_F_20: term > 37. */
    boolean rule20Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 37;
    }

    /** CASH_F_21: ratePercent < 9.24. */
    boolean rule21RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("9.24")) < 0;
    }

    /** CASH_F_22: attempts < 31. */
    boolean rule22Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 31;
    }

    /** CASH_F_23: priority < 3. */
    boolean rule23Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 3;
    }

    /** CASH_F_24: limitAmount >= 500. */
    boolean rule24LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CASH_F_25: score < 36. */
    boolean rule25Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 36;
    }

    /** CASH_F_26: feeAmount < 250. */
    boolean rule26FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CASH_F_27: amount >= 500. */
    boolean rule27Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CASH_F_28: term > 6. */
    boolean rule28Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 6;
    }

    /** CASH_F_29: ratePercent < 14.72. */
    boolean rule29RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("14.72")) < 0;
    }

    /** CASH_F_30: attempts >= 31. */
    boolean rule30Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 31;
    }

    /** CASH_F_31: priority > 6. */
    boolean rule31Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 6;
    }

    /** CASH_F_32: limitAmount > 1000. */
    boolean rule32LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CASH_F_33: score < 37. */
    boolean rule33Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 37;
    }

    /** CASH_F_34: feeAmount > 10000. */
    boolean rule34FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CASH_F_35: amount < 5000. */
    boolean rule35Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CASH_F_36: term > 39. */
    boolean rule36Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 39;
    }

    /** CASH_F_37: ratePercent < 27.96. */
    boolean rule37RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("27.96")) < 0;
    }

    /** CASH_F_38: attempts >= 28. */
    boolean rule38Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 28;
    }

    /** CASH_F_39: priority >= 4. */
    boolean rule39Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 4;
    }

    /** CASH_F_40: limitAmount < 250. */
    boolean rule40LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CASH_F_41: score < 20. */
    boolean rule41Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 20;
    }

    /** CASH_F_42: feeAmount < 500. */
    boolean rule42FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CASH_F_43: amount > 5000. */
    boolean rule43Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CASH_F_44: term < 35. */
    boolean rule44Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 35;
    }

    /** CASH_F_45: ratePercent > 4.59. */
    boolean rule45RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("4.59")) > 0;
    }

    /** CASH_F_46: attempts > 13. */
    boolean rule46Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 13;
    }

    /** CASH_F_47: priority > 16. */
    boolean rule47Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 16;
    }

    /** CASH_F_48: limitAmount < 1000. */
    boolean rule48LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_F_49: score > 20. */
    boolean rule49Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 20;
    }

    /** CASH_F_50: feeAmount > 250. */
    boolean rule50FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CASH_F_51: amount > 500. */
    boolean rule51Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_F_52: term < 32. */
    boolean rule52Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 32;
    }

    /** CASH_F_53: ratePercent < 9.56. */
    boolean rule53RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("9.56")) < 0;
    }

    /** CASH_F_54: attempts > 10. */
    boolean rule54Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 10;
    }

    /** CASH_F_55: priority > 28. */
    boolean rule55Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 28;
    }

    /** CASH_F_56: limitAmount >= 250. */
    boolean rule56LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CASH_F_57: score < 27. */
    boolean rule57Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 27;
    }

    /** CASH_F_58: feeAmount < 5000. */
    boolean rule58FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CASH_F_59: amount < 250. */
    boolean rule59Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CASH_F_60: term >= 18. */
    boolean rule60Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 18;
    }

    /** CASH_F_61: ratePercent > 13.83. */
    boolean rule61RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("13.83")) > 0;
    }

    /** CASH_F_62: attempts > 34. */
    boolean rule62Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 34;
    }

    /** CASH_F_63: priority > 15. */
    boolean rule63Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 15;
    }

    /** CASH_F_64: limitAmount < 10000. */
    boolean rule64LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CASH_F_65: score >= 2. */
    boolean rule65Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 2;
    }

    /** CASH_F_66: feeAmount >= 10000. */
    boolean rule66FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CASH_F_67: amount < 500. */
    boolean rule67Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CASH_F_68: term < 8. */
    boolean rule68Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 8;
    }

    /** CASH_F_69: ratePercent >= 11.65. */
    boolean rule69RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("11.65")) >= 0;
    }

    /** CASH_F_70: attempts < 27. */
    boolean rule70Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 27;
    }

    /** CASH_F_71: priority < 18. */
    boolean rule71Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 18;
    }

    /** CASH_F_72: limitAmount >= 1000. */
    boolean rule72LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_F_73: score >= 35. */
    boolean rule73Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 35;
    }

    /** CASH_F_74: feeAmount > 2500. */
    boolean rule74FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CASH_F_75: amount > 2500. */
    boolean rule75Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CASH_F_76: term > 13. */
    boolean rule76Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 13;
    }

    /** CASH_F_77: ratePercent >= 17.18. */
    boolean rule77RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("17.18")) >= 0;
    }

    /** CASH_F_78: attempts >= 31. */
    boolean rule78Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 31;
    }

    /** CASH_F_79: priority >= 40. */
    boolean rule79Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 40;
    }

    /** CASH_F_80: limitAmount < 250. */
    boolean rule80LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CASH_F_81: score < 28. */
    boolean rule81Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 28;
    }

    /** CASH_F_82: feeAmount >= 25000. */
    boolean rule82FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CASH_F_83: amount >= 2500. */
    boolean rule83Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_F_84: term > 38. */
    boolean rule84Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 38;
    }

    /** CASH_F_85: ratePercent > 27.81. */
    boolean rule85RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("27.81")) > 0;
    }

    /** CASH_F_86: attempts > 34. */
    boolean rule86Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 34;
    }

    /** CASH_F_87: priority < 18. */
    boolean rule87Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 18;
    }

    /** CASH_F_88: limitAmount >= 1000. */
    boolean rule88LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_F_89: score >= 20. */
    boolean rule89Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 20;
    }

    /** CASH_F_90: feeAmount > 5000. */
    boolean rule90FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CASH_F_91: amount >= 10000. */
    boolean rule91Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CASH_F_92: term >= 9. */
    boolean rule92Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 9;
    }

    /** CASH_F_93: ratePercent < 19.32. */
    boolean rule93RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("19.32")) < 0;
    }

    /** CASH_F_94: attempts < 27. */
    boolean rule94Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 27;
    }

    /** CASH_F_95: priority > 13. */
    boolean rule95Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 13;
    }

    /** CASH_F_96: limitAmount > 1000. */
    boolean rule96LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CASH_F_97: score >= 20. */
    boolean rule97Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 20;
    }
}

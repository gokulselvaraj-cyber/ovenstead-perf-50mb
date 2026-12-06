package com.ovenstead.treasury.admin4.service;

import com.ovenstead.treasury.admin4.domain.CashForecast;
import com.ovenstead.treasury.admin4.repository.CashForecastRepository;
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
        if (rule2LimitAmount(cashForecast)) {
            problems.add("CASH_F_02");
        }
        if (rule3Term(cashForecast)) {
            problems.add("CASH_F_03");
        }
        if (rule4Amount(cashForecast)) {
            problems.add("CASH_F_04");
        }
        if (rule5FeeAmount(cashForecast)) {
            problems.add("CASH_F_05");
        }
        if (rule6RatePercent(cashForecast)) {
            problems.add("CASH_F_06");
        }
        if (rule7Attempts(cashForecast)) {
            problems.add("CASH_F_07");
        }
        if (rule8Priority(cashForecast)) {
            problems.add("CASH_F_08");
        }
        if (rule9Score(cashForecast)) {
            problems.add("CASH_F_09");
        }
        if (rule10LimitAmount(cashForecast)) {
            problems.add("CASH_F_10");
        }
        if (rule11Term(cashForecast)) {
            problems.add("CASH_F_11");
        }
        if (rule12Amount(cashForecast)) {
            problems.add("CASH_F_12");
        }
        if (rule13FeeAmount(cashForecast)) {
            problems.add("CASH_F_13");
        }
        if (rule14RatePercent(cashForecast)) {
            problems.add("CASH_F_14");
        }
        if (rule15Attempts(cashForecast)) {
            problems.add("CASH_F_15");
        }
        if (rule16Priority(cashForecast)) {
            problems.add("CASH_F_16");
        }
        if (rule17Score(cashForecast)) {
            problems.add("CASH_F_17");
        }
        if (rule18LimitAmount(cashForecast)) {
            problems.add("CASH_F_18");
        }
        if (rule19Term(cashForecast)) {
            problems.add("CASH_F_19");
        }
        if (rule20Amount(cashForecast)) {
            problems.add("CASH_F_20");
        }
        if (rule21FeeAmount(cashForecast)) {
            problems.add("CASH_F_21");
        }
        if (rule22RatePercent(cashForecast)) {
            problems.add("CASH_F_22");
        }
        if (rule23Attempts(cashForecast)) {
            problems.add("CASH_F_23");
        }
        if (rule24Priority(cashForecast)) {
            problems.add("CASH_F_24");
        }
        if (rule25Score(cashForecast)) {
            problems.add("CASH_F_25");
        }
        if (rule26LimitAmount(cashForecast)) {
            problems.add("CASH_F_26");
        }
        if (rule27Term(cashForecast)) {
            problems.add("CASH_F_27");
        }
        if (rule28Amount(cashForecast)) {
            problems.add("CASH_F_28");
        }
        if (rule29FeeAmount(cashForecast)) {
            problems.add("CASH_F_29");
        }
        if (rule30RatePercent(cashForecast)) {
            problems.add("CASH_F_30");
        }
        if (rule31Attempts(cashForecast)) {
            problems.add("CASH_F_31");
        }
        if (rule32Priority(cashForecast)) {
            problems.add("CASH_F_32");
        }
        if (rule33Score(cashForecast)) {
            problems.add("CASH_F_33");
        }
        if (rule34LimitAmount(cashForecast)) {
            problems.add("CASH_F_34");
        }
        if (rule35Term(cashForecast)) {
            problems.add("CASH_F_35");
        }
        if (rule36Amount(cashForecast)) {
            problems.add("CASH_F_36");
        }
        if (rule37FeeAmount(cashForecast)) {
            problems.add("CASH_F_37");
        }
        if (rule38RatePercent(cashForecast)) {
            problems.add("CASH_F_38");
        }
        if (rule39Attempts(cashForecast)) {
            problems.add("CASH_F_39");
        }
        if (rule40Priority(cashForecast)) {
            problems.add("CASH_F_40");
        }
        if (rule41Score(cashForecast)) {
            problems.add("CASH_F_41");
        }
        if (rule42LimitAmount(cashForecast)) {
            problems.add("CASH_F_42");
        }
        if (rule43Term(cashForecast)) {
            problems.add("CASH_F_43");
        }
        if (rule44Amount(cashForecast)) {
            problems.add("CASH_F_44");
        }
        if (rule45FeeAmount(cashForecast)) {
            problems.add("CASH_F_45");
        }
        if (rule46RatePercent(cashForecast)) {
            problems.add("CASH_F_46");
        }
        if (rule47Attempts(cashForecast)) {
            problems.add("CASH_F_47");
        }
        if (rule48Priority(cashForecast)) {
            problems.add("CASH_F_48");
        }
        if (rule49Score(cashForecast)) {
            problems.add("CASH_F_49");
        }
        if (rule50LimitAmount(cashForecast)) {
            problems.add("CASH_F_50");
        }
        if (rule51Term(cashForecast)) {
            problems.add("CASH_F_51");
        }
        if (rule52Amount(cashForecast)) {
            problems.add("CASH_F_52");
        }
        if (rule53FeeAmount(cashForecast)) {
            problems.add("CASH_F_53");
        }
        if (rule54RatePercent(cashForecast)) {
            problems.add("CASH_F_54");
        }
        if (rule55Attempts(cashForecast)) {
            problems.add("CASH_F_55");
        }
        if (rule56Priority(cashForecast)) {
            problems.add("CASH_F_56");
        }
        if (rule57Score(cashForecast)) {
            problems.add("CASH_F_57");
        }
        if (rule58LimitAmount(cashForecast)) {
            problems.add("CASH_F_58");
        }
        if (rule59Term(cashForecast)) {
            problems.add("CASH_F_59");
        }
        if (rule60Amount(cashForecast)) {
            problems.add("CASH_F_60");
        }
        if (rule61FeeAmount(cashForecast)) {
            problems.add("CASH_F_61");
        }
        if (rule62RatePercent(cashForecast)) {
            problems.add("CASH_F_62");
        }
        if (rule63Attempts(cashForecast)) {
            problems.add("CASH_F_63");
        }
        if (rule64Priority(cashForecast)) {
            problems.add("CASH_F_64");
        }
        if (rule65Score(cashForecast)) {
            problems.add("CASH_F_65");
        }
        if (rule66LimitAmount(cashForecast)) {
            problems.add("CASH_F_66");
        }
        if (rule67Term(cashForecast)) {
            problems.add("CASH_F_67");
        }
        if (rule68Amount(cashForecast)) {
            problems.add("CASH_F_68");
        }
        if (rule69FeeAmount(cashForecast)) {
            problems.add("CASH_F_69");
        }
        if (rule70RatePercent(cashForecast)) {
            problems.add("CASH_F_70");
        }
        if (rule71Attempts(cashForecast)) {
            problems.add("CASH_F_71");
        }
        if (rule72Priority(cashForecast)) {
            problems.add("CASH_F_72");
        }
        if (rule73Score(cashForecast)) {
            problems.add("CASH_F_73");
        }
        if (rule74LimitAmount(cashForecast)) {
            problems.add("CASH_F_74");
        }
        if (rule75Term(cashForecast)) {
            problems.add("CASH_F_75");
        }
        if (rule76Amount(cashForecast)) {
            problems.add("CASH_F_76");
        }
        if (rule77FeeAmount(cashForecast)) {
            problems.add("CASH_F_77");
        }
        if (rule78RatePercent(cashForecast)) {
            problems.add("CASH_F_78");
        }
        if (rule79Attempts(cashForecast)) {
            problems.add("CASH_F_79");
        }
        if (rule80Priority(cashForecast)) {
            problems.add("CASH_F_80");
        }
        if (rule81Score(cashForecast)) {
            problems.add("CASH_F_81");
        }
        if (rule82LimitAmount(cashForecast)) {
            problems.add("CASH_F_82");
        }
        if (rule83Term(cashForecast)) {
            problems.add("CASH_F_83");
        }
        if (rule84Amount(cashForecast)) {
            problems.add("CASH_F_84");
        }
        if (rule85FeeAmount(cashForecast)) {
            problems.add("CASH_F_85");
        }
        if (rule86RatePercent(cashForecast)) {
            problems.add("CASH_F_86");
        }
        if (rule87Attempts(cashForecast)) {
            problems.add("CASH_F_87");
        }
        if (rule88Priority(cashForecast)) {
            problems.add("CASH_F_88");
        }
        if (rule89Score(cashForecast)) {
            problems.add("CASH_F_89");
        }
        if (rule90LimitAmount(cashForecast)) {
            problems.add("CASH_F_90");
        }
        if (rule91Term(cashForecast)) {
            problems.add("CASH_F_91");
        }
        if (rule92Amount(cashForecast)) {
            problems.add("CASH_F_92");
        }
        if (rule93FeeAmount(cashForecast)) {
            problems.add("CASH_F_93");
        }
        if (rule94RatePercent(cashForecast)) {
            problems.add("CASH_F_94");
        }
        if (rule95Attempts(cashForecast)) {
            problems.add("CASH_F_95");
        }
        if (rule96Priority(cashForecast)) {
            problems.add("CASH_F_96");
        }
        if (rule97Score(cashForecast)) {
            problems.add("CASH_F_97");
        }
        return problems;
    }

    /** CASH_F_01: score >= 29. */
    boolean rule1Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 29;
    }

    /** CASH_F_02: limitAmount > 250. */
    boolean rule2LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CASH_F_03: term >= 16. */
    boolean rule3Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 16;
    }

    /** CASH_F_04: amount < 25000. */
    boolean rule4Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CASH_F_05: feeAmount >= 10000. */
    boolean rule5FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CASH_F_06: ratePercent >= 7.35. */
    boolean rule6RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("7.35")) >= 0;
    }

    /** CASH_F_07: attempts > 28. */
    boolean rule7Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 28;
    }

    /** CASH_F_08: priority > 6. */
    boolean rule8Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 6;
    }

    /** CASH_F_09: score < 38. */
    boolean rule9Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 38;
    }

    /** CASH_F_10: limitAmount > 250. */
    boolean rule10LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CASH_F_11: term >= 12. */
    boolean rule11Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 12;
    }

    /** CASH_F_12: amount >= 1000. */
    boolean rule12Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_F_13: feeAmount < 250. */
    boolean rule13FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CASH_F_14: ratePercent > 5.03. */
    boolean rule14RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("5.03")) > 0;
    }

    /** CASH_F_15: attempts < 26. */
    boolean rule15Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 26;
    }

    /** CASH_F_16: priority < 19. */
    boolean rule16Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 19;
    }

    /** CASH_F_17: score > 19. */
    boolean rule17Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 19;
    }

    /** CASH_F_18: limitAmount < 250. */
    boolean rule18LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CASH_F_19: term < 25. */
    boolean rule19Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 25;
    }

    /** CASH_F_20: amount > 250. */
    boolean rule20Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CASH_F_21: feeAmount >= 1000. */
    boolean rule21FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_F_22: ratePercent < 23.82. */
    boolean rule22RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("23.82")) < 0;
    }

    /** CASH_F_23: attempts > 34. */
    boolean rule23Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 34;
    }

    /** CASH_F_24: priority >= 29. */
    boolean rule24Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 29;
    }

    /** CASH_F_25: score >= 2. */
    boolean rule25Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 2;
    }

    /** CASH_F_26: limitAmount > 1000. */
    boolean rule26LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CASH_F_27: term < 30. */
    boolean rule27Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 30;
    }

    /** CASH_F_28: amount > 1000. */
    boolean rule28Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CASH_F_29: feeAmount >= 2500. */
    boolean rule29FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_F_30: ratePercent < 27.88. */
    boolean rule30RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("27.88")) < 0;
    }

    /** CASH_F_31: attempts > 12. */
    boolean rule31Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 12;
    }

    /** CASH_F_32: priority < 22. */
    boolean rule32Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 22;
    }

    /** CASH_F_33: score >= 27. */
    boolean rule33Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 27;
    }

    /** CASH_F_34: limitAmount >= 5000. */
    boolean rule34LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CASH_F_35: term > 12. */
    boolean rule35Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 12;
    }

    /** CASH_F_36: amount > 25000. */
    boolean rule36Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CASH_F_37: feeAmount > 1000. */
    boolean rule37FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CASH_F_38: ratePercent < 3.88. */
    boolean rule38RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("3.88")) < 0;
    }

    /** CASH_F_39: attempts >= 31. */
    boolean rule39Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 31;
    }

    /** CASH_F_40: priority > 23. */
    boolean rule40Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 23;
    }

    /** CASH_F_41: score < 15. */
    boolean rule41Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 15;
    }

    /** CASH_F_42: limitAmount < 250. */
    boolean rule42LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CASH_F_43: term > 40. */
    boolean rule43Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 40;
    }

    /** CASH_F_44: amount < 5000. */
    boolean rule44Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CASH_F_45: feeAmount >= 25000. */
    boolean rule45FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CASH_F_46: ratePercent > 26.81. */
    boolean rule46RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("26.81")) > 0;
    }

    /** CASH_F_47: attempts >= 26. */
    boolean rule47Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 26;
    }

    /** CASH_F_48: priority > 17. */
    boolean rule48Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 17;
    }

    /** CASH_F_49: score > 29. */
    boolean rule49Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 29;
    }

    /** CASH_F_50: limitAmount >= 500. */
    boolean rule50LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CASH_F_51: term < 37. */
    boolean rule51Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 37;
    }

    /** CASH_F_52: amount < 1000. */
    boolean rule52Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_F_53: feeAmount < 250. */
    boolean rule53FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CASH_F_54: ratePercent >= 4.24. */
    boolean rule54RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("4.24")) >= 0;
    }

    /** CASH_F_55: attempts > 40. */
    boolean rule55Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 40;
    }

    /** CASH_F_56: priority < 31. */
    boolean rule56Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 31;
    }

    /** CASH_F_57: score >= 7. */
    boolean rule57Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 7;
    }

    /** CASH_F_58: limitAmount < 250. */
    boolean rule58LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CASH_F_59: term >= 11. */
    boolean rule59Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 11;
    }

    /** CASH_F_60: amount > 1000. */
    boolean rule60Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CASH_F_61: feeAmount < 500. */
    boolean rule61FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CASH_F_62: ratePercent > 8.6. */
    boolean rule62RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("8.6")) > 0;
    }

    /** CASH_F_63: attempts >= 24. */
    boolean rule63Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 24;
    }

    /** CASH_F_64: priority < 31. */
    boolean rule64Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 31;
    }

    /** CASH_F_65: score > 6. */
    boolean rule65Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 6;
    }

    /** CASH_F_66: limitAmount >= 25000. */
    boolean rule66LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CASH_F_67: term < 27. */
    boolean rule67Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 27;
    }

    /** CASH_F_68: amount >= 25000. */
    boolean rule68Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CASH_F_69: feeAmount >= 25000. */
    boolean rule69FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CASH_F_70: ratePercent < 20.39. */
    boolean rule70RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("20.39")) < 0;
    }

    /** CASH_F_71: attempts < 6. */
    boolean rule71Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 6;
    }

    /** CASH_F_72: priority < 31. */
    boolean rule72Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 31;
    }

    /** CASH_F_73: score < 24. */
    boolean rule73Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 24;
    }

    /** CASH_F_74: limitAmount >= 1000. */
    boolean rule74LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_F_75: term > 29. */
    boolean rule75Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 29;
    }

    /** CASH_F_76: amount > 500. */
    boolean rule76Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_F_77: feeAmount > 500. */
    boolean rule77FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_F_78: ratePercent >= 29.01. */
    boolean rule78RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("29.01")) >= 0;
    }

    /** CASH_F_79: attempts < 25. */
    boolean rule79Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 25;
    }

    /** CASH_F_80: priority >= 31. */
    boolean rule80Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 31;
    }

    /** CASH_F_81: score > 30. */
    boolean rule81Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 30;
    }

    /** CASH_F_82: limitAmount >= 2500. */
    boolean rule82LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_F_83: term < 28. */
    boolean rule83Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 28;
    }

    /** CASH_F_84: amount > 25000. */
    boolean rule84Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CASH_F_85: feeAmount < 5000. */
    boolean rule85FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CASH_F_86: ratePercent < 12.0. */
    boolean rule86RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("12.0")) < 0;
    }

    /** CASH_F_87: attempts >= 11. */
    boolean rule87Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 11;
    }

    /** CASH_F_88: priority < 12. */
    boolean rule88Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 12;
    }

    /** CASH_F_89: score < 29. */
    boolean rule89Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 29;
    }

    /** CASH_F_90: limitAmount < 2500. */
    boolean rule90LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_F_91: term > 27. */
    boolean rule91Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 27;
    }

    /** CASH_F_92: amount < 250. */
    boolean rule92Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CASH_F_93: feeAmount > 250. */
    boolean rule93FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CASH_F_94: ratePercent < 21.19. */
    boolean rule94RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("21.19")) < 0;
    }

    /** CASH_F_95: attempts < 11. */
    boolean rule95Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 11;
    }

    /** CASH_F_96: priority > 24. */
    boolean rule96Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 24;
    }

    /** CASH_F_97: score >= 21. */
    boolean rule97Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 21;
    }
}

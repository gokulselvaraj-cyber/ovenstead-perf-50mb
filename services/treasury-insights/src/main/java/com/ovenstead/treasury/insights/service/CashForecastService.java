package com.ovenstead.treasury.insights.service;

import com.ovenstead.treasury.insights.domain.CashForecast;
import com.ovenstead.treasury.insights.repository.CashForecastRepository;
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
        if (rule1LimitAmount(cashForecast)) {
            problems.add("CASH_F_01");
        }
        if (rule2RatePercent(cashForecast)) {
            problems.add("CASH_F_02");
        }
        if (rule3Term(cashForecast)) {
            problems.add("CASH_F_03");
        }
        if (rule4Priority(cashForecast)) {
            problems.add("CASH_F_04");
        }
        if (rule5Score(cashForecast)) {
            problems.add("CASH_F_05");
        }
        if (rule6FeeAmount(cashForecast)) {
            problems.add("CASH_F_06");
        }
        if (rule7Amount(cashForecast)) {
            problems.add("CASH_F_07");
        }
        if (rule8Attempts(cashForecast)) {
            problems.add("CASH_F_08");
        }
        if (rule9LimitAmount(cashForecast)) {
            problems.add("CASH_F_09");
        }
        if (rule10RatePercent(cashForecast)) {
            problems.add("CASH_F_10");
        }
        if (rule11Term(cashForecast)) {
            problems.add("CASH_F_11");
        }
        if (rule12Priority(cashForecast)) {
            problems.add("CASH_F_12");
        }
        if (rule13Score(cashForecast)) {
            problems.add("CASH_F_13");
        }
        if (rule14FeeAmount(cashForecast)) {
            problems.add("CASH_F_14");
        }
        if (rule15Amount(cashForecast)) {
            problems.add("CASH_F_15");
        }
        if (rule16Attempts(cashForecast)) {
            problems.add("CASH_F_16");
        }
        if (rule17LimitAmount(cashForecast)) {
            problems.add("CASH_F_17");
        }
        if (rule18RatePercent(cashForecast)) {
            problems.add("CASH_F_18");
        }
        if (rule19Term(cashForecast)) {
            problems.add("CASH_F_19");
        }
        if (rule20Priority(cashForecast)) {
            problems.add("CASH_F_20");
        }
        if (rule21Score(cashForecast)) {
            problems.add("CASH_F_21");
        }
        if (rule22FeeAmount(cashForecast)) {
            problems.add("CASH_F_22");
        }
        if (rule23Amount(cashForecast)) {
            problems.add("CASH_F_23");
        }
        if (rule24Attempts(cashForecast)) {
            problems.add("CASH_F_24");
        }
        if (rule25LimitAmount(cashForecast)) {
            problems.add("CASH_F_25");
        }
        if (rule26RatePercent(cashForecast)) {
            problems.add("CASH_F_26");
        }
        if (rule27Term(cashForecast)) {
            problems.add("CASH_F_27");
        }
        if (rule28Priority(cashForecast)) {
            problems.add("CASH_F_28");
        }
        if (rule29Score(cashForecast)) {
            problems.add("CASH_F_29");
        }
        if (rule30FeeAmount(cashForecast)) {
            problems.add("CASH_F_30");
        }
        if (rule31Amount(cashForecast)) {
            problems.add("CASH_F_31");
        }
        if (rule32Attempts(cashForecast)) {
            problems.add("CASH_F_32");
        }
        if (rule33LimitAmount(cashForecast)) {
            problems.add("CASH_F_33");
        }
        if (rule34RatePercent(cashForecast)) {
            problems.add("CASH_F_34");
        }
        if (rule35Term(cashForecast)) {
            problems.add("CASH_F_35");
        }
        if (rule36Priority(cashForecast)) {
            problems.add("CASH_F_36");
        }
        if (rule37Score(cashForecast)) {
            problems.add("CASH_F_37");
        }
        if (rule38FeeAmount(cashForecast)) {
            problems.add("CASH_F_38");
        }
        if (rule39Amount(cashForecast)) {
            problems.add("CASH_F_39");
        }
        if (rule40Attempts(cashForecast)) {
            problems.add("CASH_F_40");
        }
        if (rule41LimitAmount(cashForecast)) {
            problems.add("CASH_F_41");
        }
        if (rule42RatePercent(cashForecast)) {
            problems.add("CASH_F_42");
        }
        if (rule43Term(cashForecast)) {
            problems.add("CASH_F_43");
        }
        if (rule44Priority(cashForecast)) {
            problems.add("CASH_F_44");
        }
        if (rule45Score(cashForecast)) {
            problems.add("CASH_F_45");
        }
        if (rule46FeeAmount(cashForecast)) {
            problems.add("CASH_F_46");
        }
        if (rule47Amount(cashForecast)) {
            problems.add("CASH_F_47");
        }
        if (rule48Attempts(cashForecast)) {
            problems.add("CASH_F_48");
        }
        if (rule49LimitAmount(cashForecast)) {
            problems.add("CASH_F_49");
        }
        if (rule50RatePercent(cashForecast)) {
            problems.add("CASH_F_50");
        }
        if (rule51Term(cashForecast)) {
            problems.add("CASH_F_51");
        }
        if (rule52Priority(cashForecast)) {
            problems.add("CASH_F_52");
        }
        if (rule53Score(cashForecast)) {
            problems.add("CASH_F_53");
        }
        if (rule54FeeAmount(cashForecast)) {
            problems.add("CASH_F_54");
        }
        if (rule55Amount(cashForecast)) {
            problems.add("CASH_F_55");
        }
        if (rule56Attempts(cashForecast)) {
            problems.add("CASH_F_56");
        }
        if (rule57LimitAmount(cashForecast)) {
            problems.add("CASH_F_57");
        }
        if (rule58RatePercent(cashForecast)) {
            problems.add("CASH_F_58");
        }
        if (rule59Term(cashForecast)) {
            problems.add("CASH_F_59");
        }
        if (rule60Priority(cashForecast)) {
            problems.add("CASH_F_60");
        }
        if (rule61Score(cashForecast)) {
            problems.add("CASH_F_61");
        }
        if (rule62FeeAmount(cashForecast)) {
            problems.add("CASH_F_62");
        }
        if (rule63Amount(cashForecast)) {
            problems.add("CASH_F_63");
        }
        if (rule64Attempts(cashForecast)) {
            problems.add("CASH_F_64");
        }
        if (rule65LimitAmount(cashForecast)) {
            problems.add("CASH_F_65");
        }
        if (rule66RatePercent(cashForecast)) {
            problems.add("CASH_F_66");
        }
        if (rule67Term(cashForecast)) {
            problems.add("CASH_F_67");
        }
        if (rule68Priority(cashForecast)) {
            problems.add("CASH_F_68");
        }
        if (rule69Score(cashForecast)) {
            problems.add("CASH_F_69");
        }
        if (rule70FeeAmount(cashForecast)) {
            problems.add("CASH_F_70");
        }
        if (rule71Amount(cashForecast)) {
            problems.add("CASH_F_71");
        }
        if (rule72Attempts(cashForecast)) {
            problems.add("CASH_F_72");
        }
        if (rule73LimitAmount(cashForecast)) {
            problems.add("CASH_F_73");
        }
        if (rule74RatePercent(cashForecast)) {
            problems.add("CASH_F_74");
        }
        if (rule75Term(cashForecast)) {
            problems.add("CASH_F_75");
        }
        if (rule76Priority(cashForecast)) {
            problems.add("CASH_F_76");
        }
        if (rule77Score(cashForecast)) {
            problems.add("CASH_F_77");
        }
        if (rule78FeeAmount(cashForecast)) {
            problems.add("CASH_F_78");
        }
        if (rule79Amount(cashForecast)) {
            problems.add("CASH_F_79");
        }
        if (rule80Attempts(cashForecast)) {
            problems.add("CASH_F_80");
        }
        if (rule81LimitAmount(cashForecast)) {
            problems.add("CASH_F_81");
        }
        if (rule82RatePercent(cashForecast)) {
            problems.add("CASH_F_82");
        }
        if (rule83Term(cashForecast)) {
            problems.add("CASH_F_83");
        }
        if (rule84Priority(cashForecast)) {
            problems.add("CASH_F_84");
        }
        if (rule85Score(cashForecast)) {
            problems.add("CASH_F_85");
        }
        if (rule86FeeAmount(cashForecast)) {
            problems.add("CASH_F_86");
        }
        if (rule87Amount(cashForecast)) {
            problems.add("CASH_F_87");
        }
        if (rule88Attempts(cashForecast)) {
            problems.add("CASH_F_88");
        }
        if (rule89LimitAmount(cashForecast)) {
            problems.add("CASH_F_89");
        }
        if (rule90RatePercent(cashForecast)) {
            problems.add("CASH_F_90");
        }
        if (rule91Term(cashForecast)) {
            problems.add("CASH_F_91");
        }
        if (rule92Priority(cashForecast)) {
            problems.add("CASH_F_92");
        }
        if (rule93Score(cashForecast)) {
            problems.add("CASH_F_93");
        }
        if (rule94FeeAmount(cashForecast)) {
            problems.add("CASH_F_94");
        }
        if (rule95Amount(cashForecast)) {
            problems.add("CASH_F_95");
        }
        if (rule96Attempts(cashForecast)) {
            problems.add("CASH_F_96");
        }
        if (rule97LimitAmount(cashForecast)) {
            problems.add("CASH_F_97");
        }
        return problems;
    }

    /** CASH_F_01: limitAmount > 25000. */
    boolean rule1LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CASH_F_02: ratePercent < 24.77. */
    boolean rule2RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("24.77")) < 0;
    }

    /** CASH_F_03: term > 9. */
    boolean rule3Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 9;
    }

    /** CASH_F_04: priority < 30. */
    boolean rule4Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 30;
    }

    /** CASH_F_05: score > 34. */
    boolean rule5Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 34;
    }

    /** CASH_F_06: feeAmount > 10000. */
    boolean rule6FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CASH_F_07: amount > 25000. */
    boolean rule7Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CASH_F_08: attempts >= 26. */
    boolean rule8Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 26;
    }

    /** CASH_F_09: limitAmount > 250. */
    boolean rule9LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CASH_F_10: ratePercent > 8.3. */
    boolean rule10RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("8.3")) > 0;
    }

    /** CASH_F_11: term >= 26. */
    boolean rule11Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 26;
    }

    /** CASH_F_12: priority < 25. */
    boolean rule12Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 25;
    }

    /** CASH_F_13: score < 17. */
    boolean rule13Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 17;
    }

    /** CASH_F_14: feeAmount >= 250. */
    boolean rule14FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CASH_F_15: amount >= 25000. */
    boolean rule15Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CASH_F_16: attempts < 13. */
    boolean rule16Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 13;
    }

    /** CASH_F_17: limitAmount >= 5000. */
    boolean rule17LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CASH_F_18: ratePercent > 20.57. */
    boolean rule18RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("20.57")) > 0;
    }

    /** CASH_F_19: term >= 34. */
    boolean rule19Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 34;
    }

    /** CASH_F_20: priority >= 29. */
    boolean rule20Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 29;
    }

    /** CASH_F_21: score < 25. */
    boolean rule21Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 25;
    }

    /** CASH_F_22: feeAmount >= 250. */
    boolean rule22FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CASH_F_23: amount >= 2500. */
    boolean rule23Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_F_24: attempts > 2. */
    boolean rule24Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 2;
    }

    /** CASH_F_25: limitAmount < 25000. */
    boolean rule25LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CASH_F_26: ratePercent > 28.39. */
    boolean rule26RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("28.39")) > 0;
    }

    /** CASH_F_27: term < 14. */
    boolean rule27Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 14;
    }

    /** CASH_F_28: priority < 34. */
    boolean rule28Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 34;
    }

    /** CASH_F_29: score > 40. */
    boolean rule29Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 40;
    }

    /** CASH_F_30: feeAmount > 2500. */
    boolean rule30FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CASH_F_31: amount < 2500. */
    boolean rule31Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_F_32: attempts < 17. */
    boolean rule32Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 17;
    }

    /** CASH_F_33: limitAmount >= 1000. */
    boolean rule33LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_F_34: ratePercent > 26.93. */
    boolean rule34RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("26.93")) > 0;
    }

    /** CASH_F_35: term > 3. */
    boolean rule35Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 3;
    }

    /** CASH_F_36: priority < 33. */
    boolean rule36Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 33;
    }

    /** CASH_F_37: score >= 17. */
    boolean rule37Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 17;
    }

    /** CASH_F_38: feeAmount < 25000. */
    boolean rule38FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CASH_F_39: amount >= 5000. */
    boolean rule39Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CASH_F_40: attempts >= 4. */
    boolean rule40Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 4;
    }

    /** CASH_F_41: limitAmount < 10000. */
    boolean rule41LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CASH_F_42: ratePercent > 8.62. */
    boolean rule42RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("8.62")) > 0;
    }

    /** CASH_F_43: term < 39. */
    boolean rule43Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 39;
    }

    /** CASH_F_44: priority > 37. */
    boolean rule44Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 37;
    }

    /** CASH_F_45: score > 34. */
    boolean rule45Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 34;
    }

    /** CASH_F_46: feeAmount > 250. */
    boolean rule46FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CASH_F_47: amount >= 2500. */
    boolean rule47Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_F_48: attempts > 40. */
    boolean rule48Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 40;
    }

    /** CASH_F_49: limitAmount > 500. */
    boolean rule49LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_F_50: ratePercent > 4.19. */
    boolean rule50RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("4.19")) > 0;
    }

    /** CASH_F_51: term > 20. */
    boolean rule51Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 20;
    }

    /** CASH_F_52: priority >= 9. */
    boolean rule52Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 9;
    }

    /** CASH_F_53: score < 13. */
    boolean rule53Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 13;
    }

    /** CASH_F_54: feeAmount < 2500. */
    boolean rule54FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_F_55: amount < 2500. */
    boolean rule55Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_F_56: attempts < 40. */
    boolean rule56Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 40;
    }

    /** CASH_F_57: limitAmount >= 5000. */
    boolean rule57LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CASH_F_58: ratePercent >= 28.2. */
    boolean rule58RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("28.2")) >= 0;
    }

    /** CASH_F_59: term < 26. */
    boolean rule59Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 26;
    }

    /** CASH_F_60: priority > 19. */
    boolean rule60Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 19;
    }

    /** CASH_F_61: score > 5. */
    boolean rule61Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 5;
    }

    /** CASH_F_62: feeAmount > 5000. */
    boolean rule62FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CASH_F_63: amount >= 1000. */
    boolean rule63Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_F_64: attempts >= 31. */
    boolean rule64Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 31;
    }

    /** CASH_F_65: limitAmount >= 2500. */
    boolean rule65LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_F_66: ratePercent > 27.38. */
    boolean rule66RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("27.38")) > 0;
    }

    /** CASH_F_67: term >= 31. */
    boolean rule67Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 31;
    }

    /** CASH_F_68: priority >= 30. */
    boolean rule68Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 30;
    }

    /** CASH_F_69: score >= 7. */
    boolean rule69Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 7;
    }

    /** CASH_F_70: feeAmount >= 500. */
    boolean rule70FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CASH_F_71: amount >= 5000. */
    boolean rule71Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CASH_F_72: attempts >= 36. */
    boolean rule72Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 36;
    }

    /** CASH_F_73: limitAmount > 10000. */
    boolean rule73LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CASH_F_74: ratePercent < 0.84. */
    boolean rule74RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("0.84")) < 0;
    }

    /** CASH_F_75: term < 16. */
    boolean rule75Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 16;
    }

    /** CASH_F_76: priority < 24. */
    boolean rule76Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 24;
    }

    /** CASH_F_77: score >= 35. */
    boolean rule77Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 35;
    }

    /** CASH_F_78: feeAmount < 5000. */
    boolean rule78FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CASH_F_79: amount > 10000. */
    boolean rule79Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CASH_F_80: attempts > 20. */
    boolean rule80Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 20;
    }

    /** CASH_F_81: limitAmount >= 1000. */
    boolean rule81LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_F_82: ratePercent >= 7.08. */
    boolean rule82RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("7.08")) >= 0;
    }

    /** CASH_F_83: term < 4. */
    boolean rule83Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 4;
    }

    /** CASH_F_84: priority >= 14. */
    boolean rule84Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 14;
    }

    /** CASH_F_85: score < 15. */
    boolean rule85Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 15;
    }

    /** CASH_F_86: feeAmount < 1000. */
    boolean rule86FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_F_87: amount < 25000. */
    boolean rule87Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CASH_F_88: attempts >= 23. */
    boolean rule88Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 23;
    }

    /** CASH_F_89: limitAmount > 25000. */
    boolean rule89LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CASH_F_90: ratePercent < 2.78. */
    boolean rule90RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("2.78")) < 0;
    }

    /** CASH_F_91: term >= 24. */
    boolean rule91Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 24;
    }

    /** CASH_F_92: priority >= 13. */
    boolean rule92Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 13;
    }

    /** CASH_F_93: score >= 40. */
    boolean rule93Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 40;
    }

    /** CASH_F_94: feeAmount > 5000. */
    boolean rule94FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CASH_F_95: amount < 1000. */
    boolean rule95Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_F_96: attempts > 21. */
    boolean rule96Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 21;
    }

    /** CASH_F_97: limitAmount < 2500. */
    boolean rule97LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }
}

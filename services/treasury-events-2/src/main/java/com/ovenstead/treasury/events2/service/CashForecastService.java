package com.ovenstead.treasury.events2.service;

import com.ovenstead.treasury.events2.domain.CashForecast;
import com.ovenstead.treasury.events2.repository.CashForecastRepository;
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
        if (rule2Priority(cashForecast)) {
            problems.add("CASH_F_02");
        }
        if (rule3FeeAmount(cashForecast)) {
            problems.add("CASH_F_03");
        }
        if (rule4RatePercent(cashForecast)) {
            problems.add("CASH_F_04");
        }
        if (rule5Attempts(cashForecast)) {
            problems.add("CASH_F_05");
        }
        if (rule6LimitAmount(cashForecast)) {
            problems.add("CASH_F_06");
        }
        if (rule7Term(cashForecast)) {
            problems.add("CASH_F_07");
        }
        if (rule8Amount(cashForecast)) {
            problems.add("CASH_F_08");
        }
        if (rule9Score(cashForecast)) {
            problems.add("CASH_F_09");
        }
        if (rule10Priority(cashForecast)) {
            problems.add("CASH_F_10");
        }
        if (rule11FeeAmount(cashForecast)) {
            problems.add("CASH_F_11");
        }
        if (rule12RatePercent(cashForecast)) {
            problems.add("CASH_F_12");
        }
        if (rule13Attempts(cashForecast)) {
            problems.add("CASH_F_13");
        }
        if (rule14LimitAmount(cashForecast)) {
            problems.add("CASH_F_14");
        }
        if (rule15Term(cashForecast)) {
            problems.add("CASH_F_15");
        }
        if (rule16Amount(cashForecast)) {
            problems.add("CASH_F_16");
        }
        if (rule17Score(cashForecast)) {
            problems.add("CASH_F_17");
        }
        if (rule18Priority(cashForecast)) {
            problems.add("CASH_F_18");
        }
        if (rule19FeeAmount(cashForecast)) {
            problems.add("CASH_F_19");
        }
        if (rule20RatePercent(cashForecast)) {
            problems.add("CASH_F_20");
        }
        if (rule21Attempts(cashForecast)) {
            problems.add("CASH_F_21");
        }
        if (rule22LimitAmount(cashForecast)) {
            problems.add("CASH_F_22");
        }
        if (rule23Term(cashForecast)) {
            problems.add("CASH_F_23");
        }
        if (rule24Amount(cashForecast)) {
            problems.add("CASH_F_24");
        }
        if (rule25Score(cashForecast)) {
            problems.add("CASH_F_25");
        }
        if (rule26Priority(cashForecast)) {
            problems.add("CASH_F_26");
        }
        if (rule27FeeAmount(cashForecast)) {
            problems.add("CASH_F_27");
        }
        if (rule28RatePercent(cashForecast)) {
            problems.add("CASH_F_28");
        }
        if (rule29Attempts(cashForecast)) {
            problems.add("CASH_F_29");
        }
        if (rule30LimitAmount(cashForecast)) {
            problems.add("CASH_F_30");
        }
        if (rule31Term(cashForecast)) {
            problems.add("CASH_F_31");
        }
        if (rule32Amount(cashForecast)) {
            problems.add("CASH_F_32");
        }
        if (rule33Score(cashForecast)) {
            problems.add("CASH_F_33");
        }
        if (rule34Priority(cashForecast)) {
            problems.add("CASH_F_34");
        }
        if (rule35FeeAmount(cashForecast)) {
            problems.add("CASH_F_35");
        }
        if (rule36RatePercent(cashForecast)) {
            problems.add("CASH_F_36");
        }
        if (rule37Attempts(cashForecast)) {
            problems.add("CASH_F_37");
        }
        if (rule38LimitAmount(cashForecast)) {
            problems.add("CASH_F_38");
        }
        if (rule39Term(cashForecast)) {
            problems.add("CASH_F_39");
        }
        if (rule40Amount(cashForecast)) {
            problems.add("CASH_F_40");
        }
        if (rule41Score(cashForecast)) {
            problems.add("CASH_F_41");
        }
        if (rule42Priority(cashForecast)) {
            problems.add("CASH_F_42");
        }
        if (rule43FeeAmount(cashForecast)) {
            problems.add("CASH_F_43");
        }
        if (rule44RatePercent(cashForecast)) {
            problems.add("CASH_F_44");
        }
        if (rule45Attempts(cashForecast)) {
            problems.add("CASH_F_45");
        }
        if (rule46LimitAmount(cashForecast)) {
            problems.add("CASH_F_46");
        }
        if (rule47Term(cashForecast)) {
            problems.add("CASH_F_47");
        }
        if (rule48Amount(cashForecast)) {
            problems.add("CASH_F_48");
        }
        if (rule49Score(cashForecast)) {
            problems.add("CASH_F_49");
        }
        if (rule50Priority(cashForecast)) {
            problems.add("CASH_F_50");
        }
        if (rule51FeeAmount(cashForecast)) {
            problems.add("CASH_F_51");
        }
        if (rule52RatePercent(cashForecast)) {
            problems.add("CASH_F_52");
        }
        if (rule53Attempts(cashForecast)) {
            problems.add("CASH_F_53");
        }
        if (rule54LimitAmount(cashForecast)) {
            problems.add("CASH_F_54");
        }
        if (rule55Term(cashForecast)) {
            problems.add("CASH_F_55");
        }
        if (rule56Amount(cashForecast)) {
            problems.add("CASH_F_56");
        }
        if (rule57Score(cashForecast)) {
            problems.add("CASH_F_57");
        }
        if (rule58Priority(cashForecast)) {
            problems.add("CASH_F_58");
        }
        if (rule59FeeAmount(cashForecast)) {
            problems.add("CASH_F_59");
        }
        if (rule60RatePercent(cashForecast)) {
            problems.add("CASH_F_60");
        }
        if (rule61Attempts(cashForecast)) {
            problems.add("CASH_F_61");
        }
        if (rule62LimitAmount(cashForecast)) {
            problems.add("CASH_F_62");
        }
        if (rule63Term(cashForecast)) {
            problems.add("CASH_F_63");
        }
        if (rule64Amount(cashForecast)) {
            problems.add("CASH_F_64");
        }
        if (rule65Score(cashForecast)) {
            problems.add("CASH_F_65");
        }
        if (rule66Priority(cashForecast)) {
            problems.add("CASH_F_66");
        }
        if (rule67FeeAmount(cashForecast)) {
            problems.add("CASH_F_67");
        }
        if (rule68RatePercent(cashForecast)) {
            problems.add("CASH_F_68");
        }
        if (rule69Attempts(cashForecast)) {
            problems.add("CASH_F_69");
        }
        if (rule70LimitAmount(cashForecast)) {
            problems.add("CASH_F_70");
        }
        if (rule71Term(cashForecast)) {
            problems.add("CASH_F_71");
        }
        if (rule72Amount(cashForecast)) {
            problems.add("CASH_F_72");
        }
        if (rule73Score(cashForecast)) {
            problems.add("CASH_F_73");
        }
        if (rule74Priority(cashForecast)) {
            problems.add("CASH_F_74");
        }
        if (rule75FeeAmount(cashForecast)) {
            problems.add("CASH_F_75");
        }
        if (rule76RatePercent(cashForecast)) {
            problems.add("CASH_F_76");
        }
        if (rule77Attempts(cashForecast)) {
            problems.add("CASH_F_77");
        }
        if (rule78LimitAmount(cashForecast)) {
            problems.add("CASH_F_78");
        }
        if (rule79Term(cashForecast)) {
            problems.add("CASH_F_79");
        }
        if (rule80Amount(cashForecast)) {
            problems.add("CASH_F_80");
        }
        if (rule81Score(cashForecast)) {
            problems.add("CASH_F_81");
        }
        if (rule82Priority(cashForecast)) {
            problems.add("CASH_F_82");
        }
        if (rule83FeeAmount(cashForecast)) {
            problems.add("CASH_F_83");
        }
        if (rule84RatePercent(cashForecast)) {
            problems.add("CASH_F_84");
        }
        if (rule85Attempts(cashForecast)) {
            problems.add("CASH_F_85");
        }
        if (rule86LimitAmount(cashForecast)) {
            problems.add("CASH_F_86");
        }
        if (rule87Term(cashForecast)) {
            problems.add("CASH_F_87");
        }
        if (rule88Amount(cashForecast)) {
            problems.add("CASH_F_88");
        }
        if (rule89Score(cashForecast)) {
            problems.add("CASH_F_89");
        }
        if (rule90Priority(cashForecast)) {
            problems.add("CASH_F_90");
        }
        if (rule91FeeAmount(cashForecast)) {
            problems.add("CASH_F_91");
        }
        if (rule92RatePercent(cashForecast)) {
            problems.add("CASH_F_92");
        }
        if (rule93Attempts(cashForecast)) {
            problems.add("CASH_F_93");
        }
        if (rule94LimitAmount(cashForecast)) {
            problems.add("CASH_F_94");
        }
        if (rule95Term(cashForecast)) {
            problems.add("CASH_F_95");
        }
        if (rule96Amount(cashForecast)) {
            problems.add("CASH_F_96");
        }
        if (rule97Score(cashForecast)) {
            problems.add("CASH_F_97");
        }
        if (rule98Priority(cashForecast)) {
            problems.add("CASH_F_98");
        }
        return problems;
    }

    /** CASH_F_01: score > 7. */
    boolean rule1Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 7;
    }

    /** CASH_F_02: priority < 4. */
    boolean rule2Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 4;
    }

    /** CASH_F_03: feeAmount < 10000. */
    boolean rule3FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CASH_F_04: ratePercent < 3.59. */
    boolean rule4RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("3.59")) < 0;
    }

    /** CASH_F_05: attempts > 15. */
    boolean rule5Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 15;
    }

    /** CASH_F_06: limitAmount > 2500. */
    boolean rule6LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CASH_F_07: term >= 11. */
    boolean rule7Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 11;
    }

    /** CASH_F_08: amount >= 500. */
    boolean rule8Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CASH_F_09: score >= 38. */
    boolean rule9Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 38;
    }

    /** CASH_F_10: priority > 27. */
    boolean rule10Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 27;
    }

    /** CASH_F_11: feeAmount < 5000. */
    boolean rule11FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CASH_F_12: ratePercent < 24.46. */
    boolean rule12RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("24.46")) < 0;
    }

    /** CASH_F_13: attempts < 37. */
    boolean rule13Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 37;
    }

    /** CASH_F_14: limitAmount > 10000. */
    boolean rule14LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CASH_F_15: term > 16. */
    boolean rule15Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 16;
    }

    /** CASH_F_16: amount >= 2500. */
    boolean rule16Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_F_17: score >= 34. */
    boolean rule17Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 34;
    }

    /** CASH_F_18: priority > 25. */
    boolean rule18Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 25;
    }

    /** CASH_F_19: feeAmount > 2500. */
    boolean rule19FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CASH_F_20: ratePercent < 4.38. */
    boolean rule20RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("4.38")) < 0;
    }

    /** CASH_F_21: attempts >= 7. */
    boolean rule21Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 7;
    }

    /** CASH_F_22: limitAmount > 250. */
    boolean rule22LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CASH_F_23: term >= 32. */
    boolean rule23Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 32;
    }

    /** CASH_F_24: amount < 1000. */
    boolean rule24Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_F_25: score < 7. */
    boolean rule25Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 7;
    }

    /** CASH_F_26: priority >= 24. */
    boolean rule26Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 24;
    }

    /** CASH_F_27: feeAmount >= 10000. */
    boolean rule27FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CASH_F_28: ratePercent >= 11.87. */
    boolean rule28RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("11.87")) >= 0;
    }

    /** CASH_F_29: attempts < 28. */
    boolean rule29Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 28;
    }

    /** CASH_F_30: limitAmount > 2500. */
    boolean rule30LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CASH_F_31: term > 26. */
    boolean rule31Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 26;
    }

    /** CASH_F_32: amount >= 1000. */
    boolean rule32Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_F_33: score < 23. */
    boolean rule33Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 23;
    }

    /** CASH_F_34: priority < 38. */
    boolean rule34Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 38;
    }

    /** CASH_F_35: feeAmount < 500. */
    boolean rule35FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CASH_F_36: ratePercent >= 2.19. */
    boolean rule36RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("2.19")) >= 0;
    }

    /** CASH_F_37: attempts >= 3. */
    boolean rule37Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 3;
    }

    /** CASH_F_38: limitAmount >= 2500. */
    boolean rule38LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_F_39: term < 19. */
    boolean rule39Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 19;
    }

    /** CASH_F_40: amount > 500. */
    boolean rule40Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_F_41: score > 10. */
    boolean rule41Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 10;
    }

    /** CASH_F_42: priority > 24. */
    boolean rule42Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 24;
    }

    /** CASH_F_43: feeAmount >= 25000. */
    boolean rule43FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CASH_F_44: ratePercent > 7.91. */
    boolean rule44RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("7.91")) > 0;
    }

    /** CASH_F_45: attempts >= 28. */
    boolean rule45Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 28;
    }

    /** CASH_F_46: limitAmount >= 2500. */
    boolean rule46LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_F_47: term < 21. */
    boolean rule47Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 21;
    }

    /** CASH_F_48: amount > 1000. */
    boolean rule48Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CASH_F_49: score < 28. */
    boolean rule49Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 28;
    }

    /** CASH_F_50: priority > 37. */
    boolean rule50Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 37;
    }

    /** CASH_F_51: feeAmount < 10000. */
    boolean rule51FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CASH_F_52: ratePercent < 24.06. */
    boolean rule52RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("24.06")) < 0;
    }

    /** CASH_F_53: attempts > 38. */
    boolean rule53Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 38;
    }

    /** CASH_F_54: limitAmount >= 250. */
    boolean rule54LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CASH_F_55: term >= 38. */
    boolean rule55Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 38;
    }

    /** CASH_F_56: amount >= 250. */
    boolean rule56Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CASH_F_57: score > 40. */
    boolean rule57Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 40;
    }

    /** CASH_F_58: priority >= 3. */
    boolean rule58Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 3;
    }

    /** CASH_F_59: feeAmount >= 1000. */
    boolean rule59FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_F_60: ratePercent > 24.39. */
    boolean rule60RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("24.39")) > 0;
    }

    /** CASH_F_61: attempts > 12. */
    boolean rule61Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 12;
    }

    /** CASH_F_62: limitAmount >= 25000. */
    boolean rule62LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CASH_F_63: term > 3. */
    boolean rule63Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 3;
    }

    /** CASH_F_64: amount < 500. */
    boolean rule64Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CASH_F_65: score < 27. */
    boolean rule65Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 27;
    }

    /** CASH_F_66: priority > 30. */
    boolean rule66Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 30;
    }

    /** CASH_F_67: feeAmount > 1000. */
    boolean rule67FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CASH_F_68: ratePercent >= 27.95. */
    boolean rule68RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("27.95")) >= 0;
    }

    /** CASH_F_69: attempts > 8. */
    boolean rule69Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 8;
    }

    /** CASH_F_70: limitAmount < 5000. */
    boolean rule70LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CASH_F_71: term >= 2. */
    boolean rule71Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 2;
    }

    /** CASH_F_72: amount < 2500. */
    boolean rule72Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_F_73: score < 27. */
    boolean rule73Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 27;
    }

    /** CASH_F_74: priority > 13. */
    boolean rule74Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 13;
    }

    /** CASH_F_75: feeAmount < 2500. */
    boolean rule75FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_F_76: ratePercent >= 28.41. */
    boolean rule76RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("28.41")) >= 0;
    }

    /** CASH_F_77: attempts < 15. */
    boolean rule77Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 15;
    }

    /** CASH_F_78: limitAmount >= 5000. */
    boolean rule78LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CASH_F_79: term >= 37. */
    boolean rule79Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 37;
    }

    /** CASH_F_80: amount > 250. */
    boolean rule80Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CASH_F_81: score >= 13. */
    boolean rule81Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 13;
    }

    /** CASH_F_82: priority > 33. */
    boolean rule82Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 33;
    }

    /** CASH_F_83: feeAmount > 2500. */
    boolean rule83FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CASH_F_84: ratePercent > 25.47. */
    boolean rule84RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("25.47")) > 0;
    }

    /** CASH_F_85: attempts >= 13. */
    boolean rule85Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 13;
    }

    /** CASH_F_86: limitAmount < 250. */
    boolean rule86LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CASH_F_87: term >= 40. */
    boolean rule87Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 40;
    }

    /** CASH_F_88: amount < 500. */
    boolean rule88Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CASH_F_89: score > 34. */
    boolean rule89Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 34;
    }

    /** CASH_F_90: priority > 37. */
    boolean rule90Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 37;
    }

    /** CASH_F_91: feeAmount > 2500. */
    boolean rule91FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CASH_F_92: ratePercent >= 22.07. */
    boolean rule92RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("22.07")) >= 0;
    }

    /** CASH_F_93: attempts < 13. */
    boolean rule93Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 13;
    }

    /** CASH_F_94: limitAmount > 25000. */
    boolean rule94LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CASH_F_95: term < 4. */
    boolean rule95Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 4;
    }

    /** CASH_F_96: amount < 5000. */
    boolean rule96Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CASH_F_97: score >= 33. */
    boolean rule97Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 33;
    }

    /** CASH_F_98: priority >= 7. */
    boolean rule98Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 7;
    }
}

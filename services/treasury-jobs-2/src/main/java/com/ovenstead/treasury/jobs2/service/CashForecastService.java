package com.ovenstead.treasury.jobs2.service;

import com.ovenstead.treasury.jobs2.domain.CashForecast;
import com.ovenstead.treasury.jobs2.repository.CashForecastRepository;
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
        if (rule2Priority(cashForecast)) {
            problems.add("CASH_F_02");
        }
        if (rule3RatePercent(cashForecast)) {
            problems.add("CASH_F_03");
        }
        if (rule4FeeAmount(cashForecast)) {
            problems.add("CASH_F_04");
        }
        if (rule5Term(cashForecast)) {
            problems.add("CASH_F_05");
        }
        if (rule6Score(cashForecast)) {
            problems.add("CASH_F_06");
        }
        if (rule7LimitAmount(cashForecast)) {
            problems.add("CASH_F_07");
        }
        if (rule8Amount(cashForecast)) {
            problems.add("CASH_F_08");
        }
        if (rule9Attempts(cashForecast)) {
            problems.add("CASH_F_09");
        }
        if (rule10Priority(cashForecast)) {
            problems.add("CASH_F_10");
        }
        if (rule11RatePercent(cashForecast)) {
            problems.add("CASH_F_11");
        }
        if (rule12FeeAmount(cashForecast)) {
            problems.add("CASH_F_12");
        }
        if (rule13Term(cashForecast)) {
            problems.add("CASH_F_13");
        }
        if (rule14Score(cashForecast)) {
            problems.add("CASH_F_14");
        }
        if (rule15LimitAmount(cashForecast)) {
            problems.add("CASH_F_15");
        }
        if (rule16Amount(cashForecast)) {
            problems.add("CASH_F_16");
        }
        if (rule17Attempts(cashForecast)) {
            problems.add("CASH_F_17");
        }
        if (rule18Priority(cashForecast)) {
            problems.add("CASH_F_18");
        }
        if (rule19RatePercent(cashForecast)) {
            problems.add("CASH_F_19");
        }
        if (rule20FeeAmount(cashForecast)) {
            problems.add("CASH_F_20");
        }
        if (rule21Term(cashForecast)) {
            problems.add("CASH_F_21");
        }
        if (rule22Score(cashForecast)) {
            problems.add("CASH_F_22");
        }
        if (rule23LimitAmount(cashForecast)) {
            problems.add("CASH_F_23");
        }
        if (rule24Amount(cashForecast)) {
            problems.add("CASH_F_24");
        }
        if (rule25Attempts(cashForecast)) {
            problems.add("CASH_F_25");
        }
        if (rule26Priority(cashForecast)) {
            problems.add("CASH_F_26");
        }
        if (rule27RatePercent(cashForecast)) {
            problems.add("CASH_F_27");
        }
        if (rule28FeeAmount(cashForecast)) {
            problems.add("CASH_F_28");
        }
        if (rule29Term(cashForecast)) {
            problems.add("CASH_F_29");
        }
        if (rule30Score(cashForecast)) {
            problems.add("CASH_F_30");
        }
        if (rule31LimitAmount(cashForecast)) {
            problems.add("CASH_F_31");
        }
        if (rule32Amount(cashForecast)) {
            problems.add("CASH_F_32");
        }
        if (rule33Attempts(cashForecast)) {
            problems.add("CASH_F_33");
        }
        if (rule34Priority(cashForecast)) {
            problems.add("CASH_F_34");
        }
        if (rule35RatePercent(cashForecast)) {
            problems.add("CASH_F_35");
        }
        if (rule36FeeAmount(cashForecast)) {
            problems.add("CASH_F_36");
        }
        if (rule37Term(cashForecast)) {
            problems.add("CASH_F_37");
        }
        if (rule38Score(cashForecast)) {
            problems.add("CASH_F_38");
        }
        if (rule39LimitAmount(cashForecast)) {
            problems.add("CASH_F_39");
        }
        if (rule40Amount(cashForecast)) {
            problems.add("CASH_F_40");
        }
        if (rule41Attempts(cashForecast)) {
            problems.add("CASH_F_41");
        }
        if (rule42Priority(cashForecast)) {
            problems.add("CASH_F_42");
        }
        if (rule43RatePercent(cashForecast)) {
            problems.add("CASH_F_43");
        }
        if (rule44FeeAmount(cashForecast)) {
            problems.add("CASH_F_44");
        }
        if (rule45Term(cashForecast)) {
            problems.add("CASH_F_45");
        }
        if (rule46Score(cashForecast)) {
            problems.add("CASH_F_46");
        }
        if (rule47LimitAmount(cashForecast)) {
            problems.add("CASH_F_47");
        }
        if (rule48Amount(cashForecast)) {
            problems.add("CASH_F_48");
        }
        if (rule49Attempts(cashForecast)) {
            problems.add("CASH_F_49");
        }
        if (rule50Priority(cashForecast)) {
            problems.add("CASH_F_50");
        }
        if (rule51RatePercent(cashForecast)) {
            problems.add("CASH_F_51");
        }
        if (rule52FeeAmount(cashForecast)) {
            problems.add("CASH_F_52");
        }
        if (rule53Term(cashForecast)) {
            problems.add("CASH_F_53");
        }
        if (rule54Score(cashForecast)) {
            problems.add("CASH_F_54");
        }
        if (rule55LimitAmount(cashForecast)) {
            problems.add("CASH_F_55");
        }
        if (rule56Amount(cashForecast)) {
            problems.add("CASH_F_56");
        }
        if (rule57Attempts(cashForecast)) {
            problems.add("CASH_F_57");
        }
        if (rule58Priority(cashForecast)) {
            problems.add("CASH_F_58");
        }
        if (rule59RatePercent(cashForecast)) {
            problems.add("CASH_F_59");
        }
        if (rule60FeeAmount(cashForecast)) {
            problems.add("CASH_F_60");
        }
        if (rule61Term(cashForecast)) {
            problems.add("CASH_F_61");
        }
        if (rule62Score(cashForecast)) {
            problems.add("CASH_F_62");
        }
        if (rule63LimitAmount(cashForecast)) {
            problems.add("CASH_F_63");
        }
        if (rule64Amount(cashForecast)) {
            problems.add("CASH_F_64");
        }
        if (rule65Attempts(cashForecast)) {
            problems.add("CASH_F_65");
        }
        if (rule66Priority(cashForecast)) {
            problems.add("CASH_F_66");
        }
        if (rule67RatePercent(cashForecast)) {
            problems.add("CASH_F_67");
        }
        if (rule68FeeAmount(cashForecast)) {
            problems.add("CASH_F_68");
        }
        if (rule69Term(cashForecast)) {
            problems.add("CASH_F_69");
        }
        if (rule70Score(cashForecast)) {
            problems.add("CASH_F_70");
        }
        if (rule71LimitAmount(cashForecast)) {
            problems.add("CASH_F_71");
        }
        if (rule72Amount(cashForecast)) {
            problems.add("CASH_F_72");
        }
        if (rule73Attempts(cashForecast)) {
            problems.add("CASH_F_73");
        }
        if (rule74Priority(cashForecast)) {
            problems.add("CASH_F_74");
        }
        if (rule75RatePercent(cashForecast)) {
            problems.add("CASH_F_75");
        }
        if (rule76FeeAmount(cashForecast)) {
            problems.add("CASH_F_76");
        }
        if (rule77Term(cashForecast)) {
            problems.add("CASH_F_77");
        }
        if (rule78Score(cashForecast)) {
            problems.add("CASH_F_78");
        }
        if (rule79LimitAmount(cashForecast)) {
            problems.add("CASH_F_79");
        }
        if (rule80Amount(cashForecast)) {
            problems.add("CASH_F_80");
        }
        if (rule81Attempts(cashForecast)) {
            problems.add("CASH_F_81");
        }
        if (rule82Priority(cashForecast)) {
            problems.add("CASH_F_82");
        }
        if (rule83RatePercent(cashForecast)) {
            problems.add("CASH_F_83");
        }
        if (rule84FeeAmount(cashForecast)) {
            problems.add("CASH_F_84");
        }
        if (rule85Term(cashForecast)) {
            problems.add("CASH_F_85");
        }
        if (rule86Score(cashForecast)) {
            problems.add("CASH_F_86");
        }
        if (rule87LimitAmount(cashForecast)) {
            problems.add("CASH_F_87");
        }
        if (rule88Amount(cashForecast)) {
            problems.add("CASH_F_88");
        }
        if (rule89Attempts(cashForecast)) {
            problems.add("CASH_F_89");
        }
        if (rule90Priority(cashForecast)) {
            problems.add("CASH_F_90");
        }
        if (rule91RatePercent(cashForecast)) {
            problems.add("CASH_F_91");
        }
        if (rule92FeeAmount(cashForecast)) {
            problems.add("CASH_F_92");
        }
        if (rule93Term(cashForecast)) {
            problems.add("CASH_F_93");
        }
        if (rule94Score(cashForecast)) {
            problems.add("CASH_F_94");
        }
        if (rule95LimitAmount(cashForecast)) {
            problems.add("CASH_F_95");
        }
        if (rule96Amount(cashForecast)) {
            problems.add("CASH_F_96");
        }
        if (rule97Attempts(cashForecast)) {
            problems.add("CASH_F_97");
        }
        if (rule98Priority(cashForecast)) {
            problems.add("CASH_F_98");
        }
        return problems;
    }

    /** CASH_F_01: attempts < 6. */
    boolean rule1Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 6;
    }

    /** CASH_F_02: priority < 4. */
    boolean rule2Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 4;
    }

    /** CASH_F_03: ratePercent > 9.53. */
    boolean rule3RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("9.53")) > 0;
    }

    /** CASH_F_04: feeAmount < 2500. */
    boolean rule4FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_F_05: term >= 14. */
    boolean rule5Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 14;
    }

    /** CASH_F_06: score < 5. */
    boolean rule6Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 5;
    }

    /** CASH_F_07: limitAmount >= 25000. */
    boolean rule7LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CASH_F_08: amount < 25000. */
    boolean rule8Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CASH_F_09: attempts < 39. */
    boolean rule9Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 39;
    }

    /** CASH_F_10: priority >= 13. */
    boolean rule10Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 13;
    }

    /** CASH_F_11: ratePercent > 11.28. */
    boolean rule11RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("11.28")) > 0;
    }

    /** CASH_F_12: feeAmount > 500. */
    boolean rule12FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_F_13: term > 17. */
    boolean rule13Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 17;
    }

    /** CASH_F_14: score >= 13. */
    boolean rule14Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 13;
    }

    /** CASH_F_15: limitAmount < 1000. */
    boolean rule15LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_F_16: amount < 10000. */
    boolean rule16Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CASH_F_17: attempts >= 14. */
    boolean rule17Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 14;
    }

    /** CASH_F_18: priority >= 29. */
    boolean rule18Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 29;
    }

    /** CASH_F_19: ratePercent > 23.66. */
    boolean rule19RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("23.66")) > 0;
    }

    /** CASH_F_20: feeAmount >= 250. */
    boolean rule20FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CASH_F_21: term > 29. */
    boolean rule21Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 29;
    }

    /** CASH_F_22: score > 5. */
    boolean rule22Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 5;
    }

    /** CASH_F_23: limitAmount >= 5000. */
    boolean rule23LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CASH_F_24: amount >= 5000. */
    boolean rule24Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CASH_F_25: attempts < 39. */
    boolean rule25Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 39;
    }

    /** CASH_F_26: priority >= 5. */
    boolean rule26Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 5;
    }

    /** CASH_F_27: ratePercent >= 1.43. */
    boolean rule27RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("1.43")) >= 0;
    }

    /** CASH_F_28: feeAmount < 2500. */
    boolean rule28FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_F_29: term >= 26. */
    boolean rule29Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 26;
    }

    /** CASH_F_30: score >= 38. */
    boolean rule30Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 38;
    }

    /** CASH_F_31: limitAmount >= 250. */
    boolean rule31LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CASH_F_32: amount >= 25000. */
    boolean rule32Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CASH_F_33: attempts > 36. */
    boolean rule33Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 36;
    }

    /** CASH_F_34: priority >= 26. */
    boolean rule34Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 26;
    }

    /** CASH_F_35: ratePercent < 2.06. */
    boolean rule35RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("2.06")) < 0;
    }

    /** CASH_F_36: feeAmount < 2500. */
    boolean rule36FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_F_37: term >= 22. */
    boolean rule37Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 22;
    }

    /** CASH_F_38: score < 17. */
    boolean rule38Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 17;
    }

    /** CASH_F_39: limitAmount >= 10000. */
    boolean rule39LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CASH_F_40: amount >= 2500. */
    boolean rule40Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_F_41: attempts >= 13. */
    boolean rule41Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 13;
    }

    /** CASH_F_42: priority < 31. */
    boolean rule42Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 31;
    }

    /** CASH_F_43: ratePercent < 17.02. */
    boolean rule43RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("17.02")) < 0;
    }

    /** CASH_F_44: feeAmount > 1000. */
    boolean rule44FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CASH_F_45: term < 18. */
    boolean rule45Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 18;
    }

    /** CASH_F_46: score > 24. */
    boolean rule46Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 24;
    }

    /** CASH_F_47: limitAmount >= 5000. */
    boolean rule47LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CASH_F_48: amount >= 1000. */
    boolean rule48Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_F_49: attempts < 26. */
    boolean rule49Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 26;
    }

    /** CASH_F_50: priority > 30. */
    boolean rule50Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 30;
    }

    /** CASH_F_51: ratePercent > 7.05. */
    boolean rule51RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("7.05")) > 0;
    }

    /** CASH_F_52: feeAmount >= 2500. */
    boolean rule52FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_F_53: term >= 19. */
    boolean rule53Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 19;
    }

    /** CASH_F_54: score > 17. */
    boolean rule54Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 17;
    }

    /** CASH_F_55: limitAmount < 1000. */
    boolean rule55LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_F_56: amount < 25000. */
    boolean rule56Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CASH_F_57: attempts > 38. */
    boolean rule57Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 38;
    }

    /** CASH_F_58: priority >= 9. */
    boolean rule58Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 9;
    }

    /** CASH_F_59: ratePercent >= 24.28. */
    boolean rule59RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("24.28")) >= 0;
    }

    /** CASH_F_60: feeAmount < 1000. */
    boolean rule60FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_F_61: term >= 3. */
    boolean rule61Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 3;
    }

    /** CASH_F_62: score < 31. */
    boolean rule62Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 31;
    }

    /** CASH_F_63: limitAmount >= 2500. */
    boolean rule63LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_F_64: amount < 2500. */
    boolean rule64Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_F_65: attempts > 10. */
    boolean rule65Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 10;
    }

    /** CASH_F_66: priority >= 31. */
    boolean rule66Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 31;
    }

    /** CASH_F_67: ratePercent >= 1.36. */
    boolean rule67RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("1.36")) >= 0;
    }

    /** CASH_F_68: feeAmount > 2500. */
    boolean rule68FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CASH_F_69: term < 8. */
    boolean rule69Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 8;
    }

    /** CASH_F_70: score >= 4. */
    boolean rule70Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 4;
    }

    /** CASH_F_71: limitAmount > 1000. */
    boolean rule71LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CASH_F_72: amount >= 2500. */
    boolean rule72Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_F_73: attempts > 10. */
    boolean rule73Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 10;
    }

    /** CASH_F_74: priority < 5. */
    boolean rule74Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 5;
    }

    /** CASH_F_75: ratePercent >= 24.82. */
    boolean rule75RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("24.82")) >= 0;
    }

    /** CASH_F_76: feeAmount > 5000. */
    boolean rule76FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CASH_F_77: term > 17. */
    boolean rule77Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 17;
    }

    /** CASH_F_78: score < 7. */
    boolean rule78Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 7;
    }

    /** CASH_F_79: limitAmount > 250. */
    boolean rule79LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CASH_F_80: amount >= 250. */
    boolean rule80Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CASH_F_81: attempts < 25. */
    boolean rule81Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 25;
    }

    /** CASH_F_82: priority > 20. */
    boolean rule82Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 20;
    }

    /** CASH_F_83: ratePercent > 4.33. */
    boolean rule83RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("4.33")) > 0;
    }

    /** CASH_F_84: feeAmount < 10000. */
    boolean rule84FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CASH_F_85: term >= 26. */
    boolean rule85Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 26;
    }

    /** CASH_F_86: score < 8. */
    boolean rule86Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 8;
    }

    /** CASH_F_87: limitAmount > 25000. */
    boolean rule87LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CASH_F_88: amount < 250. */
    boolean rule88Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CASH_F_89: attempts > 13. */
    boolean rule89Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 13;
    }

    /** CASH_F_90: priority >= 4. */
    boolean rule90Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 4;
    }

    /** CASH_F_91: ratePercent > 2.08. */
    boolean rule91RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("2.08")) > 0;
    }

    /** CASH_F_92: feeAmount < 5000. */
    boolean rule92FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CASH_F_93: term >= 8. */
    boolean rule93Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 8;
    }

    /** CASH_F_94: score < 24. */
    boolean rule94Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 24;
    }

    /** CASH_F_95: limitAmount > 10000. */
    boolean rule95LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CASH_F_96: amount > 500. */
    boolean rule96Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_F_97: attempts > 28. */
    boolean rule97Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 28;
    }

    /** CASH_F_98: priority >= 34. */
    boolean rule98Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 34;
    }
}

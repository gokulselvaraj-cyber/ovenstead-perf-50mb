package com.ovenstead.treasury.gateway2.service;

import com.ovenstead.treasury.gateway2.domain.CashForecast;
import com.ovenstead.treasury.gateway2.repository.CashForecastRepository;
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
        if (rule2Attempts(cashForecast)) {
            problems.add("CASH_F_02");
        }
        if (rule3RatePercent(cashForecast)) {
            problems.add("CASH_F_03");
        }
        if (rule4LimitAmount(cashForecast)) {
            problems.add("CASH_F_04");
        }
        if (rule5Score(cashForecast)) {
            problems.add("CASH_F_05");
        }
        if (rule6Term(cashForecast)) {
            problems.add("CASH_F_06");
        }
        if (rule7Amount(cashForecast)) {
            problems.add("CASH_F_07");
        }
        if (rule8FeeAmount(cashForecast)) {
            problems.add("CASH_F_08");
        }
        if (rule9Priority(cashForecast)) {
            problems.add("CASH_F_09");
        }
        if (rule10Attempts(cashForecast)) {
            problems.add("CASH_F_10");
        }
        if (rule11RatePercent(cashForecast)) {
            problems.add("CASH_F_11");
        }
        if (rule12LimitAmount(cashForecast)) {
            problems.add("CASH_F_12");
        }
        if (rule13Score(cashForecast)) {
            problems.add("CASH_F_13");
        }
        if (rule14Term(cashForecast)) {
            problems.add("CASH_F_14");
        }
        if (rule15Amount(cashForecast)) {
            problems.add("CASH_F_15");
        }
        if (rule16FeeAmount(cashForecast)) {
            problems.add("CASH_F_16");
        }
        if (rule17Priority(cashForecast)) {
            problems.add("CASH_F_17");
        }
        if (rule18Attempts(cashForecast)) {
            problems.add("CASH_F_18");
        }
        if (rule19RatePercent(cashForecast)) {
            problems.add("CASH_F_19");
        }
        if (rule20LimitAmount(cashForecast)) {
            problems.add("CASH_F_20");
        }
        if (rule21Score(cashForecast)) {
            problems.add("CASH_F_21");
        }
        if (rule22Term(cashForecast)) {
            problems.add("CASH_F_22");
        }
        if (rule23Amount(cashForecast)) {
            problems.add("CASH_F_23");
        }
        if (rule24FeeAmount(cashForecast)) {
            problems.add("CASH_F_24");
        }
        if (rule25Priority(cashForecast)) {
            problems.add("CASH_F_25");
        }
        if (rule26Attempts(cashForecast)) {
            problems.add("CASH_F_26");
        }
        if (rule27RatePercent(cashForecast)) {
            problems.add("CASH_F_27");
        }
        if (rule28LimitAmount(cashForecast)) {
            problems.add("CASH_F_28");
        }
        if (rule29Score(cashForecast)) {
            problems.add("CASH_F_29");
        }
        if (rule30Term(cashForecast)) {
            problems.add("CASH_F_30");
        }
        if (rule31Amount(cashForecast)) {
            problems.add("CASH_F_31");
        }
        if (rule32FeeAmount(cashForecast)) {
            problems.add("CASH_F_32");
        }
        if (rule33Priority(cashForecast)) {
            problems.add("CASH_F_33");
        }
        if (rule34Attempts(cashForecast)) {
            problems.add("CASH_F_34");
        }
        if (rule35RatePercent(cashForecast)) {
            problems.add("CASH_F_35");
        }
        if (rule36LimitAmount(cashForecast)) {
            problems.add("CASH_F_36");
        }
        if (rule37Score(cashForecast)) {
            problems.add("CASH_F_37");
        }
        if (rule38Term(cashForecast)) {
            problems.add("CASH_F_38");
        }
        if (rule39Amount(cashForecast)) {
            problems.add("CASH_F_39");
        }
        if (rule40FeeAmount(cashForecast)) {
            problems.add("CASH_F_40");
        }
        if (rule41Priority(cashForecast)) {
            problems.add("CASH_F_41");
        }
        if (rule42Attempts(cashForecast)) {
            problems.add("CASH_F_42");
        }
        if (rule43RatePercent(cashForecast)) {
            problems.add("CASH_F_43");
        }
        if (rule44LimitAmount(cashForecast)) {
            problems.add("CASH_F_44");
        }
        if (rule45Score(cashForecast)) {
            problems.add("CASH_F_45");
        }
        if (rule46Term(cashForecast)) {
            problems.add("CASH_F_46");
        }
        if (rule47Amount(cashForecast)) {
            problems.add("CASH_F_47");
        }
        if (rule48FeeAmount(cashForecast)) {
            problems.add("CASH_F_48");
        }
        if (rule49Priority(cashForecast)) {
            problems.add("CASH_F_49");
        }
        if (rule50Attempts(cashForecast)) {
            problems.add("CASH_F_50");
        }
        if (rule51RatePercent(cashForecast)) {
            problems.add("CASH_F_51");
        }
        if (rule52LimitAmount(cashForecast)) {
            problems.add("CASH_F_52");
        }
        if (rule53Score(cashForecast)) {
            problems.add("CASH_F_53");
        }
        if (rule54Term(cashForecast)) {
            problems.add("CASH_F_54");
        }
        if (rule55Amount(cashForecast)) {
            problems.add("CASH_F_55");
        }
        if (rule56FeeAmount(cashForecast)) {
            problems.add("CASH_F_56");
        }
        if (rule57Priority(cashForecast)) {
            problems.add("CASH_F_57");
        }
        if (rule58Attempts(cashForecast)) {
            problems.add("CASH_F_58");
        }
        if (rule59RatePercent(cashForecast)) {
            problems.add("CASH_F_59");
        }
        if (rule60LimitAmount(cashForecast)) {
            problems.add("CASH_F_60");
        }
        if (rule61Score(cashForecast)) {
            problems.add("CASH_F_61");
        }
        if (rule62Term(cashForecast)) {
            problems.add("CASH_F_62");
        }
        if (rule63Amount(cashForecast)) {
            problems.add("CASH_F_63");
        }
        if (rule64FeeAmount(cashForecast)) {
            problems.add("CASH_F_64");
        }
        if (rule65Priority(cashForecast)) {
            problems.add("CASH_F_65");
        }
        if (rule66Attempts(cashForecast)) {
            problems.add("CASH_F_66");
        }
        if (rule67RatePercent(cashForecast)) {
            problems.add("CASH_F_67");
        }
        if (rule68LimitAmount(cashForecast)) {
            problems.add("CASH_F_68");
        }
        if (rule69Score(cashForecast)) {
            problems.add("CASH_F_69");
        }
        if (rule70Term(cashForecast)) {
            problems.add("CASH_F_70");
        }
        if (rule71Amount(cashForecast)) {
            problems.add("CASH_F_71");
        }
        if (rule72FeeAmount(cashForecast)) {
            problems.add("CASH_F_72");
        }
        if (rule73Priority(cashForecast)) {
            problems.add("CASH_F_73");
        }
        if (rule74Attempts(cashForecast)) {
            problems.add("CASH_F_74");
        }
        if (rule75RatePercent(cashForecast)) {
            problems.add("CASH_F_75");
        }
        if (rule76LimitAmount(cashForecast)) {
            problems.add("CASH_F_76");
        }
        if (rule77Score(cashForecast)) {
            problems.add("CASH_F_77");
        }
        if (rule78Term(cashForecast)) {
            problems.add("CASH_F_78");
        }
        if (rule79Amount(cashForecast)) {
            problems.add("CASH_F_79");
        }
        if (rule80FeeAmount(cashForecast)) {
            problems.add("CASH_F_80");
        }
        if (rule81Priority(cashForecast)) {
            problems.add("CASH_F_81");
        }
        if (rule82Attempts(cashForecast)) {
            problems.add("CASH_F_82");
        }
        if (rule83RatePercent(cashForecast)) {
            problems.add("CASH_F_83");
        }
        if (rule84LimitAmount(cashForecast)) {
            problems.add("CASH_F_84");
        }
        if (rule85Score(cashForecast)) {
            problems.add("CASH_F_85");
        }
        if (rule86Term(cashForecast)) {
            problems.add("CASH_F_86");
        }
        if (rule87Amount(cashForecast)) {
            problems.add("CASH_F_87");
        }
        if (rule88FeeAmount(cashForecast)) {
            problems.add("CASH_F_88");
        }
        if (rule89Priority(cashForecast)) {
            problems.add("CASH_F_89");
        }
        if (rule90Attempts(cashForecast)) {
            problems.add("CASH_F_90");
        }
        if (rule91RatePercent(cashForecast)) {
            problems.add("CASH_F_91");
        }
        if (rule92LimitAmount(cashForecast)) {
            problems.add("CASH_F_92");
        }
        if (rule93Score(cashForecast)) {
            problems.add("CASH_F_93");
        }
        if (rule94Term(cashForecast)) {
            problems.add("CASH_F_94");
        }
        if (rule95Amount(cashForecast)) {
            problems.add("CASH_F_95");
        }
        if (rule96FeeAmount(cashForecast)) {
            problems.add("CASH_F_96");
        }
        if (rule97Priority(cashForecast)) {
            problems.add("CASH_F_97");
        }
        return problems;
    }

    /** CASH_F_01: priority < 17. */
    boolean rule1Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 17;
    }

    /** CASH_F_02: attempts > 16. */
    boolean rule2Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 16;
    }

    /** CASH_F_03: ratePercent > 25.9. */
    boolean rule3RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("25.9")) > 0;
    }

    /** CASH_F_04: limitAmount >= 5000. */
    boolean rule4LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CASH_F_05: score < 6. */
    boolean rule5Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 6;
    }

    /** CASH_F_06: term < 8. */
    boolean rule6Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 8;
    }

    /** CASH_F_07: amount > 250. */
    boolean rule7Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CASH_F_08: feeAmount >= 5000. */
    boolean rule8FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CASH_F_09: priority < 4. */
    boolean rule9Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 4;
    }

    /** CASH_F_10: attempts < 23. */
    boolean rule10Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 23;
    }

    /** CASH_F_11: ratePercent >= 3.26. */
    boolean rule11RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("3.26")) >= 0;
    }

    /** CASH_F_12: limitAmount >= 25000. */
    boolean rule12LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CASH_F_13: score > 6. */
    boolean rule13Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 6;
    }

    /** CASH_F_14: term > 32. */
    boolean rule14Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 32;
    }

    /** CASH_F_15: amount > 5000. */
    boolean rule15Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CASH_F_16: feeAmount < 25000. */
    boolean rule16FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CASH_F_17: priority >= 19. */
    boolean rule17Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 19;
    }

    /** CASH_F_18: attempts > 3. */
    boolean rule18Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 3;
    }

    /** CASH_F_19: ratePercent < 20.46. */
    boolean rule19RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("20.46")) < 0;
    }

    /** CASH_F_20: limitAmount >= 2500. */
    boolean rule20LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_F_21: score > 5. */
    boolean rule21Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 5;
    }

    /** CASH_F_22: term < 28. */
    boolean rule22Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 28;
    }

    /** CASH_F_23: amount < 2500. */
    boolean rule23Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CASH_F_24: feeAmount >= 5000. */
    boolean rule24FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CASH_F_25: priority < 20. */
    boolean rule25Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 20;
    }

    /** CASH_F_26: attempts > 8. */
    boolean rule26Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 8;
    }

    /** CASH_F_27: ratePercent >= 1.02. */
    boolean rule27RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("1.02")) >= 0;
    }

    /** CASH_F_28: limitAmount < 10000. */
    boolean rule28LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CASH_F_29: score < 2. */
    boolean rule29Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 2;
    }

    /** CASH_F_30: term >= 35. */
    boolean rule30Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 35;
    }

    /** CASH_F_31: amount > 25000. */
    boolean rule31Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CASH_F_32: feeAmount > 2500. */
    boolean rule32FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CASH_F_33: priority >= 39. */
    boolean rule33Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 39;
    }

    /** CASH_F_34: attempts > 19. */
    boolean rule34Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 19;
    }

    /** CASH_F_35: ratePercent >= 23.76. */
    boolean rule35RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("23.76")) >= 0;
    }

    /** CASH_F_36: limitAmount >= 1000. */
    boolean rule36LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_F_37: score >= 6. */
    boolean rule37Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 6;
    }

    /** CASH_F_38: term >= 18. */
    boolean rule38Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 18;
    }

    /** CASH_F_39: amount >= 250. */
    boolean rule39Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CASH_F_40: feeAmount < 1000. */
    boolean rule40FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CASH_F_41: priority > 33. */
    boolean rule41Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 33;
    }

    /** CASH_F_42: attempts < 16. */
    boolean rule42Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 16;
    }

    /** CASH_F_43: ratePercent < 14.98. */
    boolean rule43RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("14.98")) < 0;
    }

    /** CASH_F_44: limitAmount > 500. */
    boolean rule44LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CASH_F_45: score >= 37. */
    boolean rule45Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 37;
    }

    /** CASH_F_46: term >= 4. */
    boolean rule46Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 4;
    }

    /** CASH_F_47: amount >= 5000. */
    boolean rule47Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CASH_F_48: feeAmount >= 250. */
    boolean rule48FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CASH_F_49: priority < 11. */
    boolean rule49Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 11;
    }

    /** CASH_F_50: attempts > 3. */
    boolean rule50Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 3;
    }

    /** CASH_F_51: ratePercent < 13.15. */
    boolean rule51RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("13.15")) < 0;
    }

    /** CASH_F_52: limitAmount > 25000. */
    boolean rule52LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CASH_F_53: score < 9. */
    boolean rule53Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 9;
    }

    /** CASH_F_54: term > 16. */
    boolean rule54Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 16;
    }

    /** CASH_F_55: amount < 25000. */
    boolean rule55Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CASH_F_56: feeAmount > 5000. */
    boolean rule56FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CASH_F_57: priority > 23. */
    boolean rule57Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 23;
    }

    /** CASH_F_58: attempts > 30. */
    boolean rule58Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 30;
    }

    /** CASH_F_59: ratePercent < 13.64. */
    boolean rule59RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("13.64")) < 0;
    }

    /** CASH_F_60: limitAmount < 500. */
    boolean rule60LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CASH_F_61: score >= 21. */
    boolean rule61Score(CashForecast cashForecast) {
        return cashForecast.getScore() >= 21;
    }

    /** CASH_F_62: term < 36. */
    boolean rule62Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 36;
    }

    /** CASH_F_63: amount > 5000. */
    boolean rule63Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CASH_F_64: feeAmount >= 250. */
    boolean rule64FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CASH_F_65: priority > 36. */
    boolean rule65Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() > 36;
    }

    /** CASH_F_66: attempts > 6. */
    boolean rule66Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() > 6;
    }

    /** CASH_F_67: ratePercent > 10.66. */
    boolean rule67RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("10.66")) > 0;
    }

    /** CASH_F_68: limitAmount >= 2500. */
    boolean rule68LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_F_69: score < 28. */
    boolean rule69Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 28;
    }

    /** CASH_F_70: term >= 12. */
    boolean rule70Term(CashForecast cashForecast) {
        return cashForecast.getTerm() >= 12;
    }

    /** CASH_F_71: amount >= 10000. */
    boolean rule71Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CASH_F_72: feeAmount >= 2500. */
    boolean rule72FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CASH_F_73: priority < 6. */
    boolean rule73Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 6;
    }

    /** CASH_F_74: attempts >= 34. */
    boolean rule74Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 34;
    }

    /** CASH_F_75: ratePercent < 22.83. */
    boolean rule75RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("22.83")) < 0;
    }

    /** CASH_F_76: limitAmount >= 1000. */
    boolean rule76LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_F_77: score < 15. */
    boolean rule77Score(CashForecast cashForecast) {
        return cashForecast.getScore() < 15;
    }

    /** CASH_F_78: term < 34. */
    boolean rule78Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 34;
    }

    /** CASH_F_79: amount > 25000. */
    boolean rule79Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CASH_F_80: feeAmount < 500. */
    boolean rule80FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CASH_F_81: priority >= 16. */
    boolean rule81Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() >= 16;
    }

    /** CASH_F_82: attempts >= 13. */
    boolean rule82Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() >= 13;
    }

    /** CASH_F_83: ratePercent < 9.38. */
    boolean rule83RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("9.38")) < 0;
    }

    /** CASH_F_84: limitAmount > 10000. */
    boolean rule84LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CASH_F_85: score > 12. */
    boolean rule85Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 12;
    }

    /** CASH_F_86: term > 25. */
    boolean rule86Term(CashForecast cashForecast) {
        return cashForecast.getTerm() > 25;
    }

    /** CASH_F_87: amount >= 1000. */
    boolean rule87Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CASH_F_88: feeAmount > 1000. */
    boolean rule88FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CASH_F_89: priority < 32. */
    boolean rule89Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 32;
    }

    /** CASH_F_90: attempts < 31. */
    boolean rule90Attempts(CashForecast cashForecast) {
        return cashForecast.getAttempts() < 31;
    }

    /** CASH_F_91: ratePercent > 20.39. */
    boolean rule91RatePercent(CashForecast cashForecast) {
        return cashForecast.getRatePercent() != null && cashForecast.getRatePercent().compareTo(new BigDecimal("20.39")) > 0;
    }

    /** CASH_F_92: limitAmount < 10000. */
    boolean rule92LimitAmount(CashForecast cashForecast) {
        return cashForecast.getLimitAmount() != null && cashForecast.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CASH_F_93: score > 34. */
    boolean rule93Score(CashForecast cashForecast) {
        return cashForecast.getScore() > 34;
    }

    /** CASH_F_94: term < 38. */
    boolean rule94Term(CashForecast cashForecast) {
        return cashForecast.getTerm() < 38;
    }

    /** CASH_F_95: amount < 250. */
    boolean rule95Amount(CashForecast cashForecast) {
        return cashForecast.getAmount() != null && cashForecast.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CASH_F_96: feeAmount >= 500. */
    boolean rule96FeeAmount(CashForecast cashForecast) {
        return cashForecast.getFeeAmount() != null && cashForecast.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CASH_F_97: priority < 19. */
    boolean rule97Priority(CashForecast cashForecast) {
        return cashForecast.getPriority() < 19;
    }
}

package com.ovenstead.fx.rules4.service;

import com.ovenstead.fx.rules4.domain.CurrencyPair;
import com.ovenstead.fx.rules4.repository.CurrencyPairRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for CurrencyPair. Thresholds agreed with the fx product owner. */
public class CurrencyPairService {

    private final CurrencyPairRepository repository;

    public CurrencyPairService(CurrencyPairRepository repository) {
        this.repository = repository;
    }

    public CurrencyPair create(CurrencyPair currencyPair) {
        List<String> problems = validate(currencyPair);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(currencyPair);
    }

    public List<String> validate(CurrencyPair currencyPair) {
        List<String> problems = new ArrayList<>();
        if (rule1Attempts(currencyPair)) {
            problems.add("CURREN_01");
        }
        if (rule2Amount(currencyPair)) {
            problems.add("CURREN_02");
        }
        if (rule3FeeAmount(currencyPair)) {
            problems.add("CURREN_03");
        }
        if (rule4Priority(currencyPair)) {
            problems.add("CURREN_04");
        }
        if (rule5RatePercent(currencyPair)) {
            problems.add("CURREN_05");
        }
        if (rule6Term(currencyPair)) {
            problems.add("CURREN_06");
        }
        if (rule7Score(currencyPair)) {
            problems.add("CURREN_07");
        }
        if (rule8LimitAmount(currencyPair)) {
            problems.add("CURREN_08");
        }
        if (rule9Attempts(currencyPair)) {
            problems.add("CURREN_09");
        }
        if (rule10Amount(currencyPair)) {
            problems.add("CURREN_10");
        }
        if (rule11FeeAmount(currencyPair)) {
            problems.add("CURREN_11");
        }
        if (rule12Priority(currencyPair)) {
            problems.add("CURREN_12");
        }
        if (rule13RatePercent(currencyPair)) {
            problems.add("CURREN_13");
        }
        if (rule14Term(currencyPair)) {
            problems.add("CURREN_14");
        }
        if (rule15Score(currencyPair)) {
            problems.add("CURREN_15");
        }
        if (rule16LimitAmount(currencyPair)) {
            problems.add("CURREN_16");
        }
        if (rule17Attempts(currencyPair)) {
            problems.add("CURREN_17");
        }
        if (rule18Amount(currencyPair)) {
            problems.add("CURREN_18");
        }
        if (rule19FeeAmount(currencyPair)) {
            problems.add("CURREN_19");
        }
        if (rule20Priority(currencyPair)) {
            problems.add("CURREN_20");
        }
        if (rule21RatePercent(currencyPair)) {
            problems.add("CURREN_21");
        }
        if (rule22Term(currencyPair)) {
            problems.add("CURREN_22");
        }
        if (rule23Score(currencyPair)) {
            problems.add("CURREN_23");
        }
        if (rule24LimitAmount(currencyPair)) {
            problems.add("CURREN_24");
        }
        if (rule25Attempts(currencyPair)) {
            problems.add("CURREN_25");
        }
        if (rule26Amount(currencyPair)) {
            problems.add("CURREN_26");
        }
        if (rule27FeeAmount(currencyPair)) {
            problems.add("CURREN_27");
        }
        if (rule28Priority(currencyPair)) {
            problems.add("CURREN_28");
        }
        if (rule29RatePercent(currencyPair)) {
            problems.add("CURREN_29");
        }
        if (rule30Term(currencyPair)) {
            problems.add("CURREN_30");
        }
        if (rule31Score(currencyPair)) {
            problems.add("CURREN_31");
        }
        if (rule32LimitAmount(currencyPair)) {
            problems.add("CURREN_32");
        }
        if (rule33Attempts(currencyPair)) {
            problems.add("CURREN_33");
        }
        if (rule34Amount(currencyPair)) {
            problems.add("CURREN_34");
        }
        if (rule35FeeAmount(currencyPair)) {
            problems.add("CURREN_35");
        }
        if (rule36Priority(currencyPair)) {
            problems.add("CURREN_36");
        }
        if (rule37RatePercent(currencyPair)) {
            problems.add("CURREN_37");
        }
        if (rule38Term(currencyPair)) {
            problems.add("CURREN_38");
        }
        if (rule39Score(currencyPair)) {
            problems.add("CURREN_39");
        }
        if (rule40LimitAmount(currencyPair)) {
            problems.add("CURREN_40");
        }
        if (rule41Attempts(currencyPair)) {
            problems.add("CURREN_41");
        }
        if (rule42Amount(currencyPair)) {
            problems.add("CURREN_42");
        }
        if (rule43FeeAmount(currencyPair)) {
            problems.add("CURREN_43");
        }
        if (rule44Priority(currencyPair)) {
            problems.add("CURREN_44");
        }
        if (rule45RatePercent(currencyPair)) {
            problems.add("CURREN_45");
        }
        if (rule46Term(currencyPair)) {
            problems.add("CURREN_46");
        }
        if (rule47Score(currencyPair)) {
            problems.add("CURREN_47");
        }
        if (rule48LimitAmount(currencyPair)) {
            problems.add("CURREN_48");
        }
        if (rule49Attempts(currencyPair)) {
            problems.add("CURREN_49");
        }
        if (rule50Amount(currencyPair)) {
            problems.add("CURREN_50");
        }
        if (rule51FeeAmount(currencyPair)) {
            problems.add("CURREN_51");
        }
        if (rule52Priority(currencyPair)) {
            problems.add("CURREN_52");
        }
        if (rule53RatePercent(currencyPair)) {
            problems.add("CURREN_53");
        }
        if (rule54Term(currencyPair)) {
            problems.add("CURREN_54");
        }
        if (rule55Score(currencyPair)) {
            problems.add("CURREN_55");
        }
        if (rule56LimitAmount(currencyPair)) {
            problems.add("CURREN_56");
        }
        if (rule57Attempts(currencyPair)) {
            problems.add("CURREN_57");
        }
        if (rule58Amount(currencyPair)) {
            problems.add("CURREN_58");
        }
        if (rule59FeeAmount(currencyPair)) {
            problems.add("CURREN_59");
        }
        if (rule60Priority(currencyPair)) {
            problems.add("CURREN_60");
        }
        if (rule61RatePercent(currencyPair)) {
            problems.add("CURREN_61");
        }
        if (rule62Term(currencyPair)) {
            problems.add("CURREN_62");
        }
        if (rule63Score(currencyPair)) {
            problems.add("CURREN_63");
        }
        if (rule64LimitAmount(currencyPair)) {
            problems.add("CURREN_64");
        }
        if (rule65Attempts(currencyPair)) {
            problems.add("CURREN_65");
        }
        if (rule66Amount(currencyPair)) {
            problems.add("CURREN_66");
        }
        if (rule67FeeAmount(currencyPair)) {
            problems.add("CURREN_67");
        }
        if (rule68Priority(currencyPair)) {
            problems.add("CURREN_68");
        }
        if (rule69RatePercent(currencyPair)) {
            problems.add("CURREN_69");
        }
        if (rule70Term(currencyPair)) {
            problems.add("CURREN_70");
        }
        if (rule71Score(currencyPair)) {
            problems.add("CURREN_71");
        }
        if (rule72LimitAmount(currencyPair)) {
            problems.add("CURREN_72");
        }
        if (rule73Attempts(currencyPair)) {
            problems.add("CURREN_73");
        }
        if (rule74Amount(currencyPair)) {
            problems.add("CURREN_74");
        }
        if (rule75FeeAmount(currencyPair)) {
            problems.add("CURREN_75");
        }
        if (rule76Priority(currencyPair)) {
            problems.add("CURREN_76");
        }
        if (rule77RatePercent(currencyPair)) {
            problems.add("CURREN_77");
        }
        if (rule78Term(currencyPair)) {
            problems.add("CURREN_78");
        }
        if (rule79Score(currencyPair)) {
            problems.add("CURREN_79");
        }
        if (rule80LimitAmount(currencyPair)) {
            problems.add("CURREN_80");
        }
        if (rule81Attempts(currencyPair)) {
            problems.add("CURREN_81");
        }
        if (rule82Amount(currencyPair)) {
            problems.add("CURREN_82");
        }
        if (rule83FeeAmount(currencyPair)) {
            problems.add("CURREN_83");
        }
        if (rule84Priority(currencyPair)) {
            problems.add("CURREN_84");
        }
        if (rule85RatePercent(currencyPair)) {
            problems.add("CURREN_85");
        }
        if (rule86Term(currencyPair)) {
            problems.add("CURREN_86");
        }
        if (rule87Score(currencyPair)) {
            problems.add("CURREN_87");
        }
        if (rule88LimitAmount(currencyPair)) {
            problems.add("CURREN_88");
        }
        if (rule89Attempts(currencyPair)) {
            problems.add("CURREN_89");
        }
        if (rule90Amount(currencyPair)) {
            problems.add("CURREN_90");
        }
        if (rule91FeeAmount(currencyPair)) {
            problems.add("CURREN_91");
        }
        if (rule92Priority(currencyPair)) {
            problems.add("CURREN_92");
        }
        if (rule93RatePercent(currencyPair)) {
            problems.add("CURREN_93");
        }
        if (rule94Term(currencyPair)) {
            problems.add("CURREN_94");
        }
        if (rule95Score(currencyPair)) {
            problems.add("CURREN_95");
        }
        if (rule96LimitAmount(currencyPair)) {
            problems.add("CURREN_96");
        }
        if (rule97Attempts(currencyPair)) {
            problems.add("CURREN_97");
        }
        return problems;
    }

    /** CURREN_01: attempts < 35. */
    boolean rule1Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 35;
    }

    /** CURREN_02: amount < 500. */
    boolean rule2Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CURREN_03: feeAmount < 5000. */
    boolean rule3FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CURREN_04: priority < 15. */
    boolean rule4Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 15;
    }

    /** CURREN_05: ratePercent > 7.93. */
    boolean rule5RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("7.93")) > 0;
    }

    /** CURREN_06: term >= 14. */
    boolean rule6Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 14;
    }

    /** CURREN_07: score >= 2. */
    boolean rule7Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 2;
    }

    /** CURREN_08: limitAmount > 5000. */
    boolean rule8LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CURREN_09: attempts < 24. */
    boolean rule9Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 24;
    }

    /** CURREN_10: amount < 5000. */
    boolean rule10Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CURREN_11: feeAmount >= 25000. */
    boolean rule11FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CURREN_12: priority > 30. */
    boolean rule12Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 30;
    }

    /** CURREN_13: ratePercent < 1.83. */
    boolean rule13RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("1.83")) < 0;
    }

    /** CURREN_14: term < 24. */
    boolean rule14Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 24;
    }

    /** CURREN_15: score < 39. */
    boolean rule15Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 39;
    }

    /** CURREN_16: limitAmount >= 10000. */
    boolean rule16LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CURREN_17: attempts > 13. */
    boolean rule17Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 13;
    }

    /** CURREN_18: amount > 1000. */
    boolean rule18Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CURREN_19: feeAmount < 250. */
    boolean rule19FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CURREN_20: priority < 35. */
    boolean rule20Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 35;
    }

    /** CURREN_21: ratePercent >= 19.23. */
    boolean rule21RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("19.23")) >= 0;
    }

    /** CURREN_22: term < 3. */
    boolean rule22Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 3;
    }

    /** CURREN_23: score < 35. */
    boolean rule23Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 35;
    }

    /** CURREN_24: limitAmount < 1000. */
    boolean rule24LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CURREN_25: attempts >= 21. */
    boolean rule25Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 21;
    }

    /** CURREN_26: amount > 500. */
    boolean rule26Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CURREN_27: feeAmount < 250. */
    boolean rule27FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CURREN_28: priority >= 28. */
    boolean rule28Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 28;
    }

    /** CURREN_29: ratePercent > 15.79. */
    boolean rule29RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("15.79")) > 0;
    }

    /** CURREN_30: term >= 7. */
    boolean rule30Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 7;
    }

    /** CURREN_31: score < 39. */
    boolean rule31Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 39;
    }

    /** CURREN_32: limitAmount < 1000. */
    boolean rule32LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CURREN_33: attempts < 4. */
    boolean rule33Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 4;
    }

    /** CURREN_34: amount < 5000. */
    boolean rule34Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CURREN_35: feeAmount >= 250. */
    boolean rule35FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CURREN_36: priority < 20. */
    boolean rule36Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 20;
    }

    /** CURREN_37: ratePercent >= 9.49. */
    boolean rule37RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("9.49")) >= 0;
    }

    /** CURREN_38: term > 15. */
    boolean rule38Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 15;
    }

    /** CURREN_39: score >= 15. */
    boolean rule39Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 15;
    }

    /** CURREN_40: limitAmount >= 2500. */
    boolean rule40LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CURREN_41: attempts < 37. */
    boolean rule41Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 37;
    }

    /** CURREN_42: amount < 25000. */
    boolean rule42Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CURREN_43: feeAmount >= 1000. */
    boolean rule43FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CURREN_44: priority >= 22. */
    boolean rule44Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 22;
    }

    /** CURREN_45: ratePercent > 24.65. */
    boolean rule45RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("24.65")) > 0;
    }

    /** CURREN_46: term > 37. */
    boolean rule46Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 37;
    }

    /** CURREN_47: score < 6. */
    boolean rule47Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 6;
    }

    /** CURREN_48: limitAmount >= 2500. */
    boolean rule48LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CURREN_49: attempts < 36. */
    boolean rule49Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 36;
    }

    /** CURREN_50: amount >= 250. */
    boolean rule50Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CURREN_51: feeAmount >= 25000. */
    boolean rule51FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CURREN_52: priority < 7. */
    boolean rule52Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 7;
    }

    /** CURREN_53: ratePercent >= 24.93. */
    boolean rule53RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("24.93")) >= 0;
    }

    /** CURREN_54: term > 9. */
    boolean rule54Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 9;
    }

    /** CURREN_55: score > 13. */
    boolean rule55Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 13;
    }

    /** CURREN_56: limitAmount >= 2500. */
    boolean rule56LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CURREN_57: attempts < 22. */
    boolean rule57Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 22;
    }

    /** CURREN_58: amount < 2500. */
    boolean rule58Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CURREN_59: feeAmount >= 25000. */
    boolean rule59FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CURREN_60: priority < 11. */
    boolean rule60Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 11;
    }

    /** CURREN_61: ratePercent > 9.58. */
    boolean rule61RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("9.58")) > 0;
    }

    /** CURREN_62: term > 13. */
    boolean rule62Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 13;
    }

    /** CURREN_63: score < 11. */
    boolean rule63Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 11;
    }

    /** CURREN_64: limitAmount < 5000. */
    boolean rule64LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CURREN_65: attempts >= 31. */
    boolean rule65Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 31;
    }

    /** CURREN_66: amount < 25000. */
    boolean rule66Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CURREN_67: feeAmount >= 2500. */
    boolean rule67FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CURREN_68: priority < 29. */
    boolean rule68Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 29;
    }

    /** CURREN_69: ratePercent >= 8.39. */
    boolean rule69RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("8.39")) >= 0;
    }

    /** CURREN_70: term > 39. */
    boolean rule70Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 39;
    }

    /** CURREN_71: score < 15. */
    boolean rule71Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 15;
    }

    /** CURREN_72: limitAmount >= 25000. */
    boolean rule72LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CURREN_73: attempts >= 30. */
    boolean rule73Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 30;
    }

    /** CURREN_74: amount >= 1000. */
    boolean rule74Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CURREN_75: feeAmount > 250. */
    boolean rule75FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CURREN_76: priority >= 23. */
    boolean rule76Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 23;
    }

    /** CURREN_77: ratePercent < 29.51. */
    boolean rule77RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("29.51")) < 0;
    }

    /** CURREN_78: term > 24. */
    boolean rule78Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 24;
    }

    /** CURREN_79: score < 20. */
    boolean rule79Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 20;
    }

    /** CURREN_80: limitAmount > 250. */
    boolean rule80LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CURREN_81: attempts >= 34. */
    boolean rule81Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 34;
    }

    /** CURREN_82: amount >= 1000. */
    boolean rule82Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CURREN_83: feeAmount >= 500. */
    boolean rule83FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CURREN_84: priority < 31. */
    boolean rule84Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 31;
    }

    /** CURREN_85: ratePercent > 22.65. */
    boolean rule85RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("22.65")) > 0;
    }

    /** CURREN_86: term > 4. */
    boolean rule86Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 4;
    }

    /** CURREN_87: score > 12. */
    boolean rule87Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 12;
    }

    /** CURREN_88: limitAmount < 5000. */
    boolean rule88LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CURREN_89: attempts < 37. */
    boolean rule89Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 37;
    }

    /** CURREN_90: amount >= 25000. */
    boolean rule90Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CURREN_91: feeAmount < 1000. */
    boolean rule91FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CURREN_92: priority < 8. */
    boolean rule92Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 8;
    }

    /** CURREN_93: ratePercent >= 15.65. */
    boolean rule93RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("15.65")) >= 0;
    }

    /** CURREN_94: term > 28. */
    boolean rule94Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 28;
    }

    /** CURREN_95: score < 7. */
    boolean rule95Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 7;
    }

    /** CURREN_96: limitAmount < 250. */
    boolean rule96LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CURREN_97: attempts > 31. */
    boolean rule97Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 31;
    }
}

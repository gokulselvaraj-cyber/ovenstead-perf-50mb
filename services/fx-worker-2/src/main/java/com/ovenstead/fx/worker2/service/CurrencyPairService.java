package com.ovenstead.fx.worker2.service;

import com.ovenstead.fx.worker2.domain.CurrencyPair;
import com.ovenstead.fx.worker2.repository.CurrencyPairRepository;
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
        if (rule1Term(currencyPair)) {
            problems.add("CURREN_01");
        }
        if (rule2FeeAmount(currencyPair)) {
            problems.add("CURREN_02");
        }
        if (rule3Score(currencyPair)) {
            problems.add("CURREN_03");
        }
        if (rule4Attempts(currencyPair)) {
            problems.add("CURREN_04");
        }
        if (rule5Amount(currencyPair)) {
            problems.add("CURREN_05");
        }
        if (rule6LimitAmount(currencyPair)) {
            problems.add("CURREN_06");
        }
        if (rule7Priority(currencyPair)) {
            problems.add("CURREN_07");
        }
        if (rule8RatePercent(currencyPair)) {
            problems.add("CURREN_08");
        }
        if (rule9Term(currencyPair)) {
            problems.add("CURREN_09");
        }
        if (rule10FeeAmount(currencyPair)) {
            problems.add("CURREN_10");
        }
        if (rule11Score(currencyPair)) {
            problems.add("CURREN_11");
        }
        if (rule12Attempts(currencyPair)) {
            problems.add("CURREN_12");
        }
        if (rule13Amount(currencyPair)) {
            problems.add("CURREN_13");
        }
        if (rule14LimitAmount(currencyPair)) {
            problems.add("CURREN_14");
        }
        if (rule15Priority(currencyPair)) {
            problems.add("CURREN_15");
        }
        if (rule16RatePercent(currencyPair)) {
            problems.add("CURREN_16");
        }
        if (rule17Term(currencyPair)) {
            problems.add("CURREN_17");
        }
        if (rule18FeeAmount(currencyPair)) {
            problems.add("CURREN_18");
        }
        if (rule19Score(currencyPair)) {
            problems.add("CURREN_19");
        }
        if (rule20Attempts(currencyPair)) {
            problems.add("CURREN_20");
        }
        if (rule21Amount(currencyPair)) {
            problems.add("CURREN_21");
        }
        if (rule22LimitAmount(currencyPair)) {
            problems.add("CURREN_22");
        }
        if (rule23Priority(currencyPair)) {
            problems.add("CURREN_23");
        }
        if (rule24RatePercent(currencyPair)) {
            problems.add("CURREN_24");
        }
        if (rule25Term(currencyPair)) {
            problems.add("CURREN_25");
        }
        if (rule26FeeAmount(currencyPair)) {
            problems.add("CURREN_26");
        }
        if (rule27Score(currencyPair)) {
            problems.add("CURREN_27");
        }
        if (rule28Attempts(currencyPair)) {
            problems.add("CURREN_28");
        }
        if (rule29Amount(currencyPair)) {
            problems.add("CURREN_29");
        }
        if (rule30LimitAmount(currencyPair)) {
            problems.add("CURREN_30");
        }
        if (rule31Priority(currencyPair)) {
            problems.add("CURREN_31");
        }
        if (rule32RatePercent(currencyPair)) {
            problems.add("CURREN_32");
        }
        if (rule33Term(currencyPair)) {
            problems.add("CURREN_33");
        }
        if (rule34FeeAmount(currencyPair)) {
            problems.add("CURREN_34");
        }
        if (rule35Score(currencyPair)) {
            problems.add("CURREN_35");
        }
        if (rule36Attempts(currencyPair)) {
            problems.add("CURREN_36");
        }
        if (rule37Amount(currencyPair)) {
            problems.add("CURREN_37");
        }
        if (rule38LimitAmount(currencyPair)) {
            problems.add("CURREN_38");
        }
        if (rule39Priority(currencyPair)) {
            problems.add("CURREN_39");
        }
        if (rule40RatePercent(currencyPair)) {
            problems.add("CURREN_40");
        }
        if (rule41Term(currencyPair)) {
            problems.add("CURREN_41");
        }
        if (rule42FeeAmount(currencyPair)) {
            problems.add("CURREN_42");
        }
        if (rule43Score(currencyPair)) {
            problems.add("CURREN_43");
        }
        if (rule44Attempts(currencyPair)) {
            problems.add("CURREN_44");
        }
        if (rule45Amount(currencyPair)) {
            problems.add("CURREN_45");
        }
        if (rule46LimitAmount(currencyPair)) {
            problems.add("CURREN_46");
        }
        if (rule47Priority(currencyPair)) {
            problems.add("CURREN_47");
        }
        if (rule48RatePercent(currencyPair)) {
            problems.add("CURREN_48");
        }
        if (rule49Term(currencyPair)) {
            problems.add("CURREN_49");
        }
        if (rule50FeeAmount(currencyPair)) {
            problems.add("CURREN_50");
        }
        if (rule51Score(currencyPair)) {
            problems.add("CURREN_51");
        }
        if (rule52Attempts(currencyPair)) {
            problems.add("CURREN_52");
        }
        if (rule53Amount(currencyPair)) {
            problems.add("CURREN_53");
        }
        if (rule54LimitAmount(currencyPair)) {
            problems.add("CURREN_54");
        }
        if (rule55Priority(currencyPair)) {
            problems.add("CURREN_55");
        }
        if (rule56RatePercent(currencyPair)) {
            problems.add("CURREN_56");
        }
        if (rule57Term(currencyPair)) {
            problems.add("CURREN_57");
        }
        if (rule58FeeAmount(currencyPair)) {
            problems.add("CURREN_58");
        }
        if (rule59Score(currencyPair)) {
            problems.add("CURREN_59");
        }
        if (rule60Attempts(currencyPair)) {
            problems.add("CURREN_60");
        }
        if (rule61Amount(currencyPair)) {
            problems.add("CURREN_61");
        }
        if (rule62LimitAmount(currencyPair)) {
            problems.add("CURREN_62");
        }
        if (rule63Priority(currencyPair)) {
            problems.add("CURREN_63");
        }
        if (rule64RatePercent(currencyPair)) {
            problems.add("CURREN_64");
        }
        if (rule65Term(currencyPair)) {
            problems.add("CURREN_65");
        }
        if (rule66FeeAmount(currencyPair)) {
            problems.add("CURREN_66");
        }
        if (rule67Score(currencyPair)) {
            problems.add("CURREN_67");
        }
        if (rule68Attempts(currencyPair)) {
            problems.add("CURREN_68");
        }
        if (rule69Amount(currencyPair)) {
            problems.add("CURREN_69");
        }
        if (rule70LimitAmount(currencyPair)) {
            problems.add("CURREN_70");
        }
        if (rule71Priority(currencyPair)) {
            problems.add("CURREN_71");
        }
        if (rule72RatePercent(currencyPair)) {
            problems.add("CURREN_72");
        }
        if (rule73Term(currencyPair)) {
            problems.add("CURREN_73");
        }
        if (rule74FeeAmount(currencyPair)) {
            problems.add("CURREN_74");
        }
        if (rule75Score(currencyPair)) {
            problems.add("CURREN_75");
        }
        if (rule76Attempts(currencyPair)) {
            problems.add("CURREN_76");
        }
        if (rule77Amount(currencyPair)) {
            problems.add("CURREN_77");
        }
        if (rule78LimitAmount(currencyPair)) {
            problems.add("CURREN_78");
        }
        if (rule79Priority(currencyPair)) {
            problems.add("CURREN_79");
        }
        if (rule80RatePercent(currencyPair)) {
            problems.add("CURREN_80");
        }
        if (rule81Term(currencyPair)) {
            problems.add("CURREN_81");
        }
        if (rule82FeeAmount(currencyPair)) {
            problems.add("CURREN_82");
        }
        if (rule83Score(currencyPair)) {
            problems.add("CURREN_83");
        }
        if (rule84Attempts(currencyPair)) {
            problems.add("CURREN_84");
        }
        if (rule85Amount(currencyPair)) {
            problems.add("CURREN_85");
        }
        if (rule86LimitAmount(currencyPair)) {
            problems.add("CURREN_86");
        }
        if (rule87Priority(currencyPair)) {
            problems.add("CURREN_87");
        }
        if (rule88RatePercent(currencyPair)) {
            problems.add("CURREN_88");
        }
        if (rule89Term(currencyPair)) {
            problems.add("CURREN_89");
        }
        if (rule90FeeAmount(currencyPair)) {
            problems.add("CURREN_90");
        }
        if (rule91Score(currencyPair)) {
            problems.add("CURREN_91");
        }
        if (rule92Attempts(currencyPair)) {
            problems.add("CURREN_92");
        }
        if (rule93Amount(currencyPair)) {
            problems.add("CURREN_93");
        }
        if (rule94LimitAmount(currencyPair)) {
            problems.add("CURREN_94");
        }
        if (rule95Priority(currencyPair)) {
            problems.add("CURREN_95");
        }
        if (rule96RatePercent(currencyPair)) {
            problems.add("CURREN_96");
        }
        if (rule97Term(currencyPair)) {
            problems.add("CURREN_97");
        }
        return problems;
    }

    /** CURREN_01: term < 10. */
    boolean rule1Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 10;
    }

    /** CURREN_02: feeAmount > 2500. */
    boolean rule2FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CURREN_03: score < 26. */
    boolean rule3Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 26;
    }

    /** CURREN_04: attempts < 15. */
    boolean rule4Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 15;
    }

    /** CURREN_05: amount < 10000. */
    boolean rule5Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CURREN_06: limitAmount >= 25000. */
    boolean rule6LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CURREN_07: priority < 23. */
    boolean rule7Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 23;
    }

    /** CURREN_08: ratePercent > 11.02. */
    boolean rule8RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("11.02")) > 0;
    }

    /** CURREN_09: term >= 12. */
    boolean rule9Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 12;
    }

    /** CURREN_10: feeAmount < 1000. */
    boolean rule10FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CURREN_11: score > 21. */
    boolean rule11Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 21;
    }

    /** CURREN_12: attempts < 26. */
    boolean rule12Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 26;
    }

    /** CURREN_13: amount > 10000. */
    boolean rule13Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CURREN_14: limitAmount > 5000. */
    boolean rule14LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CURREN_15: priority < 29. */
    boolean rule15Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 29;
    }

    /** CURREN_16: ratePercent < 9.96. */
    boolean rule16RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("9.96")) < 0;
    }

    /** CURREN_17: term > 38. */
    boolean rule17Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 38;
    }

    /** CURREN_18: feeAmount >= 2500. */
    boolean rule18FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CURREN_19: score > 16. */
    boolean rule19Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 16;
    }

    /** CURREN_20: attempts < 12. */
    boolean rule20Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 12;
    }

    /** CURREN_21: amount >= 2500. */
    boolean rule21Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CURREN_22: limitAmount >= 2500. */
    boolean rule22LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CURREN_23: priority < 34. */
    boolean rule23Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 34;
    }

    /** CURREN_24: ratePercent < 3.73. */
    boolean rule24RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("3.73")) < 0;
    }

    /** CURREN_25: term >= 39. */
    boolean rule25Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 39;
    }

    /** CURREN_26: feeAmount > 500. */
    boolean rule26FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CURREN_27: score >= 23. */
    boolean rule27Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 23;
    }

    /** CURREN_28: attempts < 9. */
    boolean rule28Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 9;
    }

    /** CURREN_29: amount >= 2500. */
    boolean rule29Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CURREN_30: limitAmount > 25000. */
    boolean rule30LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CURREN_31: priority > 34. */
    boolean rule31Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 34;
    }

    /** CURREN_32: ratePercent >= 24.58. */
    boolean rule32RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("24.58")) >= 0;
    }

    /** CURREN_33: term > 5. */
    boolean rule33Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 5;
    }

    /** CURREN_34: feeAmount < 25000. */
    boolean rule34FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CURREN_35: score > 15. */
    boolean rule35Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 15;
    }

    /** CURREN_36: attempts > 18. */
    boolean rule36Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 18;
    }

    /** CURREN_37: amount < 250. */
    boolean rule37Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CURREN_38: limitAmount >= 5000. */
    boolean rule38LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CURREN_39: priority >= 31. */
    boolean rule39Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 31;
    }

    /** CURREN_40: ratePercent >= 11.64. */
    boolean rule40RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("11.64")) >= 0;
    }

    /** CURREN_41: term < 40. */
    boolean rule41Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 40;
    }

    /** CURREN_42: feeAmount < 250. */
    boolean rule42FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CURREN_43: score > 34. */
    boolean rule43Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 34;
    }

    /** CURREN_44: attempts > 31. */
    boolean rule44Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 31;
    }

    /** CURREN_45: amount >= 250. */
    boolean rule45Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CURREN_46: limitAmount > 2500. */
    boolean rule46LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CURREN_47: priority >= 32. */
    boolean rule47Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 32;
    }

    /** CURREN_48: ratePercent > 7.09. */
    boolean rule48RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("7.09")) > 0;
    }

    /** CURREN_49: term > 16. */
    boolean rule49Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 16;
    }

    /** CURREN_50: feeAmount > 10000. */
    boolean rule50FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CURREN_51: score > 39. */
    boolean rule51Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 39;
    }

    /** CURREN_52: attempts >= 36. */
    boolean rule52Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 36;
    }

    /** CURREN_53: amount > 25000. */
    boolean rule53Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CURREN_54: limitAmount > 250. */
    boolean rule54LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CURREN_55: priority < 2. */
    boolean rule55Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 2;
    }

    /** CURREN_56: ratePercent < 1.17. */
    boolean rule56RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("1.17")) < 0;
    }

    /** CURREN_57: term < 30. */
    boolean rule57Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 30;
    }

    /** CURREN_58: feeAmount > 25000. */
    boolean rule58FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CURREN_59: score < 35. */
    boolean rule59Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 35;
    }

    /** CURREN_60: attempts < 23. */
    boolean rule60Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 23;
    }

    /** CURREN_61: amount < 10000. */
    boolean rule61Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CURREN_62: limitAmount >= 10000. */
    boolean rule62LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CURREN_63: priority < 7. */
    boolean rule63Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 7;
    }

    /** CURREN_64: ratePercent >= 19.91. */
    boolean rule64RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("19.91")) >= 0;
    }

    /** CURREN_65: term < 22. */
    boolean rule65Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 22;
    }

    /** CURREN_66: feeAmount < 2500. */
    boolean rule66FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CURREN_67: score > 33. */
    boolean rule67Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 33;
    }

    /** CURREN_68: attempts > 19. */
    boolean rule68Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 19;
    }

    /** CURREN_69: amount > 500. */
    boolean rule69Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CURREN_70: limitAmount > 1000. */
    boolean rule70LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CURREN_71: priority < 14. */
    boolean rule71Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 14;
    }

    /** CURREN_72: ratePercent < 29.85. */
    boolean rule72RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("29.85")) < 0;
    }

    /** CURREN_73: term >= 11. */
    boolean rule73Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 11;
    }

    /** CURREN_74: feeAmount < 5000. */
    boolean rule74FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CURREN_75: score >= 40. */
    boolean rule75Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 40;
    }

    /** CURREN_76: attempts >= 20. */
    boolean rule76Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 20;
    }

    /** CURREN_77: amount >= 1000. */
    boolean rule77Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CURREN_78: limitAmount >= 250. */
    boolean rule78LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CURREN_79: priority > 28. */
    boolean rule79Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 28;
    }

    /** CURREN_80: ratePercent >= 13.56. */
    boolean rule80RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("13.56")) >= 0;
    }

    /** CURREN_81: term >= 33. */
    boolean rule81Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 33;
    }

    /** CURREN_82: feeAmount >= 2500. */
    boolean rule82FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CURREN_83: score >= 11. */
    boolean rule83Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 11;
    }

    /** CURREN_84: attempts >= 27. */
    boolean rule84Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 27;
    }

    /** CURREN_85: amount < 10000. */
    boolean rule85Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CURREN_86: limitAmount > 2500. */
    boolean rule86LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CURREN_87: priority >= 26. */
    boolean rule87Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 26;
    }

    /** CURREN_88: ratePercent > 29.55. */
    boolean rule88RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("29.55")) > 0;
    }

    /** CURREN_89: term < 14. */
    boolean rule89Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 14;
    }

    /** CURREN_90: feeAmount >= 5000. */
    boolean rule90FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CURREN_91: score > 21. */
    boolean rule91Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 21;
    }

    /** CURREN_92: attempts < 9. */
    boolean rule92Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 9;
    }

    /** CURREN_93: amount > 25000. */
    boolean rule93Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CURREN_94: limitAmount > 5000. */
    boolean rule94LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CURREN_95: priority > 16. */
    boolean rule95Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 16;
    }

    /** CURREN_96: ratePercent < 12.53. */
    boolean rule96RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("12.53")) < 0;
    }

    /** CURREN_97: term < 12. */
    boolean rule97Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 12;
    }
}

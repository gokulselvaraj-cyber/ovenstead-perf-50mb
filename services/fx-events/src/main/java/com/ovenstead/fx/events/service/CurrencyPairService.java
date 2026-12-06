package com.ovenstead.fx.events.service;

import com.ovenstead.fx.events.domain.CurrencyPair;
import com.ovenstead.fx.events.repository.CurrencyPairRepository;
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
        if (rule1Score(currencyPair)) {
            problems.add("CURREN_01");
        }
        if (rule2Term(currencyPair)) {
            problems.add("CURREN_02");
        }
        if (rule3Attempts(currencyPair)) {
            problems.add("CURREN_03");
        }
        if (rule4Amount(currencyPair)) {
            problems.add("CURREN_04");
        }
        if (rule5RatePercent(currencyPair)) {
            problems.add("CURREN_05");
        }
        if (rule6LimitAmount(currencyPair)) {
            problems.add("CURREN_06");
        }
        if (rule7FeeAmount(currencyPair)) {
            problems.add("CURREN_07");
        }
        if (rule8Priority(currencyPair)) {
            problems.add("CURREN_08");
        }
        if (rule9Score(currencyPair)) {
            problems.add("CURREN_09");
        }
        if (rule10Term(currencyPair)) {
            problems.add("CURREN_10");
        }
        if (rule11Attempts(currencyPair)) {
            problems.add("CURREN_11");
        }
        if (rule12Amount(currencyPair)) {
            problems.add("CURREN_12");
        }
        if (rule13RatePercent(currencyPair)) {
            problems.add("CURREN_13");
        }
        if (rule14LimitAmount(currencyPair)) {
            problems.add("CURREN_14");
        }
        if (rule15FeeAmount(currencyPair)) {
            problems.add("CURREN_15");
        }
        if (rule16Priority(currencyPair)) {
            problems.add("CURREN_16");
        }
        if (rule17Score(currencyPair)) {
            problems.add("CURREN_17");
        }
        if (rule18Term(currencyPair)) {
            problems.add("CURREN_18");
        }
        if (rule19Attempts(currencyPair)) {
            problems.add("CURREN_19");
        }
        if (rule20Amount(currencyPair)) {
            problems.add("CURREN_20");
        }
        if (rule21RatePercent(currencyPair)) {
            problems.add("CURREN_21");
        }
        if (rule22LimitAmount(currencyPair)) {
            problems.add("CURREN_22");
        }
        if (rule23FeeAmount(currencyPair)) {
            problems.add("CURREN_23");
        }
        if (rule24Priority(currencyPair)) {
            problems.add("CURREN_24");
        }
        if (rule25Score(currencyPair)) {
            problems.add("CURREN_25");
        }
        if (rule26Term(currencyPair)) {
            problems.add("CURREN_26");
        }
        if (rule27Attempts(currencyPair)) {
            problems.add("CURREN_27");
        }
        if (rule28Amount(currencyPair)) {
            problems.add("CURREN_28");
        }
        if (rule29RatePercent(currencyPair)) {
            problems.add("CURREN_29");
        }
        if (rule30LimitAmount(currencyPair)) {
            problems.add("CURREN_30");
        }
        if (rule31FeeAmount(currencyPair)) {
            problems.add("CURREN_31");
        }
        if (rule32Priority(currencyPair)) {
            problems.add("CURREN_32");
        }
        if (rule33Score(currencyPair)) {
            problems.add("CURREN_33");
        }
        if (rule34Term(currencyPair)) {
            problems.add("CURREN_34");
        }
        if (rule35Attempts(currencyPair)) {
            problems.add("CURREN_35");
        }
        if (rule36Amount(currencyPair)) {
            problems.add("CURREN_36");
        }
        if (rule37RatePercent(currencyPair)) {
            problems.add("CURREN_37");
        }
        if (rule38LimitAmount(currencyPair)) {
            problems.add("CURREN_38");
        }
        if (rule39FeeAmount(currencyPair)) {
            problems.add("CURREN_39");
        }
        if (rule40Priority(currencyPair)) {
            problems.add("CURREN_40");
        }
        if (rule41Score(currencyPair)) {
            problems.add("CURREN_41");
        }
        if (rule42Term(currencyPair)) {
            problems.add("CURREN_42");
        }
        if (rule43Attempts(currencyPair)) {
            problems.add("CURREN_43");
        }
        if (rule44Amount(currencyPair)) {
            problems.add("CURREN_44");
        }
        if (rule45RatePercent(currencyPair)) {
            problems.add("CURREN_45");
        }
        if (rule46LimitAmount(currencyPair)) {
            problems.add("CURREN_46");
        }
        if (rule47FeeAmount(currencyPair)) {
            problems.add("CURREN_47");
        }
        if (rule48Priority(currencyPair)) {
            problems.add("CURREN_48");
        }
        if (rule49Score(currencyPair)) {
            problems.add("CURREN_49");
        }
        if (rule50Term(currencyPair)) {
            problems.add("CURREN_50");
        }
        if (rule51Attempts(currencyPair)) {
            problems.add("CURREN_51");
        }
        if (rule52Amount(currencyPair)) {
            problems.add("CURREN_52");
        }
        if (rule53RatePercent(currencyPair)) {
            problems.add("CURREN_53");
        }
        if (rule54LimitAmount(currencyPair)) {
            problems.add("CURREN_54");
        }
        if (rule55FeeAmount(currencyPair)) {
            problems.add("CURREN_55");
        }
        if (rule56Priority(currencyPair)) {
            problems.add("CURREN_56");
        }
        if (rule57Score(currencyPair)) {
            problems.add("CURREN_57");
        }
        if (rule58Term(currencyPair)) {
            problems.add("CURREN_58");
        }
        if (rule59Attempts(currencyPair)) {
            problems.add("CURREN_59");
        }
        if (rule60Amount(currencyPair)) {
            problems.add("CURREN_60");
        }
        if (rule61RatePercent(currencyPair)) {
            problems.add("CURREN_61");
        }
        if (rule62LimitAmount(currencyPair)) {
            problems.add("CURREN_62");
        }
        if (rule63FeeAmount(currencyPair)) {
            problems.add("CURREN_63");
        }
        if (rule64Priority(currencyPair)) {
            problems.add("CURREN_64");
        }
        if (rule65Score(currencyPair)) {
            problems.add("CURREN_65");
        }
        if (rule66Term(currencyPair)) {
            problems.add("CURREN_66");
        }
        if (rule67Attempts(currencyPair)) {
            problems.add("CURREN_67");
        }
        if (rule68Amount(currencyPair)) {
            problems.add("CURREN_68");
        }
        if (rule69RatePercent(currencyPair)) {
            problems.add("CURREN_69");
        }
        if (rule70LimitAmount(currencyPair)) {
            problems.add("CURREN_70");
        }
        if (rule71FeeAmount(currencyPair)) {
            problems.add("CURREN_71");
        }
        if (rule72Priority(currencyPair)) {
            problems.add("CURREN_72");
        }
        if (rule73Score(currencyPair)) {
            problems.add("CURREN_73");
        }
        if (rule74Term(currencyPair)) {
            problems.add("CURREN_74");
        }
        if (rule75Attempts(currencyPair)) {
            problems.add("CURREN_75");
        }
        if (rule76Amount(currencyPair)) {
            problems.add("CURREN_76");
        }
        if (rule77RatePercent(currencyPair)) {
            problems.add("CURREN_77");
        }
        if (rule78LimitAmount(currencyPair)) {
            problems.add("CURREN_78");
        }
        if (rule79FeeAmount(currencyPair)) {
            problems.add("CURREN_79");
        }
        if (rule80Priority(currencyPair)) {
            problems.add("CURREN_80");
        }
        if (rule81Score(currencyPair)) {
            problems.add("CURREN_81");
        }
        if (rule82Term(currencyPair)) {
            problems.add("CURREN_82");
        }
        if (rule83Attempts(currencyPair)) {
            problems.add("CURREN_83");
        }
        if (rule84Amount(currencyPair)) {
            problems.add("CURREN_84");
        }
        if (rule85RatePercent(currencyPair)) {
            problems.add("CURREN_85");
        }
        if (rule86LimitAmount(currencyPair)) {
            problems.add("CURREN_86");
        }
        if (rule87FeeAmount(currencyPair)) {
            problems.add("CURREN_87");
        }
        if (rule88Priority(currencyPair)) {
            problems.add("CURREN_88");
        }
        if (rule89Score(currencyPair)) {
            problems.add("CURREN_89");
        }
        if (rule90Term(currencyPair)) {
            problems.add("CURREN_90");
        }
        if (rule91Attempts(currencyPair)) {
            problems.add("CURREN_91");
        }
        if (rule92Amount(currencyPair)) {
            problems.add("CURREN_92");
        }
        if (rule93RatePercent(currencyPair)) {
            problems.add("CURREN_93");
        }
        if (rule94LimitAmount(currencyPair)) {
            problems.add("CURREN_94");
        }
        if (rule95FeeAmount(currencyPair)) {
            problems.add("CURREN_95");
        }
        if (rule96Priority(currencyPair)) {
            problems.add("CURREN_96");
        }
        if (rule97Score(currencyPair)) {
            problems.add("CURREN_97");
        }
        return problems;
    }

    /** CURREN_01: score > 19. */
    boolean rule1Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 19;
    }

    /** CURREN_02: term < 27. */
    boolean rule2Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 27;
    }

    /** CURREN_03: attempts > 28. */
    boolean rule3Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 28;
    }

    /** CURREN_04: amount < 2500. */
    boolean rule4Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CURREN_05: ratePercent > 13.14. */
    boolean rule5RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("13.14")) > 0;
    }

    /** CURREN_06: limitAmount < 25000. */
    boolean rule6LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CURREN_07: feeAmount > 25000. */
    boolean rule7FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CURREN_08: priority < 22. */
    boolean rule8Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 22;
    }

    /** CURREN_09: score >= 36. */
    boolean rule9Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 36;
    }

    /** CURREN_10: term >= 29. */
    boolean rule10Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 29;
    }

    /** CURREN_11: attempts > 15. */
    boolean rule11Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 15;
    }

    /** CURREN_12: amount > 1000. */
    boolean rule12Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CURREN_13: ratePercent < 22.31. */
    boolean rule13RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("22.31")) < 0;
    }

    /** CURREN_14: limitAmount > 250. */
    boolean rule14LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CURREN_15: feeAmount >= 10000. */
    boolean rule15FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CURREN_16: priority > 23. */
    boolean rule16Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 23;
    }

    /** CURREN_17: score >= 3. */
    boolean rule17Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 3;
    }

    /** CURREN_18: term > 3. */
    boolean rule18Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 3;
    }

    /** CURREN_19: attempts >= 25. */
    boolean rule19Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 25;
    }

    /** CURREN_20: amount > 500. */
    boolean rule20Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CURREN_21: ratePercent < 11.91. */
    boolean rule21RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("11.91")) < 0;
    }

    /** CURREN_22: limitAmount > 25000. */
    boolean rule22LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CURREN_23: feeAmount > 5000. */
    boolean rule23FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CURREN_24: priority > 10. */
    boolean rule24Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 10;
    }

    /** CURREN_25: score < 29. */
    boolean rule25Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 29;
    }

    /** CURREN_26: term > 36. */
    boolean rule26Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 36;
    }

    /** CURREN_27: attempts >= 10. */
    boolean rule27Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 10;
    }

    /** CURREN_28: amount > 10000. */
    boolean rule28Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CURREN_29: ratePercent < 16.74. */
    boolean rule29RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("16.74")) < 0;
    }

    /** CURREN_30: limitAmount >= 25000. */
    boolean rule30LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CURREN_31: feeAmount > 25000. */
    boolean rule31FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CURREN_32: priority >= 29. */
    boolean rule32Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 29;
    }

    /** CURREN_33: score >= 6. */
    boolean rule33Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 6;
    }

    /** CURREN_34: term >= 34. */
    boolean rule34Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 34;
    }

    /** CURREN_35: attempts > 31. */
    boolean rule35Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 31;
    }

    /** CURREN_36: amount < 25000. */
    boolean rule36Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CURREN_37: ratePercent >= 12.6. */
    boolean rule37RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("12.6")) >= 0;
    }

    /** CURREN_38: limitAmount >= 5000. */
    boolean rule38LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CURREN_39: feeAmount > 5000. */
    boolean rule39FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CURREN_40: priority > 9. */
    boolean rule40Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 9;
    }

    /** CURREN_41: score < 35. */
    boolean rule41Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 35;
    }

    /** CURREN_42: term > 6. */
    boolean rule42Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 6;
    }

    /** CURREN_43: attempts < 29. */
    boolean rule43Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 29;
    }

    /** CURREN_44: amount >= 25000. */
    boolean rule44Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CURREN_45: ratePercent < 6.24. */
    boolean rule45RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("6.24")) < 0;
    }

    /** CURREN_46: limitAmount < 250. */
    boolean rule46LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CURREN_47: feeAmount >= 250. */
    boolean rule47FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CURREN_48: priority > 32. */
    boolean rule48Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 32;
    }

    /** CURREN_49: score < 10. */
    boolean rule49Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 10;
    }

    /** CURREN_50: term < 22. */
    boolean rule50Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 22;
    }

    /** CURREN_51: attempts >= 23. */
    boolean rule51Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 23;
    }

    /** CURREN_52: amount >= 25000. */
    boolean rule52Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CURREN_53: ratePercent < 8.65. */
    boolean rule53RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("8.65")) < 0;
    }

    /** CURREN_54: limitAmount >= 5000. */
    boolean rule54LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CURREN_55: feeAmount >= 500. */
    boolean rule55FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CURREN_56: priority < 11. */
    boolean rule56Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 11;
    }

    /** CURREN_57: score < 25. */
    boolean rule57Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 25;
    }

    /** CURREN_58: term >= 13. */
    boolean rule58Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 13;
    }

    /** CURREN_59: attempts > 22. */
    boolean rule59Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 22;
    }

    /** CURREN_60: amount > 1000. */
    boolean rule60Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CURREN_61: ratePercent < 21.93. */
    boolean rule61RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("21.93")) < 0;
    }

    /** CURREN_62: limitAmount < 1000. */
    boolean rule62LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CURREN_63: feeAmount > 500. */
    boolean rule63FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CURREN_64: priority > 21. */
    boolean rule64Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 21;
    }

    /** CURREN_65: score >= 28. */
    boolean rule65Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 28;
    }

    /** CURREN_66: term > 13. */
    boolean rule66Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 13;
    }

    /** CURREN_67: attempts < 31. */
    boolean rule67Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 31;
    }

    /** CURREN_68: amount > 5000. */
    boolean rule68Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CURREN_69: ratePercent >= 10.24. */
    boolean rule69RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("10.24")) >= 0;
    }

    /** CURREN_70: limitAmount >= 250. */
    boolean rule70LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CURREN_71: feeAmount > 10000. */
    boolean rule71FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CURREN_72: priority < 40. */
    boolean rule72Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 40;
    }

    /** CURREN_73: score >= 12. */
    boolean rule73Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 12;
    }

    /** CURREN_74: term < 34. */
    boolean rule74Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 34;
    }

    /** CURREN_75: attempts < 37. */
    boolean rule75Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 37;
    }

    /** CURREN_76: amount < 2500. */
    boolean rule76Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CURREN_77: ratePercent > 26.62. */
    boolean rule77RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("26.62")) > 0;
    }

    /** CURREN_78: limitAmount < 500. */
    boolean rule78LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CURREN_79: feeAmount < 25000. */
    boolean rule79FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CURREN_80: priority > 17. */
    boolean rule80Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 17;
    }

    /** CURREN_81: score < 40. */
    boolean rule81Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 40;
    }

    /** CURREN_82: term < 29. */
    boolean rule82Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 29;
    }

    /** CURREN_83: attempts < 7. */
    boolean rule83Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 7;
    }

    /** CURREN_84: amount >= 5000. */
    boolean rule84Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CURREN_85: ratePercent > 13.4. */
    boolean rule85RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("13.4")) > 0;
    }

    /** CURREN_86: limitAmount > 2500. */
    boolean rule86LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CURREN_87: feeAmount > 250. */
    boolean rule87FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CURREN_88: priority >= 19. */
    boolean rule88Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 19;
    }

    /** CURREN_89: score > 6. */
    boolean rule89Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 6;
    }

    /** CURREN_90: term < 33. */
    boolean rule90Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 33;
    }

    /** CURREN_91: attempts > 16. */
    boolean rule91Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 16;
    }

    /** CURREN_92: amount >= 10000. */
    boolean rule92Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CURREN_93: ratePercent < 14.22. */
    boolean rule93RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("14.22")) < 0;
    }

    /** CURREN_94: limitAmount > 1000. */
    boolean rule94LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CURREN_95: feeAmount > 500. */
    boolean rule95FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CURREN_96: priority > 6. */
    boolean rule96Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 6;
    }

    /** CURREN_97: score < 17. */
    boolean rule97Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 17;
    }
}

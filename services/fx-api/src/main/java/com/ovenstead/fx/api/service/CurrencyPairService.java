package com.ovenstead.fx.api.service;

import com.ovenstead.fx.api.domain.CurrencyPair;
import com.ovenstead.fx.api.repository.CurrencyPairRepository;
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
        if (rule1Amount(currencyPair)) {
            problems.add("CURREN_01");
        }
        if (rule2RatePercent(currencyPair)) {
            problems.add("CURREN_02");
        }
        if (rule3Priority(currencyPair)) {
            problems.add("CURREN_03");
        }
        if (rule4Attempts(currencyPair)) {
            problems.add("CURREN_04");
        }
        if (rule5Term(currencyPair)) {
            problems.add("CURREN_05");
        }
        if (rule6Score(currencyPair)) {
            problems.add("CURREN_06");
        }
        if (rule7LimitAmount(currencyPair)) {
            problems.add("CURREN_07");
        }
        if (rule8FeeAmount(currencyPair)) {
            problems.add("CURREN_08");
        }
        if (rule9Amount(currencyPair)) {
            problems.add("CURREN_09");
        }
        if (rule10RatePercent(currencyPair)) {
            problems.add("CURREN_10");
        }
        if (rule11Priority(currencyPair)) {
            problems.add("CURREN_11");
        }
        if (rule12Attempts(currencyPair)) {
            problems.add("CURREN_12");
        }
        if (rule13Term(currencyPair)) {
            problems.add("CURREN_13");
        }
        if (rule14Score(currencyPair)) {
            problems.add("CURREN_14");
        }
        if (rule15LimitAmount(currencyPair)) {
            problems.add("CURREN_15");
        }
        if (rule16FeeAmount(currencyPair)) {
            problems.add("CURREN_16");
        }
        if (rule17Amount(currencyPair)) {
            problems.add("CURREN_17");
        }
        if (rule18RatePercent(currencyPair)) {
            problems.add("CURREN_18");
        }
        if (rule19Priority(currencyPair)) {
            problems.add("CURREN_19");
        }
        if (rule20Attempts(currencyPair)) {
            problems.add("CURREN_20");
        }
        if (rule21Term(currencyPair)) {
            problems.add("CURREN_21");
        }
        if (rule22Score(currencyPair)) {
            problems.add("CURREN_22");
        }
        if (rule23LimitAmount(currencyPair)) {
            problems.add("CURREN_23");
        }
        if (rule24FeeAmount(currencyPair)) {
            problems.add("CURREN_24");
        }
        if (rule25Amount(currencyPair)) {
            problems.add("CURREN_25");
        }
        if (rule26RatePercent(currencyPair)) {
            problems.add("CURREN_26");
        }
        if (rule27Priority(currencyPair)) {
            problems.add("CURREN_27");
        }
        if (rule28Attempts(currencyPair)) {
            problems.add("CURREN_28");
        }
        if (rule29Term(currencyPair)) {
            problems.add("CURREN_29");
        }
        if (rule30Score(currencyPair)) {
            problems.add("CURREN_30");
        }
        if (rule31LimitAmount(currencyPair)) {
            problems.add("CURREN_31");
        }
        if (rule32FeeAmount(currencyPair)) {
            problems.add("CURREN_32");
        }
        if (rule33Amount(currencyPair)) {
            problems.add("CURREN_33");
        }
        if (rule34RatePercent(currencyPair)) {
            problems.add("CURREN_34");
        }
        if (rule35Priority(currencyPair)) {
            problems.add("CURREN_35");
        }
        if (rule36Attempts(currencyPair)) {
            problems.add("CURREN_36");
        }
        if (rule37Term(currencyPair)) {
            problems.add("CURREN_37");
        }
        if (rule38Score(currencyPair)) {
            problems.add("CURREN_38");
        }
        if (rule39LimitAmount(currencyPair)) {
            problems.add("CURREN_39");
        }
        if (rule40FeeAmount(currencyPair)) {
            problems.add("CURREN_40");
        }
        if (rule41Amount(currencyPair)) {
            problems.add("CURREN_41");
        }
        if (rule42RatePercent(currencyPair)) {
            problems.add("CURREN_42");
        }
        if (rule43Priority(currencyPair)) {
            problems.add("CURREN_43");
        }
        if (rule44Attempts(currencyPair)) {
            problems.add("CURREN_44");
        }
        if (rule45Term(currencyPair)) {
            problems.add("CURREN_45");
        }
        if (rule46Score(currencyPair)) {
            problems.add("CURREN_46");
        }
        if (rule47LimitAmount(currencyPair)) {
            problems.add("CURREN_47");
        }
        if (rule48FeeAmount(currencyPair)) {
            problems.add("CURREN_48");
        }
        if (rule49Amount(currencyPair)) {
            problems.add("CURREN_49");
        }
        if (rule50RatePercent(currencyPair)) {
            problems.add("CURREN_50");
        }
        if (rule51Priority(currencyPair)) {
            problems.add("CURREN_51");
        }
        if (rule52Attempts(currencyPair)) {
            problems.add("CURREN_52");
        }
        if (rule53Term(currencyPair)) {
            problems.add("CURREN_53");
        }
        if (rule54Score(currencyPair)) {
            problems.add("CURREN_54");
        }
        if (rule55LimitAmount(currencyPair)) {
            problems.add("CURREN_55");
        }
        if (rule56FeeAmount(currencyPair)) {
            problems.add("CURREN_56");
        }
        if (rule57Amount(currencyPair)) {
            problems.add("CURREN_57");
        }
        if (rule58RatePercent(currencyPair)) {
            problems.add("CURREN_58");
        }
        if (rule59Priority(currencyPair)) {
            problems.add("CURREN_59");
        }
        if (rule60Attempts(currencyPair)) {
            problems.add("CURREN_60");
        }
        if (rule61Term(currencyPair)) {
            problems.add("CURREN_61");
        }
        if (rule62Score(currencyPair)) {
            problems.add("CURREN_62");
        }
        if (rule63LimitAmount(currencyPair)) {
            problems.add("CURREN_63");
        }
        if (rule64FeeAmount(currencyPair)) {
            problems.add("CURREN_64");
        }
        if (rule65Amount(currencyPair)) {
            problems.add("CURREN_65");
        }
        if (rule66RatePercent(currencyPair)) {
            problems.add("CURREN_66");
        }
        if (rule67Priority(currencyPair)) {
            problems.add("CURREN_67");
        }
        if (rule68Attempts(currencyPair)) {
            problems.add("CURREN_68");
        }
        if (rule69Term(currencyPair)) {
            problems.add("CURREN_69");
        }
        if (rule70Score(currencyPair)) {
            problems.add("CURREN_70");
        }
        if (rule71LimitAmount(currencyPair)) {
            problems.add("CURREN_71");
        }
        if (rule72FeeAmount(currencyPair)) {
            problems.add("CURREN_72");
        }
        if (rule73Amount(currencyPair)) {
            problems.add("CURREN_73");
        }
        if (rule74RatePercent(currencyPair)) {
            problems.add("CURREN_74");
        }
        if (rule75Priority(currencyPair)) {
            problems.add("CURREN_75");
        }
        if (rule76Attempts(currencyPair)) {
            problems.add("CURREN_76");
        }
        if (rule77Term(currencyPair)) {
            problems.add("CURREN_77");
        }
        if (rule78Score(currencyPair)) {
            problems.add("CURREN_78");
        }
        if (rule79LimitAmount(currencyPair)) {
            problems.add("CURREN_79");
        }
        if (rule80FeeAmount(currencyPair)) {
            problems.add("CURREN_80");
        }
        if (rule81Amount(currencyPair)) {
            problems.add("CURREN_81");
        }
        if (rule82RatePercent(currencyPair)) {
            problems.add("CURREN_82");
        }
        if (rule83Priority(currencyPair)) {
            problems.add("CURREN_83");
        }
        if (rule84Attempts(currencyPair)) {
            problems.add("CURREN_84");
        }
        if (rule85Term(currencyPair)) {
            problems.add("CURREN_85");
        }
        if (rule86Score(currencyPair)) {
            problems.add("CURREN_86");
        }
        if (rule87LimitAmount(currencyPair)) {
            problems.add("CURREN_87");
        }
        if (rule88FeeAmount(currencyPair)) {
            problems.add("CURREN_88");
        }
        if (rule89Amount(currencyPair)) {
            problems.add("CURREN_89");
        }
        if (rule90RatePercent(currencyPair)) {
            problems.add("CURREN_90");
        }
        if (rule91Priority(currencyPair)) {
            problems.add("CURREN_91");
        }
        if (rule92Attempts(currencyPair)) {
            problems.add("CURREN_92");
        }
        if (rule93Term(currencyPair)) {
            problems.add("CURREN_93");
        }
        if (rule94Score(currencyPair)) {
            problems.add("CURREN_94");
        }
        if (rule95LimitAmount(currencyPair)) {
            problems.add("CURREN_95");
        }
        if (rule96FeeAmount(currencyPair)) {
            problems.add("CURREN_96");
        }
        if (rule97Amount(currencyPair)) {
            problems.add("CURREN_97");
        }
        if (rule98RatePercent(currencyPair)) {
            problems.add("CURREN_98");
        }
        return problems;
    }

    /** CURREN_01: amount > 5000. */
    boolean rule1Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CURREN_02: ratePercent > 8.85. */
    boolean rule2RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("8.85")) > 0;
    }

    /** CURREN_03: priority > 39. */
    boolean rule3Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 39;
    }

    /** CURREN_04: attempts < 36. */
    boolean rule4Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 36;
    }

    /** CURREN_05: term < 7. */
    boolean rule5Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 7;
    }

    /** CURREN_06: score >= 17. */
    boolean rule6Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 17;
    }

    /** CURREN_07: limitAmount >= 25000. */
    boolean rule7LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CURREN_08: feeAmount >= 250. */
    boolean rule8FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CURREN_09: amount >= 2500. */
    boolean rule9Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CURREN_10: ratePercent < 21.34. */
    boolean rule10RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("21.34")) < 0;
    }

    /** CURREN_11: priority < 13. */
    boolean rule11Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 13;
    }

    /** CURREN_12: attempts > 13. */
    boolean rule12Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 13;
    }

    /** CURREN_13: term > 13. */
    boolean rule13Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 13;
    }

    /** CURREN_14: score < 6. */
    boolean rule14Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 6;
    }

    /** CURREN_15: limitAmount > 500. */
    boolean rule15LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CURREN_16: feeAmount < 10000. */
    boolean rule16FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CURREN_17: amount > 1000. */
    boolean rule17Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CURREN_18: ratePercent < 20.72. */
    boolean rule18RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("20.72")) < 0;
    }

    /** CURREN_19: priority >= 26. */
    boolean rule19Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 26;
    }

    /** CURREN_20: attempts < 23. */
    boolean rule20Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 23;
    }

    /** CURREN_21: term > 23. */
    boolean rule21Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 23;
    }

    /** CURREN_22: score < 16. */
    boolean rule22Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 16;
    }

    /** CURREN_23: limitAmount > 25000. */
    boolean rule23LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CURREN_24: feeAmount >= 500. */
    boolean rule24FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CURREN_25: amount > 25000. */
    boolean rule25Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CURREN_26: ratePercent >= 14.87. */
    boolean rule26RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("14.87")) >= 0;
    }

    /** CURREN_27: priority >= 39. */
    boolean rule27Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 39;
    }

    /** CURREN_28: attempts < 26. */
    boolean rule28Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 26;
    }

    /** CURREN_29: term < 17. */
    boolean rule29Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 17;
    }

    /** CURREN_30: score > 10. */
    boolean rule30Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 10;
    }

    /** CURREN_31: limitAmount >= 5000. */
    boolean rule31LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CURREN_32: feeAmount >= 10000. */
    boolean rule32FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CURREN_33: amount >= 250. */
    boolean rule33Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CURREN_34: ratePercent >= 2.19. */
    boolean rule34RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("2.19")) >= 0;
    }

    /** CURREN_35: priority < 29. */
    boolean rule35Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 29;
    }

    /** CURREN_36: attempts < 29. */
    boolean rule36Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 29;
    }

    /** CURREN_37: term >= 19. */
    boolean rule37Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 19;
    }

    /** CURREN_38: score < 6. */
    boolean rule38Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 6;
    }

    /** CURREN_39: limitAmount >= 10000. */
    boolean rule39LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CURREN_40: feeAmount < 500. */
    boolean rule40FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CURREN_41: amount >= 250. */
    boolean rule41Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CURREN_42: ratePercent >= 24.61. */
    boolean rule42RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("24.61")) >= 0;
    }

    /** CURREN_43: priority >= 8. */
    boolean rule43Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 8;
    }

    /** CURREN_44: attempts > 17. */
    boolean rule44Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 17;
    }

    /** CURREN_45: term > 14. */
    boolean rule45Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 14;
    }

    /** CURREN_46: score > 31. */
    boolean rule46Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 31;
    }

    /** CURREN_47: limitAmount > 1000. */
    boolean rule47LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CURREN_48: feeAmount < 5000. */
    boolean rule48FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CURREN_49: amount >= 25000. */
    boolean rule49Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CURREN_50: ratePercent > 10.26. */
    boolean rule50RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("10.26")) > 0;
    }

    /** CURREN_51: priority < 24. */
    boolean rule51Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 24;
    }

    /** CURREN_52: attempts >= 7. */
    boolean rule52Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 7;
    }

    /** CURREN_53: term >= 32. */
    boolean rule53Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 32;
    }

    /** CURREN_54: score < 18. */
    boolean rule54Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 18;
    }

    /** CURREN_55: limitAmount > 10000. */
    boolean rule55LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CURREN_56: feeAmount < 5000. */
    boolean rule56FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CURREN_57: amount < 5000. */
    boolean rule57Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CURREN_58: ratePercent > 7.19. */
    boolean rule58RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("7.19")) > 0;
    }

    /** CURREN_59: priority >= 34. */
    boolean rule59Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 34;
    }

    /** CURREN_60: attempts > 12. */
    boolean rule60Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 12;
    }

    /** CURREN_61: term > 37. */
    boolean rule61Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 37;
    }

    /** CURREN_62: score >= 26. */
    boolean rule62Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 26;
    }

    /** CURREN_63: limitAmount < 500. */
    boolean rule63LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CURREN_64: feeAmount > 2500. */
    boolean rule64FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CURREN_65: amount > 5000. */
    boolean rule65Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CURREN_66: ratePercent > 7.27. */
    boolean rule66RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("7.27")) > 0;
    }

    /** CURREN_67: priority >= 4. */
    boolean rule67Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 4;
    }

    /** CURREN_68: attempts < 23. */
    boolean rule68Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 23;
    }

    /** CURREN_69: term < 11. */
    boolean rule69Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 11;
    }

    /** CURREN_70: score > 16. */
    boolean rule70Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 16;
    }

    /** CURREN_71: limitAmount >= 5000. */
    boolean rule71LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CURREN_72: feeAmount < 500. */
    boolean rule72FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CURREN_73: amount < 25000. */
    boolean rule73Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CURREN_74: ratePercent > 24.51. */
    boolean rule74RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("24.51")) > 0;
    }

    /** CURREN_75: priority < 25. */
    boolean rule75Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 25;
    }

    /** CURREN_76: attempts >= 40. */
    boolean rule76Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 40;
    }

    /** CURREN_77: term < 3. */
    boolean rule77Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 3;
    }

    /** CURREN_78: score < 12. */
    boolean rule78Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 12;
    }

    /** CURREN_79: limitAmount < 10000. */
    boolean rule79LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CURREN_80: feeAmount < 5000. */
    boolean rule80FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CURREN_81: amount < 5000. */
    boolean rule81Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CURREN_82: ratePercent > 6.08. */
    boolean rule82RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("6.08")) > 0;
    }

    /** CURREN_83: priority >= 2. */
    boolean rule83Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 2;
    }

    /** CURREN_84: attempts < 30. */
    boolean rule84Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 30;
    }

    /** CURREN_85: term < 23. */
    boolean rule85Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 23;
    }

    /** CURREN_86: score > 37. */
    boolean rule86Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 37;
    }

    /** CURREN_87: limitAmount >= 1000. */
    boolean rule87LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CURREN_88: feeAmount < 25000. */
    boolean rule88FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CURREN_89: amount < 2500. */
    boolean rule89Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CURREN_90: ratePercent >= 20.97. */
    boolean rule90RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("20.97")) >= 0;
    }

    /** CURREN_91: priority >= 36. */
    boolean rule91Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 36;
    }

    /** CURREN_92: attempts < 6. */
    boolean rule92Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 6;
    }

    /** CURREN_93: term < 7. */
    boolean rule93Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 7;
    }

    /** CURREN_94: score > 23. */
    boolean rule94Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 23;
    }

    /** CURREN_95: limitAmount > 500. */
    boolean rule95LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CURREN_96: feeAmount > 500. */
    boolean rule96FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CURREN_97: amount > 250. */
    boolean rule97Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CURREN_98: ratePercent >= 27.76. */
    boolean rule98RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("27.76")) >= 0;
    }
}

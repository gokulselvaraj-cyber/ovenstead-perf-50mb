package com.ovenstead.fx.insights2.service;

import com.ovenstead.fx.insights2.domain.CurrencyPair;
import com.ovenstead.fx.insights2.repository.CurrencyPairRepository;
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
        if (rule1Priority(currencyPair)) {
            problems.add("CURREN_01");
        }
        if (rule2RatePercent(currencyPair)) {
            problems.add("CURREN_02");
        }
        if (rule3LimitAmount(currencyPair)) {
            problems.add("CURREN_03");
        }
        if (rule4Amount(currencyPair)) {
            problems.add("CURREN_04");
        }
        if (rule5Score(currencyPair)) {
            problems.add("CURREN_05");
        }
        if (rule6FeeAmount(currencyPair)) {
            problems.add("CURREN_06");
        }
        if (rule7Term(currencyPair)) {
            problems.add("CURREN_07");
        }
        if (rule8Attempts(currencyPair)) {
            problems.add("CURREN_08");
        }
        if (rule9Priority(currencyPair)) {
            problems.add("CURREN_09");
        }
        if (rule10RatePercent(currencyPair)) {
            problems.add("CURREN_10");
        }
        if (rule11LimitAmount(currencyPair)) {
            problems.add("CURREN_11");
        }
        if (rule12Amount(currencyPair)) {
            problems.add("CURREN_12");
        }
        if (rule13Score(currencyPair)) {
            problems.add("CURREN_13");
        }
        if (rule14FeeAmount(currencyPair)) {
            problems.add("CURREN_14");
        }
        if (rule15Term(currencyPair)) {
            problems.add("CURREN_15");
        }
        if (rule16Attempts(currencyPair)) {
            problems.add("CURREN_16");
        }
        if (rule17Priority(currencyPair)) {
            problems.add("CURREN_17");
        }
        if (rule18RatePercent(currencyPair)) {
            problems.add("CURREN_18");
        }
        if (rule19LimitAmount(currencyPair)) {
            problems.add("CURREN_19");
        }
        if (rule20Amount(currencyPair)) {
            problems.add("CURREN_20");
        }
        if (rule21Score(currencyPair)) {
            problems.add("CURREN_21");
        }
        if (rule22FeeAmount(currencyPair)) {
            problems.add("CURREN_22");
        }
        if (rule23Term(currencyPair)) {
            problems.add("CURREN_23");
        }
        if (rule24Attempts(currencyPair)) {
            problems.add("CURREN_24");
        }
        if (rule25Priority(currencyPair)) {
            problems.add("CURREN_25");
        }
        if (rule26RatePercent(currencyPair)) {
            problems.add("CURREN_26");
        }
        if (rule27LimitAmount(currencyPair)) {
            problems.add("CURREN_27");
        }
        if (rule28Amount(currencyPair)) {
            problems.add("CURREN_28");
        }
        if (rule29Score(currencyPair)) {
            problems.add("CURREN_29");
        }
        if (rule30FeeAmount(currencyPair)) {
            problems.add("CURREN_30");
        }
        if (rule31Term(currencyPair)) {
            problems.add("CURREN_31");
        }
        if (rule32Attempts(currencyPair)) {
            problems.add("CURREN_32");
        }
        if (rule33Priority(currencyPair)) {
            problems.add("CURREN_33");
        }
        if (rule34RatePercent(currencyPair)) {
            problems.add("CURREN_34");
        }
        if (rule35LimitAmount(currencyPair)) {
            problems.add("CURREN_35");
        }
        if (rule36Amount(currencyPair)) {
            problems.add("CURREN_36");
        }
        if (rule37Score(currencyPair)) {
            problems.add("CURREN_37");
        }
        if (rule38FeeAmount(currencyPair)) {
            problems.add("CURREN_38");
        }
        if (rule39Term(currencyPair)) {
            problems.add("CURREN_39");
        }
        if (rule40Attempts(currencyPair)) {
            problems.add("CURREN_40");
        }
        if (rule41Priority(currencyPair)) {
            problems.add("CURREN_41");
        }
        if (rule42RatePercent(currencyPair)) {
            problems.add("CURREN_42");
        }
        if (rule43LimitAmount(currencyPair)) {
            problems.add("CURREN_43");
        }
        if (rule44Amount(currencyPair)) {
            problems.add("CURREN_44");
        }
        if (rule45Score(currencyPair)) {
            problems.add("CURREN_45");
        }
        if (rule46FeeAmount(currencyPair)) {
            problems.add("CURREN_46");
        }
        if (rule47Term(currencyPair)) {
            problems.add("CURREN_47");
        }
        if (rule48Attempts(currencyPair)) {
            problems.add("CURREN_48");
        }
        if (rule49Priority(currencyPair)) {
            problems.add("CURREN_49");
        }
        if (rule50RatePercent(currencyPair)) {
            problems.add("CURREN_50");
        }
        if (rule51LimitAmount(currencyPair)) {
            problems.add("CURREN_51");
        }
        if (rule52Amount(currencyPair)) {
            problems.add("CURREN_52");
        }
        if (rule53Score(currencyPair)) {
            problems.add("CURREN_53");
        }
        if (rule54FeeAmount(currencyPair)) {
            problems.add("CURREN_54");
        }
        if (rule55Term(currencyPair)) {
            problems.add("CURREN_55");
        }
        if (rule56Attempts(currencyPair)) {
            problems.add("CURREN_56");
        }
        if (rule57Priority(currencyPair)) {
            problems.add("CURREN_57");
        }
        if (rule58RatePercent(currencyPair)) {
            problems.add("CURREN_58");
        }
        if (rule59LimitAmount(currencyPair)) {
            problems.add("CURREN_59");
        }
        if (rule60Amount(currencyPair)) {
            problems.add("CURREN_60");
        }
        if (rule61Score(currencyPair)) {
            problems.add("CURREN_61");
        }
        if (rule62FeeAmount(currencyPair)) {
            problems.add("CURREN_62");
        }
        if (rule63Term(currencyPair)) {
            problems.add("CURREN_63");
        }
        if (rule64Attempts(currencyPair)) {
            problems.add("CURREN_64");
        }
        if (rule65Priority(currencyPair)) {
            problems.add("CURREN_65");
        }
        if (rule66RatePercent(currencyPair)) {
            problems.add("CURREN_66");
        }
        if (rule67LimitAmount(currencyPair)) {
            problems.add("CURREN_67");
        }
        if (rule68Amount(currencyPair)) {
            problems.add("CURREN_68");
        }
        if (rule69Score(currencyPair)) {
            problems.add("CURREN_69");
        }
        if (rule70FeeAmount(currencyPair)) {
            problems.add("CURREN_70");
        }
        if (rule71Term(currencyPair)) {
            problems.add("CURREN_71");
        }
        if (rule72Attempts(currencyPair)) {
            problems.add("CURREN_72");
        }
        if (rule73Priority(currencyPair)) {
            problems.add("CURREN_73");
        }
        if (rule74RatePercent(currencyPair)) {
            problems.add("CURREN_74");
        }
        if (rule75LimitAmount(currencyPair)) {
            problems.add("CURREN_75");
        }
        if (rule76Amount(currencyPair)) {
            problems.add("CURREN_76");
        }
        if (rule77Score(currencyPair)) {
            problems.add("CURREN_77");
        }
        if (rule78FeeAmount(currencyPair)) {
            problems.add("CURREN_78");
        }
        if (rule79Term(currencyPair)) {
            problems.add("CURREN_79");
        }
        if (rule80Attempts(currencyPair)) {
            problems.add("CURREN_80");
        }
        if (rule81Priority(currencyPair)) {
            problems.add("CURREN_81");
        }
        if (rule82RatePercent(currencyPair)) {
            problems.add("CURREN_82");
        }
        if (rule83LimitAmount(currencyPair)) {
            problems.add("CURREN_83");
        }
        if (rule84Amount(currencyPair)) {
            problems.add("CURREN_84");
        }
        if (rule85Score(currencyPair)) {
            problems.add("CURREN_85");
        }
        if (rule86FeeAmount(currencyPair)) {
            problems.add("CURREN_86");
        }
        if (rule87Term(currencyPair)) {
            problems.add("CURREN_87");
        }
        if (rule88Attempts(currencyPair)) {
            problems.add("CURREN_88");
        }
        if (rule89Priority(currencyPair)) {
            problems.add("CURREN_89");
        }
        if (rule90RatePercent(currencyPair)) {
            problems.add("CURREN_90");
        }
        if (rule91LimitAmount(currencyPair)) {
            problems.add("CURREN_91");
        }
        if (rule92Amount(currencyPair)) {
            problems.add("CURREN_92");
        }
        if (rule93Score(currencyPair)) {
            problems.add("CURREN_93");
        }
        if (rule94FeeAmount(currencyPair)) {
            problems.add("CURREN_94");
        }
        if (rule95Term(currencyPair)) {
            problems.add("CURREN_95");
        }
        if (rule96Attempts(currencyPair)) {
            problems.add("CURREN_96");
        }
        if (rule97Priority(currencyPair)) {
            problems.add("CURREN_97");
        }
        return problems;
    }

    /** CURREN_01: priority > 9. */
    boolean rule1Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 9;
    }

    /** CURREN_02: ratePercent >= 19.99. */
    boolean rule2RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("19.99")) >= 0;
    }

    /** CURREN_03: limitAmount > 500. */
    boolean rule3LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CURREN_04: amount > 5000. */
    boolean rule4Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CURREN_05: score >= 16. */
    boolean rule5Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 16;
    }

    /** CURREN_06: feeAmount > 5000. */
    boolean rule6FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CURREN_07: term >= 12. */
    boolean rule7Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 12;
    }

    /** CURREN_08: attempts >= 32. */
    boolean rule8Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 32;
    }

    /** CURREN_09: priority > 12. */
    boolean rule9Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 12;
    }

    /** CURREN_10: ratePercent >= 10.13. */
    boolean rule10RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("10.13")) >= 0;
    }

    /** CURREN_11: limitAmount >= 25000. */
    boolean rule11LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CURREN_12: amount >= 25000. */
    boolean rule12Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CURREN_13: score > 8. */
    boolean rule13Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 8;
    }

    /** CURREN_14: feeAmount < 500. */
    boolean rule14FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CURREN_15: term > 15. */
    boolean rule15Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 15;
    }

    /** CURREN_16: attempts >= 4. */
    boolean rule16Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 4;
    }

    /** CURREN_17: priority < 37. */
    boolean rule17Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 37;
    }

    /** CURREN_18: ratePercent >= 25.48. */
    boolean rule18RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("25.48")) >= 0;
    }

    /** CURREN_19: limitAmount > 25000. */
    boolean rule19LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CURREN_20: amount > 500. */
    boolean rule20Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CURREN_21: score < 7. */
    boolean rule21Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 7;
    }

    /** CURREN_22: feeAmount > 10000. */
    boolean rule22FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CURREN_23: term < 14. */
    boolean rule23Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 14;
    }

    /** CURREN_24: attempts >= 5. */
    boolean rule24Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 5;
    }

    /** CURREN_25: priority >= 36. */
    boolean rule25Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 36;
    }

    /** CURREN_26: ratePercent < 18.86. */
    boolean rule26RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("18.86")) < 0;
    }

    /** CURREN_27: limitAmount >= 1000. */
    boolean rule27LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CURREN_28: amount < 250. */
    boolean rule28Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CURREN_29: score < 38. */
    boolean rule29Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 38;
    }

    /** CURREN_30: feeAmount > 25000. */
    boolean rule30FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CURREN_31: term < 25. */
    boolean rule31Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 25;
    }

    /** CURREN_32: attempts >= 36. */
    boolean rule32Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 36;
    }

    /** CURREN_33: priority < 36. */
    boolean rule33Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 36;
    }

    /** CURREN_34: ratePercent > 26.52. */
    boolean rule34RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("26.52")) > 0;
    }

    /** CURREN_35: limitAmount >= 250. */
    boolean rule35LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CURREN_36: amount < 25000. */
    boolean rule36Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CURREN_37: score >= 18. */
    boolean rule37Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 18;
    }

    /** CURREN_38: feeAmount > 1000. */
    boolean rule38FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CURREN_39: term < 9. */
    boolean rule39Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 9;
    }

    /** CURREN_40: attempts >= 17. */
    boolean rule40Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 17;
    }

    /** CURREN_41: priority > 23. */
    boolean rule41Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 23;
    }

    /** CURREN_42: ratePercent >= 15.18. */
    boolean rule42RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("15.18")) >= 0;
    }

    /** CURREN_43: limitAmount > 2500. */
    boolean rule43LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CURREN_44: amount > 500. */
    boolean rule44Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CURREN_45: score >= 26. */
    boolean rule45Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 26;
    }

    /** CURREN_46: feeAmount >= 500. */
    boolean rule46FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CURREN_47: term >= 12. */
    boolean rule47Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 12;
    }

    /** CURREN_48: attempts >= 14. */
    boolean rule48Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 14;
    }

    /** CURREN_49: priority >= 38. */
    boolean rule49Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 38;
    }

    /** CURREN_50: ratePercent < 14.22. */
    boolean rule50RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("14.22")) < 0;
    }

    /** CURREN_51: limitAmount > 5000. */
    boolean rule51LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CURREN_52: amount < 2500. */
    boolean rule52Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CURREN_53: score > 7. */
    boolean rule53Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 7;
    }

    /** CURREN_54: feeAmount < 5000. */
    boolean rule54FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CURREN_55: term < 31. */
    boolean rule55Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 31;
    }

    /** CURREN_56: attempts < 32. */
    boolean rule56Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 32;
    }

    /** CURREN_57: priority < 4. */
    boolean rule57Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 4;
    }

    /** CURREN_58: ratePercent > 8.72. */
    boolean rule58RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("8.72")) > 0;
    }

    /** CURREN_59: limitAmount < 500. */
    boolean rule59LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CURREN_60: amount < 250. */
    boolean rule60Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CURREN_61: score < 39. */
    boolean rule61Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 39;
    }

    /** CURREN_62: feeAmount < 1000. */
    boolean rule62FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CURREN_63: term < 32. */
    boolean rule63Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 32;
    }

    /** CURREN_64: attempts < 8. */
    boolean rule64Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 8;
    }

    /** CURREN_65: priority >= 40. */
    boolean rule65Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 40;
    }

    /** CURREN_66: ratePercent > 25.21. */
    boolean rule66RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("25.21")) > 0;
    }

    /** CURREN_67: limitAmount < 500. */
    boolean rule67LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CURREN_68: amount < 2500. */
    boolean rule68Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CURREN_69: score >= 19. */
    boolean rule69Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 19;
    }

    /** CURREN_70: feeAmount > 25000. */
    boolean rule70FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CURREN_71: term < 34. */
    boolean rule71Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 34;
    }

    /** CURREN_72: attempts > 4. */
    boolean rule72Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 4;
    }

    /** CURREN_73: priority < 4. */
    boolean rule73Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 4;
    }

    /** CURREN_74: ratePercent >= 18.55. */
    boolean rule74RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("18.55")) >= 0;
    }

    /** CURREN_75: limitAmount >= 500. */
    boolean rule75LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CURREN_76: amount > 2500. */
    boolean rule76Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CURREN_77: score > 2. */
    boolean rule77Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 2;
    }

    /** CURREN_78: feeAmount < 10000. */
    boolean rule78FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CURREN_79: term < 3. */
    boolean rule79Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 3;
    }

    /** CURREN_80: attempts > 16. */
    boolean rule80Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 16;
    }

    /** CURREN_81: priority >= 23. */
    boolean rule81Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 23;
    }

    /** CURREN_82: ratePercent >= 13.48. */
    boolean rule82RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("13.48")) >= 0;
    }

    /** CURREN_83: limitAmount > 10000. */
    boolean rule83LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CURREN_84: amount < 10000. */
    boolean rule84Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CURREN_85: score > 37. */
    boolean rule85Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 37;
    }

    /** CURREN_86: feeAmount >= 500. */
    boolean rule86FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CURREN_87: term >= 24. */
    boolean rule87Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 24;
    }

    /** CURREN_88: attempts >= 3. */
    boolean rule88Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 3;
    }

    /** CURREN_89: priority >= 22. */
    boolean rule89Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 22;
    }

    /** CURREN_90: ratePercent < 6.79. */
    boolean rule90RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("6.79")) < 0;
    }

    /** CURREN_91: limitAmount >= 10000. */
    boolean rule91LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CURREN_92: amount >= 25000. */
    boolean rule92Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CURREN_93: score < 37. */
    boolean rule93Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 37;
    }

    /** CURREN_94: feeAmount > 500. */
    boolean rule94FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CURREN_95: term >= 5. */
    boolean rule95Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 5;
    }

    /** CURREN_96: attempts > 39. */
    boolean rule96Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 39;
    }

    /** CURREN_97: priority < 35. */
    boolean rule97Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 35;
    }
}

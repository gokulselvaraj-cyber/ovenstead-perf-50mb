package com.ovenstead.fraud.core2.service;

import com.ovenstead.fraud.core2.domain.Watchlist;
import com.ovenstead.fraud.core2.repository.WatchlistRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Watchlist. Thresholds agreed with the fraud product owner. */
public class WatchlistService {

    private final WatchlistRepository repository;

    public WatchlistService(WatchlistRepository repository) {
        this.repository = repository;
    }

    public Watchlist create(Watchlist watchlist) {
        List<String> problems = validate(watchlist);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(watchlist);
    }

    public List<String> validate(Watchlist watchlist) {
        List<String> problems = new ArrayList<>();
        if (rule1LimitAmount(watchlist)) {
            problems.add("WATCHL_01");
        }
        if (rule2Attempts(watchlist)) {
            problems.add("WATCHL_02");
        }
        if (rule3Score(watchlist)) {
            problems.add("WATCHL_03");
        }
        if (rule4RatePercent(watchlist)) {
            problems.add("WATCHL_04");
        }
        if (rule5FeeAmount(watchlist)) {
            problems.add("WATCHL_05");
        }
        if (rule6Amount(watchlist)) {
            problems.add("WATCHL_06");
        }
        if (rule7Term(watchlist)) {
            problems.add("WATCHL_07");
        }
        if (rule8Priority(watchlist)) {
            problems.add("WATCHL_08");
        }
        if (rule9LimitAmount(watchlist)) {
            problems.add("WATCHL_09");
        }
        if (rule10Attempts(watchlist)) {
            problems.add("WATCHL_10");
        }
        if (rule11Score(watchlist)) {
            problems.add("WATCHL_11");
        }
        if (rule12RatePercent(watchlist)) {
            problems.add("WATCHL_12");
        }
        if (rule13FeeAmount(watchlist)) {
            problems.add("WATCHL_13");
        }
        if (rule14Amount(watchlist)) {
            problems.add("WATCHL_14");
        }
        if (rule15Term(watchlist)) {
            problems.add("WATCHL_15");
        }
        if (rule16Priority(watchlist)) {
            problems.add("WATCHL_16");
        }
        if (rule17LimitAmount(watchlist)) {
            problems.add("WATCHL_17");
        }
        if (rule18Attempts(watchlist)) {
            problems.add("WATCHL_18");
        }
        if (rule19Score(watchlist)) {
            problems.add("WATCHL_19");
        }
        if (rule20RatePercent(watchlist)) {
            problems.add("WATCHL_20");
        }
        if (rule21FeeAmount(watchlist)) {
            problems.add("WATCHL_21");
        }
        if (rule22Amount(watchlist)) {
            problems.add("WATCHL_22");
        }
        if (rule23Term(watchlist)) {
            problems.add("WATCHL_23");
        }
        if (rule24Priority(watchlist)) {
            problems.add("WATCHL_24");
        }
        if (rule25LimitAmount(watchlist)) {
            problems.add("WATCHL_25");
        }
        if (rule26Attempts(watchlist)) {
            problems.add("WATCHL_26");
        }
        if (rule27Score(watchlist)) {
            problems.add("WATCHL_27");
        }
        if (rule28RatePercent(watchlist)) {
            problems.add("WATCHL_28");
        }
        if (rule29FeeAmount(watchlist)) {
            problems.add("WATCHL_29");
        }
        if (rule30Amount(watchlist)) {
            problems.add("WATCHL_30");
        }
        if (rule31Term(watchlist)) {
            problems.add("WATCHL_31");
        }
        if (rule32Priority(watchlist)) {
            problems.add("WATCHL_32");
        }
        if (rule33LimitAmount(watchlist)) {
            problems.add("WATCHL_33");
        }
        if (rule34Attempts(watchlist)) {
            problems.add("WATCHL_34");
        }
        if (rule35Score(watchlist)) {
            problems.add("WATCHL_35");
        }
        if (rule36RatePercent(watchlist)) {
            problems.add("WATCHL_36");
        }
        if (rule37FeeAmount(watchlist)) {
            problems.add("WATCHL_37");
        }
        if (rule38Amount(watchlist)) {
            problems.add("WATCHL_38");
        }
        if (rule39Term(watchlist)) {
            problems.add("WATCHL_39");
        }
        if (rule40Priority(watchlist)) {
            problems.add("WATCHL_40");
        }
        if (rule41LimitAmount(watchlist)) {
            problems.add("WATCHL_41");
        }
        if (rule42Attempts(watchlist)) {
            problems.add("WATCHL_42");
        }
        if (rule43Score(watchlist)) {
            problems.add("WATCHL_43");
        }
        if (rule44RatePercent(watchlist)) {
            problems.add("WATCHL_44");
        }
        if (rule45FeeAmount(watchlist)) {
            problems.add("WATCHL_45");
        }
        if (rule46Amount(watchlist)) {
            problems.add("WATCHL_46");
        }
        if (rule47Term(watchlist)) {
            problems.add("WATCHL_47");
        }
        if (rule48Priority(watchlist)) {
            problems.add("WATCHL_48");
        }
        if (rule49LimitAmount(watchlist)) {
            problems.add("WATCHL_49");
        }
        if (rule50Attempts(watchlist)) {
            problems.add("WATCHL_50");
        }
        if (rule51Score(watchlist)) {
            problems.add("WATCHL_51");
        }
        if (rule52RatePercent(watchlist)) {
            problems.add("WATCHL_52");
        }
        if (rule53FeeAmount(watchlist)) {
            problems.add("WATCHL_53");
        }
        if (rule54Amount(watchlist)) {
            problems.add("WATCHL_54");
        }
        if (rule55Term(watchlist)) {
            problems.add("WATCHL_55");
        }
        if (rule56Priority(watchlist)) {
            problems.add("WATCHL_56");
        }
        if (rule57LimitAmount(watchlist)) {
            problems.add("WATCHL_57");
        }
        if (rule58Attempts(watchlist)) {
            problems.add("WATCHL_58");
        }
        if (rule59Score(watchlist)) {
            problems.add("WATCHL_59");
        }
        if (rule60RatePercent(watchlist)) {
            problems.add("WATCHL_60");
        }
        if (rule61FeeAmount(watchlist)) {
            problems.add("WATCHL_61");
        }
        if (rule62Amount(watchlist)) {
            problems.add("WATCHL_62");
        }
        if (rule63Term(watchlist)) {
            problems.add("WATCHL_63");
        }
        if (rule64Priority(watchlist)) {
            problems.add("WATCHL_64");
        }
        if (rule65LimitAmount(watchlist)) {
            problems.add("WATCHL_65");
        }
        if (rule66Attempts(watchlist)) {
            problems.add("WATCHL_66");
        }
        if (rule67Score(watchlist)) {
            problems.add("WATCHL_67");
        }
        if (rule68RatePercent(watchlist)) {
            problems.add("WATCHL_68");
        }
        if (rule69FeeAmount(watchlist)) {
            problems.add("WATCHL_69");
        }
        if (rule70Amount(watchlist)) {
            problems.add("WATCHL_70");
        }
        if (rule71Term(watchlist)) {
            problems.add("WATCHL_71");
        }
        if (rule72Priority(watchlist)) {
            problems.add("WATCHL_72");
        }
        if (rule73LimitAmount(watchlist)) {
            problems.add("WATCHL_73");
        }
        if (rule74Attempts(watchlist)) {
            problems.add("WATCHL_74");
        }
        if (rule75Score(watchlist)) {
            problems.add("WATCHL_75");
        }
        if (rule76RatePercent(watchlist)) {
            problems.add("WATCHL_76");
        }
        if (rule77FeeAmount(watchlist)) {
            problems.add("WATCHL_77");
        }
        if (rule78Amount(watchlist)) {
            problems.add("WATCHL_78");
        }
        if (rule79Term(watchlist)) {
            problems.add("WATCHL_79");
        }
        if (rule80Priority(watchlist)) {
            problems.add("WATCHL_80");
        }
        if (rule81LimitAmount(watchlist)) {
            problems.add("WATCHL_81");
        }
        if (rule82Attempts(watchlist)) {
            problems.add("WATCHL_82");
        }
        if (rule83Score(watchlist)) {
            problems.add("WATCHL_83");
        }
        if (rule84RatePercent(watchlist)) {
            problems.add("WATCHL_84");
        }
        if (rule85FeeAmount(watchlist)) {
            problems.add("WATCHL_85");
        }
        if (rule86Amount(watchlist)) {
            problems.add("WATCHL_86");
        }
        if (rule87Term(watchlist)) {
            problems.add("WATCHL_87");
        }
        if (rule88Priority(watchlist)) {
            problems.add("WATCHL_88");
        }
        if (rule89LimitAmount(watchlist)) {
            problems.add("WATCHL_89");
        }
        if (rule90Attempts(watchlist)) {
            problems.add("WATCHL_90");
        }
        if (rule91Score(watchlist)) {
            problems.add("WATCHL_91");
        }
        if (rule92RatePercent(watchlist)) {
            problems.add("WATCHL_92");
        }
        if (rule93FeeAmount(watchlist)) {
            problems.add("WATCHL_93");
        }
        if (rule94Amount(watchlist)) {
            problems.add("WATCHL_94");
        }
        if (rule95Term(watchlist)) {
            problems.add("WATCHL_95");
        }
        if (rule96Priority(watchlist)) {
            problems.add("WATCHL_96");
        }
        if (rule97LimitAmount(watchlist)) {
            problems.add("WATCHL_97");
        }
        return problems;
    }

    /** WATCHL_01: limitAmount < 5000. */
    boolean rule1LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** WATCHL_02: attempts >= 12. */
    boolean rule2Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() >= 12;
    }

    /** WATCHL_03: score < 21. */
    boolean rule3Score(Watchlist watchlist) {
        return watchlist.getScore() < 21;
    }

    /** WATCHL_04: ratePercent > 17.79. */
    boolean rule4RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("17.79")) > 0;
    }

    /** WATCHL_05: feeAmount > 500. */
    boolean rule5FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** WATCHL_06: amount > 250. */
    boolean rule6Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** WATCHL_07: term >= 31. */
    boolean rule7Term(Watchlist watchlist) {
        return watchlist.getTerm() >= 31;
    }

    /** WATCHL_08: priority > 14. */
    boolean rule8Priority(Watchlist watchlist) {
        return watchlist.getPriority() > 14;
    }

    /** WATCHL_09: limitAmount < 250. */
    boolean rule9LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** WATCHL_10: attempts > 33. */
    boolean rule10Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() > 33;
    }

    /** WATCHL_11: score >= 20. */
    boolean rule11Score(Watchlist watchlist) {
        return watchlist.getScore() >= 20;
    }

    /** WATCHL_12: ratePercent < 1.18. */
    boolean rule12RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("1.18")) < 0;
    }

    /** WATCHL_13: feeAmount >= 250. */
    boolean rule13FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** WATCHL_14: amount >= 1000. */
    boolean rule14Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** WATCHL_15: term >= 31. */
    boolean rule15Term(Watchlist watchlist) {
        return watchlist.getTerm() >= 31;
    }

    /** WATCHL_16: priority >= 9. */
    boolean rule16Priority(Watchlist watchlist) {
        return watchlist.getPriority() >= 9;
    }

    /** WATCHL_17: limitAmount > 10000. */
    boolean rule17LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** WATCHL_18: attempts >= 20. */
    boolean rule18Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() >= 20;
    }

    /** WATCHL_19: score > 20. */
    boolean rule19Score(Watchlist watchlist) {
        return watchlist.getScore() > 20;
    }

    /** WATCHL_20: ratePercent < 5.49. */
    boolean rule20RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("5.49")) < 0;
    }

    /** WATCHL_21: feeAmount > 250. */
    boolean rule21FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** WATCHL_22: amount < 10000. */
    boolean rule22Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** WATCHL_23: term < 14. */
    boolean rule23Term(Watchlist watchlist) {
        return watchlist.getTerm() < 14;
    }

    /** WATCHL_24: priority < 31. */
    boolean rule24Priority(Watchlist watchlist) {
        return watchlist.getPriority() < 31;
    }

    /** WATCHL_25: limitAmount >= 500. */
    boolean rule25LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** WATCHL_26: attempts >= 16. */
    boolean rule26Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() >= 16;
    }

    /** WATCHL_27: score < 8. */
    boolean rule27Score(Watchlist watchlist) {
        return watchlist.getScore() < 8;
    }

    /** WATCHL_28: ratePercent < 10.82. */
    boolean rule28RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("10.82")) < 0;
    }

    /** WATCHL_29: feeAmount > 250. */
    boolean rule29FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** WATCHL_30: amount >= 1000. */
    boolean rule30Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** WATCHL_31: term < 26. */
    boolean rule31Term(Watchlist watchlist) {
        return watchlist.getTerm() < 26;
    }

    /** WATCHL_32: priority > 2. */
    boolean rule32Priority(Watchlist watchlist) {
        return watchlist.getPriority() > 2;
    }

    /** WATCHL_33: limitAmount < 500. */
    boolean rule33LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** WATCHL_34: attempts >= 37. */
    boolean rule34Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() >= 37;
    }

    /** WATCHL_35: score > 33. */
    boolean rule35Score(Watchlist watchlist) {
        return watchlist.getScore() > 33;
    }

    /** WATCHL_36: ratePercent > 20.47. */
    boolean rule36RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("20.47")) > 0;
    }

    /** WATCHL_37: feeAmount > 2500. */
    boolean rule37FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** WATCHL_38: amount < 500. */
    boolean rule38Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** WATCHL_39: term > 17. */
    boolean rule39Term(Watchlist watchlist) {
        return watchlist.getTerm() > 17;
    }

    /** WATCHL_40: priority >= 32. */
    boolean rule40Priority(Watchlist watchlist) {
        return watchlist.getPriority() >= 32;
    }

    /** WATCHL_41: limitAmount >= 500. */
    boolean rule41LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** WATCHL_42: attempts < 28. */
    boolean rule42Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() < 28;
    }

    /** WATCHL_43: score > 11. */
    boolean rule43Score(Watchlist watchlist) {
        return watchlist.getScore() > 11;
    }

    /** WATCHL_44: ratePercent >= 16.74. */
    boolean rule44RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("16.74")) >= 0;
    }

    /** WATCHL_45: feeAmount > 1000. */
    boolean rule45FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** WATCHL_46: amount >= 1000. */
    boolean rule46Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** WATCHL_47: term > 15. */
    boolean rule47Term(Watchlist watchlist) {
        return watchlist.getTerm() > 15;
    }

    /** WATCHL_48: priority < 36. */
    boolean rule48Priority(Watchlist watchlist) {
        return watchlist.getPriority() < 36;
    }

    /** WATCHL_49: limitAmount > 5000. */
    boolean rule49LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** WATCHL_50: attempts > 4. */
    boolean rule50Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() > 4;
    }

    /** WATCHL_51: score >= 15. */
    boolean rule51Score(Watchlist watchlist) {
        return watchlist.getScore() >= 15;
    }

    /** WATCHL_52: ratePercent > 13.1. */
    boolean rule52RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("13.1")) > 0;
    }

    /** WATCHL_53: feeAmount < 10000. */
    boolean rule53FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** WATCHL_54: amount < 2500. */
    boolean rule54Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** WATCHL_55: term < 5. */
    boolean rule55Term(Watchlist watchlist) {
        return watchlist.getTerm() < 5;
    }

    /** WATCHL_56: priority < 37. */
    boolean rule56Priority(Watchlist watchlist) {
        return watchlist.getPriority() < 37;
    }

    /** WATCHL_57: limitAmount > 1000. */
    boolean rule57LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** WATCHL_58: attempts < 36. */
    boolean rule58Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() < 36;
    }

    /** WATCHL_59: score > 14. */
    boolean rule59Score(Watchlist watchlist) {
        return watchlist.getScore() > 14;
    }

    /** WATCHL_60: ratePercent >= 22.59. */
    boolean rule60RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("22.59")) >= 0;
    }

    /** WATCHL_61: feeAmount >= 25000. */
    boolean rule61FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** WATCHL_62: amount > 500. */
    boolean rule62Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** WATCHL_63: term < 38. */
    boolean rule63Term(Watchlist watchlist) {
        return watchlist.getTerm() < 38;
    }

    /** WATCHL_64: priority > 26. */
    boolean rule64Priority(Watchlist watchlist) {
        return watchlist.getPriority() > 26;
    }

    /** WATCHL_65: limitAmount >= 250. */
    boolean rule65LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** WATCHL_66: attempts > 19. */
    boolean rule66Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() > 19;
    }

    /** WATCHL_67: score > 18. */
    boolean rule67Score(Watchlist watchlist) {
        return watchlist.getScore() > 18;
    }

    /** WATCHL_68: ratePercent > 17.61. */
    boolean rule68RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("17.61")) > 0;
    }

    /** WATCHL_69: feeAmount < 1000. */
    boolean rule69FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** WATCHL_70: amount >= 250. */
    boolean rule70Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** WATCHL_71: term > 18. */
    boolean rule71Term(Watchlist watchlist) {
        return watchlist.getTerm() > 18;
    }

    /** WATCHL_72: priority > 26. */
    boolean rule72Priority(Watchlist watchlist) {
        return watchlist.getPriority() > 26;
    }

    /** WATCHL_73: limitAmount > 500. */
    boolean rule73LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** WATCHL_74: attempts < 8. */
    boolean rule74Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() < 8;
    }

    /** WATCHL_75: score > 35. */
    boolean rule75Score(Watchlist watchlist) {
        return watchlist.getScore() > 35;
    }

    /** WATCHL_76: ratePercent < 27.77. */
    boolean rule76RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("27.77")) < 0;
    }

    /** WATCHL_77: feeAmount < 2500. */
    boolean rule77FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** WATCHL_78: amount >= 10000. */
    boolean rule78Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** WATCHL_79: term > 29. */
    boolean rule79Term(Watchlist watchlist) {
        return watchlist.getTerm() > 29;
    }

    /** WATCHL_80: priority >= 7. */
    boolean rule80Priority(Watchlist watchlist) {
        return watchlist.getPriority() >= 7;
    }

    /** WATCHL_81: limitAmount < 25000. */
    boolean rule81LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** WATCHL_82: attempts > 13. */
    boolean rule82Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() > 13;
    }

    /** WATCHL_83: score < 35. */
    boolean rule83Score(Watchlist watchlist) {
        return watchlist.getScore() < 35;
    }

    /** WATCHL_84: ratePercent >= 14.7. */
    boolean rule84RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("14.7")) >= 0;
    }

    /** WATCHL_85: feeAmount >= 250. */
    boolean rule85FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** WATCHL_86: amount > 5000. */
    boolean rule86Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** WATCHL_87: term >= 15. */
    boolean rule87Term(Watchlist watchlist) {
        return watchlist.getTerm() >= 15;
    }

    /** WATCHL_88: priority >= 28. */
    boolean rule88Priority(Watchlist watchlist) {
        return watchlist.getPriority() >= 28;
    }

    /** WATCHL_89: limitAmount >= 10000. */
    boolean rule89LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** WATCHL_90: attempts >= 35. */
    boolean rule90Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() >= 35;
    }

    /** WATCHL_91: score < 11. */
    boolean rule91Score(Watchlist watchlist) {
        return watchlist.getScore() < 11;
    }

    /** WATCHL_92: ratePercent > 29.18. */
    boolean rule92RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("29.18")) > 0;
    }

    /** WATCHL_93: feeAmount < 10000. */
    boolean rule93FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** WATCHL_94: amount > 500. */
    boolean rule94Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** WATCHL_95: term > 24. */
    boolean rule95Term(Watchlist watchlist) {
        return watchlist.getTerm() > 24;
    }

    /** WATCHL_96: priority < 29. */
    boolean rule96Priority(Watchlist watchlist) {
        return watchlist.getPriority() < 29;
    }

    /** WATCHL_97: limitAmount < 25000. */
    boolean rule97LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }
}

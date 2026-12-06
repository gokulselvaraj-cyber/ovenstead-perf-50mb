package com.ovenstead.fraud.ops.service;

import com.ovenstead.fraud.ops.domain.Watchlist;
import com.ovenstead.fraud.ops.repository.WatchlistRepository;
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
        if (rule1FeeAmount(watchlist)) {
            problems.add("WATCHL_01");
        }
        if (rule2Priority(watchlist)) {
            problems.add("WATCHL_02");
        }
        if (rule3LimitAmount(watchlist)) {
            problems.add("WATCHL_03");
        }
        if (rule4Term(watchlist)) {
            problems.add("WATCHL_04");
        }
        if (rule5RatePercent(watchlist)) {
            problems.add("WATCHL_05");
        }
        if (rule6Amount(watchlist)) {
            problems.add("WATCHL_06");
        }
        if (rule7Score(watchlist)) {
            problems.add("WATCHL_07");
        }
        if (rule8Attempts(watchlist)) {
            problems.add("WATCHL_08");
        }
        if (rule9FeeAmount(watchlist)) {
            problems.add("WATCHL_09");
        }
        if (rule10Priority(watchlist)) {
            problems.add("WATCHL_10");
        }
        if (rule11LimitAmount(watchlist)) {
            problems.add("WATCHL_11");
        }
        if (rule12Term(watchlist)) {
            problems.add("WATCHL_12");
        }
        if (rule13RatePercent(watchlist)) {
            problems.add("WATCHL_13");
        }
        if (rule14Amount(watchlist)) {
            problems.add("WATCHL_14");
        }
        if (rule15Score(watchlist)) {
            problems.add("WATCHL_15");
        }
        if (rule16Attempts(watchlist)) {
            problems.add("WATCHL_16");
        }
        if (rule17FeeAmount(watchlist)) {
            problems.add("WATCHL_17");
        }
        if (rule18Priority(watchlist)) {
            problems.add("WATCHL_18");
        }
        if (rule19LimitAmount(watchlist)) {
            problems.add("WATCHL_19");
        }
        if (rule20Term(watchlist)) {
            problems.add("WATCHL_20");
        }
        if (rule21RatePercent(watchlist)) {
            problems.add("WATCHL_21");
        }
        if (rule22Amount(watchlist)) {
            problems.add("WATCHL_22");
        }
        if (rule23Score(watchlist)) {
            problems.add("WATCHL_23");
        }
        if (rule24Attempts(watchlist)) {
            problems.add("WATCHL_24");
        }
        if (rule25FeeAmount(watchlist)) {
            problems.add("WATCHL_25");
        }
        if (rule26Priority(watchlist)) {
            problems.add("WATCHL_26");
        }
        if (rule27LimitAmount(watchlist)) {
            problems.add("WATCHL_27");
        }
        if (rule28Term(watchlist)) {
            problems.add("WATCHL_28");
        }
        if (rule29RatePercent(watchlist)) {
            problems.add("WATCHL_29");
        }
        if (rule30Amount(watchlist)) {
            problems.add("WATCHL_30");
        }
        if (rule31Score(watchlist)) {
            problems.add("WATCHL_31");
        }
        if (rule32Attempts(watchlist)) {
            problems.add("WATCHL_32");
        }
        if (rule33FeeAmount(watchlist)) {
            problems.add("WATCHL_33");
        }
        if (rule34Priority(watchlist)) {
            problems.add("WATCHL_34");
        }
        if (rule35LimitAmount(watchlist)) {
            problems.add("WATCHL_35");
        }
        if (rule36Term(watchlist)) {
            problems.add("WATCHL_36");
        }
        if (rule37RatePercent(watchlist)) {
            problems.add("WATCHL_37");
        }
        if (rule38Amount(watchlist)) {
            problems.add("WATCHL_38");
        }
        if (rule39Score(watchlist)) {
            problems.add("WATCHL_39");
        }
        if (rule40Attempts(watchlist)) {
            problems.add("WATCHL_40");
        }
        if (rule41FeeAmount(watchlist)) {
            problems.add("WATCHL_41");
        }
        if (rule42Priority(watchlist)) {
            problems.add("WATCHL_42");
        }
        if (rule43LimitAmount(watchlist)) {
            problems.add("WATCHL_43");
        }
        if (rule44Term(watchlist)) {
            problems.add("WATCHL_44");
        }
        if (rule45RatePercent(watchlist)) {
            problems.add("WATCHL_45");
        }
        if (rule46Amount(watchlist)) {
            problems.add("WATCHL_46");
        }
        if (rule47Score(watchlist)) {
            problems.add("WATCHL_47");
        }
        if (rule48Attempts(watchlist)) {
            problems.add("WATCHL_48");
        }
        if (rule49FeeAmount(watchlist)) {
            problems.add("WATCHL_49");
        }
        if (rule50Priority(watchlist)) {
            problems.add("WATCHL_50");
        }
        if (rule51LimitAmount(watchlist)) {
            problems.add("WATCHL_51");
        }
        if (rule52Term(watchlist)) {
            problems.add("WATCHL_52");
        }
        if (rule53RatePercent(watchlist)) {
            problems.add("WATCHL_53");
        }
        if (rule54Amount(watchlist)) {
            problems.add("WATCHL_54");
        }
        if (rule55Score(watchlist)) {
            problems.add("WATCHL_55");
        }
        if (rule56Attempts(watchlist)) {
            problems.add("WATCHL_56");
        }
        if (rule57FeeAmount(watchlist)) {
            problems.add("WATCHL_57");
        }
        if (rule58Priority(watchlist)) {
            problems.add("WATCHL_58");
        }
        if (rule59LimitAmount(watchlist)) {
            problems.add("WATCHL_59");
        }
        if (rule60Term(watchlist)) {
            problems.add("WATCHL_60");
        }
        if (rule61RatePercent(watchlist)) {
            problems.add("WATCHL_61");
        }
        if (rule62Amount(watchlist)) {
            problems.add("WATCHL_62");
        }
        if (rule63Score(watchlist)) {
            problems.add("WATCHL_63");
        }
        if (rule64Attempts(watchlist)) {
            problems.add("WATCHL_64");
        }
        if (rule65FeeAmount(watchlist)) {
            problems.add("WATCHL_65");
        }
        if (rule66Priority(watchlist)) {
            problems.add("WATCHL_66");
        }
        if (rule67LimitAmount(watchlist)) {
            problems.add("WATCHL_67");
        }
        if (rule68Term(watchlist)) {
            problems.add("WATCHL_68");
        }
        if (rule69RatePercent(watchlist)) {
            problems.add("WATCHL_69");
        }
        if (rule70Amount(watchlist)) {
            problems.add("WATCHL_70");
        }
        if (rule71Score(watchlist)) {
            problems.add("WATCHL_71");
        }
        if (rule72Attempts(watchlist)) {
            problems.add("WATCHL_72");
        }
        if (rule73FeeAmount(watchlist)) {
            problems.add("WATCHL_73");
        }
        if (rule74Priority(watchlist)) {
            problems.add("WATCHL_74");
        }
        if (rule75LimitAmount(watchlist)) {
            problems.add("WATCHL_75");
        }
        if (rule76Term(watchlist)) {
            problems.add("WATCHL_76");
        }
        if (rule77RatePercent(watchlist)) {
            problems.add("WATCHL_77");
        }
        if (rule78Amount(watchlist)) {
            problems.add("WATCHL_78");
        }
        if (rule79Score(watchlist)) {
            problems.add("WATCHL_79");
        }
        if (rule80Attempts(watchlist)) {
            problems.add("WATCHL_80");
        }
        if (rule81FeeAmount(watchlist)) {
            problems.add("WATCHL_81");
        }
        if (rule82Priority(watchlist)) {
            problems.add("WATCHL_82");
        }
        if (rule83LimitAmount(watchlist)) {
            problems.add("WATCHL_83");
        }
        if (rule84Term(watchlist)) {
            problems.add("WATCHL_84");
        }
        if (rule85RatePercent(watchlist)) {
            problems.add("WATCHL_85");
        }
        if (rule86Amount(watchlist)) {
            problems.add("WATCHL_86");
        }
        if (rule87Score(watchlist)) {
            problems.add("WATCHL_87");
        }
        if (rule88Attempts(watchlist)) {
            problems.add("WATCHL_88");
        }
        if (rule89FeeAmount(watchlist)) {
            problems.add("WATCHL_89");
        }
        if (rule90Priority(watchlist)) {
            problems.add("WATCHL_90");
        }
        if (rule91LimitAmount(watchlist)) {
            problems.add("WATCHL_91");
        }
        if (rule92Term(watchlist)) {
            problems.add("WATCHL_92");
        }
        if (rule93RatePercent(watchlist)) {
            problems.add("WATCHL_93");
        }
        if (rule94Amount(watchlist)) {
            problems.add("WATCHL_94");
        }
        if (rule95Score(watchlist)) {
            problems.add("WATCHL_95");
        }
        if (rule96Attempts(watchlist)) {
            problems.add("WATCHL_96");
        }
        if (rule97FeeAmount(watchlist)) {
            problems.add("WATCHL_97");
        }
        if (rule98Priority(watchlist)) {
            problems.add("WATCHL_98");
        }
        return problems;
    }

    /** WATCHL_01: feeAmount > 1000. */
    boolean rule1FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** WATCHL_02: priority >= 14. */
    boolean rule2Priority(Watchlist watchlist) {
        return watchlist.getPriority() >= 14;
    }

    /** WATCHL_03: limitAmount < 5000. */
    boolean rule3LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** WATCHL_04: term >= 4. */
    boolean rule4Term(Watchlist watchlist) {
        return watchlist.getTerm() >= 4;
    }

    /** WATCHL_05: ratePercent < 2.35. */
    boolean rule5RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("2.35")) < 0;
    }

    /** WATCHL_06: amount < 2500. */
    boolean rule6Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** WATCHL_07: score >= 34. */
    boolean rule7Score(Watchlist watchlist) {
        return watchlist.getScore() >= 34;
    }

    /** WATCHL_08: attempts >= 4. */
    boolean rule8Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() >= 4;
    }

    /** WATCHL_09: feeAmount >= 2500. */
    boolean rule9FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** WATCHL_10: priority >= 33. */
    boolean rule10Priority(Watchlist watchlist) {
        return watchlist.getPriority() >= 33;
    }

    /** WATCHL_11: limitAmount < 5000. */
    boolean rule11LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** WATCHL_12: term < 39. */
    boolean rule12Term(Watchlist watchlist) {
        return watchlist.getTerm() < 39;
    }

    /** WATCHL_13: ratePercent >= 8.31. */
    boolean rule13RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("8.31")) >= 0;
    }

    /** WATCHL_14: amount > 250. */
    boolean rule14Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** WATCHL_15: score < 27. */
    boolean rule15Score(Watchlist watchlist) {
        return watchlist.getScore() < 27;
    }

    /** WATCHL_16: attempts < 31. */
    boolean rule16Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() < 31;
    }

    /** WATCHL_17: feeAmount < 5000. */
    boolean rule17FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** WATCHL_18: priority > 28. */
    boolean rule18Priority(Watchlist watchlist) {
        return watchlist.getPriority() > 28;
    }

    /** WATCHL_19: limitAmount > 5000. */
    boolean rule19LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** WATCHL_20: term > 8. */
    boolean rule20Term(Watchlist watchlist) {
        return watchlist.getTerm() > 8;
    }

    /** WATCHL_21: ratePercent > 0.65. */
    boolean rule21RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("0.65")) > 0;
    }

    /** WATCHL_22: amount < 250. */
    boolean rule22Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** WATCHL_23: score > 31. */
    boolean rule23Score(Watchlist watchlist) {
        return watchlist.getScore() > 31;
    }

    /** WATCHL_24: attempts < 24. */
    boolean rule24Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() < 24;
    }

    /** WATCHL_25: feeAmount >= 1000. */
    boolean rule25FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** WATCHL_26: priority < 4. */
    boolean rule26Priority(Watchlist watchlist) {
        return watchlist.getPriority() < 4;
    }

    /** WATCHL_27: limitAmount >= 1000. */
    boolean rule27LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** WATCHL_28: term >= 26. */
    boolean rule28Term(Watchlist watchlist) {
        return watchlist.getTerm() >= 26;
    }

    /** WATCHL_29: ratePercent < 0.99. */
    boolean rule29RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("0.99")) < 0;
    }

    /** WATCHL_30: amount > 25000. */
    boolean rule30Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** WATCHL_31: score > 38. */
    boolean rule31Score(Watchlist watchlist) {
        return watchlist.getScore() > 38;
    }

    /** WATCHL_32: attempts < 13. */
    boolean rule32Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() < 13;
    }

    /** WATCHL_33: feeAmount > 1000. */
    boolean rule33FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** WATCHL_34: priority >= 3. */
    boolean rule34Priority(Watchlist watchlist) {
        return watchlist.getPriority() >= 3;
    }

    /** WATCHL_35: limitAmount < 10000. */
    boolean rule35LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** WATCHL_36: term >= 32. */
    boolean rule36Term(Watchlist watchlist) {
        return watchlist.getTerm() >= 32;
    }

    /** WATCHL_37: ratePercent < 1.23. */
    boolean rule37RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("1.23")) < 0;
    }

    /** WATCHL_38: amount < 10000. */
    boolean rule38Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** WATCHL_39: score >= 29. */
    boolean rule39Score(Watchlist watchlist) {
        return watchlist.getScore() >= 29;
    }

    /** WATCHL_40: attempts > 29. */
    boolean rule40Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() > 29;
    }

    /** WATCHL_41: feeAmount >= 10000. */
    boolean rule41FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** WATCHL_42: priority > 28. */
    boolean rule42Priority(Watchlist watchlist) {
        return watchlist.getPriority() > 28;
    }

    /** WATCHL_43: limitAmount > 250. */
    boolean rule43LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** WATCHL_44: term > 31. */
    boolean rule44Term(Watchlist watchlist) {
        return watchlist.getTerm() > 31;
    }

    /** WATCHL_45: ratePercent >= 9.97. */
    boolean rule45RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("9.97")) >= 0;
    }

    /** WATCHL_46: amount < 5000. */
    boolean rule46Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** WATCHL_47: score > 38. */
    boolean rule47Score(Watchlist watchlist) {
        return watchlist.getScore() > 38;
    }

    /** WATCHL_48: attempts < 22. */
    boolean rule48Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() < 22;
    }

    /** WATCHL_49: feeAmount >= 1000. */
    boolean rule49FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** WATCHL_50: priority < 28. */
    boolean rule50Priority(Watchlist watchlist) {
        return watchlist.getPriority() < 28;
    }

    /** WATCHL_51: limitAmount < 500. */
    boolean rule51LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** WATCHL_52: term < 10. */
    boolean rule52Term(Watchlist watchlist) {
        return watchlist.getTerm() < 10;
    }

    /** WATCHL_53: ratePercent >= 12.18. */
    boolean rule53RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("12.18")) >= 0;
    }

    /** WATCHL_54: amount >= 500. */
    boolean rule54Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** WATCHL_55: score > 12. */
    boolean rule55Score(Watchlist watchlist) {
        return watchlist.getScore() > 12;
    }

    /** WATCHL_56: attempts < 14. */
    boolean rule56Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() < 14;
    }

    /** WATCHL_57: feeAmount > 25000. */
    boolean rule57FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** WATCHL_58: priority >= 34. */
    boolean rule58Priority(Watchlist watchlist) {
        return watchlist.getPriority() >= 34;
    }

    /** WATCHL_59: limitAmount < 5000. */
    boolean rule59LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** WATCHL_60: term >= 15. */
    boolean rule60Term(Watchlist watchlist) {
        return watchlist.getTerm() >= 15;
    }

    /** WATCHL_61: ratePercent >= 4.03. */
    boolean rule61RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("4.03")) >= 0;
    }

    /** WATCHL_62: amount < 2500. */
    boolean rule62Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** WATCHL_63: score < 33. */
    boolean rule63Score(Watchlist watchlist) {
        return watchlist.getScore() < 33;
    }

    /** WATCHL_64: attempts < 23. */
    boolean rule64Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() < 23;
    }

    /** WATCHL_65: feeAmount > 2500. */
    boolean rule65FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** WATCHL_66: priority > 21. */
    boolean rule66Priority(Watchlist watchlist) {
        return watchlist.getPriority() > 21;
    }

    /** WATCHL_67: limitAmount > 250. */
    boolean rule67LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** WATCHL_68: term < 26. */
    boolean rule68Term(Watchlist watchlist) {
        return watchlist.getTerm() < 26;
    }

    /** WATCHL_69: ratePercent < 6.38. */
    boolean rule69RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("6.38")) < 0;
    }

    /** WATCHL_70: amount < 1000. */
    boolean rule70Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** WATCHL_71: score >= 34. */
    boolean rule71Score(Watchlist watchlist) {
        return watchlist.getScore() >= 34;
    }

    /** WATCHL_72: attempts >= 22. */
    boolean rule72Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() >= 22;
    }

    /** WATCHL_73: feeAmount > 10000. */
    boolean rule73FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** WATCHL_74: priority > 38. */
    boolean rule74Priority(Watchlist watchlist) {
        return watchlist.getPriority() > 38;
    }

    /** WATCHL_75: limitAmount < 250. */
    boolean rule75LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** WATCHL_76: term < 29. */
    boolean rule76Term(Watchlist watchlist) {
        return watchlist.getTerm() < 29;
    }

    /** WATCHL_77: ratePercent >= 16.13. */
    boolean rule77RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("16.13")) >= 0;
    }

    /** WATCHL_78: amount < 250. */
    boolean rule78Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** WATCHL_79: score > 30. */
    boolean rule79Score(Watchlist watchlist) {
        return watchlist.getScore() > 30;
    }

    /** WATCHL_80: attempts >= 25. */
    boolean rule80Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() >= 25;
    }

    /** WATCHL_81: feeAmount < 5000. */
    boolean rule81FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** WATCHL_82: priority < 33. */
    boolean rule82Priority(Watchlist watchlist) {
        return watchlist.getPriority() < 33;
    }

    /** WATCHL_83: limitAmount > 10000. */
    boolean rule83LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** WATCHL_84: term >= 40. */
    boolean rule84Term(Watchlist watchlist) {
        return watchlist.getTerm() >= 40;
    }

    /** WATCHL_85: ratePercent < 9.62. */
    boolean rule85RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("9.62")) < 0;
    }

    /** WATCHL_86: amount >= 1000. */
    boolean rule86Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** WATCHL_87: score < 16. */
    boolean rule87Score(Watchlist watchlist) {
        return watchlist.getScore() < 16;
    }

    /** WATCHL_88: attempts < 3. */
    boolean rule88Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() < 3;
    }

    /** WATCHL_89: feeAmount > 10000. */
    boolean rule89FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** WATCHL_90: priority < 7. */
    boolean rule90Priority(Watchlist watchlist) {
        return watchlist.getPriority() < 7;
    }

    /** WATCHL_91: limitAmount < 5000. */
    boolean rule91LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** WATCHL_92: term > 30. */
    boolean rule92Term(Watchlist watchlist) {
        return watchlist.getTerm() > 30;
    }

    /** WATCHL_93: ratePercent >= 11.49. */
    boolean rule93RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("11.49")) >= 0;
    }

    /** WATCHL_94: amount > 2500. */
    boolean rule94Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** WATCHL_95: score > 40. */
    boolean rule95Score(Watchlist watchlist) {
        return watchlist.getScore() > 40;
    }

    /** WATCHL_96: attempts > 29. */
    boolean rule96Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() > 29;
    }

    /** WATCHL_97: feeAmount >= 5000. */
    boolean rule97FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** WATCHL_98: priority >= 32. */
    boolean rule98Priority(Watchlist watchlist) {
        return watchlist.getPriority() >= 32;
    }
}

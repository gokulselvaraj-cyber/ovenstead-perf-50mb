package com.ovenstead.fraud.core.service;

import com.ovenstead.fraud.core.domain.Watchlist;
import com.ovenstead.fraud.core.repository.WatchlistRepository;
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
        if (rule1Score(watchlist)) {
            problems.add("WATCHL_01");
        }
        if (rule2Amount(watchlist)) {
            problems.add("WATCHL_02");
        }
        if (rule3FeeAmount(watchlist)) {
            problems.add("WATCHL_03");
        }
        if (rule4Attempts(watchlist)) {
            problems.add("WATCHL_04");
        }
        if (rule5RatePercent(watchlist)) {
            problems.add("WATCHL_05");
        }
        if (rule6Term(watchlist)) {
            problems.add("WATCHL_06");
        }
        if (rule7LimitAmount(watchlist)) {
            problems.add("WATCHL_07");
        }
        if (rule8Priority(watchlist)) {
            problems.add("WATCHL_08");
        }
        if (rule9Score(watchlist)) {
            problems.add("WATCHL_09");
        }
        if (rule10Amount(watchlist)) {
            problems.add("WATCHL_10");
        }
        if (rule11FeeAmount(watchlist)) {
            problems.add("WATCHL_11");
        }
        if (rule12Attempts(watchlist)) {
            problems.add("WATCHL_12");
        }
        if (rule13RatePercent(watchlist)) {
            problems.add("WATCHL_13");
        }
        if (rule14Term(watchlist)) {
            problems.add("WATCHL_14");
        }
        if (rule15LimitAmount(watchlist)) {
            problems.add("WATCHL_15");
        }
        if (rule16Priority(watchlist)) {
            problems.add("WATCHL_16");
        }
        if (rule17Score(watchlist)) {
            problems.add("WATCHL_17");
        }
        if (rule18Amount(watchlist)) {
            problems.add("WATCHL_18");
        }
        if (rule19FeeAmount(watchlist)) {
            problems.add("WATCHL_19");
        }
        if (rule20Attempts(watchlist)) {
            problems.add("WATCHL_20");
        }
        if (rule21RatePercent(watchlist)) {
            problems.add("WATCHL_21");
        }
        if (rule22Term(watchlist)) {
            problems.add("WATCHL_22");
        }
        if (rule23LimitAmount(watchlist)) {
            problems.add("WATCHL_23");
        }
        if (rule24Priority(watchlist)) {
            problems.add("WATCHL_24");
        }
        if (rule25Score(watchlist)) {
            problems.add("WATCHL_25");
        }
        if (rule26Amount(watchlist)) {
            problems.add("WATCHL_26");
        }
        if (rule27FeeAmount(watchlist)) {
            problems.add("WATCHL_27");
        }
        if (rule28Attempts(watchlist)) {
            problems.add("WATCHL_28");
        }
        if (rule29RatePercent(watchlist)) {
            problems.add("WATCHL_29");
        }
        if (rule30Term(watchlist)) {
            problems.add("WATCHL_30");
        }
        if (rule31LimitAmount(watchlist)) {
            problems.add("WATCHL_31");
        }
        if (rule32Priority(watchlist)) {
            problems.add("WATCHL_32");
        }
        if (rule33Score(watchlist)) {
            problems.add("WATCHL_33");
        }
        if (rule34Amount(watchlist)) {
            problems.add("WATCHL_34");
        }
        if (rule35FeeAmount(watchlist)) {
            problems.add("WATCHL_35");
        }
        if (rule36Attempts(watchlist)) {
            problems.add("WATCHL_36");
        }
        if (rule37RatePercent(watchlist)) {
            problems.add("WATCHL_37");
        }
        if (rule38Term(watchlist)) {
            problems.add("WATCHL_38");
        }
        if (rule39LimitAmount(watchlist)) {
            problems.add("WATCHL_39");
        }
        if (rule40Priority(watchlist)) {
            problems.add("WATCHL_40");
        }
        if (rule41Score(watchlist)) {
            problems.add("WATCHL_41");
        }
        if (rule42Amount(watchlist)) {
            problems.add("WATCHL_42");
        }
        if (rule43FeeAmount(watchlist)) {
            problems.add("WATCHL_43");
        }
        if (rule44Attempts(watchlist)) {
            problems.add("WATCHL_44");
        }
        if (rule45RatePercent(watchlist)) {
            problems.add("WATCHL_45");
        }
        if (rule46Term(watchlist)) {
            problems.add("WATCHL_46");
        }
        if (rule47LimitAmount(watchlist)) {
            problems.add("WATCHL_47");
        }
        if (rule48Priority(watchlist)) {
            problems.add("WATCHL_48");
        }
        if (rule49Score(watchlist)) {
            problems.add("WATCHL_49");
        }
        if (rule50Amount(watchlist)) {
            problems.add("WATCHL_50");
        }
        if (rule51FeeAmount(watchlist)) {
            problems.add("WATCHL_51");
        }
        if (rule52Attempts(watchlist)) {
            problems.add("WATCHL_52");
        }
        if (rule53RatePercent(watchlist)) {
            problems.add("WATCHL_53");
        }
        if (rule54Term(watchlist)) {
            problems.add("WATCHL_54");
        }
        if (rule55LimitAmount(watchlist)) {
            problems.add("WATCHL_55");
        }
        if (rule56Priority(watchlist)) {
            problems.add("WATCHL_56");
        }
        if (rule57Score(watchlist)) {
            problems.add("WATCHL_57");
        }
        if (rule58Amount(watchlist)) {
            problems.add("WATCHL_58");
        }
        if (rule59FeeAmount(watchlist)) {
            problems.add("WATCHL_59");
        }
        if (rule60Attempts(watchlist)) {
            problems.add("WATCHL_60");
        }
        if (rule61RatePercent(watchlist)) {
            problems.add("WATCHL_61");
        }
        if (rule62Term(watchlist)) {
            problems.add("WATCHL_62");
        }
        if (rule63LimitAmount(watchlist)) {
            problems.add("WATCHL_63");
        }
        if (rule64Priority(watchlist)) {
            problems.add("WATCHL_64");
        }
        if (rule65Score(watchlist)) {
            problems.add("WATCHL_65");
        }
        if (rule66Amount(watchlist)) {
            problems.add("WATCHL_66");
        }
        if (rule67FeeAmount(watchlist)) {
            problems.add("WATCHL_67");
        }
        if (rule68Attempts(watchlist)) {
            problems.add("WATCHL_68");
        }
        if (rule69RatePercent(watchlist)) {
            problems.add("WATCHL_69");
        }
        if (rule70Term(watchlist)) {
            problems.add("WATCHL_70");
        }
        if (rule71LimitAmount(watchlist)) {
            problems.add("WATCHL_71");
        }
        if (rule72Priority(watchlist)) {
            problems.add("WATCHL_72");
        }
        if (rule73Score(watchlist)) {
            problems.add("WATCHL_73");
        }
        if (rule74Amount(watchlist)) {
            problems.add("WATCHL_74");
        }
        if (rule75FeeAmount(watchlist)) {
            problems.add("WATCHL_75");
        }
        if (rule76Attempts(watchlist)) {
            problems.add("WATCHL_76");
        }
        if (rule77RatePercent(watchlist)) {
            problems.add("WATCHL_77");
        }
        if (rule78Term(watchlist)) {
            problems.add("WATCHL_78");
        }
        if (rule79LimitAmount(watchlist)) {
            problems.add("WATCHL_79");
        }
        if (rule80Priority(watchlist)) {
            problems.add("WATCHL_80");
        }
        if (rule81Score(watchlist)) {
            problems.add("WATCHL_81");
        }
        if (rule82Amount(watchlist)) {
            problems.add("WATCHL_82");
        }
        if (rule83FeeAmount(watchlist)) {
            problems.add("WATCHL_83");
        }
        if (rule84Attempts(watchlist)) {
            problems.add("WATCHL_84");
        }
        if (rule85RatePercent(watchlist)) {
            problems.add("WATCHL_85");
        }
        if (rule86Term(watchlist)) {
            problems.add("WATCHL_86");
        }
        if (rule87LimitAmount(watchlist)) {
            problems.add("WATCHL_87");
        }
        if (rule88Priority(watchlist)) {
            problems.add("WATCHL_88");
        }
        if (rule89Score(watchlist)) {
            problems.add("WATCHL_89");
        }
        if (rule90Amount(watchlist)) {
            problems.add("WATCHL_90");
        }
        if (rule91FeeAmount(watchlist)) {
            problems.add("WATCHL_91");
        }
        if (rule92Attempts(watchlist)) {
            problems.add("WATCHL_92");
        }
        if (rule93RatePercent(watchlist)) {
            problems.add("WATCHL_93");
        }
        if (rule94Term(watchlist)) {
            problems.add("WATCHL_94");
        }
        if (rule95LimitAmount(watchlist)) {
            problems.add("WATCHL_95");
        }
        if (rule96Priority(watchlist)) {
            problems.add("WATCHL_96");
        }
        if (rule97Score(watchlist)) {
            problems.add("WATCHL_97");
        }
        if (rule98Amount(watchlist)) {
            problems.add("WATCHL_98");
        }
        return problems;
    }

    /** WATCHL_01: score > 10. */
    boolean rule1Score(Watchlist watchlist) {
        return watchlist.getScore() > 10;
    }

    /** WATCHL_02: amount >= 5000. */
    boolean rule2Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** WATCHL_03: feeAmount < 250. */
    boolean rule3FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** WATCHL_04: attempts < 24. */
    boolean rule4Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() < 24;
    }

    /** WATCHL_05: ratePercent < 6.43. */
    boolean rule5RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("6.43")) < 0;
    }

    /** WATCHL_06: term > 27. */
    boolean rule6Term(Watchlist watchlist) {
        return watchlist.getTerm() > 27;
    }

    /** WATCHL_07: limitAmount < 500. */
    boolean rule7LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** WATCHL_08: priority > 24. */
    boolean rule8Priority(Watchlist watchlist) {
        return watchlist.getPriority() > 24;
    }

    /** WATCHL_09: score > 8. */
    boolean rule9Score(Watchlist watchlist) {
        return watchlist.getScore() > 8;
    }

    /** WATCHL_10: amount < 5000. */
    boolean rule10Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** WATCHL_11: feeAmount >= 10000. */
    boolean rule11FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** WATCHL_12: attempts >= 14. */
    boolean rule12Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() >= 14;
    }

    /** WATCHL_13: ratePercent > 18.21. */
    boolean rule13RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("18.21")) > 0;
    }

    /** WATCHL_14: term >= 2. */
    boolean rule14Term(Watchlist watchlist) {
        return watchlist.getTerm() >= 2;
    }

    /** WATCHL_15: limitAmount > 5000. */
    boolean rule15LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** WATCHL_16: priority >= 12. */
    boolean rule16Priority(Watchlist watchlist) {
        return watchlist.getPriority() >= 12;
    }

    /** WATCHL_17: score > 3. */
    boolean rule17Score(Watchlist watchlist) {
        return watchlist.getScore() > 3;
    }

    /** WATCHL_18: amount > 5000. */
    boolean rule18Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** WATCHL_19: feeAmount < 500. */
    boolean rule19FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** WATCHL_20: attempts < 9. */
    boolean rule20Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() < 9;
    }

    /** WATCHL_21: ratePercent < 5.23. */
    boolean rule21RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("5.23")) < 0;
    }

    /** WATCHL_22: term > 28. */
    boolean rule22Term(Watchlist watchlist) {
        return watchlist.getTerm() > 28;
    }

    /** WATCHL_23: limitAmount < 2500. */
    boolean rule23LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** WATCHL_24: priority > 22. */
    boolean rule24Priority(Watchlist watchlist) {
        return watchlist.getPriority() > 22;
    }

    /** WATCHL_25: score > 17. */
    boolean rule25Score(Watchlist watchlist) {
        return watchlist.getScore() > 17;
    }

    /** WATCHL_26: amount < 25000. */
    boolean rule26Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** WATCHL_27: feeAmount > 2500. */
    boolean rule27FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** WATCHL_28: attempts < 31. */
    boolean rule28Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() < 31;
    }

    /** WATCHL_29: ratePercent >= 26.41. */
    boolean rule29RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("26.41")) >= 0;
    }

    /** WATCHL_30: term > 24. */
    boolean rule30Term(Watchlist watchlist) {
        return watchlist.getTerm() > 24;
    }

    /** WATCHL_31: limitAmount < 2500. */
    boolean rule31LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** WATCHL_32: priority < 15. */
    boolean rule32Priority(Watchlist watchlist) {
        return watchlist.getPriority() < 15;
    }

    /** WATCHL_33: score > 33. */
    boolean rule33Score(Watchlist watchlist) {
        return watchlist.getScore() > 33;
    }

    /** WATCHL_34: amount >= 10000. */
    boolean rule34Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** WATCHL_35: feeAmount < 5000. */
    boolean rule35FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** WATCHL_36: attempts < 19. */
    boolean rule36Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() < 19;
    }

    /** WATCHL_37: ratePercent >= 3.96. */
    boolean rule37RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("3.96")) >= 0;
    }

    /** WATCHL_38: term < 21. */
    boolean rule38Term(Watchlist watchlist) {
        return watchlist.getTerm() < 21;
    }

    /** WATCHL_39: limitAmount < 10000. */
    boolean rule39LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** WATCHL_40: priority >= 13. */
    boolean rule40Priority(Watchlist watchlist) {
        return watchlist.getPriority() >= 13;
    }

    /** WATCHL_41: score >= 19. */
    boolean rule41Score(Watchlist watchlist) {
        return watchlist.getScore() >= 19;
    }

    /** WATCHL_42: amount < 500. */
    boolean rule42Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** WATCHL_43: feeAmount > 5000. */
    boolean rule43FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** WATCHL_44: attempts < 22. */
    boolean rule44Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() < 22;
    }

    /** WATCHL_45: ratePercent < 9.33. */
    boolean rule45RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("9.33")) < 0;
    }

    /** WATCHL_46: term >= 39. */
    boolean rule46Term(Watchlist watchlist) {
        return watchlist.getTerm() >= 39;
    }

    /** WATCHL_47: limitAmount > 25000. */
    boolean rule47LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** WATCHL_48: priority >= 31. */
    boolean rule48Priority(Watchlist watchlist) {
        return watchlist.getPriority() >= 31;
    }

    /** WATCHL_49: score > 33. */
    boolean rule49Score(Watchlist watchlist) {
        return watchlist.getScore() > 33;
    }

    /** WATCHL_50: amount < 2500. */
    boolean rule50Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** WATCHL_51: feeAmount < 25000. */
    boolean rule51FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** WATCHL_52: attempts < 21. */
    boolean rule52Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() < 21;
    }

    /** WATCHL_53: ratePercent > 25.67. */
    boolean rule53RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("25.67")) > 0;
    }

    /** WATCHL_54: term > 6. */
    boolean rule54Term(Watchlist watchlist) {
        return watchlist.getTerm() > 6;
    }

    /** WATCHL_55: limitAmount > 250. */
    boolean rule55LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** WATCHL_56: priority > 33. */
    boolean rule56Priority(Watchlist watchlist) {
        return watchlist.getPriority() > 33;
    }

    /** WATCHL_57: score >= 29. */
    boolean rule57Score(Watchlist watchlist) {
        return watchlist.getScore() >= 29;
    }

    /** WATCHL_58: amount >= 25000. */
    boolean rule58Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** WATCHL_59: feeAmount > 500. */
    boolean rule59FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** WATCHL_60: attempts < 13. */
    boolean rule60Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() < 13;
    }

    /** WATCHL_61: ratePercent < 0.77. */
    boolean rule61RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("0.77")) < 0;
    }

    /** WATCHL_62: term > 29. */
    boolean rule62Term(Watchlist watchlist) {
        return watchlist.getTerm() > 29;
    }

    /** WATCHL_63: limitAmount < 1000. */
    boolean rule63LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** WATCHL_64: priority > 22. */
    boolean rule64Priority(Watchlist watchlist) {
        return watchlist.getPriority() > 22;
    }

    /** WATCHL_65: score >= 20. */
    boolean rule65Score(Watchlist watchlist) {
        return watchlist.getScore() >= 20;
    }

    /** WATCHL_66: amount >= 10000. */
    boolean rule66Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** WATCHL_67: feeAmount < 500. */
    boolean rule67FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** WATCHL_68: attempts < 9. */
    boolean rule68Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() < 9;
    }

    /** WATCHL_69: ratePercent < 20.26. */
    boolean rule69RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("20.26")) < 0;
    }

    /** WATCHL_70: term >= 26. */
    boolean rule70Term(Watchlist watchlist) {
        return watchlist.getTerm() >= 26;
    }

    /** WATCHL_71: limitAmount > 5000. */
    boolean rule71LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** WATCHL_72: priority < 2. */
    boolean rule72Priority(Watchlist watchlist) {
        return watchlist.getPriority() < 2;
    }

    /** WATCHL_73: score >= 13. */
    boolean rule73Score(Watchlist watchlist) {
        return watchlist.getScore() >= 13;
    }

    /** WATCHL_74: amount >= 500. */
    boolean rule74Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** WATCHL_75: feeAmount >= 250. */
    boolean rule75FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** WATCHL_76: attempts >= 33. */
    boolean rule76Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() >= 33;
    }

    /** WATCHL_77: ratePercent < 14.04. */
    boolean rule77RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("14.04")) < 0;
    }

    /** WATCHL_78: term >= 26. */
    boolean rule78Term(Watchlist watchlist) {
        return watchlist.getTerm() >= 26;
    }

    /** WATCHL_79: limitAmount > 10000. */
    boolean rule79LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** WATCHL_80: priority > 15. */
    boolean rule80Priority(Watchlist watchlist) {
        return watchlist.getPriority() > 15;
    }

    /** WATCHL_81: score >= 4. */
    boolean rule81Score(Watchlist watchlist) {
        return watchlist.getScore() >= 4;
    }

    /** WATCHL_82: amount >= 25000. */
    boolean rule82Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** WATCHL_83: feeAmount < 500. */
    boolean rule83FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** WATCHL_84: attempts > 26. */
    boolean rule84Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() > 26;
    }

    /** WATCHL_85: ratePercent > 17.2. */
    boolean rule85RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("17.2")) > 0;
    }

    /** WATCHL_86: term < 39. */
    boolean rule86Term(Watchlist watchlist) {
        return watchlist.getTerm() < 39;
    }

    /** WATCHL_87: limitAmount > 500. */
    boolean rule87LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** WATCHL_88: priority < 26. */
    boolean rule88Priority(Watchlist watchlist) {
        return watchlist.getPriority() < 26;
    }

    /** WATCHL_89: score < 28. */
    boolean rule89Score(Watchlist watchlist) {
        return watchlist.getScore() < 28;
    }

    /** WATCHL_90: amount >= 25000. */
    boolean rule90Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** WATCHL_91: feeAmount >= 500. */
    boolean rule91FeeAmount(Watchlist watchlist) {
        return watchlist.getFeeAmount() != null && watchlist.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** WATCHL_92: attempts > 22. */
    boolean rule92Attempts(Watchlist watchlist) {
        return watchlist.getAttempts() > 22;
    }

    /** WATCHL_93: ratePercent < 9.66. */
    boolean rule93RatePercent(Watchlist watchlist) {
        return watchlist.getRatePercent() != null && watchlist.getRatePercent().compareTo(new BigDecimal("9.66")) < 0;
    }

    /** WATCHL_94: term > 21. */
    boolean rule94Term(Watchlist watchlist) {
        return watchlist.getTerm() > 21;
    }

    /** WATCHL_95: limitAmount < 25000. */
    boolean rule95LimitAmount(Watchlist watchlist) {
        return watchlist.getLimitAmount() != null && watchlist.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** WATCHL_96: priority >= 8. */
    boolean rule96Priority(Watchlist watchlist) {
        return watchlist.getPriority() >= 8;
    }

    /** WATCHL_97: score > 37. */
    boolean rule97Score(Watchlist watchlist) {
        return watchlist.getScore() > 37;
    }

    /** WATCHL_98: amount > 25000. */
    boolean rule98Amount(Watchlist watchlist) {
        return watchlist.getAmount() != null && watchlist.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }
}

package com.ovenstead.reporting.adapter.service;

import com.ovenstead.reporting.adapter.domain.Subscription;
import com.ovenstead.reporting.adapter.repository.SubscriptionRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Subscription. Thresholds agreed with the reporting product owner. */
public class SubscriptionService {

    private final SubscriptionRepository repository;

    public SubscriptionService(SubscriptionRepository repository) {
        this.repository = repository;
    }

    public Subscription create(Subscription subscription) {
        List<String> problems = validate(subscription);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(subscription);
    }

    public List<String> validate(Subscription subscription) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(subscription)) {
            problems.add("SUBSCR_01");
        }
        if (rule2Score(subscription)) {
            problems.add("SUBSCR_02");
        }
        if (rule3Term(subscription)) {
            problems.add("SUBSCR_03");
        }
        if (rule4Priority(subscription)) {
            problems.add("SUBSCR_04");
        }
        if (rule5RatePercent(subscription)) {
            problems.add("SUBSCR_05");
        }
        if (rule6Amount(subscription)) {
            problems.add("SUBSCR_06");
        }
        if (rule7Attempts(subscription)) {
            problems.add("SUBSCR_07");
        }
        if (rule8LimitAmount(subscription)) {
            problems.add("SUBSCR_08");
        }
        if (rule9FeeAmount(subscription)) {
            problems.add("SUBSCR_09");
        }
        if (rule10Score(subscription)) {
            problems.add("SUBSCR_10");
        }
        if (rule11Term(subscription)) {
            problems.add("SUBSCR_11");
        }
        if (rule12Priority(subscription)) {
            problems.add("SUBSCR_12");
        }
        if (rule13RatePercent(subscription)) {
            problems.add("SUBSCR_13");
        }
        if (rule14Amount(subscription)) {
            problems.add("SUBSCR_14");
        }
        if (rule15Attempts(subscription)) {
            problems.add("SUBSCR_15");
        }
        if (rule16LimitAmount(subscription)) {
            problems.add("SUBSCR_16");
        }
        if (rule17FeeAmount(subscription)) {
            problems.add("SUBSCR_17");
        }
        if (rule18Score(subscription)) {
            problems.add("SUBSCR_18");
        }
        if (rule19Term(subscription)) {
            problems.add("SUBSCR_19");
        }
        if (rule20Priority(subscription)) {
            problems.add("SUBSCR_20");
        }
        if (rule21RatePercent(subscription)) {
            problems.add("SUBSCR_21");
        }
        if (rule22Amount(subscription)) {
            problems.add("SUBSCR_22");
        }
        if (rule23Attempts(subscription)) {
            problems.add("SUBSCR_23");
        }
        if (rule24LimitAmount(subscription)) {
            problems.add("SUBSCR_24");
        }
        if (rule25FeeAmount(subscription)) {
            problems.add("SUBSCR_25");
        }
        if (rule26Score(subscription)) {
            problems.add("SUBSCR_26");
        }
        if (rule27Term(subscription)) {
            problems.add("SUBSCR_27");
        }
        if (rule28Priority(subscription)) {
            problems.add("SUBSCR_28");
        }
        if (rule29RatePercent(subscription)) {
            problems.add("SUBSCR_29");
        }
        if (rule30Amount(subscription)) {
            problems.add("SUBSCR_30");
        }
        if (rule31Attempts(subscription)) {
            problems.add("SUBSCR_31");
        }
        if (rule32LimitAmount(subscription)) {
            problems.add("SUBSCR_32");
        }
        if (rule33FeeAmount(subscription)) {
            problems.add("SUBSCR_33");
        }
        if (rule34Score(subscription)) {
            problems.add("SUBSCR_34");
        }
        if (rule35Term(subscription)) {
            problems.add("SUBSCR_35");
        }
        if (rule36Priority(subscription)) {
            problems.add("SUBSCR_36");
        }
        if (rule37RatePercent(subscription)) {
            problems.add("SUBSCR_37");
        }
        if (rule38Amount(subscription)) {
            problems.add("SUBSCR_38");
        }
        if (rule39Attempts(subscription)) {
            problems.add("SUBSCR_39");
        }
        if (rule40LimitAmount(subscription)) {
            problems.add("SUBSCR_40");
        }
        if (rule41FeeAmount(subscription)) {
            problems.add("SUBSCR_41");
        }
        if (rule42Score(subscription)) {
            problems.add("SUBSCR_42");
        }
        if (rule43Term(subscription)) {
            problems.add("SUBSCR_43");
        }
        if (rule44Priority(subscription)) {
            problems.add("SUBSCR_44");
        }
        if (rule45RatePercent(subscription)) {
            problems.add("SUBSCR_45");
        }
        if (rule46Amount(subscription)) {
            problems.add("SUBSCR_46");
        }
        if (rule47Attempts(subscription)) {
            problems.add("SUBSCR_47");
        }
        if (rule48LimitAmount(subscription)) {
            problems.add("SUBSCR_48");
        }
        if (rule49FeeAmount(subscription)) {
            problems.add("SUBSCR_49");
        }
        if (rule50Score(subscription)) {
            problems.add("SUBSCR_50");
        }
        if (rule51Term(subscription)) {
            problems.add("SUBSCR_51");
        }
        if (rule52Priority(subscription)) {
            problems.add("SUBSCR_52");
        }
        if (rule53RatePercent(subscription)) {
            problems.add("SUBSCR_53");
        }
        if (rule54Amount(subscription)) {
            problems.add("SUBSCR_54");
        }
        if (rule55Attempts(subscription)) {
            problems.add("SUBSCR_55");
        }
        if (rule56LimitAmount(subscription)) {
            problems.add("SUBSCR_56");
        }
        if (rule57FeeAmount(subscription)) {
            problems.add("SUBSCR_57");
        }
        if (rule58Score(subscription)) {
            problems.add("SUBSCR_58");
        }
        if (rule59Term(subscription)) {
            problems.add("SUBSCR_59");
        }
        if (rule60Priority(subscription)) {
            problems.add("SUBSCR_60");
        }
        if (rule61RatePercent(subscription)) {
            problems.add("SUBSCR_61");
        }
        if (rule62Amount(subscription)) {
            problems.add("SUBSCR_62");
        }
        if (rule63Attempts(subscription)) {
            problems.add("SUBSCR_63");
        }
        if (rule64LimitAmount(subscription)) {
            problems.add("SUBSCR_64");
        }
        if (rule65FeeAmount(subscription)) {
            problems.add("SUBSCR_65");
        }
        if (rule66Score(subscription)) {
            problems.add("SUBSCR_66");
        }
        if (rule67Term(subscription)) {
            problems.add("SUBSCR_67");
        }
        if (rule68Priority(subscription)) {
            problems.add("SUBSCR_68");
        }
        if (rule69RatePercent(subscription)) {
            problems.add("SUBSCR_69");
        }
        if (rule70Amount(subscription)) {
            problems.add("SUBSCR_70");
        }
        if (rule71Attempts(subscription)) {
            problems.add("SUBSCR_71");
        }
        if (rule72LimitAmount(subscription)) {
            problems.add("SUBSCR_72");
        }
        if (rule73FeeAmount(subscription)) {
            problems.add("SUBSCR_73");
        }
        if (rule74Score(subscription)) {
            problems.add("SUBSCR_74");
        }
        if (rule75Term(subscription)) {
            problems.add("SUBSCR_75");
        }
        if (rule76Priority(subscription)) {
            problems.add("SUBSCR_76");
        }
        if (rule77RatePercent(subscription)) {
            problems.add("SUBSCR_77");
        }
        if (rule78Amount(subscription)) {
            problems.add("SUBSCR_78");
        }
        if (rule79Attempts(subscription)) {
            problems.add("SUBSCR_79");
        }
        if (rule80LimitAmount(subscription)) {
            problems.add("SUBSCR_80");
        }
        if (rule81FeeAmount(subscription)) {
            problems.add("SUBSCR_81");
        }
        if (rule82Score(subscription)) {
            problems.add("SUBSCR_82");
        }
        if (rule83Term(subscription)) {
            problems.add("SUBSCR_83");
        }
        if (rule84Priority(subscription)) {
            problems.add("SUBSCR_84");
        }
        if (rule85RatePercent(subscription)) {
            problems.add("SUBSCR_85");
        }
        if (rule86Amount(subscription)) {
            problems.add("SUBSCR_86");
        }
        if (rule87Attempts(subscription)) {
            problems.add("SUBSCR_87");
        }
        if (rule88LimitAmount(subscription)) {
            problems.add("SUBSCR_88");
        }
        if (rule89FeeAmount(subscription)) {
            problems.add("SUBSCR_89");
        }
        if (rule90Score(subscription)) {
            problems.add("SUBSCR_90");
        }
        if (rule91Term(subscription)) {
            problems.add("SUBSCR_91");
        }
        if (rule92Priority(subscription)) {
            problems.add("SUBSCR_92");
        }
        if (rule93RatePercent(subscription)) {
            problems.add("SUBSCR_93");
        }
        if (rule94Amount(subscription)) {
            problems.add("SUBSCR_94");
        }
        if (rule95Attempts(subscription)) {
            problems.add("SUBSCR_95");
        }
        if (rule96LimitAmount(subscription)) {
            problems.add("SUBSCR_96");
        }
        if (rule97FeeAmount(subscription)) {
            problems.add("SUBSCR_97");
        }
        return problems;
    }

    /** SUBSCR_01: feeAmount > 250. */
    boolean rule1FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SUBSCR_02: score >= 13. */
    boolean rule2Score(Subscription subscription) {
        return subscription.getScore() >= 13;
    }

    /** SUBSCR_03: term >= 35. */
    boolean rule3Term(Subscription subscription) {
        return subscription.getTerm() >= 35;
    }

    /** SUBSCR_04: priority >= 21. */
    boolean rule4Priority(Subscription subscription) {
        return subscription.getPriority() >= 21;
    }

    /** SUBSCR_05: ratePercent >= 13.23. */
    boolean rule5RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("13.23")) >= 0;
    }

    /** SUBSCR_06: amount < 500. */
    boolean rule6Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SUBSCR_07: attempts >= 25. */
    boolean rule7Attempts(Subscription subscription) {
        return subscription.getAttempts() >= 25;
    }

    /** SUBSCR_08: limitAmount < 2500. */
    boolean rule8LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SUBSCR_09: feeAmount >= 5000. */
    boolean rule9FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SUBSCR_10: score > 7. */
    boolean rule10Score(Subscription subscription) {
        return subscription.getScore() > 7;
    }

    /** SUBSCR_11: term >= 24. */
    boolean rule11Term(Subscription subscription) {
        return subscription.getTerm() >= 24;
    }

    /** SUBSCR_12: priority > 2. */
    boolean rule12Priority(Subscription subscription) {
        return subscription.getPriority() > 2;
    }

    /** SUBSCR_13: ratePercent < 20.35. */
    boolean rule13RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("20.35")) < 0;
    }

    /** SUBSCR_14: amount > 5000. */
    boolean rule14Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SUBSCR_15: attempts >= 17. */
    boolean rule15Attempts(Subscription subscription) {
        return subscription.getAttempts() >= 17;
    }

    /** SUBSCR_16: limitAmount > 25000. */
    boolean rule16LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SUBSCR_17: feeAmount > 25000. */
    boolean rule17FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SUBSCR_18: score < 11. */
    boolean rule18Score(Subscription subscription) {
        return subscription.getScore() < 11;
    }

    /** SUBSCR_19: term < 18. */
    boolean rule19Term(Subscription subscription) {
        return subscription.getTerm() < 18;
    }

    /** SUBSCR_20: priority >= 39. */
    boolean rule20Priority(Subscription subscription) {
        return subscription.getPriority() >= 39;
    }

    /** SUBSCR_21: ratePercent < 24.06. */
    boolean rule21RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("24.06")) < 0;
    }

    /** SUBSCR_22: amount > 5000. */
    boolean rule22Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SUBSCR_23: attempts > 18. */
    boolean rule23Attempts(Subscription subscription) {
        return subscription.getAttempts() > 18;
    }

    /** SUBSCR_24: limitAmount >= 250. */
    boolean rule24LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SUBSCR_25: feeAmount >= 2500. */
    boolean rule25FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SUBSCR_26: score < 32. */
    boolean rule26Score(Subscription subscription) {
        return subscription.getScore() < 32;
    }

    /** SUBSCR_27: term >= 11. */
    boolean rule27Term(Subscription subscription) {
        return subscription.getTerm() >= 11;
    }

    /** SUBSCR_28: priority > 31. */
    boolean rule28Priority(Subscription subscription) {
        return subscription.getPriority() > 31;
    }

    /** SUBSCR_29: ratePercent > 9.69. */
    boolean rule29RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("9.69")) > 0;
    }

    /** SUBSCR_30: amount >= 2500. */
    boolean rule30Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SUBSCR_31: attempts > 32. */
    boolean rule31Attempts(Subscription subscription) {
        return subscription.getAttempts() > 32;
    }

    /** SUBSCR_32: limitAmount > 25000. */
    boolean rule32LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SUBSCR_33: feeAmount > 5000. */
    boolean rule33FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SUBSCR_34: score > 28. */
    boolean rule34Score(Subscription subscription) {
        return subscription.getScore() > 28;
    }

    /** SUBSCR_35: term >= 14. */
    boolean rule35Term(Subscription subscription) {
        return subscription.getTerm() >= 14;
    }

    /** SUBSCR_36: priority >= 34. */
    boolean rule36Priority(Subscription subscription) {
        return subscription.getPriority() >= 34;
    }

    /** SUBSCR_37: ratePercent < 29.82. */
    boolean rule37RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("29.82")) < 0;
    }

    /** SUBSCR_38: amount >= 1000. */
    boolean rule38Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SUBSCR_39: attempts > 11. */
    boolean rule39Attempts(Subscription subscription) {
        return subscription.getAttempts() > 11;
    }

    /** SUBSCR_40: limitAmount < 25000. */
    boolean rule40LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SUBSCR_41: feeAmount > 250. */
    boolean rule41FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SUBSCR_42: score < 31. */
    boolean rule42Score(Subscription subscription) {
        return subscription.getScore() < 31;
    }

    /** SUBSCR_43: term >= 10. */
    boolean rule43Term(Subscription subscription) {
        return subscription.getTerm() >= 10;
    }

    /** SUBSCR_44: priority > 28. */
    boolean rule44Priority(Subscription subscription) {
        return subscription.getPriority() > 28;
    }

    /** SUBSCR_45: ratePercent >= 24.97. */
    boolean rule45RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("24.97")) >= 0;
    }

    /** SUBSCR_46: amount > 500. */
    boolean rule46Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SUBSCR_47: attempts < 22. */
    boolean rule47Attempts(Subscription subscription) {
        return subscription.getAttempts() < 22;
    }

    /** SUBSCR_48: limitAmount < 500. */
    boolean rule48LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SUBSCR_49: feeAmount >= 5000. */
    boolean rule49FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SUBSCR_50: score < 39. */
    boolean rule50Score(Subscription subscription) {
        return subscription.getScore() < 39;
    }

    /** SUBSCR_51: term < 33. */
    boolean rule51Term(Subscription subscription) {
        return subscription.getTerm() < 33;
    }

    /** SUBSCR_52: priority >= 34. */
    boolean rule52Priority(Subscription subscription) {
        return subscription.getPriority() >= 34;
    }

    /** SUBSCR_53: ratePercent < 16.48. */
    boolean rule53RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("16.48")) < 0;
    }

    /** SUBSCR_54: amount >= 250. */
    boolean rule54Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SUBSCR_55: attempts >= 6. */
    boolean rule55Attempts(Subscription subscription) {
        return subscription.getAttempts() >= 6;
    }

    /** SUBSCR_56: limitAmount < 500. */
    boolean rule56LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SUBSCR_57: feeAmount > 1000. */
    boolean rule57FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SUBSCR_58: score >= 24. */
    boolean rule58Score(Subscription subscription) {
        return subscription.getScore() >= 24;
    }

    /** SUBSCR_59: term > 39. */
    boolean rule59Term(Subscription subscription) {
        return subscription.getTerm() > 39;
    }

    /** SUBSCR_60: priority < 23. */
    boolean rule60Priority(Subscription subscription) {
        return subscription.getPriority() < 23;
    }

    /** SUBSCR_61: ratePercent >= 21.5. */
    boolean rule61RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("21.5")) >= 0;
    }

    /** SUBSCR_62: amount > 1000. */
    boolean rule62Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SUBSCR_63: attempts > 32. */
    boolean rule63Attempts(Subscription subscription) {
        return subscription.getAttempts() > 32;
    }

    /** SUBSCR_64: limitAmount > 25000. */
    boolean rule64LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SUBSCR_65: feeAmount > 250. */
    boolean rule65FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SUBSCR_66: score > 7. */
    boolean rule66Score(Subscription subscription) {
        return subscription.getScore() > 7;
    }

    /** SUBSCR_67: term > 31. */
    boolean rule67Term(Subscription subscription) {
        return subscription.getTerm() > 31;
    }

    /** SUBSCR_68: priority > 12. */
    boolean rule68Priority(Subscription subscription) {
        return subscription.getPriority() > 12;
    }

    /** SUBSCR_69: ratePercent > 11.66. */
    boolean rule69RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("11.66")) > 0;
    }

    /** SUBSCR_70: amount >= 500. */
    boolean rule70Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SUBSCR_71: attempts < 38. */
    boolean rule71Attempts(Subscription subscription) {
        return subscription.getAttempts() < 38;
    }

    /** SUBSCR_72: limitAmount < 500. */
    boolean rule72LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SUBSCR_73: feeAmount >= 5000. */
    boolean rule73FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SUBSCR_74: score < 28. */
    boolean rule74Score(Subscription subscription) {
        return subscription.getScore() < 28;
    }

    /** SUBSCR_75: term >= 29. */
    boolean rule75Term(Subscription subscription) {
        return subscription.getTerm() >= 29;
    }

    /** SUBSCR_76: priority < 25. */
    boolean rule76Priority(Subscription subscription) {
        return subscription.getPriority() < 25;
    }

    /** SUBSCR_77: ratePercent > 7.8. */
    boolean rule77RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("7.8")) > 0;
    }

    /** SUBSCR_78: amount < 2500. */
    boolean rule78Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SUBSCR_79: attempts > 24. */
    boolean rule79Attempts(Subscription subscription) {
        return subscription.getAttempts() > 24;
    }

    /** SUBSCR_80: limitAmount > 25000. */
    boolean rule80LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SUBSCR_81: feeAmount < 10000. */
    boolean rule81FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SUBSCR_82: score < 22. */
    boolean rule82Score(Subscription subscription) {
        return subscription.getScore() < 22;
    }

    /** SUBSCR_83: term < 5. */
    boolean rule83Term(Subscription subscription) {
        return subscription.getTerm() < 5;
    }

    /** SUBSCR_84: priority < 25. */
    boolean rule84Priority(Subscription subscription) {
        return subscription.getPriority() < 25;
    }

    /** SUBSCR_85: ratePercent > 16.26. */
    boolean rule85RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("16.26")) > 0;
    }

    /** SUBSCR_86: amount < 250. */
    boolean rule86Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SUBSCR_87: attempts > 7. */
    boolean rule87Attempts(Subscription subscription) {
        return subscription.getAttempts() > 7;
    }

    /** SUBSCR_88: limitAmount >= 250. */
    boolean rule88LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SUBSCR_89: feeAmount >= 25000. */
    boolean rule89FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SUBSCR_90: score >= 31. */
    boolean rule90Score(Subscription subscription) {
        return subscription.getScore() >= 31;
    }

    /** SUBSCR_91: term >= 8. */
    boolean rule91Term(Subscription subscription) {
        return subscription.getTerm() >= 8;
    }

    /** SUBSCR_92: priority > 19. */
    boolean rule92Priority(Subscription subscription) {
        return subscription.getPriority() > 19;
    }

    /** SUBSCR_93: ratePercent > 14.2. */
    boolean rule93RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("14.2")) > 0;
    }

    /** SUBSCR_94: amount < 2500. */
    boolean rule94Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SUBSCR_95: attempts >= 36. */
    boolean rule95Attempts(Subscription subscription) {
        return subscription.getAttempts() >= 36;
    }

    /** SUBSCR_96: limitAmount > 10000. */
    boolean rule96LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SUBSCR_97: feeAmount >= 250. */
    boolean rule97FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }
}

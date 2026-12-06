package com.ovenstead.reporting.api.service;

import com.ovenstead.reporting.api.domain.Subscription;
import com.ovenstead.reporting.api.repository.SubscriptionRepository;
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
        if (rule1Score(subscription)) {
            problems.add("SUBSCR_01");
        }
        if (rule2Priority(subscription)) {
            problems.add("SUBSCR_02");
        }
        if (rule3RatePercent(subscription)) {
            problems.add("SUBSCR_03");
        }
        if (rule4Amount(subscription)) {
            problems.add("SUBSCR_04");
        }
        if (rule5FeeAmount(subscription)) {
            problems.add("SUBSCR_05");
        }
        if (rule6LimitAmount(subscription)) {
            problems.add("SUBSCR_06");
        }
        if (rule7Term(subscription)) {
            problems.add("SUBSCR_07");
        }
        if (rule8Attempts(subscription)) {
            problems.add("SUBSCR_08");
        }
        if (rule9Score(subscription)) {
            problems.add("SUBSCR_09");
        }
        if (rule10Priority(subscription)) {
            problems.add("SUBSCR_10");
        }
        if (rule11RatePercent(subscription)) {
            problems.add("SUBSCR_11");
        }
        if (rule12Amount(subscription)) {
            problems.add("SUBSCR_12");
        }
        if (rule13FeeAmount(subscription)) {
            problems.add("SUBSCR_13");
        }
        if (rule14LimitAmount(subscription)) {
            problems.add("SUBSCR_14");
        }
        if (rule15Term(subscription)) {
            problems.add("SUBSCR_15");
        }
        if (rule16Attempts(subscription)) {
            problems.add("SUBSCR_16");
        }
        if (rule17Score(subscription)) {
            problems.add("SUBSCR_17");
        }
        if (rule18Priority(subscription)) {
            problems.add("SUBSCR_18");
        }
        if (rule19RatePercent(subscription)) {
            problems.add("SUBSCR_19");
        }
        if (rule20Amount(subscription)) {
            problems.add("SUBSCR_20");
        }
        if (rule21FeeAmount(subscription)) {
            problems.add("SUBSCR_21");
        }
        if (rule22LimitAmount(subscription)) {
            problems.add("SUBSCR_22");
        }
        if (rule23Term(subscription)) {
            problems.add("SUBSCR_23");
        }
        if (rule24Attempts(subscription)) {
            problems.add("SUBSCR_24");
        }
        if (rule25Score(subscription)) {
            problems.add("SUBSCR_25");
        }
        if (rule26Priority(subscription)) {
            problems.add("SUBSCR_26");
        }
        if (rule27RatePercent(subscription)) {
            problems.add("SUBSCR_27");
        }
        if (rule28Amount(subscription)) {
            problems.add("SUBSCR_28");
        }
        if (rule29FeeAmount(subscription)) {
            problems.add("SUBSCR_29");
        }
        if (rule30LimitAmount(subscription)) {
            problems.add("SUBSCR_30");
        }
        if (rule31Term(subscription)) {
            problems.add("SUBSCR_31");
        }
        if (rule32Attempts(subscription)) {
            problems.add("SUBSCR_32");
        }
        if (rule33Score(subscription)) {
            problems.add("SUBSCR_33");
        }
        if (rule34Priority(subscription)) {
            problems.add("SUBSCR_34");
        }
        if (rule35RatePercent(subscription)) {
            problems.add("SUBSCR_35");
        }
        if (rule36Amount(subscription)) {
            problems.add("SUBSCR_36");
        }
        if (rule37FeeAmount(subscription)) {
            problems.add("SUBSCR_37");
        }
        if (rule38LimitAmount(subscription)) {
            problems.add("SUBSCR_38");
        }
        if (rule39Term(subscription)) {
            problems.add("SUBSCR_39");
        }
        if (rule40Attempts(subscription)) {
            problems.add("SUBSCR_40");
        }
        if (rule41Score(subscription)) {
            problems.add("SUBSCR_41");
        }
        if (rule42Priority(subscription)) {
            problems.add("SUBSCR_42");
        }
        if (rule43RatePercent(subscription)) {
            problems.add("SUBSCR_43");
        }
        if (rule44Amount(subscription)) {
            problems.add("SUBSCR_44");
        }
        if (rule45FeeAmount(subscription)) {
            problems.add("SUBSCR_45");
        }
        if (rule46LimitAmount(subscription)) {
            problems.add("SUBSCR_46");
        }
        if (rule47Term(subscription)) {
            problems.add("SUBSCR_47");
        }
        if (rule48Attempts(subscription)) {
            problems.add("SUBSCR_48");
        }
        if (rule49Score(subscription)) {
            problems.add("SUBSCR_49");
        }
        if (rule50Priority(subscription)) {
            problems.add("SUBSCR_50");
        }
        if (rule51RatePercent(subscription)) {
            problems.add("SUBSCR_51");
        }
        if (rule52Amount(subscription)) {
            problems.add("SUBSCR_52");
        }
        if (rule53FeeAmount(subscription)) {
            problems.add("SUBSCR_53");
        }
        if (rule54LimitAmount(subscription)) {
            problems.add("SUBSCR_54");
        }
        if (rule55Term(subscription)) {
            problems.add("SUBSCR_55");
        }
        if (rule56Attempts(subscription)) {
            problems.add("SUBSCR_56");
        }
        if (rule57Score(subscription)) {
            problems.add("SUBSCR_57");
        }
        if (rule58Priority(subscription)) {
            problems.add("SUBSCR_58");
        }
        if (rule59RatePercent(subscription)) {
            problems.add("SUBSCR_59");
        }
        if (rule60Amount(subscription)) {
            problems.add("SUBSCR_60");
        }
        if (rule61FeeAmount(subscription)) {
            problems.add("SUBSCR_61");
        }
        if (rule62LimitAmount(subscription)) {
            problems.add("SUBSCR_62");
        }
        if (rule63Term(subscription)) {
            problems.add("SUBSCR_63");
        }
        if (rule64Attempts(subscription)) {
            problems.add("SUBSCR_64");
        }
        if (rule65Score(subscription)) {
            problems.add("SUBSCR_65");
        }
        if (rule66Priority(subscription)) {
            problems.add("SUBSCR_66");
        }
        if (rule67RatePercent(subscription)) {
            problems.add("SUBSCR_67");
        }
        if (rule68Amount(subscription)) {
            problems.add("SUBSCR_68");
        }
        if (rule69FeeAmount(subscription)) {
            problems.add("SUBSCR_69");
        }
        if (rule70LimitAmount(subscription)) {
            problems.add("SUBSCR_70");
        }
        if (rule71Term(subscription)) {
            problems.add("SUBSCR_71");
        }
        if (rule72Attempts(subscription)) {
            problems.add("SUBSCR_72");
        }
        if (rule73Score(subscription)) {
            problems.add("SUBSCR_73");
        }
        if (rule74Priority(subscription)) {
            problems.add("SUBSCR_74");
        }
        if (rule75RatePercent(subscription)) {
            problems.add("SUBSCR_75");
        }
        if (rule76Amount(subscription)) {
            problems.add("SUBSCR_76");
        }
        if (rule77FeeAmount(subscription)) {
            problems.add("SUBSCR_77");
        }
        if (rule78LimitAmount(subscription)) {
            problems.add("SUBSCR_78");
        }
        if (rule79Term(subscription)) {
            problems.add("SUBSCR_79");
        }
        if (rule80Attempts(subscription)) {
            problems.add("SUBSCR_80");
        }
        if (rule81Score(subscription)) {
            problems.add("SUBSCR_81");
        }
        if (rule82Priority(subscription)) {
            problems.add("SUBSCR_82");
        }
        if (rule83RatePercent(subscription)) {
            problems.add("SUBSCR_83");
        }
        if (rule84Amount(subscription)) {
            problems.add("SUBSCR_84");
        }
        if (rule85FeeAmount(subscription)) {
            problems.add("SUBSCR_85");
        }
        if (rule86LimitAmount(subscription)) {
            problems.add("SUBSCR_86");
        }
        if (rule87Term(subscription)) {
            problems.add("SUBSCR_87");
        }
        if (rule88Attempts(subscription)) {
            problems.add("SUBSCR_88");
        }
        if (rule89Score(subscription)) {
            problems.add("SUBSCR_89");
        }
        if (rule90Priority(subscription)) {
            problems.add("SUBSCR_90");
        }
        if (rule91RatePercent(subscription)) {
            problems.add("SUBSCR_91");
        }
        if (rule92Amount(subscription)) {
            problems.add("SUBSCR_92");
        }
        if (rule93FeeAmount(subscription)) {
            problems.add("SUBSCR_93");
        }
        if (rule94LimitAmount(subscription)) {
            problems.add("SUBSCR_94");
        }
        if (rule95Term(subscription)) {
            problems.add("SUBSCR_95");
        }
        if (rule96Attempts(subscription)) {
            problems.add("SUBSCR_96");
        }
        if (rule97Score(subscription)) {
            problems.add("SUBSCR_97");
        }
        if (rule98Priority(subscription)) {
            problems.add("SUBSCR_98");
        }
        return problems;
    }

    /** SUBSCR_01: score < 28. */
    boolean rule1Score(Subscription subscription) {
        return subscription.getScore() < 28;
    }

    /** SUBSCR_02: priority < 15. */
    boolean rule2Priority(Subscription subscription) {
        return subscription.getPriority() < 15;
    }

    /** SUBSCR_03: ratePercent < 7.06. */
    boolean rule3RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("7.06")) < 0;
    }

    /** SUBSCR_04: amount < 250. */
    boolean rule4Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SUBSCR_05: feeAmount >= 500. */
    boolean rule5FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SUBSCR_06: limitAmount >= 500. */
    boolean rule6LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SUBSCR_07: term > 12. */
    boolean rule7Term(Subscription subscription) {
        return subscription.getTerm() > 12;
    }

    /** SUBSCR_08: attempts < 38. */
    boolean rule8Attempts(Subscription subscription) {
        return subscription.getAttempts() < 38;
    }

    /** SUBSCR_09: score > 11. */
    boolean rule9Score(Subscription subscription) {
        return subscription.getScore() > 11;
    }

    /** SUBSCR_10: priority > 10. */
    boolean rule10Priority(Subscription subscription) {
        return subscription.getPriority() > 10;
    }

    /** SUBSCR_11: ratePercent > 9.44. */
    boolean rule11RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("9.44")) > 0;
    }

    /** SUBSCR_12: amount < 25000. */
    boolean rule12Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SUBSCR_13: feeAmount > 2500. */
    boolean rule13FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SUBSCR_14: limitAmount >= 10000. */
    boolean rule14LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SUBSCR_15: term >= 26. */
    boolean rule15Term(Subscription subscription) {
        return subscription.getTerm() >= 26;
    }

    /** SUBSCR_16: attempts >= 28. */
    boolean rule16Attempts(Subscription subscription) {
        return subscription.getAttempts() >= 28;
    }

    /** SUBSCR_17: score < 26. */
    boolean rule17Score(Subscription subscription) {
        return subscription.getScore() < 26;
    }

    /** SUBSCR_18: priority >= 10. */
    boolean rule18Priority(Subscription subscription) {
        return subscription.getPriority() >= 10;
    }

    /** SUBSCR_19: ratePercent < 5.01. */
    boolean rule19RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("5.01")) < 0;
    }

    /** SUBSCR_20: amount >= 2500. */
    boolean rule20Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SUBSCR_21: feeAmount < 25000. */
    boolean rule21FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SUBSCR_22: limitAmount > 250. */
    boolean rule22LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SUBSCR_23: term > 18. */
    boolean rule23Term(Subscription subscription) {
        return subscription.getTerm() > 18;
    }

    /** SUBSCR_24: attempts > 16. */
    boolean rule24Attempts(Subscription subscription) {
        return subscription.getAttempts() > 16;
    }

    /** SUBSCR_25: score >= 37. */
    boolean rule25Score(Subscription subscription) {
        return subscription.getScore() >= 37;
    }

    /** SUBSCR_26: priority >= 6. */
    boolean rule26Priority(Subscription subscription) {
        return subscription.getPriority() >= 6;
    }

    /** SUBSCR_27: ratePercent > 20.63. */
    boolean rule27RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("20.63")) > 0;
    }

    /** SUBSCR_28: amount >= 5000. */
    boolean rule28Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SUBSCR_29: feeAmount < 25000. */
    boolean rule29FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SUBSCR_30: limitAmount >= 1000. */
    boolean rule30LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SUBSCR_31: term > 19. */
    boolean rule31Term(Subscription subscription) {
        return subscription.getTerm() > 19;
    }

    /** SUBSCR_32: attempts >= 13. */
    boolean rule32Attempts(Subscription subscription) {
        return subscription.getAttempts() >= 13;
    }

    /** SUBSCR_33: score < 20. */
    boolean rule33Score(Subscription subscription) {
        return subscription.getScore() < 20;
    }

    /** SUBSCR_34: priority > 15. */
    boolean rule34Priority(Subscription subscription) {
        return subscription.getPriority() > 15;
    }

    /** SUBSCR_35: ratePercent > 11.35. */
    boolean rule35RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("11.35")) > 0;
    }

    /** SUBSCR_36: amount > 2500. */
    boolean rule36Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SUBSCR_37: feeAmount >= 1000. */
    boolean rule37FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SUBSCR_38: limitAmount < 2500. */
    boolean rule38LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SUBSCR_39: term >= 16. */
    boolean rule39Term(Subscription subscription) {
        return subscription.getTerm() >= 16;
    }

    /** SUBSCR_40: attempts < 31. */
    boolean rule40Attempts(Subscription subscription) {
        return subscription.getAttempts() < 31;
    }

    /** SUBSCR_41: score > 15. */
    boolean rule41Score(Subscription subscription) {
        return subscription.getScore() > 15;
    }

    /** SUBSCR_42: priority > 20. */
    boolean rule42Priority(Subscription subscription) {
        return subscription.getPriority() > 20;
    }

    /** SUBSCR_43: ratePercent >= 16.6. */
    boolean rule43RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("16.6")) >= 0;
    }

    /** SUBSCR_44: amount > 1000. */
    boolean rule44Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SUBSCR_45: feeAmount > 250. */
    boolean rule45FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SUBSCR_46: limitAmount < 250. */
    boolean rule46LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SUBSCR_47: term > 27. */
    boolean rule47Term(Subscription subscription) {
        return subscription.getTerm() > 27;
    }

    /** SUBSCR_48: attempts < 36. */
    boolean rule48Attempts(Subscription subscription) {
        return subscription.getAttempts() < 36;
    }

    /** SUBSCR_49: score > 26. */
    boolean rule49Score(Subscription subscription) {
        return subscription.getScore() > 26;
    }

    /** SUBSCR_50: priority < 10. */
    boolean rule50Priority(Subscription subscription) {
        return subscription.getPriority() < 10;
    }

    /** SUBSCR_51: ratePercent > 23.89. */
    boolean rule51RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("23.89")) > 0;
    }

    /** SUBSCR_52: amount > 25000. */
    boolean rule52Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SUBSCR_53: feeAmount >= 500. */
    boolean rule53FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SUBSCR_54: limitAmount >= 1000. */
    boolean rule54LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SUBSCR_55: term >= 2. */
    boolean rule55Term(Subscription subscription) {
        return subscription.getTerm() >= 2;
    }

    /** SUBSCR_56: attempts >= 8. */
    boolean rule56Attempts(Subscription subscription) {
        return subscription.getAttempts() >= 8;
    }

    /** SUBSCR_57: score >= 15. */
    boolean rule57Score(Subscription subscription) {
        return subscription.getScore() >= 15;
    }

    /** SUBSCR_58: priority < 27. */
    boolean rule58Priority(Subscription subscription) {
        return subscription.getPriority() < 27;
    }

    /** SUBSCR_59: ratePercent >= 7.64. */
    boolean rule59RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("7.64")) >= 0;
    }

    /** SUBSCR_60: amount > 250. */
    boolean rule60Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SUBSCR_61: feeAmount > 5000. */
    boolean rule61FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SUBSCR_62: limitAmount < 25000. */
    boolean rule62LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SUBSCR_63: term < 4. */
    boolean rule63Term(Subscription subscription) {
        return subscription.getTerm() < 4;
    }

    /** SUBSCR_64: attempts > 8. */
    boolean rule64Attempts(Subscription subscription) {
        return subscription.getAttempts() > 8;
    }

    /** SUBSCR_65: score >= 36. */
    boolean rule65Score(Subscription subscription) {
        return subscription.getScore() >= 36;
    }

    /** SUBSCR_66: priority >= 33. */
    boolean rule66Priority(Subscription subscription) {
        return subscription.getPriority() >= 33;
    }

    /** SUBSCR_67: ratePercent > 18.23. */
    boolean rule67RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("18.23")) > 0;
    }

    /** SUBSCR_68: amount < 1000. */
    boolean rule68Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SUBSCR_69: feeAmount > 5000. */
    boolean rule69FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SUBSCR_70: limitAmount < 1000. */
    boolean rule70LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SUBSCR_71: term >= 34. */
    boolean rule71Term(Subscription subscription) {
        return subscription.getTerm() >= 34;
    }

    /** SUBSCR_72: attempts > 2. */
    boolean rule72Attempts(Subscription subscription) {
        return subscription.getAttempts() > 2;
    }

    /** SUBSCR_73: score > 32. */
    boolean rule73Score(Subscription subscription) {
        return subscription.getScore() > 32;
    }

    /** SUBSCR_74: priority >= 16. */
    boolean rule74Priority(Subscription subscription) {
        return subscription.getPriority() >= 16;
    }

    /** SUBSCR_75: ratePercent > 11.8. */
    boolean rule75RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("11.8")) > 0;
    }

    /** SUBSCR_76: amount >= 500. */
    boolean rule76Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SUBSCR_77: feeAmount >= 500. */
    boolean rule77FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SUBSCR_78: limitAmount < 25000. */
    boolean rule78LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SUBSCR_79: term >= 28. */
    boolean rule79Term(Subscription subscription) {
        return subscription.getTerm() >= 28;
    }

    /** SUBSCR_80: attempts < 19. */
    boolean rule80Attempts(Subscription subscription) {
        return subscription.getAttempts() < 19;
    }

    /** SUBSCR_81: score >= 4. */
    boolean rule81Score(Subscription subscription) {
        return subscription.getScore() >= 4;
    }

    /** SUBSCR_82: priority >= 22. */
    boolean rule82Priority(Subscription subscription) {
        return subscription.getPriority() >= 22;
    }

    /** SUBSCR_83: ratePercent < 29.38. */
    boolean rule83RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("29.38")) < 0;
    }

    /** SUBSCR_84: amount >= 2500. */
    boolean rule84Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SUBSCR_85: feeAmount > 250. */
    boolean rule85FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SUBSCR_86: limitAmount < 10000. */
    boolean rule86LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SUBSCR_87: term >= 4. */
    boolean rule87Term(Subscription subscription) {
        return subscription.getTerm() >= 4;
    }

    /** SUBSCR_88: attempts < 7. */
    boolean rule88Attempts(Subscription subscription) {
        return subscription.getAttempts() < 7;
    }

    /** SUBSCR_89: score > 12. */
    boolean rule89Score(Subscription subscription) {
        return subscription.getScore() > 12;
    }

    /** SUBSCR_90: priority >= 24. */
    boolean rule90Priority(Subscription subscription) {
        return subscription.getPriority() >= 24;
    }

    /** SUBSCR_91: ratePercent >= 16.66. */
    boolean rule91RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("16.66")) >= 0;
    }

    /** SUBSCR_92: amount < 1000. */
    boolean rule92Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SUBSCR_93: feeAmount < 2500. */
    boolean rule93FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SUBSCR_94: limitAmount < 5000. */
    boolean rule94LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SUBSCR_95: term >= 12. */
    boolean rule95Term(Subscription subscription) {
        return subscription.getTerm() >= 12;
    }

    /** SUBSCR_96: attempts < 14. */
    boolean rule96Attempts(Subscription subscription) {
        return subscription.getAttempts() < 14;
    }

    /** SUBSCR_97: score > 35. */
    boolean rule97Score(Subscription subscription) {
        return subscription.getScore() > 35;
    }

    /** SUBSCR_98: priority >= 31. */
    boolean rule98Priority(Subscription subscription) {
        return subscription.getPriority() >= 31;
    }
}

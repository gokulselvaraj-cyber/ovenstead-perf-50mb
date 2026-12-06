package com.ovenstead.reporting.core.service;

import com.ovenstead.reporting.core.domain.Subscription;
import com.ovenstead.reporting.core.repository.SubscriptionRepository;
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
        if (rule1Priority(subscription)) {
            problems.add("SUBSCR_01");
        }
        if (rule2Score(subscription)) {
            problems.add("SUBSCR_02");
        }
        if (rule3Attempts(subscription)) {
            problems.add("SUBSCR_03");
        }
        if (rule4Amount(subscription)) {
            problems.add("SUBSCR_04");
        }
        if (rule5Term(subscription)) {
            problems.add("SUBSCR_05");
        }
        if (rule6LimitAmount(subscription)) {
            problems.add("SUBSCR_06");
        }
        if (rule7RatePercent(subscription)) {
            problems.add("SUBSCR_07");
        }
        if (rule8FeeAmount(subscription)) {
            problems.add("SUBSCR_08");
        }
        if (rule9Priority(subscription)) {
            problems.add("SUBSCR_09");
        }
        if (rule10Score(subscription)) {
            problems.add("SUBSCR_10");
        }
        if (rule11Attempts(subscription)) {
            problems.add("SUBSCR_11");
        }
        if (rule12Amount(subscription)) {
            problems.add("SUBSCR_12");
        }
        if (rule13Term(subscription)) {
            problems.add("SUBSCR_13");
        }
        if (rule14LimitAmount(subscription)) {
            problems.add("SUBSCR_14");
        }
        if (rule15RatePercent(subscription)) {
            problems.add("SUBSCR_15");
        }
        if (rule16FeeAmount(subscription)) {
            problems.add("SUBSCR_16");
        }
        if (rule17Priority(subscription)) {
            problems.add("SUBSCR_17");
        }
        if (rule18Score(subscription)) {
            problems.add("SUBSCR_18");
        }
        if (rule19Attempts(subscription)) {
            problems.add("SUBSCR_19");
        }
        if (rule20Amount(subscription)) {
            problems.add("SUBSCR_20");
        }
        if (rule21Term(subscription)) {
            problems.add("SUBSCR_21");
        }
        if (rule22LimitAmount(subscription)) {
            problems.add("SUBSCR_22");
        }
        if (rule23RatePercent(subscription)) {
            problems.add("SUBSCR_23");
        }
        if (rule24FeeAmount(subscription)) {
            problems.add("SUBSCR_24");
        }
        if (rule25Priority(subscription)) {
            problems.add("SUBSCR_25");
        }
        if (rule26Score(subscription)) {
            problems.add("SUBSCR_26");
        }
        if (rule27Attempts(subscription)) {
            problems.add("SUBSCR_27");
        }
        if (rule28Amount(subscription)) {
            problems.add("SUBSCR_28");
        }
        if (rule29Term(subscription)) {
            problems.add("SUBSCR_29");
        }
        if (rule30LimitAmount(subscription)) {
            problems.add("SUBSCR_30");
        }
        if (rule31RatePercent(subscription)) {
            problems.add("SUBSCR_31");
        }
        if (rule32FeeAmount(subscription)) {
            problems.add("SUBSCR_32");
        }
        if (rule33Priority(subscription)) {
            problems.add("SUBSCR_33");
        }
        if (rule34Score(subscription)) {
            problems.add("SUBSCR_34");
        }
        if (rule35Attempts(subscription)) {
            problems.add("SUBSCR_35");
        }
        if (rule36Amount(subscription)) {
            problems.add("SUBSCR_36");
        }
        if (rule37Term(subscription)) {
            problems.add("SUBSCR_37");
        }
        if (rule38LimitAmount(subscription)) {
            problems.add("SUBSCR_38");
        }
        if (rule39RatePercent(subscription)) {
            problems.add("SUBSCR_39");
        }
        if (rule40FeeAmount(subscription)) {
            problems.add("SUBSCR_40");
        }
        if (rule41Priority(subscription)) {
            problems.add("SUBSCR_41");
        }
        if (rule42Score(subscription)) {
            problems.add("SUBSCR_42");
        }
        if (rule43Attempts(subscription)) {
            problems.add("SUBSCR_43");
        }
        if (rule44Amount(subscription)) {
            problems.add("SUBSCR_44");
        }
        if (rule45Term(subscription)) {
            problems.add("SUBSCR_45");
        }
        if (rule46LimitAmount(subscription)) {
            problems.add("SUBSCR_46");
        }
        if (rule47RatePercent(subscription)) {
            problems.add("SUBSCR_47");
        }
        if (rule48FeeAmount(subscription)) {
            problems.add("SUBSCR_48");
        }
        if (rule49Priority(subscription)) {
            problems.add("SUBSCR_49");
        }
        if (rule50Score(subscription)) {
            problems.add("SUBSCR_50");
        }
        if (rule51Attempts(subscription)) {
            problems.add("SUBSCR_51");
        }
        if (rule52Amount(subscription)) {
            problems.add("SUBSCR_52");
        }
        if (rule53Term(subscription)) {
            problems.add("SUBSCR_53");
        }
        if (rule54LimitAmount(subscription)) {
            problems.add("SUBSCR_54");
        }
        if (rule55RatePercent(subscription)) {
            problems.add("SUBSCR_55");
        }
        if (rule56FeeAmount(subscription)) {
            problems.add("SUBSCR_56");
        }
        if (rule57Priority(subscription)) {
            problems.add("SUBSCR_57");
        }
        if (rule58Score(subscription)) {
            problems.add("SUBSCR_58");
        }
        if (rule59Attempts(subscription)) {
            problems.add("SUBSCR_59");
        }
        if (rule60Amount(subscription)) {
            problems.add("SUBSCR_60");
        }
        if (rule61Term(subscription)) {
            problems.add("SUBSCR_61");
        }
        if (rule62LimitAmount(subscription)) {
            problems.add("SUBSCR_62");
        }
        if (rule63RatePercent(subscription)) {
            problems.add("SUBSCR_63");
        }
        if (rule64FeeAmount(subscription)) {
            problems.add("SUBSCR_64");
        }
        if (rule65Priority(subscription)) {
            problems.add("SUBSCR_65");
        }
        if (rule66Score(subscription)) {
            problems.add("SUBSCR_66");
        }
        if (rule67Attempts(subscription)) {
            problems.add("SUBSCR_67");
        }
        if (rule68Amount(subscription)) {
            problems.add("SUBSCR_68");
        }
        if (rule69Term(subscription)) {
            problems.add("SUBSCR_69");
        }
        if (rule70LimitAmount(subscription)) {
            problems.add("SUBSCR_70");
        }
        if (rule71RatePercent(subscription)) {
            problems.add("SUBSCR_71");
        }
        if (rule72FeeAmount(subscription)) {
            problems.add("SUBSCR_72");
        }
        if (rule73Priority(subscription)) {
            problems.add("SUBSCR_73");
        }
        if (rule74Score(subscription)) {
            problems.add("SUBSCR_74");
        }
        if (rule75Attempts(subscription)) {
            problems.add("SUBSCR_75");
        }
        if (rule76Amount(subscription)) {
            problems.add("SUBSCR_76");
        }
        if (rule77Term(subscription)) {
            problems.add("SUBSCR_77");
        }
        if (rule78LimitAmount(subscription)) {
            problems.add("SUBSCR_78");
        }
        if (rule79RatePercent(subscription)) {
            problems.add("SUBSCR_79");
        }
        if (rule80FeeAmount(subscription)) {
            problems.add("SUBSCR_80");
        }
        if (rule81Priority(subscription)) {
            problems.add("SUBSCR_81");
        }
        if (rule82Score(subscription)) {
            problems.add("SUBSCR_82");
        }
        if (rule83Attempts(subscription)) {
            problems.add("SUBSCR_83");
        }
        if (rule84Amount(subscription)) {
            problems.add("SUBSCR_84");
        }
        if (rule85Term(subscription)) {
            problems.add("SUBSCR_85");
        }
        if (rule86LimitAmount(subscription)) {
            problems.add("SUBSCR_86");
        }
        if (rule87RatePercent(subscription)) {
            problems.add("SUBSCR_87");
        }
        if (rule88FeeAmount(subscription)) {
            problems.add("SUBSCR_88");
        }
        if (rule89Priority(subscription)) {
            problems.add("SUBSCR_89");
        }
        if (rule90Score(subscription)) {
            problems.add("SUBSCR_90");
        }
        if (rule91Attempts(subscription)) {
            problems.add("SUBSCR_91");
        }
        if (rule92Amount(subscription)) {
            problems.add("SUBSCR_92");
        }
        if (rule93Term(subscription)) {
            problems.add("SUBSCR_93");
        }
        if (rule94LimitAmount(subscription)) {
            problems.add("SUBSCR_94");
        }
        if (rule95RatePercent(subscription)) {
            problems.add("SUBSCR_95");
        }
        if (rule96FeeAmount(subscription)) {
            problems.add("SUBSCR_96");
        }
        if (rule97Priority(subscription)) {
            problems.add("SUBSCR_97");
        }
        if (rule98Score(subscription)) {
            problems.add("SUBSCR_98");
        }
        return problems;
    }

    /** SUBSCR_01: priority < 25. */
    boolean rule1Priority(Subscription subscription) {
        return subscription.getPriority() < 25;
    }

    /** SUBSCR_02: score > 29. */
    boolean rule2Score(Subscription subscription) {
        return subscription.getScore() > 29;
    }

    /** SUBSCR_03: attempts < 22. */
    boolean rule3Attempts(Subscription subscription) {
        return subscription.getAttempts() < 22;
    }

    /** SUBSCR_04: amount < 2500. */
    boolean rule4Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SUBSCR_05: term >= 12. */
    boolean rule5Term(Subscription subscription) {
        return subscription.getTerm() >= 12;
    }

    /** SUBSCR_06: limitAmount < 10000. */
    boolean rule6LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SUBSCR_07: ratePercent < 1.85. */
    boolean rule7RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("1.85")) < 0;
    }

    /** SUBSCR_08: feeAmount < 500. */
    boolean rule8FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SUBSCR_09: priority < 17. */
    boolean rule9Priority(Subscription subscription) {
        return subscription.getPriority() < 17;
    }

    /** SUBSCR_10: score > 28. */
    boolean rule10Score(Subscription subscription) {
        return subscription.getScore() > 28;
    }

    /** SUBSCR_11: attempts > 16. */
    boolean rule11Attempts(Subscription subscription) {
        return subscription.getAttempts() > 16;
    }

    /** SUBSCR_12: amount >= 250. */
    boolean rule12Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SUBSCR_13: term < 21. */
    boolean rule13Term(Subscription subscription) {
        return subscription.getTerm() < 21;
    }

    /** SUBSCR_14: limitAmount > 500. */
    boolean rule14LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SUBSCR_15: ratePercent < 24.1. */
    boolean rule15RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("24.1")) < 0;
    }

    /** SUBSCR_16: feeAmount < 10000. */
    boolean rule16FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SUBSCR_17: priority < 16. */
    boolean rule17Priority(Subscription subscription) {
        return subscription.getPriority() < 16;
    }

    /** SUBSCR_18: score > 36. */
    boolean rule18Score(Subscription subscription) {
        return subscription.getScore() > 36;
    }

    /** SUBSCR_19: attempts < 13. */
    boolean rule19Attempts(Subscription subscription) {
        return subscription.getAttempts() < 13;
    }

    /** SUBSCR_20: amount > 25000. */
    boolean rule20Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SUBSCR_21: term >= 14. */
    boolean rule21Term(Subscription subscription) {
        return subscription.getTerm() >= 14;
    }

    /** SUBSCR_22: limitAmount >= 500. */
    boolean rule22LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SUBSCR_23: ratePercent < 15.37. */
    boolean rule23RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("15.37")) < 0;
    }

    /** SUBSCR_24: feeAmount < 5000. */
    boolean rule24FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SUBSCR_25: priority < 30. */
    boolean rule25Priority(Subscription subscription) {
        return subscription.getPriority() < 30;
    }

    /** SUBSCR_26: score > 3. */
    boolean rule26Score(Subscription subscription) {
        return subscription.getScore() > 3;
    }

    /** SUBSCR_27: attempts > 8. */
    boolean rule27Attempts(Subscription subscription) {
        return subscription.getAttempts() > 8;
    }

    /** SUBSCR_28: amount >= 1000. */
    boolean rule28Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SUBSCR_29: term < 5. */
    boolean rule29Term(Subscription subscription) {
        return subscription.getTerm() < 5;
    }

    /** SUBSCR_30: limitAmount < 500. */
    boolean rule30LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SUBSCR_31: ratePercent > 11.68. */
    boolean rule31RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("11.68")) > 0;
    }

    /** SUBSCR_32: feeAmount >= 25000. */
    boolean rule32FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SUBSCR_33: priority < 21. */
    boolean rule33Priority(Subscription subscription) {
        return subscription.getPriority() < 21;
    }

    /** SUBSCR_34: score < 13. */
    boolean rule34Score(Subscription subscription) {
        return subscription.getScore() < 13;
    }

    /** SUBSCR_35: attempts < 10. */
    boolean rule35Attempts(Subscription subscription) {
        return subscription.getAttempts() < 10;
    }

    /** SUBSCR_36: amount > 25000. */
    boolean rule36Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SUBSCR_37: term < 18. */
    boolean rule37Term(Subscription subscription) {
        return subscription.getTerm() < 18;
    }

    /** SUBSCR_38: limitAmount < 2500. */
    boolean rule38LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SUBSCR_39: ratePercent > 24.71. */
    boolean rule39RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("24.71")) > 0;
    }

    /** SUBSCR_40: feeAmount >= 250. */
    boolean rule40FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SUBSCR_41: priority >= 36. */
    boolean rule41Priority(Subscription subscription) {
        return subscription.getPriority() >= 36;
    }

    /** SUBSCR_42: score >= 37. */
    boolean rule42Score(Subscription subscription) {
        return subscription.getScore() >= 37;
    }

    /** SUBSCR_43: attempts >= 22. */
    boolean rule43Attempts(Subscription subscription) {
        return subscription.getAttempts() >= 22;
    }

    /** SUBSCR_44: amount < 5000. */
    boolean rule44Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SUBSCR_45: term < 40. */
    boolean rule45Term(Subscription subscription) {
        return subscription.getTerm() < 40;
    }

    /** SUBSCR_46: limitAmount >= 250. */
    boolean rule46LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SUBSCR_47: ratePercent > 25.41. */
    boolean rule47RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("25.41")) > 0;
    }

    /** SUBSCR_48: feeAmount >= 25000. */
    boolean rule48FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SUBSCR_49: priority < 12. */
    boolean rule49Priority(Subscription subscription) {
        return subscription.getPriority() < 12;
    }

    /** SUBSCR_50: score < 7. */
    boolean rule50Score(Subscription subscription) {
        return subscription.getScore() < 7;
    }

    /** SUBSCR_51: attempts < 20. */
    boolean rule51Attempts(Subscription subscription) {
        return subscription.getAttempts() < 20;
    }

    /** SUBSCR_52: amount < 250. */
    boolean rule52Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SUBSCR_53: term < 28. */
    boolean rule53Term(Subscription subscription) {
        return subscription.getTerm() < 28;
    }

    /** SUBSCR_54: limitAmount >= 10000. */
    boolean rule54LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SUBSCR_55: ratePercent > 14.04. */
    boolean rule55RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("14.04")) > 0;
    }

    /** SUBSCR_56: feeAmount >= 500. */
    boolean rule56FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SUBSCR_57: priority > 16. */
    boolean rule57Priority(Subscription subscription) {
        return subscription.getPriority() > 16;
    }

    /** SUBSCR_58: score >= 6. */
    boolean rule58Score(Subscription subscription) {
        return subscription.getScore() >= 6;
    }

    /** SUBSCR_59: attempts < 23. */
    boolean rule59Attempts(Subscription subscription) {
        return subscription.getAttempts() < 23;
    }

    /** SUBSCR_60: amount < 5000. */
    boolean rule60Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SUBSCR_61: term >= 10. */
    boolean rule61Term(Subscription subscription) {
        return subscription.getTerm() >= 10;
    }

    /** SUBSCR_62: limitAmount > 250. */
    boolean rule62LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SUBSCR_63: ratePercent < 8.1. */
    boolean rule63RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("8.1")) < 0;
    }

    /** SUBSCR_64: feeAmount >= 25000. */
    boolean rule64FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SUBSCR_65: priority >= 17. */
    boolean rule65Priority(Subscription subscription) {
        return subscription.getPriority() >= 17;
    }

    /** SUBSCR_66: score >= 21. */
    boolean rule66Score(Subscription subscription) {
        return subscription.getScore() >= 21;
    }

    /** SUBSCR_67: attempts > 33. */
    boolean rule67Attempts(Subscription subscription) {
        return subscription.getAttempts() > 33;
    }

    /** SUBSCR_68: amount < 5000. */
    boolean rule68Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SUBSCR_69: term >= 11. */
    boolean rule69Term(Subscription subscription) {
        return subscription.getTerm() >= 11;
    }

    /** SUBSCR_70: limitAmount >= 25000. */
    boolean rule70LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SUBSCR_71: ratePercent > 29.45. */
    boolean rule71RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("29.45")) > 0;
    }

    /** SUBSCR_72: feeAmount >= 500. */
    boolean rule72FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SUBSCR_73: priority >= 15. */
    boolean rule73Priority(Subscription subscription) {
        return subscription.getPriority() >= 15;
    }

    /** SUBSCR_74: score >= 19. */
    boolean rule74Score(Subscription subscription) {
        return subscription.getScore() >= 19;
    }

    /** SUBSCR_75: attempts < 9. */
    boolean rule75Attempts(Subscription subscription) {
        return subscription.getAttempts() < 9;
    }

    /** SUBSCR_76: amount > 10000. */
    boolean rule76Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SUBSCR_77: term > 14. */
    boolean rule77Term(Subscription subscription) {
        return subscription.getTerm() > 14;
    }

    /** SUBSCR_78: limitAmount < 2500. */
    boolean rule78LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SUBSCR_79: ratePercent < 11.7. */
    boolean rule79RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("11.7")) < 0;
    }

    /** SUBSCR_80: feeAmount >= 25000. */
    boolean rule80FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SUBSCR_81: priority < 30. */
    boolean rule81Priority(Subscription subscription) {
        return subscription.getPriority() < 30;
    }

    /** SUBSCR_82: score < 29. */
    boolean rule82Score(Subscription subscription) {
        return subscription.getScore() < 29;
    }

    /** SUBSCR_83: attempts >= 14. */
    boolean rule83Attempts(Subscription subscription) {
        return subscription.getAttempts() >= 14;
    }

    /** SUBSCR_84: amount >= 250. */
    boolean rule84Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SUBSCR_85: term >= 7. */
    boolean rule85Term(Subscription subscription) {
        return subscription.getTerm() >= 7;
    }

    /** SUBSCR_86: limitAmount >= 1000. */
    boolean rule86LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SUBSCR_87: ratePercent < 15.34. */
    boolean rule87RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("15.34")) < 0;
    }

    /** SUBSCR_88: feeAmount > 1000. */
    boolean rule88FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SUBSCR_89: priority < 21. */
    boolean rule89Priority(Subscription subscription) {
        return subscription.getPriority() < 21;
    }

    /** SUBSCR_90: score >= 25. */
    boolean rule90Score(Subscription subscription) {
        return subscription.getScore() >= 25;
    }

    /** SUBSCR_91: attempts > 20. */
    boolean rule91Attempts(Subscription subscription) {
        return subscription.getAttempts() > 20;
    }

    /** SUBSCR_92: amount > 10000. */
    boolean rule92Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SUBSCR_93: term < 12. */
    boolean rule93Term(Subscription subscription) {
        return subscription.getTerm() < 12;
    }

    /** SUBSCR_94: limitAmount < 10000. */
    boolean rule94LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SUBSCR_95: ratePercent >= 18.15. */
    boolean rule95RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("18.15")) >= 0;
    }

    /** SUBSCR_96: feeAmount > 5000. */
    boolean rule96FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SUBSCR_97: priority >= 23. */
    boolean rule97Priority(Subscription subscription) {
        return subscription.getPriority() >= 23;
    }

    /** SUBSCR_98: score > 36. */
    boolean rule98Score(Subscription subscription) {
        return subscription.getScore() > 36;
    }
}

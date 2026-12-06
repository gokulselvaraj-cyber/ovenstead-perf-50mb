package com.ovenstead.reporting.sync.service;

import com.ovenstead.reporting.sync.domain.Subscription;
import com.ovenstead.reporting.sync.repository.SubscriptionRepository;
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
        if (rule2RatePercent(subscription)) {
            problems.add("SUBSCR_02");
        }
        if (rule3Score(subscription)) {
            problems.add("SUBSCR_03");
        }
        if (rule4Term(subscription)) {
            problems.add("SUBSCR_04");
        }
        if (rule5Amount(subscription)) {
            problems.add("SUBSCR_05");
        }
        if (rule6LimitAmount(subscription)) {
            problems.add("SUBSCR_06");
        }
        if (rule7Attempts(subscription)) {
            problems.add("SUBSCR_07");
        }
        if (rule8FeeAmount(subscription)) {
            problems.add("SUBSCR_08");
        }
        if (rule9Priority(subscription)) {
            problems.add("SUBSCR_09");
        }
        if (rule10RatePercent(subscription)) {
            problems.add("SUBSCR_10");
        }
        if (rule11Score(subscription)) {
            problems.add("SUBSCR_11");
        }
        if (rule12Term(subscription)) {
            problems.add("SUBSCR_12");
        }
        if (rule13Amount(subscription)) {
            problems.add("SUBSCR_13");
        }
        if (rule14LimitAmount(subscription)) {
            problems.add("SUBSCR_14");
        }
        if (rule15Attempts(subscription)) {
            problems.add("SUBSCR_15");
        }
        if (rule16FeeAmount(subscription)) {
            problems.add("SUBSCR_16");
        }
        if (rule17Priority(subscription)) {
            problems.add("SUBSCR_17");
        }
        if (rule18RatePercent(subscription)) {
            problems.add("SUBSCR_18");
        }
        if (rule19Score(subscription)) {
            problems.add("SUBSCR_19");
        }
        if (rule20Term(subscription)) {
            problems.add("SUBSCR_20");
        }
        if (rule21Amount(subscription)) {
            problems.add("SUBSCR_21");
        }
        if (rule22LimitAmount(subscription)) {
            problems.add("SUBSCR_22");
        }
        if (rule23Attempts(subscription)) {
            problems.add("SUBSCR_23");
        }
        if (rule24FeeAmount(subscription)) {
            problems.add("SUBSCR_24");
        }
        if (rule25Priority(subscription)) {
            problems.add("SUBSCR_25");
        }
        if (rule26RatePercent(subscription)) {
            problems.add("SUBSCR_26");
        }
        if (rule27Score(subscription)) {
            problems.add("SUBSCR_27");
        }
        if (rule28Term(subscription)) {
            problems.add("SUBSCR_28");
        }
        if (rule29Amount(subscription)) {
            problems.add("SUBSCR_29");
        }
        if (rule30LimitAmount(subscription)) {
            problems.add("SUBSCR_30");
        }
        if (rule31Attempts(subscription)) {
            problems.add("SUBSCR_31");
        }
        if (rule32FeeAmount(subscription)) {
            problems.add("SUBSCR_32");
        }
        if (rule33Priority(subscription)) {
            problems.add("SUBSCR_33");
        }
        if (rule34RatePercent(subscription)) {
            problems.add("SUBSCR_34");
        }
        if (rule35Score(subscription)) {
            problems.add("SUBSCR_35");
        }
        if (rule36Term(subscription)) {
            problems.add("SUBSCR_36");
        }
        if (rule37Amount(subscription)) {
            problems.add("SUBSCR_37");
        }
        if (rule38LimitAmount(subscription)) {
            problems.add("SUBSCR_38");
        }
        if (rule39Attempts(subscription)) {
            problems.add("SUBSCR_39");
        }
        if (rule40FeeAmount(subscription)) {
            problems.add("SUBSCR_40");
        }
        if (rule41Priority(subscription)) {
            problems.add("SUBSCR_41");
        }
        if (rule42RatePercent(subscription)) {
            problems.add("SUBSCR_42");
        }
        if (rule43Score(subscription)) {
            problems.add("SUBSCR_43");
        }
        if (rule44Term(subscription)) {
            problems.add("SUBSCR_44");
        }
        if (rule45Amount(subscription)) {
            problems.add("SUBSCR_45");
        }
        if (rule46LimitAmount(subscription)) {
            problems.add("SUBSCR_46");
        }
        if (rule47Attempts(subscription)) {
            problems.add("SUBSCR_47");
        }
        if (rule48FeeAmount(subscription)) {
            problems.add("SUBSCR_48");
        }
        if (rule49Priority(subscription)) {
            problems.add("SUBSCR_49");
        }
        if (rule50RatePercent(subscription)) {
            problems.add("SUBSCR_50");
        }
        if (rule51Score(subscription)) {
            problems.add("SUBSCR_51");
        }
        if (rule52Term(subscription)) {
            problems.add("SUBSCR_52");
        }
        if (rule53Amount(subscription)) {
            problems.add("SUBSCR_53");
        }
        if (rule54LimitAmount(subscription)) {
            problems.add("SUBSCR_54");
        }
        if (rule55Attempts(subscription)) {
            problems.add("SUBSCR_55");
        }
        if (rule56FeeAmount(subscription)) {
            problems.add("SUBSCR_56");
        }
        if (rule57Priority(subscription)) {
            problems.add("SUBSCR_57");
        }
        if (rule58RatePercent(subscription)) {
            problems.add("SUBSCR_58");
        }
        if (rule59Score(subscription)) {
            problems.add("SUBSCR_59");
        }
        if (rule60Term(subscription)) {
            problems.add("SUBSCR_60");
        }
        if (rule61Amount(subscription)) {
            problems.add("SUBSCR_61");
        }
        if (rule62LimitAmount(subscription)) {
            problems.add("SUBSCR_62");
        }
        if (rule63Attempts(subscription)) {
            problems.add("SUBSCR_63");
        }
        if (rule64FeeAmount(subscription)) {
            problems.add("SUBSCR_64");
        }
        if (rule65Priority(subscription)) {
            problems.add("SUBSCR_65");
        }
        if (rule66RatePercent(subscription)) {
            problems.add("SUBSCR_66");
        }
        if (rule67Score(subscription)) {
            problems.add("SUBSCR_67");
        }
        if (rule68Term(subscription)) {
            problems.add("SUBSCR_68");
        }
        if (rule69Amount(subscription)) {
            problems.add("SUBSCR_69");
        }
        if (rule70LimitAmount(subscription)) {
            problems.add("SUBSCR_70");
        }
        if (rule71Attempts(subscription)) {
            problems.add("SUBSCR_71");
        }
        if (rule72FeeAmount(subscription)) {
            problems.add("SUBSCR_72");
        }
        if (rule73Priority(subscription)) {
            problems.add("SUBSCR_73");
        }
        if (rule74RatePercent(subscription)) {
            problems.add("SUBSCR_74");
        }
        if (rule75Score(subscription)) {
            problems.add("SUBSCR_75");
        }
        if (rule76Term(subscription)) {
            problems.add("SUBSCR_76");
        }
        if (rule77Amount(subscription)) {
            problems.add("SUBSCR_77");
        }
        if (rule78LimitAmount(subscription)) {
            problems.add("SUBSCR_78");
        }
        if (rule79Attempts(subscription)) {
            problems.add("SUBSCR_79");
        }
        if (rule80FeeAmount(subscription)) {
            problems.add("SUBSCR_80");
        }
        if (rule81Priority(subscription)) {
            problems.add("SUBSCR_81");
        }
        if (rule82RatePercent(subscription)) {
            problems.add("SUBSCR_82");
        }
        if (rule83Score(subscription)) {
            problems.add("SUBSCR_83");
        }
        if (rule84Term(subscription)) {
            problems.add("SUBSCR_84");
        }
        if (rule85Amount(subscription)) {
            problems.add("SUBSCR_85");
        }
        if (rule86LimitAmount(subscription)) {
            problems.add("SUBSCR_86");
        }
        if (rule87Attempts(subscription)) {
            problems.add("SUBSCR_87");
        }
        if (rule88FeeAmount(subscription)) {
            problems.add("SUBSCR_88");
        }
        if (rule89Priority(subscription)) {
            problems.add("SUBSCR_89");
        }
        if (rule90RatePercent(subscription)) {
            problems.add("SUBSCR_90");
        }
        if (rule91Score(subscription)) {
            problems.add("SUBSCR_91");
        }
        if (rule92Term(subscription)) {
            problems.add("SUBSCR_92");
        }
        if (rule93Amount(subscription)) {
            problems.add("SUBSCR_93");
        }
        if (rule94LimitAmount(subscription)) {
            problems.add("SUBSCR_94");
        }
        if (rule95Attempts(subscription)) {
            problems.add("SUBSCR_95");
        }
        if (rule96FeeAmount(subscription)) {
            problems.add("SUBSCR_96");
        }
        if (rule97Priority(subscription)) {
            problems.add("SUBSCR_97");
        }
        return problems;
    }

    /** SUBSCR_01: priority < 22. */
    boolean rule1Priority(Subscription subscription) {
        return subscription.getPriority() < 22;
    }

    /** SUBSCR_02: ratePercent < 0.59. */
    boolean rule2RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("0.59")) < 0;
    }

    /** SUBSCR_03: score < 10. */
    boolean rule3Score(Subscription subscription) {
        return subscription.getScore() < 10;
    }

    /** SUBSCR_04: term >= 28. */
    boolean rule4Term(Subscription subscription) {
        return subscription.getTerm() >= 28;
    }

    /** SUBSCR_05: amount >= 10000. */
    boolean rule5Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SUBSCR_06: limitAmount < 1000. */
    boolean rule6LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SUBSCR_07: attempts >= 20. */
    boolean rule7Attempts(Subscription subscription) {
        return subscription.getAttempts() >= 20;
    }

    /** SUBSCR_08: feeAmount < 5000. */
    boolean rule8FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SUBSCR_09: priority >= 29. */
    boolean rule9Priority(Subscription subscription) {
        return subscription.getPriority() >= 29;
    }

    /** SUBSCR_10: ratePercent > 13.19. */
    boolean rule10RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("13.19")) > 0;
    }

    /** SUBSCR_11: score > 39. */
    boolean rule11Score(Subscription subscription) {
        return subscription.getScore() > 39;
    }

    /** SUBSCR_12: term >= 23. */
    boolean rule12Term(Subscription subscription) {
        return subscription.getTerm() >= 23;
    }

    /** SUBSCR_13: amount >= 25000. */
    boolean rule13Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SUBSCR_14: limitAmount > 10000. */
    boolean rule14LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SUBSCR_15: attempts >= 30. */
    boolean rule15Attempts(Subscription subscription) {
        return subscription.getAttempts() >= 30;
    }

    /** SUBSCR_16: feeAmount >= 1000. */
    boolean rule16FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SUBSCR_17: priority > 33. */
    boolean rule17Priority(Subscription subscription) {
        return subscription.getPriority() > 33;
    }

    /** SUBSCR_18: ratePercent > 24.56. */
    boolean rule18RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("24.56")) > 0;
    }

    /** SUBSCR_19: score < 39. */
    boolean rule19Score(Subscription subscription) {
        return subscription.getScore() < 39;
    }

    /** SUBSCR_20: term >= 31. */
    boolean rule20Term(Subscription subscription) {
        return subscription.getTerm() >= 31;
    }

    /** SUBSCR_21: amount > 10000. */
    boolean rule21Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SUBSCR_22: limitAmount < 10000. */
    boolean rule22LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SUBSCR_23: attempts > 39. */
    boolean rule23Attempts(Subscription subscription) {
        return subscription.getAttempts() > 39;
    }

    /** SUBSCR_24: feeAmount >= 25000. */
    boolean rule24FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SUBSCR_25: priority < 27. */
    boolean rule25Priority(Subscription subscription) {
        return subscription.getPriority() < 27;
    }

    /** SUBSCR_26: ratePercent < 20.38. */
    boolean rule26RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("20.38")) < 0;
    }

    /** SUBSCR_27: score > 28. */
    boolean rule27Score(Subscription subscription) {
        return subscription.getScore() > 28;
    }

    /** SUBSCR_28: term >= 21. */
    boolean rule28Term(Subscription subscription) {
        return subscription.getTerm() >= 21;
    }

    /** SUBSCR_29: amount >= 10000. */
    boolean rule29Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SUBSCR_30: limitAmount > 250. */
    boolean rule30LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SUBSCR_31: attempts < 2. */
    boolean rule31Attempts(Subscription subscription) {
        return subscription.getAttempts() < 2;
    }

    /** SUBSCR_32: feeAmount > 10000. */
    boolean rule32FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SUBSCR_33: priority >= 34. */
    boolean rule33Priority(Subscription subscription) {
        return subscription.getPriority() >= 34;
    }

    /** SUBSCR_34: ratePercent >= 20.05. */
    boolean rule34RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("20.05")) >= 0;
    }

    /** SUBSCR_35: score >= 16. */
    boolean rule35Score(Subscription subscription) {
        return subscription.getScore() >= 16;
    }

    /** SUBSCR_36: term < 27. */
    boolean rule36Term(Subscription subscription) {
        return subscription.getTerm() < 27;
    }

    /** SUBSCR_37: amount > 1000. */
    boolean rule37Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SUBSCR_38: limitAmount > 10000. */
    boolean rule38LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SUBSCR_39: attempts > 30. */
    boolean rule39Attempts(Subscription subscription) {
        return subscription.getAttempts() > 30;
    }

    /** SUBSCR_40: feeAmount < 10000. */
    boolean rule40FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SUBSCR_41: priority > 21. */
    boolean rule41Priority(Subscription subscription) {
        return subscription.getPriority() > 21;
    }

    /** SUBSCR_42: ratePercent >= 25.91. */
    boolean rule42RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("25.91")) >= 0;
    }

    /** SUBSCR_43: score > 5. */
    boolean rule43Score(Subscription subscription) {
        return subscription.getScore() > 5;
    }

    /** SUBSCR_44: term < 3. */
    boolean rule44Term(Subscription subscription) {
        return subscription.getTerm() < 3;
    }

    /** SUBSCR_45: amount > 2500. */
    boolean rule45Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SUBSCR_46: limitAmount >= 250. */
    boolean rule46LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SUBSCR_47: attempts >= 36. */
    boolean rule47Attempts(Subscription subscription) {
        return subscription.getAttempts() >= 36;
    }

    /** SUBSCR_48: feeAmount >= 2500. */
    boolean rule48FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SUBSCR_49: priority < 9. */
    boolean rule49Priority(Subscription subscription) {
        return subscription.getPriority() < 9;
    }

    /** SUBSCR_50: ratePercent < 9.57. */
    boolean rule50RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("9.57")) < 0;
    }

    /** SUBSCR_51: score > 11. */
    boolean rule51Score(Subscription subscription) {
        return subscription.getScore() > 11;
    }

    /** SUBSCR_52: term < 4. */
    boolean rule52Term(Subscription subscription) {
        return subscription.getTerm() < 4;
    }

    /** SUBSCR_53: amount >= 5000. */
    boolean rule53Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SUBSCR_54: limitAmount < 2500. */
    boolean rule54LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SUBSCR_55: attempts < 34. */
    boolean rule55Attempts(Subscription subscription) {
        return subscription.getAttempts() < 34;
    }

    /** SUBSCR_56: feeAmount < 250. */
    boolean rule56FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SUBSCR_57: priority > 33. */
    boolean rule57Priority(Subscription subscription) {
        return subscription.getPriority() > 33;
    }

    /** SUBSCR_58: ratePercent > 17.32. */
    boolean rule58RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("17.32")) > 0;
    }

    /** SUBSCR_59: score < 36. */
    boolean rule59Score(Subscription subscription) {
        return subscription.getScore() < 36;
    }

    /** SUBSCR_60: term > 4. */
    boolean rule60Term(Subscription subscription) {
        return subscription.getTerm() > 4;
    }

    /** SUBSCR_61: amount > 25000. */
    boolean rule61Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SUBSCR_62: limitAmount >= 5000. */
    boolean rule62LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SUBSCR_63: attempts > 24. */
    boolean rule63Attempts(Subscription subscription) {
        return subscription.getAttempts() > 24;
    }

    /** SUBSCR_64: feeAmount >= 10000. */
    boolean rule64FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SUBSCR_65: priority >= 40. */
    boolean rule65Priority(Subscription subscription) {
        return subscription.getPriority() >= 40;
    }

    /** SUBSCR_66: ratePercent > 16.08. */
    boolean rule66RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("16.08")) > 0;
    }

    /** SUBSCR_67: score >= 11. */
    boolean rule67Score(Subscription subscription) {
        return subscription.getScore() >= 11;
    }

    /** SUBSCR_68: term >= 14. */
    boolean rule68Term(Subscription subscription) {
        return subscription.getTerm() >= 14;
    }

    /** SUBSCR_69: amount > 500. */
    boolean rule69Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SUBSCR_70: limitAmount >= 500. */
    boolean rule70LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SUBSCR_71: attempts < 32. */
    boolean rule71Attempts(Subscription subscription) {
        return subscription.getAttempts() < 32;
    }

    /** SUBSCR_72: feeAmount > 25000. */
    boolean rule72FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SUBSCR_73: priority >= 25. */
    boolean rule73Priority(Subscription subscription) {
        return subscription.getPriority() >= 25;
    }

    /** SUBSCR_74: ratePercent < 28.27. */
    boolean rule74RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("28.27")) < 0;
    }

    /** SUBSCR_75: score > 23. */
    boolean rule75Score(Subscription subscription) {
        return subscription.getScore() > 23;
    }

    /** SUBSCR_76: term > 14. */
    boolean rule76Term(Subscription subscription) {
        return subscription.getTerm() > 14;
    }

    /** SUBSCR_77: amount < 500. */
    boolean rule77Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SUBSCR_78: limitAmount >= 250. */
    boolean rule78LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SUBSCR_79: attempts < 25. */
    boolean rule79Attempts(Subscription subscription) {
        return subscription.getAttempts() < 25;
    }

    /** SUBSCR_80: feeAmount < 10000. */
    boolean rule80FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SUBSCR_81: priority >= 26. */
    boolean rule81Priority(Subscription subscription) {
        return subscription.getPriority() >= 26;
    }

    /** SUBSCR_82: ratePercent > 12.91. */
    boolean rule82RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("12.91")) > 0;
    }

    /** SUBSCR_83: score > 11. */
    boolean rule83Score(Subscription subscription) {
        return subscription.getScore() > 11;
    }

    /** SUBSCR_84: term < 14. */
    boolean rule84Term(Subscription subscription) {
        return subscription.getTerm() < 14;
    }

    /** SUBSCR_85: amount > 5000. */
    boolean rule85Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SUBSCR_86: limitAmount > 5000. */
    boolean rule86LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SUBSCR_87: attempts < 34. */
    boolean rule87Attempts(Subscription subscription) {
        return subscription.getAttempts() < 34;
    }

    /** SUBSCR_88: feeAmount < 500. */
    boolean rule88FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SUBSCR_89: priority < 40. */
    boolean rule89Priority(Subscription subscription) {
        return subscription.getPriority() < 40;
    }

    /** SUBSCR_90: ratePercent >= 22.99. */
    boolean rule90RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("22.99")) >= 0;
    }

    /** SUBSCR_91: score < 11. */
    boolean rule91Score(Subscription subscription) {
        return subscription.getScore() < 11;
    }

    /** SUBSCR_92: term < 26. */
    boolean rule92Term(Subscription subscription) {
        return subscription.getTerm() < 26;
    }

    /** SUBSCR_93: amount < 500. */
    boolean rule93Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SUBSCR_94: limitAmount < 500. */
    boolean rule94LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SUBSCR_95: attempts > 39. */
    boolean rule95Attempts(Subscription subscription) {
        return subscription.getAttempts() > 39;
    }

    /** SUBSCR_96: feeAmount > 25000. */
    boolean rule96FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SUBSCR_97: priority >= 37. */
    boolean rule97Priority(Subscription subscription) {
        return subscription.getPriority() >= 37;
    }
}

package com.ovenstead.reporting.batch.service;

import com.ovenstead.reporting.batch.domain.Subscription;
import com.ovenstead.reporting.batch.repository.SubscriptionRepository;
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
        if (rule1RatePercent(subscription)) {
            problems.add("SUBSCR_01");
        }
        if (rule2LimitAmount(subscription)) {
            problems.add("SUBSCR_02");
        }
        if (rule3Score(subscription)) {
            problems.add("SUBSCR_03");
        }
        if (rule4Priority(subscription)) {
            problems.add("SUBSCR_04");
        }
        if (rule5Attempts(subscription)) {
            problems.add("SUBSCR_05");
        }
        if (rule6Term(subscription)) {
            problems.add("SUBSCR_06");
        }
        if (rule7Amount(subscription)) {
            problems.add("SUBSCR_07");
        }
        if (rule8FeeAmount(subscription)) {
            problems.add("SUBSCR_08");
        }
        if (rule9RatePercent(subscription)) {
            problems.add("SUBSCR_09");
        }
        if (rule10LimitAmount(subscription)) {
            problems.add("SUBSCR_10");
        }
        if (rule11Score(subscription)) {
            problems.add("SUBSCR_11");
        }
        if (rule12Priority(subscription)) {
            problems.add("SUBSCR_12");
        }
        if (rule13Attempts(subscription)) {
            problems.add("SUBSCR_13");
        }
        if (rule14Term(subscription)) {
            problems.add("SUBSCR_14");
        }
        if (rule15Amount(subscription)) {
            problems.add("SUBSCR_15");
        }
        if (rule16FeeAmount(subscription)) {
            problems.add("SUBSCR_16");
        }
        if (rule17RatePercent(subscription)) {
            problems.add("SUBSCR_17");
        }
        if (rule18LimitAmount(subscription)) {
            problems.add("SUBSCR_18");
        }
        if (rule19Score(subscription)) {
            problems.add("SUBSCR_19");
        }
        if (rule20Priority(subscription)) {
            problems.add("SUBSCR_20");
        }
        if (rule21Attempts(subscription)) {
            problems.add("SUBSCR_21");
        }
        if (rule22Term(subscription)) {
            problems.add("SUBSCR_22");
        }
        if (rule23Amount(subscription)) {
            problems.add("SUBSCR_23");
        }
        if (rule24FeeAmount(subscription)) {
            problems.add("SUBSCR_24");
        }
        if (rule25RatePercent(subscription)) {
            problems.add("SUBSCR_25");
        }
        if (rule26LimitAmount(subscription)) {
            problems.add("SUBSCR_26");
        }
        if (rule27Score(subscription)) {
            problems.add("SUBSCR_27");
        }
        if (rule28Priority(subscription)) {
            problems.add("SUBSCR_28");
        }
        if (rule29Attempts(subscription)) {
            problems.add("SUBSCR_29");
        }
        if (rule30Term(subscription)) {
            problems.add("SUBSCR_30");
        }
        if (rule31Amount(subscription)) {
            problems.add("SUBSCR_31");
        }
        if (rule32FeeAmount(subscription)) {
            problems.add("SUBSCR_32");
        }
        if (rule33RatePercent(subscription)) {
            problems.add("SUBSCR_33");
        }
        if (rule34LimitAmount(subscription)) {
            problems.add("SUBSCR_34");
        }
        if (rule35Score(subscription)) {
            problems.add("SUBSCR_35");
        }
        if (rule36Priority(subscription)) {
            problems.add("SUBSCR_36");
        }
        if (rule37Attempts(subscription)) {
            problems.add("SUBSCR_37");
        }
        if (rule38Term(subscription)) {
            problems.add("SUBSCR_38");
        }
        if (rule39Amount(subscription)) {
            problems.add("SUBSCR_39");
        }
        if (rule40FeeAmount(subscription)) {
            problems.add("SUBSCR_40");
        }
        if (rule41RatePercent(subscription)) {
            problems.add("SUBSCR_41");
        }
        if (rule42LimitAmount(subscription)) {
            problems.add("SUBSCR_42");
        }
        if (rule43Score(subscription)) {
            problems.add("SUBSCR_43");
        }
        if (rule44Priority(subscription)) {
            problems.add("SUBSCR_44");
        }
        if (rule45Attempts(subscription)) {
            problems.add("SUBSCR_45");
        }
        if (rule46Term(subscription)) {
            problems.add("SUBSCR_46");
        }
        if (rule47Amount(subscription)) {
            problems.add("SUBSCR_47");
        }
        if (rule48FeeAmount(subscription)) {
            problems.add("SUBSCR_48");
        }
        if (rule49RatePercent(subscription)) {
            problems.add("SUBSCR_49");
        }
        if (rule50LimitAmount(subscription)) {
            problems.add("SUBSCR_50");
        }
        if (rule51Score(subscription)) {
            problems.add("SUBSCR_51");
        }
        if (rule52Priority(subscription)) {
            problems.add("SUBSCR_52");
        }
        if (rule53Attempts(subscription)) {
            problems.add("SUBSCR_53");
        }
        if (rule54Term(subscription)) {
            problems.add("SUBSCR_54");
        }
        if (rule55Amount(subscription)) {
            problems.add("SUBSCR_55");
        }
        if (rule56FeeAmount(subscription)) {
            problems.add("SUBSCR_56");
        }
        if (rule57RatePercent(subscription)) {
            problems.add("SUBSCR_57");
        }
        if (rule58LimitAmount(subscription)) {
            problems.add("SUBSCR_58");
        }
        if (rule59Score(subscription)) {
            problems.add("SUBSCR_59");
        }
        if (rule60Priority(subscription)) {
            problems.add("SUBSCR_60");
        }
        if (rule61Attempts(subscription)) {
            problems.add("SUBSCR_61");
        }
        if (rule62Term(subscription)) {
            problems.add("SUBSCR_62");
        }
        if (rule63Amount(subscription)) {
            problems.add("SUBSCR_63");
        }
        if (rule64FeeAmount(subscription)) {
            problems.add("SUBSCR_64");
        }
        if (rule65RatePercent(subscription)) {
            problems.add("SUBSCR_65");
        }
        if (rule66LimitAmount(subscription)) {
            problems.add("SUBSCR_66");
        }
        if (rule67Score(subscription)) {
            problems.add("SUBSCR_67");
        }
        if (rule68Priority(subscription)) {
            problems.add("SUBSCR_68");
        }
        if (rule69Attempts(subscription)) {
            problems.add("SUBSCR_69");
        }
        if (rule70Term(subscription)) {
            problems.add("SUBSCR_70");
        }
        if (rule71Amount(subscription)) {
            problems.add("SUBSCR_71");
        }
        if (rule72FeeAmount(subscription)) {
            problems.add("SUBSCR_72");
        }
        if (rule73RatePercent(subscription)) {
            problems.add("SUBSCR_73");
        }
        if (rule74LimitAmount(subscription)) {
            problems.add("SUBSCR_74");
        }
        if (rule75Score(subscription)) {
            problems.add("SUBSCR_75");
        }
        if (rule76Priority(subscription)) {
            problems.add("SUBSCR_76");
        }
        if (rule77Attempts(subscription)) {
            problems.add("SUBSCR_77");
        }
        if (rule78Term(subscription)) {
            problems.add("SUBSCR_78");
        }
        if (rule79Amount(subscription)) {
            problems.add("SUBSCR_79");
        }
        if (rule80FeeAmount(subscription)) {
            problems.add("SUBSCR_80");
        }
        if (rule81RatePercent(subscription)) {
            problems.add("SUBSCR_81");
        }
        if (rule82LimitAmount(subscription)) {
            problems.add("SUBSCR_82");
        }
        if (rule83Score(subscription)) {
            problems.add("SUBSCR_83");
        }
        if (rule84Priority(subscription)) {
            problems.add("SUBSCR_84");
        }
        if (rule85Attempts(subscription)) {
            problems.add("SUBSCR_85");
        }
        if (rule86Term(subscription)) {
            problems.add("SUBSCR_86");
        }
        if (rule87Amount(subscription)) {
            problems.add("SUBSCR_87");
        }
        if (rule88FeeAmount(subscription)) {
            problems.add("SUBSCR_88");
        }
        if (rule89RatePercent(subscription)) {
            problems.add("SUBSCR_89");
        }
        if (rule90LimitAmount(subscription)) {
            problems.add("SUBSCR_90");
        }
        if (rule91Score(subscription)) {
            problems.add("SUBSCR_91");
        }
        if (rule92Priority(subscription)) {
            problems.add("SUBSCR_92");
        }
        if (rule93Attempts(subscription)) {
            problems.add("SUBSCR_93");
        }
        if (rule94Term(subscription)) {
            problems.add("SUBSCR_94");
        }
        if (rule95Amount(subscription)) {
            problems.add("SUBSCR_95");
        }
        if (rule96FeeAmount(subscription)) {
            problems.add("SUBSCR_96");
        }
        if (rule97RatePercent(subscription)) {
            problems.add("SUBSCR_97");
        }
        if (rule98LimitAmount(subscription)) {
            problems.add("SUBSCR_98");
        }
        return problems;
    }

    /** SUBSCR_01: ratePercent >= 20.55. */
    boolean rule1RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("20.55")) >= 0;
    }

    /** SUBSCR_02: limitAmount > 500. */
    boolean rule2LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SUBSCR_03: score < 32. */
    boolean rule3Score(Subscription subscription) {
        return subscription.getScore() < 32;
    }

    /** SUBSCR_04: priority >= 19. */
    boolean rule4Priority(Subscription subscription) {
        return subscription.getPriority() >= 19;
    }

    /** SUBSCR_05: attempts >= 40. */
    boolean rule5Attempts(Subscription subscription) {
        return subscription.getAttempts() >= 40;
    }

    /** SUBSCR_06: term < 36. */
    boolean rule6Term(Subscription subscription) {
        return subscription.getTerm() < 36;
    }

    /** SUBSCR_07: amount >= 250. */
    boolean rule7Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SUBSCR_08: feeAmount < 500. */
    boolean rule8FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SUBSCR_09: ratePercent > 12.61. */
    boolean rule9RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("12.61")) > 0;
    }

    /** SUBSCR_10: limitAmount < 25000. */
    boolean rule10LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SUBSCR_11: score >= 12. */
    boolean rule11Score(Subscription subscription) {
        return subscription.getScore() >= 12;
    }

    /** SUBSCR_12: priority >= 26. */
    boolean rule12Priority(Subscription subscription) {
        return subscription.getPriority() >= 26;
    }

    /** SUBSCR_13: attempts > 5. */
    boolean rule13Attempts(Subscription subscription) {
        return subscription.getAttempts() > 5;
    }

    /** SUBSCR_14: term > 31. */
    boolean rule14Term(Subscription subscription) {
        return subscription.getTerm() > 31;
    }

    /** SUBSCR_15: amount < 10000. */
    boolean rule15Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SUBSCR_16: feeAmount > 10000. */
    boolean rule16FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SUBSCR_17: ratePercent < 8.94. */
    boolean rule17RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("8.94")) < 0;
    }

    /** SUBSCR_18: limitAmount < 1000. */
    boolean rule18LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SUBSCR_19: score >= 37. */
    boolean rule19Score(Subscription subscription) {
        return subscription.getScore() >= 37;
    }

    /** SUBSCR_20: priority >= 25. */
    boolean rule20Priority(Subscription subscription) {
        return subscription.getPriority() >= 25;
    }

    /** SUBSCR_21: attempts < 13. */
    boolean rule21Attempts(Subscription subscription) {
        return subscription.getAttempts() < 13;
    }

    /** SUBSCR_22: term > 25. */
    boolean rule22Term(Subscription subscription) {
        return subscription.getTerm() > 25;
    }

    /** SUBSCR_23: amount >= 2500. */
    boolean rule23Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SUBSCR_24: feeAmount > 250. */
    boolean rule24FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SUBSCR_25: ratePercent > 4.83. */
    boolean rule25RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("4.83")) > 0;
    }

    /** SUBSCR_26: limitAmount < 500. */
    boolean rule26LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SUBSCR_27: score > 5. */
    boolean rule27Score(Subscription subscription) {
        return subscription.getScore() > 5;
    }

    /** SUBSCR_28: priority > 2. */
    boolean rule28Priority(Subscription subscription) {
        return subscription.getPriority() > 2;
    }

    /** SUBSCR_29: attempts >= 28. */
    boolean rule29Attempts(Subscription subscription) {
        return subscription.getAttempts() >= 28;
    }

    /** SUBSCR_30: term >= 40. */
    boolean rule30Term(Subscription subscription) {
        return subscription.getTerm() >= 40;
    }

    /** SUBSCR_31: amount < 250. */
    boolean rule31Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SUBSCR_32: feeAmount > 1000. */
    boolean rule32FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SUBSCR_33: ratePercent > 15.44. */
    boolean rule33RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("15.44")) > 0;
    }

    /** SUBSCR_34: limitAmount < 250. */
    boolean rule34LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SUBSCR_35: score >= 22. */
    boolean rule35Score(Subscription subscription) {
        return subscription.getScore() >= 22;
    }

    /** SUBSCR_36: priority >= 31. */
    boolean rule36Priority(Subscription subscription) {
        return subscription.getPriority() >= 31;
    }

    /** SUBSCR_37: attempts > 11. */
    boolean rule37Attempts(Subscription subscription) {
        return subscription.getAttempts() > 11;
    }

    /** SUBSCR_38: term < 30. */
    boolean rule38Term(Subscription subscription) {
        return subscription.getTerm() < 30;
    }

    /** SUBSCR_39: amount < 10000. */
    boolean rule39Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SUBSCR_40: feeAmount < 5000. */
    boolean rule40FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SUBSCR_41: ratePercent >= 29.17. */
    boolean rule41RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("29.17")) >= 0;
    }

    /** SUBSCR_42: limitAmount >= 10000. */
    boolean rule42LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SUBSCR_43: score >= 27. */
    boolean rule43Score(Subscription subscription) {
        return subscription.getScore() >= 27;
    }

    /** SUBSCR_44: priority < 20. */
    boolean rule44Priority(Subscription subscription) {
        return subscription.getPriority() < 20;
    }

    /** SUBSCR_45: attempts >= 5. */
    boolean rule45Attempts(Subscription subscription) {
        return subscription.getAttempts() >= 5;
    }

    /** SUBSCR_46: term < 38. */
    boolean rule46Term(Subscription subscription) {
        return subscription.getTerm() < 38;
    }

    /** SUBSCR_47: amount < 5000. */
    boolean rule47Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SUBSCR_48: feeAmount < 2500. */
    boolean rule48FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SUBSCR_49: ratePercent > 12.58. */
    boolean rule49RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("12.58")) > 0;
    }

    /** SUBSCR_50: limitAmount > 1000. */
    boolean rule50LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SUBSCR_51: score >= 6. */
    boolean rule51Score(Subscription subscription) {
        return subscription.getScore() >= 6;
    }

    /** SUBSCR_52: priority > 4. */
    boolean rule52Priority(Subscription subscription) {
        return subscription.getPriority() > 4;
    }

    /** SUBSCR_53: attempts >= 35. */
    boolean rule53Attempts(Subscription subscription) {
        return subscription.getAttempts() >= 35;
    }

    /** SUBSCR_54: term >= 17. */
    boolean rule54Term(Subscription subscription) {
        return subscription.getTerm() >= 17;
    }

    /** SUBSCR_55: amount < 2500. */
    boolean rule55Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SUBSCR_56: feeAmount > 250. */
    boolean rule56FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SUBSCR_57: ratePercent < 24.64. */
    boolean rule57RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("24.64")) < 0;
    }

    /** SUBSCR_58: limitAmount > 25000. */
    boolean rule58LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SUBSCR_59: score >= 2. */
    boolean rule59Score(Subscription subscription) {
        return subscription.getScore() >= 2;
    }

    /** SUBSCR_60: priority > 35. */
    boolean rule60Priority(Subscription subscription) {
        return subscription.getPriority() > 35;
    }

    /** SUBSCR_61: attempts >= 29. */
    boolean rule61Attempts(Subscription subscription) {
        return subscription.getAttempts() >= 29;
    }

    /** SUBSCR_62: term > 31. */
    boolean rule62Term(Subscription subscription) {
        return subscription.getTerm() > 31;
    }

    /** SUBSCR_63: amount >= 1000. */
    boolean rule63Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SUBSCR_64: feeAmount >= 1000. */
    boolean rule64FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SUBSCR_65: ratePercent < 7.13. */
    boolean rule65RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("7.13")) < 0;
    }

    /** SUBSCR_66: limitAmount < 1000. */
    boolean rule66LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SUBSCR_67: score >= 23. */
    boolean rule67Score(Subscription subscription) {
        return subscription.getScore() >= 23;
    }

    /** SUBSCR_68: priority > 19. */
    boolean rule68Priority(Subscription subscription) {
        return subscription.getPriority() > 19;
    }

    /** SUBSCR_69: attempts < 8. */
    boolean rule69Attempts(Subscription subscription) {
        return subscription.getAttempts() < 8;
    }

    /** SUBSCR_70: term < 10. */
    boolean rule70Term(Subscription subscription) {
        return subscription.getTerm() < 10;
    }

    /** SUBSCR_71: amount >= 25000. */
    boolean rule71Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SUBSCR_72: feeAmount < 500. */
    boolean rule72FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SUBSCR_73: ratePercent < 0.63. */
    boolean rule73RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("0.63")) < 0;
    }

    /** SUBSCR_74: limitAmount >= 1000. */
    boolean rule74LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SUBSCR_75: score > 16. */
    boolean rule75Score(Subscription subscription) {
        return subscription.getScore() > 16;
    }

    /** SUBSCR_76: priority > 38. */
    boolean rule76Priority(Subscription subscription) {
        return subscription.getPriority() > 38;
    }

    /** SUBSCR_77: attempts > 6. */
    boolean rule77Attempts(Subscription subscription) {
        return subscription.getAttempts() > 6;
    }

    /** SUBSCR_78: term >= 30. */
    boolean rule78Term(Subscription subscription) {
        return subscription.getTerm() >= 30;
    }

    /** SUBSCR_79: amount > 250. */
    boolean rule79Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SUBSCR_80: feeAmount >= 1000. */
    boolean rule80FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SUBSCR_81: ratePercent < 19.07. */
    boolean rule81RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("19.07")) < 0;
    }

    /** SUBSCR_82: limitAmount < 2500. */
    boolean rule82LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SUBSCR_83: score < 36. */
    boolean rule83Score(Subscription subscription) {
        return subscription.getScore() < 36;
    }

    /** SUBSCR_84: priority > 38. */
    boolean rule84Priority(Subscription subscription) {
        return subscription.getPriority() > 38;
    }

    /** SUBSCR_85: attempts >= 36. */
    boolean rule85Attempts(Subscription subscription) {
        return subscription.getAttempts() >= 36;
    }

    /** SUBSCR_86: term < 9. */
    boolean rule86Term(Subscription subscription) {
        return subscription.getTerm() < 9;
    }

    /** SUBSCR_87: amount > 5000. */
    boolean rule87Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SUBSCR_88: feeAmount > 500. */
    boolean rule88FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SUBSCR_89: ratePercent < 13.93. */
    boolean rule89RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("13.93")) < 0;
    }

    /** SUBSCR_90: limitAmount < 10000. */
    boolean rule90LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SUBSCR_91: score < 29. */
    boolean rule91Score(Subscription subscription) {
        return subscription.getScore() < 29;
    }

    /** SUBSCR_92: priority < 8. */
    boolean rule92Priority(Subscription subscription) {
        return subscription.getPriority() < 8;
    }

    /** SUBSCR_93: attempts > 34. */
    boolean rule93Attempts(Subscription subscription) {
        return subscription.getAttempts() > 34;
    }

    /** SUBSCR_94: term > 3. */
    boolean rule94Term(Subscription subscription) {
        return subscription.getTerm() > 3;
    }

    /** SUBSCR_95: amount > 25000. */
    boolean rule95Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SUBSCR_96: feeAmount < 1000. */
    boolean rule96FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SUBSCR_97: ratePercent < 10.53. */
    boolean rule97RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("10.53")) < 0;
    }

    /** SUBSCR_98: limitAmount < 500. */
    boolean rule98LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }
}

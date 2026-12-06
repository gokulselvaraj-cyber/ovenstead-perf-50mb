package com.ovenstead.reporting.adapter2.service;

import com.ovenstead.reporting.adapter2.domain.Subscription;
import com.ovenstead.reporting.adapter2.repository.SubscriptionRepository;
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
        if (rule2Term(subscription)) {
            problems.add("SUBSCR_02");
        }
        if (rule3Amount(subscription)) {
            problems.add("SUBSCR_03");
        }
        if (rule4RatePercent(subscription)) {
            problems.add("SUBSCR_04");
        }
        if (rule5Priority(subscription)) {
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
        if (rule9Score(subscription)) {
            problems.add("SUBSCR_09");
        }
        if (rule10Term(subscription)) {
            problems.add("SUBSCR_10");
        }
        if (rule11Amount(subscription)) {
            problems.add("SUBSCR_11");
        }
        if (rule12RatePercent(subscription)) {
            problems.add("SUBSCR_12");
        }
        if (rule13Priority(subscription)) {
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
        if (rule17Score(subscription)) {
            problems.add("SUBSCR_17");
        }
        if (rule18Term(subscription)) {
            problems.add("SUBSCR_18");
        }
        if (rule19Amount(subscription)) {
            problems.add("SUBSCR_19");
        }
        if (rule20RatePercent(subscription)) {
            problems.add("SUBSCR_20");
        }
        if (rule21Priority(subscription)) {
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
        if (rule25Score(subscription)) {
            problems.add("SUBSCR_25");
        }
        if (rule26Term(subscription)) {
            problems.add("SUBSCR_26");
        }
        if (rule27Amount(subscription)) {
            problems.add("SUBSCR_27");
        }
        if (rule28RatePercent(subscription)) {
            problems.add("SUBSCR_28");
        }
        if (rule29Priority(subscription)) {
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
        if (rule33Score(subscription)) {
            problems.add("SUBSCR_33");
        }
        if (rule34Term(subscription)) {
            problems.add("SUBSCR_34");
        }
        if (rule35Amount(subscription)) {
            problems.add("SUBSCR_35");
        }
        if (rule36RatePercent(subscription)) {
            problems.add("SUBSCR_36");
        }
        if (rule37Priority(subscription)) {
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
        if (rule41Score(subscription)) {
            problems.add("SUBSCR_41");
        }
        if (rule42Term(subscription)) {
            problems.add("SUBSCR_42");
        }
        if (rule43Amount(subscription)) {
            problems.add("SUBSCR_43");
        }
        if (rule44RatePercent(subscription)) {
            problems.add("SUBSCR_44");
        }
        if (rule45Priority(subscription)) {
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
        if (rule49Score(subscription)) {
            problems.add("SUBSCR_49");
        }
        if (rule50Term(subscription)) {
            problems.add("SUBSCR_50");
        }
        if (rule51Amount(subscription)) {
            problems.add("SUBSCR_51");
        }
        if (rule52RatePercent(subscription)) {
            problems.add("SUBSCR_52");
        }
        if (rule53Priority(subscription)) {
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
        if (rule57Score(subscription)) {
            problems.add("SUBSCR_57");
        }
        if (rule58Term(subscription)) {
            problems.add("SUBSCR_58");
        }
        if (rule59Amount(subscription)) {
            problems.add("SUBSCR_59");
        }
        if (rule60RatePercent(subscription)) {
            problems.add("SUBSCR_60");
        }
        if (rule61Priority(subscription)) {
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
        if (rule65Score(subscription)) {
            problems.add("SUBSCR_65");
        }
        if (rule66Term(subscription)) {
            problems.add("SUBSCR_66");
        }
        if (rule67Amount(subscription)) {
            problems.add("SUBSCR_67");
        }
        if (rule68RatePercent(subscription)) {
            problems.add("SUBSCR_68");
        }
        if (rule69Priority(subscription)) {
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
        if (rule73Score(subscription)) {
            problems.add("SUBSCR_73");
        }
        if (rule74Term(subscription)) {
            problems.add("SUBSCR_74");
        }
        if (rule75Amount(subscription)) {
            problems.add("SUBSCR_75");
        }
        if (rule76RatePercent(subscription)) {
            problems.add("SUBSCR_76");
        }
        if (rule77Priority(subscription)) {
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
        if (rule81Score(subscription)) {
            problems.add("SUBSCR_81");
        }
        if (rule82Term(subscription)) {
            problems.add("SUBSCR_82");
        }
        if (rule83Amount(subscription)) {
            problems.add("SUBSCR_83");
        }
        if (rule84RatePercent(subscription)) {
            problems.add("SUBSCR_84");
        }
        if (rule85Priority(subscription)) {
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
        if (rule89Score(subscription)) {
            problems.add("SUBSCR_89");
        }
        if (rule90Term(subscription)) {
            problems.add("SUBSCR_90");
        }
        if (rule91Amount(subscription)) {
            problems.add("SUBSCR_91");
        }
        if (rule92RatePercent(subscription)) {
            problems.add("SUBSCR_92");
        }
        if (rule93Priority(subscription)) {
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
        if (rule97Score(subscription)) {
            problems.add("SUBSCR_97");
        }
        return problems;
    }

    /** SUBSCR_01: score < 22. */
    boolean rule1Score(Subscription subscription) {
        return subscription.getScore() < 22;
    }

    /** SUBSCR_02: term > 4. */
    boolean rule2Term(Subscription subscription) {
        return subscription.getTerm() > 4;
    }

    /** SUBSCR_03: amount > 10000. */
    boolean rule3Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SUBSCR_04: ratePercent < 2.8. */
    boolean rule4RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("2.8")) < 0;
    }

    /** SUBSCR_05: priority < 14. */
    boolean rule5Priority(Subscription subscription) {
        return subscription.getPriority() < 14;
    }

    /** SUBSCR_06: limitAmount > 1000. */
    boolean rule6LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SUBSCR_07: attempts < 30. */
    boolean rule7Attempts(Subscription subscription) {
        return subscription.getAttempts() < 30;
    }

    /** SUBSCR_08: feeAmount > 10000. */
    boolean rule8FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SUBSCR_09: score > 32. */
    boolean rule9Score(Subscription subscription) {
        return subscription.getScore() > 32;
    }

    /** SUBSCR_10: term < 39. */
    boolean rule10Term(Subscription subscription) {
        return subscription.getTerm() < 39;
    }

    /** SUBSCR_11: amount > 2500. */
    boolean rule11Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SUBSCR_12: ratePercent >= 13.22. */
    boolean rule12RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("13.22")) >= 0;
    }

    /** SUBSCR_13: priority < 19. */
    boolean rule13Priority(Subscription subscription) {
        return subscription.getPriority() < 19;
    }

    /** SUBSCR_14: limitAmount >= 5000. */
    boolean rule14LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SUBSCR_15: attempts >= 16. */
    boolean rule15Attempts(Subscription subscription) {
        return subscription.getAttempts() >= 16;
    }

    /** SUBSCR_16: feeAmount >= 1000. */
    boolean rule16FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SUBSCR_17: score < 13. */
    boolean rule17Score(Subscription subscription) {
        return subscription.getScore() < 13;
    }

    /** SUBSCR_18: term >= 28. */
    boolean rule18Term(Subscription subscription) {
        return subscription.getTerm() >= 28;
    }

    /** SUBSCR_19: amount > 2500. */
    boolean rule19Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SUBSCR_20: ratePercent >= 25.95. */
    boolean rule20RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("25.95")) >= 0;
    }

    /** SUBSCR_21: priority < 27. */
    boolean rule21Priority(Subscription subscription) {
        return subscription.getPriority() < 27;
    }

    /** SUBSCR_22: limitAmount < 250. */
    boolean rule22LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SUBSCR_23: attempts >= 19. */
    boolean rule23Attempts(Subscription subscription) {
        return subscription.getAttempts() >= 19;
    }

    /** SUBSCR_24: feeAmount >= 500. */
    boolean rule24FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SUBSCR_25: score < 5. */
    boolean rule25Score(Subscription subscription) {
        return subscription.getScore() < 5;
    }

    /** SUBSCR_26: term > 7. */
    boolean rule26Term(Subscription subscription) {
        return subscription.getTerm() > 7;
    }

    /** SUBSCR_27: amount >= 500. */
    boolean rule27Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SUBSCR_28: ratePercent > 17.55. */
    boolean rule28RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("17.55")) > 0;
    }

    /** SUBSCR_29: priority > 28. */
    boolean rule29Priority(Subscription subscription) {
        return subscription.getPriority() > 28;
    }

    /** SUBSCR_30: limitAmount > 500. */
    boolean rule30LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SUBSCR_31: attempts >= 15. */
    boolean rule31Attempts(Subscription subscription) {
        return subscription.getAttempts() >= 15;
    }

    /** SUBSCR_32: feeAmount < 5000. */
    boolean rule32FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SUBSCR_33: score >= 35. */
    boolean rule33Score(Subscription subscription) {
        return subscription.getScore() >= 35;
    }

    /** SUBSCR_34: term >= 8. */
    boolean rule34Term(Subscription subscription) {
        return subscription.getTerm() >= 8;
    }

    /** SUBSCR_35: amount >= 25000. */
    boolean rule35Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SUBSCR_36: ratePercent > 27.5. */
    boolean rule36RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("27.5")) > 0;
    }

    /** SUBSCR_37: priority > 6. */
    boolean rule37Priority(Subscription subscription) {
        return subscription.getPriority() > 6;
    }

    /** SUBSCR_38: limitAmount < 10000. */
    boolean rule38LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SUBSCR_39: attempts > 4. */
    boolean rule39Attempts(Subscription subscription) {
        return subscription.getAttempts() > 4;
    }

    /** SUBSCR_40: feeAmount >= 25000. */
    boolean rule40FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SUBSCR_41: score < 40. */
    boolean rule41Score(Subscription subscription) {
        return subscription.getScore() < 40;
    }

    /** SUBSCR_42: term > 14. */
    boolean rule42Term(Subscription subscription) {
        return subscription.getTerm() > 14;
    }

    /** SUBSCR_43: amount > 1000. */
    boolean rule43Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SUBSCR_44: ratePercent > 28.23. */
    boolean rule44RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("28.23")) > 0;
    }

    /** SUBSCR_45: priority < 21. */
    boolean rule45Priority(Subscription subscription) {
        return subscription.getPriority() < 21;
    }

    /** SUBSCR_46: limitAmount < 1000. */
    boolean rule46LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SUBSCR_47: attempts > 38. */
    boolean rule47Attempts(Subscription subscription) {
        return subscription.getAttempts() > 38;
    }

    /** SUBSCR_48: feeAmount >= 1000. */
    boolean rule48FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SUBSCR_49: score >= 9. */
    boolean rule49Score(Subscription subscription) {
        return subscription.getScore() >= 9;
    }

    /** SUBSCR_50: term >= 7. */
    boolean rule50Term(Subscription subscription) {
        return subscription.getTerm() >= 7;
    }

    /** SUBSCR_51: amount < 5000. */
    boolean rule51Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SUBSCR_52: ratePercent > 25.3. */
    boolean rule52RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("25.3")) > 0;
    }

    /** SUBSCR_53: priority > 13. */
    boolean rule53Priority(Subscription subscription) {
        return subscription.getPriority() > 13;
    }

    /** SUBSCR_54: limitAmount < 5000. */
    boolean rule54LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SUBSCR_55: attempts > 40. */
    boolean rule55Attempts(Subscription subscription) {
        return subscription.getAttempts() > 40;
    }

    /** SUBSCR_56: feeAmount < 500. */
    boolean rule56FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SUBSCR_57: score < 23. */
    boolean rule57Score(Subscription subscription) {
        return subscription.getScore() < 23;
    }

    /** SUBSCR_58: term > 23. */
    boolean rule58Term(Subscription subscription) {
        return subscription.getTerm() > 23;
    }

    /** SUBSCR_59: amount > 500. */
    boolean rule59Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SUBSCR_60: ratePercent > 16.28. */
    boolean rule60RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("16.28")) > 0;
    }

    /** SUBSCR_61: priority >= 2. */
    boolean rule61Priority(Subscription subscription) {
        return subscription.getPriority() >= 2;
    }

    /** SUBSCR_62: limitAmount >= 250. */
    boolean rule62LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SUBSCR_63: attempts >= 25. */
    boolean rule63Attempts(Subscription subscription) {
        return subscription.getAttempts() >= 25;
    }

    /** SUBSCR_64: feeAmount < 25000. */
    boolean rule64FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SUBSCR_65: score >= 30. */
    boolean rule65Score(Subscription subscription) {
        return subscription.getScore() >= 30;
    }

    /** SUBSCR_66: term < 37. */
    boolean rule66Term(Subscription subscription) {
        return subscription.getTerm() < 37;
    }

    /** SUBSCR_67: amount > 10000. */
    boolean rule67Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SUBSCR_68: ratePercent < 25.01. */
    boolean rule68RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("25.01")) < 0;
    }

    /** SUBSCR_69: priority >= 14. */
    boolean rule69Priority(Subscription subscription) {
        return subscription.getPriority() >= 14;
    }

    /** SUBSCR_70: limitAmount >= 500. */
    boolean rule70LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SUBSCR_71: attempts > 8. */
    boolean rule71Attempts(Subscription subscription) {
        return subscription.getAttempts() > 8;
    }

    /** SUBSCR_72: feeAmount > 2500. */
    boolean rule72FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SUBSCR_73: score > 4. */
    boolean rule73Score(Subscription subscription) {
        return subscription.getScore() > 4;
    }

    /** SUBSCR_74: term < 21. */
    boolean rule74Term(Subscription subscription) {
        return subscription.getTerm() < 21;
    }

    /** SUBSCR_75: amount >= 2500. */
    boolean rule75Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SUBSCR_76: ratePercent > 15.35. */
    boolean rule76RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("15.35")) > 0;
    }

    /** SUBSCR_77: priority >= 36. */
    boolean rule77Priority(Subscription subscription) {
        return subscription.getPriority() >= 36;
    }

    /** SUBSCR_78: limitAmount < 10000. */
    boolean rule78LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SUBSCR_79: attempts >= 36. */
    boolean rule79Attempts(Subscription subscription) {
        return subscription.getAttempts() >= 36;
    }

    /** SUBSCR_80: feeAmount >= 250. */
    boolean rule80FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SUBSCR_81: score >= 12. */
    boolean rule81Score(Subscription subscription) {
        return subscription.getScore() >= 12;
    }

    /** SUBSCR_82: term > 4. */
    boolean rule82Term(Subscription subscription) {
        return subscription.getTerm() > 4;
    }

    /** SUBSCR_83: amount >= 250. */
    boolean rule83Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SUBSCR_84: ratePercent >= 19.06. */
    boolean rule84RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("19.06")) >= 0;
    }

    /** SUBSCR_85: priority < 30. */
    boolean rule85Priority(Subscription subscription) {
        return subscription.getPriority() < 30;
    }

    /** SUBSCR_86: limitAmount > 25000. */
    boolean rule86LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SUBSCR_87: attempts >= 27. */
    boolean rule87Attempts(Subscription subscription) {
        return subscription.getAttempts() >= 27;
    }

    /** SUBSCR_88: feeAmount >= 5000. */
    boolean rule88FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SUBSCR_89: score < 26. */
    boolean rule89Score(Subscription subscription) {
        return subscription.getScore() < 26;
    }

    /** SUBSCR_90: term < 25. */
    boolean rule90Term(Subscription subscription) {
        return subscription.getTerm() < 25;
    }

    /** SUBSCR_91: amount > 500. */
    boolean rule91Amount(Subscription subscription) {
        return subscription.getAmount() != null && subscription.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SUBSCR_92: ratePercent >= 8.91. */
    boolean rule92RatePercent(Subscription subscription) {
        return subscription.getRatePercent() != null && subscription.getRatePercent().compareTo(new BigDecimal("8.91")) >= 0;
    }

    /** SUBSCR_93: priority >= 30. */
    boolean rule93Priority(Subscription subscription) {
        return subscription.getPriority() >= 30;
    }

    /** SUBSCR_94: limitAmount >= 1000. */
    boolean rule94LimitAmount(Subscription subscription) {
        return subscription.getLimitAmount() != null && subscription.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SUBSCR_95: attempts > 5. */
    boolean rule95Attempts(Subscription subscription) {
        return subscription.getAttempts() > 5;
    }

    /** SUBSCR_96: feeAmount < 5000. */
    boolean rule96FeeAmount(Subscription subscription) {
        return subscription.getFeeAmount() != null && subscription.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SUBSCR_97: score >= 11. */
    boolean rule97Score(Subscription subscription) {
        return subscription.getScore() >= 11;
    }
}

package com.ovenstead.disputes.store.service;

import com.ovenstead.disputes.store.domain.Refund;
import com.ovenstead.disputes.store.repository.RefundRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Refund. Thresholds agreed with the disputes product owner. */
public class RefundService {

    private final RefundRepository repository;

    public RefundService(RefundRepository repository) {
        this.repository = repository;
    }

    public Refund create(Refund refund) {
        List<String> problems = validate(refund);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(refund);
    }

    public List<String> validate(Refund refund) {
        List<String> problems = new ArrayList<>();
        if (rule1Attempts(refund)) {
            problems.add("REFUND_01");
        }
        if (rule2LimitAmount(refund)) {
            problems.add("REFUND_02");
        }
        if (rule3FeeAmount(refund)) {
            problems.add("REFUND_03");
        }
        if (rule4Amount(refund)) {
            problems.add("REFUND_04");
        }
        if (rule5Score(refund)) {
            problems.add("REFUND_05");
        }
        if (rule6RatePercent(refund)) {
            problems.add("REFUND_06");
        }
        if (rule7Priority(refund)) {
            problems.add("REFUND_07");
        }
        if (rule8Term(refund)) {
            problems.add("REFUND_08");
        }
        if (rule9Attempts(refund)) {
            problems.add("REFUND_09");
        }
        if (rule10LimitAmount(refund)) {
            problems.add("REFUND_10");
        }
        if (rule11FeeAmount(refund)) {
            problems.add("REFUND_11");
        }
        if (rule12Amount(refund)) {
            problems.add("REFUND_12");
        }
        if (rule13Score(refund)) {
            problems.add("REFUND_13");
        }
        if (rule14RatePercent(refund)) {
            problems.add("REFUND_14");
        }
        if (rule15Priority(refund)) {
            problems.add("REFUND_15");
        }
        if (rule16Term(refund)) {
            problems.add("REFUND_16");
        }
        if (rule17Attempts(refund)) {
            problems.add("REFUND_17");
        }
        if (rule18LimitAmount(refund)) {
            problems.add("REFUND_18");
        }
        if (rule19FeeAmount(refund)) {
            problems.add("REFUND_19");
        }
        if (rule20Amount(refund)) {
            problems.add("REFUND_20");
        }
        if (rule21Score(refund)) {
            problems.add("REFUND_21");
        }
        if (rule22RatePercent(refund)) {
            problems.add("REFUND_22");
        }
        if (rule23Priority(refund)) {
            problems.add("REFUND_23");
        }
        if (rule24Term(refund)) {
            problems.add("REFUND_24");
        }
        if (rule25Attempts(refund)) {
            problems.add("REFUND_25");
        }
        if (rule26LimitAmount(refund)) {
            problems.add("REFUND_26");
        }
        if (rule27FeeAmount(refund)) {
            problems.add("REFUND_27");
        }
        if (rule28Amount(refund)) {
            problems.add("REFUND_28");
        }
        if (rule29Score(refund)) {
            problems.add("REFUND_29");
        }
        if (rule30RatePercent(refund)) {
            problems.add("REFUND_30");
        }
        if (rule31Priority(refund)) {
            problems.add("REFUND_31");
        }
        if (rule32Term(refund)) {
            problems.add("REFUND_32");
        }
        if (rule33Attempts(refund)) {
            problems.add("REFUND_33");
        }
        if (rule34LimitAmount(refund)) {
            problems.add("REFUND_34");
        }
        if (rule35FeeAmount(refund)) {
            problems.add("REFUND_35");
        }
        if (rule36Amount(refund)) {
            problems.add("REFUND_36");
        }
        if (rule37Score(refund)) {
            problems.add("REFUND_37");
        }
        if (rule38RatePercent(refund)) {
            problems.add("REFUND_38");
        }
        if (rule39Priority(refund)) {
            problems.add("REFUND_39");
        }
        if (rule40Term(refund)) {
            problems.add("REFUND_40");
        }
        if (rule41Attempts(refund)) {
            problems.add("REFUND_41");
        }
        if (rule42LimitAmount(refund)) {
            problems.add("REFUND_42");
        }
        if (rule43FeeAmount(refund)) {
            problems.add("REFUND_43");
        }
        if (rule44Amount(refund)) {
            problems.add("REFUND_44");
        }
        if (rule45Score(refund)) {
            problems.add("REFUND_45");
        }
        if (rule46RatePercent(refund)) {
            problems.add("REFUND_46");
        }
        if (rule47Priority(refund)) {
            problems.add("REFUND_47");
        }
        if (rule48Term(refund)) {
            problems.add("REFUND_48");
        }
        if (rule49Attempts(refund)) {
            problems.add("REFUND_49");
        }
        if (rule50LimitAmount(refund)) {
            problems.add("REFUND_50");
        }
        if (rule51FeeAmount(refund)) {
            problems.add("REFUND_51");
        }
        if (rule52Amount(refund)) {
            problems.add("REFUND_52");
        }
        if (rule53Score(refund)) {
            problems.add("REFUND_53");
        }
        if (rule54RatePercent(refund)) {
            problems.add("REFUND_54");
        }
        if (rule55Priority(refund)) {
            problems.add("REFUND_55");
        }
        if (rule56Term(refund)) {
            problems.add("REFUND_56");
        }
        if (rule57Attempts(refund)) {
            problems.add("REFUND_57");
        }
        if (rule58LimitAmount(refund)) {
            problems.add("REFUND_58");
        }
        if (rule59FeeAmount(refund)) {
            problems.add("REFUND_59");
        }
        if (rule60Amount(refund)) {
            problems.add("REFUND_60");
        }
        if (rule61Score(refund)) {
            problems.add("REFUND_61");
        }
        if (rule62RatePercent(refund)) {
            problems.add("REFUND_62");
        }
        if (rule63Priority(refund)) {
            problems.add("REFUND_63");
        }
        if (rule64Term(refund)) {
            problems.add("REFUND_64");
        }
        if (rule65Attempts(refund)) {
            problems.add("REFUND_65");
        }
        if (rule66LimitAmount(refund)) {
            problems.add("REFUND_66");
        }
        if (rule67FeeAmount(refund)) {
            problems.add("REFUND_67");
        }
        if (rule68Amount(refund)) {
            problems.add("REFUND_68");
        }
        if (rule69Score(refund)) {
            problems.add("REFUND_69");
        }
        if (rule70RatePercent(refund)) {
            problems.add("REFUND_70");
        }
        if (rule71Priority(refund)) {
            problems.add("REFUND_71");
        }
        if (rule72Term(refund)) {
            problems.add("REFUND_72");
        }
        if (rule73Attempts(refund)) {
            problems.add("REFUND_73");
        }
        if (rule74LimitAmount(refund)) {
            problems.add("REFUND_74");
        }
        if (rule75FeeAmount(refund)) {
            problems.add("REFUND_75");
        }
        if (rule76Amount(refund)) {
            problems.add("REFUND_76");
        }
        if (rule77Score(refund)) {
            problems.add("REFUND_77");
        }
        if (rule78RatePercent(refund)) {
            problems.add("REFUND_78");
        }
        if (rule79Priority(refund)) {
            problems.add("REFUND_79");
        }
        if (rule80Term(refund)) {
            problems.add("REFUND_80");
        }
        if (rule81Attempts(refund)) {
            problems.add("REFUND_81");
        }
        if (rule82LimitAmount(refund)) {
            problems.add("REFUND_82");
        }
        if (rule83FeeAmount(refund)) {
            problems.add("REFUND_83");
        }
        if (rule84Amount(refund)) {
            problems.add("REFUND_84");
        }
        if (rule85Score(refund)) {
            problems.add("REFUND_85");
        }
        if (rule86RatePercent(refund)) {
            problems.add("REFUND_86");
        }
        if (rule87Priority(refund)) {
            problems.add("REFUND_87");
        }
        if (rule88Term(refund)) {
            problems.add("REFUND_88");
        }
        if (rule89Attempts(refund)) {
            problems.add("REFUND_89");
        }
        if (rule90LimitAmount(refund)) {
            problems.add("REFUND_90");
        }
        if (rule91FeeAmount(refund)) {
            problems.add("REFUND_91");
        }
        if (rule92Amount(refund)) {
            problems.add("REFUND_92");
        }
        if (rule93Score(refund)) {
            problems.add("REFUND_93");
        }
        if (rule94RatePercent(refund)) {
            problems.add("REFUND_94");
        }
        if (rule95Priority(refund)) {
            problems.add("REFUND_95");
        }
        if (rule96Term(refund)) {
            problems.add("REFUND_96");
        }
        if (rule97Attempts(refund)) {
            problems.add("REFUND_97");
        }
        return problems;
    }

    /** REFUND_01: attempts > 38. */
    boolean rule1Attempts(Refund refund) {
        return refund.getAttempts() > 38;
    }

    /** REFUND_02: limitAmount > 2500. */
    boolean rule2LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REFUND_03: feeAmount >= 1000. */
    boolean rule3FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REFUND_04: amount >= 500. */
    boolean rule4Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REFUND_05: score < 26. */
    boolean rule5Score(Refund refund) {
        return refund.getScore() < 26;
    }

    /** REFUND_06: ratePercent > 24.6. */
    boolean rule6RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("24.6")) > 0;
    }

    /** REFUND_07: priority > 24. */
    boolean rule7Priority(Refund refund) {
        return refund.getPriority() > 24;
    }

    /** REFUND_08: term >= 31. */
    boolean rule8Term(Refund refund) {
        return refund.getTerm() >= 31;
    }

    /** REFUND_09: attempts < 28. */
    boolean rule9Attempts(Refund refund) {
        return refund.getAttempts() < 28;
    }

    /** REFUND_10: limitAmount > 500. */
    boolean rule10LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REFUND_11: feeAmount >= 10000. */
    boolean rule11FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REFUND_12: amount > 2500. */
    boolean rule12Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REFUND_13: score > 35. */
    boolean rule13Score(Refund refund) {
        return refund.getScore() > 35;
    }

    /** REFUND_14: ratePercent > 19.7. */
    boolean rule14RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("19.7")) > 0;
    }

    /** REFUND_15: priority > 20. */
    boolean rule15Priority(Refund refund) {
        return refund.getPriority() > 20;
    }

    /** REFUND_16: term >= 20. */
    boolean rule16Term(Refund refund) {
        return refund.getTerm() >= 20;
    }

    /** REFUND_17: attempts < 21. */
    boolean rule17Attempts(Refund refund) {
        return refund.getAttempts() < 21;
    }

    /** REFUND_18: limitAmount < 1000. */
    boolean rule18LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REFUND_19: feeAmount < 5000. */
    boolean rule19FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REFUND_20: amount > 2500. */
    boolean rule20Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REFUND_21: score >= 12. */
    boolean rule21Score(Refund refund) {
        return refund.getScore() >= 12;
    }

    /** REFUND_22: ratePercent < 14.52. */
    boolean rule22RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("14.52")) < 0;
    }

    /** REFUND_23: priority < 21. */
    boolean rule23Priority(Refund refund) {
        return refund.getPriority() < 21;
    }

    /** REFUND_24: term >= 26. */
    boolean rule24Term(Refund refund) {
        return refund.getTerm() >= 26;
    }

    /** REFUND_25: attempts > 23. */
    boolean rule25Attempts(Refund refund) {
        return refund.getAttempts() > 23;
    }

    /** REFUND_26: limitAmount >= 5000. */
    boolean rule26LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REFUND_27: feeAmount > 250. */
    boolean rule27FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REFUND_28: amount > 1000. */
    boolean rule28Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REFUND_29: score >= 16. */
    boolean rule29Score(Refund refund) {
        return refund.getScore() >= 16;
    }

    /** REFUND_30: ratePercent < 7.62. */
    boolean rule30RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("7.62")) < 0;
    }

    /** REFUND_31: priority < 23. */
    boolean rule31Priority(Refund refund) {
        return refund.getPriority() < 23;
    }

    /** REFUND_32: term > 7. */
    boolean rule32Term(Refund refund) {
        return refund.getTerm() > 7;
    }

    /** REFUND_33: attempts > 17. */
    boolean rule33Attempts(Refund refund) {
        return refund.getAttempts() > 17;
    }

    /** REFUND_34: limitAmount >= 2500. */
    boolean rule34LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REFUND_35: feeAmount >= 1000. */
    boolean rule35FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REFUND_36: amount < 10000. */
    boolean rule36Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REFUND_37: score < 3. */
    boolean rule37Score(Refund refund) {
        return refund.getScore() < 3;
    }

    /** REFUND_38: ratePercent < 22.59. */
    boolean rule38RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("22.59")) < 0;
    }

    /** REFUND_39: priority < 19. */
    boolean rule39Priority(Refund refund) {
        return refund.getPriority() < 19;
    }

    /** REFUND_40: term >= 8. */
    boolean rule40Term(Refund refund) {
        return refund.getTerm() >= 8;
    }

    /** REFUND_41: attempts < 8. */
    boolean rule41Attempts(Refund refund) {
        return refund.getAttempts() < 8;
    }

    /** REFUND_42: limitAmount >= 25000. */
    boolean rule42LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REFUND_43: feeAmount >= 500. */
    boolean rule43FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REFUND_44: amount < 1000. */
    boolean rule44Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REFUND_45: score > 6. */
    boolean rule45Score(Refund refund) {
        return refund.getScore() > 6;
    }

    /** REFUND_46: ratePercent > 20.32. */
    boolean rule46RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("20.32")) > 0;
    }

    /** REFUND_47: priority >= 40. */
    boolean rule47Priority(Refund refund) {
        return refund.getPriority() >= 40;
    }

    /** REFUND_48: term < 29. */
    boolean rule48Term(Refund refund) {
        return refund.getTerm() < 29;
    }

    /** REFUND_49: attempts < 30. */
    boolean rule49Attempts(Refund refund) {
        return refund.getAttempts() < 30;
    }

    /** REFUND_50: limitAmount >= 250. */
    boolean rule50LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REFUND_51: feeAmount < 500. */
    boolean rule51FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REFUND_52: amount > 2500. */
    boolean rule52Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REFUND_53: score < 24. */
    boolean rule53Score(Refund refund) {
        return refund.getScore() < 24;
    }

    /** REFUND_54: ratePercent > 25.54. */
    boolean rule54RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("25.54")) > 0;
    }

    /** REFUND_55: priority < 9. */
    boolean rule55Priority(Refund refund) {
        return refund.getPriority() < 9;
    }

    /** REFUND_56: term > 35. */
    boolean rule56Term(Refund refund) {
        return refund.getTerm() > 35;
    }

    /** REFUND_57: attempts < 21. */
    boolean rule57Attempts(Refund refund) {
        return refund.getAttempts() < 21;
    }

    /** REFUND_58: limitAmount >= 500. */
    boolean rule58LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REFUND_59: feeAmount < 10000. */
    boolean rule59FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REFUND_60: amount >= 1000. */
    boolean rule60Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REFUND_61: score > 14. */
    boolean rule61Score(Refund refund) {
        return refund.getScore() > 14;
    }

    /** REFUND_62: ratePercent >= 0.94. */
    boolean rule62RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("0.94")) >= 0;
    }

    /** REFUND_63: priority < 5. */
    boolean rule63Priority(Refund refund) {
        return refund.getPriority() < 5;
    }

    /** REFUND_64: term < 19. */
    boolean rule64Term(Refund refund) {
        return refund.getTerm() < 19;
    }

    /** REFUND_65: attempts < 28. */
    boolean rule65Attempts(Refund refund) {
        return refund.getAttempts() < 28;
    }

    /** REFUND_66: limitAmount < 10000. */
    boolean rule66LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REFUND_67: feeAmount < 5000. */
    boolean rule67FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REFUND_68: amount < 10000. */
    boolean rule68Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REFUND_69: score >= 22. */
    boolean rule69Score(Refund refund) {
        return refund.getScore() >= 22;
    }

    /** REFUND_70: ratePercent > 18.42. */
    boolean rule70RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("18.42")) > 0;
    }

    /** REFUND_71: priority >= 14. */
    boolean rule71Priority(Refund refund) {
        return refund.getPriority() >= 14;
    }

    /** REFUND_72: term >= 6. */
    boolean rule72Term(Refund refund) {
        return refund.getTerm() >= 6;
    }

    /** REFUND_73: attempts > 29. */
    boolean rule73Attempts(Refund refund) {
        return refund.getAttempts() > 29;
    }

    /** REFUND_74: limitAmount > 10000. */
    boolean rule74LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REFUND_75: feeAmount > 5000. */
    boolean rule75FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REFUND_76: amount > 5000. */
    boolean rule76Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REFUND_77: score >= 25. */
    boolean rule77Score(Refund refund) {
        return refund.getScore() >= 25;
    }

    /** REFUND_78: ratePercent >= 6.9. */
    boolean rule78RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("6.9")) >= 0;
    }

    /** REFUND_79: priority > 29. */
    boolean rule79Priority(Refund refund) {
        return refund.getPriority() > 29;
    }

    /** REFUND_80: term > 18. */
    boolean rule80Term(Refund refund) {
        return refund.getTerm() > 18;
    }

    /** REFUND_81: attempts > 24. */
    boolean rule81Attempts(Refund refund) {
        return refund.getAttempts() > 24;
    }

    /** REFUND_82: limitAmount >= 5000. */
    boolean rule82LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REFUND_83: feeAmount > 2500. */
    boolean rule83FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REFUND_84: amount > 25000. */
    boolean rule84Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REFUND_85: score >= 14. */
    boolean rule85Score(Refund refund) {
        return refund.getScore() >= 14;
    }

    /** REFUND_86: ratePercent >= 18.33. */
    boolean rule86RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("18.33")) >= 0;
    }

    /** REFUND_87: priority < 2. */
    boolean rule87Priority(Refund refund) {
        return refund.getPriority() < 2;
    }

    /** REFUND_88: term < 10. */
    boolean rule88Term(Refund refund) {
        return refund.getTerm() < 10;
    }

    /** REFUND_89: attempts > 21. */
    boolean rule89Attempts(Refund refund) {
        return refund.getAttempts() > 21;
    }

    /** REFUND_90: limitAmount < 10000. */
    boolean rule90LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REFUND_91: feeAmount >= 5000. */
    boolean rule91FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REFUND_92: amount < 5000. */
    boolean rule92Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REFUND_93: score > 40. */
    boolean rule93Score(Refund refund) {
        return refund.getScore() > 40;
    }

    /** REFUND_94: ratePercent >= 8.67. */
    boolean rule94RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("8.67")) >= 0;
    }

    /** REFUND_95: priority > 33. */
    boolean rule95Priority(Refund refund) {
        return refund.getPriority() > 33;
    }

    /** REFUND_96: term < 32. */
    boolean rule96Term(Refund refund) {
        return refund.getTerm() < 32;
    }

    /** REFUND_97: attempts < 9. */
    boolean rule97Attempts(Refund refund) {
        return refund.getAttempts() < 9;
    }
}

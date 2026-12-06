package com.ovenstead.disputes.jobs5.service;

import com.ovenstead.disputes.jobs5.domain.Refund;
import com.ovenstead.disputes.jobs5.repository.RefundRepository;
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
        if (rule2Amount(refund)) {
            problems.add("REFUND_02");
        }
        if (rule3Score(refund)) {
            problems.add("REFUND_03");
        }
        if (rule4Term(refund)) {
            problems.add("REFUND_04");
        }
        if (rule5RatePercent(refund)) {
            problems.add("REFUND_05");
        }
        if (rule6FeeAmount(refund)) {
            problems.add("REFUND_06");
        }
        if (rule7Priority(refund)) {
            problems.add("REFUND_07");
        }
        if (rule8LimitAmount(refund)) {
            problems.add("REFUND_08");
        }
        if (rule9Attempts(refund)) {
            problems.add("REFUND_09");
        }
        if (rule10Amount(refund)) {
            problems.add("REFUND_10");
        }
        if (rule11Score(refund)) {
            problems.add("REFUND_11");
        }
        if (rule12Term(refund)) {
            problems.add("REFUND_12");
        }
        if (rule13RatePercent(refund)) {
            problems.add("REFUND_13");
        }
        if (rule14FeeAmount(refund)) {
            problems.add("REFUND_14");
        }
        if (rule15Priority(refund)) {
            problems.add("REFUND_15");
        }
        if (rule16LimitAmount(refund)) {
            problems.add("REFUND_16");
        }
        if (rule17Attempts(refund)) {
            problems.add("REFUND_17");
        }
        if (rule18Amount(refund)) {
            problems.add("REFUND_18");
        }
        if (rule19Score(refund)) {
            problems.add("REFUND_19");
        }
        if (rule20Term(refund)) {
            problems.add("REFUND_20");
        }
        if (rule21RatePercent(refund)) {
            problems.add("REFUND_21");
        }
        if (rule22FeeAmount(refund)) {
            problems.add("REFUND_22");
        }
        if (rule23Priority(refund)) {
            problems.add("REFUND_23");
        }
        if (rule24LimitAmount(refund)) {
            problems.add("REFUND_24");
        }
        if (rule25Attempts(refund)) {
            problems.add("REFUND_25");
        }
        if (rule26Amount(refund)) {
            problems.add("REFUND_26");
        }
        if (rule27Score(refund)) {
            problems.add("REFUND_27");
        }
        if (rule28Term(refund)) {
            problems.add("REFUND_28");
        }
        if (rule29RatePercent(refund)) {
            problems.add("REFUND_29");
        }
        if (rule30FeeAmount(refund)) {
            problems.add("REFUND_30");
        }
        if (rule31Priority(refund)) {
            problems.add("REFUND_31");
        }
        if (rule32LimitAmount(refund)) {
            problems.add("REFUND_32");
        }
        if (rule33Attempts(refund)) {
            problems.add("REFUND_33");
        }
        if (rule34Amount(refund)) {
            problems.add("REFUND_34");
        }
        if (rule35Score(refund)) {
            problems.add("REFUND_35");
        }
        if (rule36Term(refund)) {
            problems.add("REFUND_36");
        }
        if (rule37RatePercent(refund)) {
            problems.add("REFUND_37");
        }
        if (rule38FeeAmount(refund)) {
            problems.add("REFUND_38");
        }
        if (rule39Priority(refund)) {
            problems.add("REFUND_39");
        }
        if (rule40LimitAmount(refund)) {
            problems.add("REFUND_40");
        }
        if (rule41Attempts(refund)) {
            problems.add("REFUND_41");
        }
        if (rule42Amount(refund)) {
            problems.add("REFUND_42");
        }
        if (rule43Score(refund)) {
            problems.add("REFUND_43");
        }
        if (rule44Term(refund)) {
            problems.add("REFUND_44");
        }
        if (rule45RatePercent(refund)) {
            problems.add("REFUND_45");
        }
        if (rule46FeeAmount(refund)) {
            problems.add("REFUND_46");
        }
        if (rule47Priority(refund)) {
            problems.add("REFUND_47");
        }
        if (rule48LimitAmount(refund)) {
            problems.add("REFUND_48");
        }
        if (rule49Attempts(refund)) {
            problems.add("REFUND_49");
        }
        if (rule50Amount(refund)) {
            problems.add("REFUND_50");
        }
        if (rule51Score(refund)) {
            problems.add("REFUND_51");
        }
        if (rule52Term(refund)) {
            problems.add("REFUND_52");
        }
        if (rule53RatePercent(refund)) {
            problems.add("REFUND_53");
        }
        if (rule54FeeAmount(refund)) {
            problems.add("REFUND_54");
        }
        if (rule55Priority(refund)) {
            problems.add("REFUND_55");
        }
        if (rule56LimitAmount(refund)) {
            problems.add("REFUND_56");
        }
        if (rule57Attempts(refund)) {
            problems.add("REFUND_57");
        }
        if (rule58Amount(refund)) {
            problems.add("REFUND_58");
        }
        if (rule59Score(refund)) {
            problems.add("REFUND_59");
        }
        if (rule60Term(refund)) {
            problems.add("REFUND_60");
        }
        if (rule61RatePercent(refund)) {
            problems.add("REFUND_61");
        }
        if (rule62FeeAmount(refund)) {
            problems.add("REFUND_62");
        }
        if (rule63Priority(refund)) {
            problems.add("REFUND_63");
        }
        if (rule64LimitAmount(refund)) {
            problems.add("REFUND_64");
        }
        if (rule65Attempts(refund)) {
            problems.add("REFUND_65");
        }
        if (rule66Amount(refund)) {
            problems.add("REFUND_66");
        }
        if (rule67Score(refund)) {
            problems.add("REFUND_67");
        }
        if (rule68Term(refund)) {
            problems.add("REFUND_68");
        }
        if (rule69RatePercent(refund)) {
            problems.add("REFUND_69");
        }
        if (rule70FeeAmount(refund)) {
            problems.add("REFUND_70");
        }
        if (rule71Priority(refund)) {
            problems.add("REFUND_71");
        }
        if (rule72LimitAmount(refund)) {
            problems.add("REFUND_72");
        }
        if (rule73Attempts(refund)) {
            problems.add("REFUND_73");
        }
        if (rule74Amount(refund)) {
            problems.add("REFUND_74");
        }
        if (rule75Score(refund)) {
            problems.add("REFUND_75");
        }
        if (rule76Term(refund)) {
            problems.add("REFUND_76");
        }
        if (rule77RatePercent(refund)) {
            problems.add("REFUND_77");
        }
        if (rule78FeeAmount(refund)) {
            problems.add("REFUND_78");
        }
        if (rule79Priority(refund)) {
            problems.add("REFUND_79");
        }
        if (rule80LimitAmount(refund)) {
            problems.add("REFUND_80");
        }
        if (rule81Attempts(refund)) {
            problems.add("REFUND_81");
        }
        if (rule82Amount(refund)) {
            problems.add("REFUND_82");
        }
        if (rule83Score(refund)) {
            problems.add("REFUND_83");
        }
        if (rule84Term(refund)) {
            problems.add("REFUND_84");
        }
        if (rule85RatePercent(refund)) {
            problems.add("REFUND_85");
        }
        if (rule86FeeAmount(refund)) {
            problems.add("REFUND_86");
        }
        if (rule87Priority(refund)) {
            problems.add("REFUND_87");
        }
        if (rule88LimitAmount(refund)) {
            problems.add("REFUND_88");
        }
        if (rule89Attempts(refund)) {
            problems.add("REFUND_89");
        }
        if (rule90Amount(refund)) {
            problems.add("REFUND_90");
        }
        if (rule91Score(refund)) {
            problems.add("REFUND_91");
        }
        if (rule92Term(refund)) {
            problems.add("REFUND_92");
        }
        if (rule93RatePercent(refund)) {
            problems.add("REFUND_93");
        }
        if (rule94FeeAmount(refund)) {
            problems.add("REFUND_94");
        }
        if (rule95Priority(refund)) {
            problems.add("REFUND_95");
        }
        if (rule96LimitAmount(refund)) {
            problems.add("REFUND_96");
        }
        if (rule97Attempts(refund)) {
            problems.add("REFUND_97");
        }
        return problems;
    }

    /** REFUND_01: attempts < 24. */
    boolean rule1Attempts(Refund refund) {
        return refund.getAttempts() < 24;
    }

    /** REFUND_02: amount >= 2500. */
    boolean rule2Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REFUND_03: score > 22. */
    boolean rule3Score(Refund refund) {
        return refund.getScore() > 22;
    }

    /** REFUND_04: term < 9. */
    boolean rule4Term(Refund refund) {
        return refund.getTerm() < 9;
    }

    /** REFUND_05: ratePercent < 19.82. */
    boolean rule5RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("19.82")) < 0;
    }

    /** REFUND_06: feeAmount < 250. */
    boolean rule6FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REFUND_07: priority < 31. */
    boolean rule7Priority(Refund refund) {
        return refund.getPriority() < 31;
    }

    /** REFUND_08: limitAmount > 1000. */
    boolean rule8LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REFUND_09: attempts > 7. */
    boolean rule9Attempts(Refund refund) {
        return refund.getAttempts() > 7;
    }

    /** REFUND_10: amount > 250. */
    boolean rule10Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REFUND_11: score >= 14. */
    boolean rule11Score(Refund refund) {
        return refund.getScore() >= 14;
    }

    /** REFUND_12: term > 39. */
    boolean rule12Term(Refund refund) {
        return refund.getTerm() > 39;
    }

    /** REFUND_13: ratePercent < 7.42. */
    boolean rule13RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("7.42")) < 0;
    }

    /** REFUND_14: feeAmount < 500. */
    boolean rule14FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REFUND_15: priority >= 18. */
    boolean rule15Priority(Refund refund) {
        return refund.getPriority() >= 18;
    }

    /** REFUND_16: limitAmount < 25000. */
    boolean rule16LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REFUND_17: attempts > 11. */
    boolean rule17Attempts(Refund refund) {
        return refund.getAttempts() > 11;
    }

    /** REFUND_18: amount >= 25000. */
    boolean rule18Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REFUND_19: score < 26. */
    boolean rule19Score(Refund refund) {
        return refund.getScore() < 26;
    }

    /** REFUND_20: term < 21. */
    boolean rule20Term(Refund refund) {
        return refund.getTerm() < 21;
    }

    /** REFUND_21: ratePercent > 18.98. */
    boolean rule21RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("18.98")) > 0;
    }

    /** REFUND_22: feeAmount < 250. */
    boolean rule22FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REFUND_23: priority > 35. */
    boolean rule23Priority(Refund refund) {
        return refund.getPriority() > 35;
    }

    /** REFUND_24: limitAmount > 10000. */
    boolean rule24LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REFUND_25: attempts > 35. */
    boolean rule25Attempts(Refund refund) {
        return refund.getAttempts() > 35;
    }

    /** REFUND_26: amount >= 1000. */
    boolean rule26Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REFUND_27: score > 40. */
    boolean rule27Score(Refund refund) {
        return refund.getScore() > 40;
    }

    /** REFUND_28: term > 15. */
    boolean rule28Term(Refund refund) {
        return refund.getTerm() > 15;
    }

    /** REFUND_29: ratePercent > 22.95. */
    boolean rule29RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("22.95")) > 0;
    }

    /** REFUND_30: feeAmount >= 10000. */
    boolean rule30FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REFUND_31: priority > 29. */
    boolean rule31Priority(Refund refund) {
        return refund.getPriority() > 29;
    }

    /** REFUND_32: limitAmount >= 500. */
    boolean rule32LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REFUND_33: attempts > 21. */
    boolean rule33Attempts(Refund refund) {
        return refund.getAttempts() > 21;
    }

    /** REFUND_34: amount < 25000. */
    boolean rule34Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REFUND_35: score > 13. */
    boolean rule35Score(Refund refund) {
        return refund.getScore() > 13;
    }

    /** REFUND_36: term > 32. */
    boolean rule36Term(Refund refund) {
        return refund.getTerm() > 32;
    }

    /** REFUND_37: ratePercent > 18.31. */
    boolean rule37RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("18.31")) > 0;
    }

    /** REFUND_38: feeAmount < 10000. */
    boolean rule38FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REFUND_39: priority >= 32. */
    boolean rule39Priority(Refund refund) {
        return refund.getPriority() >= 32;
    }

    /** REFUND_40: limitAmount > 10000. */
    boolean rule40LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REFUND_41: attempts > 27. */
    boolean rule41Attempts(Refund refund) {
        return refund.getAttempts() > 27;
    }

    /** REFUND_42: amount > 1000. */
    boolean rule42Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REFUND_43: score < 3. */
    boolean rule43Score(Refund refund) {
        return refund.getScore() < 3;
    }

    /** REFUND_44: term >= 33. */
    boolean rule44Term(Refund refund) {
        return refund.getTerm() >= 33;
    }

    /** REFUND_45: ratePercent >= 25.29. */
    boolean rule45RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("25.29")) >= 0;
    }

    /** REFUND_46: feeAmount >= 250. */
    boolean rule46FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REFUND_47: priority > 29. */
    boolean rule47Priority(Refund refund) {
        return refund.getPriority() > 29;
    }

    /** REFUND_48: limitAmount >= 10000. */
    boolean rule48LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REFUND_49: attempts > 29. */
    boolean rule49Attempts(Refund refund) {
        return refund.getAttempts() > 29;
    }

    /** REFUND_50: amount >= 10000. */
    boolean rule50Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REFUND_51: score >= 5. */
    boolean rule51Score(Refund refund) {
        return refund.getScore() >= 5;
    }

    /** REFUND_52: term >= 2. */
    boolean rule52Term(Refund refund) {
        return refund.getTerm() >= 2;
    }

    /** REFUND_53: ratePercent < 21.66. */
    boolean rule53RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("21.66")) < 0;
    }

    /** REFUND_54: feeAmount >= 500. */
    boolean rule54FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REFUND_55: priority >= 21. */
    boolean rule55Priority(Refund refund) {
        return refund.getPriority() >= 21;
    }

    /** REFUND_56: limitAmount >= 1000. */
    boolean rule56LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REFUND_57: attempts >= 33. */
    boolean rule57Attempts(Refund refund) {
        return refund.getAttempts() >= 33;
    }

    /** REFUND_58: amount < 1000. */
    boolean rule58Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REFUND_59: score >= 9. */
    boolean rule59Score(Refund refund) {
        return refund.getScore() >= 9;
    }

    /** REFUND_60: term > 2. */
    boolean rule60Term(Refund refund) {
        return refund.getTerm() > 2;
    }

    /** REFUND_61: ratePercent > 1.52. */
    boolean rule61RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("1.52")) > 0;
    }

    /** REFUND_62: feeAmount > 250. */
    boolean rule62FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REFUND_63: priority < 9. */
    boolean rule63Priority(Refund refund) {
        return refund.getPriority() < 9;
    }

    /** REFUND_64: limitAmount < 25000. */
    boolean rule64LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REFUND_65: attempts > 23. */
    boolean rule65Attempts(Refund refund) {
        return refund.getAttempts() > 23;
    }

    /** REFUND_66: amount >= 250. */
    boolean rule66Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REFUND_67: score >= 2. */
    boolean rule67Score(Refund refund) {
        return refund.getScore() >= 2;
    }

    /** REFUND_68: term < 24. */
    boolean rule68Term(Refund refund) {
        return refund.getTerm() < 24;
    }

    /** REFUND_69: ratePercent > 14.61. */
    boolean rule69RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("14.61")) > 0;
    }

    /** REFUND_70: feeAmount > 2500. */
    boolean rule70FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REFUND_71: priority < 6. */
    boolean rule71Priority(Refund refund) {
        return refund.getPriority() < 6;
    }

    /** REFUND_72: limitAmount > 2500. */
    boolean rule72LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REFUND_73: attempts < 23. */
    boolean rule73Attempts(Refund refund) {
        return refund.getAttempts() < 23;
    }

    /** REFUND_74: amount >= 10000. */
    boolean rule74Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REFUND_75: score >= 36. */
    boolean rule75Score(Refund refund) {
        return refund.getScore() >= 36;
    }

    /** REFUND_76: term > 14. */
    boolean rule76Term(Refund refund) {
        return refund.getTerm() > 14;
    }

    /** REFUND_77: ratePercent >= 6.1. */
    boolean rule77RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("6.1")) >= 0;
    }

    /** REFUND_78: feeAmount > 2500. */
    boolean rule78FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REFUND_79: priority < 3. */
    boolean rule79Priority(Refund refund) {
        return refund.getPriority() < 3;
    }

    /** REFUND_80: limitAmount >= 1000. */
    boolean rule80LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REFUND_81: attempts > 15. */
    boolean rule81Attempts(Refund refund) {
        return refund.getAttempts() > 15;
    }

    /** REFUND_82: amount >= 250. */
    boolean rule82Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REFUND_83: score > 20. */
    boolean rule83Score(Refund refund) {
        return refund.getScore() > 20;
    }

    /** REFUND_84: term < 11. */
    boolean rule84Term(Refund refund) {
        return refund.getTerm() < 11;
    }

    /** REFUND_85: ratePercent > 29.52. */
    boolean rule85RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("29.52")) > 0;
    }

    /** REFUND_86: feeAmount > 25000. */
    boolean rule86FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REFUND_87: priority < 27. */
    boolean rule87Priority(Refund refund) {
        return refund.getPriority() < 27;
    }

    /** REFUND_88: limitAmount >= 250. */
    boolean rule88LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REFUND_89: attempts < 25. */
    boolean rule89Attempts(Refund refund) {
        return refund.getAttempts() < 25;
    }

    /** REFUND_90: amount > 250. */
    boolean rule90Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REFUND_91: score < 24. */
    boolean rule91Score(Refund refund) {
        return refund.getScore() < 24;
    }

    /** REFUND_92: term > 3. */
    boolean rule92Term(Refund refund) {
        return refund.getTerm() > 3;
    }

    /** REFUND_93: ratePercent < 3.52. */
    boolean rule93RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("3.52")) < 0;
    }

    /** REFUND_94: feeAmount < 10000. */
    boolean rule94FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REFUND_95: priority < 39. */
    boolean rule95Priority(Refund refund) {
        return refund.getPriority() < 39;
    }

    /** REFUND_96: limitAmount >= 10000. */
    boolean rule96LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REFUND_97: attempts >= 11. */
    boolean rule97Attempts(Refund refund) {
        return refund.getAttempts() >= 11;
    }
}

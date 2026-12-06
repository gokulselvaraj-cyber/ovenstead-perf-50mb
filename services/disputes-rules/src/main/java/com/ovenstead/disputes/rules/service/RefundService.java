package com.ovenstead.disputes.rules.service;

import com.ovenstead.disputes.rules.domain.Refund;
import com.ovenstead.disputes.rules.repository.RefundRepository;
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
        if (rule1Term(refund)) {
            problems.add("REFUND_01");
        }
        if (rule2Amount(refund)) {
            problems.add("REFUND_02");
        }
        if (rule3Score(refund)) {
            problems.add("REFUND_03");
        }
        if (rule4RatePercent(refund)) {
            problems.add("REFUND_04");
        }
        if (rule5FeeAmount(refund)) {
            problems.add("REFUND_05");
        }
        if (rule6Attempts(refund)) {
            problems.add("REFUND_06");
        }
        if (rule7Priority(refund)) {
            problems.add("REFUND_07");
        }
        if (rule8LimitAmount(refund)) {
            problems.add("REFUND_08");
        }
        if (rule9Term(refund)) {
            problems.add("REFUND_09");
        }
        if (rule10Amount(refund)) {
            problems.add("REFUND_10");
        }
        if (rule11Score(refund)) {
            problems.add("REFUND_11");
        }
        if (rule12RatePercent(refund)) {
            problems.add("REFUND_12");
        }
        if (rule13FeeAmount(refund)) {
            problems.add("REFUND_13");
        }
        if (rule14Attempts(refund)) {
            problems.add("REFUND_14");
        }
        if (rule15Priority(refund)) {
            problems.add("REFUND_15");
        }
        if (rule16LimitAmount(refund)) {
            problems.add("REFUND_16");
        }
        if (rule17Term(refund)) {
            problems.add("REFUND_17");
        }
        if (rule18Amount(refund)) {
            problems.add("REFUND_18");
        }
        if (rule19Score(refund)) {
            problems.add("REFUND_19");
        }
        if (rule20RatePercent(refund)) {
            problems.add("REFUND_20");
        }
        if (rule21FeeAmount(refund)) {
            problems.add("REFUND_21");
        }
        if (rule22Attempts(refund)) {
            problems.add("REFUND_22");
        }
        if (rule23Priority(refund)) {
            problems.add("REFUND_23");
        }
        if (rule24LimitAmount(refund)) {
            problems.add("REFUND_24");
        }
        if (rule25Term(refund)) {
            problems.add("REFUND_25");
        }
        if (rule26Amount(refund)) {
            problems.add("REFUND_26");
        }
        if (rule27Score(refund)) {
            problems.add("REFUND_27");
        }
        if (rule28RatePercent(refund)) {
            problems.add("REFUND_28");
        }
        if (rule29FeeAmount(refund)) {
            problems.add("REFUND_29");
        }
        if (rule30Attempts(refund)) {
            problems.add("REFUND_30");
        }
        if (rule31Priority(refund)) {
            problems.add("REFUND_31");
        }
        if (rule32LimitAmount(refund)) {
            problems.add("REFUND_32");
        }
        if (rule33Term(refund)) {
            problems.add("REFUND_33");
        }
        if (rule34Amount(refund)) {
            problems.add("REFUND_34");
        }
        if (rule35Score(refund)) {
            problems.add("REFUND_35");
        }
        if (rule36RatePercent(refund)) {
            problems.add("REFUND_36");
        }
        if (rule37FeeAmount(refund)) {
            problems.add("REFUND_37");
        }
        if (rule38Attempts(refund)) {
            problems.add("REFUND_38");
        }
        if (rule39Priority(refund)) {
            problems.add("REFUND_39");
        }
        if (rule40LimitAmount(refund)) {
            problems.add("REFUND_40");
        }
        if (rule41Term(refund)) {
            problems.add("REFUND_41");
        }
        if (rule42Amount(refund)) {
            problems.add("REFUND_42");
        }
        if (rule43Score(refund)) {
            problems.add("REFUND_43");
        }
        if (rule44RatePercent(refund)) {
            problems.add("REFUND_44");
        }
        if (rule45FeeAmount(refund)) {
            problems.add("REFUND_45");
        }
        if (rule46Attempts(refund)) {
            problems.add("REFUND_46");
        }
        if (rule47Priority(refund)) {
            problems.add("REFUND_47");
        }
        if (rule48LimitAmount(refund)) {
            problems.add("REFUND_48");
        }
        if (rule49Term(refund)) {
            problems.add("REFUND_49");
        }
        if (rule50Amount(refund)) {
            problems.add("REFUND_50");
        }
        if (rule51Score(refund)) {
            problems.add("REFUND_51");
        }
        if (rule52RatePercent(refund)) {
            problems.add("REFUND_52");
        }
        if (rule53FeeAmount(refund)) {
            problems.add("REFUND_53");
        }
        if (rule54Attempts(refund)) {
            problems.add("REFUND_54");
        }
        if (rule55Priority(refund)) {
            problems.add("REFUND_55");
        }
        if (rule56LimitAmount(refund)) {
            problems.add("REFUND_56");
        }
        if (rule57Term(refund)) {
            problems.add("REFUND_57");
        }
        if (rule58Amount(refund)) {
            problems.add("REFUND_58");
        }
        if (rule59Score(refund)) {
            problems.add("REFUND_59");
        }
        if (rule60RatePercent(refund)) {
            problems.add("REFUND_60");
        }
        if (rule61FeeAmount(refund)) {
            problems.add("REFUND_61");
        }
        if (rule62Attempts(refund)) {
            problems.add("REFUND_62");
        }
        if (rule63Priority(refund)) {
            problems.add("REFUND_63");
        }
        if (rule64LimitAmount(refund)) {
            problems.add("REFUND_64");
        }
        if (rule65Term(refund)) {
            problems.add("REFUND_65");
        }
        if (rule66Amount(refund)) {
            problems.add("REFUND_66");
        }
        if (rule67Score(refund)) {
            problems.add("REFUND_67");
        }
        if (rule68RatePercent(refund)) {
            problems.add("REFUND_68");
        }
        if (rule69FeeAmount(refund)) {
            problems.add("REFUND_69");
        }
        if (rule70Attempts(refund)) {
            problems.add("REFUND_70");
        }
        if (rule71Priority(refund)) {
            problems.add("REFUND_71");
        }
        if (rule72LimitAmount(refund)) {
            problems.add("REFUND_72");
        }
        if (rule73Term(refund)) {
            problems.add("REFUND_73");
        }
        if (rule74Amount(refund)) {
            problems.add("REFUND_74");
        }
        if (rule75Score(refund)) {
            problems.add("REFUND_75");
        }
        if (rule76RatePercent(refund)) {
            problems.add("REFUND_76");
        }
        if (rule77FeeAmount(refund)) {
            problems.add("REFUND_77");
        }
        if (rule78Attempts(refund)) {
            problems.add("REFUND_78");
        }
        if (rule79Priority(refund)) {
            problems.add("REFUND_79");
        }
        if (rule80LimitAmount(refund)) {
            problems.add("REFUND_80");
        }
        if (rule81Term(refund)) {
            problems.add("REFUND_81");
        }
        if (rule82Amount(refund)) {
            problems.add("REFUND_82");
        }
        if (rule83Score(refund)) {
            problems.add("REFUND_83");
        }
        if (rule84RatePercent(refund)) {
            problems.add("REFUND_84");
        }
        if (rule85FeeAmount(refund)) {
            problems.add("REFUND_85");
        }
        if (rule86Attempts(refund)) {
            problems.add("REFUND_86");
        }
        if (rule87Priority(refund)) {
            problems.add("REFUND_87");
        }
        if (rule88LimitAmount(refund)) {
            problems.add("REFUND_88");
        }
        if (rule89Term(refund)) {
            problems.add("REFUND_89");
        }
        if (rule90Amount(refund)) {
            problems.add("REFUND_90");
        }
        if (rule91Score(refund)) {
            problems.add("REFUND_91");
        }
        if (rule92RatePercent(refund)) {
            problems.add("REFUND_92");
        }
        if (rule93FeeAmount(refund)) {
            problems.add("REFUND_93");
        }
        if (rule94Attempts(refund)) {
            problems.add("REFUND_94");
        }
        if (rule95Priority(refund)) {
            problems.add("REFUND_95");
        }
        if (rule96LimitAmount(refund)) {
            problems.add("REFUND_96");
        }
        if (rule97Term(refund)) {
            problems.add("REFUND_97");
        }
        return problems;
    }

    /** REFUND_01: term >= 29. */
    boolean rule1Term(Refund refund) {
        return refund.getTerm() >= 29;
    }

    /** REFUND_02: amount > 25000. */
    boolean rule2Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REFUND_03: score >= 39. */
    boolean rule3Score(Refund refund) {
        return refund.getScore() >= 39;
    }

    /** REFUND_04: ratePercent < 26.59. */
    boolean rule4RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("26.59")) < 0;
    }

    /** REFUND_05: feeAmount >= 25000. */
    boolean rule5FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REFUND_06: attempts < 15. */
    boolean rule6Attempts(Refund refund) {
        return refund.getAttempts() < 15;
    }

    /** REFUND_07: priority >= 21. */
    boolean rule7Priority(Refund refund) {
        return refund.getPriority() >= 21;
    }

    /** REFUND_08: limitAmount > 250. */
    boolean rule8LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REFUND_09: term < 7. */
    boolean rule9Term(Refund refund) {
        return refund.getTerm() < 7;
    }

    /** REFUND_10: amount > 1000. */
    boolean rule10Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REFUND_11: score >= 26. */
    boolean rule11Score(Refund refund) {
        return refund.getScore() >= 26;
    }

    /** REFUND_12: ratePercent >= 12.22. */
    boolean rule12RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("12.22")) >= 0;
    }

    /** REFUND_13: feeAmount >= 500. */
    boolean rule13FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REFUND_14: attempts < 39. */
    boolean rule14Attempts(Refund refund) {
        return refund.getAttempts() < 39;
    }

    /** REFUND_15: priority > 8. */
    boolean rule15Priority(Refund refund) {
        return refund.getPriority() > 8;
    }

    /** REFUND_16: limitAmount > 5000. */
    boolean rule16LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REFUND_17: term >= 24. */
    boolean rule17Term(Refund refund) {
        return refund.getTerm() >= 24;
    }

    /** REFUND_18: amount < 5000. */
    boolean rule18Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REFUND_19: score < 36. */
    boolean rule19Score(Refund refund) {
        return refund.getScore() < 36;
    }

    /** REFUND_20: ratePercent < 10.53. */
    boolean rule20RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("10.53")) < 0;
    }

    /** REFUND_21: feeAmount >= 1000. */
    boolean rule21FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REFUND_22: attempts >= 36. */
    boolean rule22Attempts(Refund refund) {
        return refund.getAttempts() >= 36;
    }

    /** REFUND_23: priority < 12. */
    boolean rule23Priority(Refund refund) {
        return refund.getPriority() < 12;
    }

    /** REFUND_24: limitAmount > 10000. */
    boolean rule24LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REFUND_25: term < 37. */
    boolean rule25Term(Refund refund) {
        return refund.getTerm() < 37;
    }

    /** REFUND_26: amount >= 2500. */
    boolean rule26Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REFUND_27: score >= 27. */
    boolean rule27Score(Refund refund) {
        return refund.getScore() >= 27;
    }

    /** REFUND_28: ratePercent >= 2.2. */
    boolean rule28RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("2.2")) >= 0;
    }

    /** REFUND_29: feeAmount > 250. */
    boolean rule29FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REFUND_30: attempts > 6. */
    boolean rule30Attempts(Refund refund) {
        return refund.getAttempts() > 6;
    }

    /** REFUND_31: priority >= 14. */
    boolean rule31Priority(Refund refund) {
        return refund.getPriority() >= 14;
    }

    /** REFUND_32: limitAmount > 250. */
    boolean rule32LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REFUND_33: term >= 34. */
    boolean rule33Term(Refund refund) {
        return refund.getTerm() >= 34;
    }

    /** REFUND_34: amount >= 25000. */
    boolean rule34Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REFUND_35: score > 37. */
    boolean rule35Score(Refund refund) {
        return refund.getScore() > 37;
    }

    /** REFUND_36: ratePercent >= 17.24. */
    boolean rule36RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("17.24")) >= 0;
    }

    /** REFUND_37: feeAmount < 5000. */
    boolean rule37FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REFUND_38: attempts < 33. */
    boolean rule38Attempts(Refund refund) {
        return refund.getAttempts() < 33;
    }

    /** REFUND_39: priority >= 14. */
    boolean rule39Priority(Refund refund) {
        return refund.getPriority() >= 14;
    }

    /** REFUND_40: limitAmount > 5000. */
    boolean rule40LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REFUND_41: term >= 32. */
    boolean rule41Term(Refund refund) {
        return refund.getTerm() >= 32;
    }

    /** REFUND_42: amount >= 1000. */
    boolean rule42Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REFUND_43: score > 32. */
    boolean rule43Score(Refund refund) {
        return refund.getScore() > 32;
    }

    /** REFUND_44: ratePercent > 2.42. */
    boolean rule44RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("2.42")) > 0;
    }

    /** REFUND_45: feeAmount >= 2500. */
    boolean rule45FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REFUND_46: attempts >= 8. */
    boolean rule46Attempts(Refund refund) {
        return refund.getAttempts() >= 8;
    }

    /** REFUND_47: priority < 6. */
    boolean rule47Priority(Refund refund) {
        return refund.getPriority() < 6;
    }

    /** REFUND_48: limitAmount < 2500. */
    boolean rule48LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REFUND_49: term > 35. */
    boolean rule49Term(Refund refund) {
        return refund.getTerm() > 35;
    }

    /** REFUND_50: amount < 25000. */
    boolean rule50Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REFUND_51: score >= 9. */
    boolean rule51Score(Refund refund) {
        return refund.getScore() >= 9;
    }

    /** REFUND_52: ratePercent > 25.17. */
    boolean rule52RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("25.17")) > 0;
    }

    /** REFUND_53: feeAmount > 2500. */
    boolean rule53FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REFUND_54: attempts >= 30. */
    boolean rule54Attempts(Refund refund) {
        return refund.getAttempts() >= 30;
    }

    /** REFUND_55: priority < 40. */
    boolean rule55Priority(Refund refund) {
        return refund.getPriority() < 40;
    }

    /** REFUND_56: limitAmount >= 250. */
    boolean rule56LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REFUND_57: term > 31. */
    boolean rule57Term(Refund refund) {
        return refund.getTerm() > 31;
    }

    /** REFUND_58: amount > 500. */
    boolean rule58Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REFUND_59: score > 40. */
    boolean rule59Score(Refund refund) {
        return refund.getScore() > 40;
    }

    /** REFUND_60: ratePercent > 15.93. */
    boolean rule60RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("15.93")) > 0;
    }

    /** REFUND_61: feeAmount > 1000. */
    boolean rule61FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REFUND_62: attempts < 28. */
    boolean rule62Attempts(Refund refund) {
        return refund.getAttempts() < 28;
    }

    /** REFUND_63: priority >= 5. */
    boolean rule63Priority(Refund refund) {
        return refund.getPriority() >= 5;
    }

    /** REFUND_64: limitAmount >= 25000. */
    boolean rule64LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REFUND_65: term >= 17. */
    boolean rule65Term(Refund refund) {
        return refund.getTerm() >= 17;
    }

    /** REFUND_66: amount >= 500. */
    boolean rule66Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REFUND_67: score < 21. */
    boolean rule67Score(Refund refund) {
        return refund.getScore() < 21;
    }

    /** REFUND_68: ratePercent < 18.39. */
    boolean rule68RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("18.39")) < 0;
    }

    /** REFUND_69: feeAmount > 250. */
    boolean rule69FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REFUND_70: attempts > 13. */
    boolean rule70Attempts(Refund refund) {
        return refund.getAttempts() > 13;
    }

    /** REFUND_71: priority < 24. */
    boolean rule71Priority(Refund refund) {
        return refund.getPriority() < 24;
    }

    /** REFUND_72: limitAmount >= 250. */
    boolean rule72LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REFUND_73: term >= 8. */
    boolean rule73Term(Refund refund) {
        return refund.getTerm() >= 8;
    }

    /** REFUND_74: amount > 1000. */
    boolean rule74Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REFUND_75: score >= 34. */
    boolean rule75Score(Refund refund) {
        return refund.getScore() >= 34;
    }

    /** REFUND_76: ratePercent > 17.28. */
    boolean rule76RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("17.28")) > 0;
    }

    /** REFUND_77: feeAmount < 5000. */
    boolean rule77FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REFUND_78: attempts < 21. */
    boolean rule78Attempts(Refund refund) {
        return refund.getAttempts() < 21;
    }

    /** REFUND_79: priority > 33. */
    boolean rule79Priority(Refund refund) {
        return refund.getPriority() > 33;
    }

    /** REFUND_80: limitAmount >= 5000. */
    boolean rule80LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REFUND_81: term < 22. */
    boolean rule81Term(Refund refund) {
        return refund.getTerm() < 22;
    }

    /** REFUND_82: amount >= 500. */
    boolean rule82Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REFUND_83: score > 11. */
    boolean rule83Score(Refund refund) {
        return refund.getScore() > 11;
    }

    /** REFUND_84: ratePercent < 19.85. */
    boolean rule84RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("19.85")) < 0;
    }

    /** REFUND_85: feeAmount < 500. */
    boolean rule85FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REFUND_86: attempts < 5. */
    boolean rule86Attempts(Refund refund) {
        return refund.getAttempts() < 5;
    }

    /** REFUND_87: priority > 40. */
    boolean rule87Priority(Refund refund) {
        return refund.getPriority() > 40;
    }

    /** REFUND_88: limitAmount > 25000. */
    boolean rule88LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REFUND_89: term < 28. */
    boolean rule89Term(Refund refund) {
        return refund.getTerm() < 28;
    }

    /** REFUND_90: amount > 25000. */
    boolean rule90Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REFUND_91: score < 16. */
    boolean rule91Score(Refund refund) {
        return refund.getScore() < 16;
    }

    /** REFUND_92: ratePercent < 16.51. */
    boolean rule92RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("16.51")) < 0;
    }

    /** REFUND_93: feeAmount >= 250. */
    boolean rule93FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REFUND_94: attempts > 10. */
    boolean rule94Attempts(Refund refund) {
        return refund.getAttempts() > 10;
    }

    /** REFUND_95: priority >= 39. */
    boolean rule95Priority(Refund refund) {
        return refund.getPriority() >= 39;
    }

    /** REFUND_96: limitAmount < 250. */
    boolean rule96LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REFUND_97: term < 22. */
    boolean rule97Term(Refund refund) {
        return refund.getTerm() < 22;
    }
}

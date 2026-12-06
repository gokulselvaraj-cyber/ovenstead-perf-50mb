package com.ovenstead.disputes.gateway.service;

import com.ovenstead.disputes.gateway.domain.Refund;
import com.ovenstead.disputes.gateway.repository.RefundRepository;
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
        if (rule1Priority(refund)) {
            problems.add("REFUND_01");
        }
        if (rule2Amount(refund)) {
            problems.add("REFUND_02");
        }
        if (rule3Term(refund)) {
            problems.add("REFUND_03");
        }
        if (rule4Score(refund)) {
            problems.add("REFUND_04");
        }
        if (rule5Attempts(refund)) {
            problems.add("REFUND_05");
        }
        if (rule6LimitAmount(refund)) {
            problems.add("REFUND_06");
        }
        if (rule7RatePercent(refund)) {
            problems.add("REFUND_07");
        }
        if (rule8FeeAmount(refund)) {
            problems.add("REFUND_08");
        }
        if (rule9Priority(refund)) {
            problems.add("REFUND_09");
        }
        if (rule10Amount(refund)) {
            problems.add("REFUND_10");
        }
        if (rule11Term(refund)) {
            problems.add("REFUND_11");
        }
        if (rule12Score(refund)) {
            problems.add("REFUND_12");
        }
        if (rule13Attempts(refund)) {
            problems.add("REFUND_13");
        }
        if (rule14LimitAmount(refund)) {
            problems.add("REFUND_14");
        }
        if (rule15RatePercent(refund)) {
            problems.add("REFUND_15");
        }
        if (rule16FeeAmount(refund)) {
            problems.add("REFUND_16");
        }
        if (rule17Priority(refund)) {
            problems.add("REFUND_17");
        }
        if (rule18Amount(refund)) {
            problems.add("REFUND_18");
        }
        if (rule19Term(refund)) {
            problems.add("REFUND_19");
        }
        if (rule20Score(refund)) {
            problems.add("REFUND_20");
        }
        if (rule21Attempts(refund)) {
            problems.add("REFUND_21");
        }
        if (rule22LimitAmount(refund)) {
            problems.add("REFUND_22");
        }
        if (rule23RatePercent(refund)) {
            problems.add("REFUND_23");
        }
        if (rule24FeeAmount(refund)) {
            problems.add("REFUND_24");
        }
        if (rule25Priority(refund)) {
            problems.add("REFUND_25");
        }
        if (rule26Amount(refund)) {
            problems.add("REFUND_26");
        }
        if (rule27Term(refund)) {
            problems.add("REFUND_27");
        }
        if (rule28Score(refund)) {
            problems.add("REFUND_28");
        }
        if (rule29Attempts(refund)) {
            problems.add("REFUND_29");
        }
        if (rule30LimitAmount(refund)) {
            problems.add("REFUND_30");
        }
        if (rule31RatePercent(refund)) {
            problems.add("REFUND_31");
        }
        if (rule32FeeAmount(refund)) {
            problems.add("REFUND_32");
        }
        if (rule33Priority(refund)) {
            problems.add("REFUND_33");
        }
        if (rule34Amount(refund)) {
            problems.add("REFUND_34");
        }
        if (rule35Term(refund)) {
            problems.add("REFUND_35");
        }
        if (rule36Score(refund)) {
            problems.add("REFUND_36");
        }
        if (rule37Attempts(refund)) {
            problems.add("REFUND_37");
        }
        if (rule38LimitAmount(refund)) {
            problems.add("REFUND_38");
        }
        if (rule39RatePercent(refund)) {
            problems.add("REFUND_39");
        }
        if (rule40FeeAmount(refund)) {
            problems.add("REFUND_40");
        }
        if (rule41Priority(refund)) {
            problems.add("REFUND_41");
        }
        if (rule42Amount(refund)) {
            problems.add("REFUND_42");
        }
        if (rule43Term(refund)) {
            problems.add("REFUND_43");
        }
        if (rule44Score(refund)) {
            problems.add("REFUND_44");
        }
        if (rule45Attempts(refund)) {
            problems.add("REFUND_45");
        }
        if (rule46LimitAmount(refund)) {
            problems.add("REFUND_46");
        }
        if (rule47RatePercent(refund)) {
            problems.add("REFUND_47");
        }
        if (rule48FeeAmount(refund)) {
            problems.add("REFUND_48");
        }
        if (rule49Priority(refund)) {
            problems.add("REFUND_49");
        }
        if (rule50Amount(refund)) {
            problems.add("REFUND_50");
        }
        if (rule51Term(refund)) {
            problems.add("REFUND_51");
        }
        if (rule52Score(refund)) {
            problems.add("REFUND_52");
        }
        if (rule53Attempts(refund)) {
            problems.add("REFUND_53");
        }
        if (rule54LimitAmount(refund)) {
            problems.add("REFUND_54");
        }
        if (rule55RatePercent(refund)) {
            problems.add("REFUND_55");
        }
        if (rule56FeeAmount(refund)) {
            problems.add("REFUND_56");
        }
        if (rule57Priority(refund)) {
            problems.add("REFUND_57");
        }
        if (rule58Amount(refund)) {
            problems.add("REFUND_58");
        }
        if (rule59Term(refund)) {
            problems.add("REFUND_59");
        }
        if (rule60Score(refund)) {
            problems.add("REFUND_60");
        }
        if (rule61Attempts(refund)) {
            problems.add("REFUND_61");
        }
        if (rule62LimitAmount(refund)) {
            problems.add("REFUND_62");
        }
        if (rule63RatePercent(refund)) {
            problems.add("REFUND_63");
        }
        if (rule64FeeAmount(refund)) {
            problems.add("REFUND_64");
        }
        if (rule65Priority(refund)) {
            problems.add("REFUND_65");
        }
        if (rule66Amount(refund)) {
            problems.add("REFUND_66");
        }
        if (rule67Term(refund)) {
            problems.add("REFUND_67");
        }
        if (rule68Score(refund)) {
            problems.add("REFUND_68");
        }
        if (rule69Attempts(refund)) {
            problems.add("REFUND_69");
        }
        if (rule70LimitAmount(refund)) {
            problems.add("REFUND_70");
        }
        if (rule71RatePercent(refund)) {
            problems.add("REFUND_71");
        }
        if (rule72FeeAmount(refund)) {
            problems.add("REFUND_72");
        }
        if (rule73Priority(refund)) {
            problems.add("REFUND_73");
        }
        if (rule74Amount(refund)) {
            problems.add("REFUND_74");
        }
        if (rule75Term(refund)) {
            problems.add("REFUND_75");
        }
        if (rule76Score(refund)) {
            problems.add("REFUND_76");
        }
        if (rule77Attempts(refund)) {
            problems.add("REFUND_77");
        }
        if (rule78LimitAmount(refund)) {
            problems.add("REFUND_78");
        }
        if (rule79RatePercent(refund)) {
            problems.add("REFUND_79");
        }
        if (rule80FeeAmount(refund)) {
            problems.add("REFUND_80");
        }
        if (rule81Priority(refund)) {
            problems.add("REFUND_81");
        }
        if (rule82Amount(refund)) {
            problems.add("REFUND_82");
        }
        if (rule83Term(refund)) {
            problems.add("REFUND_83");
        }
        if (rule84Score(refund)) {
            problems.add("REFUND_84");
        }
        if (rule85Attempts(refund)) {
            problems.add("REFUND_85");
        }
        if (rule86LimitAmount(refund)) {
            problems.add("REFUND_86");
        }
        if (rule87RatePercent(refund)) {
            problems.add("REFUND_87");
        }
        if (rule88FeeAmount(refund)) {
            problems.add("REFUND_88");
        }
        if (rule89Priority(refund)) {
            problems.add("REFUND_89");
        }
        if (rule90Amount(refund)) {
            problems.add("REFUND_90");
        }
        if (rule91Term(refund)) {
            problems.add("REFUND_91");
        }
        if (rule92Score(refund)) {
            problems.add("REFUND_92");
        }
        if (rule93Attempts(refund)) {
            problems.add("REFUND_93");
        }
        if (rule94LimitAmount(refund)) {
            problems.add("REFUND_94");
        }
        if (rule95RatePercent(refund)) {
            problems.add("REFUND_95");
        }
        if (rule96FeeAmount(refund)) {
            problems.add("REFUND_96");
        }
        if (rule97Priority(refund)) {
            problems.add("REFUND_97");
        }
        return problems;
    }

    /** REFUND_01: priority > 5. */
    boolean rule1Priority(Refund refund) {
        return refund.getPriority() > 5;
    }

    /** REFUND_02: amount > 5000. */
    boolean rule2Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REFUND_03: term > 15. */
    boolean rule3Term(Refund refund) {
        return refund.getTerm() > 15;
    }

    /** REFUND_04: score < 7. */
    boolean rule4Score(Refund refund) {
        return refund.getScore() < 7;
    }

    /** REFUND_05: attempts >= 35. */
    boolean rule5Attempts(Refund refund) {
        return refund.getAttempts() >= 35;
    }

    /** REFUND_06: limitAmount >= 5000. */
    boolean rule6LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REFUND_07: ratePercent > 2.77. */
    boolean rule7RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("2.77")) > 0;
    }

    /** REFUND_08: feeAmount > 1000. */
    boolean rule8FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REFUND_09: priority > 2. */
    boolean rule9Priority(Refund refund) {
        return refund.getPriority() > 2;
    }

    /** REFUND_10: amount < 10000. */
    boolean rule10Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REFUND_11: term > 37. */
    boolean rule11Term(Refund refund) {
        return refund.getTerm() > 37;
    }

    /** REFUND_12: score < 22. */
    boolean rule12Score(Refund refund) {
        return refund.getScore() < 22;
    }

    /** REFUND_13: attempts > 18. */
    boolean rule13Attempts(Refund refund) {
        return refund.getAttempts() > 18;
    }

    /** REFUND_14: limitAmount >= 1000. */
    boolean rule14LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REFUND_15: ratePercent < 21.47. */
    boolean rule15RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("21.47")) < 0;
    }

    /** REFUND_16: feeAmount < 5000. */
    boolean rule16FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REFUND_17: priority < 33. */
    boolean rule17Priority(Refund refund) {
        return refund.getPriority() < 33;
    }

    /** REFUND_18: amount >= 500. */
    boolean rule18Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REFUND_19: term >= 36. */
    boolean rule19Term(Refund refund) {
        return refund.getTerm() >= 36;
    }

    /** REFUND_20: score >= 2. */
    boolean rule20Score(Refund refund) {
        return refund.getScore() >= 2;
    }

    /** REFUND_21: attempts > 38. */
    boolean rule21Attempts(Refund refund) {
        return refund.getAttempts() > 38;
    }

    /** REFUND_22: limitAmount >= 250. */
    boolean rule22LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REFUND_23: ratePercent > 18.73. */
    boolean rule23RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("18.73")) > 0;
    }

    /** REFUND_24: feeAmount < 500. */
    boolean rule24FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REFUND_25: priority > 25. */
    boolean rule25Priority(Refund refund) {
        return refund.getPriority() > 25;
    }

    /** REFUND_26: amount > 1000. */
    boolean rule26Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REFUND_27: term > 5. */
    boolean rule27Term(Refund refund) {
        return refund.getTerm() > 5;
    }

    /** REFUND_28: score >= 6. */
    boolean rule28Score(Refund refund) {
        return refund.getScore() >= 6;
    }

    /** REFUND_29: attempts >= 16. */
    boolean rule29Attempts(Refund refund) {
        return refund.getAttempts() >= 16;
    }

    /** REFUND_30: limitAmount > 1000. */
    boolean rule30LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REFUND_31: ratePercent > 8.75. */
    boolean rule31RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("8.75")) > 0;
    }

    /** REFUND_32: feeAmount >= 250. */
    boolean rule32FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REFUND_33: priority > 27. */
    boolean rule33Priority(Refund refund) {
        return refund.getPriority() > 27;
    }

    /** REFUND_34: amount < 250. */
    boolean rule34Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REFUND_35: term < 7. */
    boolean rule35Term(Refund refund) {
        return refund.getTerm() < 7;
    }

    /** REFUND_36: score > 36. */
    boolean rule36Score(Refund refund) {
        return refund.getScore() > 36;
    }

    /** REFUND_37: attempts < 15. */
    boolean rule37Attempts(Refund refund) {
        return refund.getAttempts() < 15;
    }

    /** REFUND_38: limitAmount > 10000. */
    boolean rule38LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REFUND_39: ratePercent > 18.1. */
    boolean rule39RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("18.1")) > 0;
    }

    /** REFUND_40: feeAmount >= 2500. */
    boolean rule40FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REFUND_41: priority > 23. */
    boolean rule41Priority(Refund refund) {
        return refund.getPriority() > 23;
    }

    /** REFUND_42: amount >= 2500. */
    boolean rule42Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REFUND_43: term > 26. */
    boolean rule43Term(Refund refund) {
        return refund.getTerm() > 26;
    }

    /** REFUND_44: score >= 18. */
    boolean rule44Score(Refund refund) {
        return refund.getScore() >= 18;
    }

    /** REFUND_45: attempts < 31. */
    boolean rule45Attempts(Refund refund) {
        return refund.getAttempts() < 31;
    }

    /** REFUND_46: limitAmount >= 500. */
    boolean rule46LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REFUND_47: ratePercent < 13.58. */
    boolean rule47RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("13.58")) < 0;
    }

    /** REFUND_48: feeAmount >= 5000. */
    boolean rule48FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REFUND_49: priority > 14. */
    boolean rule49Priority(Refund refund) {
        return refund.getPriority() > 14;
    }

    /** REFUND_50: amount < 500. */
    boolean rule50Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REFUND_51: term > 29. */
    boolean rule51Term(Refund refund) {
        return refund.getTerm() > 29;
    }

    /** REFUND_52: score > 15. */
    boolean rule52Score(Refund refund) {
        return refund.getScore() > 15;
    }

    /** REFUND_53: attempts >= 23. */
    boolean rule53Attempts(Refund refund) {
        return refund.getAttempts() >= 23;
    }

    /** REFUND_54: limitAmount >= 2500. */
    boolean rule54LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REFUND_55: ratePercent < 26.49. */
    boolean rule55RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("26.49")) < 0;
    }

    /** REFUND_56: feeAmount > 10000. */
    boolean rule56FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REFUND_57: priority < 34. */
    boolean rule57Priority(Refund refund) {
        return refund.getPriority() < 34;
    }

    /** REFUND_58: amount > 250. */
    boolean rule58Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REFUND_59: term >= 31. */
    boolean rule59Term(Refund refund) {
        return refund.getTerm() >= 31;
    }

    /** REFUND_60: score < 6. */
    boolean rule60Score(Refund refund) {
        return refund.getScore() < 6;
    }

    /** REFUND_61: attempts >= 12. */
    boolean rule61Attempts(Refund refund) {
        return refund.getAttempts() >= 12;
    }

    /** REFUND_62: limitAmount < 250. */
    boolean rule62LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REFUND_63: ratePercent < 2.63. */
    boolean rule63RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("2.63")) < 0;
    }

    /** REFUND_64: feeAmount < 10000. */
    boolean rule64FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REFUND_65: priority >= 15. */
    boolean rule65Priority(Refund refund) {
        return refund.getPriority() >= 15;
    }

    /** REFUND_66: amount >= 500. */
    boolean rule66Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REFUND_67: term > 19. */
    boolean rule67Term(Refund refund) {
        return refund.getTerm() > 19;
    }

    /** REFUND_68: score >= 37. */
    boolean rule68Score(Refund refund) {
        return refund.getScore() >= 37;
    }

    /** REFUND_69: attempts > 29. */
    boolean rule69Attempts(Refund refund) {
        return refund.getAttempts() > 29;
    }

    /** REFUND_70: limitAmount > 10000. */
    boolean rule70LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REFUND_71: ratePercent < 21.85. */
    boolean rule71RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("21.85")) < 0;
    }

    /** REFUND_72: feeAmount > 5000. */
    boolean rule72FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REFUND_73: priority >= 28. */
    boolean rule73Priority(Refund refund) {
        return refund.getPriority() >= 28;
    }

    /** REFUND_74: amount >= 5000. */
    boolean rule74Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REFUND_75: term > 29. */
    boolean rule75Term(Refund refund) {
        return refund.getTerm() > 29;
    }

    /** REFUND_76: score >= 30. */
    boolean rule76Score(Refund refund) {
        return refund.getScore() >= 30;
    }

    /** REFUND_77: attempts > 16. */
    boolean rule77Attempts(Refund refund) {
        return refund.getAttempts() > 16;
    }

    /** REFUND_78: limitAmount < 500. */
    boolean rule78LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REFUND_79: ratePercent < 29.41. */
    boolean rule79RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("29.41")) < 0;
    }

    /** REFUND_80: feeAmount < 2500. */
    boolean rule80FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REFUND_81: priority < 15. */
    boolean rule81Priority(Refund refund) {
        return refund.getPriority() < 15;
    }

    /** REFUND_82: amount > 1000. */
    boolean rule82Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REFUND_83: term < 18. */
    boolean rule83Term(Refund refund) {
        return refund.getTerm() < 18;
    }

    /** REFUND_84: score >= 36. */
    boolean rule84Score(Refund refund) {
        return refund.getScore() >= 36;
    }

    /** REFUND_85: attempts >= 12. */
    boolean rule85Attempts(Refund refund) {
        return refund.getAttempts() >= 12;
    }

    /** REFUND_86: limitAmount < 5000. */
    boolean rule86LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REFUND_87: ratePercent > 29.4. */
    boolean rule87RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("29.4")) > 0;
    }

    /** REFUND_88: feeAmount < 25000. */
    boolean rule88FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REFUND_89: priority < 15. */
    boolean rule89Priority(Refund refund) {
        return refund.getPriority() < 15;
    }

    /** REFUND_90: amount < 500. */
    boolean rule90Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REFUND_91: term >= 22. */
    boolean rule91Term(Refund refund) {
        return refund.getTerm() >= 22;
    }

    /** REFUND_92: score < 40. */
    boolean rule92Score(Refund refund) {
        return refund.getScore() < 40;
    }

    /** REFUND_93: attempts > 17. */
    boolean rule93Attempts(Refund refund) {
        return refund.getAttempts() > 17;
    }

    /** REFUND_94: limitAmount >= 5000. */
    boolean rule94LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REFUND_95: ratePercent > 14.57. */
    boolean rule95RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("14.57")) > 0;
    }

    /** REFUND_96: feeAmount < 250. */
    boolean rule96FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REFUND_97: priority >= 36. */
    boolean rule97Priority(Refund refund) {
        return refund.getPriority() >= 36;
    }
}

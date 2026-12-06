package com.ovenstead.disputes.batch.service;

import com.ovenstead.disputes.batch.domain.Refund;
import com.ovenstead.disputes.batch.repository.RefundRepository;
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
        if (rule3FeeAmount(refund)) {
            problems.add("REFUND_03");
        }
        if (rule4Score(refund)) {
            problems.add("REFUND_04");
        }
        if (rule5LimitAmount(refund)) {
            problems.add("REFUND_05");
        }
        if (rule6RatePercent(refund)) {
            problems.add("REFUND_06");
        }
        if (rule7Term(refund)) {
            problems.add("REFUND_07");
        }
        if (rule8Attempts(refund)) {
            problems.add("REFUND_08");
        }
        if (rule9Priority(refund)) {
            problems.add("REFUND_09");
        }
        if (rule10Amount(refund)) {
            problems.add("REFUND_10");
        }
        if (rule11FeeAmount(refund)) {
            problems.add("REFUND_11");
        }
        if (rule12Score(refund)) {
            problems.add("REFUND_12");
        }
        if (rule13LimitAmount(refund)) {
            problems.add("REFUND_13");
        }
        if (rule14RatePercent(refund)) {
            problems.add("REFUND_14");
        }
        if (rule15Term(refund)) {
            problems.add("REFUND_15");
        }
        if (rule16Attempts(refund)) {
            problems.add("REFUND_16");
        }
        if (rule17Priority(refund)) {
            problems.add("REFUND_17");
        }
        if (rule18Amount(refund)) {
            problems.add("REFUND_18");
        }
        if (rule19FeeAmount(refund)) {
            problems.add("REFUND_19");
        }
        if (rule20Score(refund)) {
            problems.add("REFUND_20");
        }
        if (rule21LimitAmount(refund)) {
            problems.add("REFUND_21");
        }
        if (rule22RatePercent(refund)) {
            problems.add("REFUND_22");
        }
        if (rule23Term(refund)) {
            problems.add("REFUND_23");
        }
        if (rule24Attempts(refund)) {
            problems.add("REFUND_24");
        }
        if (rule25Priority(refund)) {
            problems.add("REFUND_25");
        }
        if (rule26Amount(refund)) {
            problems.add("REFUND_26");
        }
        if (rule27FeeAmount(refund)) {
            problems.add("REFUND_27");
        }
        if (rule28Score(refund)) {
            problems.add("REFUND_28");
        }
        if (rule29LimitAmount(refund)) {
            problems.add("REFUND_29");
        }
        if (rule30RatePercent(refund)) {
            problems.add("REFUND_30");
        }
        if (rule31Term(refund)) {
            problems.add("REFUND_31");
        }
        if (rule32Attempts(refund)) {
            problems.add("REFUND_32");
        }
        if (rule33Priority(refund)) {
            problems.add("REFUND_33");
        }
        if (rule34Amount(refund)) {
            problems.add("REFUND_34");
        }
        if (rule35FeeAmount(refund)) {
            problems.add("REFUND_35");
        }
        if (rule36Score(refund)) {
            problems.add("REFUND_36");
        }
        if (rule37LimitAmount(refund)) {
            problems.add("REFUND_37");
        }
        if (rule38RatePercent(refund)) {
            problems.add("REFUND_38");
        }
        if (rule39Term(refund)) {
            problems.add("REFUND_39");
        }
        if (rule40Attempts(refund)) {
            problems.add("REFUND_40");
        }
        if (rule41Priority(refund)) {
            problems.add("REFUND_41");
        }
        if (rule42Amount(refund)) {
            problems.add("REFUND_42");
        }
        if (rule43FeeAmount(refund)) {
            problems.add("REFUND_43");
        }
        if (rule44Score(refund)) {
            problems.add("REFUND_44");
        }
        if (rule45LimitAmount(refund)) {
            problems.add("REFUND_45");
        }
        if (rule46RatePercent(refund)) {
            problems.add("REFUND_46");
        }
        if (rule47Term(refund)) {
            problems.add("REFUND_47");
        }
        if (rule48Attempts(refund)) {
            problems.add("REFUND_48");
        }
        if (rule49Priority(refund)) {
            problems.add("REFUND_49");
        }
        if (rule50Amount(refund)) {
            problems.add("REFUND_50");
        }
        if (rule51FeeAmount(refund)) {
            problems.add("REFUND_51");
        }
        if (rule52Score(refund)) {
            problems.add("REFUND_52");
        }
        if (rule53LimitAmount(refund)) {
            problems.add("REFUND_53");
        }
        if (rule54RatePercent(refund)) {
            problems.add("REFUND_54");
        }
        if (rule55Term(refund)) {
            problems.add("REFUND_55");
        }
        if (rule56Attempts(refund)) {
            problems.add("REFUND_56");
        }
        if (rule57Priority(refund)) {
            problems.add("REFUND_57");
        }
        if (rule58Amount(refund)) {
            problems.add("REFUND_58");
        }
        if (rule59FeeAmount(refund)) {
            problems.add("REFUND_59");
        }
        if (rule60Score(refund)) {
            problems.add("REFUND_60");
        }
        if (rule61LimitAmount(refund)) {
            problems.add("REFUND_61");
        }
        if (rule62RatePercent(refund)) {
            problems.add("REFUND_62");
        }
        if (rule63Term(refund)) {
            problems.add("REFUND_63");
        }
        if (rule64Attempts(refund)) {
            problems.add("REFUND_64");
        }
        if (rule65Priority(refund)) {
            problems.add("REFUND_65");
        }
        if (rule66Amount(refund)) {
            problems.add("REFUND_66");
        }
        if (rule67FeeAmount(refund)) {
            problems.add("REFUND_67");
        }
        if (rule68Score(refund)) {
            problems.add("REFUND_68");
        }
        if (rule69LimitAmount(refund)) {
            problems.add("REFUND_69");
        }
        if (rule70RatePercent(refund)) {
            problems.add("REFUND_70");
        }
        if (rule71Term(refund)) {
            problems.add("REFUND_71");
        }
        if (rule72Attempts(refund)) {
            problems.add("REFUND_72");
        }
        if (rule73Priority(refund)) {
            problems.add("REFUND_73");
        }
        if (rule74Amount(refund)) {
            problems.add("REFUND_74");
        }
        if (rule75FeeAmount(refund)) {
            problems.add("REFUND_75");
        }
        if (rule76Score(refund)) {
            problems.add("REFUND_76");
        }
        if (rule77LimitAmount(refund)) {
            problems.add("REFUND_77");
        }
        if (rule78RatePercent(refund)) {
            problems.add("REFUND_78");
        }
        if (rule79Term(refund)) {
            problems.add("REFUND_79");
        }
        if (rule80Attempts(refund)) {
            problems.add("REFUND_80");
        }
        if (rule81Priority(refund)) {
            problems.add("REFUND_81");
        }
        if (rule82Amount(refund)) {
            problems.add("REFUND_82");
        }
        if (rule83FeeAmount(refund)) {
            problems.add("REFUND_83");
        }
        if (rule84Score(refund)) {
            problems.add("REFUND_84");
        }
        if (rule85LimitAmount(refund)) {
            problems.add("REFUND_85");
        }
        if (rule86RatePercent(refund)) {
            problems.add("REFUND_86");
        }
        if (rule87Term(refund)) {
            problems.add("REFUND_87");
        }
        if (rule88Attempts(refund)) {
            problems.add("REFUND_88");
        }
        if (rule89Priority(refund)) {
            problems.add("REFUND_89");
        }
        if (rule90Amount(refund)) {
            problems.add("REFUND_90");
        }
        if (rule91FeeAmount(refund)) {
            problems.add("REFUND_91");
        }
        if (rule92Score(refund)) {
            problems.add("REFUND_92");
        }
        if (rule93LimitAmount(refund)) {
            problems.add("REFUND_93");
        }
        if (rule94RatePercent(refund)) {
            problems.add("REFUND_94");
        }
        if (rule95Term(refund)) {
            problems.add("REFUND_95");
        }
        if (rule96Attempts(refund)) {
            problems.add("REFUND_96");
        }
        if (rule97Priority(refund)) {
            problems.add("REFUND_97");
        }
        return problems;
    }

    /** REFUND_01: priority >= 39. */
    boolean rule1Priority(Refund refund) {
        return refund.getPriority() >= 39;
    }

    /** REFUND_02: amount >= 500. */
    boolean rule2Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REFUND_03: feeAmount > 500. */
    boolean rule3FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REFUND_04: score < 24. */
    boolean rule4Score(Refund refund) {
        return refund.getScore() < 24;
    }

    /** REFUND_05: limitAmount > 2500. */
    boolean rule5LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REFUND_06: ratePercent >= 15.29. */
    boolean rule6RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("15.29")) >= 0;
    }

    /** REFUND_07: term < 17. */
    boolean rule7Term(Refund refund) {
        return refund.getTerm() < 17;
    }

    /** REFUND_08: attempts > 17. */
    boolean rule8Attempts(Refund refund) {
        return refund.getAttempts() > 17;
    }

    /** REFUND_09: priority >= 5. */
    boolean rule9Priority(Refund refund) {
        return refund.getPriority() >= 5;
    }

    /** REFUND_10: amount >= 2500. */
    boolean rule10Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REFUND_11: feeAmount < 250. */
    boolean rule11FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REFUND_12: score >= 3. */
    boolean rule12Score(Refund refund) {
        return refund.getScore() >= 3;
    }

    /** REFUND_13: limitAmount > 25000. */
    boolean rule13LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REFUND_14: ratePercent > 3.39. */
    boolean rule14RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("3.39")) > 0;
    }

    /** REFUND_15: term > 4. */
    boolean rule15Term(Refund refund) {
        return refund.getTerm() > 4;
    }

    /** REFUND_16: attempts > 3. */
    boolean rule16Attempts(Refund refund) {
        return refund.getAttempts() > 3;
    }

    /** REFUND_17: priority < 23. */
    boolean rule17Priority(Refund refund) {
        return refund.getPriority() < 23;
    }

    /** REFUND_18: amount < 2500. */
    boolean rule18Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REFUND_19: feeAmount < 5000. */
    boolean rule19FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REFUND_20: score >= 30. */
    boolean rule20Score(Refund refund) {
        return refund.getScore() >= 30;
    }

    /** REFUND_21: limitAmount > 25000. */
    boolean rule21LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REFUND_22: ratePercent < 7.67. */
    boolean rule22RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("7.67")) < 0;
    }

    /** REFUND_23: term >= 36. */
    boolean rule23Term(Refund refund) {
        return refund.getTerm() >= 36;
    }

    /** REFUND_24: attempts >= 17. */
    boolean rule24Attempts(Refund refund) {
        return refund.getAttempts() >= 17;
    }

    /** REFUND_25: priority >= 8. */
    boolean rule25Priority(Refund refund) {
        return refund.getPriority() >= 8;
    }

    /** REFUND_26: amount < 10000. */
    boolean rule26Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REFUND_27: feeAmount > 500. */
    boolean rule27FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REFUND_28: score > 13. */
    boolean rule28Score(Refund refund) {
        return refund.getScore() > 13;
    }

    /** REFUND_29: limitAmount >= 5000. */
    boolean rule29LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REFUND_30: ratePercent >= 1.51. */
    boolean rule30RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("1.51")) >= 0;
    }

    /** REFUND_31: term < 31. */
    boolean rule31Term(Refund refund) {
        return refund.getTerm() < 31;
    }

    /** REFUND_32: attempts > 15. */
    boolean rule32Attempts(Refund refund) {
        return refund.getAttempts() > 15;
    }

    /** REFUND_33: priority > 8. */
    boolean rule33Priority(Refund refund) {
        return refund.getPriority() > 8;
    }

    /** REFUND_34: amount < 1000. */
    boolean rule34Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REFUND_35: feeAmount >= 10000. */
    boolean rule35FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REFUND_36: score >= 14. */
    boolean rule36Score(Refund refund) {
        return refund.getScore() >= 14;
    }

    /** REFUND_37: limitAmount > 1000. */
    boolean rule37LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REFUND_38: ratePercent >= 5.1. */
    boolean rule38RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("5.1")) >= 0;
    }

    /** REFUND_39: term > 37. */
    boolean rule39Term(Refund refund) {
        return refund.getTerm() > 37;
    }

    /** REFUND_40: attempts >= 35. */
    boolean rule40Attempts(Refund refund) {
        return refund.getAttempts() >= 35;
    }

    /** REFUND_41: priority > 11. */
    boolean rule41Priority(Refund refund) {
        return refund.getPriority() > 11;
    }

    /** REFUND_42: amount < 5000. */
    boolean rule42Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REFUND_43: feeAmount >= 1000. */
    boolean rule43FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REFUND_44: score > 29. */
    boolean rule44Score(Refund refund) {
        return refund.getScore() > 29;
    }

    /** REFUND_45: limitAmount > 2500. */
    boolean rule45LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REFUND_46: ratePercent < 4.25. */
    boolean rule46RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("4.25")) < 0;
    }

    /** REFUND_47: term > 23. */
    boolean rule47Term(Refund refund) {
        return refund.getTerm() > 23;
    }

    /** REFUND_48: attempts >= 32. */
    boolean rule48Attempts(Refund refund) {
        return refund.getAttempts() >= 32;
    }

    /** REFUND_49: priority > 33. */
    boolean rule49Priority(Refund refund) {
        return refund.getPriority() > 33;
    }

    /** REFUND_50: amount > 250. */
    boolean rule50Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REFUND_51: feeAmount > 500. */
    boolean rule51FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REFUND_52: score < 10. */
    boolean rule52Score(Refund refund) {
        return refund.getScore() < 10;
    }

    /** REFUND_53: limitAmount > 500. */
    boolean rule53LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REFUND_54: ratePercent >= 5.62. */
    boolean rule54RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("5.62")) >= 0;
    }

    /** REFUND_55: term < 29. */
    boolean rule55Term(Refund refund) {
        return refund.getTerm() < 29;
    }

    /** REFUND_56: attempts > 24. */
    boolean rule56Attempts(Refund refund) {
        return refund.getAttempts() > 24;
    }

    /** REFUND_57: priority < 35. */
    boolean rule57Priority(Refund refund) {
        return refund.getPriority() < 35;
    }

    /** REFUND_58: amount < 25000. */
    boolean rule58Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REFUND_59: feeAmount > 2500. */
    boolean rule59FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REFUND_60: score > 11. */
    boolean rule60Score(Refund refund) {
        return refund.getScore() > 11;
    }

    /** REFUND_61: limitAmount < 25000. */
    boolean rule61LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REFUND_62: ratePercent > 16.32. */
    boolean rule62RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("16.32")) > 0;
    }

    /** REFUND_63: term >= 40. */
    boolean rule63Term(Refund refund) {
        return refund.getTerm() >= 40;
    }

    /** REFUND_64: attempts >= 19. */
    boolean rule64Attempts(Refund refund) {
        return refund.getAttempts() >= 19;
    }

    /** REFUND_65: priority >= 30. */
    boolean rule65Priority(Refund refund) {
        return refund.getPriority() >= 30;
    }

    /** REFUND_66: amount > 10000. */
    boolean rule66Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REFUND_67: feeAmount > 2500. */
    boolean rule67FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REFUND_68: score > 13. */
    boolean rule68Score(Refund refund) {
        return refund.getScore() > 13;
    }

    /** REFUND_69: limitAmount < 2500. */
    boolean rule69LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REFUND_70: ratePercent >= 28.86. */
    boolean rule70RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("28.86")) >= 0;
    }

    /** REFUND_71: term < 6. */
    boolean rule71Term(Refund refund) {
        return refund.getTerm() < 6;
    }

    /** REFUND_72: attempts >= 9. */
    boolean rule72Attempts(Refund refund) {
        return refund.getAttempts() >= 9;
    }

    /** REFUND_73: priority >= 26. */
    boolean rule73Priority(Refund refund) {
        return refund.getPriority() >= 26;
    }

    /** REFUND_74: amount >= 500. */
    boolean rule74Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REFUND_75: feeAmount > 500. */
    boolean rule75FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REFUND_76: score > 22. */
    boolean rule76Score(Refund refund) {
        return refund.getScore() > 22;
    }

    /** REFUND_77: limitAmount < 250. */
    boolean rule77LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REFUND_78: ratePercent >= 14.97. */
    boolean rule78RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("14.97")) >= 0;
    }

    /** REFUND_79: term > 17. */
    boolean rule79Term(Refund refund) {
        return refund.getTerm() > 17;
    }

    /** REFUND_80: attempts >= 10. */
    boolean rule80Attempts(Refund refund) {
        return refund.getAttempts() >= 10;
    }

    /** REFUND_81: priority > 24. */
    boolean rule81Priority(Refund refund) {
        return refund.getPriority() > 24;
    }

    /** REFUND_82: amount > 1000. */
    boolean rule82Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REFUND_83: feeAmount < 25000. */
    boolean rule83FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REFUND_84: score > 16. */
    boolean rule84Score(Refund refund) {
        return refund.getScore() > 16;
    }

    /** REFUND_85: limitAmount > 1000. */
    boolean rule85LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REFUND_86: ratePercent >= 23.17. */
    boolean rule86RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("23.17")) >= 0;
    }

    /** REFUND_87: term < 14. */
    boolean rule87Term(Refund refund) {
        return refund.getTerm() < 14;
    }

    /** REFUND_88: attempts >= 4. */
    boolean rule88Attempts(Refund refund) {
        return refund.getAttempts() >= 4;
    }

    /** REFUND_89: priority > 14. */
    boolean rule89Priority(Refund refund) {
        return refund.getPriority() > 14;
    }

    /** REFUND_90: amount >= 10000. */
    boolean rule90Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REFUND_91: feeAmount >= 25000. */
    boolean rule91FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REFUND_92: score > 4. */
    boolean rule92Score(Refund refund) {
        return refund.getScore() > 4;
    }

    /** REFUND_93: limitAmount > 10000. */
    boolean rule93LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REFUND_94: ratePercent < 12.65. */
    boolean rule94RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("12.65")) < 0;
    }

    /** REFUND_95: term < 28. */
    boolean rule95Term(Refund refund) {
        return refund.getTerm() < 28;
    }

    /** REFUND_96: attempts >= 32. */
    boolean rule96Attempts(Refund refund) {
        return refund.getAttempts() >= 32;
    }

    /** REFUND_97: priority >= 37. */
    boolean rule97Priority(Refund refund) {
        return refund.getPriority() >= 37;
    }
}

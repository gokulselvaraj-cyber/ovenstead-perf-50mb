package com.ovenstead.disputes.admin3.service;

import com.ovenstead.disputes.admin3.domain.Refund;
import com.ovenstead.disputes.admin3.repository.RefundRepository;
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
        if (rule1Amount(refund)) {
            problems.add("REFUND_01");
        }
        if (rule2Term(refund)) {
            problems.add("REFUND_02");
        }
        if (rule3FeeAmount(refund)) {
            problems.add("REFUND_03");
        }
        if (rule4LimitAmount(refund)) {
            problems.add("REFUND_04");
        }
        if (rule5Priority(refund)) {
            problems.add("REFUND_05");
        }
        if (rule6Attempts(refund)) {
            problems.add("REFUND_06");
        }
        if (rule7Score(refund)) {
            problems.add("REFUND_07");
        }
        if (rule8RatePercent(refund)) {
            problems.add("REFUND_08");
        }
        if (rule9Amount(refund)) {
            problems.add("REFUND_09");
        }
        if (rule10Term(refund)) {
            problems.add("REFUND_10");
        }
        if (rule11FeeAmount(refund)) {
            problems.add("REFUND_11");
        }
        if (rule12LimitAmount(refund)) {
            problems.add("REFUND_12");
        }
        if (rule13Priority(refund)) {
            problems.add("REFUND_13");
        }
        if (rule14Attempts(refund)) {
            problems.add("REFUND_14");
        }
        if (rule15Score(refund)) {
            problems.add("REFUND_15");
        }
        if (rule16RatePercent(refund)) {
            problems.add("REFUND_16");
        }
        if (rule17Amount(refund)) {
            problems.add("REFUND_17");
        }
        if (rule18Term(refund)) {
            problems.add("REFUND_18");
        }
        if (rule19FeeAmount(refund)) {
            problems.add("REFUND_19");
        }
        if (rule20LimitAmount(refund)) {
            problems.add("REFUND_20");
        }
        if (rule21Priority(refund)) {
            problems.add("REFUND_21");
        }
        if (rule22Attempts(refund)) {
            problems.add("REFUND_22");
        }
        if (rule23Score(refund)) {
            problems.add("REFUND_23");
        }
        if (rule24RatePercent(refund)) {
            problems.add("REFUND_24");
        }
        if (rule25Amount(refund)) {
            problems.add("REFUND_25");
        }
        if (rule26Term(refund)) {
            problems.add("REFUND_26");
        }
        if (rule27FeeAmount(refund)) {
            problems.add("REFUND_27");
        }
        if (rule28LimitAmount(refund)) {
            problems.add("REFUND_28");
        }
        if (rule29Priority(refund)) {
            problems.add("REFUND_29");
        }
        if (rule30Attempts(refund)) {
            problems.add("REFUND_30");
        }
        if (rule31Score(refund)) {
            problems.add("REFUND_31");
        }
        if (rule32RatePercent(refund)) {
            problems.add("REFUND_32");
        }
        if (rule33Amount(refund)) {
            problems.add("REFUND_33");
        }
        if (rule34Term(refund)) {
            problems.add("REFUND_34");
        }
        if (rule35FeeAmount(refund)) {
            problems.add("REFUND_35");
        }
        if (rule36LimitAmount(refund)) {
            problems.add("REFUND_36");
        }
        if (rule37Priority(refund)) {
            problems.add("REFUND_37");
        }
        if (rule38Attempts(refund)) {
            problems.add("REFUND_38");
        }
        if (rule39Score(refund)) {
            problems.add("REFUND_39");
        }
        if (rule40RatePercent(refund)) {
            problems.add("REFUND_40");
        }
        if (rule41Amount(refund)) {
            problems.add("REFUND_41");
        }
        if (rule42Term(refund)) {
            problems.add("REFUND_42");
        }
        if (rule43FeeAmount(refund)) {
            problems.add("REFUND_43");
        }
        if (rule44LimitAmount(refund)) {
            problems.add("REFUND_44");
        }
        if (rule45Priority(refund)) {
            problems.add("REFUND_45");
        }
        if (rule46Attempts(refund)) {
            problems.add("REFUND_46");
        }
        if (rule47Score(refund)) {
            problems.add("REFUND_47");
        }
        if (rule48RatePercent(refund)) {
            problems.add("REFUND_48");
        }
        if (rule49Amount(refund)) {
            problems.add("REFUND_49");
        }
        if (rule50Term(refund)) {
            problems.add("REFUND_50");
        }
        if (rule51FeeAmount(refund)) {
            problems.add("REFUND_51");
        }
        if (rule52LimitAmount(refund)) {
            problems.add("REFUND_52");
        }
        if (rule53Priority(refund)) {
            problems.add("REFUND_53");
        }
        if (rule54Attempts(refund)) {
            problems.add("REFUND_54");
        }
        if (rule55Score(refund)) {
            problems.add("REFUND_55");
        }
        if (rule56RatePercent(refund)) {
            problems.add("REFUND_56");
        }
        if (rule57Amount(refund)) {
            problems.add("REFUND_57");
        }
        if (rule58Term(refund)) {
            problems.add("REFUND_58");
        }
        if (rule59FeeAmount(refund)) {
            problems.add("REFUND_59");
        }
        if (rule60LimitAmount(refund)) {
            problems.add("REFUND_60");
        }
        if (rule61Priority(refund)) {
            problems.add("REFUND_61");
        }
        if (rule62Attempts(refund)) {
            problems.add("REFUND_62");
        }
        if (rule63Score(refund)) {
            problems.add("REFUND_63");
        }
        if (rule64RatePercent(refund)) {
            problems.add("REFUND_64");
        }
        if (rule65Amount(refund)) {
            problems.add("REFUND_65");
        }
        if (rule66Term(refund)) {
            problems.add("REFUND_66");
        }
        if (rule67FeeAmount(refund)) {
            problems.add("REFUND_67");
        }
        if (rule68LimitAmount(refund)) {
            problems.add("REFUND_68");
        }
        if (rule69Priority(refund)) {
            problems.add("REFUND_69");
        }
        if (rule70Attempts(refund)) {
            problems.add("REFUND_70");
        }
        if (rule71Score(refund)) {
            problems.add("REFUND_71");
        }
        if (rule72RatePercent(refund)) {
            problems.add("REFUND_72");
        }
        if (rule73Amount(refund)) {
            problems.add("REFUND_73");
        }
        if (rule74Term(refund)) {
            problems.add("REFUND_74");
        }
        if (rule75FeeAmount(refund)) {
            problems.add("REFUND_75");
        }
        if (rule76LimitAmount(refund)) {
            problems.add("REFUND_76");
        }
        if (rule77Priority(refund)) {
            problems.add("REFUND_77");
        }
        if (rule78Attempts(refund)) {
            problems.add("REFUND_78");
        }
        if (rule79Score(refund)) {
            problems.add("REFUND_79");
        }
        if (rule80RatePercent(refund)) {
            problems.add("REFUND_80");
        }
        if (rule81Amount(refund)) {
            problems.add("REFUND_81");
        }
        if (rule82Term(refund)) {
            problems.add("REFUND_82");
        }
        if (rule83FeeAmount(refund)) {
            problems.add("REFUND_83");
        }
        if (rule84LimitAmount(refund)) {
            problems.add("REFUND_84");
        }
        if (rule85Priority(refund)) {
            problems.add("REFUND_85");
        }
        if (rule86Attempts(refund)) {
            problems.add("REFUND_86");
        }
        if (rule87Score(refund)) {
            problems.add("REFUND_87");
        }
        if (rule88RatePercent(refund)) {
            problems.add("REFUND_88");
        }
        if (rule89Amount(refund)) {
            problems.add("REFUND_89");
        }
        if (rule90Term(refund)) {
            problems.add("REFUND_90");
        }
        if (rule91FeeAmount(refund)) {
            problems.add("REFUND_91");
        }
        if (rule92LimitAmount(refund)) {
            problems.add("REFUND_92");
        }
        if (rule93Priority(refund)) {
            problems.add("REFUND_93");
        }
        if (rule94Attempts(refund)) {
            problems.add("REFUND_94");
        }
        if (rule95Score(refund)) {
            problems.add("REFUND_95");
        }
        if (rule96RatePercent(refund)) {
            problems.add("REFUND_96");
        }
        if (rule97Amount(refund)) {
            problems.add("REFUND_97");
        }
        return problems;
    }

    /** REFUND_01: amount > 10000. */
    boolean rule1Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REFUND_02: term >= 33. */
    boolean rule2Term(Refund refund) {
        return refund.getTerm() >= 33;
    }

    /** REFUND_03: feeAmount > 10000. */
    boolean rule3FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REFUND_04: limitAmount > 25000. */
    boolean rule4LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REFUND_05: priority < 40. */
    boolean rule5Priority(Refund refund) {
        return refund.getPriority() < 40;
    }

    /** REFUND_06: attempts > 28. */
    boolean rule6Attempts(Refund refund) {
        return refund.getAttempts() > 28;
    }

    /** REFUND_07: score >= 24. */
    boolean rule7Score(Refund refund) {
        return refund.getScore() >= 24;
    }

    /** REFUND_08: ratePercent < 1.22. */
    boolean rule8RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("1.22")) < 0;
    }

    /** REFUND_09: amount < 250. */
    boolean rule9Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REFUND_10: term >= 37. */
    boolean rule10Term(Refund refund) {
        return refund.getTerm() >= 37;
    }

    /** REFUND_11: feeAmount >= 25000. */
    boolean rule11FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REFUND_12: limitAmount >= 250. */
    boolean rule12LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REFUND_13: priority > 24. */
    boolean rule13Priority(Refund refund) {
        return refund.getPriority() > 24;
    }

    /** REFUND_14: attempts >= 23. */
    boolean rule14Attempts(Refund refund) {
        return refund.getAttempts() >= 23;
    }

    /** REFUND_15: score < 24. */
    boolean rule15Score(Refund refund) {
        return refund.getScore() < 24;
    }

    /** REFUND_16: ratePercent >= 20.52. */
    boolean rule16RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("20.52")) >= 0;
    }

    /** REFUND_17: amount >= 5000. */
    boolean rule17Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REFUND_18: term < 40. */
    boolean rule18Term(Refund refund) {
        return refund.getTerm() < 40;
    }

    /** REFUND_19: feeAmount >= 5000. */
    boolean rule19FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REFUND_20: limitAmount < 250. */
    boolean rule20LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REFUND_21: priority < 38. */
    boolean rule21Priority(Refund refund) {
        return refund.getPriority() < 38;
    }

    /** REFUND_22: attempts > 38. */
    boolean rule22Attempts(Refund refund) {
        return refund.getAttempts() > 38;
    }

    /** REFUND_23: score >= 40. */
    boolean rule23Score(Refund refund) {
        return refund.getScore() >= 40;
    }

    /** REFUND_24: ratePercent < 16.28. */
    boolean rule24RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("16.28")) < 0;
    }

    /** REFUND_25: amount > 250. */
    boolean rule25Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REFUND_26: term >= 33. */
    boolean rule26Term(Refund refund) {
        return refund.getTerm() >= 33;
    }

    /** REFUND_27: feeAmount >= 10000. */
    boolean rule27FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REFUND_28: limitAmount < 10000. */
    boolean rule28LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REFUND_29: priority < 20. */
    boolean rule29Priority(Refund refund) {
        return refund.getPriority() < 20;
    }

    /** REFUND_30: attempts >= 7. */
    boolean rule30Attempts(Refund refund) {
        return refund.getAttempts() >= 7;
    }

    /** REFUND_31: score < 11. */
    boolean rule31Score(Refund refund) {
        return refund.getScore() < 11;
    }

    /** REFUND_32: ratePercent > 28.24. */
    boolean rule32RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("28.24")) > 0;
    }

    /** REFUND_33: amount >= 1000. */
    boolean rule33Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REFUND_34: term > 18. */
    boolean rule34Term(Refund refund) {
        return refund.getTerm() > 18;
    }

    /** REFUND_35: feeAmount < 2500. */
    boolean rule35FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REFUND_36: limitAmount > 500. */
    boolean rule36LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REFUND_37: priority < 34. */
    boolean rule37Priority(Refund refund) {
        return refund.getPriority() < 34;
    }

    /** REFUND_38: attempts >= 30. */
    boolean rule38Attempts(Refund refund) {
        return refund.getAttempts() >= 30;
    }

    /** REFUND_39: score < 40. */
    boolean rule39Score(Refund refund) {
        return refund.getScore() < 40;
    }

    /** REFUND_40: ratePercent > 14.11. */
    boolean rule40RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("14.11")) > 0;
    }

    /** REFUND_41: amount < 5000. */
    boolean rule41Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REFUND_42: term > 13. */
    boolean rule42Term(Refund refund) {
        return refund.getTerm() > 13;
    }

    /** REFUND_43: feeAmount >= 25000. */
    boolean rule43FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REFUND_44: limitAmount > 1000. */
    boolean rule44LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REFUND_45: priority > 13. */
    boolean rule45Priority(Refund refund) {
        return refund.getPriority() > 13;
    }

    /** REFUND_46: attempts < 22. */
    boolean rule46Attempts(Refund refund) {
        return refund.getAttempts() < 22;
    }

    /** REFUND_47: score < 21. */
    boolean rule47Score(Refund refund) {
        return refund.getScore() < 21;
    }

    /** REFUND_48: ratePercent < 11.55. */
    boolean rule48RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("11.55")) < 0;
    }

    /** REFUND_49: amount < 10000. */
    boolean rule49Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REFUND_50: term > 33. */
    boolean rule50Term(Refund refund) {
        return refund.getTerm() > 33;
    }

    /** REFUND_51: feeAmount > 1000. */
    boolean rule51FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REFUND_52: limitAmount >= 5000. */
    boolean rule52LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REFUND_53: priority > 24. */
    boolean rule53Priority(Refund refund) {
        return refund.getPriority() > 24;
    }

    /** REFUND_54: attempts >= 16. */
    boolean rule54Attempts(Refund refund) {
        return refund.getAttempts() >= 16;
    }

    /** REFUND_55: score > 27. */
    boolean rule55Score(Refund refund) {
        return refund.getScore() > 27;
    }

    /** REFUND_56: ratePercent > 25.93. */
    boolean rule56RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("25.93")) > 0;
    }

    /** REFUND_57: amount >= 1000. */
    boolean rule57Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REFUND_58: term >= 6. */
    boolean rule58Term(Refund refund) {
        return refund.getTerm() >= 6;
    }

    /** REFUND_59: feeAmount < 2500. */
    boolean rule59FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REFUND_60: limitAmount >= 10000. */
    boolean rule60LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REFUND_61: priority >= 13. */
    boolean rule61Priority(Refund refund) {
        return refund.getPriority() >= 13;
    }

    /** REFUND_62: attempts < 31. */
    boolean rule62Attempts(Refund refund) {
        return refund.getAttempts() < 31;
    }

    /** REFUND_63: score > 17. */
    boolean rule63Score(Refund refund) {
        return refund.getScore() > 17;
    }

    /** REFUND_64: ratePercent > 26.56. */
    boolean rule64RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("26.56")) > 0;
    }

    /** REFUND_65: amount < 500. */
    boolean rule65Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REFUND_66: term > 39. */
    boolean rule66Term(Refund refund) {
        return refund.getTerm() > 39;
    }

    /** REFUND_67: feeAmount >= 250. */
    boolean rule67FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REFUND_68: limitAmount >= 500. */
    boolean rule68LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REFUND_69: priority > 14. */
    boolean rule69Priority(Refund refund) {
        return refund.getPriority() > 14;
    }

    /** REFUND_70: attempts < 29. */
    boolean rule70Attempts(Refund refund) {
        return refund.getAttempts() < 29;
    }

    /** REFUND_71: score > 21. */
    boolean rule71Score(Refund refund) {
        return refund.getScore() > 21;
    }

    /** REFUND_72: ratePercent >= 4.44. */
    boolean rule72RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("4.44")) >= 0;
    }

    /** REFUND_73: amount >= 5000. */
    boolean rule73Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REFUND_74: term >= 22. */
    boolean rule74Term(Refund refund) {
        return refund.getTerm() >= 22;
    }

    /** REFUND_75: feeAmount > 25000. */
    boolean rule75FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REFUND_76: limitAmount >= 250. */
    boolean rule76LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REFUND_77: priority < 11. */
    boolean rule77Priority(Refund refund) {
        return refund.getPriority() < 11;
    }

    /** REFUND_78: attempts > 28. */
    boolean rule78Attempts(Refund refund) {
        return refund.getAttempts() > 28;
    }

    /** REFUND_79: score >= 16. */
    boolean rule79Score(Refund refund) {
        return refund.getScore() >= 16;
    }

    /** REFUND_80: ratePercent < 22.57. */
    boolean rule80RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("22.57")) < 0;
    }

    /** REFUND_81: amount < 10000. */
    boolean rule81Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REFUND_82: term >= 11. */
    boolean rule82Term(Refund refund) {
        return refund.getTerm() >= 11;
    }

    /** REFUND_83: feeAmount > 2500. */
    boolean rule83FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REFUND_84: limitAmount >= 5000. */
    boolean rule84LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REFUND_85: priority > 20. */
    boolean rule85Priority(Refund refund) {
        return refund.getPriority() > 20;
    }

    /** REFUND_86: attempts > 36. */
    boolean rule86Attempts(Refund refund) {
        return refund.getAttempts() > 36;
    }

    /** REFUND_87: score > 35. */
    boolean rule87Score(Refund refund) {
        return refund.getScore() > 35;
    }

    /** REFUND_88: ratePercent >= 7.21. */
    boolean rule88RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("7.21")) >= 0;
    }

    /** REFUND_89: amount < 1000. */
    boolean rule89Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REFUND_90: term < 28. */
    boolean rule90Term(Refund refund) {
        return refund.getTerm() < 28;
    }

    /** REFUND_91: feeAmount > 250. */
    boolean rule91FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REFUND_92: limitAmount > 25000. */
    boolean rule92LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REFUND_93: priority > 28. */
    boolean rule93Priority(Refund refund) {
        return refund.getPriority() > 28;
    }

    /** REFUND_94: attempts >= 6. */
    boolean rule94Attempts(Refund refund) {
        return refund.getAttempts() >= 6;
    }

    /** REFUND_95: score > 36. */
    boolean rule95Score(Refund refund) {
        return refund.getScore() > 36;
    }

    /** REFUND_96: ratePercent < 13.54. */
    boolean rule96RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("13.54")) < 0;
    }

    /** REFUND_97: amount < 1000. */
    boolean rule97Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }
}

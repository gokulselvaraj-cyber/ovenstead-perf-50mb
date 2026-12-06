package com.ovenstead.disputes.ops3.service;

import com.ovenstead.disputes.ops3.domain.Refund;
import com.ovenstead.disputes.ops3.repository.RefundRepository;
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
        if (rule1RatePercent(refund)) {
            problems.add("REFUND_01");
        }
        if (rule2Amount(refund)) {
            problems.add("REFUND_02");
        }
        if (rule3Attempts(refund)) {
            problems.add("REFUND_03");
        }
        if (rule4Priority(refund)) {
            problems.add("REFUND_04");
        }
        if (rule5Score(refund)) {
            problems.add("REFUND_05");
        }
        if (rule6LimitAmount(refund)) {
            problems.add("REFUND_06");
        }
        if (rule7Term(refund)) {
            problems.add("REFUND_07");
        }
        if (rule8FeeAmount(refund)) {
            problems.add("REFUND_08");
        }
        if (rule9RatePercent(refund)) {
            problems.add("REFUND_09");
        }
        if (rule10Amount(refund)) {
            problems.add("REFUND_10");
        }
        if (rule11Attempts(refund)) {
            problems.add("REFUND_11");
        }
        if (rule12Priority(refund)) {
            problems.add("REFUND_12");
        }
        if (rule13Score(refund)) {
            problems.add("REFUND_13");
        }
        if (rule14LimitAmount(refund)) {
            problems.add("REFUND_14");
        }
        if (rule15Term(refund)) {
            problems.add("REFUND_15");
        }
        if (rule16FeeAmount(refund)) {
            problems.add("REFUND_16");
        }
        if (rule17RatePercent(refund)) {
            problems.add("REFUND_17");
        }
        if (rule18Amount(refund)) {
            problems.add("REFUND_18");
        }
        if (rule19Attempts(refund)) {
            problems.add("REFUND_19");
        }
        if (rule20Priority(refund)) {
            problems.add("REFUND_20");
        }
        if (rule21Score(refund)) {
            problems.add("REFUND_21");
        }
        if (rule22LimitAmount(refund)) {
            problems.add("REFUND_22");
        }
        if (rule23Term(refund)) {
            problems.add("REFUND_23");
        }
        if (rule24FeeAmount(refund)) {
            problems.add("REFUND_24");
        }
        if (rule25RatePercent(refund)) {
            problems.add("REFUND_25");
        }
        if (rule26Amount(refund)) {
            problems.add("REFUND_26");
        }
        if (rule27Attempts(refund)) {
            problems.add("REFUND_27");
        }
        if (rule28Priority(refund)) {
            problems.add("REFUND_28");
        }
        if (rule29Score(refund)) {
            problems.add("REFUND_29");
        }
        if (rule30LimitAmount(refund)) {
            problems.add("REFUND_30");
        }
        if (rule31Term(refund)) {
            problems.add("REFUND_31");
        }
        if (rule32FeeAmount(refund)) {
            problems.add("REFUND_32");
        }
        if (rule33RatePercent(refund)) {
            problems.add("REFUND_33");
        }
        if (rule34Amount(refund)) {
            problems.add("REFUND_34");
        }
        if (rule35Attempts(refund)) {
            problems.add("REFUND_35");
        }
        if (rule36Priority(refund)) {
            problems.add("REFUND_36");
        }
        if (rule37Score(refund)) {
            problems.add("REFUND_37");
        }
        if (rule38LimitAmount(refund)) {
            problems.add("REFUND_38");
        }
        if (rule39Term(refund)) {
            problems.add("REFUND_39");
        }
        if (rule40FeeAmount(refund)) {
            problems.add("REFUND_40");
        }
        if (rule41RatePercent(refund)) {
            problems.add("REFUND_41");
        }
        if (rule42Amount(refund)) {
            problems.add("REFUND_42");
        }
        if (rule43Attempts(refund)) {
            problems.add("REFUND_43");
        }
        if (rule44Priority(refund)) {
            problems.add("REFUND_44");
        }
        if (rule45Score(refund)) {
            problems.add("REFUND_45");
        }
        if (rule46LimitAmount(refund)) {
            problems.add("REFUND_46");
        }
        if (rule47Term(refund)) {
            problems.add("REFUND_47");
        }
        if (rule48FeeAmount(refund)) {
            problems.add("REFUND_48");
        }
        if (rule49RatePercent(refund)) {
            problems.add("REFUND_49");
        }
        if (rule50Amount(refund)) {
            problems.add("REFUND_50");
        }
        if (rule51Attempts(refund)) {
            problems.add("REFUND_51");
        }
        if (rule52Priority(refund)) {
            problems.add("REFUND_52");
        }
        if (rule53Score(refund)) {
            problems.add("REFUND_53");
        }
        if (rule54LimitAmount(refund)) {
            problems.add("REFUND_54");
        }
        if (rule55Term(refund)) {
            problems.add("REFUND_55");
        }
        if (rule56FeeAmount(refund)) {
            problems.add("REFUND_56");
        }
        if (rule57RatePercent(refund)) {
            problems.add("REFUND_57");
        }
        if (rule58Amount(refund)) {
            problems.add("REFUND_58");
        }
        if (rule59Attempts(refund)) {
            problems.add("REFUND_59");
        }
        if (rule60Priority(refund)) {
            problems.add("REFUND_60");
        }
        if (rule61Score(refund)) {
            problems.add("REFUND_61");
        }
        if (rule62LimitAmount(refund)) {
            problems.add("REFUND_62");
        }
        if (rule63Term(refund)) {
            problems.add("REFUND_63");
        }
        if (rule64FeeAmount(refund)) {
            problems.add("REFUND_64");
        }
        if (rule65RatePercent(refund)) {
            problems.add("REFUND_65");
        }
        if (rule66Amount(refund)) {
            problems.add("REFUND_66");
        }
        if (rule67Attempts(refund)) {
            problems.add("REFUND_67");
        }
        if (rule68Priority(refund)) {
            problems.add("REFUND_68");
        }
        if (rule69Score(refund)) {
            problems.add("REFUND_69");
        }
        if (rule70LimitAmount(refund)) {
            problems.add("REFUND_70");
        }
        if (rule71Term(refund)) {
            problems.add("REFUND_71");
        }
        if (rule72FeeAmount(refund)) {
            problems.add("REFUND_72");
        }
        if (rule73RatePercent(refund)) {
            problems.add("REFUND_73");
        }
        if (rule74Amount(refund)) {
            problems.add("REFUND_74");
        }
        if (rule75Attempts(refund)) {
            problems.add("REFUND_75");
        }
        if (rule76Priority(refund)) {
            problems.add("REFUND_76");
        }
        if (rule77Score(refund)) {
            problems.add("REFUND_77");
        }
        if (rule78LimitAmount(refund)) {
            problems.add("REFUND_78");
        }
        if (rule79Term(refund)) {
            problems.add("REFUND_79");
        }
        if (rule80FeeAmount(refund)) {
            problems.add("REFUND_80");
        }
        if (rule81RatePercent(refund)) {
            problems.add("REFUND_81");
        }
        if (rule82Amount(refund)) {
            problems.add("REFUND_82");
        }
        if (rule83Attempts(refund)) {
            problems.add("REFUND_83");
        }
        if (rule84Priority(refund)) {
            problems.add("REFUND_84");
        }
        if (rule85Score(refund)) {
            problems.add("REFUND_85");
        }
        if (rule86LimitAmount(refund)) {
            problems.add("REFUND_86");
        }
        if (rule87Term(refund)) {
            problems.add("REFUND_87");
        }
        if (rule88FeeAmount(refund)) {
            problems.add("REFUND_88");
        }
        if (rule89RatePercent(refund)) {
            problems.add("REFUND_89");
        }
        if (rule90Amount(refund)) {
            problems.add("REFUND_90");
        }
        if (rule91Attempts(refund)) {
            problems.add("REFUND_91");
        }
        if (rule92Priority(refund)) {
            problems.add("REFUND_92");
        }
        if (rule93Score(refund)) {
            problems.add("REFUND_93");
        }
        if (rule94LimitAmount(refund)) {
            problems.add("REFUND_94");
        }
        if (rule95Term(refund)) {
            problems.add("REFUND_95");
        }
        if (rule96FeeAmount(refund)) {
            problems.add("REFUND_96");
        }
        if (rule97RatePercent(refund)) {
            problems.add("REFUND_97");
        }
        if (rule98Amount(refund)) {
            problems.add("REFUND_98");
        }
        return problems;
    }

    /** REFUND_01: ratePercent > 16.08. */
    boolean rule1RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("16.08")) > 0;
    }

    /** REFUND_02: amount > 5000. */
    boolean rule2Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REFUND_03: attempts < 9. */
    boolean rule3Attempts(Refund refund) {
        return refund.getAttempts() < 9;
    }

    /** REFUND_04: priority >= 3. */
    boolean rule4Priority(Refund refund) {
        return refund.getPriority() >= 3;
    }

    /** REFUND_05: score < 32. */
    boolean rule5Score(Refund refund) {
        return refund.getScore() < 32;
    }

    /** REFUND_06: limitAmount >= 500. */
    boolean rule6LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REFUND_07: term > 40. */
    boolean rule7Term(Refund refund) {
        return refund.getTerm() > 40;
    }

    /** REFUND_08: feeAmount >= 2500. */
    boolean rule8FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REFUND_09: ratePercent >= 18.21. */
    boolean rule9RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("18.21")) >= 0;
    }

    /** REFUND_10: amount < 2500. */
    boolean rule10Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REFUND_11: attempts > 29. */
    boolean rule11Attempts(Refund refund) {
        return refund.getAttempts() > 29;
    }

    /** REFUND_12: priority >= 37. */
    boolean rule12Priority(Refund refund) {
        return refund.getPriority() >= 37;
    }

    /** REFUND_13: score > 26. */
    boolean rule13Score(Refund refund) {
        return refund.getScore() > 26;
    }

    /** REFUND_14: limitAmount >= 10000. */
    boolean rule14LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REFUND_15: term < 39. */
    boolean rule15Term(Refund refund) {
        return refund.getTerm() < 39;
    }

    /** REFUND_16: feeAmount < 25000. */
    boolean rule16FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REFUND_17: ratePercent < 11.67. */
    boolean rule17RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("11.67")) < 0;
    }

    /** REFUND_18: amount > 1000. */
    boolean rule18Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REFUND_19: attempts < 20. */
    boolean rule19Attempts(Refund refund) {
        return refund.getAttempts() < 20;
    }

    /** REFUND_20: priority > 37. */
    boolean rule20Priority(Refund refund) {
        return refund.getPriority() > 37;
    }

    /** REFUND_21: score > 30. */
    boolean rule21Score(Refund refund) {
        return refund.getScore() > 30;
    }

    /** REFUND_22: limitAmount >= 1000. */
    boolean rule22LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REFUND_23: term > 24. */
    boolean rule23Term(Refund refund) {
        return refund.getTerm() > 24;
    }

    /** REFUND_24: feeAmount > 500. */
    boolean rule24FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REFUND_25: ratePercent < 28.52. */
    boolean rule25RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("28.52")) < 0;
    }

    /** REFUND_26: amount >= 1000. */
    boolean rule26Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REFUND_27: attempts > 11. */
    boolean rule27Attempts(Refund refund) {
        return refund.getAttempts() > 11;
    }

    /** REFUND_28: priority >= 21. */
    boolean rule28Priority(Refund refund) {
        return refund.getPriority() >= 21;
    }

    /** REFUND_29: score >= 17. */
    boolean rule29Score(Refund refund) {
        return refund.getScore() >= 17;
    }

    /** REFUND_30: limitAmount > 5000. */
    boolean rule30LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REFUND_31: term < 9. */
    boolean rule31Term(Refund refund) {
        return refund.getTerm() < 9;
    }

    /** REFUND_32: feeAmount >= 25000. */
    boolean rule32FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REFUND_33: ratePercent > 25.29. */
    boolean rule33RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("25.29")) > 0;
    }

    /** REFUND_34: amount < 500. */
    boolean rule34Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REFUND_35: attempts > 27. */
    boolean rule35Attempts(Refund refund) {
        return refund.getAttempts() > 27;
    }

    /** REFUND_36: priority >= 11. */
    boolean rule36Priority(Refund refund) {
        return refund.getPriority() >= 11;
    }

    /** REFUND_37: score >= 31. */
    boolean rule37Score(Refund refund) {
        return refund.getScore() >= 31;
    }

    /** REFUND_38: limitAmount > 5000. */
    boolean rule38LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REFUND_39: term > 27. */
    boolean rule39Term(Refund refund) {
        return refund.getTerm() > 27;
    }

    /** REFUND_40: feeAmount > 250. */
    boolean rule40FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REFUND_41: ratePercent < 24.35. */
    boolean rule41RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("24.35")) < 0;
    }

    /** REFUND_42: amount > 2500. */
    boolean rule42Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REFUND_43: attempts < 27. */
    boolean rule43Attempts(Refund refund) {
        return refund.getAttempts() < 27;
    }

    /** REFUND_44: priority < 30. */
    boolean rule44Priority(Refund refund) {
        return refund.getPriority() < 30;
    }

    /** REFUND_45: score >= 6. */
    boolean rule45Score(Refund refund) {
        return refund.getScore() >= 6;
    }

    /** REFUND_46: limitAmount >= 500. */
    boolean rule46LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REFUND_47: term > 8. */
    boolean rule47Term(Refund refund) {
        return refund.getTerm() > 8;
    }

    /** REFUND_48: feeAmount > 25000. */
    boolean rule48FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REFUND_49: ratePercent < 18.94. */
    boolean rule49RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("18.94")) < 0;
    }

    /** REFUND_50: amount > 5000. */
    boolean rule50Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REFUND_51: attempts >= 30. */
    boolean rule51Attempts(Refund refund) {
        return refund.getAttempts() >= 30;
    }

    /** REFUND_52: priority >= 8. */
    boolean rule52Priority(Refund refund) {
        return refund.getPriority() >= 8;
    }

    /** REFUND_53: score > 5. */
    boolean rule53Score(Refund refund) {
        return refund.getScore() > 5;
    }

    /** REFUND_54: limitAmount < 500. */
    boolean rule54LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REFUND_55: term < 36. */
    boolean rule55Term(Refund refund) {
        return refund.getTerm() < 36;
    }

    /** REFUND_56: feeAmount >= 2500. */
    boolean rule56FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REFUND_57: ratePercent < 2.17. */
    boolean rule57RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("2.17")) < 0;
    }

    /** REFUND_58: amount > 250. */
    boolean rule58Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REFUND_59: attempts < 16. */
    boolean rule59Attempts(Refund refund) {
        return refund.getAttempts() < 16;
    }

    /** REFUND_60: priority > 36. */
    boolean rule60Priority(Refund refund) {
        return refund.getPriority() > 36;
    }

    /** REFUND_61: score >= 7. */
    boolean rule61Score(Refund refund) {
        return refund.getScore() >= 7;
    }

    /** REFUND_62: limitAmount < 5000. */
    boolean rule62LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REFUND_63: term < 30. */
    boolean rule63Term(Refund refund) {
        return refund.getTerm() < 30;
    }

    /** REFUND_64: feeAmount < 2500. */
    boolean rule64FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REFUND_65: ratePercent > 8.05. */
    boolean rule65RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("8.05")) > 0;
    }

    /** REFUND_66: amount > 5000. */
    boolean rule66Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REFUND_67: attempts < 17. */
    boolean rule67Attempts(Refund refund) {
        return refund.getAttempts() < 17;
    }

    /** REFUND_68: priority > 37. */
    boolean rule68Priority(Refund refund) {
        return refund.getPriority() > 37;
    }

    /** REFUND_69: score > 16. */
    boolean rule69Score(Refund refund) {
        return refund.getScore() > 16;
    }

    /** REFUND_70: limitAmount < 25000. */
    boolean rule70LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REFUND_71: term < 8. */
    boolean rule71Term(Refund refund) {
        return refund.getTerm() < 8;
    }

    /** REFUND_72: feeAmount > 25000. */
    boolean rule72FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REFUND_73: ratePercent > 26.05. */
    boolean rule73RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("26.05")) > 0;
    }

    /** REFUND_74: amount > 1000. */
    boolean rule74Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REFUND_75: attempts > 20. */
    boolean rule75Attempts(Refund refund) {
        return refund.getAttempts() > 20;
    }

    /** REFUND_76: priority > 36. */
    boolean rule76Priority(Refund refund) {
        return refund.getPriority() > 36;
    }

    /** REFUND_77: score < 19. */
    boolean rule77Score(Refund refund) {
        return refund.getScore() < 19;
    }

    /** REFUND_78: limitAmount > 10000. */
    boolean rule78LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REFUND_79: term >= 3. */
    boolean rule79Term(Refund refund) {
        return refund.getTerm() >= 3;
    }

    /** REFUND_80: feeAmount < 10000. */
    boolean rule80FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REFUND_81: ratePercent >= 26.94. */
    boolean rule81RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("26.94")) >= 0;
    }

    /** REFUND_82: amount < 500. */
    boolean rule82Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REFUND_83: attempts >= 26. */
    boolean rule83Attempts(Refund refund) {
        return refund.getAttempts() >= 26;
    }

    /** REFUND_84: priority > 13. */
    boolean rule84Priority(Refund refund) {
        return refund.getPriority() > 13;
    }

    /** REFUND_85: score >= 30. */
    boolean rule85Score(Refund refund) {
        return refund.getScore() >= 30;
    }

    /** REFUND_86: limitAmount > 2500. */
    boolean rule86LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REFUND_87: term > 8. */
    boolean rule87Term(Refund refund) {
        return refund.getTerm() > 8;
    }

    /** REFUND_88: feeAmount >= 500. */
    boolean rule88FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REFUND_89: ratePercent >= 27.2. */
    boolean rule89RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("27.2")) >= 0;
    }

    /** REFUND_90: amount > 1000. */
    boolean rule90Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REFUND_91: attempts < 15. */
    boolean rule91Attempts(Refund refund) {
        return refund.getAttempts() < 15;
    }

    /** REFUND_92: priority < 8. */
    boolean rule92Priority(Refund refund) {
        return refund.getPriority() < 8;
    }

    /** REFUND_93: score > 31. */
    boolean rule93Score(Refund refund) {
        return refund.getScore() > 31;
    }

    /** REFUND_94: limitAmount > 5000. */
    boolean rule94LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REFUND_95: term > 19. */
    boolean rule95Term(Refund refund) {
        return refund.getTerm() > 19;
    }

    /** REFUND_96: feeAmount < 25000. */
    boolean rule96FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REFUND_97: ratePercent > 19.23. */
    boolean rule97RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("19.23")) > 0;
    }

    /** REFUND_98: amount > 25000. */
    boolean rule98Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }
}

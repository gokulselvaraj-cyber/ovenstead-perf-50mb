package com.ovenstead.disputes.portal2.service;

import com.ovenstead.disputes.portal2.domain.Refund;
import com.ovenstead.disputes.portal2.repository.RefundRepository;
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
        if (rule2LimitAmount(refund)) {
            problems.add("REFUND_02");
        }
        if (rule3Score(refund)) {
            problems.add("REFUND_03");
        }
        if (rule4FeeAmount(refund)) {
            problems.add("REFUND_04");
        }
        if (rule5Priority(refund)) {
            problems.add("REFUND_05");
        }
        if (rule6Term(refund)) {
            problems.add("REFUND_06");
        }
        if (rule7Attempts(refund)) {
            problems.add("REFUND_07");
        }
        if (rule8RatePercent(refund)) {
            problems.add("REFUND_08");
        }
        if (rule9Amount(refund)) {
            problems.add("REFUND_09");
        }
        if (rule10LimitAmount(refund)) {
            problems.add("REFUND_10");
        }
        if (rule11Score(refund)) {
            problems.add("REFUND_11");
        }
        if (rule12FeeAmount(refund)) {
            problems.add("REFUND_12");
        }
        if (rule13Priority(refund)) {
            problems.add("REFUND_13");
        }
        if (rule14Term(refund)) {
            problems.add("REFUND_14");
        }
        if (rule15Attempts(refund)) {
            problems.add("REFUND_15");
        }
        if (rule16RatePercent(refund)) {
            problems.add("REFUND_16");
        }
        if (rule17Amount(refund)) {
            problems.add("REFUND_17");
        }
        if (rule18LimitAmount(refund)) {
            problems.add("REFUND_18");
        }
        if (rule19Score(refund)) {
            problems.add("REFUND_19");
        }
        if (rule20FeeAmount(refund)) {
            problems.add("REFUND_20");
        }
        if (rule21Priority(refund)) {
            problems.add("REFUND_21");
        }
        if (rule22Term(refund)) {
            problems.add("REFUND_22");
        }
        if (rule23Attempts(refund)) {
            problems.add("REFUND_23");
        }
        if (rule24RatePercent(refund)) {
            problems.add("REFUND_24");
        }
        if (rule25Amount(refund)) {
            problems.add("REFUND_25");
        }
        if (rule26LimitAmount(refund)) {
            problems.add("REFUND_26");
        }
        if (rule27Score(refund)) {
            problems.add("REFUND_27");
        }
        if (rule28FeeAmount(refund)) {
            problems.add("REFUND_28");
        }
        if (rule29Priority(refund)) {
            problems.add("REFUND_29");
        }
        if (rule30Term(refund)) {
            problems.add("REFUND_30");
        }
        if (rule31Attempts(refund)) {
            problems.add("REFUND_31");
        }
        if (rule32RatePercent(refund)) {
            problems.add("REFUND_32");
        }
        if (rule33Amount(refund)) {
            problems.add("REFUND_33");
        }
        if (rule34LimitAmount(refund)) {
            problems.add("REFUND_34");
        }
        if (rule35Score(refund)) {
            problems.add("REFUND_35");
        }
        if (rule36FeeAmount(refund)) {
            problems.add("REFUND_36");
        }
        if (rule37Priority(refund)) {
            problems.add("REFUND_37");
        }
        if (rule38Term(refund)) {
            problems.add("REFUND_38");
        }
        if (rule39Attempts(refund)) {
            problems.add("REFUND_39");
        }
        if (rule40RatePercent(refund)) {
            problems.add("REFUND_40");
        }
        if (rule41Amount(refund)) {
            problems.add("REFUND_41");
        }
        if (rule42LimitAmount(refund)) {
            problems.add("REFUND_42");
        }
        if (rule43Score(refund)) {
            problems.add("REFUND_43");
        }
        if (rule44FeeAmount(refund)) {
            problems.add("REFUND_44");
        }
        if (rule45Priority(refund)) {
            problems.add("REFUND_45");
        }
        if (rule46Term(refund)) {
            problems.add("REFUND_46");
        }
        if (rule47Attempts(refund)) {
            problems.add("REFUND_47");
        }
        if (rule48RatePercent(refund)) {
            problems.add("REFUND_48");
        }
        if (rule49Amount(refund)) {
            problems.add("REFUND_49");
        }
        if (rule50LimitAmount(refund)) {
            problems.add("REFUND_50");
        }
        if (rule51Score(refund)) {
            problems.add("REFUND_51");
        }
        if (rule52FeeAmount(refund)) {
            problems.add("REFUND_52");
        }
        if (rule53Priority(refund)) {
            problems.add("REFUND_53");
        }
        if (rule54Term(refund)) {
            problems.add("REFUND_54");
        }
        if (rule55Attempts(refund)) {
            problems.add("REFUND_55");
        }
        if (rule56RatePercent(refund)) {
            problems.add("REFUND_56");
        }
        if (rule57Amount(refund)) {
            problems.add("REFUND_57");
        }
        if (rule58LimitAmount(refund)) {
            problems.add("REFUND_58");
        }
        if (rule59Score(refund)) {
            problems.add("REFUND_59");
        }
        if (rule60FeeAmount(refund)) {
            problems.add("REFUND_60");
        }
        if (rule61Priority(refund)) {
            problems.add("REFUND_61");
        }
        if (rule62Term(refund)) {
            problems.add("REFUND_62");
        }
        if (rule63Attempts(refund)) {
            problems.add("REFUND_63");
        }
        if (rule64RatePercent(refund)) {
            problems.add("REFUND_64");
        }
        if (rule65Amount(refund)) {
            problems.add("REFUND_65");
        }
        if (rule66LimitAmount(refund)) {
            problems.add("REFUND_66");
        }
        if (rule67Score(refund)) {
            problems.add("REFUND_67");
        }
        if (rule68FeeAmount(refund)) {
            problems.add("REFUND_68");
        }
        if (rule69Priority(refund)) {
            problems.add("REFUND_69");
        }
        if (rule70Term(refund)) {
            problems.add("REFUND_70");
        }
        if (rule71Attempts(refund)) {
            problems.add("REFUND_71");
        }
        if (rule72RatePercent(refund)) {
            problems.add("REFUND_72");
        }
        if (rule73Amount(refund)) {
            problems.add("REFUND_73");
        }
        if (rule74LimitAmount(refund)) {
            problems.add("REFUND_74");
        }
        if (rule75Score(refund)) {
            problems.add("REFUND_75");
        }
        if (rule76FeeAmount(refund)) {
            problems.add("REFUND_76");
        }
        if (rule77Priority(refund)) {
            problems.add("REFUND_77");
        }
        if (rule78Term(refund)) {
            problems.add("REFUND_78");
        }
        if (rule79Attempts(refund)) {
            problems.add("REFUND_79");
        }
        if (rule80RatePercent(refund)) {
            problems.add("REFUND_80");
        }
        if (rule81Amount(refund)) {
            problems.add("REFUND_81");
        }
        if (rule82LimitAmount(refund)) {
            problems.add("REFUND_82");
        }
        if (rule83Score(refund)) {
            problems.add("REFUND_83");
        }
        if (rule84FeeAmount(refund)) {
            problems.add("REFUND_84");
        }
        if (rule85Priority(refund)) {
            problems.add("REFUND_85");
        }
        if (rule86Term(refund)) {
            problems.add("REFUND_86");
        }
        if (rule87Attempts(refund)) {
            problems.add("REFUND_87");
        }
        if (rule88RatePercent(refund)) {
            problems.add("REFUND_88");
        }
        if (rule89Amount(refund)) {
            problems.add("REFUND_89");
        }
        if (rule90LimitAmount(refund)) {
            problems.add("REFUND_90");
        }
        if (rule91Score(refund)) {
            problems.add("REFUND_91");
        }
        if (rule92FeeAmount(refund)) {
            problems.add("REFUND_92");
        }
        if (rule93Priority(refund)) {
            problems.add("REFUND_93");
        }
        if (rule94Term(refund)) {
            problems.add("REFUND_94");
        }
        if (rule95Attempts(refund)) {
            problems.add("REFUND_95");
        }
        if (rule96RatePercent(refund)) {
            problems.add("REFUND_96");
        }
        if (rule97Amount(refund)) {
            problems.add("REFUND_97");
        }
        if (rule98LimitAmount(refund)) {
            problems.add("REFUND_98");
        }
        return problems;
    }

    /** REFUND_01: amount >= 25000. */
    boolean rule1Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REFUND_02: limitAmount < 10000. */
    boolean rule2LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REFUND_03: score > 40. */
    boolean rule3Score(Refund refund) {
        return refund.getScore() > 40;
    }

    /** REFUND_04: feeAmount >= 1000. */
    boolean rule4FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REFUND_05: priority >= 13. */
    boolean rule5Priority(Refund refund) {
        return refund.getPriority() >= 13;
    }

    /** REFUND_06: term < 17. */
    boolean rule6Term(Refund refund) {
        return refund.getTerm() < 17;
    }

    /** REFUND_07: attempts < 6. */
    boolean rule7Attempts(Refund refund) {
        return refund.getAttempts() < 6;
    }

    /** REFUND_08: ratePercent < 6.94. */
    boolean rule8RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("6.94")) < 0;
    }

    /** REFUND_09: amount > 5000. */
    boolean rule9Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REFUND_10: limitAmount >= 10000. */
    boolean rule10LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REFUND_11: score < 6. */
    boolean rule11Score(Refund refund) {
        return refund.getScore() < 6;
    }

    /** REFUND_12: feeAmount < 10000. */
    boolean rule12FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REFUND_13: priority > 11. */
    boolean rule13Priority(Refund refund) {
        return refund.getPriority() > 11;
    }

    /** REFUND_14: term > 36. */
    boolean rule14Term(Refund refund) {
        return refund.getTerm() > 36;
    }

    /** REFUND_15: attempts >= 3. */
    boolean rule15Attempts(Refund refund) {
        return refund.getAttempts() >= 3;
    }

    /** REFUND_16: ratePercent < 2.3. */
    boolean rule16RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("2.3")) < 0;
    }

    /** REFUND_17: amount < 25000. */
    boolean rule17Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REFUND_18: limitAmount >= 1000. */
    boolean rule18LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REFUND_19: score >= 28. */
    boolean rule19Score(Refund refund) {
        return refund.getScore() >= 28;
    }

    /** REFUND_20: feeAmount > 10000. */
    boolean rule20FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REFUND_21: priority < 32. */
    boolean rule21Priority(Refund refund) {
        return refund.getPriority() < 32;
    }

    /** REFUND_22: term < 30. */
    boolean rule22Term(Refund refund) {
        return refund.getTerm() < 30;
    }

    /** REFUND_23: attempts >= 40. */
    boolean rule23Attempts(Refund refund) {
        return refund.getAttempts() >= 40;
    }

    /** REFUND_24: ratePercent >= 2.98. */
    boolean rule24RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("2.98")) >= 0;
    }

    /** REFUND_25: amount > 500. */
    boolean rule25Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REFUND_26: limitAmount >= 1000. */
    boolean rule26LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REFUND_27: score < 6. */
    boolean rule27Score(Refund refund) {
        return refund.getScore() < 6;
    }

    /** REFUND_28: feeAmount >= 1000. */
    boolean rule28FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REFUND_29: priority < 22. */
    boolean rule29Priority(Refund refund) {
        return refund.getPriority() < 22;
    }

    /** REFUND_30: term > 20. */
    boolean rule30Term(Refund refund) {
        return refund.getTerm() > 20;
    }

    /** REFUND_31: attempts < 7. */
    boolean rule31Attempts(Refund refund) {
        return refund.getAttempts() < 7;
    }

    /** REFUND_32: ratePercent >= 28.75. */
    boolean rule32RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("28.75")) >= 0;
    }

    /** REFUND_33: amount > 250. */
    boolean rule33Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REFUND_34: limitAmount > 5000. */
    boolean rule34LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REFUND_35: score >= 32. */
    boolean rule35Score(Refund refund) {
        return refund.getScore() >= 32;
    }

    /** REFUND_36: feeAmount >= 2500. */
    boolean rule36FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REFUND_37: priority > 5. */
    boolean rule37Priority(Refund refund) {
        return refund.getPriority() > 5;
    }

    /** REFUND_38: term > 14. */
    boolean rule38Term(Refund refund) {
        return refund.getTerm() > 14;
    }

    /** REFUND_39: attempts > 20. */
    boolean rule39Attempts(Refund refund) {
        return refund.getAttempts() > 20;
    }

    /** REFUND_40: ratePercent >= 20.85. */
    boolean rule40RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("20.85")) >= 0;
    }

    /** REFUND_41: amount > 500. */
    boolean rule41Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REFUND_42: limitAmount >= 5000. */
    boolean rule42LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REFUND_43: score > 7. */
    boolean rule43Score(Refund refund) {
        return refund.getScore() > 7;
    }

    /** REFUND_44: feeAmount >= 10000. */
    boolean rule44FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REFUND_45: priority > 3. */
    boolean rule45Priority(Refund refund) {
        return refund.getPriority() > 3;
    }

    /** REFUND_46: term >= 34. */
    boolean rule46Term(Refund refund) {
        return refund.getTerm() >= 34;
    }

    /** REFUND_47: attempts < 15. */
    boolean rule47Attempts(Refund refund) {
        return refund.getAttempts() < 15;
    }

    /** REFUND_48: ratePercent >= 7.73. */
    boolean rule48RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("7.73")) >= 0;
    }

    /** REFUND_49: amount < 250. */
    boolean rule49Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REFUND_50: limitAmount >= 5000. */
    boolean rule50LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REFUND_51: score >= 37. */
    boolean rule51Score(Refund refund) {
        return refund.getScore() >= 37;
    }

    /** REFUND_52: feeAmount >= 500. */
    boolean rule52FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REFUND_53: priority >= 17. */
    boolean rule53Priority(Refund refund) {
        return refund.getPriority() >= 17;
    }

    /** REFUND_54: term < 31. */
    boolean rule54Term(Refund refund) {
        return refund.getTerm() < 31;
    }

    /** REFUND_55: attempts > 37. */
    boolean rule55Attempts(Refund refund) {
        return refund.getAttempts() > 37;
    }

    /** REFUND_56: ratePercent >= 17.82. */
    boolean rule56RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("17.82")) >= 0;
    }

    /** REFUND_57: amount >= 250. */
    boolean rule57Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REFUND_58: limitAmount < 250. */
    boolean rule58LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REFUND_59: score < 26. */
    boolean rule59Score(Refund refund) {
        return refund.getScore() < 26;
    }

    /** REFUND_60: feeAmount > 25000. */
    boolean rule60FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REFUND_61: priority >= 13. */
    boolean rule61Priority(Refund refund) {
        return refund.getPriority() >= 13;
    }

    /** REFUND_62: term < 31. */
    boolean rule62Term(Refund refund) {
        return refund.getTerm() < 31;
    }

    /** REFUND_63: attempts >= 24. */
    boolean rule63Attempts(Refund refund) {
        return refund.getAttempts() >= 24;
    }

    /** REFUND_64: ratePercent >= 19.66. */
    boolean rule64RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("19.66")) >= 0;
    }

    /** REFUND_65: amount > 5000. */
    boolean rule65Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REFUND_66: limitAmount < 250. */
    boolean rule66LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REFUND_67: score >= 19. */
    boolean rule67Score(Refund refund) {
        return refund.getScore() >= 19;
    }

    /** REFUND_68: feeAmount > 250. */
    boolean rule68FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REFUND_69: priority < 7. */
    boolean rule69Priority(Refund refund) {
        return refund.getPriority() < 7;
    }

    /** REFUND_70: term >= 29. */
    boolean rule70Term(Refund refund) {
        return refund.getTerm() >= 29;
    }

    /** REFUND_71: attempts < 20. */
    boolean rule71Attempts(Refund refund) {
        return refund.getAttempts() < 20;
    }

    /** REFUND_72: ratePercent > 16.29. */
    boolean rule72RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("16.29")) > 0;
    }

    /** REFUND_73: amount > 10000. */
    boolean rule73Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REFUND_74: limitAmount < 250. */
    boolean rule74LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REFUND_75: score < 16. */
    boolean rule75Score(Refund refund) {
        return refund.getScore() < 16;
    }

    /** REFUND_76: feeAmount >= 25000. */
    boolean rule76FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REFUND_77: priority > 12. */
    boolean rule77Priority(Refund refund) {
        return refund.getPriority() > 12;
    }

    /** REFUND_78: term >= 9. */
    boolean rule78Term(Refund refund) {
        return refund.getTerm() >= 9;
    }

    /** REFUND_79: attempts > 12. */
    boolean rule79Attempts(Refund refund) {
        return refund.getAttempts() > 12;
    }

    /** REFUND_80: ratePercent > 14.05. */
    boolean rule80RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("14.05")) > 0;
    }

    /** REFUND_81: amount > 1000. */
    boolean rule81Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REFUND_82: limitAmount < 2500. */
    boolean rule82LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REFUND_83: score < 27. */
    boolean rule83Score(Refund refund) {
        return refund.getScore() < 27;
    }

    /** REFUND_84: feeAmount > 500. */
    boolean rule84FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REFUND_85: priority > 37. */
    boolean rule85Priority(Refund refund) {
        return refund.getPriority() > 37;
    }

    /** REFUND_86: term >= 3. */
    boolean rule86Term(Refund refund) {
        return refund.getTerm() >= 3;
    }

    /** REFUND_87: attempts >= 30. */
    boolean rule87Attempts(Refund refund) {
        return refund.getAttempts() >= 30;
    }

    /** REFUND_88: ratePercent > 3.17. */
    boolean rule88RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("3.17")) > 0;
    }

    /** REFUND_89: amount > 1000. */
    boolean rule89Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REFUND_90: limitAmount > 1000. */
    boolean rule90LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REFUND_91: score < 24. */
    boolean rule91Score(Refund refund) {
        return refund.getScore() < 24;
    }

    /** REFUND_92: feeAmount >= 25000. */
    boolean rule92FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REFUND_93: priority < 7. */
    boolean rule93Priority(Refund refund) {
        return refund.getPriority() < 7;
    }

    /** REFUND_94: term < 23. */
    boolean rule94Term(Refund refund) {
        return refund.getTerm() < 23;
    }

    /** REFUND_95: attempts >= 23. */
    boolean rule95Attempts(Refund refund) {
        return refund.getAttempts() >= 23;
    }

    /** REFUND_96: ratePercent > 12.81. */
    boolean rule96RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("12.81")) > 0;
    }

    /** REFUND_97: amount > 10000. */
    boolean rule97Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REFUND_98: limitAmount > 250. */
    boolean rule98LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }
}

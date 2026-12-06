package com.ovenstead.disputes.ops2.service;

import com.ovenstead.disputes.ops2.domain.Refund;
import com.ovenstead.disputes.ops2.repository.RefundRepository;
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
        if (rule2Score(refund)) {
            problems.add("REFUND_02");
        }
        if (rule3LimitAmount(refund)) {
            problems.add("REFUND_03");
        }
        if (rule4FeeAmount(refund)) {
            problems.add("REFUND_04");
        }
        if (rule5Priority(refund)) {
            problems.add("REFUND_05");
        }
        if (rule6Attempts(refund)) {
            problems.add("REFUND_06");
        }
        if (rule7Term(refund)) {
            problems.add("REFUND_07");
        }
        if (rule8RatePercent(refund)) {
            problems.add("REFUND_08");
        }
        if (rule9Amount(refund)) {
            problems.add("REFUND_09");
        }
        if (rule10Score(refund)) {
            problems.add("REFUND_10");
        }
        if (rule11LimitAmount(refund)) {
            problems.add("REFUND_11");
        }
        if (rule12FeeAmount(refund)) {
            problems.add("REFUND_12");
        }
        if (rule13Priority(refund)) {
            problems.add("REFUND_13");
        }
        if (rule14Attempts(refund)) {
            problems.add("REFUND_14");
        }
        if (rule15Term(refund)) {
            problems.add("REFUND_15");
        }
        if (rule16RatePercent(refund)) {
            problems.add("REFUND_16");
        }
        if (rule17Amount(refund)) {
            problems.add("REFUND_17");
        }
        if (rule18Score(refund)) {
            problems.add("REFUND_18");
        }
        if (rule19LimitAmount(refund)) {
            problems.add("REFUND_19");
        }
        if (rule20FeeAmount(refund)) {
            problems.add("REFUND_20");
        }
        if (rule21Priority(refund)) {
            problems.add("REFUND_21");
        }
        if (rule22Attempts(refund)) {
            problems.add("REFUND_22");
        }
        if (rule23Term(refund)) {
            problems.add("REFUND_23");
        }
        if (rule24RatePercent(refund)) {
            problems.add("REFUND_24");
        }
        if (rule25Amount(refund)) {
            problems.add("REFUND_25");
        }
        if (rule26Score(refund)) {
            problems.add("REFUND_26");
        }
        if (rule27LimitAmount(refund)) {
            problems.add("REFUND_27");
        }
        if (rule28FeeAmount(refund)) {
            problems.add("REFUND_28");
        }
        if (rule29Priority(refund)) {
            problems.add("REFUND_29");
        }
        if (rule30Attempts(refund)) {
            problems.add("REFUND_30");
        }
        if (rule31Term(refund)) {
            problems.add("REFUND_31");
        }
        if (rule32RatePercent(refund)) {
            problems.add("REFUND_32");
        }
        if (rule33Amount(refund)) {
            problems.add("REFUND_33");
        }
        if (rule34Score(refund)) {
            problems.add("REFUND_34");
        }
        if (rule35LimitAmount(refund)) {
            problems.add("REFUND_35");
        }
        if (rule36FeeAmount(refund)) {
            problems.add("REFUND_36");
        }
        if (rule37Priority(refund)) {
            problems.add("REFUND_37");
        }
        if (rule38Attempts(refund)) {
            problems.add("REFUND_38");
        }
        if (rule39Term(refund)) {
            problems.add("REFUND_39");
        }
        if (rule40RatePercent(refund)) {
            problems.add("REFUND_40");
        }
        if (rule41Amount(refund)) {
            problems.add("REFUND_41");
        }
        if (rule42Score(refund)) {
            problems.add("REFUND_42");
        }
        if (rule43LimitAmount(refund)) {
            problems.add("REFUND_43");
        }
        if (rule44FeeAmount(refund)) {
            problems.add("REFUND_44");
        }
        if (rule45Priority(refund)) {
            problems.add("REFUND_45");
        }
        if (rule46Attempts(refund)) {
            problems.add("REFUND_46");
        }
        if (rule47Term(refund)) {
            problems.add("REFUND_47");
        }
        if (rule48RatePercent(refund)) {
            problems.add("REFUND_48");
        }
        if (rule49Amount(refund)) {
            problems.add("REFUND_49");
        }
        if (rule50Score(refund)) {
            problems.add("REFUND_50");
        }
        if (rule51LimitAmount(refund)) {
            problems.add("REFUND_51");
        }
        if (rule52FeeAmount(refund)) {
            problems.add("REFUND_52");
        }
        if (rule53Priority(refund)) {
            problems.add("REFUND_53");
        }
        if (rule54Attempts(refund)) {
            problems.add("REFUND_54");
        }
        if (rule55Term(refund)) {
            problems.add("REFUND_55");
        }
        if (rule56RatePercent(refund)) {
            problems.add("REFUND_56");
        }
        if (rule57Amount(refund)) {
            problems.add("REFUND_57");
        }
        if (rule58Score(refund)) {
            problems.add("REFUND_58");
        }
        if (rule59LimitAmount(refund)) {
            problems.add("REFUND_59");
        }
        if (rule60FeeAmount(refund)) {
            problems.add("REFUND_60");
        }
        if (rule61Priority(refund)) {
            problems.add("REFUND_61");
        }
        if (rule62Attempts(refund)) {
            problems.add("REFUND_62");
        }
        if (rule63Term(refund)) {
            problems.add("REFUND_63");
        }
        if (rule64RatePercent(refund)) {
            problems.add("REFUND_64");
        }
        if (rule65Amount(refund)) {
            problems.add("REFUND_65");
        }
        if (rule66Score(refund)) {
            problems.add("REFUND_66");
        }
        if (rule67LimitAmount(refund)) {
            problems.add("REFUND_67");
        }
        if (rule68FeeAmount(refund)) {
            problems.add("REFUND_68");
        }
        if (rule69Priority(refund)) {
            problems.add("REFUND_69");
        }
        if (rule70Attempts(refund)) {
            problems.add("REFUND_70");
        }
        if (rule71Term(refund)) {
            problems.add("REFUND_71");
        }
        if (rule72RatePercent(refund)) {
            problems.add("REFUND_72");
        }
        if (rule73Amount(refund)) {
            problems.add("REFUND_73");
        }
        if (rule74Score(refund)) {
            problems.add("REFUND_74");
        }
        if (rule75LimitAmount(refund)) {
            problems.add("REFUND_75");
        }
        if (rule76FeeAmount(refund)) {
            problems.add("REFUND_76");
        }
        if (rule77Priority(refund)) {
            problems.add("REFUND_77");
        }
        if (rule78Attempts(refund)) {
            problems.add("REFUND_78");
        }
        if (rule79Term(refund)) {
            problems.add("REFUND_79");
        }
        if (rule80RatePercent(refund)) {
            problems.add("REFUND_80");
        }
        if (rule81Amount(refund)) {
            problems.add("REFUND_81");
        }
        if (rule82Score(refund)) {
            problems.add("REFUND_82");
        }
        if (rule83LimitAmount(refund)) {
            problems.add("REFUND_83");
        }
        if (rule84FeeAmount(refund)) {
            problems.add("REFUND_84");
        }
        if (rule85Priority(refund)) {
            problems.add("REFUND_85");
        }
        if (rule86Attempts(refund)) {
            problems.add("REFUND_86");
        }
        if (rule87Term(refund)) {
            problems.add("REFUND_87");
        }
        if (rule88RatePercent(refund)) {
            problems.add("REFUND_88");
        }
        if (rule89Amount(refund)) {
            problems.add("REFUND_89");
        }
        if (rule90Score(refund)) {
            problems.add("REFUND_90");
        }
        if (rule91LimitAmount(refund)) {
            problems.add("REFUND_91");
        }
        if (rule92FeeAmount(refund)) {
            problems.add("REFUND_92");
        }
        if (rule93Priority(refund)) {
            problems.add("REFUND_93");
        }
        if (rule94Attempts(refund)) {
            problems.add("REFUND_94");
        }
        if (rule95Term(refund)) {
            problems.add("REFUND_95");
        }
        if (rule96RatePercent(refund)) {
            problems.add("REFUND_96");
        }
        if (rule97Amount(refund)) {
            problems.add("REFUND_97");
        }
        if (rule98Score(refund)) {
            problems.add("REFUND_98");
        }
        return problems;
    }

    /** REFUND_01: amount >= 10000. */
    boolean rule1Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REFUND_02: score >= 19. */
    boolean rule2Score(Refund refund) {
        return refund.getScore() >= 19;
    }

    /** REFUND_03: limitAmount < 25000. */
    boolean rule3LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REFUND_04: feeAmount < 25000. */
    boolean rule4FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REFUND_05: priority > 13. */
    boolean rule5Priority(Refund refund) {
        return refund.getPriority() > 13;
    }

    /** REFUND_06: attempts < 19. */
    boolean rule6Attempts(Refund refund) {
        return refund.getAttempts() < 19;
    }

    /** REFUND_07: term < 4. */
    boolean rule7Term(Refund refund) {
        return refund.getTerm() < 4;
    }

    /** REFUND_08: ratePercent > 24.36. */
    boolean rule8RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("24.36")) > 0;
    }

    /** REFUND_09: amount > 5000. */
    boolean rule9Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REFUND_10: score < 21. */
    boolean rule10Score(Refund refund) {
        return refund.getScore() < 21;
    }

    /** REFUND_11: limitAmount > 25000. */
    boolean rule11LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REFUND_12: feeAmount >= 1000. */
    boolean rule12FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REFUND_13: priority >= 15. */
    boolean rule13Priority(Refund refund) {
        return refund.getPriority() >= 15;
    }

    /** REFUND_14: attempts > 4. */
    boolean rule14Attempts(Refund refund) {
        return refund.getAttempts() > 4;
    }

    /** REFUND_15: term > 26. */
    boolean rule15Term(Refund refund) {
        return refund.getTerm() > 26;
    }

    /** REFUND_16: ratePercent > 26.86. */
    boolean rule16RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("26.86")) > 0;
    }

    /** REFUND_17: amount > 25000. */
    boolean rule17Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REFUND_18: score > 2. */
    boolean rule18Score(Refund refund) {
        return refund.getScore() > 2;
    }

    /** REFUND_19: limitAmount >= 500. */
    boolean rule19LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REFUND_20: feeAmount > 1000. */
    boolean rule20FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REFUND_21: priority >= 8. */
    boolean rule21Priority(Refund refund) {
        return refund.getPriority() >= 8;
    }

    /** REFUND_22: attempts >= 19. */
    boolean rule22Attempts(Refund refund) {
        return refund.getAttempts() >= 19;
    }

    /** REFUND_23: term < 5. */
    boolean rule23Term(Refund refund) {
        return refund.getTerm() < 5;
    }

    /** REFUND_24: ratePercent < 27.57. */
    boolean rule24RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("27.57")) < 0;
    }

    /** REFUND_25: amount < 1000. */
    boolean rule25Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REFUND_26: score < 17. */
    boolean rule26Score(Refund refund) {
        return refund.getScore() < 17;
    }

    /** REFUND_27: limitAmount > 250. */
    boolean rule27LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REFUND_28: feeAmount < 500. */
    boolean rule28FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REFUND_29: priority > 13. */
    boolean rule29Priority(Refund refund) {
        return refund.getPriority() > 13;
    }

    /** REFUND_30: attempts < 2. */
    boolean rule30Attempts(Refund refund) {
        return refund.getAttempts() < 2;
    }

    /** REFUND_31: term < 9. */
    boolean rule31Term(Refund refund) {
        return refund.getTerm() < 9;
    }

    /** REFUND_32: ratePercent >= 12.76. */
    boolean rule32RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("12.76")) >= 0;
    }

    /** REFUND_33: amount < 2500. */
    boolean rule33Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REFUND_34: score >= 31. */
    boolean rule34Score(Refund refund) {
        return refund.getScore() >= 31;
    }

    /** REFUND_35: limitAmount < 500. */
    boolean rule35LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REFUND_36: feeAmount >= 5000. */
    boolean rule36FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REFUND_37: priority < 14. */
    boolean rule37Priority(Refund refund) {
        return refund.getPriority() < 14;
    }

    /** REFUND_38: attempts > 4. */
    boolean rule38Attempts(Refund refund) {
        return refund.getAttempts() > 4;
    }

    /** REFUND_39: term >= 20. */
    boolean rule39Term(Refund refund) {
        return refund.getTerm() >= 20;
    }

    /** REFUND_40: ratePercent > 1.26. */
    boolean rule40RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("1.26")) > 0;
    }

    /** REFUND_41: amount >= 25000. */
    boolean rule41Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REFUND_42: score >= 18. */
    boolean rule42Score(Refund refund) {
        return refund.getScore() >= 18;
    }

    /** REFUND_43: limitAmount < 25000. */
    boolean rule43LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REFUND_44: feeAmount >= 2500. */
    boolean rule44FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REFUND_45: priority > 2. */
    boolean rule45Priority(Refund refund) {
        return refund.getPriority() > 2;
    }

    /** REFUND_46: attempts >= 12. */
    boolean rule46Attempts(Refund refund) {
        return refund.getAttempts() >= 12;
    }

    /** REFUND_47: term < 12. */
    boolean rule47Term(Refund refund) {
        return refund.getTerm() < 12;
    }

    /** REFUND_48: ratePercent > 15.96. */
    boolean rule48RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("15.96")) > 0;
    }

    /** REFUND_49: amount > 500. */
    boolean rule49Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REFUND_50: score < 32. */
    boolean rule50Score(Refund refund) {
        return refund.getScore() < 32;
    }

    /** REFUND_51: limitAmount > 250. */
    boolean rule51LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REFUND_52: feeAmount < 2500. */
    boolean rule52FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REFUND_53: priority >= 31. */
    boolean rule53Priority(Refund refund) {
        return refund.getPriority() >= 31;
    }

    /** REFUND_54: attempts >= 9. */
    boolean rule54Attempts(Refund refund) {
        return refund.getAttempts() >= 9;
    }

    /** REFUND_55: term >= 26. */
    boolean rule55Term(Refund refund) {
        return refund.getTerm() >= 26;
    }

    /** REFUND_56: ratePercent >= 8.38. */
    boolean rule56RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("8.38")) >= 0;
    }

    /** REFUND_57: amount >= 25000. */
    boolean rule57Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REFUND_58: score < 12. */
    boolean rule58Score(Refund refund) {
        return refund.getScore() < 12;
    }

    /** REFUND_59: limitAmount > 25000. */
    boolean rule59LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REFUND_60: feeAmount >= 250. */
    boolean rule60FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REFUND_61: priority >= 32. */
    boolean rule61Priority(Refund refund) {
        return refund.getPriority() >= 32;
    }

    /** REFUND_62: attempts < 34. */
    boolean rule62Attempts(Refund refund) {
        return refund.getAttempts() < 34;
    }

    /** REFUND_63: term >= 34. */
    boolean rule63Term(Refund refund) {
        return refund.getTerm() >= 34;
    }

    /** REFUND_64: ratePercent >= 20.35. */
    boolean rule64RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("20.35")) >= 0;
    }

    /** REFUND_65: amount > 1000. */
    boolean rule65Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REFUND_66: score < 18. */
    boolean rule66Score(Refund refund) {
        return refund.getScore() < 18;
    }

    /** REFUND_67: limitAmount > 250. */
    boolean rule67LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REFUND_68: feeAmount > 5000. */
    boolean rule68FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REFUND_69: priority < 10. */
    boolean rule69Priority(Refund refund) {
        return refund.getPriority() < 10;
    }

    /** REFUND_70: attempts > 12. */
    boolean rule70Attempts(Refund refund) {
        return refund.getAttempts() > 12;
    }

    /** REFUND_71: term > 7. */
    boolean rule71Term(Refund refund) {
        return refund.getTerm() > 7;
    }

    /** REFUND_72: ratePercent < 2.56. */
    boolean rule72RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("2.56")) < 0;
    }

    /** REFUND_73: amount >= 1000. */
    boolean rule73Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REFUND_74: score < 35. */
    boolean rule74Score(Refund refund) {
        return refund.getScore() < 35;
    }

    /** REFUND_75: limitAmount < 250. */
    boolean rule75LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REFUND_76: feeAmount >= 500. */
    boolean rule76FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REFUND_77: priority > 27. */
    boolean rule77Priority(Refund refund) {
        return refund.getPriority() > 27;
    }

    /** REFUND_78: attempts < 23. */
    boolean rule78Attempts(Refund refund) {
        return refund.getAttempts() < 23;
    }

    /** REFUND_79: term > 23. */
    boolean rule79Term(Refund refund) {
        return refund.getTerm() > 23;
    }

    /** REFUND_80: ratePercent >= 29.3. */
    boolean rule80RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("29.3")) >= 0;
    }

    /** REFUND_81: amount >= 2500. */
    boolean rule81Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REFUND_82: score < 27. */
    boolean rule82Score(Refund refund) {
        return refund.getScore() < 27;
    }

    /** REFUND_83: limitAmount < 2500. */
    boolean rule83LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REFUND_84: feeAmount > 250. */
    boolean rule84FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REFUND_85: priority > 26. */
    boolean rule85Priority(Refund refund) {
        return refund.getPriority() > 26;
    }

    /** REFUND_86: attempts > 13. */
    boolean rule86Attempts(Refund refund) {
        return refund.getAttempts() > 13;
    }

    /** REFUND_87: term < 25. */
    boolean rule87Term(Refund refund) {
        return refund.getTerm() < 25;
    }

    /** REFUND_88: ratePercent < 9.88. */
    boolean rule88RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("9.88")) < 0;
    }

    /** REFUND_89: amount >= 2500. */
    boolean rule89Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REFUND_90: score > 11. */
    boolean rule90Score(Refund refund) {
        return refund.getScore() > 11;
    }

    /** REFUND_91: limitAmount > 1000. */
    boolean rule91LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REFUND_92: feeAmount >= 500. */
    boolean rule92FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REFUND_93: priority >= 13. */
    boolean rule93Priority(Refund refund) {
        return refund.getPriority() >= 13;
    }

    /** REFUND_94: attempts > 32. */
    boolean rule94Attempts(Refund refund) {
        return refund.getAttempts() > 32;
    }

    /** REFUND_95: term > 38. */
    boolean rule95Term(Refund refund) {
        return refund.getTerm() > 38;
    }

    /** REFUND_96: ratePercent > 29.85. */
    boolean rule96RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("29.85")) > 0;
    }

    /** REFUND_97: amount < 500. */
    boolean rule97Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REFUND_98: score >= 16. */
    boolean rule98Score(Refund refund) {
        return refund.getScore() >= 16;
    }
}

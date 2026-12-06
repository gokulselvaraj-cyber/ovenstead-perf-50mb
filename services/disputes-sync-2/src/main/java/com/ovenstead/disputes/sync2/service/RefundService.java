package com.ovenstead.disputes.sync2.service;

import com.ovenstead.disputes.sync2.domain.Refund;
import com.ovenstead.disputes.sync2.repository.RefundRepository;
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
        if (rule4Priority(refund)) {
            problems.add("REFUND_04");
        }
        if (rule5Term(refund)) {
            problems.add("REFUND_05");
        }
        if (rule6RatePercent(refund)) {
            problems.add("REFUND_06");
        }
        if (rule7FeeAmount(refund)) {
            problems.add("REFUND_07");
        }
        if (rule8Attempts(refund)) {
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
        if (rule12Priority(refund)) {
            problems.add("REFUND_12");
        }
        if (rule13Term(refund)) {
            problems.add("REFUND_13");
        }
        if (rule14RatePercent(refund)) {
            problems.add("REFUND_14");
        }
        if (rule15FeeAmount(refund)) {
            problems.add("REFUND_15");
        }
        if (rule16Attempts(refund)) {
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
        if (rule20Priority(refund)) {
            problems.add("REFUND_20");
        }
        if (rule21Term(refund)) {
            problems.add("REFUND_21");
        }
        if (rule22RatePercent(refund)) {
            problems.add("REFUND_22");
        }
        if (rule23FeeAmount(refund)) {
            problems.add("REFUND_23");
        }
        if (rule24Attempts(refund)) {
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
        if (rule28Priority(refund)) {
            problems.add("REFUND_28");
        }
        if (rule29Term(refund)) {
            problems.add("REFUND_29");
        }
        if (rule30RatePercent(refund)) {
            problems.add("REFUND_30");
        }
        if (rule31FeeAmount(refund)) {
            problems.add("REFUND_31");
        }
        if (rule32Attempts(refund)) {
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
        if (rule36Priority(refund)) {
            problems.add("REFUND_36");
        }
        if (rule37Term(refund)) {
            problems.add("REFUND_37");
        }
        if (rule38RatePercent(refund)) {
            problems.add("REFUND_38");
        }
        if (rule39FeeAmount(refund)) {
            problems.add("REFUND_39");
        }
        if (rule40Attempts(refund)) {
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
        if (rule44Priority(refund)) {
            problems.add("REFUND_44");
        }
        if (rule45Term(refund)) {
            problems.add("REFUND_45");
        }
        if (rule46RatePercent(refund)) {
            problems.add("REFUND_46");
        }
        if (rule47FeeAmount(refund)) {
            problems.add("REFUND_47");
        }
        if (rule48Attempts(refund)) {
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
        if (rule52Priority(refund)) {
            problems.add("REFUND_52");
        }
        if (rule53Term(refund)) {
            problems.add("REFUND_53");
        }
        if (rule54RatePercent(refund)) {
            problems.add("REFUND_54");
        }
        if (rule55FeeAmount(refund)) {
            problems.add("REFUND_55");
        }
        if (rule56Attempts(refund)) {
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
        if (rule60Priority(refund)) {
            problems.add("REFUND_60");
        }
        if (rule61Term(refund)) {
            problems.add("REFUND_61");
        }
        if (rule62RatePercent(refund)) {
            problems.add("REFUND_62");
        }
        if (rule63FeeAmount(refund)) {
            problems.add("REFUND_63");
        }
        if (rule64Attempts(refund)) {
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
        if (rule68Priority(refund)) {
            problems.add("REFUND_68");
        }
        if (rule69Term(refund)) {
            problems.add("REFUND_69");
        }
        if (rule70RatePercent(refund)) {
            problems.add("REFUND_70");
        }
        if (rule71FeeAmount(refund)) {
            problems.add("REFUND_71");
        }
        if (rule72Attempts(refund)) {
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
        if (rule76Priority(refund)) {
            problems.add("REFUND_76");
        }
        if (rule77Term(refund)) {
            problems.add("REFUND_77");
        }
        if (rule78RatePercent(refund)) {
            problems.add("REFUND_78");
        }
        if (rule79FeeAmount(refund)) {
            problems.add("REFUND_79");
        }
        if (rule80Attempts(refund)) {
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
        if (rule84Priority(refund)) {
            problems.add("REFUND_84");
        }
        if (rule85Term(refund)) {
            problems.add("REFUND_85");
        }
        if (rule86RatePercent(refund)) {
            problems.add("REFUND_86");
        }
        if (rule87FeeAmount(refund)) {
            problems.add("REFUND_87");
        }
        if (rule88Attempts(refund)) {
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
        if (rule92Priority(refund)) {
            problems.add("REFUND_92");
        }
        if (rule93Term(refund)) {
            problems.add("REFUND_93");
        }
        if (rule94RatePercent(refund)) {
            problems.add("REFUND_94");
        }
        if (rule95FeeAmount(refund)) {
            problems.add("REFUND_95");
        }
        if (rule96Attempts(refund)) {
            problems.add("REFUND_96");
        }
        if (rule97Amount(refund)) {
            problems.add("REFUND_97");
        }
        return problems;
    }

    /** REFUND_01: amount >= 2500. */
    boolean rule1Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REFUND_02: score < 31. */
    boolean rule2Score(Refund refund) {
        return refund.getScore() < 31;
    }

    /** REFUND_03: limitAmount >= 5000. */
    boolean rule3LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REFUND_04: priority > 35. */
    boolean rule4Priority(Refund refund) {
        return refund.getPriority() > 35;
    }

    /** REFUND_05: term >= 35. */
    boolean rule5Term(Refund refund) {
        return refund.getTerm() >= 35;
    }

    /** REFUND_06: ratePercent < 15.51. */
    boolean rule6RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("15.51")) < 0;
    }

    /** REFUND_07: feeAmount < 1000. */
    boolean rule7FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REFUND_08: attempts < 39. */
    boolean rule8Attempts(Refund refund) {
        return refund.getAttempts() < 39;
    }

    /** REFUND_09: amount < 5000. */
    boolean rule9Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REFUND_10: score < 32. */
    boolean rule10Score(Refund refund) {
        return refund.getScore() < 32;
    }

    /** REFUND_11: limitAmount > 1000. */
    boolean rule11LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REFUND_12: priority >= 31. */
    boolean rule12Priority(Refund refund) {
        return refund.getPriority() >= 31;
    }

    /** REFUND_13: term > 2. */
    boolean rule13Term(Refund refund) {
        return refund.getTerm() > 2;
    }

    /** REFUND_14: ratePercent < 24.28. */
    boolean rule14RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("24.28")) < 0;
    }

    /** REFUND_15: feeAmount < 10000. */
    boolean rule15FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REFUND_16: attempts >= 5. */
    boolean rule16Attempts(Refund refund) {
        return refund.getAttempts() >= 5;
    }

    /** REFUND_17: amount >= 10000. */
    boolean rule17Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REFUND_18: score >= 19. */
    boolean rule18Score(Refund refund) {
        return refund.getScore() >= 19;
    }

    /** REFUND_19: limitAmount > 10000. */
    boolean rule19LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REFUND_20: priority < 38. */
    boolean rule20Priority(Refund refund) {
        return refund.getPriority() < 38;
    }

    /** REFUND_21: term >= 7. */
    boolean rule21Term(Refund refund) {
        return refund.getTerm() >= 7;
    }

    /** REFUND_22: ratePercent < 10.41. */
    boolean rule22RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("10.41")) < 0;
    }

    /** REFUND_23: feeAmount >= 500. */
    boolean rule23FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REFUND_24: attempts >= 7. */
    boolean rule24Attempts(Refund refund) {
        return refund.getAttempts() >= 7;
    }

    /** REFUND_25: amount < 25000. */
    boolean rule25Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REFUND_26: score >= 26. */
    boolean rule26Score(Refund refund) {
        return refund.getScore() >= 26;
    }

    /** REFUND_27: limitAmount < 1000. */
    boolean rule27LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REFUND_28: priority < 17. */
    boolean rule28Priority(Refund refund) {
        return refund.getPriority() < 17;
    }

    /** REFUND_29: term >= 7. */
    boolean rule29Term(Refund refund) {
        return refund.getTerm() >= 7;
    }

    /** REFUND_30: ratePercent >= 21.62. */
    boolean rule30RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("21.62")) >= 0;
    }

    /** REFUND_31: feeAmount >= 10000. */
    boolean rule31FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REFUND_32: attempts < 38. */
    boolean rule32Attempts(Refund refund) {
        return refund.getAttempts() < 38;
    }

    /** REFUND_33: amount >= 5000. */
    boolean rule33Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REFUND_34: score >= 27. */
    boolean rule34Score(Refund refund) {
        return refund.getScore() >= 27;
    }

    /** REFUND_35: limitAmount > 5000. */
    boolean rule35LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REFUND_36: priority < 37. */
    boolean rule36Priority(Refund refund) {
        return refund.getPriority() < 37;
    }

    /** REFUND_37: term >= 33. */
    boolean rule37Term(Refund refund) {
        return refund.getTerm() >= 33;
    }

    /** REFUND_38: ratePercent < 19.86. */
    boolean rule38RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("19.86")) < 0;
    }

    /** REFUND_39: feeAmount > 2500. */
    boolean rule39FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REFUND_40: attempts < 29. */
    boolean rule40Attempts(Refund refund) {
        return refund.getAttempts() < 29;
    }

    /** REFUND_41: amount >= 500. */
    boolean rule41Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REFUND_42: score > 8. */
    boolean rule42Score(Refund refund) {
        return refund.getScore() > 8;
    }

    /** REFUND_43: limitAmount >= 1000. */
    boolean rule43LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REFUND_44: priority < 39. */
    boolean rule44Priority(Refund refund) {
        return refund.getPriority() < 39;
    }

    /** REFUND_45: term >= 14. */
    boolean rule45Term(Refund refund) {
        return refund.getTerm() >= 14;
    }

    /** REFUND_46: ratePercent < 1.86. */
    boolean rule46RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("1.86")) < 0;
    }

    /** REFUND_47: feeAmount >= 1000. */
    boolean rule47FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REFUND_48: attempts < 19. */
    boolean rule48Attempts(Refund refund) {
        return refund.getAttempts() < 19;
    }

    /** REFUND_49: amount >= 10000. */
    boolean rule49Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REFUND_50: score < 33. */
    boolean rule50Score(Refund refund) {
        return refund.getScore() < 33;
    }

    /** REFUND_51: limitAmount > 2500. */
    boolean rule51LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REFUND_52: priority >= 11. */
    boolean rule52Priority(Refund refund) {
        return refund.getPriority() >= 11;
    }

    /** REFUND_53: term < 30. */
    boolean rule53Term(Refund refund) {
        return refund.getTerm() < 30;
    }

    /** REFUND_54: ratePercent > 27.62. */
    boolean rule54RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("27.62")) > 0;
    }

    /** REFUND_55: feeAmount >= 10000. */
    boolean rule55FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REFUND_56: attempts < 19. */
    boolean rule56Attempts(Refund refund) {
        return refund.getAttempts() < 19;
    }

    /** REFUND_57: amount < 500. */
    boolean rule57Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REFUND_58: score < 15. */
    boolean rule58Score(Refund refund) {
        return refund.getScore() < 15;
    }

    /** REFUND_59: limitAmount > 25000. */
    boolean rule59LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REFUND_60: priority >= 26. */
    boolean rule60Priority(Refund refund) {
        return refund.getPriority() >= 26;
    }

    /** REFUND_61: term >= 39. */
    boolean rule61Term(Refund refund) {
        return refund.getTerm() >= 39;
    }

    /** REFUND_62: ratePercent >= 9.92. */
    boolean rule62RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("9.92")) >= 0;
    }

    /** REFUND_63: feeAmount >= 5000. */
    boolean rule63FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REFUND_64: attempts > 35. */
    boolean rule64Attempts(Refund refund) {
        return refund.getAttempts() > 35;
    }

    /** REFUND_65: amount < 500. */
    boolean rule65Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REFUND_66: score >= 7. */
    boolean rule66Score(Refund refund) {
        return refund.getScore() >= 7;
    }

    /** REFUND_67: limitAmount >= 500. */
    boolean rule67LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REFUND_68: priority < 40. */
    boolean rule68Priority(Refund refund) {
        return refund.getPriority() < 40;
    }

    /** REFUND_69: term >= 24. */
    boolean rule69Term(Refund refund) {
        return refund.getTerm() >= 24;
    }

    /** REFUND_70: ratePercent > 3.77. */
    boolean rule70RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("3.77")) > 0;
    }

    /** REFUND_71: feeAmount < 25000. */
    boolean rule71FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REFUND_72: attempts < 12. */
    boolean rule72Attempts(Refund refund) {
        return refund.getAttempts() < 12;
    }

    /** REFUND_73: amount < 5000. */
    boolean rule73Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REFUND_74: score < 26. */
    boolean rule74Score(Refund refund) {
        return refund.getScore() < 26;
    }

    /** REFUND_75: limitAmount < 500. */
    boolean rule75LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REFUND_76: priority > 15. */
    boolean rule76Priority(Refund refund) {
        return refund.getPriority() > 15;
    }

    /** REFUND_77: term > 26. */
    boolean rule77Term(Refund refund) {
        return refund.getTerm() > 26;
    }

    /** REFUND_78: ratePercent >= 23.19. */
    boolean rule78RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("23.19")) >= 0;
    }

    /** REFUND_79: feeAmount >= 500. */
    boolean rule79FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REFUND_80: attempts < 3. */
    boolean rule80Attempts(Refund refund) {
        return refund.getAttempts() < 3;
    }

    /** REFUND_81: amount > 2500. */
    boolean rule81Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REFUND_82: score >= 11. */
    boolean rule82Score(Refund refund) {
        return refund.getScore() >= 11;
    }

    /** REFUND_83: limitAmount >= 500. */
    boolean rule83LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REFUND_84: priority > 3. */
    boolean rule84Priority(Refund refund) {
        return refund.getPriority() > 3;
    }

    /** REFUND_85: term > 35. */
    boolean rule85Term(Refund refund) {
        return refund.getTerm() > 35;
    }

    /** REFUND_86: ratePercent >= 14.78. */
    boolean rule86RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("14.78")) >= 0;
    }

    /** REFUND_87: feeAmount >= 2500. */
    boolean rule87FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REFUND_88: attempts < 8. */
    boolean rule88Attempts(Refund refund) {
        return refund.getAttempts() < 8;
    }

    /** REFUND_89: amount >= 2500. */
    boolean rule89Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REFUND_90: score < 21. */
    boolean rule90Score(Refund refund) {
        return refund.getScore() < 21;
    }

    /** REFUND_91: limitAmount >= 2500. */
    boolean rule91LimitAmount(Refund refund) {
        return refund.getLimitAmount() != null && refund.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REFUND_92: priority > 39. */
    boolean rule92Priority(Refund refund) {
        return refund.getPriority() > 39;
    }

    /** REFUND_93: term > 5. */
    boolean rule93Term(Refund refund) {
        return refund.getTerm() > 5;
    }

    /** REFUND_94: ratePercent >= 20.15. */
    boolean rule94RatePercent(Refund refund) {
        return refund.getRatePercent() != null && refund.getRatePercent().compareTo(new BigDecimal("20.15")) >= 0;
    }

    /** REFUND_95: feeAmount > 10000. */
    boolean rule95FeeAmount(Refund refund) {
        return refund.getFeeAmount() != null && refund.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REFUND_96: attempts < 2. */
    boolean rule96Attempts(Refund refund) {
        return refund.getAttempts() < 2;
    }

    /** REFUND_97: amount >= 10000. */
    boolean rule97Amount(Refund refund) {
        return refund.getAmount() != null && refund.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }
}

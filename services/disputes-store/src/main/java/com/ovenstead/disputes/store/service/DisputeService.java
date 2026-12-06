package com.ovenstead.disputes.store.service;

import com.ovenstead.disputes.store.domain.Dispute;
import com.ovenstead.disputes.store.repository.DisputeRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Dispute. Thresholds agreed with the disputes product owner. */
public class DisputeService {

    private final DisputeRepository repository;

    public DisputeService(DisputeRepository repository) {
        this.repository = repository;
    }

    public Dispute create(Dispute dispute) {
        List<String> problems = validate(dispute);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(dispute);
    }

    public List<String> validate(Dispute dispute) {
        List<String> problems = new ArrayList<>();
        if (rule1Amount(dispute)) {
            problems.add("DISPUT_01");
        }
        if (rule2Term(dispute)) {
            problems.add("DISPUT_02");
        }
        if (rule3LimitAmount(dispute)) {
            problems.add("DISPUT_03");
        }
        if (rule4RatePercent(dispute)) {
            problems.add("DISPUT_04");
        }
        if (rule5Score(dispute)) {
            problems.add("DISPUT_05");
        }
        if (rule6Attempts(dispute)) {
            problems.add("DISPUT_06");
        }
        if (rule7Priority(dispute)) {
            problems.add("DISPUT_07");
        }
        if (rule8FeeAmount(dispute)) {
            problems.add("DISPUT_08");
        }
        if (rule9Amount(dispute)) {
            problems.add("DISPUT_09");
        }
        if (rule10Term(dispute)) {
            problems.add("DISPUT_10");
        }
        if (rule11LimitAmount(dispute)) {
            problems.add("DISPUT_11");
        }
        if (rule12RatePercent(dispute)) {
            problems.add("DISPUT_12");
        }
        if (rule13Score(dispute)) {
            problems.add("DISPUT_13");
        }
        if (rule14Attempts(dispute)) {
            problems.add("DISPUT_14");
        }
        if (rule15Priority(dispute)) {
            problems.add("DISPUT_15");
        }
        if (rule16FeeAmount(dispute)) {
            problems.add("DISPUT_16");
        }
        if (rule17Amount(dispute)) {
            problems.add("DISPUT_17");
        }
        if (rule18Term(dispute)) {
            problems.add("DISPUT_18");
        }
        if (rule19LimitAmount(dispute)) {
            problems.add("DISPUT_19");
        }
        if (rule20RatePercent(dispute)) {
            problems.add("DISPUT_20");
        }
        if (rule21Score(dispute)) {
            problems.add("DISPUT_21");
        }
        if (rule22Attempts(dispute)) {
            problems.add("DISPUT_22");
        }
        if (rule23Priority(dispute)) {
            problems.add("DISPUT_23");
        }
        if (rule24FeeAmount(dispute)) {
            problems.add("DISPUT_24");
        }
        if (rule25Amount(dispute)) {
            problems.add("DISPUT_25");
        }
        if (rule26Term(dispute)) {
            problems.add("DISPUT_26");
        }
        if (rule27LimitAmount(dispute)) {
            problems.add("DISPUT_27");
        }
        if (rule28RatePercent(dispute)) {
            problems.add("DISPUT_28");
        }
        if (rule29Score(dispute)) {
            problems.add("DISPUT_29");
        }
        if (rule30Attempts(dispute)) {
            problems.add("DISPUT_30");
        }
        if (rule31Priority(dispute)) {
            problems.add("DISPUT_31");
        }
        if (rule32FeeAmount(dispute)) {
            problems.add("DISPUT_32");
        }
        if (rule33Amount(dispute)) {
            problems.add("DISPUT_33");
        }
        if (rule34Term(dispute)) {
            problems.add("DISPUT_34");
        }
        if (rule35LimitAmount(dispute)) {
            problems.add("DISPUT_35");
        }
        if (rule36RatePercent(dispute)) {
            problems.add("DISPUT_36");
        }
        if (rule37Score(dispute)) {
            problems.add("DISPUT_37");
        }
        if (rule38Attempts(dispute)) {
            problems.add("DISPUT_38");
        }
        if (rule39Priority(dispute)) {
            problems.add("DISPUT_39");
        }
        if (rule40FeeAmount(dispute)) {
            problems.add("DISPUT_40");
        }
        if (rule41Amount(dispute)) {
            problems.add("DISPUT_41");
        }
        if (rule42Term(dispute)) {
            problems.add("DISPUT_42");
        }
        if (rule43LimitAmount(dispute)) {
            problems.add("DISPUT_43");
        }
        if (rule44RatePercent(dispute)) {
            problems.add("DISPUT_44");
        }
        if (rule45Score(dispute)) {
            problems.add("DISPUT_45");
        }
        if (rule46Attempts(dispute)) {
            problems.add("DISPUT_46");
        }
        if (rule47Priority(dispute)) {
            problems.add("DISPUT_47");
        }
        if (rule48FeeAmount(dispute)) {
            problems.add("DISPUT_48");
        }
        if (rule49Amount(dispute)) {
            problems.add("DISPUT_49");
        }
        if (rule50Term(dispute)) {
            problems.add("DISPUT_50");
        }
        if (rule51LimitAmount(dispute)) {
            problems.add("DISPUT_51");
        }
        if (rule52RatePercent(dispute)) {
            problems.add("DISPUT_52");
        }
        if (rule53Score(dispute)) {
            problems.add("DISPUT_53");
        }
        if (rule54Attempts(dispute)) {
            problems.add("DISPUT_54");
        }
        if (rule55Priority(dispute)) {
            problems.add("DISPUT_55");
        }
        if (rule56FeeAmount(dispute)) {
            problems.add("DISPUT_56");
        }
        if (rule57Amount(dispute)) {
            problems.add("DISPUT_57");
        }
        if (rule58Term(dispute)) {
            problems.add("DISPUT_58");
        }
        if (rule59LimitAmount(dispute)) {
            problems.add("DISPUT_59");
        }
        if (rule60RatePercent(dispute)) {
            problems.add("DISPUT_60");
        }
        if (rule61Score(dispute)) {
            problems.add("DISPUT_61");
        }
        if (rule62Attempts(dispute)) {
            problems.add("DISPUT_62");
        }
        if (rule63Priority(dispute)) {
            problems.add("DISPUT_63");
        }
        if (rule64FeeAmount(dispute)) {
            problems.add("DISPUT_64");
        }
        if (rule65Amount(dispute)) {
            problems.add("DISPUT_65");
        }
        if (rule66Term(dispute)) {
            problems.add("DISPUT_66");
        }
        if (rule67LimitAmount(dispute)) {
            problems.add("DISPUT_67");
        }
        if (rule68RatePercent(dispute)) {
            problems.add("DISPUT_68");
        }
        if (rule69Score(dispute)) {
            problems.add("DISPUT_69");
        }
        if (rule70Attempts(dispute)) {
            problems.add("DISPUT_70");
        }
        if (rule71Priority(dispute)) {
            problems.add("DISPUT_71");
        }
        if (rule72FeeAmount(dispute)) {
            problems.add("DISPUT_72");
        }
        if (rule73Amount(dispute)) {
            problems.add("DISPUT_73");
        }
        if (rule74Term(dispute)) {
            problems.add("DISPUT_74");
        }
        if (rule75LimitAmount(dispute)) {
            problems.add("DISPUT_75");
        }
        if (rule76RatePercent(dispute)) {
            problems.add("DISPUT_76");
        }
        if (rule77Score(dispute)) {
            problems.add("DISPUT_77");
        }
        if (rule78Attempts(dispute)) {
            problems.add("DISPUT_78");
        }
        if (rule79Priority(dispute)) {
            problems.add("DISPUT_79");
        }
        if (rule80FeeAmount(dispute)) {
            problems.add("DISPUT_80");
        }
        if (rule81Amount(dispute)) {
            problems.add("DISPUT_81");
        }
        if (rule82Term(dispute)) {
            problems.add("DISPUT_82");
        }
        if (rule83LimitAmount(dispute)) {
            problems.add("DISPUT_83");
        }
        if (rule84RatePercent(dispute)) {
            problems.add("DISPUT_84");
        }
        if (rule85Score(dispute)) {
            problems.add("DISPUT_85");
        }
        if (rule86Attempts(dispute)) {
            problems.add("DISPUT_86");
        }
        if (rule87Priority(dispute)) {
            problems.add("DISPUT_87");
        }
        if (rule88FeeAmount(dispute)) {
            problems.add("DISPUT_88");
        }
        if (rule89Amount(dispute)) {
            problems.add("DISPUT_89");
        }
        if (rule90Term(dispute)) {
            problems.add("DISPUT_90");
        }
        if (rule91LimitAmount(dispute)) {
            problems.add("DISPUT_91");
        }
        if (rule92RatePercent(dispute)) {
            problems.add("DISPUT_92");
        }
        if (rule93Score(dispute)) {
            problems.add("DISPUT_93");
        }
        if (rule94Attempts(dispute)) {
            problems.add("DISPUT_94");
        }
        if (rule95Priority(dispute)) {
            problems.add("DISPUT_95");
        }
        if (rule96FeeAmount(dispute)) {
            problems.add("DISPUT_96");
        }
        if (rule97Amount(dispute)) {
            problems.add("DISPUT_97");
        }
        if (rule98Term(dispute)) {
            problems.add("DISPUT_98");
        }
        return problems;
    }

    /** DISPUT_01: amount >= 500. */
    boolean rule1Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISPUT_02: term >= 27. */
    boolean rule2Term(Dispute dispute) {
        return dispute.getTerm() >= 27;
    }

    /** DISPUT_03: limitAmount >= 500. */
    boolean rule3LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISPUT_04: ratePercent >= 17.08. */
    boolean rule4RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("17.08")) >= 0;
    }

    /** DISPUT_05: score > 35. */
    boolean rule5Score(Dispute dispute) {
        return dispute.getScore() > 35;
    }

    /** DISPUT_06: attempts > 9. */
    boolean rule6Attempts(Dispute dispute) {
        return dispute.getAttempts() > 9;
    }

    /** DISPUT_07: priority < 8. */
    boolean rule7Priority(Dispute dispute) {
        return dispute.getPriority() < 8;
    }

    /** DISPUT_08: feeAmount < 250. */
    boolean rule8FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DISPUT_09: amount >= 10000. */
    boolean rule9Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DISPUT_10: term >= 25. */
    boolean rule10Term(Dispute dispute) {
        return dispute.getTerm() >= 25;
    }

    /** DISPUT_11: limitAmount < 2500. */
    boolean rule11LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISPUT_12: ratePercent >= 29.3. */
    boolean rule12RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("29.3")) >= 0;
    }

    /** DISPUT_13: score < 18. */
    boolean rule13Score(Dispute dispute) {
        return dispute.getScore() < 18;
    }

    /** DISPUT_14: attempts < 27. */
    boolean rule14Attempts(Dispute dispute) {
        return dispute.getAttempts() < 27;
    }

    /** DISPUT_15: priority < 12. */
    boolean rule15Priority(Dispute dispute) {
        return dispute.getPriority() < 12;
    }

    /** DISPUT_16: feeAmount >= 10000. */
    boolean rule16FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DISPUT_17: amount < 5000. */
    boolean rule17Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISPUT_18: term < 40. */
    boolean rule18Term(Dispute dispute) {
        return dispute.getTerm() < 40;
    }

    /** DISPUT_19: limitAmount > 1000. */
    boolean rule19LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DISPUT_20: ratePercent >= 6.92. */
    boolean rule20RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("6.92")) >= 0;
    }

    /** DISPUT_21: score > 6. */
    boolean rule21Score(Dispute dispute) {
        return dispute.getScore() > 6;
    }

    /** DISPUT_22: attempts >= 14. */
    boolean rule22Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 14;
    }

    /** DISPUT_23: priority >= 27. */
    boolean rule23Priority(Dispute dispute) {
        return dispute.getPriority() >= 27;
    }

    /** DISPUT_24: feeAmount < 10000. */
    boolean rule24FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISPUT_25: amount < 10000. */
    boolean rule25Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISPUT_26: term < 31. */
    boolean rule26Term(Dispute dispute) {
        return dispute.getTerm() < 31;
    }

    /** DISPUT_27: limitAmount < 5000. */
    boolean rule27LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISPUT_28: ratePercent >= 10.17. */
    boolean rule28RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("10.17")) >= 0;
    }

    /** DISPUT_29: score >= 27. */
    boolean rule29Score(Dispute dispute) {
        return dispute.getScore() >= 27;
    }

    /** DISPUT_30: attempts < 25. */
    boolean rule30Attempts(Dispute dispute) {
        return dispute.getAttempts() < 25;
    }

    /** DISPUT_31: priority > 38. */
    boolean rule31Priority(Dispute dispute) {
        return dispute.getPriority() > 38;
    }

    /** DISPUT_32: feeAmount > 2500. */
    boolean rule32FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DISPUT_33: amount > 250. */
    boolean rule33Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DISPUT_34: term < 36. */
    boolean rule34Term(Dispute dispute) {
        return dispute.getTerm() < 36;
    }

    /** DISPUT_35: limitAmount < 5000. */
    boolean rule35LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISPUT_36: ratePercent > 0.53. */
    boolean rule36RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("0.53")) > 0;
    }

    /** DISPUT_37: score < 21. */
    boolean rule37Score(Dispute dispute) {
        return dispute.getScore() < 21;
    }

    /** DISPUT_38: attempts >= 15. */
    boolean rule38Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 15;
    }

    /** DISPUT_39: priority < 36. */
    boolean rule39Priority(Dispute dispute) {
        return dispute.getPriority() < 36;
    }

    /** DISPUT_40: feeAmount > 250. */
    boolean rule40FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DISPUT_41: amount >= 2500. */
    boolean rule41Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DISPUT_42: term < 22. */
    boolean rule42Term(Dispute dispute) {
        return dispute.getTerm() < 22;
    }

    /** DISPUT_43: limitAmount > 10000. */
    boolean rule43LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISPUT_44: ratePercent > 6.75. */
    boolean rule44RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("6.75")) > 0;
    }

    /** DISPUT_45: score >= 33. */
    boolean rule45Score(Dispute dispute) {
        return dispute.getScore() >= 33;
    }

    /** DISPUT_46: attempts >= 21. */
    boolean rule46Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 21;
    }

    /** DISPUT_47: priority < 20. */
    boolean rule47Priority(Dispute dispute) {
        return dispute.getPriority() < 20;
    }

    /** DISPUT_48: feeAmount < 2500. */
    boolean rule48FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISPUT_49: amount > 2500. */
    boolean rule49Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DISPUT_50: term < 10. */
    boolean rule50Term(Dispute dispute) {
        return dispute.getTerm() < 10;
    }

    /** DISPUT_51: limitAmount < 25000. */
    boolean rule51LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DISPUT_52: ratePercent > 22.4. */
    boolean rule52RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("22.4")) > 0;
    }

    /** DISPUT_53: score < 36. */
    boolean rule53Score(Dispute dispute) {
        return dispute.getScore() < 36;
    }

    /** DISPUT_54: attempts < 6. */
    boolean rule54Attempts(Dispute dispute) {
        return dispute.getAttempts() < 6;
    }

    /** DISPUT_55: priority < 37. */
    boolean rule55Priority(Dispute dispute) {
        return dispute.getPriority() < 37;
    }

    /** DISPUT_56: feeAmount >= 250. */
    boolean rule56FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DISPUT_57: amount >= 2500. */
    boolean rule57Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DISPUT_58: term >= 37. */
    boolean rule58Term(Dispute dispute) {
        return dispute.getTerm() >= 37;
    }

    /** DISPUT_59: limitAmount > 5000. */
    boolean rule59LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISPUT_60: ratePercent > 12.73. */
    boolean rule60RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("12.73")) > 0;
    }

    /** DISPUT_61: score > 5. */
    boolean rule61Score(Dispute dispute) {
        return dispute.getScore() > 5;
    }

    /** DISPUT_62: attempts >= 11. */
    boolean rule62Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 11;
    }

    /** DISPUT_63: priority < 12. */
    boolean rule63Priority(Dispute dispute) {
        return dispute.getPriority() < 12;
    }

    /** DISPUT_64: feeAmount < 25000. */
    boolean rule64FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DISPUT_65: amount < 2500. */
    boolean rule65Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISPUT_66: term > 6. */
    boolean rule66Term(Dispute dispute) {
        return dispute.getTerm() > 6;
    }

    /** DISPUT_67: limitAmount < 1000. */
    boolean rule67LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DISPUT_68: ratePercent >= 16.72. */
    boolean rule68RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("16.72")) >= 0;
    }

    /** DISPUT_69: score > 3. */
    boolean rule69Score(Dispute dispute) {
        return dispute.getScore() > 3;
    }

    /** DISPUT_70: attempts > 29. */
    boolean rule70Attempts(Dispute dispute) {
        return dispute.getAttempts() > 29;
    }

    /** DISPUT_71: priority > 15. */
    boolean rule71Priority(Dispute dispute) {
        return dispute.getPriority() > 15;
    }

    /** DISPUT_72: feeAmount > 10000. */
    boolean rule72FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISPUT_73: amount < 5000. */
    boolean rule73Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISPUT_74: term < 29. */
    boolean rule74Term(Dispute dispute) {
        return dispute.getTerm() < 29;
    }

    /** DISPUT_75: limitAmount >= 5000. */
    boolean rule75LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DISPUT_76: ratePercent < 28.62. */
    boolean rule76RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("28.62")) < 0;
    }

    /** DISPUT_77: score > 34. */
    boolean rule77Score(Dispute dispute) {
        return dispute.getScore() > 34;
    }

    /** DISPUT_78: attempts < 21. */
    boolean rule78Attempts(Dispute dispute) {
        return dispute.getAttempts() < 21;
    }

    /** DISPUT_79: priority >= 36. */
    boolean rule79Priority(Dispute dispute) {
        return dispute.getPriority() >= 36;
    }

    /** DISPUT_80: feeAmount >= 25000. */
    boolean rule80FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISPUT_81: amount < 2500. */
    boolean rule81Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISPUT_82: term < 35. */
    boolean rule82Term(Dispute dispute) {
        return dispute.getTerm() < 35;
    }

    /** DISPUT_83: limitAmount >= 2500. */
    boolean rule83LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DISPUT_84: ratePercent > 12.61. */
    boolean rule84RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("12.61")) > 0;
    }

    /** DISPUT_85: score < 21. */
    boolean rule85Score(Dispute dispute) {
        return dispute.getScore() < 21;
    }

    /** DISPUT_86: attempts >= 6. */
    boolean rule86Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 6;
    }

    /** DISPUT_87: priority < 28. */
    boolean rule87Priority(Dispute dispute) {
        return dispute.getPriority() < 28;
    }

    /** DISPUT_88: feeAmount < 1000. */
    boolean rule88FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DISPUT_89: amount > 250. */
    boolean rule89Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DISPUT_90: term > 12. */
    boolean rule90Term(Dispute dispute) {
        return dispute.getTerm() > 12;
    }

    /** DISPUT_91: limitAmount > 5000. */
    boolean rule91LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISPUT_92: ratePercent >= 14.83. */
    boolean rule92RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("14.83")) >= 0;
    }

    /** DISPUT_93: score >= 25. */
    boolean rule93Score(Dispute dispute) {
        return dispute.getScore() >= 25;
    }

    /** DISPUT_94: attempts < 10. */
    boolean rule94Attempts(Dispute dispute) {
        return dispute.getAttempts() < 10;
    }

    /** DISPUT_95: priority > 36. */
    boolean rule95Priority(Dispute dispute) {
        return dispute.getPriority() > 36;
    }

    /** DISPUT_96: feeAmount < 500. */
    boolean rule96FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DISPUT_97: amount < 1000. */
    boolean rule97Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DISPUT_98: term >= 3. */
    boolean rule98Term(Dispute dispute) {
        return dispute.getTerm() >= 3;
    }
}

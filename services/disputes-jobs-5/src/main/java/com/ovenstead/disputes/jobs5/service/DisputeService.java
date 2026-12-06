package com.ovenstead.disputes.jobs5.service;

import com.ovenstead.disputes.jobs5.domain.Dispute;
import com.ovenstead.disputes.jobs5.repository.DisputeRepository;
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
        if (rule1Term(dispute)) {
            problems.add("DISPUT_01");
        }
        if (rule2Score(dispute)) {
            problems.add("DISPUT_02");
        }
        if (rule3RatePercent(dispute)) {
            problems.add("DISPUT_03");
        }
        if (rule4Amount(dispute)) {
            problems.add("DISPUT_04");
        }
        if (rule5Attempts(dispute)) {
            problems.add("DISPUT_05");
        }
        if (rule6Priority(dispute)) {
            problems.add("DISPUT_06");
        }
        if (rule7LimitAmount(dispute)) {
            problems.add("DISPUT_07");
        }
        if (rule8FeeAmount(dispute)) {
            problems.add("DISPUT_08");
        }
        if (rule9Term(dispute)) {
            problems.add("DISPUT_09");
        }
        if (rule10Score(dispute)) {
            problems.add("DISPUT_10");
        }
        if (rule11RatePercent(dispute)) {
            problems.add("DISPUT_11");
        }
        if (rule12Amount(dispute)) {
            problems.add("DISPUT_12");
        }
        if (rule13Attempts(dispute)) {
            problems.add("DISPUT_13");
        }
        if (rule14Priority(dispute)) {
            problems.add("DISPUT_14");
        }
        if (rule15LimitAmount(dispute)) {
            problems.add("DISPUT_15");
        }
        if (rule16FeeAmount(dispute)) {
            problems.add("DISPUT_16");
        }
        if (rule17Term(dispute)) {
            problems.add("DISPUT_17");
        }
        if (rule18Score(dispute)) {
            problems.add("DISPUT_18");
        }
        if (rule19RatePercent(dispute)) {
            problems.add("DISPUT_19");
        }
        if (rule20Amount(dispute)) {
            problems.add("DISPUT_20");
        }
        if (rule21Attempts(dispute)) {
            problems.add("DISPUT_21");
        }
        if (rule22Priority(dispute)) {
            problems.add("DISPUT_22");
        }
        if (rule23LimitAmount(dispute)) {
            problems.add("DISPUT_23");
        }
        if (rule24FeeAmount(dispute)) {
            problems.add("DISPUT_24");
        }
        if (rule25Term(dispute)) {
            problems.add("DISPUT_25");
        }
        if (rule26Score(dispute)) {
            problems.add("DISPUT_26");
        }
        if (rule27RatePercent(dispute)) {
            problems.add("DISPUT_27");
        }
        if (rule28Amount(dispute)) {
            problems.add("DISPUT_28");
        }
        if (rule29Attempts(dispute)) {
            problems.add("DISPUT_29");
        }
        if (rule30Priority(dispute)) {
            problems.add("DISPUT_30");
        }
        if (rule31LimitAmount(dispute)) {
            problems.add("DISPUT_31");
        }
        if (rule32FeeAmount(dispute)) {
            problems.add("DISPUT_32");
        }
        if (rule33Term(dispute)) {
            problems.add("DISPUT_33");
        }
        if (rule34Score(dispute)) {
            problems.add("DISPUT_34");
        }
        if (rule35RatePercent(dispute)) {
            problems.add("DISPUT_35");
        }
        if (rule36Amount(dispute)) {
            problems.add("DISPUT_36");
        }
        if (rule37Attempts(dispute)) {
            problems.add("DISPUT_37");
        }
        if (rule38Priority(dispute)) {
            problems.add("DISPUT_38");
        }
        if (rule39LimitAmount(dispute)) {
            problems.add("DISPUT_39");
        }
        if (rule40FeeAmount(dispute)) {
            problems.add("DISPUT_40");
        }
        if (rule41Term(dispute)) {
            problems.add("DISPUT_41");
        }
        if (rule42Score(dispute)) {
            problems.add("DISPUT_42");
        }
        if (rule43RatePercent(dispute)) {
            problems.add("DISPUT_43");
        }
        if (rule44Amount(dispute)) {
            problems.add("DISPUT_44");
        }
        if (rule45Attempts(dispute)) {
            problems.add("DISPUT_45");
        }
        if (rule46Priority(dispute)) {
            problems.add("DISPUT_46");
        }
        if (rule47LimitAmount(dispute)) {
            problems.add("DISPUT_47");
        }
        if (rule48FeeAmount(dispute)) {
            problems.add("DISPUT_48");
        }
        if (rule49Term(dispute)) {
            problems.add("DISPUT_49");
        }
        if (rule50Score(dispute)) {
            problems.add("DISPUT_50");
        }
        if (rule51RatePercent(dispute)) {
            problems.add("DISPUT_51");
        }
        if (rule52Amount(dispute)) {
            problems.add("DISPUT_52");
        }
        if (rule53Attempts(dispute)) {
            problems.add("DISPUT_53");
        }
        if (rule54Priority(dispute)) {
            problems.add("DISPUT_54");
        }
        if (rule55LimitAmount(dispute)) {
            problems.add("DISPUT_55");
        }
        if (rule56FeeAmount(dispute)) {
            problems.add("DISPUT_56");
        }
        if (rule57Term(dispute)) {
            problems.add("DISPUT_57");
        }
        if (rule58Score(dispute)) {
            problems.add("DISPUT_58");
        }
        if (rule59RatePercent(dispute)) {
            problems.add("DISPUT_59");
        }
        if (rule60Amount(dispute)) {
            problems.add("DISPUT_60");
        }
        if (rule61Attempts(dispute)) {
            problems.add("DISPUT_61");
        }
        if (rule62Priority(dispute)) {
            problems.add("DISPUT_62");
        }
        if (rule63LimitAmount(dispute)) {
            problems.add("DISPUT_63");
        }
        if (rule64FeeAmount(dispute)) {
            problems.add("DISPUT_64");
        }
        if (rule65Term(dispute)) {
            problems.add("DISPUT_65");
        }
        if (rule66Score(dispute)) {
            problems.add("DISPUT_66");
        }
        if (rule67RatePercent(dispute)) {
            problems.add("DISPUT_67");
        }
        if (rule68Amount(dispute)) {
            problems.add("DISPUT_68");
        }
        if (rule69Attempts(dispute)) {
            problems.add("DISPUT_69");
        }
        if (rule70Priority(dispute)) {
            problems.add("DISPUT_70");
        }
        if (rule71LimitAmount(dispute)) {
            problems.add("DISPUT_71");
        }
        if (rule72FeeAmount(dispute)) {
            problems.add("DISPUT_72");
        }
        if (rule73Term(dispute)) {
            problems.add("DISPUT_73");
        }
        if (rule74Score(dispute)) {
            problems.add("DISPUT_74");
        }
        if (rule75RatePercent(dispute)) {
            problems.add("DISPUT_75");
        }
        if (rule76Amount(dispute)) {
            problems.add("DISPUT_76");
        }
        if (rule77Attempts(dispute)) {
            problems.add("DISPUT_77");
        }
        if (rule78Priority(dispute)) {
            problems.add("DISPUT_78");
        }
        if (rule79LimitAmount(dispute)) {
            problems.add("DISPUT_79");
        }
        if (rule80FeeAmount(dispute)) {
            problems.add("DISPUT_80");
        }
        if (rule81Term(dispute)) {
            problems.add("DISPUT_81");
        }
        if (rule82Score(dispute)) {
            problems.add("DISPUT_82");
        }
        if (rule83RatePercent(dispute)) {
            problems.add("DISPUT_83");
        }
        if (rule84Amount(dispute)) {
            problems.add("DISPUT_84");
        }
        if (rule85Attempts(dispute)) {
            problems.add("DISPUT_85");
        }
        if (rule86Priority(dispute)) {
            problems.add("DISPUT_86");
        }
        if (rule87LimitAmount(dispute)) {
            problems.add("DISPUT_87");
        }
        if (rule88FeeAmount(dispute)) {
            problems.add("DISPUT_88");
        }
        if (rule89Term(dispute)) {
            problems.add("DISPUT_89");
        }
        if (rule90Score(dispute)) {
            problems.add("DISPUT_90");
        }
        if (rule91RatePercent(dispute)) {
            problems.add("DISPUT_91");
        }
        if (rule92Amount(dispute)) {
            problems.add("DISPUT_92");
        }
        if (rule93Attempts(dispute)) {
            problems.add("DISPUT_93");
        }
        if (rule94Priority(dispute)) {
            problems.add("DISPUT_94");
        }
        if (rule95LimitAmount(dispute)) {
            problems.add("DISPUT_95");
        }
        if (rule96FeeAmount(dispute)) {
            problems.add("DISPUT_96");
        }
        if (rule97Term(dispute)) {
            problems.add("DISPUT_97");
        }
        return problems;
    }

    /** DISPUT_01: term >= 39. */
    boolean rule1Term(Dispute dispute) {
        return dispute.getTerm() >= 39;
    }

    /** DISPUT_02: score > 29. */
    boolean rule2Score(Dispute dispute) {
        return dispute.getScore() > 29;
    }

    /** DISPUT_03: ratePercent > 4.71. */
    boolean rule3RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("4.71")) > 0;
    }

    /** DISPUT_04: amount >= 1000. */
    boolean rule4Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISPUT_05: attempts >= 24. */
    boolean rule5Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 24;
    }

    /** DISPUT_06: priority < 11. */
    boolean rule6Priority(Dispute dispute) {
        return dispute.getPriority() < 11;
    }

    /** DISPUT_07: limitAmount < 10000. */
    boolean rule7LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISPUT_08: feeAmount >= 500. */
    boolean rule8FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISPUT_09: term < 2. */
    boolean rule9Term(Dispute dispute) {
        return dispute.getTerm() < 2;
    }

    /** DISPUT_10: score < 21. */
    boolean rule10Score(Dispute dispute) {
        return dispute.getScore() < 21;
    }

    /** DISPUT_11: ratePercent >= 1.8. */
    boolean rule11RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("1.8")) >= 0;
    }

    /** DISPUT_12: amount > 1000. */
    boolean rule12Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DISPUT_13: attempts < 18. */
    boolean rule13Attempts(Dispute dispute) {
        return dispute.getAttempts() < 18;
    }

    /** DISPUT_14: priority > 15. */
    boolean rule14Priority(Dispute dispute) {
        return dispute.getPriority() > 15;
    }

    /** DISPUT_15: limitAmount > 25000. */
    boolean rule15LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISPUT_16: feeAmount >= 25000. */
    boolean rule16FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISPUT_17: term > 28. */
    boolean rule17Term(Dispute dispute) {
        return dispute.getTerm() > 28;
    }

    /** DISPUT_18: score >= 32. */
    boolean rule18Score(Dispute dispute) {
        return dispute.getScore() >= 32;
    }

    /** DISPUT_19: ratePercent >= 4.15. */
    boolean rule19RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("4.15")) >= 0;
    }

    /** DISPUT_20: amount >= 25000. */
    boolean rule20Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISPUT_21: attempts < 39. */
    boolean rule21Attempts(Dispute dispute) {
        return dispute.getAttempts() < 39;
    }

    /** DISPUT_22: priority > 37. */
    boolean rule22Priority(Dispute dispute) {
        return dispute.getPriority() > 37;
    }

    /** DISPUT_23: limitAmount >= 5000. */
    boolean rule23LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DISPUT_24: feeAmount > 5000. */
    boolean rule24FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISPUT_25: term > 24. */
    boolean rule25Term(Dispute dispute) {
        return dispute.getTerm() > 24;
    }

    /** DISPUT_26: score > 18. */
    boolean rule26Score(Dispute dispute) {
        return dispute.getScore() > 18;
    }

    /** DISPUT_27: ratePercent >= 10.74. */
    boolean rule27RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("10.74")) >= 0;
    }

    /** DISPUT_28: amount < 2500. */
    boolean rule28Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISPUT_29: attempts < 18. */
    boolean rule29Attempts(Dispute dispute) {
        return dispute.getAttempts() < 18;
    }

    /** DISPUT_30: priority > 8. */
    boolean rule30Priority(Dispute dispute) {
        return dispute.getPriority() > 8;
    }

    /** DISPUT_31: limitAmount < 250. */
    boolean rule31LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DISPUT_32: feeAmount >= 1000. */
    boolean rule32FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISPUT_33: term >= 10. */
    boolean rule33Term(Dispute dispute) {
        return dispute.getTerm() >= 10;
    }

    /** DISPUT_34: score < 21. */
    boolean rule34Score(Dispute dispute) {
        return dispute.getScore() < 21;
    }

    /** DISPUT_35: ratePercent > 21.5. */
    boolean rule35RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("21.5")) > 0;
    }

    /** DISPUT_36: amount < 1000. */
    boolean rule36Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DISPUT_37: attempts < 32. */
    boolean rule37Attempts(Dispute dispute) {
        return dispute.getAttempts() < 32;
    }

    /** DISPUT_38: priority > 26. */
    boolean rule38Priority(Dispute dispute) {
        return dispute.getPriority() > 26;
    }

    /** DISPUT_39: limitAmount >= 500. */
    boolean rule39LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISPUT_40: feeAmount > 1000. */
    boolean rule40FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DISPUT_41: term > 23. */
    boolean rule41Term(Dispute dispute) {
        return dispute.getTerm() > 23;
    }

    /** DISPUT_42: score >= 39. */
    boolean rule42Score(Dispute dispute) {
        return dispute.getScore() >= 39;
    }

    /** DISPUT_43: ratePercent > 9.52. */
    boolean rule43RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("9.52")) > 0;
    }

    /** DISPUT_44: amount > 500. */
    boolean rule44Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DISPUT_45: attempts >= 21. */
    boolean rule45Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 21;
    }

    /** DISPUT_46: priority > 23. */
    boolean rule46Priority(Dispute dispute) {
        return dispute.getPriority() > 23;
    }

    /** DISPUT_47: limitAmount < 10000. */
    boolean rule47LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISPUT_48: feeAmount < 250. */
    boolean rule48FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DISPUT_49: term >= 23. */
    boolean rule49Term(Dispute dispute) {
        return dispute.getTerm() >= 23;
    }

    /** DISPUT_50: score >= 39. */
    boolean rule50Score(Dispute dispute) {
        return dispute.getScore() >= 39;
    }

    /** DISPUT_51: ratePercent >= 8.72. */
    boolean rule51RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("8.72")) >= 0;
    }

    /** DISPUT_52: amount > 1000. */
    boolean rule52Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DISPUT_53: attempts > 20. */
    boolean rule53Attempts(Dispute dispute) {
        return dispute.getAttempts() > 20;
    }

    /** DISPUT_54: priority > 22. */
    boolean rule54Priority(Dispute dispute) {
        return dispute.getPriority() > 22;
    }

    /** DISPUT_55: limitAmount > 1000. */
    boolean rule55LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DISPUT_56: feeAmount > 2500. */
    boolean rule56FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DISPUT_57: term >= 33. */
    boolean rule57Term(Dispute dispute) {
        return dispute.getTerm() >= 33;
    }

    /** DISPUT_58: score > 28. */
    boolean rule58Score(Dispute dispute) {
        return dispute.getScore() > 28;
    }

    /** DISPUT_59: ratePercent >= 21.78. */
    boolean rule59RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("21.78")) >= 0;
    }

    /** DISPUT_60: amount < 10000. */
    boolean rule60Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISPUT_61: attempts > 20. */
    boolean rule61Attempts(Dispute dispute) {
        return dispute.getAttempts() > 20;
    }

    /** DISPUT_62: priority >= 28. */
    boolean rule62Priority(Dispute dispute) {
        return dispute.getPriority() >= 28;
    }

    /** DISPUT_63: limitAmount > 1000. */
    boolean rule63LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DISPUT_64: feeAmount < 1000. */
    boolean rule64FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DISPUT_65: term > 13. */
    boolean rule65Term(Dispute dispute) {
        return dispute.getTerm() > 13;
    }

    /** DISPUT_66: score < 36. */
    boolean rule66Score(Dispute dispute) {
        return dispute.getScore() < 36;
    }

    /** DISPUT_67: ratePercent > 6.19. */
    boolean rule67RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("6.19")) > 0;
    }

    /** DISPUT_68: amount < 5000. */
    boolean rule68Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISPUT_69: attempts < 37. */
    boolean rule69Attempts(Dispute dispute) {
        return dispute.getAttempts() < 37;
    }

    /** DISPUT_70: priority < 39. */
    boolean rule70Priority(Dispute dispute) {
        return dispute.getPriority() < 39;
    }

    /** DISPUT_71: limitAmount >= 10000. */
    boolean rule71LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DISPUT_72: feeAmount > 250. */
    boolean rule72FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DISPUT_73: term >= 40. */
    boolean rule73Term(Dispute dispute) {
        return dispute.getTerm() >= 40;
    }

    /** DISPUT_74: score < 8. */
    boolean rule74Score(Dispute dispute) {
        return dispute.getScore() < 8;
    }

    /** DISPUT_75: ratePercent >= 26.07. */
    boolean rule75RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("26.07")) >= 0;
    }

    /** DISPUT_76: amount < 500. */
    boolean rule76Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DISPUT_77: attempts > 21. */
    boolean rule77Attempts(Dispute dispute) {
        return dispute.getAttempts() > 21;
    }

    /** DISPUT_78: priority >= 29. */
    boolean rule78Priority(Dispute dispute) {
        return dispute.getPriority() >= 29;
    }

    /** DISPUT_79: limitAmount >= 5000. */
    boolean rule79LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DISPUT_80: feeAmount < 2500. */
    boolean rule80FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISPUT_81: term >= 13. */
    boolean rule81Term(Dispute dispute) {
        return dispute.getTerm() >= 13;
    }

    /** DISPUT_82: score > 15. */
    boolean rule82Score(Dispute dispute) {
        return dispute.getScore() > 15;
    }

    /** DISPUT_83: ratePercent < 1.79. */
    boolean rule83RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("1.79")) < 0;
    }

    /** DISPUT_84: amount < 25000. */
    boolean rule84Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DISPUT_85: attempts >= 24. */
    boolean rule85Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 24;
    }

    /** DISPUT_86: priority >= 17. */
    boolean rule86Priority(Dispute dispute) {
        return dispute.getPriority() >= 17;
    }

    /** DISPUT_87: limitAmount < 10000. */
    boolean rule87LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISPUT_88: feeAmount > 25000. */
    boolean rule88FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISPUT_89: term < 23. */
    boolean rule89Term(Dispute dispute) {
        return dispute.getTerm() < 23;
    }

    /** DISPUT_90: score > 31. */
    boolean rule90Score(Dispute dispute) {
        return dispute.getScore() > 31;
    }

    /** DISPUT_91: ratePercent < 18.99. */
    boolean rule91RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("18.99")) < 0;
    }

    /** DISPUT_92: amount > 1000. */
    boolean rule92Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DISPUT_93: attempts >= 35. */
    boolean rule93Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 35;
    }

    /** DISPUT_94: priority >= 13. */
    boolean rule94Priority(Dispute dispute) {
        return dispute.getPriority() >= 13;
    }

    /** DISPUT_95: limitAmount > 2500. */
    boolean rule95LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DISPUT_96: feeAmount > 25000. */
    boolean rule96FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISPUT_97: term < 19. */
    boolean rule97Term(Dispute dispute) {
        return dispute.getTerm() < 19;
    }
}

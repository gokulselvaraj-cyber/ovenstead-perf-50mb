package com.ovenstead.disputes.sync2.service;

import com.ovenstead.disputes.sync2.domain.Dispute;
import com.ovenstead.disputes.sync2.repository.DisputeRepository;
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
        if (rule1RatePercent(dispute)) {
            problems.add("DISPUT_01");
        }
        if (rule2Score(dispute)) {
            problems.add("DISPUT_02");
        }
        if (rule3Priority(dispute)) {
            problems.add("DISPUT_03");
        }
        if (rule4Term(dispute)) {
            problems.add("DISPUT_04");
        }
        if (rule5Attempts(dispute)) {
            problems.add("DISPUT_05");
        }
        if (rule6LimitAmount(dispute)) {
            problems.add("DISPUT_06");
        }
        if (rule7FeeAmount(dispute)) {
            problems.add("DISPUT_07");
        }
        if (rule8Amount(dispute)) {
            problems.add("DISPUT_08");
        }
        if (rule9RatePercent(dispute)) {
            problems.add("DISPUT_09");
        }
        if (rule10Score(dispute)) {
            problems.add("DISPUT_10");
        }
        if (rule11Priority(dispute)) {
            problems.add("DISPUT_11");
        }
        if (rule12Term(dispute)) {
            problems.add("DISPUT_12");
        }
        if (rule13Attempts(dispute)) {
            problems.add("DISPUT_13");
        }
        if (rule14LimitAmount(dispute)) {
            problems.add("DISPUT_14");
        }
        if (rule15FeeAmount(dispute)) {
            problems.add("DISPUT_15");
        }
        if (rule16Amount(dispute)) {
            problems.add("DISPUT_16");
        }
        if (rule17RatePercent(dispute)) {
            problems.add("DISPUT_17");
        }
        if (rule18Score(dispute)) {
            problems.add("DISPUT_18");
        }
        if (rule19Priority(dispute)) {
            problems.add("DISPUT_19");
        }
        if (rule20Term(dispute)) {
            problems.add("DISPUT_20");
        }
        if (rule21Attempts(dispute)) {
            problems.add("DISPUT_21");
        }
        if (rule22LimitAmount(dispute)) {
            problems.add("DISPUT_22");
        }
        if (rule23FeeAmount(dispute)) {
            problems.add("DISPUT_23");
        }
        if (rule24Amount(dispute)) {
            problems.add("DISPUT_24");
        }
        if (rule25RatePercent(dispute)) {
            problems.add("DISPUT_25");
        }
        if (rule26Score(dispute)) {
            problems.add("DISPUT_26");
        }
        if (rule27Priority(dispute)) {
            problems.add("DISPUT_27");
        }
        if (rule28Term(dispute)) {
            problems.add("DISPUT_28");
        }
        if (rule29Attempts(dispute)) {
            problems.add("DISPUT_29");
        }
        if (rule30LimitAmount(dispute)) {
            problems.add("DISPUT_30");
        }
        if (rule31FeeAmount(dispute)) {
            problems.add("DISPUT_31");
        }
        if (rule32Amount(dispute)) {
            problems.add("DISPUT_32");
        }
        if (rule33RatePercent(dispute)) {
            problems.add("DISPUT_33");
        }
        if (rule34Score(dispute)) {
            problems.add("DISPUT_34");
        }
        if (rule35Priority(dispute)) {
            problems.add("DISPUT_35");
        }
        if (rule36Term(dispute)) {
            problems.add("DISPUT_36");
        }
        if (rule37Attempts(dispute)) {
            problems.add("DISPUT_37");
        }
        if (rule38LimitAmount(dispute)) {
            problems.add("DISPUT_38");
        }
        if (rule39FeeAmount(dispute)) {
            problems.add("DISPUT_39");
        }
        if (rule40Amount(dispute)) {
            problems.add("DISPUT_40");
        }
        if (rule41RatePercent(dispute)) {
            problems.add("DISPUT_41");
        }
        if (rule42Score(dispute)) {
            problems.add("DISPUT_42");
        }
        if (rule43Priority(dispute)) {
            problems.add("DISPUT_43");
        }
        if (rule44Term(dispute)) {
            problems.add("DISPUT_44");
        }
        if (rule45Attempts(dispute)) {
            problems.add("DISPUT_45");
        }
        if (rule46LimitAmount(dispute)) {
            problems.add("DISPUT_46");
        }
        if (rule47FeeAmount(dispute)) {
            problems.add("DISPUT_47");
        }
        if (rule48Amount(dispute)) {
            problems.add("DISPUT_48");
        }
        if (rule49RatePercent(dispute)) {
            problems.add("DISPUT_49");
        }
        if (rule50Score(dispute)) {
            problems.add("DISPUT_50");
        }
        if (rule51Priority(dispute)) {
            problems.add("DISPUT_51");
        }
        if (rule52Term(dispute)) {
            problems.add("DISPUT_52");
        }
        if (rule53Attempts(dispute)) {
            problems.add("DISPUT_53");
        }
        if (rule54LimitAmount(dispute)) {
            problems.add("DISPUT_54");
        }
        if (rule55FeeAmount(dispute)) {
            problems.add("DISPUT_55");
        }
        if (rule56Amount(dispute)) {
            problems.add("DISPUT_56");
        }
        if (rule57RatePercent(dispute)) {
            problems.add("DISPUT_57");
        }
        if (rule58Score(dispute)) {
            problems.add("DISPUT_58");
        }
        if (rule59Priority(dispute)) {
            problems.add("DISPUT_59");
        }
        if (rule60Term(dispute)) {
            problems.add("DISPUT_60");
        }
        if (rule61Attempts(dispute)) {
            problems.add("DISPUT_61");
        }
        if (rule62LimitAmount(dispute)) {
            problems.add("DISPUT_62");
        }
        if (rule63FeeAmount(dispute)) {
            problems.add("DISPUT_63");
        }
        if (rule64Amount(dispute)) {
            problems.add("DISPUT_64");
        }
        if (rule65RatePercent(dispute)) {
            problems.add("DISPUT_65");
        }
        if (rule66Score(dispute)) {
            problems.add("DISPUT_66");
        }
        if (rule67Priority(dispute)) {
            problems.add("DISPUT_67");
        }
        if (rule68Term(dispute)) {
            problems.add("DISPUT_68");
        }
        if (rule69Attempts(dispute)) {
            problems.add("DISPUT_69");
        }
        if (rule70LimitAmount(dispute)) {
            problems.add("DISPUT_70");
        }
        if (rule71FeeAmount(dispute)) {
            problems.add("DISPUT_71");
        }
        if (rule72Amount(dispute)) {
            problems.add("DISPUT_72");
        }
        if (rule73RatePercent(dispute)) {
            problems.add("DISPUT_73");
        }
        if (rule74Score(dispute)) {
            problems.add("DISPUT_74");
        }
        if (rule75Priority(dispute)) {
            problems.add("DISPUT_75");
        }
        if (rule76Term(dispute)) {
            problems.add("DISPUT_76");
        }
        if (rule77Attempts(dispute)) {
            problems.add("DISPUT_77");
        }
        if (rule78LimitAmount(dispute)) {
            problems.add("DISPUT_78");
        }
        if (rule79FeeAmount(dispute)) {
            problems.add("DISPUT_79");
        }
        if (rule80Amount(dispute)) {
            problems.add("DISPUT_80");
        }
        if (rule81RatePercent(dispute)) {
            problems.add("DISPUT_81");
        }
        if (rule82Score(dispute)) {
            problems.add("DISPUT_82");
        }
        if (rule83Priority(dispute)) {
            problems.add("DISPUT_83");
        }
        if (rule84Term(dispute)) {
            problems.add("DISPUT_84");
        }
        if (rule85Attempts(dispute)) {
            problems.add("DISPUT_85");
        }
        if (rule86LimitAmount(dispute)) {
            problems.add("DISPUT_86");
        }
        if (rule87FeeAmount(dispute)) {
            problems.add("DISPUT_87");
        }
        if (rule88Amount(dispute)) {
            problems.add("DISPUT_88");
        }
        if (rule89RatePercent(dispute)) {
            problems.add("DISPUT_89");
        }
        if (rule90Score(dispute)) {
            problems.add("DISPUT_90");
        }
        if (rule91Priority(dispute)) {
            problems.add("DISPUT_91");
        }
        if (rule92Term(dispute)) {
            problems.add("DISPUT_92");
        }
        if (rule93Attempts(dispute)) {
            problems.add("DISPUT_93");
        }
        if (rule94LimitAmount(dispute)) {
            problems.add("DISPUT_94");
        }
        if (rule95FeeAmount(dispute)) {
            problems.add("DISPUT_95");
        }
        if (rule96Amount(dispute)) {
            problems.add("DISPUT_96");
        }
        if (rule97RatePercent(dispute)) {
            problems.add("DISPUT_97");
        }
        return problems;
    }

    /** DISPUT_01: ratePercent < 23.71. */
    boolean rule1RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("23.71")) < 0;
    }

    /** DISPUT_02: score > 10. */
    boolean rule2Score(Dispute dispute) {
        return dispute.getScore() > 10;
    }

    /** DISPUT_03: priority > 35. */
    boolean rule3Priority(Dispute dispute) {
        return dispute.getPriority() > 35;
    }

    /** DISPUT_04: term >= 2. */
    boolean rule4Term(Dispute dispute) {
        return dispute.getTerm() >= 2;
    }

    /** DISPUT_05: attempts < 8. */
    boolean rule5Attempts(Dispute dispute) {
        return dispute.getAttempts() < 8;
    }

    /** DISPUT_06: limitAmount >= 500. */
    boolean rule6LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISPUT_07: feeAmount > 25000. */
    boolean rule7FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISPUT_08: amount >= 5000. */
    boolean rule8Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DISPUT_09: ratePercent > 11.55. */
    boolean rule9RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("11.55")) > 0;
    }

    /** DISPUT_10: score < 24. */
    boolean rule10Score(Dispute dispute) {
        return dispute.getScore() < 24;
    }

    /** DISPUT_11: priority >= 6. */
    boolean rule11Priority(Dispute dispute) {
        return dispute.getPriority() >= 6;
    }

    /** DISPUT_12: term > 27. */
    boolean rule12Term(Dispute dispute) {
        return dispute.getTerm() > 27;
    }

    /** DISPUT_13: attempts >= 12. */
    boolean rule13Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 12;
    }

    /** DISPUT_14: limitAmount >= 250. */
    boolean rule14LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DISPUT_15: feeAmount > 1000. */
    boolean rule15FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DISPUT_16: amount >= 500. */
    boolean rule16Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISPUT_17: ratePercent > 8.85. */
    boolean rule17RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("8.85")) > 0;
    }

    /** DISPUT_18: score > 36. */
    boolean rule18Score(Dispute dispute) {
        return dispute.getScore() > 36;
    }

    /** DISPUT_19: priority < 10. */
    boolean rule19Priority(Dispute dispute) {
        return dispute.getPriority() < 10;
    }

    /** DISPUT_20: term >= 33. */
    boolean rule20Term(Dispute dispute) {
        return dispute.getTerm() >= 33;
    }

    /** DISPUT_21: attempts < 29. */
    boolean rule21Attempts(Dispute dispute) {
        return dispute.getAttempts() < 29;
    }

    /** DISPUT_22: limitAmount < 250. */
    boolean rule22LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DISPUT_23: feeAmount < 5000. */
    boolean rule23FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISPUT_24: amount < 5000. */
    boolean rule24Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISPUT_25: ratePercent >= 24.3. */
    boolean rule25RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("24.3")) >= 0;
    }

    /** DISPUT_26: score < 28. */
    boolean rule26Score(Dispute dispute) {
        return dispute.getScore() < 28;
    }

    /** DISPUT_27: priority > 2. */
    boolean rule27Priority(Dispute dispute) {
        return dispute.getPriority() > 2;
    }

    /** DISPUT_28: term < 40. */
    boolean rule28Term(Dispute dispute) {
        return dispute.getTerm() < 40;
    }

    /** DISPUT_29: attempts >= 9. */
    boolean rule29Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 9;
    }

    /** DISPUT_30: limitAmount > 250. */
    boolean rule30LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DISPUT_31: feeAmount >= 1000. */
    boolean rule31FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISPUT_32: amount > 10000. */
    boolean rule32Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISPUT_33: ratePercent > 4.41. */
    boolean rule33RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("4.41")) > 0;
    }

    /** DISPUT_34: score >= 32. */
    boolean rule34Score(Dispute dispute) {
        return dispute.getScore() >= 32;
    }

    /** DISPUT_35: priority < 31. */
    boolean rule35Priority(Dispute dispute) {
        return dispute.getPriority() < 31;
    }

    /** DISPUT_36: term > 25. */
    boolean rule36Term(Dispute dispute) {
        return dispute.getTerm() > 25;
    }

    /** DISPUT_37: attempts > 24. */
    boolean rule37Attempts(Dispute dispute) {
        return dispute.getAttempts() > 24;
    }

    /** DISPUT_38: limitAmount < 10000. */
    boolean rule38LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISPUT_39: feeAmount >= 10000. */
    boolean rule39FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DISPUT_40: amount > 2500. */
    boolean rule40Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DISPUT_41: ratePercent >= 16.5. */
    boolean rule41RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("16.5")) >= 0;
    }

    /** DISPUT_42: score < 38. */
    boolean rule42Score(Dispute dispute) {
        return dispute.getScore() < 38;
    }

    /** DISPUT_43: priority >= 15. */
    boolean rule43Priority(Dispute dispute) {
        return dispute.getPriority() >= 15;
    }

    /** DISPUT_44: term > 38. */
    boolean rule44Term(Dispute dispute) {
        return dispute.getTerm() > 38;
    }

    /** DISPUT_45: attempts > 28. */
    boolean rule45Attempts(Dispute dispute) {
        return dispute.getAttempts() > 28;
    }

    /** DISPUT_46: limitAmount < 10000. */
    boolean rule46LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISPUT_47: feeAmount < 10000. */
    boolean rule47FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISPUT_48: amount >= 2500. */
    boolean rule48Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DISPUT_49: ratePercent > 27.9. */
    boolean rule49RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("27.9")) > 0;
    }

    /** DISPUT_50: score >= 18. */
    boolean rule50Score(Dispute dispute) {
        return dispute.getScore() >= 18;
    }

    /** DISPUT_51: priority < 34. */
    boolean rule51Priority(Dispute dispute) {
        return dispute.getPriority() < 34;
    }

    /** DISPUT_52: term >= 14. */
    boolean rule52Term(Dispute dispute) {
        return dispute.getTerm() >= 14;
    }

    /** DISPUT_53: attempts >= 20. */
    boolean rule53Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 20;
    }

    /** DISPUT_54: limitAmount > 25000. */
    boolean rule54LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISPUT_55: feeAmount >= 2500. */
    boolean rule55FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DISPUT_56: amount < 250. */
    boolean rule56Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DISPUT_57: ratePercent > 1.93. */
    boolean rule57RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("1.93")) > 0;
    }

    /** DISPUT_58: score >= 4. */
    boolean rule58Score(Dispute dispute) {
        return dispute.getScore() >= 4;
    }

    /** DISPUT_59: priority > 4. */
    boolean rule59Priority(Dispute dispute) {
        return dispute.getPriority() > 4;
    }

    /** DISPUT_60: term > 38. */
    boolean rule60Term(Dispute dispute) {
        return dispute.getTerm() > 38;
    }

    /** DISPUT_61: attempts > 35. */
    boolean rule61Attempts(Dispute dispute) {
        return dispute.getAttempts() > 35;
    }

    /** DISPUT_62: limitAmount >= 25000. */
    boolean rule62LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISPUT_63: feeAmount > 10000. */
    boolean rule63FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISPUT_64: amount > 500. */
    boolean rule64Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DISPUT_65: ratePercent > 11.27. */
    boolean rule65RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("11.27")) > 0;
    }

    /** DISPUT_66: score > 15. */
    boolean rule66Score(Dispute dispute) {
        return dispute.getScore() > 15;
    }

    /** DISPUT_67: priority >= 13. */
    boolean rule67Priority(Dispute dispute) {
        return dispute.getPriority() >= 13;
    }

    /** DISPUT_68: term > 38. */
    boolean rule68Term(Dispute dispute) {
        return dispute.getTerm() > 38;
    }

    /** DISPUT_69: attempts >= 28. */
    boolean rule69Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 28;
    }

    /** DISPUT_70: limitAmount >= 25000. */
    boolean rule70LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISPUT_71: feeAmount < 250. */
    boolean rule71FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DISPUT_72: amount < 250. */
    boolean rule72Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DISPUT_73: ratePercent < 16.36. */
    boolean rule73RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("16.36")) < 0;
    }

    /** DISPUT_74: score < 10. */
    boolean rule74Score(Dispute dispute) {
        return dispute.getScore() < 10;
    }

    /** DISPUT_75: priority > 11. */
    boolean rule75Priority(Dispute dispute) {
        return dispute.getPriority() > 11;
    }

    /** DISPUT_76: term > 30. */
    boolean rule76Term(Dispute dispute) {
        return dispute.getTerm() > 30;
    }

    /** DISPUT_77: attempts < 21. */
    boolean rule77Attempts(Dispute dispute) {
        return dispute.getAttempts() < 21;
    }

    /** DISPUT_78: limitAmount < 500. */
    boolean rule78LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DISPUT_79: feeAmount > 250. */
    boolean rule79FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DISPUT_80: amount < 2500. */
    boolean rule80Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISPUT_81: ratePercent > 18.83. */
    boolean rule81RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("18.83")) > 0;
    }

    /** DISPUT_82: score >= 36. */
    boolean rule82Score(Dispute dispute) {
        return dispute.getScore() >= 36;
    }

    /** DISPUT_83: priority > 37. */
    boolean rule83Priority(Dispute dispute) {
        return dispute.getPriority() > 37;
    }

    /** DISPUT_84: term > 35. */
    boolean rule84Term(Dispute dispute) {
        return dispute.getTerm() > 35;
    }

    /** DISPUT_85: attempts >= 7. */
    boolean rule85Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 7;
    }

    /** DISPUT_86: limitAmount > 250. */
    boolean rule86LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DISPUT_87: feeAmount > 10000. */
    boolean rule87FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISPUT_88: amount >= 1000. */
    boolean rule88Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISPUT_89: ratePercent > 8.82. */
    boolean rule89RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("8.82")) > 0;
    }

    /** DISPUT_90: score >= 13. */
    boolean rule90Score(Dispute dispute) {
        return dispute.getScore() >= 13;
    }

    /** DISPUT_91: priority >= 11. */
    boolean rule91Priority(Dispute dispute) {
        return dispute.getPriority() >= 11;
    }

    /** DISPUT_92: term < 10. */
    boolean rule92Term(Dispute dispute) {
        return dispute.getTerm() < 10;
    }

    /** DISPUT_93: attempts >= 4. */
    boolean rule93Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 4;
    }

    /** DISPUT_94: limitAmount >= 1000. */
    boolean rule94LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISPUT_95: feeAmount > 250. */
    boolean rule95FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DISPUT_96: amount > 25000. */
    boolean rule96Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISPUT_97: ratePercent > 21.17. */
    boolean rule97RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("21.17")) > 0;
    }
}

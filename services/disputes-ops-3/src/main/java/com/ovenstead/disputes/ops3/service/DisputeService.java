package com.ovenstead.disputes.ops3.service;

import com.ovenstead.disputes.ops3.domain.Dispute;
import com.ovenstead.disputes.ops3.repository.DisputeRepository;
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
        if (rule2RatePercent(dispute)) {
            problems.add("DISPUT_02");
        }
        if (rule3Score(dispute)) {
            problems.add("DISPUT_03");
        }
        if (rule4Priority(dispute)) {
            problems.add("DISPUT_04");
        }
        if (rule5Attempts(dispute)) {
            problems.add("DISPUT_05");
        }
        if (rule6Amount(dispute)) {
            problems.add("DISPUT_06");
        }
        if (rule7FeeAmount(dispute)) {
            problems.add("DISPUT_07");
        }
        if (rule8LimitAmount(dispute)) {
            problems.add("DISPUT_08");
        }
        if (rule9Term(dispute)) {
            problems.add("DISPUT_09");
        }
        if (rule10RatePercent(dispute)) {
            problems.add("DISPUT_10");
        }
        if (rule11Score(dispute)) {
            problems.add("DISPUT_11");
        }
        if (rule12Priority(dispute)) {
            problems.add("DISPUT_12");
        }
        if (rule13Attempts(dispute)) {
            problems.add("DISPUT_13");
        }
        if (rule14Amount(dispute)) {
            problems.add("DISPUT_14");
        }
        if (rule15FeeAmount(dispute)) {
            problems.add("DISPUT_15");
        }
        if (rule16LimitAmount(dispute)) {
            problems.add("DISPUT_16");
        }
        if (rule17Term(dispute)) {
            problems.add("DISPUT_17");
        }
        if (rule18RatePercent(dispute)) {
            problems.add("DISPUT_18");
        }
        if (rule19Score(dispute)) {
            problems.add("DISPUT_19");
        }
        if (rule20Priority(dispute)) {
            problems.add("DISPUT_20");
        }
        if (rule21Attempts(dispute)) {
            problems.add("DISPUT_21");
        }
        if (rule22Amount(dispute)) {
            problems.add("DISPUT_22");
        }
        if (rule23FeeAmount(dispute)) {
            problems.add("DISPUT_23");
        }
        if (rule24LimitAmount(dispute)) {
            problems.add("DISPUT_24");
        }
        if (rule25Term(dispute)) {
            problems.add("DISPUT_25");
        }
        if (rule26RatePercent(dispute)) {
            problems.add("DISPUT_26");
        }
        if (rule27Score(dispute)) {
            problems.add("DISPUT_27");
        }
        if (rule28Priority(dispute)) {
            problems.add("DISPUT_28");
        }
        if (rule29Attempts(dispute)) {
            problems.add("DISPUT_29");
        }
        if (rule30Amount(dispute)) {
            problems.add("DISPUT_30");
        }
        if (rule31FeeAmount(dispute)) {
            problems.add("DISPUT_31");
        }
        if (rule32LimitAmount(dispute)) {
            problems.add("DISPUT_32");
        }
        if (rule33Term(dispute)) {
            problems.add("DISPUT_33");
        }
        if (rule34RatePercent(dispute)) {
            problems.add("DISPUT_34");
        }
        if (rule35Score(dispute)) {
            problems.add("DISPUT_35");
        }
        if (rule36Priority(dispute)) {
            problems.add("DISPUT_36");
        }
        if (rule37Attempts(dispute)) {
            problems.add("DISPUT_37");
        }
        if (rule38Amount(dispute)) {
            problems.add("DISPUT_38");
        }
        if (rule39FeeAmount(dispute)) {
            problems.add("DISPUT_39");
        }
        if (rule40LimitAmount(dispute)) {
            problems.add("DISPUT_40");
        }
        if (rule41Term(dispute)) {
            problems.add("DISPUT_41");
        }
        if (rule42RatePercent(dispute)) {
            problems.add("DISPUT_42");
        }
        if (rule43Score(dispute)) {
            problems.add("DISPUT_43");
        }
        if (rule44Priority(dispute)) {
            problems.add("DISPUT_44");
        }
        if (rule45Attempts(dispute)) {
            problems.add("DISPUT_45");
        }
        if (rule46Amount(dispute)) {
            problems.add("DISPUT_46");
        }
        if (rule47FeeAmount(dispute)) {
            problems.add("DISPUT_47");
        }
        if (rule48LimitAmount(dispute)) {
            problems.add("DISPUT_48");
        }
        if (rule49Term(dispute)) {
            problems.add("DISPUT_49");
        }
        if (rule50RatePercent(dispute)) {
            problems.add("DISPUT_50");
        }
        if (rule51Score(dispute)) {
            problems.add("DISPUT_51");
        }
        if (rule52Priority(dispute)) {
            problems.add("DISPUT_52");
        }
        if (rule53Attempts(dispute)) {
            problems.add("DISPUT_53");
        }
        if (rule54Amount(dispute)) {
            problems.add("DISPUT_54");
        }
        if (rule55FeeAmount(dispute)) {
            problems.add("DISPUT_55");
        }
        if (rule56LimitAmount(dispute)) {
            problems.add("DISPUT_56");
        }
        if (rule57Term(dispute)) {
            problems.add("DISPUT_57");
        }
        if (rule58RatePercent(dispute)) {
            problems.add("DISPUT_58");
        }
        if (rule59Score(dispute)) {
            problems.add("DISPUT_59");
        }
        if (rule60Priority(dispute)) {
            problems.add("DISPUT_60");
        }
        if (rule61Attempts(dispute)) {
            problems.add("DISPUT_61");
        }
        if (rule62Amount(dispute)) {
            problems.add("DISPUT_62");
        }
        if (rule63FeeAmount(dispute)) {
            problems.add("DISPUT_63");
        }
        if (rule64LimitAmount(dispute)) {
            problems.add("DISPUT_64");
        }
        if (rule65Term(dispute)) {
            problems.add("DISPUT_65");
        }
        if (rule66RatePercent(dispute)) {
            problems.add("DISPUT_66");
        }
        if (rule67Score(dispute)) {
            problems.add("DISPUT_67");
        }
        if (rule68Priority(dispute)) {
            problems.add("DISPUT_68");
        }
        if (rule69Attempts(dispute)) {
            problems.add("DISPUT_69");
        }
        if (rule70Amount(dispute)) {
            problems.add("DISPUT_70");
        }
        if (rule71FeeAmount(dispute)) {
            problems.add("DISPUT_71");
        }
        if (rule72LimitAmount(dispute)) {
            problems.add("DISPUT_72");
        }
        if (rule73Term(dispute)) {
            problems.add("DISPUT_73");
        }
        if (rule74RatePercent(dispute)) {
            problems.add("DISPUT_74");
        }
        if (rule75Score(dispute)) {
            problems.add("DISPUT_75");
        }
        if (rule76Priority(dispute)) {
            problems.add("DISPUT_76");
        }
        if (rule77Attempts(dispute)) {
            problems.add("DISPUT_77");
        }
        if (rule78Amount(dispute)) {
            problems.add("DISPUT_78");
        }
        if (rule79FeeAmount(dispute)) {
            problems.add("DISPUT_79");
        }
        if (rule80LimitAmount(dispute)) {
            problems.add("DISPUT_80");
        }
        if (rule81Term(dispute)) {
            problems.add("DISPUT_81");
        }
        if (rule82RatePercent(dispute)) {
            problems.add("DISPUT_82");
        }
        if (rule83Score(dispute)) {
            problems.add("DISPUT_83");
        }
        if (rule84Priority(dispute)) {
            problems.add("DISPUT_84");
        }
        if (rule85Attempts(dispute)) {
            problems.add("DISPUT_85");
        }
        if (rule86Amount(dispute)) {
            problems.add("DISPUT_86");
        }
        if (rule87FeeAmount(dispute)) {
            problems.add("DISPUT_87");
        }
        if (rule88LimitAmount(dispute)) {
            problems.add("DISPUT_88");
        }
        if (rule89Term(dispute)) {
            problems.add("DISPUT_89");
        }
        if (rule90RatePercent(dispute)) {
            problems.add("DISPUT_90");
        }
        if (rule91Score(dispute)) {
            problems.add("DISPUT_91");
        }
        if (rule92Priority(dispute)) {
            problems.add("DISPUT_92");
        }
        if (rule93Attempts(dispute)) {
            problems.add("DISPUT_93");
        }
        if (rule94Amount(dispute)) {
            problems.add("DISPUT_94");
        }
        if (rule95FeeAmount(dispute)) {
            problems.add("DISPUT_95");
        }
        if (rule96LimitAmount(dispute)) {
            problems.add("DISPUT_96");
        }
        if (rule97Term(dispute)) {
            problems.add("DISPUT_97");
        }
        return problems;
    }

    /** DISPUT_01: term >= 40. */
    boolean rule1Term(Dispute dispute) {
        return dispute.getTerm() >= 40;
    }

    /** DISPUT_02: ratePercent > 4.65. */
    boolean rule2RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("4.65")) > 0;
    }

    /** DISPUT_03: score > 29. */
    boolean rule3Score(Dispute dispute) {
        return dispute.getScore() > 29;
    }

    /** DISPUT_04: priority < 36. */
    boolean rule4Priority(Dispute dispute) {
        return dispute.getPriority() < 36;
    }

    /** DISPUT_05: attempts >= 34. */
    boolean rule5Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 34;
    }

    /** DISPUT_06: amount > 10000. */
    boolean rule6Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISPUT_07: feeAmount < 25000. */
    boolean rule7FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DISPUT_08: limitAmount > 2500. */
    boolean rule8LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DISPUT_09: term > 31. */
    boolean rule9Term(Dispute dispute) {
        return dispute.getTerm() > 31;
    }

    /** DISPUT_10: ratePercent >= 17.09. */
    boolean rule10RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("17.09")) >= 0;
    }

    /** DISPUT_11: score >= 36. */
    boolean rule11Score(Dispute dispute) {
        return dispute.getScore() >= 36;
    }

    /** DISPUT_12: priority > 23. */
    boolean rule12Priority(Dispute dispute) {
        return dispute.getPriority() > 23;
    }

    /** DISPUT_13: attempts > 36. */
    boolean rule13Attempts(Dispute dispute) {
        return dispute.getAttempts() > 36;
    }

    /** DISPUT_14: amount < 5000. */
    boolean rule14Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISPUT_15: feeAmount > 5000. */
    boolean rule15FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISPUT_16: limitAmount > 5000. */
    boolean rule16LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISPUT_17: term > 18. */
    boolean rule17Term(Dispute dispute) {
        return dispute.getTerm() > 18;
    }

    /** DISPUT_18: ratePercent > 15.14. */
    boolean rule18RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("15.14")) > 0;
    }

    /** DISPUT_19: score < 27. */
    boolean rule19Score(Dispute dispute) {
        return dispute.getScore() < 27;
    }

    /** DISPUT_20: priority > 29. */
    boolean rule20Priority(Dispute dispute) {
        return dispute.getPriority() > 29;
    }

    /** DISPUT_21: attempts > 35. */
    boolean rule21Attempts(Dispute dispute) {
        return dispute.getAttempts() > 35;
    }

    /** DISPUT_22: amount < 2500. */
    boolean rule22Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISPUT_23: feeAmount >= 5000. */
    boolean rule23FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DISPUT_24: limitAmount >= 5000. */
    boolean rule24LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DISPUT_25: term > 21. */
    boolean rule25Term(Dispute dispute) {
        return dispute.getTerm() > 21;
    }

    /** DISPUT_26: ratePercent >= 7.43. */
    boolean rule26RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("7.43")) >= 0;
    }

    /** DISPUT_27: score < 15. */
    boolean rule27Score(Dispute dispute) {
        return dispute.getScore() < 15;
    }

    /** DISPUT_28: priority >= 14. */
    boolean rule28Priority(Dispute dispute) {
        return dispute.getPriority() >= 14;
    }

    /** DISPUT_29: attempts > 30. */
    boolean rule29Attempts(Dispute dispute) {
        return dispute.getAttempts() > 30;
    }

    /** DISPUT_30: amount >= 25000. */
    boolean rule30Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISPUT_31: feeAmount >= 10000. */
    boolean rule31FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DISPUT_32: limitAmount > 10000. */
    boolean rule32LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISPUT_33: term < 27. */
    boolean rule33Term(Dispute dispute) {
        return dispute.getTerm() < 27;
    }

    /** DISPUT_34: ratePercent >= 10.17. */
    boolean rule34RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("10.17")) >= 0;
    }

    /** DISPUT_35: score > 34. */
    boolean rule35Score(Dispute dispute) {
        return dispute.getScore() > 34;
    }

    /** DISPUT_36: priority < 12. */
    boolean rule36Priority(Dispute dispute) {
        return dispute.getPriority() < 12;
    }

    /** DISPUT_37: attempts > 37. */
    boolean rule37Attempts(Dispute dispute) {
        return dispute.getAttempts() > 37;
    }

    /** DISPUT_38: amount < 5000. */
    boolean rule38Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISPUT_39: feeAmount > 25000. */
    boolean rule39FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISPUT_40: limitAmount < 250. */
    boolean rule40LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DISPUT_41: term >= 11. */
    boolean rule41Term(Dispute dispute) {
        return dispute.getTerm() >= 11;
    }

    /** DISPUT_42: ratePercent >= 0.59. */
    boolean rule42RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("0.59")) >= 0;
    }

    /** DISPUT_43: score > 34. */
    boolean rule43Score(Dispute dispute) {
        return dispute.getScore() > 34;
    }

    /** DISPUT_44: priority < 28. */
    boolean rule44Priority(Dispute dispute) {
        return dispute.getPriority() < 28;
    }

    /** DISPUT_45: attempts >= 21. */
    boolean rule45Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 21;
    }

    /** DISPUT_46: amount < 2500. */
    boolean rule46Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISPUT_47: feeAmount >= 500. */
    boolean rule47FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISPUT_48: limitAmount < 1000. */
    boolean rule48LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DISPUT_49: term > 22. */
    boolean rule49Term(Dispute dispute) {
        return dispute.getTerm() > 22;
    }

    /** DISPUT_50: ratePercent > 22.67. */
    boolean rule50RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("22.67")) > 0;
    }

    /** DISPUT_51: score > 6. */
    boolean rule51Score(Dispute dispute) {
        return dispute.getScore() > 6;
    }

    /** DISPUT_52: priority >= 39. */
    boolean rule52Priority(Dispute dispute) {
        return dispute.getPriority() >= 39;
    }

    /** DISPUT_53: attempts > 21. */
    boolean rule53Attempts(Dispute dispute) {
        return dispute.getAttempts() > 21;
    }

    /** DISPUT_54: amount >= 5000. */
    boolean rule54Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DISPUT_55: feeAmount > 500. */
    boolean rule55FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DISPUT_56: limitAmount < 1000. */
    boolean rule56LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DISPUT_57: term < 40. */
    boolean rule57Term(Dispute dispute) {
        return dispute.getTerm() < 40;
    }

    /** DISPUT_58: ratePercent > 20.52. */
    boolean rule58RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("20.52")) > 0;
    }

    /** DISPUT_59: score < 17. */
    boolean rule59Score(Dispute dispute) {
        return dispute.getScore() < 17;
    }

    /** DISPUT_60: priority < 35. */
    boolean rule60Priority(Dispute dispute) {
        return dispute.getPriority() < 35;
    }

    /** DISPUT_61: attempts < 30. */
    boolean rule61Attempts(Dispute dispute) {
        return dispute.getAttempts() < 30;
    }

    /** DISPUT_62: amount >= 10000. */
    boolean rule62Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DISPUT_63: feeAmount >= 5000. */
    boolean rule63FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DISPUT_64: limitAmount < 2500. */
    boolean rule64LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISPUT_65: term < 4. */
    boolean rule65Term(Dispute dispute) {
        return dispute.getTerm() < 4;
    }

    /** DISPUT_66: ratePercent >= 12.5. */
    boolean rule66RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("12.5")) >= 0;
    }

    /** DISPUT_67: score > 36. */
    boolean rule67Score(Dispute dispute) {
        return dispute.getScore() > 36;
    }

    /** DISPUT_68: priority > 2. */
    boolean rule68Priority(Dispute dispute) {
        return dispute.getPriority() > 2;
    }

    /** DISPUT_69: attempts > 22. */
    boolean rule69Attempts(Dispute dispute) {
        return dispute.getAttempts() > 22;
    }

    /** DISPUT_70: amount < 10000. */
    boolean rule70Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISPUT_71: feeAmount > 5000. */
    boolean rule71FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISPUT_72: limitAmount < 5000. */
    boolean rule72LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISPUT_73: term >= 27. */
    boolean rule73Term(Dispute dispute) {
        return dispute.getTerm() >= 27;
    }

    /** DISPUT_74: ratePercent >= 17.77. */
    boolean rule74RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("17.77")) >= 0;
    }

    /** DISPUT_75: score >= 29. */
    boolean rule75Score(Dispute dispute) {
        return dispute.getScore() >= 29;
    }

    /** DISPUT_76: priority >= 7. */
    boolean rule76Priority(Dispute dispute) {
        return dispute.getPriority() >= 7;
    }

    /** DISPUT_77: attempts > 29. */
    boolean rule77Attempts(Dispute dispute) {
        return dispute.getAttempts() > 29;
    }

    /** DISPUT_78: amount >= 1000. */
    boolean rule78Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISPUT_79: feeAmount >= 5000. */
    boolean rule79FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DISPUT_80: limitAmount < 10000. */
    boolean rule80LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISPUT_81: term > 21. */
    boolean rule81Term(Dispute dispute) {
        return dispute.getTerm() > 21;
    }

    /** DISPUT_82: ratePercent >= 17.64. */
    boolean rule82RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("17.64")) >= 0;
    }

    /** DISPUT_83: score < 9. */
    boolean rule83Score(Dispute dispute) {
        return dispute.getScore() < 9;
    }

    /** DISPUT_84: priority < 40. */
    boolean rule84Priority(Dispute dispute) {
        return dispute.getPriority() < 40;
    }

    /** DISPUT_85: attempts > 13. */
    boolean rule85Attempts(Dispute dispute) {
        return dispute.getAttempts() > 13;
    }

    /** DISPUT_86: amount < 5000. */
    boolean rule86Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISPUT_87: feeAmount < 500. */
    boolean rule87FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DISPUT_88: limitAmount > 500. */
    boolean rule88LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DISPUT_89: term > 33. */
    boolean rule89Term(Dispute dispute) {
        return dispute.getTerm() > 33;
    }

    /** DISPUT_90: ratePercent > 6.37. */
    boolean rule90RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("6.37")) > 0;
    }

    /** DISPUT_91: score < 8. */
    boolean rule91Score(Dispute dispute) {
        return dispute.getScore() < 8;
    }

    /** DISPUT_92: priority >= 31. */
    boolean rule92Priority(Dispute dispute) {
        return dispute.getPriority() >= 31;
    }

    /** DISPUT_93: attempts < 20. */
    boolean rule93Attempts(Dispute dispute) {
        return dispute.getAttempts() < 20;
    }

    /** DISPUT_94: amount >= 1000. */
    boolean rule94Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISPUT_95: feeAmount >= 25000. */
    boolean rule95FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISPUT_96: limitAmount >= 500. */
    boolean rule96LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISPUT_97: term < 37. */
    boolean rule97Term(Dispute dispute) {
        return dispute.getTerm() < 37;
    }
}

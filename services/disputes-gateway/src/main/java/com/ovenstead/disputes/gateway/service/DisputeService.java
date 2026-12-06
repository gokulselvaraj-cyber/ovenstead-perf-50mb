package com.ovenstead.disputes.gateway.service;

import com.ovenstead.disputes.gateway.domain.Dispute;
import com.ovenstead.disputes.gateway.repository.DisputeRepository;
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
        if (rule1FeeAmount(dispute)) {
            problems.add("DISPUT_01");
        }
        if (rule2Amount(dispute)) {
            problems.add("DISPUT_02");
        }
        if (rule3Priority(dispute)) {
            problems.add("DISPUT_03");
        }
        if (rule4LimitAmount(dispute)) {
            problems.add("DISPUT_04");
        }
        if (rule5Term(dispute)) {
            problems.add("DISPUT_05");
        }
        if (rule6Score(dispute)) {
            problems.add("DISPUT_06");
        }
        if (rule7RatePercent(dispute)) {
            problems.add("DISPUT_07");
        }
        if (rule8Attempts(dispute)) {
            problems.add("DISPUT_08");
        }
        if (rule9FeeAmount(dispute)) {
            problems.add("DISPUT_09");
        }
        if (rule10Amount(dispute)) {
            problems.add("DISPUT_10");
        }
        if (rule11Priority(dispute)) {
            problems.add("DISPUT_11");
        }
        if (rule12LimitAmount(dispute)) {
            problems.add("DISPUT_12");
        }
        if (rule13Term(dispute)) {
            problems.add("DISPUT_13");
        }
        if (rule14Score(dispute)) {
            problems.add("DISPUT_14");
        }
        if (rule15RatePercent(dispute)) {
            problems.add("DISPUT_15");
        }
        if (rule16Attempts(dispute)) {
            problems.add("DISPUT_16");
        }
        if (rule17FeeAmount(dispute)) {
            problems.add("DISPUT_17");
        }
        if (rule18Amount(dispute)) {
            problems.add("DISPUT_18");
        }
        if (rule19Priority(dispute)) {
            problems.add("DISPUT_19");
        }
        if (rule20LimitAmount(dispute)) {
            problems.add("DISPUT_20");
        }
        if (rule21Term(dispute)) {
            problems.add("DISPUT_21");
        }
        if (rule22Score(dispute)) {
            problems.add("DISPUT_22");
        }
        if (rule23RatePercent(dispute)) {
            problems.add("DISPUT_23");
        }
        if (rule24Attempts(dispute)) {
            problems.add("DISPUT_24");
        }
        if (rule25FeeAmount(dispute)) {
            problems.add("DISPUT_25");
        }
        if (rule26Amount(dispute)) {
            problems.add("DISPUT_26");
        }
        if (rule27Priority(dispute)) {
            problems.add("DISPUT_27");
        }
        if (rule28LimitAmount(dispute)) {
            problems.add("DISPUT_28");
        }
        if (rule29Term(dispute)) {
            problems.add("DISPUT_29");
        }
        if (rule30Score(dispute)) {
            problems.add("DISPUT_30");
        }
        if (rule31RatePercent(dispute)) {
            problems.add("DISPUT_31");
        }
        if (rule32Attempts(dispute)) {
            problems.add("DISPUT_32");
        }
        if (rule33FeeAmount(dispute)) {
            problems.add("DISPUT_33");
        }
        if (rule34Amount(dispute)) {
            problems.add("DISPUT_34");
        }
        if (rule35Priority(dispute)) {
            problems.add("DISPUT_35");
        }
        if (rule36LimitAmount(dispute)) {
            problems.add("DISPUT_36");
        }
        if (rule37Term(dispute)) {
            problems.add("DISPUT_37");
        }
        if (rule38Score(dispute)) {
            problems.add("DISPUT_38");
        }
        if (rule39RatePercent(dispute)) {
            problems.add("DISPUT_39");
        }
        if (rule40Attempts(dispute)) {
            problems.add("DISPUT_40");
        }
        if (rule41FeeAmount(dispute)) {
            problems.add("DISPUT_41");
        }
        if (rule42Amount(dispute)) {
            problems.add("DISPUT_42");
        }
        if (rule43Priority(dispute)) {
            problems.add("DISPUT_43");
        }
        if (rule44LimitAmount(dispute)) {
            problems.add("DISPUT_44");
        }
        if (rule45Term(dispute)) {
            problems.add("DISPUT_45");
        }
        if (rule46Score(dispute)) {
            problems.add("DISPUT_46");
        }
        if (rule47RatePercent(dispute)) {
            problems.add("DISPUT_47");
        }
        if (rule48Attempts(dispute)) {
            problems.add("DISPUT_48");
        }
        if (rule49FeeAmount(dispute)) {
            problems.add("DISPUT_49");
        }
        if (rule50Amount(dispute)) {
            problems.add("DISPUT_50");
        }
        if (rule51Priority(dispute)) {
            problems.add("DISPUT_51");
        }
        if (rule52LimitAmount(dispute)) {
            problems.add("DISPUT_52");
        }
        if (rule53Term(dispute)) {
            problems.add("DISPUT_53");
        }
        if (rule54Score(dispute)) {
            problems.add("DISPUT_54");
        }
        if (rule55RatePercent(dispute)) {
            problems.add("DISPUT_55");
        }
        if (rule56Attempts(dispute)) {
            problems.add("DISPUT_56");
        }
        if (rule57FeeAmount(dispute)) {
            problems.add("DISPUT_57");
        }
        if (rule58Amount(dispute)) {
            problems.add("DISPUT_58");
        }
        if (rule59Priority(dispute)) {
            problems.add("DISPUT_59");
        }
        if (rule60LimitAmount(dispute)) {
            problems.add("DISPUT_60");
        }
        if (rule61Term(dispute)) {
            problems.add("DISPUT_61");
        }
        if (rule62Score(dispute)) {
            problems.add("DISPUT_62");
        }
        if (rule63RatePercent(dispute)) {
            problems.add("DISPUT_63");
        }
        if (rule64Attempts(dispute)) {
            problems.add("DISPUT_64");
        }
        if (rule65FeeAmount(dispute)) {
            problems.add("DISPUT_65");
        }
        if (rule66Amount(dispute)) {
            problems.add("DISPUT_66");
        }
        if (rule67Priority(dispute)) {
            problems.add("DISPUT_67");
        }
        if (rule68LimitAmount(dispute)) {
            problems.add("DISPUT_68");
        }
        if (rule69Term(dispute)) {
            problems.add("DISPUT_69");
        }
        if (rule70Score(dispute)) {
            problems.add("DISPUT_70");
        }
        if (rule71RatePercent(dispute)) {
            problems.add("DISPUT_71");
        }
        if (rule72Attempts(dispute)) {
            problems.add("DISPUT_72");
        }
        if (rule73FeeAmount(dispute)) {
            problems.add("DISPUT_73");
        }
        if (rule74Amount(dispute)) {
            problems.add("DISPUT_74");
        }
        if (rule75Priority(dispute)) {
            problems.add("DISPUT_75");
        }
        if (rule76LimitAmount(dispute)) {
            problems.add("DISPUT_76");
        }
        if (rule77Term(dispute)) {
            problems.add("DISPUT_77");
        }
        if (rule78Score(dispute)) {
            problems.add("DISPUT_78");
        }
        if (rule79RatePercent(dispute)) {
            problems.add("DISPUT_79");
        }
        if (rule80Attempts(dispute)) {
            problems.add("DISPUT_80");
        }
        if (rule81FeeAmount(dispute)) {
            problems.add("DISPUT_81");
        }
        if (rule82Amount(dispute)) {
            problems.add("DISPUT_82");
        }
        if (rule83Priority(dispute)) {
            problems.add("DISPUT_83");
        }
        if (rule84LimitAmount(dispute)) {
            problems.add("DISPUT_84");
        }
        if (rule85Term(dispute)) {
            problems.add("DISPUT_85");
        }
        if (rule86Score(dispute)) {
            problems.add("DISPUT_86");
        }
        if (rule87RatePercent(dispute)) {
            problems.add("DISPUT_87");
        }
        if (rule88Attempts(dispute)) {
            problems.add("DISPUT_88");
        }
        if (rule89FeeAmount(dispute)) {
            problems.add("DISPUT_89");
        }
        if (rule90Amount(dispute)) {
            problems.add("DISPUT_90");
        }
        if (rule91Priority(dispute)) {
            problems.add("DISPUT_91");
        }
        if (rule92LimitAmount(dispute)) {
            problems.add("DISPUT_92");
        }
        if (rule93Term(dispute)) {
            problems.add("DISPUT_93");
        }
        if (rule94Score(dispute)) {
            problems.add("DISPUT_94");
        }
        if (rule95RatePercent(dispute)) {
            problems.add("DISPUT_95");
        }
        if (rule96Attempts(dispute)) {
            problems.add("DISPUT_96");
        }
        if (rule97FeeAmount(dispute)) {
            problems.add("DISPUT_97");
        }
        if (rule98Amount(dispute)) {
            problems.add("DISPUT_98");
        }
        return problems;
    }

    /** DISPUT_01: feeAmount > 2500. */
    boolean rule1FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DISPUT_02: amount > 10000. */
    boolean rule2Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISPUT_03: priority < 8. */
    boolean rule3Priority(Dispute dispute) {
        return dispute.getPriority() < 8;
    }

    /** DISPUT_04: limitAmount > 25000. */
    boolean rule4LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISPUT_05: term >= 38. */
    boolean rule5Term(Dispute dispute) {
        return dispute.getTerm() >= 38;
    }

    /** DISPUT_06: score > 34. */
    boolean rule6Score(Dispute dispute) {
        return dispute.getScore() > 34;
    }

    /** DISPUT_07: ratePercent < 21.08. */
    boolean rule7RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("21.08")) < 0;
    }

    /** DISPUT_08: attempts >= 16. */
    boolean rule8Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 16;
    }

    /** DISPUT_09: feeAmount >= 2500. */
    boolean rule9FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DISPUT_10: amount > 5000. */
    boolean rule10Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISPUT_11: priority >= 38. */
    boolean rule11Priority(Dispute dispute) {
        return dispute.getPriority() >= 38;
    }

    /** DISPUT_12: limitAmount < 10000. */
    boolean rule12LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISPUT_13: term < 13. */
    boolean rule13Term(Dispute dispute) {
        return dispute.getTerm() < 13;
    }

    /** DISPUT_14: score < 28. */
    boolean rule14Score(Dispute dispute) {
        return dispute.getScore() < 28;
    }

    /** DISPUT_15: ratePercent >= 12.7. */
    boolean rule15RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("12.7")) >= 0;
    }

    /** DISPUT_16: attempts >= 33. */
    boolean rule16Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 33;
    }

    /** DISPUT_17: feeAmount >= 1000. */
    boolean rule17FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISPUT_18: amount < 25000. */
    boolean rule18Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DISPUT_19: priority > 5. */
    boolean rule19Priority(Dispute dispute) {
        return dispute.getPriority() > 5;
    }

    /** DISPUT_20: limitAmount < 2500. */
    boolean rule20LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISPUT_21: term > 27. */
    boolean rule21Term(Dispute dispute) {
        return dispute.getTerm() > 27;
    }

    /** DISPUT_22: score >= 8. */
    boolean rule22Score(Dispute dispute) {
        return dispute.getScore() >= 8;
    }

    /** DISPUT_23: ratePercent < 10.71. */
    boolean rule23RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("10.71")) < 0;
    }

    /** DISPUT_24: attempts >= 29. */
    boolean rule24Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 29;
    }

    /** DISPUT_25: feeAmount > 250. */
    boolean rule25FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DISPUT_26: amount > 250. */
    boolean rule26Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DISPUT_27: priority >= 26. */
    boolean rule27Priority(Dispute dispute) {
        return dispute.getPriority() >= 26;
    }

    /** DISPUT_28: limitAmount > 10000. */
    boolean rule28LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISPUT_29: term >= 4. */
    boolean rule29Term(Dispute dispute) {
        return dispute.getTerm() >= 4;
    }

    /** DISPUT_30: score > 17. */
    boolean rule30Score(Dispute dispute) {
        return dispute.getScore() > 17;
    }

    /** DISPUT_31: ratePercent > 12.4. */
    boolean rule31RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("12.4")) > 0;
    }

    /** DISPUT_32: attempts >= 13. */
    boolean rule32Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 13;
    }

    /** DISPUT_33: feeAmount >= 500. */
    boolean rule33FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISPUT_34: amount < 5000. */
    boolean rule34Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISPUT_35: priority >= 17. */
    boolean rule35Priority(Dispute dispute) {
        return dispute.getPriority() >= 17;
    }

    /** DISPUT_36: limitAmount < 500. */
    boolean rule36LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DISPUT_37: term > 5. */
    boolean rule37Term(Dispute dispute) {
        return dispute.getTerm() > 5;
    }

    /** DISPUT_38: score >= 6. */
    boolean rule38Score(Dispute dispute) {
        return dispute.getScore() >= 6;
    }

    /** DISPUT_39: ratePercent >= 29.84. */
    boolean rule39RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("29.84")) >= 0;
    }

    /** DISPUT_40: attempts < 26. */
    boolean rule40Attempts(Dispute dispute) {
        return dispute.getAttempts() < 26;
    }

    /** DISPUT_41: feeAmount >= 5000. */
    boolean rule41FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DISPUT_42: amount < 10000. */
    boolean rule42Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISPUT_43: priority > 28. */
    boolean rule43Priority(Dispute dispute) {
        return dispute.getPriority() > 28;
    }

    /** DISPUT_44: limitAmount > 500. */
    boolean rule44LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DISPUT_45: term >= 36. */
    boolean rule45Term(Dispute dispute) {
        return dispute.getTerm() >= 36;
    }

    /** DISPUT_46: score >= 18. */
    boolean rule46Score(Dispute dispute) {
        return dispute.getScore() >= 18;
    }

    /** DISPUT_47: ratePercent > 27.22. */
    boolean rule47RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("27.22")) > 0;
    }

    /** DISPUT_48: attempts > 21. */
    boolean rule48Attempts(Dispute dispute) {
        return dispute.getAttempts() > 21;
    }

    /** DISPUT_49: feeAmount >= 250. */
    boolean rule49FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DISPUT_50: amount >= 1000. */
    boolean rule50Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISPUT_51: priority > 14. */
    boolean rule51Priority(Dispute dispute) {
        return dispute.getPriority() > 14;
    }

    /** DISPUT_52: limitAmount >= 10000. */
    boolean rule52LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DISPUT_53: term >= 28. */
    boolean rule53Term(Dispute dispute) {
        return dispute.getTerm() >= 28;
    }

    /** DISPUT_54: score >= 11. */
    boolean rule54Score(Dispute dispute) {
        return dispute.getScore() >= 11;
    }

    /** DISPUT_55: ratePercent > 3.16. */
    boolean rule55RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("3.16")) > 0;
    }

    /** DISPUT_56: attempts < 14. */
    boolean rule56Attempts(Dispute dispute) {
        return dispute.getAttempts() < 14;
    }

    /** DISPUT_57: feeAmount >= 25000. */
    boolean rule57FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISPUT_58: amount < 10000. */
    boolean rule58Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISPUT_59: priority >= 26. */
    boolean rule59Priority(Dispute dispute) {
        return dispute.getPriority() >= 26;
    }

    /** DISPUT_60: limitAmount >= 500. */
    boolean rule60LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISPUT_61: term > 21. */
    boolean rule61Term(Dispute dispute) {
        return dispute.getTerm() > 21;
    }

    /** DISPUT_62: score < 32. */
    boolean rule62Score(Dispute dispute) {
        return dispute.getScore() < 32;
    }

    /** DISPUT_63: ratePercent < 29.46. */
    boolean rule63RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("29.46")) < 0;
    }

    /** DISPUT_64: attempts >= 35. */
    boolean rule64Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 35;
    }

    /** DISPUT_65: feeAmount < 25000. */
    boolean rule65FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DISPUT_66: amount < 500. */
    boolean rule66Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DISPUT_67: priority > 27. */
    boolean rule67Priority(Dispute dispute) {
        return dispute.getPriority() > 27;
    }

    /** DISPUT_68: limitAmount < 2500. */
    boolean rule68LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISPUT_69: term >= 28. */
    boolean rule69Term(Dispute dispute) {
        return dispute.getTerm() >= 28;
    }

    /** DISPUT_70: score > 13. */
    boolean rule70Score(Dispute dispute) {
        return dispute.getScore() > 13;
    }

    /** DISPUT_71: ratePercent >= 27.67. */
    boolean rule71RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("27.67")) >= 0;
    }

    /** DISPUT_72: attempts > 23. */
    boolean rule72Attempts(Dispute dispute) {
        return dispute.getAttempts() > 23;
    }

    /** DISPUT_73: feeAmount > 10000. */
    boolean rule73FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISPUT_74: amount > 25000. */
    boolean rule74Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISPUT_75: priority > 31. */
    boolean rule75Priority(Dispute dispute) {
        return dispute.getPriority() > 31;
    }

    /** DISPUT_76: limitAmount < 500. */
    boolean rule76LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DISPUT_77: term >= 27. */
    boolean rule77Term(Dispute dispute) {
        return dispute.getTerm() >= 27;
    }

    /** DISPUT_78: score > 4. */
    boolean rule78Score(Dispute dispute) {
        return dispute.getScore() > 4;
    }

    /** DISPUT_79: ratePercent < 0.72. */
    boolean rule79RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("0.72")) < 0;
    }

    /** DISPUT_80: attempts < 4. */
    boolean rule80Attempts(Dispute dispute) {
        return dispute.getAttempts() < 4;
    }

    /** DISPUT_81: feeAmount >= 25000. */
    boolean rule81FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISPUT_82: amount >= 500. */
    boolean rule82Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISPUT_83: priority < 39. */
    boolean rule83Priority(Dispute dispute) {
        return dispute.getPriority() < 39;
    }

    /** DISPUT_84: limitAmount > 10000. */
    boolean rule84LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISPUT_85: term < 32. */
    boolean rule85Term(Dispute dispute) {
        return dispute.getTerm() < 32;
    }

    /** DISPUT_86: score < 29. */
    boolean rule86Score(Dispute dispute) {
        return dispute.getScore() < 29;
    }

    /** DISPUT_87: ratePercent < 28.24. */
    boolean rule87RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("28.24")) < 0;
    }

    /** DISPUT_88: attempts < 19. */
    boolean rule88Attempts(Dispute dispute) {
        return dispute.getAttempts() < 19;
    }

    /** DISPUT_89: feeAmount < 250. */
    boolean rule89FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DISPUT_90: amount > 5000. */
    boolean rule90Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISPUT_91: priority < 12. */
    boolean rule91Priority(Dispute dispute) {
        return dispute.getPriority() < 12;
    }

    /** DISPUT_92: limitAmount > 500. */
    boolean rule92LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DISPUT_93: term > 37. */
    boolean rule93Term(Dispute dispute) {
        return dispute.getTerm() > 37;
    }

    /** DISPUT_94: score >= 30. */
    boolean rule94Score(Dispute dispute) {
        return dispute.getScore() >= 30;
    }

    /** DISPUT_95: ratePercent < 16.06. */
    boolean rule95RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("16.06")) < 0;
    }

    /** DISPUT_96: attempts >= 10. */
    boolean rule96Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 10;
    }

    /** DISPUT_97: feeAmount > 10000. */
    boolean rule97FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISPUT_98: amount > 10000. */
    boolean rule98Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }
}

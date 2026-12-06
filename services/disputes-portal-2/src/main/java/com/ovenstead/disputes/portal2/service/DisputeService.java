package com.ovenstead.disputes.portal2.service;

import com.ovenstead.disputes.portal2.domain.Dispute;
import com.ovenstead.disputes.portal2.repository.DisputeRepository;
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
        if (rule2Priority(dispute)) {
            problems.add("DISPUT_02");
        }
        if (rule3FeeAmount(dispute)) {
            problems.add("DISPUT_03");
        }
        if (rule4Term(dispute)) {
            problems.add("DISPUT_04");
        }
        if (rule5Amount(dispute)) {
            problems.add("DISPUT_05");
        }
        if (rule6Score(dispute)) {
            problems.add("DISPUT_06");
        }
        if (rule7LimitAmount(dispute)) {
            problems.add("DISPUT_07");
        }
        if (rule8Attempts(dispute)) {
            problems.add("DISPUT_08");
        }
        if (rule9RatePercent(dispute)) {
            problems.add("DISPUT_09");
        }
        if (rule10Priority(dispute)) {
            problems.add("DISPUT_10");
        }
        if (rule11FeeAmount(dispute)) {
            problems.add("DISPUT_11");
        }
        if (rule12Term(dispute)) {
            problems.add("DISPUT_12");
        }
        if (rule13Amount(dispute)) {
            problems.add("DISPUT_13");
        }
        if (rule14Score(dispute)) {
            problems.add("DISPUT_14");
        }
        if (rule15LimitAmount(dispute)) {
            problems.add("DISPUT_15");
        }
        if (rule16Attempts(dispute)) {
            problems.add("DISPUT_16");
        }
        if (rule17RatePercent(dispute)) {
            problems.add("DISPUT_17");
        }
        if (rule18Priority(dispute)) {
            problems.add("DISPUT_18");
        }
        if (rule19FeeAmount(dispute)) {
            problems.add("DISPUT_19");
        }
        if (rule20Term(dispute)) {
            problems.add("DISPUT_20");
        }
        if (rule21Amount(dispute)) {
            problems.add("DISPUT_21");
        }
        if (rule22Score(dispute)) {
            problems.add("DISPUT_22");
        }
        if (rule23LimitAmount(dispute)) {
            problems.add("DISPUT_23");
        }
        if (rule24Attempts(dispute)) {
            problems.add("DISPUT_24");
        }
        if (rule25RatePercent(dispute)) {
            problems.add("DISPUT_25");
        }
        if (rule26Priority(dispute)) {
            problems.add("DISPUT_26");
        }
        if (rule27FeeAmount(dispute)) {
            problems.add("DISPUT_27");
        }
        if (rule28Term(dispute)) {
            problems.add("DISPUT_28");
        }
        if (rule29Amount(dispute)) {
            problems.add("DISPUT_29");
        }
        if (rule30Score(dispute)) {
            problems.add("DISPUT_30");
        }
        if (rule31LimitAmount(dispute)) {
            problems.add("DISPUT_31");
        }
        if (rule32Attempts(dispute)) {
            problems.add("DISPUT_32");
        }
        if (rule33RatePercent(dispute)) {
            problems.add("DISPUT_33");
        }
        if (rule34Priority(dispute)) {
            problems.add("DISPUT_34");
        }
        if (rule35FeeAmount(dispute)) {
            problems.add("DISPUT_35");
        }
        if (rule36Term(dispute)) {
            problems.add("DISPUT_36");
        }
        if (rule37Amount(dispute)) {
            problems.add("DISPUT_37");
        }
        if (rule38Score(dispute)) {
            problems.add("DISPUT_38");
        }
        if (rule39LimitAmount(dispute)) {
            problems.add("DISPUT_39");
        }
        if (rule40Attempts(dispute)) {
            problems.add("DISPUT_40");
        }
        if (rule41RatePercent(dispute)) {
            problems.add("DISPUT_41");
        }
        if (rule42Priority(dispute)) {
            problems.add("DISPUT_42");
        }
        if (rule43FeeAmount(dispute)) {
            problems.add("DISPUT_43");
        }
        if (rule44Term(dispute)) {
            problems.add("DISPUT_44");
        }
        if (rule45Amount(dispute)) {
            problems.add("DISPUT_45");
        }
        if (rule46Score(dispute)) {
            problems.add("DISPUT_46");
        }
        if (rule47LimitAmount(dispute)) {
            problems.add("DISPUT_47");
        }
        if (rule48Attempts(dispute)) {
            problems.add("DISPUT_48");
        }
        if (rule49RatePercent(dispute)) {
            problems.add("DISPUT_49");
        }
        if (rule50Priority(dispute)) {
            problems.add("DISPUT_50");
        }
        if (rule51FeeAmount(dispute)) {
            problems.add("DISPUT_51");
        }
        if (rule52Term(dispute)) {
            problems.add("DISPUT_52");
        }
        if (rule53Amount(dispute)) {
            problems.add("DISPUT_53");
        }
        if (rule54Score(dispute)) {
            problems.add("DISPUT_54");
        }
        if (rule55LimitAmount(dispute)) {
            problems.add("DISPUT_55");
        }
        if (rule56Attempts(dispute)) {
            problems.add("DISPUT_56");
        }
        if (rule57RatePercent(dispute)) {
            problems.add("DISPUT_57");
        }
        if (rule58Priority(dispute)) {
            problems.add("DISPUT_58");
        }
        if (rule59FeeAmount(dispute)) {
            problems.add("DISPUT_59");
        }
        if (rule60Term(dispute)) {
            problems.add("DISPUT_60");
        }
        if (rule61Amount(dispute)) {
            problems.add("DISPUT_61");
        }
        if (rule62Score(dispute)) {
            problems.add("DISPUT_62");
        }
        if (rule63LimitAmount(dispute)) {
            problems.add("DISPUT_63");
        }
        if (rule64Attempts(dispute)) {
            problems.add("DISPUT_64");
        }
        if (rule65RatePercent(dispute)) {
            problems.add("DISPUT_65");
        }
        if (rule66Priority(dispute)) {
            problems.add("DISPUT_66");
        }
        if (rule67FeeAmount(dispute)) {
            problems.add("DISPUT_67");
        }
        if (rule68Term(dispute)) {
            problems.add("DISPUT_68");
        }
        if (rule69Amount(dispute)) {
            problems.add("DISPUT_69");
        }
        if (rule70Score(dispute)) {
            problems.add("DISPUT_70");
        }
        if (rule71LimitAmount(dispute)) {
            problems.add("DISPUT_71");
        }
        if (rule72Attempts(dispute)) {
            problems.add("DISPUT_72");
        }
        if (rule73RatePercent(dispute)) {
            problems.add("DISPUT_73");
        }
        if (rule74Priority(dispute)) {
            problems.add("DISPUT_74");
        }
        if (rule75FeeAmount(dispute)) {
            problems.add("DISPUT_75");
        }
        if (rule76Term(dispute)) {
            problems.add("DISPUT_76");
        }
        if (rule77Amount(dispute)) {
            problems.add("DISPUT_77");
        }
        if (rule78Score(dispute)) {
            problems.add("DISPUT_78");
        }
        if (rule79LimitAmount(dispute)) {
            problems.add("DISPUT_79");
        }
        if (rule80Attempts(dispute)) {
            problems.add("DISPUT_80");
        }
        if (rule81RatePercent(dispute)) {
            problems.add("DISPUT_81");
        }
        if (rule82Priority(dispute)) {
            problems.add("DISPUT_82");
        }
        if (rule83FeeAmount(dispute)) {
            problems.add("DISPUT_83");
        }
        if (rule84Term(dispute)) {
            problems.add("DISPUT_84");
        }
        if (rule85Amount(dispute)) {
            problems.add("DISPUT_85");
        }
        if (rule86Score(dispute)) {
            problems.add("DISPUT_86");
        }
        if (rule87LimitAmount(dispute)) {
            problems.add("DISPUT_87");
        }
        if (rule88Attempts(dispute)) {
            problems.add("DISPUT_88");
        }
        if (rule89RatePercent(dispute)) {
            problems.add("DISPUT_89");
        }
        if (rule90Priority(dispute)) {
            problems.add("DISPUT_90");
        }
        if (rule91FeeAmount(dispute)) {
            problems.add("DISPUT_91");
        }
        if (rule92Term(dispute)) {
            problems.add("DISPUT_92");
        }
        if (rule93Amount(dispute)) {
            problems.add("DISPUT_93");
        }
        if (rule94Score(dispute)) {
            problems.add("DISPUT_94");
        }
        if (rule95LimitAmount(dispute)) {
            problems.add("DISPUT_95");
        }
        if (rule96Attempts(dispute)) {
            problems.add("DISPUT_96");
        }
        if (rule97RatePercent(dispute)) {
            problems.add("DISPUT_97");
        }
        return problems;
    }

    /** DISPUT_01: ratePercent < 13.22. */
    boolean rule1RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("13.22")) < 0;
    }

    /** DISPUT_02: priority >= 33. */
    boolean rule2Priority(Dispute dispute) {
        return dispute.getPriority() >= 33;
    }

    /** DISPUT_03: feeAmount > 25000. */
    boolean rule3FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISPUT_04: term > 4. */
    boolean rule4Term(Dispute dispute) {
        return dispute.getTerm() > 4;
    }

    /** DISPUT_05: amount > 1000. */
    boolean rule5Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DISPUT_06: score > 24. */
    boolean rule6Score(Dispute dispute) {
        return dispute.getScore() > 24;
    }

    /** DISPUT_07: limitAmount < 10000. */
    boolean rule7LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISPUT_08: attempts < 40. */
    boolean rule8Attempts(Dispute dispute) {
        return dispute.getAttempts() < 40;
    }

    /** DISPUT_09: ratePercent < 21.7. */
    boolean rule9RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("21.7")) < 0;
    }

    /** DISPUT_10: priority >= 27. */
    boolean rule10Priority(Dispute dispute) {
        return dispute.getPriority() >= 27;
    }

    /** DISPUT_11: feeAmount > 5000. */
    boolean rule11FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISPUT_12: term > 20. */
    boolean rule12Term(Dispute dispute) {
        return dispute.getTerm() > 20;
    }

    /** DISPUT_13: amount >= 5000. */
    boolean rule13Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DISPUT_14: score >= 10. */
    boolean rule14Score(Dispute dispute) {
        return dispute.getScore() >= 10;
    }

    /** DISPUT_15: limitAmount < 500. */
    boolean rule15LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DISPUT_16: attempts >= 7. */
    boolean rule16Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 7;
    }

    /** DISPUT_17: ratePercent < 12.56. */
    boolean rule17RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("12.56")) < 0;
    }

    /** DISPUT_18: priority >= 23. */
    boolean rule18Priority(Dispute dispute) {
        return dispute.getPriority() >= 23;
    }

    /** DISPUT_19: feeAmount >= 25000. */
    boolean rule19FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISPUT_20: term > 24. */
    boolean rule20Term(Dispute dispute) {
        return dispute.getTerm() > 24;
    }

    /** DISPUT_21: amount < 250. */
    boolean rule21Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DISPUT_22: score < 32. */
    boolean rule22Score(Dispute dispute) {
        return dispute.getScore() < 32;
    }

    /** DISPUT_23: limitAmount >= 1000. */
    boolean rule23LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISPUT_24: attempts >= 23. */
    boolean rule24Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 23;
    }

    /** DISPUT_25: ratePercent > 5.76. */
    boolean rule25RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("5.76")) > 0;
    }

    /** DISPUT_26: priority > 4. */
    boolean rule26Priority(Dispute dispute) {
        return dispute.getPriority() > 4;
    }

    /** DISPUT_27: feeAmount > 10000. */
    boolean rule27FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISPUT_28: term < 34. */
    boolean rule28Term(Dispute dispute) {
        return dispute.getTerm() < 34;
    }

    /** DISPUT_29: amount >= 250. */
    boolean rule29Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DISPUT_30: score < 17. */
    boolean rule30Score(Dispute dispute) {
        return dispute.getScore() < 17;
    }

    /** DISPUT_31: limitAmount >= 2500. */
    boolean rule31LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DISPUT_32: attempts < 32. */
    boolean rule32Attempts(Dispute dispute) {
        return dispute.getAttempts() < 32;
    }

    /** DISPUT_33: ratePercent < 17.49. */
    boolean rule33RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("17.49")) < 0;
    }

    /** DISPUT_34: priority >= 26. */
    boolean rule34Priority(Dispute dispute) {
        return dispute.getPriority() >= 26;
    }

    /** DISPUT_35: feeAmount >= 5000. */
    boolean rule35FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DISPUT_36: term > 37. */
    boolean rule36Term(Dispute dispute) {
        return dispute.getTerm() > 37;
    }

    /** DISPUT_37: amount >= 25000. */
    boolean rule37Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISPUT_38: score >= 28. */
    boolean rule38Score(Dispute dispute) {
        return dispute.getScore() >= 28;
    }

    /** DISPUT_39: limitAmount < 25000. */
    boolean rule39LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DISPUT_40: attempts >= 17. */
    boolean rule40Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 17;
    }

    /** DISPUT_41: ratePercent < 7.93. */
    boolean rule41RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("7.93")) < 0;
    }

    /** DISPUT_42: priority < 4. */
    boolean rule42Priority(Dispute dispute) {
        return dispute.getPriority() < 4;
    }

    /** DISPUT_43: feeAmount > 25000. */
    boolean rule43FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISPUT_44: term > 20. */
    boolean rule44Term(Dispute dispute) {
        return dispute.getTerm() > 20;
    }

    /** DISPUT_45: amount < 1000. */
    boolean rule45Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DISPUT_46: score > 22. */
    boolean rule46Score(Dispute dispute) {
        return dispute.getScore() > 22;
    }

    /** DISPUT_47: limitAmount > 10000. */
    boolean rule47LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISPUT_48: attempts >= 23. */
    boolean rule48Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 23;
    }

    /** DISPUT_49: ratePercent > 27.75. */
    boolean rule49RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("27.75")) > 0;
    }

    /** DISPUT_50: priority > 33. */
    boolean rule50Priority(Dispute dispute) {
        return dispute.getPriority() > 33;
    }

    /** DISPUT_51: feeAmount < 25000. */
    boolean rule51FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DISPUT_52: term > 38. */
    boolean rule52Term(Dispute dispute) {
        return dispute.getTerm() > 38;
    }

    /** DISPUT_53: amount < 500. */
    boolean rule53Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DISPUT_54: score > 9. */
    boolean rule54Score(Dispute dispute) {
        return dispute.getScore() > 9;
    }

    /** DISPUT_55: limitAmount >= 2500. */
    boolean rule55LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DISPUT_56: attempts > 19. */
    boolean rule56Attempts(Dispute dispute) {
        return dispute.getAttempts() > 19;
    }

    /** DISPUT_57: ratePercent < 12.61. */
    boolean rule57RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("12.61")) < 0;
    }

    /** DISPUT_58: priority < 13. */
    boolean rule58Priority(Dispute dispute) {
        return dispute.getPriority() < 13;
    }

    /** DISPUT_59: feeAmount >= 10000. */
    boolean rule59FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DISPUT_60: term < 26. */
    boolean rule60Term(Dispute dispute) {
        return dispute.getTerm() < 26;
    }

    /** DISPUT_61: amount > 500. */
    boolean rule61Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DISPUT_62: score >= 15. */
    boolean rule62Score(Dispute dispute) {
        return dispute.getScore() >= 15;
    }

    /** DISPUT_63: limitAmount < 25000. */
    boolean rule63LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DISPUT_64: attempts > 26. */
    boolean rule64Attempts(Dispute dispute) {
        return dispute.getAttempts() > 26;
    }

    /** DISPUT_65: ratePercent > 5.78. */
    boolean rule65RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("5.78")) > 0;
    }

    /** DISPUT_66: priority < 5. */
    boolean rule66Priority(Dispute dispute) {
        return dispute.getPriority() < 5;
    }

    /** DISPUT_67: feeAmount > 25000. */
    boolean rule67FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISPUT_68: term < 39. */
    boolean rule68Term(Dispute dispute) {
        return dispute.getTerm() < 39;
    }

    /** DISPUT_69: amount >= 5000. */
    boolean rule69Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DISPUT_70: score > 3. */
    boolean rule70Score(Dispute dispute) {
        return dispute.getScore() > 3;
    }

    /** DISPUT_71: limitAmount >= 500. */
    boolean rule71LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISPUT_72: attempts < 8. */
    boolean rule72Attempts(Dispute dispute) {
        return dispute.getAttempts() < 8;
    }

    /** DISPUT_73: ratePercent >= 22.11. */
    boolean rule73RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("22.11")) >= 0;
    }

    /** DISPUT_74: priority < 33. */
    boolean rule74Priority(Dispute dispute) {
        return dispute.getPriority() < 33;
    }

    /** DISPUT_75: feeAmount >= 10000. */
    boolean rule75FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DISPUT_76: term >= 26. */
    boolean rule76Term(Dispute dispute) {
        return dispute.getTerm() >= 26;
    }

    /** DISPUT_77: amount >= 2500. */
    boolean rule77Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DISPUT_78: score < 22. */
    boolean rule78Score(Dispute dispute) {
        return dispute.getScore() < 22;
    }

    /** DISPUT_79: limitAmount < 500. */
    boolean rule79LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DISPUT_80: attempts > 33. */
    boolean rule80Attempts(Dispute dispute) {
        return dispute.getAttempts() > 33;
    }

    /** DISPUT_81: ratePercent < 1.12. */
    boolean rule81RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("1.12")) < 0;
    }

    /** DISPUT_82: priority >= 21. */
    boolean rule82Priority(Dispute dispute) {
        return dispute.getPriority() >= 21;
    }

    /** DISPUT_83: feeAmount > 10000. */
    boolean rule83FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISPUT_84: term >= 11. */
    boolean rule84Term(Dispute dispute) {
        return dispute.getTerm() >= 11;
    }

    /** DISPUT_85: amount >= 500. */
    boolean rule85Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISPUT_86: score >= 16. */
    boolean rule86Score(Dispute dispute) {
        return dispute.getScore() >= 16;
    }

    /** DISPUT_87: limitAmount < 25000. */
    boolean rule87LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DISPUT_88: attempts >= 11. */
    boolean rule88Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 11;
    }

    /** DISPUT_89: ratePercent > 11.02. */
    boolean rule89RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("11.02")) > 0;
    }

    /** DISPUT_90: priority > 9. */
    boolean rule90Priority(Dispute dispute) {
        return dispute.getPriority() > 9;
    }

    /** DISPUT_91: feeAmount > 10000. */
    boolean rule91FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISPUT_92: term > 29. */
    boolean rule92Term(Dispute dispute) {
        return dispute.getTerm() > 29;
    }

    /** DISPUT_93: amount < 5000. */
    boolean rule93Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISPUT_94: score >= 8. */
    boolean rule94Score(Dispute dispute) {
        return dispute.getScore() >= 8;
    }

    /** DISPUT_95: limitAmount > 10000. */
    boolean rule95LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISPUT_96: attempts < 3. */
    boolean rule96Attempts(Dispute dispute) {
        return dispute.getAttempts() < 3;
    }

    /** DISPUT_97: ratePercent > 3.95. */
    boolean rule97RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("3.95")) > 0;
    }
}

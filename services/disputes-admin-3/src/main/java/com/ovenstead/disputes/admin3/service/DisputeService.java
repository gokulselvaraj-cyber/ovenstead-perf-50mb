package com.ovenstead.disputes.admin3.service;

import com.ovenstead.disputes.admin3.domain.Dispute;
import com.ovenstead.disputes.admin3.repository.DisputeRepository;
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
        if (rule1Priority(dispute)) {
            problems.add("DISPUT_01");
        }
        if (rule2RatePercent(dispute)) {
            problems.add("DISPUT_02");
        }
        if (rule3Attempts(dispute)) {
            problems.add("DISPUT_03");
        }
        if (rule4FeeAmount(dispute)) {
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
        if (rule8Term(dispute)) {
            problems.add("DISPUT_08");
        }
        if (rule9Priority(dispute)) {
            problems.add("DISPUT_09");
        }
        if (rule10RatePercent(dispute)) {
            problems.add("DISPUT_10");
        }
        if (rule11Attempts(dispute)) {
            problems.add("DISPUT_11");
        }
        if (rule12FeeAmount(dispute)) {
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
        if (rule16Term(dispute)) {
            problems.add("DISPUT_16");
        }
        if (rule17Priority(dispute)) {
            problems.add("DISPUT_17");
        }
        if (rule18RatePercent(dispute)) {
            problems.add("DISPUT_18");
        }
        if (rule19Attempts(dispute)) {
            problems.add("DISPUT_19");
        }
        if (rule20FeeAmount(dispute)) {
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
        if (rule24Term(dispute)) {
            problems.add("DISPUT_24");
        }
        if (rule25Priority(dispute)) {
            problems.add("DISPUT_25");
        }
        if (rule26RatePercent(dispute)) {
            problems.add("DISPUT_26");
        }
        if (rule27Attempts(dispute)) {
            problems.add("DISPUT_27");
        }
        if (rule28FeeAmount(dispute)) {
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
        if (rule32Term(dispute)) {
            problems.add("DISPUT_32");
        }
        if (rule33Priority(dispute)) {
            problems.add("DISPUT_33");
        }
        if (rule34RatePercent(dispute)) {
            problems.add("DISPUT_34");
        }
        if (rule35Attempts(dispute)) {
            problems.add("DISPUT_35");
        }
        if (rule36FeeAmount(dispute)) {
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
        if (rule40Term(dispute)) {
            problems.add("DISPUT_40");
        }
        if (rule41Priority(dispute)) {
            problems.add("DISPUT_41");
        }
        if (rule42RatePercent(dispute)) {
            problems.add("DISPUT_42");
        }
        if (rule43Attempts(dispute)) {
            problems.add("DISPUT_43");
        }
        if (rule44FeeAmount(dispute)) {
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
        if (rule48Term(dispute)) {
            problems.add("DISPUT_48");
        }
        if (rule49Priority(dispute)) {
            problems.add("DISPUT_49");
        }
        if (rule50RatePercent(dispute)) {
            problems.add("DISPUT_50");
        }
        if (rule51Attempts(dispute)) {
            problems.add("DISPUT_51");
        }
        if (rule52FeeAmount(dispute)) {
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
        if (rule56Term(dispute)) {
            problems.add("DISPUT_56");
        }
        if (rule57Priority(dispute)) {
            problems.add("DISPUT_57");
        }
        if (rule58RatePercent(dispute)) {
            problems.add("DISPUT_58");
        }
        if (rule59Attempts(dispute)) {
            problems.add("DISPUT_59");
        }
        if (rule60FeeAmount(dispute)) {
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
        if (rule64Term(dispute)) {
            problems.add("DISPUT_64");
        }
        if (rule65Priority(dispute)) {
            problems.add("DISPUT_65");
        }
        if (rule66RatePercent(dispute)) {
            problems.add("DISPUT_66");
        }
        if (rule67Attempts(dispute)) {
            problems.add("DISPUT_67");
        }
        if (rule68FeeAmount(dispute)) {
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
        if (rule72Term(dispute)) {
            problems.add("DISPUT_72");
        }
        if (rule73Priority(dispute)) {
            problems.add("DISPUT_73");
        }
        if (rule74RatePercent(dispute)) {
            problems.add("DISPUT_74");
        }
        if (rule75Attempts(dispute)) {
            problems.add("DISPUT_75");
        }
        if (rule76FeeAmount(dispute)) {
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
        if (rule80Term(dispute)) {
            problems.add("DISPUT_80");
        }
        if (rule81Priority(dispute)) {
            problems.add("DISPUT_81");
        }
        if (rule82RatePercent(dispute)) {
            problems.add("DISPUT_82");
        }
        if (rule83Attempts(dispute)) {
            problems.add("DISPUT_83");
        }
        if (rule84FeeAmount(dispute)) {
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
        if (rule88Term(dispute)) {
            problems.add("DISPUT_88");
        }
        if (rule89Priority(dispute)) {
            problems.add("DISPUT_89");
        }
        if (rule90RatePercent(dispute)) {
            problems.add("DISPUT_90");
        }
        if (rule91Attempts(dispute)) {
            problems.add("DISPUT_91");
        }
        if (rule92FeeAmount(dispute)) {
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
        if (rule96Term(dispute)) {
            problems.add("DISPUT_96");
        }
        if (rule97Priority(dispute)) {
            problems.add("DISPUT_97");
        }
        if (rule98RatePercent(dispute)) {
            problems.add("DISPUT_98");
        }
        return problems;
    }

    /** DISPUT_01: priority < 5. */
    boolean rule1Priority(Dispute dispute) {
        return dispute.getPriority() < 5;
    }

    /** DISPUT_02: ratePercent < 21.52. */
    boolean rule2RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("21.52")) < 0;
    }

    /** DISPUT_03: attempts > 18. */
    boolean rule3Attempts(Dispute dispute) {
        return dispute.getAttempts() > 18;
    }

    /** DISPUT_04: feeAmount > 10000. */
    boolean rule4FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISPUT_05: amount >= 10000. */
    boolean rule5Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DISPUT_06: score < 28. */
    boolean rule6Score(Dispute dispute) {
        return dispute.getScore() < 28;
    }

    /** DISPUT_07: limitAmount < 25000. */
    boolean rule7LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DISPUT_08: term < 18. */
    boolean rule8Term(Dispute dispute) {
        return dispute.getTerm() < 18;
    }

    /** DISPUT_09: priority > 16. */
    boolean rule9Priority(Dispute dispute) {
        return dispute.getPriority() > 16;
    }

    /** DISPUT_10: ratePercent >= 23.86. */
    boolean rule10RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("23.86")) >= 0;
    }

    /** DISPUT_11: attempts > 23. */
    boolean rule11Attempts(Dispute dispute) {
        return dispute.getAttempts() > 23;
    }

    /** DISPUT_12: feeAmount < 25000. */
    boolean rule12FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DISPUT_13: amount > 5000. */
    boolean rule13Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISPUT_14: score > 34. */
    boolean rule14Score(Dispute dispute) {
        return dispute.getScore() > 34;
    }

    /** DISPUT_15: limitAmount < 1000. */
    boolean rule15LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DISPUT_16: term > 32. */
    boolean rule16Term(Dispute dispute) {
        return dispute.getTerm() > 32;
    }

    /** DISPUT_17: priority > 8. */
    boolean rule17Priority(Dispute dispute) {
        return dispute.getPriority() > 8;
    }

    /** DISPUT_18: ratePercent >= 4.65. */
    boolean rule18RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("4.65")) >= 0;
    }

    /** DISPUT_19: attempts > 3. */
    boolean rule19Attempts(Dispute dispute) {
        return dispute.getAttempts() > 3;
    }

    /** DISPUT_20: feeAmount < 25000. */
    boolean rule20FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DISPUT_21: amount < 1000. */
    boolean rule21Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DISPUT_22: score >= 39. */
    boolean rule22Score(Dispute dispute) {
        return dispute.getScore() >= 39;
    }

    /** DISPUT_23: limitAmount > 2500. */
    boolean rule23LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DISPUT_24: term < 32. */
    boolean rule24Term(Dispute dispute) {
        return dispute.getTerm() < 32;
    }

    /** DISPUT_25: priority > 27. */
    boolean rule25Priority(Dispute dispute) {
        return dispute.getPriority() > 27;
    }

    /** DISPUT_26: ratePercent > 12.47. */
    boolean rule26RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("12.47")) > 0;
    }

    /** DISPUT_27: attempts >= 40. */
    boolean rule27Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 40;
    }

    /** DISPUT_28: feeAmount > 2500. */
    boolean rule28FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DISPUT_29: amount > 250. */
    boolean rule29Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DISPUT_30: score < 40. */
    boolean rule30Score(Dispute dispute) {
        return dispute.getScore() < 40;
    }

    /** DISPUT_31: limitAmount >= 250. */
    boolean rule31LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DISPUT_32: term < 26. */
    boolean rule32Term(Dispute dispute) {
        return dispute.getTerm() < 26;
    }

    /** DISPUT_33: priority >= 15. */
    boolean rule33Priority(Dispute dispute) {
        return dispute.getPriority() >= 15;
    }

    /** DISPUT_34: ratePercent >= 7.9. */
    boolean rule34RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("7.9")) >= 0;
    }

    /** DISPUT_35: attempts < 31. */
    boolean rule35Attempts(Dispute dispute) {
        return dispute.getAttempts() < 31;
    }

    /** DISPUT_36: feeAmount >= 25000. */
    boolean rule36FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISPUT_37: amount > 250. */
    boolean rule37Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DISPUT_38: score > 35. */
    boolean rule38Score(Dispute dispute) {
        return dispute.getScore() > 35;
    }

    /** DISPUT_39: limitAmount >= 10000. */
    boolean rule39LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DISPUT_40: term < 23. */
    boolean rule40Term(Dispute dispute) {
        return dispute.getTerm() < 23;
    }

    /** DISPUT_41: priority < 30. */
    boolean rule41Priority(Dispute dispute) {
        return dispute.getPriority() < 30;
    }

    /** DISPUT_42: ratePercent > 4.1. */
    boolean rule42RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("4.1")) > 0;
    }

    /** DISPUT_43: attempts > 2. */
    boolean rule43Attempts(Dispute dispute) {
        return dispute.getAttempts() > 2;
    }

    /** DISPUT_44: feeAmount >= 250. */
    boolean rule44FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DISPUT_45: amount < 2500. */
    boolean rule45Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISPUT_46: score > 27. */
    boolean rule46Score(Dispute dispute) {
        return dispute.getScore() > 27;
    }

    /** DISPUT_47: limitAmount >= 25000. */
    boolean rule47LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISPUT_48: term < 17. */
    boolean rule48Term(Dispute dispute) {
        return dispute.getTerm() < 17;
    }

    /** DISPUT_49: priority < 19. */
    boolean rule49Priority(Dispute dispute) {
        return dispute.getPriority() < 19;
    }

    /** DISPUT_50: ratePercent >= 25.3. */
    boolean rule50RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("25.3")) >= 0;
    }

    /** DISPUT_51: attempts < 17. */
    boolean rule51Attempts(Dispute dispute) {
        return dispute.getAttempts() < 17;
    }

    /** DISPUT_52: feeAmount < 5000. */
    boolean rule52FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISPUT_53: amount >= 1000. */
    boolean rule53Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISPUT_54: score < 38. */
    boolean rule54Score(Dispute dispute) {
        return dispute.getScore() < 38;
    }

    /** DISPUT_55: limitAmount >= 500. */
    boolean rule55LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISPUT_56: term < 15. */
    boolean rule56Term(Dispute dispute) {
        return dispute.getTerm() < 15;
    }

    /** DISPUT_57: priority >= 32. */
    boolean rule57Priority(Dispute dispute) {
        return dispute.getPriority() >= 32;
    }

    /** DISPUT_58: ratePercent < 4.89. */
    boolean rule58RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("4.89")) < 0;
    }

    /** DISPUT_59: attempts > 3. */
    boolean rule59Attempts(Dispute dispute) {
        return dispute.getAttempts() > 3;
    }

    /** DISPUT_60: feeAmount > 250. */
    boolean rule60FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DISPUT_61: amount >= 250. */
    boolean rule61Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DISPUT_62: score < 13. */
    boolean rule62Score(Dispute dispute) {
        return dispute.getScore() < 13;
    }

    /** DISPUT_63: limitAmount < 10000. */
    boolean rule63LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISPUT_64: term < 8. */
    boolean rule64Term(Dispute dispute) {
        return dispute.getTerm() < 8;
    }

    /** DISPUT_65: priority < 26. */
    boolean rule65Priority(Dispute dispute) {
        return dispute.getPriority() < 26;
    }

    /** DISPUT_66: ratePercent >= 7.07. */
    boolean rule66RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("7.07")) >= 0;
    }

    /** DISPUT_67: attempts >= 33. */
    boolean rule67Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 33;
    }

    /** DISPUT_68: feeAmount >= 250. */
    boolean rule68FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DISPUT_69: amount >= 2500. */
    boolean rule69Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DISPUT_70: score >= 38. */
    boolean rule70Score(Dispute dispute) {
        return dispute.getScore() >= 38;
    }

    /** DISPUT_71: limitAmount < 10000. */
    boolean rule71LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISPUT_72: term < 7. */
    boolean rule72Term(Dispute dispute) {
        return dispute.getTerm() < 7;
    }

    /** DISPUT_73: priority < 10. */
    boolean rule73Priority(Dispute dispute) {
        return dispute.getPriority() < 10;
    }

    /** DISPUT_74: ratePercent > 14.47. */
    boolean rule74RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("14.47")) > 0;
    }

    /** DISPUT_75: attempts < 25. */
    boolean rule75Attempts(Dispute dispute) {
        return dispute.getAttempts() < 25;
    }

    /** DISPUT_76: feeAmount > 500. */
    boolean rule76FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DISPUT_77: amount < 5000. */
    boolean rule77Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISPUT_78: score > 16. */
    boolean rule78Score(Dispute dispute) {
        return dispute.getScore() > 16;
    }

    /** DISPUT_79: limitAmount >= 2500. */
    boolean rule79LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DISPUT_80: term >= 31. */
    boolean rule80Term(Dispute dispute) {
        return dispute.getTerm() >= 31;
    }

    /** DISPUT_81: priority < 25. */
    boolean rule81Priority(Dispute dispute) {
        return dispute.getPriority() < 25;
    }

    /** DISPUT_82: ratePercent < 28.78. */
    boolean rule82RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("28.78")) < 0;
    }

    /** DISPUT_83: attempts < 30. */
    boolean rule83Attempts(Dispute dispute) {
        return dispute.getAttempts() < 30;
    }

    /** DISPUT_84: feeAmount < 500. */
    boolean rule84FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DISPUT_85: amount > 1000. */
    boolean rule85Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DISPUT_86: score >= 24. */
    boolean rule86Score(Dispute dispute) {
        return dispute.getScore() >= 24;
    }

    /** DISPUT_87: limitAmount >= 25000. */
    boolean rule87LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISPUT_88: term >= 4. */
    boolean rule88Term(Dispute dispute) {
        return dispute.getTerm() >= 4;
    }

    /** DISPUT_89: priority < 35. */
    boolean rule89Priority(Dispute dispute) {
        return dispute.getPriority() < 35;
    }

    /** DISPUT_90: ratePercent > 29.25. */
    boolean rule90RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("29.25")) > 0;
    }

    /** DISPUT_91: attempts >= 27. */
    boolean rule91Attempts(Dispute dispute) {
        return dispute.getAttempts() >= 27;
    }

    /** DISPUT_92: feeAmount >= 1000. */
    boolean rule92FeeAmount(Dispute dispute) {
        return dispute.getFeeAmount() != null && dispute.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISPUT_93: amount > 250. */
    boolean rule93Amount(Dispute dispute) {
        return dispute.getAmount() != null && dispute.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DISPUT_94: score >= 30. */
    boolean rule94Score(Dispute dispute) {
        return dispute.getScore() >= 30;
    }

    /** DISPUT_95: limitAmount > 10000. */
    boolean rule95LimitAmount(Dispute dispute) {
        return dispute.getLimitAmount() != null && dispute.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISPUT_96: term > 26. */
    boolean rule96Term(Dispute dispute) {
        return dispute.getTerm() > 26;
    }

    /** DISPUT_97: priority < 29. */
    boolean rule97Priority(Dispute dispute) {
        return dispute.getPriority() < 29;
    }

    /** DISPUT_98: ratePercent < 27.27. */
    boolean rule98RatePercent(Dispute dispute) {
        return dispute.getRatePercent() != null && dispute.getRatePercent().compareTo(new BigDecimal("27.27")) < 0;
    }
}

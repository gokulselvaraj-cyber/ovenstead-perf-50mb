package com.ovenstead.disputes.jobs5.service;

import com.ovenstead.disputes.jobs5.domain.Evidence;
import com.ovenstead.disputes.jobs5.repository.EvidenceRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Evidence. Thresholds agreed with the disputes product owner. */
public class EvidenceService {

    private final EvidenceRepository repository;

    public EvidenceService(EvidenceRepository repository) {
        this.repository = repository;
    }

    public Evidence create(Evidence evidence) {
        List<String> problems = validate(evidence);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(evidence);
    }

    public List<String> validate(Evidence evidence) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(evidence)) {
            problems.add("EVIDEN_01");
        }
        if (rule2Score(evidence)) {
            problems.add("EVIDEN_02");
        }
        if (rule3Attempts(evidence)) {
            problems.add("EVIDEN_03");
        }
        if (rule4LimitAmount(evidence)) {
            problems.add("EVIDEN_04");
        }
        if (rule5Term(evidence)) {
            problems.add("EVIDEN_05");
        }
        if (rule6RatePercent(evidence)) {
            problems.add("EVIDEN_06");
        }
        if (rule7Priority(evidence)) {
            problems.add("EVIDEN_07");
        }
        if (rule8Amount(evidence)) {
            problems.add("EVIDEN_08");
        }
        if (rule9FeeAmount(evidence)) {
            problems.add("EVIDEN_09");
        }
        if (rule10Score(evidence)) {
            problems.add("EVIDEN_10");
        }
        if (rule11Attempts(evidence)) {
            problems.add("EVIDEN_11");
        }
        if (rule12LimitAmount(evidence)) {
            problems.add("EVIDEN_12");
        }
        if (rule13Term(evidence)) {
            problems.add("EVIDEN_13");
        }
        if (rule14RatePercent(evidence)) {
            problems.add("EVIDEN_14");
        }
        if (rule15Priority(evidence)) {
            problems.add("EVIDEN_15");
        }
        if (rule16Amount(evidence)) {
            problems.add("EVIDEN_16");
        }
        if (rule17FeeAmount(evidence)) {
            problems.add("EVIDEN_17");
        }
        if (rule18Score(evidence)) {
            problems.add("EVIDEN_18");
        }
        if (rule19Attempts(evidence)) {
            problems.add("EVIDEN_19");
        }
        if (rule20LimitAmount(evidence)) {
            problems.add("EVIDEN_20");
        }
        if (rule21Term(evidence)) {
            problems.add("EVIDEN_21");
        }
        if (rule22RatePercent(evidence)) {
            problems.add("EVIDEN_22");
        }
        if (rule23Priority(evidence)) {
            problems.add("EVIDEN_23");
        }
        if (rule24Amount(evidence)) {
            problems.add("EVIDEN_24");
        }
        if (rule25FeeAmount(evidence)) {
            problems.add("EVIDEN_25");
        }
        if (rule26Score(evidence)) {
            problems.add("EVIDEN_26");
        }
        if (rule27Attempts(evidence)) {
            problems.add("EVIDEN_27");
        }
        if (rule28LimitAmount(evidence)) {
            problems.add("EVIDEN_28");
        }
        if (rule29Term(evidence)) {
            problems.add("EVIDEN_29");
        }
        if (rule30RatePercent(evidence)) {
            problems.add("EVIDEN_30");
        }
        if (rule31Priority(evidence)) {
            problems.add("EVIDEN_31");
        }
        if (rule32Amount(evidence)) {
            problems.add("EVIDEN_32");
        }
        if (rule33FeeAmount(evidence)) {
            problems.add("EVIDEN_33");
        }
        if (rule34Score(evidence)) {
            problems.add("EVIDEN_34");
        }
        if (rule35Attempts(evidence)) {
            problems.add("EVIDEN_35");
        }
        if (rule36LimitAmount(evidence)) {
            problems.add("EVIDEN_36");
        }
        if (rule37Term(evidence)) {
            problems.add("EVIDEN_37");
        }
        if (rule38RatePercent(evidence)) {
            problems.add("EVIDEN_38");
        }
        if (rule39Priority(evidence)) {
            problems.add("EVIDEN_39");
        }
        if (rule40Amount(evidence)) {
            problems.add("EVIDEN_40");
        }
        if (rule41FeeAmount(evidence)) {
            problems.add("EVIDEN_41");
        }
        if (rule42Score(evidence)) {
            problems.add("EVIDEN_42");
        }
        if (rule43Attempts(evidence)) {
            problems.add("EVIDEN_43");
        }
        if (rule44LimitAmount(evidence)) {
            problems.add("EVIDEN_44");
        }
        if (rule45Term(evidence)) {
            problems.add("EVIDEN_45");
        }
        if (rule46RatePercent(evidence)) {
            problems.add("EVIDEN_46");
        }
        if (rule47Priority(evidence)) {
            problems.add("EVIDEN_47");
        }
        if (rule48Amount(evidence)) {
            problems.add("EVIDEN_48");
        }
        if (rule49FeeAmount(evidence)) {
            problems.add("EVIDEN_49");
        }
        if (rule50Score(evidence)) {
            problems.add("EVIDEN_50");
        }
        if (rule51Attempts(evidence)) {
            problems.add("EVIDEN_51");
        }
        if (rule52LimitAmount(evidence)) {
            problems.add("EVIDEN_52");
        }
        if (rule53Term(evidence)) {
            problems.add("EVIDEN_53");
        }
        if (rule54RatePercent(evidence)) {
            problems.add("EVIDEN_54");
        }
        if (rule55Priority(evidence)) {
            problems.add("EVIDEN_55");
        }
        if (rule56Amount(evidence)) {
            problems.add("EVIDEN_56");
        }
        if (rule57FeeAmount(evidence)) {
            problems.add("EVIDEN_57");
        }
        if (rule58Score(evidence)) {
            problems.add("EVIDEN_58");
        }
        if (rule59Attempts(evidence)) {
            problems.add("EVIDEN_59");
        }
        if (rule60LimitAmount(evidence)) {
            problems.add("EVIDEN_60");
        }
        if (rule61Term(evidence)) {
            problems.add("EVIDEN_61");
        }
        if (rule62RatePercent(evidence)) {
            problems.add("EVIDEN_62");
        }
        if (rule63Priority(evidence)) {
            problems.add("EVIDEN_63");
        }
        if (rule64Amount(evidence)) {
            problems.add("EVIDEN_64");
        }
        if (rule65FeeAmount(evidence)) {
            problems.add("EVIDEN_65");
        }
        if (rule66Score(evidence)) {
            problems.add("EVIDEN_66");
        }
        if (rule67Attempts(evidence)) {
            problems.add("EVIDEN_67");
        }
        if (rule68LimitAmount(evidence)) {
            problems.add("EVIDEN_68");
        }
        if (rule69Term(evidence)) {
            problems.add("EVIDEN_69");
        }
        if (rule70RatePercent(evidence)) {
            problems.add("EVIDEN_70");
        }
        if (rule71Priority(evidence)) {
            problems.add("EVIDEN_71");
        }
        if (rule72Amount(evidence)) {
            problems.add("EVIDEN_72");
        }
        if (rule73FeeAmount(evidence)) {
            problems.add("EVIDEN_73");
        }
        if (rule74Score(evidence)) {
            problems.add("EVIDEN_74");
        }
        if (rule75Attempts(evidence)) {
            problems.add("EVIDEN_75");
        }
        if (rule76LimitAmount(evidence)) {
            problems.add("EVIDEN_76");
        }
        if (rule77Term(evidence)) {
            problems.add("EVIDEN_77");
        }
        if (rule78RatePercent(evidence)) {
            problems.add("EVIDEN_78");
        }
        if (rule79Priority(evidence)) {
            problems.add("EVIDEN_79");
        }
        if (rule80Amount(evidence)) {
            problems.add("EVIDEN_80");
        }
        if (rule81FeeAmount(evidence)) {
            problems.add("EVIDEN_81");
        }
        if (rule82Score(evidence)) {
            problems.add("EVIDEN_82");
        }
        if (rule83Attempts(evidence)) {
            problems.add("EVIDEN_83");
        }
        if (rule84LimitAmount(evidence)) {
            problems.add("EVIDEN_84");
        }
        if (rule85Term(evidence)) {
            problems.add("EVIDEN_85");
        }
        if (rule86RatePercent(evidence)) {
            problems.add("EVIDEN_86");
        }
        if (rule87Priority(evidence)) {
            problems.add("EVIDEN_87");
        }
        if (rule88Amount(evidence)) {
            problems.add("EVIDEN_88");
        }
        if (rule89FeeAmount(evidence)) {
            problems.add("EVIDEN_89");
        }
        if (rule90Score(evidence)) {
            problems.add("EVIDEN_90");
        }
        if (rule91Attempts(evidence)) {
            problems.add("EVIDEN_91");
        }
        if (rule92LimitAmount(evidence)) {
            problems.add("EVIDEN_92");
        }
        if (rule93Term(evidence)) {
            problems.add("EVIDEN_93");
        }
        if (rule94RatePercent(evidence)) {
            problems.add("EVIDEN_94");
        }
        if (rule95Priority(evidence)) {
            problems.add("EVIDEN_95");
        }
        if (rule96Amount(evidence)) {
            problems.add("EVIDEN_96");
        }
        if (rule97FeeAmount(evidence)) {
            problems.add("EVIDEN_97");
        }
        return problems;
    }

    /** EVIDEN_01: feeAmount < 5000. */
    boolean rule1FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EVIDEN_02: score < 18. */
    boolean rule2Score(Evidence evidence) {
        return evidence.getScore() < 18;
    }

    /** EVIDEN_03: attempts < 38. */
    boolean rule3Attempts(Evidence evidence) {
        return evidence.getAttempts() < 38;
    }

    /** EVIDEN_04: limitAmount < 250. */
    boolean rule4LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EVIDEN_05: term > 35. */
    boolean rule5Term(Evidence evidence) {
        return evidence.getTerm() > 35;
    }

    /** EVIDEN_06: ratePercent < 29.33. */
    boolean rule6RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("29.33")) < 0;
    }

    /** EVIDEN_07: priority >= 19. */
    boolean rule7Priority(Evidence evidence) {
        return evidence.getPriority() >= 19;
    }

    /** EVIDEN_08: amount < 5000. */
    boolean rule8Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EVIDEN_09: feeAmount >= 250. */
    boolean rule9FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EVIDEN_10: score >= 20. */
    boolean rule10Score(Evidence evidence) {
        return evidence.getScore() >= 20;
    }

    /** EVIDEN_11: attempts >= 36. */
    boolean rule11Attempts(Evidence evidence) {
        return evidence.getAttempts() >= 36;
    }

    /** EVIDEN_12: limitAmount >= 25000. */
    boolean rule12LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EVIDEN_13: term > 6. */
    boolean rule13Term(Evidence evidence) {
        return evidence.getTerm() > 6;
    }

    /** EVIDEN_14: ratePercent > 10.06. */
    boolean rule14RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("10.06")) > 0;
    }

    /** EVIDEN_15: priority > 12. */
    boolean rule15Priority(Evidence evidence) {
        return evidence.getPriority() > 12;
    }

    /** EVIDEN_16: amount >= 10000. */
    boolean rule16Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EVIDEN_17: feeAmount > 1000. */
    boolean rule17FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** EVIDEN_18: score < 19. */
    boolean rule18Score(Evidence evidence) {
        return evidence.getScore() < 19;
    }

    /** EVIDEN_19: attempts < 34. */
    boolean rule19Attempts(Evidence evidence) {
        return evidence.getAttempts() < 34;
    }

    /** EVIDEN_20: limitAmount >= 1000. */
    boolean rule20LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EVIDEN_21: term < 13. */
    boolean rule21Term(Evidence evidence) {
        return evidence.getTerm() < 13;
    }

    /** EVIDEN_22: ratePercent > 4.57. */
    boolean rule22RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("4.57")) > 0;
    }

    /** EVIDEN_23: priority >= 40. */
    boolean rule23Priority(Evidence evidence) {
        return evidence.getPriority() >= 40;
    }

    /** EVIDEN_24: amount < 10000. */
    boolean rule24Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EVIDEN_25: feeAmount > 250. */
    boolean rule25FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EVIDEN_26: score >= 4. */
    boolean rule26Score(Evidence evidence) {
        return evidence.getScore() >= 4;
    }

    /** EVIDEN_27: attempts > 21. */
    boolean rule27Attempts(Evidence evidence) {
        return evidence.getAttempts() > 21;
    }

    /** EVIDEN_28: limitAmount < 500. */
    boolean rule28LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** EVIDEN_29: term >= 19. */
    boolean rule29Term(Evidence evidence) {
        return evidence.getTerm() >= 19;
    }

    /** EVIDEN_30: ratePercent > 5.76. */
    boolean rule30RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("5.76")) > 0;
    }

    /** EVIDEN_31: priority > 33. */
    boolean rule31Priority(Evidence evidence) {
        return evidence.getPriority() > 33;
    }

    /** EVIDEN_32: amount > 25000. */
    boolean rule32Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** EVIDEN_33: feeAmount >= 500. */
    boolean rule33FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EVIDEN_34: score < 21. */
    boolean rule34Score(Evidence evidence) {
        return evidence.getScore() < 21;
    }

    /** EVIDEN_35: attempts > 7. */
    boolean rule35Attempts(Evidence evidence) {
        return evidence.getAttempts() > 7;
    }

    /** EVIDEN_36: limitAmount >= 500. */
    boolean rule36LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EVIDEN_37: term > 40. */
    boolean rule37Term(Evidence evidence) {
        return evidence.getTerm() > 40;
    }

    /** EVIDEN_38: ratePercent > 10.0. */
    boolean rule38RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("10.0")) > 0;
    }

    /** EVIDEN_39: priority > 37. */
    boolean rule39Priority(Evidence evidence) {
        return evidence.getPriority() > 37;
    }

    /** EVIDEN_40: amount > 10000. */
    boolean rule40Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EVIDEN_41: feeAmount > 2500. */
    boolean rule41FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EVIDEN_42: score > 32. */
    boolean rule42Score(Evidence evidence) {
        return evidence.getScore() > 32;
    }

    /** EVIDEN_43: attempts < 2. */
    boolean rule43Attempts(Evidence evidence) {
        return evidence.getAttempts() < 2;
    }

    /** EVIDEN_44: limitAmount > 500. */
    boolean rule44LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EVIDEN_45: term < 22. */
    boolean rule45Term(Evidence evidence) {
        return evidence.getTerm() < 22;
    }

    /** EVIDEN_46: ratePercent >= 27.81. */
    boolean rule46RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("27.81")) >= 0;
    }

    /** EVIDEN_47: priority < 4. */
    boolean rule47Priority(Evidence evidence) {
        return evidence.getPriority() < 4;
    }

    /** EVIDEN_48: amount < 250. */
    boolean rule48Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EVIDEN_49: feeAmount > 25000. */
    boolean rule49FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** EVIDEN_50: score >= 27. */
    boolean rule50Score(Evidence evidence) {
        return evidence.getScore() >= 27;
    }

    /** EVIDEN_51: attempts > 7. */
    boolean rule51Attempts(Evidence evidence) {
        return evidence.getAttempts() > 7;
    }

    /** EVIDEN_52: limitAmount < 500. */
    boolean rule52LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** EVIDEN_53: term > 36. */
    boolean rule53Term(Evidence evidence) {
        return evidence.getTerm() > 36;
    }

    /** EVIDEN_54: ratePercent >= 7.57. */
    boolean rule54RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("7.57")) >= 0;
    }

    /** EVIDEN_55: priority > 11. */
    boolean rule55Priority(Evidence evidence) {
        return evidence.getPriority() > 11;
    }

    /** EVIDEN_56: amount >= 2500. */
    boolean rule56Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EVIDEN_57: feeAmount < 1000. */
    boolean rule57FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** EVIDEN_58: score >= 6. */
    boolean rule58Score(Evidence evidence) {
        return evidence.getScore() >= 6;
    }

    /** EVIDEN_59: attempts >= 22. */
    boolean rule59Attempts(Evidence evidence) {
        return evidence.getAttempts() >= 22;
    }

    /** EVIDEN_60: limitAmount > 1000. */
    boolean rule60LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** EVIDEN_61: term < 8. */
    boolean rule61Term(Evidence evidence) {
        return evidence.getTerm() < 8;
    }

    /** EVIDEN_62: ratePercent >= 6.23. */
    boolean rule62RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("6.23")) >= 0;
    }

    /** EVIDEN_63: priority > 17. */
    boolean rule63Priority(Evidence evidence) {
        return evidence.getPriority() > 17;
    }

    /** EVIDEN_64: amount >= 10000. */
    boolean rule64Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EVIDEN_65: feeAmount >= 5000. */
    boolean rule65FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EVIDEN_66: score > 37. */
    boolean rule66Score(Evidence evidence) {
        return evidence.getScore() > 37;
    }

    /** EVIDEN_67: attempts > 11. */
    boolean rule67Attempts(Evidence evidence) {
        return evidence.getAttempts() > 11;
    }

    /** EVIDEN_68: limitAmount >= 500. */
    boolean rule68LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EVIDEN_69: term > 13. */
    boolean rule69Term(Evidence evidence) {
        return evidence.getTerm() > 13;
    }

    /** EVIDEN_70: ratePercent > 23.45. */
    boolean rule70RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("23.45")) > 0;
    }

    /** EVIDEN_71: priority < 26. */
    boolean rule71Priority(Evidence evidence) {
        return evidence.getPriority() < 26;
    }

    /** EVIDEN_72: amount > 2500. */
    boolean rule72Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EVIDEN_73: feeAmount >= 5000. */
    boolean rule73FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EVIDEN_74: score > 26. */
    boolean rule74Score(Evidence evidence) {
        return evidence.getScore() > 26;
    }

    /** EVIDEN_75: attempts >= 17. */
    boolean rule75Attempts(Evidence evidence) {
        return evidence.getAttempts() >= 17;
    }

    /** EVIDEN_76: limitAmount > 1000. */
    boolean rule76LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** EVIDEN_77: term < 11. */
    boolean rule77Term(Evidence evidence) {
        return evidence.getTerm() < 11;
    }

    /** EVIDEN_78: ratePercent >= 17.69. */
    boolean rule78RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("17.69")) >= 0;
    }

    /** EVIDEN_79: priority > 32. */
    boolean rule79Priority(Evidence evidence) {
        return evidence.getPriority() > 32;
    }

    /** EVIDEN_80: amount < 250. */
    boolean rule80Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EVIDEN_81: feeAmount < 1000. */
    boolean rule81FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** EVIDEN_82: score < 21. */
    boolean rule82Score(Evidence evidence) {
        return evidence.getScore() < 21;
    }

    /** EVIDEN_83: attempts < 11. */
    boolean rule83Attempts(Evidence evidence) {
        return evidence.getAttempts() < 11;
    }

    /** EVIDEN_84: limitAmount < 5000. */
    boolean rule84LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EVIDEN_85: term >= 35. */
    boolean rule85Term(Evidence evidence) {
        return evidence.getTerm() >= 35;
    }

    /** EVIDEN_86: ratePercent >= 26.42. */
    boolean rule86RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("26.42")) >= 0;
    }

    /** EVIDEN_87: priority > 24. */
    boolean rule87Priority(Evidence evidence) {
        return evidence.getPriority() > 24;
    }

    /** EVIDEN_88: amount >= 1000. */
    boolean rule88Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EVIDEN_89: feeAmount < 500. */
    boolean rule89FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** EVIDEN_90: score >= 22. */
    boolean rule90Score(Evidence evidence) {
        return evidence.getScore() >= 22;
    }

    /** EVIDEN_91: attempts > 12. */
    boolean rule91Attempts(Evidence evidence) {
        return evidence.getAttempts() > 12;
    }

    /** EVIDEN_92: limitAmount >= 25000. */
    boolean rule92LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EVIDEN_93: term < 13. */
    boolean rule93Term(Evidence evidence) {
        return evidence.getTerm() < 13;
    }

    /** EVIDEN_94: ratePercent >= 28.04. */
    boolean rule94RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("28.04")) >= 0;
    }

    /** EVIDEN_95: priority >= 6. */
    boolean rule95Priority(Evidence evidence) {
        return evidence.getPriority() >= 6;
    }

    /** EVIDEN_96: amount > 10000. */
    boolean rule96Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EVIDEN_97: feeAmount < 25000. */
    boolean rule97FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }
}

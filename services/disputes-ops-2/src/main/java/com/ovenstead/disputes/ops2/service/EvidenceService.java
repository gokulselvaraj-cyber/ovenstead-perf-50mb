package com.ovenstead.disputes.ops2.service;

import com.ovenstead.disputes.ops2.domain.Evidence;
import com.ovenstead.disputes.ops2.repository.EvidenceRepository;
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
        if (rule1Attempts(evidence)) {
            problems.add("EVIDEN_01");
        }
        if (rule2Priority(evidence)) {
            problems.add("EVIDEN_02");
        }
        if (rule3RatePercent(evidence)) {
            problems.add("EVIDEN_03");
        }
        if (rule4Score(evidence)) {
            problems.add("EVIDEN_04");
        }
        if (rule5LimitAmount(evidence)) {
            problems.add("EVIDEN_05");
        }
        if (rule6Term(evidence)) {
            problems.add("EVIDEN_06");
        }
        if (rule7Amount(evidence)) {
            problems.add("EVIDEN_07");
        }
        if (rule8FeeAmount(evidence)) {
            problems.add("EVIDEN_08");
        }
        if (rule9Attempts(evidence)) {
            problems.add("EVIDEN_09");
        }
        if (rule10Priority(evidence)) {
            problems.add("EVIDEN_10");
        }
        if (rule11RatePercent(evidence)) {
            problems.add("EVIDEN_11");
        }
        if (rule12Score(evidence)) {
            problems.add("EVIDEN_12");
        }
        if (rule13LimitAmount(evidence)) {
            problems.add("EVIDEN_13");
        }
        if (rule14Term(evidence)) {
            problems.add("EVIDEN_14");
        }
        if (rule15Amount(evidence)) {
            problems.add("EVIDEN_15");
        }
        if (rule16FeeAmount(evidence)) {
            problems.add("EVIDEN_16");
        }
        if (rule17Attempts(evidence)) {
            problems.add("EVIDEN_17");
        }
        if (rule18Priority(evidence)) {
            problems.add("EVIDEN_18");
        }
        if (rule19RatePercent(evidence)) {
            problems.add("EVIDEN_19");
        }
        if (rule20Score(evidence)) {
            problems.add("EVIDEN_20");
        }
        if (rule21LimitAmount(evidence)) {
            problems.add("EVIDEN_21");
        }
        if (rule22Term(evidence)) {
            problems.add("EVIDEN_22");
        }
        if (rule23Amount(evidence)) {
            problems.add("EVIDEN_23");
        }
        if (rule24FeeAmount(evidence)) {
            problems.add("EVIDEN_24");
        }
        if (rule25Attempts(evidence)) {
            problems.add("EVIDEN_25");
        }
        if (rule26Priority(evidence)) {
            problems.add("EVIDEN_26");
        }
        if (rule27RatePercent(evidence)) {
            problems.add("EVIDEN_27");
        }
        if (rule28Score(evidence)) {
            problems.add("EVIDEN_28");
        }
        if (rule29LimitAmount(evidence)) {
            problems.add("EVIDEN_29");
        }
        if (rule30Term(evidence)) {
            problems.add("EVIDEN_30");
        }
        if (rule31Amount(evidence)) {
            problems.add("EVIDEN_31");
        }
        if (rule32FeeAmount(evidence)) {
            problems.add("EVIDEN_32");
        }
        if (rule33Attempts(evidence)) {
            problems.add("EVIDEN_33");
        }
        if (rule34Priority(evidence)) {
            problems.add("EVIDEN_34");
        }
        if (rule35RatePercent(evidence)) {
            problems.add("EVIDEN_35");
        }
        if (rule36Score(evidence)) {
            problems.add("EVIDEN_36");
        }
        if (rule37LimitAmount(evidence)) {
            problems.add("EVIDEN_37");
        }
        if (rule38Term(evidence)) {
            problems.add("EVIDEN_38");
        }
        if (rule39Amount(evidence)) {
            problems.add("EVIDEN_39");
        }
        if (rule40FeeAmount(evidence)) {
            problems.add("EVIDEN_40");
        }
        if (rule41Attempts(evidence)) {
            problems.add("EVIDEN_41");
        }
        if (rule42Priority(evidence)) {
            problems.add("EVIDEN_42");
        }
        if (rule43RatePercent(evidence)) {
            problems.add("EVIDEN_43");
        }
        if (rule44Score(evidence)) {
            problems.add("EVIDEN_44");
        }
        if (rule45LimitAmount(evidence)) {
            problems.add("EVIDEN_45");
        }
        if (rule46Term(evidence)) {
            problems.add("EVIDEN_46");
        }
        if (rule47Amount(evidence)) {
            problems.add("EVIDEN_47");
        }
        if (rule48FeeAmount(evidence)) {
            problems.add("EVIDEN_48");
        }
        if (rule49Attempts(evidence)) {
            problems.add("EVIDEN_49");
        }
        if (rule50Priority(evidence)) {
            problems.add("EVIDEN_50");
        }
        if (rule51RatePercent(evidence)) {
            problems.add("EVIDEN_51");
        }
        if (rule52Score(evidence)) {
            problems.add("EVIDEN_52");
        }
        if (rule53LimitAmount(evidence)) {
            problems.add("EVIDEN_53");
        }
        if (rule54Term(evidence)) {
            problems.add("EVIDEN_54");
        }
        if (rule55Amount(evidence)) {
            problems.add("EVIDEN_55");
        }
        if (rule56FeeAmount(evidence)) {
            problems.add("EVIDEN_56");
        }
        if (rule57Attempts(evidence)) {
            problems.add("EVIDEN_57");
        }
        if (rule58Priority(evidence)) {
            problems.add("EVIDEN_58");
        }
        if (rule59RatePercent(evidence)) {
            problems.add("EVIDEN_59");
        }
        if (rule60Score(evidence)) {
            problems.add("EVIDEN_60");
        }
        if (rule61LimitAmount(evidence)) {
            problems.add("EVIDEN_61");
        }
        if (rule62Term(evidence)) {
            problems.add("EVIDEN_62");
        }
        if (rule63Amount(evidence)) {
            problems.add("EVIDEN_63");
        }
        if (rule64FeeAmount(evidence)) {
            problems.add("EVIDEN_64");
        }
        if (rule65Attempts(evidence)) {
            problems.add("EVIDEN_65");
        }
        if (rule66Priority(evidence)) {
            problems.add("EVIDEN_66");
        }
        if (rule67RatePercent(evidence)) {
            problems.add("EVIDEN_67");
        }
        if (rule68Score(evidence)) {
            problems.add("EVIDEN_68");
        }
        if (rule69LimitAmount(evidence)) {
            problems.add("EVIDEN_69");
        }
        if (rule70Term(evidence)) {
            problems.add("EVIDEN_70");
        }
        if (rule71Amount(evidence)) {
            problems.add("EVIDEN_71");
        }
        if (rule72FeeAmount(evidence)) {
            problems.add("EVIDEN_72");
        }
        if (rule73Attempts(evidence)) {
            problems.add("EVIDEN_73");
        }
        if (rule74Priority(evidence)) {
            problems.add("EVIDEN_74");
        }
        if (rule75RatePercent(evidence)) {
            problems.add("EVIDEN_75");
        }
        if (rule76Score(evidence)) {
            problems.add("EVIDEN_76");
        }
        if (rule77LimitAmount(evidence)) {
            problems.add("EVIDEN_77");
        }
        if (rule78Term(evidence)) {
            problems.add("EVIDEN_78");
        }
        if (rule79Amount(evidence)) {
            problems.add("EVIDEN_79");
        }
        if (rule80FeeAmount(evidence)) {
            problems.add("EVIDEN_80");
        }
        if (rule81Attempts(evidence)) {
            problems.add("EVIDEN_81");
        }
        if (rule82Priority(evidence)) {
            problems.add("EVIDEN_82");
        }
        if (rule83RatePercent(evidence)) {
            problems.add("EVIDEN_83");
        }
        if (rule84Score(evidence)) {
            problems.add("EVIDEN_84");
        }
        if (rule85LimitAmount(evidence)) {
            problems.add("EVIDEN_85");
        }
        if (rule86Term(evidence)) {
            problems.add("EVIDEN_86");
        }
        if (rule87Amount(evidence)) {
            problems.add("EVIDEN_87");
        }
        if (rule88FeeAmount(evidence)) {
            problems.add("EVIDEN_88");
        }
        if (rule89Attempts(evidence)) {
            problems.add("EVIDEN_89");
        }
        if (rule90Priority(evidence)) {
            problems.add("EVIDEN_90");
        }
        if (rule91RatePercent(evidence)) {
            problems.add("EVIDEN_91");
        }
        if (rule92Score(evidence)) {
            problems.add("EVIDEN_92");
        }
        if (rule93LimitAmount(evidence)) {
            problems.add("EVIDEN_93");
        }
        if (rule94Term(evidence)) {
            problems.add("EVIDEN_94");
        }
        if (rule95Amount(evidence)) {
            problems.add("EVIDEN_95");
        }
        if (rule96FeeAmount(evidence)) {
            problems.add("EVIDEN_96");
        }
        if (rule97Attempts(evidence)) {
            problems.add("EVIDEN_97");
        }
        return problems;
    }

    /** EVIDEN_01: attempts > 13. */
    boolean rule1Attempts(Evidence evidence) {
        return evidence.getAttempts() > 13;
    }

    /** EVIDEN_02: priority >= 32. */
    boolean rule2Priority(Evidence evidence) {
        return evidence.getPriority() >= 32;
    }

    /** EVIDEN_03: ratePercent < 28.93. */
    boolean rule3RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("28.93")) < 0;
    }

    /** EVIDEN_04: score > 31. */
    boolean rule4Score(Evidence evidence) {
        return evidence.getScore() > 31;
    }

    /** EVIDEN_05: limitAmount < 250. */
    boolean rule5LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EVIDEN_06: term > 4. */
    boolean rule6Term(Evidence evidence) {
        return evidence.getTerm() > 4;
    }

    /** EVIDEN_07: amount < 250. */
    boolean rule7Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EVIDEN_08: feeAmount > 10000. */
    boolean rule8FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EVIDEN_09: attempts > 37. */
    boolean rule9Attempts(Evidence evidence) {
        return evidence.getAttempts() > 37;
    }

    /** EVIDEN_10: priority > 36. */
    boolean rule10Priority(Evidence evidence) {
        return evidence.getPriority() > 36;
    }

    /** EVIDEN_11: ratePercent >= 6.94. */
    boolean rule11RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("6.94")) >= 0;
    }

    /** EVIDEN_12: score < 18. */
    boolean rule12Score(Evidence evidence) {
        return evidence.getScore() < 18;
    }

    /** EVIDEN_13: limitAmount < 250. */
    boolean rule13LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EVIDEN_14: term >= 33. */
    boolean rule14Term(Evidence evidence) {
        return evidence.getTerm() >= 33;
    }

    /** EVIDEN_15: amount >= 250. */
    boolean rule15Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EVIDEN_16: feeAmount > 25000. */
    boolean rule16FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** EVIDEN_17: attempts < 13. */
    boolean rule17Attempts(Evidence evidence) {
        return evidence.getAttempts() < 13;
    }

    /** EVIDEN_18: priority < 10. */
    boolean rule18Priority(Evidence evidence) {
        return evidence.getPriority() < 10;
    }

    /** EVIDEN_19: ratePercent < 20.81. */
    boolean rule19RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("20.81")) < 0;
    }

    /** EVIDEN_20: score < 27. */
    boolean rule20Score(Evidence evidence) {
        return evidence.getScore() < 27;
    }

    /** EVIDEN_21: limitAmount >= 500. */
    boolean rule21LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EVIDEN_22: term > 40. */
    boolean rule22Term(Evidence evidence) {
        return evidence.getTerm() > 40;
    }

    /** EVIDEN_23: amount > 250. */
    boolean rule23Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EVIDEN_24: feeAmount < 500. */
    boolean rule24FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** EVIDEN_25: attempts >= 30. */
    boolean rule25Attempts(Evidence evidence) {
        return evidence.getAttempts() >= 30;
    }

    /** EVIDEN_26: priority < 30. */
    boolean rule26Priority(Evidence evidence) {
        return evidence.getPriority() < 30;
    }

    /** EVIDEN_27: ratePercent < 17.45. */
    boolean rule27RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("17.45")) < 0;
    }

    /** EVIDEN_28: score < 38. */
    boolean rule28Score(Evidence evidence) {
        return evidence.getScore() < 38;
    }

    /** EVIDEN_29: limitAmount < 1000. */
    boolean rule29LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** EVIDEN_30: term > 28. */
    boolean rule30Term(Evidence evidence) {
        return evidence.getTerm() > 28;
    }

    /** EVIDEN_31: amount >= 25000. */
    boolean rule31Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EVIDEN_32: feeAmount > 500. */
    boolean rule32FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EVIDEN_33: attempts > 3. */
    boolean rule33Attempts(Evidence evidence) {
        return evidence.getAttempts() > 3;
    }

    /** EVIDEN_34: priority >= 27. */
    boolean rule34Priority(Evidence evidence) {
        return evidence.getPriority() >= 27;
    }

    /** EVIDEN_35: ratePercent < 9.72. */
    boolean rule35RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("9.72")) < 0;
    }

    /** EVIDEN_36: score >= 11. */
    boolean rule36Score(Evidence evidence) {
        return evidence.getScore() >= 11;
    }

    /** EVIDEN_37: limitAmount >= 500. */
    boolean rule37LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EVIDEN_38: term < 7. */
    boolean rule38Term(Evidence evidence) {
        return evidence.getTerm() < 7;
    }

    /** EVIDEN_39: amount > 10000. */
    boolean rule39Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EVIDEN_40: feeAmount >= 2500. */
    boolean rule40FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EVIDEN_41: attempts >= 22. */
    boolean rule41Attempts(Evidence evidence) {
        return evidence.getAttempts() >= 22;
    }

    /** EVIDEN_42: priority < 18. */
    boolean rule42Priority(Evidence evidence) {
        return evidence.getPriority() < 18;
    }

    /** EVIDEN_43: ratePercent >= 10.84. */
    boolean rule43RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("10.84")) >= 0;
    }

    /** EVIDEN_44: score >= 39. */
    boolean rule44Score(Evidence evidence) {
        return evidence.getScore() >= 39;
    }

    /** EVIDEN_45: limitAmount < 250. */
    boolean rule45LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EVIDEN_46: term > 4. */
    boolean rule46Term(Evidence evidence) {
        return evidence.getTerm() > 4;
    }

    /** EVIDEN_47: amount < 25000. */
    boolean rule47Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EVIDEN_48: feeAmount >= 25000. */
    boolean rule48FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EVIDEN_49: attempts < 9. */
    boolean rule49Attempts(Evidence evidence) {
        return evidence.getAttempts() < 9;
    }

    /** EVIDEN_50: priority > 31. */
    boolean rule50Priority(Evidence evidence) {
        return evidence.getPriority() > 31;
    }

    /** EVIDEN_51: ratePercent >= 28.61. */
    boolean rule51RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("28.61")) >= 0;
    }

    /** EVIDEN_52: score > 6. */
    boolean rule52Score(Evidence evidence) {
        return evidence.getScore() > 6;
    }

    /** EVIDEN_53: limitAmount > 5000. */
    boolean rule53LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EVIDEN_54: term > 40. */
    boolean rule54Term(Evidence evidence) {
        return evidence.getTerm() > 40;
    }

    /** EVIDEN_55: amount > 5000. */
    boolean rule55Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EVIDEN_56: feeAmount >= 2500. */
    boolean rule56FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EVIDEN_57: attempts >= 9. */
    boolean rule57Attempts(Evidence evidence) {
        return evidence.getAttempts() >= 9;
    }

    /** EVIDEN_58: priority > 18. */
    boolean rule58Priority(Evidence evidence) {
        return evidence.getPriority() > 18;
    }

    /** EVIDEN_59: ratePercent >= 29.76. */
    boolean rule59RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("29.76")) >= 0;
    }

    /** EVIDEN_60: score > 18. */
    boolean rule60Score(Evidence evidence) {
        return evidence.getScore() > 18;
    }

    /** EVIDEN_61: limitAmount >= 10000. */
    boolean rule61LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EVIDEN_62: term >= 21. */
    boolean rule62Term(Evidence evidence) {
        return evidence.getTerm() >= 21;
    }

    /** EVIDEN_63: amount < 1000. */
    boolean rule63Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** EVIDEN_64: feeAmount >= 250. */
    boolean rule64FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EVIDEN_65: attempts >= 34. */
    boolean rule65Attempts(Evidence evidence) {
        return evidence.getAttempts() >= 34;
    }

    /** EVIDEN_66: priority >= 39. */
    boolean rule66Priority(Evidence evidence) {
        return evidence.getPriority() >= 39;
    }

    /** EVIDEN_67: ratePercent > 6.06. */
    boolean rule67RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("6.06")) > 0;
    }

    /** EVIDEN_68: score > 30. */
    boolean rule68Score(Evidence evidence) {
        return evidence.getScore() > 30;
    }

    /** EVIDEN_69: limitAmount >= 500. */
    boolean rule69LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EVIDEN_70: term < 14. */
    boolean rule70Term(Evidence evidence) {
        return evidence.getTerm() < 14;
    }

    /** EVIDEN_71: amount >= 5000. */
    boolean rule71Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EVIDEN_72: feeAmount > 500. */
    boolean rule72FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EVIDEN_73: attempts < 18. */
    boolean rule73Attempts(Evidence evidence) {
        return evidence.getAttempts() < 18;
    }

    /** EVIDEN_74: priority >= 37. */
    boolean rule74Priority(Evidence evidence) {
        return evidence.getPriority() >= 37;
    }

    /** EVIDEN_75: ratePercent < 7.51. */
    boolean rule75RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("7.51")) < 0;
    }

    /** EVIDEN_76: score > 12. */
    boolean rule76Score(Evidence evidence) {
        return evidence.getScore() > 12;
    }

    /** EVIDEN_77: limitAmount > 5000. */
    boolean rule77LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EVIDEN_78: term > 15. */
    boolean rule78Term(Evidence evidence) {
        return evidence.getTerm() > 15;
    }

    /** EVIDEN_79: amount > 1000. */
    boolean rule79Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** EVIDEN_80: feeAmount >= 2500. */
    boolean rule80FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EVIDEN_81: attempts < 32. */
    boolean rule81Attempts(Evidence evidence) {
        return evidence.getAttempts() < 32;
    }

    /** EVIDEN_82: priority < 35. */
    boolean rule82Priority(Evidence evidence) {
        return evidence.getPriority() < 35;
    }

    /** EVIDEN_83: ratePercent < 10.82. */
    boolean rule83RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("10.82")) < 0;
    }

    /** EVIDEN_84: score > 27. */
    boolean rule84Score(Evidence evidence) {
        return evidence.getScore() > 27;
    }

    /** EVIDEN_85: limitAmount > 500. */
    boolean rule85LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EVIDEN_86: term > 22. */
    boolean rule86Term(Evidence evidence) {
        return evidence.getTerm() > 22;
    }

    /** EVIDEN_87: amount > 10000. */
    boolean rule87Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EVIDEN_88: feeAmount > 5000. */
    boolean rule88FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EVIDEN_89: attempts > 32. */
    boolean rule89Attempts(Evidence evidence) {
        return evidence.getAttempts() > 32;
    }

    /** EVIDEN_90: priority > 13. */
    boolean rule90Priority(Evidence evidence) {
        return evidence.getPriority() > 13;
    }

    /** EVIDEN_91: ratePercent >= 1.4. */
    boolean rule91RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("1.4")) >= 0;
    }

    /** EVIDEN_92: score < 11. */
    boolean rule92Score(Evidence evidence) {
        return evidence.getScore() < 11;
    }

    /** EVIDEN_93: limitAmount > 5000. */
    boolean rule93LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EVIDEN_94: term > 4. */
    boolean rule94Term(Evidence evidence) {
        return evidence.getTerm() > 4;
    }

    /** EVIDEN_95: amount < 1000. */
    boolean rule95Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** EVIDEN_96: feeAmount < 500. */
    boolean rule96FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** EVIDEN_97: attempts >= 2. */
    boolean rule97Attempts(Evidence evidence) {
        return evidence.getAttempts() >= 2;
    }
}

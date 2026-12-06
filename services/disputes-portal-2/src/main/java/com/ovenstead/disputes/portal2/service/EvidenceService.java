package com.ovenstead.disputes.portal2.service;

import com.ovenstead.disputes.portal2.domain.Evidence;
import com.ovenstead.disputes.portal2.repository.EvidenceRepository;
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
        if (rule1LimitAmount(evidence)) {
            problems.add("EVIDEN_01");
        }
        if (rule2Score(evidence)) {
            problems.add("EVIDEN_02");
        }
        if (rule3RatePercent(evidence)) {
            problems.add("EVIDEN_03");
        }
        if (rule4Amount(evidence)) {
            problems.add("EVIDEN_04");
        }
        if (rule5FeeAmount(evidence)) {
            problems.add("EVIDEN_05");
        }
        if (rule6Priority(evidence)) {
            problems.add("EVIDEN_06");
        }
        if (rule7Term(evidence)) {
            problems.add("EVIDEN_07");
        }
        if (rule8Attempts(evidence)) {
            problems.add("EVIDEN_08");
        }
        if (rule9LimitAmount(evidence)) {
            problems.add("EVIDEN_09");
        }
        if (rule10Score(evidence)) {
            problems.add("EVIDEN_10");
        }
        if (rule11RatePercent(evidence)) {
            problems.add("EVIDEN_11");
        }
        if (rule12Amount(evidence)) {
            problems.add("EVIDEN_12");
        }
        if (rule13FeeAmount(evidence)) {
            problems.add("EVIDEN_13");
        }
        if (rule14Priority(evidence)) {
            problems.add("EVIDEN_14");
        }
        if (rule15Term(evidence)) {
            problems.add("EVIDEN_15");
        }
        if (rule16Attempts(evidence)) {
            problems.add("EVIDEN_16");
        }
        if (rule17LimitAmount(evidence)) {
            problems.add("EVIDEN_17");
        }
        if (rule18Score(evidence)) {
            problems.add("EVIDEN_18");
        }
        if (rule19RatePercent(evidence)) {
            problems.add("EVIDEN_19");
        }
        if (rule20Amount(evidence)) {
            problems.add("EVIDEN_20");
        }
        if (rule21FeeAmount(evidence)) {
            problems.add("EVIDEN_21");
        }
        if (rule22Priority(evidence)) {
            problems.add("EVIDEN_22");
        }
        if (rule23Term(evidence)) {
            problems.add("EVIDEN_23");
        }
        if (rule24Attempts(evidence)) {
            problems.add("EVIDEN_24");
        }
        if (rule25LimitAmount(evidence)) {
            problems.add("EVIDEN_25");
        }
        if (rule26Score(evidence)) {
            problems.add("EVIDEN_26");
        }
        if (rule27RatePercent(evidence)) {
            problems.add("EVIDEN_27");
        }
        if (rule28Amount(evidence)) {
            problems.add("EVIDEN_28");
        }
        if (rule29FeeAmount(evidence)) {
            problems.add("EVIDEN_29");
        }
        if (rule30Priority(evidence)) {
            problems.add("EVIDEN_30");
        }
        if (rule31Term(evidence)) {
            problems.add("EVIDEN_31");
        }
        if (rule32Attempts(evidence)) {
            problems.add("EVIDEN_32");
        }
        if (rule33LimitAmount(evidence)) {
            problems.add("EVIDEN_33");
        }
        if (rule34Score(evidence)) {
            problems.add("EVIDEN_34");
        }
        if (rule35RatePercent(evidence)) {
            problems.add("EVIDEN_35");
        }
        if (rule36Amount(evidence)) {
            problems.add("EVIDEN_36");
        }
        if (rule37FeeAmount(evidence)) {
            problems.add("EVIDEN_37");
        }
        if (rule38Priority(evidence)) {
            problems.add("EVIDEN_38");
        }
        if (rule39Term(evidence)) {
            problems.add("EVIDEN_39");
        }
        if (rule40Attempts(evidence)) {
            problems.add("EVIDEN_40");
        }
        if (rule41LimitAmount(evidence)) {
            problems.add("EVIDEN_41");
        }
        if (rule42Score(evidence)) {
            problems.add("EVIDEN_42");
        }
        if (rule43RatePercent(evidence)) {
            problems.add("EVIDEN_43");
        }
        if (rule44Amount(evidence)) {
            problems.add("EVIDEN_44");
        }
        if (rule45FeeAmount(evidence)) {
            problems.add("EVIDEN_45");
        }
        if (rule46Priority(evidence)) {
            problems.add("EVIDEN_46");
        }
        if (rule47Term(evidence)) {
            problems.add("EVIDEN_47");
        }
        if (rule48Attempts(evidence)) {
            problems.add("EVIDEN_48");
        }
        if (rule49LimitAmount(evidence)) {
            problems.add("EVIDEN_49");
        }
        if (rule50Score(evidence)) {
            problems.add("EVIDEN_50");
        }
        if (rule51RatePercent(evidence)) {
            problems.add("EVIDEN_51");
        }
        if (rule52Amount(evidence)) {
            problems.add("EVIDEN_52");
        }
        if (rule53FeeAmount(evidence)) {
            problems.add("EVIDEN_53");
        }
        if (rule54Priority(evidence)) {
            problems.add("EVIDEN_54");
        }
        if (rule55Term(evidence)) {
            problems.add("EVIDEN_55");
        }
        if (rule56Attempts(evidence)) {
            problems.add("EVIDEN_56");
        }
        if (rule57LimitAmount(evidence)) {
            problems.add("EVIDEN_57");
        }
        if (rule58Score(evidence)) {
            problems.add("EVIDEN_58");
        }
        if (rule59RatePercent(evidence)) {
            problems.add("EVIDEN_59");
        }
        if (rule60Amount(evidence)) {
            problems.add("EVIDEN_60");
        }
        if (rule61FeeAmount(evidence)) {
            problems.add("EVIDEN_61");
        }
        if (rule62Priority(evidence)) {
            problems.add("EVIDEN_62");
        }
        if (rule63Term(evidence)) {
            problems.add("EVIDEN_63");
        }
        if (rule64Attempts(evidence)) {
            problems.add("EVIDEN_64");
        }
        if (rule65LimitAmount(evidence)) {
            problems.add("EVIDEN_65");
        }
        if (rule66Score(evidence)) {
            problems.add("EVIDEN_66");
        }
        if (rule67RatePercent(evidence)) {
            problems.add("EVIDEN_67");
        }
        if (rule68Amount(evidence)) {
            problems.add("EVIDEN_68");
        }
        if (rule69FeeAmount(evidence)) {
            problems.add("EVIDEN_69");
        }
        if (rule70Priority(evidence)) {
            problems.add("EVIDEN_70");
        }
        if (rule71Term(evidence)) {
            problems.add("EVIDEN_71");
        }
        if (rule72Attempts(evidence)) {
            problems.add("EVIDEN_72");
        }
        if (rule73LimitAmount(evidence)) {
            problems.add("EVIDEN_73");
        }
        if (rule74Score(evidence)) {
            problems.add("EVIDEN_74");
        }
        if (rule75RatePercent(evidence)) {
            problems.add("EVIDEN_75");
        }
        if (rule76Amount(evidence)) {
            problems.add("EVIDEN_76");
        }
        if (rule77FeeAmount(evidence)) {
            problems.add("EVIDEN_77");
        }
        if (rule78Priority(evidence)) {
            problems.add("EVIDEN_78");
        }
        if (rule79Term(evidence)) {
            problems.add("EVIDEN_79");
        }
        if (rule80Attempts(evidence)) {
            problems.add("EVIDEN_80");
        }
        if (rule81LimitAmount(evidence)) {
            problems.add("EVIDEN_81");
        }
        if (rule82Score(evidence)) {
            problems.add("EVIDEN_82");
        }
        if (rule83RatePercent(evidence)) {
            problems.add("EVIDEN_83");
        }
        if (rule84Amount(evidence)) {
            problems.add("EVIDEN_84");
        }
        if (rule85FeeAmount(evidence)) {
            problems.add("EVIDEN_85");
        }
        if (rule86Priority(evidence)) {
            problems.add("EVIDEN_86");
        }
        if (rule87Term(evidence)) {
            problems.add("EVIDEN_87");
        }
        if (rule88Attempts(evidence)) {
            problems.add("EVIDEN_88");
        }
        if (rule89LimitAmount(evidence)) {
            problems.add("EVIDEN_89");
        }
        if (rule90Score(evidence)) {
            problems.add("EVIDEN_90");
        }
        if (rule91RatePercent(evidence)) {
            problems.add("EVIDEN_91");
        }
        if (rule92Amount(evidence)) {
            problems.add("EVIDEN_92");
        }
        if (rule93FeeAmount(evidence)) {
            problems.add("EVIDEN_93");
        }
        if (rule94Priority(evidence)) {
            problems.add("EVIDEN_94");
        }
        if (rule95Term(evidence)) {
            problems.add("EVIDEN_95");
        }
        if (rule96Attempts(evidence)) {
            problems.add("EVIDEN_96");
        }
        if (rule97LimitAmount(evidence)) {
            problems.add("EVIDEN_97");
        }
        if (rule98Score(evidence)) {
            problems.add("EVIDEN_98");
        }
        return problems;
    }

    /** EVIDEN_01: limitAmount > 1000. */
    boolean rule1LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** EVIDEN_02: score < 39. */
    boolean rule2Score(Evidence evidence) {
        return evidence.getScore() < 39;
    }

    /** EVIDEN_03: ratePercent >= 18.69. */
    boolean rule3RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("18.69")) >= 0;
    }

    /** EVIDEN_04: amount > 10000. */
    boolean rule4Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EVIDEN_05: feeAmount > 2500. */
    boolean rule5FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EVIDEN_06: priority > 13. */
    boolean rule6Priority(Evidence evidence) {
        return evidence.getPriority() > 13;
    }

    /** EVIDEN_07: term >= 37. */
    boolean rule7Term(Evidence evidence) {
        return evidence.getTerm() >= 37;
    }

    /** EVIDEN_08: attempts > 17. */
    boolean rule8Attempts(Evidence evidence) {
        return evidence.getAttempts() > 17;
    }

    /** EVIDEN_09: limitAmount < 25000. */
    boolean rule9LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EVIDEN_10: score > 35. */
    boolean rule10Score(Evidence evidence) {
        return evidence.getScore() > 35;
    }

    /** EVIDEN_11: ratePercent < 0.82. */
    boolean rule11RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("0.82")) < 0;
    }

    /** EVIDEN_12: amount >= 250. */
    boolean rule12Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EVIDEN_13: feeAmount >= 10000. */
    boolean rule13FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EVIDEN_14: priority < 9. */
    boolean rule14Priority(Evidence evidence) {
        return evidence.getPriority() < 9;
    }

    /** EVIDEN_15: term >= 36. */
    boolean rule15Term(Evidence evidence) {
        return evidence.getTerm() >= 36;
    }

    /** EVIDEN_16: attempts > 25. */
    boolean rule16Attempts(Evidence evidence) {
        return evidence.getAttempts() > 25;
    }

    /** EVIDEN_17: limitAmount < 2500. */
    boolean rule17LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EVIDEN_18: score < 24. */
    boolean rule18Score(Evidence evidence) {
        return evidence.getScore() < 24;
    }

    /** EVIDEN_19: ratePercent >= 18.96. */
    boolean rule19RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("18.96")) >= 0;
    }

    /** EVIDEN_20: amount > 2500. */
    boolean rule20Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EVIDEN_21: feeAmount < 5000. */
    boolean rule21FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EVIDEN_22: priority > 16. */
    boolean rule22Priority(Evidence evidence) {
        return evidence.getPriority() > 16;
    }

    /** EVIDEN_23: term < 24. */
    boolean rule23Term(Evidence evidence) {
        return evidence.getTerm() < 24;
    }

    /** EVIDEN_24: attempts > 25. */
    boolean rule24Attempts(Evidence evidence) {
        return evidence.getAttempts() > 25;
    }

    /** EVIDEN_25: limitAmount < 5000. */
    boolean rule25LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EVIDEN_26: score > 33. */
    boolean rule26Score(Evidence evidence) {
        return evidence.getScore() > 33;
    }

    /** EVIDEN_27: ratePercent > 17.81. */
    boolean rule27RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("17.81")) > 0;
    }

    /** EVIDEN_28: amount < 2500. */
    boolean rule28Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EVIDEN_29: feeAmount > 1000. */
    boolean rule29FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** EVIDEN_30: priority >= 10. */
    boolean rule30Priority(Evidence evidence) {
        return evidence.getPriority() >= 10;
    }

    /** EVIDEN_31: term >= 18. */
    boolean rule31Term(Evidence evidence) {
        return evidence.getTerm() >= 18;
    }

    /** EVIDEN_32: attempts > 14. */
    boolean rule32Attempts(Evidence evidence) {
        return evidence.getAttempts() > 14;
    }

    /** EVIDEN_33: limitAmount < 10000. */
    boolean rule33LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EVIDEN_34: score >= 2. */
    boolean rule34Score(Evidence evidence) {
        return evidence.getScore() >= 2;
    }

    /** EVIDEN_35: ratePercent >= 18.84. */
    boolean rule35RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("18.84")) >= 0;
    }

    /** EVIDEN_36: amount < 25000. */
    boolean rule36Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EVIDEN_37: feeAmount < 5000. */
    boolean rule37FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EVIDEN_38: priority < 18. */
    boolean rule38Priority(Evidence evidence) {
        return evidence.getPriority() < 18;
    }

    /** EVIDEN_39: term > 17. */
    boolean rule39Term(Evidence evidence) {
        return evidence.getTerm() > 17;
    }

    /** EVIDEN_40: attempts > 2. */
    boolean rule40Attempts(Evidence evidence) {
        return evidence.getAttempts() > 2;
    }

    /** EVIDEN_41: limitAmount >= 2500. */
    boolean rule41LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EVIDEN_42: score > 34. */
    boolean rule42Score(Evidence evidence) {
        return evidence.getScore() > 34;
    }

    /** EVIDEN_43: ratePercent > 12.29. */
    boolean rule43RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("12.29")) > 0;
    }

    /** EVIDEN_44: amount >= 25000. */
    boolean rule44Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EVIDEN_45: feeAmount < 500. */
    boolean rule45FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** EVIDEN_46: priority > 33. */
    boolean rule46Priority(Evidence evidence) {
        return evidence.getPriority() > 33;
    }

    /** EVIDEN_47: term > 8. */
    boolean rule47Term(Evidence evidence) {
        return evidence.getTerm() > 8;
    }

    /** EVIDEN_48: attempts > 25. */
    boolean rule48Attempts(Evidence evidence) {
        return evidence.getAttempts() > 25;
    }

    /** EVIDEN_49: limitAmount > 2500. */
    boolean rule49LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EVIDEN_50: score >= 10. */
    boolean rule50Score(Evidence evidence) {
        return evidence.getScore() >= 10;
    }

    /** EVIDEN_51: ratePercent >= 21.41. */
    boolean rule51RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("21.41")) >= 0;
    }

    /** EVIDEN_52: amount < 2500. */
    boolean rule52Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EVIDEN_53: feeAmount < 1000. */
    boolean rule53FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** EVIDEN_54: priority > 35. */
    boolean rule54Priority(Evidence evidence) {
        return evidence.getPriority() > 35;
    }

    /** EVIDEN_55: term >= 28. */
    boolean rule55Term(Evidence evidence) {
        return evidence.getTerm() >= 28;
    }

    /** EVIDEN_56: attempts > 28. */
    boolean rule56Attempts(Evidence evidence) {
        return evidence.getAttempts() > 28;
    }

    /** EVIDEN_57: limitAmount >= 500. */
    boolean rule57LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EVIDEN_58: score > 6. */
    boolean rule58Score(Evidence evidence) {
        return evidence.getScore() > 6;
    }

    /** EVIDEN_59: ratePercent >= 28.51. */
    boolean rule59RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("28.51")) >= 0;
    }

    /** EVIDEN_60: amount >= 25000. */
    boolean rule60Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EVIDEN_61: feeAmount >= 10000. */
    boolean rule61FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EVIDEN_62: priority > 22. */
    boolean rule62Priority(Evidence evidence) {
        return evidence.getPriority() > 22;
    }

    /** EVIDEN_63: term > 6. */
    boolean rule63Term(Evidence evidence) {
        return evidence.getTerm() > 6;
    }

    /** EVIDEN_64: attempts < 24. */
    boolean rule64Attempts(Evidence evidence) {
        return evidence.getAttempts() < 24;
    }

    /** EVIDEN_65: limitAmount >= 500. */
    boolean rule65LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EVIDEN_66: score >= 36. */
    boolean rule66Score(Evidence evidence) {
        return evidence.getScore() >= 36;
    }

    /** EVIDEN_67: ratePercent >= 28.4. */
    boolean rule67RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("28.4")) >= 0;
    }

    /** EVIDEN_68: amount >= 1000. */
    boolean rule68Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EVIDEN_69: feeAmount < 25000. */
    boolean rule69FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EVIDEN_70: priority > 30. */
    boolean rule70Priority(Evidence evidence) {
        return evidence.getPriority() > 30;
    }

    /** EVIDEN_71: term < 25. */
    boolean rule71Term(Evidence evidence) {
        return evidence.getTerm() < 25;
    }

    /** EVIDEN_72: attempts > 17. */
    boolean rule72Attempts(Evidence evidence) {
        return evidence.getAttempts() > 17;
    }

    /** EVIDEN_73: limitAmount < 10000. */
    boolean rule73LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EVIDEN_74: score < 16. */
    boolean rule74Score(Evidence evidence) {
        return evidence.getScore() < 16;
    }

    /** EVIDEN_75: ratePercent < 6.59. */
    boolean rule75RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("6.59")) < 0;
    }

    /** EVIDEN_76: amount > 10000. */
    boolean rule76Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EVIDEN_77: feeAmount < 250. */
    boolean rule77FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EVIDEN_78: priority < 3. */
    boolean rule78Priority(Evidence evidence) {
        return evidence.getPriority() < 3;
    }

    /** EVIDEN_79: term < 11. */
    boolean rule79Term(Evidence evidence) {
        return evidence.getTerm() < 11;
    }

    /** EVIDEN_80: attempts < 4. */
    boolean rule80Attempts(Evidence evidence) {
        return evidence.getAttempts() < 4;
    }

    /** EVIDEN_81: limitAmount > 250. */
    boolean rule81LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EVIDEN_82: score < 7. */
    boolean rule82Score(Evidence evidence) {
        return evidence.getScore() < 7;
    }

    /** EVIDEN_83: ratePercent >= 22.56. */
    boolean rule83RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("22.56")) >= 0;
    }

    /** EVIDEN_84: amount < 10000. */
    boolean rule84Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EVIDEN_85: feeAmount < 250. */
    boolean rule85FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EVIDEN_86: priority < 14. */
    boolean rule86Priority(Evidence evidence) {
        return evidence.getPriority() < 14;
    }

    /** EVIDEN_87: term < 25. */
    boolean rule87Term(Evidence evidence) {
        return evidence.getTerm() < 25;
    }

    /** EVIDEN_88: attempts < 4. */
    boolean rule88Attempts(Evidence evidence) {
        return evidence.getAttempts() < 4;
    }

    /** EVIDEN_89: limitAmount > 1000. */
    boolean rule89LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** EVIDEN_90: score > 22. */
    boolean rule90Score(Evidence evidence) {
        return evidence.getScore() > 22;
    }

    /** EVIDEN_91: ratePercent > 10.03. */
    boolean rule91RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("10.03")) > 0;
    }

    /** EVIDEN_92: amount < 500. */
    boolean rule92Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** EVIDEN_93: feeAmount < 1000. */
    boolean rule93FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** EVIDEN_94: priority < 4. */
    boolean rule94Priority(Evidence evidence) {
        return evidence.getPriority() < 4;
    }

    /** EVIDEN_95: term < 8. */
    boolean rule95Term(Evidence evidence) {
        return evidence.getTerm() < 8;
    }

    /** EVIDEN_96: attempts < 33. */
    boolean rule96Attempts(Evidence evidence) {
        return evidence.getAttempts() < 33;
    }

    /** EVIDEN_97: limitAmount < 250. */
    boolean rule97LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EVIDEN_98: score > 24. */
    boolean rule98Score(Evidence evidence) {
        return evidence.getScore() > 24;
    }
}

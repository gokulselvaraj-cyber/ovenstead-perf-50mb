package com.ovenstead.disputes.batch.service;

import com.ovenstead.disputes.batch.domain.Evidence;
import com.ovenstead.disputes.batch.repository.EvidenceRepository;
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
        if (rule1RatePercent(evidence)) {
            problems.add("EVIDEN_01");
        }
        if (rule2Amount(evidence)) {
            problems.add("EVIDEN_02");
        }
        if (rule3FeeAmount(evidence)) {
            problems.add("EVIDEN_03");
        }
        if (rule4Score(evidence)) {
            problems.add("EVIDEN_04");
        }
        if (rule5Attempts(evidence)) {
            problems.add("EVIDEN_05");
        }
        if (rule6Priority(evidence)) {
            problems.add("EVIDEN_06");
        }
        if (rule7Term(evidence)) {
            problems.add("EVIDEN_07");
        }
        if (rule8LimitAmount(evidence)) {
            problems.add("EVIDEN_08");
        }
        if (rule9RatePercent(evidence)) {
            problems.add("EVIDEN_09");
        }
        if (rule10Amount(evidence)) {
            problems.add("EVIDEN_10");
        }
        if (rule11FeeAmount(evidence)) {
            problems.add("EVIDEN_11");
        }
        if (rule12Score(evidence)) {
            problems.add("EVIDEN_12");
        }
        if (rule13Attempts(evidence)) {
            problems.add("EVIDEN_13");
        }
        if (rule14Priority(evidence)) {
            problems.add("EVIDEN_14");
        }
        if (rule15Term(evidence)) {
            problems.add("EVIDEN_15");
        }
        if (rule16LimitAmount(evidence)) {
            problems.add("EVIDEN_16");
        }
        if (rule17RatePercent(evidence)) {
            problems.add("EVIDEN_17");
        }
        if (rule18Amount(evidence)) {
            problems.add("EVIDEN_18");
        }
        if (rule19FeeAmount(evidence)) {
            problems.add("EVIDEN_19");
        }
        if (rule20Score(evidence)) {
            problems.add("EVIDEN_20");
        }
        if (rule21Attempts(evidence)) {
            problems.add("EVIDEN_21");
        }
        if (rule22Priority(evidence)) {
            problems.add("EVIDEN_22");
        }
        if (rule23Term(evidence)) {
            problems.add("EVIDEN_23");
        }
        if (rule24LimitAmount(evidence)) {
            problems.add("EVIDEN_24");
        }
        if (rule25RatePercent(evidence)) {
            problems.add("EVIDEN_25");
        }
        if (rule26Amount(evidence)) {
            problems.add("EVIDEN_26");
        }
        if (rule27FeeAmount(evidence)) {
            problems.add("EVIDEN_27");
        }
        if (rule28Score(evidence)) {
            problems.add("EVIDEN_28");
        }
        if (rule29Attempts(evidence)) {
            problems.add("EVIDEN_29");
        }
        if (rule30Priority(evidence)) {
            problems.add("EVIDEN_30");
        }
        if (rule31Term(evidence)) {
            problems.add("EVIDEN_31");
        }
        if (rule32LimitAmount(evidence)) {
            problems.add("EVIDEN_32");
        }
        if (rule33RatePercent(evidence)) {
            problems.add("EVIDEN_33");
        }
        if (rule34Amount(evidence)) {
            problems.add("EVIDEN_34");
        }
        if (rule35FeeAmount(evidence)) {
            problems.add("EVIDEN_35");
        }
        if (rule36Score(evidence)) {
            problems.add("EVIDEN_36");
        }
        if (rule37Attempts(evidence)) {
            problems.add("EVIDEN_37");
        }
        if (rule38Priority(evidence)) {
            problems.add("EVIDEN_38");
        }
        if (rule39Term(evidence)) {
            problems.add("EVIDEN_39");
        }
        if (rule40LimitAmount(evidence)) {
            problems.add("EVIDEN_40");
        }
        if (rule41RatePercent(evidence)) {
            problems.add("EVIDEN_41");
        }
        if (rule42Amount(evidence)) {
            problems.add("EVIDEN_42");
        }
        if (rule43FeeAmount(evidence)) {
            problems.add("EVIDEN_43");
        }
        if (rule44Score(evidence)) {
            problems.add("EVIDEN_44");
        }
        if (rule45Attempts(evidence)) {
            problems.add("EVIDEN_45");
        }
        if (rule46Priority(evidence)) {
            problems.add("EVIDEN_46");
        }
        if (rule47Term(evidence)) {
            problems.add("EVIDEN_47");
        }
        if (rule48LimitAmount(evidence)) {
            problems.add("EVIDEN_48");
        }
        if (rule49RatePercent(evidence)) {
            problems.add("EVIDEN_49");
        }
        if (rule50Amount(evidence)) {
            problems.add("EVIDEN_50");
        }
        if (rule51FeeAmount(evidence)) {
            problems.add("EVIDEN_51");
        }
        if (rule52Score(evidence)) {
            problems.add("EVIDEN_52");
        }
        if (rule53Attempts(evidence)) {
            problems.add("EVIDEN_53");
        }
        if (rule54Priority(evidence)) {
            problems.add("EVIDEN_54");
        }
        if (rule55Term(evidence)) {
            problems.add("EVIDEN_55");
        }
        if (rule56LimitAmount(evidence)) {
            problems.add("EVIDEN_56");
        }
        if (rule57RatePercent(evidence)) {
            problems.add("EVIDEN_57");
        }
        if (rule58Amount(evidence)) {
            problems.add("EVIDEN_58");
        }
        if (rule59FeeAmount(evidence)) {
            problems.add("EVIDEN_59");
        }
        if (rule60Score(evidence)) {
            problems.add("EVIDEN_60");
        }
        if (rule61Attempts(evidence)) {
            problems.add("EVIDEN_61");
        }
        if (rule62Priority(evidence)) {
            problems.add("EVIDEN_62");
        }
        if (rule63Term(evidence)) {
            problems.add("EVIDEN_63");
        }
        if (rule64LimitAmount(evidence)) {
            problems.add("EVIDEN_64");
        }
        if (rule65RatePercent(evidence)) {
            problems.add("EVIDEN_65");
        }
        if (rule66Amount(evidence)) {
            problems.add("EVIDEN_66");
        }
        if (rule67FeeAmount(evidence)) {
            problems.add("EVIDEN_67");
        }
        if (rule68Score(evidence)) {
            problems.add("EVIDEN_68");
        }
        if (rule69Attempts(evidence)) {
            problems.add("EVIDEN_69");
        }
        if (rule70Priority(evidence)) {
            problems.add("EVIDEN_70");
        }
        if (rule71Term(evidence)) {
            problems.add("EVIDEN_71");
        }
        if (rule72LimitAmount(evidence)) {
            problems.add("EVIDEN_72");
        }
        if (rule73RatePercent(evidence)) {
            problems.add("EVIDEN_73");
        }
        if (rule74Amount(evidence)) {
            problems.add("EVIDEN_74");
        }
        if (rule75FeeAmount(evidence)) {
            problems.add("EVIDEN_75");
        }
        if (rule76Score(evidence)) {
            problems.add("EVIDEN_76");
        }
        if (rule77Attempts(evidence)) {
            problems.add("EVIDEN_77");
        }
        if (rule78Priority(evidence)) {
            problems.add("EVIDEN_78");
        }
        if (rule79Term(evidence)) {
            problems.add("EVIDEN_79");
        }
        if (rule80LimitAmount(evidence)) {
            problems.add("EVIDEN_80");
        }
        if (rule81RatePercent(evidence)) {
            problems.add("EVIDEN_81");
        }
        if (rule82Amount(evidence)) {
            problems.add("EVIDEN_82");
        }
        if (rule83FeeAmount(evidence)) {
            problems.add("EVIDEN_83");
        }
        if (rule84Score(evidence)) {
            problems.add("EVIDEN_84");
        }
        if (rule85Attempts(evidence)) {
            problems.add("EVIDEN_85");
        }
        if (rule86Priority(evidence)) {
            problems.add("EVIDEN_86");
        }
        if (rule87Term(evidence)) {
            problems.add("EVIDEN_87");
        }
        if (rule88LimitAmount(evidence)) {
            problems.add("EVIDEN_88");
        }
        if (rule89RatePercent(evidence)) {
            problems.add("EVIDEN_89");
        }
        if (rule90Amount(evidence)) {
            problems.add("EVIDEN_90");
        }
        if (rule91FeeAmount(evidence)) {
            problems.add("EVIDEN_91");
        }
        if (rule92Score(evidence)) {
            problems.add("EVIDEN_92");
        }
        if (rule93Attempts(evidence)) {
            problems.add("EVIDEN_93");
        }
        if (rule94Priority(evidence)) {
            problems.add("EVIDEN_94");
        }
        if (rule95Term(evidence)) {
            problems.add("EVIDEN_95");
        }
        if (rule96LimitAmount(evidence)) {
            problems.add("EVIDEN_96");
        }
        if (rule97RatePercent(evidence)) {
            problems.add("EVIDEN_97");
        }
        if (rule98Amount(evidence)) {
            problems.add("EVIDEN_98");
        }
        return problems;
    }

    /** EVIDEN_01: ratePercent < 1.27. */
    boolean rule1RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("1.27")) < 0;
    }

    /** EVIDEN_02: amount < 10000. */
    boolean rule2Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EVIDEN_03: feeAmount > 250. */
    boolean rule3FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EVIDEN_04: score < 15. */
    boolean rule4Score(Evidence evidence) {
        return evidence.getScore() < 15;
    }

    /** EVIDEN_05: attempts >= 32. */
    boolean rule5Attempts(Evidence evidence) {
        return evidence.getAttempts() >= 32;
    }

    /** EVIDEN_06: priority > 15. */
    boolean rule6Priority(Evidence evidence) {
        return evidence.getPriority() > 15;
    }

    /** EVIDEN_07: term < 38. */
    boolean rule7Term(Evidence evidence) {
        return evidence.getTerm() < 38;
    }

    /** EVIDEN_08: limitAmount >= 250. */
    boolean rule8LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EVIDEN_09: ratePercent > 17.41. */
    boolean rule9RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("17.41")) > 0;
    }

    /** EVIDEN_10: amount > 5000. */
    boolean rule10Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EVIDEN_11: feeAmount >= 2500. */
    boolean rule11FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EVIDEN_12: score >= 28. */
    boolean rule12Score(Evidence evidence) {
        return evidence.getScore() >= 28;
    }

    /** EVIDEN_13: attempts >= 2. */
    boolean rule13Attempts(Evidence evidence) {
        return evidence.getAttempts() >= 2;
    }

    /** EVIDEN_14: priority >= 37. */
    boolean rule14Priority(Evidence evidence) {
        return evidence.getPriority() >= 37;
    }

    /** EVIDEN_15: term < 36. */
    boolean rule15Term(Evidence evidence) {
        return evidence.getTerm() < 36;
    }

    /** EVIDEN_16: limitAmount > 5000. */
    boolean rule16LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EVIDEN_17: ratePercent < 13.28. */
    boolean rule17RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("13.28")) < 0;
    }

    /** EVIDEN_18: amount >= 2500. */
    boolean rule18Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EVIDEN_19: feeAmount < 25000. */
    boolean rule19FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EVIDEN_20: score >= 32. */
    boolean rule20Score(Evidence evidence) {
        return evidence.getScore() >= 32;
    }

    /** EVIDEN_21: attempts >= 17. */
    boolean rule21Attempts(Evidence evidence) {
        return evidence.getAttempts() >= 17;
    }

    /** EVIDEN_22: priority >= 3. */
    boolean rule22Priority(Evidence evidence) {
        return evidence.getPriority() >= 3;
    }

    /** EVIDEN_23: term < 35. */
    boolean rule23Term(Evidence evidence) {
        return evidence.getTerm() < 35;
    }

    /** EVIDEN_24: limitAmount >= 250. */
    boolean rule24LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EVIDEN_25: ratePercent > 23.43. */
    boolean rule25RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("23.43")) > 0;
    }

    /** EVIDEN_26: amount >= 1000. */
    boolean rule26Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EVIDEN_27: feeAmount >= 500. */
    boolean rule27FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EVIDEN_28: score >= 22. */
    boolean rule28Score(Evidence evidence) {
        return evidence.getScore() >= 22;
    }

    /** EVIDEN_29: attempts > 2. */
    boolean rule29Attempts(Evidence evidence) {
        return evidence.getAttempts() > 2;
    }

    /** EVIDEN_30: priority > 24. */
    boolean rule30Priority(Evidence evidence) {
        return evidence.getPriority() > 24;
    }

    /** EVIDEN_31: term > 8. */
    boolean rule31Term(Evidence evidence) {
        return evidence.getTerm() > 8;
    }

    /** EVIDEN_32: limitAmount < 10000. */
    boolean rule32LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EVIDEN_33: ratePercent > 29.85. */
    boolean rule33RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("29.85")) > 0;
    }

    /** EVIDEN_34: amount < 250. */
    boolean rule34Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EVIDEN_35: feeAmount >= 1000. */
    boolean rule35FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EVIDEN_36: score > 19. */
    boolean rule36Score(Evidence evidence) {
        return evidence.getScore() > 19;
    }

    /** EVIDEN_37: attempts >= 9. */
    boolean rule37Attempts(Evidence evidence) {
        return evidence.getAttempts() >= 9;
    }

    /** EVIDEN_38: priority >= 40. */
    boolean rule38Priority(Evidence evidence) {
        return evidence.getPriority() >= 40;
    }

    /** EVIDEN_39: term < 25. */
    boolean rule39Term(Evidence evidence) {
        return evidence.getTerm() < 25;
    }

    /** EVIDEN_40: limitAmount >= 10000. */
    boolean rule40LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EVIDEN_41: ratePercent >= 10.65. */
    boolean rule41RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("10.65")) >= 0;
    }

    /** EVIDEN_42: amount >= 5000. */
    boolean rule42Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EVIDEN_43: feeAmount >= 250. */
    boolean rule43FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EVIDEN_44: score > 15. */
    boolean rule44Score(Evidence evidence) {
        return evidence.getScore() > 15;
    }

    /** EVIDEN_45: attempts > 34. */
    boolean rule45Attempts(Evidence evidence) {
        return evidence.getAttempts() > 34;
    }

    /** EVIDEN_46: priority >= 35. */
    boolean rule46Priority(Evidence evidence) {
        return evidence.getPriority() >= 35;
    }

    /** EVIDEN_47: term < 9. */
    boolean rule47Term(Evidence evidence) {
        return evidence.getTerm() < 9;
    }

    /** EVIDEN_48: limitAmount < 1000. */
    boolean rule48LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** EVIDEN_49: ratePercent > 19.85. */
    boolean rule49RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("19.85")) > 0;
    }

    /** EVIDEN_50: amount > 25000. */
    boolean rule50Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** EVIDEN_51: feeAmount >= 5000. */
    boolean rule51FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EVIDEN_52: score < 33. */
    boolean rule52Score(Evidence evidence) {
        return evidence.getScore() < 33;
    }

    /** EVIDEN_53: attempts < 38. */
    boolean rule53Attempts(Evidence evidence) {
        return evidence.getAttempts() < 38;
    }

    /** EVIDEN_54: priority >= 6. */
    boolean rule54Priority(Evidence evidence) {
        return evidence.getPriority() >= 6;
    }

    /** EVIDEN_55: term > 29. */
    boolean rule55Term(Evidence evidence) {
        return evidence.getTerm() > 29;
    }

    /** EVIDEN_56: limitAmount >= 2500. */
    boolean rule56LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EVIDEN_57: ratePercent < 17.18. */
    boolean rule57RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("17.18")) < 0;
    }

    /** EVIDEN_58: amount > 250. */
    boolean rule58Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EVIDEN_59: feeAmount >= 500. */
    boolean rule59FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EVIDEN_60: score >= 5. */
    boolean rule60Score(Evidence evidence) {
        return evidence.getScore() >= 5;
    }

    /** EVIDEN_61: attempts > 5. */
    boolean rule61Attempts(Evidence evidence) {
        return evidence.getAttempts() > 5;
    }

    /** EVIDEN_62: priority > 38. */
    boolean rule62Priority(Evidence evidence) {
        return evidence.getPriority() > 38;
    }

    /** EVIDEN_63: term < 6. */
    boolean rule63Term(Evidence evidence) {
        return evidence.getTerm() < 6;
    }

    /** EVIDEN_64: limitAmount > 25000. */
    boolean rule64LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** EVIDEN_65: ratePercent > 8.52. */
    boolean rule65RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("8.52")) > 0;
    }

    /** EVIDEN_66: amount > 250. */
    boolean rule66Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EVIDEN_67: feeAmount >= 1000. */
    boolean rule67FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EVIDEN_68: score >= 13. */
    boolean rule68Score(Evidence evidence) {
        return evidence.getScore() >= 13;
    }

    /** EVIDEN_69: attempts > 13. */
    boolean rule69Attempts(Evidence evidence) {
        return evidence.getAttempts() > 13;
    }

    /** EVIDEN_70: priority >= 40. */
    boolean rule70Priority(Evidence evidence) {
        return evidence.getPriority() >= 40;
    }

    /** EVIDEN_71: term > 32. */
    boolean rule71Term(Evidence evidence) {
        return evidence.getTerm() > 32;
    }

    /** EVIDEN_72: limitAmount > 500. */
    boolean rule72LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EVIDEN_73: ratePercent >= 7.48. */
    boolean rule73RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("7.48")) >= 0;
    }

    /** EVIDEN_74: amount >= 25000. */
    boolean rule74Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EVIDEN_75: feeAmount >= 1000. */
    boolean rule75FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EVIDEN_76: score >= 40. */
    boolean rule76Score(Evidence evidence) {
        return evidence.getScore() >= 40;
    }

    /** EVIDEN_77: attempts >= 14. */
    boolean rule77Attempts(Evidence evidence) {
        return evidence.getAttempts() >= 14;
    }

    /** EVIDEN_78: priority < 21. */
    boolean rule78Priority(Evidence evidence) {
        return evidence.getPriority() < 21;
    }

    /** EVIDEN_79: term > 4. */
    boolean rule79Term(Evidence evidence) {
        return evidence.getTerm() > 4;
    }

    /** EVIDEN_80: limitAmount > 250. */
    boolean rule80LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EVIDEN_81: ratePercent >= 6.13. */
    boolean rule81RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("6.13")) >= 0;
    }

    /** EVIDEN_82: amount >= 1000. */
    boolean rule82Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EVIDEN_83: feeAmount < 1000. */
    boolean rule83FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** EVIDEN_84: score > 4. */
    boolean rule84Score(Evidence evidence) {
        return evidence.getScore() > 4;
    }

    /** EVIDEN_85: attempts > 16. */
    boolean rule85Attempts(Evidence evidence) {
        return evidence.getAttempts() > 16;
    }

    /** EVIDEN_86: priority > 37. */
    boolean rule86Priority(Evidence evidence) {
        return evidence.getPriority() > 37;
    }

    /** EVIDEN_87: term < 38. */
    boolean rule87Term(Evidence evidence) {
        return evidence.getTerm() < 38;
    }

    /** EVIDEN_88: limitAmount >= 2500. */
    boolean rule88LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EVIDEN_89: ratePercent < 27.15. */
    boolean rule89RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("27.15")) < 0;
    }

    /** EVIDEN_90: amount < 2500. */
    boolean rule90Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EVIDEN_91: feeAmount >= 2500. */
    boolean rule91FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EVIDEN_92: score > 25. */
    boolean rule92Score(Evidence evidence) {
        return evidence.getScore() > 25;
    }

    /** EVIDEN_93: attempts >= 8. */
    boolean rule93Attempts(Evidence evidence) {
        return evidence.getAttempts() >= 8;
    }

    /** EVIDEN_94: priority < 13. */
    boolean rule94Priority(Evidence evidence) {
        return evidence.getPriority() < 13;
    }

    /** EVIDEN_95: term >= 10. */
    boolean rule95Term(Evidence evidence) {
        return evidence.getTerm() >= 10;
    }

    /** EVIDEN_96: limitAmount < 25000. */
    boolean rule96LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EVIDEN_97: ratePercent < 1.72. */
    boolean rule97RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("1.72")) < 0;
    }

    /** EVIDEN_98: amount < 250. */
    boolean rule98Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("250")) < 0;
    }
}

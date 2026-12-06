package com.ovenstead.disputes.rules.service;

import com.ovenstead.disputes.rules.domain.Evidence;
import com.ovenstead.disputes.rules.repository.EvidenceRepository;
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
        if (rule2Amount(evidence)) {
            problems.add("EVIDEN_02");
        }
        if (rule3Score(evidence)) {
            problems.add("EVIDEN_03");
        }
        if (rule4Term(evidence)) {
            problems.add("EVIDEN_04");
        }
        if (rule5RatePercent(evidence)) {
            problems.add("EVIDEN_05");
        }
        if (rule6Attempts(evidence)) {
            problems.add("EVIDEN_06");
        }
        if (rule7LimitAmount(evidence)) {
            problems.add("EVIDEN_07");
        }
        if (rule8Priority(evidence)) {
            problems.add("EVIDEN_08");
        }
        if (rule9FeeAmount(evidence)) {
            problems.add("EVIDEN_09");
        }
        if (rule10Amount(evidence)) {
            problems.add("EVIDEN_10");
        }
        if (rule11Score(evidence)) {
            problems.add("EVIDEN_11");
        }
        if (rule12Term(evidence)) {
            problems.add("EVIDEN_12");
        }
        if (rule13RatePercent(evidence)) {
            problems.add("EVIDEN_13");
        }
        if (rule14Attempts(evidence)) {
            problems.add("EVIDEN_14");
        }
        if (rule15LimitAmount(evidence)) {
            problems.add("EVIDEN_15");
        }
        if (rule16Priority(evidence)) {
            problems.add("EVIDEN_16");
        }
        if (rule17FeeAmount(evidence)) {
            problems.add("EVIDEN_17");
        }
        if (rule18Amount(evidence)) {
            problems.add("EVIDEN_18");
        }
        if (rule19Score(evidence)) {
            problems.add("EVIDEN_19");
        }
        if (rule20Term(evidence)) {
            problems.add("EVIDEN_20");
        }
        if (rule21RatePercent(evidence)) {
            problems.add("EVIDEN_21");
        }
        if (rule22Attempts(evidence)) {
            problems.add("EVIDEN_22");
        }
        if (rule23LimitAmount(evidence)) {
            problems.add("EVIDEN_23");
        }
        if (rule24Priority(evidence)) {
            problems.add("EVIDEN_24");
        }
        if (rule25FeeAmount(evidence)) {
            problems.add("EVIDEN_25");
        }
        if (rule26Amount(evidence)) {
            problems.add("EVIDEN_26");
        }
        if (rule27Score(evidence)) {
            problems.add("EVIDEN_27");
        }
        if (rule28Term(evidence)) {
            problems.add("EVIDEN_28");
        }
        if (rule29RatePercent(evidence)) {
            problems.add("EVIDEN_29");
        }
        if (rule30Attempts(evidence)) {
            problems.add("EVIDEN_30");
        }
        if (rule31LimitAmount(evidence)) {
            problems.add("EVIDEN_31");
        }
        if (rule32Priority(evidence)) {
            problems.add("EVIDEN_32");
        }
        if (rule33FeeAmount(evidence)) {
            problems.add("EVIDEN_33");
        }
        if (rule34Amount(evidence)) {
            problems.add("EVIDEN_34");
        }
        if (rule35Score(evidence)) {
            problems.add("EVIDEN_35");
        }
        if (rule36Term(evidence)) {
            problems.add("EVIDEN_36");
        }
        if (rule37RatePercent(evidence)) {
            problems.add("EVIDEN_37");
        }
        if (rule38Attempts(evidence)) {
            problems.add("EVIDEN_38");
        }
        if (rule39LimitAmount(evidence)) {
            problems.add("EVIDEN_39");
        }
        if (rule40Priority(evidence)) {
            problems.add("EVIDEN_40");
        }
        if (rule41FeeAmount(evidence)) {
            problems.add("EVIDEN_41");
        }
        if (rule42Amount(evidence)) {
            problems.add("EVIDEN_42");
        }
        if (rule43Score(evidence)) {
            problems.add("EVIDEN_43");
        }
        if (rule44Term(evidence)) {
            problems.add("EVIDEN_44");
        }
        if (rule45RatePercent(evidence)) {
            problems.add("EVIDEN_45");
        }
        if (rule46Attempts(evidence)) {
            problems.add("EVIDEN_46");
        }
        if (rule47LimitAmount(evidence)) {
            problems.add("EVIDEN_47");
        }
        if (rule48Priority(evidence)) {
            problems.add("EVIDEN_48");
        }
        if (rule49FeeAmount(evidence)) {
            problems.add("EVIDEN_49");
        }
        if (rule50Amount(evidence)) {
            problems.add("EVIDEN_50");
        }
        if (rule51Score(evidence)) {
            problems.add("EVIDEN_51");
        }
        if (rule52Term(evidence)) {
            problems.add("EVIDEN_52");
        }
        if (rule53RatePercent(evidence)) {
            problems.add("EVIDEN_53");
        }
        if (rule54Attempts(evidence)) {
            problems.add("EVIDEN_54");
        }
        if (rule55LimitAmount(evidence)) {
            problems.add("EVIDEN_55");
        }
        if (rule56Priority(evidence)) {
            problems.add("EVIDEN_56");
        }
        if (rule57FeeAmount(evidence)) {
            problems.add("EVIDEN_57");
        }
        if (rule58Amount(evidence)) {
            problems.add("EVIDEN_58");
        }
        if (rule59Score(evidence)) {
            problems.add("EVIDEN_59");
        }
        if (rule60Term(evidence)) {
            problems.add("EVIDEN_60");
        }
        if (rule61RatePercent(evidence)) {
            problems.add("EVIDEN_61");
        }
        if (rule62Attempts(evidence)) {
            problems.add("EVIDEN_62");
        }
        if (rule63LimitAmount(evidence)) {
            problems.add("EVIDEN_63");
        }
        if (rule64Priority(evidence)) {
            problems.add("EVIDEN_64");
        }
        if (rule65FeeAmount(evidence)) {
            problems.add("EVIDEN_65");
        }
        if (rule66Amount(evidence)) {
            problems.add("EVIDEN_66");
        }
        if (rule67Score(evidence)) {
            problems.add("EVIDEN_67");
        }
        if (rule68Term(evidence)) {
            problems.add("EVIDEN_68");
        }
        if (rule69RatePercent(evidence)) {
            problems.add("EVIDEN_69");
        }
        if (rule70Attempts(evidence)) {
            problems.add("EVIDEN_70");
        }
        if (rule71LimitAmount(evidence)) {
            problems.add("EVIDEN_71");
        }
        if (rule72Priority(evidence)) {
            problems.add("EVIDEN_72");
        }
        if (rule73FeeAmount(evidence)) {
            problems.add("EVIDEN_73");
        }
        if (rule74Amount(evidence)) {
            problems.add("EVIDEN_74");
        }
        if (rule75Score(evidence)) {
            problems.add("EVIDEN_75");
        }
        if (rule76Term(evidence)) {
            problems.add("EVIDEN_76");
        }
        if (rule77RatePercent(evidence)) {
            problems.add("EVIDEN_77");
        }
        if (rule78Attempts(evidence)) {
            problems.add("EVIDEN_78");
        }
        if (rule79LimitAmount(evidence)) {
            problems.add("EVIDEN_79");
        }
        if (rule80Priority(evidence)) {
            problems.add("EVIDEN_80");
        }
        if (rule81FeeAmount(evidence)) {
            problems.add("EVIDEN_81");
        }
        if (rule82Amount(evidence)) {
            problems.add("EVIDEN_82");
        }
        if (rule83Score(evidence)) {
            problems.add("EVIDEN_83");
        }
        if (rule84Term(evidence)) {
            problems.add("EVIDEN_84");
        }
        if (rule85RatePercent(evidence)) {
            problems.add("EVIDEN_85");
        }
        if (rule86Attempts(evidence)) {
            problems.add("EVIDEN_86");
        }
        if (rule87LimitAmount(evidence)) {
            problems.add("EVIDEN_87");
        }
        if (rule88Priority(evidence)) {
            problems.add("EVIDEN_88");
        }
        if (rule89FeeAmount(evidence)) {
            problems.add("EVIDEN_89");
        }
        if (rule90Amount(evidence)) {
            problems.add("EVIDEN_90");
        }
        if (rule91Score(evidence)) {
            problems.add("EVIDEN_91");
        }
        if (rule92Term(evidence)) {
            problems.add("EVIDEN_92");
        }
        if (rule93RatePercent(evidence)) {
            problems.add("EVIDEN_93");
        }
        if (rule94Attempts(evidence)) {
            problems.add("EVIDEN_94");
        }
        if (rule95LimitAmount(evidence)) {
            problems.add("EVIDEN_95");
        }
        if (rule96Priority(evidence)) {
            problems.add("EVIDEN_96");
        }
        if (rule97FeeAmount(evidence)) {
            problems.add("EVIDEN_97");
        }
        if (rule98Amount(evidence)) {
            problems.add("EVIDEN_98");
        }
        return problems;
    }

    /** EVIDEN_01: feeAmount < 10000. */
    boolean rule1FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EVIDEN_02: amount >= 250. */
    boolean rule2Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EVIDEN_03: score > 3. */
    boolean rule3Score(Evidence evidence) {
        return evidence.getScore() > 3;
    }

    /** EVIDEN_04: term > 15. */
    boolean rule4Term(Evidence evidence) {
        return evidence.getTerm() > 15;
    }

    /** EVIDEN_05: ratePercent > 9.92. */
    boolean rule5RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("9.92")) > 0;
    }

    /** EVIDEN_06: attempts > 14. */
    boolean rule6Attempts(Evidence evidence) {
        return evidence.getAttempts() > 14;
    }

    /** EVIDEN_07: limitAmount < 2500. */
    boolean rule7LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EVIDEN_08: priority > 29. */
    boolean rule8Priority(Evidence evidence) {
        return evidence.getPriority() > 29;
    }

    /** EVIDEN_09: feeAmount >= 1000. */
    boolean rule9FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EVIDEN_10: amount < 25000. */
    boolean rule10Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EVIDEN_11: score < 4. */
    boolean rule11Score(Evidence evidence) {
        return evidence.getScore() < 4;
    }

    /** EVIDEN_12: term >= 30. */
    boolean rule12Term(Evidence evidence) {
        return evidence.getTerm() >= 30;
    }

    /** EVIDEN_13: ratePercent >= 18.6. */
    boolean rule13RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("18.6")) >= 0;
    }

    /** EVIDEN_14: attempts > 3. */
    boolean rule14Attempts(Evidence evidence) {
        return evidence.getAttempts() > 3;
    }

    /** EVIDEN_15: limitAmount > 10000. */
    boolean rule15LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EVIDEN_16: priority >= 10. */
    boolean rule16Priority(Evidence evidence) {
        return evidence.getPriority() >= 10;
    }

    /** EVIDEN_17: feeAmount >= 25000. */
    boolean rule17FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EVIDEN_18: amount >= 10000. */
    boolean rule18Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EVIDEN_19: score > 17. */
    boolean rule19Score(Evidence evidence) {
        return evidence.getScore() > 17;
    }

    /** EVIDEN_20: term >= 30. */
    boolean rule20Term(Evidence evidence) {
        return evidence.getTerm() >= 30;
    }

    /** EVIDEN_21: ratePercent > 22.11. */
    boolean rule21RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("22.11")) > 0;
    }

    /** EVIDEN_22: attempts >= 33. */
    boolean rule22Attempts(Evidence evidence) {
        return evidence.getAttempts() >= 33;
    }

    /** EVIDEN_23: limitAmount > 2500. */
    boolean rule23LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EVIDEN_24: priority > 36. */
    boolean rule24Priority(Evidence evidence) {
        return evidence.getPriority() > 36;
    }

    /** EVIDEN_25: feeAmount >= 250. */
    boolean rule25FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EVIDEN_26: amount < 2500. */
    boolean rule26Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EVIDEN_27: score > 14. */
    boolean rule27Score(Evidence evidence) {
        return evidence.getScore() > 14;
    }

    /** EVIDEN_28: term >= 17. */
    boolean rule28Term(Evidence evidence) {
        return evidence.getTerm() >= 17;
    }

    /** EVIDEN_29: ratePercent > 6.83. */
    boolean rule29RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("6.83")) > 0;
    }

    /** EVIDEN_30: attempts > 13. */
    boolean rule30Attempts(Evidence evidence) {
        return evidence.getAttempts() > 13;
    }

    /** EVIDEN_31: limitAmount >= 500. */
    boolean rule31LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EVIDEN_32: priority < 34. */
    boolean rule32Priority(Evidence evidence) {
        return evidence.getPriority() < 34;
    }

    /** EVIDEN_33: feeAmount < 5000. */
    boolean rule33FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EVIDEN_34: amount < 5000. */
    boolean rule34Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EVIDEN_35: score >= 3. */
    boolean rule35Score(Evidence evidence) {
        return evidence.getScore() >= 3;
    }

    /** EVIDEN_36: term > 9. */
    boolean rule36Term(Evidence evidence) {
        return evidence.getTerm() > 9;
    }

    /** EVIDEN_37: ratePercent < 26.54. */
    boolean rule37RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("26.54")) < 0;
    }

    /** EVIDEN_38: attempts < 23. */
    boolean rule38Attempts(Evidence evidence) {
        return evidence.getAttempts() < 23;
    }

    /** EVIDEN_39: limitAmount > 1000. */
    boolean rule39LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** EVIDEN_40: priority > 13. */
    boolean rule40Priority(Evidence evidence) {
        return evidence.getPriority() > 13;
    }

    /** EVIDEN_41: feeAmount >= 250. */
    boolean rule41FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EVIDEN_42: amount > 25000. */
    boolean rule42Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** EVIDEN_43: score > 18. */
    boolean rule43Score(Evidence evidence) {
        return evidence.getScore() > 18;
    }

    /** EVIDEN_44: term < 30. */
    boolean rule44Term(Evidence evidence) {
        return evidence.getTerm() < 30;
    }

    /** EVIDEN_45: ratePercent >= 11.0. */
    boolean rule45RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("11.0")) >= 0;
    }

    /** EVIDEN_46: attempts >= 10. */
    boolean rule46Attempts(Evidence evidence) {
        return evidence.getAttempts() >= 10;
    }

    /** EVIDEN_47: limitAmount > 25000. */
    boolean rule47LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** EVIDEN_48: priority > 3. */
    boolean rule48Priority(Evidence evidence) {
        return evidence.getPriority() > 3;
    }

    /** EVIDEN_49: feeAmount > 2500. */
    boolean rule49FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EVIDEN_50: amount < 500. */
    boolean rule50Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** EVIDEN_51: score > 34. */
    boolean rule51Score(Evidence evidence) {
        return evidence.getScore() > 34;
    }

    /** EVIDEN_52: term >= 38. */
    boolean rule52Term(Evidence evidence) {
        return evidence.getTerm() >= 38;
    }

    /** EVIDEN_53: ratePercent > 9.1. */
    boolean rule53RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("9.1")) > 0;
    }

    /** EVIDEN_54: attempts < 23. */
    boolean rule54Attempts(Evidence evidence) {
        return evidence.getAttempts() < 23;
    }

    /** EVIDEN_55: limitAmount >= 10000. */
    boolean rule55LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EVIDEN_56: priority >= 16. */
    boolean rule56Priority(Evidence evidence) {
        return evidence.getPriority() >= 16;
    }

    /** EVIDEN_57: feeAmount > 2500. */
    boolean rule57FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EVIDEN_58: amount >= 2500. */
    boolean rule58Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EVIDEN_59: score < 9. */
    boolean rule59Score(Evidence evidence) {
        return evidence.getScore() < 9;
    }

    /** EVIDEN_60: term > 37. */
    boolean rule60Term(Evidence evidence) {
        return evidence.getTerm() > 37;
    }

    /** EVIDEN_61: ratePercent < 20.64. */
    boolean rule61RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("20.64")) < 0;
    }

    /** EVIDEN_62: attempts >= 38. */
    boolean rule62Attempts(Evidence evidence) {
        return evidence.getAttempts() >= 38;
    }

    /** EVIDEN_63: limitAmount < 25000. */
    boolean rule63LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EVIDEN_64: priority >= 17. */
    boolean rule64Priority(Evidence evidence) {
        return evidence.getPriority() >= 17;
    }

    /** EVIDEN_65: feeAmount > 25000. */
    boolean rule65FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** EVIDEN_66: amount < 5000. */
    boolean rule66Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EVIDEN_67: score >= 12. */
    boolean rule67Score(Evidence evidence) {
        return evidence.getScore() >= 12;
    }

    /** EVIDEN_68: term >= 31. */
    boolean rule68Term(Evidence evidence) {
        return evidence.getTerm() >= 31;
    }

    /** EVIDEN_69: ratePercent > 1.85. */
    boolean rule69RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("1.85")) > 0;
    }

    /** EVIDEN_70: attempts > 15. */
    boolean rule70Attempts(Evidence evidence) {
        return evidence.getAttempts() > 15;
    }

    /** EVIDEN_71: limitAmount > 25000. */
    boolean rule71LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** EVIDEN_72: priority >= 6. */
    boolean rule72Priority(Evidence evidence) {
        return evidence.getPriority() >= 6;
    }

    /** EVIDEN_73: feeAmount > 25000. */
    boolean rule73FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** EVIDEN_74: amount < 1000. */
    boolean rule74Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** EVIDEN_75: score < 3. */
    boolean rule75Score(Evidence evidence) {
        return evidence.getScore() < 3;
    }

    /** EVIDEN_76: term < 4. */
    boolean rule76Term(Evidence evidence) {
        return evidence.getTerm() < 4;
    }

    /** EVIDEN_77: ratePercent < 14.86. */
    boolean rule77RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("14.86")) < 0;
    }

    /** EVIDEN_78: attempts < 25. */
    boolean rule78Attempts(Evidence evidence) {
        return evidence.getAttempts() < 25;
    }

    /** EVIDEN_79: limitAmount >= 500. */
    boolean rule79LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EVIDEN_80: priority > 8. */
    boolean rule80Priority(Evidence evidence) {
        return evidence.getPriority() > 8;
    }

    /** EVIDEN_81: feeAmount > 250. */
    boolean rule81FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EVIDEN_82: amount > 10000. */
    boolean rule82Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EVIDEN_83: score >= 19. */
    boolean rule83Score(Evidence evidence) {
        return evidence.getScore() >= 19;
    }

    /** EVIDEN_84: term < 12. */
    boolean rule84Term(Evidence evidence) {
        return evidence.getTerm() < 12;
    }

    /** EVIDEN_85: ratePercent < 29.1. */
    boolean rule85RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("29.1")) < 0;
    }

    /** EVIDEN_86: attempts >= 40. */
    boolean rule86Attempts(Evidence evidence) {
        return evidence.getAttempts() >= 40;
    }

    /** EVIDEN_87: limitAmount >= 25000. */
    boolean rule87LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EVIDEN_88: priority >= 23. */
    boolean rule88Priority(Evidence evidence) {
        return evidence.getPriority() >= 23;
    }

    /** EVIDEN_89: feeAmount >= 500. */
    boolean rule89FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EVIDEN_90: amount > 2500. */
    boolean rule90Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EVIDEN_91: score > 39. */
    boolean rule91Score(Evidence evidence) {
        return evidence.getScore() > 39;
    }

    /** EVIDEN_92: term >= 28. */
    boolean rule92Term(Evidence evidence) {
        return evidence.getTerm() >= 28;
    }

    /** EVIDEN_93: ratePercent > 23.1. */
    boolean rule93RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("23.1")) > 0;
    }

    /** EVIDEN_94: attempts >= 36. */
    boolean rule94Attempts(Evidence evidence) {
        return evidence.getAttempts() >= 36;
    }

    /** EVIDEN_95: limitAmount >= 2500. */
    boolean rule95LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EVIDEN_96: priority > 4. */
    boolean rule96Priority(Evidence evidence) {
        return evidence.getPriority() > 4;
    }

    /** EVIDEN_97: feeAmount >= 10000. */
    boolean rule97FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EVIDEN_98: amount < 25000. */
    boolean rule98Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }
}

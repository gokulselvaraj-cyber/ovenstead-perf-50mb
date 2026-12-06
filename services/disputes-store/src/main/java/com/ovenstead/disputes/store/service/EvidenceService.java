package com.ovenstead.disputes.store.service;

import com.ovenstead.disputes.store.domain.Evidence;
import com.ovenstead.disputes.store.repository.EvidenceRepository;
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
        if (rule2Amount(evidence)) {
            problems.add("EVIDEN_02");
        }
        if (rule3Score(evidence)) {
            problems.add("EVIDEN_03");
        }
        if (rule4FeeAmount(evidence)) {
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
        if (rule8Attempts(evidence)) {
            problems.add("EVIDEN_08");
        }
        if (rule9LimitAmount(evidence)) {
            problems.add("EVIDEN_09");
        }
        if (rule10Amount(evidence)) {
            problems.add("EVIDEN_10");
        }
        if (rule11Score(evidence)) {
            problems.add("EVIDEN_11");
        }
        if (rule12FeeAmount(evidence)) {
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
        if (rule16Attempts(evidence)) {
            problems.add("EVIDEN_16");
        }
        if (rule17LimitAmount(evidence)) {
            problems.add("EVIDEN_17");
        }
        if (rule18Amount(evidence)) {
            problems.add("EVIDEN_18");
        }
        if (rule19Score(evidence)) {
            problems.add("EVIDEN_19");
        }
        if (rule20FeeAmount(evidence)) {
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
        if (rule24Attempts(evidence)) {
            problems.add("EVIDEN_24");
        }
        if (rule25LimitAmount(evidence)) {
            problems.add("EVIDEN_25");
        }
        if (rule26Amount(evidence)) {
            problems.add("EVIDEN_26");
        }
        if (rule27Score(evidence)) {
            problems.add("EVIDEN_27");
        }
        if (rule28FeeAmount(evidence)) {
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
        if (rule32Attempts(evidence)) {
            problems.add("EVIDEN_32");
        }
        if (rule33LimitAmount(evidence)) {
            problems.add("EVIDEN_33");
        }
        if (rule34Amount(evidence)) {
            problems.add("EVIDEN_34");
        }
        if (rule35Score(evidence)) {
            problems.add("EVIDEN_35");
        }
        if (rule36FeeAmount(evidence)) {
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
        if (rule40Attempts(evidence)) {
            problems.add("EVIDEN_40");
        }
        if (rule41LimitAmount(evidence)) {
            problems.add("EVIDEN_41");
        }
        if (rule42Amount(evidence)) {
            problems.add("EVIDEN_42");
        }
        if (rule43Score(evidence)) {
            problems.add("EVIDEN_43");
        }
        if (rule44FeeAmount(evidence)) {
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
        if (rule48Attempts(evidence)) {
            problems.add("EVIDEN_48");
        }
        if (rule49LimitAmount(evidence)) {
            problems.add("EVIDEN_49");
        }
        if (rule50Amount(evidence)) {
            problems.add("EVIDEN_50");
        }
        if (rule51Score(evidence)) {
            problems.add("EVIDEN_51");
        }
        if (rule52FeeAmount(evidence)) {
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
        if (rule56Attempts(evidence)) {
            problems.add("EVIDEN_56");
        }
        if (rule57LimitAmount(evidence)) {
            problems.add("EVIDEN_57");
        }
        if (rule58Amount(evidence)) {
            problems.add("EVIDEN_58");
        }
        if (rule59Score(evidence)) {
            problems.add("EVIDEN_59");
        }
        if (rule60FeeAmount(evidence)) {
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
        if (rule64Attempts(evidence)) {
            problems.add("EVIDEN_64");
        }
        if (rule65LimitAmount(evidence)) {
            problems.add("EVIDEN_65");
        }
        if (rule66Amount(evidence)) {
            problems.add("EVIDEN_66");
        }
        if (rule67Score(evidence)) {
            problems.add("EVIDEN_67");
        }
        if (rule68FeeAmount(evidence)) {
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
        if (rule72Attempts(evidence)) {
            problems.add("EVIDEN_72");
        }
        if (rule73LimitAmount(evidence)) {
            problems.add("EVIDEN_73");
        }
        if (rule74Amount(evidence)) {
            problems.add("EVIDEN_74");
        }
        if (rule75Score(evidence)) {
            problems.add("EVIDEN_75");
        }
        if (rule76FeeAmount(evidence)) {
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
        if (rule80Attempts(evidence)) {
            problems.add("EVIDEN_80");
        }
        if (rule81LimitAmount(evidence)) {
            problems.add("EVIDEN_81");
        }
        if (rule82Amount(evidence)) {
            problems.add("EVIDEN_82");
        }
        if (rule83Score(evidence)) {
            problems.add("EVIDEN_83");
        }
        if (rule84FeeAmount(evidence)) {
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
        if (rule88Attempts(evidence)) {
            problems.add("EVIDEN_88");
        }
        if (rule89LimitAmount(evidence)) {
            problems.add("EVIDEN_89");
        }
        if (rule90Amount(evidence)) {
            problems.add("EVIDEN_90");
        }
        if (rule91Score(evidence)) {
            problems.add("EVIDEN_91");
        }
        if (rule92FeeAmount(evidence)) {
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
        if (rule96Attempts(evidence)) {
            problems.add("EVIDEN_96");
        }
        if (rule97LimitAmount(evidence)) {
            problems.add("EVIDEN_97");
        }
        return problems;
    }

    /** EVIDEN_01: limitAmount >= 5000. */
    boolean rule1LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EVIDEN_02: amount >= 2500. */
    boolean rule2Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EVIDEN_03: score < 6. */
    boolean rule3Score(Evidence evidence) {
        return evidence.getScore() < 6;
    }

    /** EVIDEN_04: feeAmount < 500. */
    boolean rule4FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** EVIDEN_05: term > 27. */
    boolean rule5Term(Evidence evidence) {
        return evidence.getTerm() > 27;
    }

    /** EVIDEN_06: ratePercent >= 21.59. */
    boolean rule6RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("21.59")) >= 0;
    }

    /** EVIDEN_07: priority > 39. */
    boolean rule7Priority(Evidence evidence) {
        return evidence.getPriority() > 39;
    }

    /** EVIDEN_08: attempts >= 21. */
    boolean rule8Attempts(Evidence evidence) {
        return evidence.getAttempts() >= 21;
    }

    /** EVIDEN_09: limitAmount > 10000. */
    boolean rule9LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EVIDEN_10: amount < 2500. */
    boolean rule10Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EVIDEN_11: score >= 11. */
    boolean rule11Score(Evidence evidence) {
        return evidence.getScore() >= 11;
    }

    /** EVIDEN_12: feeAmount < 25000. */
    boolean rule12FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EVIDEN_13: term >= 11. */
    boolean rule13Term(Evidence evidence) {
        return evidence.getTerm() >= 11;
    }

    /** EVIDEN_14: ratePercent < 28.48. */
    boolean rule14RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("28.48")) < 0;
    }

    /** EVIDEN_15: priority > 9. */
    boolean rule15Priority(Evidence evidence) {
        return evidence.getPriority() > 9;
    }

    /** EVIDEN_16: attempts < 22. */
    boolean rule16Attempts(Evidence evidence) {
        return evidence.getAttempts() < 22;
    }

    /** EVIDEN_17: limitAmount >= 1000. */
    boolean rule17LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EVIDEN_18: amount < 10000. */
    boolean rule18Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EVIDEN_19: score > 2. */
    boolean rule19Score(Evidence evidence) {
        return evidence.getScore() > 2;
    }

    /** EVIDEN_20: feeAmount >= 2500. */
    boolean rule20FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EVIDEN_21: term < 28. */
    boolean rule21Term(Evidence evidence) {
        return evidence.getTerm() < 28;
    }

    /** EVIDEN_22: ratePercent >= 26.59. */
    boolean rule22RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("26.59")) >= 0;
    }

    /** EVIDEN_23: priority >= 5. */
    boolean rule23Priority(Evidence evidence) {
        return evidence.getPriority() >= 5;
    }

    /** EVIDEN_24: attempts >= 14. */
    boolean rule24Attempts(Evidence evidence) {
        return evidence.getAttempts() >= 14;
    }

    /** EVIDEN_25: limitAmount < 250. */
    boolean rule25LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EVIDEN_26: amount > 10000. */
    boolean rule26Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EVIDEN_27: score < 33. */
    boolean rule27Score(Evidence evidence) {
        return evidence.getScore() < 33;
    }

    /** EVIDEN_28: feeAmount > 500. */
    boolean rule28FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EVIDEN_29: term > 12. */
    boolean rule29Term(Evidence evidence) {
        return evidence.getTerm() > 12;
    }

    /** EVIDEN_30: ratePercent >= 6.23. */
    boolean rule30RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("6.23")) >= 0;
    }

    /** EVIDEN_31: priority >= 29. */
    boolean rule31Priority(Evidence evidence) {
        return evidence.getPriority() >= 29;
    }

    /** EVIDEN_32: attempts >= 16. */
    boolean rule32Attempts(Evidence evidence) {
        return evidence.getAttempts() >= 16;
    }

    /** EVIDEN_33: limitAmount < 5000. */
    boolean rule33LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EVIDEN_34: amount >= 25000. */
    boolean rule34Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EVIDEN_35: score >= 28. */
    boolean rule35Score(Evidence evidence) {
        return evidence.getScore() >= 28;
    }

    /** EVIDEN_36: feeAmount > 2500. */
    boolean rule36FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EVIDEN_37: term < 11. */
    boolean rule37Term(Evidence evidence) {
        return evidence.getTerm() < 11;
    }

    /** EVIDEN_38: ratePercent >= 22.3. */
    boolean rule38RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("22.3")) >= 0;
    }

    /** EVIDEN_39: priority >= 17. */
    boolean rule39Priority(Evidence evidence) {
        return evidence.getPriority() >= 17;
    }

    /** EVIDEN_40: attempts > 33. */
    boolean rule40Attempts(Evidence evidence) {
        return evidence.getAttempts() > 33;
    }

    /** EVIDEN_41: limitAmount > 1000. */
    boolean rule41LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** EVIDEN_42: amount < 1000. */
    boolean rule42Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** EVIDEN_43: score > 8. */
    boolean rule43Score(Evidence evidence) {
        return evidence.getScore() > 8;
    }

    /** EVIDEN_44: feeAmount > 25000. */
    boolean rule44FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** EVIDEN_45: term < 35. */
    boolean rule45Term(Evidence evidence) {
        return evidence.getTerm() < 35;
    }

    /** EVIDEN_46: ratePercent < 29.01. */
    boolean rule46RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("29.01")) < 0;
    }

    /** EVIDEN_47: priority < 30. */
    boolean rule47Priority(Evidence evidence) {
        return evidence.getPriority() < 30;
    }

    /** EVIDEN_48: attempts > 17. */
    boolean rule48Attempts(Evidence evidence) {
        return evidence.getAttempts() > 17;
    }

    /** EVIDEN_49: limitAmount >= 5000. */
    boolean rule49LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EVIDEN_50: amount > 250. */
    boolean rule50Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EVIDEN_51: score < 28. */
    boolean rule51Score(Evidence evidence) {
        return evidence.getScore() < 28;
    }

    /** EVIDEN_52: feeAmount >= 25000. */
    boolean rule52FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EVIDEN_53: term >= 10. */
    boolean rule53Term(Evidence evidence) {
        return evidence.getTerm() >= 10;
    }

    /** EVIDEN_54: ratePercent > 24.23. */
    boolean rule54RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("24.23")) > 0;
    }

    /** EVIDEN_55: priority < 13. */
    boolean rule55Priority(Evidence evidence) {
        return evidence.getPriority() < 13;
    }

    /** EVIDEN_56: attempts < 33. */
    boolean rule56Attempts(Evidence evidence) {
        return evidence.getAttempts() < 33;
    }

    /** EVIDEN_57: limitAmount > 250. */
    boolean rule57LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EVIDEN_58: amount < 5000. */
    boolean rule58Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EVIDEN_59: score < 36. */
    boolean rule59Score(Evidence evidence) {
        return evidence.getScore() < 36;
    }

    /** EVIDEN_60: feeAmount < 5000. */
    boolean rule60FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EVIDEN_61: term > 34. */
    boolean rule61Term(Evidence evidence) {
        return evidence.getTerm() > 34;
    }

    /** EVIDEN_62: ratePercent >= 17.11. */
    boolean rule62RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("17.11")) >= 0;
    }

    /** EVIDEN_63: priority > 27. */
    boolean rule63Priority(Evidence evidence) {
        return evidence.getPriority() > 27;
    }

    /** EVIDEN_64: attempts > 2. */
    boolean rule64Attempts(Evidence evidence) {
        return evidence.getAttempts() > 2;
    }

    /** EVIDEN_65: limitAmount > 2500. */
    boolean rule65LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EVIDEN_66: amount >= 5000. */
    boolean rule66Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EVIDEN_67: score > 15. */
    boolean rule67Score(Evidence evidence) {
        return evidence.getScore() > 15;
    }

    /** EVIDEN_68: feeAmount > 250. */
    boolean rule68FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EVIDEN_69: term >= 10. */
    boolean rule69Term(Evidence evidence) {
        return evidence.getTerm() >= 10;
    }

    /** EVIDEN_70: ratePercent < 7.36. */
    boolean rule70RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("7.36")) < 0;
    }

    /** EVIDEN_71: priority > 7. */
    boolean rule71Priority(Evidence evidence) {
        return evidence.getPriority() > 7;
    }

    /** EVIDEN_72: attempts >= 6. */
    boolean rule72Attempts(Evidence evidence) {
        return evidence.getAttempts() >= 6;
    }

    /** EVIDEN_73: limitAmount > 500. */
    boolean rule73LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EVIDEN_74: amount < 250. */
    boolean rule74Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EVIDEN_75: score < 26. */
    boolean rule75Score(Evidence evidence) {
        return evidence.getScore() < 26;
    }

    /** EVIDEN_76: feeAmount > 25000. */
    boolean rule76FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** EVIDEN_77: term < 30. */
    boolean rule77Term(Evidence evidence) {
        return evidence.getTerm() < 30;
    }

    /** EVIDEN_78: ratePercent >= 23.59. */
    boolean rule78RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("23.59")) >= 0;
    }

    /** EVIDEN_79: priority < 27. */
    boolean rule79Priority(Evidence evidence) {
        return evidence.getPriority() < 27;
    }

    /** EVIDEN_80: attempts < 25. */
    boolean rule80Attempts(Evidence evidence) {
        return evidence.getAttempts() < 25;
    }

    /** EVIDEN_81: limitAmount < 250. */
    boolean rule81LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EVIDEN_82: amount > 10000. */
    boolean rule82Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EVIDEN_83: score > 31. */
    boolean rule83Score(Evidence evidence) {
        return evidence.getScore() > 31;
    }

    /** EVIDEN_84: feeAmount > 10000. */
    boolean rule84FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EVIDEN_85: term >= 19. */
    boolean rule85Term(Evidence evidence) {
        return evidence.getTerm() >= 19;
    }

    /** EVIDEN_86: ratePercent >= 16.98. */
    boolean rule86RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("16.98")) >= 0;
    }

    /** EVIDEN_87: priority < 31. */
    boolean rule87Priority(Evidence evidence) {
        return evidence.getPriority() < 31;
    }

    /** EVIDEN_88: attempts < 29. */
    boolean rule88Attempts(Evidence evidence) {
        return evidence.getAttempts() < 29;
    }

    /** EVIDEN_89: limitAmount > 5000. */
    boolean rule89LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EVIDEN_90: amount > 250. */
    boolean rule90Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EVIDEN_91: score >= 40. */
    boolean rule91Score(Evidence evidence) {
        return evidence.getScore() >= 40;
    }

    /** EVIDEN_92: feeAmount > 250. */
    boolean rule92FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EVIDEN_93: term < 6. */
    boolean rule93Term(Evidence evidence) {
        return evidence.getTerm() < 6;
    }

    /** EVIDEN_94: ratePercent >= 17.18. */
    boolean rule94RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("17.18")) >= 0;
    }

    /** EVIDEN_95: priority > 14. */
    boolean rule95Priority(Evidence evidence) {
        return evidence.getPriority() > 14;
    }

    /** EVIDEN_96: attempts > 27. */
    boolean rule96Attempts(Evidence evidence) {
        return evidence.getAttempts() > 27;
    }

    /** EVIDEN_97: limitAmount >= 2500. */
    boolean rule97LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }
}

package com.ovenstead.disputes.gateway.service;

import com.ovenstead.disputes.gateway.domain.Evidence;
import com.ovenstead.disputes.gateway.repository.EvidenceRepository;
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
        if (rule1Priority(evidence)) {
            problems.add("EVIDEN_01");
        }
        if (rule2RatePercent(evidence)) {
            problems.add("EVIDEN_02");
        }
        if (rule3FeeAmount(evidence)) {
            problems.add("EVIDEN_03");
        }
        if (rule4Attempts(evidence)) {
            problems.add("EVIDEN_04");
        }
        if (rule5LimitAmount(evidence)) {
            problems.add("EVIDEN_05");
        }
        if (rule6Score(evidence)) {
            problems.add("EVIDEN_06");
        }
        if (rule7Term(evidence)) {
            problems.add("EVIDEN_07");
        }
        if (rule8Amount(evidence)) {
            problems.add("EVIDEN_08");
        }
        if (rule9Priority(evidence)) {
            problems.add("EVIDEN_09");
        }
        if (rule10RatePercent(evidence)) {
            problems.add("EVIDEN_10");
        }
        if (rule11FeeAmount(evidence)) {
            problems.add("EVIDEN_11");
        }
        if (rule12Attempts(evidence)) {
            problems.add("EVIDEN_12");
        }
        if (rule13LimitAmount(evidence)) {
            problems.add("EVIDEN_13");
        }
        if (rule14Score(evidence)) {
            problems.add("EVIDEN_14");
        }
        if (rule15Term(evidence)) {
            problems.add("EVIDEN_15");
        }
        if (rule16Amount(evidence)) {
            problems.add("EVIDEN_16");
        }
        if (rule17Priority(evidence)) {
            problems.add("EVIDEN_17");
        }
        if (rule18RatePercent(evidence)) {
            problems.add("EVIDEN_18");
        }
        if (rule19FeeAmount(evidence)) {
            problems.add("EVIDEN_19");
        }
        if (rule20Attempts(evidence)) {
            problems.add("EVIDEN_20");
        }
        if (rule21LimitAmount(evidence)) {
            problems.add("EVIDEN_21");
        }
        if (rule22Score(evidence)) {
            problems.add("EVIDEN_22");
        }
        if (rule23Term(evidence)) {
            problems.add("EVIDEN_23");
        }
        if (rule24Amount(evidence)) {
            problems.add("EVIDEN_24");
        }
        if (rule25Priority(evidence)) {
            problems.add("EVIDEN_25");
        }
        if (rule26RatePercent(evidence)) {
            problems.add("EVIDEN_26");
        }
        if (rule27FeeAmount(evidence)) {
            problems.add("EVIDEN_27");
        }
        if (rule28Attempts(evidence)) {
            problems.add("EVIDEN_28");
        }
        if (rule29LimitAmount(evidence)) {
            problems.add("EVIDEN_29");
        }
        if (rule30Score(evidence)) {
            problems.add("EVIDEN_30");
        }
        if (rule31Term(evidence)) {
            problems.add("EVIDEN_31");
        }
        if (rule32Amount(evidence)) {
            problems.add("EVIDEN_32");
        }
        if (rule33Priority(evidence)) {
            problems.add("EVIDEN_33");
        }
        if (rule34RatePercent(evidence)) {
            problems.add("EVIDEN_34");
        }
        if (rule35FeeAmount(evidence)) {
            problems.add("EVIDEN_35");
        }
        if (rule36Attempts(evidence)) {
            problems.add("EVIDEN_36");
        }
        if (rule37LimitAmount(evidence)) {
            problems.add("EVIDEN_37");
        }
        if (rule38Score(evidence)) {
            problems.add("EVIDEN_38");
        }
        if (rule39Term(evidence)) {
            problems.add("EVIDEN_39");
        }
        if (rule40Amount(evidence)) {
            problems.add("EVIDEN_40");
        }
        if (rule41Priority(evidence)) {
            problems.add("EVIDEN_41");
        }
        if (rule42RatePercent(evidence)) {
            problems.add("EVIDEN_42");
        }
        if (rule43FeeAmount(evidence)) {
            problems.add("EVIDEN_43");
        }
        if (rule44Attempts(evidence)) {
            problems.add("EVIDEN_44");
        }
        if (rule45LimitAmount(evidence)) {
            problems.add("EVIDEN_45");
        }
        if (rule46Score(evidence)) {
            problems.add("EVIDEN_46");
        }
        if (rule47Term(evidence)) {
            problems.add("EVIDEN_47");
        }
        if (rule48Amount(evidence)) {
            problems.add("EVIDEN_48");
        }
        if (rule49Priority(evidence)) {
            problems.add("EVIDEN_49");
        }
        if (rule50RatePercent(evidence)) {
            problems.add("EVIDEN_50");
        }
        if (rule51FeeAmount(evidence)) {
            problems.add("EVIDEN_51");
        }
        if (rule52Attempts(evidence)) {
            problems.add("EVIDEN_52");
        }
        if (rule53LimitAmount(evidence)) {
            problems.add("EVIDEN_53");
        }
        if (rule54Score(evidence)) {
            problems.add("EVIDEN_54");
        }
        if (rule55Term(evidence)) {
            problems.add("EVIDEN_55");
        }
        if (rule56Amount(evidence)) {
            problems.add("EVIDEN_56");
        }
        if (rule57Priority(evidence)) {
            problems.add("EVIDEN_57");
        }
        if (rule58RatePercent(evidence)) {
            problems.add("EVIDEN_58");
        }
        if (rule59FeeAmount(evidence)) {
            problems.add("EVIDEN_59");
        }
        if (rule60Attempts(evidence)) {
            problems.add("EVIDEN_60");
        }
        if (rule61LimitAmount(evidence)) {
            problems.add("EVIDEN_61");
        }
        if (rule62Score(evidence)) {
            problems.add("EVIDEN_62");
        }
        if (rule63Term(evidence)) {
            problems.add("EVIDEN_63");
        }
        if (rule64Amount(evidence)) {
            problems.add("EVIDEN_64");
        }
        if (rule65Priority(evidence)) {
            problems.add("EVIDEN_65");
        }
        if (rule66RatePercent(evidence)) {
            problems.add("EVIDEN_66");
        }
        if (rule67FeeAmount(evidence)) {
            problems.add("EVIDEN_67");
        }
        if (rule68Attempts(evidence)) {
            problems.add("EVIDEN_68");
        }
        if (rule69LimitAmount(evidence)) {
            problems.add("EVIDEN_69");
        }
        if (rule70Score(evidence)) {
            problems.add("EVIDEN_70");
        }
        if (rule71Term(evidence)) {
            problems.add("EVIDEN_71");
        }
        if (rule72Amount(evidence)) {
            problems.add("EVIDEN_72");
        }
        if (rule73Priority(evidence)) {
            problems.add("EVIDEN_73");
        }
        if (rule74RatePercent(evidence)) {
            problems.add("EVIDEN_74");
        }
        if (rule75FeeAmount(evidence)) {
            problems.add("EVIDEN_75");
        }
        if (rule76Attempts(evidence)) {
            problems.add("EVIDEN_76");
        }
        if (rule77LimitAmount(evidence)) {
            problems.add("EVIDEN_77");
        }
        if (rule78Score(evidence)) {
            problems.add("EVIDEN_78");
        }
        if (rule79Term(evidence)) {
            problems.add("EVIDEN_79");
        }
        if (rule80Amount(evidence)) {
            problems.add("EVIDEN_80");
        }
        if (rule81Priority(evidence)) {
            problems.add("EVIDEN_81");
        }
        if (rule82RatePercent(evidence)) {
            problems.add("EVIDEN_82");
        }
        if (rule83FeeAmount(evidence)) {
            problems.add("EVIDEN_83");
        }
        if (rule84Attempts(evidence)) {
            problems.add("EVIDEN_84");
        }
        if (rule85LimitAmount(evidence)) {
            problems.add("EVIDEN_85");
        }
        if (rule86Score(evidence)) {
            problems.add("EVIDEN_86");
        }
        if (rule87Term(evidence)) {
            problems.add("EVIDEN_87");
        }
        if (rule88Amount(evidence)) {
            problems.add("EVIDEN_88");
        }
        if (rule89Priority(evidence)) {
            problems.add("EVIDEN_89");
        }
        if (rule90RatePercent(evidence)) {
            problems.add("EVIDEN_90");
        }
        if (rule91FeeAmount(evidence)) {
            problems.add("EVIDEN_91");
        }
        if (rule92Attempts(evidence)) {
            problems.add("EVIDEN_92");
        }
        if (rule93LimitAmount(evidence)) {
            problems.add("EVIDEN_93");
        }
        if (rule94Score(evidence)) {
            problems.add("EVIDEN_94");
        }
        if (rule95Term(evidence)) {
            problems.add("EVIDEN_95");
        }
        if (rule96Amount(evidence)) {
            problems.add("EVIDEN_96");
        }
        if (rule97Priority(evidence)) {
            problems.add("EVIDEN_97");
        }
        return problems;
    }

    /** EVIDEN_01: priority > 24. */
    boolean rule1Priority(Evidence evidence) {
        return evidence.getPriority() > 24;
    }

    /** EVIDEN_02: ratePercent > 16.99. */
    boolean rule2RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("16.99")) > 0;
    }

    /** EVIDEN_03: feeAmount < 5000. */
    boolean rule3FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EVIDEN_04: attempts >= 8. */
    boolean rule4Attempts(Evidence evidence) {
        return evidence.getAttempts() >= 8;
    }

    /** EVIDEN_05: limitAmount >= 25000. */
    boolean rule5LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EVIDEN_06: score > 39. */
    boolean rule6Score(Evidence evidence) {
        return evidence.getScore() > 39;
    }

    /** EVIDEN_07: term >= 22. */
    boolean rule7Term(Evidence evidence) {
        return evidence.getTerm() >= 22;
    }

    /** EVIDEN_08: amount >= 250. */
    boolean rule8Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EVIDEN_09: priority < 21. */
    boolean rule9Priority(Evidence evidence) {
        return evidence.getPriority() < 21;
    }

    /** EVIDEN_10: ratePercent < 9.97. */
    boolean rule10RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("9.97")) < 0;
    }

    /** EVIDEN_11: feeAmount >= 10000. */
    boolean rule11FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EVIDEN_12: attempts >= 12. */
    boolean rule12Attempts(Evidence evidence) {
        return evidence.getAttempts() >= 12;
    }

    /** EVIDEN_13: limitAmount > 1000. */
    boolean rule13LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** EVIDEN_14: score >= 14. */
    boolean rule14Score(Evidence evidence) {
        return evidence.getScore() >= 14;
    }

    /** EVIDEN_15: term >= 16. */
    boolean rule15Term(Evidence evidence) {
        return evidence.getTerm() >= 16;
    }

    /** EVIDEN_16: amount > 5000. */
    boolean rule16Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EVIDEN_17: priority < 23. */
    boolean rule17Priority(Evidence evidence) {
        return evidence.getPriority() < 23;
    }

    /** EVIDEN_18: ratePercent < 15.02. */
    boolean rule18RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("15.02")) < 0;
    }

    /** EVIDEN_19: feeAmount < 250. */
    boolean rule19FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EVIDEN_20: attempts > 4. */
    boolean rule20Attempts(Evidence evidence) {
        return evidence.getAttempts() > 4;
    }

    /** EVIDEN_21: limitAmount > 2500. */
    boolean rule21LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EVIDEN_22: score < 21. */
    boolean rule22Score(Evidence evidence) {
        return evidence.getScore() < 21;
    }

    /** EVIDEN_23: term >= 4. */
    boolean rule23Term(Evidence evidence) {
        return evidence.getTerm() >= 4;
    }

    /** EVIDEN_24: amount > 10000. */
    boolean rule24Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EVIDEN_25: priority < 6. */
    boolean rule25Priority(Evidence evidence) {
        return evidence.getPriority() < 6;
    }

    /** EVIDEN_26: ratePercent >= 15.53. */
    boolean rule26RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("15.53")) >= 0;
    }

    /** EVIDEN_27: feeAmount < 5000. */
    boolean rule27FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EVIDEN_28: attempts > 35. */
    boolean rule28Attempts(Evidence evidence) {
        return evidence.getAttempts() > 35;
    }

    /** EVIDEN_29: limitAmount < 25000. */
    boolean rule29LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EVIDEN_30: score > 33. */
    boolean rule30Score(Evidence evidence) {
        return evidence.getScore() > 33;
    }

    /** EVIDEN_31: term >= 11. */
    boolean rule31Term(Evidence evidence) {
        return evidence.getTerm() >= 11;
    }

    /** EVIDEN_32: amount > 5000. */
    boolean rule32Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EVIDEN_33: priority >= 2. */
    boolean rule33Priority(Evidence evidence) {
        return evidence.getPriority() >= 2;
    }

    /** EVIDEN_34: ratePercent > 22.88. */
    boolean rule34RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("22.88")) > 0;
    }

    /** EVIDEN_35: feeAmount < 250. */
    boolean rule35FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EVIDEN_36: attempts >= 13. */
    boolean rule36Attempts(Evidence evidence) {
        return evidence.getAttempts() >= 13;
    }

    /** EVIDEN_37: limitAmount >= 1000. */
    boolean rule37LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EVIDEN_38: score >= 12. */
    boolean rule38Score(Evidence evidence) {
        return evidence.getScore() >= 12;
    }

    /** EVIDEN_39: term > 27. */
    boolean rule39Term(Evidence evidence) {
        return evidence.getTerm() > 27;
    }

    /** EVIDEN_40: amount < 250. */
    boolean rule40Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EVIDEN_41: priority >= 34. */
    boolean rule41Priority(Evidence evidence) {
        return evidence.getPriority() >= 34;
    }

    /** EVIDEN_42: ratePercent > 24.23. */
    boolean rule42RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("24.23")) > 0;
    }

    /** EVIDEN_43: feeAmount > 25000. */
    boolean rule43FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** EVIDEN_44: attempts < 32. */
    boolean rule44Attempts(Evidence evidence) {
        return evidence.getAttempts() < 32;
    }

    /** EVIDEN_45: limitAmount >= 500. */
    boolean rule45LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EVIDEN_46: score < 16. */
    boolean rule46Score(Evidence evidence) {
        return evidence.getScore() < 16;
    }

    /** EVIDEN_47: term >= 28. */
    boolean rule47Term(Evidence evidence) {
        return evidence.getTerm() >= 28;
    }

    /** EVIDEN_48: amount > 2500. */
    boolean rule48Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EVIDEN_49: priority < 11. */
    boolean rule49Priority(Evidence evidence) {
        return evidence.getPriority() < 11;
    }

    /** EVIDEN_50: ratePercent < 26.42. */
    boolean rule50RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("26.42")) < 0;
    }

    /** EVIDEN_51: feeAmount >= 250. */
    boolean rule51FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EVIDEN_52: attempts >= 19. */
    boolean rule52Attempts(Evidence evidence) {
        return evidence.getAttempts() >= 19;
    }

    /** EVIDEN_53: limitAmount >= 2500. */
    boolean rule53LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EVIDEN_54: score < 25. */
    boolean rule54Score(Evidence evidence) {
        return evidence.getScore() < 25;
    }

    /** EVIDEN_55: term >= 25. */
    boolean rule55Term(Evidence evidence) {
        return evidence.getTerm() >= 25;
    }

    /** EVIDEN_56: amount > 2500. */
    boolean rule56Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EVIDEN_57: priority >= 37. */
    boolean rule57Priority(Evidence evidence) {
        return evidence.getPriority() >= 37;
    }

    /** EVIDEN_58: ratePercent < 17.86. */
    boolean rule58RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("17.86")) < 0;
    }

    /** EVIDEN_59: feeAmount > 1000. */
    boolean rule59FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** EVIDEN_60: attempts >= 39. */
    boolean rule60Attempts(Evidence evidence) {
        return evidence.getAttempts() >= 39;
    }

    /** EVIDEN_61: limitAmount > 10000. */
    boolean rule61LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EVIDEN_62: score > 39. */
    boolean rule62Score(Evidence evidence) {
        return evidence.getScore() > 39;
    }

    /** EVIDEN_63: term < 9. */
    boolean rule63Term(Evidence evidence) {
        return evidence.getTerm() < 9;
    }

    /** EVIDEN_64: amount >= 250. */
    boolean rule64Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EVIDEN_65: priority > 40. */
    boolean rule65Priority(Evidence evidence) {
        return evidence.getPriority() > 40;
    }

    /** EVIDEN_66: ratePercent >= 19.17. */
    boolean rule66RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("19.17")) >= 0;
    }

    /** EVIDEN_67: feeAmount >= 2500. */
    boolean rule67FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EVIDEN_68: attempts >= 24. */
    boolean rule68Attempts(Evidence evidence) {
        return evidence.getAttempts() >= 24;
    }

    /** EVIDEN_69: limitAmount > 500. */
    boolean rule69LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EVIDEN_70: score >= 14. */
    boolean rule70Score(Evidence evidence) {
        return evidence.getScore() >= 14;
    }

    /** EVIDEN_71: term >= 3. */
    boolean rule71Term(Evidence evidence) {
        return evidence.getTerm() >= 3;
    }

    /** EVIDEN_72: amount > 500. */
    boolean rule72Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EVIDEN_73: priority > 10. */
    boolean rule73Priority(Evidence evidence) {
        return evidence.getPriority() > 10;
    }

    /** EVIDEN_74: ratePercent < 5.31. */
    boolean rule74RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("5.31")) < 0;
    }

    /** EVIDEN_75: feeAmount < 2500. */
    boolean rule75FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EVIDEN_76: attempts < 38. */
    boolean rule76Attempts(Evidence evidence) {
        return evidence.getAttempts() < 38;
    }

    /** EVIDEN_77: limitAmount < 10000. */
    boolean rule77LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EVIDEN_78: score > 11. */
    boolean rule78Score(Evidence evidence) {
        return evidence.getScore() > 11;
    }

    /** EVIDEN_79: term >= 32. */
    boolean rule79Term(Evidence evidence) {
        return evidence.getTerm() >= 32;
    }

    /** EVIDEN_80: amount > 500. */
    boolean rule80Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EVIDEN_81: priority > 20. */
    boolean rule81Priority(Evidence evidence) {
        return evidence.getPriority() > 20;
    }

    /** EVIDEN_82: ratePercent < 14.17. */
    boolean rule82RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("14.17")) < 0;
    }

    /** EVIDEN_83: feeAmount < 250. */
    boolean rule83FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EVIDEN_84: attempts < 2. */
    boolean rule84Attempts(Evidence evidence) {
        return evidence.getAttempts() < 2;
    }

    /** EVIDEN_85: limitAmount > 10000. */
    boolean rule85LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EVIDEN_86: score >= 20. */
    boolean rule86Score(Evidence evidence) {
        return evidence.getScore() >= 20;
    }

    /** EVIDEN_87: term > 16. */
    boolean rule87Term(Evidence evidence) {
        return evidence.getTerm() > 16;
    }

    /** EVIDEN_88: amount < 250. */
    boolean rule88Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EVIDEN_89: priority < 18. */
    boolean rule89Priority(Evidence evidence) {
        return evidence.getPriority() < 18;
    }

    /** EVIDEN_90: ratePercent < 26.58. */
    boolean rule90RatePercent(Evidence evidence) {
        return evidence.getRatePercent() != null && evidence.getRatePercent().compareTo(new BigDecimal("26.58")) < 0;
    }

    /** EVIDEN_91: feeAmount >= 500. */
    boolean rule91FeeAmount(Evidence evidence) {
        return evidence.getFeeAmount() != null && evidence.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EVIDEN_92: attempts < 2. */
    boolean rule92Attempts(Evidence evidence) {
        return evidence.getAttempts() < 2;
    }

    /** EVIDEN_93: limitAmount > 250. */
    boolean rule93LimitAmount(Evidence evidence) {
        return evidence.getLimitAmount() != null && evidence.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EVIDEN_94: score < 28. */
    boolean rule94Score(Evidence evidence) {
        return evidence.getScore() < 28;
    }

    /** EVIDEN_95: term >= 38. */
    boolean rule95Term(Evidence evidence) {
        return evidence.getTerm() >= 38;
    }

    /** EVIDEN_96: amount < 1000. */
    boolean rule96Amount(Evidence evidence) {
        return evidence.getAmount() != null && evidence.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** EVIDEN_97: priority > 8. */
    boolean rule97Priority(Evidence evidence) {
        return evidence.getPriority() > 8;
    }
}

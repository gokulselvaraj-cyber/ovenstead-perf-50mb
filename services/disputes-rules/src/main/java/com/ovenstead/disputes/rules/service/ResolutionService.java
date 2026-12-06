package com.ovenstead.disputes.rules.service;

import com.ovenstead.disputes.rules.domain.Resolution;
import com.ovenstead.disputes.rules.repository.ResolutionRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Resolution. Thresholds agreed with the disputes product owner. */
public class ResolutionService {

    private final ResolutionRepository repository;

    public ResolutionService(ResolutionRepository repository) {
        this.repository = repository;
    }

    public Resolution create(Resolution resolution) {
        List<String> problems = validate(resolution);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(resolution);
    }

    public List<String> validate(Resolution resolution) {
        List<String> problems = new ArrayList<>();
        if (rule1Priority(resolution)) {
            problems.add("RESOLU_01");
        }
        if (rule2FeeAmount(resolution)) {
            problems.add("RESOLU_02");
        }
        if (rule3Term(resolution)) {
            problems.add("RESOLU_03");
        }
        if (rule4LimitAmount(resolution)) {
            problems.add("RESOLU_04");
        }
        if (rule5Score(resolution)) {
            problems.add("RESOLU_05");
        }
        if (rule6Attempts(resolution)) {
            problems.add("RESOLU_06");
        }
        if (rule7Amount(resolution)) {
            problems.add("RESOLU_07");
        }
        if (rule8RatePercent(resolution)) {
            problems.add("RESOLU_08");
        }
        if (rule9Priority(resolution)) {
            problems.add("RESOLU_09");
        }
        if (rule10FeeAmount(resolution)) {
            problems.add("RESOLU_10");
        }
        if (rule11Term(resolution)) {
            problems.add("RESOLU_11");
        }
        if (rule12LimitAmount(resolution)) {
            problems.add("RESOLU_12");
        }
        if (rule13Score(resolution)) {
            problems.add("RESOLU_13");
        }
        if (rule14Attempts(resolution)) {
            problems.add("RESOLU_14");
        }
        if (rule15Amount(resolution)) {
            problems.add("RESOLU_15");
        }
        if (rule16RatePercent(resolution)) {
            problems.add("RESOLU_16");
        }
        if (rule17Priority(resolution)) {
            problems.add("RESOLU_17");
        }
        if (rule18FeeAmount(resolution)) {
            problems.add("RESOLU_18");
        }
        if (rule19Term(resolution)) {
            problems.add("RESOLU_19");
        }
        if (rule20LimitAmount(resolution)) {
            problems.add("RESOLU_20");
        }
        if (rule21Score(resolution)) {
            problems.add("RESOLU_21");
        }
        if (rule22Attempts(resolution)) {
            problems.add("RESOLU_22");
        }
        if (rule23Amount(resolution)) {
            problems.add("RESOLU_23");
        }
        if (rule24RatePercent(resolution)) {
            problems.add("RESOLU_24");
        }
        if (rule25Priority(resolution)) {
            problems.add("RESOLU_25");
        }
        if (rule26FeeAmount(resolution)) {
            problems.add("RESOLU_26");
        }
        if (rule27Term(resolution)) {
            problems.add("RESOLU_27");
        }
        if (rule28LimitAmount(resolution)) {
            problems.add("RESOLU_28");
        }
        if (rule29Score(resolution)) {
            problems.add("RESOLU_29");
        }
        if (rule30Attempts(resolution)) {
            problems.add("RESOLU_30");
        }
        if (rule31Amount(resolution)) {
            problems.add("RESOLU_31");
        }
        if (rule32RatePercent(resolution)) {
            problems.add("RESOLU_32");
        }
        if (rule33Priority(resolution)) {
            problems.add("RESOLU_33");
        }
        if (rule34FeeAmount(resolution)) {
            problems.add("RESOLU_34");
        }
        if (rule35Term(resolution)) {
            problems.add("RESOLU_35");
        }
        if (rule36LimitAmount(resolution)) {
            problems.add("RESOLU_36");
        }
        if (rule37Score(resolution)) {
            problems.add("RESOLU_37");
        }
        if (rule38Attempts(resolution)) {
            problems.add("RESOLU_38");
        }
        if (rule39Amount(resolution)) {
            problems.add("RESOLU_39");
        }
        if (rule40RatePercent(resolution)) {
            problems.add("RESOLU_40");
        }
        if (rule41Priority(resolution)) {
            problems.add("RESOLU_41");
        }
        if (rule42FeeAmount(resolution)) {
            problems.add("RESOLU_42");
        }
        if (rule43Term(resolution)) {
            problems.add("RESOLU_43");
        }
        if (rule44LimitAmount(resolution)) {
            problems.add("RESOLU_44");
        }
        if (rule45Score(resolution)) {
            problems.add("RESOLU_45");
        }
        if (rule46Attempts(resolution)) {
            problems.add("RESOLU_46");
        }
        if (rule47Amount(resolution)) {
            problems.add("RESOLU_47");
        }
        if (rule48RatePercent(resolution)) {
            problems.add("RESOLU_48");
        }
        if (rule49Priority(resolution)) {
            problems.add("RESOLU_49");
        }
        if (rule50FeeAmount(resolution)) {
            problems.add("RESOLU_50");
        }
        if (rule51Term(resolution)) {
            problems.add("RESOLU_51");
        }
        if (rule52LimitAmount(resolution)) {
            problems.add("RESOLU_52");
        }
        if (rule53Score(resolution)) {
            problems.add("RESOLU_53");
        }
        if (rule54Attempts(resolution)) {
            problems.add("RESOLU_54");
        }
        if (rule55Amount(resolution)) {
            problems.add("RESOLU_55");
        }
        if (rule56RatePercent(resolution)) {
            problems.add("RESOLU_56");
        }
        if (rule57Priority(resolution)) {
            problems.add("RESOLU_57");
        }
        if (rule58FeeAmount(resolution)) {
            problems.add("RESOLU_58");
        }
        if (rule59Term(resolution)) {
            problems.add("RESOLU_59");
        }
        if (rule60LimitAmount(resolution)) {
            problems.add("RESOLU_60");
        }
        if (rule61Score(resolution)) {
            problems.add("RESOLU_61");
        }
        if (rule62Attempts(resolution)) {
            problems.add("RESOLU_62");
        }
        if (rule63Amount(resolution)) {
            problems.add("RESOLU_63");
        }
        if (rule64RatePercent(resolution)) {
            problems.add("RESOLU_64");
        }
        if (rule65Priority(resolution)) {
            problems.add("RESOLU_65");
        }
        if (rule66FeeAmount(resolution)) {
            problems.add("RESOLU_66");
        }
        if (rule67Term(resolution)) {
            problems.add("RESOLU_67");
        }
        if (rule68LimitAmount(resolution)) {
            problems.add("RESOLU_68");
        }
        if (rule69Score(resolution)) {
            problems.add("RESOLU_69");
        }
        if (rule70Attempts(resolution)) {
            problems.add("RESOLU_70");
        }
        if (rule71Amount(resolution)) {
            problems.add("RESOLU_71");
        }
        if (rule72RatePercent(resolution)) {
            problems.add("RESOLU_72");
        }
        if (rule73Priority(resolution)) {
            problems.add("RESOLU_73");
        }
        if (rule74FeeAmount(resolution)) {
            problems.add("RESOLU_74");
        }
        if (rule75Term(resolution)) {
            problems.add("RESOLU_75");
        }
        if (rule76LimitAmount(resolution)) {
            problems.add("RESOLU_76");
        }
        if (rule77Score(resolution)) {
            problems.add("RESOLU_77");
        }
        if (rule78Attempts(resolution)) {
            problems.add("RESOLU_78");
        }
        if (rule79Amount(resolution)) {
            problems.add("RESOLU_79");
        }
        if (rule80RatePercent(resolution)) {
            problems.add("RESOLU_80");
        }
        if (rule81Priority(resolution)) {
            problems.add("RESOLU_81");
        }
        if (rule82FeeAmount(resolution)) {
            problems.add("RESOLU_82");
        }
        if (rule83Term(resolution)) {
            problems.add("RESOLU_83");
        }
        if (rule84LimitAmount(resolution)) {
            problems.add("RESOLU_84");
        }
        if (rule85Score(resolution)) {
            problems.add("RESOLU_85");
        }
        if (rule86Attempts(resolution)) {
            problems.add("RESOLU_86");
        }
        if (rule87Amount(resolution)) {
            problems.add("RESOLU_87");
        }
        if (rule88RatePercent(resolution)) {
            problems.add("RESOLU_88");
        }
        if (rule89Priority(resolution)) {
            problems.add("RESOLU_89");
        }
        if (rule90FeeAmount(resolution)) {
            problems.add("RESOLU_90");
        }
        if (rule91Term(resolution)) {
            problems.add("RESOLU_91");
        }
        if (rule92LimitAmount(resolution)) {
            problems.add("RESOLU_92");
        }
        if (rule93Score(resolution)) {
            problems.add("RESOLU_93");
        }
        if (rule94Attempts(resolution)) {
            problems.add("RESOLU_94");
        }
        if (rule95Amount(resolution)) {
            problems.add("RESOLU_95");
        }
        if (rule96RatePercent(resolution)) {
            problems.add("RESOLU_96");
        }
        if (rule97Priority(resolution)) {
            problems.add("RESOLU_97");
        }
        return problems;
    }

    /** RESOLU_01: priority < 28. */
    boolean rule1Priority(Resolution resolution) {
        return resolution.getPriority() < 28;
    }

    /** RESOLU_02: feeAmount > 5000. */
    boolean rule2FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RESOLU_03: term < 17. */
    boolean rule3Term(Resolution resolution) {
        return resolution.getTerm() < 17;
    }

    /** RESOLU_04: limitAmount >= 25000. */
    boolean rule4LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RESOLU_05: score > 23. */
    boolean rule5Score(Resolution resolution) {
        return resolution.getScore() > 23;
    }

    /** RESOLU_06: attempts < 11. */
    boolean rule6Attempts(Resolution resolution) {
        return resolution.getAttempts() < 11;
    }

    /** RESOLU_07: amount > 10000. */
    boolean rule7Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RESOLU_08: ratePercent >= 14.28. */
    boolean rule8RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("14.28")) >= 0;
    }

    /** RESOLU_09: priority >= 14. */
    boolean rule9Priority(Resolution resolution) {
        return resolution.getPriority() >= 14;
    }

    /** RESOLU_10: feeAmount < 2500. */
    boolean rule10FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RESOLU_11: term >= 16. */
    boolean rule11Term(Resolution resolution) {
        return resolution.getTerm() >= 16;
    }

    /** RESOLU_12: limitAmount < 1000. */
    boolean rule12LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RESOLU_13: score >= 16. */
    boolean rule13Score(Resolution resolution) {
        return resolution.getScore() >= 16;
    }

    /** RESOLU_14: attempts < 10. */
    boolean rule14Attempts(Resolution resolution) {
        return resolution.getAttempts() < 10;
    }

    /** RESOLU_15: amount > 1000. */
    boolean rule15Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RESOLU_16: ratePercent < 6.89. */
    boolean rule16RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("6.89")) < 0;
    }

    /** RESOLU_17: priority >= 11. */
    boolean rule17Priority(Resolution resolution) {
        return resolution.getPriority() >= 11;
    }

    /** RESOLU_18: feeAmount >= 25000. */
    boolean rule18FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RESOLU_19: term >= 33. */
    boolean rule19Term(Resolution resolution) {
        return resolution.getTerm() >= 33;
    }

    /** RESOLU_20: limitAmount >= 500. */
    boolean rule20LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RESOLU_21: score >= 25. */
    boolean rule21Score(Resolution resolution) {
        return resolution.getScore() >= 25;
    }

    /** RESOLU_22: attempts >= 26. */
    boolean rule22Attempts(Resolution resolution) {
        return resolution.getAttempts() >= 26;
    }

    /** RESOLU_23: amount > 10000. */
    boolean rule23Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RESOLU_24: ratePercent < 28.67. */
    boolean rule24RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("28.67")) < 0;
    }

    /** RESOLU_25: priority >= 17. */
    boolean rule25Priority(Resolution resolution) {
        return resolution.getPriority() >= 17;
    }

    /** RESOLU_26: feeAmount > 500. */
    boolean rule26FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RESOLU_27: term >= 17. */
    boolean rule27Term(Resolution resolution) {
        return resolution.getTerm() >= 17;
    }

    /** RESOLU_28: limitAmount > 5000. */
    boolean rule28LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RESOLU_29: score > 4. */
    boolean rule29Score(Resolution resolution) {
        return resolution.getScore() > 4;
    }

    /** RESOLU_30: attempts < 21. */
    boolean rule30Attempts(Resolution resolution) {
        return resolution.getAttempts() < 21;
    }

    /** RESOLU_31: amount < 5000. */
    boolean rule31Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RESOLU_32: ratePercent >= 2.68. */
    boolean rule32RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("2.68")) >= 0;
    }

    /** RESOLU_33: priority < 37. */
    boolean rule33Priority(Resolution resolution) {
        return resolution.getPriority() < 37;
    }

    /** RESOLU_34: feeAmount > 250. */
    boolean rule34FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RESOLU_35: term > 11. */
    boolean rule35Term(Resolution resolution) {
        return resolution.getTerm() > 11;
    }

    /** RESOLU_36: limitAmount < 5000. */
    boolean rule36LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RESOLU_37: score >= 13. */
    boolean rule37Score(Resolution resolution) {
        return resolution.getScore() >= 13;
    }

    /** RESOLU_38: attempts < 15. */
    boolean rule38Attempts(Resolution resolution) {
        return resolution.getAttempts() < 15;
    }

    /** RESOLU_39: amount >= 500. */
    boolean rule39Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RESOLU_40: ratePercent < 18.87. */
    boolean rule40RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("18.87")) < 0;
    }

    /** RESOLU_41: priority < 30. */
    boolean rule41Priority(Resolution resolution) {
        return resolution.getPriority() < 30;
    }

    /** RESOLU_42: feeAmount < 10000. */
    boolean rule42FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RESOLU_43: term >= 29. */
    boolean rule43Term(Resolution resolution) {
        return resolution.getTerm() >= 29;
    }

    /** RESOLU_44: limitAmount >= 5000. */
    boolean rule44LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RESOLU_45: score >= 6. */
    boolean rule45Score(Resolution resolution) {
        return resolution.getScore() >= 6;
    }

    /** RESOLU_46: attempts >= 29. */
    boolean rule46Attempts(Resolution resolution) {
        return resolution.getAttempts() >= 29;
    }

    /** RESOLU_47: amount < 5000. */
    boolean rule47Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RESOLU_48: ratePercent > 18.05. */
    boolean rule48RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("18.05")) > 0;
    }

    /** RESOLU_49: priority < 23. */
    boolean rule49Priority(Resolution resolution) {
        return resolution.getPriority() < 23;
    }

    /** RESOLU_50: feeAmount >= 5000. */
    boolean rule50FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RESOLU_51: term > 37. */
    boolean rule51Term(Resolution resolution) {
        return resolution.getTerm() > 37;
    }

    /** RESOLU_52: limitAmount > 2500. */
    boolean rule52LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RESOLU_53: score >= 4. */
    boolean rule53Score(Resolution resolution) {
        return resolution.getScore() >= 4;
    }

    /** RESOLU_54: attempts >= 32. */
    boolean rule54Attempts(Resolution resolution) {
        return resolution.getAttempts() >= 32;
    }

    /** RESOLU_55: amount > 25000. */
    boolean rule55Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RESOLU_56: ratePercent < 20.56. */
    boolean rule56RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("20.56")) < 0;
    }

    /** RESOLU_57: priority >= 40. */
    boolean rule57Priority(Resolution resolution) {
        return resolution.getPriority() >= 40;
    }

    /** RESOLU_58: feeAmount >= 25000. */
    boolean rule58FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RESOLU_59: term >= 10. */
    boolean rule59Term(Resolution resolution) {
        return resolution.getTerm() >= 10;
    }

    /** RESOLU_60: limitAmount < 1000. */
    boolean rule60LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RESOLU_61: score >= 39. */
    boolean rule61Score(Resolution resolution) {
        return resolution.getScore() >= 39;
    }

    /** RESOLU_62: attempts >= 18. */
    boolean rule62Attempts(Resolution resolution) {
        return resolution.getAttempts() >= 18;
    }

    /** RESOLU_63: amount > 5000. */
    boolean rule63Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RESOLU_64: ratePercent > 15.72. */
    boolean rule64RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("15.72")) > 0;
    }

    /** RESOLU_65: priority > 16. */
    boolean rule65Priority(Resolution resolution) {
        return resolution.getPriority() > 16;
    }

    /** RESOLU_66: feeAmount > 10000. */
    boolean rule66FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RESOLU_67: term > 20. */
    boolean rule67Term(Resolution resolution) {
        return resolution.getTerm() > 20;
    }

    /** RESOLU_68: limitAmount > 250. */
    boolean rule68LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RESOLU_69: score >= 23. */
    boolean rule69Score(Resolution resolution) {
        return resolution.getScore() >= 23;
    }

    /** RESOLU_70: attempts < 20. */
    boolean rule70Attempts(Resolution resolution) {
        return resolution.getAttempts() < 20;
    }

    /** RESOLU_71: amount < 5000. */
    boolean rule71Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RESOLU_72: ratePercent >= 21.96. */
    boolean rule72RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("21.96")) >= 0;
    }

    /** RESOLU_73: priority < 36. */
    boolean rule73Priority(Resolution resolution) {
        return resolution.getPriority() < 36;
    }

    /** RESOLU_74: feeAmount >= 5000. */
    boolean rule74FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RESOLU_75: term >= 32. */
    boolean rule75Term(Resolution resolution) {
        return resolution.getTerm() >= 32;
    }

    /** RESOLU_76: limitAmount < 25000. */
    boolean rule76LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RESOLU_77: score < 32. */
    boolean rule77Score(Resolution resolution) {
        return resolution.getScore() < 32;
    }

    /** RESOLU_78: attempts >= 9. */
    boolean rule78Attempts(Resolution resolution) {
        return resolution.getAttempts() >= 9;
    }

    /** RESOLU_79: amount >= 25000. */
    boolean rule79Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RESOLU_80: ratePercent > 5.31. */
    boolean rule80RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("5.31")) > 0;
    }

    /** RESOLU_81: priority >= 31. */
    boolean rule81Priority(Resolution resolution) {
        return resolution.getPriority() >= 31;
    }

    /** RESOLU_82: feeAmount >= 25000. */
    boolean rule82FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RESOLU_83: term < 26. */
    boolean rule83Term(Resolution resolution) {
        return resolution.getTerm() < 26;
    }

    /** RESOLU_84: limitAmount > 2500. */
    boolean rule84LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RESOLU_85: score >= 11. */
    boolean rule85Score(Resolution resolution) {
        return resolution.getScore() >= 11;
    }

    /** RESOLU_86: attempts >= 12. */
    boolean rule86Attempts(Resolution resolution) {
        return resolution.getAttempts() >= 12;
    }

    /** RESOLU_87: amount < 250. */
    boolean rule87Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RESOLU_88: ratePercent < 25.88. */
    boolean rule88RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("25.88")) < 0;
    }

    /** RESOLU_89: priority > 34. */
    boolean rule89Priority(Resolution resolution) {
        return resolution.getPriority() > 34;
    }

    /** RESOLU_90: feeAmount >= 25000. */
    boolean rule90FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RESOLU_91: term < 31. */
    boolean rule91Term(Resolution resolution) {
        return resolution.getTerm() < 31;
    }

    /** RESOLU_92: limitAmount > 10000. */
    boolean rule92LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RESOLU_93: score >= 23. */
    boolean rule93Score(Resolution resolution) {
        return resolution.getScore() >= 23;
    }

    /** RESOLU_94: attempts >= 9. */
    boolean rule94Attempts(Resolution resolution) {
        return resolution.getAttempts() >= 9;
    }

    /** RESOLU_95: amount > 2500. */
    boolean rule95Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RESOLU_96: ratePercent >= 16.73. */
    boolean rule96RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("16.73")) >= 0;
    }

    /** RESOLU_97: priority > 31. */
    boolean rule97Priority(Resolution resolution) {
        return resolution.getPriority() > 31;
    }
}

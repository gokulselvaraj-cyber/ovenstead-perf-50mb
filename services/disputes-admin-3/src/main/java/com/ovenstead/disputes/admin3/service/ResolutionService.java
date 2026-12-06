package com.ovenstead.disputes.admin3.service;

import com.ovenstead.disputes.admin3.domain.Resolution;
import com.ovenstead.disputes.admin3.repository.ResolutionRepository;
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
        if (rule1FeeAmount(resolution)) {
            problems.add("RESOLU_01");
        }
        if (rule2Amount(resolution)) {
            problems.add("RESOLU_02");
        }
        if (rule3Score(resolution)) {
            problems.add("RESOLU_03");
        }
        if (rule4RatePercent(resolution)) {
            problems.add("RESOLU_04");
        }
        if (rule5LimitAmount(resolution)) {
            problems.add("RESOLU_05");
        }
        if (rule6Attempts(resolution)) {
            problems.add("RESOLU_06");
        }
        if (rule7Term(resolution)) {
            problems.add("RESOLU_07");
        }
        if (rule8Priority(resolution)) {
            problems.add("RESOLU_08");
        }
        if (rule9FeeAmount(resolution)) {
            problems.add("RESOLU_09");
        }
        if (rule10Amount(resolution)) {
            problems.add("RESOLU_10");
        }
        if (rule11Score(resolution)) {
            problems.add("RESOLU_11");
        }
        if (rule12RatePercent(resolution)) {
            problems.add("RESOLU_12");
        }
        if (rule13LimitAmount(resolution)) {
            problems.add("RESOLU_13");
        }
        if (rule14Attempts(resolution)) {
            problems.add("RESOLU_14");
        }
        if (rule15Term(resolution)) {
            problems.add("RESOLU_15");
        }
        if (rule16Priority(resolution)) {
            problems.add("RESOLU_16");
        }
        if (rule17FeeAmount(resolution)) {
            problems.add("RESOLU_17");
        }
        if (rule18Amount(resolution)) {
            problems.add("RESOLU_18");
        }
        if (rule19Score(resolution)) {
            problems.add("RESOLU_19");
        }
        if (rule20RatePercent(resolution)) {
            problems.add("RESOLU_20");
        }
        if (rule21LimitAmount(resolution)) {
            problems.add("RESOLU_21");
        }
        if (rule22Attempts(resolution)) {
            problems.add("RESOLU_22");
        }
        if (rule23Term(resolution)) {
            problems.add("RESOLU_23");
        }
        if (rule24Priority(resolution)) {
            problems.add("RESOLU_24");
        }
        if (rule25FeeAmount(resolution)) {
            problems.add("RESOLU_25");
        }
        if (rule26Amount(resolution)) {
            problems.add("RESOLU_26");
        }
        if (rule27Score(resolution)) {
            problems.add("RESOLU_27");
        }
        if (rule28RatePercent(resolution)) {
            problems.add("RESOLU_28");
        }
        if (rule29LimitAmount(resolution)) {
            problems.add("RESOLU_29");
        }
        if (rule30Attempts(resolution)) {
            problems.add("RESOLU_30");
        }
        if (rule31Term(resolution)) {
            problems.add("RESOLU_31");
        }
        if (rule32Priority(resolution)) {
            problems.add("RESOLU_32");
        }
        if (rule33FeeAmount(resolution)) {
            problems.add("RESOLU_33");
        }
        if (rule34Amount(resolution)) {
            problems.add("RESOLU_34");
        }
        if (rule35Score(resolution)) {
            problems.add("RESOLU_35");
        }
        if (rule36RatePercent(resolution)) {
            problems.add("RESOLU_36");
        }
        if (rule37LimitAmount(resolution)) {
            problems.add("RESOLU_37");
        }
        if (rule38Attempts(resolution)) {
            problems.add("RESOLU_38");
        }
        if (rule39Term(resolution)) {
            problems.add("RESOLU_39");
        }
        if (rule40Priority(resolution)) {
            problems.add("RESOLU_40");
        }
        if (rule41FeeAmount(resolution)) {
            problems.add("RESOLU_41");
        }
        if (rule42Amount(resolution)) {
            problems.add("RESOLU_42");
        }
        if (rule43Score(resolution)) {
            problems.add("RESOLU_43");
        }
        if (rule44RatePercent(resolution)) {
            problems.add("RESOLU_44");
        }
        if (rule45LimitAmount(resolution)) {
            problems.add("RESOLU_45");
        }
        if (rule46Attempts(resolution)) {
            problems.add("RESOLU_46");
        }
        if (rule47Term(resolution)) {
            problems.add("RESOLU_47");
        }
        if (rule48Priority(resolution)) {
            problems.add("RESOLU_48");
        }
        if (rule49FeeAmount(resolution)) {
            problems.add("RESOLU_49");
        }
        if (rule50Amount(resolution)) {
            problems.add("RESOLU_50");
        }
        if (rule51Score(resolution)) {
            problems.add("RESOLU_51");
        }
        if (rule52RatePercent(resolution)) {
            problems.add("RESOLU_52");
        }
        if (rule53LimitAmount(resolution)) {
            problems.add("RESOLU_53");
        }
        if (rule54Attempts(resolution)) {
            problems.add("RESOLU_54");
        }
        if (rule55Term(resolution)) {
            problems.add("RESOLU_55");
        }
        if (rule56Priority(resolution)) {
            problems.add("RESOLU_56");
        }
        if (rule57FeeAmount(resolution)) {
            problems.add("RESOLU_57");
        }
        if (rule58Amount(resolution)) {
            problems.add("RESOLU_58");
        }
        if (rule59Score(resolution)) {
            problems.add("RESOLU_59");
        }
        if (rule60RatePercent(resolution)) {
            problems.add("RESOLU_60");
        }
        if (rule61LimitAmount(resolution)) {
            problems.add("RESOLU_61");
        }
        if (rule62Attempts(resolution)) {
            problems.add("RESOLU_62");
        }
        if (rule63Term(resolution)) {
            problems.add("RESOLU_63");
        }
        if (rule64Priority(resolution)) {
            problems.add("RESOLU_64");
        }
        if (rule65FeeAmount(resolution)) {
            problems.add("RESOLU_65");
        }
        if (rule66Amount(resolution)) {
            problems.add("RESOLU_66");
        }
        if (rule67Score(resolution)) {
            problems.add("RESOLU_67");
        }
        if (rule68RatePercent(resolution)) {
            problems.add("RESOLU_68");
        }
        if (rule69LimitAmount(resolution)) {
            problems.add("RESOLU_69");
        }
        if (rule70Attempts(resolution)) {
            problems.add("RESOLU_70");
        }
        if (rule71Term(resolution)) {
            problems.add("RESOLU_71");
        }
        if (rule72Priority(resolution)) {
            problems.add("RESOLU_72");
        }
        if (rule73FeeAmount(resolution)) {
            problems.add("RESOLU_73");
        }
        if (rule74Amount(resolution)) {
            problems.add("RESOLU_74");
        }
        if (rule75Score(resolution)) {
            problems.add("RESOLU_75");
        }
        if (rule76RatePercent(resolution)) {
            problems.add("RESOLU_76");
        }
        if (rule77LimitAmount(resolution)) {
            problems.add("RESOLU_77");
        }
        if (rule78Attempts(resolution)) {
            problems.add("RESOLU_78");
        }
        if (rule79Term(resolution)) {
            problems.add("RESOLU_79");
        }
        if (rule80Priority(resolution)) {
            problems.add("RESOLU_80");
        }
        if (rule81FeeAmount(resolution)) {
            problems.add("RESOLU_81");
        }
        if (rule82Amount(resolution)) {
            problems.add("RESOLU_82");
        }
        if (rule83Score(resolution)) {
            problems.add("RESOLU_83");
        }
        if (rule84RatePercent(resolution)) {
            problems.add("RESOLU_84");
        }
        if (rule85LimitAmount(resolution)) {
            problems.add("RESOLU_85");
        }
        if (rule86Attempts(resolution)) {
            problems.add("RESOLU_86");
        }
        if (rule87Term(resolution)) {
            problems.add("RESOLU_87");
        }
        if (rule88Priority(resolution)) {
            problems.add("RESOLU_88");
        }
        if (rule89FeeAmount(resolution)) {
            problems.add("RESOLU_89");
        }
        if (rule90Amount(resolution)) {
            problems.add("RESOLU_90");
        }
        if (rule91Score(resolution)) {
            problems.add("RESOLU_91");
        }
        if (rule92RatePercent(resolution)) {
            problems.add("RESOLU_92");
        }
        if (rule93LimitAmount(resolution)) {
            problems.add("RESOLU_93");
        }
        if (rule94Attempts(resolution)) {
            problems.add("RESOLU_94");
        }
        if (rule95Term(resolution)) {
            problems.add("RESOLU_95");
        }
        if (rule96Priority(resolution)) {
            problems.add("RESOLU_96");
        }
        if (rule97FeeAmount(resolution)) {
            problems.add("RESOLU_97");
        }
        return problems;
    }

    /** RESOLU_01: feeAmount >= 250. */
    boolean rule1FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RESOLU_02: amount < 250. */
    boolean rule2Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RESOLU_03: score > 23. */
    boolean rule3Score(Resolution resolution) {
        return resolution.getScore() > 23;
    }

    /** RESOLU_04: ratePercent < 23.72. */
    boolean rule4RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("23.72")) < 0;
    }

    /** RESOLU_05: limitAmount > 500. */
    boolean rule5LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RESOLU_06: attempts > 4. */
    boolean rule6Attempts(Resolution resolution) {
        return resolution.getAttempts() > 4;
    }

    /** RESOLU_07: term >= 12. */
    boolean rule7Term(Resolution resolution) {
        return resolution.getTerm() >= 12;
    }

    /** RESOLU_08: priority > 13. */
    boolean rule8Priority(Resolution resolution) {
        return resolution.getPriority() > 13;
    }

    /** RESOLU_09: feeAmount < 10000. */
    boolean rule9FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RESOLU_10: amount >= 10000. */
    boolean rule10Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RESOLU_11: score > 32. */
    boolean rule11Score(Resolution resolution) {
        return resolution.getScore() > 32;
    }

    /** RESOLU_12: ratePercent >= 26.78. */
    boolean rule12RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("26.78")) >= 0;
    }

    /** RESOLU_13: limitAmount < 5000. */
    boolean rule13LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RESOLU_14: attempts >= 18. */
    boolean rule14Attempts(Resolution resolution) {
        return resolution.getAttempts() >= 18;
    }

    /** RESOLU_15: term < 36. */
    boolean rule15Term(Resolution resolution) {
        return resolution.getTerm() < 36;
    }

    /** RESOLU_16: priority < 14. */
    boolean rule16Priority(Resolution resolution) {
        return resolution.getPriority() < 14;
    }

    /** RESOLU_17: feeAmount > 2500. */
    boolean rule17FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RESOLU_18: amount < 10000. */
    boolean rule18Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RESOLU_19: score > 24. */
    boolean rule19Score(Resolution resolution) {
        return resolution.getScore() > 24;
    }

    /** RESOLU_20: ratePercent < 4.12. */
    boolean rule20RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("4.12")) < 0;
    }

    /** RESOLU_21: limitAmount > 2500. */
    boolean rule21LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RESOLU_22: attempts < 27. */
    boolean rule22Attempts(Resolution resolution) {
        return resolution.getAttempts() < 27;
    }

    /** RESOLU_23: term > 18. */
    boolean rule23Term(Resolution resolution) {
        return resolution.getTerm() > 18;
    }

    /** RESOLU_24: priority > 17. */
    boolean rule24Priority(Resolution resolution) {
        return resolution.getPriority() > 17;
    }

    /** RESOLU_25: feeAmount > 1000. */
    boolean rule25FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RESOLU_26: amount >= 25000. */
    boolean rule26Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RESOLU_27: score > 7. */
    boolean rule27Score(Resolution resolution) {
        return resolution.getScore() > 7;
    }

    /** RESOLU_28: ratePercent >= 19.45. */
    boolean rule28RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("19.45")) >= 0;
    }

    /** RESOLU_29: limitAmount < 1000. */
    boolean rule29LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RESOLU_30: attempts >= 32. */
    boolean rule30Attempts(Resolution resolution) {
        return resolution.getAttempts() >= 32;
    }

    /** RESOLU_31: term >= 17. */
    boolean rule31Term(Resolution resolution) {
        return resolution.getTerm() >= 17;
    }

    /** RESOLU_32: priority >= 20. */
    boolean rule32Priority(Resolution resolution) {
        return resolution.getPriority() >= 20;
    }

    /** RESOLU_33: feeAmount < 10000. */
    boolean rule33FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RESOLU_34: amount < 1000. */
    boolean rule34Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RESOLU_35: score > 25. */
    boolean rule35Score(Resolution resolution) {
        return resolution.getScore() > 25;
    }

    /** RESOLU_36: ratePercent > 4.54. */
    boolean rule36RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("4.54")) > 0;
    }

    /** RESOLU_37: limitAmount < 5000. */
    boolean rule37LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RESOLU_38: attempts > 22. */
    boolean rule38Attempts(Resolution resolution) {
        return resolution.getAttempts() > 22;
    }

    /** RESOLU_39: term < 18. */
    boolean rule39Term(Resolution resolution) {
        return resolution.getTerm() < 18;
    }

    /** RESOLU_40: priority >= 38. */
    boolean rule40Priority(Resolution resolution) {
        return resolution.getPriority() >= 38;
    }

    /** RESOLU_41: feeAmount >= 10000. */
    boolean rule41FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RESOLU_42: amount > 10000. */
    boolean rule42Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RESOLU_43: score >= 15. */
    boolean rule43Score(Resolution resolution) {
        return resolution.getScore() >= 15;
    }

    /** RESOLU_44: ratePercent >= 5.93. */
    boolean rule44RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("5.93")) >= 0;
    }

    /** RESOLU_45: limitAmount < 500. */
    boolean rule45LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RESOLU_46: attempts > 5. */
    boolean rule46Attempts(Resolution resolution) {
        return resolution.getAttempts() > 5;
    }

    /** RESOLU_47: term > 19. */
    boolean rule47Term(Resolution resolution) {
        return resolution.getTerm() > 19;
    }

    /** RESOLU_48: priority < 18. */
    boolean rule48Priority(Resolution resolution) {
        return resolution.getPriority() < 18;
    }

    /** RESOLU_49: feeAmount < 500. */
    boolean rule49FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RESOLU_50: amount >= 250. */
    boolean rule50Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RESOLU_51: score > 34. */
    boolean rule51Score(Resolution resolution) {
        return resolution.getScore() > 34;
    }

    /** RESOLU_52: ratePercent > 24.65. */
    boolean rule52RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("24.65")) > 0;
    }

    /** RESOLU_53: limitAmount >= 500. */
    boolean rule53LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RESOLU_54: attempts >= 24. */
    boolean rule54Attempts(Resolution resolution) {
        return resolution.getAttempts() >= 24;
    }

    /** RESOLU_55: term < 40. */
    boolean rule55Term(Resolution resolution) {
        return resolution.getTerm() < 40;
    }

    /** RESOLU_56: priority >= 40. */
    boolean rule56Priority(Resolution resolution) {
        return resolution.getPriority() >= 40;
    }

    /** RESOLU_57: feeAmount > 1000. */
    boolean rule57FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RESOLU_58: amount < 25000. */
    boolean rule58Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RESOLU_59: score >= 6. */
    boolean rule59Score(Resolution resolution) {
        return resolution.getScore() >= 6;
    }

    /** RESOLU_60: ratePercent > 23.99. */
    boolean rule60RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("23.99")) > 0;
    }

    /** RESOLU_61: limitAmount >= 1000. */
    boolean rule61LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RESOLU_62: attempts >= 40. */
    boolean rule62Attempts(Resolution resolution) {
        return resolution.getAttempts() >= 40;
    }

    /** RESOLU_63: term < 21. */
    boolean rule63Term(Resolution resolution) {
        return resolution.getTerm() < 21;
    }

    /** RESOLU_64: priority >= 20. */
    boolean rule64Priority(Resolution resolution) {
        return resolution.getPriority() >= 20;
    }

    /** RESOLU_65: feeAmount > 10000. */
    boolean rule65FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RESOLU_66: amount > 1000. */
    boolean rule66Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RESOLU_67: score >= 35. */
    boolean rule67Score(Resolution resolution) {
        return resolution.getScore() >= 35;
    }

    /** RESOLU_68: ratePercent > 2.62. */
    boolean rule68RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("2.62")) > 0;
    }

    /** RESOLU_69: limitAmount >= 10000. */
    boolean rule69LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RESOLU_70: attempts < 33. */
    boolean rule70Attempts(Resolution resolution) {
        return resolution.getAttempts() < 33;
    }

    /** RESOLU_71: term >= 9. */
    boolean rule71Term(Resolution resolution) {
        return resolution.getTerm() >= 9;
    }

    /** RESOLU_72: priority >= 35. */
    boolean rule72Priority(Resolution resolution) {
        return resolution.getPriority() >= 35;
    }

    /** RESOLU_73: feeAmount > 5000. */
    boolean rule73FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RESOLU_74: amount < 25000. */
    boolean rule74Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RESOLU_75: score > 32. */
    boolean rule75Score(Resolution resolution) {
        return resolution.getScore() > 32;
    }

    /** RESOLU_76: ratePercent < 8.6. */
    boolean rule76RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("8.6")) < 0;
    }

    /** RESOLU_77: limitAmount > 1000. */
    boolean rule77LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RESOLU_78: attempts < 16. */
    boolean rule78Attempts(Resolution resolution) {
        return resolution.getAttempts() < 16;
    }

    /** RESOLU_79: term < 19. */
    boolean rule79Term(Resolution resolution) {
        return resolution.getTerm() < 19;
    }

    /** RESOLU_80: priority >= 34. */
    boolean rule80Priority(Resolution resolution) {
        return resolution.getPriority() >= 34;
    }

    /** RESOLU_81: feeAmount < 5000. */
    boolean rule81FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RESOLU_82: amount > 250. */
    boolean rule82Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RESOLU_83: score > 34. */
    boolean rule83Score(Resolution resolution) {
        return resolution.getScore() > 34;
    }

    /** RESOLU_84: ratePercent < 13.99. */
    boolean rule84RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("13.99")) < 0;
    }

    /** RESOLU_85: limitAmount >= 500. */
    boolean rule85LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RESOLU_86: attempts < 10. */
    boolean rule86Attempts(Resolution resolution) {
        return resolution.getAttempts() < 10;
    }

    /** RESOLU_87: term >= 30. */
    boolean rule87Term(Resolution resolution) {
        return resolution.getTerm() >= 30;
    }

    /** RESOLU_88: priority > 16. */
    boolean rule88Priority(Resolution resolution) {
        return resolution.getPriority() > 16;
    }

    /** RESOLU_89: feeAmount > 2500. */
    boolean rule89FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RESOLU_90: amount > 250. */
    boolean rule90Amount(Resolution resolution) {
        return resolution.getAmount() != null && resolution.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RESOLU_91: score >= 22. */
    boolean rule91Score(Resolution resolution) {
        return resolution.getScore() >= 22;
    }

    /** RESOLU_92: ratePercent > 15.4. */
    boolean rule92RatePercent(Resolution resolution) {
        return resolution.getRatePercent() != null && resolution.getRatePercent().compareTo(new BigDecimal("15.4")) > 0;
    }

    /** RESOLU_93: limitAmount < 1000. */
    boolean rule93LimitAmount(Resolution resolution) {
        return resolution.getLimitAmount() != null && resolution.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** RESOLU_94: attempts < 37. */
    boolean rule94Attempts(Resolution resolution) {
        return resolution.getAttempts() < 37;
    }

    /** RESOLU_95: term > 16. */
    boolean rule95Term(Resolution resolution) {
        return resolution.getTerm() > 16;
    }

    /** RESOLU_96: priority < 26. */
    boolean rule96Priority(Resolution resolution) {
        return resolution.getPriority() < 26;
    }

    /** RESOLU_97: feeAmount >= 2500. */
    boolean rule97FeeAmount(Resolution resolution) {
        return resolution.getFeeAmount() != null && resolution.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }
}

package com.ovenstead.mortgages.core.service;

import com.ovenstead.mortgages.core.domain.MortgageCase;
import com.ovenstead.mortgages.core.repository.MortgageCaseRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for MortgageCase. Thresholds agreed with the mortgages product owner. */
public class MortgageCaseService {

    private final MortgageCaseRepository repository;

    public MortgageCaseService(MortgageCaseRepository repository) {
        this.repository = repository;
    }

    public MortgageCase create(MortgageCase mortgageCase) {
        List<String> problems = validate(mortgageCase);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(mortgageCase);
    }

    public List<String> validate(MortgageCase mortgageCase) {
        List<String> problems = new ArrayList<>();
        if (rule1RatePercent(mortgageCase)) {
            problems.add("MORTGA_01");
        }
        if (rule2Amount(mortgageCase)) {
            problems.add("MORTGA_02");
        }
        if (rule3Priority(mortgageCase)) {
            problems.add("MORTGA_03");
        }
        if (rule4FeeAmount(mortgageCase)) {
            problems.add("MORTGA_04");
        }
        if (rule5Attempts(mortgageCase)) {
            problems.add("MORTGA_05");
        }
        if (rule6LimitAmount(mortgageCase)) {
            problems.add("MORTGA_06");
        }
        if (rule7Term(mortgageCase)) {
            problems.add("MORTGA_07");
        }
        if (rule8Score(mortgageCase)) {
            problems.add("MORTGA_08");
        }
        if (rule9RatePercent(mortgageCase)) {
            problems.add("MORTGA_09");
        }
        if (rule10Amount(mortgageCase)) {
            problems.add("MORTGA_10");
        }
        if (rule11Priority(mortgageCase)) {
            problems.add("MORTGA_11");
        }
        if (rule12FeeAmount(mortgageCase)) {
            problems.add("MORTGA_12");
        }
        if (rule13Attempts(mortgageCase)) {
            problems.add("MORTGA_13");
        }
        if (rule14LimitAmount(mortgageCase)) {
            problems.add("MORTGA_14");
        }
        if (rule15Term(mortgageCase)) {
            problems.add("MORTGA_15");
        }
        if (rule16Score(mortgageCase)) {
            problems.add("MORTGA_16");
        }
        if (rule17RatePercent(mortgageCase)) {
            problems.add("MORTGA_17");
        }
        if (rule18Amount(mortgageCase)) {
            problems.add("MORTGA_18");
        }
        if (rule19Priority(mortgageCase)) {
            problems.add("MORTGA_19");
        }
        if (rule20FeeAmount(mortgageCase)) {
            problems.add("MORTGA_20");
        }
        if (rule21Attempts(mortgageCase)) {
            problems.add("MORTGA_21");
        }
        if (rule22LimitAmount(mortgageCase)) {
            problems.add("MORTGA_22");
        }
        if (rule23Term(mortgageCase)) {
            problems.add("MORTGA_23");
        }
        if (rule24Score(mortgageCase)) {
            problems.add("MORTGA_24");
        }
        if (rule25RatePercent(mortgageCase)) {
            problems.add("MORTGA_25");
        }
        if (rule26Amount(mortgageCase)) {
            problems.add("MORTGA_26");
        }
        if (rule27Priority(mortgageCase)) {
            problems.add("MORTGA_27");
        }
        if (rule28FeeAmount(mortgageCase)) {
            problems.add("MORTGA_28");
        }
        if (rule29Attempts(mortgageCase)) {
            problems.add("MORTGA_29");
        }
        if (rule30LimitAmount(mortgageCase)) {
            problems.add("MORTGA_30");
        }
        if (rule31Term(mortgageCase)) {
            problems.add("MORTGA_31");
        }
        if (rule32Score(mortgageCase)) {
            problems.add("MORTGA_32");
        }
        if (rule33RatePercent(mortgageCase)) {
            problems.add("MORTGA_33");
        }
        if (rule34Amount(mortgageCase)) {
            problems.add("MORTGA_34");
        }
        if (rule35Priority(mortgageCase)) {
            problems.add("MORTGA_35");
        }
        if (rule36FeeAmount(mortgageCase)) {
            problems.add("MORTGA_36");
        }
        if (rule37Attempts(mortgageCase)) {
            problems.add("MORTGA_37");
        }
        if (rule38LimitAmount(mortgageCase)) {
            problems.add("MORTGA_38");
        }
        if (rule39Term(mortgageCase)) {
            problems.add("MORTGA_39");
        }
        if (rule40Score(mortgageCase)) {
            problems.add("MORTGA_40");
        }
        if (rule41RatePercent(mortgageCase)) {
            problems.add("MORTGA_41");
        }
        if (rule42Amount(mortgageCase)) {
            problems.add("MORTGA_42");
        }
        if (rule43Priority(mortgageCase)) {
            problems.add("MORTGA_43");
        }
        if (rule44FeeAmount(mortgageCase)) {
            problems.add("MORTGA_44");
        }
        if (rule45Attempts(mortgageCase)) {
            problems.add("MORTGA_45");
        }
        if (rule46LimitAmount(mortgageCase)) {
            problems.add("MORTGA_46");
        }
        if (rule47Term(mortgageCase)) {
            problems.add("MORTGA_47");
        }
        if (rule48Score(mortgageCase)) {
            problems.add("MORTGA_48");
        }
        if (rule49RatePercent(mortgageCase)) {
            problems.add("MORTGA_49");
        }
        if (rule50Amount(mortgageCase)) {
            problems.add("MORTGA_50");
        }
        if (rule51Priority(mortgageCase)) {
            problems.add("MORTGA_51");
        }
        if (rule52FeeAmount(mortgageCase)) {
            problems.add("MORTGA_52");
        }
        if (rule53Attempts(mortgageCase)) {
            problems.add("MORTGA_53");
        }
        if (rule54LimitAmount(mortgageCase)) {
            problems.add("MORTGA_54");
        }
        if (rule55Term(mortgageCase)) {
            problems.add("MORTGA_55");
        }
        if (rule56Score(mortgageCase)) {
            problems.add("MORTGA_56");
        }
        if (rule57RatePercent(mortgageCase)) {
            problems.add("MORTGA_57");
        }
        if (rule58Amount(mortgageCase)) {
            problems.add("MORTGA_58");
        }
        if (rule59Priority(mortgageCase)) {
            problems.add("MORTGA_59");
        }
        if (rule60FeeAmount(mortgageCase)) {
            problems.add("MORTGA_60");
        }
        if (rule61Attempts(mortgageCase)) {
            problems.add("MORTGA_61");
        }
        if (rule62LimitAmount(mortgageCase)) {
            problems.add("MORTGA_62");
        }
        if (rule63Term(mortgageCase)) {
            problems.add("MORTGA_63");
        }
        if (rule64Score(mortgageCase)) {
            problems.add("MORTGA_64");
        }
        if (rule65RatePercent(mortgageCase)) {
            problems.add("MORTGA_65");
        }
        if (rule66Amount(mortgageCase)) {
            problems.add("MORTGA_66");
        }
        if (rule67Priority(mortgageCase)) {
            problems.add("MORTGA_67");
        }
        if (rule68FeeAmount(mortgageCase)) {
            problems.add("MORTGA_68");
        }
        if (rule69Attempts(mortgageCase)) {
            problems.add("MORTGA_69");
        }
        if (rule70LimitAmount(mortgageCase)) {
            problems.add("MORTGA_70");
        }
        if (rule71Term(mortgageCase)) {
            problems.add("MORTGA_71");
        }
        if (rule72Score(mortgageCase)) {
            problems.add("MORTGA_72");
        }
        if (rule73RatePercent(mortgageCase)) {
            problems.add("MORTGA_73");
        }
        if (rule74Amount(mortgageCase)) {
            problems.add("MORTGA_74");
        }
        if (rule75Priority(mortgageCase)) {
            problems.add("MORTGA_75");
        }
        if (rule76FeeAmount(mortgageCase)) {
            problems.add("MORTGA_76");
        }
        if (rule77Attempts(mortgageCase)) {
            problems.add("MORTGA_77");
        }
        if (rule78LimitAmount(mortgageCase)) {
            problems.add("MORTGA_78");
        }
        if (rule79Term(mortgageCase)) {
            problems.add("MORTGA_79");
        }
        if (rule80Score(mortgageCase)) {
            problems.add("MORTGA_80");
        }
        if (rule81RatePercent(mortgageCase)) {
            problems.add("MORTGA_81");
        }
        if (rule82Amount(mortgageCase)) {
            problems.add("MORTGA_82");
        }
        if (rule83Priority(mortgageCase)) {
            problems.add("MORTGA_83");
        }
        if (rule84FeeAmount(mortgageCase)) {
            problems.add("MORTGA_84");
        }
        if (rule85Attempts(mortgageCase)) {
            problems.add("MORTGA_85");
        }
        if (rule86LimitAmount(mortgageCase)) {
            problems.add("MORTGA_86");
        }
        if (rule87Term(mortgageCase)) {
            problems.add("MORTGA_87");
        }
        if (rule88Score(mortgageCase)) {
            problems.add("MORTGA_88");
        }
        if (rule89RatePercent(mortgageCase)) {
            problems.add("MORTGA_89");
        }
        if (rule90Amount(mortgageCase)) {
            problems.add("MORTGA_90");
        }
        if (rule91Priority(mortgageCase)) {
            problems.add("MORTGA_91");
        }
        if (rule92FeeAmount(mortgageCase)) {
            problems.add("MORTGA_92");
        }
        if (rule93Attempts(mortgageCase)) {
            problems.add("MORTGA_93");
        }
        if (rule94LimitAmount(mortgageCase)) {
            problems.add("MORTGA_94");
        }
        if (rule95Term(mortgageCase)) {
            problems.add("MORTGA_95");
        }
        if (rule96Score(mortgageCase)) {
            problems.add("MORTGA_96");
        }
        if (rule97RatePercent(mortgageCase)) {
            problems.add("MORTGA_97");
        }
        return problems;
    }

    /** MORTGA_01: ratePercent >= 14.66. */
    boolean rule1RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("14.66")) >= 0;
    }

    /** MORTGA_02: amount < 25000. */
    boolean rule2Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** MORTGA_03: priority > 20. */
    boolean rule3Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 20;
    }

    /** MORTGA_04: feeAmount < 10000. */
    boolean rule4FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** MORTGA_05: attempts < 14. */
    boolean rule5Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() < 14;
    }

    /** MORTGA_06: limitAmount > 1000. */
    boolean rule6LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** MORTGA_07: term < 31. */
    boolean rule7Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() < 31;
    }

    /** MORTGA_08: score >= 21. */
    boolean rule8Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() >= 21;
    }

    /** MORTGA_09: ratePercent >= 28.48. */
    boolean rule9RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("28.48")) >= 0;
    }

    /** MORTGA_10: amount >= 5000. */
    boolean rule10Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** MORTGA_11: priority < 25. */
    boolean rule11Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() < 25;
    }

    /** MORTGA_12: feeAmount > 10000. */
    boolean rule12FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** MORTGA_13: attempts >= 22. */
    boolean rule13Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 22;
    }

    /** MORTGA_14: limitAmount > 500. */
    boolean rule14LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** MORTGA_15: term >= 5. */
    boolean rule15Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() >= 5;
    }

    /** MORTGA_16: score < 29. */
    boolean rule16Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() < 29;
    }

    /** MORTGA_17: ratePercent >= 29.63. */
    boolean rule17RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("29.63")) >= 0;
    }

    /** MORTGA_18: amount < 2500. */
    boolean rule18Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** MORTGA_19: priority > 12. */
    boolean rule19Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 12;
    }

    /** MORTGA_20: feeAmount > 10000. */
    boolean rule20FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** MORTGA_21: attempts > 34. */
    boolean rule21Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() > 34;
    }

    /** MORTGA_22: limitAmount > 5000. */
    boolean rule22LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** MORTGA_23: term > 9. */
    boolean rule23Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() > 9;
    }

    /** MORTGA_24: score < 6. */
    boolean rule24Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() < 6;
    }

    /** MORTGA_25: ratePercent >= 19.08. */
    boolean rule25RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("19.08")) >= 0;
    }

    /** MORTGA_26: amount < 250. */
    boolean rule26Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** MORTGA_27: priority >= 16. */
    boolean rule27Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() >= 16;
    }

    /** MORTGA_28: feeAmount > 10000. */
    boolean rule28FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** MORTGA_29: attempts < 7. */
    boolean rule29Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() < 7;
    }

    /** MORTGA_30: limitAmount > 250. */
    boolean rule30LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** MORTGA_31: term > 39. */
    boolean rule31Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() > 39;
    }

    /** MORTGA_32: score < 16. */
    boolean rule32Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() < 16;
    }

    /** MORTGA_33: ratePercent < 27.58. */
    boolean rule33RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("27.58")) < 0;
    }

    /** MORTGA_34: amount > 5000. */
    boolean rule34Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** MORTGA_35: priority < 23. */
    boolean rule35Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() < 23;
    }

    /** MORTGA_36: feeAmount >= 1000. */
    boolean rule36FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** MORTGA_37: attempts > 8. */
    boolean rule37Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() > 8;
    }

    /** MORTGA_38: limitAmount > 500. */
    boolean rule38LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** MORTGA_39: term > 40. */
    boolean rule39Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() > 40;
    }

    /** MORTGA_40: score > 18. */
    boolean rule40Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 18;
    }

    /** MORTGA_41: ratePercent >= 2.1. */
    boolean rule41RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("2.1")) >= 0;
    }

    /** MORTGA_42: amount > 5000. */
    boolean rule42Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** MORTGA_43: priority < 18. */
    boolean rule43Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() < 18;
    }

    /** MORTGA_44: feeAmount > 250. */
    boolean rule44FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** MORTGA_45: attempts > 16. */
    boolean rule45Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() > 16;
    }

    /** MORTGA_46: limitAmount >= 5000. */
    boolean rule46LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** MORTGA_47: term < 37. */
    boolean rule47Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() < 37;
    }

    /** MORTGA_48: score >= 40. */
    boolean rule48Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() >= 40;
    }

    /** MORTGA_49: ratePercent < 15.78. */
    boolean rule49RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("15.78")) < 0;
    }

    /** MORTGA_50: amount > 5000. */
    boolean rule50Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** MORTGA_51: priority >= 18. */
    boolean rule51Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() >= 18;
    }

    /** MORTGA_52: feeAmount < 25000. */
    boolean rule52FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** MORTGA_53: attempts > 24. */
    boolean rule53Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() > 24;
    }

    /** MORTGA_54: limitAmount < 2500. */
    boolean rule54LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** MORTGA_55: term > 10. */
    boolean rule55Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() > 10;
    }

    /** MORTGA_56: score > 5. */
    boolean rule56Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 5;
    }

    /** MORTGA_57: ratePercent < 22.21. */
    boolean rule57RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("22.21")) < 0;
    }

    /** MORTGA_58: amount >= 500. */
    boolean rule58Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** MORTGA_59: priority < 36. */
    boolean rule59Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() < 36;
    }

    /** MORTGA_60: feeAmount >= 1000. */
    boolean rule60FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** MORTGA_61: attempts >= 40. */
    boolean rule61Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 40;
    }

    /** MORTGA_62: limitAmount > 10000. */
    boolean rule62LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** MORTGA_63: term >= 20. */
    boolean rule63Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() >= 20;
    }

    /** MORTGA_64: score > 19. */
    boolean rule64Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 19;
    }

    /** MORTGA_65: ratePercent > 13.47. */
    boolean rule65RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("13.47")) > 0;
    }

    /** MORTGA_66: amount < 10000. */
    boolean rule66Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** MORTGA_67: priority > 39. */
    boolean rule67Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 39;
    }

    /** MORTGA_68: feeAmount >= 1000. */
    boolean rule68FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** MORTGA_69: attempts < 26. */
    boolean rule69Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() < 26;
    }

    /** MORTGA_70: limitAmount < 25000. */
    boolean rule70LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** MORTGA_71: term > 33. */
    boolean rule71Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() > 33;
    }

    /** MORTGA_72: score > 2. */
    boolean rule72Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 2;
    }

    /** MORTGA_73: ratePercent > 18.31. */
    boolean rule73RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("18.31")) > 0;
    }

    /** MORTGA_74: amount < 25000. */
    boolean rule74Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** MORTGA_75: priority > 39. */
    boolean rule75Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 39;
    }

    /** MORTGA_76: feeAmount > 5000. */
    boolean rule76FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** MORTGA_77: attempts > 35. */
    boolean rule77Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() > 35;
    }

    /** MORTGA_78: limitAmount < 2500. */
    boolean rule78LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** MORTGA_79: term < 22. */
    boolean rule79Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() < 22;
    }

    /** MORTGA_80: score > 11. */
    boolean rule80Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 11;
    }

    /** MORTGA_81: ratePercent >= 28.03. */
    boolean rule81RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("28.03")) >= 0;
    }

    /** MORTGA_82: amount < 1000. */
    boolean rule82Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** MORTGA_83: priority > 36. */
    boolean rule83Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 36;
    }

    /** MORTGA_84: feeAmount >= 10000. */
    boolean rule84FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** MORTGA_85: attempts >= 38. */
    boolean rule85Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 38;
    }

    /** MORTGA_86: limitAmount > 25000. */
    boolean rule86LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** MORTGA_87: term < 11. */
    boolean rule87Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() < 11;
    }

    /** MORTGA_88: score < 13. */
    boolean rule88Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() < 13;
    }

    /** MORTGA_89: ratePercent >= 24.72. */
    boolean rule89RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("24.72")) >= 0;
    }

    /** MORTGA_90: amount < 5000. */
    boolean rule90Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** MORTGA_91: priority > 31. */
    boolean rule91Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 31;
    }

    /** MORTGA_92: feeAmount > 10000. */
    boolean rule92FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** MORTGA_93: attempts >= 27. */
    boolean rule93Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 27;
    }

    /** MORTGA_94: limitAmount >= 10000. */
    boolean rule94LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** MORTGA_95: term >= 39. */
    boolean rule95Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() >= 39;
    }

    /** MORTGA_96: score < 5. */
    boolean rule96Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() < 5;
    }

    /** MORTGA_97: ratePercent < 21.21. */
    boolean rule97RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("21.21")) < 0;
    }
}

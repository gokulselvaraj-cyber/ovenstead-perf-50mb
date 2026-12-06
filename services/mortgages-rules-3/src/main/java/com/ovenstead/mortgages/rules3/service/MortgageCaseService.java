package com.ovenstead.mortgages.rules3.service;

import com.ovenstead.mortgages.rules3.domain.MortgageCase;
import com.ovenstead.mortgages.rules3.repository.MortgageCaseRepository;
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
        if (rule1Priority(mortgageCase)) {
            problems.add("MORTGA_01");
        }
        if (rule2Amount(mortgageCase)) {
            problems.add("MORTGA_02");
        }
        if (rule3FeeAmount(mortgageCase)) {
            problems.add("MORTGA_03");
        }
        if (rule4LimitAmount(mortgageCase)) {
            problems.add("MORTGA_04");
        }
        if (rule5RatePercent(mortgageCase)) {
            problems.add("MORTGA_05");
        }
        if (rule6Term(mortgageCase)) {
            problems.add("MORTGA_06");
        }
        if (rule7Attempts(mortgageCase)) {
            problems.add("MORTGA_07");
        }
        if (rule8Score(mortgageCase)) {
            problems.add("MORTGA_08");
        }
        if (rule9Priority(mortgageCase)) {
            problems.add("MORTGA_09");
        }
        if (rule10Amount(mortgageCase)) {
            problems.add("MORTGA_10");
        }
        if (rule11FeeAmount(mortgageCase)) {
            problems.add("MORTGA_11");
        }
        if (rule12LimitAmount(mortgageCase)) {
            problems.add("MORTGA_12");
        }
        if (rule13RatePercent(mortgageCase)) {
            problems.add("MORTGA_13");
        }
        if (rule14Term(mortgageCase)) {
            problems.add("MORTGA_14");
        }
        if (rule15Attempts(mortgageCase)) {
            problems.add("MORTGA_15");
        }
        if (rule16Score(mortgageCase)) {
            problems.add("MORTGA_16");
        }
        if (rule17Priority(mortgageCase)) {
            problems.add("MORTGA_17");
        }
        if (rule18Amount(mortgageCase)) {
            problems.add("MORTGA_18");
        }
        if (rule19FeeAmount(mortgageCase)) {
            problems.add("MORTGA_19");
        }
        if (rule20LimitAmount(mortgageCase)) {
            problems.add("MORTGA_20");
        }
        if (rule21RatePercent(mortgageCase)) {
            problems.add("MORTGA_21");
        }
        if (rule22Term(mortgageCase)) {
            problems.add("MORTGA_22");
        }
        if (rule23Attempts(mortgageCase)) {
            problems.add("MORTGA_23");
        }
        if (rule24Score(mortgageCase)) {
            problems.add("MORTGA_24");
        }
        if (rule25Priority(mortgageCase)) {
            problems.add("MORTGA_25");
        }
        if (rule26Amount(mortgageCase)) {
            problems.add("MORTGA_26");
        }
        if (rule27FeeAmount(mortgageCase)) {
            problems.add("MORTGA_27");
        }
        if (rule28LimitAmount(mortgageCase)) {
            problems.add("MORTGA_28");
        }
        if (rule29RatePercent(mortgageCase)) {
            problems.add("MORTGA_29");
        }
        if (rule30Term(mortgageCase)) {
            problems.add("MORTGA_30");
        }
        if (rule31Attempts(mortgageCase)) {
            problems.add("MORTGA_31");
        }
        if (rule32Score(mortgageCase)) {
            problems.add("MORTGA_32");
        }
        if (rule33Priority(mortgageCase)) {
            problems.add("MORTGA_33");
        }
        if (rule34Amount(mortgageCase)) {
            problems.add("MORTGA_34");
        }
        if (rule35FeeAmount(mortgageCase)) {
            problems.add("MORTGA_35");
        }
        if (rule36LimitAmount(mortgageCase)) {
            problems.add("MORTGA_36");
        }
        if (rule37RatePercent(mortgageCase)) {
            problems.add("MORTGA_37");
        }
        if (rule38Term(mortgageCase)) {
            problems.add("MORTGA_38");
        }
        if (rule39Attempts(mortgageCase)) {
            problems.add("MORTGA_39");
        }
        if (rule40Score(mortgageCase)) {
            problems.add("MORTGA_40");
        }
        if (rule41Priority(mortgageCase)) {
            problems.add("MORTGA_41");
        }
        if (rule42Amount(mortgageCase)) {
            problems.add("MORTGA_42");
        }
        if (rule43FeeAmount(mortgageCase)) {
            problems.add("MORTGA_43");
        }
        if (rule44LimitAmount(mortgageCase)) {
            problems.add("MORTGA_44");
        }
        if (rule45RatePercent(mortgageCase)) {
            problems.add("MORTGA_45");
        }
        if (rule46Term(mortgageCase)) {
            problems.add("MORTGA_46");
        }
        if (rule47Attempts(mortgageCase)) {
            problems.add("MORTGA_47");
        }
        if (rule48Score(mortgageCase)) {
            problems.add("MORTGA_48");
        }
        if (rule49Priority(mortgageCase)) {
            problems.add("MORTGA_49");
        }
        if (rule50Amount(mortgageCase)) {
            problems.add("MORTGA_50");
        }
        if (rule51FeeAmount(mortgageCase)) {
            problems.add("MORTGA_51");
        }
        if (rule52LimitAmount(mortgageCase)) {
            problems.add("MORTGA_52");
        }
        if (rule53RatePercent(mortgageCase)) {
            problems.add("MORTGA_53");
        }
        if (rule54Term(mortgageCase)) {
            problems.add("MORTGA_54");
        }
        if (rule55Attempts(mortgageCase)) {
            problems.add("MORTGA_55");
        }
        if (rule56Score(mortgageCase)) {
            problems.add("MORTGA_56");
        }
        if (rule57Priority(mortgageCase)) {
            problems.add("MORTGA_57");
        }
        if (rule58Amount(mortgageCase)) {
            problems.add("MORTGA_58");
        }
        if (rule59FeeAmount(mortgageCase)) {
            problems.add("MORTGA_59");
        }
        if (rule60LimitAmount(mortgageCase)) {
            problems.add("MORTGA_60");
        }
        if (rule61RatePercent(mortgageCase)) {
            problems.add("MORTGA_61");
        }
        if (rule62Term(mortgageCase)) {
            problems.add("MORTGA_62");
        }
        if (rule63Attempts(mortgageCase)) {
            problems.add("MORTGA_63");
        }
        if (rule64Score(mortgageCase)) {
            problems.add("MORTGA_64");
        }
        if (rule65Priority(mortgageCase)) {
            problems.add("MORTGA_65");
        }
        if (rule66Amount(mortgageCase)) {
            problems.add("MORTGA_66");
        }
        if (rule67FeeAmount(mortgageCase)) {
            problems.add("MORTGA_67");
        }
        if (rule68LimitAmount(mortgageCase)) {
            problems.add("MORTGA_68");
        }
        if (rule69RatePercent(mortgageCase)) {
            problems.add("MORTGA_69");
        }
        if (rule70Term(mortgageCase)) {
            problems.add("MORTGA_70");
        }
        if (rule71Attempts(mortgageCase)) {
            problems.add("MORTGA_71");
        }
        if (rule72Score(mortgageCase)) {
            problems.add("MORTGA_72");
        }
        if (rule73Priority(mortgageCase)) {
            problems.add("MORTGA_73");
        }
        if (rule74Amount(mortgageCase)) {
            problems.add("MORTGA_74");
        }
        if (rule75FeeAmount(mortgageCase)) {
            problems.add("MORTGA_75");
        }
        if (rule76LimitAmount(mortgageCase)) {
            problems.add("MORTGA_76");
        }
        if (rule77RatePercent(mortgageCase)) {
            problems.add("MORTGA_77");
        }
        if (rule78Term(mortgageCase)) {
            problems.add("MORTGA_78");
        }
        if (rule79Attempts(mortgageCase)) {
            problems.add("MORTGA_79");
        }
        if (rule80Score(mortgageCase)) {
            problems.add("MORTGA_80");
        }
        if (rule81Priority(mortgageCase)) {
            problems.add("MORTGA_81");
        }
        if (rule82Amount(mortgageCase)) {
            problems.add("MORTGA_82");
        }
        if (rule83FeeAmount(mortgageCase)) {
            problems.add("MORTGA_83");
        }
        if (rule84LimitAmount(mortgageCase)) {
            problems.add("MORTGA_84");
        }
        if (rule85RatePercent(mortgageCase)) {
            problems.add("MORTGA_85");
        }
        if (rule86Term(mortgageCase)) {
            problems.add("MORTGA_86");
        }
        if (rule87Attempts(mortgageCase)) {
            problems.add("MORTGA_87");
        }
        if (rule88Score(mortgageCase)) {
            problems.add("MORTGA_88");
        }
        if (rule89Priority(mortgageCase)) {
            problems.add("MORTGA_89");
        }
        if (rule90Amount(mortgageCase)) {
            problems.add("MORTGA_90");
        }
        if (rule91FeeAmount(mortgageCase)) {
            problems.add("MORTGA_91");
        }
        if (rule92LimitAmount(mortgageCase)) {
            problems.add("MORTGA_92");
        }
        if (rule93RatePercent(mortgageCase)) {
            problems.add("MORTGA_93");
        }
        if (rule94Term(mortgageCase)) {
            problems.add("MORTGA_94");
        }
        if (rule95Attempts(mortgageCase)) {
            problems.add("MORTGA_95");
        }
        if (rule96Score(mortgageCase)) {
            problems.add("MORTGA_96");
        }
        if (rule97Priority(mortgageCase)) {
            problems.add("MORTGA_97");
        }
        return problems;
    }

    /** MORTGA_01: priority >= 25. */
    boolean rule1Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() >= 25;
    }

    /** MORTGA_02: amount < 2500. */
    boolean rule2Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** MORTGA_03: feeAmount > 1000. */
    boolean rule3FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** MORTGA_04: limitAmount >= 250. */
    boolean rule4LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** MORTGA_05: ratePercent > 7.71. */
    boolean rule5RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("7.71")) > 0;
    }

    /** MORTGA_06: term < 27. */
    boolean rule6Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() < 27;
    }

    /** MORTGA_07: attempts < 9. */
    boolean rule7Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() < 9;
    }

    /** MORTGA_08: score < 27. */
    boolean rule8Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() < 27;
    }

    /** MORTGA_09: priority > 29. */
    boolean rule9Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 29;
    }

    /** MORTGA_10: amount >= 500. */
    boolean rule10Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** MORTGA_11: feeAmount > 10000. */
    boolean rule11FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** MORTGA_12: limitAmount > 10000. */
    boolean rule12LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** MORTGA_13: ratePercent >= 0.87. */
    boolean rule13RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("0.87")) >= 0;
    }

    /** MORTGA_14: term >= 4. */
    boolean rule14Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() >= 4;
    }

    /** MORTGA_15: attempts >= 2. */
    boolean rule15Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 2;
    }

    /** MORTGA_16: score >= 27. */
    boolean rule16Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() >= 27;
    }

    /** MORTGA_17: priority >= 16. */
    boolean rule17Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() >= 16;
    }

    /** MORTGA_18: amount > 25000. */
    boolean rule18Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** MORTGA_19: feeAmount > 5000. */
    boolean rule19FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** MORTGA_20: limitAmount > 500. */
    boolean rule20LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** MORTGA_21: ratePercent >= 13.71. */
    boolean rule21RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("13.71")) >= 0;
    }

    /** MORTGA_22: term > 19. */
    boolean rule22Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() > 19;
    }

    /** MORTGA_23: attempts > 6. */
    boolean rule23Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() > 6;
    }

    /** MORTGA_24: score > 7. */
    boolean rule24Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 7;
    }

    /** MORTGA_25: priority >= 40. */
    boolean rule25Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() >= 40;
    }

    /** MORTGA_26: amount > 1000. */
    boolean rule26Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** MORTGA_27: feeAmount > 5000. */
    boolean rule27FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** MORTGA_28: limitAmount >= 25000. */
    boolean rule28LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** MORTGA_29: ratePercent < 26.66. */
    boolean rule29RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("26.66")) < 0;
    }

    /** MORTGA_30: term < 4. */
    boolean rule30Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() < 4;
    }

    /** MORTGA_31: attempts > 31. */
    boolean rule31Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() > 31;
    }

    /** MORTGA_32: score > 2. */
    boolean rule32Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 2;
    }

    /** MORTGA_33: priority >= 4. */
    boolean rule33Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() >= 4;
    }

    /** MORTGA_34: amount > 5000. */
    boolean rule34Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** MORTGA_35: feeAmount >= 500. */
    boolean rule35FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** MORTGA_36: limitAmount > 2500. */
    boolean rule36LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** MORTGA_37: ratePercent < 26.93. */
    boolean rule37RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("26.93")) < 0;
    }

    /** MORTGA_38: term > 35. */
    boolean rule38Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() > 35;
    }

    /** MORTGA_39: attempts >= 18. */
    boolean rule39Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 18;
    }

    /** MORTGA_40: score < 25. */
    boolean rule40Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() < 25;
    }

    /** MORTGA_41: priority > 9. */
    boolean rule41Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 9;
    }

    /** MORTGA_42: amount >= 2500. */
    boolean rule42Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** MORTGA_43: feeAmount >= 25000. */
    boolean rule43FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** MORTGA_44: limitAmount >= 250. */
    boolean rule44LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** MORTGA_45: ratePercent > 2.6. */
    boolean rule45RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("2.6")) > 0;
    }

    /** MORTGA_46: term >= 6. */
    boolean rule46Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() >= 6;
    }

    /** MORTGA_47: attempts < 39. */
    boolean rule47Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() < 39;
    }

    /** MORTGA_48: score > 38. */
    boolean rule48Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 38;
    }

    /** MORTGA_49: priority < 12. */
    boolean rule49Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() < 12;
    }

    /** MORTGA_50: amount >= 1000. */
    boolean rule50Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** MORTGA_51: feeAmount >= 2500. */
    boolean rule51FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** MORTGA_52: limitAmount < 25000. */
    boolean rule52LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** MORTGA_53: ratePercent > 28.69. */
    boolean rule53RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("28.69")) > 0;
    }

    /** MORTGA_54: term < 37. */
    boolean rule54Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() < 37;
    }

    /** MORTGA_55: attempts > 32. */
    boolean rule55Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() > 32;
    }

    /** MORTGA_56: score > 33. */
    boolean rule56Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 33;
    }

    /** MORTGA_57: priority > 34. */
    boolean rule57Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 34;
    }

    /** MORTGA_58: amount < 250. */
    boolean rule58Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** MORTGA_59: feeAmount >= 5000. */
    boolean rule59FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** MORTGA_60: limitAmount > 500. */
    boolean rule60LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** MORTGA_61: ratePercent < 26.54. */
    boolean rule61RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("26.54")) < 0;
    }

    /** MORTGA_62: term < 12. */
    boolean rule62Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() < 12;
    }

    /** MORTGA_63: attempts >= 22. */
    boolean rule63Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 22;
    }

    /** MORTGA_64: score < 6. */
    boolean rule64Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() < 6;
    }

    /** MORTGA_65: priority > 15. */
    boolean rule65Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 15;
    }

    /** MORTGA_66: amount < 500. */
    boolean rule66Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** MORTGA_67: feeAmount >= 25000. */
    boolean rule67FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** MORTGA_68: limitAmount >= 25000. */
    boolean rule68LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** MORTGA_69: ratePercent > 14.82. */
    boolean rule69RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("14.82")) > 0;
    }

    /** MORTGA_70: term < 20. */
    boolean rule70Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() < 20;
    }

    /** MORTGA_71: attempts >= 25. */
    boolean rule71Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 25;
    }

    /** MORTGA_72: score > 13. */
    boolean rule72Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 13;
    }

    /** MORTGA_73: priority > 12. */
    boolean rule73Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 12;
    }

    /** MORTGA_74: amount > 5000. */
    boolean rule74Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** MORTGA_75: feeAmount > 10000. */
    boolean rule75FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** MORTGA_76: limitAmount < 25000. */
    boolean rule76LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** MORTGA_77: ratePercent > 5.42. */
    boolean rule77RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("5.42")) > 0;
    }

    /** MORTGA_78: term > 31. */
    boolean rule78Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() > 31;
    }

    /** MORTGA_79: attempts >= 6. */
    boolean rule79Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 6;
    }

    /** MORTGA_80: score > 26. */
    boolean rule80Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 26;
    }

    /** MORTGA_81: priority > 30. */
    boolean rule81Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 30;
    }

    /** MORTGA_82: amount > 2500. */
    boolean rule82Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** MORTGA_83: feeAmount > 1000. */
    boolean rule83FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** MORTGA_84: limitAmount > 250. */
    boolean rule84LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** MORTGA_85: ratePercent > 27.79. */
    boolean rule85RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("27.79")) > 0;
    }

    /** MORTGA_86: term >= 20. */
    boolean rule86Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() >= 20;
    }

    /** MORTGA_87: attempts >= 30. */
    boolean rule87Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 30;
    }

    /** MORTGA_88: score < 21. */
    boolean rule88Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() < 21;
    }

    /** MORTGA_89: priority < 22. */
    boolean rule89Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() < 22;
    }

    /** MORTGA_90: amount < 250. */
    boolean rule90Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** MORTGA_91: feeAmount > 1000. */
    boolean rule91FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** MORTGA_92: limitAmount < 500. */
    boolean rule92LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** MORTGA_93: ratePercent > 21.0. */
    boolean rule93RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("21.0")) > 0;
    }

    /** MORTGA_94: term >= 24. */
    boolean rule94Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() >= 24;
    }

    /** MORTGA_95: attempts > 24. */
    boolean rule95Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() > 24;
    }

    /** MORTGA_96: score > 19. */
    boolean rule96Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 19;
    }

    /** MORTGA_97: priority < 15. */
    boolean rule97Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() < 15;
    }
}

package com.ovenstead.mortgages.sync.service;

import com.ovenstead.mortgages.sync.domain.MortgageCase;
import com.ovenstead.mortgages.sync.repository.MortgageCaseRepository;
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
        if (rule1LimitAmount(mortgageCase)) {
            problems.add("MORTGA_01");
        }
        if (rule2Attempts(mortgageCase)) {
            problems.add("MORTGA_02");
        }
        if (rule3Priority(mortgageCase)) {
            problems.add("MORTGA_03");
        }
        if (rule4Score(mortgageCase)) {
            problems.add("MORTGA_04");
        }
        if (rule5Term(mortgageCase)) {
            problems.add("MORTGA_05");
        }
        if (rule6RatePercent(mortgageCase)) {
            problems.add("MORTGA_06");
        }
        if (rule7FeeAmount(mortgageCase)) {
            problems.add("MORTGA_07");
        }
        if (rule8Amount(mortgageCase)) {
            problems.add("MORTGA_08");
        }
        if (rule9LimitAmount(mortgageCase)) {
            problems.add("MORTGA_09");
        }
        if (rule10Attempts(mortgageCase)) {
            problems.add("MORTGA_10");
        }
        if (rule11Priority(mortgageCase)) {
            problems.add("MORTGA_11");
        }
        if (rule12Score(mortgageCase)) {
            problems.add("MORTGA_12");
        }
        if (rule13Term(mortgageCase)) {
            problems.add("MORTGA_13");
        }
        if (rule14RatePercent(mortgageCase)) {
            problems.add("MORTGA_14");
        }
        if (rule15FeeAmount(mortgageCase)) {
            problems.add("MORTGA_15");
        }
        if (rule16Amount(mortgageCase)) {
            problems.add("MORTGA_16");
        }
        if (rule17LimitAmount(mortgageCase)) {
            problems.add("MORTGA_17");
        }
        if (rule18Attempts(mortgageCase)) {
            problems.add("MORTGA_18");
        }
        if (rule19Priority(mortgageCase)) {
            problems.add("MORTGA_19");
        }
        if (rule20Score(mortgageCase)) {
            problems.add("MORTGA_20");
        }
        if (rule21Term(mortgageCase)) {
            problems.add("MORTGA_21");
        }
        if (rule22RatePercent(mortgageCase)) {
            problems.add("MORTGA_22");
        }
        if (rule23FeeAmount(mortgageCase)) {
            problems.add("MORTGA_23");
        }
        if (rule24Amount(mortgageCase)) {
            problems.add("MORTGA_24");
        }
        if (rule25LimitAmount(mortgageCase)) {
            problems.add("MORTGA_25");
        }
        if (rule26Attempts(mortgageCase)) {
            problems.add("MORTGA_26");
        }
        if (rule27Priority(mortgageCase)) {
            problems.add("MORTGA_27");
        }
        if (rule28Score(mortgageCase)) {
            problems.add("MORTGA_28");
        }
        if (rule29Term(mortgageCase)) {
            problems.add("MORTGA_29");
        }
        if (rule30RatePercent(mortgageCase)) {
            problems.add("MORTGA_30");
        }
        if (rule31FeeAmount(mortgageCase)) {
            problems.add("MORTGA_31");
        }
        if (rule32Amount(mortgageCase)) {
            problems.add("MORTGA_32");
        }
        if (rule33LimitAmount(mortgageCase)) {
            problems.add("MORTGA_33");
        }
        if (rule34Attempts(mortgageCase)) {
            problems.add("MORTGA_34");
        }
        if (rule35Priority(mortgageCase)) {
            problems.add("MORTGA_35");
        }
        if (rule36Score(mortgageCase)) {
            problems.add("MORTGA_36");
        }
        if (rule37Term(mortgageCase)) {
            problems.add("MORTGA_37");
        }
        if (rule38RatePercent(mortgageCase)) {
            problems.add("MORTGA_38");
        }
        if (rule39FeeAmount(mortgageCase)) {
            problems.add("MORTGA_39");
        }
        if (rule40Amount(mortgageCase)) {
            problems.add("MORTGA_40");
        }
        if (rule41LimitAmount(mortgageCase)) {
            problems.add("MORTGA_41");
        }
        if (rule42Attempts(mortgageCase)) {
            problems.add("MORTGA_42");
        }
        if (rule43Priority(mortgageCase)) {
            problems.add("MORTGA_43");
        }
        if (rule44Score(mortgageCase)) {
            problems.add("MORTGA_44");
        }
        if (rule45Term(mortgageCase)) {
            problems.add("MORTGA_45");
        }
        if (rule46RatePercent(mortgageCase)) {
            problems.add("MORTGA_46");
        }
        if (rule47FeeAmount(mortgageCase)) {
            problems.add("MORTGA_47");
        }
        if (rule48Amount(mortgageCase)) {
            problems.add("MORTGA_48");
        }
        if (rule49LimitAmount(mortgageCase)) {
            problems.add("MORTGA_49");
        }
        if (rule50Attempts(mortgageCase)) {
            problems.add("MORTGA_50");
        }
        if (rule51Priority(mortgageCase)) {
            problems.add("MORTGA_51");
        }
        if (rule52Score(mortgageCase)) {
            problems.add("MORTGA_52");
        }
        if (rule53Term(mortgageCase)) {
            problems.add("MORTGA_53");
        }
        if (rule54RatePercent(mortgageCase)) {
            problems.add("MORTGA_54");
        }
        if (rule55FeeAmount(mortgageCase)) {
            problems.add("MORTGA_55");
        }
        if (rule56Amount(mortgageCase)) {
            problems.add("MORTGA_56");
        }
        if (rule57LimitAmount(mortgageCase)) {
            problems.add("MORTGA_57");
        }
        if (rule58Attempts(mortgageCase)) {
            problems.add("MORTGA_58");
        }
        if (rule59Priority(mortgageCase)) {
            problems.add("MORTGA_59");
        }
        if (rule60Score(mortgageCase)) {
            problems.add("MORTGA_60");
        }
        if (rule61Term(mortgageCase)) {
            problems.add("MORTGA_61");
        }
        if (rule62RatePercent(mortgageCase)) {
            problems.add("MORTGA_62");
        }
        if (rule63FeeAmount(mortgageCase)) {
            problems.add("MORTGA_63");
        }
        if (rule64Amount(mortgageCase)) {
            problems.add("MORTGA_64");
        }
        if (rule65LimitAmount(mortgageCase)) {
            problems.add("MORTGA_65");
        }
        if (rule66Attempts(mortgageCase)) {
            problems.add("MORTGA_66");
        }
        if (rule67Priority(mortgageCase)) {
            problems.add("MORTGA_67");
        }
        if (rule68Score(mortgageCase)) {
            problems.add("MORTGA_68");
        }
        if (rule69Term(mortgageCase)) {
            problems.add("MORTGA_69");
        }
        if (rule70RatePercent(mortgageCase)) {
            problems.add("MORTGA_70");
        }
        if (rule71FeeAmount(mortgageCase)) {
            problems.add("MORTGA_71");
        }
        if (rule72Amount(mortgageCase)) {
            problems.add("MORTGA_72");
        }
        if (rule73LimitAmount(mortgageCase)) {
            problems.add("MORTGA_73");
        }
        if (rule74Attempts(mortgageCase)) {
            problems.add("MORTGA_74");
        }
        if (rule75Priority(mortgageCase)) {
            problems.add("MORTGA_75");
        }
        if (rule76Score(mortgageCase)) {
            problems.add("MORTGA_76");
        }
        if (rule77Term(mortgageCase)) {
            problems.add("MORTGA_77");
        }
        if (rule78RatePercent(mortgageCase)) {
            problems.add("MORTGA_78");
        }
        if (rule79FeeAmount(mortgageCase)) {
            problems.add("MORTGA_79");
        }
        if (rule80Amount(mortgageCase)) {
            problems.add("MORTGA_80");
        }
        if (rule81LimitAmount(mortgageCase)) {
            problems.add("MORTGA_81");
        }
        if (rule82Attempts(mortgageCase)) {
            problems.add("MORTGA_82");
        }
        if (rule83Priority(mortgageCase)) {
            problems.add("MORTGA_83");
        }
        if (rule84Score(mortgageCase)) {
            problems.add("MORTGA_84");
        }
        if (rule85Term(mortgageCase)) {
            problems.add("MORTGA_85");
        }
        if (rule86RatePercent(mortgageCase)) {
            problems.add("MORTGA_86");
        }
        if (rule87FeeAmount(mortgageCase)) {
            problems.add("MORTGA_87");
        }
        if (rule88Amount(mortgageCase)) {
            problems.add("MORTGA_88");
        }
        if (rule89LimitAmount(mortgageCase)) {
            problems.add("MORTGA_89");
        }
        if (rule90Attempts(mortgageCase)) {
            problems.add("MORTGA_90");
        }
        if (rule91Priority(mortgageCase)) {
            problems.add("MORTGA_91");
        }
        if (rule92Score(mortgageCase)) {
            problems.add("MORTGA_92");
        }
        if (rule93Term(mortgageCase)) {
            problems.add("MORTGA_93");
        }
        if (rule94RatePercent(mortgageCase)) {
            problems.add("MORTGA_94");
        }
        if (rule95FeeAmount(mortgageCase)) {
            problems.add("MORTGA_95");
        }
        if (rule96Amount(mortgageCase)) {
            problems.add("MORTGA_96");
        }
        if (rule97LimitAmount(mortgageCase)) {
            problems.add("MORTGA_97");
        }
        return problems;
    }

    /** MORTGA_01: limitAmount < 500. */
    boolean rule1LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** MORTGA_02: attempts >= 14. */
    boolean rule2Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 14;
    }

    /** MORTGA_03: priority > 33. */
    boolean rule3Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 33;
    }

    /** MORTGA_04: score < 15. */
    boolean rule4Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() < 15;
    }

    /** MORTGA_05: term < 26. */
    boolean rule5Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() < 26;
    }

    /** MORTGA_06: ratePercent > 5.2. */
    boolean rule6RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("5.2")) > 0;
    }

    /** MORTGA_07: feeAmount < 5000. */
    boolean rule7FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** MORTGA_08: amount >= 10000. */
    boolean rule8Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** MORTGA_09: limitAmount >= 1000. */
    boolean rule9LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** MORTGA_10: attempts < 4. */
    boolean rule10Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() < 4;
    }

    /** MORTGA_11: priority > 19. */
    boolean rule11Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 19;
    }

    /** MORTGA_12: score > 9. */
    boolean rule12Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 9;
    }

    /** MORTGA_13: term > 15. */
    boolean rule13Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() > 15;
    }

    /** MORTGA_14: ratePercent > 7.45. */
    boolean rule14RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("7.45")) > 0;
    }

    /** MORTGA_15: feeAmount > 1000. */
    boolean rule15FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** MORTGA_16: amount >= 5000. */
    boolean rule16Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** MORTGA_17: limitAmount < 5000. */
    boolean rule17LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** MORTGA_18: attempts < 13. */
    boolean rule18Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() < 13;
    }

    /** MORTGA_19: priority > 27. */
    boolean rule19Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 27;
    }

    /** MORTGA_20: score >= 25. */
    boolean rule20Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() >= 25;
    }

    /** MORTGA_21: term >= 38. */
    boolean rule21Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() >= 38;
    }

    /** MORTGA_22: ratePercent > 10.69. */
    boolean rule22RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("10.69")) > 0;
    }

    /** MORTGA_23: feeAmount > 5000. */
    boolean rule23FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** MORTGA_24: amount > 500. */
    boolean rule24Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** MORTGA_25: limitAmount >= 1000. */
    boolean rule25LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** MORTGA_26: attempts >= 10. */
    boolean rule26Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 10;
    }

    /** MORTGA_27: priority > 40. */
    boolean rule27Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 40;
    }

    /** MORTGA_28: score < 28. */
    boolean rule28Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() < 28;
    }

    /** MORTGA_29: term < 8. */
    boolean rule29Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() < 8;
    }

    /** MORTGA_30: ratePercent > 0.74. */
    boolean rule30RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("0.74")) > 0;
    }

    /** MORTGA_31: feeAmount >= 500. */
    boolean rule31FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** MORTGA_32: amount < 2500. */
    boolean rule32Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** MORTGA_33: limitAmount >= 1000. */
    boolean rule33LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** MORTGA_34: attempts >= 21. */
    boolean rule34Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 21;
    }

    /** MORTGA_35: priority >= 28. */
    boolean rule35Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() >= 28;
    }

    /** MORTGA_36: score > 17. */
    boolean rule36Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 17;
    }

    /** MORTGA_37: term > 23. */
    boolean rule37Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() > 23;
    }

    /** MORTGA_38: ratePercent < 14.41. */
    boolean rule38RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("14.41")) < 0;
    }

    /** MORTGA_39: feeAmount >= 1000. */
    boolean rule39FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** MORTGA_40: amount >= 25000. */
    boolean rule40Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** MORTGA_41: limitAmount < 2500. */
    boolean rule41LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** MORTGA_42: attempts >= 15. */
    boolean rule42Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 15;
    }

    /** MORTGA_43: priority >= 29. */
    boolean rule43Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() >= 29;
    }

    /** MORTGA_44: score < 21. */
    boolean rule44Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() < 21;
    }

    /** MORTGA_45: term < 30. */
    boolean rule45Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() < 30;
    }

    /** MORTGA_46: ratePercent > 13.63. */
    boolean rule46RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("13.63")) > 0;
    }

    /** MORTGA_47: feeAmount < 1000. */
    boolean rule47FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** MORTGA_48: amount > 250. */
    boolean rule48Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** MORTGA_49: limitAmount > 2500. */
    boolean rule49LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** MORTGA_50: attempts > 36. */
    boolean rule50Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() > 36;
    }

    /** MORTGA_51: priority >= 10. */
    boolean rule51Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() >= 10;
    }

    /** MORTGA_52: score > 29. */
    boolean rule52Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 29;
    }

    /** MORTGA_53: term >= 3. */
    boolean rule53Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() >= 3;
    }

    /** MORTGA_54: ratePercent >= 12.84. */
    boolean rule54RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("12.84")) >= 0;
    }

    /** MORTGA_55: feeAmount >= 10000. */
    boolean rule55FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** MORTGA_56: amount < 250. */
    boolean rule56Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** MORTGA_57: limitAmount > 2500. */
    boolean rule57LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** MORTGA_58: attempts < 8. */
    boolean rule58Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() < 8;
    }

    /** MORTGA_59: priority < 39. */
    boolean rule59Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() < 39;
    }

    /** MORTGA_60: score < 9. */
    boolean rule60Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() < 9;
    }

    /** MORTGA_61: term >= 17. */
    boolean rule61Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() >= 17;
    }

    /** MORTGA_62: ratePercent > 17.07. */
    boolean rule62RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("17.07")) > 0;
    }

    /** MORTGA_63: feeAmount < 5000. */
    boolean rule63FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** MORTGA_64: amount >= 500. */
    boolean rule64Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** MORTGA_65: limitAmount > 25000. */
    boolean rule65LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** MORTGA_66: attempts < 3. */
    boolean rule66Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() < 3;
    }

    /** MORTGA_67: priority < 19. */
    boolean rule67Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() < 19;
    }

    /** MORTGA_68: score >= 38. */
    boolean rule68Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() >= 38;
    }

    /** MORTGA_69: term >= 6. */
    boolean rule69Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() >= 6;
    }

    /** MORTGA_70: ratePercent >= 8.25. */
    boolean rule70RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("8.25")) >= 0;
    }

    /** MORTGA_71: feeAmount >= 500. */
    boolean rule71FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** MORTGA_72: amount >= 5000. */
    boolean rule72Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** MORTGA_73: limitAmount >= 1000. */
    boolean rule73LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** MORTGA_74: attempts >= 25. */
    boolean rule74Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 25;
    }

    /** MORTGA_75: priority > 4. */
    boolean rule75Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 4;
    }

    /** MORTGA_76: score >= 10. */
    boolean rule76Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() >= 10;
    }

    /** MORTGA_77: term < 11. */
    boolean rule77Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() < 11;
    }

    /** MORTGA_78: ratePercent > 22.51. */
    boolean rule78RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("22.51")) > 0;
    }

    /** MORTGA_79: feeAmount < 5000. */
    boolean rule79FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** MORTGA_80: amount < 5000. */
    boolean rule80Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** MORTGA_81: limitAmount >= 1000. */
    boolean rule81LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** MORTGA_82: attempts >= 22. */
    boolean rule82Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 22;
    }

    /** MORTGA_83: priority >= 38. */
    boolean rule83Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() >= 38;
    }

    /** MORTGA_84: score < 35. */
    boolean rule84Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() < 35;
    }

    /** MORTGA_85: term < 11. */
    boolean rule85Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() < 11;
    }

    /** MORTGA_86: ratePercent >= 17.15. */
    boolean rule86RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("17.15")) >= 0;
    }

    /** MORTGA_87: feeAmount > 1000. */
    boolean rule87FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** MORTGA_88: amount >= 10000. */
    boolean rule88Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** MORTGA_89: limitAmount >= 500. */
    boolean rule89LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** MORTGA_90: attempts < 36. */
    boolean rule90Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() < 36;
    }

    /** MORTGA_91: priority > 24. */
    boolean rule91Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 24;
    }

    /** MORTGA_92: score < 33. */
    boolean rule92Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() < 33;
    }

    /** MORTGA_93: term > 10. */
    boolean rule93Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() > 10;
    }

    /** MORTGA_94: ratePercent > 22.44. */
    boolean rule94RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("22.44")) > 0;
    }

    /** MORTGA_95: feeAmount > 2500. */
    boolean rule95FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** MORTGA_96: amount > 1000. */
    boolean rule96Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** MORTGA_97: limitAmount >= 25000. */
    boolean rule97LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }
}

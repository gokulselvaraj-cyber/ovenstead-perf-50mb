package com.ovenstead.mortgages.rules2.service;

import com.ovenstead.mortgages.rules2.domain.MortgageCase;
import com.ovenstead.mortgages.rules2.repository.MortgageCaseRepository;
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
        if (rule2RatePercent(mortgageCase)) {
            problems.add("MORTGA_02");
        }
        if (rule3Amount(mortgageCase)) {
            problems.add("MORTGA_03");
        }
        if (rule4Attempts(mortgageCase)) {
            problems.add("MORTGA_04");
        }
        if (rule5LimitAmount(mortgageCase)) {
            problems.add("MORTGA_05");
        }
        if (rule6Score(mortgageCase)) {
            problems.add("MORTGA_06");
        }
        if (rule7FeeAmount(mortgageCase)) {
            problems.add("MORTGA_07");
        }
        if (rule8Term(mortgageCase)) {
            problems.add("MORTGA_08");
        }
        if (rule9Priority(mortgageCase)) {
            problems.add("MORTGA_09");
        }
        if (rule10RatePercent(mortgageCase)) {
            problems.add("MORTGA_10");
        }
        if (rule11Amount(mortgageCase)) {
            problems.add("MORTGA_11");
        }
        if (rule12Attempts(mortgageCase)) {
            problems.add("MORTGA_12");
        }
        if (rule13LimitAmount(mortgageCase)) {
            problems.add("MORTGA_13");
        }
        if (rule14Score(mortgageCase)) {
            problems.add("MORTGA_14");
        }
        if (rule15FeeAmount(mortgageCase)) {
            problems.add("MORTGA_15");
        }
        if (rule16Term(mortgageCase)) {
            problems.add("MORTGA_16");
        }
        if (rule17Priority(mortgageCase)) {
            problems.add("MORTGA_17");
        }
        if (rule18RatePercent(mortgageCase)) {
            problems.add("MORTGA_18");
        }
        if (rule19Amount(mortgageCase)) {
            problems.add("MORTGA_19");
        }
        if (rule20Attempts(mortgageCase)) {
            problems.add("MORTGA_20");
        }
        if (rule21LimitAmount(mortgageCase)) {
            problems.add("MORTGA_21");
        }
        if (rule22Score(mortgageCase)) {
            problems.add("MORTGA_22");
        }
        if (rule23FeeAmount(mortgageCase)) {
            problems.add("MORTGA_23");
        }
        if (rule24Term(mortgageCase)) {
            problems.add("MORTGA_24");
        }
        if (rule25Priority(mortgageCase)) {
            problems.add("MORTGA_25");
        }
        if (rule26RatePercent(mortgageCase)) {
            problems.add("MORTGA_26");
        }
        if (rule27Amount(mortgageCase)) {
            problems.add("MORTGA_27");
        }
        if (rule28Attempts(mortgageCase)) {
            problems.add("MORTGA_28");
        }
        if (rule29LimitAmount(mortgageCase)) {
            problems.add("MORTGA_29");
        }
        if (rule30Score(mortgageCase)) {
            problems.add("MORTGA_30");
        }
        if (rule31FeeAmount(mortgageCase)) {
            problems.add("MORTGA_31");
        }
        if (rule32Term(mortgageCase)) {
            problems.add("MORTGA_32");
        }
        if (rule33Priority(mortgageCase)) {
            problems.add("MORTGA_33");
        }
        if (rule34RatePercent(mortgageCase)) {
            problems.add("MORTGA_34");
        }
        if (rule35Amount(mortgageCase)) {
            problems.add("MORTGA_35");
        }
        if (rule36Attempts(mortgageCase)) {
            problems.add("MORTGA_36");
        }
        if (rule37LimitAmount(mortgageCase)) {
            problems.add("MORTGA_37");
        }
        if (rule38Score(mortgageCase)) {
            problems.add("MORTGA_38");
        }
        if (rule39FeeAmount(mortgageCase)) {
            problems.add("MORTGA_39");
        }
        if (rule40Term(mortgageCase)) {
            problems.add("MORTGA_40");
        }
        if (rule41Priority(mortgageCase)) {
            problems.add("MORTGA_41");
        }
        if (rule42RatePercent(mortgageCase)) {
            problems.add("MORTGA_42");
        }
        if (rule43Amount(mortgageCase)) {
            problems.add("MORTGA_43");
        }
        if (rule44Attempts(mortgageCase)) {
            problems.add("MORTGA_44");
        }
        if (rule45LimitAmount(mortgageCase)) {
            problems.add("MORTGA_45");
        }
        if (rule46Score(mortgageCase)) {
            problems.add("MORTGA_46");
        }
        if (rule47FeeAmount(mortgageCase)) {
            problems.add("MORTGA_47");
        }
        if (rule48Term(mortgageCase)) {
            problems.add("MORTGA_48");
        }
        if (rule49Priority(mortgageCase)) {
            problems.add("MORTGA_49");
        }
        if (rule50RatePercent(mortgageCase)) {
            problems.add("MORTGA_50");
        }
        if (rule51Amount(mortgageCase)) {
            problems.add("MORTGA_51");
        }
        if (rule52Attempts(mortgageCase)) {
            problems.add("MORTGA_52");
        }
        if (rule53LimitAmount(mortgageCase)) {
            problems.add("MORTGA_53");
        }
        if (rule54Score(mortgageCase)) {
            problems.add("MORTGA_54");
        }
        if (rule55FeeAmount(mortgageCase)) {
            problems.add("MORTGA_55");
        }
        if (rule56Term(mortgageCase)) {
            problems.add("MORTGA_56");
        }
        if (rule57Priority(mortgageCase)) {
            problems.add("MORTGA_57");
        }
        if (rule58RatePercent(mortgageCase)) {
            problems.add("MORTGA_58");
        }
        if (rule59Amount(mortgageCase)) {
            problems.add("MORTGA_59");
        }
        if (rule60Attempts(mortgageCase)) {
            problems.add("MORTGA_60");
        }
        if (rule61LimitAmount(mortgageCase)) {
            problems.add("MORTGA_61");
        }
        if (rule62Score(mortgageCase)) {
            problems.add("MORTGA_62");
        }
        if (rule63FeeAmount(mortgageCase)) {
            problems.add("MORTGA_63");
        }
        if (rule64Term(mortgageCase)) {
            problems.add("MORTGA_64");
        }
        if (rule65Priority(mortgageCase)) {
            problems.add("MORTGA_65");
        }
        if (rule66RatePercent(mortgageCase)) {
            problems.add("MORTGA_66");
        }
        if (rule67Amount(mortgageCase)) {
            problems.add("MORTGA_67");
        }
        if (rule68Attempts(mortgageCase)) {
            problems.add("MORTGA_68");
        }
        if (rule69LimitAmount(mortgageCase)) {
            problems.add("MORTGA_69");
        }
        if (rule70Score(mortgageCase)) {
            problems.add("MORTGA_70");
        }
        if (rule71FeeAmount(mortgageCase)) {
            problems.add("MORTGA_71");
        }
        if (rule72Term(mortgageCase)) {
            problems.add("MORTGA_72");
        }
        if (rule73Priority(mortgageCase)) {
            problems.add("MORTGA_73");
        }
        if (rule74RatePercent(mortgageCase)) {
            problems.add("MORTGA_74");
        }
        if (rule75Amount(mortgageCase)) {
            problems.add("MORTGA_75");
        }
        if (rule76Attempts(mortgageCase)) {
            problems.add("MORTGA_76");
        }
        if (rule77LimitAmount(mortgageCase)) {
            problems.add("MORTGA_77");
        }
        if (rule78Score(mortgageCase)) {
            problems.add("MORTGA_78");
        }
        if (rule79FeeAmount(mortgageCase)) {
            problems.add("MORTGA_79");
        }
        if (rule80Term(mortgageCase)) {
            problems.add("MORTGA_80");
        }
        if (rule81Priority(mortgageCase)) {
            problems.add("MORTGA_81");
        }
        if (rule82RatePercent(mortgageCase)) {
            problems.add("MORTGA_82");
        }
        if (rule83Amount(mortgageCase)) {
            problems.add("MORTGA_83");
        }
        if (rule84Attempts(mortgageCase)) {
            problems.add("MORTGA_84");
        }
        if (rule85LimitAmount(mortgageCase)) {
            problems.add("MORTGA_85");
        }
        if (rule86Score(mortgageCase)) {
            problems.add("MORTGA_86");
        }
        if (rule87FeeAmount(mortgageCase)) {
            problems.add("MORTGA_87");
        }
        if (rule88Term(mortgageCase)) {
            problems.add("MORTGA_88");
        }
        if (rule89Priority(mortgageCase)) {
            problems.add("MORTGA_89");
        }
        if (rule90RatePercent(mortgageCase)) {
            problems.add("MORTGA_90");
        }
        if (rule91Amount(mortgageCase)) {
            problems.add("MORTGA_91");
        }
        if (rule92Attempts(mortgageCase)) {
            problems.add("MORTGA_92");
        }
        if (rule93LimitAmount(mortgageCase)) {
            problems.add("MORTGA_93");
        }
        if (rule94Score(mortgageCase)) {
            problems.add("MORTGA_94");
        }
        if (rule95FeeAmount(mortgageCase)) {
            problems.add("MORTGA_95");
        }
        if (rule96Term(mortgageCase)) {
            problems.add("MORTGA_96");
        }
        if (rule97Priority(mortgageCase)) {
            problems.add("MORTGA_97");
        }
        if (rule98RatePercent(mortgageCase)) {
            problems.add("MORTGA_98");
        }
        return problems;
    }

    /** MORTGA_01: priority > 19. */
    boolean rule1Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 19;
    }

    /** MORTGA_02: ratePercent > 23.44. */
    boolean rule2RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("23.44")) > 0;
    }

    /** MORTGA_03: amount < 25000. */
    boolean rule3Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** MORTGA_04: attempts > 10. */
    boolean rule4Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() > 10;
    }

    /** MORTGA_05: limitAmount < 1000. */
    boolean rule5LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** MORTGA_06: score >= 29. */
    boolean rule6Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() >= 29;
    }

    /** MORTGA_07: feeAmount < 10000. */
    boolean rule7FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** MORTGA_08: term < 24. */
    boolean rule8Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() < 24;
    }

    /** MORTGA_09: priority > 3. */
    boolean rule9Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 3;
    }

    /** MORTGA_10: ratePercent > 20.58. */
    boolean rule10RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("20.58")) > 0;
    }

    /** MORTGA_11: amount < 5000. */
    boolean rule11Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** MORTGA_12: attempts < 24. */
    boolean rule12Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() < 24;
    }

    /** MORTGA_13: limitAmount < 250. */
    boolean rule13LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** MORTGA_14: score > 9. */
    boolean rule14Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 9;
    }

    /** MORTGA_15: feeAmount > 10000. */
    boolean rule15FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** MORTGA_16: term < 11. */
    boolean rule16Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() < 11;
    }

    /** MORTGA_17: priority >= 12. */
    boolean rule17Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() >= 12;
    }

    /** MORTGA_18: ratePercent > 14.26. */
    boolean rule18RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("14.26")) > 0;
    }

    /** MORTGA_19: amount > 2500. */
    boolean rule19Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** MORTGA_20: attempts >= 34. */
    boolean rule20Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 34;
    }

    /** MORTGA_21: limitAmount >= 1000. */
    boolean rule21LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** MORTGA_22: score > 31. */
    boolean rule22Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 31;
    }

    /** MORTGA_23: feeAmount >= 1000. */
    boolean rule23FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** MORTGA_24: term > 20. */
    boolean rule24Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() > 20;
    }

    /** MORTGA_25: priority < 2. */
    boolean rule25Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() < 2;
    }

    /** MORTGA_26: ratePercent >= 3.59. */
    boolean rule26RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("3.59")) >= 0;
    }

    /** MORTGA_27: amount >= 500. */
    boolean rule27Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** MORTGA_28: attempts > 35. */
    boolean rule28Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() > 35;
    }

    /** MORTGA_29: limitAmount >= 5000. */
    boolean rule29LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** MORTGA_30: score < 25. */
    boolean rule30Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() < 25;
    }

    /** MORTGA_31: feeAmount > 25000. */
    boolean rule31FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** MORTGA_32: term < 14. */
    boolean rule32Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() < 14;
    }

    /** MORTGA_33: priority >= 35. */
    boolean rule33Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() >= 35;
    }

    /** MORTGA_34: ratePercent < 7.39. */
    boolean rule34RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("7.39")) < 0;
    }

    /** MORTGA_35: amount < 10000. */
    boolean rule35Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** MORTGA_36: attempts > 22. */
    boolean rule36Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() > 22;
    }

    /** MORTGA_37: limitAmount >= 1000. */
    boolean rule37LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** MORTGA_38: score > 6. */
    boolean rule38Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 6;
    }

    /** MORTGA_39: feeAmount > 500. */
    boolean rule39FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** MORTGA_40: term < 40. */
    boolean rule40Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() < 40;
    }

    /** MORTGA_41: priority < 29. */
    boolean rule41Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() < 29;
    }

    /** MORTGA_42: ratePercent >= 17.18. */
    boolean rule42RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("17.18")) >= 0;
    }

    /** MORTGA_43: amount > 500. */
    boolean rule43Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** MORTGA_44: attempts < 34. */
    boolean rule44Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() < 34;
    }

    /** MORTGA_45: limitAmount >= 2500. */
    boolean rule45LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** MORTGA_46: score < 30. */
    boolean rule46Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() < 30;
    }

    /** MORTGA_47: feeAmount > 5000. */
    boolean rule47FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** MORTGA_48: term >= 14. */
    boolean rule48Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() >= 14;
    }

    /** MORTGA_49: priority > 40. */
    boolean rule49Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 40;
    }

    /** MORTGA_50: ratePercent > 23.53. */
    boolean rule50RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("23.53")) > 0;
    }

    /** MORTGA_51: amount >= 250. */
    boolean rule51Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** MORTGA_52: attempts < 29. */
    boolean rule52Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() < 29;
    }

    /** MORTGA_53: limitAmount >= 2500. */
    boolean rule53LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** MORTGA_54: score > 5. */
    boolean rule54Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 5;
    }

    /** MORTGA_55: feeAmount < 2500. */
    boolean rule55FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** MORTGA_56: term > 37. */
    boolean rule56Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() > 37;
    }

    /** MORTGA_57: priority < 3. */
    boolean rule57Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() < 3;
    }

    /** MORTGA_58: ratePercent < 3.99. */
    boolean rule58RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("3.99")) < 0;
    }

    /** MORTGA_59: amount >= 25000. */
    boolean rule59Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** MORTGA_60: attempts >= 31. */
    boolean rule60Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 31;
    }

    /** MORTGA_61: limitAmount < 250. */
    boolean rule61LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** MORTGA_62: score > 28. */
    boolean rule62Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 28;
    }

    /** MORTGA_63: feeAmount < 5000. */
    boolean rule63FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** MORTGA_64: term < 25. */
    boolean rule64Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() < 25;
    }

    /** MORTGA_65: priority > 37. */
    boolean rule65Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 37;
    }

    /** MORTGA_66: ratePercent >= 2.97. */
    boolean rule66RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("2.97")) >= 0;
    }

    /** MORTGA_67: amount > 2500. */
    boolean rule67Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** MORTGA_68: attempts > 20. */
    boolean rule68Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() > 20;
    }

    /** MORTGA_69: limitAmount > 1000. */
    boolean rule69LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** MORTGA_70: score >= 11. */
    boolean rule70Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() >= 11;
    }

    /** MORTGA_71: feeAmount < 10000. */
    boolean rule71FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** MORTGA_72: term >= 13. */
    boolean rule72Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() >= 13;
    }

    /** MORTGA_73: priority > 18. */
    boolean rule73Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 18;
    }

    /** MORTGA_74: ratePercent >= 18.66. */
    boolean rule74RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("18.66")) >= 0;
    }

    /** MORTGA_75: amount < 10000. */
    boolean rule75Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** MORTGA_76: attempts > 4. */
    boolean rule76Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() > 4;
    }

    /** MORTGA_77: limitAmount < 25000. */
    boolean rule77LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** MORTGA_78: score >= 18. */
    boolean rule78Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() >= 18;
    }

    /** MORTGA_79: feeAmount < 2500. */
    boolean rule79FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** MORTGA_80: term > 24. */
    boolean rule80Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() > 24;
    }

    /** MORTGA_81: priority >= 3. */
    boolean rule81Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() >= 3;
    }

    /** MORTGA_82: ratePercent < 7.12. */
    boolean rule82RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("7.12")) < 0;
    }

    /** MORTGA_83: amount >= 2500. */
    boolean rule83Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** MORTGA_84: attempts >= 36. */
    boolean rule84Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 36;
    }

    /** MORTGA_85: limitAmount > 500. */
    boolean rule85LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** MORTGA_86: score > 2. */
    boolean rule86Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() > 2;
    }

    /** MORTGA_87: feeAmount > 25000. */
    boolean rule87FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** MORTGA_88: term > 30. */
    boolean rule88Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() > 30;
    }

    /** MORTGA_89: priority >= 37. */
    boolean rule89Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() >= 37;
    }

    /** MORTGA_90: ratePercent < 14.63. */
    boolean rule90RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("14.63")) < 0;
    }

    /** MORTGA_91: amount < 5000. */
    boolean rule91Amount(MortgageCase mortgageCase) {
        return mortgageCase.getAmount() != null && mortgageCase.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** MORTGA_92: attempts >= 4. */
    boolean rule92Attempts(MortgageCase mortgageCase) {
        return mortgageCase.getAttempts() >= 4;
    }

    /** MORTGA_93: limitAmount < 2500. */
    boolean rule93LimitAmount(MortgageCase mortgageCase) {
        return mortgageCase.getLimitAmount() != null && mortgageCase.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** MORTGA_94: score >= 12. */
    boolean rule94Score(MortgageCase mortgageCase) {
        return mortgageCase.getScore() >= 12;
    }

    /** MORTGA_95: feeAmount > 2500. */
    boolean rule95FeeAmount(MortgageCase mortgageCase) {
        return mortgageCase.getFeeAmount() != null && mortgageCase.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** MORTGA_96: term >= 35. */
    boolean rule96Term(MortgageCase mortgageCase) {
        return mortgageCase.getTerm() >= 35;
    }

    /** MORTGA_97: priority > 15. */
    boolean rule97Priority(MortgageCase mortgageCase) {
        return mortgageCase.getPriority() > 15;
    }

    /** MORTGA_98: ratePercent >= 8.19. */
    boolean rule98RatePercent(MortgageCase mortgageCase) {
        return mortgageCase.getRatePercent() != null && mortgageCase.getRatePercent().compareTo(new BigDecimal("8.19")) >= 0;
    }
}

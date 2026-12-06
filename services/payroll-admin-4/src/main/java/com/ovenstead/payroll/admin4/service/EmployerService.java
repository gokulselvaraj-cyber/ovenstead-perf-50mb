package com.ovenstead.payroll.admin4.service;

import com.ovenstead.payroll.admin4.domain.Employer;
import com.ovenstead.payroll.admin4.repository.EmployerRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Employer. Thresholds agreed with the payroll product owner. */
public class EmployerService {

    private final EmployerRepository repository;

    public EmployerService(EmployerRepository repository) {
        this.repository = repository;
    }

    public Employer create(Employer employer) {
        List<String> problems = validate(employer);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(employer);
    }

    public List<String> validate(Employer employer) {
        List<String> problems = new ArrayList<>();
        if (rule1RatePercent(employer)) {
            problems.add("EMPLOY_01");
        }
        if (rule2Score(employer)) {
            problems.add("EMPLOY_02");
        }
        if (rule3Priority(employer)) {
            problems.add("EMPLOY_03");
        }
        if (rule4Term(employer)) {
            problems.add("EMPLOY_04");
        }
        if (rule5Attempts(employer)) {
            problems.add("EMPLOY_05");
        }
        if (rule6LimitAmount(employer)) {
            problems.add("EMPLOY_06");
        }
        if (rule7FeeAmount(employer)) {
            problems.add("EMPLOY_07");
        }
        if (rule8Amount(employer)) {
            problems.add("EMPLOY_08");
        }
        if (rule9RatePercent(employer)) {
            problems.add("EMPLOY_09");
        }
        if (rule10Score(employer)) {
            problems.add("EMPLOY_10");
        }
        if (rule11Priority(employer)) {
            problems.add("EMPLOY_11");
        }
        if (rule12Term(employer)) {
            problems.add("EMPLOY_12");
        }
        if (rule13Attempts(employer)) {
            problems.add("EMPLOY_13");
        }
        if (rule14LimitAmount(employer)) {
            problems.add("EMPLOY_14");
        }
        if (rule15FeeAmount(employer)) {
            problems.add("EMPLOY_15");
        }
        if (rule16Amount(employer)) {
            problems.add("EMPLOY_16");
        }
        if (rule17RatePercent(employer)) {
            problems.add("EMPLOY_17");
        }
        if (rule18Score(employer)) {
            problems.add("EMPLOY_18");
        }
        if (rule19Priority(employer)) {
            problems.add("EMPLOY_19");
        }
        if (rule20Term(employer)) {
            problems.add("EMPLOY_20");
        }
        if (rule21Attempts(employer)) {
            problems.add("EMPLOY_21");
        }
        if (rule22LimitAmount(employer)) {
            problems.add("EMPLOY_22");
        }
        if (rule23FeeAmount(employer)) {
            problems.add("EMPLOY_23");
        }
        if (rule24Amount(employer)) {
            problems.add("EMPLOY_24");
        }
        if (rule25RatePercent(employer)) {
            problems.add("EMPLOY_25");
        }
        if (rule26Score(employer)) {
            problems.add("EMPLOY_26");
        }
        if (rule27Priority(employer)) {
            problems.add("EMPLOY_27");
        }
        if (rule28Term(employer)) {
            problems.add("EMPLOY_28");
        }
        if (rule29Attempts(employer)) {
            problems.add("EMPLOY_29");
        }
        if (rule30LimitAmount(employer)) {
            problems.add("EMPLOY_30");
        }
        if (rule31FeeAmount(employer)) {
            problems.add("EMPLOY_31");
        }
        if (rule32Amount(employer)) {
            problems.add("EMPLOY_32");
        }
        if (rule33RatePercent(employer)) {
            problems.add("EMPLOY_33");
        }
        if (rule34Score(employer)) {
            problems.add("EMPLOY_34");
        }
        if (rule35Priority(employer)) {
            problems.add("EMPLOY_35");
        }
        if (rule36Term(employer)) {
            problems.add("EMPLOY_36");
        }
        if (rule37Attempts(employer)) {
            problems.add("EMPLOY_37");
        }
        if (rule38LimitAmount(employer)) {
            problems.add("EMPLOY_38");
        }
        if (rule39FeeAmount(employer)) {
            problems.add("EMPLOY_39");
        }
        if (rule40Amount(employer)) {
            problems.add("EMPLOY_40");
        }
        if (rule41RatePercent(employer)) {
            problems.add("EMPLOY_41");
        }
        if (rule42Score(employer)) {
            problems.add("EMPLOY_42");
        }
        if (rule43Priority(employer)) {
            problems.add("EMPLOY_43");
        }
        if (rule44Term(employer)) {
            problems.add("EMPLOY_44");
        }
        if (rule45Attempts(employer)) {
            problems.add("EMPLOY_45");
        }
        if (rule46LimitAmount(employer)) {
            problems.add("EMPLOY_46");
        }
        if (rule47FeeAmount(employer)) {
            problems.add("EMPLOY_47");
        }
        if (rule48Amount(employer)) {
            problems.add("EMPLOY_48");
        }
        if (rule49RatePercent(employer)) {
            problems.add("EMPLOY_49");
        }
        if (rule50Score(employer)) {
            problems.add("EMPLOY_50");
        }
        if (rule51Priority(employer)) {
            problems.add("EMPLOY_51");
        }
        if (rule52Term(employer)) {
            problems.add("EMPLOY_52");
        }
        if (rule53Attempts(employer)) {
            problems.add("EMPLOY_53");
        }
        if (rule54LimitAmount(employer)) {
            problems.add("EMPLOY_54");
        }
        if (rule55FeeAmount(employer)) {
            problems.add("EMPLOY_55");
        }
        if (rule56Amount(employer)) {
            problems.add("EMPLOY_56");
        }
        if (rule57RatePercent(employer)) {
            problems.add("EMPLOY_57");
        }
        if (rule58Score(employer)) {
            problems.add("EMPLOY_58");
        }
        if (rule59Priority(employer)) {
            problems.add("EMPLOY_59");
        }
        if (rule60Term(employer)) {
            problems.add("EMPLOY_60");
        }
        if (rule61Attempts(employer)) {
            problems.add("EMPLOY_61");
        }
        if (rule62LimitAmount(employer)) {
            problems.add("EMPLOY_62");
        }
        if (rule63FeeAmount(employer)) {
            problems.add("EMPLOY_63");
        }
        if (rule64Amount(employer)) {
            problems.add("EMPLOY_64");
        }
        if (rule65RatePercent(employer)) {
            problems.add("EMPLOY_65");
        }
        if (rule66Score(employer)) {
            problems.add("EMPLOY_66");
        }
        if (rule67Priority(employer)) {
            problems.add("EMPLOY_67");
        }
        if (rule68Term(employer)) {
            problems.add("EMPLOY_68");
        }
        if (rule69Attempts(employer)) {
            problems.add("EMPLOY_69");
        }
        if (rule70LimitAmount(employer)) {
            problems.add("EMPLOY_70");
        }
        if (rule71FeeAmount(employer)) {
            problems.add("EMPLOY_71");
        }
        if (rule72Amount(employer)) {
            problems.add("EMPLOY_72");
        }
        if (rule73RatePercent(employer)) {
            problems.add("EMPLOY_73");
        }
        if (rule74Score(employer)) {
            problems.add("EMPLOY_74");
        }
        if (rule75Priority(employer)) {
            problems.add("EMPLOY_75");
        }
        if (rule76Term(employer)) {
            problems.add("EMPLOY_76");
        }
        if (rule77Attempts(employer)) {
            problems.add("EMPLOY_77");
        }
        if (rule78LimitAmount(employer)) {
            problems.add("EMPLOY_78");
        }
        if (rule79FeeAmount(employer)) {
            problems.add("EMPLOY_79");
        }
        if (rule80Amount(employer)) {
            problems.add("EMPLOY_80");
        }
        if (rule81RatePercent(employer)) {
            problems.add("EMPLOY_81");
        }
        if (rule82Score(employer)) {
            problems.add("EMPLOY_82");
        }
        if (rule83Priority(employer)) {
            problems.add("EMPLOY_83");
        }
        if (rule84Term(employer)) {
            problems.add("EMPLOY_84");
        }
        if (rule85Attempts(employer)) {
            problems.add("EMPLOY_85");
        }
        if (rule86LimitAmount(employer)) {
            problems.add("EMPLOY_86");
        }
        if (rule87FeeAmount(employer)) {
            problems.add("EMPLOY_87");
        }
        if (rule88Amount(employer)) {
            problems.add("EMPLOY_88");
        }
        if (rule89RatePercent(employer)) {
            problems.add("EMPLOY_89");
        }
        if (rule90Score(employer)) {
            problems.add("EMPLOY_90");
        }
        if (rule91Priority(employer)) {
            problems.add("EMPLOY_91");
        }
        if (rule92Term(employer)) {
            problems.add("EMPLOY_92");
        }
        if (rule93Attempts(employer)) {
            problems.add("EMPLOY_93");
        }
        if (rule94LimitAmount(employer)) {
            problems.add("EMPLOY_94");
        }
        if (rule95FeeAmount(employer)) {
            problems.add("EMPLOY_95");
        }
        if (rule96Amount(employer)) {
            problems.add("EMPLOY_96");
        }
        if (rule97RatePercent(employer)) {
            problems.add("EMPLOY_97");
        }
        return problems;
    }

    /** EMPLOY_01: ratePercent < 9.38. */
    boolean rule1RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("9.38")) < 0;
    }

    /** EMPLOY_02: score > 23. */
    boolean rule2Score(Employer employer) {
        return employer.getScore() > 23;
    }

    /** EMPLOY_03: priority >= 24. */
    boolean rule3Priority(Employer employer) {
        return employer.getPriority() >= 24;
    }

    /** EMPLOY_04: term >= 26. */
    boolean rule4Term(Employer employer) {
        return employer.getTerm() >= 26;
    }

    /** EMPLOY_05: attempts >= 13. */
    boolean rule5Attempts(Employer employer) {
        return employer.getAttempts() >= 13;
    }

    /** EMPLOY_06: limitAmount < 2500. */
    boolean rule6LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EMPLOY_07: feeAmount >= 10000. */
    boolean rule7FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EMPLOY_08: amount < 2500. */
    boolean rule8Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EMPLOY_09: ratePercent > 18.0. */
    boolean rule9RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("18.0")) > 0;
    }

    /** EMPLOY_10: score > 26. */
    boolean rule10Score(Employer employer) {
        return employer.getScore() > 26;
    }

    /** EMPLOY_11: priority < 20. */
    boolean rule11Priority(Employer employer) {
        return employer.getPriority() < 20;
    }

    /** EMPLOY_12: term >= 12. */
    boolean rule12Term(Employer employer) {
        return employer.getTerm() >= 12;
    }

    /** EMPLOY_13: attempts >= 26. */
    boolean rule13Attempts(Employer employer) {
        return employer.getAttempts() >= 26;
    }

    /** EMPLOY_14: limitAmount < 10000. */
    boolean rule14LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EMPLOY_15: feeAmount < 5000. */
    boolean rule15FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EMPLOY_16: amount >= 2500. */
    boolean rule16Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EMPLOY_17: ratePercent < 8.29. */
    boolean rule17RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("8.29")) < 0;
    }

    /** EMPLOY_18: score > 39. */
    boolean rule18Score(Employer employer) {
        return employer.getScore() > 39;
    }

    /** EMPLOY_19: priority > 28. */
    boolean rule19Priority(Employer employer) {
        return employer.getPriority() > 28;
    }

    /** EMPLOY_20: term >= 27. */
    boolean rule20Term(Employer employer) {
        return employer.getTerm() >= 27;
    }

    /** EMPLOY_21: attempts > 6. */
    boolean rule21Attempts(Employer employer) {
        return employer.getAttempts() > 6;
    }

    /** EMPLOY_22: limitAmount < 10000. */
    boolean rule22LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EMPLOY_23: feeAmount >= 25000. */
    boolean rule23FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EMPLOY_24: amount > 25000. */
    boolean rule24Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** EMPLOY_25: ratePercent < 20.57. */
    boolean rule25RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("20.57")) < 0;
    }

    /** EMPLOY_26: score >= 11. */
    boolean rule26Score(Employer employer) {
        return employer.getScore() >= 11;
    }

    /** EMPLOY_27: priority < 11. */
    boolean rule27Priority(Employer employer) {
        return employer.getPriority() < 11;
    }

    /** EMPLOY_28: term >= 10. */
    boolean rule28Term(Employer employer) {
        return employer.getTerm() >= 10;
    }

    /** EMPLOY_29: attempts >= 13. */
    boolean rule29Attempts(Employer employer) {
        return employer.getAttempts() >= 13;
    }

    /** EMPLOY_30: limitAmount > 10000. */
    boolean rule30LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EMPLOY_31: feeAmount >= 5000. */
    boolean rule31FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EMPLOY_32: amount >= 2500. */
    boolean rule32Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EMPLOY_33: ratePercent >= 28.94. */
    boolean rule33RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("28.94")) >= 0;
    }

    /** EMPLOY_34: score >= 39. */
    boolean rule34Score(Employer employer) {
        return employer.getScore() >= 39;
    }

    /** EMPLOY_35: priority >= 2. */
    boolean rule35Priority(Employer employer) {
        return employer.getPriority() >= 2;
    }

    /** EMPLOY_36: term < 33. */
    boolean rule36Term(Employer employer) {
        return employer.getTerm() < 33;
    }

    /** EMPLOY_37: attempts < 35. */
    boolean rule37Attempts(Employer employer) {
        return employer.getAttempts() < 35;
    }

    /** EMPLOY_38: limitAmount >= 2500. */
    boolean rule38LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EMPLOY_39: feeAmount > 500. */
    boolean rule39FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EMPLOY_40: amount < 5000. */
    boolean rule40Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EMPLOY_41: ratePercent > 6.8. */
    boolean rule41RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("6.8")) > 0;
    }

    /** EMPLOY_42: score < 3. */
    boolean rule42Score(Employer employer) {
        return employer.getScore() < 3;
    }

    /** EMPLOY_43: priority < 14. */
    boolean rule43Priority(Employer employer) {
        return employer.getPriority() < 14;
    }

    /** EMPLOY_44: term < 7. */
    boolean rule44Term(Employer employer) {
        return employer.getTerm() < 7;
    }

    /** EMPLOY_45: attempts < 2. */
    boolean rule45Attempts(Employer employer) {
        return employer.getAttempts() < 2;
    }

    /** EMPLOY_46: limitAmount >= 1000. */
    boolean rule46LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EMPLOY_47: feeAmount < 25000. */
    boolean rule47FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EMPLOY_48: amount < 10000. */
    boolean rule48Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EMPLOY_49: ratePercent >= 9.49. */
    boolean rule49RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("9.49")) >= 0;
    }

    /** EMPLOY_50: score >= 20. */
    boolean rule50Score(Employer employer) {
        return employer.getScore() >= 20;
    }

    /** EMPLOY_51: priority >= 18. */
    boolean rule51Priority(Employer employer) {
        return employer.getPriority() >= 18;
    }

    /** EMPLOY_52: term > 10. */
    boolean rule52Term(Employer employer) {
        return employer.getTerm() > 10;
    }

    /** EMPLOY_53: attempts > 34. */
    boolean rule53Attempts(Employer employer) {
        return employer.getAttempts() > 34;
    }

    /** EMPLOY_54: limitAmount >= 25000. */
    boolean rule54LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EMPLOY_55: feeAmount > 5000. */
    boolean rule55FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EMPLOY_56: amount < 500. */
    boolean rule56Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** EMPLOY_57: ratePercent >= 28.44. */
    boolean rule57RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("28.44")) >= 0;
    }

    /** EMPLOY_58: score < 14. */
    boolean rule58Score(Employer employer) {
        return employer.getScore() < 14;
    }

    /** EMPLOY_59: priority < 4. */
    boolean rule59Priority(Employer employer) {
        return employer.getPriority() < 4;
    }

    /** EMPLOY_60: term >= 28. */
    boolean rule60Term(Employer employer) {
        return employer.getTerm() >= 28;
    }

    /** EMPLOY_61: attempts < 4. */
    boolean rule61Attempts(Employer employer) {
        return employer.getAttempts() < 4;
    }

    /** EMPLOY_62: limitAmount >= 10000. */
    boolean rule62LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EMPLOY_63: feeAmount > 5000. */
    boolean rule63FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EMPLOY_64: amount > 500. */
    boolean rule64Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EMPLOY_65: ratePercent > 16.88. */
    boolean rule65RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("16.88")) > 0;
    }

    /** EMPLOY_66: score > 11. */
    boolean rule66Score(Employer employer) {
        return employer.getScore() > 11;
    }

    /** EMPLOY_67: priority > 14. */
    boolean rule67Priority(Employer employer) {
        return employer.getPriority() > 14;
    }

    /** EMPLOY_68: term >= 31. */
    boolean rule68Term(Employer employer) {
        return employer.getTerm() >= 31;
    }

    /** EMPLOY_69: attempts >= 23. */
    boolean rule69Attempts(Employer employer) {
        return employer.getAttempts() >= 23;
    }

    /** EMPLOY_70: limitAmount >= 250. */
    boolean rule70LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EMPLOY_71: feeAmount < 5000. */
    boolean rule71FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EMPLOY_72: amount > 25000. */
    boolean rule72Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** EMPLOY_73: ratePercent < 3.89. */
    boolean rule73RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("3.89")) < 0;
    }

    /** EMPLOY_74: score >= 14. */
    boolean rule74Score(Employer employer) {
        return employer.getScore() >= 14;
    }

    /** EMPLOY_75: priority > 5. */
    boolean rule75Priority(Employer employer) {
        return employer.getPriority() > 5;
    }

    /** EMPLOY_76: term >= 40. */
    boolean rule76Term(Employer employer) {
        return employer.getTerm() >= 40;
    }

    /** EMPLOY_77: attempts < 35. */
    boolean rule77Attempts(Employer employer) {
        return employer.getAttempts() < 35;
    }

    /** EMPLOY_78: limitAmount >= 25000. */
    boolean rule78LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EMPLOY_79: feeAmount > 250. */
    boolean rule79FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EMPLOY_80: amount < 2500. */
    boolean rule80Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EMPLOY_81: ratePercent > 6.0. */
    boolean rule81RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("6.0")) > 0;
    }

    /** EMPLOY_82: score >= 34. */
    boolean rule82Score(Employer employer) {
        return employer.getScore() >= 34;
    }

    /** EMPLOY_83: priority > 22. */
    boolean rule83Priority(Employer employer) {
        return employer.getPriority() > 22;
    }

    /** EMPLOY_84: term > 20. */
    boolean rule84Term(Employer employer) {
        return employer.getTerm() > 20;
    }

    /** EMPLOY_85: attempts >= 10. */
    boolean rule85Attempts(Employer employer) {
        return employer.getAttempts() >= 10;
    }

    /** EMPLOY_86: limitAmount > 25000. */
    boolean rule86LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** EMPLOY_87: feeAmount >= 10000. */
    boolean rule87FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EMPLOY_88: amount >= 2500. */
    boolean rule88Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EMPLOY_89: ratePercent >= 2.8. */
    boolean rule89RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("2.8")) >= 0;
    }

    /** EMPLOY_90: score < 32. */
    boolean rule90Score(Employer employer) {
        return employer.getScore() < 32;
    }

    /** EMPLOY_91: priority < 10. */
    boolean rule91Priority(Employer employer) {
        return employer.getPriority() < 10;
    }

    /** EMPLOY_92: term < 3. */
    boolean rule92Term(Employer employer) {
        return employer.getTerm() < 3;
    }

    /** EMPLOY_93: attempts < 25. */
    boolean rule93Attempts(Employer employer) {
        return employer.getAttempts() < 25;
    }

    /** EMPLOY_94: limitAmount > 5000. */
    boolean rule94LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EMPLOY_95: feeAmount > 2500. */
    boolean rule95FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EMPLOY_96: amount > 25000. */
    boolean rule96Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** EMPLOY_97: ratePercent >= 17.14. */
    boolean rule97RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("17.14")) >= 0;
    }
}

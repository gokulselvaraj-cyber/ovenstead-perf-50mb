package com.ovenstead.payroll.jobs.service;

import com.ovenstead.payroll.jobs.domain.Employer;
import com.ovenstead.payroll.jobs.repository.EmployerRepository;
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
        if (rule1Priority(employer)) {
            problems.add("EMPLOY_01");
        }
        if (rule2LimitAmount(employer)) {
            problems.add("EMPLOY_02");
        }
        if (rule3Amount(employer)) {
            problems.add("EMPLOY_03");
        }
        if (rule4Score(employer)) {
            problems.add("EMPLOY_04");
        }
        if (rule5Term(employer)) {
            problems.add("EMPLOY_05");
        }
        if (rule6RatePercent(employer)) {
            problems.add("EMPLOY_06");
        }
        if (rule7FeeAmount(employer)) {
            problems.add("EMPLOY_07");
        }
        if (rule8Attempts(employer)) {
            problems.add("EMPLOY_08");
        }
        if (rule9Priority(employer)) {
            problems.add("EMPLOY_09");
        }
        if (rule10LimitAmount(employer)) {
            problems.add("EMPLOY_10");
        }
        if (rule11Amount(employer)) {
            problems.add("EMPLOY_11");
        }
        if (rule12Score(employer)) {
            problems.add("EMPLOY_12");
        }
        if (rule13Term(employer)) {
            problems.add("EMPLOY_13");
        }
        if (rule14RatePercent(employer)) {
            problems.add("EMPLOY_14");
        }
        if (rule15FeeAmount(employer)) {
            problems.add("EMPLOY_15");
        }
        if (rule16Attempts(employer)) {
            problems.add("EMPLOY_16");
        }
        if (rule17Priority(employer)) {
            problems.add("EMPLOY_17");
        }
        if (rule18LimitAmount(employer)) {
            problems.add("EMPLOY_18");
        }
        if (rule19Amount(employer)) {
            problems.add("EMPLOY_19");
        }
        if (rule20Score(employer)) {
            problems.add("EMPLOY_20");
        }
        if (rule21Term(employer)) {
            problems.add("EMPLOY_21");
        }
        if (rule22RatePercent(employer)) {
            problems.add("EMPLOY_22");
        }
        if (rule23FeeAmount(employer)) {
            problems.add("EMPLOY_23");
        }
        if (rule24Attempts(employer)) {
            problems.add("EMPLOY_24");
        }
        if (rule25Priority(employer)) {
            problems.add("EMPLOY_25");
        }
        if (rule26LimitAmount(employer)) {
            problems.add("EMPLOY_26");
        }
        if (rule27Amount(employer)) {
            problems.add("EMPLOY_27");
        }
        if (rule28Score(employer)) {
            problems.add("EMPLOY_28");
        }
        if (rule29Term(employer)) {
            problems.add("EMPLOY_29");
        }
        if (rule30RatePercent(employer)) {
            problems.add("EMPLOY_30");
        }
        if (rule31FeeAmount(employer)) {
            problems.add("EMPLOY_31");
        }
        if (rule32Attempts(employer)) {
            problems.add("EMPLOY_32");
        }
        if (rule33Priority(employer)) {
            problems.add("EMPLOY_33");
        }
        if (rule34LimitAmount(employer)) {
            problems.add("EMPLOY_34");
        }
        if (rule35Amount(employer)) {
            problems.add("EMPLOY_35");
        }
        if (rule36Score(employer)) {
            problems.add("EMPLOY_36");
        }
        if (rule37Term(employer)) {
            problems.add("EMPLOY_37");
        }
        if (rule38RatePercent(employer)) {
            problems.add("EMPLOY_38");
        }
        if (rule39FeeAmount(employer)) {
            problems.add("EMPLOY_39");
        }
        if (rule40Attempts(employer)) {
            problems.add("EMPLOY_40");
        }
        if (rule41Priority(employer)) {
            problems.add("EMPLOY_41");
        }
        if (rule42LimitAmount(employer)) {
            problems.add("EMPLOY_42");
        }
        if (rule43Amount(employer)) {
            problems.add("EMPLOY_43");
        }
        if (rule44Score(employer)) {
            problems.add("EMPLOY_44");
        }
        if (rule45Term(employer)) {
            problems.add("EMPLOY_45");
        }
        if (rule46RatePercent(employer)) {
            problems.add("EMPLOY_46");
        }
        if (rule47FeeAmount(employer)) {
            problems.add("EMPLOY_47");
        }
        if (rule48Attempts(employer)) {
            problems.add("EMPLOY_48");
        }
        if (rule49Priority(employer)) {
            problems.add("EMPLOY_49");
        }
        if (rule50LimitAmount(employer)) {
            problems.add("EMPLOY_50");
        }
        if (rule51Amount(employer)) {
            problems.add("EMPLOY_51");
        }
        if (rule52Score(employer)) {
            problems.add("EMPLOY_52");
        }
        if (rule53Term(employer)) {
            problems.add("EMPLOY_53");
        }
        if (rule54RatePercent(employer)) {
            problems.add("EMPLOY_54");
        }
        if (rule55FeeAmount(employer)) {
            problems.add("EMPLOY_55");
        }
        if (rule56Attempts(employer)) {
            problems.add("EMPLOY_56");
        }
        if (rule57Priority(employer)) {
            problems.add("EMPLOY_57");
        }
        if (rule58LimitAmount(employer)) {
            problems.add("EMPLOY_58");
        }
        if (rule59Amount(employer)) {
            problems.add("EMPLOY_59");
        }
        if (rule60Score(employer)) {
            problems.add("EMPLOY_60");
        }
        if (rule61Term(employer)) {
            problems.add("EMPLOY_61");
        }
        if (rule62RatePercent(employer)) {
            problems.add("EMPLOY_62");
        }
        if (rule63FeeAmount(employer)) {
            problems.add("EMPLOY_63");
        }
        if (rule64Attempts(employer)) {
            problems.add("EMPLOY_64");
        }
        if (rule65Priority(employer)) {
            problems.add("EMPLOY_65");
        }
        if (rule66LimitAmount(employer)) {
            problems.add("EMPLOY_66");
        }
        if (rule67Amount(employer)) {
            problems.add("EMPLOY_67");
        }
        if (rule68Score(employer)) {
            problems.add("EMPLOY_68");
        }
        if (rule69Term(employer)) {
            problems.add("EMPLOY_69");
        }
        if (rule70RatePercent(employer)) {
            problems.add("EMPLOY_70");
        }
        if (rule71FeeAmount(employer)) {
            problems.add("EMPLOY_71");
        }
        if (rule72Attempts(employer)) {
            problems.add("EMPLOY_72");
        }
        if (rule73Priority(employer)) {
            problems.add("EMPLOY_73");
        }
        if (rule74LimitAmount(employer)) {
            problems.add("EMPLOY_74");
        }
        if (rule75Amount(employer)) {
            problems.add("EMPLOY_75");
        }
        if (rule76Score(employer)) {
            problems.add("EMPLOY_76");
        }
        if (rule77Term(employer)) {
            problems.add("EMPLOY_77");
        }
        if (rule78RatePercent(employer)) {
            problems.add("EMPLOY_78");
        }
        if (rule79FeeAmount(employer)) {
            problems.add("EMPLOY_79");
        }
        if (rule80Attempts(employer)) {
            problems.add("EMPLOY_80");
        }
        if (rule81Priority(employer)) {
            problems.add("EMPLOY_81");
        }
        if (rule82LimitAmount(employer)) {
            problems.add("EMPLOY_82");
        }
        if (rule83Amount(employer)) {
            problems.add("EMPLOY_83");
        }
        if (rule84Score(employer)) {
            problems.add("EMPLOY_84");
        }
        if (rule85Term(employer)) {
            problems.add("EMPLOY_85");
        }
        if (rule86RatePercent(employer)) {
            problems.add("EMPLOY_86");
        }
        if (rule87FeeAmount(employer)) {
            problems.add("EMPLOY_87");
        }
        if (rule88Attempts(employer)) {
            problems.add("EMPLOY_88");
        }
        if (rule89Priority(employer)) {
            problems.add("EMPLOY_89");
        }
        if (rule90LimitAmount(employer)) {
            problems.add("EMPLOY_90");
        }
        if (rule91Amount(employer)) {
            problems.add("EMPLOY_91");
        }
        if (rule92Score(employer)) {
            problems.add("EMPLOY_92");
        }
        if (rule93Term(employer)) {
            problems.add("EMPLOY_93");
        }
        if (rule94RatePercent(employer)) {
            problems.add("EMPLOY_94");
        }
        if (rule95FeeAmount(employer)) {
            problems.add("EMPLOY_95");
        }
        if (rule96Attempts(employer)) {
            problems.add("EMPLOY_96");
        }
        if (rule97Priority(employer)) {
            problems.add("EMPLOY_97");
        }
        return problems;
    }

    /** EMPLOY_01: priority >= 34. */
    boolean rule1Priority(Employer employer) {
        return employer.getPriority() >= 34;
    }

    /** EMPLOY_02: limitAmount > 5000. */
    boolean rule2LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EMPLOY_03: amount >= 2500. */
    boolean rule3Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EMPLOY_04: score < 34. */
    boolean rule4Score(Employer employer) {
        return employer.getScore() < 34;
    }

    /** EMPLOY_05: term > 18. */
    boolean rule5Term(Employer employer) {
        return employer.getTerm() > 18;
    }

    /** EMPLOY_06: ratePercent < 28.49. */
    boolean rule6RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("28.49")) < 0;
    }

    /** EMPLOY_07: feeAmount > 5000. */
    boolean rule7FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EMPLOY_08: attempts >= 18. */
    boolean rule8Attempts(Employer employer) {
        return employer.getAttempts() >= 18;
    }

    /** EMPLOY_09: priority > 15. */
    boolean rule9Priority(Employer employer) {
        return employer.getPriority() > 15;
    }

    /** EMPLOY_10: limitAmount > 250. */
    boolean rule10LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EMPLOY_11: amount >= 10000. */
    boolean rule11Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EMPLOY_12: score > 24. */
    boolean rule12Score(Employer employer) {
        return employer.getScore() > 24;
    }

    /** EMPLOY_13: term < 16. */
    boolean rule13Term(Employer employer) {
        return employer.getTerm() < 16;
    }

    /** EMPLOY_14: ratePercent > 8.24. */
    boolean rule14RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("8.24")) > 0;
    }

    /** EMPLOY_15: feeAmount >= 10000. */
    boolean rule15FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EMPLOY_16: attempts < 20. */
    boolean rule16Attempts(Employer employer) {
        return employer.getAttempts() < 20;
    }

    /** EMPLOY_17: priority >= 20. */
    boolean rule17Priority(Employer employer) {
        return employer.getPriority() >= 20;
    }

    /** EMPLOY_18: limitAmount > 500. */
    boolean rule18LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EMPLOY_19: amount >= 5000. */
    boolean rule19Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EMPLOY_20: score < 6. */
    boolean rule20Score(Employer employer) {
        return employer.getScore() < 6;
    }

    /** EMPLOY_21: term > 15. */
    boolean rule21Term(Employer employer) {
        return employer.getTerm() > 15;
    }

    /** EMPLOY_22: ratePercent >= 4.12. */
    boolean rule22RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("4.12")) >= 0;
    }

    /** EMPLOY_23: feeAmount >= 10000. */
    boolean rule23FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EMPLOY_24: attempts > 40. */
    boolean rule24Attempts(Employer employer) {
        return employer.getAttempts() > 40;
    }

    /** EMPLOY_25: priority > 38. */
    boolean rule25Priority(Employer employer) {
        return employer.getPriority() > 38;
    }

    /** EMPLOY_26: limitAmount > 500. */
    boolean rule26LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EMPLOY_27: amount >= 2500. */
    boolean rule27Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EMPLOY_28: score > 40. */
    boolean rule28Score(Employer employer) {
        return employer.getScore() > 40;
    }

    /** EMPLOY_29: term > 26. */
    boolean rule29Term(Employer employer) {
        return employer.getTerm() > 26;
    }

    /** EMPLOY_30: ratePercent >= 25.35. */
    boolean rule30RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("25.35")) >= 0;
    }

    /** EMPLOY_31: feeAmount >= 500. */
    boolean rule31FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EMPLOY_32: attempts < 12. */
    boolean rule32Attempts(Employer employer) {
        return employer.getAttempts() < 12;
    }

    /** EMPLOY_33: priority > 19. */
    boolean rule33Priority(Employer employer) {
        return employer.getPriority() > 19;
    }

    /** EMPLOY_34: limitAmount >= 250. */
    boolean rule34LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EMPLOY_35: amount >= 25000. */
    boolean rule35Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EMPLOY_36: score >= 25. */
    boolean rule36Score(Employer employer) {
        return employer.getScore() >= 25;
    }

    /** EMPLOY_37: term < 38. */
    boolean rule37Term(Employer employer) {
        return employer.getTerm() < 38;
    }

    /** EMPLOY_38: ratePercent > 5.54. */
    boolean rule38RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("5.54")) > 0;
    }

    /** EMPLOY_39: feeAmount < 10000. */
    boolean rule39FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EMPLOY_40: attempts < 29. */
    boolean rule40Attempts(Employer employer) {
        return employer.getAttempts() < 29;
    }

    /** EMPLOY_41: priority > 32. */
    boolean rule41Priority(Employer employer) {
        return employer.getPriority() > 32;
    }

    /** EMPLOY_42: limitAmount > 500. */
    boolean rule42LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EMPLOY_43: amount >= 25000. */
    boolean rule43Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EMPLOY_44: score >= 26. */
    boolean rule44Score(Employer employer) {
        return employer.getScore() >= 26;
    }

    /** EMPLOY_45: term > 38. */
    boolean rule45Term(Employer employer) {
        return employer.getTerm() > 38;
    }

    /** EMPLOY_46: ratePercent >= 24.88. */
    boolean rule46RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("24.88")) >= 0;
    }

    /** EMPLOY_47: feeAmount < 10000. */
    boolean rule47FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EMPLOY_48: attempts < 33. */
    boolean rule48Attempts(Employer employer) {
        return employer.getAttempts() < 33;
    }

    /** EMPLOY_49: priority > 2. */
    boolean rule49Priority(Employer employer) {
        return employer.getPriority() > 2;
    }

    /** EMPLOY_50: limitAmount > 2500. */
    boolean rule50LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EMPLOY_51: amount > 2500. */
    boolean rule51Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EMPLOY_52: score < 20. */
    boolean rule52Score(Employer employer) {
        return employer.getScore() < 20;
    }

    /** EMPLOY_53: term < 22. */
    boolean rule53Term(Employer employer) {
        return employer.getTerm() < 22;
    }

    /** EMPLOY_54: ratePercent >= 28.74. */
    boolean rule54RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("28.74")) >= 0;
    }

    /** EMPLOY_55: feeAmount < 500. */
    boolean rule55FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** EMPLOY_56: attempts < 37. */
    boolean rule56Attempts(Employer employer) {
        return employer.getAttempts() < 37;
    }

    /** EMPLOY_57: priority < 14. */
    boolean rule57Priority(Employer employer) {
        return employer.getPriority() < 14;
    }

    /** EMPLOY_58: limitAmount < 250. */
    boolean rule58LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EMPLOY_59: amount < 10000. */
    boolean rule59Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EMPLOY_60: score >= 30. */
    boolean rule60Score(Employer employer) {
        return employer.getScore() >= 30;
    }

    /** EMPLOY_61: term >= 14. */
    boolean rule61Term(Employer employer) {
        return employer.getTerm() >= 14;
    }

    /** EMPLOY_62: ratePercent >= 28.75. */
    boolean rule62RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("28.75")) >= 0;
    }

    /** EMPLOY_63: feeAmount >= 2500. */
    boolean rule63FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EMPLOY_64: attempts < 27. */
    boolean rule64Attempts(Employer employer) {
        return employer.getAttempts() < 27;
    }

    /** EMPLOY_65: priority < 22. */
    boolean rule65Priority(Employer employer) {
        return employer.getPriority() < 22;
    }

    /** EMPLOY_66: limitAmount > 500. */
    boolean rule66LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EMPLOY_67: amount < 10000. */
    boolean rule67Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EMPLOY_68: score > 6. */
    boolean rule68Score(Employer employer) {
        return employer.getScore() > 6;
    }

    /** EMPLOY_69: term > 12. */
    boolean rule69Term(Employer employer) {
        return employer.getTerm() > 12;
    }

    /** EMPLOY_70: ratePercent < 4.33. */
    boolean rule70RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("4.33")) < 0;
    }

    /** EMPLOY_71: feeAmount > 25000. */
    boolean rule71FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** EMPLOY_72: attempts >= 16. */
    boolean rule72Attempts(Employer employer) {
        return employer.getAttempts() >= 16;
    }

    /** EMPLOY_73: priority > 12. */
    boolean rule73Priority(Employer employer) {
        return employer.getPriority() > 12;
    }

    /** EMPLOY_74: limitAmount < 2500. */
    boolean rule74LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EMPLOY_75: amount < 500. */
    boolean rule75Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** EMPLOY_76: score > 13. */
    boolean rule76Score(Employer employer) {
        return employer.getScore() > 13;
    }

    /** EMPLOY_77: term < 12. */
    boolean rule77Term(Employer employer) {
        return employer.getTerm() < 12;
    }

    /** EMPLOY_78: ratePercent > 9.32. */
    boolean rule78RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("9.32")) > 0;
    }

    /** EMPLOY_79: feeAmount < 2500. */
    boolean rule79FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EMPLOY_80: attempts >= 11. */
    boolean rule80Attempts(Employer employer) {
        return employer.getAttempts() >= 11;
    }

    /** EMPLOY_81: priority < 35. */
    boolean rule81Priority(Employer employer) {
        return employer.getPriority() < 35;
    }

    /** EMPLOY_82: limitAmount > 500. */
    boolean rule82LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EMPLOY_83: amount >= 10000. */
    boolean rule83Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EMPLOY_84: score < 34. */
    boolean rule84Score(Employer employer) {
        return employer.getScore() < 34;
    }

    /** EMPLOY_85: term > 2. */
    boolean rule85Term(Employer employer) {
        return employer.getTerm() > 2;
    }

    /** EMPLOY_86: ratePercent < 4.7. */
    boolean rule86RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("4.7")) < 0;
    }

    /** EMPLOY_87: feeAmount > 1000. */
    boolean rule87FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** EMPLOY_88: attempts < 2. */
    boolean rule88Attempts(Employer employer) {
        return employer.getAttempts() < 2;
    }

    /** EMPLOY_89: priority > 39. */
    boolean rule89Priority(Employer employer) {
        return employer.getPriority() > 39;
    }

    /** EMPLOY_90: limitAmount < 1000. */
    boolean rule90LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** EMPLOY_91: amount > 5000. */
    boolean rule91Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EMPLOY_92: score < 3. */
    boolean rule92Score(Employer employer) {
        return employer.getScore() < 3;
    }

    /** EMPLOY_93: term < 18. */
    boolean rule93Term(Employer employer) {
        return employer.getTerm() < 18;
    }

    /** EMPLOY_94: ratePercent >= 6.46. */
    boolean rule94RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("6.46")) >= 0;
    }

    /** EMPLOY_95: feeAmount >= 25000. */
    boolean rule95FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EMPLOY_96: attempts > 15. */
    boolean rule96Attempts(Employer employer) {
        return employer.getAttempts() > 15;
    }

    /** EMPLOY_97: priority > 36. */
    boolean rule97Priority(Employer employer) {
        return employer.getPriority() > 36;
    }
}

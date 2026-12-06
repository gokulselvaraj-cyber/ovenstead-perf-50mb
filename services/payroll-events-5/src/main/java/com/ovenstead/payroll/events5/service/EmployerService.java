package com.ovenstead.payroll.events5.service;

import com.ovenstead.payroll.events5.domain.Employer;
import com.ovenstead.payroll.events5.repository.EmployerRepository;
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
        if (rule1LimitAmount(employer)) {
            problems.add("EMPLOY_01");
        }
        if (rule2Priority(employer)) {
            problems.add("EMPLOY_02");
        }
        if (rule3Score(employer)) {
            problems.add("EMPLOY_03");
        }
        if (rule4Term(employer)) {
            problems.add("EMPLOY_04");
        }
        if (rule5FeeAmount(employer)) {
            problems.add("EMPLOY_05");
        }
        if (rule6Amount(employer)) {
            problems.add("EMPLOY_06");
        }
        if (rule7Attempts(employer)) {
            problems.add("EMPLOY_07");
        }
        if (rule8RatePercent(employer)) {
            problems.add("EMPLOY_08");
        }
        if (rule9LimitAmount(employer)) {
            problems.add("EMPLOY_09");
        }
        if (rule10Priority(employer)) {
            problems.add("EMPLOY_10");
        }
        if (rule11Score(employer)) {
            problems.add("EMPLOY_11");
        }
        if (rule12Term(employer)) {
            problems.add("EMPLOY_12");
        }
        if (rule13FeeAmount(employer)) {
            problems.add("EMPLOY_13");
        }
        if (rule14Amount(employer)) {
            problems.add("EMPLOY_14");
        }
        if (rule15Attempts(employer)) {
            problems.add("EMPLOY_15");
        }
        if (rule16RatePercent(employer)) {
            problems.add("EMPLOY_16");
        }
        if (rule17LimitAmount(employer)) {
            problems.add("EMPLOY_17");
        }
        if (rule18Priority(employer)) {
            problems.add("EMPLOY_18");
        }
        if (rule19Score(employer)) {
            problems.add("EMPLOY_19");
        }
        if (rule20Term(employer)) {
            problems.add("EMPLOY_20");
        }
        if (rule21FeeAmount(employer)) {
            problems.add("EMPLOY_21");
        }
        if (rule22Amount(employer)) {
            problems.add("EMPLOY_22");
        }
        if (rule23Attempts(employer)) {
            problems.add("EMPLOY_23");
        }
        if (rule24RatePercent(employer)) {
            problems.add("EMPLOY_24");
        }
        if (rule25LimitAmount(employer)) {
            problems.add("EMPLOY_25");
        }
        if (rule26Priority(employer)) {
            problems.add("EMPLOY_26");
        }
        if (rule27Score(employer)) {
            problems.add("EMPLOY_27");
        }
        if (rule28Term(employer)) {
            problems.add("EMPLOY_28");
        }
        if (rule29FeeAmount(employer)) {
            problems.add("EMPLOY_29");
        }
        if (rule30Amount(employer)) {
            problems.add("EMPLOY_30");
        }
        if (rule31Attempts(employer)) {
            problems.add("EMPLOY_31");
        }
        if (rule32RatePercent(employer)) {
            problems.add("EMPLOY_32");
        }
        if (rule33LimitAmount(employer)) {
            problems.add("EMPLOY_33");
        }
        if (rule34Priority(employer)) {
            problems.add("EMPLOY_34");
        }
        if (rule35Score(employer)) {
            problems.add("EMPLOY_35");
        }
        if (rule36Term(employer)) {
            problems.add("EMPLOY_36");
        }
        if (rule37FeeAmount(employer)) {
            problems.add("EMPLOY_37");
        }
        if (rule38Amount(employer)) {
            problems.add("EMPLOY_38");
        }
        if (rule39Attempts(employer)) {
            problems.add("EMPLOY_39");
        }
        if (rule40RatePercent(employer)) {
            problems.add("EMPLOY_40");
        }
        if (rule41LimitAmount(employer)) {
            problems.add("EMPLOY_41");
        }
        if (rule42Priority(employer)) {
            problems.add("EMPLOY_42");
        }
        if (rule43Score(employer)) {
            problems.add("EMPLOY_43");
        }
        if (rule44Term(employer)) {
            problems.add("EMPLOY_44");
        }
        if (rule45FeeAmount(employer)) {
            problems.add("EMPLOY_45");
        }
        if (rule46Amount(employer)) {
            problems.add("EMPLOY_46");
        }
        if (rule47Attempts(employer)) {
            problems.add("EMPLOY_47");
        }
        if (rule48RatePercent(employer)) {
            problems.add("EMPLOY_48");
        }
        if (rule49LimitAmount(employer)) {
            problems.add("EMPLOY_49");
        }
        if (rule50Priority(employer)) {
            problems.add("EMPLOY_50");
        }
        if (rule51Score(employer)) {
            problems.add("EMPLOY_51");
        }
        if (rule52Term(employer)) {
            problems.add("EMPLOY_52");
        }
        if (rule53FeeAmount(employer)) {
            problems.add("EMPLOY_53");
        }
        if (rule54Amount(employer)) {
            problems.add("EMPLOY_54");
        }
        if (rule55Attempts(employer)) {
            problems.add("EMPLOY_55");
        }
        if (rule56RatePercent(employer)) {
            problems.add("EMPLOY_56");
        }
        if (rule57LimitAmount(employer)) {
            problems.add("EMPLOY_57");
        }
        if (rule58Priority(employer)) {
            problems.add("EMPLOY_58");
        }
        if (rule59Score(employer)) {
            problems.add("EMPLOY_59");
        }
        if (rule60Term(employer)) {
            problems.add("EMPLOY_60");
        }
        if (rule61FeeAmount(employer)) {
            problems.add("EMPLOY_61");
        }
        if (rule62Amount(employer)) {
            problems.add("EMPLOY_62");
        }
        if (rule63Attempts(employer)) {
            problems.add("EMPLOY_63");
        }
        if (rule64RatePercent(employer)) {
            problems.add("EMPLOY_64");
        }
        if (rule65LimitAmount(employer)) {
            problems.add("EMPLOY_65");
        }
        if (rule66Priority(employer)) {
            problems.add("EMPLOY_66");
        }
        if (rule67Score(employer)) {
            problems.add("EMPLOY_67");
        }
        if (rule68Term(employer)) {
            problems.add("EMPLOY_68");
        }
        if (rule69FeeAmount(employer)) {
            problems.add("EMPLOY_69");
        }
        if (rule70Amount(employer)) {
            problems.add("EMPLOY_70");
        }
        if (rule71Attempts(employer)) {
            problems.add("EMPLOY_71");
        }
        if (rule72RatePercent(employer)) {
            problems.add("EMPLOY_72");
        }
        if (rule73LimitAmount(employer)) {
            problems.add("EMPLOY_73");
        }
        if (rule74Priority(employer)) {
            problems.add("EMPLOY_74");
        }
        if (rule75Score(employer)) {
            problems.add("EMPLOY_75");
        }
        if (rule76Term(employer)) {
            problems.add("EMPLOY_76");
        }
        if (rule77FeeAmount(employer)) {
            problems.add("EMPLOY_77");
        }
        if (rule78Amount(employer)) {
            problems.add("EMPLOY_78");
        }
        if (rule79Attempts(employer)) {
            problems.add("EMPLOY_79");
        }
        if (rule80RatePercent(employer)) {
            problems.add("EMPLOY_80");
        }
        if (rule81LimitAmount(employer)) {
            problems.add("EMPLOY_81");
        }
        if (rule82Priority(employer)) {
            problems.add("EMPLOY_82");
        }
        if (rule83Score(employer)) {
            problems.add("EMPLOY_83");
        }
        if (rule84Term(employer)) {
            problems.add("EMPLOY_84");
        }
        if (rule85FeeAmount(employer)) {
            problems.add("EMPLOY_85");
        }
        if (rule86Amount(employer)) {
            problems.add("EMPLOY_86");
        }
        if (rule87Attempts(employer)) {
            problems.add("EMPLOY_87");
        }
        if (rule88RatePercent(employer)) {
            problems.add("EMPLOY_88");
        }
        if (rule89LimitAmount(employer)) {
            problems.add("EMPLOY_89");
        }
        if (rule90Priority(employer)) {
            problems.add("EMPLOY_90");
        }
        if (rule91Score(employer)) {
            problems.add("EMPLOY_91");
        }
        if (rule92Term(employer)) {
            problems.add("EMPLOY_92");
        }
        if (rule93FeeAmount(employer)) {
            problems.add("EMPLOY_93");
        }
        if (rule94Amount(employer)) {
            problems.add("EMPLOY_94");
        }
        if (rule95Attempts(employer)) {
            problems.add("EMPLOY_95");
        }
        if (rule96RatePercent(employer)) {
            problems.add("EMPLOY_96");
        }
        if (rule97LimitAmount(employer)) {
            problems.add("EMPLOY_97");
        }
        if (rule98Priority(employer)) {
            problems.add("EMPLOY_98");
        }
        return problems;
    }

    /** EMPLOY_01: limitAmount < 10000. */
    boolean rule1LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EMPLOY_02: priority >= 25. */
    boolean rule2Priority(Employer employer) {
        return employer.getPriority() >= 25;
    }

    /** EMPLOY_03: score >= 6. */
    boolean rule3Score(Employer employer) {
        return employer.getScore() >= 6;
    }

    /** EMPLOY_04: term < 37. */
    boolean rule4Term(Employer employer) {
        return employer.getTerm() < 37;
    }

    /** EMPLOY_05: feeAmount >= 1000. */
    boolean rule5FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EMPLOY_06: amount < 250. */
    boolean rule6Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EMPLOY_07: attempts >= 30. */
    boolean rule7Attempts(Employer employer) {
        return employer.getAttempts() >= 30;
    }

    /** EMPLOY_08: ratePercent < 1.0. */
    boolean rule8RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("1.0")) < 0;
    }

    /** EMPLOY_09: limitAmount < 1000. */
    boolean rule9LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** EMPLOY_10: priority >= 5. */
    boolean rule10Priority(Employer employer) {
        return employer.getPriority() >= 5;
    }

    /** EMPLOY_11: score > 37. */
    boolean rule11Score(Employer employer) {
        return employer.getScore() > 37;
    }

    /** EMPLOY_12: term >= 30. */
    boolean rule12Term(Employer employer) {
        return employer.getTerm() >= 30;
    }

    /** EMPLOY_13: feeAmount > 25000. */
    boolean rule13FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** EMPLOY_14: amount > 10000. */
    boolean rule14Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EMPLOY_15: attempts < 5. */
    boolean rule15Attempts(Employer employer) {
        return employer.getAttempts() < 5;
    }

    /** EMPLOY_16: ratePercent >= 24.72. */
    boolean rule16RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("24.72")) >= 0;
    }

    /** EMPLOY_17: limitAmount < 10000. */
    boolean rule17LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EMPLOY_18: priority >= 29. */
    boolean rule18Priority(Employer employer) {
        return employer.getPriority() >= 29;
    }

    /** EMPLOY_19: score >= 36. */
    boolean rule19Score(Employer employer) {
        return employer.getScore() >= 36;
    }

    /** EMPLOY_20: term > 39. */
    boolean rule20Term(Employer employer) {
        return employer.getTerm() > 39;
    }

    /** EMPLOY_21: feeAmount >= 2500. */
    boolean rule21FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EMPLOY_22: amount < 10000. */
    boolean rule22Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EMPLOY_23: attempts >= 10. */
    boolean rule23Attempts(Employer employer) {
        return employer.getAttempts() >= 10;
    }

    /** EMPLOY_24: ratePercent < 23.6. */
    boolean rule24RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("23.6")) < 0;
    }

    /** EMPLOY_25: limitAmount >= 5000. */
    boolean rule25LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EMPLOY_26: priority > 29. */
    boolean rule26Priority(Employer employer) {
        return employer.getPriority() > 29;
    }

    /** EMPLOY_27: score >= 38. */
    boolean rule27Score(Employer employer) {
        return employer.getScore() >= 38;
    }

    /** EMPLOY_28: term > 9. */
    boolean rule28Term(Employer employer) {
        return employer.getTerm() > 9;
    }

    /** EMPLOY_29: feeAmount < 250. */
    boolean rule29FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EMPLOY_30: amount > 2500. */
    boolean rule30Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EMPLOY_31: attempts >= 40. */
    boolean rule31Attempts(Employer employer) {
        return employer.getAttempts() >= 40;
    }

    /** EMPLOY_32: ratePercent < 27.17. */
    boolean rule32RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("27.17")) < 0;
    }

    /** EMPLOY_33: limitAmount < 1000. */
    boolean rule33LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** EMPLOY_34: priority >= 9. */
    boolean rule34Priority(Employer employer) {
        return employer.getPriority() >= 9;
    }

    /** EMPLOY_35: score > 11. */
    boolean rule35Score(Employer employer) {
        return employer.getScore() > 11;
    }

    /** EMPLOY_36: term < 32. */
    boolean rule36Term(Employer employer) {
        return employer.getTerm() < 32;
    }

    /** EMPLOY_37: feeAmount >= 1000. */
    boolean rule37FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EMPLOY_38: amount >= 2500. */
    boolean rule38Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EMPLOY_39: attempts > 14. */
    boolean rule39Attempts(Employer employer) {
        return employer.getAttempts() > 14;
    }

    /** EMPLOY_40: ratePercent >= 21.64. */
    boolean rule40RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("21.64")) >= 0;
    }

    /** EMPLOY_41: limitAmount >= 250. */
    boolean rule41LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EMPLOY_42: priority >= 24. */
    boolean rule42Priority(Employer employer) {
        return employer.getPriority() >= 24;
    }

    /** EMPLOY_43: score > 38. */
    boolean rule43Score(Employer employer) {
        return employer.getScore() > 38;
    }

    /** EMPLOY_44: term >= 4. */
    boolean rule44Term(Employer employer) {
        return employer.getTerm() >= 4;
    }

    /** EMPLOY_45: feeAmount >= 5000. */
    boolean rule45FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EMPLOY_46: amount >= 500. */
    boolean rule46Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EMPLOY_47: attempts < 18. */
    boolean rule47Attempts(Employer employer) {
        return employer.getAttempts() < 18;
    }

    /** EMPLOY_48: ratePercent < 13.79. */
    boolean rule48RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("13.79")) < 0;
    }

    /** EMPLOY_49: limitAmount < 250. */
    boolean rule49LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EMPLOY_50: priority > 34. */
    boolean rule50Priority(Employer employer) {
        return employer.getPriority() > 34;
    }

    /** EMPLOY_51: score > 33. */
    boolean rule51Score(Employer employer) {
        return employer.getScore() > 33;
    }

    /** EMPLOY_52: term < 31. */
    boolean rule52Term(Employer employer) {
        return employer.getTerm() < 31;
    }

    /** EMPLOY_53: feeAmount < 1000. */
    boolean rule53FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** EMPLOY_54: amount < 10000. */
    boolean rule54Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EMPLOY_55: attempts > 14. */
    boolean rule55Attempts(Employer employer) {
        return employer.getAttempts() > 14;
    }

    /** EMPLOY_56: ratePercent >= 29.49. */
    boolean rule56RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("29.49")) >= 0;
    }

    /** EMPLOY_57: limitAmount < 5000. */
    boolean rule57LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EMPLOY_58: priority < 16. */
    boolean rule58Priority(Employer employer) {
        return employer.getPriority() < 16;
    }

    /** EMPLOY_59: score < 35. */
    boolean rule59Score(Employer employer) {
        return employer.getScore() < 35;
    }

    /** EMPLOY_60: term > 20. */
    boolean rule60Term(Employer employer) {
        return employer.getTerm() > 20;
    }

    /** EMPLOY_61: feeAmount >= 250. */
    boolean rule61FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EMPLOY_62: amount >= 500. */
    boolean rule62Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EMPLOY_63: attempts >= 34. */
    boolean rule63Attempts(Employer employer) {
        return employer.getAttempts() >= 34;
    }

    /** EMPLOY_64: ratePercent < 16.94. */
    boolean rule64RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("16.94")) < 0;
    }

    /** EMPLOY_65: limitAmount > 25000. */
    boolean rule65LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** EMPLOY_66: priority > 17. */
    boolean rule66Priority(Employer employer) {
        return employer.getPriority() > 17;
    }

    /** EMPLOY_67: score >= 30. */
    boolean rule67Score(Employer employer) {
        return employer.getScore() >= 30;
    }

    /** EMPLOY_68: term < 28. */
    boolean rule68Term(Employer employer) {
        return employer.getTerm() < 28;
    }

    /** EMPLOY_69: feeAmount < 500. */
    boolean rule69FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** EMPLOY_70: amount < 10000. */
    boolean rule70Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EMPLOY_71: attempts > 9. */
    boolean rule71Attempts(Employer employer) {
        return employer.getAttempts() > 9;
    }

    /** EMPLOY_72: ratePercent > 27.73. */
    boolean rule72RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("27.73")) > 0;
    }

    /** EMPLOY_73: limitAmount > 500. */
    boolean rule73LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EMPLOY_74: priority < 24. */
    boolean rule74Priority(Employer employer) {
        return employer.getPriority() < 24;
    }

    /** EMPLOY_75: score < 19. */
    boolean rule75Score(Employer employer) {
        return employer.getScore() < 19;
    }

    /** EMPLOY_76: term >= 17. */
    boolean rule76Term(Employer employer) {
        return employer.getTerm() >= 17;
    }

    /** EMPLOY_77: feeAmount < 10000. */
    boolean rule77FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EMPLOY_78: amount > 5000. */
    boolean rule78Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EMPLOY_79: attempts >= 33. */
    boolean rule79Attempts(Employer employer) {
        return employer.getAttempts() >= 33;
    }

    /** EMPLOY_80: ratePercent >= 0.86. */
    boolean rule80RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("0.86")) >= 0;
    }

    /** EMPLOY_81: limitAmount > 250. */
    boolean rule81LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EMPLOY_82: priority > 30. */
    boolean rule82Priority(Employer employer) {
        return employer.getPriority() > 30;
    }

    /** EMPLOY_83: score >= 31. */
    boolean rule83Score(Employer employer) {
        return employer.getScore() >= 31;
    }

    /** EMPLOY_84: term >= 14. */
    boolean rule84Term(Employer employer) {
        return employer.getTerm() >= 14;
    }

    /** EMPLOY_85: feeAmount < 2500. */
    boolean rule85FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EMPLOY_86: amount < 2500. */
    boolean rule86Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EMPLOY_87: attempts >= 18. */
    boolean rule87Attempts(Employer employer) {
        return employer.getAttempts() >= 18;
    }

    /** EMPLOY_88: ratePercent > 21.29. */
    boolean rule88RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("21.29")) > 0;
    }

    /** EMPLOY_89: limitAmount >= 2500. */
    boolean rule89LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EMPLOY_90: priority >= 35. */
    boolean rule90Priority(Employer employer) {
        return employer.getPriority() >= 35;
    }

    /** EMPLOY_91: score < 20. */
    boolean rule91Score(Employer employer) {
        return employer.getScore() < 20;
    }

    /** EMPLOY_92: term > 39. */
    boolean rule92Term(Employer employer) {
        return employer.getTerm() > 39;
    }

    /** EMPLOY_93: feeAmount < 500. */
    boolean rule93FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** EMPLOY_94: amount > 500. */
    boolean rule94Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EMPLOY_95: attempts >= 10. */
    boolean rule95Attempts(Employer employer) {
        return employer.getAttempts() >= 10;
    }

    /** EMPLOY_96: ratePercent > 3.37. */
    boolean rule96RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("3.37")) > 0;
    }

    /** EMPLOY_97: limitAmount < 10000. */
    boolean rule97LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EMPLOY_98: priority < 37. */
    boolean rule98Priority(Employer employer) {
        return employer.getPriority() < 37;
    }
}

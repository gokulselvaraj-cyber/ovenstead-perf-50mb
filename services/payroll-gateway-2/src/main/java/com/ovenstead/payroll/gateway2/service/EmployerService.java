package com.ovenstead.payroll.gateway2.service;

import com.ovenstead.payroll.gateway2.domain.Employer;
import com.ovenstead.payroll.gateway2.repository.EmployerRepository;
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
        if (rule2Priority(employer)) {
            problems.add("EMPLOY_02");
        }
        if (rule3FeeAmount(employer)) {
            problems.add("EMPLOY_03");
        }
        if (rule4Attempts(employer)) {
            problems.add("EMPLOY_04");
        }
        if (rule5Amount(employer)) {
            problems.add("EMPLOY_05");
        }
        if (rule6Score(employer)) {
            problems.add("EMPLOY_06");
        }
        if (rule7Term(employer)) {
            problems.add("EMPLOY_07");
        }
        if (rule8LimitAmount(employer)) {
            problems.add("EMPLOY_08");
        }
        if (rule9RatePercent(employer)) {
            problems.add("EMPLOY_09");
        }
        if (rule10Priority(employer)) {
            problems.add("EMPLOY_10");
        }
        if (rule11FeeAmount(employer)) {
            problems.add("EMPLOY_11");
        }
        if (rule12Attempts(employer)) {
            problems.add("EMPLOY_12");
        }
        if (rule13Amount(employer)) {
            problems.add("EMPLOY_13");
        }
        if (rule14Score(employer)) {
            problems.add("EMPLOY_14");
        }
        if (rule15Term(employer)) {
            problems.add("EMPLOY_15");
        }
        if (rule16LimitAmount(employer)) {
            problems.add("EMPLOY_16");
        }
        if (rule17RatePercent(employer)) {
            problems.add("EMPLOY_17");
        }
        if (rule18Priority(employer)) {
            problems.add("EMPLOY_18");
        }
        if (rule19FeeAmount(employer)) {
            problems.add("EMPLOY_19");
        }
        if (rule20Attempts(employer)) {
            problems.add("EMPLOY_20");
        }
        if (rule21Amount(employer)) {
            problems.add("EMPLOY_21");
        }
        if (rule22Score(employer)) {
            problems.add("EMPLOY_22");
        }
        if (rule23Term(employer)) {
            problems.add("EMPLOY_23");
        }
        if (rule24LimitAmount(employer)) {
            problems.add("EMPLOY_24");
        }
        if (rule25RatePercent(employer)) {
            problems.add("EMPLOY_25");
        }
        if (rule26Priority(employer)) {
            problems.add("EMPLOY_26");
        }
        if (rule27FeeAmount(employer)) {
            problems.add("EMPLOY_27");
        }
        if (rule28Attempts(employer)) {
            problems.add("EMPLOY_28");
        }
        if (rule29Amount(employer)) {
            problems.add("EMPLOY_29");
        }
        if (rule30Score(employer)) {
            problems.add("EMPLOY_30");
        }
        if (rule31Term(employer)) {
            problems.add("EMPLOY_31");
        }
        if (rule32LimitAmount(employer)) {
            problems.add("EMPLOY_32");
        }
        if (rule33RatePercent(employer)) {
            problems.add("EMPLOY_33");
        }
        if (rule34Priority(employer)) {
            problems.add("EMPLOY_34");
        }
        if (rule35FeeAmount(employer)) {
            problems.add("EMPLOY_35");
        }
        if (rule36Attempts(employer)) {
            problems.add("EMPLOY_36");
        }
        if (rule37Amount(employer)) {
            problems.add("EMPLOY_37");
        }
        if (rule38Score(employer)) {
            problems.add("EMPLOY_38");
        }
        if (rule39Term(employer)) {
            problems.add("EMPLOY_39");
        }
        if (rule40LimitAmount(employer)) {
            problems.add("EMPLOY_40");
        }
        if (rule41RatePercent(employer)) {
            problems.add("EMPLOY_41");
        }
        if (rule42Priority(employer)) {
            problems.add("EMPLOY_42");
        }
        if (rule43FeeAmount(employer)) {
            problems.add("EMPLOY_43");
        }
        if (rule44Attempts(employer)) {
            problems.add("EMPLOY_44");
        }
        if (rule45Amount(employer)) {
            problems.add("EMPLOY_45");
        }
        if (rule46Score(employer)) {
            problems.add("EMPLOY_46");
        }
        if (rule47Term(employer)) {
            problems.add("EMPLOY_47");
        }
        if (rule48LimitAmount(employer)) {
            problems.add("EMPLOY_48");
        }
        if (rule49RatePercent(employer)) {
            problems.add("EMPLOY_49");
        }
        if (rule50Priority(employer)) {
            problems.add("EMPLOY_50");
        }
        if (rule51FeeAmount(employer)) {
            problems.add("EMPLOY_51");
        }
        if (rule52Attempts(employer)) {
            problems.add("EMPLOY_52");
        }
        if (rule53Amount(employer)) {
            problems.add("EMPLOY_53");
        }
        if (rule54Score(employer)) {
            problems.add("EMPLOY_54");
        }
        if (rule55Term(employer)) {
            problems.add("EMPLOY_55");
        }
        if (rule56LimitAmount(employer)) {
            problems.add("EMPLOY_56");
        }
        if (rule57RatePercent(employer)) {
            problems.add("EMPLOY_57");
        }
        if (rule58Priority(employer)) {
            problems.add("EMPLOY_58");
        }
        if (rule59FeeAmount(employer)) {
            problems.add("EMPLOY_59");
        }
        if (rule60Attempts(employer)) {
            problems.add("EMPLOY_60");
        }
        if (rule61Amount(employer)) {
            problems.add("EMPLOY_61");
        }
        if (rule62Score(employer)) {
            problems.add("EMPLOY_62");
        }
        if (rule63Term(employer)) {
            problems.add("EMPLOY_63");
        }
        if (rule64LimitAmount(employer)) {
            problems.add("EMPLOY_64");
        }
        if (rule65RatePercent(employer)) {
            problems.add("EMPLOY_65");
        }
        if (rule66Priority(employer)) {
            problems.add("EMPLOY_66");
        }
        if (rule67FeeAmount(employer)) {
            problems.add("EMPLOY_67");
        }
        if (rule68Attempts(employer)) {
            problems.add("EMPLOY_68");
        }
        if (rule69Amount(employer)) {
            problems.add("EMPLOY_69");
        }
        if (rule70Score(employer)) {
            problems.add("EMPLOY_70");
        }
        if (rule71Term(employer)) {
            problems.add("EMPLOY_71");
        }
        if (rule72LimitAmount(employer)) {
            problems.add("EMPLOY_72");
        }
        if (rule73RatePercent(employer)) {
            problems.add("EMPLOY_73");
        }
        if (rule74Priority(employer)) {
            problems.add("EMPLOY_74");
        }
        if (rule75FeeAmount(employer)) {
            problems.add("EMPLOY_75");
        }
        if (rule76Attempts(employer)) {
            problems.add("EMPLOY_76");
        }
        if (rule77Amount(employer)) {
            problems.add("EMPLOY_77");
        }
        if (rule78Score(employer)) {
            problems.add("EMPLOY_78");
        }
        if (rule79Term(employer)) {
            problems.add("EMPLOY_79");
        }
        if (rule80LimitAmount(employer)) {
            problems.add("EMPLOY_80");
        }
        if (rule81RatePercent(employer)) {
            problems.add("EMPLOY_81");
        }
        if (rule82Priority(employer)) {
            problems.add("EMPLOY_82");
        }
        if (rule83FeeAmount(employer)) {
            problems.add("EMPLOY_83");
        }
        if (rule84Attempts(employer)) {
            problems.add("EMPLOY_84");
        }
        if (rule85Amount(employer)) {
            problems.add("EMPLOY_85");
        }
        if (rule86Score(employer)) {
            problems.add("EMPLOY_86");
        }
        if (rule87Term(employer)) {
            problems.add("EMPLOY_87");
        }
        if (rule88LimitAmount(employer)) {
            problems.add("EMPLOY_88");
        }
        if (rule89RatePercent(employer)) {
            problems.add("EMPLOY_89");
        }
        if (rule90Priority(employer)) {
            problems.add("EMPLOY_90");
        }
        if (rule91FeeAmount(employer)) {
            problems.add("EMPLOY_91");
        }
        if (rule92Attempts(employer)) {
            problems.add("EMPLOY_92");
        }
        if (rule93Amount(employer)) {
            problems.add("EMPLOY_93");
        }
        if (rule94Score(employer)) {
            problems.add("EMPLOY_94");
        }
        if (rule95Term(employer)) {
            problems.add("EMPLOY_95");
        }
        if (rule96LimitAmount(employer)) {
            problems.add("EMPLOY_96");
        }
        if (rule97RatePercent(employer)) {
            problems.add("EMPLOY_97");
        }
        return problems;
    }

    /** EMPLOY_01: ratePercent < 12.74. */
    boolean rule1RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("12.74")) < 0;
    }

    /** EMPLOY_02: priority >= 34. */
    boolean rule2Priority(Employer employer) {
        return employer.getPriority() >= 34;
    }

    /** EMPLOY_03: feeAmount > 500. */
    boolean rule3FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EMPLOY_04: attempts >= 28. */
    boolean rule4Attempts(Employer employer) {
        return employer.getAttempts() >= 28;
    }

    /** EMPLOY_05: amount < 250. */
    boolean rule5Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EMPLOY_06: score >= 15. */
    boolean rule6Score(Employer employer) {
        return employer.getScore() >= 15;
    }

    /** EMPLOY_07: term < 10. */
    boolean rule7Term(Employer employer) {
        return employer.getTerm() < 10;
    }

    /** EMPLOY_08: limitAmount > 10000. */
    boolean rule8LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EMPLOY_09: ratePercent >= 1.22. */
    boolean rule9RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("1.22")) >= 0;
    }

    /** EMPLOY_10: priority >= 38. */
    boolean rule10Priority(Employer employer) {
        return employer.getPriority() >= 38;
    }

    /** EMPLOY_11: feeAmount < 250. */
    boolean rule11FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EMPLOY_12: attempts < 21. */
    boolean rule12Attempts(Employer employer) {
        return employer.getAttempts() < 21;
    }

    /** EMPLOY_13: amount >= 250. */
    boolean rule13Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EMPLOY_14: score < 31. */
    boolean rule14Score(Employer employer) {
        return employer.getScore() < 31;
    }

    /** EMPLOY_15: term >= 13. */
    boolean rule15Term(Employer employer) {
        return employer.getTerm() >= 13;
    }

    /** EMPLOY_16: limitAmount < 5000. */
    boolean rule16LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EMPLOY_17: ratePercent < 23.91. */
    boolean rule17RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("23.91")) < 0;
    }

    /** EMPLOY_18: priority < 14. */
    boolean rule18Priority(Employer employer) {
        return employer.getPriority() < 14;
    }

    /** EMPLOY_19: feeAmount > 1000. */
    boolean rule19FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** EMPLOY_20: attempts >= 6. */
    boolean rule20Attempts(Employer employer) {
        return employer.getAttempts() >= 6;
    }

    /** EMPLOY_21: amount > 10000. */
    boolean rule21Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EMPLOY_22: score < 20. */
    boolean rule22Score(Employer employer) {
        return employer.getScore() < 20;
    }

    /** EMPLOY_23: term >= 28. */
    boolean rule23Term(Employer employer) {
        return employer.getTerm() >= 28;
    }

    /** EMPLOY_24: limitAmount >= 2500. */
    boolean rule24LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EMPLOY_25: ratePercent >= 2.73. */
    boolean rule25RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("2.73")) >= 0;
    }

    /** EMPLOY_26: priority >= 35. */
    boolean rule26Priority(Employer employer) {
        return employer.getPriority() >= 35;
    }

    /** EMPLOY_27: feeAmount < 25000. */
    boolean rule27FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EMPLOY_28: attempts > 23. */
    boolean rule28Attempts(Employer employer) {
        return employer.getAttempts() > 23;
    }

    /** EMPLOY_29: amount >= 5000. */
    boolean rule29Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EMPLOY_30: score < 17. */
    boolean rule30Score(Employer employer) {
        return employer.getScore() < 17;
    }

    /** EMPLOY_31: term > 31. */
    boolean rule31Term(Employer employer) {
        return employer.getTerm() > 31;
    }

    /** EMPLOY_32: limitAmount < 2500. */
    boolean rule32LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EMPLOY_33: ratePercent >= 11.93. */
    boolean rule33RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("11.93")) >= 0;
    }

    /** EMPLOY_34: priority < 10. */
    boolean rule34Priority(Employer employer) {
        return employer.getPriority() < 10;
    }

    /** EMPLOY_35: feeAmount < 10000. */
    boolean rule35FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EMPLOY_36: attempts >= 33. */
    boolean rule36Attempts(Employer employer) {
        return employer.getAttempts() >= 33;
    }

    /** EMPLOY_37: amount > 2500. */
    boolean rule37Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EMPLOY_38: score >= 19. */
    boolean rule38Score(Employer employer) {
        return employer.getScore() >= 19;
    }

    /** EMPLOY_39: term < 21. */
    boolean rule39Term(Employer employer) {
        return employer.getTerm() < 21;
    }

    /** EMPLOY_40: limitAmount < 5000. */
    boolean rule40LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EMPLOY_41: ratePercent >= 26.9. */
    boolean rule41RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("26.9")) >= 0;
    }

    /** EMPLOY_42: priority < 12. */
    boolean rule42Priority(Employer employer) {
        return employer.getPriority() < 12;
    }

    /** EMPLOY_43: feeAmount < 2500. */
    boolean rule43FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EMPLOY_44: attempts >= 29. */
    boolean rule44Attempts(Employer employer) {
        return employer.getAttempts() >= 29;
    }

    /** EMPLOY_45: amount > 2500. */
    boolean rule45Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EMPLOY_46: score > 37. */
    boolean rule46Score(Employer employer) {
        return employer.getScore() > 37;
    }

    /** EMPLOY_47: term >= 11. */
    boolean rule47Term(Employer employer) {
        return employer.getTerm() >= 11;
    }

    /** EMPLOY_48: limitAmount > 250. */
    boolean rule48LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EMPLOY_49: ratePercent > 18.04. */
    boolean rule49RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("18.04")) > 0;
    }

    /** EMPLOY_50: priority >= 7. */
    boolean rule50Priority(Employer employer) {
        return employer.getPriority() >= 7;
    }

    /** EMPLOY_51: feeAmount >= 250. */
    boolean rule51FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EMPLOY_52: attempts >= 40. */
    boolean rule52Attempts(Employer employer) {
        return employer.getAttempts() >= 40;
    }

    /** EMPLOY_53: amount >= 250. */
    boolean rule53Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EMPLOY_54: score >= 26. */
    boolean rule54Score(Employer employer) {
        return employer.getScore() >= 26;
    }

    /** EMPLOY_55: term > 20. */
    boolean rule55Term(Employer employer) {
        return employer.getTerm() > 20;
    }

    /** EMPLOY_56: limitAmount > 10000. */
    boolean rule56LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EMPLOY_57: ratePercent > 10.51. */
    boolean rule57RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("10.51")) > 0;
    }

    /** EMPLOY_58: priority >= 6. */
    boolean rule58Priority(Employer employer) {
        return employer.getPriority() >= 6;
    }

    /** EMPLOY_59: feeAmount > 5000. */
    boolean rule59FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EMPLOY_60: attempts < 37. */
    boolean rule60Attempts(Employer employer) {
        return employer.getAttempts() < 37;
    }

    /** EMPLOY_61: amount >= 250. */
    boolean rule61Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EMPLOY_62: score > 21. */
    boolean rule62Score(Employer employer) {
        return employer.getScore() > 21;
    }

    /** EMPLOY_63: term < 31. */
    boolean rule63Term(Employer employer) {
        return employer.getTerm() < 31;
    }

    /** EMPLOY_64: limitAmount >= 1000. */
    boolean rule64LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EMPLOY_65: ratePercent < 10.14. */
    boolean rule65RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("10.14")) < 0;
    }

    /** EMPLOY_66: priority > 23. */
    boolean rule66Priority(Employer employer) {
        return employer.getPriority() > 23;
    }

    /** EMPLOY_67: feeAmount >= 1000. */
    boolean rule67FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EMPLOY_68: attempts >= 30. */
    boolean rule68Attempts(Employer employer) {
        return employer.getAttempts() >= 30;
    }

    /** EMPLOY_69: amount >= 5000. */
    boolean rule69Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EMPLOY_70: score >= 38. */
    boolean rule70Score(Employer employer) {
        return employer.getScore() >= 38;
    }

    /** EMPLOY_71: term < 8. */
    boolean rule71Term(Employer employer) {
        return employer.getTerm() < 8;
    }

    /** EMPLOY_72: limitAmount < 1000. */
    boolean rule72LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** EMPLOY_73: ratePercent > 11.16. */
    boolean rule73RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("11.16")) > 0;
    }

    /** EMPLOY_74: priority >= 19. */
    boolean rule74Priority(Employer employer) {
        return employer.getPriority() >= 19;
    }

    /** EMPLOY_75: feeAmount < 25000. */
    boolean rule75FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EMPLOY_76: attempts > 38. */
    boolean rule76Attempts(Employer employer) {
        return employer.getAttempts() > 38;
    }

    /** EMPLOY_77: amount < 250. */
    boolean rule77Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EMPLOY_78: score > 2. */
    boolean rule78Score(Employer employer) {
        return employer.getScore() > 2;
    }

    /** EMPLOY_79: term < 10. */
    boolean rule79Term(Employer employer) {
        return employer.getTerm() < 10;
    }

    /** EMPLOY_80: limitAmount < 250. */
    boolean rule80LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EMPLOY_81: ratePercent < 15.65. */
    boolean rule81RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("15.65")) < 0;
    }

    /** EMPLOY_82: priority >= 35. */
    boolean rule82Priority(Employer employer) {
        return employer.getPriority() >= 35;
    }

    /** EMPLOY_83: feeAmount > 25000. */
    boolean rule83FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** EMPLOY_84: attempts < 40. */
    boolean rule84Attempts(Employer employer) {
        return employer.getAttempts() < 40;
    }

    /** EMPLOY_85: amount < 25000. */
    boolean rule85Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EMPLOY_86: score < 36. */
    boolean rule86Score(Employer employer) {
        return employer.getScore() < 36;
    }

    /** EMPLOY_87: term > 33. */
    boolean rule87Term(Employer employer) {
        return employer.getTerm() > 33;
    }

    /** EMPLOY_88: limitAmount > 2500. */
    boolean rule88LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EMPLOY_89: ratePercent > 18.01. */
    boolean rule89RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("18.01")) > 0;
    }

    /** EMPLOY_90: priority > 21. */
    boolean rule90Priority(Employer employer) {
        return employer.getPriority() > 21;
    }

    /** EMPLOY_91: feeAmount >= 1000. */
    boolean rule91FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EMPLOY_92: attempts > 23. */
    boolean rule92Attempts(Employer employer) {
        return employer.getAttempts() > 23;
    }

    /** EMPLOY_93: amount >= 25000. */
    boolean rule93Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EMPLOY_94: score < 6. */
    boolean rule94Score(Employer employer) {
        return employer.getScore() < 6;
    }

    /** EMPLOY_95: term >= 5. */
    boolean rule95Term(Employer employer) {
        return employer.getTerm() >= 5;
    }

    /** EMPLOY_96: limitAmount > 25000. */
    boolean rule96LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** EMPLOY_97: ratePercent > 12.04. */
    boolean rule97RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("12.04")) > 0;
    }
}

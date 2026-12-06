package com.ovenstead.payroll.ops.service;

import com.ovenstead.payroll.ops.domain.Employer;
import com.ovenstead.payroll.ops.repository.EmployerRepository;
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
        if (rule1Attempts(employer)) {
            problems.add("EMPLOY_01");
        }
        if (rule2Score(employer)) {
            problems.add("EMPLOY_02");
        }
        if (rule3Priority(employer)) {
            problems.add("EMPLOY_03");
        }
        if (rule4LimitAmount(employer)) {
            problems.add("EMPLOY_04");
        }
        if (rule5FeeAmount(employer)) {
            problems.add("EMPLOY_05");
        }
        if (rule6RatePercent(employer)) {
            problems.add("EMPLOY_06");
        }
        if (rule7Amount(employer)) {
            problems.add("EMPLOY_07");
        }
        if (rule8Term(employer)) {
            problems.add("EMPLOY_08");
        }
        if (rule9Attempts(employer)) {
            problems.add("EMPLOY_09");
        }
        if (rule10Score(employer)) {
            problems.add("EMPLOY_10");
        }
        if (rule11Priority(employer)) {
            problems.add("EMPLOY_11");
        }
        if (rule12LimitAmount(employer)) {
            problems.add("EMPLOY_12");
        }
        if (rule13FeeAmount(employer)) {
            problems.add("EMPLOY_13");
        }
        if (rule14RatePercent(employer)) {
            problems.add("EMPLOY_14");
        }
        if (rule15Amount(employer)) {
            problems.add("EMPLOY_15");
        }
        if (rule16Term(employer)) {
            problems.add("EMPLOY_16");
        }
        if (rule17Attempts(employer)) {
            problems.add("EMPLOY_17");
        }
        if (rule18Score(employer)) {
            problems.add("EMPLOY_18");
        }
        if (rule19Priority(employer)) {
            problems.add("EMPLOY_19");
        }
        if (rule20LimitAmount(employer)) {
            problems.add("EMPLOY_20");
        }
        if (rule21FeeAmount(employer)) {
            problems.add("EMPLOY_21");
        }
        if (rule22RatePercent(employer)) {
            problems.add("EMPLOY_22");
        }
        if (rule23Amount(employer)) {
            problems.add("EMPLOY_23");
        }
        if (rule24Term(employer)) {
            problems.add("EMPLOY_24");
        }
        if (rule25Attempts(employer)) {
            problems.add("EMPLOY_25");
        }
        if (rule26Score(employer)) {
            problems.add("EMPLOY_26");
        }
        if (rule27Priority(employer)) {
            problems.add("EMPLOY_27");
        }
        if (rule28LimitAmount(employer)) {
            problems.add("EMPLOY_28");
        }
        if (rule29FeeAmount(employer)) {
            problems.add("EMPLOY_29");
        }
        if (rule30RatePercent(employer)) {
            problems.add("EMPLOY_30");
        }
        if (rule31Amount(employer)) {
            problems.add("EMPLOY_31");
        }
        if (rule32Term(employer)) {
            problems.add("EMPLOY_32");
        }
        if (rule33Attempts(employer)) {
            problems.add("EMPLOY_33");
        }
        if (rule34Score(employer)) {
            problems.add("EMPLOY_34");
        }
        if (rule35Priority(employer)) {
            problems.add("EMPLOY_35");
        }
        if (rule36LimitAmount(employer)) {
            problems.add("EMPLOY_36");
        }
        if (rule37FeeAmount(employer)) {
            problems.add("EMPLOY_37");
        }
        if (rule38RatePercent(employer)) {
            problems.add("EMPLOY_38");
        }
        if (rule39Amount(employer)) {
            problems.add("EMPLOY_39");
        }
        if (rule40Term(employer)) {
            problems.add("EMPLOY_40");
        }
        if (rule41Attempts(employer)) {
            problems.add("EMPLOY_41");
        }
        if (rule42Score(employer)) {
            problems.add("EMPLOY_42");
        }
        if (rule43Priority(employer)) {
            problems.add("EMPLOY_43");
        }
        if (rule44LimitAmount(employer)) {
            problems.add("EMPLOY_44");
        }
        if (rule45FeeAmount(employer)) {
            problems.add("EMPLOY_45");
        }
        if (rule46RatePercent(employer)) {
            problems.add("EMPLOY_46");
        }
        if (rule47Amount(employer)) {
            problems.add("EMPLOY_47");
        }
        if (rule48Term(employer)) {
            problems.add("EMPLOY_48");
        }
        if (rule49Attempts(employer)) {
            problems.add("EMPLOY_49");
        }
        if (rule50Score(employer)) {
            problems.add("EMPLOY_50");
        }
        if (rule51Priority(employer)) {
            problems.add("EMPLOY_51");
        }
        if (rule52LimitAmount(employer)) {
            problems.add("EMPLOY_52");
        }
        if (rule53FeeAmount(employer)) {
            problems.add("EMPLOY_53");
        }
        if (rule54RatePercent(employer)) {
            problems.add("EMPLOY_54");
        }
        if (rule55Amount(employer)) {
            problems.add("EMPLOY_55");
        }
        if (rule56Term(employer)) {
            problems.add("EMPLOY_56");
        }
        if (rule57Attempts(employer)) {
            problems.add("EMPLOY_57");
        }
        if (rule58Score(employer)) {
            problems.add("EMPLOY_58");
        }
        if (rule59Priority(employer)) {
            problems.add("EMPLOY_59");
        }
        if (rule60LimitAmount(employer)) {
            problems.add("EMPLOY_60");
        }
        if (rule61FeeAmount(employer)) {
            problems.add("EMPLOY_61");
        }
        if (rule62RatePercent(employer)) {
            problems.add("EMPLOY_62");
        }
        if (rule63Amount(employer)) {
            problems.add("EMPLOY_63");
        }
        if (rule64Term(employer)) {
            problems.add("EMPLOY_64");
        }
        if (rule65Attempts(employer)) {
            problems.add("EMPLOY_65");
        }
        if (rule66Score(employer)) {
            problems.add("EMPLOY_66");
        }
        if (rule67Priority(employer)) {
            problems.add("EMPLOY_67");
        }
        if (rule68LimitAmount(employer)) {
            problems.add("EMPLOY_68");
        }
        if (rule69FeeAmount(employer)) {
            problems.add("EMPLOY_69");
        }
        if (rule70RatePercent(employer)) {
            problems.add("EMPLOY_70");
        }
        if (rule71Amount(employer)) {
            problems.add("EMPLOY_71");
        }
        if (rule72Term(employer)) {
            problems.add("EMPLOY_72");
        }
        if (rule73Attempts(employer)) {
            problems.add("EMPLOY_73");
        }
        if (rule74Score(employer)) {
            problems.add("EMPLOY_74");
        }
        if (rule75Priority(employer)) {
            problems.add("EMPLOY_75");
        }
        if (rule76LimitAmount(employer)) {
            problems.add("EMPLOY_76");
        }
        if (rule77FeeAmount(employer)) {
            problems.add("EMPLOY_77");
        }
        if (rule78RatePercent(employer)) {
            problems.add("EMPLOY_78");
        }
        if (rule79Amount(employer)) {
            problems.add("EMPLOY_79");
        }
        if (rule80Term(employer)) {
            problems.add("EMPLOY_80");
        }
        if (rule81Attempts(employer)) {
            problems.add("EMPLOY_81");
        }
        if (rule82Score(employer)) {
            problems.add("EMPLOY_82");
        }
        if (rule83Priority(employer)) {
            problems.add("EMPLOY_83");
        }
        if (rule84LimitAmount(employer)) {
            problems.add("EMPLOY_84");
        }
        if (rule85FeeAmount(employer)) {
            problems.add("EMPLOY_85");
        }
        if (rule86RatePercent(employer)) {
            problems.add("EMPLOY_86");
        }
        if (rule87Amount(employer)) {
            problems.add("EMPLOY_87");
        }
        if (rule88Term(employer)) {
            problems.add("EMPLOY_88");
        }
        if (rule89Attempts(employer)) {
            problems.add("EMPLOY_89");
        }
        if (rule90Score(employer)) {
            problems.add("EMPLOY_90");
        }
        if (rule91Priority(employer)) {
            problems.add("EMPLOY_91");
        }
        if (rule92LimitAmount(employer)) {
            problems.add("EMPLOY_92");
        }
        if (rule93FeeAmount(employer)) {
            problems.add("EMPLOY_93");
        }
        if (rule94RatePercent(employer)) {
            problems.add("EMPLOY_94");
        }
        if (rule95Amount(employer)) {
            problems.add("EMPLOY_95");
        }
        if (rule96Term(employer)) {
            problems.add("EMPLOY_96");
        }
        if (rule97Attempts(employer)) {
            problems.add("EMPLOY_97");
        }
        return problems;
    }

    /** EMPLOY_01: attempts < 25. */
    boolean rule1Attempts(Employer employer) {
        return employer.getAttempts() < 25;
    }

    /** EMPLOY_02: score >= 31. */
    boolean rule2Score(Employer employer) {
        return employer.getScore() >= 31;
    }

    /** EMPLOY_03: priority < 17. */
    boolean rule3Priority(Employer employer) {
        return employer.getPriority() < 17;
    }

    /** EMPLOY_04: limitAmount < 2500. */
    boolean rule4LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EMPLOY_05: feeAmount >= 5000. */
    boolean rule5FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EMPLOY_06: ratePercent > 7.94. */
    boolean rule6RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("7.94")) > 0;
    }

    /** EMPLOY_07: amount < 5000. */
    boolean rule7Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EMPLOY_08: term >= 5. */
    boolean rule8Term(Employer employer) {
        return employer.getTerm() >= 5;
    }

    /** EMPLOY_09: attempts >= 21. */
    boolean rule9Attempts(Employer employer) {
        return employer.getAttempts() >= 21;
    }

    /** EMPLOY_10: score > 9. */
    boolean rule10Score(Employer employer) {
        return employer.getScore() > 9;
    }

    /** EMPLOY_11: priority < 39. */
    boolean rule11Priority(Employer employer) {
        return employer.getPriority() < 39;
    }

    /** EMPLOY_12: limitAmount >= 5000. */
    boolean rule12LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EMPLOY_13: feeAmount >= 1000. */
    boolean rule13FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EMPLOY_14: ratePercent >= 21.39. */
    boolean rule14RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("21.39")) >= 0;
    }

    /** EMPLOY_15: amount >= 1000. */
    boolean rule15Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EMPLOY_16: term > 6. */
    boolean rule16Term(Employer employer) {
        return employer.getTerm() > 6;
    }

    /** EMPLOY_17: attempts < 14. */
    boolean rule17Attempts(Employer employer) {
        return employer.getAttempts() < 14;
    }

    /** EMPLOY_18: score > 6. */
    boolean rule18Score(Employer employer) {
        return employer.getScore() > 6;
    }

    /** EMPLOY_19: priority > 7. */
    boolean rule19Priority(Employer employer) {
        return employer.getPriority() > 7;
    }

    /** EMPLOY_20: limitAmount >= 250. */
    boolean rule20LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EMPLOY_21: feeAmount > 10000. */
    boolean rule21FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EMPLOY_22: ratePercent >= 19.13. */
    boolean rule22RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("19.13")) >= 0;
    }

    /** EMPLOY_23: amount >= 250. */
    boolean rule23Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EMPLOY_24: term >= 36. */
    boolean rule24Term(Employer employer) {
        return employer.getTerm() >= 36;
    }

    /** EMPLOY_25: attempts > 35. */
    boolean rule25Attempts(Employer employer) {
        return employer.getAttempts() > 35;
    }

    /** EMPLOY_26: score < 39. */
    boolean rule26Score(Employer employer) {
        return employer.getScore() < 39;
    }

    /** EMPLOY_27: priority >= 23. */
    boolean rule27Priority(Employer employer) {
        return employer.getPriority() >= 23;
    }

    /** EMPLOY_28: limitAmount > 1000. */
    boolean rule28LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** EMPLOY_29: feeAmount >= 250. */
    boolean rule29FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EMPLOY_30: ratePercent > 3.2. */
    boolean rule30RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("3.2")) > 0;
    }

    /** EMPLOY_31: amount < 10000. */
    boolean rule31Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EMPLOY_32: term >= 24. */
    boolean rule32Term(Employer employer) {
        return employer.getTerm() >= 24;
    }

    /** EMPLOY_33: attempts < 7. */
    boolean rule33Attempts(Employer employer) {
        return employer.getAttempts() < 7;
    }

    /** EMPLOY_34: score < 11. */
    boolean rule34Score(Employer employer) {
        return employer.getScore() < 11;
    }

    /** EMPLOY_35: priority > 24. */
    boolean rule35Priority(Employer employer) {
        return employer.getPriority() > 24;
    }

    /** EMPLOY_36: limitAmount < 1000. */
    boolean rule36LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** EMPLOY_37: feeAmount < 25000. */
    boolean rule37FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EMPLOY_38: ratePercent < 26.87. */
    boolean rule38RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("26.87")) < 0;
    }

    /** EMPLOY_39: amount > 25000. */
    boolean rule39Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** EMPLOY_40: term < 30. */
    boolean rule40Term(Employer employer) {
        return employer.getTerm() < 30;
    }

    /** EMPLOY_41: attempts > 40. */
    boolean rule41Attempts(Employer employer) {
        return employer.getAttempts() > 40;
    }

    /** EMPLOY_42: score > 40. */
    boolean rule42Score(Employer employer) {
        return employer.getScore() > 40;
    }

    /** EMPLOY_43: priority > 3. */
    boolean rule43Priority(Employer employer) {
        return employer.getPriority() > 3;
    }

    /** EMPLOY_44: limitAmount < 500. */
    boolean rule44LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** EMPLOY_45: feeAmount < 25000. */
    boolean rule45FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EMPLOY_46: ratePercent > 7.56. */
    boolean rule46RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("7.56")) > 0;
    }

    /** EMPLOY_47: amount < 10000. */
    boolean rule47Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EMPLOY_48: term >= 4. */
    boolean rule48Term(Employer employer) {
        return employer.getTerm() >= 4;
    }

    /** EMPLOY_49: attempts < 20. */
    boolean rule49Attempts(Employer employer) {
        return employer.getAttempts() < 20;
    }

    /** EMPLOY_50: score > 39. */
    boolean rule50Score(Employer employer) {
        return employer.getScore() > 39;
    }

    /** EMPLOY_51: priority >= 40. */
    boolean rule51Priority(Employer employer) {
        return employer.getPriority() >= 40;
    }

    /** EMPLOY_52: limitAmount >= 25000. */
    boolean rule52LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EMPLOY_53: feeAmount < 250. */
    boolean rule53FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EMPLOY_54: ratePercent < 16.75. */
    boolean rule54RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("16.75")) < 0;
    }

    /** EMPLOY_55: amount < 10000. */
    boolean rule55Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EMPLOY_56: term < 33. */
    boolean rule56Term(Employer employer) {
        return employer.getTerm() < 33;
    }

    /** EMPLOY_57: attempts >= 30. */
    boolean rule57Attempts(Employer employer) {
        return employer.getAttempts() >= 30;
    }

    /** EMPLOY_58: score > 6. */
    boolean rule58Score(Employer employer) {
        return employer.getScore() > 6;
    }

    /** EMPLOY_59: priority < 27. */
    boolean rule59Priority(Employer employer) {
        return employer.getPriority() < 27;
    }

    /** EMPLOY_60: limitAmount >= 500. */
    boolean rule60LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EMPLOY_61: feeAmount > 2500. */
    boolean rule61FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EMPLOY_62: ratePercent >= 29.27. */
    boolean rule62RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("29.27")) >= 0;
    }

    /** EMPLOY_63: amount < 1000. */
    boolean rule63Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** EMPLOY_64: term < 7. */
    boolean rule64Term(Employer employer) {
        return employer.getTerm() < 7;
    }

    /** EMPLOY_65: attempts > 10. */
    boolean rule65Attempts(Employer employer) {
        return employer.getAttempts() > 10;
    }

    /** EMPLOY_66: score < 29. */
    boolean rule66Score(Employer employer) {
        return employer.getScore() < 29;
    }

    /** EMPLOY_67: priority < 33. */
    boolean rule67Priority(Employer employer) {
        return employer.getPriority() < 33;
    }

    /** EMPLOY_68: limitAmount < 1000. */
    boolean rule68LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** EMPLOY_69: feeAmount > 500. */
    boolean rule69FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EMPLOY_70: ratePercent > 19.61. */
    boolean rule70RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("19.61")) > 0;
    }

    /** EMPLOY_71: amount >= 25000. */
    boolean rule71Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EMPLOY_72: term > 10. */
    boolean rule72Term(Employer employer) {
        return employer.getTerm() > 10;
    }

    /** EMPLOY_73: attempts < 11. */
    boolean rule73Attempts(Employer employer) {
        return employer.getAttempts() < 11;
    }

    /** EMPLOY_74: score < 40. */
    boolean rule74Score(Employer employer) {
        return employer.getScore() < 40;
    }

    /** EMPLOY_75: priority >= 2. */
    boolean rule75Priority(Employer employer) {
        return employer.getPriority() >= 2;
    }

    /** EMPLOY_76: limitAmount < 2500. */
    boolean rule76LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EMPLOY_77: feeAmount < 5000. */
    boolean rule77FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EMPLOY_78: ratePercent < 9.48. */
    boolean rule78RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("9.48")) < 0;
    }

    /** EMPLOY_79: amount < 5000. */
    boolean rule79Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EMPLOY_80: term > 9. */
    boolean rule80Term(Employer employer) {
        return employer.getTerm() > 9;
    }

    /** EMPLOY_81: attempts >= 5. */
    boolean rule81Attempts(Employer employer) {
        return employer.getAttempts() >= 5;
    }

    /** EMPLOY_82: score > 7. */
    boolean rule82Score(Employer employer) {
        return employer.getScore() > 7;
    }

    /** EMPLOY_83: priority < 15. */
    boolean rule83Priority(Employer employer) {
        return employer.getPriority() < 15;
    }

    /** EMPLOY_84: limitAmount > 10000. */
    boolean rule84LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EMPLOY_85: feeAmount < 25000. */
    boolean rule85FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EMPLOY_86: ratePercent > 26.16. */
    boolean rule86RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("26.16")) > 0;
    }

    /** EMPLOY_87: amount < 25000. */
    boolean rule87Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EMPLOY_88: term > 10. */
    boolean rule88Term(Employer employer) {
        return employer.getTerm() > 10;
    }

    /** EMPLOY_89: attempts >= 12. */
    boolean rule89Attempts(Employer employer) {
        return employer.getAttempts() >= 12;
    }

    /** EMPLOY_90: score < 29. */
    boolean rule90Score(Employer employer) {
        return employer.getScore() < 29;
    }

    /** EMPLOY_91: priority > 36. */
    boolean rule91Priority(Employer employer) {
        return employer.getPriority() > 36;
    }

    /** EMPLOY_92: limitAmount < 1000. */
    boolean rule92LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** EMPLOY_93: feeAmount < 5000. */
    boolean rule93FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EMPLOY_94: ratePercent < 1.84. */
    boolean rule94RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("1.84")) < 0;
    }

    /** EMPLOY_95: amount >= 500. */
    boolean rule95Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EMPLOY_96: term < 10. */
    boolean rule96Term(Employer employer) {
        return employer.getTerm() < 10;
    }

    /** EMPLOY_97: attempts < 32. */
    boolean rule97Attempts(Employer employer) {
        return employer.getAttempts() < 32;
    }
}

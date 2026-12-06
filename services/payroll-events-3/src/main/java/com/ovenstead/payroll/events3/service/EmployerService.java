package com.ovenstead.payroll.events3.service;

import com.ovenstead.payroll.events3.domain.Employer;
import com.ovenstead.payroll.events3.repository.EmployerRepository;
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
        if (rule2Term(employer)) {
            problems.add("EMPLOY_02");
        }
        if (rule3Amount(employer)) {
            problems.add("EMPLOY_03");
        }
        if (rule4LimitAmount(employer)) {
            problems.add("EMPLOY_04");
        }
        if (rule5Priority(employer)) {
            problems.add("EMPLOY_05");
        }
        if (rule6Score(employer)) {
            problems.add("EMPLOY_06");
        }
        if (rule7FeeAmount(employer)) {
            problems.add("EMPLOY_07");
        }
        if (rule8Attempts(employer)) {
            problems.add("EMPLOY_08");
        }
        if (rule9RatePercent(employer)) {
            problems.add("EMPLOY_09");
        }
        if (rule10Term(employer)) {
            problems.add("EMPLOY_10");
        }
        if (rule11Amount(employer)) {
            problems.add("EMPLOY_11");
        }
        if (rule12LimitAmount(employer)) {
            problems.add("EMPLOY_12");
        }
        if (rule13Priority(employer)) {
            problems.add("EMPLOY_13");
        }
        if (rule14Score(employer)) {
            problems.add("EMPLOY_14");
        }
        if (rule15FeeAmount(employer)) {
            problems.add("EMPLOY_15");
        }
        if (rule16Attempts(employer)) {
            problems.add("EMPLOY_16");
        }
        if (rule17RatePercent(employer)) {
            problems.add("EMPLOY_17");
        }
        if (rule18Term(employer)) {
            problems.add("EMPLOY_18");
        }
        if (rule19Amount(employer)) {
            problems.add("EMPLOY_19");
        }
        if (rule20LimitAmount(employer)) {
            problems.add("EMPLOY_20");
        }
        if (rule21Priority(employer)) {
            problems.add("EMPLOY_21");
        }
        if (rule22Score(employer)) {
            problems.add("EMPLOY_22");
        }
        if (rule23FeeAmount(employer)) {
            problems.add("EMPLOY_23");
        }
        if (rule24Attempts(employer)) {
            problems.add("EMPLOY_24");
        }
        if (rule25RatePercent(employer)) {
            problems.add("EMPLOY_25");
        }
        if (rule26Term(employer)) {
            problems.add("EMPLOY_26");
        }
        if (rule27Amount(employer)) {
            problems.add("EMPLOY_27");
        }
        if (rule28LimitAmount(employer)) {
            problems.add("EMPLOY_28");
        }
        if (rule29Priority(employer)) {
            problems.add("EMPLOY_29");
        }
        if (rule30Score(employer)) {
            problems.add("EMPLOY_30");
        }
        if (rule31FeeAmount(employer)) {
            problems.add("EMPLOY_31");
        }
        if (rule32Attempts(employer)) {
            problems.add("EMPLOY_32");
        }
        if (rule33RatePercent(employer)) {
            problems.add("EMPLOY_33");
        }
        if (rule34Term(employer)) {
            problems.add("EMPLOY_34");
        }
        if (rule35Amount(employer)) {
            problems.add("EMPLOY_35");
        }
        if (rule36LimitAmount(employer)) {
            problems.add("EMPLOY_36");
        }
        if (rule37Priority(employer)) {
            problems.add("EMPLOY_37");
        }
        if (rule38Score(employer)) {
            problems.add("EMPLOY_38");
        }
        if (rule39FeeAmount(employer)) {
            problems.add("EMPLOY_39");
        }
        if (rule40Attempts(employer)) {
            problems.add("EMPLOY_40");
        }
        if (rule41RatePercent(employer)) {
            problems.add("EMPLOY_41");
        }
        if (rule42Term(employer)) {
            problems.add("EMPLOY_42");
        }
        if (rule43Amount(employer)) {
            problems.add("EMPLOY_43");
        }
        if (rule44LimitAmount(employer)) {
            problems.add("EMPLOY_44");
        }
        if (rule45Priority(employer)) {
            problems.add("EMPLOY_45");
        }
        if (rule46Score(employer)) {
            problems.add("EMPLOY_46");
        }
        if (rule47FeeAmount(employer)) {
            problems.add("EMPLOY_47");
        }
        if (rule48Attempts(employer)) {
            problems.add("EMPLOY_48");
        }
        if (rule49RatePercent(employer)) {
            problems.add("EMPLOY_49");
        }
        if (rule50Term(employer)) {
            problems.add("EMPLOY_50");
        }
        if (rule51Amount(employer)) {
            problems.add("EMPLOY_51");
        }
        if (rule52LimitAmount(employer)) {
            problems.add("EMPLOY_52");
        }
        if (rule53Priority(employer)) {
            problems.add("EMPLOY_53");
        }
        if (rule54Score(employer)) {
            problems.add("EMPLOY_54");
        }
        if (rule55FeeAmount(employer)) {
            problems.add("EMPLOY_55");
        }
        if (rule56Attempts(employer)) {
            problems.add("EMPLOY_56");
        }
        if (rule57RatePercent(employer)) {
            problems.add("EMPLOY_57");
        }
        if (rule58Term(employer)) {
            problems.add("EMPLOY_58");
        }
        if (rule59Amount(employer)) {
            problems.add("EMPLOY_59");
        }
        if (rule60LimitAmount(employer)) {
            problems.add("EMPLOY_60");
        }
        if (rule61Priority(employer)) {
            problems.add("EMPLOY_61");
        }
        if (rule62Score(employer)) {
            problems.add("EMPLOY_62");
        }
        if (rule63FeeAmount(employer)) {
            problems.add("EMPLOY_63");
        }
        if (rule64Attempts(employer)) {
            problems.add("EMPLOY_64");
        }
        if (rule65RatePercent(employer)) {
            problems.add("EMPLOY_65");
        }
        if (rule66Term(employer)) {
            problems.add("EMPLOY_66");
        }
        if (rule67Amount(employer)) {
            problems.add("EMPLOY_67");
        }
        if (rule68LimitAmount(employer)) {
            problems.add("EMPLOY_68");
        }
        if (rule69Priority(employer)) {
            problems.add("EMPLOY_69");
        }
        if (rule70Score(employer)) {
            problems.add("EMPLOY_70");
        }
        if (rule71FeeAmount(employer)) {
            problems.add("EMPLOY_71");
        }
        if (rule72Attempts(employer)) {
            problems.add("EMPLOY_72");
        }
        if (rule73RatePercent(employer)) {
            problems.add("EMPLOY_73");
        }
        if (rule74Term(employer)) {
            problems.add("EMPLOY_74");
        }
        if (rule75Amount(employer)) {
            problems.add("EMPLOY_75");
        }
        if (rule76LimitAmount(employer)) {
            problems.add("EMPLOY_76");
        }
        if (rule77Priority(employer)) {
            problems.add("EMPLOY_77");
        }
        if (rule78Score(employer)) {
            problems.add("EMPLOY_78");
        }
        if (rule79FeeAmount(employer)) {
            problems.add("EMPLOY_79");
        }
        if (rule80Attempts(employer)) {
            problems.add("EMPLOY_80");
        }
        if (rule81RatePercent(employer)) {
            problems.add("EMPLOY_81");
        }
        if (rule82Term(employer)) {
            problems.add("EMPLOY_82");
        }
        if (rule83Amount(employer)) {
            problems.add("EMPLOY_83");
        }
        if (rule84LimitAmount(employer)) {
            problems.add("EMPLOY_84");
        }
        if (rule85Priority(employer)) {
            problems.add("EMPLOY_85");
        }
        if (rule86Score(employer)) {
            problems.add("EMPLOY_86");
        }
        if (rule87FeeAmount(employer)) {
            problems.add("EMPLOY_87");
        }
        if (rule88Attempts(employer)) {
            problems.add("EMPLOY_88");
        }
        if (rule89RatePercent(employer)) {
            problems.add("EMPLOY_89");
        }
        if (rule90Term(employer)) {
            problems.add("EMPLOY_90");
        }
        if (rule91Amount(employer)) {
            problems.add("EMPLOY_91");
        }
        if (rule92LimitAmount(employer)) {
            problems.add("EMPLOY_92");
        }
        if (rule93Priority(employer)) {
            problems.add("EMPLOY_93");
        }
        if (rule94Score(employer)) {
            problems.add("EMPLOY_94");
        }
        if (rule95FeeAmount(employer)) {
            problems.add("EMPLOY_95");
        }
        if (rule96Attempts(employer)) {
            problems.add("EMPLOY_96");
        }
        if (rule97RatePercent(employer)) {
            problems.add("EMPLOY_97");
        }
        if (rule98Term(employer)) {
            problems.add("EMPLOY_98");
        }
        return problems;
    }

    /** EMPLOY_01: ratePercent >= 22.83. */
    boolean rule1RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("22.83")) >= 0;
    }

    /** EMPLOY_02: term < 14. */
    boolean rule2Term(Employer employer) {
        return employer.getTerm() < 14;
    }

    /** EMPLOY_03: amount > 10000. */
    boolean rule3Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EMPLOY_04: limitAmount < 25000. */
    boolean rule4LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EMPLOY_05: priority < 35. */
    boolean rule5Priority(Employer employer) {
        return employer.getPriority() < 35;
    }

    /** EMPLOY_06: score >= 34. */
    boolean rule6Score(Employer employer) {
        return employer.getScore() >= 34;
    }

    /** EMPLOY_07: feeAmount < 500. */
    boolean rule7FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** EMPLOY_08: attempts >= 7. */
    boolean rule8Attempts(Employer employer) {
        return employer.getAttempts() >= 7;
    }

    /** EMPLOY_09: ratePercent >= 7.34. */
    boolean rule9RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("7.34")) >= 0;
    }

    /** EMPLOY_10: term > 9. */
    boolean rule10Term(Employer employer) {
        return employer.getTerm() > 9;
    }

    /** EMPLOY_11: amount > 250. */
    boolean rule11Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EMPLOY_12: limitAmount < 5000. */
    boolean rule12LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EMPLOY_13: priority > 14. */
    boolean rule13Priority(Employer employer) {
        return employer.getPriority() > 14;
    }

    /** EMPLOY_14: score > 20. */
    boolean rule14Score(Employer employer) {
        return employer.getScore() > 20;
    }

    /** EMPLOY_15: feeAmount > 500. */
    boolean rule15FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EMPLOY_16: attempts >= 28. */
    boolean rule16Attempts(Employer employer) {
        return employer.getAttempts() >= 28;
    }

    /** EMPLOY_17: ratePercent > 5.73. */
    boolean rule17RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("5.73")) > 0;
    }

    /** EMPLOY_18: term < 14. */
    boolean rule18Term(Employer employer) {
        return employer.getTerm() < 14;
    }

    /** EMPLOY_19: amount < 10000. */
    boolean rule19Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EMPLOY_20: limitAmount >= 5000. */
    boolean rule20LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EMPLOY_21: priority < 17. */
    boolean rule21Priority(Employer employer) {
        return employer.getPriority() < 17;
    }

    /** EMPLOY_22: score > 20. */
    boolean rule22Score(Employer employer) {
        return employer.getScore() > 20;
    }

    /** EMPLOY_23: feeAmount >= 25000. */
    boolean rule23FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EMPLOY_24: attempts < 4. */
    boolean rule24Attempts(Employer employer) {
        return employer.getAttempts() < 4;
    }

    /** EMPLOY_25: ratePercent < 28.71. */
    boolean rule25RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("28.71")) < 0;
    }

    /** EMPLOY_26: term >= 8. */
    boolean rule26Term(Employer employer) {
        return employer.getTerm() >= 8;
    }

    /** EMPLOY_27: amount > 250. */
    boolean rule27Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EMPLOY_28: limitAmount >= 1000. */
    boolean rule28LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EMPLOY_29: priority >= 5. */
    boolean rule29Priority(Employer employer) {
        return employer.getPriority() >= 5;
    }

    /** EMPLOY_30: score >= 27. */
    boolean rule30Score(Employer employer) {
        return employer.getScore() >= 27;
    }

    /** EMPLOY_31: feeAmount >= 250. */
    boolean rule31FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EMPLOY_32: attempts < 2. */
    boolean rule32Attempts(Employer employer) {
        return employer.getAttempts() < 2;
    }

    /** EMPLOY_33: ratePercent < 9.87. */
    boolean rule33RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("9.87")) < 0;
    }

    /** EMPLOY_34: term < 26. */
    boolean rule34Term(Employer employer) {
        return employer.getTerm() < 26;
    }

    /** EMPLOY_35: amount >= 2500. */
    boolean rule35Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EMPLOY_36: limitAmount >= 10000. */
    boolean rule36LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EMPLOY_37: priority > 3. */
    boolean rule37Priority(Employer employer) {
        return employer.getPriority() > 3;
    }

    /** EMPLOY_38: score < 10. */
    boolean rule38Score(Employer employer) {
        return employer.getScore() < 10;
    }

    /** EMPLOY_39: feeAmount >= 25000. */
    boolean rule39FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EMPLOY_40: attempts >= 8. */
    boolean rule40Attempts(Employer employer) {
        return employer.getAttempts() >= 8;
    }

    /** EMPLOY_41: ratePercent >= 27.17. */
    boolean rule41RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("27.17")) >= 0;
    }

    /** EMPLOY_42: term > 16. */
    boolean rule42Term(Employer employer) {
        return employer.getTerm() > 16;
    }

    /** EMPLOY_43: amount < 25000. */
    boolean rule43Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EMPLOY_44: limitAmount < 10000. */
    boolean rule44LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EMPLOY_45: priority >= 24. */
    boolean rule45Priority(Employer employer) {
        return employer.getPriority() >= 24;
    }

    /** EMPLOY_46: score > 4. */
    boolean rule46Score(Employer employer) {
        return employer.getScore() > 4;
    }

    /** EMPLOY_47: feeAmount < 1000. */
    boolean rule47FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** EMPLOY_48: attempts < 5. */
    boolean rule48Attempts(Employer employer) {
        return employer.getAttempts() < 5;
    }

    /** EMPLOY_49: ratePercent < 3.61. */
    boolean rule49RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("3.61")) < 0;
    }

    /** EMPLOY_50: term < 5. */
    boolean rule50Term(Employer employer) {
        return employer.getTerm() < 5;
    }

    /** EMPLOY_51: amount < 5000. */
    boolean rule51Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EMPLOY_52: limitAmount >= 5000. */
    boolean rule52LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EMPLOY_53: priority >= 33. */
    boolean rule53Priority(Employer employer) {
        return employer.getPriority() >= 33;
    }

    /** EMPLOY_54: score > 34. */
    boolean rule54Score(Employer employer) {
        return employer.getScore() > 34;
    }

    /** EMPLOY_55: feeAmount < 5000. */
    boolean rule55FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EMPLOY_56: attempts > 3. */
    boolean rule56Attempts(Employer employer) {
        return employer.getAttempts() > 3;
    }

    /** EMPLOY_57: ratePercent >= 26.84. */
    boolean rule57RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("26.84")) >= 0;
    }

    /** EMPLOY_58: term >= 19. */
    boolean rule58Term(Employer employer) {
        return employer.getTerm() >= 19;
    }

    /** EMPLOY_59: amount < 1000. */
    boolean rule59Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** EMPLOY_60: limitAmount >= 10000. */
    boolean rule60LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EMPLOY_61: priority > 17. */
    boolean rule61Priority(Employer employer) {
        return employer.getPriority() > 17;
    }

    /** EMPLOY_62: score < 3. */
    boolean rule62Score(Employer employer) {
        return employer.getScore() < 3;
    }

    /** EMPLOY_63: feeAmount >= 1000. */
    boolean rule63FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EMPLOY_64: attempts >= 26. */
    boolean rule64Attempts(Employer employer) {
        return employer.getAttempts() >= 26;
    }

    /** EMPLOY_65: ratePercent < 21.8. */
    boolean rule65RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("21.8")) < 0;
    }

    /** EMPLOY_66: term < 32. */
    boolean rule66Term(Employer employer) {
        return employer.getTerm() < 32;
    }

    /** EMPLOY_67: amount >= 250. */
    boolean rule67Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EMPLOY_68: limitAmount > 2500. */
    boolean rule68LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EMPLOY_69: priority >= 18. */
    boolean rule69Priority(Employer employer) {
        return employer.getPriority() >= 18;
    }

    /** EMPLOY_70: score < 5. */
    boolean rule70Score(Employer employer) {
        return employer.getScore() < 5;
    }

    /** EMPLOY_71: feeAmount >= 1000. */
    boolean rule71FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EMPLOY_72: attempts >= 31. */
    boolean rule72Attempts(Employer employer) {
        return employer.getAttempts() >= 31;
    }

    /** EMPLOY_73: ratePercent >= 7.23. */
    boolean rule73RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("7.23")) >= 0;
    }

    /** EMPLOY_74: term > 32. */
    boolean rule74Term(Employer employer) {
        return employer.getTerm() > 32;
    }

    /** EMPLOY_75: amount >= 25000. */
    boolean rule75Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EMPLOY_76: limitAmount > 2500. */
    boolean rule76LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EMPLOY_77: priority < 7. */
    boolean rule77Priority(Employer employer) {
        return employer.getPriority() < 7;
    }

    /** EMPLOY_78: score >= 35. */
    boolean rule78Score(Employer employer) {
        return employer.getScore() >= 35;
    }

    /** EMPLOY_79: feeAmount >= 10000. */
    boolean rule79FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EMPLOY_80: attempts >= 4. */
    boolean rule80Attempts(Employer employer) {
        return employer.getAttempts() >= 4;
    }

    /** EMPLOY_81: ratePercent > 7.34. */
    boolean rule81RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("7.34")) > 0;
    }

    /** EMPLOY_82: term >= 26. */
    boolean rule82Term(Employer employer) {
        return employer.getTerm() >= 26;
    }

    /** EMPLOY_83: amount > 250. */
    boolean rule83Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EMPLOY_84: limitAmount >= 2500. */
    boolean rule84LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EMPLOY_85: priority >= 6. */
    boolean rule85Priority(Employer employer) {
        return employer.getPriority() >= 6;
    }

    /** EMPLOY_86: score < 23. */
    boolean rule86Score(Employer employer) {
        return employer.getScore() < 23;
    }

    /** EMPLOY_87: feeAmount > 5000. */
    boolean rule87FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EMPLOY_88: attempts > 2. */
    boolean rule88Attempts(Employer employer) {
        return employer.getAttempts() > 2;
    }

    /** EMPLOY_89: ratePercent >= 22.78. */
    boolean rule89RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("22.78")) >= 0;
    }

    /** EMPLOY_90: term >= 12. */
    boolean rule90Term(Employer employer) {
        return employer.getTerm() >= 12;
    }

    /** EMPLOY_91: amount >= 2500. */
    boolean rule91Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EMPLOY_92: limitAmount >= 250. */
    boolean rule92LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EMPLOY_93: priority > 2. */
    boolean rule93Priority(Employer employer) {
        return employer.getPriority() > 2;
    }

    /** EMPLOY_94: score >= 2. */
    boolean rule94Score(Employer employer) {
        return employer.getScore() >= 2;
    }

    /** EMPLOY_95: feeAmount >= 1000. */
    boolean rule95FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EMPLOY_96: attempts >= 22. */
    boolean rule96Attempts(Employer employer) {
        return employer.getAttempts() >= 22;
    }

    /** EMPLOY_97: ratePercent < 8.78. */
    boolean rule97RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("8.78")) < 0;
    }

    /** EMPLOY_98: term < 13. */
    boolean rule98Term(Employer employer) {
        return employer.getTerm() < 13;
    }
}

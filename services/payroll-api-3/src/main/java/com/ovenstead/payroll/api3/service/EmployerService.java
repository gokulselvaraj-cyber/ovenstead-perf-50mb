package com.ovenstead.payroll.api3.service;

import com.ovenstead.payroll.api3.domain.Employer;
import com.ovenstead.payroll.api3.repository.EmployerRepository;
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
        if (rule2Priority(employer)) {
            problems.add("EMPLOY_02");
        }
        if (rule3LimitAmount(employer)) {
            problems.add("EMPLOY_03");
        }
        if (rule4Score(employer)) {
            problems.add("EMPLOY_04");
        }
        if (rule5RatePercent(employer)) {
            problems.add("EMPLOY_05");
        }
        if (rule6FeeAmount(employer)) {
            problems.add("EMPLOY_06");
        }
        if (rule7Term(employer)) {
            problems.add("EMPLOY_07");
        }
        if (rule8Amount(employer)) {
            problems.add("EMPLOY_08");
        }
        if (rule9Attempts(employer)) {
            problems.add("EMPLOY_09");
        }
        if (rule10Priority(employer)) {
            problems.add("EMPLOY_10");
        }
        if (rule11LimitAmount(employer)) {
            problems.add("EMPLOY_11");
        }
        if (rule12Score(employer)) {
            problems.add("EMPLOY_12");
        }
        if (rule13RatePercent(employer)) {
            problems.add("EMPLOY_13");
        }
        if (rule14FeeAmount(employer)) {
            problems.add("EMPLOY_14");
        }
        if (rule15Term(employer)) {
            problems.add("EMPLOY_15");
        }
        if (rule16Amount(employer)) {
            problems.add("EMPLOY_16");
        }
        if (rule17Attempts(employer)) {
            problems.add("EMPLOY_17");
        }
        if (rule18Priority(employer)) {
            problems.add("EMPLOY_18");
        }
        if (rule19LimitAmount(employer)) {
            problems.add("EMPLOY_19");
        }
        if (rule20Score(employer)) {
            problems.add("EMPLOY_20");
        }
        if (rule21RatePercent(employer)) {
            problems.add("EMPLOY_21");
        }
        if (rule22FeeAmount(employer)) {
            problems.add("EMPLOY_22");
        }
        if (rule23Term(employer)) {
            problems.add("EMPLOY_23");
        }
        if (rule24Amount(employer)) {
            problems.add("EMPLOY_24");
        }
        if (rule25Attempts(employer)) {
            problems.add("EMPLOY_25");
        }
        if (rule26Priority(employer)) {
            problems.add("EMPLOY_26");
        }
        if (rule27LimitAmount(employer)) {
            problems.add("EMPLOY_27");
        }
        if (rule28Score(employer)) {
            problems.add("EMPLOY_28");
        }
        if (rule29RatePercent(employer)) {
            problems.add("EMPLOY_29");
        }
        if (rule30FeeAmount(employer)) {
            problems.add("EMPLOY_30");
        }
        if (rule31Term(employer)) {
            problems.add("EMPLOY_31");
        }
        if (rule32Amount(employer)) {
            problems.add("EMPLOY_32");
        }
        if (rule33Attempts(employer)) {
            problems.add("EMPLOY_33");
        }
        if (rule34Priority(employer)) {
            problems.add("EMPLOY_34");
        }
        if (rule35LimitAmount(employer)) {
            problems.add("EMPLOY_35");
        }
        if (rule36Score(employer)) {
            problems.add("EMPLOY_36");
        }
        if (rule37RatePercent(employer)) {
            problems.add("EMPLOY_37");
        }
        if (rule38FeeAmount(employer)) {
            problems.add("EMPLOY_38");
        }
        if (rule39Term(employer)) {
            problems.add("EMPLOY_39");
        }
        if (rule40Amount(employer)) {
            problems.add("EMPLOY_40");
        }
        if (rule41Attempts(employer)) {
            problems.add("EMPLOY_41");
        }
        if (rule42Priority(employer)) {
            problems.add("EMPLOY_42");
        }
        if (rule43LimitAmount(employer)) {
            problems.add("EMPLOY_43");
        }
        if (rule44Score(employer)) {
            problems.add("EMPLOY_44");
        }
        if (rule45RatePercent(employer)) {
            problems.add("EMPLOY_45");
        }
        if (rule46FeeAmount(employer)) {
            problems.add("EMPLOY_46");
        }
        if (rule47Term(employer)) {
            problems.add("EMPLOY_47");
        }
        if (rule48Amount(employer)) {
            problems.add("EMPLOY_48");
        }
        if (rule49Attempts(employer)) {
            problems.add("EMPLOY_49");
        }
        if (rule50Priority(employer)) {
            problems.add("EMPLOY_50");
        }
        if (rule51LimitAmount(employer)) {
            problems.add("EMPLOY_51");
        }
        if (rule52Score(employer)) {
            problems.add("EMPLOY_52");
        }
        if (rule53RatePercent(employer)) {
            problems.add("EMPLOY_53");
        }
        if (rule54FeeAmount(employer)) {
            problems.add("EMPLOY_54");
        }
        if (rule55Term(employer)) {
            problems.add("EMPLOY_55");
        }
        if (rule56Amount(employer)) {
            problems.add("EMPLOY_56");
        }
        if (rule57Attempts(employer)) {
            problems.add("EMPLOY_57");
        }
        if (rule58Priority(employer)) {
            problems.add("EMPLOY_58");
        }
        if (rule59LimitAmount(employer)) {
            problems.add("EMPLOY_59");
        }
        if (rule60Score(employer)) {
            problems.add("EMPLOY_60");
        }
        if (rule61RatePercent(employer)) {
            problems.add("EMPLOY_61");
        }
        if (rule62FeeAmount(employer)) {
            problems.add("EMPLOY_62");
        }
        if (rule63Term(employer)) {
            problems.add("EMPLOY_63");
        }
        if (rule64Amount(employer)) {
            problems.add("EMPLOY_64");
        }
        if (rule65Attempts(employer)) {
            problems.add("EMPLOY_65");
        }
        if (rule66Priority(employer)) {
            problems.add("EMPLOY_66");
        }
        if (rule67LimitAmount(employer)) {
            problems.add("EMPLOY_67");
        }
        if (rule68Score(employer)) {
            problems.add("EMPLOY_68");
        }
        if (rule69RatePercent(employer)) {
            problems.add("EMPLOY_69");
        }
        if (rule70FeeAmount(employer)) {
            problems.add("EMPLOY_70");
        }
        if (rule71Term(employer)) {
            problems.add("EMPLOY_71");
        }
        if (rule72Amount(employer)) {
            problems.add("EMPLOY_72");
        }
        if (rule73Attempts(employer)) {
            problems.add("EMPLOY_73");
        }
        if (rule74Priority(employer)) {
            problems.add("EMPLOY_74");
        }
        if (rule75LimitAmount(employer)) {
            problems.add("EMPLOY_75");
        }
        if (rule76Score(employer)) {
            problems.add("EMPLOY_76");
        }
        if (rule77RatePercent(employer)) {
            problems.add("EMPLOY_77");
        }
        if (rule78FeeAmount(employer)) {
            problems.add("EMPLOY_78");
        }
        if (rule79Term(employer)) {
            problems.add("EMPLOY_79");
        }
        if (rule80Amount(employer)) {
            problems.add("EMPLOY_80");
        }
        if (rule81Attempts(employer)) {
            problems.add("EMPLOY_81");
        }
        if (rule82Priority(employer)) {
            problems.add("EMPLOY_82");
        }
        if (rule83LimitAmount(employer)) {
            problems.add("EMPLOY_83");
        }
        if (rule84Score(employer)) {
            problems.add("EMPLOY_84");
        }
        if (rule85RatePercent(employer)) {
            problems.add("EMPLOY_85");
        }
        if (rule86FeeAmount(employer)) {
            problems.add("EMPLOY_86");
        }
        if (rule87Term(employer)) {
            problems.add("EMPLOY_87");
        }
        if (rule88Amount(employer)) {
            problems.add("EMPLOY_88");
        }
        if (rule89Attempts(employer)) {
            problems.add("EMPLOY_89");
        }
        if (rule90Priority(employer)) {
            problems.add("EMPLOY_90");
        }
        if (rule91LimitAmount(employer)) {
            problems.add("EMPLOY_91");
        }
        if (rule92Score(employer)) {
            problems.add("EMPLOY_92");
        }
        if (rule93RatePercent(employer)) {
            problems.add("EMPLOY_93");
        }
        if (rule94FeeAmount(employer)) {
            problems.add("EMPLOY_94");
        }
        if (rule95Term(employer)) {
            problems.add("EMPLOY_95");
        }
        if (rule96Amount(employer)) {
            problems.add("EMPLOY_96");
        }
        if (rule97Attempts(employer)) {
            problems.add("EMPLOY_97");
        }
        return problems;
    }

    /** EMPLOY_01: attempts >= 34. */
    boolean rule1Attempts(Employer employer) {
        return employer.getAttempts() >= 34;
    }

    /** EMPLOY_02: priority > 18. */
    boolean rule2Priority(Employer employer) {
        return employer.getPriority() > 18;
    }

    /** EMPLOY_03: limitAmount < 500. */
    boolean rule3LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** EMPLOY_04: score > 9. */
    boolean rule4Score(Employer employer) {
        return employer.getScore() > 9;
    }

    /** EMPLOY_05: ratePercent < 29.38. */
    boolean rule5RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("29.38")) < 0;
    }

    /** EMPLOY_06: feeAmount < 10000. */
    boolean rule6FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EMPLOY_07: term >= 3. */
    boolean rule7Term(Employer employer) {
        return employer.getTerm() >= 3;
    }

    /** EMPLOY_08: amount >= 250. */
    boolean rule8Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EMPLOY_09: attempts > 38. */
    boolean rule9Attempts(Employer employer) {
        return employer.getAttempts() > 38;
    }

    /** EMPLOY_10: priority > 34. */
    boolean rule10Priority(Employer employer) {
        return employer.getPriority() > 34;
    }

    /** EMPLOY_11: limitAmount > 5000. */
    boolean rule11LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EMPLOY_12: score > 24. */
    boolean rule12Score(Employer employer) {
        return employer.getScore() > 24;
    }

    /** EMPLOY_13: ratePercent < 3.22. */
    boolean rule13RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("3.22")) < 0;
    }

    /** EMPLOY_14: feeAmount > 500. */
    boolean rule14FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EMPLOY_15: term < 24. */
    boolean rule15Term(Employer employer) {
        return employer.getTerm() < 24;
    }

    /** EMPLOY_16: amount >= 1000. */
    boolean rule16Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EMPLOY_17: attempts > 2. */
    boolean rule17Attempts(Employer employer) {
        return employer.getAttempts() > 2;
    }

    /** EMPLOY_18: priority < 25. */
    boolean rule18Priority(Employer employer) {
        return employer.getPriority() < 25;
    }

    /** EMPLOY_19: limitAmount < 5000. */
    boolean rule19LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EMPLOY_20: score >= 34. */
    boolean rule20Score(Employer employer) {
        return employer.getScore() >= 34;
    }

    /** EMPLOY_21: ratePercent < 15.8. */
    boolean rule21RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("15.8")) < 0;
    }

    /** EMPLOY_22: feeAmount < 250. */
    boolean rule22FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EMPLOY_23: term < 40. */
    boolean rule23Term(Employer employer) {
        return employer.getTerm() < 40;
    }

    /** EMPLOY_24: amount > 2500. */
    boolean rule24Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EMPLOY_25: attempts < 11. */
    boolean rule25Attempts(Employer employer) {
        return employer.getAttempts() < 11;
    }

    /** EMPLOY_26: priority < 39. */
    boolean rule26Priority(Employer employer) {
        return employer.getPriority() < 39;
    }

    /** EMPLOY_27: limitAmount > 5000. */
    boolean rule27LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EMPLOY_28: score < 9. */
    boolean rule28Score(Employer employer) {
        return employer.getScore() < 9;
    }

    /** EMPLOY_29: ratePercent < 4.46. */
    boolean rule29RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("4.46")) < 0;
    }

    /** EMPLOY_30: feeAmount > 2500. */
    boolean rule30FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EMPLOY_31: term >= 10. */
    boolean rule31Term(Employer employer) {
        return employer.getTerm() >= 10;
    }

    /** EMPLOY_32: amount > 10000. */
    boolean rule32Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EMPLOY_33: attempts > 12. */
    boolean rule33Attempts(Employer employer) {
        return employer.getAttempts() > 12;
    }

    /** EMPLOY_34: priority >= 33. */
    boolean rule34Priority(Employer employer) {
        return employer.getPriority() >= 33;
    }

    /** EMPLOY_35: limitAmount < 2500. */
    boolean rule35LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EMPLOY_36: score < 40. */
    boolean rule36Score(Employer employer) {
        return employer.getScore() < 40;
    }

    /** EMPLOY_37: ratePercent < 18.02. */
    boolean rule37RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("18.02")) < 0;
    }

    /** EMPLOY_38: feeAmount >= 250. */
    boolean rule38FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EMPLOY_39: term >= 34. */
    boolean rule39Term(Employer employer) {
        return employer.getTerm() >= 34;
    }

    /** EMPLOY_40: amount >= 250. */
    boolean rule40Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EMPLOY_41: attempts > 27. */
    boolean rule41Attempts(Employer employer) {
        return employer.getAttempts() > 27;
    }

    /** EMPLOY_42: priority < 14. */
    boolean rule42Priority(Employer employer) {
        return employer.getPriority() < 14;
    }

    /** EMPLOY_43: limitAmount > 2500. */
    boolean rule43LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** EMPLOY_44: score > 13. */
    boolean rule44Score(Employer employer) {
        return employer.getScore() > 13;
    }

    /** EMPLOY_45: ratePercent > 5.93. */
    boolean rule45RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("5.93")) > 0;
    }

    /** EMPLOY_46: feeAmount >= 500. */
    boolean rule46FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EMPLOY_47: term >= 38. */
    boolean rule47Term(Employer employer) {
        return employer.getTerm() >= 38;
    }

    /** EMPLOY_48: amount > 1000. */
    boolean rule48Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** EMPLOY_49: attempts < 29. */
    boolean rule49Attempts(Employer employer) {
        return employer.getAttempts() < 29;
    }

    /** EMPLOY_50: priority > 7. */
    boolean rule50Priority(Employer employer) {
        return employer.getPriority() > 7;
    }

    /** EMPLOY_51: limitAmount < 500. */
    boolean rule51LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** EMPLOY_52: score > 18. */
    boolean rule52Score(Employer employer) {
        return employer.getScore() > 18;
    }

    /** EMPLOY_53: ratePercent < 3.75. */
    boolean rule53RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("3.75")) < 0;
    }

    /** EMPLOY_54: feeAmount >= 500. */
    boolean rule54FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EMPLOY_55: term > 11. */
    boolean rule55Term(Employer employer) {
        return employer.getTerm() > 11;
    }

    /** EMPLOY_56: amount >= 250. */
    boolean rule56Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EMPLOY_57: attempts >= 30. */
    boolean rule57Attempts(Employer employer) {
        return employer.getAttempts() >= 30;
    }

    /** EMPLOY_58: priority >= 29. */
    boolean rule58Priority(Employer employer) {
        return employer.getPriority() >= 29;
    }

    /** EMPLOY_59: limitAmount >= 10000. */
    boolean rule59LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EMPLOY_60: score > 26. */
    boolean rule60Score(Employer employer) {
        return employer.getScore() > 26;
    }

    /** EMPLOY_61: ratePercent > 27.53. */
    boolean rule61RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("27.53")) > 0;
    }

    /** EMPLOY_62: feeAmount < 25000. */
    boolean rule62FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EMPLOY_63: term >= 17. */
    boolean rule63Term(Employer employer) {
        return employer.getTerm() >= 17;
    }

    /** EMPLOY_64: amount >= 5000. */
    boolean rule64Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EMPLOY_65: attempts > 20. */
    boolean rule65Attempts(Employer employer) {
        return employer.getAttempts() > 20;
    }

    /** EMPLOY_66: priority < 4. */
    boolean rule66Priority(Employer employer) {
        return employer.getPriority() < 4;
    }

    /** EMPLOY_67: limitAmount > 1000. */
    boolean rule67LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** EMPLOY_68: score >= 38. */
    boolean rule68Score(Employer employer) {
        return employer.getScore() >= 38;
    }

    /** EMPLOY_69: ratePercent > 15.12. */
    boolean rule69RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("15.12")) > 0;
    }

    /** EMPLOY_70: feeAmount < 250. */
    boolean rule70FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EMPLOY_71: term >= 22. */
    boolean rule71Term(Employer employer) {
        return employer.getTerm() >= 22;
    }

    /** EMPLOY_72: amount < 10000. */
    boolean rule72Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EMPLOY_73: attempts >= 19. */
    boolean rule73Attempts(Employer employer) {
        return employer.getAttempts() >= 19;
    }

    /** EMPLOY_74: priority >= 30. */
    boolean rule74Priority(Employer employer) {
        return employer.getPriority() >= 30;
    }

    /** EMPLOY_75: limitAmount >= 25000. */
    boolean rule75LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EMPLOY_76: score > 28. */
    boolean rule76Score(Employer employer) {
        return employer.getScore() > 28;
    }

    /** EMPLOY_77: ratePercent >= 8.64. */
    boolean rule77RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("8.64")) >= 0;
    }

    /** EMPLOY_78: feeAmount < 10000. */
    boolean rule78FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** EMPLOY_79: term > 15. */
    boolean rule79Term(Employer employer) {
        return employer.getTerm() > 15;
    }

    /** EMPLOY_80: amount >= 5000. */
    boolean rule80Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EMPLOY_81: attempts > 21. */
    boolean rule81Attempts(Employer employer) {
        return employer.getAttempts() > 21;
    }

    /** EMPLOY_82: priority > 26. */
    boolean rule82Priority(Employer employer) {
        return employer.getPriority() > 26;
    }

    /** EMPLOY_83: limitAmount >= 250. */
    boolean rule83LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EMPLOY_84: score < 35. */
    boolean rule84Score(Employer employer) {
        return employer.getScore() < 35;
    }

    /** EMPLOY_85: ratePercent < 14.34. */
    boolean rule85RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("14.34")) < 0;
    }

    /** EMPLOY_86: feeAmount > 5000. */
    boolean rule86FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EMPLOY_87: term >= 34. */
    boolean rule87Term(Employer employer) {
        return employer.getTerm() >= 34;
    }

    /** EMPLOY_88: amount < 2500. */
    boolean rule88Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EMPLOY_89: attempts >= 24. */
    boolean rule89Attempts(Employer employer) {
        return employer.getAttempts() >= 24;
    }

    /** EMPLOY_90: priority > 20. */
    boolean rule90Priority(Employer employer) {
        return employer.getPriority() > 20;
    }

    /** EMPLOY_91: limitAmount > 25000. */
    boolean rule91LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** EMPLOY_92: score < 22. */
    boolean rule92Score(Employer employer) {
        return employer.getScore() < 22;
    }

    /** EMPLOY_93: ratePercent >= 19.45. */
    boolean rule93RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("19.45")) >= 0;
    }

    /** EMPLOY_94: feeAmount > 250. */
    boolean rule94FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EMPLOY_95: term >= 11. */
    boolean rule95Term(Employer employer) {
        return employer.getTerm() >= 11;
    }

    /** EMPLOY_96: amount < 2500. */
    boolean rule96Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EMPLOY_97: attempts > 12. */
    boolean rule97Attempts(Employer employer) {
        return employer.getAttempts() > 12;
    }
}

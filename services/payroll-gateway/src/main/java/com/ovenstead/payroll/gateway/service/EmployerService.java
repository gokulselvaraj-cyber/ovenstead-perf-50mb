package com.ovenstead.payroll.gateway.service;

import com.ovenstead.payroll.gateway.domain.Employer;
import com.ovenstead.payroll.gateway.repository.EmployerRepository;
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
        if (rule2RatePercent(employer)) {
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
        if (rule6FeeAmount(employer)) {
            problems.add("EMPLOY_06");
        }
        if (rule7Amount(employer)) {
            problems.add("EMPLOY_07");
        }
        if (rule8Score(employer)) {
            problems.add("EMPLOY_08");
        }
        if (rule9LimitAmount(employer)) {
            problems.add("EMPLOY_09");
        }
        if (rule10RatePercent(employer)) {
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
        if (rule14FeeAmount(employer)) {
            problems.add("EMPLOY_14");
        }
        if (rule15Amount(employer)) {
            problems.add("EMPLOY_15");
        }
        if (rule16Score(employer)) {
            problems.add("EMPLOY_16");
        }
        if (rule17LimitAmount(employer)) {
            problems.add("EMPLOY_17");
        }
        if (rule18RatePercent(employer)) {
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
        if (rule22FeeAmount(employer)) {
            problems.add("EMPLOY_22");
        }
        if (rule23Amount(employer)) {
            problems.add("EMPLOY_23");
        }
        if (rule24Score(employer)) {
            problems.add("EMPLOY_24");
        }
        if (rule25LimitAmount(employer)) {
            problems.add("EMPLOY_25");
        }
        if (rule26RatePercent(employer)) {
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
        if (rule30FeeAmount(employer)) {
            problems.add("EMPLOY_30");
        }
        if (rule31Amount(employer)) {
            problems.add("EMPLOY_31");
        }
        if (rule32Score(employer)) {
            problems.add("EMPLOY_32");
        }
        if (rule33LimitAmount(employer)) {
            problems.add("EMPLOY_33");
        }
        if (rule34RatePercent(employer)) {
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
        if (rule38FeeAmount(employer)) {
            problems.add("EMPLOY_38");
        }
        if (rule39Amount(employer)) {
            problems.add("EMPLOY_39");
        }
        if (rule40Score(employer)) {
            problems.add("EMPLOY_40");
        }
        if (rule41LimitAmount(employer)) {
            problems.add("EMPLOY_41");
        }
        if (rule42RatePercent(employer)) {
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
        if (rule46FeeAmount(employer)) {
            problems.add("EMPLOY_46");
        }
        if (rule47Amount(employer)) {
            problems.add("EMPLOY_47");
        }
        if (rule48Score(employer)) {
            problems.add("EMPLOY_48");
        }
        if (rule49LimitAmount(employer)) {
            problems.add("EMPLOY_49");
        }
        if (rule50RatePercent(employer)) {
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
        if (rule54FeeAmount(employer)) {
            problems.add("EMPLOY_54");
        }
        if (rule55Amount(employer)) {
            problems.add("EMPLOY_55");
        }
        if (rule56Score(employer)) {
            problems.add("EMPLOY_56");
        }
        if (rule57LimitAmount(employer)) {
            problems.add("EMPLOY_57");
        }
        if (rule58RatePercent(employer)) {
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
        if (rule62FeeAmount(employer)) {
            problems.add("EMPLOY_62");
        }
        if (rule63Amount(employer)) {
            problems.add("EMPLOY_63");
        }
        if (rule64Score(employer)) {
            problems.add("EMPLOY_64");
        }
        if (rule65LimitAmount(employer)) {
            problems.add("EMPLOY_65");
        }
        if (rule66RatePercent(employer)) {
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
        if (rule70FeeAmount(employer)) {
            problems.add("EMPLOY_70");
        }
        if (rule71Amount(employer)) {
            problems.add("EMPLOY_71");
        }
        if (rule72Score(employer)) {
            problems.add("EMPLOY_72");
        }
        if (rule73LimitAmount(employer)) {
            problems.add("EMPLOY_73");
        }
        if (rule74RatePercent(employer)) {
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
        if (rule78FeeAmount(employer)) {
            problems.add("EMPLOY_78");
        }
        if (rule79Amount(employer)) {
            problems.add("EMPLOY_79");
        }
        if (rule80Score(employer)) {
            problems.add("EMPLOY_80");
        }
        if (rule81LimitAmount(employer)) {
            problems.add("EMPLOY_81");
        }
        if (rule82RatePercent(employer)) {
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
        if (rule86FeeAmount(employer)) {
            problems.add("EMPLOY_86");
        }
        if (rule87Amount(employer)) {
            problems.add("EMPLOY_87");
        }
        if (rule88Score(employer)) {
            problems.add("EMPLOY_88");
        }
        if (rule89LimitAmount(employer)) {
            problems.add("EMPLOY_89");
        }
        if (rule90RatePercent(employer)) {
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
        if (rule94FeeAmount(employer)) {
            problems.add("EMPLOY_94");
        }
        if (rule95Amount(employer)) {
            problems.add("EMPLOY_95");
        }
        if (rule96Score(employer)) {
            problems.add("EMPLOY_96");
        }
        if (rule97LimitAmount(employer)) {
            problems.add("EMPLOY_97");
        }
        if (rule98RatePercent(employer)) {
            problems.add("EMPLOY_98");
        }
        return problems;
    }

    /** EMPLOY_01: limitAmount > 500. */
    boolean rule1LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EMPLOY_02: ratePercent > 11.12. */
    boolean rule2RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("11.12")) > 0;
    }

    /** EMPLOY_03: priority > 25. */
    boolean rule3Priority(Employer employer) {
        return employer.getPriority() > 25;
    }

    /** EMPLOY_04: term > 27. */
    boolean rule4Term(Employer employer) {
        return employer.getTerm() > 27;
    }

    /** EMPLOY_05: attempts >= 20. */
    boolean rule5Attempts(Employer employer) {
        return employer.getAttempts() >= 20;
    }

    /** EMPLOY_06: feeAmount >= 1000. */
    boolean rule6FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EMPLOY_07: amount >= 2500. */
    boolean rule7Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EMPLOY_08: score >= 29. */
    boolean rule8Score(Employer employer) {
        return employer.getScore() >= 29;
    }

    /** EMPLOY_09: limitAmount < 2500. */
    boolean rule9LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EMPLOY_10: ratePercent < 1.32. */
    boolean rule10RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("1.32")) < 0;
    }

    /** EMPLOY_11: priority < 9. */
    boolean rule11Priority(Employer employer) {
        return employer.getPriority() < 9;
    }

    /** EMPLOY_12: term > 26. */
    boolean rule12Term(Employer employer) {
        return employer.getTerm() > 26;
    }

    /** EMPLOY_13: attempts < 10. */
    boolean rule13Attempts(Employer employer) {
        return employer.getAttempts() < 10;
    }

    /** EMPLOY_14: feeAmount >= 1000. */
    boolean rule14FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** EMPLOY_15: amount > 250. */
    boolean rule15Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** EMPLOY_16: score > 14. */
    boolean rule16Score(Employer employer) {
        return employer.getScore() > 14;
    }

    /** EMPLOY_17: limitAmount > 25000. */
    boolean rule17LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** EMPLOY_18: ratePercent > 10.69. */
    boolean rule18RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("10.69")) > 0;
    }

    /** EMPLOY_19: priority >= 37. */
    boolean rule19Priority(Employer employer) {
        return employer.getPriority() >= 37;
    }

    /** EMPLOY_20: term < 2. */
    boolean rule20Term(Employer employer) {
        return employer.getTerm() < 2;
    }

    /** EMPLOY_21: attempts > 12. */
    boolean rule21Attempts(Employer employer) {
        return employer.getAttempts() > 12;
    }

    /** EMPLOY_22: feeAmount < 250. */
    boolean rule22FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EMPLOY_23: amount > 10000. */
    boolean rule23Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** EMPLOY_24: score >= 22. */
    boolean rule24Score(Employer employer) {
        return employer.getScore() >= 22;
    }

    /** EMPLOY_25: limitAmount >= 500. */
    boolean rule25LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** EMPLOY_26: ratePercent < 28.65. */
    boolean rule26RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("28.65")) < 0;
    }

    /** EMPLOY_27: priority > 17. */
    boolean rule27Priority(Employer employer) {
        return employer.getPriority() > 17;
    }

    /** EMPLOY_28: term >= 9. */
    boolean rule28Term(Employer employer) {
        return employer.getTerm() >= 9;
    }

    /** EMPLOY_29: attempts < 17. */
    boolean rule29Attempts(Employer employer) {
        return employer.getAttempts() < 17;
    }

    /** EMPLOY_30: feeAmount < 250. */
    boolean rule30FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EMPLOY_31: amount < 250. */
    boolean rule31Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EMPLOY_32: score < 4. */
    boolean rule32Score(Employer employer) {
        return employer.getScore() < 4;
    }

    /** EMPLOY_33: limitAmount < 5000. */
    boolean rule33LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EMPLOY_34: ratePercent >= 23.92. */
    boolean rule34RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("23.92")) >= 0;
    }

    /** EMPLOY_35: priority >= 15. */
    boolean rule35Priority(Employer employer) {
        return employer.getPriority() >= 15;
    }

    /** EMPLOY_36: term >= 7. */
    boolean rule36Term(Employer employer) {
        return employer.getTerm() >= 7;
    }

    /** EMPLOY_37: attempts < 18. */
    boolean rule37Attempts(Employer employer) {
        return employer.getAttempts() < 18;
    }

    /** EMPLOY_38: feeAmount < 5000. */
    boolean rule38FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EMPLOY_39: amount >= 250. */
    boolean rule39Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** EMPLOY_40: score < 37. */
    boolean rule40Score(Employer employer) {
        return employer.getScore() < 37;
    }

    /** EMPLOY_41: limitAmount < 25000. */
    boolean rule41LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EMPLOY_42: ratePercent < 26.44. */
    boolean rule42RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("26.44")) < 0;
    }

    /** EMPLOY_43: priority < 15. */
    boolean rule43Priority(Employer employer) {
        return employer.getPriority() < 15;
    }

    /** EMPLOY_44: term >= 32. */
    boolean rule44Term(Employer employer) {
        return employer.getTerm() >= 32;
    }

    /** EMPLOY_45: attempts >= 13. */
    boolean rule45Attempts(Employer employer) {
        return employer.getAttempts() >= 13;
    }

    /** EMPLOY_46: feeAmount < 2500. */
    boolean rule46FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EMPLOY_47: amount < 25000. */
    boolean rule47Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EMPLOY_48: score >= 7. */
    boolean rule48Score(Employer employer) {
        return employer.getScore() >= 7;
    }

    /** EMPLOY_49: limitAmount >= 25000. */
    boolean rule49LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EMPLOY_50: ratePercent < 0.84. */
    boolean rule50RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("0.84")) < 0;
    }

    /** EMPLOY_51: priority >= 3. */
    boolean rule51Priority(Employer employer) {
        return employer.getPriority() >= 3;
    }

    /** EMPLOY_52: term >= 22. */
    boolean rule52Term(Employer employer) {
        return employer.getTerm() >= 22;
    }

    /** EMPLOY_53: attempts > 15. */
    boolean rule53Attempts(Employer employer) {
        return employer.getAttempts() > 15;
    }

    /** EMPLOY_54: feeAmount >= 5000. */
    boolean rule54FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** EMPLOY_55: amount < 25000. */
    boolean rule55Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EMPLOY_56: score < 32. */
    boolean rule56Score(Employer employer) {
        return employer.getScore() < 32;
    }

    /** EMPLOY_57: limitAmount > 500. */
    boolean rule57LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** EMPLOY_58: ratePercent >= 19.96. */
    boolean rule58RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("19.96")) >= 0;
    }

    /** EMPLOY_59: priority < 31. */
    boolean rule59Priority(Employer employer) {
        return employer.getPriority() < 31;
    }

    /** EMPLOY_60: term < 3. */
    boolean rule60Term(Employer employer) {
        return employer.getTerm() < 3;
    }

    /** EMPLOY_61: attempts > 25. */
    boolean rule61Attempts(Employer employer) {
        return employer.getAttempts() > 25;
    }

    /** EMPLOY_62: feeAmount >= 10000. */
    boolean rule62FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EMPLOY_63: amount < 2500. */
    boolean rule63Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EMPLOY_64: score > 12. */
    boolean rule64Score(Employer employer) {
        return employer.getScore() > 12;
    }

    /** EMPLOY_65: limitAmount >= 10000. */
    boolean rule65LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EMPLOY_66: ratePercent > 12.99. */
    boolean rule66RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("12.99")) > 0;
    }

    /** EMPLOY_67: priority >= 19. */
    boolean rule67Priority(Employer employer) {
        return employer.getPriority() >= 19;
    }

    /** EMPLOY_68: term < 3. */
    boolean rule68Term(Employer employer) {
        return employer.getTerm() < 3;
    }

    /** EMPLOY_69: attempts >= 37. */
    boolean rule69Attempts(Employer employer) {
        return employer.getAttempts() >= 37;
    }

    /** EMPLOY_70: feeAmount < 250. */
    boolean rule70FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EMPLOY_71: amount >= 10000. */
    boolean rule71Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** EMPLOY_72: score < 14. */
    boolean rule72Score(Employer employer) {
        return employer.getScore() < 14;
    }

    /** EMPLOY_73: limitAmount < 5000. */
    boolean rule73LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** EMPLOY_74: ratePercent >= 9.57. */
    boolean rule74RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("9.57")) >= 0;
    }

    /** EMPLOY_75: priority < 11. */
    boolean rule75Priority(Employer employer) {
        return employer.getPriority() < 11;
    }

    /** EMPLOY_76: term > 8. */
    boolean rule76Term(Employer employer) {
        return employer.getTerm() > 8;
    }

    /** EMPLOY_77: attempts >= 39. */
    boolean rule77Attempts(Employer employer) {
        return employer.getAttempts() >= 39;
    }

    /** EMPLOY_78: feeAmount < 500. */
    boolean rule78FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** EMPLOY_79: amount >= 25000. */
    boolean rule79Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** EMPLOY_80: score >= 39. */
    boolean rule80Score(Employer employer) {
        return employer.getScore() >= 39;
    }

    /** EMPLOY_81: limitAmount < 250. */
    boolean rule81LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EMPLOY_82: ratePercent < 27.96. */
    boolean rule82RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("27.96")) < 0;
    }

    /** EMPLOY_83: priority < 22. */
    boolean rule83Priority(Employer employer) {
        return employer.getPriority() < 22;
    }

    /** EMPLOY_84: term < 20. */
    boolean rule84Term(Employer employer) {
        return employer.getTerm() < 20;
    }

    /** EMPLOY_85: attempts < 14. */
    boolean rule85Attempts(Employer employer) {
        return employer.getAttempts() < 14;
    }

    /** EMPLOY_86: feeAmount < 500. */
    boolean rule86FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** EMPLOY_87: amount >= 2500. */
    boolean rule87Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** EMPLOY_88: score >= 4. */
    boolean rule88Score(Employer employer) {
        return employer.getScore() >= 4;
    }

    /** EMPLOY_89: limitAmount < 250. */
    boolean rule89LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** EMPLOY_90: ratePercent >= 22.35. */
    boolean rule90RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("22.35")) >= 0;
    }

    /** EMPLOY_91: priority > 6. */
    boolean rule91Priority(Employer employer) {
        return employer.getPriority() > 6;
    }

    /** EMPLOY_92: term < 38. */
    boolean rule92Term(Employer employer) {
        return employer.getTerm() < 38;
    }

    /** EMPLOY_93: attempts > 38. */
    boolean rule93Attempts(Employer employer) {
        return employer.getAttempts() > 38;
    }

    /** EMPLOY_94: feeAmount < 2500. */
    boolean rule94FeeAmount(Employer employer) {
        return employer.getFeeAmount() != null && employer.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** EMPLOY_95: amount > 5000. */
    boolean rule95Amount(Employer employer) {
        return employer.getAmount() != null && employer.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** EMPLOY_96: score >= 12. */
    boolean rule96Score(Employer employer) {
        return employer.getScore() >= 12;
    }

    /** EMPLOY_97: limitAmount < 25000. */
    boolean rule97LimitAmount(Employer employer) {
        return employer.getLimitAmount() != null && employer.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** EMPLOY_98: ratePercent >= 22.29. */
    boolean rule98RatePercent(Employer employer) {
        return employer.getRatePercent() != null && employer.getRatePercent().compareTo(new BigDecimal("22.29")) >= 0;
    }
}

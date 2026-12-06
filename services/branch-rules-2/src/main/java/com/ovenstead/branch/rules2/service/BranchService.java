package com.ovenstead.branch.rules2.service;

import com.ovenstead.branch.rules2.domain.Branch;
import com.ovenstead.branch.rules2.repository.BranchRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Branch. Thresholds agreed with the branch product owner. */
public class BranchService {

    private final BranchRepository repository;

    public BranchService(BranchRepository repository) {
        this.repository = repository;
    }

    public Branch create(Branch branch) {
        List<String> problems = validate(branch);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(branch);
    }

    public List<String> validate(Branch branch) {
        List<String> problems = new ArrayList<>();
        if (rule1Attempts(branch)) {
            problems.add("BRANCH_01");
        }
        if (rule2RatePercent(branch)) {
            problems.add("BRANCH_02");
        }
        if (rule3Term(branch)) {
            problems.add("BRANCH_03");
        }
        if (rule4Amount(branch)) {
            problems.add("BRANCH_04");
        }
        if (rule5Score(branch)) {
            problems.add("BRANCH_05");
        }
        if (rule6LimitAmount(branch)) {
            problems.add("BRANCH_06");
        }
        if (rule7Priority(branch)) {
            problems.add("BRANCH_07");
        }
        if (rule8FeeAmount(branch)) {
            problems.add("BRANCH_08");
        }
        if (rule9Attempts(branch)) {
            problems.add("BRANCH_09");
        }
        if (rule10RatePercent(branch)) {
            problems.add("BRANCH_10");
        }
        if (rule11Term(branch)) {
            problems.add("BRANCH_11");
        }
        if (rule12Amount(branch)) {
            problems.add("BRANCH_12");
        }
        if (rule13Score(branch)) {
            problems.add("BRANCH_13");
        }
        if (rule14LimitAmount(branch)) {
            problems.add("BRANCH_14");
        }
        if (rule15Priority(branch)) {
            problems.add("BRANCH_15");
        }
        if (rule16FeeAmount(branch)) {
            problems.add("BRANCH_16");
        }
        if (rule17Attempts(branch)) {
            problems.add("BRANCH_17");
        }
        if (rule18RatePercent(branch)) {
            problems.add("BRANCH_18");
        }
        if (rule19Term(branch)) {
            problems.add("BRANCH_19");
        }
        if (rule20Amount(branch)) {
            problems.add("BRANCH_20");
        }
        if (rule21Score(branch)) {
            problems.add("BRANCH_21");
        }
        if (rule22LimitAmount(branch)) {
            problems.add("BRANCH_22");
        }
        if (rule23Priority(branch)) {
            problems.add("BRANCH_23");
        }
        if (rule24FeeAmount(branch)) {
            problems.add("BRANCH_24");
        }
        if (rule25Attempts(branch)) {
            problems.add("BRANCH_25");
        }
        if (rule26RatePercent(branch)) {
            problems.add("BRANCH_26");
        }
        if (rule27Term(branch)) {
            problems.add("BRANCH_27");
        }
        if (rule28Amount(branch)) {
            problems.add("BRANCH_28");
        }
        if (rule29Score(branch)) {
            problems.add("BRANCH_29");
        }
        if (rule30LimitAmount(branch)) {
            problems.add("BRANCH_30");
        }
        if (rule31Priority(branch)) {
            problems.add("BRANCH_31");
        }
        if (rule32FeeAmount(branch)) {
            problems.add("BRANCH_32");
        }
        if (rule33Attempts(branch)) {
            problems.add("BRANCH_33");
        }
        if (rule34RatePercent(branch)) {
            problems.add("BRANCH_34");
        }
        if (rule35Term(branch)) {
            problems.add("BRANCH_35");
        }
        if (rule36Amount(branch)) {
            problems.add("BRANCH_36");
        }
        if (rule37Score(branch)) {
            problems.add("BRANCH_37");
        }
        if (rule38LimitAmount(branch)) {
            problems.add("BRANCH_38");
        }
        if (rule39Priority(branch)) {
            problems.add("BRANCH_39");
        }
        if (rule40FeeAmount(branch)) {
            problems.add("BRANCH_40");
        }
        if (rule41Attempts(branch)) {
            problems.add("BRANCH_41");
        }
        if (rule42RatePercent(branch)) {
            problems.add("BRANCH_42");
        }
        if (rule43Term(branch)) {
            problems.add("BRANCH_43");
        }
        if (rule44Amount(branch)) {
            problems.add("BRANCH_44");
        }
        if (rule45Score(branch)) {
            problems.add("BRANCH_45");
        }
        if (rule46LimitAmount(branch)) {
            problems.add("BRANCH_46");
        }
        if (rule47Priority(branch)) {
            problems.add("BRANCH_47");
        }
        if (rule48FeeAmount(branch)) {
            problems.add("BRANCH_48");
        }
        if (rule49Attempts(branch)) {
            problems.add("BRANCH_49");
        }
        if (rule50RatePercent(branch)) {
            problems.add("BRANCH_50");
        }
        if (rule51Term(branch)) {
            problems.add("BRANCH_51");
        }
        if (rule52Amount(branch)) {
            problems.add("BRANCH_52");
        }
        if (rule53Score(branch)) {
            problems.add("BRANCH_53");
        }
        if (rule54LimitAmount(branch)) {
            problems.add("BRANCH_54");
        }
        if (rule55Priority(branch)) {
            problems.add("BRANCH_55");
        }
        if (rule56FeeAmount(branch)) {
            problems.add("BRANCH_56");
        }
        if (rule57Attempts(branch)) {
            problems.add("BRANCH_57");
        }
        if (rule58RatePercent(branch)) {
            problems.add("BRANCH_58");
        }
        if (rule59Term(branch)) {
            problems.add("BRANCH_59");
        }
        if (rule60Amount(branch)) {
            problems.add("BRANCH_60");
        }
        if (rule61Score(branch)) {
            problems.add("BRANCH_61");
        }
        if (rule62LimitAmount(branch)) {
            problems.add("BRANCH_62");
        }
        if (rule63Priority(branch)) {
            problems.add("BRANCH_63");
        }
        if (rule64FeeAmount(branch)) {
            problems.add("BRANCH_64");
        }
        if (rule65Attempts(branch)) {
            problems.add("BRANCH_65");
        }
        if (rule66RatePercent(branch)) {
            problems.add("BRANCH_66");
        }
        if (rule67Term(branch)) {
            problems.add("BRANCH_67");
        }
        if (rule68Amount(branch)) {
            problems.add("BRANCH_68");
        }
        if (rule69Score(branch)) {
            problems.add("BRANCH_69");
        }
        if (rule70LimitAmount(branch)) {
            problems.add("BRANCH_70");
        }
        if (rule71Priority(branch)) {
            problems.add("BRANCH_71");
        }
        if (rule72FeeAmount(branch)) {
            problems.add("BRANCH_72");
        }
        if (rule73Attempts(branch)) {
            problems.add("BRANCH_73");
        }
        if (rule74RatePercent(branch)) {
            problems.add("BRANCH_74");
        }
        if (rule75Term(branch)) {
            problems.add("BRANCH_75");
        }
        if (rule76Amount(branch)) {
            problems.add("BRANCH_76");
        }
        if (rule77Score(branch)) {
            problems.add("BRANCH_77");
        }
        if (rule78LimitAmount(branch)) {
            problems.add("BRANCH_78");
        }
        if (rule79Priority(branch)) {
            problems.add("BRANCH_79");
        }
        if (rule80FeeAmount(branch)) {
            problems.add("BRANCH_80");
        }
        if (rule81Attempts(branch)) {
            problems.add("BRANCH_81");
        }
        if (rule82RatePercent(branch)) {
            problems.add("BRANCH_82");
        }
        if (rule83Term(branch)) {
            problems.add("BRANCH_83");
        }
        if (rule84Amount(branch)) {
            problems.add("BRANCH_84");
        }
        if (rule85Score(branch)) {
            problems.add("BRANCH_85");
        }
        if (rule86LimitAmount(branch)) {
            problems.add("BRANCH_86");
        }
        if (rule87Priority(branch)) {
            problems.add("BRANCH_87");
        }
        if (rule88FeeAmount(branch)) {
            problems.add("BRANCH_88");
        }
        if (rule89Attempts(branch)) {
            problems.add("BRANCH_89");
        }
        if (rule90RatePercent(branch)) {
            problems.add("BRANCH_90");
        }
        if (rule91Term(branch)) {
            problems.add("BRANCH_91");
        }
        if (rule92Amount(branch)) {
            problems.add("BRANCH_92");
        }
        if (rule93Score(branch)) {
            problems.add("BRANCH_93");
        }
        if (rule94LimitAmount(branch)) {
            problems.add("BRANCH_94");
        }
        if (rule95Priority(branch)) {
            problems.add("BRANCH_95");
        }
        if (rule96FeeAmount(branch)) {
            problems.add("BRANCH_96");
        }
        if (rule97Attempts(branch)) {
            problems.add("BRANCH_97");
        }
        if (rule98RatePercent(branch)) {
            problems.add("BRANCH_98");
        }
        return problems;
    }

    /** BRANCH_01: attempts > 26. */
    boolean rule1Attempts(Branch branch) {
        return branch.getAttempts() > 26;
    }

    /** BRANCH_02: ratePercent < 18.0. */
    boolean rule2RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("18.0")) < 0;
    }

    /** BRANCH_03: term < 35. */
    boolean rule3Term(Branch branch) {
        return branch.getTerm() < 35;
    }

    /** BRANCH_04: amount >= 2500. */
    boolean rule4Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BRANCH_05: score < 29. */
    boolean rule5Score(Branch branch) {
        return branch.getScore() < 29;
    }

    /** BRANCH_06: limitAmount < 25000. */
    boolean rule6LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BRANCH_07: priority > 19. */
    boolean rule7Priority(Branch branch) {
        return branch.getPriority() > 19;
    }

    /** BRANCH_08: feeAmount > 2500. */
    boolean rule8FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BRANCH_09: attempts < 22. */
    boolean rule9Attempts(Branch branch) {
        return branch.getAttempts() < 22;
    }

    /** BRANCH_10: ratePercent >= 23.06. */
    boolean rule10RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("23.06")) >= 0;
    }

    /** BRANCH_11: term > 16. */
    boolean rule11Term(Branch branch) {
        return branch.getTerm() > 16;
    }

    /** BRANCH_12: amount < 2500. */
    boolean rule12Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BRANCH_13: score < 36. */
    boolean rule13Score(Branch branch) {
        return branch.getScore() < 36;
    }

    /** BRANCH_14: limitAmount >= 10000. */
    boolean rule14LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BRANCH_15: priority < 5. */
    boolean rule15Priority(Branch branch) {
        return branch.getPriority() < 5;
    }

    /** BRANCH_16: feeAmount >= 2500. */
    boolean rule16FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BRANCH_17: attempts >= 10. */
    boolean rule17Attempts(Branch branch) {
        return branch.getAttempts() >= 10;
    }

    /** BRANCH_18: ratePercent < 2.94. */
    boolean rule18RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("2.94")) < 0;
    }

    /** BRANCH_19: term >= 5. */
    boolean rule19Term(Branch branch) {
        return branch.getTerm() >= 5;
    }

    /** BRANCH_20: amount < 500. */
    boolean rule20Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** BRANCH_21: score < 32. */
    boolean rule21Score(Branch branch) {
        return branch.getScore() < 32;
    }

    /** BRANCH_22: limitAmount > 250. */
    boolean rule22LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BRANCH_23: priority < 37. */
    boolean rule23Priority(Branch branch) {
        return branch.getPriority() < 37;
    }

    /** BRANCH_24: feeAmount > 1000. */
    boolean rule24FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** BRANCH_25: attempts > 38. */
    boolean rule25Attempts(Branch branch) {
        return branch.getAttempts() > 38;
    }

    /** BRANCH_26: ratePercent >= 27.57. */
    boolean rule26RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("27.57")) >= 0;
    }

    /** BRANCH_27: term >= 23. */
    boolean rule27Term(Branch branch) {
        return branch.getTerm() >= 23;
    }

    /** BRANCH_28: amount < 25000. */
    boolean rule28Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BRANCH_29: score > 5. */
    boolean rule29Score(Branch branch) {
        return branch.getScore() > 5;
    }

    /** BRANCH_30: limitAmount >= 5000. */
    boolean rule30LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BRANCH_31: priority > 7. */
    boolean rule31Priority(Branch branch) {
        return branch.getPriority() > 7;
    }

    /** BRANCH_32: feeAmount >= 2500. */
    boolean rule32FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BRANCH_33: attempts < 10. */
    boolean rule33Attempts(Branch branch) {
        return branch.getAttempts() < 10;
    }

    /** BRANCH_34: ratePercent >= 22.2. */
    boolean rule34RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("22.2")) >= 0;
    }

    /** BRANCH_35: term < 30. */
    boolean rule35Term(Branch branch) {
        return branch.getTerm() < 30;
    }

    /** BRANCH_36: amount < 500. */
    boolean rule36Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** BRANCH_37: score > 19. */
    boolean rule37Score(Branch branch) {
        return branch.getScore() > 19;
    }

    /** BRANCH_38: limitAmount > 10000. */
    boolean rule38LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BRANCH_39: priority < 26. */
    boolean rule39Priority(Branch branch) {
        return branch.getPriority() < 26;
    }

    /** BRANCH_40: feeAmount > 250. */
    boolean rule40FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BRANCH_41: attempts >= 20. */
    boolean rule41Attempts(Branch branch) {
        return branch.getAttempts() >= 20;
    }

    /** BRANCH_42: ratePercent > 28.4. */
    boolean rule42RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("28.4")) > 0;
    }

    /** BRANCH_43: term > 36. */
    boolean rule43Term(Branch branch) {
        return branch.getTerm() > 36;
    }

    /** BRANCH_44: amount < 1000. */
    boolean rule44Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BRANCH_45: score >= 28. */
    boolean rule45Score(Branch branch) {
        return branch.getScore() >= 28;
    }

    /** BRANCH_46: limitAmount >= 1000. */
    boolean rule46LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BRANCH_47: priority > 13. */
    boolean rule47Priority(Branch branch) {
        return branch.getPriority() > 13;
    }

    /** BRANCH_48: feeAmount >= 500. */
    boolean rule48FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BRANCH_49: attempts > 28. */
    boolean rule49Attempts(Branch branch) {
        return branch.getAttempts() > 28;
    }

    /** BRANCH_50: ratePercent >= 9.37. */
    boolean rule50RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("9.37")) >= 0;
    }

    /** BRANCH_51: term < 15. */
    boolean rule51Term(Branch branch) {
        return branch.getTerm() < 15;
    }

    /** BRANCH_52: amount < 1000. */
    boolean rule52Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BRANCH_53: score > 39. */
    boolean rule53Score(Branch branch) {
        return branch.getScore() > 39;
    }

    /** BRANCH_54: limitAmount < 25000. */
    boolean rule54LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BRANCH_55: priority > 36. */
    boolean rule55Priority(Branch branch) {
        return branch.getPriority() > 36;
    }

    /** BRANCH_56: feeAmount > 5000. */
    boolean rule56FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BRANCH_57: attempts > 10. */
    boolean rule57Attempts(Branch branch) {
        return branch.getAttempts() > 10;
    }

    /** BRANCH_58: ratePercent > 4.22. */
    boolean rule58RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("4.22")) > 0;
    }

    /** BRANCH_59: term < 31. */
    boolean rule59Term(Branch branch) {
        return branch.getTerm() < 31;
    }

    /** BRANCH_60: amount < 10000. */
    boolean rule60Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BRANCH_61: score < 31. */
    boolean rule61Score(Branch branch) {
        return branch.getScore() < 31;
    }

    /** BRANCH_62: limitAmount > 500. */
    boolean rule62LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BRANCH_63: priority < 19. */
    boolean rule63Priority(Branch branch) {
        return branch.getPriority() < 19;
    }

    /** BRANCH_64: feeAmount >= 10000. */
    boolean rule64FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BRANCH_65: attempts < 10. */
    boolean rule65Attempts(Branch branch) {
        return branch.getAttempts() < 10;
    }

    /** BRANCH_66: ratePercent > 21.87. */
    boolean rule66RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("21.87")) > 0;
    }

    /** BRANCH_67: term < 12. */
    boolean rule67Term(Branch branch) {
        return branch.getTerm() < 12;
    }

    /** BRANCH_68: amount > 5000. */
    boolean rule68Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BRANCH_69: score >= 20. */
    boolean rule69Score(Branch branch) {
        return branch.getScore() >= 20;
    }

    /** BRANCH_70: limitAmount >= 10000. */
    boolean rule70LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BRANCH_71: priority < 2. */
    boolean rule71Priority(Branch branch) {
        return branch.getPriority() < 2;
    }

    /** BRANCH_72: feeAmount >= 5000. */
    boolean rule72FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BRANCH_73: attempts >= 30. */
    boolean rule73Attempts(Branch branch) {
        return branch.getAttempts() >= 30;
    }

    /** BRANCH_74: ratePercent < 5.29. */
    boolean rule74RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("5.29")) < 0;
    }

    /** BRANCH_75: term < 11. */
    boolean rule75Term(Branch branch) {
        return branch.getTerm() < 11;
    }

    /** BRANCH_76: amount < 25000. */
    boolean rule76Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BRANCH_77: score < 7. */
    boolean rule77Score(Branch branch) {
        return branch.getScore() < 7;
    }

    /** BRANCH_78: limitAmount >= 250. */
    boolean rule78LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BRANCH_79: priority < 33. */
    boolean rule79Priority(Branch branch) {
        return branch.getPriority() < 33;
    }

    /** BRANCH_80: feeAmount < 2500. */
    boolean rule80FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BRANCH_81: attempts > 23. */
    boolean rule81Attempts(Branch branch) {
        return branch.getAttempts() > 23;
    }

    /** BRANCH_82: ratePercent > 20.07. */
    boolean rule82RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("20.07")) > 0;
    }

    /** BRANCH_83: term < 38. */
    boolean rule83Term(Branch branch) {
        return branch.getTerm() < 38;
    }

    /** BRANCH_84: amount >= 10000. */
    boolean rule84Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BRANCH_85: score >= 38. */
    boolean rule85Score(Branch branch) {
        return branch.getScore() >= 38;
    }

    /** BRANCH_86: limitAmount < 250. */
    boolean rule86LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BRANCH_87: priority > 8. */
    boolean rule87Priority(Branch branch) {
        return branch.getPriority() > 8;
    }

    /** BRANCH_88: feeAmount >= 25000. */
    boolean rule88FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BRANCH_89: attempts > 36. */
    boolean rule89Attempts(Branch branch) {
        return branch.getAttempts() > 36;
    }

    /** BRANCH_90: ratePercent > 10.53. */
    boolean rule90RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("10.53")) > 0;
    }

    /** BRANCH_91: term > 9. */
    boolean rule91Term(Branch branch) {
        return branch.getTerm() > 9;
    }

    /** BRANCH_92: amount > 2500. */
    boolean rule92Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BRANCH_93: score >= 36. */
    boolean rule93Score(Branch branch) {
        return branch.getScore() >= 36;
    }

    /** BRANCH_94: limitAmount > 25000. */
    boolean rule94LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BRANCH_95: priority < 25. */
    boolean rule95Priority(Branch branch) {
        return branch.getPriority() < 25;
    }

    /** BRANCH_96: feeAmount >= 500. */
    boolean rule96FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BRANCH_97: attempts < 8. */
    boolean rule97Attempts(Branch branch) {
        return branch.getAttempts() < 8;
    }

    /** BRANCH_98: ratePercent >= 4.63. */
    boolean rule98RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("4.63")) >= 0;
    }
}

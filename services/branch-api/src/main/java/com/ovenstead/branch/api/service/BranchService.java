package com.ovenstead.branch.api.service;

import com.ovenstead.branch.api.domain.Branch;
import com.ovenstead.branch.api.repository.BranchRepository;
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
        if (rule1Amount(branch)) {
            problems.add("BRANCH_01");
        }
        if (rule2Attempts(branch)) {
            problems.add("BRANCH_02");
        }
        if (rule3Priority(branch)) {
            problems.add("BRANCH_03");
        }
        if (rule4LimitAmount(branch)) {
            problems.add("BRANCH_04");
        }
        if (rule5Term(branch)) {
            problems.add("BRANCH_05");
        }
        if (rule6FeeAmount(branch)) {
            problems.add("BRANCH_06");
        }
        if (rule7Score(branch)) {
            problems.add("BRANCH_07");
        }
        if (rule8RatePercent(branch)) {
            problems.add("BRANCH_08");
        }
        if (rule9Amount(branch)) {
            problems.add("BRANCH_09");
        }
        if (rule10Attempts(branch)) {
            problems.add("BRANCH_10");
        }
        if (rule11Priority(branch)) {
            problems.add("BRANCH_11");
        }
        if (rule12LimitAmount(branch)) {
            problems.add("BRANCH_12");
        }
        if (rule13Term(branch)) {
            problems.add("BRANCH_13");
        }
        if (rule14FeeAmount(branch)) {
            problems.add("BRANCH_14");
        }
        if (rule15Score(branch)) {
            problems.add("BRANCH_15");
        }
        if (rule16RatePercent(branch)) {
            problems.add("BRANCH_16");
        }
        if (rule17Amount(branch)) {
            problems.add("BRANCH_17");
        }
        if (rule18Attempts(branch)) {
            problems.add("BRANCH_18");
        }
        if (rule19Priority(branch)) {
            problems.add("BRANCH_19");
        }
        if (rule20LimitAmount(branch)) {
            problems.add("BRANCH_20");
        }
        if (rule21Term(branch)) {
            problems.add("BRANCH_21");
        }
        if (rule22FeeAmount(branch)) {
            problems.add("BRANCH_22");
        }
        if (rule23Score(branch)) {
            problems.add("BRANCH_23");
        }
        if (rule24RatePercent(branch)) {
            problems.add("BRANCH_24");
        }
        if (rule25Amount(branch)) {
            problems.add("BRANCH_25");
        }
        if (rule26Attempts(branch)) {
            problems.add("BRANCH_26");
        }
        if (rule27Priority(branch)) {
            problems.add("BRANCH_27");
        }
        if (rule28LimitAmount(branch)) {
            problems.add("BRANCH_28");
        }
        if (rule29Term(branch)) {
            problems.add("BRANCH_29");
        }
        if (rule30FeeAmount(branch)) {
            problems.add("BRANCH_30");
        }
        if (rule31Score(branch)) {
            problems.add("BRANCH_31");
        }
        if (rule32RatePercent(branch)) {
            problems.add("BRANCH_32");
        }
        if (rule33Amount(branch)) {
            problems.add("BRANCH_33");
        }
        if (rule34Attempts(branch)) {
            problems.add("BRANCH_34");
        }
        if (rule35Priority(branch)) {
            problems.add("BRANCH_35");
        }
        if (rule36LimitAmount(branch)) {
            problems.add("BRANCH_36");
        }
        if (rule37Term(branch)) {
            problems.add("BRANCH_37");
        }
        if (rule38FeeAmount(branch)) {
            problems.add("BRANCH_38");
        }
        if (rule39Score(branch)) {
            problems.add("BRANCH_39");
        }
        if (rule40RatePercent(branch)) {
            problems.add("BRANCH_40");
        }
        if (rule41Amount(branch)) {
            problems.add("BRANCH_41");
        }
        if (rule42Attempts(branch)) {
            problems.add("BRANCH_42");
        }
        if (rule43Priority(branch)) {
            problems.add("BRANCH_43");
        }
        if (rule44LimitAmount(branch)) {
            problems.add("BRANCH_44");
        }
        if (rule45Term(branch)) {
            problems.add("BRANCH_45");
        }
        if (rule46FeeAmount(branch)) {
            problems.add("BRANCH_46");
        }
        if (rule47Score(branch)) {
            problems.add("BRANCH_47");
        }
        if (rule48RatePercent(branch)) {
            problems.add("BRANCH_48");
        }
        if (rule49Amount(branch)) {
            problems.add("BRANCH_49");
        }
        if (rule50Attempts(branch)) {
            problems.add("BRANCH_50");
        }
        if (rule51Priority(branch)) {
            problems.add("BRANCH_51");
        }
        if (rule52LimitAmount(branch)) {
            problems.add("BRANCH_52");
        }
        if (rule53Term(branch)) {
            problems.add("BRANCH_53");
        }
        if (rule54FeeAmount(branch)) {
            problems.add("BRANCH_54");
        }
        if (rule55Score(branch)) {
            problems.add("BRANCH_55");
        }
        if (rule56RatePercent(branch)) {
            problems.add("BRANCH_56");
        }
        if (rule57Amount(branch)) {
            problems.add("BRANCH_57");
        }
        if (rule58Attempts(branch)) {
            problems.add("BRANCH_58");
        }
        if (rule59Priority(branch)) {
            problems.add("BRANCH_59");
        }
        if (rule60LimitAmount(branch)) {
            problems.add("BRANCH_60");
        }
        if (rule61Term(branch)) {
            problems.add("BRANCH_61");
        }
        if (rule62FeeAmount(branch)) {
            problems.add("BRANCH_62");
        }
        if (rule63Score(branch)) {
            problems.add("BRANCH_63");
        }
        if (rule64RatePercent(branch)) {
            problems.add("BRANCH_64");
        }
        if (rule65Amount(branch)) {
            problems.add("BRANCH_65");
        }
        if (rule66Attempts(branch)) {
            problems.add("BRANCH_66");
        }
        if (rule67Priority(branch)) {
            problems.add("BRANCH_67");
        }
        if (rule68LimitAmount(branch)) {
            problems.add("BRANCH_68");
        }
        if (rule69Term(branch)) {
            problems.add("BRANCH_69");
        }
        if (rule70FeeAmount(branch)) {
            problems.add("BRANCH_70");
        }
        if (rule71Score(branch)) {
            problems.add("BRANCH_71");
        }
        if (rule72RatePercent(branch)) {
            problems.add("BRANCH_72");
        }
        if (rule73Amount(branch)) {
            problems.add("BRANCH_73");
        }
        if (rule74Attempts(branch)) {
            problems.add("BRANCH_74");
        }
        if (rule75Priority(branch)) {
            problems.add("BRANCH_75");
        }
        if (rule76LimitAmount(branch)) {
            problems.add("BRANCH_76");
        }
        if (rule77Term(branch)) {
            problems.add("BRANCH_77");
        }
        if (rule78FeeAmount(branch)) {
            problems.add("BRANCH_78");
        }
        if (rule79Score(branch)) {
            problems.add("BRANCH_79");
        }
        if (rule80RatePercent(branch)) {
            problems.add("BRANCH_80");
        }
        if (rule81Amount(branch)) {
            problems.add("BRANCH_81");
        }
        if (rule82Attempts(branch)) {
            problems.add("BRANCH_82");
        }
        if (rule83Priority(branch)) {
            problems.add("BRANCH_83");
        }
        if (rule84LimitAmount(branch)) {
            problems.add("BRANCH_84");
        }
        if (rule85Term(branch)) {
            problems.add("BRANCH_85");
        }
        if (rule86FeeAmount(branch)) {
            problems.add("BRANCH_86");
        }
        if (rule87Score(branch)) {
            problems.add("BRANCH_87");
        }
        if (rule88RatePercent(branch)) {
            problems.add("BRANCH_88");
        }
        if (rule89Amount(branch)) {
            problems.add("BRANCH_89");
        }
        if (rule90Attempts(branch)) {
            problems.add("BRANCH_90");
        }
        if (rule91Priority(branch)) {
            problems.add("BRANCH_91");
        }
        if (rule92LimitAmount(branch)) {
            problems.add("BRANCH_92");
        }
        if (rule93Term(branch)) {
            problems.add("BRANCH_93");
        }
        if (rule94FeeAmount(branch)) {
            problems.add("BRANCH_94");
        }
        if (rule95Score(branch)) {
            problems.add("BRANCH_95");
        }
        if (rule96RatePercent(branch)) {
            problems.add("BRANCH_96");
        }
        if (rule97Amount(branch)) {
            problems.add("BRANCH_97");
        }
        if (rule98Attempts(branch)) {
            problems.add("BRANCH_98");
        }
        return problems;
    }

    /** BRANCH_01: amount > 500. */
    boolean rule1Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BRANCH_02: attempts < 15. */
    boolean rule2Attempts(Branch branch) {
        return branch.getAttempts() < 15;
    }

    /** BRANCH_03: priority > 34. */
    boolean rule3Priority(Branch branch) {
        return branch.getPriority() > 34;
    }

    /** BRANCH_04: limitAmount >= 10000. */
    boolean rule4LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BRANCH_05: term < 35. */
    boolean rule5Term(Branch branch) {
        return branch.getTerm() < 35;
    }

    /** BRANCH_06: feeAmount < 2500. */
    boolean rule6FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BRANCH_07: score >= 15. */
    boolean rule7Score(Branch branch) {
        return branch.getScore() >= 15;
    }

    /** BRANCH_08: ratePercent >= 29.58. */
    boolean rule8RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("29.58")) >= 0;
    }

    /** BRANCH_09: amount >= 25000. */
    boolean rule9Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BRANCH_10: attempts < 13. */
    boolean rule10Attempts(Branch branch) {
        return branch.getAttempts() < 13;
    }

    /** BRANCH_11: priority >= 38. */
    boolean rule11Priority(Branch branch) {
        return branch.getPriority() >= 38;
    }

    /** BRANCH_12: limitAmount > 1000. */
    boolean rule12LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** BRANCH_13: term > 11. */
    boolean rule13Term(Branch branch) {
        return branch.getTerm() > 11;
    }

    /** BRANCH_14: feeAmount < 25000. */
    boolean rule14FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BRANCH_15: score >= 13. */
    boolean rule15Score(Branch branch) {
        return branch.getScore() >= 13;
    }

    /** BRANCH_16: ratePercent >= 14.52. */
    boolean rule16RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("14.52")) >= 0;
    }

    /** BRANCH_17: amount > 10000. */
    boolean rule17Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BRANCH_18: attempts >= 40. */
    boolean rule18Attempts(Branch branch) {
        return branch.getAttempts() >= 40;
    }

    /** BRANCH_19: priority > 4. */
    boolean rule19Priority(Branch branch) {
        return branch.getPriority() > 4;
    }

    /** BRANCH_20: limitAmount > 5000. */
    boolean rule20LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BRANCH_21: term < 13. */
    boolean rule21Term(Branch branch) {
        return branch.getTerm() < 13;
    }

    /** BRANCH_22: feeAmount >= 1000. */
    boolean rule22FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BRANCH_23: score > 4. */
    boolean rule23Score(Branch branch) {
        return branch.getScore() > 4;
    }

    /** BRANCH_24: ratePercent > 19.01. */
    boolean rule24RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("19.01")) > 0;
    }

    /** BRANCH_25: amount >= 250. */
    boolean rule25Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BRANCH_26: attempts > 18. */
    boolean rule26Attempts(Branch branch) {
        return branch.getAttempts() > 18;
    }

    /** BRANCH_27: priority >= 5. */
    boolean rule27Priority(Branch branch) {
        return branch.getPriority() >= 5;
    }

    /** BRANCH_28: limitAmount >= 500. */
    boolean rule28LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BRANCH_29: term >= 9. */
    boolean rule29Term(Branch branch) {
        return branch.getTerm() >= 9;
    }

    /** BRANCH_30: feeAmount < 5000. */
    boolean rule30FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BRANCH_31: score >= 38. */
    boolean rule31Score(Branch branch) {
        return branch.getScore() >= 38;
    }

    /** BRANCH_32: ratePercent > 28.88. */
    boolean rule32RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("28.88")) > 0;
    }

    /** BRANCH_33: amount > 2500. */
    boolean rule33Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BRANCH_34: attempts > 14. */
    boolean rule34Attempts(Branch branch) {
        return branch.getAttempts() > 14;
    }

    /** BRANCH_35: priority > 9. */
    boolean rule35Priority(Branch branch) {
        return branch.getPriority() > 9;
    }

    /** BRANCH_36: limitAmount >= 500. */
    boolean rule36LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BRANCH_37: term > 7. */
    boolean rule37Term(Branch branch) {
        return branch.getTerm() > 7;
    }

    /** BRANCH_38: feeAmount >= 5000. */
    boolean rule38FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BRANCH_39: score >= 15. */
    boolean rule39Score(Branch branch) {
        return branch.getScore() >= 15;
    }

    /** BRANCH_40: ratePercent < 19.01. */
    boolean rule40RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("19.01")) < 0;
    }

    /** BRANCH_41: amount > 1000. */
    boolean rule41Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** BRANCH_42: attempts < 11. */
    boolean rule42Attempts(Branch branch) {
        return branch.getAttempts() < 11;
    }

    /** BRANCH_43: priority > 4. */
    boolean rule43Priority(Branch branch) {
        return branch.getPriority() > 4;
    }

    /** BRANCH_44: limitAmount < 25000. */
    boolean rule44LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BRANCH_45: term >= 16. */
    boolean rule45Term(Branch branch) {
        return branch.getTerm() >= 16;
    }

    /** BRANCH_46: feeAmount >= 5000. */
    boolean rule46FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BRANCH_47: score > 4. */
    boolean rule47Score(Branch branch) {
        return branch.getScore() > 4;
    }

    /** BRANCH_48: ratePercent < 6.9. */
    boolean rule48RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("6.9")) < 0;
    }

    /** BRANCH_49: amount > 2500. */
    boolean rule49Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BRANCH_50: attempts > 17. */
    boolean rule50Attempts(Branch branch) {
        return branch.getAttempts() > 17;
    }

    /** BRANCH_51: priority < 11. */
    boolean rule51Priority(Branch branch) {
        return branch.getPriority() < 11;
    }

    /** BRANCH_52: limitAmount >= 500. */
    boolean rule52LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BRANCH_53: term >= 30. */
    boolean rule53Term(Branch branch) {
        return branch.getTerm() >= 30;
    }

    /** BRANCH_54: feeAmount > 1000. */
    boolean rule54FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** BRANCH_55: score < 32. */
    boolean rule55Score(Branch branch) {
        return branch.getScore() < 32;
    }

    /** BRANCH_56: ratePercent >= 19.71. */
    boolean rule56RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("19.71")) >= 0;
    }

    /** BRANCH_57: amount >= 2500. */
    boolean rule57Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BRANCH_58: attempts > 28. */
    boolean rule58Attempts(Branch branch) {
        return branch.getAttempts() > 28;
    }

    /** BRANCH_59: priority < 34. */
    boolean rule59Priority(Branch branch) {
        return branch.getPriority() < 34;
    }

    /** BRANCH_60: limitAmount >= 500. */
    boolean rule60LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BRANCH_61: term > 21. */
    boolean rule61Term(Branch branch) {
        return branch.getTerm() > 21;
    }

    /** BRANCH_62: feeAmount > 250. */
    boolean rule62FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BRANCH_63: score > 12. */
    boolean rule63Score(Branch branch) {
        return branch.getScore() > 12;
    }

    /** BRANCH_64: ratePercent < 14.72. */
    boolean rule64RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("14.72")) < 0;
    }

    /** BRANCH_65: amount >= 250. */
    boolean rule65Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BRANCH_66: attempts >= 39. */
    boolean rule66Attempts(Branch branch) {
        return branch.getAttempts() >= 39;
    }

    /** BRANCH_67: priority >= 28. */
    boolean rule67Priority(Branch branch) {
        return branch.getPriority() >= 28;
    }

    /** BRANCH_68: limitAmount < 10000. */
    boolean rule68LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BRANCH_69: term >= 37. */
    boolean rule69Term(Branch branch) {
        return branch.getTerm() >= 37;
    }

    /** BRANCH_70: feeAmount < 10000. */
    boolean rule70FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BRANCH_71: score >= 36. */
    boolean rule71Score(Branch branch) {
        return branch.getScore() >= 36;
    }

    /** BRANCH_72: ratePercent > 21.47. */
    boolean rule72RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("21.47")) > 0;
    }

    /** BRANCH_73: amount < 500. */
    boolean rule73Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** BRANCH_74: attempts >= 25. */
    boolean rule74Attempts(Branch branch) {
        return branch.getAttempts() >= 25;
    }

    /** BRANCH_75: priority >= 14. */
    boolean rule75Priority(Branch branch) {
        return branch.getPriority() >= 14;
    }

    /** BRANCH_76: limitAmount < 25000. */
    boolean rule76LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BRANCH_77: term >= 34. */
    boolean rule77Term(Branch branch) {
        return branch.getTerm() >= 34;
    }

    /** BRANCH_78: feeAmount > 25000. */
    boolean rule78FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BRANCH_79: score < 38. */
    boolean rule79Score(Branch branch) {
        return branch.getScore() < 38;
    }

    /** BRANCH_80: ratePercent > 23.45. */
    boolean rule80RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("23.45")) > 0;
    }

    /** BRANCH_81: amount < 25000. */
    boolean rule81Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BRANCH_82: attempts > 21. */
    boolean rule82Attempts(Branch branch) {
        return branch.getAttempts() > 21;
    }

    /** BRANCH_83: priority > 5. */
    boolean rule83Priority(Branch branch) {
        return branch.getPriority() > 5;
    }

    /** BRANCH_84: limitAmount >= 5000. */
    boolean rule84LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BRANCH_85: term >= 11. */
    boolean rule85Term(Branch branch) {
        return branch.getTerm() >= 11;
    }

    /** BRANCH_86: feeAmount > 500. */
    boolean rule86FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BRANCH_87: score > 23. */
    boolean rule87Score(Branch branch) {
        return branch.getScore() > 23;
    }

    /** BRANCH_88: ratePercent < 13.67. */
    boolean rule88RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("13.67")) < 0;
    }

    /** BRANCH_89: amount < 250. */
    boolean rule89Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BRANCH_90: attempts > 26. */
    boolean rule90Attempts(Branch branch) {
        return branch.getAttempts() > 26;
    }

    /** BRANCH_91: priority > 29. */
    boolean rule91Priority(Branch branch) {
        return branch.getPriority() > 29;
    }

    /** BRANCH_92: limitAmount > 500. */
    boolean rule92LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BRANCH_93: term < 20. */
    boolean rule93Term(Branch branch) {
        return branch.getTerm() < 20;
    }

    /** BRANCH_94: feeAmount >= 5000. */
    boolean rule94FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BRANCH_95: score < 25. */
    boolean rule95Score(Branch branch) {
        return branch.getScore() < 25;
    }

    /** BRANCH_96: ratePercent > 17.37. */
    boolean rule96RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("17.37")) > 0;
    }

    /** BRANCH_97: amount > 500. */
    boolean rule97Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BRANCH_98: attempts < 33. */
    boolean rule98Attempts(Branch branch) {
        return branch.getAttempts() < 33;
    }
}

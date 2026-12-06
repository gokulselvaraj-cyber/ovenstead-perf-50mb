package com.ovenstead.branch.core3.service;

import com.ovenstead.branch.core3.domain.Branch;
import com.ovenstead.branch.core3.repository.BranchRepository;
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
        if (rule2Term(branch)) {
            problems.add("BRANCH_02");
        }
        if (rule3FeeAmount(branch)) {
            problems.add("BRANCH_03");
        }
        if (rule4Score(branch)) {
            problems.add("BRANCH_04");
        }
        if (rule5Attempts(branch)) {
            problems.add("BRANCH_05");
        }
        if (rule6RatePercent(branch)) {
            problems.add("BRANCH_06");
        }
        if (rule7LimitAmount(branch)) {
            problems.add("BRANCH_07");
        }
        if (rule8Priority(branch)) {
            problems.add("BRANCH_08");
        }
        if (rule9Amount(branch)) {
            problems.add("BRANCH_09");
        }
        if (rule10Term(branch)) {
            problems.add("BRANCH_10");
        }
        if (rule11FeeAmount(branch)) {
            problems.add("BRANCH_11");
        }
        if (rule12Score(branch)) {
            problems.add("BRANCH_12");
        }
        if (rule13Attempts(branch)) {
            problems.add("BRANCH_13");
        }
        if (rule14RatePercent(branch)) {
            problems.add("BRANCH_14");
        }
        if (rule15LimitAmount(branch)) {
            problems.add("BRANCH_15");
        }
        if (rule16Priority(branch)) {
            problems.add("BRANCH_16");
        }
        if (rule17Amount(branch)) {
            problems.add("BRANCH_17");
        }
        if (rule18Term(branch)) {
            problems.add("BRANCH_18");
        }
        if (rule19FeeAmount(branch)) {
            problems.add("BRANCH_19");
        }
        if (rule20Score(branch)) {
            problems.add("BRANCH_20");
        }
        if (rule21Attempts(branch)) {
            problems.add("BRANCH_21");
        }
        if (rule22RatePercent(branch)) {
            problems.add("BRANCH_22");
        }
        if (rule23LimitAmount(branch)) {
            problems.add("BRANCH_23");
        }
        if (rule24Priority(branch)) {
            problems.add("BRANCH_24");
        }
        if (rule25Amount(branch)) {
            problems.add("BRANCH_25");
        }
        if (rule26Term(branch)) {
            problems.add("BRANCH_26");
        }
        if (rule27FeeAmount(branch)) {
            problems.add("BRANCH_27");
        }
        if (rule28Score(branch)) {
            problems.add("BRANCH_28");
        }
        if (rule29Attempts(branch)) {
            problems.add("BRANCH_29");
        }
        if (rule30RatePercent(branch)) {
            problems.add("BRANCH_30");
        }
        if (rule31LimitAmount(branch)) {
            problems.add("BRANCH_31");
        }
        if (rule32Priority(branch)) {
            problems.add("BRANCH_32");
        }
        if (rule33Amount(branch)) {
            problems.add("BRANCH_33");
        }
        if (rule34Term(branch)) {
            problems.add("BRANCH_34");
        }
        if (rule35FeeAmount(branch)) {
            problems.add("BRANCH_35");
        }
        if (rule36Score(branch)) {
            problems.add("BRANCH_36");
        }
        if (rule37Attempts(branch)) {
            problems.add("BRANCH_37");
        }
        if (rule38RatePercent(branch)) {
            problems.add("BRANCH_38");
        }
        if (rule39LimitAmount(branch)) {
            problems.add("BRANCH_39");
        }
        if (rule40Priority(branch)) {
            problems.add("BRANCH_40");
        }
        if (rule41Amount(branch)) {
            problems.add("BRANCH_41");
        }
        if (rule42Term(branch)) {
            problems.add("BRANCH_42");
        }
        if (rule43FeeAmount(branch)) {
            problems.add("BRANCH_43");
        }
        if (rule44Score(branch)) {
            problems.add("BRANCH_44");
        }
        if (rule45Attempts(branch)) {
            problems.add("BRANCH_45");
        }
        if (rule46RatePercent(branch)) {
            problems.add("BRANCH_46");
        }
        if (rule47LimitAmount(branch)) {
            problems.add("BRANCH_47");
        }
        if (rule48Priority(branch)) {
            problems.add("BRANCH_48");
        }
        if (rule49Amount(branch)) {
            problems.add("BRANCH_49");
        }
        if (rule50Term(branch)) {
            problems.add("BRANCH_50");
        }
        if (rule51FeeAmount(branch)) {
            problems.add("BRANCH_51");
        }
        if (rule52Score(branch)) {
            problems.add("BRANCH_52");
        }
        if (rule53Attempts(branch)) {
            problems.add("BRANCH_53");
        }
        if (rule54RatePercent(branch)) {
            problems.add("BRANCH_54");
        }
        if (rule55LimitAmount(branch)) {
            problems.add("BRANCH_55");
        }
        if (rule56Priority(branch)) {
            problems.add("BRANCH_56");
        }
        if (rule57Amount(branch)) {
            problems.add("BRANCH_57");
        }
        if (rule58Term(branch)) {
            problems.add("BRANCH_58");
        }
        if (rule59FeeAmount(branch)) {
            problems.add("BRANCH_59");
        }
        if (rule60Score(branch)) {
            problems.add("BRANCH_60");
        }
        if (rule61Attempts(branch)) {
            problems.add("BRANCH_61");
        }
        if (rule62RatePercent(branch)) {
            problems.add("BRANCH_62");
        }
        if (rule63LimitAmount(branch)) {
            problems.add("BRANCH_63");
        }
        if (rule64Priority(branch)) {
            problems.add("BRANCH_64");
        }
        if (rule65Amount(branch)) {
            problems.add("BRANCH_65");
        }
        if (rule66Term(branch)) {
            problems.add("BRANCH_66");
        }
        if (rule67FeeAmount(branch)) {
            problems.add("BRANCH_67");
        }
        if (rule68Score(branch)) {
            problems.add("BRANCH_68");
        }
        if (rule69Attempts(branch)) {
            problems.add("BRANCH_69");
        }
        if (rule70RatePercent(branch)) {
            problems.add("BRANCH_70");
        }
        if (rule71LimitAmount(branch)) {
            problems.add("BRANCH_71");
        }
        if (rule72Priority(branch)) {
            problems.add("BRANCH_72");
        }
        if (rule73Amount(branch)) {
            problems.add("BRANCH_73");
        }
        if (rule74Term(branch)) {
            problems.add("BRANCH_74");
        }
        if (rule75FeeAmount(branch)) {
            problems.add("BRANCH_75");
        }
        if (rule76Score(branch)) {
            problems.add("BRANCH_76");
        }
        if (rule77Attempts(branch)) {
            problems.add("BRANCH_77");
        }
        if (rule78RatePercent(branch)) {
            problems.add("BRANCH_78");
        }
        if (rule79LimitAmount(branch)) {
            problems.add("BRANCH_79");
        }
        if (rule80Priority(branch)) {
            problems.add("BRANCH_80");
        }
        if (rule81Amount(branch)) {
            problems.add("BRANCH_81");
        }
        if (rule82Term(branch)) {
            problems.add("BRANCH_82");
        }
        if (rule83FeeAmount(branch)) {
            problems.add("BRANCH_83");
        }
        if (rule84Score(branch)) {
            problems.add("BRANCH_84");
        }
        if (rule85Attempts(branch)) {
            problems.add("BRANCH_85");
        }
        if (rule86RatePercent(branch)) {
            problems.add("BRANCH_86");
        }
        if (rule87LimitAmount(branch)) {
            problems.add("BRANCH_87");
        }
        if (rule88Priority(branch)) {
            problems.add("BRANCH_88");
        }
        if (rule89Amount(branch)) {
            problems.add("BRANCH_89");
        }
        if (rule90Term(branch)) {
            problems.add("BRANCH_90");
        }
        if (rule91FeeAmount(branch)) {
            problems.add("BRANCH_91");
        }
        if (rule92Score(branch)) {
            problems.add("BRANCH_92");
        }
        if (rule93Attempts(branch)) {
            problems.add("BRANCH_93");
        }
        if (rule94RatePercent(branch)) {
            problems.add("BRANCH_94");
        }
        if (rule95LimitAmount(branch)) {
            problems.add("BRANCH_95");
        }
        if (rule96Priority(branch)) {
            problems.add("BRANCH_96");
        }
        if (rule97Amount(branch)) {
            problems.add("BRANCH_97");
        }
        return problems;
    }

    /** BRANCH_01: amount < 250. */
    boolean rule1Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BRANCH_02: term > 7. */
    boolean rule2Term(Branch branch) {
        return branch.getTerm() > 7;
    }

    /** BRANCH_03: feeAmount >= 25000. */
    boolean rule3FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BRANCH_04: score < 7. */
    boolean rule4Score(Branch branch) {
        return branch.getScore() < 7;
    }

    /** BRANCH_05: attempts > 37. */
    boolean rule5Attempts(Branch branch) {
        return branch.getAttempts() > 37;
    }

    /** BRANCH_06: ratePercent < 4.74. */
    boolean rule6RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("4.74")) < 0;
    }

    /** BRANCH_07: limitAmount > 250. */
    boolean rule7LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BRANCH_08: priority > 36. */
    boolean rule8Priority(Branch branch) {
        return branch.getPriority() > 36;
    }

    /** BRANCH_09: amount > 500. */
    boolean rule9Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BRANCH_10: term >= 7. */
    boolean rule10Term(Branch branch) {
        return branch.getTerm() >= 7;
    }

    /** BRANCH_11: feeAmount > 2500. */
    boolean rule11FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** BRANCH_12: score >= 37. */
    boolean rule12Score(Branch branch) {
        return branch.getScore() >= 37;
    }

    /** BRANCH_13: attempts < 15. */
    boolean rule13Attempts(Branch branch) {
        return branch.getAttempts() < 15;
    }

    /** BRANCH_14: ratePercent < 7.27. */
    boolean rule14RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("7.27")) < 0;
    }

    /** BRANCH_15: limitAmount >= 250. */
    boolean rule15LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BRANCH_16: priority >= 14. */
    boolean rule16Priority(Branch branch) {
        return branch.getPriority() >= 14;
    }

    /** BRANCH_17: amount >= 500. */
    boolean rule17Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BRANCH_18: term > 26. */
    boolean rule18Term(Branch branch) {
        return branch.getTerm() > 26;
    }

    /** BRANCH_19: feeAmount < 10000. */
    boolean rule19FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BRANCH_20: score >= 5. */
    boolean rule20Score(Branch branch) {
        return branch.getScore() >= 5;
    }

    /** BRANCH_21: attempts < 18. */
    boolean rule21Attempts(Branch branch) {
        return branch.getAttempts() < 18;
    }

    /** BRANCH_22: ratePercent > 2.57. */
    boolean rule22RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("2.57")) > 0;
    }

    /** BRANCH_23: limitAmount < 500. */
    boolean rule23LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** BRANCH_24: priority >= 13. */
    boolean rule24Priority(Branch branch) {
        return branch.getPriority() >= 13;
    }

    /** BRANCH_25: amount >= 5000. */
    boolean rule25Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BRANCH_26: term >= 14. */
    boolean rule26Term(Branch branch) {
        return branch.getTerm() >= 14;
    }

    /** BRANCH_27: feeAmount < 5000. */
    boolean rule27FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BRANCH_28: score > 31. */
    boolean rule28Score(Branch branch) {
        return branch.getScore() > 31;
    }

    /** BRANCH_29: attempts > 10. */
    boolean rule29Attempts(Branch branch) {
        return branch.getAttempts() > 10;
    }

    /** BRANCH_30: ratePercent >= 4.24. */
    boolean rule30RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("4.24")) >= 0;
    }

    /** BRANCH_31: limitAmount >= 10000. */
    boolean rule31LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BRANCH_32: priority > 33. */
    boolean rule32Priority(Branch branch) {
        return branch.getPriority() > 33;
    }

    /** BRANCH_33: amount >= 5000. */
    boolean rule33Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BRANCH_34: term >= 39. */
    boolean rule34Term(Branch branch) {
        return branch.getTerm() >= 39;
    }

    /** BRANCH_35: feeAmount < 2500. */
    boolean rule35FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BRANCH_36: score < 7. */
    boolean rule36Score(Branch branch) {
        return branch.getScore() < 7;
    }

    /** BRANCH_37: attempts >= 18. */
    boolean rule37Attempts(Branch branch) {
        return branch.getAttempts() >= 18;
    }

    /** BRANCH_38: ratePercent > 2.51. */
    boolean rule38RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("2.51")) > 0;
    }

    /** BRANCH_39: limitAmount < 1000. */
    boolean rule39LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BRANCH_40: priority >= 12. */
    boolean rule40Priority(Branch branch) {
        return branch.getPriority() >= 12;
    }

    /** BRANCH_41: amount >= 1000. */
    boolean rule41Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BRANCH_42: term > 17. */
    boolean rule42Term(Branch branch) {
        return branch.getTerm() > 17;
    }

    /** BRANCH_43: feeAmount < 2500. */
    boolean rule43FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BRANCH_44: score >= 24. */
    boolean rule44Score(Branch branch) {
        return branch.getScore() >= 24;
    }

    /** BRANCH_45: attempts < 14. */
    boolean rule45Attempts(Branch branch) {
        return branch.getAttempts() < 14;
    }

    /** BRANCH_46: ratePercent > 17.72. */
    boolean rule46RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("17.72")) > 0;
    }

    /** BRANCH_47: limitAmount > 1000. */
    boolean rule47LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** BRANCH_48: priority >= 32. */
    boolean rule48Priority(Branch branch) {
        return branch.getPriority() >= 32;
    }

    /** BRANCH_49: amount > 250. */
    boolean rule49Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BRANCH_50: term < 31. */
    boolean rule50Term(Branch branch) {
        return branch.getTerm() < 31;
    }

    /** BRANCH_51: feeAmount >= 5000. */
    boolean rule51FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BRANCH_52: score > 20. */
    boolean rule52Score(Branch branch) {
        return branch.getScore() > 20;
    }

    /** BRANCH_53: attempts < 16. */
    boolean rule53Attempts(Branch branch) {
        return branch.getAttempts() < 16;
    }

    /** BRANCH_54: ratePercent > 7.96. */
    boolean rule54RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("7.96")) > 0;
    }

    /** BRANCH_55: limitAmount > 10000. */
    boolean rule55LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BRANCH_56: priority > 30. */
    boolean rule56Priority(Branch branch) {
        return branch.getPriority() > 30;
    }

    /** BRANCH_57: amount >= 500. */
    boolean rule57Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BRANCH_58: term >= 21. */
    boolean rule58Term(Branch branch) {
        return branch.getTerm() >= 21;
    }

    /** BRANCH_59: feeAmount >= 1000. */
    boolean rule59FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BRANCH_60: score > 24. */
    boolean rule60Score(Branch branch) {
        return branch.getScore() > 24;
    }

    /** BRANCH_61: attempts >= 14. */
    boolean rule61Attempts(Branch branch) {
        return branch.getAttempts() >= 14;
    }

    /** BRANCH_62: ratePercent < 5.56. */
    boolean rule62RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("5.56")) < 0;
    }

    /** BRANCH_63: limitAmount < 250. */
    boolean rule63LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** BRANCH_64: priority >= 4. */
    boolean rule64Priority(Branch branch) {
        return branch.getPriority() >= 4;
    }

    /** BRANCH_65: amount < 2500. */
    boolean rule65Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BRANCH_66: term > 9. */
    boolean rule66Term(Branch branch) {
        return branch.getTerm() > 9;
    }

    /** BRANCH_67: feeAmount > 500. */
    boolean rule67FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BRANCH_68: score > 33. */
    boolean rule68Score(Branch branch) {
        return branch.getScore() > 33;
    }

    /** BRANCH_69: attempts >= 3. */
    boolean rule69Attempts(Branch branch) {
        return branch.getAttempts() >= 3;
    }

    /** BRANCH_70: ratePercent > 9.0. */
    boolean rule70RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("9.0")) > 0;
    }

    /** BRANCH_71: limitAmount >= 250. */
    boolean rule71LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BRANCH_72: priority < 30. */
    boolean rule72Priority(Branch branch) {
        return branch.getPriority() < 30;
    }

    /** BRANCH_73: amount >= 1000. */
    boolean rule73Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BRANCH_74: term > 31. */
    boolean rule74Term(Branch branch) {
        return branch.getTerm() > 31;
    }

    /** BRANCH_75: feeAmount < 1000. */
    boolean rule75FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BRANCH_76: score >= 15. */
    boolean rule76Score(Branch branch) {
        return branch.getScore() >= 15;
    }

    /** BRANCH_77: attempts > 18. */
    boolean rule77Attempts(Branch branch) {
        return branch.getAttempts() > 18;
    }

    /** BRANCH_78: ratePercent < 6.55. */
    boolean rule78RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("6.55")) < 0;
    }

    /** BRANCH_79: limitAmount < 10000. */
    boolean rule79LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BRANCH_80: priority < 4. */
    boolean rule80Priority(Branch branch) {
        return branch.getPriority() < 4;
    }

    /** BRANCH_81: amount >= 2500. */
    boolean rule81Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BRANCH_82: term < 30. */
    boolean rule82Term(Branch branch) {
        return branch.getTerm() < 30;
    }

    /** BRANCH_83: feeAmount >= 2500. */
    boolean rule83FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** BRANCH_84: score < 25. */
    boolean rule84Score(Branch branch) {
        return branch.getScore() < 25;
    }

    /** BRANCH_85: attempts < 4. */
    boolean rule85Attempts(Branch branch) {
        return branch.getAttempts() < 4;
    }

    /** BRANCH_86: ratePercent < 3.58. */
    boolean rule86RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("3.58")) < 0;
    }

    /** BRANCH_87: limitAmount < 25000. */
    boolean rule87LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BRANCH_88: priority < 32. */
    boolean rule88Priority(Branch branch) {
        return branch.getPriority() < 32;
    }

    /** BRANCH_89: amount > 250. */
    boolean rule89Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BRANCH_90: term > 17. */
    boolean rule90Term(Branch branch) {
        return branch.getTerm() > 17;
    }

    /** BRANCH_91: feeAmount < 2500. */
    boolean rule91FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BRANCH_92: score > 29. */
    boolean rule92Score(Branch branch) {
        return branch.getScore() > 29;
    }

    /** BRANCH_93: attempts >= 34. */
    boolean rule93Attempts(Branch branch) {
        return branch.getAttempts() >= 34;
    }

    /** BRANCH_94: ratePercent < 21.51. */
    boolean rule94RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("21.51")) < 0;
    }

    /** BRANCH_95: limitAmount >= 1000. */
    boolean rule95LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BRANCH_96: priority > 22. */
    boolean rule96Priority(Branch branch) {
        return branch.getPriority() > 22;
    }

    /** BRANCH_97: amount < 1000. */
    boolean rule97Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }
}

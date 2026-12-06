package com.ovenstead.branch.batch2.service;

import com.ovenstead.branch.batch2.domain.Branch;
import com.ovenstead.branch.batch2.repository.BranchRepository;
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
        if (rule1LimitAmount(branch)) {
            problems.add("BRANCH_01");
        }
        if (rule2Attempts(branch)) {
            problems.add("BRANCH_02");
        }
        if (rule3Score(branch)) {
            problems.add("BRANCH_03");
        }
        if (rule4Priority(branch)) {
            problems.add("BRANCH_04");
        }
        if (rule5Term(branch)) {
            problems.add("BRANCH_05");
        }
        if (rule6RatePercent(branch)) {
            problems.add("BRANCH_06");
        }
        if (rule7Amount(branch)) {
            problems.add("BRANCH_07");
        }
        if (rule8FeeAmount(branch)) {
            problems.add("BRANCH_08");
        }
        if (rule9LimitAmount(branch)) {
            problems.add("BRANCH_09");
        }
        if (rule10Attempts(branch)) {
            problems.add("BRANCH_10");
        }
        if (rule11Score(branch)) {
            problems.add("BRANCH_11");
        }
        if (rule12Priority(branch)) {
            problems.add("BRANCH_12");
        }
        if (rule13Term(branch)) {
            problems.add("BRANCH_13");
        }
        if (rule14RatePercent(branch)) {
            problems.add("BRANCH_14");
        }
        if (rule15Amount(branch)) {
            problems.add("BRANCH_15");
        }
        if (rule16FeeAmount(branch)) {
            problems.add("BRANCH_16");
        }
        if (rule17LimitAmount(branch)) {
            problems.add("BRANCH_17");
        }
        if (rule18Attempts(branch)) {
            problems.add("BRANCH_18");
        }
        if (rule19Score(branch)) {
            problems.add("BRANCH_19");
        }
        if (rule20Priority(branch)) {
            problems.add("BRANCH_20");
        }
        if (rule21Term(branch)) {
            problems.add("BRANCH_21");
        }
        if (rule22RatePercent(branch)) {
            problems.add("BRANCH_22");
        }
        if (rule23Amount(branch)) {
            problems.add("BRANCH_23");
        }
        if (rule24FeeAmount(branch)) {
            problems.add("BRANCH_24");
        }
        if (rule25LimitAmount(branch)) {
            problems.add("BRANCH_25");
        }
        if (rule26Attempts(branch)) {
            problems.add("BRANCH_26");
        }
        if (rule27Score(branch)) {
            problems.add("BRANCH_27");
        }
        if (rule28Priority(branch)) {
            problems.add("BRANCH_28");
        }
        if (rule29Term(branch)) {
            problems.add("BRANCH_29");
        }
        if (rule30RatePercent(branch)) {
            problems.add("BRANCH_30");
        }
        if (rule31Amount(branch)) {
            problems.add("BRANCH_31");
        }
        if (rule32FeeAmount(branch)) {
            problems.add("BRANCH_32");
        }
        if (rule33LimitAmount(branch)) {
            problems.add("BRANCH_33");
        }
        if (rule34Attempts(branch)) {
            problems.add("BRANCH_34");
        }
        if (rule35Score(branch)) {
            problems.add("BRANCH_35");
        }
        if (rule36Priority(branch)) {
            problems.add("BRANCH_36");
        }
        if (rule37Term(branch)) {
            problems.add("BRANCH_37");
        }
        if (rule38RatePercent(branch)) {
            problems.add("BRANCH_38");
        }
        if (rule39Amount(branch)) {
            problems.add("BRANCH_39");
        }
        if (rule40FeeAmount(branch)) {
            problems.add("BRANCH_40");
        }
        if (rule41LimitAmount(branch)) {
            problems.add("BRANCH_41");
        }
        if (rule42Attempts(branch)) {
            problems.add("BRANCH_42");
        }
        if (rule43Score(branch)) {
            problems.add("BRANCH_43");
        }
        if (rule44Priority(branch)) {
            problems.add("BRANCH_44");
        }
        if (rule45Term(branch)) {
            problems.add("BRANCH_45");
        }
        if (rule46RatePercent(branch)) {
            problems.add("BRANCH_46");
        }
        if (rule47Amount(branch)) {
            problems.add("BRANCH_47");
        }
        if (rule48FeeAmount(branch)) {
            problems.add("BRANCH_48");
        }
        if (rule49LimitAmount(branch)) {
            problems.add("BRANCH_49");
        }
        if (rule50Attempts(branch)) {
            problems.add("BRANCH_50");
        }
        if (rule51Score(branch)) {
            problems.add("BRANCH_51");
        }
        if (rule52Priority(branch)) {
            problems.add("BRANCH_52");
        }
        if (rule53Term(branch)) {
            problems.add("BRANCH_53");
        }
        if (rule54RatePercent(branch)) {
            problems.add("BRANCH_54");
        }
        if (rule55Amount(branch)) {
            problems.add("BRANCH_55");
        }
        if (rule56FeeAmount(branch)) {
            problems.add("BRANCH_56");
        }
        if (rule57LimitAmount(branch)) {
            problems.add("BRANCH_57");
        }
        if (rule58Attempts(branch)) {
            problems.add("BRANCH_58");
        }
        if (rule59Score(branch)) {
            problems.add("BRANCH_59");
        }
        if (rule60Priority(branch)) {
            problems.add("BRANCH_60");
        }
        if (rule61Term(branch)) {
            problems.add("BRANCH_61");
        }
        if (rule62RatePercent(branch)) {
            problems.add("BRANCH_62");
        }
        if (rule63Amount(branch)) {
            problems.add("BRANCH_63");
        }
        if (rule64FeeAmount(branch)) {
            problems.add("BRANCH_64");
        }
        if (rule65LimitAmount(branch)) {
            problems.add("BRANCH_65");
        }
        if (rule66Attempts(branch)) {
            problems.add("BRANCH_66");
        }
        if (rule67Score(branch)) {
            problems.add("BRANCH_67");
        }
        if (rule68Priority(branch)) {
            problems.add("BRANCH_68");
        }
        if (rule69Term(branch)) {
            problems.add("BRANCH_69");
        }
        if (rule70RatePercent(branch)) {
            problems.add("BRANCH_70");
        }
        if (rule71Amount(branch)) {
            problems.add("BRANCH_71");
        }
        if (rule72FeeAmount(branch)) {
            problems.add("BRANCH_72");
        }
        if (rule73LimitAmount(branch)) {
            problems.add("BRANCH_73");
        }
        if (rule74Attempts(branch)) {
            problems.add("BRANCH_74");
        }
        if (rule75Score(branch)) {
            problems.add("BRANCH_75");
        }
        if (rule76Priority(branch)) {
            problems.add("BRANCH_76");
        }
        if (rule77Term(branch)) {
            problems.add("BRANCH_77");
        }
        if (rule78RatePercent(branch)) {
            problems.add("BRANCH_78");
        }
        if (rule79Amount(branch)) {
            problems.add("BRANCH_79");
        }
        if (rule80FeeAmount(branch)) {
            problems.add("BRANCH_80");
        }
        if (rule81LimitAmount(branch)) {
            problems.add("BRANCH_81");
        }
        if (rule82Attempts(branch)) {
            problems.add("BRANCH_82");
        }
        if (rule83Score(branch)) {
            problems.add("BRANCH_83");
        }
        if (rule84Priority(branch)) {
            problems.add("BRANCH_84");
        }
        if (rule85Term(branch)) {
            problems.add("BRANCH_85");
        }
        if (rule86RatePercent(branch)) {
            problems.add("BRANCH_86");
        }
        if (rule87Amount(branch)) {
            problems.add("BRANCH_87");
        }
        if (rule88FeeAmount(branch)) {
            problems.add("BRANCH_88");
        }
        if (rule89LimitAmount(branch)) {
            problems.add("BRANCH_89");
        }
        if (rule90Attempts(branch)) {
            problems.add("BRANCH_90");
        }
        if (rule91Score(branch)) {
            problems.add("BRANCH_91");
        }
        if (rule92Priority(branch)) {
            problems.add("BRANCH_92");
        }
        if (rule93Term(branch)) {
            problems.add("BRANCH_93");
        }
        if (rule94RatePercent(branch)) {
            problems.add("BRANCH_94");
        }
        if (rule95Amount(branch)) {
            problems.add("BRANCH_95");
        }
        if (rule96FeeAmount(branch)) {
            problems.add("BRANCH_96");
        }
        if (rule97LimitAmount(branch)) {
            problems.add("BRANCH_97");
        }
        if (rule98Attempts(branch)) {
            problems.add("BRANCH_98");
        }
        return problems;
    }

    /** BRANCH_01: limitAmount > 25000. */
    boolean rule1LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BRANCH_02: attempts < 10. */
    boolean rule2Attempts(Branch branch) {
        return branch.getAttempts() < 10;
    }

    /** BRANCH_03: score >= 25. */
    boolean rule3Score(Branch branch) {
        return branch.getScore() >= 25;
    }

    /** BRANCH_04: priority >= 18. */
    boolean rule4Priority(Branch branch) {
        return branch.getPriority() >= 18;
    }

    /** BRANCH_05: term < 8. */
    boolean rule5Term(Branch branch) {
        return branch.getTerm() < 8;
    }

    /** BRANCH_06: ratePercent < 28.7. */
    boolean rule6RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("28.7")) < 0;
    }

    /** BRANCH_07: amount >= 10000. */
    boolean rule7Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BRANCH_08: feeAmount > 10000. */
    boolean rule8FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** BRANCH_09: limitAmount > 5000. */
    boolean rule9LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BRANCH_10: attempts > 10. */
    boolean rule10Attempts(Branch branch) {
        return branch.getAttempts() > 10;
    }

    /** BRANCH_11: score > 20. */
    boolean rule11Score(Branch branch) {
        return branch.getScore() > 20;
    }

    /** BRANCH_12: priority >= 37. */
    boolean rule12Priority(Branch branch) {
        return branch.getPriority() >= 37;
    }

    /** BRANCH_13: term >= 39. */
    boolean rule13Term(Branch branch) {
        return branch.getTerm() >= 39;
    }

    /** BRANCH_14: ratePercent >= 20.73. */
    boolean rule14RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("20.73")) >= 0;
    }

    /** BRANCH_15: amount < 500. */
    boolean rule15Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** BRANCH_16: feeAmount > 1000. */
    boolean rule16FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** BRANCH_17: limitAmount >= 1000. */
    boolean rule17LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BRANCH_18: attempts < 3. */
    boolean rule18Attempts(Branch branch) {
        return branch.getAttempts() < 3;
    }

    /** BRANCH_19: score > 3. */
    boolean rule19Score(Branch branch) {
        return branch.getScore() > 3;
    }

    /** BRANCH_20: priority >= 22. */
    boolean rule20Priority(Branch branch) {
        return branch.getPriority() >= 22;
    }

    /** BRANCH_21: term > 35. */
    boolean rule21Term(Branch branch) {
        return branch.getTerm() > 35;
    }

    /** BRANCH_22: ratePercent > 14.11. */
    boolean rule22RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("14.11")) > 0;
    }

    /** BRANCH_23: amount > 5000. */
    boolean rule23Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BRANCH_24: feeAmount > 250. */
    boolean rule24FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BRANCH_25: limitAmount >= 250. */
    boolean rule25LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** BRANCH_26: attempts > 39. */
    boolean rule26Attempts(Branch branch) {
        return branch.getAttempts() > 39;
    }

    /** BRANCH_27: score < 4. */
    boolean rule27Score(Branch branch) {
        return branch.getScore() < 4;
    }

    /** BRANCH_28: priority > 30. */
    boolean rule28Priority(Branch branch) {
        return branch.getPriority() > 30;
    }

    /** BRANCH_29: term < 38. */
    boolean rule29Term(Branch branch) {
        return branch.getTerm() < 38;
    }

    /** BRANCH_30: ratePercent > 28.22. */
    boolean rule30RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("28.22")) > 0;
    }

    /** BRANCH_31: amount > 250. */
    boolean rule31Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BRANCH_32: feeAmount >= 500. */
    boolean rule32FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BRANCH_33: limitAmount >= 25000. */
    boolean rule33LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BRANCH_34: attempts > 30. */
    boolean rule34Attempts(Branch branch) {
        return branch.getAttempts() > 30;
    }

    /** BRANCH_35: score > 16. */
    boolean rule35Score(Branch branch) {
        return branch.getScore() > 16;
    }

    /** BRANCH_36: priority > 4. */
    boolean rule36Priority(Branch branch) {
        return branch.getPriority() > 4;
    }

    /** BRANCH_37: term < 12. */
    boolean rule37Term(Branch branch) {
        return branch.getTerm() < 12;
    }

    /** BRANCH_38: ratePercent > 27.95. */
    boolean rule38RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("27.95")) > 0;
    }

    /** BRANCH_39: amount >= 1000. */
    boolean rule39Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BRANCH_40: feeAmount > 5000. */
    boolean rule40FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BRANCH_41: limitAmount >= 10000. */
    boolean rule41LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BRANCH_42: attempts >= 30. */
    boolean rule42Attempts(Branch branch) {
        return branch.getAttempts() >= 30;
    }

    /** BRANCH_43: score > 11. */
    boolean rule43Score(Branch branch) {
        return branch.getScore() > 11;
    }

    /** BRANCH_44: priority >= 32. */
    boolean rule44Priority(Branch branch) {
        return branch.getPriority() >= 32;
    }

    /** BRANCH_45: term > 3. */
    boolean rule45Term(Branch branch) {
        return branch.getTerm() > 3;
    }

    /** BRANCH_46: ratePercent >= 18.78. */
    boolean rule46RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("18.78")) >= 0;
    }

    /** BRANCH_47: amount > 500. */
    boolean rule47Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** BRANCH_48: feeAmount < 10000. */
    boolean rule48FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** BRANCH_49: limitAmount >= 5000. */
    boolean rule49LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BRANCH_50: attempts >= 29. */
    boolean rule50Attempts(Branch branch) {
        return branch.getAttempts() >= 29;
    }

    /** BRANCH_51: score >= 16. */
    boolean rule51Score(Branch branch) {
        return branch.getScore() >= 16;
    }

    /** BRANCH_52: priority < 30. */
    boolean rule52Priority(Branch branch) {
        return branch.getPriority() < 30;
    }

    /** BRANCH_53: term > 33. */
    boolean rule53Term(Branch branch) {
        return branch.getTerm() > 33;
    }

    /** BRANCH_54: ratePercent < 22.41. */
    boolean rule54RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("22.41")) < 0;
    }

    /** BRANCH_55: amount >= 1000. */
    boolean rule55Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BRANCH_56: feeAmount >= 5000. */
    boolean rule56FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** BRANCH_57: limitAmount < 2500. */
    boolean rule57LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BRANCH_58: attempts >= 31. */
    boolean rule58Attempts(Branch branch) {
        return branch.getAttempts() >= 31;
    }

    /** BRANCH_59: score < 11. */
    boolean rule59Score(Branch branch) {
        return branch.getScore() < 11;
    }

    /** BRANCH_60: priority < 20. */
    boolean rule60Priority(Branch branch) {
        return branch.getPriority() < 20;
    }

    /** BRANCH_61: term < 31. */
    boolean rule61Term(Branch branch) {
        return branch.getTerm() < 31;
    }

    /** BRANCH_62: ratePercent < 6.36. */
    boolean rule62RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("6.36")) < 0;
    }

    /** BRANCH_63: amount < 5000. */
    boolean rule63Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** BRANCH_64: feeAmount >= 1000. */
    boolean rule64FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** BRANCH_65: limitAmount < 25000. */
    boolean rule65LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BRANCH_66: attempts < 19. */
    boolean rule66Attempts(Branch branch) {
        return branch.getAttempts() < 19;
    }

    /** BRANCH_67: score < 29. */
    boolean rule67Score(Branch branch) {
        return branch.getScore() < 29;
    }

    /** BRANCH_68: priority < 19. */
    boolean rule68Priority(Branch branch) {
        return branch.getPriority() < 19;
    }

    /** BRANCH_69: term >= 11. */
    boolean rule69Term(Branch branch) {
        return branch.getTerm() >= 11;
    }

    /** BRANCH_70: ratePercent > 5.07. */
    boolean rule70RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("5.07")) > 0;
    }

    /** BRANCH_71: amount >= 10000. */
    boolean rule71Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** BRANCH_72: feeAmount >= 25000. */
    boolean rule72FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** BRANCH_73: limitAmount >= 500. */
    boolean rule73LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BRANCH_74: attempts >= 36. */
    boolean rule74Attempts(Branch branch) {
        return branch.getAttempts() >= 36;
    }

    /** BRANCH_75: score < 23. */
    boolean rule75Score(Branch branch) {
        return branch.getScore() < 23;
    }

    /** BRANCH_76: priority > 2. */
    boolean rule76Priority(Branch branch) {
        return branch.getPriority() > 2;
    }

    /** BRANCH_77: term > 9. */
    boolean rule77Term(Branch branch) {
        return branch.getTerm() > 9;
    }

    /** BRANCH_78: ratePercent >= 27.23. */
    boolean rule78RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("27.23")) >= 0;
    }

    /** BRANCH_79: amount < 1000. */
    boolean rule79Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** BRANCH_80: feeAmount < 25000. */
    boolean rule80FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** BRANCH_81: limitAmount > 250. */
    boolean rule81LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** BRANCH_82: attempts > 34. */
    boolean rule82Attempts(Branch branch) {
        return branch.getAttempts() > 34;
    }

    /** BRANCH_83: score >= 23. */
    boolean rule83Score(Branch branch) {
        return branch.getScore() >= 23;
    }

    /** BRANCH_84: priority < 20. */
    boolean rule84Priority(Branch branch) {
        return branch.getPriority() < 20;
    }

    /** BRANCH_85: term > 18. */
    boolean rule85Term(Branch branch) {
        return branch.getTerm() > 18;
    }

    /** BRANCH_86: ratePercent >= 18.57. */
    boolean rule86RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("18.57")) >= 0;
    }

    /** BRANCH_87: amount < 500. */
    boolean rule87Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** BRANCH_88: feeAmount > 5000. */
    boolean rule88FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** BRANCH_89: limitAmount < 2500. */
    boolean rule89LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** BRANCH_90: attempts < 9. */
    boolean rule90Attempts(Branch branch) {
        return branch.getAttempts() < 9;
    }

    /** BRANCH_91: score >= 6. */
    boolean rule91Score(Branch branch) {
        return branch.getScore() >= 6;
    }

    /** BRANCH_92: priority < 15. */
    boolean rule92Priority(Branch branch) {
        return branch.getPriority() < 15;
    }

    /** BRANCH_93: term > 11. */
    boolean rule93Term(Branch branch) {
        return branch.getTerm() > 11;
    }

    /** BRANCH_94: ratePercent < 3.86. */
    boolean rule94RatePercent(Branch branch) {
        return branch.getRatePercent() != null && branch.getRatePercent().compareTo(new BigDecimal("3.86")) < 0;
    }

    /** BRANCH_95: amount > 25000. */
    boolean rule95Amount(Branch branch) {
        return branch.getAmount() != null && branch.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** BRANCH_96: feeAmount < 500. */
    boolean rule96FeeAmount(Branch branch) {
        return branch.getFeeAmount() != null && branch.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** BRANCH_97: limitAmount >= 500. */
    boolean rule97LimitAmount(Branch branch) {
        return branch.getLimitAmount() != null && branch.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** BRANCH_98: attempts > 33. */
    boolean rule98Attempts(Branch branch) {
        return branch.getAttempts() > 33;
    }
}

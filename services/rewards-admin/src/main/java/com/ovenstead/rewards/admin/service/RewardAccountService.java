package com.ovenstead.rewards.admin.service;

import com.ovenstead.rewards.admin.domain.RewardAccount;
import com.ovenstead.rewards.admin.repository.RewardAccountRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for RewardAccount. Thresholds agreed with the rewards product owner. */
public class RewardAccountService {

    private final RewardAccountRepository repository;

    public RewardAccountService(RewardAccountRepository repository) {
        this.repository = repository;
    }

    public RewardAccount create(RewardAccount rewardAccount) {
        List<String> problems = validate(rewardAccount);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(rewardAccount);
    }

    public List<String> validate(RewardAccount rewardAccount) {
        List<String> problems = new ArrayList<>();
        if (rule1LimitAmount(rewardAccount)) {
            problems.add("REWARD_01");
        }
        if (rule2Attempts(rewardAccount)) {
            problems.add("REWARD_02");
        }
        if (rule3Priority(rewardAccount)) {
            problems.add("REWARD_03");
        }
        if (rule4Term(rewardAccount)) {
            problems.add("REWARD_04");
        }
        if (rule5FeeAmount(rewardAccount)) {
            problems.add("REWARD_05");
        }
        if (rule6Score(rewardAccount)) {
            problems.add("REWARD_06");
        }
        if (rule7Amount(rewardAccount)) {
            problems.add("REWARD_07");
        }
        if (rule8RatePercent(rewardAccount)) {
            problems.add("REWARD_08");
        }
        if (rule9LimitAmount(rewardAccount)) {
            problems.add("REWARD_09");
        }
        if (rule10Attempts(rewardAccount)) {
            problems.add("REWARD_10");
        }
        if (rule11Priority(rewardAccount)) {
            problems.add("REWARD_11");
        }
        if (rule12Term(rewardAccount)) {
            problems.add("REWARD_12");
        }
        if (rule13FeeAmount(rewardAccount)) {
            problems.add("REWARD_13");
        }
        if (rule14Score(rewardAccount)) {
            problems.add("REWARD_14");
        }
        if (rule15Amount(rewardAccount)) {
            problems.add("REWARD_15");
        }
        if (rule16RatePercent(rewardAccount)) {
            problems.add("REWARD_16");
        }
        if (rule17LimitAmount(rewardAccount)) {
            problems.add("REWARD_17");
        }
        if (rule18Attempts(rewardAccount)) {
            problems.add("REWARD_18");
        }
        if (rule19Priority(rewardAccount)) {
            problems.add("REWARD_19");
        }
        if (rule20Term(rewardAccount)) {
            problems.add("REWARD_20");
        }
        if (rule21FeeAmount(rewardAccount)) {
            problems.add("REWARD_21");
        }
        if (rule22Score(rewardAccount)) {
            problems.add("REWARD_22");
        }
        if (rule23Amount(rewardAccount)) {
            problems.add("REWARD_23");
        }
        if (rule24RatePercent(rewardAccount)) {
            problems.add("REWARD_24");
        }
        if (rule25LimitAmount(rewardAccount)) {
            problems.add("REWARD_25");
        }
        if (rule26Attempts(rewardAccount)) {
            problems.add("REWARD_26");
        }
        if (rule27Priority(rewardAccount)) {
            problems.add("REWARD_27");
        }
        if (rule28Term(rewardAccount)) {
            problems.add("REWARD_28");
        }
        if (rule29FeeAmount(rewardAccount)) {
            problems.add("REWARD_29");
        }
        if (rule30Score(rewardAccount)) {
            problems.add("REWARD_30");
        }
        if (rule31Amount(rewardAccount)) {
            problems.add("REWARD_31");
        }
        if (rule32RatePercent(rewardAccount)) {
            problems.add("REWARD_32");
        }
        if (rule33LimitAmount(rewardAccount)) {
            problems.add("REWARD_33");
        }
        if (rule34Attempts(rewardAccount)) {
            problems.add("REWARD_34");
        }
        if (rule35Priority(rewardAccount)) {
            problems.add("REWARD_35");
        }
        if (rule36Term(rewardAccount)) {
            problems.add("REWARD_36");
        }
        if (rule37FeeAmount(rewardAccount)) {
            problems.add("REWARD_37");
        }
        if (rule38Score(rewardAccount)) {
            problems.add("REWARD_38");
        }
        if (rule39Amount(rewardAccount)) {
            problems.add("REWARD_39");
        }
        if (rule40RatePercent(rewardAccount)) {
            problems.add("REWARD_40");
        }
        if (rule41LimitAmount(rewardAccount)) {
            problems.add("REWARD_41");
        }
        if (rule42Attempts(rewardAccount)) {
            problems.add("REWARD_42");
        }
        if (rule43Priority(rewardAccount)) {
            problems.add("REWARD_43");
        }
        if (rule44Term(rewardAccount)) {
            problems.add("REWARD_44");
        }
        if (rule45FeeAmount(rewardAccount)) {
            problems.add("REWARD_45");
        }
        if (rule46Score(rewardAccount)) {
            problems.add("REWARD_46");
        }
        if (rule47Amount(rewardAccount)) {
            problems.add("REWARD_47");
        }
        if (rule48RatePercent(rewardAccount)) {
            problems.add("REWARD_48");
        }
        if (rule49LimitAmount(rewardAccount)) {
            problems.add("REWARD_49");
        }
        if (rule50Attempts(rewardAccount)) {
            problems.add("REWARD_50");
        }
        if (rule51Priority(rewardAccount)) {
            problems.add("REWARD_51");
        }
        if (rule52Term(rewardAccount)) {
            problems.add("REWARD_52");
        }
        if (rule53FeeAmount(rewardAccount)) {
            problems.add("REWARD_53");
        }
        if (rule54Score(rewardAccount)) {
            problems.add("REWARD_54");
        }
        if (rule55Amount(rewardAccount)) {
            problems.add("REWARD_55");
        }
        if (rule56RatePercent(rewardAccount)) {
            problems.add("REWARD_56");
        }
        if (rule57LimitAmount(rewardAccount)) {
            problems.add("REWARD_57");
        }
        if (rule58Attempts(rewardAccount)) {
            problems.add("REWARD_58");
        }
        if (rule59Priority(rewardAccount)) {
            problems.add("REWARD_59");
        }
        if (rule60Term(rewardAccount)) {
            problems.add("REWARD_60");
        }
        if (rule61FeeAmount(rewardAccount)) {
            problems.add("REWARD_61");
        }
        if (rule62Score(rewardAccount)) {
            problems.add("REWARD_62");
        }
        if (rule63Amount(rewardAccount)) {
            problems.add("REWARD_63");
        }
        if (rule64RatePercent(rewardAccount)) {
            problems.add("REWARD_64");
        }
        if (rule65LimitAmount(rewardAccount)) {
            problems.add("REWARD_65");
        }
        if (rule66Attempts(rewardAccount)) {
            problems.add("REWARD_66");
        }
        if (rule67Priority(rewardAccount)) {
            problems.add("REWARD_67");
        }
        if (rule68Term(rewardAccount)) {
            problems.add("REWARD_68");
        }
        if (rule69FeeAmount(rewardAccount)) {
            problems.add("REWARD_69");
        }
        if (rule70Score(rewardAccount)) {
            problems.add("REWARD_70");
        }
        if (rule71Amount(rewardAccount)) {
            problems.add("REWARD_71");
        }
        if (rule72RatePercent(rewardAccount)) {
            problems.add("REWARD_72");
        }
        if (rule73LimitAmount(rewardAccount)) {
            problems.add("REWARD_73");
        }
        if (rule74Attempts(rewardAccount)) {
            problems.add("REWARD_74");
        }
        if (rule75Priority(rewardAccount)) {
            problems.add("REWARD_75");
        }
        if (rule76Term(rewardAccount)) {
            problems.add("REWARD_76");
        }
        if (rule77FeeAmount(rewardAccount)) {
            problems.add("REWARD_77");
        }
        if (rule78Score(rewardAccount)) {
            problems.add("REWARD_78");
        }
        if (rule79Amount(rewardAccount)) {
            problems.add("REWARD_79");
        }
        if (rule80RatePercent(rewardAccount)) {
            problems.add("REWARD_80");
        }
        if (rule81LimitAmount(rewardAccount)) {
            problems.add("REWARD_81");
        }
        if (rule82Attempts(rewardAccount)) {
            problems.add("REWARD_82");
        }
        if (rule83Priority(rewardAccount)) {
            problems.add("REWARD_83");
        }
        if (rule84Term(rewardAccount)) {
            problems.add("REWARD_84");
        }
        if (rule85FeeAmount(rewardAccount)) {
            problems.add("REWARD_85");
        }
        if (rule86Score(rewardAccount)) {
            problems.add("REWARD_86");
        }
        if (rule87Amount(rewardAccount)) {
            problems.add("REWARD_87");
        }
        if (rule88RatePercent(rewardAccount)) {
            problems.add("REWARD_88");
        }
        if (rule89LimitAmount(rewardAccount)) {
            problems.add("REWARD_89");
        }
        if (rule90Attempts(rewardAccount)) {
            problems.add("REWARD_90");
        }
        if (rule91Priority(rewardAccount)) {
            problems.add("REWARD_91");
        }
        if (rule92Term(rewardAccount)) {
            problems.add("REWARD_92");
        }
        if (rule93FeeAmount(rewardAccount)) {
            problems.add("REWARD_93");
        }
        if (rule94Score(rewardAccount)) {
            problems.add("REWARD_94");
        }
        if (rule95Amount(rewardAccount)) {
            problems.add("REWARD_95");
        }
        if (rule96RatePercent(rewardAccount)) {
            problems.add("REWARD_96");
        }
        if (rule97LimitAmount(rewardAccount)) {
            problems.add("REWARD_97");
        }
        return problems;
    }

    /** REWARD_01: limitAmount < 500. */
    boolean rule1LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REWARD_02: attempts < 17. */
    boolean rule2Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() < 17;
    }

    /** REWARD_03: priority > 29. */
    boolean rule3Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() > 29;
    }

    /** REWARD_04: term >= 29. */
    boolean rule4Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() >= 29;
    }

    /** REWARD_05: feeAmount < 2500. */
    boolean rule5FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REWARD_06: score > 16. */
    boolean rule6Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() > 16;
    }

    /** REWARD_07: amount >= 5000. */
    boolean rule7Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REWARD_08: ratePercent >= 9.24. */
    boolean rule8RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("9.24")) >= 0;
    }

    /** REWARD_09: limitAmount >= 1000. */
    boolean rule9LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REWARD_10: attempts >= 21. */
    boolean rule10Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() >= 21;
    }

    /** REWARD_11: priority < 22. */
    boolean rule11Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() < 22;
    }

    /** REWARD_12: term < 27. */
    boolean rule12Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() < 27;
    }

    /** REWARD_13: feeAmount < 25000. */
    boolean rule13FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REWARD_14: score >= 36. */
    boolean rule14Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() >= 36;
    }

    /** REWARD_15: amount >= 250. */
    boolean rule15Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REWARD_16: ratePercent < 20.17. */
    boolean rule16RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("20.17")) < 0;
    }

    /** REWARD_17: limitAmount >= 5000. */
    boolean rule17LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REWARD_18: attempts > 10. */
    boolean rule18Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() > 10;
    }

    /** REWARD_19: priority >= 15. */
    boolean rule19Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() >= 15;
    }

    /** REWARD_20: term > 6. */
    boolean rule20Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() > 6;
    }

    /** REWARD_21: feeAmount > 5000. */
    boolean rule21FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REWARD_22: score >= 14. */
    boolean rule22Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() >= 14;
    }

    /** REWARD_23: amount >= 25000. */
    boolean rule23Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REWARD_24: ratePercent >= 24.33. */
    boolean rule24RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("24.33")) >= 0;
    }

    /** REWARD_25: limitAmount < 25000. */
    boolean rule25LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REWARD_26: attempts < 40. */
    boolean rule26Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() < 40;
    }

    /** REWARD_27: priority >= 10. */
    boolean rule27Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() >= 10;
    }

    /** REWARD_28: term < 32. */
    boolean rule28Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() < 32;
    }

    /** REWARD_29: feeAmount >= 10000. */
    boolean rule29FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REWARD_30: score >= 15. */
    boolean rule30Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() >= 15;
    }

    /** REWARD_31: amount < 1000. */
    boolean rule31Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REWARD_32: ratePercent < 22.78. */
    boolean rule32RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("22.78")) < 0;
    }

    /** REWARD_33: limitAmount > 500. */
    boolean rule33LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REWARD_34: attempts < 18. */
    boolean rule34Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() < 18;
    }

    /** REWARD_35: priority >= 13. */
    boolean rule35Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() >= 13;
    }

    /** REWARD_36: term > 28. */
    boolean rule36Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() > 28;
    }

    /** REWARD_37: feeAmount >= 2500. */
    boolean rule37FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REWARD_38: score > 13. */
    boolean rule38Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() > 13;
    }

    /** REWARD_39: amount >= 500. */
    boolean rule39Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REWARD_40: ratePercent >= 11.03. */
    boolean rule40RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("11.03")) >= 0;
    }

    /** REWARD_41: limitAmount >= 5000. */
    boolean rule41LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REWARD_42: attempts > 9. */
    boolean rule42Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() > 9;
    }

    /** REWARD_43: priority >= 26. */
    boolean rule43Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() >= 26;
    }

    /** REWARD_44: term >= 30. */
    boolean rule44Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() >= 30;
    }

    /** REWARD_45: feeAmount >= 250. */
    boolean rule45FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REWARD_46: score > 18. */
    boolean rule46Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() > 18;
    }

    /** REWARD_47: amount >= 1000. */
    boolean rule47Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REWARD_48: ratePercent < 1.41. */
    boolean rule48RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("1.41")) < 0;
    }

    /** REWARD_49: limitAmount >= 250. */
    boolean rule49LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REWARD_50: attempts >= 38. */
    boolean rule50Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() >= 38;
    }

    /** REWARD_51: priority > 7. */
    boolean rule51Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() > 7;
    }

    /** REWARD_52: term > 11. */
    boolean rule52Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() > 11;
    }

    /** REWARD_53: feeAmount >= 250. */
    boolean rule53FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REWARD_54: score >= 21. */
    boolean rule54Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() >= 21;
    }

    /** REWARD_55: amount >= 500. */
    boolean rule55Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REWARD_56: ratePercent >= 17.97. */
    boolean rule56RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("17.97")) >= 0;
    }

    /** REWARD_57: limitAmount >= 250. */
    boolean rule57LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REWARD_58: attempts < 24. */
    boolean rule58Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() < 24;
    }

    /** REWARD_59: priority >= 16. */
    boolean rule59Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() >= 16;
    }

    /** REWARD_60: term > 17. */
    boolean rule60Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() > 17;
    }

    /** REWARD_61: feeAmount < 250. */
    boolean rule61FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REWARD_62: score < 6. */
    boolean rule62Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() < 6;
    }

    /** REWARD_63: amount < 500. */
    boolean rule63Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REWARD_64: ratePercent > 16.23. */
    boolean rule64RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("16.23")) > 0;
    }

    /** REWARD_65: limitAmount < 500. */
    boolean rule65LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REWARD_66: attempts < 17. */
    boolean rule66Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() < 17;
    }

    /** REWARD_67: priority >= 10. */
    boolean rule67Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() >= 10;
    }

    /** REWARD_68: term >= 38. */
    boolean rule68Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() >= 38;
    }

    /** REWARD_69: feeAmount >= 5000. */
    boolean rule69FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REWARD_70: score < 27. */
    boolean rule70Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() < 27;
    }

    /** REWARD_71: amount < 25000. */
    boolean rule71Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REWARD_72: ratePercent > 27.18. */
    boolean rule72RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("27.18")) > 0;
    }

    /** REWARD_73: limitAmount >= 25000. */
    boolean rule73LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REWARD_74: attempts > 38. */
    boolean rule74Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() > 38;
    }

    /** REWARD_75: priority >= 36. */
    boolean rule75Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() >= 36;
    }

    /** REWARD_76: term >= 9. */
    boolean rule76Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() >= 9;
    }

    /** REWARD_77: feeAmount < 10000. */
    boolean rule77FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REWARD_78: score > 39. */
    boolean rule78Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() > 39;
    }

    /** REWARD_79: amount >= 25000. */
    boolean rule79Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REWARD_80: ratePercent > 17.96. */
    boolean rule80RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("17.96")) > 0;
    }

    /** REWARD_81: limitAmount > 1000. */
    boolean rule81LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REWARD_82: attempts >= 38. */
    boolean rule82Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() >= 38;
    }

    /** REWARD_83: priority > 2. */
    boolean rule83Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() > 2;
    }

    /** REWARD_84: term >= 7. */
    boolean rule84Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() >= 7;
    }

    /** REWARD_85: feeAmount >= 25000. */
    boolean rule85FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REWARD_86: score >= 8. */
    boolean rule86Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() >= 8;
    }

    /** REWARD_87: amount >= 1000. */
    boolean rule87Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REWARD_88: ratePercent >= 4.1. */
    boolean rule88RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("4.1")) >= 0;
    }

    /** REWARD_89: limitAmount >= 25000. */
    boolean rule89LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REWARD_90: attempts < 2. */
    boolean rule90Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() < 2;
    }

    /** REWARD_91: priority < 36. */
    boolean rule91Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() < 36;
    }

    /** REWARD_92: term >= 5. */
    boolean rule92Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() >= 5;
    }

    /** REWARD_93: feeAmount > 2500. */
    boolean rule93FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REWARD_94: score > 28. */
    boolean rule94Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() > 28;
    }

    /** REWARD_95: amount >= 1000. */
    boolean rule95Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REWARD_96: ratePercent > 4.53. */
    boolean rule96RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("4.53")) > 0;
    }

    /** REWARD_97: limitAmount < 250. */
    boolean rule97LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }
}

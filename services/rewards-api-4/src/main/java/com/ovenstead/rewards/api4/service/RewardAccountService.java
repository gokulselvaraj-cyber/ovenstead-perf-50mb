package com.ovenstead.rewards.api4.service;

import com.ovenstead.rewards.api4.domain.RewardAccount;
import com.ovenstead.rewards.api4.repository.RewardAccountRepository;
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
        if (rule1RatePercent(rewardAccount)) {
            problems.add("REWARD_01");
        }
        if (rule2Amount(rewardAccount)) {
            problems.add("REWARD_02");
        }
        if (rule3Score(rewardAccount)) {
            problems.add("REWARD_03");
        }
        if (rule4Attempts(rewardAccount)) {
            problems.add("REWARD_04");
        }
        if (rule5Term(rewardAccount)) {
            problems.add("REWARD_05");
        }
        if (rule6Priority(rewardAccount)) {
            problems.add("REWARD_06");
        }
        if (rule7LimitAmount(rewardAccount)) {
            problems.add("REWARD_07");
        }
        if (rule8FeeAmount(rewardAccount)) {
            problems.add("REWARD_08");
        }
        if (rule9RatePercent(rewardAccount)) {
            problems.add("REWARD_09");
        }
        if (rule10Amount(rewardAccount)) {
            problems.add("REWARD_10");
        }
        if (rule11Score(rewardAccount)) {
            problems.add("REWARD_11");
        }
        if (rule12Attempts(rewardAccount)) {
            problems.add("REWARD_12");
        }
        if (rule13Term(rewardAccount)) {
            problems.add("REWARD_13");
        }
        if (rule14Priority(rewardAccount)) {
            problems.add("REWARD_14");
        }
        if (rule15LimitAmount(rewardAccount)) {
            problems.add("REWARD_15");
        }
        if (rule16FeeAmount(rewardAccount)) {
            problems.add("REWARD_16");
        }
        if (rule17RatePercent(rewardAccount)) {
            problems.add("REWARD_17");
        }
        if (rule18Amount(rewardAccount)) {
            problems.add("REWARD_18");
        }
        if (rule19Score(rewardAccount)) {
            problems.add("REWARD_19");
        }
        if (rule20Attempts(rewardAccount)) {
            problems.add("REWARD_20");
        }
        if (rule21Term(rewardAccount)) {
            problems.add("REWARD_21");
        }
        if (rule22Priority(rewardAccount)) {
            problems.add("REWARD_22");
        }
        if (rule23LimitAmount(rewardAccount)) {
            problems.add("REWARD_23");
        }
        if (rule24FeeAmount(rewardAccount)) {
            problems.add("REWARD_24");
        }
        if (rule25RatePercent(rewardAccount)) {
            problems.add("REWARD_25");
        }
        if (rule26Amount(rewardAccount)) {
            problems.add("REWARD_26");
        }
        if (rule27Score(rewardAccount)) {
            problems.add("REWARD_27");
        }
        if (rule28Attempts(rewardAccount)) {
            problems.add("REWARD_28");
        }
        if (rule29Term(rewardAccount)) {
            problems.add("REWARD_29");
        }
        if (rule30Priority(rewardAccount)) {
            problems.add("REWARD_30");
        }
        if (rule31LimitAmount(rewardAccount)) {
            problems.add("REWARD_31");
        }
        if (rule32FeeAmount(rewardAccount)) {
            problems.add("REWARD_32");
        }
        if (rule33RatePercent(rewardAccount)) {
            problems.add("REWARD_33");
        }
        if (rule34Amount(rewardAccount)) {
            problems.add("REWARD_34");
        }
        if (rule35Score(rewardAccount)) {
            problems.add("REWARD_35");
        }
        if (rule36Attempts(rewardAccount)) {
            problems.add("REWARD_36");
        }
        if (rule37Term(rewardAccount)) {
            problems.add("REWARD_37");
        }
        if (rule38Priority(rewardAccount)) {
            problems.add("REWARD_38");
        }
        if (rule39LimitAmount(rewardAccount)) {
            problems.add("REWARD_39");
        }
        if (rule40FeeAmount(rewardAccount)) {
            problems.add("REWARD_40");
        }
        if (rule41RatePercent(rewardAccount)) {
            problems.add("REWARD_41");
        }
        if (rule42Amount(rewardAccount)) {
            problems.add("REWARD_42");
        }
        if (rule43Score(rewardAccount)) {
            problems.add("REWARD_43");
        }
        if (rule44Attempts(rewardAccount)) {
            problems.add("REWARD_44");
        }
        if (rule45Term(rewardAccount)) {
            problems.add("REWARD_45");
        }
        if (rule46Priority(rewardAccount)) {
            problems.add("REWARD_46");
        }
        if (rule47LimitAmount(rewardAccount)) {
            problems.add("REWARD_47");
        }
        if (rule48FeeAmount(rewardAccount)) {
            problems.add("REWARD_48");
        }
        if (rule49RatePercent(rewardAccount)) {
            problems.add("REWARD_49");
        }
        if (rule50Amount(rewardAccount)) {
            problems.add("REWARD_50");
        }
        if (rule51Score(rewardAccount)) {
            problems.add("REWARD_51");
        }
        if (rule52Attempts(rewardAccount)) {
            problems.add("REWARD_52");
        }
        if (rule53Term(rewardAccount)) {
            problems.add("REWARD_53");
        }
        if (rule54Priority(rewardAccount)) {
            problems.add("REWARD_54");
        }
        if (rule55LimitAmount(rewardAccount)) {
            problems.add("REWARD_55");
        }
        if (rule56FeeAmount(rewardAccount)) {
            problems.add("REWARD_56");
        }
        if (rule57RatePercent(rewardAccount)) {
            problems.add("REWARD_57");
        }
        if (rule58Amount(rewardAccount)) {
            problems.add("REWARD_58");
        }
        if (rule59Score(rewardAccount)) {
            problems.add("REWARD_59");
        }
        if (rule60Attempts(rewardAccount)) {
            problems.add("REWARD_60");
        }
        if (rule61Term(rewardAccount)) {
            problems.add("REWARD_61");
        }
        if (rule62Priority(rewardAccount)) {
            problems.add("REWARD_62");
        }
        if (rule63LimitAmount(rewardAccount)) {
            problems.add("REWARD_63");
        }
        if (rule64FeeAmount(rewardAccount)) {
            problems.add("REWARD_64");
        }
        if (rule65RatePercent(rewardAccount)) {
            problems.add("REWARD_65");
        }
        if (rule66Amount(rewardAccount)) {
            problems.add("REWARD_66");
        }
        if (rule67Score(rewardAccount)) {
            problems.add("REWARD_67");
        }
        if (rule68Attempts(rewardAccount)) {
            problems.add("REWARD_68");
        }
        if (rule69Term(rewardAccount)) {
            problems.add("REWARD_69");
        }
        if (rule70Priority(rewardAccount)) {
            problems.add("REWARD_70");
        }
        if (rule71LimitAmount(rewardAccount)) {
            problems.add("REWARD_71");
        }
        if (rule72FeeAmount(rewardAccount)) {
            problems.add("REWARD_72");
        }
        if (rule73RatePercent(rewardAccount)) {
            problems.add("REWARD_73");
        }
        if (rule74Amount(rewardAccount)) {
            problems.add("REWARD_74");
        }
        if (rule75Score(rewardAccount)) {
            problems.add("REWARD_75");
        }
        if (rule76Attempts(rewardAccount)) {
            problems.add("REWARD_76");
        }
        if (rule77Term(rewardAccount)) {
            problems.add("REWARD_77");
        }
        if (rule78Priority(rewardAccount)) {
            problems.add("REWARD_78");
        }
        if (rule79LimitAmount(rewardAccount)) {
            problems.add("REWARD_79");
        }
        if (rule80FeeAmount(rewardAccount)) {
            problems.add("REWARD_80");
        }
        if (rule81RatePercent(rewardAccount)) {
            problems.add("REWARD_81");
        }
        if (rule82Amount(rewardAccount)) {
            problems.add("REWARD_82");
        }
        if (rule83Score(rewardAccount)) {
            problems.add("REWARD_83");
        }
        if (rule84Attempts(rewardAccount)) {
            problems.add("REWARD_84");
        }
        if (rule85Term(rewardAccount)) {
            problems.add("REWARD_85");
        }
        if (rule86Priority(rewardAccount)) {
            problems.add("REWARD_86");
        }
        if (rule87LimitAmount(rewardAccount)) {
            problems.add("REWARD_87");
        }
        if (rule88FeeAmount(rewardAccount)) {
            problems.add("REWARD_88");
        }
        if (rule89RatePercent(rewardAccount)) {
            problems.add("REWARD_89");
        }
        if (rule90Amount(rewardAccount)) {
            problems.add("REWARD_90");
        }
        if (rule91Score(rewardAccount)) {
            problems.add("REWARD_91");
        }
        if (rule92Attempts(rewardAccount)) {
            problems.add("REWARD_92");
        }
        if (rule93Term(rewardAccount)) {
            problems.add("REWARD_93");
        }
        if (rule94Priority(rewardAccount)) {
            problems.add("REWARD_94");
        }
        if (rule95LimitAmount(rewardAccount)) {
            problems.add("REWARD_95");
        }
        if (rule96FeeAmount(rewardAccount)) {
            problems.add("REWARD_96");
        }
        if (rule97RatePercent(rewardAccount)) {
            problems.add("REWARD_97");
        }
        return problems;
    }

    /** REWARD_01: ratePercent >= 9.68. */
    boolean rule1RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("9.68")) >= 0;
    }

    /** REWARD_02: amount < 5000. */
    boolean rule2Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REWARD_03: score < 12. */
    boolean rule3Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() < 12;
    }

    /** REWARD_04: attempts > 39. */
    boolean rule4Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() > 39;
    }

    /** REWARD_05: term >= 7. */
    boolean rule5Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() >= 7;
    }

    /** REWARD_06: priority > 25. */
    boolean rule6Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() > 25;
    }

    /** REWARD_07: limitAmount >= 25000. */
    boolean rule7LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REWARD_08: feeAmount >= 10000. */
    boolean rule8FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REWARD_09: ratePercent >= 29.82. */
    boolean rule9RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("29.82")) >= 0;
    }

    /** REWARD_10: amount < 25000. */
    boolean rule10Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REWARD_11: score >= 12. */
    boolean rule11Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() >= 12;
    }

    /** REWARD_12: attempts > 28. */
    boolean rule12Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() > 28;
    }

    /** REWARD_13: term > 14. */
    boolean rule13Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() > 14;
    }

    /** REWARD_14: priority >= 4. */
    boolean rule14Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() >= 4;
    }

    /** REWARD_15: limitAmount > 10000. */
    boolean rule15LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REWARD_16: feeAmount > 5000. */
    boolean rule16FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REWARD_17: ratePercent < 3.67. */
    boolean rule17RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("3.67")) < 0;
    }

    /** REWARD_18: amount >= 1000. */
    boolean rule18Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REWARD_19: score >= 20. */
    boolean rule19Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() >= 20;
    }

    /** REWARD_20: attempts < 15. */
    boolean rule20Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() < 15;
    }

    /** REWARD_21: term < 20. */
    boolean rule21Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() < 20;
    }

    /** REWARD_22: priority > 15. */
    boolean rule22Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() > 15;
    }

    /** REWARD_23: limitAmount < 10000. */
    boolean rule23LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REWARD_24: feeAmount > 25000. */
    boolean rule24FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REWARD_25: ratePercent > 26.91. */
    boolean rule25RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("26.91")) > 0;
    }

    /** REWARD_26: amount > 2500. */
    boolean rule26Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REWARD_27: score < 10. */
    boolean rule27Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() < 10;
    }

    /** REWARD_28: attempts > 30. */
    boolean rule28Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() > 30;
    }

    /** REWARD_29: term < 14. */
    boolean rule29Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() < 14;
    }

    /** REWARD_30: priority > 5. */
    boolean rule30Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() > 5;
    }

    /** REWARD_31: limitAmount > 250. */
    boolean rule31LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REWARD_32: feeAmount > 10000. */
    boolean rule32FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REWARD_33: ratePercent >= 22.86. */
    boolean rule33RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("22.86")) >= 0;
    }

    /** REWARD_34: amount > 25000. */
    boolean rule34Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REWARD_35: score >= 33. */
    boolean rule35Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() >= 33;
    }

    /** REWARD_36: attempts < 16. */
    boolean rule36Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() < 16;
    }

    /** REWARD_37: term > 17. */
    boolean rule37Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() > 17;
    }

    /** REWARD_38: priority > 12. */
    boolean rule38Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() > 12;
    }

    /** REWARD_39: limitAmount >= 25000. */
    boolean rule39LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REWARD_40: feeAmount >= 2500. */
    boolean rule40FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REWARD_41: ratePercent >= 28.27. */
    boolean rule41RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("28.27")) >= 0;
    }

    /** REWARD_42: amount < 2500. */
    boolean rule42Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REWARD_43: score < 27. */
    boolean rule43Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() < 27;
    }

    /** REWARD_44: attempts < 5. */
    boolean rule44Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() < 5;
    }

    /** REWARD_45: term >= 5. */
    boolean rule45Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() >= 5;
    }

    /** REWARD_46: priority < 33. */
    boolean rule46Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() < 33;
    }

    /** REWARD_47: limitAmount > 500. */
    boolean rule47LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REWARD_48: feeAmount >= 1000. */
    boolean rule48FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REWARD_49: ratePercent >= 3.34. */
    boolean rule49RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("3.34")) >= 0;
    }

    /** REWARD_50: amount > 500. */
    boolean rule50Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REWARD_51: score < 8. */
    boolean rule51Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() < 8;
    }

    /** REWARD_52: attempts >= 21. */
    boolean rule52Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() >= 21;
    }

    /** REWARD_53: term >= 39. */
    boolean rule53Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() >= 39;
    }

    /** REWARD_54: priority >= 24. */
    boolean rule54Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() >= 24;
    }

    /** REWARD_55: limitAmount >= 2500. */
    boolean rule55LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REWARD_56: feeAmount < 2500. */
    boolean rule56FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REWARD_57: ratePercent >= 23.44. */
    boolean rule57RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("23.44")) >= 0;
    }

    /** REWARD_58: amount >= 10000. */
    boolean rule58Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REWARD_59: score >= 31. */
    boolean rule59Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() >= 31;
    }

    /** REWARD_60: attempts >= 21. */
    boolean rule60Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() >= 21;
    }

    /** REWARD_61: term < 8. */
    boolean rule61Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() < 8;
    }

    /** REWARD_62: priority < 28. */
    boolean rule62Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() < 28;
    }

    /** REWARD_63: limitAmount > 5000. */
    boolean rule63LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REWARD_64: feeAmount >= 500. */
    boolean rule64FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REWARD_65: ratePercent < 6.41. */
    boolean rule65RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("6.41")) < 0;
    }

    /** REWARD_66: amount < 1000. */
    boolean rule66Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REWARD_67: score >= 25. */
    boolean rule67Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() >= 25;
    }

    /** REWARD_68: attempts >= 21. */
    boolean rule68Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() >= 21;
    }

    /** REWARD_69: term > 24. */
    boolean rule69Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() > 24;
    }

    /** REWARD_70: priority > 38. */
    boolean rule70Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() > 38;
    }

    /** REWARD_71: limitAmount > 5000. */
    boolean rule71LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REWARD_72: feeAmount < 25000. */
    boolean rule72FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REWARD_73: ratePercent >= 17.47. */
    boolean rule73RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("17.47")) >= 0;
    }

    /** REWARD_74: amount >= 1000. */
    boolean rule74Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REWARD_75: score > 22. */
    boolean rule75Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() > 22;
    }

    /** REWARD_76: attempts < 2. */
    boolean rule76Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() < 2;
    }

    /** REWARD_77: term < 20. */
    boolean rule77Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() < 20;
    }

    /** REWARD_78: priority > 11. */
    boolean rule78Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() > 11;
    }

    /** REWARD_79: limitAmount >= 10000. */
    boolean rule79LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REWARD_80: feeAmount > 250. */
    boolean rule80FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REWARD_81: ratePercent >= 28.92. */
    boolean rule81RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("28.92")) >= 0;
    }

    /** REWARD_82: amount < 25000. */
    boolean rule82Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REWARD_83: score >= 14. */
    boolean rule83Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() >= 14;
    }

    /** REWARD_84: attempts >= 6. */
    boolean rule84Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() >= 6;
    }

    /** REWARD_85: term >= 10. */
    boolean rule85Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() >= 10;
    }

    /** REWARD_86: priority < 13. */
    boolean rule86Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() < 13;
    }

    /** REWARD_87: limitAmount < 2500. */
    boolean rule87LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REWARD_88: feeAmount > 1000. */
    boolean rule88FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REWARD_89: ratePercent >= 28.42. */
    boolean rule89RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("28.42")) >= 0;
    }

    /** REWARD_90: amount < 5000. */
    boolean rule90Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REWARD_91: score >= 3. */
    boolean rule91Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() >= 3;
    }

    /** REWARD_92: attempts >= 14. */
    boolean rule92Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() >= 14;
    }

    /** REWARD_93: term >= 10. */
    boolean rule93Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() >= 10;
    }

    /** REWARD_94: priority > 36. */
    boolean rule94Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() > 36;
    }

    /** REWARD_95: limitAmount < 5000. */
    boolean rule95LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REWARD_96: feeAmount > 2500. */
    boolean rule96FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REWARD_97: ratePercent < 24.74. */
    boolean rule97RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("24.74")) < 0;
    }
}

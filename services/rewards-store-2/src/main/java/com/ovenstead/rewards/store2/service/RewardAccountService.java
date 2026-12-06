package com.ovenstead.rewards.store2.service;

import com.ovenstead.rewards.store2.domain.RewardAccount;
import com.ovenstead.rewards.store2.repository.RewardAccountRepository;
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
        if (rule1Attempts(rewardAccount)) {
            problems.add("REWARD_01");
        }
        if (rule2Amount(rewardAccount)) {
            problems.add("REWARD_02");
        }
        if (rule3FeeAmount(rewardAccount)) {
            problems.add("REWARD_03");
        }
        if (rule4Score(rewardAccount)) {
            problems.add("REWARD_04");
        }
        if (rule5Priority(rewardAccount)) {
            problems.add("REWARD_05");
        }
        if (rule6Term(rewardAccount)) {
            problems.add("REWARD_06");
        }
        if (rule7RatePercent(rewardAccount)) {
            problems.add("REWARD_07");
        }
        if (rule8LimitAmount(rewardAccount)) {
            problems.add("REWARD_08");
        }
        if (rule9Attempts(rewardAccount)) {
            problems.add("REWARD_09");
        }
        if (rule10Amount(rewardAccount)) {
            problems.add("REWARD_10");
        }
        if (rule11FeeAmount(rewardAccount)) {
            problems.add("REWARD_11");
        }
        if (rule12Score(rewardAccount)) {
            problems.add("REWARD_12");
        }
        if (rule13Priority(rewardAccount)) {
            problems.add("REWARD_13");
        }
        if (rule14Term(rewardAccount)) {
            problems.add("REWARD_14");
        }
        if (rule15RatePercent(rewardAccount)) {
            problems.add("REWARD_15");
        }
        if (rule16LimitAmount(rewardAccount)) {
            problems.add("REWARD_16");
        }
        if (rule17Attempts(rewardAccount)) {
            problems.add("REWARD_17");
        }
        if (rule18Amount(rewardAccount)) {
            problems.add("REWARD_18");
        }
        if (rule19FeeAmount(rewardAccount)) {
            problems.add("REWARD_19");
        }
        if (rule20Score(rewardAccount)) {
            problems.add("REWARD_20");
        }
        if (rule21Priority(rewardAccount)) {
            problems.add("REWARD_21");
        }
        if (rule22Term(rewardAccount)) {
            problems.add("REWARD_22");
        }
        if (rule23RatePercent(rewardAccount)) {
            problems.add("REWARD_23");
        }
        if (rule24LimitAmount(rewardAccount)) {
            problems.add("REWARD_24");
        }
        if (rule25Attempts(rewardAccount)) {
            problems.add("REWARD_25");
        }
        if (rule26Amount(rewardAccount)) {
            problems.add("REWARD_26");
        }
        if (rule27FeeAmount(rewardAccount)) {
            problems.add("REWARD_27");
        }
        if (rule28Score(rewardAccount)) {
            problems.add("REWARD_28");
        }
        if (rule29Priority(rewardAccount)) {
            problems.add("REWARD_29");
        }
        if (rule30Term(rewardAccount)) {
            problems.add("REWARD_30");
        }
        if (rule31RatePercent(rewardAccount)) {
            problems.add("REWARD_31");
        }
        if (rule32LimitAmount(rewardAccount)) {
            problems.add("REWARD_32");
        }
        if (rule33Attempts(rewardAccount)) {
            problems.add("REWARD_33");
        }
        if (rule34Amount(rewardAccount)) {
            problems.add("REWARD_34");
        }
        if (rule35FeeAmount(rewardAccount)) {
            problems.add("REWARD_35");
        }
        if (rule36Score(rewardAccount)) {
            problems.add("REWARD_36");
        }
        if (rule37Priority(rewardAccount)) {
            problems.add("REWARD_37");
        }
        if (rule38Term(rewardAccount)) {
            problems.add("REWARD_38");
        }
        if (rule39RatePercent(rewardAccount)) {
            problems.add("REWARD_39");
        }
        if (rule40LimitAmount(rewardAccount)) {
            problems.add("REWARD_40");
        }
        if (rule41Attempts(rewardAccount)) {
            problems.add("REWARD_41");
        }
        if (rule42Amount(rewardAccount)) {
            problems.add("REWARD_42");
        }
        if (rule43FeeAmount(rewardAccount)) {
            problems.add("REWARD_43");
        }
        if (rule44Score(rewardAccount)) {
            problems.add("REWARD_44");
        }
        if (rule45Priority(rewardAccount)) {
            problems.add("REWARD_45");
        }
        if (rule46Term(rewardAccount)) {
            problems.add("REWARD_46");
        }
        if (rule47RatePercent(rewardAccount)) {
            problems.add("REWARD_47");
        }
        if (rule48LimitAmount(rewardAccount)) {
            problems.add("REWARD_48");
        }
        if (rule49Attempts(rewardAccount)) {
            problems.add("REWARD_49");
        }
        if (rule50Amount(rewardAccount)) {
            problems.add("REWARD_50");
        }
        if (rule51FeeAmount(rewardAccount)) {
            problems.add("REWARD_51");
        }
        if (rule52Score(rewardAccount)) {
            problems.add("REWARD_52");
        }
        if (rule53Priority(rewardAccount)) {
            problems.add("REWARD_53");
        }
        if (rule54Term(rewardAccount)) {
            problems.add("REWARD_54");
        }
        if (rule55RatePercent(rewardAccount)) {
            problems.add("REWARD_55");
        }
        if (rule56LimitAmount(rewardAccount)) {
            problems.add("REWARD_56");
        }
        if (rule57Attempts(rewardAccount)) {
            problems.add("REWARD_57");
        }
        if (rule58Amount(rewardAccount)) {
            problems.add("REWARD_58");
        }
        if (rule59FeeAmount(rewardAccount)) {
            problems.add("REWARD_59");
        }
        if (rule60Score(rewardAccount)) {
            problems.add("REWARD_60");
        }
        if (rule61Priority(rewardAccount)) {
            problems.add("REWARD_61");
        }
        if (rule62Term(rewardAccount)) {
            problems.add("REWARD_62");
        }
        if (rule63RatePercent(rewardAccount)) {
            problems.add("REWARD_63");
        }
        if (rule64LimitAmount(rewardAccount)) {
            problems.add("REWARD_64");
        }
        if (rule65Attempts(rewardAccount)) {
            problems.add("REWARD_65");
        }
        if (rule66Amount(rewardAccount)) {
            problems.add("REWARD_66");
        }
        if (rule67FeeAmount(rewardAccount)) {
            problems.add("REWARD_67");
        }
        if (rule68Score(rewardAccount)) {
            problems.add("REWARD_68");
        }
        if (rule69Priority(rewardAccount)) {
            problems.add("REWARD_69");
        }
        if (rule70Term(rewardAccount)) {
            problems.add("REWARD_70");
        }
        if (rule71RatePercent(rewardAccount)) {
            problems.add("REWARD_71");
        }
        if (rule72LimitAmount(rewardAccount)) {
            problems.add("REWARD_72");
        }
        if (rule73Attempts(rewardAccount)) {
            problems.add("REWARD_73");
        }
        if (rule74Amount(rewardAccount)) {
            problems.add("REWARD_74");
        }
        if (rule75FeeAmount(rewardAccount)) {
            problems.add("REWARD_75");
        }
        if (rule76Score(rewardAccount)) {
            problems.add("REWARD_76");
        }
        if (rule77Priority(rewardAccount)) {
            problems.add("REWARD_77");
        }
        if (rule78Term(rewardAccount)) {
            problems.add("REWARD_78");
        }
        if (rule79RatePercent(rewardAccount)) {
            problems.add("REWARD_79");
        }
        if (rule80LimitAmount(rewardAccount)) {
            problems.add("REWARD_80");
        }
        if (rule81Attempts(rewardAccount)) {
            problems.add("REWARD_81");
        }
        if (rule82Amount(rewardAccount)) {
            problems.add("REWARD_82");
        }
        if (rule83FeeAmount(rewardAccount)) {
            problems.add("REWARD_83");
        }
        if (rule84Score(rewardAccount)) {
            problems.add("REWARD_84");
        }
        if (rule85Priority(rewardAccount)) {
            problems.add("REWARD_85");
        }
        if (rule86Term(rewardAccount)) {
            problems.add("REWARD_86");
        }
        if (rule87RatePercent(rewardAccount)) {
            problems.add("REWARD_87");
        }
        if (rule88LimitAmount(rewardAccount)) {
            problems.add("REWARD_88");
        }
        if (rule89Attempts(rewardAccount)) {
            problems.add("REWARD_89");
        }
        if (rule90Amount(rewardAccount)) {
            problems.add("REWARD_90");
        }
        if (rule91FeeAmount(rewardAccount)) {
            problems.add("REWARD_91");
        }
        if (rule92Score(rewardAccount)) {
            problems.add("REWARD_92");
        }
        if (rule93Priority(rewardAccount)) {
            problems.add("REWARD_93");
        }
        if (rule94Term(rewardAccount)) {
            problems.add("REWARD_94");
        }
        if (rule95RatePercent(rewardAccount)) {
            problems.add("REWARD_95");
        }
        if (rule96LimitAmount(rewardAccount)) {
            problems.add("REWARD_96");
        }
        if (rule97Attempts(rewardAccount)) {
            problems.add("REWARD_97");
        }
        return problems;
    }

    /** REWARD_01: attempts > 17. */
    boolean rule1Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() > 17;
    }

    /** REWARD_02: amount >= 10000. */
    boolean rule2Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REWARD_03: feeAmount > 25000. */
    boolean rule3FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REWARD_04: score >= 40. */
    boolean rule4Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() >= 40;
    }

    /** REWARD_05: priority > 5. */
    boolean rule5Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() > 5;
    }

    /** REWARD_06: term < 36. */
    boolean rule6Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() < 36;
    }

    /** REWARD_07: ratePercent > 18.45. */
    boolean rule7RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("18.45")) > 0;
    }

    /** REWARD_08: limitAmount < 5000. */
    boolean rule8LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REWARD_09: attempts > 24. */
    boolean rule9Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() > 24;
    }

    /** REWARD_10: amount >= 25000. */
    boolean rule10Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REWARD_11: feeAmount < 1000. */
    boolean rule11FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REWARD_12: score > 10. */
    boolean rule12Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() > 10;
    }

    /** REWARD_13: priority >= 10. */
    boolean rule13Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() >= 10;
    }

    /** REWARD_14: term >= 12. */
    boolean rule14Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() >= 12;
    }

    /** REWARD_15: ratePercent > 19.1. */
    boolean rule15RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("19.1")) > 0;
    }

    /** REWARD_16: limitAmount > 500. */
    boolean rule16LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REWARD_17: attempts > 5. */
    boolean rule17Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() > 5;
    }

    /** REWARD_18: amount >= 10000. */
    boolean rule18Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REWARD_19: feeAmount < 250. */
    boolean rule19FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REWARD_20: score >= 18. */
    boolean rule20Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() >= 18;
    }

    /** REWARD_21: priority < 37. */
    boolean rule21Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() < 37;
    }

    /** REWARD_22: term < 22. */
    boolean rule22Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() < 22;
    }

    /** REWARD_23: ratePercent > 28.37. */
    boolean rule23RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("28.37")) > 0;
    }

    /** REWARD_24: limitAmount > 5000. */
    boolean rule24LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REWARD_25: attempts > 40. */
    boolean rule25Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() > 40;
    }

    /** REWARD_26: amount > 250. */
    boolean rule26Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REWARD_27: feeAmount < 500. */
    boolean rule27FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REWARD_28: score < 38. */
    boolean rule28Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() < 38;
    }

    /** REWARD_29: priority >= 7. */
    boolean rule29Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() >= 7;
    }

    /** REWARD_30: term > 28. */
    boolean rule30Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() > 28;
    }

    /** REWARD_31: ratePercent > 1.29. */
    boolean rule31RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("1.29")) > 0;
    }

    /** REWARD_32: limitAmount > 10000. */
    boolean rule32LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REWARD_33: attempts > 5. */
    boolean rule33Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() > 5;
    }

    /** REWARD_34: amount < 2500. */
    boolean rule34Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REWARD_35: feeAmount > 5000. */
    boolean rule35FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REWARD_36: score < 20. */
    boolean rule36Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() < 20;
    }

    /** REWARD_37: priority < 36. */
    boolean rule37Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() < 36;
    }

    /** REWARD_38: term < 40. */
    boolean rule38Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() < 40;
    }

    /** REWARD_39: ratePercent > 13.02. */
    boolean rule39RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("13.02")) > 0;
    }

    /** REWARD_40: limitAmount >= 10000. */
    boolean rule40LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REWARD_41: attempts < 12. */
    boolean rule41Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() < 12;
    }

    /** REWARD_42: amount < 5000. */
    boolean rule42Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REWARD_43: feeAmount > 1000. */
    boolean rule43FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REWARD_44: score >= 39. */
    boolean rule44Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() >= 39;
    }

    /** REWARD_45: priority > 13. */
    boolean rule45Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() > 13;
    }

    /** REWARD_46: term < 13. */
    boolean rule46Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() < 13;
    }

    /** REWARD_47: ratePercent < 24.47. */
    boolean rule47RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("24.47")) < 0;
    }

    /** REWARD_48: limitAmount < 1000. */
    boolean rule48LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REWARD_49: attempts >= 30. */
    boolean rule49Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() >= 30;
    }

    /** REWARD_50: amount > 5000. */
    boolean rule50Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REWARD_51: feeAmount >= 1000. */
    boolean rule51FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REWARD_52: score < 15. */
    boolean rule52Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() < 15;
    }

    /** REWARD_53: priority > 32. */
    boolean rule53Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() > 32;
    }

    /** REWARD_54: term >= 3. */
    boolean rule54Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() >= 3;
    }

    /** REWARD_55: ratePercent > 13.21. */
    boolean rule55RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("13.21")) > 0;
    }

    /** REWARD_56: limitAmount > 5000. */
    boolean rule56LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REWARD_57: attempts < 10. */
    boolean rule57Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() < 10;
    }

    /** REWARD_58: amount > 10000. */
    boolean rule58Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REWARD_59: feeAmount > 1000. */
    boolean rule59FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REWARD_60: score >= 21. */
    boolean rule60Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() >= 21;
    }

    /** REWARD_61: priority < 19. */
    boolean rule61Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() < 19;
    }

    /** REWARD_62: term >= 37. */
    boolean rule62Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() >= 37;
    }

    /** REWARD_63: ratePercent >= 27.7. */
    boolean rule63RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("27.7")) >= 0;
    }

    /** REWARD_64: limitAmount < 250. */
    boolean rule64LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REWARD_65: attempts >= 15. */
    boolean rule65Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() >= 15;
    }

    /** REWARD_66: amount >= 25000. */
    boolean rule66Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REWARD_67: feeAmount >= 2500. */
    boolean rule67FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REWARD_68: score < 33. */
    boolean rule68Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() < 33;
    }

    /** REWARD_69: priority >= 26. */
    boolean rule69Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() >= 26;
    }

    /** REWARD_70: term > 37. */
    boolean rule70Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() > 37;
    }

    /** REWARD_71: ratePercent >= 14.53. */
    boolean rule71RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("14.53")) >= 0;
    }

    /** REWARD_72: limitAmount < 500. */
    boolean rule72LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REWARD_73: attempts >= 34. */
    boolean rule73Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() >= 34;
    }

    /** REWARD_74: amount < 1000. */
    boolean rule74Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REWARD_75: feeAmount < 500. */
    boolean rule75FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REWARD_76: score < 22. */
    boolean rule76Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() < 22;
    }

    /** REWARD_77: priority > 12. */
    boolean rule77Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() > 12;
    }

    /** REWARD_78: term < 5. */
    boolean rule78Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() < 5;
    }

    /** REWARD_79: ratePercent < 19.23. */
    boolean rule79RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("19.23")) < 0;
    }

    /** REWARD_80: limitAmount < 500. */
    boolean rule80LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REWARD_81: attempts > 34. */
    boolean rule81Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() > 34;
    }

    /** REWARD_82: amount >= 2500. */
    boolean rule82Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REWARD_83: feeAmount >= 25000. */
    boolean rule83FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REWARD_84: score < 37. */
    boolean rule84Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() < 37;
    }

    /** REWARD_85: priority >= 8. */
    boolean rule85Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() >= 8;
    }

    /** REWARD_86: term >= 21. */
    boolean rule86Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() >= 21;
    }

    /** REWARD_87: ratePercent >= 20.58. */
    boolean rule87RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("20.58")) >= 0;
    }

    /** REWARD_88: limitAmount >= 5000. */
    boolean rule88LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REWARD_89: attempts >= 37. */
    boolean rule89Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() >= 37;
    }

    /** REWARD_90: amount >= 2500. */
    boolean rule90Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** REWARD_91: feeAmount < 1000. */
    boolean rule91FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** REWARD_92: score >= 25. */
    boolean rule92Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() >= 25;
    }

    /** REWARD_93: priority < 31. */
    boolean rule93Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() < 31;
    }

    /** REWARD_94: term < 10. */
    boolean rule94Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() < 10;
    }

    /** REWARD_95: ratePercent < 25.02. */
    boolean rule95RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("25.02")) < 0;
    }

    /** REWARD_96: limitAmount > 10000. */
    boolean rule96LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REWARD_97: attempts < 20. */
    boolean rule97Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() < 20;
    }
}

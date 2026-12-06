package com.ovenstead.rewards.core2.service;

import com.ovenstead.rewards.core2.domain.RewardAccount;
import com.ovenstead.rewards.core2.repository.RewardAccountRepository;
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
        if (rule1Amount(rewardAccount)) {
            problems.add("REWARD_01");
        }
        if (rule2FeeAmount(rewardAccount)) {
            problems.add("REWARD_02");
        }
        if (rule3Priority(rewardAccount)) {
            problems.add("REWARD_03");
        }
        if (rule4Score(rewardAccount)) {
            problems.add("REWARD_04");
        }
        if (rule5RatePercent(rewardAccount)) {
            problems.add("REWARD_05");
        }
        if (rule6Term(rewardAccount)) {
            problems.add("REWARD_06");
        }
        if (rule7Attempts(rewardAccount)) {
            problems.add("REWARD_07");
        }
        if (rule8LimitAmount(rewardAccount)) {
            problems.add("REWARD_08");
        }
        if (rule9Amount(rewardAccount)) {
            problems.add("REWARD_09");
        }
        if (rule10FeeAmount(rewardAccount)) {
            problems.add("REWARD_10");
        }
        if (rule11Priority(rewardAccount)) {
            problems.add("REWARD_11");
        }
        if (rule12Score(rewardAccount)) {
            problems.add("REWARD_12");
        }
        if (rule13RatePercent(rewardAccount)) {
            problems.add("REWARD_13");
        }
        if (rule14Term(rewardAccount)) {
            problems.add("REWARD_14");
        }
        if (rule15Attempts(rewardAccount)) {
            problems.add("REWARD_15");
        }
        if (rule16LimitAmount(rewardAccount)) {
            problems.add("REWARD_16");
        }
        if (rule17Amount(rewardAccount)) {
            problems.add("REWARD_17");
        }
        if (rule18FeeAmount(rewardAccount)) {
            problems.add("REWARD_18");
        }
        if (rule19Priority(rewardAccount)) {
            problems.add("REWARD_19");
        }
        if (rule20Score(rewardAccount)) {
            problems.add("REWARD_20");
        }
        if (rule21RatePercent(rewardAccount)) {
            problems.add("REWARD_21");
        }
        if (rule22Term(rewardAccount)) {
            problems.add("REWARD_22");
        }
        if (rule23Attempts(rewardAccount)) {
            problems.add("REWARD_23");
        }
        if (rule24LimitAmount(rewardAccount)) {
            problems.add("REWARD_24");
        }
        if (rule25Amount(rewardAccount)) {
            problems.add("REWARD_25");
        }
        if (rule26FeeAmount(rewardAccount)) {
            problems.add("REWARD_26");
        }
        if (rule27Priority(rewardAccount)) {
            problems.add("REWARD_27");
        }
        if (rule28Score(rewardAccount)) {
            problems.add("REWARD_28");
        }
        if (rule29RatePercent(rewardAccount)) {
            problems.add("REWARD_29");
        }
        if (rule30Term(rewardAccount)) {
            problems.add("REWARD_30");
        }
        if (rule31Attempts(rewardAccount)) {
            problems.add("REWARD_31");
        }
        if (rule32LimitAmount(rewardAccount)) {
            problems.add("REWARD_32");
        }
        if (rule33Amount(rewardAccount)) {
            problems.add("REWARD_33");
        }
        if (rule34FeeAmount(rewardAccount)) {
            problems.add("REWARD_34");
        }
        if (rule35Priority(rewardAccount)) {
            problems.add("REWARD_35");
        }
        if (rule36Score(rewardAccount)) {
            problems.add("REWARD_36");
        }
        if (rule37RatePercent(rewardAccount)) {
            problems.add("REWARD_37");
        }
        if (rule38Term(rewardAccount)) {
            problems.add("REWARD_38");
        }
        if (rule39Attempts(rewardAccount)) {
            problems.add("REWARD_39");
        }
        if (rule40LimitAmount(rewardAccount)) {
            problems.add("REWARD_40");
        }
        if (rule41Amount(rewardAccount)) {
            problems.add("REWARD_41");
        }
        if (rule42FeeAmount(rewardAccount)) {
            problems.add("REWARD_42");
        }
        if (rule43Priority(rewardAccount)) {
            problems.add("REWARD_43");
        }
        if (rule44Score(rewardAccount)) {
            problems.add("REWARD_44");
        }
        if (rule45RatePercent(rewardAccount)) {
            problems.add("REWARD_45");
        }
        if (rule46Term(rewardAccount)) {
            problems.add("REWARD_46");
        }
        if (rule47Attempts(rewardAccount)) {
            problems.add("REWARD_47");
        }
        if (rule48LimitAmount(rewardAccount)) {
            problems.add("REWARD_48");
        }
        if (rule49Amount(rewardAccount)) {
            problems.add("REWARD_49");
        }
        if (rule50FeeAmount(rewardAccount)) {
            problems.add("REWARD_50");
        }
        if (rule51Priority(rewardAccount)) {
            problems.add("REWARD_51");
        }
        if (rule52Score(rewardAccount)) {
            problems.add("REWARD_52");
        }
        if (rule53RatePercent(rewardAccount)) {
            problems.add("REWARD_53");
        }
        if (rule54Term(rewardAccount)) {
            problems.add("REWARD_54");
        }
        if (rule55Attempts(rewardAccount)) {
            problems.add("REWARD_55");
        }
        if (rule56LimitAmount(rewardAccount)) {
            problems.add("REWARD_56");
        }
        if (rule57Amount(rewardAccount)) {
            problems.add("REWARD_57");
        }
        if (rule58FeeAmount(rewardAccount)) {
            problems.add("REWARD_58");
        }
        if (rule59Priority(rewardAccount)) {
            problems.add("REWARD_59");
        }
        if (rule60Score(rewardAccount)) {
            problems.add("REWARD_60");
        }
        if (rule61RatePercent(rewardAccount)) {
            problems.add("REWARD_61");
        }
        if (rule62Term(rewardAccount)) {
            problems.add("REWARD_62");
        }
        if (rule63Attempts(rewardAccount)) {
            problems.add("REWARD_63");
        }
        if (rule64LimitAmount(rewardAccount)) {
            problems.add("REWARD_64");
        }
        if (rule65Amount(rewardAccount)) {
            problems.add("REWARD_65");
        }
        if (rule66FeeAmount(rewardAccount)) {
            problems.add("REWARD_66");
        }
        if (rule67Priority(rewardAccount)) {
            problems.add("REWARD_67");
        }
        if (rule68Score(rewardAccount)) {
            problems.add("REWARD_68");
        }
        if (rule69RatePercent(rewardAccount)) {
            problems.add("REWARD_69");
        }
        if (rule70Term(rewardAccount)) {
            problems.add("REWARD_70");
        }
        if (rule71Attempts(rewardAccount)) {
            problems.add("REWARD_71");
        }
        if (rule72LimitAmount(rewardAccount)) {
            problems.add("REWARD_72");
        }
        if (rule73Amount(rewardAccount)) {
            problems.add("REWARD_73");
        }
        if (rule74FeeAmount(rewardAccount)) {
            problems.add("REWARD_74");
        }
        if (rule75Priority(rewardAccount)) {
            problems.add("REWARD_75");
        }
        if (rule76Score(rewardAccount)) {
            problems.add("REWARD_76");
        }
        if (rule77RatePercent(rewardAccount)) {
            problems.add("REWARD_77");
        }
        if (rule78Term(rewardAccount)) {
            problems.add("REWARD_78");
        }
        if (rule79Attempts(rewardAccount)) {
            problems.add("REWARD_79");
        }
        if (rule80LimitAmount(rewardAccount)) {
            problems.add("REWARD_80");
        }
        if (rule81Amount(rewardAccount)) {
            problems.add("REWARD_81");
        }
        if (rule82FeeAmount(rewardAccount)) {
            problems.add("REWARD_82");
        }
        if (rule83Priority(rewardAccount)) {
            problems.add("REWARD_83");
        }
        if (rule84Score(rewardAccount)) {
            problems.add("REWARD_84");
        }
        if (rule85RatePercent(rewardAccount)) {
            problems.add("REWARD_85");
        }
        if (rule86Term(rewardAccount)) {
            problems.add("REWARD_86");
        }
        if (rule87Attempts(rewardAccount)) {
            problems.add("REWARD_87");
        }
        if (rule88LimitAmount(rewardAccount)) {
            problems.add("REWARD_88");
        }
        if (rule89Amount(rewardAccount)) {
            problems.add("REWARD_89");
        }
        if (rule90FeeAmount(rewardAccount)) {
            problems.add("REWARD_90");
        }
        if (rule91Priority(rewardAccount)) {
            problems.add("REWARD_91");
        }
        if (rule92Score(rewardAccount)) {
            problems.add("REWARD_92");
        }
        if (rule93RatePercent(rewardAccount)) {
            problems.add("REWARD_93");
        }
        if (rule94Term(rewardAccount)) {
            problems.add("REWARD_94");
        }
        if (rule95Attempts(rewardAccount)) {
            problems.add("REWARD_95");
        }
        if (rule96LimitAmount(rewardAccount)) {
            problems.add("REWARD_96");
        }
        if (rule97Amount(rewardAccount)) {
            problems.add("REWARD_97");
        }
        return problems;
    }

    /** REWARD_01: amount < 2500. */
    boolean rule1Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REWARD_02: feeAmount >= 10000. */
    boolean rule2FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REWARD_03: priority >= 10. */
    boolean rule3Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() >= 10;
    }

    /** REWARD_04: score > 13. */
    boolean rule4Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() > 13;
    }

    /** REWARD_05: ratePercent >= 17.84. */
    boolean rule5RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("17.84")) >= 0;
    }

    /** REWARD_06: term < 19. */
    boolean rule6Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() < 19;
    }

    /** REWARD_07: attempts > 2. */
    boolean rule7Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() > 2;
    }

    /** REWARD_08: limitAmount < 25000. */
    boolean rule8LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REWARD_09: amount < 2500. */
    boolean rule9Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REWARD_10: feeAmount >= 10000. */
    boolean rule10FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REWARD_11: priority < 3. */
    boolean rule11Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() < 3;
    }

    /** REWARD_12: score > 21. */
    boolean rule12Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() > 21;
    }

    /** REWARD_13: ratePercent > 24.95. */
    boolean rule13RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("24.95")) > 0;
    }

    /** REWARD_14: term < 27. */
    boolean rule14Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() < 27;
    }

    /** REWARD_15: attempts < 33. */
    boolean rule15Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() < 33;
    }

    /** REWARD_16: limitAmount >= 1000. */
    boolean rule16LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REWARD_17: amount < 10000. */
    boolean rule17Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REWARD_18: feeAmount < 10000. */
    boolean rule18FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REWARD_19: priority > 19. */
    boolean rule19Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() > 19;
    }

    /** REWARD_20: score > 5. */
    boolean rule20Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() > 5;
    }

    /** REWARD_21: ratePercent < 13.85. */
    boolean rule21RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("13.85")) < 0;
    }

    /** REWARD_22: term < 23. */
    boolean rule22Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() < 23;
    }

    /** REWARD_23: attempts >= 28. */
    boolean rule23Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() >= 28;
    }

    /** REWARD_24: limitAmount > 5000. */
    boolean rule24LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REWARD_25: amount > 25000. */
    boolean rule25Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REWARD_26: feeAmount >= 5000. */
    boolean rule26FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REWARD_27: priority < 24. */
    boolean rule27Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() < 24;
    }

    /** REWARD_28: score > 29. */
    boolean rule28Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() > 29;
    }

    /** REWARD_29: ratePercent < 19.4. */
    boolean rule29RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("19.4")) < 0;
    }

    /** REWARD_30: term > 36. */
    boolean rule30Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() > 36;
    }

    /** REWARD_31: attempts > 17. */
    boolean rule31Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() > 17;
    }

    /** REWARD_32: limitAmount > 250. */
    boolean rule32LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REWARD_33: amount < 500. */
    boolean rule33Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REWARD_34: feeAmount >= 25000. */
    boolean rule34FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REWARD_35: priority > 35. */
    boolean rule35Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() > 35;
    }

    /** REWARD_36: score < 10. */
    boolean rule36Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() < 10;
    }

    /** REWARD_37: ratePercent < 10.85. */
    boolean rule37RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("10.85")) < 0;
    }

    /** REWARD_38: term > 13. */
    boolean rule38Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() > 13;
    }

    /** REWARD_39: attempts < 8. */
    boolean rule39Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() < 8;
    }

    /** REWARD_40: limitAmount > 5000. */
    boolean rule40LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REWARD_41: amount < 500. */
    boolean rule41Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** REWARD_42: feeAmount >= 25000. */
    boolean rule42FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REWARD_43: priority >= 16. */
    boolean rule43Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() >= 16;
    }

    /** REWARD_44: score > 25. */
    boolean rule44Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() > 25;
    }

    /** REWARD_45: ratePercent > 13.42. */
    boolean rule45RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("13.42")) > 0;
    }

    /** REWARD_46: term > 19. */
    boolean rule46Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() > 19;
    }

    /** REWARD_47: attempts >= 28. */
    boolean rule47Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() >= 28;
    }

    /** REWARD_48: limitAmount > 250. */
    boolean rule48LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REWARD_49: amount > 10000. */
    boolean rule49Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REWARD_50: feeAmount > 1000. */
    boolean rule50FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REWARD_51: priority < 37. */
    boolean rule51Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() < 37;
    }

    /** REWARD_52: score >= 17. */
    boolean rule52Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() >= 17;
    }

    /** REWARD_53: ratePercent >= 1.12. */
    boolean rule53RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("1.12")) >= 0;
    }

    /** REWARD_54: term >= 5. */
    boolean rule54Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() >= 5;
    }

    /** REWARD_55: attempts > 14. */
    boolean rule55Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() > 14;
    }

    /** REWARD_56: limitAmount > 25000. */
    boolean rule56LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REWARD_57: amount > 2500. */
    boolean rule57Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REWARD_58: feeAmount > 25000. */
    boolean rule58FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REWARD_59: priority > 34. */
    boolean rule59Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() > 34;
    }

    /** REWARD_60: score >= 11. */
    boolean rule60Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() >= 11;
    }

    /** REWARD_61: ratePercent > 6.81. */
    boolean rule61RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("6.81")) > 0;
    }

    /** REWARD_62: term < 37. */
    boolean rule62Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() < 37;
    }

    /** REWARD_63: attempts > 36. */
    boolean rule63Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() > 36;
    }

    /** REWARD_64: limitAmount < 5000. */
    boolean rule64LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** REWARD_65: amount > 250. */
    boolean rule65Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** REWARD_66: feeAmount >= 1000. */
    boolean rule66FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** REWARD_67: priority >= 33. */
    boolean rule67Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() >= 33;
    }

    /** REWARD_68: score < 13. */
    boolean rule68Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() < 13;
    }

    /** REWARD_69: ratePercent > 14.97. */
    boolean rule69RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("14.97")) > 0;
    }

    /** REWARD_70: term >= 17. */
    boolean rule70Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() >= 17;
    }

    /** REWARD_71: attempts >= 7. */
    boolean rule71Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() >= 7;
    }

    /** REWARD_72: limitAmount > 25000. */
    boolean rule72LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REWARD_73: amount > 500. */
    boolean rule73Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REWARD_74: feeAmount > 1000. */
    boolean rule74FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REWARD_75: priority > 8. */
    boolean rule75Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() > 8;
    }

    /** REWARD_76: score >= 31. */
    boolean rule76Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() >= 31;
    }

    /** REWARD_77: ratePercent < 6.3. */
    boolean rule77RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("6.3")) < 0;
    }

    /** REWARD_78: term < 19. */
    boolean rule78Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() < 19;
    }

    /** REWARD_79: attempts < 23. */
    boolean rule79Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() < 23;
    }

    /** REWARD_80: limitAmount >= 10000. */
    boolean rule80LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REWARD_81: amount > 25000. */
    boolean rule81Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REWARD_82: feeAmount < 250. */
    boolean rule82FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REWARD_83: priority < 32. */
    boolean rule83Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() < 32;
    }

    /** REWARD_84: score >= 7. */
    boolean rule84Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() >= 7;
    }

    /** REWARD_85: ratePercent > 21.23. */
    boolean rule85RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("21.23")) > 0;
    }

    /** REWARD_86: term < 18. */
    boolean rule86Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() < 18;
    }

    /** REWARD_87: attempts > 34. */
    boolean rule87Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() > 34;
    }

    /** REWARD_88: limitAmount >= 500. */
    boolean rule88LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** REWARD_89: amount >= 25000. */
    boolean rule89Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REWARD_90: feeAmount > 10000. */
    boolean rule90FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REWARD_91: priority < 29. */
    boolean rule91Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() < 29;
    }

    /** REWARD_92: score >= 10. */
    boolean rule92Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() >= 10;
    }

    /** REWARD_93: ratePercent > 11.49. */
    boolean rule93RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("11.49")) > 0;
    }

    /** REWARD_94: term > 35. */
    boolean rule94Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() > 35;
    }

    /** REWARD_95: attempts >= 18. */
    boolean rule95Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() >= 18;
    }

    /** REWARD_96: limitAmount >= 250. */
    boolean rule96LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REWARD_97: amount >= 2500. */
    boolean rule97Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }
}

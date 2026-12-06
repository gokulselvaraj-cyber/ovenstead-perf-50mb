package com.ovenstead.rewards.sync.service;

import com.ovenstead.rewards.sync.domain.RewardAccount;
import com.ovenstead.rewards.sync.repository.RewardAccountRepository;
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
        if (rule1Term(rewardAccount)) {
            problems.add("REWARD_01");
        }
        if (rule2LimitAmount(rewardAccount)) {
            problems.add("REWARD_02");
        }
        if (rule3Attempts(rewardAccount)) {
            problems.add("REWARD_03");
        }
        if (rule4FeeAmount(rewardAccount)) {
            problems.add("REWARD_04");
        }
        if (rule5Score(rewardAccount)) {
            problems.add("REWARD_05");
        }
        if (rule6Priority(rewardAccount)) {
            problems.add("REWARD_06");
        }
        if (rule7Amount(rewardAccount)) {
            problems.add("REWARD_07");
        }
        if (rule8RatePercent(rewardAccount)) {
            problems.add("REWARD_08");
        }
        if (rule9Term(rewardAccount)) {
            problems.add("REWARD_09");
        }
        if (rule10LimitAmount(rewardAccount)) {
            problems.add("REWARD_10");
        }
        if (rule11Attempts(rewardAccount)) {
            problems.add("REWARD_11");
        }
        if (rule12FeeAmount(rewardAccount)) {
            problems.add("REWARD_12");
        }
        if (rule13Score(rewardAccount)) {
            problems.add("REWARD_13");
        }
        if (rule14Priority(rewardAccount)) {
            problems.add("REWARD_14");
        }
        if (rule15Amount(rewardAccount)) {
            problems.add("REWARD_15");
        }
        if (rule16RatePercent(rewardAccount)) {
            problems.add("REWARD_16");
        }
        if (rule17Term(rewardAccount)) {
            problems.add("REWARD_17");
        }
        if (rule18LimitAmount(rewardAccount)) {
            problems.add("REWARD_18");
        }
        if (rule19Attempts(rewardAccount)) {
            problems.add("REWARD_19");
        }
        if (rule20FeeAmount(rewardAccount)) {
            problems.add("REWARD_20");
        }
        if (rule21Score(rewardAccount)) {
            problems.add("REWARD_21");
        }
        if (rule22Priority(rewardAccount)) {
            problems.add("REWARD_22");
        }
        if (rule23Amount(rewardAccount)) {
            problems.add("REWARD_23");
        }
        if (rule24RatePercent(rewardAccount)) {
            problems.add("REWARD_24");
        }
        if (rule25Term(rewardAccount)) {
            problems.add("REWARD_25");
        }
        if (rule26LimitAmount(rewardAccount)) {
            problems.add("REWARD_26");
        }
        if (rule27Attempts(rewardAccount)) {
            problems.add("REWARD_27");
        }
        if (rule28FeeAmount(rewardAccount)) {
            problems.add("REWARD_28");
        }
        if (rule29Score(rewardAccount)) {
            problems.add("REWARD_29");
        }
        if (rule30Priority(rewardAccount)) {
            problems.add("REWARD_30");
        }
        if (rule31Amount(rewardAccount)) {
            problems.add("REWARD_31");
        }
        if (rule32RatePercent(rewardAccount)) {
            problems.add("REWARD_32");
        }
        if (rule33Term(rewardAccount)) {
            problems.add("REWARD_33");
        }
        if (rule34LimitAmount(rewardAccount)) {
            problems.add("REWARD_34");
        }
        if (rule35Attempts(rewardAccount)) {
            problems.add("REWARD_35");
        }
        if (rule36FeeAmount(rewardAccount)) {
            problems.add("REWARD_36");
        }
        if (rule37Score(rewardAccount)) {
            problems.add("REWARD_37");
        }
        if (rule38Priority(rewardAccount)) {
            problems.add("REWARD_38");
        }
        if (rule39Amount(rewardAccount)) {
            problems.add("REWARD_39");
        }
        if (rule40RatePercent(rewardAccount)) {
            problems.add("REWARD_40");
        }
        if (rule41Term(rewardAccount)) {
            problems.add("REWARD_41");
        }
        if (rule42LimitAmount(rewardAccount)) {
            problems.add("REWARD_42");
        }
        if (rule43Attempts(rewardAccount)) {
            problems.add("REWARD_43");
        }
        if (rule44FeeAmount(rewardAccount)) {
            problems.add("REWARD_44");
        }
        if (rule45Score(rewardAccount)) {
            problems.add("REWARD_45");
        }
        if (rule46Priority(rewardAccount)) {
            problems.add("REWARD_46");
        }
        if (rule47Amount(rewardAccount)) {
            problems.add("REWARD_47");
        }
        if (rule48RatePercent(rewardAccount)) {
            problems.add("REWARD_48");
        }
        if (rule49Term(rewardAccount)) {
            problems.add("REWARD_49");
        }
        if (rule50LimitAmount(rewardAccount)) {
            problems.add("REWARD_50");
        }
        if (rule51Attempts(rewardAccount)) {
            problems.add("REWARD_51");
        }
        if (rule52FeeAmount(rewardAccount)) {
            problems.add("REWARD_52");
        }
        if (rule53Score(rewardAccount)) {
            problems.add("REWARD_53");
        }
        if (rule54Priority(rewardAccount)) {
            problems.add("REWARD_54");
        }
        if (rule55Amount(rewardAccount)) {
            problems.add("REWARD_55");
        }
        if (rule56RatePercent(rewardAccount)) {
            problems.add("REWARD_56");
        }
        if (rule57Term(rewardAccount)) {
            problems.add("REWARD_57");
        }
        if (rule58LimitAmount(rewardAccount)) {
            problems.add("REWARD_58");
        }
        if (rule59Attempts(rewardAccount)) {
            problems.add("REWARD_59");
        }
        if (rule60FeeAmount(rewardAccount)) {
            problems.add("REWARD_60");
        }
        if (rule61Score(rewardAccount)) {
            problems.add("REWARD_61");
        }
        if (rule62Priority(rewardAccount)) {
            problems.add("REWARD_62");
        }
        if (rule63Amount(rewardAccount)) {
            problems.add("REWARD_63");
        }
        if (rule64RatePercent(rewardAccount)) {
            problems.add("REWARD_64");
        }
        if (rule65Term(rewardAccount)) {
            problems.add("REWARD_65");
        }
        if (rule66LimitAmount(rewardAccount)) {
            problems.add("REWARD_66");
        }
        if (rule67Attempts(rewardAccount)) {
            problems.add("REWARD_67");
        }
        if (rule68FeeAmount(rewardAccount)) {
            problems.add("REWARD_68");
        }
        if (rule69Score(rewardAccount)) {
            problems.add("REWARD_69");
        }
        if (rule70Priority(rewardAccount)) {
            problems.add("REWARD_70");
        }
        if (rule71Amount(rewardAccount)) {
            problems.add("REWARD_71");
        }
        if (rule72RatePercent(rewardAccount)) {
            problems.add("REWARD_72");
        }
        if (rule73Term(rewardAccount)) {
            problems.add("REWARD_73");
        }
        if (rule74LimitAmount(rewardAccount)) {
            problems.add("REWARD_74");
        }
        if (rule75Attempts(rewardAccount)) {
            problems.add("REWARD_75");
        }
        if (rule76FeeAmount(rewardAccount)) {
            problems.add("REWARD_76");
        }
        if (rule77Score(rewardAccount)) {
            problems.add("REWARD_77");
        }
        if (rule78Priority(rewardAccount)) {
            problems.add("REWARD_78");
        }
        if (rule79Amount(rewardAccount)) {
            problems.add("REWARD_79");
        }
        if (rule80RatePercent(rewardAccount)) {
            problems.add("REWARD_80");
        }
        if (rule81Term(rewardAccount)) {
            problems.add("REWARD_81");
        }
        if (rule82LimitAmount(rewardAccount)) {
            problems.add("REWARD_82");
        }
        if (rule83Attempts(rewardAccount)) {
            problems.add("REWARD_83");
        }
        if (rule84FeeAmount(rewardAccount)) {
            problems.add("REWARD_84");
        }
        if (rule85Score(rewardAccount)) {
            problems.add("REWARD_85");
        }
        if (rule86Priority(rewardAccount)) {
            problems.add("REWARD_86");
        }
        if (rule87Amount(rewardAccount)) {
            problems.add("REWARD_87");
        }
        if (rule88RatePercent(rewardAccount)) {
            problems.add("REWARD_88");
        }
        if (rule89Term(rewardAccount)) {
            problems.add("REWARD_89");
        }
        if (rule90LimitAmount(rewardAccount)) {
            problems.add("REWARD_90");
        }
        if (rule91Attempts(rewardAccount)) {
            problems.add("REWARD_91");
        }
        if (rule92FeeAmount(rewardAccount)) {
            problems.add("REWARD_92");
        }
        if (rule93Score(rewardAccount)) {
            problems.add("REWARD_93");
        }
        if (rule94Priority(rewardAccount)) {
            problems.add("REWARD_94");
        }
        if (rule95Amount(rewardAccount)) {
            problems.add("REWARD_95");
        }
        if (rule96RatePercent(rewardAccount)) {
            problems.add("REWARD_96");
        }
        if (rule97Term(rewardAccount)) {
            problems.add("REWARD_97");
        }
        return problems;
    }

    /** REWARD_01: term >= 21. */
    boolean rule1Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() >= 21;
    }

    /** REWARD_02: limitAmount > 10000. */
    boolean rule2LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REWARD_03: attempts < 26. */
    boolean rule3Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() < 26;
    }

    /** REWARD_04: feeAmount > 1000. */
    boolean rule4FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REWARD_05: score >= 35. */
    boolean rule5Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() >= 35;
    }

    /** REWARD_06: priority < 9. */
    boolean rule6Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() < 9;
    }

    /** REWARD_07: amount > 25000. */
    boolean rule7Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REWARD_08: ratePercent > 6.22. */
    boolean rule8RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("6.22")) > 0;
    }

    /** REWARD_09: term >= 30. */
    boolean rule9Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() >= 30;
    }

    /** REWARD_10: limitAmount > 2500. */
    boolean rule10LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REWARD_11: attempts > 25. */
    boolean rule11Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() > 25;
    }

    /** REWARD_12: feeAmount > 10000. */
    boolean rule12FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REWARD_13: score > 10. */
    boolean rule13Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() > 10;
    }

    /** REWARD_14: priority < 10. */
    boolean rule14Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() < 10;
    }

    /** REWARD_15: amount > 5000. */
    boolean rule15Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REWARD_16: ratePercent < 3.91. */
    boolean rule16RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("3.91")) < 0;
    }

    /** REWARD_17: term > 26. */
    boolean rule17Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() > 26;
    }

    /** REWARD_18: limitAmount > 25000. */
    boolean rule18LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** REWARD_19: attempts >= 4. */
    boolean rule19Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() >= 4;
    }

    /** REWARD_20: feeAmount > 1000. */
    boolean rule20FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REWARD_21: score >= 23. */
    boolean rule21Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() >= 23;
    }

    /** REWARD_22: priority >= 39. */
    boolean rule22Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() >= 39;
    }

    /** REWARD_23: amount >= 25000. */
    boolean rule23Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REWARD_24: ratePercent > 12.24. */
    boolean rule24RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("12.24")) > 0;
    }

    /** REWARD_25: term > 22. */
    boolean rule25Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() > 22;
    }

    /** REWARD_26: limitAmount > 5000. */
    boolean rule26LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** REWARD_27: attempts < 40. */
    boolean rule27Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() < 40;
    }

    /** REWARD_28: feeAmount < 250. */
    boolean rule28FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REWARD_29: score >= 32. */
    boolean rule29Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() >= 32;
    }

    /** REWARD_30: priority > 19. */
    boolean rule30Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() > 19;
    }

    /** REWARD_31: amount >= 10000. */
    boolean rule31Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REWARD_32: ratePercent < 11.78. */
    boolean rule32RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("11.78")) < 0;
    }

    /** REWARD_33: term < 3. */
    boolean rule33Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() < 3;
    }

    /** REWARD_34: limitAmount >= 10000. */
    boolean rule34LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REWARD_35: attempts < 19. */
    boolean rule35Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() < 19;
    }

    /** REWARD_36: feeAmount < 25000. */
    boolean rule36FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** REWARD_37: score >= 38. */
    boolean rule37Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() >= 38;
    }

    /** REWARD_38: priority > 40. */
    boolean rule38Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() > 40;
    }

    /** REWARD_39: amount > 10000. */
    boolean rule39Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** REWARD_40: ratePercent >= 29.12. */
    boolean rule40RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("29.12")) >= 0;
    }

    /** REWARD_41: term < 40. */
    boolean rule41Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() < 40;
    }

    /** REWARD_42: limitAmount >= 5000. */
    boolean rule42LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REWARD_43: attempts >= 2. */
    boolean rule43Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() >= 2;
    }

    /** REWARD_44: feeAmount < 10000. */
    boolean rule44FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REWARD_45: score > 5. */
    boolean rule45Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() > 5;
    }

    /** REWARD_46: priority >= 29. */
    boolean rule46Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() >= 29;
    }

    /** REWARD_47: amount > 2500. */
    boolean rule47Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** REWARD_48: ratePercent > 10.25. */
    boolean rule48RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("10.25")) > 0;
    }

    /** REWARD_49: term < 36. */
    boolean rule49Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() < 36;
    }

    /** REWARD_50: limitAmount >= 25000. */
    boolean rule50LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REWARD_51: attempts > 38. */
    boolean rule51Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() > 38;
    }

    /** REWARD_52: feeAmount >= 25000. */
    boolean rule52FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REWARD_53: score < 32. */
    boolean rule53Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() < 32;
    }

    /** REWARD_54: priority > 12. */
    boolean rule54Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() > 12;
    }

    /** REWARD_55: amount >= 25000. */
    boolean rule55Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REWARD_56: ratePercent >= 5.99. */
    boolean rule56RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("5.99")) >= 0;
    }

    /** REWARD_57: term < 19. */
    boolean rule57Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() < 19;
    }

    /** REWARD_58: limitAmount < 2500. */
    boolean rule58LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REWARD_59: attempts >= 2. */
    boolean rule59Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() >= 2;
    }

    /** REWARD_60: feeAmount < 10000. */
    boolean rule60FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REWARD_61: score > 38. */
    boolean rule61Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() > 38;
    }

    /** REWARD_62: priority > 10. */
    boolean rule62Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() > 10;
    }

    /** REWARD_63: amount < 250. */
    boolean rule63Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** REWARD_64: ratePercent >= 21.8. */
    boolean rule64RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("21.8")) >= 0;
    }

    /** REWARD_65: term < 7. */
    boolean rule65Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() < 7;
    }

    /** REWARD_66: limitAmount >= 5000. */
    boolean rule66LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** REWARD_67: attempts < 21. */
    boolean rule67Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() < 21;
    }

    /** REWARD_68: feeAmount > 1000. */
    boolean rule68FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** REWARD_69: score < 33. */
    boolean rule69Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() < 33;
    }

    /** REWARD_70: priority < 24. */
    boolean rule70Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() < 24;
    }

    /** REWARD_71: amount < 2500. */
    boolean rule71Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REWARD_72: ratePercent >= 6.17. */
    boolean rule72RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("6.17")) >= 0;
    }

    /** REWARD_73: term > 16. */
    boolean rule73Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() > 16;
    }

    /** REWARD_74: limitAmount > 500. */
    boolean rule74LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REWARD_75: attempts > 3. */
    boolean rule75Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() > 3;
    }

    /** REWARD_76: feeAmount < 10000. */
    boolean rule76FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** REWARD_77: score < 2. */
    boolean rule77Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() < 2;
    }

    /** REWARD_78: priority >= 34. */
    boolean rule78Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() >= 34;
    }

    /** REWARD_79: amount >= 10000. */
    boolean rule79Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REWARD_80: ratePercent > 18.32. */
    boolean rule80RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("18.32")) > 0;
    }

    /** REWARD_81: term < 34. */
    boolean rule81Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() < 34;
    }

    /** REWARD_82: limitAmount >= 250. */
    boolean rule82LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** REWARD_83: attempts > 24. */
    boolean rule83Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() > 24;
    }

    /** REWARD_84: feeAmount >= 25000. */
    boolean rule84FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** REWARD_85: score < 15. */
    boolean rule85Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() < 15;
    }

    /** REWARD_86: priority > 35. */
    boolean rule86Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() > 35;
    }

    /** REWARD_87: amount > 500. */
    boolean rule87Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REWARD_88: ratePercent >= 23.01. */
    boolean rule88RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("23.01")) >= 0;
    }

    /** REWARD_89: term < 9. */
    boolean rule89Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() < 9;
    }

    /** REWARD_90: limitAmount > 500. */
    boolean rule90LimitAmount(RewardAccount rewardAccount) {
        return rewardAccount.getLimitAmount() != null && rewardAccount.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** REWARD_91: attempts > 3. */
    boolean rule91Attempts(RewardAccount rewardAccount) {
        return rewardAccount.getAttempts() > 3;
    }

    /** REWARD_92: feeAmount >= 10000. */
    boolean rule92FeeAmount(RewardAccount rewardAccount) {
        return rewardAccount.getFeeAmount() != null && rewardAccount.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** REWARD_93: score > 10. */
    boolean rule93Score(RewardAccount rewardAccount) {
        return rewardAccount.getScore() > 10;
    }

    /** REWARD_94: priority < 4. */
    boolean rule94Priority(RewardAccount rewardAccount) {
        return rewardAccount.getPriority() < 4;
    }

    /** REWARD_95: amount < 2500. */
    boolean rule95Amount(RewardAccount rewardAccount) {
        return rewardAccount.getAmount() != null && rewardAccount.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** REWARD_96: ratePercent >= 26.73. */
    boolean rule96RatePercent(RewardAccount rewardAccount) {
        return rewardAccount.getRatePercent() != null && rewardAccount.getRatePercent().compareTo(new BigDecimal("26.73")) >= 0;
    }

    /** REWARD_97: term > 10. */
    boolean rule97Term(RewardAccount rewardAccount) {
        return rewardAccount.getTerm() > 10;
    }
}

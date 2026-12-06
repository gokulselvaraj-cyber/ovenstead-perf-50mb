package com.ovenstead.treasury.batch.service;

import com.ovenstead.treasury.batch.domain.LiquidityPosition;
import com.ovenstead.treasury.batch.repository.LiquidityPositionRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for LiquidityPosition. Thresholds agreed with the treasury product owner. */
public class LiquidityPositionService {

    private final LiquidityPositionRepository repository;

    public LiquidityPositionService(LiquidityPositionRepository repository) {
        this.repository = repository;
    }

    public LiquidityPosition create(LiquidityPosition liquidityPosition) {
        List<String> problems = validate(liquidityPosition);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(liquidityPosition);
    }

    public List<String> validate(LiquidityPosition liquidityPosition) {
        List<String> problems = new ArrayList<>();
        if (rule1LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_01");
        }
        if (rule2RatePercent(liquidityPosition)) {
            problems.add("LIQUID_02");
        }
        if (rule3Priority(liquidityPosition)) {
            problems.add("LIQUID_03");
        }
        if (rule4FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_04");
        }
        if (rule5Amount(liquidityPosition)) {
            problems.add("LIQUID_05");
        }
        if (rule6Score(liquidityPosition)) {
            problems.add("LIQUID_06");
        }
        if (rule7Attempts(liquidityPosition)) {
            problems.add("LIQUID_07");
        }
        if (rule8Term(liquidityPosition)) {
            problems.add("LIQUID_08");
        }
        if (rule9LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_09");
        }
        if (rule10RatePercent(liquidityPosition)) {
            problems.add("LIQUID_10");
        }
        if (rule11Priority(liquidityPosition)) {
            problems.add("LIQUID_11");
        }
        if (rule12FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_12");
        }
        if (rule13Amount(liquidityPosition)) {
            problems.add("LIQUID_13");
        }
        if (rule14Score(liquidityPosition)) {
            problems.add("LIQUID_14");
        }
        if (rule15Attempts(liquidityPosition)) {
            problems.add("LIQUID_15");
        }
        if (rule16Term(liquidityPosition)) {
            problems.add("LIQUID_16");
        }
        if (rule17LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_17");
        }
        if (rule18RatePercent(liquidityPosition)) {
            problems.add("LIQUID_18");
        }
        if (rule19Priority(liquidityPosition)) {
            problems.add("LIQUID_19");
        }
        if (rule20FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_20");
        }
        if (rule21Amount(liquidityPosition)) {
            problems.add("LIQUID_21");
        }
        if (rule22Score(liquidityPosition)) {
            problems.add("LIQUID_22");
        }
        if (rule23Attempts(liquidityPosition)) {
            problems.add("LIQUID_23");
        }
        if (rule24Term(liquidityPosition)) {
            problems.add("LIQUID_24");
        }
        if (rule25LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_25");
        }
        if (rule26RatePercent(liquidityPosition)) {
            problems.add("LIQUID_26");
        }
        if (rule27Priority(liquidityPosition)) {
            problems.add("LIQUID_27");
        }
        if (rule28FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_28");
        }
        if (rule29Amount(liquidityPosition)) {
            problems.add("LIQUID_29");
        }
        if (rule30Score(liquidityPosition)) {
            problems.add("LIQUID_30");
        }
        if (rule31Attempts(liquidityPosition)) {
            problems.add("LIQUID_31");
        }
        if (rule32Term(liquidityPosition)) {
            problems.add("LIQUID_32");
        }
        if (rule33LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_33");
        }
        if (rule34RatePercent(liquidityPosition)) {
            problems.add("LIQUID_34");
        }
        if (rule35Priority(liquidityPosition)) {
            problems.add("LIQUID_35");
        }
        if (rule36FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_36");
        }
        if (rule37Amount(liquidityPosition)) {
            problems.add("LIQUID_37");
        }
        if (rule38Score(liquidityPosition)) {
            problems.add("LIQUID_38");
        }
        if (rule39Attempts(liquidityPosition)) {
            problems.add("LIQUID_39");
        }
        if (rule40Term(liquidityPosition)) {
            problems.add("LIQUID_40");
        }
        if (rule41LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_41");
        }
        if (rule42RatePercent(liquidityPosition)) {
            problems.add("LIQUID_42");
        }
        if (rule43Priority(liquidityPosition)) {
            problems.add("LIQUID_43");
        }
        if (rule44FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_44");
        }
        if (rule45Amount(liquidityPosition)) {
            problems.add("LIQUID_45");
        }
        if (rule46Score(liquidityPosition)) {
            problems.add("LIQUID_46");
        }
        if (rule47Attempts(liquidityPosition)) {
            problems.add("LIQUID_47");
        }
        if (rule48Term(liquidityPosition)) {
            problems.add("LIQUID_48");
        }
        if (rule49LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_49");
        }
        if (rule50RatePercent(liquidityPosition)) {
            problems.add("LIQUID_50");
        }
        if (rule51Priority(liquidityPosition)) {
            problems.add("LIQUID_51");
        }
        if (rule52FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_52");
        }
        if (rule53Amount(liquidityPosition)) {
            problems.add("LIQUID_53");
        }
        if (rule54Score(liquidityPosition)) {
            problems.add("LIQUID_54");
        }
        if (rule55Attempts(liquidityPosition)) {
            problems.add("LIQUID_55");
        }
        if (rule56Term(liquidityPosition)) {
            problems.add("LIQUID_56");
        }
        if (rule57LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_57");
        }
        if (rule58RatePercent(liquidityPosition)) {
            problems.add("LIQUID_58");
        }
        if (rule59Priority(liquidityPosition)) {
            problems.add("LIQUID_59");
        }
        if (rule60FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_60");
        }
        if (rule61Amount(liquidityPosition)) {
            problems.add("LIQUID_61");
        }
        if (rule62Score(liquidityPosition)) {
            problems.add("LIQUID_62");
        }
        if (rule63Attempts(liquidityPosition)) {
            problems.add("LIQUID_63");
        }
        if (rule64Term(liquidityPosition)) {
            problems.add("LIQUID_64");
        }
        if (rule65LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_65");
        }
        if (rule66RatePercent(liquidityPosition)) {
            problems.add("LIQUID_66");
        }
        if (rule67Priority(liquidityPosition)) {
            problems.add("LIQUID_67");
        }
        if (rule68FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_68");
        }
        if (rule69Amount(liquidityPosition)) {
            problems.add("LIQUID_69");
        }
        if (rule70Score(liquidityPosition)) {
            problems.add("LIQUID_70");
        }
        if (rule71Attempts(liquidityPosition)) {
            problems.add("LIQUID_71");
        }
        if (rule72Term(liquidityPosition)) {
            problems.add("LIQUID_72");
        }
        if (rule73LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_73");
        }
        if (rule74RatePercent(liquidityPosition)) {
            problems.add("LIQUID_74");
        }
        if (rule75Priority(liquidityPosition)) {
            problems.add("LIQUID_75");
        }
        if (rule76FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_76");
        }
        if (rule77Amount(liquidityPosition)) {
            problems.add("LIQUID_77");
        }
        if (rule78Score(liquidityPosition)) {
            problems.add("LIQUID_78");
        }
        if (rule79Attempts(liquidityPosition)) {
            problems.add("LIQUID_79");
        }
        if (rule80Term(liquidityPosition)) {
            problems.add("LIQUID_80");
        }
        if (rule81LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_81");
        }
        if (rule82RatePercent(liquidityPosition)) {
            problems.add("LIQUID_82");
        }
        if (rule83Priority(liquidityPosition)) {
            problems.add("LIQUID_83");
        }
        if (rule84FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_84");
        }
        if (rule85Amount(liquidityPosition)) {
            problems.add("LIQUID_85");
        }
        if (rule86Score(liquidityPosition)) {
            problems.add("LIQUID_86");
        }
        if (rule87Attempts(liquidityPosition)) {
            problems.add("LIQUID_87");
        }
        if (rule88Term(liquidityPosition)) {
            problems.add("LIQUID_88");
        }
        if (rule89LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_89");
        }
        if (rule90RatePercent(liquidityPosition)) {
            problems.add("LIQUID_90");
        }
        if (rule91Priority(liquidityPosition)) {
            problems.add("LIQUID_91");
        }
        if (rule92FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_92");
        }
        if (rule93Amount(liquidityPosition)) {
            problems.add("LIQUID_93");
        }
        if (rule94Score(liquidityPosition)) {
            problems.add("LIQUID_94");
        }
        if (rule95Attempts(liquidityPosition)) {
            problems.add("LIQUID_95");
        }
        if (rule96Term(liquidityPosition)) {
            problems.add("LIQUID_96");
        }
        if (rule97LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_97");
        }
        return problems;
    }

    /** LIQUID_01: limitAmount >= 250. */
    boolean rule1LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** LIQUID_02: ratePercent >= 1.9. */
    boolean rule2RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("1.9")) >= 0;
    }

    /** LIQUID_03: priority < 39. */
    boolean rule3Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 39;
    }

    /** LIQUID_04: feeAmount < 2500. */
    boolean rule4FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** LIQUID_05: amount >= 5000. */
    boolean rule5Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** LIQUID_06: score < 22. */
    boolean rule6Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 22;
    }

    /** LIQUID_07: attempts < 19. */
    boolean rule7Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 19;
    }

    /** LIQUID_08: term > 15. */
    boolean rule8Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 15;
    }

    /** LIQUID_09: limitAmount >= 500. */
    boolean rule9LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** LIQUID_10: ratePercent >= 12.4. */
    boolean rule10RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("12.4")) >= 0;
    }

    /** LIQUID_11: priority >= 31. */
    boolean rule11Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 31;
    }

    /** LIQUID_12: feeAmount > 500. */
    boolean rule12FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** LIQUID_13: amount >= 10000. */
    boolean rule13Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** LIQUID_14: score < 20. */
    boolean rule14Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 20;
    }

    /** LIQUID_15: attempts >= 35. */
    boolean rule15Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 35;
    }

    /** LIQUID_16: term >= 2. */
    boolean rule16Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 2;
    }

    /** LIQUID_17: limitAmount > 500. */
    boolean rule17LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** LIQUID_18: ratePercent > 23.44. */
    boolean rule18RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("23.44")) > 0;
    }

    /** LIQUID_19: priority >= 18. */
    boolean rule19Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 18;
    }

    /** LIQUID_20: feeAmount > 1000. */
    boolean rule20FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** LIQUID_21: amount >= 1000. */
    boolean rule21Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** LIQUID_22: score >= 32. */
    boolean rule22Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 32;
    }

    /** LIQUID_23: attempts >= 32. */
    boolean rule23Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 32;
    }

    /** LIQUID_24: term > 30. */
    boolean rule24Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 30;
    }

    /** LIQUID_25: limitAmount >= 10000. */
    boolean rule25LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** LIQUID_26: ratePercent > 25.44. */
    boolean rule26RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("25.44")) > 0;
    }

    /** LIQUID_27: priority > 27. */
    boolean rule27Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 27;
    }

    /** LIQUID_28: feeAmount < 500. */
    boolean rule28FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** LIQUID_29: amount > 2500. */
    boolean rule29Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** LIQUID_30: score > 23. */
    boolean rule30Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 23;
    }

    /** LIQUID_31: attempts > 6. */
    boolean rule31Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() > 6;
    }

    /** LIQUID_32: term < 34. */
    boolean rule32Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 34;
    }

    /** LIQUID_33: limitAmount >= 10000. */
    boolean rule33LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** LIQUID_34: ratePercent < 8.86. */
    boolean rule34RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("8.86")) < 0;
    }

    /** LIQUID_35: priority < 2. */
    boolean rule35Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 2;
    }

    /** LIQUID_36: feeAmount < 25000. */
    boolean rule36FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** LIQUID_37: amount > 1000. */
    boolean rule37Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** LIQUID_38: score >= 12. */
    boolean rule38Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 12;
    }

    /** LIQUID_39: attempts < 29. */
    boolean rule39Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 29;
    }

    /** LIQUID_40: term >= 15. */
    boolean rule40Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 15;
    }

    /** LIQUID_41: limitAmount < 25000. */
    boolean rule41LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** LIQUID_42: ratePercent > 19.61. */
    boolean rule42RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("19.61")) > 0;
    }

    /** LIQUID_43: priority < 18. */
    boolean rule43Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 18;
    }

    /** LIQUID_44: feeAmount >= 10000. */
    boolean rule44FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** LIQUID_45: amount > 2500. */
    boolean rule45Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** LIQUID_46: score >= 32. */
    boolean rule46Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 32;
    }

    /** LIQUID_47: attempts >= 12. */
    boolean rule47Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 12;
    }

    /** LIQUID_48: term > 36. */
    boolean rule48Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 36;
    }

    /** LIQUID_49: limitAmount < 1000. */
    boolean rule49LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** LIQUID_50: ratePercent >= 23.11. */
    boolean rule50RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("23.11")) >= 0;
    }

    /** LIQUID_51: priority >= 25. */
    boolean rule51Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 25;
    }

    /** LIQUID_52: feeAmount > 250. */
    boolean rule52FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** LIQUID_53: amount > 5000. */
    boolean rule53Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** LIQUID_54: score >= 35. */
    boolean rule54Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 35;
    }

    /** LIQUID_55: attempts >= 20. */
    boolean rule55Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 20;
    }

    /** LIQUID_56: term >= 35. */
    boolean rule56Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 35;
    }

    /** LIQUID_57: limitAmount > 2500. */
    boolean rule57LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** LIQUID_58: ratePercent < 13.97. */
    boolean rule58RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("13.97")) < 0;
    }

    /** LIQUID_59: priority >= 11. */
    boolean rule59Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 11;
    }

    /** LIQUID_60: feeAmount < 5000. */
    boolean rule60FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** LIQUID_61: amount < 25000. */
    boolean rule61Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** LIQUID_62: score > 14. */
    boolean rule62Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 14;
    }

    /** LIQUID_63: attempts < 28. */
    boolean rule63Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 28;
    }

    /** LIQUID_64: term > 8. */
    boolean rule64Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 8;
    }

    /** LIQUID_65: limitAmount > 1000. */
    boolean rule65LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** LIQUID_66: ratePercent < 1.38. */
    boolean rule66RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("1.38")) < 0;
    }

    /** LIQUID_67: priority < 4. */
    boolean rule67Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 4;
    }

    /** LIQUID_68: feeAmount > 10000. */
    boolean rule68FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LIQUID_69: amount >= 5000. */
    boolean rule69Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** LIQUID_70: score > 38. */
    boolean rule70Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 38;
    }

    /** LIQUID_71: attempts > 40. */
    boolean rule71Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() > 40;
    }

    /** LIQUID_72: term >= 15. */
    boolean rule72Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 15;
    }

    /** LIQUID_73: limitAmount < 1000. */
    boolean rule73LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** LIQUID_74: ratePercent > 25.41. */
    boolean rule74RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("25.41")) > 0;
    }

    /** LIQUID_75: priority > 5. */
    boolean rule75Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 5;
    }

    /** LIQUID_76: feeAmount > 25000. */
    boolean rule76FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** LIQUID_77: amount < 2500. */
    boolean rule77Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** LIQUID_78: score < 35. */
    boolean rule78Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 35;
    }

    /** LIQUID_79: attempts < 8. */
    boolean rule79Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 8;
    }

    /** LIQUID_80: term >= 33. */
    boolean rule80Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 33;
    }

    /** LIQUID_81: limitAmount < 2500. */
    boolean rule81LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** LIQUID_82: ratePercent >= 18.42. */
    boolean rule82RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("18.42")) >= 0;
    }

    /** LIQUID_83: priority > 27. */
    boolean rule83Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 27;
    }

    /** LIQUID_84: feeAmount < 10000. */
    boolean rule84FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** LIQUID_85: amount > 2500. */
    boolean rule85Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** LIQUID_86: score > 34. */
    boolean rule86Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 34;
    }

    /** LIQUID_87: attempts >= 21. */
    boolean rule87Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 21;
    }

    /** LIQUID_88: term > 32. */
    boolean rule88Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 32;
    }

    /** LIQUID_89: limitAmount > 250. */
    boolean rule89LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** LIQUID_90: ratePercent < 6.23. */
    boolean rule90RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("6.23")) < 0;
    }

    /** LIQUID_91: priority >= 3. */
    boolean rule91Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 3;
    }

    /** LIQUID_92: feeAmount < 5000. */
    boolean rule92FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** LIQUID_93: amount < 5000. */
    boolean rule93Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** LIQUID_94: score >= 7. */
    boolean rule94Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 7;
    }

    /** LIQUID_95: attempts < 7. */
    boolean rule95Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 7;
    }

    /** LIQUID_96: term > 34. */
    boolean rule96Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 34;
    }

    /** LIQUID_97: limitAmount >= 10000. */
    boolean rule97LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }
}

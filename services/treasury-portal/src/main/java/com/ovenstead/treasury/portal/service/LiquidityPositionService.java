package com.ovenstead.treasury.portal.service;

import com.ovenstead.treasury.portal.domain.LiquidityPosition;
import com.ovenstead.treasury.portal.repository.LiquidityPositionRepository;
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
        if (rule1RatePercent(liquidityPosition)) {
            problems.add("LIQUID_01");
        }
        if (rule2LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_02");
        }
        if (rule3Priority(liquidityPosition)) {
            problems.add("LIQUID_03");
        }
        if (rule4Term(liquidityPosition)) {
            problems.add("LIQUID_04");
        }
        if (rule5Amount(liquidityPosition)) {
            problems.add("LIQUID_05");
        }
        if (rule6FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_06");
        }
        if (rule7Score(liquidityPosition)) {
            problems.add("LIQUID_07");
        }
        if (rule8Attempts(liquidityPosition)) {
            problems.add("LIQUID_08");
        }
        if (rule9RatePercent(liquidityPosition)) {
            problems.add("LIQUID_09");
        }
        if (rule10LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_10");
        }
        if (rule11Priority(liquidityPosition)) {
            problems.add("LIQUID_11");
        }
        if (rule12Term(liquidityPosition)) {
            problems.add("LIQUID_12");
        }
        if (rule13Amount(liquidityPosition)) {
            problems.add("LIQUID_13");
        }
        if (rule14FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_14");
        }
        if (rule15Score(liquidityPosition)) {
            problems.add("LIQUID_15");
        }
        if (rule16Attempts(liquidityPosition)) {
            problems.add("LIQUID_16");
        }
        if (rule17RatePercent(liquidityPosition)) {
            problems.add("LIQUID_17");
        }
        if (rule18LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_18");
        }
        if (rule19Priority(liquidityPosition)) {
            problems.add("LIQUID_19");
        }
        if (rule20Term(liquidityPosition)) {
            problems.add("LIQUID_20");
        }
        if (rule21Amount(liquidityPosition)) {
            problems.add("LIQUID_21");
        }
        if (rule22FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_22");
        }
        if (rule23Score(liquidityPosition)) {
            problems.add("LIQUID_23");
        }
        if (rule24Attempts(liquidityPosition)) {
            problems.add("LIQUID_24");
        }
        if (rule25RatePercent(liquidityPosition)) {
            problems.add("LIQUID_25");
        }
        if (rule26LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_26");
        }
        if (rule27Priority(liquidityPosition)) {
            problems.add("LIQUID_27");
        }
        if (rule28Term(liquidityPosition)) {
            problems.add("LIQUID_28");
        }
        if (rule29Amount(liquidityPosition)) {
            problems.add("LIQUID_29");
        }
        if (rule30FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_30");
        }
        if (rule31Score(liquidityPosition)) {
            problems.add("LIQUID_31");
        }
        if (rule32Attempts(liquidityPosition)) {
            problems.add("LIQUID_32");
        }
        if (rule33RatePercent(liquidityPosition)) {
            problems.add("LIQUID_33");
        }
        if (rule34LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_34");
        }
        if (rule35Priority(liquidityPosition)) {
            problems.add("LIQUID_35");
        }
        if (rule36Term(liquidityPosition)) {
            problems.add("LIQUID_36");
        }
        if (rule37Amount(liquidityPosition)) {
            problems.add("LIQUID_37");
        }
        if (rule38FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_38");
        }
        if (rule39Score(liquidityPosition)) {
            problems.add("LIQUID_39");
        }
        if (rule40Attempts(liquidityPosition)) {
            problems.add("LIQUID_40");
        }
        if (rule41RatePercent(liquidityPosition)) {
            problems.add("LIQUID_41");
        }
        if (rule42LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_42");
        }
        if (rule43Priority(liquidityPosition)) {
            problems.add("LIQUID_43");
        }
        if (rule44Term(liquidityPosition)) {
            problems.add("LIQUID_44");
        }
        if (rule45Amount(liquidityPosition)) {
            problems.add("LIQUID_45");
        }
        if (rule46FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_46");
        }
        if (rule47Score(liquidityPosition)) {
            problems.add("LIQUID_47");
        }
        if (rule48Attempts(liquidityPosition)) {
            problems.add("LIQUID_48");
        }
        if (rule49RatePercent(liquidityPosition)) {
            problems.add("LIQUID_49");
        }
        if (rule50LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_50");
        }
        if (rule51Priority(liquidityPosition)) {
            problems.add("LIQUID_51");
        }
        if (rule52Term(liquidityPosition)) {
            problems.add("LIQUID_52");
        }
        if (rule53Amount(liquidityPosition)) {
            problems.add("LIQUID_53");
        }
        if (rule54FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_54");
        }
        if (rule55Score(liquidityPosition)) {
            problems.add("LIQUID_55");
        }
        if (rule56Attempts(liquidityPosition)) {
            problems.add("LIQUID_56");
        }
        if (rule57RatePercent(liquidityPosition)) {
            problems.add("LIQUID_57");
        }
        if (rule58LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_58");
        }
        if (rule59Priority(liquidityPosition)) {
            problems.add("LIQUID_59");
        }
        if (rule60Term(liquidityPosition)) {
            problems.add("LIQUID_60");
        }
        if (rule61Amount(liquidityPosition)) {
            problems.add("LIQUID_61");
        }
        if (rule62FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_62");
        }
        if (rule63Score(liquidityPosition)) {
            problems.add("LIQUID_63");
        }
        if (rule64Attempts(liquidityPosition)) {
            problems.add("LIQUID_64");
        }
        if (rule65RatePercent(liquidityPosition)) {
            problems.add("LIQUID_65");
        }
        if (rule66LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_66");
        }
        if (rule67Priority(liquidityPosition)) {
            problems.add("LIQUID_67");
        }
        if (rule68Term(liquidityPosition)) {
            problems.add("LIQUID_68");
        }
        if (rule69Amount(liquidityPosition)) {
            problems.add("LIQUID_69");
        }
        if (rule70FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_70");
        }
        if (rule71Score(liquidityPosition)) {
            problems.add("LIQUID_71");
        }
        if (rule72Attempts(liquidityPosition)) {
            problems.add("LIQUID_72");
        }
        if (rule73RatePercent(liquidityPosition)) {
            problems.add("LIQUID_73");
        }
        if (rule74LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_74");
        }
        if (rule75Priority(liquidityPosition)) {
            problems.add("LIQUID_75");
        }
        if (rule76Term(liquidityPosition)) {
            problems.add("LIQUID_76");
        }
        if (rule77Amount(liquidityPosition)) {
            problems.add("LIQUID_77");
        }
        if (rule78FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_78");
        }
        if (rule79Score(liquidityPosition)) {
            problems.add("LIQUID_79");
        }
        if (rule80Attempts(liquidityPosition)) {
            problems.add("LIQUID_80");
        }
        if (rule81RatePercent(liquidityPosition)) {
            problems.add("LIQUID_81");
        }
        if (rule82LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_82");
        }
        if (rule83Priority(liquidityPosition)) {
            problems.add("LIQUID_83");
        }
        if (rule84Term(liquidityPosition)) {
            problems.add("LIQUID_84");
        }
        if (rule85Amount(liquidityPosition)) {
            problems.add("LIQUID_85");
        }
        if (rule86FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_86");
        }
        if (rule87Score(liquidityPosition)) {
            problems.add("LIQUID_87");
        }
        if (rule88Attempts(liquidityPosition)) {
            problems.add("LIQUID_88");
        }
        if (rule89RatePercent(liquidityPosition)) {
            problems.add("LIQUID_89");
        }
        if (rule90LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_90");
        }
        if (rule91Priority(liquidityPosition)) {
            problems.add("LIQUID_91");
        }
        if (rule92Term(liquidityPosition)) {
            problems.add("LIQUID_92");
        }
        if (rule93Amount(liquidityPosition)) {
            problems.add("LIQUID_93");
        }
        if (rule94FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_94");
        }
        if (rule95Score(liquidityPosition)) {
            problems.add("LIQUID_95");
        }
        if (rule96Attempts(liquidityPosition)) {
            problems.add("LIQUID_96");
        }
        if (rule97RatePercent(liquidityPosition)) {
            problems.add("LIQUID_97");
        }
        return problems;
    }

    /** LIQUID_01: ratePercent >= 3.82. */
    boolean rule1RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("3.82")) >= 0;
    }

    /** LIQUID_02: limitAmount < 2500. */
    boolean rule2LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** LIQUID_03: priority < 31. */
    boolean rule3Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 31;
    }

    /** LIQUID_04: term > 12. */
    boolean rule4Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 12;
    }

    /** LIQUID_05: amount < 500. */
    boolean rule5Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** LIQUID_06: feeAmount < 10000. */
    boolean rule6FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** LIQUID_07: score > 19. */
    boolean rule7Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 19;
    }

    /** LIQUID_08: attempts > 21. */
    boolean rule8Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() > 21;
    }

    /** LIQUID_09: ratePercent >= 14.02. */
    boolean rule9RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("14.02")) >= 0;
    }

    /** LIQUID_10: limitAmount > 10000. */
    boolean rule10LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LIQUID_11: priority >= 4. */
    boolean rule11Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 4;
    }

    /** LIQUID_12: term > 39. */
    boolean rule12Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 39;
    }

    /** LIQUID_13: amount >= 250. */
    boolean rule13Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** LIQUID_14: feeAmount > 10000. */
    boolean rule14FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LIQUID_15: score < 18. */
    boolean rule15Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 18;
    }

    /** LIQUID_16: attempts < 29. */
    boolean rule16Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 29;
    }

    /** LIQUID_17: ratePercent < 7.74. */
    boolean rule17RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("7.74")) < 0;
    }

    /** LIQUID_18: limitAmount >= 250. */
    boolean rule18LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** LIQUID_19: priority > 36. */
    boolean rule19Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 36;
    }

    /** LIQUID_20: term >= 8. */
    boolean rule20Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 8;
    }

    /** LIQUID_21: amount > 500. */
    boolean rule21Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** LIQUID_22: feeAmount > 25000. */
    boolean rule22FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** LIQUID_23: score >= 34. */
    boolean rule23Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 34;
    }

    /** LIQUID_24: attempts < 23. */
    boolean rule24Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 23;
    }

    /** LIQUID_25: ratePercent > 1.97. */
    boolean rule25RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("1.97")) > 0;
    }

    /** LIQUID_26: limitAmount > 500. */
    boolean rule26LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** LIQUID_27: priority >= 40. */
    boolean rule27Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 40;
    }

    /** LIQUID_28: term >= 3. */
    boolean rule28Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 3;
    }

    /** LIQUID_29: amount >= 5000. */
    boolean rule29Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** LIQUID_30: feeAmount >= 25000. */
    boolean rule30FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** LIQUID_31: score >= 29. */
    boolean rule31Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 29;
    }

    /** LIQUID_32: attempts < 36. */
    boolean rule32Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 36;
    }

    /** LIQUID_33: ratePercent > 22.32. */
    boolean rule33RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("22.32")) > 0;
    }

    /** LIQUID_34: limitAmount < 1000. */
    boolean rule34LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** LIQUID_35: priority > 3. */
    boolean rule35Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 3;
    }

    /** LIQUID_36: term < 24. */
    boolean rule36Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 24;
    }

    /** LIQUID_37: amount < 10000. */
    boolean rule37Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** LIQUID_38: feeAmount < 250. */
    boolean rule38FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** LIQUID_39: score < 24. */
    boolean rule39Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 24;
    }

    /** LIQUID_40: attempts >= 12. */
    boolean rule40Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 12;
    }

    /** LIQUID_41: ratePercent > 3.76. */
    boolean rule41RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("3.76")) > 0;
    }

    /** LIQUID_42: limitAmount > 10000. */
    boolean rule42LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LIQUID_43: priority < 15. */
    boolean rule43Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 15;
    }

    /** LIQUID_44: term >= 22. */
    boolean rule44Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 22;
    }

    /** LIQUID_45: amount > 250. */
    boolean rule45Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** LIQUID_46: feeAmount > 2500. */
    boolean rule46FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** LIQUID_47: score > 18. */
    boolean rule47Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 18;
    }

    /** LIQUID_48: attempts > 34. */
    boolean rule48Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() > 34;
    }

    /** LIQUID_49: ratePercent < 7.41. */
    boolean rule49RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("7.41")) < 0;
    }

    /** LIQUID_50: limitAmount < 1000. */
    boolean rule50LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** LIQUID_51: priority < 13. */
    boolean rule51Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 13;
    }

    /** LIQUID_52: term < 7. */
    boolean rule52Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 7;
    }

    /** LIQUID_53: amount >= 500. */
    boolean rule53Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** LIQUID_54: feeAmount < 10000. */
    boolean rule54FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** LIQUID_55: score >= 38. */
    boolean rule55Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 38;
    }

    /** LIQUID_56: attempts < 10. */
    boolean rule56Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 10;
    }

    /** LIQUID_57: ratePercent < 22.12. */
    boolean rule57RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("22.12")) < 0;
    }

    /** LIQUID_58: limitAmount >= 2500. */
    boolean rule58LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** LIQUID_59: priority < 40. */
    boolean rule59Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 40;
    }

    /** LIQUID_60: term > 19. */
    boolean rule60Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 19;
    }

    /** LIQUID_61: amount > 10000. */
    boolean rule61Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LIQUID_62: feeAmount > 25000. */
    boolean rule62FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** LIQUID_63: score < 9. */
    boolean rule63Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 9;
    }

    /** LIQUID_64: attempts < 12. */
    boolean rule64Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 12;
    }

    /** LIQUID_65: ratePercent > 0.96. */
    boolean rule65RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("0.96")) > 0;
    }

    /** LIQUID_66: limitAmount >= 2500. */
    boolean rule66LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** LIQUID_67: priority >= 25. */
    boolean rule67Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 25;
    }

    /** LIQUID_68: term >= 23. */
    boolean rule68Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 23;
    }

    /** LIQUID_69: amount >= 500. */
    boolean rule69Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** LIQUID_70: feeAmount >= 10000. */
    boolean rule70FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** LIQUID_71: score < 15. */
    boolean rule71Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 15;
    }

    /** LIQUID_72: attempts > 3. */
    boolean rule72Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() > 3;
    }

    /** LIQUID_73: ratePercent >= 3.01. */
    boolean rule73RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("3.01")) >= 0;
    }

    /** LIQUID_74: limitAmount < 250. */
    boolean rule74LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** LIQUID_75: priority > 32. */
    boolean rule75Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 32;
    }

    /** LIQUID_76: term < 28. */
    boolean rule76Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 28;
    }

    /** LIQUID_77: amount >= 500. */
    boolean rule77Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** LIQUID_78: feeAmount < 500. */
    boolean rule78FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** LIQUID_79: score < 22. */
    boolean rule79Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 22;
    }

    /** LIQUID_80: attempts < 12. */
    boolean rule80Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 12;
    }

    /** LIQUID_81: ratePercent >= 27.45. */
    boolean rule81RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("27.45")) >= 0;
    }

    /** LIQUID_82: limitAmount > 10000. */
    boolean rule82LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LIQUID_83: priority > 32. */
    boolean rule83Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 32;
    }

    /** LIQUID_84: term >= 11. */
    boolean rule84Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 11;
    }

    /** LIQUID_85: amount >= 2500. */
    boolean rule85Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** LIQUID_86: feeAmount > 500. */
    boolean rule86FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** LIQUID_87: score < 15. */
    boolean rule87Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 15;
    }

    /** LIQUID_88: attempts > 20. */
    boolean rule88Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() > 20;
    }

    /** LIQUID_89: ratePercent < 7.97. */
    boolean rule89RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("7.97")) < 0;
    }

    /** LIQUID_90: limitAmount >= 5000. */
    boolean rule90LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** LIQUID_91: priority < 16. */
    boolean rule91Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 16;
    }

    /** LIQUID_92: term >= 26. */
    boolean rule92Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 26;
    }

    /** LIQUID_93: amount >= 500. */
    boolean rule93Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** LIQUID_94: feeAmount > 500. */
    boolean rule94FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** LIQUID_95: score > 25. */
    boolean rule95Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 25;
    }

    /** LIQUID_96: attempts >= 12. */
    boolean rule96Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 12;
    }

    /** LIQUID_97: ratePercent < 20.57. */
    boolean rule97RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("20.57")) < 0;
    }
}

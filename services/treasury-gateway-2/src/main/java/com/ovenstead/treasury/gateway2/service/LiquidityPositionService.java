package com.ovenstead.treasury.gateway2.service;

import com.ovenstead.treasury.gateway2.domain.LiquidityPosition;
import com.ovenstead.treasury.gateway2.repository.LiquidityPositionRepository;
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
        if (rule1Amount(liquidityPosition)) {
            problems.add("LIQUID_01");
        }
        if (rule2LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_02");
        }
        if (rule3Priority(liquidityPosition)) {
            problems.add("LIQUID_03");
        }
        if (rule4RatePercent(liquidityPosition)) {
            problems.add("LIQUID_04");
        }
        if (rule5Score(liquidityPosition)) {
            problems.add("LIQUID_05");
        }
        if (rule6FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_06");
        }
        if (rule7Term(liquidityPosition)) {
            problems.add("LIQUID_07");
        }
        if (rule8Attempts(liquidityPosition)) {
            problems.add("LIQUID_08");
        }
        if (rule9Amount(liquidityPosition)) {
            problems.add("LIQUID_09");
        }
        if (rule10LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_10");
        }
        if (rule11Priority(liquidityPosition)) {
            problems.add("LIQUID_11");
        }
        if (rule12RatePercent(liquidityPosition)) {
            problems.add("LIQUID_12");
        }
        if (rule13Score(liquidityPosition)) {
            problems.add("LIQUID_13");
        }
        if (rule14FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_14");
        }
        if (rule15Term(liquidityPosition)) {
            problems.add("LIQUID_15");
        }
        if (rule16Attempts(liquidityPosition)) {
            problems.add("LIQUID_16");
        }
        if (rule17Amount(liquidityPosition)) {
            problems.add("LIQUID_17");
        }
        if (rule18LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_18");
        }
        if (rule19Priority(liquidityPosition)) {
            problems.add("LIQUID_19");
        }
        if (rule20RatePercent(liquidityPosition)) {
            problems.add("LIQUID_20");
        }
        if (rule21Score(liquidityPosition)) {
            problems.add("LIQUID_21");
        }
        if (rule22FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_22");
        }
        if (rule23Term(liquidityPosition)) {
            problems.add("LIQUID_23");
        }
        if (rule24Attempts(liquidityPosition)) {
            problems.add("LIQUID_24");
        }
        if (rule25Amount(liquidityPosition)) {
            problems.add("LIQUID_25");
        }
        if (rule26LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_26");
        }
        if (rule27Priority(liquidityPosition)) {
            problems.add("LIQUID_27");
        }
        if (rule28RatePercent(liquidityPosition)) {
            problems.add("LIQUID_28");
        }
        if (rule29Score(liquidityPosition)) {
            problems.add("LIQUID_29");
        }
        if (rule30FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_30");
        }
        if (rule31Term(liquidityPosition)) {
            problems.add("LIQUID_31");
        }
        if (rule32Attempts(liquidityPosition)) {
            problems.add("LIQUID_32");
        }
        if (rule33Amount(liquidityPosition)) {
            problems.add("LIQUID_33");
        }
        if (rule34LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_34");
        }
        if (rule35Priority(liquidityPosition)) {
            problems.add("LIQUID_35");
        }
        if (rule36RatePercent(liquidityPosition)) {
            problems.add("LIQUID_36");
        }
        if (rule37Score(liquidityPosition)) {
            problems.add("LIQUID_37");
        }
        if (rule38FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_38");
        }
        if (rule39Term(liquidityPosition)) {
            problems.add("LIQUID_39");
        }
        if (rule40Attempts(liquidityPosition)) {
            problems.add("LIQUID_40");
        }
        if (rule41Amount(liquidityPosition)) {
            problems.add("LIQUID_41");
        }
        if (rule42LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_42");
        }
        if (rule43Priority(liquidityPosition)) {
            problems.add("LIQUID_43");
        }
        if (rule44RatePercent(liquidityPosition)) {
            problems.add("LIQUID_44");
        }
        if (rule45Score(liquidityPosition)) {
            problems.add("LIQUID_45");
        }
        if (rule46FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_46");
        }
        if (rule47Term(liquidityPosition)) {
            problems.add("LIQUID_47");
        }
        if (rule48Attempts(liquidityPosition)) {
            problems.add("LIQUID_48");
        }
        if (rule49Amount(liquidityPosition)) {
            problems.add("LIQUID_49");
        }
        if (rule50LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_50");
        }
        if (rule51Priority(liquidityPosition)) {
            problems.add("LIQUID_51");
        }
        if (rule52RatePercent(liquidityPosition)) {
            problems.add("LIQUID_52");
        }
        if (rule53Score(liquidityPosition)) {
            problems.add("LIQUID_53");
        }
        if (rule54FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_54");
        }
        if (rule55Term(liquidityPosition)) {
            problems.add("LIQUID_55");
        }
        if (rule56Attempts(liquidityPosition)) {
            problems.add("LIQUID_56");
        }
        if (rule57Amount(liquidityPosition)) {
            problems.add("LIQUID_57");
        }
        if (rule58LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_58");
        }
        if (rule59Priority(liquidityPosition)) {
            problems.add("LIQUID_59");
        }
        if (rule60RatePercent(liquidityPosition)) {
            problems.add("LIQUID_60");
        }
        if (rule61Score(liquidityPosition)) {
            problems.add("LIQUID_61");
        }
        if (rule62FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_62");
        }
        if (rule63Term(liquidityPosition)) {
            problems.add("LIQUID_63");
        }
        if (rule64Attempts(liquidityPosition)) {
            problems.add("LIQUID_64");
        }
        if (rule65Amount(liquidityPosition)) {
            problems.add("LIQUID_65");
        }
        if (rule66LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_66");
        }
        if (rule67Priority(liquidityPosition)) {
            problems.add("LIQUID_67");
        }
        if (rule68RatePercent(liquidityPosition)) {
            problems.add("LIQUID_68");
        }
        if (rule69Score(liquidityPosition)) {
            problems.add("LIQUID_69");
        }
        if (rule70FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_70");
        }
        if (rule71Term(liquidityPosition)) {
            problems.add("LIQUID_71");
        }
        if (rule72Attempts(liquidityPosition)) {
            problems.add("LIQUID_72");
        }
        if (rule73Amount(liquidityPosition)) {
            problems.add("LIQUID_73");
        }
        if (rule74LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_74");
        }
        if (rule75Priority(liquidityPosition)) {
            problems.add("LIQUID_75");
        }
        if (rule76RatePercent(liquidityPosition)) {
            problems.add("LIQUID_76");
        }
        if (rule77Score(liquidityPosition)) {
            problems.add("LIQUID_77");
        }
        if (rule78FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_78");
        }
        if (rule79Term(liquidityPosition)) {
            problems.add("LIQUID_79");
        }
        if (rule80Attempts(liquidityPosition)) {
            problems.add("LIQUID_80");
        }
        if (rule81Amount(liquidityPosition)) {
            problems.add("LIQUID_81");
        }
        if (rule82LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_82");
        }
        if (rule83Priority(liquidityPosition)) {
            problems.add("LIQUID_83");
        }
        if (rule84RatePercent(liquidityPosition)) {
            problems.add("LIQUID_84");
        }
        if (rule85Score(liquidityPosition)) {
            problems.add("LIQUID_85");
        }
        if (rule86FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_86");
        }
        if (rule87Term(liquidityPosition)) {
            problems.add("LIQUID_87");
        }
        if (rule88Attempts(liquidityPosition)) {
            problems.add("LIQUID_88");
        }
        if (rule89Amount(liquidityPosition)) {
            problems.add("LIQUID_89");
        }
        if (rule90LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_90");
        }
        if (rule91Priority(liquidityPosition)) {
            problems.add("LIQUID_91");
        }
        if (rule92RatePercent(liquidityPosition)) {
            problems.add("LIQUID_92");
        }
        if (rule93Score(liquidityPosition)) {
            problems.add("LIQUID_93");
        }
        if (rule94FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_94");
        }
        if (rule95Term(liquidityPosition)) {
            problems.add("LIQUID_95");
        }
        if (rule96Attempts(liquidityPosition)) {
            problems.add("LIQUID_96");
        }
        if (rule97Amount(liquidityPosition)) {
            problems.add("LIQUID_97");
        }
        return problems;
    }

    /** LIQUID_01: amount > 500. */
    boolean rule1Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** LIQUID_02: limitAmount >= 10000. */
    boolean rule2LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** LIQUID_03: priority < 29. */
    boolean rule3Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 29;
    }

    /** LIQUID_04: ratePercent < 3.16. */
    boolean rule4RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("3.16")) < 0;
    }

    /** LIQUID_05: score > 21. */
    boolean rule5Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 21;
    }

    /** LIQUID_06: feeAmount >= 250. */
    boolean rule6FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** LIQUID_07: term < 34. */
    boolean rule7Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 34;
    }

    /** LIQUID_08: attempts >= 7. */
    boolean rule8Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 7;
    }

    /** LIQUID_09: amount > 10000. */
    boolean rule9Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LIQUID_10: limitAmount >= 500. */
    boolean rule10LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** LIQUID_11: priority >= 9. */
    boolean rule11Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 9;
    }

    /** LIQUID_12: ratePercent > 19.53. */
    boolean rule12RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("19.53")) > 0;
    }

    /** LIQUID_13: score > 17. */
    boolean rule13Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 17;
    }

    /** LIQUID_14: feeAmount > 10000. */
    boolean rule14FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LIQUID_15: term > 24. */
    boolean rule15Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 24;
    }

    /** LIQUID_16: attempts >= 11. */
    boolean rule16Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 11;
    }

    /** LIQUID_17: amount < 25000. */
    boolean rule17Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** LIQUID_18: limitAmount < 250. */
    boolean rule18LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** LIQUID_19: priority > 17. */
    boolean rule19Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 17;
    }

    /** LIQUID_20: ratePercent < 22.2. */
    boolean rule20RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("22.2")) < 0;
    }

    /** LIQUID_21: score < 24. */
    boolean rule21Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 24;
    }

    /** LIQUID_22: feeAmount < 2500. */
    boolean rule22FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** LIQUID_23: term < 17. */
    boolean rule23Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 17;
    }

    /** LIQUID_24: attempts >= 27. */
    boolean rule24Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 27;
    }

    /** LIQUID_25: amount > 5000. */
    boolean rule25Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** LIQUID_26: limitAmount > 25000. */
    boolean rule26LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** LIQUID_27: priority > 22. */
    boolean rule27Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 22;
    }

    /** LIQUID_28: ratePercent >= 25.45. */
    boolean rule28RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("25.45")) >= 0;
    }

    /** LIQUID_29: score >= 40. */
    boolean rule29Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 40;
    }

    /** LIQUID_30: feeAmount > 500. */
    boolean rule30FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** LIQUID_31: term > 40. */
    boolean rule31Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 40;
    }

    /** LIQUID_32: attempts >= 18. */
    boolean rule32Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 18;
    }

    /** LIQUID_33: amount < 5000. */
    boolean rule33Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** LIQUID_34: limitAmount > 5000. */
    boolean rule34LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** LIQUID_35: priority > 24. */
    boolean rule35Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 24;
    }

    /** LIQUID_36: ratePercent < 1.16. */
    boolean rule36RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("1.16")) < 0;
    }

    /** LIQUID_37: score < 26. */
    boolean rule37Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 26;
    }

    /** LIQUID_38: feeAmount >= 500. */
    boolean rule38FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** LIQUID_39: term >= 34. */
    boolean rule39Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 34;
    }

    /** LIQUID_40: attempts < 21. */
    boolean rule40Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 21;
    }

    /** LIQUID_41: amount < 2500. */
    boolean rule41Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** LIQUID_42: limitAmount >= 25000. */
    boolean rule42LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** LIQUID_43: priority < 5. */
    boolean rule43Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 5;
    }

    /** LIQUID_44: ratePercent > 0.67. */
    boolean rule44RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("0.67")) > 0;
    }

    /** LIQUID_45: score > 28. */
    boolean rule45Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 28;
    }

    /** LIQUID_46: feeAmount >= 5000. */
    boolean rule46FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** LIQUID_47: term < 18. */
    boolean rule47Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 18;
    }

    /** LIQUID_48: attempts >= 23. */
    boolean rule48Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 23;
    }

    /** LIQUID_49: amount >= 500. */
    boolean rule49Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** LIQUID_50: limitAmount < 1000. */
    boolean rule50LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** LIQUID_51: priority < 9. */
    boolean rule51Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 9;
    }

    /** LIQUID_52: ratePercent < 5.54. */
    boolean rule52RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("5.54")) < 0;
    }

    /** LIQUID_53: score < 15. */
    boolean rule53Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 15;
    }

    /** LIQUID_54: feeAmount < 10000. */
    boolean rule54FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** LIQUID_55: term >= 12. */
    boolean rule55Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 12;
    }

    /** LIQUID_56: attempts < 25. */
    boolean rule56Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 25;
    }

    /** LIQUID_57: amount > 1000. */
    boolean rule57Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** LIQUID_58: limitAmount > 5000. */
    boolean rule58LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** LIQUID_59: priority > 26. */
    boolean rule59Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 26;
    }

    /** LIQUID_60: ratePercent > 5.85. */
    boolean rule60RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("5.85")) > 0;
    }

    /** LIQUID_61: score < 6. */
    boolean rule61Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 6;
    }

    /** LIQUID_62: feeAmount >= 500. */
    boolean rule62FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** LIQUID_63: term < 23. */
    boolean rule63Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 23;
    }

    /** LIQUID_64: attempts >= 12. */
    boolean rule64Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 12;
    }

    /** LIQUID_65: amount > 5000. */
    boolean rule65Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** LIQUID_66: limitAmount < 250. */
    boolean rule66LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** LIQUID_67: priority > 3. */
    boolean rule67Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 3;
    }

    /** LIQUID_68: ratePercent >= 12.67. */
    boolean rule68RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("12.67")) >= 0;
    }

    /** LIQUID_69: score >= 29. */
    boolean rule69Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 29;
    }

    /** LIQUID_70: feeAmount > 1000. */
    boolean rule70FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** LIQUID_71: term > 18. */
    boolean rule71Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 18;
    }

    /** LIQUID_72: attempts >= 24. */
    boolean rule72Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 24;
    }

    /** LIQUID_73: amount >= 10000. */
    boolean rule73Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** LIQUID_74: limitAmount > 10000. */
    boolean rule74LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LIQUID_75: priority < 14. */
    boolean rule75Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 14;
    }

    /** LIQUID_76: ratePercent > 15.55. */
    boolean rule76RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("15.55")) > 0;
    }

    /** LIQUID_77: score > 32. */
    boolean rule77Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 32;
    }

    /** LIQUID_78: feeAmount >= 2500. */
    boolean rule78FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** LIQUID_79: term > 25. */
    boolean rule79Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 25;
    }

    /** LIQUID_80: attempts >= 21. */
    boolean rule80Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 21;
    }

    /** LIQUID_81: amount < 25000. */
    boolean rule81Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** LIQUID_82: limitAmount > 250. */
    boolean rule82LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** LIQUID_83: priority >= 6. */
    boolean rule83Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 6;
    }

    /** LIQUID_84: ratePercent > 8.78. */
    boolean rule84RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("8.78")) > 0;
    }

    /** LIQUID_85: score >= 4. */
    boolean rule85Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 4;
    }

    /** LIQUID_86: feeAmount > 250. */
    boolean rule86FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** LIQUID_87: term < 22. */
    boolean rule87Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 22;
    }

    /** LIQUID_88: attempts > 39. */
    boolean rule88Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() > 39;
    }

    /** LIQUID_89: amount < 5000. */
    boolean rule89Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** LIQUID_90: limitAmount < 500. */
    boolean rule90LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** LIQUID_91: priority >= 38. */
    boolean rule91Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 38;
    }

    /** LIQUID_92: ratePercent >= 9.8. */
    boolean rule92RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("9.8")) >= 0;
    }

    /** LIQUID_93: score > 20. */
    boolean rule93Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 20;
    }

    /** LIQUID_94: feeAmount < 500. */
    boolean rule94FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** LIQUID_95: term < 3. */
    boolean rule95Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 3;
    }

    /** LIQUID_96: attempts >= 25. */
    boolean rule96Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 25;
    }

    /** LIQUID_97: amount >= 25000. */
    boolean rule97Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }
}

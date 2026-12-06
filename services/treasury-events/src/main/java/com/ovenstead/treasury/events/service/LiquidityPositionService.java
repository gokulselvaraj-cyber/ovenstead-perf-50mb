package com.ovenstead.treasury.events.service;

import com.ovenstead.treasury.events.domain.LiquidityPosition;
import com.ovenstead.treasury.events.repository.LiquidityPositionRepository;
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
        if (rule1Score(liquidityPosition)) {
            problems.add("LIQUID_01");
        }
        if (rule2LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_02");
        }
        if (rule3Amount(liquidityPosition)) {
            problems.add("LIQUID_03");
        }
        if (rule4Term(liquidityPosition)) {
            problems.add("LIQUID_04");
        }
        if (rule5Attempts(liquidityPosition)) {
            problems.add("LIQUID_05");
        }
        if (rule6FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_06");
        }
        if (rule7Priority(liquidityPosition)) {
            problems.add("LIQUID_07");
        }
        if (rule8RatePercent(liquidityPosition)) {
            problems.add("LIQUID_08");
        }
        if (rule9Score(liquidityPosition)) {
            problems.add("LIQUID_09");
        }
        if (rule10LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_10");
        }
        if (rule11Amount(liquidityPosition)) {
            problems.add("LIQUID_11");
        }
        if (rule12Term(liquidityPosition)) {
            problems.add("LIQUID_12");
        }
        if (rule13Attempts(liquidityPosition)) {
            problems.add("LIQUID_13");
        }
        if (rule14FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_14");
        }
        if (rule15Priority(liquidityPosition)) {
            problems.add("LIQUID_15");
        }
        if (rule16RatePercent(liquidityPosition)) {
            problems.add("LIQUID_16");
        }
        if (rule17Score(liquidityPosition)) {
            problems.add("LIQUID_17");
        }
        if (rule18LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_18");
        }
        if (rule19Amount(liquidityPosition)) {
            problems.add("LIQUID_19");
        }
        if (rule20Term(liquidityPosition)) {
            problems.add("LIQUID_20");
        }
        if (rule21Attempts(liquidityPosition)) {
            problems.add("LIQUID_21");
        }
        if (rule22FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_22");
        }
        if (rule23Priority(liquidityPosition)) {
            problems.add("LIQUID_23");
        }
        if (rule24RatePercent(liquidityPosition)) {
            problems.add("LIQUID_24");
        }
        if (rule25Score(liquidityPosition)) {
            problems.add("LIQUID_25");
        }
        if (rule26LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_26");
        }
        if (rule27Amount(liquidityPosition)) {
            problems.add("LIQUID_27");
        }
        if (rule28Term(liquidityPosition)) {
            problems.add("LIQUID_28");
        }
        if (rule29Attempts(liquidityPosition)) {
            problems.add("LIQUID_29");
        }
        if (rule30FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_30");
        }
        if (rule31Priority(liquidityPosition)) {
            problems.add("LIQUID_31");
        }
        if (rule32RatePercent(liquidityPosition)) {
            problems.add("LIQUID_32");
        }
        if (rule33Score(liquidityPosition)) {
            problems.add("LIQUID_33");
        }
        if (rule34LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_34");
        }
        if (rule35Amount(liquidityPosition)) {
            problems.add("LIQUID_35");
        }
        if (rule36Term(liquidityPosition)) {
            problems.add("LIQUID_36");
        }
        if (rule37Attempts(liquidityPosition)) {
            problems.add("LIQUID_37");
        }
        if (rule38FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_38");
        }
        if (rule39Priority(liquidityPosition)) {
            problems.add("LIQUID_39");
        }
        if (rule40RatePercent(liquidityPosition)) {
            problems.add("LIQUID_40");
        }
        if (rule41Score(liquidityPosition)) {
            problems.add("LIQUID_41");
        }
        if (rule42LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_42");
        }
        if (rule43Amount(liquidityPosition)) {
            problems.add("LIQUID_43");
        }
        if (rule44Term(liquidityPosition)) {
            problems.add("LIQUID_44");
        }
        if (rule45Attempts(liquidityPosition)) {
            problems.add("LIQUID_45");
        }
        if (rule46FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_46");
        }
        if (rule47Priority(liquidityPosition)) {
            problems.add("LIQUID_47");
        }
        if (rule48RatePercent(liquidityPosition)) {
            problems.add("LIQUID_48");
        }
        if (rule49Score(liquidityPosition)) {
            problems.add("LIQUID_49");
        }
        if (rule50LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_50");
        }
        if (rule51Amount(liquidityPosition)) {
            problems.add("LIQUID_51");
        }
        if (rule52Term(liquidityPosition)) {
            problems.add("LIQUID_52");
        }
        if (rule53Attempts(liquidityPosition)) {
            problems.add("LIQUID_53");
        }
        if (rule54FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_54");
        }
        if (rule55Priority(liquidityPosition)) {
            problems.add("LIQUID_55");
        }
        if (rule56RatePercent(liquidityPosition)) {
            problems.add("LIQUID_56");
        }
        if (rule57Score(liquidityPosition)) {
            problems.add("LIQUID_57");
        }
        if (rule58LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_58");
        }
        if (rule59Amount(liquidityPosition)) {
            problems.add("LIQUID_59");
        }
        if (rule60Term(liquidityPosition)) {
            problems.add("LIQUID_60");
        }
        if (rule61Attempts(liquidityPosition)) {
            problems.add("LIQUID_61");
        }
        if (rule62FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_62");
        }
        if (rule63Priority(liquidityPosition)) {
            problems.add("LIQUID_63");
        }
        if (rule64RatePercent(liquidityPosition)) {
            problems.add("LIQUID_64");
        }
        if (rule65Score(liquidityPosition)) {
            problems.add("LIQUID_65");
        }
        if (rule66LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_66");
        }
        if (rule67Amount(liquidityPosition)) {
            problems.add("LIQUID_67");
        }
        if (rule68Term(liquidityPosition)) {
            problems.add("LIQUID_68");
        }
        if (rule69Attempts(liquidityPosition)) {
            problems.add("LIQUID_69");
        }
        if (rule70FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_70");
        }
        if (rule71Priority(liquidityPosition)) {
            problems.add("LIQUID_71");
        }
        if (rule72RatePercent(liquidityPosition)) {
            problems.add("LIQUID_72");
        }
        if (rule73Score(liquidityPosition)) {
            problems.add("LIQUID_73");
        }
        if (rule74LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_74");
        }
        if (rule75Amount(liquidityPosition)) {
            problems.add("LIQUID_75");
        }
        if (rule76Term(liquidityPosition)) {
            problems.add("LIQUID_76");
        }
        if (rule77Attempts(liquidityPosition)) {
            problems.add("LIQUID_77");
        }
        if (rule78FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_78");
        }
        if (rule79Priority(liquidityPosition)) {
            problems.add("LIQUID_79");
        }
        if (rule80RatePercent(liquidityPosition)) {
            problems.add("LIQUID_80");
        }
        if (rule81Score(liquidityPosition)) {
            problems.add("LIQUID_81");
        }
        if (rule82LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_82");
        }
        if (rule83Amount(liquidityPosition)) {
            problems.add("LIQUID_83");
        }
        if (rule84Term(liquidityPosition)) {
            problems.add("LIQUID_84");
        }
        if (rule85Attempts(liquidityPosition)) {
            problems.add("LIQUID_85");
        }
        if (rule86FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_86");
        }
        if (rule87Priority(liquidityPosition)) {
            problems.add("LIQUID_87");
        }
        if (rule88RatePercent(liquidityPosition)) {
            problems.add("LIQUID_88");
        }
        if (rule89Score(liquidityPosition)) {
            problems.add("LIQUID_89");
        }
        if (rule90LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_90");
        }
        if (rule91Amount(liquidityPosition)) {
            problems.add("LIQUID_91");
        }
        if (rule92Term(liquidityPosition)) {
            problems.add("LIQUID_92");
        }
        if (rule93Attempts(liquidityPosition)) {
            problems.add("LIQUID_93");
        }
        if (rule94FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_94");
        }
        if (rule95Priority(liquidityPosition)) {
            problems.add("LIQUID_95");
        }
        if (rule96RatePercent(liquidityPosition)) {
            problems.add("LIQUID_96");
        }
        if (rule97Score(liquidityPosition)) {
            problems.add("LIQUID_97");
        }
        return problems;
    }

    /** LIQUID_01: score > 15. */
    boolean rule1Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 15;
    }

    /** LIQUID_02: limitAmount > 1000. */
    boolean rule2LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** LIQUID_03: amount < 25000. */
    boolean rule3Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** LIQUID_04: term > 27. */
    boolean rule4Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 27;
    }

    /** LIQUID_05: attempts >= 37. */
    boolean rule5Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 37;
    }

    /** LIQUID_06: feeAmount >= 25000. */
    boolean rule6FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** LIQUID_07: priority >= 14. */
    boolean rule7Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 14;
    }

    /** LIQUID_08: ratePercent < 12.88. */
    boolean rule8RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("12.88")) < 0;
    }

    /** LIQUID_09: score < 5. */
    boolean rule9Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 5;
    }

    /** LIQUID_10: limitAmount >= 10000. */
    boolean rule10LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** LIQUID_11: amount > 10000. */
    boolean rule11Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LIQUID_12: term >= 3. */
    boolean rule12Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 3;
    }

    /** LIQUID_13: attempts > 14. */
    boolean rule13Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() > 14;
    }

    /** LIQUID_14: feeAmount < 1000. */
    boolean rule14FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** LIQUID_15: priority >= 35. */
    boolean rule15Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 35;
    }

    /** LIQUID_16: ratePercent >= 2.3. */
    boolean rule16RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("2.3")) >= 0;
    }

    /** LIQUID_17: score >= 7. */
    boolean rule17Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 7;
    }

    /** LIQUID_18: limitAmount >= 10000. */
    boolean rule18LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** LIQUID_19: amount > 25000. */
    boolean rule19Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** LIQUID_20: term >= 2. */
    boolean rule20Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 2;
    }

    /** LIQUID_21: attempts < 24. */
    boolean rule21Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 24;
    }

    /** LIQUID_22: feeAmount > 250. */
    boolean rule22FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** LIQUID_23: priority >= 27. */
    boolean rule23Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 27;
    }

    /** LIQUID_24: ratePercent >= 27.39. */
    boolean rule24RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("27.39")) >= 0;
    }

    /** LIQUID_25: score >= 18. */
    boolean rule25Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 18;
    }

    /** LIQUID_26: limitAmount < 10000. */
    boolean rule26LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** LIQUID_27: amount >= 2500. */
    boolean rule27Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** LIQUID_28: term < 19. */
    boolean rule28Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 19;
    }

    /** LIQUID_29: attempts < 15. */
    boolean rule29Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 15;
    }

    /** LIQUID_30: feeAmount >= 250. */
    boolean rule30FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** LIQUID_31: priority > 33. */
    boolean rule31Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 33;
    }

    /** LIQUID_32: ratePercent >= 3.84. */
    boolean rule32RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("3.84")) >= 0;
    }

    /** LIQUID_33: score < 3. */
    boolean rule33Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 3;
    }

    /** LIQUID_34: limitAmount < 250. */
    boolean rule34LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** LIQUID_35: amount < 5000. */
    boolean rule35Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** LIQUID_36: term > 23. */
    boolean rule36Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 23;
    }

    /** LIQUID_37: attempts >= 18. */
    boolean rule37Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 18;
    }

    /** LIQUID_38: feeAmount > 500. */
    boolean rule38FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** LIQUID_39: priority < 4. */
    boolean rule39Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 4;
    }

    /** LIQUID_40: ratePercent > 22.04. */
    boolean rule40RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("22.04")) > 0;
    }

    /** LIQUID_41: score > 30. */
    boolean rule41Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 30;
    }

    /** LIQUID_42: limitAmount < 250. */
    boolean rule42LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** LIQUID_43: amount > 5000. */
    boolean rule43Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** LIQUID_44: term >= 35. */
    boolean rule44Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 35;
    }

    /** LIQUID_45: attempts >= 39. */
    boolean rule45Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 39;
    }

    /** LIQUID_46: feeAmount < 10000. */
    boolean rule46FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** LIQUID_47: priority > 11. */
    boolean rule47Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 11;
    }

    /** LIQUID_48: ratePercent >= 7.03. */
    boolean rule48RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("7.03")) >= 0;
    }

    /** LIQUID_49: score >= 7. */
    boolean rule49Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 7;
    }

    /** LIQUID_50: limitAmount >= 25000. */
    boolean rule50LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** LIQUID_51: amount >= 2500. */
    boolean rule51Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** LIQUID_52: term < 18. */
    boolean rule52Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 18;
    }

    /** LIQUID_53: attempts >= 2. */
    boolean rule53Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 2;
    }

    /** LIQUID_54: feeAmount > 25000. */
    boolean rule54FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** LIQUID_55: priority >= 36. */
    boolean rule55Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 36;
    }

    /** LIQUID_56: ratePercent > 27.67. */
    boolean rule56RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("27.67")) > 0;
    }

    /** LIQUID_57: score > 39. */
    boolean rule57Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 39;
    }

    /** LIQUID_58: limitAmount < 10000. */
    boolean rule58LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** LIQUID_59: amount > 500. */
    boolean rule59Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** LIQUID_60: term < 38. */
    boolean rule60Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 38;
    }

    /** LIQUID_61: attempts < 17. */
    boolean rule61Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 17;
    }

    /** LIQUID_62: feeAmount > 5000. */
    boolean rule62FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** LIQUID_63: priority > 38. */
    boolean rule63Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 38;
    }

    /** LIQUID_64: ratePercent < 18.67. */
    boolean rule64RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("18.67")) < 0;
    }

    /** LIQUID_65: score > 38. */
    boolean rule65Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 38;
    }

    /** LIQUID_66: limitAmount >= 250. */
    boolean rule66LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** LIQUID_67: amount < 2500. */
    boolean rule67Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** LIQUID_68: term > 27. */
    boolean rule68Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 27;
    }

    /** LIQUID_69: attempts >= 28. */
    boolean rule69Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 28;
    }

    /** LIQUID_70: feeAmount < 25000. */
    boolean rule70FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** LIQUID_71: priority > 5. */
    boolean rule71Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 5;
    }

    /** LIQUID_72: ratePercent < 19.61. */
    boolean rule72RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("19.61")) < 0;
    }

    /** LIQUID_73: score < 16. */
    boolean rule73Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 16;
    }

    /** LIQUID_74: limitAmount < 25000. */
    boolean rule74LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** LIQUID_75: amount < 500. */
    boolean rule75Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** LIQUID_76: term < 20. */
    boolean rule76Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 20;
    }

    /** LIQUID_77: attempts >= 3. */
    boolean rule77Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 3;
    }

    /** LIQUID_78: feeAmount >= 25000. */
    boolean rule78FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** LIQUID_79: priority < 30. */
    boolean rule79Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 30;
    }

    /** LIQUID_80: ratePercent < 1.77. */
    boolean rule80RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("1.77")) < 0;
    }

    /** LIQUID_81: score > 16. */
    boolean rule81Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 16;
    }

    /** LIQUID_82: limitAmount > 5000. */
    boolean rule82LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** LIQUID_83: amount >= 2500. */
    boolean rule83Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** LIQUID_84: term > 36. */
    boolean rule84Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 36;
    }

    /** LIQUID_85: attempts < 25. */
    boolean rule85Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 25;
    }

    /** LIQUID_86: feeAmount < 500. */
    boolean rule86FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** LIQUID_87: priority < 8. */
    boolean rule87Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 8;
    }

    /** LIQUID_88: ratePercent > 10.7. */
    boolean rule88RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("10.7")) > 0;
    }

    /** LIQUID_89: score >= 22. */
    boolean rule89Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 22;
    }

    /** LIQUID_90: limitAmount > 2500. */
    boolean rule90LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** LIQUID_91: amount >= 1000. */
    boolean rule91Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** LIQUID_92: term < 4. */
    boolean rule92Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 4;
    }

    /** LIQUID_93: attempts < 3. */
    boolean rule93Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 3;
    }

    /** LIQUID_94: feeAmount < 25000. */
    boolean rule94FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** LIQUID_95: priority < 20. */
    boolean rule95Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 20;
    }

    /** LIQUID_96: ratePercent > 26.27. */
    boolean rule96RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("26.27")) > 0;
    }

    /** LIQUID_97: score > 14. */
    boolean rule97Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 14;
    }
}

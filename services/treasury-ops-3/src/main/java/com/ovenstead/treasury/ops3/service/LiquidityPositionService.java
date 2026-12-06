package com.ovenstead.treasury.ops3.service;

import com.ovenstead.treasury.ops3.domain.LiquidityPosition;
import com.ovenstead.treasury.ops3.repository.LiquidityPositionRepository;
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
        if (rule2Priority(liquidityPosition)) {
            problems.add("LIQUID_02");
        }
        if (rule3FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_03");
        }
        if (rule4RatePercent(liquidityPosition)) {
            problems.add("LIQUID_04");
        }
        if (rule5Attempts(liquidityPosition)) {
            problems.add("LIQUID_05");
        }
        if (rule6Term(liquidityPosition)) {
            problems.add("LIQUID_06");
        }
        if (rule7Amount(liquidityPosition)) {
            problems.add("LIQUID_07");
        }
        if (rule8Score(liquidityPosition)) {
            problems.add("LIQUID_08");
        }
        if (rule9LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_09");
        }
        if (rule10Priority(liquidityPosition)) {
            problems.add("LIQUID_10");
        }
        if (rule11FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_11");
        }
        if (rule12RatePercent(liquidityPosition)) {
            problems.add("LIQUID_12");
        }
        if (rule13Attempts(liquidityPosition)) {
            problems.add("LIQUID_13");
        }
        if (rule14Term(liquidityPosition)) {
            problems.add("LIQUID_14");
        }
        if (rule15Amount(liquidityPosition)) {
            problems.add("LIQUID_15");
        }
        if (rule16Score(liquidityPosition)) {
            problems.add("LIQUID_16");
        }
        if (rule17LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_17");
        }
        if (rule18Priority(liquidityPosition)) {
            problems.add("LIQUID_18");
        }
        if (rule19FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_19");
        }
        if (rule20RatePercent(liquidityPosition)) {
            problems.add("LIQUID_20");
        }
        if (rule21Attempts(liquidityPosition)) {
            problems.add("LIQUID_21");
        }
        if (rule22Term(liquidityPosition)) {
            problems.add("LIQUID_22");
        }
        if (rule23Amount(liquidityPosition)) {
            problems.add("LIQUID_23");
        }
        if (rule24Score(liquidityPosition)) {
            problems.add("LIQUID_24");
        }
        if (rule25LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_25");
        }
        if (rule26Priority(liquidityPosition)) {
            problems.add("LIQUID_26");
        }
        if (rule27FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_27");
        }
        if (rule28RatePercent(liquidityPosition)) {
            problems.add("LIQUID_28");
        }
        if (rule29Attempts(liquidityPosition)) {
            problems.add("LIQUID_29");
        }
        if (rule30Term(liquidityPosition)) {
            problems.add("LIQUID_30");
        }
        if (rule31Amount(liquidityPosition)) {
            problems.add("LIQUID_31");
        }
        if (rule32Score(liquidityPosition)) {
            problems.add("LIQUID_32");
        }
        if (rule33LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_33");
        }
        if (rule34Priority(liquidityPosition)) {
            problems.add("LIQUID_34");
        }
        if (rule35FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_35");
        }
        if (rule36RatePercent(liquidityPosition)) {
            problems.add("LIQUID_36");
        }
        if (rule37Attempts(liquidityPosition)) {
            problems.add("LIQUID_37");
        }
        if (rule38Term(liquidityPosition)) {
            problems.add("LIQUID_38");
        }
        if (rule39Amount(liquidityPosition)) {
            problems.add("LIQUID_39");
        }
        if (rule40Score(liquidityPosition)) {
            problems.add("LIQUID_40");
        }
        if (rule41LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_41");
        }
        if (rule42Priority(liquidityPosition)) {
            problems.add("LIQUID_42");
        }
        if (rule43FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_43");
        }
        if (rule44RatePercent(liquidityPosition)) {
            problems.add("LIQUID_44");
        }
        if (rule45Attempts(liquidityPosition)) {
            problems.add("LIQUID_45");
        }
        if (rule46Term(liquidityPosition)) {
            problems.add("LIQUID_46");
        }
        if (rule47Amount(liquidityPosition)) {
            problems.add("LIQUID_47");
        }
        if (rule48Score(liquidityPosition)) {
            problems.add("LIQUID_48");
        }
        if (rule49LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_49");
        }
        if (rule50Priority(liquidityPosition)) {
            problems.add("LIQUID_50");
        }
        if (rule51FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_51");
        }
        if (rule52RatePercent(liquidityPosition)) {
            problems.add("LIQUID_52");
        }
        if (rule53Attempts(liquidityPosition)) {
            problems.add("LIQUID_53");
        }
        if (rule54Term(liquidityPosition)) {
            problems.add("LIQUID_54");
        }
        if (rule55Amount(liquidityPosition)) {
            problems.add("LIQUID_55");
        }
        if (rule56Score(liquidityPosition)) {
            problems.add("LIQUID_56");
        }
        if (rule57LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_57");
        }
        if (rule58Priority(liquidityPosition)) {
            problems.add("LIQUID_58");
        }
        if (rule59FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_59");
        }
        if (rule60RatePercent(liquidityPosition)) {
            problems.add("LIQUID_60");
        }
        if (rule61Attempts(liquidityPosition)) {
            problems.add("LIQUID_61");
        }
        if (rule62Term(liquidityPosition)) {
            problems.add("LIQUID_62");
        }
        if (rule63Amount(liquidityPosition)) {
            problems.add("LIQUID_63");
        }
        if (rule64Score(liquidityPosition)) {
            problems.add("LIQUID_64");
        }
        if (rule65LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_65");
        }
        if (rule66Priority(liquidityPosition)) {
            problems.add("LIQUID_66");
        }
        if (rule67FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_67");
        }
        if (rule68RatePercent(liquidityPosition)) {
            problems.add("LIQUID_68");
        }
        if (rule69Attempts(liquidityPosition)) {
            problems.add("LIQUID_69");
        }
        if (rule70Term(liquidityPosition)) {
            problems.add("LIQUID_70");
        }
        if (rule71Amount(liquidityPosition)) {
            problems.add("LIQUID_71");
        }
        if (rule72Score(liquidityPosition)) {
            problems.add("LIQUID_72");
        }
        if (rule73LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_73");
        }
        if (rule74Priority(liquidityPosition)) {
            problems.add("LIQUID_74");
        }
        if (rule75FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_75");
        }
        if (rule76RatePercent(liquidityPosition)) {
            problems.add("LIQUID_76");
        }
        if (rule77Attempts(liquidityPosition)) {
            problems.add("LIQUID_77");
        }
        if (rule78Term(liquidityPosition)) {
            problems.add("LIQUID_78");
        }
        if (rule79Amount(liquidityPosition)) {
            problems.add("LIQUID_79");
        }
        if (rule80Score(liquidityPosition)) {
            problems.add("LIQUID_80");
        }
        if (rule81LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_81");
        }
        if (rule82Priority(liquidityPosition)) {
            problems.add("LIQUID_82");
        }
        if (rule83FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_83");
        }
        if (rule84RatePercent(liquidityPosition)) {
            problems.add("LIQUID_84");
        }
        if (rule85Attempts(liquidityPosition)) {
            problems.add("LIQUID_85");
        }
        if (rule86Term(liquidityPosition)) {
            problems.add("LIQUID_86");
        }
        if (rule87Amount(liquidityPosition)) {
            problems.add("LIQUID_87");
        }
        if (rule88Score(liquidityPosition)) {
            problems.add("LIQUID_88");
        }
        if (rule89LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_89");
        }
        if (rule90Priority(liquidityPosition)) {
            problems.add("LIQUID_90");
        }
        if (rule91FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_91");
        }
        if (rule92RatePercent(liquidityPosition)) {
            problems.add("LIQUID_92");
        }
        if (rule93Attempts(liquidityPosition)) {
            problems.add("LIQUID_93");
        }
        if (rule94Term(liquidityPosition)) {
            problems.add("LIQUID_94");
        }
        if (rule95Amount(liquidityPosition)) {
            problems.add("LIQUID_95");
        }
        if (rule96Score(liquidityPosition)) {
            problems.add("LIQUID_96");
        }
        if (rule97LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_97");
        }
        return problems;
    }

    /** LIQUID_01: limitAmount > 25000. */
    boolean rule1LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** LIQUID_02: priority > 34. */
    boolean rule2Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 34;
    }

    /** LIQUID_03: feeAmount >= 250. */
    boolean rule3FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** LIQUID_04: ratePercent < 19.7. */
    boolean rule4RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("19.7")) < 0;
    }

    /** LIQUID_05: attempts < 21. */
    boolean rule5Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 21;
    }

    /** LIQUID_06: term < 37. */
    boolean rule6Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 37;
    }

    /** LIQUID_07: amount >= 250. */
    boolean rule7Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** LIQUID_08: score > 26. */
    boolean rule8Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 26;
    }

    /** LIQUID_09: limitAmount > 1000. */
    boolean rule9LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** LIQUID_10: priority < 34. */
    boolean rule10Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 34;
    }

    /** LIQUID_11: feeAmount < 5000. */
    boolean rule11FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** LIQUID_12: ratePercent < 9.92. */
    boolean rule12RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("9.92")) < 0;
    }

    /** LIQUID_13: attempts > 16. */
    boolean rule13Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() > 16;
    }

    /** LIQUID_14: term > 36. */
    boolean rule14Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 36;
    }

    /** LIQUID_15: amount > 10000. */
    boolean rule15Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LIQUID_16: score > 22. */
    boolean rule16Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 22;
    }

    /** LIQUID_17: limitAmount < 250. */
    boolean rule17LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** LIQUID_18: priority >= 27. */
    boolean rule18Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 27;
    }

    /** LIQUID_19: feeAmount < 500. */
    boolean rule19FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** LIQUID_20: ratePercent >= 21.5. */
    boolean rule20RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("21.5")) >= 0;
    }

    /** LIQUID_21: attempts > 17. */
    boolean rule21Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() > 17;
    }

    /** LIQUID_22: term > 22. */
    boolean rule22Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 22;
    }

    /** LIQUID_23: amount < 2500. */
    boolean rule23Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** LIQUID_24: score >= 14. */
    boolean rule24Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 14;
    }

    /** LIQUID_25: limitAmount >= 250. */
    boolean rule25LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** LIQUID_26: priority < 33. */
    boolean rule26Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 33;
    }

    /** LIQUID_27: feeAmount < 25000. */
    boolean rule27FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** LIQUID_28: ratePercent < 16.79. */
    boolean rule28RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("16.79")) < 0;
    }

    /** LIQUID_29: attempts > 11. */
    boolean rule29Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() > 11;
    }

    /** LIQUID_30: term < 20. */
    boolean rule30Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 20;
    }

    /** LIQUID_31: amount >= 25000. */
    boolean rule31Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** LIQUID_32: score < 35. */
    boolean rule32Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 35;
    }

    /** LIQUID_33: limitAmount >= 10000. */
    boolean rule33LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** LIQUID_34: priority >= 35. */
    boolean rule34Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 35;
    }

    /** LIQUID_35: feeAmount < 2500. */
    boolean rule35FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** LIQUID_36: ratePercent < 4.69. */
    boolean rule36RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("4.69")) < 0;
    }

    /** LIQUID_37: attempts >= 20. */
    boolean rule37Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 20;
    }

    /** LIQUID_38: term < 14. */
    boolean rule38Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 14;
    }

    /** LIQUID_39: amount < 250. */
    boolean rule39Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** LIQUID_40: score < 24. */
    boolean rule40Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 24;
    }

    /** LIQUID_41: limitAmount > 500. */
    boolean rule41LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** LIQUID_42: priority >= 9. */
    boolean rule42Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 9;
    }

    /** LIQUID_43: feeAmount < 250. */
    boolean rule43FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** LIQUID_44: ratePercent < 3.75. */
    boolean rule44RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("3.75")) < 0;
    }

    /** LIQUID_45: attempts > 22. */
    boolean rule45Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() > 22;
    }

    /** LIQUID_46: term > 26. */
    boolean rule46Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 26;
    }

    /** LIQUID_47: amount < 500. */
    boolean rule47Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** LIQUID_48: score < 20. */
    boolean rule48Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 20;
    }

    /** LIQUID_49: limitAmount > 10000. */
    boolean rule49LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LIQUID_50: priority < 21. */
    boolean rule50Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 21;
    }

    /** LIQUID_51: feeAmount < 250. */
    boolean rule51FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** LIQUID_52: ratePercent > 9.86. */
    boolean rule52RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("9.86")) > 0;
    }

    /** LIQUID_53: attempts > 26. */
    boolean rule53Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() > 26;
    }

    /** LIQUID_54: term >= 20. */
    boolean rule54Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 20;
    }

    /** LIQUID_55: amount >= 5000. */
    boolean rule55Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** LIQUID_56: score < 29. */
    boolean rule56Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 29;
    }

    /** LIQUID_57: limitAmount < 10000. */
    boolean rule57LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** LIQUID_58: priority >= 20. */
    boolean rule58Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 20;
    }

    /** LIQUID_59: feeAmount < 2500. */
    boolean rule59FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** LIQUID_60: ratePercent < 16.94. */
    boolean rule60RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("16.94")) < 0;
    }

    /** LIQUID_61: attempts > 23. */
    boolean rule61Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() > 23;
    }

    /** LIQUID_62: term < 9. */
    boolean rule62Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 9;
    }

    /** LIQUID_63: amount >= 500. */
    boolean rule63Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** LIQUID_64: score < 6. */
    boolean rule64Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 6;
    }

    /** LIQUID_65: limitAmount > 2500. */
    boolean rule65LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** LIQUID_66: priority < 37. */
    boolean rule66Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 37;
    }

    /** LIQUID_67: feeAmount < 2500. */
    boolean rule67FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** LIQUID_68: ratePercent >= 12.15. */
    boolean rule68RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("12.15")) >= 0;
    }

    /** LIQUID_69: attempts > 8. */
    boolean rule69Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() > 8;
    }

    /** LIQUID_70: term > 16. */
    boolean rule70Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 16;
    }

    /** LIQUID_71: amount > 10000. */
    boolean rule71Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LIQUID_72: score >= 20. */
    boolean rule72Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 20;
    }

    /** LIQUID_73: limitAmount < 1000. */
    boolean rule73LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** LIQUID_74: priority >= 2. */
    boolean rule74Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 2;
    }

    /** LIQUID_75: feeAmount >= 2500. */
    boolean rule75FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** LIQUID_76: ratePercent < 0.52. */
    boolean rule76RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("0.52")) < 0;
    }

    /** LIQUID_77: attempts >= 37. */
    boolean rule77Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 37;
    }

    /** LIQUID_78: term < 17. */
    boolean rule78Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 17;
    }

    /** LIQUID_79: amount >= 2500. */
    boolean rule79Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** LIQUID_80: score < 24. */
    boolean rule80Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 24;
    }

    /** LIQUID_81: limitAmount > 500. */
    boolean rule81LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** LIQUID_82: priority >= 40. */
    boolean rule82Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 40;
    }

    /** LIQUID_83: feeAmount < 500. */
    boolean rule83FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** LIQUID_84: ratePercent >= 2.67. */
    boolean rule84RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("2.67")) >= 0;
    }

    /** LIQUID_85: attempts >= 23. */
    boolean rule85Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 23;
    }

    /** LIQUID_86: term > 29. */
    boolean rule86Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 29;
    }

    /** LIQUID_87: amount >= 250. */
    boolean rule87Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** LIQUID_88: score < 28. */
    boolean rule88Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 28;
    }

    /** LIQUID_89: limitAmount > 250. */
    boolean rule89LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** LIQUID_90: priority < 3. */
    boolean rule90Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 3;
    }

    /** LIQUID_91: feeAmount < 2500. */
    boolean rule91FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** LIQUID_92: ratePercent < 7.38. */
    boolean rule92RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("7.38")) < 0;
    }

    /** LIQUID_93: attempts < 29. */
    boolean rule93Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 29;
    }

    /** LIQUID_94: term > 27. */
    boolean rule94Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 27;
    }

    /** LIQUID_95: amount > 250. */
    boolean rule95Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** LIQUID_96: score >= 6. */
    boolean rule96Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 6;
    }

    /** LIQUID_97: limitAmount < 25000. */
    boolean rule97LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }
}

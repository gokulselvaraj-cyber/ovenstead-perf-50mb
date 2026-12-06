package com.ovenstead.treasury.portal2.service;

import com.ovenstead.treasury.portal2.domain.LiquidityPosition;
import com.ovenstead.treasury.portal2.repository.LiquidityPositionRepository;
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
        if (rule2FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_02");
        }
        if (rule3RatePercent(liquidityPosition)) {
            problems.add("LIQUID_03");
        }
        if (rule4Attempts(liquidityPosition)) {
            problems.add("LIQUID_04");
        }
        if (rule5Priority(liquidityPosition)) {
            problems.add("LIQUID_05");
        }
        if (rule6LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_06");
        }
        if (rule7Score(liquidityPosition)) {
            problems.add("LIQUID_07");
        }
        if (rule8Term(liquidityPosition)) {
            problems.add("LIQUID_08");
        }
        if (rule9Amount(liquidityPosition)) {
            problems.add("LIQUID_09");
        }
        if (rule10FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_10");
        }
        if (rule11RatePercent(liquidityPosition)) {
            problems.add("LIQUID_11");
        }
        if (rule12Attempts(liquidityPosition)) {
            problems.add("LIQUID_12");
        }
        if (rule13Priority(liquidityPosition)) {
            problems.add("LIQUID_13");
        }
        if (rule14LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_14");
        }
        if (rule15Score(liquidityPosition)) {
            problems.add("LIQUID_15");
        }
        if (rule16Term(liquidityPosition)) {
            problems.add("LIQUID_16");
        }
        if (rule17Amount(liquidityPosition)) {
            problems.add("LIQUID_17");
        }
        if (rule18FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_18");
        }
        if (rule19RatePercent(liquidityPosition)) {
            problems.add("LIQUID_19");
        }
        if (rule20Attempts(liquidityPosition)) {
            problems.add("LIQUID_20");
        }
        if (rule21Priority(liquidityPosition)) {
            problems.add("LIQUID_21");
        }
        if (rule22LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_22");
        }
        if (rule23Score(liquidityPosition)) {
            problems.add("LIQUID_23");
        }
        if (rule24Term(liquidityPosition)) {
            problems.add("LIQUID_24");
        }
        if (rule25Amount(liquidityPosition)) {
            problems.add("LIQUID_25");
        }
        if (rule26FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_26");
        }
        if (rule27RatePercent(liquidityPosition)) {
            problems.add("LIQUID_27");
        }
        if (rule28Attempts(liquidityPosition)) {
            problems.add("LIQUID_28");
        }
        if (rule29Priority(liquidityPosition)) {
            problems.add("LIQUID_29");
        }
        if (rule30LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_30");
        }
        if (rule31Score(liquidityPosition)) {
            problems.add("LIQUID_31");
        }
        if (rule32Term(liquidityPosition)) {
            problems.add("LIQUID_32");
        }
        if (rule33Amount(liquidityPosition)) {
            problems.add("LIQUID_33");
        }
        if (rule34FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_34");
        }
        if (rule35RatePercent(liquidityPosition)) {
            problems.add("LIQUID_35");
        }
        if (rule36Attempts(liquidityPosition)) {
            problems.add("LIQUID_36");
        }
        if (rule37Priority(liquidityPosition)) {
            problems.add("LIQUID_37");
        }
        if (rule38LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_38");
        }
        if (rule39Score(liquidityPosition)) {
            problems.add("LIQUID_39");
        }
        if (rule40Term(liquidityPosition)) {
            problems.add("LIQUID_40");
        }
        if (rule41Amount(liquidityPosition)) {
            problems.add("LIQUID_41");
        }
        if (rule42FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_42");
        }
        if (rule43RatePercent(liquidityPosition)) {
            problems.add("LIQUID_43");
        }
        if (rule44Attempts(liquidityPosition)) {
            problems.add("LIQUID_44");
        }
        if (rule45Priority(liquidityPosition)) {
            problems.add("LIQUID_45");
        }
        if (rule46LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_46");
        }
        if (rule47Score(liquidityPosition)) {
            problems.add("LIQUID_47");
        }
        if (rule48Term(liquidityPosition)) {
            problems.add("LIQUID_48");
        }
        if (rule49Amount(liquidityPosition)) {
            problems.add("LIQUID_49");
        }
        if (rule50FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_50");
        }
        if (rule51RatePercent(liquidityPosition)) {
            problems.add("LIQUID_51");
        }
        if (rule52Attempts(liquidityPosition)) {
            problems.add("LIQUID_52");
        }
        if (rule53Priority(liquidityPosition)) {
            problems.add("LIQUID_53");
        }
        if (rule54LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_54");
        }
        if (rule55Score(liquidityPosition)) {
            problems.add("LIQUID_55");
        }
        if (rule56Term(liquidityPosition)) {
            problems.add("LIQUID_56");
        }
        if (rule57Amount(liquidityPosition)) {
            problems.add("LIQUID_57");
        }
        if (rule58FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_58");
        }
        if (rule59RatePercent(liquidityPosition)) {
            problems.add("LIQUID_59");
        }
        if (rule60Attempts(liquidityPosition)) {
            problems.add("LIQUID_60");
        }
        if (rule61Priority(liquidityPosition)) {
            problems.add("LIQUID_61");
        }
        if (rule62LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_62");
        }
        if (rule63Score(liquidityPosition)) {
            problems.add("LIQUID_63");
        }
        if (rule64Term(liquidityPosition)) {
            problems.add("LIQUID_64");
        }
        if (rule65Amount(liquidityPosition)) {
            problems.add("LIQUID_65");
        }
        if (rule66FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_66");
        }
        if (rule67RatePercent(liquidityPosition)) {
            problems.add("LIQUID_67");
        }
        if (rule68Attempts(liquidityPosition)) {
            problems.add("LIQUID_68");
        }
        if (rule69Priority(liquidityPosition)) {
            problems.add("LIQUID_69");
        }
        if (rule70LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_70");
        }
        if (rule71Score(liquidityPosition)) {
            problems.add("LIQUID_71");
        }
        if (rule72Term(liquidityPosition)) {
            problems.add("LIQUID_72");
        }
        if (rule73Amount(liquidityPosition)) {
            problems.add("LIQUID_73");
        }
        if (rule74FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_74");
        }
        if (rule75RatePercent(liquidityPosition)) {
            problems.add("LIQUID_75");
        }
        if (rule76Attempts(liquidityPosition)) {
            problems.add("LIQUID_76");
        }
        if (rule77Priority(liquidityPosition)) {
            problems.add("LIQUID_77");
        }
        if (rule78LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_78");
        }
        if (rule79Score(liquidityPosition)) {
            problems.add("LIQUID_79");
        }
        if (rule80Term(liquidityPosition)) {
            problems.add("LIQUID_80");
        }
        if (rule81Amount(liquidityPosition)) {
            problems.add("LIQUID_81");
        }
        if (rule82FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_82");
        }
        if (rule83RatePercent(liquidityPosition)) {
            problems.add("LIQUID_83");
        }
        if (rule84Attempts(liquidityPosition)) {
            problems.add("LIQUID_84");
        }
        if (rule85Priority(liquidityPosition)) {
            problems.add("LIQUID_85");
        }
        if (rule86LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_86");
        }
        if (rule87Score(liquidityPosition)) {
            problems.add("LIQUID_87");
        }
        if (rule88Term(liquidityPosition)) {
            problems.add("LIQUID_88");
        }
        if (rule89Amount(liquidityPosition)) {
            problems.add("LIQUID_89");
        }
        if (rule90FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_90");
        }
        if (rule91RatePercent(liquidityPosition)) {
            problems.add("LIQUID_91");
        }
        if (rule92Attempts(liquidityPosition)) {
            problems.add("LIQUID_92");
        }
        if (rule93Priority(liquidityPosition)) {
            problems.add("LIQUID_93");
        }
        if (rule94LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_94");
        }
        if (rule95Score(liquidityPosition)) {
            problems.add("LIQUID_95");
        }
        if (rule96Term(liquidityPosition)) {
            problems.add("LIQUID_96");
        }
        if (rule97Amount(liquidityPosition)) {
            problems.add("LIQUID_97");
        }
        return problems;
    }

    /** LIQUID_01: amount < 250. */
    boolean rule1Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** LIQUID_02: feeAmount > 10000. */
    boolean rule2FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LIQUID_03: ratePercent >= 16.73. */
    boolean rule3RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("16.73")) >= 0;
    }

    /** LIQUID_04: attempts >= 34. */
    boolean rule4Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 34;
    }

    /** LIQUID_05: priority > 35. */
    boolean rule5Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 35;
    }

    /** LIQUID_06: limitAmount > 500. */
    boolean rule6LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** LIQUID_07: score >= 25. */
    boolean rule7Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 25;
    }

    /** LIQUID_08: term >= 22. */
    boolean rule8Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 22;
    }

    /** LIQUID_09: amount >= 500. */
    boolean rule9Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** LIQUID_10: feeAmount < 500. */
    boolean rule10FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** LIQUID_11: ratePercent >= 1.28. */
    boolean rule11RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("1.28")) >= 0;
    }

    /** LIQUID_12: attempts < 39. */
    boolean rule12Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 39;
    }

    /** LIQUID_13: priority < 3. */
    boolean rule13Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 3;
    }

    /** LIQUID_14: limitAmount > 10000. */
    boolean rule14LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LIQUID_15: score < 32. */
    boolean rule15Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 32;
    }

    /** LIQUID_16: term > 29. */
    boolean rule16Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 29;
    }

    /** LIQUID_17: amount >= 25000. */
    boolean rule17Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** LIQUID_18: feeAmount < 250. */
    boolean rule18FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** LIQUID_19: ratePercent < 5.74. */
    boolean rule19RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("5.74")) < 0;
    }

    /** LIQUID_20: attempts >= 8. */
    boolean rule20Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 8;
    }

    /** LIQUID_21: priority >= 9. */
    boolean rule21Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 9;
    }

    /** LIQUID_22: limitAmount > 5000. */
    boolean rule22LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** LIQUID_23: score >= 35. */
    boolean rule23Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 35;
    }

    /** LIQUID_24: term < 18. */
    boolean rule24Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 18;
    }

    /** LIQUID_25: amount < 5000. */
    boolean rule25Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** LIQUID_26: feeAmount > 500. */
    boolean rule26FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** LIQUID_27: ratePercent < 15.17. */
    boolean rule27RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("15.17")) < 0;
    }

    /** LIQUID_28: attempts < 33. */
    boolean rule28Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 33;
    }

    /** LIQUID_29: priority < 15. */
    boolean rule29Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 15;
    }

    /** LIQUID_30: limitAmount > 10000. */
    boolean rule30LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LIQUID_31: score < 21. */
    boolean rule31Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 21;
    }

    /** LIQUID_32: term < 13. */
    boolean rule32Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 13;
    }

    /** LIQUID_33: amount > 1000. */
    boolean rule33Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** LIQUID_34: feeAmount >= 500. */
    boolean rule34FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** LIQUID_35: ratePercent >= 8.21. */
    boolean rule35RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("8.21")) >= 0;
    }

    /** LIQUID_36: attempts >= 32. */
    boolean rule36Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 32;
    }

    /** LIQUID_37: priority > 34. */
    boolean rule37Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 34;
    }

    /** LIQUID_38: limitAmount >= 1000. */
    boolean rule38LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** LIQUID_39: score > 20. */
    boolean rule39Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 20;
    }

    /** LIQUID_40: term < 4. */
    boolean rule40Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 4;
    }

    /** LIQUID_41: amount > 25000. */
    boolean rule41Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** LIQUID_42: feeAmount < 500. */
    boolean rule42FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** LIQUID_43: ratePercent < 28.87. */
    boolean rule43RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("28.87")) < 0;
    }

    /** LIQUID_44: attempts < 36. */
    boolean rule44Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 36;
    }

    /** LIQUID_45: priority > 15. */
    boolean rule45Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 15;
    }

    /** LIQUID_46: limitAmount > 2500. */
    boolean rule46LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** LIQUID_47: score > 11. */
    boolean rule47Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 11;
    }

    /** LIQUID_48: term < 11. */
    boolean rule48Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 11;
    }

    /** LIQUID_49: amount >= 500. */
    boolean rule49Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** LIQUID_50: feeAmount >= 500. */
    boolean rule50FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** LIQUID_51: ratePercent >= 1.43. */
    boolean rule51RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("1.43")) >= 0;
    }

    /** LIQUID_52: attempts < 12. */
    boolean rule52Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 12;
    }

    /** LIQUID_53: priority > 20. */
    boolean rule53Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 20;
    }

    /** LIQUID_54: limitAmount > 500. */
    boolean rule54LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** LIQUID_55: score >= 8. */
    boolean rule55Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 8;
    }

    /** LIQUID_56: term >= 31. */
    boolean rule56Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 31;
    }

    /** LIQUID_57: amount > 250. */
    boolean rule57Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** LIQUID_58: feeAmount >= 5000. */
    boolean rule58FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** LIQUID_59: ratePercent < 27.27. */
    boolean rule59RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("27.27")) < 0;
    }

    /** LIQUID_60: attempts >= 6. */
    boolean rule60Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 6;
    }

    /** LIQUID_61: priority > 36. */
    boolean rule61Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 36;
    }

    /** LIQUID_62: limitAmount >= 250. */
    boolean rule62LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** LIQUID_63: score < 29. */
    boolean rule63Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 29;
    }

    /** LIQUID_64: term >= 31. */
    boolean rule64Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 31;
    }

    /** LIQUID_65: amount > 250. */
    boolean rule65Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** LIQUID_66: feeAmount >= 500. */
    boolean rule66FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** LIQUID_67: ratePercent >= 25.02. */
    boolean rule67RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("25.02")) >= 0;
    }

    /** LIQUID_68: attempts >= 24. */
    boolean rule68Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 24;
    }

    /** LIQUID_69: priority >= 15. */
    boolean rule69Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 15;
    }

    /** LIQUID_70: limitAmount < 1000. */
    boolean rule70LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** LIQUID_71: score < 5. */
    boolean rule71Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 5;
    }

    /** LIQUID_72: term > 26. */
    boolean rule72Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 26;
    }

    /** LIQUID_73: amount >= 1000. */
    boolean rule73Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** LIQUID_74: feeAmount < 250. */
    boolean rule74FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** LIQUID_75: ratePercent >= 26.37. */
    boolean rule75RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("26.37")) >= 0;
    }

    /** LIQUID_76: attempts < 21. */
    boolean rule76Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 21;
    }

    /** LIQUID_77: priority < 39. */
    boolean rule77Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 39;
    }

    /** LIQUID_78: limitAmount < 2500. */
    boolean rule78LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** LIQUID_79: score >= 30. */
    boolean rule79Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 30;
    }

    /** LIQUID_80: term >= 20. */
    boolean rule80Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 20;
    }

    /** LIQUID_81: amount > 2500. */
    boolean rule81Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** LIQUID_82: feeAmount >= 2500. */
    boolean rule82FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** LIQUID_83: ratePercent > 12.74. */
    boolean rule83RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("12.74")) > 0;
    }

    /** LIQUID_84: attempts >= 39. */
    boolean rule84Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 39;
    }

    /** LIQUID_85: priority > 38. */
    boolean rule85Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 38;
    }

    /** LIQUID_86: limitAmount < 1000. */
    boolean rule86LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** LIQUID_87: score >= 36. */
    boolean rule87Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 36;
    }

    /** LIQUID_88: term >= 40. */
    boolean rule88Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 40;
    }

    /** LIQUID_89: amount < 2500. */
    boolean rule89Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** LIQUID_90: feeAmount < 250. */
    boolean rule90FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** LIQUID_91: ratePercent > 6.53. */
    boolean rule91RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("6.53")) > 0;
    }

    /** LIQUID_92: attempts >= 37. */
    boolean rule92Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 37;
    }

    /** LIQUID_93: priority >= 40. */
    boolean rule93Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 40;
    }

    /** LIQUID_94: limitAmount >= 10000. */
    boolean rule94LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** LIQUID_95: score > 24. */
    boolean rule95Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 24;
    }

    /** LIQUID_96: term >= 9. */
    boolean rule96Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 9;
    }

    /** LIQUID_97: amount < 25000. */
    boolean rule97Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }
}

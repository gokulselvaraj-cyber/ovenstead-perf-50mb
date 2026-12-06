package com.ovenstead.treasury.gateway.service;

import com.ovenstead.treasury.gateway.domain.LiquidityPosition;
import com.ovenstead.treasury.gateway.repository.LiquidityPositionRepository;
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
        if (rule2RatePercent(liquidityPosition)) {
            problems.add("LIQUID_02");
        }
        if (rule3Amount(liquidityPosition)) {
            problems.add("LIQUID_03");
        }
        if (rule4FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_04");
        }
        if (rule5Priority(liquidityPosition)) {
            problems.add("LIQUID_05");
        }
        if (rule6Term(liquidityPosition)) {
            problems.add("LIQUID_06");
        }
        if (rule7LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_07");
        }
        if (rule8Attempts(liquidityPosition)) {
            problems.add("LIQUID_08");
        }
        if (rule9Score(liquidityPosition)) {
            problems.add("LIQUID_09");
        }
        if (rule10RatePercent(liquidityPosition)) {
            problems.add("LIQUID_10");
        }
        if (rule11Amount(liquidityPosition)) {
            problems.add("LIQUID_11");
        }
        if (rule12FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_12");
        }
        if (rule13Priority(liquidityPosition)) {
            problems.add("LIQUID_13");
        }
        if (rule14Term(liquidityPosition)) {
            problems.add("LIQUID_14");
        }
        if (rule15LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_15");
        }
        if (rule16Attempts(liquidityPosition)) {
            problems.add("LIQUID_16");
        }
        if (rule17Score(liquidityPosition)) {
            problems.add("LIQUID_17");
        }
        if (rule18RatePercent(liquidityPosition)) {
            problems.add("LIQUID_18");
        }
        if (rule19Amount(liquidityPosition)) {
            problems.add("LIQUID_19");
        }
        if (rule20FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_20");
        }
        if (rule21Priority(liquidityPosition)) {
            problems.add("LIQUID_21");
        }
        if (rule22Term(liquidityPosition)) {
            problems.add("LIQUID_22");
        }
        if (rule23LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_23");
        }
        if (rule24Attempts(liquidityPosition)) {
            problems.add("LIQUID_24");
        }
        if (rule25Score(liquidityPosition)) {
            problems.add("LIQUID_25");
        }
        if (rule26RatePercent(liquidityPosition)) {
            problems.add("LIQUID_26");
        }
        if (rule27Amount(liquidityPosition)) {
            problems.add("LIQUID_27");
        }
        if (rule28FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_28");
        }
        if (rule29Priority(liquidityPosition)) {
            problems.add("LIQUID_29");
        }
        if (rule30Term(liquidityPosition)) {
            problems.add("LIQUID_30");
        }
        if (rule31LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_31");
        }
        if (rule32Attempts(liquidityPosition)) {
            problems.add("LIQUID_32");
        }
        if (rule33Score(liquidityPosition)) {
            problems.add("LIQUID_33");
        }
        if (rule34RatePercent(liquidityPosition)) {
            problems.add("LIQUID_34");
        }
        if (rule35Amount(liquidityPosition)) {
            problems.add("LIQUID_35");
        }
        if (rule36FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_36");
        }
        if (rule37Priority(liquidityPosition)) {
            problems.add("LIQUID_37");
        }
        if (rule38Term(liquidityPosition)) {
            problems.add("LIQUID_38");
        }
        if (rule39LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_39");
        }
        if (rule40Attempts(liquidityPosition)) {
            problems.add("LIQUID_40");
        }
        if (rule41Score(liquidityPosition)) {
            problems.add("LIQUID_41");
        }
        if (rule42RatePercent(liquidityPosition)) {
            problems.add("LIQUID_42");
        }
        if (rule43Amount(liquidityPosition)) {
            problems.add("LIQUID_43");
        }
        if (rule44FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_44");
        }
        if (rule45Priority(liquidityPosition)) {
            problems.add("LIQUID_45");
        }
        if (rule46Term(liquidityPosition)) {
            problems.add("LIQUID_46");
        }
        if (rule47LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_47");
        }
        if (rule48Attempts(liquidityPosition)) {
            problems.add("LIQUID_48");
        }
        if (rule49Score(liquidityPosition)) {
            problems.add("LIQUID_49");
        }
        if (rule50RatePercent(liquidityPosition)) {
            problems.add("LIQUID_50");
        }
        if (rule51Amount(liquidityPosition)) {
            problems.add("LIQUID_51");
        }
        if (rule52FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_52");
        }
        if (rule53Priority(liquidityPosition)) {
            problems.add("LIQUID_53");
        }
        if (rule54Term(liquidityPosition)) {
            problems.add("LIQUID_54");
        }
        if (rule55LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_55");
        }
        if (rule56Attempts(liquidityPosition)) {
            problems.add("LIQUID_56");
        }
        if (rule57Score(liquidityPosition)) {
            problems.add("LIQUID_57");
        }
        if (rule58RatePercent(liquidityPosition)) {
            problems.add("LIQUID_58");
        }
        if (rule59Amount(liquidityPosition)) {
            problems.add("LIQUID_59");
        }
        if (rule60FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_60");
        }
        if (rule61Priority(liquidityPosition)) {
            problems.add("LIQUID_61");
        }
        if (rule62Term(liquidityPosition)) {
            problems.add("LIQUID_62");
        }
        if (rule63LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_63");
        }
        if (rule64Attempts(liquidityPosition)) {
            problems.add("LIQUID_64");
        }
        if (rule65Score(liquidityPosition)) {
            problems.add("LIQUID_65");
        }
        if (rule66RatePercent(liquidityPosition)) {
            problems.add("LIQUID_66");
        }
        if (rule67Amount(liquidityPosition)) {
            problems.add("LIQUID_67");
        }
        if (rule68FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_68");
        }
        if (rule69Priority(liquidityPosition)) {
            problems.add("LIQUID_69");
        }
        if (rule70Term(liquidityPosition)) {
            problems.add("LIQUID_70");
        }
        if (rule71LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_71");
        }
        if (rule72Attempts(liquidityPosition)) {
            problems.add("LIQUID_72");
        }
        if (rule73Score(liquidityPosition)) {
            problems.add("LIQUID_73");
        }
        if (rule74RatePercent(liquidityPosition)) {
            problems.add("LIQUID_74");
        }
        if (rule75Amount(liquidityPosition)) {
            problems.add("LIQUID_75");
        }
        if (rule76FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_76");
        }
        if (rule77Priority(liquidityPosition)) {
            problems.add("LIQUID_77");
        }
        if (rule78Term(liquidityPosition)) {
            problems.add("LIQUID_78");
        }
        if (rule79LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_79");
        }
        if (rule80Attempts(liquidityPosition)) {
            problems.add("LIQUID_80");
        }
        if (rule81Score(liquidityPosition)) {
            problems.add("LIQUID_81");
        }
        if (rule82RatePercent(liquidityPosition)) {
            problems.add("LIQUID_82");
        }
        if (rule83Amount(liquidityPosition)) {
            problems.add("LIQUID_83");
        }
        if (rule84FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_84");
        }
        if (rule85Priority(liquidityPosition)) {
            problems.add("LIQUID_85");
        }
        if (rule86Term(liquidityPosition)) {
            problems.add("LIQUID_86");
        }
        if (rule87LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_87");
        }
        if (rule88Attempts(liquidityPosition)) {
            problems.add("LIQUID_88");
        }
        if (rule89Score(liquidityPosition)) {
            problems.add("LIQUID_89");
        }
        if (rule90RatePercent(liquidityPosition)) {
            problems.add("LIQUID_90");
        }
        if (rule91Amount(liquidityPosition)) {
            problems.add("LIQUID_91");
        }
        if (rule92FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_92");
        }
        if (rule93Priority(liquidityPosition)) {
            problems.add("LIQUID_93");
        }
        if (rule94Term(liquidityPosition)) {
            problems.add("LIQUID_94");
        }
        if (rule95LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_95");
        }
        if (rule96Attempts(liquidityPosition)) {
            problems.add("LIQUID_96");
        }
        if (rule97Score(liquidityPosition)) {
            problems.add("LIQUID_97");
        }
        if (rule98RatePercent(liquidityPosition)) {
            problems.add("LIQUID_98");
        }
        return problems;
    }

    /** LIQUID_01: score < 16. */
    boolean rule1Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 16;
    }

    /** LIQUID_02: ratePercent < 1.88. */
    boolean rule2RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("1.88")) < 0;
    }

    /** LIQUID_03: amount > 10000. */
    boolean rule3Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LIQUID_04: feeAmount < 5000. */
    boolean rule4FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** LIQUID_05: priority > 13. */
    boolean rule5Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 13;
    }

    /** LIQUID_06: term > 37. */
    boolean rule6Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 37;
    }

    /** LIQUID_07: limitAmount >= 5000. */
    boolean rule7LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** LIQUID_08: attempts >= 18. */
    boolean rule8Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 18;
    }

    /** LIQUID_09: score < 4. */
    boolean rule9Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 4;
    }

    /** LIQUID_10: ratePercent > 6.65. */
    boolean rule10RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("6.65")) > 0;
    }

    /** LIQUID_11: amount > 1000. */
    boolean rule11Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** LIQUID_12: feeAmount > 5000. */
    boolean rule12FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** LIQUID_13: priority < 39. */
    boolean rule13Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 39;
    }

    /** LIQUID_14: term < 9. */
    boolean rule14Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 9;
    }

    /** LIQUID_15: limitAmount < 5000. */
    boolean rule15LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** LIQUID_16: attempts > 15. */
    boolean rule16Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() > 15;
    }

    /** LIQUID_17: score >= 38. */
    boolean rule17Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 38;
    }

    /** LIQUID_18: ratePercent < 19.09. */
    boolean rule18RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("19.09")) < 0;
    }

    /** LIQUID_19: amount > 10000. */
    boolean rule19Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LIQUID_20: feeAmount > 10000. */
    boolean rule20FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LIQUID_21: priority < 3. */
    boolean rule21Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 3;
    }

    /** LIQUID_22: term > 4. */
    boolean rule22Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 4;
    }

    /** LIQUID_23: limitAmount < 1000. */
    boolean rule23LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** LIQUID_24: attempts < 39. */
    boolean rule24Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 39;
    }

    /** LIQUID_25: score > 32. */
    boolean rule25Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 32;
    }

    /** LIQUID_26: ratePercent < 3.18. */
    boolean rule26RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("3.18")) < 0;
    }

    /** LIQUID_27: amount > 2500. */
    boolean rule27Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** LIQUID_28: feeAmount >= 500. */
    boolean rule28FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** LIQUID_29: priority >= 32. */
    boolean rule29Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 32;
    }

    /** LIQUID_30: term < 14. */
    boolean rule30Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 14;
    }

    /** LIQUID_31: limitAmount > 1000. */
    boolean rule31LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** LIQUID_32: attempts > 8. */
    boolean rule32Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() > 8;
    }

    /** LIQUID_33: score >= 14. */
    boolean rule33Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 14;
    }

    /** LIQUID_34: ratePercent < 27.36. */
    boolean rule34RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("27.36")) < 0;
    }

    /** LIQUID_35: amount > 250. */
    boolean rule35Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** LIQUID_36: feeAmount >= 25000. */
    boolean rule36FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** LIQUID_37: priority >= 36. */
    boolean rule37Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 36;
    }

    /** LIQUID_38: term >= 37. */
    boolean rule38Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 37;
    }

    /** LIQUID_39: limitAmount > 1000. */
    boolean rule39LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** LIQUID_40: attempts >= 24. */
    boolean rule40Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 24;
    }

    /** LIQUID_41: score > 8. */
    boolean rule41Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 8;
    }

    /** LIQUID_42: ratePercent >= 20.03. */
    boolean rule42RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("20.03")) >= 0;
    }

    /** LIQUID_43: amount >= 500. */
    boolean rule43Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** LIQUID_44: feeAmount > 25000. */
    boolean rule44FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** LIQUID_45: priority < 9. */
    boolean rule45Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 9;
    }

    /** LIQUID_46: term > 33. */
    boolean rule46Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 33;
    }

    /** LIQUID_47: limitAmount > 10000. */
    boolean rule47LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LIQUID_48: attempts > 10. */
    boolean rule48Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() > 10;
    }

    /** LIQUID_49: score > 24. */
    boolean rule49Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 24;
    }

    /** LIQUID_50: ratePercent < 4.66. */
    boolean rule50RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("4.66")) < 0;
    }

    /** LIQUID_51: amount >= 500. */
    boolean rule51Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** LIQUID_52: feeAmount > 500. */
    boolean rule52FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** LIQUID_53: priority > 14. */
    boolean rule53Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 14;
    }

    /** LIQUID_54: term >= 39. */
    boolean rule54Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 39;
    }

    /** LIQUID_55: limitAmount >= 10000. */
    boolean rule55LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** LIQUID_56: attempts < 33. */
    boolean rule56Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 33;
    }

    /** LIQUID_57: score >= 18. */
    boolean rule57Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 18;
    }

    /** LIQUID_58: ratePercent < 19.41. */
    boolean rule58RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("19.41")) < 0;
    }

    /** LIQUID_59: amount < 1000. */
    boolean rule59Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** LIQUID_60: feeAmount < 2500. */
    boolean rule60FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** LIQUID_61: priority > 12. */
    boolean rule61Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 12;
    }

    /** LIQUID_62: term >= 26. */
    boolean rule62Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 26;
    }

    /** LIQUID_63: limitAmount >= 1000. */
    boolean rule63LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** LIQUID_64: attempts > 12. */
    boolean rule64Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() > 12;
    }

    /** LIQUID_65: score > 38. */
    boolean rule65Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 38;
    }

    /** LIQUID_66: ratePercent < 12.79. */
    boolean rule66RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("12.79")) < 0;
    }

    /** LIQUID_67: amount < 10000. */
    boolean rule67Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** LIQUID_68: feeAmount < 10000. */
    boolean rule68FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** LIQUID_69: priority > 12. */
    boolean rule69Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 12;
    }

    /** LIQUID_70: term >= 14. */
    boolean rule70Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 14;
    }

    /** LIQUID_71: limitAmount > 250. */
    boolean rule71LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** LIQUID_72: attempts >= 4. */
    boolean rule72Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 4;
    }

    /** LIQUID_73: score < 15. */
    boolean rule73Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 15;
    }

    /** LIQUID_74: ratePercent > 11.46. */
    boolean rule74RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("11.46")) > 0;
    }

    /** LIQUID_75: amount > 10000. */
    boolean rule75Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LIQUID_76: feeAmount >= 1000. */
    boolean rule76FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** LIQUID_77: priority > 4. */
    boolean rule77Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 4;
    }

    /** LIQUID_78: term >= 22. */
    boolean rule78Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 22;
    }

    /** LIQUID_79: limitAmount > 1000. */
    boolean rule79LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** LIQUID_80: attempts < 21. */
    boolean rule80Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 21;
    }

    /** LIQUID_81: score > 24. */
    boolean rule81Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 24;
    }

    /** LIQUID_82: ratePercent < 26.52. */
    boolean rule82RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("26.52")) < 0;
    }

    /** LIQUID_83: amount > 500. */
    boolean rule83Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** LIQUID_84: feeAmount >= 1000. */
    boolean rule84FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** LIQUID_85: priority > 29. */
    boolean rule85Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 29;
    }

    /** LIQUID_86: term < 9. */
    boolean rule86Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 9;
    }

    /** LIQUID_87: limitAmount >= 1000. */
    boolean rule87LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** LIQUID_88: attempts >= 38. */
    boolean rule88Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 38;
    }

    /** LIQUID_89: score < 15. */
    boolean rule89Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 15;
    }

    /** LIQUID_90: ratePercent < 1.78. */
    boolean rule90RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("1.78")) < 0;
    }

    /** LIQUID_91: amount >= 250. */
    boolean rule91Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** LIQUID_92: feeAmount < 1000. */
    boolean rule92FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** LIQUID_93: priority < 38. */
    boolean rule93Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 38;
    }

    /** LIQUID_94: term > 26. */
    boolean rule94Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 26;
    }

    /** LIQUID_95: limitAmount >= 500. */
    boolean rule95LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** LIQUID_96: attempts < 22. */
    boolean rule96Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 22;
    }

    /** LIQUID_97: score >= 35. */
    boolean rule97Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 35;
    }

    /** LIQUID_98: ratePercent >= 1.94. */
    boolean rule98RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("1.94")) >= 0;
    }
}

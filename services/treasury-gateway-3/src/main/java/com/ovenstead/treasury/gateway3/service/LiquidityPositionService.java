package com.ovenstead.treasury.gateway3.service;

import com.ovenstead.treasury.gateway3.domain.LiquidityPosition;
import com.ovenstead.treasury.gateway3.repository.LiquidityPositionRepository;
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
        if (rule2Attempts(liquidityPosition)) {
            problems.add("LIQUID_02");
        }
        if (rule3Amount(liquidityPosition)) {
            problems.add("LIQUID_03");
        }
        if (rule4Priority(liquidityPosition)) {
            problems.add("LIQUID_04");
        }
        if (rule5Term(liquidityPosition)) {
            problems.add("LIQUID_05");
        }
        if (rule6Score(liquidityPosition)) {
            problems.add("LIQUID_06");
        }
        if (rule7FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_07");
        }
        if (rule8RatePercent(liquidityPosition)) {
            problems.add("LIQUID_08");
        }
        if (rule9LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_09");
        }
        if (rule10Attempts(liquidityPosition)) {
            problems.add("LIQUID_10");
        }
        if (rule11Amount(liquidityPosition)) {
            problems.add("LIQUID_11");
        }
        if (rule12Priority(liquidityPosition)) {
            problems.add("LIQUID_12");
        }
        if (rule13Term(liquidityPosition)) {
            problems.add("LIQUID_13");
        }
        if (rule14Score(liquidityPosition)) {
            problems.add("LIQUID_14");
        }
        if (rule15FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_15");
        }
        if (rule16RatePercent(liquidityPosition)) {
            problems.add("LIQUID_16");
        }
        if (rule17LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_17");
        }
        if (rule18Attempts(liquidityPosition)) {
            problems.add("LIQUID_18");
        }
        if (rule19Amount(liquidityPosition)) {
            problems.add("LIQUID_19");
        }
        if (rule20Priority(liquidityPosition)) {
            problems.add("LIQUID_20");
        }
        if (rule21Term(liquidityPosition)) {
            problems.add("LIQUID_21");
        }
        if (rule22Score(liquidityPosition)) {
            problems.add("LIQUID_22");
        }
        if (rule23FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_23");
        }
        if (rule24RatePercent(liquidityPosition)) {
            problems.add("LIQUID_24");
        }
        if (rule25LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_25");
        }
        if (rule26Attempts(liquidityPosition)) {
            problems.add("LIQUID_26");
        }
        if (rule27Amount(liquidityPosition)) {
            problems.add("LIQUID_27");
        }
        if (rule28Priority(liquidityPosition)) {
            problems.add("LIQUID_28");
        }
        if (rule29Term(liquidityPosition)) {
            problems.add("LIQUID_29");
        }
        if (rule30Score(liquidityPosition)) {
            problems.add("LIQUID_30");
        }
        if (rule31FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_31");
        }
        if (rule32RatePercent(liquidityPosition)) {
            problems.add("LIQUID_32");
        }
        if (rule33LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_33");
        }
        if (rule34Attempts(liquidityPosition)) {
            problems.add("LIQUID_34");
        }
        if (rule35Amount(liquidityPosition)) {
            problems.add("LIQUID_35");
        }
        if (rule36Priority(liquidityPosition)) {
            problems.add("LIQUID_36");
        }
        if (rule37Term(liquidityPosition)) {
            problems.add("LIQUID_37");
        }
        if (rule38Score(liquidityPosition)) {
            problems.add("LIQUID_38");
        }
        if (rule39FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_39");
        }
        if (rule40RatePercent(liquidityPosition)) {
            problems.add("LIQUID_40");
        }
        if (rule41LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_41");
        }
        if (rule42Attempts(liquidityPosition)) {
            problems.add("LIQUID_42");
        }
        if (rule43Amount(liquidityPosition)) {
            problems.add("LIQUID_43");
        }
        if (rule44Priority(liquidityPosition)) {
            problems.add("LIQUID_44");
        }
        if (rule45Term(liquidityPosition)) {
            problems.add("LIQUID_45");
        }
        if (rule46Score(liquidityPosition)) {
            problems.add("LIQUID_46");
        }
        if (rule47FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_47");
        }
        if (rule48RatePercent(liquidityPosition)) {
            problems.add("LIQUID_48");
        }
        if (rule49LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_49");
        }
        if (rule50Attempts(liquidityPosition)) {
            problems.add("LIQUID_50");
        }
        if (rule51Amount(liquidityPosition)) {
            problems.add("LIQUID_51");
        }
        if (rule52Priority(liquidityPosition)) {
            problems.add("LIQUID_52");
        }
        if (rule53Term(liquidityPosition)) {
            problems.add("LIQUID_53");
        }
        if (rule54Score(liquidityPosition)) {
            problems.add("LIQUID_54");
        }
        if (rule55FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_55");
        }
        if (rule56RatePercent(liquidityPosition)) {
            problems.add("LIQUID_56");
        }
        if (rule57LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_57");
        }
        if (rule58Attempts(liquidityPosition)) {
            problems.add("LIQUID_58");
        }
        if (rule59Amount(liquidityPosition)) {
            problems.add("LIQUID_59");
        }
        if (rule60Priority(liquidityPosition)) {
            problems.add("LIQUID_60");
        }
        if (rule61Term(liquidityPosition)) {
            problems.add("LIQUID_61");
        }
        if (rule62Score(liquidityPosition)) {
            problems.add("LIQUID_62");
        }
        if (rule63FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_63");
        }
        if (rule64RatePercent(liquidityPosition)) {
            problems.add("LIQUID_64");
        }
        if (rule65LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_65");
        }
        if (rule66Attempts(liquidityPosition)) {
            problems.add("LIQUID_66");
        }
        if (rule67Amount(liquidityPosition)) {
            problems.add("LIQUID_67");
        }
        if (rule68Priority(liquidityPosition)) {
            problems.add("LIQUID_68");
        }
        if (rule69Term(liquidityPosition)) {
            problems.add("LIQUID_69");
        }
        if (rule70Score(liquidityPosition)) {
            problems.add("LIQUID_70");
        }
        if (rule71FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_71");
        }
        if (rule72RatePercent(liquidityPosition)) {
            problems.add("LIQUID_72");
        }
        if (rule73LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_73");
        }
        if (rule74Attempts(liquidityPosition)) {
            problems.add("LIQUID_74");
        }
        if (rule75Amount(liquidityPosition)) {
            problems.add("LIQUID_75");
        }
        if (rule76Priority(liquidityPosition)) {
            problems.add("LIQUID_76");
        }
        if (rule77Term(liquidityPosition)) {
            problems.add("LIQUID_77");
        }
        if (rule78Score(liquidityPosition)) {
            problems.add("LIQUID_78");
        }
        if (rule79FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_79");
        }
        if (rule80RatePercent(liquidityPosition)) {
            problems.add("LIQUID_80");
        }
        if (rule81LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_81");
        }
        if (rule82Attempts(liquidityPosition)) {
            problems.add("LIQUID_82");
        }
        if (rule83Amount(liquidityPosition)) {
            problems.add("LIQUID_83");
        }
        if (rule84Priority(liquidityPosition)) {
            problems.add("LIQUID_84");
        }
        if (rule85Term(liquidityPosition)) {
            problems.add("LIQUID_85");
        }
        if (rule86Score(liquidityPosition)) {
            problems.add("LIQUID_86");
        }
        if (rule87FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_87");
        }
        if (rule88RatePercent(liquidityPosition)) {
            problems.add("LIQUID_88");
        }
        if (rule89LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_89");
        }
        if (rule90Attempts(liquidityPosition)) {
            problems.add("LIQUID_90");
        }
        if (rule91Amount(liquidityPosition)) {
            problems.add("LIQUID_91");
        }
        if (rule92Priority(liquidityPosition)) {
            problems.add("LIQUID_92");
        }
        if (rule93Term(liquidityPosition)) {
            problems.add("LIQUID_93");
        }
        if (rule94Score(liquidityPosition)) {
            problems.add("LIQUID_94");
        }
        if (rule95FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_95");
        }
        if (rule96RatePercent(liquidityPosition)) {
            problems.add("LIQUID_96");
        }
        if (rule97LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_97");
        }
        if (rule98Attempts(liquidityPosition)) {
            problems.add("LIQUID_98");
        }
        return problems;
    }

    /** LIQUID_01: limitAmount < 25000. */
    boolean rule1LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** LIQUID_02: attempts < 16. */
    boolean rule2Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 16;
    }

    /** LIQUID_03: amount >= 25000. */
    boolean rule3Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** LIQUID_04: priority >= 25. */
    boolean rule4Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 25;
    }

    /** LIQUID_05: term >= 18. */
    boolean rule5Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 18;
    }

    /** LIQUID_06: score < 3. */
    boolean rule6Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 3;
    }

    /** LIQUID_07: feeAmount >= 500. */
    boolean rule7FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** LIQUID_08: ratePercent > 23.16. */
    boolean rule8RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("23.16")) > 0;
    }

    /** LIQUID_09: limitAmount > 250. */
    boolean rule9LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** LIQUID_10: attempts > 31. */
    boolean rule10Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() > 31;
    }

    /** LIQUID_11: amount >= 25000. */
    boolean rule11Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** LIQUID_12: priority >= 26. */
    boolean rule12Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 26;
    }

    /** LIQUID_13: term >= 28. */
    boolean rule13Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 28;
    }

    /** LIQUID_14: score < 4. */
    boolean rule14Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 4;
    }

    /** LIQUID_15: feeAmount > 2500. */
    boolean rule15FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** LIQUID_16: ratePercent >= 7.78. */
    boolean rule16RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("7.78")) >= 0;
    }

    /** LIQUID_17: limitAmount < 500. */
    boolean rule17LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** LIQUID_18: attempts > 35. */
    boolean rule18Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() > 35;
    }

    /** LIQUID_19: amount >= 2500. */
    boolean rule19Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** LIQUID_20: priority >= 5. */
    boolean rule20Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 5;
    }

    /** LIQUID_21: term < 18. */
    boolean rule21Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 18;
    }

    /** LIQUID_22: score > 34. */
    boolean rule22Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 34;
    }

    /** LIQUID_23: feeAmount < 250. */
    boolean rule23FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** LIQUID_24: ratePercent >= 24.92. */
    boolean rule24RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("24.92")) >= 0;
    }

    /** LIQUID_25: limitAmount >= 500. */
    boolean rule25LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** LIQUID_26: attempts > 19. */
    boolean rule26Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() > 19;
    }

    /** LIQUID_27: amount >= 500. */
    boolean rule27Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** LIQUID_28: priority > 26. */
    boolean rule28Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 26;
    }

    /** LIQUID_29: term < 38. */
    boolean rule29Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 38;
    }

    /** LIQUID_30: score > 4. */
    boolean rule30Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 4;
    }

    /** LIQUID_31: feeAmount < 500. */
    boolean rule31FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** LIQUID_32: ratePercent > 4.8. */
    boolean rule32RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("4.8")) > 0;
    }

    /** LIQUID_33: limitAmount >= 250. */
    boolean rule33LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** LIQUID_34: attempts < 38. */
    boolean rule34Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 38;
    }

    /** LIQUID_35: amount >= 1000. */
    boolean rule35Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** LIQUID_36: priority > 7. */
    boolean rule36Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 7;
    }

    /** LIQUID_37: term < 12. */
    boolean rule37Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 12;
    }

    /** LIQUID_38: score >= 21. */
    boolean rule38Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 21;
    }

    /** LIQUID_39: feeAmount < 25000. */
    boolean rule39FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** LIQUID_40: ratePercent < 11.94. */
    boolean rule40RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("11.94")) < 0;
    }

    /** LIQUID_41: limitAmount < 25000. */
    boolean rule41LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** LIQUID_42: attempts < 14. */
    boolean rule42Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 14;
    }

    /** LIQUID_43: amount > 25000. */
    boolean rule43Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** LIQUID_44: priority < 9. */
    boolean rule44Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 9;
    }

    /** LIQUID_45: term > 29. */
    boolean rule45Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 29;
    }

    /** LIQUID_46: score < 29. */
    boolean rule46Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 29;
    }

    /** LIQUID_47: feeAmount > 2500. */
    boolean rule47FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** LIQUID_48: ratePercent < 25.24. */
    boolean rule48RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("25.24")) < 0;
    }

    /** LIQUID_49: limitAmount >= 2500. */
    boolean rule49LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** LIQUID_50: attempts < 40. */
    boolean rule50Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 40;
    }

    /** LIQUID_51: amount > 250. */
    boolean rule51Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** LIQUID_52: priority >= 12. */
    boolean rule52Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 12;
    }

    /** LIQUID_53: term > 22. */
    boolean rule53Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 22;
    }

    /** LIQUID_54: score >= 40. */
    boolean rule54Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 40;
    }

    /** LIQUID_55: feeAmount > 500. */
    boolean rule55FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** LIQUID_56: ratePercent > 12.33. */
    boolean rule56RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("12.33")) > 0;
    }

    /** LIQUID_57: limitAmount >= 25000. */
    boolean rule57LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** LIQUID_58: attempts < 30. */
    boolean rule58Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 30;
    }

    /** LIQUID_59: amount > 10000. */
    boolean rule59Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LIQUID_60: priority < 38. */
    boolean rule60Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 38;
    }

    /** LIQUID_61: term < 15. */
    boolean rule61Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 15;
    }

    /** LIQUID_62: score > 22. */
    boolean rule62Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 22;
    }

    /** LIQUID_63: feeAmount >= 250. */
    boolean rule63FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** LIQUID_64: ratePercent < 29.2. */
    boolean rule64RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("29.2")) < 0;
    }

    /** LIQUID_65: limitAmount >= 1000. */
    boolean rule65LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** LIQUID_66: attempts < 28. */
    boolean rule66Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 28;
    }

    /** LIQUID_67: amount > 500. */
    boolean rule67Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** LIQUID_68: priority >= 16. */
    boolean rule68Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 16;
    }

    /** LIQUID_69: term < 13. */
    boolean rule69Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 13;
    }

    /** LIQUID_70: score >= 31. */
    boolean rule70Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 31;
    }

    /** LIQUID_71: feeAmount < 2500. */
    boolean rule71FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** LIQUID_72: ratePercent > 7.81. */
    boolean rule72RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("7.81")) > 0;
    }

    /** LIQUID_73: limitAmount > 500. */
    boolean rule73LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** LIQUID_74: attempts >= 37. */
    boolean rule74Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 37;
    }

    /** LIQUID_75: amount > 250. */
    boolean rule75Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** LIQUID_76: priority > 30. */
    boolean rule76Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 30;
    }

    /** LIQUID_77: term >= 28. */
    boolean rule77Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 28;
    }

    /** LIQUID_78: score >= 3. */
    boolean rule78Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 3;
    }

    /** LIQUID_79: feeAmount > 10000. */
    boolean rule79FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LIQUID_80: ratePercent < 8.71. */
    boolean rule80RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("8.71")) < 0;
    }

    /** LIQUID_81: limitAmount > 2500. */
    boolean rule81LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** LIQUID_82: attempts >= 18. */
    boolean rule82Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 18;
    }

    /** LIQUID_83: amount >= 1000. */
    boolean rule83Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** LIQUID_84: priority >= 24. */
    boolean rule84Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 24;
    }

    /** LIQUID_85: term > 14. */
    boolean rule85Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 14;
    }

    /** LIQUID_86: score >= 12. */
    boolean rule86Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 12;
    }

    /** LIQUID_87: feeAmount > 250. */
    boolean rule87FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** LIQUID_88: ratePercent >= 7.85. */
    boolean rule88RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("7.85")) >= 0;
    }

    /** LIQUID_89: limitAmount < 500. */
    boolean rule89LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** LIQUID_90: attempts > 38. */
    boolean rule90Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() > 38;
    }

    /** LIQUID_91: amount >= 1000. */
    boolean rule91Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** LIQUID_92: priority < 29. */
    boolean rule92Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 29;
    }

    /** LIQUID_93: term > 5. */
    boolean rule93Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 5;
    }

    /** LIQUID_94: score > 11. */
    boolean rule94Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 11;
    }

    /** LIQUID_95: feeAmount >= 500. */
    boolean rule95FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** LIQUID_96: ratePercent >= 7.42. */
    boolean rule96RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("7.42")) >= 0;
    }

    /** LIQUID_97: limitAmount > 10000. */
    boolean rule97LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LIQUID_98: attempts > 29. */
    boolean rule98Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() > 29;
    }
}

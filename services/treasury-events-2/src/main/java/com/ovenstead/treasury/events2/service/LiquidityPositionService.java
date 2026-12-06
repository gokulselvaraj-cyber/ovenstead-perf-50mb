package com.ovenstead.treasury.events2.service;

import com.ovenstead.treasury.events2.domain.LiquidityPosition;
import com.ovenstead.treasury.events2.repository.LiquidityPositionRepository;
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
        if (rule2Score(liquidityPosition)) {
            problems.add("LIQUID_02");
        }
        if (rule3Term(liquidityPosition)) {
            problems.add("LIQUID_03");
        }
        if (rule4FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_04");
        }
        if (rule5RatePercent(liquidityPosition)) {
            problems.add("LIQUID_05");
        }
        if (rule6Attempts(liquidityPosition)) {
            problems.add("LIQUID_06");
        }
        if (rule7Amount(liquidityPosition)) {
            problems.add("LIQUID_07");
        }
        if (rule8Priority(liquidityPosition)) {
            problems.add("LIQUID_08");
        }
        if (rule9LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_09");
        }
        if (rule10Score(liquidityPosition)) {
            problems.add("LIQUID_10");
        }
        if (rule11Term(liquidityPosition)) {
            problems.add("LIQUID_11");
        }
        if (rule12FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_12");
        }
        if (rule13RatePercent(liquidityPosition)) {
            problems.add("LIQUID_13");
        }
        if (rule14Attempts(liquidityPosition)) {
            problems.add("LIQUID_14");
        }
        if (rule15Amount(liquidityPosition)) {
            problems.add("LIQUID_15");
        }
        if (rule16Priority(liquidityPosition)) {
            problems.add("LIQUID_16");
        }
        if (rule17LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_17");
        }
        if (rule18Score(liquidityPosition)) {
            problems.add("LIQUID_18");
        }
        if (rule19Term(liquidityPosition)) {
            problems.add("LIQUID_19");
        }
        if (rule20FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_20");
        }
        if (rule21RatePercent(liquidityPosition)) {
            problems.add("LIQUID_21");
        }
        if (rule22Attempts(liquidityPosition)) {
            problems.add("LIQUID_22");
        }
        if (rule23Amount(liquidityPosition)) {
            problems.add("LIQUID_23");
        }
        if (rule24Priority(liquidityPosition)) {
            problems.add("LIQUID_24");
        }
        if (rule25LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_25");
        }
        if (rule26Score(liquidityPosition)) {
            problems.add("LIQUID_26");
        }
        if (rule27Term(liquidityPosition)) {
            problems.add("LIQUID_27");
        }
        if (rule28FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_28");
        }
        if (rule29RatePercent(liquidityPosition)) {
            problems.add("LIQUID_29");
        }
        if (rule30Attempts(liquidityPosition)) {
            problems.add("LIQUID_30");
        }
        if (rule31Amount(liquidityPosition)) {
            problems.add("LIQUID_31");
        }
        if (rule32Priority(liquidityPosition)) {
            problems.add("LIQUID_32");
        }
        if (rule33LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_33");
        }
        if (rule34Score(liquidityPosition)) {
            problems.add("LIQUID_34");
        }
        if (rule35Term(liquidityPosition)) {
            problems.add("LIQUID_35");
        }
        if (rule36FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_36");
        }
        if (rule37RatePercent(liquidityPosition)) {
            problems.add("LIQUID_37");
        }
        if (rule38Attempts(liquidityPosition)) {
            problems.add("LIQUID_38");
        }
        if (rule39Amount(liquidityPosition)) {
            problems.add("LIQUID_39");
        }
        if (rule40Priority(liquidityPosition)) {
            problems.add("LIQUID_40");
        }
        if (rule41LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_41");
        }
        if (rule42Score(liquidityPosition)) {
            problems.add("LIQUID_42");
        }
        if (rule43Term(liquidityPosition)) {
            problems.add("LIQUID_43");
        }
        if (rule44FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_44");
        }
        if (rule45RatePercent(liquidityPosition)) {
            problems.add("LIQUID_45");
        }
        if (rule46Attempts(liquidityPosition)) {
            problems.add("LIQUID_46");
        }
        if (rule47Amount(liquidityPosition)) {
            problems.add("LIQUID_47");
        }
        if (rule48Priority(liquidityPosition)) {
            problems.add("LIQUID_48");
        }
        if (rule49LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_49");
        }
        if (rule50Score(liquidityPosition)) {
            problems.add("LIQUID_50");
        }
        if (rule51Term(liquidityPosition)) {
            problems.add("LIQUID_51");
        }
        if (rule52FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_52");
        }
        if (rule53RatePercent(liquidityPosition)) {
            problems.add("LIQUID_53");
        }
        if (rule54Attempts(liquidityPosition)) {
            problems.add("LIQUID_54");
        }
        if (rule55Amount(liquidityPosition)) {
            problems.add("LIQUID_55");
        }
        if (rule56Priority(liquidityPosition)) {
            problems.add("LIQUID_56");
        }
        if (rule57LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_57");
        }
        if (rule58Score(liquidityPosition)) {
            problems.add("LIQUID_58");
        }
        if (rule59Term(liquidityPosition)) {
            problems.add("LIQUID_59");
        }
        if (rule60FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_60");
        }
        if (rule61RatePercent(liquidityPosition)) {
            problems.add("LIQUID_61");
        }
        if (rule62Attempts(liquidityPosition)) {
            problems.add("LIQUID_62");
        }
        if (rule63Amount(liquidityPosition)) {
            problems.add("LIQUID_63");
        }
        if (rule64Priority(liquidityPosition)) {
            problems.add("LIQUID_64");
        }
        if (rule65LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_65");
        }
        if (rule66Score(liquidityPosition)) {
            problems.add("LIQUID_66");
        }
        if (rule67Term(liquidityPosition)) {
            problems.add("LIQUID_67");
        }
        if (rule68FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_68");
        }
        if (rule69RatePercent(liquidityPosition)) {
            problems.add("LIQUID_69");
        }
        if (rule70Attempts(liquidityPosition)) {
            problems.add("LIQUID_70");
        }
        if (rule71Amount(liquidityPosition)) {
            problems.add("LIQUID_71");
        }
        if (rule72Priority(liquidityPosition)) {
            problems.add("LIQUID_72");
        }
        if (rule73LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_73");
        }
        if (rule74Score(liquidityPosition)) {
            problems.add("LIQUID_74");
        }
        if (rule75Term(liquidityPosition)) {
            problems.add("LIQUID_75");
        }
        if (rule76FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_76");
        }
        if (rule77RatePercent(liquidityPosition)) {
            problems.add("LIQUID_77");
        }
        if (rule78Attempts(liquidityPosition)) {
            problems.add("LIQUID_78");
        }
        if (rule79Amount(liquidityPosition)) {
            problems.add("LIQUID_79");
        }
        if (rule80Priority(liquidityPosition)) {
            problems.add("LIQUID_80");
        }
        if (rule81LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_81");
        }
        if (rule82Score(liquidityPosition)) {
            problems.add("LIQUID_82");
        }
        if (rule83Term(liquidityPosition)) {
            problems.add("LIQUID_83");
        }
        if (rule84FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_84");
        }
        if (rule85RatePercent(liquidityPosition)) {
            problems.add("LIQUID_85");
        }
        if (rule86Attempts(liquidityPosition)) {
            problems.add("LIQUID_86");
        }
        if (rule87Amount(liquidityPosition)) {
            problems.add("LIQUID_87");
        }
        if (rule88Priority(liquidityPosition)) {
            problems.add("LIQUID_88");
        }
        if (rule89LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_89");
        }
        if (rule90Score(liquidityPosition)) {
            problems.add("LIQUID_90");
        }
        if (rule91Term(liquidityPosition)) {
            problems.add("LIQUID_91");
        }
        if (rule92FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_92");
        }
        if (rule93RatePercent(liquidityPosition)) {
            problems.add("LIQUID_93");
        }
        if (rule94Attempts(liquidityPosition)) {
            problems.add("LIQUID_94");
        }
        if (rule95Amount(liquidityPosition)) {
            problems.add("LIQUID_95");
        }
        if (rule96Priority(liquidityPosition)) {
            problems.add("LIQUID_96");
        }
        if (rule97LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_97");
        }
        return problems;
    }

    /** LIQUID_01: limitAmount >= 25000. */
    boolean rule1LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** LIQUID_02: score < 38. */
    boolean rule2Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 38;
    }

    /** LIQUID_03: term < 10. */
    boolean rule3Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 10;
    }

    /** LIQUID_04: feeAmount > 5000. */
    boolean rule4FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** LIQUID_05: ratePercent > 6.21. */
    boolean rule5RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("6.21")) > 0;
    }

    /** LIQUID_06: attempts < 2. */
    boolean rule6Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 2;
    }

    /** LIQUID_07: amount > 250. */
    boolean rule7Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** LIQUID_08: priority < 9. */
    boolean rule8Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 9;
    }

    /** LIQUID_09: limitAmount >= 2500. */
    boolean rule9LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** LIQUID_10: score < 27. */
    boolean rule10Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 27;
    }

    /** LIQUID_11: term >= 5. */
    boolean rule11Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 5;
    }

    /** LIQUID_12: feeAmount >= 25000. */
    boolean rule12FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** LIQUID_13: ratePercent < 18.48. */
    boolean rule13RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("18.48")) < 0;
    }

    /** LIQUID_14: attempts >= 22. */
    boolean rule14Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 22;
    }

    /** LIQUID_15: amount >= 5000. */
    boolean rule15Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** LIQUID_16: priority >= 26. */
    boolean rule16Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 26;
    }

    /** LIQUID_17: limitAmount < 500. */
    boolean rule17LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** LIQUID_18: score >= 36. */
    boolean rule18Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 36;
    }

    /** LIQUID_19: term < 31. */
    boolean rule19Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 31;
    }

    /** LIQUID_20: feeAmount < 2500. */
    boolean rule20FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** LIQUID_21: ratePercent > 18.5. */
    boolean rule21RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("18.5")) > 0;
    }

    /** LIQUID_22: attempts < 10. */
    boolean rule22Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 10;
    }

    /** LIQUID_23: amount > 500. */
    boolean rule23Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** LIQUID_24: priority >= 38. */
    boolean rule24Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 38;
    }

    /** LIQUID_25: limitAmount >= 250. */
    boolean rule25LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** LIQUID_26: score < 26. */
    boolean rule26Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 26;
    }

    /** LIQUID_27: term >= 5. */
    boolean rule27Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 5;
    }

    /** LIQUID_28: feeAmount > 1000. */
    boolean rule28FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** LIQUID_29: ratePercent < 16.82. */
    boolean rule29RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("16.82")) < 0;
    }

    /** LIQUID_30: attempts > 33. */
    boolean rule30Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() > 33;
    }

    /** LIQUID_31: amount >= 25000. */
    boolean rule31Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** LIQUID_32: priority < 17. */
    boolean rule32Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 17;
    }

    /** LIQUID_33: limitAmount < 2500. */
    boolean rule33LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** LIQUID_34: score > 33. */
    boolean rule34Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 33;
    }

    /** LIQUID_35: term < 5. */
    boolean rule35Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 5;
    }

    /** LIQUID_36: feeAmount >= 5000. */
    boolean rule36FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** LIQUID_37: ratePercent >= 7.21. */
    boolean rule37RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("7.21")) >= 0;
    }

    /** LIQUID_38: attempts < 16. */
    boolean rule38Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 16;
    }

    /** LIQUID_39: amount >= 1000. */
    boolean rule39Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** LIQUID_40: priority >= 7. */
    boolean rule40Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 7;
    }

    /** LIQUID_41: limitAmount < 250. */
    boolean rule41LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** LIQUID_42: score < 24. */
    boolean rule42Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 24;
    }

    /** LIQUID_43: term < 34. */
    boolean rule43Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 34;
    }

    /** LIQUID_44: feeAmount < 1000. */
    boolean rule44FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** LIQUID_45: ratePercent < 27.85. */
    boolean rule45RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("27.85")) < 0;
    }

    /** LIQUID_46: attempts < 31. */
    boolean rule46Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 31;
    }

    /** LIQUID_47: amount < 250. */
    boolean rule47Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** LIQUID_48: priority >= 29. */
    boolean rule48Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 29;
    }

    /** LIQUID_49: limitAmount >= 25000. */
    boolean rule49LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** LIQUID_50: score < 2. */
    boolean rule50Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 2;
    }

    /** LIQUID_51: term > 9. */
    boolean rule51Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 9;
    }

    /** LIQUID_52: feeAmount > 10000. */
    boolean rule52FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LIQUID_53: ratePercent > 23.91. */
    boolean rule53RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("23.91")) > 0;
    }

    /** LIQUID_54: attempts > 30. */
    boolean rule54Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() > 30;
    }

    /** LIQUID_55: amount > 10000. */
    boolean rule55Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LIQUID_56: priority >= 3. */
    boolean rule56Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 3;
    }

    /** LIQUID_57: limitAmount > 500. */
    boolean rule57LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** LIQUID_58: score < 5. */
    boolean rule58Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 5;
    }

    /** LIQUID_59: term >= 33. */
    boolean rule59Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 33;
    }

    /** LIQUID_60: feeAmount < 250. */
    boolean rule60FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** LIQUID_61: ratePercent < 29.19. */
    boolean rule61RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("29.19")) < 0;
    }

    /** LIQUID_62: attempts < 30. */
    boolean rule62Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 30;
    }

    /** LIQUID_63: amount < 5000. */
    boolean rule63Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** LIQUID_64: priority < 8. */
    boolean rule64Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 8;
    }

    /** LIQUID_65: limitAmount >= 10000. */
    boolean rule65LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** LIQUID_66: score < 3. */
    boolean rule66Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 3;
    }

    /** LIQUID_67: term > 12. */
    boolean rule67Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 12;
    }

    /** LIQUID_68: feeAmount >= 2500. */
    boolean rule68FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** LIQUID_69: ratePercent < 24.96. */
    boolean rule69RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("24.96")) < 0;
    }

    /** LIQUID_70: attempts > 31. */
    boolean rule70Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() > 31;
    }

    /** LIQUID_71: amount < 10000. */
    boolean rule71Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** LIQUID_72: priority < 14. */
    boolean rule72Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 14;
    }

    /** LIQUID_73: limitAmount >= 25000. */
    boolean rule73LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** LIQUID_74: score < 29. */
    boolean rule74Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 29;
    }

    /** LIQUID_75: term < 17. */
    boolean rule75Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 17;
    }

    /** LIQUID_76: feeAmount >= 5000. */
    boolean rule76FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** LIQUID_77: ratePercent < 14.06. */
    boolean rule77RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("14.06")) < 0;
    }

    /** LIQUID_78: attempts >= 9. */
    boolean rule78Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 9;
    }

    /** LIQUID_79: amount > 5000. */
    boolean rule79Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** LIQUID_80: priority > 16. */
    boolean rule80Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 16;
    }

    /** LIQUID_81: limitAmount >= 500. */
    boolean rule81LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** LIQUID_82: score < 14. */
    boolean rule82Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 14;
    }

    /** LIQUID_83: term >= 39. */
    boolean rule83Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 39;
    }

    /** LIQUID_84: feeAmount >= 1000. */
    boolean rule84FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** LIQUID_85: ratePercent >= 17.61. */
    boolean rule85RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("17.61")) >= 0;
    }

    /** LIQUID_86: attempts >= 7. */
    boolean rule86Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 7;
    }

    /** LIQUID_87: amount >= 10000. */
    boolean rule87Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** LIQUID_88: priority < 26. */
    boolean rule88Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 26;
    }

    /** LIQUID_89: limitAmount > 500. */
    boolean rule89LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** LIQUID_90: score >= 19. */
    boolean rule90Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 19;
    }

    /** LIQUID_91: term >= 2. */
    boolean rule91Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 2;
    }

    /** LIQUID_92: feeAmount >= 1000. */
    boolean rule92FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** LIQUID_93: ratePercent < 20.59. */
    boolean rule93RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("20.59")) < 0;
    }

    /** LIQUID_94: attempts > 22. */
    boolean rule94Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() > 22;
    }

    /** LIQUID_95: amount > 1000. */
    boolean rule95Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** LIQUID_96: priority < 21. */
    boolean rule96Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 21;
    }

    /** LIQUID_97: limitAmount > 500. */
    boolean rule97LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }
}

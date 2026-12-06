package com.ovenstead.treasury.admin4.service;

import com.ovenstead.treasury.admin4.domain.LiquidityPosition;
import com.ovenstead.treasury.admin4.repository.LiquidityPositionRepository;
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
        if (rule1Term(liquidityPosition)) {
            problems.add("LIQUID_01");
        }
        if (rule2Score(liquidityPosition)) {
            problems.add("LIQUID_02");
        }
        if (rule3LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_03");
        }
        if (rule4Amount(liquidityPosition)) {
            problems.add("LIQUID_04");
        }
        if (rule5Attempts(liquidityPosition)) {
            problems.add("LIQUID_05");
        }
        if (rule6RatePercent(liquidityPosition)) {
            problems.add("LIQUID_06");
        }
        if (rule7FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_07");
        }
        if (rule8Priority(liquidityPosition)) {
            problems.add("LIQUID_08");
        }
        if (rule9Term(liquidityPosition)) {
            problems.add("LIQUID_09");
        }
        if (rule10Score(liquidityPosition)) {
            problems.add("LIQUID_10");
        }
        if (rule11LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_11");
        }
        if (rule12Amount(liquidityPosition)) {
            problems.add("LIQUID_12");
        }
        if (rule13Attempts(liquidityPosition)) {
            problems.add("LIQUID_13");
        }
        if (rule14RatePercent(liquidityPosition)) {
            problems.add("LIQUID_14");
        }
        if (rule15FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_15");
        }
        if (rule16Priority(liquidityPosition)) {
            problems.add("LIQUID_16");
        }
        if (rule17Term(liquidityPosition)) {
            problems.add("LIQUID_17");
        }
        if (rule18Score(liquidityPosition)) {
            problems.add("LIQUID_18");
        }
        if (rule19LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_19");
        }
        if (rule20Amount(liquidityPosition)) {
            problems.add("LIQUID_20");
        }
        if (rule21Attempts(liquidityPosition)) {
            problems.add("LIQUID_21");
        }
        if (rule22RatePercent(liquidityPosition)) {
            problems.add("LIQUID_22");
        }
        if (rule23FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_23");
        }
        if (rule24Priority(liquidityPosition)) {
            problems.add("LIQUID_24");
        }
        if (rule25Term(liquidityPosition)) {
            problems.add("LIQUID_25");
        }
        if (rule26Score(liquidityPosition)) {
            problems.add("LIQUID_26");
        }
        if (rule27LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_27");
        }
        if (rule28Amount(liquidityPosition)) {
            problems.add("LIQUID_28");
        }
        if (rule29Attempts(liquidityPosition)) {
            problems.add("LIQUID_29");
        }
        if (rule30RatePercent(liquidityPosition)) {
            problems.add("LIQUID_30");
        }
        if (rule31FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_31");
        }
        if (rule32Priority(liquidityPosition)) {
            problems.add("LIQUID_32");
        }
        if (rule33Term(liquidityPosition)) {
            problems.add("LIQUID_33");
        }
        if (rule34Score(liquidityPosition)) {
            problems.add("LIQUID_34");
        }
        if (rule35LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_35");
        }
        if (rule36Amount(liquidityPosition)) {
            problems.add("LIQUID_36");
        }
        if (rule37Attempts(liquidityPosition)) {
            problems.add("LIQUID_37");
        }
        if (rule38RatePercent(liquidityPosition)) {
            problems.add("LIQUID_38");
        }
        if (rule39FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_39");
        }
        if (rule40Priority(liquidityPosition)) {
            problems.add("LIQUID_40");
        }
        if (rule41Term(liquidityPosition)) {
            problems.add("LIQUID_41");
        }
        if (rule42Score(liquidityPosition)) {
            problems.add("LIQUID_42");
        }
        if (rule43LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_43");
        }
        if (rule44Amount(liquidityPosition)) {
            problems.add("LIQUID_44");
        }
        if (rule45Attempts(liquidityPosition)) {
            problems.add("LIQUID_45");
        }
        if (rule46RatePercent(liquidityPosition)) {
            problems.add("LIQUID_46");
        }
        if (rule47FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_47");
        }
        if (rule48Priority(liquidityPosition)) {
            problems.add("LIQUID_48");
        }
        if (rule49Term(liquidityPosition)) {
            problems.add("LIQUID_49");
        }
        if (rule50Score(liquidityPosition)) {
            problems.add("LIQUID_50");
        }
        if (rule51LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_51");
        }
        if (rule52Amount(liquidityPosition)) {
            problems.add("LIQUID_52");
        }
        if (rule53Attempts(liquidityPosition)) {
            problems.add("LIQUID_53");
        }
        if (rule54RatePercent(liquidityPosition)) {
            problems.add("LIQUID_54");
        }
        if (rule55FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_55");
        }
        if (rule56Priority(liquidityPosition)) {
            problems.add("LIQUID_56");
        }
        if (rule57Term(liquidityPosition)) {
            problems.add("LIQUID_57");
        }
        if (rule58Score(liquidityPosition)) {
            problems.add("LIQUID_58");
        }
        if (rule59LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_59");
        }
        if (rule60Amount(liquidityPosition)) {
            problems.add("LIQUID_60");
        }
        if (rule61Attempts(liquidityPosition)) {
            problems.add("LIQUID_61");
        }
        if (rule62RatePercent(liquidityPosition)) {
            problems.add("LIQUID_62");
        }
        if (rule63FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_63");
        }
        if (rule64Priority(liquidityPosition)) {
            problems.add("LIQUID_64");
        }
        if (rule65Term(liquidityPosition)) {
            problems.add("LIQUID_65");
        }
        if (rule66Score(liquidityPosition)) {
            problems.add("LIQUID_66");
        }
        if (rule67LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_67");
        }
        if (rule68Amount(liquidityPosition)) {
            problems.add("LIQUID_68");
        }
        if (rule69Attempts(liquidityPosition)) {
            problems.add("LIQUID_69");
        }
        if (rule70RatePercent(liquidityPosition)) {
            problems.add("LIQUID_70");
        }
        if (rule71FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_71");
        }
        if (rule72Priority(liquidityPosition)) {
            problems.add("LIQUID_72");
        }
        if (rule73Term(liquidityPosition)) {
            problems.add("LIQUID_73");
        }
        if (rule74Score(liquidityPosition)) {
            problems.add("LIQUID_74");
        }
        if (rule75LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_75");
        }
        if (rule76Amount(liquidityPosition)) {
            problems.add("LIQUID_76");
        }
        if (rule77Attempts(liquidityPosition)) {
            problems.add("LIQUID_77");
        }
        if (rule78RatePercent(liquidityPosition)) {
            problems.add("LIQUID_78");
        }
        if (rule79FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_79");
        }
        if (rule80Priority(liquidityPosition)) {
            problems.add("LIQUID_80");
        }
        if (rule81Term(liquidityPosition)) {
            problems.add("LIQUID_81");
        }
        if (rule82Score(liquidityPosition)) {
            problems.add("LIQUID_82");
        }
        if (rule83LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_83");
        }
        if (rule84Amount(liquidityPosition)) {
            problems.add("LIQUID_84");
        }
        if (rule85Attempts(liquidityPosition)) {
            problems.add("LIQUID_85");
        }
        if (rule86RatePercent(liquidityPosition)) {
            problems.add("LIQUID_86");
        }
        if (rule87FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_87");
        }
        if (rule88Priority(liquidityPosition)) {
            problems.add("LIQUID_88");
        }
        if (rule89Term(liquidityPosition)) {
            problems.add("LIQUID_89");
        }
        if (rule90Score(liquidityPosition)) {
            problems.add("LIQUID_90");
        }
        if (rule91LimitAmount(liquidityPosition)) {
            problems.add("LIQUID_91");
        }
        if (rule92Amount(liquidityPosition)) {
            problems.add("LIQUID_92");
        }
        if (rule93Attempts(liquidityPosition)) {
            problems.add("LIQUID_93");
        }
        if (rule94RatePercent(liquidityPosition)) {
            problems.add("LIQUID_94");
        }
        if (rule95FeeAmount(liquidityPosition)) {
            problems.add("LIQUID_95");
        }
        if (rule96Priority(liquidityPosition)) {
            problems.add("LIQUID_96");
        }
        if (rule97Term(liquidityPosition)) {
            problems.add("LIQUID_97");
        }
        return problems;
    }

    /** LIQUID_01: term < 33. */
    boolean rule1Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 33;
    }

    /** LIQUID_02: score > 19. */
    boolean rule2Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 19;
    }

    /** LIQUID_03: limitAmount >= 1000. */
    boolean rule3LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** LIQUID_04: amount >= 500. */
    boolean rule4Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** LIQUID_05: attempts >= 28. */
    boolean rule5Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 28;
    }

    /** LIQUID_06: ratePercent >= 6.42. */
    boolean rule6RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("6.42")) >= 0;
    }

    /** LIQUID_07: feeAmount > 10000. */
    boolean rule7FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LIQUID_08: priority < 37. */
    boolean rule8Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 37;
    }

    /** LIQUID_09: term > 20. */
    boolean rule9Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 20;
    }

    /** LIQUID_10: score >= 8. */
    boolean rule10Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 8;
    }

    /** LIQUID_11: limitAmount > 500. */
    boolean rule11LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** LIQUID_12: amount > 5000. */
    boolean rule12Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** LIQUID_13: attempts > 8. */
    boolean rule13Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() > 8;
    }

    /** LIQUID_14: ratePercent > 21.27. */
    boolean rule14RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("21.27")) > 0;
    }

    /** LIQUID_15: feeAmount < 1000. */
    boolean rule15FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** LIQUID_16: priority >= 12. */
    boolean rule16Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 12;
    }

    /** LIQUID_17: term < 14. */
    boolean rule17Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 14;
    }

    /** LIQUID_18: score < 38. */
    boolean rule18Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 38;
    }

    /** LIQUID_19: limitAmount > 25000. */
    boolean rule19LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** LIQUID_20: amount < 2500. */
    boolean rule20Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** LIQUID_21: attempts < 38. */
    boolean rule21Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 38;
    }

    /** LIQUID_22: ratePercent >= 26.53. */
    boolean rule22RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("26.53")) >= 0;
    }

    /** LIQUID_23: feeAmount < 250. */
    boolean rule23FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** LIQUID_24: priority >= 19. */
    boolean rule24Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 19;
    }

    /** LIQUID_25: term > 9. */
    boolean rule25Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 9;
    }

    /** LIQUID_26: score < 27. */
    boolean rule26Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 27;
    }

    /** LIQUID_27: limitAmount < 5000. */
    boolean rule27LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** LIQUID_28: amount >= 500. */
    boolean rule28Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** LIQUID_29: attempts < 14. */
    boolean rule29Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 14;
    }

    /** LIQUID_30: ratePercent < 14.64. */
    boolean rule30RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("14.64")) < 0;
    }

    /** LIQUID_31: feeAmount < 1000. */
    boolean rule31FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** LIQUID_32: priority > 10. */
    boolean rule32Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 10;
    }

    /** LIQUID_33: term < 16. */
    boolean rule33Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 16;
    }

    /** LIQUID_34: score > 12. */
    boolean rule34Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 12;
    }

    /** LIQUID_35: limitAmount < 250. */
    boolean rule35LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** LIQUID_36: amount < 10000. */
    boolean rule36Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** LIQUID_37: attempts >= 26. */
    boolean rule37Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 26;
    }

    /** LIQUID_38: ratePercent > 17.98. */
    boolean rule38RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("17.98")) > 0;
    }

    /** LIQUID_39: feeAmount > 1000. */
    boolean rule39FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** LIQUID_40: priority >= 15. */
    boolean rule40Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 15;
    }

    /** LIQUID_41: term < 12. */
    boolean rule41Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 12;
    }

    /** LIQUID_42: score > 15. */
    boolean rule42Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 15;
    }

    /** LIQUID_43: limitAmount > 250. */
    boolean rule43LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** LIQUID_44: amount > 500. */
    boolean rule44Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** LIQUID_45: attempts > 18. */
    boolean rule45Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() > 18;
    }

    /** LIQUID_46: ratePercent >= 12.39. */
    boolean rule46RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("12.39")) >= 0;
    }

    /** LIQUID_47: feeAmount < 5000. */
    boolean rule47FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** LIQUID_48: priority >= 40. */
    boolean rule48Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 40;
    }

    /** LIQUID_49: term > 40. */
    boolean rule49Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 40;
    }

    /** LIQUID_50: score >= 15. */
    boolean rule50Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 15;
    }

    /** LIQUID_51: limitAmount > 5000. */
    boolean rule51LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** LIQUID_52: amount > 10000. */
    boolean rule52Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** LIQUID_53: attempts < 33. */
    boolean rule53Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 33;
    }

    /** LIQUID_54: ratePercent >= 10.59. */
    boolean rule54RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("10.59")) >= 0;
    }

    /** LIQUID_55: feeAmount < 25000. */
    boolean rule55FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** LIQUID_56: priority > 13. */
    boolean rule56Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 13;
    }

    /** LIQUID_57: term > 9. */
    boolean rule57Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 9;
    }

    /** LIQUID_58: score > 39. */
    boolean rule58Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 39;
    }

    /** LIQUID_59: limitAmount < 5000. */
    boolean rule59LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** LIQUID_60: amount < 2500. */
    boolean rule60Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** LIQUID_61: attempts >= 23. */
    boolean rule61Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 23;
    }

    /** LIQUID_62: ratePercent > 12.12. */
    boolean rule62RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("12.12")) > 0;
    }

    /** LIQUID_63: feeAmount < 1000. */
    boolean rule63FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** LIQUID_64: priority > 20. */
    boolean rule64Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 20;
    }

    /** LIQUID_65: term < 39. */
    boolean rule65Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() < 39;
    }

    /** LIQUID_66: score < 23. */
    boolean rule66Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 23;
    }

    /** LIQUID_67: limitAmount < 25000. */
    boolean rule67LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** LIQUID_68: amount >= 1000. */
    boolean rule68Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** LIQUID_69: attempts >= 29. */
    boolean rule69Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 29;
    }

    /** LIQUID_70: ratePercent >= 11.09. */
    boolean rule70RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("11.09")) >= 0;
    }

    /** LIQUID_71: feeAmount > 250. */
    boolean rule71FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** LIQUID_72: priority >= 6. */
    boolean rule72Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 6;
    }

    /** LIQUID_73: term > 2. */
    boolean rule73Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() > 2;
    }

    /** LIQUID_74: score < 6. */
    boolean rule74Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() < 6;
    }

    /** LIQUID_75: limitAmount < 500. */
    boolean rule75LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** LIQUID_76: amount > 500. */
    boolean rule76Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** LIQUID_77: attempts < 29. */
    boolean rule77Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() < 29;
    }

    /** LIQUID_78: ratePercent >= 9.96. */
    boolean rule78RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("9.96")) >= 0;
    }

    /** LIQUID_79: feeAmount < 250. */
    boolean rule79FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** LIQUID_80: priority >= 15. */
    boolean rule80Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() >= 15;
    }

    /** LIQUID_81: term >= 39. */
    boolean rule81Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 39;
    }

    /** LIQUID_82: score > 16. */
    boolean rule82Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() > 16;
    }

    /** LIQUID_83: limitAmount > 2500. */
    boolean rule83LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** LIQUID_84: amount > 5000. */
    boolean rule84Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** LIQUID_85: attempts >= 33. */
    boolean rule85Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 33;
    }

    /** LIQUID_86: ratePercent < 3.68. */
    boolean rule86RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("3.68")) < 0;
    }

    /** LIQUID_87: feeAmount > 25000. */
    boolean rule87FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** LIQUID_88: priority < 29. */
    boolean rule88Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() < 29;
    }

    /** LIQUID_89: term >= 26. */
    boolean rule89Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 26;
    }

    /** LIQUID_90: score >= 17. */
    boolean rule90Score(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getScore() >= 17;
    }

    /** LIQUID_91: limitAmount > 500. */
    boolean rule91LimitAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getLimitAmount() != null && liquidityPosition.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** LIQUID_92: amount >= 5000. */
    boolean rule92Amount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAmount() != null && liquidityPosition.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** LIQUID_93: attempts >= 30. */
    boolean rule93Attempts(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getAttempts() >= 30;
    }

    /** LIQUID_94: ratePercent >= 1.9. */
    boolean rule94RatePercent(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getRatePercent() != null && liquidityPosition.getRatePercent().compareTo(new BigDecimal("1.9")) >= 0;
    }

    /** LIQUID_95: feeAmount < 25000. */
    boolean rule95FeeAmount(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getFeeAmount() != null && liquidityPosition.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** LIQUID_96: priority > 20. */
    boolean rule96Priority(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getPriority() > 20;
    }

    /** LIQUID_97: term >= 38. */
    boolean rule97Term(LiquidityPosition liquidityPosition) {
        return liquidityPosition.getTerm() >= 38;
    }
}

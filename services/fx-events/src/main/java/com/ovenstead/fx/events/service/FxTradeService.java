package com.ovenstead.fx.events.service;

import com.ovenstead.fx.events.domain.FxTrade;
import com.ovenstead.fx.events.repository.FxTradeRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for FxTrade. Thresholds agreed with the fx product owner. */
public class FxTradeService {

    private final FxTradeRepository repository;

    public FxTradeService(FxTradeRepository repository) {
        this.repository = repository;
    }

    public FxTrade create(FxTrade fxTrade) {
        List<String> problems = validate(fxTrade);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(fxTrade);
    }

    public List<String> validate(FxTrade fxTrade) {
        List<String> problems = new ArrayList<>();
        if (rule1Term(fxTrade)) {
            problems.add("FX_TRA_01");
        }
        if (rule2Score(fxTrade)) {
            problems.add("FX_TRA_02");
        }
        if (rule3Priority(fxTrade)) {
            problems.add("FX_TRA_03");
        }
        if (rule4Attempts(fxTrade)) {
            problems.add("FX_TRA_04");
        }
        if (rule5RatePercent(fxTrade)) {
            problems.add("FX_TRA_05");
        }
        if (rule6FeeAmount(fxTrade)) {
            problems.add("FX_TRA_06");
        }
        if (rule7Amount(fxTrade)) {
            problems.add("FX_TRA_07");
        }
        if (rule8LimitAmount(fxTrade)) {
            problems.add("FX_TRA_08");
        }
        if (rule9Term(fxTrade)) {
            problems.add("FX_TRA_09");
        }
        if (rule10Score(fxTrade)) {
            problems.add("FX_TRA_10");
        }
        if (rule11Priority(fxTrade)) {
            problems.add("FX_TRA_11");
        }
        if (rule12Attempts(fxTrade)) {
            problems.add("FX_TRA_12");
        }
        if (rule13RatePercent(fxTrade)) {
            problems.add("FX_TRA_13");
        }
        if (rule14FeeAmount(fxTrade)) {
            problems.add("FX_TRA_14");
        }
        if (rule15Amount(fxTrade)) {
            problems.add("FX_TRA_15");
        }
        if (rule16LimitAmount(fxTrade)) {
            problems.add("FX_TRA_16");
        }
        if (rule17Term(fxTrade)) {
            problems.add("FX_TRA_17");
        }
        if (rule18Score(fxTrade)) {
            problems.add("FX_TRA_18");
        }
        if (rule19Priority(fxTrade)) {
            problems.add("FX_TRA_19");
        }
        if (rule20Attempts(fxTrade)) {
            problems.add("FX_TRA_20");
        }
        if (rule21RatePercent(fxTrade)) {
            problems.add("FX_TRA_21");
        }
        if (rule22FeeAmount(fxTrade)) {
            problems.add("FX_TRA_22");
        }
        if (rule23Amount(fxTrade)) {
            problems.add("FX_TRA_23");
        }
        if (rule24LimitAmount(fxTrade)) {
            problems.add("FX_TRA_24");
        }
        if (rule25Term(fxTrade)) {
            problems.add("FX_TRA_25");
        }
        if (rule26Score(fxTrade)) {
            problems.add("FX_TRA_26");
        }
        if (rule27Priority(fxTrade)) {
            problems.add("FX_TRA_27");
        }
        if (rule28Attempts(fxTrade)) {
            problems.add("FX_TRA_28");
        }
        if (rule29RatePercent(fxTrade)) {
            problems.add("FX_TRA_29");
        }
        if (rule30FeeAmount(fxTrade)) {
            problems.add("FX_TRA_30");
        }
        if (rule31Amount(fxTrade)) {
            problems.add("FX_TRA_31");
        }
        if (rule32LimitAmount(fxTrade)) {
            problems.add("FX_TRA_32");
        }
        if (rule33Term(fxTrade)) {
            problems.add("FX_TRA_33");
        }
        if (rule34Score(fxTrade)) {
            problems.add("FX_TRA_34");
        }
        if (rule35Priority(fxTrade)) {
            problems.add("FX_TRA_35");
        }
        if (rule36Attempts(fxTrade)) {
            problems.add("FX_TRA_36");
        }
        if (rule37RatePercent(fxTrade)) {
            problems.add("FX_TRA_37");
        }
        if (rule38FeeAmount(fxTrade)) {
            problems.add("FX_TRA_38");
        }
        if (rule39Amount(fxTrade)) {
            problems.add("FX_TRA_39");
        }
        if (rule40LimitAmount(fxTrade)) {
            problems.add("FX_TRA_40");
        }
        if (rule41Term(fxTrade)) {
            problems.add("FX_TRA_41");
        }
        if (rule42Score(fxTrade)) {
            problems.add("FX_TRA_42");
        }
        if (rule43Priority(fxTrade)) {
            problems.add("FX_TRA_43");
        }
        if (rule44Attempts(fxTrade)) {
            problems.add("FX_TRA_44");
        }
        if (rule45RatePercent(fxTrade)) {
            problems.add("FX_TRA_45");
        }
        if (rule46FeeAmount(fxTrade)) {
            problems.add("FX_TRA_46");
        }
        if (rule47Amount(fxTrade)) {
            problems.add("FX_TRA_47");
        }
        if (rule48LimitAmount(fxTrade)) {
            problems.add("FX_TRA_48");
        }
        if (rule49Term(fxTrade)) {
            problems.add("FX_TRA_49");
        }
        if (rule50Score(fxTrade)) {
            problems.add("FX_TRA_50");
        }
        if (rule51Priority(fxTrade)) {
            problems.add("FX_TRA_51");
        }
        if (rule52Attempts(fxTrade)) {
            problems.add("FX_TRA_52");
        }
        if (rule53RatePercent(fxTrade)) {
            problems.add("FX_TRA_53");
        }
        if (rule54FeeAmount(fxTrade)) {
            problems.add("FX_TRA_54");
        }
        if (rule55Amount(fxTrade)) {
            problems.add("FX_TRA_55");
        }
        if (rule56LimitAmount(fxTrade)) {
            problems.add("FX_TRA_56");
        }
        if (rule57Term(fxTrade)) {
            problems.add("FX_TRA_57");
        }
        if (rule58Score(fxTrade)) {
            problems.add("FX_TRA_58");
        }
        if (rule59Priority(fxTrade)) {
            problems.add("FX_TRA_59");
        }
        if (rule60Attempts(fxTrade)) {
            problems.add("FX_TRA_60");
        }
        if (rule61RatePercent(fxTrade)) {
            problems.add("FX_TRA_61");
        }
        if (rule62FeeAmount(fxTrade)) {
            problems.add("FX_TRA_62");
        }
        if (rule63Amount(fxTrade)) {
            problems.add("FX_TRA_63");
        }
        if (rule64LimitAmount(fxTrade)) {
            problems.add("FX_TRA_64");
        }
        if (rule65Term(fxTrade)) {
            problems.add("FX_TRA_65");
        }
        if (rule66Score(fxTrade)) {
            problems.add("FX_TRA_66");
        }
        if (rule67Priority(fxTrade)) {
            problems.add("FX_TRA_67");
        }
        if (rule68Attempts(fxTrade)) {
            problems.add("FX_TRA_68");
        }
        if (rule69RatePercent(fxTrade)) {
            problems.add("FX_TRA_69");
        }
        if (rule70FeeAmount(fxTrade)) {
            problems.add("FX_TRA_70");
        }
        if (rule71Amount(fxTrade)) {
            problems.add("FX_TRA_71");
        }
        if (rule72LimitAmount(fxTrade)) {
            problems.add("FX_TRA_72");
        }
        if (rule73Term(fxTrade)) {
            problems.add("FX_TRA_73");
        }
        if (rule74Score(fxTrade)) {
            problems.add("FX_TRA_74");
        }
        if (rule75Priority(fxTrade)) {
            problems.add("FX_TRA_75");
        }
        if (rule76Attempts(fxTrade)) {
            problems.add("FX_TRA_76");
        }
        if (rule77RatePercent(fxTrade)) {
            problems.add("FX_TRA_77");
        }
        if (rule78FeeAmount(fxTrade)) {
            problems.add("FX_TRA_78");
        }
        if (rule79Amount(fxTrade)) {
            problems.add("FX_TRA_79");
        }
        if (rule80LimitAmount(fxTrade)) {
            problems.add("FX_TRA_80");
        }
        if (rule81Term(fxTrade)) {
            problems.add("FX_TRA_81");
        }
        if (rule82Score(fxTrade)) {
            problems.add("FX_TRA_82");
        }
        if (rule83Priority(fxTrade)) {
            problems.add("FX_TRA_83");
        }
        if (rule84Attempts(fxTrade)) {
            problems.add("FX_TRA_84");
        }
        if (rule85RatePercent(fxTrade)) {
            problems.add("FX_TRA_85");
        }
        if (rule86FeeAmount(fxTrade)) {
            problems.add("FX_TRA_86");
        }
        if (rule87Amount(fxTrade)) {
            problems.add("FX_TRA_87");
        }
        if (rule88LimitAmount(fxTrade)) {
            problems.add("FX_TRA_88");
        }
        if (rule89Term(fxTrade)) {
            problems.add("FX_TRA_89");
        }
        if (rule90Score(fxTrade)) {
            problems.add("FX_TRA_90");
        }
        if (rule91Priority(fxTrade)) {
            problems.add("FX_TRA_91");
        }
        if (rule92Attempts(fxTrade)) {
            problems.add("FX_TRA_92");
        }
        if (rule93RatePercent(fxTrade)) {
            problems.add("FX_TRA_93");
        }
        if (rule94FeeAmount(fxTrade)) {
            problems.add("FX_TRA_94");
        }
        if (rule95Amount(fxTrade)) {
            problems.add("FX_TRA_95");
        }
        if (rule96LimitAmount(fxTrade)) {
            problems.add("FX_TRA_96");
        }
        if (rule97Term(fxTrade)) {
            problems.add("FX_TRA_97");
        }
        if (rule98Score(fxTrade)) {
            problems.add("FX_TRA_98");
        }
        return problems;
    }

    /** FX_TRA_01: term >= 17. */
    boolean rule1Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 17;
    }

    /** FX_TRA_02: score < 19. */
    boolean rule2Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 19;
    }

    /** FX_TRA_03: priority < 31. */
    boolean rule3Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 31;
    }

    /** FX_TRA_04: attempts >= 36. */
    boolean rule4Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 36;
    }

    /** FX_TRA_05: ratePercent >= 0.59. */
    boolean rule5RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("0.59")) >= 0;
    }

    /** FX_TRA_06: feeAmount >= 10000. */
    boolean rule6FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** FX_TRA_07: amount > 1000. */
    boolean rule7Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_TRA_08: limitAmount > 10000. */
    boolean rule8LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_TRA_09: term >= 32. */
    boolean rule9Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 32;
    }

    /** FX_TRA_10: score > 7. */
    boolean rule10Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 7;
    }

    /** FX_TRA_11: priority >= 34. */
    boolean rule11Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() >= 34;
    }

    /** FX_TRA_12: attempts < 19. */
    boolean rule12Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 19;
    }

    /** FX_TRA_13: ratePercent > 16.06. */
    boolean rule13RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("16.06")) > 0;
    }

    /** FX_TRA_14: feeAmount >= 1000. */
    boolean rule14FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** FX_TRA_15: amount < 25000. */
    boolean rule15Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** FX_TRA_16: limitAmount < 1000. */
    boolean rule16LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** FX_TRA_17: term < 37. */
    boolean rule17Term(FxTrade fxTrade) {
        return fxTrade.getTerm() < 37;
    }

    /** FX_TRA_18: score > 28. */
    boolean rule18Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 28;
    }

    /** FX_TRA_19: priority > 3. */
    boolean rule19Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() > 3;
    }

    /** FX_TRA_20: attempts < 11. */
    boolean rule20Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 11;
    }

    /** FX_TRA_21: ratePercent < 20.89. */
    boolean rule21RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("20.89")) < 0;
    }

    /** FX_TRA_22: feeAmount > 1000. */
    boolean rule22FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_TRA_23: amount < 10000. */
    boolean rule23Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_TRA_24: limitAmount >= 500. */
    boolean rule24LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** FX_TRA_25: term < 13. */
    boolean rule25Term(FxTrade fxTrade) {
        return fxTrade.getTerm() < 13;
    }

    /** FX_TRA_26: score < 35. */
    boolean rule26Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 35;
    }

    /** FX_TRA_27: priority >= 16. */
    boolean rule27Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() >= 16;
    }

    /** FX_TRA_28: attempts < 12. */
    boolean rule28Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 12;
    }

    /** FX_TRA_29: ratePercent > 11.11. */
    boolean rule29RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("11.11")) > 0;
    }

    /** FX_TRA_30: feeAmount > 25000. */
    boolean rule30FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** FX_TRA_31: amount < 1000. */
    boolean rule31Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** FX_TRA_32: limitAmount >= 500. */
    boolean rule32LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** FX_TRA_33: term > 31. */
    boolean rule33Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 31;
    }

    /** FX_TRA_34: score > 21. */
    boolean rule34Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 21;
    }

    /** FX_TRA_35: priority > 8. */
    boolean rule35Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() > 8;
    }

    /** FX_TRA_36: attempts < 5. */
    boolean rule36Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 5;
    }

    /** FX_TRA_37: ratePercent < 11.68. */
    boolean rule37RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("11.68")) < 0;
    }

    /** FX_TRA_38: feeAmount > 25000. */
    boolean rule38FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** FX_TRA_39: amount > 5000. */
    boolean rule39Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** FX_TRA_40: limitAmount >= 250. */
    boolean rule40LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** FX_TRA_41: term < 29. */
    boolean rule41Term(FxTrade fxTrade) {
        return fxTrade.getTerm() < 29;
    }

    /** FX_TRA_42: score >= 13. */
    boolean rule42Score(FxTrade fxTrade) {
        return fxTrade.getScore() >= 13;
    }

    /** FX_TRA_43: priority < 18. */
    boolean rule43Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 18;
    }

    /** FX_TRA_44: attempts > 31. */
    boolean rule44Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 31;
    }

    /** FX_TRA_45: ratePercent >= 16.32. */
    boolean rule45RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("16.32")) >= 0;
    }

    /** FX_TRA_46: feeAmount >= 250. */
    boolean rule46FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** FX_TRA_47: amount >= 5000. */
    boolean rule47Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** FX_TRA_48: limitAmount >= 250. */
    boolean rule48LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** FX_TRA_49: term > 35. */
    boolean rule49Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 35;
    }

    /** FX_TRA_50: score < 10. */
    boolean rule50Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 10;
    }

    /** FX_TRA_51: priority >= 2. */
    boolean rule51Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() >= 2;
    }

    /** FX_TRA_52: attempts < 21. */
    boolean rule52Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 21;
    }

    /** FX_TRA_53: ratePercent >= 2.12. */
    boolean rule53RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("2.12")) >= 0;
    }

    /** FX_TRA_54: feeAmount >= 1000. */
    boolean rule54FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** FX_TRA_55: amount < 5000. */
    boolean rule55Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** FX_TRA_56: limitAmount > 1000. */
    boolean rule56LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_TRA_57: term < 6. */
    boolean rule57Term(FxTrade fxTrade) {
        return fxTrade.getTerm() < 6;
    }

    /** FX_TRA_58: score > 8. */
    boolean rule58Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 8;
    }

    /** FX_TRA_59: priority < 9. */
    boolean rule59Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 9;
    }

    /** FX_TRA_60: attempts < 2. */
    boolean rule60Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 2;
    }

    /** FX_TRA_61: ratePercent < 4.68. */
    boolean rule61RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("4.68")) < 0;
    }

    /** FX_TRA_62: feeAmount > 1000. */
    boolean rule62FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_TRA_63: amount > 25000. */
    boolean rule63Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** FX_TRA_64: limitAmount < 500. */
    boolean rule64LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_TRA_65: term >= 5. */
    boolean rule65Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 5;
    }

    /** FX_TRA_66: score < 8. */
    boolean rule66Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 8;
    }

    /** FX_TRA_67: priority >= 17. */
    boolean rule67Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() >= 17;
    }

    /** FX_TRA_68: attempts < 11. */
    boolean rule68Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 11;
    }

    /** FX_TRA_69: ratePercent < 22.22. */
    boolean rule69RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("22.22")) < 0;
    }

    /** FX_TRA_70: feeAmount >= 5000. */
    boolean rule70FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** FX_TRA_71: amount > 1000. */
    boolean rule71Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_TRA_72: limitAmount < 25000. */
    boolean rule72LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** FX_TRA_73: term >= 19. */
    boolean rule73Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 19;
    }

    /** FX_TRA_74: score > 33. */
    boolean rule74Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 33;
    }

    /** FX_TRA_75: priority > 15. */
    boolean rule75Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() > 15;
    }

    /** FX_TRA_76: attempts < 7. */
    boolean rule76Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 7;
    }

    /** FX_TRA_77: ratePercent >= 4.35. */
    boolean rule77RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("4.35")) >= 0;
    }

    /** FX_TRA_78: feeAmount < 25000. */
    boolean rule78FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** FX_TRA_79: amount >= 10000. */
    boolean rule79Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** FX_TRA_80: limitAmount > 25000. */
    boolean rule80LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** FX_TRA_81: term > 26. */
    boolean rule81Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 26;
    }

    /** FX_TRA_82: score < 20. */
    boolean rule82Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 20;
    }

    /** FX_TRA_83: priority > 28. */
    boolean rule83Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() > 28;
    }

    /** FX_TRA_84: attempts > 38. */
    boolean rule84Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 38;
    }

    /** FX_TRA_85: ratePercent < 15.87. */
    boolean rule85RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("15.87")) < 0;
    }

    /** FX_TRA_86: feeAmount < 250. */
    boolean rule86FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** FX_TRA_87: amount > 5000. */
    boolean rule87Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** FX_TRA_88: limitAmount > 10000. */
    boolean rule88LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_TRA_89: term > 40. */
    boolean rule89Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 40;
    }

    /** FX_TRA_90: score >= 30. */
    boolean rule90Score(FxTrade fxTrade) {
        return fxTrade.getScore() >= 30;
    }

    /** FX_TRA_91: priority >= 40. */
    boolean rule91Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() >= 40;
    }

    /** FX_TRA_92: attempts > 11. */
    boolean rule92Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 11;
    }

    /** FX_TRA_93: ratePercent >= 15.56. */
    boolean rule93RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("15.56")) >= 0;
    }

    /** FX_TRA_94: feeAmount > 2500. */
    boolean rule94FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** FX_TRA_95: amount > 25000. */
    boolean rule95Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** FX_TRA_96: limitAmount > 250. */
    boolean rule96LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** FX_TRA_97: term > 4. */
    boolean rule97Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 4;
    }

    /** FX_TRA_98: score >= 31. */
    boolean rule98Score(FxTrade fxTrade) {
        return fxTrade.getScore() >= 31;
    }
}

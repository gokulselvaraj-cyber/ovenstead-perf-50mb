package com.ovenstead.fx.rules.service;

import com.ovenstead.fx.rules.domain.FxTrade;
import com.ovenstead.fx.rules.repository.FxTradeRepository;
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
        if (rule2FeeAmount(fxTrade)) {
            problems.add("FX_TRA_02");
        }
        if (rule3Score(fxTrade)) {
            problems.add("FX_TRA_03");
        }
        if (rule4Priority(fxTrade)) {
            problems.add("FX_TRA_04");
        }
        if (rule5Attempts(fxTrade)) {
            problems.add("FX_TRA_05");
        }
        if (rule6LimitAmount(fxTrade)) {
            problems.add("FX_TRA_06");
        }
        if (rule7RatePercent(fxTrade)) {
            problems.add("FX_TRA_07");
        }
        if (rule8Amount(fxTrade)) {
            problems.add("FX_TRA_08");
        }
        if (rule9Term(fxTrade)) {
            problems.add("FX_TRA_09");
        }
        if (rule10FeeAmount(fxTrade)) {
            problems.add("FX_TRA_10");
        }
        if (rule11Score(fxTrade)) {
            problems.add("FX_TRA_11");
        }
        if (rule12Priority(fxTrade)) {
            problems.add("FX_TRA_12");
        }
        if (rule13Attempts(fxTrade)) {
            problems.add("FX_TRA_13");
        }
        if (rule14LimitAmount(fxTrade)) {
            problems.add("FX_TRA_14");
        }
        if (rule15RatePercent(fxTrade)) {
            problems.add("FX_TRA_15");
        }
        if (rule16Amount(fxTrade)) {
            problems.add("FX_TRA_16");
        }
        if (rule17Term(fxTrade)) {
            problems.add("FX_TRA_17");
        }
        if (rule18FeeAmount(fxTrade)) {
            problems.add("FX_TRA_18");
        }
        if (rule19Score(fxTrade)) {
            problems.add("FX_TRA_19");
        }
        if (rule20Priority(fxTrade)) {
            problems.add("FX_TRA_20");
        }
        if (rule21Attempts(fxTrade)) {
            problems.add("FX_TRA_21");
        }
        if (rule22LimitAmount(fxTrade)) {
            problems.add("FX_TRA_22");
        }
        if (rule23RatePercent(fxTrade)) {
            problems.add("FX_TRA_23");
        }
        if (rule24Amount(fxTrade)) {
            problems.add("FX_TRA_24");
        }
        if (rule25Term(fxTrade)) {
            problems.add("FX_TRA_25");
        }
        if (rule26FeeAmount(fxTrade)) {
            problems.add("FX_TRA_26");
        }
        if (rule27Score(fxTrade)) {
            problems.add("FX_TRA_27");
        }
        if (rule28Priority(fxTrade)) {
            problems.add("FX_TRA_28");
        }
        if (rule29Attempts(fxTrade)) {
            problems.add("FX_TRA_29");
        }
        if (rule30LimitAmount(fxTrade)) {
            problems.add("FX_TRA_30");
        }
        if (rule31RatePercent(fxTrade)) {
            problems.add("FX_TRA_31");
        }
        if (rule32Amount(fxTrade)) {
            problems.add("FX_TRA_32");
        }
        if (rule33Term(fxTrade)) {
            problems.add("FX_TRA_33");
        }
        if (rule34FeeAmount(fxTrade)) {
            problems.add("FX_TRA_34");
        }
        if (rule35Score(fxTrade)) {
            problems.add("FX_TRA_35");
        }
        if (rule36Priority(fxTrade)) {
            problems.add("FX_TRA_36");
        }
        if (rule37Attempts(fxTrade)) {
            problems.add("FX_TRA_37");
        }
        if (rule38LimitAmount(fxTrade)) {
            problems.add("FX_TRA_38");
        }
        if (rule39RatePercent(fxTrade)) {
            problems.add("FX_TRA_39");
        }
        if (rule40Amount(fxTrade)) {
            problems.add("FX_TRA_40");
        }
        if (rule41Term(fxTrade)) {
            problems.add("FX_TRA_41");
        }
        if (rule42FeeAmount(fxTrade)) {
            problems.add("FX_TRA_42");
        }
        if (rule43Score(fxTrade)) {
            problems.add("FX_TRA_43");
        }
        if (rule44Priority(fxTrade)) {
            problems.add("FX_TRA_44");
        }
        if (rule45Attempts(fxTrade)) {
            problems.add("FX_TRA_45");
        }
        if (rule46LimitAmount(fxTrade)) {
            problems.add("FX_TRA_46");
        }
        if (rule47RatePercent(fxTrade)) {
            problems.add("FX_TRA_47");
        }
        if (rule48Amount(fxTrade)) {
            problems.add("FX_TRA_48");
        }
        if (rule49Term(fxTrade)) {
            problems.add("FX_TRA_49");
        }
        if (rule50FeeAmount(fxTrade)) {
            problems.add("FX_TRA_50");
        }
        if (rule51Score(fxTrade)) {
            problems.add("FX_TRA_51");
        }
        if (rule52Priority(fxTrade)) {
            problems.add("FX_TRA_52");
        }
        if (rule53Attempts(fxTrade)) {
            problems.add("FX_TRA_53");
        }
        if (rule54LimitAmount(fxTrade)) {
            problems.add("FX_TRA_54");
        }
        if (rule55RatePercent(fxTrade)) {
            problems.add("FX_TRA_55");
        }
        if (rule56Amount(fxTrade)) {
            problems.add("FX_TRA_56");
        }
        if (rule57Term(fxTrade)) {
            problems.add("FX_TRA_57");
        }
        if (rule58FeeAmount(fxTrade)) {
            problems.add("FX_TRA_58");
        }
        if (rule59Score(fxTrade)) {
            problems.add("FX_TRA_59");
        }
        if (rule60Priority(fxTrade)) {
            problems.add("FX_TRA_60");
        }
        if (rule61Attempts(fxTrade)) {
            problems.add("FX_TRA_61");
        }
        if (rule62LimitAmount(fxTrade)) {
            problems.add("FX_TRA_62");
        }
        if (rule63RatePercent(fxTrade)) {
            problems.add("FX_TRA_63");
        }
        if (rule64Amount(fxTrade)) {
            problems.add("FX_TRA_64");
        }
        if (rule65Term(fxTrade)) {
            problems.add("FX_TRA_65");
        }
        if (rule66FeeAmount(fxTrade)) {
            problems.add("FX_TRA_66");
        }
        if (rule67Score(fxTrade)) {
            problems.add("FX_TRA_67");
        }
        if (rule68Priority(fxTrade)) {
            problems.add("FX_TRA_68");
        }
        if (rule69Attempts(fxTrade)) {
            problems.add("FX_TRA_69");
        }
        if (rule70LimitAmount(fxTrade)) {
            problems.add("FX_TRA_70");
        }
        if (rule71RatePercent(fxTrade)) {
            problems.add("FX_TRA_71");
        }
        if (rule72Amount(fxTrade)) {
            problems.add("FX_TRA_72");
        }
        if (rule73Term(fxTrade)) {
            problems.add("FX_TRA_73");
        }
        if (rule74FeeAmount(fxTrade)) {
            problems.add("FX_TRA_74");
        }
        if (rule75Score(fxTrade)) {
            problems.add("FX_TRA_75");
        }
        if (rule76Priority(fxTrade)) {
            problems.add("FX_TRA_76");
        }
        if (rule77Attempts(fxTrade)) {
            problems.add("FX_TRA_77");
        }
        if (rule78LimitAmount(fxTrade)) {
            problems.add("FX_TRA_78");
        }
        if (rule79RatePercent(fxTrade)) {
            problems.add("FX_TRA_79");
        }
        if (rule80Amount(fxTrade)) {
            problems.add("FX_TRA_80");
        }
        if (rule81Term(fxTrade)) {
            problems.add("FX_TRA_81");
        }
        if (rule82FeeAmount(fxTrade)) {
            problems.add("FX_TRA_82");
        }
        if (rule83Score(fxTrade)) {
            problems.add("FX_TRA_83");
        }
        if (rule84Priority(fxTrade)) {
            problems.add("FX_TRA_84");
        }
        if (rule85Attempts(fxTrade)) {
            problems.add("FX_TRA_85");
        }
        if (rule86LimitAmount(fxTrade)) {
            problems.add("FX_TRA_86");
        }
        if (rule87RatePercent(fxTrade)) {
            problems.add("FX_TRA_87");
        }
        if (rule88Amount(fxTrade)) {
            problems.add("FX_TRA_88");
        }
        if (rule89Term(fxTrade)) {
            problems.add("FX_TRA_89");
        }
        if (rule90FeeAmount(fxTrade)) {
            problems.add("FX_TRA_90");
        }
        if (rule91Score(fxTrade)) {
            problems.add("FX_TRA_91");
        }
        if (rule92Priority(fxTrade)) {
            problems.add("FX_TRA_92");
        }
        if (rule93Attempts(fxTrade)) {
            problems.add("FX_TRA_93");
        }
        if (rule94LimitAmount(fxTrade)) {
            problems.add("FX_TRA_94");
        }
        if (rule95RatePercent(fxTrade)) {
            problems.add("FX_TRA_95");
        }
        if (rule96Amount(fxTrade)) {
            problems.add("FX_TRA_96");
        }
        if (rule97Term(fxTrade)) {
            problems.add("FX_TRA_97");
        }
        return problems;
    }

    /** FX_TRA_01: term < 12. */
    boolean rule1Term(FxTrade fxTrade) {
        return fxTrade.getTerm() < 12;
    }

    /** FX_TRA_02: feeAmount < 5000. */
    boolean rule2FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** FX_TRA_03: score > 21. */
    boolean rule3Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 21;
    }

    /** FX_TRA_04: priority < 35. */
    boolean rule4Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 35;
    }

    /** FX_TRA_05: attempts >= 30. */
    boolean rule5Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 30;
    }

    /** FX_TRA_06: limitAmount < 2500. */
    boolean rule6LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** FX_TRA_07: ratePercent > 25.15. */
    boolean rule7RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("25.15")) > 0;
    }

    /** FX_TRA_08: amount < 500. */
    boolean rule8Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_TRA_09: term >= 7. */
    boolean rule9Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 7;
    }

    /** FX_TRA_10: feeAmount > 1000. */
    boolean rule10FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_TRA_11: score > 9. */
    boolean rule11Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 9;
    }

    /** FX_TRA_12: priority > 29. */
    boolean rule12Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() > 29;
    }

    /** FX_TRA_13: attempts < 38. */
    boolean rule13Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 38;
    }

    /** FX_TRA_14: limitAmount < 250. */
    boolean rule14LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** FX_TRA_15: ratePercent < 27.82. */
    boolean rule15RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("27.82")) < 0;
    }

    /** FX_TRA_16: amount > 10000. */
    boolean rule16Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_TRA_17: term < 17. */
    boolean rule17Term(FxTrade fxTrade) {
        return fxTrade.getTerm() < 17;
    }

    /** FX_TRA_18: feeAmount > 500. */
    boolean rule18FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_TRA_19: score >= 2. */
    boolean rule19Score(FxTrade fxTrade) {
        return fxTrade.getScore() >= 2;
    }

    /** FX_TRA_20: priority > 25. */
    boolean rule20Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() > 25;
    }

    /** FX_TRA_21: attempts < 13. */
    boolean rule21Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 13;
    }

    /** FX_TRA_22: limitAmount < 2500. */
    boolean rule22LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** FX_TRA_23: ratePercent < 1.16. */
    boolean rule23RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("1.16")) < 0;
    }

    /** FX_TRA_24: amount >= 500. */
    boolean rule24Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** FX_TRA_25: term >= 23. */
    boolean rule25Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 23;
    }

    /** FX_TRA_26: feeAmount < 2500. */
    boolean rule26FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** FX_TRA_27: score >= 21. */
    boolean rule27Score(FxTrade fxTrade) {
        return fxTrade.getScore() >= 21;
    }

    /** FX_TRA_28: priority >= 27. */
    boolean rule28Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() >= 27;
    }

    /** FX_TRA_29: attempts < 18. */
    boolean rule29Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 18;
    }

    /** FX_TRA_30: limitAmount < 5000. */
    boolean rule30LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** FX_TRA_31: ratePercent >= 9.34. */
    boolean rule31RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("9.34")) >= 0;
    }

    /** FX_TRA_32: amount > 2500. */
    boolean rule32Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** FX_TRA_33: term >= 35. */
    boolean rule33Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 35;
    }

    /** FX_TRA_34: feeAmount < 1000. */
    boolean rule34FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** FX_TRA_35: score > 18. */
    boolean rule35Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 18;
    }

    /** FX_TRA_36: priority < 26. */
    boolean rule36Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 26;
    }

    /** FX_TRA_37: attempts >= 23. */
    boolean rule37Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 23;
    }

    /** FX_TRA_38: limitAmount < 2500. */
    boolean rule38LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** FX_TRA_39: ratePercent >= 11.85. */
    boolean rule39RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("11.85")) >= 0;
    }

    /** FX_TRA_40: amount > 250. */
    boolean rule40Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** FX_TRA_41: term >= 12. */
    boolean rule41Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 12;
    }

    /** FX_TRA_42: feeAmount > 500. */
    boolean rule42FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_TRA_43: score > 7. */
    boolean rule43Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 7;
    }

    /** FX_TRA_44: priority >= 21. */
    boolean rule44Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() >= 21;
    }

    /** FX_TRA_45: attempts < 18. */
    boolean rule45Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 18;
    }

    /** FX_TRA_46: limitAmount >= 1000. */
    boolean rule46LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** FX_TRA_47: ratePercent > 17.8. */
    boolean rule47RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("17.8")) > 0;
    }

    /** FX_TRA_48: amount < 5000. */
    boolean rule48Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** FX_TRA_49: term < 10. */
    boolean rule49Term(FxTrade fxTrade) {
        return fxTrade.getTerm() < 10;
    }

    /** FX_TRA_50: feeAmount > 1000. */
    boolean rule50FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_TRA_51: score < 3. */
    boolean rule51Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 3;
    }

    /** FX_TRA_52: priority > 28. */
    boolean rule52Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() > 28;
    }

    /** FX_TRA_53: attempts < 40. */
    boolean rule53Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 40;
    }

    /** FX_TRA_54: limitAmount > 1000. */
    boolean rule54LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_TRA_55: ratePercent > 12.31. */
    boolean rule55RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("12.31")) > 0;
    }

    /** FX_TRA_56: amount < 2500. */
    boolean rule56Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** FX_TRA_57: term > 11. */
    boolean rule57Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 11;
    }

    /** FX_TRA_58: feeAmount >= 2500. */
    boolean rule58FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_TRA_59: score > 14. */
    boolean rule59Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 14;
    }

    /** FX_TRA_60: priority > 23. */
    boolean rule60Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() > 23;
    }

    /** FX_TRA_61: attempts >= 9. */
    boolean rule61Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 9;
    }

    /** FX_TRA_62: limitAmount > 5000. */
    boolean rule62LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** FX_TRA_63: ratePercent >= 29.17. */
    boolean rule63RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("29.17")) >= 0;
    }

    /** FX_TRA_64: amount > 10000. */
    boolean rule64Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_TRA_65: term < 33. */
    boolean rule65Term(FxTrade fxTrade) {
        return fxTrade.getTerm() < 33;
    }

    /** FX_TRA_66: feeAmount < 250. */
    boolean rule66FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** FX_TRA_67: score >= 13. */
    boolean rule67Score(FxTrade fxTrade) {
        return fxTrade.getScore() >= 13;
    }

    /** FX_TRA_68: priority > 9. */
    boolean rule68Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() > 9;
    }

    /** FX_TRA_69: attempts > 34. */
    boolean rule69Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 34;
    }

    /** FX_TRA_70: limitAmount < 500. */
    boolean rule70LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_TRA_71: ratePercent < 12.71. */
    boolean rule71RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("12.71")) < 0;
    }

    /** FX_TRA_72: amount > 10000. */
    boolean rule72Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_TRA_73: term > 10. */
    boolean rule73Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 10;
    }

    /** FX_TRA_74: feeAmount >= 1000. */
    boolean rule74FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** FX_TRA_75: score > 32. */
    boolean rule75Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 32;
    }

    /** FX_TRA_76: priority > 35. */
    boolean rule76Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() > 35;
    }

    /** FX_TRA_77: attempts >= 29. */
    boolean rule77Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 29;
    }

    /** FX_TRA_78: limitAmount < 5000. */
    boolean rule78LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** FX_TRA_79: ratePercent > 7.47. */
    boolean rule79RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("7.47")) > 0;
    }

    /** FX_TRA_80: amount > 2500. */
    boolean rule80Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** FX_TRA_81: term >= 3. */
    boolean rule81Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 3;
    }

    /** FX_TRA_82: feeAmount >= 2500. */
    boolean rule82FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_TRA_83: score > 4. */
    boolean rule83Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 4;
    }

    /** FX_TRA_84: priority >= 28. */
    boolean rule84Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() >= 28;
    }

    /** FX_TRA_85: attempts >= 25. */
    boolean rule85Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 25;
    }

    /** FX_TRA_86: limitAmount > 25000. */
    boolean rule86LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** FX_TRA_87: ratePercent < 15.26. */
    boolean rule87RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("15.26")) < 0;
    }

    /** FX_TRA_88: amount >= 5000. */
    boolean rule88Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** FX_TRA_89: term >= 20. */
    boolean rule89Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 20;
    }

    /** FX_TRA_90: feeAmount > 10000. */
    boolean rule90FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_TRA_91: score < 23. */
    boolean rule91Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 23;
    }

    /** FX_TRA_92: priority >= 17. */
    boolean rule92Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() >= 17;
    }

    /** FX_TRA_93: attempts > 20. */
    boolean rule93Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 20;
    }

    /** FX_TRA_94: limitAmount >= 500. */
    boolean rule94LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** FX_TRA_95: ratePercent >= 12.37. */
    boolean rule95RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("12.37")) >= 0;
    }

    /** FX_TRA_96: amount >= 1000. */
    boolean rule96Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** FX_TRA_97: term >= 26. */
    boolean rule97Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 26;
    }
}

package com.ovenstead.fx.rules3.service;

import com.ovenstead.fx.rules3.domain.FxTrade;
import com.ovenstead.fx.rules3.repository.FxTradeRepository;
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
        if (rule1Amount(fxTrade)) {
            problems.add("FX_TRA_01");
        }
        if (rule2FeeAmount(fxTrade)) {
            problems.add("FX_TRA_02");
        }
        if (rule3Term(fxTrade)) {
            problems.add("FX_TRA_03");
        }
        if (rule4Score(fxTrade)) {
            problems.add("FX_TRA_04");
        }
        if (rule5Priority(fxTrade)) {
            problems.add("FX_TRA_05");
        }
        if (rule6Attempts(fxTrade)) {
            problems.add("FX_TRA_06");
        }
        if (rule7RatePercent(fxTrade)) {
            problems.add("FX_TRA_07");
        }
        if (rule8LimitAmount(fxTrade)) {
            problems.add("FX_TRA_08");
        }
        if (rule9Amount(fxTrade)) {
            problems.add("FX_TRA_09");
        }
        if (rule10FeeAmount(fxTrade)) {
            problems.add("FX_TRA_10");
        }
        if (rule11Term(fxTrade)) {
            problems.add("FX_TRA_11");
        }
        if (rule12Score(fxTrade)) {
            problems.add("FX_TRA_12");
        }
        if (rule13Priority(fxTrade)) {
            problems.add("FX_TRA_13");
        }
        if (rule14Attempts(fxTrade)) {
            problems.add("FX_TRA_14");
        }
        if (rule15RatePercent(fxTrade)) {
            problems.add("FX_TRA_15");
        }
        if (rule16LimitAmount(fxTrade)) {
            problems.add("FX_TRA_16");
        }
        if (rule17Amount(fxTrade)) {
            problems.add("FX_TRA_17");
        }
        if (rule18FeeAmount(fxTrade)) {
            problems.add("FX_TRA_18");
        }
        if (rule19Term(fxTrade)) {
            problems.add("FX_TRA_19");
        }
        if (rule20Score(fxTrade)) {
            problems.add("FX_TRA_20");
        }
        if (rule21Priority(fxTrade)) {
            problems.add("FX_TRA_21");
        }
        if (rule22Attempts(fxTrade)) {
            problems.add("FX_TRA_22");
        }
        if (rule23RatePercent(fxTrade)) {
            problems.add("FX_TRA_23");
        }
        if (rule24LimitAmount(fxTrade)) {
            problems.add("FX_TRA_24");
        }
        if (rule25Amount(fxTrade)) {
            problems.add("FX_TRA_25");
        }
        if (rule26FeeAmount(fxTrade)) {
            problems.add("FX_TRA_26");
        }
        if (rule27Term(fxTrade)) {
            problems.add("FX_TRA_27");
        }
        if (rule28Score(fxTrade)) {
            problems.add("FX_TRA_28");
        }
        if (rule29Priority(fxTrade)) {
            problems.add("FX_TRA_29");
        }
        if (rule30Attempts(fxTrade)) {
            problems.add("FX_TRA_30");
        }
        if (rule31RatePercent(fxTrade)) {
            problems.add("FX_TRA_31");
        }
        if (rule32LimitAmount(fxTrade)) {
            problems.add("FX_TRA_32");
        }
        if (rule33Amount(fxTrade)) {
            problems.add("FX_TRA_33");
        }
        if (rule34FeeAmount(fxTrade)) {
            problems.add("FX_TRA_34");
        }
        if (rule35Term(fxTrade)) {
            problems.add("FX_TRA_35");
        }
        if (rule36Score(fxTrade)) {
            problems.add("FX_TRA_36");
        }
        if (rule37Priority(fxTrade)) {
            problems.add("FX_TRA_37");
        }
        if (rule38Attempts(fxTrade)) {
            problems.add("FX_TRA_38");
        }
        if (rule39RatePercent(fxTrade)) {
            problems.add("FX_TRA_39");
        }
        if (rule40LimitAmount(fxTrade)) {
            problems.add("FX_TRA_40");
        }
        if (rule41Amount(fxTrade)) {
            problems.add("FX_TRA_41");
        }
        if (rule42FeeAmount(fxTrade)) {
            problems.add("FX_TRA_42");
        }
        if (rule43Term(fxTrade)) {
            problems.add("FX_TRA_43");
        }
        if (rule44Score(fxTrade)) {
            problems.add("FX_TRA_44");
        }
        if (rule45Priority(fxTrade)) {
            problems.add("FX_TRA_45");
        }
        if (rule46Attempts(fxTrade)) {
            problems.add("FX_TRA_46");
        }
        if (rule47RatePercent(fxTrade)) {
            problems.add("FX_TRA_47");
        }
        if (rule48LimitAmount(fxTrade)) {
            problems.add("FX_TRA_48");
        }
        if (rule49Amount(fxTrade)) {
            problems.add("FX_TRA_49");
        }
        if (rule50FeeAmount(fxTrade)) {
            problems.add("FX_TRA_50");
        }
        if (rule51Term(fxTrade)) {
            problems.add("FX_TRA_51");
        }
        if (rule52Score(fxTrade)) {
            problems.add("FX_TRA_52");
        }
        if (rule53Priority(fxTrade)) {
            problems.add("FX_TRA_53");
        }
        if (rule54Attempts(fxTrade)) {
            problems.add("FX_TRA_54");
        }
        if (rule55RatePercent(fxTrade)) {
            problems.add("FX_TRA_55");
        }
        if (rule56LimitAmount(fxTrade)) {
            problems.add("FX_TRA_56");
        }
        if (rule57Amount(fxTrade)) {
            problems.add("FX_TRA_57");
        }
        if (rule58FeeAmount(fxTrade)) {
            problems.add("FX_TRA_58");
        }
        if (rule59Term(fxTrade)) {
            problems.add("FX_TRA_59");
        }
        if (rule60Score(fxTrade)) {
            problems.add("FX_TRA_60");
        }
        if (rule61Priority(fxTrade)) {
            problems.add("FX_TRA_61");
        }
        if (rule62Attempts(fxTrade)) {
            problems.add("FX_TRA_62");
        }
        if (rule63RatePercent(fxTrade)) {
            problems.add("FX_TRA_63");
        }
        if (rule64LimitAmount(fxTrade)) {
            problems.add("FX_TRA_64");
        }
        if (rule65Amount(fxTrade)) {
            problems.add("FX_TRA_65");
        }
        if (rule66FeeAmount(fxTrade)) {
            problems.add("FX_TRA_66");
        }
        if (rule67Term(fxTrade)) {
            problems.add("FX_TRA_67");
        }
        if (rule68Score(fxTrade)) {
            problems.add("FX_TRA_68");
        }
        if (rule69Priority(fxTrade)) {
            problems.add("FX_TRA_69");
        }
        if (rule70Attempts(fxTrade)) {
            problems.add("FX_TRA_70");
        }
        if (rule71RatePercent(fxTrade)) {
            problems.add("FX_TRA_71");
        }
        if (rule72LimitAmount(fxTrade)) {
            problems.add("FX_TRA_72");
        }
        if (rule73Amount(fxTrade)) {
            problems.add("FX_TRA_73");
        }
        if (rule74FeeAmount(fxTrade)) {
            problems.add("FX_TRA_74");
        }
        if (rule75Term(fxTrade)) {
            problems.add("FX_TRA_75");
        }
        if (rule76Score(fxTrade)) {
            problems.add("FX_TRA_76");
        }
        if (rule77Priority(fxTrade)) {
            problems.add("FX_TRA_77");
        }
        if (rule78Attempts(fxTrade)) {
            problems.add("FX_TRA_78");
        }
        if (rule79RatePercent(fxTrade)) {
            problems.add("FX_TRA_79");
        }
        if (rule80LimitAmount(fxTrade)) {
            problems.add("FX_TRA_80");
        }
        if (rule81Amount(fxTrade)) {
            problems.add("FX_TRA_81");
        }
        if (rule82FeeAmount(fxTrade)) {
            problems.add("FX_TRA_82");
        }
        if (rule83Term(fxTrade)) {
            problems.add("FX_TRA_83");
        }
        if (rule84Score(fxTrade)) {
            problems.add("FX_TRA_84");
        }
        if (rule85Priority(fxTrade)) {
            problems.add("FX_TRA_85");
        }
        if (rule86Attempts(fxTrade)) {
            problems.add("FX_TRA_86");
        }
        if (rule87RatePercent(fxTrade)) {
            problems.add("FX_TRA_87");
        }
        if (rule88LimitAmount(fxTrade)) {
            problems.add("FX_TRA_88");
        }
        if (rule89Amount(fxTrade)) {
            problems.add("FX_TRA_89");
        }
        if (rule90FeeAmount(fxTrade)) {
            problems.add("FX_TRA_90");
        }
        if (rule91Term(fxTrade)) {
            problems.add("FX_TRA_91");
        }
        if (rule92Score(fxTrade)) {
            problems.add("FX_TRA_92");
        }
        if (rule93Priority(fxTrade)) {
            problems.add("FX_TRA_93");
        }
        if (rule94Attempts(fxTrade)) {
            problems.add("FX_TRA_94");
        }
        if (rule95RatePercent(fxTrade)) {
            problems.add("FX_TRA_95");
        }
        if (rule96LimitAmount(fxTrade)) {
            problems.add("FX_TRA_96");
        }
        if (rule97Amount(fxTrade)) {
            problems.add("FX_TRA_97");
        }
        return problems;
    }

    /** FX_TRA_01: amount > 25000. */
    boolean rule1Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** FX_TRA_02: feeAmount >= 2500. */
    boolean rule2FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_TRA_03: term >= 31. */
    boolean rule3Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 31;
    }

    /** FX_TRA_04: score > 25. */
    boolean rule4Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 25;
    }

    /** FX_TRA_05: priority > 13. */
    boolean rule5Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() > 13;
    }

    /** FX_TRA_06: attempts >= 27. */
    boolean rule6Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 27;
    }

    /** FX_TRA_07: ratePercent > 17.97. */
    boolean rule7RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("17.97")) > 0;
    }

    /** FX_TRA_08: limitAmount < 500. */
    boolean rule8LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_TRA_09: amount >= 5000. */
    boolean rule9Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** FX_TRA_10: feeAmount > 10000. */
    boolean rule10FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_TRA_11: term < 22. */
    boolean rule11Term(FxTrade fxTrade) {
        return fxTrade.getTerm() < 22;
    }

    /** FX_TRA_12: score < 20. */
    boolean rule12Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 20;
    }

    /** FX_TRA_13: priority > 5. */
    boolean rule13Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() > 5;
    }

    /** FX_TRA_14: attempts > 31. */
    boolean rule14Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 31;
    }

    /** FX_TRA_15: ratePercent > 14.3. */
    boolean rule15RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("14.3")) > 0;
    }

    /** FX_TRA_16: limitAmount > 500. */
    boolean rule16LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_TRA_17: amount < 2500. */
    boolean rule17Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** FX_TRA_18: feeAmount > 2500. */
    boolean rule18FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** FX_TRA_19: term > 29. */
    boolean rule19Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 29;
    }

    /** FX_TRA_20: score < 4. */
    boolean rule20Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 4;
    }

    /** FX_TRA_21: priority < 27. */
    boolean rule21Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 27;
    }

    /** FX_TRA_22: attempts >= 14. */
    boolean rule22Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 14;
    }

    /** FX_TRA_23: ratePercent < 5.21. */
    boolean rule23RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("5.21")) < 0;
    }

    /** FX_TRA_24: limitAmount >= 2500. */
    boolean rule24LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_TRA_25: amount < 25000. */
    boolean rule25Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** FX_TRA_26: feeAmount < 1000. */
    boolean rule26FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** FX_TRA_27: term >= 33. */
    boolean rule27Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 33;
    }

    /** FX_TRA_28: score < 17. */
    boolean rule28Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 17;
    }

    /** FX_TRA_29: priority >= 39. */
    boolean rule29Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() >= 39;
    }

    /** FX_TRA_30: attempts >= 4. */
    boolean rule30Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 4;
    }

    /** FX_TRA_31: ratePercent > 21.31. */
    boolean rule31RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("21.31")) > 0;
    }

    /** FX_TRA_32: limitAmount >= 1000. */
    boolean rule32LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** FX_TRA_33: amount > 10000. */
    boolean rule33Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_TRA_34: feeAmount >= 250. */
    boolean rule34FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** FX_TRA_35: term >= 32. */
    boolean rule35Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 32;
    }

    /** FX_TRA_36: score < 25. */
    boolean rule36Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 25;
    }

    /** FX_TRA_37: priority > 39. */
    boolean rule37Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() > 39;
    }

    /** FX_TRA_38: attempts > 36. */
    boolean rule38Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 36;
    }

    /** FX_TRA_39: ratePercent > 4.84. */
    boolean rule39RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("4.84")) > 0;
    }

    /** FX_TRA_40: limitAmount < 250. */
    boolean rule40LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** FX_TRA_41: amount >= 25000. */
    boolean rule41Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** FX_TRA_42: feeAmount < 10000. */
    boolean rule42FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_TRA_43: term > 28. */
    boolean rule43Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 28;
    }

    /** FX_TRA_44: score < 27. */
    boolean rule44Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 27;
    }

    /** FX_TRA_45: priority < 21. */
    boolean rule45Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 21;
    }

    /** FX_TRA_46: attempts > 17. */
    boolean rule46Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 17;
    }

    /** FX_TRA_47: ratePercent < 9.21. */
    boolean rule47RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("9.21")) < 0;
    }

    /** FX_TRA_48: limitAmount < 2500. */
    boolean rule48LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** FX_TRA_49: amount < 10000. */
    boolean rule49Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_TRA_50: feeAmount >= 500. */
    boolean rule50FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** FX_TRA_51: term >= 8. */
    boolean rule51Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 8;
    }

    /** FX_TRA_52: score < 21. */
    boolean rule52Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 21;
    }

    /** FX_TRA_53: priority < 13. */
    boolean rule53Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 13;
    }

    /** FX_TRA_54: attempts >= 32. */
    boolean rule54Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 32;
    }

    /** FX_TRA_55: ratePercent < 15.57. */
    boolean rule55RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("15.57")) < 0;
    }

    /** FX_TRA_56: limitAmount > 25000. */
    boolean rule56LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** FX_TRA_57: amount < 500. */
    boolean rule57Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_TRA_58: feeAmount >= 10000. */
    boolean rule58FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** FX_TRA_59: term < 20. */
    boolean rule59Term(FxTrade fxTrade) {
        return fxTrade.getTerm() < 20;
    }

    /** FX_TRA_60: score >= 11. */
    boolean rule60Score(FxTrade fxTrade) {
        return fxTrade.getScore() >= 11;
    }

    /** FX_TRA_61: priority >= 20. */
    boolean rule61Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() >= 20;
    }

    /** FX_TRA_62: attempts > 40. */
    boolean rule62Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 40;
    }

    /** FX_TRA_63: ratePercent >= 17.09. */
    boolean rule63RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("17.09")) >= 0;
    }

    /** FX_TRA_64: limitAmount < 5000. */
    boolean rule64LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** FX_TRA_65: amount >= 2500. */
    boolean rule65Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_TRA_66: feeAmount > 250. */
    boolean rule66FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** FX_TRA_67: term < 8. */
    boolean rule67Term(FxTrade fxTrade) {
        return fxTrade.getTerm() < 8;
    }

    /** FX_TRA_68: score > 20. */
    boolean rule68Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 20;
    }

    /** FX_TRA_69: priority >= 7. */
    boolean rule69Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() >= 7;
    }

    /** FX_TRA_70: attempts < 13. */
    boolean rule70Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 13;
    }

    /** FX_TRA_71: ratePercent < 6.72. */
    boolean rule71RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("6.72")) < 0;
    }

    /** FX_TRA_72: limitAmount > 500. */
    boolean rule72LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_TRA_73: amount < 5000. */
    boolean rule73Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** FX_TRA_74: feeAmount < 2500. */
    boolean rule74FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** FX_TRA_75: term >= 17. */
    boolean rule75Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 17;
    }

    /** FX_TRA_76: score > 34. */
    boolean rule76Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 34;
    }

    /** FX_TRA_77: priority >= 9. */
    boolean rule77Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() >= 9;
    }

    /** FX_TRA_78: attempts > 13. */
    boolean rule78Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 13;
    }

    /** FX_TRA_79: ratePercent < 8.03. */
    boolean rule79RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("8.03")) < 0;
    }

    /** FX_TRA_80: limitAmount > 10000. */
    boolean rule80LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_TRA_81: amount < 500. */
    boolean rule81Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_TRA_82: feeAmount < 5000. */
    boolean rule82FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** FX_TRA_83: term > 3. */
    boolean rule83Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 3;
    }

    /** FX_TRA_84: score >= 31. */
    boolean rule84Score(FxTrade fxTrade) {
        return fxTrade.getScore() >= 31;
    }

    /** FX_TRA_85: priority < 32. */
    boolean rule85Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 32;
    }

    /** FX_TRA_86: attempts > 9. */
    boolean rule86Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 9;
    }

    /** FX_TRA_87: ratePercent > 14.19. */
    boolean rule87RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("14.19")) > 0;
    }

    /** FX_TRA_88: limitAmount >= 10000. */
    boolean rule88LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** FX_TRA_89: amount > 250. */
    boolean rule89Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** FX_TRA_90: feeAmount >= 25000. */
    boolean rule90FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** FX_TRA_91: term >= 31. */
    boolean rule91Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 31;
    }

    /** FX_TRA_92: score >= 3. */
    boolean rule92Score(FxTrade fxTrade) {
        return fxTrade.getScore() >= 3;
    }

    /** FX_TRA_93: priority < 26. */
    boolean rule93Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 26;
    }

    /** FX_TRA_94: attempts > 21. */
    boolean rule94Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 21;
    }

    /** FX_TRA_95: ratePercent > 2.96. */
    boolean rule95RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("2.96")) > 0;
    }

    /** FX_TRA_96: limitAmount < 10000. */
    boolean rule96LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_TRA_97: amount < 250. */
    boolean rule97Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("250")) < 0;
    }
}

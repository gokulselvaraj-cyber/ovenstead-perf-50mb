package com.ovenstead.fx.batch2.service;

import com.ovenstead.fx.batch2.domain.FxTrade;
import com.ovenstead.fx.batch2.repository.FxTradeRepository;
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
        if (rule1Priority(fxTrade)) {
            problems.add("FX_TRA_01");
        }
        if (rule2Term(fxTrade)) {
            problems.add("FX_TRA_02");
        }
        if (rule3Score(fxTrade)) {
            problems.add("FX_TRA_03");
        }
        if (rule4LimitAmount(fxTrade)) {
            problems.add("FX_TRA_04");
        }
        if (rule5Attempts(fxTrade)) {
            problems.add("FX_TRA_05");
        }
        if (rule6Amount(fxTrade)) {
            problems.add("FX_TRA_06");
        }
        if (rule7FeeAmount(fxTrade)) {
            problems.add("FX_TRA_07");
        }
        if (rule8RatePercent(fxTrade)) {
            problems.add("FX_TRA_08");
        }
        if (rule9Priority(fxTrade)) {
            problems.add("FX_TRA_09");
        }
        if (rule10Term(fxTrade)) {
            problems.add("FX_TRA_10");
        }
        if (rule11Score(fxTrade)) {
            problems.add("FX_TRA_11");
        }
        if (rule12LimitAmount(fxTrade)) {
            problems.add("FX_TRA_12");
        }
        if (rule13Attempts(fxTrade)) {
            problems.add("FX_TRA_13");
        }
        if (rule14Amount(fxTrade)) {
            problems.add("FX_TRA_14");
        }
        if (rule15FeeAmount(fxTrade)) {
            problems.add("FX_TRA_15");
        }
        if (rule16RatePercent(fxTrade)) {
            problems.add("FX_TRA_16");
        }
        if (rule17Priority(fxTrade)) {
            problems.add("FX_TRA_17");
        }
        if (rule18Term(fxTrade)) {
            problems.add("FX_TRA_18");
        }
        if (rule19Score(fxTrade)) {
            problems.add("FX_TRA_19");
        }
        if (rule20LimitAmount(fxTrade)) {
            problems.add("FX_TRA_20");
        }
        if (rule21Attempts(fxTrade)) {
            problems.add("FX_TRA_21");
        }
        if (rule22Amount(fxTrade)) {
            problems.add("FX_TRA_22");
        }
        if (rule23FeeAmount(fxTrade)) {
            problems.add("FX_TRA_23");
        }
        if (rule24RatePercent(fxTrade)) {
            problems.add("FX_TRA_24");
        }
        if (rule25Priority(fxTrade)) {
            problems.add("FX_TRA_25");
        }
        if (rule26Term(fxTrade)) {
            problems.add("FX_TRA_26");
        }
        if (rule27Score(fxTrade)) {
            problems.add("FX_TRA_27");
        }
        if (rule28LimitAmount(fxTrade)) {
            problems.add("FX_TRA_28");
        }
        if (rule29Attempts(fxTrade)) {
            problems.add("FX_TRA_29");
        }
        if (rule30Amount(fxTrade)) {
            problems.add("FX_TRA_30");
        }
        if (rule31FeeAmount(fxTrade)) {
            problems.add("FX_TRA_31");
        }
        if (rule32RatePercent(fxTrade)) {
            problems.add("FX_TRA_32");
        }
        if (rule33Priority(fxTrade)) {
            problems.add("FX_TRA_33");
        }
        if (rule34Term(fxTrade)) {
            problems.add("FX_TRA_34");
        }
        if (rule35Score(fxTrade)) {
            problems.add("FX_TRA_35");
        }
        if (rule36LimitAmount(fxTrade)) {
            problems.add("FX_TRA_36");
        }
        if (rule37Attempts(fxTrade)) {
            problems.add("FX_TRA_37");
        }
        if (rule38Amount(fxTrade)) {
            problems.add("FX_TRA_38");
        }
        if (rule39FeeAmount(fxTrade)) {
            problems.add("FX_TRA_39");
        }
        if (rule40RatePercent(fxTrade)) {
            problems.add("FX_TRA_40");
        }
        if (rule41Priority(fxTrade)) {
            problems.add("FX_TRA_41");
        }
        if (rule42Term(fxTrade)) {
            problems.add("FX_TRA_42");
        }
        if (rule43Score(fxTrade)) {
            problems.add("FX_TRA_43");
        }
        if (rule44LimitAmount(fxTrade)) {
            problems.add("FX_TRA_44");
        }
        if (rule45Attempts(fxTrade)) {
            problems.add("FX_TRA_45");
        }
        if (rule46Amount(fxTrade)) {
            problems.add("FX_TRA_46");
        }
        if (rule47FeeAmount(fxTrade)) {
            problems.add("FX_TRA_47");
        }
        if (rule48RatePercent(fxTrade)) {
            problems.add("FX_TRA_48");
        }
        if (rule49Priority(fxTrade)) {
            problems.add("FX_TRA_49");
        }
        if (rule50Term(fxTrade)) {
            problems.add("FX_TRA_50");
        }
        if (rule51Score(fxTrade)) {
            problems.add("FX_TRA_51");
        }
        if (rule52LimitAmount(fxTrade)) {
            problems.add("FX_TRA_52");
        }
        if (rule53Attempts(fxTrade)) {
            problems.add("FX_TRA_53");
        }
        if (rule54Amount(fxTrade)) {
            problems.add("FX_TRA_54");
        }
        if (rule55FeeAmount(fxTrade)) {
            problems.add("FX_TRA_55");
        }
        if (rule56RatePercent(fxTrade)) {
            problems.add("FX_TRA_56");
        }
        if (rule57Priority(fxTrade)) {
            problems.add("FX_TRA_57");
        }
        if (rule58Term(fxTrade)) {
            problems.add("FX_TRA_58");
        }
        if (rule59Score(fxTrade)) {
            problems.add("FX_TRA_59");
        }
        if (rule60LimitAmount(fxTrade)) {
            problems.add("FX_TRA_60");
        }
        if (rule61Attempts(fxTrade)) {
            problems.add("FX_TRA_61");
        }
        if (rule62Amount(fxTrade)) {
            problems.add("FX_TRA_62");
        }
        if (rule63FeeAmount(fxTrade)) {
            problems.add("FX_TRA_63");
        }
        if (rule64RatePercent(fxTrade)) {
            problems.add("FX_TRA_64");
        }
        if (rule65Priority(fxTrade)) {
            problems.add("FX_TRA_65");
        }
        if (rule66Term(fxTrade)) {
            problems.add("FX_TRA_66");
        }
        if (rule67Score(fxTrade)) {
            problems.add("FX_TRA_67");
        }
        if (rule68LimitAmount(fxTrade)) {
            problems.add("FX_TRA_68");
        }
        if (rule69Attempts(fxTrade)) {
            problems.add("FX_TRA_69");
        }
        if (rule70Amount(fxTrade)) {
            problems.add("FX_TRA_70");
        }
        if (rule71FeeAmount(fxTrade)) {
            problems.add("FX_TRA_71");
        }
        if (rule72RatePercent(fxTrade)) {
            problems.add("FX_TRA_72");
        }
        if (rule73Priority(fxTrade)) {
            problems.add("FX_TRA_73");
        }
        if (rule74Term(fxTrade)) {
            problems.add("FX_TRA_74");
        }
        if (rule75Score(fxTrade)) {
            problems.add("FX_TRA_75");
        }
        if (rule76LimitAmount(fxTrade)) {
            problems.add("FX_TRA_76");
        }
        if (rule77Attempts(fxTrade)) {
            problems.add("FX_TRA_77");
        }
        if (rule78Amount(fxTrade)) {
            problems.add("FX_TRA_78");
        }
        if (rule79FeeAmount(fxTrade)) {
            problems.add("FX_TRA_79");
        }
        if (rule80RatePercent(fxTrade)) {
            problems.add("FX_TRA_80");
        }
        if (rule81Priority(fxTrade)) {
            problems.add("FX_TRA_81");
        }
        if (rule82Term(fxTrade)) {
            problems.add("FX_TRA_82");
        }
        if (rule83Score(fxTrade)) {
            problems.add("FX_TRA_83");
        }
        if (rule84LimitAmount(fxTrade)) {
            problems.add("FX_TRA_84");
        }
        if (rule85Attempts(fxTrade)) {
            problems.add("FX_TRA_85");
        }
        if (rule86Amount(fxTrade)) {
            problems.add("FX_TRA_86");
        }
        if (rule87FeeAmount(fxTrade)) {
            problems.add("FX_TRA_87");
        }
        if (rule88RatePercent(fxTrade)) {
            problems.add("FX_TRA_88");
        }
        if (rule89Priority(fxTrade)) {
            problems.add("FX_TRA_89");
        }
        if (rule90Term(fxTrade)) {
            problems.add("FX_TRA_90");
        }
        if (rule91Score(fxTrade)) {
            problems.add("FX_TRA_91");
        }
        if (rule92LimitAmount(fxTrade)) {
            problems.add("FX_TRA_92");
        }
        if (rule93Attempts(fxTrade)) {
            problems.add("FX_TRA_93");
        }
        if (rule94Amount(fxTrade)) {
            problems.add("FX_TRA_94");
        }
        if (rule95FeeAmount(fxTrade)) {
            problems.add("FX_TRA_95");
        }
        if (rule96RatePercent(fxTrade)) {
            problems.add("FX_TRA_96");
        }
        if (rule97Priority(fxTrade)) {
            problems.add("FX_TRA_97");
        }
        if (rule98Term(fxTrade)) {
            problems.add("FX_TRA_98");
        }
        return problems;
    }

    /** FX_TRA_01: priority < 11. */
    boolean rule1Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 11;
    }

    /** FX_TRA_02: term >= 35. */
    boolean rule2Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 35;
    }

    /** FX_TRA_03: score >= 16. */
    boolean rule3Score(FxTrade fxTrade) {
        return fxTrade.getScore() >= 16;
    }

    /** FX_TRA_04: limitAmount > 250. */
    boolean rule4LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** FX_TRA_05: attempts > 39. */
    boolean rule5Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 39;
    }

    /** FX_TRA_06: amount < 1000. */
    boolean rule6Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** FX_TRA_07: feeAmount >= 250. */
    boolean rule7FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** FX_TRA_08: ratePercent < 3.49. */
    boolean rule8RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("3.49")) < 0;
    }

    /** FX_TRA_09: priority > 10. */
    boolean rule9Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() > 10;
    }

    /** FX_TRA_10: term < 34. */
    boolean rule10Term(FxTrade fxTrade) {
        return fxTrade.getTerm() < 34;
    }

    /** FX_TRA_11: score > 5. */
    boolean rule11Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 5;
    }

    /** FX_TRA_12: limitAmount > 250. */
    boolean rule12LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** FX_TRA_13: attempts > 33. */
    boolean rule13Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 33;
    }

    /** FX_TRA_14: amount > 500. */
    boolean rule14Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_TRA_15: feeAmount < 25000. */
    boolean rule15FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** FX_TRA_16: ratePercent >= 28.09. */
    boolean rule16RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("28.09")) >= 0;
    }

    /** FX_TRA_17: priority >= 29. */
    boolean rule17Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() >= 29;
    }

    /** FX_TRA_18: term >= 37. */
    boolean rule18Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 37;
    }

    /** FX_TRA_19: score >= 11. */
    boolean rule19Score(FxTrade fxTrade) {
        return fxTrade.getScore() >= 11;
    }

    /** FX_TRA_20: limitAmount > 10000. */
    boolean rule20LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_TRA_21: attempts > 23. */
    boolean rule21Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 23;
    }

    /** FX_TRA_22: amount >= 10000. */
    boolean rule22Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** FX_TRA_23: feeAmount > 10000. */
    boolean rule23FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_TRA_24: ratePercent > 17.54. */
    boolean rule24RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("17.54")) > 0;
    }

    /** FX_TRA_25: priority < 39. */
    boolean rule25Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 39;
    }

    /** FX_TRA_26: term < 24. */
    boolean rule26Term(FxTrade fxTrade) {
        return fxTrade.getTerm() < 24;
    }

    /** FX_TRA_27: score >= 10. */
    boolean rule27Score(FxTrade fxTrade) {
        return fxTrade.getScore() >= 10;
    }

    /** FX_TRA_28: limitAmount > 1000. */
    boolean rule28LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_TRA_29: attempts < 20. */
    boolean rule29Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 20;
    }

    /** FX_TRA_30: amount > 500. */
    boolean rule30Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_TRA_31: feeAmount < 5000. */
    boolean rule31FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** FX_TRA_32: ratePercent >= 14.49. */
    boolean rule32RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("14.49")) >= 0;
    }

    /** FX_TRA_33: priority > 16. */
    boolean rule33Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() > 16;
    }

    /** FX_TRA_34: term > 40. */
    boolean rule34Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 40;
    }

    /** FX_TRA_35: score < 18. */
    boolean rule35Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 18;
    }

    /** FX_TRA_36: limitAmount > 25000. */
    boolean rule36LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** FX_TRA_37: attempts > 36. */
    boolean rule37Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 36;
    }

    /** FX_TRA_38: amount < 10000. */
    boolean rule38Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_TRA_39: feeAmount < 10000. */
    boolean rule39FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_TRA_40: ratePercent < 18.18. */
    boolean rule40RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("18.18")) < 0;
    }

    /** FX_TRA_41: priority < 26. */
    boolean rule41Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 26;
    }

    /** FX_TRA_42: term > 6. */
    boolean rule42Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 6;
    }

    /** FX_TRA_43: score >= 3. */
    boolean rule43Score(FxTrade fxTrade) {
        return fxTrade.getScore() >= 3;
    }

    /** FX_TRA_44: limitAmount < 500. */
    boolean rule44LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_TRA_45: attempts > 12. */
    boolean rule45Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 12;
    }

    /** FX_TRA_46: amount > 500. */
    boolean rule46Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_TRA_47: feeAmount > 2500. */
    boolean rule47FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** FX_TRA_48: ratePercent >= 27.72. */
    boolean rule48RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("27.72")) >= 0;
    }

    /** FX_TRA_49: priority > 32. */
    boolean rule49Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() > 32;
    }

    /** FX_TRA_50: term > 33. */
    boolean rule50Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 33;
    }

    /** FX_TRA_51: score > 35. */
    boolean rule51Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 35;
    }

    /** FX_TRA_52: limitAmount > 10000. */
    boolean rule52LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_TRA_53: attempts < 20. */
    boolean rule53Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 20;
    }

    /** FX_TRA_54: amount < 25000. */
    boolean rule54Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** FX_TRA_55: feeAmount >= 2500. */
    boolean rule55FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_TRA_56: ratePercent >= 18.44. */
    boolean rule56RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("18.44")) >= 0;
    }

    /** FX_TRA_57: priority > 20. */
    boolean rule57Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() > 20;
    }

    /** FX_TRA_58: term < 5. */
    boolean rule58Term(FxTrade fxTrade) {
        return fxTrade.getTerm() < 5;
    }

    /** FX_TRA_59: score < 27. */
    boolean rule59Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 27;
    }

    /** FX_TRA_60: limitAmount >= 5000. */
    boolean rule60LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** FX_TRA_61: attempts >= 39. */
    boolean rule61Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 39;
    }

    /** FX_TRA_62: amount >= 25000. */
    boolean rule62Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** FX_TRA_63: feeAmount >= 250. */
    boolean rule63FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** FX_TRA_64: ratePercent > 28.03. */
    boolean rule64RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("28.03")) > 0;
    }

    /** FX_TRA_65: priority < 16. */
    boolean rule65Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 16;
    }

    /** FX_TRA_66: term > 17. */
    boolean rule66Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 17;
    }

    /** FX_TRA_67: score < 30. */
    boolean rule67Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 30;
    }

    /** FX_TRA_68: limitAmount >= 1000. */
    boolean rule68LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** FX_TRA_69: attempts > 38. */
    boolean rule69Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 38;
    }

    /** FX_TRA_70: amount > 250. */
    boolean rule70Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** FX_TRA_71: feeAmount >= 250. */
    boolean rule71FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** FX_TRA_72: ratePercent >= 16.02. */
    boolean rule72RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("16.02")) >= 0;
    }

    /** FX_TRA_73: priority > 5. */
    boolean rule73Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() > 5;
    }

    /** FX_TRA_74: term >= 11. */
    boolean rule74Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 11;
    }

    /** FX_TRA_75: score < 5. */
    boolean rule75Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 5;
    }

    /** FX_TRA_76: limitAmount >= 5000. */
    boolean rule76LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** FX_TRA_77: attempts >= 8. */
    boolean rule77Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 8;
    }

    /** FX_TRA_78: amount >= 250. */
    boolean rule78Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** FX_TRA_79: feeAmount < 500. */
    boolean rule79FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_TRA_80: ratePercent < 0.99. */
    boolean rule80RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("0.99")) < 0;
    }

    /** FX_TRA_81: priority < 22. */
    boolean rule81Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 22;
    }

    /** FX_TRA_82: term >= 22. */
    boolean rule82Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 22;
    }

    /** FX_TRA_83: score > 4. */
    boolean rule83Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 4;
    }

    /** FX_TRA_84: limitAmount > 500. */
    boolean rule84LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_TRA_85: attempts < 15. */
    boolean rule85Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 15;
    }

    /** FX_TRA_86: amount < 1000. */
    boolean rule86Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** FX_TRA_87: feeAmount >= 2500. */
    boolean rule87FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_TRA_88: ratePercent < 20.63. */
    boolean rule88RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("20.63")) < 0;
    }

    /** FX_TRA_89: priority >= 2. */
    boolean rule89Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() >= 2;
    }

    /** FX_TRA_90: term > 5. */
    boolean rule90Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 5;
    }

    /** FX_TRA_91: score > 16. */
    boolean rule91Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 16;
    }

    /** FX_TRA_92: limitAmount < 10000. */
    boolean rule92LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_TRA_93: attempts < 2. */
    boolean rule93Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 2;
    }

    /** FX_TRA_94: amount < 25000. */
    boolean rule94Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** FX_TRA_95: feeAmount > 250. */
    boolean rule95FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** FX_TRA_96: ratePercent >= 0.85. */
    boolean rule96RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("0.85")) >= 0;
    }

    /** FX_TRA_97: priority < 30. */
    boolean rule97Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 30;
    }

    /** FX_TRA_98: term > 34. */
    boolean rule98Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 34;
    }
}

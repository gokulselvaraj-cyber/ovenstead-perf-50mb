package com.ovenstead.fx.sync3.service;

import com.ovenstead.fx.sync3.domain.FxTrade;
import com.ovenstead.fx.sync3.repository.FxTradeRepository;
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
        if (rule1Score(fxTrade)) {
            problems.add("FX_TRA_01");
        }
        if (rule2Attempts(fxTrade)) {
            problems.add("FX_TRA_02");
        }
        if (rule3RatePercent(fxTrade)) {
            problems.add("FX_TRA_03");
        }
        if (rule4LimitAmount(fxTrade)) {
            problems.add("FX_TRA_04");
        }
        if (rule5Amount(fxTrade)) {
            problems.add("FX_TRA_05");
        }
        if (rule6Term(fxTrade)) {
            problems.add("FX_TRA_06");
        }
        if (rule7Priority(fxTrade)) {
            problems.add("FX_TRA_07");
        }
        if (rule8FeeAmount(fxTrade)) {
            problems.add("FX_TRA_08");
        }
        if (rule9Score(fxTrade)) {
            problems.add("FX_TRA_09");
        }
        if (rule10Attempts(fxTrade)) {
            problems.add("FX_TRA_10");
        }
        if (rule11RatePercent(fxTrade)) {
            problems.add("FX_TRA_11");
        }
        if (rule12LimitAmount(fxTrade)) {
            problems.add("FX_TRA_12");
        }
        if (rule13Amount(fxTrade)) {
            problems.add("FX_TRA_13");
        }
        if (rule14Term(fxTrade)) {
            problems.add("FX_TRA_14");
        }
        if (rule15Priority(fxTrade)) {
            problems.add("FX_TRA_15");
        }
        if (rule16FeeAmount(fxTrade)) {
            problems.add("FX_TRA_16");
        }
        if (rule17Score(fxTrade)) {
            problems.add("FX_TRA_17");
        }
        if (rule18Attempts(fxTrade)) {
            problems.add("FX_TRA_18");
        }
        if (rule19RatePercent(fxTrade)) {
            problems.add("FX_TRA_19");
        }
        if (rule20LimitAmount(fxTrade)) {
            problems.add("FX_TRA_20");
        }
        if (rule21Amount(fxTrade)) {
            problems.add("FX_TRA_21");
        }
        if (rule22Term(fxTrade)) {
            problems.add("FX_TRA_22");
        }
        if (rule23Priority(fxTrade)) {
            problems.add("FX_TRA_23");
        }
        if (rule24FeeAmount(fxTrade)) {
            problems.add("FX_TRA_24");
        }
        if (rule25Score(fxTrade)) {
            problems.add("FX_TRA_25");
        }
        if (rule26Attempts(fxTrade)) {
            problems.add("FX_TRA_26");
        }
        if (rule27RatePercent(fxTrade)) {
            problems.add("FX_TRA_27");
        }
        if (rule28LimitAmount(fxTrade)) {
            problems.add("FX_TRA_28");
        }
        if (rule29Amount(fxTrade)) {
            problems.add("FX_TRA_29");
        }
        if (rule30Term(fxTrade)) {
            problems.add("FX_TRA_30");
        }
        if (rule31Priority(fxTrade)) {
            problems.add("FX_TRA_31");
        }
        if (rule32FeeAmount(fxTrade)) {
            problems.add("FX_TRA_32");
        }
        if (rule33Score(fxTrade)) {
            problems.add("FX_TRA_33");
        }
        if (rule34Attempts(fxTrade)) {
            problems.add("FX_TRA_34");
        }
        if (rule35RatePercent(fxTrade)) {
            problems.add("FX_TRA_35");
        }
        if (rule36LimitAmount(fxTrade)) {
            problems.add("FX_TRA_36");
        }
        if (rule37Amount(fxTrade)) {
            problems.add("FX_TRA_37");
        }
        if (rule38Term(fxTrade)) {
            problems.add("FX_TRA_38");
        }
        if (rule39Priority(fxTrade)) {
            problems.add("FX_TRA_39");
        }
        if (rule40FeeAmount(fxTrade)) {
            problems.add("FX_TRA_40");
        }
        if (rule41Score(fxTrade)) {
            problems.add("FX_TRA_41");
        }
        if (rule42Attempts(fxTrade)) {
            problems.add("FX_TRA_42");
        }
        if (rule43RatePercent(fxTrade)) {
            problems.add("FX_TRA_43");
        }
        if (rule44LimitAmount(fxTrade)) {
            problems.add("FX_TRA_44");
        }
        if (rule45Amount(fxTrade)) {
            problems.add("FX_TRA_45");
        }
        if (rule46Term(fxTrade)) {
            problems.add("FX_TRA_46");
        }
        if (rule47Priority(fxTrade)) {
            problems.add("FX_TRA_47");
        }
        if (rule48FeeAmount(fxTrade)) {
            problems.add("FX_TRA_48");
        }
        if (rule49Score(fxTrade)) {
            problems.add("FX_TRA_49");
        }
        if (rule50Attempts(fxTrade)) {
            problems.add("FX_TRA_50");
        }
        if (rule51RatePercent(fxTrade)) {
            problems.add("FX_TRA_51");
        }
        if (rule52LimitAmount(fxTrade)) {
            problems.add("FX_TRA_52");
        }
        if (rule53Amount(fxTrade)) {
            problems.add("FX_TRA_53");
        }
        if (rule54Term(fxTrade)) {
            problems.add("FX_TRA_54");
        }
        if (rule55Priority(fxTrade)) {
            problems.add("FX_TRA_55");
        }
        if (rule56FeeAmount(fxTrade)) {
            problems.add("FX_TRA_56");
        }
        if (rule57Score(fxTrade)) {
            problems.add("FX_TRA_57");
        }
        if (rule58Attempts(fxTrade)) {
            problems.add("FX_TRA_58");
        }
        if (rule59RatePercent(fxTrade)) {
            problems.add("FX_TRA_59");
        }
        if (rule60LimitAmount(fxTrade)) {
            problems.add("FX_TRA_60");
        }
        if (rule61Amount(fxTrade)) {
            problems.add("FX_TRA_61");
        }
        if (rule62Term(fxTrade)) {
            problems.add("FX_TRA_62");
        }
        if (rule63Priority(fxTrade)) {
            problems.add("FX_TRA_63");
        }
        if (rule64FeeAmount(fxTrade)) {
            problems.add("FX_TRA_64");
        }
        if (rule65Score(fxTrade)) {
            problems.add("FX_TRA_65");
        }
        if (rule66Attempts(fxTrade)) {
            problems.add("FX_TRA_66");
        }
        if (rule67RatePercent(fxTrade)) {
            problems.add("FX_TRA_67");
        }
        if (rule68LimitAmount(fxTrade)) {
            problems.add("FX_TRA_68");
        }
        if (rule69Amount(fxTrade)) {
            problems.add("FX_TRA_69");
        }
        if (rule70Term(fxTrade)) {
            problems.add("FX_TRA_70");
        }
        if (rule71Priority(fxTrade)) {
            problems.add("FX_TRA_71");
        }
        if (rule72FeeAmount(fxTrade)) {
            problems.add("FX_TRA_72");
        }
        if (rule73Score(fxTrade)) {
            problems.add("FX_TRA_73");
        }
        if (rule74Attempts(fxTrade)) {
            problems.add("FX_TRA_74");
        }
        if (rule75RatePercent(fxTrade)) {
            problems.add("FX_TRA_75");
        }
        if (rule76LimitAmount(fxTrade)) {
            problems.add("FX_TRA_76");
        }
        if (rule77Amount(fxTrade)) {
            problems.add("FX_TRA_77");
        }
        if (rule78Term(fxTrade)) {
            problems.add("FX_TRA_78");
        }
        if (rule79Priority(fxTrade)) {
            problems.add("FX_TRA_79");
        }
        if (rule80FeeAmount(fxTrade)) {
            problems.add("FX_TRA_80");
        }
        if (rule81Score(fxTrade)) {
            problems.add("FX_TRA_81");
        }
        if (rule82Attempts(fxTrade)) {
            problems.add("FX_TRA_82");
        }
        if (rule83RatePercent(fxTrade)) {
            problems.add("FX_TRA_83");
        }
        if (rule84LimitAmount(fxTrade)) {
            problems.add("FX_TRA_84");
        }
        if (rule85Amount(fxTrade)) {
            problems.add("FX_TRA_85");
        }
        if (rule86Term(fxTrade)) {
            problems.add("FX_TRA_86");
        }
        if (rule87Priority(fxTrade)) {
            problems.add("FX_TRA_87");
        }
        if (rule88FeeAmount(fxTrade)) {
            problems.add("FX_TRA_88");
        }
        if (rule89Score(fxTrade)) {
            problems.add("FX_TRA_89");
        }
        if (rule90Attempts(fxTrade)) {
            problems.add("FX_TRA_90");
        }
        if (rule91RatePercent(fxTrade)) {
            problems.add("FX_TRA_91");
        }
        if (rule92LimitAmount(fxTrade)) {
            problems.add("FX_TRA_92");
        }
        if (rule93Amount(fxTrade)) {
            problems.add("FX_TRA_93");
        }
        if (rule94Term(fxTrade)) {
            problems.add("FX_TRA_94");
        }
        if (rule95Priority(fxTrade)) {
            problems.add("FX_TRA_95");
        }
        if (rule96FeeAmount(fxTrade)) {
            problems.add("FX_TRA_96");
        }
        if (rule97Score(fxTrade)) {
            problems.add("FX_TRA_97");
        }
        return problems;
    }

    /** FX_TRA_01: score >= 10. */
    boolean rule1Score(FxTrade fxTrade) {
        return fxTrade.getScore() >= 10;
    }

    /** FX_TRA_02: attempts >= 2. */
    boolean rule2Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 2;
    }

    /** FX_TRA_03: ratePercent >= 2.12. */
    boolean rule3RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("2.12")) >= 0;
    }

    /** FX_TRA_04: limitAmount >= 500. */
    boolean rule4LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** FX_TRA_05: amount < 2500. */
    boolean rule5Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** FX_TRA_06: term < 21. */
    boolean rule6Term(FxTrade fxTrade) {
        return fxTrade.getTerm() < 21;
    }

    /** FX_TRA_07: priority > 8. */
    boolean rule7Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() > 8;
    }

    /** FX_TRA_08: feeAmount > 25000. */
    boolean rule8FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** FX_TRA_09: score > 10. */
    boolean rule9Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 10;
    }

    /** FX_TRA_10: attempts < 34. */
    boolean rule10Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 34;
    }

    /** FX_TRA_11: ratePercent < 29.66. */
    boolean rule11RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("29.66")) < 0;
    }

    /** FX_TRA_12: limitAmount < 2500. */
    boolean rule12LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** FX_TRA_13: amount >= 1000. */
    boolean rule13Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** FX_TRA_14: term < 16. */
    boolean rule14Term(FxTrade fxTrade) {
        return fxTrade.getTerm() < 16;
    }

    /** FX_TRA_15: priority > 34. */
    boolean rule15Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() > 34;
    }

    /** FX_TRA_16: feeAmount < 1000. */
    boolean rule16FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** FX_TRA_17: score < 18. */
    boolean rule17Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 18;
    }

    /** FX_TRA_18: attempts >= 3. */
    boolean rule18Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 3;
    }

    /** FX_TRA_19: ratePercent > 19.52. */
    boolean rule19RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("19.52")) > 0;
    }

    /** FX_TRA_20: limitAmount >= 2500. */
    boolean rule20LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_TRA_21: amount > 25000. */
    boolean rule21Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** FX_TRA_22: term >= 22. */
    boolean rule22Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 22;
    }

    /** FX_TRA_23: priority >= 22. */
    boolean rule23Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() >= 22;
    }

    /** FX_TRA_24: feeAmount < 10000. */
    boolean rule24FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_TRA_25: score >= 10. */
    boolean rule25Score(FxTrade fxTrade) {
        return fxTrade.getScore() >= 10;
    }

    /** FX_TRA_26: attempts > 16. */
    boolean rule26Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 16;
    }

    /** FX_TRA_27: ratePercent >= 20.0. */
    boolean rule27RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("20.0")) >= 0;
    }

    /** FX_TRA_28: limitAmount > 5000. */
    boolean rule28LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** FX_TRA_29: amount >= 250. */
    boolean rule29Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** FX_TRA_30: term > 33. */
    boolean rule30Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 33;
    }

    /** FX_TRA_31: priority >= 28. */
    boolean rule31Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() >= 28;
    }

    /** FX_TRA_32: feeAmount >= 25000. */
    boolean rule32FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** FX_TRA_33: score > 10. */
    boolean rule33Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 10;
    }

    /** FX_TRA_34: attempts > 31. */
    boolean rule34Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 31;
    }

    /** FX_TRA_35: ratePercent >= 23.6. */
    boolean rule35RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("23.6")) >= 0;
    }

    /** FX_TRA_36: limitAmount < 10000. */
    boolean rule36LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_TRA_37: amount < 10000. */
    boolean rule37Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_TRA_38: term >= 39. */
    boolean rule38Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 39;
    }

    /** FX_TRA_39: priority > 12. */
    boolean rule39Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() > 12;
    }

    /** FX_TRA_40: feeAmount > 5000. */
    boolean rule40FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** FX_TRA_41: score < 32. */
    boolean rule41Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 32;
    }

    /** FX_TRA_42: attempts > 31. */
    boolean rule42Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 31;
    }

    /** FX_TRA_43: ratePercent >= 28.83. */
    boolean rule43RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("28.83")) >= 0;
    }

    /** FX_TRA_44: limitAmount > 500. */
    boolean rule44LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_TRA_45: amount > 2500. */
    boolean rule45Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** FX_TRA_46: term >= 39. */
    boolean rule46Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 39;
    }

    /** FX_TRA_47: priority > 26. */
    boolean rule47Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() > 26;
    }

    /** FX_TRA_48: feeAmount >= 250. */
    boolean rule48FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** FX_TRA_49: score > 34. */
    boolean rule49Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 34;
    }

    /** FX_TRA_50: attempts >= 11. */
    boolean rule50Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 11;
    }

    /** FX_TRA_51: ratePercent < 21.28. */
    boolean rule51RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("21.28")) < 0;
    }

    /** FX_TRA_52: limitAmount >= 500. */
    boolean rule52LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** FX_TRA_53: amount < 25000. */
    boolean rule53Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** FX_TRA_54: term >= 15. */
    boolean rule54Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 15;
    }

    /** FX_TRA_55: priority < 7. */
    boolean rule55Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 7;
    }

    /** FX_TRA_56: feeAmount < 25000. */
    boolean rule56FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** FX_TRA_57: score >= 31. */
    boolean rule57Score(FxTrade fxTrade) {
        return fxTrade.getScore() >= 31;
    }

    /** FX_TRA_58: attempts > 32. */
    boolean rule58Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 32;
    }

    /** FX_TRA_59: ratePercent < 3.1. */
    boolean rule59RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("3.1")) < 0;
    }

    /** FX_TRA_60: limitAmount < 1000. */
    boolean rule60LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** FX_TRA_61: amount >= 500. */
    boolean rule61Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** FX_TRA_62: term < 6. */
    boolean rule62Term(FxTrade fxTrade) {
        return fxTrade.getTerm() < 6;
    }

    /** FX_TRA_63: priority < 33. */
    boolean rule63Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 33;
    }

    /** FX_TRA_64: feeAmount < 5000. */
    boolean rule64FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** FX_TRA_65: score < 6. */
    boolean rule65Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 6;
    }

    /** FX_TRA_66: attempts < 33. */
    boolean rule66Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 33;
    }

    /** FX_TRA_67: ratePercent < 9.93. */
    boolean rule67RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("9.93")) < 0;
    }

    /** FX_TRA_68: limitAmount < 250. */
    boolean rule68LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** FX_TRA_69: amount > 2500. */
    boolean rule69Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** FX_TRA_70: term < 23. */
    boolean rule70Term(FxTrade fxTrade) {
        return fxTrade.getTerm() < 23;
    }

    /** FX_TRA_71: priority >= 21. */
    boolean rule71Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() >= 21;
    }

    /** FX_TRA_72: feeAmount < 25000. */
    boolean rule72FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** FX_TRA_73: score < 30. */
    boolean rule73Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 30;
    }

    /** FX_TRA_74: attempts < 31. */
    boolean rule74Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 31;
    }

    /** FX_TRA_75: ratePercent < 3.38. */
    boolean rule75RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("3.38")) < 0;
    }

    /** FX_TRA_76: limitAmount > 250. */
    boolean rule76LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** FX_TRA_77: amount >= 2500. */
    boolean rule77Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_TRA_78: term >= 19. */
    boolean rule78Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 19;
    }

    /** FX_TRA_79: priority > 12. */
    boolean rule79Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() > 12;
    }

    /** FX_TRA_80: feeAmount > 5000. */
    boolean rule80FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** FX_TRA_81: score >= 26. */
    boolean rule81Score(FxTrade fxTrade) {
        return fxTrade.getScore() >= 26;
    }

    /** FX_TRA_82: attempts > 18. */
    boolean rule82Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 18;
    }

    /** FX_TRA_83: ratePercent < 11.56. */
    boolean rule83RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("11.56")) < 0;
    }

    /** FX_TRA_84: limitAmount >= 5000. */
    boolean rule84LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** FX_TRA_85: amount > 5000. */
    boolean rule85Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** FX_TRA_86: term < 2. */
    boolean rule86Term(FxTrade fxTrade) {
        return fxTrade.getTerm() < 2;
    }

    /** FX_TRA_87: priority < 21. */
    boolean rule87Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 21;
    }

    /** FX_TRA_88: feeAmount >= 2500. */
    boolean rule88FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_TRA_89: score > 37. */
    boolean rule89Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 37;
    }

    /** FX_TRA_90: attempts < 32. */
    boolean rule90Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 32;
    }

    /** FX_TRA_91: ratePercent > 26.73. */
    boolean rule91RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("26.73")) > 0;
    }

    /** FX_TRA_92: limitAmount < 500. */
    boolean rule92LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_TRA_93: amount > 250. */
    boolean rule93Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** FX_TRA_94: term >= 19. */
    boolean rule94Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 19;
    }

    /** FX_TRA_95: priority > 25. */
    boolean rule95Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() > 25;
    }

    /** FX_TRA_96: feeAmount > 2500. */
    boolean rule96FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** FX_TRA_97: score >= 25. */
    boolean rule97Score(FxTrade fxTrade) {
        return fxTrade.getScore() >= 25;
    }
}

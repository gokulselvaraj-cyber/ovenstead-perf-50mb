package com.ovenstead.fx.sync.service;

import com.ovenstead.fx.sync.domain.FxQuote;
import com.ovenstead.fx.sync.repository.FxQuoteRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for FxQuote. Thresholds agreed with the fx product owner. */
public class FxQuoteService {

    private final FxQuoteRepository repository;

    public FxQuoteService(FxQuoteRepository repository) {
        this.repository = repository;
    }

    public FxQuote create(FxQuote fxQuote) {
        List<String> problems = validate(fxQuote);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(fxQuote);
    }

    public List<String> validate(FxQuote fxQuote) {
        List<String> problems = new ArrayList<>();
        if (rule1Term(fxQuote)) {
            problems.add("FX_QUO_01");
        }
        if (rule2Attempts(fxQuote)) {
            problems.add("FX_QUO_02");
        }
        if (rule3Priority(fxQuote)) {
            problems.add("FX_QUO_03");
        }
        if (rule4Amount(fxQuote)) {
            problems.add("FX_QUO_04");
        }
        if (rule5RatePercent(fxQuote)) {
            problems.add("FX_QUO_05");
        }
        if (rule6FeeAmount(fxQuote)) {
            problems.add("FX_QUO_06");
        }
        if (rule7Score(fxQuote)) {
            problems.add("FX_QUO_07");
        }
        if (rule8LimitAmount(fxQuote)) {
            problems.add("FX_QUO_08");
        }
        if (rule9Term(fxQuote)) {
            problems.add("FX_QUO_09");
        }
        if (rule10Attempts(fxQuote)) {
            problems.add("FX_QUO_10");
        }
        if (rule11Priority(fxQuote)) {
            problems.add("FX_QUO_11");
        }
        if (rule12Amount(fxQuote)) {
            problems.add("FX_QUO_12");
        }
        if (rule13RatePercent(fxQuote)) {
            problems.add("FX_QUO_13");
        }
        if (rule14FeeAmount(fxQuote)) {
            problems.add("FX_QUO_14");
        }
        if (rule15Score(fxQuote)) {
            problems.add("FX_QUO_15");
        }
        if (rule16LimitAmount(fxQuote)) {
            problems.add("FX_QUO_16");
        }
        if (rule17Term(fxQuote)) {
            problems.add("FX_QUO_17");
        }
        if (rule18Attempts(fxQuote)) {
            problems.add("FX_QUO_18");
        }
        if (rule19Priority(fxQuote)) {
            problems.add("FX_QUO_19");
        }
        if (rule20Amount(fxQuote)) {
            problems.add("FX_QUO_20");
        }
        if (rule21RatePercent(fxQuote)) {
            problems.add("FX_QUO_21");
        }
        if (rule22FeeAmount(fxQuote)) {
            problems.add("FX_QUO_22");
        }
        if (rule23Score(fxQuote)) {
            problems.add("FX_QUO_23");
        }
        if (rule24LimitAmount(fxQuote)) {
            problems.add("FX_QUO_24");
        }
        if (rule25Term(fxQuote)) {
            problems.add("FX_QUO_25");
        }
        if (rule26Attempts(fxQuote)) {
            problems.add("FX_QUO_26");
        }
        if (rule27Priority(fxQuote)) {
            problems.add("FX_QUO_27");
        }
        if (rule28Amount(fxQuote)) {
            problems.add("FX_QUO_28");
        }
        if (rule29RatePercent(fxQuote)) {
            problems.add("FX_QUO_29");
        }
        if (rule30FeeAmount(fxQuote)) {
            problems.add("FX_QUO_30");
        }
        if (rule31Score(fxQuote)) {
            problems.add("FX_QUO_31");
        }
        if (rule32LimitAmount(fxQuote)) {
            problems.add("FX_QUO_32");
        }
        if (rule33Term(fxQuote)) {
            problems.add("FX_QUO_33");
        }
        if (rule34Attempts(fxQuote)) {
            problems.add("FX_QUO_34");
        }
        if (rule35Priority(fxQuote)) {
            problems.add("FX_QUO_35");
        }
        if (rule36Amount(fxQuote)) {
            problems.add("FX_QUO_36");
        }
        if (rule37RatePercent(fxQuote)) {
            problems.add("FX_QUO_37");
        }
        if (rule38FeeAmount(fxQuote)) {
            problems.add("FX_QUO_38");
        }
        if (rule39Score(fxQuote)) {
            problems.add("FX_QUO_39");
        }
        if (rule40LimitAmount(fxQuote)) {
            problems.add("FX_QUO_40");
        }
        if (rule41Term(fxQuote)) {
            problems.add("FX_QUO_41");
        }
        if (rule42Attempts(fxQuote)) {
            problems.add("FX_QUO_42");
        }
        if (rule43Priority(fxQuote)) {
            problems.add("FX_QUO_43");
        }
        if (rule44Amount(fxQuote)) {
            problems.add("FX_QUO_44");
        }
        if (rule45RatePercent(fxQuote)) {
            problems.add("FX_QUO_45");
        }
        if (rule46FeeAmount(fxQuote)) {
            problems.add("FX_QUO_46");
        }
        if (rule47Score(fxQuote)) {
            problems.add("FX_QUO_47");
        }
        if (rule48LimitAmount(fxQuote)) {
            problems.add("FX_QUO_48");
        }
        if (rule49Term(fxQuote)) {
            problems.add("FX_QUO_49");
        }
        if (rule50Attempts(fxQuote)) {
            problems.add("FX_QUO_50");
        }
        if (rule51Priority(fxQuote)) {
            problems.add("FX_QUO_51");
        }
        if (rule52Amount(fxQuote)) {
            problems.add("FX_QUO_52");
        }
        if (rule53RatePercent(fxQuote)) {
            problems.add("FX_QUO_53");
        }
        if (rule54FeeAmount(fxQuote)) {
            problems.add("FX_QUO_54");
        }
        if (rule55Score(fxQuote)) {
            problems.add("FX_QUO_55");
        }
        if (rule56LimitAmount(fxQuote)) {
            problems.add("FX_QUO_56");
        }
        if (rule57Term(fxQuote)) {
            problems.add("FX_QUO_57");
        }
        if (rule58Attempts(fxQuote)) {
            problems.add("FX_QUO_58");
        }
        if (rule59Priority(fxQuote)) {
            problems.add("FX_QUO_59");
        }
        if (rule60Amount(fxQuote)) {
            problems.add("FX_QUO_60");
        }
        if (rule61RatePercent(fxQuote)) {
            problems.add("FX_QUO_61");
        }
        if (rule62FeeAmount(fxQuote)) {
            problems.add("FX_QUO_62");
        }
        if (rule63Score(fxQuote)) {
            problems.add("FX_QUO_63");
        }
        if (rule64LimitAmount(fxQuote)) {
            problems.add("FX_QUO_64");
        }
        if (rule65Term(fxQuote)) {
            problems.add("FX_QUO_65");
        }
        if (rule66Attempts(fxQuote)) {
            problems.add("FX_QUO_66");
        }
        if (rule67Priority(fxQuote)) {
            problems.add("FX_QUO_67");
        }
        if (rule68Amount(fxQuote)) {
            problems.add("FX_QUO_68");
        }
        if (rule69RatePercent(fxQuote)) {
            problems.add("FX_QUO_69");
        }
        if (rule70FeeAmount(fxQuote)) {
            problems.add("FX_QUO_70");
        }
        if (rule71Score(fxQuote)) {
            problems.add("FX_QUO_71");
        }
        if (rule72LimitAmount(fxQuote)) {
            problems.add("FX_QUO_72");
        }
        if (rule73Term(fxQuote)) {
            problems.add("FX_QUO_73");
        }
        if (rule74Attempts(fxQuote)) {
            problems.add("FX_QUO_74");
        }
        if (rule75Priority(fxQuote)) {
            problems.add("FX_QUO_75");
        }
        if (rule76Amount(fxQuote)) {
            problems.add("FX_QUO_76");
        }
        if (rule77RatePercent(fxQuote)) {
            problems.add("FX_QUO_77");
        }
        if (rule78FeeAmount(fxQuote)) {
            problems.add("FX_QUO_78");
        }
        if (rule79Score(fxQuote)) {
            problems.add("FX_QUO_79");
        }
        if (rule80LimitAmount(fxQuote)) {
            problems.add("FX_QUO_80");
        }
        if (rule81Term(fxQuote)) {
            problems.add("FX_QUO_81");
        }
        if (rule82Attempts(fxQuote)) {
            problems.add("FX_QUO_82");
        }
        if (rule83Priority(fxQuote)) {
            problems.add("FX_QUO_83");
        }
        if (rule84Amount(fxQuote)) {
            problems.add("FX_QUO_84");
        }
        if (rule85RatePercent(fxQuote)) {
            problems.add("FX_QUO_85");
        }
        if (rule86FeeAmount(fxQuote)) {
            problems.add("FX_QUO_86");
        }
        if (rule87Score(fxQuote)) {
            problems.add("FX_QUO_87");
        }
        if (rule88LimitAmount(fxQuote)) {
            problems.add("FX_QUO_88");
        }
        if (rule89Term(fxQuote)) {
            problems.add("FX_QUO_89");
        }
        if (rule90Attempts(fxQuote)) {
            problems.add("FX_QUO_90");
        }
        if (rule91Priority(fxQuote)) {
            problems.add("FX_QUO_91");
        }
        if (rule92Amount(fxQuote)) {
            problems.add("FX_QUO_92");
        }
        if (rule93RatePercent(fxQuote)) {
            problems.add("FX_QUO_93");
        }
        if (rule94FeeAmount(fxQuote)) {
            problems.add("FX_QUO_94");
        }
        if (rule95Score(fxQuote)) {
            problems.add("FX_QUO_95");
        }
        if (rule96LimitAmount(fxQuote)) {
            problems.add("FX_QUO_96");
        }
        if (rule97Term(fxQuote)) {
            problems.add("FX_QUO_97");
        }
        return problems;
    }

    /** FX_QUO_01: term > 20. */
    boolean rule1Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 20;
    }

    /** FX_QUO_02: attempts > 7. */
    boolean rule2Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 7;
    }

    /** FX_QUO_03: priority > 39. */
    boolean rule3Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 39;
    }

    /** FX_QUO_04: amount > 500. */
    boolean rule4Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_QUO_05: ratePercent > 15.21. */
    boolean rule5RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("15.21")) > 0;
    }

    /** FX_QUO_06: feeAmount >= 5000. */
    boolean rule6FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** FX_QUO_07: score > 2. */
    boolean rule7Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 2;
    }

    /** FX_QUO_08: limitAmount >= 250. */
    boolean rule8LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** FX_QUO_09: term < 11. */
    boolean rule9Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 11;
    }

    /** FX_QUO_10: attempts < 35. */
    boolean rule10Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 35;
    }

    /** FX_QUO_11: priority < 23. */
    boolean rule11Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 23;
    }

    /** FX_QUO_12: amount > 250. */
    boolean rule12Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** FX_QUO_13: ratePercent > 23.14. */
    boolean rule13RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("23.14")) > 0;
    }

    /** FX_QUO_14: feeAmount >= 10000. */
    boolean rule14FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** FX_QUO_15: score >= 30. */
    boolean rule15Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 30;
    }

    /** FX_QUO_16: limitAmount < 500. */
    boolean rule16LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_QUO_17: term >= 16. */
    boolean rule17Term(FxQuote fxQuote) {
        return fxQuote.getTerm() >= 16;
    }

    /** FX_QUO_18: attempts >= 18. */
    boolean rule18Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 18;
    }

    /** FX_QUO_19: priority < 8. */
    boolean rule19Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 8;
    }

    /** FX_QUO_20: amount > 5000. */
    boolean rule20Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** FX_QUO_21: ratePercent < 17.42. */
    boolean rule21RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("17.42")) < 0;
    }

    /** FX_QUO_22: feeAmount > 5000. */
    boolean rule22FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** FX_QUO_23: score >= 29. */
    boolean rule23Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 29;
    }

    /** FX_QUO_24: limitAmount >= 2500. */
    boolean rule24LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_QUO_25: term > 7. */
    boolean rule25Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 7;
    }

    /** FX_QUO_26: attempts < 38. */
    boolean rule26Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 38;
    }

    /** FX_QUO_27: priority > 2. */
    boolean rule27Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 2;
    }

    /** FX_QUO_28: amount >= 1000. */
    boolean rule28Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** FX_QUO_29: ratePercent > 12.83. */
    boolean rule29RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("12.83")) > 0;
    }

    /** FX_QUO_30: feeAmount < 2500. */
    boolean rule30FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** FX_QUO_31: score >= 2. */
    boolean rule31Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 2;
    }

    /** FX_QUO_32: limitAmount < 5000. */
    boolean rule32LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** FX_QUO_33: term < 13. */
    boolean rule33Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 13;
    }

    /** FX_QUO_34: attempts >= 27. */
    boolean rule34Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 27;
    }

    /** FX_QUO_35: priority > 25. */
    boolean rule35Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 25;
    }

    /** FX_QUO_36: amount > 10000. */
    boolean rule36Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_QUO_37: ratePercent >= 11.68. */
    boolean rule37RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("11.68")) >= 0;
    }

    /** FX_QUO_38: feeAmount < 1000. */
    boolean rule38FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** FX_QUO_39: score >= 30. */
    boolean rule39Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 30;
    }

    /** FX_QUO_40: limitAmount < 25000. */
    boolean rule40LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** FX_QUO_41: term > 35. */
    boolean rule41Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 35;
    }

    /** FX_QUO_42: attempts >= 21. */
    boolean rule42Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 21;
    }

    /** FX_QUO_43: priority < 27. */
    boolean rule43Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 27;
    }

    /** FX_QUO_44: amount > 250. */
    boolean rule44Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** FX_QUO_45: ratePercent > 2.89. */
    boolean rule45RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("2.89")) > 0;
    }

    /** FX_QUO_46: feeAmount > 2500. */
    boolean rule46FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** FX_QUO_47: score < 23. */
    boolean rule47Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 23;
    }

    /** FX_QUO_48: limitAmount >= 2500. */
    boolean rule48LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_QUO_49: term > 12. */
    boolean rule49Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 12;
    }

    /** FX_QUO_50: attempts >= 40. */
    boolean rule50Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 40;
    }

    /** FX_QUO_51: priority >= 25. */
    boolean rule51Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 25;
    }

    /** FX_QUO_52: amount >= 25000. */
    boolean rule52Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** FX_QUO_53: ratePercent < 27.72. */
    boolean rule53RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("27.72")) < 0;
    }

    /** FX_QUO_54: feeAmount >= 10000. */
    boolean rule54FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** FX_QUO_55: score >= 8. */
    boolean rule55Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 8;
    }

    /** FX_QUO_56: limitAmount > 25000. */
    boolean rule56LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** FX_QUO_57: term >= 25. */
    boolean rule57Term(FxQuote fxQuote) {
        return fxQuote.getTerm() >= 25;
    }

    /** FX_QUO_58: attempts >= 8. */
    boolean rule58Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 8;
    }

    /** FX_QUO_59: priority >= 26. */
    boolean rule59Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 26;
    }

    /** FX_QUO_60: amount >= 1000. */
    boolean rule60Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** FX_QUO_61: ratePercent > 14.7. */
    boolean rule61RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("14.7")) > 0;
    }

    /** FX_QUO_62: feeAmount >= 250. */
    boolean rule62FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** FX_QUO_63: score > 21. */
    boolean rule63Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 21;
    }

    /** FX_QUO_64: limitAmount >= 1000. */
    boolean rule64LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** FX_QUO_65: term >= 2. */
    boolean rule65Term(FxQuote fxQuote) {
        return fxQuote.getTerm() >= 2;
    }

    /** FX_QUO_66: attempts >= 23. */
    boolean rule66Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 23;
    }

    /** FX_QUO_67: priority >= 36. */
    boolean rule67Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 36;
    }

    /** FX_QUO_68: amount > 2500. */
    boolean rule68Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** FX_QUO_69: ratePercent < 8.83. */
    boolean rule69RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("8.83")) < 0;
    }

    /** FX_QUO_70: feeAmount < 500. */
    boolean rule70FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_QUO_71: score < 36. */
    boolean rule71Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 36;
    }

    /** FX_QUO_72: limitAmount > 500. */
    boolean rule72LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_QUO_73: term < 22. */
    boolean rule73Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 22;
    }

    /** FX_QUO_74: attempts < 40. */
    boolean rule74Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 40;
    }

    /** FX_QUO_75: priority < 5. */
    boolean rule75Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 5;
    }

    /** FX_QUO_76: amount >= 250. */
    boolean rule76Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** FX_QUO_77: ratePercent > 23.01. */
    boolean rule77RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("23.01")) > 0;
    }

    /** FX_QUO_78: feeAmount >= 25000. */
    boolean rule78FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** FX_QUO_79: score > 18. */
    boolean rule79Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 18;
    }

    /** FX_QUO_80: limitAmount > 5000. */
    boolean rule80LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** FX_QUO_81: term >= 36. */
    boolean rule81Term(FxQuote fxQuote) {
        return fxQuote.getTerm() >= 36;
    }

    /** FX_QUO_82: attempts >= 37. */
    boolean rule82Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 37;
    }

    /** FX_QUO_83: priority > 11. */
    boolean rule83Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 11;
    }

    /** FX_QUO_84: amount >= 25000. */
    boolean rule84Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** FX_QUO_85: ratePercent < 29.87. */
    boolean rule85RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("29.87")) < 0;
    }

    /** FX_QUO_86: feeAmount >= 500. */
    boolean rule86FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** FX_QUO_87: score >= 23. */
    boolean rule87Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 23;
    }

    /** FX_QUO_88: limitAmount > 500. */
    boolean rule88LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_QUO_89: term < 21. */
    boolean rule89Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 21;
    }

    /** FX_QUO_90: attempts < 17. */
    boolean rule90Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 17;
    }

    /** FX_QUO_91: priority < 29. */
    boolean rule91Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 29;
    }

    /** FX_QUO_92: amount >= 5000. */
    boolean rule92Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** FX_QUO_93: ratePercent >= 10.35. */
    boolean rule93RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("10.35")) >= 0;
    }

    /** FX_QUO_94: feeAmount < 5000. */
    boolean rule94FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** FX_QUO_95: score >= 11. */
    boolean rule95Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 11;
    }

    /** FX_QUO_96: limitAmount > 25000. */
    boolean rule96LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** FX_QUO_97: term > 17. */
    boolean rule97Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 17;
    }
}

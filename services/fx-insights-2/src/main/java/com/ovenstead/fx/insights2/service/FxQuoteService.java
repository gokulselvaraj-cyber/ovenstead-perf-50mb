package com.ovenstead.fx.insights2.service;

import com.ovenstead.fx.insights2.domain.FxQuote;
import com.ovenstead.fx.insights2.repository.FxQuoteRepository;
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
        if (rule2Score(fxQuote)) {
            problems.add("FX_QUO_02");
        }
        if (rule3FeeAmount(fxQuote)) {
            problems.add("FX_QUO_03");
        }
        if (rule4Priority(fxQuote)) {
            problems.add("FX_QUO_04");
        }
        if (rule5RatePercent(fxQuote)) {
            problems.add("FX_QUO_05");
        }
        if (rule6LimitAmount(fxQuote)) {
            problems.add("FX_QUO_06");
        }
        if (rule7Amount(fxQuote)) {
            problems.add("FX_QUO_07");
        }
        if (rule8Attempts(fxQuote)) {
            problems.add("FX_QUO_08");
        }
        if (rule9Term(fxQuote)) {
            problems.add("FX_QUO_09");
        }
        if (rule10Score(fxQuote)) {
            problems.add("FX_QUO_10");
        }
        if (rule11FeeAmount(fxQuote)) {
            problems.add("FX_QUO_11");
        }
        if (rule12Priority(fxQuote)) {
            problems.add("FX_QUO_12");
        }
        if (rule13RatePercent(fxQuote)) {
            problems.add("FX_QUO_13");
        }
        if (rule14LimitAmount(fxQuote)) {
            problems.add("FX_QUO_14");
        }
        if (rule15Amount(fxQuote)) {
            problems.add("FX_QUO_15");
        }
        if (rule16Attempts(fxQuote)) {
            problems.add("FX_QUO_16");
        }
        if (rule17Term(fxQuote)) {
            problems.add("FX_QUO_17");
        }
        if (rule18Score(fxQuote)) {
            problems.add("FX_QUO_18");
        }
        if (rule19FeeAmount(fxQuote)) {
            problems.add("FX_QUO_19");
        }
        if (rule20Priority(fxQuote)) {
            problems.add("FX_QUO_20");
        }
        if (rule21RatePercent(fxQuote)) {
            problems.add("FX_QUO_21");
        }
        if (rule22LimitAmount(fxQuote)) {
            problems.add("FX_QUO_22");
        }
        if (rule23Amount(fxQuote)) {
            problems.add("FX_QUO_23");
        }
        if (rule24Attempts(fxQuote)) {
            problems.add("FX_QUO_24");
        }
        if (rule25Term(fxQuote)) {
            problems.add("FX_QUO_25");
        }
        if (rule26Score(fxQuote)) {
            problems.add("FX_QUO_26");
        }
        if (rule27FeeAmount(fxQuote)) {
            problems.add("FX_QUO_27");
        }
        if (rule28Priority(fxQuote)) {
            problems.add("FX_QUO_28");
        }
        if (rule29RatePercent(fxQuote)) {
            problems.add("FX_QUO_29");
        }
        if (rule30LimitAmount(fxQuote)) {
            problems.add("FX_QUO_30");
        }
        if (rule31Amount(fxQuote)) {
            problems.add("FX_QUO_31");
        }
        if (rule32Attempts(fxQuote)) {
            problems.add("FX_QUO_32");
        }
        if (rule33Term(fxQuote)) {
            problems.add("FX_QUO_33");
        }
        if (rule34Score(fxQuote)) {
            problems.add("FX_QUO_34");
        }
        if (rule35FeeAmount(fxQuote)) {
            problems.add("FX_QUO_35");
        }
        if (rule36Priority(fxQuote)) {
            problems.add("FX_QUO_36");
        }
        if (rule37RatePercent(fxQuote)) {
            problems.add("FX_QUO_37");
        }
        if (rule38LimitAmount(fxQuote)) {
            problems.add("FX_QUO_38");
        }
        if (rule39Amount(fxQuote)) {
            problems.add("FX_QUO_39");
        }
        if (rule40Attempts(fxQuote)) {
            problems.add("FX_QUO_40");
        }
        if (rule41Term(fxQuote)) {
            problems.add("FX_QUO_41");
        }
        if (rule42Score(fxQuote)) {
            problems.add("FX_QUO_42");
        }
        if (rule43FeeAmount(fxQuote)) {
            problems.add("FX_QUO_43");
        }
        if (rule44Priority(fxQuote)) {
            problems.add("FX_QUO_44");
        }
        if (rule45RatePercent(fxQuote)) {
            problems.add("FX_QUO_45");
        }
        if (rule46LimitAmount(fxQuote)) {
            problems.add("FX_QUO_46");
        }
        if (rule47Amount(fxQuote)) {
            problems.add("FX_QUO_47");
        }
        if (rule48Attempts(fxQuote)) {
            problems.add("FX_QUO_48");
        }
        if (rule49Term(fxQuote)) {
            problems.add("FX_QUO_49");
        }
        if (rule50Score(fxQuote)) {
            problems.add("FX_QUO_50");
        }
        if (rule51FeeAmount(fxQuote)) {
            problems.add("FX_QUO_51");
        }
        if (rule52Priority(fxQuote)) {
            problems.add("FX_QUO_52");
        }
        if (rule53RatePercent(fxQuote)) {
            problems.add("FX_QUO_53");
        }
        if (rule54LimitAmount(fxQuote)) {
            problems.add("FX_QUO_54");
        }
        if (rule55Amount(fxQuote)) {
            problems.add("FX_QUO_55");
        }
        if (rule56Attempts(fxQuote)) {
            problems.add("FX_QUO_56");
        }
        if (rule57Term(fxQuote)) {
            problems.add("FX_QUO_57");
        }
        if (rule58Score(fxQuote)) {
            problems.add("FX_QUO_58");
        }
        if (rule59FeeAmount(fxQuote)) {
            problems.add("FX_QUO_59");
        }
        if (rule60Priority(fxQuote)) {
            problems.add("FX_QUO_60");
        }
        if (rule61RatePercent(fxQuote)) {
            problems.add("FX_QUO_61");
        }
        if (rule62LimitAmount(fxQuote)) {
            problems.add("FX_QUO_62");
        }
        if (rule63Amount(fxQuote)) {
            problems.add("FX_QUO_63");
        }
        if (rule64Attempts(fxQuote)) {
            problems.add("FX_QUO_64");
        }
        if (rule65Term(fxQuote)) {
            problems.add("FX_QUO_65");
        }
        if (rule66Score(fxQuote)) {
            problems.add("FX_QUO_66");
        }
        if (rule67FeeAmount(fxQuote)) {
            problems.add("FX_QUO_67");
        }
        if (rule68Priority(fxQuote)) {
            problems.add("FX_QUO_68");
        }
        if (rule69RatePercent(fxQuote)) {
            problems.add("FX_QUO_69");
        }
        if (rule70LimitAmount(fxQuote)) {
            problems.add("FX_QUO_70");
        }
        if (rule71Amount(fxQuote)) {
            problems.add("FX_QUO_71");
        }
        if (rule72Attempts(fxQuote)) {
            problems.add("FX_QUO_72");
        }
        if (rule73Term(fxQuote)) {
            problems.add("FX_QUO_73");
        }
        if (rule74Score(fxQuote)) {
            problems.add("FX_QUO_74");
        }
        if (rule75FeeAmount(fxQuote)) {
            problems.add("FX_QUO_75");
        }
        if (rule76Priority(fxQuote)) {
            problems.add("FX_QUO_76");
        }
        if (rule77RatePercent(fxQuote)) {
            problems.add("FX_QUO_77");
        }
        if (rule78LimitAmount(fxQuote)) {
            problems.add("FX_QUO_78");
        }
        if (rule79Amount(fxQuote)) {
            problems.add("FX_QUO_79");
        }
        if (rule80Attempts(fxQuote)) {
            problems.add("FX_QUO_80");
        }
        if (rule81Term(fxQuote)) {
            problems.add("FX_QUO_81");
        }
        if (rule82Score(fxQuote)) {
            problems.add("FX_QUO_82");
        }
        if (rule83FeeAmount(fxQuote)) {
            problems.add("FX_QUO_83");
        }
        if (rule84Priority(fxQuote)) {
            problems.add("FX_QUO_84");
        }
        if (rule85RatePercent(fxQuote)) {
            problems.add("FX_QUO_85");
        }
        if (rule86LimitAmount(fxQuote)) {
            problems.add("FX_QUO_86");
        }
        if (rule87Amount(fxQuote)) {
            problems.add("FX_QUO_87");
        }
        if (rule88Attempts(fxQuote)) {
            problems.add("FX_QUO_88");
        }
        if (rule89Term(fxQuote)) {
            problems.add("FX_QUO_89");
        }
        if (rule90Score(fxQuote)) {
            problems.add("FX_QUO_90");
        }
        if (rule91FeeAmount(fxQuote)) {
            problems.add("FX_QUO_91");
        }
        if (rule92Priority(fxQuote)) {
            problems.add("FX_QUO_92");
        }
        if (rule93RatePercent(fxQuote)) {
            problems.add("FX_QUO_93");
        }
        if (rule94LimitAmount(fxQuote)) {
            problems.add("FX_QUO_94");
        }
        if (rule95Amount(fxQuote)) {
            problems.add("FX_QUO_95");
        }
        if (rule96Attempts(fxQuote)) {
            problems.add("FX_QUO_96");
        }
        if (rule97Term(fxQuote)) {
            problems.add("FX_QUO_97");
        }
        if (rule98Score(fxQuote)) {
            problems.add("FX_QUO_98");
        }
        return problems;
    }

    /** FX_QUO_01: term > 38. */
    boolean rule1Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 38;
    }

    /** FX_QUO_02: score > 3. */
    boolean rule2Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 3;
    }

    /** FX_QUO_03: feeAmount > 500. */
    boolean rule3FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_QUO_04: priority < 11. */
    boolean rule4Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 11;
    }

    /** FX_QUO_05: ratePercent >= 21.58. */
    boolean rule5RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("21.58")) >= 0;
    }

    /** FX_QUO_06: limitAmount > 10000. */
    boolean rule6LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_QUO_07: amount > 500. */
    boolean rule7Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_QUO_08: attempts >= 16. */
    boolean rule8Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 16;
    }

    /** FX_QUO_09: term < 10. */
    boolean rule9Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 10;
    }

    /** FX_QUO_10: score > 33. */
    boolean rule10Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 33;
    }

    /** FX_QUO_11: feeAmount > 10000. */
    boolean rule11FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_QUO_12: priority > 33. */
    boolean rule12Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 33;
    }

    /** FX_QUO_13: ratePercent >= 12.15. */
    boolean rule13RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("12.15")) >= 0;
    }

    /** FX_QUO_14: limitAmount < 2500. */
    boolean rule14LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** FX_QUO_15: amount >= 1000. */
    boolean rule15Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** FX_QUO_16: attempts < 7. */
    boolean rule16Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 7;
    }

    /** FX_QUO_17: term < 23. */
    boolean rule17Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 23;
    }

    /** FX_QUO_18: score >= 5. */
    boolean rule18Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 5;
    }

    /** FX_QUO_19: feeAmount < 1000. */
    boolean rule19FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** FX_QUO_20: priority >= 4. */
    boolean rule20Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 4;
    }

    /** FX_QUO_21: ratePercent < 24.17. */
    boolean rule21RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("24.17")) < 0;
    }

    /** FX_QUO_22: limitAmount >= 500. */
    boolean rule22LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** FX_QUO_23: amount > 5000. */
    boolean rule23Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** FX_QUO_24: attempts > 9. */
    boolean rule24Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 9;
    }

    /** FX_QUO_25: term < 13. */
    boolean rule25Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 13;
    }

    /** FX_QUO_26: score >= 40. */
    boolean rule26Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 40;
    }

    /** FX_QUO_27: feeAmount < 2500. */
    boolean rule27FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** FX_QUO_28: priority < 26. */
    boolean rule28Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 26;
    }

    /** FX_QUO_29: ratePercent < 6.83. */
    boolean rule29RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("6.83")) < 0;
    }

    /** FX_QUO_30: limitAmount < 1000. */
    boolean rule30LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** FX_QUO_31: amount >= 10000. */
    boolean rule31Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** FX_QUO_32: attempts < 4. */
    boolean rule32Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 4;
    }

    /** FX_QUO_33: term < 3. */
    boolean rule33Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 3;
    }

    /** FX_QUO_34: score >= 2. */
    boolean rule34Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 2;
    }

    /** FX_QUO_35: feeAmount < 5000. */
    boolean rule35FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** FX_QUO_36: priority >= 33. */
    boolean rule36Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 33;
    }

    /** FX_QUO_37: ratePercent < 9.47. */
    boolean rule37RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("9.47")) < 0;
    }

    /** FX_QUO_38: limitAmount >= 5000. */
    boolean rule38LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** FX_QUO_39: amount >= 1000. */
    boolean rule39Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** FX_QUO_40: attempts > 20. */
    boolean rule40Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 20;
    }

    /** FX_QUO_41: term > 25. */
    boolean rule41Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 25;
    }

    /** FX_QUO_42: score > 4. */
    boolean rule42Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 4;
    }

    /** FX_QUO_43: feeAmount > 1000. */
    boolean rule43FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_QUO_44: priority < 17. */
    boolean rule44Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 17;
    }

    /** FX_QUO_45: ratePercent < 3.91. */
    boolean rule45RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("3.91")) < 0;
    }

    /** FX_QUO_46: limitAmount > 500. */
    boolean rule46LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_QUO_47: amount < 10000. */
    boolean rule47Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_QUO_48: attempts < 35. */
    boolean rule48Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 35;
    }

    /** FX_QUO_49: term > 37. */
    boolean rule49Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 37;
    }

    /** FX_QUO_50: score > 2. */
    boolean rule50Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 2;
    }

    /** FX_QUO_51: feeAmount < 500. */
    boolean rule51FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_QUO_52: priority > 37. */
    boolean rule52Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 37;
    }

    /** FX_QUO_53: ratePercent >= 20.71. */
    boolean rule53RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("20.71")) >= 0;
    }

    /** FX_QUO_54: limitAmount >= 25000. */
    boolean rule54LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** FX_QUO_55: amount > 1000. */
    boolean rule55Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_QUO_56: attempts >= 35. */
    boolean rule56Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 35;
    }

    /** FX_QUO_57: term > 33. */
    boolean rule57Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 33;
    }

    /** FX_QUO_58: score < 38. */
    boolean rule58Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 38;
    }

    /** FX_QUO_59: feeAmount > 1000. */
    boolean rule59FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_QUO_60: priority < 9. */
    boolean rule60Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 9;
    }

    /** FX_QUO_61: ratePercent > 12.13. */
    boolean rule61RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("12.13")) > 0;
    }

    /** FX_QUO_62: limitAmount < 1000. */
    boolean rule62LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** FX_QUO_63: amount > 2500. */
    boolean rule63Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** FX_QUO_64: attempts >= 35. */
    boolean rule64Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 35;
    }

    /** FX_QUO_65: term < 13. */
    boolean rule65Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 13;
    }

    /** FX_QUO_66: score < 25. */
    boolean rule66Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 25;
    }

    /** FX_QUO_67: feeAmount < 1000. */
    boolean rule67FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** FX_QUO_68: priority > 21. */
    boolean rule68Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 21;
    }

    /** FX_QUO_69: ratePercent > 18.21. */
    boolean rule69RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("18.21")) > 0;
    }

    /** FX_QUO_70: limitAmount < 1000. */
    boolean rule70LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** FX_QUO_71: amount >= 1000. */
    boolean rule71Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** FX_QUO_72: attempts >= 25. */
    boolean rule72Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 25;
    }

    /** FX_QUO_73: term > 35. */
    boolean rule73Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 35;
    }

    /** FX_QUO_74: score >= 3. */
    boolean rule74Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 3;
    }

    /** FX_QUO_75: feeAmount < 1000. */
    boolean rule75FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** FX_QUO_76: priority >= 23. */
    boolean rule76Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 23;
    }

    /** FX_QUO_77: ratePercent > 13.26. */
    boolean rule77RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("13.26")) > 0;
    }

    /** FX_QUO_78: limitAmount >= 5000. */
    boolean rule78LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** FX_QUO_79: amount < 10000. */
    boolean rule79Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_QUO_80: attempts < 28. */
    boolean rule80Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 28;
    }

    /** FX_QUO_81: term >= 26. */
    boolean rule81Term(FxQuote fxQuote) {
        return fxQuote.getTerm() >= 26;
    }

    /** FX_QUO_82: score >= 24. */
    boolean rule82Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 24;
    }

    /** FX_QUO_83: feeAmount > 1000. */
    boolean rule83FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_QUO_84: priority >= 13. */
    boolean rule84Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 13;
    }

    /** FX_QUO_85: ratePercent > 6.21. */
    boolean rule85RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("6.21")) > 0;
    }

    /** FX_QUO_86: limitAmount < 250. */
    boolean rule86LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** FX_QUO_87: amount < 10000. */
    boolean rule87Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_QUO_88: attempts > 21. */
    boolean rule88Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 21;
    }

    /** FX_QUO_89: term < 11. */
    boolean rule89Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 11;
    }

    /** FX_QUO_90: score < 15. */
    boolean rule90Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 15;
    }

    /** FX_QUO_91: feeAmount > 10000. */
    boolean rule91FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_QUO_92: priority > 21. */
    boolean rule92Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 21;
    }

    /** FX_QUO_93: ratePercent >= 21.42. */
    boolean rule93RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("21.42")) >= 0;
    }

    /** FX_QUO_94: limitAmount < 500. */
    boolean rule94LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_QUO_95: amount > 2500. */
    boolean rule95Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** FX_QUO_96: attempts > 24. */
    boolean rule96Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 24;
    }

    /** FX_QUO_97: term > 37. */
    boolean rule97Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 37;
    }

    /** FX_QUO_98: score >= 31. */
    boolean rule98Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 31;
    }
}

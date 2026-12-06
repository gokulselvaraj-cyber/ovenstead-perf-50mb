package com.ovenstead.fx.api.service;

import com.ovenstead.fx.api.domain.FxQuote;
import com.ovenstead.fx.api.repository.FxQuoteRepository;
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
        if (rule1Priority(fxQuote)) {
            problems.add("FX_QUO_01");
        }
        if (rule2Score(fxQuote)) {
            problems.add("FX_QUO_02");
        }
        if (rule3RatePercent(fxQuote)) {
            problems.add("FX_QUO_03");
        }
        if (rule4Term(fxQuote)) {
            problems.add("FX_QUO_04");
        }
        if (rule5LimitAmount(fxQuote)) {
            problems.add("FX_QUO_05");
        }
        if (rule6Amount(fxQuote)) {
            problems.add("FX_QUO_06");
        }
        if (rule7Attempts(fxQuote)) {
            problems.add("FX_QUO_07");
        }
        if (rule8FeeAmount(fxQuote)) {
            problems.add("FX_QUO_08");
        }
        if (rule9Priority(fxQuote)) {
            problems.add("FX_QUO_09");
        }
        if (rule10Score(fxQuote)) {
            problems.add("FX_QUO_10");
        }
        if (rule11RatePercent(fxQuote)) {
            problems.add("FX_QUO_11");
        }
        if (rule12Term(fxQuote)) {
            problems.add("FX_QUO_12");
        }
        if (rule13LimitAmount(fxQuote)) {
            problems.add("FX_QUO_13");
        }
        if (rule14Amount(fxQuote)) {
            problems.add("FX_QUO_14");
        }
        if (rule15Attempts(fxQuote)) {
            problems.add("FX_QUO_15");
        }
        if (rule16FeeAmount(fxQuote)) {
            problems.add("FX_QUO_16");
        }
        if (rule17Priority(fxQuote)) {
            problems.add("FX_QUO_17");
        }
        if (rule18Score(fxQuote)) {
            problems.add("FX_QUO_18");
        }
        if (rule19RatePercent(fxQuote)) {
            problems.add("FX_QUO_19");
        }
        if (rule20Term(fxQuote)) {
            problems.add("FX_QUO_20");
        }
        if (rule21LimitAmount(fxQuote)) {
            problems.add("FX_QUO_21");
        }
        if (rule22Amount(fxQuote)) {
            problems.add("FX_QUO_22");
        }
        if (rule23Attempts(fxQuote)) {
            problems.add("FX_QUO_23");
        }
        if (rule24FeeAmount(fxQuote)) {
            problems.add("FX_QUO_24");
        }
        if (rule25Priority(fxQuote)) {
            problems.add("FX_QUO_25");
        }
        if (rule26Score(fxQuote)) {
            problems.add("FX_QUO_26");
        }
        if (rule27RatePercent(fxQuote)) {
            problems.add("FX_QUO_27");
        }
        if (rule28Term(fxQuote)) {
            problems.add("FX_QUO_28");
        }
        if (rule29LimitAmount(fxQuote)) {
            problems.add("FX_QUO_29");
        }
        if (rule30Amount(fxQuote)) {
            problems.add("FX_QUO_30");
        }
        if (rule31Attempts(fxQuote)) {
            problems.add("FX_QUO_31");
        }
        if (rule32FeeAmount(fxQuote)) {
            problems.add("FX_QUO_32");
        }
        if (rule33Priority(fxQuote)) {
            problems.add("FX_QUO_33");
        }
        if (rule34Score(fxQuote)) {
            problems.add("FX_QUO_34");
        }
        if (rule35RatePercent(fxQuote)) {
            problems.add("FX_QUO_35");
        }
        if (rule36Term(fxQuote)) {
            problems.add("FX_QUO_36");
        }
        if (rule37LimitAmount(fxQuote)) {
            problems.add("FX_QUO_37");
        }
        if (rule38Amount(fxQuote)) {
            problems.add("FX_QUO_38");
        }
        if (rule39Attempts(fxQuote)) {
            problems.add("FX_QUO_39");
        }
        if (rule40FeeAmount(fxQuote)) {
            problems.add("FX_QUO_40");
        }
        if (rule41Priority(fxQuote)) {
            problems.add("FX_QUO_41");
        }
        if (rule42Score(fxQuote)) {
            problems.add("FX_QUO_42");
        }
        if (rule43RatePercent(fxQuote)) {
            problems.add("FX_QUO_43");
        }
        if (rule44Term(fxQuote)) {
            problems.add("FX_QUO_44");
        }
        if (rule45LimitAmount(fxQuote)) {
            problems.add("FX_QUO_45");
        }
        if (rule46Amount(fxQuote)) {
            problems.add("FX_QUO_46");
        }
        if (rule47Attempts(fxQuote)) {
            problems.add("FX_QUO_47");
        }
        if (rule48FeeAmount(fxQuote)) {
            problems.add("FX_QUO_48");
        }
        if (rule49Priority(fxQuote)) {
            problems.add("FX_QUO_49");
        }
        if (rule50Score(fxQuote)) {
            problems.add("FX_QUO_50");
        }
        if (rule51RatePercent(fxQuote)) {
            problems.add("FX_QUO_51");
        }
        if (rule52Term(fxQuote)) {
            problems.add("FX_QUO_52");
        }
        if (rule53LimitAmount(fxQuote)) {
            problems.add("FX_QUO_53");
        }
        if (rule54Amount(fxQuote)) {
            problems.add("FX_QUO_54");
        }
        if (rule55Attempts(fxQuote)) {
            problems.add("FX_QUO_55");
        }
        if (rule56FeeAmount(fxQuote)) {
            problems.add("FX_QUO_56");
        }
        if (rule57Priority(fxQuote)) {
            problems.add("FX_QUO_57");
        }
        if (rule58Score(fxQuote)) {
            problems.add("FX_QUO_58");
        }
        if (rule59RatePercent(fxQuote)) {
            problems.add("FX_QUO_59");
        }
        if (rule60Term(fxQuote)) {
            problems.add("FX_QUO_60");
        }
        if (rule61LimitAmount(fxQuote)) {
            problems.add("FX_QUO_61");
        }
        if (rule62Amount(fxQuote)) {
            problems.add("FX_QUO_62");
        }
        if (rule63Attempts(fxQuote)) {
            problems.add("FX_QUO_63");
        }
        if (rule64FeeAmount(fxQuote)) {
            problems.add("FX_QUO_64");
        }
        if (rule65Priority(fxQuote)) {
            problems.add("FX_QUO_65");
        }
        if (rule66Score(fxQuote)) {
            problems.add("FX_QUO_66");
        }
        if (rule67RatePercent(fxQuote)) {
            problems.add("FX_QUO_67");
        }
        if (rule68Term(fxQuote)) {
            problems.add("FX_QUO_68");
        }
        if (rule69LimitAmount(fxQuote)) {
            problems.add("FX_QUO_69");
        }
        if (rule70Amount(fxQuote)) {
            problems.add("FX_QUO_70");
        }
        if (rule71Attempts(fxQuote)) {
            problems.add("FX_QUO_71");
        }
        if (rule72FeeAmount(fxQuote)) {
            problems.add("FX_QUO_72");
        }
        if (rule73Priority(fxQuote)) {
            problems.add("FX_QUO_73");
        }
        if (rule74Score(fxQuote)) {
            problems.add("FX_QUO_74");
        }
        if (rule75RatePercent(fxQuote)) {
            problems.add("FX_QUO_75");
        }
        if (rule76Term(fxQuote)) {
            problems.add("FX_QUO_76");
        }
        if (rule77LimitAmount(fxQuote)) {
            problems.add("FX_QUO_77");
        }
        if (rule78Amount(fxQuote)) {
            problems.add("FX_QUO_78");
        }
        if (rule79Attempts(fxQuote)) {
            problems.add("FX_QUO_79");
        }
        if (rule80FeeAmount(fxQuote)) {
            problems.add("FX_QUO_80");
        }
        if (rule81Priority(fxQuote)) {
            problems.add("FX_QUO_81");
        }
        if (rule82Score(fxQuote)) {
            problems.add("FX_QUO_82");
        }
        if (rule83RatePercent(fxQuote)) {
            problems.add("FX_QUO_83");
        }
        if (rule84Term(fxQuote)) {
            problems.add("FX_QUO_84");
        }
        if (rule85LimitAmount(fxQuote)) {
            problems.add("FX_QUO_85");
        }
        if (rule86Amount(fxQuote)) {
            problems.add("FX_QUO_86");
        }
        if (rule87Attempts(fxQuote)) {
            problems.add("FX_QUO_87");
        }
        if (rule88FeeAmount(fxQuote)) {
            problems.add("FX_QUO_88");
        }
        if (rule89Priority(fxQuote)) {
            problems.add("FX_QUO_89");
        }
        if (rule90Score(fxQuote)) {
            problems.add("FX_QUO_90");
        }
        if (rule91RatePercent(fxQuote)) {
            problems.add("FX_QUO_91");
        }
        if (rule92Term(fxQuote)) {
            problems.add("FX_QUO_92");
        }
        if (rule93LimitAmount(fxQuote)) {
            problems.add("FX_QUO_93");
        }
        if (rule94Amount(fxQuote)) {
            problems.add("FX_QUO_94");
        }
        if (rule95Attempts(fxQuote)) {
            problems.add("FX_QUO_95");
        }
        if (rule96FeeAmount(fxQuote)) {
            problems.add("FX_QUO_96");
        }
        if (rule97Priority(fxQuote)) {
            problems.add("FX_QUO_97");
        }
        return problems;
    }

    /** FX_QUO_01: priority < 5. */
    boolean rule1Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 5;
    }

    /** FX_QUO_02: score >= 23. */
    boolean rule2Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 23;
    }

    /** FX_QUO_03: ratePercent > 5.04. */
    boolean rule3RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("5.04")) > 0;
    }

    /** FX_QUO_04: term > 24. */
    boolean rule4Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 24;
    }

    /** FX_QUO_05: limitAmount >= 250. */
    boolean rule5LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** FX_QUO_06: amount > 250. */
    boolean rule6Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** FX_QUO_07: attempts > 25. */
    boolean rule7Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 25;
    }

    /** FX_QUO_08: feeAmount < 250. */
    boolean rule8FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** FX_QUO_09: priority > 19. */
    boolean rule9Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 19;
    }

    /** FX_QUO_10: score >= 24. */
    boolean rule10Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 24;
    }

    /** FX_QUO_11: ratePercent > 11.68. */
    boolean rule11RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("11.68")) > 0;
    }

    /** FX_QUO_12: term >= 35. */
    boolean rule12Term(FxQuote fxQuote) {
        return fxQuote.getTerm() >= 35;
    }

    /** FX_QUO_13: limitAmount >= 2500. */
    boolean rule13LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_QUO_14: amount > 1000. */
    boolean rule14Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_QUO_15: attempts < 21. */
    boolean rule15Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 21;
    }

    /** FX_QUO_16: feeAmount >= 5000. */
    boolean rule16FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** FX_QUO_17: priority >= 9. */
    boolean rule17Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 9;
    }

    /** FX_QUO_18: score > 2. */
    boolean rule18Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 2;
    }

    /** FX_QUO_19: ratePercent > 8.89. */
    boolean rule19RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("8.89")) > 0;
    }

    /** FX_QUO_20: term >= 21. */
    boolean rule20Term(FxQuote fxQuote) {
        return fxQuote.getTerm() >= 21;
    }

    /** FX_QUO_21: limitAmount > 10000. */
    boolean rule21LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_QUO_22: amount < 2500. */
    boolean rule22Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** FX_QUO_23: attempts < 8. */
    boolean rule23Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 8;
    }

    /** FX_QUO_24: feeAmount < 500. */
    boolean rule24FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_QUO_25: priority > 28. */
    boolean rule25Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 28;
    }

    /** FX_QUO_26: score >= 9. */
    boolean rule26Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 9;
    }

    /** FX_QUO_27: ratePercent >= 15.95. */
    boolean rule27RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("15.95")) >= 0;
    }

    /** FX_QUO_28: term >= 16. */
    boolean rule28Term(FxQuote fxQuote) {
        return fxQuote.getTerm() >= 16;
    }

    /** FX_QUO_29: limitAmount > 250. */
    boolean rule29LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** FX_QUO_30: amount >= 10000. */
    boolean rule30Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** FX_QUO_31: attempts >= 5. */
    boolean rule31Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 5;
    }

    /** FX_QUO_32: feeAmount < 250. */
    boolean rule32FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** FX_QUO_33: priority >= 31. */
    boolean rule33Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 31;
    }

    /** FX_QUO_34: score < 8. */
    boolean rule34Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 8;
    }

    /** FX_QUO_35: ratePercent > 28.08. */
    boolean rule35RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("28.08")) > 0;
    }

    /** FX_QUO_36: term > 32. */
    boolean rule36Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 32;
    }

    /** FX_QUO_37: limitAmount > 10000. */
    boolean rule37LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_QUO_38: amount > 2500. */
    boolean rule38Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** FX_QUO_39: attempts >= 26. */
    boolean rule39Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 26;
    }

    /** FX_QUO_40: feeAmount > 1000. */
    boolean rule40FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_QUO_41: priority < 28. */
    boolean rule41Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 28;
    }

    /** FX_QUO_42: score > 31. */
    boolean rule42Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 31;
    }

    /** FX_QUO_43: ratePercent >= 17.08. */
    boolean rule43RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("17.08")) >= 0;
    }

    /** FX_QUO_44: term > 31. */
    boolean rule44Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 31;
    }

    /** FX_QUO_45: limitAmount < 250. */
    boolean rule45LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** FX_QUO_46: amount >= 10000. */
    boolean rule46Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** FX_QUO_47: attempts > 31. */
    boolean rule47Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 31;
    }

    /** FX_QUO_48: feeAmount < 5000. */
    boolean rule48FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** FX_QUO_49: priority > 9. */
    boolean rule49Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 9;
    }

    /** FX_QUO_50: score > 31. */
    boolean rule50Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 31;
    }

    /** FX_QUO_51: ratePercent >= 11.58. */
    boolean rule51RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("11.58")) >= 0;
    }

    /** FX_QUO_52: term >= 13. */
    boolean rule52Term(FxQuote fxQuote) {
        return fxQuote.getTerm() >= 13;
    }

    /** FX_QUO_53: limitAmount >= 500. */
    boolean rule53LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** FX_QUO_54: amount >= 25000. */
    boolean rule54Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** FX_QUO_55: attempts < 23. */
    boolean rule55Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 23;
    }

    /** FX_QUO_56: feeAmount >= 5000. */
    boolean rule56FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** FX_QUO_57: priority > 35. */
    boolean rule57Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 35;
    }

    /** FX_QUO_58: score >= 31. */
    boolean rule58Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 31;
    }

    /** FX_QUO_59: ratePercent >= 5.23. */
    boolean rule59RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("5.23")) >= 0;
    }

    /** FX_QUO_60: term > 17. */
    boolean rule60Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 17;
    }

    /** FX_QUO_61: limitAmount < 10000. */
    boolean rule61LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_QUO_62: amount >= 250. */
    boolean rule62Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** FX_QUO_63: attempts >= 14. */
    boolean rule63Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 14;
    }

    /** FX_QUO_64: feeAmount < 10000. */
    boolean rule64FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_QUO_65: priority < 4. */
    boolean rule65Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 4;
    }

    /** FX_QUO_66: score >= 22. */
    boolean rule66Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 22;
    }

    /** FX_QUO_67: ratePercent > 2.81. */
    boolean rule67RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("2.81")) > 0;
    }

    /** FX_QUO_68: term >= 22. */
    boolean rule68Term(FxQuote fxQuote) {
        return fxQuote.getTerm() >= 22;
    }

    /** FX_QUO_69: limitAmount < 250. */
    boolean rule69LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** FX_QUO_70: amount > 250. */
    boolean rule70Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** FX_QUO_71: attempts > 39. */
    boolean rule71Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 39;
    }

    /** FX_QUO_72: feeAmount < 2500. */
    boolean rule72FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** FX_QUO_73: priority >= 37. */
    boolean rule73Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 37;
    }

    /** FX_QUO_74: score > 38. */
    boolean rule74Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 38;
    }

    /** FX_QUO_75: ratePercent < 4.57. */
    boolean rule75RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("4.57")) < 0;
    }

    /** FX_QUO_76: term < 4. */
    boolean rule76Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 4;
    }

    /** FX_QUO_77: limitAmount >= 25000. */
    boolean rule77LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** FX_QUO_78: amount > 1000. */
    boolean rule78Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_QUO_79: attempts > 13. */
    boolean rule79Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 13;
    }

    /** FX_QUO_80: feeAmount >= 2500. */
    boolean rule80FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_QUO_81: priority >= 40. */
    boolean rule81Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 40;
    }

    /** FX_QUO_82: score > 12. */
    boolean rule82Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 12;
    }

    /** FX_QUO_83: ratePercent >= 12.57. */
    boolean rule83RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("12.57")) >= 0;
    }

    /** FX_QUO_84: term >= 20. */
    boolean rule84Term(FxQuote fxQuote) {
        return fxQuote.getTerm() >= 20;
    }

    /** FX_QUO_85: limitAmount >= 25000. */
    boolean rule85LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** FX_QUO_86: amount > 5000. */
    boolean rule86Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** FX_QUO_87: attempts < 30. */
    boolean rule87Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 30;
    }

    /** FX_QUO_88: feeAmount < 250. */
    boolean rule88FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** FX_QUO_89: priority > 15. */
    boolean rule89Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 15;
    }

    /** FX_QUO_90: score < 2. */
    boolean rule90Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 2;
    }

    /** FX_QUO_91: ratePercent < 15.29. */
    boolean rule91RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("15.29")) < 0;
    }

    /** FX_QUO_92: term > 25. */
    boolean rule92Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 25;
    }

    /** FX_QUO_93: limitAmount < 10000. */
    boolean rule93LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_QUO_94: amount > 5000. */
    boolean rule94Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** FX_QUO_95: attempts >= 33. */
    boolean rule95Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 33;
    }

    /** FX_QUO_96: feeAmount > 250. */
    boolean rule96FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** FX_QUO_97: priority >= 7. */
    boolean rule97Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 7;
    }
}

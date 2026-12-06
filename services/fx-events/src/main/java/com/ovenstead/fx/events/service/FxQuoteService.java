package com.ovenstead.fx.events.service;

import com.ovenstead.fx.events.domain.FxQuote;
import com.ovenstead.fx.events.repository.FxQuoteRepository;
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
        if (rule1Attempts(fxQuote)) {
            problems.add("FX_QUO_01");
        }
        if (rule2Priority(fxQuote)) {
            problems.add("FX_QUO_02");
        }
        if (rule3RatePercent(fxQuote)) {
            problems.add("FX_QUO_03");
        }
        if (rule4Score(fxQuote)) {
            problems.add("FX_QUO_04");
        }
        if (rule5Term(fxQuote)) {
            problems.add("FX_QUO_05");
        }
        if (rule6Amount(fxQuote)) {
            problems.add("FX_QUO_06");
        }
        if (rule7FeeAmount(fxQuote)) {
            problems.add("FX_QUO_07");
        }
        if (rule8LimitAmount(fxQuote)) {
            problems.add("FX_QUO_08");
        }
        if (rule9Attempts(fxQuote)) {
            problems.add("FX_QUO_09");
        }
        if (rule10Priority(fxQuote)) {
            problems.add("FX_QUO_10");
        }
        if (rule11RatePercent(fxQuote)) {
            problems.add("FX_QUO_11");
        }
        if (rule12Score(fxQuote)) {
            problems.add("FX_QUO_12");
        }
        if (rule13Term(fxQuote)) {
            problems.add("FX_QUO_13");
        }
        if (rule14Amount(fxQuote)) {
            problems.add("FX_QUO_14");
        }
        if (rule15FeeAmount(fxQuote)) {
            problems.add("FX_QUO_15");
        }
        if (rule16LimitAmount(fxQuote)) {
            problems.add("FX_QUO_16");
        }
        if (rule17Attempts(fxQuote)) {
            problems.add("FX_QUO_17");
        }
        if (rule18Priority(fxQuote)) {
            problems.add("FX_QUO_18");
        }
        if (rule19RatePercent(fxQuote)) {
            problems.add("FX_QUO_19");
        }
        if (rule20Score(fxQuote)) {
            problems.add("FX_QUO_20");
        }
        if (rule21Term(fxQuote)) {
            problems.add("FX_QUO_21");
        }
        if (rule22Amount(fxQuote)) {
            problems.add("FX_QUO_22");
        }
        if (rule23FeeAmount(fxQuote)) {
            problems.add("FX_QUO_23");
        }
        if (rule24LimitAmount(fxQuote)) {
            problems.add("FX_QUO_24");
        }
        if (rule25Attempts(fxQuote)) {
            problems.add("FX_QUO_25");
        }
        if (rule26Priority(fxQuote)) {
            problems.add("FX_QUO_26");
        }
        if (rule27RatePercent(fxQuote)) {
            problems.add("FX_QUO_27");
        }
        if (rule28Score(fxQuote)) {
            problems.add("FX_QUO_28");
        }
        if (rule29Term(fxQuote)) {
            problems.add("FX_QUO_29");
        }
        if (rule30Amount(fxQuote)) {
            problems.add("FX_QUO_30");
        }
        if (rule31FeeAmount(fxQuote)) {
            problems.add("FX_QUO_31");
        }
        if (rule32LimitAmount(fxQuote)) {
            problems.add("FX_QUO_32");
        }
        if (rule33Attempts(fxQuote)) {
            problems.add("FX_QUO_33");
        }
        if (rule34Priority(fxQuote)) {
            problems.add("FX_QUO_34");
        }
        if (rule35RatePercent(fxQuote)) {
            problems.add("FX_QUO_35");
        }
        if (rule36Score(fxQuote)) {
            problems.add("FX_QUO_36");
        }
        if (rule37Term(fxQuote)) {
            problems.add("FX_QUO_37");
        }
        if (rule38Amount(fxQuote)) {
            problems.add("FX_QUO_38");
        }
        if (rule39FeeAmount(fxQuote)) {
            problems.add("FX_QUO_39");
        }
        if (rule40LimitAmount(fxQuote)) {
            problems.add("FX_QUO_40");
        }
        if (rule41Attempts(fxQuote)) {
            problems.add("FX_QUO_41");
        }
        if (rule42Priority(fxQuote)) {
            problems.add("FX_QUO_42");
        }
        if (rule43RatePercent(fxQuote)) {
            problems.add("FX_QUO_43");
        }
        if (rule44Score(fxQuote)) {
            problems.add("FX_QUO_44");
        }
        if (rule45Term(fxQuote)) {
            problems.add("FX_QUO_45");
        }
        if (rule46Amount(fxQuote)) {
            problems.add("FX_QUO_46");
        }
        if (rule47FeeAmount(fxQuote)) {
            problems.add("FX_QUO_47");
        }
        if (rule48LimitAmount(fxQuote)) {
            problems.add("FX_QUO_48");
        }
        if (rule49Attempts(fxQuote)) {
            problems.add("FX_QUO_49");
        }
        if (rule50Priority(fxQuote)) {
            problems.add("FX_QUO_50");
        }
        if (rule51RatePercent(fxQuote)) {
            problems.add("FX_QUO_51");
        }
        if (rule52Score(fxQuote)) {
            problems.add("FX_QUO_52");
        }
        if (rule53Term(fxQuote)) {
            problems.add("FX_QUO_53");
        }
        if (rule54Amount(fxQuote)) {
            problems.add("FX_QUO_54");
        }
        if (rule55FeeAmount(fxQuote)) {
            problems.add("FX_QUO_55");
        }
        if (rule56LimitAmount(fxQuote)) {
            problems.add("FX_QUO_56");
        }
        if (rule57Attempts(fxQuote)) {
            problems.add("FX_QUO_57");
        }
        if (rule58Priority(fxQuote)) {
            problems.add("FX_QUO_58");
        }
        if (rule59RatePercent(fxQuote)) {
            problems.add("FX_QUO_59");
        }
        if (rule60Score(fxQuote)) {
            problems.add("FX_QUO_60");
        }
        if (rule61Term(fxQuote)) {
            problems.add("FX_QUO_61");
        }
        if (rule62Amount(fxQuote)) {
            problems.add("FX_QUO_62");
        }
        if (rule63FeeAmount(fxQuote)) {
            problems.add("FX_QUO_63");
        }
        if (rule64LimitAmount(fxQuote)) {
            problems.add("FX_QUO_64");
        }
        if (rule65Attempts(fxQuote)) {
            problems.add("FX_QUO_65");
        }
        if (rule66Priority(fxQuote)) {
            problems.add("FX_QUO_66");
        }
        if (rule67RatePercent(fxQuote)) {
            problems.add("FX_QUO_67");
        }
        if (rule68Score(fxQuote)) {
            problems.add("FX_QUO_68");
        }
        if (rule69Term(fxQuote)) {
            problems.add("FX_QUO_69");
        }
        if (rule70Amount(fxQuote)) {
            problems.add("FX_QUO_70");
        }
        if (rule71FeeAmount(fxQuote)) {
            problems.add("FX_QUO_71");
        }
        if (rule72LimitAmount(fxQuote)) {
            problems.add("FX_QUO_72");
        }
        if (rule73Attempts(fxQuote)) {
            problems.add("FX_QUO_73");
        }
        if (rule74Priority(fxQuote)) {
            problems.add("FX_QUO_74");
        }
        if (rule75RatePercent(fxQuote)) {
            problems.add("FX_QUO_75");
        }
        if (rule76Score(fxQuote)) {
            problems.add("FX_QUO_76");
        }
        if (rule77Term(fxQuote)) {
            problems.add("FX_QUO_77");
        }
        if (rule78Amount(fxQuote)) {
            problems.add("FX_QUO_78");
        }
        if (rule79FeeAmount(fxQuote)) {
            problems.add("FX_QUO_79");
        }
        if (rule80LimitAmount(fxQuote)) {
            problems.add("FX_QUO_80");
        }
        if (rule81Attempts(fxQuote)) {
            problems.add("FX_QUO_81");
        }
        if (rule82Priority(fxQuote)) {
            problems.add("FX_QUO_82");
        }
        if (rule83RatePercent(fxQuote)) {
            problems.add("FX_QUO_83");
        }
        if (rule84Score(fxQuote)) {
            problems.add("FX_QUO_84");
        }
        if (rule85Term(fxQuote)) {
            problems.add("FX_QUO_85");
        }
        if (rule86Amount(fxQuote)) {
            problems.add("FX_QUO_86");
        }
        if (rule87FeeAmount(fxQuote)) {
            problems.add("FX_QUO_87");
        }
        if (rule88LimitAmount(fxQuote)) {
            problems.add("FX_QUO_88");
        }
        if (rule89Attempts(fxQuote)) {
            problems.add("FX_QUO_89");
        }
        if (rule90Priority(fxQuote)) {
            problems.add("FX_QUO_90");
        }
        if (rule91RatePercent(fxQuote)) {
            problems.add("FX_QUO_91");
        }
        if (rule92Score(fxQuote)) {
            problems.add("FX_QUO_92");
        }
        if (rule93Term(fxQuote)) {
            problems.add("FX_QUO_93");
        }
        if (rule94Amount(fxQuote)) {
            problems.add("FX_QUO_94");
        }
        if (rule95FeeAmount(fxQuote)) {
            problems.add("FX_QUO_95");
        }
        if (rule96LimitAmount(fxQuote)) {
            problems.add("FX_QUO_96");
        }
        if (rule97Attempts(fxQuote)) {
            problems.add("FX_QUO_97");
        }
        return problems;
    }

    /** FX_QUO_01: attempts >= 17. */
    boolean rule1Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 17;
    }

    /** FX_QUO_02: priority >= 25. */
    boolean rule2Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 25;
    }

    /** FX_QUO_03: ratePercent >= 22.89. */
    boolean rule3RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("22.89")) >= 0;
    }

    /** FX_QUO_04: score > 4. */
    boolean rule4Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 4;
    }

    /** FX_QUO_05: term > 10. */
    boolean rule5Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 10;
    }

    /** FX_QUO_06: amount >= 2500. */
    boolean rule6Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_QUO_07: feeAmount > 10000. */
    boolean rule7FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_QUO_08: limitAmount > 2500. */
    boolean rule8LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** FX_QUO_09: attempts > 37. */
    boolean rule9Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 37;
    }

    /** FX_QUO_10: priority > 22. */
    boolean rule10Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 22;
    }

    /** FX_QUO_11: ratePercent >= 18.56. */
    boolean rule11RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("18.56")) >= 0;
    }

    /** FX_QUO_12: score < 21. */
    boolean rule12Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 21;
    }

    /** FX_QUO_13: term > 18. */
    boolean rule13Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 18;
    }

    /** FX_QUO_14: amount >= 10000. */
    boolean rule14Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** FX_QUO_15: feeAmount > 25000. */
    boolean rule15FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** FX_QUO_16: limitAmount > 500. */
    boolean rule16LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_QUO_17: attempts > 35. */
    boolean rule17Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 35;
    }

    /** FX_QUO_18: priority < 14. */
    boolean rule18Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 14;
    }

    /** FX_QUO_19: ratePercent >= 17.66. */
    boolean rule19RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("17.66")) >= 0;
    }

    /** FX_QUO_20: score < 5. */
    boolean rule20Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 5;
    }

    /** FX_QUO_21: term < 13. */
    boolean rule21Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 13;
    }

    /** FX_QUO_22: amount < 250. */
    boolean rule22Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** FX_QUO_23: feeAmount > 500. */
    boolean rule23FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_QUO_24: limitAmount > 5000. */
    boolean rule24LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** FX_QUO_25: attempts < 39. */
    boolean rule25Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 39;
    }

    /** FX_QUO_26: priority < 11. */
    boolean rule26Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 11;
    }

    /** FX_QUO_27: ratePercent > 27.51. */
    boolean rule27RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("27.51")) > 0;
    }

    /** FX_QUO_28: score > 36. */
    boolean rule28Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 36;
    }

    /** FX_QUO_29: term < 36. */
    boolean rule29Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 36;
    }

    /** FX_QUO_30: amount >= 25000. */
    boolean rule30Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** FX_QUO_31: feeAmount >= 25000. */
    boolean rule31FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** FX_QUO_32: limitAmount > 1000. */
    boolean rule32LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_QUO_33: attempts >= 17. */
    boolean rule33Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 17;
    }

    /** FX_QUO_34: priority >= 22. */
    boolean rule34Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 22;
    }

    /** FX_QUO_35: ratePercent > 5.33. */
    boolean rule35RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("5.33")) > 0;
    }

    /** FX_QUO_36: score < 8. */
    boolean rule36Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 8;
    }

    /** FX_QUO_37: term < 2. */
    boolean rule37Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 2;
    }

    /** FX_QUO_38: amount > 10000. */
    boolean rule38Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_QUO_39: feeAmount >= 2500. */
    boolean rule39FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_QUO_40: limitAmount >= 10000. */
    boolean rule40LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** FX_QUO_41: attempts < 3. */
    boolean rule41Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 3;
    }

    /** FX_QUO_42: priority >= 18. */
    boolean rule42Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 18;
    }

    /** FX_QUO_43: ratePercent >= 19.92. */
    boolean rule43RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("19.92")) >= 0;
    }

    /** FX_QUO_44: score >= 28. */
    boolean rule44Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 28;
    }

    /** FX_QUO_45: term < 18. */
    boolean rule45Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 18;
    }

    /** FX_QUO_46: amount > 500. */
    boolean rule46Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_QUO_47: feeAmount < 10000. */
    boolean rule47FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_QUO_48: limitAmount > 2500. */
    boolean rule48LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** FX_QUO_49: attempts >= 28. */
    boolean rule49Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 28;
    }

    /** FX_QUO_50: priority < 4. */
    boolean rule50Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 4;
    }

    /** FX_QUO_51: ratePercent < 1.33. */
    boolean rule51RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("1.33")) < 0;
    }

    /** FX_QUO_52: score < 5. */
    boolean rule52Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 5;
    }

    /** FX_QUO_53: term >= 19. */
    boolean rule53Term(FxQuote fxQuote) {
        return fxQuote.getTerm() >= 19;
    }

    /** FX_QUO_54: amount >= 10000. */
    boolean rule54Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** FX_QUO_55: feeAmount < 5000. */
    boolean rule55FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** FX_QUO_56: limitAmount >= 250. */
    boolean rule56LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** FX_QUO_57: attempts < 15. */
    boolean rule57Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 15;
    }

    /** FX_QUO_58: priority >= 21. */
    boolean rule58Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 21;
    }

    /** FX_QUO_59: ratePercent >= 11.74. */
    boolean rule59RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("11.74")) >= 0;
    }

    /** FX_QUO_60: score >= 24. */
    boolean rule60Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 24;
    }

    /** FX_QUO_61: term > 26. */
    boolean rule61Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 26;
    }

    /** FX_QUO_62: amount < 1000. */
    boolean rule62Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** FX_QUO_63: feeAmount > 10000. */
    boolean rule63FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_QUO_64: limitAmount >= 5000. */
    boolean rule64LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** FX_QUO_65: attempts > 8. */
    boolean rule65Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 8;
    }

    /** FX_QUO_66: priority >= 26. */
    boolean rule66Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 26;
    }

    /** FX_QUO_67: ratePercent > 12.89. */
    boolean rule67RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("12.89")) > 0;
    }

    /** FX_QUO_68: score < 22. */
    boolean rule68Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 22;
    }

    /** FX_QUO_69: term > 26. */
    boolean rule69Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 26;
    }

    /** FX_QUO_70: amount > 1000. */
    boolean rule70Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_QUO_71: feeAmount < 250. */
    boolean rule71FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** FX_QUO_72: limitAmount < 2500. */
    boolean rule72LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** FX_QUO_73: attempts >= 10. */
    boolean rule73Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 10;
    }

    /** FX_QUO_74: priority > 22. */
    boolean rule74Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 22;
    }

    /** FX_QUO_75: ratePercent > 20.64. */
    boolean rule75RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("20.64")) > 0;
    }

    /** FX_QUO_76: score > 13. */
    boolean rule76Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 13;
    }

    /** FX_QUO_77: term > 13. */
    boolean rule77Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 13;
    }

    /** FX_QUO_78: amount >= 250. */
    boolean rule78Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** FX_QUO_79: feeAmount > 25000. */
    boolean rule79FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** FX_QUO_80: limitAmount < 250. */
    boolean rule80LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** FX_QUO_81: attempts < 35. */
    boolean rule81Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 35;
    }

    /** FX_QUO_82: priority < 10. */
    boolean rule82Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 10;
    }

    /** FX_QUO_83: ratePercent < 22.82. */
    boolean rule83RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("22.82")) < 0;
    }

    /** FX_QUO_84: score > 4. */
    boolean rule84Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 4;
    }

    /** FX_QUO_85: term >= 24. */
    boolean rule85Term(FxQuote fxQuote) {
        return fxQuote.getTerm() >= 24;
    }

    /** FX_QUO_86: amount < 10000. */
    boolean rule86Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_QUO_87: feeAmount >= 5000. */
    boolean rule87FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** FX_QUO_88: limitAmount >= 1000. */
    boolean rule88LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** FX_QUO_89: attempts < 12. */
    boolean rule89Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 12;
    }

    /** FX_QUO_90: priority < 32. */
    boolean rule90Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 32;
    }

    /** FX_QUO_91: ratePercent > 29.09. */
    boolean rule91RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("29.09")) > 0;
    }

    /** FX_QUO_92: score < 10. */
    boolean rule92Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 10;
    }

    /** FX_QUO_93: term > 35. */
    boolean rule93Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 35;
    }

    /** FX_QUO_94: amount > 1000. */
    boolean rule94Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_QUO_95: feeAmount > 5000. */
    boolean rule95FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** FX_QUO_96: limitAmount >= 2500. */
    boolean rule96LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_QUO_97: attempts >= 8. */
    boolean rule97Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 8;
    }
}

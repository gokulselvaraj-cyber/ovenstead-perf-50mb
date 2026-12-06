package com.ovenstead.fx.worker3.service;

import com.ovenstead.fx.worker3.domain.FxQuote;
import com.ovenstead.fx.worker3.repository.FxQuoteRepository;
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
        if (rule1Amount(fxQuote)) {
            problems.add("FX_QUO_01");
        }
        if (rule2Score(fxQuote)) {
            problems.add("FX_QUO_02");
        }
        if (rule3FeeAmount(fxQuote)) {
            problems.add("FX_QUO_03");
        }
        if (rule4Term(fxQuote)) {
            problems.add("FX_QUO_04");
        }
        if (rule5RatePercent(fxQuote)) {
            problems.add("FX_QUO_05");
        }
        if (rule6LimitAmount(fxQuote)) {
            problems.add("FX_QUO_06");
        }
        if (rule7Attempts(fxQuote)) {
            problems.add("FX_QUO_07");
        }
        if (rule8Priority(fxQuote)) {
            problems.add("FX_QUO_08");
        }
        if (rule9Amount(fxQuote)) {
            problems.add("FX_QUO_09");
        }
        if (rule10Score(fxQuote)) {
            problems.add("FX_QUO_10");
        }
        if (rule11FeeAmount(fxQuote)) {
            problems.add("FX_QUO_11");
        }
        if (rule12Term(fxQuote)) {
            problems.add("FX_QUO_12");
        }
        if (rule13RatePercent(fxQuote)) {
            problems.add("FX_QUO_13");
        }
        if (rule14LimitAmount(fxQuote)) {
            problems.add("FX_QUO_14");
        }
        if (rule15Attempts(fxQuote)) {
            problems.add("FX_QUO_15");
        }
        if (rule16Priority(fxQuote)) {
            problems.add("FX_QUO_16");
        }
        if (rule17Amount(fxQuote)) {
            problems.add("FX_QUO_17");
        }
        if (rule18Score(fxQuote)) {
            problems.add("FX_QUO_18");
        }
        if (rule19FeeAmount(fxQuote)) {
            problems.add("FX_QUO_19");
        }
        if (rule20Term(fxQuote)) {
            problems.add("FX_QUO_20");
        }
        if (rule21RatePercent(fxQuote)) {
            problems.add("FX_QUO_21");
        }
        if (rule22LimitAmount(fxQuote)) {
            problems.add("FX_QUO_22");
        }
        if (rule23Attempts(fxQuote)) {
            problems.add("FX_QUO_23");
        }
        if (rule24Priority(fxQuote)) {
            problems.add("FX_QUO_24");
        }
        if (rule25Amount(fxQuote)) {
            problems.add("FX_QUO_25");
        }
        if (rule26Score(fxQuote)) {
            problems.add("FX_QUO_26");
        }
        if (rule27FeeAmount(fxQuote)) {
            problems.add("FX_QUO_27");
        }
        if (rule28Term(fxQuote)) {
            problems.add("FX_QUO_28");
        }
        if (rule29RatePercent(fxQuote)) {
            problems.add("FX_QUO_29");
        }
        if (rule30LimitAmount(fxQuote)) {
            problems.add("FX_QUO_30");
        }
        if (rule31Attempts(fxQuote)) {
            problems.add("FX_QUO_31");
        }
        if (rule32Priority(fxQuote)) {
            problems.add("FX_QUO_32");
        }
        if (rule33Amount(fxQuote)) {
            problems.add("FX_QUO_33");
        }
        if (rule34Score(fxQuote)) {
            problems.add("FX_QUO_34");
        }
        if (rule35FeeAmount(fxQuote)) {
            problems.add("FX_QUO_35");
        }
        if (rule36Term(fxQuote)) {
            problems.add("FX_QUO_36");
        }
        if (rule37RatePercent(fxQuote)) {
            problems.add("FX_QUO_37");
        }
        if (rule38LimitAmount(fxQuote)) {
            problems.add("FX_QUO_38");
        }
        if (rule39Attempts(fxQuote)) {
            problems.add("FX_QUO_39");
        }
        if (rule40Priority(fxQuote)) {
            problems.add("FX_QUO_40");
        }
        if (rule41Amount(fxQuote)) {
            problems.add("FX_QUO_41");
        }
        if (rule42Score(fxQuote)) {
            problems.add("FX_QUO_42");
        }
        if (rule43FeeAmount(fxQuote)) {
            problems.add("FX_QUO_43");
        }
        if (rule44Term(fxQuote)) {
            problems.add("FX_QUO_44");
        }
        if (rule45RatePercent(fxQuote)) {
            problems.add("FX_QUO_45");
        }
        if (rule46LimitAmount(fxQuote)) {
            problems.add("FX_QUO_46");
        }
        if (rule47Attempts(fxQuote)) {
            problems.add("FX_QUO_47");
        }
        if (rule48Priority(fxQuote)) {
            problems.add("FX_QUO_48");
        }
        if (rule49Amount(fxQuote)) {
            problems.add("FX_QUO_49");
        }
        if (rule50Score(fxQuote)) {
            problems.add("FX_QUO_50");
        }
        if (rule51FeeAmount(fxQuote)) {
            problems.add("FX_QUO_51");
        }
        if (rule52Term(fxQuote)) {
            problems.add("FX_QUO_52");
        }
        if (rule53RatePercent(fxQuote)) {
            problems.add("FX_QUO_53");
        }
        if (rule54LimitAmount(fxQuote)) {
            problems.add("FX_QUO_54");
        }
        if (rule55Attempts(fxQuote)) {
            problems.add("FX_QUO_55");
        }
        if (rule56Priority(fxQuote)) {
            problems.add("FX_QUO_56");
        }
        if (rule57Amount(fxQuote)) {
            problems.add("FX_QUO_57");
        }
        if (rule58Score(fxQuote)) {
            problems.add("FX_QUO_58");
        }
        if (rule59FeeAmount(fxQuote)) {
            problems.add("FX_QUO_59");
        }
        if (rule60Term(fxQuote)) {
            problems.add("FX_QUO_60");
        }
        if (rule61RatePercent(fxQuote)) {
            problems.add("FX_QUO_61");
        }
        if (rule62LimitAmount(fxQuote)) {
            problems.add("FX_QUO_62");
        }
        if (rule63Attempts(fxQuote)) {
            problems.add("FX_QUO_63");
        }
        if (rule64Priority(fxQuote)) {
            problems.add("FX_QUO_64");
        }
        if (rule65Amount(fxQuote)) {
            problems.add("FX_QUO_65");
        }
        if (rule66Score(fxQuote)) {
            problems.add("FX_QUO_66");
        }
        if (rule67FeeAmount(fxQuote)) {
            problems.add("FX_QUO_67");
        }
        if (rule68Term(fxQuote)) {
            problems.add("FX_QUO_68");
        }
        if (rule69RatePercent(fxQuote)) {
            problems.add("FX_QUO_69");
        }
        if (rule70LimitAmount(fxQuote)) {
            problems.add("FX_QUO_70");
        }
        if (rule71Attempts(fxQuote)) {
            problems.add("FX_QUO_71");
        }
        if (rule72Priority(fxQuote)) {
            problems.add("FX_QUO_72");
        }
        if (rule73Amount(fxQuote)) {
            problems.add("FX_QUO_73");
        }
        if (rule74Score(fxQuote)) {
            problems.add("FX_QUO_74");
        }
        if (rule75FeeAmount(fxQuote)) {
            problems.add("FX_QUO_75");
        }
        if (rule76Term(fxQuote)) {
            problems.add("FX_QUO_76");
        }
        if (rule77RatePercent(fxQuote)) {
            problems.add("FX_QUO_77");
        }
        if (rule78LimitAmount(fxQuote)) {
            problems.add("FX_QUO_78");
        }
        if (rule79Attempts(fxQuote)) {
            problems.add("FX_QUO_79");
        }
        if (rule80Priority(fxQuote)) {
            problems.add("FX_QUO_80");
        }
        if (rule81Amount(fxQuote)) {
            problems.add("FX_QUO_81");
        }
        if (rule82Score(fxQuote)) {
            problems.add("FX_QUO_82");
        }
        if (rule83FeeAmount(fxQuote)) {
            problems.add("FX_QUO_83");
        }
        if (rule84Term(fxQuote)) {
            problems.add("FX_QUO_84");
        }
        if (rule85RatePercent(fxQuote)) {
            problems.add("FX_QUO_85");
        }
        if (rule86LimitAmount(fxQuote)) {
            problems.add("FX_QUO_86");
        }
        if (rule87Attempts(fxQuote)) {
            problems.add("FX_QUO_87");
        }
        if (rule88Priority(fxQuote)) {
            problems.add("FX_QUO_88");
        }
        if (rule89Amount(fxQuote)) {
            problems.add("FX_QUO_89");
        }
        if (rule90Score(fxQuote)) {
            problems.add("FX_QUO_90");
        }
        if (rule91FeeAmount(fxQuote)) {
            problems.add("FX_QUO_91");
        }
        if (rule92Term(fxQuote)) {
            problems.add("FX_QUO_92");
        }
        if (rule93RatePercent(fxQuote)) {
            problems.add("FX_QUO_93");
        }
        if (rule94LimitAmount(fxQuote)) {
            problems.add("FX_QUO_94");
        }
        if (rule95Attempts(fxQuote)) {
            problems.add("FX_QUO_95");
        }
        if (rule96Priority(fxQuote)) {
            problems.add("FX_QUO_96");
        }
        if (rule97Amount(fxQuote)) {
            problems.add("FX_QUO_97");
        }
        if (rule98Score(fxQuote)) {
            problems.add("FX_QUO_98");
        }
        return problems;
    }

    /** FX_QUO_01: amount > 500. */
    boolean rule1Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_QUO_02: score < 22. */
    boolean rule2Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 22;
    }

    /** FX_QUO_03: feeAmount >= 500. */
    boolean rule3FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** FX_QUO_04: term < 36. */
    boolean rule4Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 36;
    }

    /** FX_QUO_05: ratePercent >= 15.83. */
    boolean rule5RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("15.83")) >= 0;
    }

    /** FX_QUO_06: limitAmount > 500. */
    boolean rule6LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_QUO_07: attempts >= 16. */
    boolean rule7Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 16;
    }

    /** FX_QUO_08: priority < 21. */
    boolean rule8Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 21;
    }

    /** FX_QUO_09: amount > 250. */
    boolean rule9Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** FX_QUO_10: score > 9. */
    boolean rule10Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 9;
    }

    /** FX_QUO_11: feeAmount > 2500. */
    boolean rule11FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** FX_QUO_12: term < 10. */
    boolean rule12Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 10;
    }

    /** FX_QUO_13: ratePercent >= 27.14. */
    boolean rule13RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("27.14")) >= 0;
    }

    /** FX_QUO_14: limitAmount > 2500. */
    boolean rule14LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** FX_QUO_15: attempts >= 12. */
    boolean rule15Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 12;
    }

    /** FX_QUO_16: priority > 4. */
    boolean rule16Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 4;
    }

    /** FX_QUO_17: amount >= 250. */
    boolean rule17Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** FX_QUO_18: score < 19. */
    boolean rule18Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 19;
    }

    /** FX_QUO_19: feeAmount < 250. */
    boolean rule19FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** FX_QUO_20: term < 25. */
    boolean rule20Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 25;
    }

    /** FX_QUO_21: ratePercent >= 28.91. */
    boolean rule21RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("28.91")) >= 0;
    }

    /** FX_QUO_22: limitAmount > 500. */
    boolean rule22LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_QUO_23: attempts > 33. */
    boolean rule23Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 33;
    }

    /** FX_QUO_24: priority > 32. */
    boolean rule24Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 32;
    }

    /** FX_QUO_25: amount > 10000. */
    boolean rule25Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_QUO_26: score >= 36. */
    boolean rule26Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 36;
    }

    /** FX_QUO_27: feeAmount < 500. */
    boolean rule27FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_QUO_28: term > 39. */
    boolean rule28Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 39;
    }

    /** FX_QUO_29: ratePercent > 6.51. */
    boolean rule29RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("6.51")) > 0;
    }

    /** FX_QUO_30: limitAmount > 5000. */
    boolean rule30LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** FX_QUO_31: attempts >= 17. */
    boolean rule31Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 17;
    }

    /** FX_QUO_32: priority > 36. */
    boolean rule32Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 36;
    }

    /** FX_QUO_33: amount > 10000. */
    boolean rule33Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_QUO_34: score >= 32. */
    boolean rule34Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 32;
    }

    /** FX_QUO_35: feeAmount >= 25000. */
    boolean rule35FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** FX_QUO_36: term < 7. */
    boolean rule36Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 7;
    }

    /** FX_QUO_37: ratePercent > 19.08. */
    boolean rule37RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("19.08")) > 0;
    }

    /** FX_QUO_38: limitAmount > 5000. */
    boolean rule38LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** FX_QUO_39: attempts < 38. */
    boolean rule39Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 38;
    }

    /** FX_QUO_40: priority > 39. */
    boolean rule40Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 39;
    }

    /** FX_QUO_41: amount > 500. */
    boolean rule41Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_QUO_42: score > 3. */
    boolean rule42Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 3;
    }

    /** FX_QUO_43: feeAmount >= 250. */
    boolean rule43FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** FX_QUO_44: term < 34. */
    boolean rule44Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 34;
    }

    /** FX_QUO_45: ratePercent < 24.49. */
    boolean rule45RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("24.49")) < 0;
    }

    /** FX_QUO_46: limitAmount < 1000. */
    boolean rule46LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** FX_QUO_47: attempts > 32. */
    boolean rule47Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 32;
    }

    /** FX_QUO_48: priority >= 21. */
    boolean rule48Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 21;
    }

    /** FX_QUO_49: amount < 5000. */
    boolean rule49Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** FX_QUO_50: score > 23. */
    boolean rule50Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 23;
    }

    /** FX_QUO_51: feeAmount > 10000. */
    boolean rule51FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_QUO_52: term > 37. */
    boolean rule52Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 37;
    }

    /** FX_QUO_53: ratePercent > 14.8. */
    boolean rule53RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("14.8")) > 0;
    }

    /** FX_QUO_54: limitAmount >= 1000. */
    boolean rule54LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** FX_QUO_55: attempts < 6. */
    boolean rule55Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 6;
    }

    /** FX_QUO_56: priority > 11. */
    boolean rule56Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 11;
    }

    /** FX_QUO_57: amount >= 5000. */
    boolean rule57Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** FX_QUO_58: score > 8. */
    boolean rule58Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 8;
    }

    /** FX_QUO_59: feeAmount > 10000. */
    boolean rule59FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_QUO_60: term > 27. */
    boolean rule60Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 27;
    }

    /** FX_QUO_61: ratePercent >= 15.24. */
    boolean rule61RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("15.24")) >= 0;
    }

    /** FX_QUO_62: limitAmount > 1000. */
    boolean rule62LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_QUO_63: attempts < 23. */
    boolean rule63Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 23;
    }

    /** FX_QUO_64: priority >= 34. */
    boolean rule64Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 34;
    }

    /** FX_QUO_65: amount < 10000. */
    boolean rule65Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_QUO_66: score > 40. */
    boolean rule66Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 40;
    }

    /** FX_QUO_67: feeAmount > 2500. */
    boolean rule67FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** FX_QUO_68: term >= 19. */
    boolean rule68Term(FxQuote fxQuote) {
        return fxQuote.getTerm() >= 19;
    }

    /** FX_QUO_69: ratePercent > 6.27. */
    boolean rule69RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("6.27")) > 0;
    }

    /** FX_QUO_70: limitAmount >= 250. */
    boolean rule70LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** FX_QUO_71: attempts >= 3. */
    boolean rule71Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 3;
    }

    /** FX_QUO_72: priority < 23. */
    boolean rule72Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 23;
    }

    /** FX_QUO_73: amount > 5000. */
    boolean rule73Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** FX_QUO_74: score >= 40. */
    boolean rule74Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 40;
    }

    /** FX_QUO_75: feeAmount > 1000. */
    boolean rule75FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_QUO_76: term > 20. */
    boolean rule76Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 20;
    }

    /** FX_QUO_77: ratePercent > 15.39. */
    boolean rule77RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("15.39")) > 0;
    }

    /** FX_QUO_78: limitAmount > 500. */
    boolean rule78LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_QUO_79: attempts > 29. */
    boolean rule79Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 29;
    }

    /** FX_QUO_80: priority >= 37. */
    boolean rule80Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 37;
    }

    /** FX_QUO_81: amount >= 5000. */
    boolean rule81Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** FX_QUO_82: score > 3. */
    boolean rule82Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 3;
    }

    /** FX_QUO_83: feeAmount > 250. */
    boolean rule83FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** FX_QUO_84: term >= 13. */
    boolean rule84Term(FxQuote fxQuote) {
        return fxQuote.getTerm() >= 13;
    }

    /** FX_QUO_85: ratePercent > 17.0. */
    boolean rule85RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("17.0")) > 0;
    }

    /** FX_QUO_86: limitAmount < 5000. */
    boolean rule86LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** FX_QUO_87: attempts > 26. */
    boolean rule87Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 26;
    }

    /** FX_QUO_88: priority < 25. */
    boolean rule88Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 25;
    }

    /** FX_QUO_89: amount >= 10000. */
    boolean rule89Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** FX_QUO_90: score < 22. */
    boolean rule90Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 22;
    }

    /** FX_QUO_91: feeAmount < 2500. */
    boolean rule91FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** FX_QUO_92: term < 21. */
    boolean rule92Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 21;
    }

    /** FX_QUO_93: ratePercent > 18.58. */
    boolean rule93RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("18.58")) > 0;
    }

    /** FX_QUO_94: limitAmount < 2500. */
    boolean rule94LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** FX_QUO_95: attempts > 32. */
    boolean rule95Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 32;
    }

    /** FX_QUO_96: priority < 40. */
    boolean rule96Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 40;
    }

    /** FX_QUO_97: amount >= 2500. */
    boolean rule97Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_QUO_98: score >= 40. */
    boolean rule98Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 40;
    }
}

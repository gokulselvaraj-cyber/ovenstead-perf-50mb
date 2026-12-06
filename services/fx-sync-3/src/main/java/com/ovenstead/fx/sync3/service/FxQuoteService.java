package com.ovenstead.fx.sync3.service;

import com.ovenstead.fx.sync3.domain.FxQuote;
import com.ovenstead.fx.sync3.repository.FxQuoteRepository;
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
        if (rule1LimitAmount(fxQuote)) {
            problems.add("FX_QUO_01");
        }
        if (rule2Priority(fxQuote)) {
            problems.add("FX_QUO_02");
        }
        if (rule3RatePercent(fxQuote)) {
            problems.add("FX_QUO_03");
        }
        if (rule4Term(fxQuote)) {
            problems.add("FX_QUO_04");
        }
        if (rule5Score(fxQuote)) {
            problems.add("FX_QUO_05");
        }
        if (rule6Amount(fxQuote)) {
            problems.add("FX_QUO_06");
        }
        if (rule7FeeAmount(fxQuote)) {
            problems.add("FX_QUO_07");
        }
        if (rule8Attempts(fxQuote)) {
            problems.add("FX_QUO_08");
        }
        if (rule9LimitAmount(fxQuote)) {
            problems.add("FX_QUO_09");
        }
        if (rule10Priority(fxQuote)) {
            problems.add("FX_QUO_10");
        }
        if (rule11RatePercent(fxQuote)) {
            problems.add("FX_QUO_11");
        }
        if (rule12Term(fxQuote)) {
            problems.add("FX_QUO_12");
        }
        if (rule13Score(fxQuote)) {
            problems.add("FX_QUO_13");
        }
        if (rule14Amount(fxQuote)) {
            problems.add("FX_QUO_14");
        }
        if (rule15FeeAmount(fxQuote)) {
            problems.add("FX_QUO_15");
        }
        if (rule16Attempts(fxQuote)) {
            problems.add("FX_QUO_16");
        }
        if (rule17LimitAmount(fxQuote)) {
            problems.add("FX_QUO_17");
        }
        if (rule18Priority(fxQuote)) {
            problems.add("FX_QUO_18");
        }
        if (rule19RatePercent(fxQuote)) {
            problems.add("FX_QUO_19");
        }
        if (rule20Term(fxQuote)) {
            problems.add("FX_QUO_20");
        }
        if (rule21Score(fxQuote)) {
            problems.add("FX_QUO_21");
        }
        if (rule22Amount(fxQuote)) {
            problems.add("FX_QUO_22");
        }
        if (rule23FeeAmount(fxQuote)) {
            problems.add("FX_QUO_23");
        }
        if (rule24Attempts(fxQuote)) {
            problems.add("FX_QUO_24");
        }
        if (rule25LimitAmount(fxQuote)) {
            problems.add("FX_QUO_25");
        }
        if (rule26Priority(fxQuote)) {
            problems.add("FX_QUO_26");
        }
        if (rule27RatePercent(fxQuote)) {
            problems.add("FX_QUO_27");
        }
        if (rule28Term(fxQuote)) {
            problems.add("FX_QUO_28");
        }
        if (rule29Score(fxQuote)) {
            problems.add("FX_QUO_29");
        }
        if (rule30Amount(fxQuote)) {
            problems.add("FX_QUO_30");
        }
        if (rule31FeeAmount(fxQuote)) {
            problems.add("FX_QUO_31");
        }
        if (rule32Attempts(fxQuote)) {
            problems.add("FX_QUO_32");
        }
        if (rule33LimitAmount(fxQuote)) {
            problems.add("FX_QUO_33");
        }
        if (rule34Priority(fxQuote)) {
            problems.add("FX_QUO_34");
        }
        if (rule35RatePercent(fxQuote)) {
            problems.add("FX_QUO_35");
        }
        if (rule36Term(fxQuote)) {
            problems.add("FX_QUO_36");
        }
        if (rule37Score(fxQuote)) {
            problems.add("FX_QUO_37");
        }
        if (rule38Amount(fxQuote)) {
            problems.add("FX_QUO_38");
        }
        if (rule39FeeAmount(fxQuote)) {
            problems.add("FX_QUO_39");
        }
        if (rule40Attempts(fxQuote)) {
            problems.add("FX_QUO_40");
        }
        if (rule41LimitAmount(fxQuote)) {
            problems.add("FX_QUO_41");
        }
        if (rule42Priority(fxQuote)) {
            problems.add("FX_QUO_42");
        }
        if (rule43RatePercent(fxQuote)) {
            problems.add("FX_QUO_43");
        }
        if (rule44Term(fxQuote)) {
            problems.add("FX_QUO_44");
        }
        if (rule45Score(fxQuote)) {
            problems.add("FX_QUO_45");
        }
        if (rule46Amount(fxQuote)) {
            problems.add("FX_QUO_46");
        }
        if (rule47FeeAmount(fxQuote)) {
            problems.add("FX_QUO_47");
        }
        if (rule48Attempts(fxQuote)) {
            problems.add("FX_QUO_48");
        }
        if (rule49LimitAmount(fxQuote)) {
            problems.add("FX_QUO_49");
        }
        if (rule50Priority(fxQuote)) {
            problems.add("FX_QUO_50");
        }
        if (rule51RatePercent(fxQuote)) {
            problems.add("FX_QUO_51");
        }
        if (rule52Term(fxQuote)) {
            problems.add("FX_QUO_52");
        }
        if (rule53Score(fxQuote)) {
            problems.add("FX_QUO_53");
        }
        if (rule54Amount(fxQuote)) {
            problems.add("FX_QUO_54");
        }
        if (rule55FeeAmount(fxQuote)) {
            problems.add("FX_QUO_55");
        }
        if (rule56Attempts(fxQuote)) {
            problems.add("FX_QUO_56");
        }
        if (rule57LimitAmount(fxQuote)) {
            problems.add("FX_QUO_57");
        }
        if (rule58Priority(fxQuote)) {
            problems.add("FX_QUO_58");
        }
        if (rule59RatePercent(fxQuote)) {
            problems.add("FX_QUO_59");
        }
        if (rule60Term(fxQuote)) {
            problems.add("FX_QUO_60");
        }
        if (rule61Score(fxQuote)) {
            problems.add("FX_QUO_61");
        }
        if (rule62Amount(fxQuote)) {
            problems.add("FX_QUO_62");
        }
        if (rule63FeeAmount(fxQuote)) {
            problems.add("FX_QUO_63");
        }
        if (rule64Attempts(fxQuote)) {
            problems.add("FX_QUO_64");
        }
        if (rule65LimitAmount(fxQuote)) {
            problems.add("FX_QUO_65");
        }
        if (rule66Priority(fxQuote)) {
            problems.add("FX_QUO_66");
        }
        if (rule67RatePercent(fxQuote)) {
            problems.add("FX_QUO_67");
        }
        if (rule68Term(fxQuote)) {
            problems.add("FX_QUO_68");
        }
        if (rule69Score(fxQuote)) {
            problems.add("FX_QUO_69");
        }
        if (rule70Amount(fxQuote)) {
            problems.add("FX_QUO_70");
        }
        if (rule71FeeAmount(fxQuote)) {
            problems.add("FX_QUO_71");
        }
        if (rule72Attempts(fxQuote)) {
            problems.add("FX_QUO_72");
        }
        if (rule73LimitAmount(fxQuote)) {
            problems.add("FX_QUO_73");
        }
        if (rule74Priority(fxQuote)) {
            problems.add("FX_QUO_74");
        }
        if (rule75RatePercent(fxQuote)) {
            problems.add("FX_QUO_75");
        }
        if (rule76Term(fxQuote)) {
            problems.add("FX_QUO_76");
        }
        if (rule77Score(fxQuote)) {
            problems.add("FX_QUO_77");
        }
        if (rule78Amount(fxQuote)) {
            problems.add("FX_QUO_78");
        }
        if (rule79FeeAmount(fxQuote)) {
            problems.add("FX_QUO_79");
        }
        if (rule80Attempts(fxQuote)) {
            problems.add("FX_QUO_80");
        }
        if (rule81LimitAmount(fxQuote)) {
            problems.add("FX_QUO_81");
        }
        if (rule82Priority(fxQuote)) {
            problems.add("FX_QUO_82");
        }
        if (rule83RatePercent(fxQuote)) {
            problems.add("FX_QUO_83");
        }
        if (rule84Term(fxQuote)) {
            problems.add("FX_QUO_84");
        }
        if (rule85Score(fxQuote)) {
            problems.add("FX_QUO_85");
        }
        if (rule86Amount(fxQuote)) {
            problems.add("FX_QUO_86");
        }
        if (rule87FeeAmount(fxQuote)) {
            problems.add("FX_QUO_87");
        }
        if (rule88Attempts(fxQuote)) {
            problems.add("FX_QUO_88");
        }
        if (rule89LimitAmount(fxQuote)) {
            problems.add("FX_QUO_89");
        }
        if (rule90Priority(fxQuote)) {
            problems.add("FX_QUO_90");
        }
        if (rule91RatePercent(fxQuote)) {
            problems.add("FX_QUO_91");
        }
        if (rule92Term(fxQuote)) {
            problems.add("FX_QUO_92");
        }
        if (rule93Score(fxQuote)) {
            problems.add("FX_QUO_93");
        }
        if (rule94Amount(fxQuote)) {
            problems.add("FX_QUO_94");
        }
        if (rule95FeeAmount(fxQuote)) {
            problems.add("FX_QUO_95");
        }
        if (rule96Attempts(fxQuote)) {
            problems.add("FX_QUO_96");
        }
        if (rule97LimitAmount(fxQuote)) {
            problems.add("FX_QUO_97");
        }
        return problems;
    }

    /** FX_QUO_01: limitAmount >= 500. */
    boolean rule1LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** FX_QUO_02: priority >= 17. */
    boolean rule2Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 17;
    }

    /** FX_QUO_03: ratePercent >= 10.93. */
    boolean rule3RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("10.93")) >= 0;
    }

    /** FX_QUO_04: term < 19. */
    boolean rule4Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 19;
    }

    /** FX_QUO_05: score < 17. */
    boolean rule5Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 17;
    }

    /** FX_QUO_06: amount >= 1000. */
    boolean rule6Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** FX_QUO_07: feeAmount < 25000. */
    boolean rule7FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** FX_QUO_08: attempts < 36. */
    boolean rule8Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 36;
    }

    /** FX_QUO_09: limitAmount > 5000. */
    boolean rule9LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** FX_QUO_10: priority >= 14. */
    boolean rule10Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 14;
    }

    /** FX_QUO_11: ratePercent > 20.68. */
    boolean rule11RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("20.68")) > 0;
    }

    /** FX_QUO_12: term < 6. */
    boolean rule12Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 6;
    }

    /** FX_QUO_13: score < 13. */
    boolean rule13Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 13;
    }

    /** FX_QUO_14: amount > 1000. */
    boolean rule14Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_QUO_15: feeAmount > 5000. */
    boolean rule15FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** FX_QUO_16: attempts < 13. */
    boolean rule16Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 13;
    }

    /** FX_QUO_17: limitAmount >= 2500. */
    boolean rule17LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_QUO_18: priority >= 29. */
    boolean rule18Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 29;
    }

    /** FX_QUO_19: ratePercent > 7.03. */
    boolean rule19RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("7.03")) > 0;
    }

    /** FX_QUO_20: term < 18. */
    boolean rule20Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 18;
    }

    /** FX_QUO_21: score >= 27. */
    boolean rule21Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 27;
    }

    /** FX_QUO_22: amount < 5000. */
    boolean rule22Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** FX_QUO_23: feeAmount >= 250. */
    boolean rule23FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** FX_QUO_24: attempts < 3. */
    boolean rule24Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 3;
    }

    /** FX_QUO_25: limitAmount < 25000. */
    boolean rule25LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** FX_QUO_26: priority > 5. */
    boolean rule26Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 5;
    }

    /** FX_QUO_27: ratePercent > 5.78. */
    boolean rule27RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("5.78")) > 0;
    }

    /** FX_QUO_28: term >= 17. */
    boolean rule28Term(FxQuote fxQuote) {
        return fxQuote.getTerm() >= 17;
    }

    /** FX_QUO_29: score > 5. */
    boolean rule29Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 5;
    }

    /** FX_QUO_30: amount > 10000. */
    boolean rule30Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_QUO_31: feeAmount < 10000. */
    boolean rule31FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_QUO_32: attempts >= 26. */
    boolean rule32Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 26;
    }

    /** FX_QUO_33: limitAmount > 1000. */
    boolean rule33LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_QUO_34: priority > 25. */
    boolean rule34Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 25;
    }

    /** FX_QUO_35: ratePercent > 28.92. */
    boolean rule35RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("28.92")) > 0;
    }

    /** FX_QUO_36: term < 8. */
    boolean rule36Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 8;
    }

    /** FX_QUO_37: score > 14. */
    boolean rule37Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 14;
    }

    /** FX_QUO_38: amount >= 10000. */
    boolean rule38Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** FX_QUO_39: feeAmount >= 500. */
    boolean rule39FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** FX_QUO_40: attempts > 36. */
    boolean rule40Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 36;
    }

    /** FX_QUO_41: limitAmount < 250. */
    boolean rule41LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** FX_QUO_42: priority < 27. */
    boolean rule42Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 27;
    }

    /** FX_QUO_43: ratePercent >= 18.62. */
    boolean rule43RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("18.62")) >= 0;
    }

    /** FX_QUO_44: term < 21. */
    boolean rule44Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 21;
    }

    /** FX_QUO_45: score >= 15. */
    boolean rule45Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 15;
    }

    /** FX_QUO_46: amount > 500. */
    boolean rule46Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_QUO_47: feeAmount >= 25000. */
    boolean rule47FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** FX_QUO_48: attempts > 3. */
    boolean rule48Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 3;
    }

    /** FX_QUO_49: limitAmount > 5000. */
    boolean rule49LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** FX_QUO_50: priority < 30. */
    boolean rule50Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 30;
    }

    /** FX_QUO_51: ratePercent > 4.02. */
    boolean rule51RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("4.02")) > 0;
    }

    /** FX_QUO_52: term > 27. */
    boolean rule52Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 27;
    }

    /** FX_QUO_53: score >= 5. */
    boolean rule53Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 5;
    }

    /** FX_QUO_54: amount >= 25000. */
    boolean rule54Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** FX_QUO_55: feeAmount > 25000. */
    boolean rule55FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** FX_QUO_56: attempts < 7. */
    boolean rule56Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 7;
    }

    /** FX_QUO_57: limitAmount > 500. */
    boolean rule57LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_QUO_58: priority > 22. */
    boolean rule58Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 22;
    }

    /** FX_QUO_59: ratePercent >= 10.57. */
    boolean rule59RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("10.57")) >= 0;
    }

    /** FX_QUO_60: term >= 34. */
    boolean rule60Term(FxQuote fxQuote) {
        return fxQuote.getTerm() >= 34;
    }

    /** FX_QUO_61: score >= 36. */
    boolean rule61Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 36;
    }

    /** FX_QUO_62: amount < 1000. */
    boolean rule62Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** FX_QUO_63: feeAmount > 5000. */
    boolean rule63FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** FX_QUO_64: attempts >= 8. */
    boolean rule64Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 8;
    }

    /** FX_QUO_65: limitAmount >= 2500. */
    boolean rule65LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_QUO_66: priority > 27. */
    boolean rule66Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 27;
    }

    /** FX_QUO_67: ratePercent >= 29.08. */
    boolean rule67RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("29.08")) >= 0;
    }

    /** FX_QUO_68: term < 24. */
    boolean rule68Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 24;
    }

    /** FX_QUO_69: score > 8. */
    boolean rule69Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 8;
    }

    /** FX_QUO_70: amount > 500. */
    boolean rule70Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_QUO_71: feeAmount >= 500. */
    boolean rule71FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** FX_QUO_72: attempts < 2. */
    boolean rule72Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 2;
    }

    /** FX_QUO_73: limitAmount >= 5000. */
    boolean rule73LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** FX_QUO_74: priority > 38. */
    boolean rule74Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 38;
    }

    /** FX_QUO_75: ratePercent >= 20.47. */
    boolean rule75RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("20.47")) >= 0;
    }

    /** FX_QUO_76: term >= 20. */
    boolean rule76Term(FxQuote fxQuote) {
        return fxQuote.getTerm() >= 20;
    }

    /** FX_QUO_77: score < 27. */
    boolean rule77Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 27;
    }

    /** FX_QUO_78: amount > 10000. */
    boolean rule78Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_QUO_79: feeAmount > 25000. */
    boolean rule79FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** FX_QUO_80: attempts >= 31. */
    boolean rule80Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 31;
    }

    /** FX_QUO_81: limitAmount > 1000. */
    boolean rule81LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_QUO_82: priority > 11. */
    boolean rule82Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 11;
    }

    /** FX_QUO_83: ratePercent > 5.26. */
    boolean rule83RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("5.26")) > 0;
    }

    /** FX_QUO_84: term > 18. */
    boolean rule84Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 18;
    }

    /** FX_QUO_85: score > 12. */
    boolean rule85Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 12;
    }

    /** FX_QUO_86: amount < 2500. */
    boolean rule86Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** FX_QUO_87: feeAmount >= 5000. */
    boolean rule87FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** FX_QUO_88: attempts > 36. */
    boolean rule88Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 36;
    }

    /** FX_QUO_89: limitAmount > 5000. */
    boolean rule89LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** FX_QUO_90: priority >= 35. */
    boolean rule90Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 35;
    }

    /** FX_QUO_91: ratePercent >= 19.73. */
    boolean rule91RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("19.73")) >= 0;
    }

    /** FX_QUO_92: term < 26. */
    boolean rule92Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 26;
    }

    /** FX_QUO_93: score < 31. */
    boolean rule93Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 31;
    }

    /** FX_QUO_94: amount >= 5000. */
    boolean rule94Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** FX_QUO_95: feeAmount >= 10000. */
    boolean rule95FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** FX_QUO_96: attempts >= 40. */
    boolean rule96Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 40;
    }

    /** FX_QUO_97: limitAmount > 1000. */
    boolean rule97LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }
}

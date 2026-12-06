package com.ovenstead.fx.rules.service;

import com.ovenstead.fx.rules.domain.FxQuote;
import com.ovenstead.fx.rules.repository.FxQuoteRepository;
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
        if (rule1Score(fxQuote)) {
            problems.add("FX_QUO_01");
        }
        if (rule2FeeAmount(fxQuote)) {
            problems.add("FX_QUO_02");
        }
        if (rule3Priority(fxQuote)) {
            problems.add("FX_QUO_03");
        }
        if (rule4LimitAmount(fxQuote)) {
            problems.add("FX_QUO_04");
        }
        if (rule5RatePercent(fxQuote)) {
            problems.add("FX_QUO_05");
        }
        if (rule6Attempts(fxQuote)) {
            problems.add("FX_QUO_06");
        }
        if (rule7Term(fxQuote)) {
            problems.add("FX_QUO_07");
        }
        if (rule8Amount(fxQuote)) {
            problems.add("FX_QUO_08");
        }
        if (rule9Score(fxQuote)) {
            problems.add("FX_QUO_09");
        }
        if (rule10FeeAmount(fxQuote)) {
            problems.add("FX_QUO_10");
        }
        if (rule11Priority(fxQuote)) {
            problems.add("FX_QUO_11");
        }
        if (rule12LimitAmount(fxQuote)) {
            problems.add("FX_QUO_12");
        }
        if (rule13RatePercent(fxQuote)) {
            problems.add("FX_QUO_13");
        }
        if (rule14Attempts(fxQuote)) {
            problems.add("FX_QUO_14");
        }
        if (rule15Term(fxQuote)) {
            problems.add("FX_QUO_15");
        }
        if (rule16Amount(fxQuote)) {
            problems.add("FX_QUO_16");
        }
        if (rule17Score(fxQuote)) {
            problems.add("FX_QUO_17");
        }
        if (rule18FeeAmount(fxQuote)) {
            problems.add("FX_QUO_18");
        }
        if (rule19Priority(fxQuote)) {
            problems.add("FX_QUO_19");
        }
        if (rule20LimitAmount(fxQuote)) {
            problems.add("FX_QUO_20");
        }
        if (rule21RatePercent(fxQuote)) {
            problems.add("FX_QUO_21");
        }
        if (rule22Attempts(fxQuote)) {
            problems.add("FX_QUO_22");
        }
        if (rule23Term(fxQuote)) {
            problems.add("FX_QUO_23");
        }
        if (rule24Amount(fxQuote)) {
            problems.add("FX_QUO_24");
        }
        if (rule25Score(fxQuote)) {
            problems.add("FX_QUO_25");
        }
        if (rule26FeeAmount(fxQuote)) {
            problems.add("FX_QUO_26");
        }
        if (rule27Priority(fxQuote)) {
            problems.add("FX_QUO_27");
        }
        if (rule28LimitAmount(fxQuote)) {
            problems.add("FX_QUO_28");
        }
        if (rule29RatePercent(fxQuote)) {
            problems.add("FX_QUO_29");
        }
        if (rule30Attempts(fxQuote)) {
            problems.add("FX_QUO_30");
        }
        if (rule31Term(fxQuote)) {
            problems.add("FX_QUO_31");
        }
        if (rule32Amount(fxQuote)) {
            problems.add("FX_QUO_32");
        }
        if (rule33Score(fxQuote)) {
            problems.add("FX_QUO_33");
        }
        if (rule34FeeAmount(fxQuote)) {
            problems.add("FX_QUO_34");
        }
        if (rule35Priority(fxQuote)) {
            problems.add("FX_QUO_35");
        }
        if (rule36LimitAmount(fxQuote)) {
            problems.add("FX_QUO_36");
        }
        if (rule37RatePercent(fxQuote)) {
            problems.add("FX_QUO_37");
        }
        if (rule38Attempts(fxQuote)) {
            problems.add("FX_QUO_38");
        }
        if (rule39Term(fxQuote)) {
            problems.add("FX_QUO_39");
        }
        if (rule40Amount(fxQuote)) {
            problems.add("FX_QUO_40");
        }
        if (rule41Score(fxQuote)) {
            problems.add("FX_QUO_41");
        }
        if (rule42FeeAmount(fxQuote)) {
            problems.add("FX_QUO_42");
        }
        if (rule43Priority(fxQuote)) {
            problems.add("FX_QUO_43");
        }
        if (rule44LimitAmount(fxQuote)) {
            problems.add("FX_QUO_44");
        }
        if (rule45RatePercent(fxQuote)) {
            problems.add("FX_QUO_45");
        }
        if (rule46Attempts(fxQuote)) {
            problems.add("FX_QUO_46");
        }
        if (rule47Term(fxQuote)) {
            problems.add("FX_QUO_47");
        }
        if (rule48Amount(fxQuote)) {
            problems.add("FX_QUO_48");
        }
        if (rule49Score(fxQuote)) {
            problems.add("FX_QUO_49");
        }
        if (rule50FeeAmount(fxQuote)) {
            problems.add("FX_QUO_50");
        }
        if (rule51Priority(fxQuote)) {
            problems.add("FX_QUO_51");
        }
        if (rule52LimitAmount(fxQuote)) {
            problems.add("FX_QUO_52");
        }
        if (rule53RatePercent(fxQuote)) {
            problems.add("FX_QUO_53");
        }
        if (rule54Attempts(fxQuote)) {
            problems.add("FX_QUO_54");
        }
        if (rule55Term(fxQuote)) {
            problems.add("FX_QUO_55");
        }
        if (rule56Amount(fxQuote)) {
            problems.add("FX_QUO_56");
        }
        if (rule57Score(fxQuote)) {
            problems.add("FX_QUO_57");
        }
        if (rule58FeeAmount(fxQuote)) {
            problems.add("FX_QUO_58");
        }
        if (rule59Priority(fxQuote)) {
            problems.add("FX_QUO_59");
        }
        if (rule60LimitAmount(fxQuote)) {
            problems.add("FX_QUO_60");
        }
        if (rule61RatePercent(fxQuote)) {
            problems.add("FX_QUO_61");
        }
        if (rule62Attempts(fxQuote)) {
            problems.add("FX_QUO_62");
        }
        if (rule63Term(fxQuote)) {
            problems.add("FX_QUO_63");
        }
        if (rule64Amount(fxQuote)) {
            problems.add("FX_QUO_64");
        }
        if (rule65Score(fxQuote)) {
            problems.add("FX_QUO_65");
        }
        if (rule66FeeAmount(fxQuote)) {
            problems.add("FX_QUO_66");
        }
        if (rule67Priority(fxQuote)) {
            problems.add("FX_QUO_67");
        }
        if (rule68LimitAmount(fxQuote)) {
            problems.add("FX_QUO_68");
        }
        if (rule69RatePercent(fxQuote)) {
            problems.add("FX_QUO_69");
        }
        if (rule70Attempts(fxQuote)) {
            problems.add("FX_QUO_70");
        }
        if (rule71Term(fxQuote)) {
            problems.add("FX_QUO_71");
        }
        if (rule72Amount(fxQuote)) {
            problems.add("FX_QUO_72");
        }
        if (rule73Score(fxQuote)) {
            problems.add("FX_QUO_73");
        }
        if (rule74FeeAmount(fxQuote)) {
            problems.add("FX_QUO_74");
        }
        if (rule75Priority(fxQuote)) {
            problems.add("FX_QUO_75");
        }
        if (rule76LimitAmount(fxQuote)) {
            problems.add("FX_QUO_76");
        }
        if (rule77RatePercent(fxQuote)) {
            problems.add("FX_QUO_77");
        }
        if (rule78Attempts(fxQuote)) {
            problems.add("FX_QUO_78");
        }
        if (rule79Term(fxQuote)) {
            problems.add("FX_QUO_79");
        }
        if (rule80Amount(fxQuote)) {
            problems.add("FX_QUO_80");
        }
        if (rule81Score(fxQuote)) {
            problems.add("FX_QUO_81");
        }
        if (rule82FeeAmount(fxQuote)) {
            problems.add("FX_QUO_82");
        }
        if (rule83Priority(fxQuote)) {
            problems.add("FX_QUO_83");
        }
        if (rule84LimitAmount(fxQuote)) {
            problems.add("FX_QUO_84");
        }
        if (rule85RatePercent(fxQuote)) {
            problems.add("FX_QUO_85");
        }
        if (rule86Attempts(fxQuote)) {
            problems.add("FX_QUO_86");
        }
        if (rule87Term(fxQuote)) {
            problems.add("FX_QUO_87");
        }
        if (rule88Amount(fxQuote)) {
            problems.add("FX_QUO_88");
        }
        if (rule89Score(fxQuote)) {
            problems.add("FX_QUO_89");
        }
        if (rule90FeeAmount(fxQuote)) {
            problems.add("FX_QUO_90");
        }
        if (rule91Priority(fxQuote)) {
            problems.add("FX_QUO_91");
        }
        if (rule92LimitAmount(fxQuote)) {
            problems.add("FX_QUO_92");
        }
        if (rule93RatePercent(fxQuote)) {
            problems.add("FX_QUO_93");
        }
        if (rule94Attempts(fxQuote)) {
            problems.add("FX_QUO_94");
        }
        if (rule95Term(fxQuote)) {
            problems.add("FX_QUO_95");
        }
        if (rule96Amount(fxQuote)) {
            problems.add("FX_QUO_96");
        }
        if (rule97Score(fxQuote)) {
            problems.add("FX_QUO_97");
        }
        if (rule98FeeAmount(fxQuote)) {
            problems.add("FX_QUO_98");
        }
        return problems;
    }

    /** FX_QUO_01: score < 39. */
    boolean rule1Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 39;
    }

    /** FX_QUO_02: feeAmount >= 5000. */
    boolean rule2FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** FX_QUO_03: priority >= 34. */
    boolean rule3Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 34;
    }

    /** FX_QUO_04: limitAmount > 500. */
    boolean rule4LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_QUO_05: ratePercent < 0.84. */
    boolean rule5RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("0.84")) < 0;
    }

    /** FX_QUO_06: attempts < 34. */
    boolean rule6Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 34;
    }

    /** FX_QUO_07: term < 35. */
    boolean rule7Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 35;
    }

    /** FX_QUO_08: amount < 1000. */
    boolean rule8Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** FX_QUO_09: score < 14. */
    boolean rule9Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 14;
    }

    /** FX_QUO_10: feeAmount >= 1000. */
    boolean rule10FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** FX_QUO_11: priority >= 11. */
    boolean rule11Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 11;
    }

    /** FX_QUO_12: limitAmount < 25000. */
    boolean rule12LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** FX_QUO_13: ratePercent < 22.35. */
    boolean rule13RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("22.35")) < 0;
    }

    /** FX_QUO_14: attempts >= 6. */
    boolean rule14Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 6;
    }

    /** FX_QUO_15: term > 19. */
    boolean rule15Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 19;
    }

    /** FX_QUO_16: amount > 25000. */
    boolean rule16Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** FX_QUO_17: score < 2. */
    boolean rule17Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 2;
    }

    /** FX_QUO_18: feeAmount > 5000. */
    boolean rule18FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** FX_QUO_19: priority > 38. */
    boolean rule19Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 38;
    }

    /** FX_QUO_20: limitAmount < 1000. */
    boolean rule20LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** FX_QUO_21: ratePercent < 22.2. */
    boolean rule21RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("22.2")) < 0;
    }

    /** FX_QUO_22: attempts > 13. */
    boolean rule22Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 13;
    }

    /** FX_QUO_23: term > 30. */
    boolean rule23Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 30;
    }

    /** FX_QUO_24: amount < 5000. */
    boolean rule24Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** FX_QUO_25: score > 16. */
    boolean rule25Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 16;
    }

    /** FX_QUO_26: feeAmount >= 2500. */
    boolean rule26FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_QUO_27: priority < 23. */
    boolean rule27Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 23;
    }

    /** FX_QUO_28: limitAmount > 25000. */
    boolean rule28LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** FX_QUO_29: ratePercent >= 1.56. */
    boolean rule29RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("1.56")) >= 0;
    }

    /** FX_QUO_30: attempts >= 7. */
    boolean rule30Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 7;
    }

    /** FX_QUO_31: term >= 33. */
    boolean rule31Term(FxQuote fxQuote) {
        return fxQuote.getTerm() >= 33;
    }

    /** FX_QUO_32: amount > 1000. */
    boolean rule32Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_QUO_33: score < 30. */
    boolean rule33Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 30;
    }

    /** FX_QUO_34: feeAmount >= 5000. */
    boolean rule34FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** FX_QUO_35: priority < 33. */
    boolean rule35Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 33;
    }

    /** FX_QUO_36: limitAmount >= 500. */
    boolean rule36LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** FX_QUO_37: ratePercent > 16.28. */
    boolean rule37RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("16.28")) > 0;
    }

    /** FX_QUO_38: attempts > 36. */
    boolean rule38Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 36;
    }

    /** FX_QUO_39: term > 28. */
    boolean rule39Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 28;
    }

    /** FX_QUO_40: amount >= 1000. */
    boolean rule40Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** FX_QUO_41: score < 15. */
    boolean rule41Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 15;
    }

    /** FX_QUO_42: feeAmount >= 250. */
    boolean rule42FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** FX_QUO_43: priority > 40. */
    boolean rule43Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 40;
    }

    /** FX_QUO_44: limitAmount >= 5000. */
    boolean rule44LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** FX_QUO_45: ratePercent >= 2.96. */
    boolean rule45RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("2.96")) >= 0;
    }

    /** FX_QUO_46: attempts >= 28. */
    boolean rule46Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 28;
    }

    /** FX_QUO_47: term < 6. */
    boolean rule47Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 6;
    }

    /** FX_QUO_48: amount > 500. */
    boolean rule48Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_QUO_49: score < 21. */
    boolean rule49Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 21;
    }

    /** FX_QUO_50: feeAmount < 1000. */
    boolean rule50FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** FX_QUO_51: priority >= 20. */
    boolean rule51Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 20;
    }

    /** FX_QUO_52: limitAmount > 25000. */
    boolean rule52LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** FX_QUO_53: ratePercent > 26.7. */
    boolean rule53RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("26.7")) > 0;
    }

    /** FX_QUO_54: attempts < 21. */
    boolean rule54Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 21;
    }

    /** FX_QUO_55: term >= 33. */
    boolean rule55Term(FxQuote fxQuote) {
        return fxQuote.getTerm() >= 33;
    }

    /** FX_QUO_56: amount > 250. */
    boolean rule56Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** FX_QUO_57: score >= 33. */
    boolean rule57Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 33;
    }

    /** FX_QUO_58: feeAmount < 10000. */
    boolean rule58FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_QUO_59: priority >= 19. */
    boolean rule59Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 19;
    }

    /** FX_QUO_60: limitAmount < 2500. */
    boolean rule60LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** FX_QUO_61: ratePercent < 9.68. */
    boolean rule61RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("9.68")) < 0;
    }

    /** FX_QUO_62: attempts >= 11. */
    boolean rule62Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 11;
    }

    /** FX_QUO_63: term < 20. */
    boolean rule63Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 20;
    }

    /** FX_QUO_64: amount > 1000. */
    boolean rule64Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_QUO_65: score > 14. */
    boolean rule65Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 14;
    }

    /** FX_QUO_66: feeAmount > 25000. */
    boolean rule66FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** FX_QUO_67: priority < 10. */
    boolean rule67Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 10;
    }

    /** FX_QUO_68: limitAmount > 2500. */
    boolean rule68LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** FX_QUO_69: ratePercent > 7.2. */
    boolean rule69RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("7.2")) > 0;
    }

    /** FX_QUO_70: attempts < 32. */
    boolean rule70Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 32;
    }

    /** FX_QUO_71: term >= 32. */
    boolean rule71Term(FxQuote fxQuote) {
        return fxQuote.getTerm() >= 32;
    }

    /** FX_QUO_72: amount >= 10000. */
    boolean rule72Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** FX_QUO_73: score >= 5. */
    boolean rule73Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 5;
    }

    /** FX_QUO_74: feeAmount > 250. */
    boolean rule74FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** FX_QUO_75: priority < 7. */
    boolean rule75Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 7;
    }

    /** FX_QUO_76: limitAmount > 2500. */
    boolean rule76LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** FX_QUO_77: ratePercent > 5.87. */
    boolean rule77RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("5.87")) > 0;
    }

    /** FX_QUO_78: attempts > 32. */
    boolean rule78Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 32;
    }

    /** FX_QUO_79: term < 17. */
    boolean rule79Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 17;
    }

    /** FX_QUO_80: amount > 25000. */
    boolean rule80Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** FX_QUO_81: score > 2. */
    boolean rule81Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 2;
    }

    /** FX_QUO_82: feeAmount < 250. */
    boolean rule82FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** FX_QUO_83: priority >= 16. */
    boolean rule83Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 16;
    }

    /** FX_QUO_84: limitAmount < 1000. */
    boolean rule84LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** FX_QUO_85: ratePercent >= 4.55. */
    boolean rule85RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("4.55")) >= 0;
    }

    /** FX_QUO_86: attempts > 13. */
    boolean rule86Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 13;
    }

    /** FX_QUO_87: term > 36. */
    boolean rule87Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 36;
    }

    /** FX_QUO_88: amount < 500. */
    boolean rule88Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_QUO_89: score >= 29. */
    boolean rule89Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 29;
    }

    /** FX_QUO_90: feeAmount >= 250. */
    boolean rule90FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** FX_QUO_91: priority >= 18. */
    boolean rule91Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 18;
    }

    /** FX_QUO_92: limitAmount < 500. */
    boolean rule92LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_QUO_93: ratePercent >= 21.71. */
    boolean rule93RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("21.71")) >= 0;
    }

    /** FX_QUO_94: attempts < 9. */
    boolean rule94Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 9;
    }

    /** FX_QUO_95: term >= 33. */
    boolean rule95Term(FxQuote fxQuote) {
        return fxQuote.getTerm() >= 33;
    }

    /** FX_QUO_96: amount > 500. */
    boolean rule96Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_QUO_97: score > 8. */
    boolean rule97Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 8;
    }

    /** FX_QUO_98: feeAmount >= 25000. */
    boolean rule98FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }
}

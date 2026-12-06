package com.ovenstead.fx.batch2.service;

import com.ovenstead.fx.batch2.domain.FxQuote;
import com.ovenstead.fx.batch2.repository.FxQuoteRepository;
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
        if (rule3Term(fxQuote)) {
            problems.add("FX_QUO_03");
        }
        if (rule4Attempts(fxQuote)) {
            problems.add("FX_QUO_04");
        }
        if (rule5RatePercent(fxQuote)) {
            problems.add("FX_QUO_05");
        }
        if (rule6FeeAmount(fxQuote)) {
            problems.add("FX_QUO_06");
        }
        if (rule7Amount(fxQuote)) {
            problems.add("FX_QUO_07");
        }
        if (rule8Score(fxQuote)) {
            problems.add("FX_QUO_08");
        }
        if (rule9LimitAmount(fxQuote)) {
            problems.add("FX_QUO_09");
        }
        if (rule10Priority(fxQuote)) {
            problems.add("FX_QUO_10");
        }
        if (rule11Term(fxQuote)) {
            problems.add("FX_QUO_11");
        }
        if (rule12Attempts(fxQuote)) {
            problems.add("FX_QUO_12");
        }
        if (rule13RatePercent(fxQuote)) {
            problems.add("FX_QUO_13");
        }
        if (rule14FeeAmount(fxQuote)) {
            problems.add("FX_QUO_14");
        }
        if (rule15Amount(fxQuote)) {
            problems.add("FX_QUO_15");
        }
        if (rule16Score(fxQuote)) {
            problems.add("FX_QUO_16");
        }
        if (rule17LimitAmount(fxQuote)) {
            problems.add("FX_QUO_17");
        }
        if (rule18Priority(fxQuote)) {
            problems.add("FX_QUO_18");
        }
        if (rule19Term(fxQuote)) {
            problems.add("FX_QUO_19");
        }
        if (rule20Attempts(fxQuote)) {
            problems.add("FX_QUO_20");
        }
        if (rule21RatePercent(fxQuote)) {
            problems.add("FX_QUO_21");
        }
        if (rule22FeeAmount(fxQuote)) {
            problems.add("FX_QUO_22");
        }
        if (rule23Amount(fxQuote)) {
            problems.add("FX_QUO_23");
        }
        if (rule24Score(fxQuote)) {
            problems.add("FX_QUO_24");
        }
        if (rule25LimitAmount(fxQuote)) {
            problems.add("FX_QUO_25");
        }
        if (rule26Priority(fxQuote)) {
            problems.add("FX_QUO_26");
        }
        if (rule27Term(fxQuote)) {
            problems.add("FX_QUO_27");
        }
        if (rule28Attempts(fxQuote)) {
            problems.add("FX_QUO_28");
        }
        if (rule29RatePercent(fxQuote)) {
            problems.add("FX_QUO_29");
        }
        if (rule30FeeAmount(fxQuote)) {
            problems.add("FX_QUO_30");
        }
        if (rule31Amount(fxQuote)) {
            problems.add("FX_QUO_31");
        }
        if (rule32Score(fxQuote)) {
            problems.add("FX_QUO_32");
        }
        if (rule33LimitAmount(fxQuote)) {
            problems.add("FX_QUO_33");
        }
        if (rule34Priority(fxQuote)) {
            problems.add("FX_QUO_34");
        }
        if (rule35Term(fxQuote)) {
            problems.add("FX_QUO_35");
        }
        if (rule36Attempts(fxQuote)) {
            problems.add("FX_QUO_36");
        }
        if (rule37RatePercent(fxQuote)) {
            problems.add("FX_QUO_37");
        }
        if (rule38FeeAmount(fxQuote)) {
            problems.add("FX_QUO_38");
        }
        if (rule39Amount(fxQuote)) {
            problems.add("FX_QUO_39");
        }
        if (rule40Score(fxQuote)) {
            problems.add("FX_QUO_40");
        }
        if (rule41LimitAmount(fxQuote)) {
            problems.add("FX_QUO_41");
        }
        if (rule42Priority(fxQuote)) {
            problems.add("FX_QUO_42");
        }
        if (rule43Term(fxQuote)) {
            problems.add("FX_QUO_43");
        }
        if (rule44Attempts(fxQuote)) {
            problems.add("FX_QUO_44");
        }
        if (rule45RatePercent(fxQuote)) {
            problems.add("FX_QUO_45");
        }
        if (rule46FeeAmount(fxQuote)) {
            problems.add("FX_QUO_46");
        }
        if (rule47Amount(fxQuote)) {
            problems.add("FX_QUO_47");
        }
        if (rule48Score(fxQuote)) {
            problems.add("FX_QUO_48");
        }
        if (rule49LimitAmount(fxQuote)) {
            problems.add("FX_QUO_49");
        }
        if (rule50Priority(fxQuote)) {
            problems.add("FX_QUO_50");
        }
        if (rule51Term(fxQuote)) {
            problems.add("FX_QUO_51");
        }
        if (rule52Attempts(fxQuote)) {
            problems.add("FX_QUO_52");
        }
        if (rule53RatePercent(fxQuote)) {
            problems.add("FX_QUO_53");
        }
        if (rule54FeeAmount(fxQuote)) {
            problems.add("FX_QUO_54");
        }
        if (rule55Amount(fxQuote)) {
            problems.add("FX_QUO_55");
        }
        if (rule56Score(fxQuote)) {
            problems.add("FX_QUO_56");
        }
        if (rule57LimitAmount(fxQuote)) {
            problems.add("FX_QUO_57");
        }
        if (rule58Priority(fxQuote)) {
            problems.add("FX_QUO_58");
        }
        if (rule59Term(fxQuote)) {
            problems.add("FX_QUO_59");
        }
        if (rule60Attempts(fxQuote)) {
            problems.add("FX_QUO_60");
        }
        if (rule61RatePercent(fxQuote)) {
            problems.add("FX_QUO_61");
        }
        if (rule62FeeAmount(fxQuote)) {
            problems.add("FX_QUO_62");
        }
        if (rule63Amount(fxQuote)) {
            problems.add("FX_QUO_63");
        }
        if (rule64Score(fxQuote)) {
            problems.add("FX_QUO_64");
        }
        if (rule65LimitAmount(fxQuote)) {
            problems.add("FX_QUO_65");
        }
        if (rule66Priority(fxQuote)) {
            problems.add("FX_QUO_66");
        }
        if (rule67Term(fxQuote)) {
            problems.add("FX_QUO_67");
        }
        if (rule68Attempts(fxQuote)) {
            problems.add("FX_QUO_68");
        }
        if (rule69RatePercent(fxQuote)) {
            problems.add("FX_QUO_69");
        }
        if (rule70FeeAmount(fxQuote)) {
            problems.add("FX_QUO_70");
        }
        if (rule71Amount(fxQuote)) {
            problems.add("FX_QUO_71");
        }
        if (rule72Score(fxQuote)) {
            problems.add("FX_QUO_72");
        }
        if (rule73LimitAmount(fxQuote)) {
            problems.add("FX_QUO_73");
        }
        if (rule74Priority(fxQuote)) {
            problems.add("FX_QUO_74");
        }
        if (rule75Term(fxQuote)) {
            problems.add("FX_QUO_75");
        }
        if (rule76Attempts(fxQuote)) {
            problems.add("FX_QUO_76");
        }
        if (rule77RatePercent(fxQuote)) {
            problems.add("FX_QUO_77");
        }
        if (rule78FeeAmount(fxQuote)) {
            problems.add("FX_QUO_78");
        }
        if (rule79Amount(fxQuote)) {
            problems.add("FX_QUO_79");
        }
        if (rule80Score(fxQuote)) {
            problems.add("FX_QUO_80");
        }
        if (rule81LimitAmount(fxQuote)) {
            problems.add("FX_QUO_81");
        }
        if (rule82Priority(fxQuote)) {
            problems.add("FX_QUO_82");
        }
        if (rule83Term(fxQuote)) {
            problems.add("FX_QUO_83");
        }
        if (rule84Attempts(fxQuote)) {
            problems.add("FX_QUO_84");
        }
        if (rule85RatePercent(fxQuote)) {
            problems.add("FX_QUO_85");
        }
        if (rule86FeeAmount(fxQuote)) {
            problems.add("FX_QUO_86");
        }
        if (rule87Amount(fxQuote)) {
            problems.add("FX_QUO_87");
        }
        if (rule88Score(fxQuote)) {
            problems.add("FX_QUO_88");
        }
        if (rule89LimitAmount(fxQuote)) {
            problems.add("FX_QUO_89");
        }
        if (rule90Priority(fxQuote)) {
            problems.add("FX_QUO_90");
        }
        if (rule91Term(fxQuote)) {
            problems.add("FX_QUO_91");
        }
        if (rule92Attempts(fxQuote)) {
            problems.add("FX_QUO_92");
        }
        if (rule93RatePercent(fxQuote)) {
            problems.add("FX_QUO_93");
        }
        if (rule94FeeAmount(fxQuote)) {
            problems.add("FX_QUO_94");
        }
        if (rule95Amount(fxQuote)) {
            problems.add("FX_QUO_95");
        }
        if (rule96Score(fxQuote)) {
            problems.add("FX_QUO_96");
        }
        if (rule97LimitAmount(fxQuote)) {
            problems.add("FX_QUO_97");
        }
        return problems;
    }

    /** FX_QUO_01: limitAmount >= 250. */
    boolean rule1LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** FX_QUO_02: priority >= 14. */
    boolean rule2Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 14;
    }

    /** FX_QUO_03: term < 39. */
    boolean rule3Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 39;
    }

    /** FX_QUO_04: attempts > 32. */
    boolean rule4Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 32;
    }

    /** FX_QUO_05: ratePercent < 2.49. */
    boolean rule5RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("2.49")) < 0;
    }

    /** FX_QUO_06: feeAmount < 25000. */
    boolean rule6FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** FX_QUO_07: amount < 25000. */
    boolean rule7Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** FX_QUO_08: score < 8. */
    boolean rule8Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 8;
    }

    /** FX_QUO_09: limitAmount < 250. */
    boolean rule9LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** FX_QUO_10: priority >= 22. */
    boolean rule10Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 22;
    }

    /** FX_QUO_11: term < 17. */
    boolean rule11Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 17;
    }

    /** FX_QUO_12: attempts < 30. */
    boolean rule12Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 30;
    }

    /** FX_QUO_13: ratePercent < 25.3. */
    boolean rule13RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("25.3")) < 0;
    }

    /** FX_QUO_14: feeAmount < 25000. */
    boolean rule14FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** FX_QUO_15: amount >= 2500. */
    boolean rule15Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_QUO_16: score > 18. */
    boolean rule16Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 18;
    }

    /** FX_QUO_17: limitAmount > 250. */
    boolean rule17LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** FX_QUO_18: priority < 25. */
    boolean rule18Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 25;
    }

    /** FX_QUO_19: term > 7. */
    boolean rule19Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 7;
    }

    /** FX_QUO_20: attempts >= 2. */
    boolean rule20Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 2;
    }

    /** FX_QUO_21: ratePercent >= 27.63. */
    boolean rule21RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("27.63")) >= 0;
    }

    /** FX_QUO_22: feeAmount >= 5000. */
    boolean rule22FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** FX_QUO_23: amount >= 250. */
    boolean rule23Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** FX_QUO_24: score >= 21. */
    boolean rule24Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 21;
    }

    /** FX_QUO_25: limitAmount >= 2500. */
    boolean rule25LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_QUO_26: priority > 2. */
    boolean rule26Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 2;
    }

    /** FX_QUO_27: term >= 9. */
    boolean rule27Term(FxQuote fxQuote) {
        return fxQuote.getTerm() >= 9;
    }

    /** FX_QUO_28: attempts < 35. */
    boolean rule28Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 35;
    }

    /** FX_QUO_29: ratePercent >= 19.15. */
    boolean rule29RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("19.15")) >= 0;
    }

    /** FX_QUO_30: feeAmount >= 10000. */
    boolean rule30FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** FX_QUO_31: amount >= 10000. */
    boolean rule31Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** FX_QUO_32: score > 22. */
    boolean rule32Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 22;
    }

    /** FX_QUO_33: limitAmount < 500. */
    boolean rule33LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_QUO_34: priority >= 18. */
    boolean rule34Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 18;
    }

    /** FX_QUO_35: term < 15. */
    boolean rule35Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 15;
    }

    /** FX_QUO_36: attempts > 28. */
    boolean rule36Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 28;
    }

    /** FX_QUO_37: ratePercent > 7.53. */
    boolean rule37RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("7.53")) > 0;
    }

    /** FX_QUO_38: feeAmount > 5000. */
    boolean rule38FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** FX_QUO_39: amount > 5000. */
    boolean rule39Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** FX_QUO_40: score < 6. */
    boolean rule40Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 6;
    }

    /** FX_QUO_41: limitAmount < 5000. */
    boolean rule41LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** FX_QUO_42: priority >= 9. */
    boolean rule42Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 9;
    }

    /** FX_QUO_43: term < 6. */
    boolean rule43Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 6;
    }

    /** FX_QUO_44: attempts > 26. */
    boolean rule44Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 26;
    }

    /** FX_QUO_45: ratePercent >= 8.99. */
    boolean rule45RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("8.99")) >= 0;
    }

    /** FX_QUO_46: feeAmount < 1000. */
    boolean rule46FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** FX_QUO_47: amount < 10000. */
    boolean rule47Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_QUO_48: score >= 11. */
    boolean rule48Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 11;
    }

    /** FX_QUO_49: limitAmount < 500. */
    boolean rule49LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_QUO_50: priority < 3. */
    boolean rule50Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 3;
    }

    /** FX_QUO_51: term < 29. */
    boolean rule51Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 29;
    }

    /** FX_QUO_52: attempts >= 16. */
    boolean rule52Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 16;
    }

    /** FX_QUO_53: ratePercent > 14.8. */
    boolean rule53RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("14.8")) > 0;
    }

    /** FX_QUO_54: feeAmount > 1000. */
    boolean rule54FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_QUO_55: amount > 1000. */
    boolean rule55Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_QUO_56: score >= 31. */
    boolean rule56Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 31;
    }

    /** FX_QUO_57: limitAmount >= 500. */
    boolean rule57LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** FX_QUO_58: priority < 24. */
    boolean rule58Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 24;
    }

    /** FX_QUO_59: term >= 13. */
    boolean rule59Term(FxQuote fxQuote) {
        return fxQuote.getTerm() >= 13;
    }

    /** FX_QUO_60: attempts < 27. */
    boolean rule60Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 27;
    }

    /** FX_QUO_61: ratePercent > 1.01. */
    boolean rule61RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("1.01")) > 0;
    }

    /** FX_QUO_62: feeAmount < 2500. */
    boolean rule62FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** FX_QUO_63: amount > 1000. */
    boolean rule63Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_QUO_64: score >= 26. */
    boolean rule64Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 26;
    }

    /** FX_QUO_65: limitAmount < 500. */
    boolean rule65LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_QUO_66: priority > 32. */
    boolean rule66Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 32;
    }

    /** FX_QUO_67: term > 15. */
    boolean rule67Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 15;
    }

    /** FX_QUO_68: attempts > 36. */
    boolean rule68Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 36;
    }

    /** FX_QUO_69: ratePercent < 4.51. */
    boolean rule69RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("4.51")) < 0;
    }

    /** FX_QUO_70: feeAmount >= 500. */
    boolean rule70FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** FX_QUO_71: amount > 500. */
    boolean rule71Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_QUO_72: score >= 14. */
    boolean rule72Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 14;
    }

    /** FX_QUO_73: limitAmount < 500. */
    boolean rule73LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_QUO_74: priority > 7. */
    boolean rule74Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 7;
    }

    /** FX_QUO_75: term < 17. */
    boolean rule75Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 17;
    }

    /** FX_QUO_76: attempts > 26. */
    boolean rule76Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 26;
    }

    /** FX_QUO_77: ratePercent >= 8.85. */
    boolean rule77RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("8.85")) >= 0;
    }

    /** FX_QUO_78: feeAmount > 10000. */
    boolean rule78FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_QUO_79: amount < 25000. */
    boolean rule79Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** FX_QUO_80: score >= 17. */
    boolean rule80Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 17;
    }

    /** FX_QUO_81: limitAmount >= 250. */
    boolean rule81LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** FX_QUO_82: priority < 33. */
    boolean rule82Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 33;
    }

    /** FX_QUO_83: term > 7. */
    boolean rule83Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 7;
    }

    /** FX_QUO_84: attempts > 2. */
    boolean rule84Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 2;
    }

    /** FX_QUO_85: ratePercent > 29.42. */
    boolean rule85RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("29.42")) > 0;
    }

    /** FX_QUO_86: feeAmount >= 250. */
    boolean rule86FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** FX_QUO_87: amount >= 1000. */
    boolean rule87Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** FX_QUO_88: score < 7. */
    boolean rule88Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 7;
    }

    /** FX_QUO_89: limitAmount < 250. */
    boolean rule89LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** FX_QUO_90: priority < 4. */
    boolean rule90Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 4;
    }

    /** FX_QUO_91: term >= 6. */
    boolean rule91Term(FxQuote fxQuote) {
        return fxQuote.getTerm() >= 6;
    }

    /** FX_QUO_92: attempts > 28. */
    boolean rule92Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 28;
    }

    /** FX_QUO_93: ratePercent > 0.8. */
    boolean rule93RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("0.8")) > 0;
    }

    /** FX_QUO_94: feeAmount >= 25000. */
    boolean rule94FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** FX_QUO_95: amount >= 10000. */
    boolean rule95Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** FX_QUO_96: score >= 37. */
    boolean rule96Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 37;
    }

    /** FX_QUO_97: limitAmount >= 2500. */
    boolean rule97LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }
}

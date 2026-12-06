package com.ovenstead.fx.adapter.service;

import com.ovenstead.fx.adapter.domain.FxQuote;
import com.ovenstead.fx.adapter.repository.FxQuoteRepository;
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
        if (rule2Attempts(fxQuote)) {
            problems.add("FX_QUO_02");
        }
        if (rule3Amount(fxQuote)) {
            problems.add("FX_QUO_03");
        }
        if (rule4FeeAmount(fxQuote)) {
            problems.add("FX_QUO_04");
        }
        if (rule5Score(fxQuote)) {
            problems.add("FX_QUO_05");
        }
        if (rule6Term(fxQuote)) {
            problems.add("FX_QUO_06");
        }
        if (rule7RatePercent(fxQuote)) {
            problems.add("FX_QUO_07");
        }
        if (rule8Priority(fxQuote)) {
            problems.add("FX_QUO_08");
        }
        if (rule9LimitAmount(fxQuote)) {
            problems.add("FX_QUO_09");
        }
        if (rule10Attempts(fxQuote)) {
            problems.add("FX_QUO_10");
        }
        if (rule11Amount(fxQuote)) {
            problems.add("FX_QUO_11");
        }
        if (rule12FeeAmount(fxQuote)) {
            problems.add("FX_QUO_12");
        }
        if (rule13Score(fxQuote)) {
            problems.add("FX_QUO_13");
        }
        if (rule14Term(fxQuote)) {
            problems.add("FX_QUO_14");
        }
        if (rule15RatePercent(fxQuote)) {
            problems.add("FX_QUO_15");
        }
        if (rule16Priority(fxQuote)) {
            problems.add("FX_QUO_16");
        }
        if (rule17LimitAmount(fxQuote)) {
            problems.add("FX_QUO_17");
        }
        if (rule18Attempts(fxQuote)) {
            problems.add("FX_QUO_18");
        }
        if (rule19Amount(fxQuote)) {
            problems.add("FX_QUO_19");
        }
        if (rule20FeeAmount(fxQuote)) {
            problems.add("FX_QUO_20");
        }
        if (rule21Score(fxQuote)) {
            problems.add("FX_QUO_21");
        }
        if (rule22Term(fxQuote)) {
            problems.add("FX_QUO_22");
        }
        if (rule23RatePercent(fxQuote)) {
            problems.add("FX_QUO_23");
        }
        if (rule24Priority(fxQuote)) {
            problems.add("FX_QUO_24");
        }
        if (rule25LimitAmount(fxQuote)) {
            problems.add("FX_QUO_25");
        }
        if (rule26Attempts(fxQuote)) {
            problems.add("FX_QUO_26");
        }
        if (rule27Amount(fxQuote)) {
            problems.add("FX_QUO_27");
        }
        if (rule28FeeAmount(fxQuote)) {
            problems.add("FX_QUO_28");
        }
        if (rule29Score(fxQuote)) {
            problems.add("FX_QUO_29");
        }
        if (rule30Term(fxQuote)) {
            problems.add("FX_QUO_30");
        }
        if (rule31RatePercent(fxQuote)) {
            problems.add("FX_QUO_31");
        }
        if (rule32Priority(fxQuote)) {
            problems.add("FX_QUO_32");
        }
        if (rule33LimitAmount(fxQuote)) {
            problems.add("FX_QUO_33");
        }
        if (rule34Attempts(fxQuote)) {
            problems.add("FX_QUO_34");
        }
        if (rule35Amount(fxQuote)) {
            problems.add("FX_QUO_35");
        }
        if (rule36FeeAmount(fxQuote)) {
            problems.add("FX_QUO_36");
        }
        if (rule37Score(fxQuote)) {
            problems.add("FX_QUO_37");
        }
        if (rule38Term(fxQuote)) {
            problems.add("FX_QUO_38");
        }
        if (rule39RatePercent(fxQuote)) {
            problems.add("FX_QUO_39");
        }
        if (rule40Priority(fxQuote)) {
            problems.add("FX_QUO_40");
        }
        if (rule41LimitAmount(fxQuote)) {
            problems.add("FX_QUO_41");
        }
        if (rule42Attempts(fxQuote)) {
            problems.add("FX_QUO_42");
        }
        if (rule43Amount(fxQuote)) {
            problems.add("FX_QUO_43");
        }
        if (rule44FeeAmount(fxQuote)) {
            problems.add("FX_QUO_44");
        }
        if (rule45Score(fxQuote)) {
            problems.add("FX_QUO_45");
        }
        if (rule46Term(fxQuote)) {
            problems.add("FX_QUO_46");
        }
        if (rule47RatePercent(fxQuote)) {
            problems.add("FX_QUO_47");
        }
        if (rule48Priority(fxQuote)) {
            problems.add("FX_QUO_48");
        }
        if (rule49LimitAmount(fxQuote)) {
            problems.add("FX_QUO_49");
        }
        if (rule50Attempts(fxQuote)) {
            problems.add("FX_QUO_50");
        }
        if (rule51Amount(fxQuote)) {
            problems.add("FX_QUO_51");
        }
        if (rule52FeeAmount(fxQuote)) {
            problems.add("FX_QUO_52");
        }
        if (rule53Score(fxQuote)) {
            problems.add("FX_QUO_53");
        }
        if (rule54Term(fxQuote)) {
            problems.add("FX_QUO_54");
        }
        if (rule55RatePercent(fxQuote)) {
            problems.add("FX_QUO_55");
        }
        if (rule56Priority(fxQuote)) {
            problems.add("FX_QUO_56");
        }
        if (rule57LimitAmount(fxQuote)) {
            problems.add("FX_QUO_57");
        }
        if (rule58Attempts(fxQuote)) {
            problems.add("FX_QUO_58");
        }
        if (rule59Amount(fxQuote)) {
            problems.add("FX_QUO_59");
        }
        if (rule60FeeAmount(fxQuote)) {
            problems.add("FX_QUO_60");
        }
        if (rule61Score(fxQuote)) {
            problems.add("FX_QUO_61");
        }
        if (rule62Term(fxQuote)) {
            problems.add("FX_QUO_62");
        }
        if (rule63RatePercent(fxQuote)) {
            problems.add("FX_QUO_63");
        }
        if (rule64Priority(fxQuote)) {
            problems.add("FX_QUO_64");
        }
        if (rule65LimitAmount(fxQuote)) {
            problems.add("FX_QUO_65");
        }
        if (rule66Attempts(fxQuote)) {
            problems.add("FX_QUO_66");
        }
        if (rule67Amount(fxQuote)) {
            problems.add("FX_QUO_67");
        }
        if (rule68FeeAmount(fxQuote)) {
            problems.add("FX_QUO_68");
        }
        if (rule69Score(fxQuote)) {
            problems.add("FX_QUO_69");
        }
        if (rule70Term(fxQuote)) {
            problems.add("FX_QUO_70");
        }
        if (rule71RatePercent(fxQuote)) {
            problems.add("FX_QUO_71");
        }
        if (rule72Priority(fxQuote)) {
            problems.add("FX_QUO_72");
        }
        if (rule73LimitAmount(fxQuote)) {
            problems.add("FX_QUO_73");
        }
        if (rule74Attempts(fxQuote)) {
            problems.add("FX_QUO_74");
        }
        if (rule75Amount(fxQuote)) {
            problems.add("FX_QUO_75");
        }
        if (rule76FeeAmount(fxQuote)) {
            problems.add("FX_QUO_76");
        }
        if (rule77Score(fxQuote)) {
            problems.add("FX_QUO_77");
        }
        if (rule78Term(fxQuote)) {
            problems.add("FX_QUO_78");
        }
        if (rule79RatePercent(fxQuote)) {
            problems.add("FX_QUO_79");
        }
        if (rule80Priority(fxQuote)) {
            problems.add("FX_QUO_80");
        }
        if (rule81LimitAmount(fxQuote)) {
            problems.add("FX_QUO_81");
        }
        if (rule82Attempts(fxQuote)) {
            problems.add("FX_QUO_82");
        }
        if (rule83Amount(fxQuote)) {
            problems.add("FX_QUO_83");
        }
        if (rule84FeeAmount(fxQuote)) {
            problems.add("FX_QUO_84");
        }
        if (rule85Score(fxQuote)) {
            problems.add("FX_QUO_85");
        }
        if (rule86Term(fxQuote)) {
            problems.add("FX_QUO_86");
        }
        if (rule87RatePercent(fxQuote)) {
            problems.add("FX_QUO_87");
        }
        if (rule88Priority(fxQuote)) {
            problems.add("FX_QUO_88");
        }
        if (rule89LimitAmount(fxQuote)) {
            problems.add("FX_QUO_89");
        }
        if (rule90Attempts(fxQuote)) {
            problems.add("FX_QUO_90");
        }
        if (rule91Amount(fxQuote)) {
            problems.add("FX_QUO_91");
        }
        if (rule92FeeAmount(fxQuote)) {
            problems.add("FX_QUO_92");
        }
        if (rule93Score(fxQuote)) {
            problems.add("FX_QUO_93");
        }
        if (rule94Term(fxQuote)) {
            problems.add("FX_QUO_94");
        }
        if (rule95RatePercent(fxQuote)) {
            problems.add("FX_QUO_95");
        }
        if (rule96Priority(fxQuote)) {
            problems.add("FX_QUO_96");
        }
        if (rule97LimitAmount(fxQuote)) {
            problems.add("FX_QUO_97");
        }
        return problems;
    }

    /** FX_QUO_01: limitAmount < 500. */
    boolean rule1LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_QUO_02: attempts >= 20. */
    boolean rule2Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 20;
    }

    /** FX_QUO_03: amount < 5000. */
    boolean rule3Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** FX_QUO_04: feeAmount > 2500. */
    boolean rule4FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** FX_QUO_05: score >= 32. */
    boolean rule5Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 32;
    }

    /** FX_QUO_06: term < 20. */
    boolean rule6Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 20;
    }

    /** FX_QUO_07: ratePercent < 24.14. */
    boolean rule7RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("24.14")) < 0;
    }

    /** FX_QUO_08: priority >= 29. */
    boolean rule8Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 29;
    }

    /** FX_QUO_09: limitAmount > 10000. */
    boolean rule9LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_QUO_10: attempts > 15. */
    boolean rule10Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 15;
    }

    /** FX_QUO_11: amount >= 2500. */
    boolean rule11Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_QUO_12: feeAmount < 250. */
    boolean rule12FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** FX_QUO_13: score >= 27. */
    boolean rule13Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 27;
    }

    /** FX_QUO_14: term < 15. */
    boolean rule14Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 15;
    }

    /** FX_QUO_15: ratePercent > 26.42. */
    boolean rule15RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("26.42")) > 0;
    }

    /** FX_QUO_16: priority < 17. */
    boolean rule16Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 17;
    }

    /** FX_QUO_17: limitAmount < 5000. */
    boolean rule17LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** FX_QUO_18: attempts > 38. */
    boolean rule18Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 38;
    }

    /** FX_QUO_19: amount >= 1000. */
    boolean rule19Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** FX_QUO_20: feeAmount < 10000. */
    boolean rule20FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_QUO_21: score >= 2. */
    boolean rule21Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 2;
    }

    /** FX_QUO_22: term > 30. */
    boolean rule22Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 30;
    }

    /** FX_QUO_23: ratePercent < 12.54. */
    boolean rule23RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("12.54")) < 0;
    }

    /** FX_QUO_24: priority >= 17. */
    boolean rule24Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 17;
    }

    /** FX_QUO_25: limitAmount >= 2500. */
    boolean rule25LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_QUO_26: attempts < 38. */
    boolean rule26Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 38;
    }

    /** FX_QUO_27: amount > 500. */
    boolean rule27Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_QUO_28: feeAmount >= 25000. */
    boolean rule28FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** FX_QUO_29: score < 22. */
    boolean rule29Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 22;
    }

    /** FX_QUO_30: term > 35. */
    boolean rule30Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 35;
    }

    /** FX_QUO_31: ratePercent > 22.55. */
    boolean rule31RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("22.55")) > 0;
    }

    /** FX_QUO_32: priority > 40. */
    boolean rule32Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 40;
    }

    /** FX_QUO_33: limitAmount >= 25000. */
    boolean rule33LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** FX_QUO_34: attempts > 37. */
    boolean rule34Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 37;
    }

    /** FX_QUO_35: amount > 2500. */
    boolean rule35Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** FX_QUO_36: feeAmount >= 2500. */
    boolean rule36FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_QUO_37: score < 18. */
    boolean rule37Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 18;
    }

    /** FX_QUO_38: term < 5. */
    boolean rule38Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 5;
    }

    /** FX_QUO_39: ratePercent < 21.73. */
    boolean rule39RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("21.73")) < 0;
    }

    /** FX_QUO_40: priority > 30. */
    boolean rule40Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 30;
    }

    /** FX_QUO_41: limitAmount < 250. */
    boolean rule41LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** FX_QUO_42: attempts < 35. */
    boolean rule42Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 35;
    }

    /** FX_QUO_43: amount > 5000. */
    boolean rule43Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** FX_QUO_44: feeAmount > 1000. */
    boolean rule44FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_QUO_45: score < 8. */
    boolean rule45Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 8;
    }

    /** FX_QUO_46: term >= 16. */
    boolean rule46Term(FxQuote fxQuote) {
        return fxQuote.getTerm() >= 16;
    }

    /** FX_QUO_47: ratePercent >= 25.85. */
    boolean rule47RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("25.85")) >= 0;
    }

    /** FX_QUO_48: priority < 2. */
    boolean rule48Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 2;
    }

    /** FX_QUO_49: limitAmount >= 500. */
    boolean rule49LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** FX_QUO_50: attempts > 29. */
    boolean rule50Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 29;
    }

    /** FX_QUO_51: amount < 10000. */
    boolean rule51Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_QUO_52: feeAmount < 2500. */
    boolean rule52FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** FX_QUO_53: score < 28. */
    boolean rule53Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 28;
    }

    /** FX_QUO_54: term > 38. */
    boolean rule54Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 38;
    }

    /** FX_QUO_55: ratePercent > 11.37. */
    boolean rule55RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("11.37")) > 0;
    }

    /** FX_QUO_56: priority >= 10. */
    boolean rule56Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 10;
    }

    /** FX_QUO_57: limitAmount > 500. */
    boolean rule57LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_QUO_58: attempts > 24. */
    boolean rule58Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 24;
    }

    /** FX_QUO_59: amount >= 1000. */
    boolean rule59Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** FX_QUO_60: feeAmount >= 1000. */
    boolean rule60FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** FX_QUO_61: score >= 10. */
    boolean rule61Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 10;
    }

    /** FX_QUO_62: term > 11. */
    boolean rule62Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 11;
    }

    /** FX_QUO_63: ratePercent > 22.55. */
    boolean rule63RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("22.55")) > 0;
    }

    /** FX_QUO_64: priority >= 36. */
    boolean rule64Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 36;
    }

    /** FX_QUO_65: limitAmount < 5000. */
    boolean rule65LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** FX_QUO_66: attempts >= 2. */
    boolean rule66Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 2;
    }

    /** FX_QUO_67: amount < 250. */
    boolean rule67Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** FX_QUO_68: feeAmount > 1000. */
    boolean rule68FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_QUO_69: score > 14. */
    boolean rule69Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 14;
    }

    /** FX_QUO_70: term >= 11. */
    boolean rule70Term(FxQuote fxQuote) {
        return fxQuote.getTerm() >= 11;
    }

    /** FX_QUO_71: ratePercent > 21.25. */
    boolean rule71RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("21.25")) > 0;
    }

    /** FX_QUO_72: priority >= 39. */
    boolean rule72Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 39;
    }

    /** FX_QUO_73: limitAmount > 5000. */
    boolean rule73LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** FX_QUO_74: attempts > 35. */
    boolean rule74Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 35;
    }

    /** FX_QUO_75: amount >= 25000. */
    boolean rule75Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** FX_QUO_76: feeAmount > 10000. */
    boolean rule76FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_QUO_77: score > 6. */
    boolean rule77Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 6;
    }

    /** FX_QUO_78: term < 14. */
    boolean rule78Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 14;
    }

    /** FX_QUO_79: ratePercent < 6.56. */
    boolean rule79RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("6.56")) < 0;
    }

    /** FX_QUO_80: priority >= 40. */
    boolean rule80Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 40;
    }

    /** FX_QUO_81: limitAmount > 500. */
    boolean rule81LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_QUO_82: attempts > 19. */
    boolean rule82Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 19;
    }

    /** FX_QUO_83: amount < 2500. */
    boolean rule83Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** FX_QUO_84: feeAmount < 2500. */
    boolean rule84FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** FX_QUO_85: score >= 29. */
    boolean rule85Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 29;
    }

    /** FX_QUO_86: term < 17. */
    boolean rule86Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 17;
    }

    /** FX_QUO_87: ratePercent > 8.28. */
    boolean rule87RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("8.28")) > 0;
    }

    /** FX_QUO_88: priority >= 37. */
    boolean rule88Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 37;
    }

    /** FX_QUO_89: limitAmount < 5000. */
    boolean rule89LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** FX_QUO_90: attempts > 18. */
    boolean rule90Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 18;
    }

    /** FX_QUO_91: amount < 10000. */
    boolean rule91Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_QUO_92: feeAmount < 500. */
    boolean rule92FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_QUO_93: score < 2. */
    boolean rule93Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 2;
    }

    /** FX_QUO_94: term < 26. */
    boolean rule94Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 26;
    }

    /** FX_QUO_95: ratePercent > 18.51. */
    boolean rule95RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("18.51")) > 0;
    }

    /** FX_QUO_96: priority > 10. */
    boolean rule96Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 10;
    }

    /** FX_QUO_97: limitAmount > 1000. */
    boolean rule97LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }
}

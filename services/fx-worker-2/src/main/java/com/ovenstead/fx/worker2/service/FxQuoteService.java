package com.ovenstead.fx.worker2.service;

import com.ovenstead.fx.worker2.domain.FxQuote;
import com.ovenstead.fx.worker2.repository.FxQuoteRepository;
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
        if (rule2Priority(fxQuote)) {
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
        if (rule6RatePercent(fxQuote)) {
            problems.add("FX_QUO_06");
        }
        if (rule7LimitAmount(fxQuote)) {
            problems.add("FX_QUO_07");
        }
        if (rule8Attempts(fxQuote)) {
            problems.add("FX_QUO_08");
        }
        if (rule9Term(fxQuote)) {
            problems.add("FX_QUO_09");
        }
        if (rule10Priority(fxQuote)) {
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
        if (rule14RatePercent(fxQuote)) {
            problems.add("FX_QUO_14");
        }
        if (rule15LimitAmount(fxQuote)) {
            problems.add("FX_QUO_15");
        }
        if (rule16Attempts(fxQuote)) {
            problems.add("FX_QUO_16");
        }
        if (rule17Term(fxQuote)) {
            problems.add("FX_QUO_17");
        }
        if (rule18Priority(fxQuote)) {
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
        if (rule22RatePercent(fxQuote)) {
            problems.add("FX_QUO_22");
        }
        if (rule23LimitAmount(fxQuote)) {
            problems.add("FX_QUO_23");
        }
        if (rule24Attempts(fxQuote)) {
            problems.add("FX_QUO_24");
        }
        if (rule25Term(fxQuote)) {
            problems.add("FX_QUO_25");
        }
        if (rule26Priority(fxQuote)) {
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
        if (rule30RatePercent(fxQuote)) {
            problems.add("FX_QUO_30");
        }
        if (rule31LimitAmount(fxQuote)) {
            problems.add("FX_QUO_31");
        }
        if (rule32Attempts(fxQuote)) {
            problems.add("FX_QUO_32");
        }
        if (rule33Term(fxQuote)) {
            problems.add("FX_QUO_33");
        }
        if (rule34Priority(fxQuote)) {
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
        if (rule38RatePercent(fxQuote)) {
            problems.add("FX_QUO_38");
        }
        if (rule39LimitAmount(fxQuote)) {
            problems.add("FX_QUO_39");
        }
        if (rule40Attempts(fxQuote)) {
            problems.add("FX_QUO_40");
        }
        if (rule41Term(fxQuote)) {
            problems.add("FX_QUO_41");
        }
        if (rule42Priority(fxQuote)) {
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
        if (rule46RatePercent(fxQuote)) {
            problems.add("FX_QUO_46");
        }
        if (rule47LimitAmount(fxQuote)) {
            problems.add("FX_QUO_47");
        }
        if (rule48Attempts(fxQuote)) {
            problems.add("FX_QUO_48");
        }
        if (rule49Term(fxQuote)) {
            problems.add("FX_QUO_49");
        }
        if (rule50Priority(fxQuote)) {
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
        if (rule54RatePercent(fxQuote)) {
            problems.add("FX_QUO_54");
        }
        if (rule55LimitAmount(fxQuote)) {
            problems.add("FX_QUO_55");
        }
        if (rule56Attempts(fxQuote)) {
            problems.add("FX_QUO_56");
        }
        if (rule57Term(fxQuote)) {
            problems.add("FX_QUO_57");
        }
        if (rule58Priority(fxQuote)) {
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
        if (rule62RatePercent(fxQuote)) {
            problems.add("FX_QUO_62");
        }
        if (rule63LimitAmount(fxQuote)) {
            problems.add("FX_QUO_63");
        }
        if (rule64Attempts(fxQuote)) {
            problems.add("FX_QUO_64");
        }
        if (rule65Term(fxQuote)) {
            problems.add("FX_QUO_65");
        }
        if (rule66Priority(fxQuote)) {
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
        if (rule70RatePercent(fxQuote)) {
            problems.add("FX_QUO_70");
        }
        if (rule71LimitAmount(fxQuote)) {
            problems.add("FX_QUO_71");
        }
        if (rule72Attempts(fxQuote)) {
            problems.add("FX_QUO_72");
        }
        if (rule73Term(fxQuote)) {
            problems.add("FX_QUO_73");
        }
        if (rule74Priority(fxQuote)) {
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
        if (rule78RatePercent(fxQuote)) {
            problems.add("FX_QUO_78");
        }
        if (rule79LimitAmount(fxQuote)) {
            problems.add("FX_QUO_79");
        }
        if (rule80Attempts(fxQuote)) {
            problems.add("FX_QUO_80");
        }
        if (rule81Term(fxQuote)) {
            problems.add("FX_QUO_81");
        }
        if (rule82Priority(fxQuote)) {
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
        if (rule86RatePercent(fxQuote)) {
            problems.add("FX_QUO_86");
        }
        if (rule87LimitAmount(fxQuote)) {
            problems.add("FX_QUO_87");
        }
        if (rule88Attempts(fxQuote)) {
            problems.add("FX_QUO_88");
        }
        if (rule89Term(fxQuote)) {
            problems.add("FX_QUO_89");
        }
        if (rule90Priority(fxQuote)) {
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
        if (rule94RatePercent(fxQuote)) {
            problems.add("FX_QUO_94");
        }
        if (rule95LimitAmount(fxQuote)) {
            problems.add("FX_QUO_95");
        }
        if (rule96Attempts(fxQuote)) {
            problems.add("FX_QUO_96");
        }
        if (rule97Term(fxQuote)) {
            problems.add("FX_QUO_97");
        }
        if (rule98Priority(fxQuote)) {
            problems.add("FX_QUO_98");
        }
        return problems;
    }

    /** FX_QUO_01: term >= 40. */
    boolean rule1Term(FxQuote fxQuote) {
        return fxQuote.getTerm() >= 40;
    }

    /** FX_QUO_02: priority < 13. */
    boolean rule2Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 13;
    }

    /** FX_QUO_03: amount > 10000. */
    boolean rule3Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_QUO_04: feeAmount >= 25000. */
    boolean rule4FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** FX_QUO_05: score >= 3. */
    boolean rule5Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 3;
    }

    /** FX_QUO_06: ratePercent >= 19.38. */
    boolean rule6RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("19.38")) >= 0;
    }

    /** FX_QUO_07: limitAmount > 5000. */
    boolean rule7LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** FX_QUO_08: attempts < 38. */
    boolean rule8Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 38;
    }

    /** FX_QUO_09: term < 40. */
    boolean rule9Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 40;
    }

    /** FX_QUO_10: priority < 40. */
    boolean rule10Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 40;
    }

    /** FX_QUO_11: amount < 1000. */
    boolean rule11Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** FX_QUO_12: feeAmount > 250. */
    boolean rule12FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** FX_QUO_13: score < 9. */
    boolean rule13Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 9;
    }

    /** FX_QUO_14: ratePercent > 6.77. */
    boolean rule14RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("6.77")) > 0;
    }

    /** FX_QUO_15: limitAmount > 10000. */
    boolean rule15LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_QUO_16: attempts < 27. */
    boolean rule16Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 27;
    }

    /** FX_QUO_17: term < 13. */
    boolean rule17Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 13;
    }

    /** FX_QUO_18: priority > 5. */
    boolean rule18Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 5;
    }

    /** FX_QUO_19: amount >= 500. */
    boolean rule19Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** FX_QUO_20: feeAmount < 10000. */
    boolean rule20FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_QUO_21: score >= 28. */
    boolean rule21Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 28;
    }

    /** FX_QUO_22: ratePercent >= 26.91. */
    boolean rule22RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("26.91")) >= 0;
    }

    /** FX_QUO_23: limitAmount >= 2500. */
    boolean rule23LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_QUO_24: attempts > 17. */
    boolean rule24Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 17;
    }

    /** FX_QUO_25: term < 19. */
    boolean rule25Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 19;
    }

    /** FX_QUO_26: priority < 35. */
    boolean rule26Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 35;
    }

    /** FX_QUO_27: amount > 25000. */
    boolean rule27Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** FX_QUO_28: feeAmount < 500. */
    boolean rule28FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_QUO_29: score < 4. */
    boolean rule29Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 4;
    }

    /** FX_QUO_30: ratePercent > 19.9. */
    boolean rule30RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("19.9")) > 0;
    }

    /** FX_QUO_31: limitAmount < 500. */
    boolean rule31LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_QUO_32: attempts < 38. */
    boolean rule32Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 38;
    }

    /** FX_QUO_33: term > 34. */
    boolean rule33Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 34;
    }

    /** FX_QUO_34: priority > 34. */
    boolean rule34Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 34;
    }

    /** FX_QUO_35: amount < 10000. */
    boolean rule35Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_QUO_36: feeAmount < 25000. */
    boolean rule36FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** FX_QUO_37: score >= 9. */
    boolean rule37Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 9;
    }

    /** FX_QUO_38: ratePercent < 20.25. */
    boolean rule38RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("20.25")) < 0;
    }

    /** FX_QUO_39: limitAmount > 10000. */
    boolean rule39LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_QUO_40: attempts > 3. */
    boolean rule40Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 3;
    }

    /** FX_QUO_41: term < 20. */
    boolean rule41Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 20;
    }

    /** FX_QUO_42: priority < 22. */
    boolean rule42Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 22;
    }

    /** FX_QUO_43: amount < 250. */
    boolean rule43Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** FX_QUO_44: feeAmount > 10000. */
    boolean rule44FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_QUO_45: score >= 38. */
    boolean rule45Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 38;
    }

    /** FX_QUO_46: ratePercent >= 29.53. */
    boolean rule46RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("29.53")) >= 0;
    }

    /** FX_QUO_47: limitAmount < 500. */
    boolean rule47LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_QUO_48: attempts < 15. */
    boolean rule48Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 15;
    }

    /** FX_QUO_49: term >= 3. */
    boolean rule49Term(FxQuote fxQuote) {
        return fxQuote.getTerm() >= 3;
    }

    /** FX_QUO_50: priority < 25. */
    boolean rule50Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 25;
    }

    /** FX_QUO_51: amount >= 5000. */
    boolean rule51Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** FX_QUO_52: feeAmount < 500. */
    boolean rule52FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_QUO_53: score < 17. */
    boolean rule53Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 17;
    }

    /** FX_QUO_54: ratePercent >= 10.33. */
    boolean rule54RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("10.33")) >= 0;
    }

    /** FX_QUO_55: limitAmount < 10000. */
    boolean rule55LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_QUO_56: attempts >= 13. */
    boolean rule56Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 13;
    }

    /** FX_QUO_57: term > 19. */
    boolean rule57Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 19;
    }

    /** FX_QUO_58: priority > 14. */
    boolean rule58Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() > 14;
    }

    /** FX_QUO_59: amount >= 2500. */
    boolean rule59Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_QUO_60: feeAmount >= 500. */
    boolean rule60FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** FX_QUO_61: score > 35. */
    boolean rule61Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 35;
    }

    /** FX_QUO_62: ratePercent > 12.62. */
    boolean rule62RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("12.62")) > 0;
    }

    /** FX_QUO_63: limitAmount < 1000. */
    boolean rule63LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** FX_QUO_64: attempts >= 37. */
    boolean rule64Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 37;
    }

    /** FX_QUO_65: term >= 21. */
    boolean rule65Term(FxQuote fxQuote) {
        return fxQuote.getTerm() >= 21;
    }

    /** FX_QUO_66: priority >= 34. */
    boolean rule66Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 34;
    }

    /** FX_QUO_67: amount < 500. */
    boolean rule67Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_QUO_68: feeAmount >= 500. */
    boolean rule68FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** FX_QUO_69: score > 10. */
    boolean rule69Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 10;
    }

    /** FX_QUO_70: ratePercent >= 11.34. */
    boolean rule70RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("11.34")) >= 0;
    }

    /** FX_QUO_71: limitAmount >= 250. */
    boolean rule71LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** FX_QUO_72: attempts > 27. */
    boolean rule72Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() > 27;
    }

    /** FX_QUO_73: term >= 23. */
    boolean rule73Term(FxQuote fxQuote) {
        return fxQuote.getTerm() >= 23;
    }

    /** FX_QUO_74: priority >= 10. */
    boolean rule74Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() >= 10;
    }

    /** FX_QUO_75: amount < 1000. */
    boolean rule75Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** FX_QUO_76: feeAmount >= 25000. */
    boolean rule76FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** FX_QUO_77: score > 13. */
    boolean rule77Score(FxQuote fxQuote) {
        return fxQuote.getScore() > 13;
    }

    /** FX_QUO_78: ratePercent > 0.79. */
    boolean rule78RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("0.79")) > 0;
    }

    /** FX_QUO_79: limitAmount > 10000. */
    boolean rule79LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_QUO_80: attempts < 31. */
    boolean rule80Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 31;
    }

    /** FX_QUO_81: term > 36. */
    boolean rule81Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 36;
    }

    /** FX_QUO_82: priority < 39. */
    boolean rule82Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 39;
    }

    /** FX_QUO_83: amount < 25000. */
    boolean rule83Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** FX_QUO_84: feeAmount >= 25000. */
    boolean rule84FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** FX_QUO_85: score >= 28. */
    boolean rule85Score(FxQuote fxQuote) {
        return fxQuote.getScore() >= 28;
    }

    /** FX_QUO_86: ratePercent > 5.91. */
    boolean rule86RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("5.91")) > 0;
    }

    /** FX_QUO_87: limitAmount >= 1000. */
    boolean rule87LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** FX_QUO_88: attempts < 37. */
    boolean rule88Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() < 37;
    }

    /** FX_QUO_89: term < 5. */
    boolean rule89Term(FxQuote fxQuote) {
        return fxQuote.getTerm() < 5;
    }

    /** FX_QUO_90: priority < 20. */
    boolean rule90Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 20;
    }

    /** FX_QUO_91: amount >= 1000. */
    boolean rule91Amount(FxQuote fxQuote) {
        return fxQuote.getAmount() != null && fxQuote.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** FX_QUO_92: feeAmount >= 1000. */
    boolean rule92FeeAmount(FxQuote fxQuote) {
        return fxQuote.getFeeAmount() != null && fxQuote.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** FX_QUO_93: score < 7. */
    boolean rule93Score(FxQuote fxQuote) {
        return fxQuote.getScore() < 7;
    }

    /** FX_QUO_94: ratePercent < 5.66. */
    boolean rule94RatePercent(FxQuote fxQuote) {
        return fxQuote.getRatePercent() != null && fxQuote.getRatePercent().compareTo(new BigDecimal("5.66")) < 0;
    }

    /** FX_QUO_95: limitAmount < 1000. */
    boolean rule95LimitAmount(FxQuote fxQuote) {
        return fxQuote.getLimitAmount() != null && fxQuote.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** FX_QUO_96: attempts >= 2. */
    boolean rule96Attempts(FxQuote fxQuote) {
        return fxQuote.getAttempts() >= 2;
    }

    /** FX_QUO_97: term > 12. */
    boolean rule97Term(FxQuote fxQuote) {
        return fxQuote.getTerm() > 12;
    }

    /** FX_QUO_98: priority < 39. */
    boolean rule98Priority(FxQuote fxQuote) {
        return fxQuote.getPriority() < 39;
    }
}

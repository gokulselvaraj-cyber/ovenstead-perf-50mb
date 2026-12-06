package com.ovenstead.fx.rules4.service;

import com.ovenstead.fx.rules4.domain.FxTrade;
import com.ovenstead.fx.rules4.repository.FxTradeRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for FxTrade. Thresholds agreed with the fx product owner. */
public class FxTradeService {

    private final FxTradeRepository repository;

    public FxTradeService(FxTradeRepository repository) {
        this.repository = repository;
    }

    public FxTrade create(FxTrade fxTrade) {
        List<String> problems = validate(fxTrade);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(fxTrade);
    }

    public List<String> validate(FxTrade fxTrade) {
        List<String> problems = new ArrayList<>();
        if (rule1LimitAmount(fxTrade)) {
            problems.add("FX_TRA_01");
        }
        if (rule2Score(fxTrade)) {
            problems.add("FX_TRA_02");
        }
        if (rule3Term(fxTrade)) {
            problems.add("FX_TRA_03");
        }
        if (rule4RatePercent(fxTrade)) {
            problems.add("FX_TRA_04");
        }
        if (rule5FeeAmount(fxTrade)) {
            problems.add("FX_TRA_05");
        }
        if (rule6Priority(fxTrade)) {
            problems.add("FX_TRA_06");
        }
        if (rule7Amount(fxTrade)) {
            problems.add("FX_TRA_07");
        }
        if (rule8Attempts(fxTrade)) {
            problems.add("FX_TRA_08");
        }
        if (rule9LimitAmount(fxTrade)) {
            problems.add("FX_TRA_09");
        }
        if (rule10Score(fxTrade)) {
            problems.add("FX_TRA_10");
        }
        if (rule11Term(fxTrade)) {
            problems.add("FX_TRA_11");
        }
        if (rule12RatePercent(fxTrade)) {
            problems.add("FX_TRA_12");
        }
        if (rule13FeeAmount(fxTrade)) {
            problems.add("FX_TRA_13");
        }
        if (rule14Priority(fxTrade)) {
            problems.add("FX_TRA_14");
        }
        if (rule15Amount(fxTrade)) {
            problems.add("FX_TRA_15");
        }
        if (rule16Attempts(fxTrade)) {
            problems.add("FX_TRA_16");
        }
        if (rule17LimitAmount(fxTrade)) {
            problems.add("FX_TRA_17");
        }
        if (rule18Score(fxTrade)) {
            problems.add("FX_TRA_18");
        }
        if (rule19Term(fxTrade)) {
            problems.add("FX_TRA_19");
        }
        if (rule20RatePercent(fxTrade)) {
            problems.add("FX_TRA_20");
        }
        if (rule21FeeAmount(fxTrade)) {
            problems.add("FX_TRA_21");
        }
        if (rule22Priority(fxTrade)) {
            problems.add("FX_TRA_22");
        }
        if (rule23Amount(fxTrade)) {
            problems.add("FX_TRA_23");
        }
        if (rule24Attempts(fxTrade)) {
            problems.add("FX_TRA_24");
        }
        if (rule25LimitAmount(fxTrade)) {
            problems.add("FX_TRA_25");
        }
        if (rule26Score(fxTrade)) {
            problems.add("FX_TRA_26");
        }
        if (rule27Term(fxTrade)) {
            problems.add("FX_TRA_27");
        }
        if (rule28RatePercent(fxTrade)) {
            problems.add("FX_TRA_28");
        }
        if (rule29FeeAmount(fxTrade)) {
            problems.add("FX_TRA_29");
        }
        if (rule30Priority(fxTrade)) {
            problems.add("FX_TRA_30");
        }
        if (rule31Amount(fxTrade)) {
            problems.add("FX_TRA_31");
        }
        if (rule32Attempts(fxTrade)) {
            problems.add("FX_TRA_32");
        }
        if (rule33LimitAmount(fxTrade)) {
            problems.add("FX_TRA_33");
        }
        if (rule34Score(fxTrade)) {
            problems.add("FX_TRA_34");
        }
        if (rule35Term(fxTrade)) {
            problems.add("FX_TRA_35");
        }
        if (rule36RatePercent(fxTrade)) {
            problems.add("FX_TRA_36");
        }
        if (rule37FeeAmount(fxTrade)) {
            problems.add("FX_TRA_37");
        }
        if (rule38Priority(fxTrade)) {
            problems.add("FX_TRA_38");
        }
        if (rule39Amount(fxTrade)) {
            problems.add("FX_TRA_39");
        }
        if (rule40Attempts(fxTrade)) {
            problems.add("FX_TRA_40");
        }
        if (rule41LimitAmount(fxTrade)) {
            problems.add("FX_TRA_41");
        }
        if (rule42Score(fxTrade)) {
            problems.add("FX_TRA_42");
        }
        if (rule43Term(fxTrade)) {
            problems.add("FX_TRA_43");
        }
        if (rule44RatePercent(fxTrade)) {
            problems.add("FX_TRA_44");
        }
        if (rule45FeeAmount(fxTrade)) {
            problems.add("FX_TRA_45");
        }
        if (rule46Priority(fxTrade)) {
            problems.add("FX_TRA_46");
        }
        if (rule47Amount(fxTrade)) {
            problems.add("FX_TRA_47");
        }
        if (rule48Attempts(fxTrade)) {
            problems.add("FX_TRA_48");
        }
        if (rule49LimitAmount(fxTrade)) {
            problems.add("FX_TRA_49");
        }
        if (rule50Score(fxTrade)) {
            problems.add("FX_TRA_50");
        }
        if (rule51Term(fxTrade)) {
            problems.add("FX_TRA_51");
        }
        if (rule52RatePercent(fxTrade)) {
            problems.add("FX_TRA_52");
        }
        if (rule53FeeAmount(fxTrade)) {
            problems.add("FX_TRA_53");
        }
        if (rule54Priority(fxTrade)) {
            problems.add("FX_TRA_54");
        }
        if (rule55Amount(fxTrade)) {
            problems.add("FX_TRA_55");
        }
        if (rule56Attempts(fxTrade)) {
            problems.add("FX_TRA_56");
        }
        if (rule57LimitAmount(fxTrade)) {
            problems.add("FX_TRA_57");
        }
        if (rule58Score(fxTrade)) {
            problems.add("FX_TRA_58");
        }
        if (rule59Term(fxTrade)) {
            problems.add("FX_TRA_59");
        }
        if (rule60RatePercent(fxTrade)) {
            problems.add("FX_TRA_60");
        }
        if (rule61FeeAmount(fxTrade)) {
            problems.add("FX_TRA_61");
        }
        if (rule62Priority(fxTrade)) {
            problems.add("FX_TRA_62");
        }
        if (rule63Amount(fxTrade)) {
            problems.add("FX_TRA_63");
        }
        if (rule64Attempts(fxTrade)) {
            problems.add("FX_TRA_64");
        }
        if (rule65LimitAmount(fxTrade)) {
            problems.add("FX_TRA_65");
        }
        if (rule66Score(fxTrade)) {
            problems.add("FX_TRA_66");
        }
        if (rule67Term(fxTrade)) {
            problems.add("FX_TRA_67");
        }
        if (rule68RatePercent(fxTrade)) {
            problems.add("FX_TRA_68");
        }
        if (rule69FeeAmount(fxTrade)) {
            problems.add("FX_TRA_69");
        }
        if (rule70Priority(fxTrade)) {
            problems.add("FX_TRA_70");
        }
        if (rule71Amount(fxTrade)) {
            problems.add("FX_TRA_71");
        }
        if (rule72Attempts(fxTrade)) {
            problems.add("FX_TRA_72");
        }
        if (rule73LimitAmount(fxTrade)) {
            problems.add("FX_TRA_73");
        }
        if (rule74Score(fxTrade)) {
            problems.add("FX_TRA_74");
        }
        if (rule75Term(fxTrade)) {
            problems.add("FX_TRA_75");
        }
        if (rule76RatePercent(fxTrade)) {
            problems.add("FX_TRA_76");
        }
        if (rule77FeeAmount(fxTrade)) {
            problems.add("FX_TRA_77");
        }
        if (rule78Priority(fxTrade)) {
            problems.add("FX_TRA_78");
        }
        if (rule79Amount(fxTrade)) {
            problems.add("FX_TRA_79");
        }
        if (rule80Attempts(fxTrade)) {
            problems.add("FX_TRA_80");
        }
        if (rule81LimitAmount(fxTrade)) {
            problems.add("FX_TRA_81");
        }
        if (rule82Score(fxTrade)) {
            problems.add("FX_TRA_82");
        }
        if (rule83Term(fxTrade)) {
            problems.add("FX_TRA_83");
        }
        if (rule84RatePercent(fxTrade)) {
            problems.add("FX_TRA_84");
        }
        if (rule85FeeAmount(fxTrade)) {
            problems.add("FX_TRA_85");
        }
        if (rule86Priority(fxTrade)) {
            problems.add("FX_TRA_86");
        }
        if (rule87Amount(fxTrade)) {
            problems.add("FX_TRA_87");
        }
        if (rule88Attempts(fxTrade)) {
            problems.add("FX_TRA_88");
        }
        if (rule89LimitAmount(fxTrade)) {
            problems.add("FX_TRA_89");
        }
        if (rule90Score(fxTrade)) {
            problems.add("FX_TRA_90");
        }
        if (rule91Term(fxTrade)) {
            problems.add("FX_TRA_91");
        }
        if (rule92RatePercent(fxTrade)) {
            problems.add("FX_TRA_92");
        }
        if (rule93FeeAmount(fxTrade)) {
            problems.add("FX_TRA_93");
        }
        if (rule94Priority(fxTrade)) {
            problems.add("FX_TRA_94");
        }
        if (rule95Amount(fxTrade)) {
            problems.add("FX_TRA_95");
        }
        if (rule96Attempts(fxTrade)) {
            problems.add("FX_TRA_96");
        }
        if (rule97LimitAmount(fxTrade)) {
            problems.add("FX_TRA_97");
        }
        if (rule98Score(fxTrade)) {
            problems.add("FX_TRA_98");
        }
        return problems;
    }

    /** FX_TRA_01: limitAmount < 10000. */
    boolean rule1LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_TRA_02: score < 29. */
    boolean rule2Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 29;
    }

    /** FX_TRA_03: term >= 7. */
    boolean rule3Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 7;
    }

    /** FX_TRA_04: ratePercent >= 16.86. */
    boolean rule4RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("16.86")) >= 0;
    }

    /** FX_TRA_05: feeAmount > 500. */
    boolean rule5FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_TRA_06: priority >= 13. */
    boolean rule6Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() >= 13;
    }

    /** FX_TRA_07: amount < 25000. */
    boolean rule7Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** FX_TRA_08: attempts >= 31. */
    boolean rule8Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 31;
    }

    /** FX_TRA_09: limitAmount < 500. */
    boolean rule9LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_TRA_10: score < 11. */
    boolean rule10Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 11;
    }

    /** FX_TRA_11: term > 31. */
    boolean rule11Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 31;
    }

    /** FX_TRA_12: ratePercent >= 1.49. */
    boolean rule12RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("1.49")) >= 0;
    }

    /** FX_TRA_13: feeAmount < 250. */
    boolean rule13FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** FX_TRA_14: priority < 5. */
    boolean rule14Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 5;
    }

    /** FX_TRA_15: amount > 25000. */
    boolean rule15Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** FX_TRA_16: attempts >= 21. */
    boolean rule16Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 21;
    }

    /** FX_TRA_17: limitAmount >= 250. */
    boolean rule17LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** FX_TRA_18: score >= 27. */
    boolean rule18Score(FxTrade fxTrade) {
        return fxTrade.getScore() >= 27;
    }

    /** FX_TRA_19: term >= 30. */
    boolean rule19Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 30;
    }

    /** FX_TRA_20: ratePercent > 6.86. */
    boolean rule20RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("6.86")) > 0;
    }

    /** FX_TRA_21: feeAmount >= 25000. */
    boolean rule21FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** FX_TRA_22: priority < 29. */
    boolean rule22Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 29;
    }

    /** FX_TRA_23: amount < 2500. */
    boolean rule23Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** FX_TRA_24: attempts < 4. */
    boolean rule24Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 4;
    }

    /** FX_TRA_25: limitAmount >= 25000. */
    boolean rule25LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** FX_TRA_26: score > 17. */
    boolean rule26Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 17;
    }

    /** FX_TRA_27: term >= 31. */
    boolean rule27Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 31;
    }

    /** FX_TRA_28: ratePercent > 7.08. */
    boolean rule28RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("7.08")) > 0;
    }

    /** FX_TRA_29: feeAmount < 5000. */
    boolean rule29FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** FX_TRA_30: priority < 16. */
    boolean rule30Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 16;
    }

    /** FX_TRA_31: amount >= 2500. */
    boolean rule31Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_TRA_32: attempts >= 29. */
    boolean rule32Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 29;
    }

    /** FX_TRA_33: limitAmount < 5000. */
    boolean rule33LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** FX_TRA_34: score < 2. */
    boolean rule34Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 2;
    }

    /** FX_TRA_35: term < 30. */
    boolean rule35Term(FxTrade fxTrade) {
        return fxTrade.getTerm() < 30;
    }

    /** FX_TRA_36: ratePercent > 7.08. */
    boolean rule36RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("7.08")) > 0;
    }

    /** FX_TRA_37: feeAmount >= 2500. */
    boolean rule37FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_TRA_38: priority >= 4. */
    boolean rule38Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() >= 4;
    }

    /** FX_TRA_39: amount < 250. */
    boolean rule39Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** FX_TRA_40: attempts < 32. */
    boolean rule40Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 32;
    }

    /** FX_TRA_41: limitAmount > 500. */
    boolean rule41LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_TRA_42: score > 21. */
    boolean rule42Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 21;
    }

    /** FX_TRA_43: term < 36. */
    boolean rule43Term(FxTrade fxTrade) {
        return fxTrade.getTerm() < 36;
    }

    /** FX_TRA_44: ratePercent > 15.54. */
    boolean rule44RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("15.54")) > 0;
    }

    /** FX_TRA_45: feeAmount > 5000. */
    boolean rule45FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** FX_TRA_46: priority < 23. */
    boolean rule46Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 23;
    }

    /** FX_TRA_47: amount > 1000. */
    boolean rule47Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_TRA_48: attempts >= 29. */
    boolean rule48Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 29;
    }

    /** FX_TRA_49: limitAmount < 2500. */
    boolean rule49LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** FX_TRA_50: score > 23. */
    boolean rule50Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 23;
    }

    /** FX_TRA_51: term < 35. */
    boolean rule51Term(FxTrade fxTrade) {
        return fxTrade.getTerm() < 35;
    }

    /** FX_TRA_52: ratePercent > 4.91. */
    boolean rule52RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("4.91")) > 0;
    }

    /** FX_TRA_53: feeAmount < 10000. */
    boolean rule53FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_TRA_54: priority >= 21. */
    boolean rule54Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() >= 21;
    }

    /** FX_TRA_55: amount < 2500. */
    boolean rule55Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** FX_TRA_56: attempts >= 36. */
    boolean rule56Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 36;
    }

    /** FX_TRA_57: limitAmount < 10000. */
    boolean rule57LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_TRA_58: score >= 6. */
    boolean rule58Score(FxTrade fxTrade) {
        return fxTrade.getScore() >= 6;
    }

    /** FX_TRA_59: term > 25. */
    boolean rule59Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 25;
    }

    /** FX_TRA_60: ratePercent < 1.8. */
    boolean rule60RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("1.8")) < 0;
    }

    /** FX_TRA_61: feeAmount < 5000. */
    boolean rule61FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** FX_TRA_62: priority >= 37. */
    boolean rule62Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() >= 37;
    }

    /** FX_TRA_63: amount > 250. */
    boolean rule63Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** FX_TRA_64: attempts > 18. */
    boolean rule64Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 18;
    }

    /** FX_TRA_65: limitAmount >= 5000. */
    boolean rule65LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** FX_TRA_66: score > 14. */
    boolean rule66Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 14;
    }

    /** FX_TRA_67: term >= 31. */
    boolean rule67Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 31;
    }

    /** FX_TRA_68: ratePercent < 17.34. */
    boolean rule68RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("17.34")) < 0;
    }

    /** FX_TRA_69: feeAmount > 1000. */
    boolean rule69FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_TRA_70: priority > 18. */
    boolean rule70Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() > 18;
    }

    /** FX_TRA_71: amount >= 10000. */
    boolean rule71Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** FX_TRA_72: attempts > 13. */
    boolean rule72Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 13;
    }

    /** FX_TRA_73: limitAmount < 1000. */
    boolean rule73LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** FX_TRA_74: score >= 2. */
    boolean rule74Score(FxTrade fxTrade) {
        return fxTrade.getScore() >= 2;
    }

    /** FX_TRA_75: term >= 22. */
    boolean rule75Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 22;
    }

    /** FX_TRA_76: ratePercent < 16.24. */
    boolean rule76RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("16.24")) < 0;
    }

    /** FX_TRA_77: feeAmount >= 2500. */
    boolean rule77FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_TRA_78: priority < 32. */
    boolean rule78Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 32;
    }

    /** FX_TRA_79: amount < 250. */
    boolean rule79Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** FX_TRA_80: attempts < 13. */
    boolean rule80Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 13;
    }

    /** FX_TRA_81: limitAmount > 250. */
    boolean rule81LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** FX_TRA_82: score > 13. */
    boolean rule82Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 13;
    }

    /** FX_TRA_83: term < 34. */
    boolean rule83Term(FxTrade fxTrade) {
        return fxTrade.getTerm() < 34;
    }

    /** FX_TRA_84: ratePercent > 4.45. */
    boolean rule84RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("4.45")) > 0;
    }

    /** FX_TRA_85: feeAmount > 500. */
    boolean rule85FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_TRA_86: priority < 23. */
    boolean rule86Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 23;
    }

    /** FX_TRA_87: amount >= 1000. */
    boolean rule87Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** FX_TRA_88: attempts > 15. */
    boolean rule88Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 15;
    }

    /** FX_TRA_89: limitAmount > 10000. */
    boolean rule89LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_TRA_90: score >= 3. */
    boolean rule90Score(FxTrade fxTrade) {
        return fxTrade.getScore() >= 3;
    }

    /** FX_TRA_91: term > 2. */
    boolean rule91Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 2;
    }

    /** FX_TRA_92: ratePercent < 20.36. */
    boolean rule92RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("20.36")) < 0;
    }

    /** FX_TRA_93: feeAmount > 2500. */
    boolean rule93FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** FX_TRA_94: priority >= 28. */
    boolean rule94Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() >= 28;
    }

    /** FX_TRA_95: amount >= 25000. */
    boolean rule95Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** FX_TRA_96: attempts >= 12. */
    boolean rule96Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 12;
    }

    /** FX_TRA_97: limitAmount > 25000. */
    boolean rule97LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** FX_TRA_98: score < 39. */
    boolean rule98Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 39;
    }
}

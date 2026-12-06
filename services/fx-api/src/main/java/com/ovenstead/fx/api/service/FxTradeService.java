package com.ovenstead.fx.api.service;

import com.ovenstead.fx.api.domain.FxTrade;
import com.ovenstead.fx.api.repository.FxTradeRepository;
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
        if (rule2FeeAmount(fxTrade)) {
            problems.add("FX_TRA_02");
        }
        if (rule3Term(fxTrade)) {
            problems.add("FX_TRA_03");
        }
        if (rule4Priority(fxTrade)) {
            problems.add("FX_TRA_04");
        }
        if (rule5Attempts(fxTrade)) {
            problems.add("FX_TRA_05");
        }
        if (rule6Amount(fxTrade)) {
            problems.add("FX_TRA_06");
        }
        if (rule7Score(fxTrade)) {
            problems.add("FX_TRA_07");
        }
        if (rule8RatePercent(fxTrade)) {
            problems.add("FX_TRA_08");
        }
        if (rule9LimitAmount(fxTrade)) {
            problems.add("FX_TRA_09");
        }
        if (rule10FeeAmount(fxTrade)) {
            problems.add("FX_TRA_10");
        }
        if (rule11Term(fxTrade)) {
            problems.add("FX_TRA_11");
        }
        if (rule12Priority(fxTrade)) {
            problems.add("FX_TRA_12");
        }
        if (rule13Attempts(fxTrade)) {
            problems.add("FX_TRA_13");
        }
        if (rule14Amount(fxTrade)) {
            problems.add("FX_TRA_14");
        }
        if (rule15Score(fxTrade)) {
            problems.add("FX_TRA_15");
        }
        if (rule16RatePercent(fxTrade)) {
            problems.add("FX_TRA_16");
        }
        if (rule17LimitAmount(fxTrade)) {
            problems.add("FX_TRA_17");
        }
        if (rule18FeeAmount(fxTrade)) {
            problems.add("FX_TRA_18");
        }
        if (rule19Term(fxTrade)) {
            problems.add("FX_TRA_19");
        }
        if (rule20Priority(fxTrade)) {
            problems.add("FX_TRA_20");
        }
        if (rule21Attempts(fxTrade)) {
            problems.add("FX_TRA_21");
        }
        if (rule22Amount(fxTrade)) {
            problems.add("FX_TRA_22");
        }
        if (rule23Score(fxTrade)) {
            problems.add("FX_TRA_23");
        }
        if (rule24RatePercent(fxTrade)) {
            problems.add("FX_TRA_24");
        }
        if (rule25LimitAmount(fxTrade)) {
            problems.add("FX_TRA_25");
        }
        if (rule26FeeAmount(fxTrade)) {
            problems.add("FX_TRA_26");
        }
        if (rule27Term(fxTrade)) {
            problems.add("FX_TRA_27");
        }
        if (rule28Priority(fxTrade)) {
            problems.add("FX_TRA_28");
        }
        if (rule29Attempts(fxTrade)) {
            problems.add("FX_TRA_29");
        }
        if (rule30Amount(fxTrade)) {
            problems.add("FX_TRA_30");
        }
        if (rule31Score(fxTrade)) {
            problems.add("FX_TRA_31");
        }
        if (rule32RatePercent(fxTrade)) {
            problems.add("FX_TRA_32");
        }
        if (rule33LimitAmount(fxTrade)) {
            problems.add("FX_TRA_33");
        }
        if (rule34FeeAmount(fxTrade)) {
            problems.add("FX_TRA_34");
        }
        if (rule35Term(fxTrade)) {
            problems.add("FX_TRA_35");
        }
        if (rule36Priority(fxTrade)) {
            problems.add("FX_TRA_36");
        }
        if (rule37Attempts(fxTrade)) {
            problems.add("FX_TRA_37");
        }
        if (rule38Amount(fxTrade)) {
            problems.add("FX_TRA_38");
        }
        if (rule39Score(fxTrade)) {
            problems.add("FX_TRA_39");
        }
        if (rule40RatePercent(fxTrade)) {
            problems.add("FX_TRA_40");
        }
        if (rule41LimitAmount(fxTrade)) {
            problems.add("FX_TRA_41");
        }
        if (rule42FeeAmount(fxTrade)) {
            problems.add("FX_TRA_42");
        }
        if (rule43Term(fxTrade)) {
            problems.add("FX_TRA_43");
        }
        if (rule44Priority(fxTrade)) {
            problems.add("FX_TRA_44");
        }
        if (rule45Attempts(fxTrade)) {
            problems.add("FX_TRA_45");
        }
        if (rule46Amount(fxTrade)) {
            problems.add("FX_TRA_46");
        }
        if (rule47Score(fxTrade)) {
            problems.add("FX_TRA_47");
        }
        if (rule48RatePercent(fxTrade)) {
            problems.add("FX_TRA_48");
        }
        if (rule49LimitAmount(fxTrade)) {
            problems.add("FX_TRA_49");
        }
        if (rule50FeeAmount(fxTrade)) {
            problems.add("FX_TRA_50");
        }
        if (rule51Term(fxTrade)) {
            problems.add("FX_TRA_51");
        }
        if (rule52Priority(fxTrade)) {
            problems.add("FX_TRA_52");
        }
        if (rule53Attempts(fxTrade)) {
            problems.add("FX_TRA_53");
        }
        if (rule54Amount(fxTrade)) {
            problems.add("FX_TRA_54");
        }
        if (rule55Score(fxTrade)) {
            problems.add("FX_TRA_55");
        }
        if (rule56RatePercent(fxTrade)) {
            problems.add("FX_TRA_56");
        }
        if (rule57LimitAmount(fxTrade)) {
            problems.add("FX_TRA_57");
        }
        if (rule58FeeAmount(fxTrade)) {
            problems.add("FX_TRA_58");
        }
        if (rule59Term(fxTrade)) {
            problems.add("FX_TRA_59");
        }
        if (rule60Priority(fxTrade)) {
            problems.add("FX_TRA_60");
        }
        if (rule61Attempts(fxTrade)) {
            problems.add("FX_TRA_61");
        }
        if (rule62Amount(fxTrade)) {
            problems.add("FX_TRA_62");
        }
        if (rule63Score(fxTrade)) {
            problems.add("FX_TRA_63");
        }
        if (rule64RatePercent(fxTrade)) {
            problems.add("FX_TRA_64");
        }
        if (rule65LimitAmount(fxTrade)) {
            problems.add("FX_TRA_65");
        }
        if (rule66FeeAmount(fxTrade)) {
            problems.add("FX_TRA_66");
        }
        if (rule67Term(fxTrade)) {
            problems.add("FX_TRA_67");
        }
        if (rule68Priority(fxTrade)) {
            problems.add("FX_TRA_68");
        }
        if (rule69Attempts(fxTrade)) {
            problems.add("FX_TRA_69");
        }
        if (rule70Amount(fxTrade)) {
            problems.add("FX_TRA_70");
        }
        if (rule71Score(fxTrade)) {
            problems.add("FX_TRA_71");
        }
        if (rule72RatePercent(fxTrade)) {
            problems.add("FX_TRA_72");
        }
        if (rule73LimitAmount(fxTrade)) {
            problems.add("FX_TRA_73");
        }
        if (rule74FeeAmount(fxTrade)) {
            problems.add("FX_TRA_74");
        }
        if (rule75Term(fxTrade)) {
            problems.add("FX_TRA_75");
        }
        if (rule76Priority(fxTrade)) {
            problems.add("FX_TRA_76");
        }
        if (rule77Attempts(fxTrade)) {
            problems.add("FX_TRA_77");
        }
        if (rule78Amount(fxTrade)) {
            problems.add("FX_TRA_78");
        }
        if (rule79Score(fxTrade)) {
            problems.add("FX_TRA_79");
        }
        if (rule80RatePercent(fxTrade)) {
            problems.add("FX_TRA_80");
        }
        if (rule81LimitAmount(fxTrade)) {
            problems.add("FX_TRA_81");
        }
        if (rule82FeeAmount(fxTrade)) {
            problems.add("FX_TRA_82");
        }
        if (rule83Term(fxTrade)) {
            problems.add("FX_TRA_83");
        }
        if (rule84Priority(fxTrade)) {
            problems.add("FX_TRA_84");
        }
        if (rule85Attempts(fxTrade)) {
            problems.add("FX_TRA_85");
        }
        if (rule86Amount(fxTrade)) {
            problems.add("FX_TRA_86");
        }
        if (rule87Score(fxTrade)) {
            problems.add("FX_TRA_87");
        }
        if (rule88RatePercent(fxTrade)) {
            problems.add("FX_TRA_88");
        }
        if (rule89LimitAmount(fxTrade)) {
            problems.add("FX_TRA_89");
        }
        if (rule90FeeAmount(fxTrade)) {
            problems.add("FX_TRA_90");
        }
        if (rule91Term(fxTrade)) {
            problems.add("FX_TRA_91");
        }
        if (rule92Priority(fxTrade)) {
            problems.add("FX_TRA_92");
        }
        if (rule93Attempts(fxTrade)) {
            problems.add("FX_TRA_93");
        }
        if (rule94Amount(fxTrade)) {
            problems.add("FX_TRA_94");
        }
        if (rule95Score(fxTrade)) {
            problems.add("FX_TRA_95");
        }
        if (rule96RatePercent(fxTrade)) {
            problems.add("FX_TRA_96");
        }
        if (rule97LimitAmount(fxTrade)) {
            problems.add("FX_TRA_97");
        }
        return problems;
    }

    /** FX_TRA_01: limitAmount < 5000. */
    boolean rule1LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** FX_TRA_02: feeAmount < 250. */
    boolean rule2FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** FX_TRA_03: term > 7. */
    boolean rule3Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 7;
    }

    /** FX_TRA_04: priority >= 30. */
    boolean rule4Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() >= 30;
    }

    /** FX_TRA_05: attempts >= 35. */
    boolean rule5Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 35;
    }

    /** FX_TRA_06: amount >= 2500. */
    boolean rule6Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_TRA_07: score < 19. */
    boolean rule7Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 19;
    }

    /** FX_TRA_08: ratePercent > 15.68. */
    boolean rule8RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("15.68")) > 0;
    }

    /** FX_TRA_09: limitAmount > 25000. */
    boolean rule9LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** FX_TRA_10: feeAmount >= 10000. */
    boolean rule10FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** FX_TRA_11: term > 13. */
    boolean rule11Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 13;
    }

    /** FX_TRA_12: priority < 2. */
    boolean rule12Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 2;
    }

    /** FX_TRA_13: attempts > 18. */
    boolean rule13Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 18;
    }

    /** FX_TRA_14: amount > 2500. */
    boolean rule14Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** FX_TRA_15: score > 17. */
    boolean rule15Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 17;
    }

    /** FX_TRA_16: ratePercent >= 18.01. */
    boolean rule16RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("18.01")) >= 0;
    }

    /** FX_TRA_17: limitAmount < 10000. */
    boolean rule17LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_TRA_18: feeAmount >= 500. */
    boolean rule18FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** FX_TRA_19: term > 18. */
    boolean rule19Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 18;
    }

    /** FX_TRA_20: priority < 3. */
    boolean rule20Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 3;
    }

    /** FX_TRA_21: attempts < 16. */
    boolean rule21Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 16;
    }

    /** FX_TRA_22: amount < 10000. */
    boolean rule22Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_TRA_23: score > 15. */
    boolean rule23Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 15;
    }

    /** FX_TRA_24: ratePercent > 10.61. */
    boolean rule24RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("10.61")) > 0;
    }

    /** FX_TRA_25: limitAmount < 2500. */
    boolean rule25LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** FX_TRA_26: feeAmount >= 2500. */
    boolean rule26FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_TRA_27: term > 10. */
    boolean rule27Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 10;
    }

    /** FX_TRA_28: priority < 16. */
    boolean rule28Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 16;
    }

    /** FX_TRA_29: attempts > 10. */
    boolean rule29Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 10;
    }

    /** FX_TRA_30: amount < 10000. */
    boolean rule30Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_TRA_31: score >= 29. */
    boolean rule31Score(FxTrade fxTrade) {
        return fxTrade.getScore() >= 29;
    }

    /** FX_TRA_32: ratePercent >= 22.38. */
    boolean rule32RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("22.38")) >= 0;
    }

    /** FX_TRA_33: limitAmount < 500. */
    boolean rule33LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_TRA_34: feeAmount > 1000. */
    boolean rule34FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_TRA_35: term < 6. */
    boolean rule35Term(FxTrade fxTrade) {
        return fxTrade.getTerm() < 6;
    }

    /** FX_TRA_36: priority > 16. */
    boolean rule36Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() > 16;
    }

    /** FX_TRA_37: attempts >= 31. */
    boolean rule37Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 31;
    }

    /** FX_TRA_38: amount >= 250. */
    boolean rule38Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** FX_TRA_39: score >= 39. */
    boolean rule39Score(FxTrade fxTrade) {
        return fxTrade.getScore() >= 39;
    }

    /** FX_TRA_40: ratePercent >= 17.15. */
    boolean rule40RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("17.15")) >= 0;
    }

    /** FX_TRA_41: limitAmount < 500. */
    boolean rule41LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_TRA_42: feeAmount < 500. */
    boolean rule42FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_TRA_43: term > 40. */
    boolean rule43Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 40;
    }

    /** FX_TRA_44: priority >= 26. */
    boolean rule44Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() >= 26;
    }

    /** FX_TRA_45: attempts < 35. */
    boolean rule45Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 35;
    }

    /** FX_TRA_46: amount >= 1000. */
    boolean rule46Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** FX_TRA_47: score >= 32. */
    boolean rule47Score(FxTrade fxTrade) {
        return fxTrade.getScore() >= 32;
    }

    /** FX_TRA_48: ratePercent >= 11.69. */
    boolean rule48RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("11.69")) >= 0;
    }

    /** FX_TRA_49: limitAmount < 500. */
    boolean rule49LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_TRA_50: feeAmount < 250. */
    boolean rule50FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** FX_TRA_51: term >= 36. */
    boolean rule51Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 36;
    }

    /** FX_TRA_52: priority < 24. */
    boolean rule52Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 24;
    }

    /** FX_TRA_53: attempts >= 35. */
    boolean rule53Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 35;
    }

    /** FX_TRA_54: amount < 250. */
    boolean rule54Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** FX_TRA_55: score >= 29. */
    boolean rule55Score(FxTrade fxTrade) {
        return fxTrade.getScore() >= 29;
    }

    /** FX_TRA_56: ratePercent > 19.87. */
    boolean rule56RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("19.87")) > 0;
    }

    /** FX_TRA_57: limitAmount >= 2500. */
    boolean rule57LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_TRA_58: feeAmount > 1000. */
    boolean rule58FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_TRA_59: term > 4. */
    boolean rule59Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 4;
    }

    /** FX_TRA_60: priority < 39. */
    boolean rule60Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 39;
    }

    /** FX_TRA_61: attempts < 24. */
    boolean rule61Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 24;
    }

    /** FX_TRA_62: amount > 1000. */
    boolean rule62Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_TRA_63: score < 8. */
    boolean rule63Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 8;
    }

    /** FX_TRA_64: ratePercent < 1.28. */
    boolean rule64RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("1.28")) < 0;
    }

    /** FX_TRA_65: limitAmount < 1000. */
    boolean rule65LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** FX_TRA_66: feeAmount >= 2500. */
    boolean rule66FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_TRA_67: term < 39. */
    boolean rule67Term(FxTrade fxTrade) {
        return fxTrade.getTerm() < 39;
    }

    /** FX_TRA_68: priority > 10. */
    boolean rule68Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() > 10;
    }

    /** FX_TRA_69: attempts >= 9. */
    boolean rule69Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 9;
    }

    /** FX_TRA_70: amount > 1000. */
    boolean rule70Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_TRA_71: score > 10. */
    boolean rule71Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 10;
    }

    /** FX_TRA_72: ratePercent >= 13.81. */
    boolean rule72RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("13.81")) >= 0;
    }

    /** FX_TRA_73: limitAmount >= 10000. */
    boolean rule73LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** FX_TRA_74: feeAmount >= 500. */
    boolean rule74FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** FX_TRA_75: term >= 4. */
    boolean rule75Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 4;
    }

    /** FX_TRA_76: priority < 9. */
    boolean rule76Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 9;
    }

    /** FX_TRA_77: attempts < 28. */
    boolean rule77Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 28;
    }

    /** FX_TRA_78: amount > 500. */
    boolean rule78Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_TRA_79: score < 5. */
    boolean rule79Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 5;
    }

    /** FX_TRA_80: ratePercent < 26.49. */
    boolean rule80RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("26.49")) < 0;
    }

    /** FX_TRA_81: limitAmount < 1000. */
    boolean rule81LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** FX_TRA_82: feeAmount < 250. */
    boolean rule82FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** FX_TRA_83: term >= 33. */
    boolean rule83Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 33;
    }

    /** FX_TRA_84: priority < 30. */
    boolean rule84Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 30;
    }

    /** FX_TRA_85: attempts > 32. */
    boolean rule85Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 32;
    }

    /** FX_TRA_86: amount >= 250. */
    boolean rule86Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** FX_TRA_87: score < 29. */
    boolean rule87Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 29;
    }

    /** FX_TRA_88: ratePercent < 23.35. */
    boolean rule88RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("23.35")) < 0;
    }

    /** FX_TRA_89: limitAmount >= 25000. */
    boolean rule89LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** FX_TRA_90: feeAmount < 1000. */
    boolean rule90FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** FX_TRA_91: term >= 32. */
    boolean rule91Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 32;
    }

    /** FX_TRA_92: priority < 38. */
    boolean rule92Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 38;
    }

    /** FX_TRA_93: attempts >= 13. */
    boolean rule93Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 13;
    }

    /** FX_TRA_94: amount >= 5000. */
    boolean rule94Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** FX_TRA_95: score < 14. */
    boolean rule95Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 14;
    }

    /** FX_TRA_96: ratePercent >= 12.4. */
    boolean rule96RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("12.4")) >= 0;
    }

    /** FX_TRA_97: limitAmount > 2500. */
    boolean rule97LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }
}

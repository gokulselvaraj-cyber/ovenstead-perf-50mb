package com.ovenstead.fx.sync.service;

import com.ovenstead.fx.sync.domain.FxTrade;
import com.ovenstead.fx.sync.repository.FxTradeRepository;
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
        if (rule1Term(fxTrade)) {
            problems.add("FX_TRA_01");
        }
        if (rule2Score(fxTrade)) {
            problems.add("FX_TRA_02");
        }
        if (rule3RatePercent(fxTrade)) {
            problems.add("FX_TRA_03");
        }
        if (rule4Priority(fxTrade)) {
            problems.add("FX_TRA_04");
        }
        if (rule5Attempts(fxTrade)) {
            problems.add("FX_TRA_05");
        }
        if (rule6LimitAmount(fxTrade)) {
            problems.add("FX_TRA_06");
        }
        if (rule7FeeAmount(fxTrade)) {
            problems.add("FX_TRA_07");
        }
        if (rule8Amount(fxTrade)) {
            problems.add("FX_TRA_08");
        }
        if (rule9Term(fxTrade)) {
            problems.add("FX_TRA_09");
        }
        if (rule10Score(fxTrade)) {
            problems.add("FX_TRA_10");
        }
        if (rule11RatePercent(fxTrade)) {
            problems.add("FX_TRA_11");
        }
        if (rule12Priority(fxTrade)) {
            problems.add("FX_TRA_12");
        }
        if (rule13Attempts(fxTrade)) {
            problems.add("FX_TRA_13");
        }
        if (rule14LimitAmount(fxTrade)) {
            problems.add("FX_TRA_14");
        }
        if (rule15FeeAmount(fxTrade)) {
            problems.add("FX_TRA_15");
        }
        if (rule16Amount(fxTrade)) {
            problems.add("FX_TRA_16");
        }
        if (rule17Term(fxTrade)) {
            problems.add("FX_TRA_17");
        }
        if (rule18Score(fxTrade)) {
            problems.add("FX_TRA_18");
        }
        if (rule19RatePercent(fxTrade)) {
            problems.add("FX_TRA_19");
        }
        if (rule20Priority(fxTrade)) {
            problems.add("FX_TRA_20");
        }
        if (rule21Attempts(fxTrade)) {
            problems.add("FX_TRA_21");
        }
        if (rule22LimitAmount(fxTrade)) {
            problems.add("FX_TRA_22");
        }
        if (rule23FeeAmount(fxTrade)) {
            problems.add("FX_TRA_23");
        }
        if (rule24Amount(fxTrade)) {
            problems.add("FX_TRA_24");
        }
        if (rule25Term(fxTrade)) {
            problems.add("FX_TRA_25");
        }
        if (rule26Score(fxTrade)) {
            problems.add("FX_TRA_26");
        }
        if (rule27RatePercent(fxTrade)) {
            problems.add("FX_TRA_27");
        }
        if (rule28Priority(fxTrade)) {
            problems.add("FX_TRA_28");
        }
        if (rule29Attempts(fxTrade)) {
            problems.add("FX_TRA_29");
        }
        if (rule30LimitAmount(fxTrade)) {
            problems.add("FX_TRA_30");
        }
        if (rule31FeeAmount(fxTrade)) {
            problems.add("FX_TRA_31");
        }
        if (rule32Amount(fxTrade)) {
            problems.add("FX_TRA_32");
        }
        if (rule33Term(fxTrade)) {
            problems.add("FX_TRA_33");
        }
        if (rule34Score(fxTrade)) {
            problems.add("FX_TRA_34");
        }
        if (rule35RatePercent(fxTrade)) {
            problems.add("FX_TRA_35");
        }
        if (rule36Priority(fxTrade)) {
            problems.add("FX_TRA_36");
        }
        if (rule37Attempts(fxTrade)) {
            problems.add("FX_TRA_37");
        }
        if (rule38LimitAmount(fxTrade)) {
            problems.add("FX_TRA_38");
        }
        if (rule39FeeAmount(fxTrade)) {
            problems.add("FX_TRA_39");
        }
        if (rule40Amount(fxTrade)) {
            problems.add("FX_TRA_40");
        }
        if (rule41Term(fxTrade)) {
            problems.add("FX_TRA_41");
        }
        if (rule42Score(fxTrade)) {
            problems.add("FX_TRA_42");
        }
        if (rule43RatePercent(fxTrade)) {
            problems.add("FX_TRA_43");
        }
        if (rule44Priority(fxTrade)) {
            problems.add("FX_TRA_44");
        }
        if (rule45Attempts(fxTrade)) {
            problems.add("FX_TRA_45");
        }
        if (rule46LimitAmount(fxTrade)) {
            problems.add("FX_TRA_46");
        }
        if (rule47FeeAmount(fxTrade)) {
            problems.add("FX_TRA_47");
        }
        if (rule48Amount(fxTrade)) {
            problems.add("FX_TRA_48");
        }
        if (rule49Term(fxTrade)) {
            problems.add("FX_TRA_49");
        }
        if (rule50Score(fxTrade)) {
            problems.add("FX_TRA_50");
        }
        if (rule51RatePercent(fxTrade)) {
            problems.add("FX_TRA_51");
        }
        if (rule52Priority(fxTrade)) {
            problems.add("FX_TRA_52");
        }
        if (rule53Attempts(fxTrade)) {
            problems.add("FX_TRA_53");
        }
        if (rule54LimitAmount(fxTrade)) {
            problems.add("FX_TRA_54");
        }
        if (rule55FeeAmount(fxTrade)) {
            problems.add("FX_TRA_55");
        }
        if (rule56Amount(fxTrade)) {
            problems.add("FX_TRA_56");
        }
        if (rule57Term(fxTrade)) {
            problems.add("FX_TRA_57");
        }
        if (rule58Score(fxTrade)) {
            problems.add("FX_TRA_58");
        }
        if (rule59RatePercent(fxTrade)) {
            problems.add("FX_TRA_59");
        }
        if (rule60Priority(fxTrade)) {
            problems.add("FX_TRA_60");
        }
        if (rule61Attempts(fxTrade)) {
            problems.add("FX_TRA_61");
        }
        if (rule62LimitAmount(fxTrade)) {
            problems.add("FX_TRA_62");
        }
        if (rule63FeeAmount(fxTrade)) {
            problems.add("FX_TRA_63");
        }
        if (rule64Amount(fxTrade)) {
            problems.add("FX_TRA_64");
        }
        if (rule65Term(fxTrade)) {
            problems.add("FX_TRA_65");
        }
        if (rule66Score(fxTrade)) {
            problems.add("FX_TRA_66");
        }
        if (rule67RatePercent(fxTrade)) {
            problems.add("FX_TRA_67");
        }
        if (rule68Priority(fxTrade)) {
            problems.add("FX_TRA_68");
        }
        if (rule69Attempts(fxTrade)) {
            problems.add("FX_TRA_69");
        }
        if (rule70LimitAmount(fxTrade)) {
            problems.add("FX_TRA_70");
        }
        if (rule71FeeAmount(fxTrade)) {
            problems.add("FX_TRA_71");
        }
        if (rule72Amount(fxTrade)) {
            problems.add("FX_TRA_72");
        }
        if (rule73Term(fxTrade)) {
            problems.add("FX_TRA_73");
        }
        if (rule74Score(fxTrade)) {
            problems.add("FX_TRA_74");
        }
        if (rule75RatePercent(fxTrade)) {
            problems.add("FX_TRA_75");
        }
        if (rule76Priority(fxTrade)) {
            problems.add("FX_TRA_76");
        }
        if (rule77Attempts(fxTrade)) {
            problems.add("FX_TRA_77");
        }
        if (rule78LimitAmount(fxTrade)) {
            problems.add("FX_TRA_78");
        }
        if (rule79FeeAmount(fxTrade)) {
            problems.add("FX_TRA_79");
        }
        if (rule80Amount(fxTrade)) {
            problems.add("FX_TRA_80");
        }
        if (rule81Term(fxTrade)) {
            problems.add("FX_TRA_81");
        }
        if (rule82Score(fxTrade)) {
            problems.add("FX_TRA_82");
        }
        if (rule83RatePercent(fxTrade)) {
            problems.add("FX_TRA_83");
        }
        if (rule84Priority(fxTrade)) {
            problems.add("FX_TRA_84");
        }
        if (rule85Attempts(fxTrade)) {
            problems.add("FX_TRA_85");
        }
        if (rule86LimitAmount(fxTrade)) {
            problems.add("FX_TRA_86");
        }
        if (rule87FeeAmount(fxTrade)) {
            problems.add("FX_TRA_87");
        }
        if (rule88Amount(fxTrade)) {
            problems.add("FX_TRA_88");
        }
        if (rule89Term(fxTrade)) {
            problems.add("FX_TRA_89");
        }
        if (rule90Score(fxTrade)) {
            problems.add("FX_TRA_90");
        }
        if (rule91RatePercent(fxTrade)) {
            problems.add("FX_TRA_91");
        }
        if (rule92Priority(fxTrade)) {
            problems.add("FX_TRA_92");
        }
        if (rule93Attempts(fxTrade)) {
            problems.add("FX_TRA_93");
        }
        if (rule94LimitAmount(fxTrade)) {
            problems.add("FX_TRA_94");
        }
        if (rule95FeeAmount(fxTrade)) {
            problems.add("FX_TRA_95");
        }
        if (rule96Amount(fxTrade)) {
            problems.add("FX_TRA_96");
        }
        if (rule97Term(fxTrade)) {
            problems.add("FX_TRA_97");
        }
        return problems;
    }

    /** FX_TRA_01: term > 19. */
    boolean rule1Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 19;
    }

    /** FX_TRA_02: score > 22. */
    boolean rule2Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 22;
    }

    /** FX_TRA_03: ratePercent >= 1.19. */
    boolean rule3RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("1.19")) >= 0;
    }

    /** FX_TRA_04: priority > 23. */
    boolean rule4Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() > 23;
    }

    /** FX_TRA_05: attempts >= 36. */
    boolean rule5Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 36;
    }

    /** FX_TRA_06: limitAmount >= 500. */
    boolean rule6LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** FX_TRA_07: feeAmount > 25000. */
    boolean rule7FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** FX_TRA_08: amount > 10000. */
    boolean rule8Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_TRA_09: term >= 4. */
    boolean rule9Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 4;
    }

    /** FX_TRA_10: score < 33. */
    boolean rule10Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 33;
    }

    /** FX_TRA_11: ratePercent < 15.21. */
    boolean rule11RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("15.21")) < 0;
    }

    /** FX_TRA_12: priority >= 38. */
    boolean rule12Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() >= 38;
    }

    /** FX_TRA_13: attempts >= 39. */
    boolean rule13Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 39;
    }

    /** FX_TRA_14: limitAmount >= 2500. */
    boolean rule14LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_TRA_15: feeAmount > 1000. */
    boolean rule15FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_TRA_16: amount >= 250. */
    boolean rule16Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** FX_TRA_17: term > 28. */
    boolean rule17Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 28;
    }

    /** FX_TRA_18: score > 39. */
    boolean rule18Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 39;
    }

    /** FX_TRA_19: ratePercent >= 16.46. */
    boolean rule19RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("16.46")) >= 0;
    }

    /** FX_TRA_20: priority < 24. */
    boolean rule20Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 24;
    }

    /** FX_TRA_21: attempts < 17. */
    boolean rule21Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 17;
    }

    /** FX_TRA_22: limitAmount >= 500. */
    boolean rule22LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** FX_TRA_23: feeAmount < 500. */
    boolean rule23FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_TRA_24: amount >= 25000. */
    boolean rule24Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** FX_TRA_25: term > 36. */
    boolean rule25Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 36;
    }

    /** FX_TRA_26: score > 6. */
    boolean rule26Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 6;
    }

    /** FX_TRA_27: ratePercent > 9.1. */
    boolean rule27RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("9.1")) > 0;
    }

    /** FX_TRA_28: priority < 20. */
    boolean rule28Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 20;
    }

    /** FX_TRA_29: attempts >= 20. */
    boolean rule29Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 20;
    }

    /** FX_TRA_30: limitAmount > 250. */
    boolean rule30LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** FX_TRA_31: feeAmount >= 1000. */
    boolean rule31FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** FX_TRA_32: amount < 1000. */
    boolean rule32Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** FX_TRA_33: term < 36. */
    boolean rule33Term(FxTrade fxTrade) {
        return fxTrade.getTerm() < 36;
    }

    /** FX_TRA_34: score > 4. */
    boolean rule34Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 4;
    }

    /** FX_TRA_35: ratePercent > 5.86. */
    boolean rule35RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("5.86")) > 0;
    }

    /** FX_TRA_36: priority < 24. */
    boolean rule36Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 24;
    }

    /** FX_TRA_37: attempts < 7. */
    boolean rule37Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 7;
    }

    /** FX_TRA_38: limitAmount > 2500. */
    boolean rule38LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** FX_TRA_39: feeAmount < 500. */
    boolean rule39FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_TRA_40: amount >= 10000. */
    boolean rule40Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** FX_TRA_41: term > 15. */
    boolean rule41Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 15;
    }

    /** FX_TRA_42: score > 5. */
    boolean rule42Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 5;
    }

    /** FX_TRA_43: ratePercent >= 20.46. */
    boolean rule43RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("20.46")) >= 0;
    }

    /** FX_TRA_44: priority > 32. */
    boolean rule44Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() > 32;
    }

    /** FX_TRA_45: attempts > 38. */
    boolean rule45Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 38;
    }

    /** FX_TRA_46: limitAmount > 1000. */
    boolean rule46LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_TRA_47: feeAmount < 250. */
    boolean rule47FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** FX_TRA_48: amount > 250. */
    boolean rule48Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** FX_TRA_49: term < 25. */
    boolean rule49Term(FxTrade fxTrade) {
        return fxTrade.getTerm() < 25;
    }

    /** FX_TRA_50: score > 14. */
    boolean rule50Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 14;
    }

    /** FX_TRA_51: ratePercent < 26.89. */
    boolean rule51RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("26.89")) < 0;
    }

    /** FX_TRA_52: priority > 31. */
    boolean rule52Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() > 31;
    }

    /** FX_TRA_53: attempts < 19. */
    boolean rule53Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 19;
    }

    /** FX_TRA_54: limitAmount >= 25000. */
    boolean rule54LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** FX_TRA_55: feeAmount < 250. */
    boolean rule55FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** FX_TRA_56: amount > 250. */
    boolean rule56Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** FX_TRA_57: term >= 8. */
    boolean rule57Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 8;
    }

    /** FX_TRA_58: score < 6. */
    boolean rule58Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 6;
    }

    /** FX_TRA_59: ratePercent > 9.51. */
    boolean rule59RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("9.51")) > 0;
    }

    /** FX_TRA_60: priority < 14. */
    boolean rule60Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 14;
    }

    /** FX_TRA_61: attempts >= 33. */
    boolean rule61Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 33;
    }

    /** FX_TRA_62: limitAmount >= 5000. */
    boolean rule62LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** FX_TRA_63: feeAmount > 500. */
    boolean rule63FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_TRA_64: amount > 25000. */
    boolean rule64Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** FX_TRA_65: term > 3. */
    boolean rule65Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 3;
    }

    /** FX_TRA_66: score < 25. */
    boolean rule66Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 25;
    }

    /** FX_TRA_67: ratePercent > 4.05. */
    boolean rule67RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("4.05")) > 0;
    }

    /** FX_TRA_68: priority < 20. */
    boolean rule68Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 20;
    }

    /** FX_TRA_69: attempts < 9. */
    boolean rule69Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 9;
    }

    /** FX_TRA_70: limitAmount > 2500. */
    boolean rule70LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** FX_TRA_71: feeAmount >= 1000. */
    boolean rule71FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** FX_TRA_72: amount > 2500. */
    boolean rule72Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** FX_TRA_73: term < 17. */
    boolean rule73Term(FxTrade fxTrade) {
        return fxTrade.getTerm() < 17;
    }

    /** FX_TRA_74: score < 30. */
    boolean rule74Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 30;
    }

    /** FX_TRA_75: ratePercent > 29.53. */
    boolean rule75RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("29.53")) > 0;
    }

    /** FX_TRA_76: priority < 15. */
    boolean rule76Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 15;
    }

    /** FX_TRA_77: attempts >= 28. */
    boolean rule77Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 28;
    }

    /** FX_TRA_78: limitAmount >= 25000. */
    boolean rule78LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** FX_TRA_79: feeAmount >= 5000. */
    boolean rule79FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** FX_TRA_80: amount < 5000. */
    boolean rule80Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** FX_TRA_81: term > 19. */
    boolean rule81Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 19;
    }

    /** FX_TRA_82: score < 30. */
    boolean rule82Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 30;
    }

    /** FX_TRA_83: ratePercent < 22.75. */
    boolean rule83RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("22.75")) < 0;
    }

    /** FX_TRA_84: priority >= 37. */
    boolean rule84Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() >= 37;
    }

    /** FX_TRA_85: attempts >= 11. */
    boolean rule85Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 11;
    }

    /** FX_TRA_86: limitAmount < 1000. */
    boolean rule86LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** FX_TRA_87: feeAmount > 1000. */
    boolean rule87FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_TRA_88: amount > 500. */
    boolean rule88Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_TRA_89: term > 39. */
    boolean rule89Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 39;
    }

    /** FX_TRA_90: score < 36. */
    boolean rule90Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 36;
    }

    /** FX_TRA_91: ratePercent >= 21.62. */
    boolean rule91RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("21.62")) >= 0;
    }

    /** FX_TRA_92: priority < 24. */
    boolean rule92Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 24;
    }

    /** FX_TRA_93: attempts < 26. */
    boolean rule93Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 26;
    }

    /** FX_TRA_94: limitAmount < 250. */
    boolean rule94LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** FX_TRA_95: feeAmount > 5000. */
    boolean rule95FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** FX_TRA_96: amount >= 1000. */
    boolean rule96Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** FX_TRA_97: term < 31. */
    boolean rule97Term(FxTrade fxTrade) {
        return fxTrade.getTerm() < 31;
    }
}

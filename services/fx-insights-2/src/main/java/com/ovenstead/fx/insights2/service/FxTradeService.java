package com.ovenstead.fx.insights2.service;

import com.ovenstead.fx.insights2.domain.FxTrade;
import com.ovenstead.fx.insights2.repository.FxTradeRepository;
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
        if (rule1Score(fxTrade)) {
            problems.add("FX_TRA_01");
        }
        if (rule2Priority(fxTrade)) {
            problems.add("FX_TRA_02");
        }
        if (rule3LimitAmount(fxTrade)) {
            problems.add("FX_TRA_03");
        }
        if (rule4RatePercent(fxTrade)) {
            problems.add("FX_TRA_04");
        }
        if (rule5Term(fxTrade)) {
            problems.add("FX_TRA_05");
        }
        if (rule6Attempts(fxTrade)) {
            problems.add("FX_TRA_06");
        }
        if (rule7FeeAmount(fxTrade)) {
            problems.add("FX_TRA_07");
        }
        if (rule8Amount(fxTrade)) {
            problems.add("FX_TRA_08");
        }
        if (rule9Score(fxTrade)) {
            problems.add("FX_TRA_09");
        }
        if (rule10Priority(fxTrade)) {
            problems.add("FX_TRA_10");
        }
        if (rule11LimitAmount(fxTrade)) {
            problems.add("FX_TRA_11");
        }
        if (rule12RatePercent(fxTrade)) {
            problems.add("FX_TRA_12");
        }
        if (rule13Term(fxTrade)) {
            problems.add("FX_TRA_13");
        }
        if (rule14Attempts(fxTrade)) {
            problems.add("FX_TRA_14");
        }
        if (rule15FeeAmount(fxTrade)) {
            problems.add("FX_TRA_15");
        }
        if (rule16Amount(fxTrade)) {
            problems.add("FX_TRA_16");
        }
        if (rule17Score(fxTrade)) {
            problems.add("FX_TRA_17");
        }
        if (rule18Priority(fxTrade)) {
            problems.add("FX_TRA_18");
        }
        if (rule19LimitAmount(fxTrade)) {
            problems.add("FX_TRA_19");
        }
        if (rule20RatePercent(fxTrade)) {
            problems.add("FX_TRA_20");
        }
        if (rule21Term(fxTrade)) {
            problems.add("FX_TRA_21");
        }
        if (rule22Attempts(fxTrade)) {
            problems.add("FX_TRA_22");
        }
        if (rule23FeeAmount(fxTrade)) {
            problems.add("FX_TRA_23");
        }
        if (rule24Amount(fxTrade)) {
            problems.add("FX_TRA_24");
        }
        if (rule25Score(fxTrade)) {
            problems.add("FX_TRA_25");
        }
        if (rule26Priority(fxTrade)) {
            problems.add("FX_TRA_26");
        }
        if (rule27LimitAmount(fxTrade)) {
            problems.add("FX_TRA_27");
        }
        if (rule28RatePercent(fxTrade)) {
            problems.add("FX_TRA_28");
        }
        if (rule29Term(fxTrade)) {
            problems.add("FX_TRA_29");
        }
        if (rule30Attempts(fxTrade)) {
            problems.add("FX_TRA_30");
        }
        if (rule31FeeAmount(fxTrade)) {
            problems.add("FX_TRA_31");
        }
        if (rule32Amount(fxTrade)) {
            problems.add("FX_TRA_32");
        }
        if (rule33Score(fxTrade)) {
            problems.add("FX_TRA_33");
        }
        if (rule34Priority(fxTrade)) {
            problems.add("FX_TRA_34");
        }
        if (rule35LimitAmount(fxTrade)) {
            problems.add("FX_TRA_35");
        }
        if (rule36RatePercent(fxTrade)) {
            problems.add("FX_TRA_36");
        }
        if (rule37Term(fxTrade)) {
            problems.add("FX_TRA_37");
        }
        if (rule38Attempts(fxTrade)) {
            problems.add("FX_TRA_38");
        }
        if (rule39FeeAmount(fxTrade)) {
            problems.add("FX_TRA_39");
        }
        if (rule40Amount(fxTrade)) {
            problems.add("FX_TRA_40");
        }
        if (rule41Score(fxTrade)) {
            problems.add("FX_TRA_41");
        }
        if (rule42Priority(fxTrade)) {
            problems.add("FX_TRA_42");
        }
        if (rule43LimitAmount(fxTrade)) {
            problems.add("FX_TRA_43");
        }
        if (rule44RatePercent(fxTrade)) {
            problems.add("FX_TRA_44");
        }
        if (rule45Term(fxTrade)) {
            problems.add("FX_TRA_45");
        }
        if (rule46Attempts(fxTrade)) {
            problems.add("FX_TRA_46");
        }
        if (rule47FeeAmount(fxTrade)) {
            problems.add("FX_TRA_47");
        }
        if (rule48Amount(fxTrade)) {
            problems.add("FX_TRA_48");
        }
        if (rule49Score(fxTrade)) {
            problems.add("FX_TRA_49");
        }
        if (rule50Priority(fxTrade)) {
            problems.add("FX_TRA_50");
        }
        if (rule51LimitAmount(fxTrade)) {
            problems.add("FX_TRA_51");
        }
        if (rule52RatePercent(fxTrade)) {
            problems.add("FX_TRA_52");
        }
        if (rule53Term(fxTrade)) {
            problems.add("FX_TRA_53");
        }
        if (rule54Attempts(fxTrade)) {
            problems.add("FX_TRA_54");
        }
        if (rule55FeeAmount(fxTrade)) {
            problems.add("FX_TRA_55");
        }
        if (rule56Amount(fxTrade)) {
            problems.add("FX_TRA_56");
        }
        if (rule57Score(fxTrade)) {
            problems.add("FX_TRA_57");
        }
        if (rule58Priority(fxTrade)) {
            problems.add("FX_TRA_58");
        }
        if (rule59LimitAmount(fxTrade)) {
            problems.add("FX_TRA_59");
        }
        if (rule60RatePercent(fxTrade)) {
            problems.add("FX_TRA_60");
        }
        if (rule61Term(fxTrade)) {
            problems.add("FX_TRA_61");
        }
        if (rule62Attempts(fxTrade)) {
            problems.add("FX_TRA_62");
        }
        if (rule63FeeAmount(fxTrade)) {
            problems.add("FX_TRA_63");
        }
        if (rule64Amount(fxTrade)) {
            problems.add("FX_TRA_64");
        }
        if (rule65Score(fxTrade)) {
            problems.add("FX_TRA_65");
        }
        if (rule66Priority(fxTrade)) {
            problems.add("FX_TRA_66");
        }
        if (rule67LimitAmount(fxTrade)) {
            problems.add("FX_TRA_67");
        }
        if (rule68RatePercent(fxTrade)) {
            problems.add("FX_TRA_68");
        }
        if (rule69Term(fxTrade)) {
            problems.add("FX_TRA_69");
        }
        if (rule70Attempts(fxTrade)) {
            problems.add("FX_TRA_70");
        }
        if (rule71FeeAmount(fxTrade)) {
            problems.add("FX_TRA_71");
        }
        if (rule72Amount(fxTrade)) {
            problems.add("FX_TRA_72");
        }
        if (rule73Score(fxTrade)) {
            problems.add("FX_TRA_73");
        }
        if (rule74Priority(fxTrade)) {
            problems.add("FX_TRA_74");
        }
        if (rule75LimitAmount(fxTrade)) {
            problems.add("FX_TRA_75");
        }
        if (rule76RatePercent(fxTrade)) {
            problems.add("FX_TRA_76");
        }
        if (rule77Term(fxTrade)) {
            problems.add("FX_TRA_77");
        }
        if (rule78Attempts(fxTrade)) {
            problems.add("FX_TRA_78");
        }
        if (rule79FeeAmount(fxTrade)) {
            problems.add("FX_TRA_79");
        }
        if (rule80Amount(fxTrade)) {
            problems.add("FX_TRA_80");
        }
        if (rule81Score(fxTrade)) {
            problems.add("FX_TRA_81");
        }
        if (rule82Priority(fxTrade)) {
            problems.add("FX_TRA_82");
        }
        if (rule83LimitAmount(fxTrade)) {
            problems.add("FX_TRA_83");
        }
        if (rule84RatePercent(fxTrade)) {
            problems.add("FX_TRA_84");
        }
        if (rule85Term(fxTrade)) {
            problems.add("FX_TRA_85");
        }
        if (rule86Attempts(fxTrade)) {
            problems.add("FX_TRA_86");
        }
        if (rule87FeeAmount(fxTrade)) {
            problems.add("FX_TRA_87");
        }
        if (rule88Amount(fxTrade)) {
            problems.add("FX_TRA_88");
        }
        if (rule89Score(fxTrade)) {
            problems.add("FX_TRA_89");
        }
        if (rule90Priority(fxTrade)) {
            problems.add("FX_TRA_90");
        }
        if (rule91LimitAmount(fxTrade)) {
            problems.add("FX_TRA_91");
        }
        if (rule92RatePercent(fxTrade)) {
            problems.add("FX_TRA_92");
        }
        if (rule93Term(fxTrade)) {
            problems.add("FX_TRA_93");
        }
        if (rule94Attempts(fxTrade)) {
            problems.add("FX_TRA_94");
        }
        if (rule95FeeAmount(fxTrade)) {
            problems.add("FX_TRA_95");
        }
        if (rule96Amount(fxTrade)) {
            problems.add("FX_TRA_96");
        }
        if (rule97Score(fxTrade)) {
            problems.add("FX_TRA_97");
        }
        return problems;
    }

    /** FX_TRA_01: score >= 4. */
    boolean rule1Score(FxTrade fxTrade) {
        return fxTrade.getScore() >= 4;
    }

    /** FX_TRA_02: priority < 18. */
    boolean rule2Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 18;
    }

    /** FX_TRA_03: limitAmount >= 2500. */
    boolean rule3LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_TRA_04: ratePercent >= 17.9. */
    boolean rule4RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("17.9")) >= 0;
    }

    /** FX_TRA_05: term < 26. */
    boolean rule5Term(FxTrade fxTrade) {
        return fxTrade.getTerm() < 26;
    }

    /** FX_TRA_06: attempts < 29. */
    boolean rule6Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 29;
    }

    /** FX_TRA_07: feeAmount > 500. */
    boolean rule7FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_TRA_08: amount >= 5000. */
    boolean rule8Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** FX_TRA_09: score < 5. */
    boolean rule9Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 5;
    }

    /** FX_TRA_10: priority < 2. */
    boolean rule10Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 2;
    }

    /** FX_TRA_11: limitAmount > 1000. */
    boolean rule11LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_TRA_12: ratePercent > 20.08. */
    boolean rule12RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("20.08")) > 0;
    }

    /** FX_TRA_13: term < 14. */
    boolean rule13Term(FxTrade fxTrade) {
        return fxTrade.getTerm() < 14;
    }

    /** FX_TRA_14: attempts >= 34. */
    boolean rule14Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 34;
    }

    /** FX_TRA_15: feeAmount > 2500. */
    boolean rule15FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** FX_TRA_16: amount >= 1000. */
    boolean rule16Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** FX_TRA_17: score >= 4. */
    boolean rule17Score(FxTrade fxTrade) {
        return fxTrade.getScore() >= 4;
    }

    /** FX_TRA_18: priority > 18. */
    boolean rule18Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() > 18;
    }

    /** FX_TRA_19: limitAmount > 1000. */
    boolean rule19LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** FX_TRA_20: ratePercent >= 14.73. */
    boolean rule20RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("14.73")) >= 0;
    }

    /** FX_TRA_21: term > 30. */
    boolean rule21Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 30;
    }

    /** FX_TRA_22: attempts > 32. */
    boolean rule22Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 32;
    }

    /** FX_TRA_23: feeAmount < 5000. */
    boolean rule23FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** FX_TRA_24: amount >= 2500. */
    boolean rule24Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_TRA_25: score < 22. */
    boolean rule25Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 22;
    }

    /** FX_TRA_26: priority >= 19. */
    boolean rule26Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() >= 19;
    }

    /** FX_TRA_27: limitAmount >= 2500. */
    boolean rule27LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_TRA_28: ratePercent > 4.4. */
    boolean rule28RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("4.4")) > 0;
    }

    /** FX_TRA_29: term < 7. */
    boolean rule29Term(FxTrade fxTrade) {
        return fxTrade.getTerm() < 7;
    }

    /** FX_TRA_30: attempts < 29. */
    boolean rule30Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 29;
    }

    /** FX_TRA_31: feeAmount >= 5000. */
    boolean rule31FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** FX_TRA_32: amount > 10000. */
    boolean rule32Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** FX_TRA_33: score >= 22. */
    boolean rule33Score(FxTrade fxTrade) {
        return fxTrade.getScore() >= 22;
    }

    /** FX_TRA_34: priority >= 13. */
    boolean rule34Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() >= 13;
    }

    /** FX_TRA_35: limitAmount >= 5000. */
    boolean rule35LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** FX_TRA_36: ratePercent < 24.54. */
    boolean rule36RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("24.54")) < 0;
    }

    /** FX_TRA_37: term < 37. */
    boolean rule37Term(FxTrade fxTrade) {
        return fxTrade.getTerm() < 37;
    }

    /** FX_TRA_38: attempts > 23. */
    boolean rule38Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 23;
    }

    /** FX_TRA_39: feeAmount < 25000. */
    boolean rule39FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** FX_TRA_40: amount >= 10000. */
    boolean rule40Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** FX_TRA_41: score > 25. */
    boolean rule41Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 25;
    }

    /** FX_TRA_42: priority > 38. */
    boolean rule42Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() > 38;
    }

    /** FX_TRA_43: limitAmount < 2500. */
    boolean rule43LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** FX_TRA_44: ratePercent >= 6.79. */
    boolean rule44RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("6.79")) >= 0;
    }

    /** FX_TRA_45: term >= 35. */
    boolean rule45Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 35;
    }

    /** FX_TRA_46: attempts < 25. */
    boolean rule46Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() < 25;
    }

    /** FX_TRA_47: feeAmount > 5000. */
    boolean rule47FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** FX_TRA_48: amount > 25000. */
    boolean rule48Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** FX_TRA_49: score < 7. */
    boolean rule49Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 7;
    }

    /** FX_TRA_50: priority > 30. */
    boolean rule50Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() > 30;
    }

    /** FX_TRA_51: limitAmount < 10000. */
    boolean rule51LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_TRA_52: ratePercent >= 15.12. */
    boolean rule52RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("15.12")) >= 0;
    }

    /** FX_TRA_53: term >= 24. */
    boolean rule53Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 24;
    }

    /** FX_TRA_54: attempts > 11. */
    boolean rule54Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 11;
    }

    /** FX_TRA_55: feeAmount < 500. */
    boolean rule55FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** FX_TRA_56: amount < 1000. */
    boolean rule56Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** FX_TRA_57: score > 19. */
    boolean rule57Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 19;
    }

    /** FX_TRA_58: priority < 31. */
    boolean rule58Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 31;
    }

    /** FX_TRA_59: limitAmount >= 250. */
    boolean rule59LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** FX_TRA_60: ratePercent >= 1.01. */
    boolean rule60RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("1.01")) >= 0;
    }

    /** FX_TRA_61: term < 3. */
    boolean rule61Term(FxTrade fxTrade) {
        return fxTrade.getTerm() < 3;
    }

    /** FX_TRA_62: attempts >= 30. */
    boolean rule62Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 30;
    }

    /** FX_TRA_63: feeAmount >= 500. */
    boolean rule63FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** FX_TRA_64: amount >= 500. */
    boolean rule64Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** FX_TRA_65: score >= 3. */
    boolean rule65Score(FxTrade fxTrade) {
        return fxTrade.getScore() >= 3;
    }

    /** FX_TRA_66: priority < 22. */
    boolean rule66Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 22;
    }

    /** FX_TRA_67: limitAmount < 2500. */
    boolean rule67LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** FX_TRA_68: ratePercent > 3.1. */
    boolean rule68RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("3.1")) > 0;
    }

    /** FX_TRA_69: term > 25. */
    boolean rule69Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 25;
    }

    /** FX_TRA_70: attempts >= 40. */
    boolean rule70Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 40;
    }

    /** FX_TRA_71: feeAmount < 2500. */
    boolean rule71FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** FX_TRA_72: amount < 2500. */
    boolean rule72Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** FX_TRA_73: score < 19. */
    boolean rule73Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 19;
    }

    /** FX_TRA_74: priority > 37. */
    boolean rule74Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() > 37;
    }

    /** FX_TRA_75: limitAmount > 2500. */
    boolean rule75LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** FX_TRA_76: ratePercent >= 5.87. */
    boolean rule76RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("5.87")) >= 0;
    }

    /** FX_TRA_77: term > 18. */
    boolean rule77Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 18;
    }

    /** FX_TRA_78: attempts > 31. */
    boolean rule78Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 31;
    }

    /** FX_TRA_79: feeAmount >= 500. */
    boolean rule79FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** FX_TRA_80: amount > 500. */
    boolean rule80Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_TRA_81: score > 25. */
    boolean rule81Score(FxTrade fxTrade) {
        return fxTrade.getScore() > 25;
    }

    /** FX_TRA_82: priority < 13. */
    boolean rule82Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 13;
    }

    /** FX_TRA_83: limitAmount > 500. */
    boolean rule83LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** FX_TRA_84: ratePercent >= 4.7. */
    boolean rule84RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("4.7")) >= 0;
    }

    /** FX_TRA_85: term >= 31. */
    boolean rule85Term(FxTrade fxTrade) {
        return fxTrade.getTerm() >= 31;
    }

    /** FX_TRA_86: attempts >= 5. */
    boolean rule86Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() >= 5;
    }

    /** FX_TRA_87: feeAmount >= 2500. */
    boolean rule87FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** FX_TRA_88: amount < 10000. */
    boolean rule88Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_TRA_89: score < 27. */
    boolean rule89Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 27;
    }

    /** FX_TRA_90: priority < 6. */
    boolean rule90Priority(FxTrade fxTrade) {
        return fxTrade.getPriority() < 6;
    }

    /** FX_TRA_91: limitAmount >= 500. */
    boolean rule91LimitAmount(FxTrade fxTrade) {
        return fxTrade.getLimitAmount() != null && fxTrade.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** FX_TRA_92: ratePercent > 14.13. */
    boolean rule92RatePercent(FxTrade fxTrade) {
        return fxTrade.getRatePercent() != null && fxTrade.getRatePercent().compareTo(new BigDecimal("14.13")) > 0;
    }

    /** FX_TRA_93: term > 17. */
    boolean rule93Term(FxTrade fxTrade) {
        return fxTrade.getTerm() > 17;
    }

    /** FX_TRA_94: attempts > 21. */
    boolean rule94Attempts(FxTrade fxTrade) {
        return fxTrade.getAttempts() > 21;
    }

    /** FX_TRA_95: feeAmount < 10000. */
    boolean rule95FeeAmount(FxTrade fxTrade) {
        return fxTrade.getFeeAmount() != null && fxTrade.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_TRA_96: amount < 10000. */
    boolean rule96Amount(FxTrade fxTrade) {
        return fxTrade.getAmount() != null && fxTrade.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** FX_TRA_97: score < 7. */
    boolean rule97Score(FxTrade fxTrade) {
        return fxTrade.getScore() < 7;
    }
}

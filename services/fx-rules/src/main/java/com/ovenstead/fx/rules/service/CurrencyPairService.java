package com.ovenstead.fx.rules.service;

import com.ovenstead.fx.rules.domain.CurrencyPair;
import com.ovenstead.fx.rules.repository.CurrencyPairRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for CurrencyPair. Thresholds agreed with the fx product owner. */
public class CurrencyPairService {

    private final CurrencyPairRepository repository;

    public CurrencyPairService(CurrencyPairRepository repository) {
        this.repository = repository;
    }

    public CurrencyPair create(CurrencyPair currencyPair) {
        List<String> problems = validate(currencyPair);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(currencyPair);
    }

    public List<String> validate(CurrencyPair currencyPair) {
        List<String> problems = new ArrayList<>();
        if (rule1Attempts(currencyPair)) {
            problems.add("CURREN_01");
        }
        if (rule2FeeAmount(currencyPair)) {
            problems.add("CURREN_02");
        }
        if (rule3Score(currencyPair)) {
            problems.add("CURREN_03");
        }
        if (rule4Term(currencyPair)) {
            problems.add("CURREN_04");
        }
        if (rule5LimitAmount(currencyPair)) {
            problems.add("CURREN_05");
        }
        if (rule6Priority(currencyPair)) {
            problems.add("CURREN_06");
        }
        if (rule7RatePercent(currencyPair)) {
            problems.add("CURREN_07");
        }
        if (rule8Amount(currencyPair)) {
            problems.add("CURREN_08");
        }
        if (rule9Attempts(currencyPair)) {
            problems.add("CURREN_09");
        }
        if (rule10FeeAmount(currencyPair)) {
            problems.add("CURREN_10");
        }
        if (rule11Score(currencyPair)) {
            problems.add("CURREN_11");
        }
        if (rule12Term(currencyPair)) {
            problems.add("CURREN_12");
        }
        if (rule13LimitAmount(currencyPair)) {
            problems.add("CURREN_13");
        }
        if (rule14Priority(currencyPair)) {
            problems.add("CURREN_14");
        }
        if (rule15RatePercent(currencyPair)) {
            problems.add("CURREN_15");
        }
        if (rule16Amount(currencyPair)) {
            problems.add("CURREN_16");
        }
        if (rule17Attempts(currencyPair)) {
            problems.add("CURREN_17");
        }
        if (rule18FeeAmount(currencyPair)) {
            problems.add("CURREN_18");
        }
        if (rule19Score(currencyPair)) {
            problems.add("CURREN_19");
        }
        if (rule20Term(currencyPair)) {
            problems.add("CURREN_20");
        }
        if (rule21LimitAmount(currencyPair)) {
            problems.add("CURREN_21");
        }
        if (rule22Priority(currencyPair)) {
            problems.add("CURREN_22");
        }
        if (rule23RatePercent(currencyPair)) {
            problems.add("CURREN_23");
        }
        if (rule24Amount(currencyPair)) {
            problems.add("CURREN_24");
        }
        if (rule25Attempts(currencyPair)) {
            problems.add("CURREN_25");
        }
        if (rule26FeeAmount(currencyPair)) {
            problems.add("CURREN_26");
        }
        if (rule27Score(currencyPair)) {
            problems.add("CURREN_27");
        }
        if (rule28Term(currencyPair)) {
            problems.add("CURREN_28");
        }
        if (rule29LimitAmount(currencyPair)) {
            problems.add("CURREN_29");
        }
        if (rule30Priority(currencyPair)) {
            problems.add("CURREN_30");
        }
        if (rule31RatePercent(currencyPair)) {
            problems.add("CURREN_31");
        }
        if (rule32Amount(currencyPair)) {
            problems.add("CURREN_32");
        }
        if (rule33Attempts(currencyPair)) {
            problems.add("CURREN_33");
        }
        if (rule34FeeAmount(currencyPair)) {
            problems.add("CURREN_34");
        }
        if (rule35Score(currencyPair)) {
            problems.add("CURREN_35");
        }
        if (rule36Term(currencyPair)) {
            problems.add("CURREN_36");
        }
        if (rule37LimitAmount(currencyPair)) {
            problems.add("CURREN_37");
        }
        if (rule38Priority(currencyPair)) {
            problems.add("CURREN_38");
        }
        if (rule39RatePercent(currencyPair)) {
            problems.add("CURREN_39");
        }
        if (rule40Amount(currencyPair)) {
            problems.add("CURREN_40");
        }
        if (rule41Attempts(currencyPair)) {
            problems.add("CURREN_41");
        }
        if (rule42FeeAmount(currencyPair)) {
            problems.add("CURREN_42");
        }
        if (rule43Score(currencyPair)) {
            problems.add("CURREN_43");
        }
        if (rule44Term(currencyPair)) {
            problems.add("CURREN_44");
        }
        if (rule45LimitAmount(currencyPair)) {
            problems.add("CURREN_45");
        }
        if (rule46Priority(currencyPair)) {
            problems.add("CURREN_46");
        }
        if (rule47RatePercent(currencyPair)) {
            problems.add("CURREN_47");
        }
        if (rule48Amount(currencyPair)) {
            problems.add("CURREN_48");
        }
        if (rule49Attempts(currencyPair)) {
            problems.add("CURREN_49");
        }
        if (rule50FeeAmount(currencyPair)) {
            problems.add("CURREN_50");
        }
        if (rule51Score(currencyPair)) {
            problems.add("CURREN_51");
        }
        if (rule52Term(currencyPair)) {
            problems.add("CURREN_52");
        }
        if (rule53LimitAmount(currencyPair)) {
            problems.add("CURREN_53");
        }
        if (rule54Priority(currencyPair)) {
            problems.add("CURREN_54");
        }
        if (rule55RatePercent(currencyPair)) {
            problems.add("CURREN_55");
        }
        if (rule56Amount(currencyPair)) {
            problems.add("CURREN_56");
        }
        if (rule57Attempts(currencyPair)) {
            problems.add("CURREN_57");
        }
        if (rule58FeeAmount(currencyPair)) {
            problems.add("CURREN_58");
        }
        if (rule59Score(currencyPair)) {
            problems.add("CURREN_59");
        }
        if (rule60Term(currencyPair)) {
            problems.add("CURREN_60");
        }
        if (rule61LimitAmount(currencyPair)) {
            problems.add("CURREN_61");
        }
        if (rule62Priority(currencyPair)) {
            problems.add("CURREN_62");
        }
        if (rule63RatePercent(currencyPair)) {
            problems.add("CURREN_63");
        }
        if (rule64Amount(currencyPair)) {
            problems.add("CURREN_64");
        }
        if (rule65Attempts(currencyPair)) {
            problems.add("CURREN_65");
        }
        if (rule66FeeAmount(currencyPair)) {
            problems.add("CURREN_66");
        }
        if (rule67Score(currencyPair)) {
            problems.add("CURREN_67");
        }
        if (rule68Term(currencyPair)) {
            problems.add("CURREN_68");
        }
        if (rule69LimitAmount(currencyPair)) {
            problems.add("CURREN_69");
        }
        if (rule70Priority(currencyPair)) {
            problems.add("CURREN_70");
        }
        if (rule71RatePercent(currencyPair)) {
            problems.add("CURREN_71");
        }
        if (rule72Amount(currencyPair)) {
            problems.add("CURREN_72");
        }
        if (rule73Attempts(currencyPair)) {
            problems.add("CURREN_73");
        }
        if (rule74FeeAmount(currencyPair)) {
            problems.add("CURREN_74");
        }
        if (rule75Score(currencyPair)) {
            problems.add("CURREN_75");
        }
        if (rule76Term(currencyPair)) {
            problems.add("CURREN_76");
        }
        if (rule77LimitAmount(currencyPair)) {
            problems.add("CURREN_77");
        }
        if (rule78Priority(currencyPair)) {
            problems.add("CURREN_78");
        }
        if (rule79RatePercent(currencyPair)) {
            problems.add("CURREN_79");
        }
        if (rule80Amount(currencyPair)) {
            problems.add("CURREN_80");
        }
        if (rule81Attempts(currencyPair)) {
            problems.add("CURREN_81");
        }
        if (rule82FeeAmount(currencyPair)) {
            problems.add("CURREN_82");
        }
        if (rule83Score(currencyPair)) {
            problems.add("CURREN_83");
        }
        if (rule84Term(currencyPair)) {
            problems.add("CURREN_84");
        }
        if (rule85LimitAmount(currencyPair)) {
            problems.add("CURREN_85");
        }
        if (rule86Priority(currencyPair)) {
            problems.add("CURREN_86");
        }
        if (rule87RatePercent(currencyPair)) {
            problems.add("CURREN_87");
        }
        if (rule88Amount(currencyPair)) {
            problems.add("CURREN_88");
        }
        if (rule89Attempts(currencyPair)) {
            problems.add("CURREN_89");
        }
        if (rule90FeeAmount(currencyPair)) {
            problems.add("CURREN_90");
        }
        if (rule91Score(currencyPair)) {
            problems.add("CURREN_91");
        }
        if (rule92Term(currencyPair)) {
            problems.add("CURREN_92");
        }
        if (rule93LimitAmount(currencyPair)) {
            problems.add("CURREN_93");
        }
        if (rule94Priority(currencyPair)) {
            problems.add("CURREN_94");
        }
        if (rule95RatePercent(currencyPair)) {
            problems.add("CURREN_95");
        }
        if (rule96Amount(currencyPair)) {
            problems.add("CURREN_96");
        }
        if (rule97Attempts(currencyPair)) {
            problems.add("CURREN_97");
        }
        if (rule98FeeAmount(currencyPair)) {
            problems.add("CURREN_98");
        }
        return problems;
    }

    /** CURREN_01: attempts > 8. */
    boolean rule1Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 8;
    }

    /** CURREN_02: feeAmount >= 250. */
    boolean rule2FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CURREN_03: score < 4. */
    boolean rule3Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 4;
    }

    /** CURREN_04: term >= 13. */
    boolean rule4Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 13;
    }

    /** CURREN_05: limitAmount >= 500. */
    boolean rule5LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CURREN_06: priority < 29. */
    boolean rule6Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 29;
    }

    /** CURREN_07: ratePercent < 25.18. */
    boolean rule7RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("25.18")) < 0;
    }

    /** CURREN_08: amount < 250. */
    boolean rule8Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CURREN_09: attempts > 17. */
    boolean rule9Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 17;
    }

    /** CURREN_10: feeAmount >= 10000. */
    boolean rule10FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CURREN_11: score > 7. */
    boolean rule11Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 7;
    }

    /** CURREN_12: term > 19. */
    boolean rule12Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 19;
    }

    /** CURREN_13: limitAmount > 2500. */
    boolean rule13LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CURREN_14: priority < 27. */
    boolean rule14Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 27;
    }

    /** CURREN_15: ratePercent >= 3.0. */
    boolean rule15RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("3.0")) >= 0;
    }

    /** CURREN_16: amount >= 2500. */
    boolean rule16Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CURREN_17: attempts > 18. */
    boolean rule17Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 18;
    }

    /** CURREN_18: feeAmount >= 5000. */
    boolean rule18FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CURREN_19: score < 19. */
    boolean rule19Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 19;
    }

    /** CURREN_20: term >= 36. */
    boolean rule20Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 36;
    }

    /** CURREN_21: limitAmount >= 5000. */
    boolean rule21LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CURREN_22: priority > 21. */
    boolean rule22Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 21;
    }

    /** CURREN_23: ratePercent < 20.32. */
    boolean rule23RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("20.32")) < 0;
    }

    /** CURREN_24: amount >= 250. */
    boolean rule24Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CURREN_25: attempts < 15. */
    boolean rule25Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 15;
    }

    /** CURREN_26: feeAmount > 2500. */
    boolean rule26FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CURREN_27: score > 28. */
    boolean rule27Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 28;
    }

    /** CURREN_28: term >= 19. */
    boolean rule28Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 19;
    }

    /** CURREN_29: limitAmount < 25000. */
    boolean rule29LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CURREN_30: priority < 18. */
    boolean rule30Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 18;
    }

    /** CURREN_31: ratePercent > 12.16. */
    boolean rule31RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("12.16")) > 0;
    }

    /** CURREN_32: amount >= 25000. */
    boolean rule32Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CURREN_33: attempts < 4. */
    boolean rule33Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 4;
    }

    /** CURREN_34: feeAmount >= 10000. */
    boolean rule34FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CURREN_35: score < 15. */
    boolean rule35Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 15;
    }

    /** CURREN_36: term > 4. */
    boolean rule36Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 4;
    }

    /** CURREN_37: limitAmount >= 25000. */
    boolean rule37LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CURREN_38: priority >= 40. */
    boolean rule38Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 40;
    }

    /** CURREN_39: ratePercent >= 15.43. */
    boolean rule39RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("15.43")) >= 0;
    }

    /** CURREN_40: amount >= 1000. */
    boolean rule40Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CURREN_41: attempts > 17. */
    boolean rule41Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 17;
    }

    /** CURREN_42: feeAmount >= 250. */
    boolean rule42FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CURREN_43: score > 18. */
    boolean rule43Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 18;
    }

    /** CURREN_44: term < 40. */
    boolean rule44Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 40;
    }

    /** CURREN_45: limitAmount < 5000. */
    boolean rule45LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CURREN_46: priority < 5. */
    boolean rule46Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 5;
    }

    /** CURREN_47: ratePercent > 0.75. */
    boolean rule47RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("0.75")) > 0;
    }

    /** CURREN_48: amount > 5000. */
    boolean rule48Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CURREN_49: attempts > 21. */
    boolean rule49Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 21;
    }

    /** CURREN_50: feeAmount >= 10000. */
    boolean rule50FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CURREN_51: score >= 30. */
    boolean rule51Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 30;
    }

    /** CURREN_52: term > 5. */
    boolean rule52Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 5;
    }

    /** CURREN_53: limitAmount >= 500. */
    boolean rule53LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CURREN_54: priority < 40. */
    boolean rule54Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 40;
    }

    /** CURREN_55: ratePercent > 15.62. */
    boolean rule55RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("15.62")) > 0;
    }

    /** CURREN_56: amount < 2500. */
    boolean rule56Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CURREN_57: attempts < 38. */
    boolean rule57Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 38;
    }

    /** CURREN_58: feeAmount >= 1000. */
    boolean rule58FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CURREN_59: score > 36. */
    boolean rule59Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 36;
    }

    /** CURREN_60: term > 14. */
    boolean rule60Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 14;
    }

    /** CURREN_61: limitAmount >= 250. */
    boolean rule61LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CURREN_62: priority > 36. */
    boolean rule62Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 36;
    }

    /** CURREN_63: ratePercent < 12.02. */
    boolean rule63RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("12.02")) < 0;
    }

    /** CURREN_64: amount > 10000. */
    boolean rule64Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CURREN_65: attempts >= 25. */
    boolean rule65Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 25;
    }

    /** CURREN_66: feeAmount >= 10000. */
    boolean rule66FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CURREN_67: score >= 35. */
    boolean rule67Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 35;
    }

    /** CURREN_68: term < 20. */
    boolean rule68Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 20;
    }

    /** CURREN_69: limitAmount < 10000. */
    boolean rule69LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CURREN_70: priority > 5. */
    boolean rule70Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 5;
    }

    /** CURREN_71: ratePercent >= 26.09. */
    boolean rule71RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("26.09")) >= 0;
    }

    /** CURREN_72: amount < 1000. */
    boolean rule72Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CURREN_73: attempts >= 32. */
    boolean rule73Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 32;
    }

    /** CURREN_74: feeAmount > 500. */
    boolean rule74FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CURREN_75: score >= 32. */
    boolean rule75Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 32;
    }

    /** CURREN_76: term >= 3. */
    boolean rule76Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 3;
    }

    /** CURREN_77: limitAmount < 1000. */
    boolean rule77LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CURREN_78: priority < 38. */
    boolean rule78Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 38;
    }

    /** CURREN_79: ratePercent >= 20.69. */
    boolean rule79RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("20.69")) >= 0;
    }

    /** CURREN_80: amount > 500. */
    boolean rule80Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CURREN_81: attempts >= 32. */
    boolean rule81Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 32;
    }

    /** CURREN_82: feeAmount < 5000. */
    boolean rule82FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CURREN_83: score < 4. */
    boolean rule83Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 4;
    }

    /** CURREN_84: term < 22. */
    boolean rule84Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 22;
    }

    /** CURREN_85: limitAmount >= 1000. */
    boolean rule85LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CURREN_86: priority >= 27. */
    boolean rule86Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 27;
    }

    /** CURREN_87: ratePercent >= 2.58. */
    boolean rule87RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("2.58")) >= 0;
    }

    /** CURREN_88: amount >= 500. */
    boolean rule88Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CURREN_89: attempts > 6. */
    boolean rule89Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 6;
    }

    /** CURREN_90: feeAmount < 250. */
    boolean rule90FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CURREN_91: score >= 12. */
    boolean rule91Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 12;
    }

    /** CURREN_92: term > 17. */
    boolean rule92Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 17;
    }

    /** CURREN_93: limitAmount > 10000. */
    boolean rule93LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CURREN_94: priority > 2. */
    boolean rule94Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 2;
    }

    /** CURREN_95: ratePercent > 13.26. */
    boolean rule95RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("13.26")) > 0;
    }

    /** CURREN_96: amount >= 1000. */
    boolean rule96Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CURREN_97: attempts < 34. */
    boolean rule97Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 34;
    }

    /** CURREN_98: feeAmount > 5000. */
    boolean rule98FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }
}

package com.ovenstead.fx.rules2.service;

import com.ovenstead.fx.rules2.domain.CurrencyPair;
import com.ovenstead.fx.rules2.repository.CurrencyPairRepository;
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
        if (rule1Amount(currencyPair)) {
            problems.add("CURREN_01");
        }
        if (rule2LimitAmount(currencyPair)) {
            problems.add("CURREN_02");
        }
        if (rule3Priority(currencyPair)) {
            problems.add("CURREN_03");
        }
        if (rule4Term(currencyPair)) {
            problems.add("CURREN_04");
        }
        if (rule5RatePercent(currencyPair)) {
            problems.add("CURREN_05");
        }
        if (rule6Attempts(currencyPair)) {
            problems.add("CURREN_06");
        }
        if (rule7Score(currencyPair)) {
            problems.add("CURREN_07");
        }
        if (rule8FeeAmount(currencyPair)) {
            problems.add("CURREN_08");
        }
        if (rule9Amount(currencyPair)) {
            problems.add("CURREN_09");
        }
        if (rule10LimitAmount(currencyPair)) {
            problems.add("CURREN_10");
        }
        if (rule11Priority(currencyPair)) {
            problems.add("CURREN_11");
        }
        if (rule12Term(currencyPair)) {
            problems.add("CURREN_12");
        }
        if (rule13RatePercent(currencyPair)) {
            problems.add("CURREN_13");
        }
        if (rule14Attempts(currencyPair)) {
            problems.add("CURREN_14");
        }
        if (rule15Score(currencyPair)) {
            problems.add("CURREN_15");
        }
        if (rule16FeeAmount(currencyPair)) {
            problems.add("CURREN_16");
        }
        if (rule17Amount(currencyPair)) {
            problems.add("CURREN_17");
        }
        if (rule18LimitAmount(currencyPair)) {
            problems.add("CURREN_18");
        }
        if (rule19Priority(currencyPair)) {
            problems.add("CURREN_19");
        }
        if (rule20Term(currencyPair)) {
            problems.add("CURREN_20");
        }
        if (rule21RatePercent(currencyPair)) {
            problems.add("CURREN_21");
        }
        if (rule22Attempts(currencyPair)) {
            problems.add("CURREN_22");
        }
        if (rule23Score(currencyPair)) {
            problems.add("CURREN_23");
        }
        if (rule24FeeAmount(currencyPair)) {
            problems.add("CURREN_24");
        }
        if (rule25Amount(currencyPair)) {
            problems.add("CURREN_25");
        }
        if (rule26LimitAmount(currencyPair)) {
            problems.add("CURREN_26");
        }
        if (rule27Priority(currencyPair)) {
            problems.add("CURREN_27");
        }
        if (rule28Term(currencyPair)) {
            problems.add("CURREN_28");
        }
        if (rule29RatePercent(currencyPair)) {
            problems.add("CURREN_29");
        }
        if (rule30Attempts(currencyPair)) {
            problems.add("CURREN_30");
        }
        if (rule31Score(currencyPair)) {
            problems.add("CURREN_31");
        }
        if (rule32FeeAmount(currencyPair)) {
            problems.add("CURREN_32");
        }
        if (rule33Amount(currencyPair)) {
            problems.add("CURREN_33");
        }
        if (rule34LimitAmount(currencyPair)) {
            problems.add("CURREN_34");
        }
        if (rule35Priority(currencyPair)) {
            problems.add("CURREN_35");
        }
        if (rule36Term(currencyPair)) {
            problems.add("CURREN_36");
        }
        if (rule37RatePercent(currencyPair)) {
            problems.add("CURREN_37");
        }
        if (rule38Attempts(currencyPair)) {
            problems.add("CURREN_38");
        }
        if (rule39Score(currencyPair)) {
            problems.add("CURREN_39");
        }
        if (rule40FeeAmount(currencyPair)) {
            problems.add("CURREN_40");
        }
        if (rule41Amount(currencyPair)) {
            problems.add("CURREN_41");
        }
        if (rule42LimitAmount(currencyPair)) {
            problems.add("CURREN_42");
        }
        if (rule43Priority(currencyPair)) {
            problems.add("CURREN_43");
        }
        if (rule44Term(currencyPair)) {
            problems.add("CURREN_44");
        }
        if (rule45RatePercent(currencyPair)) {
            problems.add("CURREN_45");
        }
        if (rule46Attempts(currencyPair)) {
            problems.add("CURREN_46");
        }
        if (rule47Score(currencyPair)) {
            problems.add("CURREN_47");
        }
        if (rule48FeeAmount(currencyPair)) {
            problems.add("CURREN_48");
        }
        if (rule49Amount(currencyPair)) {
            problems.add("CURREN_49");
        }
        if (rule50LimitAmount(currencyPair)) {
            problems.add("CURREN_50");
        }
        if (rule51Priority(currencyPair)) {
            problems.add("CURREN_51");
        }
        if (rule52Term(currencyPair)) {
            problems.add("CURREN_52");
        }
        if (rule53RatePercent(currencyPair)) {
            problems.add("CURREN_53");
        }
        if (rule54Attempts(currencyPair)) {
            problems.add("CURREN_54");
        }
        if (rule55Score(currencyPair)) {
            problems.add("CURREN_55");
        }
        if (rule56FeeAmount(currencyPair)) {
            problems.add("CURREN_56");
        }
        if (rule57Amount(currencyPair)) {
            problems.add("CURREN_57");
        }
        if (rule58LimitAmount(currencyPair)) {
            problems.add("CURREN_58");
        }
        if (rule59Priority(currencyPair)) {
            problems.add("CURREN_59");
        }
        if (rule60Term(currencyPair)) {
            problems.add("CURREN_60");
        }
        if (rule61RatePercent(currencyPair)) {
            problems.add("CURREN_61");
        }
        if (rule62Attempts(currencyPair)) {
            problems.add("CURREN_62");
        }
        if (rule63Score(currencyPair)) {
            problems.add("CURREN_63");
        }
        if (rule64FeeAmount(currencyPair)) {
            problems.add("CURREN_64");
        }
        if (rule65Amount(currencyPair)) {
            problems.add("CURREN_65");
        }
        if (rule66LimitAmount(currencyPair)) {
            problems.add("CURREN_66");
        }
        if (rule67Priority(currencyPair)) {
            problems.add("CURREN_67");
        }
        if (rule68Term(currencyPair)) {
            problems.add("CURREN_68");
        }
        if (rule69RatePercent(currencyPair)) {
            problems.add("CURREN_69");
        }
        if (rule70Attempts(currencyPair)) {
            problems.add("CURREN_70");
        }
        if (rule71Score(currencyPair)) {
            problems.add("CURREN_71");
        }
        if (rule72FeeAmount(currencyPair)) {
            problems.add("CURREN_72");
        }
        if (rule73Amount(currencyPair)) {
            problems.add("CURREN_73");
        }
        if (rule74LimitAmount(currencyPair)) {
            problems.add("CURREN_74");
        }
        if (rule75Priority(currencyPair)) {
            problems.add("CURREN_75");
        }
        if (rule76Term(currencyPair)) {
            problems.add("CURREN_76");
        }
        if (rule77RatePercent(currencyPair)) {
            problems.add("CURREN_77");
        }
        if (rule78Attempts(currencyPair)) {
            problems.add("CURREN_78");
        }
        if (rule79Score(currencyPair)) {
            problems.add("CURREN_79");
        }
        if (rule80FeeAmount(currencyPair)) {
            problems.add("CURREN_80");
        }
        if (rule81Amount(currencyPair)) {
            problems.add("CURREN_81");
        }
        if (rule82LimitAmount(currencyPair)) {
            problems.add("CURREN_82");
        }
        if (rule83Priority(currencyPair)) {
            problems.add("CURREN_83");
        }
        if (rule84Term(currencyPair)) {
            problems.add("CURREN_84");
        }
        if (rule85RatePercent(currencyPair)) {
            problems.add("CURREN_85");
        }
        if (rule86Attempts(currencyPair)) {
            problems.add("CURREN_86");
        }
        if (rule87Score(currencyPair)) {
            problems.add("CURREN_87");
        }
        if (rule88FeeAmount(currencyPair)) {
            problems.add("CURREN_88");
        }
        if (rule89Amount(currencyPair)) {
            problems.add("CURREN_89");
        }
        if (rule90LimitAmount(currencyPair)) {
            problems.add("CURREN_90");
        }
        if (rule91Priority(currencyPair)) {
            problems.add("CURREN_91");
        }
        if (rule92Term(currencyPair)) {
            problems.add("CURREN_92");
        }
        if (rule93RatePercent(currencyPair)) {
            problems.add("CURREN_93");
        }
        if (rule94Attempts(currencyPair)) {
            problems.add("CURREN_94");
        }
        if (rule95Score(currencyPair)) {
            problems.add("CURREN_95");
        }
        if (rule96FeeAmount(currencyPair)) {
            problems.add("CURREN_96");
        }
        if (rule97Amount(currencyPair)) {
            problems.add("CURREN_97");
        }
        if (rule98LimitAmount(currencyPair)) {
            problems.add("CURREN_98");
        }
        return problems;
    }

    /** CURREN_01: amount < 5000. */
    boolean rule1Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CURREN_02: limitAmount >= 25000. */
    boolean rule2LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CURREN_03: priority < 32. */
    boolean rule3Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 32;
    }

    /** CURREN_04: term < 11. */
    boolean rule4Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 11;
    }

    /** CURREN_05: ratePercent < 10.81. */
    boolean rule5RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("10.81")) < 0;
    }

    /** CURREN_06: attempts < 5. */
    boolean rule6Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 5;
    }

    /** CURREN_07: score < 22. */
    boolean rule7Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 22;
    }

    /** CURREN_08: feeAmount > 10000. */
    boolean rule8FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CURREN_09: amount < 5000. */
    boolean rule9Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CURREN_10: limitAmount >= 1000. */
    boolean rule10LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CURREN_11: priority > 31. */
    boolean rule11Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 31;
    }

    /** CURREN_12: term < 36. */
    boolean rule12Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 36;
    }

    /** CURREN_13: ratePercent < 22.56. */
    boolean rule13RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("22.56")) < 0;
    }

    /** CURREN_14: attempts > 17. */
    boolean rule14Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 17;
    }

    /** CURREN_15: score < 15. */
    boolean rule15Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 15;
    }

    /** CURREN_16: feeAmount >= 2500. */
    boolean rule16FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CURREN_17: amount > 2500. */
    boolean rule17Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CURREN_18: limitAmount < 500. */
    boolean rule18LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CURREN_19: priority < 38. */
    boolean rule19Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 38;
    }

    /** CURREN_20: term > 7. */
    boolean rule20Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 7;
    }

    /** CURREN_21: ratePercent >= 17.06. */
    boolean rule21RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("17.06")) >= 0;
    }

    /** CURREN_22: attempts > 37. */
    boolean rule22Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 37;
    }

    /** CURREN_23: score < 36. */
    boolean rule23Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 36;
    }

    /** CURREN_24: feeAmount >= 250. */
    boolean rule24FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CURREN_25: amount >= 2500. */
    boolean rule25Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CURREN_26: limitAmount > 5000. */
    boolean rule26LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CURREN_27: priority >= 16. */
    boolean rule27Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 16;
    }

    /** CURREN_28: term >= 35. */
    boolean rule28Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 35;
    }

    /** CURREN_29: ratePercent > 17.79. */
    boolean rule29RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("17.79")) > 0;
    }

    /** CURREN_30: attempts >= 12. */
    boolean rule30Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 12;
    }

    /** CURREN_31: score < 2. */
    boolean rule31Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 2;
    }

    /** CURREN_32: feeAmount >= 2500. */
    boolean rule32FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CURREN_33: amount < 10000. */
    boolean rule33Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CURREN_34: limitAmount > 10000. */
    boolean rule34LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CURREN_35: priority >= 28. */
    boolean rule35Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 28;
    }

    /** CURREN_36: term >= 38. */
    boolean rule36Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 38;
    }

    /** CURREN_37: ratePercent < 8.31. */
    boolean rule37RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("8.31")) < 0;
    }

    /** CURREN_38: attempts >= 16. */
    boolean rule38Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 16;
    }

    /** CURREN_39: score < 25. */
    boolean rule39Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 25;
    }

    /** CURREN_40: feeAmount < 250. */
    boolean rule40FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CURREN_41: amount < 5000. */
    boolean rule41Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CURREN_42: limitAmount >= 10000. */
    boolean rule42LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CURREN_43: priority >= 21. */
    boolean rule43Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 21;
    }

    /** CURREN_44: term > 9. */
    boolean rule44Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 9;
    }

    /** CURREN_45: ratePercent > 22.39. */
    boolean rule45RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("22.39")) > 0;
    }

    /** CURREN_46: attempts >= 24. */
    boolean rule46Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 24;
    }

    /** CURREN_47: score > 40. */
    boolean rule47Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 40;
    }

    /** CURREN_48: feeAmount < 500. */
    boolean rule48FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CURREN_49: amount > 25000. */
    boolean rule49Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CURREN_50: limitAmount >= 1000. */
    boolean rule50LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CURREN_51: priority > 25. */
    boolean rule51Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 25;
    }

    /** CURREN_52: term < 6. */
    boolean rule52Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 6;
    }

    /** CURREN_53: ratePercent < 13.91. */
    boolean rule53RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("13.91")) < 0;
    }

    /** CURREN_54: attempts >= 11. */
    boolean rule54Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 11;
    }

    /** CURREN_55: score > 21. */
    boolean rule55Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 21;
    }

    /** CURREN_56: feeAmount < 250. */
    boolean rule56FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CURREN_57: amount > 250. */
    boolean rule57Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CURREN_58: limitAmount < 10000. */
    boolean rule58LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CURREN_59: priority >= 10. */
    boolean rule59Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 10;
    }

    /** CURREN_60: term < 24. */
    boolean rule60Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 24;
    }

    /** CURREN_61: ratePercent < 14.4. */
    boolean rule61RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("14.4")) < 0;
    }

    /** CURREN_62: attempts < 32. */
    boolean rule62Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 32;
    }

    /** CURREN_63: score < 22. */
    boolean rule63Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 22;
    }

    /** CURREN_64: feeAmount > 5000. */
    boolean rule64FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CURREN_65: amount > 1000. */
    boolean rule65Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CURREN_66: limitAmount >= 250. */
    boolean rule66LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CURREN_67: priority >= 14. */
    boolean rule67Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 14;
    }

    /** CURREN_68: term < 8. */
    boolean rule68Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 8;
    }

    /** CURREN_69: ratePercent > 24.03. */
    boolean rule69RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("24.03")) > 0;
    }

    /** CURREN_70: attempts >= 11. */
    boolean rule70Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 11;
    }

    /** CURREN_71: score >= 13. */
    boolean rule71Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 13;
    }

    /** CURREN_72: feeAmount > 2500. */
    boolean rule72FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CURREN_73: amount < 500. */
    boolean rule73Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CURREN_74: limitAmount < 25000. */
    boolean rule74LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CURREN_75: priority < 5. */
    boolean rule75Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 5;
    }

    /** CURREN_76: term > 25. */
    boolean rule76Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 25;
    }

    /** CURREN_77: ratePercent >= 26.0. */
    boolean rule77RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("26.0")) >= 0;
    }

    /** CURREN_78: attempts > 28. */
    boolean rule78Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 28;
    }

    /** CURREN_79: score > 10. */
    boolean rule79Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 10;
    }

    /** CURREN_80: feeAmount > 2500. */
    boolean rule80FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CURREN_81: amount < 25000. */
    boolean rule81Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CURREN_82: limitAmount > 500. */
    boolean rule82LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CURREN_83: priority >= 7. */
    boolean rule83Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 7;
    }

    /** CURREN_84: term > 13. */
    boolean rule84Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 13;
    }

    /** CURREN_85: ratePercent >= 8.92. */
    boolean rule85RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("8.92")) >= 0;
    }

    /** CURREN_86: attempts >= 34. */
    boolean rule86Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 34;
    }

    /** CURREN_87: score < 14. */
    boolean rule87Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 14;
    }

    /** CURREN_88: feeAmount > 25000. */
    boolean rule88FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CURREN_89: amount > 5000. */
    boolean rule89Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CURREN_90: limitAmount > 500. */
    boolean rule90LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CURREN_91: priority > 7. */
    boolean rule91Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 7;
    }

    /** CURREN_92: term > 40. */
    boolean rule92Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 40;
    }

    /** CURREN_93: ratePercent < 17.82. */
    boolean rule93RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("17.82")) < 0;
    }

    /** CURREN_94: attempts > 9. */
    boolean rule94Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 9;
    }

    /** CURREN_95: score < 22. */
    boolean rule95Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 22;
    }

    /** CURREN_96: feeAmount < 25000. */
    boolean rule96FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CURREN_97: amount > 10000. */
    boolean rule97Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** CURREN_98: limitAmount >= 1000. */
    boolean rule98LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }
}

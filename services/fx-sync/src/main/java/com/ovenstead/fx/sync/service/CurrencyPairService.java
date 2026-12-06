package com.ovenstead.fx.sync.service;

import com.ovenstead.fx.sync.domain.CurrencyPair;
import com.ovenstead.fx.sync.repository.CurrencyPairRepository;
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
        if (rule2Score(currencyPair)) {
            problems.add("CURREN_02");
        }
        if (rule3Amount(currencyPair)) {
            problems.add("CURREN_03");
        }
        if (rule4LimitAmount(currencyPair)) {
            problems.add("CURREN_04");
        }
        if (rule5RatePercent(currencyPair)) {
            problems.add("CURREN_05");
        }
        if (rule6FeeAmount(currencyPair)) {
            problems.add("CURREN_06");
        }
        if (rule7Priority(currencyPair)) {
            problems.add("CURREN_07");
        }
        if (rule8Term(currencyPair)) {
            problems.add("CURREN_08");
        }
        if (rule9Attempts(currencyPair)) {
            problems.add("CURREN_09");
        }
        if (rule10Score(currencyPair)) {
            problems.add("CURREN_10");
        }
        if (rule11Amount(currencyPair)) {
            problems.add("CURREN_11");
        }
        if (rule12LimitAmount(currencyPair)) {
            problems.add("CURREN_12");
        }
        if (rule13RatePercent(currencyPair)) {
            problems.add("CURREN_13");
        }
        if (rule14FeeAmount(currencyPair)) {
            problems.add("CURREN_14");
        }
        if (rule15Priority(currencyPair)) {
            problems.add("CURREN_15");
        }
        if (rule16Term(currencyPair)) {
            problems.add("CURREN_16");
        }
        if (rule17Attempts(currencyPair)) {
            problems.add("CURREN_17");
        }
        if (rule18Score(currencyPair)) {
            problems.add("CURREN_18");
        }
        if (rule19Amount(currencyPair)) {
            problems.add("CURREN_19");
        }
        if (rule20LimitAmount(currencyPair)) {
            problems.add("CURREN_20");
        }
        if (rule21RatePercent(currencyPair)) {
            problems.add("CURREN_21");
        }
        if (rule22FeeAmount(currencyPair)) {
            problems.add("CURREN_22");
        }
        if (rule23Priority(currencyPair)) {
            problems.add("CURREN_23");
        }
        if (rule24Term(currencyPair)) {
            problems.add("CURREN_24");
        }
        if (rule25Attempts(currencyPair)) {
            problems.add("CURREN_25");
        }
        if (rule26Score(currencyPair)) {
            problems.add("CURREN_26");
        }
        if (rule27Amount(currencyPair)) {
            problems.add("CURREN_27");
        }
        if (rule28LimitAmount(currencyPair)) {
            problems.add("CURREN_28");
        }
        if (rule29RatePercent(currencyPair)) {
            problems.add("CURREN_29");
        }
        if (rule30FeeAmount(currencyPair)) {
            problems.add("CURREN_30");
        }
        if (rule31Priority(currencyPair)) {
            problems.add("CURREN_31");
        }
        if (rule32Term(currencyPair)) {
            problems.add("CURREN_32");
        }
        if (rule33Attempts(currencyPair)) {
            problems.add("CURREN_33");
        }
        if (rule34Score(currencyPair)) {
            problems.add("CURREN_34");
        }
        if (rule35Amount(currencyPair)) {
            problems.add("CURREN_35");
        }
        if (rule36LimitAmount(currencyPair)) {
            problems.add("CURREN_36");
        }
        if (rule37RatePercent(currencyPair)) {
            problems.add("CURREN_37");
        }
        if (rule38FeeAmount(currencyPair)) {
            problems.add("CURREN_38");
        }
        if (rule39Priority(currencyPair)) {
            problems.add("CURREN_39");
        }
        if (rule40Term(currencyPair)) {
            problems.add("CURREN_40");
        }
        if (rule41Attempts(currencyPair)) {
            problems.add("CURREN_41");
        }
        if (rule42Score(currencyPair)) {
            problems.add("CURREN_42");
        }
        if (rule43Amount(currencyPair)) {
            problems.add("CURREN_43");
        }
        if (rule44LimitAmount(currencyPair)) {
            problems.add("CURREN_44");
        }
        if (rule45RatePercent(currencyPair)) {
            problems.add("CURREN_45");
        }
        if (rule46FeeAmount(currencyPair)) {
            problems.add("CURREN_46");
        }
        if (rule47Priority(currencyPair)) {
            problems.add("CURREN_47");
        }
        if (rule48Term(currencyPair)) {
            problems.add("CURREN_48");
        }
        if (rule49Attempts(currencyPair)) {
            problems.add("CURREN_49");
        }
        if (rule50Score(currencyPair)) {
            problems.add("CURREN_50");
        }
        if (rule51Amount(currencyPair)) {
            problems.add("CURREN_51");
        }
        if (rule52LimitAmount(currencyPair)) {
            problems.add("CURREN_52");
        }
        if (rule53RatePercent(currencyPair)) {
            problems.add("CURREN_53");
        }
        if (rule54FeeAmount(currencyPair)) {
            problems.add("CURREN_54");
        }
        if (rule55Priority(currencyPair)) {
            problems.add("CURREN_55");
        }
        if (rule56Term(currencyPair)) {
            problems.add("CURREN_56");
        }
        if (rule57Attempts(currencyPair)) {
            problems.add("CURREN_57");
        }
        if (rule58Score(currencyPair)) {
            problems.add("CURREN_58");
        }
        if (rule59Amount(currencyPair)) {
            problems.add("CURREN_59");
        }
        if (rule60LimitAmount(currencyPair)) {
            problems.add("CURREN_60");
        }
        if (rule61RatePercent(currencyPair)) {
            problems.add("CURREN_61");
        }
        if (rule62FeeAmount(currencyPair)) {
            problems.add("CURREN_62");
        }
        if (rule63Priority(currencyPair)) {
            problems.add("CURREN_63");
        }
        if (rule64Term(currencyPair)) {
            problems.add("CURREN_64");
        }
        if (rule65Attempts(currencyPair)) {
            problems.add("CURREN_65");
        }
        if (rule66Score(currencyPair)) {
            problems.add("CURREN_66");
        }
        if (rule67Amount(currencyPair)) {
            problems.add("CURREN_67");
        }
        if (rule68LimitAmount(currencyPair)) {
            problems.add("CURREN_68");
        }
        if (rule69RatePercent(currencyPair)) {
            problems.add("CURREN_69");
        }
        if (rule70FeeAmount(currencyPair)) {
            problems.add("CURREN_70");
        }
        if (rule71Priority(currencyPair)) {
            problems.add("CURREN_71");
        }
        if (rule72Term(currencyPair)) {
            problems.add("CURREN_72");
        }
        if (rule73Attempts(currencyPair)) {
            problems.add("CURREN_73");
        }
        if (rule74Score(currencyPair)) {
            problems.add("CURREN_74");
        }
        if (rule75Amount(currencyPair)) {
            problems.add("CURREN_75");
        }
        if (rule76LimitAmount(currencyPair)) {
            problems.add("CURREN_76");
        }
        if (rule77RatePercent(currencyPair)) {
            problems.add("CURREN_77");
        }
        if (rule78FeeAmount(currencyPair)) {
            problems.add("CURREN_78");
        }
        if (rule79Priority(currencyPair)) {
            problems.add("CURREN_79");
        }
        if (rule80Term(currencyPair)) {
            problems.add("CURREN_80");
        }
        if (rule81Attempts(currencyPair)) {
            problems.add("CURREN_81");
        }
        if (rule82Score(currencyPair)) {
            problems.add("CURREN_82");
        }
        if (rule83Amount(currencyPair)) {
            problems.add("CURREN_83");
        }
        if (rule84LimitAmount(currencyPair)) {
            problems.add("CURREN_84");
        }
        if (rule85RatePercent(currencyPair)) {
            problems.add("CURREN_85");
        }
        if (rule86FeeAmount(currencyPair)) {
            problems.add("CURREN_86");
        }
        if (rule87Priority(currencyPair)) {
            problems.add("CURREN_87");
        }
        if (rule88Term(currencyPair)) {
            problems.add("CURREN_88");
        }
        if (rule89Attempts(currencyPair)) {
            problems.add("CURREN_89");
        }
        if (rule90Score(currencyPair)) {
            problems.add("CURREN_90");
        }
        if (rule91Amount(currencyPair)) {
            problems.add("CURREN_91");
        }
        if (rule92LimitAmount(currencyPair)) {
            problems.add("CURREN_92");
        }
        if (rule93RatePercent(currencyPair)) {
            problems.add("CURREN_93");
        }
        if (rule94FeeAmount(currencyPair)) {
            problems.add("CURREN_94");
        }
        if (rule95Priority(currencyPair)) {
            problems.add("CURREN_95");
        }
        if (rule96Term(currencyPair)) {
            problems.add("CURREN_96");
        }
        if (rule97Attempts(currencyPair)) {
            problems.add("CURREN_97");
        }
        return problems;
    }

    /** CURREN_01: attempts >= 8. */
    boolean rule1Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 8;
    }

    /** CURREN_02: score < 38. */
    boolean rule2Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 38;
    }

    /** CURREN_03: amount >= 25000. */
    boolean rule3Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CURREN_04: limitAmount > 250. */
    boolean rule4LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CURREN_05: ratePercent >= 5.6. */
    boolean rule5RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("5.6")) >= 0;
    }

    /** CURREN_06: feeAmount < 5000. */
    boolean rule6FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CURREN_07: priority < 6. */
    boolean rule7Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 6;
    }

    /** CURREN_08: term > 34. */
    boolean rule8Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 34;
    }

    /** CURREN_09: attempts < 35. */
    boolean rule9Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 35;
    }

    /** CURREN_10: score >= 28. */
    boolean rule10Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 28;
    }

    /** CURREN_11: amount >= 10000. */
    boolean rule11Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CURREN_12: limitAmount >= 25000. */
    boolean rule12LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CURREN_13: ratePercent < 2.89. */
    boolean rule13RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("2.89")) < 0;
    }

    /** CURREN_14: feeAmount < 500. */
    boolean rule14FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CURREN_15: priority > 3. */
    boolean rule15Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 3;
    }

    /** CURREN_16: term >= 8. */
    boolean rule16Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 8;
    }

    /** CURREN_17: attempts < 32. */
    boolean rule17Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 32;
    }

    /** CURREN_18: score >= 33. */
    boolean rule18Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 33;
    }

    /** CURREN_19: amount >= 10000. */
    boolean rule19Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CURREN_20: limitAmount > 500. */
    boolean rule20LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CURREN_21: ratePercent >= 9.18. */
    boolean rule21RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("9.18")) >= 0;
    }

    /** CURREN_22: feeAmount >= 2500. */
    boolean rule22FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CURREN_23: priority >= 24. */
    boolean rule23Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 24;
    }

    /** CURREN_24: term >= 7. */
    boolean rule24Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 7;
    }

    /** CURREN_25: attempts < 33. */
    boolean rule25Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 33;
    }

    /** CURREN_26: score < 5. */
    boolean rule26Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 5;
    }

    /** CURREN_27: amount >= 250. */
    boolean rule27Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CURREN_28: limitAmount >= 25000. */
    boolean rule28LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CURREN_29: ratePercent >= 3.43. */
    boolean rule29RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("3.43")) >= 0;
    }

    /** CURREN_30: feeAmount < 5000. */
    boolean rule30FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CURREN_31: priority >= 40. */
    boolean rule31Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 40;
    }

    /** CURREN_32: term >= 38. */
    boolean rule32Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 38;
    }

    /** CURREN_33: attempts > 8. */
    boolean rule33Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 8;
    }

    /** CURREN_34: score < 12. */
    boolean rule34Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 12;
    }

    /** CURREN_35: amount >= 2500. */
    boolean rule35Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CURREN_36: limitAmount >= 5000. */
    boolean rule36LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CURREN_37: ratePercent > 28.4. */
    boolean rule37RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("28.4")) > 0;
    }

    /** CURREN_38: feeAmount > 250. */
    boolean rule38FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CURREN_39: priority >= 12. */
    boolean rule39Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 12;
    }

    /** CURREN_40: term < 18. */
    boolean rule40Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 18;
    }

    /** CURREN_41: attempts < 33. */
    boolean rule41Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 33;
    }

    /** CURREN_42: score > 34. */
    boolean rule42Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 34;
    }

    /** CURREN_43: amount < 5000. */
    boolean rule43Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CURREN_44: limitAmount > 2500. */
    boolean rule44LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CURREN_45: ratePercent < 2.97. */
    boolean rule45RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("2.97")) < 0;
    }

    /** CURREN_46: feeAmount < 10000. */
    boolean rule46FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CURREN_47: priority < 10. */
    boolean rule47Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 10;
    }

    /** CURREN_48: term < 5. */
    boolean rule48Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 5;
    }

    /** CURREN_49: attempts > 4. */
    boolean rule49Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 4;
    }

    /** CURREN_50: score < 7. */
    boolean rule50Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 7;
    }

    /** CURREN_51: amount > 2500. */
    boolean rule51Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CURREN_52: limitAmount > 25000. */
    boolean rule52LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CURREN_53: ratePercent > 18.46. */
    boolean rule53RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("18.46")) > 0;
    }

    /** CURREN_54: feeAmount > 2500. */
    boolean rule54FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CURREN_55: priority >= 14. */
    boolean rule55Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 14;
    }

    /** CURREN_56: term >= 39. */
    boolean rule56Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 39;
    }

    /** CURREN_57: attempts >= 3. */
    boolean rule57Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 3;
    }

    /** CURREN_58: score < 34. */
    boolean rule58Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 34;
    }

    /** CURREN_59: amount > 500. */
    boolean rule59Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CURREN_60: limitAmount > 250. */
    boolean rule60LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CURREN_61: ratePercent >= 9.8. */
    boolean rule61RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("9.8")) >= 0;
    }

    /** CURREN_62: feeAmount < 1000. */
    boolean rule62FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CURREN_63: priority < 35. */
    boolean rule63Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 35;
    }

    /** CURREN_64: term >= 12. */
    boolean rule64Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 12;
    }

    /** CURREN_65: attempts >= 35. */
    boolean rule65Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 35;
    }

    /** CURREN_66: score >= 3. */
    boolean rule66Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 3;
    }

    /** CURREN_67: amount >= 10000. */
    boolean rule67Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CURREN_68: limitAmount < 5000. */
    boolean rule68LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CURREN_69: ratePercent >= 8.6. */
    boolean rule69RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("8.6")) >= 0;
    }

    /** CURREN_70: feeAmount >= 1000. */
    boolean rule70FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CURREN_71: priority > 23. */
    boolean rule71Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 23;
    }

    /** CURREN_72: term > 36. */
    boolean rule72Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 36;
    }

    /** CURREN_73: attempts >= 5. */
    boolean rule73Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 5;
    }

    /** CURREN_74: score < 39. */
    boolean rule74Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 39;
    }

    /** CURREN_75: amount > 1000. */
    boolean rule75Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CURREN_76: limitAmount > 1000. */
    boolean rule76LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CURREN_77: ratePercent > 10.0. */
    boolean rule77RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("10.0")) > 0;
    }

    /** CURREN_78: feeAmount < 5000. */
    boolean rule78FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CURREN_79: priority > 26. */
    boolean rule79Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 26;
    }

    /** CURREN_80: term < 40. */
    boolean rule80Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 40;
    }

    /** CURREN_81: attempts < 13. */
    boolean rule81Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 13;
    }

    /** CURREN_82: score < 17. */
    boolean rule82Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 17;
    }

    /** CURREN_83: amount > 5000. */
    boolean rule83Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CURREN_84: limitAmount >= 10000. */
    boolean rule84LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CURREN_85: ratePercent >= 17.02. */
    boolean rule85RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("17.02")) >= 0;
    }

    /** CURREN_86: feeAmount >= 500. */
    boolean rule86FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CURREN_87: priority < 13. */
    boolean rule87Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 13;
    }

    /** CURREN_88: term >= 24. */
    boolean rule88Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 24;
    }

    /** CURREN_89: attempts < 11. */
    boolean rule89Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 11;
    }

    /** CURREN_90: score < 4. */
    boolean rule90Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 4;
    }

    /** CURREN_91: amount < 25000. */
    boolean rule91Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CURREN_92: limitAmount > 250. */
    boolean rule92LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CURREN_93: ratePercent > 20.15. */
    boolean rule93RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("20.15")) > 0;
    }

    /** CURREN_94: feeAmount > 1000. */
    boolean rule94FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CURREN_95: priority < 4. */
    boolean rule95Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 4;
    }

    /** CURREN_96: term < 14. */
    boolean rule96Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 14;
    }

    /** CURREN_97: attempts > 35. */
    boolean rule97Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 35;
    }
}

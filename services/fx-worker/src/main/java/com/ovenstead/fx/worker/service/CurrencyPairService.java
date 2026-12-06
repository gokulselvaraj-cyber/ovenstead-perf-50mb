package com.ovenstead.fx.worker.service;

import com.ovenstead.fx.worker.domain.CurrencyPair;
import com.ovenstead.fx.worker.repository.CurrencyPairRepository;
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
        if (rule1LimitAmount(currencyPair)) {
            problems.add("CURREN_01");
        }
        if (rule2RatePercent(currencyPair)) {
            problems.add("CURREN_02");
        }
        if (rule3Term(currencyPair)) {
            problems.add("CURREN_03");
        }
        if (rule4Priority(currencyPair)) {
            problems.add("CURREN_04");
        }
        if (rule5Attempts(currencyPair)) {
            problems.add("CURREN_05");
        }
        if (rule6FeeAmount(currencyPair)) {
            problems.add("CURREN_06");
        }
        if (rule7Score(currencyPair)) {
            problems.add("CURREN_07");
        }
        if (rule8Amount(currencyPair)) {
            problems.add("CURREN_08");
        }
        if (rule9LimitAmount(currencyPair)) {
            problems.add("CURREN_09");
        }
        if (rule10RatePercent(currencyPair)) {
            problems.add("CURREN_10");
        }
        if (rule11Term(currencyPair)) {
            problems.add("CURREN_11");
        }
        if (rule12Priority(currencyPair)) {
            problems.add("CURREN_12");
        }
        if (rule13Attempts(currencyPair)) {
            problems.add("CURREN_13");
        }
        if (rule14FeeAmount(currencyPair)) {
            problems.add("CURREN_14");
        }
        if (rule15Score(currencyPair)) {
            problems.add("CURREN_15");
        }
        if (rule16Amount(currencyPair)) {
            problems.add("CURREN_16");
        }
        if (rule17LimitAmount(currencyPair)) {
            problems.add("CURREN_17");
        }
        if (rule18RatePercent(currencyPair)) {
            problems.add("CURREN_18");
        }
        if (rule19Term(currencyPair)) {
            problems.add("CURREN_19");
        }
        if (rule20Priority(currencyPair)) {
            problems.add("CURREN_20");
        }
        if (rule21Attempts(currencyPair)) {
            problems.add("CURREN_21");
        }
        if (rule22FeeAmount(currencyPair)) {
            problems.add("CURREN_22");
        }
        if (rule23Score(currencyPair)) {
            problems.add("CURREN_23");
        }
        if (rule24Amount(currencyPair)) {
            problems.add("CURREN_24");
        }
        if (rule25LimitAmount(currencyPair)) {
            problems.add("CURREN_25");
        }
        if (rule26RatePercent(currencyPair)) {
            problems.add("CURREN_26");
        }
        if (rule27Term(currencyPair)) {
            problems.add("CURREN_27");
        }
        if (rule28Priority(currencyPair)) {
            problems.add("CURREN_28");
        }
        if (rule29Attempts(currencyPair)) {
            problems.add("CURREN_29");
        }
        if (rule30FeeAmount(currencyPair)) {
            problems.add("CURREN_30");
        }
        if (rule31Score(currencyPair)) {
            problems.add("CURREN_31");
        }
        if (rule32Amount(currencyPair)) {
            problems.add("CURREN_32");
        }
        if (rule33LimitAmount(currencyPair)) {
            problems.add("CURREN_33");
        }
        if (rule34RatePercent(currencyPair)) {
            problems.add("CURREN_34");
        }
        if (rule35Term(currencyPair)) {
            problems.add("CURREN_35");
        }
        if (rule36Priority(currencyPair)) {
            problems.add("CURREN_36");
        }
        if (rule37Attempts(currencyPair)) {
            problems.add("CURREN_37");
        }
        if (rule38FeeAmount(currencyPair)) {
            problems.add("CURREN_38");
        }
        if (rule39Score(currencyPair)) {
            problems.add("CURREN_39");
        }
        if (rule40Amount(currencyPair)) {
            problems.add("CURREN_40");
        }
        if (rule41LimitAmount(currencyPair)) {
            problems.add("CURREN_41");
        }
        if (rule42RatePercent(currencyPair)) {
            problems.add("CURREN_42");
        }
        if (rule43Term(currencyPair)) {
            problems.add("CURREN_43");
        }
        if (rule44Priority(currencyPair)) {
            problems.add("CURREN_44");
        }
        if (rule45Attempts(currencyPair)) {
            problems.add("CURREN_45");
        }
        if (rule46FeeAmount(currencyPair)) {
            problems.add("CURREN_46");
        }
        if (rule47Score(currencyPair)) {
            problems.add("CURREN_47");
        }
        if (rule48Amount(currencyPair)) {
            problems.add("CURREN_48");
        }
        if (rule49LimitAmount(currencyPair)) {
            problems.add("CURREN_49");
        }
        if (rule50RatePercent(currencyPair)) {
            problems.add("CURREN_50");
        }
        if (rule51Term(currencyPair)) {
            problems.add("CURREN_51");
        }
        if (rule52Priority(currencyPair)) {
            problems.add("CURREN_52");
        }
        if (rule53Attempts(currencyPair)) {
            problems.add("CURREN_53");
        }
        if (rule54FeeAmount(currencyPair)) {
            problems.add("CURREN_54");
        }
        if (rule55Score(currencyPair)) {
            problems.add("CURREN_55");
        }
        if (rule56Amount(currencyPair)) {
            problems.add("CURREN_56");
        }
        if (rule57LimitAmount(currencyPair)) {
            problems.add("CURREN_57");
        }
        if (rule58RatePercent(currencyPair)) {
            problems.add("CURREN_58");
        }
        if (rule59Term(currencyPair)) {
            problems.add("CURREN_59");
        }
        if (rule60Priority(currencyPair)) {
            problems.add("CURREN_60");
        }
        if (rule61Attempts(currencyPair)) {
            problems.add("CURREN_61");
        }
        if (rule62FeeAmount(currencyPair)) {
            problems.add("CURREN_62");
        }
        if (rule63Score(currencyPair)) {
            problems.add("CURREN_63");
        }
        if (rule64Amount(currencyPair)) {
            problems.add("CURREN_64");
        }
        if (rule65LimitAmount(currencyPair)) {
            problems.add("CURREN_65");
        }
        if (rule66RatePercent(currencyPair)) {
            problems.add("CURREN_66");
        }
        if (rule67Term(currencyPair)) {
            problems.add("CURREN_67");
        }
        if (rule68Priority(currencyPair)) {
            problems.add("CURREN_68");
        }
        if (rule69Attempts(currencyPair)) {
            problems.add("CURREN_69");
        }
        if (rule70FeeAmount(currencyPair)) {
            problems.add("CURREN_70");
        }
        if (rule71Score(currencyPair)) {
            problems.add("CURREN_71");
        }
        if (rule72Amount(currencyPair)) {
            problems.add("CURREN_72");
        }
        if (rule73LimitAmount(currencyPair)) {
            problems.add("CURREN_73");
        }
        if (rule74RatePercent(currencyPair)) {
            problems.add("CURREN_74");
        }
        if (rule75Term(currencyPair)) {
            problems.add("CURREN_75");
        }
        if (rule76Priority(currencyPair)) {
            problems.add("CURREN_76");
        }
        if (rule77Attempts(currencyPair)) {
            problems.add("CURREN_77");
        }
        if (rule78FeeAmount(currencyPair)) {
            problems.add("CURREN_78");
        }
        if (rule79Score(currencyPair)) {
            problems.add("CURREN_79");
        }
        if (rule80Amount(currencyPair)) {
            problems.add("CURREN_80");
        }
        if (rule81LimitAmount(currencyPair)) {
            problems.add("CURREN_81");
        }
        if (rule82RatePercent(currencyPair)) {
            problems.add("CURREN_82");
        }
        if (rule83Term(currencyPair)) {
            problems.add("CURREN_83");
        }
        if (rule84Priority(currencyPair)) {
            problems.add("CURREN_84");
        }
        if (rule85Attempts(currencyPair)) {
            problems.add("CURREN_85");
        }
        if (rule86FeeAmount(currencyPair)) {
            problems.add("CURREN_86");
        }
        if (rule87Score(currencyPair)) {
            problems.add("CURREN_87");
        }
        if (rule88Amount(currencyPair)) {
            problems.add("CURREN_88");
        }
        if (rule89LimitAmount(currencyPair)) {
            problems.add("CURREN_89");
        }
        if (rule90RatePercent(currencyPair)) {
            problems.add("CURREN_90");
        }
        if (rule91Term(currencyPair)) {
            problems.add("CURREN_91");
        }
        if (rule92Priority(currencyPair)) {
            problems.add("CURREN_92");
        }
        if (rule93Attempts(currencyPair)) {
            problems.add("CURREN_93");
        }
        if (rule94FeeAmount(currencyPair)) {
            problems.add("CURREN_94");
        }
        if (rule95Score(currencyPair)) {
            problems.add("CURREN_95");
        }
        if (rule96Amount(currencyPair)) {
            problems.add("CURREN_96");
        }
        if (rule97LimitAmount(currencyPair)) {
            problems.add("CURREN_97");
        }
        return problems;
    }

    /** CURREN_01: limitAmount > 250. */
    boolean rule1LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CURREN_02: ratePercent >= 24.09. */
    boolean rule2RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("24.09")) >= 0;
    }

    /** CURREN_03: term >= 18. */
    boolean rule3Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 18;
    }

    /** CURREN_04: priority < 39. */
    boolean rule4Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 39;
    }

    /** CURREN_05: attempts < 8. */
    boolean rule5Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 8;
    }

    /** CURREN_06: feeAmount >= 10000. */
    boolean rule6FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CURREN_07: score < 29. */
    boolean rule7Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 29;
    }

    /** CURREN_08: amount >= 250. */
    boolean rule8Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CURREN_09: limitAmount < 5000. */
    boolean rule9LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CURREN_10: ratePercent >= 29.86. */
    boolean rule10RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("29.86")) >= 0;
    }

    /** CURREN_11: term >= 13. */
    boolean rule11Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 13;
    }

    /** CURREN_12: priority < 39. */
    boolean rule12Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 39;
    }

    /** CURREN_13: attempts < 37. */
    boolean rule13Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 37;
    }

    /** CURREN_14: feeAmount < 10000. */
    boolean rule14FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CURREN_15: score > 32. */
    boolean rule15Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 32;
    }

    /** CURREN_16: amount < 500. */
    boolean rule16Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CURREN_17: limitAmount >= 5000. */
    boolean rule17LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CURREN_18: ratePercent > 26.99. */
    boolean rule18RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("26.99")) > 0;
    }

    /** CURREN_19: term > 2. */
    boolean rule19Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 2;
    }

    /** CURREN_20: priority >= 15. */
    boolean rule20Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 15;
    }

    /** CURREN_21: attempts < 22. */
    boolean rule21Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 22;
    }

    /** CURREN_22: feeAmount > 2500. */
    boolean rule22FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CURREN_23: score > 7. */
    boolean rule23Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 7;
    }

    /** CURREN_24: amount >= 2500. */
    boolean rule24Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CURREN_25: limitAmount > 5000. */
    boolean rule25LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CURREN_26: ratePercent < 1.43. */
    boolean rule26RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("1.43")) < 0;
    }

    /** CURREN_27: term >= 28. */
    boolean rule27Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 28;
    }

    /** CURREN_28: priority < 25. */
    boolean rule28Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 25;
    }

    /** CURREN_29: attempts > 9. */
    boolean rule29Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 9;
    }

    /** CURREN_30: feeAmount >= 10000. */
    boolean rule30FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CURREN_31: score < 37. */
    boolean rule31Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 37;
    }

    /** CURREN_32: amount < 5000. */
    boolean rule32Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CURREN_33: limitAmount > 25000. */
    boolean rule33LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CURREN_34: ratePercent >= 26.79. */
    boolean rule34RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("26.79")) >= 0;
    }

    /** CURREN_35: term > 38. */
    boolean rule35Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 38;
    }

    /** CURREN_36: priority < 9. */
    boolean rule36Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 9;
    }

    /** CURREN_37: attempts >= 34. */
    boolean rule37Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 34;
    }

    /** CURREN_38: feeAmount < 500. */
    boolean rule38FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CURREN_39: score >= 3. */
    boolean rule39Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 3;
    }

    /** CURREN_40: amount > 250. */
    boolean rule40Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CURREN_41: limitAmount >= 500. */
    boolean rule41LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** CURREN_42: ratePercent < 6.3. */
    boolean rule42RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("6.3")) < 0;
    }

    /** CURREN_43: term < 29. */
    boolean rule43Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 29;
    }

    /** CURREN_44: priority > 16. */
    boolean rule44Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 16;
    }

    /** CURREN_45: attempts >= 17. */
    boolean rule45Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 17;
    }

    /** CURREN_46: feeAmount > 500. */
    boolean rule46FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CURREN_47: score > 17. */
    boolean rule47Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 17;
    }

    /** CURREN_48: amount < 5000. */
    boolean rule48Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CURREN_49: limitAmount >= 5000. */
    boolean rule49LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CURREN_50: ratePercent < 27.93. */
    boolean rule50RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("27.93")) < 0;
    }

    /** CURREN_51: term >= 32. */
    boolean rule51Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 32;
    }

    /** CURREN_52: priority < 14. */
    boolean rule52Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 14;
    }

    /** CURREN_53: attempts < 19. */
    boolean rule53Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 19;
    }

    /** CURREN_54: feeAmount >= 1000. */
    boolean rule54FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CURREN_55: score >= 30. */
    boolean rule55Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 30;
    }

    /** CURREN_56: amount < 1000. */
    boolean rule56Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CURREN_57: limitAmount > 5000. */
    boolean rule57LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CURREN_58: ratePercent >= 0.92. */
    boolean rule58RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("0.92")) >= 0;
    }

    /** CURREN_59: term < 28. */
    boolean rule59Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 28;
    }

    /** CURREN_60: priority < 30. */
    boolean rule60Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 30;
    }

    /** CURREN_61: attempts > 25. */
    boolean rule61Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 25;
    }

    /** CURREN_62: feeAmount > 250. */
    boolean rule62FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CURREN_63: score >= 34. */
    boolean rule63Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 34;
    }

    /** CURREN_64: amount < 1000. */
    boolean rule64Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CURREN_65: limitAmount > 500. */
    boolean rule65LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CURREN_66: ratePercent >= 6.19. */
    boolean rule66RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("6.19")) >= 0;
    }

    /** CURREN_67: term < 22. */
    boolean rule67Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 22;
    }

    /** CURREN_68: priority > 10. */
    boolean rule68Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 10;
    }

    /** CURREN_69: attempts >= 22. */
    boolean rule69Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 22;
    }

    /** CURREN_70: feeAmount >= 1000. */
    boolean rule70FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CURREN_71: score > 15. */
    boolean rule71Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 15;
    }

    /** CURREN_72: amount < 1000. */
    boolean rule72Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** CURREN_73: limitAmount >= 5000. */
    boolean rule73LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CURREN_74: ratePercent >= 20.32. */
    boolean rule74RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("20.32")) >= 0;
    }

    /** CURREN_75: term > 2. */
    boolean rule75Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 2;
    }

    /** CURREN_76: priority >= 37. */
    boolean rule76Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 37;
    }

    /** CURREN_77: attempts < 6. */
    boolean rule77Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 6;
    }

    /** CURREN_78: feeAmount < 10000. */
    boolean rule78FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CURREN_79: score < 33. */
    boolean rule79Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 33;
    }

    /** CURREN_80: amount >= 2500. */
    boolean rule80Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** CURREN_81: limitAmount > 25000. */
    boolean rule81LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** CURREN_82: ratePercent < 21.49. */
    boolean rule82RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("21.49")) < 0;
    }

    /** CURREN_83: term < 10. */
    boolean rule83Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 10;
    }

    /** CURREN_84: priority < 12. */
    boolean rule84Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 12;
    }

    /** CURREN_85: attempts < 27. */
    boolean rule85Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 27;
    }

    /** CURREN_86: feeAmount >= 25000. */
    boolean rule86FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CURREN_87: score >= 35. */
    boolean rule87Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 35;
    }

    /** CURREN_88: amount < 2500. */
    boolean rule88Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CURREN_89: limitAmount < 250. */
    boolean rule89LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CURREN_90: ratePercent < 9.61. */
    boolean rule90RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("9.61")) < 0;
    }

    /** CURREN_91: term > 28. */
    boolean rule91Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 28;
    }

    /** CURREN_92: priority > 23. */
    boolean rule92Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 23;
    }

    /** CURREN_93: attempts > 29. */
    boolean rule93Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 29;
    }

    /** CURREN_94: feeAmount < 2500. */
    boolean rule94FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CURREN_95: score >= 15. */
    boolean rule95Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 15;
    }

    /** CURREN_96: amount < 10000. */
    boolean rule96Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CURREN_97: limitAmount < 250. */
    boolean rule97LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }
}

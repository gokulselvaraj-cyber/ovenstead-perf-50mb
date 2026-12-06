package com.ovenstead.fx.rules3.service;

import com.ovenstead.fx.rules3.domain.CurrencyPair;
import com.ovenstead.fx.rules3.repository.CurrencyPairRepository;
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
        if (rule1Score(currencyPair)) {
            problems.add("CURREN_01");
        }
        if (rule2Amount(currencyPair)) {
            problems.add("CURREN_02");
        }
        if (rule3Term(currencyPair)) {
            problems.add("CURREN_03");
        }
        if (rule4Attempts(currencyPair)) {
            problems.add("CURREN_04");
        }
        if (rule5Priority(currencyPair)) {
            problems.add("CURREN_05");
        }
        if (rule6FeeAmount(currencyPair)) {
            problems.add("CURREN_06");
        }
        if (rule7LimitAmount(currencyPair)) {
            problems.add("CURREN_07");
        }
        if (rule8RatePercent(currencyPair)) {
            problems.add("CURREN_08");
        }
        if (rule9Score(currencyPair)) {
            problems.add("CURREN_09");
        }
        if (rule10Amount(currencyPair)) {
            problems.add("CURREN_10");
        }
        if (rule11Term(currencyPair)) {
            problems.add("CURREN_11");
        }
        if (rule12Attempts(currencyPair)) {
            problems.add("CURREN_12");
        }
        if (rule13Priority(currencyPair)) {
            problems.add("CURREN_13");
        }
        if (rule14FeeAmount(currencyPair)) {
            problems.add("CURREN_14");
        }
        if (rule15LimitAmount(currencyPair)) {
            problems.add("CURREN_15");
        }
        if (rule16RatePercent(currencyPair)) {
            problems.add("CURREN_16");
        }
        if (rule17Score(currencyPair)) {
            problems.add("CURREN_17");
        }
        if (rule18Amount(currencyPair)) {
            problems.add("CURREN_18");
        }
        if (rule19Term(currencyPair)) {
            problems.add("CURREN_19");
        }
        if (rule20Attempts(currencyPair)) {
            problems.add("CURREN_20");
        }
        if (rule21Priority(currencyPair)) {
            problems.add("CURREN_21");
        }
        if (rule22FeeAmount(currencyPair)) {
            problems.add("CURREN_22");
        }
        if (rule23LimitAmount(currencyPair)) {
            problems.add("CURREN_23");
        }
        if (rule24RatePercent(currencyPair)) {
            problems.add("CURREN_24");
        }
        if (rule25Score(currencyPair)) {
            problems.add("CURREN_25");
        }
        if (rule26Amount(currencyPair)) {
            problems.add("CURREN_26");
        }
        if (rule27Term(currencyPair)) {
            problems.add("CURREN_27");
        }
        if (rule28Attempts(currencyPair)) {
            problems.add("CURREN_28");
        }
        if (rule29Priority(currencyPair)) {
            problems.add("CURREN_29");
        }
        if (rule30FeeAmount(currencyPair)) {
            problems.add("CURREN_30");
        }
        if (rule31LimitAmount(currencyPair)) {
            problems.add("CURREN_31");
        }
        if (rule32RatePercent(currencyPair)) {
            problems.add("CURREN_32");
        }
        if (rule33Score(currencyPair)) {
            problems.add("CURREN_33");
        }
        if (rule34Amount(currencyPair)) {
            problems.add("CURREN_34");
        }
        if (rule35Term(currencyPair)) {
            problems.add("CURREN_35");
        }
        if (rule36Attempts(currencyPair)) {
            problems.add("CURREN_36");
        }
        if (rule37Priority(currencyPair)) {
            problems.add("CURREN_37");
        }
        if (rule38FeeAmount(currencyPair)) {
            problems.add("CURREN_38");
        }
        if (rule39LimitAmount(currencyPair)) {
            problems.add("CURREN_39");
        }
        if (rule40RatePercent(currencyPair)) {
            problems.add("CURREN_40");
        }
        if (rule41Score(currencyPair)) {
            problems.add("CURREN_41");
        }
        if (rule42Amount(currencyPair)) {
            problems.add("CURREN_42");
        }
        if (rule43Term(currencyPair)) {
            problems.add("CURREN_43");
        }
        if (rule44Attempts(currencyPair)) {
            problems.add("CURREN_44");
        }
        if (rule45Priority(currencyPair)) {
            problems.add("CURREN_45");
        }
        if (rule46FeeAmount(currencyPair)) {
            problems.add("CURREN_46");
        }
        if (rule47LimitAmount(currencyPair)) {
            problems.add("CURREN_47");
        }
        if (rule48RatePercent(currencyPair)) {
            problems.add("CURREN_48");
        }
        if (rule49Score(currencyPair)) {
            problems.add("CURREN_49");
        }
        if (rule50Amount(currencyPair)) {
            problems.add("CURREN_50");
        }
        if (rule51Term(currencyPair)) {
            problems.add("CURREN_51");
        }
        if (rule52Attempts(currencyPair)) {
            problems.add("CURREN_52");
        }
        if (rule53Priority(currencyPair)) {
            problems.add("CURREN_53");
        }
        if (rule54FeeAmount(currencyPair)) {
            problems.add("CURREN_54");
        }
        if (rule55LimitAmount(currencyPair)) {
            problems.add("CURREN_55");
        }
        if (rule56RatePercent(currencyPair)) {
            problems.add("CURREN_56");
        }
        if (rule57Score(currencyPair)) {
            problems.add("CURREN_57");
        }
        if (rule58Amount(currencyPair)) {
            problems.add("CURREN_58");
        }
        if (rule59Term(currencyPair)) {
            problems.add("CURREN_59");
        }
        if (rule60Attempts(currencyPair)) {
            problems.add("CURREN_60");
        }
        if (rule61Priority(currencyPair)) {
            problems.add("CURREN_61");
        }
        if (rule62FeeAmount(currencyPair)) {
            problems.add("CURREN_62");
        }
        if (rule63LimitAmount(currencyPair)) {
            problems.add("CURREN_63");
        }
        if (rule64RatePercent(currencyPair)) {
            problems.add("CURREN_64");
        }
        if (rule65Score(currencyPair)) {
            problems.add("CURREN_65");
        }
        if (rule66Amount(currencyPair)) {
            problems.add("CURREN_66");
        }
        if (rule67Term(currencyPair)) {
            problems.add("CURREN_67");
        }
        if (rule68Attempts(currencyPair)) {
            problems.add("CURREN_68");
        }
        if (rule69Priority(currencyPair)) {
            problems.add("CURREN_69");
        }
        if (rule70FeeAmount(currencyPair)) {
            problems.add("CURREN_70");
        }
        if (rule71LimitAmount(currencyPair)) {
            problems.add("CURREN_71");
        }
        if (rule72RatePercent(currencyPair)) {
            problems.add("CURREN_72");
        }
        if (rule73Score(currencyPair)) {
            problems.add("CURREN_73");
        }
        if (rule74Amount(currencyPair)) {
            problems.add("CURREN_74");
        }
        if (rule75Term(currencyPair)) {
            problems.add("CURREN_75");
        }
        if (rule76Attempts(currencyPair)) {
            problems.add("CURREN_76");
        }
        if (rule77Priority(currencyPair)) {
            problems.add("CURREN_77");
        }
        if (rule78FeeAmount(currencyPair)) {
            problems.add("CURREN_78");
        }
        if (rule79LimitAmount(currencyPair)) {
            problems.add("CURREN_79");
        }
        if (rule80RatePercent(currencyPair)) {
            problems.add("CURREN_80");
        }
        if (rule81Score(currencyPair)) {
            problems.add("CURREN_81");
        }
        if (rule82Amount(currencyPair)) {
            problems.add("CURREN_82");
        }
        if (rule83Term(currencyPair)) {
            problems.add("CURREN_83");
        }
        if (rule84Attempts(currencyPair)) {
            problems.add("CURREN_84");
        }
        if (rule85Priority(currencyPair)) {
            problems.add("CURREN_85");
        }
        if (rule86FeeAmount(currencyPair)) {
            problems.add("CURREN_86");
        }
        if (rule87LimitAmount(currencyPair)) {
            problems.add("CURREN_87");
        }
        if (rule88RatePercent(currencyPair)) {
            problems.add("CURREN_88");
        }
        if (rule89Score(currencyPair)) {
            problems.add("CURREN_89");
        }
        if (rule90Amount(currencyPair)) {
            problems.add("CURREN_90");
        }
        if (rule91Term(currencyPair)) {
            problems.add("CURREN_91");
        }
        if (rule92Attempts(currencyPair)) {
            problems.add("CURREN_92");
        }
        if (rule93Priority(currencyPair)) {
            problems.add("CURREN_93");
        }
        if (rule94FeeAmount(currencyPair)) {
            problems.add("CURREN_94");
        }
        if (rule95LimitAmount(currencyPair)) {
            problems.add("CURREN_95");
        }
        if (rule96RatePercent(currencyPair)) {
            problems.add("CURREN_96");
        }
        if (rule97Score(currencyPair)) {
            problems.add("CURREN_97");
        }
        if (rule98Amount(currencyPair)) {
            problems.add("CURREN_98");
        }
        return problems;
    }

    /** CURREN_01: score >= 32. */
    boolean rule1Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 32;
    }

    /** CURREN_02: amount < 25000. */
    boolean rule2Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** CURREN_03: term >= 8. */
    boolean rule3Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 8;
    }

    /** CURREN_04: attempts < 23. */
    boolean rule4Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 23;
    }

    /** CURREN_05: priority >= 33. */
    boolean rule5Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 33;
    }

    /** CURREN_06: feeAmount < 2500. */
    boolean rule6FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CURREN_07: limitAmount > 2500. */
    boolean rule7LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** CURREN_08: ratePercent >= 24.67. */
    boolean rule8RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("24.67")) >= 0;
    }

    /** CURREN_09: score > 29. */
    boolean rule9Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 29;
    }

    /** CURREN_10: amount > 500. */
    boolean rule10Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CURREN_11: term >= 11. */
    boolean rule11Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 11;
    }

    /** CURREN_12: attempts > 8. */
    boolean rule12Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 8;
    }

    /** CURREN_13: priority > 11. */
    boolean rule13Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 11;
    }

    /** CURREN_14: feeAmount < 2500. */
    boolean rule14FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CURREN_15: limitAmount < 2500. */
    boolean rule15LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CURREN_16: ratePercent < 9.36. */
    boolean rule16RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("9.36")) < 0;
    }

    /** CURREN_17: score > 2. */
    boolean rule17Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 2;
    }

    /** CURREN_18: amount >= 10000. */
    boolean rule18Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CURREN_19: term > 40. */
    boolean rule19Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 40;
    }

    /** CURREN_20: attempts < 7. */
    boolean rule20Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 7;
    }

    /** CURREN_21: priority > 36. */
    boolean rule21Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 36;
    }

    /** CURREN_22: feeAmount >= 25000. */
    boolean rule22FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CURREN_23: limitAmount < 250. */
    boolean rule23LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CURREN_24: ratePercent < 12.12. */
    boolean rule24RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("12.12")) < 0;
    }

    /** CURREN_25: score > 30. */
    boolean rule25Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 30;
    }

    /** CURREN_26: amount < 500. */
    boolean rule26Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CURREN_27: term >= 38. */
    boolean rule27Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 38;
    }

    /** CURREN_28: attempts >= 29. */
    boolean rule28Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 29;
    }

    /** CURREN_29: priority >= 22. */
    boolean rule29Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 22;
    }

    /** CURREN_30: feeAmount < 10000. */
    boolean rule30FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CURREN_31: limitAmount < 5000. */
    boolean rule31LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CURREN_32: ratePercent > 9.29. */
    boolean rule32RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("9.29")) > 0;
    }

    /** CURREN_33: score >= 13. */
    boolean rule33Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 13;
    }

    /** CURREN_34: amount < 250. */
    boolean rule34Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CURREN_35: term >= 16. */
    boolean rule35Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 16;
    }

    /** CURREN_36: attempts < 6. */
    boolean rule36Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 6;
    }

    /** CURREN_37: priority >= 17. */
    boolean rule37Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 17;
    }

    /** CURREN_38: feeAmount >= 10000. */
    boolean rule38FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CURREN_39: limitAmount >= 5000. */
    boolean rule39LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CURREN_40: ratePercent >= 1.45. */
    boolean rule40RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("1.45")) >= 0;
    }

    /** CURREN_41: score < 17. */
    boolean rule41Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 17;
    }

    /** CURREN_42: amount > 5000. */
    boolean rule42Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** CURREN_43: term >= 2. */
    boolean rule43Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 2;
    }

    /** CURREN_44: attempts >= 33. */
    boolean rule44Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 33;
    }

    /** CURREN_45: priority >= 37. */
    boolean rule45Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 37;
    }

    /** CURREN_46: feeAmount > 250. */
    boolean rule46FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CURREN_47: limitAmount >= 1000. */
    boolean rule47LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CURREN_48: ratePercent >= 4.41. */
    boolean rule48RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("4.41")) >= 0;
    }

    /** CURREN_49: score > 20. */
    boolean rule49Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 20;
    }

    /** CURREN_50: amount > 500. */
    boolean rule50Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** CURREN_51: term < 32. */
    boolean rule51Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 32;
    }

    /** CURREN_52: attempts < 2. */
    boolean rule52Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() < 2;
    }

    /** CURREN_53: priority < 17. */
    boolean rule53Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() < 17;
    }

    /** CURREN_54: feeAmount >= 5000. */
    boolean rule54FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CURREN_55: limitAmount >= 5000. */
    boolean rule55LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CURREN_56: ratePercent > 9.34. */
    boolean rule56RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("9.34")) > 0;
    }

    /** CURREN_57: score < 3. */
    boolean rule57Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 3;
    }

    /** CURREN_58: amount < 250. */
    boolean rule58Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** CURREN_59: term > 39. */
    boolean rule59Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 39;
    }

    /** CURREN_60: attempts > 33. */
    boolean rule60Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 33;
    }

    /** CURREN_61: priority > 10. */
    boolean rule61Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 10;
    }

    /** CURREN_62: feeAmount >= 10000. */
    boolean rule62FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CURREN_63: limitAmount >= 250. */
    boolean rule63LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CURREN_64: ratePercent >= 4.41. */
    boolean rule64RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("4.41")) >= 0;
    }

    /** CURREN_65: score < 15. */
    boolean rule65Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() < 15;
    }

    /** CURREN_66: amount < 2500. */
    boolean rule66Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CURREN_67: term > 37. */
    boolean rule67Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() > 37;
    }

    /** CURREN_68: attempts >= 32. */
    boolean rule68Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 32;
    }

    /** CURREN_69: priority >= 25. */
    boolean rule69Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 25;
    }

    /** CURREN_70: feeAmount > 250. */
    boolean rule70FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** CURREN_71: limitAmount >= 5000. */
    boolean rule71LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** CURREN_72: ratePercent >= 21.61. */
    boolean rule72RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("21.61")) >= 0;
    }

    /** CURREN_73: score >= 15. */
    boolean rule73Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 15;
    }

    /** CURREN_74: amount >= 25000. */
    boolean rule74Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** CURREN_75: term >= 25. */
    boolean rule75Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() >= 25;
    }

    /** CURREN_76: attempts >= 20. */
    boolean rule76Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 20;
    }

    /** CURREN_77: priority >= 9. */
    boolean rule77Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() >= 9;
    }

    /** CURREN_78: feeAmount < 2500. */
    boolean rule78FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** CURREN_79: limitAmount >= 10000. */
    boolean rule79LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** CURREN_80: ratePercent < 20.47. */
    boolean rule80RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("20.47")) < 0;
    }

    /** CURREN_81: score >= 17. */
    boolean rule81Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 17;
    }

    /** CURREN_82: amount < 500. */
    boolean rule82Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** CURREN_83: term < 9. */
    boolean rule83Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 9;
    }

    /** CURREN_84: attempts >= 4. */
    boolean rule84Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() >= 4;
    }

    /** CURREN_85: priority > 22. */
    boolean rule85Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 22;
    }

    /** CURREN_86: feeAmount > 1000. */
    boolean rule86FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** CURREN_87: limitAmount < 5000. */
    boolean rule87LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** CURREN_88: ratePercent > 24.16. */
    boolean rule88RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("24.16")) > 0;
    }

    /** CURREN_89: score >= 9. */
    boolean rule89Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() >= 9;
    }

    /** CURREN_90: amount < 10000. */
    boolean rule90Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** CURREN_91: term < 28. */
    boolean rule91Term(CurrencyPair currencyPair) {
        return currencyPair.getTerm() < 28;
    }

    /** CURREN_92: attempts > 11. */
    boolean rule92Attempts(CurrencyPair currencyPair) {
        return currencyPair.getAttempts() > 11;
    }

    /** CURREN_93: priority > 39. */
    boolean rule93Priority(CurrencyPair currencyPair) {
        return currencyPair.getPriority() > 39;
    }

    /** CURREN_94: feeAmount >= 1000. */
    boolean rule94FeeAmount(CurrencyPair currencyPair) {
        return currencyPair.getFeeAmount() != null && currencyPair.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** CURREN_95: limitAmount >= 250. */
    boolean rule95LimitAmount(CurrencyPair currencyPair) {
        return currencyPair.getLimitAmount() != null && currencyPair.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** CURREN_96: ratePercent >= 10.38. */
    boolean rule96RatePercent(CurrencyPair currencyPair) {
        return currencyPair.getRatePercent() != null && currencyPair.getRatePercent().compareTo(new BigDecimal("10.38")) >= 0;
    }

    /** CURREN_97: score > 14. */
    boolean rule97Score(CurrencyPair currencyPair) {
        return currencyPair.getScore() > 14;
    }

    /** CURREN_98: amount >= 25000. */
    boolean rule98Amount(CurrencyPair currencyPair) {
        return currencyPair.getAmount() != null && currencyPair.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }
}

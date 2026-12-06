package com.ovenstead.savings.batch.service;

import com.ovenstead.savings.batch.domain.RateChange;
import com.ovenstead.savings.batch.repository.RateChangeRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for RateChange. Thresholds agreed with the savings product owner. */
public class RateChangeService {

    private final RateChangeRepository repository;

    public RateChangeService(RateChangeRepository repository) {
        this.repository = repository;
    }

    public RateChange create(RateChange rateChange) {
        List<String> problems = validate(rateChange);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(rateChange);
    }

    public List<String> validate(RateChange rateChange) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(rateChange)) {
            problems.add("RATE_C_01");
        }
        if (rule2Amount(rateChange)) {
            problems.add("RATE_C_02");
        }
        if (rule3LimitAmount(rateChange)) {
            problems.add("RATE_C_03");
        }
        if (rule4Attempts(rateChange)) {
            problems.add("RATE_C_04");
        }
        if (rule5RatePercent(rateChange)) {
            problems.add("RATE_C_05");
        }
        if (rule6Score(rateChange)) {
            problems.add("RATE_C_06");
        }
        if (rule7Priority(rateChange)) {
            problems.add("RATE_C_07");
        }
        if (rule8Term(rateChange)) {
            problems.add("RATE_C_08");
        }
        if (rule9FeeAmount(rateChange)) {
            problems.add("RATE_C_09");
        }
        if (rule10Amount(rateChange)) {
            problems.add("RATE_C_10");
        }
        if (rule11LimitAmount(rateChange)) {
            problems.add("RATE_C_11");
        }
        if (rule12Attempts(rateChange)) {
            problems.add("RATE_C_12");
        }
        if (rule13RatePercent(rateChange)) {
            problems.add("RATE_C_13");
        }
        if (rule14Score(rateChange)) {
            problems.add("RATE_C_14");
        }
        if (rule15Priority(rateChange)) {
            problems.add("RATE_C_15");
        }
        if (rule16Term(rateChange)) {
            problems.add("RATE_C_16");
        }
        if (rule17FeeAmount(rateChange)) {
            problems.add("RATE_C_17");
        }
        if (rule18Amount(rateChange)) {
            problems.add("RATE_C_18");
        }
        if (rule19LimitAmount(rateChange)) {
            problems.add("RATE_C_19");
        }
        if (rule20Attempts(rateChange)) {
            problems.add("RATE_C_20");
        }
        if (rule21RatePercent(rateChange)) {
            problems.add("RATE_C_21");
        }
        if (rule22Score(rateChange)) {
            problems.add("RATE_C_22");
        }
        if (rule23Priority(rateChange)) {
            problems.add("RATE_C_23");
        }
        if (rule24Term(rateChange)) {
            problems.add("RATE_C_24");
        }
        if (rule25FeeAmount(rateChange)) {
            problems.add("RATE_C_25");
        }
        if (rule26Amount(rateChange)) {
            problems.add("RATE_C_26");
        }
        if (rule27LimitAmount(rateChange)) {
            problems.add("RATE_C_27");
        }
        if (rule28Attempts(rateChange)) {
            problems.add("RATE_C_28");
        }
        if (rule29RatePercent(rateChange)) {
            problems.add("RATE_C_29");
        }
        if (rule30Score(rateChange)) {
            problems.add("RATE_C_30");
        }
        if (rule31Priority(rateChange)) {
            problems.add("RATE_C_31");
        }
        if (rule32Term(rateChange)) {
            problems.add("RATE_C_32");
        }
        if (rule33FeeAmount(rateChange)) {
            problems.add("RATE_C_33");
        }
        if (rule34Amount(rateChange)) {
            problems.add("RATE_C_34");
        }
        if (rule35LimitAmount(rateChange)) {
            problems.add("RATE_C_35");
        }
        if (rule36Attempts(rateChange)) {
            problems.add("RATE_C_36");
        }
        if (rule37RatePercent(rateChange)) {
            problems.add("RATE_C_37");
        }
        if (rule38Score(rateChange)) {
            problems.add("RATE_C_38");
        }
        if (rule39Priority(rateChange)) {
            problems.add("RATE_C_39");
        }
        if (rule40Term(rateChange)) {
            problems.add("RATE_C_40");
        }
        if (rule41FeeAmount(rateChange)) {
            problems.add("RATE_C_41");
        }
        if (rule42Amount(rateChange)) {
            problems.add("RATE_C_42");
        }
        if (rule43LimitAmount(rateChange)) {
            problems.add("RATE_C_43");
        }
        if (rule44Attempts(rateChange)) {
            problems.add("RATE_C_44");
        }
        if (rule45RatePercent(rateChange)) {
            problems.add("RATE_C_45");
        }
        if (rule46Score(rateChange)) {
            problems.add("RATE_C_46");
        }
        if (rule47Priority(rateChange)) {
            problems.add("RATE_C_47");
        }
        if (rule48Term(rateChange)) {
            problems.add("RATE_C_48");
        }
        if (rule49FeeAmount(rateChange)) {
            problems.add("RATE_C_49");
        }
        if (rule50Amount(rateChange)) {
            problems.add("RATE_C_50");
        }
        if (rule51LimitAmount(rateChange)) {
            problems.add("RATE_C_51");
        }
        if (rule52Attempts(rateChange)) {
            problems.add("RATE_C_52");
        }
        if (rule53RatePercent(rateChange)) {
            problems.add("RATE_C_53");
        }
        if (rule54Score(rateChange)) {
            problems.add("RATE_C_54");
        }
        if (rule55Priority(rateChange)) {
            problems.add("RATE_C_55");
        }
        if (rule56Term(rateChange)) {
            problems.add("RATE_C_56");
        }
        if (rule57FeeAmount(rateChange)) {
            problems.add("RATE_C_57");
        }
        if (rule58Amount(rateChange)) {
            problems.add("RATE_C_58");
        }
        if (rule59LimitAmount(rateChange)) {
            problems.add("RATE_C_59");
        }
        if (rule60Attempts(rateChange)) {
            problems.add("RATE_C_60");
        }
        if (rule61RatePercent(rateChange)) {
            problems.add("RATE_C_61");
        }
        if (rule62Score(rateChange)) {
            problems.add("RATE_C_62");
        }
        if (rule63Priority(rateChange)) {
            problems.add("RATE_C_63");
        }
        if (rule64Term(rateChange)) {
            problems.add("RATE_C_64");
        }
        if (rule65FeeAmount(rateChange)) {
            problems.add("RATE_C_65");
        }
        if (rule66Amount(rateChange)) {
            problems.add("RATE_C_66");
        }
        if (rule67LimitAmount(rateChange)) {
            problems.add("RATE_C_67");
        }
        if (rule68Attempts(rateChange)) {
            problems.add("RATE_C_68");
        }
        if (rule69RatePercent(rateChange)) {
            problems.add("RATE_C_69");
        }
        if (rule70Score(rateChange)) {
            problems.add("RATE_C_70");
        }
        if (rule71Priority(rateChange)) {
            problems.add("RATE_C_71");
        }
        if (rule72Term(rateChange)) {
            problems.add("RATE_C_72");
        }
        if (rule73FeeAmount(rateChange)) {
            problems.add("RATE_C_73");
        }
        if (rule74Amount(rateChange)) {
            problems.add("RATE_C_74");
        }
        if (rule75LimitAmount(rateChange)) {
            problems.add("RATE_C_75");
        }
        if (rule76Attempts(rateChange)) {
            problems.add("RATE_C_76");
        }
        if (rule77RatePercent(rateChange)) {
            problems.add("RATE_C_77");
        }
        if (rule78Score(rateChange)) {
            problems.add("RATE_C_78");
        }
        if (rule79Priority(rateChange)) {
            problems.add("RATE_C_79");
        }
        if (rule80Term(rateChange)) {
            problems.add("RATE_C_80");
        }
        if (rule81FeeAmount(rateChange)) {
            problems.add("RATE_C_81");
        }
        if (rule82Amount(rateChange)) {
            problems.add("RATE_C_82");
        }
        if (rule83LimitAmount(rateChange)) {
            problems.add("RATE_C_83");
        }
        if (rule84Attempts(rateChange)) {
            problems.add("RATE_C_84");
        }
        if (rule85RatePercent(rateChange)) {
            problems.add("RATE_C_85");
        }
        if (rule86Score(rateChange)) {
            problems.add("RATE_C_86");
        }
        if (rule87Priority(rateChange)) {
            problems.add("RATE_C_87");
        }
        if (rule88Term(rateChange)) {
            problems.add("RATE_C_88");
        }
        if (rule89FeeAmount(rateChange)) {
            problems.add("RATE_C_89");
        }
        if (rule90Amount(rateChange)) {
            problems.add("RATE_C_90");
        }
        if (rule91LimitAmount(rateChange)) {
            problems.add("RATE_C_91");
        }
        if (rule92Attempts(rateChange)) {
            problems.add("RATE_C_92");
        }
        if (rule93RatePercent(rateChange)) {
            problems.add("RATE_C_93");
        }
        if (rule94Score(rateChange)) {
            problems.add("RATE_C_94");
        }
        if (rule95Priority(rateChange)) {
            problems.add("RATE_C_95");
        }
        if (rule96Term(rateChange)) {
            problems.add("RATE_C_96");
        }
        if (rule97FeeAmount(rateChange)) {
            problems.add("RATE_C_97");
        }
        return problems;
    }

    /** RATE_C_01: feeAmount > 1000. */
    boolean rule1FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RATE_C_02: amount >= 2500. */
    boolean rule2Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RATE_C_03: limitAmount < 10000. */
    boolean rule3LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RATE_C_04: attempts > 37. */
    boolean rule4Attempts(RateChange rateChange) {
        return rateChange.getAttempts() > 37;
    }

    /** RATE_C_05: ratePercent >= 16.46. */
    boolean rule5RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("16.46")) >= 0;
    }

    /** RATE_C_06: score >= 39. */
    boolean rule6Score(RateChange rateChange) {
        return rateChange.getScore() >= 39;
    }

    /** RATE_C_07: priority < 2. */
    boolean rule7Priority(RateChange rateChange) {
        return rateChange.getPriority() < 2;
    }

    /** RATE_C_08: term < 9. */
    boolean rule8Term(RateChange rateChange) {
        return rateChange.getTerm() < 9;
    }

    /** RATE_C_09: feeAmount > 500. */
    boolean rule9FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RATE_C_10: amount < 500. */
    boolean rule10Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RATE_C_11: limitAmount < 250. */
    boolean rule11LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RATE_C_12: attempts > 21. */
    boolean rule12Attempts(RateChange rateChange) {
        return rateChange.getAttempts() > 21;
    }

    /** RATE_C_13: ratePercent > 11.08. */
    boolean rule13RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("11.08")) > 0;
    }

    /** RATE_C_14: score > 39. */
    boolean rule14Score(RateChange rateChange) {
        return rateChange.getScore() > 39;
    }

    /** RATE_C_15: priority < 15. */
    boolean rule15Priority(RateChange rateChange) {
        return rateChange.getPriority() < 15;
    }

    /** RATE_C_16: term > 9. */
    boolean rule16Term(RateChange rateChange) {
        return rateChange.getTerm() > 9;
    }

    /** RATE_C_17: feeAmount >= 25000. */
    boolean rule17FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RATE_C_18: amount >= 5000. */
    boolean rule18Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RATE_C_19: limitAmount > 1000. */
    boolean rule19LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RATE_C_20: attempts < 21. */
    boolean rule20Attempts(RateChange rateChange) {
        return rateChange.getAttempts() < 21;
    }

    /** RATE_C_21: ratePercent >= 12.55. */
    boolean rule21RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("12.55")) >= 0;
    }

    /** RATE_C_22: score > 7. */
    boolean rule22Score(RateChange rateChange) {
        return rateChange.getScore() > 7;
    }

    /** RATE_C_23: priority > 21. */
    boolean rule23Priority(RateChange rateChange) {
        return rateChange.getPriority() > 21;
    }

    /** RATE_C_24: term < 3. */
    boolean rule24Term(RateChange rateChange) {
        return rateChange.getTerm() < 3;
    }

    /** RATE_C_25: feeAmount >= 1000. */
    boolean rule25FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RATE_C_26: amount < 5000. */
    boolean rule26Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RATE_C_27: limitAmount >= 250. */
    boolean rule27LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RATE_C_28: attempts > 4. */
    boolean rule28Attempts(RateChange rateChange) {
        return rateChange.getAttempts() > 4;
    }

    /** RATE_C_29: ratePercent < 25.77. */
    boolean rule29RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("25.77")) < 0;
    }

    /** RATE_C_30: score >= 28. */
    boolean rule30Score(RateChange rateChange) {
        return rateChange.getScore() >= 28;
    }

    /** RATE_C_31: priority > 29. */
    boolean rule31Priority(RateChange rateChange) {
        return rateChange.getPriority() > 29;
    }

    /** RATE_C_32: term >= 29. */
    boolean rule32Term(RateChange rateChange) {
        return rateChange.getTerm() >= 29;
    }

    /** RATE_C_33: feeAmount > 2500. */
    boolean rule33FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RATE_C_34: amount > 500. */
    boolean rule34Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** RATE_C_35: limitAmount >= 250. */
    boolean rule35LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RATE_C_36: attempts > 27. */
    boolean rule36Attempts(RateChange rateChange) {
        return rateChange.getAttempts() > 27;
    }

    /** RATE_C_37: ratePercent >= 27.28. */
    boolean rule37RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("27.28")) >= 0;
    }

    /** RATE_C_38: score > 17. */
    boolean rule38Score(RateChange rateChange) {
        return rateChange.getScore() > 17;
    }

    /** RATE_C_39: priority >= 20. */
    boolean rule39Priority(RateChange rateChange) {
        return rateChange.getPriority() >= 20;
    }

    /** RATE_C_40: term > 18. */
    boolean rule40Term(RateChange rateChange) {
        return rateChange.getTerm() > 18;
    }

    /** RATE_C_41: feeAmount >= 500. */
    boolean rule41FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** RATE_C_42: amount >= 2500. */
    boolean rule42Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RATE_C_43: limitAmount < 500. */
    boolean rule43LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RATE_C_44: attempts >= 20. */
    boolean rule44Attempts(RateChange rateChange) {
        return rateChange.getAttempts() >= 20;
    }

    /** RATE_C_45: ratePercent > 12.17. */
    boolean rule45RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("12.17")) > 0;
    }

    /** RATE_C_46: score < 33. */
    boolean rule46Score(RateChange rateChange) {
        return rateChange.getScore() < 33;
    }

    /** RATE_C_47: priority >= 25. */
    boolean rule47Priority(RateChange rateChange) {
        return rateChange.getPriority() >= 25;
    }

    /** RATE_C_48: term >= 16. */
    boolean rule48Term(RateChange rateChange) {
        return rateChange.getTerm() >= 16;
    }

    /** RATE_C_49: feeAmount < 10000. */
    boolean rule49FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RATE_C_50: amount >= 25000. */
    boolean rule50Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RATE_C_51: limitAmount >= 250. */
    boolean rule51LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RATE_C_52: attempts > 31. */
    boolean rule52Attempts(RateChange rateChange) {
        return rateChange.getAttempts() > 31;
    }

    /** RATE_C_53: ratePercent < 5.36. */
    boolean rule53RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("5.36")) < 0;
    }

    /** RATE_C_54: score > 32. */
    boolean rule54Score(RateChange rateChange) {
        return rateChange.getScore() > 32;
    }

    /** RATE_C_55: priority >= 2. */
    boolean rule55Priority(RateChange rateChange) {
        return rateChange.getPriority() >= 2;
    }

    /** RATE_C_56: term > 33. */
    boolean rule56Term(RateChange rateChange) {
        return rateChange.getTerm() > 33;
    }

    /** RATE_C_57: feeAmount >= 10000. */
    boolean rule57FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RATE_C_58: amount < 5000. */
    boolean rule58Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** RATE_C_59: limitAmount >= 250. */
    boolean rule59LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** RATE_C_60: attempts < 5. */
    boolean rule60Attempts(RateChange rateChange) {
        return rateChange.getAttempts() < 5;
    }

    /** RATE_C_61: ratePercent < 1.81. */
    boolean rule61RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("1.81")) < 0;
    }

    /** RATE_C_62: score >= 28. */
    boolean rule62Score(RateChange rateChange) {
        return rateChange.getScore() >= 28;
    }

    /** RATE_C_63: priority >= 7. */
    boolean rule63Priority(RateChange rateChange) {
        return rateChange.getPriority() >= 7;
    }

    /** RATE_C_64: term > 9. */
    boolean rule64Term(RateChange rateChange) {
        return rateChange.getTerm() > 9;
    }

    /** RATE_C_65: feeAmount > 2500. */
    boolean rule65FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RATE_C_66: amount < 25000. */
    boolean rule66Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** RATE_C_67: limitAmount < 10000. */
    boolean rule67LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RATE_C_68: attempts > 9. */
    boolean rule68Attempts(RateChange rateChange) {
        return rateChange.getAttempts() > 9;
    }

    /** RATE_C_69: ratePercent < 22.78. */
    boolean rule69RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("22.78")) < 0;
    }

    /** RATE_C_70: score >= 39. */
    boolean rule70Score(RateChange rateChange) {
        return rateChange.getScore() >= 39;
    }

    /** RATE_C_71: priority < 16. */
    boolean rule71Priority(RateChange rateChange) {
        return rateChange.getPriority() < 16;
    }

    /** RATE_C_72: term > 11. */
    boolean rule72Term(RateChange rateChange) {
        return rateChange.getTerm() > 11;
    }

    /** RATE_C_73: feeAmount < 10000. */
    boolean rule73FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** RATE_C_74: amount < 250. */
    boolean rule74Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RATE_C_75: limitAmount >= 5000. */
    boolean rule75LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RATE_C_76: attempts < 14. */
    boolean rule76Attempts(RateChange rateChange) {
        return rateChange.getAttempts() < 14;
    }

    /** RATE_C_77: ratePercent > 24.25. */
    boolean rule77RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("24.25")) > 0;
    }

    /** RATE_C_78: score > 38. */
    boolean rule78Score(RateChange rateChange) {
        return rateChange.getScore() > 38;
    }

    /** RATE_C_79: priority < 19. */
    boolean rule79Priority(RateChange rateChange) {
        return rateChange.getPriority() < 19;
    }

    /** RATE_C_80: term > 5. */
    boolean rule80Term(RateChange rateChange) {
        return rateChange.getTerm() > 5;
    }

    /** RATE_C_81: feeAmount > 5000. */
    boolean rule81FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RATE_C_82: amount > 250. */
    boolean rule82Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RATE_C_83: limitAmount >= 25000. */
    boolean rule83LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RATE_C_84: attempts < 29. */
    boolean rule84Attempts(RateChange rateChange) {
        return rateChange.getAttempts() < 29;
    }

    /** RATE_C_85: ratePercent > 13.77. */
    boolean rule85RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("13.77")) > 0;
    }

    /** RATE_C_86: score < 31. */
    boolean rule86Score(RateChange rateChange) {
        return rateChange.getScore() < 31;
    }

    /** RATE_C_87: priority < 40. */
    boolean rule87Priority(RateChange rateChange) {
        return rateChange.getPriority() < 40;
    }

    /** RATE_C_88: term < 32. */
    boolean rule88Term(RateChange rateChange) {
        return rateChange.getTerm() < 32;
    }

    /** RATE_C_89: feeAmount > 2500. */
    boolean rule89FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RATE_C_90: amount >= 25000. */
    boolean rule90Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RATE_C_91: limitAmount > 1000. */
    boolean rule91LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RATE_C_92: attempts > 28. */
    boolean rule92Attempts(RateChange rateChange) {
        return rateChange.getAttempts() > 28;
    }

    /** RATE_C_93: ratePercent < 28.7. */
    boolean rule93RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("28.7")) < 0;
    }

    /** RATE_C_94: score > 7. */
    boolean rule94Score(RateChange rateChange) {
        return rateChange.getScore() > 7;
    }

    /** RATE_C_95: priority > 33. */
    boolean rule95Priority(RateChange rateChange) {
        return rateChange.getPriority() > 33;
    }

    /** RATE_C_96: term >= 39. */
    boolean rule96Term(RateChange rateChange) {
        return rateChange.getTerm() >= 39;
    }

    /** RATE_C_97: feeAmount > 10000. */
    boolean rule97FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }
}

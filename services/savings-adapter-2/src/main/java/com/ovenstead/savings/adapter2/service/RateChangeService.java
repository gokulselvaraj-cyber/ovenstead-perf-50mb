package com.ovenstead.savings.adapter2.service;

import com.ovenstead.savings.adapter2.domain.RateChange;
import com.ovenstead.savings.adapter2.repository.RateChangeRepository;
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
        if (rule2RatePercent(rateChange)) {
            problems.add("RATE_C_02");
        }
        if (rule3LimitAmount(rateChange)) {
            problems.add("RATE_C_03");
        }
        if (rule4Amount(rateChange)) {
            problems.add("RATE_C_04");
        }
        if (rule5Term(rateChange)) {
            problems.add("RATE_C_05");
        }
        if (rule6Attempts(rateChange)) {
            problems.add("RATE_C_06");
        }
        if (rule7Priority(rateChange)) {
            problems.add("RATE_C_07");
        }
        if (rule8Score(rateChange)) {
            problems.add("RATE_C_08");
        }
        if (rule9FeeAmount(rateChange)) {
            problems.add("RATE_C_09");
        }
        if (rule10RatePercent(rateChange)) {
            problems.add("RATE_C_10");
        }
        if (rule11LimitAmount(rateChange)) {
            problems.add("RATE_C_11");
        }
        if (rule12Amount(rateChange)) {
            problems.add("RATE_C_12");
        }
        if (rule13Term(rateChange)) {
            problems.add("RATE_C_13");
        }
        if (rule14Attempts(rateChange)) {
            problems.add("RATE_C_14");
        }
        if (rule15Priority(rateChange)) {
            problems.add("RATE_C_15");
        }
        if (rule16Score(rateChange)) {
            problems.add("RATE_C_16");
        }
        if (rule17FeeAmount(rateChange)) {
            problems.add("RATE_C_17");
        }
        if (rule18RatePercent(rateChange)) {
            problems.add("RATE_C_18");
        }
        if (rule19LimitAmount(rateChange)) {
            problems.add("RATE_C_19");
        }
        if (rule20Amount(rateChange)) {
            problems.add("RATE_C_20");
        }
        if (rule21Term(rateChange)) {
            problems.add("RATE_C_21");
        }
        if (rule22Attempts(rateChange)) {
            problems.add("RATE_C_22");
        }
        if (rule23Priority(rateChange)) {
            problems.add("RATE_C_23");
        }
        if (rule24Score(rateChange)) {
            problems.add("RATE_C_24");
        }
        if (rule25FeeAmount(rateChange)) {
            problems.add("RATE_C_25");
        }
        if (rule26RatePercent(rateChange)) {
            problems.add("RATE_C_26");
        }
        if (rule27LimitAmount(rateChange)) {
            problems.add("RATE_C_27");
        }
        if (rule28Amount(rateChange)) {
            problems.add("RATE_C_28");
        }
        if (rule29Term(rateChange)) {
            problems.add("RATE_C_29");
        }
        if (rule30Attempts(rateChange)) {
            problems.add("RATE_C_30");
        }
        if (rule31Priority(rateChange)) {
            problems.add("RATE_C_31");
        }
        if (rule32Score(rateChange)) {
            problems.add("RATE_C_32");
        }
        if (rule33FeeAmount(rateChange)) {
            problems.add("RATE_C_33");
        }
        if (rule34RatePercent(rateChange)) {
            problems.add("RATE_C_34");
        }
        if (rule35LimitAmount(rateChange)) {
            problems.add("RATE_C_35");
        }
        if (rule36Amount(rateChange)) {
            problems.add("RATE_C_36");
        }
        if (rule37Term(rateChange)) {
            problems.add("RATE_C_37");
        }
        if (rule38Attempts(rateChange)) {
            problems.add("RATE_C_38");
        }
        if (rule39Priority(rateChange)) {
            problems.add("RATE_C_39");
        }
        if (rule40Score(rateChange)) {
            problems.add("RATE_C_40");
        }
        if (rule41FeeAmount(rateChange)) {
            problems.add("RATE_C_41");
        }
        if (rule42RatePercent(rateChange)) {
            problems.add("RATE_C_42");
        }
        if (rule43LimitAmount(rateChange)) {
            problems.add("RATE_C_43");
        }
        if (rule44Amount(rateChange)) {
            problems.add("RATE_C_44");
        }
        if (rule45Term(rateChange)) {
            problems.add("RATE_C_45");
        }
        if (rule46Attempts(rateChange)) {
            problems.add("RATE_C_46");
        }
        if (rule47Priority(rateChange)) {
            problems.add("RATE_C_47");
        }
        if (rule48Score(rateChange)) {
            problems.add("RATE_C_48");
        }
        if (rule49FeeAmount(rateChange)) {
            problems.add("RATE_C_49");
        }
        if (rule50RatePercent(rateChange)) {
            problems.add("RATE_C_50");
        }
        if (rule51LimitAmount(rateChange)) {
            problems.add("RATE_C_51");
        }
        if (rule52Amount(rateChange)) {
            problems.add("RATE_C_52");
        }
        if (rule53Term(rateChange)) {
            problems.add("RATE_C_53");
        }
        if (rule54Attempts(rateChange)) {
            problems.add("RATE_C_54");
        }
        if (rule55Priority(rateChange)) {
            problems.add("RATE_C_55");
        }
        if (rule56Score(rateChange)) {
            problems.add("RATE_C_56");
        }
        if (rule57FeeAmount(rateChange)) {
            problems.add("RATE_C_57");
        }
        if (rule58RatePercent(rateChange)) {
            problems.add("RATE_C_58");
        }
        if (rule59LimitAmount(rateChange)) {
            problems.add("RATE_C_59");
        }
        if (rule60Amount(rateChange)) {
            problems.add("RATE_C_60");
        }
        if (rule61Term(rateChange)) {
            problems.add("RATE_C_61");
        }
        if (rule62Attempts(rateChange)) {
            problems.add("RATE_C_62");
        }
        if (rule63Priority(rateChange)) {
            problems.add("RATE_C_63");
        }
        if (rule64Score(rateChange)) {
            problems.add("RATE_C_64");
        }
        if (rule65FeeAmount(rateChange)) {
            problems.add("RATE_C_65");
        }
        if (rule66RatePercent(rateChange)) {
            problems.add("RATE_C_66");
        }
        if (rule67LimitAmount(rateChange)) {
            problems.add("RATE_C_67");
        }
        if (rule68Amount(rateChange)) {
            problems.add("RATE_C_68");
        }
        if (rule69Term(rateChange)) {
            problems.add("RATE_C_69");
        }
        if (rule70Attempts(rateChange)) {
            problems.add("RATE_C_70");
        }
        if (rule71Priority(rateChange)) {
            problems.add("RATE_C_71");
        }
        if (rule72Score(rateChange)) {
            problems.add("RATE_C_72");
        }
        if (rule73FeeAmount(rateChange)) {
            problems.add("RATE_C_73");
        }
        if (rule74RatePercent(rateChange)) {
            problems.add("RATE_C_74");
        }
        if (rule75LimitAmount(rateChange)) {
            problems.add("RATE_C_75");
        }
        if (rule76Amount(rateChange)) {
            problems.add("RATE_C_76");
        }
        if (rule77Term(rateChange)) {
            problems.add("RATE_C_77");
        }
        if (rule78Attempts(rateChange)) {
            problems.add("RATE_C_78");
        }
        if (rule79Priority(rateChange)) {
            problems.add("RATE_C_79");
        }
        if (rule80Score(rateChange)) {
            problems.add("RATE_C_80");
        }
        if (rule81FeeAmount(rateChange)) {
            problems.add("RATE_C_81");
        }
        if (rule82RatePercent(rateChange)) {
            problems.add("RATE_C_82");
        }
        if (rule83LimitAmount(rateChange)) {
            problems.add("RATE_C_83");
        }
        if (rule84Amount(rateChange)) {
            problems.add("RATE_C_84");
        }
        if (rule85Term(rateChange)) {
            problems.add("RATE_C_85");
        }
        if (rule86Attempts(rateChange)) {
            problems.add("RATE_C_86");
        }
        if (rule87Priority(rateChange)) {
            problems.add("RATE_C_87");
        }
        if (rule88Score(rateChange)) {
            problems.add("RATE_C_88");
        }
        if (rule89FeeAmount(rateChange)) {
            problems.add("RATE_C_89");
        }
        if (rule90RatePercent(rateChange)) {
            problems.add("RATE_C_90");
        }
        if (rule91LimitAmount(rateChange)) {
            problems.add("RATE_C_91");
        }
        if (rule92Amount(rateChange)) {
            problems.add("RATE_C_92");
        }
        if (rule93Term(rateChange)) {
            problems.add("RATE_C_93");
        }
        if (rule94Attempts(rateChange)) {
            problems.add("RATE_C_94");
        }
        if (rule95Priority(rateChange)) {
            problems.add("RATE_C_95");
        }
        if (rule96Score(rateChange)) {
            problems.add("RATE_C_96");
        }
        if (rule97FeeAmount(rateChange)) {
            problems.add("RATE_C_97");
        }
        return problems;
    }

    /** RATE_C_01: feeAmount > 25000. */
    boolean rule1FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RATE_C_02: ratePercent < 10.73. */
    boolean rule2RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("10.73")) < 0;
    }

    /** RATE_C_03: limitAmount >= 2500. */
    boolean rule3LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RATE_C_04: amount > 10000. */
    boolean rule4Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RATE_C_05: term >= 17. */
    boolean rule5Term(RateChange rateChange) {
        return rateChange.getTerm() >= 17;
    }

    /** RATE_C_06: attempts >= 18. */
    boolean rule6Attempts(RateChange rateChange) {
        return rateChange.getAttempts() >= 18;
    }

    /** RATE_C_07: priority > 20. */
    boolean rule7Priority(RateChange rateChange) {
        return rateChange.getPriority() > 20;
    }

    /** RATE_C_08: score >= 27. */
    boolean rule8Score(RateChange rateChange) {
        return rateChange.getScore() >= 27;
    }

    /** RATE_C_09: feeAmount > 5000. */
    boolean rule9FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RATE_C_10: ratePercent >= 27.28. */
    boolean rule10RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("27.28")) >= 0;
    }

    /** RATE_C_11: limitAmount >= 2500. */
    boolean rule11LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RATE_C_12: amount < 500. */
    boolean rule12Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RATE_C_13: term > 36. */
    boolean rule13Term(RateChange rateChange) {
        return rateChange.getTerm() > 36;
    }

    /** RATE_C_14: attempts > 18. */
    boolean rule14Attempts(RateChange rateChange) {
        return rateChange.getAttempts() > 18;
    }

    /** RATE_C_15: priority < 29. */
    boolean rule15Priority(RateChange rateChange) {
        return rateChange.getPriority() < 29;
    }

    /** RATE_C_16: score >= 6. */
    boolean rule16Score(RateChange rateChange) {
        return rateChange.getScore() >= 6;
    }

    /** RATE_C_17: feeAmount > 2500. */
    boolean rule17FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RATE_C_18: ratePercent < 8.44. */
    boolean rule18RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("8.44")) < 0;
    }

    /** RATE_C_19: limitAmount >= 25000. */
    boolean rule19LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RATE_C_20: amount < 250. */
    boolean rule20Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RATE_C_21: term > 26. */
    boolean rule21Term(RateChange rateChange) {
        return rateChange.getTerm() > 26;
    }

    /** RATE_C_22: attempts < 21. */
    boolean rule22Attempts(RateChange rateChange) {
        return rateChange.getAttempts() < 21;
    }

    /** RATE_C_23: priority >= 25. */
    boolean rule23Priority(RateChange rateChange) {
        return rateChange.getPriority() >= 25;
    }

    /** RATE_C_24: score > 16. */
    boolean rule24Score(RateChange rateChange) {
        return rateChange.getScore() > 16;
    }

    /** RATE_C_25: feeAmount >= 1000. */
    boolean rule25FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RATE_C_26: ratePercent < 25.28. */
    boolean rule26RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("25.28")) < 0;
    }

    /** RATE_C_27: limitAmount < 500. */
    boolean rule27LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RATE_C_28: amount >= 2500. */
    boolean rule28Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RATE_C_29: term >= 26. */
    boolean rule29Term(RateChange rateChange) {
        return rateChange.getTerm() >= 26;
    }

    /** RATE_C_30: attempts >= 28. */
    boolean rule30Attempts(RateChange rateChange) {
        return rateChange.getAttempts() >= 28;
    }

    /** RATE_C_31: priority < 28. */
    boolean rule31Priority(RateChange rateChange) {
        return rateChange.getPriority() < 28;
    }

    /** RATE_C_32: score >= 16. */
    boolean rule32Score(RateChange rateChange) {
        return rateChange.getScore() >= 16;
    }

    /** RATE_C_33: feeAmount >= 5000. */
    boolean rule33FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RATE_C_34: ratePercent < 3.42. */
    boolean rule34RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("3.42")) < 0;
    }

    /** RATE_C_35: limitAmount >= 10000. */
    boolean rule35LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RATE_C_36: amount >= 10000. */
    boolean rule36Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RATE_C_37: term >= 37. */
    boolean rule37Term(RateChange rateChange) {
        return rateChange.getTerm() >= 37;
    }

    /** RATE_C_38: attempts >= 2. */
    boolean rule38Attempts(RateChange rateChange) {
        return rateChange.getAttempts() >= 2;
    }

    /** RATE_C_39: priority >= 40. */
    boolean rule39Priority(RateChange rateChange) {
        return rateChange.getPriority() >= 40;
    }

    /** RATE_C_40: score < 38. */
    boolean rule40Score(RateChange rateChange) {
        return rateChange.getScore() < 38;
    }

    /** RATE_C_41: feeAmount >= 5000. */
    boolean rule41FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RATE_C_42: ratePercent >= 11.93. */
    boolean rule42RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("11.93")) >= 0;
    }

    /** RATE_C_43: limitAmount >= 25000. */
    boolean rule43LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** RATE_C_44: amount < 250. */
    boolean rule44Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RATE_C_45: term >= 37. */
    boolean rule45Term(RateChange rateChange) {
        return rateChange.getTerm() >= 37;
    }

    /** RATE_C_46: attempts >= 36. */
    boolean rule46Attempts(RateChange rateChange) {
        return rateChange.getAttempts() >= 36;
    }

    /** RATE_C_47: priority >= 6. */
    boolean rule47Priority(RateChange rateChange) {
        return rateChange.getPriority() >= 6;
    }

    /** RATE_C_48: score >= 27. */
    boolean rule48Score(RateChange rateChange) {
        return rateChange.getScore() >= 27;
    }

    /** RATE_C_49: feeAmount > 2500. */
    boolean rule49FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** RATE_C_50: ratePercent >= 2.5. */
    boolean rule50RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("2.5")) >= 0;
    }

    /** RATE_C_51: limitAmount > 250. */
    boolean rule51LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RATE_C_52: amount < 2500. */
    boolean rule52Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** RATE_C_53: term < 24. */
    boolean rule53Term(RateChange rateChange) {
        return rateChange.getTerm() < 24;
    }

    /** RATE_C_54: attempts >= 15. */
    boolean rule54Attempts(RateChange rateChange) {
        return rateChange.getAttempts() >= 15;
    }

    /** RATE_C_55: priority > 17. */
    boolean rule55Priority(RateChange rateChange) {
        return rateChange.getPriority() > 17;
    }

    /** RATE_C_56: score < 29. */
    boolean rule56Score(RateChange rateChange) {
        return rateChange.getScore() < 29;
    }

    /** RATE_C_57: feeAmount < 500. */
    boolean rule57FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RATE_C_58: ratePercent > 8.98. */
    boolean rule58RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("8.98")) > 0;
    }

    /** RATE_C_59: limitAmount > 1000. */
    boolean rule59LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** RATE_C_60: amount > 250. */
    boolean rule60Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** RATE_C_61: term < 25. */
    boolean rule61Term(RateChange rateChange) {
        return rateChange.getTerm() < 25;
    }

    /** RATE_C_62: attempts > 30. */
    boolean rule62Attempts(RateChange rateChange) {
        return rateChange.getAttempts() > 30;
    }

    /** RATE_C_63: priority >= 40. */
    boolean rule63Priority(RateChange rateChange) {
        return rateChange.getPriority() >= 40;
    }

    /** RATE_C_64: score > 28. */
    boolean rule64Score(RateChange rateChange) {
        return rateChange.getScore() > 28;
    }

    /** RATE_C_65: feeAmount >= 2500. */
    boolean rule65FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** RATE_C_66: ratePercent > 2.44. */
    boolean rule66RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("2.44")) > 0;
    }

    /** RATE_C_67: limitAmount > 10000. */
    boolean rule67LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RATE_C_68: amount >= 1000. */
    boolean rule68Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** RATE_C_69: term >= 18. */
    boolean rule69Term(RateChange rateChange) {
        return rateChange.getTerm() >= 18;
    }

    /** RATE_C_70: attempts < 35. */
    boolean rule70Attempts(RateChange rateChange) {
        return rateChange.getAttempts() < 35;
    }

    /** RATE_C_71: priority > 15. */
    boolean rule71Priority(RateChange rateChange) {
        return rateChange.getPriority() > 15;
    }

    /** RATE_C_72: score >= 19. */
    boolean rule72Score(RateChange rateChange) {
        return rateChange.getScore() >= 19;
    }

    /** RATE_C_73: feeAmount > 25000. */
    boolean rule73FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** RATE_C_74: ratePercent >= 21.66. */
    boolean rule74RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("21.66")) >= 0;
    }

    /** RATE_C_75: limitAmount < 500. */
    boolean rule75LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** RATE_C_76: amount >= 10000. */
    boolean rule76Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RATE_C_77: term < 40. */
    boolean rule77Term(RateChange rateChange) {
        return rateChange.getTerm() < 40;
    }

    /** RATE_C_78: attempts >= 32. */
    boolean rule78Attempts(RateChange rateChange) {
        return rateChange.getAttempts() >= 32;
    }

    /** RATE_C_79: priority > 6. */
    boolean rule79Priority(RateChange rateChange) {
        return rateChange.getPriority() > 6;
    }

    /** RATE_C_80: score >= 29. */
    boolean rule80Score(RateChange rateChange) {
        return rateChange.getScore() >= 29;
    }

    /** RATE_C_81: feeAmount >= 10000. */
    boolean rule81FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** RATE_C_82: ratePercent < 19.8. */
    boolean rule82RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("19.8")) < 0;
    }

    /** RATE_C_83: limitAmount > 5000. */
    boolean rule83LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** RATE_C_84: amount > 10000. */
    boolean rule84Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** RATE_C_85: term > 8. */
    boolean rule85Term(RateChange rateChange) {
        return rateChange.getTerm() > 8;
    }

    /** RATE_C_86: attempts >= 26. */
    boolean rule86Attempts(RateChange rateChange) {
        return rateChange.getAttempts() >= 26;
    }

    /** RATE_C_87: priority < 37. */
    boolean rule87Priority(RateChange rateChange) {
        return rateChange.getPriority() < 37;
    }

    /** RATE_C_88: score >= 35. */
    boolean rule88Score(RateChange rateChange) {
        return rateChange.getScore() >= 35;
    }

    /** RATE_C_89: feeAmount < 250. */
    boolean rule89FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RATE_C_90: ratePercent < 4.43. */
    boolean rule90RatePercent(RateChange rateChange) {
        return rateChange.getRatePercent() != null && rateChange.getRatePercent().compareTo(new BigDecimal("4.43")) < 0;
    }

    /** RATE_C_91: limitAmount < 250. */
    boolean rule91LimitAmount(RateChange rateChange) {
        return rateChange.getLimitAmount() != null && rateChange.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** RATE_C_92: amount >= 5000. */
    boolean rule92Amount(RateChange rateChange) {
        return rateChange.getAmount() != null && rateChange.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** RATE_C_93: term >= 2. */
    boolean rule93Term(RateChange rateChange) {
        return rateChange.getTerm() >= 2;
    }

    /** RATE_C_94: attempts > 13. */
    boolean rule94Attempts(RateChange rateChange) {
        return rateChange.getAttempts() > 13;
    }

    /** RATE_C_95: priority < 20. */
    boolean rule95Priority(RateChange rateChange) {
        return rateChange.getPriority() < 20;
    }

    /** RATE_C_96: score > 14. */
    boolean rule96Score(RateChange rateChange) {
        return rateChange.getScore() > 14;
    }

    /** RATE_C_97: feeAmount > 25000. */
    boolean rule97FeeAmount(RateChange rateChange) {
        return rateChange.getFeeAmount() != null && rateChange.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }
}

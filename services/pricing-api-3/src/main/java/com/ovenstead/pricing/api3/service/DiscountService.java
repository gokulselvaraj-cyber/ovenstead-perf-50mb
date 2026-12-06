package com.ovenstead.pricing.api3.service;

import com.ovenstead.pricing.api3.domain.Discount;
import com.ovenstead.pricing.api3.repository.DiscountRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Discount. Thresholds agreed with the pricing product owner. */
public class DiscountService {

    private final DiscountRepository repository;

    public DiscountService(DiscountRepository repository) {
        this.repository = repository;
    }

    public Discount create(Discount discount) {
        List<String> problems = validate(discount);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(discount);
    }

    public List<String> validate(Discount discount) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(discount)) {
            problems.add("DISCOU_01");
        }
        if (rule2Amount(discount)) {
            problems.add("DISCOU_02");
        }
        if (rule3Term(discount)) {
            problems.add("DISCOU_03");
        }
        if (rule4RatePercent(discount)) {
            problems.add("DISCOU_04");
        }
        if (rule5LimitAmount(discount)) {
            problems.add("DISCOU_05");
        }
        if (rule6Score(discount)) {
            problems.add("DISCOU_06");
        }
        if (rule7Priority(discount)) {
            problems.add("DISCOU_07");
        }
        if (rule8Attempts(discount)) {
            problems.add("DISCOU_08");
        }
        if (rule9FeeAmount(discount)) {
            problems.add("DISCOU_09");
        }
        if (rule10Amount(discount)) {
            problems.add("DISCOU_10");
        }
        if (rule11Term(discount)) {
            problems.add("DISCOU_11");
        }
        if (rule12RatePercent(discount)) {
            problems.add("DISCOU_12");
        }
        if (rule13LimitAmount(discount)) {
            problems.add("DISCOU_13");
        }
        if (rule14Score(discount)) {
            problems.add("DISCOU_14");
        }
        if (rule15Priority(discount)) {
            problems.add("DISCOU_15");
        }
        if (rule16Attempts(discount)) {
            problems.add("DISCOU_16");
        }
        if (rule17FeeAmount(discount)) {
            problems.add("DISCOU_17");
        }
        if (rule18Amount(discount)) {
            problems.add("DISCOU_18");
        }
        if (rule19Term(discount)) {
            problems.add("DISCOU_19");
        }
        if (rule20RatePercent(discount)) {
            problems.add("DISCOU_20");
        }
        if (rule21LimitAmount(discount)) {
            problems.add("DISCOU_21");
        }
        if (rule22Score(discount)) {
            problems.add("DISCOU_22");
        }
        if (rule23Priority(discount)) {
            problems.add("DISCOU_23");
        }
        if (rule24Attempts(discount)) {
            problems.add("DISCOU_24");
        }
        if (rule25FeeAmount(discount)) {
            problems.add("DISCOU_25");
        }
        if (rule26Amount(discount)) {
            problems.add("DISCOU_26");
        }
        if (rule27Term(discount)) {
            problems.add("DISCOU_27");
        }
        if (rule28RatePercent(discount)) {
            problems.add("DISCOU_28");
        }
        if (rule29LimitAmount(discount)) {
            problems.add("DISCOU_29");
        }
        if (rule30Score(discount)) {
            problems.add("DISCOU_30");
        }
        if (rule31Priority(discount)) {
            problems.add("DISCOU_31");
        }
        if (rule32Attempts(discount)) {
            problems.add("DISCOU_32");
        }
        if (rule33FeeAmount(discount)) {
            problems.add("DISCOU_33");
        }
        if (rule34Amount(discount)) {
            problems.add("DISCOU_34");
        }
        if (rule35Term(discount)) {
            problems.add("DISCOU_35");
        }
        if (rule36RatePercent(discount)) {
            problems.add("DISCOU_36");
        }
        if (rule37LimitAmount(discount)) {
            problems.add("DISCOU_37");
        }
        if (rule38Score(discount)) {
            problems.add("DISCOU_38");
        }
        if (rule39Priority(discount)) {
            problems.add("DISCOU_39");
        }
        if (rule40Attempts(discount)) {
            problems.add("DISCOU_40");
        }
        if (rule41FeeAmount(discount)) {
            problems.add("DISCOU_41");
        }
        if (rule42Amount(discount)) {
            problems.add("DISCOU_42");
        }
        if (rule43Term(discount)) {
            problems.add("DISCOU_43");
        }
        if (rule44RatePercent(discount)) {
            problems.add("DISCOU_44");
        }
        if (rule45LimitAmount(discount)) {
            problems.add("DISCOU_45");
        }
        if (rule46Score(discount)) {
            problems.add("DISCOU_46");
        }
        if (rule47Priority(discount)) {
            problems.add("DISCOU_47");
        }
        if (rule48Attempts(discount)) {
            problems.add("DISCOU_48");
        }
        if (rule49FeeAmount(discount)) {
            problems.add("DISCOU_49");
        }
        if (rule50Amount(discount)) {
            problems.add("DISCOU_50");
        }
        if (rule51Term(discount)) {
            problems.add("DISCOU_51");
        }
        if (rule52RatePercent(discount)) {
            problems.add("DISCOU_52");
        }
        if (rule53LimitAmount(discount)) {
            problems.add("DISCOU_53");
        }
        if (rule54Score(discount)) {
            problems.add("DISCOU_54");
        }
        if (rule55Priority(discount)) {
            problems.add("DISCOU_55");
        }
        if (rule56Attempts(discount)) {
            problems.add("DISCOU_56");
        }
        if (rule57FeeAmount(discount)) {
            problems.add("DISCOU_57");
        }
        if (rule58Amount(discount)) {
            problems.add("DISCOU_58");
        }
        if (rule59Term(discount)) {
            problems.add("DISCOU_59");
        }
        if (rule60RatePercent(discount)) {
            problems.add("DISCOU_60");
        }
        if (rule61LimitAmount(discount)) {
            problems.add("DISCOU_61");
        }
        if (rule62Score(discount)) {
            problems.add("DISCOU_62");
        }
        if (rule63Priority(discount)) {
            problems.add("DISCOU_63");
        }
        if (rule64Attempts(discount)) {
            problems.add("DISCOU_64");
        }
        if (rule65FeeAmount(discount)) {
            problems.add("DISCOU_65");
        }
        if (rule66Amount(discount)) {
            problems.add("DISCOU_66");
        }
        if (rule67Term(discount)) {
            problems.add("DISCOU_67");
        }
        if (rule68RatePercent(discount)) {
            problems.add("DISCOU_68");
        }
        if (rule69LimitAmount(discount)) {
            problems.add("DISCOU_69");
        }
        if (rule70Score(discount)) {
            problems.add("DISCOU_70");
        }
        if (rule71Priority(discount)) {
            problems.add("DISCOU_71");
        }
        if (rule72Attempts(discount)) {
            problems.add("DISCOU_72");
        }
        if (rule73FeeAmount(discount)) {
            problems.add("DISCOU_73");
        }
        if (rule74Amount(discount)) {
            problems.add("DISCOU_74");
        }
        if (rule75Term(discount)) {
            problems.add("DISCOU_75");
        }
        if (rule76RatePercent(discount)) {
            problems.add("DISCOU_76");
        }
        if (rule77LimitAmount(discount)) {
            problems.add("DISCOU_77");
        }
        if (rule78Score(discount)) {
            problems.add("DISCOU_78");
        }
        if (rule79Priority(discount)) {
            problems.add("DISCOU_79");
        }
        if (rule80Attempts(discount)) {
            problems.add("DISCOU_80");
        }
        if (rule81FeeAmount(discount)) {
            problems.add("DISCOU_81");
        }
        if (rule82Amount(discount)) {
            problems.add("DISCOU_82");
        }
        if (rule83Term(discount)) {
            problems.add("DISCOU_83");
        }
        if (rule84RatePercent(discount)) {
            problems.add("DISCOU_84");
        }
        if (rule85LimitAmount(discount)) {
            problems.add("DISCOU_85");
        }
        if (rule86Score(discount)) {
            problems.add("DISCOU_86");
        }
        if (rule87Priority(discount)) {
            problems.add("DISCOU_87");
        }
        if (rule88Attempts(discount)) {
            problems.add("DISCOU_88");
        }
        if (rule89FeeAmount(discount)) {
            problems.add("DISCOU_89");
        }
        if (rule90Amount(discount)) {
            problems.add("DISCOU_90");
        }
        if (rule91Term(discount)) {
            problems.add("DISCOU_91");
        }
        if (rule92RatePercent(discount)) {
            problems.add("DISCOU_92");
        }
        if (rule93LimitAmount(discount)) {
            problems.add("DISCOU_93");
        }
        if (rule94Score(discount)) {
            problems.add("DISCOU_94");
        }
        if (rule95Priority(discount)) {
            problems.add("DISCOU_95");
        }
        if (rule96Attempts(discount)) {
            problems.add("DISCOU_96");
        }
        if (rule97FeeAmount(discount)) {
            problems.add("DISCOU_97");
        }
        return problems;
    }

    /** DISCOU_01: feeAmount >= 1000. */
    boolean rule1FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISCOU_02: amount >= 250. */
    boolean rule2Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DISCOU_03: term >= 31. */
    boolean rule3Term(Discount discount) {
        return discount.getTerm() >= 31;
    }

    /** DISCOU_04: ratePercent < 23.77. */
    boolean rule4RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("23.77")) < 0;
    }

    /** DISCOU_05: limitAmount > 1000. */
    boolean rule5LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DISCOU_06: score < 33. */
    boolean rule6Score(Discount discount) {
        return discount.getScore() < 33;
    }

    /** DISCOU_07: priority >= 18. */
    boolean rule7Priority(Discount discount) {
        return discount.getPriority() >= 18;
    }

    /** DISCOU_08: attempts > 6. */
    boolean rule8Attempts(Discount discount) {
        return discount.getAttempts() > 6;
    }

    /** DISCOU_09: feeAmount > 1000. */
    boolean rule9FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DISCOU_10: amount > 10000. */
    boolean rule10Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISCOU_11: term > 7. */
    boolean rule11Term(Discount discount) {
        return discount.getTerm() > 7;
    }

    /** DISCOU_12: ratePercent > 5.16. */
    boolean rule12RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("5.16")) > 0;
    }

    /** DISCOU_13: limitAmount < 250. */
    boolean rule13LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DISCOU_14: score > 31. */
    boolean rule14Score(Discount discount) {
        return discount.getScore() > 31;
    }

    /** DISCOU_15: priority >= 29. */
    boolean rule15Priority(Discount discount) {
        return discount.getPriority() >= 29;
    }

    /** DISCOU_16: attempts > 35. */
    boolean rule16Attempts(Discount discount) {
        return discount.getAttempts() > 35;
    }

    /** DISCOU_17: feeAmount < 10000. */
    boolean rule17FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISCOU_18: amount >= 25000. */
    boolean rule18Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISCOU_19: term > 33. */
    boolean rule19Term(Discount discount) {
        return discount.getTerm() > 33;
    }

    /** DISCOU_20: ratePercent >= 23.25. */
    boolean rule20RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("23.25")) >= 0;
    }

    /** DISCOU_21: limitAmount >= 10000. */
    boolean rule21LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DISCOU_22: score < 10. */
    boolean rule22Score(Discount discount) {
        return discount.getScore() < 10;
    }

    /** DISCOU_23: priority >= 7. */
    boolean rule23Priority(Discount discount) {
        return discount.getPriority() >= 7;
    }

    /** DISCOU_24: attempts > 32. */
    boolean rule24Attempts(Discount discount) {
        return discount.getAttempts() > 32;
    }

    /** DISCOU_25: feeAmount < 1000. */
    boolean rule25FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DISCOU_26: amount < 5000. */
    boolean rule26Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISCOU_27: term < 15. */
    boolean rule27Term(Discount discount) {
        return discount.getTerm() < 15;
    }

    /** DISCOU_28: ratePercent > 1.85. */
    boolean rule28RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("1.85")) > 0;
    }

    /** DISCOU_29: limitAmount < 1000. */
    boolean rule29LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DISCOU_30: score < 38. */
    boolean rule30Score(Discount discount) {
        return discount.getScore() < 38;
    }

    /** DISCOU_31: priority >= 8. */
    boolean rule31Priority(Discount discount) {
        return discount.getPriority() >= 8;
    }

    /** DISCOU_32: attempts < 13. */
    boolean rule32Attempts(Discount discount) {
        return discount.getAttempts() < 13;
    }

    /** DISCOU_33: feeAmount > 250. */
    boolean rule33FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DISCOU_34: amount > 5000. */
    boolean rule34Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISCOU_35: term > 14. */
    boolean rule35Term(Discount discount) {
        return discount.getTerm() > 14;
    }

    /** DISCOU_36: ratePercent >= 10.77. */
    boolean rule36RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("10.77")) >= 0;
    }

    /** DISCOU_37: limitAmount > 2500. */
    boolean rule37LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DISCOU_38: score >= 16. */
    boolean rule38Score(Discount discount) {
        return discount.getScore() >= 16;
    }

    /** DISCOU_39: priority < 30. */
    boolean rule39Priority(Discount discount) {
        return discount.getPriority() < 30;
    }

    /** DISCOU_40: attempts > 21. */
    boolean rule40Attempts(Discount discount) {
        return discount.getAttempts() > 21;
    }

    /** DISCOU_41: feeAmount >= 500. */
    boolean rule41FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISCOU_42: amount < 25000. */
    boolean rule42Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DISCOU_43: term > 25. */
    boolean rule43Term(Discount discount) {
        return discount.getTerm() > 25;
    }

    /** DISCOU_44: ratePercent >= 4.6. */
    boolean rule44RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("4.6")) >= 0;
    }

    /** DISCOU_45: limitAmount < 2500. */
    boolean rule45LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISCOU_46: score < 20. */
    boolean rule46Score(Discount discount) {
        return discount.getScore() < 20;
    }

    /** DISCOU_47: priority > 33. */
    boolean rule47Priority(Discount discount) {
        return discount.getPriority() > 33;
    }

    /** DISCOU_48: attempts < 32. */
    boolean rule48Attempts(Discount discount) {
        return discount.getAttempts() < 32;
    }

    /** DISCOU_49: feeAmount < 250. */
    boolean rule49FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DISCOU_50: amount >= 1000. */
    boolean rule50Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISCOU_51: term >= 27. */
    boolean rule51Term(Discount discount) {
        return discount.getTerm() >= 27;
    }

    /** DISCOU_52: ratePercent > 22.9. */
    boolean rule52RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("22.9")) > 0;
    }

    /** DISCOU_53: limitAmount >= 10000. */
    boolean rule53LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DISCOU_54: score < 24. */
    boolean rule54Score(Discount discount) {
        return discount.getScore() < 24;
    }

    /** DISCOU_55: priority >= 5. */
    boolean rule55Priority(Discount discount) {
        return discount.getPriority() >= 5;
    }

    /** DISCOU_56: attempts >= 16. */
    boolean rule56Attempts(Discount discount) {
        return discount.getAttempts() >= 16;
    }

    /** DISCOU_57: feeAmount > 25000. */
    boolean rule57FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISCOU_58: amount >= 1000. */
    boolean rule58Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISCOU_59: term > 10. */
    boolean rule59Term(Discount discount) {
        return discount.getTerm() > 10;
    }

    /** DISCOU_60: ratePercent >= 9.75. */
    boolean rule60RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("9.75")) >= 0;
    }

    /** DISCOU_61: limitAmount < 10000. */
    boolean rule61LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISCOU_62: score < 20. */
    boolean rule62Score(Discount discount) {
        return discount.getScore() < 20;
    }

    /** DISCOU_63: priority >= 7. */
    boolean rule63Priority(Discount discount) {
        return discount.getPriority() >= 7;
    }

    /** DISCOU_64: attempts < 21. */
    boolean rule64Attempts(Discount discount) {
        return discount.getAttempts() < 21;
    }

    /** DISCOU_65: feeAmount > 250. */
    boolean rule65FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DISCOU_66: amount < 10000. */
    boolean rule66Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISCOU_67: term >= 2. */
    boolean rule67Term(Discount discount) {
        return discount.getTerm() >= 2;
    }

    /** DISCOU_68: ratePercent < 5.34. */
    boolean rule68RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("5.34")) < 0;
    }

    /** DISCOU_69: limitAmount < 1000. */
    boolean rule69LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DISCOU_70: score > 38. */
    boolean rule70Score(Discount discount) {
        return discount.getScore() > 38;
    }

    /** DISCOU_71: priority >= 36. */
    boolean rule71Priority(Discount discount) {
        return discount.getPriority() >= 36;
    }

    /** DISCOU_72: attempts < 40. */
    boolean rule72Attempts(Discount discount) {
        return discount.getAttempts() < 40;
    }

    /** DISCOU_73: feeAmount < 10000. */
    boolean rule73FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISCOU_74: amount > 10000. */
    boolean rule74Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISCOU_75: term > 39. */
    boolean rule75Term(Discount discount) {
        return discount.getTerm() > 39;
    }

    /** DISCOU_76: ratePercent < 2.99. */
    boolean rule76RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("2.99")) < 0;
    }

    /** DISCOU_77: limitAmount > 5000. */
    boolean rule77LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISCOU_78: score < 22. */
    boolean rule78Score(Discount discount) {
        return discount.getScore() < 22;
    }

    /** DISCOU_79: priority < 40. */
    boolean rule79Priority(Discount discount) {
        return discount.getPriority() < 40;
    }

    /** DISCOU_80: attempts < 13. */
    boolean rule80Attempts(Discount discount) {
        return discount.getAttempts() < 13;
    }

    /** DISCOU_81: feeAmount >= 5000. */
    boolean rule81FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DISCOU_82: amount < 25000. */
    boolean rule82Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DISCOU_83: term > 10. */
    boolean rule83Term(Discount discount) {
        return discount.getTerm() > 10;
    }

    /** DISCOU_84: ratePercent < 14.72. */
    boolean rule84RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("14.72")) < 0;
    }

    /** DISCOU_85: limitAmount < 2500. */
    boolean rule85LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISCOU_86: score < 6. */
    boolean rule86Score(Discount discount) {
        return discount.getScore() < 6;
    }

    /** DISCOU_87: priority >= 34. */
    boolean rule87Priority(Discount discount) {
        return discount.getPriority() >= 34;
    }

    /** DISCOU_88: attempts > 39. */
    boolean rule88Attempts(Discount discount) {
        return discount.getAttempts() > 39;
    }

    /** DISCOU_89: feeAmount > 1000. */
    boolean rule89FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DISCOU_90: amount >= 1000. */
    boolean rule90Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISCOU_91: term > 7. */
    boolean rule91Term(Discount discount) {
        return discount.getTerm() > 7;
    }

    /** DISCOU_92: ratePercent >= 20.29. */
    boolean rule92RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("20.29")) >= 0;
    }

    /** DISCOU_93: limitAmount >= 5000. */
    boolean rule93LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DISCOU_94: score > 11. */
    boolean rule94Score(Discount discount) {
        return discount.getScore() > 11;
    }

    /** DISCOU_95: priority > 32. */
    boolean rule95Priority(Discount discount) {
        return discount.getPriority() > 32;
    }

    /** DISCOU_96: attempts > 11. */
    boolean rule96Attempts(Discount discount) {
        return discount.getAttempts() > 11;
    }

    /** DISCOU_97: feeAmount < 5000. */
    boolean rule97FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }
}

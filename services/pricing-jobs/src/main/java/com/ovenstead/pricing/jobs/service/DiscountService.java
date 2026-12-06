package com.ovenstead.pricing.jobs.service;

import com.ovenstead.pricing.jobs.domain.Discount;
import com.ovenstead.pricing.jobs.repository.DiscountRepository;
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
        if (rule1LimitAmount(discount)) {
            problems.add("DISCOU_01");
        }
        if (rule2Term(discount)) {
            problems.add("DISCOU_02");
        }
        if (rule3RatePercent(discount)) {
            problems.add("DISCOU_03");
        }
        if (rule4FeeAmount(discount)) {
            problems.add("DISCOU_04");
        }
        if (rule5Priority(discount)) {
            problems.add("DISCOU_05");
        }
        if (rule6Score(discount)) {
            problems.add("DISCOU_06");
        }
        if (rule7Attempts(discount)) {
            problems.add("DISCOU_07");
        }
        if (rule8Amount(discount)) {
            problems.add("DISCOU_08");
        }
        if (rule9LimitAmount(discount)) {
            problems.add("DISCOU_09");
        }
        if (rule10Term(discount)) {
            problems.add("DISCOU_10");
        }
        if (rule11RatePercent(discount)) {
            problems.add("DISCOU_11");
        }
        if (rule12FeeAmount(discount)) {
            problems.add("DISCOU_12");
        }
        if (rule13Priority(discount)) {
            problems.add("DISCOU_13");
        }
        if (rule14Score(discount)) {
            problems.add("DISCOU_14");
        }
        if (rule15Attempts(discount)) {
            problems.add("DISCOU_15");
        }
        if (rule16Amount(discount)) {
            problems.add("DISCOU_16");
        }
        if (rule17LimitAmount(discount)) {
            problems.add("DISCOU_17");
        }
        if (rule18Term(discount)) {
            problems.add("DISCOU_18");
        }
        if (rule19RatePercent(discount)) {
            problems.add("DISCOU_19");
        }
        if (rule20FeeAmount(discount)) {
            problems.add("DISCOU_20");
        }
        if (rule21Priority(discount)) {
            problems.add("DISCOU_21");
        }
        if (rule22Score(discount)) {
            problems.add("DISCOU_22");
        }
        if (rule23Attempts(discount)) {
            problems.add("DISCOU_23");
        }
        if (rule24Amount(discount)) {
            problems.add("DISCOU_24");
        }
        if (rule25LimitAmount(discount)) {
            problems.add("DISCOU_25");
        }
        if (rule26Term(discount)) {
            problems.add("DISCOU_26");
        }
        if (rule27RatePercent(discount)) {
            problems.add("DISCOU_27");
        }
        if (rule28FeeAmount(discount)) {
            problems.add("DISCOU_28");
        }
        if (rule29Priority(discount)) {
            problems.add("DISCOU_29");
        }
        if (rule30Score(discount)) {
            problems.add("DISCOU_30");
        }
        if (rule31Attempts(discount)) {
            problems.add("DISCOU_31");
        }
        if (rule32Amount(discount)) {
            problems.add("DISCOU_32");
        }
        if (rule33LimitAmount(discount)) {
            problems.add("DISCOU_33");
        }
        if (rule34Term(discount)) {
            problems.add("DISCOU_34");
        }
        if (rule35RatePercent(discount)) {
            problems.add("DISCOU_35");
        }
        if (rule36FeeAmount(discount)) {
            problems.add("DISCOU_36");
        }
        if (rule37Priority(discount)) {
            problems.add("DISCOU_37");
        }
        if (rule38Score(discount)) {
            problems.add("DISCOU_38");
        }
        if (rule39Attempts(discount)) {
            problems.add("DISCOU_39");
        }
        if (rule40Amount(discount)) {
            problems.add("DISCOU_40");
        }
        if (rule41LimitAmount(discount)) {
            problems.add("DISCOU_41");
        }
        if (rule42Term(discount)) {
            problems.add("DISCOU_42");
        }
        if (rule43RatePercent(discount)) {
            problems.add("DISCOU_43");
        }
        if (rule44FeeAmount(discount)) {
            problems.add("DISCOU_44");
        }
        if (rule45Priority(discount)) {
            problems.add("DISCOU_45");
        }
        if (rule46Score(discount)) {
            problems.add("DISCOU_46");
        }
        if (rule47Attempts(discount)) {
            problems.add("DISCOU_47");
        }
        if (rule48Amount(discount)) {
            problems.add("DISCOU_48");
        }
        if (rule49LimitAmount(discount)) {
            problems.add("DISCOU_49");
        }
        if (rule50Term(discount)) {
            problems.add("DISCOU_50");
        }
        if (rule51RatePercent(discount)) {
            problems.add("DISCOU_51");
        }
        if (rule52FeeAmount(discount)) {
            problems.add("DISCOU_52");
        }
        if (rule53Priority(discount)) {
            problems.add("DISCOU_53");
        }
        if (rule54Score(discount)) {
            problems.add("DISCOU_54");
        }
        if (rule55Attempts(discount)) {
            problems.add("DISCOU_55");
        }
        if (rule56Amount(discount)) {
            problems.add("DISCOU_56");
        }
        if (rule57LimitAmount(discount)) {
            problems.add("DISCOU_57");
        }
        if (rule58Term(discount)) {
            problems.add("DISCOU_58");
        }
        if (rule59RatePercent(discount)) {
            problems.add("DISCOU_59");
        }
        if (rule60FeeAmount(discount)) {
            problems.add("DISCOU_60");
        }
        if (rule61Priority(discount)) {
            problems.add("DISCOU_61");
        }
        if (rule62Score(discount)) {
            problems.add("DISCOU_62");
        }
        if (rule63Attempts(discount)) {
            problems.add("DISCOU_63");
        }
        if (rule64Amount(discount)) {
            problems.add("DISCOU_64");
        }
        if (rule65LimitAmount(discount)) {
            problems.add("DISCOU_65");
        }
        if (rule66Term(discount)) {
            problems.add("DISCOU_66");
        }
        if (rule67RatePercent(discount)) {
            problems.add("DISCOU_67");
        }
        if (rule68FeeAmount(discount)) {
            problems.add("DISCOU_68");
        }
        if (rule69Priority(discount)) {
            problems.add("DISCOU_69");
        }
        if (rule70Score(discount)) {
            problems.add("DISCOU_70");
        }
        if (rule71Attempts(discount)) {
            problems.add("DISCOU_71");
        }
        if (rule72Amount(discount)) {
            problems.add("DISCOU_72");
        }
        if (rule73LimitAmount(discount)) {
            problems.add("DISCOU_73");
        }
        if (rule74Term(discount)) {
            problems.add("DISCOU_74");
        }
        if (rule75RatePercent(discount)) {
            problems.add("DISCOU_75");
        }
        if (rule76FeeAmount(discount)) {
            problems.add("DISCOU_76");
        }
        if (rule77Priority(discount)) {
            problems.add("DISCOU_77");
        }
        if (rule78Score(discount)) {
            problems.add("DISCOU_78");
        }
        if (rule79Attempts(discount)) {
            problems.add("DISCOU_79");
        }
        if (rule80Amount(discount)) {
            problems.add("DISCOU_80");
        }
        if (rule81LimitAmount(discount)) {
            problems.add("DISCOU_81");
        }
        if (rule82Term(discount)) {
            problems.add("DISCOU_82");
        }
        if (rule83RatePercent(discount)) {
            problems.add("DISCOU_83");
        }
        if (rule84FeeAmount(discount)) {
            problems.add("DISCOU_84");
        }
        if (rule85Priority(discount)) {
            problems.add("DISCOU_85");
        }
        if (rule86Score(discount)) {
            problems.add("DISCOU_86");
        }
        if (rule87Attempts(discount)) {
            problems.add("DISCOU_87");
        }
        if (rule88Amount(discount)) {
            problems.add("DISCOU_88");
        }
        if (rule89LimitAmount(discount)) {
            problems.add("DISCOU_89");
        }
        if (rule90Term(discount)) {
            problems.add("DISCOU_90");
        }
        if (rule91RatePercent(discount)) {
            problems.add("DISCOU_91");
        }
        if (rule92FeeAmount(discount)) {
            problems.add("DISCOU_92");
        }
        if (rule93Priority(discount)) {
            problems.add("DISCOU_93");
        }
        if (rule94Score(discount)) {
            problems.add("DISCOU_94");
        }
        if (rule95Attempts(discount)) {
            problems.add("DISCOU_95");
        }
        if (rule96Amount(discount)) {
            problems.add("DISCOU_96");
        }
        if (rule97LimitAmount(discount)) {
            problems.add("DISCOU_97");
        }
        return problems;
    }

    /** DISCOU_01: limitAmount > 1000. */
    boolean rule1LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DISCOU_02: term > 5. */
    boolean rule2Term(Discount discount) {
        return discount.getTerm() > 5;
    }

    /** DISCOU_03: ratePercent > 23.36. */
    boolean rule3RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("23.36")) > 0;
    }

    /** DISCOU_04: feeAmount >= 25000. */
    boolean rule4FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISCOU_05: priority >= 22. */
    boolean rule5Priority(Discount discount) {
        return discount.getPriority() >= 22;
    }

    /** DISCOU_06: score >= 30. */
    boolean rule6Score(Discount discount) {
        return discount.getScore() >= 30;
    }

    /** DISCOU_07: attempts > 6. */
    boolean rule7Attempts(Discount discount) {
        return discount.getAttempts() > 6;
    }

    /** DISCOU_08: amount > 10000. */
    boolean rule8Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISCOU_09: limitAmount >= 1000. */
    boolean rule9LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISCOU_10: term > 22. */
    boolean rule10Term(Discount discount) {
        return discount.getTerm() > 22;
    }

    /** DISCOU_11: ratePercent < 2.33. */
    boolean rule11RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("2.33")) < 0;
    }

    /** DISCOU_12: feeAmount < 1000. */
    boolean rule12FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DISCOU_13: priority >= 4. */
    boolean rule13Priority(Discount discount) {
        return discount.getPriority() >= 4;
    }

    /** DISCOU_14: score >= 30. */
    boolean rule14Score(Discount discount) {
        return discount.getScore() >= 30;
    }

    /** DISCOU_15: attempts > 18. */
    boolean rule15Attempts(Discount discount) {
        return discount.getAttempts() > 18;
    }

    /** DISCOU_16: amount > 1000. */
    boolean rule16Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DISCOU_17: limitAmount > 5000. */
    boolean rule17LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISCOU_18: term >= 37. */
    boolean rule18Term(Discount discount) {
        return discount.getTerm() >= 37;
    }

    /** DISCOU_19: ratePercent < 21.37. */
    boolean rule19RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("21.37")) < 0;
    }

    /** DISCOU_20: feeAmount > 2500. */
    boolean rule20FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DISCOU_21: priority < 40. */
    boolean rule21Priority(Discount discount) {
        return discount.getPriority() < 40;
    }

    /** DISCOU_22: score < 11. */
    boolean rule22Score(Discount discount) {
        return discount.getScore() < 11;
    }

    /** DISCOU_23: attempts < 28. */
    boolean rule23Attempts(Discount discount) {
        return discount.getAttempts() < 28;
    }

    /** DISCOU_24: amount < 250. */
    boolean rule24Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DISCOU_25: limitAmount > 250. */
    boolean rule25LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DISCOU_26: term < 34. */
    boolean rule26Term(Discount discount) {
        return discount.getTerm() < 34;
    }

    /** DISCOU_27: ratePercent < 13.68. */
    boolean rule27RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("13.68")) < 0;
    }

    /** DISCOU_28: feeAmount < 250. */
    boolean rule28FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DISCOU_29: priority >= 14. */
    boolean rule29Priority(Discount discount) {
        return discount.getPriority() >= 14;
    }

    /** DISCOU_30: score >= 34. */
    boolean rule30Score(Discount discount) {
        return discount.getScore() >= 34;
    }

    /** DISCOU_31: attempts >= 13. */
    boolean rule31Attempts(Discount discount) {
        return discount.getAttempts() >= 13;
    }

    /** DISCOU_32: amount < 5000. */
    boolean rule32Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISCOU_33: limitAmount > 2500. */
    boolean rule33LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DISCOU_34: term > 8. */
    boolean rule34Term(Discount discount) {
        return discount.getTerm() > 8;
    }

    /** DISCOU_35: ratePercent < 16.3. */
    boolean rule35RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("16.3")) < 0;
    }

    /** DISCOU_36: feeAmount >= 500. */
    boolean rule36FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISCOU_37: priority < 34. */
    boolean rule37Priority(Discount discount) {
        return discount.getPriority() < 34;
    }

    /** DISCOU_38: score < 20. */
    boolean rule38Score(Discount discount) {
        return discount.getScore() < 20;
    }

    /** DISCOU_39: attempts < 25. */
    boolean rule39Attempts(Discount discount) {
        return discount.getAttempts() < 25;
    }

    /** DISCOU_40: amount > 25000. */
    boolean rule40Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISCOU_41: limitAmount > 2500. */
    boolean rule41LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DISCOU_42: term > 20. */
    boolean rule42Term(Discount discount) {
        return discount.getTerm() > 20;
    }

    /** DISCOU_43: ratePercent >= 4.92. */
    boolean rule43RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("4.92")) >= 0;
    }

    /** DISCOU_44: feeAmount >= 1000. */
    boolean rule44FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISCOU_45: priority >= 3. */
    boolean rule45Priority(Discount discount) {
        return discount.getPriority() >= 3;
    }

    /** DISCOU_46: score >= 6. */
    boolean rule46Score(Discount discount) {
        return discount.getScore() >= 6;
    }

    /** DISCOU_47: attempts > 29. */
    boolean rule47Attempts(Discount discount) {
        return discount.getAttempts() > 29;
    }

    /** DISCOU_48: amount >= 25000. */
    boolean rule48Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISCOU_49: limitAmount > 250. */
    boolean rule49LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DISCOU_50: term < 11. */
    boolean rule50Term(Discount discount) {
        return discount.getTerm() < 11;
    }

    /** DISCOU_51: ratePercent > 6.3. */
    boolean rule51RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("6.3")) > 0;
    }

    /** DISCOU_52: feeAmount >= 25000. */
    boolean rule52FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISCOU_53: priority > 4. */
    boolean rule53Priority(Discount discount) {
        return discount.getPriority() > 4;
    }

    /** DISCOU_54: score > 38. */
    boolean rule54Score(Discount discount) {
        return discount.getScore() > 38;
    }

    /** DISCOU_55: attempts >= 5. */
    boolean rule55Attempts(Discount discount) {
        return discount.getAttempts() >= 5;
    }

    /** DISCOU_56: amount >= 1000. */
    boolean rule56Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISCOU_57: limitAmount < 10000. */
    boolean rule57LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISCOU_58: term > 14. */
    boolean rule58Term(Discount discount) {
        return discount.getTerm() > 14;
    }

    /** DISCOU_59: ratePercent > 4.14. */
    boolean rule59RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("4.14")) > 0;
    }

    /** DISCOU_60: feeAmount >= 25000. */
    boolean rule60FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISCOU_61: priority >= 32. */
    boolean rule61Priority(Discount discount) {
        return discount.getPriority() >= 32;
    }

    /** DISCOU_62: score > 23. */
    boolean rule62Score(Discount discount) {
        return discount.getScore() > 23;
    }

    /** DISCOU_63: attempts < 22. */
    boolean rule63Attempts(Discount discount) {
        return discount.getAttempts() < 22;
    }

    /** DISCOU_64: amount > 25000. */
    boolean rule64Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISCOU_65: limitAmount < 2500. */
    boolean rule65LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISCOU_66: term < 40. */
    boolean rule66Term(Discount discount) {
        return discount.getTerm() < 40;
    }

    /** DISCOU_67: ratePercent >= 19.79. */
    boolean rule67RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("19.79")) >= 0;
    }

    /** DISCOU_68: feeAmount >= 25000. */
    boolean rule68FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISCOU_69: priority > 21. */
    boolean rule69Priority(Discount discount) {
        return discount.getPriority() > 21;
    }

    /** DISCOU_70: score > 15. */
    boolean rule70Score(Discount discount) {
        return discount.getScore() > 15;
    }

    /** DISCOU_71: attempts > 4. */
    boolean rule71Attempts(Discount discount) {
        return discount.getAttempts() > 4;
    }

    /** DISCOU_72: amount >= 1000. */
    boolean rule72Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISCOU_73: limitAmount >= 500. */
    boolean rule73LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISCOU_74: term > 31. */
    boolean rule74Term(Discount discount) {
        return discount.getTerm() > 31;
    }

    /** DISCOU_75: ratePercent < 5.99. */
    boolean rule75RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("5.99")) < 0;
    }

    /** DISCOU_76: feeAmount < 250. */
    boolean rule76FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DISCOU_77: priority >= 14. */
    boolean rule77Priority(Discount discount) {
        return discount.getPriority() >= 14;
    }

    /** DISCOU_78: score >= 13. */
    boolean rule78Score(Discount discount) {
        return discount.getScore() >= 13;
    }

    /** DISCOU_79: attempts >= 18. */
    boolean rule79Attempts(Discount discount) {
        return discount.getAttempts() >= 18;
    }

    /** DISCOU_80: amount > 10000. */
    boolean rule80Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISCOU_81: limitAmount > 10000. */
    boolean rule81LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISCOU_82: term >= 8. */
    boolean rule82Term(Discount discount) {
        return discount.getTerm() >= 8;
    }

    /** DISCOU_83: ratePercent > 0.86. */
    boolean rule83RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("0.86")) > 0;
    }

    /** DISCOU_84: feeAmount > 500. */
    boolean rule84FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DISCOU_85: priority > 21. */
    boolean rule85Priority(Discount discount) {
        return discount.getPriority() > 21;
    }

    /** DISCOU_86: score < 2. */
    boolean rule86Score(Discount discount) {
        return discount.getScore() < 2;
    }

    /** DISCOU_87: attempts < 24. */
    boolean rule87Attempts(Discount discount) {
        return discount.getAttempts() < 24;
    }

    /** DISCOU_88: amount < 25000. */
    boolean rule88Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DISCOU_89: limitAmount >= 5000. */
    boolean rule89LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DISCOU_90: term >= 24. */
    boolean rule90Term(Discount discount) {
        return discount.getTerm() >= 24;
    }

    /** DISCOU_91: ratePercent >= 28.05. */
    boolean rule91RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("28.05")) >= 0;
    }

    /** DISCOU_92: feeAmount < 1000. */
    boolean rule92FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DISCOU_93: priority < 2. */
    boolean rule93Priority(Discount discount) {
        return discount.getPriority() < 2;
    }

    /** DISCOU_94: score > 15. */
    boolean rule94Score(Discount discount) {
        return discount.getScore() > 15;
    }

    /** DISCOU_95: attempts < 19. */
    boolean rule95Attempts(Discount discount) {
        return discount.getAttempts() < 19;
    }

    /** DISCOU_96: amount > 5000. */
    boolean rule96Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISCOU_97: limitAmount >= 25000. */
    boolean rule97LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }
}

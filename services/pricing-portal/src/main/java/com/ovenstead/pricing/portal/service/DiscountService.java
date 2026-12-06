package com.ovenstead.pricing.portal.service;

import com.ovenstead.pricing.portal.domain.Discount;
import com.ovenstead.pricing.portal.repository.DiscountRepository;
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
        if (rule1Attempts(discount)) {
            problems.add("DISCOU_01");
        }
        if (rule2Score(discount)) {
            problems.add("DISCOU_02");
        }
        if (rule3FeeAmount(discount)) {
            problems.add("DISCOU_03");
        }
        if (rule4RatePercent(discount)) {
            problems.add("DISCOU_04");
        }
        if (rule5Term(discount)) {
            problems.add("DISCOU_05");
        }
        if (rule6LimitAmount(discount)) {
            problems.add("DISCOU_06");
        }
        if (rule7Priority(discount)) {
            problems.add("DISCOU_07");
        }
        if (rule8Amount(discount)) {
            problems.add("DISCOU_08");
        }
        if (rule9Attempts(discount)) {
            problems.add("DISCOU_09");
        }
        if (rule10Score(discount)) {
            problems.add("DISCOU_10");
        }
        if (rule11FeeAmount(discount)) {
            problems.add("DISCOU_11");
        }
        if (rule12RatePercent(discount)) {
            problems.add("DISCOU_12");
        }
        if (rule13Term(discount)) {
            problems.add("DISCOU_13");
        }
        if (rule14LimitAmount(discount)) {
            problems.add("DISCOU_14");
        }
        if (rule15Priority(discount)) {
            problems.add("DISCOU_15");
        }
        if (rule16Amount(discount)) {
            problems.add("DISCOU_16");
        }
        if (rule17Attempts(discount)) {
            problems.add("DISCOU_17");
        }
        if (rule18Score(discount)) {
            problems.add("DISCOU_18");
        }
        if (rule19FeeAmount(discount)) {
            problems.add("DISCOU_19");
        }
        if (rule20RatePercent(discount)) {
            problems.add("DISCOU_20");
        }
        if (rule21Term(discount)) {
            problems.add("DISCOU_21");
        }
        if (rule22LimitAmount(discount)) {
            problems.add("DISCOU_22");
        }
        if (rule23Priority(discount)) {
            problems.add("DISCOU_23");
        }
        if (rule24Amount(discount)) {
            problems.add("DISCOU_24");
        }
        if (rule25Attempts(discount)) {
            problems.add("DISCOU_25");
        }
        if (rule26Score(discount)) {
            problems.add("DISCOU_26");
        }
        if (rule27FeeAmount(discount)) {
            problems.add("DISCOU_27");
        }
        if (rule28RatePercent(discount)) {
            problems.add("DISCOU_28");
        }
        if (rule29Term(discount)) {
            problems.add("DISCOU_29");
        }
        if (rule30LimitAmount(discount)) {
            problems.add("DISCOU_30");
        }
        if (rule31Priority(discount)) {
            problems.add("DISCOU_31");
        }
        if (rule32Amount(discount)) {
            problems.add("DISCOU_32");
        }
        if (rule33Attempts(discount)) {
            problems.add("DISCOU_33");
        }
        if (rule34Score(discount)) {
            problems.add("DISCOU_34");
        }
        if (rule35FeeAmount(discount)) {
            problems.add("DISCOU_35");
        }
        if (rule36RatePercent(discount)) {
            problems.add("DISCOU_36");
        }
        if (rule37Term(discount)) {
            problems.add("DISCOU_37");
        }
        if (rule38LimitAmount(discount)) {
            problems.add("DISCOU_38");
        }
        if (rule39Priority(discount)) {
            problems.add("DISCOU_39");
        }
        if (rule40Amount(discount)) {
            problems.add("DISCOU_40");
        }
        if (rule41Attempts(discount)) {
            problems.add("DISCOU_41");
        }
        if (rule42Score(discount)) {
            problems.add("DISCOU_42");
        }
        if (rule43FeeAmount(discount)) {
            problems.add("DISCOU_43");
        }
        if (rule44RatePercent(discount)) {
            problems.add("DISCOU_44");
        }
        if (rule45Term(discount)) {
            problems.add("DISCOU_45");
        }
        if (rule46LimitAmount(discount)) {
            problems.add("DISCOU_46");
        }
        if (rule47Priority(discount)) {
            problems.add("DISCOU_47");
        }
        if (rule48Amount(discount)) {
            problems.add("DISCOU_48");
        }
        if (rule49Attempts(discount)) {
            problems.add("DISCOU_49");
        }
        if (rule50Score(discount)) {
            problems.add("DISCOU_50");
        }
        if (rule51FeeAmount(discount)) {
            problems.add("DISCOU_51");
        }
        if (rule52RatePercent(discount)) {
            problems.add("DISCOU_52");
        }
        if (rule53Term(discount)) {
            problems.add("DISCOU_53");
        }
        if (rule54LimitAmount(discount)) {
            problems.add("DISCOU_54");
        }
        if (rule55Priority(discount)) {
            problems.add("DISCOU_55");
        }
        if (rule56Amount(discount)) {
            problems.add("DISCOU_56");
        }
        if (rule57Attempts(discount)) {
            problems.add("DISCOU_57");
        }
        if (rule58Score(discount)) {
            problems.add("DISCOU_58");
        }
        if (rule59FeeAmount(discount)) {
            problems.add("DISCOU_59");
        }
        if (rule60RatePercent(discount)) {
            problems.add("DISCOU_60");
        }
        if (rule61Term(discount)) {
            problems.add("DISCOU_61");
        }
        if (rule62LimitAmount(discount)) {
            problems.add("DISCOU_62");
        }
        if (rule63Priority(discount)) {
            problems.add("DISCOU_63");
        }
        if (rule64Amount(discount)) {
            problems.add("DISCOU_64");
        }
        if (rule65Attempts(discount)) {
            problems.add("DISCOU_65");
        }
        if (rule66Score(discount)) {
            problems.add("DISCOU_66");
        }
        if (rule67FeeAmount(discount)) {
            problems.add("DISCOU_67");
        }
        if (rule68RatePercent(discount)) {
            problems.add("DISCOU_68");
        }
        if (rule69Term(discount)) {
            problems.add("DISCOU_69");
        }
        if (rule70LimitAmount(discount)) {
            problems.add("DISCOU_70");
        }
        if (rule71Priority(discount)) {
            problems.add("DISCOU_71");
        }
        if (rule72Amount(discount)) {
            problems.add("DISCOU_72");
        }
        if (rule73Attempts(discount)) {
            problems.add("DISCOU_73");
        }
        if (rule74Score(discount)) {
            problems.add("DISCOU_74");
        }
        if (rule75FeeAmount(discount)) {
            problems.add("DISCOU_75");
        }
        if (rule76RatePercent(discount)) {
            problems.add("DISCOU_76");
        }
        if (rule77Term(discount)) {
            problems.add("DISCOU_77");
        }
        if (rule78LimitAmount(discount)) {
            problems.add("DISCOU_78");
        }
        if (rule79Priority(discount)) {
            problems.add("DISCOU_79");
        }
        if (rule80Amount(discount)) {
            problems.add("DISCOU_80");
        }
        if (rule81Attempts(discount)) {
            problems.add("DISCOU_81");
        }
        if (rule82Score(discount)) {
            problems.add("DISCOU_82");
        }
        if (rule83FeeAmount(discount)) {
            problems.add("DISCOU_83");
        }
        if (rule84RatePercent(discount)) {
            problems.add("DISCOU_84");
        }
        if (rule85Term(discount)) {
            problems.add("DISCOU_85");
        }
        if (rule86LimitAmount(discount)) {
            problems.add("DISCOU_86");
        }
        if (rule87Priority(discount)) {
            problems.add("DISCOU_87");
        }
        if (rule88Amount(discount)) {
            problems.add("DISCOU_88");
        }
        if (rule89Attempts(discount)) {
            problems.add("DISCOU_89");
        }
        if (rule90Score(discount)) {
            problems.add("DISCOU_90");
        }
        if (rule91FeeAmount(discount)) {
            problems.add("DISCOU_91");
        }
        if (rule92RatePercent(discount)) {
            problems.add("DISCOU_92");
        }
        if (rule93Term(discount)) {
            problems.add("DISCOU_93");
        }
        if (rule94LimitAmount(discount)) {
            problems.add("DISCOU_94");
        }
        if (rule95Priority(discount)) {
            problems.add("DISCOU_95");
        }
        if (rule96Amount(discount)) {
            problems.add("DISCOU_96");
        }
        if (rule97Attempts(discount)) {
            problems.add("DISCOU_97");
        }
        if (rule98Score(discount)) {
            problems.add("DISCOU_98");
        }
        return problems;
    }

    /** DISCOU_01: attempts < 15. */
    boolean rule1Attempts(Discount discount) {
        return discount.getAttempts() < 15;
    }

    /** DISCOU_02: score < 27. */
    boolean rule2Score(Discount discount) {
        return discount.getScore() < 27;
    }

    /** DISCOU_03: feeAmount > 25000. */
    boolean rule3FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISCOU_04: ratePercent >= 3.37. */
    boolean rule4RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("3.37")) >= 0;
    }

    /** DISCOU_05: term > 20. */
    boolean rule5Term(Discount discount) {
        return discount.getTerm() > 20;
    }

    /** DISCOU_06: limitAmount >= 500. */
    boolean rule6LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISCOU_07: priority < 14. */
    boolean rule7Priority(Discount discount) {
        return discount.getPriority() < 14;
    }

    /** DISCOU_08: amount >= 25000. */
    boolean rule8Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISCOU_09: attempts < 5. */
    boolean rule9Attempts(Discount discount) {
        return discount.getAttempts() < 5;
    }

    /** DISCOU_10: score >= 12. */
    boolean rule10Score(Discount discount) {
        return discount.getScore() >= 12;
    }

    /** DISCOU_11: feeAmount < 10000. */
    boolean rule11FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISCOU_12: ratePercent >= 16.3. */
    boolean rule12RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("16.3")) >= 0;
    }

    /** DISCOU_13: term < 33. */
    boolean rule13Term(Discount discount) {
        return discount.getTerm() < 33;
    }

    /** DISCOU_14: limitAmount > 10000. */
    boolean rule14LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISCOU_15: priority > 24. */
    boolean rule15Priority(Discount discount) {
        return discount.getPriority() > 24;
    }

    /** DISCOU_16: amount < 500. */
    boolean rule16Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DISCOU_17: attempts >= 3. */
    boolean rule17Attempts(Discount discount) {
        return discount.getAttempts() >= 3;
    }

    /** DISCOU_18: score > 30. */
    boolean rule18Score(Discount discount) {
        return discount.getScore() > 30;
    }

    /** DISCOU_19: feeAmount >= 2500. */
    boolean rule19FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DISCOU_20: ratePercent >= 18.06. */
    boolean rule20RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("18.06")) >= 0;
    }

    /** DISCOU_21: term >= 27. */
    boolean rule21Term(Discount discount) {
        return discount.getTerm() >= 27;
    }

    /** DISCOU_22: limitAmount > 2500. */
    boolean rule22LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DISCOU_23: priority >= 11. */
    boolean rule23Priority(Discount discount) {
        return discount.getPriority() >= 11;
    }

    /** DISCOU_24: amount > 1000. */
    boolean rule24Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DISCOU_25: attempts > 18. */
    boolean rule25Attempts(Discount discount) {
        return discount.getAttempts() > 18;
    }

    /** DISCOU_26: score < 30. */
    boolean rule26Score(Discount discount) {
        return discount.getScore() < 30;
    }

    /** DISCOU_27: feeAmount > 250. */
    boolean rule27FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DISCOU_28: ratePercent < 28.92. */
    boolean rule28RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("28.92")) < 0;
    }

    /** DISCOU_29: term < 26. */
    boolean rule29Term(Discount discount) {
        return discount.getTerm() < 26;
    }

    /** DISCOU_30: limitAmount >= 1000. */
    boolean rule30LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISCOU_31: priority > 21. */
    boolean rule31Priority(Discount discount) {
        return discount.getPriority() > 21;
    }

    /** DISCOU_32: amount < 10000. */
    boolean rule32Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISCOU_33: attempts >= 32. */
    boolean rule33Attempts(Discount discount) {
        return discount.getAttempts() >= 32;
    }

    /** DISCOU_34: score >= 40. */
    boolean rule34Score(Discount discount) {
        return discount.getScore() >= 40;
    }

    /** DISCOU_35: feeAmount < 500. */
    boolean rule35FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DISCOU_36: ratePercent >= 19.74. */
    boolean rule36RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("19.74")) >= 0;
    }

    /** DISCOU_37: term > 5. */
    boolean rule37Term(Discount discount) {
        return discount.getTerm() > 5;
    }

    /** DISCOU_38: limitAmount >= 1000. */
    boolean rule38LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISCOU_39: priority < 17. */
    boolean rule39Priority(Discount discount) {
        return discount.getPriority() < 17;
    }

    /** DISCOU_40: amount > 500. */
    boolean rule40Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DISCOU_41: attempts >= 17. */
    boolean rule41Attempts(Discount discount) {
        return discount.getAttempts() >= 17;
    }

    /** DISCOU_42: score > 14. */
    boolean rule42Score(Discount discount) {
        return discount.getScore() > 14;
    }

    /** DISCOU_43: feeAmount >= 1000. */
    boolean rule43FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISCOU_44: ratePercent < 22.7. */
    boolean rule44RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("22.7")) < 0;
    }

    /** DISCOU_45: term < 29. */
    boolean rule45Term(Discount discount) {
        return discount.getTerm() < 29;
    }

    /** DISCOU_46: limitAmount > 25000. */
    boolean rule46LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISCOU_47: priority > 36. */
    boolean rule47Priority(Discount discount) {
        return discount.getPriority() > 36;
    }

    /** DISCOU_48: amount < 25000. */
    boolean rule48Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DISCOU_49: attempts < 2. */
    boolean rule49Attempts(Discount discount) {
        return discount.getAttempts() < 2;
    }

    /** DISCOU_50: score >= 39. */
    boolean rule50Score(Discount discount) {
        return discount.getScore() >= 39;
    }

    /** DISCOU_51: feeAmount >= 5000. */
    boolean rule51FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DISCOU_52: ratePercent < 10.93. */
    boolean rule52RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("10.93")) < 0;
    }

    /** DISCOU_53: term < 37. */
    boolean rule53Term(Discount discount) {
        return discount.getTerm() < 37;
    }

    /** DISCOU_54: limitAmount > 5000. */
    boolean rule54LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISCOU_55: priority > 16. */
    boolean rule55Priority(Discount discount) {
        return discount.getPriority() > 16;
    }

    /** DISCOU_56: amount >= 1000. */
    boolean rule56Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISCOU_57: attempts < 2. */
    boolean rule57Attempts(Discount discount) {
        return discount.getAttempts() < 2;
    }

    /** DISCOU_58: score > 33. */
    boolean rule58Score(Discount discount) {
        return discount.getScore() > 33;
    }

    /** DISCOU_59: feeAmount > 10000. */
    boolean rule59FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISCOU_60: ratePercent >= 13.04. */
    boolean rule60RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("13.04")) >= 0;
    }

    /** DISCOU_61: term >= 31. */
    boolean rule61Term(Discount discount) {
        return discount.getTerm() >= 31;
    }

    /** DISCOU_62: limitAmount > 250. */
    boolean rule62LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DISCOU_63: priority >= 14. */
    boolean rule63Priority(Discount discount) {
        return discount.getPriority() >= 14;
    }

    /** DISCOU_64: amount < 10000. */
    boolean rule64Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISCOU_65: attempts >= 26. */
    boolean rule65Attempts(Discount discount) {
        return discount.getAttempts() >= 26;
    }

    /** DISCOU_66: score < 35. */
    boolean rule66Score(Discount discount) {
        return discount.getScore() < 35;
    }

    /** DISCOU_67: feeAmount > 500. */
    boolean rule67FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DISCOU_68: ratePercent > 23.11. */
    boolean rule68RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("23.11")) > 0;
    }

    /** DISCOU_69: term > 6. */
    boolean rule69Term(Discount discount) {
        return discount.getTerm() > 6;
    }

    /** DISCOU_70: limitAmount > 25000. */
    boolean rule70LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISCOU_71: priority < 20. */
    boolean rule71Priority(Discount discount) {
        return discount.getPriority() < 20;
    }

    /** DISCOU_72: amount >= 250. */
    boolean rule72Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DISCOU_73: attempts > 12. */
    boolean rule73Attempts(Discount discount) {
        return discount.getAttempts() > 12;
    }

    /** DISCOU_74: score >= 36. */
    boolean rule74Score(Discount discount) {
        return discount.getScore() >= 36;
    }

    /** DISCOU_75: feeAmount < 1000. */
    boolean rule75FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DISCOU_76: ratePercent > 3.69. */
    boolean rule76RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("3.69")) > 0;
    }

    /** DISCOU_77: term >= 33. */
    boolean rule77Term(Discount discount) {
        return discount.getTerm() >= 33;
    }

    /** DISCOU_78: limitAmount >= 25000. */
    boolean rule78LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISCOU_79: priority >= 8. */
    boolean rule79Priority(Discount discount) {
        return discount.getPriority() >= 8;
    }

    /** DISCOU_80: amount < 1000. */
    boolean rule80Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DISCOU_81: attempts >= 35. */
    boolean rule81Attempts(Discount discount) {
        return discount.getAttempts() >= 35;
    }

    /** DISCOU_82: score < 8. */
    boolean rule82Score(Discount discount) {
        return discount.getScore() < 8;
    }

    /** DISCOU_83: feeAmount > 5000. */
    boolean rule83FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISCOU_84: ratePercent > 28.17. */
    boolean rule84RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("28.17")) > 0;
    }

    /** DISCOU_85: term > 33. */
    boolean rule85Term(Discount discount) {
        return discount.getTerm() > 33;
    }

    /** DISCOU_86: limitAmount < 1000. */
    boolean rule86LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DISCOU_87: priority < 29. */
    boolean rule87Priority(Discount discount) {
        return discount.getPriority() < 29;
    }

    /** DISCOU_88: amount >= 10000. */
    boolean rule88Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DISCOU_89: attempts > 8. */
    boolean rule89Attempts(Discount discount) {
        return discount.getAttempts() > 8;
    }

    /** DISCOU_90: score >= 18. */
    boolean rule90Score(Discount discount) {
        return discount.getScore() >= 18;
    }

    /** DISCOU_91: feeAmount > 5000. */
    boolean rule91FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISCOU_92: ratePercent < 4.83. */
    boolean rule92RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("4.83")) < 0;
    }

    /** DISCOU_93: term < 4. */
    boolean rule93Term(Discount discount) {
        return discount.getTerm() < 4;
    }

    /** DISCOU_94: limitAmount >= 10000. */
    boolean rule94LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DISCOU_95: priority >= 40. */
    boolean rule95Priority(Discount discount) {
        return discount.getPriority() >= 40;
    }

    /** DISCOU_96: amount > 25000. */
    boolean rule96Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISCOU_97: attempts < 27. */
    boolean rule97Attempts(Discount discount) {
        return discount.getAttempts() < 27;
    }

    /** DISCOU_98: score >= 39. */
    boolean rule98Score(Discount discount) {
        return discount.getScore() >= 39;
    }
}

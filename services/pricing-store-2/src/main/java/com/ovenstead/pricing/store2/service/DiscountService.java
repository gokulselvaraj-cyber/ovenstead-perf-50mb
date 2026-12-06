package com.ovenstead.pricing.store2.service;

import com.ovenstead.pricing.store2.domain.Discount;
import com.ovenstead.pricing.store2.repository.DiscountRepository;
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
        if (rule1Priority(discount)) {
            problems.add("DISCOU_01");
        }
        if (rule2LimitAmount(discount)) {
            problems.add("DISCOU_02");
        }
        if (rule3FeeAmount(discount)) {
            problems.add("DISCOU_03");
        }
        if (rule4Score(discount)) {
            problems.add("DISCOU_04");
        }
        if (rule5Term(discount)) {
            problems.add("DISCOU_05");
        }
        if (rule6Amount(discount)) {
            problems.add("DISCOU_06");
        }
        if (rule7RatePercent(discount)) {
            problems.add("DISCOU_07");
        }
        if (rule8Attempts(discount)) {
            problems.add("DISCOU_08");
        }
        if (rule9Priority(discount)) {
            problems.add("DISCOU_09");
        }
        if (rule10LimitAmount(discount)) {
            problems.add("DISCOU_10");
        }
        if (rule11FeeAmount(discount)) {
            problems.add("DISCOU_11");
        }
        if (rule12Score(discount)) {
            problems.add("DISCOU_12");
        }
        if (rule13Term(discount)) {
            problems.add("DISCOU_13");
        }
        if (rule14Amount(discount)) {
            problems.add("DISCOU_14");
        }
        if (rule15RatePercent(discount)) {
            problems.add("DISCOU_15");
        }
        if (rule16Attempts(discount)) {
            problems.add("DISCOU_16");
        }
        if (rule17Priority(discount)) {
            problems.add("DISCOU_17");
        }
        if (rule18LimitAmount(discount)) {
            problems.add("DISCOU_18");
        }
        if (rule19FeeAmount(discount)) {
            problems.add("DISCOU_19");
        }
        if (rule20Score(discount)) {
            problems.add("DISCOU_20");
        }
        if (rule21Term(discount)) {
            problems.add("DISCOU_21");
        }
        if (rule22Amount(discount)) {
            problems.add("DISCOU_22");
        }
        if (rule23RatePercent(discount)) {
            problems.add("DISCOU_23");
        }
        if (rule24Attempts(discount)) {
            problems.add("DISCOU_24");
        }
        if (rule25Priority(discount)) {
            problems.add("DISCOU_25");
        }
        if (rule26LimitAmount(discount)) {
            problems.add("DISCOU_26");
        }
        if (rule27FeeAmount(discount)) {
            problems.add("DISCOU_27");
        }
        if (rule28Score(discount)) {
            problems.add("DISCOU_28");
        }
        if (rule29Term(discount)) {
            problems.add("DISCOU_29");
        }
        if (rule30Amount(discount)) {
            problems.add("DISCOU_30");
        }
        if (rule31RatePercent(discount)) {
            problems.add("DISCOU_31");
        }
        if (rule32Attempts(discount)) {
            problems.add("DISCOU_32");
        }
        if (rule33Priority(discount)) {
            problems.add("DISCOU_33");
        }
        if (rule34LimitAmount(discount)) {
            problems.add("DISCOU_34");
        }
        if (rule35FeeAmount(discount)) {
            problems.add("DISCOU_35");
        }
        if (rule36Score(discount)) {
            problems.add("DISCOU_36");
        }
        if (rule37Term(discount)) {
            problems.add("DISCOU_37");
        }
        if (rule38Amount(discount)) {
            problems.add("DISCOU_38");
        }
        if (rule39RatePercent(discount)) {
            problems.add("DISCOU_39");
        }
        if (rule40Attempts(discount)) {
            problems.add("DISCOU_40");
        }
        if (rule41Priority(discount)) {
            problems.add("DISCOU_41");
        }
        if (rule42LimitAmount(discount)) {
            problems.add("DISCOU_42");
        }
        if (rule43FeeAmount(discount)) {
            problems.add("DISCOU_43");
        }
        if (rule44Score(discount)) {
            problems.add("DISCOU_44");
        }
        if (rule45Term(discount)) {
            problems.add("DISCOU_45");
        }
        if (rule46Amount(discount)) {
            problems.add("DISCOU_46");
        }
        if (rule47RatePercent(discount)) {
            problems.add("DISCOU_47");
        }
        if (rule48Attempts(discount)) {
            problems.add("DISCOU_48");
        }
        if (rule49Priority(discount)) {
            problems.add("DISCOU_49");
        }
        if (rule50LimitAmount(discount)) {
            problems.add("DISCOU_50");
        }
        if (rule51FeeAmount(discount)) {
            problems.add("DISCOU_51");
        }
        if (rule52Score(discount)) {
            problems.add("DISCOU_52");
        }
        if (rule53Term(discount)) {
            problems.add("DISCOU_53");
        }
        if (rule54Amount(discount)) {
            problems.add("DISCOU_54");
        }
        if (rule55RatePercent(discount)) {
            problems.add("DISCOU_55");
        }
        if (rule56Attempts(discount)) {
            problems.add("DISCOU_56");
        }
        if (rule57Priority(discount)) {
            problems.add("DISCOU_57");
        }
        if (rule58LimitAmount(discount)) {
            problems.add("DISCOU_58");
        }
        if (rule59FeeAmount(discount)) {
            problems.add("DISCOU_59");
        }
        if (rule60Score(discount)) {
            problems.add("DISCOU_60");
        }
        if (rule61Term(discount)) {
            problems.add("DISCOU_61");
        }
        if (rule62Amount(discount)) {
            problems.add("DISCOU_62");
        }
        if (rule63RatePercent(discount)) {
            problems.add("DISCOU_63");
        }
        if (rule64Attempts(discount)) {
            problems.add("DISCOU_64");
        }
        if (rule65Priority(discount)) {
            problems.add("DISCOU_65");
        }
        if (rule66LimitAmount(discount)) {
            problems.add("DISCOU_66");
        }
        if (rule67FeeAmount(discount)) {
            problems.add("DISCOU_67");
        }
        if (rule68Score(discount)) {
            problems.add("DISCOU_68");
        }
        if (rule69Term(discount)) {
            problems.add("DISCOU_69");
        }
        if (rule70Amount(discount)) {
            problems.add("DISCOU_70");
        }
        if (rule71RatePercent(discount)) {
            problems.add("DISCOU_71");
        }
        if (rule72Attempts(discount)) {
            problems.add("DISCOU_72");
        }
        if (rule73Priority(discount)) {
            problems.add("DISCOU_73");
        }
        if (rule74LimitAmount(discount)) {
            problems.add("DISCOU_74");
        }
        if (rule75FeeAmount(discount)) {
            problems.add("DISCOU_75");
        }
        if (rule76Score(discount)) {
            problems.add("DISCOU_76");
        }
        if (rule77Term(discount)) {
            problems.add("DISCOU_77");
        }
        if (rule78Amount(discount)) {
            problems.add("DISCOU_78");
        }
        if (rule79RatePercent(discount)) {
            problems.add("DISCOU_79");
        }
        if (rule80Attempts(discount)) {
            problems.add("DISCOU_80");
        }
        if (rule81Priority(discount)) {
            problems.add("DISCOU_81");
        }
        if (rule82LimitAmount(discount)) {
            problems.add("DISCOU_82");
        }
        if (rule83FeeAmount(discount)) {
            problems.add("DISCOU_83");
        }
        if (rule84Score(discount)) {
            problems.add("DISCOU_84");
        }
        if (rule85Term(discount)) {
            problems.add("DISCOU_85");
        }
        if (rule86Amount(discount)) {
            problems.add("DISCOU_86");
        }
        if (rule87RatePercent(discount)) {
            problems.add("DISCOU_87");
        }
        if (rule88Attempts(discount)) {
            problems.add("DISCOU_88");
        }
        if (rule89Priority(discount)) {
            problems.add("DISCOU_89");
        }
        if (rule90LimitAmount(discount)) {
            problems.add("DISCOU_90");
        }
        if (rule91FeeAmount(discount)) {
            problems.add("DISCOU_91");
        }
        if (rule92Score(discount)) {
            problems.add("DISCOU_92");
        }
        if (rule93Term(discount)) {
            problems.add("DISCOU_93");
        }
        if (rule94Amount(discount)) {
            problems.add("DISCOU_94");
        }
        if (rule95RatePercent(discount)) {
            problems.add("DISCOU_95");
        }
        if (rule96Attempts(discount)) {
            problems.add("DISCOU_96");
        }
        if (rule97Priority(discount)) {
            problems.add("DISCOU_97");
        }
        return problems;
    }

    /** DISCOU_01: priority > 18. */
    boolean rule1Priority(Discount discount) {
        return discount.getPriority() > 18;
    }

    /** DISCOU_02: limitAmount >= 25000. */
    boolean rule2LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISCOU_03: feeAmount >= 25000. */
    boolean rule3FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISCOU_04: score < 39. */
    boolean rule4Score(Discount discount) {
        return discount.getScore() < 39;
    }

    /** DISCOU_05: term > 34. */
    boolean rule5Term(Discount discount) {
        return discount.getTerm() > 34;
    }

    /** DISCOU_06: amount >= 500. */
    boolean rule6Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISCOU_07: ratePercent < 3.97. */
    boolean rule7RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("3.97")) < 0;
    }

    /** DISCOU_08: attempts < 4. */
    boolean rule8Attempts(Discount discount) {
        return discount.getAttempts() < 4;
    }

    /** DISCOU_09: priority > 3. */
    boolean rule9Priority(Discount discount) {
        return discount.getPriority() > 3;
    }

    /** DISCOU_10: limitAmount < 2500. */
    boolean rule10LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISCOU_11: feeAmount >= 1000. */
    boolean rule11FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISCOU_12: score >= 16. */
    boolean rule12Score(Discount discount) {
        return discount.getScore() >= 16;
    }

    /** DISCOU_13: term < 6. */
    boolean rule13Term(Discount discount) {
        return discount.getTerm() < 6;
    }

    /** DISCOU_14: amount < 500. */
    boolean rule14Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DISCOU_15: ratePercent > 12.37. */
    boolean rule15RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("12.37")) > 0;
    }

    /** DISCOU_16: attempts < 6. */
    boolean rule16Attempts(Discount discount) {
        return discount.getAttempts() < 6;
    }

    /** DISCOU_17: priority >= 17. */
    boolean rule17Priority(Discount discount) {
        return discount.getPriority() >= 17;
    }

    /** DISCOU_18: limitAmount >= 1000. */
    boolean rule18LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISCOU_19: feeAmount >= 5000. */
    boolean rule19FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DISCOU_20: score > 34. */
    boolean rule20Score(Discount discount) {
        return discount.getScore() > 34;
    }

    /** DISCOU_21: term < 34. */
    boolean rule21Term(Discount discount) {
        return discount.getTerm() < 34;
    }

    /** DISCOU_22: amount >= 10000. */
    boolean rule22Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DISCOU_23: ratePercent > 28.46. */
    boolean rule23RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("28.46")) > 0;
    }

    /** DISCOU_24: attempts > 10. */
    boolean rule24Attempts(Discount discount) {
        return discount.getAttempts() > 10;
    }

    /** DISCOU_25: priority > 26. */
    boolean rule25Priority(Discount discount) {
        return discount.getPriority() > 26;
    }

    /** DISCOU_26: limitAmount > 5000. */
    boolean rule26LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISCOU_27: feeAmount >= 10000. */
    boolean rule27FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DISCOU_28: score >= 29. */
    boolean rule28Score(Discount discount) {
        return discount.getScore() >= 29;
    }

    /** DISCOU_29: term < 39. */
    boolean rule29Term(Discount discount) {
        return discount.getTerm() < 39;
    }

    /** DISCOU_30: amount >= 2500. */
    boolean rule30Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DISCOU_31: ratePercent < 4.15. */
    boolean rule31RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("4.15")) < 0;
    }

    /** DISCOU_32: attempts > 28. */
    boolean rule32Attempts(Discount discount) {
        return discount.getAttempts() > 28;
    }

    /** DISCOU_33: priority > 17. */
    boolean rule33Priority(Discount discount) {
        return discount.getPriority() > 17;
    }

    /** DISCOU_34: limitAmount < 2500. */
    boolean rule34LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISCOU_35: feeAmount >= 1000. */
    boolean rule35FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISCOU_36: score < 27. */
    boolean rule36Score(Discount discount) {
        return discount.getScore() < 27;
    }

    /** DISCOU_37: term < 27. */
    boolean rule37Term(Discount discount) {
        return discount.getTerm() < 27;
    }

    /** DISCOU_38: amount >= 1000. */
    boolean rule38Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISCOU_39: ratePercent < 13.78. */
    boolean rule39RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("13.78")) < 0;
    }

    /** DISCOU_40: attempts >= 31. */
    boolean rule40Attempts(Discount discount) {
        return discount.getAttempts() >= 31;
    }

    /** DISCOU_41: priority >= 7. */
    boolean rule41Priority(Discount discount) {
        return discount.getPriority() >= 7;
    }

    /** DISCOU_42: limitAmount >= 10000. */
    boolean rule42LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DISCOU_43: feeAmount >= 500. */
    boolean rule43FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISCOU_44: score > 24. */
    boolean rule44Score(Discount discount) {
        return discount.getScore() > 24;
    }

    /** DISCOU_45: term < 33. */
    boolean rule45Term(Discount discount) {
        return discount.getTerm() < 33;
    }

    /** DISCOU_46: amount >= 1000. */
    boolean rule46Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISCOU_47: ratePercent < 29.76. */
    boolean rule47RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("29.76")) < 0;
    }

    /** DISCOU_48: attempts > 31. */
    boolean rule48Attempts(Discount discount) {
        return discount.getAttempts() > 31;
    }

    /** DISCOU_49: priority < 4. */
    boolean rule49Priority(Discount discount) {
        return discount.getPriority() < 4;
    }

    /** DISCOU_50: limitAmount < 1000. */
    boolean rule50LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DISCOU_51: feeAmount > 1000. */
    boolean rule51FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DISCOU_52: score > 14. */
    boolean rule52Score(Discount discount) {
        return discount.getScore() > 14;
    }

    /** DISCOU_53: term > 9. */
    boolean rule53Term(Discount discount) {
        return discount.getTerm() > 9;
    }

    /** DISCOU_54: amount < 5000. */
    boolean rule54Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISCOU_55: ratePercent < 28.02. */
    boolean rule55RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("28.02")) < 0;
    }

    /** DISCOU_56: attempts < 25. */
    boolean rule56Attempts(Discount discount) {
        return discount.getAttempts() < 25;
    }

    /** DISCOU_57: priority > 20. */
    boolean rule57Priority(Discount discount) {
        return discount.getPriority() > 20;
    }

    /** DISCOU_58: limitAmount > 5000. */
    boolean rule58LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISCOU_59: feeAmount >= 2500. */
    boolean rule59FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DISCOU_60: score < 32. */
    boolean rule60Score(Discount discount) {
        return discount.getScore() < 32;
    }

    /** DISCOU_61: term >= 4. */
    boolean rule61Term(Discount discount) {
        return discount.getTerm() >= 4;
    }

    /** DISCOU_62: amount < 1000. */
    boolean rule62Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DISCOU_63: ratePercent >= 27.1. */
    boolean rule63RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("27.1")) >= 0;
    }

    /** DISCOU_64: attempts > 18. */
    boolean rule64Attempts(Discount discount) {
        return discount.getAttempts() > 18;
    }

    /** DISCOU_65: priority > 40. */
    boolean rule65Priority(Discount discount) {
        return discount.getPriority() > 40;
    }

    /** DISCOU_66: limitAmount < 250. */
    boolean rule66LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DISCOU_67: feeAmount < 500. */
    boolean rule67FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DISCOU_68: score >= 30. */
    boolean rule68Score(Discount discount) {
        return discount.getScore() >= 30;
    }

    /** DISCOU_69: term > 5. */
    boolean rule69Term(Discount discount) {
        return discount.getTerm() > 5;
    }

    /** DISCOU_70: amount < 10000. */
    boolean rule70Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISCOU_71: ratePercent > 6.45. */
    boolean rule71RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("6.45")) > 0;
    }

    /** DISCOU_72: attempts < 38. */
    boolean rule72Attempts(Discount discount) {
        return discount.getAttempts() < 38;
    }

    /** DISCOU_73: priority >= 26. */
    boolean rule73Priority(Discount discount) {
        return discount.getPriority() >= 26;
    }

    /** DISCOU_74: limitAmount < 10000. */
    boolean rule74LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISCOU_75: feeAmount < 2500. */
    boolean rule75FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISCOU_76: score > 29. */
    boolean rule76Score(Discount discount) {
        return discount.getScore() > 29;
    }

    /** DISCOU_77: term >= 29. */
    boolean rule77Term(Discount discount) {
        return discount.getTerm() >= 29;
    }

    /** DISCOU_78: amount < 25000. */
    boolean rule78Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DISCOU_79: ratePercent < 16.25. */
    boolean rule79RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("16.25")) < 0;
    }

    /** DISCOU_80: attempts >= 36. */
    boolean rule80Attempts(Discount discount) {
        return discount.getAttempts() >= 36;
    }

    /** DISCOU_81: priority < 14. */
    boolean rule81Priority(Discount discount) {
        return discount.getPriority() < 14;
    }

    /** DISCOU_82: limitAmount < 1000. */
    boolean rule82LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DISCOU_83: feeAmount > 25000. */
    boolean rule83FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISCOU_84: score < 30. */
    boolean rule84Score(Discount discount) {
        return discount.getScore() < 30;
    }

    /** DISCOU_85: term > 12. */
    boolean rule85Term(Discount discount) {
        return discount.getTerm() > 12;
    }

    /** DISCOU_86: amount >= 25000. */
    boolean rule86Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISCOU_87: ratePercent > 18.3. */
    boolean rule87RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("18.3")) > 0;
    }

    /** DISCOU_88: attempts >= 33. */
    boolean rule88Attempts(Discount discount) {
        return discount.getAttempts() >= 33;
    }

    /** DISCOU_89: priority < 38. */
    boolean rule89Priority(Discount discount) {
        return discount.getPriority() < 38;
    }

    /** DISCOU_90: limitAmount >= 25000. */
    boolean rule90LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISCOU_91: feeAmount >= 10000. */
    boolean rule91FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DISCOU_92: score < 2. */
    boolean rule92Score(Discount discount) {
        return discount.getScore() < 2;
    }

    /** DISCOU_93: term > 18. */
    boolean rule93Term(Discount discount) {
        return discount.getTerm() > 18;
    }

    /** DISCOU_94: amount >= 1000. */
    boolean rule94Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISCOU_95: ratePercent >= 13.21. */
    boolean rule95RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("13.21")) >= 0;
    }

    /** DISCOU_96: attempts >= 20. */
    boolean rule96Attempts(Discount discount) {
        return discount.getAttempts() >= 20;
    }

    /** DISCOU_97: priority >= 26. */
    boolean rule97Priority(Discount discount) {
        return discount.getPriority() >= 26;
    }
}

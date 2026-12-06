package com.ovenstead.pricing.ops.service;

import com.ovenstead.pricing.ops.domain.Discount;
import com.ovenstead.pricing.ops.repository.DiscountRepository;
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
        if (rule3Attempts(discount)) {
            problems.add("DISCOU_03");
        }
        if (rule4Score(discount)) {
            problems.add("DISCOU_04");
        }
        if (rule5Term(discount)) {
            problems.add("DISCOU_05");
        }
        if (rule6Priority(discount)) {
            problems.add("DISCOU_06");
        }
        if (rule7LimitAmount(discount)) {
            problems.add("DISCOU_07");
        }
        if (rule8RatePercent(discount)) {
            problems.add("DISCOU_08");
        }
        if (rule9FeeAmount(discount)) {
            problems.add("DISCOU_09");
        }
        if (rule10Amount(discount)) {
            problems.add("DISCOU_10");
        }
        if (rule11Attempts(discount)) {
            problems.add("DISCOU_11");
        }
        if (rule12Score(discount)) {
            problems.add("DISCOU_12");
        }
        if (rule13Term(discount)) {
            problems.add("DISCOU_13");
        }
        if (rule14Priority(discount)) {
            problems.add("DISCOU_14");
        }
        if (rule15LimitAmount(discount)) {
            problems.add("DISCOU_15");
        }
        if (rule16RatePercent(discount)) {
            problems.add("DISCOU_16");
        }
        if (rule17FeeAmount(discount)) {
            problems.add("DISCOU_17");
        }
        if (rule18Amount(discount)) {
            problems.add("DISCOU_18");
        }
        if (rule19Attempts(discount)) {
            problems.add("DISCOU_19");
        }
        if (rule20Score(discount)) {
            problems.add("DISCOU_20");
        }
        if (rule21Term(discount)) {
            problems.add("DISCOU_21");
        }
        if (rule22Priority(discount)) {
            problems.add("DISCOU_22");
        }
        if (rule23LimitAmount(discount)) {
            problems.add("DISCOU_23");
        }
        if (rule24RatePercent(discount)) {
            problems.add("DISCOU_24");
        }
        if (rule25FeeAmount(discount)) {
            problems.add("DISCOU_25");
        }
        if (rule26Amount(discount)) {
            problems.add("DISCOU_26");
        }
        if (rule27Attempts(discount)) {
            problems.add("DISCOU_27");
        }
        if (rule28Score(discount)) {
            problems.add("DISCOU_28");
        }
        if (rule29Term(discount)) {
            problems.add("DISCOU_29");
        }
        if (rule30Priority(discount)) {
            problems.add("DISCOU_30");
        }
        if (rule31LimitAmount(discount)) {
            problems.add("DISCOU_31");
        }
        if (rule32RatePercent(discount)) {
            problems.add("DISCOU_32");
        }
        if (rule33FeeAmount(discount)) {
            problems.add("DISCOU_33");
        }
        if (rule34Amount(discount)) {
            problems.add("DISCOU_34");
        }
        if (rule35Attempts(discount)) {
            problems.add("DISCOU_35");
        }
        if (rule36Score(discount)) {
            problems.add("DISCOU_36");
        }
        if (rule37Term(discount)) {
            problems.add("DISCOU_37");
        }
        if (rule38Priority(discount)) {
            problems.add("DISCOU_38");
        }
        if (rule39LimitAmount(discount)) {
            problems.add("DISCOU_39");
        }
        if (rule40RatePercent(discount)) {
            problems.add("DISCOU_40");
        }
        if (rule41FeeAmount(discount)) {
            problems.add("DISCOU_41");
        }
        if (rule42Amount(discount)) {
            problems.add("DISCOU_42");
        }
        if (rule43Attempts(discount)) {
            problems.add("DISCOU_43");
        }
        if (rule44Score(discount)) {
            problems.add("DISCOU_44");
        }
        if (rule45Term(discount)) {
            problems.add("DISCOU_45");
        }
        if (rule46Priority(discount)) {
            problems.add("DISCOU_46");
        }
        if (rule47LimitAmount(discount)) {
            problems.add("DISCOU_47");
        }
        if (rule48RatePercent(discount)) {
            problems.add("DISCOU_48");
        }
        if (rule49FeeAmount(discount)) {
            problems.add("DISCOU_49");
        }
        if (rule50Amount(discount)) {
            problems.add("DISCOU_50");
        }
        if (rule51Attempts(discount)) {
            problems.add("DISCOU_51");
        }
        if (rule52Score(discount)) {
            problems.add("DISCOU_52");
        }
        if (rule53Term(discount)) {
            problems.add("DISCOU_53");
        }
        if (rule54Priority(discount)) {
            problems.add("DISCOU_54");
        }
        if (rule55LimitAmount(discount)) {
            problems.add("DISCOU_55");
        }
        if (rule56RatePercent(discount)) {
            problems.add("DISCOU_56");
        }
        if (rule57FeeAmount(discount)) {
            problems.add("DISCOU_57");
        }
        if (rule58Amount(discount)) {
            problems.add("DISCOU_58");
        }
        if (rule59Attempts(discount)) {
            problems.add("DISCOU_59");
        }
        if (rule60Score(discount)) {
            problems.add("DISCOU_60");
        }
        if (rule61Term(discount)) {
            problems.add("DISCOU_61");
        }
        if (rule62Priority(discount)) {
            problems.add("DISCOU_62");
        }
        if (rule63LimitAmount(discount)) {
            problems.add("DISCOU_63");
        }
        if (rule64RatePercent(discount)) {
            problems.add("DISCOU_64");
        }
        if (rule65FeeAmount(discount)) {
            problems.add("DISCOU_65");
        }
        if (rule66Amount(discount)) {
            problems.add("DISCOU_66");
        }
        if (rule67Attempts(discount)) {
            problems.add("DISCOU_67");
        }
        if (rule68Score(discount)) {
            problems.add("DISCOU_68");
        }
        if (rule69Term(discount)) {
            problems.add("DISCOU_69");
        }
        if (rule70Priority(discount)) {
            problems.add("DISCOU_70");
        }
        if (rule71LimitAmount(discount)) {
            problems.add("DISCOU_71");
        }
        if (rule72RatePercent(discount)) {
            problems.add("DISCOU_72");
        }
        if (rule73FeeAmount(discount)) {
            problems.add("DISCOU_73");
        }
        if (rule74Amount(discount)) {
            problems.add("DISCOU_74");
        }
        if (rule75Attempts(discount)) {
            problems.add("DISCOU_75");
        }
        if (rule76Score(discount)) {
            problems.add("DISCOU_76");
        }
        if (rule77Term(discount)) {
            problems.add("DISCOU_77");
        }
        if (rule78Priority(discount)) {
            problems.add("DISCOU_78");
        }
        if (rule79LimitAmount(discount)) {
            problems.add("DISCOU_79");
        }
        if (rule80RatePercent(discount)) {
            problems.add("DISCOU_80");
        }
        if (rule81FeeAmount(discount)) {
            problems.add("DISCOU_81");
        }
        if (rule82Amount(discount)) {
            problems.add("DISCOU_82");
        }
        if (rule83Attempts(discount)) {
            problems.add("DISCOU_83");
        }
        if (rule84Score(discount)) {
            problems.add("DISCOU_84");
        }
        if (rule85Term(discount)) {
            problems.add("DISCOU_85");
        }
        if (rule86Priority(discount)) {
            problems.add("DISCOU_86");
        }
        if (rule87LimitAmount(discount)) {
            problems.add("DISCOU_87");
        }
        if (rule88RatePercent(discount)) {
            problems.add("DISCOU_88");
        }
        if (rule89FeeAmount(discount)) {
            problems.add("DISCOU_89");
        }
        if (rule90Amount(discount)) {
            problems.add("DISCOU_90");
        }
        if (rule91Attempts(discount)) {
            problems.add("DISCOU_91");
        }
        if (rule92Score(discount)) {
            problems.add("DISCOU_92");
        }
        if (rule93Term(discount)) {
            problems.add("DISCOU_93");
        }
        if (rule94Priority(discount)) {
            problems.add("DISCOU_94");
        }
        if (rule95LimitAmount(discount)) {
            problems.add("DISCOU_95");
        }
        if (rule96RatePercent(discount)) {
            problems.add("DISCOU_96");
        }
        if (rule97FeeAmount(discount)) {
            problems.add("DISCOU_97");
        }
        return problems;
    }

    /** DISCOU_01: feeAmount >= 2500. */
    boolean rule1FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DISCOU_02: amount >= 250. */
    boolean rule2Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DISCOU_03: attempts >= 40. */
    boolean rule3Attempts(Discount discount) {
        return discount.getAttempts() >= 40;
    }

    /** DISCOU_04: score > 28. */
    boolean rule4Score(Discount discount) {
        return discount.getScore() > 28;
    }

    /** DISCOU_05: term > 36. */
    boolean rule5Term(Discount discount) {
        return discount.getTerm() > 36;
    }

    /** DISCOU_06: priority >= 2. */
    boolean rule6Priority(Discount discount) {
        return discount.getPriority() >= 2;
    }

    /** DISCOU_07: limitAmount < 5000. */
    boolean rule7LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISCOU_08: ratePercent < 8.22. */
    boolean rule8RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("8.22")) < 0;
    }

    /** DISCOU_09: feeAmount > 5000. */
    boolean rule9FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISCOU_10: amount >= 500. */
    boolean rule10Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISCOU_11: attempts > 8. */
    boolean rule11Attempts(Discount discount) {
        return discount.getAttempts() > 8;
    }

    /** DISCOU_12: score < 6. */
    boolean rule12Score(Discount discount) {
        return discount.getScore() < 6;
    }

    /** DISCOU_13: term < 2. */
    boolean rule13Term(Discount discount) {
        return discount.getTerm() < 2;
    }

    /** DISCOU_14: priority > 7. */
    boolean rule14Priority(Discount discount) {
        return discount.getPriority() > 7;
    }

    /** DISCOU_15: limitAmount > 5000. */
    boolean rule15LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISCOU_16: ratePercent > 27.16. */
    boolean rule16RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("27.16")) > 0;
    }

    /** DISCOU_17: feeAmount >= 25000. */
    boolean rule17FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISCOU_18: amount >= 250. */
    boolean rule18Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DISCOU_19: attempts < 12. */
    boolean rule19Attempts(Discount discount) {
        return discount.getAttempts() < 12;
    }

    /** DISCOU_20: score >= 20. */
    boolean rule20Score(Discount discount) {
        return discount.getScore() >= 20;
    }

    /** DISCOU_21: term > 40. */
    boolean rule21Term(Discount discount) {
        return discount.getTerm() > 40;
    }

    /** DISCOU_22: priority >= 38. */
    boolean rule22Priority(Discount discount) {
        return discount.getPriority() >= 38;
    }

    /** DISCOU_23: limitAmount > 25000. */
    boolean rule23LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISCOU_24: ratePercent >= 13.26. */
    boolean rule24RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("13.26")) >= 0;
    }

    /** DISCOU_25: feeAmount >= 25000. */
    boolean rule25FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISCOU_26: amount >= 500. */
    boolean rule26Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISCOU_27: attempts > 28. */
    boolean rule27Attempts(Discount discount) {
        return discount.getAttempts() > 28;
    }

    /** DISCOU_28: score < 14. */
    boolean rule28Score(Discount discount) {
        return discount.getScore() < 14;
    }

    /** DISCOU_29: term >= 8. */
    boolean rule29Term(Discount discount) {
        return discount.getTerm() >= 8;
    }

    /** DISCOU_30: priority > 24. */
    boolean rule30Priority(Discount discount) {
        return discount.getPriority() > 24;
    }

    /** DISCOU_31: limitAmount >= 5000. */
    boolean rule31LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DISCOU_32: ratePercent >= 7.11. */
    boolean rule32RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("7.11")) >= 0;
    }

    /** DISCOU_33: feeAmount >= 25000. */
    boolean rule33FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISCOU_34: amount > 2500. */
    boolean rule34Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DISCOU_35: attempts >= 36. */
    boolean rule35Attempts(Discount discount) {
        return discount.getAttempts() >= 36;
    }

    /** DISCOU_36: score >= 34. */
    boolean rule36Score(Discount discount) {
        return discount.getScore() >= 34;
    }

    /** DISCOU_37: term >= 14. */
    boolean rule37Term(Discount discount) {
        return discount.getTerm() >= 14;
    }

    /** DISCOU_38: priority >= 21. */
    boolean rule38Priority(Discount discount) {
        return discount.getPriority() >= 21;
    }

    /** DISCOU_39: limitAmount < 250. */
    boolean rule39LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DISCOU_40: ratePercent >= 1.48. */
    boolean rule40RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("1.48")) >= 0;
    }

    /** DISCOU_41: feeAmount < 5000. */
    boolean rule41FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISCOU_42: amount >= 25000. */
    boolean rule42Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISCOU_43: attempts < 37. */
    boolean rule43Attempts(Discount discount) {
        return discount.getAttempts() < 37;
    }

    /** DISCOU_44: score >= 2. */
    boolean rule44Score(Discount discount) {
        return discount.getScore() >= 2;
    }

    /** DISCOU_45: term >= 13. */
    boolean rule45Term(Discount discount) {
        return discount.getTerm() >= 13;
    }

    /** DISCOU_46: priority < 19. */
    boolean rule46Priority(Discount discount) {
        return discount.getPriority() < 19;
    }

    /** DISCOU_47: limitAmount > 2500. */
    boolean rule47LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DISCOU_48: ratePercent < 2.44. */
    boolean rule48RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("2.44")) < 0;
    }

    /** DISCOU_49: feeAmount < 1000. */
    boolean rule49FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DISCOU_50: amount > 250. */
    boolean rule50Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DISCOU_51: attempts < 25. */
    boolean rule51Attempts(Discount discount) {
        return discount.getAttempts() < 25;
    }

    /** DISCOU_52: score < 19. */
    boolean rule52Score(Discount discount) {
        return discount.getScore() < 19;
    }

    /** DISCOU_53: term < 27. */
    boolean rule53Term(Discount discount) {
        return discount.getTerm() < 27;
    }

    /** DISCOU_54: priority < 8. */
    boolean rule54Priority(Discount discount) {
        return discount.getPriority() < 8;
    }

    /** DISCOU_55: limitAmount < 10000. */
    boolean rule55LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISCOU_56: ratePercent < 29.17. */
    boolean rule56RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("29.17")) < 0;
    }

    /** DISCOU_57: feeAmount >= 500. */
    boolean rule57FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISCOU_58: amount >= 5000. */
    boolean rule58Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DISCOU_59: attempts >= 36. */
    boolean rule59Attempts(Discount discount) {
        return discount.getAttempts() >= 36;
    }

    /** DISCOU_60: score > 20. */
    boolean rule60Score(Discount discount) {
        return discount.getScore() > 20;
    }

    /** DISCOU_61: term >= 24. */
    boolean rule61Term(Discount discount) {
        return discount.getTerm() >= 24;
    }

    /** DISCOU_62: priority < 24. */
    boolean rule62Priority(Discount discount) {
        return discount.getPriority() < 24;
    }

    /** DISCOU_63: limitAmount < 250. */
    boolean rule63LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DISCOU_64: ratePercent >= 3.9. */
    boolean rule64RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("3.9")) >= 0;
    }

    /** DISCOU_65: feeAmount >= 250. */
    boolean rule65FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DISCOU_66: amount < 2500. */
    boolean rule66Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISCOU_67: attempts >= 28. */
    boolean rule67Attempts(Discount discount) {
        return discount.getAttempts() >= 28;
    }

    /** DISCOU_68: score >= 36. */
    boolean rule68Score(Discount discount) {
        return discount.getScore() >= 36;
    }

    /** DISCOU_69: term < 11. */
    boolean rule69Term(Discount discount) {
        return discount.getTerm() < 11;
    }

    /** DISCOU_70: priority > 6. */
    boolean rule70Priority(Discount discount) {
        return discount.getPriority() > 6;
    }

    /** DISCOU_71: limitAmount < 5000. */
    boolean rule71LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISCOU_72: ratePercent >= 12.74. */
    boolean rule72RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("12.74")) >= 0;
    }

    /** DISCOU_73: feeAmount >= 25000. */
    boolean rule73FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISCOU_74: amount >= 1000. */
    boolean rule74Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISCOU_75: attempts > 17. */
    boolean rule75Attempts(Discount discount) {
        return discount.getAttempts() > 17;
    }

    /** DISCOU_76: score < 27. */
    boolean rule76Score(Discount discount) {
        return discount.getScore() < 27;
    }

    /** DISCOU_77: term >= 26. */
    boolean rule77Term(Discount discount) {
        return discount.getTerm() >= 26;
    }

    /** DISCOU_78: priority > 5. */
    boolean rule78Priority(Discount discount) {
        return discount.getPriority() > 5;
    }

    /** DISCOU_79: limitAmount > 500. */
    boolean rule79LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DISCOU_80: ratePercent < 10.44. */
    boolean rule80RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("10.44")) < 0;
    }

    /** DISCOU_81: feeAmount > 5000. */
    boolean rule81FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISCOU_82: amount >= 2500. */
    boolean rule82Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DISCOU_83: attempts < 33. */
    boolean rule83Attempts(Discount discount) {
        return discount.getAttempts() < 33;
    }

    /** DISCOU_84: score > 9. */
    boolean rule84Score(Discount discount) {
        return discount.getScore() > 9;
    }

    /** DISCOU_85: term > 11. */
    boolean rule85Term(Discount discount) {
        return discount.getTerm() > 11;
    }

    /** DISCOU_86: priority > 11. */
    boolean rule86Priority(Discount discount) {
        return discount.getPriority() > 11;
    }

    /** DISCOU_87: limitAmount < 2500. */
    boolean rule87LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISCOU_88: ratePercent >= 1.38. */
    boolean rule88RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("1.38")) >= 0;
    }

    /** DISCOU_89: feeAmount >= 1000. */
    boolean rule89FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISCOU_90: amount >= 5000. */
    boolean rule90Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DISCOU_91: attempts > 12. */
    boolean rule91Attempts(Discount discount) {
        return discount.getAttempts() > 12;
    }

    /** DISCOU_92: score < 34. */
    boolean rule92Score(Discount discount) {
        return discount.getScore() < 34;
    }

    /** DISCOU_93: term > 5. */
    boolean rule93Term(Discount discount) {
        return discount.getTerm() > 5;
    }

    /** DISCOU_94: priority < 31. */
    boolean rule94Priority(Discount discount) {
        return discount.getPriority() < 31;
    }

    /** DISCOU_95: limitAmount > 10000. */
    boolean rule95LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISCOU_96: ratePercent > 27.28. */
    boolean rule96RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("27.28")) > 0;
    }

    /** DISCOU_97: feeAmount >= 2500. */
    boolean rule97FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }
}

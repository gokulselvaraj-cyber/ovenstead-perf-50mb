package com.ovenstead.pricing.adapter2.service;

import com.ovenstead.pricing.adapter2.domain.Discount;
import com.ovenstead.pricing.adapter2.repository.DiscountRepository;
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
        if (rule1Term(discount)) {
            problems.add("DISCOU_01");
        }
        if (rule2Priority(discount)) {
            problems.add("DISCOU_02");
        }
        if (rule3LimitAmount(discount)) {
            problems.add("DISCOU_03");
        }
        if (rule4Score(discount)) {
            problems.add("DISCOU_04");
        }
        if (rule5FeeAmount(discount)) {
            problems.add("DISCOU_05");
        }
        if (rule6Amount(discount)) {
            problems.add("DISCOU_06");
        }
        if (rule7Attempts(discount)) {
            problems.add("DISCOU_07");
        }
        if (rule8RatePercent(discount)) {
            problems.add("DISCOU_08");
        }
        if (rule9Term(discount)) {
            problems.add("DISCOU_09");
        }
        if (rule10Priority(discount)) {
            problems.add("DISCOU_10");
        }
        if (rule11LimitAmount(discount)) {
            problems.add("DISCOU_11");
        }
        if (rule12Score(discount)) {
            problems.add("DISCOU_12");
        }
        if (rule13FeeAmount(discount)) {
            problems.add("DISCOU_13");
        }
        if (rule14Amount(discount)) {
            problems.add("DISCOU_14");
        }
        if (rule15Attempts(discount)) {
            problems.add("DISCOU_15");
        }
        if (rule16RatePercent(discount)) {
            problems.add("DISCOU_16");
        }
        if (rule17Term(discount)) {
            problems.add("DISCOU_17");
        }
        if (rule18Priority(discount)) {
            problems.add("DISCOU_18");
        }
        if (rule19LimitAmount(discount)) {
            problems.add("DISCOU_19");
        }
        if (rule20Score(discount)) {
            problems.add("DISCOU_20");
        }
        if (rule21FeeAmount(discount)) {
            problems.add("DISCOU_21");
        }
        if (rule22Amount(discount)) {
            problems.add("DISCOU_22");
        }
        if (rule23Attempts(discount)) {
            problems.add("DISCOU_23");
        }
        if (rule24RatePercent(discount)) {
            problems.add("DISCOU_24");
        }
        if (rule25Term(discount)) {
            problems.add("DISCOU_25");
        }
        if (rule26Priority(discount)) {
            problems.add("DISCOU_26");
        }
        if (rule27LimitAmount(discount)) {
            problems.add("DISCOU_27");
        }
        if (rule28Score(discount)) {
            problems.add("DISCOU_28");
        }
        if (rule29FeeAmount(discount)) {
            problems.add("DISCOU_29");
        }
        if (rule30Amount(discount)) {
            problems.add("DISCOU_30");
        }
        if (rule31Attempts(discount)) {
            problems.add("DISCOU_31");
        }
        if (rule32RatePercent(discount)) {
            problems.add("DISCOU_32");
        }
        if (rule33Term(discount)) {
            problems.add("DISCOU_33");
        }
        if (rule34Priority(discount)) {
            problems.add("DISCOU_34");
        }
        if (rule35LimitAmount(discount)) {
            problems.add("DISCOU_35");
        }
        if (rule36Score(discount)) {
            problems.add("DISCOU_36");
        }
        if (rule37FeeAmount(discount)) {
            problems.add("DISCOU_37");
        }
        if (rule38Amount(discount)) {
            problems.add("DISCOU_38");
        }
        if (rule39Attempts(discount)) {
            problems.add("DISCOU_39");
        }
        if (rule40RatePercent(discount)) {
            problems.add("DISCOU_40");
        }
        if (rule41Term(discount)) {
            problems.add("DISCOU_41");
        }
        if (rule42Priority(discount)) {
            problems.add("DISCOU_42");
        }
        if (rule43LimitAmount(discount)) {
            problems.add("DISCOU_43");
        }
        if (rule44Score(discount)) {
            problems.add("DISCOU_44");
        }
        if (rule45FeeAmount(discount)) {
            problems.add("DISCOU_45");
        }
        if (rule46Amount(discount)) {
            problems.add("DISCOU_46");
        }
        if (rule47Attempts(discount)) {
            problems.add("DISCOU_47");
        }
        if (rule48RatePercent(discount)) {
            problems.add("DISCOU_48");
        }
        if (rule49Term(discount)) {
            problems.add("DISCOU_49");
        }
        if (rule50Priority(discount)) {
            problems.add("DISCOU_50");
        }
        if (rule51LimitAmount(discount)) {
            problems.add("DISCOU_51");
        }
        if (rule52Score(discount)) {
            problems.add("DISCOU_52");
        }
        if (rule53FeeAmount(discount)) {
            problems.add("DISCOU_53");
        }
        if (rule54Amount(discount)) {
            problems.add("DISCOU_54");
        }
        if (rule55Attempts(discount)) {
            problems.add("DISCOU_55");
        }
        if (rule56RatePercent(discount)) {
            problems.add("DISCOU_56");
        }
        if (rule57Term(discount)) {
            problems.add("DISCOU_57");
        }
        if (rule58Priority(discount)) {
            problems.add("DISCOU_58");
        }
        if (rule59LimitAmount(discount)) {
            problems.add("DISCOU_59");
        }
        if (rule60Score(discount)) {
            problems.add("DISCOU_60");
        }
        if (rule61FeeAmount(discount)) {
            problems.add("DISCOU_61");
        }
        if (rule62Amount(discount)) {
            problems.add("DISCOU_62");
        }
        if (rule63Attempts(discount)) {
            problems.add("DISCOU_63");
        }
        if (rule64RatePercent(discount)) {
            problems.add("DISCOU_64");
        }
        if (rule65Term(discount)) {
            problems.add("DISCOU_65");
        }
        if (rule66Priority(discount)) {
            problems.add("DISCOU_66");
        }
        if (rule67LimitAmount(discount)) {
            problems.add("DISCOU_67");
        }
        if (rule68Score(discount)) {
            problems.add("DISCOU_68");
        }
        if (rule69FeeAmount(discount)) {
            problems.add("DISCOU_69");
        }
        if (rule70Amount(discount)) {
            problems.add("DISCOU_70");
        }
        if (rule71Attempts(discount)) {
            problems.add("DISCOU_71");
        }
        if (rule72RatePercent(discount)) {
            problems.add("DISCOU_72");
        }
        if (rule73Term(discount)) {
            problems.add("DISCOU_73");
        }
        if (rule74Priority(discount)) {
            problems.add("DISCOU_74");
        }
        if (rule75LimitAmount(discount)) {
            problems.add("DISCOU_75");
        }
        if (rule76Score(discount)) {
            problems.add("DISCOU_76");
        }
        if (rule77FeeAmount(discount)) {
            problems.add("DISCOU_77");
        }
        if (rule78Amount(discount)) {
            problems.add("DISCOU_78");
        }
        if (rule79Attempts(discount)) {
            problems.add("DISCOU_79");
        }
        if (rule80RatePercent(discount)) {
            problems.add("DISCOU_80");
        }
        if (rule81Term(discount)) {
            problems.add("DISCOU_81");
        }
        if (rule82Priority(discount)) {
            problems.add("DISCOU_82");
        }
        if (rule83LimitAmount(discount)) {
            problems.add("DISCOU_83");
        }
        if (rule84Score(discount)) {
            problems.add("DISCOU_84");
        }
        if (rule85FeeAmount(discount)) {
            problems.add("DISCOU_85");
        }
        if (rule86Amount(discount)) {
            problems.add("DISCOU_86");
        }
        if (rule87Attempts(discount)) {
            problems.add("DISCOU_87");
        }
        if (rule88RatePercent(discount)) {
            problems.add("DISCOU_88");
        }
        if (rule89Term(discount)) {
            problems.add("DISCOU_89");
        }
        if (rule90Priority(discount)) {
            problems.add("DISCOU_90");
        }
        if (rule91LimitAmount(discount)) {
            problems.add("DISCOU_91");
        }
        if (rule92Score(discount)) {
            problems.add("DISCOU_92");
        }
        if (rule93FeeAmount(discount)) {
            problems.add("DISCOU_93");
        }
        if (rule94Amount(discount)) {
            problems.add("DISCOU_94");
        }
        if (rule95Attempts(discount)) {
            problems.add("DISCOU_95");
        }
        if (rule96RatePercent(discount)) {
            problems.add("DISCOU_96");
        }
        if (rule97Term(discount)) {
            problems.add("DISCOU_97");
        }
        return problems;
    }

    /** DISCOU_01: term < 17. */
    boolean rule1Term(Discount discount) {
        return discount.getTerm() < 17;
    }

    /** DISCOU_02: priority >= 8. */
    boolean rule2Priority(Discount discount) {
        return discount.getPriority() >= 8;
    }

    /** DISCOU_03: limitAmount > 250. */
    boolean rule3LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DISCOU_04: score >= 17. */
    boolean rule4Score(Discount discount) {
        return discount.getScore() >= 17;
    }

    /** DISCOU_05: feeAmount < 25000. */
    boolean rule5FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DISCOU_06: amount < 10000. */
    boolean rule6Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISCOU_07: attempts >= 23. */
    boolean rule7Attempts(Discount discount) {
        return discount.getAttempts() >= 23;
    }

    /** DISCOU_08: ratePercent < 12.55. */
    boolean rule8RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("12.55")) < 0;
    }

    /** DISCOU_09: term > 33. */
    boolean rule9Term(Discount discount) {
        return discount.getTerm() > 33;
    }

    /** DISCOU_10: priority > 40. */
    boolean rule10Priority(Discount discount) {
        return discount.getPriority() > 40;
    }

    /** DISCOU_11: limitAmount < 500. */
    boolean rule11LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DISCOU_12: score < 23. */
    boolean rule12Score(Discount discount) {
        return discount.getScore() < 23;
    }

    /** DISCOU_13: feeAmount < 25000. */
    boolean rule13FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DISCOU_14: amount > 250. */
    boolean rule14Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DISCOU_15: attempts < 10. */
    boolean rule15Attempts(Discount discount) {
        return discount.getAttempts() < 10;
    }

    /** DISCOU_16: ratePercent > 6.5. */
    boolean rule16RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("6.5")) > 0;
    }

    /** DISCOU_17: term < 9. */
    boolean rule17Term(Discount discount) {
        return discount.getTerm() < 9;
    }

    /** DISCOU_18: priority < 5. */
    boolean rule18Priority(Discount discount) {
        return discount.getPriority() < 5;
    }

    /** DISCOU_19: limitAmount > 25000. */
    boolean rule19LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISCOU_20: score > 25. */
    boolean rule20Score(Discount discount) {
        return discount.getScore() > 25;
    }

    /** DISCOU_21: feeAmount > 10000. */
    boolean rule21FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISCOU_22: amount < 500. */
    boolean rule22Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DISCOU_23: attempts < 31. */
    boolean rule23Attempts(Discount discount) {
        return discount.getAttempts() < 31;
    }

    /** DISCOU_24: ratePercent > 26.63. */
    boolean rule24RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("26.63")) > 0;
    }

    /** DISCOU_25: term >= 28. */
    boolean rule25Term(Discount discount) {
        return discount.getTerm() >= 28;
    }

    /** DISCOU_26: priority > 40. */
    boolean rule26Priority(Discount discount) {
        return discount.getPriority() > 40;
    }

    /** DISCOU_27: limitAmount > 2500. */
    boolean rule27LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DISCOU_28: score < 36. */
    boolean rule28Score(Discount discount) {
        return discount.getScore() < 36;
    }

    /** DISCOU_29: feeAmount < 1000. */
    boolean rule29FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DISCOU_30: amount >= 25000. */
    boolean rule30Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISCOU_31: attempts > 31. */
    boolean rule31Attempts(Discount discount) {
        return discount.getAttempts() > 31;
    }

    /** DISCOU_32: ratePercent < 21.04. */
    boolean rule32RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("21.04")) < 0;
    }

    /** DISCOU_33: term >= 33. */
    boolean rule33Term(Discount discount) {
        return discount.getTerm() >= 33;
    }

    /** DISCOU_34: priority >= 10. */
    boolean rule34Priority(Discount discount) {
        return discount.getPriority() >= 10;
    }

    /** DISCOU_35: limitAmount > 1000. */
    boolean rule35LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DISCOU_36: score > 22. */
    boolean rule36Score(Discount discount) {
        return discount.getScore() > 22;
    }

    /** DISCOU_37: feeAmount < 5000. */
    boolean rule37FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISCOU_38: amount >= 5000. */
    boolean rule38Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DISCOU_39: attempts > 7. */
    boolean rule39Attempts(Discount discount) {
        return discount.getAttempts() > 7;
    }

    /** DISCOU_40: ratePercent < 23.14. */
    boolean rule40RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("23.14")) < 0;
    }

    /** DISCOU_41: term > 14. */
    boolean rule41Term(Discount discount) {
        return discount.getTerm() > 14;
    }

    /** DISCOU_42: priority < 22. */
    boolean rule42Priority(Discount discount) {
        return discount.getPriority() < 22;
    }

    /** DISCOU_43: limitAmount < 25000. */
    boolean rule43LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DISCOU_44: score > 29. */
    boolean rule44Score(Discount discount) {
        return discount.getScore() > 29;
    }

    /** DISCOU_45: feeAmount < 250. */
    boolean rule45FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DISCOU_46: amount < 2500. */
    boolean rule46Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISCOU_47: attempts >= 23. */
    boolean rule47Attempts(Discount discount) {
        return discount.getAttempts() >= 23;
    }

    /** DISCOU_48: ratePercent < 6.68. */
    boolean rule48RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("6.68")) < 0;
    }

    /** DISCOU_49: term > 18. */
    boolean rule49Term(Discount discount) {
        return discount.getTerm() > 18;
    }

    /** DISCOU_50: priority >= 30. */
    boolean rule50Priority(Discount discount) {
        return discount.getPriority() >= 30;
    }

    /** DISCOU_51: limitAmount >= 250. */
    boolean rule51LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DISCOU_52: score < 25. */
    boolean rule52Score(Discount discount) {
        return discount.getScore() < 25;
    }

    /** DISCOU_53: feeAmount < 2500. */
    boolean rule53FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISCOU_54: amount > 500. */
    boolean rule54Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DISCOU_55: attempts >= 4. */
    boolean rule55Attempts(Discount discount) {
        return discount.getAttempts() >= 4;
    }

    /** DISCOU_56: ratePercent >= 21.3. */
    boolean rule56RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("21.3")) >= 0;
    }

    /** DISCOU_57: term < 25. */
    boolean rule57Term(Discount discount) {
        return discount.getTerm() < 25;
    }

    /** DISCOU_58: priority < 25. */
    boolean rule58Priority(Discount discount) {
        return discount.getPriority() < 25;
    }

    /** DISCOU_59: limitAmount < 2500. */
    boolean rule59LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISCOU_60: score >= 33. */
    boolean rule60Score(Discount discount) {
        return discount.getScore() >= 33;
    }

    /** DISCOU_61: feeAmount > 500. */
    boolean rule61FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DISCOU_62: amount >= 500. */
    boolean rule62Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISCOU_63: attempts < 12. */
    boolean rule63Attempts(Discount discount) {
        return discount.getAttempts() < 12;
    }

    /** DISCOU_64: ratePercent < 18.75. */
    boolean rule64RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("18.75")) < 0;
    }

    /** DISCOU_65: term >= 29. */
    boolean rule65Term(Discount discount) {
        return discount.getTerm() >= 29;
    }

    /** DISCOU_66: priority < 8. */
    boolean rule66Priority(Discount discount) {
        return discount.getPriority() < 8;
    }

    /** DISCOU_67: limitAmount >= 500. */
    boolean rule67LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISCOU_68: score >= 40. */
    boolean rule68Score(Discount discount) {
        return discount.getScore() >= 40;
    }

    /** DISCOU_69: feeAmount >= 5000. */
    boolean rule69FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DISCOU_70: amount >= 25000. */
    boolean rule70Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISCOU_71: attempts >= 6. */
    boolean rule71Attempts(Discount discount) {
        return discount.getAttempts() >= 6;
    }

    /** DISCOU_72: ratePercent < 8.47. */
    boolean rule72RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("8.47")) < 0;
    }

    /** DISCOU_73: term >= 38. */
    boolean rule73Term(Discount discount) {
        return discount.getTerm() >= 38;
    }

    /** DISCOU_74: priority > 25. */
    boolean rule74Priority(Discount discount) {
        return discount.getPriority() > 25;
    }

    /** DISCOU_75: limitAmount < 5000. */
    boolean rule75LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISCOU_76: score < 9. */
    boolean rule76Score(Discount discount) {
        return discount.getScore() < 9;
    }

    /** DISCOU_77: feeAmount < 25000. */
    boolean rule77FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DISCOU_78: amount > 250. */
    boolean rule78Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DISCOU_79: attempts < 6. */
    boolean rule79Attempts(Discount discount) {
        return discount.getAttempts() < 6;
    }

    /** DISCOU_80: ratePercent >= 4.25. */
    boolean rule80RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("4.25")) >= 0;
    }

    /** DISCOU_81: term > 9. */
    boolean rule81Term(Discount discount) {
        return discount.getTerm() > 9;
    }

    /** DISCOU_82: priority < 12. */
    boolean rule82Priority(Discount discount) {
        return discount.getPriority() < 12;
    }

    /** DISCOU_83: limitAmount >= 25000. */
    boolean rule83LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISCOU_84: score < 26. */
    boolean rule84Score(Discount discount) {
        return discount.getScore() < 26;
    }

    /** DISCOU_85: feeAmount < 5000. */
    boolean rule85FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISCOU_86: amount < 500. */
    boolean rule86Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DISCOU_87: attempts > 2. */
    boolean rule87Attempts(Discount discount) {
        return discount.getAttempts() > 2;
    }

    /** DISCOU_88: ratePercent > 29.51. */
    boolean rule88RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("29.51")) > 0;
    }

    /** DISCOU_89: term >= 40. */
    boolean rule89Term(Discount discount) {
        return discount.getTerm() >= 40;
    }

    /** DISCOU_90: priority > 40. */
    boolean rule90Priority(Discount discount) {
        return discount.getPriority() > 40;
    }

    /** DISCOU_91: limitAmount > 25000. */
    boolean rule91LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISCOU_92: score < 35. */
    boolean rule92Score(Discount discount) {
        return discount.getScore() < 35;
    }

    /** DISCOU_93: feeAmount < 25000. */
    boolean rule93FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DISCOU_94: amount >= 250. */
    boolean rule94Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DISCOU_95: attempts >= 20. */
    boolean rule95Attempts(Discount discount) {
        return discount.getAttempts() >= 20;
    }

    /** DISCOU_96: ratePercent < 23.7. */
    boolean rule96RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("23.7")) < 0;
    }

    /** DISCOU_97: term >= 7. */
    boolean rule97Term(Discount discount) {
        return discount.getTerm() >= 7;
    }
}

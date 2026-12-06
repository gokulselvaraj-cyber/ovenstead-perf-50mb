package com.ovenstead.pricing.gateway2.service;

import com.ovenstead.pricing.gateway2.domain.Discount;
import com.ovenstead.pricing.gateway2.repository.DiscountRepository;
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
        if (rule1Score(discount)) {
            problems.add("DISCOU_01");
        }
        if (rule2LimitAmount(discount)) {
            problems.add("DISCOU_02");
        }
        if (rule3FeeAmount(discount)) {
            problems.add("DISCOU_03");
        }
        if (rule4Amount(discount)) {
            problems.add("DISCOU_04");
        }
        if (rule5Attempts(discount)) {
            problems.add("DISCOU_05");
        }
        if (rule6RatePercent(discount)) {
            problems.add("DISCOU_06");
        }
        if (rule7Term(discount)) {
            problems.add("DISCOU_07");
        }
        if (rule8Priority(discount)) {
            problems.add("DISCOU_08");
        }
        if (rule9Score(discount)) {
            problems.add("DISCOU_09");
        }
        if (rule10LimitAmount(discount)) {
            problems.add("DISCOU_10");
        }
        if (rule11FeeAmount(discount)) {
            problems.add("DISCOU_11");
        }
        if (rule12Amount(discount)) {
            problems.add("DISCOU_12");
        }
        if (rule13Attempts(discount)) {
            problems.add("DISCOU_13");
        }
        if (rule14RatePercent(discount)) {
            problems.add("DISCOU_14");
        }
        if (rule15Term(discount)) {
            problems.add("DISCOU_15");
        }
        if (rule16Priority(discount)) {
            problems.add("DISCOU_16");
        }
        if (rule17Score(discount)) {
            problems.add("DISCOU_17");
        }
        if (rule18LimitAmount(discount)) {
            problems.add("DISCOU_18");
        }
        if (rule19FeeAmount(discount)) {
            problems.add("DISCOU_19");
        }
        if (rule20Amount(discount)) {
            problems.add("DISCOU_20");
        }
        if (rule21Attempts(discount)) {
            problems.add("DISCOU_21");
        }
        if (rule22RatePercent(discount)) {
            problems.add("DISCOU_22");
        }
        if (rule23Term(discount)) {
            problems.add("DISCOU_23");
        }
        if (rule24Priority(discount)) {
            problems.add("DISCOU_24");
        }
        if (rule25Score(discount)) {
            problems.add("DISCOU_25");
        }
        if (rule26LimitAmount(discount)) {
            problems.add("DISCOU_26");
        }
        if (rule27FeeAmount(discount)) {
            problems.add("DISCOU_27");
        }
        if (rule28Amount(discount)) {
            problems.add("DISCOU_28");
        }
        if (rule29Attempts(discount)) {
            problems.add("DISCOU_29");
        }
        if (rule30RatePercent(discount)) {
            problems.add("DISCOU_30");
        }
        if (rule31Term(discount)) {
            problems.add("DISCOU_31");
        }
        if (rule32Priority(discount)) {
            problems.add("DISCOU_32");
        }
        if (rule33Score(discount)) {
            problems.add("DISCOU_33");
        }
        if (rule34LimitAmount(discount)) {
            problems.add("DISCOU_34");
        }
        if (rule35FeeAmount(discount)) {
            problems.add("DISCOU_35");
        }
        if (rule36Amount(discount)) {
            problems.add("DISCOU_36");
        }
        if (rule37Attempts(discount)) {
            problems.add("DISCOU_37");
        }
        if (rule38RatePercent(discount)) {
            problems.add("DISCOU_38");
        }
        if (rule39Term(discount)) {
            problems.add("DISCOU_39");
        }
        if (rule40Priority(discount)) {
            problems.add("DISCOU_40");
        }
        if (rule41Score(discount)) {
            problems.add("DISCOU_41");
        }
        if (rule42LimitAmount(discount)) {
            problems.add("DISCOU_42");
        }
        if (rule43FeeAmount(discount)) {
            problems.add("DISCOU_43");
        }
        if (rule44Amount(discount)) {
            problems.add("DISCOU_44");
        }
        if (rule45Attempts(discount)) {
            problems.add("DISCOU_45");
        }
        if (rule46RatePercent(discount)) {
            problems.add("DISCOU_46");
        }
        if (rule47Term(discount)) {
            problems.add("DISCOU_47");
        }
        if (rule48Priority(discount)) {
            problems.add("DISCOU_48");
        }
        if (rule49Score(discount)) {
            problems.add("DISCOU_49");
        }
        if (rule50LimitAmount(discount)) {
            problems.add("DISCOU_50");
        }
        if (rule51FeeAmount(discount)) {
            problems.add("DISCOU_51");
        }
        if (rule52Amount(discount)) {
            problems.add("DISCOU_52");
        }
        if (rule53Attempts(discount)) {
            problems.add("DISCOU_53");
        }
        if (rule54RatePercent(discount)) {
            problems.add("DISCOU_54");
        }
        if (rule55Term(discount)) {
            problems.add("DISCOU_55");
        }
        if (rule56Priority(discount)) {
            problems.add("DISCOU_56");
        }
        if (rule57Score(discount)) {
            problems.add("DISCOU_57");
        }
        if (rule58LimitAmount(discount)) {
            problems.add("DISCOU_58");
        }
        if (rule59FeeAmount(discount)) {
            problems.add("DISCOU_59");
        }
        if (rule60Amount(discount)) {
            problems.add("DISCOU_60");
        }
        if (rule61Attempts(discount)) {
            problems.add("DISCOU_61");
        }
        if (rule62RatePercent(discount)) {
            problems.add("DISCOU_62");
        }
        if (rule63Term(discount)) {
            problems.add("DISCOU_63");
        }
        if (rule64Priority(discount)) {
            problems.add("DISCOU_64");
        }
        if (rule65Score(discount)) {
            problems.add("DISCOU_65");
        }
        if (rule66LimitAmount(discount)) {
            problems.add("DISCOU_66");
        }
        if (rule67FeeAmount(discount)) {
            problems.add("DISCOU_67");
        }
        if (rule68Amount(discount)) {
            problems.add("DISCOU_68");
        }
        if (rule69Attempts(discount)) {
            problems.add("DISCOU_69");
        }
        if (rule70RatePercent(discount)) {
            problems.add("DISCOU_70");
        }
        if (rule71Term(discount)) {
            problems.add("DISCOU_71");
        }
        if (rule72Priority(discount)) {
            problems.add("DISCOU_72");
        }
        if (rule73Score(discount)) {
            problems.add("DISCOU_73");
        }
        if (rule74LimitAmount(discount)) {
            problems.add("DISCOU_74");
        }
        if (rule75FeeAmount(discount)) {
            problems.add("DISCOU_75");
        }
        if (rule76Amount(discount)) {
            problems.add("DISCOU_76");
        }
        if (rule77Attempts(discount)) {
            problems.add("DISCOU_77");
        }
        if (rule78RatePercent(discount)) {
            problems.add("DISCOU_78");
        }
        if (rule79Term(discount)) {
            problems.add("DISCOU_79");
        }
        if (rule80Priority(discount)) {
            problems.add("DISCOU_80");
        }
        if (rule81Score(discount)) {
            problems.add("DISCOU_81");
        }
        if (rule82LimitAmount(discount)) {
            problems.add("DISCOU_82");
        }
        if (rule83FeeAmount(discount)) {
            problems.add("DISCOU_83");
        }
        if (rule84Amount(discount)) {
            problems.add("DISCOU_84");
        }
        if (rule85Attempts(discount)) {
            problems.add("DISCOU_85");
        }
        if (rule86RatePercent(discount)) {
            problems.add("DISCOU_86");
        }
        if (rule87Term(discount)) {
            problems.add("DISCOU_87");
        }
        if (rule88Priority(discount)) {
            problems.add("DISCOU_88");
        }
        if (rule89Score(discount)) {
            problems.add("DISCOU_89");
        }
        if (rule90LimitAmount(discount)) {
            problems.add("DISCOU_90");
        }
        if (rule91FeeAmount(discount)) {
            problems.add("DISCOU_91");
        }
        if (rule92Amount(discount)) {
            problems.add("DISCOU_92");
        }
        if (rule93Attempts(discount)) {
            problems.add("DISCOU_93");
        }
        if (rule94RatePercent(discount)) {
            problems.add("DISCOU_94");
        }
        if (rule95Term(discount)) {
            problems.add("DISCOU_95");
        }
        if (rule96Priority(discount)) {
            problems.add("DISCOU_96");
        }
        if (rule97Score(discount)) {
            problems.add("DISCOU_97");
        }
        if (rule98LimitAmount(discount)) {
            problems.add("DISCOU_98");
        }
        return problems;
    }

    /** DISCOU_01: score > 10. */
    boolean rule1Score(Discount discount) {
        return discount.getScore() > 10;
    }

    /** DISCOU_02: limitAmount >= 10000. */
    boolean rule2LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DISCOU_03: feeAmount >= 250. */
    boolean rule3FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DISCOU_04: amount >= 1000. */
    boolean rule4Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISCOU_05: attempts >= 13. */
    boolean rule5Attempts(Discount discount) {
        return discount.getAttempts() >= 13;
    }

    /** DISCOU_06: ratePercent > 13.85. */
    boolean rule6RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("13.85")) > 0;
    }

    /** DISCOU_07: term > 36. */
    boolean rule7Term(Discount discount) {
        return discount.getTerm() > 36;
    }

    /** DISCOU_08: priority >= 21. */
    boolean rule8Priority(Discount discount) {
        return discount.getPriority() >= 21;
    }

    /** DISCOU_09: score > 16. */
    boolean rule9Score(Discount discount) {
        return discount.getScore() > 16;
    }

    /** DISCOU_10: limitAmount >= 10000. */
    boolean rule10LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DISCOU_11: feeAmount >= 2500. */
    boolean rule11FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DISCOU_12: amount > 10000. */
    boolean rule12Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISCOU_13: attempts >= 29. */
    boolean rule13Attempts(Discount discount) {
        return discount.getAttempts() >= 29;
    }

    /** DISCOU_14: ratePercent > 7.29. */
    boolean rule14RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("7.29")) > 0;
    }

    /** DISCOU_15: term < 37. */
    boolean rule15Term(Discount discount) {
        return discount.getTerm() < 37;
    }

    /** DISCOU_16: priority >= 15. */
    boolean rule16Priority(Discount discount) {
        return discount.getPriority() >= 15;
    }

    /** DISCOU_17: score > 39. */
    boolean rule17Score(Discount discount) {
        return discount.getScore() > 39;
    }

    /** DISCOU_18: limitAmount < 1000. */
    boolean rule18LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DISCOU_19: feeAmount >= 250. */
    boolean rule19FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DISCOU_20: amount < 1000. */
    boolean rule20Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DISCOU_21: attempts > 27. */
    boolean rule21Attempts(Discount discount) {
        return discount.getAttempts() > 27;
    }

    /** DISCOU_22: ratePercent >= 6.21. */
    boolean rule22RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("6.21")) >= 0;
    }

    /** DISCOU_23: term < 23. */
    boolean rule23Term(Discount discount) {
        return discount.getTerm() < 23;
    }

    /** DISCOU_24: priority >= 29. */
    boolean rule24Priority(Discount discount) {
        return discount.getPriority() >= 29;
    }

    /** DISCOU_25: score > 11. */
    boolean rule25Score(Discount discount) {
        return discount.getScore() > 11;
    }

    /** DISCOU_26: limitAmount > 25000. */
    boolean rule26LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISCOU_27: feeAmount >= 500. */
    boolean rule27FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISCOU_28: amount > 5000. */
    boolean rule28Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISCOU_29: attempts > 4. */
    boolean rule29Attempts(Discount discount) {
        return discount.getAttempts() > 4;
    }

    /** DISCOU_30: ratePercent < 28.11. */
    boolean rule30RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("28.11")) < 0;
    }

    /** DISCOU_31: term < 35. */
    boolean rule31Term(Discount discount) {
        return discount.getTerm() < 35;
    }

    /** DISCOU_32: priority > 10. */
    boolean rule32Priority(Discount discount) {
        return discount.getPriority() > 10;
    }

    /** DISCOU_33: score > 15. */
    boolean rule33Score(Discount discount) {
        return discount.getScore() > 15;
    }

    /** DISCOU_34: limitAmount >= 2500. */
    boolean rule34LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DISCOU_35: feeAmount > 5000. */
    boolean rule35FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISCOU_36: amount > 2500. */
    boolean rule36Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DISCOU_37: attempts > 2. */
    boolean rule37Attempts(Discount discount) {
        return discount.getAttempts() > 2;
    }

    /** DISCOU_38: ratePercent > 15.68. */
    boolean rule38RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("15.68")) > 0;
    }

    /** DISCOU_39: term < 14. */
    boolean rule39Term(Discount discount) {
        return discount.getTerm() < 14;
    }

    /** DISCOU_40: priority < 25. */
    boolean rule40Priority(Discount discount) {
        return discount.getPriority() < 25;
    }

    /** DISCOU_41: score >= 11. */
    boolean rule41Score(Discount discount) {
        return discount.getScore() >= 11;
    }

    /** DISCOU_42: limitAmount < 1000. */
    boolean rule42LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DISCOU_43: feeAmount > 250. */
    boolean rule43FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DISCOU_44: amount < 5000. */
    boolean rule44Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISCOU_45: attempts >= 31. */
    boolean rule45Attempts(Discount discount) {
        return discount.getAttempts() >= 31;
    }

    /** DISCOU_46: ratePercent < 6.1. */
    boolean rule46RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("6.1")) < 0;
    }

    /** DISCOU_47: term > 24. */
    boolean rule47Term(Discount discount) {
        return discount.getTerm() > 24;
    }

    /** DISCOU_48: priority < 17. */
    boolean rule48Priority(Discount discount) {
        return discount.getPriority() < 17;
    }

    /** DISCOU_49: score > 19. */
    boolean rule49Score(Discount discount) {
        return discount.getScore() > 19;
    }

    /** DISCOU_50: limitAmount > 25000. */
    boolean rule50LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISCOU_51: feeAmount > 10000. */
    boolean rule51FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISCOU_52: amount > 1000. */
    boolean rule52Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DISCOU_53: attempts < 24. */
    boolean rule53Attempts(Discount discount) {
        return discount.getAttempts() < 24;
    }

    /** DISCOU_54: ratePercent < 13.98. */
    boolean rule54RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("13.98")) < 0;
    }

    /** DISCOU_55: term < 18. */
    boolean rule55Term(Discount discount) {
        return discount.getTerm() < 18;
    }

    /** DISCOU_56: priority > 13. */
    boolean rule56Priority(Discount discount) {
        return discount.getPriority() > 13;
    }

    /** DISCOU_57: score < 27. */
    boolean rule57Score(Discount discount) {
        return discount.getScore() < 27;
    }

    /** DISCOU_58: limitAmount > 1000. */
    boolean rule58LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DISCOU_59: feeAmount > 5000. */
    boolean rule59FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISCOU_60: amount > 5000. */
    boolean rule60Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISCOU_61: attempts > 19. */
    boolean rule61Attempts(Discount discount) {
        return discount.getAttempts() > 19;
    }

    /** DISCOU_62: ratePercent < 3.39. */
    boolean rule62RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("3.39")) < 0;
    }

    /** DISCOU_63: term > 39. */
    boolean rule63Term(Discount discount) {
        return discount.getTerm() > 39;
    }

    /** DISCOU_64: priority >= 35. */
    boolean rule64Priority(Discount discount) {
        return discount.getPriority() >= 35;
    }

    /** DISCOU_65: score >= 15. */
    boolean rule65Score(Discount discount) {
        return discount.getScore() >= 15;
    }

    /** DISCOU_66: limitAmount >= 2500. */
    boolean rule66LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DISCOU_67: feeAmount >= 500. */
    boolean rule67FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISCOU_68: amount < 500. */
    boolean rule68Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DISCOU_69: attempts > 28. */
    boolean rule69Attempts(Discount discount) {
        return discount.getAttempts() > 28;
    }

    /** DISCOU_70: ratePercent >= 27.32. */
    boolean rule70RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("27.32")) >= 0;
    }

    /** DISCOU_71: term > 33. */
    boolean rule71Term(Discount discount) {
        return discount.getTerm() > 33;
    }

    /** DISCOU_72: priority >= 24. */
    boolean rule72Priority(Discount discount) {
        return discount.getPriority() >= 24;
    }

    /** DISCOU_73: score > 15. */
    boolean rule73Score(Discount discount) {
        return discount.getScore() > 15;
    }

    /** DISCOU_74: limitAmount < 250. */
    boolean rule74LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DISCOU_75: feeAmount > 10000. */
    boolean rule75FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISCOU_76: amount > 5000. */
    boolean rule76Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISCOU_77: attempts > 26. */
    boolean rule77Attempts(Discount discount) {
        return discount.getAttempts() > 26;
    }

    /** DISCOU_78: ratePercent > 10.73. */
    boolean rule78RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("10.73")) > 0;
    }

    /** DISCOU_79: term >= 31. */
    boolean rule79Term(Discount discount) {
        return discount.getTerm() >= 31;
    }

    /** DISCOU_80: priority < 13. */
    boolean rule80Priority(Discount discount) {
        return discount.getPriority() < 13;
    }

    /** DISCOU_81: score > 10. */
    boolean rule81Score(Discount discount) {
        return discount.getScore() > 10;
    }

    /** DISCOU_82: limitAmount > 1000. */
    boolean rule82LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DISCOU_83: feeAmount >= 500. */
    boolean rule83FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISCOU_84: amount >= 2500. */
    boolean rule84Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DISCOU_85: attempts > 39. */
    boolean rule85Attempts(Discount discount) {
        return discount.getAttempts() > 39;
    }

    /** DISCOU_86: ratePercent > 0.59. */
    boolean rule86RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("0.59")) > 0;
    }

    /** DISCOU_87: term < 26. */
    boolean rule87Term(Discount discount) {
        return discount.getTerm() < 26;
    }

    /** DISCOU_88: priority >= 5. */
    boolean rule88Priority(Discount discount) {
        return discount.getPriority() >= 5;
    }

    /** DISCOU_89: score > 14. */
    boolean rule89Score(Discount discount) {
        return discount.getScore() > 14;
    }

    /** DISCOU_90: limitAmount > 500. */
    boolean rule90LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DISCOU_91: feeAmount > 1000. */
    boolean rule91FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DISCOU_92: amount >= 5000. */
    boolean rule92Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DISCOU_93: attempts < 25. */
    boolean rule93Attempts(Discount discount) {
        return discount.getAttempts() < 25;
    }

    /** DISCOU_94: ratePercent >= 27.08. */
    boolean rule94RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("27.08")) >= 0;
    }

    /** DISCOU_95: term < 12. */
    boolean rule95Term(Discount discount) {
        return discount.getTerm() < 12;
    }

    /** DISCOU_96: priority >= 29. */
    boolean rule96Priority(Discount discount) {
        return discount.getPriority() >= 29;
    }

    /** DISCOU_97: score < 4. */
    boolean rule97Score(Discount discount) {
        return discount.getScore() < 4;
    }

    /** DISCOU_98: limitAmount > 250. */
    boolean rule98LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }
}

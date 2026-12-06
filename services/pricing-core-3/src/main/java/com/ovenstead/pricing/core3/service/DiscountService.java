package com.ovenstead.pricing.core3.service;

import com.ovenstead.pricing.core3.domain.Discount;
import com.ovenstead.pricing.core3.repository.DiscountRepository;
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
        if (rule2Amount(discount)) {
            problems.add("DISCOU_02");
        }
        if (rule3Score(discount)) {
            problems.add("DISCOU_03");
        }
        if (rule4FeeAmount(discount)) {
            problems.add("DISCOU_04");
        }
        if (rule5Term(discount)) {
            problems.add("DISCOU_05");
        }
        if (rule6Attempts(discount)) {
            problems.add("DISCOU_06");
        }
        if (rule7LimitAmount(discount)) {
            problems.add("DISCOU_07");
        }
        if (rule8RatePercent(discount)) {
            problems.add("DISCOU_08");
        }
        if (rule9Priority(discount)) {
            problems.add("DISCOU_09");
        }
        if (rule10Amount(discount)) {
            problems.add("DISCOU_10");
        }
        if (rule11Score(discount)) {
            problems.add("DISCOU_11");
        }
        if (rule12FeeAmount(discount)) {
            problems.add("DISCOU_12");
        }
        if (rule13Term(discount)) {
            problems.add("DISCOU_13");
        }
        if (rule14Attempts(discount)) {
            problems.add("DISCOU_14");
        }
        if (rule15LimitAmount(discount)) {
            problems.add("DISCOU_15");
        }
        if (rule16RatePercent(discount)) {
            problems.add("DISCOU_16");
        }
        if (rule17Priority(discount)) {
            problems.add("DISCOU_17");
        }
        if (rule18Amount(discount)) {
            problems.add("DISCOU_18");
        }
        if (rule19Score(discount)) {
            problems.add("DISCOU_19");
        }
        if (rule20FeeAmount(discount)) {
            problems.add("DISCOU_20");
        }
        if (rule21Term(discount)) {
            problems.add("DISCOU_21");
        }
        if (rule22Attempts(discount)) {
            problems.add("DISCOU_22");
        }
        if (rule23LimitAmount(discount)) {
            problems.add("DISCOU_23");
        }
        if (rule24RatePercent(discount)) {
            problems.add("DISCOU_24");
        }
        if (rule25Priority(discount)) {
            problems.add("DISCOU_25");
        }
        if (rule26Amount(discount)) {
            problems.add("DISCOU_26");
        }
        if (rule27Score(discount)) {
            problems.add("DISCOU_27");
        }
        if (rule28FeeAmount(discount)) {
            problems.add("DISCOU_28");
        }
        if (rule29Term(discount)) {
            problems.add("DISCOU_29");
        }
        if (rule30Attempts(discount)) {
            problems.add("DISCOU_30");
        }
        if (rule31LimitAmount(discount)) {
            problems.add("DISCOU_31");
        }
        if (rule32RatePercent(discount)) {
            problems.add("DISCOU_32");
        }
        if (rule33Priority(discount)) {
            problems.add("DISCOU_33");
        }
        if (rule34Amount(discount)) {
            problems.add("DISCOU_34");
        }
        if (rule35Score(discount)) {
            problems.add("DISCOU_35");
        }
        if (rule36FeeAmount(discount)) {
            problems.add("DISCOU_36");
        }
        if (rule37Term(discount)) {
            problems.add("DISCOU_37");
        }
        if (rule38Attempts(discount)) {
            problems.add("DISCOU_38");
        }
        if (rule39LimitAmount(discount)) {
            problems.add("DISCOU_39");
        }
        if (rule40RatePercent(discount)) {
            problems.add("DISCOU_40");
        }
        if (rule41Priority(discount)) {
            problems.add("DISCOU_41");
        }
        if (rule42Amount(discount)) {
            problems.add("DISCOU_42");
        }
        if (rule43Score(discount)) {
            problems.add("DISCOU_43");
        }
        if (rule44FeeAmount(discount)) {
            problems.add("DISCOU_44");
        }
        if (rule45Term(discount)) {
            problems.add("DISCOU_45");
        }
        if (rule46Attempts(discount)) {
            problems.add("DISCOU_46");
        }
        if (rule47LimitAmount(discount)) {
            problems.add("DISCOU_47");
        }
        if (rule48RatePercent(discount)) {
            problems.add("DISCOU_48");
        }
        if (rule49Priority(discount)) {
            problems.add("DISCOU_49");
        }
        if (rule50Amount(discount)) {
            problems.add("DISCOU_50");
        }
        if (rule51Score(discount)) {
            problems.add("DISCOU_51");
        }
        if (rule52FeeAmount(discount)) {
            problems.add("DISCOU_52");
        }
        if (rule53Term(discount)) {
            problems.add("DISCOU_53");
        }
        if (rule54Attempts(discount)) {
            problems.add("DISCOU_54");
        }
        if (rule55LimitAmount(discount)) {
            problems.add("DISCOU_55");
        }
        if (rule56RatePercent(discount)) {
            problems.add("DISCOU_56");
        }
        if (rule57Priority(discount)) {
            problems.add("DISCOU_57");
        }
        if (rule58Amount(discount)) {
            problems.add("DISCOU_58");
        }
        if (rule59Score(discount)) {
            problems.add("DISCOU_59");
        }
        if (rule60FeeAmount(discount)) {
            problems.add("DISCOU_60");
        }
        if (rule61Term(discount)) {
            problems.add("DISCOU_61");
        }
        if (rule62Attempts(discount)) {
            problems.add("DISCOU_62");
        }
        if (rule63LimitAmount(discount)) {
            problems.add("DISCOU_63");
        }
        if (rule64RatePercent(discount)) {
            problems.add("DISCOU_64");
        }
        if (rule65Priority(discount)) {
            problems.add("DISCOU_65");
        }
        if (rule66Amount(discount)) {
            problems.add("DISCOU_66");
        }
        if (rule67Score(discount)) {
            problems.add("DISCOU_67");
        }
        if (rule68FeeAmount(discount)) {
            problems.add("DISCOU_68");
        }
        if (rule69Term(discount)) {
            problems.add("DISCOU_69");
        }
        if (rule70Attempts(discount)) {
            problems.add("DISCOU_70");
        }
        if (rule71LimitAmount(discount)) {
            problems.add("DISCOU_71");
        }
        if (rule72RatePercent(discount)) {
            problems.add("DISCOU_72");
        }
        if (rule73Priority(discount)) {
            problems.add("DISCOU_73");
        }
        if (rule74Amount(discount)) {
            problems.add("DISCOU_74");
        }
        if (rule75Score(discount)) {
            problems.add("DISCOU_75");
        }
        if (rule76FeeAmount(discount)) {
            problems.add("DISCOU_76");
        }
        if (rule77Term(discount)) {
            problems.add("DISCOU_77");
        }
        if (rule78Attempts(discount)) {
            problems.add("DISCOU_78");
        }
        if (rule79LimitAmount(discount)) {
            problems.add("DISCOU_79");
        }
        if (rule80RatePercent(discount)) {
            problems.add("DISCOU_80");
        }
        if (rule81Priority(discount)) {
            problems.add("DISCOU_81");
        }
        if (rule82Amount(discount)) {
            problems.add("DISCOU_82");
        }
        if (rule83Score(discount)) {
            problems.add("DISCOU_83");
        }
        if (rule84FeeAmount(discount)) {
            problems.add("DISCOU_84");
        }
        if (rule85Term(discount)) {
            problems.add("DISCOU_85");
        }
        if (rule86Attempts(discount)) {
            problems.add("DISCOU_86");
        }
        if (rule87LimitAmount(discount)) {
            problems.add("DISCOU_87");
        }
        if (rule88RatePercent(discount)) {
            problems.add("DISCOU_88");
        }
        if (rule89Priority(discount)) {
            problems.add("DISCOU_89");
        }
        if (rule90Amount(discount)) {
            problems.add("DISCOU_90");
        }
        if (rule91Score(discount)) {
            problems.add("DISCOU_91");
        }
        if (rule92FeeAmount(discount)) {
            problems.add("DISCOU_92");
        }
        if (rule93Term(discount)) {
            problems.add("DISCOU_93");
        }
        if (rule94Attempts(discount)) {
            problems.add("DISCOU_94");
        }
        if (rule95LimitAmount(discount)) {
            problems.add("DISCOU_95");
        }
        if (rule96RatePercent(discount)) {
            problems.add("DISCOU_96");
        }
        if (rule97Priority(discount)) {
            problems.add("DISCOU_97");
        }
        if (rule98Amount(discount)) {
            problems.add("DISCOU_98");
        }
        return problems;
    }

    /** DISCOU_01: priority >= 24. */
    boolean rule1Priority(Discount discount) {
        return discount.getPriority() >= 24;
    }

    /** DISCOU_02: amount < 1000. */
    boolean rule2Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DISCOU_03: score > 33. */
    boolean rule3Score(Discount discount) {
        return discount.getScore() > 33;
    }

    /** DISCOU_04: feeAmount > 25000. */
    boolean rule4FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISCOU_05: term < 32. */
    boolean rule5Term(Discount discount) {
        return discount.getTerm() < 32;
    }

    /** DISCOU_06: attempts > 10. */
    boolean rule6Attempts(Discount discount) {
        return discount.getAttempts() > 10;
    }

    /** DISCOU_07: limitAmount >= 250. */
    boolean rule7LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DISCOU_08: ratePercent >= 23.06. */
    boolean rule8RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("23.06")) >= 0;
    }

    /** DISCOU_09: priority > 33. */
    boolean rule9Priority(Discount discount) {
        return discount.getPriority() > 33;
    }

    /** DISCOU_10: amount > 1000. */
    boolean rule10Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DISCOU_11: score > 13. */
    boolean rule11Score(Discount discount) {
        return discount.getScore() > 13;
    }

    /** DISCOU_12: feeAmount > 2500. */
    boolean rule12FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DISCOU_13: term >= 3. */
    boolean rule13Term(Discount discount) {
        return discount.getTerm() >= 3;
    }

    /** DISCOU_14: attempts >= 6. */
    boolean rule14Attempts(Discount discount) {
        return discount.getAttempts() >= 6;
    }

    /** DISCOU_15: limitAmount >= 2500. */
    boolean rule15LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DISCOU_16: ratePercent > 27.78. */
    boolean rule16RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("27.78")) > 0;
    }

    /** DISCOU_17: priority > 25. */
    boolean rule17Priority(Discount discount) {
        return discount.getPriority() > 25;
    }

    /** DISCOU_18: amount > 2500. */
    boolean rule18Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DISCOU_19: score > 27. */
    boolean rule19Score(Discount discount) {
        return discount.getScore() > 27;
    }

    /** DISCOU_20: feeAmount < 2500. */
    boolean rule20FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISCOU_21: term > 9. */
    boolean rule21Term(Discount discount) {
        return discount.getTerm() > 9;
    }

    /** DISCOU_22: attempts > 27. */
    boolean rule22Attempts(Discount discount) {
        return discount.getAttempts() > 27;
    }

    /** DISCOU_23: limitAmount >= 5000. */
    boolean rule23LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DISCOU_24: ratePercent >= 22.59. */
    boolean rule24RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("22.59")) >= 0;
    }

    /** DISCOU_25: priority < 27. */
    boolean rule25Priority(Discount discount) {
        return discount.getPriority() < 27;
    }

    /** DISCOU_26: amount < 5000. */
    boolean rule26Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISCOU_27: score < 26. */
    boolean rule27Score(Discount discount) {
        return discount.getScore() < 26;
    }

    /** DISCOU_28: feeAmount > 5000. */
    boolean rule28FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISCOU_29: term < 3. */
    boolean rule29Term(Discount discount) {
        return discount.getTerm() < 3;
    }

    /** DISCOU_30: attempts > 3. */
    boolean rule30Attempts(Discount discount) {
        return discount.getAttempts() > 3;
    }

    /** DISCOU_31: limitAmount >= 500. */
    boolean rule31LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISCOU_32: ratePercent >= 28.32. */
    boolean rule32RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("28.32")) >= 0;
    }

    /** DISCOU_33: priority > 8. */
    boolean rule33Priority(Discount discount) {
        return discount.getPriority() > 8;
    }

    /** DISCOU_34: amount >= 500. */
    boolean rule34Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISCOU_35: score > 31. */
    boolean rule35Score(Discount discount) {
        return discount.getScore() > 31;
    }

    /** DISCOU_36: feeAmount < 5000. */
    boolean rule36FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISCOU_37: term > 23. */
    boolean rule37Term(Discount discount) {
        return discount.getTerm() > 23;
    }

    /** DISCOU_38: attempts >= 18. */
    boolean rule38Attempts(Discount discount) {
        return discount.getAttempts() >= 18;
    }

    /** DISCOU_39: limitAmount > 10000. */
    boolean rule39LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISCOU_40: ratePercent < 1.9. */
    boolean rule40RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("1.9")) < 0;
    }

    /** DISCOU_41: priority < 18. */
    boolean rule41Priority(Discount discount) {
        return discount.getPriority() < 18;
    }

    /** DISCOU_42: amount < 500. */
    boolean rule42Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DISCOU_43: score > 3. */
    boolean rule43Score(Discount discount) {
        return discount.getScore() > 3;
    }

    /** DISCOU_44: feeAmount >= 25000. */
    boolean rule44FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISCOU_45: term >= 18. */
    boolean rule45Term(Discount discount) {
        return discount.getTerm() >= 18;
    }

    /** DISCOU_46: attempts >= 34. */
    boolean rule46Attempts(Discount discount) {
        return discount.getAttempts() >= 34;
    }

    /** DISCOU_47: limitAmount > 25000. */
    boolean rule47LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISCOU_48: ratePercent < 21.66. */
    boolean rule48RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("21.66")) < 0;
    }

    /** DISCOU_49: priority < 4. */
    boolean rule49Priority(Discount discount) {
        return discount.getPriority() < 4;
    }

    /** DISCOU_50: amount >= 2500. */
    boolean rule50Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DISCOU_51: score < 28. */
    boolean rule51Score(Discount discount) {
        return discount.getScore() < 28;
    }

    /** DISCOU_52: feeAmount < 250. */
    boolean rule52FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DISCOU_53: term >= 23. */
    boolean rule53Term(Discount discount) {
        return discount.getTerm() >= 23;
    }

    /** DISCOU_54: attempts > 34. */
    boolean rule54Attempts(Discount discount) {
        return discount.getAttempts() > 34;
    }

    /** DISCOU_55: limitAmount > 500. */
    boolean rule55LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DISCOU_56: ratePercent < 1.66. */
    boolean rule56RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("1.66")) < 0;
    }

    /** DISCOU_57: priority > 38. */
    boolean rule57Priority(Discount discount) {
        return discount.getPriority() > 38;
    }

    /** DISCOU_58: amount < 10000. */
    boolean rule58Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISCOU_59: score >= 9. */
    boolean rule59Score(Discount discount) {
        return discount.getScore() >= 9;
    }

    /** DISCOU_60: feeAmount < 5000. */
    boolean rule60FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISCOU_61: term > 20. */
    boolean rule61Term(Discount discount) {
        return discount.getTerm() > 20;
    }

    /** DISCOU_62: attempts < 16. */
    boolean rule62Attempts(Discount discount) {
        return discount.getAttempts() < 16;
    }

    /** DISCOU_63: limitAmount < 5000. */
    boolean rule63LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISCOU_64: ratePercent >= 24.28. */
    boolean rule64RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("24.28")) >= 0;
    }

    /** DISCOU_65: priority >= 38. */
    boolean rule65Priority(Discount discount) {
        return discount.getPriority() >= 38;
    }

    /** DISCOU_66: amount < 10000. */
    boolean rule66Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISCOU_67: score >= 10. */
    boolean rule67Score(Discount discount) {
        return discount.getScore() >= 10;
    }

    /** DISCOU_68: feeAmount > 5000. */
    boolean rule68FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISCOU_69: term >= 31. */
    boolean rule69Term(Discount discount) {
        return discount.getTerm() >= 31;
    }

    /** DISCOU_70: attempts > 3. */
    boolean rule70Attempts(Discount discount) {
        return discount.getAttempts() > 3;
    }

    /** DISCOU_71: limitAmount > 500. */
    boolean rule71LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DISCOU_72: ratePercent >= 9.95. */
    boolean rule72RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("9.95")) >= 0;
    }

    /** DISCOU_73: priority < 6. */
    boolean rule73Priority(Discount discount) {
        return discount.getPriority() < 6;
    }

    /** DISCOU_74: amount > 10000. */
    boolean rule74Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISCOU_75: score < 11. */
    boolean rule75Score(Discount discount) {
        return discount.getScore() < 11;
    }

    /** DISCOU_76: feeAmount >= 5000. */
    boolean rule76FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DISCOU_77: term > 20. */
    boolean rule77Term(Discount discount) {
        return discount.getTerm() > 20;
    }

    /** DISCOU_78: attempts < 9. */
    boolean rule78Attempts(Discount discount) {
        return discount.getAttempts() < 9;
    }

    /** DISCOU_79: limitAmount < 250. */
    boolean rule79LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DISCOU_80: ratePercent > 17.16. */
    boolean rule80RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("17.16")) > 0;
    }

    /** DISCOU_81: priority < 13. */
    boolean rule81Priority(Discount discount) {
        return discount.getPriority() < 13;
    }

    /** DISCOU_82: amount < 5000. */
    boolean rule82Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISCOU_83: score > 18. */
    boolean rule83Score(Discount discount) {
        return discount.getScore() > 18;
    }

    /** DISCOU_84: feeAmount >= 10000. */
    boolean rule84FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DISCOU_85: term >= 23. */
    boolean rule85Term(Discount discount) {
        return discount.getTerm() >= 23;
    }

    /** DISCOU_86: attempts >= 14. */
    boolean rule86Attempts(Discount discount) {
        return discount.getAttempts() >= 14;
    }

    /** DISCOU_87: limitAmount > 2500. */
    boolean rule87LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DISCOU_88: ratePercent < 2.68. */
    boolean rule88RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("2.68")) < 0;
    }

    /** DISCOU_89: priority > 40. */
    boolean rule89Priority(Discount discount) {
        return discount.getPriority() > 40;
    }

    /** DISCOU_90: amount > 10000. */
    boolean rule90Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISCOU_91: score > 31. */
    boolean rule91Score(Discount discount) {
        return discount.getScore() > 31;
    }

    /** DISCOU_92: feeAmount >= 10000. */
    boolean rule92FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DISCOU_93: term > 19. */
    boolean rule93Term(Discount discount) {
        return discount.getTerm() > 19;
    }

    /** DISCOU_94: attempts >= 31. */
    boolean rule94Attempts(Discount discount) {
        return discount.getAttempts() >= 31;
    }

    /** DISCOU_95: limitAmount < 250. */
    boolean rule95LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DISCOU_96: ratePercent > 9.98. */
    boolean rule96RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("9.98")) > 0;
    }

    /** DISCOU_97: priority >= 37. */
    boolean rule97Priority(Discount discount) {
        return discount.getPriority() >= 37;
    }

    /** DISCOU_98: amount >= 5000. */
    boolean rule98Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }
}

package com.ovenstead.pricing.gateway4.service;

import com.ovenstead.pricing.gateway4.domain.Discount;
import com.ovenstead.pricing.gateway4.repository.DiscountRepository;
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
        if (rule2FeeAmount(discount)) {
            problems.add("DISCOU_02");
        }
        if (rule3Score(discount)) {
            problems.add("DISCOU_03");
        }
        if (rule4Priority(discount)) {
            problems.add("DISCOU_04");
        }
        if (rule5RatePercent(discount)) {
            problems.add("DISCOU_05");
        }
        if (rule6Amount(discount)) {
            problems.add("DISCOU_06");
        }
        if (rule7Attempts(discount)) {
            problems.add("DISCOU_07");
        }
        if (rule8LimitAmount(discount)) {
            problems.add("DISCOU_08");
        }
        if (rule9Term(discount)) {
            problems.add("DISCOU_09");
        }
        if (rule10FeeAmount(discount)) {
            problems.add("DISCOU_10");
        }
        if (rule11Score(discount)) {
            problems.add("DISCOU_11");
        }
        if (rule12Priority(discount)) {
            problems.add("DISCOU_12");
        }
        if (rule13RatePercent(discount)) {
            problems.add("DISCOU_13");
        }
        if (rule14Amount(discount)) {
            problems.add("DISCOU_14");
        }
        if (rule15Attempts(discount)) {
            problems.add("DISCOU_15");
        }
        if (rule16LimitAmount(discount)) {
            problems.add("DISCOU_16");
        }
        if (rule17Term(discount)) {
            problems.add("DISCOU_17");
        }
        if (rule18FeeAmount(discount)) {
            problems.add("DISCOU_18");
        }
        if (rule19Score(discount)) {
            problems.add("DISCOU_19");
        }
        if (rule20Priority(discount)) {
            problems.add("DISCOU_20");
        }
        if (rule21RatePercent(discount)) {
            problems.add("DISCOU_21");
        }
        if (rule22Amount(discount)) {
            problems.add("DISCOU_22");
        }
        if (rule23Attempts(discount)) {
            problems.add("DISCOU_23");
        }
        if (rule24LimitAmount(discount)) {
            problems.add("DISCOU_24");
        }
        if (rule25Term(discount)) {
            problems.add("DISCOU_25");
        }
        if (rule26FeeAmount(discount)) {
            problems.add("DISCOU_26");
        }
        if (rule27Score(discount)) {
            problems.add("DISCOU_27");
        }
        if (rule28Priority(discount)) {
            problems.add("DISCOU_28");
        }
        if (rule29RatePercent(discount)) {
            problems.add("DISCOU_29");
        }
        if (rule30Amount(discount)) {
            problems.add("DISCOU_30");
        }
        if (rule31Attempts(discount)) {
            problems.add("DISCOU_31");
        }
        if (rule32LimitAmount(discount)) {
            problems.add("DISCOU_32");
        }
        if (rule33Term(discount)) {
            problems.add("DISCOU_33");
        }
        if (rule34FeeAmount(discount)) {
            problems.add("DISCOU_34");
        }
        if (rule35Score(discount)) {
            problems.add("DISCOU_35");
        }
        if (rule36Priority(discount)) {
            problems.add("DISCOU_36");
        }
        if (rule37RatePercent(discount)) {
            problems.add("DISCOU_37");
        }
        if (rule38Amount(discount)) {
            problems.add("DISCOU_38");
        }
        if (rule39Attempts(discount)) {
            problems.add("DISCOU_39");
        }
        if (rule40LimitAmount(discount)) {
            problems.add("DISCOU_40");
        }
        if (rule41Term(discount)) {
            problems.add("DISCOU_41");
        }
        if (rule42FeeAmount(discount)) {
            problems.add("DISCOU_42");
        }
        if (rule43Score(discount)) {
            problems.add("DISCOU_43");
        }
        if (rule44Priority(discount)) {
            problems.add("DISCOU_44");
        }
        if (rule45RatePercent(discount)) {
            problems.add("DISCOU_45");
        }
        if (rule46Amount(discount)) {
            problems.add("DISCOU_46");
        }
        if (rule47Attempts(discount)) {
            problems.add("DISCOU_47");
        }
        if (rule48LimitAmount(discount)) {
            problems.add("DISCOU_48");
        }
        if (rule49Term(discount)) {
            problems.add("DISCOU_49");
        }
        if (rule50FeeAmount(discount)) {
            problems.add("DISCOU_50");
        }
        if (rule51Score(discount)) {
            problems.add("DISCOU_51");
        }
        if (rule52Priority(discount)) {
            problems.add("DISCOU_52");
        }
        if (rule53RatePercent(discount)) {
            problems.add("DISCOU_53");
        }
        if (rule54Amount(discount)) {
            problems.add("DISCOU_54");
        }
        if (rule55Attempts(discount)) {
            problems.add("DISCOU_55");
        }
        if (rule56LimitAmount(discount)) {
            problems.add("DISCOU_56");
        }
        if (rule57Term(discount)) {
            problems.add("DISCOU_57");
        }
        if (rule58FeeAmount(discount)) {
            problems.add("DISCOU_58");
        }
        if (rule59Score(discount)) {
            problems.add("DISCOU_59");
        }
        if (rule60Priority(discount)) {
            problems.add("DISCOU_60");
        }
        if (rule61RatePercent(discount)) {
            problems.add("DISCOU_61");
        }
        if (rule62Amount(discount)) {
            problems.add("DISCOU_62");
        }
        if (rule63Attempts(discount)) {
            problems.add("DISCOU_63");
        }
        if (rule64LimitAmount(discount)) {
            problems.add("DISCOU_64");
        }
        if (rule65Term(discount)) {
            problems.add("DISCOU_65");
        }
        if (rule66FeeAmount(discount)) {
            problems.add("DISCOU_66");
        }
        if (rule67Score(discount)) {
            problems.add("DISCOU_67");
        }
        if (rule68Priority(discount)) {
            problems.add("DISCOU_68");
        }
        if (rule69RatePercent(discount)) {
            problems.add("DISCOU_69");
        }
        if (rule70Amount(discount)) {
            problems.add("DISCOU_70");
        }
        if (rule71Attempts(discount)) {
            problems.add("DISCOU_71");
        }
        if (rule72LimitAmount(discount)) {
            problems.add("DISCOU_72");
        }
        if (rule73Term(discount)) {
            problems.add("DISCOU_73");
        }
        if (rule74FeeAmount(discount)) {
            problems.add("DISCOU_74");
        }
        if (rule75Score(discount)) {
            problems.add("DISCOU_75");
        }
        if (rule76Priority(discount)) {
            problems.add("DISCOU_76");
        }
        if (rule77RatePercent(discount)) {
            problems.add("DISCOU_77");
        }
        if (rule78Amount(discount)) {
            problems.add("DISCOU_78");
        }
        if (rule79Attempts(discount)) {
            problems.add("DISCOU_79");
        }
        if (rule80LimitAmount(discount)) {
            problems.add("DISCOU_80");
        }
        if (rule81Term(discount)) {
            problems.add("DISCOU_81");
        }
        if (rule82FeeAmount(discount)) {
            problems.add("DISCOU_82");
        }
        if (rule83Score(discount)) {
            problems.add("DISCOU_83");
        }
        if (rule84Priority(discount)) {
            problems.add("DISCOU_84");
        }
        if (rule85RatePercent(discount)) {
            problems.add("DISCOU_85");
        }
        if (rule86Amount(discount)) {
            problems.add("DISCOU_86");
        }
        if (rule87Attempts(discount)) {
            problems.add("DISCOU_87");
        }
        if (rule88LimitAmount(discount)) {
            problems.add("DISCOU_88");
        }
        if (rule89Term(discount)) {
            problems.add("DISCOU_89");
        }
        if (rule90FeeAmount(discount)) {
            problems.add("DISCOU_90");
        }
        if (rule91Score(discount)) {
            problems.add("DISCOU_91");
        }
        if (rule92Priority(discount)) {
            problems.add("DISCOU_92");
        }
        if (rule93RatePercent(discount)) {
            problems.add("DISCOU_93");
        }
        if (rule94Amount(discount)) {
            problems.add("DISCOU_94");
        }
        if (rule95Attempts(discount)) {
            problems.add("DISCOU_95");
        }
        if (rule96LimitAmount(discount)) {
            problems.add("DISCOU_96");
        }
        if (rule97Term(discount)) {
            problems.add("DISCOU_97");
        }
        return problems;
    }

    /** DISCOU_01: term < 9. */
    boolean rule1Term(Discount discount) {
        return discount.getTerm() < 9;
    }

    /** DISCOU_02: feeAmount >= 5000. */
    boolean rule2FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DISCOU_03: score >= 32. */
    boolean rule3Score(Discount discount) {
        return discount.getScore() >= 32;
    }

    /** DISCOU_04: priority < 3. */
    boolean rule4Priority(Discount discount) {
        return discount.getPriority() < 3;
    }

    /** DISCOU_05: ratePercent > 7.05. */
    boolean rule5RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("7.05")) > 0;
    }

    /** DISCOU_06: amount < 5000. */
    boolean rule6Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISCOU_07: attempts >= 15. */
    boolean rule7Attempts(Discount discount) {
        return discount.getAttempts() >= 15;
    }

    /** DISCOU_08: limitAmount < 2500. */
    boolean rule8LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISCOU_09: term >= 4. */
    boolean rule9Term(Discount discount) {
        return discount.getTerm() >= 4;
    }

    /** DISCOU_10: feeAmount >= 5000. */
    boolean rule10FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DISCOU_11: score >= 12. */
    boolean rule11Score(Discount discount) {
        return discount.getScore() >= 12;
    }

    /** DISCOU_12: priority > 30. */
    boolean rule12Priority(Discount discount) {
        return discount.getPriority() > 30;
    }

    /** DISCOU_13: ratePercent > 8.64. */
    boolean rule13RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("8.64")) > 0;
    }

    /** DISCOU_14: amount > 2500. */
    boolean rule14Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DISCOU_15: attempts < 20. */
    boolean rule15Attempts(Discount discount) {
        return discount.getAttempts() < 20;
    }

    /** DISCOU_16: limitAmount < 2500. */
    boolean rule16LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISCOU_17: term > 28. */
    boolean rule17Term(Discount discount) {
        return discount.getTerm() > 28;
    }

    /** DISCOU_18: feeAmount >= 250. */
    boolean rule18FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DISCOU_19: score < 6. */
    boolean rule19Score(Discount discount) {
        return discount.getScore() < 6;
    }

    /** DISCOU_20: priority > 34. */
    boolean rule20Priority(Discount discount) {
        return discount.getPriority() > 34;
    }

    /** DISCOU_21: ratePercent >= 12.28. */
    boolean rule21RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("12.28")) >= 0;
    }

    /** DISCOU_22: amount > 5000. */
    boolean rule22Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISCOU_23: attempts > 4. */
    boolean rule23Attempts(Discount discount) {
        return discount.getAttempts() > 4;
    }

    /** DISCOU_24: limitAmount < 1000. */
    boolean rule24LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DISCOU_25: term < 39. */
    boolean rule25Term(Discount discount) {
        return discount.getTerm() < 39;
    }

    /** DISCOU_26: feeAmount < 500. */
    boolean rule26FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DISCOU_27: score > 15. */
    boolean rule27Score(Discount discount) {
        return discount.getScore() > 15;
    }

    /** DISCOU_28: priority > 13. */
    boolean rule28Priority(Discount discount) {
        return discount.getPriority() > 13;
    }

    /** DISCOU_29: ratePercent >= 20.07. */
    boolean rule29RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("20.07")) >= 0;
    }

    /** DISCOU_30: amount < 2500. */
    boolean rule30Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISCOU_31: attempts >= 15. */
    boolean rule31Attempts(Discount discount) {
        return discount.getAttempts() >= 15;
    }

    /** DISCOU_32: limitAmount > 10000. */
    boolean rule32LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISCOU_33: term >= 40. */
    boolean rule33Term(Discount discount) {
        return discount.getTerm() >= 40;
    }

    /** DISCOU_34: feeAmount > 10000. */
    boolean rule34FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISCOU_35: score < 20. */
    boolean rule35Score(Discount discount) {
        return discount.getScore() < 20;
    }

    /** DISCOU_36: priority > 37. */
    boolean rule36Priority(Discount discount) {
        return discount.getPriority() > 37;
    }

    /** DISCOU_37: ratePercent < 15.8. */
    boolean rule37RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("15.8")) < 0;
    }

    /** DISCOU_38: amount >= 250. */
    boolean rule38Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DISCOU_39: attempts > 17. */
    boolean rule39Attempts(Discount discount) {
        return discount.getAttempts() > 17;
    }

    /** DISCOU_40: limitAmount > 5000. */
    boolean rule40LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISCOU_41: term >= 21. */
    boolean rule41Term(Discount discount) {
        return discount.getTerm() >= 21;
    }

    /** DISCOU_42: feeAmount >= 10000. */
    boolean rule42FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DISCOU_43: score >= 8. */
    boolean rule43Score(Discount discount) {
        return discount.getScore() >= 8;
    }

    /** DISCOU_44: priority >= 21. */
    boolean rule44Priority(Discount discount) {
        return discount.getPriority() >= 21;
    }

    /** DISCOU_45: ratePercent >= 17.41. */
    boolean rule45RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("17.41")) >= 0;
    }

    /** DISCOU_46: amount < 1000. */
    boolean rule46Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DISCOU_47: attempts >= 2. */
    boolean rule47Attempts(Discount discount) {
        return discount.getAttempts() >= 2;
    }

    /** DISCOU_48: limitAmount < 2500. */
    boolean rule48LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISCOU_49: term >= 29. */
    boolean rule49Term(Discount discount) {
        return discount.getTerm() >= 29;
    }

    /** DISCOU_50: feeAmount < 2500. */
    boolean rule50FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISCOU_51: score >= 2. */
    boolean rule51Score(Discount discount) {
        return discount.getScore() >= 2;
    }

    /** DISCOU_52: priority > 7. */
    boolean rule52Priority(Discount discount) {
        return discount.getPriority() > 7;
    }

    /** DISCOU_53: ratePercent > 25.5. */
    boolean rule53RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("25.5")) > 0;
    }

    /** DISCOU_54: amount < 500. */
    boolean rule54Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DISCOU_55: attempts < 32. */
    boolean rule55Attempts(Discount discount) {
        return discount.getAttempts() < 32;
    }

    /** DISCOU_56: limitAmount >= 2500. */
    boolean rule56LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DISCOU_57: term >= 32. */
    boolean rule57Term(Discount discount) {
        return discount.getTerm() >= 32;
    }

    /** DISCOU_58: feeAmount < 10000. */
    boolean rule58FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISCOU_59: score > 28. */
    boolean rule59Score(Discount discount) {
        return discount.getScore() > 28;
    }

    /** DISCOU_60: priority > 16. */
    boolean rule60Priority(Discount discount) {
        return discount.getPriority() > 16;
    }

    /** DISCOU_61: ratePercent < 14.66. */
    boolean rule61RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("14.66")) < 0;
    }

    /** DISCOU_62: amount > 500. */
    boolean rule62Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DISCOU_63: attempts < 21. */
    boolean rule63Attempts(Discount discount) {
        return discount.getAttempts() < 21;
    }

    /** DISCOU_64: limitAmount >= 1000. */
    boolean rule64LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISCOU_65: term > 20. */
    boolean rule65Term(Discount discount) {
        return discount.getTerm() > 20;
    }

    /** DISCOU_66: feeAmount < 500. */
    boolean rule66FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DISCOU_67: score >= 15. */
    boolean rule67Score(Discount discount) {
        return discount.getScore() >= 15;
    }

    /** DISCOU_68: priority >= 36. */
    boolean rule68Priority(Discount discount) {
        return discount.getPriority() >= 36;
    }

    /** DISCOU_69: ratePercent > 20.53. */
    boolean rule69RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("20.53")) > 0;
    }

    /** DISCOU_70: amount < 250. */
    boolean rule70Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DISCOU_71: attempts > 32. */
    boolean rule71Attempts(Discount discount) {
        return discount.getAttempts() > 32;
    }

    /** DISCOU_72: limitAmount < 250. */
    boolean rule72LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DISCOU_73: term < 26. */
    boolean rule73Term(Discount discount) {
        return discount.getTerm() < 26;
    }

    /** DISCOU_74: feeAmount > 10000. */
    boolean rule74FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISCOU_75: score > 11. */
    boolean rule75Score(Discount discount) {
        return discount.getScore() > 11;
    }

    /** DISCOU_76: priority >= 11. */
    boolean rule76Priority(Discount discount) {
        return discount.getPriority() >= 11;
    }

    /** DISCOU_77: ratePercent > 18.67. */
    boolean rule77RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("18.67")) > 0;
    }

    /** DISCOU_78: amount < 500. */
    boolean rule78Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DISCOU_79: attempts < 15. */
    boolean rule79Attempts(Discount discount) {
        return discount.getAttempts() < 15;
    }

    /** DISCOU_80: limitAmount >= 1000. */
    boolean rule80LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISCOU_81: term >= 34. */
    boolean rule81Term(Discount discount) {
        return discount.getTerm() >= 34;
    }

    /** DISCOU_82: feeAmount > 25000. */
    boolean rule82FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISCOU_83: score >= 14. */
    boolean rule83Score(Discount discount) {
        return discount.getScore() >= 14;
    }

    /** DISCOU_84: priority < 4. */
    boolean rule84Priority(Discount discount) {
        return discount.getPriority() < 4;
    }

    /** DISCOU_85: ratePercent >= 27.94. */
    boolean rule85RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("27.94")) >= 0;
    }

    /** DISCOU_86: amount < 10000. */
    boolean rule86Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISCOU_87: attempts >= 8. */
    boolean rule87Attempts(Discount discount) {
        return discount.getAttempts() >= 8;
    }

    /** DISCOU_88: limitAmount >= 250. */
    boolean rule88LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DISCOU_89: term < 28. */
    boolean rule89Term(Discount discount) {
        return discount.getTerm() < 28;
    }

    /** DISCOU_90: feeAmount >= 1000. */
    boolean rule90FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISCOU_91: score > 6. */
    boolean rule91Score(Discount discount) {
        return discount.getScore() > 6;
    }

    /** DISCOU_92: priority >= 7. */
    boolean rule92Priority(Discount discount) {
        return discount.getPriority() >= 7;
    }

    /** DISCOU_93: ratePercent < 17.21. */
    boolean rule93RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("17.21")) < 0;
    }

    /** DISCOU_94: amount > 10000. */
    boolean rule94Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISCOU_95: attempts >= 9. */
    boolean rule95Attempts(Discount discount) {
        return discount.getAttempts() >= 9;
    }

    /** DISCOU_96: limitAmount > 25000. */
    boolean rule96LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISCOU_97: term < 4. */
    boolean rule97Term(Discount discount) {
        return discount.getTerm() < 4;
    }
}

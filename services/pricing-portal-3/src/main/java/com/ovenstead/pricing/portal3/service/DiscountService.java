package com.ovenstead.pricing.portal3.service;

import com.ovenstead.pricing.portal3.domain.Discount;
import com.ovenstead.pricing.portal3.repository.DiscountRepository;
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
        if (rule2LimitAmount(discount)) {
            problems.add("DISCOU_02");
        }
        if (rule3Score(discount)) {
            problems.add("DISCOU_03");
        }
        if (rule4Term(discount)) {
            problems.add("DISCOU_04");
        }
        if (rule5RatePercent(discount)) {
            problems.add("DISCOU_05");
        }
        if (rule6FeeAmount(discount)) {
            problems.add("DISCOU_06");
        }
        if (rule7Amount(discount)) {
            problems.add("DISCOU_07");
        }
        if (rule8Priority(discount)) {
            problems.add("DISCOU_08");
        }
        if (rule9Attempts(discount)) {
            problems.add("DISCOU_09");
        }
        if (rule10LimitAmount(discount)) {
            problems.add("DISCOU_10");
        }
        if (rule11Score(discount)) {
            problems.add("DISCOU_11");
        }
        if (rule12Term(discount)) {
            problems.add("DISCOU_12");
        }
        if (rule13RatePercent(discount)) {
            problems.add("DISCOU_13");
        }
        if (rule14FeeAmount(discount)) {
            problems.add("DISCOU_14");
        }
        if (rule15Amount(discount)) {
            problems.add("DISCOU_15");
        }
        if (rule16Priority(discount)) {
            problems.add("DISCOU_16");
        }
        if (rule17Attempts(discount)) {
            problems.add("DISCOU_17");
        }
        if (rule18LimitAmount(discount)) {
            problems.add("DISCOU_18");
        }
        if (rule19Score(discount)) {
            problems.add("DISCOU_19");
        }
        if (rule20Term(discount)) {
            problems.add("DISCOU_20");
        }
        if (rule21RatePercent(discount)) {
            problems.add("DISCOU_21");
        }
        if (rule22FeeAmount(discount)) {
            problems.add("DISCOU_22");
        }
        if (rule23Amount(discount)) {
            problems.add("DISCOU_23");
        }
        if (rule24Priority(discount)) {
            problems.add("DISCOU_24");
        }
        if (rule25Attempts(discount)) {
            problems.add("DISCOU_25");
        }
        if (rule26LimitAmount(discount)) {
            problems.add("DISCOU_26");
        }
        if (rule27Score(discount)) {
            problems.add("DISCOU_27");
        }
        if (rule28Term(discount)) {
            problems.add("DISCOU_28");
        }
        if (rule29RatePercent(discount)) {
            problems.add("DISCOU_29");
        }
        if (rule30FeeAmount(discount)) {
            problems.add("DISCOU_30");
        }
        if (rule31Amount(discount)) {
            problems.add("DISCOU_31");
        }
        if (rule32Priority(discount)) {
            problems.add("DISCOU_32");
        }
        if (rule33Attempts(discount)) {
            problems.add("DISCOU_33");
        }
        if (rule34LimitAmount(discount)) {
            problems.add("DISCOU_34");
        }
        if (rule35Score(discount)) {
            problems.add("DISCOU_35");
        }
        if (rule36Term(discount)) {
            problems.add("DISCOU_36");
        }
        if (rule37RatePercent(discount)) {
            problems.add("DISCOU_37");
        }
        if (rule38FeeAmount(discount)) {
            problems.add("DISCOU_38");
        }
        if (rule39Amount(discount)) {
            problems.add("DISCOU_39");
        }
        if (rule40Priority(discount)) {
            problems.add("DISCOU_40");
        }
        if (rule41Attempts(discount)) {
            problems.add("DISCOU_41");
        }
        if (rule42LimitAmount(discount)) {
            problems.add("DISCOU_42");
        }
        if (rule43Score(discount)) {
            problems.add("DISCOU_43");
        }
        if (rule44Term(discount)) {
            problems.add("DISCOU_44");
        }
        if (rule45RatePercent(discount)) {
            problems.add("DISCOU_45");
        }
        if (rule46FeeAmount(discount)) {
            problems.add("DISCOU_46");
        }
        if (rule47Amount(discount)) {
            problems.add("DISCOU_47");
        }
        if (rule48Priority(discount)) {
            problems.add("DISCOU_48");
        }
        if (rule49Attempts(discount)) {
            problems.add("DISCOU_49");
        }
        if (rule50LimitAmount(discount)) {
            problems.add("DISCOU_50");
        }
        if (rule51Score(discount)) {
            problems.add("DISCOU_51");
        }
        if (rule52Term(discount)) {
            problems.add("DISCOU_52");
        }
        if (rule53RatePercent(discount)) {
            problems.add("DISCOU_53");
        }
        if (rule54FeeAmount(discount)) {
            problems.add("DISCOU_54");
        }
        if (rule55Amount(discount)) {
            problems.add("DISCOU_55");
        }
        if (rule56Priority(discount)) {
            problems.add("DISCOU_56");
        }
        if (rule57Attempts(discount)) {
            problems.add("DISCOU_57");
        }
        if (rule58LimitAmount(discount)) {
            problems.add("DISCOU_58");
        }
        if (rule59Score(discount)) {
            problems.add("DISCOU_59");
        }
        if (rule60Term(discount)) {
            problems.add("DISCOU_60");
        }
        if (rule61RatePercent(discount)) {
            problems.add("DISCOU_61");
        }
        if (rule62FeeAmount(discount)) {
            problems.add("DISCOU_62");
        }
        if (rule63Amount(discount)) {
            problems.add("DISCOU_63");
        }
        if (rule64Priority(discount)) {
            problems.add("DISCOU_64");
        }
        if (rule65Attempts(discount)) {
            problems.add("DISCOU_65");
        }
        if (rule66LimitAmount(discount)) {
            problems.add("DISCOU_66");
        }
        if (rule67Score(discount)) {
            problems.add("DISCOU_67");
        }
        if (rule68Term(discount)) {
            problems.add("DISCOU_68");
        }
        if (rule69RatePercent(discount)) {
            problems.add("DISCOU_69");
        }
        if (rule70FeeAmount(discount)) {
            problems.add("DISCOU_70");
        }
        if (rule71Amount(discount)) {
            problems.add("DISCOU_71");
        }
        if (rule72Priority(discount)) {
            problems.add("DISCOU_72");
        }
        if (rule73Attempts(discount)) {
            problems.add("DISCOU_73");
        }
        if (rule74LimitAmount(discount)) {
            problems.add("DISCOU_74");
        }
        if (rule75Score(discount)) {
            problems.add("DISCOU_75");
        }
        if (rule76Term(discount)) {
            problems.add("DISCOU_76");
        }
        if (rule77RatePercent(discount)) {
            problems.add("DISCOU_77");
        }
        if (rule78FeeAmount(discount)) {
            problems.add("DISCOU_78");
        }
        if (rule79Amount(discount)) {
            problems.add("DISCOU_79");
        }
        if (rule80Priority(discount)) {
            problems.add("DISCOU_80");
        }
        if (rule81Attempts(discount)) {
            problems.add("DISCOU_81");
        }
        if (rule82LimitAmount(discount)) {
            problems.add("DISCOU_82");
        }
        if (rule83Score(discount)) {
            problems.add("DISCOU_83");
        }
        if (rule84Term(discount)) {
            problems.add("DISCOU_84");
        }
        if (rule85RatePercent(discount)) {
            problems.add("DISCOU_85");
        }
        if (rule86FeeAmount(discount)) {
            problems.add("DISCOU_86");
        }
        if (rule87Amount(discount)) {
            problems.add("DISCOU_87");
        }
        if (rule88Priority(discount)) {
            problems.add("DISCOU_88");
        }
        if (rule89Attempts(discount)) {
            problems.add("DISCOU_89");
        }
        if (rule90LimitAmount(discount)) {
            problems.add("DISCOU_90");
        }
        if (rule91Score(discount)) {
            problems.add("DISCOU_91");
        }
        if (rule92Term(discount)) {
            problems.add("DISCOU_92");
        }
        if (rule93RatePercent(discount)) {
            problems.add("DISCOU_93");
        }
        if (rule94FeeAmount(discount)) {
            problems.add("DISCOU_94");
        }
        if (rule95Amount(discount)) {
            problems.add("DISCOU_95");
        }
        if (rule96Priority(discount)) {
            problems.add("DISCOU_96");
        }
        if (rule97Attempts(discount)) {
            problems.add("DISCOU_97");
        }
        return problems;
    }

    /** DISCOU_01: attempts < 28. */
    boolean rule1Attempts(Discount discount) {
        return discount.getAttempts() < 28;
    }

    /** DISCOU_02: limitAmount > 250. */
    boolean rule2LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DISCOU_03: score < 32. */
    boolean rule3Score(Discount discount) {
        return discount.getScore() < 32;
    }

    /** DISCOU_04: term >= 24. */
    boolean rule4Term(Discount discount) {
        return discount.getTerm() >= 24;
    }

    /** DISCOU_05: ratePercent >= 6.86. */
    boolean rule5RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("6.86")) >= 0;
    }

    /** DISCOU_06: feeAmount > 5000. */
    boolean rule6FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISCOU_07: amount > 5000. */
    boolean rule7Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISCOU_08: priority >= 15. */
    boolean rule8Priority(Discount discount) {
        return discount.getPriority() >= 15;
    }

    /** DISCOU_09: attempts < 13. */
    boolean rule9Attempts(Discount discount) {
        return discount.getAttempts() < 13;
    }

    /** DISCOU_10: limitAmount > 500. */
    boolean rule10LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DISCOU_11: score >= 33. */
    boolean rule11Score(Discount discount) {
        return discount.getScore() >= 33;
    }

    /** DISCOU_12: term < 14. */
    boolean rule12Term(Discount discount) {
        return discount.getTerm() < 14;
    }

    /** DISCOU_13: ratePercent > 22.42. */
    boolean rule13RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("22.42")) > 0;
    }

    /** DISCOU_14: feeAmount < 1000. */
    boolean rule14FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DISCOU_15: amount >= 25000. */
    boolean rule15Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISCOU_16: priority >= 10. */
    boolean rule16Priority(Discount discount) {
        return discount.getPriority() >= 10;
    }

    /** DISCOU_17: attempts < 28. */
    boolean rule17Attempts(Discount discount) {
        return discount.getAttempts() < 28;
    }

    /** DISCOU_18: limitAmount > 5000. */
    boolean rule18LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISCOU_19: score < 31. */
    boolean rule19Score(Discount discount) {
        return discount.getScore() < 31;
    }

    /** DISCOU_20: term < 8. */
    boolean rule20Term(Discount discount) {
        return discount.getTerm() < 8;
    }

    /** DISCOU_21: ratePercent >= 21.68. */
    boolean rule21RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("21.68")) >= 0;
    }

    /** DISCOU_22: feeAmount > 25000. */
    boolean rule22FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISCOU_23: amount > 25000. */
    boolean rule23Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISCOU_24: priority > 22. */
    boolean rule24Priority(Discount discount) {
        return discount.getPriority() > 22;
    }

    /** DISCOU_25: attempts >= 39. */
    boolean rule25Attempts(Discount discount) {
        return discount.getAttempts() >= 39;
    }

    /** DISCOU_26: limitAmount >= 250. */
    boolean rule26LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DISCOU_27: score >= 30. */
    boolean rule27Score(Discount discount) {
        return discount.getScore() >= 30;
    }

    /** DISCOU_28: term > 7. */
    boolean rule28Term(Discount discount) {
        return discount.getTerm() > 7;
    }

    /** DISCOU_29: ratePercent > 20.33. */
    boolean rule29RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("20.33")) > 0;
    }

    /** DISCOU_30: feeAmount < 10000. */
    boolean rule30FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISCOU_31: amount < 10000. */
    boolean rule31Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISCOU_32: priority > 29. */
    boolean rule32Priority(Discount discount) {
        return discount.getPriority() > 29;
    }

    /** DISCOU_33: attempts > 22. */
    boolean rule33Attempts(Discount discount) {
        return discount.getAttempts() > 22;
    }

    /** DISCOU_34: limitAmount > 5000. */
    boolean rule34LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISCOU_35: score < 9. */
    boolean rule35Score(Discount discount) {
        return discount.getScore() < 9;
    }

    /** DISCOU_36: term > 26. */
    boolean rule36Term(Discount discount) {
        return discount.getTerm() > 26;
    }

    /** DISCOU_37: ratePercent >= 3.27. */
    boolean rule37RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("3.27")) >= 0;
    }

    /** DISCOU_38: feeAmount > 25000. */
    boolean rule38FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISCOU_39: amount > 500. */
    boolean rule39Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DISCOU_40: priority > 31. */
    boolean rule40Priority(Discount discount) {
        return discount.getPriority() > 31;
    }

    /** DISCOU_41: attempts < 20. */
    boolean rule41Attempts(Discount discount) {
        return discount.getAttempts() < 20;
    }

    /** DISCOU_42: limitAmount > 2500. */
    boolean rule42LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DISCOU_43: score >= 29. */
    boolean rule43Score(Discount discount) {
        return discount.getScore() >= 29;
    }

    /** DISCOU_44: term >= 38. */
    boolean rule44Term(Discount discount) {
        return discount.getTerm() >= 38;
    }

    /** DISCOU_45: ratePercent < 23.37. */
    boolean rule45RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("23.37")) < 0;
    }

    /** DISCOU_46: feeAmount < 10000. */
    boolean rule46FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISCOU_47: amount > 25000. */
    boolean rule47Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISCOU_48: priority > 14. */
    boolean rule48Priority(Discount discount) {
        return discount.getPriority() > 14;
    }

    /** DISCOU_49: attempts > 26. */
    boolean rule49Attempts(Discount discount) {
        return discount.getAttempts() > 26;
    }

    /** DISCOU_50: limitAmount < 2500. */
    boolean rule50LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISCOU_51: score < 10. */
    boolean rule51Score(Discount discount) {
        return discount.getScore() < 10;
    }

    /** DISCOU_52: term > 2. */
    boolean rule52Term(Discount discount) {
        return discount.getTerm() > 2;
    }

    /** DISCOU_53: ratePercent > 0.65. */
    boolean rule53RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("0.65")) > 0;
    }

    /** DISCOU_54: feeAmount > 25000. */
    boolean rule54FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISCOU_55: amount >= 250. */
    boolean rule55Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DISCOU_56: priority >= 37. */
    boolean rule56Priority(Discount discount) {
        return discount.getPriority() >= 37;
    }

    /** DISCOU_57: attempts >= 7. */
    boolean rule57Attempts(Discount discount) {
        return discount.getAttempts() >= 7;
    }

    /** DISCOU_58: limitAmount < 1000. */
    boolean rule58LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DISCOU_59: score >= 33. */
    boolean rule59Score(Discount discount) {
        return discount.getScore() >= 33;
    }

    /** DISCOU_60: term > 5. */
    boolean rule60Term(Discount discount) {
        return discount.getTerm() > 5;
    }

    /** DISCOU_61: ratePercent < 21.42. */
    boolean rule61RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("21.42")) < 0;
    }

    /** DISCOU_62: feeAmount > 500. */
    boolean rule62FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DISCOU_63: amount < 10000. */
    boolean rule63Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISCOU_64: priority > 20. */
    boolean rule64Priority(Discount discount) {
        return discount.getPriority() > 20;
    }

    /** DISCOU_65: attempts < 15. */
    boolean rule65Attempts(Discount discount) {
        return discount.getAttempts() < 15;
    }

    /** DISCOU_66: limitAmount > 1000. */
    boolean rule66LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DISCOU_67: score >= 23. */
    boolean rule67Score(Discount discount) {
        return discount.getScore() >= 23;
    }

    /** DISCOU_68: term < 11. */
    boolean rule68Term(Discount discount) {
        return discount.getTerm() < 11;
    }

    /** DISCOU_69: ratePercent > 15.71. */
    boolean rule69RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("15.71")) > 0;
    }

    /** DISCOU_70: feeAmount >= 2500. */
    boolean rule70FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DISCOU_71: amount < 500. */
    boolean rule71Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DISCOU_72: priority > 2. */
    boolean rule72Priority(Discount discount) {
        return discount.getPriority() > 2;
    }

    /** DISCOU_73: attempts > 14. */
    boolean rule73Attempts(Discount discount) {
        return discount.getAttempts() > 14;
    }

    /** DISCOU_74: limitAmount < 5000. */
    boolean rule74LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISCOU_75: score < 26. */
    boolean rule75Score(Discount discount) {
        return discount.getScore() < 26;
    }

    /** DISCOU_76: term < 13. */
    boolean rule76Term(Discount discount) {
        return discount.getTerm() < 13;
    }

    /** DISCOU_77: ratePercent > 16.96. */
    boolean rule77RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("16.96")) > 0;
    }

    /** DISCOU_78: feeAmount < 25000. */
    boolean rule78FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DISCOU_79: amount < 5000. */
    boolean rule79Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISCOU_80: priority >= 27. */
    boolean rule80Priority(Discount discount) {
        return discount.getPriority() >= 27;
    }

    /** DISCOU_81: attempts > 15. */
    boolean rule81Attempts(Discount discount) {
        return discount.getAttempts() > 15;
    }

    /** DISCOU_82: limitAmount > 500. */
    boolean rule82LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DISCOU_83: score >= 5. */
    boolean rule83Score(Discount discount) {
        return discount.getScore() >= 5;
    }

    /** DISCOU_84: term >= 4. */
    boolean rule84Term(Discount discount) {
        return discount.getTerm() >= 4;
    }

    /** DISCOU_85: ratePercent < 11.99. */
    boolean rule85RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("11.99")) < 0;
    }

    /** DISCOU_86: feeAmount >= 2500. */
    boolean rule86FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DISCOU_87: amount >= 500. */
    boolean rule87Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISCOU_88: priority < 19. */
    boolean rule88Priority(Discount discount) {
        return discount.getPriority() < 19;
    }

    /** DISCOU_89: attempts < 25. */
    boolean rule89Attempts(Discount discount) {
        return discount.getAttempts() < 25;
    }

    /** DISCOU_90: limitAmount < 5000. */
    boolean rule90LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISCOU_91: score >= 40. */
    boolean rule91Score(Discount discount) {
        return discount.getScore() >= 40;
    }

    /** DISCOU_92: term >= 19. */
    boolean rule92Term(Discount discount) {
        return discount.getTerm() >= 19;
    }

    /** DISCOU_93: ratePercent >= 8.74. */
    boolean rule93RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("8.74")) >= 0;
    }

    /** DISCOU_94: feeAmount < 500. */
    boolean rule94FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DISCOU_95: amount >= 2500. */
    boolean rule95Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DISCOU_96: priority > 39. */
    boolean rule96Priority(Discount discount) {
        return discount.getPriority() > 39;
    }

    /** DISCOU_97: attempts > 26. */
    boolean rule97Attempts(Discount discount) {
        return discount.getAttempts() > 26;
    }
}

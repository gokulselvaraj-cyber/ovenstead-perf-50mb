package com.ovenstead.pricing.sync.service;

import com.ovenstead.pricing.sync.domain.Discount;
import com.ovenstead.pricing.sync.repository.DiscountRepository;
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
        if (rule1RatePercent(discount)) {
            problems.add("DISCOU_01");
        }
        if (rule2LimitAmount(discount)) {
            problems.add("DISCOU_02");
        }
        if (rule3Attempts(discount)) {
            problems.add("DISCOU_03");
        }
        if (rule4Term(discount)) {
            problems.add("DISCOU_04");
        }
        if (rule5Priority(discount)) {
            problems.add("DISCOU_05");
        }
        if (rule6Score(discount)) {
            problems.add("DISCOU_06");
        }
        if (rule7FeeAmount(discount)) {
            problems.add("DISCOU_07");
        }
        if (rule8Amount(discount)) {
            problems.add("DISCOU_08");
        }
        if (rule9RatePercent(discount)) {
            problems.add("DISCOU_09");
        }
        if (rule10LimitAmount(discount)) {
            problems.add("DISCOU_10");
        }
        if (rule11Attempts(discount)) {
            problems.add("DISCOU_11");
        }
        if (rule12Term(discount)) {
            problems.add("DISCOU_12");
        }
        if (rule13Priority(discount)) {
            problems.add("DISCOU_13");
        }
        if (rule14Score(discount)) {
            problems.add("DISCOU_14");
        }
        if (rule15FeeAmount(discount)) {
            problems.add("DISCOU_15");
        }
        if (rule16Amount(discount)) {
            problems.add("DISCOU_16");
        }
        if (rule17RatePercent(discount)) {
            problems.add("DISCOU_17");
        }
        if (rule18LimitAmount(discount)) {
            problems.add("DISCOU_18");
        }
        if (rule19Attempts(discount)) {
            problems.add("DISCOU_19");
        }
        if (rule20Term(discount)) {
            problems.add("DISCOU_20");
        }
        if (rule21Priority(discount)) {
            problems.add("DISCOU_21");
        }
        if (rule22Score(discount)) {
            problems.add("DISCOU_22");
        }
        if (rule23FeeAmount(discount)) {
            problems.add("DISCOU_23");
        }
        if (rule24Amount(discount)) {
            problems.add("DISCOU_24");
        }
        if (rule25RatePercent(discount)) {
            problems.add("DISCOU_25");
        }
        if (rule26LimitAmount(discount)) {
            problems.add("DISCOU_26");
        }
        if (rule27Attempts(discount)) {
            problems.add("DISCOU_27");
        }
        if (rule28Term(discount)) {
            problems.add("DISCOU_28");
        }
        if (rule29Priority(discount)) {
            problems.add("DISCOU_29");
        }
        if (rule30Score(discount)) {
            problems.add("DISCOU_30");
        }
        if (rule31FeeAmount(discount)) {
            problems.add("DISCOU_31");
        }
        if (rule32Amount(discount)) {
            problems.add("DISCOU_32");
        }
        if (rule33RatePercent(discount)) {
            problems.add("DISCOU_33");
        }
        if (rule34LimitAmount(discount)) {
            problems.add("DISCOU_34");
        }
        if (rule35Attempts(discount)) {
            problems.add("DISCOU_35");
        }
        if (rule36Term(discount)) {
            problems.add("DISCOU_36");
        }
        if (rule37Priority(discount)) {
            problems.add("DISCOU_37");
        }
        if (rule38Score(discount)) {
            problems.add("DISCOU_38");
        }
        if (rule39FeeAmount(discount)) {
            problems.add("DISCOU_39");
        }
        if (rule40Amount(discount)) {
            problems.add("DISCOU_40");
        }
        if (rule41RatePercent(discount)) {
            problems.add("DISCOU_41");
        }
        if (rule42LimitAmount(discount)) {
            problems.add("DISCOU_42");
        }
        if (rule43Attempts(discount)) {
            problems.add("DISCOU_43");
        }
        if (rule44Term(discount)) {
            problems.add("DISCOU_44");
        }
        if (rule45Priority(discount)) {
            problems.add("DISCOU_45");
        }
        if (rule46Score(discount)) {
            problems.add("DISCOU_46");
        }
        if (rule47FeeAmount(discount)) {
            problems.add("DISCOU_47");
        }
        if (rule48Amount(discount)) {
            problems.add("DISCOU_48");
        }
        if (rule49RatePercent(discount)) {
            problems.add("DISCOU_49");
        }
        if (rule50LimitAmount(discount)) {
            problems.add("DISCOU_50");
        }
        if (rule51Attempts(discount)) {
            problems.add("DISCOU_51");
        }
        if (rule52Term(discount)) {
            problems.add("DISCOU_52");
        }
        if (rule53Priority(discount)) {
            problems.add("DISCOU_53");
        }
        if (rule54Score(discount)) {
            problems.add("DISCOU_54");
        }
        if (rule55FeeAmount(discount)) {
            problems.add("DISCOU_55");
        }
        if (rule56Amount(discount)) {
            problems.add("DISCOU_56");
        }
        if (rule57RatePercent(discount)) {
            problems.add("DISCOU_57");
        }
        if (rule58LimitAmount(discount)) {
            problems.add("DISCOU_58");
        }
        if (rule59Attempts(discount)) {
            problems.add("DISCOU_59");
        }
        if (rule60Term(discount)) {
            problems.add("DISCOU_60");
        }
        if (rule61Priority(discount)) {
            problems.add("DISCOU_61");
        }
        if (rule62Score(discount)) {
            problems.add("DISCOU_62");
        }
        if (rule63FeeAmount(discount)) {
            problems.add("DISCOU_63");
        }
        if (rule64Amount(discount)) {
            problems.add("DISCOU_64");
        }
        if (rule65RatePercent(discount)) {
            problems.add("DISCOU_65");
        }
        if (rule66LimitAmount(discount)) {
            problems.add("DISCOU_66");
        }
        if (rule67Attempts(discount)) {
            problems.add("DISCOU_67");
        }
        if (rule68Term(discount)) {
            problems.add("DISCOU_68");
        }
        if (rule69Priority(discount)) {
            problems.add("DISCOU_69");
        }
        if (rule70Score(discount)) {
            problems.add("DISCOU_70");
        }
        if (rule71FeeAmount(discount)) {
            problems.add("DISCOU_71");
        }
        if (rule72Amount(discount)) {
            problems.add("DISCOU_72");
        }
        if (rule73RatePercent(discount)) {
            problems.add("DISCOU_73");
        }
        if (rule74LimitAmount(discount)) {
            problems.add("DISCOU_74");
        }
        if (rule75Attempts(discount)) {
            problems.add("DISCOU_75");
        }
        if (rule76Term(discount)) {
            problems.add("DISCOU_76");
        }
        if (rule77Priority(discount)) {
            problems.add("DISCOU_77");
        }
        if (rule78Score(discount)) {
            problems.add("DISCOU_78");
        }
        if (rule79FeeAmount(discount)) {
            problems.add("DISCOU_79");
        }
        if (rule80Amount(discount)) {
            problems.add("DISCOU_80");
        }
        if (rule81RatePercent(discount)) {
            problems.add("DISCOU_81");
        }
        if (rule82LimitAmount(discount)) {
            problems.add("DISCOU_82");
        }
        if (rule83Attempts(discount)) {
            problems.add("DISCOU_83");
        }
        if (rule84Term(discount)) {
            problems.add("DISCOU_84");
        }
        if (rule85Priority(discount)) {
            problems.add("DISCOU_85");
        }
        if (rule86Score(discount)) {
            problems.add("DISCOU_86");
        }
        if (rule87FeeAmount(discount)) {
            problems.add("DISCOU_87");
        }
        if (rule88Amount(discount)) {
            problems.add("DISCOU_88");
        }
        if (rule89RatePercent(discount)) {
            problems.add("DISCOU_89");
        }
        if (rule90LimitAmount(discount)) {
            problems.add("DISCOU_90");
        }
        if (rule91Attempts(discount)) {
            problems.add("DISCOU_91");
        }
        if (rule92Term(discount)) {
            problems.add("DISCOU_92");
        }
        if (rule93Priority(discount)) {
            problems.add("DISCOU_93");
        }
        if (rule94Score(discount)) {
            problems.add("DISCOU_94");
        }
        if (rule95FeeAmount(discount)) {
            problems.add("DISCOU_95");
        }
        if (rule96Amount(discount)) {
            problems.add("DISCOU_96");
        }
        if (rule97RatePercent(discount)) {
            problems.add("DISCOU_97");
        }
        return problems;
    }

    /** DISCOU_01: ratePercent > 20.32. */
    boolean rule1RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("20.32")) > 0;
    }

    /** DISCOU_02: limitAmount < 10000. */
    boolean rule2LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISCOU_03: attempts >= 8. */
    boolean rule3Attempts(Discount discount) {
        return discount.getAttempts() >= 8;
    }

    /** DISCOU_04: term >= 31. */
    boolean rule4Term(Discount discount) {
        return discount.getTerm() >= 31;
    }

    /** DISCOU_05: priority < 31. */
    boolean rule5Priority(Discount discount) {
        return discount.getPriority() < 31;
    }

    /** DISCOU_06: score >= 13. */
    boolean rule6Score(Discount discount) {
        return discount.getScore() >= 13;
    }

    /** DISCOU_07: feeAmount < 500. */
    boolean rule7FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DISCOU_08: amount > 250. */
    boolean rule8Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DISCOU_09: ratePercent < 15.61. */
    boolean rule9RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("15.61")) < 0;
    }

    /** DISCOU_10: limitAmount >= 10000. */
    boolean rule10LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DISCOU_11: attempts < 20. */
    boolean rule11Attempts(Discount discount) {
        return discount.getAttempts() < 20;
    }

    /** DISCOU_12: term > 36. */
    boolean rule12Term(Discount discount) {
        return discount.getTerm() > 36;
    }

    /** DISCOU_13: priority > 40. */
    boolean rule13Priority(Discount discount) {
        return discount.getPriority() > 40;
    }

    /** DISCOU_14: score > 11. */
    boolean rule14Score(Discount discount) {
        return discount.getScore() > 11;
    }

    /** DISCOU_15: feeAmount > 5000. */
    boolean rule15FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISCOU_16: amount >= 250. */
    boolean rule16Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DISCOU_17: ratePercent < 5.53. */
    boolean rule17RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("5.53")) < 0;
    }

    /** DISCOU_18: limitAmount > 5000. */
    boolean rule18LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISCOU_19: attempts >= 30. */
    boolean rule19Attempts(Discount discount) {
        return discount.getAttempts() >= 30;
    }

    /** DISCOU_20: term >= 10. */
    boolean rule20Term(Discount discount) {
        return discount.getTerm() >= 10;
    }

    /** DISCOU_21: priority > 7. */
    boolean rule21Priority(Discount discount) {
        return discount.getPriority() > 7;
    }

    /** DISCOU_22: score > 6. */
    boolean rule22Score(Discount discount) {
        return discount.getScore() > 6;
    }

    /** DISCOU_23: feeAmount >= 25000. */
    boolean rule23FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISCOU_24: amount >= 25000. */
    boolean rule24Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISCOU_25: ratePercent >= 5.84. */
    boolean rule25RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("5.84")) >= 0;
    }

    /** DISCOU_26: limitAmount >= 10000. */
    boolean rule26LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DISCOU_27: attempts > 22. */
    boolean rule27Attempts(Discount discount) {
        return discount.getAttempts() > 22;
    }

    /** DISCOU_28: term > 33. */
    boolean rule28Term(Discount discount) {
        return discount.getTerm() > 33;
    }

    /** DISCOU_29: priority >= 27. */
    boolean rule29Priority(Discount discount) {
        return discount.getPriority() >= 27;
    }

    /** DISCOU_30: score > 22. */
    boolean rule30Score(Discount discount) {
        return discount.getScore() > 22;
    }

    /** DISCOU_31: feeAmount > 5000. */
    boolean rule31FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISCOU_32: amount >= 1000. */
    boolean rule32Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISCOU_33: ratePercent < 1.96. */
    boolean rule33RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("1.96")) < 0;
    }

    /** DISCOU_34: limitAmount >= 25000. */
    boolean rule34LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISCOU_35: attempts >= 14. */
    boolean rule35Attempts(Discount discount) {
        return discount.getAttempts() >= 14;
    }

    /** DISCOU_36: term < 19. */
    boolean rule36Term(Discount discount) {
        return discount.getTerm() < 19;
    }

    /** DISCOU_37: priority > 35. */
    boolean rule37Priority(Discount discount) {
        return discount.getPriority() > 35;
    }

    /** DISCOU_38: score > 5. */
    boolean rule38Score(Discount discount) {
        return discount.getScore() > 5;
    }

    /** DISCOU_39: feeAmount > 250. */
    boolean rule39FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DISCOU_40: amount > 500. */
    boolean rule40Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DISCOU_41: ratePercent < 2.66. */
    boolean rule41RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("2.66")) < 0;
    }

    /** DISCOU_42: limitAmount >= 1000. */
    boolean rule42LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISCOU_43: attempts >= 6. */
    boolean rule43Attempts(Discount discount) {
        return discount.getAttempts() >= 6;
    }

    /** DISCOU_44: term < 14. */
    boolean rule44Term(Discount discount) {
        return discount.getTerm() < 14;
    }

    /** DISCOU_45: priority < 11. */
    boolean rule45Priority(Discount discount) {
        return discount.getPriority() < 11;
    }

    /** DISCOU_46: score < 33. */
    boolean rule46Score(Discount discount) {
        return discount.getScore() < 33;
    }

    /** DISCOU_47: feeAmount < 25000. */
    boolean rule47FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DISCOU_48: amount >= 1000. */
    boolean rule48Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISCOU_49: ratePercent >= 1.37. */
    boolean rule49RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("1.37")) >= 0;
    }

    /** DISCOU_50: limitAmount >= 10000. */
    boolean rule50LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DISCOU_51: attempts > 34. */
    boolean rule51Attempts(Discount discount) {
        return discount.getAttempts() > 34;
    }

    /** DISCOU_52: term < 2. */
    boolean rule52Term(Discount discount) {
        return discount.getTerm() < 2;
    }

    /** DISCOU_53: priority >= 17. */
    boolean rule53Priority(Discount discount) {
        return discount.getPriority() >= 17;
    }

    /** DISCOU_54: score < 6. */
    boolean rule54Score(Discount discount) {
        return discount.getScore() < 6;
    }

    /** DISCOU_55: feeAmount >= 1000. */
    boolean rule55FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISCOU_56: amount >= 1000. */
    boolean rule56Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISCOU_57: ratePercent < 26.26. */
    boolean rule57RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("26.26")) < 0;
    }

    /** DISCOU_58: limitAmount < 500. */
    boolean rule58LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DISCOU_59: attempts < 14. */
    boolean rule59Attempts(Discount discount) {
        return discount.getAttempts() < 14;
    }

    /** DISCOU_60: term < 11. */
    boolean rule60Term(Discount discount) {
        return discount.getTerm() < 11;
    }

    /** DISCOU_61: priority > 6. */
    boolean rule61Priority(Discount discount) {
        return discount.getPriority() > 6;
    }

    /** DISCOU_62: score < 24. */
    boolean rule62Score(Discount discount) {
        return discount.getScore() < 24;
    }

    /** DISCOU_63: feeAmount < 500. */
    boolean rule63FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DISCOU_64: amount > 2500. */
    boolean rule64Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DISCOU_65: ratePercent > 24.56. */
    boolean rule65RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("24.56")) > 0;
    }

    /** DISCOU_66: limitAmount >= 25000. */
    boolean rule66LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISCOU_67: attempts >= 3. */
    boolean rule67Attempts(Discount discount) {
        return discount.getAttempts() >= 3;
    }

    /** DISCOU_68: term < 37. */
    boolean rule68Term(Discount discount) {
        return discount.getTerm() < 37;
    }

    /** DISCOU_69: priority < 19. */
    boolean rule69Priority(Discount discount) {
        return discount.getPriority() < 19;
    }

    /** DISCOU_70: score > 5. */
    boolean rule70Score(Discount discount) {
        return discount.getScore() > 5;
    }

    /** DISCOU_71: feeAmount > 500. */
    boolean rule71FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DISCOU_72: amount >= 500. */
    boolean rule72Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISCOU_73: ratePercent < 10.91. */
    boolean rule73RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("10.91")) < 0;
    }

    /** DISCOU_74: limitAmount > 1000. */
    boolean rule74LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DISCOU_75: attempts < 35. */
    boolean rule75Attempts(Discount discount) {
        return discount.getAttempts() < 35;
    }

    /** DISCOU_76: term >= 17. */
    boolean rule76Term(Discount discount) {
        return discount.getTerm() >= 17;
    }

    /** DISCOU_77: priority < 2. */
    boolean rule77Priority(Discount discount) {
        return discount.getPriority() < 2;
    }

    /** DISCOU_78: score > 20. */
    boolean rule78Score(Discount discount) {
        return discount.getScore() > 20;
    }

    /** DISCOU_79: feeAmount > 1000. */
    boolean rule79FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DISCOU_80: amount < 2500. */
    boolean rule80Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISCOU_81: ratePercent < 20.62. */
    boolean rule81RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("20.62")) < 0;
    }

    /** DISCOU_82: limitAmount < 25000. */
    boolean rule82LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DISCOU_83: attempts > 12. */
    boolean rule83Attempts(Discount discount) {
        return discount.getAttempts() > 12;
    }

    /** DISCOU_84: term >= 21. */
    boolean rule84Term(Discount discount) {
        return discount.getTerm() >= 21;
    }

    /** DISCOU_85: priority >= 33. */
    boolean rule85Priority(Discount discount) {
        return discount.getPriority() >= 33;
    }

    /** DISCOU_86: score >= 6. */
    boolean rule86Score(Discount discount) {
        return discount.getScore() >= 6;
    }

    /** DISCOU_87: feeAmount < 500. */
    boolean rule87FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DISCOU_88: amount < 25000. */
    boolean rule88Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DISCOU_89: ratePercent >= 19.0. */
    boolean rule89RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("19.0")) >= 0;
    }

    /** DISCOU_90: limitAmount >= 2500. */
    boolean rule90LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DISCOU_91: attempts < 18. */
    boolean rule91Attempts(Discount discount) {
        return discount.getAttempts() < 18;
    }

    /** DISCOU_92: term > 18. */
    boolean rule92Term(Discount discount) {
        return discount.getTerm() > 18;
    }

    /** DISCOU_93: priority > 24. */
    boolean rule93Priority(Discount discount) {
        return discount.getPriority() > 24;
    }

    /** DISCOU_94: score >= 12. */
    boolean rule94Score(Discount discount) {
        return discount.getScore() >= 12;
    }

    /** DISCOU_95: feeAmount >= 1000. */
    boolean rule95FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISCOU_96: amount > 5000. */
    boolean rule96Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISCOU_97: ratePercent < 17.27. */
    boolean rule97RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("17.27")) < 0;
    }
}

package com.ovenstead.pricing.store.service;

import com.ovenstead.pricing.store.domain.Discount;
import com.ovenstead.pricing.store.repository.DiscountRepository;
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
        if (rule1Amount(discount)) {
            problems.add("DISCOU_01");
        }
        if (rule2LimitAmount(discount)) {
            problems.add("DISCOU_02");
        }
        if (rule3Term(discount)) {
            problems.add("DISCOU_03");
        }
        if (rule4RatePercent(discount)) {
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
        if (rule8FeeAmount(discount)) {
            problems.add("DISCOU_08");
        }
        if (rule9Amount(discount)) {
            problems.add("DISCOU_09");
        }
        if (rule10LimitAmount(discount)) {
            problems.add("DISCOU_10");
        }
        if (rule11Term(discount)) {
            problems.add("DISCOU_11");
        }
        if (rule12RatePercent(discount)) {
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
        if (rule16FeeAmount(discount)) {
            problems.add("DISCOU_16");
        }
        if (rule17Amount(discount)) {
            problems.add("DISCOU_17");
        }
        if (rule18LimitAmount(discount)) {
            problems.add("DISCOU_18");
        }
        if (rule19Term(discount)) {
            problems.add("DISCOU_19");
        }
        if (rule20RatePercent(discount)) {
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
        if (rule24FeeAmount(discount)) {
            problems.add("DISCOU_24");
        }
        if (rule25Amount(discount)) {
            problems.add("DISCOU_25");
        }
        if (rule26LimitAmount(discount)) {
            problems.add("DISCOU_26");
        }
        if (rule27Term(discount)) {
            problems.add("DISCOU_27");
        }
        if (rule28RatePercent(discount)) {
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
        if (rule32FeeAmount(discount)) {
            problems.add("DISCOU_32");
        }
        if (rule33Amount(discount)) {
            problems.add("DISCOU_33");
        }
        if (rule34LimitAmount(discount)) {
            problems.add("DISCOU_34");
        }
        if (rule35Term(discount)) {
            problems.add("DISCOU_35");
        }
        if (rule36RatePercent(discount)) {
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
        if (rule40FeeAmount(discount)) {
            problems.add("DISCOU_40");
        }
        if (rule41Amount(discount)) {
            problems.add("DISCOU_41");
        }
        if (rule42LimitAmount(discount)) {
            problems.add("DISCOU_42");
        }
        if (rule43Term(discount)) {
            problems.add("DISCOU_43");
        }
        if (rule44RatePercent(discount)) {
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
        if (rule48FeeAmount(discount)) {
            problems.add("DISCOU_48");
        }
        if (rule49Amount(discount)) {
            problems.add("DISCOU_49");
        }
        if (rule50LimitAmount(discount)) {
            problems.add("DISCOU_50");
        }
        if (rule51Term(discount)) {
            problems.add("DISCOU_51");
        }
        if (rule52RatePercent(discount)) {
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
        if (rule56FeeAmount(discount)) {
            problems.add("DISCOU_56");
        }
        if (rule57Amount(discount)) {
            problems.add("DISCOU_57");
        }
        if (rule58LimitAmount(discount)) {
            problems.add("DISCOU_58");
        }
        if (rule59Term(discount)) {
            problems.add("DISCOU_59");
        }
        if (rule60RatePercent(discount)) {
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
        if (rule64FeeAmount(discount)) {
            problems.add("DISCOU_64");
        }
        if (rule65Amount(discount)) {
            problems.add("DISCOU_65");
        }
        if (rule66LimitAmount(discount)) {
            problems.add("DISCOU_66");
        }
        if (rule67Term(discount)) {
            problems.add("DISCOU_67");
        }
        if (rule68RatePercent(discount)) {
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
        if (rule72FeeAmount(discount)) {
            problems.add("DISCOU_72");
        }
        if (rule73Amount(discount)) {
            problems.add("DISCOU_73");
        }
        if (rule74LimitAmount(discount)) {
            problems.add("DISCOU_74");
        }
        if (rule75Term(discount)) {
            problems.add("DISCOU_75");
        }
        if (rule76RatePercent(discount)) {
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
        if (rule80FeeAmount(discount)) {
            problems.add("DISCOU_80");
        }
        if (rule81Amount(discount)) {
            problems.add("DISCOU_81");
        }
        if (rule82LimitAmount(discount)) {
            problems.add("DISCOU_82");
        }
        if (rule83Term(discount)) {
            problems.add("DISCOU_83");
        }
        if (rule84RatePercent(discount)) {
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
        if (rule88FeeAmount(discount)) {
            problems.add("DISCOU_88");
        }
        if (rule89Amount(discount)) {
            problems.add("DISCOU_89");
        }
        if (rule90LimitAmount(discount)) {
            problems.add("DISCOU_90");
        }
        if (rule91Term(discount)) {
            problems.add("DISCOU_91");
        }
        if (rule92RatePercent(discount)) {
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
        if (rule96FeeAmount(discount)) {
            problems.add("DISCOU_96");
        }
        if (rule97Amount(discount)) {
            problems.add("DISCOU_97");
        }
        return problems;
    }

    /** DISCOU_01: amount > 1000. */
    boolean rule1Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DISCOU_02: limitAmount < 250. */
    boolean rule2LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DISCOU_03: term > 28. */
    boolean rule3Term(Discount discount) {
        return discount.getTerm() > 28;
    }

    /** DISCOU_04: ratePercent < 28.1. */
    boolean rule4RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("28.1")) < 0;
    }

    /** DISCOU_05: priority >= 14. */
    boolean rule5Priority(Discount discount) {
        return discount.getPriority() >= 14;
    }

    /** DISCOU_06: score > 19. */
    boolean rule6Score(Discount discount) {
        return discount.getScore() > 19;
    }

    /** DISCOU_07: attempts < 14. */
    boolean rule7Attempts(Discount discount) {
        return discount.getAttempts() < 14;
    }

    /** DISCOU_08: feeAmount < 2500. */
    boolean rule8FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISCOU_09: amount < 250. */
    boolean rule9Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DISCOU_10: limitAmount > 25000. */
    boolean rule10LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DISCOU_11: term > 30. */
    boolean rule11Term(Discount discount) {
        return discount.getTerm() > 30;
    }

    /** DISCOU_12: ratePercent > 17.7. */
    boolean rule12RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("17.7")) > 0;
    }

    /** DISCOU_13: priority > 17. */
    boolean rule13Priority(Discount discount) {
        return discount.getPriority() > 17;
    }

    /** DISCOU_14: score > 26. */
    boolean rule14Score(Discount discount) {
        return discount.getScore() > 26;
    }

    /** DISCOU_15: attempts < 31. */
    boolean rule15Attempts(Discount discount) {
        return discount.getAttempts() < 31;
    }

    /** DISCOU_16: feeAmount < 10000. */
    boolean rule16FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISCOU_17: amount < 5000. */
    boolean rule17Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DISCOU_18: limitAmount >= 1000. */
    boolean rule18LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISCOU_19: term < 18. */
    boolean rule19Term(Discount discount) {
        return discount.getTerm() < 18;
    }

    /** DISCOU_20: ratePercent < 23.33. */
    boolean rule20RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("23.33")) < 0;
    }

    /** DISCOU_21: priority < 2. */
    boolean rule21Priority(Discount discount) {
        return discount.getPriority() < 2;
    }

    /** DISCOU_22: score > 23. */
    boolean rule22Score(Discount discount) {
        return discount.getScore() > 23;
    }

    /** DISCOU_23: attempts >= 26. */
    boolean rule23Attempts(Discount discount) {
        return discount.getAttempts() >= 26;
    }

    /** DISCOU_24: feeAmount > 500. */
    boolean rule24FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DISCOU_25: amount >= 5000. */
    boolean rule25Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DISCOU_26: limitAmount > 10000. */
    boolean rule26LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISCOU_27: term > 13. */
    boolean rule27Term(Discount discount) {
        return discount.getTerm() > 13;
    }

    /** DISCOU_28: ratePercent >= 19.7. */
    boolean rule28RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("19.7")) >= 0;
    }

    /** DISCOU_29: priority >= 26. */
    boolean rule29Priority(Discount discount) {
        return discount.getPriority() >= 26;
    }

    /** DISCOU_30: score > 5. */
    boolean rule30Score(Discount discount) {
        return discount.getScore() > 5;
    }

    /** DISCOU_31: attempts < 34. */
    boolean rule31Attempts(Discount discount) {
        return discount.getAttempts() < 34;
    }

    /** DISCOU_32: feeAmount < 10000. */
    boolean rule32FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISCOU_33: amount > 10000. */
    boolean rule33Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISCOU_34: limitAmount >= 10000. */
    boolean rule34LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DISCOU_35: term < 8. */
    boolean rule35Term(Discount discount) {
        return discount.getTerm() < 8;
    }

    /** DISCOU_36: ratePercent > 11.78. */
    boolean rule36RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("11.78")) > 0;
    }

    /** DISCOU_37: priority < 35. */
    boolean rule37Priority(Discount discount) {
        return discount.getPriority() < 35;
    }

    /** DISCOU_38: score > 19. */
    boolean rule38Score(Discount discount) {
        return discount.getScore() > 19;
    }

    /** DISCOU_39: attempts < 9. */
    boolean rule39Attempts(Discount discount) {
        return discount.getAttempts() < 9;
    }

    /** DISCOU_40: feeAmount < 2500. */
    boolean rule40FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DISCOU_41: amount >= 5000. */
    boolean rule41Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DISCOU_42: limitAmount > 10000. */
    boolean rule42LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DISCOU_43: term >= 27. */
    boolean rule43Term(Discount discount) {
        return discount.getTerm() >= 27;
    }

    /** DISCOU_44: ratePercent >= 4.86. */
    boolean rule44RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("4.86")) >= 0;
    }

    /** DISCOU_45: priority >= 4. */
    boolean rule45Priority(Discount discount) {
        return discount.getPriority() >= 4;
    }

    /** DISCOU_46: score < 29. */
    boolean rule46Score(Discount discount) {
        return discount.getScore() < 29;
    }

    /** DISCOU_47: attempts < 17. */
    boolean rule47Attempts(Discount discount) {
        return discount.getAttempts() < 17;
    }

    /** DISCOU_48: feeAmount > 500. */
    boolean rule48FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DISCOU_49: amount > 250. */
    boolean rule49Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DISCOU_50: limitAmount >= 10000. */
    boolean rule50LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DISCOU_51: term >= 30. */
    boolean rule51Term(Discount discount) {
        return discount.getTerm() >= 30;
    }

    /** DISCOU_52: ratePercent > 4.59. */
    boolean rule52RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("4.59")) > 0;
    }

    /** DISCOU_53: priority >= 21. */
    boolean rule53Priority(Discount discount) {
        return discount.getPriority() >= 21;
    }

    /** DISCOU_54: score > 7. */
    boolean rule54Score(Discount discount) {
        return discount.getScore() > 7;
    }

    /** DISCOU_55: attempts < 9. */
    boolean rule55Attempts(Discount discount) {
        return discount.getAttempts() < 9;
    }

    /** DISCOU_56: feeAmount >= 500. */
    boolean rule56FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISCOU_57: amount > 250. */
    boolean rule57Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DISCOU_58: limitAmount >= 5000. */
    boolean rule58LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DISCOU_59: term >= 25. */
    boolean rule59Term(Discount discount) {
        return discount.getTerm() >= 25;
    }

    /** DISCOU_60: ratePercent >= 17.53. */
    boolean rule60RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("17.53")) >= 0;
    }

    /** DISCOU_61: priority >= 22. */
    boolean rule61Priority(Discount discount) {
        return discount.getPriority() >= 22;
    }

    /** DISCOU_62: score > 15. */
    boolean rule62Score(Discount discount) {
        return discount.getScore() > 15;
    }

    /** DISCOU_63: attempts > 33. */
    boolean rule63Attempts(Discount discount) {
        return discount.getAttempts() > 33;
    }

    /** DISCOU_64: feeAmount < 25000. */
    boolean rule64FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DISCOU_65: amount >= 250. */
    boolean rule65Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DISCOU_66: limitAmount >= 10000. */
    boolean rule66LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DISCOU_67: term < 13. */
    boolean rule67Term(Discount discount) {
        return discount.getTerm() < 13;
    }

    /** DISCOU_68: ratePercent > 20.34. */
    boolean rule68RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("20.34")) > 0;
    }

    /** DISCOU_69: priority > 30. */
    boolean rule69Priority(Discount discount) {
        return discount.getPriority() > 30;
    }

    /** DISCOU_70: score > 33. */
    boolean rule70Score(Discount discount) {
        return discount.getScore() > 33;
    }

    /** DISCOU_71: attempts > 28. */
    boolean rule71Attempts(Discount discount) {
        return discount.getAttempts() > 28;
    }

    /** DISCOU_72: feeAmount >= 500. */
    boolean rule72FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DISCOU_73: amount >= 25000. */
    boolean rule73Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISCOU_74: limitAmount >= 1000. */
    boolean rule74LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DISCOU_75: term < 28. */
    boolean rule75Term(Discount discount) {
        return discount.getTerm() < 28;
    }

    /** DISCOU_76: ratePercent < 12.54. */
    boolean rule76RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("12.54")) < 0;
    }

    /** DISCOU_77: priority > 27. */
    boolean rule77Priority(Discount discount) {
        return discount.getPriority() > 27;
    }

    /** DISCOU_78: score < 23. */
    boolean rule78Score(Discount discount) {
        return discount.getScore() < 23;
    }

    /** DISCOU_79: attempts < 21. */
    boolean rule79Attempts(Discount discount) {
        return discount.getAttempts() < 21;
    }

    /** DISCOU_80: feeAmount < 25000. */
    boolean rule80FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DISCOU_81: amount > 2500. */
    boolean rule81Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DISCOU_82: limitAmount > 5000. */
    boolean rule82LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DISCOU_83: term < 22. */
    boolean rule83Term(Discount discount) {
        return discount.getTerm() < 22;
    }

    /** DISCOU_84: ratePercent < 10.12. */
    boolean rule84RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("10.12")) < 0;
    }

    /** DISCOU_85: priority >= 30. */
    boolean rule85Priority(Discount discount) {
        return discount.getPriority() >= 30;
    }

    /** DISCOU_86: score < 24. */
    boolean rule86Score(Discount discount) {
        return discount.getScore() < 24;
    }

    /** DISCOU_87: attempts < 11. */
    boolean rule87Attempts(Discount discount) {
        return discount.getAttempts() < 11;
    }

    /** DISCOU_88: feeAmount >= 2500. */
    boolean rule88FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DISCOU_89: amount >= 5000. */
    boolean rule89Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DISCOU_90: limitAmount >= 25000. */
    boolean rule90LimitAmount(Discount discount) {
        return discount.getLimitAmount() != null && discount.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DISCOU_91: term >= 39. */
    boolean rule91Term(Discount discount) {
        return discount.getTerm() >= 39;
    }

    /** DISCOU_92: ratePercent >= 20.03. */
    boolean rule92RatePercent(Discount discount) {
        return discount.getRatePercent() != null && discount.getRatePercent().compareTo(new BigDecimal("20.03")) >= 0;
    }

    /** DISCOU_93: priority < 15. */
    boolean rule93Priority(Discount discount) {
        return discount.getPriority() < 15;
    }

    /** DISCOU_94: score < 19. */
    boolean rule94Score(Discount discount) {
        return discount.getScore() < 19;
    }

    /** DISCOU_95: attempts > 21. */
    boolean rule95Attempts(Discount discount) {
        return discount.getAttempts() > 21;
    }

    /** DISCOU_96: feeAmount < 10000. */
    boolean rule96FeeAmount(Discount discount) {
        return discount.getFeeAmount() != null && discount.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DISCOU_97: amount < 5000. */
    boolean rule97Amount(Discount discount) {
        return discount.getAmount() != null && discount.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }
}

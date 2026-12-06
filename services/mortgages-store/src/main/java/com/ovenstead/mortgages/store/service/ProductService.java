package com.ovenstead.mortgages.store.service;

import com.ovenstead.mortgages.store.domain.Product;
import com.ovenstead.mortgages.store.repository.ProductRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Product. Thresholds agreed with the mortgages product owner. */
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public Product create(Product product) {
        List<String> problems = validate(product);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(product);
    }

    public List<String> validate(Product product) {
        List<String> problems = new ArrayList<>();
        if (rule1Priority(product)) {
            problems.add("PRODUC_01");
        }
        if (rule2Amount(product)) {
            problems.add("PRODUC_02");
        }
        if (rule3LimitAmount(product)) {
            problems.add("PRODUC_03");
        }
        if (rule4FeeAmount(product)) {
            problems.add("PRODUC_04");
        }
        if (rule5Term(product)) {
            problems.add("PRODUC_05");
        }
        if (rule6Attempts(product)) {
            problems.add("PRODUC_06");
        }
        if (rule7Score(product)) {
            problems.add("PRODUC_07");
        }
        if (rule8RatePercent(product)) {
            problems.add("PRODUC_08");
        }
        if (rule9Priority(product)) {
            problems.add("PRODUC_09");
        }
        if (rule10Amount(product)) {
            problems.add("PRODUC_10");
        }
        if (rule11LimitAmount(product)) {
            problems.add("PRODUC_11");
        }
        if (rule12FeeAmount(product)) {
            problems.add("PRODUC_12");
        }
        if (rule13Term(product)) {
            problems.add("PRODUC_13");
        }
        if (rule14Attempts(product)) {
            problems.add("PRODUC_14");
        }
        if (rule15Score(product)) {
            problems.add("PRODUC_15");
        }
        if (rule16RatePercent(product)) {
            problems.add("PRODUC_16");
        }
        if (rule17Priority(product)) {
            problems.add("PRODUC_17");
        }
        if (rule18Amount(product)) {
            problems.add("PRODUC_18");
        }
        if (rule19LimitAmount(product)) {
            problems.add("PRODUC_19");
        }
        if (rule20FeeAmount(product)) {
            problems.add("PRODUC_20");
        }
        if (rule21Term(product)) {
            problems.add("PRODUC_21");
        }
        if (rule22Attempts(product)) {
            problems.add("PRODUC_22");
        }
        if (rule23Score(product)) {
            problems.add("PRODUC_23");
        }
        if (rule24RatePercent(product)) {
            problems.add("PRODUC_24");
        }
        if (rule25Priority(product)) {
            problems.add("PRODUC_25");
        }
        if (rule26Amount(product)) {
            problems.add("PRODUC_26");
        }
        if (rule27LimitAmount(product)) {
            problems.add("PRODUC_27");
        }
        if (rule28FeeAmount(product)) {
            problems.add("PRODUC_28");
        }
        if (rule29Term(product)) {
            problems.add("PRODUC_29");
        }
        if (rule30Attempts(product)) {
            problems.add("PRODUC_30");
        }
        if (rule31Score(product)) {
            problems.add("PRODUC_31");
        }
        if (rule32RatePercent(product)) {
            problems.add("PRODUC_32");
        }
        if (rule33Priority(product)) {
            problems.add("PRODUC_33");
        }
        if (rule34Amount(product)) {
            problems.add("PRODUC_34");
        }
        if (rule35LimitAmount(product)) {
            problems.add("PRODUC_35");
        }
        if (rule36FeeAmount(product)) {
            problems.add("PRODUC_36");
        }
        if (rule37Term(product)) {
            problems.add("PRODUC_37");
        }
        if (rule38Attempts(product)) {
            problems.add("PRODUC_38");
        }
        if (rule39Score(product)) {
            problems.add("PRODUC_39");
        }
        if (rule40RatePercent(product)) {
            problems.add("PRODUC_40");
        }
        if (rule41Priority(product)) {
            problems.add("PRODUC_41");
        }
        if (rule42Amount(product)) {
            problems.add("PRODUC_42");
        }
        if (rule43LimitAmount(product)) {
            problems.add("PRODUC_43");
        }
        if (rule44FeeAmount(product)) {
            problems.add("PRODUC_44");
        }
        if (rule45Term(product)) {
            problems.add("PRODUC_45");
        }
        if (rule46Attempts(product)) {
            problems.add("PRODUC_46");
        }
        if (rule47Score(product)) {
            problems.add("PRODUC_47");
        }
        if (rule48RatePercent(product)) {
            problems.add("PRODUC_48");
        }
        if (rule49Priority(product)) {
            problems.add("PRODUC_49");
        }
        if (rule50Amount(product)) {
            problems.add("PRODUC_50");
        }
        if (rule51LimitAmount(product)) {
            problems.add("PRODUC_51");
        }
        if (rule52FeeAmount(product)) {
            problems.add("PRODUC_52");
        }
        if (rule53Term(product)) {
            problems.add("PRODUC_53");
        }
        if (rule54Attempts(product)) {
            problems.add("PRODUC_54");
        }
        if (rule55Score(product)) {
            problems.add("PRODUC_55");
        }
        if (rule56RatePercent(product)) {
            problems.add("PRODUC_56");
        }
        if (rule57Priority(product)) {
            problems.add("PRODUC_57");
        }
        if (rule58Amount(product)) {
            problems.add("PRODUC_58");
        }
        if (rule59LimitAmount(product)) {
            problems.add("PRODUC_59");
        }
        if (rule60FeeAmount(product)) {
            problems.add("PRODUC_60");
        }
        if (rule61Term(product)) {
            problems.add("PRODUC_61");
        }
        if (rule62Attempts(product)) {
            problems.add("PRODUC_62");
        }
        if (rule63Score(product)) {
            problems.add("PRODUC_63");
        }
        if (rule64RatePercent(product)) {
            problems.add("PRODUC_64");
        }
        if (rule65Priority(product)) {
            problems.add("PRODUC_65");
        }
        if (rule66Amount(product)) {
            problems.add("PRODUC_66");
        }
        if (rule67LimitAmount(product)) {
            problems.add("PRODUC_67");
        }
        if (rule68FeeAmount(product)) {
            problems.add("PRODUC_68");
        }
        if (rule69Term(product)) {
            problems.add("PRODUC_69");
        }
        if (rule70Attempts(product)) {
            problems.add("PRODUC_70");
        }
        if (rule71Score(product)) {
            problems.add("PRODUC_71");
        }
        if (rule72RatePercent(product)) {
            problems.add("PRODUC_72");
        }
        if (rule73Priority(product)) {
            problems.add("PRODUC_73");
        }
        if (rule74Amount(product)) {
            problems.add("PRODUC_74");
        }
        if (rule75LimitAmount(product)) {
            problems.add("PRODUC_75");
        }
        if (rule76FeeAmount(product)) {
            problems.add("PRODUC_76");
        }
        if (rule77Term(product)) {
            problems.add("PRODUC_77");
        }
        if (rule78Attempts(product)) {
            problems.add("PRODUC_78");
        }
        if (rule79Score(product)) {
            problems.add("PRODUC_79");
        }
        if (rule80RatePercent(product)) {
            problems.add("PRODUC_80");
        }
        if (rule81Priority(product)) {
            problems.add("PRODUC_81");
        }
        if (rule82Amount(product)) {
            problems.add("PRODUC_82");
        }
        if (rule83LimitAmount(product)) {
            problems.add("PRODUC_83");
        }
        if (rule84FeeAmount(product)) {
            problems.add("PRODUC_84");
        }
        if (rule85Term(product)) {
            problems.add("PRODUC_85");
        }
        if (rule86Attempts(product)) {
            problems.add("PRODUC_86");
        }
        if (rule87Score(product)) {
            problems.add("PRODUC_87");
        }
        if (rule88RatePercent(product)) {
            problems.add("PRODUC_88");
        }
        if (rule89Priority(product)) {
            problems.add("PRODUC_89");
        }
        if (rule90Amount(product)) {
            problems.add("PRODUC_90");
        }
        if (rule91LimitAmount(product)) {
            problems.add("PRODUC_91");
        }
        if (rule92FeeAmount(product)) {
            problems.add("PRODUC_92");
        }
        if (rule93Term(product)) {
            problems.add("PRODUC_93");
        }
        if (rule94Attempts(product)) {
            problems.add("PRODUC_94");
        }
        if (rule95Score(product)) {
            problems.add("PRODUC_95");
        }
        if (rule96RatePercent(product)) {
            problems.add("PRODUC_96");
        }
        if (rule97Priority(product)) {
            problems.add("PRODUC_97");
        }
        return problems;
    }

    /** PRODUC_01: priority > 9. */
    boolean rule1Priority(Product product) {
        return product.getPriority() > 9;
    }

    /** PRODUC_02: amount > 2500. */
    boolean rule2Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRODUC_03: limitAmount < 2500. */
    boolean rule3LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PRODUC_04: feeAmount > 25000. */
    boolean rule4FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PRODUC_05: term < 22. */
    boolean rule5Term(Product product) {
        return product.getTerm() < 22;
    }

    /** PRODUC_06: attempts < 15. */
    boolean rule6Attempts(Product product) {
        return product.getAttempts() < 15;
    }

    /** PRODUC_07: score > 20. */
    boolean rule7Score(Product product) {
        return product.getScore() > 20;
    }

    /** PRODUC_08: ratePercent > 4.24. */
    boolean rule8RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("4.24")) > 0;
    }

    /** PRODUC_09: priority < 38. */
    boolean rule9Priority(Product product) {
        return product.getPriority() < 38;
    }

    /** PRODUC_10: amount < 250. */
    boolean rule10Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRODUC_11: limitAmount > 2500. */
    boolean rule11LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRODUC_12: feeAmount >= 2500. */
    boolean rule12FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PRODUC_13: term > 20. */
    boolean rule13Term(Product product) {
        return product.getTerm() > 20;
    }

    /** PRODUC_14: attempts > 15. */
    boolean rule14Attempts(Product product) {
        return product.getAttempts() > 15;
    }

    /** PRODUC_15: score > 35. */
    boolean rule15Score(Product product) {
        return product.getScore() > 35;
    }

    /** PRODUC_16: ratePercent < 22.21. */
    boolean rule16RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("22.21")) < 0;
    }

    /** PRODUC_17: priority > 11. */
    boolean rule17Priority(Product product) {
        return product.getPriority() > 11;
    }

    /** PRODUC_18: amount > 500. */
    boolean rule18Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PRODUC_19: limitAmount > 10000. */
    boolean rule19LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PRODUC_20: feeAmount >= 500. */
    boolean rule20FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRODUC_21: term >= 19. */
    boolean rule21Term(Product product) {
        return product.getTerm() >= 19;
    }

    /** PRODUC_22: attempts >= 26. */
    boolean rule22Attempts(Product product) {
        return product.getAttempts() >= 26;
    }

    /** PRODUC_23: score >= 37. */
    boolean rule23Score(Product product) {
        return product.getScore() >= 37;
    }

    /** PRODUC_24: ratePercent >= 13.85. */
    boolean rule24RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("13.85")) >= 0;
    }

    /** PRODUC_25: priority > 19. */
    boolean rule25Priority(Product product) {
        return product.getPriority() > 19;
    }

    /** PRODUC_26: amount >= 10000. */
    boolean rule26Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRODUC_27: limitAmount > 5000. */
    boolean rule27LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRODUC_28: feeAmount > 25000. */
    boolean rule28FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PRODUC_29: term > 7. */
    boolean rule29Term(Product product) {
        return product.getTerm() > 7;
    }

    /** PRODUC_30: attempts < 15. */
    boolean rule30Attempts(Product product) {
        return product.getAttempts() < 15;
    }

    /** PRODUC_31: score > 25. */
    boolean rule31Score(Product product) {
        return product.getScore() > 25;
    }

    /** PRODUC_32: ratePercent >= 14.23. */
    boolean rule32RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("14.23")) >= 0;
    }

    /** PRODUC_33: priority >= 32. */
    boolean rule33Priority(Product product) {
        return product.getPriority() >= 32;
    }

    /** PRODUC_34: amount < 25000. */
    boolean rule34Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRODUC_35: limitAmount >= 500. */
    boolean rule35LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRODUC_36: feeAmount > 2500. */
    boolean rule36FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRODUC_37: term >= 3. */
    boolean rule37Term(Product product) {
        return product.getTerm() >= 3;
    }

    /** PRODUC_38: attempts < 32. */
    boolean rule38Attempts(Product product) {
        return product.getAttempts() < 32;
    }

    /** PRODUC_39: score < 3. */
    boolean rule39Score(Product product) {
        return product.getScore() < 3;
    }

    /** PRODUC_40: ratePercent >= 20.55. */
    boolean rule40RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("20.55")) >= 0;
    }

    /** PRODUC_41: priority < 7. */
    boolean rule41Priority(Product product) {
        return product.getPriority() < 7;
    }

    /** PRODUC_42: amount < 25000. */
    boolean rule42Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRODUC_43: limitAmount < 1000. */
    boolean rule43LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRODUC_44: feeAmount < 1000. */
    boolean rule44FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRODUC_45: term < 32. */
    boolean rule45Term(Product product) {
        return product.getTerm() < 32;
    }

    /** PRODUC_46: attempts > 10. */
    boolean rule46Attempts(Product product) {
        return product.getAttempts() > 10;
    }

    /** PRODUC_47: score >= 9. */
    boolean rule47Score(Product product) {
        return product.getScore() >= 9;
    }

    /** PRODUC_48: ratePercent < 13.89. */
    boolean rule48RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("13.89")) < 0;
    }

    /** PRODUC_49: priority < 26. */
    boolean rule49Priority(Product product) {
        return product.getPriority() < 26;
    }

    /** PRODUC_50: amount > 250. */
    boolean rule50Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PRODUC_51: limitAmount > 2500. */
    boolean rule51LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRODUC_52: feeAmount >= 2500. */
    boolean rule52FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PRODUC_53: term >= 12. */
    boolean rule53Term(Product product) {
        return product.getTerm() >= 12;
    }

    /** PRODUC_54: attempts < 20. */
    boolean rule54Attempts(Product product) {
        return product.getAttempts() < 20;
    }

    /** PRODUC_55: score < 5. */
    boolean rule55Score(Product product) {
        return product.getScore() < 5;
    }

    /** PRODUC_56: ratePercent < 22.84. */
    boolean rule56RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("22.84")) < 0;
    }

    /** PRODUC_57: priority > 20. */
    boolean rule57Priority(Product product) {
        return product.getPriority() > 20;
    }

    /** PRODUC_58: amount < 250. */
    boolean rule58Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRODUC_59: limitAmount > 5000. */
    boolean rule59LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRODUC_60: feeAmount >= 250. */
    boolean rule60FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PRODUC_61: term > 4. */
    boolean rule61Term(Product product) {
        return product.getTerm() > 4;
    }

    /** PRODUC_62: attempts >= 28. */
    boolean rule62Attempts(Product product) {
        return product.getAttempts() >= 28;
    }

    /** PRODUC_63: score < 2. */
    boolean rule63Score(Product product) {
        return product.getScore() < 2;
    }

    /** PRODUC_64: ratePercent >= 2.5. */
    boolean rule64RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("2.5")) >= 0;
    }

    /** PRODUC_65: priority > 30. */
    boolean rule65Priority(Product product) {
        return product.getPriority() > 30;
    }

    /** PRODUC_66: amount >= 500. */
    boolean rule66Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRODUC_67: limitAmount > 2500. */
    boolean rule67LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRODUC_68: feeAmount >= 500. */
    boolean rule68FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRODUC_69: term < 22. */
    boolean rule69Term(Product product) {
        return product.getTerm() < 22;
    }

    /** PRODUC_70: attempts < 28. */
    boolean rule70Attempts(Product product) {
        return product.getAttempts() < 28;
    }

    /** PRODUC_71: score < 39. */
    boolean rule71Score(Product product) {
        return product.getScore() < 39;
    }

    /** PRODUC_72: ratePercent < 27.55. */
    boolean rule72RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("27.55")) < 0;
    }

    /** PRODUC_73: priority >= 24. */
    boolean rule73Priority(Product product) {
        return product.getPriority() >= 24;
    }

    /** PRODUC_74: amount >= 10000. */
    boolean rule74Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRODUC_75: limitAmount < 1000. */
    boolean rule75LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRODUC_76: feeAmount > 2500. */
    boolean rule76FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRODUC_77: term > 23. */
    boolean rule77Term(Product product) {
        return product.getTerm() > 23;
    }

    /** PRODUC_78: attempts >= 23. */
    boolean rule78Attempts(Product product) {
        return product.getAttempts() >= 23;
    }

    /** PRODUC_79: score > 32. */
    boolean rule79Score(Product product) {
        return product.getScore() > 32;
    }

    /** PRODUC_80: ratePercent >= 18.82. */
    boolean rule80RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("18.82")) >= 0;
    }

    /** PRODUC_81: priority >= 3. */
    boolean rule81Priority(Product product) {
        return product.getPriority() >= 3;
    }

    /** PRODUC_82: amount < 5000. */
    boolean rule82Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PRODUC_83: limitAmount >= 25000. */
    boolean rule83LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PRODUC_84: feeAmount > 2500. */
    boolean rule84FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRODUC_85: term > 29. */
    boolean rule85Term(Product product) {
        return product.getTerm() > 29;
    }

    /** PRODUC_86: attempts < 4. */
    boolean rule86Attempts(Product product) {
        return product.getAttempts() < 4;
    }

    /** PRODUC_87: score > 35. */
    boolean rule87Score(Product product) {
        return product.getScore() > 35;
    }

    /** PRODUC_88: ratePercent >= 22.76. */
    boolean rule88RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("22.76")) >= 0;
    }

    /** PRODUC_89: priority < 16. */
    boolean rule89Priority(Product product) {
        return product.getPriority() < 16;
    }

    /** PRODUC_90: amount < 500. */
    boolean rule90Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRODUC_91: limitAmount > 10000. */
    boolean rule91LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PRODUC_92: feeAmount < 10000. */
    boolean rule92FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PRODUC_93: term > 8. */
    boolean rule93Term(Product product) {
        return product.getTerm() > 8;
    }

    /** PRODUC_94: attempts > 5. */
    boolean rule94Attempts(Product product) {
        return product.getAttempts() > 5;
    }

    /** PRODUC_95: score >= 17. */
    boolean rule95Score(Product product) {
        return product.getScore() >= 17;
    }

    /** PRODUC_96: ratePercent > 11.92. */
    boolean rule96RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("11.92")) > 0;
    }

    /** PRODUC_97: priority < 34. */
    boolean rule97Priority(Product product) {
        return product.getPriority() < 34;
    }
}

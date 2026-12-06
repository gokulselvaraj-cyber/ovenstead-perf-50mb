package com.ovenstead.mortgages.rules3.service;

import com.ovenstead.mortgages.rules3.domain.Product;
import com.ovenstead.mortgages.rules3.repository.ProductRepository;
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
        if (rule1Amount(product)) {
            problems.add("PRODUC_01");
        }
        if (rule2Score(product)) {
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
        if (rule6Priority(product)) {
            problems.add("PRODUC_06");
        }
        if (rule7Attempts(product)) {
            problems.add("PRODUC_07");
        }
        if (rule8RatePercent(product)) {
            problems.add("PRODUC_08");
        }
        if (rule9Amount(product)) {
            problems.add("PRODUC_09");
        }
        if (rule10Score(product)) {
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
        if (rule14Priority(product)) {
            problems.add("PRODUC_14");
        }
        if (rule15Attempts(product)) {
            problems.add("PRODUC_15");
        }
        if (rule16RatePercent(product)) {
            problems.add("PRODUC_16");
        }
        if (rule17Amount(product)) {
            problems.add("PRODUC_17");
        }
        if (rule18Score(product)) {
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
        if (rule22Priority(product)) {
            problems.add("PRODUC_22");
        }
        if (rule23Attempts(product)) {
            problems.add("PRODUC_23");
        }
        if (rule24RatePercent(product)) {
            problems.add("PRODUC_24");
        }
        if (rule25Amount(product)) {
            problems.add("PRODUC_25");
        }
        if (rule26Score(product)) {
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
        if (rule30Priority(product)) {
            problems.add("PRODUC_30");
        }
        if (rule31Attempts(product)) {
            problems.add("PRODUC_31");
        }
        if (rule32RatePercent(product)) {
            problems.add("PRODUC_32");
        }
        if (rule33Amount(product)) {
            problems.add("PRODUC_33");
        }
        if (rule34Score(product)) {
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
        if (rule38Priority(product)) {
            problems.add("PRODUC_38");
        }
        if (rule39Attempts(product)) {
            problems.add("PRODUC_39");
        }
        if (rule40RatePercent(product)) {
            problems.add("PRODUC_40");
        }
        if (rule41Amount(product)) {
            problems.add("PRODUC_41");
        }
        if (rule42Score(product)) {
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
        if (rule46Priority(product)) {
            problems.add("PRODUC_46");
        }
        if (rule47Attempts(product)) {
            problems.add("PRODUC_47");
        }
        if (rule48RatePercent(product)) {
            problems.add("PRODUC_48");
        }
        if (rule49Amount(product)) {
            problems.add("PRODUC_49");
        }
        if (rule50Score(product)) {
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
        if (rule54Priority(product)) {
            problems.add("PRODUC_54");
        }
        if (rule55Attempts(product)) {
            problems.add("PRODUC_55");
        }
        if (rule56RatePercent(product)) {
            problems.add("PRODUC_56");
        }
        if (rule57Amount(product)) {
            problems.add("PRODUC_57");
        }
        if (rule58Score(product)) {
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
        if (rule62Priority(product)) {
            problems.add("PRODUC_62");
        }
        if (rule63Attempts(product)) {
            problems.add("PRODUC_63");
        }
        if (rule64RatePercent(product)) {
            problems.add("PRODUC_64");
        }
        if (rule65Amount(product)) {
            problems.add("PRODUC_65");
        }
        if (rule66Score(product)) {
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
        if (rule70Priority(product)) {
            problems.add("PRODUC_70");
        }
        if (rule71Attempts(product)) {
            problems.add("PRODUC_71");
        }
        if (rule72RatePercent(product)) {
            problems.add("PRODUC_72");
        }
        if (rule73Amount(product)) {
            problems.add("PRODUC_73");
        }
        if (rule74Score(product)) {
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
        if (rule78Priority(product)) {
            problems.add("PRODUC_78");
        }
        if (rule79Attempts(product)) {
            problems.add("PRODUC_79");
        }
        if (rule80RatePercent(product)) {
            problems.add("PRODUC_80");
        }
        if (rule81Amount(product)) {
            problems.add("PRODUC_81");
        }
        if (rule82Score(product)) {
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
        if (rule86Priority(product)) {
            problems.add("PRODUC_86");
        }
        if (rule87Attempts(product)) {
            problems.add("PRODUC_87");
        }
        if (rule88RatePercent(product)) {
            problems.add("PRODUC_88");
        }
        if (rule89Amount(product)) {
            problems.add("PRODUC_89");
        }
        if (rule90Score(product)) {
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
        if (rule94Priority(product)) {
            problems.add("PRODUC_94");
        }
        if (rule95Attempts(product)) {
            problems.add("PRODUC_95");
        }
        if (rule96RatePercent(product)) {
            problems.add("PRODUC_96");
        }
        if (rule97Amount(product)) {
            problems.add("PRODUC_97");
        }
        return problems;
    }

    /** PRODUC_01: amount < 25000. */
    boolean rule1Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRODUC_02: score > 26. */
    boolean rule2Score(Product product) {
        return product.getScore() > 26;
    }

    /** PRODUC_03: limitAmount > 5000. */
    boolean rule3LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRODUC_04: feeAmount >= 25000. */
    boolean rule4FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PRODUC_05: term >= 9. */
    boolean rule5Term(Product product) {
        return product.getTerm() >= 9;
    }

    /** PRODUC_06: priority >= 5. */
    boolean rule6Priority(Product product) {
        return product.getPriority() >= 5;
    }

    /** PRODUC_07: attempts > 28. */
    boolean rule7Attempts(Product product) {
        return product.getAttempts() > 28;
    }

    /** PRODUC_08: ratePercent > 21.85. */
    boolean rule8RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("21.85")) > 0;
    }

    /** PRODUC_09: amount >= 500. */
    boolean rule9Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRODUC_10: score >= 22. */
    boolean rule10Score(Product product) {
        return product.getScore() >= 22;
    }

    /** PRODUC_11: limitAmount > 5000. */
    boolean rule11LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRODUC_12: feeAmount > 500. */
    boolean rule12FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PRODUC_13: term > 6. */
    boolean rule13Term(Product product) {
        return product.getTerm() > 6;
    }

    /** PRODUC_14: priority >= 14. */
    boolean rule14Priority(Product product) {
        return product.getPriority() >= 14;
    }

    /** PRODUC_15: attempts < 27. */
    boolean rule15Attempts(Product product) {
        return product.getAttempts() < 27;
    }

    /** PRODUC_16: ratePercent < 4.38. */
    boolean rule16RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("4.38")) < 0;
    }

    /** PRODUC_17: amount > 1000. */
    boolean rule17Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRODUC_18: score >= 15. */
    boolean rule18Score(Product product) {
        return product.getScore() >= 15;
    }

    /** PRODUC_19: limitAmount > 1000. */
    boolean rule19LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRODUC_20: feeAmount > 10000. */
    boolean rule20FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PRODUC_21: term < 4. */
    boolean rule21Term(Product product) {
        return product.getTerm() < 4;
    }

    /** PRODUC_22: priority > 31. */
    boolean rule22Priority(Product product) {
        return product.getPriority() > 31;
    }

    /** PRODUC_23: attempts < 10. */
    boolean rule23Attempts(Product product) {
        return product.getAttempts() < 10;
    }

    /** PRODUC_24: ratePercent > 19.42. */
    boolean rule24RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("19.42")) > 0;
    }

    /** PRODUC_25: amount >= 10000. */
    boolean rule25Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRODUC_26: score < 15. */
    boolean rule26Score(Product product) {
        return product.getScore() < 15;
    }

    /** PRODUC_27: limitAmount > 1000. */
    boolean rule27LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRODUC_28: feeAmount < 25000. */
    boolean rule28FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRODUC_29: term > 11. */
    boolean rule29Term(Product product) {
        return product.getTerm() > 11;
    }

    /** PRODUC_30: priority >= 2. */
    boolean rule30Priority(Product product) {
        return product.getPriority() >= 2;
    }

    /** PRODUC_31: attempts < 28. */
    boolean rule31Attempts(Product product) {
        return product.getAttempts() < 28;
    }

    /** PRODUC_32: ratePercent < 17.49. */
    boolean rule32RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("17.49")) < 0;
    }

    /** PRODUC_33: amount >= 5000. */
    boolean rule33Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PRODUC_34: score >= 18. */
    boolean rule34Score(Product product) {
        return product.getScore() >= 18;
    }

    /** PRODUC_35: limitAmount > 2500. */
    boolean rule35LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRODUC_36: feeAmount > 1000. */
    boolean rule36FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRODUC_37: term < 36. */
    boolean rule37Term(Product product) {
        return product.getTerm() < 36;
    }

    /** PRODUC_38: priority < 11. */
    boolean rule38Priority(Product product) {
        return product.getPriority() < 11;
    }

    /** PRODUC_39: attempts >= 34. */
    boolean rule39Attempts(Product product) {
        return product.getAttempts() >= 34;
    }

    /** PRODUC_40: ratePercent < 14.51. */
    boolean rule40RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("14.51")) < 0;
    }

    /** PRODUC_41: amount < 2500. */
    boolean rule41Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PRODUC_42: score >= 18. */
    boolean rule42Score(Product product) {
        return product.getScore() >= 18;
    }

    /** PRODUC_43: limitAmount < 2500. */
    boolean rule43LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PRODUC_44: feeAmount < 250. */
    boolean rule44FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRODUC_45: term >= 9. */
    boolean rule45Term(Product product) {
        return product.getTerm() >= 9;
    }

    /** PRODUC_46: priority > 21. */
    boolean rule46Priority(Product product) {
        return product.getPriority() > 21;
    }

    /** PRODUC_47: attempts < 12. */
    boolean rule47Attempts(Product product) {
        return product.getAttempts() < 12;
    }

    /** PRODUC_48: ratePercent > 9.97. */
    boolean rule48RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("9.97")) > 0;
    }

    /** PRODUC_49: amount >= 25000. */
    boolean rule49Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PRODUC_50: score >= 11. */
    boolean rule50Score(Product product) {
        return product.getScore() >= 11;
    }

    /** PRODUC_51: limitAmount < 500. */
    boolean rule51LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRODUC_52: feeAmount > 250. */
    boolean rule52FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PRODUC_53: term >= 7. */
    boolean rule53Term(Product product) {
        return product.getTerm() >= 7;
    }

    /** PRODUC_54: priority > 36. */
    boolean rule54Priority(Product product) {
        return product.getPriority() > 36;
    }

    /** PRODUC_55: attempts >= 30. */
    boolean rule55Attempts(Product product) {
        return product.getAttempts() >= 30;
    }

    /** PRODUC_56: ratePercent < 17.39. */
    boolean rule56RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("17.39")) < 0;
    }

    /** PRODUC_57: amount >= 25000. */
    boolean rule57Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PRODUC_58: score > 2. */
    boolean rule58Score(Product product) {
        return product.getScore() > 2;
    }

    /** PRODUC_59: limitAmount >= 500. */
    boolean rule59LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRODUC_60: feeAmount >= 2500. */
    boolean rule60FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PRODUC_61: term >= 39. */
    boolean rule61Term(Product product) {
        return product.getTerm() >= 39;
    }

    /** PRODUC_62: priority >= 34. */
    boolean rule62Priority(Product product) {
        return product.getPriority() >= 34;
    }

    /** PRODUC_63: attempts >= 14. */
    boolean rule63Attempts(Product product) {
        return product.getAttempts() >= 14;
    }

    /** PRODUC_64: ratePercent > 17.77. */
    boolean rule64RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("17.77")) > 0;
    }

    /** PRODUC_65: amount > 5000. */
    boolean rule65Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRODUC_66: score < 38. */
    boolean rule66Score(Product product) {
        return product.getScore() < 38;
    }

    /** PRODUC_67: limitAmount >= 2500. */
    boolean rule67LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PRODUC_68: feeAmount >= 5000. */
    boolean rule68FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PRODUC_69: term < 8. */
    boolean rule69Term(Product product) {
        return product.getTerm() < 8;
    }

    /** PRODUC_70: priority >= 26. */
    boolean rule70Priority(Product product) {
        return product.getPriority() >= 26;
    }

    /** PRODUC_71: attempts < 33. */
    boolean rule71Attempts(Product product) {
        return product.getAttempts() < 33;
    }

    /** PRODUC_72: ratePercent >= 4.66. */
    boolean rule72RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("4.66")) >= 0;
    }

    /** PRODUC_73: amount < 500. */
    boolean rule73Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRODUC_74: score > 19. */
    boolean rule74Score(Product product) {
        return product.getScore() > 19;
    }

    /** PRODUC_75: limitAmount > 25000. */
    boolean rule75LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PRODUC_76: feeAmount >= 1000. */
    boolean rule76FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PRODUC_77: term > 18. */
    boolean rule77Term(Product product) {
        return product.getTerm() > 18;
    }

    /** PRODUC_78: priority < 5. */
    boolean rule78Priority(Product product) {
        return product.getPriority() < 5;
    }

    /** PRODUC_79: attempts > 21. */
    boolean rule79Attempts(Product product) {
        return product.getAttempts() > 21;
    }

    /** PRODUC_80: ratePercent > 3.52. */
    boolean rule80RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("3.52")) > 0;
    }

    /** PRODUC_81: amount >= 500. */
    boolean rule81Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRODUC_82: score >= 9. */
    boolean rule82Score(Product product) {
        return product.getScore() >= 9;
    }

    /** PRODUC_83: limitAmount < 250. */
    boolean rule83LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRODUC_84: feeAmount < 1000. */
    boolean rule84FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRODUC_85: term < 25. */
    boolean rule85Term(Product product) {
        return product.getTerm() < 25;
    }

    /** PRODUC_86: priority > 38. */
    boolean rule86Priority(Product product) {
        return product.getPriority() > 38;
    }

    /** PRODUC_87: attempts < 16. */
    boolean rule87Attempts(Product product) {
        return product.getAttempts() < 16;
    }

    /** PRODUC_88: ratePercent >= 22.3. */
    boolean rule88RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("22.3")) >= 0;
    }

    /** PRODUC_89: amount > 1000. */
    boolean rule89Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRODUC_90: score < 5. */
    boolean rule90Score(Product product) {
        return product.getScore() < 5;
    }

    /** PRODUC_91: limitAmount < 25000. */
    boolean rule91LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRODUC_92: feeAmount < 25000. */
    boolean rule92FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRODUC_93: term > 10. */
    boolean rule93Term(Product product) {
        return product.getTerm() > 10;
    }

    /** PRODUC_94: priority >= 31. */
    boolean rule94Priority(Product product) {
        return product.getPriority() >= 31;
    }

    /** PRODUC_95: attempts < 5. */
    boolean rule95Attempts(Product product) {
        return product.getAttempts() < 5;
    }

    /** PRODUC_96: ratePercent < 24.12. */
    boolean rule96RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("24.12")) < 0;
    }

    /** PRODUC_97: amount >= 1000. */
    boolean rule97Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }
}

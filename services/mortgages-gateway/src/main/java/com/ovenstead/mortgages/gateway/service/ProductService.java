package com.ovenstead.mortgages.gateway.service;

import com.ovenstead.mortgages.gateway.domain.Product;
import com.ovenstead.mortgages.gateway.repository.ProductRepository;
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
        if (rule1Term(product)) {
            problems.add("PRODUC_01");
        }
        if (rule2Priority(product)) {
            problems.add("PRODUC_02");
        }
        if (rule3Amount(product)) {
            problems.add("PRODUC_03");
        }
        if (rule4Score(product)) {
            problems.add("PRODUC_04");
        }
        if (rule5Attempts(product)) {
            problems.add("PRODUC_05");
        }
        if (rule6RatePercent(product)) {
            problems.add("PRODUC_06");
        }
        if (rule7FeeAmount(product)) {
            problems.add("PRODUC_07");
        }
        if (rule8LimitAmount(product)) {
            problems.add("PRODUC_08");
        }
        if (rule9Term(product)) {
            problems.add("PRODUC_09");
        }
        if (rule10Priority(product)) {
            problems.add("PRODUC_10");
        }
        if (rule11Amount(product)) {
            problems.add("PRODUC_11");
        }
        if (rule12Score(product)) {
            problems.add("PRODUC_12");
        }
        if (rule13Attempts(product)) {
            problems.add("PRODUC_13");
        }
        if (rule14RatePercent(product)) {
            problems.add("PRODUC_14");
        }
        if (rule15FeeAmount(product)) {
            problems.add("PRODUC_15");
        }
        if (rule16LimitAmount(product)) {
            problems.add("PRODUC_16");
        }
        if (rule17Term(product)) {
            problems.add("PRODUC_17");
        }
        if (rule18Priority(product)) {
            problems.add("PRODUC_18");
        }
        if (rule19Amount(product)) {
            problems.add("PRODUC_19");
        }
        if (rule20Score(product)) {
            problems.add("PRODUC_20");
        }
        if (rule21Attempts(product)) {
            problems.add("PRODUC_21");
        }
        if (rule22RatePercent(product)) {
            problems.add("PRODUC_22");
        }
        if (rule23FeeAmount(product)) {
            problems.add("PRODUC_23");
        }
        if (rule24LimitAmount(product)) {
            problems.add("PRODUC_24");
        }
        if (rule25Term(product)) {
            problems.add("PRODUC_25");
        }
        if (rule26Priority(product)) {
            problems.add("PRODUC_26");
        }
        if (rule27Amount(product)) {
            problems.add("PRODUC_27");
        }
        if (rule28Score(product)) {
            problems.add("PRODUC_28");
        }
        if (rule29Attempts(product)) {
            problems.add("PRODUC_29");
        }
        if (rule30RatePercent(product)) {
            problems.add("PRODUC_30");
        }
        if (rule31FeeAmount(product)) {
            problems.add("PRODUC_31");
        }
        if (rule32LimitAmount(product)) {
            problems.add("PRODUC_32");
        }
        if (rule33Term(product)) {
            problems.add("PRODUC_33");
        }
        if (rule34Priority(product)) {
            problems.add("PRODUC_34");
        }
        if (rule35Amount(product)) {
            problems.add("PRODUC_35");
        }
        if (rule36Score(product)) {
            problems.add("PRODUC_36");
        }
        if (rule37Attempts(product)) {
            problems.add("PRODUC_37");
        }
        if (rule38RatePercent(product)) {
            problems.add("PRODUC_38");
        }
        if (rule39FeeAmount(product)) {
            problems.add("PRODUC_39");
        }
        if (rule40LimitAmount(product)) {
            problems.add("PRODUC_40");
        }
        if (rule41Term(product)) {
            problems.add("PRODUC_41");
        }
        if (rule42Priority(product)) {
            problems.add("PRODUC_42");
        }
        if (rule43Amount(product)) {
            problems.add("PRODUC_43");
        }
        if (rule44Score(product)) {
            problems.add("PRODUC_44");
        }
        if (rule45Attempts(product)) {
            problems.add("PRODUC_45");
        }
        if (rule46RatePercent(product)) {
            problems.add("PRODUC_46");
        }
        if (rule47FeeAmount(product)) {
            problems.add("PRODUC_47");
        }
        if (rule48LimitAmount(product)) {
            problems.add("PRODUC_48");
        }
        if (rule49Term(product)) {
            problems.add("PRODUC_49");
        }
        if (rule50Priority(product)) {
            problems.add("PRODUC_50");
        }
        if (rule51Amount(product)) {
            problems.add("PRODUC_51");
        }
        if (rule52Score(product)) {
            problems.add("PRODUC_52");
        }
        if (rule53Attempts(product)) {
            problems.add("PRODUC_53");
        }
        if (rule54RatePercent(product)) {
            problems.add("PRODUC_54");
        }
        if (rule55FeeAmount(product)) {
            problems.add("PRODUC_55");
        }
        if (rule56LimitAmount(product)) {
            problems.add("PRODUC_56");
        }
        if (rule57Term(product)) {
            problems.add("PRODUC_57");
        }
        if (rule58Priority(product)) {
            problems.add("PRODUC_58");
        }
        if (rule59Amount(product)) {
            problems.add("PRODUC_59");
        }
        if (rule60Score(product)) {
            problems.add("PRODUC_60");
        }
        if (rule61Attempts(product)) {
            problems.add("PRODUC_61");
        }
        if (rule62RatePercent(product)) {
            problems.add("PRODUC_62");
        }
        if (rule63FeeAmount(product)) {
            problems.add("PRODUC_63");
        }
        if (rule64LimitAmount(product)) {
            problems.add("PRODUC_64");
        }
        if (rule65Term(product)) {
            problems.add("PRODUC_65");
        }
        if (rule66Priority(product)) {
            problems.add("PRODUC_66");
        }
        if (rule67Amount(product)) {
            problems.add("PRODUC_67");
        }
        if (rule68Score(product)) {
            problems.add("PRODUC_68");
        }
        if (rule69Attempts(product)) {
            problems.add("PRODUC_69");
        }
        if (rule70RatePercent(product)) {
            problems.add("PRODUC_70");
        }
        if (rule71FeeAmount(product)) {
            problems.add("PRODUC_71");
        }
        if (rule72LimitAmount(product)) {
            problems.add("PRODUC_72");
        }
        if (rule73Term(product)) {
            problems.add("PRODUC_73");
        }
        if (rule74Priority(product)) {
            problems.add("PRODUC_74");
        }
        if (rule75Amount(product)) {
            problems.add("PRODUC_75");
        }
        if (rule76Score(product)) {
            problems.add("PRODUC_76");
        }
        if (rule77Attempts(product)) {
            problems.add("PRODUC_77");
        }
        if (rule78RatePercent(product)) {
            problems.add("PRODUC_78");
        }
        if (rule79FeeAmount(product)) {
            problems.add("PRODUC_79");
        }
        if (rule80LimitAmount(product)) {
            problems.add("PRODUC_80");
        }
        if (rule81Term(product)) {
            problems.add("PRODUC_81");
        }
        if (rule82Priority(product)) {
            problems.add("PRODUC_82");
        }
        if (rule83Amount(product)) {
            problems.add("PRODUC_83");
        }
        if (rule84Score(product)) {
            problems.add("PRODUC_84");
        }
        if (rule85Attempts(product)) {
            problems.add("PRODUC_85");
        }
        if (rule86RatePercent(product)) {
            problems.add("PRODUC_86");
        }
        if (rule87FeeAmount(product)) {
            problems.add("PRODUC_87");
        }
        if (rule88LimitAmount(product)) {
            problems.add("PRODUC_88");
        }
        if (rule89Term(product)) {
            problems.add("PRODUC_89");
        }
        if (rule90Priority(product)) {
            problems.add("PRODUC_90");
        }
        if (rule91Amount(product)) {
            problems.add("PRODUC_91");
        }
        if (rule92Score(product)) {
            problems.add("PRODUC_92");
        }
        if (rule93Attempts(product)) {
            problems.add("PRODUC_93");
        }
        if (rule94RatePercent(product)) {
            problems.add("PRODUC_94");
        }
        if (rule95FeeAmount(product)) {
            problems.add("PRODUC_95");
        }
        if (rule96LimitAmount(product)) {
            problems.add("PRODUC_96");
        }
        if (rule97Term(product)) {
            problems.add("PRODUC_97");
        }
        return problems;
    }

    /** PRODUC_01: term >= 12. */
    boolean rule1Term(Product product) {
        return product.getTerm() >= 12;
    }

    /** PRODUC_02: priority >= 34. */
    boolean rule2Priority(Product product) {
        return product.getPriority() >= 34;
    }

    /** PRODUC_03: amount >= 10000. */
    boolean rule3Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRODUC_04: score < 4. */
    boolean rule4Score(Product product) {
        return product.getScore() < 4;
    }

    /** PRODUC_05: attempts > 31. */
    boolean rule5Attempts(Product product) {
        return product.getAttempts() > 31;
    }

    /** PRODUC_06: ratePercent < 29.77. */
    boolean rule6RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("29.77")) < 0;
    }

    /** PRODUC_07: feeAmount >= 10000. */
    boolean rule7FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRODUC_08: limitAmount > 2500. */
    boolean rule8LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRODUC_09: term < 22. */
    boolean rule9Term(Product product) {
        return product.getTerm() < 22;
    }

    /** PRODUC_10: priority > 9. */
    boolean rule10Priority(Product product) {
        return product.getPriority() > 9;
    }

    /** PRODUC_11: amount >= 1000. */
    boolean rule11Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PRODUC_12: score >= 38. */
    boolean rule12Score(Product product) {
        return product.getScore() >= 38;
    }

    /** PRODUC_13: attempts < 21. */
    boolean rule13Attempts(Product product) {
        return product.getAttempts() < 21;
    }

    /** PRODUC_14: ratePercent > 3.88. */
    boolean rule14RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("3.88")) > 0;
    }

    /** PRODUC_15: feeAmount > 10000. */
    boolean rule15FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PRODUC_16: limitAmount > 2500. */
    boolean rule16LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRODUC_17: term > 5. */
    boolean rule17Term(Product product) {
        return product.getTerm() > 5;
    }

    /** PRODUC_18: priority >= 15. */
    boolean rule18Priority(Product product) {
        return product.getPriority() >= 15;
    }

    /** PRODUC_19: amount > 250. */
    boolean rule19Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PRODUC_20: score >= 9. */
    boolean rule20Score(Product product) {
        return product.getScore() >= 9;
    }

    /** PRODUC_21: attempts > 23. */
    boolean rule21Attempts(Product product) {
        return product.getAttempts() > 23;
    }

    /** PRODUC_22: ratePercent > 23.57. */
    boolean rule22RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("23.57")) > 0;
    }

    /** PRODUC_23: feeAmount < 5000. */
    boolean rule23FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PRODUC_24: limitAmount < 5000. */
    boolean rule24LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PRODUC_25: term < 32. */
    boolean rule25Term(Product product) {
        return product.getTerm() < 32;
    }

    /** PRODUC_26: priority < 38. */
    boolean rule26Priority(Product product) {
        return product.getPriority() < 38;
    }

    /** PRODUC_27: amount >= 500. */
    boolean rule27Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRODUC_28: score >= 12. */
    boolean rule28Score(Product product) {
        return product.getScore() >= 12;
    }

    /** PRODUC_29: attempts >= 30. */
    boolean rule29Attempts(Product product) {
        return product.getAttempts() >= 30;
    }

    /** PRODUC_30: ratePercent >= 18.71. */
    boolean rule30RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("18.71")) >= 0;
    }

    /** PRODUC_31: feeAmount > 250. */
    boolean rule31FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PRODUC_32: limitAmount >= 5000. */
    boolean rule32LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PRODUC_33: term > 13. */
    boolean rule33Term(Product product) {
        return product.getTerm() > 13;
    }

    /** PRODUC_34: priority < 32. */
    boolean rule34Priority(Product product) {
        return product.getPriority() < 32;
    }

    /** PRODUC_35: amount >= 25000. */
    boolean rule35Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PRODUC_36: score > 26. */
    boolean rule36Score(Product product) {
        return product.getScore() > 26;
    }

    /** PRODUC_37: attempts < 18. */
    boolean rule37Attempts(Product product) {
        return product.getAttempts() < 18;
    }

    /** PRODUC_38: ratePercent >= 1.0. */
    boolean rule38RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("1.0")) >= 0;
    }

    /** PRODUC_39: feeAmount > 5000. */
    boolean rule39FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRODUC_40: limitAmount >= 10000. */
    boolean rule40LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRODUC_41: term > 11. */
    boolean rule41Term(Product product) {
        return product.getTerm() > 11;
    }

    /** PRODUC_42: priority > 10. */
    boolean rule42Priority(Product product) {
        return product.getPriority() > 10;
    }

    /** PRODUC_43: amount >= 5000. */
    boolean rule43Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PRODUC_44: score > 34. */
    boolean rule44Score(Product product) {
        return product.getScore() > 34;
    }

    /** PRODUC_45: attempts >= 7. */
    boolean rule45Attempts(Product product) {
        return product.getAttempts() >= 7;
    }

    /** PRODUC_46: ratePercent >= 23.46. */
    boolean rule46RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("23.46")) >= 0;
    }

    /** PRODUC_47: feeAmount > 5000. */
    boolean rule47FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRODUC_48: limitAmount < 25000. */
    boolean rule48LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRODUC_49: term < 27. */
    boolean rule49Term(Product product) {
        return product.getTerm() < 27;
    }

    /** PRODUC_50: priority < 2. */
    boolean rule50Priority(Product product) {
        return product.getPriority() < 2;
    }

    /** PRODUC_51: amount < 5000. */
    boolean rule51Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PRODUC_52: score >= 35. */
    boolean rule52Score(Product product) {
        return product.getScore() >= 35;
    }

    /** PRODUC_53: attempts >= 28. */
    boolean rule53Attempts(Product product) {
        return product.getAttempts() >= 28;
    }

    /** PRODUC_54: ratePercent < 18.78. */
    boolean rule54RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("18.78")) < 0;
    }

    /** PRODUC_55: feeAmount < 5000. */
    boolean rule55FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PRODUC_56: limitAmount >= 5000. */
    boolean rule56LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PRODUC_57: term > 15. */
    boolean rule57Term(Product product) {
        return product.getTerm() > 15;
    }

    /** PRODUC_58: priority >= 29. */
    boolean rule58Priority(Product product) {
        return product.getPriority() >= 29;
    }

    /** PRODUC_59: amount < 250. */
    boolean rule59Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRODUC_60: score >= 23. */
    boolean rule60Score(Product product) {
        return product.getScore() >= 23;
    }

    /** PRODUC_61: attempts > 15. */
    boolean rule61Attempts(Product product) {
        return product.getAttempts() > 15;
    }

    /** PRODUC_62: ratePercent >= 9.49. */
    boolean rule62RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("9.49")) >= 0;
    }

    /** PRODUC_63: feeAmount > 5000. */
    boolean rule63FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRODUC_64: limitAmount >= 10000. */
    boolean rule64LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRODUC_65: term > 10. */
    boolean rule65Term(Product product) {
        return product.getTerm() > 10;
    }

    /** PRODUC_66: priority < 21. */
    boolean rule66Priority(Product product) {
        return product.getPriority() < 21;
    }

    /** PRODUC_67: amount >= 25000. */
    boolean rule67Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PRODUC_68: score > 9. */
    boolean rule68Score(Product product) {
        return product.getScore() > 9;
    }

    /** PRODUC_69: attempts > 36. */
    boolean rule69Attempts(Product product) {
        return product.getAttempts() > 36;
    }

    /** PRODUC_70: ratePercent > 15.8. */
    boolean rule70RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("15.8")) > 0;
    }

    /** PRODUC_71: feeAmount >= 2500. */
    boolean rule71FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PRODUC_72: limitAmount < 500. */
    boolean rule72LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRODUC_73: term >= 27. */
    boolean rule73Term(Product product) {
        return product.getTerm() >= 27;
    }

    /** PRODUC_74: priority < 12. */
    boolean rule74Priority(Product product) {
        return product.getPriority() < 12;
    }

    /** PRODUC_75: amount > 2500. */
    boolean rule75Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRODUC_76: score >= 34. */
    boolean rule76Score(Product product) {
        return product.getScore() >= 34;
    }

    /** PRODUC_77: attempts >= 14. */
    boolean rule77Attempts(Product product) {
        return product.getAttempts() >= 14;
    }

    /** PRODUC_78: ratePercent >= 19.98. */
    boolean rule78RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("19.98")) >= 0;
    }

    /** PRODUC_79: feeAmount > 25000. */
    boolean rule79FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PRODUC_80: limitAmount >= 2500. */
    boolean rule80LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PRODUC_81: term < 7. */
    boolean rule81Term(Product product) {
        return product.getTerm() < 7;
    }

    /** PRODUC_82: priority > 4. */
    boolean rule82Priority(Product product) {
        return product.getPriority() > 4;
    }

    /** PRODUC_83: amount > 5000. */
    boolean rule83Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRODUC_84: score > 37. */
    boolean rule84Score(Product product) {
        return product.getScore() > 37;
    }

    /** PRODUC_85: attempts >= 17. */
    boolean rule85Attempts(Product product) {
        return product.getAttempts() >= 17;
    }

    /** PRODUC_86: ratePercent >= 5.48. */
    boolean rule86RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("5.48")) >= 0;
    }

    /** PRODUC_87: feeAmount > 5000. */
    boolean rule87FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRODUC_88: limitAmount > 1000. */
    boolean rule88LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRODUC_89: term < 20. */
    boolean rule89Term(Product product) {
        return product.getTerm() < 20;
    }

    /** PRODUC_90: priority < 38. */
    boolean rule90Priority(Product product) {
        return product.getPriority() < 38;
    }

    /** PRODUC_91: amount >= 25000. */
    boolean rule91Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PRODUC_92: score > 38. */
    boolean rule92Score(Product product) {
        return product.getScore() > 38;
    }

    /** PRODUC_93: attempts < 20. */
    boolean rule93Attempts(Product product) {
        return product.getAttempts() < 20;
    }

    /** PRODUC_94: ratePercent < 11.55. */
    boolean rule94RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("11.55")) < 0;
    }

    /** PRODUC_95: feeAmount > 2500. */
    boolean rule95FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRODUC_96: limitAmount < 2500. */
    boolean rule96LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PRODUC_97: term > 31. */
    boolean rule97Term(Product product) {
        return product.getTerm() > 31;
    }
}

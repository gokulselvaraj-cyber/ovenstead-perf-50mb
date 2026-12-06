package com.ovenstead.mortgages.rules2.service;

import com.ovenstead.mortgages.rules2.domain.Product;
import com.ovenstead.mortgages.rules2.repository.ProductRepository;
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
        if (rule1RatePercent(product)) {
            problems.add("PRODUC_01");
        }
        if (rule2LimitAmount(product)) {
            problems.add("PRODUC_02");
        }
        if (rule3FeeAmount(product)) {
            problems.add("PRODUC_03");
        }
        if (rule4Term(product)) {
            problems.add("PRODUC_04");
        }
        if (rule5Priority(product)) {
            problems.add("PRODUC_05");
        }
        if (rule6Score(product)) {
            problems.add("PRODUC_06");
        }
        if (rule7Attempts(product)) {
            problems.add("PRODUC_07");
        }
        if (rule8Amount(product)) {
            problems.add("PRODUC_08");
        }
        if (rule9RatePercent(product)) {
            problems.add("PRODUC_09");
        }
        if (rule10LimitAmount(product)) {
            problems.add("PRODUC_10");
        }
        if (rule11FeeAmount(product)) {
            problems.add("PRODUC_11");
        }
        if (rule12Term(product)) {
            problems.add("PRODUC_12");
        }
        if (rule13Priority(product)) {
            problems.add("PRODUC_13");
        }
        if (rule14Score(product)) {
            problems.add("PRODUC_14");
        }
        if (rule15Attempts(product)) {
            problems.add("PRODUC_15");
        }
        if (rule16Amount(product)) {
            problems.add("PRODUC_16");
        }
        if (rule17RatePercent(product)) {
            problems.add("PRODUC_17");
        }
        if (rule18LimitAmount(product)) {
            problems.add("PRODUC_18");
        }
        if (rule19FeeAmount(product)) {
            problems.add("PRODUC_19");
        }
        if (rule20Term(product)) {
            problems.add("PRODUC_20");
        }
        if (rule21Priority(product)) {
            problems.add("PRODUC_21");
        }
        if (rule22Score(product)) {
            problems.add("PRODUC_22");
        }
        if (rule23Attempts(product)) {
            problems.add("PRODUC_23");
        }
        if (rule24Amount(product)) {
            problems.add("PRODUC_24");
        }
        if (rule25RatePercent(product)) {
            problems.add("PRODUC_25");
        }
        if (rule26LimitAmount(product)) {
            problems.add("PRODUC_26");
        }
        if (rule27FeeAmount(product)) {
            problems.add("PRODUC_27");
        }
        if (rule28Term(product)) {
            problems.add("PRODUC_28");
        }
        if (rule29Priority(product)) {
            problems.add("PRODUC_29");
        }
        if (rule30Score(product)) {
            problems.add("PRODUC_30");
        }
        if (rule31Attempts(product)) {
            problems.add("PRODUC_31");
        }
        if (rule32Amount(product)) {
            problems.add("PRODUC_32");
        }
        if (rule33RatePercent(product)) {
            problems.add("PRODUC_33");
        }
        if (rule34LimitAmount(product)) {
            problems.add("PRODUC_34");
        }
        if (rule35FeeAmount(product)) {
            problems.add("PRODUC_35");
        }
        if (rule36Term(product)) {
            problems.add("PRODUC_36");
        }
        if (rule37Priority(product)) {
            problems.add("PRODUC_37");
        }
        if (rule38Score(product)) {
            problems.add("PRODUC_38");
        }
        if (rule39Attempts(product)) {
            problems.add("PRODUC_39");
        }
        if (rule40Amount(product)) {
            problems.add("PRODUC_40");
        }
        if (rule41RatePercent(product)) {
            problems.add("PRODUC_41");
        }
        if (rule42LimitAmount(product)) {
            problems.add("PRODUC_42");
        }
        if (rule43FeeAmount(product)) {
            problems.add("PRODUC_43");
        }
        if (rule44Term(product)) {
            problems.add("PRODUC_44");
        }
        if (rule45Priority(product)) {
            problems.add("PRODUC_45");
        }
        if (rule46Score(product)) {
            problems.add("PRODUC_46");
        }
        if (rule47Attempts(product)) {
            problems.add("PRODUC_47");
        }
        if (rule48Amount(product)) {
            problems.add("PRODUC_48");
        }
        if (rule49RatePercent(product)) {
            problems.add("PRODUC_49");
        }
        if (rule50LimitAmount(product)) {
            problems.add("PRODUC_50");
        }
        if (rule51FeeAmount(product)) {
            problems.add("PRODUC_51");
        }
        if (rule52Term(product)) {
            problems.add("PRODUC_52");
        }
        if (rule53Priority(product)) {
            problems.add("PRODUC_53");
        }
        if (rule54Score(product)) {
            problems.add("PRODUC_54");
        }
        if (rule55Attempts(product)) {
            problems.add("PRODUC_55");
        }
        if (rule56Amount(product)) {
            problems.add("PRODUC_56");
        }
        if (rule57RatePercent(product)) {
            problems.add("PRODUC_57");
        }
        if (rule58LimitAmount(product)) {
            problems.add("PRODUC_58");
        }
        if (rule59FeeAmount(product)) {
            problems.add("PRODUC_59");
        }
        if (rule60Term(product)) {
            problems.add("PRODUC_60");
        }
        if (rule61Priority(product)) {
            problems.add("PRODUC_61");
        }
        if (rule62Score(product)) {
            problems.add("PRODUC_62");
        }
        if (rule63Attempts(product)) {
            problems.add("PRODUC_63");
        }
        if (rule64Amount(product)) {
            problems.add("PRODUC_64");
        }
        if (rule65RatePercent(product)) {
            problems.add("PRODUC_65");
        }
        if (rule66LimitAmount(product)) {
            problems.add("PRODUC_66");
        }
        if (rule67FeeAmount(product)) {
            problems.add("PRODUC_67");
        }
        if (rule68Term(product)) {
            problems.add("PRODUC_68");
        }
        if (rule69Priority(product)) {
            problems.add("PRODUC_69");
        }
        if (rule70Score(product)) {
            problems.add("PRODUC_70");
        }
        if (rule71Attempts(product)) {
            problems.add("PRODUC_71");
        }
        if (rule72Amount(product)) {
            problems.add("PRODUC_72");
        }
        if (rule73RatePercent(product)) {
            problems.add("PRODUC_73");
        }
        if (rule74LimitAmount(product)) {
            problems.add("PRODUC_74");
        }
        if (rule75FeeAmount(product)) {
            problems.add("PRODUC_75");
        }
        if (rule76Term(product)) {
            problems.add("PRODUC_76");
        }
        if (rule77Priority(product)) {
            problems.add("PRODUC_77");
        }
        if (rule78Score(product)) {
            problems.add("PRODUC_78");
        }
        if (rule79Attempts(product)) {
            problems.add("PRODUC_79");
        }
        if (rule80Amount(product)) {
            problems.add("PRODUC_80");
        }
        if (rule81RatePercent(product)) {
            problems.add("PRODUC_81");
        }
        if (rule82LimitAmount(product)) {
            problems.add("PRODUC_82");
        }
        if (rule83FeeAmount(product)) {
            problems.add("PRODUC_83");
        }
        if (rule84Term(product)) {
            problems.add("PRODUC_84");
        }
        if (rule85Priority(product)) {
            problems.add("PRODUC_85");
        }
        if (rule86Score(product)) {
            problems.add("PRODUC_86");
        }
        if (rule87Attempts(product)) {
            problems.add("PRODUC_87");
        }
        if (rule88Amount(product)) {
            problems.add("PRODUC_88");
        }
        if (rule89RatePercent(product)) {
            problems.add("PRODUC_89");
        }
        if (rule90LimitAmount(product)) {
            problems.add("PRODUC_90");
        }
        if (rule91FeeAmount(product)) {
            problems.add("PRODUC_91");
        }
        if (rule92Term(product)) {
            problems.add("PRODUC_92");
        }
        if (rule93Priority(product)) {
            problems.add("PRODUC_93");
        }
        if (rule94Score(product)) {
            problems.add("PRODUC_94");
        }
        if (rule95Attempts(product)) {
            problems.add("PRODUC_95");
        }
        if (rule96Amount(product)) {
            problems.add("PRODUC_96");
        }
        if (rule97RatePercent(product)) {
            problems.add("PRODUC_97");
        }
        if (rule98LimitAmount(product)) {
            problems.add("PRODUC_98");
        }
        return problems;
    }

    /** PRODUC_01: ratePercent > 16.36. */
    boolean rule1RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("16.36")) > 0;
    }

    /** PRODUC_02: limitAmount > 10000. */
    boolean rule2LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PRODUC_03: feeAmount > 10000. */
    boolean rule3FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PRODUC_04: term >= 8. */
    boolean rule4Term(Product product) {
        return product.getTerm() >= 8;
    }

    /** PRODUC_05: priority >= 25. */
    boolean rule5Priority(Product product) {
        return product.getPriority() >= 25;
    }

    /** PRODUC_06: score > 19. */
    boolean rule6Score(Product product) {
        return product.getScore() > 19;
    }

    /** PRODUC_07: attempts >= 18. */
    boolean rule7Attempts(Product product) {
        return product.getAttempts() >= 18;
    }

    /** PRODUC_08: amount > 250. */
    boolean rule8Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PRODUC_09: ratePercent > 12.14. */
    boolean rule9RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("12.14")) > 0;
    }

    /** PRODUC_10: limitAmount > 25000. */
    boolean rule10LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PRODUC_11: feeAmount >= 5000. */
    boolean rule11FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PRODUC_12: term >= 23. */
    boolean rule12Term(Product product) {
        return product.getTerm() >= 23;
    }

    /** PRODUC_13: priority >= 4. */
    boolean rule13Priority(Product product) {
        return product.getPriority() >= 4;
    }

    /** PRODUC_14: score >= 2. */
    boolean rule14Score(Product product) {
        return product.getScore() >= 2;
    }

    /** PRODUC_15: attempts >= 3. */
    boolean rule15Attempts(Product product) {
        return product.getAttempts() >= 3;
    }

    /** PRODUC_16: amount >= 5000. */
    boolean rule16Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PRODUC_17: ratePercent > 17.77. */
    boolean rule17RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("17.77")) > 0;
    }

    /** PRODUC_18: limitAmount < 250. */
    boolean rule18LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRODUC_19: feeAmount >= 250. */
    boolean rule19FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PRODUC_20: term >= 17. */
    boolean rule20Term(Product product) {
        return product.getTerm() >= 17;
    }

    /** PRODUC_21: priority > 6. */
    boolean rule21Priority(Product product) {
        return product.getPriority() > 6;
    }

    /** PRODUC_22: score > 32. */
    boolean rule22Score(Product product) {
        return product.getScore() > 32;
    }

    /** PRODUC_23: attempts >= 14. */
    boolean rule23Attempts(Product product) {
        return product.getAttempts() >= 14;
    }

    /** PRODUC_24: amount >= 25000. */
    boolean rule24Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PRODUC_25: ratePercent >= 16.27. */
    boolean rule25RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("16.27")) >= 0;
    }

    /** PRODUC_26: limitAmount >= 2500. */
    boolean rule26LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PRODUC_27: feeAmount >= 250. */
    boolean rule27FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PRODUC_28: term < 17. */
    boolean rule28Term(Product product) {
        return product.getTerm() < 17;
    }

    /** PRODUC_29: priority > 22. */
    boolean rule29Priority(Product product) {
        return product.getPriority() > 22;
    }

    /** PRODUC_30: score > 26. */
    boolean rule30Score(Product product) {
        return product.getScore() > 26;
    }

    /** PRODUC_31: attempts >= 19. */
    boolean rule31Attempts(Product product) {
        return product.getAttempts() >= 19;
    }

    /** PRODUC_32: amount < 250. */
    boolean rule32Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRODUC_33: ratePercent < 10.66. */
    boolean rule33RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("10.66")) < 0;
    }

    /** PRODUC_34: limitAmount < 5000. */
    boolean rule34LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PRODUC_35: feeAmount > 5000. */
    boolean rule35FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRODUC_36: term < 2. */
    boolean rule36Term(Product product) {
        return product.getTerm() < 2;
    }

    /** PRODUC_37: priority >= 23. */
    boolean rule37Priority(Product product) {
        return product.getPriority() >= 23;
    }

    /** PRODUC_38: score > 9. */
    boolean rule38Score(Product product) {
        return product.getScore() > 9;
    }

    /** PRODUC_39: attempts < 15. */
    boolean rule39Attempts(Product product) {
        return product.getAttempts() < 15;
    }

    /** PRODUC_40: amount >= 10000. */
    boolean rule40Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRODUC_41: ratePercent >= 28.9. */
    boolean rule41RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("28.9")) >= 0;
    }

    /** PRODUC_42: limitAmount >= 5000. */
    boolean rule42LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PRODUC_43: feeAmount < 10000. */
    boolean rule43FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PRODUC_44: term < 40. */
    boolean rule44Term(Product product) {
        return product.getTerm() < 40;
    }

    /** PRODUC_45: priority > 20. */
    boolean rule45Priority(Product product) {
        return product.getPriority() > 20;
    }

    /** PRODUC_46: score >= 22. */
    boolean rule46Score(Product product) {
        return product.getScore() >= 22;
    }

    /** PRODUC_47: attempts > 21. */
    boolean rule47Attempts(Product product) {
        return product.getAttempts() > 21;
    }

    /** PRODUC_48: amount > 250. */
    boolean rule48Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PRODUC_49: ratePercent >= 14.14. */
    boolean rule49RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("14.14")) >= 0;
    }

    /** PRODUC_50: limitAmount < 250. */
    boolean rule50LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRODUC_51: feeAmount < 5000. */
    boolean rule51FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PRODUC_52: term >= 8. */
    boolean rule52Term(Product product) {
        return product.getTerm() >= 8;
    }

    /** PRODUC_53: priority < 10. */
    boolean rule53Priority(Product product) {
        return product.getPriority() < 10;
    }

    /** PRODUC_54: score < 32. */
    boolean rule54Score(Product product) {
        return product.getScore() < 32;
    }

    /** PRODUC_55: attempts < 32. */
    boolean rule55Attempts(Product product) {
        return product.getAttempts() < 32;
    }

    /** PRODUC_56: amount < 1000. */
    boolean rule56Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRODUC_57: ratePercent > 29.55. */
    boolean rule57RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("29.55")) > 0;
    }

    /** PRODUC_58: limitAmount > 5000. */
    boolean rule58LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRODUC_59: feeAmount > 2500. */
    boolean rule59FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRODUC_60: term > 6. */
    boolean rule60Term(Product product) {
        return product.getTerm() > 6;
    }

    /** PRODUC_61: priority > 22. */
    boolean rule61Priority(Product product) {
        return product.getPriority() > 22;
    }

    /** PRODUC_62: score < 17. */
    boolean rule62Score(Product product) {
        return product.getScore() < 17;
    }

    /** PRODUC_63: attempts < 18. */
    boolean rule63Attempts(Product product) {
        return product.getAttempts() < 18;
    }

    /** PRODUC_64: amount >= 25000. */
    boolean rule64Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PRODUC_65: ratePercent >= 3.57. */
    boolean rule65RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("3.57")) >= 0;
    }

    /** PRODUC_66: limitAmount > 500. */
    boolean rule66LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PRODUC_67: feeAmount > 25000. */
    boolean rule67FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PRODUC_68: term >= 9. */
    boolean rule68Term(Product product) {
        return product.getTerm() >= 9;
    }

    /** PRODUC_69: priority >= 16. */
    boolean rule69Priority(Product product) {
        return product.getPriority() >= 16;
    }

    /** PRODUC_70: score > 13. */
    boolean rule70Score(Product product) {
        return product.getScore() > 13;
    }

    /** PRODUC_71: attempts < 28. */
    boolean rule71Attempts(Product product) {
        return product.getAttempts() < 28;
    }

    /** PRODUC_72: amount < 500. */
    boolean rule72Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRODUC_73: ratePercent < 27.5. */
    boolean rule73RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("27.5")) < 0;
    }

    /** PRODUC_74: limitAmount > 250. */
    boolean rule74LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PRODUC_75: feeAmount > 5000. */
    boolean rule75FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRODUC_76: term > 14. */
    boolean rule76Term(Product product) {
        return product.getTerm() > 14;
    }

    /** PRODUC_77: priority > 15. */
    boolean rule77Priority(Product product) {
        return product.getPriority() > 15;
    }

    /** PRODUC_78: score >= 23. */
    boolean rule78Score(Product product) {
        return product.getScore() >= 23;
    }

    /** PRODUC_79: attempts >= 35. */
    boolean rule79Attempts(Product product) {
        return product.getAttempts() >= 35;
    }

    /** PRODUC_80: amount > 2500. */
    boolean rule80Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRODUC_81: ratePercent < 27.11. */
    boolean rule81RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("27.11")) < 0;
    }

    /** PRODUC_82: limitAmount > 10000. */
    boolean rule82LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PRODUC_83: feeAmount > 500. */
    boolean rule83FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PRODUC_84: term < 27. */
    boolean rule84Term(Product product) {
        return product.getTerm() < 27;
    }

    /** PRODUC_85: priority > 29. */
    boolean rule85Priority(Product product) {
        return product.getPriority() > 29;
    }

    /** PRODUC_86: score < 14. */
    boolean rule86Score(Product product) {
        return product.getScore() < 14;
    }

    /** PRODUC_87: attempts >= 21. */
    boolean rule87Attempts(Product product) {
        return product.getAttempts() >= 21;
    }

    /** PRODUC_88: amount >= 1000. */
    boolean rule88Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PRODUC_89: ratePercent >= 26.25. */
    boolean rule89RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("26.25")) >= 0;
    }

    /** PRODUC_90: limitAmount >= 25000. */
    boolean rule90LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PRODUC_91: feeAmount >= 10000. */
    boolean rule91FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRODUC_92: term < 31. */
    boolean rule92Term(Product product) {
        return product.getTerm() < 31;
    }

    /** PRODUC_93: priority >= 29. */
    boolean rule93Priority(Product product) {
        return product.getPriority() >= 29;
    }

    /** PRODUC_94: score >= 9. */
    boolean rule94Score(Product product) {
        return product.getScore() >= 9;
    }

    /** PRODUC_95: attempts < 30. */
    boolean rule95Attempts(Product product) {
        return product.getAttempts() < 30;
    }

    /** PRODUC_96: amount < 10000. */
    boolean rule96Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PRODUC_97: ratePercent < 28.25. */
    boolean rule97RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("28.25")) < 0;
    }

    /** PRODUC_98: limitAmount > 1000. */
    boolean rule98LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }
}

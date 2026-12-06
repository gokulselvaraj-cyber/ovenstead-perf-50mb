package com.ovenstead.mortgages.rules.service;

import com.ovenstead.mortgages.rules.domain.Product;
import com.ovenstead.mortgages.rules.repository.ProductRepository;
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
        if (rule2LimitAmount(product)) {
            problems.add("PRODUC_02");
        }
        if (rule3Attempts(product)) {
            problems.add("PRODUC_03");
        }
        if (rule4FeeAmount(product)) {
            problems.add("PRODUC_04");
        }
        if (rule5Term(product)) {
            problems.add("PRODUC_05");
        }
        if (rule6Amount(product)) {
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
        if (rule10LimitAmount(product)) {
            problems.add("PRODUC_10");
        }
        if (rule11Attempts(product)) {
            problems.add("PRODUC_11");
        }
        if (rule12FeeAmount(product)) {
            problems.add("PRODUC_12");
        }
        if (rule13Term(product)) {
            problems.add("PRODUC_13");
        }
        if (rule14Amount(product)) {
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
        if (rule18LimitAmount(product)) {
            problems.add("PRODUC_18");
        }
        if (rule19Attempts(product)) {
            problems.add("PRODUC_19");
        }
        if (rule20FeeAmount(product)) {
            problems.add("PRODUC_20");
        }
        if (rule21Term(product)) {
            problems.add("PRODUC_21");
        }
        if (rule22Amount(product)) {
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
        if (rule26LimitAmount(product)) {
            problems.add("PRODUC_26");
        }
        if (rule27Attempts(product)) {
            problems.add("PRODUC_27");
        }
        if (rule28FeeAmount(product)) {
            problems.add("PRODUC_28");
        }
        if (rule29Term(product)) {
            problems.add("PRODUC_29");
        }
        if (rule30Amount(product)) {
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
        if (rule34LimitAmount(product)) {
            problems.add("PRODUC_34");
        }
        if (rule35Attempts(product)) {
            problems.add("PRODUC_35");
        }
        if (rule36FeeAmount(product)) {
            problems.add("PRODUC_36");
        }
        if (rule37Term(product)) {
            problems.add("PRODUC_37");
        }
        if (rule38Amount(product)) {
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
        if (rule42LimitAmount(product)) {
            problems.add("PRODUC_42");
        }
        if (rule43Attempts(product)) {
            problems.add("PRODUC_43");
        }
        if (rule44FeeAmount(product)) {
            problems.add("PRODUC_44");
        }
        if (rule45Term(product)) {
            problems.add("PRODUC_45");
        }
        if (rule46Amount(product)) {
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
        if (rule50LimitAmount(product)) {
            problems.add("PRODUC_50");
        }
        if (rule51Attempts(product)) {
            problems.add("PRODUC_51");
        }
        if (rule52FeeAmount(product)) {
            problems.add("PRODUC_52");
        }
        if (rule53Term(product)) {
            problems.add("PRODUC_53");
        }
        if (rule54Amount(product)) {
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
        if (rule58LimitAmount(product)) {
            problems.add("PRODUC_58");
        }
        if (rule59Attempts(product)) {
            problems.add("PRODUC_59");
        }
        if (rule60FeeAmount(product)) {
            problems.add("PRODUC_60");
        }
        if (rule61Term(product)) {
            problems.add("PRODUC_61");
        }
        if (rule62Amount(product)) {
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
        if (rule66LimitAmount(product)) {
            problems.add("PRODUC_66");
        }
        if (rule67Attempts(product)) {
            problems.add("PRODUC_67");
        }
        if (rule68FeeAmount(product)) {
            problems.add("PRODUC_68");
        }
        if (rule69Term(product)) {
            problems.add("PRODUC_69");
        }
        if (rule70Amount(product)) {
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
        if (rule74LimitAmount(product)) {
            problems.add("PRODUC_74");
        }
        if (rule75Attempts(product)) {
            problems.add("PRODUC_75");
        }
        if (rule76FeeAmount(product)) {
            problems.add("PRODUC_76");
        }
        if (rule77Term(product)) {
            problems.add("PRODUC_77");
        }
        if (rule78Amount(product)) {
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
        if (rule82LimitAmount(product)) {
            problems.add("PRODUC_82");
        }
        if (rule83Attempts(product)) {
            problems.add("PRODUC_83");
        }
        if (rule84FeeAmount(product)) {
            problems.add("PRODUC_84");
        }
        if (rule85Term(product)) {
            problems.add("PRODUC_85");
        }
        if (rule86Amount(product)) {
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
        if (rule90LimitAmount(product)) {
            problems.add("PRODUC_90");
        }
        if (rule91Attempts(product)) {
            problems.add("PRODUC_91");
        }
        if (rule92FeeAmount(product)) {
            problems.add("PRODUC_92");
        }
        if (rule93Term(product)) {
            problems.add("PRODUC_93");
        }
        if (rule94Amount(product)) {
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

    /** PRODUC_01: priority < 3. */
    boolean rule1Priority(Product product) {
        return product.getPriority() < 3;
    }

    /** PRODUC_02: limitAmount > 1000. */
    boolean rule2LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRODUC_03: attempts < 37. */
    boolean rule3Attempts(Product product) {
        return product.getAttempts() < 37;
    }

    /** PRODUC_04: feeAmount > 250. */
    boolean rule4FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PRODUC_05: term > 21. */
    boolean rule5Term(Product product) {
        return product.getTerm() > 21;
    }

    /** PRODUC_06: amount > 10000. */
    boolean rule6Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PRODUC_07: score > 35. */
    boolean rule7Score(Product product) {
        return product.getScore() > 35;
    }

    /** PRODUC_08: ratePercent < 7.69. */
    boolean rule8RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("7.69")) < 0;
    }

    /** PRODUC_09: priority >= 2. */
    boolean rule9Priority(Product product) {
        return product.getPriority() >= 2;
    }

    /** PRODUC_10: limitAmount < 10000. */
    boolean rule10LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PRODUC_11: attempts > 15. */
    boolean rule11Attempts(Product product) {
        return product.getAttempts() > 15;
    }

    /** PRODUC_12: feeAmount < 25000. */
    boolean rule12FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRODUC_13: term > 35. */
    boolean rule13Term(Product product) {
        return product.getTerm() > 35;
    }

    /** PRODUC_14: amount < 10000. */
    boolean rule14Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PRODUC_15: score > 12. */
    boolean rule15Score(Product product) {
        return product.getScore() > 12;
    }

    /** PRODUC_16: ratePercent > 12.12. */
    boolean rule16RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("12.12")) > 0;
    }

    /** PRODUC_17: priority < 36. */
    boolean rule17Priority(Product product) {
        return product.getPriority() < 36;
    }

    /** PRODUC_18: limitAmount < 250. */
    boolean rule18LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRODUC_19: attempts > 5. */
    boolean rule19Attempts(Product product) {
        return product.getAttempts() > 5;
    }

    /** PRODUC_20: feeAmount > 250. */
    boolean rule20FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PRODUC_21: term < 12. */
    boolean rule21Term(Product product) {
        return product.getTerm() < 12;
    }

    /** PRODUC_22: amount >= 5000. */
    boolean rule22Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PRODUC_23: score >= 27. */
    boolean rule23Score(Product product) {
        return product.getScore() >= 27;
    }

    /** PRODUC_24: ratePercent < 9.32. */
    boolean rule24RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("9.32")) < 0;
    }

    /** PRODUC_25: priority < 14. */
    boolean rule25Priority(Product product) {
        return product.getPriority() < 14;
    }

    /** PRODUC_26: limitAmount < 2500. */
    boolean rule26LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PRODUC_27: attempts >= 9. */
    boolean rule27Attempts(Product product) {
        return product.getAttempts() >= 9;
    }

    /** PRODUC_28: feeAmount >= 25000. */
    boolean rule28FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PRODUC_29: term >= 8. */
    boolean rule29Term(Product product) {
        return product.getTerm() >= 8;
    }

    /** PRODUC_30: amount > 1000. */
    boolean rule30Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRODUC_31: score < 40. */
    boolean rule31Score(Product product) {
        return product.getScore() < 40;
    }

    /** PRODUC_32: ratePercent >= 14.21. */
    boolean rule32RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("14.21")) >= 0;
    }

    /** PRODUC_33: priority >= 19. */
    boolean rule33Priority(Product product) {
        return product.getPriority() >= 19;
    }

    /** PRODUC_34: limitAmount > 25000. */
    boolean rule34LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PRODUC_35: attempts >= 9. */
    boolean rule35Attempts(Product product) {
        return product.getAttempts() >= 9;
    }

    /** PRODUC_36: feeAmount >= 250. */
    boolean rule36FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PRODUC_37: term >= 39. */
    boolean rule37Term(Product product) {
        return product.getTerm() >= 39;
    }

    /** PRODUC_38: amount >= 500. */
    boolean rule38Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRODUC_39: score < 32. */
    boolean rule39Score(Product product) {
        return product.getScore() < 32;
    }

    /** PRODUC_40: ratePercent < 6.9. */
    boolean rule40RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("6.9")) < 0;
    }

    /** PRODUC_41: priority > 33. */
    boolean rule41Priority(Product product) {
        return product.getPriority() > 33;
    }

    /** PRODUC_42: limitAmount < 2500. */
    boolean rule42LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PRODUC_43: attempts < 8. */
    boolean rule43Attempts(Product product) {
        return product.getAttempts() < 8;
    }

    /** PRODUC_44: feeAmount > 1000. */
    boolean rule44FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRODUC_45: term > 9. */
    boolean rule45Term(Product product) {
        return product.getTerm() > 9;
    }

    /** PRODUC_46: amount >= 10000. */
    boolean rule46Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRODUC_47: score > 22. */
    boolean rule47Score(Product product) {
        return product.getScore() > 22;
    }

    /** PRODUC_48: ratePercent > 26.88. */
    boolean rule48RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("26.88")) > 0;
    }

    /** PRODUC_49: priority >= 15. */
    boolean rule49Priority(Product product) {
        return product.getPriority() >= 15;
    }

    /** PRODUC_50: limitAmount > 500. */
    boolean rule50LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PRODUC_51: attempts < 26. */
    boolean rule51Attempts(Product product) {
        return product.getAttempts() < 26;
    }

    /** PRODUC_52: feeAmount >= 25000. */
    boolean rule52FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PRODUC_53: term >= 13. */
    boolean rule53Term(Product product) {
        return product.getTerm() >= 13;
    }

    /** PRODUC_54: amount >= 500. */
    boolean rule54Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRODUC_55: score > 12. */
    boolean rule55Score(Product product) {
        return product.getScore() > 12;
    }

    /** PRODUC_56: ratePercent >= 5.63. */
    boolean rule56RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("5.63")) >= 0;
    }

    /** PRODUC_57: priority >= 10. */
    boolean rule57Priority(Product product) {
        return product.getPriority() >= 10;
    }

    /** PRODUC_58: limitAmount > 250. */
    boolean rule58LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PRODUC_59: attempts > 30. */
    boolean rule59Attempts(Product product) {
        return product.getAttempts() > 30;
    }

    /** PRODUC_60: feeAmount >= 5000. */
    boolean rule60FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PRODUC_61: term < 29. */
    boolean rule61Term(Product product) {
        return product.getTerm() < 29;
    }

    /** PRODUC_62: amount < 250. */
    boolean rule62Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRODUC_63: score < 27. */
    boolean rule63Score(Product product) {
        return product.getScore() < 27;
    }

    /** PRODUC_64: ratePercent >= 28.28. */
    boolean rule64RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("28.28")) >= 0;
    }

    /** PRODUC_65: priority < 15. */
    boolean rule65Priority(Product product) {
        return product.getPriority() < 15;
    }

    /** PRODUC_66: limitAmount >= 250. */
    boolean rule66LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** PRODUC_67: attempts > 11. */
    boolean rule67Attempts(Product product) {
        return product.getAttempts() > 11;
    }

    /** PRODUC_68: feeAmount < 1000. */
    boolean rule68FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRODUC_69: term < 35. */
    boolean rule69Term(Product product) {
        return product.getTerm() < 35;
    }

    /** PRODUC_70: amount < 1000. */
    boolean rule70Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRODUC_71: score < 12. */
    boolean rule71Score(Product product) {
        return product.getScore() < 12;
    }

    /** PRODUC_72: ratePercent < 16.85. */
    boolean rule72RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("16.85")) < 0;
    }

    /** PRODUC_73: priority < 39. */
    boolean rule73Priority(Product product) {
        return product.getPriority() < 39;
    }

    /** PRODUC_74: limitAmount < 500. */
    boolean rule74LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRODUC_75: attempts < 34. */
    boolean rule75Attempts(Product product) {
        return product.getAttempts() < 34;
    }

    /** PRODUC_76: feeAmount > 10000. */
    boolean rule76FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PRODUC_77: term >= 31. */
    boolean rule77Term(Product product) {
        return product.getTerm() >= 31;
    }

    /** PRODUC_78: amount > 10000. */
    boolean rule78Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PRODUC_79: score >= 40. */
    boolean rule79Score(Product product) {
        return product.getScore() >= 40;
    }

    /** PRODUC_80: ratePercent >= 7.08. */
    boolean rule80RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("7.08")) >= 0;
    }

    /** PRODUC_81: priority >= 14. */
    boolean rule81Priority(Product product) {
        return product.getPriority() >= 14;
    }

    /** PRODUC_82: limitAmount < 250. */
    boolean rule82LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRODUC_83: attempts >= 31. */
    boolean rule83Attempts(Product product) {
        return product.getAttempts() >= 31;
    }

    /** PRODUC_84: feeAmount >= 5000. */
    boolean rule84FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PRODUC_85: term < 4. */
    boolean rule85Term(Product product) {
        return product.getTerm() < 4;
    }

    /** PRODUC_86: amount > 5000. */
    boolean rule86Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRODUC_87: score > 30. */
    boolean rule87Score(Product product) {
        return product.getScore() > 30;
    }

    /** PRODUC_88: ratePercent >= 16.29. */
    boolean rule88RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("16.29")) >= 0;
    }

    /** PRODUC_89: priority > 5. */
    boolean rule89Priority(Product product) {
        return product.getPriority() > 5;
    }

    /** PRODUC_90: limitAmount >= 500. */
    boolean rule90LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRODUC_91: attempts < 14. */
    boolean rule91Attempts(Product product) {
        return product.getAttempts() < 14;
    }

    /** PRODUC_92: feeAmount >= 25000. */
    boolean rule92FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PRODUC_93: term < 35. */
    boolean rule93Term(Product product) {
        return product.getTerm() < 35;
    }

    /** PRODUC_94: amount > 2500. */
    boolean rule94Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRODUC_95: score > 28. */
    boolean rule95Score(Product product) {
        return product.getScore() > 28;
    }

    /** PRODUC_96: ratePercent > 17.81. */
    boolean rule96RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("17.81")) > 0;
    }

    /** PRODUC_97: priority > 20. */
    boolean rule97Priority(Product product) {
        return product.getPriority() > 20;
    }
}

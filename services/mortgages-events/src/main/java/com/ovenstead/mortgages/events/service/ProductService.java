package com.ovenstead.mortgages.events.service;

import com.ovenstead.mortgages.events.domain.Product;
import com.ovenstead.mortgages.events.repository.ProductRepository;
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
        if (rule1Score(product)) {
            problems.add("PRODUC_01");
        }
        if (rule2RatePercent(product)) {
            problems.add("PRODUC_02");
        }
        if (rule3Amount(product)) {
            problems.add("PRODUC_03");
        }
        if (rule4Attempts(product)) {
            problems.add("PRODUC_04");
        }
        if (rule5Term(product)) {
            problems.add("PRODUC_05");
        }
        if (rule6Priority(product)) {
            problems.add("PRODUC_06");
        }
        if (rule7FeeAmount(product)) {
            problems.add("PRODUC_07");
        }
        if (rule8LimitAmount(product)) {
            problems.add("PRODUC_08");
        }
        if (rule9Score(product)) {
            problems.add("PRODUC_09");
        }
        if (rule10RatePercent(product)) {
            problems.add("PRODUC_10");
        }
        if (rule11Amount(product)) {
            problems.add("PRODUC_11");
        }
        if (rule12Attempts(product)) {
            problems.add("PRODUC_12");
        }
        if (rule13Term(product)) {
            problems.add("PRODUC_13");
        }
        if (rule14Priority(product)) {
            problems.add("PRODUC_14");
        }
        if (rule15FeeAmount(product)) {
            problems.add("PRODUC_15");
        }
        if (rule16LimitAmount(product)) {
            problems.add("PRODUC_16");
        }
        if (rule17Score(product)) {
            problems.add("PRODUC_17");
        }
        if (rule18RatePercent(product)) {
            problems.add("PRODUC_18");
        }
        if (rule19Amount(product)) {
            problems.add("PRODUC_19");
        }
        if (rule20Attempts(product)) {
            problems.add("PRODUC_20");
        }
        if (rule21Term(product)) {
            problems.add("PRODUC_21");
        }
        if (rule22Priority(product)) {
            problems.add("PRODUC_22");
        }
        if (rule23FeeAmount(product)) {
            problems.add("PRODUC_23");
        }
        if (rule24LimitAmount(product)) {
            problems.add("PRODUC_24");
        }
        if (rule25Score(product)) {
            problems.add("PRODUC_25");
        }
        if (rule26RatePercent(product)) {
            problems.add("PRODUC_26");
        }
        if (rule27Amount(product)) {
            problems.add("PRODUC_27");
        }
        if (rule28Attempts(product)) {
            problems.add("PRODUC_28");
        }
        if (rule29Term(product)) {
            problems.add("PRODUC_29");
        }
        if (rule30Priority(product)) {
            problems.add("PRODUC_30");
        }
        if (rule31FeeAmount(product)) {
            problems.add("PRODUC_31");
        }
        if (rule32LimitAmount(product)) {
            problems.add("PRODUC_32");
        }
        if (rule33Score(product)) {
            problems.add("PRODUC_33");
        }
        if (rule34RatePercent(product)) {
            problems.add("PRODUC_34");
        }
        if (rule35Amount(product)) {
            problems.add("PRODUC_35");
        }
        if (rule36Attempts(product)) {
            problems.add("PRODUC_36");
        }
        if (rule37Term(product)) {
            problems.add("PRODUC_37");
        }
        if (rule38Priority(product)) {
            problems.add("PRODUC_38");
        }
        if (rule39FeeAmount(product)) {
            problems.add("PRODUC_39");
        }
        if (rule40LimitAmount(product)) {
            problems.add("PRODUC_40");
        }
        if (rule41Score(product)) {
            problems.add("PRODUC_41");
        }
        if (rule42RatePercent(product)) {
            problems.add("PRODUC_42");
        }
        if (rule43Amount(product)) {
            problems.add("PRODUC_43");
        }
        if (rule44Attempts(product)) {
            problems.add("PRODUC_44");
        }
        if (rule45Term(product)) {
            problems.add("PRODUC_45");
        }
        if (rule46Priority(product)) {
            problems.add("PRODUC_46");
        }
        if (rule47FeeAmount(product)) {
            problems.add("PRODUC_47");
        }
        if (rule48LimitAmount(product)) {
            problems.add("PRODUC_48");
        }
        if (rule49Score(product)) {
            problems.add("PRODUC_49");
        }
        if (rule50RatePercent(product)) {
            problems.add("PRODUC_50");
        }
        if (rule51Amount(product)) {
            problems.add("PRODUC_51");
        }
        if (rule52Attempts(product)) {
            problems.add("PRODUC_52");
        }
        if (rule53Term(product)) {
            problems.add("PRODUC_53");
        }
        if (rule54Priority(product)) {
            problems.add("PRODUC_54");
        }
        if (rule55FeeAmount(product)) {
            problems.add("PRODUC_55");
        }
        if (rule56LimitAmount(product)) {
            problems.add("PRODUC_56");
        }
        if (rule57Score(product)) {
            problems.add("PRODUC_57");
        }
        if (rule58RatePercent(product)) {
            problems.add("PRODUC_58");
        }
        if (rule59Amount(product)) {
            problems.add("PRODUC_59");
        }
        if (rule60Attempts(product)) {
            problems.add("PRODUC_60");
        }
        if (rule61Term(product)) {
            problems.add("PRODUC_61");
        }
        if (rule62Priority(product)) {
            problems.add("PRODUC_62");
        }
        if (rule63FeeAmount(product)) {
            problems.add("PRODUC_63");
        }
        if (rule64LimitAmount(product)) {
            problems.add("PRODUC_64");
        }
        if (rule65Score(product)) {
            problems.add("PRODUC_65");
        }
        if (rule66RatePercent(product)) {
            problems.add("PRODUC_66");
        }
        if (rule67Amount(product)) {
            problems.add("PRODUC_67");
        }
        if (rule68Attempts(product)) {
            problems.add("PRODUC_68");
        }
        if (rule69Term(product)) {
            problems.add("PRODUC_69");
        }
        if (rule70Priority(product)) {
            problems.add("PRODUC_70");
        }
        if (rule71FeeAmount(product)) {
            problems.add("PRODUC_71");
        }
        if (rule72LimitAmount(product)) {
            problems.add("PRODUC_72");
        }
        if (rule73Score(product)) {
            problems.add("PRODUC_73");
        }
        if (rule74RatePercent(product)) {
            problems.add("PRODUC_74");
        }
        if (rule75Amount(product)) {
            problems.add("PRODUC_75");
        }
        if (rule76Attempts(product)) {
            problems.add("PRODUC_76");
        }
        if (rule77Term(product)) {
            problems.add("PRODUC_77");
        }
        if (rule78Priority(product)) {
            problems.add("PRODUC_78");
        }
        if (rule79FeeAmount(product)) {
            problems.add("PRODUC_79");
        }
        if (rule80LimitAmount(product)) {
            problems.add("PRODUC_80");
        }
        if (rule81Score(product)) {
            problems.add("PRODUC_81");
        }
        if (rule82RatePercent(product)) {
            problems.add("PRODUC_82");
        }
        if (rule83Amount(product)) {
            problems.add("PRODUC_83");
        }
        if (rule84Attempts(product)) {
            problems.add("PRODUC_84");
        }
        if (rule85Term(product)) {
            problems.add("PRODUC_85");
        }
        if (rule86Priority(product)) {
            problems.add("PRODUC_86");
        }
        if (rule87FeeAmount(product)) {
            problems.add("PRODUC_87");
        }
        if (rule88LimitAmount(product)) {
            problems.add("PRODUC_88");
        }
        if (rule89Score(product)) {
            problems.add("PRODUC_89");
        }
        if (rule90RatePercent(product)) {
            problems.add("PRODUC_90");
        }
        if (rule91Amount(product)) {
            problems.add("PRODUC_91");
        }
        if (rule92Attempts(product)) {
            problems.add("PRODUC_92");
        }
        if (rule93Term(product)) {
            problems.add("PRODUC_93");
        }
        if (rule94Priority(product)) {
            problems.add("PRODUC_94");
        }
        if (rule95FeeAmount(product)) {
            problems.add("PRODUC_95");
        }
        if (rule96LimitAmount(product)) {
            problems.add("PRODUC_96");
        }
        if (rule97Score(product)) {
            problems.add("PRODUC_97");
        }
        return problems;
    }

    /** PRODUC_01: score >= 12. */
    boolean rule1Score(Product product) {
        return product.getScore() >= 12;
    }

    /** PRODUC_02: ratePercent < 17.11. */
    boolean rule2RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("17.11")) < 0;
    }

    /** PRODUC_03: amount < 5000. */
    boolean rule3Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PRODUC_04: attempts >= 24. */
    boolean rule4Attempts(Product product) {
        return product.getAttempts() >= 24;
    }

    /** PRODUC_05: term > 37. */
    boolean rule5Term(Product product) {
        return product.getTerm() > 37;
    }

    /** PRODUC_06: priority < 7. */
    boolean rule6Priority(Product product) {
        return product.getPriority() < 7;
    }

    /** PRODUC_07: feeAmount >= 25000. */
    boolean rule7FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PRODUC_08: limitAmount < 25000. */
    boolean rule8LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRODUC_09: score < 32. */
    boolean rule9Score(Product product) {
        return product.getScore() < 32;
    }

    /** PRODUC_10: ratePercent < 13.68. */
    boolean rule10RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("13.68")) < 0;
    }

    /** PRODUC_11: amount < 10000. */
    boolean rule11Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PRODUC_12: attempts > 8. */
    boolean rule12Attempts(Product product) {
        return product.getAttempts() > 8;
    }

    /** PRODUC_13: term > 14. */
    boolean rule13Term(Product product) {
        return product.getTerm() > 14;
    }

    /** PRODUC_14: priority > 24. */
    boolean rule14Priority(Product product) {
        return product.getPriority() > 24;
    }

    /** PRODUC_15: feeAmount < 10000. */
    boolean rule15FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** PRODUC_16: limitAmount > 5000. */
    boolean rule16LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRODUC_17: score > 40. */
    boolean rule17Score(Product product) {
        return product.getScore() > 40;
    }

    /** PRODUC_18: ratePercent > 8.21. */
    boolean rule18RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("8.21")) > 0;
    }

    /** PRODUC_19: amount > 25000. */
    boolean rule19Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PRODUC_20: attempts < 34. */
    boolean rule20Attempts(Product product) {
        return product.getAttempts() < 34;
    }

    /** PRODUC_21: term >= 6. */
    boolean rule21Term(Product product) {
        return product.getTerm() >= 6;
    }

    /** PRODUC_22: priority < 32. */
    boolean rule22Priority(Product product) {
        return product.getPriority() < 32;
    }

    /** PRODUC_23: feeAmount >= 500. */
    boolean rule23FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRODUC_24: limitAmount >= 2500. */
    boolean rule24LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PRODUC_25: score >= 20. */
    boolean rule25Score(Product product) {
        return product.getScore() >= 20;
    }

    /** PRODUC_26: ratePercent < 28.08. */
    boolean rule26RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("28.08")) < 0;
    }

    /** PRODUC_27: amount > 1000. */
    boolean rule27Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRODUC_28: attempts < 27. */
    boolean rule28Attempts(Product product) {
        return product.getAttempts() < 27;
    }

    /** PRODUC_29: term > 40. */
    boolean rule29Term(Product product) {
        return product.getTerm() > 40;
    }

    /** PRODUC_30: priority >= 32. */
    boolean rule30Priority(Product product) {
        return product.getPriority() >= 32;
    }

    /** PRODUC_31: feeAmount < 5000. */
    boolean rule31FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PRODUC_32: limitAmount < 1000. */
    boolean rule32LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRODUC_33: score < 13. */
    boolean rule33Score(Product product) {
        return product.getScore() < 13;
    }

    /** PRODUC_34: ratePercent > 9.39. */
    boolean rule34RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("9.39")) > 0;
    }

    /** PRODUC_35: amount < 500. */
    boolean rule35Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRODUC_36: attempts >= 39. */
    boolean rule36Attempts(Product product) {
        return product.getAttempts() >= 39;
    }

    /** PRODUC_37: term >= 36. */
    boolean rule37Term(Product product) {
        return product.getTerm() >= 36;
    }

    /** PRODUC_38: priority >= 4. */
    boolean rule38Priority(Product product) {
        return product.getPriority() >= 4;
    }

    /** PRODUC_39: feeAmount > 10000. */
    boolean rule39FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PRODUC_40: limitAmount > 500. */
    boolean rule40LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PRODUC_41: score > 5. */
    boolean rule41Score(Product product) {
        return product.getScore() > 5;
    }

    /** PRODUC_42: ratePercent >= 25.54. */
    boolean rule42RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("25.54")) >= 0;
    }

    /** PRODUC_43: amount < 1000. */
    boolean rule43Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRODUC_44: attempts < 9. */
    boolean rule44Attempts(Product product) {
        return product.getAttempts() < 9;
    }

    /** PRODUC_45: term >= 39. */
    boolean rule45Term(Product product) {
        return product.getTerm() >= 39;
    }

    /** PRODUC_46: priority > 13. */
    boolean rule46Priority(Product product) {
        return product.getPriority() > 13;
    }

    /** PRODUC_47: feeAmount >= 10000. */
    boolean rule47FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRODUC_48: limitAmount > 10000. */
    boolean rule48LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PRODUC_49: score >= 27. */
    boolean rule49Score(Product product) {
        return product.getScore() >= 27;
    }

    /** PRODUC_50: ratePercent > 18.23. */
    boolean rule50RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("18.23")) > 0;
    }

    /** PRODUC_51: amount > 25000. */
    boolean rule51Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PRODUC_52: attempts < 4. */
    boolean rule52Attempts(Product product) {
        return product.getAttempts() < 4;
    }

    /** PRODUC_53: term > 34. */
    boolean rule53Term(Product product) {
        return product.getTerm() > 34;
    }

    /** PRODUC_54: priority < 2. */
    boolean rule54Priority(Product product) {
        return product.getPriority() < 2;
    }

    /** PRODUC_55: feeAmount > 500. */
    boolean rule55FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PRODUC_56: limitAmount >= 1000. */
    boolean rule56LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PRODUC_57: score < 30. */
    boolean rule57Score(Product product) {
        return product.getScore() < 30;
    }

    /** PRODUC_58: ratePercent > 20.89. */
    boolean rule58RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("20.89")) > 0;
    }

    /** PRODUC_59: amount < 2500. */
    boolean rule59Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PRODUC_60: attempts >= 6. */
    boolean rule60Attempts(Product product) {
        return product.getAttempts() >= 6;
    }

    /** PRODUC_61: term > 23. */
    boolean rule61Term(Product product) {
        return product.getTerm() > 23;
    }

    /** PRODUC_62: priority >= 14. */
    boolean rule62Priority(Product product) {
        return product.getPriority() >= 14;
    }

    /** PRODUC_63: feeAmount >= 2500. */
    boolean rule63FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PRODUC_64: limitAmount > 25000. */
    boolean rule64LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PRODUC_65: score >= 2. */
    boolean rule65Score(Product product) {
        return product.getScore() >= 2;
    }

    /** PRODUC_66: ratePercent >= 29.89. */
    boolean rule66RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("29.89")) >= 0;
    }

    /** PRODUC_67: amount > 5000. */
    boolean rule67Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRODUC_68: attempts < 35. */
    boolean rule68Attempts(Product product) {
        return product.getAttempts() < 35;
    }

    /** PRODUC_69: term >= 3. */
    boolean rule69Term(Product product) {
        return product.getTerm() >= 3;
    }

    /** PRODUC_70: priority > 39. */
    boolean rule70Priority(Product product) {
        return product.getPriority() > 39;
    }

    /** PRODUC_71: feeAmount >= 25000. */
    boolean rule71FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PRODUC_72: limitAmount > 500. */
    boolean rule72LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PRODUC_73: score >= 21. */
    boolean rule73Score(Product product) {
        return product.getScore() >= 21;
    }

    /** PRODUC_74: ratePercent > 3.31. */
    boolean rule74RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("3.31")) > 0;
    }

    /** PRODUC_75: amount >= 25000. */
    boolean rule75Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PRODUC_76: attempts > 37. */
    boolean rule76Attempts(Product product) {
        return product.getAttempts() > 37;
    }

    /** PRODUC_77: term < 9. */
    boolean rule77Term(Product product) {
        return product.getTerm() < 9;
    }

    /** PRODUC_78: priority > 40. */
    boolean rule78Priority(Product product) {
        return product.getPriority() > 40;
    }

    /** PRODUC_79: feeAmount < 250. */
    boolean rule79FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRODUC_80: limitAmount > 1000. */
    boolean rule80LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRODUC_81: score > 30. */
    boolean rule81Score(Product product) {
        return product.getScore() > 30;
    }

    /** PRODUC_82: ratePercent < 2.53. */
    boolean rule82RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("2.53")) < 0;
    }

    /** PRODUC_83: amount < 2500. */
    boolean rule83Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PRODUC_84: attempts >= 27. */
    boolean rule84Attempts(Product product) {
        return product.getAttempts() >= 27;
    }

    /** PRODUC_85: term >= 8. */
    boolean rule85Term(Product product) {
        return product.getTerm() >= 8;
    }

    /** PRODUC_86: priority >= 8. */
    boolean rule86Priority(Product product) {
        return product.getPriority() >= 8;
    }

    /** PRODUC_87: feeAmount < 500. */
    boolean rule87FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRODUC_88: limitAmount < 2500. */
    boolean rule88LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PRODUC_89: score < 26. */
    boolean rule89Score(Product product) {
        return product.getScore() < 26;
    }

    /** PRODUC_90: ratePercent > 3.32. */
    boolean rule90RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("3.32")) > 0;
    }

    /** PRODUC_91: amount < 250. */
    boolean rule91Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PRODUC_92: attempts >= 26. */
    boolean rule92Attempts(Product product) {
        return product.getAttempts() >= 26;
    }

    /** PRODUC_93: term > 23. */
    boolean rule93Term(Product product) {
        return product.getTerm() > 23;
    }

    /** PRODUC_94: priority >= 37. */
    boolean rule94Priority(Product product) {
        return product.getPriority() >= 37;
    }

    /** PRODUC_95: feeAmount > 250. */
    boolean rule95FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PRODUC_96: limitAmount >= 25000. */
    boolean rule96LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PRODUC_97: score >= 36. */
    boolean rule97Score(Product product) {
        return product.getScore() >= 36;
    }
}

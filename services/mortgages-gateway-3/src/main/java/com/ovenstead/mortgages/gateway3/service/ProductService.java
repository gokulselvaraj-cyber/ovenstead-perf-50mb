package com.ovenstead.mortgages.gateway3.service;

import com.ovenstead.mortgages.gateway3.domain.Product;
import com.ovenstead.mortgages.gateway3.repository.ProductRepository;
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
        if (rule1LimitAmount(product)) {
            problems.add("PRODUC_01");
        }
        if (rule2Amount(product)) {
            problems.add("PRODUC_02");
        }
        if (rule3Priority(product)) {
            problems.add("PRODUC_03");
        }
        if (rule4Term(product)) {
            problems.add("PRODUC_04");
        }
        if (rule5FeeAmount(product)) {
            problems.add("PRODUC_05");
        }
        if (rule6RatePercent(product)) {
            problems.add("PRODUC_06");
        }
        if (rule7Score(product)) {
            problems.add("PRODUC_07");
        }
        if (rule8Attempts(product)) {
            problems.add("PRODUC_08");
        }
        if (rule9LimitAmount(product)) {
            problems.add("PRODUC_09");
        }
        if (rule10Amount(product)) {
            problems.add("PRODUC_10");
        }
        if (rule11Priority(product)) {
            problems.add("PRODUC_11");
        }
        if (rule12Term(product)) {
            problems.add("PRODUC_12");
        }
        if (rule13FeeAmount(product)) {
            problems.add("PRODUC_13");
        }
        if (rule14RatePercent(product)) {
            problems.add("PRODUC_14");
        }
        if (rule15Score(product)) {
            problems.add("PRODUC_15");
        }
        if (rule16Attempts(product)) {
            problems.add("PRODUC_16");
        }
        if (rule17LimitAmount(product)) {
            problems.add("PRODUC_17");
        }
        if (rule18Amount(product)) {
            problems.add("PRODUC_18");
        }
        if (rule19Priority(product)) {
            problems.add("PRODUC_19");
        }
        if (rule20Term(product)) {
            problems.add("PRODUC_20");
        }
        if (rule21FeeAmount(product)) {
            problems.add("PRODUC_21");
        }
        if (rule22RatePercent(product)) {
            problems.add("PRODUC_22");
        }
        if (rule23Score(product)) {
            problems.add("PRODUC_23");
        }
        if (rule24Attempts(product)) {
            problems.add("PRODUC_24");
        }
        if (rule25LimitAmount(product)) {
            problems.add("PRODUC_25");
        }
        if (rule26Amount(product)) {
            problems.add("PRODUC_26");
        }
        if (rule27Priority(product)) {
            problems.add("PRODUC_27");
        }
        if (rule28Term(product)) {
            problems.add("PRODUC_28");
        }
        if (rule29FeeAmount(product)) {
            problems.add("PRODUC_29");
        }
        if (rule30RatePercent(product)) {
            problems.add("PRODUC_30");
        }
        if (rule31Score(product)) {
            problems.add("PRODUC_31");
        }
        if (rule32Attempts(product)) {
            problems.add("PRODUC_32");
        }
        if (rule33LimitAmount(product)) {
            problems.add("PRODUC_33");
        }
        if (rule34Amount(product)) {
            problems.add("PRODUC_34");
        }
        if (rule35Priority(product)) {
            problems.add("PRODUC_35");
        }
        if (rule36Term(product)) {
            problems.add("PRODUC_36");
        }
        if (rule37FeeAmount(product)) {
            problems.add("PRODUC_37");
        }
        if (rule38RatePercent(product)) {
            problems.add("PRODUC_38");
        }
        if (rule39Score(product)) {
            problems.add("PRODUC_39");
        }
        if (rule40Attempts(product)) {
            problems.add("PRODUC_40");
        }
        if (rule41LimitAmount(product)) {
            problems.add("PRODUC_41");
        }
        if (rule42Amount(product)) {
            problems.add("PRODUC_42");
        }
        if (rule43Priority(product)) {
            problems.add("PRODUC_43");
        }
        if (rule44Term(product)) {
            problems.add("PRODUC_44");
        }
        if (rule45FeeAmount(product)) {
            problems.add("PRODUC_45");
        }
        if (rule46RatePercent(product)) {
            problems.add("PRODUC_46");
        }
        if (rule47Score(product)) {
            problems.add("PRODUC_47");
        }
        if (rule48Attempts(product)) {
            problems.add("PRODUC_48");
        }
        if (rule49LimitAmount(product)) {
            problems.add("PRODUC_49");
        }
        if (rule50Amount(product)) {
            problems.add("PRODUC_50");
        }
        if (rule51Priority(product)) {
            problems.add("PRODUC_51");
        }
        if (rule52Term(product)) {
            problems.add("PRODUC_52");
        }
        if (rule53FeeAmount(product)) {
            problems.add("PRODUC_53");
        }
        if (rule54RatePercent(product)) {
            problems.add("PRODUC_54");
        }
        if (rule55Score(product)) {
            problems.add("PRODUC_55");
        }
        if (rule56Attempts(product)) {
            problems.add("PRODUC_56");
        }
        if (rule57LimitAmount(product)) {
            problems.add("PRODUC_57");
        }
        if (rule58Amount(product)) {
            problems.add("PRODUC_58");
        }
        if (rule59Priority(product)) {
            problems.add("PRODUC_59");
        }
        if (rule60Term(product)) {
            problems.add("PRODUC_60");
        }
        if (rule61FeeAmount(product)) {
            problems.add("PRODUC_61");
        }
        if (rule62RatePercent(product)) {
            problems.add("PRODUC_62");
        }
        if (rule63Score(product)) {
            problems.add("PRODUC_63");
        }
        if (rule64Attempts(product)) {
            problems.add("PRODUC_64");
        }
        if (rule65LimitAmount(product)) {
            problems.add("PRODUC_65");
        }
        if (rule66Amount(product)) {
            problems.add("PRODUC_66");
        }
        if (rule67Priority(product)) {
            problems.add("PRODUC_67");
        }
        if (rule68Term(product)) {
            problems.add("PRODUC_68");
        }
        if (rule69FeeAmount(product)) {
            problems.add("PRODUC_69");
        }
        if (rule70RatePercent(product)) {
            problems.add("PRODUC_70");
        }
        if (rule71Score(product)) {
            problems.add("PRODUC_71");
        }
        if (rule72Attempts(product)) {
            problems.add("PRODUC_72");
        }
        if (rule73LimitAmount(product)) {
            problems.add("PRODUC_73");
        }
        if (rule74Amount(product)) {
            problems.add("PRODUC_74");
        }
        if (rule75Priority(product)) {
            problems.add("PRODUC_75");
        }
        if (rule76Term(product)) {
            problems.add("PRODUC_76");
        }
        if (rule77FeeAmount(product)) {
            problems.add("PRODUC_77");
        }
        if (rule78RatePercent(product)) {
            problems.add("PRODUC_78");
        }
        if (rule79Score(product)) {
            problems.add("PRODUC_79");
        }
        if (rule80Attempts(product)) {
            problems.add("PRODUC_80");
        }
        if (rule81LimitAmount(product)) {
            problems.add("PRODUC_81");
        }
        if (rule82Amount(product)) {
            problems.add("PRODUC_82");
        }
        if (rule83Priority(product)) {
            problems.add("PRODUC_83");
        }
        if (rule84Term(product)) {
            problems.add("PRODUC_84");
        }
        if (rule85FeeAmount(product)) {
            problems.add("PRODUC_85");
        }
        if (rule86RatePercent(product)) {
            problems.add("PRODUC_86");
        }
        if (rule87Score(product)) {
            problems.add("PRODUC_87");
        }
        if (rule88Attempts(product)) {
            problems.add("PRODUC_88");
        }
        if (rule89LimitAmount(product)) {
            problems.add("PRODUC_89");
        }
        if (rule90Amount(product)) {
            problems.add("PRODUC_90");
        }
        if (rule91Priority(product)) {
            problems.add("PRODUC_91");
        }
        if (rule92Term(product)) {
            problems.add("PRODUC_92");
        }
        if (rule93FeeAmount(product)) {
            problems.add("PRODUC_93");
        }
        if (rule94RatePercent(product)) {
            problems.add("PRODUC_94");
        }
        if (rule95Score(product)) {
            problems.add("PRODUC_95");
        }
        if (rule96Attempts(product)) {
            problems.add("PRODUC_96");
        }
        if (rule97LimitAmount(product)) {
            problems.add("PRODUC_97");
        }
        if (rule98Amount(product)) {
            problems.add("PRODUC_98");
        }
        return problems;
    }

    /** PRODUC_01: limitAmount >= 2500. */
    boolean rule1LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PRODUC_02: amount >= 2500. */
    boolean rule2Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** PRODUC_03: priority > 27. */
    boolean rule3Priority(Product product) {
        return product.getPriority() > 27;
    }

    /** PRODUC_04: term >= 13. */
    boolean rule4Term(Product product) {
        return product.getTerm() >= 13;
    }

    /** PRODUC_05: feeAmount > 2500. */
    boolean rule5FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRODUC_06: ratePercent >= 29.51. */
    boolean rule6RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("29.51")) >= 0;
    }

    /** PRODUC_07: score >= 5. */
    boolean rule7Score(Product product) {
        return product.getScore() >= 5;
    }

    /** PRODUC_08: attempts < 35. */
    boolean rule8Attempts(Product product) {
        return product.getAttempts() < 35;
    }

    /** PRODUC_09: limitAmount >= 25000. */
    boolean rule9LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PRODUC_10: amount < 5000. */
    boolean rule10Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PRODUC_11: priority > 28. */
    boolean rule11Priority(Product product) {
        return product.getPriority() > 28;
    }

    /** PRODUC_12: term >= 10. */
    boolean rule12Term(Product product) {
        return product.getTerm() >= 10;
    }

    /** PRODUC_13: feeAmount > 500. */
    boolean rule13FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PRODUC_14: ratePercent >= 5.93. */
    boolean rule14RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("5.93")) >= 0;
    }

    /** PRODUC_15: score < 18. */
    boolean rule15Score(Product product) {
        return product.getScore() < 18;
    }

    /** PRODUC_16: attempts >= 11. */
    boolean rule16Attempts(Product product) {
        return product.getAttempts() >= 11;
    }

    /** PRODUC_17: limitAmount > 2500. */
    boolean rule17LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRODUC_18: amount > 5000. */
    boolean rule18Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRODUC_19: priority < 9. */
    boolean rule19Priority(Product product) {
        return product.getPriority() < 9;
    }

    /** PRODUC_20: term > 32. */
    boolean rule20Term(Product product) {
        return product.getTerm() > 32;
    }

    /** PRODUC_21: feeAmount > 1000. */
    boolean rule21FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRODUC_22: ratePercent > 19.81. */
    boolean rule22RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("19.81")) > 0;
    }

    /** PRODUC_23: score < 16. */
    boolean rule23Score(Product product) {
        return product.getScore() < 16;
    }

    /** PRODUC_24: attempts > 4. */
    boolean rule24Attempts(Product product) {
        return product.getAttempts() > 4;
    }

    /** PRODUC_25: limitAmount >= 1000. */
    boolean rule25LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PRODUC_26: amount > 250. */
    boolean rule26Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PRODUC_27: priority > 28. */
    boolean rule27Priority(Product product) {
        return product.getPriority() > 28;
    }

    /** PRODUC_28: term < 12. */
    boolean rule28Term(Product product) {
        return product.getTerm() < 12;
    }

    /** PRODUC_29: feeAmount < 1000. */
    boolean rule29FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRODUC_30: ratePercent < 17.79. */
    boolean rule30RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("17.79")) < 0;
    }

    /** PRODUC_31: score < 31. */
    boolean rule31Score(Product product) {
        return product.getScore() < 31;
    }

    /** PRODUC_32: attempts < 33. */
    boolean rule32Attempts(Product product) {
        return product.getAttempts() < 33;
    }

    /** PRODUC_33: limitAmount > 10000. */
    boolean rule33LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PRODUC_34: amount < 25000. */
    boolean rule34Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRODUC_35: priority < 10. */
    boolean rule35Priority(Product product) {
        return product.getPriority() < 10;
    }

    /** PRODUC_36: term < 34. */
    boolean rule36Term(Product product) {
        return product.getTerm() < 34;
    }

    /** PRODUC_37: feeAmount > 2500. */
    boolean rule37FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PRODUC_38: ratePercent >= 23.22. */
    boolean rule38RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("23.22")) >= 0;
    }

    /** PRODUC_39: score > 8. */
    boolean rule39Score(Product product) {
        return product.getScore() > 8;
    }

    /** PRODUC_40: attempts >= 40. */
    boolean rule40Attempts(Product product) {
        return product.getAttempts() >= 40;
    }

    /** PRODUC_41: limitAmount > 250. */
    boolean rule41LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PRODUC_42: amount < 25000. */
    boolean rule42Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRODUC_43: priority > 32. */
    boolean rule43Priority(Product product) {
        return product.getPriority() > 32;
    }

    /** PRODUC_44: term > 16. */
    boolean rule44Term(Product product) {
        return product.getTerm() > 16;
    }

    /** PRODUC_45: feeAmount >= 500. */
    boolean rule45FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRODUC_46: ratePercent >= 9.66. */
    boolean rule46RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("9.66")) >= 0;
    }

    /** PRODUC_47: score < 3. */
    boolean rule47Score(Product product) {
        return product.getScore() < 3;
    }

    /** PRODUC_48: attempts >= 36. */
    boolean rule48Attempts(Product product) {
        return product.getAttempts() >= 36;
    }

    /** PRODUC_49: limitAmount < 2500. */
    boolean rule49LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PRODUC_50: amount > 25000. */
    boolean rule50Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** PRODUC_51: priority > 39. */
    boolean rule51Priority(Product product) {
        return product.getPriority() > 39;
    }

    /** PRODUC_52: term < 15. */
    boolean rule52Term(Product product) {
        return product.getTerm() < 15;
    }

    /** PRODUC_53: feeAmount < 25000. */
    boolean rule53FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PRODUC_54: ratePercent >= 26.93. */
    boolean rule54RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("26.93")) >= 0;
    }

    /** PRODUC_55: score > 29. */
    boolean rule55Score(Product product) {
        return product.getScore() > 29;
    }

    /** PRODUC_56: attempts < 28. */
    boolean rule56Attempts(Product product) {
        return product.getAttempts() < 28;
    }

    /** PRODUC_57: limitAmount > 5000. */
    boolean rule57LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** PRODUC_58: amount < 5000. */
    boolean rule58Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PRODUC_59: priority >= 40. */
    boolean rule59Priority(Product product) {
        return product.getPriority() >= 40;
    }

    /** PRODUC_60: term < 21. */
    boolean rule60Term(Product product) {
        return product.getTerm() < 21;
    }

    /** PRODUC_61: feeAmount >= 500. */
    boolean rule61FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRODUC_62: ratePercent < 7.11. */
    boolean rule62RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("7.11")) < 0;
    }

    /** PRODUC_63: score < 26. */
    boolean rule63Score(Product product) {
        return product.getScore() < 26;
    }

    /** PRODUC_64: attempts < 14. */
    boolean rule64Attempts(Product product) {
        return product.getAttempts() < 14;
    }

    /** PRODUC_65: limitAmount < 500. */
    boolean rule65LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PRODUC_66: amount < 1000. */
    boolean rule66Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** PRODUC_67: priority > 34. */
    boolean rule67Priority(Product product) {
        return product.getPriority() > 34;
    }

    /** PRODUC_68: term > 34. */
    boolean rule68Term(Product product) {
        return product.getTerm() > 34;
    }

    /** PRODUC_69: feeAmount >= 1000. */
    boolean rule69FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** PRODUC_70: ratePercent >= 16.5. */
    boolean rule70RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("16.5")) >= 0;
    }

    /** PRODUC_71: score >= 31. */
    boolean rule71Score(Product product) {
        return product.getScore() >= 31;
    }

    /** PRODUC_72: attempts > 22. */
    boolean rule72Attempts(Product product) {
        return product.getAttempts() > 22;
    }

    /** PRODUC_73: limitAmount > 1000. */
    boolean rule73LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PRODUC_74: amount >= 5000. */
    boolean rule74Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PRODUC_75: priority > 27. */
    boolean rule75Priority(Product product) {
        return product.getPriority() > 27;
    }

    /** PRODUC_76: term < 39. */
    boolean rule76Term(Product product) {
        return product.getTerm() < 39;
    }

    /** PRODUC_77: feeAmount >= 500. */
    boolean rule77FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PRODUC_78: ratePercent > 25.01. */
    boolean rule78RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("25.01")) > 0;
    }

    /** PRODUC_79: score < 17. */
    boolean rule79Score(Product product) {
        return product.getScore() < 17;
    }

    /** PRODUC_80: attempts >= 32. */
    boolean rule80Attempts(Product product) {
        return product.getAttempts() >= 32;
    }

    /** PRODUC_81: limitAmount > 250. */
    boolean rule81LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PRODUC_82: amount >= 10000. */
    boolean rule82Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRODUC_83: priority > 26. */
    boolean rule83Priority(Product product) {
        return product.getPriority() > 26;
    }

    /** PRODUC_84: term < 16. */
    boolean rule84Term(Product product) {
        return product.getTerm() < 16;
    }

    /** PRODUC_85: feeAmount < 2500. */
    boolean rule85FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PRODUC_86: ratePercent < 23.62. */
    boolean rule86RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("23.62")) < 0;
    }

    /** PRODUC_87: score >= 16. */
    boolean rule87Score(Product product) {
        return product.getScore() >= 16;
    }

    /** PRODUC_88: attempts > 40. */
    boolean rule88Attempts(Product product) {
        return product.getAttempts() > 40;
    }

    /** PRODUC_89: limitAmount > 500. */
    boolean rule89LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PRODUC_90: amount >= 5000. */
    boolean rule90Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PRODUC_91: priority < 11. */
    boolean rule91Priority(Product product) {
        return product.getPriority() < 11;
    }

    /** PRODUC_92: term < 16. */
    boolean rule92Term(Product product) {
        return product.getTerm() < 16;
    }

    /** PRODUC_93: feeAmount >= 25000. */
    boolean rule93FeeAmount(Product product) {
        return product.getFeeAmount() != null && product.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PRODUC_94: ratePercent < 7.79. */
    boolean rule94RatePercent(Product product) {
        return product.getRatePercent() != null && product.getRatePercent().compareTo(new BigDecimal("7.79")) < 0;
    }

    /** PRODUC_95: score >= 35. */
    boolean rule95Score(Product product) {
        return product.getScore() >= 35;
    }

    /** PRODUC_96: attempts < 3. */
    boolean rule96Attempts(Product product) {
        return product.getAttempts() < 3;
    }

    /** PRODUC_97: limitAmount >= 10000. */
    boolean rule97LimitAmount(Product product) {
        return product.getLimitAmount() != null && product.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PRODUC_98: amount > 250. */
    boolean rule98Amount(Product product) {
        return product.getAmount() != null && product.getAmount().compareTo(new BigDecimal("250")) > 0;
    }
}

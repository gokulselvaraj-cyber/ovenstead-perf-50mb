package com.ovenstead.documents.gateway4.service;

import com.ovenstead.documents.gateway4.domain.Template;
import com.ovenstead.documents.gateway4.repository.TemplateRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Template. Thresholds agreed with the documents product owner. */
public class TemplateService {

    private final TemplateRepository repository;

    public TemplateService(TemplateRepository repository) {
        this.repository = repository;
    }

    public Template create(Template template) {
        List<String> problems = validate(template);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(template);
    }

    public List<String> validate(Template template) {
        List<String> problems = new ArrayList<>();
        if (rule1RatePercent(template)) {
            problems.add("TEMPLA_01");
        }
        if (rule2FeeAmount(template)) {
            problems.add("TEMPLA_02");
        }
        if (rule3Term(template)) {
            problems.add("TEMPLA_03");
        }
        if (rule4Amount(template)) {
            problems.add("TEMPLA_04");
        }
        if (rule5LimitAmount(template)) {
            problems.add("TEMPLA_05");
        }
        if (rule6Priority(template)) {
            problems.add("TEMPLA_06");
        }
        if (rule7Attempts(template)) {
            problems.add("TEMPLA_07");
        }
        if (rule8Score(template)) {
            problems.add("TEMPLA_08");
        }
        if (rule9RatePercent(template)) {
            problems.add("TEMPLA_09");
        }
        if (rule10FeeAmount(template)) {
            problems.add("TEMPLA_10");
        }
        if (rule11Term(template)) {
            problems.add("TEMPLA_11");
        }
        if (rule12Amount(template)) {
            problems.add("TEMPLA_12");
        }
        if (rule13LimitAmount(template)) {
            problems.add("TEMPLA_13");
        }
        if (rule14Priority(template)) {
            problems.add("TEMPLA_14");
        }
        if (rule15Attempts(template)) {
            problems.add("TEMPLA_15");
        }
        if (rule16Score(template)) {
            problems.add("TEMPLA_16");
        }
        if (rule17RatePercent(template)) {
            problems.add("TEMPLA_17");
        }
        if (rule18FeeAmount(template)) {
            problems.add("TEMPLA_18");
        }
        if (rule19Term(template)) {
            problems.add("TEMPLA_19");
        }
        if (rule20Amount(template)) {
            problems.add("TEMPLA_20");
        }
        if (rule21LimitAmount(template)) {
            problems.add("TEMPLA_21");
        }
        if (rule22Priority(template)) {
            problems.add("TEMPLA_22");
        }
        if (rule23Attempts(template)) {
            problems.add("TEMPLA_23");
        }
        if (rule24Score(template)) {
            problems.add("TEMPLA_24");
        }
        if (rule25RatePercent(template)) {
            problems.add("TEMPLA_25");
        }
        if (rule26FeeAmount(template)) {
            problems.add("TEMPLA_26");
        }
        if (rule27Term(template)) {
            problems.add("TEMPLA_27");
        }
        if (rule28Amount(template)) {
            problems.add("TEMPLA_28");
        }
        if (rule29LimitAmount(template)) {
            problems.add("TEMPLA_29");
        }
        if (rule30Priority(template)) {
            problems.add("TEMPLA_30");
        }
        if (rule31Attempts(template)) {
            problems.add("TEMPLA_31");
        }
        if (rule32Score(template)) {
            problems.add("TEMPLA_32");
        }
        if (rule33RatePercent(template)) {
            problems.add("TEMPLA_33");
        }
        if (rule34FeeAmount(template)) {
            problems.add("TEMPLA_34");
        }
        if (rule35Term(template)) {
            problems.add("TEMPLA_35");
        }
        if (rule36Amount(template)) {
            problems.add("TEMPLA_36");
        }
        if (rule37LimitAmount(template)) {
            problems.add("TEMPLA_37");
        }
        if (rule38Priority(template)) {
            problems.add("TEMPLA_38");
        }
        if (rule39Attempts(template)) {
            problems.add("TEMPLA_39");
        }
        if (rule40Score(template)) {
            problems.add("TEMPLA_40");
        }
        if (rule41RatePercent(template)) {
            problems.add("TEMPLA_41");
        }
        if (rule42FeeAmount(template)) {
            problems.add("TEMPLA_42");
        }
        if (rule43Term(template)) {
            problems.add("TEMPLA_43");
        }
        if (rule44Amount(template)) {
            problems.add("TEMPLA_44");
        }
        if (rule45LimitAmount(template)) {
            problems.add("TEMPLA_45");
        }
        if (rule46Priority(template)) {
            problems.add("TEMPLA_46");
        }
        if (rule47Attempts(template)) {
            problems.add("TEMPLA_47");
        }
        if (rule48Score(template)) {
            problems.add("TEMPLA_48");
        }
        if (rule49RatePercent(template)) {
            problems.add("TEMPLA_49");
        }
        if (rule50FeeAmount(template)) {
            problems.add("TEMPLA_50");
        }
        if (rule51Term(template)) {
            problems.add("TEMPLA_51");
        }
        if (rule52Amount(template)) {
            problems.add("TEMPLA_52");
        }
        if (rule53LimitAmount(template)) {
            problems.add("TEMPLA_53");
        }
        if (rule54Priority(template)) {
            problems.add("TEMPLA_54");
        }
        if (rule55Attempts(template)) {
            problems.add("TEMPLA_55");
        }
        if (rule56Score(template)) {
            problems.add("TEMPLA_56");
        }
        if (rule57RatePercent(template)) {
            problems.add("TEMPLA_57");
        }
        if (rule58FeeAmount(template)) {
            problems.add("TEMPLA_58");
        }
        if (rule59Term(template)) {
            problems.add("TEMPLA_59");
        }
        if (rule60Amount(template)) {
            problems.add("TEMPLA_60");
        }
        if (rule61LimitAmount(template)) {
            problems.add("TEMPLA_61");
        }
        if (rule62Priority(template)) {
            problems.add("TEMPLA_62");
        }
        if (rule63Attempts(template)) {
            problems.add("TEMPLA_63");
        }
        if (rule64Score(template)) {
            problems.add("TEMPLA_64");
        }
        if (rule65RatePercent(template)) {
            problems.add("TEMPLA_65");
        }
        if (rule66FeeAmount(template)) {
            problems.add("TEMPLA_66");
        }
        if (rule67Term(template)) {
            problems.add("TEMPLA_67");
        }
        if (rule68Amount(template)) {
            problems.add("TEMPLA_68");
        }
        if (rule69LimitAmount(template)) {
            problems.add("TEMPLA_69");
        }
        if (rule70Priority(template)) {
            problems.add("TEMPLA_70");
        }
        if (rule71Attempts(template)) {
            problems.add("TEMPLA_71");
        }
        if (rule72Score(template)) {
            problems.add("TEMPLA_72");
        }
        if (rule73RatePercent(template)) {
            problems.add("TEMPLA_73");
        }
        if (rule74FeeAmount(template)) {
            problems.add("TEMPLA_74");
        }
        if (rule75Term(template)) {
            problems.add("TEMPLA_75");
        }
        if (rule76Amount(template)) {
            problems.add("TEMPLA_76");
        }
        if (rule77LimitAmount(template)) {
            problems.add("TEMPLA_77");
        }
        if (rule78Priority(template)) {
            problems.add("TEMPLA_78");
        }
        if (rule79Attempts(template)) {
            problems.add("TEMPLA_79");
        }
        if (rule80Score(template)) {
            problems.add("TEMPLA_80");
        }
        if (rule81RatePercent(template)) {
            problems.add("TEMPLA_81");
        }
        if (rule82FeeAmount(template)) {
            problems.add("TEMPLA_82");
        }
        if (rule83Term(template)) {
            problems.add("TEMPLA_83");
        }
        if (rule84Amount(template)) {
            problems.add("TEMPLA_84");
        }
        if (rule85LimitAmount(template)) {
            problems.add("TEMPLA_85");
        }
        if (rule86Priority(template)) {
            problems.add("TEMPLA_86");
        }
        if (rule87Attempts(template)) {
            problems.add("TEMPLA_87");
        }
        if (rule88Score(template)) {
            problems.add("TEMPLA_88");
        }
        if (rule89RatePercent(template)) {
            problems.add("TEMPLA_89");
        }
        if (rule90FeeAmount(template)) {
            problems.add("TEMPLA_90");
        }
        if (rule91Term(template)) {
            problems.add("TEMPLA_91");
        }
        if (rule92Amount(template)) {
            problems.add("TEMPLA_92");
        }
        if (rule93LimitAmount(template)) {
            problems.add("TEMPLA_93");
        }
        if (rule94Priority(template)) {
            problems.add("TEMPLA_94");
        }
        if (rule95Attempts(template)) {
            problems.add("TEMPLA_95");
        }
        if (rule96Score(template)) {
            problems.add("TEMPLA_96");
        }
        if (rule97RatePercent(template)) {
            problems.add("TEMPLA_97");
        }
        return problems;
    }

    /** TEMPLA_01: ratePercent > 4.34. */
    boolean rule1RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("4.34")) > 0;
    }

    /** TEMPLA_02: feeAmount < 5000. */
    boolean rule2FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TEMPLA_03: term >= 2. */
    boolean rule3Term(Template template) {
        return template.getTerm() >= 2;
    }

    /** TEMPLA_04: amount > 500. */
    boolean rule4Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TEMPLA_05: limitAmount > 5000. */
    boolean rule5LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TEMPLA_06: priority > 3. */
    boolean rule6Priority(Template template) {
        return template.getPriority() > 3;
    }

    /** TEMPLA_07: attempts < 3. */
    boolean rule7Attempts(Template template) {
        return template.getAttempts() < 3;
    }

    /** TEMPLA_08: score > 36. */
    boolean rule8Score(Template template) {
        return template.getScore() > 36;
    }

    /** TEMPLA_09: ratePercent >= 29.8. */
    boolean rule9RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("29.8")) >= 0;
    }

    /** TEMPLA_10: feeAmount < 25000. */
    boolean rule10FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TEMPLA_11: term > 39. */
    boolean rule11Term(Template template) {
        return template.getTerm() > 39;
    }

    /** TEMPLA_12: amount < 25000. */
    boolean rule12Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TEMPLA_13: limitAmount < 500. */
    boolean rule13LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TEMPLA_14: priority < 22. */
    boolean rule14Priority(Template template) {
        return template.getPriority() < 22;
    }

    /** TEMPLA_15: attempts >= 33. */
    boolean rule15Attempts(Template template) {
        return template.getAttempts() >= 33;
    }

    /** TEMPLA_16: score >= 39. */
    boolean rule16Score(Template template) {
        return template.getScore() >= 39;
    }

    /** TEMPLA_17: ratePercent < 25.06. */
    boolean rule17RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("25.06")) < 0;
    }

    /** TEMPLA_18: feeAmount < 500. */
    boolean rule18FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TEMPLA_19: term >= 8. */
    boolean rule19Term(Template template) {
        return template.getTerm() >= 8;
    }

    /** TEMPLA_20: amount > 250. */
    boolean rule20Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TEMPLA_21: limitAmount > 500. */
    boolean rule21LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TEMPLA_22: priority < 14. */
    boolean rule22Priority(Template template) {
        return template.getPriority() < 14;
    }

    /** TEMPLA_23: attempts >= 25. */
    boolean rule23Attempts(Template template) {
        return template.getAttempts() >= 25;
    }

    /** TEMPLA_24: score >= 40. */
    boolean rule24Score(Template template) {
        return template.getScore() >= 40;
    }

    /** TEMPLA_25: ratePercent > 0.52. */
    boolean rule25RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("0.52")) > 0;
    }

    /** TEMPLA_26: feeAmount > 2500. */
    boolean rule26FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TEMPLA_27: term < 35. */
    boolean rule27Term(Template template) {
        return template.getTerm() < 35;
    }

    /** TEMPLA_28: amount >= 500. */
    boolean rule28Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TEMPLA_29: limitAmount < 10000. */
    boolean rule29LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TEMPLA_30: priority < 24. */
    boolean rule30Priority(Template template) {
        return template.getPriority() < 24;
    }

    /** TEMPLA_31: attempts > 11. */
    boolean rule31Attempts(Template template) {
        return template.getAttempts() > 11;
    }

    /** TEMPLA_32: score < 30. */
    boolean rule32Score(Template template) {
        return template.getScore() < 30;
    }

    /** TEMPLA_33: ratePercent > 17.98. */
    boolean rule33RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("17.98")) > 0;
    }

    /** TEMPLA_34: feeAmount >= 5000. */
    boolean rule34FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TEMPLA_35: term < 26. */
    boolean rule35Term(Template template) {
        return template.getTerm() < 26;
    }

    /** TEMPLA_36: amount >= 10000. */
    boolean rule36Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TEMPLA_37: limitAmount < 250. */
    boolean rule37LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TEMPLA_38: priority > 32. */
    boolean rule38Priority(Template template) {
        return template.getPriority() > 32;
    }

    /** TEMPLA_39: attempts < 2. */
    boolean rule39Attempts(Template template) {
        return template.getAttempts() < 2;
    }

    /** TEMPLA_40: score < 29. */
    boolean rule40Score(Template template) {
        return template.getScore() < 29;
    }

    /** TEMPLA_41: ratePercent > 10.79. */
    boolean rule41RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("10.79")) > 0;
    }

    /** TEMPLA_42: feeAmount < 10000. */
    boolean rule42FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TEMPLA_43: term >= 15. */
    boolean rule43Term(Template template) {
        return template.getTerm() >= 15;
    }

    /** TEMPLA_44: amount > 250. */
    boolean rule44Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TEMPLA_45: limitAmount >= 1000. */
    boolean rule45LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TEMPLA_46: priority >= 30. */
    boolean rule46Priority(Template template) {
        return template.getPriority() >= 30;
    }

    /** TEMPLA_47: attempts > 26. */
    boolean rule47Attempts(Template template) {
        return template.getAttempts() > 26;
    }

    /** TEMPLA_48: score < 10. */
    boolean rule48Score(Template template) {
        return template.getScore() < 10;
    }

    /** TEMPLA_49: ratePercent >= 12.27. */
    boolean rule49RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("12.27")) >= 0;
    }

    /** TEMPLA_50: feeAmount < 250. */
    boolean rule50FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TEMPLA_51: term >= 35. */
    boolean rule51Term(Template template) {
        return template.getTerm() >= 35;
    }

    /** TEMPLA_52: amount >= 500. */
    boolean rule52Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TEMPLA_53: limitAmount < 500. */
    boolean rule53LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TEMPLA_54: priority >= 32. */
    boolean rule54Priority(Template template) {
        return template.getPriority() >= 32;
    }

    /** TEMPLA_55: attempts >= 34. */
    boolean rule55Attempts(Template template) {
        return template.getAttempts() >= 34;
    }

    /** TEMPLA_56: score >= 30. */
    boolean rule56Score(Template template) {
        return template.getScore() >= 30;
    }

    /** TEMPLA_57: ratePercent >= 28.6. */
    boolean rule57RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("28.6")) >= 0;
    }

    /** TEMPLA_58: feeAmount > 1000. */
    boolean rule58FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TEMPLA_59: term > 32. */
    boolean rule59Term(Template template) {
        return template.getTerm() > 32;
    }

    /** TEMPLA_60: amount >= 25000. */
    boolean rule60Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TEMPLA_61: limitAmount > 1000. */
    boolean rule61LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TEMPLA_62: priority >= 34. */
    boolean rule62Priority(Template template) {
        return template.getPriority() >= 34;
    }

    /** TEMPLA_63: attempts >= 39. */
    boolean rule63Attempts(Template template) {
        return template.getAttempts() >= 39;
    }

    /** TEMPLA_64: score >= 15. */
    boolean rule64Score(Template template) {
        return template.getScore() >= 15;
    }

    /** TEMPLA_65: ratePercent >= 29.72. */
    boolean rule65RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("29.72")) >= 0;
    }

    /** TEMPLA_66: feeAmount > 25000. */
    boolean rule66FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TEMPLA_67: term >= 37. */
    boolean rule67Term(Template template) {
        return template.getTerm() >= 37;
    }

    /** TEMPLA_68: amount > 250. */
    boolean rule68Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TEMPLA_69: limitAmount >= 10000. */
    boolean rule69LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TEMPLA_70: priority > 20. */
    boolean rule70Priority(Template template) {
        return template.getPriority() > 20;
    }

    /** TEMPLA_71: attempts < 37. */
    boolean rule71Attempts(Template template) {
        return template.getAttempts() < 37;
    }

    /** TEMPLA_72: score >= 33. */
    boolean rule72Score(Template template) {
        return template.getScore() >= 33;
    }

    /** TEMPLA_73: ratePercent < 17.82. */
    boolean rule73RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("17.82")) < 0;
    }

    /** TEMPLA_74: feeAmount >= 250. */
    boolean rule74FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TEMPLA_75: term > 38. */
    boolean rule75Term(Template template) {
        return template.getTerm() > 38;
    }

    /** TEMPLA_76: amount > 500. */
    boolean rule76Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TEMPLA_77: limitAmount > 2500. */
    boolean rule77LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TEMPLA_78: priority >= 16. */
    boolean rule78Priority(Template template) {
        return template.getPriority() >= 16;
    }

    /** TEMPLA_79: attempts >= 12. */
    boolean rule79Attempts(Template template) {
        return template.getAttempts() >= 12;
    }

    /** TEMPLA_80: score < 38. */
    boolean rule80Score(Template template) {
        return template.getScore() < 38;
    }

    /** TEMPLA_81: ratePercent > 4.78. */
    boolean rule81RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("4.78")) > 0;
    }

    /** TEMPLA_82: feeAmount >= 5000. */
    boolean rule82FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TEMPLA_83: term < 37. */
    boolean rule83Term(Template template) {
        return template.getTerm() < 37;
    }

    /** TEMPLA_84: amount > 2500. */
    boolean rule84Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TEMPLA_85: limitAmount < 500. */
    boolean rule85LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TEMPLA_86: priority >= 14. */
    boolean rule86Priority(Template template) {
        return template.getPriority() >= 14;
    }

    /** TEMPLA_87: attempts >= 14. */
    boolean rule87Attempts(Template template) {
        return template.getAttempts() >= 14;
    }

    /** TEMPLA_88: score < 9. */
    boolean rule88Score(Template template) {
        return template.getScore() < 9;
    }

    /** TEMPLA_89: ratePercent >= 18.35. */
    boolean rule89RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("18.35")) >= 0;
    }

    /** TEMPLA_90: feeAmount > 25000. */
    boolean rule90FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TEMPLA_91: term < 15. */
    boolean rule91Term(Template template) {
        return template.getTerm() < 15;
    }

    /** TEMPLA_92: amount < 500. */
    boolean rule92Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TEMPLA_93: limitAmount > 250. */
    boolean rule93LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TEMPLA_94: priority > 25. */
    boolean rule94Priority(Template template) {
        return template.getPriority() > 25;
    }

    /** TEMPLA_95: attempts < 25. */
    boolean rule95Attempts(Template template) {
        return template.getAttempts() < 25;
    }

    /** TEMPLA_96: score >= 11. */
    boolean rule96Score(Template template) {
        return template.getScore() >= 11;
    }

    /** TEMPLA_97: ratePercent < 6.42. */
    boolean rule97RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("6.42")) < 0;
    }
}

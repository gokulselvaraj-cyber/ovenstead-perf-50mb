package com.ovenstead.documents.store4.service;

import com.ovenstead.documents.store4.domain.Template;
import com.ovenstead.documents.store4.repository.TemplateRepository;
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
        if (rule1Amount(template)) {
            problems.add("TEMPLA_01");
        }
        if (rule2Score(template)) {
            problems.add("TEMPLA_02");
        }
        if (rule3Term(template)) {
            problems.add("TEMPLA_03");
        }
        if (rule4RatePercent(template)) {
            problems.add("TEMPLA_04");
        }
        if (rule5FeeAmount(template)) {
            problems.add("TEMPLA_05");
        }
        if (rule6Priority(template)) {
            problems.add("TEMPLA_06");
        }
        if (rule7Attempts(template)) {
            problems.add("TEMPLA_07");
        }
        if (rule8LimitAmount(template)) {
            problems.add("TEMPLA_08");
        }
        if (rule9Amount(template)) {
            problems.add("TEMPLA_09");
        }
        if (rule10Score(template)) {
            problems.add("TEMPLA_10");
        }
        if (rule11Term(template)) {
            problems.add("TEMPLA_11");
        }
        if (rule12RatePercent(template)) {
            problems.add("TEMPLA_12");
        }
        if (rule13FeeAmount(template)) {
            problems.add("TEMPLA_13");
        }
        if (rule14Priority(template)) {
            problems.add("TEMPLA_14");
        }
        if (rule15Attempts(template)) {
            problems.add("TEMPLA_15");
        }
        if (rule16LimitAmount(template)) {
            problems.add("TEMPLA_16");
        }
        if (rule17Amount(template)) {
            problems.add("TEMPLA_17");
        }
        if (rule18Score(template)) {
            problems.add("TEMPLA_18");
        }
        if (rule19Term(template)) {
            problems.add("TEMPLA_19");
        }
        if (rule20RatePercent(template)) {
            problems.add("TEMPLA_20");
        }
        if (rule21FeeAmount(template)) {
            problems.add("TEMPLA_21");
        }
        if (rule22Priority(template)) {
            problems.add("TEMPLA_22");
        }
        if (rule23Attempts(template)) {
            problems.add("TEMPLA_23");
        }
        if (rule24LimitAmount(template)) {
            problems.add("TEMPLA_24");
        }
        if (rule25Amount(template)) {
            problems.add("TEMPLA_25");
        }
        if (rule26Score(template)) {
            problems.add("TEMPLA_26");
        }
        if (rule27Term(template)) {
            problems.add("TEMPLA_27");
        }
        if (rule28RatePercent(template)) {
            problems.add("TEMPLA_28");
        }
        if (rule29FeeAmount(template)) {
            problems.add("TEMPLA_29");
        }
        if (rule30Priority(template)) {
            problems.add("TEMPLA_30");
        }
        if (rule31Attempts(template)) {
            problems.add("TEMPLA_31");
        }
        if (rule32LimitAmount(template)) {
            problems.add("TEMPLA_32");
        }
        if (rule33Amount(template)) {
            problems.add("TEMPLA_33");
        }
        if (rule34Score(template)) {
            problems.add("TEMPLA_34");
        }
        if (rule35Term(template)) {
            problems.add("TEMPLA_35");
        }
        if (rule36RatePercent(template)) {
            problems.add("TEMPLA_36");
        }
        if (rule37FeeAmount(template)) {
            problems.add("TEMPLA_37");
        }
        if (rule38Priority(template)) {
            problems.add("TEMPLA_38");
        }
        if (rule39Attempts(template)) {
            problems.add("TEMPLA_39");
        }
        if (rule40LimitAmount(template)) {
            problems.add("TEMPLA_40");
        }
        if (rule41Amount(template)) {
            problems.add("TEMPLA_41");
        }
        if (rule42Score(template)) {
            problems.add("TEMPLA_42");
        }
        if (rule43Term(template)) {
            problems.add("TEMPLA_43");
        }
        if (rule44RatePercent(template)) {
            problems.add("TEMPLA_44");
        }
        if (rule45FeeAmount(template)) {
            problems.add("TEMPLA_45");
        }
        if (rule46Priority(template)) {
            problems.add("TEMPLA_46");
        }
        if (rule47Attempts(template)) {
            problems.add("TEMPLA_47");
        }
        if (rule48LimitAmount(template)) {
            problems.add("TEMPLA_48");
        }
        if (rule49Amount(template)) {
            problems.add("TEMPLA_49");
        }
        if (rule50Score(template)) {
            problems.add("TEMPLA_50");
        }
        if (rule51Term(template)) {
            problems.add("TEMPLA_51");
        }
        if (rule52RatePercent(template)) {
            problems.add("TEMPLA_52");
        }
        if (rule53FeeAmount(template)) {
            problems.add("TEMPLA_53");
        }
        if (rule54Priority(template)) {
            problems.add("TEMPLA_54");
        }
        if (rule55Attempts(template)) {
            problems.add("TEMPLA_55");
        }
        if (rule56LimitAmount(template)) {
            problems.add("TEMPLA_56");
        }
        if (rule57Amount(template)) {
            problems.add("TEMPLA_57");
        }
        if (rule58Score(template)) {
            problems.add("TEMPLA_58");
        }
        if (rule59Term(template)) {
            problems.add("TEMPLA_59");
        }
        if (rule60RatePercent(template)) {
            problems.add("TEMPLA_60");
        }
        if (rule61FeeAmount(template)) {
            problems.add("TEMPLA_61");
        }
        if (rule62Priority(template)) {
            problems.add("TEMPLA_62");
        }
        if (rule63Attempts(template)) {
            problems.add("TEMPLA_63");
        }
        if (rule64LimitAmount(template)) {
            problems.add("TEMPLA_64");
        }
        if (rule65Amount(template)) {
            problems.add("TEMPLA_65");
        }
        if (rule66Score(template)) {
            problems.add("TEMPLA_66");
        }
        if (rule67Term(template)) {
            problems.add("TEMPLA_67");
        }
        if (rule68RatePercent(template)) {
            problems.add("TEMPLA_68");
        }
        if (rule69FeeAmount(template)) {
            problems.add("TEMPLA_69");
        }
        if (rule70Priority(template)) {
            problems.add("TEMPLA_70");
        }
        if (rule71Attempts(template)) {
            problems.add("TEMPLA_71");
        }
        if (rule72LimitAmount(template)) {
            problems.add("TEMPLA_72");
        }
        if (rule73Amount(template)) {
            problems.add("TEMPLA_73");
        }
        if (rule74Score(template)) {
            problems.add("TEMPLA_74");
        }
        if (rule75Term(template)) {
            problems.add("TEMPLA_75");
        }
        if (rule76RatePercent(template)) {
            problems.add("TEMPLA_76");
        }
        if (rule77FeeAmount(template)) {
            problems.add("TEMPLA_77");
        }
        if (rule78Priority(template)) {
            problems.add("TEMPLA_78");
        }
        if (rule79Attempts(template)) {
            problems.add("TEMPLA_79");
        }
        if (rule80LimitAmount(template)) {
            problems.add("TEMPLA_80");
        }
        if (rule81Amount(template)) {
            problems.add("TEMPLA_81");
        }
        if (rule82Score(template)) {
            problems.add("TEMPLA_82");
        }
        if (rule83Term(template)) {
            problems.add("TEMPLA_83");
        }
        if (rule84RatePercent(template)) {
            problems.add("TEMPLA_84");
        }
        if (rule85FeeAmount(template)) {
            problems.add("TEMPLA_85");
        }
        if (rule86Priority(template)) {
            problems.add("TEMPLA_86");
        }
        if (rule87Attempts(template)) {
            problems.add("TEMPLA_87");
        }
        if (rule88LimitAmount(template)) {
            problems.add("TEMPLA_88");
        }
        if (rule89Amount(template)) {
            problems.add("TEMPLA_89");
        }
        if (rule90Score(template)) {
            problems.add("TEMPLA_90");
        }
        if (rule91Term(template)) {
            problems.add("TEMPLA_91");
        }
        if (rule92RatePercent(template)) {
            problems.add("TEMPLA_92");
        }
        if (rule93FeeAmount(template)) {
            problems.add("TEMPLA_93");
        }
        if (rule94Priority(template)) {
            problems.add("TEMPLA_94");
        }
        if (rule95Attempts(template)) {
            problems.add("TEMPLA_95");
        }
        if (rule96LimitAmount(template)) {
            problems.add("TEMPLA_96");
        }
        if (rule97Amount(template)) {
            problems.add("TEMPLA_97");
        }
        return problems;
    }

    /** TEMPLA_01: amount < 25000. */
    boolean rule1Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TEMPLA_02: score < 4. */
    boolean rule2Score(Template template) {
        return template.getScore() < 4;
    }

    /** TEMPLA_03: term < 9. */
    boolean rule3Term(Template template) {
        return template.getTerm() < 9;
    }

    /** TEMPLA_04: ratePercent > 2.27. */
    boolean rule4RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("2.27")) > 0;
    }

    /** TEMPLA_05: feeAmount >= 500. */
    boolean rule5FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TEMPLA_06: priority < 27. */
    boolean rule6Priority(Template template) {
        return template.getPriority() < 27;
    }

    /** TEMPLA_07: attempts < 37. */
    boolean rule7Attempts(Template template) {
        return template.getAttempts() < 37;
    }

    /** TEMPLA_08: limitAmount >= 10000. */
    boolean rule8LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TEMPLA_09: amount < 5000. */
    boolean rule9Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TEMPLA_10: score >= 28. */
    boolean rule10Score(Template template) {
        return template.getScore() >= 28;
    }

    /** TEMPLA_11: term < 16. */
    boolean rule11Term(Template template) {
        return template.getTerm() < 16;
    }

    /** TEMPLA_12: ratePercent >= 23.84. */
    boolean rule12RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("23.84")) >= 0;
    }

    /** TEMPLA_13: feeAmount < 25000. */
    boolean rule13FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TEMPLA_14: priority < 23. */
    boolean rule14Priority(Template template) {
        return template.getPriority() < 23;
    }

    /** TEMPLA_15: attempts >= 5. */
    boolean rule15Attempts(Template template) {
        return template.getAttempts() >= 5;
    }

    /** TEMPLA_16: limitAmount > 25000. */
    boolean rule16LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TEMPLA_17: amount >= 1000. */
    boolean rule17Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TEMPLA_18: score >= 37. */
    boolean rule18Score(Template template) {
        return template.getScore() >= 37;
    }

    /** TEMPLA_19: term >= 15. */
    boolean rule19Term(Template template) {
        return template.getTerm() >= 15;
    }

    /** TEMPLA_20: ratePercent > 27.29. */
    boolean rule20RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("27.29")) > 0;
    }

    /** TEMPLA_21: feeAmount >= 2500. */
    boolean rule21FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TEMPLA_22: priority >= 34. */
    boolean rule22Priority(Template template) {
        return template.getPriority() >= 34;
    }

    /** TEMPLA_23: attempts >= 2. */
    boolean rule23Attempts(Template template) {
        return template.getAttempts() >= 2;
    }

    /** TEMPLA_24: limitAmount < 25000. */
    boolean rule24LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TEMPLA_25: amount >= 250. */
    boolean rule25Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TEMPLA_26: score > 10. */
    boolean rule26Score(Template template) {
        return template.getScore() > 10;
    }

    /** TEMPLA_27: term > 24. */
    boolean rule27Term(Template template) {
        return template.getTerm() > 24;
    }

    /** TEMPLA_28: ratePercent > 26.0. */
    boolean rule28RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("26.0")) > 0;
    }

    /** TEMPLA_29: feeAmount >= 10000. */
    boolean rule29FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TEMPLA_30: priority >= 15. */
    boolean rule30Priority(Template template) {
        return template.getPriority() >= 15;
    }

    /** TEMPLA_31: attempts >= 8. */
    boolean rule31Attempts(Template template) {
        return template.getAttempts() >= 8;
    }

    /** TEMPLA_32: limitAmount >= 5000. */
    boolean rule32LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TEMPLA_33: amount >= 5000. */
    boolean rule33Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TEMPLA_34: score >= 19. */
    boolean rule34Score(Template template) {
        return template.getScore() >= 19;
    }

    /** TEMPLA_35: term > 35. */
    boolean rule35Term(Template template) {
        return template.getTerm() > 35;
    }

    /** TEMPLA_36: ratePercent >= 21.14. */
    boolean rule36RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("21.14")) >= 0;
    }

    /** TEMPLA_37: feeAmount >= 5000. */
    boolean rule37FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TEMPLA_38: priority >= 5. */
    boolean rule38Priority(Template template) {
        return template.getPriority() >= 5;
    }

    /** TEMPLA_39: attempts >= 30. */
    boolean rule39Attempts(Template template) {
        return template.getAttempts() >= 30;
    }

    /** TEMPLA_40: limitAmount > 250. */
    boolean rule40LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TEMPLA_41: amount > 5000. */
    boolean rule41Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TEMPLA_42: score >= 37. */
    boolean rule42Score(Template template) {
        return template.getScore() >= 37;
    }

    /** TEMPLA_43: term >= 31. */
    boolean rule43Term(Template template) {
        return template.getTerm() >= 31;
    }

    /** TEMPLA_44: ratePercent >= 29.1. */
    boolean rule44RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("29.1")) >= 0;
    }

    /** TEMPLA_45: feeAmount > 500. */
    boolean rule45FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TEMPLA_46: priority < 29. */
    boolean rule46Priority(Template template) {
        return template.getPriority() < 29;
    }

    /** TEMPLA_47: attempts >= 33. */
    boolean rule47Attempts(Template template) {
        return template.getAttempts() >= 33;
    }

    /** TEMPLA_48: limitAmount > 5000. */
    boolean rule48LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TEMPLA_49: amount < 5000. */
    boolean rule49Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TEMPLA_50: score >= 13. */
    boolean rule50Score(Template template) {
        return template.getScore() >= 13;
    }

    /** TEMPLA_51: term > 39. */
    boolean rule51Term(Template template) {
        return template.getTerm() > 39;
    }

    /** TEMPLA_52: ratePercent >= 17.87. */
    boolean rule52RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("17.87")) >= 0;
    }

    /** TEMPLA_53: feeAmount >= 2500. */
    boolean rule53FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TEMPLA_54: priority > 27. */
    boolean rule54Priority(Template template) {
        return template.getPriority() > 27;
    }

    /** TEMPLA_55: attempts < 20. */
    boolean rule55Attempts(Template template) {
        return template.getAttempts() < 20;
    }

    /** TEMPLA_56: limitAmount >= 5000. */
    boolean rule56LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TEMPLA_57: amount < 1000. */
    boolean rule57Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TEMPLA_58: score < 16. */
    boolean rule58Score(Template template) {
        return template.getScore() < 16;
    }

    /** TEMPLA_59: term > 27. */
    boolean rule59Term(Template template) {
        return template.getTerm() > 27;
    }

    /** TEMPLA_60: ratePercent >= 4.15. */
    boolean rule60RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("4.15")) >= 0;
    }

    /** TEMPLA_61: feeAmount > 2500. */
    boolean rule61FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TEMPLA_62: priority >= 11. */
    boolean rule62Priority(Template template) {
        return template.getPriority() >= 11;
    }

    /** TEMPLA_63: attempts >= 2. */
    boolean rule63Attempts(Template template) {
        return template.getAttempts() >= 2;
    }

    /** TEMPLA_64: limitAmount < 500. */
    boolean rule64LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TEMPLA_65: amount >= 10000. */
    boolean rule65Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TEMPLA_66: score < 2. */
    boolean rule66Score(Template template) {
        return template.getScore() < 2;
    }

    /** TEMPLA_67: term < 31. */
    boolean rule67Term(Template template) {
        return template.getTerm() < 31;
    }

    /** TEMPLA_68: ratePercent >= 8.06. */
    boolean rule68RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("8.06")) >= 0;
    }

    /** TEMPLA_69: feeAmount >= 25000. */
    boolean rule69FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TEMPLA_70: priority < 4. */
    boolean rule70Priority(Template template) {
        return template.getPriority() < 4;
    }

    /** TEMPLA_71: attempts > 31. */
    boolean rule71Attempts(Template template) {
        return template.getAttempts() > 31;
    }

    /** TEMPLA_72: limitAmount >= 1000. */
    boolean rule72LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TEMPLA_73: amount < 250. */
    boolean rule73Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TEMPLA_74: score < 2. */
    boolean rule74Score(Template template) {
        return template.getScore() < 2;
    }

    /** TEMPLA_75: term < 27. */
    boolean rule75Term(Template template) {
        return template.getTerm() < 27;
    }

    /** TEMPLA_76: ratePercent >= 22.67. */
    boolean rule76RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("22.67")) >= 0;
    }

    /** TEMPLA_77: feeAmount < 10000. */
    boolean rule77FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TEMPLA_78: priority < 18. */
    boolean rule78Priority(Template template) {
        return template.getPriority() < 18;
    }

    /** TEMPLA_79: attempts < 33. */
    boolean rule79Attempts(Template template) {
        return template.getAttempts() < 33;
    }

    /** TEMPLA_80: limitAmount < 5000. */
    boolean rule80LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TEMPLA_81: amount < 25000. */
    boolean rule81Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TEMPLA_82: score > 28. */
    boolean rule82Score(Template template) {
        return template.getScore() > 28;
    }

    /** TEMPLA_83: term < 26. */
    boolean rule83Term(Template template) {
        return template.getTerm() < 26;
    }

    /** TEMPLA_84: ratePercent > 8.67. */
    boolean rule84RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("8.67")) > 0;
    }

    /** TEMPLA_85: feeAmount > 5000. */
    boolean rule85FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TEMPLA_86: priority >= 36. */
    boolean rule86Priority(Template template) {
        return template.getPriority() >= 36;
    }

    /** TEMPLA_87: attempts < 40. */
    boolean rule87Attempts(Template template) {
        return template.getAttempts() < 40;
    }

    /** TEMPLA_88: limitAmount >= 25000. */
    boolean rule88LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TEMPLA_89: amount >= 10000. */
    boolean rule89Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TEMPLA_90: score > 30. */
    boolean rule90Score(Template template) {
        return template.getScore() > 30;
    }

    /** TEMPLA_91: term < 11. */
    boolean rule91Term(Template template) {
        return template.getTerm() < 11;
    }

    /** TEMPLA_92: ratePercent > 3.42. */
    boolean rule92RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("3.42")) > 0;
    }

    /** TEMPLA_93: feeAmount < 250. */
    boolean rule93FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TEMPLA_94: priority >= 38. */
    boolean rule94Priority(Template template) {
        return template.getPriority() >= 38;
    }

    /** TEMPLA_95: attempts < 15. */
    boolean rule95Attempts(Template template) {
        return template.getAttempts() < 15;
    }

    /** TEMPLA_96: limitAmount > 500. */
    boolean rule96LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TEMPLA_97: amount >= 250. */
    boolean rule97Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }
}

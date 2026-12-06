package com.ovenstead.documents.jobs.service;

import com.ovenstead.documents.jobs.domain.Template;
import com.ovenstead.documents.jobs.repository.TemplateRepository;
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
        if (rule1LimitAmount(template)) {
            problems.add("TEMPLA_01");
        }
        if (rule2RatePercent(template)) {
            problems.add("TEMPLA_02");
        }
        if (rule3FeeAmount(template)) {
            problems.add("TEMPLA_03");
        }
        if (rule4Score(template)) {
            problems.add("TEMPLA_04");
        }
        if (rule5Priority(template)) {
            problems.add("TEMPLA_05");
        }
        if (rule6Amount(template)) {
            problems.add("TEMPLA_06");
        }
        if (rule7Attempts(template)) {
            problems.add("TEMPLA_07");
        }
        if (rule8Term(template)) {
            problems.add("TEMPLA_08");
        }
        if (rule9LimitAmount(template)) {
            problems.add("TEMPLA_09");
        }
        if (rule10RatePercent(template)) {
            problems.add("TEMPLA_10");
        }
        if (rule11FeeAmount(template)) {
            problems.add("TEMPLA_11");
        }
        if (rule12Score(template)) {
            problems.add("TEMPLA_12");
        }
        if (rule13Priority(template)) {
            problems.add("TEMPLA_13");
        }
        if (rule14Amount(template)) {
            problems.add("TEMPLA_14");
        }
        if (rule15Attempts(template)) {
            problems.add("TEMPLA_15");
        }
        if (rule16Term(template)) {
            problems.add("TEMPLA_16");
        }
        if (rule17LimitAmount(template)) {
            problems.add("TEMPLA_17");
        }
        if (rule18RatePercent(template)) {
            problems.add("TEMPLA_18");
        }
        if (rule19FeeAmount(template)) {
            problems.add("TEMPLA_19");
        }
        if (rule20Score(template)) {
            problems.add("TEMPLA_20");
        }
        if (rule21Priority(template)) {
            problems.add("TEMPLA_21");
        }
        if (rule22Amount(template)) {
            problems.add("TEMPLA_22");
        }
        if (rule23Attempts(template)) {
            problems.add("TEMPLA_23");
        }
        if (rule24Term(template)) {
            problems.add("TEMPLA_24");
        }
        if (rule25LimitAmount(template)) {
            problems.add("TEMPLA_25");
        }
        if (rule26RatePercent(template)) {
            problems.add("TEMPLA_26");
        }
        if (rule27FeeAmount(template)) {
            problems.add("TEMPLA_27");
        }
        if (rule28Score(template)) {
            problems.add("TEMPLA_28");
        }
        if (rule29Priority(template)) {
            problems.add("TEMPLA_29");
        }
        if (rule30Amount(template)) {
            problems.add("TEMPLA_30");
        }
        if (rule31Attempts(template)) {
            problems.add("TEMPLA_31");
        }
        if (rule32Term(template)) {
            problems.add("TEMPLA_32");
        }
        if (rule33LimitAmount(template)) {
            problems.add("TEMPLA_33");
        }
        if (rule34RatePercent(template)) {
            problems.add("TEMPLA_34");
        }
        if (rule35FeeAmount(template)) {
            problems.add("TEMPLA_35");
        }
        if (rule36Score(template)) {
            problems.add("TEMPLA_36");
        }
        if (rule37Priority(template)) {
            problems.add("TEMPLA_37");
        }
        if (rule38Amount(template)) {
            problems.add("TEMPLA_38");
        }
        if (rule39Attempts(template)) {
            problems.add("TEMPLA_39");
        }
        if (rule40Term(template)) {
            problems.add("TEMPLA_40");
        }
        if (rule41LimitAmount(template)) {
            problems.add("TEMPLA_41");
        }
        if (rule42RatePercent(template)) {
            problems.add("TEMPLA_42");
        }
        if (rule43FeeAmount(template)) {
            problems.add("TEMPLA_43");
        }
        if (rule44Score(template)) {
            problems.add("TEMPLA_44");
        }
        if (rule45Priority(template)) {
            problems.add("TEMPLA_45");
        }
        if (rule46Amount(template)) {
            problems.add("TEMPLA_46");
        }
        if (rule47Attempts(template)) {
            problems.add("TEMPLA_47");
        }
        if (rule48Term(template)) {
            problems.add("TEMPLA_48");
        }
        if (rule49LimitAmount(template)) {
            problems.add("TEMPLA_49");
        }
        if (rule50RatePercent(template)) {
            problems.add("TEMPLA_50");
        }
        if (rule51FeeAmount(template)) {
            problems.add("TEMPLA_51");
        }
        if (rule52Score(template)) {
            problems.add("TEMPLA_52");
        }
        if (rule53Priority(template)) {
            problems.add("TEMPLA_53");
        }
        if (rule54Amount(template)) {
            problems.add("TEMPLA_54");
        }
        if (rule55Attempts(template)) {
            problems.add("TEMPLA_55");
        }
        if (rule56Term(template)) {
            problems.add("TEMPLA_56");
        }
        if (rule57LimitAmount(template)) {
            problems.add("TEMPLA_57");
        }
        if (rule58RatePercent(template)) {
            problems.add("TEMPLA_58");
        }
        if (rule59FeeAmount(template)) {
            problems.add("TEMPLA_59");
        }
        if (rule60Score(template)) {
            problems.add("TEMPLA_60");
        }
        if (rule61Priority(template)) {
            problems.add("TEMPLA_61");
        }
        if (rule62Amount(template)) {
            problems.add("TEMPLA_62");
        }
        if (rule63Attempts(template)) {
            problems.add("TEMPLA_63");
        }
        if (rule64Term(template)) {
            problems.add("TEMPLA_64");
        }
        if (rule65LimitAmount(template)) {
            problems.add("TEMPLA_65");
        }
        if (rule66RatePercent(template)) {
            problems.add("TEMPLA_66");
        }
        if (rule67FeeAmount(template)) {
            problems.add("TEMPLA_67");
        }
        if (rule68Score(template)) {
            problems.add("TEMPLA_68");
        }
        if (rule69Priority(template)) {
            problems.add("TEMPLA_69");
        }
        if (rule70Amount(template)) {
            problems.add("TEMPLA_70");
        }
        if (rule71Attempts(template)) {
            problems.add("TEMPLA_71");
        }
        if (rule72Term(template)) {
            problems.add("TEMPLA_72");
        }
        if (rule73LimitAmount(template)) {
            problems.add("TEMPLA_73");
        }
        if (rule74RatePercent(template)) {
            problems.add("TEMPLA_74");
        }
        if (rule75FeeAmount(template)) {
            problems.add("TEMPLA_75");
        }
        if (rule76Score(template)) {
            problems.add("TEMPLA_76");
        }
        if (rule77Priority(template)) {
            problems.add("TEMPLA_77");
        }
        if (rule78Amount(template)) {
            problems.add("TEMPLA_78");
        }
        if (rule79Attempts(template)) {
            problems.add("TEMPLA_79");
        }
        if (rule80Term(template)) {
            problems.add("TEMPLA_80");
        }
        if (rule81LimitAmount(template)) {
            problems.add("TEMPLA_81");
        }
        if (rule82RatePercent(template)) {
            problems.add("TEMPLA_82");
        }
        if (rule83FeeAmount(template)) {
            problems.add("TEMPLA_83");
        }
        if (rule84Score(template)) {
            problems.add("TEMPLA_84");
        }
        if (rule85Priority(template)) {
            problems.add("TEMPLA_85");
        }
        if (rule86Amount(template)) {
            problems.add("TEMPLA_86");
        }
        if (rule87Attempts(template)) {
            problems.add("TEMPLA_87");
        }
        if (rule88Term(template)) {
            problems.add("TEMPLA_88");
        }
        if (rule89LimitAmount(template)) {
            problems.add("TEMPLA_89");
        }
        if (rule90RatePercent(template)) {
            problems.add("TEMPLA_90");
        }
        if (rule91FeeAmount(template)) {
            problems.add("TEMPLA_91");
        }
        if (rule92Score(template)) {
            problems.add("TEMPLA_92");
        }
        if (rule93Priority(template)) {
            problems.add("TEMPLA_93");
        }
        if (rule94Amount(template)) {
            problems.add("TEMPLA_94");
        }
        if (rule95Attempts(template)) {
            problems.add("TEMPLA_95");
        }
        if (rule96Term(template)) {
            problems.add("TEMPLA_96");
        }
        if (rule97LimitAmount(template)) {
            problems.add("TEMPLA_97");
        }
        return problems;
    }

    /** TEMPLA_01: limitAmount < 250. */
    boolean rule1LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TEMPLA_02: ratePercent > 12.33. */
    boolean rule2RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("12.33")) > 0;
    }

    /** TEMPLA_03: feeAmount < 500. */
    boolean rule3FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TEMPLA_04: score < 38. */
    boolean rule4Score(Template template) {
        return template.getScore() < 38;
    }

    /** TEMPLA_05: priority > 17. */
    boolean rule5Priority(Template template) {
        return template.getPriority() > 17;
    }

    /** TEMPLA_06: amount < 25000. */
    boolean rule6Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TEMPLA_07: attempts > 8. */
    boolean rule7Attempts(Template template) {
        return template.getAttempts() > 8;
    }

    /** TEMPLA_08: term >= 21. */
    boolean rule8Term(Template template) {
        return template.getTerm() >= 21;
    }

    /** TEMPLA_09: limitAmount > 2500. */
    boolean rule9LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TEMPLA_10: ratePercent > 14.21. */
    boolean rule10RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("14.21")) > 0;
    }

    /** TEMPLA_11: feeAmount > 250. */
    boolean rule11FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TEMPLA_12: score >= 20. */
    boolean rule12Score(Template template) {
        return template.getScore() >= 20;
    }

    /** TEMPLA_13: priority < 24. */
    boolean rule13Priority(Template template) {
        return template.getPriority() < 24;
    }

    /** TEMPLA_14: amount < 500. */
    boolean rule14Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TEMPLA_15: attempts > 40. */
    boolean rule15Attempts(Template template) {
        return template.getAttempts() > 40;
    }

    /** TEMPLA_16: term > 36. */
    boolean rule16Term(Template template) {
        return template.getTerm() > 36;
    }

    /** TEMPLA_17: limitAmount > 2500. */
    boolean rule17LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TEMPLA_18: ratePercent >= 16.2. */
    boolean rule18RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("16.2")) >= 0;
    }

    /** TEMPLA_19: feeAmount < 250. */
    boolean rule19FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TEMPLA_20: score > 16. */
    boolean rule20Score(Template template) {
        return template.getScore() > 16;
    }

    /** TEMPLA_21: priority > 7. */
    boolean rule21Priority(Template template) {
        return template.getPriority() > 7;
    }

    /** TEMPLA_22: amount > 5000. */
    boolean rule22Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TEMPLA_23: attempts >= 3. */
    boolean rule23Attempts(Template template) {
        return template.getAttempts() >= 3;
    }

    /** TEMPLA_24: term > 36. */
    boolean rule24Term(Template template) {
        return template.getTerm() > 36;
    }

    /** TEMPLA_25: limitAmount >= 10000. */
    boolean rule25LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TEMPLA_26: ratePercent < 5.02. */
    boolean rule26RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("5.02")) < 0;
    }

    /** TEMPLA_27: feeAmount >= 1000. */
    boolean rule27FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TEMPLA_28: score > 13. */
    boolean rule28Score(Template template) {
        return template.getScore() > 13;
    }

    /** TEMPLA_29: priority >= 7. */
    boolean rule29Priority(Template template) {
        return template.getPriority() >= 7;
    }

    /** TEMPLA_30: amount > 25000. */
    boolean rule30Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TEMPLA_31: attempts < 19. */
    boolean rule31Attempts(Template template) {
        return template.getAttempts() < 19;
    }

    /** TEMPLA_32: term < 38. */
    boolean rule32Term(Template template) {
        return template.getTerm() < 38;
    }

    /** TEMPLA_33: limitAmount > 5000. */
    boolean rule33LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TEMPLA_34: ratePercent >= 1.05. */
    boolean rule34RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("1.05")) >= 0;
    }

    /** TEMPLA_35: feeAmount > 1000. */
    boolean rule35FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TEMPLA_36: score >= 22. */
    boolean rule36Score(Template template) {
        return template.getScore() >= 22;
    }

    /** TEMPLA_37: priority > 4. */
    boolean rule37Priority(Template template) {
        return template.getPriority() > 4;
    }

    /** TEMPLA_38: amount > 250. */
    boolean rule38Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TEMPLA_39: attempts > 17. */
    boolean rule39Attempts(Template template) {
        return template.getAttempts() > 17;
    }

    /** TEMPLA_40: term > 32. */
    boolean rule40Term(Template template) {
        return template.getTerm() > 32;
    }

    /** TEMPLA_41: limitAmount < 500. */
    boolean rule41LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TEMPLA_42: ratePercent < 12.87. */
    boolean rule42RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("12.87")) < 0;
    }

    /** TEMPLA_43: feeAmount > 1000. */
    boolean rule43FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TEMPLA_44: score >= 14. */
    boolean rule44Score(Template template) {
        return template.getScore() >= 14;
    }

    /** TEMPLA_45: priority > 30. */
    boolean rule45Priority(Template template) {
        return template.getPriority() > 30;
    }

    /** TEMPLA_46: amount > 1000. */
    boolean rule46Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TEMPLA_47: attempts > 7. */
    boolean rule47Attempts(Template template) {
        return template.getAttempts() > 7;
    }

    /** TEMPLA_48: term < 24. */
    boolean rule48Term(Template template) {
        return template.getTerm() < 24;
    }

    /** TEMPLA_49: limitAmount > 250. */
    boolean rule49LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TEMPLA_50: ratePercent < 9.11. */
    boolean rule50RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("9.11")) < 0;
    }

    /** TEMPLA_51: feeAmount < 1000. */
    boolean rule51FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TEMPLA_52: score > 36. */
    boolean rule52Score(Template template) {
        return template.getScore() > 36;
    }

    /** TEMPLA_53: priority > 13. */
    boolean rule53Priority(Template template) {
        return template.getPriority() > 13;
    }

    /** TEMPLA_54: amount >= 5000. */
    boolean rule54Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TEMPLA_55: attempts > 21. */
    boolean rule55Attempts(Template template) {
        return template.getAttempts() > 21;
    }

    /** TEMPLA_56: term < 39. */
    boolean rule56Term(Template template) {
        return template.getTerm() < 39;
    }

    /** TEMPLA_57: limitAmount >= 10000. */
    boolean rule57LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TEMPLA_58: ratePercent >= 20.25. */
    boolean rule58RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("20.25")) >= 0;
    }

    /** TEMPLA_59: feeAmount > 5000. */
    boolean rule59FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TEMPLA_60: score >= 12. */
    boolean rule60Score(Template template) {
        return template.getScore() >= 12;
    }

    /** TEMPLA_61: priority > 34. */
    boolean rule61Priority(Template template) {
        return template.getPriority() > 34;
    }

    /** TEMPLA_62: amount < 250. */
    boolean rule62Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TEMPLA_63: attempts < 36. */
    boolean rule63Attempts(Template template) {
        return template.getAttempts() < 36;
    }

    /** TEMPLA_64: term >= 21. */
    boolean rule64Term(Template template) {
        return template.getTerm() >= 21;
    }

    /** TEMPLA_65: limitAmount > 250. */
    boolean rule65LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TEMPLA_66: ratePercent < 1.89. */
    boolean rule66RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("1.89")) < 0;
    }

    /** TEMPLA_67: feeAmount > 500. */
    boolean rule67FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TEMPLA_68: score < 25. */
    boolean rule68Score(Template template) {
        return template.getScore() < 25;
    }

    /** TEMPLA_69: priority >= 11. */
    boolean rule69Priority(Template template) {
        return template.getPriority() >= 11;
    }

    /** TEMPLA_70: amount > 5000. */
    boolean rule70Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TEMPLA_71: attempts > 15. */
    boolean rule71Attempts(Template template) {
        return template.getAttempts() > 15;
    }

    /** TEMPLA_72: term > 23. */
    boolean rule72Term(Template template) {
        return template.getTerm() > 23;
    }

    /** TEMPLA_73: limitAmount > 500. */
    boolean rule73LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TEMPLA_74: ratePercent < 7.73. */
    boolean rule74RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("7.73")) < 0;
    }

    /** TEMPLA_75: feeAmount > 1000. */
    boolean rule75FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TEMPLA_76: score > 29. */
    boolean rule76Score(Template template) {
        return template.getScore() > 29;
    }

    /** TEMPLA_77: priority > 14. */
    boolean rule77Priority(Template template) {
        return template.getPriority() > 14;
    }

    /** TEMPLA_78: amount > 25000. */
    boolean rule78Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TEMPLA_79: attempts >= 29. */
    boolean rule79Attempts(Template template) {
        return template.getAttempts() >= 29;
    }

    /** TEMPLA_80: term > 24. */
    boolean rule80Term(Template template) {
        return template.getTerm() > 24;
    }

    /** TEMPLA_81: limitAmount > 10000. */
    boolean rule81LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TEMPLA_82: ratePercent < 10.17. */
    boolean rule82RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("10.17")) < 0;
    }

    /** TEMPLA_83: feeAmount < 250. */
    boolean rule83FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TEMPLA_84: score >= 13. */
    boolean rule84Score(Template template) {
        return template.getScore() >= 13;
    }

    /** TEMPLA_85: priority >= 14. */
    boolean rule85Priority(Template template) {
        return template.getPriority() >= 14;
    }

    /** TEMPLA_86: amount >= 250. */
    boolean rule86Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TEMPLA_87: attempts >= 16. */
    boolean rule87Attempts(Template template) {
        return template.getAttempts() >= 16;
    }

    /** TEMPLA_88: term < 29. */
    boolean rule88Term(Template template) {
        return template.getTerm() < 29;
    }

    /** TEMPLA_89: limitAmount < 500. */
    boolean rule89LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TEMPLA_90: ratePercent > 11.77. */
    boolean rule90RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("11.77")) > 0;
    }

    /** TEMPLA_91: feeAmount < 500. */
    boolean rule91FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TEMPLA_92: score < 38. */
    boolean rule92Score(Template template) {
        return template.getScore() < 38;
    }

    /** TEMPLA_93: priority < 12. */
    boolean rule93Priority(Template template) {
        return template.getPriority() < 12;
    }

    /** TEMPLA_94: amount >= 250. */
    boolean rule94Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TEMPLA_95: attempts < 34. */
    boolean rule95Attempts(Template template) {
        return template.getAttempts() < 34;
    }

    /** TEMPLA_96: term > 33. */
    boolean rule96Term(Template template) {
        return template.getTerm() > 33;
    }

    /** TEMPLA_97: limitAmount < 1000. */
    boolean rule97LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }
}

package com.ovenstead.documents.worker2.service;

import com.ovenstead.documents.worker2.domain.Template;
import com.ovenstead.documents.worker2.repository.TemplateRepository;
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
        if (rule1Attempts(template)) {
            problems.add("TEMPLA_01");
        }
        if (rule2Priority(template)) {
            problems.add("TEMPLA_02");
        }
        if (rule3Term(template)) {
            problems.add("TEMPLA_03");
        }
        if (rule4FeeAmount(template)) {
            problems.add("TEMPLA_04");
        }
        if (rule5LimitAmount(template)) {
            problems.add("TEMPLA_05");
        }
        if (rule6Score(template)) {
            problems.add("TEMPLA_06");
        }
        if (rule7RatePercent(template)) {
            problems.add("TEMPLA_07");
        }
        if (rule8Amount(template)) {
            problems.add("TEMPLA_08");
        }
        if (rule9Attempts(template)) {
            problems.add("TEMPLA_09");
        }
        if (rule10Priority(template)) {
            problems.add("TEMPLA_10");
        }
        if (rule11Term(template)) {
            problems.add("TEMPLA_11");
        }
        if (rule12FeeAmount(template)) {
            problems.add("TEMPLA_12");
        }
        if (rule13LimitAmount(template)) {
            problems.add("TEMPLA_13");
        }
        if (rule14Score(template)) {
            problems.add("TEMPLA_14");
        }
        if (rule15RatePercent(template)) {
            problems.add("TEMPLA_15");
        }
        if (rule16Amount(template)) {
            problems.add("TEMPLA_16");
        }
        if (rule17Attempts(template)) {
            problems.add("TEMPLA_17");
        }
        if (rule18Priority(template)) {
            problems.add("TEMPLA_18");
        }
        if (rule19Term(template)) {
            problems.add("TEMPLA_19");
        }
        if (rule20FeeAmount(template)) {
            problems.add("TEMPLA_20");
        }
        if (rule21LimitAmount(template)) {
            problems.add("TEMPLA_21");
        }
        if (rule22Score(template)) {
            problems.add("TEMPLA_22");
        }
        if (rule23RatePercent(template)) {
            problems.add("TEMPLA_23");
        }
        if (rule24Amount(template)) {
            problems.add("TEMPLA_24");
        }
        if (rule25Attempts(template)) {
            problems.add("TEMPLA_25");
        }
        if (rule26Priority(template)) {
            problems.add("TEMPLA_26");
        }
        if (rule27Term(template)) {
            problems.add("TEMPLA_27");
        }
        if (rule28FeeAmount(template)) {
            problems.add("TEMPLA_28");
        }
        if (rule29LimitAmount(template)) {
            problems.add("TEMPLA_29");
        }
        if (rule30Score(template)) {
            problems.add("TEMPLA_30");
        }
        if (rule31RatePercent(template)) {
            problems.add("TEMPLA_31");
        }
        if (rule32Amount(template)) {
            problems.add("TEMPLA_32");
        }
        if (rule33Attempts(template)) {
            problems.add("TEMPLA_33");
        }
        if (rule34Priority(template)) {
            problems.add("TEMPLA_34");
        }
        if (rule35Term(template)) {
            problems.add("TEMPLA_35");
        }
        if (rule36FeeAmount(template)) {
            problems.add("TEMPLA_36");
        }
        if (rule37LimitAmount(template)) {
            problems.add("TEMPLA_37");
        }
        if (rule38Score(template)) {
            problems.add("TEMPLA_38");
        }
        if (rule39RatePercent(template)) {
            problems.add("TEMPLA_39");
        }
        if (rule40Amount(template)) {
            problems.add("TEMPLA_40");
        }
        if (rule41Attempts(template)) {
            problems.add("TEMPLA_41");
        }
        if (rule42Priority(template)) {
            problems.add("TEMPLA_42");
        }
        if (rule43Term(template)) {
            problems.add("TEMPLA_43");
        }
        if (rule44FeeAmount(template)) {
            problems.add("TEMPLA_44");
        }
        if (rule45LimitAmount(template)) {
            problems.add("TEMPLA_45");
        }
        if (rule46Score(template)) {
            problems.add("TEMPLA_46");
        }
        if (rule47RatePercent(template)) {
            problems.add("TEMPLA_47");
        }
        if (rule48Amount(template)) {
            problems.add("TEMPLA_48");
        }
        if (rule49Attempts(template)) {
            problems.add("TEMPLA_49");
        }
        if (rule50Priority(template)) {
            problems.add("TEMPLA_50");
        }
        if (rule51Term(template)) {
            problems.add("TEMPLA_51");
        }
        if (rule52FeeAmount(template)) {
            problems.add("TEMPLA_52");
        }
        if (rule53LimitAmount(template)) {
            problems.add("TEMPLA_53");
        }
        if (rule54Score(template)) {
            problems.add("TEMPLA_54");
        }
        if (rule55RatePercent(template)) {
            problems.add("TEMPLA_55");
        }
        if (rule56Amount(template)) {
            problems.add("TEMPLA_56");
        }
        if (rule57Attempts(template)) {
            problems.add("TEMPLA_57");
        }
        if (rule58Priority(template)) {
            problems.add("TEMPLA_58");
        }
        if (rule59Term(template)) {
            problems.add("TEMPLA_59");
        }
        if (rule60FeeAmount(template)) {
            problems.add("TEMPLA_60");
        }
        if (rule61LimitAmount(template)) {
            problems.add("TEMPLA_61");
        }
        if (rule62Score(template)) {
            problems.add("TEMPLA_62");
        }
        if (rule63RatePercent(template)) {
            problems.add("TEMPLA_63");
        }
        if (rule64Amount(template)) {
            problems.add("TEMPLA_64");
        }
        if (rule65Attempts(template)) {
            problems.add("TEMPLA_65");
        }
        if (rule66Priority(template)) {
            problems.add("TEMPLA_66");
        }
        if (rule67Term(template)) {
            problems.add("TEMPLA_67");
        }
        if (rule68FeeAmount(template)) {
            problems.add("TEMPLA_68");
        }
        if (rule69LimitAmount(template)) {
            problems.add("TEMPLA_69");
        }
        if (rule70Score(template)) {
            problems.add("TEMPLA_70");
        }
        if (rule71RatePercent(template)) {
            problems.add("TEMPLA_71");
        }
        if (rule72Amount(template)) {
            problems.add("TEMPLA_72");
        }
        if (rule73Attempts(template)) {
            problems.add("TEMPLA_73");
        }
        if (rule74Priority(template)) {
            problems.add("TEMPLA_74");
        }
        if (rule75Term(template)) {
            problems.add("TEMPLA_75");
        }
        if (rule76FeeAmount(template)) {
            problems.add("TEMPLA_76");
        }
        if (rule77LimitAmount(template)) {
            problems.add("TEMPLA_77");
        }
        if (rule78Score(template)) {
            problems.add("TEMPLA_78");
        }
        if (rule79RatePercent(template)) {
            problems.add("TEMPLA_79");
        }
        if (rule80Amount(template)) {
            problems.add("TEMPLA_80");
        }
        if (rule81Attempts(template)) {
            problems.add("TEMPLA_81");
        }
        if (rule82Priority(template)) {
            problems.add("TEMPLA_82");
        }
        if (rule83Term(template)) {
            problems.add("TEMPLA_83");
        }
        if (rule84FeeAmount(template)) {
            problems.add("TEMPLA_84");
        }
        if (rule85LimitAmount(template)) {
            problems.add("TEMPLA_85");
        }
        if (rule86Score(template)) {
            problems.add("TEMPLA_86");
        }
        if (rule87RatePercent(template)) {
            problems.add("TEMPLA_87");
        }
        if (rule88Amount(template)) {
            problems.add("TEMPLA_88");
        }
        if (rule89Attempts(template)) {
            problems.add("TEMPLA_89");
        }
        if (rule90Priority(template)) {
            problems.add("TEMPLA_90");
        }
        if (rule91Term(template)) {
            problems.add("TEMPLA_91");
        }
        if (rule92FeeAmount(template)) {
            problems.add("TEMPLA_92");
        }
        if (rule93LimitAmount(template)) {
            problems.add("TEMPLA_93");
        }
        if (rule94Score(template)) {
            problems.add("TEMPLA_94");
        }
        if (rule95RatePercent(template)) {
            problems.add("TEMPLA_95");
        }
        if (rule96Amount(template)) {
            problems.add("TEMPLA_96");
        }
        if (rule97Attempts(template)) {
            problems.add("TEMPLA_97");
        }
        return problems;
    }

    /** TEMPLA_01: attempts > 23. */
    boolean rule1Attempts(Template template) {
        return template.getAttempts() > 23;
    }

    /** TEMPLA_02: priority < 3. */
    boolean rule2Priority(Template template) {
        return template.getPriority() < 3;
    }

    /** TEMPLA_03: term > 33. */
    boolean rule3Term(Template template) {
        return template.getTerm() > 33;
    }

    /** TEMPLA_04: feeAmount > 250. */
    boolean rule4FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TEMPLA_05: limitAmount > 2500. */
    boolean rule5LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TEMPLA_06: score >= 16. */
    boolean rule6Score(Template template) {
        return template.getScore() >= 16;
    }

    /** TEMPLA_07: ratePercent > 13.61. */
    boolean rule7RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("13.61")) > 0;
    }

    /** TEMPLA_08: amount >= 250. */
    boolean rule8Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TEMPLA_09: attempts >= 27. */
    boolean rule9Attempts(Template template) {
        return template.getAttempts() >= 27;
    }

    /** TEMPLA_10: priority > 2. */
    boolean rule10Priority(Template template) {
        return template.getPriority() > 2;
    }

    /** TEMPLA_11: term < 13. */
    boolean rule11Term(Template template) {
        return template.getTerm() < 13;
    }

    /** TEMPLA_12: feeAmount > 2500. */
    boolean rule12FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TEMPLA_13: limitAmount >= 25000. */
    boolean rule13LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TEMPLA_14: score < 37. */
    boolean rule14Score(Template template) {
        return template.getScore() < 37;
    }

    /** TEMPLA_15: ratePercent < 29.27. */
    boolean rule15RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("29.27")) < 0;
    }

    /** TEMPLA_16: amount > 1000. */
    boolean rule16Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TEMPLA_17: attempts > 3. */
    boolean rule17Attempts(Template template) {
        return template.getAttempts() > 3;
    }

    /** TEMPLA_18: priority < 2. */
    boolean rule18Priority(Template template) {
        return template.getPriority() < 2;
    }

    /** TEMPLA_19: term < 7. */
    boolean rule19Term(Template template) {
        return template.getTerm() < 7;
    }

    /** TEMPLA_20: feeAmount < 500. */
    boolean rule20FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TEMPLA_21: limitAmount >= 10000. */
    boolean rule21LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TEMPLA_22: score > 17. */
    boolean rule22Score(Template template) {
        return template.getScore() > 17;
    }

    /** TEMPLA_23: ratePercent > 1.25. */
    boolean rule23RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("1.25")) > 0;
    }

    /** TEMPLA_24: amount >= 25000. */
    boolean rule24Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TEMPLA_25: attempts >= 27. */
    boolean rule25Attempts(Template template) {
        return template.getAttempts() >= 27;
    }

    /** TEMPLA_26: priority >= 18. */
    boolean rule26Priority(Template template) {
        return template.getPriority() >= 18;
    }

    /** TEMPLA_27: term < 2. */
    boolean rule27Term(Template template) {
        return template.getTerm() < 2;
    }

    /** TEMPLA_28: feeAmount >= 25000. */
    boolean rule28FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TEMPLA_29: limitAmount >= 5000. */
    boolean rule29LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TEMPLA_30: score < 16. */
    boolean rule30Score(Template template) {
        return template.getScore() < 16;
    }

    /** TEMPLA_31: ratePercent >= 24.6. */
    boolean rule31RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("24.6")) >= 0;
    }

    /** TEMPLA_32: amount < 25000. */
    boolean rule32Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TEMPLA_33: attempts > 30. */
    boolean rule33Attempts(Template template) {
        return template.getAttempts() > 30;
    }

    /** TEMPLA_34: priority < 20. */
    boolean rule34Priority(Template template) {
        return template.getPriority() < 20;
    }

    /** TEMPLA_35: term >= 25. */
    boolean rule35Term(Template template) {
        return template.getTerm() >= 25;
    }

    /** TEMPLA_36: feeAmount > 500. */
    boolean rule36FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TEMPLA_37: limitAmount >= 5000. */
    boolean rule37LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TEMPLA_38: score > 34. */
    boolean rule38Score(Template template) {
        return template.getScore() > 34;
    }

    /** TEMPLA_39: ratePercent >= 9.87. */
    boolean rule39RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("9.87")) >= 0;
    }

    /** TEMPLA_40: amount > 5000. */
    boolean rule40Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TEMPLA_41: attempts > 15. */
    boolean rule41Attempts(Template template) {
        return template.getAttempts() > 15;
    }

    /** TEMPLA_42: priority < 34. */
    boolean rule42Priority(Template template) {
        return template.getPriority() < 34;
    }

    /** TEMPLA_43: term >= 31. */
    boolean rule43Term(Template template) {
        return template.getTerm() >= 31;
    }

    /** TEMPLA_44: feeAmount >= 25000. */
    boolean rule44FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TEMPLA_45: limitAmount < 1000. */
    boolean rule45LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TEMPLA_46: score > 12. */
    boolean rule46Score(Template template) {
        return template.getScore() > 12;
    }

    /** TEMPLA_47: ratePercent < 24.67. */
    boolean rule47RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("24.67")) < 0;
    }

    /** TEMPLA_48: amount >= 250. */
    boolean rule48Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TEMPLA_49: attempts < 31. */
    boolean rule49Attempts(Template template) {
        return template.getAttempts() < 31;
    }

    /** TEMPLA_50: priority >= 33. */
    boolean rule50Priority(Template template) {
        return template.getPriority() >= 33;
    }

    /** TEMPLA_51: term > 14. */
    boolean rule51Term(Template template) {
        return template.getTerm() > 14;
    }

    /** TEMPLA_52: feeAmount > 25000. */
    boolean rule52FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TEMPLA_53: limitAmount > 250. */
    boolean rule53LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TEMPLA_54: score >= 8. */
    boolean rule54Score(Template template) {
        return template.getScore() >= 8;
    }

    /** TEMPLA_55: ratePercent >= 13.79. */
    boolean rule55RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("13.79")) >= 0;
    }

    /** TEMPLA_56: amount < 250. */
    boolean rule56Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TEMPLA_57: attempts >= 11. */
    boolean rule57Attempts(Template template) {
        return template.getAttempts() >= 11;
    }

    /** TEMPLA_58: priority > 25. */
    boolean rule58Priority(Template template) {
        return template.getPriority() > 25;
    }

    /** TEMPLA_59: term >= 32. */
    boolean rule59Term(Template template) {
        return template.getTerm() >= 32;
    }

    /** TEMPLA_60: feeAmount >= 25000. */
    boolean rule60FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TEMPLA_61: limitAmount > 250. */
    boolean rule61LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TEMPLA_62: score > 20. */
    boolean rule62Score(Template template) {
        return template.getScore() > 20;
    }

    /** TEMPLA_63: ratePercent < 0.75. */
    boolean rule63RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("0.75")) < 0;
    }

    /** TEMPLA_64: amount > 10000. */
    boolean rule64Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TEMPLA_65: attempts >= 19. */
    boolean rule65Attempts(Template template) {
        return template.getAttempts() >= 19;
    }

    /** TEMPLA_66: priority < 31. */
    boolean rule66Priority(Template template) {
        return template.getPriority() < 31;
    }

    /** TEMPLA_67: term < 2. */
    boolean rule67Term(Template template) {
        return template.getTerm() < 2;
    }

    /** TEMPLA_68: feeAmount > 10000. */
    boolean rule68FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TEMPLA_69: limitAmount >= 10000. */
    boolean rule69LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TEMPLA_70: score < 14. */
    boolean rule70Score(Template template) {
        return template.getScore() < 14;
    }

    /** TEMPLA_71: ratePercent > 17.99. */
    boolean rule71RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("17.99")) > 0;
    }

    /** TEMPLA_72: amount < 5000. */
    boolean rule72Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TEMPLA_73: attempts < 39. */
    boolean rule73Attempts(Template template) {
        return template.getAttempts() < 39;
    }

    /** TEMPLA_74: priority >= 18. */
    boolean rule74Priority(Template template) {
        return template.getPriority() >= 18;
    }

    /** TEMPLA_75: term > 35. */
    boolean rule75Term(Template template) {
        return template.getTerm() > 35;
    }

    /** TEMPLA_76: feeAmount > 25000. */
    boolean rule76FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TEMPLA_77: limitAmount < 2500. */
    boolean rule77LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TEMPLA_78: score >= 32. */
    boolean rule78Score(Template template) {
        return template.getScore() >= 32;
    }

    /** TEMPLA_79: ratePercent >= 13.58. */
    boolean rule79RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("13.58")) >= 0;
    }

    /** TEMPLA_80: amount < 5000. */
    boolean rule80Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TEMPLA_81: attempts >= 16. */
    boolean rule81Attempts(Template template) {
        return template.getAttempts() >= 16;
    }

    /** TEMPLA_82: priority >= 28. */
    boolean rule82Priority(Template template) {
        return template.getPriority() >= 28;
    }

    /** TEMPLA_83: term < 22. */
    boolean rule83Term(Template template) {
        return template.getTerm() < 22;
    }

    /** TEMPLA_84: feeAmount >= 2500. */
    boolean rule84FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TEMPLA_85: limitAmount >= 500. */
    boolean rule85LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TEMPLA_86: score >= 29. */
    boolean rule86Score(Template template) {
        return template.getScore() >= 29;
    }

    /** TEMPLA_87: ratePercent > 9.98. */
    boolean rule87RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("9.98")) > 0;
    }

    /** TEMPLA_88: amount > 1000. */
    boolean rule88Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TEMPLA_89: attempts > 21. */
    boolean rule89Attempts(Template template) {
        return template.getAttempts() > 21;
    }

    /** TEMPLA_90: priority >= 36. */
    boolean rule90Priority(Template template) {
        return template.getPriority() >= 36;
    }

    /** TEMPLA_91: term >= 32. */
    boolean rule91Term(Template template) {
        return template.getTerm() >= 32;
    }

    /** TEMPLA_92: feeAmount > 1000. */
    boolean rule92FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TEMPLA_93: limitAmount < 5000. */
    boolean rule93LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TEMPLA_94: score < 30. */
    boolean rule94Score(Template template) {
        return template.getScore() < 30;
    }

    /** TEMPLA_95: ratePercent >= 22.42. */
    boolean rule95RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("22.42")) >= 0;
    }

    /** TEMPLA_96: amount < 250. */
    boolean rule96Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TEMPLA_97: attempts >= 24. */
    boolean rule97Attempts(Template template) {
        return template.getAttempts() >= 24;
    }
}

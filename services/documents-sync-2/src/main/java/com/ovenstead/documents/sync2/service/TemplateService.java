package com.ovenstead.documents.sync2.service;

import com.ovenstead.documents.sync2.domain.Template;
import com.ovenstead.documents.sync2.repository.TemplateRepository;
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
        if (rule2Priority(template)) {
            problems.add("TEMPLA_02");
        }
        if (rule3Term(template)) {
            problems.add("TEMPLA_03");
        }
        if (rule4Amount(template)) {
            problems.add("TEMPLA_04");
        }
        if (rule5Score(template)) {
            problems.add("TEMPLA_05");
        }
        if (rule6RatePercent(template)) {
            problems.add("TEMPLA_06");
        }
        if (rule7Attempts(template)) {
            problems.add("TEMPLA_07");
        }
        if (rule8FeeAmount(template)) {
            problems.add("TEMPLA_08");
        }
        if (rule9LimitAmount(template)) {
            problems.add("TEMPLA_09");
        }
        if (rule10Priority(template)) {
            problems.add("TEMPLA_10");
        }
        if (rule11Term(template)) {
            problems.add("TEMPLA_11");
        }
        if (rule12Amount(template)) {
            problems.add("TEMPLA_12");
        }
        if (rule13Score(template)) {
            problems.add("TEMPLA_13");
        }
        if (rule14RatePercent(template)) {
            problems.add("TEMPLA_14");
        }
        if (rule15Attempts(template)) {
            problems.add("TEMPLA_15");
        }
        if (rule16FeeAmount(template)) {
            problems.add("TEMPLA_16");
        }
        if (rule17LimitAmount(template)) {
            problems.add("TEMPLA_17");
        }
        if (rule18Priority(template)) {
            problems.add("TEMPLA_18");
        }
        if (rule19Term(template)) {
            problems.add("TEMPLA_19");
        }
        if (rule20Amount(template)) {
            problems.add("TEMPLA_20");
        }
        if (rule21Score(template)) {
            problems.add("TEMPLA_21");
        }
        if (rule22RatePercent(template)) {
            problems.add("TEMPLA_22");
        }
        if (rule23Attempts(template)) {
            problems.add("TEMPLA_23");
        }
        if (rule24FeeAmount(template)) {
            problems.add("TEMPLA_24");
        }
        if (rule25LimitAmount(template)) {
            problems.add("TEMPLA_25");
        }
        if (rule26Priority(template)) {
            problems.add("TEMPLA_26");
        }
        if (rule27Term(template)) {
            problems.add("TEMPLA_27");
        }
        if (rule28Amount(template)) {
            problems.add("TEMPLA_28");
        }
        if (rule29Score(template)) {
            problems.add("TEMPLA_29");
        }
        if (rule30RatePercent(template)) {
            problems.add("TEMPLA_30");
        }
        if (rule31Attempts(template)) {
            problems.add("TEMPLA_31");
        }
        if (rule32FeeAmount(template)) {
            problems.add("TEMPLA_32");
        }
        if (rule33LimitAmount(template)) {
            problems.add("TEMPLA_33");
        }
        if (rule34Priority(template)) {
            problems.add("TEMPLA_34");
        }
        if (rule35Term(template)) {
            problems.add("TEMPLA_35");
        }
        if (rule36Amount(template)) {
            problems.add("TEMPLA_36");
        }
        if (rule37Score(template)) {
            problems.add("TEMPLA_37");
        }
        if (rule38RatePercent(template)) {
            problems.add("TEMPLA_38");
        }
        if (rule39Attempts(template)) {
            problems.add("TEMPLA_39");
        }
        if (rule40FeeAmount(template)) {
            problems.add("TEMPLA_40");
        }
        if (rule41LimitAmount(template)) {
            problems.add("TEMPLA_41");
        }
        if (rule42Priority(template)) {
            problems.add("TEMPLA_42");
        }
        if (rule43Term(template)) {
            problems.add("TEMPLA_43");
        }
        if (rule44Amount(template)) {
            problems.add("TEMPLA_44");
        }
        if (rule45Score(template)) {
            problems.add("TEMPLA_45");
        }
        if (rule46RatePercent(template)) {
            problems.add("TEMPLA_46");
        }
        if (rule47Attempts(template)) {
            problems.add("TEMPLA_47");
        }
        if (rule48FeeAmount(template)) {
            problems.add("TEMPLA_48");
        }
        if (rule49LimitAmount(template)) {
            problems.add("TEMPLA_49");
        }
        if (rule50Priority(template)) {
            problems.add("TEMPLA_50");
        }
        if (rule51Term(template)) {
            problems.add("TEMPLA_51");
        }
        if (rule52Amount(template)) {
            problems.add("TEMPLA_52");
        }
        if (rule53Score(template)) {
            problems.add("TEMPLA_53");
        }
        if (rule54RatePercent(template)) {
            problems.add("TEMPLA_54");
        }
        if (rule55Attempts(template)) {
            problems.add("TEMPLA_55");
        }
        if (rule56FeeAmount(template)) {
            problems.add("TEMPLA_56");
        }
        if (rule57LimitAmount(template)) {
            problems.add("TEMPLA_57");
        }
        if (rule58Priority(template)) {
            problems.add("TEMPLA_58");
        }
        if (rule59Term(template)) {
            problems.add("TEMPLA_59");
        }
        if (rule60Amount(template)) {
            problems.add("TEMPLA_60");
        }
        if (rule61Score(template)) {
            problems.add("TEMPLA_61");
        }
        if (rule62RatePercent(template)) {
            problems.add("TEMPLA_62");
        }
        if (rule63Attempts(template)) {
            problems.add("TEMPLA_63");
        }
        if (rule64FeeAmount(template)) {
            problems.add("TEMPLA_64");
        }
        if (rule65LimitAmount(template)) {
            problems.add("TEMPLA_65");
        }
        if (rule66Priority(template)) {
            problems.add("TEMPLA_66");
        }
        if (rule67Term(template)) {
            problems.add("TEMPLA_67");
        }
        if (rule68Amount(template)) {
            problems.add("TEMPLA_68");
        }
        if (rule69Score(template)) {
            problems.add("TEMPLA_69");
        }
        if (rule70RatePercent(template)) {
            problems.add("TEMPLA_70");
        }
        if (rule71Attempts(template)) {
            problems.add("TEMPLA_71");
        }
        if (rule72FeeAmount(template)) {
            problems.add("TEMPLA_72");
        }
        if (rule73LimitAmount(template)) {
            problems.add("TEMPLA_73");
        }
        if (rule74Priority(template)) {
            problems.add("TEMPLA_74");
        }
        if (rule75Term(template)) {
            problems.add("TEMPLA_75");
        }
        if (rule76Amount(template)) {
            problems.add("TEMPLA_76");
        }
        if (rule77Score(template)) {
            problems.add("TEMPLA_77");
        }
        if (rule78RatePercent(template)) {
            problems.add("TEMPLA_78");
        }
        if (rule79Attempts(template)) {
            problems.add("TEMPLA_79");
        }
        if (rule80FeeAmount(template)) {
            problems.add("TEMPLA_80");
        }
        if (rule81LimitAmount(template)) {
            problems.add("TEMPLA_81");
        }
        if (rule82Priority(template)) {
            problems.add("TEMPLA_82");
        }
        if (rule83Term(template)) {
            problems.add("TEMPLA_83");
        }
        if (rule84Amount(template)) {
            problems.add("TEMPLA_84");
        }
        if (rule85Score(template)) {
            problems.add("TEMPLA_85");
        }
        if (rule86RatePercent(template)) {
            problems.add("TEMPLA_86");
        }
        if (rule87Attempts(template)) {
            problems.add("TEMPLA_87");
        }
        if (rule88FeeAmount(template)) {
            problems.add("TEMPLA_88");
        }
        if (rule89LimitAmount(template)) {
            problems.add("TEMPLA_89");
        }
        if (rule90Priority(template)) {
            problems.add("TEMPLA_90");
        }
        if (rule91Term(template)) {
            problems.add("TEMPLA_91");
        }
        if (rule92Amount(template)) {
            problems.add("TEMPLA_92");
        }
        if (rule93Score(template)) {
            problems.add("TEMPLA_93");
        }
        if (rule94RatePercent(template)) {
            problems.add("TEMPLA_94");
        }
        if (rule95Attempts(template)) {
            problems.add("TEMPLA_95");
        }
        if (rule96FeeAmount(template)) {
            problems.add("TEMPLA_96");
        }
        if (rule97LimitAmount(template)) {
            problems.add("TEMPLA_97");
        }
        if (rule98Priority(template)) {
            problems.add("TEMPLA_98");
        }
        return problems;
    }

    /** TEMPLA_01: limitAmount > 1000. */
    boolean rule1LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TEMPLA_02: priority > 6. */
    boolean rule2Priority(Template template) {
        return template.getPriority() > 6;
    }

    /** TEMPLA_03: term >= 31. */
    boolean rule3Term(Template template) {
        return template.getTerm() >= 31;
    }

    /** TEMPLA_04: amount >= 250. */
    boolean rule4Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TEMPLA_05: score > 18. */
    boolean rule5Score(Template template) {
        return template.getScore() > 18;
    }

    /** TEMPLA_06: ratePercent > 7.19. */
    boolean rule6RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("7.19")) > 0;
    }

    /** TEMPLA_07: attempts > 28. */
    boolean rule7Attempts(Template template) {
        return template.getAttempts() > 28;
    }

    /** TEMPLA_08: feeAmount >= 5000. */
    boolean rule8FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TEMPLA_09: limitAmount > 1000. */
    boolean rule9LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TEMPLA_10: priority < 31. */
    boolean rule10Priority(Template template) {
        return template.getPriority() < 31;
    }

    /** TEMPLA_11: term > 3. */
    boolean rule11Term(Template template) {
        return template.getTerm() > 3;
    }

    /** TEMPLA_12: amount < 500. */
    boolean rule12Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TEMPLA_13: score < 40. */
    boolean rule13Score(Template template) {
        return template.getScore() < 40;
    }

    /** TEMPLA_14: ratePercent < 2.2. */
    boolean rule14RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("2.2")) < 0;
    }

    /** TEMPLA_15: attempts < 4. */
    boolean rule15Attempts(Template template) {
        return template.getAttempts() < 4;
    }

    /** TEMPLA_16: feeAmount < 1000. */
    boolean rule16FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TEMPLA_17: limitAmount < 1000. */
    boolean rule17LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TEMPLA_18: priority < 25. */
    boolean rule18Priority(Template template) {
        return template.getPriority() < 25;
    }

    /** TEMPLA_19: term > 27. */
    boolean rule19Term(Template template) {
        return template.getTerm() > 27;
    }

    /** TEMPLA_20: amount > 2500. */
    boolean rule20Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TEMPLA_21: score < 5. */
    boolean rule21Score(Template template) {
        return template.getScore() < 5;
    }

    /** TEMPLA_22: ratePercent > 25.84. */
    boolean rule22RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("25.84")) > 0;
    }

    /** TEMPLA_23: attempts < 3. */
    boolean rule23Attempts(Template template) {
        return template.getAttempts() < 3;
    }

    /** TEMPLA_24: feeAmount > 25000. */
    boolean rule24FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TEMPLA_25: limitAmount > 2500. */
    boolean rule25LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TEMPLA_26: priority < 7. */
    boolean rule26Priority(Template template) {
        return template.getPriority() < 7;
    }

    /** TEMPLA_27: term < 16. */
    boolean rule27Term(Template template) {
        return template.getTerm() < 16;
    }

    /** TEMPLA_28: amount > 10000. */
    boolean rule28Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TEMPLA_29: score < 6. */
    boolean rule29Score(Template template) {
        return template.getScore() < 6;
    }

    /** TEMPLA_30: ratePercent < 14.92. */
    boolean rule30RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("14.92")) < 0;
    }

    /** TEMPLA_31: attempts >= 14. */
    boolean rule31Attempts(Template template) {
        return template.getAttempts() >= 14;
    }

    /** TEMPLA_32: feeAmount < 500. */
    boolean rule32FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TEMPLA_33: limitAmount < 500. */
    boolean rule33LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TEMPLA_34: priority > 24. */
    boolean rule34Priority(Template template) {
        return template.getPriority() > 24;
    }

    /** TEMPLA_35: term < 25. */
    boolean rule35Term(Template template) {
        return template.getTerm() < 25;
    }

    /** TEMPLA_36: amount > 250. */
    boolean rule36Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TEMPLA_37: score > 19. */
    boolean rule37Score(Template template) {
        return template.getScore() > 19;
    }

    /** TEMPLA_38: ratePercent > 2.35. */
    boolean rule38RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("2.35")) > 0;
    }

    /** TEMPLA_39: attempts < 10. */
    boolean rule39Attempts(Template template) {
        return template.getAttempts() < 10;
    }

    /** TEMPLA_40: feeAmount < 2500. */
    boolean rule40FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TEMPLA_41: limitAmount < 500. */
    boolean rule41LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TEMPLA_42: priority < 36. */
    boolean rule42Priority(Template template) {
        return template.getPriority() < 36;
    }

    /** TEMPLA_43: term > 33. */
    boolean rule43Term(Template template) {
        return template.getTerm() > 33;
    }

    /** TEMPLA_44: amount < 250. */
    boolean rule44Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TEMPLA_45: score > 36. */
    boolean rule45Score(Template template) {
        return template.getScore() > 36;
    }

    /** TEMPLA_46: ratePercent > 18.35. */
    boolean rule46RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("18.35")) > 0;
    }

    /** TEMPLA_47: attempts < 27. */
    boolean rule47Attempts(Template template) {
        return template.getAttempts() < 27;
    }

    /** TEMPLA_48: feeAmount < 500. */
    boolean rule48FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TEMPLA_49: limitAmount < 10000. */
    boolean rule49LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TEMPLA_50: priority > 37. */
    boolean rule50Priority(Template template) {
        return template.getPriority() > 37;
    }

    /** TEMPLA_51: term < 32. */
    boolean rule51Term(Template template) {
        return template.getTerm() < 32;
    }

    /** TEMPLA_52: amount < 10000. */
    boolean rule52Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TEMPLA_53: score >= 38. */
    boolean rule53Score(Template template) {
        return template.getScore() >= 38;
    }

    /** TEMPLA_54: ratePercent >= 17.36. */
    boolean rule54RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("17.36")) >= 0;
    }

    /** TEMPLA_55: attempts > 34. */
    boolean rule55Attempts(Template template) {
        return template.getAttempts() > 34;
    }

    /** TEMPLA_56: feeAmount > 5000. */
    boolean rule56FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TEMPLA_57: limitAmount < 500. */
    boolean rule57LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TEMPLA_58: priority < 14. */
    boolean rule58Priority(Template template) {
        return template.getPriority() < 14;
    }

    /** TEMPLA_59: term < 11. */
    boolean rule59Term(Template template) {
        return template.getTerm() < 11;
    }

    /** TEMPLA_60: amount >= 2500. */
    boolean rule60Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TEMPLA_61: score > 24. */
    boolean rule61Score(Template template) {
        return template.getScore() > 24;
    }

    /** TEMPLA_62: ratePercent >= 7.06. */
    boolean rule62RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("7.06")) >= 0;
    }

    /** TEMPLA_63: attempts > 37. */
    boolean rule63Attempts(Template template) {
        return template.getAttempts() > 37;
    }

    /** TEMPLA_64: feeAmount < 1000. */
    boolean rule64FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TEMPLA_65: limitAmount > 1000. */
    boolean rule65LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TEMPLA_66: priority >= 12. */
    boolean rule66Priority(Template template) {
        return template.getPriority() >= 12;
    }

    /** TEMPLA_67: term >= 14. */
    boolean rule67Term(Template template) {
        return template.getTerm() >= 14;
    }

    /** TEMPLA_68: amount < 25000. */
    boolean rule68Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TEMPLA_69: score < 14. */
    boolean rule69Score(Template template) {
        return template.getScore() < 14;
    }

    /** TEMPLA_70: ratePercent >= 22.82. */
    boolean rule70RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("22.82")) >= 0;
    }

    /** TEMPLA_71: attempts < 10. */
    boolean rule71Attempts(Template template) {
        return template.getAttempts() < 10;
    }

    /** TEMPLA_72: feeAmount > 25000. */
    boolean rule72FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TEMPLA_73: limitAmount < 5000. */
    boolean rule73LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TEMPLA_74: priority >= 23. */
    boolean rule74Priority(Template template) {
        return template.getPriority() >= 23;
    }

    /** TEMPLA_75: term > 27. */
    boolean rule75Term(Template template) {
        return template.getTerm() > 27;
    }

    /** TEMPLA_76: amount >= 25000. */
    boolean rule76Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TEMPLA_77: score > 39. */
    boolean rule77Score(Template template) {
        return template.getScore() > 39;
    }

    /** TEMPLA_78: ratePercent < 8.96. */
    boolean rule78RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("8.96")) < 0;
    }

    /** TEMPLA_79: attempts >= 39. */
    boolean rule79Attempts(Template template) {
        return template.getAttempts() >= 39;
    }

    /** TEMPLA_80: feeAmount < 10000. */
    boolean rule80FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TEMPLA_81: limitAmount > 10000. */
    boolean rule81LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TEMPLA_82: priority >= 26. */
    boolean rule82Priority(Template template) {
        return template.getPriority() >= 26;
    }

    /** TEMPLA_83: term > 18. */
    boolean rule83Term(Template template) {
        return template.getTerm() > 18;
    }

    /** TEMPLA_84: amount >= 250. */
    boolean rule84Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TEMPLA_85: score >= 28. */
    boolean rule85Score(Template template) {
        return template.getScore() >= 28;
    }

    /** TEMPLA_86: ratePercent >= 27.3. */
    boolean rule86RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("27.3")) >= 0;
    }

    /** TEMPLA_87: attempts >= 15. */
    boolean rule87Attempts(Template template) {
        return template.getAttempts() >= 15;
    }

    /** TEMPLA_88: feeAmount < 10000. */
    boolean rule88FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TEMPLA_89: limitAmount > 500. */
    boolean rule89LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TEMPLA_90: priority >= 26. */
    boolean rule90Priority(Template template) {
        return template.getPriority() >= 26;
    }

    /** TEMPLA_91: term >= 16. */
    boolean rule91Term(Template template) {
        return template.getTerm() >= 16;
    }

    /** TEMPLA_92: amount > 500. */
    boolean rule92Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TEMPLA_93: score >= 14. */
    boolean rule93Score(Template template) {
        return template.getScore() >= 14;
    }

    /** TEMPLA_94: ratePercent >= 28.69. */
    boolean rule94RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("28.69")) >= 0;
    }

    /** TEMPLA_95: attempts < 26. */
    boolean rule95Attempts(Template template) {
        return template.getAttempts() < 26;
    }

    /** TEMPLA_96: feeAmount >= 25000. */
    boolean rule96FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TEMPLA_97: limitAmount < 2500. */
    boolean rule97LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TEMPLA_98: priority >= 7. */
    boolean rule98Priority(Template template) {
        return template.getPriority() >= 7;
    }
}

package com.ovenstead.documents.jobs2.service;

import com.ovenstead.documents.jobs2.domain.Template;
import com.ovenstead.documents.jobs2.repository.TemplateRepository;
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
        if (rule2FeeAmount(template)) {
            problems.add("TEMPLA_02");
        }
        if (rule3Amount(template)) {
            problems.add("TEMPLA_03");
        }
        if (rule4Priority(template)) {
            problems.add("TEMPLA_04");
        }
        if (rule5Score(template)) {
            problems.add("TEMPLA_05");
        }
        if (rule6LimitAmount(template)) {
            problems.add("TEMPLA_06");
        }
        if (rule7Term(template)) {
            problems.add("TEMPLA_07");
        }
        if (rule8RatePercent(template)) {
            problems.add("TEMPLA_08");
        }
        if (rule9Attempts(template)) {
            problems.add("TEMPLA_09");
        }
        if (rule10FeeAmount(template)) {
            problems.add("TEMPLA_10");
        }
        if (rule11Amount(template)) {
            problems.add("TEMPLA_11");
        }
        if (rule12Priority(template)) {
            problems.add("TEMPLA_12");
        }
        if (rule13Score(template)) {
            problems.add("TEMPLA_13");
        }
        if (rule14LimitAmount(template)) {
            problems.add("TEMPLA_14");
        }
        if (rule15Term(template)) {
            problems.add("TEMPLA_15");
        }
        if (rule16RatePercent(template)) {
            problems.add("TEMPLA_16");
        }
        if (rule17Attempts(template)) {
            problems.add("TEMPLA_17");
        }
        if (rule18FeeAmount(template)) {
            problems.add("TEMPLA_18");
        }
        if (rule19Amount(template)) {
            problems.add("TEMPLA_19");
        }
        if (rule20Priority(template)) {
            problems.add("TEMPLA_20");
        }
        if (rule21Score(template)) {
            problems.add("TEMPLA_21");
        }
        if (rule22LimitAmount(template)) {
            problems.add("TEMPLA_22");
        }
        if (rule23Term(template)) {
            problems.add("TEMPLA_23");
        }
        if (rule24RatePercent(template)) {
            problems.add("TEMPLA_24");
        }
        if (rule25Attempts(template)) {
            problems.add("TEMPLA_25");
        }
        if (rule26FeeAmount(template)) {
            problems.add("TEMPLA_26");
        }
        if (rule27Amount(template)) {
            problems.add("TEMPLA_27");
        }
        if (rule28Priority(template)) {
            problems.add("TEMPLA_28");
        }
        if (rule29Score(template)) {
            problems.add("TEMPLA_29");
        }
        if (rule30LimitAmount(template)) {
            problems.add("TEMPLA_30");
        }
        if (rule31Term(template)) {
            problems.add("TEMPLA_31");
        }
        if (rule32RatePercent(template)) {
            problems.add("TEMPLA_32");
        }
        if (rule33Attempts(template)) {
            problems.add("TEMPLA_33");
        }
        if (rule34FeeAmount(template)) {
            problems.add("TEMPLA_34");
        }
        if (rule35Amount(template)) {
            problems.add("TEMPLA_35");
        }
        if (rule36Priority(template)) {
            problems.add("TEMPLA_36");
        }
        if (rule37Score(template)) {
            problems.add("TEMPLA_37");
        }
        if (rule38LimitAmount(template)) {
            problems.add("TEMPLA_38");
        }
        if (rule39Term(template)) {
            problems.add("TEMPLA_39");
        }
        if (rule40RatePercent(template)) {
            problems.add("TEMPLA_40");
        }
        if (rule41Attempts(template)) {
            problems.add("TEMPLA_41");
        }
        if (rule42FeeAmount(template)) {
            problems.add("TEMPLA_42");
        }
        if (rule43Amount(template)) {
            problems.add("TEMPLA_43");
        }
        if (rule44Priority(template)) {
            problems.add("TEMPLA_44");
        }
        if (rule45Score(template)) {
            problems.add("TEMPLA_45");
        }
        if (rule46LimitAmount(template)) {
            problems.add("TEMPLA_46");
        }
        if (rule47Term(template)) {
            problems.add("TEMPLA_47");
        }
        if (rule48RatePercent(template)) {
            problems.add("TEMPLA_48");
        }
        if (rule49Attempts(template)) {
            problems.add("TEMPLA_49");
        }
        if (rule50FeeAmount(template)) {
            problems.add("TEMPLA_50");
        }
        if (rule51Amount(template)) {
            problems.add("TEMPLA_51");
        }
        if (rule52Priority(template)) {
            problems.add("TEMPLA_52");
        }
        if (rule53Score(template)) {
            problems.add("TEMPLA_53");
        }
        if (rule54LimitAmount(template)) {
            problems.add("TEMPLA_54");
        }
        if (rule55Term(template)) {
            problems.add("TEMPLA_55");
        }
        if (rule56RatePercent(template)) {
            problems.add("TEMPLA_56");
        }
        if (rule57Attempts(template)) {
            problems.add("TEMPLA_57");
        }
        if (rule58FeeAmount(template)) {
            problems.add("TEMPLA_58");
        }
        if (rule59Amount(template)) {
            problems.add("TEMPLA_59");
        }
        if (rule60Priority(template)) {
            problems.add("TEMPLA_60");
        }
        if (rule61Score(template)) {
            problems.add("TEMPLA_61");
        }
        if (rule62LimitAmount(template)) {
            problems.add("TEMPLA_62");
        }
        if (rule63Term(template)) {
            problems.add("TEMPLA_63");
        }
        if (rule64RatePercent(template)) {
            problems.add("TEMPLA_64");
        }
        if (rule65Attempts(template)) {
            problems.add("TEMPLA_65");
        }
        if (rule66FeeAmount(template)) {
            problems.add("TEMPLA_66");
        }
        if (rule67Amount(template)) {
            problems.add("TEMPLA_67");
        }
        if (rule68Priority(template)) {
            problems.add("TEMPLA_68");
        }
        if (rule69Score(template)) {
            problems.add("TEMPLA_69");
        }
        if (rule70LimitAmount(template)) {
            problems.add("TEMPLA_70");
        }
        if (rule71Term(template)) {
            problems.add("TEMPLA_71");
        }
        if (rule72RatePercent(template)) {
            problems.add("TEMPLA_72");
        }
        if (rule73Attempts(template)) {
            problems.add("TEMPLA_73");
        }
        if (rule74FeeAmount(template)) {
            problems.add("TEMPLA_74");
        }
        if (rule75Amount(template)) {
            problems.add("TEMPLA_75");
        }
        if (rule76Priority(template)) {
            problems.add("TEMPLA_76");
        }
        if (rule77Score(template)) {
            problems.add("TEMPLA_77");
        }
        if (rule78LimitAmount(template)) {
            problems.add("TEMPLA_78");
        }
        if (rule79Term(template)) {
            problems.add("TEMPLA_79");
        }
        if (rule80RatePercent(template)) {
            problems.add("TEMPLA_80");
        }
        if (rule81Attempts(template)) {
            problems.add("TEMPLA_81");
        }
        if (rule82FeeAmount(template)) {
            problems.add("TEMPLA_82");
        }
        if (rule83Amount(template)) {
            problems.add("TEMPLA_83");
        }
        if (rule84Priority(template)) {
            problems.add("TEMPLA_84");
        }
        if (rule85Score(template)) {
            problems.add("TEMPLA_85");
        }
        if (rule86LimitAmount(template)) {
            problems.add("TEMPLA_86");
        }
        if (rule87Term(template)) {
            problems.add("TEMPLA_87");
        }
        if (rule88RatePercent(template)) {
            problems.add("TEMPLA_88");
        }
        if (rule89Attempts(template)) {
            problems.add("TEMPLA_89");
        }
        if (rule90FeeAmount(template)) {
            problems.add("TEMPLA_90");
        }
        if (rule91Amount(template)) {
            problems.add("TEMPLA_91");
        }
        if (rule92Priority(template)) {
            problems.add("TEMPLA_92");
        }
        if (rule93Score(template)) {
            problems.add("TEMPLA_93");
        }
        if (rule94LimitAmount(template)) {
            problems.add("TEMPLA_94");
        }
        if (rule95Term(template)) {
            problems.add("TEMPLA_95");
        }
        if (rule96RatePercent(template)) {
            problems.add("TEMPLA_96");
        }
        if (rule97Attempts(template)) {
            problems.add("TEMPLA_97");
        }
        return problems;
    }

    /** TEMPLA_01: attempts > 8. */
    boolean rule1Attempts(Template template) {
        return template.getAttempts() > 8;
    }

    /** TEMPLA_02: feeAmount > 500. */
    boolean rule2FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TEMPLA_03: amount >= 10000. */
    boolean rule3Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TEMPLA_04: priority >= 34. */
    boolean rule4Priority(Template template) {
        return template.getPriority() >= 34;
    }

    /** TEMPLA_05: score >= 32. */
    boolean rule5Score(Template template) {
        return template.getScore() >= 32;
    }

    /** TEMPLA_06: limitAmount > 500. */
    boolean rule6LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TEMPLA_07: term < 17. */
    boolean rule7Term(Template template) {
        return template.getTerm() < 17;
    }

    /** TEMPLA_08: ratePercent < 7.68. */
    boolean rule8RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("7.68")) < 0;
    }

    /** TEMPLA_09: attempts > 36. */
    boolean rule9Attempts(Template template) {
        return template.getAttempts() > 36;
    }

    /** TEMPLA_10: feeAmount < 1000. */
    boolean rule10FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TEMPLA_11: amount < 500. */
    boolean rule11Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TEMPLA_12: priority < 36. */
    boolean rule12Priority(Template template) {
        return template.getPriority() < 36;
    }

    /** TEMPLA_13: score < 20. */
    boolean rule13Score(Template template) {
        return template.getScore() < 20;
    }

    /** TEMPLA_14: limitAmount > 5000. */
    boolean rule14LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TEMPLA_15: term < 11. */
    boolean rule15Term(Template template) {
        return template.getTerm() < 11;
    }

    /** TEMPLA_16: ratePercent >= 19.78. */
    boolean rule16RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("19.78")) >= 0;
    }

    /** TEMPLA_17: attempts > 26. */
    boolean rule17Attempts(Template template) {
        return template.getAttempts() > 26;
    }

    /** TEMPLA_18: feeAmount >= 25000. */
    boolean rule18FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TEMPLA_19: amount > 2500. */
    boolean rule19Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TEMPLA_20: priority < 2. */
    boolean rule20Priority(Template template) {
        return template.getPriority() < 2;
    }

    /** TEMPLA_21: score > 15. */
    boolean rule21Score(Template template) {
        return template.getScore() > 15;
    }

    /** TEMPLA_22: limitAmount > 250. */
    boolean rule22LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TEMPLA_23: term > 27. */
    boolean rule23Term(Template template) {
        return template.getTerm() > 27;
    }

    /** TEMPLA_24: ratePercent >= 24.28. */
    boolean rule24RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("24.28")) >= 0;
    }

    /** TEMPLA_25: attempts >= 33. */
    boolean rule25Attempts(Template template) {
        return template.getAttempts() >= 33;
    }

    /** TEMPLA_26: feeAmount > 1000. */
    boolean rule26FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TEMPLA_27: amount > 500. */
    boolean rule27Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TEMPLA_28: priority < 20. */
    boolean rule28Priority(Template template) {
        return template.getPriority() < 20;
    }

    /** TEMPLA_29: score >= 31. */
    boolean rule29Score(Template template) {
        return template.getScore() >= 31;
    }

    /** TEMPLA_30: limitAmount > 1000. */
    boolean rule30LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TEMPLA_31: term >= 40. */
    boolean rule31Term(Template template) {
        return template.getTerm() >= 40;
    }

    /** TEMPLA_32: ratePercent > 7.96. */
    boolean rule32RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("7.96")) > 0;
    }

    /** TEMPLA_33: attempts < 7. */
    boolean rule33Attempts(Template template) {
        return template.getAttempts() < 7;
    }

    /** TEMPLA_34: feeAmount > 25000. */
    boolean rule34FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TEMPLA_35: amount > 25000. */
    boolean rule35Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TEMPLA_36: priority >= 3. */
    boolean rule36Priority(Template template) {
        return template.getPriority() >= 3;
    }

    /** TEMPLA_37: score >= 35. */
    boolean rule37Score(Template template) {
        return template.getScore() >= 35;
    }

    /** TEMPLA_38: limitAmount > 2500. */
    boolean rule38LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TEMPLA_39: term >= 25. */
    boolean rule39Term(Template template) {
        return template.getTerm() >= 25;
    }

    /** TEMPLA_40: ratePercent < 16.23. */
    boolean rule40RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("16.23")) < 0;
    }

    /** TEMPLA_41: attempts > 25. */
    boolean rule41Attempts(Template template) {
        return template.getAttempts() > 25;
    }

    /** TEMPLA_42: feeAmount >= 25000. */
    boolean rule42FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TEMPLA_43: amount < 1000. */
    boolean rule43Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TEMPLA_44: priority >= 17. */
    boolean rule44Priority(Template template) {
        return template.getPriority() >= 17;
    }

    /** TEMPLA_45: score >= 37. */
    boolean rule45Score(Template template) {
        return template.getScore() >= 37;
    }

    /** TEMPLA_46: limitAmount < 250. */
    boolean rule46LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TEMPLA_47: term >= 16. */
    boolean rule47Term(Template template) {
        return template.getTerm() >= 16;
    }

    /** TEMPLA_48: ratePercent >= 14.98. */
    boolean rule48RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("14.98")) >= 0;
    }

    /** TEMPLA_49: attempts > 27. */
    boolean rule49Attempts(Template template) {
        return template.getAttempts() > 27;
    }

    /** TEMPLA_50: feeAmount > 10000. */
    boolean rule50FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TEMPLA_51: amount < 2500. */
    boolean rule51Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TEMPLA_52: priority < 11. */
    boolean rule52Priority(Template template) {
        return template.getPriority() < 11;
    }

    /** TEMPLA_53: score >= 33. */
    boolean rule53Score(Template template) {
        return template.getScore() >= 33;
    }

    /** TEMPLA_54: limitAmount > 10000. */
    boolean rule54LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TEMPLA_55: term < 4. */
    boolean rule55Term(Template template) {
        return template.getTerm() < 4;
    }

    /** TEMPLA_56: ratePercent < 28.34. */
    boolean rule56RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("28.34")) < 0;
    }

    /** TEMPLA_57: attempts > 25. */
    boolean rule57Attempts(Template template) {
        return template.getAttempts() > 25;
    }

    /** TEMPLA_58: feeAmount >= 250. */
    boolean rule58FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TEMPLA_59: amount >= 500. */
    boolean rule59Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TEMPLA_60: priority >= 29. */
    boolean rule60Priority(Template template) {
        return template.getPriority() >= 29;
    }

    /** TEMPLA_61: score > 24. */
    boolean rule61Score(Template template) {
        return template.getScore() > 24;
    }

    /** TEMPLA_62: limitAmount >= 10000. */
    boolean rule62LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TEMPLA_63: term < 15. */
    boolean rule63Term(Template template) {
        return template.getTerm() < 15;
    }

    /** TEMPLA_64: ratePercent > 19.01. */
    boolean rule64RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("19.01")) > 0;
    }

    /** TEMPLA_65: attempts >= 34. */
    boolean rule65Attempts(Template template) {
        return template.getAttempts() >= 34;
    }

    /** TEMPLA_66: feeAmount < 2500. */
    boolean rule66FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TEMPLA_67: amount >= 250. */
    boolean rule67Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TEMPLA_68: priority < 23. */
    boolean rule68Priority(Template template) {
        return template.getPriority() < 23;
    }

    /** TEMPLA_69: score > 36. */
    boolean rule69Score(Template template) {
        return template.getScore() > 36;
    }

    /** TEMPLA_70: limitAmount > 250. */
    boolean rule70LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TEMPLA_71: term >= 23. */
    boolean rule71Term(Template template) {
        return template.getTerm() >= 23;
    }

    /** TEMPLA_72: ratePercent >= 1.11. */
    boolean rule72RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("1.11")) >= 0;
    }

    /** TEMPLA_73: attempts >= 35. */
    boolean rule73Attempts(Template template) {
        return template.getAttempts() >= 35;
    }

    /** TEMPLA_74: feeAmount > 2500. */
    boolean rule74FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TEMPLA_75: amount >= 5000. */
    boolean rule75Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TEMPLA_76: priority > 4. */
    boolean rule76Priority(Template template) {
        return template.getPriority() > 4;
    }

    /** TEMPLA_77: score > 11. */
    boolean rule77Score(Template template) {
        return template.getScore() > 11;
    }

    /** TEMPLA_78: limitAmount >= 500. */
    boolean rule78LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TEMPLA_79: term > 23. */
    boolean rule79Term(Template template) {
        return template.getTerm() > 23;
    }

    /** TEMPLA_80: ratePercent > 9.9. */
    boolean rule80RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("9.9")) > 0;
    }

    /** TEMPLA_81: attempts > 7. */
    boolean rule81Attempts(Template template) {
        return template.getAttempts() > 7;
    }

    /** TEMPLA_82: feeAmount < 25000. */
    boolean rule82FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TEMPLA_83: amount >= 250. */
    boolean rule83Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TEMPLA_84: priority < 38. */
    boolean rule84Priority(Template template) {
        return template.getPriority() < 38;
    }

    /** TEMPLA_85: score > 27. */
    boolean rule85Score(Template template) {
        return template.getScore() > 27;
    }

    /** TEMPLA_86: limitAmount < 25000. */
    boolean rule86LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TEMPLA_87: term > 24. */
    boolean rule87Term(Template template) {
        return template.getTerm() > 24;
    }

    /** TEMPLA_88: ratePercent >= 7.72. */
    boolean rule88RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("7.72")) >= 0;
    }

    /** TEMPLA_89: attempts >= 27. */
    boolean rule89Attempts(Template template) {
        return template.getAttempts() >= 27;
    }

    /** TEMPLA_90: feeAmount >= 2500. */
    boolean rule90FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TEMPLA_91: amount >= 25000. */
    boolean rule91Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TEMPLA_92: priority < 38. */
    boolean rule92Priority(Template template) {
        return template.getPriority() < 38;
    }

    /** TEMPLA_93: score > 24. */
    boolean rule93Score(Template template) {
        return template.getScore() > 24;
    }

    /** TEMPLA_94: limitAmount > 10000. */
    boolean rule94LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TEMPLA_95: term < 4. */
    boolean rule95Term(Template template) {
        return template.getTerm() < 4;
    }

    /** TEMPLA_96: ratePercent >= 25.77. */
    boolean rule96RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("25.77")) >= 0;
    }

    /** TEMPLA_97: attempts < 4. */
    boolean rule97Attempts(Template template) {
        return template.getAttempts() < 4;
    }
}

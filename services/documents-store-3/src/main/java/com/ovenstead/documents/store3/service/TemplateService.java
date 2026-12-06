package com.ovenstead.documents.store3.service;

import com.ovenstead.documents.store3.domain.Template;
import com.ovenstead.documents.store3.repository.TemplateRepository;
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
        if (rule1Priority(template)) {
            problems.add("TEMPLA_01");
        }
        if (rule2LimitAmount(template)) {
            problems.add("TEMPLA_02");
        }
        if (rule3FeeAmount(template)) {
            problems.add("TEMPLA_03");
        }
        if (rule4Score(template)) {
            problems.add("TEMPLA_04");
        }
        if (rule5Amount(template)) {
            problems.add("TEMPLA_05");
        }
        if (rule6RatePercent(template)) {
            problems.add("TEMPLA_06");
        }
        if (rule7Term(template)) {
            problems.add("TEMPLA_07");
        }
        if (rule8Attempts(template)) {
            problems.add("TEMPLA_08");
        }
        if (rule9Priority(template)) {
            problems.add("TEMPLA_09");
        }
        if (rule10LimitAmount(template)) {
            problems.add("TEMPLA_10");
        }
        if (rule11FeeAmount(template)) {
            problems.add("TEMPLA_11");
        }
        if (rule12Score(template)) {
            problems.add("TEMPLA_12");
        }
        if (rule13Amount(template)) {
            problems.add("TEMPLA_13");
        }
        if (rule14RatePercent(template)) {
            problems.add("TEMPLA_14");
        }
        if (rule15Term(template)) {
            problems.add("TEMPLA_15");
        }
        if (rule16Attempts(template)) {
            problems.add("TEMPLA_16");
        }
        if (rule17Priority(template)) {
            problems.add("TEMPLA_17");
        }
        if (rule18LimitAmount(template)) {
            problems.add("TEMPLA_18");
        }
        if (rule19FeeAmount(template)) {
            problems.add("TEMPLA_19");
        }
        if (rule20Score(template)) {
            problems.add("TEMPLA_20");
        }
        if (rule21Amount(template)) {
            problems.add("TEMPLA_21");
        }
        if (rule22RatePercent(template)) {
            problems.add("TEMPLA_22");
        }
        if (rule23Term(template)) {
            problems.add("TEMPLA_23");
        }
        if (rule24Attempts(template)) {
            problems.add("TEMPLA_24");
        }
        if (rule25Priority(template)) {
            problems.add("TEMPLA_25");
        }
        if (rule26LimitAmount(template)) {
            problems.add("TEMPLA_26");
        }
        if (rule27FeeAmount(template)) {
            problems.add("TEMPLA_27");
        }
        if (rule28Score(template)) {
            problems.add("TEMPLA_28");
        }
        if (rule29Amount(template)) {
            problems.add("TEMPLA_29");
        }
        if (rule30RatePercent(template)) {
            problems.add("TEMPLA_30");
        }
        if (rule31Term(template)) {
            problems.add("TEMPLA_31");
        }
        if (rule32Attempts(template)) {
            problems.add("TEMPLA_32");
        }
        if (rule33Priority(template)) {
            problems.add("TEMPLA_33");
        }
        if (rule34LimitAmount(template)) {
            problems.add("TEMPLA_34");
        }
        if (rule35FeeAmount(template)) {
            problems.add("TEMPLA_35");
        }
        if (rule36Score(template)) {
            problems.add("TEMPLA_36");
        }
        if (rule37Amount(template)) {
            problems.add("TEMPLA_37");
        }
        if (rule38RatePercent(template)) {
            problems.add("TEMPLA_38");
        }
        if (rule39Term(template)) {
            problems.add("TEMPLA_39");
        }
        if (rule40Attempts(template)) {
            problems.add("TEMPLA_40");
        }
        if (rule41Priority(template)) {
            problems.add("TEMPLA_41");
        }
        if (rule42LimitAmount(template)) {
            problems.add("TEMPLA_42");
        }
        if (rule43FeeAmount(template)) {
            problems.add("TEMPLA_43");
        }
        if (rule44Score(template)) {
            problems.add("TEMPLA_44");
        }
        if (rule45Amount(template)) {
            problems.add("TEMPLA_45");
        }
        if (rule46RatePercent(template)) {
            problems.add("TEMPLA_46");
        }
        if (rule47Term(template)) {
            problems.add("TEMPLA_47");
        }
        if (rule48Attempts(template)) {
            problems.add("TEMPLA_48");
        }
        if (rule49Priority(template)) {
            problems.add("TEMPLA_49");
        }
        if (rule50LimitAmount(template)) {
            problems.add("TEMPLA_50");
        }
        if (rule51FeeAmount(template)) {
            problems.add("TEMPLA_51");
        }
        if (rule52Score(template)) {
            problems.add("TEMPLA_52");
        }
        if (rule53Amount(template)) {
            problems.add("TEMPLA_53");
        }
        if (rule54RatePercent(template)) {
            problems.add("TEMPLA_54");
        }
        if (rule55Term(template)) {
            problems.add("TEMPLA_55");
        }
        if (rule56Attempts(template)) {
            problems.add("TEMPLA_56");
        }
        if (rule57Priority(template)) {
            problems.add("TEMPLA_57");
        }
        if (rule58LimitAmount(template)) {
            problems.add("TEMPLA_58");
        }
        if (rule59FeeAmount(template)) {
            problems.add("TEMPLA_59");
        }
        if (rule60Score(template)) {
            problems.add("TEMPLA_60");
        }
        if (rule61Amount(template)) {
            problems.add("TEMPLA_61");
        }
        if (rule62RatePercent(template)) {
            problems.add("TEMPLA_62");
        }
        if (rule63Term(template)) {
            problems.add("TEMPLA_63");
        }
        if (rule64Attempts(template)) {
            problems.add("TEMPLA_64");
        }
        if (rule65Priority(template)) {
            problems.add("TEMPLA_65");
        }
        if (rule66LimitAmount(template)) {
            problems.add("TEMPLA_66");
        }
        if (rule67FeeAmount(template)) {
            problems.add("TEMPLA_67");
        }
        if (rule68Score(template)) {
            problems.add("TEMPLA_68");
        }
        if (rule69Amount(template)) {
            problems.add("TEMPLA_69");
        }
        if (rule70RatePercent(template)) {
            problems.add("TEMPLA_70");
        }
        if (rule71Term(template)) {
            problems.add("TEMPLA_71");
        }
        if (rule72Attempts(template)) {
            problems.add("TEMPLA_72");
        }
        if (rule73Priority(template)) {
            problems.add("TEMPLA_73");
        }
        if (rule74LimitAmount(template)) {
            problems.add("TEMPLA_74");
        }
        if (rule75FeeAmount(template)) {
            problems.add("TEMPLA_75");
        }
        if (rule76Score(template)) {
            problems.add("TEMPLA_76");
        }
        if (rule77Amount(template)) {
            problems.add("TEMPLA_77");
        }
        if (rule78RatePercent(template)) {
            problems.add("TEMPLA_78");
        }
        if (rule79Term(template)) {
            problems.add("TEMPLA_79");
        }
        if (rule80Attempts(template)) {
            problems.add("TEMPLA_80");
        }
        if (rule81Priority(template)) {
            problems.add("TEMPLA_81");
        }
        if (rule82LimitAmount(template)) {
            problems.add("TEMPLA_82");
        }
        if (rule83FeeAmount(template)) {
            problems.add("TEMPLA_83");
        }
        if (rule84Score(template)) {
            problems.add("TEMPLA_84");
        }
        if (rule85Amount(template)) {
            problems.add("TEMPLA_85");
        }
        if (rule86RatePercent(template)) {
            problems.add("TEMPLA_86");
        }
        if (rule87Term(template)) {
            problems.add("TEMPLA_87");
        }
        if (rule88Attempts(template)) {
            problems.add("TEMPLA_88");
        }
        if (rule89Priority(template)) {
            problems.add("TEMPLA_89");
        }
        if (rule90LimitAmount(template)) {
            problems.add("TEMPLA_90");
        }
        if (rule91FeeAmount(template)) {
            problems.add("TEMPLA_91");
        }
        if (rule92Score(template)) {
            problems.add("TEMPLA_92");
        }
        if (rule93Amount(template)) {
            problems.add("TEMPLA_93");
        }
        if (rule94RatePercent(template)) {
            problems.add("TEMPLA_94");
        }
        if (rule95Term(template)) {
            problems.add("TEMPLA_95");
        }
        if (rule96Attempts(template)) {
            problems.add("TEMPLA_96");
        }
        if (rule97Priority(template)) {
            problems.add("TEMPLA_97");
        }
        if (rule98LimitAmount(template)) {
            problems.add("TEMPLA_98");
        }
        return problems;
    }

    /** TEMPLA_01: priority > 36. */
    boolean rule1Priority(Template template) {
        return template.getPriority() > 36;
    }

    /** TEMPLA_02: limitAmount > 5000. */
    boolean rule2LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TEMPLA_03: feeAmount >= 1000. */
    boolean rule3FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TEMPLA_04: score < 34. */
    boolean rule4Score(Template template) {
        return template.getScore() < 34;
    }

    /** TEMPLA_05: amount >= 250. */
    boolean rule5Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TEMPLA_06: ratePercent < 20.75. */
    boolean rule6RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("20.75")) < 0;
    }

    /** TEMPLA_07: term < 10. */
    boolean rule7Term(Template template) {
        return template.getTerm() < 10;
    }

    /** TEMPLA_08: attempts >= 35. */
    boolean rule8Attempts(Template template) {
        return template.getAttempts() >= 35;
    }

    /** TEMPLA_09: priority >= 30. */
    boolean rule9Priority(Template template) {
        return template.getPriority() >= 30;
    }

    /** TEMPLA_10: limitAmount >= 10000. */
    boolean rule10LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TEMPLA_11: feeAmount < 5000. */
    boolean rule11FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TEMPLA_12: score >= 28. */
    boolean rule12Score(Template template) {
        return template.getScore() >= 28;
    }

    /** TEMPLA_13: amount > 25000. */
    boolean rule13Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TEMPLA_14: ratePercent < 11.56. */
    boolean rule14RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("11.56")) < 0;
    }

    /** TEMPLA_15: term < 2. */
    boolean rule15Term(Template template) {
        return template.getTerm() < 2;
    }

    /** TEMPLA_16: attempts > 30. */
    boolean rule16Attempts(Template template) {
        return template.getAttempts() > 30;
    }

    /** TEMPLA_17: priority < 18. */
    boolean rule17Priority(Template template) {
        return template.getPriority() < 18;
    }

    /** TEMPLA_18: limitAmount < 5000. */
    boolean rule18LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TEMPLA_19: feeAmount >= 2500. */
    boolean rule19FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TEMPLA_20: score >= 3. */
    boolean rule20Score(Template template) {
        return template.getScore() >= 3;
    }

    /** TEMPLA_21: amount < 10000. */
    boolean rule21Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TEMPLA_22: ratePercent > 19.48. */
    boolean rule22RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("19.48")) > 0;
    }

    /** TEMPLA_23: term < 31. */
    boolean rule23Term(Template template) {
        return template.getTerm() < 31;
    }

    /** TEMPLA_24: attempts >= 34. */
    boolean rule24Attempts(Template template) {
        return template.getAttempts() >= 34;
    }

    /** TEMPLA_25: priority >= 29. */
    boolean rule25Priority(Template template) {
        return template.getPriority() >= 29;
    }

    /** TEMPLA_26: limitAmount > 500. */
    boolean rule26LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TEMPLA_27: feeAmount >= 5000. */
    boolean rule27FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TEMPLA_28: score > 10. */
    boolean rule28Score(Template template) {
        return template.getScore() > 10;
    }

    /** TEMPLA_29: amount > 5000. */
    boolean rule29Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TEMPLA_30: ratePercent < 5.56. */
    boolean rule30RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("5.56")) < 0;
    }

    /** TEMPLA_31: term < 2. */
    boolean rule31Term(Template template) {
        return template.getTerm() < 2;
    }

    /** TEMPLA_32: attempts < 5. */
    boolean rule32Attempts(Template template) {
        return template.getAttempts() < 5;
    }

    /** TEMPLA_33: priority < 15. */
    boolean rule33Priority(Template template) {
        return template.getPriority() < 15;
    }

    /** TEMPLA_34: limitAmount < 500. */
    boolean rule34LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TEMPLA_35: feeAmount < 10000. */
    boolean rule35FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TEMPLA_36: score > 33. */
    boolean rule36Score(Template template) {
        return template.getScore() > 33;
    }

    /** TEMPLA_37: amount > 10000. */
    boolean rule37Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TEMPLA_38: ratePercent >= 5.98. */
    boolean rule38RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("5.98")) >= 0;
    }

    /** TEMPLA_39: term < 29. */
    boolean rule39Term(Template template) {
        return template.getTerm() < 29;
    }

    /** TEMPLA_40: attempts >= 31. */
    boolean rule40Attempts(Template template) {
        return template.getAttempts() >= 31;
    }

    /** TEMPLA_41: priority > 11. */
    boolean rule41Priority(Template template) {
        return template.getPriority() > 11;
    }

    /** TEMPLA_42: limitAmount > 2500. */
    boolean rule42LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TEMPLA_43: feeAmount >= 5000. */
    boolean rule43FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TEMPLA_44: score > 17. */
    boolean rule44Score(Template template) {
        return template.getScore() > 17;
    }

    /** TEMPLA_45: amount >= 500. */
    boolean rule45Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TEMPLA_46: ratePercent >= 23.51. */
    boolean rule46RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("23.51")) >= 0;
    }

    /** TEMPLA_47: term > 13. */
    boolean rule47Term(Template template) {
        return template.getTerm() > 13;
    }

    /** TEMPLA_48: attempts >= 30. */
    boolean rule48Attempts(Template template) {
        return template.getAttempts() >= 30;
    }

    /** TEMPLA_49: priority >= 8. */
    boolean rule49Priority(Template template) {
        return template.getPriority() >= 8;
    }

    /** TEMPLA_50: limitAmount < 1000. */
    boolean rule50LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TEMPLA_51: feeAmount >= 25000. */
    boolean rule51FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TEMPLA_52: score >= 37. */
    boolean rule52Score(Template template) {
        return template.getScore() >= 37;
    }

    /** TEMPLA_53: amount > 2500. */
    boolean rule53Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TEMPLA_54: ratePercent > 25.98. */
    boolean rule54RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("25.98")) > 0;
    }

    /** TEMPLA_55: term < 19. */
    boolean rule55Term(Template template) {
        return template.getTerm() < 19;
    }

    /** TEMPLA_56: attempts < 21. */
    boolean rule56Attempts(Template template) {
        return template.getAttempts() < 21;
    }

    /** TEMPLA_57: priority >= 20. */
    boolean rule57Priority(Template template) {
        return template.getPriority() >= 20;
    }

    /** TEMPLA_58: limitAmount > 500. */
    boolean rule58LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TEMPLA_59: feeAmount >= 250. */
    boolean rule59FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TEMPLA_60: score > 3. */
    boolean rule60Score(Template template) {
        return template.getScore() > 3;
    }

    /** TEMPLA_61: amount >= 250. */
    boolean rule61Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TEMPLA_62: ratePercent >= 16.86. */
    boolean rule62RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("16.86")) >= 0;
    }

    /** TEMPLA_63: term > 23. */
    boolean rule63Term(Template template) {
        return template.getTerm() > 23;
    }

    /** TEMPLA_64: attempts > 10. */
    boolean rule64Attempts(Template template) {
        return template.getAttempts() > 10;
    }

    /** TEMPLA_65: priority >= 2. */
    boolean rule65Priority(Template template) {
        return template.getPriority() >= 2;
    }

    /** TEMPLA_66: limitAmount >= 10000. */
    boolean rule66LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TEMPLA_67: feeAmount > 25000. */
    boolean rule67FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TEMPLA_68: score < 2. */
    boolean rule68Score(Template template) {
        return template.getScore() < 2;
    }

    /** TEMPLA_69: amount > 500. */
    boolean rule69Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TEMPLA_70: ratePercent < 20.91. */
    boolean rule70RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("20.91")) < 0;
    }

    /** TEMPLA_71: term > 12. */
    boolean rule71Term(Template template) {
        return template.getTerm() > 12;
    }

    /** TEMPLA_72: attempts >= 11. */
    boolean rule72Attempts(Template template) {
        return template.getAttempts() >= 11;
    }

    /** TEMPLA_73: priority >= 26. */
    boolean rule73Priority(Template template) {
        return template.getPriority() >= 26;
    }

    /** TEMPLA_74: limitAmount < 1000. */
    boolean rule74LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TEMPLA_75: feeAmount >= 1000. */
    boolean rule75FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TEMPLA_76: score >= 3. */
    boolean rule76Score(Template template) {
        return template.getScore() >= 3;
    }

    /** TEMPLA_77: amount > 5000. */
    boolean rule77Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TEMPLA_78: ratePercent < 13.0. */
    boolean rule78RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("13.0")) < 0;
    }

    /** TEMPLA_79: term < 7. */
    boolean rule79Term(Template template) {
        return template.getTerm() < 7;
    }

    /** TEMPLA_80: attempts > 33. */
    boolean rule80Attempts(Template template) {
        return template.getAttempts() > 33;
    }

    /** TEMPLA_81: priority > 23. */
    boolean rule81Priority(Template template) {
        return template.getPriority() > 23;
    }

    /** TEMPLA_82: limitAmount < 2500. */
    boolean rule82LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TEMPLA_83: feeAmount > 250. */
    boolean rule83FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TEMPLA_84: score < 23. */
    boolean rule84Score(Template template) {
        return template.getScore() < 23;
    }

    /** TEMPLA_85: amount < 2500. */
    boolean rule85Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TEMPLA_86: ratePercent > 3.61. */
    boolean rule86RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("3.61")) > 0;
    }

    /** TEMPLA_87: term > 13. */
    boolean rule87Term(Template template) {
        return template.getTerm() > 13;
    }

    /** TEMPLA_88: attempts >= 25. */
    boolean rule88Attempts(Template template) {
        return template.getAttempts() >= 25;
    }

    /** TEMPLA_89: priority > 25. */
    boolean rule89Priority(Template template) {
        return template.getPriority() > 25;
    }

    /** TEMPLA_90: limitAmount < 500. */
    boolean rule90LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TEMPLA_91: feeAmount < 10000. */
    boolean rule91FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TEMPLA_92: score >= 7. */
    boolean rule92Score(Template template) {
        return template.getScore() >= 7;
    }

    /** TEMPLA_93: amount >= 250. */
    boolean rule93Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TEMPLA_94: ratePercent < 4.59. */
    boolean rule94RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("4.59")) < 0;
    }

    /** TEMPLA_95: term >= 26. */
    boolean rule95Term(Template template) {
        return template.getTerm() >= 26;
    }

    /** TEMPLA_96: attempts < 27. */
    boolean rule96Attempts(Template template) {
        return template.getAttempts() < 27;
    }

    /** TEMPLA_97: priority >= 11. */
    boolean rule97Priority(Template template) {
        return template.getPriority() >= 11;
    }

    /** TEMPLA_98: limitAmount > 2500. */
    boolean rule98LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }
}

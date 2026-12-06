package com.ovenstead.documents.core3.service;

import com.ovenstead.documents.core3.domain.Template;
import com.ovenstead.documents.core3.repository.TemplateRepository;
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
        if (rule1FeeAmount(template)) {
            problems.add("TEMPLA_01");
        }
        if (rule2LimitAmount(template)) {
            problems.add("TEMPLA_02");
        }
        if (rule3Score(template)) {
            problems.add("TEMPLA_03");
        }
        if (rule4Amount(template)) {
            problems.add("TEMPLA_04");
        }
        if (rule5Attempts(template)) {
            problems.add("TEMPLA_05");
        }
        if (rule6Priority(template)) {
            problems.add("TEMPLA_06");
        }
        if (rule7Term(template)) {
            problems.add("TEMPLA_07");
        }
        if (rule8RatePercent(template)) {
            problems.add("TEMPLA_08");
        }
        if (rule9FeeAmount(template)) {
            problems.add("TEMPLA_09");
        }
        if (rule10LimitAmount(template)) {
            problems.add("TEMPLA_10");
        }
        if (rule11Score(template)) {
            problems.add("TEMPLA_11");
        }
        if (rule12Amount(template)) {
            problems.add("TEMPLA_12");
        }
        if (rule13Attempts(template)) {
            problems.add("TEMPLA_13");
        }
        if (rule14Priority(template)) {
            problems.add("TEMPLA_14");
        }
        if (rule15Term(template)) {
            problems.add("TEMPLA_15");
        }
        if (rule16RatePercent(template)) {
            problems.add("TEMPLA_16");
        }
        if (rule17FeeAmount(template)) {
            problems.add("TEMPLA_17");
        }
        if (rule18LimitAmount(template)) {
            problems.add("TEMPLA_18");
        }
        if (rule19Score(template)) {
            problems.add("TEMPLA_19");
        }
        if (rule20Amount(template)) {
            problems.add("TEMPLA_20");
        }
        if (rule21Attempts(template)) {
            problems.add("TEMPLA_21");
        }
        if (rule22Priority(template)) {
            problems.add("TEMPLA_22");
        }
        if (rule23Term(template)) {
            problems.add("TEMPLA_23");
        }
        if (rule24RatePercent(template)) {
            problems.add("TEMPLA_24");
        }
        if (rule25FeeAmount(template)) {
            problems.add("TEMPLA_25");
        }
        if (rule26LimitAmount(template)) {
            problems.add("TEMPLA_26");
        }
        if (rule27Score(template)) {
            problems.add("TEMPLA_27");
        }
        if (rule28Amount(template)) {
            problems.add("TEMPLA_28");
        }
        if (rule29Attempts(template)) {
            problems.add("TEMPLA_29");
        }
        if (rule30Priority(template)) {
            problems.add("TEMPLA_30");
        }
        if (rule31Term(template)) {
            problems.add("TEMPLA_31");
        }
        if (rule32RatePercent(template)) {
            problems.add("TEMPLA_32");
        }
        if (rule33FeeAmount(template)) {
            problems.add("TEMPLA_33");
        }
        if (rule34LimitAmount(template)) {
            problems.add("TEMPLA_34");
        }
        if (rule35Score(template)) {
            problems.add("TEMPLA_35");
        }
        if (rule36Amount(template)) {
            problems.add("TEMPLA_36");
        }
        if (rule37Attempts(template)) {
            problems.add("TEMPLA_37");
        }
        if (rule38Priority(template)) {
            problems.add("TEMPLA_38");
        }
        if (rule39Term(template)) {
            problems.add("TEMPLA_39");
        }
        if (rule40RatePercent(template)) {
            problems.add("TEMPLA_40");
        }
        if (rule41FeeAmount(template)) {
            problems.add("TEMPLA_41");
        }
        if (rule42LimitAmount(template)) {
            problems.add("TEMPLA_42");
        }
        if (rule43Score(template)) {
            problems.add("TEMPLA_43");
        }
        if (rule44Amount(template)) {
            problems.add("TEMPLA_44");
        }
        if (rule45Attempts(template)) {
            problems.add("TEMPLA_45");
        }
        if (rule46Priority(template)) {
            problems.add("TEMPLA_46");
        }
        if (rule47Term(template)) {
            problems.add("TEMPLA_47");
        }
        if (rule48RatePercent(template)) {
            problems.add("TEMPLA_48");
        }
        if (rule49FeeAmount(template)) {
            problems.add("TEMPLA_49");
        }
        if (rule50LimitAmount(template)) {
            problems.add("TEMPLA_50");
        }
        if (rule51Score(template)) {
            problems.add("TEMPLA_51");
        }
        if (rule52Amount(template)) {
            problems.add("TEMPLA_52");
        }
        if (rule53Attempts(template)) {
            problems.add("TEMPLA_53");
        }
        if (rule54Priority(template)) {
            problems.add("TEMPLA_54");
        }
        if (rule55Term(template)) {
            problems.add("TEMPLA_55");
        }
        if (rule56RatePercent(template)) {
            problems.add("TEMPLA_56");
        }
        if (rule57FeeAmount(template)) {
            problems.add("TEMPLA_57");
        }
        if (rule58LimitAmount(template)) {
            problems.add("TEMPLA_58");
        }
        if (rule59Score(template)) {
            problems.add("TEMPLA_59");
        }
        if (rule60Amount(template)) {
            problems.add("TEMPLA_60");
        }
        if (rule61Attempts(template)) {
            problems.add("TEMPLA_61");
        }
        if (rule62Priority(template)) {
            problems.add("TEMPLA_62");
        }
        if (rule63Term(template)) {
            problems.add("TEMPLA_63");
        }
        if (rule64RatePercent(template)) {
            problems.add("TEMPLA_64");
        }
        if (rule65FeeAmount(template)) {
            problems.add("TEMPLA_65");
        }
        if (rule66LimitAmount(template)) {
            problems.add("TEMPLA_66");
        }
        if (rule67Score(template)) {
            problems.add("TEMPLA_67");
        }
        if (rule68Amount(template)) {
            problems.add("TEMPLA_68");
        }
        if (rule69Attempts(template)) {
            problems.add("TEMPLA_69");
        }
        if (rule70Priority(template)) {
            problems.add("TEMPLA_70");
        }
        if (rule71Term(template)) {
            problems.add("TEMPLA_71");
        }
        if (rule72RatePercent(template)) {
            problems.add("TEMPLA_72");
        }
        if (rule73FeeAmount(template)) {
            problems.add("TEMPLA_73");
        }
        if (rule74LimitAmount(template)) {
            problems.add("TEMPLA_74");
        }
        if (rule75Score(template)) {
            problems.add("TEMPLA_75");
        }
        if (rule76Amount(template)) {
            problems.add("TEMPLA_76");
        }
        if (rule77Attempts(template)) {
            problems.add("TEMPLA_77");
        }
        if (rule78Priority(template)) {
            problems.add("TEMPLA_78");
        }
        if (rule79Term(template)) {
            problems.add("TEMPLA_79");
        }
        if (rule80RatePercent(template)) {
            problems.add("TEMPLA_80");
        }
        if (rule81FeeAmount(template)) {
            problems.add("TEMPLA_81");
        }
        if (rule82LimitAmount(template)) {
            problems.add("TEMPLA_82");
        }
        if (rule83Score(template)) {
            problems.add("TEMPLA_83");
        }
        if (rule84Amount(template)) {
            problems.add("TEMPLA_84");
        }
        if (rule85Attempts(template)) {
            problems.add("TEMPLA_85");
        }
        if (rule86Priority(template)) {
            problems.add("TEMPLA_86");
        }
        if (rule87Term(template)) {
            problems.add("TEMPLA_87");
        }
        if (rule88RatePercent(template)) {
            problems.add("TEMPLA_88");
        }
        if (rule89FeeAmount(template)) {
            problems.add("TEMPLA_89");
        }
        if (rule90LimitAmount(template)) {
            problems.add("TEMPLA_90");
        }
        if (rule91Score(template)) {
            problems.add("TEMPLA_91");
        }
        if (rule92Amount(template)) {
            problems.add("TEMPLA_92");
        }
        if (rule93Attempts(template)) {
            problems.add("TEMPLA_93");
        }
        if (rule94Priority(template)) {
            problems.add("TEMPLA_94");
        }
        if (rule95Term(template)) {
            problems.add("TEMPLA_95");
        }
        if (rule96RatePercent(template)) {
            problems.add("TEMPLA_96");
        }
        if (rule97FeeAmount(template)) {
            problems.add("TEMPLA_97");
        }
        return problems;
    }

    /** TEMPLA_01: feeAmount >= 25000. */
    boolean rule1FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TEMPLA_02: limitAmount > 1000. */
    boolean rule2LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TEMPLA_03: score >= 3. */
    boolean rule3Score(Template template) {
        return template.getScore() >= 3;
    }

    /** TEMPLA_04: amount >= 250. */
    boolean rule4Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TEMPLA_05: attempts >= 35. */
    boolean rule5Attempts(Template template) {
        return template.getAttempts() >= 35;
    }

    /** TEMPLA_06: priority >= 8. */
    boolean rule6Priority(Template template) {
        return template.getPriority() >= 8;
    }

    /** TEMPLA_07: term > 12. */
    boolean rule7Term(Template template) {
        return template.getTerm() > 12;
    }

    /** TEMPLA_08: ratePercent > 18.66. */
    boolean rule8RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("18.66")) > 0;
    }

    /** TEMPLA_09: feeAmount > 250. */
    boolean rule9FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TEMPLA_10: limitAmount > 25000. */
    boolean rule10LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TEMPLA_11: score > 13. */
    boolean rule11Score(Template template) {
        return template.getScore() > 13;
    }

    /** TEMPLA_12: amount >= 10000. */
    boolean rule12Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TEMPLA_13: attempts >= 26. */
    boolean rule13Attempts(Template template) {
        return template.getAttempts() >= 26;
    }

    /** TEMPLA_14: priority < 22. */
    boolean rule14Priority(Template template) {
        return template.getPriority() < 22;
    }

    /** TEMPLA_15: term < 32. */
    boolean rule15Term(Template template) {
        return template.getTerm() < 32;
    }

    /** TEMPLA_16: ratePercent < 20.77. */
    boolean rule16RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("20.77")) < 0;
    }

    /** TEMPLA_17: feeAmount >= 250. */
    boolean rule17FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TEMPLA_18: limitAmount < 10000. */
    boolean rule18LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TEMPLA_19: score < 27. */
    boolean rule19Score(Template template) {
        return template.getScore() < 27;
    }

    /** TEMPLA_20: amount >= 1000. */
    boolean rule20Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TEMPLA_21: attempts > 28. */
    boolean rule21Attempts(Template template) {
        return template.getAttempts() > 28;
    }

    /** TEMPLA_22: priority < 24. */
    boolean rule22Priority(Template template) {
        return template.getPriority() < 24;
    }

    /** TEMPLA_23: term < 24. */
    boolean rule23Term(Template template) {
        return template.getTerm() < 24;
    }

    /** TEMPLA_24: ratePercent > 26.41. */
    boolean rule24RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("26.41")) > 0;
    }

    /** TEMPLA_25: feeAmount < 250. */
    boolean rule25FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TEMPLA_26: limitAmount > 250. */
    boolean rule26LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TEMPLA_27: score > 11. */
    boolean rule27Score(Template template) {
        return template.getScore() > 11;
    }

    /** TEMPLA_28: amount > 5000. */
    boolean rule28Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TEMPLA_29: attempts >= 9. */
    boolean rule29Attempts(Template template) {
        return template.getAttempts() >= 9;
    }

    /** TEMPLA_30: priority > 37. */
    boolean rule30Priority(Template template) {
        return template.getPriority() > 37;
    }

    /** TEMPLA_31: term < 36. */
    boolean rule31Term(Template template) {
        return template.getTerm() < 36;
    }

    /** TEMPLA_32: ratePercent >= 2.08. */
    boolean rule32RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("2.08")) >= 0;
    }

    /** TEMPLA_33: feeAmount < 5000. */
    boolean rule33FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TEMPLA_34: limitAmount < 2500. */
    boolean rule34LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TEMPLA_35: score >= 17. */
    boolean rule35Score(Template template) {
        return template.getScore() >= 17;
    }

    /** TEMPLA_36: amount > 10000. */
    boolean rule36Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TEMPLA_37: attempts > 11. */
    boolean rule37Attempts(Template template) {
        return template.getAttempts() > 11;
    }

    /** TEMPLA_38: priority > 18. */
    boolean rule38Priority(Template template) {
        return template.getPriority() > 18;
    }

    /** TEMPLA_39: term < 30. */
    boolean rule39Term(Template template) {
        return template.getTerm() < 30;
    }

    /** TEMPLA_40: ratePercent < 27.65. */
    boolean rule40RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("27.65")) < 0;
    }

    /** TEMPLA_41: feeAmount < 25000. */
    boolean rule41FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TEMPLA_42: limitAmount < 250. */
    boolean rule42LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TEMPLA_43: score >= 8. */
    boolean rule43Score(Template template) {
        return template.getScore() >= 8;
    }

    /** TEMPLA_44: amount > 10000. */
    boolean rule44Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TEMPLA_45: attempts >= 5. */
    boolean rule45Attempts(Template template) {
        return template.getAttempts() >= 5;
    }

    /** TEMPLA_46: priority < 18. */
    boolean rule46Priority(Template template) {
        return template.getPriority() < 18;
    }

    /** TEMPLA_47: term < 30. */
    boolean rule47Term(Template template) {
        return template.getTerm() < 30;
    }

    /** TEMPLA_48: ratePercent >= 4.28. */
    boolean rule48RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("4.28")) >= 0;
    }

    /** TEMPLA_49: feeAmount >= 10000. */
    boolean rule49FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TEMPLA_50: limitAmount >= 1000. */
    boolean rule50LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TEMPLA_51: score >= 26. */
    boolean rule51Score(Template template) {
        return template.getScore() >= 26;
    }

    /** TEMPLA_52: amount >= 5000. */
    boolean rule52Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TEMPLA_53: attempts > 32. */
    boolean rule53Attempts(Template template) {
        return template.getAttempts() > 32;
    }

    /** TEMPLA_54: priority < 15. */
    boolean rule54Priority(Template template) {
        return template.getPriority() < 15;
    }

    /** TEMPLA_55: term >= 29. */
    boolean rule55Term(Template template) {
        return template.getTerm() >= 29;
    }

    /** TEMPLA_56: ratePercent > 1.23. */
    boolean rule56RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("1.23")) > 0;
    }

    /** TEMPLA_57: feeAmount >= 2500. */
    boolean rule57FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TEMPLA_58: limitAmount < 2500. */
    boolean rule58LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TEMPLA_59: score >= 38. */
    boolean rule59Score(Template template) {
        return template.getScore() >= 38;
    }

    /** TEMPLA_60: amount >= 2500. */
    boolean rule60Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TEMPLA_61: attempts < 14. */
    boolean rule61Attempts(Template template) {
        return template.getAttempts() < 14;
    }

    /** TEMPLA_62: priority > 25. */
    boolean rule62Priority(Template template) {
        return template.getPriority() > 25;
    }

    /** TEMPLA_63: term < 15. */
    boolean rule63Term(Template template) {
        return template.getTerm() < 15;
    }

    /** TEMPLA_64: ratePercent > 2.79. */
    boolean rule64RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("2.79")) > 0;
    }

    /** TEMPLA_65: feeAmount < 250. */
    boolean rule65FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TEMPLA_66: limitAmount >= 10000. */
    boolean rule66LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TEMPLA_67: score < 4. */
    boolean rule67Score(Template template) {
        return template.getScore() < 4;
    }

    /** TEMPLA_68: amount > 5000. */
    boolean rule68Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TEMPLA_69: attempts >= 29. */
    boolean rule69Attempts(Template template) {
        return template.getAttempts() >= 29;
    }

    /** TEMPLA_70: priority < 9. */
    boolean rule70Priority(Template template) {
        return template.getPriority() < 9;
    }

    /** TEMPLA_71: term >= 2. */
    boolean rule71Term(Template template) {
        return template.getTerm() >= 2;
    }

    /** TEMPLA_72: ratePercent >= 29.86. */
    boolean rule72RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("29.86")) >= 0;
    }

    /** TEMPLA_73: feeAmount > 500. */
    boolean rule73FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TEMPLA_74: limitAmount >= 2500. */
    boolean rule74LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TEMPLA_75: score < 23. */
    boolean rule75Score(Template template) {
        return template.getScore() < 23;
    }

    /** TEMPLA_76: amount < 250. */
    boolean rule76Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TEMPLA_77: attempts < 8. */
    boolean rule77Attempts(Template template) {
        return template.getAttempts() < 8;
    }

    /** TEMPLA_78: priority >= 38. */
    boolean rule78Priority(Template template) {
        return template.getPriority() >= 38;
    }

    /** TEMPLA_79: term >= 19. */
    boolean rule79Term(Template template) {
        return template.getTerm() >= 19;
    }

    /** TEMPLA_80: ratePercent >= 16.81. */
    boolean rule80RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("16.81")) >= 0;
    }

    /** TEMPLA_81: feeAmount >= 250. */
    boolean rule81FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TEMPLA_82: limitAmount >= 25000. */
    boolean rule82LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TEMPLA_83: score >= 2. */
    boolean rule83Score(Template template) {
        return template.getScore() >= 2;
    }

    /** TEMPLA_84: amount >= 1000. */
    boolean rule84Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TEMPLA_85: attempts > 4. */
    boolean rule85Attempts(Template template) {
        return template.getAttempts() > 4;
    }

    /** TEMPLA_86: priority < 21. */
    boolean rule86Priority(Template template) {
        return template.getPriority() < 21;
    }

    /** TEMPLA_87: term >= 29. */
    boolean rule87Term(Template template) {
        return template.getTerm() >= 29;
    }

    /** TEMPLA_88: ratePercent >= 14.27. */
    boolean rule88RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("14.27")) >= 0;
    }

    /** TEMPLA_89: feeAmount >= 25000. */
    boolean rule89FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TEMPLA_90: limitAmount > 2500. */
    boolean rule90LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TEMPLA_91: score < 21. */
    boolean rule91Score(Template template) {
        return template.getScore() < 21;
    }

    /** TEMPLA_92: amount < 1000. */
    boolean rule92Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TEMPLA_93: attempts >= 11. */
    boolean rule93Attempts(Template template) {
        return template.getAttempts() >= 11;
    }

    /** TEMPLA_94: priority >= 5. */
    boolean rule94Priority(Template template) {
        return template.getPriority() >= 5;
    }

    /** TEMPLA_95: term >= 8. */
    boolean rule95Term(Template template) {
        return template.getTerm() >= 8;
    }

    /** TEMPLA_96: ratePercent >= 26.56. */
    boolean rule96RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("26.56")) >= 0;
    }

    /** TEMPLA_97: feeAmount >= 250. */
    boolean rule97FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }
}

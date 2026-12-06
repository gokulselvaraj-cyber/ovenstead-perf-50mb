package com.ovenstead.documents.api.service;

import com.ovenstead.documents.api.domain.Template;
import com.ovenstead.documents.api.repository.TemplateRepository;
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
        if (rule2Term(template)) {
            problems.add("TEMPLA_02");
        }
        if (rule3RatePercent(template)) {
            problems.add("TEMPLA_03");
        }
        if (rule4FeeAmount(template)) {
            problems.add("TEMPLA_04");
        }
        if (rule5Amount(template)) {
            problems.add("TEMPLA_05");
        }
        if (rule6Attempts(template)) {
            problems.add("TEMPLA_06");
        }
        if (rule7Score(template)) {
            problems.add("TEMPLA_07");
        }
        if (rule8Priority(template)) {
            problems.add("TEMPLA_08");
        }
        if (rule9LimitAmount(template)) {
            problems.add("TEMPLA_09");
        }
        if (rule10Term(template)) {
            problems.add("TEMPLA_10");
        }
        if (rule11RatePercent(template)) {
            problems.add("TEMPLA_11");
        }
        if (rule12FeeAmount(template)) {
            problems.add("TEMPLA_12");
        }
        if (rule13Amount(template)) {
            problems.add("TEMPLA_13");
        }
        if (rule14Attempts(template)) {
            problems.add("TEMPLA_14");
        }
        if (rule15Score(template)) {
            problems.add("TEMPLA_15");
        }
        if (rule16Priority(template)) {
            problems.add("TEMPLA_16");
        }
        if (rule17LimitAmount(template)) {
            problems.add("TEMPLA_17");
        }
        if (rule18Term(template)) {
            problems.add("TEMPLA_18");
        }
        if (rule19RatePercent(template)) {
            problems.add("TEMPLA_19");
        }
        if (rule20FeeAmount(template)) {
            problems.add("TEMPLA_20");
        }
        if (rule21Amount(template)) {
            problems.add("TEMPLA_21");
        }
        if (rule22Attempts(template)) {
            problems.add("TEMPLA_22");
        }
        if (rule23Score(template)) {
            problems.add("TEMPLA_23");
        }
        if (rule24Priority(template)) {
            problems.add("TEMPLA_24");
        }
        if (rule25LimitAmount(template)) {
            problems.add("TEMPLA_25");
        }
        if (rule26Term(template)) {
            problems.add("TEMPLA_26");
        }
        if (rule27RatePercent(template)) {
            problems.add("TEMPLA_27");
        }
        if (rule28FeeAmount(template)) {
            problems.add("TEMPLA_28");
        }
        if (rule29Amount(template)) {
            problems.add("TEMPLA_29");
        }
        if (rule30Attempts(template)) {
            problems.add("TEMPLA_30");
        }
        if (rule31Score(template)) {
            problems.add("TEMPLA_31");
        }
        if (rule32Priority(template)) {
            problems.add("TEMPLA_32");
        }
        if (rule33LimitAmount(template)) {
            problems.add("TEMPLA_33");
        }
        if (rule34Term(template)) {
            problems.add("TEMPLA_34");
        }
        if (rule35RatePercent(template)) {
            problems.add("TEMPLA_35");
        }
        if (rule36FeeAmount(template)) {
            problems.add("TEMPLA_36");
        }
        if (rule37Amount(template)) {
            problems.add("TEMPLA_37");
        }
        if (rule38Attempts(template)) {
            problems.add("TEMPLA_38");
        }
        if (rule39Score(template)) {
            problems.add("TEMPLA_39");
        }
        if (rule40Priority(template)) {
            problems.add("TEMPLA_40");
        }
        if (rule41LimitAmount(template)) {
            problems.add("TEMPLA_41");
        }
        if (rule42Term(template)) {
            problems.add("TEMPLA_42");
        }
        if (rule43RatePercent(template)) {
            problems.add("TEMPLA_43");
        }
        if (rule44FeeAmount(template)) {
            problems.add("TEMPLA_44");
        }
        if (rule45Amount(template)) {
            problems.add("TEMPLA_45");
        }
        if (rule46Attempts(template)) {
            problems.add("TEMPLA_46");
        }
        if (rule47Score(template)) {
            problems.add("TEMPLA_47");
        }
        if (rule48Priority(template)) {
            problems.add("TEMPLA_48");
        }
        if (rule49LimitAmount(template)) {
            problems.add("TEMPLA_49");
        }
        if (rule50Term(template)) {
            problems.add("TEMPLA_50");
        }
        if (rule51RatePercent(template)) {
            problems.add("TEMPLA_51");
        }
        if (rule52FeeAmount(template)) {
            problems.add("TEMPLA_52");
        }
        if (rule53Amount(template)) {
            problems.add("TEMPLA_53");
        }
        if (rule54Attempts(template)) {
            problems.add("TEMPLA_54");
        }
        if (rule55Score(template)) {
            problems.add("TEMPLA_55");
        }
        if (rule56Priority(template)) {
            problems.add("TEMPLA_56");
        }
        if (rule57LimitAmount(template)) {
            problems.add("TEMPLA_57");
        }
        if (rule58Term(template)) {
            problems.add("TEMPLA_58");
        }
        if (rule59RatePercent(template)) {
            problems.add("TEMPLA_59");
        }
        if (rule60FeeAmount(template)) {
            problems.add("TEMPLA_60");
        }
        if (rule61Amount(template)) {
            problems.add("TEMPLA_61");
        }
        if (rule62Attempts(template)) {
            problems.add("TEMPLA_62");
        }
        if (rule63Score(template)) {
            problems.add("TEMPLA_63");
        }
        if (rule64Priority(template)) {
            problems.add("TEMPLA_64");
        }
        if (rule65LimitAmount(template)) {
            problems.add("TEMPLA_65");
        }
        if (rule66Term(template)) {
            problems.add("TEMPLA_66");
        }
        if (rule67RatePercent(template)) {
            problems.add("TEMPLA_67");
        }
        if (rule68FeeAmount(template)) {
            problems.add("TEMPLA_68");
        }
        if (rule69Amount(template)) {
            problems.add("TEMPLA_69");
        }
        if (rule70Attempts(template)) {
            problems.add("TEMPLA_70");
        }
        if (rule71Score(template)) {
            problems.add("TEMPLA_71");
        }
        if (rule72Priority(template)) {
            problems.add("TEMPLA_72");
        }
        if (rule73LimitAmount(template)) {
            problems.add("TEMPLA_73");
        }
        if (rule74Term(template)) {
            problems.add("TEMPLA_74");
        }
        if (rule75RatePercent(template)) {
            problems.add("TEMPLA_75");
        }
        if (rule76FeeAmount(template)) {
            problems.add("TEMPLA_76");
        }
        if (rule77Amount(template)) {
            problems.add("TEMPLA_77");
        }
        if (rule78Attempts(template)) {
            problems.add("TEMPLA_78");
        }
        if (rule79Score(template)) {
            problems.add("TEMPLA_79");
        }
        if (rule80Priority(template)) {
            problems.add("TEMPLA_80");
        }
        if (rule81LimitAmount(template)) {
            problems.add("TEMPLA_81");
        }
        if (rule82Term(template)) {
            problems.add("TEMPLA_82");
        }
        if (rule83RatePercent(template)) {
            problems.add("TEMPLA_83");
        }
        if (rule84FeeAmount(template)) {
            problems.add("TEMPLA_84");
        }
        if (rule85Amount(template)) {
            problems.add("TEMPLA_85");
        }
        if (rule86Attempts(template)) {
            problems.add("TEMPLA_86");
        }
        if (rule87Score(template)) {
            problems.add("TEMPLA_87");
        }
        if (rule88Priority(template)) {
            problems.add("TEMPLA_88");
        }
        if (rule89LimitAmount(template)) {
            problems.add("TEMPLA_89");
        }
        if (rule90Term(template)) {
            problems.add("TEMPLA_90");
        }
        if (rule91RatePercent(template)) {
            problems.add("TEMPLA_91");
        }
        if (rule92FeeAmount(template)) {
            problems.add("TEMPLA_92");
        }
        if (rule93Amount(template)) {
            problems.add("TEMPLA_93");
        }
        if (rule94Attempts(template)) {
            problems.add("TEMPLA_94");
        }
        if (rule95Score(template)) {
            problems.add("TEMPLA_95");
        }
        if (rule96Priority(template)) {
            problems.add("TEMPLA_96");
        }
        if (rule97LimitAmount(template)) {
            problems.add("TEMPLA_97");
        }
        return problems;
    }

    /** TEMPLA_01: limitAmount >= 500. */
    boolean rule1LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TEMPLA_02: term > 36. */
    boolean rule2Term(Template template) {
        return template.getTerm() > 36;
    }

    /** TEMPLA_03: ratePercent < 12.96. */
    boolean rule3RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("12.96")) < 0;
    }

    /** TEMPLA_04: feeAmount >= 250. */
    boolean rule4FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TEMPLA_05: amount > 10000. */
    boolean rule5Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TEMPLA_06: attempts > 33. */
    boolean rule6Attempts(Template template) {
        return template.getAttempts() > 33;
    }

    /** TEMPLA_07: score < 18. */
    boolean rule7Score(Template template) {
        return template.getScore() < 18;
    }

    /** TEMPLA_08: priority >= 5. */
    boolean rule8Priority(Template template) {
        return template.getPriority() >= 5;
    }

    /** TEMPLA_09: limitAmount > 5000. */
    boolean rule9LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TEMPLA_10: term < 17. */
    boolean rule10Term(Template template) {
        return template.getTerm() < 17;
    }

    /** TEMPLA_11: ratePercent >= 19.44. */
    boolean rule11RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("19.44")) >= 0;
    }

    /** TEMPLA_12: feeAmount >= 1000. */
    boolean rule12FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TEMPLA_13: amount >= 250. */
    boolean rule13Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TEMPLA_14: attempts < 22. */
    boolean rule14Attempts(Template template) {
        return template.getAttempts() < 22;
    }

    /** TEMPLA_15: score > 29. */
    boolean rule15Score(Template template) {
        return template.getScore() > 29;
    }

    /** TEMPLA_16: priority >= 28. */
    boolean rule16Priority(Template template) {
        return template.getPriority() >= 28;
    }

    /** TEMPLA_17: limitAmount < 1000. */
    boolean rule17LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TEMPLA_18: term < 22. */
    boolean rule18Term(Template template) {
        return template.getTerm() < 22;
    }

    /** TEMPLA_19: ratePercent > 9.61. */
    boolean rule19RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("9.61")) > 0;
    }

    /** TEMPLA_20: feeAmount > 1000. */
    boolean rule20FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TEMPLA_21: amount < 1000. */
    boolean rule21Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TEMPLA_22: attempts < 17. */
    boolean rule22Attempts(Template template) {
        return template.getAttempts() < 17;
    }

    /** TEMPLA_23: score >= 15. */
    boolean rule23Score(Template template) {
        return template.getScore() >= 15;
    }

    /** TEMPLA_24: priority > 38. */
    boolean rule24Priority(Template template) {
        return template.getPriority() > 38;
    }

    /** TEMPLA_25: limitAmount < 2500. */
    boolean rule25LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TEMPLA_26: term < 27. */
    boolean rule26Term(Template template) {
        return template.getTerm() < 27;
    }

    /** TEMPLA_27: ratePercent > 9.62. */
    boolean rule27RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("9.62")) > 0;
    }

    /** TEMPLA_28: feeAmount < 2500. */
    boolean rule28FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TEMPLA_29: amount > 2500. */
    boolean rule29Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TEMPLA_30: attempts > 38. */
    boolean rule30Attempts(Template template) {
        return template.getAttempts() > 38;
    }

    /** TEMPLA_31: score >= 35. */
    boolean rule31Score(Template template) {
        return template.getScore() >= 35;
    }

    /** TEMPLA_32: priority < 27. */
    boolean rule32Priority(Template template) {
        return template.getPriority() < 27;
    }

    /** TEMPLA_33: limitAmount < 2500. */
    boolean rule33LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TEMPLA_34: term > 36. */
    boolean rule34Term(Template template) {
        return template.getTerm() > 36;
    }

    /** TEMPLA_35: ratePercent < 6.63. */
    boolean rule35RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("6.63")) < 0;
    }

    /** TEMPLA_36: feeAmount >= 25000. */
    boolean rule36FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TEMPLA_37: amount < 1000. */
    boolean rule37Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TEMPLA_38: attempts > 24. */
    boolean rule38Attempts(Template template) {
        return template.getAttempts() > 24;
    }

    /** TEMPLA_39: score > 37. */
    boolean rule39Score(Template template) {
        return template.getScore() > 37;
    }

    /** TEMPLA_40: priority >= 35. */
    boolean rule40Priority(Template template) {
        return template.getPriority() >= 35;
    }

    /** TEMPLA_41: limitAmount > 1000. */
    boolean rule41LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TEMPLA_42: term > 26. */
    boolean rule42Term(Template template) {
        return template.getTerm() > 26;
    }

    /** TEMPLA_43: ratePercent < 5.85. */
    boolean rule43RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("5.85")) < 0;
    }

    /** TEMPLA_44: feeAmount >= 25000. */
    boolean rule44FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TEMPLA_45: amount >= 250. */
    boolean rule45Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TEMPLA_46: attempts < 19. */
    boolean rule46Attempts(Template template) {
        return template.getAttempts() < 19;
    }

    /** TEMPLA_47: score > 16. */
    boolean rule47Score(Template template) {
        return template.getScore() > 16;
    }

    /** TEMPLA_48: priority < 27. */
    boolean rule48Priority(Template template) {
        return template.getPriority() < 27;
    }

    /** TEMPLA_49: limitAmount >= 5000. */
    boolean rule49LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TEMPLA_50: term >= 9. */
    boolean rule50Term(Template template) {
        return template.getTerm() >= 9;
    }

    /** TEMPLA_51: ratePercent >= 20.79. */
    boolean rule51RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("20.79")) >= 0;
    }

    /** TEMPLA_52: feeAmount > 25000. */
    boolean rule52FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TEMPLA_53: amount < 5000. */
    boolean rule53Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TEMPLA_54: attempts >= 40. */
    boolean rule54Attempts(Template template) {
        return template.getAttempts() >= 40;
    }

    /** TEMPLA_55: score < 39. */
    boolean rule55Score(Template template) {
        return template.getScore() < 39;
    }

    /** TEMPLA_56: priority >= 28. */
    boolean rule56Priority(Template template) {
        return template.getPriority() >= 28;
    }

    /** TEMPLA_57: limitAmount < 10000. */
    boolean rule57LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TEMPLA_58: term > 34. */
    boolean rule58Term(Template template) {
        return template.getTerm() > 34;
    }

    /** TEMPLA_59: ratePercent < 0.81. */
    boolean rule59RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("0.81")) < 0;
    }

    /** TEMPLA_60: feeAmount >= 500. */
    boolean rule60FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TEMPLA_61: amount >= 2500. */
    boolean rule61Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TEMPLA_62: attempts >= 40. */
    boolean rule62Attempts(Template template) {
        return template.getAttempts() >= 40;
    }

    /** TEMPLA_63: score > 33. */
    boolean rule63Score(Template template) {
        return template.getScore() > 33;
    }

    /** TEMPLA_64: priority >= 25. */
    boolean rule64Priority(Template template) {
        return template.getPriority() >= 25;
    }

    /** TEMPLA_65: limitAmount < 1000. */
    boolean rule65LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TEMPLA_66: term < 39. */
    boolean rule66Term(Template template) {
        return template.getTerm() < 39;
    }

    /** TEMPLA_67: ratePercent >= 8.68. */
    boolean rule67RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("8.68")) >= 0;
    }

    /** TEMPLA_68: feeAmount < 500. */
    boolean rule68FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TEMPLA_69: amount >= 10000. */
    boolean rule69Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TEMPLA_70: attempts < 5. */
    boolean rule70Attempts(Template template) {
        return template.getAttempts() < 5;
    }

    /** TEMPLA_71: score < 10. */
    boolean rule71Score(Template template) {
        return template.getScore() < 10;
    }

    /** TEMPLA_72: priority >= 21. */
    boolean rule72Priority(Template template) {
        return template.getPriority() >= 21;
    }

    /** TEMPLA_73: limitAmount < 10000. */
    boolean rule73LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TEMPLA_74: term >= 17. */
    boolean rule74Term(Template template) {
        return template.getTerm() >= 17;
    }

    /** TEMPLA_75: ratePercent < 15.81. */
    boolean rule75RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("15.81")) < 0;
    }

    /** TEMPLA_76: feeAmount >= 1000. */
    boolean rule76FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TEMPLA_77: amount < 10000. */
    boolean rule77Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TEMPLA_78: attempts >= 24. */
    boolean rule78Attempts(Template template) {
        return template.getAttempts() >= 24;
    }

    /** TEMPLA_79: score < 3. */
    boolean rule79Score(Template template) {
        return template.getScore() < 3;
    }

    /** TEMPLA_80: priority > 29. */
    boolean rule80Priority(Template template) {
        return template.getPriority() > 29;
    }

    /** TEMPLA_81: limitAmount < 25000. */
    boolean rule81LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TEMPLA_82: term < 13. */
    boolean rule82Term(Template template) {
        return template.getTerm() < 13;
    }

    /** TEMPLA_83: ratePercent > 17.31. */
    boolean rule83RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("17.31")) > 0;
    }

    /** TEMPLA_84: feeAmount >= 25000. */
    boolean rule84FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TEMPLA_85: amount < 2500. */
    boolean rule85Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TEMPLA_86: attempts > 26. */
    boolean rule86Attempts(Template template) {
        return template.getAttempts() > 26;
    }

    /** TEMPLA_87: score < 12. */
    boolean rule87Score(Template template) {
        return template.getScore() < 12;
    }

    /** TEMPLA_88: priority >= 19. */
    boolean rule88Priority(Template template) {
        return template.getPriority() >= 19;
    }

    /** TEMPLA_89: limitAmount < 5000. */
    boolean rule89LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TEMPLA_90: term < 30. */
    boolean rule90Term(Template template) {
        return template.getTerm() < 30;
    }

    /** TEMPLA_91: ratePercent < 9.0. */
    boolean rule91RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("9.0")) < 0;
    }

    /** TEMPLA_92: feeAmount >= 500. */
    boolean rule92FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TEMPLA_93: amount >= 500. */
    boolean rule93Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TEMPLA_94: attempts < 37. */
    boolean rule94Attempts(Template template) {
        return template.getAttempts() < 37;
    }

    /** TEMPLA_95: score >= 10. */
    boolean rule95Score(Template template) {
        return template.getScore() >= 10;
    }

    /** TEMPLA_96: priority < 14. */
    boolean rule96Priority(Template template) {
        return template.getPriority() < 14;
    }

    /** TEMPLA_97: limitAmount >= 5000. */
    boolean rule97LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }
}

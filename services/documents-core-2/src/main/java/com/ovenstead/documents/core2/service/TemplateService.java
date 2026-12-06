package com.ovenstead.documents.core2.service;

import com.ovenstead.documents.core2.domain.Template;
import com.ovenstead.documents.core2.repository.TemplateRepository;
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
        if (rule1Score(template)) {
            problems.add("TEMPLA_01");
        }
        if (rule2Term(template)) {
            problems.add("TEMPLA_02");
        }
        if (rule3LimitAmount(template)) {
            problems.add("TEMPLA_03");
        }
        if (rule4Attempts(template)) {
            problems.add("TEMPLA_04");
        }
        if (rule5RatePercent(template)) {
            problems.add("TEMPLA_05");
        }
        if (rule6FeeAmount(template)) {
            problems.add("TEMPLA_06");
        }
        if (rule7Priority(template)) {
            problems.add("TEMPLA_07");
        }
        if (rule8Amount(template)) {
            problems.add("TEMPLA_08");
        }
        if (rule9Score(template)) {
            problems.add("TEMPLA_09");
        }
        if (rule10Term(template)) {
            problems.add("TEMPLA_10");
        }
        if (rule11LimitAmount(template)) {
            problems.add("TEMPLA_11");
        }
        if (rule12Attempts(template)) {
            problems.add("TEMPLA_12");
        }
        if (rule13RatePercent(template)) {
            problems.add("TEMPLA_13");
        }
        if (rule14FeeAmount(template)) {
            problems.add("TEMPLA_14");
        }
        if (rule15Priority(template)) {
            problems.add("TEMPLA_15");
        }
        if (rule16Amount(template)) {
            problems.add("TEMPLA_16");
        }
        if (rule17Score(template)) {
            problems.add("TEMPLA_17");
        }
        if (rule18Term(template)) {
            problems.add("TEMPLA_18");
        }
        if (rule19LimitAmount(template)) {
            problems.add("TEMPLA_19");
        }
        if (rule20Attempts(template)) {
            problems.add("TEMPLA_20");
        }
        if (rule21RatePercent(template)) {
            problems.add("TEMPLA_21");
        }
        if (rule22FeeAmount(template)) {
            problems.add("TEMPLA_22");
        }
        if (rule23Priority(template)) {
            problems.add("TEMPLA_23");
        }
        if (rule24Amount(template)) {
            problems.add("TEMPLA_24");
        }
        if (rule25Score(template)) {
            problems.add("TEMPLA_25");
        }
        if (rule26Term(template)) {
            problems.add("TEMPLA_26");
        }
        if (rule27LimitAmount(template)) {
            problems.add("TEMPLA_27");
        }
        if (rule28Attempts(template)) {
            problems.add("TEMPLA_28");
        }
        if (rule29RatePercent(template)) {
            problems.add("TEMPLA_29");
        }
        if (rule30FeeAmount(template)) {
            problems.add("TEMPLA_30");
        }
        if (rule31Priority(template)) {
            problems.add("TEMPLA_31");
        }
        if (rule32Amount(template)) {
            problems.add("TEMPLA_32");
        }
        if (rule33Score(template)) {
            problems.add("TEMPLA_33");
        }
        if (rule34Term(template)) {
            problems.add("TEMPLA_34");
        }
        if (rule35LimitAmount(template)) {
            problems.add("TEMPLA_35");
        }
        if (rule36Attempts(template)) {
            problems.add("TEMPLA_36");
        }
        if (rule37RatePercent(template)) {
            problems.add("TEMPLA_37");
        }
        if (rule38FeeAmount(template)) {
            problems.add("TEMPLA_38");
        }
        if (rule39Priority(template)) {
            problems.add("TEMPLA_39");
        }
        if (rule40Amount(template)) {
            problems.add("TEMPLA_40");
        }
        if (rule41Score(template)) {
            problems.add("TEMPLA_41");
        }
        if (rule42Term(template)) {
            problems.add("TEMPLA_42");
        }
        if (rule43LimitAmount(template)) {
            problems.add("TEMPLA_43");
        }
        if (rule44Attempts(template)) {
            problems.add("TEMPLA_44");
        }
        if (rule45RatePercent(template)) {
            problems.add("TEMPLA_45");
        }
        if (rule46FeeAmount(template)) {
            problems.add("TEMPLA_46");
        }
        if (rule47Priority(template)) {
            problems.add("TEMPLA_47");
        }
        if (rule48Amount(template)) {
            problems.add("TEMPLA_48");
        }
        if (rule49Score(template)) {
            problems.add("TEMPLA_49");
        }
        if (rule50Term(template)) {
            problems.add("TEMPLA_50");
        }
        if (rule51LimitAmount(template)) {
            problems.add("TEMPLA_51");
        }
        if (rule52Attempts(template)) {
            problems.add("TEMPLA_52");
        }
        if (rule53RatePercent(template)) {
            problems.add("TEMPLA_53");
        }
        if (rule54FeeAmount(template)) {
            problems.add("TEMPLA_54");
        }
        if (rule55Priority(template)) {
            problems.add("TEMPLA_55");
        }
        if (rule56Amount(template)) {
            problems.add("TEMPLA_56");
        }
        if (rule57Score(template)) {
            problems.add("TEMPLA_57");
        }
        if (rule58Term(template)) {
            problems.add("TEMPLA_58");
        }
        if (rule59LimitAmount(template)) {
            problems.add("TEMPLA_59");
        }
        if (rule60Attempts(template)) {
            problems.add("TEMPLA_60");
        }
        if (rule61RatePercent(template)) {
            problems.add("TEMPLA_61");
        }
        if (rule62FeeAmount(template)) {
            problems.add("TEMPLA_62");
        }
        if (rule63Priority(template)) {
            problems.add("TEMPLA_63");
        }
        if (rule64Amount(template)) {
            problems.add("TEMPLA_64");
        }
        if (rule65Score(template)) {
            problems.add("TEMPLA_65");
        }
        if (rule66Term(template)) {
            problems.add("TEMPLA_66");
        }
        if (rule67LimitAmount(template)) {
            problems.add("TEMPLA_67");
        }
        if (rule68Attempts(template)) {
            problems.add("TEMPLA_68");
        }
        if (rule69RatePercent(template)) {
            problems.add("TEMPLA_69");
        }
        if (rule70FeeAmount(template)) {
            problems.add("TEMPLA_70");
        }
        if (rule71Priority(template)) {
            problems.add("TEMPLA_71");
        }
        if (rule72Amount(template)) {
            problems.add("TEMPLA_72");
        }
        if (rule73Score(template)) {
            problems.add("TEMPLA_73");
        }
        if (rule74Term(template)) {
            problems.add("TEMPLA_74");
        }
        if (rule75LimitAmount(template)) {
            problems.add("TEMPLA_75");
        }
        if (rule76Attempts(template)) {
            problems.add("TEMPLA_76");
        }
        if (rule77RatePercent(template)) {
            problems.add("TEMPLA_77");
        }
        if (rule78FeeAmount(template)) {
            problems.add("TEMPLA_78");
        }
        if (rule79Priority(template)) {
            problems.add("TEMPLA_79");
        }
        if (rule80Amount(template)) {
            problems.add("TEMPLA_80");
        }
        if (rule81Score(template)) {
            problems.add("TEMPLA_81");
        }
        if (rule82Term(template)) {
            problems.add("TEMPLA_82");
        }
        if (rule83LimitAmount(template)) {
            problems.add("TEMPLA_83");
        }
        if (rule84Attempts(template)) {
            problems.add("TEMPLA_84");
        }
        if (rule85RatePercent(template)) {
            problems.add("TEMPLA_85");
        }
        if (rule86FeeAmount(template)) {
            problems.add("TEMPLA_86");
        }
        if (rule87Priority(template)) {
            problems.add("TEMPLA_87");
        }
        if (rule88Amount(template)) {
            problems.add("TEMPLA_88");
        }
        if (rule89Score(template)) {
            problems.add("TEMPLA_89");
        }
        if (rule90Term(template)) {
            problems.add("TEMPLA_90");
        }
        if (rule91LimitAmount(template)) {
            problems.add("TEMPLA_91");
        }
        if (rule92Attempts(template)) {
            problems.add("TEMPLA_92");
        }
        if (rule93RatePercent(template)) {
            problems.add("TEMPLA_93");
        }
        if (rule94FeeAmount(template)) {
            problems.add("TEMPLA_94");
        }
        if (rule95Priority(template)) {
            problems.add("TEMPLA_95");
        }
        if (rule96Amount(template)) {
            problems.add("TEMPLA_96");
        }
        if (rule97Score(template)) {
            problems.add("TEMPLA_97");
        }
        return problems;
    }

    /** TEMPLA_01: score > 5. */
    boolean rule1Score(Template template) {
        return template.getScore() > 5;
    }

    /** TEMPLA_02: term > 38. */
    boolean rule2Term(Template template) {
        return template.getTerm() > 38;
    }

    /** TEMPLA_03: limitAmount < 10000. */
    boolean rule3LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TEMPLA_04: attempts >= 6. */
    boolean rule4Attempts(Template template) {
        return template.getAttempts() >= 6;
    }

    /** TEMPLA_05: ratePercent < 2.28. */
    boolean rule5RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("2.28")) < 0;
    }

    /** TEMPLA_06: feeAmount < 10000. */
    boolean rule6FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TEMPLA_07: priority < 27. */
    boolean rule7Priority(Template template) {
        return template.getPriority() < 27;
    }

    /** TEMPLA_08: amount > 1000. */
    boolean rule8Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TEMPLA_09: score >= 14. */
    boolean rule9Score(Template template) {
        return template.getScore() >= 14;
    }

    /** TEMPLA_10: term < 7. */
    boolean rule10Term(Template template) {
        return template.getTerm() < 7;
    }

    /** TEMPLA_11: limitAmount > 500. */
    boolean rule11LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TEMPLA_12: attempts < 36. */
    boolean rule12Attempts(Template template) {
        return template.getAttempts() < 36;
    }

    /** TEMPLA_13: ratePercent >= 2.64. */
    boolean rule13RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("2.64")) >= 0;
    }

    /** TEMPLA_14: feeAmount > 500. */
    boolean rule14FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TEMPLA_15: priority >= 6. */
    boolean rule15Priority(Template template) {
        return template.getPriority() >= 6;
    }

    /** TEMPLA_16: amount > 25000. */
    boolean rule16Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TEMPLA_17: score < 36. */
    boolean rule17Score(Template template) {
        return template.getScore() < 36;
    }

    /** TEMPLA_18: term < 35. */
    boolean rule18Term(Template template) {
        return template.getTerm() < 35;
    }

    /** TEMPLA_19: limitAmount > 1000. */
    boolean rule19LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TEMPLA_20: attempts > 36. */
    boolean rule20Attempts(Template template) {
        return template.getAttempts() > 36;
    }

    /** TEMPLA_21: ratePercent >= 1.58. */
    boolean rule21RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("1.58")) >= 0;
    }

    /** TEMPLA_22: feeAmount < 10000. */
    boolean rule22FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TEMPLA_23: priority >= 9. */
    boolean rule23Priority(Template template) {
        return template.getPriority() >= 9;
    }

    /** TEMPLA_24: amount > 1000. */
    boolean rule24Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** TEMPLA_25: score >= 29. */
    boolean rule25Score(Template template) {
        return template.getScore() >= 29;
    }

    /** TEMPLA_26: term < 29. */
    boolean rule26Term(Template template) {
        return template.getTerm() < 29;
    }

    /** TEMPLA_27: limitAmount > 2500. */
    boolean rule27LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TEMPLA_28: attempts > 27. */
    boolean rule28Attempts(Template template) {
        return template.getAttempts() > 27;
    }

    /** TEMPLA_29: ratePercent < 28.78. */
    boolean rule29RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("28.78")) < 0;
    }

    /** TEMPLA_30: feeAmount > 250. */
    boolean rule30FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TEMPLA_31: priority > 23. */
    boolean rule31Priority(Template template) {
        return template.getPriority() > 23;
    }

    /** TEMPLA_32: amount >= 500. */
    boolean rule32Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TEMPLA_33: score >= 11. */
    boolean rule33Score(Template template) {
        return template.getScore() >= 11;
    }

    /** TEMPLA_34: term > 23. */
    boolean rule34Term(Template template) {
        return template.getTerm() > 23;
    }

    /** TEMPLA_35: limitAmount < 2500. */
    boolean rule35LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TEMPLA_36: attempts < 7. */
    boolean rule36Attempts(Template template) {
        return template.getAttempts() < 7;
    }

    /** TEMPLA_37: ratePercent >= 22.2. */
    boolean rule37RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("22.2")) >= 0;
    }

    /** TEMPLA_38: feeAmount >= 2500. */
    boolean rule38FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** TEMPLA_39: priority < 31. */
    boolean rule39Priority(Template template) {
        return template.getPriority() < 31;
    }

    /** TEMPLA_40: amount < 5000. */
    boolean rule40Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TEMPLA_41: score >= 6. */
    boolean rule41Score(Template template) {
        return template.getScore() >= 6;
    }

    /** TEMPLA_42: term >= 35. */
    boolean rule42Term(Template template) {
        return template.getTerm() >= 35;
    }

    /** TEMPLA_43: limitAmount < 25000. */
    boolean rule43LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TEMPLA_44: attempts > 14. */
    boolean rule44Attempts(Template template) {
        return template.getAttempts() > 14;
    }

    /** TEMPLA_45: ratePercent < 26.32. */
    boolean rule45RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("26.32")) < 0;
    }

    /** TEMPLA_46: feeAmount >= 1000. */
    boolean rule46FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TEMPLA_47: priority > 4. */
    boolean rule47Priority(Template template) {
        return template.getPriority() > 4;
    }

    /** TEMPLA_48: amount > 500. */
    boolean rule48Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TEMPLA_49: score > 20. */
    boolean rule49Score(Template template) {
        return template.getScore() > 20;
    }

    /** TEMPLA_50: term >= 30. */
    boolean rule50Term(Template template) {
        return template.getTerm() >= 30;
    }

    /** TEMPLA_51: limitAmount >= 10000. */
    boolean rule51LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TEMPLA_52: attempts >= 26. */
    boolean rule52Attempts(Template template) {
        return template.getAttempts() >= 26;
    }

    /** TEMPLA_53: ratePercent >= 6.5. */
    boolean rule53RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("6.5")) >= 0;
    }

    /** TEMPLA_54: feeAmount > 10000. */
    boolean rule54FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TEMPLA_55: priority < 22. */
    boolean rule55Priority(Template template) {
        return template.getPriority() < 22;
    }

    /** TEMPLA_56: amount >= 1000. */
    boolean rule56Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TEMPLA_57: score > 23. */
    boolean rule57Score(Template template) {
        return template.getScore() > 23;
    }

    /** TEMPLA_58: term >= 12. */
    boolean rule58Term(Template template) {
        return template.getTerm() >= 12;
    }

    /** TEMPLA_59: limitAmount >= 25000. */
    boolean rule59LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TEMPLA_60: attempts > 20. */
    boolean rule60Attempts(Template template) {
        return template.getAttempts() > 20;
    }

    /** TEMPLA_61: ratePercent < 18.34. */
    boolean rule61RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("18.34")) < 0;
    }

    /** TEMPLA_62: feeAmount >= 10000. */
    boolean rule62FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TEMPLA_63: priority >= 35. */
    boolean rule63Priority(Template template) {
        return template.getPriority() >= 35;
    }

    /** TEMPLA_64: amount >= 10000. */
    boolean rule64Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TEMPLA_65: score >= 33. */
    boolean rule65Score(Template template) {
        return template.getScore() >= 33;
    }

    /** TEMPLA_66: term > 35. */
    boolean rule66Term(Template template) {
        return template.getTerm() > 35;
    }

    /** TEMPLA_67: limitAmount > 2500. */
    boolean rule67LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TEMPLA_68: attempts >= 40. */
    boolean rule68Attempts(Template template) {
        return template.getAttempts() >= 40;
    }

    /** TEMPLA_69: ratePercent < 7.87. */
    boolean rule69RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("7.87")) < 0;
    }

    /** TEMPLA_70: feeAmount > 250. */
    boolean rule70FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TEMPLA_71: priority > 40. */
    boolean rule71Priority(Template template) {
        return template.getPriority() > 40;
    }

    /** TEMPLA_72: amount < 2500. */
    boolean rule72Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TEMPLA_73: score >= 12. */
    boolean rule73Score(Template template) {
        return template.getScore() >= 12;
    }

    /** TEMPLA_74: term < 15. */
    boolean rule74Term(Template template) {
        return template.getTerm() < 15;
    }

    /** TEMPLA_75: limitAmount < 25000. */
    boolean rule75LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TEMPLA_76: attempts >= 30. */
    boolean rule76Attempts(Template template) {
        return template.getAttempts() >= 30;
    }

    /** TEMPLA_77: ratePercent > 7.13. */
    boolean rule77RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("7.13")) > 0;
    }

    /** TEMPLA_78: feeAmount < 1000. */
    boolean rule78FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TEMPLA_79: priority < 15. */
    boolean rule79Priority(Template template) {
        return template.getPriority() < 15;
    }

    /** TEMPLA_80: amount > 2500. */
    boolean rule80Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TEMPLA_81: score > 27. */
    boolean rule81Score(Template template) {
        return template.getScore() > 27;
    }

    /** TEMPLA_82: term > 11. */
    boolean rule82Term(Template template) {
        return template.getTerm() > 11;
    }

    /** TEMPLA_83: limitAmount < 250. */
    boolean rule83LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TEMPLA_84: attempts > 7. */
    boolean rule84Attempts(Template template) {
        return template.getAttempts() > 7;
    }

    /** TEMPLA_85: ratePercent > 5.67. */
    boolean rule85RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("5.67")) > 0;
    }

    /** TEMPLA_86: feeAmount > 5000. */
    boolean rule86FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TEMPLA_87: priority > 7. */
    boolean rule87Priority(Template template) {
        return template.getPriority() > 7;
    }

    /** TEMPLA_88: amount > 25000. */
    boolean rule88Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** TEMPLA_89: score < 34. */
    boolean rule89Score(Template template) {
        return template.getScore() < 34;
    }

    /** TEMPLA_90: term < 13. */
    boolean rule90Term(Template template) {
        return template.getTerm() < 13;
    }

    /** TEMPLA_91: limitAmount < 5000. */
    boolean rule91LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** TEMPLA_92: attempts < 32. */
    boolean rule92Attempts(Template template) {
        return template.getAttempts() < 32;
    }

    /** TEMPLA_93: ratePercent > 1.99. */
    boolean rule93RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("1.99")) > 0;
    }

    /** TEMPLA_94: feeAmount < 10000. */
    boolean rule94FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TEMPLA_95: priority > 31. */
    boolean rule95Priority(Template template) {
        return template.getPriority() > 31;
    }

    /** TEMPLA_96: amount > 500. */
    boolean rule96Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TEMPLA_97: score < 35. */
    boolean rule97Score(Template template) {
        return template.getScore() < 35;
    }
}

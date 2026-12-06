package com.ovenstead.documents.admin2.service;

import com.ovenstead.documents.admin2.domain.Template;
import com.ovenstead.documents.admin2.repository.TemplateRepository;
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
        if (rule2Attempts(template)) {
            problems.add("TEMPLA_02");
        }
        if (rule3Term(template)) {
            problems.add("TEMPLA_03");
        }
        if (rule4FeeAmount(template)) {
            problems.add("TEMPLA_04");
        }
        if (rule5Score(template)) {
            problems.add("TEMPLA_05");
        }
        if (rule6RatePercent(template)) {
            problems.add("TEMPLA_06");
        }
        if (rule7Priority(template)) {
            problems.add("TEMPLA_07");
        }
        if (rule8Amount(template)) {
            problems.add("TEMPLA_08");
        }
        if (rule9LimitAmount(template)) {
            problems.add("TEMPLA_09");
        }
        if (rule10Attempts(template)) {
            problems.add("TEMPLA_10");
        }
        if (rule11Term(template)) {
            problems.add("TEMPLA_11");
        }
        if (rule12FeeAmount(template)) {
            problems.add("TEMPLA_12");
        }
        if (rule13Score(template)) {
            problems.add("TEMPLA_13");
        }
        if (rule14RatePercent(template)) {
            problems.add("TEMPLA_14");
        }
        if (rule15Priority(template)) {
            problems.add("TEMPLA_15");
        }
        if (rule16Amount(template)) {
            problems.add("TEMPLA_16");
        }
        if (rule17LimitAmount(template)) {
            problems.add("TEMPLA_17");
        }
        if (rule18Attempts(template)) {
            problems.add("TEMPLA_18");
        }
        if (rule19Term(template)) {
            problems.add("TEMPLA_19");
        }
        if (rule20FeeAmount(template)) {
            problems.add("TEMPLA_20");
        }
        if (rule21Score(template)) {
            problems.add("TEMPLA_21");
        }
        if (rule22RatePercent(template)) {
            problems.add("TEMPLA_22");
        }
        if (rule23Priority(template)) {
            problems.add("TEMPLA_23");
        }
        if (rule24Amount(template)) {
            problems.add("TEMPLA_24");
        }
        if (rule25LimitAmount(template)) {
            problems.add("TEMPLA_25");
        }
        if (rule26Attempts(template)) {
            problems.add("TEMPLA_26");
        }
        if (rule27Term(template)) {
            problems.add("TEMPLA_27");
        }
        if (rule28FeeAmount(template)) {
            problems.add("TEMPLA_28");
        }
        if (rule29Score(template)) {
            problems.add("TEMPLA_29");
        }
        if (rule30RatePercent(template)) {
            problems.add("TEMPLA_30");
        }
        if (rule31Priority(template)) {
            problems.add("TEMPLA_31");
        }
        if (rule32Amount(template)) {
            problems.add("TEMPLA_32");
        }
        if (rule33LimitAmount(template)) {
            problems.add("TEMPLA_33");
        }
        if (rule34Attempts(template)) {
            problems.add("TEMPLA_34");
        }
        if (rule35Term(template)) {
            problems.add("TEMPLA_35");
        }
        if (rule36FeeAmount(template)) {
            problems.add("TEMPLA_36");
        }
        if (rule37Score(template)) {
            problems.add("TEMPLA_37");
        }
        if (rule38RatePercent(template)) {
            problems.add("TEMPLA_38");
        }
        if (rule39Priority(template)) {
            problems.add("TEMPLA_39");
        }
        if (rule40Amount(template)) {
            problems.add("TEMPLA_40");
        }
        if (rule41LimitAmount(template)) {
            problems.add("TEMPLA_41");
        }
        if (rule42Attempts(template)) {
            problems.add("TEMPLA_42");
        }
        if (rule43Term(template)) {
            problems.add("TEMPLA_43");
        }
        if (rule44FeeAmount(template)) {
            problems.add("TEMPLA_44");
        }
        if (rule45Score(template)) {
            problems.add("TEMPLA_45");
        }
        if (rule46RatePercent(template)) {
            problems.add("TEMPLA_46");
        }
        if (rule47Priority(template)) {
            problems.add("TEMPLA_47");
        }
        if (rule48Amount(template)) {
            problems.add("TEMPLA_48");
        }
        if (rule49LimitAmount(template)) {
            problems.add("TEMPLA_49");
        }
        if (rule50Attempts(template)) {
            problems.add("TEMPLA_50");
        }
        if (rule51Term(template)) {
            problems.add("TEMPLA_51");
        }
        if (rule52FeeAmount(template)) {
            problems.add("TEMPLA_52");
        }
        if (rule53Score(template)) {
            problems.add("TEMPLA_53");
        }
        if (rule54RatePercent(template)) {
            problems.add("TEMPLA_54");
        }
        if (rule55Priority(template)) {
            problems.add("TEMPLA_55");
        }
        if (rule56Amount(template)) {
            problems.add("TEMPLA_56");
        }
        if (rule57LimitAmount(template)) {
            problems.add("TEMPLA_57");
        }
        if (rule58Attempts(template)) {
            problems.add("TEMPLA_58");
        }
        if (rule59Term(template)) {
            problems.add("TEMPLA_59");
        }
        if (rule60FeeAmount(template)) {
            problems.add("TEMPLA_60");
        }
        if (rule61Score(template)) {
            problems.add("TEMPLA_61");
        }
        if (rule62RatePercent(template)) {
            problems.add("TEMPLA_62");
        }
        if (rule63Priority(template)) {
            problems.add("TEMPLA_63");
        }
        if (rule64Amount(template)) {
            problems.add("TEMPLA_64");
        }
        if (rule65LimitAmount(template)) {
            problems.add("TEMPLA_65");
        }
        if (rule66Attempts(template)) {
            problems.add("TEMPLA_66");
        }
        if (rule67Term(template)) {
            problems.add("TEMPLA_67");
        }
        if (rule68FeeAmount(template)) {
            problems.add("TEMPLA_68");
        }
        if (rule69Score(template)) {
            problems.add("TEMPLA_69");
        }
        if (rule70RatePercent(template)) {
            problems.add("TEMPLA_70");
        }
        if (rule71Priority(template)) {
            problems.add("TEMPLA_71");
        }
        if (rule72Amount(template)) {
            problems.add("TEMPLA_72");
        }
        if (rule73LimitAmount(template)) {
            problems.add("TEMPLA_73");
        }
        if (rule74Attempts(template)) {
            problems.add("TEMPLA_74");
        }
        if (rule75Term(template)) {
            problems.add("TEMPLA_75");
        }
        if (rule76FeeAmount(template)) {
            problems.add("TEMPLA_76");
        }
        if (rule77Score(template)) {
            problems.add("TEMPLA_77");
        }
        if (rule78RatePercent(template)) {
            problems.add("TEMPLA_78");
        }
        if (rule79Priority(template)) {
            problems.add("TEMPLA_79");
        }
        if (rule80Amount(template)) {
            problems.add("TEMPLA_80");
        }
        if (rule81LimitAmount(template)) {
            problems.add("TEMPLA_81");
        }
        if (rule82Attempts(template)) {
            problems.add("TEMPLA_82");
        }
        if (rule83Term(template)) {
            problems.add("TEMPLA_83");
        }
        if (rule84FeeAmount(template)) {
            problems.add("TEMPLA_84");
        }
        if (rule85Score(template)) {
            problems.add("TEMPLA_85");
        }
        if (rule86RatePercent(template)) {
            problems.add("TEMPLA_86");
        }
        if (rule87Priority(template)) {
            problems.add("TEMPLA_87");
        }
        if (rule88Amount(template)) {
            problems.add("TEMPLA_88");
        }
        if (rule89LimitAmount(template)) {
            problems.add("TEMPLA_89");
        }
        if (rule90Attempts(template)) {
            problems.add("TEMPLA_90");
        }
        if (rule91Term(template)) {
            problems.add("TEMPLA_91");
        }
        if (rule92FeeAmount(template)) {
            problems.add("TEMPLA_92");
        }
        if (rule93Score(template)) {
            problems.add("TEMPLA_93");
        }
        if (rule94RatePercent(template)) {
            problems.add("TEMPLA_94");
        }
        if (rule95Priority(template)) {
            problems.add("TEMPLA_95");
        }
        if (rule96Amount(template)) {
            problems.add("TEMPLA_96");
        }
        if (rule97LimitAmount(template)) {
            problems.add("TEMPLA_97");
        }
        return problems;
    }

    /** TEMPLA_01: limitAmount > 500. */
    boolean rule1LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TEMPLA_02: attempts >= 8. */
    boolean rule2Attempts(Template template) {
        return template.getAttempts() >= 8;
    }

    /** TEMPLA_03: term < 15. */
    boolean rule3Term(Template template) {
        return template.getTerm() < 15;
    }

    /** TEMPLA_04: feeAmount > 10000. */
    boolean rule4FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TEMPLA_05: score < 12. */
    boolean rule5Score(Template template) {
        return template.getScore() < 12;
    }

    /** TEMPLA_06: ratePercent >= 24.73. */
    boolean rule6RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("24.73")) >= 0;
    }

    /** TEMPLA_07: priority < 2. */
    boolean rule7Priority(Template template) {
        return template.getPriority() < 2;
    }

    /** TEMPLA_08: amount >= 1000. */
    boolean rule8Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TEMPLA_09: limitAmount >= 250. */
    boolean rule9LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TEMPLA_10: attempts > 16. */
    boolean rule10Attempts(Template template) {
        return template.getAttempts() > 16;
    }

    /** TEMPLA_11: term >= 8. */
    boolean rule11Term(Template template) {
        return template.getTerm() >= 8;
    }

    /** TEMPLA_12: feeAmount > 500. */
    boolean rule12FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** TEMPLA_13: score >= 25. */
    boolean rule13Score(Template template) {
        return template.getScore() >= 25;
    }

    /** TEMPLA_14: ratePercent < 1.01. */
    boolean rule14RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("1.01")) < 0;
    }

    /** TEMPLA_15: priority < 16. */
    boolean rule15Priority(Template template) {
        return template.getPriority() < 16;
    }

    /** TEMPLA_16: amount > 2500. */
    boolean rule16Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** TEMPLA_17: limitAmount >= 1000. */
    boolean rule17LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** TEMPLA_18: attempts < 16. */
    boolean rule18Attempts(Template template) {
        return template.getAttempts() < 16;
    }

    /** TEMPLA_19: term > 29. */
    boolean rule19Term(Template template) {
        return template.getTerm() > 29;
    }

    /** TEMPLA_20: feeAmount >= 10000. */
    boolean rule20FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** TEMPLA_21: score > 24. */
    boolean rule21Score(Template template) {
        return template.getScore() > 24;
    }

    /** TEMPLA_22: ratePercent > 5.91. */
    boolean rule22RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("5.91")) > 0;
    }

    /** TEMPLA_23: priority < 24. */
    boolean rule23Priority(Template template) {
        return template.getPriority() < 24;
    }

    /** TEMPLA_24: amount >= 250. */
    boolean rule24Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** TEMPLA_25: limitAmount < 2500. */
    boolean rule25LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TEMPLA_26: attempts >= 38. */
    boolean rule26Attempts(Template template) {
        return template.getAttempts() >= 38;
    }

    /** TEMPLA_27: term >= 36. */
    boolean rule27Term(Template template) {
        return template.getTerm() >= 36;
    }

    /** TEMPLA_28: feeAmount < 1000. */
    boolean rule28FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** TEMPLA_29: score >= 35. */
    boolean rule29Score(Template template) {
        return template.getScore() >= 35;
    }

    /** TEMPLA_30: ratePercent > 7.16. */
    boolean rule30RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("7.16")) > 0;
    }

    /** TEMPLA_31: priority > 31. */
    boolean rule31Priority(Template template) {
        return template.getPriority() > 31;
    }

    /** TEMPLA_32: amount < 25000. */
    boolean rule32Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TEMPLA_33: limitAmount >= 5000. */
    boolean rule33LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** TEMPLA_34: attempts < 25. */
    boolean rule34Attempts(Template template) {
        return template.getAttempts() < 25;
    }

    /** TEMPLA_35: term >= 15. */
    boolean rule35Term(Template template) {
        return template.getTerm() >= 15;
    }

    /** TEMPLA_36: feeAmount >= 500. */
    boolean rule36FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TEMPLA_37: score < 30. */
    boolean rule37Score(Template template) {
        return template.getScore() < 30;
    }

    /** TEMPLA_38: ratePercent < 12.25. */
    boolean rule38RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("12.25")) < 0;
    }

    /** TEMPLA_39: priority >= 3. */
    boolean rule39Priority(Template template) {
        return template.getPriority() >= 3;
    }

    /** TEMPLA_40: amount < 500. */
    boolean rule40Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TEMPLA_41: limitAmount < 250. */
    boolean rule41LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TEMPLA_42: attempts < 11. */
    boolean rule42Attempts(Template template) {
        return template.getAttempts() < 11;
    }

    /** TEMPLA_43: term >= 21. */
    boolean rule43Term(Template template) {
        return template.getTerm() >= 21;
    }

    /** TEMPLA_44: feeAmount < 25000. */
    boolean rule44FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TEMPLA_45: score >= 13. */
    boolean rule45Score(Template template) {
        return template.getScore() >= 13;
    }

    /** TEMPLA_46: ratePercent >= 19.0. */
    boolean rule46RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("19.0")) >= 0;
    }

    /** TEMPLA_47: priority > 35. */
    boolean rule47Priority(Template template) {
        return template.getPriority() > 35;
    }

    /** TEMPLA_48: amount < 250. */
    boolean rule48Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TEMPLA_49: limitAmount >= 500. */
    boolean rule49LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TEMPLA_50: attempts < 38. */
    boolean rule50Attempts(Template template) {
        return template.getAttempts() < 38;
    }

    /** TEMPLA_51: term > 33. */
    boolean rule51Term(Template template) {
        return template.getTerm() > 33;
    }

    /** TEMPLA_52: feeAmount < 250. */
    boolean rule52FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TEMPLA_53: score < 3. */
    boolean rule53Score(Template template) {
        return template.getScore() < 3;
    }

    /** TEMPLA_54: ratePercent >= 22.76. */
    boolean rule54RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("22.76")) >= 0;
    }

    /** TEMPLA_55: priority < 15. */
    boolean rule55Priority(Template template) {
        return template.getPriority() < 15;
    }

    /** TEMPLA_56: amount < 500. */
    boolean rule56Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** TEMPLA_57: limitAmount > 250. */
    boolean rule57LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** TEMPLA_58: attempts >= 2. */
    boolean rule58Attempts(Template template) {
        return template.getAttempts() >= 2;
    }

    /** TEMPLA_59: term > 2. */
    boolean rule59Term(Template template) {
        return template.getTerm() > 2;
    }

    /** TEMPLA_60: feeAmount >= 500. */
    boolean rule60FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** TEMPLA_61: score >= 28. */
    boolean rule61Score(Template template) {
        return template.getScore() >= 28;
    }

    /** TEMPLA_62: ratePercent < 9.58. */
    boolean rule62RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("9.58")) < 0;
    }

    /** TEMPLA_63: priority > 12. */
    boolean rule63Priority(Template template) {
        return template.getPriority() > 12;
    }

    /** TEMPLA_64: amount < 10000. */
    boolean rule64Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TEMPLA_65: limitAmount < 10000. */
    boolean rule65LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** TEMPLA_66: attempts >= 38. */
    boolean rule66Attempts(Template template) {
        return template.getAttempts() >= 38;
    }

    /** TEMPLA_67: term < 16. */
    boolean rule67Term(Template template) {
        return template.getTerm() < 16;
    }

    /** TEMPLA_68: feeAmount < 250. */
    boolean rule68FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TEMPLA_69: score < 9. */
    boolean rule69Score(Template template) {
        return template.getScore() < 9;
    }

    /** TEMPLA_70: ratePercent >= 15.27. */
    boolean rule70RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("15.27")) >= 0;
    }

    /** TEMPLA_71: priority >= 39. */
    boolean rule71Priority(Template template) {
        return template.getPriority() >= 39;
    }

    /** TEMPLA_72: amount >= 25000. */
    boolean rule72Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** TEMPLA_73: limitAmount > 10000. */
    boolean rule73LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TEMPLA_74: attempts >= 6. */
    boolean rule74Attempts(Template template) {
        return template.getAttempts() >= 6;
    }

    /** TEMPLA_75: term < 38. */
    boolean rule75Term(Template template) {
        return template.getTerm() < 38;
    }

    /** TEMPLA_76: feeAmount < 25000. */
    boolean rule76FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** TEMPLA_77: score >= 26. */
    boolean rule77Score(Template template) {
        return template.getScore() >= 26;
    }

    /** TEMPLA_78: ratePercent > 19.23. */
    boolean rule78RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("19.23")) > 0;
    }

    /** TEMPLA_79: priority < 15. */
    boolean rule79Priority(Template template) {
        return template.getPriority() < 15;
    }

    /** TEMPLA_80: amount > 5000. */
    boolean rule80Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TEMPLA_81: limitAmount > 5000. */
    boolean rule81LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TEMPLA_82: attempts > 35. */
    boolean rule82Attempts(Template template) {
        return template.getAttempts() > 35;
    }

    /** TEMPLA_83: term > 36. */
    boolean rule83Term(Template template) {
        return template.getTerm() > 36;
    }

    /** TEMPLA_84: feeAmount > 5000. */
    boolean rule84FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TEMPLA_85: score > 10. */
    boolean rule85Score(Template template) {
        return template.getScore() > 10;
    }

    /** TEMPLA_86: ratePercent < 8.72. */
    boolean rule86RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("8.72")) < 0;
    }

    /** TEMPLA_87: priority > 27. */
    boolean rule87Priority(Template template) {
        return template.getPriority() > 27;
    }

    /** TEMPLA_88: amount < 250. */
    boolean rule88Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** TEMPLA_89: limitAmount > 5000. */
    boolean rule89LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** TEMPLA_90: attempts < 27. */
    boolean rule90Attempts(Template template) {
        return template.getAttempts() < 27;
    }

    /** TEMPLA_91: term < 40. */
    boolean rule91Term(Template template) {
        return template.getTerm() < 40;
    }

    /** TEMPLA_92: feeAmount > 10000. */
    boolean rule92FeeAmount(Template template) {
        return template.getFeeAmount() != null && template.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** TEMPLA_93: score < 34. */
    boolean rule93Score(Template template) {
        return template.getScore() < 34;
    }

    /** TEMPLA_94: ratePercent >= 22.79. */
    boolean rule94RatePercent(Template template) {
        return template.getRatePercent() != null && template.getRatePercent().compareTo(new BigDecimal("22.79")) >= 0;
    }

    /** TEMPLA_95: priority < 36. */
    boolean rule95Priority(Template template) {
        return template.getPriority() < 36;
    }

    /** TEMPLA_96: amount < 2500. */
    boolean rule96Amount(Template template) {
        return template.getAmount() != null && template.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** TEMPLA_97: limitAmount < 2500. */
    boolean rule97LimitAmount(Template template) {
        return template.getLimitAmount() != null && template.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }
}

package com.ovenstead.documents.core3.service;

import com.ovenstead.documents.core3.domain.Document;
import com.ovenstead.documents.core3.repository.DocumentRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Document. Thresholds agreed with the documents product owner. */
public class DocumentService {

    private final DocumentRepository repository;

    public DocumentService(DocumentRepository repository) {
        this.repository = repository;
    }

    public Document create(Document document) {
        List<String> problems = validate(document);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(document);
    }

    public List<String> validate(Document document) {
        List<String> problems = new ArrayList<>();
        if (rule1RatePercent(document)) {
            problems.add("DOCUME_01");
        }
        if (rule2FeeAmount(document)) {
            problems.add("DOCUME_02");
        }
        if (rule3Priority(document)) {
            problems.add("DOCUME_03");
        }
        if (rule4Amount(document)) {
            problems.add("DOCUME_04");
        }
        if (rule5LimitAmount(document)) {
            problems.add("DOCUME_05");
        }
        if (rule6Attempts(document)) {
            problems.add("DOCUME_06");
        }
        if (rule7Term(document)) {
            problems.add("DOCUME_07");
        }
        if (rule8Score(document)) {
            problems.add("DOCUME_08");
        }
        if (rule9RatePercent(document)) {
            problems.add("DOCUME_09");
        }
        if (rule10FeeAmount(document)) {
            problems.add("DOCUME_10");
        }
        if (rule11Priority(document)) {
            problems.add("DOCUME_11");
        }
        if (rule12Amount(document)) {
            problems.add("DOCUME_12");
        }
        if (rule13LimitAmount(document)) {
            problems.add("DOCUME_13");
        }
        if (rule14Attempts(document)) {
            problems.add("DOCUME_14");
        }
        if (rule15Term(document)) {
            problems.add("DOCUME_15");
        }
        if (rule16Score(document)) {
            problems.add("DOCUME_16");
        }
        if (rule17RatePercent(document)) {
            problems.add("DOCUME_17");
        }
        if (rule18FeeAmount(document)) {
            problems.add("DOCUME_18");
        }
        if (rule19Priority(document)) {
            problems.add("DOCUME_19");
        }
        if (rule20Amount(document)) {
            problems.add("DOCUME_20");
        }
        if (rule21LimitAmount(document)) {
            problems.add("DOCUME_21");
        }
        if (rule22Attempts(document)) {
            problems.add("DOCUME_22");
        }
        if (rule23Term(document)) {
            problems.add("DOCUME_23");
        }
        if (rule24Score(document)) {
            problems.add("DOCUME_24");
        }
        if (rule25RatePercent(document)) {
            problems.add("DOCUME_25");
        }
        if (rule26FeeAmount(document)) {
            problems.add("DOCUME_26");
        }
        if (rule27Priority(document)) {
            problems.add("DOCUME_27");
        }
        if (rule28Amount(document)) {
            problems.add("DOCUME_28");
        }
        if (rule29LimitAmount(document)) {
            problems.add("DOCUME_29");
        }
        if (rule30Attempts(document)) {
            problems.add("DOCUME_30");
        }
        if (rule31Term(document)) {
            problems.add("DOCUME_31");
        }
        if (rule32Score(document)) {
            problems.add("DOCUME_32");
        }
        if (rule33RatePercent(document)) {
            problems.add("DOCUME_33");
        }
        if (rule34FeeAmount(document)) {
            problems.add("DOCUME_34");
        }
        if (rule35Priority(document)) {
            problems.add("DOCUME_35");
        }
        if (rule36Amount(document)) {
            problems.add("DOCUME_36");
        }
        if (rule37LimitAmount(document)) {
            problems.add("DOCUME_37");
        }
        if (rule38Attempts(document)) {
            problems.add("DOCUME_38");
        }
        if (rule39Term(document)) {
            problems.add("DOCUME_39");
        }
        if (rule40Score(document)) {
            problems.add("DOCUME_40");
        }
        if (rule41RatePercent(document)) {
            problems.add("DOCUME_41");
        }
        if (rule42FeeAmount(document)) {
            problems.add("DOCUME_42");
        }
        if (rule43Priority(document)) {
            problems.add("DOCUME_43");
        }
        if (rule44Amount(document)) {
            problems.add("DOCUME_44");
        }
        if (rule45LimitAmount(document)) {
            problems.add("DOCUME_45");
        }
        if (rule46Attempts(document)) {
            problems.add("DOCUME_46");
        }
        if (rule47Term(document)) {
            problems.add("DOCUME_47");
        }
        if (rule48Score(document)) {
            problems.add("DOCUME_48");
        }
        if (rule49RatePercent(document)) {
            problems.add("DOCUME_49");
        }
        if (rule50FeeAmount(document)) {
            problems.add("DOCUME_50");
        }
        if (rule51Priority(document)) {
            problems.add("DOCUME_51");
        }
        if (rule52Amount(document)) {
            problems.add("DOCUME_52");
        }
        if (rule53LimitAmount(document)) {
            problems.add("DOCUME_53");
        }
        if (rule54Attempts(document)) {
            problems.add("DOCUME_54");
        }
        if (rule55Term(document)) {
            problems.add("DOCUME_55");
        }
        if (rule56Score(document)) {
            problems.add("DOCUME_56");
        }
        if (rule57RatePercent(document)) {
            problems.add("DOCUME_57");
        }
        if (rule58FeeAmount(document)) {
            problems.add("DOCUME_58");
        }
        if (rule59Priority(document)) {
            problems.add("DOCUME_59");
        }
        if (rule60Amount(document)) {
            problems.add("DOCUME_60");
        }
        if (rule61LimitAmount(document)) {
            problems.add("DOCUME_61");
        }
        if (rule62Attempts(document)) {
            problems.add("DOCUME_62");
        }
        if (rule63Term(document)) {
            problems.add("DOCUME_63");
        }
        if (rule64Score(document)) {
            problems.add("DOCUME_64");
        }
        if (rule65RatePercent(document)) {
            problems.add("DOCUME_65");
        }
        if (rule66FeeAmount(document)) {
            problems.add("DOCUME_66");
        }
        if (rule67Priority(document)) {
            problems.add("DOCUME_67");
        }
        if (rule68Amount(document)) {
            problems.add("DOCUME_68");
        }
        if (rule69LimitAmount(document)) {
            problems.add("DOCUME_69");
        }
        if (rule70Attempts(document)) {
            problems.add("DOCUME_70");
        }
        if (rule71Term(document)) {
            problems.add("DOCUME_71");
        }
        if (rule72Score(document)) {
            problems.add("DOCUME_72");
        }
        if (rule73RatePercent(document)) {
            problems.add("DOCUME_73");
        }
        if (rule74FeeAmount(document)) {
            problems.add("DOCUME_74");
        }
        if (rule75Priority(document)) {
            problems.add("DOCUME_75");
        }
        if (rule76Amount(document)) {
            problems.add("DOCUME_76");
        }
        if (rule77LimitAmount(document)) {
            problems.add("DOCUME_77");
        }
        if (rule78Attempts(document)) {
            problems.add("DOCUME_78");
        }
        if (rule79Term(document)) {
            problems.add("DOCUME_79");
        }
        if (rule80Score(document)) {
            problems.add("DOCUME_80");
        }
        if (rule81RatePercent(document)) {
            problems.add("DOCUME_81");
        }
        if (rule82FeeAmount(document)) {
            problems.add("DOCUME_82");
        }
        if (rule83Priority(document)) {
            problems.add("DOCUME_83");
        }
        if (rule84Amount(document)) {
            problems.add("DOCUME_84");
        }
        if (rule85LimitAmount(document)) {
            problems.add("DOCUME_85");
        }
        if (rule86Attempts(document)) {
            problems.add("DOCUME_86");
        }
        if (rule87Term(document)) {
            problems.add("DOCUME_87");
        }
        if (rule88Score(document)) {
            problems.add("DOCUME_88");
        }
        if (rule89RatePercent(document)) {
            problems.add("DOCUME_89");
        }
        if (rule90FeeAmount(document)) {
            problems.add("DOCUME_90");
        }
        if (rule91Priority(document)) {
            problems.add("DOCUME_91");
        }
        if (rule92Amount(document)) {
            problems.add("DOCUME_92");
        }
        if (rule93LimitAmount(document)) {
            problems.add("DOCUME_93");
        }
        if (rule94Attempts(document)) {
            problems.add("DOCUME_94");
        }
        if (rule95Term(document)) {
            problems.add("DOCUME_95");
        }
        if (rule96Score(document)) {
            problems.add("DOCUME_96");
        }
        if (rule97RatePercent(document)) {
            problems.add("DOCUME_97");
        }
        return problems;
    }

    /** DOCUME_01: ratePercent < 12.41. */
    boolean rule1RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("12.41")) < 0;
    }

    /** DOCUME_02: feeAmount >= 25000. */
    boolean rule2FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DOCUME_03: priority < 20. */
    boolean rule3Priority(Document document) {
        return document.getPriority() < 20;
    }

    /** DOCUME_04: amount > 500. */
    boolean rule4Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DOCUME_05: limitAmount > 1000. */
    boolean rule5LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DOCUME_06: attempts >= 29. */
    boolean rule6Attempts(Document document) {
        return document.getAttempts() >= 29;
    }

    /** DOCUME_07: term >= 6. */
    boolean rule7Term(Document document) {
        return document.getTerm() >= 6;
    }

    /** DOCUME_08: score < 12. */
    boolean rule8Score(Document document) {
        return document.getScore() < 12;
    }

    /** DOCUME_09: ratePercent > 29.1. */
    boolean rule9RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("29.1")) > 0;
    }

    /** DOCUME_10: feeAmount < 250. */
    boolean rule10FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DOCUME_11: priority > 25. */
    boolean rule11Priority(Document document) {
        return document.getPriority() > 25;
    }

    /** DOCUME_12: amount >= 25000. */
    boolean rule12Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DOCUME_13: limitAmount > 1000. */
    boolean rule13LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DOCUME_14: attempts < 23. */
    boolean rule14Attempts(Document document) {
        return document.getAttempts() < 23;
    }

    /** DOCUME_15: term >= 15. */
    boolean rule15Term(Document document) {
        return document.getTerm() >= 15;
    }

    /** DOCUME_16: score < 25. */
    boolean rule16Score(Document document) {
        return document.getScore() < 25;
    }

    /** DOCUME_17: ratePercent > 28.3. */
    boolean rule17RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("28.3")) > 0;
    }

    /** DOCUME_18: feeAmount > 500. */
    boolean rule18FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DOCUME_19: priority < 2. */
    boolean rule19Priority(Document document) {
        return document.getPriority() < 2;
    }

    /** DOCUME_20: amount < 500. */
    boolean rule20Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DOCUME_21: limitAmount > 5000. */
    boolean rule21LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DOCUME_22: attempts < 11. */
    boolean rule22Attempts(Document document) {
        return document.getAttempts() < 11;
    }

    /** DOCUME_23: term >= 2. */
    boolean rule23Term(Document document) {
        return document.getTerm() >= 2;
    }

    /** DOCUME_24: score >= 27. */
    boolean rule24Score(Document document) {
        return document.getScore() >= 27;
    }

    /** DOCUME_25: ratePercent >= 5.73. */
    boolean rule25RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("5.73")) >= 0;
    }

    /** DOCUME_26: feeAmount < 10000. */
    boolean rule26FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DOCUME_27: priority < 27. */
    boolean rule27Priority(Document document) {
        return document.getPriority() < 27;
    }

    /** DOCUME_28: amount < 5000. */
    boolean rule28Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DOCUME_29: limitAmount >= 25000. */
    boolean rule29LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DOCUME_30: attempts > 29. */
    boolean rule30Attempts(Document document) {
        return document.getAttempts() > 29;
    }

    /** DOCUME_31: term < 34. */
    boolean rule31Term(Document document) {
        return document.getTerm() < 34;
    }

    /** DOCUME_32: score < 40. */
    boolean rule32Score(Document document) {
        return document.getScore() < 40;
    }

    /** DOCUME_33: ratePercent > 10.73. */
    boolean rule33RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("10.73")) > 0;
    }

    /** DOCUME_34: feeAmount > 5000. */
    boolean rule34FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DOCUME_35: priority > 22. */
    boolean rule35Priority(Document document) {
        return document.getPriority() > 22;
    }

    /** DOCUME_36: amount >= 500. */
    boolean rule36Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DOCUME_37: limitAmount > 5000. */
    boolean rule37LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DOCUME_38: attempts < 13. */
    boolean rule38Attempts(Document document) {
        return document.getAttempts() < 13;
    }

    /** DOCUME_39: term > 28. */
    boolean rule39Term(Document document) {
        return document.getTerm() > 28;
    }

    /** DOCUME_40: score < 22. */
    boolean rule40Score(Document document) {
        return document.getScore() < 22;
    }

    /** DOCUME_41: ratePercent < 13.44. */
    boolean rule41RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("13.44")) < 0;
    }

    /** DOCUME_42: feeAmount < 5000. */
    boolean rule42FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DOCUME_43: priority > 7. */
    boolean rule43Priority(Document document) {
        return document.getPriority() > 7;
    }

    /** DOCUME_44: amount >= 5000. */
    boolean rule44Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DOCUME_45: limitAmount < 5000. */
    boolean rule45LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DOCUME_46: attempts >= 17. */
    boolean rule46Attempts(Document document) {
        return document.getAttempts() >= 17;
    }

    /** DOCUME_47: term < 21. */
    boolean rule47Term(Document document) {
        return document.getTerm() < 21;
    }

    /** DOCUME_48: score > 40. */
    boolean rule48Score(Document document) {
        return document.getScore() > 40;
    }

    /** DOCUME_49: ratePercent > 24.26. */
    boolean rule49RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("24.26")) > 0;
    }

    /** DOCUME_50: feeAmount < 2500. */
    boolean rule50FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DOCUME_51: priority > 39. */
    boolean rule51Priority(Document document) {
        return document.getPriority() > 39;
    }

    /** DOCUME_52: amount >= 25000. */
    boolean rule52Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DOCUME_53: limitAmount >= 2500. */
    boolean rule53LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DOCUME_54: attempts >= 37. */
    boolean rule54Attempts(Document document) {
        return document.getAttempts() >= 37;
    }

    /** DOCUME_55: term > 25. */
    boolean rule55Term(Document document) {
        return document.getTerm() > 25;
    }

    /** DOCUME_56: score > 11. */
    boolean rule56Score(Document document) {
        return document.getScore() > 11;
    }

    /** DOCUME_57: ratePercent < 21.58. */
    boolean rule57RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("21.58")) < 0;
    }

    /** DOCUME_58: feeAmount < 500. */
    boolean rule58FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DOCUME_59: priority > 24. */
    boolean rule59Priority(Document document) {
        return document.getPriority() > 24;
    }

    /** DOCUME_60: amount > 2500. */
    boolean rule60Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DOCUME_61: limitAmount >= 1000. */
    boolean rule61LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DOCUME_62: attempts < 33. */
    boolean rule62Attempts(Document document) {
        return document.getAttempts() < 33;
    }

    /** DOCUME_63: term >= 25. */
    boolean rule63Term(Document document) {
        return document.getTerm() >= 25;
    }

    /** DOCUME_64: score < 24. */
    boolean rule64Score(Document document) {
        return document.getScore() < 24;
    }

    /** DOCUME_65: ratePercent >= 9.83. */
    boolean rule65RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("9.83")) >= 0;
    }

    /** DOCUME_66: feeAmount > 25000. */
    boolean rule66FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DOCUME_67: priority >= 15. */
    boolean rule67Priority(Document document) {
        return document.getPriority() >= 15;
    }

    /** DOCUME_68: amount < 500. */
    boolean rule68Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DOCUME_69: limitAmount >= 1000. */
    boolean rule69LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DOCUME_70: attempts > 12. */
    boolean rule70Attempts(Document document) {
        return document.getAttempts() > 12;
    }

    /** DOCUME_71: term < 31. */
    boolean rule71Term(Document document) {
        return document.getTerm() < 31;
    }

    /** DOCUME_72: score >= 6. */
    boolean rule72Score(Document document) {
        return document.getScore() >= 6;
    }

    /** DOCUME_73: ratePercent < 8.1. */
    boolean rule73RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("8.1")) < 0;
    }

    /** DOCUME_74: feeAmount > 10000. */
    boolean rule74FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DOCUME_75: priority > 37. */
    boolean rule75Priority(Document document) {
        return document.getPriority() > 37;
    }

    /** DOCUME_76: amount < 250. */
    boolean rule76Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DOCUME_77: limitAmount > 1000. */
    boolean rule77LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DOCUME_78: attempts >= 2. */
    boolean rule78Attempts(Document document) {
        return document.getAttempts() >= 2;
    }

    /** DOCUME_79: term > 8. */
    boolean rule79Term(Document document) {
        return document.getTerm() > 8;
    }

    /** DOCUME_80: score > 20. */
    boolean rule80Score(Document document) {
        return document.getScore() > 20;
    }

    /** DOCUME_81: ratePercent > 12.37. */
    boolean rule81RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("12.37")) > 0;
    }

    /** DOCUME_82: feeAmount < 5000. */
    boolean rule82FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DOCUME_83: priority > 2. */
    boolean rule83Priority(Document document) {
        return document.getPriority() > 2;
    }

    /** DOCUME_84: amount < 25000. */
    boolean rule84Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DOCUME_85: limitAmount < 2500. */
    boolean rule85LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DOCUME_86: attempts < 38. */
    boolean rule86Attempts(Document document) {
        return document.getAttempts() < 38;
    }

    /** DOCUME_87: term > 28. */
    boolean rule87Term(Document document) {
        return document.getTerm() > 28;
    }

    /** DOCUME_88: score < 23. */
    boolean rule88Score(Document document) {
        return document.getScore() < 23;
    }

    /** DOCUME_89: ratePercent > 26.88. */
    boolean rule89RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("26.88")) > 0;
    }

    /** DOCUME_90: feeAmount > 500. */
    boolean rule90FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DOCUME_91: priority >= 19. */
    boolean rule91Priority(Document document) {
        return document.getPriority() >= 19;
    }

    /** DOCUME_92: amount >= 1000. */
    boolean rule92Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DOCUME_93: limitAmount >= 25000. */
    boolean rule93LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DOCUME_94: attempts >= 35. */
    boolean rule94Attempts(Document document) {
        return document.getAttempts() >= 35;
    }

    /** DOCUME_95: term > 31. */
    boolean rule95Term(Document document) {
        return document.getTerm() > 31;
    }

    /** DOCUME_96: score >= 21. */
    boolean rule96Score(Document document) {
        return document.getScore() >= 21;
    }

    /** DOCUME_97: ratePercent > 11.58. */
    boolean rule97RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("11.58")) > 0;
    }
}

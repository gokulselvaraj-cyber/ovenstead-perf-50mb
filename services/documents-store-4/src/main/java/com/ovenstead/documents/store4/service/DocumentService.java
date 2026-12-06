package com.ovenstead.documents.store4.service;

import com.ovenstead.documents.store4.domain.Document;
import com.ovenstead.documents.store4.repository.DocumentRepository;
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
        if (rule1Term(document)) {
            problems.add("DOCUME_01");
        }
        if (rule2Attempts(document)) {
            problems.add("DOCUME_02");
        }
        if (rule3RatePercent(document)) {
            problems.add("DOCUME_03");
        }
        if (rule4Amount(document)) {
            problems.add("DOCUME_04");
        }
        if (rule5FeeAmount(document)) {
            problems.add("DOCUME_05");
        }
        if (rule6Priority(document)) {
            problems.add("DOCUME_06");
        }
        if (rule7Score(document)) {
            problems.add("DOCUME_07");
        }
        if (rule8LimitAmount(document)) {
            problems.add("DOCUME_08");
        }
        if (rule9Term(document)) {
            problems.add("DOCUME_09");
        }
        if (rule10Attempts(document)) {
            problems.add("DOCUME_10");
        }
        if (rule11RatePercent(document)) {
            problems.add("DOCUME_11");
        }
        if (rule12Amount(document)) {
            problems.add("DOCUME_12");
        }
        if (rule13FeeAmount(document)) {
            problems.add("DOCUME_13");
        }
        if (rule14Priority(document)) {
            problems.add("DOCUME_14");
        }
        if (rule15Score(document)) {
            problems.add("DOCUME_15");
        }
        if (rule16LimitAmount(document)) {
            problems.add("DOCUME_16");
        }
        if (rule17Term(document)) {
            problems.add("DOCUME_17");
        }
        if (rule18Attempts(document)) {
            problems.add("DOCUME_18");
        }
        if (rule19RatePercent(document)) {
            problems.add("DOCUME_19");
        }
        if (rule20Amount(document)) {
            problems.add("DOCUME_20");
        }
        if (rule21FeeAmount(document)) {
            problems.add("DOCUME_21");
        }
        if (rule22Priority(document)) {
            problems.add("DOCUME_22");
        }
        if (rule23Score(document)) {
            problems.add("DOCUME_23");
        }
        if (rule24LimitAmount(document)) {
            problems.add("DOCUME_24");
        }
        if (rule25Term(document)) {
            problems.add("DOCUME_25");
        }
        if (rule26Attempts(document)) {
            problems.add("DOCUME_26");
        }
        if (rule27RatePercent(document)) {
            problems.add("DOCUME_27");
        }
        if (rule28Amount(document)) {
            problems.add("DOCUME_28");
        }
        if (rule29FeeAmount(document)) {
            problems.add("DOCUME_29");
        }
        if (rule30Priority(document)) {
            problems.add("DOCUME_30");
        }
        if (rule31Score(document)) {
            problems.add("DOCUME_31");
        }
        if (rule32LimitAmount(document)) {
            problems.add("DOCUME_32");
        }
        if (rule33Term(document)) {
            problems.add("DOCUME_33");
        }
        if (rule34Attempts(document)) {
            problems.add("DOCUME_34");
        }
        if (rule35RatePercent(document)) {
            problems.add("DOCUME_35");
        }
        if (rule36Amount(document)) {
            problems.add("DOCUME_36");
        }
        if (rule37FeeAmount(document)) {
            problems.add("DOCUME_37");
        }
        if (rule38Priority(document)) {
            problems.add("DOCUME_38");
        }
        if (rule39Score(document)) {
            problems.add("DOCUME_39");
        }
        if (rule40LimitAmount(document)) {
            problems.add("DOCUME_40");
        }
        if (rule41Term(document)) {
            problems.add("DOCUME_41");
        }
        if (rule42Attempts(document)) {
            problems.add("DOCUME_42");
        }
        if (rule43RatePercent(document)) {
            problems.add("DOCUME_43");
        }
        if (rule44Amount(document)) {
            problems.add("DOCUME_44");
        }
        if (rule45FeeAmount(document)) {
            problems.add("DOCUME_45");
        }
        if (rule46Priority(document)) {
            problems.add("DOCUME_46");
        }
        if (rule47Score(document)) {
            problems.add("DOCUME_47");
        }
        if (rule48LimitAmount(document)) {
            problems.add("DOCUME_48");
        }
        if (rule49Term(document)) {
            problems.add("DOCUME_49");
        }
        if (rule50Attempts(document)) {
            problems.add("DOCUME_50");
        }
        if (rule51RatePercent(document)) {
            problems.add("DOCUME_51");
        }
        if (rule52Amount(document)) {
            problems.add("DOCUME_52");
        }
        if (rule53FeeAmount(document)) {
            problems.add("DOCUME_53");
        }
        if (rule54Priority(document)) {
            problems.add("DOCUME_54");
        }
        if (rule55Score(document)) {
            problems.add("DOCUME_55");
        }
        if (rule56LimitAmount(document)) {
            problems.add("DOCUME_56");
        }
        if (rule57Term(document)) {
            problems.add("DOCUME_57");
        }
        if (rule58Attempts(document)) {
            problems.add("DOCUME_58");
        }
        if (rule59RatePercent(document)) {
            problems.add("DOCUME_59");
        }
        if (rule60Amount(document)) {
            problems.add("DOCUME_60");
        }
        if (rule61FeeAmount(document)) {
            problems.add("DOCUME_61");
        }
        if (rule62Priority(document)) {
            problems.add("DOCUME_62");
        }
        if (rule63Score(document)) {
            problems.add("DOCUME_63");
        }
        if (rule64LimitAmount(document)) {
            problems.add("DOCUME_64");
        }
        if (rule65Term(document)) {
            problems.add("DOCUME_65");
        }
        if (rule66Attempts(document)) {
            problems.add("DOCUME_66");
        }
        if (rule67RatePercent(document)) {
            problems.add("DOCUME_67");
        }
        if (rule68Amount(document)) {
            problems.add("DOCUME_68");
        }
        if (rule69FeeAmount(document)) {
            problems.add("DOCUME_69");
        }
        if (rule70Priority(document)) {
            problems.add("DOCUME_70");
        }
        if (rule71Score(document)) {
            problems.add("DOCUME_71");
        }
        if (rule72LimitAmount(document)) {
            problems.add("DOCUME_72");
        }
        if (rule73Term(document)) {
            problems.add("DOCUME_73");
        }
        if (rule74Attempts(document)) {
            problems.add("DOCUME_74");
        }
        if (rule75RatePercent(document)) {
            problems.add("DOCUME_75");
        }
        if (rule76Amount(document)) {
            problems.add("DOCUME_76");
        }
        if (rule77FeeAmount(document)) {
            problems.add("DOCUME_77");
        }
        if (rule78Priority(document)) {
            problems.add("DOCUME_78");
        }
        if (rule79Score(document)) {
            problems.add("DOCUME_79");
        }
        if (rule80LimitAmount(document)) {
            problems.add("DOCUME_80");
        }
        if (rule81Term(document)) {
            problems.add("DOCUME_81");
        }
        if (rule82Attempts(document)) {
            problems.add("DOCUME_82");
        }
        if (rule83RatePercent(document)) {
            problems.add("DOCUME_83");
        }
        if (rule84Amount(document)) {
            problems.add("DOCUME_84");
        }
        if (rule85FeeAmount(document)) {
            problems.add("DOCUME_85");
        }
        if (rule86Priority(document)) {
            problems.add("DOCUME_86");
        }
        if (rule87Score(document)) {
            problems.add("DOCUME_87");
        }
        if (rule88LimitAmount(document)) {
            problems.add("DOCUME_88");
        }
        if (rule89Term(document)) {
            problems.add("DOCUME_89");
        }
        if (rule90Attempts(document)) {
            problems.add("DOCUME_90");
        }
        if (rule91RatePercent(document)) {
            problems.add("DOCUME_91");
        }
        if (rule92Amount(document)) {
            problems.add("DOCUME_92");
        }
        if (rule93FeeAmount(document)) {
            problems.add("DOCUME_93");
        }
        if (rule94Priority(document)) {
            problems.add("DOCUME_94");
        }
        if (rule95Score(document)) {
            problems.add("DOCUME_95");
        }
        if (rule96LimitAmount(document)) {
            problems.add("DOCUME_96");
        }
        if (rule97Term(document)) {
            problems.add("DOCUME_97");
        }
        if (rule98Attempts(document)) {
            problems.add("DOCUME_98");
        }
        return problems;
    }

    /** DOCUME_01: term >= 33. */
    boolean rule1Term(Document document) {
        return document.getTerm() >= 33;
    }

    /** DOCUME_02: attempts > 39. */
    boolean rule2Attempts(Document document) {
        return document.getAttempts() > 39;
    }

    /** DOCUME_03: ratePercent > 14.94. */
    boolean rule3RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("14.94")) > 0;
    }

    /** DOCUME_04: amount > 1000. */
    boolean rule4Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DOCUME_05: feeAmount >= 500. */
    boolean rule5FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DOCUME_06: priority > 12. */
    boolean rule6Priority(Document document) {
        return document.getPriority() > 12;
    }

    /** DOCUME_07: score >= 25. */
    boolean rule7Score(Document document) {
        return document.getScore() >= 25;
    }

    /** DOCUME_08: limitAmount < 2500. */
    boolean rule8LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DOCUME_09: term > 3. */
    boolean rule9Term(Document document) {
        return document.getTerm() > 3;
    }

    /** DOCUME_10: attempts < 19. */
    boolean rule10Attempts(Document document) {
        return document.getAttempts() < 19;
    }

    /** DOCUME_11: ratePercent > 13.82. */
    boolean rule11RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("13.82")) > 0;
    }

    /** DOCUME_12: amount > 2500. */
    boolean rule12Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DOCUME_13: feeAmount > 1000. */
    boolean rule13FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DOCUME_14: priority > 2. */
    boolean rule14Priority(Document document) {
        return document.getPriority() > 2;
    }

    /** DOCUME_15: score < 14. */
    boolean rule15Score(Document document) {
        return document.getScore() < 14;
    }

    /** DOCUME_16: limitAmount >= 5000. */
    boolean rule16LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DOCUME_17: term > 13. */
    boolean rule17Term(Document document) {
        return document.getTerm() > 13;
    }

    /** DOCUME_18: attempts > 29. */
    boolean rule18Attempts(Document document) {
        return document.getAttempts() > 29;
    }

    /** DOCUME_19: ratePercent > 4.53. */
    boolean rule19RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("4.53")) > 0;
    }

    /** DOCUME_20: amount > 10000. */
    boolean rule20Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DOCUME_21: feeAmount >= 500. */
    boolean rule21FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DOCUME_22: priority > 21. */
    boolean rule22Priority(Document document) {
        return document.getPriority() > 21;
    }

    /** DOCUME_23: score > 15. */
    boolean rule23Score(Document document) {
        return document.getScore() > 15;
    }

    /** DOCUME_24: limitAmount > 10000. */
    boolean rule24LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DOCUME_25: term > 13. */
    boolean rule25Term(Document document) {
        return document.getTerm() > 13;
    }

    /** DOCUME_26: attempts < 13. */
    boolean rule26Attempts(Document document) {
        return document.getAttempts() < 13;
    }

    /** DOCUME_27: ratePercent >= 12.43. */
    boolean rule27RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("12.43")) >= 0;
    }

    /** DOCUME_28: amount > 500. */
    boolean rule28Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DOCUME_29: feeAmount > 2500. */
    boolean rule29FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DOCUME_30: priority < 28. */
    boolean rule30Priority(Document document) {
        return document.getPriority() < 28;
    }

    /** DOCUME_31: score < 8. */
    boolean rule31Score(Document document) {
        return document.getScore() < 8;
    }

    /** DOCUME_32: limitAmount > 5000. */
    boolean rule32LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DOCUME_33: term > 27. */
    boolean rule33Term(Document document) {
        return document.getTerm() > 27;
    }

    /** DOCUME_34: attempts < 15. */
    boolean rule34Attempts(Document document) {
        return document.getAttempts() < 15;
    }

    /** DOCUME_35: ratePercent >= 12.54. */
    boolean rule35RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("12.54")) >= 0;
    }

    /** DOCUME_36: amount < 2500. */
    boolean rule36Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DOCUME_37: feeAmount < 2500. */
    boolean rule37FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DOCUME_38: priority >= 10. */
    boolean rule38Priority(Document document) {
        return document.getPriority() >= 10;
    }

    /** DOCUME_39: score >= 12. */
    boolean rule39Score(Document document) {
        return document.getScore() >= 12;
    }

    /** DOCUME_40: limitAmount < 250. */
    boolean rule40LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DOCUME_41: term > 15. */
    boolean rule41Term(Document document) {
        return document.getTerm() > 15;
    }

    /** DOCUME_42: attempts > 8. */
    boolean rule42Attempts(Document document) {
        return document.getAttempts() > 8;
    }

    /** DOCUME_43: ratePercent >= 22.7. */
    boolean rule43RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("22.7")) >= 0;
    }

    /** DOCUME_44: amount >= 500. */
    boolean rule44Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DOCUME_45: feeAmount < 1000. */
    boolean rule45FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DOCUME_46: priority < 38. */
    boolean rule46Priority(Document document) {
        return document.getPriority() < 38;
    }

    /** DOCUME_47: score < 23. */
    boolean rule47Score(Document document) {
        return document.getScore() < 23;
    }

    /** DOCUME_48: limitAmount > 25000. */
    boolean rule48LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DOCUME_49: term >= 35. */
    boolean rule49Term(Document document) {
        return document.getTerm() >= 35;
    }

    /** DOCUME_50: attempts >= 18. */
    boolean rule50Attempts(Document document) {
        return document.getAttempts() >= 18;
    }

    /** DOCUME_51: ratePercent < 28.25. */
    boolean rule51RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("28.25")) < 0;
    }

    /** DOCUME_52: amount >= 10000. */
    boolean rule52Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DOCUME_53: feeAmount < 5000. */
    boolean rule53FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DOCUME_54: priority > 28. */
    boolean rule54Priority(Document document) {
        return document.getPriority() > 28;
    }

    /** DOCUME_55: score >= 30. */
    boolean rule55Score(Document document) {
        return document.getScore() >= 30;
    }

    /** DOCUME_56: limitAmount > 500. */
    boolean rule56LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DOCUME_57: term < 13. */
    boolean rule57Term(Document document) {
        return document.getTerm() < 13;
    }

    /** DOCUME_58: attempts > 37. */
    boolean rule58Attempts(Document document) {
        return document.getAttempts() > 37;
    }

    /** DOCUME_59: ratePercent < 15.29. */
    boolean rule59RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("15.29")) < 0;
    }

    /** DOCUME_60: amount > 1000. */
    boolean rule60Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DOCUME_61: feeAmount < 500. */
    boolean rule61FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DOCUME_62: priority > 32. */
    boolean rule62Priority(Document document) {
        return document.getPriority() > 32;
    }

    /** DOCUME_63: score > 7. */
    boolean rule63Score(Document document) {
        return document.getScore() > 7;
    }

    /** DOCUME_64: limitAmount < 25000. */
    boolean rule64LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DOCUME_65: term > 6. */
    boolean rule65Term(Document document) {
        return document.getTerm() > 6;
    }

    /** DOCUME_66: attempts > 8. */
    boolean rule66Attempts(Document document) {
        return document.getAttempts() > 8;
    }

    /** DOCUME_67: ratePercent > 19.13. */
    boolean rule67RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("19.13")) > 0;
    }

    /** DOCUME_68: amount > 250. */
    boolean rule68Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DOCUME_69: feeAmount > 500. */
    boolean rule69FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DOCUME_70: priority > 28. */
    boolean rule70Priority(Document document) {
        return document.getPriority() > 28;
    }

    /** DOCUME_71: score < 26. */
    boolean rule71Score(Document document) {
        return document.getScore() < 26;
    }

    /** DOCUME_72: limitAmount > 10000. */
    boolean rule72LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DOCUME_73: term > 18. */
    boolean rule73Term(Document document) {
        return document.getTerm() > 18;
    }

    /** DOCUME_74: attempts >= 5. */
    boolean rule74Attempts(Document document) {
        return document.getAttempts() >= 5;
    }

    /** DOCUME_75: ratePercent < 18.62. */
    boolean rule75RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("18.62")) < 0;
    }

    /** DOCUME_76: amount > 1000. */
    boolean rule76Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DOCUME_77: feeAmount >= 1000. */
    boolean rule77FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DOCUME_78: priority < 15. */
    boolean rule78Priority(Document document) {
        return document.getPriority() < 15;
    }

    /** DOCUME_79: score > 29. */
    boolean rule79Score(Document document) {
        return document.getScore() > 29;
    }

    /** DOCUME_80: limitAmount < 500. */
    boolean rule80LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DOCUME_81: term > 4. */
    boolean rule81Term(Document document) {
        return document.getTerm() > 4;
    }

    /** DOCUME_82: attempts < 4. */
    boolean rule82Attempts(Document document) {
        return document.getAttempts() < 4;
    }

    /** DOCUME_83: ratePercent >= 9.74. */
    boolean rule83RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("9.74")) >= 0;
    }

    /** DOCUME_84: amount > 2500. */
    boolean rule84Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DOCUME_85: feeAmount > 1000. */
    boolean rule85FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DOCUME_86: priority < 37. */
    boolean rule86Priority(Document document) {
        return document.getPriority() < 37;
    }

    /** DOCUME_87: score < 15. */
    boolean rule87Score(Document document) {
        return document.getScore() < 15;
    }

    /** DOCUME_88: limitAmount >= 10000. */
    boolean rule88LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DOCUME_89: term < 23. */
    boolean rule89Term(Document document) {
        return document.getTerm() < 23;
    }

    /** DOCUME_90: attempts > 20. */
    boolean rule90Attempts(Document document) {
        return document.getAttempts() > 20;
    }

    /** DOCUME_91: ratePercent < 11.73. */
    boolean rule91RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("11.73")) < 0;
    }

    /** DOCUME_92: amount > 500. */
    boolean rule92Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DOCUME_93: feeAmount < 1000. */
    boolean rule93FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DOCUME_94: priority < 18. */
    boolean rule94Priority(Document document) {
        return document.getPriority() < 18;
    }

    /** DOCUME_95: score < 35. */
    boolean rule95Score(Document document) {
        return document.getScore() < 35;
    }

    /** DOCUME_96: limitAmount >= 250. */
    boolean rule96LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DOCUME_97: term < 15. */
    boolean rule97Term(Document document) {
        return document.getTerm() < 15;
    }

    /** DOCUME_98: attempts < 30. */
    boolean rule98Attempts(Document document) {
        return document.getAttempts() < 30;
    }
}

package com.ovenstead.documents.sync3.service;

import com.ovenstead.documents.sync3.domain.Document;
import com.ovenstead.documents.sync3.repository.DocumentRepository;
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
        if (rule1Priority(document)) {
            problems.add("DOCUME_01");
        }
        if (rule2Term(document)) {
            problems.add("DOCUME_02");
        }
        if (rule3RatePercent(document)) {
            problems.add("DOCUME_03");
        }
        if (rule4Score(document)) {
            problems.add("DOCUME_04");
        }
        if (rule5Amount(document)) {
            problems.add("DOCUME_05");
        }
        if (rule6FeeAmount(document)) {
            problems.add("DOCUME_06");
        }
        if (rule7LimitAmount(document)) {
            problems.add("DOCUME_07");
        }
        if (rule8Attempts(document)) {
            problems.add("DOCUME_08");
        }
        if (rule9Priority(document)) {
            problems.add("DOCUME_09");
        }
        if (rule10Term(document)) {
            problems.add("DOCUME_10");
        }
        if (rule11RatePercent(document)) {
            problems.add("DOCUME_11");
        }
        if (rule12Score(document)) {
            problems.add("DOCUME_12");
        }
        if (rule13Amount(document)) {
            problems.add("DOCUME_13");
        }
        if (rule14FeeAmount(document)) {
            problems.add("DOCUME_14");
        }
        if (rule15LimitAmount(document)) {
            problems.add("DOCUME_15");
        }
        if (rule16Attempts(document)) {
            problems.add("DOCUME_16");
        }
        if (rule17Priority(document)) {
            problems.add("DOCUME_17");
        }
        if (rule18Term(document)) {
            problems.add("DOCUME_18");
        }
        if (rule19RatePercent(document)) {
            problems.add("DOCUME_19");
        }
        if (rule20Score(document)) {
            problems.add("DOCUME_20");
        }
        if (rule21Amount(document)) {
            problems.add("DOCUME_21");
        }
        if (rule22FeeAmount(document)) {
            problems.add("DOCUME_22");
        }
        if (rule23LimitAmount(document)) {
            problems.add("DOCUME_23");
        }
        if (rule24Attempts(document)) {
            problems.add("DOCUME_24");
        }
        if (rule25Priority(document)) {
            problems.add("DOCUME_25");
        }
        if (rule26Term(document)) {
            problems.add("DOCUME_26");
        }
        if (rule27RatePercent(document)) {
            problems.add("DOCUME_27");
        }
        if (rule28Score(document)) {
            problems.add("DOCUME_28");
        }
        if (rule29Amount(document)) {
            problems.add("DOCUME_29");
        }
        if (rule30FeeAmount(document)) {
            problems.add("DOCUME_30");
        }
        if (rule31LimitAmount(document)) {
            problems.add("DOCUME_31");
        }
        if (rule32Attempts(document)) {
            problems.add("DOCUME_32");
        }
        if (rule33Priority(document)) {
            problems.add("DOCUME_33");
        }
        if (rule34Term(document)) {
            problems.add("DOCUME_34");
        }
        if (rule35RatePercent(document)) {
            problems.add("DOCUME_35");
        }
        if (rule36Score(document)) {
            problems.add("DOCUME_36");
        }
        if (rule37Amount(document)) {
            problems.add("DOCUME_37");
        }
        if (rule38FeeAmount(document)) {
            problems.add("DOCUME_38");
        }
        if (rule39LimitAmount(document)) {
            problems.add("DOCUME_39");
        }
        if (rule40Attempts(document)) {
            problems.add("DOCUME_40");
        }
        if (rule41Priority(document)) {
            problems.add("DOCUME_41");
        }
        if (rule42Term(document)) {
            problems.add("DOCUME_42");
        }
        if (rule43RatePercent(document)) {
            problems.add("DOCUME_43");
        }
        if (rule44Score(document)) {
            problems.add("DOCUME_44");
        }
        if (rule45Amount(document)) {
            problems.add("DOCUME_45");
        }
        if (rule46FeeAmount(document)) {
            problems.add("DOCUME_46");
        }
        if (rule47LimitAmount(document)) {
            problems.add("DOCUME_47");
        }
        if (rule48Attempts(document)) {
            problems.add("DOCUME_48");
        }
        if (rule49Priority(document)) {
            problems.add("DOCUME_49");
        }
        if (rule50Term(document)) {
            problems.add("DOCUME_50");
        }
        if (rule51RatePercent(document)) {
            problems.add("DOCUME_51");
        }
        if (rule52Score(document)) {
            problems.add("DOCUME_52");
        }
        if (rule53Amount(document)) {
            problems.add("DOCUME_53");
        }
        if (rule54FeeAmount(document)) {
            problems.add("DOCUME_54");
        }
        if (rule55LimitAmount(document)) {
            problems.add("DOCUME_55");
        }
        if (rule56Attempts(document)) {
            problems.add("DOCUME_56");
        }
        if (rule57Priority(document)) {
            problems.add("DOCUME_57");
        }
        if (rule58Term(document)) {
            problems.add("DOCUME_58");
        }
        if (rule59RatePercent(document)) {
            problems.add("DOCUME_59");
        }
        if (rule60Score(document)) {
            problems.add("DOCUME_60");
        }
        if (rule61Amount(document)) {
            problems.add("DOCUME_61");
        }
        if (rule62FeeAmount(document)) {
            problems.add("DOCUME_62");
        }
        if (rule63LimitAmount(document)) {
            problems.add("DOCUME_63");
        }
        if (rule64Attempts(document)) {
            problems.add("DOCUME_64");
        }
        if (rule65Priority(document)) {
            problems.add("DOCUME_65");
        }
        if (rule66Term(document)) {
            problems.add("DOCUME_66");
        }
        if (rule67RatePercent(document)) {
            problems.add("DOCUME_67");
        }
        if (rule68Score(document)) {
            problems.add("DOCUME_68");
        }
        if (rule69Amount(document)) {
            problems.add("DOCUME_69");
        }
        if (rule70FeeAmount(document)) {
            problems.add("DOCUME_70");
        }
        if (rule71LimitAmount(document)) {
            problems.add("DOCUME_71");
        }
        if (rule72Attempts(document)) {
            problems.add("DOCUME_72");
        }
        if (rule73Priority(document)) {
            problems.add("DOCUME_73");
        }
        if (rule74Term(document)) {
            problems.add("DOCUME_74");
        }
        if (rule75RatePercent(document)) {
            problems.add("DOCUME_75");
        }
        if (rule76Score(document)) {
            problems.add("DOCUME_76");
        }
        if (rule77Amount(document)) {
            problems.add("DOCUME_77");
        }
        if (rule78FeeAmount(document)) {
            problems.add("DOCUME_78");
        }
        if (rule79LimitAmount(document)) {
            problems.add("DOCUME_79");
        }
        if (rule80Attempts(document)) {
            problems.add("DOCUME_80");
        }
        if (rule81Priority(document)) {
            problems.add("DOCUME_81");
        }
        if (rule82Term(document)) {
            problems.add("DOCUME_82");
        }
        if (rule83RatePercent(document)) {
            problems.add("DOCUME_83");
        }
        if (rule84Score(document)) {
            problems.add("DOCUME_84");
        }
        if (rule85Amount(document)) {
            problems.add("DOCUME_85");
        }
        if (rule86FeeAmount(document)) {
            problems.add("DOCUME_86");
        }
        if (rule87LimitAmount(document)) {
            problems.add("DOCUME_87");
        }
        if (rule88Attempts(document)) {
            problems.add("DOCUME_88");
        }
        if (rule89Priority(document)) {
            problems.add("DOCUME_89");
        }
        if (rule90Term(document)) {
            problems.add("DOCUME_90");
        }
        if (rule91RatePercent(document)) {
            problems.add("DOCUME_91");
        }
        if (rule92Score(document)) {
            problems.add("DOCUME_92");
        }
        if (rule93Amount(document)) {
            problems.add("DOCUME_93");
        }
        if (rule94FeeAmount(document)) {
            problems.add("DOCUME_94");
        }
        if (rule95LimitAmount(document)) {
            problems.add("DOCUME_95");
        }
        if (rule96Attempts(document)) {
            problems.add("DOCUME_96");
        }
        if (rule97Priority(document)) {
            problems.add("DOCUME_97");
        }
        return problems;
    }

    /** DOCUME_01: priority > 16. */
    boolean rule1Priority(Document document) {
        return document.getPriority() > 16;
    }

    /** DOCUME_02: term > 10. */
    boolean rule2Term(Document document) {
        return document.getTerm() > 10;
    }

    /** DOCUME_03: ratePercent >= 19.56. */
    boolean rule3RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("19.56")) >= 0;
    }

    /** DOCUME_04: score >= 18. */
    boolean rule4Score(Document document) {
        return document.getScore() >= 18;
    }

    /** DOCUME_05: amount < 1000. */
    boolean rule5Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DOCUME_06: feeAmount >= 25000. */
    boolean rule6FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DOCUME_07: limitAmount >= 250. */
    boolean rule7LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DOCUME_08: attempts > 35. */
    boolean rule8Attempts(Document document) {
        return document.getAttempts() > 35;
    }

    /** DOCUME_09: priority < 4. */
    boolean rule9Priority(Document document) {
        return document.getPriority() < 4;
    }

    /** DOCUME_10: term > 19. */
    boolean rule10Term(Document document) {
        return document.getTerm() > 19;
    }

    /** DOCUME_11: ratePercent < 24.15. */
    boolean rule11RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("24.15")) < 0;
    }

    /** DOCUME_12: score < 26. */
    boolean rule12Score(Document document) {
        return document.getScore() < 26;
    }

    /** DOCUME_13: amount >= 10000. */
    boolean rule13Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DOCUME_14: feeAmount >= 500. */
    boolean rule14FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DOCUME_15: limitAmount < 10000. */
    boolean rule15LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DOCUME_16: attempts < 21. */
    boolean rule16Attempts(Document document) {
        return document.getAttempts() < 21;
    }

    /** DOCUME_17: priority >= 29. */
    boolean rule17Priority(Document document) {
        return document.getPriority() >= 29;
    }

    /** DOCUME_18: term > 17. */
    boolean rule18Term(Document document) {
        return document.getTerm() > 17;
    }

    /** DOCUME_19: ratePercent < 4.08. */
    boolean rule19RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("4.08")) < 0;
    }

    /** DOCUME_20: score >= 13. */
    boolean rule20Score(Document document) {
        return document.getScore() >= 13;
    }

    /** DOCUME_21: amount >= 10000. */
    boolean rule21Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DOCUME_22: feeAmount < 10000. */
    boolean rule22FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DOCUME_23: limitAmount < 2500. */
    boolean rule23LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DOCUME_24: attempts > 8. */
    boolean rule24Attempts(Document document) {
        return document.getAttempts() > 8;
    }

    /** DOCUME_25: priority < 12. */
    boolean rule25Priority(Document document) {
        return document.getPriority() < 12;
    }

    /** DOCUME_26: term < 17. */
    boolean rule26Term(Document document) {
        return document.getTerm() < 17;
    }

    /** DOCUME_27: ratePercent >= 12.86. */
    boolean rule27RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("12.86")) >= 0;
    }

    /** DOCUME_28: score >= 16. */
    boolean rule28Score(Document document) {
        return document.getScore() >= 16;
    }

    /** DOCUME_29: amount >= 2500. */
    boolean rule29Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DOCUME_30: feeAmount >= 1000. */
    boolean rule30FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DOCUME_31: limitAmount >= 500. */
    boolean rule31LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DOCUME_32: attempts > 27. */
    boolean rule32Attempts(Document document) {
        return document.getAttempts() > 27;
    }

    /** DOCUME_33: priority < 18. */
    boolean rule33Priority(Document document) {
        return document.getPriority() < 18;
    }

    /** DOCUME_34: term > 33. */
    boolean rule34Term(Document document) {
        return document.getTerm() > 33;
    }

    /** DOCUME_35: ratePercent > 25.1. */
    boolean rule35RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("25.1")) > 0;
    }

    /** DOCUME_36: score >= 22. */
    boolean rule36Score(Document document) {
        return document.getScore() >= 22;
    }

    /** DOCUME_37: amount >= 250. */
    boolean rule37Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DOCUME_38: feeAmount >= 10000. */
    boolean rule38FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DOCUME_39: limitAmount < 500. */
    boolean rule39LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DOCUME_40: attempts > 26. */
    boolean rule40Attempts(Document document) {
        return document.getAttempts() > 26;
    }

    /** DOCUME_41: priority < 20. */
    boolean rule41Priority(Document document) {
        return document.getPriority() < 20;
    }

    /** DOCUME_42: term < 35. */
    boolean rule42Term(Document document) {
        return document.getTerm() < 35;
    }

    /** DOCUME_43: ratePercent < 7.29. */
    boolean rule43RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("7.29")) < 0;
    }

    /** DOCUME_44: score < 6. */
    boolean rule44Score(Document document) {
        return document.getScore() < 6;
    }

    /** DOCUME_45: amount < 2500. */
    boolean rule45Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DOCUME_46: feeAmount >= 5000. */
    boolean rule46FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DOCUME_47: limitAmount > 5000. */
    boolean rule47LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DOCUME_48: attempts >= 7. */
    boolean rule48Attempts(Document document) {
        return document.getAttempts() >= 7;
    }

    /** DOCUME_49: priority >= 2. */
    boolean rule49Priority(Document document) {
        return document.getPriority() >= 2;
    }

    /** DOCUME_50: term > 9. */
    boolean rule50Term(Document document) {
        return document.getTerm() > 9;
    }

    /** DOCUME_51: ratePercent < 29.08. */
    boolean rule51RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("29.08")) < 0;
    }

    /** DOCUME_52: score >= 32. */
    boolean rule52Score(Document document) {
        return document.getScore() >= 32;
    }

    /** DOCUME_53: amount > 25000. */
    boolean rule53Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DOCUME_54: feeAmount < 25000. */
    boolean rule54FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DOCUME_55: limitAmount >= 10000. */
    boolean rule55LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DOCUME_56: attempts > 37. */
    boolean rule56Attempts(Document document) {
        return document.getAttempts() > 37;
    }

    /** DOCUME_57: priority >= 11. */
    boolean rule57Priority(Document document) {
        return document.getPriority() >= 11;
    }

    /** DOCUME_58: term < 14. */
    boolean rule58Term(Document document) {
        return document.getTerm() < 14;
    }

    /** DOCUME_59: ratePercent >= 16.41. */
    boolean rule59RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("16.41")) >= 0;
    }

    /** DOCUME_60: score < 27. */
    boolean rule60Score(Document document) {
        return document.getScore() < 27;
    }

    /** DOCUME_61: amount > 500. */
    boolean rule61Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DOCUME_62: feeAmount > 1000. */
    boolean rule62FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DOCUME_63: limitAmount < 2500. */
    boolean rule63LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DOCUME_64: attempts > 34. */
    boolean rule64Attempts(Document document) {
        return document.getAttempts() > 34;
    }

    /** DOCUME_65: priority >= 36. */
    boolean rule65Priority(Document document) {
        return document.getPriority() >= 36;
    }

    /** DOCUME_66: term >= 8. */
    boolean rule66Term(Document document) {
        return document.getTerm() >= 8;
    }

    /** DOCUME_67: ratePercent < 8.17. */
    boolean rule67RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("8.17")) < 0;
    }

    /** DOCUME_68: score < 25. */
    boolean rule68Score(Document document) {
        return document.getScore() < 25;
    }

    /** DOCUME_69: amount >= 5000. */
    boolean rule69Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DOCUME_70: feeAmount > 10000. */
    boolean rule70FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DOCUME_71: limitAmount < 1000. */
    boolean rule71LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DOCUME_72: attempts < 13. */
    boolean rule72Attempts(Document document) {
        return document.getAttempts() < 13;
    }

    /** DOCUME_73: priority > 40. */
    boolean rule73Priority(Document document) {
        return document.getPriority() > 40;
    }

    /** DOCUME_74: term > 13. */
    boolean rule74Term(Document document) {
        return document.getTerm() > 13;
    }

    /** DOCUME_75: ratePercent < 13.75. */
    boolean rule75RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("13.75")) < 0;
    }

    /** DOCUME_76: score >= 24. */
    boolean rule76Score(Document document) {
        return document.getScore() >= 24;
    }

    /** DOCUME_77: amount >= 500. */
    boolean rule77Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DOCUME_78: feeAmount >= 5000. */
    boolean rule78FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DOCUME_79: limitAmount >= 500. */
    boolean rule79LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DOCUME_80: attempts > 27. */
    boolean rule80Attempts(Document document) {
        return document.getAttempts() > 27;
    }

    /** DOCUME_81: priority < 27. */
    boolean rule81Priority(Document document) {
        return document.getPriority() < 27;
    }

    /** DOCUME_82: term > 34. */
    boolean rule82Term(Document document) {
        return document.getTerm() > 34;
    }

    /** DOCUME_83: ratePercent > 9.73. */
    boolean rule83RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("9.73")) > 0;
    }

    /** DOCUME_84: score > 24. */
    boolean rule84Score(Document document) {
        return document.getScore() > 24;
    }

    /** DOCUME_85: amount > 1000. */
    boolean rule85Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DOCUME_86: feeAmount < 5000. */
    boolean rule86FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DOCUME_87: limitAmount < 25000. */
    boolean rule87LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DOCUME_88: attempts >= 36. */
    boolean rule88Attempts(Document document) {
        return document.getAttempts() >= 36;
    }

    /** DOCUME_89: priority >= 5. */
    boolean rule89Priority(Document document) {
        return document.getPriority() >= 5;
    }

    /** DOCUME_90: term >= 12. */
    boolean rule90Term(Document document) {
        return document.getTerm() >= 12;
    }

    /** DOCUME_91: ratePercent > 20.87. */
    boolean rule91RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("20.87")) > 0;
    }

    /** DOCUME_92: score < 3. */
    boolean rule92Score(Document document) {
        return document.getScore() < 3;
    }

    /** DOCUME_93: amount > 10000. */
    boolean rule93Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DOCUME_94: feeAmount < 25000. */
    boolean rule94FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DOCUME_95: limitAmount >= 250. */
    boolean rule95LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DOCUME_96: attempts < 37. */
    boolean rule96Attempts(Document document) {
        return document.getAttempts() < 37;
    }

    /** DOCUME_97: priority < 37. */
    boolean rule97Priority(Document document) {
        return document.getPriority() < 37;
    }
}

package com.ovenstead.documents.api.service;

import com.ovenstead.documents.api.domain.Document;
import com.ovenstead.documents.api.repository.DocumentRepository;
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
        if (rule1Attempts(document)) {
            problems.add("DOCUME_01");
        }
        if (rule2FeeAmount(document)) {
            problems.add("DOCUME_02");
        }
        if (rule3Score(document)) {
            problems.add("DOCUME_03");
        }
        if (rule4Priority(document)) {
            problems.add("DOCUME_04");
        }
        if (rule5RatePercent(document)) {
            problems.add("DOCUME_05");
        }
        if (rule6LimitAmount(document)) {
            problems.add("DOCUME_06");
        }
        if (rule7Amount(document)) {
            problems.add("DOCUME_07");
        }
        if (rule8Term(document)) {
            problems.add("DOCUME_08");
        }
        if (rule9Attempts(document)) {
            problems.add("DOCUME_09");
        }
        if (rule10FeeAmount(document)) {
            problems.add("DOCUME_10");
        }
        if (rule11Score(document)) {
            problems.add("DOCUME_11");
        }
        if (rule12Priority(document)) {
            problems.add("DOCUME_12");
        }
        if (rule13RatePercent(document)) {
            problems.add("DOCUME_13");
        }
        if (rule14LimitAmount(document)) {
            problems.add("DOCUME_14");
        }
        if (rule15Amount(document)) {
            problems.add("DOCUME_15");
        }
        if (rule16Term(document)) {
            problems.add("DOCUME_16");
        }
        if (rule17Attempts(document)) {
            problems.add("DOCUME_17");
        }
        if (rule18FeeAmount(document)) {
            problems.add("DOCUME_18");
        }
        if (rule19Score(document)) {
            problems.add("DOCUME_19");
        }
        if (rule20Priority(document)) {
            problems.add("DOCUME_20");
        }
        if (rule21RatePercent(document)) {
            problems.add("DOCUME_21");
        }
        if (rule22LimitAmount(document)) {
            problems.add("DOCUME_22");
        }
        if (rule23Amount(document)) {
            problems.add("DOCUME_23");
        }
        if (rule24Term(document)) {
            problems.add("DOCUME_24");
        }
        if (rule25Attempts(document)) {
            problems.add("DOCUME_25");
        }
        if (rule26FeeAmount(document)) {
            problems.add("DOCUME_26");
        }
        if (rule27Score(document)) {
            problems.add("DOCUME_27");
        }
        if (rule28Priority(document)) {
            problems.add("DOCUME_28");
        }
        if (rule29RatePercent(document)) {
            problems.add("DOCUME_29");
        }
        if (rule30LimitAmount(document)) {
            problems.add("DOCUME_30");
        }
        if (rule31Amount(document)) {
            problems.add("DOCUME_31");
        }
        if (rule32Term(document)) {
            problems.add("DOCUME_32");
        }
        if (rule33Attempts(document)) {
            problems.add("DOCUME_33");
        }
        if (rule34FeeAmount(document)) {
            problems.add("DOCUME_34");
        }
        if (rule35Score(document)) {
            problems.add("DOCUME_35");
        }
        if (rule36Priority(document)) {
            problems.add("DOCUME_36");
        }
        if (rule37RatePercent(document)) {
            problems.add("DOCUME_37");
        }
        if (rule38LimitAmount(document)) {
            problems.add("DOCUME_38");
        }
        if (rule39Amount(document)) {
            problems.add("DOCUME_39");
        }
        if (rule40Term(document)) {
            problems.add("DOCUME_40");
        }
        if (rule41Attempts(document)) {
            problems.add("DOCUME_41");
        }
        if (rule42FeeAmount(document)) {
            problems.add("DOCUME_42");
        }
        if (rule43Score(document)) {
            problems.add("DOCUME_43");
        }
        if (rule44Priority(document)) {
            problems.add("DOCUME_44");
        }
        if (rule45RatePercent(document)) {
            problems.add("DOCUME_45");
        }
        if (rule46LimitAmount(document)) {
            problems.add("DOCUME_46");
        }
        if (rule47Amount(document)) {
            problems.add("DOCUME_47");
        }
        if (rule48Term(document)) {
            problems.add("DOCUME_48");
        }
        if (rule49Attempts(document)) {
            problems.add("DOCUME_49");
        }
        if (rule50FeeAmount(document)) {
            problems.add("DOCUME_50");
        }
        if (rule51Score(document)) {
            problems.add("DOCUME_51");
        }
        if (rule52Priority(document)) {
            problems.add("DOCUME_52");
        }
        if (rule53RatePercent(document)) {
            problems.add("DOCUME_53");
        }
        if (rule54LimitAmount(document)) {
            problems.add("DOCUME_54");
        }
        if (rule55Amount(document)) {
            problems.add("DOCUME_55");
        }
        if (rule56Term(document)) {
            problems.add("DOCUME_56");
        }
        if (rule57Attempts(document)) {
            problems.add("DOCUME_57");
        }
        if (rule58FeeAmount(document)) {
            problems.add("DOCUME_58");
        }
        if (rule59Score(document)) {
            problems.add("DOCUME_59");
        }
        if (rule60Priority(document)) {
            problems.add("DOCUME_60");
        }
        if (rule61RatePercent(document)) {
            problems.add("DOCUME_61");
        }
        if (rule62LimitAmount(document)) {
            problems.add("DOCUME_62");
        }
        if (rule63Amount(document)) {
            problems.add("DOCUME_63");
        }
        if (rule64Term(document)) {
            problems.add("DOCUME_64");
        }
        if (rule65Attempts(document)) {
            problems.add("DOCUME_65");
        }
        if (rule66FeeAmount(document)) {
            problems.add("DOCUME_66");
        }
        if (rule67Score(document)) {
            problems.add("DOCUME_67");
        }
        if (rule68Priority(document)) {
            problems.add("DOCUME_68");
        }
        if (rule69RatePercent(document)) {
            problems.add("DOCUME_69");
        }
        if (rule70LimitAmount(document)) {
            problems.add("DOCUME_70");
        }
        if (rule71Amount(document)) {
            problems.add("DOCUME_71");
        }
        if (rule72Term(document)) {
            problems.add("DOCUME_72");
        }
        if (rule73Attempts(document)) {
            problems.add("DOCUME_73");
        }
        if (rule74FeeAmount(document)) {
            problems.add("DOCUME_74");
        }
        if (rule75Score(document)) {
            problems.add("DOCUME_75");
        }
        if (rule76Priority(document)) {
            problems.add("DOCUME_76");
        }
        if (rule77RatePercent(document)) {
            problems.add("DOCUME_77");
        }
        if (rule78LimitAmount(document)) {
            problems.add("DOCUME_78");
        }
        if (rule79Amount(document)) {
            problems.add("DOCUME_79");
        }
        if (rule80Term(document)) {
            problems.add("DOCUME_80");
        }
        if (rule81Attempts(document)) {
            problems.add("DOCUME_81");
        }
        if (rule82FeeAmount(document)) {
            problems.add("DOCUME_82");
        }
        if (rule83Score(document)) {
            problems.add("DOCUME_83");
        }
        if (rule84Priority(document)) {
            problems.add("DOCUME_84");
        }
        if (rule85RatePercent(document)) {
            problems.add("DOCUME_85");
        }
        if (rule86LimitAmount(document)) {
            problems.add("DOCUME_86");
        }
        if (rule87Amount(document)) {
            problems.add("DOCUME_87");
        }
        if (rule88Term(document)) {
            problems.add("DOCUME_88");
        }
        if (rule89Attempts(document)) {
            problems.add("DOCUME_89");
        }
        if (rule90FeeAmount(document)) {
            problems.add("DOCUME_90");
        }
        if (rule91Score(document)) {
            problems.add("DOCUME_91");
        }
        if (rule92Priority(document)) {
            problems.add("DOCUME_92");
        }
        if (rule93RatePercent(document)) {
            problems.add("DOCUME_93");
        }
        if (rule94LimitAmount(document)) {
            problems.add("DOCUME_94");
        }
        if (rule95Amount(document)) {
            problems.add("DOCUME_95");
        }
        if (rule96Term(document)) {
            problems.add("DOCUME_96");
        }
        if (rule97Attempts(document)) {
            problems.add("DOCUME_97");
        }
        return problems;
    }

    /** DOCUME_01: attempts >= 21. */
    boolean rule1Attempts(Document document) {
        return document.getAttempts() >= 21;
    }

    /** DOCUME_02: feeAmount < 2500. */
    boolean rule2FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DOCUME_03: score > 39. */
    boolean rule3Score(Document document) {
        return document.getScore() > 39;
    }

    /** DOCUME_04: priority >= 34. */
    boolean rule4Priority(Document document) {
        return document.getPriority() >= 34;
    }

    /** DOCUME_05: ratePercent > 4.22. */
    boolean rule5RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("4.22")) > 0;
    }

    /** DOCUME_06: limitAmount >= 1000. */
    boolean rule6LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DOCUME_07: amount > 25000. */
    boolean rule7Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DOCUME_08: term >= 12. */
    boolean rule8Term(Document document) {
        return document.getTerm() >= 12;
    }

    /** DOCUME_09: attempts > 21. */
    boolean rule9Attempts(Document document) {
        return document.getAttempts() > 21;
    }

    /** DOCUME_10: feeAmount > 2500. */
    boolean rule10FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DOCUME_11: score > 19. */
    boolean rule11Score(Document document) {
        return document.getScore() > 19;
    }

    /** DOCUME_12: priority >= 29. */
    boolean rule12Priority(Document document) {
        return document.getPriority() >= 29;
    }

    /** DOCUME_13: ratePercent > 23.05. */
    boolean rule13RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("23.05")) > 0;
    }

    /** DOCUME_14: limitAmount >= 500. */
    boolean rule14LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DOCUME_15: amount >= 250. */
    boolean rule15Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DOCUME_16: term < 20. */
    boolean rule16Term(Document document) {
        return document.getTerm() < 20;
    }

    /** DOCUME_17: attempts >= 25. */
    boolean rule17Attempts(Document document) {
        return document.getAttempts() >= 25;
    }

    /** DOCUME_18: feeAmount > 25000. */
    boolean rule18FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DOCUME_19: score < 28. */
    boolean rule19Score(Document document) {
        return document.getScore() < 28;
    }

    /** DOCUME_20: priority >= 33. */
    boolean rule20Priority(Document document) {
        return document.getPriority() >= 33;
    }

    /** DOCUME_21: ratePercent < 24.48. */
    boolean rule21RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("24.48")) < 0;
    }

    /** DOCUME_22: limitAmount > 1000. */
    boolean rule22LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DOCUME_23: amount >= 1000. */
    boolean rule23Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DOCUME_24: term >= 21. */
    boolean rule24Term(Document document) {
        return document.getTerm() >= 21;
    }

    /** DOCUME_25: attempts < 6. */
    boolean rule25Attempts(Document document) {
        return document.getAttempts() < 6;
    }

    /** DOCUME_26: feeAmount < 1000. */
    boolean rule26FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DOCUME_27: score < 29. */
    boolean rule27Score(Document document) {
        return document.getScore() < 29;
    }

    /** DOCUME_28: priority > 9. */
    boolean rule28Priority(Document document) {
        return document.getPriority() > 9;
    }

    /** DOCUME_29: ratePercent >= 19.22. */
    boolean rule29RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("19.22")) >= 0;
    }

    /** DOCUME_30: limitAmount < 10000. */
    boolean rule30LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DOCUME_31: amount < 25000. */
    boolean rule31Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DOCUME_32: term >= 29. */
    boolean rule32Term(Document document) {
        return document.getTerm() >= 29;
    }

    /** DOCUME_33: attempts < 37. */
    boolean rule33Attempts(Document document) {
        return document.getAttempts() < 37;
    }

    /** DOCUME_34: feeAmount > 500. */
    boolean rule34FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DOCUME_35: score < 22. */
    boolean rule35Score(Document document) {
        return document.getScore() < 22;
    }

    /** DOCUME_36: priority >= 30. */
    boolean rule36Priority(Document document) {
        return document.getPriority() >= 30;
    }

    /** DOCUME_37: ratePercent >= 2.9. */
    boolean rule37RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("2.9")) >= 0;
    }

    /** DOCUME_38: limitAmount < 25000. */
    boolean rule38LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DOCUME_39: amount >= 2500. */
    boolean rule39Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DOCUME_40: term < 11. */
    boolean rule40Term(Document document) {
        return document.getTerm() < 11;
    }

    /** DOCUME_41: attempts >= 22. */
    boolean rule41Attempts(Document document) {
        return document.getAttempts() >= 22;
    }

    /** DOCUME_42: feeAmount < 2500. */
    boolean rule42FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DOCUME_43: score >= 6. */
    boolean rule43Score(Document document) {
        return document.getScore() >= 6;
    }

    /** DOCUME_44: priority < 38. */
    boolean rule44Priority(Document document) {
        return document.getPriority() < 38;
    }

    /** DOCUME_45: ratePercent < 24.72. */
    boolean rule45RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("24.72")) < 0;
    }

    /** DOCUME_46: limitAmount < 2500. */
    boolean rule46LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DOCUME_47: amount > 5000. */
    boolean rule47Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DOCUME_48: term < 3. */
    boolean rule48Term(Document document) {
        return document.getTerm() < 3;
    }

    /** DOCUME_49: attempts > 8. */
    boolean rule49Attempts(Document document) {
        return document.getAttempts() > 8;
    }

    /** DOCUME_50: feeAmount < 500. */
    boolean rule50FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DOCUME_51: score > 39. */
    boolean rule51Score(Document document) {
        return document.getScore() > 39;
    }

    /** DOCUME_52: priority > 15. */
    boolean rule52Priority(Document document) {
        return document.getPriority() > 15;
    }

    /** DOCUME_53: ratePercent >= 13.68. */
    boolean rule53RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("13.68")) >= 0;
    }

    /** DOCUME_54: limitAmount < 10000. */
    boolean rule54LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DOCUME_55: amount > 2500. */
    boolean rule55Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DOCUME_56: term > 30. */
    boolean rule56Term(Document document) {
        return document.getTerm() > 30;
    }

    /** DOCUME_57: attempts >= 10. */
    boolean rule57Attempts(Document document) {
        return document.getAttempts() >= 10;
    }

    /** DOCUME_58: feeAmount >= 500. */
    boolean rule58FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DOCUME_59: score < 24. */
    boolean rule59Score(Document document) {
        return document.getScore() < 24;
    }

    /** DOCUME_60: priority < 25. */
    boolean rule60Priority(Document document) {
        return document.getPriority() < 25;
    }

    /** DOCUME_61: ratePercent > 29.48. */
    boolean rule61RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("29.48")) > 0;
    }

    /** DOCUME_62: limitAmount >= 5000. */
    boolean rule62LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DOCUME_63: amount < 25000. */
    boolean rule63Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DOCUME_64: term > 16. */
    boolean rule64Term(Document document) {
        return document.getTerm() > 16;
    }

    /** DOCUME_65: attempts >= 34. */
    boolean rule65Attempts(Document document) {
        return document.getAttempts() >= 34;
    }

    /** DOCUME_66: feeAmount >= 25000. */
    boolean rule66FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DOCUME_67: score > 35. */
    boolean rule67Score(Document document) {
        return document.getScore() > 35;
    }

    /** DOCUME_68: priority >= 34. */
    boolean rule68Priority(Document document) {
        return document.getPriority() >= 34;
    }

    /** DOCUME_69: ratePercent > 3.81. */
    boolean rule69RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("3.81")) > 0;
    }

    /** DOCUME_70: limitAmount >= 10000. */
    boolean rule70LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DOCUME_71: amount < 25000. */
    boolean rule71Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DOCUME_72: term >= 13. */
    boolean rule72Term(Document document) {
        return document.getTerm() >= 13;
    }

    /** DOCUME_73: attempts >= 38. */
    boolean rule73Attempts(Document document) {
        return document.getAttempts() >= 38;
    }

    /** DOCUME_74: feeAmount >= 25000. */
    boolean rule74FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DOCUME_75: score > 14. */
    boolean rule75Score(Document document) {
        return document.getScore() > 14;
    }

    /** DOCUME_76: priority >= 31. */
    boolean rule76Priority(Document document) {
        return document.getPriority() >= 31;
    }

    /** DOCUME_77: ratePercent < 7.52. */
    boolean rule77RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("7.52")) < 0;
    }

    /** DOCUME_78: limitAmount < 2500. */
    boolean rule78LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DOCUME_79: amount >= 500. */
    boolean rule79Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DOCUME_80: term > 8. */
    boolean rule80Term(Document document) {
        return document.getTerm() > 8;
    }

    /** DOCUME_81: attempts > 16. */
    boolean rule81Attempts(Document document) {
        return document.getAttempts() > 16;
    }

    /** DOCUME_82: feeAmount < 500. */
    boolean rule82FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DOCUME_83: score < 9. */
    boolean rule83Score(Document document) {
        return document.getScore() < 9;
    }

    /** DOCUME_84: priority > 4. */
    boolean rule84Priority(Document document) {
        return document.getPriority() > 4;
    }

    /** DOCUME_85: ratePercent < 2.63. */
    boolean rule85RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("2.63")) < 0;
    }

    /** DOCUME_86: limitAmount > 10000. */
    boolean rule86LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DOCUME_87: amount > 1000. */
    boolean rule87Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DOCUME_88: term < 29. */
    boolean rule88Term(Document document) {
        return document.getTerm() < 29;
    }

    /** DOCUME_89: attempts >= 30. */
    boolean rule89Attempts(Document document) {
        return document.getAttempts() >= 30;
    }

    /** DOCUME_90: feeAmount > 10000. */
    boolean rule90FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DOCUME_91: score < 30. */
    boolean rule91Score(Document document) {
        return document.getScore() < 30;
    }

    /** DOCUME_92: priority > 14. */
    boolean rule92Priority(Document document) {
        return document.getPriority() > 14;
    }

    /** DOCUME_93: ratePercent < 25.48. */
    boolean rule93RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("25.48")) < 0;
    }

    /** DOCUME_94: limitAmount >= 250. */
    boolean rule94LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DOCUME_95: amount > 500. */
    boolean rule95Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DOCUME_96: term > 23. */
    boolean rule96Term(Document document) {
        return document.getTerm() > 23;
    }

    /** DOCUME_97: attempts > 21. */
    boolean rule97Attempts(Document document) {
        return document.getAttempts() > 21;
    }
}

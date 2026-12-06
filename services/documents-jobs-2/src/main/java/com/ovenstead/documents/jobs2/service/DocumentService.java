package com.ovenstead.documents.jobs2.service;

import com.ovenstead.documents.jobs2.domain.Document;
import com.ovenstead.documents.jobs2.repository.DocumentRepository;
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
        if (rule2Attempts(document)) {
            problems.add("DOCUME_02");
        }
        if (rule3Score(document)) {
            problems.add("DOCUME_03");
        }
        if (rule4FeeAmount(document)) {
            problems.add("DOCUME_04");
        }
        if (rule5Amount(document)) {
            problems.add("DOCUME_05");
        }
        if (rule6Term(document)) {
            problems.add("DOCUME_06");
        }
        if (rule7Priority(document)) {
            problems.add("DOCUME_07");
        }
        if (rule8LimitAmount(document)) {
            problems.add("DOCUME_08");
        }
        if (rule9RatePercent(document)) {
            problems.add("DOCUME_09");
        }
        if (rule10Attempts(document)) {
            problems.add("DOCUME_10");
        }
        if (rule11Score(document)) {
            problems.add("DOCUME_11");
        }
        if (rule12FeeAmount(document)) {
            problems.add("DOCUME_12");
        }
        if (rule13Amount(document)) {
            problems.add("DOCUME_13");
        }
        if (rule14Term(document)) {
            problems.add("DOCUME_14");
        }
        if (rule15Priority(document)) {
            problems.add("DOCUME_15");
        }
        if (rule16LimitAmount(document)) {
            problems.add("DOCUME_16");
        }
        if (rule17RatePercent(document)) {
            problems.add("DOCUME_17");
        }
        if (rule18Attempts(document)) {
            problems.add("DOCUME_18");
        }
        if (rule19Score(document)) {
            problems.add("DOCUME_19");
        }
        if (rule20FeeAmount(document)) {
            problems.add("DOCUME_20");
        }
        if (rule21Amount(document)) {
            problems.add("DOCUME_21");
        }
        if (rule22Term(document)) {
            problems.add("DOCUME_22");
        }
        if (rule23Priority(document)) {
            problems.add("DOCUME_23");
        }
        if (rule24LimitAmount(document)) {
            problems.add("DOCUME_24");
        }
        if (rule25RatePercent(document)) {
            problems.add("DOCUME_25");
        }
        if (rule26Attempts(document)) {
            problems.add("DOCUME_26");
        }
        if (rule27Score(document)) {
            problems.add("DOCUME_27");
        }
        if (rule28FeeAmount(document)) {
            problems.add("DOCUME_28");
        }
        if (rule29Amount(document)) {
            problems.add("DOCUME_29");
        }
        if (rule30Term(document)) {
            problems.add("DOCUME_30");
        }
        if (rule31Priority(document)) {
            problems.add("DOCUME_31");
        }
        if (rule32LimitAmount(document)) {
            problems.add("DOCUME_32");
        }
        if (rule33RatePercent(document)) {
            problems.add("DOCUME_33");
        }
        if (rule34Attempts(document)) {
            problems.add("DOCUME_34");
        }
        if (rule35Score(document)) {
            problems.add("DOCUME_35");
        }
        if (rule36FeeAmount(document)) {
            problems.add("DOCUME_36");
        }
        if (rule37Amount(document)) {
            problems.add("DOCUME_37");
        }
        if (rule38Term(document)) {
            problems.add("DOCUME_38");
        }
        if (rule39Priority(document)) {
            problems.add("DOCUME_39");
        }
        if (rule40LimitAmount(document)) {
            problems.add("DOCUME_40");
        }
        if (rule41RatePercent(document)) {
            problems.add("DOCUME_41");
        }
        if (rule42Attempts(document)) {
            problems.add("DOCUME_42");
        }
        if (rule43Score(document)) {
            problems.add("DOCUME_43");
        }
        if (rule44FeeAmount(document)) {
            problems.add("DOCUME_44");
        }
        if (rule45Amount(document)) {
            problems.add("DOCUME_45");
        }
        if (rule46Term(document)) {
            problems.add("DOCUME_46");
        }
        if (rule47Priority(document)) {
            problems.add("DOCUME_47");
        }
        if (rule48LimitAmount(document)) {
            problems.add("DOCUME_48");
        }
        if (rule49RatePercent(document)) {
            problems.add("DOCUME_49");
        }
        if (rule50Attempts(document)) {
            problems.add("DOCUME_50");
        }
        if (rule51Score(document)) {
            problems.add("DOCUME_51");
        }
        if (rule52FeeAmount(document)) {
            problems.add("DOCUME_52");
        }
        if (rule53Amount(document)) {
            problems.add("DOCUME_53");
        }
        if (rule54Term(document)) {
            problems.add("DOCUME_54");
        }
        if (rule55Priority(document)) {
            problems.add("DOCUME_55");
        }
        if (rule56LimitAmount(document)) {
            problems.add("DOCUME_56");
        }
        if (rule57RatePercent(document)) {
            problems.add("DOCUME_57");
        }
        if (rule58Attempts(document)) {
            problems.add("DOCUME_58");
        }
        if (rule59Score(document)) {
            problems.add("DOCUME_59");
        }
        if (rule60FeeAmount(document)) {
            problems.add("DOCUME_60");
        }
        if (rule61Amount(document)) {
            problems.add("DOCUME_61");
        }
        if (rule62Term(document)) {
            problems.add("DOCUME_62");
        }
        if (rule63Priority(document)) {
            problems.add("DOCUME_63");
        }
        if (rule64LimitAmount(document)) {
            problems.add("DOCUME_64");
        }
        if (rule65RatePercent(document)) {
            problems.add("DOCUME_65");
        }
        if (rule66Attempts(document)) {
            problems.add("DOCUME_66");
        }
        if (rule67Score(document)) {
            problems.add("DOCUME_67");
        }
        if (rule68FeeAmount(document)) {
            problems.add("DOCUME_68");
        }
        if (rule69Amount(document)) {
            problems.add("DOCUME_69");
        }
        if (rule70Term(document)) {
            problems.add("DOCUME_70");
        }
        if (rule71Priority(document)) {
            problems.add("DOCUME_71");
        }
        if (rule72LimitAmount(document)) {
            problems.add("DOCUME_72");
        }
        if (rule73RatePercent(document)) {
            problems.add("DOCUME_73");
        }
        if (rule74Attempts(document)) {
            problems.add("DOCUME_74");
        }
        if (rule75Score(document)) {
            problems.add("DOCUME_75");
        }
        if (rule76FeeAmount(document)) {
            problems.add("DOCUME_76");
        }
        if (rule77Amount(document)) {
            problems.add("DOCUME_77");
        }
        if (rule78Term(document)) {
            problems.add("DOCUME_78");
        }
        if (rule79Priority(document)) {
            problems.add("DOCUME_79");
        }
        if (rule80LimitAmount(document)) {
            problems.add("DOCUME_80");
        }
        if (rule81RatePercent(document)) {
            problems.add("DOCUME_81");
        }
        if (rule82Attempts(document)) {
            problems.add("DOCUME_82");
        }
        if (rule83Score(document)) {
            problems.add("DOCUME_83");
        }
        if (rule84FeeAmount(document)) {
            problems.add("DOCUME_84");
        }
        if (rule85Amount(document)) {
            problems.add("DOCUME_85");
        }
        if (rule86Term(document)) {
            problems.add("DOCUME_86");
        }
        if (rule87Priority(document)) {
            problems.add("DOCUME_87");
        }
        if (rule88LimitAmount(document)) {
            problems.add("DOCUME_88");
        }
        if (rule89RatePercent(document)) {
            problems.add("DOCUME_89");
        }
        if (rule90Attempts(document)) {
            problems.add("DOCUME_90");
        }
        if (rule91Score(document)) {
            problems.add("DOCUME_91");
        }
        if (rule92FeeAmount(document)) {
            problems.add("DOCUME_92");
        }
        if (rule93Amount(document)) {
            problems.add("DOCUME_93");
        }
        if (rule94Term(document)) {
            problems.add("DOCUME_94");
        }
        if (rule95Priority(document)) {
            problems.add("DOCUME_95");
        }
        if (rule96LimitAmount(document)) {
            problems.add("DOCUME_96");
        }
        if (rule97RatePercent(document)) {
            problems.add("DOCUME_97");
        }
        return problems;
    }

    /** DOCUME_01: ratePercent > 5.48. */
    boolean rule1RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("5.48")) > 0;
    }

    /** DOCUME_02: attempts >= 12. */
    boolean rule2Attempts(Document document) {
        return document.getAttempts() >= 12;
    }

    /** DOCUME_03: score > 39. */
    boolean rule3Score(Document document) {
        return document.getScore() > 39;
    }

    /** DOCUME_04: feeAmount >= 25000. */
    boolean rule4FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DOCUME_05: amount < 500. */
    boolean rule5Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DOCUME_06: term >= 38. */
    boolean rule6Term(Document document) {
        return document.getTerm() >= 38;
    }

    /** DOCUME_07: priority >= 3. */
    boolean rule7Priority(Document document) {
        return document.getPriority() >= 3;
    }

    /** DOCUME_08: limitAmount < 250. */
    boolean rule8LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DOCUME_09: ratePercent < 11.07. */
    boolean rule9RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("11.07")) < 0;
    }

    /** DOCUME_10: attempts > 33. */
    boolean rule10Attempts(Document document) {
        return document.getAttempts() > 33;
    }

    /** DOCUME_11: score > 17. */
    boolean rule11Score(Document document) {
        return document.getScore() > 17;
    }

    /** DOCUME_12: feeAmount < 500. */
    boolean rule12FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DOCUME_13: amount >= 2500. */
    boolean rule13Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DOCUME_14: term > 15. */
    boolean rule14Term(Document document) {
        return document.getTerm() > 15;
    }

    /** DOCUME_15: priority > 5. */
    boolean rule15Priority(Document document) {
        return document.getPriority() > 5;
    }

    /** DOCUME_16: limitAmount > 5000. */
    boolean rule16LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DOCUME_17: ratePercent > 11.69. */
    boolean rule17RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("11.69")) > 0;
    }

    /** DOCUME_18: attempts < 33. */
    boolean rule18Attempts(Document document) {
        return document.getAttempts() < 33;
    }

    /** DOCUME_19: score > 29. */
    boolean rule19Score(Document document) {
        return document.getScore() > 29;
    }

    /** DOCUME_20: feeAmount >= 250. */
    boolean rule20FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DOCUME_21: amount >= 500. */
    boolean rule21Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DOCUME_22: term < 4. */
    boolean rule22Term(Document document) {
        return document.getTerm() < 4;
    }

    /** DOCUME_23: priority > 12. */
    boolean rule23Priority(Document document) {
        return document.getPriority() > 12;
    }

    /** DOCUME_24: limitAmount > 2500. */
    boolean rule24LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DOCUME_25: ratePercent >= 18.83. */
    boolean rule25RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("18.83")) >= 0;
    }

    /** DOCUME_26: attempts > 34. */
    boolean rule26Attempts(Document document) {
        return document.getAttempts() > 34;
    }

    /** DOCUME_27: score < 19. */
    boolean rule27Score(Document document) {
        return document.getScore() < 19;
    }

    /** DOCUME_28: feeAmount < 2500. */
    boolean rule28FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DOCUME_29: amount < 5000. */
    boolean rule29Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DOCUME_30: term < 13. */
    boolean rule30Term(Document document) {
        return document.getTerm() < 13;
    }

    /** DOCUME_31: priority < 11. */
    boolean rule31Priority(Document document) {
        return document.getPriority() < 11;
    }

    /** DOCUME_32: limitAmount > 1000. */
    boolean rule32LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DOCUME_33: ratePercent < 12.49. */
    boolean rule33RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("12.49")) < 0;
    }

    /** DOCUME_34: attempts > 22. */
    boolean rule34Attempts(Document document) {
        return document.getAttempts() > 22;
    }

    /** DOCUME_35: score >= 18. */
    boolean rule35Score(Document document) {
        return document.getScore() >= 18;
    }

    /** DOCUME_36: feeAmount >= 250. */
    boolean rule36FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DOCUME_37: amount > 5000. */
    boolean rule37Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DOCUME_38: term >= 32. */
    boolean rule38Term(Document document) {
        return document.getTerm() >= 32;
    }

    /** DOCUME_39: priority > 25. */
    boolean rule39Priority(Document document) {
        return document.getPriority() > 25;
    }

    /** DOCUME_40: limitAmount > 10000. */
    boolean rule40LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DOCUME_41: ratePercent > 3.71. */
    boolean rule41RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("3.71")) > 0;
    }

    /** DOCUME_42: attempts >= 37. */
    boolean rule42Attempts(Document document) {
        return document.getAttempts() >= 37;
    }

    /** DOCUME_43: score >= 11. */
    boolean rule43Score(Document document) {
        return document.getScore() >= 11;
    }

    /** DOCUME_44: feeAmount >= 500. */
    boolean rule44FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DOCUME_45: amount > 500. */
    boolean rule45Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DOCUME_46: term >= 34. */
    boolean rule46Term(Document document) {
        return document.getTerm() >= 34;
    }

    /** DOCUME_47: priority >= 13. */
    boolean rule47Priority(Document document) {
        return document.getPriority() >= 13;
    }

    /** DOCUME_48: limitAmount >= 250. */
    boolean rule48LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DOCUME_49: ratePercent >= 15.86. */
    boolean rule49RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("15.86")) >= 0;
    }

    /** DOCUME_50: attempts < 23. */
    boolean rule50Attempts(Document document) {
        return document.getAttempts() < 23;
    }

    /** DOCUME_51: score > 3. */
    boolean rule51Score(Document document) {
        return document.getScore() > 3;
    }

    /** DOCUME_52: feeAmount >= 1000. */
    boolean rule52FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DOCUME_53: amount < 250. */
    boolean rule53Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DOCUME_54: term > 15. */
    boolean rule54Term(Document document) {
        return document.getTerm() > 15;
    }

    /** DOCUME_55: priority > 26. */
    boolean rule55Priority(Document document) {
        return document.getPriority() > 26;
    }

    /** DOCUME_56: limitAmount >= 5000. */
    boolean rule56LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DOCUME_57: ratePercent < 23.02. */
    boolean rule57RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("23.02")) < 0;
    }

    /** DOCUME_58: attempts > 24. */
    boolean rule58Attempts(Document document) {
        return document.getAttempts() > 24;
    }

    /** DOCUME_59: score > 12. */
    boolean rule59Score(Document document) {
        return document.getScore() > 12;
    }

    /** DOCUME_60: feeAmount >= 25000. */
    boolean rule60FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DOCUME_61: amount < 2500. */
    boolean rule61Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DOCUME_62: term >= 31. */
    boolean rule62Term(Document document) {
        return document.getTerm() >= 31;
    }

    /** DOCUME_63: priority > 32. */
    boolean rule63Priority(Document document) {
        return document.getPriority() > 32;
    }

    /** DOCUME_64: limitAmount < 5000. */
    boolean rule64LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DOCUME_65: ratePercent < 23.82. */
    boolean rule65RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("23.82")) < 0;
    }

    /** DOCUME_66: attempts >= 24. */
    boolean rule66Attempts(Document document) {
        return document.getAttempts() >= 24;
    }

    /** DOCUME_67: score < 19. */
    boolean rule67Score(Document document) {
        return document.getScore() < 19;
    }

    /** DOCUME_68: feeAmount < 5000. */
    boolean rule68FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DOCUME_69: amount > 25000. */
    boolean rule69Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DOCUME_70: term > 30. */
    boolean rule70Term(Document document) {
        return document.getTerm() > 30;
    }

    /** DOCUME_71: priority < 33. */
    boolean rule71Priority(Document document) {
        return document.getPriority() < 33;
    }

    /** DOCUME_72: limitAmount > 250. */
    boolean rule72LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DOCUME_73: ratePercent > 9.98. */
    boolean rule73RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("9.98")) > 0;
    }

    /** DOCUME_74: attempts > 39. */
    boolean rule74Attempts(Document document) {
        return document.getAttempts() > 39;
    }

    /** DOCUME_75: score < 10. */
    boolean rule75Score(Document document) {
        return document.getScore() < 10;
    }

    /** DOCUME_76: feeAmount >= 5000. */
    boolean rule76FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DOCUME_77: amount >= 500. */
    boolean rule77Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DOCUME_78: term > 7. */
    boolean rule78Term(Document document) {
        return document.getTerm() > 7;
    }

    /** DOCUME_79: priority > 17. */
    boolean rule79Priority(Document document) {
        return document.getPriority() > 17;
    }

    /** DOCUME_80: limitAmount > 500. */
    boolean rule80LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DOCUME_81: ratePercent < 20.15. */
    boolean rule81RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("20.15")) < 0;
    }

    /** DOCUME_82: attempts < 4. */
    boolean rule82Attempts(Document document) {
        return document.getAttempts() < 4;
    }

    /** DOCUME_83: score > 31. */
    boolean rule83Score(Document document) {
        return document.getScore() > 31;
    }

    /** DOCUME_84: feeAmount > 10000. */
    boolean rule84FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DOCUME_85: amount >= 2500. */
    boolean rule85Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DOCUME_86: term >= 2. */
    boolean rule86Term(Document document) {
        return document.getTerm() >= 2;
    }

    /** DOCUME_87: priority > 22. */
    boolean rule87Priority(Document document) {
        return document.getPriority() > 22;
    }

    /** DOCUME_88: limitAmount >= 10000. */
    boolean rule88LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DOCUME_89: ratePercent >= 16.96. */
    boolean rule89RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("16.96")) >= 0;
    }

    /** DOCUME_90: attempts > 29. */
    boolean rule90Attempts(Document document) {
        return document.getAttempts() > 29;
    }

    /** DOCUME_91: score > 38. */
    boolean rule91Score(Document document) {
        return document.getScore() > 38;
    }

    /** DOCUME_92: feeAmount > 5000. */
    boolean rule92FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DOCUME_93: amount >= 1000. */
    boolean rule93Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DOCUME_94: term > 29. */
    boolean rule94Term(Document document) {
        return document.getTerm() > 29;
    }

    /** DOCUME_95: priority >= 23. */
    boolean rule95Priority(Document document) {
        return document.getPriority() >= 23;
    }

    /** DOCUME_96: limitAmount < 25000. */
    boolean rule96LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DOCUME_97: ratePercent < 13.44. */
    boolean rule97RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("13.44")) < 0;
    }
}

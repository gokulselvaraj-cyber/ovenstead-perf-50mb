package com.ovenstead.documents.store3.service;

import com.ovenstead.documents.store3.domain.Document;
import com.ovenstead.documents.store3.repository.DocumentRepository;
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
        if (rule2Priority(document)) {
            problems.add("DOCUME_02");
        }
        if (rule3LimitAmount(document)) {
            problems.add("DOCUME_03");
        }
        if (rule4Term(document)) {
            problems.add("DOCUME_04");
        }
        if (rule5Score(document)) {
            problems.add("DOCUME_05");
        }
        if (rule6Amount(document)) {
            problems.add("DOCUME_06");
        }
        if (rule7Attempts(document)) {
            problems.add("DOCUME_07");
        }
        if (rule8FeeAmount(document)) {
            problems.add("DOCUME_08");
        }
        if (rule9RatePercent(document)) {
            problems.add("DOCUME_09");
        }
        if (rule10Priority(document)) {
            problems.add("DOCUME_10");
        }
        if (rule11LimitAmount(document)) {
            problems.add("DOCUME_11");
        }
        if (rule12Term(document)) {
            problems.add("DOCUME_12");
        }
        if (rule13Score(document)) {
            problems.add("DOCUME_13");
        }
        if (rule14Amount(document)) {
            problems.add("DOCUME_14");
        }
        if (rule15Attempts(document)) {
            problems.add("DOCUME_15");
        }
        if (rule16FeeAmount(document)) {
            problems.add("DOCUME_16");
        }
        if (rule17RatePercent(document)) {
            problems.add("DOCUME_17");
        }
        if (rule18Priority(document)) {
            problems.add("DOCUME_18");
        }
        if (rule19LimitAmount(document)) {
            problems.add("DOCUME_19");
        }
        if (rule20Term(document)) {
            problems.add("DOCUME_20");
        }
        if (rule21Score(document)) {
            problems.add("DOCUME_21");
        }
        if (rule22Amount(document)) {
            problems.add("DOCUME_22");
        }
        if (rule23Attempts(document)) {
            problems.add("DOCUME_23");
        }
        if (rule24FeeAmount(document)) {
            problems.add("DOCUME_24");
        }
        if (rule25RatePercent(document)) {
            problems.add("DOCUME_25");
        }
        if (rule26Priority(document)) {
            problems.add("DOCUME_26");
        }
        if (rule27LimitAmount(document)) {
            problems.add("DOCUME_27");
        }
        if (rule28Term(document)) {
            problems.add("DOCUME_28");
        }
        if (rule29Score(document)) {
            problems.add("DOCUME_29");
        }
        if (rule30Amount(document)) {
            problems.add("DOCUME_30");
        }
        if (rule31Attempts(document)) {
            problems.add("DOCUME_31");
        }
        if (rule32FeeAmount(document)) {
            problems.add("DOCUME_32");
        }
        if (rule33RatePercent(document)) {
            problems.add("DOCUME_33");
        }
        if (rule34Priority(document)) {
            problems.add("DOCUME_34");
        }
        if (rule35LimitAmount(document)) {
            problems.add("DOCUME_35");
        }
        if (rule36Term(document)) {
            problems.add("DOCUME_36");
        }
        if (rule37Score(document)) {
            problems.add("DOCUME_37");
        }
        if (rule38Amount(document)) {
            problems.add("DOCUME_38");
        }
        if (rule39Attempts(document)) {
            problems.add("DOCUME_39");
        }
        if (rule40FeeAmount(document)) {
            problems.add("DOCUME_40");
        }
        if (rule41RatePercent(document)) {
            problems.add("DOCUME_41");
        }
        if (rule42Priority(document)) {
            problems.add("DOCUME_42");
        }
        if (rule43LimitAmount(document)) {
            problems.add("DOCUME_43");
        }
        if (rule44Term(document)) {
            problems.add("DOCUME_44");
        }
        if (rule45Score(document)) {
            problems.add("DOCUME_45");
        }
        if (rule46Amount(document)) {
            problems.add("DOCUME_46");
        }
        if (rule47Attempts(document)) {
            problems.add("DOCUME_47");
        }
        if (rule48FeeAmount(document)) {
            problems.add("DOCUME_48");
        }
        if (rule49RatePercent(document)) {
            problems.add("DOCUME_49");
        }
        if (rule50Priority(document)) {
            problems.add("DOCUME_50");
        }
        if (rule51LimitAmount(document)) {
            problems.add("DOCUME_51");
        }
        if (rule52Term(document)) {
            problems.add("DOCUME_52");
        }
        if (rule53Score(document)) {
            problems.add("DOCUME_53");
        }
        if (rule54Amount(document)) {
            problems.add("DOCUME_54");
        }
        if (rule55Attempts(document)) {
            problems.add("DOCUME_55");
        }
        if (rule56FeeAmount(document)) {
            problems.add("DOCUME_56");
        }
        if (rule57RatePercent(document)) {
            problems.add("DOCUME_57");
        }
        if (rule58Priority(document)) {
            problems.add("DOCUME_58");
        }
        if (rule59LimitAmount(document)) {
            problems.add("DOCUME_59");
        }
        if (rule60Term(document)) {
            problems.add("DOCUME_60");
        }
        if (rule61Score(document)) {
            problems.add("DOCUME_61");
        }
        if (rule62Amount(document)) {
            problems.add("DOCUME_62");
        }
        if (rule63Attempts(document)) {
            problems.add("DOCUME_63");
        }
        if (rule64FeeAmount(document)) {
            problems.add("DOCUME_64");
        }
        if (rule65RatePercent(document)) {
            problems.add("DOCUME_65");
        }
        if (rule66Priority(document)) {
            problems.add("DOCUME_66");
        }
        if (rule67LimitAmount(document)) {
            problems.add("DOCUME_67");
        }
        if (rule68Term(document)) {
            problems.add("DOCUME_68");
        }
        if (rule69Score(document)) {
            problems.add("DOCUME_69");
        }
        if (rule70Amount(document)) {
            problems.add("DOCUME_70");
        }
        if (rule71Attempts(document)) {
            problems.add("DOCUME_71");
        }
        if (rule72FeeAmount(document)) {
            problems.add("DOCUME_72");
        }
        if (rule73RatePercent(document)) {
            problems.add("DOCUME_73");
        }
        if (rule74Priority(document)) {
            problems.add("DOCUME_74");
        }
        if (rule75LimitAmount(document)) {
            problems.add("DOCUME_75");
        }
        if (rule76Term(document)) {
            problems.add("DOCUME_76");
        }
        if (rule77Score(document)) {
            problems.add("DOCUME_77");
        }
        if (rule78Amount(document)) {
            problems.add("DOCUME_78");
        }
        if (rule79Attempts(document)) {
            problems.add("DOCUME_79");
        }
        if (rule80FeeAmount(document)) {
            problems.add("DOCUME_80");
        }
        if (rule81RatePercent(document)) {
            problems.add("DOCUME_81");
        }
        if (rule82Priority(document)) {
            problems.add("DOCUME_82");
        }
        if (rule83LimitAmount(document)) {
            problems.add("DOCUME_83");
        }
        if (rule84Term(document)) {
            problems.add("DOCUME_84");
        }
        if (rule85Score(document)) {
            problems.add("DOCUME_85");
        }
        if (rule86Amount(document)) {
            problems.add("DOCUME_86");
        }
        if (rule87Attempts(document)) {
            problems.add("DOCUME_87");
        }
        if (rule88FeeAmount(document)) {
            problems.add("DOCUME_88");
        }
        if (rule89RatePercent(document)) {
            problems.add("DOCUME_89");
        }
        if (rule90Priority(document)) {
            problems.add("DOCUME_90");
        }
        if (rule91LimitAmount(document)) {
            problems.add("DOCUME_91");
        }
        if (rule92Term(document)) {
            problems.add("DOCUME_92");
        }
        if (rule93Score(document)) {
            problems.add("DOCUME_93");
        }
        if (rule94Amount(document)) {
            problems.add("DOCUME_94");
        }
        if (rule95Attempts(document)) {
            problems.add("DOCUME_95");
        }
        if (rule96FeeAmount(document)) {
            problems.add("DOCUME_96");
        }
        if (rule97RatePercent(document)) {
            problems.add("DOCUME_97");
        }
        return problems;
    }

    /** DOCUME_01: ratePercent >= 12.56. */
    boolean rule1RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("12.56")) >= 0;
    }

    /** DOCUME_02: priority >= 21. */
    boolean rule2Priority(Document document) {
        return document.getPriority() >= 21;
    }

    /** DOCUME_03: limitAmount < 250. */
    boolean rule3LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DOCUME_04: term < 21. */
    boolean rule4Term(Document document) {
        return document.getTerm() < 21;
    }

    /** DOCUME_05: score >= 34. */
    boolean rule5Score(Document document) {
        return document.getScore() >= 34;
    }

    /** DOCUME_06: amount >= 25000. */
    boolean rule6Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DOCUME_07: attempts > 2. */
    boolean rule7Attempts(Document document) {
        return document.getAttempts() > 2;
    }

    /** DOCUME_08: feeAmount >= 5000. */
    boolean rule8FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DOCUME_09: ratePercent < 8.22. */
    boolean rule9RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("8.22")) < 0;
    }

    /** DOCUME_10: priority >= 15. */
    boolean rule10Priority(Document document) {
        return document.getPriority() >= 15;
    }

    /** DOCUME_11: limitAmount > 250. */
    boolean rule11LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DOCUME_12: term < 33. */
    boolean rule12Term(Document document) {
        return document.getTerm() < 33;
    }

    /** DOCUME_13: score < 27. */
    boolean rule13Score(Document document) {
        return document.getScore() < 27;
    }

    /** DOCUME_14: amount >= 2500. */
    boolean rule14Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DOCUME_15: attempts < 4. */
    boolean rule15Attempts(Document document) {
        return document.getAttempts() < 4;
    }

    /** DOCUME_16: feeAmount >= 5000. */
    boolean rule16FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DOCUME_17: ratePercent > 20.16. */
    boolean rule17RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("20.16")) > 0;
    }

    /** DOCUME_18: priority < 10. */
    boolean rule18Priority(Document document) {
        return document.getPriority() < 10;
    }

    /** DOCUME_19: limitAmount < 2500. */
    boolean rule19LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DOCUME_20: term < 4. */
    boolean rule20Term(Document document) {
        return document.getTerm() < 4;
    }

    /** DOCUME_21: score >= 20. */
    boolean rule21Score(Document document) {
        return document.getScore() >= 20;
    }

    /** DOCUME_22: amount < 5000. */
    boolean rule22Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DOCUME_23: attempts < 28. */
    boolean rule23Attempts(Document document) {
        return document.getAttempts() < 28;
    }

    /** DOCUME_24: feeAmount >= 500. */
    boolean rule24FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DOCUME_25: ratePercent > 24.34. */
    boolean rule25RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("24.34")) > 0;
    }

    /** DOCUME_26: priority >= 21. */
    boolean rule26Priority(Document document) {
        return document.getPriority() >= 21;
    }

    /** DOCUME_27: limitAmount < 500. */
    boolean rule27LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DOCUME_28: term > 19. */
    boolean rule28Term(Document document) {
        return document.getTerm() > 19;
    }

    /** DOCUME_29: score >= 32. */
    boolean rule29Score(Document document) {
        return document.getScore() >= 32;
    }

    /** DOCUME_30: amount < 1000. */
    boolean rule30Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DOCUME_31: attempts < 21. */
    boolean rule31Attempts(Document document) {
        return document.getAttempts() < 21;
    }

    /** DOCUME_32: feeAmount >= 1000. */
    boolean rule32FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DOCUME_33: ratePercent > 27.83. */
    boolean rule33RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("27.83")) > 0;
    }

    /** DOCUME_34: priority > 35. */
    boolean rule34Priority(Document document) {
        return document.getPriority() > 35;
    }

    /** DOCUME_35: limitAmount > 500. */
    boolean rule35LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DOCUME_36: term > 4. */
    boolean rule36Term(Document document) {
        return document.getTerm() > 4;
    }

    /** DOCUME_37: score < 19. */
    boolean rule37Score(Document document) {
        return document.getScore() < 19;
    }

    /** DOCUME_38: amount > 25000. */
    boolean rule38Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DOCUME_39: attempts > 19. */
    boolean rule39Attempts(Document document) {
        return document.getAttempts() > 19;
    }

    /** DOCUME_40: feeAmount < 25000. */
    boolean rule40FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DOCUME_41: ratePercent >= 11.09. */
    boolean rule41RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("11.09")) >= 0;
    }

    /** DOCUME_42: priority >= 28. */
    boolean rule42Priority(Document document) {
        return document.getPriority() >= 28;
    }

    /** DOCUME_43: limitAmount >= 2500. */
    boolean rule43LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DOCUME_44: term < 11. */
    boolean rule44Term(Document document) {
        return document.getTerm() < 11;
    }

    /** DOCUME_45: score < 6. */
    boolean rule45Score(Document document) {
        return document.getScore() < 6;
    }

    /** DOCUME_46: amount > 5000. */
    boolean rule46Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DOCUME_47: attempts < 27. */
    boolean rule47Attempts(Document document) {
        return document.getAttempts() < 27;
    }

    /** DOCUME_48: feeAmount < 2500. */
    boolean rule48FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DOCUME_49: ratePercent > 5.5. */
    boolean rule49RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("5.5")) > 0;
    }

    /** DOCUME_50: priority > 17. */
    boolean rule50Priority(Document document) {
        return document.getPriority() > 17;
    }

    /** DOCUME_51: limitAmount > 25000. */
    boolean rule51LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DOCUME_52: term >= 40. */
    boolean rule52Term(Document document) {
        return document.getTerm() >= 40;
    }

    /** DOCUME_53: score >= 15. */
    boolean rule53Score(Document document) {
        return document.getScore() >= 15;
    }

    /** DOCUME_54: amount < 25000. */
    boolean rule54Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DOCUME_55: attempts >= 28. */
    boolean rule55Attempts(Document document) {
        return document.getAttempts() >= 28;
    }

    /** DOCUME_56: feeAmount < 25000. */
    boolean rule56FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DOCUME_57: ratePercent > 18.14. */
    boolean rule57RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("18.14")) > 0;
    }

    /** DOCUME_58: priority < 12. */
    boolean rule58Priority(Document document) {
        return document.getPriority() < 12;
    }

    /** DOCUME_59: limitAmount > 250. */
    boolean rule59LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DOCUME_60: term > 32. */
    boolean rule60Term(Document document) {
        return document.getTerm() > 32;
    }

    /** DOCUME_61: score < 7. */
    boolean rule61Score(Document document) {
        return document.getScore() < 7;
    }

    /** DOCUME_62: amount > 2500. */
    boolean rule62Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DOCUME_63: attempts >= 33. */
    boolean rule63Attempts(Document document) {
        return document.getAttempts() >= 33;
    }

    /** DOCUME_64: feeAmount > 500. */
    boolean rule64FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DOCUME_65: ratePercent >= 23.35. */
    boolean rule65RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("23.35")) >= 0;
    }

    /** DOCUME_66: priority >= 18. */
    boolean rule66Priority(Document document) {
        return document.getPriority() >= 18;
    }

    /** DOCUME_67: limitAmount > 10000. */
    boolean rule67LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DOCUME_68: term < 29. */
    boolean rule68Term(Document document) {
        return document.getTerm() < 29;
    }

    /** DOCUME_69: score < 39. */
    boolean rule69Score(Document document) {
        return document.getScore() < 39;
    }

    /** DOCUME_70: amount < 2500. */
    boolean rule70Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DOCUME_71: attempts >= 8. */
    boolean rule71Attempts(Document document) {
        return document.getAttempts() >= 8;
    }

    /** DOCUME_72: feeAmount < 5000. */
    boolean rule72FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DOCUME_73: ratePercent < 0.88. */
    boolean rule73RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("0.88")) < 0;
    }

    /** DOCUME_74: priority >= 9. */
    boolean rule74Priority(Document document) {
        return document.getPriority() >= 9;
    }

    /** DOCUME_75: limitAmount >= 1000. */
    boolean rule75LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DOCUME_76: term >= 38. */
    boolean rule76Term(Document document) {
        return document.getTerm() >= 38;
    }

    /** DOCUME_77: score >= 5. */
    boolean rule77Score(Document document) {
        return document.getScore() >= 5;
    }

    /** DOCUME_78: amount > 500. */
    boolean rule78Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DOCUME_79: attempts > 12. */
    boolean rule79Attempts(Document document) {
        return document.getAttempts() > 12;
    }

    /** DOCUME_80: feeAmount > 250. */
    boolean rule80FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DOCUME_81: ratePercent < 2.41. */
    boolean rule81RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("2.41")) < 0;
    }

    /** DOCUME_82: priority > 8. */
    boolean rule82Priority(Document document) {
        return document.getPriority() > 8;
    }

    /** DOCUME_83: limitAmount > 1000. */
    boolean rule83LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DOCUME_84: term > 8. */
    boolean rule84Term(Document document) {
        return document.getTerm() > 8;
    }

    /** DOCUME_85: score < 3. */
    boolean rule85Score(Document document) {
        return document.getScore() < 3;
    }

    /** DOCUME_86: amount < 250. */
    boolean rule86Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DOCUME_87: attempts < 34. */
    boolean rule87Attempts(Document document) {
        return document.getAttempts() < 34;
    }

    /** DOCUME_88: feeAmount > 5000. */
    boolean rule88FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DOCUME_89: ratePercent < 24.34. */
    boolean rule89RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("24.34")) < 0;
    }

    /** DOCUME_90: priority < 20. */
    boolean rule90Priority(Document document) {
        return document.getPriority() < 20;
    }

    /** DOCUME_91: limitAmount >= 1000. */
    boolean rule91LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DOCUME_92: term >= 33. */
    boolean rule92Term(Document document) {
        return document.getTerm() >= 33;
    }

    /** DOCUME_93: score < 34. */
    boolean rule93Score(Document document) {
        return document.getScore() < 34;
    }

    /** DOCUME_94: amount >= 25000. */
    boolean rule94Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DOCUME_95: attempts >= 18. */
    boolean rule95Attempts(Document document) {
        return document.getAttempts() >= 18;
    }

    /** DOCUME_96: feeAmount >= 2500. */
    boolean rule96FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DOCUME_97: ratePercent < 9.65. */
    boolean rule97RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("9.65")) < 0;
    }
}

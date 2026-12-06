package com.ovenstead.documents.core2.service;

import com.ovenstead.documents.core2.domain.Document;
import com.ovenstead.documents.core2.repository.DocumentRepository;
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
        if (rule2Priority(document)) {
            problems.add("DOCUME_02");
        }
        if (rule3LimitAmount(document)) {
            problems.add("DOCUME_03");
        }
        if (rule4Amount(document)) {
            problems.add("DOCUME_04");
        }
        if (rule5FeeAmount(document)) {
            problems.add("DOCUME_05");
        }
        if (rule6RatePercent(document)) {
            problems.add("DOCUME_06");
        }
        if (rule7Score(document)) {
            problems.add("DOCUME_07");
        }
        if (rule8Term(document)) {
            problems.add("DOCUME_08");
        }
        if (rule9Attempts(document)) {
            problems.add("DOCUME_09");
        }
        if (rule10Priority(document)) {
            problems.add("DOCUME_10");
        }
        if (rule11LimitAmount(document)) {
            problems.add("DOCUME_11");
        }
        if (rule12Amount(document)) {
            problems.add("DOCUME_12");
        }
        if (rule13FeeAmount(document)) {
            problems.add("DOCUME_13");
        }
        if (rule14RatePercent(document)) {
            problems.add("DOCUME_14");
        }
        if (rule15Score(document)) {
            problems.add("DOCUME_15");
        }
        if (rule16Term(document)) {
            problems.add("DOCUME_16");
        }
        if (rule17Attempts(document)) {
            problems.add("DOCUME_17");
        }
        if (rule18Priority(document)) {
            problems.add("DOCUME_18");
        }
        if (rule19LimitAmount(document)) {
            problems.add("DOCUME_19");
        }
        if (rule20Amount(document)) {
            problems.add("DOCUME_20");
        }
        if (rule21FeeAmount(document)) {
            problems.add("DOCUME_21");
        }
        if (rule22RatePercent(document)) {
            problems.add("DOCUME_22");
        }
        if (rule23Score(document)) {
            problems.add("DOCUME_23");
        }
        if (rule24Term(document)) {
            problems.add("DOCUME_24");
        }
        if (rule25Attempts(document)) {
            problems.add("DOCUME_25");
        }
        if (rule26Priority(document)) {
            problems.add("DOCUME_26");
        }
        if (rule27LimitAmount(document)) {
            problems.add("DOCUME_27");
        }
        if (rule28Amount(document)) {
            problems.add("DOCUME_28");
        }
        if (rule29FeeAmount(document)) {
            problems.add("DOCUME_29");
        }
        if (rule30RatePercent(document)) {
            problems.add("DOCUME_30");
        }
        if (rule31Score(document)) {
            problems.add("DOCUME_31");
        }
        if (rule32Term(document)) {
            problems.add("DOCUME_32");
        }
        if (rule33Attempts(document)) {
            problems.add("DOCUME_33");
        }
        if (rule34Priority(document)) {
            problems.add("DOCUME_34");
        }
        if (rule35LimitAmount(document)) {
            problems.add("DOCUME_35");
        }
        if (rule36Amount(document)) {
            problems.add("DOCUME_36");
        }
        if (rule37FeeAmount(document)) {
            problems.add("DOCUME_37");
        }
        if (rule38RatePercent(document)) {
            problems.add("DOCUME_38");
        }
        if (rule39Score(document)) {
            problems.add("DOCUME_39");
        }
        if (rule40Term(document)) {
            problems.add("DOCUME_40");
        }
        if (rule41Attempts(document)) {
            problems.add("DOCUME_41");
        }
        if (rule42Priority(document)) {
            problems.add("DOCUME_42");
        }
        if (rule43LimitAmount(document)) {
            problems.add("DOCUME_43");
        }
        if (rule44Amount(document)) {
            problems.add("DOCUME_44");
        }
        if (rule45FeeAmount(document)) {
            problems.add("DOCUME_45");
        }
        if (rule46RatePercent(document)) {
            problems.add("DOCUME_46");
        }
        if (rule47Score(document)) {
            problems.add("DOCUME_47");
        }
        if (rule48Term(document)) {
            problems.add("DOCUME_48");
        }
        if (rule49Attempts(document)) {
            problems.add("DOCUME_49");
        }
        if (rule50Priority(document)) {
            problems.add("DOCUME_50");
        }
        if (rule51LimitAmount(document)) {
            problems.add("DOCUME_51");
        }
        if (rule52Amount(document)) {
            problems.add("DOCUME_52");
        }
        if (rule53FeeAmount(document)) {
            problems.add("DOCUME_53");
        }
        if (rule54RatePercent(document)) {
            problems.add("DOCUME_54");
        }
        if (rule55Score(document)) {
            problems.add("DOCUME_55");
        }
        if (rule56Term(document)) {
            problems.add("DOCUME_56");
        }
        if (rule57Attempts(document)) {
            problems.add("DOCUME_57");
        }
        if (rule58Priority(document)) {
            problems.add("DOCUME_58");
        }
        if (rule59LimitAmount(document)) {
            problems.add("DOCUME_59");
        }
        if (rule60Amount(document)) {
            problems.add("DOCUME_60");
        }
        if (rule61FeeAmount(document)) {
            problems.add("DOCUME_61");
        }
        if (rule62RatePercent(document)) {
            problems.add("DOCUME_62");
        }
        if (rule63Score(document)) {
            problems.add("DOCUME_63");
        }
        if (rule64Term(document)) {
            problems.add("DOCUME_64");
        }
        if (rule65Attempts(document)) {
            problems.add("DOCUME_65");
        }
        if (rule66Priority(document)) {
            problems.add("DOCUME_66");
        }
        if (rule67LimitAmount(document)) {
            problems.add("DOCUME_67");
        }
        if (rule68Amount(document)) {
            problems.add("DOCUME_68");
        }
        if (rule69FeeAmount(document)) {
            problems.add("DOCUME_69");
        }
        if (rule70RatePercent(document)) {
            problems.add("DOCUME_70");
        }
        if (rule71Score(document)) {
            problems.add("DOCUME_71");
        }
        if (rule72Term(document)) {
            problems.add("DOCUME_72");
        }
        if (rule73Attempts(document)) {
            problems.add("DOCUME_73");
        }
        if (rule74Priority(document)) {
            problems.add("DOCUME_74");
        }
        if (rule75LimitAmount(document)) {
            problems.add("DOCUME_75");
        }
        if (rule76Amount(document)) {
            problems.add("DOCUME_76");
        }
        if (rule77FeeAmount(document)) {
            problems.add("DOCUME_77");
        }
        if (rule78RatePercent(document)) {
            problems.add("DOCUME_78");
        }
        if (rule79Score(document)) {
            problems.add("DOCUME_79");
        }
        if (rule80Term(document)) {
            problems.add("DOCUME_80");
        }
        if (rule81Attempts(document)) {
            problems.add("DOCUME_81");
        }
        if (rule82Priority(document)) {
            problems.add("DOCUME_82");
        }
        if (rule83LimitAmount(document)) {
            problems.add("DOCUME_83");
        }
        if (rule84Amount(document)) {
            problems.add("DOCUME_84");
        }
        if (rule85FeeAmount(document)) {
            problems.add("DOCUME_85");
        }
        if (rule86RatePercent(document)) {
            problems.add("DOCUME_86");
        }
        if (rule87Score(document)) {
            problems.add("DOCUME_87");
        }
        if (rule88Term(document)) {
            problems.add("DOCUME_88");
        }
        if (rule89Attempts(document)) {
            problems.add("DOCUME_89");
        }
        if (rule90Priority(document)) {
            problems.add("DOCUME_90");
        }
        if (rule91LimitAmount(document)) {
            problems.add("DOCUME_91");
        }
        if (rule92Amount(document)) {
            problems.add("DOCUME_92");
        }
        if (rule93FeeAmount(document)) {
            problems.add("DOCUME_93");
        }
        if (rule94RatePercent(document)) {
            problems.add("DOCUME_94");
        }
        if (rule95Score(document)) {
            problems.add("DOCUME_95");
        }
        if (rule96Term(document)) {
            problems.add("DOCUME_96");
        }
        if (rule97Attempts(document)) {
            problems.add("DOCUME_97");
        }
        if (rule98Priority(document)) {
            problems.add("DOCUME_98");
        }
        return problems;
    }

    /** DOCUME_01: attempts >= 31. */
    boolean rule1Attempts(Document document) {
        return document.getAttempts() >= 31;
    }

    /** DOCUME_02: priority >= 6. */
    boolean rule2Priority(Document document) {
        return document.getPriority() >= 6;
    }

    /** DOCUME_03: limitAmount > 250. */
    boolean rule3LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DOCUME_04: amount >= 500. */
    boolean rule4Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DOCUME_05: feeAmount > 5000. */
    boolean rule5FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DOCUME_06: ratePercent > 27.51. */
    boolean rule6RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("27.51")) > 0;
    }

    /** DOCUME_07: score >= 13. */
    boolean rule7Score(Document document) {
        return document.getScore() >= 13;
    }

    /** DOCUME_08: term < 23. */
    boolean rule8Term(Document document) {
        return document.getTerm() < 23;
    }

    /** DOCUME_09: attempts < 12. */
    boolean rule9Attempts(Document document) {
        return document.getAttempts() < 12;
    }

    /** DOCUME_10: priority < 6. */
    boolean rule10Priority(Document document) {
        return document.getPriority() < 6;
    }

    /** DOCUME_11: limitAmount > 1000. */
    boolean rule11LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DOCUME_12: amount < 25000. */
    boolean rule12Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DOCUME_13: feeAmount < 5000. */
    boolean rule13FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DOCUME_14: ratePercent >= 26.06. */
    boolean rule14RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("26.06")) >= 0;
    }

    /** DOCUME_15: score < 36. */
    boolean rule15Score(Document document) {
        return document.getScore() < 36;
    }

    /** DOCUME_16: term >= 40. */
    boolean rule16Term(Document document) {
        return document.getTerm() >= 40;
    }

    /** DOCUME_17: attempts < 9. */
    boolean rule17Attempts(Document document) {
        return document.getAttempts() < 9;
    }

    /** DOCUME_18: priority >= 16. */
    boolean rule18Priority(Document document) {
        return document.getPriority() >= 16;
    }

    /** DOCUME_19: limitAmount < 2500. */
    boolean rule19LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DOCUME_20: amount > 500. */
    boolean rule20Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DOCUME_21: feeAmount < 500. */
    boolean rule21FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DOCUME_22: ratePercent < 5.73. */
    boolean rule22RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("5.73")) < 0;
    }

    /** DOCUME_23: score > 24. */
    boolean rule23Score(Document document) {
        return document.getScore() > 24;
    }

    /** DOCUME_24: term < 34. */
    boolean rule24Term(Document document) {
        return document.getTerm() < 34;
    }

    /** DOCUME_25: attempts < 20. */
    boolean rule25Attempts(Document document) {
        return document.getAttempts() < 20;
    }

    /** DOCUME_26: priority < 13. */
    boolean rule26Priority(Document document) {
        return document.getPriority() < 13;
    }

    /** DOCUME_27: limitAmount > 5000. */
    boolean rule27LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DOCUME_28: amount >= 1000. */
    boolean rule28Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DOCUME_29: feeAmount < 2500. */
    boolean rule29FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DOCUME_30: ratePercent < 5.6. */
    boolean rule30RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("5.6")) < 0;
    }

    /** DOCUME_31: score > 9. */
    boolean rule31Score(Document document) {
        return document.getScore() > 9;
    }

    /** DOCUME_32: term >= 22. */
    boolean rule32Term(Document document) {
        return document.getTerm() >= 22;
    }

    /** DOCUME_33: attempts >= 3. */
    boolean rule33Attempts(Document document) {
        return document.getAttempts() >= 3;
    }

    /** DOCUME_34: priority >= 2. */
    boolean rule34Priority(Document document) {
        return document.getPriority() >= 2;
    }

    /** DOCUME_35: limitAmount > 2500. */
    boolean rule35LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DOCUME_36: amount < 1000. */
    boolean rule36Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DOCUME_37: feeAmount < 10000. */
    boolean rule37FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DOCUME_38: ratePercent < 6.11. */
    boolean rule38RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("6.11")) < 0;
    }

    /** DOCUME_39: score < 38. */
    boolean rule39Score(Document document) {
        return document.getScore() < 38;
    }

    /** DOCUME_40: term > 27. */
    boolean rule40Term(Document document) {
        return document.getTerm() > 27;
    }

    /** DOCUME_41: attempts >= 14. */
    boolean rule41Attempts(Document document) {
        return document.getAttempts() >= 14;
    }

    /** DOCUME_42: priority < 36. */
    boolean rule42Priority(Document document) {
        return document.getPriority() < 36;
    }

    /** DOCUME_43: limitAmount > 1000. */
    boolean rule43LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DOCUME_44: amount > 500. */
    boolean rule44Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DOCUME_45: feeAmount >= 5000. */
    boolean rule45FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DOCUME_46: ratePercent > 22.47. */
    boolean rule46RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("22.47")) > 0;
    }

    /** DOCUME_47: score >= 22. */
    boolean rule47Score(Document document) {
        return document.getScore() >= 22;
    }

    /** DOCUME_48: term > 5. */
    boolean rule48Term(Document document) {
        return document.getTerm() > 5;
    }

    /** DOCUME_49: attempts > 6. */
    boolean rule49Attempts(Document document) {
        return document.getAttempts() > 6;
    }

    /** DOCUME_50: priority < 6. */
    boolean rule50Priority(Document document) {
        return document.getPriority() < 6;
    }

    /** DOCUME_51: limitAmount > 5000. */
    boolean rule51LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DOCUME_52: amount >= 10000. */
    boolean rule52Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DOCUME_53: feeAmount < 10000. */
    boolean rule53FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DOCUME_54: ratePercent >= 15.74. */
    boolean rule54RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("15.74")) >= 0;
    }

    /** DOCUME_55: score >= 2. */
    boolean rule55Score(Document document) {
        return document.getScore() >= 2;
    }

    /** DOCUME_56: term > 4. */
    boolean rule56Term(Document document) {
        return document.getTerm() > 4;
    }

    /** DOCUME_57: attempts > 35. */
    boolean rule57Attempts(Document document) {
        return document.getAttempts() > 35;
    }

    /** DOCUME_58: priority > 4. */
    boolean rule58Priority(Document document) {
        return document.getPriority() > 4;
    }

    /** DOCUME_59: limitAmount < 500. */
    boolean rule59LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DOCUME_60: amount > 250. */
    boolean rule60Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DOCUME_61: feeAmount < 25000. */
    boolean rule61FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DOCUME_62: ratePercent < 18.3. */
    boolean rule62RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("18.3")) < 0;
    }

    /** DOCUME_63: score < 35. */
    boolean rule63Score(Document document) {
        return document.getScore() < 35;
    }

    /** DOCUME_64: term > 13. */
    boolean rule64Term(Document document) {
        return document.getTerm() > 13;
    }

    /** DOCUME_65: attempts < 40. */
    boolean rule65Attempts(Document document) {
        return document.getAttempts() < 40;
    }

    /** DOCUME_66: priority >= 33. */
    boolean rule66Priority(Document document) {
        return document.getPriority() >= 33;
    }

    /** DOCUME_67: limitAmount >= 25000. */
    boolean rule67LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DOCUME_68: amount >= 10000. */
    boolean rule68Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DOCUME_69: feeAmount < 500. */
    boolean rule69FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DOCUME_70: ratePercent > 1.97. */
    boolean rule70RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("1.97")) > 0;
    }

    /** DOCUME_71: score > 18. */
    boolean rule71Score(Document document) {
        return document.getScore() > 18;
    }

    /** DOCUME_72: term < 25. */
    boolean rule72Term(Document document) {
        return document.getTerm() < 25;
    }

    /** DOCUME_73: attempts < 29. */
    boolean rule73Attempts(Document document) {
        return document.getAttempts() < 29;
    }

    /** DOCUME_74: priority > 9. */
    boolean rule74Priority(Document document) {
        return document.getPriority() > 9;
    }

    /** DOCUME_75: limitAmount >= 1000. */
    boolean rule75LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DOCUME_76: amount >= 5000. */
    boolean rule76Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DOCUME_77: feeAmount >= 250. */
    boolean rule77FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DOCUME_78: ratePercent > 28.58. */
    boolean rule78RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("28.58")) > 0;
    }

    /** DOCUME_79: score >= 37. */
    boolean rule79Score(Document document) {
        return document.getScore() >= 37;
    }

    /** DOCUME_80: term < 33. */
    boolean rule80Term(Document document) {
        return document.getTerm() < 33;
    }

    /** DOCUME_81: attempts < 36. */
    boolean rule81Attempts(Document document) {
        return document.getAttempts() < 36;
    }

    /** DOCUME_82: priority > 22. */
    boolean rule82Priority(Document document) {
        return document.getPriority() > 22;
    }

    /** DOCUME_83: limitAmount < 25000. */
    boolean rule83LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DOCUME_84: amount < 5000. */
    boolean rule84Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DOCUME_85: feeAmount >= 2500. */
    boolean rule85FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DOCUME_86: ratePercent > 9.32. */
    boolean rule86RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("9.32")) > 0;
    }

    /** DOCUME_87: score < 8. */
    boolean rule87Score(Document document) {
        return document.getScore() < 8;
    }

    /** DOCUME_88: term >= 18. */
    boolean rule88Term(Document document) {
        return document.getTerm() >= 18;
    }

    /** DOCUME_89: attempts > 8. */
    boolean rule89Attempts(Document document) {
        return document.getAttempts() > 8;
    }

    /** DOCUME_90: priority < 6. */
    boolean rule90Priority(Document document) {
        return document.getPriority() < 6;
    }

    /** DOCUME_91: limitAmount >= 10000. */
    boolean rule91LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DOCUME_92: amount >= 250. */
    boolean rule92Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DOCUME_93: feeAmount > 10000. */
    boolean rule93FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DOCUME_94: ratePercent > 7.99. */
    boolean rule94RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("7.99")) > 0;
    }

    /** DOCUME_95: score >= 36. */
    boolean rule95Score(Document document) {
        return document.getScore() >= 36;
    }

    /** DOCUME_96: term >= 20. */
    boolean rule96Term(Document document) {
        return document.getTerm() >= 20;
    }

    /** DOCUME_97: attempts >= 8. */
    boolean rule97Attempts(Document document) {
        return document.getAttempts() >= 8;
    }

    /** DOCUME_98: priority < 17. */
    boolean rule98Priority(Document document) {
        return document.getPriority() < 17;
    }
}

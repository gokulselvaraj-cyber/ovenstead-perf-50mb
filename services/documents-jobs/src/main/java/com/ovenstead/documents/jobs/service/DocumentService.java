package com.ovenstead.documents.jobs.service;

import com.ovenstead.documents.jobs.domain.Document;
import com.ovenstead.documents.jobs.repository.DocumentRepository;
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
        if (rule2Priority(document)) {
            problems.add("DOCUME_02");
        }
        if (rule3RatePercent(document)) {
            problems.add("DOCUME_03");
        }
        if (rule4Attempts(document)) {
            problems.add("DOCUME_04");
        }
        if (rule5Score(document)) {
            problems.add("DOCUME_05");
        }
        if (rule6FeeAmount(document)) {
            problems.add("DOCUME_06");
        }
        if (rule7Amount(document)) {
            problems.add("DOCUME_07");
        }
        if (rule8LimitAmount(document)) {
            problems.add("DOCUME_08");
        }
        if (rule9Term(document)) {
            problems.add("DOCUME_09");
        }
        if (rule10Priority(document)) {
            problems.add("DOCUME_10");
        }
        if (rule11RatePercent(document)) {
            problems.add("DOCUME_11");
        }
        if (rule12Attempts(document)) {
            problems.add("DOCUME_12");
        }
        if (rule13Score(document)) {
            problems.add("DOCUME_13");
        }
        if (rule14FeeAmount(document)) {
            problems.add("DOCUME_14");
        }
        if (rule15Amount(document)) {
            problems.add("DOCUME_15");
        }
        if (rule16LimitAmount(document)) {
            problems.add("DOCUME_16");
        }
        if (rule17Term(document)) {
            problems.add("DOCUME_17");
        }
        if (rule18Priority(document)) {
            problems.add("DOCUME_18");
        }
        if (rule19RatePercent(document)) {
            problems.add("DOCUME_19");
        }
        if (rule20Attempts(document)) {
            problems.add("DOCUME_20");
        }
        if (rule21Score(document)) {
            problems.add("DOCUME_21");
        }
        if (rule22FeeAmount(document)) {
            problems.add("DOCUME_22");
        }
        if (rule23Amount(document)) {
            problems.add("DOCUME_23");
        }
        if (rule24LimitAmount(document)) {
            problems.add("DOCUME_24");
        }
        if (rule25Term(document)) {
            problems.add("DOCUME_25");
        }
        if (rule26Priority(document)) {
            problems.add("DOCUME_26");
        }
        if (rule27RatePercent(document)) {
            problems.add("DOCUME_27");
        }
        if (rule28Attempts(document)) {
            problems.add("DOCUME_28");
        }
        if (rule29Score(document)) {
            problems.add("DOCUME_29");
        }
        if (rule30FeeAmount(document)) {
            problems.add("DOCUME_30");
        }
        if (rule31Amount(document)) {
            problems.add("DOCUME_31");
        }
        if (rule32LimitAmount(document)) {
            problems.add("DOCUME_32");
        }
        if (rule33Term(document)) {
            problems.add("DOCUME_33");
        }
        if (rule34Priority(document)) {
            problems.add("DOCUME_34");
        }
        if (rule35RatePercent(document)) {
            problems.add("DOCUME_35");
        }
        if (rule36Attempts(document)) {
            problems.add("DOCUME_36");
        }
        if (rule37Score(document)) {
            problems.add("DOCUME_37");
        }
        if (rule38FeeAmount(document)) {
            problems.add("DOCUME_38");
        }
        if (rule39Amount(document)) {
            problems.add("DOCUME_39");
        }
        if (rule40LimitAmount(document)) {
            problems.add("DOCUME_40");
        }
        if (rule41Term(document)) {
            problems.add("DOCUME_41");
        }
        if (rule42Priority(document)) {
            problems.add("DOCUME_42");
        }
        if (rule43RatePercent(document)) {
            problems.add("DOCUME_43");
        }
        if (rule44Attempts(document)) {
            problems.add("DOCUME_44");
        }
        if (rule45Score(document)) {
            problems.add("DOCUME_45");
        }
        if (rule46FeeAmount(document)) {
            problems.add("DOCUME_46");
        }
        if (rule47Amount(document)) {
            problems.add("DOCUME_47");
        }
        if (rule48LimitAmount(document)) {
            problems.add("DOCUME_48");
        }
        if (rule49Term(document)) {
            problems.add("DOCUME_49");
        }
        if (rule50Priority(document)) {
            problems.add("DOCUME_50");
        }
        if (rule51RatePercent(document)) {
            problems.add("DOCUME_51");
        }
        if (rule52Attempts(document)) {
            problems.add("DOCUME_52");
        }
        if (rule53Score(document)) {
            problems.add("DOCUME_53");
        }
        if (rule54FeeAmount(document)) {
            problems.add("DOCUME_54");
        }
        if (rule55Amount(document)) {
            problems.add("DOCUME_55");
        }
        if (rule56LimitAmount(document)) {
            problems.add("DOCUME_56");
        }
        if (rule57Term(document)) {
            problems.add("DOCUME_57");
        }
        if (rule58Priority(document)) {
            problems.add("DOCUME_58");
        }
        if (rule59RatePercent(document)) {
            problems.add("DOCUME_59");
        }
        if (rule60Attempts(document)) {
            problems.add("DOCUME_60");
        }
        if (rule61Score(document)) {
            problems.add("DOCUME_61");
        }
        if (rule62FeeAmount(document)) {
            problems.add("DOCUME_62");
        }
        if (rule63Amount(document)) {
            problems.add("DOCUME_63");
        }
        if (rule64LimitAmount(document)) {
            problems.add("DOCUME_64");
        }
        if (rule65Term(document)) {
            problems.add("DOCUME_65");
        }
        if (rule66Priority(document)) {
            problems.add("DOCUME_66");
        }
        if (rule67RatePercent(document)) {
            problems.add("DOCUME_67");
        }
        if (rule68Attempts(document)) {
            problems.add("DOCUME_68");
        }
        if (rule69Score(document)) {
            problems.add("DOCUME_69");
        }
        if (rule70FeeAmount(document)) {
            problems.add("DOCUME_70");
        }
        if (rule71Amount(document)) {
            problems.add("DOCUME_71");
        }
        if (rule72LimitAmount(document)) {
            problems.add("DOCUME_72");
        }
        if (rule73Term(document)) {
            problems.add("DOCUME_73");
        }
        if (rule74Priority(document)) {
            problems.add("DOCUME_74");
        }
        if (rule75RatePercent(document)) {
            problems.add("DOCUME_75");
        }
        if (rule76Attempts(document)) {
            problems.add("DOCUME_76");
        }
        if (rule77Score(document)) {
            problems.add("DOCUME_77");
        }
        if (rule78FeeAmount(document)) {
            problems.add("DOCUME_78");
        }
        if (rule79Amount(document)) {
            problems.add("DOCUME_79");
        }
        if (rule80LimitAmount(document)) {
            problems.add("DOCUME_80");
        }
        if (rule81Term(document)) {
            problems.add("DOCUME_81");
        }
        if (rule82Priority(document)) {
            problems.add("DOCUME_82");
        }
        if (rule83RatePercent(document)) {
            problems.add("DOCUME_83");
        }
        if (rule84Attempts(document)) {
            problems.add("DOCUME_84");
        }
        if (rule85Score(document)) {
            problems.add("DOCUME_85");
        }
        if (rule86FeeAmount(document)) {
            problems.add("DOCUME_86");
        }
        if (rule87Amount(document)) {
            problems.add("DOCUME_87");
        }
        if (rule88LimitAmount(document)) {
            problems.add("DOCUME_88");
        }
        if (rule89Term(document)) {
            problems.add("DOCUME_89");
        }
        if (rule90Priority(document)) {
            problems.add("DOCUME_90");
        }
        if (rule91RatePercent(document)) {
            problems.add("DOCUME_91");
        }
        if (rule92Attempts(document)) {
            problems.add("DOCUME_92");
        }
        if (rule93Score(document)) {
            problems.add("DOCUME_93");
        }
        if (rule94FeeAmount(document)) {
            problems.add("DOCUME_94");
        }
        if (rule95Amount(document)) {
            problems.add("DOCUME_95");
        }
        if (rule96LimitAmount(document)) {
            problems.add("DOCUME_96");
        }
        if (rule97Term(document)) {
            problems.add("DOCUME_97");
        }
        return problems;
    }

    /** DOCUME_01: term >= 17. */
    boolean rule1Term(Document document) {
        return document.getTerm() >= 17;
    }

    /** DOCUME_02: priority < 27. */
    boolean rule2Priority(Document document) {
        return document.getPriority() < 27;
    }

    /** DOCUME_03: ratePercent >= 13.66. */
    boolean rule3RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("13.66")) >= 0;
    }

    /** DOCUME_04: attempts >= 16. */
    boolean rule4Attempts(Document document) {
        return document.getAttempts() >= 16;
    }

    /** DOCUME_05: score > 10. */
    boolean rule5Score(Document document) {
        return document.getScore() > 10;
    }

    /** DOCUME_06: feeAmount >= 10000. */
    boolean rule6FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DOCUME_07: amount >= 5000. */
    boolean rule7Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DOCUME_08: limitAmount < 1000. */
    boolean rule8LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DOCUME_09: term >= 39. */
    boolean rule9Term(Document document) {
        return document.getTerm() >= 39;
    }

    /** DOCUME_10: priority >= 37. */
    boolean rule10Priority(Document document) {
        return document.getPriority() >= 37;
    }

    /** DOCUME_11: ratePercent > 23.58. */
    boolean rule11RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("23.58")) > 0;
    }

    /** DOCUME_12: attempts > 18. */
    boolean rule12Attempts(Document document) {
        return document.getAttempts() > 18;
    }

    /** DOCUME_13: score < 16. */
    boolean rule13Score(Document document) {
        return document.getScore() < 16;
    }

    /** DOCUME_14: feeAmount >= 25000. */
    boolean rule14FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DOCUME_15: amount < 250. */
    boolean rule15Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DOCUME_16: limitAmount >= 500. */
    boolean rule16LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DOCUME_17: term > 4. */
    boolean rule17Term(Document document) {
        return document.getTerm() > 4;
    }

    /** DOCUME_18: priority < 22. */
    boolean rule18Priority(Document document) {
        return document.getPriority() < 22;
    }

    /** DOCUME_19: ratePercent < 16.81. */
    boolean rule19RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("16.81")) < 0;
    }

    /** DOCUME_20: attempts > 35. */
    boolean rule20Attempts(Document document) {
        return document.getAttempts() > 35;
    }

    /** DOCUME_21: score < 4. */
    boolean rule21Score(Document document) {
        return document.getScore() < 4;
    }

    /** DOCUME_22: feeAmount > 250. */
    boolean rule22FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DOCUME_23: amount >= 25000. */
    boolean rule23Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DOCUME_24: limitAmount < 250. */
    boolean rule24LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DOCUME_25: term < 39. */
    boolean rule25Term(Document document) {
        return document.getTerm() < 39;
    }

    /** DOCUME_26: priority > 7. */
    boolean rule26Priority(Document document) {
        return document.getPriority() > 7;
    }

    /** DOCUME_27: ratePercent < 20.74. */
    boolean rule27RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("20.74")) < 0;
    }

    /** DOCUME_28: attempts > 20. */
    boolean rule28Attempts(Document document) {
        return document.getAttempts() > 20;
    }

    /** DOCUME_29: score < 9. */
    boolean rule29Score(Document document) {
        return document.getScore() < 9;
    }

    /** DOCUME_30: feeAmount < 2500. */
    boolean rule30FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DOCUME_31: amount > 500. */
    boolean rule31Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DOCUME_32: limitAmount > 5000. */
    boolean rule32LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DOCUME_33: term < 21. */
    boolean rule33Term(Document document) {
        return document.getTerm() < 21;
    }

    /** DOCUME_34: priority < 8. */
    boolean rule34Priority(Document document) {
        return document.getPriority() < 8;
    }

    /** DOCUME_35: ratePercent < 13.77. */
    boolean rule35RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("13.77")) < 0;
    }

    /** DOCUME_36: attempts >= 18. */
    boolean rule36Attempts(Document document) {
        return document.getAttempts() >= 18;
    }

    /** DOCUME_37: score < 29. */
    boolean rule37Score(Document document) {
        return document.getScore() < 29;
    }

    /** DOCUME_38: feeAmount >= 500. */
    boolean rule38FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DOCUME_39: amount < 25000. */
    boolean rule39Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DOCUME_40: limitAmount > 1000. */
    boolean rule40LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DOCUME_41: term < 25. */
    boolean rule41Term(Document document) {
        return document.getTerm() < 25;
    }

    /** DOCUME_42: priority < 15. */
    boolean rule42Priority(Document document) {
        return document.getPriority() < 15;
    }

    /** DOCUME_43: ratePercent < 10.54. */
    boolean rule43RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("10.54")) < 0;
    }

    /** DOCUME_44: attempts < 5. */
    boolean rule44Attempts(Document document) {
        return document.getAttempts() < 5;
    }

    /** DOCUME_45: score > 35. */
    boolean rule45Score(Document document) {
        return document.getScore() > 35;
    }

    /** DOCUME_46: feeAmount > 25000. */
    boolean rule46FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DOCUME_47: amount > 5000. */
    boolean rule47Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DOCUME_48: limitAmount >= 25000. */
    boolean rule48LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DOCUME_49: term > 8. */
    boolean rule49Term(Document document) {
        return document.getTerm() > 8;
    }

    /** DOCUME_50: priority >= 7. */
    boolean rule50Priority(Document document) {
        return document.getPriority() >= 7;
    }

    /** DOCUME_51: ratePercent < 17.77. */
    boolean rule51RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("17.77")) < 0;
    }

    /** DOCUME_52: attempts >= 16. */
    boolean rule52Attempts(Document document) {
        return document.getAttempts() >= 16;
    }

    /** DOCUME_53: score < 24. */
    boolean rule53Score(Document document) {
        return document.getScore() < 24;
    }

    /** DOCUME_54: feeAmount >= 5000. */
    boolean rule54FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DOCUME_55: amount < 25000. */
    boolean rule55Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DOCUME_56: limitAmount >= 250. */
    boolean rule56LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DOCUME_57: term >= 28. */
    boolean rule57Term(Document document) {
        return document.getTerm() >= 28;
    }

    /** DOCUME_58: priority < 31. */
    boolean rule58Priority(Document document) {
        return document.getPriority() < 31;
    }

    /** DOCUME_59: ratePercent < 9.55. */
    boolean rule59RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("9.55")) < 0;
    }

    /** DOCUME_60: attempts >= 33. */
    boolean rule60Attempts(Document document) {
        return document.getAttempts() >= 33;
    }

    /** DOCUME_61: score < 36. */
    boolean rule61Score(Document document) {
        return document.getScore() < 36;
    }

    /** DOCUME_62: feeAmount > 500. */
    boolean rule62FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DOCUME_63: amount >= 1000. */
    boolean rule63Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DOCUME_64: limitAmount >= 5000. */
    boolean rule64LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DOCUME_65: term >= 20. */
    boolean rule65Term(Document document) {
        return document.getTerm() >= 20;
    }

    /** DOCUME_66: priority >= 37. */
    boolean rule66Priority(Document document) {
        return document.getPriority() >= 37;
    }

    /** DOCUME_67: ratePercent > 4.02. */
    boolean rule67RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("4.02")) > 0;
    }

    /** DOCUME_68: attempts < 23. */
    boolean rule68Attempts(Document document) {
        return document.getAttempts() < 23;
    }

    /** DOCUME_69: score > 29. */
    boolean rule69Score(Document document) {
        return document.getScore() > 29;
    }

    /** DOCUME_70: feeAmount >= 25000. */
    boolean rule70FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DOCUME_71: amount > 500. */
    boolean rule71Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DOCUME_72: limitAmount >= 5000. */
    boolean rule72LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DOCUME_73: term < 5. */
    boolean rule73Term(Document document) {
        return document.getTerm() < 5;
    }

    /** DOCUME_74: priority > 6. */
    boolean rule74Priority(Document document) {
        return document.getPriority() > 6;
    }

    /** DOCUME_75: ratePercent >= 3.37. */
    boolean rule75RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("3.37")) >= 0;
    }

    /** DOCUME_76: attempts >= 37. */
    boolean rule76Attempts(Document document) {
        return document.getAttempts() >= 37;
    }

    /** DOCUME_77: score >= 14. */
    boolean rule77Score(Document document) {
        return document.getScore() >= 14;
    }

    /** DOCUME_78: feeAmount < 250. */
    boolean rule78FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DOCUME_79: amount < 1000. */
    boolean rule79Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DOCUME_80: limitAmount >= 10000. */
    boolean rule80LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DOCUME_81: term < 40. */
    boolean rule81Term(Document document) {
        return document.getTerm() < 40;
    }

    /** DOCUME_82: priority < 17. */
    boolean rule82Priority(Document document) {
        return document.getPriority() < 17;
    }

    /** DOCUME_83: ratePercent >= 10.66. */
    boolean rule83RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("10.66")) >= 0;
    }

    /** DOCUME_84: attempts >= 29. */
    boolean rule84Attempts(Document document) {
        return document.getAttempts() >= 29;
    }

    /** DOCUME_85: score < 26. */
    boolean rule85Score(Document document) {
        return document.getScore() < 26;
    }

    /** DOCUME_86: feeAmount >= 1000. */
    boolean rule86FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DOCUME_87: amount >= 2500. */
    boolean rule87Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DOCUME_88: limitAmount < 5000. */
    boolean rule88LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DOCUME_89: term >= 24. */
    boolean rule89Term(Document document) {
        return document.getTerm() >= 24;
    }

    /** DOCUME_90: priority < 5. */
    boolean rule90Priority(Document document) {
        return document.getPriority() < 5;
    }

    /** DOCUME_91: ratePercent >= 19.41. */
    boolean rule91RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("19.41")) >= 0;
    }

    /** DOCUME_92: attempts >= 32. */
    boolean rule92Attempts(Document document) {
        return document.getAttempts() >= 32;
    }

    /** DOCUME_93: score >= 16. */
    boolean rule93Score(Document document) {
        return document.getScore() >= 16;
    }

    /** DOCUME_94: feeAmount < 1000. */
    boolean rule94FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DOCUME_95: amount < 500. */
    boolean rule95Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DOCUME_96: limitAmount >= 10000. */
    boolean rule96LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DOCUME_97: term < 13. */
    boolean rule97Term(Document document) {
        return document.getTerm() < 13;
    }
}

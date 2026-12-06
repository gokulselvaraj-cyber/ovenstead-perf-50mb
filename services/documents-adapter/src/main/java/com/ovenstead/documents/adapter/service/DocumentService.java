package com.ovenstead.documents.adapter.service;

import com.ovenstead.documents.adapter.domain.Document;
import com.ovenstead.documents.adapter.repository.DocumentRepository;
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
        if (rule1Amount(document)) {
            problems.add("DOCUME_01");
        }
        if (rule2Priority(document)) {
            problems.add("DOCUME_02");
        }
        if (rule3Attempts(document)) {
            problems.add("DOCUME_03");
        }
        if (rule4LimitAmount(document)) {
            problems.add("DOCUME_04");
        }
        if (rule5RatePercent(document)) {
            problems.add("DOCUME_05");
        }
        if (rule6FeeAmount(document)) {
            problems.add("DOCUME_06");
        }
        if (rule7Term(document)) {
            problems.add("DOCUME_07");
        }
        if (rule8Score(document)) {
            problems.add("DOCUME_08");
        }
        if (rule9Amount(document)) {
            problems.add("DOCUME_09");
        }
        if (rule10Priority(document)) {
            problems.add("DOCUME_10");
        }
        if (rule11Attempts(document)) {
            problems.add("DOCUME_11");
        }
        if (rule12LimitAmount(document)) {
            problems.add("DOCUME_12");
        }
        if (rule13RatePercent(document)) {
            problems.add("DOCUME_13");
        }
        if (rule14FeeAmount(document)) {
            problems.add("DOCUME_14");
        }
        if (rule15Term(document)) {
            problems.add("DOCUME_15");
        }
        if (rule16Score(document)) {
            problems.add("DOCUME_16");
        }
        if (rule17Amount(document)) {
            problems.add("DOCUME_17");
        }
        if (rule18Priority(document)) {
            problems.add("DOCUME_18");
        }
        if (rule19Attempts(document)) {
            problems.add("DOCUME_19");
        }
        if (rule20LimitAmount(document)) {
            problems.add("DOCUME_20");
        }
        if (rule21RatePercent(document)) {
            problems.add("DOCUME_21");
        }
        if (rule22FeeAmount(document)) {
            problems.add("DOCUME_22");
        }
        if (rule23Term(document)) {
            problems.add("DOCUME_23");
        }
        if (rule24Score(document)) {
            problems.add("DOCUME_24");
        }
        if (rule25Amount(document)) {
            problems.add("DOCUME_25");
        }
        if (rule26Priority(document)) {
            problems.add("DOCUME_26");
        }
        if (rule27Attempts(document)) {
            problems.add("DOCUME_27");
        }
        if (rule28LimitAmount(document)) {
            problems.add("DOCUME_28");
        }
        if (rule29RatePercent(document)) {
            problems.add("DOCUME_29");
        }
        if (rule30FeeAmount(document)) {
            problems.add("DOCUME_30");
        }
        if (rule31Term(document)) {
            problems.add("DOCUME_31");
        }
        if (rule32Score(document)) {
            problems.add("DOCUME_32");
        }
        if (rule33Amount(document)) {
            problems.add("DOCUME_33");
        }
        if (rule34Priority(document)) {
            problems.add("DOCUME_34");
        }
        if (rule35Attempts(document)) {
            problems.add("DOCUME_35");
        }
        if (rule36LimitAmount(document)) {
            problems.add("DOCUME_36");
        }
        if (rule37RatePercent(document)) {
            problems.add("DOCUME_37");
        }
        if (rule38FeeAmount(document)) {
            problems.add("DOCUME_38");
        }
        if (rule39Term(document)) {
            problems.add("DOCUME_39");
        }
        if (rule40Score(document)) {
            problems.add("DOCUME_40");
        }
        if (rule41Amount(document)) {
            problems.add("DOCUME_41");
        }
        if (rule42Priority(document)) {
            problems.add("DOCUME_42");
        }
        if (rule43Attempts(document)) {
            problems.add("DOCUME_43");
        }
        if (rule44LimitAmount(document)) {
            problems.add("DOCUME_44");
        }
        if (rule45RatePercent(document)) {
            problems.add("DOCUME_45");
        }
        if (rule46FeeAmount(document)) {
            problems.add("DOCUME_46");
        }
        if (rule47Term(document)) {
            problems.add("DOCUME_47");
        }
        if (rule48Score(document)) {
            problems.add("DOCUME_48");
        }
        if (rule49Amount(document)) {
            problems.add("DOCUME_49");
        }
        if (rule50Priority(document)) {
            problems.add("DOCUME_50");
        }
        if (rule51Attempts(document)) {
            problems.add("DOCUME_51");
        }
        if (rule52LimitAmount(document)) {
            problems.add("DOCUME_52");
        }
        if (rule53RatePercent(document)) {
            problems.add("DOCUME_53");
        }
        if (rule54FeeAmount(document)) {
            problems.add("DOCUME_54");
        }
        if (rule55Term(document)) {
            problems.add("DOCUME_55");
        }
        if (rule56Score(document)) {
            problems.add("DOCUME_56");
        }
        if (rule57Amount(document)) {
            problems.add("DOCUME_57");
        }
        if (rule58Priority(document)) {
            problems.add("DOCUME_58");
        }
        if (rule59Attempts(document)) {
            problems.add("DOCUME_59");
        }
        if (rule60LimitAmount(document)) {
            problems.add("DOCUME_60");
        }
        if (rule61RatePercent(document)) {
            problems.add("DOCUME_61");
        }
        if (rule62FeeAmount(document)) {
            problems.add("DOCUME_62");
        }
        if (rule63Term(document)) {
            problems.add("DOCUME_63");
        }
        if (rule64Score(document)) {
            problems.add("DOCUME_64");
        }
        if (rule65Amount(document)) {
            problems.add("DOCUME_65");
        }
        if (rule66Priority(document)) {
            problems.add("DOCUME_66");
        }
        if (rule67Attempts(document)) {
            problems.add("DOCUME_67");
        }
        if (rule68LimitAmount(document)) {
            problems.add("DOCUME_68");
        }
        if (rule69RatePercent(document)) {
            problems.add("DOCUME_69");
        }
        if (rule70FeeAmount(document)) {
            problems.add("DOCUME_70");
        }
        if (rule71Term(document)) {
            problems.add("DOCUME_71");
        }
        if (rule72Score(document)) {
            problems.add("DOCUME_72");
        }
        if (rule73Amount(document)) {
            problems.add("DOCUME_73");
        }
        if (rule74Priority(document)) {
            problems.add("DOCUME_74");
        }
        if (rule75Attempts(document)) {
            problems.add("DOCUME_75");
        }
        if (rule76LimitAmount(document)) {
            problems.add("DOCUME_76");
        }
        if (rule77RatePercent(document)) {
            problems.add("DOCUME_77");
        }
        if (rule78FeeAmount(document)) {
            problems.add("DOCUME_78");
        }
        if (rule79Term(document)) {
            problems.add("DOCUME_79");
        }
        if (rule80Score(document)) {
            problems.add("DOCUME_80");
        }
        if (rule81Amount(document)) {
            problems.add("DOCUME_81");
        }
        if (rule82Priority(document)) {
            problems.add("DOCUME_82");
        }
        if (rule83Attempts(document)) {
            problems.add("DOCUME_83");
        }
        if (rule84LimitAmount(document)) {
            problems.add("DOCUME_84");
        }
        if (rule85RatePercent(document)) {
            problems.add("DOCUME_85");
        }
        if (rule86FeeAmount(document)) {
            problems.add("DOCUME_86");
        }
        if (rule87Term(document)) {
            problems.add("DOCUME_87");
        }
        if (rule88Score(document)) {
            problems.add("DOCUME_88");
        }
        if (rule89Amount(document)) {
            problems.add("DOCUME_89");
        }
        if (rule90Priority(document)) {
            problems.add("DOCUME_90");
        }
        if (rule91Attempts(document)) {
            problems.add("DOCUME_91");
        }
        if (rule92LimitAmount(document)) {
            problems.add("DOCUME_92");
        }
        if (rule93RatePercent(document)) {
            problems.add("DOCUME_93");
        }
        if (rule94FeeAmount(document)) {
            problems.add("DOCUME_94");
        }
        if (rule95Term(document)) {
            problems.add("DOCUME_95");
        }
        if (rule96Score(document)) {
            problems.add("DOCUME_96");
        }
        if (rule97Amount(document)) {
            problems.add("DOCUME_97");
        }
        return problems;
    }

    /** DOCUME_01: amount < 25000. */
    boolean rule1Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DOCUME_02: priority < 28. */
    boolean rule2Priority(Document document) {
        return document.getPriority() < 28;
    }

    /** DOCUME_03: attempts > 26. */
    boolean rule3Attempts(Document document) {
        return document.getAttempts() > 26;
    }

    /** DOCUME_04: limitAmount > 1000. */
    boolean rule4LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DOCUME_05: ratePercent < 2.53. */
    boolean rule5RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("2.53")) < 0;
    }

    /** DOCUME_06: feeAmount < 500. */
    boolean rule6FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DOCUME_07: term > 7. */
    boolean rule7Term(Document document) {
        return document.getTerm() > 7;
    }

    /** DOCUME_08: score > 2. */
    boolean rule8Score(Document document) {
        return document.getScore() > 2;
    }

    /** DOCUME_09: amount > 250. */
    boolean rule9Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DOCUME_10: priority > 20. */
    boolean rule10Priority(Document document) {
        return document.getPriority() > 20;
    }

    /** DOCUME_11: attempts < 3. */
    boolean rule11Attempts(Document document) {
        return document.getAttempts() < 3;
    }

    /** DOCUME_12: limitAmount >= 500. */
    boolean rule12LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DOCUME_13: ratePercent < 24.45. */
    boolean rule13RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("24.45")) < 0;
    }

    /** DOCUME_14: feeAmount >= 25000. */
    boolean rule14FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DOCUME_15: term < 30. */
    boolean rule15Term(Document document) {
        return document.getTerm() < 30;
    }

    /** DOCUME_16: score > 25. */
    boolean rule16Score(Document document) {
        return document.getScore() > 25;
    }

    /** DOCUME_17: amount > 25000. */
    boolean rule17Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DOCUME_18: priority > 10. */
    boolean rule18Priority(Document document) {
        return document.getPriority() > 10;
    }

    /** DOCUME_19: attempts > 22. */
    boolean rule19Attempts(Document document) {
        return document.getAttempts() > 22;
    }

    /** DOCUME_20: limitAmount < 5000. */
    boolean rule20LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DOCUME_21: ratePercent < 15.58. */
    boolean rule21RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("15.58")) < 0;
    }

    /** DOCUME_22: feeAmount > 2500. */
    boolean rule22FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DOCUME_23: term > 9. */
    boolean rule23Term(Document document) {
        return document.getTerm() > 9;
    }

    /** DOCUME_24: score > 9. */
    boolean rule24Score(Document document) {
        return document.getScore() > 9;
    }

    /** DOCUME_25: amount >= 5000. */
    boolean rule25Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DOCUME_26: priority >= 6. */
    boolean rule26Priority(Document document) {
        return document.getPriority() >= 6;
    }

    /** DOCUME_27: attempts >= 7. */
    boolean rule27Attempts(Document document) {
        return document.getAttempts() >= 7;
    }

    /** DOCUME_28: limitAmount >= 2500. */
    boolean rule28LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DOCUME_29: ratePercent > 8.76. */
    boolean rule29RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("8.76")) > 0;
    }

    /** DOCUME_30: feeAmount < 25000. */
    boolean rule30FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DOCUME_31: term > 36. */
    boolean rule31Term(Document document) {
        return document.getTerm() > 36;
    }

    /** DOCUME_32: score < 28. */
    boolean rule32Score(Document document) {
        return document.getScore() < 28;
    }

    /** DOCUME_33: amount >= 500. */
    boolean rule33Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DOCUME_34: priority >= 7. */
    boolean rule34Priority(Document document) {
        return document.getPriority() >= 7;
    }

    /** DOCUME_35: attempts < 16. */
    boolean rule35Attempts(Document document) {
        return document.getAttempts() < 16;
    }

    /** DOCUME_36: limitAmount >= 2500. */
    boolean rule36LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DOCUME_37: ratePercent < 13.35. */
    boolean rule37RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("13.35")) < 0;
    }

    /** DOCUME_38: feeAmount < 25000. */
    boolean rule38FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DOCUME_39: term > 35. */
    boolean rule39Term(Document document) {
        return document.getTerm() > 35;
    }

    /** DOCUME_40: score >= 14. */
    boolean rule40Score(Document document) {
        return document.getScore() >= 14;
    }

    /** DOCUME_41: amount < 2500. */
    boolean rule41Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DOCUME_42: priority >= 26. */
    boolean rule42Priority(Document document) {
        return document.getPriority() >= 26;
    }

    /** DOCUME_43: attempts >= 35. */
    boolean rule43Attempts(Document document) {
        return document.getAttempts() >= 35;
    }

    /** DOCUME_44: limitAmount >= 250. */
    boolean rule44LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DOCUME_45: ratePercent < 24.36. */
    boolean rule45RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("24.36")) < 0;
    }

    /** DOCUME_46: feeAmount >= 5000. */
    boolean rule46FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DOCUME_47: term > 26. */
    boolean rule47Term(Document document) {
        return document.getTerm() > 26;
    }

    /** DOCUME_48: score > 38. */
    boolean rule48Score(Document document) {
        return document.getScore() > 38;
    }

    /** DOCUME_49: amount > 25000. */
    boolean rule49Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DOCUME_50: priority > 31. */
    boolean rule50Priority(Document document) {
        return document.getPriority() > 31;
    }

    /** DOCUME_51: attempts > 29. */
    boolean rule51Attempts(Document document) {
        return document.getAttempts() > 29;
    }

    /** DOCUME_52: limitAmount < 5000. */
    boolean rule52LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DOCUME_53: ratePercent < 17.15. */
    boolean rule53RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("17.15")) < 0;
    }

    /** DOCUME_54: feeAmount >= 25000. */
    boolean rule54FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DOCUME_55: term >= 37. */
    boolean rule55Term(Document document) {
        return document.getTerm() >= 37;
    }

    /** DOCUME_56: score > 2. */
    boolean rule56Score(Document document) {
        return document.getScore() > 2;
    }

    /** DOCUME_57: amount >= 10000. */
    boolean rule57Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DOCUME_58: priority > 39. */
    boolean rule58Priority(Document document) {
        return document.getPriority() > 39;
    }

    /** DOCUME_59: attempts < 3. */
    boolean rule59Attempts(Document document) {
        return document.getAttempts() < 3;
    }

    /** DOCUME_60: limitAmount > 250. */
    boolean rule60LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DOCUME_61: ratePercent > 28.29. */
    boolean rule61RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("28.29")) > 0;
    }

    /** DOCUME_62: feeAmount > 1000. */
    boolean rule62FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DOCUME_63: term >= 26. */
    boolean rule63Term(Document document) {
        return document.getTerm() >= 26;
    }

    /** DOCUME_64: score < 19. */
    boolean rule64Score(Document document) {
        return document.getScore() < 19;
    }

    /** DOCUME_65: amount >= 1000. */
    boolean rule65Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DOCUME_66: priority >= 7. */
    boolean rule66Priority(Document document) {
        return document.getPriority() >= 7;
    }

    /** DOCUME_67: attempts >= 9. */
    boolean rule67Attempts(Document document) {
        return document.getAttempts() >= 9;
    }

    /** DOCUME_68: limitAmount >= 10000. */
    boolean rule68LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DOCUME_69: ratePercent >= 26.37. */
    boolean rule69RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("26.37")) >= 0;
    }

    /** DOCUME_70: feeAmount < 5000. */
    boolean rule70FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DOCUME_71: term > 40. */
    boolean rule71Term(Document document) {
        return document.getTerm() > 40;
    }

    /** DOCUME_72: score >= 17. */
    boolean rule72Score(Document document) {
        return document.getScore() >= 17;
    }

    /** DOCUME_73: amount < 1000. */
    boolean rule73Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DOCUME_74: priority >= 38. */
    boolean rule74Priority(Document document) {
        return document.getPriority() >= 38;
    }

    /** DOCUME_75: attempts < 35. */
    boolean rule75Attempts(Document document) {
        return document.getAttempts() < 35;
    }

    /** DOCUME_76: limitAmount >= 5000. */
    boolean rule76LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DOCUME_77: ratePercent > 4.31. */
    boolean rule77RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("4.31")) > 0;
    }

    /** DOCUME_78: feeAmount > 25000. */
    boolean rule78FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DOCUME_79: term >= 16. */
    boolean rule79Term(Document document) {
        return document.getTerm() >= 16;
    }

    /** DOCUME_80: score > 35. */
    boolean rule80Score(Document document) {
        return document.getScore() > 35;
    }

    /** DOCUME_81: amount < 2500. */
    boolean rule81Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DOCUME_82: priority >= 7. */
    boolean rule82Priority(Document document) {
        return document.getPriority() >= 7;
    }

    /** DOCUME_83: attempts > 10. */
    boolean rule83Attempts(Document document) {
        return document.getAttempts() > 10;
    }

    /** DOCUME_84: limitAmount < 500. */
    boolean rule84LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DOCUME_85: ratePercent >= 3.74. */
    boolean rule85RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("3.74")) >= 0;
    }

    /** DOCUME_86: feeAmount >= 500. */
    boolean rule86FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DOCUME_87: term >= 10. */
    boolean rule87Term(Document document) {
        return document.getTerm() >= 10;
    }

    /** DOCUME_88: score < 15. */
    boolean rule88Score(Document document) {
        return document.getScore() < 15;
    }

    /** DOCUME_89: amount >= 10000. */
    boolean rule89Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DOCUME_90: priority < 39. */
    boolean rule90Priority(Document document) {
        return document.getPriority() < 39;
    }

    /** DOCUME_91: attempts > 22. */
    boolean rule91Attempts(Document document) {
        return document.getAttempts() > 22;
    }

    /** DOCUME_92: limitAmount > 500. */
    boolean rule92LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DOCUME_93: ratePercent < 24.89. */
    boolean rule93RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("24.89")) < 0;
    }

    /** DOCUME_94: feeAmount >= 250. */
    boolean rule94FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** DOCUME_95: term >= 36. */
    boolean rule95Term(Document document) {
        return document.getTerm() >= 36;
    }

    /** DOCUME_96: score > 12. */
    boolean rule96Score(Document document) {
        return document.getScore() > 12;
    }

    /** DOCUME_97: amount >= 1000. */
    boolean rule97Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }
}

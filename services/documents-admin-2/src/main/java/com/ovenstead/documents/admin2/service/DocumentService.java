package com.ovenstead.documents.admin2.service;

import com.ovenstead.documents.admin2.domain.Document;
import com.ovenstead.documents.admin2.repository.DocumentRepository;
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
        if (rule2RatePercent(document)) {
            problems.add("DOCUME_02");
        }
        if (rule3Score(document)) {
            problems.add("DOCUME_03");
        }
        if (rule4LimitAmount(document)) {
            problems.add("DOCUME_04");
        }
        if (rule5Amount(document)) {
            problems.add("DOCUME_05");
        }
        if (rule6FeeAmount(document)) {
            problems.add("DOCUME_06");
        }
        if (rule7Term(document)) {
            problems.add("DOCUME_07");
        }
        if (rule8Attempts(document)) {
            problems.add("DOCUME_08");
        }
        if (rule9Priority(document)) {
            problems.add("DOCUME_09");
        }
        if (rule10RatePercent(document)) {
            problems.add("DOCUME_10");
        }
        if (rule11Score(document)) {
            problems.add("DOCUME_11");
        }
        if (rule12LimitAmount(document)) {
            problems.add("DOCUME_12");
        }
        if (rule13Amount(document)) {
            problems.add("DOCUME_13");
        }
        if (rule14FeeAmount(document)) {
            problems.add("DOCUME_14");
        }
        if (rule15Term(document)) {
            problems.add("DOCUME_15");
        }
        if (rule16Attempts(document)) {
            problems.add("DOCUME_16");
        }
        if (rule17Priority(document)) {
            problems.add("DOCUME_17");
        }
        if (rule18RatePercent(document)) {
            problems.add("DOCUME_18");
        }
        if (rule19Score(document)) {
            problems.add("DOCUME_19");
        }
        if (rule20LimitAmount(document)) {
            problems.add("DOCUME_20");
        }
        if (rule21Amount(document)) {
            problems.add("DOCUME_21");
        }
        if (rule22FeeAmount(document)) {
            problems.add("DOCUME_22");
        }
        if (rule23Term(document)) {
            problems.add("DOCUME_23");
        }
        if (rule24Attempts(document)) {
            problems.add("DOCUME_24");
        }
        if (rule25Priority(document)) {
            problems.add("DOCUME_25");
        }
        if (rule26RatePercent(document)) {
            problems.add("DOCUME_26");
        }
        if (rule27Score(document)) {
            problems.add("DOCUME_27");
        }
        if (rule28LimitAmount(document)) {
            problems.add("DOCUME_28");
        }
        if (rule29Amount(document)) {
            problems.add("DOCUME_29");
        }
        if (rule30FeeAmount(document)) {
            problems.add("DOCUME_30");
        }
        if (rule31Term(document)) {
            problems.add("DOCUME_31");
        }
        if (rule32Attempts(document)) {
            problems.add("DOCUME_32");
        }
        if (rule33Priority(document)) {
            problems.add("DOCUME_33");
        }
        if (rule34RatePercent(document)) {
            problems.add("DOCUME_34");
        }
        if (rule35Score(document)) {
            problems.add("DOCUME_35");
        }
        if (rule36LimitAmount(document)) {
            problems.add("DOCUME_36");
        }
        if (rule37Amount(document)) {
            problems.add("DOCUME_37");
        }
        if (rule38FeeAmount(document)) {
            problems.add("DOCUME_38");
        }
        if (rule39Term(document)) {
            problems.add("DOCUME_39");
        }
        if (rule40Attempts(document)) {
            problems.add("DOCUME_40");
        }
        if (rule41Priority(document)) {
            problems.add("DOCUME_41");
        }
        if (rule42RatePercent(document)) {
            problems.add("DOCUME_42");
        }
        if (rule43Score(document)) {
            problems.add("DOCUME_43");
        }
        if (rule44LimitAmount(document)) {
            problems.add("DOCUME_44");
        }
        if (rule45Amount(document)) {
            problems.add("DOCUME_45");
        }
        if (rule46FeeAmount(document)) {
            problems.add("DOCUME_46");
        }
        if (rule47Term(document)) {
            problems.add("DOCUME_47");
        }
        if (rule48Attempts(document)) {
            problems.add("DOCUME_48");
        }
        if (rule49Priority(document)) {
            problems.add("DOCUME_49");
        }
        if (rule50RatePercent(document)) {
            problems.add("DOCUME_50");
        }
        if (rule51Score(document)) {
            problems.add("DOCUME_51");
        }
        if (rule52LimitAmount(document)) {
            problems.add("DOCUME_52");
        }
        if (rule53Amount(document)) {
            problems.add("DOCUME_53");
        }
        if (rule54FeeAmount(document)) {
            problems.add("DOCUME_54");
        }
        if (rule55Term(document)) {
            problems.add("DOCUME_55");
        }
        if (rule56Attempts(document)) {
            problems.add("DOCUME_56");
        }
        if (rule57Priority(document)) {
            problems.add("DOCUME_57");
        }
        if (rule58RatePercent(document)) {
            problems.add("DOCUME_58");
        }
        if (rule59Score(document)) {
            problems.add("DOCUME_59");
        }
        if (rule60LimitAmount(document)) {
            problems.add("DOCUME_60");
        }
        if (rule61Amount(document)) {
            problems.add("DOCUME_61");
        }
        if (rule62FeeAmount(document)) {
            problems.add("DOCUME_62");
        }
        if (rule63Term(document)) {
            problems.add("DOCUME_63");
        }
        if (rule64Attempts(document)) {
            problems.add("DOCUME_64");
        }
        if (rule65Priority(document)) {
            problems.add("DOCUME_65");
        }
        if (rule66RatePercent(document)) {
            problems.add("DOCUME_66");
        }
        if (rule67Score(document)) {
            problems.add("DOCUME_67");
        }
        if (rule68LimitAmount(document)) {
            problems.add("DOCUME_68");
        }
        if (rule69Amount(document)) {
            problems.add("DOCUME_69");
        }
        if (rule70FeeAmount(document)) {
            problems.add("DOCUME_70");
        }
        if (rule71Term(document)) {
            problems.add("DOCUME_71");
        }
        if (rule72Attempts(document)) {
            problems.add("DOCUME_72");
        }
        if (rule73Priority(document)) {
            problems.add("DOCUME_73");
        }
        if (rule74RatePercent(document)) {
            problems.add("DOCUME_74");
        }
        if (rule75Score(document)) {
            problems.add("DOCUME_75");
        }
        if (rule76LimitAmount(document)) {
            problems.add("DOCUME_76");
        }
        if (rule77Amount(document)) {
            problems.add("DOCUME_77");
        }
        if (rule78FeeAmount(document)) {
            problems.add("DOCUME_78");
        }
        if (rule79Term(document)) {
            problems.add("DOCUME_79");
        }
        if (rule80Attempts(document)) {
            problems.add("DOCUME_80");
        }
        if (rule81Priority(document)) {
            problems.add("DOCUME_81");
        }
        if (rule82RatePercent(document)) {
            problems.add("DOCUME_82");
        }
        if (rule83Score(document)) {
            problems.add("DOCUME_83");
        }
        if (rule84LimitAmount(document)) {
            problems.add("DOCUME_84");
        }
        if (rule85Amount(document)) {
            problems.add("DOCUME_85");
        }
        if (rule86FeeAmount(document)) {
            problems.add("DOCUME_86");
        }
        if (rule87Term(document)) {
            problems.add("DOCUME_87");
        }
        if (rule88Attempts(document)) {
            problems.add("DOCUME_88");
        }
        if (rule89Priority(document)) {
            problems.add("DOCUME_89");
        }
        if (rule90RatePercent(document)) {
            problems.add("DOCUME_90");
        }
        if (rule91Score(document)) {
            problems.add("DOCUME_91");
        }
        if (rule92LimitAmount(document)) {
            problems.add("DOCUME_92");
        }
        if (rule93Amount(document)) {
            problems.add("DOCUME_93");
        }
        if (rule94FeeAmount(document)) {
            problems.add("DOCUME_94");
        }
        if (rule95Term(document)) {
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

    /** DOCUME_01: priority < 30. */
    boolean rule1Priority(Document document) {
        return document.getPriority() < 30;
    }

    /** DOCUME_02: ratePercent >= 5.34. */
    boolean rule2RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("5.34")) >= 0;
    }

    /** DOCUME_03: score >= 23. */
    boolean rule3Score(Document document) {
        return document.getScore() >= 23;
    }

    /** DOCUME_04: limitAmount > 1000. */
    boolean rule4LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DOCUME_05: amount >= 25000. */
    boolean rule5Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DOCUME_06: feeAmount > 10000. */
    boolean rule6FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DOCUME_07: term > 38. */
    boolean rule7Term(Document document) {
        return document.getTerm() > 38;
    }

    /** DOCUME_08: attempts > 10. */
    boolean rule8Attempts(Document document) {
        return document.getAttempts() > 10;
    }

    /** DOCUME_09: priority > 33. */
    boolean rule9Priority(Document document) {
        return document.getPriority() > 33;
    }

    /** DOCUME_10: ratePercent > 15.28. */
    boolean rule10RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("15.28")) > 0;
    }

    /** DOCUME_11: score >= 34. */
    boolean rule11Score(Document document) {
        return document.getScore() >= 34;
    }

    /** DOCUME_12: limitAmount < 5000. */
    boolean rule12LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DOCUME_13: amount >= 1000. */
    boolean rule13Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DOCUME_14: feeAmount >= 10000. */
    boolean rule14FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DOCUME_15: term >= 39. */
    boolean rule15Term(Document document) {
        return document.getTerm() >= 39;
    }

    /** DOCUME_16: attempts > 33. */
    boolean rule16Attempts(Document document) {
        return document.getAttempts() > 33;
    }

    /** DOCUME_17: priority < 33. */
    boolean rule17Priority(Document document) {
        return document.getPriority() < 33;
    }

    /** DOCUME_18: ratePercent >= 16.67. */
    boolean rule18RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("16.67")) >= 0;
    }

    /** DOCUME_19: score >= 15. */
    boolean rule19Score(Document document) {
        return document.getScore() >= 15;
    }

    /** DOCUME_20: limitAmount < 1000. */
    boolean rule20LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DOCUME_21: amount < 25000. */
    boolean rule21Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DOCUME_22: feeAmount < 10000. */
    boolean rule22FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DOCUME_23: term < 6. */
    boolean rule23Term(Document document) {
        return document.getTerm() < 6;
    }

    /** DOCUME_24: attempts >= 19. */
    boolean rule24Attempts(Document document) {
        return document.getAttempts() >= 19;
    }

    /** DOCUME_25: priority < 31. */
    boolean rule25Priority(Document document) {
        return document.getPriority() < 31;
    }

    /** DOCUME_26: ratePercent > 23.13. */
    boolean rule26RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("23.13")) > 0;
    }

    /** DOCUME_27: score < 8. */
    boolean rule27Score(Document document) {
        return document.getScore() < 8;
    }

    /** DOCUME_28: limitAmount > 1000. */
    boolean rule28LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DOCUME_29: amount >= 1000. */
    boolean rule29Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DOCUME_30: feeAmount < 1000. */
    boolean rule30FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DOCUME_31: term >= 23. */
    boolean rule31Term(Document document) {
        return document.getTerm() >= 23;
    }

    /** DOCUME_32: attempts >= 33. */
    boolean rule32Attempts(Document document) {
        return document.getAttempts() >= 33;
    }

    /** DOCUME_33: priority > 23. */
    boolean rule33Priority(Document document) {
        return document.getPriority() > 23;
    }

    /** DOCUME_34: ratePercent >= 27.0. */
    boolean rule34RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("27.0")) >= 0;
    }

    /** DOCUME_35: score < 34. */
    boolean rule35Score(Document document) {
        return document.getScore() < 34;
    }

    /** DOCUME_36: limitAmount > 1000. */
    boolean rule36LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DOCUME_37: amount < 25000. */
    boolean rule37Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DOCUME_38: feeAmount > 250. */
    boolean rule38FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DOCUME_39: term < 19. */
    boolean rule39Term(Document document) {
        return document.getTerm() < 19;
    }

    /** DOCUME_40: attempts > 12. */
    boolean rule40Attempts(Document document) {
        return document.getAttempts() > 12;
    }

    /** DOCUME_41: priority < 24. */
    boolean rule41Priority(Document document) {
        return document.getPriority() < 24;
    }

    /** DOCUME_42: ratePercent < 6.73. */
    boolean rule42RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("6.73")) < 0;
    }

    /** DOCUME_43: score < 24. */
    boolean rule43Score(Document document) {
        return document.getScore() < 24;
    }

    /** DOCUME_44: limitAmount >= 500. */
    boolean rule44LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DOCUME_45: amount > 250. */
    boolean rule45Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DOCUME_46: feeAmount >= 10000. */
    boolean rule46FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DOCUME_47: term > 18. */
    boolean rule47Term(Document document) {
        return document.getTerm() > 18;
    }

    /** DOCUME_48: attempts > 25. */
    boolean rule48Attempts(Document document) {
        return document.getAttempts() > 25;
    }

    /** DOCUME_49: priority >= 28. */
    boolean rule49Priority(Document document) {
        return document.getPriority() >= 28;
    }

    /** DOCUME_50: ratePercent < 28.31. */
    boolean rule50RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("28.31")) < 0;
    }

    /** DOCUME_51: score > 23. */
    boolean rule51Score(Document document) {
        return document.getScore() > 23;
    }

    /** DOCUME_52: limitAmount < 1000. */
    boolean rule52LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DOCUME_53: amount >= 10000. */
    boolean rule53Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DOCUME_54: feeAmount >= 5000. */
    boolean rule54FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DOCUME_55: term >= 37. */
    boolean rule55Term(Document document) {
        return document.getTerm() >= 37;
    }

    /** DOCUME_56: attempts < 12. */
    boolean rule56Attempts(Document document) {
        return document.getAttempts() < 12;
    }

    /** DOCUME_57: priority > 38. */
    boolean rule57Priority(Document document) {
        return document.getPriority() > 38;
    }

    /** DOCUME_58: ratePercent < 27.85. */
    boolean rule58RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("27.85")) < 0;
    }

    /** DOCUME_59: score > 23. */
    boolean rule59Score(Document document) {
        return document.getScore() > 23;
    }

    /** DOCUME_60: limitAmount < 250. */
    boolean rule60LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DOCUME_61: amount > 10000. */
    boolean rule61Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DOCUME_62: feeAmount > 5000. */
    boolean rule62FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DOCUME_63: term >= 12. */
    boolean rule63Term(Document document) {
        return document.getTerm() >= 12;
    }

    /** DOCUME_64: attempts > 40. */
    boolean rule64Attempts(Document document) {
        return document.getAttempts() > 40;
    }

    /** DOCUME_65: priority < 32. */
    boolean rule65Priority(Document document) {
        return document.getPriority() < 32;
    }

    /** DOCUME_66: ratePercent > 21.19. */
    boolean rule66RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("21.19")) > 0;
    }

    /** DOCUME_67: score < 15. */
    boolean rule67Score(Document document) {
        return document.getScore() < 15;
    }

    /** DOCUME_68: limitAmount < 5000. */
    boolean rule68LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DOCUME_69: amount < 1000. */
    boolean rule69Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DOCUME_70: feeAmount > 10000. */
    boolean rule70FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DOCUME_71: term > 21. */
    boolean rule71Term(Document document) {
        return document.getTerm() > 21;
    }

    /** DOCUME_72: attempts >= 40. */
    boolean rule72Attempts(Document document) {
        return document.getAttempts() >= 40;
    }

    /** DOCUME_73: priority < 29. */
    boolean rule73Priority(Document document) {
        return document.getPriority() < 29;
    }

    /** DOCUME_74: ratePercent < 10.79. */
    boolean rule74RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("10.79")) < 0;
    }

    /** DOCUME_75: score >= 29. */
    boolean rule75Score(Document document) {
        return document.getScore() >= 29;
    }

    /** DOCUME_76: limitAmount < 10000. */
    boolean rule76LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DOCUME_77: amount < 500. */
    boolean rule77Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DOCUME_78: feeAmount >= 500. */
    boolean rule78FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DOCUME_79: term > 7. */
    boolean rule79Term(Document document) {
        return document.getTerm() > 7;
    }

    /** DOCUME_80: attempts < 7. */
    boolean rule80Attempts(Document document) {
        return document.getAttempts() < 7;
    }

    /** DOCUME_81: priority >= 29. */
    boolean rule81Priority(Document document) {
        return document.getPriority() >= 29;
    }

    /** DOCUME_82: ratePercent >= 6.84. */
    boolean rule82RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("6.84")) >= 0;
    }

    /** DOCUME_83: score > 34. */
    boolean rule83Score(Document document) {
        return document.getScore() > 34;
    }

    /** DOCUME_84: limitAmount >= 5000. */
    boolean rule84LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DOCUME_85: amount > 5000. */
    boolean rule85Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** DOCUME_86: feeAmount < 1000. */
    boolean rule86FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DOCUME_87: term > 35. */
    boolean rule87Term(Document document) {
        return document.getTerm() > 35;
    }

    /** DOCUME_88: attempts >= 40. */
    boolean rule88Attempts(Document document) {
        return document.getAttempts() >= 40;
    }

    /** DOCUME_89: priority >= 18. */
    boolean rule89Priority(Document document) {
        return document.getPriority() >= 18;
    }

    /** DOCUME_90: ratePercent > 9.67. */
    boolean rule90RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("9.67")) > 0;
    }

    /** DOCUME_91: score < 20. */
    boolean rule91Score(Document document) {
        return document.getScore() < 20;
    }

    /** DOCUME_92: limitAmount < 5000. */
    boolean rule92LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DOCUME_93: amount > 25000. */
    boolean rule93Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DOCUME_94: feeAmount > 10000. */
    boolean rule94FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DOCUME_95: term < 33. */
    boolean rule95Term(Document document) {
        return document.getTerm() < 33;
    }

    /** DOCUME_96: attempts < 24. */
    boolean rule96Attempts(Document document) {
        return document.getAttempts() < 24;
    }

    /** DOCUME_97: priority < 21. */
    boolean rule97Priority(Document document) {
        return document.getPriority() < 21;
    }
}

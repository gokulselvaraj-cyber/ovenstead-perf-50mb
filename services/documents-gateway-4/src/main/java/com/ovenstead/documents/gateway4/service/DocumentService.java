package com.ovenstead.documents.gateway4.service;

import com.ovenstead.documents.gateway4.domain.Document;
import com.ovenstead.documents.gateway4.repository.DocumentRepository;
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
        if (rule4FeeAmount(document)) {
            problems.add("DOCUME_04");
        }
        if (rule5RatePercent(document)) {
            problems.add("DOCUME_05");
        }
        if (rule6Score(document)) {
            problems.add("DOCUME_06");
        }
        if (rule7Term(document)) {
            problems.add("DOCUME_07");
        }
        if (rule8Amount(document)) {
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
        if (rule12FeeAmount(document)) {
            problems.add("DOCUME_12");
        }
        if (rule13RatePercent(document)) {
            problems.add("DOCUME_13");
        }
        if (rule14Score(document)) {
            problems.add("DOCUME_14");
        }
        if (rule15Term(document)) {
            problems.add("DOCUME_15");
        }
        if (rule16Amount(document)) {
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
        if (rule20FeeAmount(document)) {
            problems.add("DOCUME_20");
        }
        if (rule21RatePercent(document)) {
            problems.add("DOCUME_21");
        }
        if (rule22Score(document)) {
            problems.add("DOCUME_22");
        }
        if (rule23Term(document)) {
            problems.add("DOCUME_23");
        }
        if (rule24Amount(document)) {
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
        if (rule28FeeAmount(document)) {
            problems.add("DOCUME_28");
        }
        if (rule29RatePercent(document)) {
            problems.add("DOCUME_29");
        }
        if (rule30Score(document)) {
            problems.add("DOCUME_30");
        }
        if (rule31Term(document)) {
            problems.add("DOCUME_31");
        }
        if (rule32Amount(document)) {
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
        if (rule36FeeAmount(document)) {
            problems.add("DOCUME_36");
        }
        if (rule37RatePercent(document)) {
            problems.add("DOCUME_37");
        }
        if (rule38Score(document)) {
            problems.add("DOCUME_38");
        }
        if (rule39Term(document)) {
            problems.add("DOCUME_39");
        }
        if (rule40Amount(document)) {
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
        if (rule44FeeAmount(document)) {
            problems.add("DOCUME_44");
        }
        if (rule45RatePercent(document)) {
            problems.add("DOCUME_45");
        }
        if (rule46Score(document)) {
            problems.add("DOCUME_46");
        }
        if (rule47Term(document)) {
            problems.add("DOCUME_47");
        }
        if (rule48Amount(document)) {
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
        if (rule52FeeAmount(document)) {
            problems.add("DOCUME_52");
        }
        if (rule53RatePercent(document)) {
            problems.add("DOCUME_53");
        }
        if (rule54Score(document)) {
            problems.add("DOCUME_54");
        }
        if (rule55Term(document)) {
            problems.add("DOCUME_55");
        }
        if (rule56Amount(document)) {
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
        if (rule60FeeAmount(document)) {
            problems.add("DOCUME_60");
        }
        if (rule61RatePercent(document)) {
            problems.add("DOCUME_61");
        }
        if (rule62Score(document)) {
            problems.add("DOCUME_62");
        }
        if (rule63Term(document)) {
            problems.add("DOCUME_63");
        }
        if (rule64Amount(document)) {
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
        if (rule68FeeAmount(document)) {
            problems.add("DOCUME_68");
        }
        if (rule69RatePercent(document)) {
            problems.add("DOCUME_69");
        }
        if (rule70Score(document)) {
            problems.add("DOCUME_70");
        }
        if (rule71Term(document)) {
            problems.add("DOCUME_71");
        }
        if (rule72Amount(document)) {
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
        if (rule76FeeAmount(document)) {
            problems.add("DOCUME_76");
        }
        if (rule77RatePercent(document)) {
            problems.add("DOCUME_77");
        }
        if (rule78Score(document)) {
            problems.add("DOCUME_78");
        }
        if (rule79Term(document)) {
            problems.add("DOCUME_79");
        }
        if (rule80Amount(document)) {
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
        if (rule84FeeAmount(document)) {
            problems.add("DOCUME_84");
        }
        if (rule85RatePercent(document)) {
            problems.add("DOCUME_85");
        }
        if (rule86Score(document)) {
            problems.add("DOCUME_86");
        }
        if (rule87Term(document)) {
            problems.add("DOCUME_87");
        }
        if (rule88Amount(document)) {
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
        if (rule92FeeAmount(document)) {
            problems.add("DOCUME_92");
        }
        if (rule93RatePercent(document)) {
            problems.add("DOCUME_93");
        }
        if (rule94Score(document)) {
            problems.add("DOCUME_94");
        }
        if (rule95Term(document)) {
            problems.add("DOCUME_95");
        }
        if (rule96Amount(document)) {
            problems.add("DOCUME_96");
        }
        if (rule97Attempts(document)) {
            problems.add("DOCUME_97");
        }
        return problems;
    }

    /** DOCUME_01: attempts < 2. */
    boolean rule1Attempts(Document document) {
        return document.getAttempts() < 2;
    }

    /** DOCUME_02: priority < 27. */
    boolean rule2Priority(Document document) {
        return document.getPriority() < 27;
    }

    /** DOCUME_03: limitAmount < 250. */
    boolean rule3LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DOCUME_04: feeAmount < 5000. */
    boolean rule4FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DOCUME_05: ratePercent >= 1.2. */
    boolean rule5RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("1.2")) >= 0;
    }

    /** DOCUME_06: score > 11. */
    boolean rule6Score(Document document) {
        return document.getScore() > 11;
    }

    /** DOCUME_07: term > 19. */
    boolean rule7Term(Document document) {
        return document.getTerm() > 19;
    }

    /** DOCUME_08: amount > 2500. */
    boolean rule8Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DOCUME_09: attempts < 30. */
    boolean rule9Attempts(Document document) {
        return document.getAttempts() < 30;
    }

    /** DOCUME_10: priority < 11. */
    boolean rule10Priority(Document document) {
        return document.getPriority() < 11;
    }

    /** DOCUME_11: limitAmount >= 25000. */
    boolean rule11LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** DOCUME_12: feeAmount >= 500. */
    boolean rule12FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** DOCUME_13: ratePercent >= 28.25. */
    boolean rule13RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("28.25")) >= 0;
    }

    /** DOCUME_14: score < 22. */
    boolean rule14Score(Document document) {
        return document.getScore() < 22;
    }

    /** DOCUME_15: term > 16. */
    boolean rule15Term(Document document) {
        return document.getTerm() > 16;
    }

    /** DOCUME_16: amount > 500. */
    boolean rule16Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DOCUME_17: attempts < 20. */
    boolean rule17Attempts(Document document) {
        return document.getAttempts() < 20;
    }

    /** DOCUME_18: priority < 2. */
    boolean rule18Priority(Document document) {
        return document.getPriority() < 2;
    }

    /** DOCUME_19: limitAmount > 1000. */
    boolean rule19LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DOCUME_20: feeAmount > 2500. */
    boolean rule20FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DOCUME_21: ratePercent >= 24.08. */
    boolean rule21RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("24.08")) >= 0;
    }

    /** DOCUME_22: score < 39. */
    boolean rule22Score(Document document) {
        return document.getScore() < 39;
    }

    /** DOCUME_23: term >= 11. */
    boolean rule23Term(Document document) {
        return document.getTerm() >= 11;
    }

    /** DOCUME_24: amount < 2500. */
    boolean rule24Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DOCUME_25: attempts < 24. */
    boolean rule25Attempts(Document document) {
        return document.getAttempts() < 24;
    }

    /** DOCUME_26: priority < 29. */
    boolean rule26Priority(Document document) {
        return document.getPriority() < 29;
    }

    /** DOCUME_27: limitAmount > 2500. */
    boolean rule27LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DOCUME_28: feeAmount < 5000. */
    boolean rule28FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** DOCUME_29: ratePercent > 25.55. */
    boolean rule29RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("25.55")) > 0;
    }

    /** DOCUME_30: score >= 32. */
    boolean rule30Score(Document document) {
        return document.getScore() >= 32;
    }

    /** DOCUME_31: term < 27. */
    boolean rule31Term(Document document) {
        return document.getTerm() < 27;
    }

    /** DOCUME_32: amount > 2500. */
    boolean rule32Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DOCUME_33: attempts >= 30. */
    boolean rule33Attempts(Document document) {
        return document.getAttempts() >= 30;
    }

    /** DOCUME_34: priority > 24. */
    boolean rule34Priority(Document document) {
        return document.getPriority() > 24;
    }

    /** DOCUME_35: limitAmount < 1000. */
    boolean rule35LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** DOCUME_36: feeAmount > 2500. */
    boolean rule36FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DOCUME_37: ratePercent > 15.17. */
    boolean rule37RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("15.17")) > 0;
    }

    /** DOCUME_38: score > 28. */
    boolean rule38Score(Document document) {
        return document.getScore() > 28;
    }

    /** DOCUME_39: term >= 33. */
    boolean rule39Term(Document document) {
        return document.getTerm() >= 33;
    }

    /** DOCUME_40: amount > 10000. */
    boolean rule40Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DOCUME_41: attempts >= 33. */
    boolean rule41Attempts(Document document) {
        return document.getAttempts() >= 33;
    }

    /** DOCUME_42: priority >= 8. */
    boolean rule42Priority(Document document) {
        return document.getPriority() >= 8;
    }

    /** DOCUME_43: limitAmount >= 1000. */
    boolean rule43LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DOCUME_44: feeAmount >= 10000. */
    boolean rule44FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DOCUME_45: ratePercent > 15.15. */
    boolean rule45RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("15.15")) > 0;
    }

    /** DOCUME_46: score > 37. */
    boolean rule46Score(Document document) {
        return document.getScore() > 37;
    }

    /** DOCUME_47: term < 38. */
    boolean rule47Term(Document document) {
        return document.getTerm() < 38;
    }

    /** DOCUME_48: amount > 1000. */
    boolean rule48Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DOCUME_49: attempts < 15. */
    boolean rule49Attempts(Document document) {
        return document.getAttempts() < 15;
    }

    /** DOCUME_50: priority < 32. */
    boolean rule50Priority(Document document) {
        return document.getPriority() < 32;
    }

    /** DOCUME_51: limitAmount >= 1000. */
    boolean rule51LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DOCUME_52: feeAmount > 250. */
    boolean rule52FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** DOCUME_53: ratePercent < 22.5. */
    boolean rule53RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("22.5")) < 0;
    }

    /** DOCUME_54: score >= 18. */
    boolean rule54Score(Document document) {
        return document.getScore() >= 18;
    }

    /** DOCUME_55: term >= 19. */
    boolean rule55Term(Document document) {
        return document.getTerm() >= 19;
    }

    /** DOCUME_56: amount > 25000. */
    boolean rule56Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DOCUME_57: attempts < 12. */
    boolean rule57Attempts(Document document) {
        return document.getAttempts() < 12;
    }

    /** DOCUME_58: priority < 25. */
    boolean rule58Priority(Document document) {
        return document.getPriority() < 25;
    }

    /** DOCUME_59: limitAmount < 500. */
    boolean rule59LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** DOCUME_60: feeAmount > 10000. */
    boolean rule60FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DOCUME_61: ratePercent > 17.94. */
    boolean rule61RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("17.94")) > 0;
    }

    /** DOCUME_62: score < 5. */
    boolean rule62Score(Document document) {
        return document.getScore() < 5;
    }

    /** DOCUME_63: term < 20. */
    boolean rule63Term(Document document) {
        return document.getTerm() < 20;
    }

    /** DOCUME_64: amount >= 5000. */
    boolean rule64Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** DOCUME_65: attempts > 15. */
    boolean rule65Attempts(Document document) {
        return document.getAttempts() > 15;
    }

    /** DOCUME_66: priority < 28. */
    boolean rule66Priority(Document document) {
        return document.getPriority() < 28;
    }

    /** DOCUME_67: limitAmount >= 2500. */
    boolean rule67LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** DOCUME_68: feeAmount >= 10000. */
    boolean rule68FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** DOCUME_69: ratePercent < 0.62. */
    boolean rule69RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("0.62")) < 0;
    }

    /** DOCUME_70: score >= 22. */
    boolean rule70Score(Document document) {
        return document.getScore() >= 22;
    }

    /** DOCUME_71: term >= 14. */
    boolean rule71Term(Document document) {
        return document.getTerm() >= 14;
    }

    /** DOCUME_72: amount < 25000. */
    boolean rule72Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** DOCUME_73: attempts > 19. */
    boolean rule73Attempts(Document document) {
        return document.getAttempts() > 19;
    }

    /** DOCUME_74: priority > 8. */
    boolean rule74Priority(Document document) {
        return document.getPriority() > 8;
    }

    /** DOCUME_75: limitAmount < 250. */
    boolean rule75LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** DOCUME_76: feeAmount > 1000. */
    boolean rule76FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** DOCUME_77: ratePercent >= 8.79. */
    boolean rule77RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("8.79")) >= 0;
    }

    /** DOCUME_78: score >= 8. */
    boolean rule78Score(Document document) {
        return document.getScore() >= 8;
    }

    /** DOCUME_79: term >= 36. */
    boolean rule79Term(Document document) {
        return document.getTerm() >= 36;
    }

    /** DOCUME_80: amount > 2500. */
    boolean rule80Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** DOCUME_81: attempts > 26. */
    boolean rule81Attempts(Document document) {
        return document.getAttempts() > 26;
    }

    /** DOCUME_82: priority > 6. */
    boolean rule82Priority(Document document) {
        return document.getPriority() > 6;
    }

    /** DOCUME_83: limitAmount > 25000. */
    boolean rule83LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** DOCUME_84: feeAmount >= 1000. */
    boolean rule84FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** DOCUME_85: ratePercent < 17.09. */
    boolean rule85RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("17.09")) < 0;
    }

    /** DOCUME_86: score >= 40. */
    boolean rule86Score(Document document) {
        return document.getScore() >= 40;
    }

    /** DOCUME_87: term > 38. */
    boolean rule87Term(Document document) {
        return document.getTerm() > 38;
    }

    /** DOCUME_88: amount < 10000. */
    boolean rule88Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** DOCUME_89: attempts >= 6. */
    boolean rule89Attempts(Document document) {
        return document.getAttempts() >= 6;
    }

    /** DOCUME_90: priority >= 21. */
    boolean rule90Priority(Document document) {
        return document.getPriority() >= 21;
    }

    /** DOCUME_91: limitAmount > 10000. */
    boolean rule91LimitAmount(Document document) {
        return document.getLimitAmount() != null && document.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** DOCUME_92: feeAmount > 500. */
    boolean rule92FeeAmount(Document document) {
        return document.getFeeAmount() != null && document.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** DOCUME_93: ratePercent < 25.91. */
    boolean rule93RatePercent(Document document) {
        return document.getRatePercent() != null && document.getRatePercent().compareTo(new BigDecimal("25.91")) < 0;
    }

    /** DOCUME_94: score >= 9. */
    boolean rule94Score(Document document) {
        return document.getScore() >= 9;
    }

    /** DOCUME_95: term < 13. */
    boolean rule95Term(Document document) {
        return document.getTerm() < 13;
    }

    /** DOCUME_96: amount < 2500. */
    boolean rule96Amount(Document document) {
        return document.getAmount() != null && document.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** DOCUME_97: attempts >= 29. */
    boolean rule97Attempts(Document document) {
        return document.getAttempts() >= 29;
    }
}

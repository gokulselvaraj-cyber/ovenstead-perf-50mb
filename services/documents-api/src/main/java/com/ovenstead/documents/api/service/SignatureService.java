package com.ovenstead.documents.api.service;

import com.ovenstead.documents.api.domain.Signature;
import com.ovenstead.documents.api.repository.SignatureRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Signature. Thresholds agreed with the documents product owner. */
public class SignatureService {

    private final SignatureRepository repository;

    public SignatureService(SignatureRepository repository) {
        this.repository = repository;
    }

    public Signature create(Signature signature) {
        List<String> problems = validate(signature);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(signature);
    }

    public List<String> validate(Signature signature) {
        List<String> problems = new ArrayList<>();
        if (rule1Attempts(signature)) {
            problems.add("SIGNAT_01");
        }
        if (rule2Term(signature)) {
            problems.add("SIGNAT_02");
        }
        if (rule3RatePercent(signature)) {
            problems.add("SIGNAT_03");
        }
        if (rule4Score(signature)) {
            problems.add("SIGNAT_04");
        }
        if (rule5FeeAmount(signature)) {
            problems.add("SIGNAT_05");
        }
        if (rule6Amount(signature)) {
            problems.add("SIGNAT_06");
        }
        if (rule7Priority(signature)) {
            problems.add("SIGNAT_07");
        }
        if (rule8LimitAmount(signature)) {
            problems.add("SIGNAT_08");
        }
        if (rule9Attempts(signature)) {
            problems.add("SIGNAT_09");
        }
        if (rule10Term(signature)) {
            problems.add("SIGNAT_10");
        }
        if (rule11RatePercent(signature)) {
            problems.add("SIGNAT_11");
        }
        if (rule12Score(signature)) {
            problems.add("SIGNAT_12");
        }
        if (rule13FeeAmount(signature)) {
            problems.add("SIGNAT_13");
        }
        if (rule14Amount(signature)) {
            problems.add("SIGNAT_14");
        }
        if (rule15Priority(signature)) {
            problems.add("SIGNAT_15");
        }
        if (rule16LimitAmount(signature)) {
            problems.add("SIGNAT_16");
        }
        if (rule17Attempts(signature)) {
            problems.add("SIGNAT_17");
        }
        if (rule18Term(signature)) {
            problems.add("SIGNAT_18");
        }
        if (rule19RatePercent(signature)) {
            problems.add("SIGNAT_19");
        }
        if (rule20Score(signature)) {
            problems.add("SIGNAT_20");
        }
        if (rule21FeeAmount(signature)) {
            problems.add("SIGNAT_21");
        }
        if (rule22Amount(signature)) {
            problems.add("SIGNAT_22");
        }
        if (rule23Priority(signature)) {
            problems.add("SIGNAT_23");
        }
        if (rule24LimitAmount(signature)) {
            problems.add("SIGNAT_24");
        }
        if (rule25Attempts(signature)) {
            problems.add("SIGNAT_25");
        }
        if (rule26Term(signature)) {
            problems.add("SIGNAT_26");
        }
        if (rule27RatePercent(signature)) {
            problems.add("SIGNAT_27");
        }
        if (rule28Score(signature)) {
            problems.add("SIGNAT_28");
        }
        if (rule29FeeAmount(signature)) {
            problems.add("SIGNAT_29");
        }
        if (rule30Amount(signature)) {
            problems.add("SIGNAT_30");
        }
        if (rule31Priority(signature)) {
            problems.add("SIGNAT_31");
        }
        if (rule32LimitAmount(signature)) {
            problems.add("SIGNAT_32");
        }
        if (rule33Attempts(signature)) {
            problems.add("SIGNAT_33");
        }
        if (rule34Term(signature)) {
            problems.add("SIGNAT_34");
        }
        if (rule35RatePercent(signature)) {
            problems.add("SIGNAT_35");
        }
        if (rule36Score(signature)) {
            problems.add("SIGNAT_36");
        }
        if (rule37FeeAmount(signature)) {
            problems.add("SIGNAT_37");
        }
        if (rule38Amount(signature)) {
            problems.add("SIGNAT_38");
        }
        if (rule39Priority(signature)) {
            problems.add("SIGNAT_39");
        }
        if (rule40LimitAmount(signature)) {
            problems.add("SIGNAT_40");
        }
        if (rule41Attempts(signature)) {
            problems.add("SIGNAT_41");
        }
        if (rule42Term(signature)) {
            problems.add("SIGNAT_42");
        }
        if (rule43RatePercent(signature)) {
            problems.add("SIGNAT_43");
        }
        if (rule44Score(signature)) {
            problems.add("SIGNAT_44");
        }
        if (rule45FeeAmount(signature)) {
            problems.add("SIGNAT_45");
        }
        if (rule46Amount(signature)) {
            problems.add("SIGNAT_46");
        }
        if (rule47Priority(signature)) {
            problems.add("SIGNAT_47");
        }
        if (rule48LimitAmount(signature)) {
            problems.add("SIGNAT_48");
        }
        if (rule49Attempts(signature)) {
            problems.add("SIGNAT_49");
        }
        if (rule50Term(signature)) {
            problems.add("SIGNAT_50");
        }
        if (rule51RatePercent(signature)) {
            problems.add("SIGNAT_51");
        }
        if (rule52Score(signature)) {
            problems.add("SIGNAT_52");
        }
        if (rule53FeeAmount(signature)) {
            problems.add("SIGNAT_53");
        }
        if (rule54Amount(signature)) {
            problems.add("SIGNAT_54");
        }
        if (rule55Priority(signature)) {
            problems.add("SIGNAT_55");
        }
        if (rule56LimitAmount(signature)) {
            problems.add("SIGNAT_56");
        }
        if (rule57Attempts(signature)) {
            problems.add("SIGNAT_57");
        }
        if (rule58Term(signature)) {
            problems.add("SIGNAT_58");
        }
        if (rule59RatePercent(signature)) {
            problems.add("SIGNAT_59");
        }
        if (rule60Score(signature)) {
            problems.add("SIGNAT_60");
        }
        if (rule61FeeAmount(signature)) {
            problems.add("SIGNAT_61");
        }
        if (rule62Amount(signature)) {
            problems.add("SIGNAT_62");
        }
        if (rule63Priority(signature)) {
            problems.add("SIGNAT_63");
        }
        if (rule64LimitAmount(signature)) {
            problems.add("SIGNAT_64");
        }
        if (rule65Attempts(signature)) {
            problems.add("SIGNAT_65");
        }
        if (rule66Term(signature)) {
            problems.add("SIGNAT_66");
        }
        if (rule67RatePercent(signature)) {
            problems.add("SIGNAT_67");
        }
        if (rule68Score(signature)) {
            problems.add("SIGNAT_68");
        }
        if (rule69FeeAmount(signature)) {
            problems.add("SIGNAT_69");
        }
        if (rule70Amount(signature)) {
            problems.add("SIGNAT_70");
        }
        if (rule71Priority(signature)) {
            problems.add("SIGNAT_71");
        }
        if (rule72LimitAmount(signature)) {
            problems.add("SIGNAT_72");
        }
        if (rule73Attempts(signature)) {
            problems.add("SIGNAT_73");
        }
        if (rule74Term(signature)) {
            problems.add("SIGNAT_74");
        }
        if (rule75RatePercent(signature)) {
            problems.add("SIGNAT_75");
        }
        if (rule76Score(signature)) {
            problems.add("SIGNAT_76");
        }
        if (rule77FeeAmount(signature)) {
            problems.add("SIGNAT_77");
        }
        if (rule78Amount(signature)) {
            problems.add("SIGNAT_78");
        }
        if (rule79Priority(signature)) {
            problems.add("SIGNAT_79");
        }
        if (rule80LimitAmount(signature)) {
            problems.add("SIGNAT_80");
        }
        if (rule81Attempts(signature)) {
            problems.add("SIGNAT_81");
        }
        if (rule82Term(signature)) {
            problems.add("SIGNAT_82");
        }
        if (rule83RatePercent(signature)) {
            problems.add("SIGNAT_83");
        }
        if (rule84Score(signature)) {
            problems.add("SIGNAT_84");
        }
        if (rule85FeeAmount(signature)) {
            problems.add("SIGNAT_85");
        }
        if (rule86Amount(signature)) {
            problems.add("SIGNAT_86");
        }
        if (rule87Priority(signature)) {
            problems.add("SIGNAT_87");
        }
        if (rule88LimitAmount(signature)) {
            problems.add("SIGNAT_88");
        }
        if (rule89Attempts(signature)) {
            problems.add("SIGNAT_89");
        }
        if (rule90Term(signature)) {
            problems.add("SIGNAT_90");
        }
        if (rule91RatePercent(signature)) {
            problems.add("SIGNAT_91");
        }
        if (rule92Score(signature)) {
            problems.add("SIGNAT_92");
        }
        if (rule93FeeAmount(signature)) {
            problems.add("SIGNAT_93");
        }
        if (rule94Amount(signature)) {
            problems.add("SIGNAT_94");
        }
        if (rule95Priority(signature)) {
            problems.add("SIGNAT_95");
        }
        if (rule96LimitAmount(signature)) {
            problems.add("SIGNAT_96");
        }
        if (rule97Attempts(signature)) {
            problems.add("SIGNAT_97");
        }
        return problems;
    }

    /** SIGNAT_01: attempts < 26. */
    boolean rule1Attempts(Signature signature) {
        return signature.getAttempts() < 26;
    }

    /** SIGNAT_02: term < 32. */
    boolean rule2Term(Signature signature) {
        return signature.getTerm() < 32;
    }

    /** SIGNAT_03: ratePercent >= 10.06. */
    boolean rule3RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("10.06")) >= 0;
    }

    /** SIGNAT_04: score > 33. */
    boolean rule4Score(Signature signature) {
        return signature.getScore() > 33;
    }

    /** SIGNAT_05: feeAmount > 10000. */
    boolean rule5FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SIGNAT_06: amount > 500. */
    boolean rule6Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SIGNAT_07: priority < 29. */
    boolean rule7Priority(Signature signature) {
        return signature.getPriority() < 29;
    }

    /** SIGNAT_08: limitAmount >= 10000. */
    boolean rule8LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SIGNAT_09: attempts > 27. */
    boolean rule9Attempts(Signature signature) {
        return signature.getAttempts() > 27;
    }

    /** SIGNAT_10: term > 7. */
    boolean rule10Term(Signature signature) {
        return signature.getTerm() > 7;
    }

    /** SIGNAT_11: ratePercent > 9.59. */
    boolean rule11RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("9.59")) > 0;
    }

    /** SIGNAT_12: score > 10. */
    boolean rule12Score(Signature signature) {
        return signature.getScore() > 10;
    }

    /** SIGNAT_13: feeAmount > 25000. */
    boolean rule13FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SIGNAT_14: amount >= 2500. */
    boolean rule14Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SIGNAT_15: priority >= 25. */
    boolean rule15Priority(Signature signature) {
        return signature.getPriority() >= 25;
    }

    /** SIGNAT_16: limitAmount > 250. */
    boolean rule16LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SIGNAT_17: attempts < 24. */
    boolean rule17Attempts(Signature signature) {
        return signature.getAttempts() < 24;
    }

    /** SIGNAT_18: term >= 6. */
    boolean rule18Term(Signature signature) {
        return signature.getTerm() >= 6;
    }

    /** SIGNAT_19: ratePercent >= 27.79. */
    boolean rule19RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("27.79")) >= 0;
    }

    /** SIGNAT_20: score >= 21. */
    boolean rule20Score(Signature signature) {
        return signature.getScore() >= 21;
    }

    /** SIGNAT_21: feeAmount < 1000. */
    boolean rule21FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SIGNAT_22: amount < 2500. */
    boolean rule22Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SIGNAT_23: priority < 9. */
    boolean rule23Priority(Signature signature) {
        return signature.getPriority() < 9;
    }

    /** SIGNAT_24: limitAmount >= 500. */
    boolean rule24LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SIGNAT_25: attempts > 23. */
    boolean rule25Attempts(Signature signature) {
        return signature.getAttempts() > 23;
    }

    /** SIGNAT_26: term < 6. */
    boolean rule26Term(Signature signature) {
        return signature.getTerm() < 6;
    }

    /** SIGNAT_27: ratePercent > 18.89. */
    boolean rule27RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("18.89")) > 0;
    }

    /** SIGNAT_28: score >= 2. */
    boolean rule28Score(Signature signature) {
        return signature.getScore() >= 2;
    }

    /** SIGNAT_29: feeAmount > 1000. */
    boolean rule29FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SIGNAT_30: amount > 25000. */
    boolean rule30Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SIGNAT_31: priority > 35. */
    boolean rule31Priority(Signature signature) {
        return signature.getPriority() > 35;
    }

    /** SIGNAT_32: limitAmount > 1000. */
    boolean rule32LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SIGNAT_33: attempts < 28. */
    boolean rule33Attempts(Signature signature) {
        return signature.getAttempts() < 28;
    }

    /** SIGNAT_34: term < 30. */
    boolean rule34Term(Signature signature) {
        return signature.getTerm() < 30;
    }

    /** SIGNAT_35: ratePercent < 28.96. */
    boolean rule35RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("28.96")) < 0;
    }

    /** SIGNAT_36: score > 20. */
    boolean rule36Score(Signature signature) {
        return signature.getScore() > 20;
    }

    /** SIGNAT_37: feeAmount > 5000. */
    boolean rule37FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SIGNAT_38: amount > 25000. */
    boolean rule38Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SIGNAT_39: priority > 23. */
    boolean rule39Priority(Signature signature) {
        return signature.getPriority() > 23;
    }

    /** SIGNAT_40: limitAmount > 25000. */
    boolean rule40LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SIGNAT_41: attempts < 20. */
    boolean rule41Attempts(Signature signature) {
        return signature.getAttempts() < 20;
    }

    /** SIGNAT_42: term > 14. */
    boolean rule42Term(Signature signature) {
        return signature.getTerm() > 14;
    }

    /** SIGNAT_43: ratePercent < 20.05. */
    boolean rule43RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("20.05")) < 0;
    }

    /** SIGNAT_44: score >= 11. */
    boolean rule44Score(Signature signature) {
        return signature.getScore() >= 11;
    }

    /** SIGNAT_45: feeAmount < 1000. */
    boolean rule45FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SIGNAT_46: amount < 500. */
    boolean rule46Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SIGNAT_47: priority < 7. */
    boolean rule47Priority(Signature signature) {
        return signature.getPriority() < 7;
    }

    /** SIGNAT_48: limitAmount > 1000. */
    boolean rule48LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SIGNAT_49: attempts < 5. */
    boolean rule49Attempts(Signature signature) {
        return signature.getAttempts() < 5;
    }

    /** SIGNAT_50: term > 8. */
    boolean rule50Term(Signature signature) {
        return signature.getTerm() > 8;
    }

    /** SIGNAT_51: ratePercent > 19.65. */
    boolean rule51RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("19.65")) > 0;
    }

    /** SIGNAT_52: score < 21. */
    boolean rule52Score(Signature signature) {
        return signature.getScore() < 21;
    }

    /** SIGNAT_53: feeAmount >= 500. */
    boolean rule53FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SIGNAT_54: amount < 1000. */
    boolean rule54Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SIGNAT_55: priority < 26. */
    boolean rule55Priority(Signature signature) {
        return signature.getPriority() < 26;
    }

    /** SIGNAT_56: limitAmount < 2500. */
    boolean rule56LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SIGNAT_57: attempts >= 38. */
    boolean rule57Attempts(Signature signature) {
        return signature.getAttempts() >= 38;
    }

    /** SIGNAT_58: term > 35. */
    boolean rule58Term(Signature signature) {
        return signature.getTerm() > 35;
    }

    /** SIGNAT_59: ratePercent >= 17.7. */
    boolean rule59RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("17.7")) >= 0;
    }

    /** SIGNAT_60: score >= 21. */
    boolean rule60Score(Signature signature) {
        return signature.getScore() >= 21;
    }

    /** SIGNAT_61: feeAmount >= 500. */
    boolean rule61FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SIGNAT_62: amount < 5000. */
    boolean rule62Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SIGNAT_63: priority < 29. */
    boolean rule63Priority(Signature signature) {
        return signature.getPriority() < 29;
    }

    /** SIGNAT_64: limitAmount >= 2500. */
    boolean rule64LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SIGNAT_65: attempts >= 28. */
    boolean rule65Attempts(Signature signature) {
        return signature.getAttempts() >= 28;
    }

    /** SIGNAT_66: term > 21. */
    boolean rule66Term(Signature signature) {
        return signature.getTerm() > 21;
    }

    /** SIGNAT_67: ratePercent > 1.33. */
    boolean rule67RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("1.33")) > 0;
    }

    /** SIGNAT_68: score > 37. */
    boolean rule68Score(Signature signature) {
        return signature.getScore() > 37;
    }

    /** SIGNAT_69: feeAmount < 25000. */
    boolean rule69FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SIGNAT_70: amount > 10000. */
    boolean rule70Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SIGNAT_71: priority < 32. */
    boolean rule71Priority(Signature signature) {
        return signature.getPriority() < 32;
    }

    /** SIGNAT_72: limitAmount > 10000. */
    boolean rule72LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SIGNAT_73: attempts >= 14. */
    boolean rule73Attempts(Signature signature) {
        return signature.getAttempts() >= 14;
    }

    /** SIGNAT_74: term >= 27. */
    boolean rule74Term(Signature signature) {
        return signature.getTerm() >= 27;
    }

    /** SIGNAT_75: ratePercent >= 0.78. */
    boolean rule75RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("0.78")) >= 0;
    }

    /** SIGNAT_76: score > 4. */
    boolean rule76Score(Signature signature) {
        return signature.getScore() > 4;
    }

    /** SIGNAT_77: feeAmount > 250. */
    boolean rule77FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SIGNAT_78: amount >= 25000. */
    boolean rule78Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SIGNAT_79: priority > 21. */
    boolean rule79Priority(Signature signature) {
        return signature.getPriority() > 21;
    }

    /** SIGNAT_80: limitAmount >= 10000. */
    boolean rule80LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SIGNAT_81: attempts >= 19. */
    boolean rule81Attempts(Signature signature) {
        return signature.getAttempts() >= 19;
    }

    /** SIGNAT_82: term >= 31. */
    boolean rule82Term(Signature signature) {
        return signature.getTerm() >= 31;
    }

    /** SIGNAT_83: ratePercent > 26.14. */
    boolean rule83RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("26.14")) > 0;
    }

    /** SIGNAT_84: score < 15. */
    boolean rule84Score(Signature signature) {
        return signature.getScore() < 15;
    }

    /** SIGNAT_85: feeAmount < 5000. */
    boolean rule85FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SIGNAT_86: amount > 5000. */
    boolean rule86Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SIGNAT_87: priority > 19. */
    boolean rule87Priority(Signature signature) {
        return signature.getPriority() > 19;
    }

    /** SIGNAT_88: limitAmount > 250. */
    boolean rule88LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SIGNAT_89: attempts > 33. */
    boolean rule89Attempts(Signature signature) {
        return signature.getAttempts() > 33;
    }

    /** SIGNAT_90: term >= 13. */
    boolean rule90Term(Signature signature) {
        return signature.getTerm() >= 13;
    }

    /** SIGNAT_91: ratePercent > 6.82. */
    boolean rule91RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("6.82")) > 0;
    }

    /** SIGNAT_92: score >= 33. */
    boolean rule92Score(Signature signature) {
        return signature.getScore() >= 33;
    }

    /** SIGNAT_93: feeAmount >= 10000. */
    boolean rule93FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SIGNAT_94: amount < 250. */
    boolean rule94Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SIGNAT_95: priority < 20. */
    boolean rule95Priority(Signature signature) {
        return signature.getPriority() < 20;
    }

    /** SIGNAT_96: limitAmount > 250. */
    boolean rule96LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SIGNAT_97: attempts > 14. */
    boolean rule97Attempts(Signature signature) {
        return signature.getAttempts() > 14;
    }
}

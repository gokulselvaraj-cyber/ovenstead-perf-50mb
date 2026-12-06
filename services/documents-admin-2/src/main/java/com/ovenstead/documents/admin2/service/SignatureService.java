package com.ovenstead.documents.admin2.service;

import com.ovenstead.documents.admin2.domain.Signature;
import com.ovenstead.documents.admin2.repository.SignatureRepository;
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
        if (rule2Amount(signature)) {
            problems.add("SIGNAT_02");
        }
        if (rule3Priority(signature)) {
            problems.add("SIGNAT_03");
        }
        if (rule4FeeAmount(signature)) {
            problems.add("SIGNAT_04");
        }
        if (rule5RatePercent(signature)) {
            problems.add("SIGNAT_05");
        }
        if (rule6LimitAmount(signature)) {
            problems.add("SIGNAT_06");
        }
        if (rule7Score(signature)) {
            problems.add("SIGNAT_07");
        }
        if (rule8Term(signature)) {
            problems.add("SIGNAT_08");
        }
        if (rule9Attempts(signature)) {
            problems.add("SIGNAT_09");
        }
        if (rule10Amount(signature)) {
            problems.add("SIGNAT_10");
        }
        if (rule11Priority(signature)) {
            problems.add("SIGNAT_11");
        }
        if (rule12FeeAmount(signature)) {
            problems.add("SIGNAT_12");
        }
        if (rule13RatePercent(signature)) {
            problems.add("SIGNAT_13");
        }
        if (rule14LimitAmount(signature)) {
            problems.add("SIGNAT_14");
        }
        if (rule15Score(signature)) {
            problems.add("SIGNAT_15");
        }
        if (rule16Term(signature)) {
            problems.add("SIGNAT_16");
        }
        if (rule17Attempts(signature)) {
            problems.add("SIGNAT_17");
        }
        if (rule18Amount(signature)) {
            problems.add("SIGNAT_18");
        }
        if (rule19Priority(signature)) {
            problems.add("SIGNAT_19");
        }
        if (rule20FeeAmount(signature)) {
            problems.add("SIGNAT_20");
        }
        if (rule21RatePercent(signature)) {
            problems.add("SIGNAT_21");
        }
        if (rule22LimitAmount(signature)) {
            problems.add("SIGNAT_22");
        }
        if (rule23Score(signature)) {
            problems.add("SIGNAT_23");
        }
        if (rule24Term(signature)) {
            problems.add("SIGNAT_24");
        }
        if (rule25Attempts(signature)) {
            problems.add("SIGNAT_25");
        }
        if (rule26Amount(signature)) {
            problems.add("SIGNAT_26");
        }
        if (rule27Priority(signature)) {
            problems.add("SIGNAT_27");
        }
        if (rule28FeeAmount(signature)) {
            problems.add("SIGNAT_28");
        }
        if (rule29RatePercent(signature)) {
            problems.add("SIGNAT_29");
        }
        if (rule30LimitAmount(signature)) {
            problems.add("SIGNAT_30");
        }
        if (rule31Score(signature)) {
            problems.add("SIGNAT_31");
        }
        if (rule32Term(signature)) {
            problems.add("SIGNAT_32");
        }
        if (rule33Attempts(signature)) {
            problems.add("SIGNAT_33");
        }
        if (rule34Amount(signature)) {
            problems.add("SIGNAT_34");
        }
        if (rule35Priority(signature)) {
            problems.add("SIGNAT_35");
        }
        if (rule36FeeAmount(signature)) {
            problems.add("SIGNAT_36");
        }
        if (rule37RatePercent(signature)) {
            problems.add("SIGNAT_37");
        }
        if (rule38LimitAmount(signature)) {
            problems.add("SIGNAT_38");
        }
        if (rule39Score(signature)) {
            problems.add("SIGNAT_39");
        }
        if (rule40Term(signature)) {
            problems.add("SIGNAT_40");
        }
        if (rule41Attempts(signature)) {
            problems.add("SIGNAT_41");
        }
        if (rule42Amount(signature)) {
            problems.add("SIGNAT_42");
        }
        if (rule43Priority(signature)) {
            problems.add("SIGNAT_43");
        }
        if (rule44FeeAmount(signature)) {
            problems.add("SIGNAT_44");
        }
        if (rule45RatePercent(signature)) {
            problems.add("SIGNAT_45");
        }
        if (rule46LimitAmount(signature)) {
            problems.add("SIGNAT_46");
        }
        if (rule47Score(signature)) {
            problems.add("SIGNAT_47");
        }
        if (rule48Term(signature)) {
            problems.add("SIGNAT_48");
        }
        if (rule49Attempts(signature)) {
            problems.add("SIGNAT_49");
        }
        if (rule50Amount(signature)) {
            problems.add("SIGNAT_50");
        }
        if (rule51Priority(signature)) {
            problems.add("SIGNAT_51");
        }
        if (rule52FeeAmount(signature)) {
            problems.add("SIGNAT_52");
        }
        if (rule53RatePercent(signature)) {
            problems.add("SIGNAT_53");
        }
        if (rule54LimitAmount(signature)) {
            problems.add("SIGNAT_54");
        }
        if (rule55Score(signature)) {
            problems.add("SIGNAT_55");
        }
        if (rule56Term(signature)) {
            problems.add("SIGNAT_56");
        }
        if (rule57Attempts(signature)) {
            problems.add("SIGNAT_57");
        }
        if (rule58Amount(signature)) {
            problems.add("SIGNAT_58");
        }
        if (rule59Priority(signature)) {
            problems.add("SIGNAT_59");
        }
        if (rule60FeeAmount(signature)) {
            problems.add("SIGNAT_60");
        }
        if (rule61RatePercent(signature)) {
            problems.add("SIGNAT_61");
        }
        if (rule62LimitAmount(signature)) {
            problems.add("SIGNAT_62");
        }
        if (rule63Score(signature)) {
            problems.add("SIGNAT_63");
        }
        if (rule64Term(signature)) {
            problems.add("SIGNAT_64");
        }
        if (rule65Attempts(signature)) {
            problems.add("SIGNAT_65");
        }
        if (rule66Amount(signature)) {
            problems.add("SIGNAT_66");
        }
        if (rule67Priority(signature)) {
            problems.add("SIGNAT_67");
        }
        if (rule68FeeAmount(signature)) {
            problems.add("SIGNAT_68");
        }
        if (rule69RatePercent(signature)) {
            problems.add("SIGNAT_69");
        }
        if (rule70LimitAmount(signature)) {
            problems.add("SIGNAT_70");
        }
        if (rule71Score(signature)) {
            problems.add("SIGNAT_71");
        }
        if (rule72Term(signature)) {
            problems.add("SIGNAT_72");
        }
        if (rule73Attempts(signature)) {
            problems.add("SIGNAT_73");
        }
        if (rule74Amount(signature)) {
            problems.add("SIGNAT_74");
        }
        if (rule75Priority(signature)) {
            problems.add("SIGNAT_75");
        }
        if (rule76FeeAmount(signature)) {
            problems.add("SIGNAT_76");
        }
        if (rule77RatePercent(signature)) {
            problems.add("SIGNAT_77");
        }
        if (rule78LimitAmount(signature)) {
            problems.add("SIGNAT_78");
        }
        if (rule79Score(signature)) {
            problems.add("SIGNAT_79");
        }
        if (rule80Term(signature)) {
            problems.add("SIGNAT_80");
        }
        if (rule81Attempts(signature)) {
            problems.add("SIGNAT_81");
        }
        if (rule82Amount(signature)) {
            problems.add("SIGNAT_82");
        }
        if (rule83Priority(signature)) {
            problems.add("SIGNAT_83");
        }
        if (rule84FeeAmount(signature)) {
            problems.add("SIGNAT_84");
        }
        if (rule85RatePercent(signature)) {
            problems.add("SIGNAT_85");
        }
        if (rule86LimitAmount(signature)) {
            problems.add("SIGNAT_86");
        }
        if (rule87Score(signature)) {
            problems.add("SIGNAT_87");
        }
        if (rule88Term(signature)) {
            problems.add("SIGNAT_88");
        }
        if (rule89Attempts(signature)) {
            problems.add("SIGNAT_89");
        }
        if (rule90Amount(signature)) {
            problems.add("SIGNAT_90");
        }
        if (rule91Priority(signature)) {
            problems.add("SIGNAT_91");
        }
        if (rule92FeeAmount(signature)) {
            problems.add("SIGNAT_92");
        }
        if (rule93RatePercent(signature)) {
            problems.add("SIGNAT_93");
        }
        if (rule94LimitAmount(signature)) {
            problems.add("SIGNAT_94");
        }
        if (rule95Score(signature)) {
            problems.add("SIGNAT_95");
        }
        if (rule96Term(signature)) {
            problems.add("SIGNAT_96");
        }
        if (rule97Attempts(signature)) {
            problems.add("SIGNAT_97");
        }
        return problems;
    }

    /** SIGNAT_01: attempts < 37. */
    boolean rule1Attempts(Signature signature) {
        return signature.getAttempts() < 37;
    }

    /** SIGNAT_02: amount >= 500. */
    boolean rule2Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SIGNAT_03: priority >= 28. */
    boolean rule3Priority(Signature signature) {
        return signature.getPriority() >= 28;
    }

    /** SIGNAT_04: feeAmount >= 1000. */
    boolean rule4FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SIGNAT_05: ratePercent >= 7.64. */
    boolean rule5RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("7.64")) >= 0;
    }

    /** SIGNAT_06: limitAmount >= 25000. */
    boolean rule6LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SIGNAT_07: score >= 12. */
    boolean rule7Score(Signature signature) {
        return signature.getScore() >= 12;
    }

    /** SIGNAT_08: term < 24. */
    boolean rule8Term(Signature signature) {
        return signature.getTerm() < 24;
    }

    /** SIGNAT_09: attempts >= 26. */
    boolean rule9Attempts(Signature signature) {
        return signature.getAttempts() >= 26;
    }

    /** SIGNAT_10: amount < 5000. */
    boolean rule10Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SIGNAT_11: priority < 19. */
    boolean rule11Priority(Signature signature) {
        return signature.getPriority() < 19;
    }

    /** SIGNAT_12: feeAmount > 500. */
    boolean rule12FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SIGNAT_13: ratePercent >= 24.16. */
    boolean rule13RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("24.16")) >= 0;
    }

    /** SIGNAT_14: limitAmount < 25000. */
    boolean rule14LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SIGNAT_15: score < 2. */
    boolean rule15Score(Signature signature) {
        return signature.getScore() < 2;
    }

    /** SIGNAT_16: term < 33. */
    boolean rule16Term(Signature signature) {
        return signature.getTerm() < 33;
    }

    /** SIGNAT_17: attempts >= 6. */
    boolean rule17Attempts(Signature signature) {
        return signature.getAttempts() >= 6;
    }

    /** SIGNAT_18: amount < 5000. */
    boolean rule18Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SIGNAT_19: priority < 2. */
    boolean rule19Priority(Signature signature) {
        return signature.getPriority() < 2;
    }

    /** SIGNAT_20: feeAmount > 5000. */
    boolean rule20FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SIGNAT_21: ratePercent > 13.78. */
    boolean rule21RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("13.78")) > 0;
    }

    /** SIGNAT_22: limitAmount > 25000. */
    boolean rule22LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SIGNAT_23: score < 34. */
    boolean rule23Score(Signature signature) {
        return signature.getScore() < 34;
    }

    /** SIGNAT_24: term > 34. */
    boolean rule24Term(Signature signature) {
        return signature.getTerm() > 34;
    }

    /** SIGNAT_25: attempts >= 39. */
    boolean rule25Attempts(Signature signature) {
        return signature.getAttempts() >= 39;
    }

    /** SIGNAT_26: amount >= 10000. */
    boolean rule26Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SIGNAT_27: priority < 2. */
    boolean rule27Priority(Signature signature) {
        return signature.getPriority() < 2;
    }

    /** SIGNAT_28: feeAmount > 10000. */
    boolean rule28FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SIGNAT_29: ratePercent > 9.8. */
    boolean rule29RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("9.8")) > 0;
    }

    /** SIGNAT_30: limitAmount >= 10000. */
    boolean rule30LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SIGNAT_31: score >= 14. */
    boolean rule31Score(Signature signature) {
        return signature.getScore() >= 14;
    }

    /** SIGNAT_32: term < 6. */
    boolean rule32Term(Signature signature) {
        return signature.getTerm() < 6;
    }

    /** SIGNAT_33: attempts >= 8. */
    boolean rule33Attempts(Signature signature) {
        return signature.getAttempts() >= 8;
    }

    /** SIGNAT_34: amount < 2500. */
    boolean rule34Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SIGNAT_35: priority > 19. */
    boolean rule35Priority(Signature signature) {
        return signature.getPriority() > 19;
    }

    /** SIGNAT_36: feeAmount > 1000. */
    boolean rule36FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SIGNAT_37: ratePercent > 13.06. */
    boolean rule37RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("13.06")) > 0;
    }

    /** SIGNAT_38: limitAmount > 10000. */
    boolean rule38LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SIGNAT_39: score < 25. */
    boolean rule39Score(Signature signature) {
        return signature.getScore() < 25;
    }

    /** SIGNAT_40: term > 13. */
    boolean rule40Term(Signature signature) {
        return signature.getTerm() > 13;
    }

    /** SIGNAT_41: attempts < 26. */
    boolean rule41Attempts(Signature signature) {
        return signature.getAttempts() < 26;
    }

    /** SIGNAT_42: amount > 5000. */
    boolean rule42Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SIGNAT_43: priority >= 3. */
    boolean rule43Priority(Signature signature) {
        return signature.getPriority() >= 3;
    }

    /** SIGNAT_44: feeAmount >= 2500. */
    boolean rule44FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SIGNAT_45: ratePercent >= 21.09. */
    boolean rule45RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("21.09")) >= 0;
    }

    /** SIGNAT_46: limitAmount > 500. */
    boolean rule46LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SIGNAT_47: score >= 28. */
    boolean rule47Score(Signature signature) {
        return signature.getScore() >= 28;
    }

    /** SIGNAT_48: term >= 2. */
    boolean rule48Term(Signature signature) {
        return signature.getTerm() >= 2;
    }

    /** SIGNAT_49: attempts < 8. */
    boolean rule49Attempts(Signature signature) {
        return signature.getAttempts() < 8;
    }

    /** SIGNAT_50: amount >= 2500. */
    boolean rule50Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SIGNAT_51: priority >= 38. */
    boolean rule51Priority(Signature signature) {
        return signature.getPriority() >= 38;
    }

    /** SIGNAT_52: feeAmount >= 25000. */
    boolean rule52FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SIGNAT_53: ratePercent >= 19.33. */
    boolean rule53RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("19.33")) >= 0;
    }

    /** SIGNAT_54: limitAmount >= 2500. */
    boolean rule54LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SIGNAT_55: score >= 26. */
    boolean rule55Score(Signature signature) {
        return signature.getScore() >= 26;
    }

    /** SIGNAT_56: term < 5. */
    boolean rule56Term(Signature signature) {
        return signature.getTerm() < 5;
    }

    /** SIGNAT_57: attempts >= 4. */
    boolean rule57Attempts(Signature signature) {
        return signature.getAttempts() >= 4;
    }

    /** SIGNAT_58: amount >= 5000. */
    boolean rule58Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SIGNAT_59: priority < 17. */
    boolean rule59Priority(Signature signature) {
        return signature.getPriority() < 17;
    }

    /** SIGNAT_60: feeAmount < 2500. */
    boolean rule60FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SIGNAT_61: ratePercent < 7.69. */
    boolean rule61RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("7.69")) < 0;
    }

    /** SIGNAT_62: limitAmount >= 10000. */
    boolean rule62LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SIGNAT_63: score < 29. */
    boolean rule63Score(Signature signature) {
        return signature.getScore() < 29;
    }

    /** SIGNAT_64: term > 26. */
    boolean rule64Term(Signature signature) {
        return signature.getTerm() > 26;
    }

    /** SIGNAT_65: attempts > 31. */
    boolean rule65Attempts(Signature signature) {
        return signature.getAttempts() > 31;
    }

    /** SIGNAT_66: amount >= 250. */
    boolean rule66Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SIGNAT_67: priority < 28. */
    boolean rule67Priority(Signature signature) {
        return signature.getPriority() < 28;
    }

    /** SIGNAT_68: feeAmount >= 5000. */
    boolean rule68FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SIGNAT_69: ratePercent >= 1.31. */
    boolean rule69RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("1.31")) >= 0;
    }

    /** SIGNAT_70: limitAmount >= 1000. */
    boolean rule70LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SIGNAT_71: score < 22. */
    boolean rule71Score(Signature signature) {
        return signature.getScore() < 22;
    }

    /** SIGNAT_72: term >= 24. */
    boolean rule72Term(Signature signature) {
        return signature.getTerm() >= 24;
    }

    /** SIGNAT_73: attempts > 7. */
    boolean rule73Attempts(Signature signature) {
        return signature.getAttempts() > 7;
    }

    /** SIGNAT_74: amount > 2500. */
    boolean rule74Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SIGNAT_75: priority < 37. */
    boolean rule75Priority(Signature signature) {
        return signature.getPriority() < 37;
    }

    /** SIGNAT_76: feeAmount < 500. */
    boolean rule76FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SIGNAT_77: ratePercent < 8.01. */
    boolean rule77RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("8.01")) < 0;
    }

    /** SIGNAT_78: limitAmount < 5000. */
    boolean rule78LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SIGNAT_79: score > 19. */
    boolean rule79Score(Signature signature) {
        return signature.getScore() > 19;
    }

    /** SIGNAT_80: term < 26. */
    boolean rule80Term(Signature signature) {
        return signature.getTerm() < 26;
    }

    /** SIGNAT_81: attempts >= 25. */
    boolean rule81Attempts(Signature signature) {
        return signature.getAttempts() >= 25;
    }

    /** SIGNAT_82: amount < 25000. */
    boolean rule82Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SIGNAT_83: priority >= 34. */
    boolean rule83Priority(Signature signature) {
        return signature.getPriority() >= 34;
    }

    /** SIGNAT_84: feeAmount >= 10000. */
    boolean rule84FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SIGNAT_85: ratePercent >= 26.77. */
    boolean rule85RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("26.77")) >= 0;
    }

    /** SIGNAT_86: limitAmount >= 250. */
    boolean rule86LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SIGNAT_87: score > 3. */
    boolean rule87Score(Signature signature) {
        return signature.getScore() > 3;
    }

    /** SIGNAT_88: term > 21. */
    boolean rule88Term(Signature signature) {
        return signature.getTerm() > 21;
    }

    /** SIGNAT_89: attempts >= 16. */
    boolean rule89Attempts(Signature signature) {
        return signature.getAttempts() >= 16;
    }

    /** SIGNAT_90: amount >= 25000. */
    boolean rule90Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SIGNAT_91: priority < 7. */
    boolean rule91Priority(Signature signature) {
        return signature.getPriority() < 7;
    }

    /** SIGNAT_92: feeAmount > 250. */
    boolean rule92FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SIGNAT_93: ratePercent >= 16.46. */
    boolean rule93RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("16.46")) >= 0;
    }

    /** SIGNAT_94: limitAmount < 1000. */
    boolean rule94LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SIGNAT_95: score > 11. */
    boolean rule95Score(Signature signature) {
        return signature.getScore() > 11;
    }

    /** SIGNAT_96: term >= 39. */
    boolean rule96Term(Signature signature) {
        return signature.getTerm() >= 39;
    }

    /** SIGNAT_97: attempts > 29. */
    boolean rule97Attempts(Signature signature) {
        return signature.getAttempts() > 29;
    }
}

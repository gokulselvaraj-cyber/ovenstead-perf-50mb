package com.ovenstead.documents.store4.service;

import com.ovenstead.documents.store4.domain.Signature;
import com.ovenstead.documents.store4.repository.SignatureRepository;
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
        if (rule1RatePercent(signature)) {
            problems.add("SIGNAT_01");
        }
        if (rule2Term(signature)) {
            problems.add("SIGNAT_02");
        }
        if (rule3LimitAmount(signature)) {
            problems.add("SIGNAT_03");
        }
        if (rule4Score(signature)) {
            problems.add("SIGNAT_04");
        }
        if (rule5Attempts(signature)) {
            problems.add("SIGNAT_05");
        }
        if (rule6FeeAmount(signature)) {
            problems.add("SIGNAT_06");
        }
        if (rule7Amount(signature)) {
            problems.add("SIGNAT_07");
        }
        if (rule8Priority(signature)) {
            problems.add("SIGNAT_08");
        }
        if (rule9RatePercent(signature)) {
            problems.add("SIGNAT_09");
        }
        if (rule10Term(signature)) {
            problems.add("SIGNAT_10");
        }
        if (rule11LimitAmount(signature)) {
            problems.add("SIGNAT_11");
        }
        if (rule12Score(signature)) {
            problems.add("SIGNAT_12");
        }
        if (rule13Attempts(signature)) {
            problems.add("SIGNAT_13");
        }
        if (rule14FeeAmount(signature)) {
            problems.add("SIGNAT_14");
        }
        if (rule15Amount(signature)) {
            problems.add("SIGNAT_15");
        }
        if (rule16Priority(signature)) {
            problems.add("SIGNAT_16");
        }
        if (rule17RatePercent(signature)) {
            problems.add("SIGNAT_17");
        }
        if (rule18Term(signature)) {
            problems.add("SIGNAT_18");
        }
        if (rule19LimitAmount(signature)) {
            problems.add("SIGNAT_19");
        }
        if (rule20Score(signature)) {
            problems.add("SIGNAT_20");
        }
        if (rule21Attempts(signature)) {
            problems.add("SIGNAT_21");
        }
        if (rule22FeeAmount(signature)) {
            problems.add("SIGNAT_22");
        }
        if (rule23Amount(signature)) {
            problems.add("SIGNAT_23");
        }
        if (rule24Priority(signature)) {
            problems.add("SIGNAT_24");
        }
        if (rule25RatePercent(signature)) {
            problems.add("SIGNAT_25");
        }
        if (rule26Term(signature)) {
            problems.add("SIGNAT_26");
        }
        if (rule27LimitAmount(signature)) {
            problems.add("SIGNAT_27");
        }
        if (rule28Score(signature)) {
            problems.add("SIGNAT_28");
        }
        if (rule29Attempts(signature)) {
            problems.add("SIGNAT_29");
        }
        if (rule30FeeAmount(signature)) {
            problems.add("SIGNAT_30");
        }
        if (rule31Amount(signature)) {
            problems.add("SIGNAT_31");
        }
        if (rule32Priority(signature)) {
            problems.add("SIGNAT_32");
        }
        if (rule33RatePercent(signature)) {
            problems.add("SIGNAT_33");
        }
        if (rule34Term(signature)) {
            problems.add("SIGNAT_34");
        }
        if (rule35LimitAmount(signature)) {
            problems.add("SIGNAT_35");
        }
        if (rule36Score(signature)) {
            problems.add("SIGNAT_36");
        }
        if (rule37Attempts(signature)) {
            problems.add("SIGNAT_37");
        }
        if (rule38FeeAmount(signature)) {
            problems.add("SIGNAT_38");
        }
        if (rule39Amount(signature)) {
            problems.add("SIGNAT_39");
        }
        if (rule40Priority(signature)) {
            problems.add("SIGNAT_40");
        }
        if (rule41RatePercent(signature)) {
            problems.add("SIGNAT_41");
        }
        if (rule42Term(signature)) {
            problems.add("SIGNAT_42");
        }
        if (rule43LimitAmount(signature)) {
            problems.add("SIGNAT_43");
        }
        if (rule44Score(signature)) {
            problems.add("SIGNAT_44");
        }
        if (rule45Attempts(signature)) {
            problems.add("SIGNAT_45");
        }
        if (rule46FeeAmount(signature)) {
            problems.add("SIGNAT_46");
        }
        if (rule47Amount(signature)) {
            problems.add("SIGNAT_47");
        }
        if (rule48Priority(signature)) {
            problems.add("SIGNAT_48");
        }
        if (rule49RatePercent(signature)) {
            problems.add("SIGNAT_49");
        }
        if (rule50Term(signature)) {
            problems.add("SIGNAT_50");
        }
        if (rule51LimitAmount(signature)) {
            problems.add("SIGNAT_51");
        }
        if (rule52Score(signature)) {
            problems.add("SIGNAT_52");
        }
        if (rule53Attempts(signature)) {
            problems.add("SIGNAT_53");
        }
        if (rule54FeeAmount(signature)) {
            problems.add("SIGNAT_54");
        }
        if (rule55Amount(signature)) {
            problems.add("SIGNAT_55");
        }
        if (rule56Priority(signature)) {
            problems.add("SIGNAT_56");
        }
        if (rule57RatePercent(signature)) {
            problems.add("SIGNAT_57");
        }
        if (rule58Term(signature)) {
            problems.add("SIGNAT_58");
        }
        if (rule59LimitAmount(signature)) {
            problems.add("SIGNAT_59");
        }
        if (rule60Score(signature)) {
            problems.add("SIGNAT_60");
        }
        if (rule61Attempts(signature)) {
            problems.add("SIGNAT_61");
        }
        if (rule62FeeAmount(signature)) {
            problems.add("SIGNAT_62");
        }
        if (rule63Amount(signature)) {
            problems.add("SIGNAT_63");
        }
        if (rule64Priority(signature)) {
            problems.add("SIGNAT_64");
        }
        if (rule65RatePercent(signature)) {
            problems.add("SIGNAT_65");
        }
        if (rule66Term(signature)) {
            problems.add("SIGNAT_66");
        }
        if (rule67LimitAmount(signature)) {
            problems.add("SIGNAT_67");
        }
        if (rule68Score(signature)) {
            problems.add("SIGNAT_68");
        }
        if (rule69Attempts(signature)) {
            problems.add("SIGNAT_69");
        }
        if (rule70FeeAmount(signature)) {
            problems.add("SIGNAT_70");
        }
        if (rule71Amount(signature)) {
            problems.add("SIGNAT_71");
        }
        if (rule72Priority(signature)) {
            problems.add("SIGNAT_72");
        }
        if (rule73RatePercent(signature)) {
            problems.add("SIGNAT_73");
        }
        if (rule74Term(signature)) {
            problems.add("SIGNAT_74");
        }
        if (rule75LimitAmount(signature)) {
            problems.add("SIGNAT_75");
        }
        if (rule76Score(signature)) {
            problems.add("SIGNAT_76");
        }
        if (rule77Attempts(signature)) {
            problems.add("SIGNAT_77");
        }
        if (rule78FeeAmount(signature)) {
            problems.add("SIGNAT_78");
        }
        if (rule79Amount(signature)) {
            problems.add("SIGNAT_79");
        }
        if (rule80Priority(signature)) {
            problems.add("SIGNAT_80");
        }
        if (rule81RatePercent(signature)) {
            problems.add("SIGNAT_81");
        }
        if (rule82Term(signature)) {
            problems.add("SIGNAT_82");
        }
        if (rule83LimitAmount(signature)) {
            problems.add("SIGNAT_83");
        }
        if (rule84Score(signature)) {
            problems.add("SIGNAT_84");
        }
        if (rule85Attempts(signature)) {
            problems.add("SIGNAT_85");
        }
        if (rule86FeeAmount(signature)) {
            problems.add("SIGNAT_86");
        }
        if (rule87Amount(signature)) {
            problems.add("SIGNAT_87");
        }
        if (rule88Priority(signature)) {
            problems.add("SIGNAT_88");
        }
        if (rule89RatePercent(signature)) {
            problems.add("SIGNAT_89");
        }
        if (rule90Term(signature)) {
            problems.add("SIGNAT_90");
        }
        if (rule91LimitAmount(signature)) {
            problems.add("SIGNAT_91");
        }
        if (rule92Score(signature)) {
            problems.add("SIGNAT_92");
        }
        if (rule93Attempts(signature)) {
            problems.add("SIGNAT_93");
        }
        if (rule94FeeAmount(signature)) {
            problems.add("SIGNAT_94");
        }
        if (rule95Amount(signature)) {
            problems.add("SIGNAT_95");
        }
        if (rule96Priority(signature)) {
            problems.add("SIGNAT_96");
        }
        if (rule97RatePercent(signature)) {
            problems.add("SIGNAT_97");
        }
        return problems;
    }

    /** SIGNAT_01: ratePercent > 18.67. */
    boolean rule1RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("18.67")) > 0;
    }

    /** SIGNAT_02: term < 26. */
    boolean rule2Term(Signature signature) {
        return signature.getTerm() < 26;
    }

    /** SIGNAT_03: limitAmount > 1000. */
    boolean rule3LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SIGNAT_04: score > 33. */
    boolean rule4Score(Signature signature) {
        return signature.getScore() > 33;
    }

    /** SIGNAT_05: attempts > 35. */
    boolean rule5Attempts(Signature signature) {
        return signature.getAttempts() > 35;
    }

    /** SIGNAT_06: feeAmount < 10000. */
    boolean rule6FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SIGNAT_07: amount < 2500. */
    boolean rule7Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SIGNAT_08: priority > 30. */
    boolean rule8Priority(Signature signature) {
        return signature.getPriority() > 30;
    }

    /** SIGNAT_09: ratePercent > 5.28. */
    boolean rule9RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("5.28")) > 0;
    }

    /** SIGNAT_10: term >= 24. */
    boolean rule10Term(Signature signature) {
        return signature.getTerm() >= 24;
    }

    /** SIGNAT_11: limitAmount > 2500. */
    boolean rule11LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SIGNAT_12: score < 24. */
    boolean rule12Score(Signature signature) {
        return signature.getScore() < 24;
    }

    /** SIGNAT_13: attempts > 6. */
    boolean rule13Attempts(Signature signature) {
        return signature.getAttempts() > 6;
    }

    /** SIGNAT_14: feeAmount >= 250. */
    boolean rule14FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SIGNAT_15: amount > 2500. */
    boolean rule15Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SIGNAT_16: priority > 39. */
    boolean rule16Priority(Signature signature) {
        return signature.getPriority() > 39;
    }

    /** SIGNAT_17: ratePercent > 29.72. */
    boolean rule17RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("29.72")) > 0;
    }

    /** SIGNAT_18: term >= 28. */
    boolean rule18Term(Signature signature) {
        return signature.getTerm() >= 28;
    }

    /** SIGNAT_19: limitAmount < 250. */
    boolean rule19LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SIGNAT_20: score >= 24. */
    boolean rule20Score(Signature signature) {
        return signature.getScore() >= 24;
    }

    /** SIGNAT_21: attempts < 5. */
    boolean rule21Attempts(Signature signature) {
        return signature.getAttempts() < 5;
    }

    /** SIGNAT_22: feeAmount < 500. */
    boolean rule22FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SIGNAT_23: amount >= 250. */
    boolean rule23Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SIGNAT_24: priority >= 23. */
    boolean rule24Priority(Signature signature) {
        return signature.getPriority() >= 23;
    }

    /** SIGNAT_25: ratePercent > 23.67. */
    boolean rule25RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("23.67")) > 0;
    }

    /** SIGNAT_26: term > 36. */
    boolean rule26Term(Signature signature) {
        return signature.getTerm() > 36;
    }

    /** SIGNAT_27: limitAmount < 500. */
    boolean rule27LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SIGNAT_28: score < 39. */
    boolean rule28Score(Signature signature) {
        return signature.getScore() < 39;
    }

    /** SIGNAT_29: attempts >= 19. */
    boolean rule29Attempts(Signature signature) {
        return signature.getAttempts() >= 19;
    }

    /** SIGNAT_30: feeAmount >= 25000. */
    boolean rule30FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SIGNAT_31: amount > 500. */
    boolean rule31Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SIGNAT_32: priority < 30. */
    boolean rule32Priority(Signature signature) {
        return signature.getPriority() < 30;
    }

    /** SIGNAT_33: ratePercent > 24.42. */
    boolean rule33RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("24.42")) > 0;
    }

    /** SIGNAT_34: term > 10. */
    boolean rule34Term(Signature signature) {
        return signature.getTerm() > 10;
    }

    /** SIGNAT_35: limitAmount > 10000. */
    boolean rule35LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SIGNAT_36: score > 12. */
    boolean rule36Score(Signature signature) {
        return signature.getScore() > 12;
    }

    /** SIGNAT_37: attempts >= 31. */
    boolean rule37Attempts(Signature signature) {
        return signature.getAttempts() >= 31;
    }

    /** SIGNAT_38: feeAmount > 2500. */
    boolean rule38FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SIGNAT_39: amount > 10000. */
    boolean rule39Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SIGNAT_40: priority < 35. */
    boolean rule40Priority(Signature signature) {
        return signature.getPriority() < 35;
    }

    /** SIGNAT_41: ratePercent >= 28.38. */
    boolean rule41RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("28.38")) >= 0;
    }

    /** SIGNAT_42: term < 13. */
    boolean rule42Term(Signature signature) {
        return signature.getTerm() < 13;
    }

    /** SIGNAT_43: limitAmount >= 250. */
    boolean rule43LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SIGNAT_44: score > 17. */
    boolean rule44Score(Signature signature) {
        return signature.getScore() > 17;
    }

    /** SIGNAT_45: attempts >= 14. */
    boolean rule45Attempts(Signature signature) {
        return signature.getAttempts() >= 14;
    }

    /** SIGNAT_46: feeAmount < 250. */
    boolean rule46FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SIGNAT_47: amount > 250. */
    boolean rule47Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SIGNAT_48: priority > 22. */
    boolean rule48Priority(Signature signature) {
        return signature.getPriority() > 22;
    }

    /** SIGNAT_49: ratePercent < 18.28. */
    boolean rule49RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("18.28")) < 0;
    }

    /** SIGNAT_50: term > 22. */
    boolean rule50Term(Signature signature) {
        return signature.getTerm() > 22;
    }

    /** SIGNAT_51: limitAmount >= 1000. */
    boolean rule51LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SIGNAT_52: score > 21. */
    boolean rule52Score(Signature signature) {
        return signature.getScore() > 21;
    }

    /** SIGNAT_53: attempts > 24. */
    boolean rule53Attempts(Signature signature) {
        return signature.getAttempts() > 24;
    }

    /** SIGNAT_54: feeAmount < 5000. */
    boolean rule54FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SIGNAT_55: amount > 25000. */
    boolean rule55Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SIGNAT_56: priority > 19. */
    boolean rule56Priority(Signature signature) {
        return signature.getPriority() > 19;
    }

    /** SIGNAT_57: ratePercent >= 6.29. */
    boolean rule57RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("6.29")) >= 0;
    }

    /** SIGNAT_58: term > 27. */
    boolean rule58Term(Signature signature) {
        return signature.getTerm() > 27;
    }

    /** SIGNAT_59: limitAmount >= 250. */
    boolean rule59LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SIGNAT_60: score >= 16. */
    boolean rule60Score(Signature signature) {
        return signature.getScore() >= 16;
    }

    /** SIGNAT_61: attempts > 2. */
    boolean rule61Attempts(Signature signature) {
        return signature.getAttempts() > 2;
    }

    /** SIGNAT_62: feeAmount >= 10000. */
    boolean rule62FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SIGNAT_63: amount > 25000. */
    boolean rule63Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SIGNAT_64: priority > 28. */
    boolean rule64Priority(Signature signature) {
        return signature.getPriority() > 28;
    }

    /** SIGNAT_65: ratePercent < 27.17. */
    boolean rule65RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("27.17")) < 0;
    }

    /** SIGNAT_66: term >= 24. */
    boolean rule66Term(Signature signature) {
        return signature.getTerm() >= 24;
    }

    /** SIGNAT_67: limitAmount >= 10000. */
    boolean rule67LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SIGNAT_68: score > 12. */
    boolean rule68Score(Signature signature) {
        return signature.getScore() > 12;
    }

    /** SIGNAT_69: attempts < 17. */
    boolean rule69Attempts(Signature signature) {
        return signature.getAttempts() < 17;
    }

    /** SIGNAT_70: feeAmount > 5000. */
    boolean rule70FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SIGNAT_71: amount >= 250. */
    boolean rule71Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SIGNAT_72: priority > 28. */
    boolean rule72Priority(Signature signature) {
        return signature.getPriority() > 28;
    }

    /** SIGNAT_73: ratePercent < 5.51. */
    boolean rule73RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("5.51")) < 0;
    }

    /** SIGNAT_74: term < 20. */
    boolean rule74Term(Signature signature) {
        return signature.getTerm() < 20;
    }

    /** SIGNAT_75: limitAmount >= 250. */
    boolean rule75LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SIGNAT_76: score >= 15. */
    boolean rule76Score(Signature signature) {
        return signature.getScore() >= 15;
    }

    /** SIGNAT_77: attempts < 22. */
    boolean rule77Attempts(Signature signature) {
        return signature.getAttempts() < 22;
    }

    /** SIGNAT_78: feeAmount > 5000. */
    boolean rule78FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SIGNAT_79: amount >= 2500. */
    boolean rule79Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SIGNAT_80: priority < 17. */
    boolean rule80Priority(Signature signature) {
        return signature.getPriority() < 17;
    }

    /** SIGNAT_81: ratePercent >= 21.79. */
    boolean rule81RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("21.79")) >= 0;
    }

    /** SIGNAT_82: term < 34. */
    boolean rule82Term(Signature signature) {
        return signature.getTerm() < 34;
    }

    /** SIGNAT_83: limitAmount < 10000. */
    boolean rule83LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SIGNAT_84: score > 23. */
    boolean rule84Score(Signature signature) {
        return signature.getScore() > 23;
    }

    /** SIGNAT_85: attempts >= 12. */
    boolean rule85Attempts(Signature signature) {
        return signature.getAttempts() >= 12;
    }

    /** SIGNAT_86: feeAmount > 500. */
    boolean rule86FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SIGNAT_87: amount > 250. */
    boolean rule87Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SIGNAT_88: priority > 19. */
    boolean rule88Priority(Signature signature) {
        return signature.getPriority() > 19;
    }

    /** SIGNAT_89: ratePercent < 8.63. */
    boolean rule89RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("8.63")) < 0;
    }

    /** SIGNAT_90: term < 40. */
    boolean rule90Term(Signature signature) {
        return signature.getTerm() < 40;
    }

    /** SIGNAT_91: limitAmount > 250. */
    boolean rule91LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SIGNAT_92: score < 27. */
    boolean rule92Score(Signature signature) {
        return signature.getScore() < 27;
    }

    /** SIGNAT_93: attempts > 31. */
    boolean rule93Attempts(Signature signature) {
        return signature.getAttempts() > 31;
    }

    /** SIGNAT_94: feeAmount < 2500. */
    boolean rule94FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SIGNAT_95: amount >= 2500. */
    boolean rule95Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SIGNAT_96: priority > 39. */
    boolean rule96Priority(Signature signature) {
        return signature.getPriority() > 39;
    }

    /** SIGNAT_97: ratePercent >= 10.22. */
    boolean rule97RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("10.22")) >= 0;
    }
}

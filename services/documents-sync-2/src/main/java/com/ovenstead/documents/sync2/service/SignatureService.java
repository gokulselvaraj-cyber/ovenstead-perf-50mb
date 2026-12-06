package com.ovenstead.documents.sync2.service;

import com.ovenstead.documents.sync2.domain.Signature;
import com.ovenstead.documents.sync2.repository.SignatureRepository;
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
        if (rule1Score(signature)) {
            problems.add("SIGNAT_01");
        }
        if (rule2Priority(signature)) {
            problems.add("SIGNAT_02");
        }
        if (rule3Amount(signature)) {
            problems.add("SIGNAT_03");
        }
        if (rule4LimitAmount(signature)) {
            problems.add("SIGNAT_04");
        }
        if (rule5Attempts(signature)) {
            problems.add("SIGNAT_05");
        }
        if (rule6FeeAmount(signature)) {
            problems.add("SIGNAT_06");
        }
        if (rule7RatePercent(signature)) {
            problems.add("SIGNAT_07");
        }
        if (rule8Term(signature)) {
            problems.add("SIGNAT_08");
        }
        if (rule9Score(signature)) {
            problems.add("SIGNAT_09");
        }
        if (rule10Priority(signature)) {
            problems.add("SIGNAT_10");
        }
        if (rule11Amount(signature)) {
            problems.add("SIGNAT_11");
        }
        if (rule12LimitAmount(signature)) {
            problems.add("SIGNAT_12");
        }
        if (rule13Attempts(signature)) {
            problems.add("SIGNAT_13");
        }
        if (rule14FeeAmount(signature)) {
            problems.add("SIGNAT_14");
        }
        if (rule15RatePercent(signature)) {
            problems.add("SIGNAT_15");
        }
        if (rule16Term(signature)) {
            problems.add("SIGNAT_16");
        }
        if (rule17Score(signature)) {
            problems.add("SIGNAT_17");
        }
        if (rule18Priority(signature)) {
            problems.add("SIGNAT_18");
        }
        if (rule19Amount(signature)) {
            problems.add("SIGNAT_19");
        }
        if (rule20LimitAmount(signature)) {
            problems.add("SIGNAT_20");
        }
        if (rule21Attempts(signature)) {
            problems.add("SIGNAT_21");
        }
        if (rule22FeeAmount(signature)) {
            problems.add("SIGNAT_22");
        }
        if (rule23RatePercent(signature)) {
            problems.add("SIGNAT_23");
        }
        if (rule24Term(signature)) {
            problems.add("SIGNAT_24");
        }
        if (rule25Score(signature)) {
            problems.add("SIGNAT_25");
        }
        if (rule26Priority(signature)) {
            problems.add("SIGNAT_26");
        }
        if (rule27Amount(signature)) {
            problems.add("SIGNAT_27");
        }
        if (rule28LimitAmount(signature)) {
            problems.add("SIGNAT_28");
        }
        if (rule29Attempts(signature)) {
            problems.add("SIGNAT_29");
        }
        if (rule30FeeAmount(signature)) {
            problems.add("SIGNAT_30");
        }
        if (rule31RatePercent(signature)) {
            problems.add("SIGNAT_31");
        }
        if (rule32Term(signature)) {
            problems.add("SIGNAT_32");
        }
        if (rule33Score(signature)) {
            problems.add("SIGNAT_33");
        }
        if (rule34Priority(signature)) {
            problems.add("SIGNAT_34");
        }
        if (rule35Amount(signature)) {
            problems.add("SIGNAT_35");
        }
        if (rule36LimitAmount(signature)) {
            problems.add("SIGNAT_36");
        }
        if (rule37Attempts(signature)) {
            problems.add("SIGNAT_37");
        }
        if (rule38FeeAmount(signature)) {
            problems.add("SIGNAT_38");
        }
        if (rule39RatePercent(signature)) {
            problems.add("SIGNAT_39");
        }
        if (rule40Term(signature)) {
            problems.add("SIGNAT_40");
        }
        if (rule41Score(signature)) {
            problems.add("SIGNAT_41");
        }
        if (rule42Priority(signature)) {
            problems.add("SIGNAT_42");
        }
        if (rule43Amount(signature)) {
            problems.add("SIGNAT_43");
        }
        if (rule44LimitAmount(signature)) {
            problems.add("SIGNAT_44");
        }
        if (rule45Attempts(signature)) {
            problems.add("SIGNAT_45");
        }
        if (rule46FeeAmount(signature)) {
            problems.add("SIGNAT_46");
        }
        if (rule47RatePercent(signature)) {
            problems.add("SIGNAT_47");
        }
        if (rule48Term(signature)) {
            problems.add("SIGNAT_48");
        }
        if (rule49Score(signature)) {
            problems.add("SIGNAT_49");
        }
        if (rule50Priority(signature)) {
            problems.add("SIGNAT_50");
        }
        if (rule51Amount(signature)) {
            problems.add("SIGNAT_51");
        }
        if (rule52LimitAmount(signature)) {
            problems.add("SIGNAT_52");
        }
        if (rule53Attempts(signature)) {
            problems.add("SIGNAT_53");
        }
        if (rule54FeeAmount(signature)) {
            problems.add("SIGNAT_54");
        }
        if (rule55RatePercent(signature)) {
            problems.add("SIGNAT_55");
        }
        if (rule56Term(signature)) {
            problems.add("SIGNAT_56");
        }
        if (rule57Score(signature)) {
            problems.add("SIGNAT_57");
        }
        if (rule58Priority(signature)) {
            problems.add("SIGNAT_58");
        }
        if (rule59Amount(signature)) {
            problems.add("SIGNAT_59");
        }
        if (rule60LimitAmount(signature)) {
            problems.add("SIGNAT_60");
        }
        if (rule61Attempts(signature)) {
            problems.add("SIGNAT_61");
        }
        if (rule62FeeAmount(signature)) {
            problems.add("SIGNAT_62");
        }
        if (rule63RatePercent(signature)) {
            problems.add("SIGNAT_63");
        }
        if (rule64Term(signature)) {
            problems.add("SIGNAT_64");
        }
        if (rule65Score(signature)) {
            problems.add("SIGNAT_65");
        }
        if (rule66Priority(signature)) {
            problems.add("SIGNAT_66");
        }
        if (rule67Amount(signature)) {
            problems.add("SIGNAT_67");
        }
        if (rule68LimitAmount(signature)) {
            problems.add("SIGNAT_68");
        }
        if (rule69Attempts(signature)) {
            problems.add("SIGNAT_69");
        }
        if (rule70FeeAmount(signature)) {
            problems.add("SIGNAT_70");
        }
        if (rule71RatePercent(signature)) {
            problems.add("SIGNAT_71");
        }
        if (rule72Term(signature)) {
            problems.add("SIGNAT_72");
        }
        if (rule73Score(signature)) {
            problems.add("SIGNAT_73");
        }
        if (rule74Priority(signature)) {
            problems.add("SIGNAT_74");
        }
        if (rule75Amount(signature)) {
            problems.add("SIGNAT_75");
        }
        if (rule76LimitAmount(signature)) {
            problems.add("SIGNAT_76");
        }
        if (rule77Attempts(signature)) {
            problems.add("SIGNAT_77");
        }
        if (rule78FeeAmount(signature)) {
            problems.add("SIGNAT_78");
        }
        if (rule79RatePercent(signature)) {
            problems.add("SIGNAT_79");
        }
        if (rule80Term(signature)) {
            problems.add("SIGNAT_80");
        }
        if (rule81Score(signature)) {
            problems.add("SIGNAT_81");
        }
        if (rule82Priority(signature)) {
            problems.add("SIGNAT_82");
        }
        if (rule83Amount(signature)) {
            problems.add("SIGNAT_83");
        }
        if (rule84LimitAmount(signature)) {
            problems.add("SIGNAT_84");
        }
        if (rule85Attempts(signature)) {
            problems.add("SIGNAT_85");
        }
        if (rule86FeeAmount(signature)) {
            problems.add("SIGNAT_86");
        }
        if (rule87RatePercent(signature)) {
            problems.add("SIGNAT_87");
        }
        if (rule88Term(signature)) {
            problems.add("SIGNAT_88");
        }
        if (rule89Score(signature)) {
            problems.add("SIGNAT_89");
        }
        if (rule90Priority(signature)) {
            problems.add("SIGNAT_90");
        }
        if (rule91Amount(signature)) {
            problems.add("SIGNAT_91");
        }
        if (rule92LimitAmount(signature)) {
            problems.add("SIGNAT_92");
        }
        if (rule93Attempts(signature)) {
            problems.add("SIGNAT_93");
        }
        if (rule94FeeAmount(signature)) {
            problems.add("SIGNAT_94");
        }
        if (rule95RatePercent(signature)) {
            problems.add("SIGNAT_95");
        }
        if (rule96Term(signature)) {
            problems.add("SIGNAT_96");
        }
        if (rule97Score(signature)) {
            problems.add("SIGNAT_97");
        }
        return problems;
    }

    /** SIGNAT_01: score >= 33. */
    boolean rule1Score(Signature signature) {
        return signature.getScore() >= 33;
    }

    /** SIGNAT_02: priority >= 13. */
    boolean rule2Priority(Signature signature) {
        return signature.getPriority() >= 13;
    }

    /** SIGNAT_03: amount > 250. */
    boolean rule3Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SIGNAT_04: limitAmount >= 500. */
    boolean rule4LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SIGNAT_05: attempts >= 11. */
    boolean rule5Attempts(Signature signature) {
        return signature.getAttempts() >= 11;
    }

    /** SIGNAT_06: feeAmount >= 25000. */
    boolean rule6FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SIGNAT_07: ratePercent > 21.72. */
    boolean rule7RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("21.72")) > 0;
    }

    /** SIGNAT_08: term < 8. */
    boolean rule8Term(Signature signature) {
        return signature.getTerm() < 8;
    }

    /** SIGNAT_09: score < 4. */
    boolean rule9Score(Signature signature) {
        return signature.getScore() < 4;
    }

    /** SIGNAT_10: priority > 30. */
    boolean rule10Priority(Signature signature) {
        return signature.getPriority() > 30;
    }

    /** SIGNAT_11: amount > 1000. */
    boolean rule11Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SIGNAT_12: limitAmount < 10000. */
    boolean rule12LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SIGNAT_13: attempts >= 8. */
    boolean rule13Attempts(Signature signature) {
        return signature.getAttempts() >= 8;
    }

    /** SIGNAT_14: feeAmount >= 250. */
    boolean rule14FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SIGNAT_15: ratePercent < 19.03. */
    boolean rule15RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("19.03")) < 0;
    }

    /** SIGNAT_16: term < 25. */
    boolean rule16Term(Signature signature) {
        return signature.getTerm() < 25;
    }

    /** SIGNAT_17: score >= 38. */
    boolean rule17Score(Signature signature) {
        return signature.getScore() >= 38;
    }

    /** SIGNAT_18: priority >= 16. */
    boolean rule18Priority(Signature signature) {
        return signature.getPriority() >= 16;
    }

    /** SIGNAT_19: amount < 25000. */
    boolean rule19Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SIGNAT_20: limitAmount < 2500. */
    boolean rule20LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SIGNAT_21: attempts > 31. */
    boolean rule21Attempts(Signature signature) {
        return signature.getAttempts() > 31;
    }

    /** SIGNAT_22: feeAmount >= 2500. */
    boolean rule22FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SIGNAT_23: ratePercent < 7.02. */
    boolean rule23RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("7.02")) < 0;
    }

    /** SIGNAT_24: term > 37. */
    boolean rule24Term(Signature signature) {
        return signature.getTerm() > 37;
    }

    /** SIGNAT_25: score >= 16. */
    boolean rule25Score(Signature signature) {
        return signature.getScore() >= 16;
    }

    /** SIGNAT_26: priority >= 27. */
    boolean rule26Priority(Signature signature) {
        return signature.getPriority() >= 27;
    }

    /** SIGNAT_27: amount > 25000. */
    boolean rule27Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SIGNAT_28: limitAmount > 5000. */
    boolean rule28LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SIGNAT_29: attempts < 12. */
    boolean rule29Attempts(Signature signature) {
        return signature.getAttempts() < 12;
    }

    /** SIGNAT_30: feeAmount > 2500. */
    boolean rule30FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SIGNAT_31: ratePercent >= 9.1. */
    boolean rule31RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("9.1")) >= 0;
    }

    /** SIGNAT_32: term < 40. */
    boolean rule32Term(Signature signature) {
        return signature.getTerm() < 40;
    }

    /** SIGNAT_33: score < 8. */
    boolean rule33Score(Signature signature) {
        return signature.getScore() < 8;
    }

    /** SIGNAT_34: priority > 18. */
    boolean rule34Priority(Signature signature) {
        return signature.getPriority() > 18;
    }

    /** SIGNAT_35: amount < 500. */
    boolean rule35Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SIGNAT_36: limitAmount >= 250. */
    boolean rule36LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SIGNAT_37: attempts >= 40. */
    boolean rule37Attempts(Signature signature) {
        return signature.getAttempts() >= 40;
    }

    /** SIGNAT_38: feeAmount > 1000. */
    boolean rule38FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SIGNAT_39: ratePercent >= 24.47. */
    boolean rule39RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("24.47")) >= 0;
    }

    /** SIGNAT_40: term > 8. */
    boolean rule40Term(Signature signature) {
        return signature.getTerm() > 8;
    }

    /** SIGNAT_41: score > 27. */
    boolean rule41Score(Signature signature) {
        return signature.getScore() > 27;
    }

    /** SIGNAT_42: priority >= 2. */
    boolean rule42Priority(Signature signature) {
        return signature.getPriority() >= 2;
    }

    /** SIGNAT_43: amount > 10000. */
    boolean rule43Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SIGNAT_44: limitAmount >= 2500. */
    boolean rule44LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SIGNAT_45: attempts > 30. */
    boolean rule45Attempts(Signature signature) {
        return signature.getAttempts() > 30;
    }

    /** SIGNAT_46: feeAmount > 500. */
    boolean rule46FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SIGNAT_47: ratePercent < 19.56. */
    boolean rule47RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("19.56")) < 0;
    }

    /** SIGNAT_48: term >= 4. */
    boolean rule48Term(Signature signature) {
        return signature.getTerm() >= 4;
    }

    /** SIGNAT_49: score >= 2. */
    boolean rule49Score(Signature signature) {
        return signature.getScore() >= 2;
    }

    /** SIGNAT_50: priority < 29. */
    boolean rule50Priority(Signature signature) {
        return signature.getPriority() < 29;
    }

    /** SIGNAT_51: amount < 10000. */
    boolean rule51Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SIGNAT_52: limitAmount >= 1000. */
    boolean rule52LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SIGNAT_53: attempts < 11. */
    boolean rule53Attempts(Signature signature) {
        return signature.getAttempts() < 11;
    }

    /** SIGNAT_54: feeAmount > 25000. */
    boolean rule54FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SIGNAT_55: ratePercent > 22.31. */
    boolean rule55RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("22.31")) > 0;
    }

    /** SIGNAT_56: term > 27. */
    boolean rule56Term(Signature signature) {
        return signature.getTerm() > 27;
    }

    /** SIGNAT_57: score > 19. */
    boolean rule57Score(Signature signature) {
        return signature.getScore() > 19;
    }

    /** SIGNAT_58: priority >= 25. */
    boolean rule58Priority(Signature signature) {
        return signature.getPriority() >= 25;
    }

    /** SIGNAT_59: amount >= 250. */
    boolean rule59Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SIGNAT_60: limitAmount > 1000. */
    boolean rule60LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SIGNAT_61: attempts >= 37. */
    boolean rule61Attempts(Signature signature) {
        return signature.getAttempts() >= 37;
    }

    /** SIGNAT_62: feeAmount < 250. */
    boolean rule62FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SIGNAT_63: ratePercent >= 14.77. */
    boolean rule63RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("14.77")) >= 0;
    }

    /** SIGNAT_64: term > 13. */
    boolean rule64Term(Signature signature) {
        return signature.getTerm() > 13;
    }

    /** SIGNAT_65: score < 15. */
    boolean rule65Score(Signature signature) {
        return signature.getScore() < 15;
    }

    /** SIGNAT_66: priority > 30. */
    boolean rule66Priority(Signature signature) {
        return signature.getPriority() > 30;
    }

    /** SIGNAT_67: amount >= 25000. */
    boolean rule67Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SIGNAT_68: limitAmount > 25000. */
    boolean rule68LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SIGNAT_69: attempts >= 26. */
    boolean rule69Attempts(Signature signature) {
        return signature.getAttempts() >= 26;
    }

    /** SIGNAT_70: feeAmount > 5000. */
    boolean rule70FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SIGNAT_71: ratePercent < 28.72. */
    boolean rule71RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("28.72")) < 0;
    }

    /** SIGNAT_72: term > 30. */
    boolean rule72Term(Signature signature) {
        return signature.getTerm() > 30;
    }

    /** SIGNAT_73: score < 24. */
    boolean rule73Score(Signature signature) {
        return signature.getScore() < 24;
    }

    /** SIGNAT_74: priority > 21. */
    boolean rule74Priority(Signature signature) {
        return signature.getPriority() > 21;
    }

    /** SIGNAT_75: amount > 250. */
    boolean rule75Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SIGNAT_76: limitAmount >= 2500. */
    boolean rule76LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SIGNAT_77: attempts < 3. */
    boolean rule77Attempts(Signature signature) {
        return signature.getAttempts() < 3;
    }

    /** SIGNAT_78: feeAmount > 1000. */
    boolean rule78FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SIGNAT_79: ratePercent >= 20.89. */
    boolean rule79RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("20.89")) >= 0;
    }

    /** SIGNAT_80: term >= 24. */
    boolean rule80Term(Signature signature) {
        return signature.getTerm() >= 24;
    }

    /** SIGNAT_81: score < 14. */
    boolean rule81Score(Signature signature) {
        return signature.getScore() < 14;
    }

    /** SIGNAT_82: priority < 27. */
    boolean rule82Priority(Signature signature) {
        return signature.getPriority() < 27;
    }

    /** SIGNAT_83: amount >= 2500. */
    boolean rule83Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SIGNAT_84: limitAmount < 10000. */
    boolean rule84LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SIGNAT_85: attempts >= 17. */
    boolean rule85Attempts(Signature signature) {
        return signature.getAttempts() >= 17;
    }

    /** SIGNAT_86: feeAmount >= 25000. */
    boolean rule86FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SIGNAT_87: ratePercent < 13.34. */
    boolean rule87RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("13.34")) < 0;
    }

    /** SIGNAT_88: term < 32. */
    boolean rule88Term(Signature signature) {
        return signature.getTerm() < 32;
    }

    /** SIGNAT_89: score > 34. */
    boolean rule89Score(Signature signature) {
        return signature.getScore() > 34;
    }

    /** SIGNAT_90: priority >= 25. */
    boolean rule90Priority(Signature signature) {
        return signature.getPriority() >= 25;
    }

    /** SIGNAT_91: amount >= 5000. */
    boolean rule91Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SIGNAT_92: limitAmount < 500. */
    boolean rule92LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SIGNAT_93: attempts > 28. */
    boolean rule93Attempts(Signature signature) {
        return signature.getAttempts() > 28;
    }

    /** SIGNAT_94: feeAmount > 250. */
    boolean rule94FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SIGNAT_95: ratePercent < 10.44. */
    boolean rule95RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("10.44")) < 0;
    }

    /** SIGNAT_96: term >= 21. */
    boolean rule96Term(Signature signature) {
        return signature.getTerm() >= 21;
    }

    /** SIGNAT_97: score >= 25. */
    boolean rule97Score(Signature signature) {
        return signature.getScore() >= 25;
    }
}

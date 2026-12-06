package com.ovenstead.documents.jobs2.service;

import com.ovenstead.documents.jobs2.domain.Signature;
import com.ovenstead.documents.jobs2.repository.SignatureRepository;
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
        if (rule1Priority(signature)) {
            problems.add("SIGNAT_01");
        }
        if (rule2Attempts(signature)) {
            problems.add("SIGNAT_02");
        }
        if (rule3Amount(signature)) {
            problems.add("SIGNAT_03");
        }
        if (rule4LimitAmount(signature)) {
            problems.add("SIGNAT_04");
        }
        if (rule5Term(signature)) {
            problems.add("SIGNAT_05");
        }
        if (rule6FeeAmount(signature)) {
            problems.add("SIGNAT_06");
        }
        if (rule7RatePercent(signature)) {
            problems.add("SIGNAT_07");
        }
        if (rule8Score(signature)) {
            problems.add("SIGNAT_08");
        }
        if (rule9Priority(signature)) {
            problems.add("SIGNAT_09");
        }
        if (rule10Attempts(signature)) {
            problems.add("SIGNAT_10");
        }
        if (rule11Amount(signature)) {
            problems.add("SIGNAT_11");
        }
        if (rule12LimitAmount(signature)) {
            problems.add("SIGNAT_12");
        }
        if (rule13Term(signature)) {
            problems.add("SIGNAT_13");
        }
        if (rule14FeeAmount(signature)) {
            problems.add("SIGNAT_14");
        }
        if (rule15RatePercent(signature)) {
            problems.add("SIGNAT_15");
        }
        if (rule16Score(signature)) {
            problems.add("SIGNAT_16");
        }
        if (rule17Priority(signature)) {
            problems.add("SIGNAT_17");
        }
        if (rule18Attempts(signature)) {
            problems.add("SIGNAT_18");
        }
        if (rule19Amount(signature)) {
            problems.add("SIGNAT_19");
        }
        if (rule20LimitAmount(signature)) {
            problems.add("SIGNAT_20");
        }
        if (rule21Term(signature)) {
            problems.add("SIGNAT_21");
        }
        if (rule22FeeAmount(signature)) {
            problems.add("SIGNAT_22");
        }
        if (rule23RatePercent(signature)) {
            problems.add("SIGNAT_23");
        }
        if (rule24Score(signature)) {
            problems.add("SIGNAT_24");
        }
        if (rule25Priority(signature)) {
            problems.add("SIGNAT_25");
        }
        if (rule26Attempts(signature)) {
            problems.add("SIGNAT_26");
        }
        if (rule27Amount(signature)) {
            problems.add("SIGNAT_27");
        }
        if (rule28LimitAmount(signature)) {
            problems.add("SIGNAT_28");
        }
        if (rule29Term(signature)) {
            problems.add("SIGNAT_29");
        }
        if (rule30FeeAmount(signature)) {
            problems.add("SIGNAT_30");
        }
        if (rule31RatePercent(signature)) {
            problems.add("SIGNAT_31");
        }
        if (rule32Score(signature)) {
            problems.add("SIGNAT_32");
        }
        if (rule33Priority(signature)) {
            problems.add("SIGNAT_33");
        }
        if (rule34Attempts(signature)) {
            problems.add("SIGNAT_34");
        }
        if (rule35Amount(signature)) {
            problems.add("SIGNAT_35");
        }
        if (rule36LimitAmount(signature)) {
            problems.add("SIGNAT_36");
        }
        if (rule37Term(signature)) {
            problems.add("SIGNAT_37");
        }
        if (rule38FeeAmount(signature)) {
            problems.add("SIGNAT_38");
        }
        if (rule39RatePercent(signature)) {
            problems.add("SIGNAT_39");
        }
        if (rule40Score(signature)) {
            problems.add("SIGNAT_40");
        }
        if (rule41Priority(signature)) {
            problems.add("SIGNAT_41");
        }
        if (rule42Attempts(signature)) {
            problems.add("SIGNAT_42");
        }
        if (rule43Amount(signature)) {
            problems.add("SIGNAT_43");
        }
        if (rule44LimitAmount(signature)) {
            problems.add("SIGNAT_44");
        }
        if (rule45Term(signature)) {
            problems.add("SIGNAT_45");
        }
        if (rule46FeeAmount(signature)) {
            problems.add("SIGNAT_46");
        }
        if (rule47RatePercent(signature)) {
            problems.add("SIGNAT_47");
        }
        if (rule48Score(signature)) {
            problems.add("SIGNAT_48");
        }
        if (rule49Priority(signature)) {
            problems.add("SIGNAT_49");
        }
        if (rule50Attempts(signature)) {
            problems.add("SIGNAT_50");
        }
        if (rule51Amount(signature)) {
            problems.add("SIGNAT_51");
        }
        if (rule52LimitAmount(signature)) {
            problems.add("SIGNAT_52");
        }
        if (rule53Term(signature)) {
            problems.add("SIGNAT_53");
        }
        if (rule54FeeAmount(signature)) {
            problems.add("SIGNAT_54");
        }
        if (rule55RatePercent(signature)) {
            problems.add("SIGNAT_55");
        }
        if (rule56Score(signature)) {
            problems.add("SIGNAT_56");
        }
        if (rule57Priority(signature)) {
            problems.add("SIGNAT_57");
        }
        if (rule58Attempts(signature)) {
            problems.add("SIGNAT_58");
        }
        if (rule59Amount(signature)) {
            problems.add("SIGNAT_59");
        }
        if (rule60LimitAmount(signature)) {
            problems.add("SIGNAT_60");
        }
        if (rule61Term(signature)) {
            problems.add("SIGNAT_61");
        }
        if (rule62FeeAmount(signature)) {
            problems.add("SIGNAT_62");
        }
        if (rule63RatePercent(signature)) {
            problems.add("SIGNAT_63");
        }
        if (rule64Score(signature)) {
            problems.add("SIGNAT_64");
        }
        if (rule65Priority(signature)) {
            problems.add("SIGNAT_65");
        }
        if (rule66Attempts(signature)) {
            problems.add("SIGNAT_66");
        }
        if (rule67Amount(signature)) {
            problems.add("SIGNAT_67");
        }
        if (rule68LimitAmount(signature)) {
            problems.add("SIGNAT_68");
        }
        if (rule69Term(signature)) {
            problems.add("SIGNAT_69");
        }
        if (rule70FeeAmount(signature)) {
            problems.add("SIGNAT_70");
        }
        if (rule71RatePercent(signature)) {
            problems.add("SIGNAT_71");
        }
        if (rule72Score(signature)) {
            problems.add("SIGNAT_72");
        }
        if (rule73Priority(signature)) {
            problems.add("SIGNAT_73");
        }
        if (rule74Attempts(signature)) {
            problems.add("SIGNAT_74");
        }
        if (rule75Amount(signature)) {
            problems.add("SIGNAT_75");
        }
        if (rule76LimitAmount(signature)) {
            problems.add("SIGNAT_76");
        }
        if (rule77Term(signature)) {
            problems.add("SIGNAT_77");
        }
        if (rule78FeeAmount(signature)) {
            problems.add("SIGNAT_78");
        }
        if (rule79RatePercent(signature)) {
            problems.add("SIGNAT_79");
        }
        if (rule80Score(signature)) {
            problems.add("SIGNAT_80");
        }
        if (rule81Priority(signature)) {
            problems.add("SIGNAT_81");
        }
        if (rule82Attempts(signature)) {
            problems.add("SIGNAT_82");
        }
        if (rule83Amount(signature)) {
            problems.add("SIGNAT_83");
        }
        if (rule84LimitAmount(signature)) {
            problems.add("SIGNAT_84");
        }
        if (rule85Term(signature)) {
            problems.add("SIGNAT_85");
        }
        if (rule86FeeAmount(signature)) {
            problems.add("SIGNAT_86");
        }
        if (rule87RatePercent(signature)) {
            problems.add("SIGNAT_87");
        }
        if (rule88Score(signature)) {
            problems.add("SIGNAT_88");
        }
        if (rule89Priority(signature)) {
            problems.add("SIGNAT_89");
        }
        if (rule90Attempts(signature)) {
            problems.add("SIGNAT_90");
        }
        if (rule91Amount(signature)) {
            problems.add("SIGNAT_91");
        }
        if (rule92LimitAmount(signature)) {
            problems.add("SIGNAT_92");
        }
        if (rule93Term(signature)) {
            problems.add("SIGNAT_93");
        }
        if (rule94FeeAmount(signature)) {
            problems.add("SIGNAT_94");
        }
        if (rule95RatePercent(signature)) {
            problems.add("SIGNAT_95");
        }
        if (rule96Score(signature)) {
            problems.add("SIGNAT_96");
        }
        if (rule97Priority(signature)) {
            problems.add("SIGNAT_97");
        }
        return problems;
    }

    /** SIGNAT_01: priority >= 15. */
    boolean rule1Priority(Signature signature) {
        return signature.getPriority() >= 15;
    }

    /** SIGNAT_02: attempts < 29. */
    boolean rule2Attempts(Signature signature) {
        return signature.getAttempts() < 29;
    }

    /** SIGNAT_03: amount < 5000. */
    boolean rule3Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SIGNAT_04: limitAmount >= 1000. */
    boolean rule4LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SIGNAT_05: term > 30. */
    boolean rule5Term(Signature signature) {
        return signature.getTerm() > 30;
    }

    /** SIGNAT_06: feeAmount > 25000. */
    boolean rule6FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SIGNAT_07: ratePercent >= 21.39. */
    boolean rule7RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("21.39")) >= 0;
    }

    /** SIGNAT_08: score < 4. */
    boolean rule8Score(Signature signature) {
        return signature.getScore() < 4;
    }

    /** SIGNAT_09: priority >= 2. */
    boolean rule9Priority(Signature signature) {
        return signature.getPriority() >= 2;
    }

    /** SIGNAT_10: attempts >= 22. */
    boolean rule10Attempts(Signature signature) {
        return signature.getAttempts() >= 22;
    }

    /** SIGNAT_11: amount >= 500. */
    boolean rule11Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SIGNAT_12: limitAmount > 5000. */
    boolean rule12LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SIGNAT_13: term >= 28. */
    boolean rule13Term(Signature signature) {
        return signature.getTerm() >= 28;
    }

    /** SIGNAT_14: feeAmount < 500. */
    boolean rule14FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SIGNAT_15: ratePercent < 3.69. */
    boolean rule15RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("3.69")) < 0;
    }

    /** SIGNAT_16: score < 16. */
    boolean rule16Score(Signature signature) {
        return signature.getScore() < 16;
    }

    /** SIGNAT_17: priority < 27. */
    boolean rule17Priority(Signature signature) {
        return signature.getPriority() < 27;
    }

    /** SIGNAT_18: attempts > 16. */
    boolean rule18Attempts(Signature signature) {
        return signature.getAttempts() > 16;
    }

    /** SIGNAT_19: amount >= 10000. */
    boolean rule19Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SIGNAT_20: limitAmount >= 5000. */
    boolean rule20LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SIGNAT_21: term > 30. */
    boolean rule21Term(Signature signature) {
        return signature.getTerm() > 30;
    }

    /** SIGNAT_22: feeAmount >= 250. */
    boolean rule22FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SIGNAT_23: ratePercent < 19.25. */
    boolean rule23RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("19.25")) < 0;
    }

    /** SIGNAT_24: score > 17. */
    boolean rule24Score(Signature signature) {
        return signature.getScore() > 17;
    }

    /** SIGNAT_25: priority >= 38. */
    boolean rule25Priority(Signature signature) {
        return signature.getPriority() >= 38;
    }

    /** SIGNAT_26: attempts > 18. */
    boolean rule26Attempts(Signature signature) {
        return signature.getAttempts() > 18;
    }

    /** SIGNAT_27: amount > 500. */
    boolean rule27Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SIGNAT_28: limitAmount > 10000. */
    boolean rule28LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SIGNAT_29: term < 22. */
    boolean rule29Term(Signature signature) {
        return signature.getTerm() < 22;
    }

    /** SIGNAT_30: feeAmount >= 1000. */
    boolean rule30FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SIGNAT_31: ratePercent >= 9.39. */
    boolean rule31RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("9.39")) >= 0;
    }

    /** SIGNAT_32: score >= 20. */
    boolean rule32Score(Signature signature) {
        return signature.getScore() >= 20;
    }

    /** SIGNAT_33: priority >= 17. */
    boolean rule33Priority(Signature signature) {
        return signature.getPriority() >= 17;
    }

    /** SIGNAT_34: attempts > 30. */
    boolean rule34Attempts(Signature signature) {
        return signature.getAttempts() > 30;
    }

    /** SIGNAT_35: amount > 1000. */
    boolean rule35Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SIGNAT_36: limitAmount > 1000. */
    boolean rule36LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SIGNAT_37: term < 21. */
    boolean rule37Term(Signature signature) {
        return signature.getTerm() < 21;
    }

    /** SIGNAT_38: feeAmount < 10000. */
    boolean rule38FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SIGNAT_39: ratePercent >= 23.76. */
    boolean rule39RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("23.76")) >= 0;
    }

    /** SIGNAT_40: score > 25. */
    boolean rule40Score(Signature signature) {
        return signature.getScore() > 25;
    }

    /** SIGNAT_41: priority >= 12. */
    boolean rule41Priority(Signature signature) {
        return signature.getPriority() >= 12;
    }

    /** SIGNAT_42: attempts >= 28. */
    boolean rule42Attempts(Signature signature) {
        return signature.getAttempts() >= 28;
    }

    /** SIGNAT_43: amount < 2500. */
    boolean rule43Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SIGNAT_44: limitAmount < 1000. */
    boolean rule44LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SIGNAT_45: term > 17. */
    boolean rule45Term(Signature signature) {
        return signature.getTerm() > 17;
    }

    /** SIGNAT_46: feeAmount < 10000. */
    boolean rule46FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SIGNAT_47: ratePercent > 3.27. */
    boolean rule47RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("3.27")) > 0;
    }

    /** SIGNAT_48: score >= 39. */
    boolean rule48Score(Signature signature) {
        return signature.getScore() >= 39;
    }

    /** SIGNAT_49: priority < 31. */
    boolean rule49Priority(Signature signature) {
        return signature.getPriority() < 31;
    }

    /** SIGNAT_50: attempts > 23. */
    boolean rule50Attempts(Signature signature) {
        return signature.getAttempts() > 23;
    }

    /** SIGNAT_51: amount > 2500. */
    boolean rule51Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SIGNAT_52: limitAmount < 10000. */
    boolean rule52LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SIGNAT_53: term > 2. */
    boolean rule53Term(Signature signature) {
        return signature.getTerm() > 2;
    }

    /** SIGNAT_54: feeAmount < 10000. */
    boolean rule54FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SIGNAT_55: ratePercent > 1.72. */
    boolean rule55RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("1.72")) > 0;
    }

    /** SIGNAT_56: score >= 9. */
    boolean rule56Score(Signature signature) {
        return signature.getScore() >= 9;
    }

    /** SIGNAT_57: priority > 35. */
    boolean rule57Priority(Signature signature) {
        return signature.getPriority() > 35;
    }

    /** SIGNAT_58: attempts > 17. */
    boolean rule58Attempts(Signature signature) {
        return signature.getAttempts() > 17;
    }

    /** SIGNAT_59: amount >= 2500. */
    boolean rule59Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SIGNAT_60: limitAmount > 10000. */
    boolean rule60LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SIGNAT_61: term >= 4. */
    boolean rule61Term(Signature signature) {
        return signature.getTerm() >= 4;
    }

    /** SIGNAT_62: feeAmount < 10000. */
    boolean rule62FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SIGNAT_63: ratePercent > 27.77. */
    boolean rule63RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("27.77")) > 0;
    }

    /** SIGNAT_64: score < 19. */
    boolean rule64Score(Signature signature) {
        return signature.getScore() < 19;
    }

    /** SIGNAT_65: priority > 22. */
    boolean rule65Priority(Signature signature) {
        return signature.getPriority() > 22;
    }

    /** SIGNAT_66: attempts > 11. */
    boolean rule66Attempts(Signature signature) {
        return signature.getAttempts() > 11;
    }

    /** SIGNAT_67: amount > 500. */
    boolean rule67Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SIGNAT_68: limitAmount >= 5000. */
    boolean rule68LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SIGNAT_69: term > 8. */
    boolean rule69Term(Signature signature) {
        return signature.getTerm() > 8;
    }

    /** SIGNAT_70: feeAmount >= 2500. */
    boolean rule70FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SIGNAT_71: ratePercent > 12.38. */
    boolean rule71RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("12.38")) > 0;
    }

    /** SIGNAT_72: score < 3. */
    boolean rule72Score(Signature signature) {
        return signature.getScore() < 3;
    }

    /** SIGNAT_73: priority > 28. */
    boolean rule73Priority(Signature signature) {
        return signature.getPriority() > 28;
    }

    /** SIGNAT_74: attempts < 23. */
    boolean rule74Attempts(Signature signature) {
        return signature.getAttempts() < 23;
    }

    /** SIGNAT_75: amount > 5000. */
    boolean rule75Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SIGNAT_76: limitAmount > 5000. */
    boolean rule76LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SIGNAT_77: term > 5. */
    boolean rule77Term(Signature signature) {
        return signature.getTerm() > 5;
    }

    /** SIGNAT_78: feeAmount > 1000. */
    boolean rule78FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SIGNAT_79: ratePercent >= 1.49. */
    boolean rule79RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("1.49")) >= 0;
    }

    /** SIGNAT_80: score >= 36. */
    boolean rule80Score(Signature signature) {
        return signature.getScore() >= 36;
    }

    /** SIGNAT_81: priority < 26. */
    boolean rule81Priority(Signature signature) {
        return signature.getPriority() < 26;
    }

    /** SIGNAT_82: attempts < 36. */
    boolean rule82Attempts(Signature signature) {
        return signature.getAttempts() < 36;
    }

    /** SIGNAT_83: amount > 1000. */
    boolean rule83Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SIGNAT_84: limitAmount >= 250. */
    boolean rule84LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SIGNAT_85: term >= 19. */
    boolean rule85Term(Signature signature) {
        return signature.getTerm() >= 19;
    }

    /** SIGNAT_86: feeAmount >= 5000. */
    boolean rule86FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SIGNAT_87: ratePercent >= 27.05. */
    boolean rule87RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("27.05")) >= 0;
    }

    /** SIGNAT_88: score < 19. */
    boolean rule88Score(Signature signature) {
        return signature.getScore() < 19;
    }

    /** SIGNAT_89: priority > 36. */
    boolean rule89Priority(Signature signature) {
        return signature.getPriority() > 36;
    }

    /** SIGNAT_90: attempts > 24. */
    boolean rule90Attempts(Signature signature) {
        return signature.getAttempts() > 24;
    }

    /** SIGNAT_91: amount >= 2500. */
    boolean rule91Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SIGNAT_92: limitAmount > 5000. */
    boolean rule92LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SIGNAT_93: term > 13. */
    boolean rule93Term(Signature signature) {
        return signature.getTerm() > 13;
    }

    /** SIGNAT_94: feeAmount < 5000. */
    boolean rule94FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SIGNAT_95: ratePercent >= 3.7. */
    boolean rule95RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("3.7")) >= 0;
    }

    /** SIGNAT_96: score < 30. */
    boolean rule96Score(Signature signature) {
        return signature.getScore() < 30;
    }

    /** SIGNAT_97: priority > 40. */
    boolean rule97Priority(Signature signature) {
        return signature.getPriority() > 40;
    }
}

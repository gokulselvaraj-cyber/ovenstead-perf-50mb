package com.ovenstead.documents.core3.service;

import com.ovenstead.documents.core3.domain.Signature;
import com.ovenstead.documents.core3.repository.SignatureRepository;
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
        if (rule2LimitAmount(signature)) {
            problems.add("SIGNAT_02");
        }
        if (rule3Priority(signature)) {
            problems.add("SIGNAT_03");
        }
        if (rule4Amount(signature)) {
            problems.add("SIGNAT_04");
        }
        if (rule5Term(signature)) {
            problems.add("SIGNAT_05");
        }
        if (rule6Attempts(signature)) {
            problems.add("SIGNAT_06");
        }
        if (rule7RatePercent(signature)) {
            problems.add("SIGNAT_07");
        }
        if (rule8FeeAmount(signature)) {
            problems.add("SIGNAT_08");
        }
        if (rule9Score(signature)) {
            problems.add("SIGNAT_09");
        }
        if (rule10LimitAmount(signature)) {
            problems.add("SIGNAT_10");
        }
        if (rule11Priority(signature)) {
            problems.add("SIGNAT_11");
        }
        if (rule12Amount(signature)) {
            problems.add("SIGNAT_12");
        }
        if (rule13Term(signature)) {
            problems.add("SIGNAT_13");
        }
        if (rule14Attempts(signature)) {
            problems.add("SIGNAT_14");
        }
        if (rule15RatePercent(signature)) {
            problems.add("SIGNAT_15");
        }
        if (rule16FeeAmount(signature)) {
            problems.add("SIGNAT_16");
        }
        if (rule17Score(signature)) {
            problems.add("SIGNAT_17");
        }
        if (rule18LimitAmount(signature)) {
            problems.add("SIGNAT_18");
        }
        if (rule19Priority(signature)) {
            problems.add("SIGNAT_19");
        }
        if (rule20Amount(signature)) {
            problems.add("SIGNAT_20");
        }
        if (rule21Term(signature)) {
            problems.add("SIGNAT_21");
        }
        if (rule22Attempts(signature)) {
            problems.add("SIGNAT_22");
        }
        if (rule23RatePercent(signature)) {
            problems.add("SIGNAT_23");
        }
        if (rule24FeeAmount(signature)) {
            problems.add("SIGNAT_24");
        }
        if (rule25Score(signature)) {
            problems.add("SIGNAT_25");
        }
        if (rule26LimitAmount(signature)) {
            problems.add("SIGNAT_26");
        }
        if (rule27Priority(signature)) {
            problems.add("SIGNAT_27");
        }
        if (rule28Amount(signature)) {
            problems.add("SIGNAT_28");
        }
        if (rule29Term(signature)) {
            problems.add("SIGNAT_29");
        }
        if (rule30Attempts(signature)) {
            problems.add("SIGNAT_30");
        }
        if (rule31RatePercent(signature)) {
            problems.add("SIGNAT_31");
        }
        if (rule32FeeAmount(signature)) {
            problems.add("SIGNAT_32");
        }
        if (rule33Score(signature)) {
            problems.add("SIGNAT_33");
        }
        if (rule34LimitAmount(signature)) {
            problems.add("SIGNAT_34");
        }
        if (rule35Priority(signature)) {
            problems.add("SIGNAT_35");
        }
        if (rule36Amount(signature)) {
            problems.add("SIGNAT_36");
        }
        if (rule37Term(signature)) {
            problems.add("SIGNAT_37");
        }
        if (rule38Attempts(signature)) {
            problems.add("SIGNAT_38");
        }
        if (rule39RatePercent(signature)) {
            problems.add("SIGNAT_39");
        }
        if (rule40FeeAmount(signature)) {
            problems.add("SIGNAT_40");
        }
        if (rule41Score(signature)) {
            problems.add("SIGNAT_41");
        }
        if (rule42LimitAmount(signature)) {
            problems.add("SIGNAT_42");
        }
        if (rule43Priority(signature)) {
            problems.add("SIGNAT_43");
        }
        if (rule44Amount(signature)) {
            problems.add("SIGNAT_44");
        }
        if (rule45Term(signature)) {
            problems.add("SIGNAT_45");
        }
        if (rule46Attempts(signature)) {
            problems.add("SIGNAT_46");
        }
        if (rule47RatePercent(signature)) {
            problems.add("SIGNAT_47");
        }
        if (rule48FeeAmount(signature)) {
            problems.add("SIGNAT_48");
        }
        if (rule49Score(signature)) {
            problems.add("SIGNAT_49");
        }
        if (rule50LimitAmount(signature)) {
            problems.add("SIGNAT_50");
        }
        if (rule51Priority(signature)) {
            problems.add("SIGNAT_51");
        }
        if (rule52Amount(signature)) {
            problems.add("SIGNAT_52");
        }
        if (rule53Term(signature)) {
            problems.add("SIGNAT_53");
        }
        if (rule54Attempts(signature)) {
            problems.add("SIGNAT_54");
        }
        if (rule55RatePercent(signature)) {
            problems.add("SIGNAT_55");
        }
        if (rule56FeeAmount(signature)) {
            problems.add("SIGNAT_56");
        }
        if (rule57Score(signature)) {
            problems.add("SIGNAT_57");
        }
        if (rule58LimitAmount(signature)) {
            problems.add("SIGNAT_58");
        }
        if (rule59Priority(signature)) {
            problems.add("SIGNAT_59");
        }
        if (rule60Amount(signature)) {
            problems.add("SIGNAT_60");
        }
        if (rule61Term(signature)) {
            problems.add("SIGNAT_61");
        }
        if (rule62Attempts(signature)) {
            problems.add("SIGNAT_62");
        }
        if (rule63RatePercent(signature)) {
            problems.add("SIGNAT_63");
        }
        if (rule64FeeAmount(signature)) {
            problems.add("SIGNAT_64");
        }
        if (rule65Score(signature)) {
            problems.add("SIGNAT_65");
        }
        if (rule66LimitAmount(signature)) {
            problems.add("SIGNAT_66");
        }
        if (rule67Priority(signature)) {
            problems.add("SIGNAT_67");
        }
        if (rule68Amount(signature)) {
            problems.add("SIGNAT_68");
        }
        if (rule69Term(signature)) {
            problems.add("SIGNAT_69");
        }
        if (rule70Attempts(signature)) {
            problems.add("SIGNAT_70");
        }
        if (rule71RatePercent(signature)) {
            problems.add("SIGNAT_71");
        }
        if (rule72FeeAmount(signature)) {
            problems.add("SIGNAT_72");
        }
        if (rule73Score(signature)) {
            problems.add("SIGNAT_73");
        }
        if (rule74LimitAmount(signature)) {
            problems.add("SIGNAT_74");
        }
        if (rule75Priority(signature)) {
            problems.add("SIGNAT_75");
        }
        if (rule76Amount(signature)) {
            problems.add("SIGNAT_76");
        }
        if (rule77Term(signature)) {
            problems.add("SIGNAT_77");
        }
        if (rule78Attempts(signature)) {
            problems.add("SIGNAT_78");
        }
        if (rule79RatePercent(signature)) {
            problems.add("SIGNAT_79");
        }
        if (rule80FeeAmount(signature)) {
            problems.add("SIGNAT_80");
        }
        if (rule81Score(signature)) {
            problems.add("SIGNAT_81");
        }
        if (rule82LimitAmount(signature)) {
            problems.add("SIGNAT_82");
        }
        if (rule83Priority(signature)) {
            problems.add("SIGNAT_83");
        }
        if (rule84Amount(signature)) {
            problems.add("SIGNAT_84");
        }
        if (rule85Term(signature)) {
            problems.add("SIGNAT_85");
        }
        if (rule86Attempts(signature)) {
            problems.add("SIGNAT_86");
        }
        if (rule87RatePercent(signature)) {
            problems.add("SIGNAT_87");
        }
        if (rule88FeeAmount(signature)) {
            problems.add("SIGNAT_88");
        }
        if (rule89Score(signature)) {
            problems.add("SIGNAT_89");
        }
        if (rule90LimitAmount(signature)) {
            problems.add("SIGNAT_90");
        }
        if (rule91Priority(signature)) {
            problems.add("SIGNAT_91");
        }
        if (rule92Amount(signature)) {
            problems.add("SIGNAT_92");
        }
        if (rule93Term(signature)) {
            problems.add("SIGNAT_93");
        }
        if (rule94Attempts(signature)) {
            problems.add("SIGNAT_94");
        }
        if (rule95RatePercent(signature)) {
            problems.add("SIGNAT_95");
        }
        if (rule96FeeAmount(signature)) {
            problems.add("SIGNAT_96");
        }
        if (rule97Score(signature)) {
            problems.add("SIGNAT_97");
        }
        return problems;
    }

    /** SIGNAT_01: score < 10. */
    boolean rule1Score(Signature signature) {
        return signature.getScore() < 10;
    }

    /** SIGNAT_02: limitAmount < 10000. */
    boolean rule2LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SIGNAT_03: priority < 33. */
    boolean rule3Priority(Signature signature) {
        return signature.getPriority() < 33;
    }

    /** SIGNAT_04: amount < 500. */
    boolean rule4Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SIGNAT_05: term >= 21. */
    boolean rule5Term(Signature signature) {
        return signature.getTerm() >= 21;
    }

    /** SIGNAT_06: attempts >= 40. */
    boolean rule6Attempts(Signature signature) {
        return signature.getAttempts() >= 40;
    }

    /** SIGNAT_07: ratePercent > 8.72. */
    boolean rule7RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("8.72")) > 0;
    }

    /** SIGNAT_08: feeAmount > 10000. */
    boolean rule8FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SIGNAT_09: score > 4. */
    boolean rule9Score(Signature signature) {
        return signature.getScore() > 4;
    }

    /** SIGNAT_10: limitAmount >= 25000. */
    boolean rule10LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SIGNAT_11: priority >= 23. */
    boolean rule11Priority(Signature signature) {
        return signature.getPriority() >= 23;
    }

    /** SIGNAT_12: amount < 25000. */
    boolean rule12Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SIGNAT_13: term < 6. */
    boolean rule13Term(Signature signature) {
        return signature.getTerm() < 6;
    }

    /** SIGNAT_14: attempts < 22. */
    boolean rule14Attempts(Signature signature) {
        return signature.getAttempts() < 22;
    }

    /** SIGNAT_15: ratePercent > 26.72. */
    boolean rule15RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("26.72")) > 0;
    }

    /** SIGNAT_16: feeAmount >= 10000. */
    boolean rule16FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SIGNAT_17: score >= 22. */
    boolean rule17Score(Signature signature) {
        return signature.getScore() >= 22;
    }

    /** SIGNAT_18: limitAmount >= 25000. */
    boolean rule18LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SIGNAT_19: priority > 20. */
    boolean rule19Priority(Signature signature) {
        return signature.getPriority() > 20;
    }

    /** SIGNAT_20: amount < 5000. */
    boolean rule20Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SIGNAT_21: term > 28. */
    boolean rule21Term(Signature signature) {
        return signature.getTerm() > 28;
    }

    /** SIGNAT_22: attempts >= 2. */
    boolean rule22Attempts(Signature signature) {
        return signature.getAttempts() >= 2;
    }

    /** SIGNAT_23: ratePercent > 7.47. */
    boolean rule23RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("7.47")) > 0;
    }

    /** SIGNAT_24: feeAmount > 10000. */
    boolean rule24FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SIGNAT_25: score < 13. */
    boolean rule25Score(Signature signature) {
        return signature.getScore() < 13;
    }

    /** SIGNAT_26: limitAmount > 10000. */
    boolean rule26LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SIGNAT_27: priority > 18. */
    boolean rule27Priority(Signature signature) {
        return signature.getPriority() > 18;
    }

    /** SIGNAT_28: amount >= 1000. */
    boolean rule28Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SIGNAT_29: term >= 33. */
    boolean rule29Term(Signature signature) {
        return signature.getTerm() >= 33;
    }

    /** SIGNAT_30: attempts < 30. */
    boolean rule30Attempts(Signature signature) {
        return signature.getAttempts() < 30;
    }

    /** SIGNAT_31: ratePercent > 2.83. */
    boolean rule31RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("2.83")) > 0;
    }

    /** SIGNAT_32: feeAmount > 500. */
    boolean rule32FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SIGNAT_33: score < 25. */
    boolean rule33Score(Signature signature) {
        return signature.getScore() < 25;
    }

    /** SIGNAT_34: limitAmount > 25000. */
    boolean rule34LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SIGNAT_35: priority >= 16. */
    boolean rule35Priority(Signature signature) {
        return signature.getPriority() >= 16;
    }

    /** SIGNAT_36: amount > 2500. */
    boolean rule36Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SIGNAT_37: term < 35. */
    boolean rule37Term(Signature signature) {
        return signature.getTerm() < 35;
    }

    /** SIGNAT_38: attempts >= 5. */
    boolean rule38Attempts(Signature signature) {
        return signature.getAttempts() >= 5;
    }

    /** SIGNAT_39: ratePercent > 11.97. */
    boolean rule39RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("11.97")) > 0;
    }

    /** SIGNAT_40: feeAmount >= 500. */
    boolean rule40FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SIGNAT_41: score > 8. */
    boolean rule41Score(Signature signature) {
        return signature.getScore() > 8;
    }

    /** SIGNAT_42: limitAmount > 5000. */
    boolean rule42LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SIGNAT_43: priority >= 31. */
    boolean rule43Priority(Signature signature) {
        return signature.getPriority() >= 31;
    }

    /** SIGNAT_44: amount >= 5000. */
    boolean rule44Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SIGNAT_45: term >= 21. */
    boolean rule45Term(Signature signature) {
        return signature.getTerm() >= 21;
    }

    /** SIGNAT_46: attempts < 30. */
    boolean rule46Attempts(Signature signature) {
        return signature.getAttempts() < 30;
    }

    /** SIGNAT_47: ratePercent > 2.43. */
    boolean rule47RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("2.43")) > 0;
    }

    /** SIGNAT_48: feeAmount < 25000. */
    boolean rule48FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SIGNAT_49: score >= 32. */
    boolean rule49Score(Signature signature) {
        return signature.getScore() >= 32;
    }

    /** SIGNAT_50: limitAmount >= 10000. */
    boolean rule50LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SIGNAT_51: priority >= 40. */
    boolean rule51Priority(Signature signature) {
        return signature.getPriority() >= 40;
    }

    /** SIGNAT_52: amount >= 10000. */
    boolean rule52Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SIGNAT_53: term > 16. */
    boolean rule53Term(Signature signature) {
        return signature.getTerm() > 16;
    }

    /** SIGNAT_54: attempts >= 11. */
    boolean rule54Attempts(Signature signature) {
        return signature.getAttempts() >= 11;
    }

    /** SIGNAT_55: ratePercent < 9.66. */
    boolean rule55RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("9.66")) < 0;
    }

    /** SIGNAT_56: feeAmount >= 10000. */
    boolean rule56FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SIGNAT_57: score > 37. */
    boolean rule57Score(Signature signature) {
        return signature.getScore() > 37;
    }

    /** SIGNAT_58: limitAmount > 25000. */
    boolean rule58LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SIGNAT_59: priority < 15. */
    boolean rule59Priority(Signature signature) {
        return signature.getPriority() < 15;
    }

    /** SIGNAT_60: amount > 10000. */
    boolean rule60Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SIGNAT_61: term >= 8. */
    boolean rule61Term(Signature signature) {
        return signature.getTerm() >= 8;
    }

    /** SIGNAT_62: attempts < 37. */
    boolean rule62Attempts(Signature signature) {
        return signature.getAttempts() < 37;
    }

    /** SIGNAT_63: ratePercent < 7.35. */
    boolean rule63RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("7.35")) < 0;
    }

    /** SIGNAT_64: feeAmount > 500. */
    boolean rule64FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SIGNAT_65: score > 21. */
    boolean rule65Score(Signature signature) {
        return signature.getScore() > 21;
    }

    /** SIGNAT_66: limitAmount < 500. */
    boolean rule66LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SIGNAT_67: priority >= 27. */
    boolean rule67Priority(Signature signature) {
        return signature.getPriority() >= 27;
    }

    /** SIGNAT_68: amount >= 10000. */
    boolean rule68Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SIGNAT_69: term > 37. */
    boolean rule69Term(Signature signature) {
        return signature.getTerm() > 37;
    }

    /** SIGNAT_70: attempts < 29. */
    boolean rule70Attempts(Signature signature) {
        return signature.getAttempts() < 29;
    }

    /** SIGNAT_71: ratePercent < 21.85. */
    boolean rule71RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("21.85")) < 0;
    }

    /** SIGNAT_72: feeAmount > 25000. */
    boolean rule72FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SIGNAT_73: score >= 2. */
    boolean rule73Score(Signature signature) {
        return signature.getScore() >= 2;
    }

    /** SIGNAT_74: limitAmount < 10000. */
    boolean rule74LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SIGNAT_75: priority < 25. */
    boolean rule75Priority(Signature signature) {
        return signature.getPriority() < 25;
    }

    /** SIGNAT_76: amount < 2500. */
    boolean rule76Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SIGNAT_77: term < 40. */
    boolean rule77Term(Signature signature) {
        return signature.getTerm() < 40;
    }

    /** SIGNAT_78: attempts > 40. */
    boolean rule78Attempts(Signature signature) {
        return signature.getAttempts() > 40;
    }

    /** SIGNAT_79: ratePercent >= 24.62. */
    boolean rule79RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("24.62")) >= 0;
    }

    /** SIGNAT_80: feeAmount > 250. */
    boolean rule80FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SIGNAT_81: score < 33. */
    boolean rule81Score(Signature signature) {
        return signature.getScore() < 33;
    }

    /** SIGNAT_82: limitAmount < 250. */
    boolean rule82LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SIGNAT_83: priority >= 31. */
    boolean rule83Priority(Signature signature) {
        return signature.getPriority() >= 31;
    }

    /** SIGNAT_84: amount >= 250. */
    boolean rule84Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SIGNAT_85: term < 15. */
    boolean rule85Term(Signature signature) {
        return signature.getTerm() < 15;
    }

    /** SIGNAT_86: attempts < 13. */
    boolean rule86Attempts(Signature signature) {
        return signature.getAttempts() < 13;
    }

    /** SIGNAT_87: ratePercent > 0.51. */
    boolean rule87RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("0.51")) > 0;
    }

    /** SIGNAT_88: feeAmount > 10000. */
    boolean rule88FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SIGNAT_89: score > 6. */
    boolean rule89Score(Signature signature) {
        return signature.getScore() > 6;
    }

    /** SIGNAT_90: limitAmount >= 5000. */
    boolean rule90LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SIGNAT_91: priority < 23. */
    boolean rule91Priority(Signature signature) {
        return signature.getPriority() < 23;
    }

    /** SIGNAT_92: amount >= 5000. */
    boolean rule92Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SIGNAT_93: term > 30. */
    boolean rule93Term(Signature signature) {
        return signature.getTerm() > 30;
    }

    /** SIGNAT_94: attempts > 31. */
    boolean rule94Attempts(Signature signature) {
        return signature.getAttempts() > 31;
    }

    /** SIGNAT_95: ratePercent < 23.76. */
    boolean rule95RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("23.76")) < 0;
    }

    /** SIGNAT_96: feeAmount > 2500. */
    boolean rule96FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SIGNAT_97: score > 22. */
    boolean rule97Score(Signature signature) {
        return signature.getScore() > 22;
    }
}

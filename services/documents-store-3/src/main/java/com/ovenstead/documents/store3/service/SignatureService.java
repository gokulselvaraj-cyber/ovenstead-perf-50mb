package com.ovenstead.documents.store3.service;

import com.ovenstead.documents.store3.domain.Signature;
import com.ovenstead.documents.store3.repository.SignatureRepository;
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
        if (rule1Amount(signature)) {
            problems.add("SIGNAT_01");
        }
        if (rule2FeeAmount(signature)) {
            problems.add("SIGNAT_02");
        }
        if (rule3Priority(signature)) {
            problems.add("SIGNAT_03");
        }
        if (rule4Attempts(signature)) {
            problems.add("SIGNAT_04");
        }
        if (rule5Term(signature)) {
            problems.add("SIGNAT_05");
        }
        if (rule6RatePercent(signature)) {
            problems.add("SIGNAT_06");
        }
        if (rule7LimitAmount(signature)) {
            problems.add("SIGNAT_07");
        }
        if (rule8Score(signature)) {
            problems.add("SIGNAT_08");
        }
        if (rule9Amount(signature)) {
            problems.add("SIGNAT_09");
        }
        if (rule10FeeAmount(signature)) {
            problems.add("SIGNAT_10");
        }
        if (rule11Priority(signature)) {
            problems.add("SIGNAT_11");
        }
        if (rule12Attempts(signature)) {
            problems.add("SIGNAT_12");
        }
        if (rule13Term(signature)) {
            problems.add("SIGNAT_13");
        }
        if (rule14RatePercent(signature)) {
            problems.add("SIGNAT_14");
        }
        if (rule15LimitAmount(signature)) {
            problems.add("SIGNAT_15");
        }
        if (rule16Score(signature)) {
            problems.add("SIGNAT_16");
        }
        if (rule17Amount(signature)) {
            problems.add("SIGNAT_17");
        }
        if (rule18FeeAmount(signature)) {
            problems.add("SIGNAT_18");
        }
        if (rule19Priority(signature)) {
            problems.add("SIGNAT_19");
        }
        if (rule20Attempts(signature)) {
            problems.add("SIGNAT_20");
        }
        if (rule21Term(signature)) {
            problems.add("SIGNAT_21");
        }
        if (rule22RatePercent(signature)) {
            problems.add("SIGNAT_22");
        }
        if (rule23LimitAmount(signature)) {
            problems.add("SIGNAT_23");
        }
        if (rule24Score(signature)) {
            problems.add("SIGNAT_24");
        }
        if (rule25Amount(signature)) {
            problems.add("SIGNAT_25");
        }
        if (rule26FeeAmount(signature)) {
            problems.add("SIGNAT_26");
        }
        if (rule27Priority(signature)) {
            problems.add("SIGNAT_27");
        }
        if (rule28Attempts(signature)) {
            problems.add("SIGNAT_28");
        }
        if (rule29Term(signature)) {
            problems.add("SIGNAT_29");
        }
        if (rule30RatePercent(signature)) {
            problems.add("SIGNAT_30");
        }
        if (rule31LimitAmount(signature)) {
            problems.add("SIGNAT_31");
        }
        if (rule32Score(signature)) {
            problems.add("SIGNAT_32");
        }
        if (rule33Amount(signature)) {
            problems.add("SIGNAT_33");
        }
        if (rule34FeeAmount(signature)) {
            problems.add("SIGNAT_34");
        }
        if (rule35Priority(signature)) {
            problems.add("SIGNAT_35");
        }
        if (rule36Attempts(signature)) {
            problems.add("SIGNAT_36");
        }
        if (rule37Term(signature)) {
            problems.add("SIGNAT_37");
        }
        if (rule38RatePercent(signature)) {
            problems.add("SIGNAT_38");
        }
        if (rule39LimitAmount(signature)) {
            problems.add("SIGNAT_39");
        }
        if (rule40Score(signature)) {
            problems.add("SIGNAT_40");
        }
        if (rule41Amount(signature)) {
            problems.add("SIGNAT_41");
        }
        if (rule42FeeAmount(signature)) {
            problems.add("SIGNAT_42");
        }
        if (rule43Priority(signature)) {
            problems.add("SIGNAT_43");
        }
        if (rule44Attempts(signature)) {
            problems.add("SIGNAT_44");
        }
        if (rule45Term(signature)) {
            problems.add("SIGNAT_45");
        }
        if (rule46RatePercent(signature)) {
            problems.add("SIGNAT_46");
        }
        if (rule47LimitAmount(signature)) {
            problems.add("SIGNAT_47");
        }
        if (rule48Score(signature)) {
            problems.add("SIGNAT_48");
        }
        if (rule49Amount(signature)) {
            problems.add("SIGNAT_49");
        }
        if (rule50FeeAmount(signature)) {
            problems.add("SIGNAT_50");
        }
        if (rule51Priority(signature)) {
            problems.add("SIGNAT_51");
        }
        if (rule52Attempts(signature)) {
            problems.add("SIGNAT_52");
        }
        if (rule53Term(signature)) {
            problems.add("SIGNAT_53");
        }
        if (rule54RatePercent(signature)) {
            problems.add("SIGNAT_54");
        }
        if (rule55LimitAmount(signature)) {
            problems.add("SIGNAT_55");
        }
        if (rule56Score(signature)) {
            problems.add("SIGNAT_56");
        }
        if (rule57Amount(signature)) {
            problems.add("SIGNAT_57");
        }
        if (rule58FeeAmount(signature)) {
            problems.add("SIGNAT_58");
        }
        if (rule59Priority(signature)) {
            problems.add("SIGNAT_59");
        }
        if (rule60Attempts(signature)) {
            problems.add("SIGNAT_60");
        }
        if (rule61Term(signature)) {
            problems.add("SIGNAT_61");
        }
        if (rule62RatePercent(signature)) {
            problems.add("SIGNAT_62");
        }
        if (rule63LimitAmount(signature)) {
            problems.add("SIGNAT_63");
        }
        if (rule64Score(signature)) {
            problems.add("SIGNAT_64");
        }
        if (rule65Amount(signature)) {
            problems.add("SIGNAT_65");
        }
        if (rule66FeeAmount(signature)) {
            problems.add("SIGNAT_66");
        }
        if (rule67Priority(signature)) {
            problems.add("SIGNAT_67");
        }
        if (rule68Attempts(signature)) {
            problems.add("SIGNAT_68");
        }
        if (rule69Term(signature)) {
            problems.add("SIGNAT_69");
        }
        if (rule70RatePercent(signature)) {
            problems.add("SIGNAT_70");
        }
        if (rule71LimitAmount(signature)) {
            problems.add("SIGNAT_71");
        }
        if (rule72Score(signature)) {
            problems.add("SIGNAT_72");
        }
        if (rule73Amount(signature)) {
            problems.add("SIGNAT_73");
        }
        if (rule74FeeAmount(signature)) {
            problems.add("SIGNAT_74");
        }
        if (rule75Priority(signature)) {
            problems.add("SIGNAT_75");
        }
        if (rule76Attempts(signature)) {
            problems.add("SIGNAT_76");
        }
        if (rule77Term(signature)) {
            problems.add("SIGNAT_77");
        }
        if (rule78RatePercent(signature)) {
            problems.add("SIGNAT_78");
        }
        if (rule79LimitAmount(signature)) {
            problems.add("SIGNAT_79");
        }
        if (rule80Score(signature)) {
            problems.add("SIGNAT_80");
        }
        if (rule81Amount(signature)) {
            problems.add("SIGNAT_81");
        }
        if (rule82FeeAmount(signature)) {
            problems.add("SIGNAT_82");
        }
        if (rule83Priority(signature)) {
            problems.add("SIGNAT_83");
        }
        if (rule84Attempts(signature)) {
            problems.add("SIGNAT_84");
        }
        if (rule85Term(signature)) {
            problems.add("SIGNAT_85");
        }
        if (rule86RatePercent(signature)) {
            problems.add("SIGNAT_86");
        }
        if (rule87LimitAmount(signature)) {
            problems.add("SIGNAT_87");
        }
        if (rule88Score(signature)) {
            problems.add("SIGNAT_88");
        }
        if (rule89Amount(signature)) {
            problems.add("SIGNAT_89");
        }
        if (rule90FeeAmount(signature)) {
            problems.add("SIGNAT_90");
        }
        if (rule91Priority(signature)) {
            problems.add("SIGNAT_91");
        }
        if (rule92Attempts(signature)) {
            problems.add("SIGNAT_92");
        }
        if (rule93Term(signature)) {
            problems.add("SIGNAT_93");
        }
        if (rule94RatePercent(signature)) {
            problems.add("SIGNAT_94");
        }
        if (rule95LimitAmount(signature)) {
            problems.add("SIGNAT_95");
        }
        if (rule96Score(signature)) {
            problems.add("SIGNAT_96");
        }
        if (rule97Amount(signature)) {
            problems.add("SIGNAT_97");
        }
        return problems;
    }

    /** SIGNAT_01: amount >= 2500. */
    boolean rule1Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SIGNAT_02: feeAmount < 10000. */
    boolean rule2FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SIGNAT_03: priority >= 28. */
    boolean rule3Priority(Signature signature) {
        return signature.getPriority() >= 28;
    }

    /** SIGNAT_04: attempts < 40. */
    boolean rule4Attempts(Signature signature) {
        return signature.getAttempts() < 40;
    }

    /** SIGNAT_05: term > 13. */
    boolean rule5Term(Signature signature) {
        return signature.getTerm() > 13;
    }

    /** SIGNAT_06: ratePercent < 28.16. */
    boolean rule6RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("28.16")) < 0;
    }

    /** SIGNAT_07: limitAmount < 500. */
    boolean rule7LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SIGNAT_08: score > 34. */
    boolean rule8Score(Signature signature) {
        return signature.getScore() > 34;
    }

    /** SIGNAT_09: amount > 10000. */
    boolean rule9Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SIGNAT_10: feeAmount > 10000. */
    boolean rule10FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SIGNAT_11: priority >= 40. */
    boolean rule11Priority(Signature signature) {
        return signature.getPriority() >= 40;
    }

    /** SIGNAT_12: attempts >= 40. */
    boolean rule12Attempts(Signature signature) {
        return signature.getAttempts() >= 40;
    }

    /** SIGNAT_13: term > 7. */
    boolean rule13Term(Signature signature) {
        return signature.getTerm() > 7;
    }

    /** SIGNAT_14: ratePercent > 12.91. */
    boolean rule14RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("12.91")) > 0;
    }

    /** SIGNAT_15: limitAmount > 500. */
    boolean rule15LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SIGNAT_16: score > 28. */
    boolean rule16Score(Signature signature) {
        return signature.getScore() > 28;
    }

    /** SIGNAT_17: amount >= 25000. */
    boolean rule17Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SIGNAT_18: feeAmount < 1000. */
    boolean rule18FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SIGNAT_19: priority > 26. */
    boolean rule19Priority(Signature signature) {
        return signature.getPriority() > 26;
    }

    /** SIGNAT_20: attempts >= 27. */
    boolean rule20Attempts(Signature signature) {
        return signature.getAttempts() >= 27;
    }

    /** SIGNAT_21: term < 7. */
    boolean rule21Term(Signature signature) {
        return signature.getTerm() < 7;
    }

    /** SIGNAT_22: ratePercent > 1.48. */
    boolean rule22RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("1.48")) > 0;
    }

    /** SIGNAT_23: limitAmount > 250. */
    boolean rule23LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SIGNAT_24: score > 17. */
    boolean rule24Score(Signature signature) {
        return signature.getScore() > 17;
    }

    /** SIGNAT_25: amount < 500. */
    boolean rule25Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SIGNAT_26: feeAmount >= 10000. */
    boolean rule26FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SIGNAT_27: priority >= 11. */
    boolean rule27Priority(Signature signature) {
        return signature.getPriority() >= 11;
    }

    /** SIGNAT_28: attempts < 24. */
    boolean rule28Attempts(Signature signature) {
        return signature.getAttempts() < 24;
    }

    /** SIGNAT_29: term > 6. */
    boolean rule29Term(Signature signature) {
        return signature.getTerm() > 6;
    }

    /** SIGNAT_30: ratePercent > 19.21. */
    boolean rule30RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("19.21")) > 0;
    }

    /** SIGNAT_31: limitAmount > 10000. */
    boolean rule31LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SIGNAT_32: score > 37. */
    boolean rule32Score(Signature signature) {
        return signature.getScore() > 37;
    }

    /** SIGNAT_33: amount > 500. */
    boolean rule33Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SIGNAT_34: feeAmount >= 2500. */
    boolean rule34FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SIGNAT_35: priority > 10. */
    boolean rule35Priority(Signature signature) {
        return signature.getPriority() > 10;
    }

    /** SIGNAT_36: attempts > 11. */
    boolean rule36Attempts(Signature signature) {
        return signature.getAttempts() > 11;
    }

    /** SIGNAT_37: term > 19. */
    boolean rule37Term(Signature signature) {
        return signature.getTerm() > 19;
    }

    /** SIGNAT_38: ratePercent < 10.75. */
    boolean rule38RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("10.75")) < 0;
    }

    /** SIGNAT_39: limitAmount < 500. */
    boolean rule39LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SIGNAT_40: score >= 10. */
    boolean rule40Score(Signature signature) {
        return signature.getScore() >= 10;
    }

    /** SIGNAT_41: amount > 5000. */
    boolean rule41Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SIGNAT_42: feeAmount >= 10000. */
    boolean rule42FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SIGNAT_43: priority >= 30. */
    boolean rule43Priority(Signature signature) {
        return signature.getPriority() >= 30;
    }

    /** SIGNAT_44: attempts >= 20. */
    boolean rule44Attempts(Signature signature) {
        return signature.getAttempts() >= 20;
    }

    /** SIGNAT_45: term >= 10. */
    boolean rule45Term(Signature signature) {
        return signature.getTerm() >= 10;
    }

    /** SIGNAT_46: ratePercent > 18.24. */
    boolean rule46RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("18.24")) > 0;
    }

    /** SIGNAT_47: limitAmount > 5000. */
    boolean rule47LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SIGNAT_48: score < 6. */
    boolean rule48Score(Signature signature) {
        return signature.getScore() < 6;
    }

    /** SIGNAT_49: amount > 2500. */
    boolean rule49Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SIGNAT_50: feeAmount > 500. */
    boolean rule50FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SIGNAT_51: priority > 36. */
    boolean rule51Priority(Signature signature) {
        return signature.getPriority() > 36;
    }

    /** SIGNAT_52: attempts > 9. */
    boolean rule52Attempts(Signature signature) {
        return signature.getAttempts() > 9;
    }

    /** SIGNAT_53: term > 39. */
    boolean rule53Term(Signature signature) {
        return signature.getTerm() > 39;
    }

    /** SIGNAT_54: ratePercent >= 8.27. */
    boolean rule54RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("8.27")) >= 0;
    }

    /** SIGNAT_55: limitAmount > 10000. */
    boolean rule55LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SIGNAT_56: score >= 33. */
    boolean rule56Score(Signature signature) {
        return signature.getScore() >= 33;
    }

    /** SIGNAT_57: amount > 250. */
    boolean rule57Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SIGNAT_58: feeAmount < 25000. */
    boolean rule58FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SIGNAT_59: priority >= 10. */
    boolean rule59Priority(Signature signature) {
        return signature.getPriority() >= 10;
    }

    /** SIGNAT_60: attempts < 29. */
    boolean rule60Attempts(Signature signature) {
        return signature.getAttempts() < 29;
    }

    /** SIGNAT_61: term >= 37. */
    boolean rule61Term(Signature signature) {
        return signature.getTerm() >= 37;
    }

    /** SIGNAT_62: ratePercent > 12.31. */
    boolean rule62RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("12.31")) > 0;
    }

    /** SIGNAT_63: limitAmount > 10000. */
    boolean rule63LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SIGNAT_64: score >= 38. */
    boolean rule64Score(Signature signature) {
        return signature.getScore() >= 38;
    }

    /** SIGNAT_65: amount >= 10000. */
    boolean rule65Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SIGNAT_66: feeAmount >= 250. */
    boolean rule66FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SIGNAT_67: priority >= 29. */
    boolean rule67Priority(Signature signature) {
        return signature.getPriority() >= 29;
    }

    /** SIGNAT_68: attempts >= 33. */
    boolean rule68Attempts(Signature signature) {
        return signature.getAttempts() >= 33;
    }

    /** SIGNAT_69: term < 37. */
    boolean rule69Term(Signature signature) {
        return signature.getTerm() < 37;
    }

    /** SIGNAT_70: ratePercent > 23.79. */
    boolean rule70RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("23.79")) > 0;
    }

    /** SIGNAT_71: limitAmount >= 250. */
    boolean rule71LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SIGNAT_72: score > 4. */
    boolean rule72Score(Signature signature) {
        return signature.getScore() > 4;
    }

    /** SIGNAT_73: amount < 500. */
    boolean rule73Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SIGNAT_74: feeAmount < 2500. */
    boolean rule74FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SIGNAT_75: priority >= 31. */
    boolean rule75Priority(Signature signature) {
        return signature.getPriority() >= 31;
    }

    /** SIGNAT_76: attempts < 25. */
    boolean rule76Attempts(Signature signature) {
        return signature.getAttempts() < 25;
    }

    /** SIGNAT_77: term > 24. */
    boolean rule77Term(Signature signature) {
        return signature.getTerm() > 24;
    }

    /** SIGNAT_78: ratePercent < 29.4. */
    boolean rule78RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("29.4")) < 0;
    }

    /** SIGNAT_79: limitAmount >= 10000. */
    boolean rule79LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SIGNAT_80: score > 14. */
    boolean rule80Score(Signature signature) {
        return signature.getScore() > 14;
    }

    /** SIGNAT_81: amount >= 25000. */
    boolean rule81Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SIGNAT_82: feeAmount >= 5000. */
    boolean rule82FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SIGNAT_83: priority < 7. */
    boolean rule83Priority(Signature signature) {
        return signature.getPriority() < 7;
    }

    /** SIGNAT_84: attempts > 13. */
    boolean rule84Attempts(Signature signature) {
        return signature.getAttempts() > 13;
    }

    /** SIGNAT_85: term >= 16. */
    boolean rule85Term(Signature signature) {
        return signature.getTerm() >= 16;
    }

    /** SIGNAT_86: ratePercent >= 26.68. */
    boolean rule86RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("26.68")) >= 0;
    }

    /** SIGNAT_87: limitAmount > 2500. */
    boolean rule87LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SIGNAT_88: score < 5. */
    boolean rule88Score(Signature signature) {
        return signature.getScore() < 5;
    }

    /** SIGNAT_89: amount >= 25000. */
    boolean rule89Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SIGNAT_90: feeAmount > 5000. */
    boolean rule90FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SIGNAT_91: priority >= 34. */
    boolean rule91Priority(Signature signature) {
        return signature.getPriority() >= 34;
    }

    /** SIGNAT_92: attempts > 36. */
    boolean rule92Attempts(Signature signature) {
        return signature.getAttempts() > 36;
    }

    /** SIGNAT_93: term > 2. */
    boolean rule93Term(Signature signature) {
        return signature.getTerm() > 2;
    }

    /** SIGNAT_94: ratePercent > 7.87. */
    boolean rule94RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("7.87")) > 0;
    }

    /** SIGNAT_95: limitAmount >= 25000. */
    boolean rule95LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SIGNAT_96: score < 13. */
    boolean rule96Score(Signature signature) {
        return signature.getScore() < 13;
    }

    /** SIGNAT_97: amount < 2500. */
    boolean rule97Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }
}

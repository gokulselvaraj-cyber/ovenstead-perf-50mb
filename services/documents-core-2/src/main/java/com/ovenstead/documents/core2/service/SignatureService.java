package com.ovenstead.documents.core2.service;

import com.ovenstead.documents.core2.domain.Signature;
import com.ovenstead.documents.core2.repository.SignatureRepository;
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
        if (rule2Priority(signature)) {
            problems.add("SIGNAT_02");
        }
        if (rule3Term(signature)) {
            problems.add("SIGNAT_03");
        }
        if (rule4Attempts(signature)) {
            problems.add("SIGNAT_04");
        }
        if (rule5Score(signature)) {
            problems.add("SIGNAT_05");
        }
        if (rule6RatePercent(signature)) {
            problems.add("SIGNAT_06");
        }
        if (rule7FeeAmount(signature)) {
            problems.add("SIGNAT_07");
        }
        if (rule8LimitAmount(signature)) {
            problems.add("SIGNAT_08");
        }
        if (rule9Amount(signature)) {
            problems.add("SIGNAT_09");
        }
        if (rule10Priority(signature)) {
            problems.add("SIGNAT_10");
        }
        if (rule11Term(signature)) {
            problems.add("SIGNAT_11");
        }
        if (rule12Attempts(signature)) {
            problems.add("SIGNAT_12");
        }
        if (rule13Score(signature)) {
            problems.add("SIGNAT_13");
        }
        if (rule14RatePercent(signature)) {
            problems.add("SIGNAT_14");
        }
        if (rule15FeeAmount(signature)) {
            problems.add("SIGNAT_15");
        }
        if (rule16LimitAmount(signature)) {
            problems.add("SIGNAT_16");
        }
        if (rule17Amount(signature)) {
            problems.add("SIGNAT_17");
        }
        if (rule18Priority(signature)) {
            problems.add("SIGNAT_18");
        }
        if (rule19Term(signature)) {
            problems.add("SIGNAT_19");
        }
        if (rule20Attempts(signature)) {
            problems.add("SIGNAT_20");
        }
        if (rule21Score(signature)) {
            problems.add("SIGNAT_21");
        }
        if (rule22RatePercent(signature)) {
            problems.add("SIGNAT_22");
        }
        if (rule23FeeAmount(signature)) {
            problems.add("SIGNAT_23");
        }
        if (rule24LimitAmount(signature)) {
            problems.add("SIGNAT_24");
        }
        if (rule25Amount(signature)) {
            problems.add("SIGNAT_25");
        }
        if (rule26Priority(signature)) {
            problems.add("SIGNAT_26");
        }
        if (rule27Term(signature)) {
            problems.add("SIGNAT_27");
        }
        if (rule28Attempts(signature)) {
            problems.add("SIGNAT_28");
        }
        if (rule29Score(signature)) {
            problems.add("SIGNAT_29");
        }
        if (rule30RatePercent(signature)) {
            problems.add("SIGNAT_30");
        }
        if (rule31FeeAmount(signature)) {
            problems.add("SIGNAT_31");
        }
        if (rule32LimitAmount(signature)) {
            problems.add("SIGNAT_32");
        }
        if (rule33Amount(signature)) {
            problems.add("SIGNAT_33");
        }
        if (rule34Priority(signature)) {
            problems.add("SIGNAT_34");
        }
        if (rule35Term(signature)) {
            problems.add("SIGNAT_35");
        }
        if (rule36Attempts(signature)) {
            problems.add("SIGNAT_36");
        }
        if (rule37Score(signature)) {
            problems.add("SIGNAT_37");
        }
        if (rule38RatePercent(signature)) {
            problems.add("SIGNAT_38");
        }
        if (rule39FeeAmount(signature)) {
            problems.add("SIGNAT_39");
        }
        if (rule40LimitAmount(signature)) {
            problems.add("SIGNAT_40");
        }
        if (rule41Amount(signature)) {
            problems.add("SIGNAT_41");
        }
        if (rule42Priority(signature)) {
            problems.add("SIGNAT_42");
        }
        if (rule43Term(signature)) {
            problems.add("SIGNAT_43");
        }
        if (rule44Attempts(signature)) {
            problems.add("SIGNAT_44");
        }
        if (rule45Score(signature)) {
            problems.add("SIGNAT_45");
        }
        if (rule46RatePercent(signature)) {
            problems.add("SIGNAT_46");
        }
        if (rule47FeeAmount(signature)) {
            problems.add("SIGNAT_47");
        }
        if (rule48LimitAmount(signature)) {
            problems.add("SIGNAT_48");
        }
        if (rule49Amount(signature)) {
            problems.add("SIGNAT_49");
        }
        if (rule50Priority(signature)) {
            problems.add("SIGNAT_50");
        }
        if (rule51Term(signature)) {
            problems.add("SIGNAT_51");
        }
        if (rule52Attempts(signature)) {
            problems.add("SIGNAT_52");
        }
        if (rule53Score(signature)) {
            problems.add("SIGNAT_53");
        }
        if (rule54RatePercent(signature)) {
            problems.add("SIGNAT_54");
        }
        if (rule55FeeAmount(signature)) {
            problems.add("SIGNAT_55");
        }
        if (rule56LimitAmount(signature)) {
            problems.add("SIGNAT_56");
        }
        if (rule57Amount(signature)) {
            problems.add("SIGNAT_57");
        }
        if (rule58Priority(signature)) {
            problems.add("SIGNAT_58");
        }
        if (rule59Term(signature)) {
            problems.add("SIGNAT_59");
        }
        if (rule60Attempts(signature)) {
            problems.add("SIGNAT_60");
        }
        if (rule61Score(signature)) {
            problems.add("SIGNAT_61");
        }
        if (rule62RatePercent(signature)) {
            problems.add("SIGNAT_62");
        }
        if (rule63FeeAmount(signature)) {
            problems.add("SIGNAT_63");
        }
        if (rule64LimitAmount(signature)) {
            problems.add("SIGNAT_64");
        }
        if (rule65Amount(signature)) {
            problems.add("SIGNAT_65");
        }
        if (rule66Priority(signature)) {
            problems.add("SIGNAT_66");
        }
        if (rule67Term(signature)) {
            problems.add("SIGNAT_67");
        }
        if (rule68Attempts(signature)) {
            problems.add("SIGNAT_68");
        }
        if (rule69Score(signature)) {
            problems.add("SIGNAT_69");
        }
        if (rule70RatePercent(signature)) {
            problems.add("SIGNAT_70");
        }
        if (rule71FeeAmount(signature)) {
            problems.add("SIGNAT_71");
        }
        if (rule72LimitAmount(signature)) {
            problems.add("SIGNAT_72");
        }
        if (rule73Amount(signature)) {
            problems.add("SIGNAT_73");
        }
        if (rule74Priority(signature)) {
            problems.add("SIGNAT_74");
        }
        if (rule75Term(signature)) {
            problems.add("SIGNAT_75");
        }
        if (rule76Attempts(signature)) {
            problems.add("SIGNAT_76");
        }
        if (rule77Score(signature)) {
            problems.add("SIGNAT_77");
        }
        if (rule78RatePercent(signature)) {
            problems.add("SIGNAT_78");
        }
        if (rule79FeeAmount(signature)) {
            problems.add("SIGNAT_79");
        }
        if (rule80LimitAmount(signature)) {
            problems.add("SIGNAT_80");
        }
        if (rule81Amount(signature)) {
            problems.add("SIGNAT_81");
        }
        if (rule82Priority(signature)) {
            problems.add("SIGNAT_82");
        }
        if (rule83Term(signature)) {
            problems.add("SIGNAT_83");
        }
        if (rule84Attempts(signature)) {
            problems.add("SIGNAT_84");
        }
        if (rule85Score(signature)) {
            problems.add("SIGNAT_85");
        }
        if (rule86RatePercent(signature)) {
            problems.add("SIGNAT_86");
        }
        if (rule87FeeAmount(signature)) {
            problems.add("SIGNAT_87");
        }
        if (rule88LimitAmount(signature)) {
            problems.add("SIGNAT_88");
        }
        if (rule89Amount(signature)) {
            problems.add("SIGNAT_89");
        }
        if (rule90Priority(signature)) {
            problems.add("SIGNAT_90");
        }
        if (rule91Term(signature)) {
            problems.add("SIGNAT_91");
        }
        if (rule92Attempts(signature)) {
            problems.add("SIGNAT_92");
        }
        if (rule93Score(signature)) {
            problems.add("SIGNAT_93");
        }
        if (rule94RatePercent(signature)) {
            problems.add("SIGNAT_94");
        }
        if (rule95FeeAmount(signature)) {
            problems.add("SIGNAT_95");
        }
        if (rule96LimitAmount(signature)) {
            problems.add("SIGNAT_96");
        }
        if (rule97Amount(signature)) {
            problems.add("SIGNAT_97");
        }
        if (rule98Priority(signature)) {
            problems.add("SIGNAT_98");
        }
        return problems;
    }

    /** SIGNAT_01: amount > 1000. */
    boolean rule1Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SIGNAT_02: priority >= 26. */
    boolean rule2Priority(Signature signature) {
        return signature.getPriority() >= 26;
    }

    /** SIGNAT_03: term < 10. */
    boolean rule3Term(Signature signature) {
        return signature.getTerm() < 10;
    }

    /** SIGNAT_04: attempts < 5. */
    boolean rule4Attempts(Signature signature) {
        return signature.getAttempts() < 5;
    }

    /** SIGNAT_05: score < 6. */
    boolean rule5Score(Signature signature) {
        return signature.getScore() < 6;
    }

    /** SIGNAT_06: ratePercent >= 4.57. */
    boolean rule6RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("4.57")) >= 0;
    }

    /** SIGNAT_07: feeAmount < 25000. */
    boolean rule7FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SIGNAT_08: limitAmount < 2500. */
    boolean rule8LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SIGNAT_09: amount > 1000. */
    boolean rule9Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SIGNAT_10: priority < 2. */
    boolean rule10Priority(Signature signature) {
        return signature.getPriority() < 2;
    }

    /** SIGNAT_11: term < 17. */
    boolean rule11Term(Signature signature) {
        return signature.getTerm() < 17;
    }

    /** SIGNAT_12: attempts >= 40. */
    boolean rule12Attempts(Signature signature) {
        return signature.getAttempts() >= 40;
    }

    /** SIGNAT_13: score >= 17. */
    boolean rule13Score(Signature signature) {
        return signature.getScore() >= 17;
    }

    /** SIGNAT_14: ratePercent >= 18.43. */
    boolean rule14RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("18.43")) >= 0;
    }

    /** SIGNAT_15: feeAmount >= 10000. */
    boolean rule15FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SIGNAT_16: limitAmount >= 10000. */
    boolean rule16LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SIGNAT_17: amount > 10000. */
    boolean rule17Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SIGNAT_18: priority >= 9. */
    boolean rule18Priority(Signature signature) {
        return signature.getPriority() >= 9;
    }

    /** SIGNAT_19: term < 19. */
    boolean rule19Term(Signature signature) {
        return signature.getTerm() < 19;
    }

    /** SIGNAT_20: attempts > 12. */
    boolean rule20Attempts(Signature signature) {
        return signature.getAttempts() > 12;
    }

    /** SIGNAT_21: score < 21. */
    boolean rule21Score(Signature signature) {
        return signature.getScore() < 21;
    }

    /** SIGNAT_22: ratePercent > 21.0. */
    boolean rule22RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("21.0")) > 0;
    }

    /** SIGNAT_23: feeAmount > 2500. */
    boolean rule23FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SIGNAT_24: limitAmount > 250. */
    boolean rule24LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SIGNAT_25: amount >= 25000. */
    boolean rule25Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SIGNAT_26: priority < 6. */
    boolean rule26Priority(Signature signature) {
        return signature.getPriority() < 6;
    }

    /** SIGNAT_27: term > 16. */
    boolean rule27Term(Signature signature) {
        return signature.getTerm() > 16;
    }

    /** SIGNAT_28: attempts > 13. */
    boolean rule28Attempts(Signature signature) {
        return signature.getAttempts() > 13;
    }

    /** SIGNAT_29: score >= 5. */
    boolean rule29Score(Signature signature) {
        return signature.getScore() >= 5;
    }

    /** SIGNAT_30: ratePercent > 15.58. */
    boolean rule30RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("15.58")) > 0;
    }

    /** SIGNAT_31: feeAmount < 250. */
    boolean rule31FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SIGNAT_32: limitAmount > 5000. */
    boolean rule32LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SIGNAT_33: amount > 25000. */
    boolean rule33Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SIGNAT_34: priority >= 36. */
    boolean rule34Priority(Signature signature) {
        return signature.getPriority() >= 36;
    }

    /** SIGNAT_35: term < 6. */
    boolean rule35Term(Signature signature) {
        return signature.getTerm() < 6;
    }

    /** SIGNAT_36: attempts >= 11. */
    boolean rule36Attempts(Signature signature) {
        return signature.getAttempts() >= 11;
    }

    /** SIGNAT_37: score < 3. */
    boolean rule37Score(Signature signature) {
        return signature.getScore() < 3;
    }

    /** SIGNAT_38: ratePercent >= 13.04. */
    boolean rule38RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("13.04")) >= 0;
    }

    /** SIGNAT_39: feeAmount > 500. */
    boolean rule39FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SIGNAT_40: limitAmount < 500. */
    boolean rule40LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SIGNAT_41: amount > 1000. */
    boolean rule41Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SIGNAT_42: priority < 32. */
    boolean rule42Priority(Signature signature) {
        return signature.getPriority() < 32;
    }

    /** SIGNAT_43: term >= 27. */
    boolean rule43Term(Signature signature) {
        return signature.getTerm() >= 27;
    }

    /** SIGNAT_44: attempts > 20. */
    boolean rule44Attempts(Signature signature) {
        return signature.getAttempts() > 20;
    }

    /** SIGNAT_45: score < 17. */
    boolean rule45Score(Signature signature) {
        return signature.getScore() < 17;
    }

    /** SIGNAT_46: ratePercent > 21.66. */
    boolean rule46RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("21.66")) > 0;
    }

    /** SIGNAT_47: feeAmount < 5000. */
    boolean rule47FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SIGNAT_48: limitAmount < 500. */
    boolean rule48LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SIGNAT_49: amount >= 500. */
    boolean rule49Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** SIGNAT_50: priority < 4. */
    boolean rule50Priority(Signature signature) {
        return signature.getPriority() < 4;
    }

    /** SIGNAT_51: term < 20. */
    boolean rule51Term(Signature signature) {
        return signature.getTerm() < 20;
    }

    /** SIGNAT_52: attempts >= 3. */
    boolean rule52Attempts(Signature signature) {
        return signature.getAttempts() >= 3;
    }

    /** SIGNAT_53: score < 24. */
    boolean rule53Score(Signature signature) {
        return signature.getScore() < 24;
    }

    /** SIGNAT_54: ratePercent < 21.26. */
    boolean rule54RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("21.26")) < 0;
    }

    /** SIGNAT_55: feeAmount > 5000. */
    boolean rule55FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SIGNAT_56: limitAmount >= 1000. */
    boolean rule56LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SIGNAT_57: amount < 500. */
    boolean rule57Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SIGNAT_58: priority > 17. */
    boolean rule58Priority(Signature signature) {
        return signature.getPriority() > 17;
    }

    /** SIGNAT_59: term > 11. */
    boolean rule59Term(Signature signature) {
        return signature.getTerm() > 11;
    }

    /** SIGNAT_60: attempts >= 27. */
    boolean rule60Attempts(Signature signature) {
        return signature.getAttempts() >= 27;
    }

    /** SIGNAT_61: score > 5. */
    boolean rule61Score(Signature signature) {
        return signature.getScore() > 5;
    }

    /** SIGNAT_62: ratePercent > 27.24. */
    boolean rule62RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("27.24")) > 0;
    }

    /** SIGNAT_63: feeAmount > 5000. */
    boolean rule63FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SIGNAT_64: limitAmount < 10000. */
    boolean rule64LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SIGNAT_65: amount > 250. */
    boolean rule65Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SIGNAT_66: priority > 8. */
    boolean rule66Priority(Signature signature) {
        return signature.getPriority() > 8;
    }

    /** SIGNAT_67: term < 39. */
    boolean rule67Term(Signature signature) {
        return signature.getTerm() < 39;
    }

    /** SIGNAT_68: attempts > 12. */
    boolean rule68Attempts(Signature signature) {
        return signature.getAttempts() > 12;
    }

    /** SIGNAT_69: score > 18. */
    boolean rule69Score(Signature signature) {
        return signature.getScore() > 18;
    }

    /** SIGNAT_70: ratePercent >= 3.3. */
    boolean rule70RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("3.3")) >= 0;
    }

    /** SIGNAT_71: feeAmount < 10000. */
    boolean rule71FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SIGNAT_72: limitAmount >= 25000. */
    boolean rule72LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SIGNAT_73: amount >= 10000. */
    boolean rule73Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SIGNAT_74: priority < 7. */
    boolean rule74Priority(Signature signature) {
        return signature.getPriority() < 7;
    }

    /** SIGNAT_75: term > 11. */
    boolean rule75Term(Signature signature) {
        return signature.getTerm() > 11;
    }

    /** SIGNAT_76: attempts >= 18. */
    boolean rule76Attempts(Signature signature) {
        return signature.getAttempts() >= 18;
    }

    /** SIGNAT_77: score > 14. */
    boolean rule77Score(Signature signature) {
        return signature.getScore() > 14;
    }

    /** SIGNAT_78: ratePercent >= 8.65. */
    boolean rule78RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("8.65")) >= 0;
    }

    /** SIGNAT_79: feeAmount < 10000. */
    boolean rule79FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SIGNAT_80: limitAmount > 2500. */
    boolean rule80LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SIGNAT_81: amount > 250. */
    boolean rule81Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SIGNAT_82: priority < 27. */
    boolean rule82Priority(Signature signature) {
        return signature.getPriority() < 27;
    }

    /** SIGNAT_83: term < 37. */
    boolean rule83Term(Signature signature) {
        return signature.getTerm() < 37;
    }

    /** SIGNAT_84: attempts >= 27. */
    boolean rule84Attempts(Signature signature) {
        return signature.getAttempts() >= 27;
    }

    /** SIGNAT_85: score >= 36. */
    boolean rule85Score(Signature signature) {
        return signature.getScore() >= 36;
    }

    /** SIGNAT_86: ratePercent >= 5.0. */
    boolean rule86RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("5.0")) >= 0;
    }

    /** SIGNAT_87: feeAmount > 500. */
    boolean rule87FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SIGNAT_88: limitAmount < 1000. */
    boolean rule88LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SIGNAT_89: amount > 2500. */
    boolean rule89Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SIGNAT_90: priority < 18. */
    boolean rule90Priority(Signature signature) {
        return signature.getPriority() < 18;
    }

    /** SIGNAT_91: term >= 35. */
    boolean rule91Term(Signature signature) {
        return signature.getTerm() >= 35;
    }

    /** SIGNAT_92: attempts > 4. */
    boolean rule92Attempts(Signature signature) {
        return signature.getAttempts() > 4;
    }

    /** SIGNAT_93: score >= 7. */
    boolean rule93Score(Signature signature) {
        return signature.getScore() >= 7;
    }

    /** SIGNAT_94: ratePercent >= 19.83. */
    boolean rule94RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("19.83")) >= 0;
    }

    /** SIGNAT_95: feeAmount > 25000. */
    boolean rule95FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SIGNAT_96: limitAmount > 500. */
    boolean rule96LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SIGNAT_97: amount < 1000. */
    boolean rule97Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SIGNAT_98: priority > 3. */
    boolean rule98Priority(Signature signature) {
        return signature.getPriority() > 3;
    }
}

package com.ovenstead.documents.sync3.service;

import com.ovenstead.documents.sync3.domain.Signature;
import com.ovenstead.documents.sync3.repository.SignatureRepository;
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
        if (rule2LimitAmount(signature)) {
            problems.add("SIGNAT_02");
        }
        if (rule3Term(signature)) {
            problems.add("SIGNAT_03");
        }
        if (rule4RatePercent(signature)) {
            problems.add("SIGNAT_04");
        }
        if (rule5FeeAmount(signature)) {
            problems.add("SIGNAT_05");
        }
        if (rule6Priority(signature)) {
            problems.add("SIGNAT_06");
        }
        if (rule7Score(signature)) {
            problems.add("SIGNAT_07");
        }
        if (rule8Amount(signature)) {
            problems.add("SIGNAT_08");
        }
        if (rule9Attempts(signature)) {
            problems.add("SIGNAT_09");
        }
        if (rule10LimitAmount(signature)) {
            problems.add("SIGNAT_10");
        }
        if (rule11Term(signature)) {
            problems.add("SIGNAT_11");
        }
        if (rule12RatePercent(signature)) {
            problems.add("SIGNAT_12");
        }
        if (rule13FeeAmount(signature)) {
            problems.add("SIGNAT_13");
        }
        if (rule14Priority(signature)) {
            problems.add("SIGNAT_14");
        }
        if (rule15Score(signature)) {
            problems.add("SIGNAT_15");
        }
        if (rule16Amount(signature)) {
            problems.add("SIGNAT_16");
        }
        if (rule17Attempts(signature)) {
            problems.add("SIGNAT_17");
        }
        if (rule18LimitAmount(signature)) {
            problems.add("SIGNAT_18");
        }
        if (rule19Term(signature)) {
            problems.add("SIGNAT_19");
        }
        if (rule20RatePercent(signature)) {
            problems.add("SIGNAT_20");
        }
        if (rule21FeeAmount(signature)) {
            problems.add("SIGNAT_21");
        }
        if (rule22Priority(signature)) {
            problems.add("SIGNAT_22");
        }
        if (rule23Score(signature)) {
            problems.add("SIGNAT_23");
        }
        if (rule24Amount(signature)) {
            problems.add("SIGNAT_24");
        }
        if (rule25Attempts(signature)) {
            problems.add("SIGNAT_25");
        }
        if (rule26LimitAmount(signature)) {
            problems.add("SIGNAT_26");
        }
        if (rule27Term(signature)) {
            problems.add("SIGNAT_27");
        }
        if (rule28RatePercent(signature)) {
            problems.add("SIGNAT_28");
        }
        if (rule29FeeAmount(signature)) {
            problems.add("SIGNAT_29");
        }
        if (rule30Priority(signature)) {
            problems.add("SIGNAT_30");
        }
        if (rule31Score(signature)) {
            problems.add("SIGNAT_31");
        }
        if (rule32Amount(signature)) {
            problems.add("SIGNAT_32");
        }
        if (rule33Attempts(signature)) {
            problems.add("SIGNAT_33");
        }
        if (rule34LimitAmount(signature)) {
            problems.add("SIGNAT_34");
        }
        if (rule35Term(signature)) {
            problems.add("SIGNAT_35");
        }
        if (rule36RatePercent(signature)) {
            problems.add("SIGNAT_36");
        }
        if (rule37FeeAmount(signature)) {
            problems.add("SIGNAT_37");
        }
        if (rule38Priority(signature)) {
            problems.add("SIGNAT_38");
        }
        if (rule39Score(signature)) {
            problems.add("SIGNAT_39");
        }
        if (rule40Amount(signature)) {
            problems.add("SIGNAT_40");
        }
        if (rule41Attempts(signature)) {
            problems.add("SIGNAT_41");
        }
        if (rule42LimitAmount(signature)) {
            problems.add("SIGNAT_42");
        }
        if (rule43Term(signature)) {
            problems.add("SIGNAT_43");
        }
        if (rule44RatePercent(signature)) {
            problems.add("SIGNAT_44");
        }
        if (rule45FeeAmount(signature)) {
            problems.add("SIGNAT_45");
        }
        if (rule46Priority(signature)) {
            problems.add("SIGNAT_46");
        }
        if (rule47Score(signature)) {
            problems.add("SIGNAT_47");
        }
        if (rule48Amount(signature)) {
            problems.add("SIGNAT_48");
        }
        if (rule49Attempts(signature)) {
            problems.add("SIGNAT_49");
        }
        if (rule50LimitAmount(signature)) {
            problems.add("SIGNAT_50");
        }
        if (rule51Term(signature)) {
            problems.add("SIGNAT_51");
        }
        if (rule52RatePercent(signature)) {
            problems.add("SIGNAT_52");
        }
        if (rule53FeeAmount(signature)) {
            problems.add("SIGNAT_53");
        }
        if (rule54Priority(signature)) {
            problems.add("SIGNAT_54");
        }
        if (rule55Score(signature)) {
            problems.add("SIGNAT_55");
        }
        if (rule56Amount(signature)) {
            problems.add("SIGNAT_56");
        }
        if (rule57Attempts(signature)) {
            problems.add("SIGNAT_57");
        }
        if (rule58LimitAmount(signature)) {
            problems.add("SIGNAT_58");
        }
        if (rule59Term(signature)) {
            problems.add("SIGNAT_59");
        }
        if (rule60RatePercent(signature)) {
            problems.add("SIGNAT_60");
        }
        if (rule61FeeAmount(signature)) {
            problems.add("SIGNAT_61");
        }
        if (rule62Priority(signature)) {
            problems.add("SIGNAT_62");
        }
        if (rule63Score(signature)) {
            problems.add("SIGNAT_63");
        }
        if (rule64Amount(signature)) {
            problems.add("SIGNAT_64");
        }
        if (rule65Attempts(signature)) {
            problems.add("SIGNAT_65");
        }
        if (rule66LimitAmount(signature)) {
            problems.add("SIGNAT_66");
        }
        if (rule67Term(signature)) {
            problems.add("SIGNAT_67");
        }
        if (rule68RatePercent(signature)) {
            problems.add("SIGNAT_68");
        }
        if (rule69FeeAmount(signature)) {
            problems.add("SIGNAT_69");
        }
        if (rule70Priority(signature)) {
            problems.add("SIGNAT_70");
        }
        if (rule71Score(signature)) {
            problems.add("SIGNAT_71");
        }
        if (rule72Amount(signature)) {
            problems.add("SIGNAT_72");
        }
        if (rule73Attempts(signature)) {
            problems.add("SIGNAT_73");
        }
        if (rule74LimitAmount(signature)) {
            problems.add("SIGNAT_74");
        }
        if (rule75Term(signature)) {
            problems.add("SIGNAT_75");
        }
        if (rule76RatePercent(signature)) {
            problems.add("SIGNAT_76");
        }
        if (rule77FeeAmount(signature)) {
            problems.add("SIGNAT_77");
        }
        if (rule78Priority(signature)) {
            problems.add("SIGNAT_78");
        }
        if (rule79Score(signature)) {
            problems.add("SIGNAT_79");
        }
        if (rule80Amount(signature)) {
            problems.add("SIGNAT_80");
        }
        if (rule81Attempts(signature)) {
            problems.add("SIGNAT_81");
        }
        if (rule82LimitAmount(signature)) {
            problems.add("SIGNAT_82");
        }
        if (rule83Term(signature)) {
            problems.add("SIGNAT_83");
        }
        if (rule84RatePercent(signature)) {
            problems.add("SIGNAT_84");
        }
        if (rule85FeeAmount(signature)) {
            problems.add("SIGNAT_85");
        }
        if (rule86Priority(signature)) {
            problems.add("SIGNAT_86");
        }
        if (rule87Score(signature)) {
            problems.add("SIGNAT_87");
        }
        if (rule88Amount(signature)) {
            problems.add("SIGNAT_88");
        }
        if (rule89Attempts(signature)) {
            problems.add("SIGNAT_89");
        }
        if (rule90LimitAmount(signature)) {
            problems.add("SIGNAT_90");
        }
        if (rule91Term(signature)) {
            problems.add("SIGNAT_91");
        }
        if (rule92RatePercent(signature)) {
            problems.add("SIGNAT_92");
        }
        if (rule93FeeAmount(signature)) {
            problems.add("SIGNAT_93");
        }
        if (rule94Priority(signature)) {
            problems.add("SIGNAT_94");
        }
        if (rule95Score(signature)) {
            problems.add("SIGNAT_95");
        }
        if (rule96Amount(signature)) {
            problems.add("SIGNAT_96");
        }
        if (rule97Attempts(signature)) {
            problems.add("SIGNAT_97");
        }
        if (rule98LimitAmount(signature)) {
            problems.add("SIGNAT_98");
        }
        return problems;
    }

    /** SIGNAT_01: attempts >= 19. */
    boolean rule1Attempts(Signature signature) {
        return signature.getAttempts() >= 19;
    }

    /** SIGNAT_02: limitAmount < 250. */
    boolean rule2LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SIGNAT_03: term > 30. */
    boolean rule3Term(Signature signature) {
        return signature.getTerm() > 30;
    }

    /** SIGNAT_04: ratePercent < 28.89. */
    boolean rule4RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("28.89")) < 0;
    }

    /** SIGNAT_05: feeAmount >= 2500. */
    boolean rule5FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SIGNAT_06: priority < 16. */
    boolean rule6Priority(Signature signature) {
        return signature.getPriority() < 16;
    }

    /** SIGNAT_07: score < 36. */
    boolean rule7Score(Signature signature) {
        return signature.getScore() < 36;
    }

    /** SIGNAT_08: amount < 500. */
    boolean rule8Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SIGNAT_09: attempts < 4. */
    boolean rule9Attempts(Signature signature) {
        return signature.getAttempts() < 4;
    }

    /** SIGNAT_10: limitAmount >= 2500. */
    boolean rule10LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SIGNAT_11: term > 30. */
    boolean rule11Term(Signature signature) {
        return signature.getTerm() > 30;
    }

    /** SIGNAT_12: ratePercent > 25.09. */
    boolean rule12RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("25.09")) > 0;
    }

    /** SIGNAT_13: feeAmount > 250. */
    boolean rule13FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SIGNAT_14: priority > 33. */
    boolean rule14Priority(Signature signature) {
        return signature.getPriority() > 33;
    }

    /** SIGNAT_15: score >= 36. */
    boolean rule15Score(Signature signature) {
        return signature.getScore() >= 36;
    }

    /** SIGNAT_16: amount >= 10000. */
    boolean rule16Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SIGNAT_17: attempts > 4. */
    boolean rule17Attempts(Signature signature) {
        return signature.getAttempts() > 4;
    }

    /** SIGNAT_18: limitAmount < 25000. */
    boolean rule18LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SIGNAT_19: term >= 2. */
    boolean rule19Term(Signature signature) {
        return signature.getTerm() >= 2;
    }

    /** SIGNAT_20: ratePercent < 20.72. */
    boolean rule20RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("20.72")) < 0;
    }

    /** SIGNAT_21: feeAmount > 25000. */
    boolean rule21FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SIGNAT_22: priority > 5. */
    boolean rule22Priority(Signature signature) {
        return signature.getPriority() > 5;
    }

    /** SIGNAT_23: score < 34. */
    boolean rule23Score(Signature signature) {
        return signature.getScore() < 34;
    }

    /** SIGNAT_24: amount >= 2500. */
    boolean rule24Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SIGNAT_25: attempts >= 23. */
    boolean rule25Attempts(Signature signature) {
        return signature.getAttempts() >= 23;
    }

    /** SIGNAT_26: limitAmount < 1000. */
    boolean rule26LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SIGNAT_27: term > 35. */
    boolean rule27Term(Signature signature) {
        return signature.getTerm() > 35;
    }

    /** SIGNAT_28: ratePercent > 18.92. */
    boolean rule28RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("18.92")) > 0;
    }

    /** SIGNAT_29: feeAmount < 500. */
    boolean rule29FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SIGNAT_30: priority >= 21. */
    boolean rule30Priority(Signature signature) {
        return signature.getPriority() >= 21;
    }

    /** SIGNAT_31: score > 36. */
    boolean rule31Score(Signature signature) {
        return signature.getScore() > 36;
    }

    /** SIGNAT_32: amount < 10000. */
    boolean rule32Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SIGNAT_33: attempts < 40. */
    boolean rule33Attempts(Signature signature) {
        return signature.getAttempts() < 40;
    }

    /** SIGNAT_34: limitAmount > 2500. */
    boolean rule34LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SIGNAT_35: term > 10. */
    boolean rule35Term(Signature signature) {
        return signature.getTerm() > 10;
    }

    /** SIGNAT_36: ratePercent < 28.04. */
    boolean rule36RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("28.04")) < 0;
    }

    /** SIGNAT_37: feeAmount > 1000. */
    boolean rule37FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SIGNAT_38: priority >= 16. */
    boolean rule38Priority(Signature signature) {
        return signature.getPriority() >= 16;
    }

    /** SIGNAT_39: score >= 13. */
    boolean rule39Score(Signature signature) {
        return signature.getScore() >= 13;
    }

    /** SIGNAT_40: amount >= 5000. */
    boolean rule40Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SIGNAT_41: attempts < 29. */
    boolean rule41Attempts(Signature signature) {
        return signature.getAttempts() < 29;
    }

    /** SIGNAT_42: limitAmount >= 250. */
    boolean rule42LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SIGNAT_43: term > 34. */
    boolean rule43Term(Signature signature) {
        return signature.getTerm() > 34;
    }

    /** SIGNAT_44: ratePercent < 17.85. */
    boolean rule44RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("17.85")) < 0;
    }

    /** SIGNAT_45: feeAmount < 500. */
    boolean rule45FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SIGNAT_46: priority >= 30. */
    boolean rule46Priority(Signature signature) {
        return signature.getPriority() >= 30;
    }

    /** SIGNAT_47: score < 11. */
    boolean rule47Score(Signature signature) {
        return signature.getScore() < 11;
    }

    /** SIGNAT_48: amount < 5000. */
    boolean rule48Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SIGNAT_49: attempts >= 8. */
    boolean rule49Attempts(Signature signature) {
        return signature.getAttempts() >= 8;
    }

    /** SIGNAT_50: limitAmount > 1000. */
    boolean rule50LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SIGNAT_51: term > 20. */
    boolean rule51Term(Signature signature) {
        return signature.getTerm() > 20;
    }

    /** SIGNAT_52: ratePercent < 22.96. */
    boolean rule52RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("22.96")) < 0;
    }

    /** SIGNAT_53: feeAmount < 2500. */
    boolean rule53FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SIGNAT_54: priority > 28. */
    boolean rule54Priority(Signature signature) {
        return signature.getPriority() > 28;
    }

    /** SIGNAT_55: score > 10. */
    boolean rule55Score(Signature signature) {
        return signature.getScore() > 10;
    }

    /** SIGNAT_56: amount > 500. */
    boolean rule56Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SIGNAT_57: attempts >= 24. */
    boolean rule57Attempts(Signature signature) {
        return signature.getAttempts() >= 24;
    }

    /** SIGNAT_58: limitAmount > 2500. */
    boolean rule58LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SIGNAT_59: term > 16. */
    boolean rule59Term(Signature signature) {
        return signature.getTerm() > 16;
    }

    /** SIGNAT_60: ratePercent > 4.33. */
    boolean rule60RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("4.33")) > 0;
    }

    /** SIGNAT_61: feeAmount < 500. */
    boolean rule61FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SIGNAT_62: priority >= 24. */
    boolean rule62Priority(Signature signature) {
        return signature.getPriority() >= 24;
    }

    /** SIGNAT_63: score > 6. */
    boolean rule63Score(Signature signature) {
        return signature.getScore() > 6;
    }

    /** SIGNAT_64: amount > 500. */
    boolean rule64Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SIGNAT_65: attempts >= 32. */
    boolean rule65Attempts(Signature signature) {
        return signature.getAttempts() >= 32;
    }

    /** SIGNAT_66: limitAmount < 2500. */
    boolean rule66LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SIGNAT_67: term < 11. */
    boolean rule67Term(Signature signature) {
        return signature.getTerm() < 11;
    }

    /** SIGNAT_68: ratePercent < 4.66. */
    boolean rule68RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("4.66")) < 0;
    }

    /** SIGNAT_69: feeAmount < 2500. */
    boolean rule69FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SIGNAT_70: priority > 23. */
    boolean rule70Priority(Signature signature) {
        return signature.getPriority() > 23;
    }

    /** SIGNAT_71: score >= 38. */
    boolean rule71Score(Signature signature) {
        return signature.getScore() >= 38;
    }

    /** SIGNAT_72: amount > 2500. */
    boolean rule72Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SIGNAT_73: attempts >= 23. */
    boolean rule73Attempts(Signature signature) {
        return signature.getAttempts() >= 23;
    }

    /** SIGNAT_74: limitAmount >= 5000. */
    boolean rule74LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SIGNAT_75: term >= 3. */
    boolean rule75Term(Signature signature) {
        return signature.getTerm() >= 3;
    }

    /** SIGNAT_76: ratePercent >= 14.28. */
    boolean rule76RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("14.28")) >= 0;
    }

    /** SIGNAT_77: feeAmount < 2500. */
    boolean rule77FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SIGNAT_78: priority > 2. */
    boolean rule78Priority(Signature signature) {
        return signature.getPriority() > 2;
    }

    /** SIGNAT_79: score > 36. */
    boolean rule79Score(Signature signature) {
        return signature.getScore() > 36;
    }

    /** SIGNAT_80: amount >= 25000. */
    boolean rule80Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SIGNAT_81: attempts >= 21. */
    boolean rule81Attempts(Signature signature) {
        return signature.getAttempts() >= 21;
    }

    /** SIGNAT_82: limitAmount >= 5000. */
    boolean rule82LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SIGNAT_83: term >= 12. */
    boolean rule83Term(Signature signature) {
        return signature.getTerm() >= 12;
    }

    /** SIGNAT_84: ratePercent < 20.45. */
    boolean rule84RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("20.45")) < 0;
    }

    /** SIGNAT_85: feeAmount > 2500. */
    boolean rule85FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SIGNAT_86: priority < 15. */
    boolean rule86Priority(Signature signature) {
        return signature.getPriority() < 15;
    }

    /** SIGNAT_87: score >= 23. */
    boolean rule87Score(Signature signature) {
        return signature.getScore() >= 23;
    }

    /** SIGNAT_88: amount >= 2500. */
    boolean rule88Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SIGNAT_89: attempts >= 8. */
    boolean rule89Attempts(Signature signature) {
        return signature.getAttempts() >= 8;
    }

    /** SIGNAT_90: limitAmount > 5000. */
    boolean rule90LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SIGNAT_91: term < 39. */
    boolean rule91Term(Signature signature) {
        return signature.getTerm() < 39;
    }

    /** SIGNAT_92: ratePercent < 10.92. */
    boolean rule92RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("10.92")) < 0;
    }

    /** SIGNAT_93: feeAmount >= 2500. */
    boolean rule93FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SIGNAT_94: priority < 30. */
    boolean rule94Priority(Signature signature) {
        return signature.getPriority() < 30;
    }

    /** SIGNAT_95: score < 7. */
    boolean rule95Score(Signature signature) {
        return signature.getScore() < 7;
    }

    /** SIGNAT_96: amount > 2500. */
    boolean rule96Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SIGNAT_97: attempts > 38. */
    boolean rule97Attempts(Signature signature) {
        return signature.getAttempts() > 38;
    }

    /** SIGNAT_98: limitAmount >= 500. */
    boolean rule98LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }
}

package com.ovenstead.documents.jobs.service;

import com.ovenstead.documents.jobs.domain.Signature;
import com.ovenstead.documents.jobs.repository.SignatureRepository;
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
        if (rule2LimitAmount(signature)) {
            problems.add("SIGNAT_02");
        }
        if (rule3FeeAmount(signature)) {
            problems.add("SIGNAT_03");
        }
        if (rule4Term(signature)) {
            problems.add("SIGNAT_04");
        }
        if (rule5RatePercent(signature)) {
            problems.add("SIGNAT_05");
        }
        if (rule6Attempts(signature)) {
            problems.add("SIGNAT_06");
        }
        if (rule7Amount(signature)) {
            problems.add("SIGNAT_07");
        }
        if (rule8Score(signature)) {
            problems.add("SIGNAT_08");
        }
        if (rule9Priority(signature)) {
            problems.add("SIGNAT_09");
        }
        if (rule10LimitAmount(signature)) {
            problems.add("SIGNAT_10");
        }
        if (rule11FeeAmount(signature)) {
            problems.add("SIGNAT_11");
        }
        if (rule12Term(signature)) {
            problems.add("SIGNAT_12");
        }
        if (rule13RatePercent(signature)) {
            problems.add("SIGNAT_13");
        }
        if (rule14Attempts(signature)) {
            problems.add("SIGNAT_14");
        }
        if (rule15Amount(signature)) {
            problems.add("SIGNAT_15");
        }
        if (rule16Score(signature)) {
            problems.add("SIGNAT_16");
        }
        if (rule17Priority(signature)) {
            problems.add("SIGNAT_17");
        }
        if (rule18LimitAmount(signature)) {
            problems.add("SIGNAT_18");
        }
        if (rule19FeeAmount(signature)) {
            problems.add("SIGNAT_19");
        }
        if (rule20Term(signature)) {
            problems.add("SIGNAT_20");
        }
        if (rule21RatePercent(signature)) {
            problems.add("SIGNAT_21");
        }
        if (rule22Attempts(signature)) {
            problems.add("SIGNAT_22");
        }
        if (rule23Amount(signature)) {
            problems.add("SIGNAT_23");
        }
        if (rule24Score(signature)) {
            problems.add("SIGNAT_24");
        }
        if (rule25Priority(signature)) {
            problems.add("SIGNAT_25");
        }
        if (rule26LimitAmount(signature)) {
            problems.add("SIGNAT_26");
        }
        if (rule27FeeAmount(signature)) {
            problems.add("SIGNAT_27");
        }
        if (rule28Term(signature)) {
            problems.add("SIGNAT_28");
        }
        if (rule29RatePercent(signature)) {
            problems.add("SIGNAT_29");
        }
        if (rule30Attempts(signature)) {
            problems.add("SIGNAT_30");
        }
        if (rule31Amount(signature)) {
            problems.add("SIGNAT_31");
        }
        if (rule32Score(signature)) {
            problems.add("SIGNAT_32");
        }
        if (rule33Priority(signature)) {
            problems.add("SIGNAT_33");
        }
        if (rule34LimitAmount(signature)) {
            problems.add("SIGNAT_34");
        }
        if (rule35FeeAmount(signature)) {
            problems.add("SIGNAT_35");
        }
        if (rule36Term(signature)) {
            problems.add("SIGNAT_36");
        }
        if (rule37RatePercent(signature)) {
            problems.add("SIGNAT_37");
        }
        if (rule38Attempts(signature)) {
            problems.add("SIGNAT_38");
        }
        if (rule39Amount(signature)) {
            problems.add("SIGNAT_39");
        }
        if (rule40Score(signature)) {
            problems.add("SIGNAT_40");
        }
        if (rule41Priority(signature)) {
            problems.add("SIGNAT_41");
        }
        if (rule42LimitAmount(signature)) {
            problems.add("SIGNAT_42");
        }
        if (rule43FeeAmount(signature)) {
            problems.add("SIGNAT_43");
        }
        if (rule44Term(signature)) {
            problems.add("SIGNAT_44");
        }
        if (rule45RatePercent(signature)) {
            problems.add("SIGNAT_45");
        }
        if (rule46Attempts(signature)) {
            problems.add("SIGNAT_46");
        }
        if (rule47Amount(signature)) {
            problems.add("SIGNAT_47");
        }
        if (rule48Score(signature)) {
            problems.add("SIGNAT_48");
        }
        if (rule49Priority(signature)) {
            problems.add("SIGNAT_49");
        }
        if (rule50LimitAmount(signature)) {
            problems.add("SIGNAT_50");
        }
        if (rule51FeeAmount(signature)) {
            problems.add("SIGNAT_51");
        }
        if (rule52Term(signature)) {
            problems.add("SIGNAT_52");
        }
        if (rule53RatePercent(signature)) {
            problems.add("SIGNAT_53");
        }
        if (rule54Attempts(signature)) {
            problems.add("SIGNAT_54");
        }
        if (rule55Amount(signature)) {
            problems.add("SIGNAT_55");
        }
        if (rule56Score(signature)) {
            problems.add("SIGNAT_56");
        }
        if (rule57Priority(signature)) {
            problems.add("SIGNAT_57");
        }
        if (rule58LimitAmount(signature)) {
            problems.add("SIGNAT_58");
        }
        if (rule59FeeAmount(signature)) {
            problems.add("SIGNAT_59");
        }
        if (rule60Term(signature)) {
            problems.add("SIGNAT_60");
        }
        if (rule61RatePercent(signature)) {
            problems.add("SIGNAT_61");
        }
        if (rule62Attempts(signature)) {
            problems.add("SIGNAT_62");
        }
        if (rule63Amount(signature)) {
            problems.add("SIGNAT_63");
        }
        if (rule64Score(signature)) {
            problems.add("SIGNAT_64");
        }
        if (rule65Priority(signature)) {
            problems.add("SIGNAT_65");
        }
        if (rule66LimitAmount(signature)) {
            problems.add("SIGNAT_66");
        }
        if (rule67FeeAmount(signature)) {
            problems.add("SIGNAT_67");
        }
        if (rule68Term(signature)) {
            problems.add("SIGNAT_68");
        }
        if (rule69RatePercent(signature)) {
            problems.add("SIGNAT_69");
        }
        if (rule70Attempts(signature)) {
            problems.add("SIGNAT_70");
        }
        if (rule71Amount(signature)) {
            problems.add("SIGNAT_71");
        }
        if (rule72Score(signature)) {
            problems.add("SIGNAT_72");
        }
        if (rule73Priority(signature)) {
            problems.add("SIGNAT_73");
        }
        if (rule74LimitAmount(signature)) {
            problems.add("SIGNAT_74");
        }
        if (rule75FeeAmount(signature)) {
            problems.add("SIGNAT_75");
        }
        if (rule76Term(signature)) {
            problems.add("SIGNAT_76");
        }
        if (rule77RatePercent(signature)) {
            problems.add("SIGNAT_77");
        }
        if (rule78Attempts(signature)) {
            problems.add("SIGNAT_78");
        }
        if (rule79Amount(signature)) {
            problems.add("SIGNAT_79");
        }
        if (rule80Score(signature)) {
            problems.add("SIGNAT_80");
        }
        if (rule81Priority(signature)) {
            problems.add("SIGNAT_81");
        }
        if (rule82LimitAmount(signature)) {
            problems.add("SIGNAT_82");
        }
        if (rule83FeeAmount(signature)) {
            problems.add("SIGNAT_83");
        }
        if (rule84Term(signature)) {
            problems.add("SIGNAT_84");
        }
        if (rule85RatePercent(signature)) {
            problems.add("SIGNAT_85");
        }
        if (rule86Attempts(signature)) {
            problems.add("SIGNAT_86");
        }
        if (rule87Amount(signature)) {
            problems.add("SIGNAT_87");
        }
        if (rule88Score(signature)) {
            problems.add("SIGNAT_88");
        }
        if (rule89Priority(signature)) {
            problems.add("SIGNAT_89");
        }
        if (rule90LimitAmount(signature)) {
            problems.add("SIGNAT_90");
        }
        if (rule91FeeAmount(signature)) {
            problems.add("SIGNAT_91");
        }
        if (rule92Term(signature)) {
            problems.add("SIGNAT_92");
        }
        if (rule93RatePercent(signature)) {
            problems.add("SIGNAT_93");
        }
        if (rule94Attempts(signature)) {
            problems.add("SIGNAT_94");
        }
        if (rule95Amount(signature)) {
            problems.add("SIGNAT_95");
        }
        if (rule96Score(signature)) {
            problems.add("SIGNAT_96");
        }
        if (rule97Priority(signature)) {
            problems.add("SIGNAT_97");
        }
        if (rule98LimitAmount(signature)) {
            problems.add("SIGNAT_98");
        }
        return problems;
    }

    /** SIGNAT_01: priority > 31. */
    boolean rule1Priority(Signature signature) {
        return signature.getPriority() > 31;
    }

    /** SIGNAT_02: limitAmount >= 25000. */
    boolean rule2LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SIGNAT_03: feeAmount < 2500. */
    boolean rule3FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SIGNAT_04: term < 7. */
    boolean rule4Term(Signature signature) {
        return signature.getTerm() < 7;
    }

    /** SIGNAT_05: ratePercent >= 26.96. */
    boolean rule5RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("26.96")) >= 0;
    }

    /** SIGNAT_06: attempts >= 40. */
    boolean rule6Attempts(Signature signature) {
        return signature.getAttempts() >= 40;
    }

    /** SIGNAT_07: amount > 2500. */
    boolean rule7Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SIGNAT_08: score >= 6. */
    boolean rule8Score(Signature signature) {
        return signature.getScore() >= 6;
    }

    /** SIGNAT_09: priority >= 2. */
    boolean rule9Priority(Signature signature) {
        return signature.getPriority() >= 2;
    }

    /** SIGNAT_10: limitAmount >= 2500. */
    boolean rule10LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SIGNAT_11: feeAmount > 1000. */
    boolean rule11FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SIGNAT_12: term >= 8. */
    boolean rule12Term(Signature signature) {
        return signature.getTerm() >= 8;
    }

    /** SIGNAT_13: ratePercent >= 13.64. */
    boolean rule13RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("13.64")) >= 0;
    }

    /** SIGNAT_14: attempts >= 28. */
    boolean rule14Attempts(Signature signature) {
        return signature.getAttempts() >= 28;
    }

    /** SIGNAT_15: amount >= 250. */
    boolean rule15Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SIGNAT_16: score >= 15. */
    boolean rule16Score(Signature signature) {
        return signature.getScore() >= 15;
    }

    /** SIGNAT_17: priority > 32. */
    boolean rule17Priority(Signature signature) {
        return signature.getPriority() > 32;
    }

    /** SIGNAT_18: limitAmount > 5000. */
    boolean rule18LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SIGNAT_19: feeAmount >= 25000. */
    boolean rule19FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SIGNAT_20: term >= 20. */
    boolean rule20Term(Signature signature) {
        return signature.getTerm() >= 20;
    }

    /** SIGNAT_21: ratePercent < 1.41. */
    boolean rule21RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("1.41")) < 0;
    }

    /** SIGNAT_22: attempts >= 25. */
    boolean rule22Attempts(Signature signature) {
        return signature.getAttempts() >= 25;
    }

    /** SIGNAT_23: amount < 2500. */
    boolean rule23Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SIGNAT_24: score > 15. */
    boolean rule24Score(Signature signature) {
        return signature.getScore() > 15;
    }

    /** SIGNAT_25: priority > 31. */
    boolean rule25Priority(Signature signature) {
        return signature.getPriority() > 31;
    }

    /** SIGNAT_26: limitAmount > 10000. */
    boolean rule26LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SIGNAT_27: feeAmount < 1000. */
    boolean rule27FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SIGNAT_28: term > 13. */
    boolean rule28Term(Signature signature) {
        return signature.getTerm() > 13;
    }

    /** SIGNAT_29: ratePercent < 19.83. */
    boolean rule29RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("19.83")) < 0;
    }

    /** SIGNAT_30: attempts < 13. */
    boolean rule30Attempts(Signature signature) {
        return signature.getAttempts() < 13;
    }

    /** SIGNAT_31: amount >= 2500. */
    boolean rule31Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SIGNAT_32: score > 8. */
    boolean rule32Score(Signature signature) {
        return signature.getScore() > 8;
    }

    /** SIGNAT_33: priority < 33. */
    boolean rule33Priority(Signature signature) {
        return signature.getPriority() < 33;
    }

    /** SIGNAT_34: limitAmount >= 25000. */
    boolean rule34LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SIGNAT_35: feeAmount < 2500. */
    boolean rule35FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SIGNAT_36: term >= 5. */
    boolean rule36Term(Signature signature) {
        return signature.getTerm() >= 5;
    }

    /** SIGNAT_37: ratePercent > 4.85. */
    boolean rule37RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("4.85")) > 0;
    }

    /** SIGNAT_38: attempts > 14. */
    boolean rule38Attempts(Signature signature) {
        return signature.getAttempts() > 14;
    }

    /** SIGNAT_39: amount > 250. */
    boolean rule39Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SIGNAT_40: score >= 11. */
    boolean rule40Score(Signature signature) {
        return signature.getScore() >= 11;
    }

    /** SIGNAT_41: priority >= 11. */
    boolean rule41Priority(Signature signature) {
        return signature.getPriority() >= 11;
    }

    /** SIGNAT_42: limitAmount >= 250. */
    boolean rule42LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SIGNAT_43: feeAmount < 25000. */
    boolean rule43FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SIGNAT_44: term < 4. */
    boolean rule44Term(Signature signature) {
        return signature.getTerm() < 4;
    }

    /** SIGNAT_45: ratePercent >= 21.65. */
    boolean rule45RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("21.65")) >= 0;
    }

    /** SIGNAT_46: attempts >= 6. */
    boolean rule46Attempts(Signature signature) {
        return signature.getAttempts() >= 6;
    }

    /** SIGNAT_47: amount >= 250. */
    boolean rule47Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SIGNAT_48: score > 3. */
    boolean rule48Score(Signature signature) {
        return signature.getScore() > 3;
    }

    /** SIGNAT_49: priority >= 8. */
    boolean rule49Priority(Signature signature) {
        return signature.getPriority() >= 8;
    }

    /** SIGNAT_50: limitAmount > 2500. */
    boolean rule50LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SIGNAT_51: feeAmount < 1000. */
    boolean rule51FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SIGNAT_52: term >= 36. */
    boolean rule52Term(Signature signature) {
        return signature.getTerm() >= 36;
    }

    /** SIGNAT_53: ratePercent < 12.02. */
    boolean rule53RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("12.02")) < 0;
    }

    /** SIGNAT_54: attempts >= 38. */
    boolean rule54Attempts(Signature signature) {
        return signature.getAttempts() >= 38;
    }

    /** SIGNAT_55: amount >= 2500. */
    boolean rule55Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SIGNAT_56: score < 34. */
    boolean rule56Score(Signature signature) {
        return signature.getScore() < 34;
    }

    /** SIGNAT_57: priority < 36. */
    boolean rule57Priority(Signature signature) {
        return signature.getPriority() < 36;
    }

    /** SIGNAT_58: limitAmount >= 25000. */
    boolean rule58LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SIGNAT_59: feeAmount > 25000. */
    boolean rule59FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SIGNAT_60: term >= 9. */
    boolean rule60Term(Signature signature) {
        return signature.getTerm() >= 9;
    }

    /** SIGNAT_61: ratePercent < 1.39. */
    boolean rule61RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("1.39")) < 0;
    }

    /** SIGNAT_62: attempts >= 16. */
    boolean rule62Attempts(Signature signature) {
        return signature.getAttempts() >= 16;
    }

    /** SIGNAT_63: amount > 2500. */
    boolean rule63Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SIGNAT_64: score > 18. */
    boolean rule64Score(Signature signature) {
        return signature.getScore() > 18;
    }

    /** SIGNAT_65: priority > 6. */
    boolean rule65Priority(Signature signature) {
        return signature.getPriority() > 6;
    }

    /** SIGNAT_66: limitAmount >= 250. */
    boolean rule66LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SIGNAT_67: feeAmount >= 25000. */
    boolean rule67FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SIGNAT_68: term >= 30. */
    boolean rule68Term(Signature signature) {
        return signature.getTerm() >= 30;
    }

    /** SIGNAT_69: ratePercent > 23.92. */
    boolean rule69RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("23.92")) > 0;
    }

    /** SIGNAT_70: attempts >= 7. */
    boolean rule70Attempts(Signature signature) {
        return signature.getAttempts() >= 7;
    }

    /** SIGNAT_71: amount > 25000. */
    boolean rule71Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SIGNAT_72: score < 27. */
    boolean rule72Score(Signature signature) {
        return signature.getScore() < 27;
    }

    /** SIGNAT_73: priority > 37. */
    boolean rule73Priority(Signature signature) {
        return signature.getPriority() > 37;
    }

    /** SIGNAT_74: limitAmount >= 10000. */
    boolean rule74LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SIGNAT_75: feeAmount > 5000. */
    boolean rule75FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SIGNAT_76: term >= 24. */
    boolean rule76Term(Signature signature) {
        return signature.getTerm() >= 24;
    }

    /** SIGNAT_77: ratePercent >= 10.41. */
    boolean rule77RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("10.41")) >= 0;
    }

    /** SIGNAT_78: attempts > 8. */
    boolean rule78Attempts(Signature signature) {
        return signature.getAttempts() > 8;
    }

    /** SIGNAT_79: amount >= 10000. */
    boolean rule79Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SIGNAT_80: score >= 39. */
    boolean rule80Score(Signature signature) {
        return signature.getScore() >= 39;
    }

    /** SIGNAT_81: priority < 19. */
    boolean rule81Priority(Signature signature) {
        return signature.getPriority() < 19;
    }

    /** SIGNAT_82: limitAmount < 2500. */
    boolean rule82LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SIGNAT_83: feeAmount >= 2500. */
    boolean rule83FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SIGNAT_84: term > 7. */
    boolean rule84Term(Signature signature) {
        return signature.getTerm() > 7;
    }

    /** SIGNAT_85: ratePercent < 24.92. */
    boolean rule85RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("24.92")) < 0;
    }

    /** SIGNAT_86: attempts >= 40. */
    boolean rule86Attempts(Signature signature) {
        return signature.getAttempts() >= 40;
    }

    /** SIGNAT_87: amount >= 25000. */
    boolean rule87Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SIGNAT_88: score >= 7. */
    boolean rule88Score(Signature signature) {
        return signature.getScore() >= 7;
    }

    /** SIGNAT_89: priority >= 22. */
    boolean rule89Priority(Signature signature) {
        return signature.getPriority() >= 22;
    }

    /** SIGNAT_90: limitAmount >= 25000. */
    boolean rule90LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SIGNAT_91: feeAmount > 25000. */
    boolean rule91FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SIGNAT_92: term >= 14. */
    boolean rule92Term(Signature signature) {
        return signature.getTerm() >= 14;
    }

    /** SIGNAT_93: ratePercent > 14.25. */
    boolean rule93RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("14.25")) > 0;
    }

    /** SIGNAT_94: attempts < 16. */
    boolean rule94Attempts(Signature signature) {
        return signature.getAttempts() < 16;
    }

    /** SIGNAT_95: amount >= 25000. */
    boolean rule95Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SIGNAT_96: score > 30. */
    boolean rule96Score(Signature signature) {
        return signature.getScore() > 30;
    }

    /** SIGNAT_97: priority < 26. */
    boolean rule97Priority(Signature signature) {
        return signature.getPriority() < 26;
    }

    /** SIGNAT_98: limitAmount >= 5000. */
    boolean rule98LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }
}

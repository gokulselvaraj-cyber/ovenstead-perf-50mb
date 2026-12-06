package com.ovenstead.documents.worker2.service;

import com.ovenstead.documents.worker2.domain.Signature;
import com.ovenstead.documents.worker2.repository.SignatureRepository;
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
        if (rule1Term(signature)) {
            problems.add("SIGNAT_01");
        }
        if (rule2FeeAmount(signature)) {
            problems.add("SIGNAT_02");
        }
        if (rule3Score(signature)) {
            problems.add("SIGNAT_03");
        }
        if (rule4LimitAmount(signature)) {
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
        if (rule8Priority(signature)) {
            problems.add("SIGNAT_08");
        }
        if (rule9Term(signature)) {
            problems.add("SIGNAT_09");
        }
        if (rule10FeeAmount(signature)) {
            problems.add("SIGNAT_10");
        }
        if (rule11Score(signature)) {
            problems.add("SIGNAT_11");
        }
        if (rule12LimitAmount(signature)) {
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
        if (rule16Priority(signature)) {
            problems.add("SIGNAT_16");
        }
        if (rule17Term(signature)) {
            problems.add("SIGNAT_17");
        }
        if (rule18FeeAmount(signature)) {
            problems.add("SIGNAT_18");
        }
        if (rule19Score(signature)) {
            problems.add("SIGNAT_19");
        }
        if (rule20LimitAmount(signature)) {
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
        if (rule24Priority(signature)) {
            problems.add("SIGNAT_24");
        }
        if (rule25Term(signature)) {
            problems.add("SIGNAT_25");
        }
        if (rule26FeeAmount(signature)) {
            problems.add("SIGNAT_26");
        }
        if (rule27Score(signature)) {
            problems.add("SIGNAT_27");
        }
        if (rule28LimitAmount(signature)) {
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
        if (rule32Priority(signature)) {
            problems.add("SIGNAT_32");
        }
        if (rule33Term(signature)) {
            problems.add("SIGNAT_33");
        }
        if (rule34FeeAmount(signature)) {
            problems.add("SIGNAT_34");
        }
        if (rule35Score(signature)) {
            problems.add("SIGNAT_35");
        }
        if (rule36LimitAmount(signature)) {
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
        if (rule40Priority(signature)) {
            problems.add("SIGNAT_40");
        }
        if (rule41Term(signature)) {
            problems.add("SIGNAT_41");
        }
        if (rule42FeeAmount(signature)) {
            problems.add("SIGNAT_42");
        }
        if (rule43Score(signature)) {
            problems.add("SIGNAT_43");
        }
        if (rule44LimitAmount(signature)) {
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
        if (rule48Priority(signature)) {
            problems.add("SIGNAT_48");
        }
        if (rule49Term(signature)) {
            problems.add("SIGNAT_49");
        }
        if (rule50FeeAmount(signature)) {
            problems.add("SIGNAT_50");
        }
        if (rule51Score(signature)) {
            problems.add("SIGNAT_51");
        }
        if (rule52LimitAmount(signature)) {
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
        if (rule56Priority(signature)) {
            problems.add("SIGNAT_56");
        }
        if (rule57Term(signature)) {
            problems.add("SIGNAT_57");
        }
        if (rule58FeeAmount(signature)) {
            problems.add("SIGNAT_58");
        }
        if (rule59Score(signature)) {
            problems.add("SIGNAT_59");
        }
        if (rule60LimitAmount(signature)) {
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
        if (rule64Priority(signature)) {
            problems.add("SIGNAT_64");
        }
        if (rule65Term(signature)) {
            problems.add("SIGNAT_65");
        }
        if (rule66FeeAmount(signature)) {
            problems.add("SIGNAT_66");
        }
        if (rule67Score(signature)) {
            problems.add("SIGNAT_67");
        }
        if (rule68LimitAmount(signature)) {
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
        if (rule72Priority(signature)) {
            problems.add("SIGNAT_72");
        }
        if (rule73Term(signature)) {
            problems.add("SIGNAT_73");
        }
        if (rule74FeeAmount(signature)) {
            problems.add("SIGNAT_74");
        }
        if (rule75Score(signature)) {
            problems.add("SIGNAT_75");
        }
        if (rule76LimitAmount(signature)) {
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
        if (rule80Priority(signature)) {
            problems.add("SIGNAT_80");
        }
        if (rule81Term(signature)) {
            problems.add("SIGNAT_81");
        }
        if (rule82FeeAmount(signature)) {
            problems.add("SIGNAT_82");
        }
        if (rule83Score(signature)) {
            problems.add("SIGNAT_83");
        }
        if (rule84LimitAmount(signature)) {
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
        if (rule88Priority(signature)) {
            problems.add("SIGNAT_88");
        }
        if (rule89Term(signature)) {
            problems.add("SIGNAT_89");
        }
        if (rule90FeeAmount(signature)) {
            problems.add("SIGNAT_90");
        }
        if (rule91Score(signature)) {
            problems.add("SIGNAT_91");
        }
        if (rule92LimitAmount(signature)) {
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
        if (rule96Priority(signature)) {
            problems.add("SIGNAT_96");
        }
        if (rule97Term(signature)) {
            problems.add("SIGNAT_97");
        }
        return problems;
    }

    /** SIGNAT_01: term < 3. */
    boolean rule1Term(Signature signature) {
        return signature.getTerm() < 3;
    }

    /** SIGNAT_02: feeAmount >= 5000. */
    boolean rule2FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SIGNAT_03: score >= 25. */
    boolean rule3Score(Signature signature) {
        return signature.getScore() >= 25;
    }

    /** SIGNAT_04: limitAmount >= 5000. */
    boolean rule4LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SIGNAT_05: ratePercent > 8.32. */
    boolean rule5RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("8.32")) > 0;
    }

    /** SIGNAT_06: attempts > 38. */
    boolean rule6Attempts(Signature signature) {
        return signature.getAttempts() > 38;
    }

    /** SIGNAT_07: amount < 10000. */
    boolean rule7Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SIGNAT_08: priority >= 23. */
    boolean rule8Priority(Signature signature) {
        return signature.getPriority() >= 23;
    }

    /** SIGNAT_09: term < 3. */
    boolean rule9Term(Signature signature) {
        return signature.getTerm() < 3;
    }

    /** SIGNAT_10: feeAmount >= 1000. */
    boolean rule10FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SIGNAT_11: score >= 31. */
    boolean rule11Score(Signature signature) {
        return signature.getScore() >= 31;
    }

    /** SIGNAT_12: limitAmount >= 1000. */
    boolean rule12LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** SIGNAT_13: ratePercent >= 21.57. */
    boolean rule13RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("21.57")) >= 0;
    }

    /** SIGNAT_14: attempts >= 9. */
    boolean rule14Attempts(Signature signature) {
        return signature.getAttempts() >= 9;
    }

    /** SIGNAT_15: amount < 25000. */
    boolean rule15Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SIGNAT_16: priority > 8. */
    boolean rule16Priority(Signature signature) {
        return signature.getPriority() > 8;
    }

    /** SIGNAT_17: term > 39. */
    boolean rule17Term(Signature signature) {
        return signature.getTerm() > 39;
    }

    /** SIGNAT_18: feeAmount < 5000. */
    boolean rule18FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SIGNAT_19: score < 13. */
    boolean rule19Score(Signature signature) {
        return signature.getScore() < 13;
    }

    /** SIGNAT_20: limitAmount >= 250. */
    boolean rule20LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SIGNAT_21: ratePercent < 27.52. */
    boolean rule21RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("27.52")) < 0;
    }

    /** SIGNAT_22: attempts < 24. */
    boolean rule22Attempts(Signature signature) {
        return signature.getAttempts() < 24;
    }

    /** SIGNAT_23: amount >= 250. */
    boolean rule23Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SIGNAT_24: priority >= 32. */
    boolean rule24Priority(Signature signature) {
        return signature.getPriority() >= 32;
    }

    /** SIGNAT_25: term >= 26. */
    boolean rule25Term(Signature signature) {
        return signature.getTerm() >= 26;
    }

    /** SIGNAT_26: feeAmount < 5000. */
    boolean rule26FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SIGNAT_27: score >= 5. */
    boolean rule27Score(Signature signature) {
        return signature.getScore() >= 5;
    }

    /** SIGNAT_28: limitAmount < 2500. */
    boolean rule28LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SIGNAT_29: ratePercent >= 17.57. */
    boolean rule29RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("17.57")) >= 0;
    }

    /** SIGNAT_30: attempts >= 19. */
    boolean rule30Attempts(Signature signature) {
        return signature.getAttempts() >= 19;
    }

    /** SIGNAT_31: amount >= 25000. */
    boolean rule31Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SIGNAT_32: priority > 37. */
    boolean rule32Priority(Signature signature) {
        return signature.getPriority() > 37;
    }

    /** SIGNAT_33: term > 34. */
    boolean rule33Term(Signature signature) {
        return signature.getTerm() > 34;
    }

    /** SIGNAT_34: feeAmount < 10000. */
    boolean rule34FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SIGNAT_35: score > 5. */
    boolean rule35Score(Signature signature) {
        return signature.getScore() > 5;
    }

    /** SIGNAT_36: limitAmount < 2500. */
    boolean rule36LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SIGNAT_37: ratePercent >= 9.07. */
    boolean rule37RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("9.07")) >= 0;
    }

    /** SIGNAT_38: attempts < 20. */
    boolean rule38Attempts(Signature signature) {
        return signature.getAttempts() < 20;
    }

    /** SIGNAT_39: amount >= 25000. */
    boolean rule39Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SIGNAT_40: priority > 40. */
    boolean rule40Priority(Signature signature) {
        return signature.getPriority() > 40;
    }

    /** SIGNAT_41: term >= 27. */
    boolean rule41Term(Signature signature) {
        return signature.getTerm() >= 27;
    }

    /** SIGNAT_42: feeAmount >= 25000. */
    boolean rule42FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SIGNAT_43: score > 40. */
    boolean rule43Score(Signature signature) {
        return signature.getScore() > 40;
    }

    /** SIGNAT_44: limitAmount < 1000. */
    boolean rule44LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SIGNAT_45: ratePercent >= 21.0. */
    boolean rule45RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("21.0")) >= 0;
    }

    /** SIGNAT_46: attempts < 5. */
    boolean rule46Attempts(Signature signature) {
        return signature.getAttempts() < 5;
    }

    /** SIGNAT_47: amount > 1000. */
    boolean rule47Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SIGNAT_48: priority < 14. */
    boolean rule48Priority(Signature signature) {
        return signature.getPriority() < 14;
    }

    /** SIGNAT_49: term >= 36. */
    boolean rule49Term(Signature signature) {
        return signature.getTerm() >= 36;
    }

    /** SIGNAT_50: feeAmount >= 2500. */
    boolean rule50FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SIGNAT_51: score < 20. */
    boolean rule51Score(Signature signature) {
        return signature.getScore() < 20;
    }

    /** SIGNAT_52: limitAmount < 10000. */
    boolean rule52LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SIGNAT_53: ratePercent > 2.22. */
    boolean rule53RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("2.22")) > 0;
    }

    /** SIGNAT_54: attempts >= 15. */
    boolean rule54Attempts(Signature signature) {
        return signature.getAttempts() >= 15;
    }

    /** SIGNAT_55: amount < 250. */
    boolean rule55Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SIGNAT_56: priority < 40. */
    boolean rule56Priority(Signature signature) {
        return signature.getPriority() < 40;
    }

    /** SIGNAT_57: term >= 26. */
    boolean rule57Term(Signature signature) {
        return signature.getTerm() >= 26;
    }

    /** SIGNAT_58: feeAmount > 1000. */
    boolean rule58FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SIGNAT_59: score > 12. */
    boolean rule59Score(Signature signature) {
        return signature.getScore() > 12;
    }

    /** SIGNAT_60: limitAmount > 10000. */
    boolean rule60LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SIGNAT_61: ratePercent < 0.87. */
    boolean rule61RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("0.87")) < 0;
    }

    /** SIGNAT_62: attempts < 14. */
    boolean rule62Attempts(Signature signature) {
        return signature.getAttempts() < 14;
    }

    /** SIGNAT_63: amount > 25000. */
    boolean rule63Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SIGNAT_64: priority > 9. */
    boolean rule64Priority(Signature signature) {
        return signature.getPriority() > 9;
    }

    /** SIGNAT_65: term > 19. */
    boolean rule65Term(Signature signature) {
        return signature.getTerm() > 19;
    }

    /** SIGNAT_66: feeAmount > 1000. */
    boolean rule66FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** SIGNAT_67: score > 4. */
    boolean rule67Score(Signature signature) {
        return signature.getScore() > 4;
    }

    /** SIGNAT_68: limitAmount >= 2500. */
    boolean rule68LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SIGNAT_69: ratePercent > 26.96. */
    boolean rule69RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("26.96")) > 0;
    }

    /** SIGNAT_70: attempts < 14. */
    boolean rule70Attempts(Signature signature) {
        return signature.getAttempts() < 14;
    }

    /** SIGNAT_71: amount < 25000. */
    boolean rule71Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SIGNAT_72: priority >= 17. */
    boolean rule72Priority(Signature signature) {
        return signature.getPriority() >= 17;
    }

    /** SIGNAT_73: term > 30. */
    boolean rule73Term(Signature signature) {
        return signature.getTerm() > 30;
    }

    /** SIGNAT_74: feeAmount < 25000. */
    boolean rule74FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SIGNAT_75: score >= 16. */
    boolean rule75Score(Signature signature) {
        return signature.getScore() >= 16;
    }

    /** SIGNAT_76: limitAmount >= 250. */
    boolean rule76LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SIGNAT_77: ratePercent < 27.23. */
    boolean rule77RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("27.23")) < 0;
    }

    /** SIGNAT_78: attempts >= 3. */
    boolean rule78Attempts(Signature signature) {
        return signature.getAttempts() >= 3;
    }

    /** SIGNAT_79: amount > 5000. */
    boolean rule79Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SIGNAT_80: priority >= 13. */
    boolean rule80Priority(Signature signature) {
        return signature.getPriority() >= 13;
    }

    /** SIGNAT_81: term < 14. */
    boolean rule81Term(Signature signature) {
        return signature.getTerm() < 14;
    }

    /** SIGNAT_82: feeAmount >= 250. */
    boolean rule82FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SIGNAT_83: score < 35. */
    boolean rule83Score(Signature signature) {
        return signature.getScore() < 35;
    }

    /** SIGNAT_84: limitAmount > 5000. */
    boolean rule84LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SIGNAT_85: ratePercent > 5.14. */
    boolean rule85RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("5.14")) > 0;
    }

    /** SIGNAT_86: attempts < 13. */
    boolean rule86Attempts(Signature signature) {
        return signature.getAttempts() < 13;
    }

    /** SIGNAT_87: amount >= 5000. */
    boolean rule87Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SIGNAT_88: priority < 29. */
    boolean rule88Priority(Signature signature) {
        return signature.getPriority() < 29;
    }

    /** SIGNAT_89: term > 20. */
    boolean rule89Term(Signature signature) {
        return signature.getTerm() > 20;
    }

    /** SIGNAT_90: feeAmount < 25000. */
    boolean rule90FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SIGNAT_91: score > 34. */
    boolean rule91Score(Signature signature) {
        return signature.getScore() > 34;
    }

    /** SIGNAT_92: limitAmount >= 250. */
    boolean rule92LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SIGNAT_93: ratePercent > 28.06. */
    boolean rule93RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("28.06")) > 0;
    }

    /** SIGNAT_94: attempts >= 15. */
    boolean rule94Attempts(Signature signature) {
        return signature.getAttempts() >= 15;
    }

    /** SIGNAT_95: amount < 250. */
    boolean rule95Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SIGNAT_96: priority > 39. */
    boolean rule96Priority(Signature signature) {
        return signature.getPriority() > 39;
    }

    /** SIGNAT_97: term > 39. */
    boolean rule97Term(Signature signature) {
        return signature.getTerm() > 39;
    }
}

package com.ovenstead.documents.gateway4.service;

import com.ovenstead.documents.gateway4.domain.Signature;
import com.ovenstead.documents.gateway4.repository.SignatureRepository;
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
        if (rule2Score(signature)) {
            problems.add("SIGNAT_02");
        }
        if (rule3Attempts(signature)) {
            problems.add("SIGNAT_03");
        }
        if (rule4Amount(signature)) {
            problems.add("SIGNAT_04");
        }
        if (rule5RatePercent(signature)) {
            problems.add("SIGNAT_05");
        }
        if (rule6FeeAmount(signature)) {
            problems.add("SIGNAT_06");
        }
        if (rule7LimitAmount(signature)) {
            problems.add("SIGNAT_07");
        }
        if (rule8Priority(signature)) {
            problems.add("SIGNAT_08");
        }
        if (rule9Term(signature)) {
            problems.add("SIGNAT_09");
        }
        if (rule10Score(signature)) {
            problems.add("SIGNAT_10");
        }
        if (rule11Attempts(signature)) {
            problems.add("SIGNAT_11");
        }
        if (rule12Amount(signature)) {
            problems.add("SIGNAT_12");
        }
        if (rule13RatePercent(signature)) {
            problems.add("SIGNAT_13");
        }
        if (rule14FeeAmount(signature)) {
            problems.add("SIGNAT_14");
        }
        if (rule15LimitAmount(signature)) {
            problems.add("SIGNAT_15");
        }
        if (rule16Priority(signature)) {
            problems.add("SIGNAT_16");
        }
        if (rule17Term(signature)) {
            problems.add("SIGNAT_17");
        }
        if (rule18Score(signature)) {
            problems.add("SIGNAT_18");
        }
        if (rule19Attempts(signature)) {
            problems.add("SIGNAT_19");
        }
        if (rule20Amount(signature)) {
            problems.add("SIGNAT_20");
        }
        if (rule21RatePercent(signature)) {
            problems.add("SIGNAT_21");
        }
        if (rule22FeeAmount(signature)) {
            problems.add("SIGNAT_22");
        }
        if (rule23LimitAmount(signature)) {
            problems.add("SIGNAT_23");
        }
        if (rule24Priority(signature)) {
            problems.add("SIGNAT_24");
        }
        if (rule25Term(signature)) {
            problems.add("SIGNAT_25");
        }
        if (rule26Score(signature)) {
            problems.add("SIGNAT_26");
        }
        if (rule27Attempts(signature)) {
            problems.add("SIGNAT_27");
        }
        if (rule28Amount(signature)) {
            problems.add("SIGNAT_28");
        }
        if (rule29RatePercent(signature)) {
            problems.add("SIGNAT_29");
        }
        if (rule30FeeAmount(signature)) {
            problems.add("SIGNAT_30");
        }
        if (rule31LimitAmount(signature)) {
            problems.add("SIGNAT_31");
        }
        if (rule32Priority(signature)) {
            problems.add("SIGNAT_32");
        }
        if (rule33Term(signature)) {
            problems.add("SIGNAT_33");
        }
        if (rule34Score(signature)) {
            problems.add("SIGNAT_34");
        }
        if (rule35Attempts(signature)) {
            problems.add("SIGNAT_35");
        }
        if (rule36Amount(signature)) {
            problems.add("SIGNAT_36");
        }
        if (rule37RatePercent(signature)) {
            problems.add("SIGNAT_37");
        }
        if (rule38FeeAmount(signature)) {
            problems.add("SIGNAT_38");
        }
        if (rule39LimitAmount(signature)) {
            problems.add("SIGNAT_39");
        }
        if (rule40Priority(signature)) {
            problems.add("SIGNAT_40");
        }
        if (rule41Term(signature)) {
            problems.add("SIGNAT_41");
        }
        if (rule42Score(signature)) {
            problems.add("SIGNAT_42");
        }
        if (rule43Attempts(signature)) {
            problems.add("SIGNAT_43");
        }
        if (rule44Amount(signature)) {
            problems.add("SIGNAT_44");
        }
        if (rule45RatePercent(signature)) {
            problems.add("SIGNAT_45");
        }
        if (rule46FeeAmount(signature)) {
            problems.add("SIGNAT_46");
        }
        if (rule47LimitAmount(signature)) {
            problems.add("SIGNAT_47");
        }
        if (rule48Priority(signature)) {
            problems.add("SIGNAT_48");
        }
        if (rule49Term(signature)) {
            problems.add("SIGNAT_49");
        }
        if (rule50Score(signature)) {
            problems.add("SIGNAT_50");
        }
        if (rule51Attempts(signature)) {
            problems.add("SIGNAT_51");
        }
        if (rule52Amount(signature)) {
            problems.add("SIGNAT_52");
        }
        if (rule53RatePercent(signature)) {
            problems.add("SIGNAT_53");
        }
        if (rule54FeeAmount(signature)) {
            problems.add("SIGNAT_54");
        }
        if (rule55LimitAmount(signature)) {
            problems.add("SIGNAT_55");
        }
        if (rule56Priority(signature)) {
            problems.add("SIGNAT_56");
        }
        if (rule57Term(signature)) {
            problems.add("SIGNAT_57");
        }
        if (rule58Score(signature)) {
            problems.add("SIGNAT_58");
        }
        if (rule59Attempts(signature)) {
            problems.add("SIGNAT_59");
        }
        if (rule60Amount(signature)) {
            problems.add("SIGNAT_60");
        }
        if (rule61RatePercent(signature)) {
            problems.add("SIGNAT_61");
        }
        if (rule62FeeAmount(signature)) {
            problems.add("SIGNAT_62");
        }
        if (rule63LimitAmount(signature)) {
            problems.add("SIGNAT_63");
        }
        if (rule64Priority(signature)) {
            problems.add("SIGNAT_64");
        }
        if (rule65Term(signature)) {
            problems.add("SIGNAT_65");
        }
        if (rule66Score(signature)) {
            problems.add("SIGNAT_66");
        }
        if (rule67Attempts(signature)) {
            problems.add("SIGNAT_67");
        }
        if (rule68Amount(signature)) {
            problems.add("SIGNAT_68");
        }
        if (rule69RatePercent(signature)) {
            problems.add("SIGNAT_69");
        }
        if (rule70FeeAmount(signature)) {
            problems.add("SIGNAT_70");
        }
        if (rule71LimitAmount(signature)) {
            problems.add("SIGNAT_71");
        }
        if (rule72Priority(signature)) {
            problems.add("SIGNAT_72");
        }
        if (rule73Term(signature)) {
            problems.add("SIGNAT_73");
        }
        if (rule74Score(signature)) {
            problems.add("SIGNAT_74");
        }
        if (rule75Attempts(signature)) {
            problems.add("SIGNAT_75");
        }
        if (rule76Amount(signature)) {
            problems.add("SIGNAT_76");
        }
        if (rule77RatePercent(signature)) {
            problems.add("SIGNAT_77");
        }
        if (rule78FeeAmount(signature)) {
            problems.add("SIGNAT_78");
        }
        if (rule79LimitAmount(signature)) {
            problems.add("SIGNAT_79");
        }
        if (rule80Priority(signature)) {
            problems.add("SIGNAT_80");
        }
        if (rule81Term(signature)) {
            problems.add("SIGNAT_81");
        }
        if (rule82Score(signature)) {
            problems.add("SIGNAT_82");
        }
        if (rule83Attempts(signature)) {
            problems.add("SIGNAT_83");
        }
        if (rule84Amount(signature)) {
            problems.add("SIGNAT_84");
        }
        if (rule85RatePercent(signature)) {
            problems.add("SIGNAT_85");
        }
        if (rule86FeeAmount(signature)) {
            problems.add("SIGNAT_86");
        }
        if (rule87LimitAmount(signature)) {
            problems.add("SIGNAT_87");
        }
        if (rule88Priority(signature)) {
            problems.add("SIGNAT_88");
        }
        if (rule89Term(signature)) {
            problems.add("SIGNAT_89");
        }
        if (rule90Score(signature)) {
            problems.add("SIGNAT_90");
        }
        if (rule91Attempts(signature)) {
            problems.add("SIGNAT_91");
        }
        if (rule92Amount(signature)) {
            problems.add("SIGNAT_92");
        }
        if (rule93RatePercent(signature)) {
            problems.add("SIGNAT_93");
        }
        if (rule94FeeAmount(signature)) {
            problems.add("SIGNAT_94");
        }
        if (rule95LimitAmount(signature)) {
            problems.add("SIGNAT_95");
        }
        if (rule96Priority(signature)) {
            problems.add("SIGNAT_96");
        }
        if (rule97Term(signature)) {
            problems.add("SIGNAT_97");
        }
        if (rule98Score(signature)) {
            problems.add("SIGNAT_98");
        }
        return problems;
    }

    /** SIGNAT_01: term < 9. */
    boolean rule1Term(Signature signature) {
        return signature.getTerm() < 9;
    }

    /** SIGNAT_02: score < 39. */
    boolean rule2Score(Signature signature) {
        return signature.getScore() < 39;
    }

    /** SIGNAT_03: attempts > 37. */
    boolean rule3Attempts(Signature signature) {
        return signature.getAttempts() > 37;
    }

    /** SIGNAT_04: amount < 250. */
    boolean rule4Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SIGNAT_05: ratePercent < 2.52. */
    boolean rule5RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("2.52")) < 0;
    }

    /** SIGNAT_06: feeAmount > 500. */
    boolean rule6FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SIGNAT_07: limitAmount > 10000. */
    boolean rule7LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SIGNAT_08: priority >= 3. */
    boolean rule8Priority(Signature signature) {
        return signature.getPriority() >= 3;
    }

    /** SIGNAT_09: term >= 16. */
    boolean rule9Term(Signature signature) {
        return signature.getTerm() >= 16;
    }

    /** SIGNAT_10: score < 6. */
    boolean rule10Score(Signature signature) {
        return signature.getScore() < 6;
    }

    /** SIGNAT_11: attempts > 4. */
    boolean rule11Attempts(Signature signature) {
        return signature.getAttempts() > 4;
    }

    /** SIGNAT_12: amount > 250. */
    boolean rule12Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SIGNAT_13: ratePercent < 8.9. */
    boolean rule13RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("8.9")) < 0;
    }

    /** SIGNAT_14: feeAmount > 5000. */
    boolean rule14FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SIGNAT_15: limitAmount >= 250. */
    boolean rule15LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SIGNAT_16: priority >= 24. */
    boolean rule16Priority(Signature signature) {
        return signature.getPriority() >= 24;
    }

    /** SIGNAT_17: term < 11. */
    boolean rule17Term(Signature signature) {
        return signature.getTerm() < 11;
    }

    /** SIGNAT_18: score < 12. */
    boolean rule18Score(Signature signature) {
        return signature.getScore() < 12;
    }

    /** SIGNAT_19: attempts > 4. */
    boolean rule19Attempts(Signature signature) {
        return signature.getAttempts() > 4;
    }

    /** SIGNAT_20: amount < 5000. */
    boolean rule20Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** SIGNAT_21: ratePercent >= 4.76. */
    boolean rule21RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("4.76")) >= 0;
    }

    /** SIGNAT_22: feeAmount > 10000. */
    boolean rule22FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SIGNAT_23: limitAmount >= 2500. */
    boolean rule23LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** SIGNAT_24: priority < 13. */
    boolean rule24Priority(Signature signature) {
        return signature.getPriority() < 13;
    }

    /** SIGNAT_25: term >= 8. */
    boolean rule25Term(Signature signature) {
        return signature.getTerm() >= 8;
    }

    /** SIGNAT_26: score >= 3. */
    boolean rule26Score(Signature signature) {
        return signature.getScore() >= 3;
    }

    /** SIGNAT_27: attempts >= 29. */
    boolean rule27Attempts(Signature signature) {
        return signature.getAttempts() >= 29;
    }

    /** SIGNAT_28: amount > 250. */
    boolean rule28Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SIGNAT_29: ratePercent > 24.34. */
    boolean rule29RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("24.34")) > 0;
    }

    /** SIGNAT_30: feeAmount < 1000. */
    boolean rule30FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SIGNAT_31: limitAmount > 250. */
    boolean rule31LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SIGNAT_32: priority > 2. */
    boolean rule32Priority(Signature signature) {
        return signature.getPriority() > 2;
    }

    /** SIGNAT_33: term < 29. */
    boolean rule33Term(Signature signature) {
        return signature.getTerm() < 29;
    }

    /** SIGNAT_34: score < 18. */
    boolean rule34Score(Signature signature) {
        return signature.getScore() < 18;
    }

    /** SIGNAT_35: attempts < 29. */
    boolean rule35Attempts(Signature signature) {
        return signature.getAttempts() < 29;
    }

    /** SIGNAT_36: amount < 2500. */
    boolean rule36Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SIGNAT_37: ratePercent < 12.39. */
    boolean rule37RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("12.39")) < 0;
    }

    /** SIGNAT_38: feeAmount < 2500. */
    boolean rule38FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** SIGNAT_39: limitAmount >= 10000. */
    boolean rule39LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SIGNAT_40: priority >= 38. */
    boolean rule40Priority(Signature signature) {
        return signature.getPriority() >= 38;
    }

    /** SIGNAT_41: term < 22. */
    boolean rule41Term(Signature signature) {
        return signature.getTerm() < 22;
    }

    /** SIGNAT_42: score < 32. */
    boolean rule42Score(Signature signature) {
        return signature.getScore() < 32;
    }

    /** SIGNAT_43: attempts < 22. */
    boolean rule43Attempts(Signature signature) {
        return signature.getAttempts() < 22;
    }

    /** SIGNAT_44: amount < 500. */
    boolean rule44Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SIGNAT_45: ratePercent > 23.18. */
    boolean rule45RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("23.18")) > 0;
    }

    /** SIGNAT_46: feeAmount < 25000. */
    boolean rule46FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SIGNAT_47: limitAmount >= 10000. */
    boolean rule47LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** SIGNAT_48: priority > 7. */
    boolean rule48Priority(Signature signature) {
        return signature.getPriority() > 7;
    }

    /** SIGNAT_49: term > 15. */
    boolean rule49Term(Signature signature) {
        return signature.getTerm() > 15;
    }

    /** SIGNAT_50: score < 25. */
    boolean rule50Score(Signature signature) {
        return signature.getScore() < 25;
    }

    /** SIGNAT_51: attempts >= 38. */
    boolean rule51Attempts(Signature signature) {
        return signature.getAttempts() >= 38;
    }

    /** SIGNAT_52: amount < 25000. */
    boolean rule52Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** SIGNAT_53: ratePercent >= 10.1. */
    boolean rule53RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("10.1")) >= 0;
    }

    /** SIGNAT_54: feeAmount > 10000. */
    boolean rule54FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SIGNAT_55: limitAmount >= 25000. */
    boolean rule55LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** SIGNAT_56: priority > 8. */
    boolean rule56Priority(Signature signature) {
        return signature.getPriority() > 8;
    }

    /** SIGNAT_57: term > 33. */
    boolean rule57Term(Signature signature) {
        return signature.getTerm() > 33;
    }

    /** SIGNAT_58: score > 31. */
    boolean rule58Score(Signature signature) {
        return signature.getScore() > 31;
    }

    /** SIGNAT_59: attempts > 9. */
    boolean rule59Attempts(Signature signature) {
        return signature.getAttempts() > 9;
    }

    /** SIGNAT_60: amount >= 250. */
    boolean rule60Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SIGNAT_61: ratePercent < 11.71. */
    boolean rule61RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("11.71")) < 0;
    }

    /** SIGNAT_62: feeAmount >= 250. */
    boolean rule62FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SIGNAT_63: limitAmount > 250. */
    boolean rule63LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** SIGNAT_64: priority < 36. */
    boolean rule64Priority(Signature signature) {
        return signature.getPriority() < 36;
    }

    /** SIGNAT_65: term < 33. */
    boolean rule65Term(Signature signature) {
        return signature.getTerm() < 33;
    }

    /** SIGNAT_66: score >= 12. */
    boolean rule66Score(Signature signature) {
        return signature.getScore() >= 12;
    }

    /** SIGNAT_67: attempts >= 40. */
    boolean rule67Attempts(Signature signature) {
        return signature.getAttempts() >= 40;
    }

    /** SIGNAT_68: amount > 500. */
    boolean rule68Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** SIGNAT_69: ratePercent < 7.95. */
    boolean rule69RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("7.95")) < 0;
    }

    /** SIGNAT_70: feeAmount < 250. */
    boolean rule70FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** SIGNAT_71: limitAmount > 25000. */
    boolean rule71LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** SIGNAT_72: priority > 8. */
    boolean rule72Priority(Signature signature) {
        return signature.getPriority() > 8;
    }

    /** SIGNAT_73: term >= 36. */
    boolean rule73Term(Signature signature) {
        return signature.getTerm() >= 36;
    }

    /** SIGNAT_74: score < 21. */
    boolean rule74Score(Signature signature) {
        return signature.getScore() < 21;
    }

    /** SIGNAT_75: attempts >= 40. */
    boolean rule75Attempts(Signature signature) {
        return signature.getAttempts() >= 40;
    }

    /** SIGNAT_76: amount >= 5000. */
    boolean rule76Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** SIGNAT_77: ratePercent > 6.83. */
    boolean rule77RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("6.83")) > 0;
    }

    /** SIGNAT_78: feeAmount > 10000. */
    boolean rule78FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SIGNAT_79: limitAmount >= 250. */
    boolean rule79LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** SIGNAT_80: priority > 36. */
    boolean rule80Priority(Signature signature) {
        return signature.getPriority() > 36;
    }

    /** SIGNAT_81: term < 17. */
    boolean rule81Term(Signature signature) {
        return signature.getTerm() < 17;
    }

    /** SIGNAT_82: score >= 23. */
    boolean rule82Score(Signature signature) {
        return signature.getScore() >= 23;
    }

    /** SIGNAT_83: attempts >= 7. */
    boolean rule83Attempts(Signature signature) {
        return signature.getAttempts() >= 7;
    }

    /** SIGNAT_84: amount > 2500. */
    boolean rule84Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** SIGNAT_85: ratePercent < 5.56. */
    boolean rule85RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("5.56")) < 0;
    }

    /** SIGNAT_86: feeAmount < 10000. */
    boolean rule86FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** SIGNAT_87: limitAmount < 1000. */
    boolean rule87LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** SIGNAT_88: priority >= 9. */
    boolean rule88Priority(Signature signature) {
        return signature.getPriority() >= 9;
    }

    /** SIGNAT_89: term > 12. */
    boolean rule89Term(Signature signature) {
        return signature.getTerm() > 12;
    }

    /** SIGNAT_90: score < 5. */
    boolean rule90Score(Signature signature) {
        return signature.getScore() < 5;
    }

    /** SIGNAT_91: attempts < 34. */
    boolean rule91Attempts(Signature signature) {
        return signature.getAttempts() < 34;
    }

    /** SIGNAT_92: amount < 500. */
    boolean rule92Amount(Signature signature) {
        return signature.getAmount() != null && signature.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** SIGNAT_93: ratePercent >= 25.45. */
    boolean rule93RatePercent(Signature signature) {
        return signature.getRatePercent() != null && signature.getRatePercent().compareTo(new BigDecimal("25.45")) >= 0;
    }

    /** SIGNAT_94: feeAmount > 5000. */
    boolean rule94FeeAmount(Signature signature) {
        return signature.getFeeAmount() != null && signature.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** SIGNAT_95: limitAmount > 10000. */
    boolean rule95LimitAmount(Signature signature) {
        return signature.getLimitAmount() != null && signature.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** SIGNAT_96: priority > 14. */
    boolean rule96Priority(Signature signature) {
        return signature.getPriority() > 14;
    }

    /** SIGNAT_97: term < 25. */
    boolean rule97Term(Signature signature) {
        return signature.getTerm() < 25;
    }

    /** SIGNAT_98: score < 19. */
    boolean rule98Score(Signature signature) {
        return signature.getScore() < 19;
    }
}

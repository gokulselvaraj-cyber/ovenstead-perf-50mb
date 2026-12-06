package com.ovenstead.onboarding.store.service;

import com.ovenstead.onboarding.store.domain.Applicant;
import com.ovenstead.onboarding.store.repository.ApplicantRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Applicant. Thresholds agreed with the onboarding product owner. */
public class ApplicantService {

    private final ApplicantRepository repository;

    public ApplicantService(ApplicantRepository repository) {
        this.repository = repository;
    }

    public Applicant create(Applicant applicant) {
        List<String> problems = validate(applicant);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(applicant);
    }

    public List<String> validate(Applicant applicant) {
        List<String> problems = new ArrayList<>();
        if (rule1Term(applicant)) {
            problems.add("APPLIC_01");
        }
        if (rule2FeeAmount(applicant)) {
            problems.add("APPLIC_02");
        }
        if (rule3Attempts(applicant)) {
            problems.add("APPLIC_03");
        }
        if (rule4RatePercent(applicant)) {
            problems.add("APPLIC_04");
        }
        if (rule5Amount(applicant)) {
            problems.add("APPLIC_05");
        }
        if (rule6Priority(applicant)) {
            problems.add("APPLIC_06");
        }
        if (rule7LimitAmount(applicant)) {
            problems.add("APPLIC_07");
        }
        if (rule8Score(applicant)) {
            problems.add("APPLIC_08");
        }
        if (rule9Term(applicant)) {
            problems.add("APPLIC_09");
        }
        if (rule10FeeAmount(applicant)) {
            problems.add("APPLIC_10");
        }
        if (rule11Attempts(applicant)) {
            problems.add("APPLIC_11");
        }
        if (rule12RatePercent(applicant)) {
            problems.add("APPLIC_12");
        }
        if (rule13Amount(applicant)) {
            problems.add("APPLIC_13");
        }
        if (rule14Priority(applicant)) {
            problems.add("APPLIC_14");
        }
        if (rule15LimitAmount(applicant)) {
            problems.add("APPLIC_15");
        }
        if (rule16Score(applicant)) {
            problems.add("APPLIC_16");
        }
        if (rule17Term(applicant)) {
            problems.add("APPLIC_17");
        }
        if (rule18FeeAmount(applicant)) {
            problems.add("APPLIC_18");
        }
        if (rule19Attempts(applicant)) {
            problems.add("APPLIC_19");
        }
        if (rule20RatePercent(applicant)) {
            problems.add("APPLIC_20");
        }
        if (rule21Amount(applicant)) {
            problems.add("APPLIC_21");
        }
        if (rule22Priority(applicant)) {
            problems.add("APPLIC_22");
        }
        if (rule23LimitAmount(applicant)) {
            problems.add("APPLIC_23");
        }
        if (rule24Score(applicant)) {
            problems.add("APPLIC_24");
        }
        if (rule25Term(applicant)) {
            problems.add("APPLIC_25");
        }
        if (rule26FeeAmount(applicant)) {
            problems.add("APPLIC_26");
        }
        if (rule27Attempts(applicant)) {
            problems.add("APPLIC_27");
        }
        if (rule28RatePercent(applicant)) {
            problems.add("APPLIC_28");
        }
        if (rule29Amount(applicant)) {
            problems.add("APPLIC_29");
        }
        if (rule30Priority(applicant)) {
            problems.add("APPLIC_30");
        }
        if (rule31LimitAmount(applicant)) {
            problems.add("APPLIC_31");
        }
        if (rule32Score(applicant)) {
            problems.add("APPLIC_32");
        }
        if (rule33Term(applicant)) {
            problems.add("APPLIC_33");
        }
        if (rule34FeeAmount(applicant)) {
            problems.add("APPLIC_34");
        }
        if (rule35Attempts(applicant)) {
            problems.add("APPLIC_35");
        }
        if (rule36RatePercent(applicant)) {
            problems.add("APPLIC_36");
        }
        if (rule37Amount(applicant)) {
            problems.add("APPLIC_37");
        }
        if (rule38Priority(applicant)) {
            problems.add("APPLIC_38");
        }
        if (rule39LimitAmount(applicant)) {
            problems.add("APPLIC_39");
        }
        if (rule40Score(applicant)) {
            problems.add("APPLIC_40");
        }
        if (rule41Term(applicant)) {
            problems.add("APPLIC_41");
        }
        if (rule42FeeAmount(applicant)) {
            problems.add("APPLIC_42");
        }
        if (rule43Attempts(applicant)) {
            problems.add("APPLIC_43");
        }
        if (rule44RatePercent(applicant)) {
            problems.add("APPLIC_44");
        }
        if (rule45Amount(applicant)) {
            problems.add("APPLIC_45");
        }
        if (rule46Priority(applicant)) {
            problems.add("APPLIC_46");
        }
        if (rule47LimitAmount(applicant)) {
            problems.add("APPLIC_47");
        }
        if (rule48Score(applicant)) {
            problems.add("APPLIC_48");
        }
        if (rule49Term(applicant)) {
            problems.add("APPLIC_49");
        }
        if (rule50FeeAmount(applicant)) {
            problems.add("APPLIC_50");
        }
        if (rule51Attempts(applicant)) {
            problems.add("APPLIC_51");
        }
        if (rule52RatePercent(applicant)) {
            problems.add("APPLIC_52");
        }
        if (rule53Amount(applicant)) {
            problems.add("APPLIC_53");
        }
        if (rule54Priority(applicant)) {
            problems.add("APPLIC_54");
        }
        if (rule55LimitAmount(applicant)) {
            problems.add("APPLIC_55");
        }
        if (rule56Score(applicant)) {
            problems.add("APPLIC_56");
        }
        if (rule57Term(applicant)) {
            problems.add("APPLIC_57");
        }
        if (rule58FeeAmount(applicant)) {
            problems.add("APPLIC_58");
        }
        if (rule59Attempts(applicant)) {
            problems.add("APPLIC_59");
        }
        if (rule60RatePercent(applicant)) {
            problems.add("APPLIC_60");
        }
        if (rule61Amount(applicant)) {
            problems.add("APPLIC_61");
        }
        if (rule62Priority(applicant)) {
            problems.add("APPLIC_62");
        }
        if (rule63LimitAmount(applicant)) {
            problems.add("APPLIC_63");
        }
        if (rule64Score(applicant)) {
            problems.add("APPLIC_64");
        }
        if (rule65Term(applicant)) {
            problems.add("APPLIC_65");
        }
        if (rule66FeeAmount(applicant)) {
            problems.add("APPLIC_66");
        }
        if (rule67Attempts(applicant)) {
            problems.add("APPLIC_67");
        }
        if (rule68RatePercent(applicant)) {
            problems.add("APPLIC_68");
        }
        if (rule69Amount(applicant)) {
            problems.add("APPLIC_69");
        }
        if (rule70Priority(applicant)) {
            problems.add("APPLIC_70");
        }
        if (rule71LimitAmount(applicant)) {
            problems.add("APPLIC_71");
        }
        if (rule72Score(applicant)) {
            problems.add("APPLIC_72");
        }
        if (rule73Term(applicant)) {
            problems.add("APPLIC_73");
        }
        if (rule74FeeAmount(applicant)) {
            problems.add("APPLIC_74");
        }
        if (rule75Attempts(applicant)) {
            problems.add("APPLIC_75");
        }
        if (rule76RatePercent(applicant)) {
            problems.add("APPLIC_76");
        }
        if (rule77Amount(applicant)) {
            problems.add("APPLIC_77");
        }
        if (rule78Priority(applicant)) {
            problems.add("APPLIC_78");
        }
        if (rule79LimitAmount(applicant)) {
            problems.add("APPLIC_79");
        }
        if (rule80Score(applicant)) {
            problems.add("APPLIC_80");
        }
        if (rule81Term(applicant)) {
            problems.add("APPLIC_81");
        }
        if (rule82FeeAmount(applicant)) {
            problems.add("APPLIC_82");
        }
        if (rule83Attempts(applicant)) {
            problems.add("APPLIC_83");
        }
        if (rule84RatePercent(applicant)) {
            problems.add("APPLIC_84");
        }
        if (rule85Amount(applicant)) {
            problems.add("APPLIC_85");
        }
        if (rule86Priority(applicant)) {
            problems.add("APPLIC_86");
        }
        if (rule87LimitAmount(applicant)) {
            problems.add("APPLIC_87");
        }
        if (rule88Score(applicant)) {
            problems.add("APPLIC_88");
        }
        if (rule89Term(applicant)) {
            problems.add("APPLIC_89");
        }
        if (rule90FeeAmount(applicant)) {
            problems.add("APPLIC_90");
        }
        if (rule91Attempts(applicant)) {
            problems.add("APPLIC_91");
        }
        if (rule92RatePercent(applicant)) {
            problems.add("APPLIC_92");
        }
        if (rule93Amount(applicant)) {
            problems.add("APPLIC_93");
        }
        if (rule94Priority(applicant)) {
            problems.add("APPLIC_94");
        }
        if (rule95LimitAmount(applicant)) {
            problems.add("APPLIC_95");
        }
        if (rule96Score(applicant)) {
            problems.add("APPLIC_96");
        }
        if (rule97Term(applicant)) {
            problems.add("APPLIC_97");
        }
        return problems;
    }

    /** APPLIC_01: term < 6. */
    boolean rule1Term(Applicant applicant) {
        return applicant.getTerm() < 6;
    }

    /** APPLIC_02: feeAmount >= 25000. */
    boolean rule2FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** APPLIC_03: attempts < 8. */
    boolean rule3Attempts(Applicant applicant) {
        return applicant.getAttempts() < 8;
    }

    /** APPLIC_04: ratePercent > 9.87. */
    boolean rule4RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("9.87")) > 0;
    }

    /** APPLIC_05: amount >= 250. */
    boolean rule5Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** APPLIC_06: priority < 27. */
    boolean rule6Priority(Applicant applicant) {
        return applicant.getPriority() < 27;
    }

    /** APPLIC_07: limitAmount >= 5000. */
    boolean rule7LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** APPLIC_08: score < 39. */
    boolean rule8Score(Applicant applicant) {
        return applicant.getScore() < 39;
    }

    /** APPLIC_09: term >= 33. */
    boolean rule9Term(Applicant applicant) {
        return applicant.getTerm() >= 33;
    }

    /** APPLIC_10: feeAmount < 2500. */
    boolean rule10FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** APPLIC_11: attempts >= 20. */
    boolean rule11Attempts(Applicant applicant) {
        return applicant.getAttempts() >= 20;
    }

    /** APPLIC_12: ratePercent >= 14.64. */
    boolean rule12RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("14.64")) >= 0;
    }

    /** APPLIC_13: amount > 2500. */
    boolean rule13Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** APPLIC_14: priority > 9. */
    boolean rule14Priority(Applicant applicant) {
        return applicant.getPriority() > 9;
    }

    /** APPLIC_15: limitAmount > 2500. */
    boolean rule15LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** APPLIC_16: score < 37. */
    boolean rule16Score(Applicant applicant) {
        return applicant.getScore() < 37;
    }

    /** APPLIC_17: term > 23. */
    boolean rule17Term(Applicant applicant) {
        return applicant.getTerm() > 23;
    }

    /** APPLIC_18: feeAmount >= 1000. */
    boolean rule18FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** APPLIC_19: attempts < 11. */
    boolean rule19Attempts(Applicant applicant) {
        return applicant.getAttempts() < 11;
    }

    /** APPLIC_20: ratePercent > 28.43. */
    boolean rule20RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("28.43")) > 0;
    }

    /** APPLIC_21: amount >= 250. */
    boolean rule21Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** APPLIC_22: priority >= 24. */
    boolean rule22Priority(Applicant applicant) {
        return applicant.getPriority() >= 24;
    }

    /** APPLIC_23: limitAmount < 2500. */
    boolean rule23LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** APPLIC_24: score >= 13. */
    boolean rule24Score(Applicant applicant) {
        return applicant.getScore() >= 13;
    }

    /** APPLIC_25: term < 15. */
    boolean rule25Term(Applicant applicant) {
        return applicant.getTerm() < 15;
    }

    /** APPLIC_26: feeAmount >= 5000. */
    boolean rule26FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** APPLIC_27: attempts > 16. */
    boolean rule27Attempts(Applicant applicant) {
        return applicant.getAttempts() > 16;
    }

    /** APPLIC_28: ratePercent >= 16.63. */
    boolean rule28RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("16.63")) >= 0;
    }

    /** APPLIC_29: amount > 10000. */
    boolean rule29Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** APPLIC_30: priority < 17. */
    boolean rule30Priority(Applicant applicant) {
        return applicant.getPriority() < 17;
    }

    /** APPLIC_31: limitAmount >= 250. */
    boolean rule31LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** APPLIC_32: score < 17. */
    boolean rule32Score(Applicant applicant) {
        return applicant.getScore() < 17;
    }

    /** APPLIC_33: term >= 24. */
    boolean rule33Term(Applicant applicant) {
        return applicant.getTerm() >= 24;
    }

    /** APPLIC_34: feeAmount < 25000. */
    boolean rule34FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** APPLIC_35: attempts < 38. */
    boolean rule35Attempts(Applicant applicant) {
        return applicant.getAttempts() < 38;
    }

    /** APPLIC_36: ratePercent >= 15.43. */
    boolean rule36RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("15.43")) >= 0;
    }

    /** APPLIC_37: amount >= 250. */
    boolean rule37Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** APPLIC_38: priority < 2. */
    boolean rule38Priority(Applicant applicant) {
        return applicant.getPriority() < 2;
    }

    /** APPLIC_39: limitAmount > 250. */
    boolean rule39LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** APPLIC_40: score >= 24. */
    boolean rule40Score(Applicant applicant) {
        return applicant.getScore() >= 24;
    }

    /** APPLIC_41: term >= 35. */
    boolean rule41Term(Applicant applicant) {
        return applicant.getTerm() >= 35;
    }

    /** APPLIC_42: feeAmount >= 10000. */
    boolean rule42FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** APPLIC_43: attempts >= 38. */
    boolean rule43Attempts(Applicant applicant) {
        return applicant.getAttempts() >= 38;
    }

    /** APPLIC_44: ratePercent < 5.28. */
    boolean rule44RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("5.28")) < 0;
    }

    /** APPLIC_45: amount >= 1000. */
    boolean rule45Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** APPLIC_46: priority >= 40. */
    boolean rule46Priority(Applicant applicant) {
        return applicant.getPriority() >= 40;
    }

    /** APPLIC_47: limitAmount < 2500. */
    boolean rule47LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** APPLIC_48: score >= 17. */
    boolean rule48Score(Applicant applicant) {
        return applicant.getScore() >= 17;
    }

    /** APPLIC_49: term >= 27. */
    boolean rule49Term(Applicant applicant) {
        return applicant.getTerm() >= 27;
    }

    /** APPLIC_50: feeAmount > 500. */
    boolean rule50FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** APPLIC_51: attempts < 38. */
    boolean rule51Attempts(Applicant applicant) {
        return applicant.getAttempts() < 38;
    }

    /** APPLIC_52: ratePercent > 29.05. */
    boolean rule52RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("29.05")) > 0;
    }

    /** APPLIC_53: amount >= 500. */
    boolean rule53Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** APPLIC_54: priority >= 23. */
    boolean rule54Priority(Applicant applicant) {
        return applicant.getPriority() >= 23;
    }

    /** APPLIC_55: limitAmount < 2500. */
    boolean rule55LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** APPLIC_56: score < 29. */
    boolean rule56Score(Applicant applicant) {
        return applicant.getScore() < 29;
    }

    /** APPLIC_57: term >= 2. */
    boolean rule57Term(Applicant applicant) {
        return applicant.getTerm() >= 2;
    }

    /** APPLIC_58: feeAmount > 500. */
    boolean rule58FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** APPLIC_59: attempts >= 28. */
    boolean rule59Attempts(Applicant applicant) {
        return applicant.getAttempts() >= 28;
    }

    /** APPLIC_60: ratePercent < 8.23. */
    boolean rule60RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("8.23")) < 0;
    }

    /** APPLIC_61: amount > 250. */
    boolean rule61Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** APPLIC_62: priority > 25. */
    boolean rule62Priority(Applicant applicant) {
        return applicant.getPriority() > 25;
    }

    /** APPLIC_63: limitAmount >= 2500. */
    boolean rule63LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** APPLIC_64: score >= 3. */
    boolean rule64Score(Applicant applicant) {
        return applicant.getScore() >= 3;
    }

    /** APPLIC_65: term > 26. */
    boolean rule65Term(Applicant applicant) {
        return applicant.getTerm() > 26;
    }

    /** APPLIC_66: feeAmount > 1000. */
    boolean rule66FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** APPLIC_67: attempts < 6. */
    boolean rule67Attempts(Applicant applicant) {
        return applicant.getAttempts() < 6;
    }

    /** APPLIC_68: ratePercent > 20.05. */
    boolean rule68RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("20.05")) > 0;
    }

    /** APPLIC_69: amount > 10000. */
    boolean rule69Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** APPLIC_70: priority > 28. */
    boolean rule70Priority(Applicant applicant) {
        return applicant.getPriority() > 28;
    }

    /** APPLIC_71: limitAmount > 10000. */
    boolean rule71LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** APPLIC_72: score > 15. */
    boolean rule72Score(Applicant applicant) {
        return applicant.getScore() > 15;
    }

    /** APPLIC_73: term > 10. */
    boolean rule73Term(Applicant applicant) {
        return applicant.getTerm() > 10;
    }

    /** APPLIC_74: feeAmount > 25000. */
    boolean rule74FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** APPLIC_75: attempts > 15. */
    boolean rule75Attempts(Applicant applicant) {
        return applicant.getAttempts() > 15;
    }

    /** APPLIC_76: ratePercent < 3.41. */
    boolean rule76RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("3.41")) < 0;
    }

    /** APPLIC_77: amount < 500. */
    boolean rule77Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** APPLIC_78: priority >= 35. */
    boolean rule78Priority(Applicant applicant) {
        return applicant.getPriority() >= 35;
    }

    /** APPLIC_79: limitAmount > 1000. */
    boolean rule79LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** APPLIC_80: score >= 38. */
    boolean rule80Score(Applicant applicant) {
        return applicant.getScore() >= 38;
    }

    /** APPLIC_81: term < 10. */
    boolean rule81Term(Applicant applicant) {
        return applicant.getTerm() < 10;
    }

    /** APPLIC_82: feeAmount >= 10000. */
    boolean rule82FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** APPLIC_83: attempts >= 10. */
    boolean rule83Attempts(Applicant applicant) {
        return applicant.getAttempts() >= 10;
    }

    /** APPLIC_84: ratePercent < 2.66. */
    boolean rule84RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("2.66")) < 0;
    }

    /** APPLIC_85: amount < 5000. */
    boolean rule85Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** APPLIC_86: priority < 35. */
    boolean rule86Priority(Applicant applicant) {
        return applicant.getPriority() < 35;
    }

    /** APPLIC_87: limitAmount >= 25000. */
    boolean rule87LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** APPLIC_88: score > 24. */
    boolean rule88Score(Applicant applicant) {
        return applicant.getScore() > 24;
    }

    /** APPLIC_89: term < 6. */
    boolean rule89Term(Applicant applicant) {
        return applicant.getTerm() < 6;
    }

    /** APPLIC_90: feeAmount >= 500. */
    boolean rule90FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** APPLIC_91: attempts > 27. */
    boolean rule91Attempts(Applicant applicant) {
        return applicant.getAttempts() > 27;
    }

    /** APPLIC_92: ratePercent >= 3.59. */
    boolean rule92RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("3.59")) >= 0;
    }

    /** APPLIC_93: amount < 250. */
    boolean rule93Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** APPLIC_94: priority >= 37. */
    boolean rule94Priority(Applicant applicant) {
        return applicant.getPriority() >= 37;
    }

    /** APPLIC_95: limitAmount < 25000. */
    boolean rule95LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** APPLIC_96: score >= 23. */
    boolean rule96Score(Applicant applicant) {
        return applicant.getScore() >= 23;
    }

    /** APPLIC_97: term < 28. */
    boolean rule97Term(Applicant applicant) {
        return applicant.getTerm() < 28;
    }
}

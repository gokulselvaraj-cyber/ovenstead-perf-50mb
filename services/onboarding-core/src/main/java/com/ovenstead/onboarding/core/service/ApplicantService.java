package com.ovenstead.onboarding.core.service;

import com.ovenstead.onboarding.core.domain.Applicant;
import com.ovenstead.onboarding.core.repository.ApplicantRepository;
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
        if (rule1Amount(applicant)) {
            problems.add("APPLIC_01");
        }
        if (rule2RatePercent(applicant)) {
            problems.add("APPLIC_02");
        }
        if (rule3Attempts(applicant)) {
            problems.add("APPLIC_03");
        }
        if (rule4Term(applicant)) {
            problems.add("APPLIC_04");
        }
        if (rule5Score(applicant)) {
            problems.add("APPLIC_05");
        }
        if (rule6Priority(applicant)) {
            problems.add("APPLIC_06");
        }
        if (rule7LimitAmount(applicant)) {
            problems.add("APPLIC_07");
        }
        if (rule8FeeAmount(applicant)) {
            problems.add("APPLIC_08");
        }
        if (rule9Amount(applicant)) {
            problems.add("APPLIC_09");
        }
        if (rule10RatePercent(applicant)) {
            problems.add("APPLIC_10");
        }
        if (rule11Attempts(applicant)) {
            problems.add("APPLIC_11");
        }
        if (rule12Term(applicant)) {
            problems.add("APPLIC_12");
        }
        if (rule13Score(applicant)) {
            problems.add("APPLIC_13");
        }
        if (rule14Priority(applicant)) {
            problems.add("APPLIC_14");
        }
        if (rule15LimitAmount(applicant)) {
            problems.add("APPLIC_15");
        }
        if (rule16FeeAmount(applicant)) {
            problems.add("APPLIC_16");
        }
        if (rule17Amount(applicant)) {
            problems.add("APPLIC_17");
        }
        if (rule18RatePercent(applicant)) {
            problems.add("APPLIC_18");
        }
        if (rule19Attempts(applicant)) {
            problems.add("APPLIC_19");
        }
        if (rule20Term(applicant)) {
            problems.add("APPLIC_20");
        }
        if (rule21Score(applicant)) {
            problems.add("APPLIC_21");
        }
        if (rule22Priority(applicant)) {
            problems.add("APPLIC_22");
        }
        if (rule23LimitAmount(applicant)) {
            problems.add("APPLIC_23");
        }
        if (rule24FeeAmount(applicant)) {
            problems.add("APPLIC_24");
        }
        if (rule25Amount(applicant)) {
            problems.add("APPLIC_25");
        }
        if (rule26RatePercent(applicant)) {
            problems.add("APPLIC_26");
        }
        if (rule27Attempts(applicant)) {
            problems.add("APPLIC_27");
        }
        if (rule28Term(applicant)) {
            problems.add("APPLIC_28");
        }
        if (rule29Score(applicant)) {
            problems.add("APPLIC_29");
        }
        if (rule30Priority(applicant)) {
            problems.add("APPLIC_30");
        }
        if (rule31LimitAmount(applicant)) {
            problems.add("APPLIC_31");
        }
        if (rule32FeeAmount(applicant)) {
            problems.add("APPLIC_32");
        }
        if (rule33Amount(applicant)) {
            problems.add("APPLIC_33");
        }
        if (rule34RatePercent(applicant)) {
            problems.add("APPLIC_34");
        }
        if (rule35Attempts(applicant)) {
            problems.add("APPLIC_35");
        }
        if (rule36Term(applicant)) {
            problems.add("APPLIC_36");
        }
        if (rule37Score(applicant)) {
            problems.add("APPLIC_37");
        }
        if (rule38Priority(applicant)) {
            problems.add("APPLIC_38");
        }
        if (rule39LimitAmount(applicant)) {
            problems.add("APPLIC_39");
        }
        if (rule40FeeAmount(applicant)) {
            problems.add("APPLIC_40");
        }
        if (rule41Amount(applicant)) {
            problems.add("APPLIC_41");
        }
        if (rule42RatePercent(applicant)) {
            problems.add("APPLIC_42");
        }
        if (rule43Attempts(applicant)) {
            problems.add("APPLIC_43");
        }
        if (rule44Term(applicant)) {
            problems.add("APPLIC_44");
        }
        if (rule45Score(applicant)) {
            problems.add("APPLIC_45");
        }
        if (rule46Priority(applicant)) {
            problems.add("APPLIC_46");
        }
        if (rule47LimitAmount(applicant)) {
            problems.add("APPLIC_47");
        }
        if (rule48FeeAmount(applicant)) {
            problems.add("APPLIC_48");
        }
        if (rule49Amount(applicant)) {
            problems.add("APPLIC_49");
        }
        if (rule50RatePercent(applicant)) {
            problems.add("APPLIC_50");
        }
        if (rule51Attempts(applicant)) {
            problems.add("APPLIC_51");
        }
        if (rule52Term(applicant)) {
            problems.add("APPLIC_52");
        }
        if (rule53Score(applicant)) {
            problems.add("APPLIC_53");
        }
        if (rule54Priority(applicant)) {
            problems.add("APPLIC_54");
        }
        if (rule55LimitAmount(applicant)) {
            problems.add("APPLIC_55");
        }
        if (rule56FeeAmount(applicant)) {
            problems.add("APPLIC_56");
        }
        if (rule57Amount(applicant)) {
            problems.add("APPLIC_57");
        }
        if (rule58RatePercent(applicant)) {
            problems.add("APPLIC_58");
        }
        if (rule59Attempts(applicant)) {
            problems.add("APPLIC_59");
        }
        if (rule60Term(applicant)) {
            problems.add("APPLIC_60");
        }
        if (rule61Score(applicant)) {
            problems.add("APPLIC_61");
        }
        if (rule62Priority(applicant)) {
            problems.add("APPLIC_62");
        }
        if (rule63LimitAmount(applicant)) {
            problems.add("APPLIC_63");
        }
        if (rule64FeeAmount(applicant)) {
            problems.add("APPLIC_64");
        }
        if (rule65Amount(applicant)) {
            problems.add("APPLIC_65");
        }
        if (rule66RatePercent(applicant)) {
            problems.add("APPLIC_66");
        }
        if (rule67Attempts(applicant)) {
            problems.add("APPLIC_67");
        }
        if (rule68Term(applicant)) {
            problems.add("APPLIC_68");
        }
        if (rule69Score(applicant)) {
            problems.add("APPLIC_69");
        }
        if (rule70Priority(applicant)) {
            problems.add("APPLIC_70");
        }
        if (rule71LimitAmount(applicant)) {
            problems.add("APPLIC_71");
        }
        if (rule72FeeAmount(applicant)) {
            problems.add("APPLIC_72");
        }
        if (rule73Amount(applicant)) {
            problems.add("APPLIC_73");
        }
        if (rule74RatePercent(applicant)) {
            problems.add("APPLIC_74");
        }
        if (rule75Attempts(applicant)) {
            problems.add("APPLIC_75");
        }
        if (rule76Term(applicant)) {
            problems.add("APPLIC_76");
        }
        if (rule77Score(applicant)) {
            problems.add("APPLIC_77");
        }
        if (rule78Priority(applicant)) {
            problems.add("APPLIC_78");
        }
        if (rule79LimitAmount(applicant)) {
            problems.add("APPLIC_79");
        }
        if (rule80FeeAmount(applicant)) {
            problems.add("APPLIC_80");
        }
        if (rule81Amount(applicant)) {
            problems.add("APPLIC_81");
        }
        if (rule82RatePercent(applicant)) {
            problems.add("APPLIC_82");
        }
        if (rule83Attempts(applicant)) {
            problems.add("APPLIC_83");
        }
        if (rule84Term(applicant)) {
            problems.add("APPLIC_84");
        }
        if (rule85Score(applicant)) {
            problems.add("APPLIC_85");
        }
        if (rule86Priority(applicant)) {
            problems.add("APPLIC_86");
        }
        if (rule87LimitAmount(applicant)) {
            problems.add("APPLIC_87");
        }
        if (rule88FeeAmount(applicant)) {
            problems.add("APPLIC_88");
        }
        if (rule89Amount(applicant)) {
            problems.add("APPLIC_89");
        }
        if (rule90RatePercent(applicant)) {
            problems.add("APPLIC_90");
        }
        if (rule91Attempts(applicant)) {
            problems.add("APPLIC_91");
        }
        if (rule92Term(applicant)) {
            problems.add("APPLIC_92");
        }
        if (rule93Score(applicant)) {
            problems.add("APPLIC_93");
        }
        if (rule94Priority(applicant)) {
            problems.add("APPLIC_94");
        }
        if (rule95LimitAmount(applicant)) {
            problems.add("APPLIC_95");
        }
        if (rule96FeeAmount(applicant)) {
            problems.add("APPLIC_96");
        }
        if (rule97Amount(applicant)) {
            problems.add("APPLIC_97");
        }
        return problems;
    }

    /** APPLIC_01: amount >= 5000. */
    boolean rule1Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** APPLIC_02: ratePercent > 17.1. */
    boolean rule2RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("17.1")) > 0;
    }

    /** APPLIC_03: attempts >= 10. */
    boolean rule3Attempts(Applicant applicant) {
        return applicant.getAttempts() >= 10;
    }

    /** APPLIC_04: term >= 14. */
    boolean rule4Term(Applicant applicant) {
        return applicant.getTerm() >= 14;
    }

    /** APPLIC_05: score > 24. */
    boolean rule5Score(Applicant applicant) {
        return applicant.getScore() > 24;
    }

    /** APPLIC_06: priority < 30. */
    boolean rule6Priority(Applicant applicant) {
        return applicant.getPriority() < 30;
    }

    /** APPLIC_07: limitAmount < 25000. */
    boolean rule7LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** APPLIC_08: feeAmount > 25000. */
    boolean rule8FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** APPLIC_09: amount > 250. */
    boolean rule9Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** APPLIC_10: ratePercent >= 26.86. */
    boolean rule10RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("26.86")) >= 0;
    }

    /** APPLIC_11: attempts > 33. */
    boolean rule11Attempts(Applicant applicant) {
        return applicant.getAttempts() > 33;
    }

    /** APPLIC_12: term > 22. */
    boolean rule12Term(Applicant applicant) {
        return applicant.getTerm() > 22;
    }

    /** APPLIC_13: score < 13. */
    boolean rule13Score(Applicant applicant) {
        return applicant.getScore() < 13;
    }

    /** APPLIC_14: priority > 20. */
    boolean rule14Priority(Applicant applicant) {
        return applicant.getPriority() > 20;
    }

    /** APPLIC_15: limitAmount < 25000. */
    boolean rule15LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** APPLIC_16: feeAmount >= 250. */
    boolean rule16FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** APPLIC_17: amount >= 25000. */
    boolean rule17Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** APPLIC_18: ratePercent >= 16.21. */
    boolean rule18RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("16.21")) >= 0;
    }

    /** APPLIC_19: attempts >= 3. */
    boolean rule19Attempts(Applicant applicant) {
        return applicant.getAttempts() >= 3;
    }

    /** APPLIC_20: term < 20. */
    boolean rule20Term(Applicant applicant) {
        return applicant.getTerm() < 20;
    }

    /** APPLIC_21: score > 14. */
    boolean rule21Score(Applicant applicant) {
        return applicant.getScore() > 14;
    }

    /** APPLIC_22: priority >= 19. */
    boolean rule22Priority(Applicant applicant) {
        return applicant.getPriority() >= 19;
    }

    /** APPLIC_23: limitAmount > 2500. */
    boolean rule23LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** APPLIC_24: feeAmount >= 250. */
    boolean rule24FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** APPLIC_25: amount > 1000. */
    boolean rule25Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** APPLIC_26: ratePercent > 10.64. */
    boolean rule26RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("10.64")) > 0;
    }

    /** APPLIC_27: attempts >= 33. */
    boolean rule27Attempts(Applicant applicant) {
        return applicant.getAttempts() >= 33;
    }

    /** APPLIC_28: term >= 36. */
    boolean rule28Term(Applicant applicant) {
        return applicant.getTerm() >= 36;
    }

    /** APPLIC_29: score > 28. */
    boolean rule29Score(Applicant applicant) {
        return applicant.getScore() > 28;
    }

    /** APPLIC_30: priority > 23. */
    boolean rule30Priority(Applicant applicant) {
        return applicant.getPriority() > 23;
    }

    /** APPLIC_31: limitAmount >= 500. */
    boolean rule31LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** APPLIC_32: feeAmount > 5000. */
    boolean rule32FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** APPLIC_33: amount > 500. */
    boolean rule33Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** APPLIC_34: ratePercent >= 1.16. */
    boolean rule34RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("1.16")) >= 0;
    }

    /** APPLIC_35: attempts >= 13. */
    boolean rule35Attempts(Applicant applicant) {
        return applicant.getAttempts() >= 13;
    }

    /** APPLIC_36: term < 22. */
    boolean rule36Term(Applicant applicant) {
        return applicant.getTerm() < 22;
    }

    /** APPLIC_37: score > 37. */
    boolean rule37Score(Applicant applicant) {
        return applicant.getScore() > 37;
    }

    /** APPLIC_38: priority >= 29. */
    boolean rule38Priority(Applicant applicant) {
        return applicant.getPriority() >= 29;
    }

    /** APPLIC_39: limitAmount >= 25000. */
    boolean rule39LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** APPLIC_40: feeAmount >= 10000. */
    boolean rule40FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** APPLIC_41: amount < 500. */
    boolean rule41Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** APPLIC_42: ratePercent > 20.72. */
    boolean rule42RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("20.72")) > 0;
    }

    /** APPLIC_43: attempts < 27. */
    boolean rule43Attempts(Applicant applicant) {
        return applicant.getAttempts() < 27;
    }

    /** APPLIC_44: term < 3. */
    boolean rule44Term(Applicant applicant) {
        return applicant.getTerm() < 3;
    }

    /** APPLIC_45: score > 40. */
    boolean rule45Score(Applicant applicant) {
        return applicant.getScore() > 40;
    }

    /** APPLIC_46: priority < 2. */
    boolean rule46Priority(Applicant applicant) {
        return applicant.getPriority() < 2;
    }

    /** APPLIC_47: limitAmount < 2500. */
    boolean rule47LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** APPLIC_48: feeAmount < 25000. */
    boolean rule48FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** APPLIC_49: amount > 5000. */
    boolean rule49Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** APPLIC_50: ratePercent < 13.65. */
    boolean rule50RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("13.65")) < 0;
    }

    /** APPLIC_51: attempts < 17. */
    boolean rule51Attempts(Applicant applicant) {
        return applicant.getAttempts() < 17;
    }

    /** APPLIC_52: term >= 11. */
    boolean rule52Term(Applicant applicant) {
        return applicant.getTerm() >= 11;
    }

    /** APPLIC_53: score < 11. */
    boolean rule53Score(Applicant applicant) {
        return applicant.getScore() < 11;
    }

    /** APPLIC_54: priority > 22. */
    boolean rule54Priority(Applicant applicant) {
        return applicant.getPriority() > 22;
    }

    /** APPLIC_55: limitAmount < 250. */
    boolean rule55LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** APPLIC_56: feeAmount >= 1000. */
    boolean rule56FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** APPLIC_57: amount > 10000. */
    boolean rule57Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** APPLIC_58: ratePercent > 4.23. */
    boolean rule58RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("4.23")) > 0;
    }

    /** APPLIC_59: attempts >= 23. */
    boolean rule59Attempts(Applicant applicant) {
        return applicant.getAttempts() >= 23;
    }

    /** APPLIC_60: term > 7. */
    boolean rule60Term(Applicant applicant) {
        return applicant.getTerm() > 7;
    }

    /** APPLIC_61: score < 23. */
    boolean rule61Score(Applicant applicant) {
        return applicant.getScore() < 23;
    }

    /** APPLIC_62: priority < 30. */
    boolean rule62Priority(Applicant applicant) {
        return applicant.getPriority() < 30;
    }

    /** APPLIC_63: limitAmount > 500. */
    boolean rule63LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** APPLIC_64: feeAmount > 250. */
    boolean rule64FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** APPLIC_65: amount < 250. */
    boolean rule65Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** APPLIC_66: ratePercent < 24.82. */
    boolean rule66RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("24.82")) < 0;
    }

    /** APPLIC_67: attempts >= 2. */
    boolean rule67Attempts(Applicant applicant) {
        return applicant.getAttempts() >= 2;
    }

    /** APPLIC_68: term < 4. */
    boolean rule68Term(Applicant applicant) {
        return applicant.getTerm() < 4;
    }

    /** APPLIC_69: score >= 31. */
    boolean rule69Score(Applicant applicant) {
        return applicant.getScore() >= 31;
    }

    /** APPLIC_70: priority > 29. */
    boolean rule70Priority(Applicant applicant) {
        return applicant.getPriority() > 29;
    }

    /** APPLIC_71: limitAmount < 2500. */
    boolean rule71LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** APPLIC_72: feeAmount > 5000. */
    boolean rule72FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** APPLIC_73: amount < 1000. */
    boolean rule73Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** APPLIC_74: ratePercent > 19.08. */
    boolean rule74RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("19.08")) > 0;
    }

    /** APPLIC_75: attempts < 7. */
    boolean rule75Attempts(Applicant applicant) {
        return applicant.getAttempts() < 7;
    }

    /** APPLIC_76: term >= 38. */
    boolean rule76Term(Applicant applicant) {
        return applicant.getTerm() >= 38;
    }

    /** APPLIC_77: score >= 4. */
    boolean rule77Score(Applicant applicant) {
        return applicant.getScore() >= 4;
    }

    /** APPLIC_78: priority > 16. */
    boolean rule78Priority(Applicant applicant) {
        return applicant.getPriority() > 16;
    }

    /** APPLIC_79: limitAmount < 500. */
    boolean rule79LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** APPLIC_80: feeAmount >= 5000. */
    boolean rule80FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** APPLIC_81: amount < 250. */
    boolean rule81Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** APPLIC_82: ratePercent < 17.45. */
    boolean rule82RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("17.45")) < 0;
    }

    /** APPLIC_83: attempts >= 16. */
    boolean rule83Attempts(Applicant applicant) {
        return applicant.getAttempts() >= 16;
    }

    /** APPLIC_84: term > 21. */
    boolean rule84Term(Applicant applicant) {
        return applicant.getTerm() > 21;
    }

    /** APPLIC_85: score < 40. */
    boolean rule85Score(Applicant applicant) {
        return applicant.getScore() < 40;
    }

    /** APPLIC_86: priority > 27. */
    boolean rule86Priority(Applicant applicant) {
        return applicant.getPriority() > 27;
    }

    /** APPLIC_87: limitAmount >= 500. */
    boolean rule87LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** APPLIC_88: feeAmount < 500. */
    boolean rule88FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** APPLIC_89: amount < 10000. */
    boolean rule89Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** APPLIC_90: ratePercent >= 26.24. */
    boolean rule90RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("26.24")) >= 0;
    }

    /** APPLIC_91: attempts >= 37. */
    boolean rule91Attempts(Applicant applicant) {
        return applicant.getAttempts() >= 37;
    }

    /** APPLIC_92: term >= 36. */
    boolean rule92Term(Applicant applicant) {
        return applicant.getTerm() >= 36;
    }

    /** APPLIC_93: score > 8. */
    boolean rule93Score(Applicant applicant) {
        return applicant.getScore() > 8;
    }

    /** APPLIC_94: priority > 15. */
    boolean rule94Priority(Applicant applicant) {
        return applicant.getPriority() > 15;
    }

    /** APPLIC_95: limitAmount > 1000. */
    boolean rule95LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** APPLIC_96: feeAmount > 5000. */
    boolean rule96FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** APPLIC_97: amount > 5000. */
    boolean rule97Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }
}

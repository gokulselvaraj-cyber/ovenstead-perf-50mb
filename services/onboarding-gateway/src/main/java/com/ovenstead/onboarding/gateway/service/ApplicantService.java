package com.ovenstead.onboarding.gateway.service;

import com.ovenstead.onboarding.gateway.domain.Applicant;
import com.ovenstead.onboarding.gateway.repository.ApplicantRepository;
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
        if (rule1Priority(applicant)) {
            problems.add("APPLIC_01");
        }
        if (rule2Attempts(applicant)) {
            problems.add("APPLIC_02");
        }
        if (rule3Term(applicant)) {
            problems.add("APPLIC_03");
        }
        if (rule4FeeAmount(applicant)) {
            problems.add("APPLIC_04");
        }
        if (rule5Amount(applicant)) {
            problems.add("APPLIC_05");
        }
        if (rule6Score(applicant)) {
            problems.add("APPLIC_06");
        }
        if (rule7RatePercent(applicant)) {
            problems.add("APPLIC_07");
        }
        if (rule8LimitAmount(applicant)) {
            problems.add("APPLIC_08");
        }
        if (rule9Priority(applicant)) {
            problems.add("APPLIC_09");
        }
        if (rule10Attempts(applicant)) {
            problems.add("APPLIC_10");
        }
        if (rule11Term(applicant)) {
            problems.add("APPLIC_11");
        }
        if (rule12FeeAmount(applicant)) {
            problems.add("APPLIC_12");
        }
        if (rule13Amount(applicant)) {
            problems.add("APPLIC_13");
        }
        if (rule14Score(applicant)) {
            problems.add("APPLIC_14");
        }
        if (rule15RatePercent(applicant)) {
            problems.add("APPLIC_15");
        }
        if (rule16LimitAmount(applicant)) {
            problems.add("APPLIC_16");
        }
        if (rule17Priority(applicant)) {
            problems.add("APPLIC_17");
        }
        if (rule18Attempts(applicant)) {
            problems.add("APPLIC_18");
        }
        if (rule19Term(applicant)) {
            problems.add("APPLIC_19");
        }
        if (rule20FeeAmount(applicant)) {
            problems.add("APPLIC_20");
        }
        if (rule21Amount(applicant)) {
            problems.add("APPLIC_21");
        }
        if (rule22Score(applicant)) {
            problems.add("APPLIC_22");
        }
        if (rule23RatePercent(applicant)) {
            problems.add("APPLIC_23");
        }
        if (rule24LimitAmount(applicant)) {
            problems.add("APPLIC_24");
        }
        if (rule25Priority(applicant)) {
            problems.add("APPLIC_25");
        }
        if (rule26Attempts(applicant)) {
            problems.add("APPLIC_26");
        }
        if (rule27Term(applicant)) {
            problems.add("APPLIC_27");
        }
        if (rule28FeeAmount(applicant)) {
            problems.add("APPLIC_28");
        }
        if (rule29Amount(applicant)) {
            problems.add("APPLIC_29");
        }
        if (rule30Score(applicant)) {
            problems.add("APPLIC_30");
        }
        if (rule31RatePercent(applicant)) {
            problems.add("APPLIC_31");
        }
        if (rule32LimitAmount(applicant)) {
            problems.add("APPLIC_32");
        }
        if (rule33Priority(applicant)) {
            problems.add("APPLIC_33");
        }
        if (rule34Attempts(applicant)) {
            problems.add("APPLIC_34");
        }
        if (rule35Term(applicant)) {
            problems.add("APPLIC_35");
        }
        if (rule36FeeAmount(applicant)) {
            problems.add("APPLIC_36");
        }
        if (rule37Amount(applicant)) {
            problems.add("APPLIC_37");
        }
        if (rule38Score(applicant)) {
            problems.add("APPLIC_38");
        }
        if (rule39RatePercent(applicant)) {
            problems.add("APPLIC_39");
        }
        if (rule40LimitAmount(applicant)) {
            problems.add("APPLIC_40");
        }
        if (rule41Priority(applicant)) {
            problems.add("APPLIC_41");
        }
        if (rule42Attempts(applicant)) {
            problems.add("APPLIC_42");
        }
        if (rule43Term(applicant)) {
            problems.add("APPLIC_43");
        }
        if (rule44FeeAmount(applicant)) {
            problems.add("APPLIC_44");
        }
        if (rule45Amount(applicant)) {
            problems.add("APPLIC_45");
        }
        if (rule46Score(applicant)) {
            problems.add("APPLIC_46");
        }
        if (rule47RatePercent(applicant)) {
            problems.add("APPLIC_47");
        }
        if (rule48LimitAmount(applicant)) {
            problems.add("APPLIC_48");
        }
        if (rule49Priority(applicant)) {
            problems.add("APPLIC_49");
        }
        if (rule50Attempts(applicant)) {
            problems.add("APPLIC_50");
        }
        if (rule51Term(applicant)) {
            problems.add("APPLIC_51");
        }
        if (rule52FeeAmount(applicant)) {
            problems.add("APPLIC_52");
        }
        if (rule53Amount(applicant)) {
            problems.add("APPLIC_53");
        }
        if (rule54Score(applicant)) {
            problems.add("APPLIC_54");
        }
        if (rule55RatePercent(applicant)) {
            problems.add("APPLIC_55");
        }
        if (rule56LimitAmount(applicant)) {
            problems.add("APPLIC_56");
        }
        if (rule57Priority(applicant)) {
            problems.add("APPLIC_57");
        }
        if (rule58Attempts(applicant)) {
            problems.add("APPLIC_58");
        }
        if (rule59Term(applicant)) {
            problems.add("APPLIC_59");
        }
        if (rule60FeeAmount(applicant)) {
            problems.add("APPLIC_60");
        }
        if (rule61Amount(applicant)) {
            problems.add("APPLIC_61");
        }
        if (rule62Score(applicant)) {
            problems.add("APPLIC_62");
        }
        if (rule63RatePercent(applicant)) {
            problems.add("APPLIC_63");
        }
        if (rule64LimitAmount(applicant)) {
            problems.add("APPLIC_64");
        }
        if (rule65Priority(applicant)) {
            problems.add("APPLIC_65");
        }
        if (rule66Attempts(applicant)) {
            problems.add("APPLIC_66");
        }
        if (rule67Term(applicant)) {
            problems.add("APPLIC_67");
        }
        if (rule68FeeAmount(applicant)) {
            problems.add("APPLIC_68");
        }
        if (rule69Amount(applicant)) {
            problems.add("APPLIC_69");
        }
        if (rule70Score(applicant)) {
            problems.add("APPLIC_70");
        }
        if (rule71RatePercent(applicant)) {
            problems.add("APPLIC_71");
        }
        if (rule72LimitAmount(applicant)) {
            problems.add("APPLIC_72");
        }
        if (rule73Priority(applicant)) {
            problems.add("APPLIC_73");
        }
        if (rule74Attempts(applicant)) {
            problems.add("APPLIC_74");
        }
        if (rule75Term(applicant)) {
            problems.add("APPLIC_75");
        }
        if (rule76FeeAmount(applicant)) {
            problems.add("APPLIC_76");
        }
        if (rule77Amount(applicant)) {
            problems.add("APPLIC_77");
        }
        if (rule78Score(applicant)) {
            problems.add("APPLIC_78");
        }
        if (rule79RatePercent(applicant)) {
            problems.add("APPLIC_79");
        }
        if (rule80LimitAmount(applicant)) {
            problems.add("APPLIC_80");
        }
        if (rule81Priority(applicant)) {
            problems.add("APPLIC_81");
        }
        if (rule82Attempts(applicant)) {
            problems.add("APPLIC_82");
        }
        if (rule83Term(applicant)) {
            problems.add("APPLIC_83");
        }
        if (rule84FeeAmount(applicant)) {
            problems.add("APPLIC_84");
        }
        if (rule85Amount(applicant)) {
            problems.add("APPLIC_85");
        }
        if (rule86Score(applicant)) {
            problems.add("APPLIC_86");
        }
        if (rule87RatePercent(applicant)) {
            problems.add("APPLIC_87");
        }
        if (rule88LimitAmount(applicant)) {
            problems.add("APPLIC_88");
        }
        if (rule89Priority(applicant)) {
            problems.add("APPLIC_89");
        }
        if (rule90Attempts(applicant)) {
            problems.add("APPLIC_90");
        }
        if (rule91Term(applicant)) {
            problems.add("APPLIC_91");
        }
        if (rule92FeeAmount(applicant)) {
            problems.add("APPLIC_92");
        }
        if (rule93Amount(applicant)) {
            problems.add("APPLIC_93");
        }
        if (rule94Score(applicant)) {
            problems.add("APPLIC_94");
        }
        if (rule95RatePercent(applicant)) {
            problems.add("APPLIC_95");
        }
        if (rule96LimitAmount(applicant)) {
            problems.add("APPLIC_96");
        }
        if (rule97Priority(applicant)) {
            problems.add("APPLIC_97");
        }
        if (rule98Attempts(applicant)) {
            problems.add("APPLIC_98");
        }
        return problems;
    }

    /** APPLIC_01: priority > 29. */
    boolean rule1Priority(Applicant applicant) {
        return applicant.getPriority() > 29;
    }

    /** APPLIC_02: attempts > 7. */
    boolean rule2Attempts(Applicant applicant) {
        return applicant.getAttempts() > 7;
    }

    /** APPLIC_03: term > 14. */
    boolean rule3Term(Applicant applicant) {
        return applicant.getTerm() > 14;
    }

    /** APPLIC_04: feeAmount >= 500. */
    boolean rule4FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** APPLIC_05: amount < 10000. */
    boolean rule5Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** APPLIC_06: score >= 26. */
    boolean rule6Score(Applicant applicant) {
        return applicant.getScore() >= 26;
    }

    /** APPLIC_07: ratePercent < 26.08. */
    boolean rule7RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("26.08")) < 0;
    }

    /** APPLIC_08: limitAmount >= 25000. */
    boolean rule8LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** APPLIC_09: priority >= 28. */
    boolean rule9Priority(Applicant applicant) {
        return applicant.getPriority() >= 28;
    }

    /** APPLIC_10: attempts < 28. */
    boolean rule10Attempts(Applicant applicant) {
        return applicant.getAttempts() < 28;
    }

    /** APPLIC_11: term > 30. */
    boolean rule11Term(Applicant applicant) {
        return applicant.getTerm() > 30;
    }

    /** APPLIC_12: feeAmount >= 10000. */
    boolean rule12FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** APPLIC_13: amount >= 5000. */
    boolean rule13Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** APPLIC_14: score < 33. */
    boolean rule14Score(Applicant applicant) {
        return applicant.getScore() < 33;
    }

    /** APPLIC_15: ratePercent < 10.83. */
    boolean rule15RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("10.83")) < 0;
    }

    /** APPLIC_16: limitAmount < 250. */
    boolean rule16LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** APPLIC_17: priority < 13. */
    boolean rule17Priority(Applicant applicant) {
        return applicant.getPriority() < 13;
    }

    /** APPLIC_18: attempts >= 3. */
    boolean rule18Attempts(Applicant applicant) {
        return applicant.getAttempts() >= 3;
    }

    /** APPLIC_19: term < 15. */
    boolean rule19Term(Applicant applicant) {
        return applicant.getTerm() < 15;
    }

    /** APPLIC_20: feeAmount < 500. */
    boolean rule20FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** APPLIC_21: amount > 250. */
    boolean rule21Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** APPLIC_22: score < 33. */
    boolean rule22Score(Applicant applicant) {
        return applicant.getScore() < 33;
    }

    /** APPLIC_23: ratePercent >= 21.66. */
    boolean rule23RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("21.66")) >= 0;
    }

    /** APPLIC_24: limitAmount < 1000. */
    boolean rule24LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** APPLIC_25: priority < 24. */
    boolean rule25Priority(Applicant applicant) {
        return applicant.getPriority() < 24;
    }

    /** APPLIC_26: attempts < 13. */
    boolean rule26Attempts(Applicant applicant) {
        return applicant.getAttempts() < 13;
    }

    /** APPLIC_27: term >= 2. */
    boolean rule27Term(Applicant applicant) {
        return applicant.getTerm() >= 2;
    }

    /** APPLIC_28: feeAmount < 250. */
    boolean rule28FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** APPLIC_29: amount >= 10000. */
    boolean rule29Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** APPLIC_30: score < 6. */
    boolean rule30Score(Applicant applicant) {
        return applicant.getScore() < 6;
    }

    /** APPLIC_31: ratePercent < 19.61. */
    boolean rule31RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("19.61")) < 0;
    }

    /** APPLIC_32: limitAmount >= 10000. */
    boolean rule32LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** APPLIC_33: priority >= 25. */
    boolean rule33Priority(Applicant applicant) {
        return applicant.getPriority() >= 25;
    }

    /** APPLIC_34: attempts >= 4. */
    boolean rule34Attempts(Applicant applicant) {
        return applicant.getAttempts() >= 4;
    }

    /** APPLIC_35: term > 21. */
    boolean rule35Term(Applicant applicant) {
        return applicant.getTerm() > 21;
    }

    /** APPLIC_36: feeAmount > 1000. */
    boolean rule36FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** APPLIC_37: amount >= 10000. */
    boolean rule37Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** APPLIC_38: score >= 32. */
    boolean rule38Score(Applicant applicant) {
        return applicant.getScore() >= 32;
    }

    /** APPLIC_39: ratePercent >= 6.64. */
    boolean rule39RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("6.64")) >= 0;
    }

    /** APPLIC_40: limitAmount < 25000. */
    boolean rule40LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** APPLIC_41: priority >= 15. */
    boolean rule41Priority(Applicant applicant) {
        return applicant.getPriority() >= 15;
    }

    /** APPLIC_42: attempts > 17. */
    boolean rule42Attempts(Applicant applicant) {
        return applicant.getAttempts() > 17;
    }

    /** APPLIC_43: term < 11. */
    boolean rule43Term(Applicant applicant) {
        return applicant.getTerm() < 11;
    }

    /** APPLIC_44: feeAmount >= 1000. */
    boolean rule44FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** APPLIC_45: amount >= 2500. */
    boolean rule45Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** APPLIC_46: score >= 24. */
    boolean rule46Score(Applicant applicant) {
        return applicant.getScore() >= 24;
    }

    /** APPLIC_47: ratePercent > 17.11. */
    boolean rule47RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("17.11")) > 0;
    }

    /** APPLIC_48: limitAmount < 2500. */
    boolean rule48LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** APPLIC_49: priority > 17. */
    boolean rule49Priority(Applicant applicant) {
        return applicant.getPriority() > 17;
    }

    /** APPLIC_50: attempts < 19. */
    boolean rule50Attempts(Applicant applicant) {
        return applicant.getAttempts() < 19;
    }

    /** APPLIC_51: term < 29. */
    boolean rule51Term(Applicant applicant) {
        return applicant.getTerm() < 29;
    }

    /** APPLIC_52: feeAmount < 25000. */
    boolean rule52FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** APPLIC_53: amount > 5000. */
    boolean rule53Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** APPLIC_54: score > 16. */
    boolean rule54Score(Applicant applicant) {
        return applicant.getScore() > 16;
    }

    /** APPLIC_55: ratePercent > 17.86. */
    boolean rule55RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("17.86")) > 0;
    }

    /** APPLIC_56: limitAmount > 2500. */
    boolean rule56LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** APPLIC_57: priority > 8. */
    boolean rule57Priority(Applicant applicant) {
        return applicant.getPriority() > 8;
    }

    /** APPLIC_58: attempts < 20. */
    boolean rule58Attempts(Applicant applicant) {
        return applicant.getAttempts() < 20;
    }

    /** APPLIC_59: term > 6. */
    boolean rule59Term(Applicant applicant) {
        return applicant.getTerm() > 6;
    }

    /** APPLIC_60: feeAmount >= 250. */
    boolean rule60FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** APPLIC_61: amount >= 25000. */
    boolean rule61Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** APPLIC_62: score < 12. */
    boolean rule62Score(Applicant applicant) {
        return applicant.getScore() < 12;
    }

    /** APPLIC_63: ratePercent < 8.53. */
    boolean rule63RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("8.53")) < 0;
    }

    /** APPLIC_64: limitAmount > 25000. */
    boolean rule64LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** APPLIC_65: priority < 18. */
    boolean rule65Priority(Applicant applicant) {
        return applicant.getPriority() < 18;
    }

    /** APPLIC_66: attempts > 37. */
    boolean rule66Attempts(Applicant applicant) {
        return applicant.getAttempts() > 37;
    }

    /** APPLIC_67: term > 7. */
    boolean rule67Term(Applicant applicant) {
        return applicant.getTerm() > 7;
    }

    /** APPLIC_68: feeAmount > 25000. */
    boolean rule68FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** APPLIC_69: amount < 5000. */
    boolean rule69Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** APPLIC_70: score < 18. */
    boolean rule70Score(Applicant applicant) {
        return applicant.getScore() < 18;
    }

    /** APPLIC_71: ratePercent > 24.48. */
    boolean rule71RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("24.48")) > 0;
    }

    /** APPLIC_72: limitAmount > 10000. */
    boolean rule72LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** APPLIC_73: priority >= 35. */
    boolean rule73Priority(Applicant applicant) {
        return applicant.getPriority() >= 35;
    }

    /** APPLIC_74: attempts < 6. */
    boolean rule74Attempts(Applicant applicant) {
        return applicant.getAttempts() < 6;
    }

    /** APPLIC_75: term >= 22. */
    boolean rule75Term(Applicant applicant) {
        return applicant.getTerm() >= 22;
    }

    /** APPLIC_76: feeAmount >= 500. */
    boolean rule76FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** APPLIC_77: amount < 250. */
    boolean rule77Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** APPLIC_78: score < 36. */
    boolean rule78Score(Applicant applicant) {
        return applicant.getScore() < 36;
    }

    /** APPLIC_79: ratePercent >= 20.74. */
    boolean rule79RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("20.74")) >= 0;
    }

    /** APPLIC_80: limitAmount >= 25000. */
    boolean rule80LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** APPLIC_81: priority > 30. */
    boolean rule81Priority(Applicant applicant) {
        return applicant.getPriority() > 30;
    }

    /** APPLIC_82: attempts < 9. */
    boolean rule82Attempts(Applicant applicant) {
        return applicant.getAttempts() < 9;
    }

    /** APPLIC_83: term > 22. */
    boolean rule83Term(Applicant applicant) {
        return applicant.getTerm() > 22;
    }

    /** APPLIC_84: feeAmount < 500. */
    boolean rule84FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** APPLIC_85: amount >= 10000. */
    boolean rule85Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** APPLIC_86: score > 32. */
    boolean rule86Score(Applicant applicant) {
        return applicant.getScore() > 32;
    }

    /** APPLIC_87: ratePercent > 3.53. */
    boolean rule87RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("3.53")) > 0;
    }

    /** APPLIC_88: limitAmount >= 25000. */
    boolean rule88LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** APPLIC_89: priority > 4. */
    boolean rule89Priority(Applicant applicant) {
        return applicant.getPriority() > 4;
    }

    /** APPLIC_90: attempts < 7. */
    boolean rule90Attempts(Applicant applicant) {
        return applicant.getAttempts() < 7;
    }

    /** APPLIC_91: term > 16. */
    boolean rule91Term(Applicant applicant) {
        return applicant.getTerm() > 16;
    }

    /** APPLIC_92: feeAmount >= 250. */
    boolean rule92FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** APPLIC_93: amount < 5000. */
    boolean rule93Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** APPLIC_94: score >= 15. */
    boolean rule94Score(Applicant applicant) {
        return applicant.getScore() >= 15;
    }

    /** APPLIC_95: ratePercent < 2.51. */
    boolean rule95RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("2.51")) < 0;
    }

    /** APPLIC_96: limitAmount < 2500. */
    boolean rule96LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** APPLIC_97: priority < 20. */
    boolean rule97Priority(Applicant applicant) {
        return applicant.getPriority() < 20;
    }

    /** APPLIC_98: attempts < 38. */
    boolean rule98Attempts(Applicant applicant) {
        return applicant.getAttempts() < 38;
    }
}

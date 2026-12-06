package com.ovenstead.onboarding.events4.service;

import com.ovenstead.onboarding.events4.domain.Applicant;
import com.ovenstead.onboarding.events4.repository.ApplicantRepository;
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
        if (rule1Attempts(applicant)) {
            problems.add("APPLIC_01");
        }
        if (rule2Amount(applicant)) {
            problems.add("APPLIC_02");
        }
        if (rule3Priority(applicant)) {
            problems.add("APPLIC_03");
        }
        if (rule4RatePercent(applicant)) {
            problems.add("APPLIC_04");
        }
        if (rule5LimitAmount(applicant)) {
            problems.add("APPLIC_05");
        }
        if (rule6FeeAmount(applicant)) {
            problems.add("APPLIC_06");
        }
        if (rule7Term(applicant)) {
            problems.add("APPLIC_07");
        }
        if (rule8Score(applicant)) {
            problems.add("APPLIC_08");
        }
        if (rule9Attempts(applicant)) {
            problems.add("APPLIC_09");
        }
        if (rule10Amount(applicant)) {
            problems.add("APPLIC_10");
        }
        if (rule11Priority(applicant)) {
            problems.add("APPLIC_11");
        }
        if (rule12RatePercent(applicant)) {
            problems.add("APPLIC_12");
        }
        if (rule13LimitAmount(applicant)) {
            problems.add("APPLIC_13");
        }
        if (rule14FeeAmount(applicant)) {
            problems.add("APPLIC_14");
        }
        if (rule15Term(applicant)) {
            problems.add("APPLIC_15");
        }
        if (rule16Score(applicant)) {
            problems.add("APPLIC_16");
        }
        if (rule17Attempts(applicant)) {
            problems.add("APPLIC_17");
        }
        if (rule18Amount(applicant)) {
            problems.add("APPLIC_18");
        }
        if (rule19Priority(applicant)) {
            problems.add("APPLIC_19");
        }
        if (rule20RatePercent(applicant)) {
            problems.add("APPLIC_20");
        }
        if (rule21LimitAmount(applicant)) {
            problems.add("APPLIC_21");
        }
        if (rule22FeeAmount(applicant)) {
            problems.add("APPLIC_22");
        }
        if (rule23Term(applicant)) {
            problems.add("APPLIC_23");
        }
        if (rule24Score(applicant)) {
            problems.add("APPLIC_24");
        }
        if (rule25Attempts(applicant)) {
            problems.add("APPLIC_25");
        }
        if (rule26Amount(applicant)) {
            problems.add("APPLIC_26");
        }
        if (rule27Priority(applicant)) {
            problems.add("APPLIC_27");
        }
        if (rule28RatePercent(applicant)) {
            problems.add("APPLIC_28");
        }
        if (rule29LimitAmount(applicant)) {
            problems.add("APPLIC_29");
        }
        if (rule30FeeAmount(applicant)) {
            problems.add("APPLIC_30");
        }
        if (rule31Term(applicant)) {
            problems.add("APPLIC_31");
        }
        if (rule32Score(applicant)) {
            problems.add("APPLIC_32");
        }
        if (rule33Attempts(applicant)) {
            problems.add("APPLIC_33");
        }
        if (rule34Amount(applicant)) {
            problems.add("APPLIC_34");
        }
        if (rule35Priority(applicant)) {
            problems.add("APPLIC_35");
        }
        if (rule36RatePercent(applicant)) {
            problems.add("APPLIC_36");
        }
        if (rule37LimitAmount(applicant)) {
            problems.add("APPLIC_37");
        }
        if (rule38FeeAmount(applicant)) {
            problems.add("APPLIC_38");
        }
        if (rule39Term(applicant)) {
            problems.add("APPLIC_39");
        }
        if (rule40Score(applicant)) {
            problems.add("APPLIC_40");
        }
        if (rule41Attempts(applicant)) {
            problems.add("APPLIC_41");
        }
        if (rule42Amount(applicant)) {
            problems.add("APPLIC_42");
        }
        if (rule43Priority(applicant)) {
            problems.add("APPLIC_43");
        }
        if (rule44RatePercent(applicant)) {
            problems.add("APPLIC_44");
        }
        if (rule45LimitAmount(applicant)) {
            problems.add("APPLIC_45");
        }
        if (rule46FeeAmount(applicant)) {
            problems.add("APPLIC_46");
        }
        if (rule47Term(applicant)) {
            problems.add("APPLIC_47");
        }
        if (rule48Score(applicant)) {
            problems.add("APPLIC_48");
        }
        if (rule49Attempts(applicant)) {
            problems.add("APPLIC_49");
        }
        if (rule50Amount(applicant)) {
            problems.add("APPLIC_50");
        }
        if (rule51Priority(applicant)) {
            problems.add("APPLIC_51");
        }
        if (rule52RatePercent(applicant)) {
            problems.add("APPLIC_52");
        }
        if (rule53LimitAmount(applicant)) {
            problems.add("APPLIC_53");
        }
        if (rule54FeeAmount(applicant)) {
            problems.add("APPLIC_54");
        }
        if (rule55Term(applicant)) {
            problems.add("APPLIC_55");
        }
        if (rule56Score(applicant)) {
            problems.add("APPLIC_56");
        }
        if (rule57Attempts(applicant)) {
            problems.add("APPLIC_57");
        }
        if (rule58Amount(applicant)) {
            problems.add("APPLIC_58");
        }
        if (rule59Priority(applicant)) {
            problems.add("APPLIC_59");
        }
        if (rule60RatePercent(applicant)) {
            problems.add("APPLIC_60");
        }
        if (rule61LimitAmount(applicant)) {
            problems.add("APPLIC_61");
        }
        if (rule62FeeAmount(applicant)) {
            problems.add("APPLIC_62");
        }
        if (rule63Term(applicant)) {
            problems.add("APPLIC_63");
        }
        if (rule64Score(applicant)) {
            problems.add("APPLIC_64");
        }
        if (rule65Attempts(applicant)) {
            problems.add("APPLIC_65");
        }
        if (rule66Amount(applicant)) {
            problems.add("APPLIC_66");
        }
        if (rule67Priority(applicant)) {
            problems.add("APPLIC_67");
        }
        if (rule68RatePercent(applicant)) {
            problems.add("APPLIC_68");
        }
        if (rule69LimitAmount(applicant)) {
            problems.add("APPLIC_69");
        }
        if (rule70FeeAmount(applicant)) {
            problems.add("APPLIC_70");
        }
        if (rule71Term(applicant)) {
            problems.add("APPLIC_71");
        }
        if (rule72Score(applicant)) {
            problems.add("APPLIC_72");
        }
        if (rule73Attempts(applicant)) {
            problems.add("APPLIC_73");
        }
        if (rule74Amount(applicant)) {
            problems.add("APPLIC_74");
        }
        if (rule75Priority(applicant)) {
            problems.add("APPLIC_75");
        }
        if (rule76RatePercent(applicant)) {
            problems.add("APPLIC_76");
        }
        if (rule77LimitAmount(applicant)) {
            problems.add("APPLIC_77");
        }
        if (rule78FeeAmount(applicant)) {
            problems.add("APPLIC_78");
        }
        if (rule79Term(applicant)) {
            problems.add("APPLIC_79");
        }
        if (rule80Score(applicant)) {
            problems.add("APPLIC_80");
        }
        if (rule81Attempts(applicant)) {
            problems.add("APPLIC_81");
        }
        if (rule82Amount(applicant)) {
            problems.add("APPLIC_82");
        }
        if (rule83Priority(applicant)) {
            problems.add("APPLIC_83");
        }
        if (rule84RatePercent(applicant)) {
            problems.add("APPLIC_84");
        }
        if (rule85LimitAmount(applicant)) {
            problems.add("APPLIC_85");
        }
        if (rule86FeeAmount(applicant)) {
            problems.add("APPLIC_86");
        }
        if (rule87Term(applicant)) {
            problems.add("APPLIC_87");
        }
        if (rule88Score(applicant)) {
            problems.add("APPLIC_88");
        }
        if (rule89Attempts(applicant)) {
            problems.add("APPLIC_89");
        }
        if (rule90Amount(applicant)) {
            problems.add("APPLIC_90");
        }
        if (rule91Priority(applicant)) {
            problems.add("APPLIC_91");
        }
        if (rule92RatePercent(applicant)) {
            problems.add("APPLIC_92");
        }
        if (rule93LimitAmount(applicant)) {
            problems.add("APPLIC_93");
        }
        if (rule94FeeAmount(applicant)) {
            problems.add("APPLIC_94");
        }
        if (rule95Term(applicant)) {
            problems.add("APPLIC_95");
        }
        if (rule96Score(applicant)) {
            problems.add("APPLIC_96");
        }
        if (rule97Attempts(applicant)) {
            problems.add("APPLIC_97");
        }
        return problems;
    }

    /** APPLIC_01: attempts >= 37. */
    boolean rule1Attempts(Applicant applicant) {
        return applicant.getAttempts() >= 37;
    }

    /** APPLIC_02: amount < 25000. */
    boolean rule2Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** APPLIC_03: priority >= 9. */
    boolean rule3Priority(Applicant applicant) {
        return applicant.getPriority() >= 9;
    }

    /** APPLIC_04: ratePercent > 20.66. */
    boolean rule4RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("20.66")) > 0;
    }

    /** APPLIC_05: limitAmount >= 1000. */
    boolean rule5LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** APPLIC_06: feeAmount > 10000. */
    boolean rule6FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** APPLIC_07: term > 38. */
    boolean rule7Term(Applicant applicant) {
        return applicant.getTerm() > 38;
    }

    /** APPLIC_08: score >= 24. */
    boolean rule8Score(Applicant applicant) {
        return applicant.getScore() >= 24;
    }

    /** APPLIC_09: attempts >= 22. */
    boolean rule9Attempts(Applicant applicant) {
        return applicant.getAttempts() >= 22;
    }

    /** APPLIC_10: amount > 25000. */
    boolean rule10Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** APPLIC_11: priority >= 10. */
    boolean rule11Priority(Applicant applicant) {
        return applicant.getPriority() >= 10;
    }

    /** APPLIC_12: ratePercent >= 24.05. */
    boolean rule12RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("24.05")) >= 0;
    }

    /** APPLIC_13: limitAmount >= 25000. */
    boolean rule13LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** APPLIC_14: feeAmount >= 2500. */
    boolean rule14FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** APPLIC_15: term < 25. */
    boolean rule15Term(Applicant applicant) {
        return applicant.getTerm() < 25;
    }

    /** APPLIC_16: score > 35. */
    boolean rule16Score(Applicant applicant) {
        return applicant.getScore() > 35;
    }

    /** APPLIC_17: attempts < 39. */
    boolean rule17Attempts(Applicant applicant) {
        return applicant.getAttempts() < 39;
    }

    /** APPLIC_18: amount < 25000. */
    boolean rule18Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** APPLIC_19: priority < 3. */
    boolean rule19Priority(Applicant applicant) {
        return applicant.getPriority() < 3;
    }

    /** APPLIC_20: ratePercent > 10.76. */
    boolean rule20RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("10.76")) > 0;
    }

    /** APPLIC_21: limitAmount >= 10000. */
    boolean rule21LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** APPLIC_22: feeAmount >= 10000. */
    boolean rule22FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** APPLIC_23: term > 20. */
    boolean rule23Term(Applicant applicant) {
        return applicant.getTerm() > 20;
    }

    /** APPLIC_24: score >= 37. */
    boolean rule24Score(Applicant applicant) {
        return applicant.getScore() >= 37;
    }

    /** APPLIC_25: attempts >= 19. */
    boolean rule25Attempts(Applicant applicant) {
        return applicant.getAttempts() >= 19;
    }

    /** APPLIC_26: amount < 1000. */
    boolean rule26Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** APPLIC_27: priority > 22. */
    boolean rule27Priority(Applicant applicant) {
        return applicant.getPriority() > 22;
    }

    /** APPLIC_28: ratePercent >= 11.83. */
    boolean rule28RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("11.83")) >= 0;
    }

    /** APPLIC_29: limitAmount < 2500. */
    boolean rule29LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** APPLIC_30: feeAmount > 250. */
    boolean rule30FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** APPLIC_31: term >= 29. */
    boolean rule31Term(Applicant applicant) {
        return applicant.getTerm() >= 29;
    }

    /** APPLIC_32: score >= 36. */
    boolean rule32Score(Applicant applicant) {
        return applicant.getScore() >= 36;
    }

    /** APPLIC_33: attempts > 20. */
    boolean rule33Attempts(Applicant applicant) {
        return applicant.getAttempts() > 20;
    }

    /** APPLIC_34: amount >= 250. */
    boolean rule34Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** APPLIC_35: priority < 8. */
    boolean rule35Priority(Applicant applicant) {
        return applicant.getPriority() < 8;
    }

    /** APPLIC_36: ratePercent >= 12.3. */
    boolean rule36RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("12.3")) >= 0;
    }

    /** APPLIC_37: limitAmount > 500. */
    boolean rule37LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** APPLIC_38: feeAmount > 25000. */
    boolean rule38FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** APPLIC_39: term >= 3. */
    boolean rule39Term(Applicant applicant) {
        return applicant.getTerm() >= 3;
    }

    /** APPLIC_40: score > 20. */
    boolean rule40Score(Applicant applicant) {
        return applicant.getScore() > 20;
    }

    /** APPLIC_41: attempts >= 8. */
    boolean rule41Attempts(Applicant applicant) {
        return applicant.getAttempts() >= 8;
    }

    /** APPLIC_42: amount > 1000. */
    boolean rule42Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** APPLIC_43: priority < 8. */
    boolean rule43Priority(Applicant applicant) {
        return applicant.getPriority() < 8;
    }

    /** APPLIC_44: ratePercent < 2.95. */
    boolean rule44RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("2.95")) < 0;
    }

    /** APPLIC_45: limitAmount < 10000. */
    boolean rule45LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** APPLIC_46: feeAmount >= 10000. */
    boolean rule46FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** APPLIC_47: term > 34. */
    boolean rule47Term(Applicant applicant) {
        return applicant.getTerm() > 34;
    }

    /** APPLIC_48: score > 31. */
    boolean rule48Score(Applicant applicant) {
        return applicant.getScore() > 31;
    }

    /** APPLIC_49: attempts > 36. */
    boolean rule49Attempts(Applicant applicant) {
        return applicant.getAttempts() > 36;
    }

    /** APPLIC_50: amount >= 25000. */
    boolean rule50Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** APPLIC_51: priority >= 13. */
    boolean rule51Priority(Applicant applicant) {
        return applicant.getPriority() >= 13;
    }

    /** APPLIC_52: ratePercent >= 9.85. */
    boolean rule52RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("9.85")) >= 0;
    }

    /** APPLIC_53: limitAmount > 2500. */
    boolean rule53LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** APPLIC_54: feeAmount < 2500. */
    boolean rule54FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** APPLIC_55: term >= 24. */
    boolean rule55Term(Applicant applicant) {
        return applicant.getTerm() >= 24;
    }

    /** APPLIC_56: score < 9. */
    boolean rule56Score(Applicant applicant) {
        return applicant.getScore() < 9;
    }

    /** APPLIC_57: attempts < 8. */
    boolean rule57Attempts(Applicant applicant) {
        return applicant.getAttempts() < 8;
    }

    /** APPLIC_58: amount >= 2500. */
    boolean rule58Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** APPLIC_59: priority > 13. */
    boolean rule59Priority(Applicant applicant) {
        return applicant.getPriority() > 13;
    }

    /** APPLIC_60: ratePercent >= 20.05. */
    boolean rule60RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("20.05")) >= 0;
    }

    /** APPLIC_61: limitAmount > 25000. */
    boolean rule61LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** APPLIC_62: feeAmount >= 500. */
    boolean rule62FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** APPLIC_63: term >= 28. */
    boolean rule63Term(Applicant applicant) {
        return applicant.getTerm() >= 28;
    }

    /** APPLIC_64: score >= 36. */
    boolean rule64Score(Applicant applicant) {
        return applicant.getScore() >= 36;
    }

    /** APPLIC_65: attempts < 37. */
    boolean rule65Attempts(Applicant applicant) {
        return applicant.getAttempts() < 37;
    }

    /** APPLIC_66: amount >= 500. */
    boolean rule66Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** APPLIC_67: priority < 35. */
    boolean rule67Priority(Applicant applicant) {
        return applicant.getPriority() < 35;
    }

    /** APPLIC_68: ratePercent < 6.44. */
    boolean rule68RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("6.44")) < 0;
    }

    /** APPLIC_69: limitAmount > 250. */
    boolean rule69LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** APPLIC_70: feeAmount >= 1000. */
    boolean rule70FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** APPLIC_71: term >= 17. */
    boolean rule71Term(Applicant applicant) {
        return applicant.getTerm() >= 17;
    }

    /** APPLIC_72: score > 19. */
    boolean rule72Score(Applicant applicant) {
        return applicant.getScore() > 19;
    }

    /** APPLIC_73: attempts < 20. */
    boolean rule73Attempts(Applicant applicant) {
        return applicant.getAttempts() < 20;
    }

    /** APPLIC_74: amount > 25000. */
    boolean rule74Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** APPLIC_75: priority >= 12. */
    boolean rule75Priority(Applicant applicant) {
        return applicant.getPriority() >= 12;
    }

    /** APPLIC_76: ratePercent < 19.74. */
    boolean rule76RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("19.74")) < 0;
    }

    /** APPLIC_77: limitAmount < 500. */
    boolean rule77LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** APPLIC_78: feeAmount > 500. */
    boolean rule78FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** APPLIC_79: term > 3. */
    boolean rule79Term(Applicant applicant) {
        return applicant.getTerm() > 3;
    }

    /** APPLIC_80: score > 22. */
    boolean rule80Score(Applicant applicant) {
        return applicant.getScore() > 22;
    }

    /** APPLIC_81: attempts >= 39. */
    boolean rule81Attempts(Applicant applicant) {
        return applicant.getAttempts() >= 39;
    }

    /** APPLIC_82: amount >= 250. */
    boolean rule82Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** APPLIC_83: priority >= 4. */
    boolean rule83Priority(Applicant applicant) {
        return applicant.getPriority() >= 4;
    }

    /** APPLIC_84: ratePercent >= 1.07. */
    boolean rule84RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("1.07")) >= 0;
    }

    /** APPLIC_85: limitAmount >= 25000. */
    boolean rule85LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** APPLIC_86: feeAmount >= 25000. */
    boolean rule86FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** APPLIC_87: term < 11. */
    boolean rule87Term(Applicant applicant) {
        return applicant.getTerm() < 11;
    }

    /** APPLIC_88: score > 28. */
    boolean rule88Score(Applicant applicant) {
        return applicant.getScore() > 28;
    }

    /** APPLIC_89: attempts < 6. */
    boolean rule89Attempts(Applicant applicant) {
        return applicant.getAttempts() < 6;
    }

    /** APPLIC_90: amount > 250. */
    boolean rule90Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** APPLIC_91: priority > 24. */
    boolean rule91Priority(Applicant applicant) {
        return applicant.getPriority() > 24;
    }

    /** APPLIC_92: ratePercent < 14.05. */
    boolean rule92RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("14.05")) < 0;
    }

    /** APPLIC_93: limitAmount < 5000. */
    boolean rule93LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** APPLIC_94: feeAmount > 2500. */
    boolean rule94FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** APPLIC_95: term < 32. */
    boolean rule95Term(Applicant applicant) {
        return applicant.getTerm() < 32;
    }

    /** APPLIC_96: score < 38. */
    boolean rule96Score(Applicant applicant) {
        return applicant.getScore() < 38;
    }

    /** APPLIC_97: attempts > 30. */
    boolean rule97Attempts(Applicant applicant) {
        return applicant.getAttempts() > 30;
    }
}

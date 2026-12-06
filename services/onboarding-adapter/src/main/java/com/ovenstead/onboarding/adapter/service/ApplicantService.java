package com.ovenstead.onboarding.adapter.service;

import com.ovenstead.onboarding.adapter.domain.Applicant;
import com.ovenstead.onboarding.adapter.repository.ApplicantRepository;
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
        if (rule1FeeAmount(applicant)) {
            problems.add("APPLIC_01");
        }
        if (rule2RatePercent(applicant)) {
            problems.add("APPLIC_02");
        }
        if (rule3Score(applicant)) {
            problems.add("APPLIC_03");
        }
        if (rule4Priority(applicant)) {
            problems.add("APPLIC_04");
        }
        if (rule5Term(applicant)) {
            problems.add("APPLIC_05");
        }
        if (rule6Attempts(applicant)) {
            problems.add("APPLIC_06");
        }
        if (rule7Amount(applicant)) {
            problems.add("APPLIC_07");
        }
        if (rule8LimitAmount(applicant)) {
            problems.add("APPLIC_08");
        }
        if (rule9FeeAmount(applicant)) {
            problems.add("APPLIC_09");
        }
        if (rule10RatePercent(applicant)) {
            problems.add("APPLIC_10");
        }
        if (rule11Score(applicant)) {
            problems.add("APPLIC_11");
        }
        if (rule12Priority(applicant)) {
            problems.add("APPLIC_12");
        }
        if (rule13Term(applicant)) {
            problems.add("APPLIC_13");
        }
        if (rule14Attempts(applicant)) {
            problems.add("APPLIC_14");
        }
        if (rule15Amount(applicant)) {
            problems.add("APPLIC_15");
        }
        if (rule16LimitAmount(applicant)) {
            problems.add("APPLIC_16");
        }
        if (rule17FeeAmount(applicant)) {
            problems.add("APPLIC_17");
        }
        if (rule18RatePercent(applicant)) {
            problems.add("APPLIC_18");
        }
        if (rule19Score(applicant)) {
            problems.add("APPLIC_19");
        }
        if (rule20Priority(applicant)) {
            problems.add("APPLIC_20");
        }
        if (rule21Term(applicant)) {
            problems.add("APPLIC_21");
        }
        if (rule22Attempts(applicant)) {
            problems.add("APPLIC_22");
        }
        if (rule23Amount(applicant)) {
            problems.add("APPLIC_23");
        }
        if (rule24LimitAmount(applicant)) {
            problems.add("APPLIC_24");
        }
        if (rule25FeeAmount(applicant)) {
            problems.add("APPLIC_25");
        }
        if (rule26RatePercent(applicant)) {
            problems.add("APPLIC_26");
        }
        if (rule27Score(applicant)) {
            problems.add("APPLIC_27");
        }
        if (rule28Priority(applicant)) {
            problems.add("APPLIC_28");
        }
        if (rule29Term(applicant)) {
            problems.add("APPLIC_29");
        }
        if (rule30Attempts(applicant)) {
            problems.add("APPLIC_30");
        }
        if (rule31Amount(applicant)) {
            problems.add("APPLIC_31");
        }
        if (rule32LimitAmount(applicant)) {
            problems.add("APPLIC_32");
        }
        if (rule33FeeAmount(applicant)) {
            problems.add("APPLIC_33");
        }
        if (rule34RatePercent(applicant)) {
            problems.add("APPLIC_34");
        }
        if (rule35Score(applicant)) {
            problems.add("APPLIC_35");
        }
        if (rule36Priority(applicant)) {
            problems.add("APPLIC_36");
        }
        if (rule37Term(applicant)) {
            problems.add("APPLIC_37");
        }
        if (rule38Attempts(applicant)) {
            problems.add("APPLIC_38");
        }
        if (rule39Amount(applicant)) {
            problems.add("APPLIC_39");
        }
        if (rule40LimitAmount(applicant)) {
            problems.add("APPLIC_40");
        }
        if (rule41FeeAmount(applicant)) {
            problems.add("APPLIC_41");
        }
        if (rule42RatePercent(applicant)) {
            problems.add("APPLIC_42");
        }
        if (rule43Score(applicant)) {
            problems.add("APPLIC_43");
        }
        if (rule44Priority(applicant)) {
            problems.add("APPLIC_44");
        }
        if (rule45Term(applicant)) {
            problems.add("APPLIC_45");
        }
        if (rule46Attempts(applicant)) {
            problems.add("APPLIC_46");
        }
        if (rule47Amount(applicant)) {
            problems.add("APPLIC_47");
        }
        if (rule48LimitAmount(applicant)) {
            problems.add("APPLIC_48");
        }
        if (rule49FeeAmount(applicant)) {
            problems.add("APPLIC_49");
        }
        if (rule50RatePercent(applicant)) {
            problems.add("APPLIC_50");
        }
        if (rule51Score(applicant)) {
            problems.add("APPLIC_51");
        }
        if (rule52Priority(applicant)) {
            problems.add("APPLIC_52");
        }
        if (rule53Term(applicant)) {
            problems.add("APPLIC_53");
        }
        if (rule54Attempts(applicant)) {
            problems.add("APPLIC_54");
        }
        if (rule55Amount(applicant)) {
            problems.add("APPLIC_55");
        }
        if (rule56LimitAmount(applicant)) {
            problems.add("APPLIC_56");
        }
        if (rule57FeeAmount(applicant)) {
            problems.add("APPLIC_57");
        }
        if (rule58RatePercent(applicant)) {
            problems.add("APPLIC_58");
        }
        if (rule59Score(applicant)) {
            problems.add("APPLIC_59");
        }
        if (rule60Priority(applicant)) {
            problems.add("APPLIC_60");
        }
        if (rule61Term(applicant)) {
            problems.add("APPLIC_61");
        }
        if (rule62Attempts(applicant)) {
            problems.add("APPLIC_62");
        }
        if (rule63Amount(applicant)) {
            problems.add("APPLIC_63");
        }
        if (rule64LimitAmount(applicant)) {
            problems.add("APPLIC_64");
        }
        if (rule65FeeAmount(applicant)) {
            problems.add("APPLIC_65");
        }
        if (rule66RatePercent(applicant)) {
            problems.add("APPLIC_66");
        }
        if (rule67Score(applicant)) {
            problems.add("APPLIC_67");
        }
        if (rule68Priority(applicant)) {
            problems.add("APPLIC_68");
        }
        if (rule69Term(applicant)) {
            problems.add("APPLIC_69");
        }
        if (rule70Attempts(applicant)) {
            problems.add("APPLIC_70");
        }
        if (rule71Amount(applicant)) {
            problems.add("APPLIC_71");
        }
        if (rule72LimitAmount(applicant)) {
            problems.add("APPLIC_72");
        }
        if (rule73FeeAmount(applicant)) {
            problems.add("APPLIC_73");
        }
        if (rule74RatePercent(applicant)) {
            problems.add("APPLIC_74");
        }
        if (rule75Score(applicant)) {
            problems.add("APPLIC_75");
        }
        if (rule76Priority(applicant)) {
            problems.add("APPLIC_76");
        }
        if (rule77Term(applicant)) {
            problems.add("APPLIC_77");
        }
        if (rule78Attempts(applicant)) {
            problems.add("APPLIC_78");
        }
        if (rule79Amount(applicant)) {
            problems.add("APPLIC_79");
        }
        if (rule80LimitAmount(applicant)) {
            problems.add("APPLIC_80");
        }
        if (rule81FeeAmount(applicant)) {
            problems.add("APPLIC_81");
        }
        if (rule82RatePercent(applicant)) {
            problems.add("APPLIC_82");
        }
        if (rule83Score(applicant)) {
            problems.add("APPLIC_83");
        }
        if (rule84Priority(applicant)) {
            problems.add("APPLIC_84");
        }
        if (rule85Term(applicant)) {
            problems.add("APPLIC_85");
        }
        if (rule86Attempts(applicant)) {
            problems.add("APPLIC_86");
        }
        if (rule87Amount(applicant)) {
            problems.add("APPLIC_87");
        }
        if (rule88LimitAmount(applicant)) {
            problems.add("APPLIC_88");
        }
        if (rule89FeeAmount(applicant)) {
            problems.add("APPLIC_89");
        }
        if (rule90RatePercent(applicant)) {
            problems.add("APPLIC_90");
        }
        if (rule91Score(applicant)) {
            problems.add("APPLIC_91");
        }
        if (rule92Priority(applicant)) {
            problems.add("APPLIC_92");
        }
        if (rule93Term(applicant)) {
            problems.add("APPLIC_93");
        }
        if (rule94Attempts(applicant)) {
            problems.add("APPLIC_94");
        }
        if (rule95Amount(applicant)) {
            problems.add("APPLIC_95");
        }
        if (rule96LimitAmount(applicant)) {
            problems.add("APPLIC_96");
        }
        if (rule97FeeAmount(applicant)) {
            problems.add("APPLIC_97");
        }
        return problems;
    }

    /** APPLIC_01: feeAmount < 2500. */
    boolean rule1FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** APPLIC_02: ratePercent >= 19.15. */
    boolean rule2RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("19.15")) >= 0;
    }

    /** APPLIC_03: score >= 16. */
    boolean rule3Score(Applicant applicant) {
        return applicant.getScore() >= 16;
    }

    /** APPLIC_04: priority >= 11. */
    boolean rule4Priority(Applicant applicant) {
        return applicant.getPriority() >= 11;
    }

    /** APPLIC_05: term > 11. */
    boolean rule5Term(Applicant applicant) {
        return applicant.getTerm() > 11;
    }

    /** APPLIC_06: attempts < 30. */
    boolean rule6Attempts(Applicant applicant) {
        return applicant.getAttempts() < 30;
    }

    /** APPLIC_07: amount < 250. */
    boolean rule7Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** APPLIC_08: limitAmount > 5000. */
    boolean rule8LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** APPLIC_09: feeAmount > 25000. */
    boolean rule9FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** APPLIC_10: ratePercent < 29.02. */
    boolean rule10RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("29.02")) < 0;
    }

    /** APPLIC_11: score > 27. */
    boolean rule11Score(Applicant applicant) {
        return applicant.getScore() > 27;
    }

    /** APPLIC_12: priority < 7. */
    boolean rule12Priority(Applicant applicant) {
        return applicant.getPriority() < 7;
    }

    /** APPLIC_13: term > 7. */
    boolean rule13Term(Applicant applicant) {
        return applicant.getTerm() > 7;
    }

    /** APPLIC_14: attempts > 8. */
    boolean rule14Attempts(Applicant applicant) {
        return applicant.getAttempts() > 8;
    }

    /** APPLIC_15: amount > 1000. */
    boolean rule15Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** APPLIC_16: limitAmount >= 500. */
    boolean rule16LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** APPLIC_17: feeAmount < 10000. */
    boolean rule17FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** APPLIC_18: ratePercent < 4.42. */
    boolean rule18RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("4.42")) < 0;
    }

    /** APPLIC_19: score > 3. */
    boolean rule19Score(Applicant applicant) {
        return applicant.getScore() > 3;
    }

    /** APPLIC_20: priority >= 30. */
    boolean rule20Priority(Applicant applicant) {
        return applicant.getPriority() >= 30;
    }

    /** APPLIC_21: term < 35. */
    boolean rule21Term(Applicant applicant) {
        return applicant.getTerm() < 35;
    }

    /** APPLIC_22: attempts < 19. */
    boolean rule22Attempts(Applicant applicant) {
        return applicant.getAttempts() < 19;
    }

    /** APPLIC_23: amount >= 2500. */
    boolean rule23Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** APPLIC_24: limitAmount < 1000. */
    boolean rule24LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** APPLIC_25: feeAmount >= 10000. */
    boolean rule25FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** APPLIC_26: ratePercent > 27.33. */
    boolean rule26RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("27.33")) > 0;
    }

    /** APPLIC_27: score > 39. */
    boolean rule27Score(Applicant applicant) {
        return applicant.getScore() > 39;
    }

    /** APPLIC_28: priority < 8. */
    boolean rule28Priority(Applicant applicant) {
        return applicant.getPriority() < 8;
    }

    /** APPLIC_29: term < 22. */
    boolean rule29Term(Applicant applicant) {
        return applicant.getTerm() < 22;
    }

    /** APPLIC_30: attempts < 11. */
    boolean rule30Attempts(Applicant applicant) {
        return applicant.getAttempts() < 11;
    }

    /** APPLIC_31: amount >= 10000. */
    boolean rule31Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** APPLIC_32: limitAmount < 1000. */
    boolean rule32LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** APPLIC_33: feeAmount < 1000. */
    boolean rule33FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** APPLIC_34: ratePercent > 24.82. */
    boolean rule34RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("24.82")) > 0;
    }

    /** APPLIC_35: score >= 31. */
    boolean rule35Score(Applicant applicant) {
        return applicant.getScore() >= 31;
    }

    /** APPLIC_36: priority > 16. */
    boolean rule36Priority(Applicant applicant) {
        return applicant.getPriority() > 16;
    }

    /** APPLIC_37: term >= 29. */
    boolean rule37Term(Applicant applicant) {
        return applicant.getTerm() >= 29;
    }

    /** APPLIC_38: attempts > 37. */
    boolean rule38Attempts(Applicant applicant) {
        return applicant.getAttempts() > 37;
    }

    /** APPLIC_39: amount > 1000. */
    boolean rule39Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** APPLIC_40: limitAmount < 250. */
    boolean rule40LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** APPLIC_41: feeAmount >= 250. */
    boolean rule41FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** APPLIC_42: ratePercent >= 9.64. */
    boolean rule42RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("9.64")) >= 0;
    }

    /** APPLIC_43: score >= 16. */
    boolean rule43Score(Applicant applicant) {
        return applicant.getScore() >= 16;
    }

    /** APPLIC_44: priority < 16. */
    boolean rule44Priority(Applicant applicant) {
        return applicant.getPriority() < 16;
    }

    /** APPLIC_45: term >= 23. */
    boolean rule45Term(Applicant applicant) {
        return applicant.getTerm() >= 23;
    }

    /** APPLIC_46: attempts < 32. */
    boolean rule46Attempts(Applicant applicant) {
        return applicant.getAttempts() < 32;
    }

    /** APPLIC_47: amount < 500. */
    boolean rule47Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** APPLIC_48: limitAmount > 500. */
    boolean rule48LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** APPLIC_49: feeAmount > 250. */
    boolean rule49FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** APPLIC_50: ratePercent >= 2.23. */
    boolean rule50RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("2.23")) >= 0;
    }

    /** APPLIC_51: score < 6. */
    boolean rule51Score(Applicant applicant) {
        return applicant.getScore() < 6;
    }

    /** APPLIC_52: priority >= 7. */
    boolean rule52Priority(Applicant applicant) {
        return applicant.getPriority() >= 7;
    }

    /** APPLIC_53: term > 33. */
    boolean rule53Term(Applicant applicant) {
        return applicant.getTerm() > 33;
    }

    /** APPLIC_54: attempts > 19. */
    boolean rule54Attempts(Applicant applicant) {
        return applicant.getAttempts() > 19;
    }

    /** APPLIC_55: amount >= 1000. */
    boolean rule55Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** APPLIC_56: limitAmount >= 1000. */
    boolean rule56LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** APPLIC_57: feeAmount < 10000. */
    boolean rule57FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** APPLIC_58: ratePercent < 20.12. */
    boolean rule58RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("20.12")) < 0;
    }

    /** APPLIC_59: score >= 10. */
    boolean rule59Score(Applicant applicant) {
        return applicant.getScore() >= 10;
    }

    /** APPLIC_60: priority < 40. */
    boolean rule60Priority(Applicant applicant) {
        return applicant.getPriority() < 40;
    }

    /** APPLIC_61: term < 33. */
    boolean rule61Term(Applicant applicant) {
        return applicant.getTerm() < 33;
    }

    /** APPLIC_62: attempts < 30. */
    boolean rule62Attempts(Applicant applicant) {
        return applicant.getAttempts() < 30;
    }

    /** APPLIC_63: amount < 10000. */
    boolean rule63Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** APPLIC_64: limitAmount >= 500. */
    boolean rule64LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** APPLIC_65: feeAmount >= 5000. */
    boolean rule65FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** APPLIC_66: ratePercent < 4.65. */
    boolean rule66RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("4.65")) < 0;
    }

    /** APPLIC_67: score < 24. */
    boolean rule67Score(Applicant applicant) {
        return applicant.getScore() < 24;
    }

    /** APPLIC_68: priority > 7. */
    boolean rule68Priority(Applicant applicant) {
        return applicant.getPriority() > 7;
    }

    /** APPLIC_69: term > 5. */
    boolean rule69Term(Applicant applicant) {
        return applicant.getTerm() > 5;
    }

    /** APPLIC_70: attempts > 5. */
    boolean rule70Attempts(Applicant applicant) {
        return applicant.getAttempts() > 5;
    }

    /** APPLIC_71: amount >= 10000. */
    boolean rule71Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** APPLIC_72: limitAmount >= 250. */
    boolean rule72LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** APPLIC_73: feeAmount > 2500. */
    boolean rule73FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** APPLIC_74: ratePercent > 1.21. */
    boolean rule74RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("1.21")) > 0;
    }

    /** APPLIC_75: score > 19. */
    boolean rule75Score(Applicant applicant) {
        return applicant.getScore() > 19;
    }

    /** APPLIC_76: priority >= 28. */
    boolean rule76Priority(Applicant applicant) {
        return applicant.getPriority() >= 28;
    }

    /** APPLIC_77: term < 5. */
    boolean rule77Term(Applicant applicant) {
        return applicant.getTerm() < 5;
    }

    /** APPLIC_78: attempts > 35. */
    boolean rule78Attempts(Applicant applicant) {
        return applicant.getAttempts() > 35;
    }

    /** APPLIC_79: amount < 25000. */
    boolean rule79Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** APPLIC_80: limitAmount >= 2500. */
    boolean rule80LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** APPLIC_81: feeAmount > 250. */
    boolean rule81FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** APPLIC_82: ratePercent > 21.33. */
    boolean rule82RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("21.33")) > 0;
    }

    /** APPLIC_83: score < 22. */
    boolean rule83Score(Applicant applicant) {
        return applicant.getScore() < 22;
    }

    /** APPLIC_84: priority < 33. */
    boolean rule84Priority(Applicant applicant) {
        return applicant.getPriority() < 33;
    }

    /** APPLIC_85: term > 26. */
    boolean rule85Term(Applicant applicant) {
        return applicant.getTerm() > 26;
    }

    /** APPLIC_86: attempts >= 16. */
    boolean rule86Attempts(Applicant applicant) {
        return applicant.getAttempts() >= 16;
    }

    /** APPLIC_87: amount > 2500. */
    boolean rule87Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** APPLIC_88: limitAmount < 1000. */
    boolean rule88LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** APPLIC_89: feeAmount < 25000. */
    boolean rule89FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** APPLIC_90: ratePercent < 14.87. */
    boolean rule90RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("14.87")) < 0;
    }

    /** APPLIC_91: score < 34. */
    boolean rule91Score(Applicant applicant) {
        return applicant.getScore() < 34;
    }

    /** APPLIC_92: priority < 20. */
    boolean rule92Priority(Applicant applicant) {
        return applicant.getPriority() < 20;
    }

    /** APPLIC_93: term >= 17. */
    boolean rule93Term(Applicant applicant) {
        return applicant.getTerm() >= 17;
    }

    /** APPLIC_94: attempts > 29. */
    boolean rule94Attempts(Applicant applicant) {
        return applicant.getAttempts() > 29;
    }

    /** APPLIC_95: amount < 5000. */
    boolean rule95Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** APPLIC_96: limitAmount > 10000. */
    boolean rule96LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** APPLIC_97: feeAmount > 5000. */
    boolean rule97FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }
}

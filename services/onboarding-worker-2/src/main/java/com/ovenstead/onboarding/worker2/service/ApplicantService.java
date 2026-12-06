package com.ovenstead.onboarding.worker2.service;

import com.ovenstead.onboarding.worker2.domain.Applicant;
import com.ovenstead.onboarding.worker2.repository.ApplicantRepository;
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
        if (rule1Score(applicant)) {
            problems.add("APPLIC_01");
        }
        if (rule2LimitAmount(applicant)) {
            problems.add("APPLIC_02");
        }
        if (rule3Term(applicant)) {
            problems.add("APPLIC_03");
        }
        if (rule4Attempts(applicant)) {
            problems.add("APPLIC_04");
        }
        if (rule5RatePercent(applicant)) {
            problems.add("APPLIC_05");
        }
        if (rule6Amount(applicant)) {
            problems.add("APPLIC_06");
        }
        if (rule7FeeAmount(applicant)) {
            problems.add("APPLIC_07");
        }
        if (rule8Priority(applicant)) {
            problems.add("APPLIC_08");
        }
        if (rule9Score(applicant)) {
            problems.add("APPLIC_09");
        }
        if (rule10LimitAmount(applicant)) {
            problems.add("APPLIC_10");
        }
        if (rule11Term(applicant)) {
            problems.add("APPLIC_11");
        }
        if (rule12Attempts(applicant)) {
            problems.add("APPLIC_12");
        }
        if (rule13RatePercent(applicant)) {
            problems.add("APPLIC_13");
        }
        if (rule14Amount(applicant)) {
            problems.add("APPLIC_14");
        }
        if (rule15FeeAmount(applicant)) {
            problems.add("APPLIC_15");
        }
        if (rule16Priority(applicant)) {
            problems.add("APPLIC_16");
        }
        if (rule17Score(applicant)) {
            problems.add("APPLIC_17");
        }
        if (rule18LimitAmount(applicant)) {
            problems.add("APPLIC_18");
        }
        if (rule19Term(applicant)) {
            problems.add("APPLIC_19");
        }
        if (rule20Attempts(applicant)) {
            problems.add("APPLIC_20");
        }
        if (rule21RatePercent(applicant)) {
            problems.add("APPLIC_21");
        }
        if (rule22Amount(applicant)) {
            problems.add("APPLIC_22");
        }
        if (rule23FeeAmount(applicant)) {
            problems.add("APPLIC_23");
        }
        if (rule24Priority(applicant)) {
            problems.add("APPLIC_24");
        }
        if (rule25Score(applicant)) {
            problems.add("APPLIC_25");
        }
        if (rule26LimitAmount(applicant)) {
            problems.add("APPLIC_26");
        }
        if (rule27Term(applicant)) {
            problems.add("APPLIC_27");
        }
        if (rule28Attempts(applicant)) {
            problems.add("APPLIC_28");
        }
        if (rule29RatePercent(applicant)) {
            problems.add("APPLIC_29");
        }
        if (rule30Amount(applicant)) {
            problems.add("APPLIC_30");
        }
        if (rule31FeeAmount(applicant)) {
            problems.add("APPLIC_31");
        }
        if (rule32Priority(applicant)) {
            problems.add("APPLIC_32");
        }
        if (rule33Score(applicant)) {
            problems.add("APPLIC_33");
        }
        if (rule34LimitAmount(applicant)) {
            problems.add("APPLIC_34");
        }
        if (rule35Term(applicant)) {
            problems.add("APPLIC_35");
        }
        if (rule36Attempts(applicant)) {
            problems.add("APPLIC_36");
        }
        if (rule37RatePercent(applicant)) {
            problems.add("APPLIC_37");
        }
        if (rule38Amount(applicant)) {
            problems.add("APPLIC_38");
        }
        if (rule39FeeAmount(applicant)) {
            problems.add("APPLIC_39");
        }
        if (rule40Priority(applicant)) {
            problems.add("APPLIC_40");
        }
        if (rule41Score(applicant)) {
            problems.add("APPLIC_41");
        }
        if (rule42LimitAmount(applicant)) {
            problems.add("APPLIC_42");
        }
        if (rule43Term(applicant)) {
            problems.add("APPLIC_43");
        }
        if (rule44Attempts(applicant)) {
            problems.add("APPLIC_44");
        }
        if (rule45RatePercent(applicant)) {
            problems.add("APPLIC_45");
        }
        if (rule46Amount(applicant)) {
            problems.add("APPLIC_46");
        }
        if (rule47FeeAmount(applicant)) {
            problems.add("APPLIC_47");
        }
        if (rule48Priority(applicant)) {
            problems.add("APPLIC_48");
        }
        if (rule49Score(applicant)) {
            problems.add("APPLIC_49");
        }
        if (rule50LimitAmount(applicant)) {
            problems.add("APPLIC_50");
        }
        if (rule51Term(applicant)) {
            problems.add("APPLIC_51");
        }
        if (rule52Attempts(applicant)) {
            problems.add("APPLIC_52");
        }
        if (rule53RatePercent(applicant)) {
            problems.add("APPLIC_53");
        }
        if (rule54Amount(applicant)) {
            problems.add("APPLIC_54");
        }
        if (rule55FeeAmount(applicant)) {
            problems.add("APPLIC_55");
        }
        if (rule56Priority(applicant)) {
            problems.add("APPLIC_56");
        }
        if (rule57Score(applicant)) {
            problems.add("APPLIC_57");
        }
        if (rule58LimitAmount(applicant)) {
            problems.add("APPLIC_58");
        }
        if (rule59Term(applicant)) {
            problems.add("APPLIC_59");
        }
        if (rule60Attempts(applicant)) {
            problems.add("APPLIC_60");
        }
        if (rule61RatePercent(applicant)) {
            problems.add("APPLIC_61");
        }
        if (rule62Amount(applicant)) {
            problems.add("APPLIC_62");
        }
        if (rule63FeeAmount(applicant)) {
            problems.add("APPLIC_63");
        }
        if (rule64Priority(applicant)) {
            problems.add("APPLIC_64");
        }
        if (rule65Score(applicant)) {
            problems.add("APPLIC_65");
        }
        if (rule66LimitAmount(applicant)) {
            problems.add("APPLIC_66");
        }
        if (rule67Term(applicant)) {
            problems.add("APPLIC_67");
        }
        if (rule68Attempts(applicant)) {
            problems.add("APPLIC_68");
        }
        if (rule69RatePercent(applicant)) {
            problems.add("APPLIC_69");
        }
        if (rule70Amount(applicant)) {
            problems.add("APPLIC_70");
        }
        if (rule71FeeAmount(applicant)) {
            problems.add("APPLIC_71");
        }
        if (rule72Priority(applicant)) {
            problems.add("APPLIC_72");
        }
        if (rule73Score(applicant)) {
            problems.add("APPLIC_73");
        }
        if (rule74LimitAmount(applicant)) {
            problems.add("APPLIC_74");
        }
        if (rule75Term(applicant)) {
            problems.add("APPLIC_75");
        }
        if (rule76Attempts(applicant)) {
            problems.add("APPLIC_76");
        }
        if (rule77RatePercent(applicant)) {
            problems.add("APPLIC_77");
        }
        if (rule78Amount(applicant)) {
            problems.add("APPLIC_78");
        }
        if (rule79FeeAmount(applicant)) {
            problems.add("APPLIC_79");
        }
        if (rule80Priority(applicant)) {
            problems.add("APPLIC_80");
        }
        if (rule81Score(applicant)) {
            problems.add("APPLIC_81");
        }
        if (rule82LimitAmount(applicant)) {
            problems.add("APPLIC_82");
        }
        if (rule83Term(applicant)) {
            problems.add("APPLIC_83");
        }
        if (rule84Attempts(applicant)) {
            problems.add("APPLIC_84");
        }
        if (rule85RatePercent(applicant)) {
            problems.add("APPLIC_85");
        }
        if (rule86Amount(applicant)) {
            problems.add("APPLIC_86");
        }
        if (rule87FeeAmount(applicant)) {
            problems.add("APPLIC_87");
        }
        if (rule88Priority(applicant)) {
            problems.add("APPLIC_88");
        }
        if (rule89Score(applicant)) {
            problems.add("APPLIC_89");
        }
        if (rule90LimitAmount(applicant)) {
            problems.add("APPLIC_90");
        }
        if (rule91Term(applicant)) {
            problems.add("APPLIC_91");
        }
        if (rule92Attempts(applicant)) {
            problems.add("APPLIC_92");
        }
        if (rule93RatePercent(applicant)) {
            problems.add("APPLIC_93");
        }
        if (rule94Amount(applicant)) {
            problems.add("APPLIC_94");
        }
        if (rule95FeeAmount(applicant)) {
            problems.add("APPLIC_95");
        }
        if (rule96Priority(applicant)) {
            problems.add("APPLIC_96");
        }
        if (rule97Score(applicant)) {
            problems.add("APPLIC_97");
        }
        if (rule98LimitAmount(applicant)) {
            problems.add("APPLIC_98");
        }
        return problems;
    }

    /** APPLIC_01: score > 4. */
    boolean rule1Score(Applicant applicant) {
        return applicant.getScore() > 4;
    }

    /** APPLIC_02: limitAmount > 250. */
    boolean rule2LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** APPLIC_03: term >= 9. */
    boolean rule3Term(Applicant applicant) {
        return applicant.getTerm() >= 9;
    }

    /** APPLIC_04: attempts < 28. */
    boolean rule4Attempts(Applicant applicant) {
        return applicant.getAttempts() < 28;
    }

    /** APPLIC_05: ratePercent >= 27.27. */
    boolean rule5RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("27.27")) >= 0;
    }

    /** APPLIC_06: amount < 10000. */
    boolean rule6Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** APPLIC_07: feeAmount < 1000. */
    boolean rule7FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** APPLIC_08: priority > 25. */
    boolean rule8Priority(Applicant applicant) {
        return applicant.getPriority() > 25;
    }

    /** APPLIC_09: score < 33. */
    boolean rule9Score(Applicant applicant) {
        return applicant.getScore() < 33;
    }

    /** APPLIC_10: limitAmount > 500. */
    boolean rule10LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** APPLIC_11: term > 6. */
    boolean rule11Term(Applicant applicant) {
        return applicant.getTerm() > 6;
    }

    /** APPLIC_12: attempts < 3. */
    boolean rule12Attempts(Applicant applicant) {
        return applicant.getAttempts() < 3;
    }

    /** APPLIC_13: ratePercent >= 25.49. */
    boolean rule13RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("25.49")) >= 0;
    }

    /** APPLIC_14: amount >= 10000. */
    boolean rule14Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** APPLIC_15: feeAmount > 5000. */
    boolean rule15FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** APPLIC_16: priority < 9. */
    boolean rule16Priority(Applicant applicant) {
        return applicant.getPriority() < 9;
    }

    /** APPLIC_17: score > 28. */
    boolean rule17Score(Applicant applicant) {
        return applicant.getScore() > 28;
    }

    /** APPLIC_18: limitAmount < 1000. */
    boolean rule18LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** APPLIC_19: term < 18. */
    boolean rule19Term(Applicant applicant) {
        return applicant.getTerm() < 18;
    }

    /** APPLIC_20: attempts > 13. */
    boolean rule20Attempts(Applicant applicant) {
        return applicant.getAttempts() > 13;
    }

    /** APPLIC_21: ratePercent > 22.9. */
    boolean rule21RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("22.9")) > 0;
    }

    /** APPLIC_22: amount < 10000. */
    boolean rule22Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** APPLIC_23: feeAmount < 5000. */
    boolean rule23FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** APPLIC_24: priority < 21. */
    boolean rule24Priority(Applicant applicant) {
        return applicant.getPriority() < 21;
    }

    /** APPLIC_25: score < 19. */
    boolean rule25Score(Applicant applicant) {
        return applicant.getScore() < 19;
    }

    /** APPLIC_26: limitAmount >= 250. */
    boolean rule26LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** APPLIC_27: term >= 3. */
    boolean rule27Term(Applicant applicant) {
        return applicant.getTerm() >= 3;
    }

    /** APPLIC_28: attempts >= 21. */
    boolean rule28Attempts(Applicant applicant) {
        return applicant.getAttempts() >= 21;
    }

    /** APPLIC_29: ratePercent > 28.49. */
    boolean rule29RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("28.49")) > 0;
    }

    /** APPLIC_30: amount < 2500. */
    boolean rule30Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** APPLIC_31: feeAmount < 2500. */
    boolean rule31FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** APPLIC_32: priority > 12. */
    boolean rule32Priority(Applicant applicant) {
        return applicant.getPriority() > 12;
    }

    /** APPLIC_33: score >= 31. */
    boolean rule33Score(Applicant applicant) {
        return applicant.getScore() >= 31;
    }

    /** APPLIC_34: limitAmount < 10000. */
    boolean rule34LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** APPLIC_35: term >= 38. */
    boolean rule35Term(Applicant applicant) {
        return applicant.getTerm() >= 38;
    }

    /** APPLIC_36: attempts >= 32. */
    boolean rule36Attempts(Applicant applicant) {
        return applicant.getAttempts() >= 32;
    }

    /** APPLIC_37: ratePercent < 17.26. */
    boolean rule37RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("17.26")) < 0;
    }

    /** APPLIC_38: amount > 500. */
    boolean rule38Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** APPLIC_39: feeAmount > 25000. */
    boolean rule39FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** APPLIC_40: priority < 14. */
    boolean rule40Priority(Applicant applicant) {
        return applicant.getPriority() < 14;
    }

    /** APPLIC_41: score > 13. */
    boolean rule41Score(Applicant applicant) {
        return applicant.getScore() > 13;
    }

    /** APPLIC_42: limitAmount >= 5000. */
    boolean rule42LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** APPLIC_43: term >= 6. */
    boolean rule43Term(Applicant applicant) {
        return applicant.getTerm() >= 6;
    }

    /** APPLIC_44: attempts < 27. */
    boolean rule44Attempts(Applicant applicant) {
        return applicant.getAttempts() < 27;
    }

    /** APPLIC_45: ratePercent > 7.95. */
    boolean rule45RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("7.95")) > 0;
    }

    /** APPLIC_46: amount < 10000. */
    boolean rule46Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** APPLIC_47: feeAmount >= 25000. */
    boolean rule47FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** APPLIC_48: priority < 27. */
    boolean rule48Priority(Applicant applicant) {
        return applicant.getPriority() < 27;
    }

    /** APPLIC_49: score > 12. */
    boolean rule49Score(Applicant applicant) {
        return applicant.getScore() > 12;
    }

    /** APPLIC_50: limitAmount > 2500. */
    boolean rule50LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** APPLIC_51: term > 26. */
    boolean rule51Term(Applicant applicant) {
        return applicant.getTerm() > 26;
    }

    /** APPLIC_52: attempts >= 25. */
    boolean rule52Attempts(Applicant applicant) {
        return applicant.getAttempts() >= 25;
    }

    /** APPLIC_53: ratePercent > 16.41. */
    boolean rule53RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("16.41")) > 0;
    }

    /** APPLIC_54: amount >= 25000. */
    boolean rule54Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** APPLIC_55: feeAmount > 1000. */
    boolean rule55FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** APPLIC_56: priority < 10. */
    boolean rule56Priority(Applicant applicant) {
        return applicant.getPriority() < 10;
    }

    /** APPLIC_57: score >= 3. */
    boolean rule57Score(Applicant applicant) {
        return applicant.getScore() >= 3;
    }

    /** APPLIC_58: limitAmount < 10000. */
    boolean rule58LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** APPLIC_59: term >= 2. */
    boolean rule59Term(Applicant applicant) {
        return applicant.getTerm() >= 2;
    }

    /** APPLIC_60: attempts >= 14. */
    boolean rule60Attempts(Applicant applicant) {
        return applicant.getAttempts() >= 14;
    }

    /** APPLIC_61: ratePercent > 1.64. */
    boolean rule61RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("1.64")) > 0;
    }

    /** APPLIC_62: amount < 1000. */
    boolean rule62Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** APPLIC_63: feeAmount > 1000. */
    boolean rule63FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** APPLIC_64: priority >= 20. */
    boolean rule64Priority(Applicant applicant) {
        return applicant.getPriority() >= 20;
    }

    /** APPLIC_65: score < 11. */
    boolean rule65Score(Applicant applicant) {
        return applicant.getScore() < 11;
    }

    /** APPLIC_66: limitAmount > 1000. */
    boolean rule66LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** APPLIC_67: term > 13. */
    boolean rule67Term(Applicant applicant) {
        return applicant.getTerm() > 13;
    }

    /** APPLIC_68: attempts >= 21. */
    boolean rule68Attempts(Applicant applicant) {
        return applicant.getAttempts() >= 21;
    }

    /** APPLIC_69: ratePercent < 10.51. */
    boolean rule69RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("10.51")) < 0;
    }

    /** APPLIC_70: amount > 250. */
    boolean rule70Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** APPLIC_71: feeAmount >= 10000. */
    boolean rule71FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** APPLIC_72: priority < 40. */
    boolean rule72Priority(Applicant applicant) {
        return applicant.getPriority() < 40;
    }

    /** APPLIC_73: score > 34. */
    boolean rule73Score(Applicant applicant) {
        return applicant.getScore() > 34;
    }

    /** APPLIC_74: limitAmount > 5000. */
    boolean rule74LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** APPLIC_75: term < 11. */
    boolean rule75Term(Applicant applicant) {
        return applicant.getTerm() < 11;
    }

    /** APPLIC_76: attempts > 36. */
    boolean rule76Attempts(Applicant applicant) {
        return applicant.getAttempts() > 36;
    }

    /** APPLIC_77: ratePercent > 3.26. */
    boolean rule77RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("3.26")) > 0;
    }

    /** APPLIC_78: amount >= 250. */
    boolean rule78Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** APPLIC_79: feeAmount > 5000. */
    boolean rule79FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** APPLIC_80: priority > 12. */
    boolean rule80Priority(Applicant applicant) {
        return applicant.getPriority() > 12;
    }

    /** APPLIC_81: score > 34. */
    boolean rule81Score(Applicant applicant) {
        return applicant.getScore() > 34;
    }

    /** APPLIC_82: limitAmount >= 250. */
    boolean rule82LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** APPLIC_83: term >= 3. */
    boolean rule83Term(Applicant applicant) {
        return applicant.getTerm() >= 3;
    }

    /** APPLIC_84: attempts < 8. */
    boolean rule84Attempts(Applicant applicant) {
        return applicant.getAttempts() < 8;
    }

    /** APPLIC_85: ratePercent < 25.39. */
    boolean rule85RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("25.39")) < 0;
    }

    /** APPLIC_86: amount >= 250. */
    boolean rule86Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** APPLIC_87: feeAmount > 2500. */
    boolean rule87FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** APPLIC_88: priority < 2. */
    boolean rule88Priority(Applicant applicant) {
        return applicant.getPriority() < 2;
    }

    /** APPLIC_89: score > 18. */
    boolean rule89Score(Applicant applicant) {
        return applicant.getScore() > 18;
    }

    /** APPLIC_90: limitAmount < 250. */
    boolean rule90LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** APPLIC_91: term >= 27. */
    boolean rule91Term(Applicant applicant) {
        return applicant.getTerm() >= 27;
    }

    /** APPLIC_92: attempts >= 22. */
    boolean rule92Attempts(Applicant applicant) {
        return applicant.getAttempts() >= 22;
    }

    /** APPLIC_93: ratePercent < 8.75. */
    boolean rule93RatePercent(Applicant applicant) {
        return applicant.getRatePercent() != null && applicant.getRatePercent().compareTo(new BigDecimal("8.75")) < 0;
    }

    /** APPLIC_94: amount >= 10000. */
    boolean rule94Amount(Applicant applicant) {
        return applicant.getAmount() != null && applicant.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** APPLIC_95: feeAmount >= 2500. */
    boolean rule95FeeAmount(Applicant applicant) {
        return applicant.getFeeAmount() != null && applicant.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** APPLIC_96: priority >= 22. */
    boolean rule96Priority(Applicant applicant) {
        return applicant.getPriority() >= 22;
    }

    /** APPLIC_97: score >= 26. */
    boolean rule97Score(Applicant applicant) {
        return applicant.getScore() >= 26;
    }

    /** APPLIC_98: limitAmount > 5000. */
    boolean rule98LimitAmount(Applicant applicant) {
        return applicant.getLimitAmount() != null && applicant.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }
}

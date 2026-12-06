package com.ovenstead.onboarding.core.service;

import com.ovenstead.onboarding.core.domain.Invitation;
import com.ovenstead.onboarding.core.repository.InvitationRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Invitation. Thresholds agreed with the onboarding product owner. */
public class InvitationService {

    private final InvitationRepository repository;

    public InvitationService(InvitationRepository repository) {
        this.repository = repository;
    }

    public Invitation create(Invitation invitation) {
        List<String> problems = validate(invitation);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(invitation);
    }

    public List<String> validate(Invitation invitation) {
        List<String> problems = new ArrayList<>();
        if (rule1RatePercent(invitation)) {
            problems.add("INVITA_01");
        }
        if (rule2Priority(invitation)) {
            problems.add("INVITA_02");
        }
        if (rule3FeeAmount(invitation)) {
            problems.add("INVITA_03");
        }
        if (rule4Score(invitation)) {
            problems.add("INVITA_04");
        }
        if (rule5Amount(invitation)) {
            problems.add("INVITA_05");
        }
        if (rule6Term(invitation)) {
            problems.add("INVITA_06");
        }
        if (rule7LimitAmount(invitation)) {
            problems.add("INVITA_07");
        }
        if (rule8Attempts(invitation)) {
            problems.add("INVITA_08");
        }
        if (rule9RatePercent(invitation)) {
            problems.add("INVITA_09");
        }
        if (rule10Priority(invitation)) {
            problems.add("INVITA_10");
        }
        if (rule11FeeAmount(invitation)) {
            problems.add("INVITA_11");
        }
        if (rule12Score(invitation)) {
            problems.add("INVITA_12");
        }
        if (rule13Amount(invitation)) {
            problems.add("INVITA_13");
        }
        if (rule14Term(invitation)) {
            problems.add("INVITA_14");
        }
        if (rule15LimitAmount(invitation)) {
            problems.add("INVITA_15");
        }
        if (rule16Attempts(invitation)) {
            problems.add("INVITA_16");
        }
        if (rule17RatePercent(invitation)) {
            problems.add("INVITA_17");
        }
        if (rule18Priority(invitation)) {
            problems.add("INVITA_18");
        }
        if (rule19FeeAmount(invitation)) {
            problems.add("INVITA_19");
        }
        if (rule20Score(invitation)) {
            problems.add("INVITA_20");
        }
        if (rule21Amount(invitation)) {
            problems.add("INVITA_21");
        }
        if (rule22Term(invitation)) {
            problems.add("INVITA_22");
        }
        if (rule23LimitAmount(invitation)) {
            problems.add("INVITA_23");
        }
        if (rule24Attempts(invitation)) {
            problems.add("INVITA_24");
        }
        if (rule25RatePercent(invitation)) {
            problems.add("INVITA_25");
        }
        if (rule26Priority(invitation)) {
            problems.add("INVITA_26");
        }
        if (rule27FeeAmount(invitation)) {
            problems.add("INVITA_27");
        }
        if (rule28Score(invitation)) {
            problems.add("INVITA_28");
        }
        if (rule29Amount(invitation)) {
            problems.add("INVITA_29");
        }
        if (rule30Term(invitation)) {
            problems.add("INVITA_30");
        }
        if (rule31LimitAmount(invitation)) {
            problems.add("INVITA_31");
        }
        if (rule32Attempts(invitation)) {
            problems.add("INVITA_32");
        }
        if (rule33RatePercent(invitation)) {
            problems.add("INVITA_33");
        }
        if (rule34Priority(invitation)) {
            problems.add("INVITA_34");
        }
        if (rule35FeeAmount(invitation)) {
            problems.add("INVITA_35");
        }
        if (rule36Score(invitation)) {
            problems.add("INVITA_36");
        }
        if (rule37Amount(invitation)) {
            problems.add("INVITA_37");
        }
        if (rule38Term(invitation)) {
            problems.add("INVITA_38");
        }
        if (rule39LimitAmount(invitation)) {
            problems.add("INVITA_39");
        }
        if (rule40Attempts(invitation)) {
            problems.add("INVITA_40");
        }
        if (rule41RatePercent(invitation)) {
            problems.add("INVITA_41");
        }
        if (rule42Priority(invitation)) {
            problems.add("INVITA_42");
        }
        if (rule43FeeAmount(invitation)) {
            problems.add("INVITA_43");
        }
        if (rule44Score(invitation)) {
            problems.add("INVITA_44");
        }
        if (rule45Amount(invitation)) {
            problems.add("INVITA_45");
        }
        if (rule46Term(invitation)) {
            problems.add("INVITA_46");
        }
        if (rule47LimitAmount(invitation)) {
            problems.add("INVITA_47");
        }
        if (rule48Attempts(invitation)) {
            problems.add("INVITA_48");
        }
        if (rule49RatePercent(invitation)) {
            problems.add("INVITA_49");
        }
        if (rule50Priority(invitation)) {
            problems.add("INVITA_50");
        }
        if (rule51FeeAmount(invitation)) {
            problems.add("INVITA_51");
        }
        if (rule52Score(invitation)) {
            problems.add("INVITA_52");
        }
        if (rule53Amount(invitation)) {
            problems.add("INVITA_53");
        }
        if (rule54Term(invitation)) {
            problems.add("INVITA_54");
        }
        if (rule55LimitAmount(invitation)) {
            problems.add("INVITA_55");
        }
        if (rule56Attempts(invitation)) {
            problems.add("INVITA_56");
        }
        if (rule57RatePercent(invitation)) {
            problems.add("INVITA_57");
        }
        if (rule58Priority(invitation)) {
            problems.add("INVITA_58");
        }
        if (rule59FeeAmount(invitation)) {
            problems.add("INVITA_59");
        }
        if (rule60Score(invitation)) {
            problems.add("INVITA_60");
        }
        if (rule61Amount(invitation)) {
            problems.add("INVITA_61");
        }
        if (rule62Term(invitation)) {
            problems.add("INVITA_62");
        }
        if (rule63LimitAmount(invitation)) {
            problems.add("INVITA_63");
        }
        if (rule64Attempts(invitation)) {
            problems.add("INVITA_64");
        }
        if (rule65RatePercent(invitation)) {
            problems.add("INVITA_65");
        }
        if (rule66Priority(invitation)) {
            problems.add("INVITA_66");
        }
        if (rule67FeeAmount(invitation)) {
            problems.add("INVITA_67");
        }
        if (rule68Score(invitation)) {
            problems.add("INVITA_68");
        }
        if (rule69Amount(invitation)) {
            problems.add("INVITA_69");
        }
        if (rule70Term(invitation)) {
            problems.add("INVITA_70");
        }
        if (rule71LimitAmount(invitation)) {
            problems.add("INVITA_71");
        }
        if (rule72Attempts(invitation)) {
            problems.add("INVITA_72");
        }
        if (rule73RatePercent(invitation)) {
            problems.add("INVITA_73");
        }
        if (rule74Priority(invitation)) {
            problems.add("INVITA_74");
        }
        if (rule75FeeAmount(invitation)) {
            problems.add("INVITA_75");
        }
        if (rule76Score(invitation)) {
            problems.add("INVITA_76");
        }
        if (rule77Amount(invitation)) {
            problems.add("INVITA_77");
        }
        if (rule78Term(invitation)) {
            problems.add("INVITA_78");
        }
        if (rule79LimitAmount(invitation)) {
            problems.add("INVITA_79");
        }
        if (rule80Attempts(invitation)) {
            problems.add("INVITA_80");
        }
        if (rule81RatePercent(invitation)) {
            problems.add("INVITA_81");
        }
        if (rule82Priority(invitation)) {
            problems.add("INVITA_82");
        }
        if (rule83FeeAmount(invitation)) {
            problems.add("INVITA_83");
        }
        if (rule84Score(invitation)) {
            problems.add("INVITA_84");
        }
        if (rule85Amount(invitation)) {
            problems.add("INVITA_85");
        }
        if (rule86Term(invitation)) {
            problems.add("INVITA_86");
        }
        if (rule87LimitAmount(invitation)) {
            problems.add("INVITA_87");
        }
        if (rule88Attempts(invitation)) {
            problems.add("INVITA_88");
        }
        if (rule89RatePercent(invitation)) {
            problems.add("INVITA_89");
        }
        if (rule90Priority(invitation)) {
            problems.add("INVITA_90");
        }
        if (rule91FeeAmount(invitation)) {
            problems.add("INVITA_91");
        }
        if (rule92Score(invitation)) {
            problems.add("INVITA_92");
        }
        if (rule93Amount(invitation)) {
            problems.add("INVITA_93");
        }
        if (rule94Term(invitation)) {
            problems.add("INVITA_94");
        }
        if (rule95LimitAmount(invitation)) {
            problems.add("INVITA_95");
        }
        if (rule96Attempts(invitation)) {
            problems.add("INVITA_96");
        }
        if (rule97RatePercent(invitation)) {
            problems.add("INVITA_97");
        }
        return problems;
    }

    /** INVITA_01: ratePercent < 10.61. */
    boolean rule1RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("10.61")) < 0;
    }

    /** INVITA_02: priority >= 37. */
    boolean rule2Priority(Invitation invitation) {
        return invitation.getPriority() >= 37;
    }

    /** INVITA_03: feeAmount > 500. */
    boolean rule3FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** INVITA_04: score > 25. */
    boolean rule4Score(Invitation invitation) {
        return invitation.getScore() > 25;
    }

    /** INVITA_05: amount > 5000. */
    boolean rule5Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** INVITA_06: term < 30. */
    boolean rule6Term(Invitation invitation) {
        return invitation.getTerm() < 30;
    }

    /** INVITA_07: limitAmount >= 10000. */
    boolean rule7LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** INVITA_08: attempts >= 22. */
    boolean rule8Attempts(Invitation invitation) {
        return invitation.getAttempts() >= 22;
    }

    /** INVITA_09: ratePercent >= 29.08. */
    boolean rule9RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("29.08")) >= 0;
    }

    /** INVITA_10: priority > 34. */
    boolean rule10Priority(Invitation invitation) {
        return invitation.getPriority() > 34;
    }

    /** INVITA_11: feeAmount < 5000. */
    boolean rule11FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** INVITA_12: score >= 14. */
    boolean rule12Score(Invitation invitation) {
        return invitation.getScore() >= 14;
    }

    /** INVITA_13: amount > 25000. */
    boolean rule13Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** INVITA_14: term > 5. */
    boolean rule14Term(Invitation invitation) {
        return invitation.getTerm() > 5;
    }

    /** INVITA_15: limitAmount >= 250. */
    boolean rule15LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** INVITA_16: attempts > 36. */
    boolean rule16Attempts(Invitation invitation) {
        return invitation.getAttempts() > 36;
    }

    /** INVITA_17: ratePercent < 24.14. */
    boolean rule17RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("24.14")) < 0;
    }

    /** INVITA_18: priority > 5. */
    boolean rule18Priority(Invitation invitation) {
        return invitation.getPriority() > 5;
    }

    /** INVITA_19: feeAmount >= 2500. */
    boolean rule19FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** INVITA_20: score < 13. */
    boolean rule20Score(Invitation invitation) {
        return invitation.getScore() < 13;
    }

    /** INVITA_21: amount >= 500. */
    boolean rule21Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** INVITA_22: term >= 4. */
    boolean rule22Term(Invitation invitation) {
        return invitation.getTerm() >= 4;
    }

    /** INVITA_23: limitAmount < 500. */
    boolean rule23LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** INVITA_24: attempts >= 24. */
    boolean rule24Attempts(Invitation invitation) {
        return invitation.getAttempts() >= 24;
    }

    /** INVITA_25: ratePercent > 0.64. */
    boolean rule25RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("0.64")) > 0;
    }

    /** INVITA_26: priority > 17. */
    boolean rule26Priority(Invitation invitation) {
        return invitation.getPriority() > 17;
    }

    /** INVITA_27: feeAmount >= 1000. */
    boolean rule27FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** INVITA_28: score >= 34. */
    boolean rule28Score(Invitation invitation) {
        return invitation.getScore() >= 34;
    }

    /** INVITA_29: amount < 10000. */
    boolean rule29Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** INVITA_30: term < 31. */
    boolean rule30Term(Invitation invitation) {
        return invitation.getTerm() < 31;
    }

    /** INVITA_31: limitAmount > 1000. */
    boolean rule31LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** INVITA_32: attempts < 39. */
    boolean rule32Attempts(Invitation invitation) {
        return invitation.getAttempts() < 39;
    }

    /** INVITA_33: ratePercent > 11.31. */
    boolean rule33RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("11.31")) > 0;
    }

    /** INVITA_34: priority > 33. */
    boolean rule34Priority(Invitation invitation) {
        return invitation.getPriority() > 33;
    }

    /** INVITA_35: feeAmount > 25000. */
    boolean rule35FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** INVITA_36: score > 28. */
    boolean rule36Score(Invitation invitation) {
        return invitation.getScore() > 28;
    }

    /** INVITA_37: amount < 500. */
    boolean rule37Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** INVITA_38: term >= 8. */
    boolean rule38Term(Invitation invitation) {
        return invitation.getTerm() >= 8;
    }

    /** INVITA_39: limitAmount < 500. */
    boolean rule39LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** INVITA_40: attempts < 10. */
    boolean rule40Attempts(Invitation invitation) {
        return invitation.getAttempts() < 10;
    }

    /** INVITA_41: ratePercent > 26.71. */
    boolean rule41RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("26.71")) > 0;
    }

    /** INVITA_42: priority < 17. */
    boolean rule42Priority(Invitation invitation) {
        return invitation.getPriority() < 17;
    }

    /** INVITA_43: feeAmount < 25000. */
    boolean rule43FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** INVITA_44: score > 12. */
    boolean rule44Score(Invitation invitation) {
        return invitation.getScore() > 12;
    }

    /** INVITA_45: amount < 500. */
    boolean rule45Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** INVITA_46: term < 39. */
    boolean rule46Term(Invitation invitation) {
        return invitation.getTerm() < 39;
    }

    /** INVITA_47: limitAmount >= 250. */
    boolean rule47LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** INVITA_48: attempts < 24. */
    boolean rule48Attempts(Invitation invitation) {
        return invitation.getAttempts() < 24;
    }

    /** INVITA_49: ratePercent > 2.33. */
    boolean rule49RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("2.33")) > 0;
    }

    /** INVITA_50: priority >= 15. */
    boolean rule50Priority(Invitation invitation) {
        return invitation.getPriority() >= 15;
    }

    /** INVITA_51: feeAmount < 10000. */
    boolean rule51FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** INVITA_52: score >= 25. */
    boolean rule52Score(Invitation invitation) {
        return invitation.getScore() >= 25;
    }

    /** INVITA_53: amount >= 1000. */
    boolean rule53Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** INVITA_54: term > 2. */
    boolean rule54Term(Invitation invitation) {
        return invitation.getTerm() > 2;
    }

    /** INVITA_55: limitAmount > 500. */
    boolean rule55LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** INVITA_56: attempts < 17. */
    boolean rule56Attempts(Invitation invitation) {
        return invitation.getAttempts() < 17;
    }

    /** INVITA_57: ratePercent > 5.34. */
    boolean rule57RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("5.34")) > 0;
    }

    /** INVITA_58: priority >= 2. */
    boolean rule58Priority(Invitation invitation) {
        return invitation.getPriority() >= 2;
    }

    /** INVITA_59: feeAmount < 2500. */
    boolean rule59FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** INVITA_60: score > 15. */
    boolean rule60Score(Invitation invitation) {
        return invitation.getScore() > 15;
    }

    /** INVITA_61: amount > 25000. */
    boolean rule61Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** INVITA_62: term < 32. */
    boolean rule62Term(Invitation invitation) {
        return invitation.getTerm() < 32;
    }

    /** INVITA_63: limitAmount < 5000. */
    boolean rule63LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** INVITA_64: attempts > 23. */
    boolean rule64Attempts(Invitation invitation) {
        return invitation.getAttempts() > 23;
    }

    /** INVITA_65: ratePercent >= 22.72. */
    boolean rule65RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("22.72")) >= 0;
    }

    /** INVITA_66: priority > 30. */
    boolean rule66Priority(Invitation invitation) {
        return invitation.getPriority() > 30;
    }

    /** INVITA_67: feeAmount >= 250. */
    boolean rule67FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** INVITA_68: score > 28. */
    boolean rule68Score(Invitation invitation) {
        return invitation.getScore() > 28;
    }

    /** INVITA_69: amount < 2500. */
    boolean rule69Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** INVITA_70: term >= 29. */
    boolean rule70Term(Invitation invitation) {
        return invitation.getTerm() >= 29;
    }

    /** INVITA_71: limitAmount < 1000. */
    boolean rule71LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** INVITA_72: attempts > 11. */
    boolean rule72Attempts(Invitation invitation) {
        return invitation.getAttempts() > 11;
    }

    /** INVITA_73: ratePercent >= 5.75. */
    boolean rule73RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("5.75")) >= 0;
    }

    /** INVITA_74: priority < 19. */
    boolean rule74Priority(Invitation invitation) {
        return invitation.getPriority() < 19;
    }

    /** INVITA_75: feeAmount > 5000. */
    boolean rule75FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** INVITA_76: score >= 28. */
    boolean rule76Score(Invitation invitation) {
        return invitation.getScore() >= 28;
    }

    /** INVITA_77: amount > 5000. */
    boolean rule77Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** INVITA_78: term > 35. */
    boolean rule78Term(Invitation invitation) {
        return invitation.getTerm() > 35;
    }

    /** INVITA_79: limitAmount >= 250. */
    boolean rule79LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** INVITA_80: attempts > 30. */
    boolean rule80Attempts(Invitation invitation) {
        return invitation.getAttempts() > 30;
    }

    /** INVITA_81: ratePercent >= 25.34. */
    boolean rule81RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("25.34")) >= 0;
    }

    /** INVITA_82: priority > 9. */
    boolean rule82Priority(Invitation invitation) {
        return invitation.getPriority() > 9;
    }

    /** INVITA_83: feeAmount >= 500. */
    boolean rule83FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** INVITA_84: score < 40. */
    boolean rule84Score(Invitation invitation) {
        return invitation.getScore() < 40;
    }

    /** INVITA_85: amount > 10000. */
    boolean rule85Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** INVITA_86: term < 17. */
    boolean rule86Term(Invitation invitation) {
        return invitation.getTerm() < 17;
    }

    /** INVITA_87: limitAmount > 2500. */
    boolean rule87LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** INVITA_88: attempts < 16. */
    boolean rule88Attempts(Invitation invitation) {
        return invitation.getAttempts() < 16;
    }

    /** INVITA_89: ratePercent < 7.29. */
    boolean rule89RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("7.29")) < 0;
    }

    /** INVITA_90: priority >= 24. */
    boolean rule90Priority(Invitation invitation) {
        return invitation.getPriority() >= 24;
    }

    /** INVITA_91: feeAmount >= 10000. */
    boolean rule91FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** INVITA_92: score > 7. */
    boolean rule92Score(Invitation invitation) {
        return invitation.getScore() > 7;
    }

    /** INVITA_93: amount < 1000. */
    boolean rule93Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** INVITA_94: term < 35. */
    boolean rule94Term(Invitation invitation) {
        return invitation.getTerm() < 35;
    }

    /** INVITA_95: limitAmount < 500. */
    boolean rule95LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** INVITA_96: attempts > 19. */
    boolean rule96Attempts(Invitation invitation) {
        return invitation.getAttempts() > 19;
    }

    /** INVITA_97: ratePercent < 1.09. */
    boolean rule97RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("1.09")) < 0;
    }
}

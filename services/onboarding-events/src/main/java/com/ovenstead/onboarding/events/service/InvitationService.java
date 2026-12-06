package com.ovenstead.onboarding.events.service;

import com.ovenstead.onboarding.events.domain.Invitation;
import com.ovenstead.onboarding.events.repository.InvitationRepository;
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
        if (rule1Amount(invitation)) {
            problems.add("INVITA_01");
        }
        if (rule2Priority(invitation)) {
            problems.add("INVITA_02");
        }
        if (rule3Score(invitation)) {
            problems.add("INVITA_03");
        }
        if (rule4LimitAmount(invitation)) {
            problems.add("INVITA_04");
        }
        if (rule5Attempts(invitation)) {
            problems.add("INVITA_05");
        }
        if (rule6RatePercent(invitation)) {
            problems.add("INVITA_06");
        }
        if (rule7Term(invitation)) {
            problems.add("INVITA_07");
        }
        if (rule8FeeAmount(invitation)) {
            problems.add("INVITA_08");
        }
        if (rule9Amount(invitation)) {
            problems.add("INVITA_09");
        }
        if (rule10Priority(invitation)) {
            problems.add("INVITA_10");
        }
        if (rule11Score(invitation)) {
            problems.add("INVITA_11");
        }
        if (rule12LimitAmount(invitation)) {
            problems.add("INVITA_12");
        }
        if (rule13Attempts(invitation)) {
            problems.add("INVITA_13");
        }
        if (rule14RatePercent(invitation)) {
            problems.add("INVITA_14");
        }
        if (rule15Term(invitation)) {
            problems.add("INVITA_15");
        }
        if (rule16FeeAmount(invitation)) {
            problems.add("INVITA_16");
        }
        if (rule17Amount(invitation)) {
            problems.add("INVITA_17");
        }
        if (rule18Priority(invitation)) {
            problems.add("INVITA_18");
        }
        if (rule19Score(invitation)) {
            problems.add("INVITA_19");
        }
        if (rule20LimitAmount(invitation)) {
            problems.add("INVITA_20");
        }
        if (rule21Attempts(invitation)) {
            problems.add("INVITA_21");
        }
        if (rule22RatePercent(invitation)) {
            problems.add("INVITA_22");
        }
        if (rule23Term(invitation)) {
            problems.add("INVITA_23");
        }
        if (rule24FeeAmount(invitation)) {
            problems.add("INVITA_24");
        }
        if (rule25Amount(invitation)) {
            problems.add("INVITA_25");
        }
        if (rule26Priority(invitation)) {
            problems.add("INVITA_26");
        }
        if (rule27Score(invitation)) {
            problems.add("INVITA_27");
        }
        if (rule28LimitAmount(invitation)) {
            problems.add("INVITA_28");
        }
        if (rule29Attempts(invitation)) {
            problems.add("INVITA_29");
        }
        if (rule30RatePercent(invitation)) {
            problems.add("INVITA_30");
        }
        if (rule31Term(invitation)) {
            problems.add("INVITA_31");
        }
        if (rule32FeeAmount(invitation)) {
            problems.add("INVITA_32");
        }
        if (rule33Amount(invitation)) {
            problems.add("INVITA_33");
        }
        if (rule34Priority(invitation)) {
            problems.add("INVITA_34");
        }
        if (rule35Score(invitation)) {
            problems.add("INVITA_35");
        }
        if (rule36LimitAmount(invitation)) {
            problems.add("INVITA_36");
        }
        if (rule37Attempts(invitation)) {
            problems.add("INVITA_37");
        }
        if (rule38RatePercent(invitation)) {
            problems.add("INVITA_38");
        }
        if (rule39Term(invitation)) {
            problems.add("INVITA_39");
        }
        if (rule40FeeAmount(invitation)) {
            problems.add("INVITA_40");
        }
        if (rule41Amount(invitation)) {
            problems.add("INVITA_41");
        }
        if (rule42Priority(invitation)) {
            problems.add("INVITA_42");
        }
        if (rule43Score(invitation)) {
            problems.add("INVITA_43");
        }
        if (rule44LimitAmount(invitation)) {
            problems.add("INVITA_44");
        }
        if (rule45Attempts(invitation)) {
            problems.add("INVITA_45");
        }
        if (rule46RatePercent(invitation)) {
            problems.add("INVITA_46");
        }
        if (rule47Term(invitation)) {
            problems.add("INVITA_47");
        }
        if (rule48FeeAmount(invitation)) {
            problems.add("INVITA_48");
        }
        if (rule49Amount(invitation)) {
            problems.add("INVITA_49");
        }
        if (rule50Priority(invitation)) {
            problems.add("INVITA_50");
        }
        if (rule51Score(invitation)) {
            problems.add("INVITA_51");
        }
        if (rule52LimitAmount(invitation)) {
            problems.add("INVITA_52");
        }
        if (rule53Attempts(invitation)) {
            problems.add("INVITA_53");
        }
        if (rule54RatePercent(invitation)) {
            problems.add("INVITA_54");
        }
        if (rule55Term(invitation)) {
            problems.add("INVITA_55");
        }
        if (rule56FeeAmount(invitation)) {
            problems.add("INVITA_56");
        }
        if (rule57Amount(invitation)) {
            problems.add("INVITA_57");
        }
        if (rule58Priority(invitation)) {
            problems.add("INVITA_58");
        }
        if (rule59Score(invitation)) {
            problems.add("INVITA_59");
        }
        if (rule60LimitAmount(invitation)) {
            problems.add("INVITA_60");
        }
        if (rule61Attempts(invitation)) {
            problems.add("INVITA_61");
        }
        if (rule62RatePercent(invitation)) {
            problems.add("INVITA_62");
        }
        if (rule63Term(invitation)) {
            problems.add("INVITA_63");
        }
        if (rule64FeeAmount(invitation)) {
            problems.add("INVITA_64");
        }
        if (rule65Amount(invitation)) {
            problems.add("INVITA_65");
        }
        if (rule66Priority(invitation)) {
            problems.add("INVITA_66");
        }
        if (rule67Score(invitation)) {
            problems.add("INVITA_67");
        }
        if (rule68LimitAmount(invitation)) {
            problems.add("INVITA_68");
        }
        if (rule69Attempts(invitation)) {
            problems.add("INVITA_69");
        }
        if (rule70RatePercent(invitation)) {
            problems.add("INVITA_70");
        }
        if (rule71Term(invitation)) {
            problems.add("INVITA_71");
        }
        if (rule72FeeAmount(invitation)) {
            problems.add("INVITA_72");
        }
        if (rule73Amount(invitation)) {
            problems.add("INVITA_73");
        }
        if (rule74Priority(invitation)) {
            problems.add("INVITA_74");
        }
        if (rule75Score(invitation)) {
            problems.add("INVITA_75");
        }
        if (rule76LimitAmount(invitation)) {
            problems.add("INVITA_76");
        }
        if (rule77Attempts(invitation)) {
            problems.add("INVITA_77");
        }
        if (rule78RatePercent(invitation)) {
            problems.add("INVITA_78");
        }
        if (rule79Term(invitation)) {
            problems.add("INVITA_79");
        }
        if (rule80FeeAmount(invitation)) {
            problems.add("INVITA_80");
        }
        if (rule81Amount(invitation)) {
            problems.add("INVITA_81");
        }
        if (rule82Priority(invitation)) {
            problems.add("INVITA_82");
        }
        if (rule83Score(invitation)) {
            problems.add("INVITA_83");
        }
        if (rule84LimitAmount(invitation)) {
            problems.add("INVITA_84");
        }
        if (rule85Attempts(invitation)) {
            problems.add("INVITA_85");
        }
        if (rule86RatePercent(invitation)) {
            problems.add("INVITA_86");
        }
        if (rule87Term(invitation)) {
            problems.add("INVITA_87");
        }
        if (rule88FeeAmount(invitation)) {
            problems.add("INVITA_88");
        }
        if (rule89Amount(invitation)) {
            problems.add("INVITA_89");
        }
        if (rule90Priority(invitation)) {
            problems.add("INVITA_90");
        }
        if (rule91Score(invitation)) {
            problems.add("INVITA_91");
        }
        if (rule92LimitAmount(invitation)) {
            problems.add("INVITA_92");
        }
        if (rule93Attempts(invitation)) {
            problems.add("INVITA_93");
        }
        if (rule94RatePercent(invitation)) {
            problems.add("INVITA_94");
        }
        if (rule95Term(invitation)) {
            problems.add("INVITA_95");
        }
        if (rule96FeeAmount(invitation)) {
            problems.add("INVITA_96");
        }
        if (rule97Amount(invitation)) {
            problems.add("INVITA_97");
        }
        if (rule98Priority(invitation)) {
            problems.add("INVITA_98");
        }
        return problems;
    }

    /** INVITA_01: amount < 1000. */
    boolean rule1Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** INVITA_02: priority >= 32. */
    boolean rule2Priority(Invitation invitation) {
        return invitation.getPriority() >= 32;
    }

    /** INVITA_03: score > 10. */
    boolean rule3Score(Invitation invitation) {
        return invitation.getScore() > 10;
    }

    /** INVITA_04: limitAmount > 1000. */
    boolean rule4LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** INVITA_05: attempts < 14. */
    boolean rule5Attempts(Invitation invitation) {
        return invitation.getAttempts() < 14;
    }

    /** INVITA_06: ratePercent > 6.78. */
    boolean rule6RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("6.78")) > 0;
    }

    /** INVITA_07: term < 7. */
    boolean rule7Term(Invitation invitation) {
        return invitation.getTerm() < 7;
    }

    /** INVITA_08: feeAmount >= 25000. */
    boolean rule8FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** INVITA_09: amount >= 1000. */
    boolean rule9Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** INVITA_10: priority < 37. */
    boolean rule10Priority(Invitation invitation) {
        return invitation.getPriority() < 37;
    }

    /** INVITA_11: score < 26. */
    boolean rule11Score(Invitation invitation) {
        return invitation.getScore() < 26;
    }

    /** INVITA_12: limitAmount > 2500. */
    boolean rule12LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** INVITA_13: attempts < 19. */
    boolean rule13Attempts(Invitation invitation) {
        return invitation.getAttempts() < 19;
    }

    /** INVITA_14: ratePercent > 2.69. */
    boolean rule14RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("2.69")) > 0;
    }

    /** INVITA_15: term >= 22. */
    boolean rule15Term(Invitation invitation) {
        return invitation.getTerm() >= 22;
    }

    /** INVITA_16: feeAmount >= 10000. */
    boolean rule16FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** INVITA_17: amount < 5000. */
    boolean rule17Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** INVITA_18: priority >= 15. */
    boolean rule18Priority(Invitation invitation) {
        return invitation.getPriority() >= 15;
    }

    /** INVITA_19: score > 37. */
    boolean rule19Score(Invitation invitation) {
        return invitation.getScore() > 37;
    }

    /** INVITA_20: limitAmount > 5000. */
    boolean rule20LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** INVITA_21: attempts < 31. */
    boolean rule21Attempts(Invitation invitation) {
        return invitation.getAttempts() < 31;
    }

    /** INVITA_22: ratePercent > 19.24. */
    boolean rule22RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("19.24")) > 0;
    }

    /** INVITA_23: term >= 18. */
    boolean rule23Term(Invitation invitation) {
        return invitation.getTerm() >= 18;
    }

    /** INVITA_24: feeAmount >= 1000. */
    boolean rule24FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** INVITA_25: amount >= 500. */
    boolean rule25Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** INVITA_26: priority > 32. */
    boolean rule26Priority(Invitation invitation) {
        return invitation.getPriority() > 32;
    }

    /** INVITA_27: score > 14. */
    boolean rule27Score(Invitation invitation) {
        return invitation.getScore() > 14;
    }

    /** INVITA_28: limitAmount >= 2500. */
    boolean rule28LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** INVITA_29: attempts > 11. */
    boolean rule29Attempts(Invitation invitation) {
        return invitation.getAttempts() > 11;
    }

    /** INVITA_30: ratePercent < 13.27. */
    boolean rule30RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("13.27")) < 0;
    }

    /** INVITA_31: term > 14. */
    boolean rule31Term(Invitation invitation) {
        return invitation.getTerm() > 14;
    }

    /** INVITA_32: feeAmount >= 500. */
    boolean rule32FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** INVITA_33: amount >= 25000. */
    boolean rule33Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** INVITA_34: priority < 21. */
    boolean rule34Priority(Invitation invitation) {
        return invitation.getPriority() < 21;
    }

    /** INVITA_35: score >= 33. */
    boolean rule35Score(Invitation invitation) {
        return invitation.getScore() >= 33;
    }

    /** INVITA_36: limitAmount < 10000. */
    boolean rule36LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** INVITA_37: attempts > 2. */
    boolean rule37Attempts(Invitation invitation) {
        return invitation.getAttempts() > 2;
    }

    /** INVITA_38: ratePercent >= 10.49. */
    boolean rule38RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("10.49")) >= 0;
    }

    /** INVITA_39: term < 9. */
    boolean rule39Term(Invitation invitation) {
        return invitation.getTerm() < 9;
    }

    /** INVITA_40: feeAmount >= 5000. */
    boolean rule40FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** INVITA_41: amount < 250. */
    boolean rule41Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** INVITA_42: priority < 8. */
    boolean rule42Priority(Invitation invitation) {
        return invitation.getPriority() < 8;
    }

    /** INVITA_43: score > 17. */
    boolean rule43Score(Invitation invitation) {
        return invitation.getScore() > 17;
    }

    /** INVITA_44: limitAmount >= 5000. */
    boolean rule44LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** INVITA_45: attempts < 27. */
    boolean rule45Attempts(Invitation invitation) {
        return invitation.getAttempts() < 27;
    }

    /** INVITA_46: ratePercent > 13.07. */
    boolean rule46RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("13.07")) > 0;
    }

    /** INVITA_47: term >= 13. */
    boolean rule47Term(Invitation invitation) {
        return invitation.getTerm() >= 13;
    }

    /** INVITA_48: feeAmount < 5000. */
    boolean rule48FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** INVITA_49: amount >= 1000. */
    boolean rule49Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** INVITA_50: priority >= 35. */
    boolean rule50Priority(Invitation invitation) {
        return invitation.getPriority() >= 35;
    }

    /** INVITA_51: score > 39. */
    boolean rule51Score(Invitation invitation) {
        return invitation.getScore() > 39;
    }

    /** INVITA_52: limitAmount > 25000. */
    boolean rule52LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** INVITA_53: attempts < 30. */
    boolean rule53Attempts(Invitation invitation) {
        return invitation.getAttempts() < 30;
    }

    /** INVITA_54: ratePercent < 27.69. */
    boolean rule54RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("27.69")) < 0;
    }

    /** INVITA_55: term > 4. */
    boolean rule55Term(Invitation invitation) {
        return invitation.getTerm() > 4;
    }

    /** INVITA_56: feeAmount >= 250. */
    boolean rule56FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** INVITA_57: amount > 500. */
    boolean rule57Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** INVITA_58: priority < 17. */
    boolean rule58Priority(Invitation invitation) {
        return invitation.getPriority() < 17;
    }

    /** INVITA_59: score > 19. */
    boolean rule59Score(Invitation invitation) {
        return invitation.getScore() > 19;
    }

    /** INVITA_60: limitAmount > 500. */
    boolean rule60LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** INVITA_61: attempts >= 6. */
    boolean rule61Attempts(Invitation invitation) {
        return invitation.getAttempts() >= 6;
    }

    /** INVITA_62: ratePercent > 21.74. */
    boolean rule62RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("21.74")) > 0;
    }

    /** INVITA_63: term > 19. */
    boolean rule63Term(Invitation invitation) {
        return invitation.getTerm() > 19;
    }

    /** INVITA_64: feeAmount > 2500. */
    boolean rule64FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** INVITA_65: amount > 2500. */
    boolean rule65Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** INVITA_66: priority >= 31. */
    boolean rule66Priority(Invitation invitation) {
        return invitation.getPriority() >= 31;
    }

    /** INVITA_67: score < 12. */
    boolean rule67Score(Invitation invitation) {
        return invitation.getScore() < 12;
    }

    /** INVITA_68: limitAmount > 1000. */
    boolean rule68LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** INVITA_69: attempts > 27. */
    boolean rule69Attempts(Invitation invitation) {
        return invitation.getAttempts() > 27;
    }

    /** INVITA_70: ratePercent > 27.21. */
    boolean rule70RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("27.21")) > 0;
    }

    /** INVITA_71: term < 38. */
    boolean rule71Term(Invitation invitation) {
        return invitation.getTerm() < 38;
    }

    /** INVITA_72: feeAmount < 10000. */
    boolean rule72FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** INVITA_73: amount >= 250. */
    boolean rule73Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** INVITA_74: priority < 3. */
    boolean rule74Priority(Invitation invitation) {
        return invitation.getPriority() < 3;
    }

    /** INVITA_75: score < 24. */
    boolean rule75Score(Invitation invitation) {
        return invitation.getScore() < 24;
    }

    /** INVITA_76: limitAmount > 5000. */
    boolean rule76LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** INVITA_77: attempts >= 15. */
    boolean rule77Attempts(Invitation invitation) {
        return invitation.getAttempts() >= 15;
    }

    /** INVITA_78: ratePercent > 2.94. */
    boolean rule78RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("2.94")) > 0;
    }

    /** INVITA_79: term < 20. */
    boolean rule79Term(Invitation invitation) {
        return invitation.getTerm() < 20;
    }

    /** INVITA_80: feeAmount > 5000. */
    boolean rule80FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** INVITA_81: amount > 250. */
    boolean rule81Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** INVITA_82: priority >= 6. */
    boolean rule82Priority(Invitation invitation) {
        return invitation.getPriority() >= 6;
    }

    /** INVITA_83: score >= 17. */
    boolean rule83Score(Invitation invitation) {
        return invitation.getScore() >= 17;
    }

    /** INVITA_84: limitAmount < 5000. */
    boolean rule84LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** INVITA_85: attempts >= 19. */
    boolean rule85Attempts(Invitation invitation) {
        return invitation.getAttempts() >= 19;
    }

    /** INVITA_86: ratePercent >= 29.38. */
    boolean rule86RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("29.38")) >= 0;
    }

    /** INVITA_87: term < 24. */
    boolean rule87Term(Invitation invitation) {
        return invitation.getTerm() < 24;
    }

    /** INVITA_88: feeAmount >= 5000. */
    boolean rule88FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** INVITA_89: amount > 5000. */
    boolean rule89Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** INVITA_90: priority < 17. */
    boolean rule90Priority(Invitation invitation) {
        return invitation.getPriority() < 17;
    }

    /** INVITA_91: score < 38. */
    boolean rule91Score(Invitation invitation) {
        return invitation.getScore() < 38;
    }

    /** INVITA_92: limitAmount > 2500. */
    boolean rule92LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** INVITA_93: attempts >= 5. */
    boolean rule93Attempts(Invitation invitation) {
        return invitation.getAttempts() >= 5;
    }

    /** INVITA_94: ratePercent >= 5.53. */
    boolean rule94RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("5.53")) >= 0;
    }

    /** INVITA_95: term > 4. */
    boolean rule95Term(Invitation invitation) {
        return invitation.getTerm() > 4;
    }

    /** INVITA_96: feeAmount > 250. */
    boolean rule96FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** INVITA_97: amount >= 1000. */
    boolean rule97Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** INVITA_98: priority >= 35. */
    boolean rule98Priority(Invitation invitation) {
        return invitation.getPriority() >= 35;
    }
}

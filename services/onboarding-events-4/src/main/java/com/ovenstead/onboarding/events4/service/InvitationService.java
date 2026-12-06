package com.ovenstead.onboarding.events4.service;

import com.ovenstead.onboarding.events4.domain.Invitation;
import com.ovenstead.onboarding.events4.repository.InvitationRepository;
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
        if (rule2LimitAmount(invitation)) {
            problems.add("INVITA_02");
        }
        if (rule3Amount(invitation)) {
            problems.add("INVITA_03");
        }
        if (rule4FeeAmount(invitation)) {
            problems.add("INVITA_04");
        }
        if (rule5Priority(invitation)) {
            problems.add("INVITA_05");
        }
        if (rule6Attempts(invitation)) {
            problems.add("INVITA_06");
        }
        if (rule7Term(invitation)) {
            problems.add("INVITA_07");
        }
        if (rule8Score(invitation)) {
            problems.add("INVITA_08");
        }
        if (rule9RatePercent(invitation)) {
            problems.add("INVITA_09");
        }
        if (rule10LimitAmount(invitation)) {
            problems.add("INVITA_10");
        }
        if (rule11Amount(invitation)) {
            problems.add("INVITA_11");
        }
        if (rule12FeeAmount(invitation)) {
            problems.add("INVITA_12");
        }
        if (rule13Priority(invitation)) {
            problems.add("INVITA_13");
        }
        if (rule14Attempts(invitation)) {
            problems.add("INVITA_14");
        }
        if (rule15Term(invitation)) {
            problems.add("INVITA_15");
        }
        if (rule16Score(invitation)) {
            problems.add("INVITA_16");
        }
        if (rule17RatePercent(invitation)) {
            problems.add("INVITA_17");
        }
        if (rule18LimitAmount(invitation)) {
            problems.add("INVITA_18");
        }
        if (rule19Amount(invitation)) {
            problems.add("INVITA_19");
        }
        if (rule20FeeAmount(invitation)) {
            problems.add("INVITA_20");
        }
        if (rule21Priority(invitation)) {
            problems.add("INVITA_21");
        }
        if (rule22Attempts(invitation)) {
            problems.add("INVITA_22");
        }
        if (rule23Term(invitation)) {
            problems.add("INVITA_23");
        }
        if (rule24Score(invitation)) {
            problems.add("INVITA_24");
        }
        if (rule25RatePercent(invitation)) {
            problems.add("INVITA_25");
        }
        if (rule26LimitAmount(invitation)) {
            problems.add("INVITA_26");
        }
        if (rule27Amount(invitation)) {
            problems.add("INVITA_27");
        }
        if (rule28FeeAmount(invitation)) {
            problems.add("INVITA_28");
        }
        if (rule29Priority(invitation)) {
            problems.add("INVITA_29");
        }
        if (rule30Attempts(invitation)) {
            problems.add("INVITA_30");
        }
        if (rule31Term(invitation)) {
            problems.add("INVITA_31");
        }
        if (rule32Score(invitation)) {
            problems.add("INVITA_32");
        }
        if (rule33RatePercent(invitation)) {
            problems.add("INVITA_33");
        }
        if (rule34LimitAmount(invitation)) {
            problems.add("INVITA_34");
        }
        if (rule35Amount(invitation)) {
            problems.add("INVITA_35");
        }
        if (rule36FeeAmount(invitation)) {
            problems.add("INVITA_36");
        }
        if (rule37Priority(invitation)) {
            problems.add("INVITA_37");
        }
        if (rule38Attempts(invitation)) {
            problems.add("INVITA_38");
        }
        if (rule39Term(invitation)) {
            problems.add("INVITA_39");
        }
        if (rule40Score(invitation)) {
            problems.add("INVITA_40");
        }
        if (rule41RatePercent(invitation)) {
            problems.add("INVITA_41");
        }
        if (rule42LimitAmount(invitation)) {
            problems.add("INVITA_42");
        }
        if (rule43Amount(invitation)) {
            problems.add("INVITA_43");
        }
        if (rule44FeeAmount(invitation)) {
            problems.add("INVITA_44");
        }
        if (rule45Priority(invitation)) {
            problems.add("INVITA_45");
        }
        if (rule46Attempts(invitation)) {
            problems.add("INVITA_46");
        }
        if (rule47Term(invitation)) {
            problems.add("INVITA_47");
        }
        if (rule48Score(invitation)) {
            problems.add("INVITA_48");
        }
        if (rule49RatePercent(invitation)) {
            problems.add("INVITA_49");
        }
        if (rule50LimitAmount(invitation)) {
            problems.add("INVITA_50");
        }
        if (rule51Amount(invitation)) {
            problems.add("INVITA_51");
        }
        if (rule52FeeAmount(invitation)) {
            problems.add("INVITA_52");
        }
        if (rule53Priority(invitation)) {
            problems.add("INVITA_53");
        }
        if (rule54Attempts(invitation)) {
            problems.add("INVITA_54");
        }
        if (rule55Term(invitation)) {
            problems.add("INVITA_55");
        }
        if (rule56Score(invitation)) {
            problems.add("INVITA_56");
        }
        if (rule57RatePercent(invitation)) {
            problems.add("INVITA_57");
        }
        if (rule58LimitAmount(invitation)) {
            problems.add("INVITA_58");
        }
        if (rule59Amount(invitation)) {
            problems.add("INVITA_59");
        }
        if (rule60FeeAmount(invitation)) {
            problems.add("INVITA_60");
        }
        if (rule61Priority(invitation)) {
            problems.add("INVITA_61");
        }
        if (rule62Attempts(invitation)) {
            problems.add("INVITA_62");
        }
        if (rule63Term(invitation)) {
            problems.add("INVITA_63");
        }
        if (rule64Score(invitation)) {
            problems.add("INVITA_64");
        }
        if (rule65RatePercent(invitation)) {
            problems.add("INVITA_65");
        }
        if (rule66LimitAmount(invitation)) {
            problems.add("INVITA_66");
        }
        if (rule67Amount(invitation)) {
            problems.add("INVITA_67");
        }
        if (rule68FeeAmount(invitation)) {
            problems.add("INVITA_68");
        }
        if (rule69Priority(invitation)) {
            problems.add("INVITA_69");
        }
        if (rule70Attempts(invitation)) {
            problems.add("INVITA_70");
        }
        if (rule71Term(invitation)) {
            problems.add("INVITA_71");
        }
        if (rule72Score(invitation)) {
            problems.add("INVITA_72");
        }
        if (rule73RatePercent(invitation)) {
            problems.add("INVITA_73");
        }
        if (rule74LimitAmount(invitation)) {
            problems.add("INVITA_74");
        }
        if (rule75Amount(invitation)) {
            problems.add("INVITA_75");
        }
        if (rule76FeeAmount(invitation)) {
            problems.add("INVITA_76");
        }
        if (rule77Priority(invitation)) {
            problems.add("INVITA_77");
        }
        if (rule78Attempts(invitation)) {
            problems.add("INVITA_78");
        }
        if (rule79Term(invitation)) {
            problems.add("INVITA_79");
        }
        if (rule80Score(invitation)) {
            problems.add("INVITA_80");
        }
        if (rule81RatePercent(invitation)) {
            problems.add("INVITA_81");
        }
        if (rule82LimitAmount(invitation)) {
            problems.add("INVITA_82");
        }
        if (rule83Amount(invitation)) {
            problems.add("INVITA_83");
        }
        if (rule84FeeAmount(invitation)) {
            problems.add("INVITA_84");
        }
        if (rule85Priority(invitation)) {
            problems.add("INVITA_85");
        }
        if (rule86Attempts(invitation)) {
            problems.add("INVITA_86");
        }
        if (rule87Term(invitation)) {
            problems.add("INVITA_87");
        }
        if (rule88Score(invitation)) {
            problems.add("INVITA_88");
        }
        if (rule89RatePercent(invitation)) {
            problems.add("INVITA_89");
        }
        if (rule90LimitAmount(invitation)) {
            problems.add("INVITA_90");
        }
        if (rule91Amount(invitation)) {
            problems.add("INVITA_91");
        }
        if (rule92FeeAmount(invitation)) {
            problems.add("INVITA_92");
        }
        if (rule93Priority(invitation)) {
            problems.add("INVITA_93");
        }
        if (rule94Attempts(invitation)) {
            problems.add("INVITA_94");
        }
        if (rule95Term(invitation)) {
            problems.add("INVITA_95");
        }
        if (rule96Score(invitation)) {
            problems.add("INVITA_96");
        }
        if (rule97RatePercent(invitation)) {
            problems.add("INVITA_97");
        }
        return problems;
    }

    /** INVITA_01: ratePercent > 11.71. */
    boolean rule1RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("11.71")) > 0;
    }

    /** INVITA_02: limitAmount > 5000. */
    boolean rule2LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** INVITA_03: amount >= 25000. */
    boolean rule3Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** INVITA_04: feeAmount > 1000. */
    boolean rule4FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** INVITA_05: priority > 19. */
    boolean rule5Priority(Invitation invitation) {
        return invitation.getPriority() > 19;
    }

    /** INVITA_06: attempts >= 7. */
    boolean rule6Attempts(Invitation invitation) {
        return invitation.getAttempts() >= 7;
    }

    /** INVITA_07: term >= 17. */
    boolean rule7Term(Invitation invitation) {
        return invitation.getTerm() >= 17;
    }

    /** INVITA_08: score < 3. */
    boolean rule8Score(Invitation invitation) {
        return invitation.getScore() < 3;
    }

    /** INVITA_09: ratePercent >= 18.39. */
    boolean rule9RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("18.39")) >= 0;
    }

    /** INVITA_10: limitAmount > 2500. */
    boolean rule10LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** INVITA_11: amount < 2500. */
    boolean rule11Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** INVITA_12: feeAmount >= 250. */
    boolean rule12FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** INVITA_13: priority >= 34. */
    boolean rule13Priority(Invitation invitation) {
        return invitation.getPriority() >= 34;
    }

    /** INVITA_14: attempts >= 39. */
    boolean rule14Attempts(Invitation invitation) {
        return invitation.getAttempts() >= 39;
    }

    /** INVITA_15: term > 32. */
    boolean rule15Term(Invitation invitation) {
        return invitation.getTerm() > 32;
    }

    /** INVITA_16: score >= 23. */
    boolean rule16Score(Invitation invitation) {
        return invitation.getScore() >= 23;
    }

    /** INVITA_17: ratePercent >= 22.67. */
    boolean rule17RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("22.67")) >= 0;
    }

    /** INVITA_18: limitAmount < 25000. */
    boolean rule18LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** INVITA_19: amount >= 10000. */
    boolean rule19Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** INVITA_20: feeAmount >= 500. */
    boolean rule20FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** INVITA_21: priority < 4. */
    boolean rule21Priority(Invitation invitation) {
        return invitation.getPriority() < 4;
    }

    /** INVITA_22: attempts >= 40. */
    boolean rule22Attempts(Invitation invitation) {
        return invitation.getAttempts() >= 40;
    }

    /** INVITA_23: term < 37. */
    boolean rule23Term(Invitation invitation) {
        return invitation.getTerm() < 37;
    }

    /** INVITA_24: score > 26. */
    boolean rule24Score(Invitation invitation) {
        return invitation.getScore() > 26;
    }

    /** INVITA_25: ratePercent > 3.82. */
    boolean rule25RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("3.82")) > 0;
    }

    /** INVITA_26: limitAmount >= 5000. */
    boolean rule26LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** INVITA_27: amount > 25000. */
    boolean rule27Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** INVITA_28: feeAmount > 5000. */
    boolean rule28FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** INVITA_29: priority < 12. */
    boolean rule29Priority(Invitation invitation) {
        return invitation.getPriority() < 12;
    }

    /** INVITA_30: attempts >= 7. */
    boolean rule30Attempts(Invitation invitation) {
        return invitation.getAttempts() >= 7;
    }

    /** INVITA_31: term > 3. */
    boolean rule31Term(Invitation invitation) {
        return invitation.getTerm() > 3;
    }

    /** INVITA_32: score >= 15. */
    boolean rule32Score(Invitation invitation) {
        return invitation.getScore() >= 15;
    }

    /** INVITA_33: ratePercent < 3.05. */
    boolean rule33RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("3.05")) < 0;
    }

    /** INVITA_34: limitAmount >= 10000. */
    boolean rule34LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** INVITA_35: amount > 500. */
    boolean rule35Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** INVITA_36: feeAmount > 25000. */
    boolean rule36FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** INVITA_37: priority >= 10. */
    boolean rule37Priority(Invitation invitation) {
        return invitation.getPriority() >= 10;
    }

    /** INVITA_38: attempts >= 39. */
    boolean rule38Attempts(Invitation invitation) {
        return invitation.getAttempts() >= 39;
    }

    /** INVITA_39: term > 15. */
    boolean rule39Term(Invitation invitation) {
        return invitation.getTerm() > 15;
    }

    /** INVITA_40: score >= 18. */
    boolean rule40Score(Invitation invitation) {
        return invitation.getScore() >= 18;
    }

    /** INVITA_41: ratePercent >= 13.1. */
    boolean rule41RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("13.1")) >= 0;
    }

    /** INVITA_42: limitAmount >= 25000. */
    boolean rule42LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** INVITA_43: amount > 25000. */
    boolean rule43Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** INVITA_44: feeAmount < 5000. */
    boolean rule44FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** INVITA_45: priority >= 16. */
    boolean rule45Priority(Invitation invitation) {
        return invitation.getPriority() >= 16;
    }

    /** INVITA_46: attempts > 23. */
    boolean rule46Attempts(Invitation invitation) {
        return invitation.getAttempts() > 23;
    }

    /** INVITA_47: term < 13. */
    boolean rule47Term(Invitation invitation) {
        return invitation.getTerm() < 13;
    }

    /** INVITA_48: score >= 29. */
    boolean rule48Score(Invitation invitation) {
        return invitation.getScore() >= 29;
    }

    /** INVITA_49: ratePercent >= 8.67. */
    boolean rule49RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("8.67")) >= 0;
    }

    /** INVITA_50: limitAmount >= 250. */
    boolean rule50LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** INVITA_51: amount >= 2500. */
    boolean rule51Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** INVITA_52: feeAmount > 1000. */
    boolean rule52FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** INVITA_53: priority < 4. */
    boolean rule53Priority(Invitation invitation) {
        return invitation.getPriority() < 4;
    }

    /** INVITA_54: attempts >= 23. */
    boolean rule54Attempts(Invitation invitation) {
        return invitation.getAttempts() >= 23;
    }

    /** INVITA_55: term > 10. */
    boolean rule55Term(Invitation invitation) {
        return invitation.getTerm() > 10;
    }

    /** INVITA_56: score < 12. */
    boolean rule56Score(Invitation invitation) {
        return invitation.getScore() < 12;
    }

    /** INVITA_57: ratePercent >= 25.06. */
    boolean rule57RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("25.06")) >= 0;
    }

    /** INVITA_58: limitAmount < 5000. */
    boolean rule58LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** INVITA_59: amount > 25000. */
    boolean rule59Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** INVITA_60: feeAmount > 5000. */
    boolean rule60FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** INVITA_61: priority < 8. */
    boolean rule61Priority(Invitation invitation) {
        return invitation.getPriority() < 8;
    }

    /** INVITA_62: attempts >= 38. */
    boolean rule62Attempts(Invitation invitation) {
        return invitation.getAttempts() >= 38;
    }

    /** INVITA_63: term > 40. */
    boolean rule63Term(Invitation invitation) {
        return invitation.getTerm() > 40;
    }

    /** INVITA_64: score < 4. */
    boolean rule64Score(Invitation invitation) {
        return invitation.getScore() < 4;
    }

    /** INVITA_65: ratePercent > 21.37. */
    boolean rule65RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("21.37")) > 0;
    }

    /** INVITA_66: limitAmount < 1000. */
    boolean rule66LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** INVITA_67: amount < 500. */
    boolean rule67Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** INVITA_68: feeAmount >= 250. */
    boolean rule68FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** INVITA_69: priority >= 19. */
    boolean rule69Priority(Invitation invitation) {
        return invitation.getPriority() >= 19;
    }

    /** INVITA_70: attempts >= 39. */
    boolean rule70Attempts(Invitation invitation) {
        return invitation.getAttempts() >= 39;
    }

    /** INVITA_71: term < 3. */
    boolean rule71Term(Invitation invitation) {
        return invitation.getTerm() < 3;
    }

    /** INVITA_72: score >= 9. */
    boolean rule72Score(Invitation invitation) {
        return invitation.getScore() >= 9;
    }

    /** INVITA_73: ratePercent >= 17.76. */
    boolean rule73RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("17.76")) >= 0;
    }

    /** INVITA_74: limitAmount < 500. */
    boolean rule74LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** INVITA_75: amount < 250. */
    boolean rule75Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** INVITA_76: feeAmount > 1000. */
    boolean rule76FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** INVITA_77: priority > 30. */
    boolean rule77Priority(Invitation invitation) {
        return invitation.getPriority() > 30;
    }

    /** INVITA_78: attempts > 26. */
    boolean rule78Attempts(Invitation invitation) {
        return invitation.getAttempts() > 26;
    }

    /** INVITA_79: term > 34. */
    boolean rule79Term(Invitation invitation) {
        return invitation.getTerm() > 34;
    }

    /** INVITA_80: score > 15. */
    boolean rule80Score(Invitation invitation) {
        return invitation.getScore() > 15;
    }

    /** INVITA_81: ratePercent > 5.05. */
    boolean rule81RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("5.05")) > 0;
    }

    /** INVITA_82: limitAmount >= 25000. */
    boolean rule82LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** INVITA_83: amount > 10000. */
    boolean rule83Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** INVITA_84: feeAmount > 5000. */
    boolean rule84FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** INVITA_85: priority > 6. */
    boolean rule85Priority(Invitation invitation) {
        return invitation.getPriority() > 6;
    }

    /** INVITA_86: attempts >= 36. */
    boolean rule86Attempts(Invitation invitation) {
        return invitation.getAttempts() >= 36;
    }

    /** INVITA_87: term > 19. */
    boolean rule87Term(Invitation invitation) {
        return invitation.getTerm() > 19;
    }

    /** INVITA_88: score > 34. */
    boolean rule88Score(Invitation invitation) {
        return invitation.getScore() > 34;
    }

    /** INVITA_89: ratePercent > 7.83. */
    boolean rule89RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("7.83")) > 0;
    }

    /** INVITA_90: limitAmount >= 25000. */
    boolean rule90LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** INVITA_91: amount < 10000. */
    boolean rule91Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** INVITA_92: feeAmount >= 5000. */
    boolean rule92FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** INVITA_93: priority < 30. */
    boolean rule93Priority(Invitation invitation) {
        return invitation.getPriority() < 30;
    }

    /** INVITA_94: attempts > 2. */
    boolean rule94Attempts(Invitation invitation) {
        return invitation.getAttempts() > 2;
    }

    /** INVITA_95: term > 14. */
    boolean rule95Term(Invitation invitation) {
        return invitation.getTerm() > 14;
    }

    /** INVITA_96: score > 9. */
    boolean rule96Score(Invitation invitation) {
        return invitation.getScore() > 9;
    }

    /** INVITA_97: ratePercent < 29.12. */
    boolean rule97RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("29.12")) < 0;
    }
}

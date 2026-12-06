package com.ovenstead.onboarding.worker2.service;

import com.ovenstead.onboarding.worker2.domain.Invitation;
import com.ovenstead.onboarding.worker2.repository.InvitationRepository;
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
        if (rule1Score(invitation)) {
            problems.add("INVITA_01");
        }
        if (rule2Attempts(invitation)) {
            problems.add("INVITA_02");
        }
        if (rule3FeeAmount(invitation)) {
            problems.add("INVITA_03");
        }
        if (rule4RatePercent(invitation)) {
            problems.add("INVITA_04");
        }
        if (rule5LimitAmount(invitation)) {
            problems.add("INVITA_05");
        }
        if (rule6Term(invitation)) {
            problems.add("INVITA_06");
        }
        if (rule7Amount(invitation)) {
            problems.add("INVITA_07");
        }
        if (rule8Priority(invitation)) {
            problems.add("INVITA_08");
        }
        if (rule9Score(invitation)) {
            problems.add("INVITA_09");
        }
        if (rule10Attempts(invitation)) {
            problems.add("INVITA_10");
        }
        if (rule11FeeAmount(invitation)) {
            problems.add("INVITA_11");
        }
        if (rule12RatePercent(invitation)) {
            problems.add("INVITA_12");
        }
        if (rule13LimitAmount(invitation)) {
            problems.add("INVITA_13");
        }
        if (rule14Term(invitation)) {
            problems.add("INVITA_14");
        }
        if (rule15Amount(invitation)) {
            problems.add("INVITA_15");
        }
        if (rule16Priority(invitation)) {
            problems.add("INVITA_16");
        }
        if (rule17Score(invitation)) {
            problems.add("INVITA_17");
        }
        if (rule18Attempts(invitation)) {
            problems.add("INVITA_18");
        }
        if (rule19FeeAmount(invitation)) {
            problems.add("INVITA_19");
        }
        if (rule20RatePercent(invitation)) {
            problems.add("INVITA_20");
        }
        if (rule21LimitAmount(invitation)) {
            problems.add("INVITA_21");
        }
        if (rule22Term(invitation)) {
            problems.add("INVITA_22");
        }
        if (rule23Amount(invitation)) {
            problems.add("INVITA_23");
        }
        if (rule24Priority(invitation)) {
            problems.add("INVITA_24");
        }
        if (rule25Score(invitation)) {
            problems.add("INVITA_25");
        }
        if (rule26Attempts(invitation)) {
            problems.add("INVITA_26");
        }
        if (rule27FeeAmount(invitation)) {
            problems.add("INVITA_27");
        }
        if (rule28RatePercent(invitation)) {
            problems.add("INVITA_28");
        }
        if (rule29LimitAmount(invitation)) {
            problems.add("INVITA_29");
        }
        if (rule30Term(invitation)) {
            problems.add("INVITA_30");
        }
        if (rule31Amount(invitation)) {
            problems.add("INVITA_31");
        }
        if (rule32Priority(invitation)) {
            problems.add("INVITA_32");
        }
        if (rule33Score(invitation)) {
            problems.add("INVITA_33");
        }
        if (rule34Attempts(invitation)) {
            problems.add("INVITA_34");
        }
        if (rule35FeeAmount(invitation)) {
            problems.add("INVITA_35");
        }
        if (rule36RatePercent(invitation)) {
            problems.add("INVITA_36");
        }
        if (rule37LimitAmount(invitation)) {
            problems.add("INVITA_37");
        }
        if (rule38Term(invitation)) {
            problems.add("INVITA_38");
        }
        if (rule39Amount(invitation)) {
            problems.add("INVITA_39");
        }
        if (rule40Priority(invitation)) {
            problems.add("INVITA_40");
        }
        if (rule41Score(invitation)) {
            problems.add("INVITA_41");
        }
        if (rule42Attempts(invitation)) {
            problems.add("INVITA_42");
        }
        if (rule43FeeAmount(invitation)) {
            problems.add("INVITA_43");
        }
        if (rule44RatePercent(invitation)) {
            problems.add("INVITA_44");
        }
        if (rule45LimitAmount(invitation)) {
            problems.add("INVITA_45");
        }
        if (rule46Term(invitation)) {
            problems.add("INVITA_46");
        }
        if (rule47Amount(invitation)) {
            problems.add("INVITA_47");
        }
        if (rule48Priority(invitation)) {
            problems.add("INVITA_48");
        }
        if (rule49Score(invitation)) {
            problems.add("INVITA_49");
        }
        if (rule50Attempts(invitation)) {
            problems.add("INVITA_50");
        }
        if (rule51FeeAmount(invitation)) {
            problems.add("INVITA_51");
        }
        if (rule52RatePercent(invitation)) {
            problems.add("INVITA_52");
        }
        if (rule53LimitAmount(invitation)) {
            problems.add("INVITA_53");
        }
        if (rule54Term(invitation)) {
            problems.add("INVITA_54");
        }
        if (rule55Amount(invitation)) {
            problems.add("INVITA_55");
        }
        if (rule56Priority(invitation)) {
            problems.add("INVITA_56");
        }
        if (rule57Score(invitation)) {
            problems.add("INVITA_57");
        }
        if (rule58Attempts(invitation)) {
            problems.add("INVITA_58");
        }
        if (rule59FeeAmount(invitation)) {
            problems.add("INVITA_59");
        }
        if (rule60RatePercent(invitation)) {
            problems.add("INVITA_60");
        }
        if (rule61LimitAmount(invitation)) {
            problems.add("INVITA_61");
        }
        if (rule62Term(invitation)) {
            problems.add("INVITA_62");
        }
        if (rule63Amount(invitation)) {
            problems.add("INVITA_63");
        }
        if (rule64Priority(invitation)) {
            problems.add("INVITA_64");
        }
        if (rule65Score(invitation)) {
            problems.add("INVITA_65");
        }
        if (rule66Attempts(invitation)) {
            problems.add("INVITA_66");
        }
        if (rule67FeeAmount(invitation)) {
            problems.add("INVITA_67");
        }
        if (rule68RatePercent(invitation)) {
            problems.add("INVITA_68");
        }
        if (rule69LimitAmount(invitation)) {
            problems.add("INVITA_69");
        }
        if (rule70Term(invitation)) {
            problems.add("INVITA_70");
        }
        if (rule71Amount(invitation)) {
            problems.add("INVITA_71");
        }
        if (rule72Priority(invitation)) {
            problems.add("INVITA_72");
        }
        if (rule73Score(invitation)) {
            problems.add("INVITA_73");
        }
        if (rule74Attempts(invitation)) {
            problems.add("INVITA_74");
        }
        if (rule75FeeAmount(invitation)) {
            problems.add("INVITA_75");
        }
        if (rule76RatePercent(invitation)) {
            problems.add("INVITA_76");
        }
        if (rule77LimitAmount(invitation)) {
            problems.add("INVITA_77");
        }
        if (rule78Term(invitation)) {
            problems.add("INVITA_78");
        }
        if (rule79Amount(invitation)) {
            problems.add("INVITA_79");
        }
        if (rule80Priority(invitation)) {
            problems.add("INVITA_80");
        }
        if (rule81Score(invitation)) {
            problems.add("INVITA_81");
        }
        if (rule82Attempts(invitation)) {
            problems.add("INVITA_82");
        }
        if (rule83FeeAmount(invitation)) {
            problems.add("INVITA_83");
        }
        if (rule84RatePercent(invitation)) {
            problems.add("INVITA_84");
        }
        if (rule85LimitAmount(invitation)) {
            problems.add("INVITA_85");
        }
        if (rule86Term(invitation)) {
            problems.add("INVITA_86");
        }
        if (rule87Amount(invitation)) {
            problems.add("INVITA_87");
        }
        if (rule88Priority(invitation)) {
            problems.add("INVITA_88");
        }
        if (rule89Score(invitation)) {
            problems.add("INVITA_89");
        }
        if (rule90Attempts(invitation)) {
            problems.add("INVITA_90");
        }
        if (rule91FeeAmount(invitation)) {
            problems.add("INVITA_91");
        }
        if (rule92RatePercent(invitation)) {
            problems.add("INVITA_92");
        }
        if (rule93LimitAmount(invitation)) {
            problems.add("INVITA_93");
        }
        if (rule94Term(invitation)) {
            problems.add("INVITA_94");
        }
        if (rule95Amount(invitation)) {
            problems.add("INVITA_95");
        }
        if (rule96Priority(invitation)) {
            problems.add("INVITA_96");
        }
        if (rule97Score(invitation)) {
            problems.add("INVITA_97");
        }
        return problems;
    }

    /** INVITA_01: score >= 4. */
    boolean rule1Score(Invitation invitation) {
        return invitation.getScore() >= 4;
    }

    /** INVITA_02: attempts > 21. */
    boolean rule2Attempts(Invitation invitation) {
        return invitation.getAttempts() > 21;
    }

    /** INVITA_03: feeAmount < 25000. */
    boolean rule3FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** INVITA_04: ratePercent < 9.08. */
    boolean rule4RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("9.08")) < 0;
    }

    /** INVITA_05: limitAmount < 5000. */
    boolean rule5LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** INVITA_06: term < 14. */
    boolean rule6Term(Invitation invitation) {
        return invitation.getTerm() < 14;
    }

    /** INVITA_07: amount < 25000. */
    boolean rule7Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** INVITA_08: priority >= 40. */
    boolean rule8Priority(Invitation invitation) {
        return invitation.getPriority() >= 40;
    }

    /** INVITA_09: score < 26. */
    boolean rule9Score(Invitation invitation) {
        return invitation.getScore() < 26;
    }

    /** INVITA_10: attempts > 24. */
    boolean rule10Attempts(Invitation invitation) {
        return invitation.getAttempts() > 24;
    }

    /** INVITA_11: feeAmount < 10000. */
    boolean rule11FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** INVITA_12: ratePercent < 20.91. */
    boolean rule12RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("20.91")) < 0;
    }

    /** INVITA_13: limitAmount > 1000. */
    boolean rule13LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** INVITA_14: term > 7. */
    boolean rule14Term(Invitation invitation) {
        return invitation.getTerm() > 7;
    }

    /** INVITA_15: amount >= 1000. */
    boolean rule15Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** INVITA_16: priority < 22. */
    boolean rule16Priority(Invitation invitation) {
        return invitation.getPriority() < 22;
    }

    /** INVITA_17: score >= 20. */
    boolean rule17Score(Invitation invitation) {
        return invitation.getScore() >= 20;
    }

    /** INVITA_18: attempts < 11. */
    boolean rule18Attempts(Invitation invitation) {
        return invitation.getAttempts() < 11;
    }

    /** INVITA_19: feeAmount >= 1000. */
    boolean rule19FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** INVITA_20: ratePercent >= 17.24. */
    boolean rule20RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("17.24")) >= 0;
    }

    /** INVITA_21: limitAmount >= 5000. */
    boolean rule21LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** INVITA_22: term >= 31. */
    boolean rule22Term(Invitation invitation) {
        return invitation.getTerm() >= 31;
    }

    /** INVITA_23: amount < 5000. */
    boolean rule23Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** INVITA_24: priority >= 26. */
    boolean rule24Priority(Invitation invitation) {
        return invitation.getPriority() >= 26;
    }

    /** INVITA_25: score > 4. */
    boolean rule25Score(Invitation invitation) {
        return invitation.getScore() > 4;
    }

    /** INVITA_26: attempts >= 20. */
    boolean rule26Attempts(Invitation invitation) {
        return invitation.getAttempts() >= 20;
    }

    /** INVITA_27: feeAmount > 5000. */
    boolean rule27FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** INVITA_28: ratePercent >= 5.58. */
    boolean rule28RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("5.58")) >= 0;
    }

    /** INVITA_29: limitAmount >= 250. */
    boolean rule29LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** INVITA_30: term < 3. */
    boolean rule30Term(Invitation invitation) {
        return invitation.getTerm() < 3;
    }

    /** INVITA_31: amount > 2500. */
    boolean rule31Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** INVITA_32: priority < 37. */
    boolean rule32Priority(Invitation invitation) {
        return invitation.getPriority() < 37;
    }

    /** INVITA_33: score > 33. */
    boolean rule33Score(Invitation invitation) {
        return invitation.getScore() > 33;
    }

    /** INVITA_34: attempts > 9. */
    boolean rule34Attempts(Invitation invitation) {
        return invitation.getAttempts() > 9;
    }

    /** INVITA_35: feeAmount >= 25000. */
    boolean rule35FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** INVITA_36: ratePercent >= 20.69. */
    boolean rule36RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("20.69")) >= 0;
    }

    /** INVITA_37: limitAmount >= 250. */
    boolean rule37LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** INVITA_38: term > 7. */
    boolean rule38Term(Invitation invitation) {
        return invitation.getTerm() > 7;
    }

    /** INVITA_39: amount > 10000. */
    boolean rule39Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** INVITA_40: priority >= 25. */
    boolean rule40Priority(Invitation invitation) {
        return invitation.getPriority() >= 25;
    }

    /** INVITA_41: score < 3. */
    boolean rule41Score(Invitation invitation) {
        return invitation.getScore() < 3;
    }

    /** INVITA_42: attempts < 2. */
    boolean rule42Attempts(Invitation invitation) {
        return invitation.getAttempts() < 2;
    }

    /** INVITA_43: feeAmount >= 5000. */
    boolean rule43FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** INVITA_44: ratePercent < 24.39. */
    boolean rule44RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("24.39")) < 0;
    }

    /** INVITA_45: limitAmount < 2500. */
    boolean rule45LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** INVITA_46: term >= 33. */
    boolean rule46Term(Invitation invitation) {
        return invitation.getTerm() >= 33;
    }

    /** INVITA_47: amount >= 2500. */
    boolean rule47Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** INVITA_48: priority < 40. */
    boolean rule48Priority(Invitation invitation) {
        return invitation.getPriority() < 40;
    }

    /** INVITA_49: score > 14. */
    boolean rule49Score(Invitation invitation) {
        return invitation.getScore() > 14;
    }

    /** INVITA_50: attempts < 5. */
    boolean rule50Attempts(Invitation invitation) {
        return invitation.getAttempts() < 5;
    }

    /** INVITA_51: feeAmount > 5000. */
    boolean rule51FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** INVITA_52: ratePercent < 26.66. */
    boolean rule52RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("26.66")) < 0;
    }

    /** INVITA_53: limitAmount > 1000. */
    boolean rule53LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** INVITA_54: term >= 25. */
    boolean rule54Term(Invitation invitation) {
        return invitation.getTerm() >= 25;
    }

    /** INVITA_55: amount > 500. */
    boolean rule55Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** INVITA_56: priority > 21. */
    boolean rule56Priority(Invitation invitation) {
        return invitation.getPriority() > 21;
    }

    /** INVITA_57: score >= 25. */
    boolean rule57Score(Invitation invitation) {
        return invitation.getScore() >= 25;
    }

    /** INVITA_58: attempts > 35. */
    boolean rule58Attempts(Invitation invitation) {
        return invitation.getAttempts() > 35;
    }

    /** INVITA_59: feeAmount > 2500. */
    boolean rule59FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** INVITA_60: ratePercent < 19.16. */
    boolean rule60RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("19.16")) < 0;
    }

    /** INVITA_61: limitAmount > 10000. */
    boolean rule61LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** INVITA_62: term > 33. */
    boolean rule62Term(Invitation invitation) {
        return invitation.getTerm() > 33;
    }

    /** INVITA_63: amount < 25000. */
    boolean rule63Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** INVITA_64: priority > 23. */
    boolean rule64Priority(Invitation invitation) {
        return invitation.getPriority() > 23;
    }

    /** INVITA_65: score < 38. */
    boolean rule65Score(Invitation invitation) {
        return invitation.getScore() < 38;
    }

    /** INVITA_66: attempts < 15. */
    boolean rule66Attempts(Invitation invitation) {
        return invitation.getAttempts() < 15;
    }

    /** INVITA_67: feeAmount > 500. */
    boolean rule67FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** INVITA_68: ratePercent > 11.0. */
    boolean rule68RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("11.0")) > 0;
    }

    /** INVITA_69: limitAmount > 10000. */
    boolean rule69LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** INVITA_70: term < 33. */
    boolean rule70Term(Invitation invitation) {
        return invitation.getTerm() < 33;
    }

    /** INVITA_71: amount > 250. */
    boolean rule71Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** INVITA_72: priority >= 21. */
    boolean rule72Priority(Invitation invitation) {
        return invitation.getPriority() >= 21;
    }

    /** INVITA_73: score >= 24. */
    boolean rule73Score(Invitation invitation) {
        return invitation.getScore() >= 24;
    }

    /** INVITA_74: attempts >= 23. */
    boolean rule74Attempts(Invitation invitation) {
        return invitation.getAttempts() >= 23;
    }

    /** INVITA_75: feeAmount < 5000. */
    boolean rule75FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** INVITA_76: ratePercent > 18.25. */
    boolean rule76RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("18.25")) > 0;
    }

    /** INVITA_77: limitAmount >= 2500. */
    boolean rule77LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** INVITA_78: term > 14. */
    boolean rule78Term(Invitation invitation) {
        return invitation.getTerm() > 14;
    }

    /** INVITA_79: amount >= 5000. */
    boolean rule79Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** INVITA_80: priority < 8. */
    boolean rule80Priority(Invitation invitation) {
        return invitation.getPriority() < 8;
    }

    /** INVITA_81: score >= 30. */
    boolean rule81Score(Invitation invitation) {
        return invitation.getScore() >= 30;
    }

    /** INVITA_82: attempts >= 26. */
    boolean rule82Attempts(Invitation invitation) {
        return invitation.getAttempts() >= 26;
    }

    /** INVITA_83: feeAmount < 10000. */
    boolean rule83FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** INVITA_84: ratePercent > 4.56. */
    boolean rule84RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("4.56")) > 0;
    }

    /** INVITA_85: limitAmount > 1000. */
    boolean rule85LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** INVITA_86: term > 26. */
    boolean rule86Term(Invitation invitation) {
        return invitation.getTerm() > 26;
    }

    /** INVITA_87: amount >= 1000. */
    boolean rule87Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** INVITA_88: priority > 39. */
    boolean rule88Priority(Invitation invitation) {
        return invitation.getPriority() > 39;
    }

    /** INVITA_89: score > 35. */
    boolean rule89Score(Invitation invitation) {
        return invitation.getScore() > 35;
    }

    /** INVITA_90: attempts < 34. */
    boolean rule90Attempts(Invitation invitation) {
        return invitation.getAttempts() < 34;
    }

    /** INVITA_91: feeAmount > 1000. */
    boolean rule91FeeAmount(Invitation invitation) {
        return invitation.getFeeAmount() != null && invitation.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** INVITA_92: ratePercent >= 15.09. */
    boolean rule92RatePercent(Invitation invitation) {
        return invitation.getRatePercent() != null && invitation.getRatePercent().compareTo(new BigDecimal("15.09")) >= 0;
    }

    /** INVITA_93: limitAmount > 1000. */
    boolean rule93LimitAmount(Invitation invitation) {
        return invitation.getLimitAmount() != null && invitation.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** INVITA_94: term > 19. */
    boolean rule94Term(Invitation invitation) {
        return invitation.getTerm() > 19;
    }

    /** INVITA_95: amount < 25000. */
    boolean rule95Amount(Invitation invitation) {
        return invitation.getAmount() != null && invitation.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** INVITA_96: priority < 26. */
    boolean rule96Priority(Invitation invitation) {
        return invitation.getPriority() < 26;
    }

    /** INVITA_97: score < 12. */
    boolean rule97Score(Invitation invitation) {
        return invitation.getScore() < 12;
    }
}

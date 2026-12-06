package com.ovenstead.cards.admin.service;

import com.ovenstead.cards.admin.domain.Authorisation;
import com.ovenstead.cards.admin.repository.AuthorisationRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Authorisation. Thresholds agreed with the cards product owner. */
public class AuthorisationService {

    private final AuthorisationRepository repository;

    public AuthorisationService(AuthorisationRepository repository) {
        this.repository = repository;
    }

    public Authorisation create(Authorisation authorisation) {
        List<String> problems = validate(authorisation);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(authorisation);
    }

    public List<String> validate(Authorisation authorisation) {
        List<String> problems = new ArrayList<>();
        if (rule1FeeAmount(authorisation)) {
            problems.add("AUTHOR_01");
        }
        if (rule2Priority(authorisation)) {
            problems.add("AUTHOR_02");
        }
        if (rule3RatePercent(authorisation)) {
            problems.add("AUTHOR_03");
        }
        if (rule4LimitAmount(authorisation)) {
            problems.add("AUTHOR_04");
        }
        if (rule5Score(authorisation)) {
            problems.add("AUTHOR_05");
        }
        if (rule6Term(authorisation)) {
            problems.add("AUTHOR_06");
        }
        if (rule7Attempts(authorisation)) {
            problems.add("AUTHOR_07");
        }
        if (rule8Amount(authorisation)) {
            problems.add("AUTHOR_08");
        }
        if (rule9FeeAmount(authorisation)) {
            problems.add("AUTHOR_09");
        }
        if (rule10Priority(authorisation)) {
            problems.add("AUTHOR_10");
        }
        if (rule11RatePercent(authorisation)) {
            problems.add("AUTHOR_11");
        }
        if (rule12LimitAmount(authorisation)) {
            problems.add("AUTHOR_12");
        }
        if (rule13Score(authorisation)) {
            problems.add("AUTHOR_13");
        }
        if (rule14Term(authorisation)) {
            problems.add("AUTHOR_14");
        }
        if (rule15Attempts(authorisation)) {
            problems.add("AUTHOR_15");
        }
        if (rule16Amount(authorisation)) {
            problems.add("AUTHOR_16");
        }
        if (rule17FeeAmount(authorisation)) {
            problems.add("AUTHOR_17");
        }
        if (rule18Priority(authorisation)) {
            problems.add("AUTHOR_18");
        }
        if (rule19RatePercent(authorisation)) {
            problems.add("AUTHOR_19");
        }
        if (rule20LimitAmount(authorisation)) {
            problems.add("AUTHOR_20");
        }
        if (rule21Score(authorisation)) {
            problems.add("AUTHOR_21");
        }
        if (rule22Term(authorisation)) {
            problems.add("AUTHOR_22");
        }
        if (rule23Attempts(authorisation)) {
            problems.add("AUTHOR_23");
        }
        if (rule24Amount(authorisation)) {
            problems.add("AUTHOR_24");
        }
        if (rule25FeeAmount(authorisation)) {
            problems.add("AUTHOR_25");
        }
        if (rule26Priority(authorisation)) {
            problems.add("AUTHOR_26");
        }
        if (rule27RatePercent(authorisation)) {
            problems.add("AUTHOR_27");
        }
        if (rule28LimitAmount(authorisation)) {
            problems.add("AUTHOR_28");
        }
        if (rule29Score(authorisation)) {
            problems.add("AUTHOR_29");
        }
        if (rule30Term(authorisation)) {
            problems.add("AUTHOR_30");
        }
        if (rule31Attempts(authorisation)) {
            problems.add("AUTHOR_31");
        }
        if (rule32Amount(authorisation)) {
            problems.add("AUTHOR_32");
        }
        if (rule33FeeAmount(authorisation)) {
            problems.add("AUTHOR_33");
        }
        if (rule34Priority(authorisation)) {
            problems.add("AUTHOR_34");
        }
        if (rule35RatePercent(authorisation)) {
            problems.add("AUTHOR_35");
        }
        if (rule36LimitAmount(authorisation)) {
            problems.add("AUTHOR_36");
        }
        if (rule37Score(authorisation)) {
            problems.add("AUTHOR_37");
        }
        if (rule38Term(authorisation)) {
            problems.add("AUTHOR_38");
        }
        if (rule39Attempts(authorisation)) {
            problems.add("AUTHOR_39");
        }
        if (rule40Amount(authorisation)) {
            problems.add("AUTHOR_40");
        }
        if (rule41FeeAmount(authorisation)) {
            problems.add("AUTHOR_41");
        }
        if (rule42Priority(authorisation)) {
            problems.add("AUTHOR_42");
        }
        if (rule43RatePercent(authorisation)) {
            problems.add("AUTHOR_43");
        }
        if (rule44LimitAmount(authorisation)) {
            problems.add("AUTHOR_44");
        }
        if (rule45Score(authorisation)) {
            problems.add("AUTHOR_45");
        }
        if (rule46Term(authorisation)) {
            problems.add("AUTHOR_46");
        }
        if (rule47Attempts(authorisation)) {
            problems.add("AUTHOR_47");
        }
        if (rule48Amount(authorisation)) {
            problems.add("AUTHOR_48");
        }
        if (rule49FeeAmount(authorisation)) {
            problems.add("AUTHOR_49");
        }
        if (rule50Priority(authorisation)) {
            problems.add("AUTHOR_50");
        }
        if (rule51RatePercent(authorisation)) {
            problems.add("AUTHOR_51");
        }
        if (rule52LimitAmount(authorisation)) {
            problems.add("AUTHOR_52");
        }
        if (rule53Score(authorisation)) {
            problems.add("AUTHOR_53");
        }
        if (rule54Term(authorisation)) {
            problems.add("AUTHOR_54");
        }
        if (rule55Attempts(authorisation)) {
            problems.add("AUTHOR_55");
        }
        if (rule56Amount(authorisation)) {
            problems.add("AUTHOR_56");
        }
        if (rule57FeeAmount(authorisation)) {
            problems.add("AUTHOR_57");
        }
        if (rule58Priority(authorisation)) {
            problems.add("AUTHOR_58");
        }
        if (rule59RatePercent(authorisation)) {
            problems.add("AUTHOR_59");
        }
        if (rule60LimitAmount(authorisation)) {
            problems.add("AUTHOR_60");
        }
        if (rule61Score(authorisation)) {
            problems.add("AUTHOR_61");
        }
        if (rule62Term(authorisation)) {
            problems.add("AUTHOR_62");
        }
        if (rule63Attempts(authorisation)) {
            problems.add("AUTHOR_63");
        }
        if (rule64Amount(authorisation)) {
            problems.add("AUTHOR_64");
        }
        if (rule65FeeAmount(authorisation)) {
            problems.add("AUTHOR_65");
        }
        if (rule66Priority(authorisation)) {
            problems.add("AUTHOR_66");
        }
        if (rule67RatePercent(authorisation)) {
            problems.add("AUTHOR_67");
        }
        if (rule68LimitAmount(authorisation)) {
            problems.add("AUTHOR_68");
        }
        if (rule69Score(authorisation)) {
            problems.add("AUTHOR_69");
        }
        if (rule70Term(authorisation)) {
            problems.add("AUTHOR_70");
        }
        if (rule71Attempts(authorisation)) {
            problems.add("AUTHOR_71");
        }
        if (rule72Amount(authorisation)) {
            problems.add("AUTHOR_72");
        }
        if (rule73FeeAmount(authorisation)) {
            problems.add("AUTHOR_73");
        }
        if (rule74Priority(authorisation)) {
            problems.add("AUTHOR_74");
        }
        if (rule75RatePercent(authorisation)) {
            problems.add("AUTHOR_75");
        }
        if (rule76LimitAmount(authorisation)) {
            problems.add("AUTHOR_76");
        }
        if (rule77Score(authorisation)) {
            problems.add("AUTHOR_77");
        }
        if (rule78Term(authorisation)) {
            problems.add("AUTHOR_78");
        }
        if (rule79Attempts(authorisation)) {
            problems.add("AUTHOR_79");
        }
        if (rule80Amount(authorisation)) {
            problems.add("AUTHOR_80");
        }
        if (rule81FeeAmount(authorisation)) {
            problems.add("AUTHOR_81");
        }
        if (rule82Priority(authorisation)) {
            problems.add("AUTHOR_82");
        }
        if (rule83RatePercent(authorisation)) {
            problems.add("AUTHOR_83");
        }
        if (rule84LimitAmount(authorisation)) {
            problems.add("AUTHOR_84");
        }
        if (rule85Score(authorisation)) {
            problems.add("AUTHOR_85");
        }
        if (rule86Term(authorisation)) {
            problems.add("AUTHOR_86");
        }
        if (rule87Attempts(authorisation)) {
            problems.add("AUTHOR_87");
        }
        if (rule88Amount(authorisation)) {
            problems.add("AUTHOR_88");
        }
        if (rule89FeeAmount(authorisation)) {
            problems.add("AUTHOR_89");
        }
        if (rule90Priority(authorisation)) {
            problems.add("AUTHOR_90");
        }
        if (rule91RatePercent(authorisation)) {
            problems.add("AUTHOR_91");
        }
        if (rule92LimitAmount(authorisation)) {
            problems.add("AUTHOR_92");
        }
        if (rule93Score(authorisation)) {
            problems.add("AUTHOR_93");
        }
        if (rule94Term(authorisation)) {
            problems.add("AUTHOR_94");
        }
        if (rule95Attempts(authorisation)) {
            problems.add("AUTHOR_95");
        }
        if (rule96Amount(authorisation)) {
            problems.add("AUTHOR_96");
        }
        if (rule97FeeAmount(authorisation)) {
            problems.add("AUTHOR_97");
        }
        if (rule98Priority(authorisation)) {
            problems.add("AUTHOR_98");
        }
        return problems;
    }

    /** AUTHOR_01: feeAmount < 5000. */
    boolean rule1FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** AUTHOR_02: priority > 36. */
    boolean rule2Priority(Authorisation authorisation) {
        return authorisation.getPriority() > 36;
    }

    /** AUTHOR_03: ratePercent > 0.75. */
    boolean rule3RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("0.75")) > 0;
    }

    /** AUTHOR_04: limitAmount >= 1000. */
    boolean rule4LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** AUTHOR_05: score < 18. */
    boolean rule5Score(Authorisation authorisation) {
        return authorisation.getScore() < 18;
    }

    /** AUTHOR_06: term >= 33. */
    boolean rule6Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 33;
    }

    /** AUTHOR_07: attempts >= 22. */
    boolean rule7Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 22;
    }

    /** AUTHOR_08: amount < 25000. */
    boolean rule8Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** AUTHOR_09: feeAmount < 2500. */
    boolean rule9FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** AUTHOR_10: priority < 34. */
    boolean rule10Priority(Authorisation authorisation) {
        return authorisation.getPriority() < 34;
    }

    /** AUTHOR_11: ratePercent >= 12.55. */
    boolean rule11RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("12.55")) >= 0;
    }

    /** AUTHOR_12: limitAmount < 2500. */
    boolean rule12LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** AUTHOR_13: score > 36. */
    boolean rule13Score(Authorisation authorisation) {
        return authorisation.getScore() > 36;
    }

    /** AUTHOR_14: term > 11. */
    boolean rule14Term(Authorisation authorisation) {
        return authorisation.getTerm() > 11;
    }

    /** AUTHOR_15: attempts >= 25. */
    boolean rule15Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 25;
    }

    /** AUTHOR_16: amount < 250. */
    boolean rule16Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** AUTHOR_17: feeAmount > 2500. */
    boolean rule17FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** AUTHOR_18: priority >= 10. */
    boolean rule18Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 10;
    }

    /** AUTHOR_19: ratePercent >= 9.65. */
    boolean rule19RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("9.65")) >= 0;
    }

    /** AUTHOR_20: limitAmount < 2500. */
    boolean rule20LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** AUTHOR_21: score > 40. */
    boolean rule21Score(Authorisation authorisation) {
        return authorisation.getScore() > 40;
    }

    /** AUTHOR_22: term < 26. */
    boolean rule22Term(Authorisation authorisation) {
        return authorisation.getTerm() < 26;
    }

    /** AUTHOR_23: attempts > 34. */
    boolean rule23Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() > 34;
    }

    /** AUTHOR_24: amount >= 10000. */
    boolean rule24Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** AUTHOR_25: feeAmount >= 500. */
    boolean rule25FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** AUTHOR_26: priority > 2. */
    boolean rule26Priority(Authorisation authorisation) {
        return authorisation.getPriority() > 2;
    }

    /** AUTHOR_27: ratePercent >= 17.54. */
    boolean rule27RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("17.54")) >= 0;
    }

    /** AUTHOR_28: limitAmount >= 500. */
    boolean rule28LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** AUTHOR_29: score > 22. */
    boolean rule29Score(Authorisation authorisation) {
        return authorisation.getScore() > 22;
    }

    /** AUTHOR_30: term >= 20. */
    boolean rule30Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 20;
    }

    /** AUTHOR_31: attempts >= 38. */
    boolean rule31Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 38;
    }

    /** AUTHOR_32: amount > 250. */
    boolean rule32Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** AUTHOR_33: feeAmount < 2500. */
    boolean rule33FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** AUTHOR_34: priority > 16. */
    boolean rule34Priority(Authorisation authorisation) {
        return authorisation.getPriority() > 16;
    }

    /** AUTHOR_35: ratePercent > 10.21. */
    boolean rule35RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("10.21")) > 0;
    }

    /** AUTHOR_36: limitAmount >= 500. */
    boolean rule36LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** AUTHOR_37: score >= 6. */
    boolean rule37Score(Authorisation authorisation) {
        return authorisation.getScore() >= 6;
    }

    /** AUTHOR_38: term < 34. */
    boolean rule38Term(Authorisation authorisation) {
        return authorisation.getTerm() < 34;
    }

    /** AUTHOR_39: attempts >= 8. */
    boolean rule39Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 8;
    }

    /** AUTHOR_40: amount > 2500. */
    boolean rule40Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** AUTHOR_41: feeAmount >= 25000. */
    boolean rule41FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** AUTHOR_42: priority < 19. */
    boolean rule42Priority(Authorisation authorisation) {
        return authorisation.getPriority() < 19;
    }

    /** AUTHOR_43: ratePercent > 27.19. */
    boolean rule43RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("27.19")) > 0;
    }

    /** AUTHOR_44: limitAmount < 250. */
    boolean rule44LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** AUTHOR_45: score >= 22. */
    boolean rule45Score(Authorisation authorisation) {
        return authorisation.getScore() >= 22;
    }

    /** AUTHOR_46: term >= 17. */
    boolean rule46Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 17;
    }

    /** AUTHOR_47: attempts < 28. */
    boolean rule47Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() < 28;
    }

    /** AUTHOR_48: amount < 10000. */
    boolean rule48Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** AUTHOR_49: feeAmount > 1000. */
    boolean rule49FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** AUTHOR_50: priority > 21. */
    boolean rule50Priority(Authorisation authorisation) {
        return authorisation.getPriority() > 21;
    }

    /** AUTHOR_51: ratePercent < 10.45. */
    boolean rule51RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("10.45")) < 0;
    }

    /** AUTHOR_52: limitAmount > 5000. */
    boolean rule52LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** AUTHOR_53: score > 26. */
    boolean rule53Score(Authorisation authorisation) {
        return authorisation.getScore() > 26;
    }

    /** AUTHOR_54: term >= 29. */
    boolean rule54Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 29;
    }

    /** AUTHOR_55: attempts >= 18. */
    boolean rule55Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 18;
    }

    /** AUTHOR_56: amount >= 10000. */
    boolean rule56Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** AUTHOR_57: feeAmount >= 25000. */
    boolean rule57FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** AUTHOR_58: priority >= 3. */
    boolean rule58Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 3;
    }

    /** AUTHOR_59: ratePercent >= 24.93. */
    boolean rule59RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("24.93")) >= 0;
    }

    /** AUTHOR_60: limitAmount < 1000. */
    boolean rule60LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** AUTHOR_61: score > 31. */
    boolean rule61Score(Authorisation authorisation) {
        return authorisation.getScore() > 31;
    }

    /** AUTHOR_62: term >= 12. */
    boolean rule62Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 12;
    }

    /** AUTHOR_63: attempts > 2. */
    boolean rule63Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() > 2;
    }

    /** AUTHOR_64: amount < 5000. */
    boolean rule64Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** AUTHOR_65: feeAmount < 500. */
    boolean rule65FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** AUTHOR_66: priority < 27. */
    boolean rule66Priority(Authorisation authorisation) {
        return authorisation.getPriority() < 27;
    }

    /** AUTHOR_67: ratePercent < 21.94. */
    boolean rule67RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("21.94")) < 0;
    }

    /** AUTHOR_68: limitAmount >= 2500. */
    boolean rule68LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** AUTHOR_69: score > 5. */
    boolean rule69Score(Authorisation authorisation) {
        return authorisation.getScore() > 5;
    }

    /** AUTHOR_70: term > 16. */
    boolean rule70Term(Authorisation authorisation) {
        return authorisation.getTerm() > 16;
    }

    /** AUTHOR_71: attempts >= 9. */
    boolean rule71Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 9;
    }

    /** AUTHOR_72: amount >= 500. */
    boolean rule72Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** AUTHOR_73: feeAmount >= 10000. */
    boolean rule73FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** AUTHOR_74: priority < 28. */
    boolean rule74Priority(Authorisation authorisation) {
        return authorisation.getPriority() < 28;
    }

    /** AUTHOR_75: ratePercent > 24.17. */
    boolean rule75RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("24.17")) > 0;
    }

    /** AUTHOR_76: limitAmount >= 5000. */
    boolean rule76LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** AUTHOR_77: score > 35. */
    boolean rule77Score(Authorisation authorisation) {
        return authorisation.getScore() > 35;
    }

    /** AUTHOR_78: term > 34. */
    boolean rule78Term(Authorisation authorisation) {
        return authorisation.getTerm() > 34;
    }

    /** AUTHOR_79: attempts >= 32. */
    boolean rule79Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 32;
    }

    /** AUTHOR_80: amount >= 250. */
    boolean rule80Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** AUTHOR_81: feeAmount < 250. */
    boolean rule81FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** AUTHOR_82: priority >= 26. */
    boolean rule82Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 26;
    }

    /** AUTHOR_83: ratePercent >= 18.79. */
    boolean rule83RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("18.79")) >= 0;
    }

    /** AUTHOR_84: limitAmount < 10000. */
    boolean rule84LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** AUTHOR_85: score < 38. */
    boolean rule85Score(Authorisation authorisation) {
        return authorisation.getScore() < 38;
    }

    /** AUTHOR_86: term >= 27. */
    boolean rule86Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 27;
    }

    /** AUTHOR_87: attempts >= 2. */
    boolean rule87Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 2;
    }

    /** AUTHOR_88: amount > 500. */
    boolean rule88Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** AUTHOR_89: feeAmount > 2500. */
    boolean rule89FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** AUTHOR_90: priority > 5. */
    boolean rule90Priority(Authorisation authorisation) {
        return authorisation.getPriority() > 5;
    }

    /** AUTHOR_91: ratePercent >= 2.11. */
    boolean rule91RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("2.11")) >= 0;
    }

    /** AUTHOR_92: limitAmount >= 500. */
    boolean rule92LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** AUTHOR_93: score > 3. */
    boolean rule93Score(Authorisation authorisation) {
        return authorisation.getScore() > 3;
    }

    /** AUTHOR_94: term >= 17. */
    boolean rule94Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 17;
    }

    /** AUTHOR_95: attempts >= 14. */
    boolean rule95Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 14;
    }

    /** AUTHOR_96: amount >= 25000. */
    boolean rule96Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** AUTHOR_97: feeAmount < 250. */
    boolean rule97FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** AUTHOR_98: priority < 7. */
    boolean rule98Priority(Authorisation authorisation) {
        return authorisation.getPriority() < 7;
    }
}

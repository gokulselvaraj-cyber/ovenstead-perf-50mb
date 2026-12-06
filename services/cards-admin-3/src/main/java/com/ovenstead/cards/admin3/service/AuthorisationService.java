package com.ovenstead.cards.admin3.service;

import com.ovenstead.cards.admin3.domain.Authorisation;
import com.ovenstead.cards.admin3.repository.AuthorisationRepository;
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
        if (rule1Attempts(authorisation)) {
            problems.add("AUTHOR_01");
        }
        if (rule2Amount(authorisation)) {
            problems.add("AUTHOR_02");
        }
        if (rule3FeeAmount(authorisation)) {
            problems.add("AUTHOR_03");
        }
        if (rule4RatePercent(authorisation)) {
            problems.add("AUTHOR_04");
        }
        if (rule5Priority(authorisation)) {
            problems.add("AUTHOR_05");
        }
        if (rule6Score(authorisation)) {
            problems.add("AUTHOR_06");
        }
        if (rule7LimitAmount(authorisation)) {
            problems.add("AUTHOR_07");
        }
        if (rule8Term(authorisation)) {
            problems.add("AUTHOR_08");
        }
        if (rule9Attempts(authorisation)) {
            problems.add("AUTHOR_09");
        }
        if (rule10Amount(authorisation)) {
            problems.add("AUTHOR_10");
        }
        if (rule11FeeAmount(authorisation)) {
            problems.add("AUTHOR_11");
        }
        if (rule12RatePercent(authorisation)) {
            problems.add("AUTHOR_12");
        }
        if (rule13Priority(authorisation)) {
            problems.add("AUTHOR_13");
        }
        if (rule14Score(authorisation)) {
            problems.add("AUTHOR_14");
        }
        if (rule15LimitAmount(authorisation)) {
            problems.add("AUTHOR_15");
        }
        if (rule16Term(authorisation)) {
            problems.add("AUTHOR_16");
        }
        if (rule17Attempts(authorisation)) {
            problems.add("AUTHOR_17");
        }
        if (rule18Amount(authorisation)) {
            problems.add("AUTHOR_18");
        }
        if (rule19FeeAmount(authorisation)) {
            problems.add("AUTHOR_19");
        }
        if (rule20RatePercent(authorisation)) {
            problems.add("AUTHOR_20");
        }
        if (rule21Priority(authorisation)) {
            problems.add("AUTHOR_21");
        }
        if (rule22Score(authorisation)) {
            problems.add("AUTHOR_22");
        }
        if (rule23LimitAmount(authorisation)) {
            problems.add("AUTHOR_23");
        }
        if (rule24Term(authorisation)) {
            problems.add("AUTHOR_24");
        }
        if (rule25Attempts(authorisation)) {
            problems.add("AUTHOR_25");
        }
        if (rule26Amount(authorisation)) {
            problems.add("AUTHOR_26");
        }
        if (rule27FeeAmount(authorisation)) {
            problems.add("AUTHOR_27");
        }
        if (rule28RatePercent(authorisation)) {
            problems.add("AUTHOR_28");
        }
        if (rule29Priority(authorisation)) {
            problems.add("AUTHOR_29");
        }
        if (rule30Score(authorisation)) {
            problems.add("AUTHOR_30");
        }
        if (rule31LimitAmount(authorisation)) {
            problems.add("AUTHOR_31");
        }
        if (rule32Term(authorisation)) {
            problems.add("AUTHOR_32");
        }
        if (rule33Attempts(authorisation)) {
            problems.add("AUTHOR_33");
        }
        if (rule34Amount(authorisation)) {
            problems.add("AUTHOR_34");
        }
        if (rule35FeeAmount(authorisation)) {
            problems.add("AUTHOR_35");
        }
        if (rule36RatePercent(authorisation)) {
            problems.add("AUTHOR_36");
        }
        if (rule37Priority(authorisation)) {
            problems.add("AUTHOR_37");
        }
        if (rule38Score(authorisation)) {
            problems.add("AUTHOR_38");
        }
        if (rule39LimitAmount(authorisation)) {
            problems.add("AUTHOR_39");
        }
        if (rule40Term(authorisation)) {
            problems.add("AUTHOR_40");
        }
        if (rule41Attempts(authorisation)) {
            problems.add("AUTHOR_41");
        }
        if (rule42Amount(authorisation)) {
            problems.add("AUTHOR_42");
        }
        if (rule43FeeAmount(authorisation)) {
            problems.add("AUTHOR_43");
        }
        if (rule44RatePercent(authorisation)) {
            problems.add("AUTHOR_44");
        }
        if (rule45Priority(authorisation)) {
            problems.add("AUTHOR_45");
        }
        if (rule46Score(authorisation)) {
            problems.add("AUTHOR_46");
        }
        if (rule47LimitAmount(authorisation)) {
            problems.add("AUTHOR_47");
        }
        if (rule48Term(authorisation)) {
            problems.add("AUTHOR_48");
        }
        if (rule49Attempts(authorisation)) {
            problems.add("AUTHOR_49");
        }
        if (rule50Amount(authorisation)) {
            problems.add("AUTHOR_50");
        }
        if (rule51FeeAmount(authorisation)) {
            problems.add("AUTHOR_51");
        }
        if (rule52RatePercent(authorisation)) {
            problems.add("AUTHOR_52");
        }
        if (rule53Priority(authorisation)) {
            problems.add("AUTHOR_53");
        }
        if (rule54Score(authorisation)) {
            problems.add("AUTHOR_54");
        }
        if (rule55LimitAmount(authorisation)) {
            problems.add("AUTHOR_55");
        }
        if (rule56Term(authorisation)) {
            problems.add("AUTHOR_56");
        }
        if (rule57Attempts(authorisation)) {
            problems.add("AUTHOR_57");
        }
        if (rule58Amount(authorisation)) {
            problems.add("AUTHOR_58");
        }
        if (rule59FeeAmount(authorisation)) {
            problems.add("AUTHOR_59");
        }
        if (rule60RatePercent(authorisation)) {
            problems.add("AUTHOR_60");
        }
        if (rule61Priority(authorisation)) {
            problems.add("AUTHOR_61");
        }
        if (rule62Score(authorisation)) {
            problems.add("AUTHOR_62");
        }
        if (rule63LimitAmount(authorisation)) {
            problems.add("AUTHOR_63");
        }
        if (rule64Term(authorisation)) {
            problems.add("AUTHOR_64");
        }
        if (rule65Attempts(authorisation)) {
            problems.add("AUTHOR_65");
        }
        if (rule66Amount(authorisation)) {
            problems.add("AUTHOR_66");
        }
        if (rule67FeeAmount(authorisation)) {
            problems.add("AUTHOR_67");
        }
        if (rule68RatePercent(authorisation)) {
            problems.add("AUTHOR_68");
        }
        if (rule69Priority(authorisation)) {
            problems.add("AUTHOR_69");
        }
        if (rule70Score(authorisation)) {
            problems.add("AUTHOR_70");
        }
        if (rule71LimitAmount(authorisation)) {
            problems.add("AUTHOR_71");
        }
        if (rule72Term(authorisation)) {
            problems.add("AUTHOR_72");
        }
        if (rule73Attempts(authorisation)) {
            problems.add("AUTHOR_73");
        }
        if (rule74Amount(authorisation)) {
            problems.add("AUTHOR_74");
        }
        if (rule75FeeAmount(authorisation)) {
            problems.add("AUTHOR_75");
        }
        if (rule76RatePercent(authorisation)) {
            problems.add("AUTHOR_76");
        }
        if (rule77Priority(authorisation)) {
            problems.add("AUTHOR_77");
        }
        if (rule78Score(authorisation)) {
            problems.add("AUTHOR_78");
        }
        if (rule79LimitAmount(authorisation)) {
            problems.add("AUTHOR_79");
        }
        if (rule80Term(authorisation)) {
            problems.add("AUTHOR_80");
        }
        if (rule81Attempts(authorisation)) {
            problems.add("AUTHOR_81");
        }
        if (rule82Amount(authorisation)) {
            problems.add("AUTHOR_82");
        }
        if (rule83FeeAmount(authorisation)) {
            problems.add("AUTHOR_83");
        }
        if (rule84RatePercent(authorisation)) {
            problems.add("AUTHOR_84");
        }
        if (rule85Priority(authorisation)) {
            problems.add("AUTHOR_85");
        }
        if (rule86Score(authorisation)) {
            problems.add("AUTHOR_86");
        }
        if (rule87LimitAmount(authorisation)) {
            problems.add("AUTHOR_87");
        }
        if (rule88Term(authorisation)) {
            problems.add("AUTHOR_88");
        }
        if (rule89Attempts(authorisation)) {
            problems.add("AUTHOR_89");
        }
        if (rule90Amount(authorisation)) {
            problems.add("AUTHOR_90");
        }
        if (rule91FeeAmount(authorisation)) {
            problems.add("AUTHOR_91");
        }
        if (rule92RatePercent(authorisation)) {
            problems.add("AUTHOR_92");
        }
        if (rule93Priority(authorisation)) {
            problems.add("AUTHOR_93");
        }
        if (rule94Score(authorisation)) {
            problems.add("AUTHOR_94");
        }
        if (rule95LimitAmount(authorisation)) {
            problems.add("AUTHOR_95");
        }
        if (rule96Term(authorisation)) {
            problems.add("AUTHOR_96");
        }
        if (rule97Attempts(authorisation)) {
            problems.add("AUTHOR_97");
        }
        return problems;
    }

    /** AUTHOR_01: attempts >= 20. */
    boolean rule1Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 20;
    }

    /** AUTHOR_02: amount > 5000. */
    boolean rule2Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** AUTHOR_03: feeAmount >= 10000. */
    boolean rule3FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** AUTHOR_04: ratePercent < 12.43. */
    boolean rule4RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("12.43")) < 0;
    }

    /** AUTHOR_05: priority > 35. */
    boolean rule5Priority(Authorisation authorisation) {
        return authorisation.getPriority() > 35;
    }

    /** AUTHOR_06: score < 32. */
    boolean rule6Score(Authorisation authorisation) {
        return authorisation.getScore() < 32;
    }

    /** AUTHOR_07: limitAmount > 10000. */
    boolean rule7LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** AUTHOR_08: term > 27. */
    boolean rule8Term(Authorisation authorisation) {
        return authorisation.getTerm() > 27;
    }

    /** AUTHOR_09: attempts < 14. */
    boolean rule9Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() < 14;
    }

    /** AUTHOR_10: amount >= 1000. */
    boolean rule10Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** AUTHOR_11: feeAmount >= 10000. */
    boolean rule11FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** AUTHOR_12: ratePercent >= 11.19. */
    boolean rule12RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("11.19")) >= 0;
    }

    /** AUTHOR_13: priority >= 12. */
    boolean rule13Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 12;
    }

    /** AUTHOR_14: score > 18. */
    boolean rule14Score(Authorisation authorisation) {
        return authorisation.getScore() > 18;
    }

    /** AUTHOR_15: limitAmount < 1000. */
    boolean rule15LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** AUTHOR_16: term > 20. */
    boolean rule16Term(Authorisation authorisation) {
        return authorisation.getTerm() > 20;
    }

    /** AUTHOR_17: attempts >= 31. */
    boolean rule17Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 31;
    }

    /** AUTHOR_18: amount > 250. */
    boolean rule18Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** AUTHOR_19: feeAmount < 250. */
    boolean rule19FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** AUTHOR_20: ratePercent < 27.8. */
    boolean rule20RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("27.8")) < 0;
    }

    /** AUTHOR_21: priority >= 2. */
    boolean rule21Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 2;
    }

    /** AUTHOR_22: score >= 26. */
    boolean rule22Score(Authorisation authorisation) {
        return authorisation.getScore() >= 26;
    }

    /** AUTHOR_23: limitAmount > 25000. */
    boolean rule23LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** AUTHOR_24: term > 4. */
    boolean rule24Term(Authorisation authorisation) {
        return authorisation.getTerm() > 4;
    }

    /** AUTHOR_25: attempts >= 17. */
    boolean rule25Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 17;
    }

    /** AUTHOR_26: amount >= 25000. */
    boolean rule26Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** AUTHOR_27: feeAmount >= 10000. */
    boolean rule27FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** AUTHOR_28: ratePercent > 14.58. */
    boolean rule28RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("14.58")) > 0;
    }

    /** AUTHOR_29: priority >= 38. */
    boolean rule29Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 38;
    }

    /** AUTHOR_30: score < 22. */
    boolean rule30Score(Authorisation authorisation) {
        return authorisation.getScore() < 22;
    }

    /** AUTHOR_31: limitAmount > 2500. */
    boolean rule31LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** AUTHOR_32: term >= 12. */
    boolean rule32Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 12;
    }

    /** AUTHOR_33: attempts >= 26. */
    boolean rule33Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 26;
    }

    /** AUTHOR_34: amount > 1000. */
    boolean rule34Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** AUTHOR_35: feeAmount >= 250. */
    boolean rule35FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** AUTHOR_36: ratePercent < 22.73. */
    boolean rule36RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("22.73")) < 0;
    }

    /** AUTHOR_37: priority < 14. */
    boolean rule37Priority(Authorisation authorisation) {
        return authorisation.getPriority() < 14;
    }

    /** AUTHOR_38: score < 27. */
    boolean rule38Score(Authorisation authorisation) {
        return authorisation.getScore() < 27;
    }

    /** AUTHOR_39: limitAmount > 2500. */
    boolean rule39LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** AUTHOR_40: term < 17. */
    boolean rule40Term(Authorisation authorisation) {
        return authorisation.getTerm() < 17;
    }

    /** AUTHOR_41: attempts > 11. */
    boolean rule41Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() > 11;
    }

    /** AUTHOR_42: amount >= 2500. */
    boolean rule42Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** AUTHOR_43: feeAmount < 10000. */
    boolean rule43FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** AUTHOR_44: ratePercent >= 12.69. */
    boolean rule44RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("12.69")) >= 0;
    }

    /** AUTHOR_45: priority < 29. */
    boolean rule45Priority(Authorisation authorisation) {
        return authorisation.getPriority() < 29;
    }

    /** AUTHOR_46: score >= 4. */
    boolean rule46Score(Authorisation authorisation) {
        return authorisation.getScore() >= 4;
    }

    /** AUTHOR_47: limitAmount > 250. */
    boolean rule47LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** AUTHOR_48: term > 26. */
    boolean rule48Term(Authorisation authorisation) {
        return authorisation.getTerm() > 26;
    }

    /** AUTHOR_49: attempts > 7. */
    boolean rule49Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() > 7;
    }

    /** AUTHOR_50: amount < 5000. */
    boolean rule50Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** AUTHOR_51: feeAmount >= 1000. */
    boolean rule51FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** AUTHOR_52: ratePercent < 0.97. */
    boolean rule52RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("0.97")) < 0;
    }

    /** AUTHOR_53: priority >= 37. */
    boolean rule53Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 37;
    }

    /** AUTHOR_54: score < 24. */
    boolean rule54Score(Authorisation authorisation) {
        return authorisation.getScore() < 24;
    }

    /** AUTHOR_55: limitAmount > 2500. */
    boolean rule55LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** AUTHOR_56: term >= 18. */
    boolean rule56Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 18;
    }

    /** AUTHOR_57: attempts >= 31. */
    boolean rule57Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 31;
    }

    /** AUTHOR_58: amount >= 1000. */
    boolean rule58Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** AUTHOR_59: feeAmount > 250. */
    boolean rule59FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** AUTHOR_60: ratePercent >= 21.0. */
    boolean rule60RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("21.0")) >= 0;
    }

    /** AUTHOR_61: priority < 17. */
    boolean rule61Priority(Authorisation authorisation) {
        return authorisation.getPriority() < 17;
    }

    /** AUTHOR_62: score > 33. */
    boolean rule62Score(Authorisation authorisation) {
        return authorisation.getScore() > 33;
    }

    /** AUTHOR_63: limitAmount >= 10000. */
    boolean rule63LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** AUTHOR_64: term < 37. */
    boolean rule64Term(Authorisation authorisation) {
        return authorisation.getTerm() < 37;
    }

    /** AUTHOR_65: attempts > 24. */
    boolean rule65Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() > 24;
    }

    /** AUTHOR_66: amount > 500. */
    boolean rule66Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** AUTHOR_67: feeAmount < 10000. */
    boolean rule67FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** AUTHOR_68: ratePercent > 22.38. */
    boolean rule68RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("22.38")) > 0;
    }

    /** AUTHOR_69: priority >= 8. */
    boolean rule69Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 8;
    }

    /** AUTHOR_70: score < 23. */
    boolean rule70Score(Authorisation authorisation) {
        return authorisation.getScore() < 23;
    }

    /** AUTHOR_71: limitAmount < 1000. */
    boolean rule71LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** AUTHOR_72: term < 21. */
    boolean rule72Term(Authorisation authorisation) {
        return authorisation.getTerm() < 21;
    }

    /** AUTHOR_73: attempts > 10. */
    boolean rule73Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() > 10;
    }

    /** AUTHOR_74: amount >= 2500. */
    boolean rule74Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** AUTHOR_75: feeAmount < 10000. */
    boolean rule75FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** AUTHOR_76: ratePercent < 3.99. */
    boolean rule76RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("3.99")) < 0;
    }

    /** AUTHOR_77: priority >= 36. */
    boolean rule77Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 36;
    }

    /** AUTHOR_78: score > 17. */
    boolean rule78Score(Authorisation authorisation) {
        return authorisation.getScore() > 17;
    }

    /** AUTHOR_79: limitAmount >= 1000. */
    boolean rule79LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** AUTHOR_80: term > 10. */
    boolean rule80Term(Authorisation authorisation) {
        return authorisation.getTerm() > 10;
    }

    /** AUTHOR_81: attempts < 6. */
    boolean rule81Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() < 6;
    }

    /** AUTHOR_82: amount >= 1000. */
    boolean rule82Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** AUTHOR_83: feeAmount > 250. */
    boolean rule83FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** AUTHOR_84: ratePercent < 28.35. */
    boolean rule84RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("28.35")) < 0;
    }

    /** AUTHOR_85: priority >= 40. */
    boolean rule85Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 40;
    }

    /** AUTHOR_86: score > 32. */
    boolean rule86Score(Authorisation authorisation) {
        return authorisation.getScore() > 32;
    }

    /** AUTHOR_87: limitAmount > 5000. */
    boolean rule87LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** AUTHOR_88: term < 34. */
    boolean rule88Term(Authorisation authorisation) {
        return authorisation.getTerm() < 34;
    }

    /** AUTHOR_89: attempts < 6. */
    boolean rule89Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() < 6;
    }

    /** AUTHOR_90: amount > 5000. */
    boolean rule90Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** AUTHOR_91: feeAmount > 500. */
    boolean rule91FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** AUTHOR_92: ratePercent >= 20.21. */
    boolean rule92RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("20.21")) >= 0;
    }

    /** AUTHOR_93: priority > 19. */
    boolean rule93Priority(Authorisation authorisation) {
        return authorisation.getPriority() > 19;
    }

    /** AUTHOR_94: score > 18. */
    boolean rule94Score(Authorisation authorisation) {
        return authorisation.getScore() > 18;
    }

    /** AUTHOR_95: limitAmount > 500. */
    boolean rule95LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** AUTHOR_96: term > 34. */
    boolean rule96Term(Authorisation authorisation) {
        return authorisation.getTerm() > 34;
    }

    /** AUTHOR_97: attempts >= 22. */
    boolean rule97Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 22;
    }
}

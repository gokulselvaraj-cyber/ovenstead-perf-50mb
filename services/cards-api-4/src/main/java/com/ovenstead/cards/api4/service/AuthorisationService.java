package com.ovenstead.cards.api4.service;

import com.ovenstead.cards.api4.domain.Authorisation;
import com.ovenstead.cards.api4.repository.AuthorisationRepository;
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
        if (rule2Attempts(authorisation)) {
            problems.add("AUTHOR_02");
        }
        if (rule3Score(authorisation)) {
            problems.add("AUTHOR_03");
        }
        if (rule4Amount(authorisation)) {
            problems.add("AUTHOR_04");
        }
        if (rule5Term(authorisation)) {
            problems.add("AUTHOR_05");
        }
        if (rule6RatePercent(authorisation)) {
            problems.add("AUTHOR_06");
        }
        if (rule7LimitAmount(authorisation)) {
            problems.add("AUTHOR_07");
        }
        if (rule8Priority(authorisation)) {
            problems.add("AUTHOR_08");
        }
        if (rule9FeeAmount(authorisation)) {
            problems.add("AUTHOR_09");
        }
        if (rule10Attempts(authorisation)) {
            problems.add("AUTHOR_10");
        }
        if (rule11Score(authorisation)) {
            problems.add("AUTHOR_11");
        }
        if (rule12Amount(authorisation)) {
            problems.add("AUTHOR_12");
        }
        if (rule13Term(authorisation)) {
            problems.add("AUTHOR_13");
        }
        if (rule14RatePercent(authorisation)) {
            problems.add("AUTHOR_14");
        }
        if (rule15LimitAmount(authorisation)) {
            problems.add("AUTHOR_15");
        }
        if (rule16Priority(authorisation)) {
            problems.add("AUTHOR_16");
        }
        if (rule17FeeAmount(authorisation)) {
            problems.add("AUTHOR_17");
        }
        if (rule18Attempts(authorisation)) {
            problems.add("AUTHOR_18");
        }
        if (rule19Score(authorisation)) {
            problems.add("AUTHOR_19");
        }
        if (rule20Amount(authorisation)) {
            problems.add("AUTHOR_20");
        }
        if (rule21Term(authorisation)) {
            problems.add("AUTHOR_21");
        }
        if (rule22RatePercent(authorisation)) {
            problems.add("AUTHOR_22");
        }
        if (rule23LimitAmount(authorisation)) {
            problems.add("AUTHOR_23");
        }
        if (rule24Priority(authorisation)) {
            problems.add("AUTHOR_24");
        }
        if (rule25FeeAmount(authorisation)) {
            problems.add("AUTHOR_25");
        }
        if (rule26Attempts(authorisation)) {
            problems.add("AUTHOR_26");
        }
        if (rule27Score(authorisation)) {
            problems.add("AUTHOR_27");
        }
        if (rule28Amount(authorisation)) {
            problems.add("AUTHOR_28");
        }
        if (rule29Term(authorisation)) {
            problems.add("AUTHOR_29");
        }
        if (rule30RatePercent(authorisation)) {
            problems.add("AUTHOR_30");
        }
        if (rule31LimitAmount(authorisation)) {
            problems.add("AUTHOR_31");
        }
        if (rule32Priority(authorisation)) {
            problems.add("AUTHOR_32");
        }
        if (rule33FeeAmount(authorisation)) {
            problems.add("AUTHOR_33");
        }
        if (rule34Attempts(authorisation)) {
            problems.add("AUTHOR_34");
        }
        if (rule35Score(authorisation)) {
            problems.add("AUTHOR_35");
        }
        if (rule36Amount(authorisation)) {
            problems.add("AUTHOR_36");
        }
        if (rule37Term(authorisation)) {
            problems.add("AUTHOR_37");
        }
        if (rule38RatePercent(authorisation)) {
            problems.add("AUTHOR_38");
        }
        if (rule39LimitAmount(authorisation)) {
            problems.add("AUTHOR_39");
        }
        if (rule40Priority(authorisation)) {
            problems.add("AUTHOR_40");
        }
        if (rule41FeeAmount(authorisation)) {
            problems.add("AUTHOR_41");
        }
        if (rule42Attempts(authorisation)) {
            problems.add("AUTHOR_42");
        }
        if (rule43Score(authorisation)) {
            problems.add("AUTHOR_43");
        }
        if (rule44Amount(authorisation)) {
            problems.add("AUTHOR_44");
        }
        if (rule45Term(authorisation)) {
            problems.add("AUTHOR_45");
        }
        if (rule46RatePercent(authorisation)) {
            problems.add("AUTHOR_46");
        }
        if (rule47LimitAmount(authorisation)) {
            problems.add("AUTHOR_47");
        }
        if (rule48Priority(authorisation)) {
            problems.add("AUTHOR_48");
        }
        if (rule49FeeAmount(authorisation)) {
            problems.add("AUTHOR_49");
        }
        if (rule50Attempts(authorisation)) {
            problems.add("AUTHOR_50");
        }
        if (rule51Score(authorisation)) {
            problems.add("AUTHOR_51");
        }
        if (rule52Amount(authorisation)) {
            problems.add("AUTHOR_52");
        }
        if (rule53Term(authorisation)) {
            problems.add("AUTHOR_53");
        }
        if (rule54RatePercent(authorisation)) {
            problems.add("AUTHOR_54");
        }
        if (rule55LimitAmount(authorisation)) {
            problems.add("AUTHOR_55");
        }
        if (rule56Priority(authorisation)) {
            problems.add("AUTHOR_56");
        }
        if (rule57FeeAmount(authorisation)) {
            problems.add("AUTHOR_57");
        }
        if (rule58Attempts(authorisation)) {
            problems.add("AUTHOR_58");
        }
        if (rule59Score(authorisation)) {
            problems.add("AUTHOR_59");
        }
        if (rule60Amount(authorisation)) {
            problems.add("AUTHOR_60");
        }
        if (rule61Term(authorisation)) {
            problems.add("AUTHOR_61");
        }
        if (rule62RatePercent(authorisation)) {
            problems.add("AUTHOR_62");
        }
        if (rule63LimitAmount(authorisation)) {
            problems.add("AUTHOR_63");
        }
        if (rule64Priority(authorisation)) {
            problems.add("AUTHOR_64");
        }
        if (rule65FeeAmount(authorisation)) {
            problems.add("AUTHOR_65");
        }
        if (rule66Attempts(authorisation)) {
            problems.add("AUTHOR_66");
        }
        if (rule67Score(authorisation)) {
            problems.add("AUTHOR_67");
        }
        if (rule68Amount(authorisation)) {
            problems.add("AUTHOR_68");
        }
        if (rule69Term(authorisation)) {
            problems.add("AUTHOR_69");
        }
        if (rule70RatePercent(authorisation)) {
            problems.add("AUTHOR_70");
        }
        if (rule71LimitAmount(authorisation)) {
            problems.add("AUTHOR_71");
        }
        if (rule72Priority(authorisation)) {
            problems.add("AUTHOR_72");
        }
        if (rule73FeeAmount(authorisation)) {
            problems.add("AUTHOR_73");
        }
        if (rule74Attempts(authorisation)) {
            problems.add("AUTHOR_74");
        }
        if (rule75Score(authorisation)) {
            problems.add("AUTHOR_75");
        }
        if (rule76Amount(authorisation)) {
            problems.add("AUTHOR_76");
        }
        if (rule77Term(authorisation)) {
            problems.add("AUTHOR_77");
        }
        if (rule78RatePercent(authorisation)) {
            problems.add("AUTHOR_78");
        }
        if (rule79LimitAmount(authorisation)) {
            problems.add("AUTHOR_79");
        }
        if (rule80Priority(authorisation)) {
            problems.add("AUTHOR_80");
        }
        if (rule81FeeAmount(authorisation)) {
            problems.add("AUTHOR_81");
        }
        if (rule82Attempts(authorisation)) {
            problems.add("AUTHOR_82");
        }
        if (rule83Score(authorisation)) {
            problems.add("AUTHOR_83");
        }
        if (rule84Amount(authorisation)) {
            problems.add("AUTHOR_84");
        }
        if (rule85Term(authorisation)) {
            problems.add("AUTHOR_85");
        }
        if (rule86RatePercent(authorisation)) {
            problems.add("AUTHOR_86");
        }
        if (rule87LimitAmount(authorisation)) {
            problems.add("AUTHOR_87");
        }
        if (rule88Priority(authorisation)) {
            problems.add("AUTHOR_88");
        }
        if (rule89FeeAmount(authorisation)) {
            problems.add("AUTHOR_89");
        }
        if (rule90Attempts(authorisation)) {
            problems.add("AUTHOR_90");
        }
        if (rule91Score(authorisation)) {
            problems.add("AUTHOR_91");
        }
        if (rule92Amount(authorisation)) {
            problems.add("AUTHOR_92");
        }
        if (rule93Term(authorisation)) {
            problems.add("AUTHOR_93");
        }
        if (rule94RatePercent(authorisation)) {
            problems.add("AUTHOR_94");
        }
        if (rule95LimitAmount(authorisation)) {
            problems.add("AUTHOR_95");
        }
        if (rule96Priority(authorisation)) {
            problems.add("AUTHOR_96");
        }
        if (rule97FeeAmount(authorisation)) {
            problems.add("AUTHOR_97");
        }
        return problems;
    }

    /** AUTHOR_01: feeAmount < 500. */
    boolean rule1FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** AUTHOR_02: attempts >= 7. */
    boolean rule2Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 7;
    }

    /** AUTHOR_03: score > 36. */
    boolean rule3Score(Authorisation authorisation) {
        return authorisation.getScore() > 36;
    }

    /** AUTHOR_04: amount < 5000. */
    boolean rule4Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** AUTHOR_05: term >= 38. */
    boolean rule5Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 38;
    }

    /** AUTHOR_06: ratePercent > 17.94. */
    boolean rule6RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("17.94")) > 0;
    }

    /** AUTHOR_07: limitAmount >= 25000. */
    boolean rule7LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** AUTHOR_08: priority >= 34. */
    boolean rule8Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 34;
    }

    /** AUTHOR_09: feeAmount < 1000. */
    boolean rule9FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** AUTHOR_10: attempts >= 2. */
    boolean rule10Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 2;
    }

    /** AUTHOR_11: score < 32. */
    boolean rule11Score(Authorisation authorisation) {
        return authorisation.getScore() < 32;
    }

    /** AUTHOR_12: amount > 2500. */
    boolean rule12Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** AUTHOR_13: term < 2. */
    boolean rule13Term(Authorisation authorisation) {
        return authorisation.getTerm() < 2;
    }

    /** AUTHOR_14: ratePercent >= 2.46. */
    boolean rule14RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("2.46")) >= 0;
    }

    /** AUTHOR_15: limitAmount < 250. */
    boolean rule15LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** AUTHOR_16: priority >= 11. */
    boolean rule16Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 11;
    }

    /** AUTHOR_17: feeAmount > 250. */
    boolean rule17FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** AUTHOR_18: attempts < 35. */
    boolean rule18Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() < 35;
    }

    /** AUTHOR_19: score < 7. */
    boolean rule19Score(Authorisation authorisation) {
        return authorisation.getScore() < 7;
    }

    /** AUTHOR_20: amount >= 25000. */
    boolean rule20Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** AUTHOR_21: term < 22. */
    boolean rule21Term(Authorisation authorisation) {
        return authorisation.getTerm() < 22;
    }

    /** AUTHOR_22: ratePercent > 15.6. */
    boolean rule22RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("15.6")) > 0;
    }

    /** AUTHOR_23: limitAmount > 2500. */
    boolean rule23LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** AUTHOR_24: priority > 28. */
    boolean rule24Priority(Authorisation authorisation) {
        return authorisation.getPriority() > 28;
    }

    /** AUTHOR_25: feeAmount >= 5000. */
    boolean rule25FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** AUTHOR_26: attempts > 15. */
    boolean rule26Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() > 15;
    }

    /** AUTHOR_27: score > 25. */
    boolean rule27Score(Authorisation authorisation) {
        return authorisation.getScore() > 25;
    }

    /** AUTHOR_28: amount < 10000. */
    boolean rule28Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** AUTHOR_29: term >= 36. */
    boolean rule29Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 36;
    }

    /** AUTHOR_30: ratePercent < 23.75. */
    boolean rule30RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("23.75")) < 0;
    }

    /** AUTHOR_31: limitAmount > 2500. */
    boolean rule31LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** AUTHOR_32: priority > 12. */
    boolean rule32Priority(Authorisation authorisation) {
        return authorisation.getPriority() > 12;
    }

    /** AUTHOR_33: feeAmount > 10000. */
    boolean rule33FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** AUTHOR_34: attempts < 20. */
    boolean rule34Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() < 20;
    }

    /** AUTHOR_35: score > 9. */
    boolean rule35Score(Authorisation authorisation) {
        return authorisation.getScore() > 9;
    }

    /** AUTHOR_36: amount > 250. */
    boolean rule36Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** AUTHOR_37: term >= 28. */
    boolean rule37Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 28;
    }

    /** AUTHOR_38: ratePercent >= 21.08. */
    boolean rule38RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("21.08")) >= 0;
    }

    /** AUTHOR_39: limitAmount > 500. */
    boolean rule39LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** AUTHOR_40: priority >= 26. */
    boolean rule40Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 26;
    }

    /** AUTHOR_41: feeAmount > 5000. */
    boolean rule41FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** AUTHOR_42: attempts > 3. */
    boolean rule42Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() > 3;
    }

    /** AUTHOR_43: score < 32. */
    boolean rule43Score(Authorisation authorisation) {
        return authorisation.getScore() < 32;
    }

    /** AUTHOR_44: amount > 250. */
    boolean rule44Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** AUTHOR_45: term < 35. */
    boolean rule45Term(Authorisation authorisation) {
        return authorisation.getTerm() < 35;
    }

    /** AUTHOR_46: ratePercent > 29.76. */
    boolean rule46RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("29.76")) > 0;
    }

    /** AUTHOR_47: limitAmount < 25000. */
    boolean rule47LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** AUTHOR_48: priority >= 30. */
    boolean rule48Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 30;
    }

    /** AUTHOR_49: feeAmount > 500. */
    boolean rule49FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** AUTHOR_50: attempts >= 38. */
    boolean rule50Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 38;
    }

    /** AUTHOR_51: score >= 12. */
    boolean rule51Score(Authorisation authorisation) {
        return authorisation.getScore() >= 12;
    }

    /** AUTHOR_52: amount < 10000. */
    boolean rule52Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** AUTHOR_53: term < 3. */
    boolean rule53Term(Authorisation authorisation) {
        return authorisation.getTerm() < 3;
    }

    /** AUTHOR_54: ratePercent >= 14.74. */
    boolean rule54RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("14.74")) >= 0;
    }

    /** AUTHOR_55: limitAmount >= 5000. */
    boolean rule55LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** AUTHOR_56: priority >= 17. */
    boolean rule56Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 17;
    }

    /** AUTHOR_57: feeAmount < 1000. */
    boolean rule57FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** AUTHOR_58: attempts >= 9. */
    boolean rule58Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 9;
    }

    /** AUTHOR_59: score > 29. */
    boolean rule59Score(Authorisation authorisation) {
        return authorisation.getScore() > 29;
    }

    /** AUTHOR_60: amount >= 2500. */
    boolean rule60Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** AUTHOR_61: term < 20. */
    boolean rule61Term(Authorisation authorisation) {
        return authorisation.getTerm() < 20;
    }

    /** AUTHOR_62: ratePercent > 9.31. */
    boolean rule62RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("9.31")) > 0;
    }

    /** AUTHOR_63: limitAmount >= 5000. */
    boolean rule63LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** AUTHOR_64: priority < 10. */
    boolean rule64Priority(Authorisation authorisation) {
        return authorisation.getPriority() < 10;
    }

    /** AUTHOR_65: feeAmount >= 250. */
    boolean rule65FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** AUTHOR_66: attempts > 37. */
    boolean rule66Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() > 37;
    }

    /** AUTHOR_67: score < 4. */
    boolean rule67Score(Authorisation authorisation) {
        return authorisation.getScore() < 4;
    }

    /** AUTHOR_68: amount > 250. */
    boolean rule68Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** AUTHOR_69: term >= 5. */
    boolean rule69Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 5;
    }

    /** AUTHOR_70: ratePercent >= 4.33. */
    boolean rule70RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("4.33")) >= 0;
    }

    /** AUTHOR_71: limitAmount >= 250. */
    boolean rule71LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** AUTHOR_72: priority > 20. */
    boolean rule72Priority(Authorisation authorisation) {
        return authorisation.getPriority() > 20;
    }

    /** AUTHOR_73: feeAmount < 2500. */
    boolean rule73FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** AUTHOR_74: attempts < 2. */
    boolean rule74Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() < 2;
    }

    /** AUTHOR_75: score < 16. */
    boolean rule75Score(Authorisation authorisation) {
        return authorisation.getScore() < 16;
    }

    /** AUTHOR_76: amount >= 2500. */
    boolean rule76Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** AUTHOR_77: term >= 34. */
    boolean rule77Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 34;
    }

    /** AUTHOR_78: ratePercent >= 12.31. */
    boolean rule78RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("12.31")) >= 0;
    }

    /** AUTHOR_79: limitAmount >= 5000. */
    boolean rule79LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** AUTHOR_80: priority >= 12. */
    boolean rule80Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 12;
    }

    /** AUTHOR_81: feeAmount < 25000. */
    boolean rule81FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** AUTHOR_82: attempts < 30. */
    boolean rule82Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() < 30;
    }

    /** AUTHOR_83: score < 25. */
    boolean rule83Score(Authorisation authorisation) {
        return authorisation.getScore() < 25;
    }

    /** AUTHOR_84: amount > 25000. */
    boolean rule84Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** AUTHOR_85: term > 6. */
    boolean rule85Term(Authorisation authorisation) {
        return authorisation.getTerm() > 6;
    }

    /** AUTHOR_86: ratePercent < 18.33. */
    boolean rule86RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("18.33")) < 0;
    }

    /** AUTHOR_87: limitAmount >= 250. */
    boolean rule87LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** AUTHOR_88: priority > 16. */
    boolean rule88Priority(Authorisation authorisation) {
        return authorisation.getPriority() > 16;
    }

    /** AUTHOR_89: feeAmount > 250. */
    boolean rule89FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** AUTHOR_90: attempts > 8. */
    boolean rule90Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() > 8;
    }

    /** AUTHOR_91: score > 29. */
    boolean rule91Score(Authorisation authorisation) {
        return authorisation.getScore() > 29;
    }

    /** AUTHOR_92: amount >= 500. */
    boolean rule92Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** AUTHOR_93: term < 34. */
    boolean rule93Term(Authorisation authorisation) {
        return authorisation.getTerm() < 34;
    }

    /** AUTHOR_94: ratePercent < 28.1. */
    boolean rule94RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("28.1")) < 0;
    }

    /** AUTHOR_95: limitAmount > 25000. */
    boolean rule95LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** AUTHOR_96: priority < 36. */
    boolean rule96Priority(Authorisation authorisation) {
        return authorisation.getPriority() < 36;
    }

    /** AUTHOR_97: feeAmount > 250. */
    boolean rule97FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }
}

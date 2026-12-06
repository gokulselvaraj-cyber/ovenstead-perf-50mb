package com.ovenstead.cards.admin2.service;

import com.ovenstead.cards.admin2.domain.Authorisation;
import com.ovenstead.cards.admin2.repository.AuthorisationRepository;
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
        if (rule1Term(authorisation)) {
            problems.add("AUTHOR_01");
        }
        if (rule2Score(authorisation)) {
            problems.add("AUTHOR_02");
        }
        if (rule3FeeAmount(authorisation)) {
            problems.add("AUTHOR_03");
        }
        if (rule4RatePercent(authorisation)) {
            problems.add("AUTHOR_04");
        }
        if (rule5Attempts(authorisation)) {
            problems.add("AUTHOR_05");
        }
        if (rule6Amount(authorisation)) {
            problems.add("AUTHOR_06");
        }
        if (rule7LimitAmount(authorisation)) {
            problems.add("AUTHOR_07");
        }
        if (rule8Priority(authorisation)) {
            problems.add("AUTHOR_08");
        }
        if (rule9Term(authorisation)) {
            problems.add("AUTHOR_09");
        }
        if (rule10Score(authorisation)) {
            problems.add("AUTHOR_10");
        }
        if (rule11FeeAmount(authorisation)) {
            problems.add("AUTHOR_11");
        }
        if (rule12RatePercent(authorisation)) {
            problems.add("AUTHOR_12");
        }
        if (rule13Attempts(authorisation)) {
            problems.add("AUTHOR_13");
        }
        if (rule14Amount(authorisation)) {
            problems.add("AUTHOR_14");
        }
        if (rule15LimitAmount(authorisation)) {
            problems.add("AUTHOR_15");
        }
        if (rule16Priority(authorisation)) {
            problems.add("AUTHOR_16");
        }
        if (rule17Term(authorisation)) {
            problems.add("AUTHOR_17");
        }
        if (rule18Score(authorisation)) {
            problems.add("AUTHOR_18");
        }
        if (rule19FeeAmount(authorisation)) {
            problems.add("AUTHOR_19");
        }
        if (rule20RatePercent(authorisation)) {
            problems.add("AUTHOR_20");
        }
        if (rule21Attempts(authorisation)) {
            problems.add("AUTHOR_21");
        }
        if (rule22Amount(authorisation)) {
            problems.add("AUTHOR_22");
        }
        if (rule23LimitAmount(authorisation)) {
            problems.add("AUTHOR_23");
        }
        if (rule24Priority(authorisation)) {
            problems.add("AUTHOR_24");
        }
        if (rule25Term(authorisation)) {
            problems.add("AUTHOR_25");
        }
        if (rule26Score(authorisation)) {
            problems.add("AUTHOR_26");
        }
        if (rule27FeeAmount(authorisation)) {
            problems.add("AUTHOR_27");
        }
        if (rule28RatePercent(authorisation)) {
            problems.add("AUTHOR_28");
        }
        if (rule29Attempts(authorisation)) {
            problems.add("AUTHOR_29");
        }
        if (rule30Amount(authorisation)) {
            problems.add("AUTHOR_30");
        }
        if (rule31LimitAmount(authorisation)) {
            problems.add("AUTHOR_31");
        }
        if (rule32Priority(authorisation)) {
            problems.add("AUTHOR_32");
        }
        if (rule33Term(authorisation)) {
            problems.add("AUTHOR_33");
        }
        if (rule34Score(authorisation)) {
            problems.add("AUTHOR_34");
        }
        if (rule35FeeAmount(authorisation)) {
            problems.add("AUTHOR_35");
        }
        if (rule36RatePercent(authorisation)) {
            problems.add("AUTHOR_36");
        }
        if (rule37Attempts(authorisation)) {
            problems.add("AUTHOR_37");
        }
        if (rule38Amount(authorisation)) {
            problems.add("AUTHOR_38");
        }
        if (rule39LimitAmount(authorisation)) {
            problems.add("AUTHOR_39");
        }
        if (rule40Priority(authorisation)) {
            problems.add("AUTHOR_40");
        }
        if (rule41Term(authorisation)) {
            problems.add("AUTHOR_41");
        }
        if (rule42Score(authorisation)) {
            problems.add("AUTHOR_42");
        }
        if (rule43FeeAmount(authorisation)) {
            problems.add("AUTHOR_43");
        }
        if (rule44RatePercent(authorisation)) {
            problems.add("AUTHOR_44");
        }
        if (rule45Attempts(authorisation)) {
            problems.add("AUTHOR_45");
        }
        if (rule46Amount(authorisation)) {
            problems.add("AUTHOR_46");
        }
        if (rule47LimitAmount(authorisation)) {
            problems.add("AUTHOR_47");
        }
        if (rule48Priority(authorisation)) {
            problems.add("AUTHOR_48");
        }
        if (rule49Term(authorisation)) {
            problems.add("AUTHOR_49");
        }
        if (rule50Score(authorisation)) {
            problems.add("AUTHOR_50");
        }
        if (rule51FeeAmount(authorisation)) {
            problems.add("AUTHOR_51");
        }
        if (rule52RatePercent(authorisation)) {
            problems.add("AUTHOR_52");
        }
        if (rule53Attempts(authorisation)) {
            problems.add("AUTHOR_53");
        }
        if (rule54Amount(authorisation)) {
            problems.add("AUTHOR_54");
        }
        if (rule55LimitAmount(authorisation)) {
            problems.add("AUTHOR_55");
        }
        if (rule56Priority(authorisation)) {
            problems.add("AUTHOR_56");
        }
        if (rule57Term(authorisation)) {
            problems.add("AUTHOR_57");
        }
        if (rule58Score(authorisation)) {
            problems.add("AUTHOR_58");
        }
        if (rule59FeeAmount(authorisation)) {
            problems.add("AUTHOR_59");
        }
        if (rule60RatePercent(authorisation)) {
            problems.add("AUTHOR_60");
        }
        if (rule61Attempts(authorisation)) {
            problems.add("AUTHOR_61");
        }
        if (rule62Amount(authorisation)) {
            problems.add("AUTHOR_62");
        }
        if (rule63LimitAmount(authorisation)) {
            problems.add("AUTHOR_63");
        }
        if (rule64Priority(authorisation)) {
            problems.add("AUTHOR_64");
        }
        if (rule65Term(authorisation)) {
            problems.add("AUTHOR_65");
        }
        if (rule66Score(authorisation)) {
            problems.add("AUTHOR_66");
        }
        if (rule67FeeAmount(authorisation)) {
            problems.add("AUTHOR_67");
        }
        if (rule68RatePercent(authorisation)) {
            problems.add("AUTHOR_68");
        }
        if (rule69Attempts(authorisation)) {
            problems.add("AUTHOR_69");
        }
        if (rule70Amount(authorisation)) {
            problems.add("AUTHOR_70");
        }
        if (rule71LimitAmount(authorisation)) {
            problems.add("AUTHOR_71");
        }
        if (rule72Priority(authorisation)) {
            problems.add("AUTHOR_72");
        }
        if (rule73Term(authorisation)) {
            problems.add("AUTHOR_73");
        }
        if (rule74Score(authorisation)) {
            problems.add("AUTHOR_74");
        }
        if (rule75FeeAmount(authorisation)) {
            problems.add("AUTHOR_75");
        }
        if (rule76RatePercent(authorisation)) {
            problems.add("AUTHOR_76");
        }
        if (rule77Attempts(authorisation)) {
            problems.add("AUTHOR_77");
        }
        if (rule78Amount(authorisation)) {
            problems.add("AUTHOR_78");
        }
        if (rule79LimitAmount(authorisation)) {
            problems.add("AUTHOR_79");
        }
        if (rule80Priority(authorisation)) {
            problems.add("AUTHOR_80");
        }
        if (rule81Term(authorisation)) {
            problems.add("AUTHOR_81");
        }
        if (rule82Score(authorisation)) {
            problems.add("AUTHOR_82");
        }
        if (rule83FeeAmount(authorisation)) {
            problems.add("AUTHOR_83");
        }
        if (rule84RatePercent(authorisation)) {
            problems.add("AUTHOR_84");
        }
        if (rule85Attempts(authorisation)) {
            problems.add("AUTHOR_85");
        }
        if (rule86Amount(authorisation)) {
            problems.add("AUTHOR_86");
        }
        if (rule87LimitAmount(authorisation)) {
            problems.add("AUTHOR_87");
        }
        if (rule88Priority(authorisation)) {
            problems.add("AUTHOR_88");
        }
        if (rule89Term(authorisation)) {
            problems.add("AUTHOR_89");
        }
        if (rule90Score(authorisation)) {
            problems.add("AUTHOR_90");
        }
        if (rule91FeeAmount(authorisation)) {
            problems.add("AUTHOR_91");
        }
        if (rule92RatePercent(authorisation)) {
            problems.add("AUTHOR_92");
        }
        if (rule93Attempts(authorisation)) {
            problems.add("AUTHOR_93");
        }
        if (rule94Amount(authorisation)) {
            problems.add("AUTHOR_94");
        }
        if (rule95LimitAmount(authorisation)) {
            problems.add("AUTHOR_95");
        }
        if (rule96Priority(authorisation)) {
            problems.add("AUTHOR_96");
        }
        if (rule97Term(authorisation)) {
            problems.add("AUTHOR_97");
        }
        return problems;
    }

    /** AUTHOR_01: term >= 37. */
    boolean rule1Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 37;
    }

    /** AUTHOR_02: score >= 6. */
    boolean rule2Score(Authorisation authorisation) {
        return authorisation.getScore() >= 6;
    }

    /** AUTHOR_03: feeAmount < 2500. */
    boolean rule3FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** AUTHOR_04: ratePercent < 15.38. */
    boolean rule4RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("15.38")) < 0;
    }

    /** AUTHOR_05: attempts > 33. */
    boolean rule5Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() > 33;
    }

    /** AUTHOR_06: amount < 5000. */
    boolean rule6Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** AUTHOR_07: limitAmount < 25000. */
    boolean rule7LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** AUTHOR_08: priority >= 24. */
    boolean rule8Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 24;
    }

    /** AUTHOR_09: term >= 13. */
    boolean rule9Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 13;
    }

    /** AUTHOR_10: score < 10. */
    boolean rule10Score(Authorisation authorisation) {
        return authorisation.getScore() < 10;
    }

    /** AUTHOR_11: feeAmount >= 500. */
    boolean rule11FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** AUTHOR_12: ratePercent < 9.39. */
    boolean rule12RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("9.39")) < 0;
    }

    /** AUTHOR_13: attempts >= 40. */
    boolean rule13Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 40;
    }

    /** AUTHOR_14: amount < 1000. */
    boolean rule14Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** AUTHOR_15: limitAmount >= 2500. */
    boolean rule15LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** AUTHOR_16: priority < 38. */
    boolean rule16Priority(Authorisation authorisation) {
        return authorisation.getPriority() < 38;
    }

    /** AUTHOR_17: term >= 40. */
    boolean rule17Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 40;
    }

    /** AUTHOR_18: score >= 23. */
    boolean rule18Score(Authorisation authorisation) {
        return authorisation.getScore() >= 23;
    }

    /** AUTHOR_19: feeAmount < 1000. */
    boolean rule19FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** AUTHOR_20: ratePercent > 1.9. */
    boolean rule20RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("1.9")) > 0;
    }

    /** AUTHOR_21: attempts >= 40. */
    boolean rule21Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 40;
    }

    /** AUTHOR_22: amount >= 1000. */
    boolean rule22Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** AUTHOR_23: limitAmount >= 25000. */
    boolean rule23LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** AUTHOR_24: priority > 28. */
    boolean rule24Priority(Authorisation authorisation) {
        return authorisation.getPriority() > 28;
    }

    /** AUTHOR_25: term < 5. */
    boolean rule25Term(Authorisation authorisation) {
        return authorisation.getTerm() < 5;
    }

    /** AUTHOR_26: score >= 12. */
    boolean rule26Score(Authorisation authorisation) {
        return authorisation.getScore() >= 12;
    }

    /** AUTHOR_27: feeAmount >= 250. */
    boolean rule27FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** AUTHOR_28: ratePercent >= 16.33. */
    boolean rule28RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("16.33")) >= 0;
    }

    /** AUTHOR_29: attempts >= 23. */
    boolean rule29Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 23;
    }

    /** AUTHOR_30: amount < 500. */
    boolean rule30Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** AUTHOR_31: limitAmount > 1000. */
    boolean rule31LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** AUTHOR_32: priority >= 39. */
    boolean rule32Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 39;
    }

    /** AUTHOR_33: term < 28. */
    boolean rule33Term(Authorisation authorisation) {
        return authorisation.getTerm() < 28;
    }

    /** AUTHOR_34: score >= 20. */
    boolean rule34Score(Authorisation authorisation) {
        return authorisation.getScore() >= 20;
    }

    /** AUTHOR_35: feeAmount < 10000. */
    boolean rule35FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** AUTHOR_36: ratePercent < 21.45. */
    boolean rule36RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("21.45")) < 0;
    }

    /** AUTHOR_37: attempts < 40. */
    boolean rule37Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() < 40;
    }

    /** AUTHOR_38: amount < 250. */
    boolean rule38Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** AUTHOR_39: limitAmount < 10000. */
    boolean rule39LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** AUTHOR_40: priority < 29. */
    boolean rule40Priority(Authorisation authorisation) {
        return authorisation.getPriority() < 29;
    }

    /** AUTHOR_41: term >= 26. */
    boolean rule41Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 26;
    }

    /** AUTHOR_42: score >= 22. */
    boolean rule42Score(Authorisation authorisation) {
        return authorisation.getScore() >= 22;
    }

    /** AUTHOR_43: feeAmount >= 2500. */
    boolean rule43FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** AUTHOR_44: ratePercent >= 20.41. */
    boolean rule44RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("20.41")) >= 0;
    }

    /** AUTHOR_45: attempts < 14. */
    boolean rule45Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() < 14;
    }

    /** AUTHOR_46: amount >= 5000. */
    boolean rule46Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** AUTHOR_47: limitAmount < 5000. */
    boolean rule47LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** AUTHOR_48: priority >= 40. */
    boolean rule48Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 40;
    }

    /** AUTHOR_49: term >= 36. */
    boolean rule49Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 36;
    }

    /** AUTHOR_50: score < 10. */
    boolean rule50Score(Authorisation authorisation) {
        return authorisation.getScore() < 10;
    }

    /** AUTHOR_51: feeAmount >= 1000. */
    boolean rule51FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** AUTHOR_52: ratePercent < 8.73. */
    boolean rule52RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("8.73")) < 0;
    }

    /** AUTHOR_53: attempts > 6. */
    boolean rule53Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() > 6;
    }

    /** AUTHOR_54: amount >= 500. */
    boolean rule54Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** AUTHOR_55: limitAmount >= 1000. */
    boolean rule55LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** AUTHOR_56: priority > 39. */
    boolean rule56Priority(Authorisation authorisation) {
        return authorisation.getPriority() > 39;
    }

    /** AUTHOR_57: term < 37. */
    boolean rule57Term(Authorisation authorisation) {
        return authorisation.getTerm() < 37;
    }

    /** AUTHOR_58: score < 2. */
    boolean rule58Score(Authorisation authorisation) {
        return authorisation.getScore() < 2;
    }

    /** AUTHOR_59: feeAmount < 25000. */
    boolean rule59FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** AUTHOR_60: ratePercent >= 27.19. */
    boolean rule60RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("27.19")) >= 0;
    }

    /** AUTHOR_61: attempts < 25. */
    boolean rule61Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() < 25;
    }

    /** AUTHOR_62: amount > 1000. */
    boolean rule62Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** AUTHOR_63: limitAmount < 10000. */
    boolean rule63LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** AUTHOR_64: priority >= 22. */
    boolean rule64Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 22;
    }

    /** AUTHOR_65: term < 33. */
    boolean rule65Term(Authorisation authorisation) {
        return authorisation.getTerm() < 33;
    }

    /** AUTHOR_66: score < 12. */
    boolean rule66Score(Authorisation authorisation) {
        return authorisation.getScore() < 12;
    }

    /** AUTHOR_67: feeAmount >= 500. */
    boolean rule67FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** AUTHOR_68: ratePercent < 15.74. */
    boolean rule68RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("15.74")) < 0;
    }

    /** AUTHOR_69: attempts < 34. */
    boolean rule69Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() < 34;
    }

    /** AUTHOR_70: amount < 10000. */
    boolean rule70Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** AUTHOR_71: limitAmount >= 5000. */
    boolean rule71LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** AUTHOR_72: priority > 7. */
    boolean rule72Priority(Authorisation authorisation) {
        return authorisation.getPriority() > 7;
    }

    /** AUTHOR_73: term >= 7. */
    boolean rule73Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 7;
    }

    /** AUTHOR_74: score < 36. */
    boolean rule74Score(Authorisation authorisation) {
        return authorisation.getScore() < 36;
    }

    /** AUTHOR_75: feeAmount >= 25000. */
    boolean rule75FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** AUTHOR_76: ratePercent < 25.68. */
    boolean rule76RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("25.68")) < 0;
    }

    /** AUTHOR_77: attempts > 9. */
    boolean rule77Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() > 9;
    }

    /** AUTHOR_78: amount > 10000. */
    boolean rule78Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** AUTHOR_79: limitAmount < 10000. */
    boolean rule79LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** AUTHOR_80: priority > 33. */
    boolean rule80Priority(Authorisation authorisation) {
        return authorisation.getPriority() > 33;
    }

    /** AUTHOR_81: term > 40. */
    boolean rule81Term(Authorisation authorisation) {
        return authorisation.getTerm() > 40;
    }

    /** AUTHOR_82: score < 23. */
    boolean rule82Score(Authorisation authorisation) {
        return authorisation.getScore() < 23;
    }

    /** AUTHOR_83: feeAmount >= 1000. */
    boolean rule83FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** AUTHOR_84: ratePercent >= 19.02. */
    boolean rule84RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("19.02")) >= 0;
    }

    /** AUTHOR_85: attempts >= 12. */
    boolean rule85Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 12;
    }

    /** AUTHOR_86: amount < 10000. */
    boolean rule86Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** AUTHOR_87: limitAmount < 5000. */
    boolean rule87LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** AUTHOR_88: priority < 4. */
    boolean rule88Priority(Authorisation authorisation) {
        return authorisation.getPriority() < 4;
    }

    /** AUTHOR_89: term < 7. */
    boolean rule89Term(Authorisation authorisation) {
        return authorisation.getTerm() < 7;
    }

    /** AUTHOR_90: score >= 16. */
    boolean rule90Score(Authorisation authorisation) {
        return authorisation.getScore() >= 16;
    }

    /** AUTHOR_91: feeAmount >= 250. */
    boolean rule91FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** AUTHOR_92: ratePercent > 23.6. */
    boolean rule92RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("23.6")) > 0;
    }

    /** AUTHOR_93: attempts >= 18. */
    boolean rule93Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 18;
    }

    /** AUTHOR_94: amount > 10000. */
    boolean rule94Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** AUTHOR_95: limitAmount > 2500. */
    boolean rule95LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** AUTHOR_96: priority >= 27. */
    boolean rule96Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 27;
    }

    /** AUTHOR_97: term >= 32. */
    boolean rule97Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 32;
    }
}

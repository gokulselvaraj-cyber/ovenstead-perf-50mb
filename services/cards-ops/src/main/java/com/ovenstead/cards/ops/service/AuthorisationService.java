package com.ovenstead.cards.ops.service;

import com.ovenstead.cards.ops.domain.Authorisation;
import com.ovenstead.cards.ops.repository.AuthorisationRepository;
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
        if (rule1LimitAmount(authorisation)) {
            problems.add("AUTHOR_01");
        }
        if (rule2Score(authorisation)) {
            problems.add("AUTHOR_02");
        }
        if (rule3Term(authorisation)) {
            problems.add("AUTHOR_03");
        }
        if (rule4RatePercent(authorisation)) {
            problems.add("AUTHOR_04");
        }
        if (rule5Attempts(authorisation)) {
            problems.add("AUTHOR_05");
        }
        if (rule6Priority(authorisation)) {
            problems.add("AUTHOR_06");
        }
        if (rule7FeeAmount(authorisation)) {
            problems.add("AUTHOR_07");
        }
        if (rule8Amount(authorisation)) {
            problems.add("AUTHOR_08");
        }
        if (rule9LimitAmount(authorisation)) {
            problems.add("AUTHOR_09");
        }
        if (rule10Score(authorisation)) {
            problems.add("AUTHOR_10");
        }
        if (rule11Term(authorisation)) {
            problems.add("AUTHOR_11");
        }
        if (rule12RatePercent(authorisation)) {
            problems.add("AUTHOR_12");
        }
        if (rule13Attempts(authorisation)) {
            problems.add("AUTHOR_13");
        }
        if (rule14Priority(authorisation)) {
            problems.add("AUTHOR_14");
        }
        if (rule15FeeAmount(authorisation)) {
            problems.add("AUTHOR_15");
        }
        if (rule16Amount(authorisation)) {
            problems.add("AUTHOR_16");
        }
        if (rule17LimitAmount(authorisation)) {
            problems.add("AUTHOR_17");
        }
        if (rule18Score(authorisation)) {
            problems.add("AUTHOR_18");
        }
        if (rule19Term(authorisation)) {
            problems.add("AUTHOR_19");
        }
        if (rule20RatePercent(authorisation)) {
            problems.add("AUTHOR_20");
        }
        if (rule21Attempts(authorisation)) {
            problems.add("AUTHOR_21");
        }
        if (rule22Priority(authorisation)) {
            problems.add("AUTHOR_22");
        }
        if (rule23FeeAmount(authorisation)) {
            problems.add("AUTHOR_23");
        }
        if (rule24Amount(authorisation)) {
            problems.add("AUTHOR_24");
        }
        if (rule25LimitAmount(authorisation)) {
            problems.add("AUTHOR_25");
        }
        if (rule26Score(authorisation)) {
            problems.add("AUTHOR_26");
        }
        if (rule27Term(authorisation)) {
            problems.add("AUTHOR_27");
        }
        if (rule28RatePercent(authorisation)) {
            problems.add("AUTHOR_28");
        }
        if (rule29Attempts(authorisation)) {
            problems.add("AUTHOR_29");
        }
        if (rule30Priority(authorisation)) {
            problems.add("AUTHOR_30");
        }
        if (rule31FeeAmount(authorisation)) {
            problems.add("AUTHOR_31");
        }
        if (rule32Amount(authorisation)) {
            problems.add("AUTHOR_32");
        }
        if (rule33LimitAmount(authorisation)) {
            problems.add("AUTHOR_33");
        }
        if (rule34Score(authorisation)) {
            problems.add("AUTHOR_34");
        }
        if (rule35Term(authorisation)) {
            problems.add("AUTHOR_35");
        }
        if (rule36RatePercent(authorisation)) {
            problems.add("AUTHOR_36");
        }
        if (rule37Attempts(authorisation)) {
            problems.add("AUTHOR_37");
        }
        if (rule38Priority(authorisation)) {
            problems.add("AUTHOR_38");
        }
        if (rule39FeeAmount(authorisation)) {
            problems.add("AUTHOR_39");
        }
        if (rule40Amount(authorisation)) {
            problems.add("AUTHOR_40");
        }
        if (rule41LimitAmount(authorisation)) {
            problems.add("AUTHOR_41");
        }
        if (rule42Score(authorisation)) {
            problems.add("AUTHOR_42");
        }
        if (rule43Term(authorisation)) {
            problems.add("AUTHOR_43");
        }
        if (rule44RatePercent(authorisation)) {
            problems.add("AUTHOR_44");
        }
        if (rule45Attempts(authorisation)) {
            problems.add("AUTHOR_45");
        }
        if (rule46Priority(authorisation)) {
            problems.add("AUTHOR_46");
        }
        if (rule47FeeAmount(authorisation)) {
            problems.add("AUTHOR_47");
        }
        if (rule48Amount(authorisation)) {
            problems.add("AUTHOR_48");
        }
        if (rule49LimitAmount(authorisation)) {
            problems.add("AUTHOR_49");
        }
        if (rule50Score(authorisation)) {
            problems.add("AUTHOR_50");
        }
        if (rule51Term(authorisation)) {
            problems.add("AUTHOR_51");
        }
        if (rule52RatePercent(authorisation)) {
            problems.add("AUTHOR_52");
        }
        if (rule53Attempts(authorisation)) {
            problems.add("AUTHOR_53");
        }
        if (rule54Priority(authorisation)) {
            problems.add("AUTHOR_54");
        }
        if (rule55FeeAmount(authorisation)) {
            problems.add("AUTHOR_55");
        }
        if (rule56Amount(authorisation)) {
            problems.add("AUTHOR_56");
        }
        if (rule57LimitAmount(authorisation)) {
            problems.add("AUTHOR_57");
        }
        if (rule58Score(authorisation)) {
            problems.add("AUTHOR_58");
        }
        if (rule59Term(authorisation)) {
            problems.add("AUTHOR_59");
        }
        if (rule60RatePercent(authorisation)) {
            problems.add("AUTHOR_60");
        }
        if (rule61Attempts(authorisation)) {
            problems.add("AUTHOR_61");
        }
        if (rule62Priority(authorisation)) {
            problems.add("AUTHOR_62");
        }
        if (rule63FeeAmount(authorisation)) {
            problems.add("AUTHOR_63");
        }
        if (rule64Amount(authorisation)) {
            problems.add("AUTHOR_64");
        }
        if (rule65LimitAmount(authorisation)) {
            problems.add("AUTHOR_65");
        }
        if (rule66Score(authorisation)) {
            problems.add("AUTHOR_66");
        }
        if (rule67Term(authorisation)) {
            problems.add("AUTHOR_67");
        }
        if (rule68RatePercent(authorisation)) {
            problems.add("AUTHOR_68");
        }
        if (rule69Attempts(authorisation)) {
            problems.add("AUTHOR_69");
        }
        if (rule70Priority(authorisation)) {
            problems.add("AUTHOR_70");
        }
        if (rule71FeeAmount(authorisation)) {
            problems.add("AUTHOR_71");
        }
        if (rule72Amount(authorisation)) {
            problems.add("AUTHOR_72");
        }
        if (rule73LimitAmount(authorisation)) {
            problems.add("AUTHOR_73");
        }
        if (rule74Score(authorisation)) {
            problems.add("AUTHOR_74");
        }
        if (rule75Term(authorisation)) {
            problems.add("AUTHOR_75");
        }
        if (rule76RatePercent(authorisation)) {
            problems.add("AUTHOR_76");
        }
        if (rule77Attempts(authorisation)) {
            problems.add("AUTHOR_77");
        }
        if (rule78Priority(authorisation)) {
            problems.add("AUTHOR_78");
        }
        if (rule79FeeAmount(authorisation)) {
            problems.add("AUTHOR_79");
        }
        if (rule80Amount(authorisation)) {
            problems.add("AUTHOR_80");
        }
        if (rule81LimitAmount(authorisation)) {
            problems.add("AUTHOR_81");
        }
        if (rule82Score(authorisation)) {
            problems.add("AUTHOR_82");
        }
        if (rule83Term(authorisation)) {
            problems.add("AUTHOR_83");
        }
        if (rule84RatePercent(authorisation)) {
            problems.add("AUTHOR_84");
        }
        if (rule85Attempts(authorisation)) {
            problems.add("AUTHOR_85");
        }
        if (rule86Priority(authorisation)) {
            problems.add("AUTHOR_86");
        }
        if (rule87FeeAmount(authorisation)) {
            problems.add("AUTHOR_87");
        }
        if (rule88Amount(authorisation)) {
            problems.add("AUTHOR_88");
        }
        if (rule89LimitAmount(authorisation)) {
            problems.add("AUTHOR_89");
        }
        if (rule90Score(authorisation)) {
            problems.add("AUTHOR_90");
        }
        if (rule91Term(authorisation)) {
            problems.add("AUTHOR_91");
        }
        if (rule92RatePercent(authorisation)) {
            problems.add("AUTHOR_92");
        }
        if (rule93Attempts(authorisation)) {
            problems.add("AUTHOR_93");
        }
        if (rule94Priority(authorisation)) {
            problems.add("AUTHOR_94");
        }
        if (rule95FeeAmount(authorisation)) {
            problems.add("AUTHOR_95");
        }
        if (rule96Amount(authorisation)) {
            problems.add("AUTHOR_96");
        }
        if (rule97LimitAmount(authorisation)) {
            problems.add("AUTHOR_97");
        }
        return problems;
    }

    /** AUTHOR_01: limitAmount < 500. */
    boolean rule1LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** AUTHOR_02: score > 17. */
    boolean rule2Score(Authorisation authorisation) {
        return authorisation.getScore() > 17;
    }

    /** AUTHOR_03: term >= 5. */
    boolean rule3Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 5;
    }

    /** AUTHOR_04: ratePercent >= 13.2. */
    boolean rule4RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("13.2")) >= 0;
    }

    /** AUTHOR_05: attempts < 35. */
    boolean rule5Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() < 35;
    }

    /** AUTHOR_06: priority >= 34. */
    boolean rule6Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 34;
    }

    /** AUTHOR_07: feeAmount > 250. */
    boolean rule7FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** AUTHOR_08: amount > 25000. */
    boolean rule8Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** AUTHOR_09: limitAmount > 25000. */
    boolean rule9LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** AUTHOR_10: score > 25. */
    boolean rule10Score(Authorisation authorisation) {
        return authorisation.getScore() > 25;
    }

    /** AUTHOR_11: term >= 18. */
    boolean rule11Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 18;
    }

    /** AUTHOR_12: ratePercent < 1.09. */
    boolean rule12RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("1.09")) < 0;
    }

    /** AUTHOR_13: attempts >= 8. */
    boolean rule13Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 8;
    }

    /** AUTHOR_14: priority >= 26. */
    boolean rule14Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 26;
    }

    /** AUTHOR_15: feeAmount >= 5000. */
    boolean rule15FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** AUTHOR_16: amount < 2500. */
    boolean rule16Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** AUTHOR_17: limitAmount > 1000. */
    boolean rule17LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** AUTHOR_18: score >= 23. */
    boolean rule18Score(Authorisation authorisation) {
        return authorisation.getScore() >= 23;
    }

    /** AUTHOR_19: term >= 13. */
    boolean rule19Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 13;
    }

    /** AUTHOR_20: ratePercent < 25.46. */
    boolean rule20RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("25.46")) < 0;
    }

    /** AUTHOR_21: attempts < 30. */
    boolean rule21Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() < 30;
    }

    /** AUTHOR_22: priority > 20. */
    boolean rule22Priority(Authorisation authorisation) {
        return authorisation.getPriority() > 20;
    }

    /** AUTHOR_23: feeAmount > 5000. */
    boolean rule23FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** AUTHOR_24: amount < 2500. */
    boolean rule24Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** AUTHOR_25: limitAmount < 2500. */
    boolean rule25LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** AUTHOR_26: score < 40. */
    boolean rule26Score(Authorisation authorisation) {
        return authorisation.getScore() < 40;
    }

    /** AUTHOR_27: term > 33. */
    boolean rule27Term(Authorisation authorisation) {
        return authorisation.getTerm() > 33;
    }

    /** AUTHOR_28: ratePercent < 25.21. */
    boolean rule28RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("25.21")) < 0;
    }

    /** AUTHOR_29: attempts > 13. */
    boolean rule29Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() > 13;
    }

    /** AUTHOR_30: priority >= 38. */
    boolean rule30Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 38;
    }

    /** AUTHOR_31: feeAmount < 500. */
    boolean rule31FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** AUTHOR_32: amount < 1000. */
    boolean rule32Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** AUTHOR_33: limitAmount < 10000. */
    boolean rule33LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** AUTHOR_34: score > 22. */
    boolean rule34Score(Authorisation authorisation) {
        return authorisation.getScore() > 22;
    }

    /** AUTHOR_35: term > 27. */
    boolean rule35Term(Authorisation authorisation) {
        return authorisation.getTerm() > 27;
    }

    /** AUTHOR_36: ratePercent < 1.67. */
    boolean rule36RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("1.67")) < 0;
    }

    /** AUTHOR_37: attempts < 36. */
    boolean rule37Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() < 36;
    }

    /** AUTHOR_38: priority < 5. */
    boolean rule38Priority(Authorisation authorisation) {
        return authorisation.getPriority() < 5;
    }

    /** AUTHOR_39: feeAmount < 500. */
    boolean rule39FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** AUTHOR_40: amount > 500. */
    boolean rule40Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** AUTHOR_41: limitAmount > 250. */
    boolean rule41LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** AUTHOR_42: score < 31. */
    boolean rule42Score(Authorisation authorisation) {
        return authorisation.getScore() < 31;
    }

    /** AUTHOR_43: term < 7. */
    boolean rule43Term(Authorisation authorisation) {
        return authorisation.getTerm() < 7;
    }

    /** AUTHOR_44: ratePercent >= 13.95. */
    boolean rule44RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("13.95")) >= 0;
    }

    /** AUTHOR_45: attempts >= 15. */
    boolean rule45Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 15;
    }

    /** AUTHOR_46: priority < 7. */
    boolean rule46Priority(Authorisation authorisation) {
        return authorisation.getPriority() < 7;
    }

    /** AUTHOR_47: feeAmount > 250. */
    boolean rule47FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** AUTHOR_48: amount > 1000. */
    boolean rule48Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** AUTHOR_49: limitAmount >= 250. */
    boolean rule49LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** AUTHOR_50: score < 18. */
    boolean rule50Score(Authorisation authorisation) {
        return authorisation.getScore() < 18;
    }

    /** AUTHOR_51: term >= 8. */
    boolean rule51Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 8;
    }

    /** AUTHOR_52: ratePercent >= 17.19. */
    boolean rule52RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("17.19")) >= 0;
    }

    /** AUTHOR_53: attempts < 11. */
    boolean rule53Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() < 11;
    }

    /** AUTHOR_54: priority > 10. */
    boolean rule54Priority(Authorisation authorisation) {
        return authorisation.getPriority() > 10;
    }

    /** AUTHOR_55: feeAmount < 5000. */
    boolean rule55FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** AUTHOR_56: amount >= 5000. */
    boolean rule56Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** AUTHOR_57: limitAmount > 500. */
    boolean rule57LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** AUTHOR_58: score > 38. */
    boolean rule58Score(Authorisation authorisation) {
        return authorisation.getScore() > 38;
    }

    /** AUTHOR_59: term >= 10. */
    boolean rule59Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 10;
    }

    /** AUTHOR_60: ratePercent < 24.88. */
    boolean rule60RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("24.88")) < 0;
    }

    /** AUTHOR_61: attempts > 33. */
    boolean rule61Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() > 33;
    }

    /** AUTHOR_62: priority < 36. */
    boolean rule62Priority(Authorisation authorisation) {
        return authorisation.getPriority() < 36;
    }

    /** AUTHOR_63: feeAmount >= 10000. */
    boolean rule63FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** AUTHOR_64: amount < 10000. */
    boolean rule64Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** AUTHOR_65: limitAmount > 25000. */
    boolean rule65LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** AUTHOR_66: score >= 29. */
    boolean rule66Score(Authorisation authorisation) {
        return authorisation.getScore() >= 29;
    }

    /** AUTHOR_67: term > 11. */
    boolean rule67Term(Authorisation authorisation) {
        return authorisation.getTerm() > 11;
    }

    /** AUTHOR_68: ratePercent < 12.98. */
    boolean rule68RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("12.98")) < 0;
    }

    /** AUTHOR_69: attempts > 14. */
    boolean rule69Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() > 14;
    }

    /** AUTHOR_70: priority > 15. */
    boolean rule70Priority(Authorisation authorisation) {
        return authorisation.getPriority() > 15;
    }

    /** AUTHOR_71: feeAmount >= 2500. */
    boolean rule71FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** AUTHOR_72: amount > 1000. */
    boolean rule72Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** AUTHOR_73: limitAmount >= 10000. */
    boolean rule73LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** AUTHOR_74: score > 3. */
    boolean rule74Score(Authorisation authorisation) {
        return authorisation.getScore() > 3;
    }

    /** AUTHOR_75: term > 24. */
    boolean rule75Term(Authorisation authorisation) {
        return authorisation.getTerm() > 24;
    }

    /** AUTHOR_76: ratePercent >= 24.87. */
    boolean rule76RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("24.87")) >= 0;
    }

    /** AUTHOR_77: attempts > 39. */
    boolean rule77Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() > 39;
    }

    /** AUTHOR_78: priority < 27. */
    boolean rule78Priority(Authorisation authorisation) {
        return authorisation.getPriority() < 27;
    }

    /** AUTHOR_79: feeAmount < 25000. */
    boolean rule79FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** AUTHOR_80: amount < 25000. */
    boolean rule80Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** AUTHOR_81: limitAmount >= 250. */
    boolean rule81LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** AUTHOR_82: score > 10. */
    boolean rule82Score(Authorisation authorisation) {
        return authorisation.getScore() > 10;
    }

    /** AUTHOR_83: term > 2. */
    boolean rule83Term(Authorisation authorisation) {
        return authorisation.getTerm() > 2;
    }

    /** AUTHOR_84: ratePercent > 28.51. */
    boolean rule84RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("28.51")) > 0;
    }

    /** AUTHOR_85: attempts < 3. */
    boolean rule85Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() < 3;
    }

    /** AUTHOR_86: priority > 10. */
    boolean rule86Priority(Authorisation authorisation) {
        return authorisation.getPriority() > 10;
    }

    /** AUTHOR_87: feeAmount < 2500. */
    boolean rule87FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** AUTHOR_88: amount > 500. */
    boolean rule88Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** AUTHOR_89: limitAmount < 25000. */
    boolean rule89LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** AUTHOR_90: score > 39. */
    boolean rule90Score(Authorisation authorisation) {
        return authorisation.getScore() > 39;
    }

    /** AUTHOR_91: term < 4. */
    boolean rule91Term(Authorisation authorisation) {
        return authorisation.getTerm() < 4;
    }

    /** AUTHOR_92: ratePercent > 17.49. */
    boolean rule92RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("17.49")) > 0;
    }

    /** AUTHOR_93: attempts >= 39. */
    boolean rule93Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 39;
    }

    /** AUTHOR_94: priority > 38. */
    boolean rule94Priority(Authorisation authorisation) {
        return authorisation.getPriority() > 38;
    }

    /** AUTHOR_95: feeAmount > 2500. */
    boolean rule95FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** AUTHOR_96: amount >= 500. */
    boolean rule96Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** AUTHOR_97: limitAmount > 1000. */
    boolean rule97LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }
}

package com.ovenstead.cards.jobs.service;

import com.ovenstead.cards.jobs.domain.Authorisation;
import com.ovenstead.cards.jobs.repository.AuthorisationRepository;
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
        if (rule2LimitAmount(authorisation)) {
            problems.add("AUTHOR_02");
        }
        if (rule3RatePercent(authorisation)) {
            problems.add("AUTHOR_03");
        }
        if (rule4Attempts(authorisation)) {
            problems.add("AUTHOR_04");
        }
        if (rule5Score(authorisation)) {
            problems.add("AUTHOR_05");
        }
        if (rule6Priority(authorisation)) {
            problems.add("AUTHOR_06");
        }
        if (rule7Amount(authorisation)) {
            problems.add("AUTHOR_07");
        }
        if (rule8FeeAmount(authorisation)) {
            problems.add("AUTHOR_08");
        }
        if (rule9Term(authorisation)) {
            problems.add("AUTHOR_09");
        }
        if (rule10LimitAmount(authorisation)) {
            problems.add("AUTHOR_10");
        }
        if (rule11RatePercent(authorisation)) {
            problems.add("AUTHOR_11");
        }
        if (rule12Attempts(authorisation)) {
            problems.add("AUTHOR_12");
        }
        if (rule13Score(authorisation)) {
            problems.add("AUTHOR_13");
        }
        if (rule14Priority(authorisation)) {
            problems.add("AUTHOR_14");
        }
        if (rule15Amount(authorisation)) {
            problems.add("AUTHOR_15");
        }
        if (rule16FeeAmount(authorisation)) {
            problems.add("AUTHOR_16");
        }
        if (rule17Term(authorisation)) {
            problems.add("AUTHOR_17");
        }
        if (rule18LimitAmount(authorisation)) {
            problems.add("AUTHOR_18");
        }
        if (rule19RatePercent(authorisation)) {
            problems.add("AUTHOR_19");
        }
        if (rule20Attempts(authorisation)) {
            problems.add("AUTHOR_20");
        }
        if (rule21Score(authorisation)) {
            problems.add("AUTHOR_21");
        }
        if (rule22Priority(authorisation)) {
            problems.add("AUTHOR_22");
        }
        if (rule23Amount(authorisation)) {
            problems.add("AUTHOR_23");
        }
        if (rule24FeeAmount(authorisation)) {
            problems.add("AUTHOR_24");
        }
        if (rule25Term(authorisation)) {
            problems.add("AUTHOR_25");
        }
        if (rule26LimitAmount(authorisation)) {
            problems.add("AUTHOR_26");
        }
        if (rule27RatePercent(authorisation)) {
            problems.add("AUTHOR_27");
        }
        if (rule28Attempts(authorisation)) {
            problems.add("AUTHOR_28");
        }
        if (rule29Score(authorisation)) {
            problems.add("AUTHOR_29");
        }
        if (rule30Priority(authorisation)) {
            problems.add("AUTHOR_30");
        }
        if (rule31Amount(authorisation)) {
            problems.add("AUTHOR_31");
        }
        if (rule32FeeAmount(authorisation)) {
            problems.add("AUTHOR_32");
        }
        if (rule33Term(authorisation)) {
            problems.add("AUTHOR_33");
        }
        if (rule34LimitAmount(authorisation)) {
            problems.add("AUTHOR_34");
        }
        if (rule35RatePercent(authorisation)) {
            problems.add("AUTHOR_35");
        }
        if (rule36Attempts(authorisation)) {
            problems.add("AUTHOR_36");
        }
        if (rule37Score(authorisation)) {
            problems.add("AUTHOR_37");
        }
        if (rule38Priority(authorisation)) {
            problems.add("AUTHOR_38");
        }
        if (rule39Amount(authorisation)) {
            problems.add("AUTHOR_39");
        }
        if (rule40FeeAmount(authorisation)) {
            problems.add("AUTHOR_40");
        }
        if (rule41Term(authorisation)) {
            problems.add("AUTHOR_41");
        }
        if (rule42LimitAmount(authorisation)) {
            problems.add("AUTHOR_42");
        }
        if (rule43RatePercent(authorisation)) {
            problems.add("AUTHOR_43");
        }
        if (rule44Attempts(authorisation)) {
            problems.add("AUTHOR_44");
        }
        if (rule45Score(authorisation)) {
            problems.add("AUTHOR_45");
        }
        if (rule46Priority(authorisation)) {
            problems.add("AUTHOR_46");
        }
        if (rule47Amount(authorisation)) {
            problems.add("AUTHOR_47");
        }
        if (rule48FeeAmount(authorisation)) {
            problems.add("AUTHOR_48");
        }
        if (rule49Term(authorisation)) {
            problems.add("AUTHOR_49");
        }
        if (rule50LimitAmount(authorisation)) {
            problems.add("AUTHOR_50");
        }
        if (rule51RatePercent(authorisation)) {
            problems.add("AUTHOR_51");
        }
        if (rule52Attempts(authorisation)) {
            problems.add("AUTHOR_52");
        }
        if (rule53Score(authorisation)) {
            problems.add("AUTHOR_53");
        }
        if (rule54Priority(authorisation)) {
            problems.add("AUTHOR_54");
        }
        if (rule55Amount(authorisation)) {
            problems.add("AUTHOR_55");
        }
        if (rule56FeeAmount(authorisation)) {
            problems.add("AUTHOR_56");
        }
        if (rule57Term(authorisation)) {
            problems.add("AUTHOR_57");
        }
        if (rule58LimitAmount(authorisation)) {
            problems.add("AUTHOR_58");
        }
        if (rule59RatePercent(authorisation)) {
            problems.add("AUTHOR_59");
        }
        if (rule60Attempts(authorisation)) {
            problems.add("AUTHOR_60");
        }
        if (rule61Score(authorisation)) {
            problems.add("AUTHOR_61");
        }
        if (rule62Priority(authorisation)) {
            problems.add("AUTHOR_62");
        }
        if (rule63Amount(authorisation)) {
            problems.add("AUTHOR_63");
        }
        if (rule64FeeAmount(authorisation)) {
            problems.add("AUTHOR_64");
        }
        if (rule65Term(authorisation)) {
            problems.add("AUTHOR_65");
        }
        if (rule66LimitAmount(authorisation)) {
            problems.add("AUTHOR_66");
        }
        if (rule67RatePercent(authorisation)) {
            problems.add("AUTHOR_67");
        }
        if (rule68Attempts(authorisation)) {
            problems.add("AUTHOR_68");
        }
        if (rule69Score(authorisation)) {
            problems.add("AUTHOR_69");
        }
        if (rule70Priority(authorisation)) {
            problems.add("AUTHOR_70");
        }
        if (rule71Amount(authorisation)) {
            problems.add("AUTHOR_71");
        }
        if (rule72FeeAmount(authorisation)) {
            problems.add("AUTHOR_72");
        }
        if (rule73Term(authorisation)) {
            problems.add("AUTHOR_73");
        }
        if (rule74LimitAmount(authorisation)) {
            problems.add("AUTHOR_74");
        }
        if (rule75RatePercent(authorisation)) {
            problems.add("AUTHOR_75");
        }
        if (rule76Attempts(authorisation)) {
            problems.add("AUTHOR_76");
        }
        if (rule77Score(authorisation)) {
            problems.add("AUTHOR_77");
        }
        if (rule78Priority(authorisation)) {
            problems.add("AUTHOR_78");
        }
        if (rule79Amount(authorisation)) {
            problems.add("AUTHOR_79");
        }
        if (rule80FeeAmount(authorisation)) {
            problems.add("AUTHOR_80");
        }
        if (rule81Term(authorisation)) {
            problems.add("AUTHOR_81");
        }
        if (rule82LimitAmount(authorisation)) {
            problems.add("AUTHOR_82");
        }
        if (rule83RatePercent(authorisation)) {
            problems.add("AUTHOR_83");
        }
        if (rule84Attempts(authorisation)) {
            problems.add("AUTHOR_84");
        }
        if (rule85Score(authorisation)) {
            problems.add("AUTHOR_85");
        }
        if (rule86Priority(authorisation)) {
            problems.add("AUTHOR_86");
        }
        if (rule87Amount(authorisation)) {
            problems.add("AUTHOR_87");
        }
        if (rule88FeeAmount(authorisation)) {
            problems.add("AUTHOR_88");
        }
        if (rule89Term(authorisation)) {
            problems.add("AUTHOR_89");
        }
        if (rule90LimitAmount(authorisation)) {
            problems.add("AUTHOR_90");
        }
        if (rule91RatePercent(authorisation)) {
            problems.add("AUTHOR_91");
        }
        if (rule92Attempts(authorisation)) {
            problems.add("AUTHOR_92");
        }
        if (rule93Score(authorisation)) {
            problems.add("AUTHOR_93");
        }
        if (rule94Priority(authorisation)) {
            problems.add("AUTHOR_94");
        }
        if (rule95Amount(authorisation)) {
            problems.add("AUTHOR_95");
        }
        if (rule96FeeAmount(authorisation)) {
            problems.add("AUTHOR_96");
        }
        if (rule97Term(authorisation)) {
            problems.add("AUTHOR_97");
        }
        if (rule98LimitAmount(authorisation)) {
            problems.add("AUTHOR_98");
        }
        return problems;
    }

    /** AUTHOR_01: term >= 15. */
    boolean rule1Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 15;
    }

    /** AUTHOR_02: limitAmount < 25000. */
    boolean rule2LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** AUTHOR_03: ratePercent >= 29.47. */
    boolean rule3RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("29.47")) >= 0;
    }

    /** AUTHOR_04: attempts < 19. */
    boolean rule4Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() < 19;
    }

    /** AUTHOR_05: score < 18. */
    boolean rule5Score(Authorisation authorisation) {
        return authorisation.getScore() < 18;
    }

    /** AUTHOR_06: priority >= 29. */
    boolean rule6Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 29;
    }

    /** AUTHOR_07: amount > 250. */
    boolean rule7Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** AUTHOR_08: feeAmount > 10000. */
    boolean rule8FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** AUTHOR_09: term >= 9. */
    boolean rule9Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 9;
    }

    /** AUTHOR_10: limitAmount < 250. */
    boolean rule10LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** AUTHOR_11: ratePercent < 1.09. */
    boolean rule11RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("1.09")) < 0;
    }

    /** AUTHOR_12: attempts < 37. */
    boolean rule12Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() < 37;
    }

    /** AUTHOR_13: score > 32. */
    boolean rule13Score(Authorisation authorisation) {
        return authorisation.getScore() > 32;
    }

    /** AUTHOR_14: priority >= 21. */
    boolean rule14Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 21;
    }

    /** AUTHOR_15: amount >= 25000. */
    boolean rule15Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** AUTHOR_16: feeAmount >= 2500. */
    boolean rule16FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** AUTHOR_17: term > 39. */
    boolean rule17Term(Authorisation authorisation) {
        return authorisation.getTerm() > 39;
    }

    /** AUTHOR_18: limitAmount < 500. */
    boolean rule18LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** AUTHOR_19: ratePercent >= 1.58. */
    boolean rule19RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("1.58")) >= 0;
    }

    /** AUTHOR_20: attempts < 7. */
    boolean rule20Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() < 7;
    }

    /** AUTHOR_21: score > 13. */
    boolean rule21Score(Authorisation authorisation) {
        return authorisation.getScore() > 13;
    }

    /** AUTHOR_22: priority < 35. */
    boolean rule22Priority(Authorisation authorisation) {
        return authorisation.getPriority() < 35;
    }

    /** AUTHOR_23: amount >= 1000. */
    boolean rule23Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** AUTHOR_24: feeAmount > 500. */
    boolean rule24FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** AUTHOR_25: term >= 19. */
    boolean rule25Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 19;
    }

    /** AUTHOR_26: limitAmount >= 2500. */
    boolean rule26LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** AUTHOR_27: ratePercent > 29.29. */
    boolean rule27RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("29.29")) > 0;
    }

    /** AUTHOR_28: attempts > 33. */
    boolean rule28Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() > 33;
    }

    /** AUTHOR_29: score >= 4. */
    boolean rule29Score(Authorisation authorisation) {
        return authorisation.getScore() >= 4;
    }

    /** AUTHOR_30: priority >= 21. */
    boolean rule30Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 21;
    }

    /** AUTHOR_31: amount > 2500. */
    boolean rule31Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** AUTHOR_32: feeAmount >= 2500. */
    boolean rule32FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** AUTHOR_33: term >= 8. */
    boolean rule33Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 8;
    }

    /** AUTHOR_34: limitAmount < 10000. */
    boolean rule34LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** AUTHOR_35: ratePercent < 2.4. */
    boolean rule35RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("2.4")) < 0;
    }

    /** AUTHOR_36: attempts > 36. */
    boolean rule36Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() > 36;
    }

    /** AUTHOR_37: score < 2. */
    boolean rule37Score(Authorisation authorisation) {
        return authorisation.getScore() < 2;
    }

    /** AUTHOR_38: priority >= 29. */
    boolean rule38Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 29;
    }

    /** AUTHOR_39: amount > 250. */
    boolean rule39Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** AUTHOR_40: feeAmount >= 25000. */
    boolean rule40FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** AUTHOR_41: term >= 38. */
    boolean rule41Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 38;
    }

    /** AUTHOR_42: limitAmount > 2500. */
    boolean rule42LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** AUTHOR_43: ratePercent >= 2.11. */
    boolean rule43RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("2.11")) >= 0;
    }

    /** AUTHOR_44: attempts >= 16. */
    boolean rule44Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 16;
    }

    /** AUTHOR_45: score > 39. */
    boolean rule45Score(Authorisation authorisation) {
        return authorisation.getScore() > 39;
    }

    /** AUTHOR_46: priority > 26. */
    boolean rule46Priority(Authorisation authorisation) {
        return authorisation.getPriority() > 26;
    }

    /** AUTHOR_47: amount < 1000. */
    boolean rule47Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** AUTHOR_48: feeAmount > 1000. */
    boolean rule48FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** AUTHOR_49: term < 4. */
    boolean rule49Term(Authorisation authorisation) {
        return authorisation.getTerm() < 4;
    }

    /** AUTHOR_50: limitAmount < 2500. */
    boolean rule50LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** AUTHOR_51: ratePercent > 26.66. */
    boolean rule51RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("26.66")) > 0;
    }

    /** AUTHOR_52: attempts < 9. */
    boolean rule52Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() < 9;
    }

    /** AUTHOR_53: score > 34. */
    boolean rule53Score(Authorisation authorisation) {
        return authorisation.getScore() > 34;
    }

    /** AUTHOR_54: priority < 18. */
    boolean rule54Priority(Authorisation authorisation) {
        return authorisation.getPriority() < 18;
    }

    /** AUTHOR_55: amount < 10000. */
    boolean rule55Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** AUTHOR_56: feeAmount >= 2500. */
    boolean rule56FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** AUTHOR_57: term >= 9. */
    boolean rule57Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 9;
    }

    /** AUTHOR_58: limitAmount > 500. */
    boolean rule58LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** AUTHOR_59: ratePercent < 20.63. */
    boolean rule59RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("20.63")) < 0;
    }

    /** AUTHOR_60: attempts < 33. */
    boolean rule60Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() < 33;
    }

    /** AUTHOR_61: score < 30. */
    boolean rule61Score(Authorisation authorisation) {
        return authorisation.getScore() < 30;
    }

    /** AUTHOR_62: priority < 3. */
    boolean rule62Priority(Authorisation authorisation) {
        return authorisation.getPriority() < 3;
    }

    /** AUTHOR_63: amount < 2500. */
    boolean rule63Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** AUTHOR_64: feeAmount < 25000. */
    boolean rule64FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** AUTHOR_65: term >= 15. */
    boolean rule65Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 15;
    }

    /** AUTHOR_66: limitAmount >= 1000. */
    boolean rule66LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** AUTHOR_67: ratePercent >= 23.7. */
    boolean rule67RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("23.7")) >= 0;
    }

    /** AUTHOR_68: attempts >= 32. */
    boolean rule68Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 32;
    }

    /** AUTHOR_69: score < 17. */
    boolean rule69Score(Authorisation authorisation) {
        return authorisation.getScore() < 17;
    }

    /** AUTHOR_70: priority >= 25. */
    boolean rule70Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 25;
    }

    /** AUTHOR_71: amount >= 10000. */
    boolean rule71Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** AUTHOR_72: feeAmount > 500. */
    boolean rule72FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** AUTHOR_73: term > 5. */
    boolean rule73Term(Authorisation authorisation) {
        return authorisation.getTerm() > 5;
    }

    /** AUTHOR_74: limitAmount > 250. */
    boolean rule74LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** AUTHOR_75: ratePercent > 13.28. */
    boolean rule75RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("13.28")) > 0;
    }

    /** AUTHOR_76: attempts < 3. */
    boolean rule76Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() < 3;
    }

    /** AUTHOR_77: score > 14. */
    boolean rule77Score(Authorisation authorisation) {
        return authorisation.getScore() > 14;
    }

    /** AUTHOR_78: priority < 15. */
    boolean rule78Priority(Authorisation authorisation) {
        return authorisation.getPriority() < 15;
    }

    /** AUTHOR_79: amount > 250. */
    boolean rule79Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** AUTHOR_80: feeAmount < 10000. */
    boolean rule80FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** AUTHOR_81: term > 34. */
    boolean rule81Term(Authorisation authorisation) {
        return authorisation.getTerm() > 34;
    }

    /** AUTHOR_82: limitAmount >= 500. */
    boolean rule82LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** AUTHOR_83: ratePercent > 1.81. */
    boolean rule83RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("1.81")) > 0;
    }

    /** AUTHOR_84: attempts < 24. */
    boolean rule84Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() < 24;
    }

    /** AUTHOR_85: score >= 12. */
    boolean rule85Score(Authorisation authorisation) {
        return authorisation.getScore() >= 12;
    }

    /** AUTHOR_86: priority >= 31. */
    boolean rule86Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 31;
    }

    /** AUTHOR_87: amount >= 5000. */
    boolean rule87Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** AUTHOR_88: feeAmount < 1000. */
    boolean rule88FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** AUTHOR_89: term > 30. */
    boolean rule89Term(Authorisation authorisation) {
        return authorisation.getTerm() > 30;
    }

    /** AUTHOR_90: limitAmount >= 25000. */
    boolean rule90LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** AUTHOR_91: ratePercent > 26.65. */
    boolean rule91RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("26.65")) > 0;
    }

    /** AUTHOR_92: attempts < 18. */
    boolean rule92Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() < 18;
    }

    /** AUTHOR_93: score >= 30. */
    boolean rule93Score(Authorisation authorisation) {
        return authorisation.getScore() >= 30;
    }

    /** AUTHOR_94: priority < 17. */
    boolean rule94Priority(Authorisation authorisation) {
        return authorisation.getPriority() < 17;
    }

    /** AUTHOR_95: amount > 10000. */
    boolean rule95Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** AUTHOR_96: feeAmount >= 1000. */
    boolean rule96FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** AUTHOR_97: term > 27. */
    boolean rule97Term(Authorisation authorisation) {
        return authorisation.getTerm() > 27;
    }

    /** AUTHOR_98: limitAmount < 250. */
    boolean rule98LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }
}

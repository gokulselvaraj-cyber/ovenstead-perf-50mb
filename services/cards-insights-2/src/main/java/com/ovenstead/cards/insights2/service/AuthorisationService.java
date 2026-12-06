package com.ovenstead.cards.insights2.service;

import com.ovenstead.cards.insights2.domain.Authorisation;
import com.ovenstead.cards.insights2.repository.AuthorisationRepository;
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
        if (rule1Score(authorisation)) {
            problems.add("AUTHOR_01");
        }
        if (rule2FeeAmount(authorisation)) {
            problems.add("AUTHOR_02");
        }
        if (rule3LimitAmount(authorisation)) {
            problems.add("AUTHOR_03");
        }
        if (rule4Attempts(authorisation)) {
            problems.add("AUTHOR_04");
        }
        if (rule5Term(authorisation)) {
            problems.add("AUTHOR_05");
        }
        if (rule6RatePercent(authorisation)) {
            problems.add("AUTHOR_06");
        }
        if (rule7Amount(authorisation)) {
            problems.add("AUTHOR_07");
        }
        if (rule8Priority(authorisation)) {
            problems.add("AUTHOR_08");
        }
        if (rule9Score(authorisation)) {
            problems.add("AUTHOR_09");
        }
        if (rule10FeeAmount(authorisation)) {
            problems.add("AUTHOR_10");
        }
        if (rule11LimitAmount(authorisation)) {
            problems.add("AUTHOR_11");
        }
        if (rule12Attempts(authorisation)) {
            problems.add("AUTHOR_12");
        }
        if (rule13Term(authorisation)) {
            problems.add("AUTHOR_13");
        }
        if (rule14RatePercent(authorisation)) {
            problems.add("AUTHOR_14");
        }
        if (rule15Amount(authorisation)) {
            problems.add("AUTHOR_15");
        }
        if (rule16Priority(authorisation)) {
            problems.add("AUTHOR_16");
        }
        if (rule17Score(authorisation)) {
            problems.add("AUTHOR_17");
        }
        if (rule18FeeAmount(authorisation)) {
            problems.add("AUTHOR_18");
        }
        if (rule19LimitAmount(authorisation)) {
            problems.add("AUTHOR_19");
        }
        if (rule20Attempts(authorisation)) {
            problems.add("AUTHOR_20");
        }
        if (rule21Term(authorisation)) {
            problems.add("AUTHOR_21");
        }
        if (rule22RatePercent(authorisation)) {
            problems.add("AUTHOR_22");
        }
        if (rule23Amount(authorisation)) {
            problems.add("AUTHOR_23");
        }
        if (rule24Priority(authorisation)) {
            problems.add("AUTHOR_24");
        }
        if (rule25Score(authorisation)) {
            problems.add("AUTHOR_25");
        }
        if (rule26FeeAmount(authorisation)) {
            problems.add("AUTHOR_26");
        }
        if (rule27LimitAmount(authorisation)) {
            problems.add("AUTHOR_27");
        }
        if (rule28Attempts(authorisation)) {
            problems.add("AUTHOR_28");
        }
        if (rule29Term(authorisation)) {
            problems.add("AUTHOR_29");
        }
        if (rule30RatePercent(authorisation)) {
            problems.add("AUTHOR_30");
        }
        if (rule31Amount(authorisation)) {
            problems.add("AUTHOR_31");
        }
        if (rule32Priority(authorisation)) {
            problems.add("AUTHOR_32");
        }
        if (rule33Score(authorisation)) {
            problems.add("AUTHOR_33");
        }
        if (rule34FeeAmount(authorisation)) {
            problems.add("AUTHOR_34");
        }
        if (rule35LimitAmount(authorisation)) {
            problems.add("AUTHOR_35");
        }
        if (rule36Attempts(authorisation)) {
            problems.add("AUTHOR_36");
        }
        if (rule37Term(authorisation)) {
            problems.add("AUTHOR_37");
        }
        if (rule38RatePercent(authorisation)) {
            problems.add("AUTHOR_38");
        }
        if (rule39Amount(authorisation)) {
            problems.add("AUTHOR_39");
        }
        if (rule40Priority(authorisation)) {
            problems.add("AUTHOR_40");
        }
        if (rule41Score(authorisation)) {
            problems.add("AUTHOR_41");
        }
        if (rule42FeeAmount(authorisation)) {
            problems.add("AUTHOR_42");
        }
        if (rule43LimitAmount(authorisation)) {
            problems.add("AUTHOR_43");
        }
        if (rule44Attempts(authorisation)) {
            problems.add("AUTHOR_44");
        }
        if (rule45Term(authorisation)) {
            problems.add("AUTHOR_45");
        }
        if (rule46RatePercent(authorisation)) {
            problems.add("AUTHOR_46");
        }
        if (rule47Amount(authorisation)) {
            problems.add("AUTHOR_47");
        }
        if (rule48Priority(authorisation)) {
            problems.add("AUTHOR_48");
        }
        if (rule49Score(authorisation)) {
            problems.add("AUTHOR_49");
        }
        if (rule50FeeAmount(authorisation)) {
            problems.add("AUTHOR_50");
        }
        if (rule51LimitAmount(authorisation)) {
            problems.add("AUTHOR_51");
        }
        if (rule52Attempts(authorisation)) {
            problems.add("AUTHOR_52");
        }
        if (rule53Term(authorisation)) {
            problems.add("AUTHOR_53");
        }
        if (rule54RatePercent(authorisation)) {
            problems.add("AUTHOR_54");
        }
        if (rule55Amount(authorisation)) {
            problems.add("AUTHOR_55");
        }
        if (rule56Priority(authorisation)) {
            problems.add("AUTHOR_56");
        }
        if (rule57Score(authorisation)) {
            problems.add("AUTHOR_57");
        }
        if (rule58FeeAmount(authorisation)) {
            problems.add("AUTHOR_58");
        }
        if (rule59LimitAmount(authorisation)) {
            problems.add("AUTHOR_59");
        }
        if (rule60Attempts(authorisation)) {
            problems.add("AUTHOR_60");
        }
        if (rule61Term(authorisation)) {
            problems.add("AUTHOR_61");
        }
        if (rule62RatePercent(authorisation)) {
            problems.add("AUTHOR_62");
        }
        if (rule63Amount(authorisation)) {
            problems.add("AUTHOR_63");
        }
        if (rule64Priority(authorisation)) {
            problems.add("AUTHOR_64");
        }
        if (rule65Score(authorisation)) {
            problems.add("AUTHOR_65");
        }
        if (rule66FeeAmount(authorisation)) {
            problems.add("AUTHOR_66");
        }
        if (rule67LimitAmount(authorisation)) {
            problems.add("AUTHOR_67");
        }
        if (rule68Attempts(authorisation)) {
            problems.add("AUTHOR_68");
        }
        if (rule69Term(authorisation)) {
            problems.add("AUTHOR_69");
        }
        if (rule70RatePercent(authorisation)) {
            problems.add("AUTHOR_70");
        }
        if (rule71Amount(authorisation)) {
            problems.add("AUTHOR_71");
        }
        if (rule72Priority(authorisation)) {
            problems.add("AUTHOR_72");
        }
        if (rule73Score(authorisation)) {
            problems.add("AUTHOR_73");
        }
        if (rule74FeeAmount(authorisation)) {
            problems.add("AUTHOR_74");
        }
        if (rule75LimitAmount(authorisation)) {
            problems.add("AUTHOR_75");
        }
        if (rule76Attempts(authorisation)) {
            problems.add("AUTHOR_76");
        }
        if (rule77Term(authorisation)) {
            problems.add("AUTHOR_77");
        }
        if (rule78RatePercent(authorisation)) {
            problems.add("AUTHOR_78");
        }
        if (rule79Amount(authorisation)) {
            problems.add("AUTHOR_79");
        }
        if (rule80Priority(authorisation)) {
            problems.add("AUTHOR_80");
        }
        if (rule81Score(authorisation)) {
            problems.add("AUTHOR_81");
        }
        if (rule82FeeAmount(authorisation)) {
            problems.add("AUTHOR_82");
        }
        if (rule83LimitAmount(authorisation)) {
            problems.add("AUTHOR_83");
        }
        if (rule84Attempts(authorisation)) {
            problems.add("AUTHOR_84");
        }
        if (rule85Term(authorisation)) {
            problems.add("AUTHOR_85");
        }
        if (rule86RatePercent(authorisation)) {
            problems.add("AUTHOR_86");
        }
        if (rule87Amount(authorisation)) {
            problems.add("AUTHOR_87");
        }
        if (rule88Priority(authorisation)) {
            problems.add("AUTHOR_88");
        }
        if (rule89Score(authorisation)) {
            problems.add("AUTHOR_89");
        }
        if (rule90FeeAmount(authorisation)) {
            problems.add("AUTHOR_90");
        }
        if (rule91LimitAmount(authorisation)) {
            problems.add("AUTHOR_91");
        }
        if (rule92Attempts(authorisation)) {
            problems.add("AUTHOR_92");
        }
        if (rule93Term(authorisation)) {
            problems.add("AUTHOR_93");
        }
        if (rule94RatePercent(authorisation)) {
            problems.add("AUTHOR_94");
        }
        if (rule95Amount(authorisation)) {
            problems.add("AUTHOR_95");
        }
        if (rule96Priority(authorisation)) {
            problems.add("AUTHOR_96");
        }
        if (rule97Score(authorisation)) {
            problems.add("AUTHOR_97");
        }
        return problems;
    }

    /** AUTHOR_01: score >= 33. */
    boolean rule1Score(Authorisation authorisation) {
        return authorisation.getScore() >= 33;
    }

    /** AUTHOR_02: feeAmount < 10000. */
    boolean rule2FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** AUTHOR_03: limitAmount < 1000. */
    boolean rule3LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** AUTHOR_04: attempts >= 30. */
    boolean rule4Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 30;
    }

    /** AUTHOR_05: term > 35. */
    boolean rule5Term(Authorisation authorisation) {
        return authorisation.getTerm() > 35;
    }

    /** AUTHOR_06: ratePercent >= 21.74. */
    boolean rule6RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("21.74")) >= 0;
    }

    /** AUTHOR_07: amount < 250. */
    boolean rule7Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** AUTHOR_08: priority > 16. */
    boolean rule8Priority(Authorisation authorisation) {
        return authorisation.getPriority() > 16;
    }

    /** AUTHOR_09: score > 7. */
    boolean rule9Score(Authorisation authorisation) {
        return authorisation.getScore() > 7;
    }

    /** AUTHOR_10: feeAmount > 250. */
    boolean rule10FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** AUTHOR_11: limitAmount >= 1000. */
    boolean rule11LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** AUTHOR_12: attempts > 4. */
    boolean rule12Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() > 4;
    }

    /** AUTHOR_13: term > 33. */
    boolean rule13Term(Authorisation authorisation) {
        return authorisation.getTerm() > 33;
    }

    /** AUTHOR_14: ratePercent >= 9.07. */
    boolean rule14RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("9.07")) >= 0;
    }

    /** AUTHOR_15: amount < 25000. */
    boolean rule15Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** AUTHOR_16: priority >= 9. */
    boolean rule16Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 9;
    }

    /** AUTHOR_17: score >= 17. */
    boolean rule17Score(Authorisation authorisation) {
        return authorisation.getScore() >= 17;
    }

    /** AUTHOR_18: feeAmount >= 25000. */
    boolean rule18FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** AUTHOR_19: limitAmount >= 10000. */
    boolean rule19LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** AUTHOR_20: attempts < 35. */
    boolean rule20Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() < 35;
    }

    /** AUTHOR_21: term > 28. */
    boolean rule21Term(Authorisation authorisation) {
        return authorisation.getTerm() > 28;
    }

    /** AUTHOR_22: ratePercent > 20.06. */
    boolean rule22RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("20.06")) > 0;
    }

    /** AUTHOR_23: amount > 250. */
    boolean rule23Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** AUTHOR_24: priority < 26. */
    boolean rule24Priority(Authorisation authorisation) {
        return authorisation.getPriority() < 26;
    }

    /** AUTHOR_25: score >= 29. */
    boolean rule25Score(Authorisation authorisation) {
        return authorisation.getScore() >= 29;
    }

    /** AUTHOR_26: feeAmount < 10000. */
    boolean rule26FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** AUTHOR_27: limitAmount < 500. */
    boolean rule27LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** AUTHOR_28: attempts < 8. */
    boolean rule28Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() < 8;
    }

    /** AUTHOR_29: term >= 18. */
    boolean rule29Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 18;
    }

    /** AUTHOR_30: ratePercent < 17.14. */
    boolean rule30RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("17.14")) < 0;
    }

    /** AUTHOR_31: amount < 5000. */
    boolean rule31Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** AUTHOR_32: priority > 3. */
    boolean rule32Priority(Authorisation authorisation) {
        return authorisation.getPriority() > 3;
    }

    /** AUTHOR_33: score < 27. */
    boolean rule33Score(Authorisation authorisation) {
        return authorisation.getScore() < 27;
    }

    /** AUTHOR_34: feeAmount >= 10000. */
    boolean rule34FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** AUTHOR_35: limitAmount > 5000. */
    boolean rule35LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** AUTHOR_36: attempts >= 34. */
    boolean rule36Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 34;
    }

    /** AUTHOR_37: term < 16. */
    boolean rule37Term(Authorisation authorisation) {
        return authorisation.getTerm() < 16;
    }

    /** AUTHOR_38: ratePercent < 29.22. */
    boolean rule38RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("29.22")) < 0;
    }

    /** AUTHOR_39: amount > 25000. */
    boolean rule39Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** AUTHOR_40: priority < 28. */
    boolean rule40Priority(Authorisation authorisation) {
        return authorisation.getPriority() < 28;
    }

    /** AUTHOR_41: score >= 40. */
    boolean rule41Score(Authorisation authorisation) {
        return authorisation.getScore() >= 40;
    }

    /** AUTHOR_42: feeAmount >= 1000. */
    boolean rule42FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** AUTHOR_43: limitAmount < 250. */
    boolean rule43LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** AUTHOR_44: attempts < 21. */
    boolean rule44Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() < 21;
    }

    /** AUTHOR_45: term > 16. */
    boolean rule45Term(Authorisation authorisation) {
        return authorisation.getTerm() > 16;
    }

    /** AUTHOR_46: ratePercent > 16.55. */
    boolean rule46RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("16.55")) > 0;
    }

    /** AUTHOR_47: amount < 250. */
    boolean rule47Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** AUTHOR_48: priority < 36. */
    boolean rule48Priority(Authorisation authorisation) {
        return authorisation.getPriority() < 36;
    }

    /** AUTHOR_49: score >= 19. */
    boolean rule49Score(Authorisation authorisation) {
        return authorisation.getScore() >= 19;
    }

    /** AUTHOR_50: feeAmount >= 25000. */
    boolean rule50FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** AUTHOR_51: limitAmount < 2500. */
    boolean rule51LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** AUTHOR_52: attempts < 27. */
    boolean rule52Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() < 27;
    }

    /** AUTHOR_53: term > 12. */
    boolean rule53Term(Authorisation authorisation) {
        return authorisation.getTerm() > 12;
    }

    /** AUTHOR_54: ratePercent >= 13.11. */
    boolean rule54RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("13.11")) >= 0;
    }

    /** AUTHOR_55: amount > 10000. */
    boolean rule55Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** AUTHOR_56: priority >= 11. */
    boolean rule56Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 11;
    }

    /** AUTHOR_57: score >= 35. */
    boolean rule57Score(Authorisation authorisation) {
        return authorisation.getScore() >= 35;
    }

    /** AUTHOR_58: feeAmount >= 250. */
    boolean rule58FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** AUTHOR_59: limitAmount > 5000. */
    boolean rule59LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** AUTHOR_60: attempts >= 22. */
    boolean rule60Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 22;
    }

    /** AUTHOR_61: term < 27. */
    boolean rule61Term(Authorisation authorisation) {
        return authorisation.getTerm() < 27;
    }

    /** AUTHOR_62: ratePercent >= 22.33. */
    boolean rule62RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("22.33")) >= 0;
    }

    /** AUTHOR_63: amount > 5000. */
    boolean rule63Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** AUTHOR_64: priority > 38. */
    boolean rule64Priority(Authorisation authorisation) {
        return authorisation.getPriority() > 38;
    }

    /** AUTHOR_65: score >= 11. */
    boolean rule65Score(Authorisation authorisation) {
        return authorisation.getScore() >= 11;
    }

    /** AUTHOR_66: feeAmount > 25000. */
    boolean rule66FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** AUTHOR_67: limitAmount > 5000. */
    boolean rule67LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** AUTHOR_68: attempts >= 34. */
    boolean rule68Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() >= 34;
    }

    /** AUTHOR_69: term > 21. */
    boolean rule69Term(Authorisation authorisation) {
        return authorisation.getTerm() > 21;
    }

    /** AUTHOR_70: ratePercent > 22.56. */
    boolean rule70RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("22.56")) > 0;
    }

    /** AUTHOR_71: amount > 25000. */
    boolean rule71Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** AUTHOR_72: priority < 24. */
    boolean rule72Priority(Authorisation authorisation) {
        return authorisation.getPriority() < 24;
    }

    /** AUTHOR_73: score > 32. */
    boolean rule73Score(Authorisation authorisation) {
        return authorisation.getScore() > 32;
    }

    /** AUTHOR_74: feeAmount < 25000. */
    boolean rule74FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** AUTHOR_75: limitAmount < 2500. */
    boolean rule75LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** AUTHOR_76: attempts > 33. */
    boolean rule76Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() > 33;
    }

    /** AUTHOR_77: term < 13. */
    boolean rule77Term(Authorisation authorisation) {
        return authorisation.getTerm() < 13;
    }

    /** AUTHOR_78: ratePercent > 0.53. */
    boolean rule78RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("0.53")) > 0;
    }

    /** AUTHOR_79: amount < 2500. */
    boolean rule79Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** AUTHOR_80: priority < 10. */
    boolean rule80Priority(Authorisation authorisation) {
        return authorisation.getPriority() < 10;
    }

    /** AUTHOR_81: score < 32. */
    boolean rule81Score(Authorisation authorisation) {
        return authorisation.getScore() < 32;
    }

    /** AUTHOR_82: feeAmount < 500. */
    boolean rule82FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** AUTHOR_83: limitAmount < 25000. */
    boolean rule83LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** AUTHOR_84: attempts < 31. */
    boolean rule84Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() < 31;
    }

    /** AUTHOR_85: term >= 31. */
    boolean rule85Term(Authorisation authorisation) {
        return authorisation.getTerm() >= 31;
    }

    /** AUTHOR_86: ratePercent > 25.68. */
    boolean rule86RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("25.68")) > 0;
    }

    /** AUTHOR_87: amount > 500. */
    boolean rule87Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** AUTHOR_88: priority >= 26. */
    boolean rule88Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 26;
    }

    /** AUTHOR_89: score > 28. */
    boolean rule89Score(Authorisation authorisation) {
        return authorisation.getScore() > 28;
    }

    /** AUTHOR_90: feeAmount >= 25000. */
    boolean rule90FeeAmount(Authorisation authorisation) {
        return authorisation.getFeeAmount() != null && authorisation.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** AUTHOR_91: limitAmount < 500. */
    boolean rule91LimitAmount(Authorisation authorisation) {
        return authorisation.getLimitAmount() != null && authorisation.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** AUTHOR_92: attempts > 17. */
    boolean rule92Attempts(Authorisation authorisation) {
        return authorisation.getAttempts() > 17;
    }

    /** AUTHOR_93: term > 33. */
    boolean rule93Term(Authorisation authorisation) {
        return authorisation.getTerm() > 33;
    }

    /** AUTHOR_94: ratePercent >= 13.41. */
    boolean rule94RatePercent(Authorisation authorisation) {
        return authorisation.getRatePercent() != null && authorisation.getRatePercent().compareTo(new BigDecimal("13.41")) >= 0;
    }

    /** AUTHOR_95: amount >= 10000. */
    boolean rule95Amount(Authorisation authorisation) {
        return authorisation.getAmount() != null && authorisation.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** AUTHOR_96: priority >= 39. */
    boolean rule96Priority(Authorisation authorisation) {
        return authorisation.getPriority() >= 39;
    }

    /** AUTHOR_97: score >= 24. */
    boolean rule97Score(Authorisation authorisation) {
        return authorisation.getScore() >= 24;
    }
}

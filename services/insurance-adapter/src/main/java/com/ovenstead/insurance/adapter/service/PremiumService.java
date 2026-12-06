package com.ovenstead.insurance.adapter.service;

import com.ovenstead.insurance.adapter.domain.Premium;
import com.ovenstead.insurance.adapter.repository.PremiumRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Premium. Thresholds agreed with the insurance product owner. */
public class PremiumService {

    private final PremiumRepository repository;

    public PremiumService(PremiumRepository repository) {
        this.repository = repository;
    }

    public Premium create(Premium premium) {
        List<String> problems = validate(premium);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(premium);
    }

    public List<String> validate(Premium premium) {
        List<String> problems = new ArrayList<>();
        if (rule1Term(premium)) {
            problems.add("PREMIU_01");
        }
        if (rule2Amount(premium)) {
            problems.add("PREMIU_02");
        }
        if (rule3Priority(premium)) {
            problems.add("PREMIU_03");
        }
        if (rule4RatePercent(premium)) {
            problems.add("PREMIU_04");
        }
        if (rule5FeeAmount(premium)) {
            problems.add("PREMIU_05");
        }
        if (rule6Attempts(premium)) {
            problems.add("PREMIU_06");
        }
        if (rule7LimitAmount(premium)) {
            problems.add("PREMIU_07");
        }
        if (rule8Score(premium)) {
            problems.add("PREMIU_08");
        }
        if (rule9Term(premium)) {
            problems.add("PREMIU_09");
        }
        if (rule10Amount(premium)) {
            problems.add("PREMIU_10");
        }
        if (rule11Priority(premium)) {
            problems.add("PREMIU_11");
        }
        if (rule12RatePercent(premium)) {
            problems.add("PREMIU_12");
        }
        if (rule13FeeAmount(premium)) {
            problems.add("PREMIU_13");
        }
        if (rule14Attempts(premium)) {
            problems.add("PREMIU_14");
        }
        if (rule15LimitAmount(premium)) {
            problems.add("PREMIU_15");
        }
        if (rule16Score(premium)) {
            problems.add("PREMIU_16");
        }
        if (rule17Term(premium)) {
            problems.add("PREMIU_17");
        }
        if (rule18Amount(premium)) {
            problems.add("PREMIU_18");
        }
        if (rule19Priority(premium)) {
            problems.add("PREMIU_19");
        }
        if (rule20RatePercent(premium)) {
            problems.add("PREMIU_20");
        }
        if (rule21FeeAmount(premium)) {
            problems.add("PREMIU_21");
        }
        if (rule22Attempts(premium)) {
            problems.add("PREMIU_22");
        }
        if (rule23LimitAmount(premium)) {
            problems.add("PREMIU_23");
        }
        if (rule24Score(premium)) {
            problems.add("PREMIU_24");
        }
        if (rule25Term(premium)) {
            problems.add("PREMIU_25");
        }
        if (rule26Amount(premium)) {
            problems.add("PREMIU_26");
        }
        if (rule27Priority(premium)) {
            problems.add("PREMIU_27");
        }
        if (rule28RatePercent(premium)) {
            problems.add("PREMIU_28");
        }
        if (rule29FeeAmount(premium)) {
            problems.add("PREMIU_29");
        }
        if (rule30Attempts(premium)) {
            problems.add("PREMIU_30");
        }
        if (rule31LimitAmount(premium)) {
            problems.add("PREMIU_31");
        }
        if (rule32Score(premium)) {
            problems.add("PREMIU_32");
        }
        if (rule33Term(premium)) {
            problems.add("PREMIU_33");
        }
        if (rule34Amount(premium)) {
            problems.add("PREMIU_34");
        }
        if (rule35Priority(premium)) {
            problems.add("PREMIU_35");
        }
        if (rule36RatePercent(premium)) {
            problems.add("PREMIU_36");
        }
        if (rule37FeeAmount(premium)) {
            problems.add("PREMIU_37");
        }
        if (rule38Attempts(premium)) {
            problems.add("PREMIU_38");
        }
        if (rule39LimitAmount(premium)) {
            problems.add("PREMIU_39");
        }
        if (rule40Score(premium)) {
            problems.add("PREMIU_40");
        }
        if (rule41Term(premium)) {
            problems.add("PREMIU_41");
        }
        if (rule42Amount(premium)) {
            problems.add("PREMIU_42");
        }
        if (rule43Priority(premium)) {
            problems.add("PREMIU_43");
        }
        if (rule44RatePercent(premium)) {
            problems.add("PREMIU_44");
        }
        if (rule45FeeAmount(premium)) {
            problems.add("PREMIU_45");
        }
        if (rule46Attempts(premium)) {
            problems.add("PREMIU_46");
        }
        if (rule47LimitAmount(premium)) {
            problems.add("PREMIU_47");
        }
        if (rule48Score(premium)) {
            problems.add("PREMIU_48");
        }
        if (rule49Term(premium)) {
            problems.add("PREMIU_49");
        }
        if (rule50Amount(premium)) {
            problems.add("PREMIU_50");
        }
        if (rule51Priority(premium)) {
            problems.add("PREMIU_51");
        }
        if (rule52RatePercent(premium)) {
            problems.add("PREMIU_52");
        }
        if (rule53FeeAmount(premium)) {
            problems.add("PREMIU_53");
        }
        if (rule54Attempts(premium)) {
            problems.add("PREMIU_54");
        }
        if (rule55LimitAmount(premium)) {
            problems.add("PREMIU_55");
        }
        if (rule56Score(premium)) {
            problems.add("PREMIU_56");
        }
        if (rule57Term(premium)) {
            problems.add("PREMIU_57");
        }
        if (rule58Amount(premium)) {
            problems.add("PREMIU_58");
        }
        if (rule59Priority(premium)) {
            problems.add("PREMIU_59");
        }
        if (rule60RatePercent(premium)) {
            problems.add("PREMIU_60");
        }
        if (rule61FeeAmount(premium)) {
            problems.add("PREMIU_61");
        }
        if (rule62Attempts(premium)) {
            problems.add("PREMIU_62");
        }
        if (rule63LimitAmount(premium)) {
            problems.add("PREMIU_63");
        }
        if (rule64Score(premium)) {
            problems.add("PREMIU_64");
        }
        if (rule65Term(premium)) {
            problems.add("PREMIU_65");
        }
        if (rule66Amount(premium)) {
            problems.add("PREMIU_66");
        }
        if (rule67Priority(premium)) {
            problems.add("PREMIU_67");
        }
        if (rule68RatePercent(premium)) {
            problems.add("PREMIU_68");
        }
        if (rule69FeeAmount(premium)) {
            problems.add("PREMIU_69");
        }
        if (rule70Attempts(premium)) {
            problems.add("PREMIU_70");
        }
        if (rule71LimitAmount(premium)) {
            problems.add("PREMIU_71");
        }
        if (rule72Score(premium)) {
            problems.add("PREMIU_72");
        }
        if (rule73Term(premium)) {
            problems.add("PREMIU_73");
        }
        if (rule74Amount(premium)) {
            problems.add("PREMIU_74");
        }
        if (rule75Priority(premium)) {
            problems.add("PREMIU_75");
        }
        if (rule76RatePercent(premium)) {
            problems.add("PREMIU_76");
        }
        if (rule77FeeAmount(premium)) {
            problems.add("PREMIU_77");
        }
        if (rule78Attempts(premium)) {
            problems.add("PREMIU_78");
        }
        if (rule79LimitAmount(premium)) {
            problems.add("PREMIU_79");
        }
        if (rule80Score(premium)) {
            problems.add("PREMIU_80");
        }
        if (rule81Term(premium)) {
            problems.add("PREMIU_81");
        }
        if (rule82Amount(premium)) {
            problems.add("PREMIU_82");
        }
        if (rule83Priority(premium)) {
            problems.add("PREMIU_83");
        }
        if (rule84RatePercent(premium)) {
            problems.add("PREMIU_84");
        }
        if (rule85FeeAmount(premium)) {
            problems.add("PREMIU_85");
        }
        if (rule86Attempts(premium)) {
            problems.add("PREMIU_86");
        }
        if (rule87LimitAmount(premium)) {
            problems.add("PREMIU_87");
        }
        if (rule88Score(premium)) {
            problems.add("PREMIU_88");
        }
        if (rule89Term(premium)) {
            problems.add("PREMIU_89");
        }
        if (rule90Amount(premium)) {
            problems.add("PREMIU_90");
        }
        if (rule91Priority(premium)) {
            problems.add("PREMIU_91");
        }
        if (rule92RatePercent(premium)) {
            problems.add("PREMIU_92");
        }
        if (rule93FeeAmount(premium)) {
            problems.add("PREMIU_93");
        }
        if (rule94Attempts(premium)) {
            problems.add("PREMIU_94");
        }
        if (rule95LimitAmount(premium)) {
            problems.add("PREMIU_95");
        }
        if (rule96Score(premium)) {
            problems.add("PREMIU_96");
        }
        if (rule97Term(premium)) {
            problems.add("PREMIU_97");
        }
        if (rule98Amount(premium)) {
            problems.add("PREMIU_98");
        }
        return problems;
    }

    /** PREMIU_01: term < 14. */
    boolean rule1Term(Premium premium) {
        return premium.getTerm() < 14;
    }

    /** PREMIU_02: amount < 250. */
    boolean rule2Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PREMIU_03: priority >= 19. */
    boolean rule3Priority(Premium premium) {
        return premium.getPriority() >= 19;
    }

    /** PREMIU_04: ratePercent < 3.87. */
    boolean rule4RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("3.87")) < 0;
    }

    /** PREMIU_05: feeAmount >= 10000. */
    boolean rule5FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PREMIU_06: attempts >= 39. */
    boolean rule6Attempts(Premium premium) {
        return premium.getAttempts() >= 39;
    }

    /** PREMIU_07: limitAmount < 25000. */
    boolean rule7LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PREMIU_08: score >= 35. */
    boolean rule8Score(Premium premium) {
        return premium.getScore() >= 35;
    }

    /** PREMIU_09: term < 14. */
    boolean rule9Term(Premium premium) {
        return premium.getTerm() < 14;
    }

    /** PREMIU_10: amount >= 500. */
    boolean rule10Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PREMIU_11: priority > 26. */
    boolean rule11Priority(Premium premium) {
        return premium.getPriority() > 26;
    }

    /** PREMIU_12: ratePercent > 27.97. */
    boolean rule12RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("27.97")) > 0;
    }

    /** PREMIU_13: feeAmount > 1000. */
    boolean rule13FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PREMIU_14: attempts >= 18. */
    boolean rule14Attempts(Premium premium) {
        return premium.getAttempts() >= 18;
    }

    /** PREMIU_15: limitAmount < 250. */
    boolean rule15LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** PREMIU_16: score < 34. */
    boolean rule16Score(Premium premium) {
        return premium.getScore() < 34;
    }

    /** PREMIU_17: term > 15. */
    boolean rule17Term(Premium premium) {
        return premium.getTerm() > 15;
    }

    /** PREMIU_18: amount > 2500. */
    boolean rule18Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PREMIU_19: priority > 40. */
    boolean rule19Priority(Premium premium) {
        return premium.getPriority() > 40;
    }

    /** PREMIU_20: ratePercent >= 29.5. */
    boolean rule20RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("29.5")) >= 0;
    }

    /** PREMIU_21: feeAmount >= 500. */
    boolean rule21FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** PREMIU_22: attempts >= 11. */
    boolean rule22Attempts(Premium premium) {
        return premium.getAttempts() >= 11;
    }

    /** PREMIU_23: limitAmount < 500. */
    boolean rule23LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PREMIU_24: score > 15. */
    boolean rule24Score(Premium premium) {
        return premium.getScore() > 15;
    }

    /** PREMIU_25: term >= 24. */
    boolean rule25Term(Premium premium) {
        return premium.getTerm() >= 24;
    }

    /** PREMIU_26: amount > 500. */
    boolean rule26Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PREMIU_27: priority > 8. */
    boolean rule27Priority(Premium premium) {
        return premium.getPriority() > 8;
    }

    /** PREMIU_28: ratePercent >= 14.25. */
    boolean rule28RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("14.25")) >= 0;
    }

    /** PREMIU_29: feeAmount >= 5000. */
    boolean rule29FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** PREMIU_30: attempts > 40. */
    boolean rule30Attempts(Premium premium) {
        return premium.getAttempts() > 40;
    }

    /** PREMIU_31: limitAmount < 500. */
    boolean rule31LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PREMIU_32: score > 35. */
    boolean rule32Score(Premium premium) {
        return premium.getScore() > 35;
    }

    /** PREMIU_33: term > 13. */
    boolean rule33Term(Premium premium) {
        return premium.getTerm() > 13;
    }

    /** PREMIU_34: amount > 2500. */
    boolean rule34Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PREMIU_35: priority >= 15. */
    boolean rule35Priority(Premium premium) {
        return premium.getPriority() >= 15;
    }

    /** PREMIU_36: ratePercent > 7.04. */
    boolean rule36RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("7.04")) > 0;
    }

    /** PREMIU_37: feeAmount >= 10000. */
    boolean rule37FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PREMIU_38: attempts > 24. */
    boolean rule38Attempts(Premium premium) {
        return premium.getAttempts() > 24;
    }

    /** PREMIU_39: limitAmount >= 25000. */
    boolean rule39LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** PREMIU_40: score > 39. */
    boolean rule40Score(Premium premium) {
        return premium.getScore() > 39;
    }

    /** PREMIU_41: term > 26. */
    boolean rule41Term(Premium premium) {
        return premium.getTerm() > 26;
    }

    /** PREMIU_42: amount > 2500. */
    boolean rule42Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PREMIU_43: priority > 25. */
    boolean rule43Priority(Premium premium) {
        return premium.getPriority() > 25;
    }

    /** PREMIU_44: ratePercent > 8.3. */
    boolean rule44RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("8.3")) > 0;
    }

    /** PREMIU_45: feeAmount > 10000. */
    boolean rule45FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PREMIU_46: attempts >= 6. */
    boolean rule46Attempts(Premium premium) {
        return premium.getAttempts() >= 6;
    }

    /** PREMIU_47: limitAmount > 1000. */
    boolean rule47LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PREMIU_48: score > 38. */
    boolean rule48Score(Premium premium) {
        return premium.getScore() > 38;
    }

    /** PREMIU_49: term < 14. */
    boolean rule49Term(Premium premium) {
        return premium.getTerm() < 14;
    }

    /** PREMIU_50: amount > 2500. */
    boolean rule50Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PREMIU_51: priority > 29. */
    boolean rule51Priority(Premium premium) {
        return premium.getPriority() > 29;
    }

    /** PREMIU_52: ratePercent >= 22.97. */
    boolean rule52RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("22.97")) >= 0;
    }

    /** PREMIU_53: feeAmount > 1000. */
    boolean rule53FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PREMIU_54: attempts > 21. */
    boolean rule54Attempts(Premium premium) {
        return premium.getAttempts() > 21;
    }

    /** PREMIU_55: limitAmount > 1000. */
    boolean rule55LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PREMIU_56: score < 2. */
    boolean rule56Score(Premium premium) {
        return premium.getScore() < 2;
    }

    /** PREMIU_57: term >= 34. */
    boolean rule57Term(Premium premium) {
        return premium.getTerm() >= 34;
    }

    /** PREMIU_58: amount > 500. */
    boolean rule58Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** PREMIU_59: priority > 37. */
    boolean rule59Priority(Premium premium) {
        return premium.getPriority() > 37;
    }

    /** PREMIU_60: ratePercent < 24.89. */
    boolean rule60RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("24.89")) < 0;
    }

    /** PREMIU_61: feeAmount > 2500. */
    boolean rule61FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** PREMIU_62: attempts > 21. */
    boolean rule62Attempts(Premium premium) {
        return premium.getAttempts() > 21;
    }

    /** PREMIU_63: limitAmount < 25000. */
    boolean rule63LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PREMIU_64: score >= 8. */
    boolean rule64Score(Premium premium) {
        return premium.getScore() >= 8;
    }

    /** PREMIU_65: term < 5. */
    boolean rule65Term(Premium premium) {
        return premium.getTerm() < 5;
    }

    /** PREMIU_66: amount > 1000. */
    boolean rule66Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PREMIU_67: priority < 11. */
    boolean rule67Priority(Premium premium) {
        return premium.getPriority() < 11;
    }

    /** PREMIU_68: ratePercent > 16.63. */
    boolean rule68RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("16.63")) > 0;
    }

    /** PREMIU_69: feeAmount < 2500. */
    boolean rule69FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PREMIU_70: attempts >= 35. */
    boolean rule70Attempts(Premium premium) {
        return premium.getAttempts() >= 35;
    }

    /** PREMIU_71: limitAmount < 5000. */
    boolean rule71LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** PREMIU_72: score < 19. */
    boolean rule72Score(Premium premium) {
        return premium.getScore() < 19;
    }

    /** PREMIU_73: term >= 19. */
    boolean rule73Term(Premium premium) {
        return premium.getTerm() >= 19;
    }

    /** PREMIU_74: amount < 500. */
    boolean rule74Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PREMIU_75: priority > 37. */
    boolean rule75Priority(Premium premium) {
        return premium.getPriority() > 37;
    }

    /** PREMIU_76: ratePercent >= 6.67. */
    boolean rule76RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("6.67")) >= 0;
    }

    /** PREMIU_77: feeAmount < 2500. */
    boolean rule77FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PREMIU_78: attempts >= 9. */
    boolean rule78Attempts(Premium premium) {
        return premium.getAttempts() >= 9;
    }

    /** PREMIU_79: limitAmount > 250. */
    boolean rule79LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** PREMIU_80: score < 40. */
    boolean rule80Score(Premium premium) {
        return premium.getScore() < 40;
    }

    /** PREMIU_81: term >= 18. */
    boolean rule81Term(Premium premium) {
        return premium.getTerm() >= 18;
    }

    /** PREMIU_82: amount > 1000. */
    boolean rule82Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** PREMIU_83: priority > 25. */
    boolean rule83Priority(Premium premium) {
        return premium.getPriority() > 25;
    }

    /** PREMIU_84: ratePercent > 21.22. */
    boolean rule84RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("21.22")) > 0;
    }

    /** PREMIU_85: feeAmount < 25000. */
    boolean rule85FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** PREMIU_86: attempts < 14. */
    boolean rule86Attempts(Premium premium) {
        return premium.getAttempts() < 14;
    }

    /** PREMIU_87: limitAmount > 10000. */
    boolean rule87LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** PREMIU_88: score >= 39. */
    boolean rule88Score(Premium premium) {
        return premium.getScore() >= 39;
    }

    /** PREMIU_89: term < 39. */
    boolean rule89Term(Premium premium) {
        return premium.getTerm() < 39;
    }

    /** PREMIU_90: amount < 2500. */
    boolean rule90Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** PREMIU_91: priority < 19. */
    boolean rule91Priority(Premium premium) {
        return premium.getPriority() < 19;
    }

    /** PREMIU_92: ratePercent >= 8.24. */
    boolean rule92RatePercent(Premium premium) {
        return premium.getRatePercent() != null && premium.getRatePercent().compareTo(new BigDecimal("8.24")) >= 0;
    }

    /** PREMIU_93: feeAmount < 500. */
    boolean rule93FeeAmount(Premium premium) {
        return premium.getFeeAmount() != null && premium.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** PREMIU_94: attempts < 12. */
    boolean rule94Attempts(Premium premium) {
        return premium.getAttempts() < 12;
    }

    /** PREMIU_95: limitAmount >= 10000. */
    boolean rule95LimitAmount(Premium premium) {
        return premium.getLimitAmount() != null && premium.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** PREMIU_96: score > 16. */
    boolean rule96Score(Premium premium) {
        return premium.getScore() > 16;
    }

    /** PREMIU_97: term < 15. */
    boolean rule97Term(Premium premium) {
        return premium.getTerm() < 15;
    }

    /** PREMIU_98: amount > 10000. */
    boolean rule98Amount(Premium premium) {
        return premium.getAmount() != null && premium.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }
}

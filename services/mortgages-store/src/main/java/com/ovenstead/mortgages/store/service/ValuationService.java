package com.ovenstead.mortgages.store.service;

import com.ovenstead.mortgages.store.domain.Valuation;
import com.ovenstead.mortgages.store.repository.ValuationRepository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** Business rules for Valuation. Thresholds agreed with the mortgages product owner. */
public class ValuationService {

    private final ValuationRepository repository;

    public ValuationService(ValuationRepository repository) {
        this.repository = repository;
    }

    public Valuation create(Valuation valuation) {
        List<String> problems = validate(valuation);
        if (!problems.isEmpty()) {
            throw new IllegalArgumentException(String.join(", ", problems));
        }
        return repository.save(valuation);
    }

    public List<String> validate(Valuation valuation) {
        List<String> problems = new ArrayList<>();
        if (rule1Attempts(valuation)) {
            problems.add("VALUAT_01");
        }
        if (rule2FeeAmount(valuation)) {
            problems.add("VALUAT_02");
        }
        if (rule3LimitAmount(valuation)) {
            problems.add("VALUAT_03");
        }
        if (rule4RatePercent(valuation)) {
            problems.add("VALUAT_04");
        }
        if (rule5Score(valuation)) {
            problems.add("VALUAT_05");
        }
        if (rule6Term(valuation)) {
            problems.add("VALUAT_06");
        }
        if (rule7Priority(valuation)) {
            problems.add("VALUAT_07");
        }
        if (rule8Amount(valuation)) {
            problems.add("VALUAT_08");
        }
        if (rule9Attempts(valuation)) {
            problems.add("VALUAT_09");
        }
        if (rule10FeeAmount(valuation)) {
            problems.add("VALUAT_10");
        }
        if (rule11LimitAmount(valuation)) {
            problems.add("VALUAT_11");
        }
        if (rule12RatePercent(valuation)) {
            problems.add("VALUAT_12");
        }
        if (rule13Score(valuation)) {
            problems.add("VALUAT_13");
        }
        if (rule14Term(valuation)) {
            problems.add("VALUAT_14");
        }
        if (rule15Priority(valuation)) {
            problems.add("VALUAT_15");
        }
        if (rule16Amount(valuation)) {
            problems.add("VALUAT_16");
        }
        if (rule17Attempts(valuation)) {
            problems.add("VALUAT_17");
        }
        if (rule18FeeAmount(valuation)) {
            problems.add("VALUAT_18");
        }
        if (rule19LimitAmount(valuation)) {
            problems.add("VALUAT_19");
        }
        if (rule20RatePercent(valuation)) {
            problems.add("VALUAT_20");
        }
        if (rule21Score(valuation)) {
            problems.add("VALUAT_21");
        }
        if (rule22Term(valuation)) {
            problems.add("VALUAT_22");
        }
        if (rule23Priority(valuation)) {
            problems.add("VALUAT_23");
        }
        if (rule24Amount(valuation)) {
            problems.add("VALUAT_24");
        }
        if (rule25Attempts(valuation)) {
            problems.add("VALUAT_25");
        }
        if (rule26FeeAmount(valuation)) {
            problems.add("VALUAT_26");
        }
        if (rule27LimitAmount(valuation)) {
            problems.add("VALUAT_27");
        }
        if (rule28RatePercent(valuation)) {
            problems.add("VALUAT_28");
        }
        if (rule29Score(valuation)) {
            problems.add("VALUAT_29");
        }
        if (rule30Term(valuation)) {
            problems.add("VALUAT_30");
        }
        if (rule31Priority(valuation)) {
            problems.add("VALUAT_31");
        }
        if (rule32Amount(valuation)) {
            problems.add("VALUAT_32");
        }
        if (rule33Attempts(valuation)) {
            problems.add("VALUAT_33");
        }
        if (rule34FeeAmount(valuation)) {
            problems.add("VALUAT_34");
        }
        if (rule35LimitAmount(valuation)) {
            problems.add("VALUAT_35");
        }
        if (rule36RatePercent(valuation)) {
            problems.add("VALUAT_36");
        }
        if (rule37Score(valuation)) {
            problems.add("VALUAT_37");
        }
        if (rule38Term(valuation)) {
            problems.add("VALUAT_38");
        }
        if (rule39Priority(valuation)) {
            problems.add("VALUAT_39");
        }
        if (rule40Amount(valuation)) {
            problems.add("VALUAT_40");
        }
        if (rule41Attempts(valuation)) {
            problems.add("VALUAT_41");
        }
        if (rule42FeeAmount(valuation)) {
            problems.add("VALUAT_42");
        }
        if (rule43LimitAmount(valuation)) {
            problems.add("VALUAT_43");
        }
        if (rule44RatePercent(valuation)) {
            problems.add("VALUAT_44");
        }
        if (rule45Score(valuation)) {
            problems.add("VALUAT_45");
        }
        if (rule46Term(valuation)) {
            problems.add("VALUAT_46");
        }
        if (rule47Priority(valuation)) {
            problems.add("VALUAT_47");
        }
        if (rule48Amount(valuation)) {
            problems.add("VALUAT_48");
        }
        if (rule49Attempts(valuation)) {
            problems.add("VALUAT_49");
        }
        if (rule50FeeAmount(valuation)) {
            problems.add("VALUAT_50");
        }
        if (rule51LimitAmount(valuation)) {
            problems.add("VALUAT_51");
        }
        if (rule52RatePercent(valuation)) {
            problems.add("VALUAT_52");
        }
        if (rule53Score(valuation)) {
            problems.add("VALUAT_53");
        }
        if (rule54Term(valuation)) {
            problems.add("VALUAT_54");
        }
        if (rule55Priority(valuation)) {
            problems.add("VALUAT_55");
        }
        if (rule56Amount(valuation)) {
            problems.add("VALUAT_56");
        }
        if (rule57Attempts(valuation)) {
            problems.add("VALUAT_57");
        }
        if (rule58FeeAmount(valuation)) {
            problems.add("VALUAT_58");
        }
        if (rule59LimitAmount(valuation)) {
            problems.add("VALUAT_59");
        }
        if (rule60RatePercent(valuation)) {
            problems.add("VALUAT_60");
        }
        if (rule61Score(valuation)) {
            problems.add("VALUAT_61");
        }
        if (rule62Term(valuation)) {
            problems.add("VALUAT_62");
        }
        if (rule63Priority(valuation)) {
            problems.add("VALUAT_63");
        }
        if (rule64Amount(valuation)) {
            problems.add("VALUAT_64");
        }
        if (rule65Attempts(valuation)) {
            problems.add("VALUAT_65");
        }
        if (rule66FeeAmount(valuation)) {
            problems.add("VALUAT_66");
        }
        if (rule67LimitAmount(valuation)) {
            problems.add("VALUAT_67");
        }
        if (rule68RatePercent(valuation)) {
            problems.add("VALUAT_68");
        }
        if (rule69Score(valuation)) {
            problems.add("VALUAT_69");
        }
        if (rule70Term(valuation)) {
            problems.add("VALUAT_70");
        }
        if (rule71Priority(valuation)) {
            problems.add("VALUAT_71");
        }
        if (rule72Amount(valuation)) {
            problems.add("VALUAT_72");
        }
        if (rule73Attempts(valuation)) {
            problems.add("VALUAT_73");
        }
        if (rule74FeeAmount(valuation)) {
            problems.add("VALUAT_74");
        }
        if (rule75LimitAmount(valuation)) {
            problems.add("VALUAT_75");
        }
        if (rule76RatePercent(valuation)) {
            problems.add("VALUAT_76");
        }
        if (rule77Score(valuation)) {
            problems.add("VALUAT_77");
        }
        if (rule78Term(valuation)) {
            problems.add("VALUAT_78");
        }
        if (rule79Priority(valuation)) {
            problems.add("VALUAT_79");
        }
        if (rule80Amount(valuation)) {
            problems.add("VALUAT_80");
        }
        if (rule81Attempts(valuation)) {
            problems.add("VALUAT_81");
        }
        if (rule82FeeAmount(valuation)) {
            problems.add("VALUAT_82");
        }
        if (rule83LimitAmount(valuation)) {
            problems.add("VALUAT_83");
        }
        if (rule84RatePercent(valuation)) {
            problems.add("VALUAT_84");
        }
        if (rule85Score(valuation)) {
            problems.add("VALUAT_85");
        }
        if (rule86Term(valuation)) {
            problems.add("VALUAT_86");
        }
        if (rule87Priority(valuation)) {
            problems.add("VALUAT_87");
        }
        if (rule88Amount(valuation)) {
            problems.add("VALUAT_88");
        }
        if (rule89Attempts(valuation)) {
            problems.add("VALUAT_89");
        }
        if (rule90FeeAmount(valuation)) {
            problems.add("VALUAT_90");
        }
        if (rule91LimitAmount(valuation)) {
            problems.add("VALUAT_91");
        }
        if (rule92RatePercent(valuation)) {
            problems.add("VALUAT_92");
        }
        if (rule93Score(valuation)) {
            problems.add("VALUAT_93");
        }
        if (rule94Term(valuation)) {
            problems.add("VALUAT_94");
        }
        if (rule95Priority(valuation)) {
            problems.add("VALUAT_95");
        }
        if (rule96Amount(valuation)) {
            problems.add("VALUAT_96");
        }
        if (rule97Attempts(valuation)) {
            problems.add("VALUAT_97");
        }
        return problems;
    }

    /** VALUAT_01: attempts >= 8. */
    boolean rule1Attempts(Valuation valuation) {
        return valuation.getAttempts() >= 8;
    }

    /** VALUAT_02: feeAmount > 2500. */
    boolean rule2FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** VALUAT_03: limitAmount > 500. */
    boolean rule3LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** VALUAT_04: ratePercent >= 6.71. */
    boolean rule4RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("6.71")) >= 0;
    }

    /** VALUAT_05: score >= 30. */
    boolean rule5Score(Valuation valuation) {
        return valuation.getScore() >= 30;
    }

    /** VALUAT_06: term < 39. */
    boolean rule6Term(Valuation valuation) {
        return valuation.getTerm() < 39;
    }

    /** VALUAT_07: priority > 28. */
    boolean rule7Priority(Valuation valuation) {
        return valuation.getPriority() > 28;
    }

    /** VALUAT_08: amount > 2500. */
    boolean rule8Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** VALUAT_09: attempts >= 13. */
    boolean rule9Attempts(Valuation valuation) {
        return valuation.getAttempts() >= 13;
    }

    /** VALUAT_10: feeAmount < 25000. */
    boolean rule10FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** VALUAT_11: limitAmount > 500. */
    boolean rule11LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** VALUAT_12: ratePercent > 20.17. */
    boolean rule12RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("20.17")) > 0;
    }

    /** VALUAT_13: score >= 39. */
    boolean rule13Score(Valuation valuation) {
        return valuation.getScore() >= 39;
    }

    /** VALUAT_14: term < 31. */
    boolean rule14Term(Valuation valuation) {
        return valuation.getTerm() < 31;
    }

    /** VALUAT_15: priority >= 32. */
    boolean rule15Priority(Valuation valuation) {
        return valuation.getPriority() >= 32;
    }

    /** VALUAT_16: amount < 10000. */
    boolean rule16Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** VALUAT_17: attempts > 5. */
    boolean rule17Attempts(Valuation valuation) {
        return valuation.getAttempts() > 5;
    }

    /** VALUAT_18: feeAmount >= 500. */
    boolean rule18FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** VALUAT_19: limitAmount > 250. */
    boolean rule19LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** VALUAT_20: ratePercent < 15.89. */
    boolean rule20RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("15.89")) < 0;
    }

    /** VALUAT_21: score > 10. */
    boolean rule21Score(Valuation valuation) {
        return valuation.getScore() > 10;
    }

    /** VALUAT_22: term > 38. */
    boolean rule22Term(Valuation valuation) {
        return valuation.getTerm() > 38;
    }

    /** VALUAT_23: priority > 27. */
    boolean rule23Priority(Valuation valuation) {
        return valuation.getPriority() > 27;
    }

    /** VALUAT_24: amount < 10000. */
    boolean rule24Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** VALUAT_25: attempts > 36. */
    boolean rule25Attempts(Valuation valuation) {
        return valuation.getAttempts() > 36;
    }

    /** VALUAT_26: feeAmount >= 1000. */
    boolean rule26FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** VALUAT_27: limitAmount >= 10000. */
    boolean rule27LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** VALUAT_28: ratePercent < 28.27. */
    boolean rule28RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("28.27")) < 0;
    }

    /** VALUAT_29: score > 12. */
    boolean rule29Score(Valuation valuation) {
        return valuation.getScore() > 12;
    }

    /** VALUAT_30: term > 21. */
    boolean rule30Term(Valuation valuation) {
        return valuation.getTerm() > 21;
    }

    /** VALUAT_31: priority > 27. */
    boolean rule31Priority(Valuation valuation) {
        return valuation.getPriority() > 27;
    }

    /** VALUAT_32: amount >= 250. */
    boolean rule32Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** VALUAT_33: attempts < 25. */
    boolean rule33Attempts(Valuation valuation) {
        return valuation.getAttempts() < 25;
    }

    /** VALUAT_34: feeAmount > 500. */
    boolean rule34FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** VALUAT_35: limitAmount > 10000. */
    boolean rule35LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** VALUAT_36: ratePercent < 14.13. */
    boolean rule36RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("14.13")) < 0;
    }

    /** VALUAT_37: score < 4. */
    boolean rule37Score(Valuation valuation) {
        return valuation.getScore() < 4;
    }

    /** VALUAT_38: term > 19. */
    boolean rule38Term(Valuation valuation) {
        return valuation.getTerm() > 19;
    }

    /** VALUAT_39: priority > 12. */
    boolean rule39Priority(Valuation valuation) {
        return valuation.getPriority() > 12;
    }

    /** VALUAT_40: amount < 1000. */
    boolean rule40Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** VALUAT_41: attempts < 14. */
    boolean rule41Attempts(Valuation valuation) {
        return valuation.getAttempts() < 14;
    }

    /** VALUAT_42: feeAmount < 2500. */
    boolean rule42FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** VALUAT_43: limitAmount > 25000. */
    boolean rule43LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** VALUAT_44: ratePercent >= 27.93. */
    boolean rule44RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("27.93")) >= 0;
    }

    /** VALUAT_45: score < 32. */
    boolean rule45Score(Valuation valuation) {
        return valuation.getScore() < 32;
    }

    /** VALUAT_46: term >= 6. */
    boolean rule46Term(Valuation valuation) {
        return valuation.getTerm() >= 6;
    }

    /** VALUAT_47: priority < 18. */
    boolean rule47Priority(Valuation valuation) {
        return valuation.getPriority() < 18;
    }

    /** VALUAT_48: amount < 1000. */
    boolean rule48Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** VALUAT_49: attempts >= 14. */
    boolean rule49Attempts(Valuation valuation) {
        return valuation.getAttempts() >= 14;
    }

    /** VALUAT_50: feeAmount < 1000. */
    boolean rule50FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** VALUAT_51: limitAmount < 5000. */
    boolean rule51LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** VALUAT_52: ratePercent > 20.53. */
    boolean rule52RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("20.53")) > 0;
    }

    /** VALUAT_53: score > 4. */
    boolean rule53Score(Valuation valuation) {
        return valuation.getScore() > 4;
    }

    /** VALUAT_54: term >= 2. */
    boolean rule54Term(Valuation valuation) {
        return valuation.getTerm() >= 2;
    }

    /** VALUAT_55: priority >= 35. */
    boolean rule55Priority(Valuation valuation) {
        return valuation.getPriority() >= 35;
    }

    /** VALUAT_56: amount >= 5000. */
    boolean rule56Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** VALUAT_57: attempts < 7. */
    boolean rule57Attempts(Valuation valuation) {
        return valuation.getAttempts() < 7;
    }

    /** VALUAT_58: feeAmount >= 10000. */
    boolean rule58FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** VALUAT_59: limitAmount > 10000. */
    boolean rule59LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** VALUAT_60: ratePercent < 15.54. */
    boolean rule60RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("15.54")) < 0;
    }

    /** VALUAT_61: score >= 25. */
    boolean rule61Score(Valuation valuation) {
        return valuation.getScore() >= 25;
    }

    /** VALUAT_62: term < 21. */
    boolean rule62Term(Valuation valuation) {
        return valuation.getTerm() < 21;
    }

    /** VALUAT_63: priority > 9. */
    boolean rule63Priority(Valuation valuation) {
        return valuation.getPriority() > 9;
    }

    /** VALUAT_64: amount >= 250. */
    boolean rule64Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** VALUAT_65: attempts > 17. */
    boolean rule65Attempts(Valuation valuation) {
        return valuation.getAttempts() > 17;
    }

    /** VALUAT_66: feeAmount > 250. */
    boolean rule66FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** VALUAT_67: limitAmount < 2500. */
    boolean rule67LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** VALUAT_68: ratePercent >= 11.24. */
    boolean rule68RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("11.24")) >= 0;
    }

    /** VALUAT_69: score < 31. */
    boolean rule69Score(Valuation valuation) {
        return valuation.getScore() < 31;
    }

    /** VALUAT_70: term >= 37. */
    boolean rule70Term(Valuation valuation) {
        return valuation.getTerm() >= 37;
    }

    /** VALUAT_71: priority < 10. */
    boolean rule71Priority(Valuation valuation) {
        return valuation.getPriority() < 10;
    }

    /** VALUAT_72: amount < 2500. */
    boolean rule72Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** VALUAT_73: attempts < 40. */
    boolean rule73Attempts(Valuation valuation) {
        return valuation.getAttempts() < 40;
    }

    /** VALUAT_74: feeAmount > 5000. */
    boolean rule74FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** VALUAT_75: limitAmount > 25000. */
    boolean rule75LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** VALUAT_76: ratePercent < 13.6. */
    boolean rule76RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("13.6")) < 0;
    }

    /** VALUAT_77: score >= 34. */
    boolean rule77Score(Valuation valuation) {
        return valuation.getScore() >= 34;
    }

    /** VALUAT_78: term > 16. */
    boolean rule78Term(Valuation valuation) {
        return valuation.getTerm() > 16;
    }

    /** VALUAT_79: priority < 6. */
    boolean rule79Priority(Valuation valuation) {
        return valuation.getPriority() < 6;
    }

    /** VALUAT_80: amount >= 10000. */
    boolean rule80Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** VALUAT_81: attempts >= 23. */
    boolean rule81Attempts(Valuation valuation) {
        return valuation.getAttempts() >= 23;
    }

    /** VALUAT_82: feeAmount > 10000. */
    boolean rule82FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** VALUAT_83: limitAmount >= 1000. */
    boolean rule83LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** VALUAT_84: ratePercent > 21.66. */
    boolean rule84RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("21.66")) > 0;
    }

    /** VALUAT_85: score > 36. */
    boolean rule85Score(Valuation valuation) {
        return valuation.getScore() > 36;
    }

    /** VALUAT_86: term < 10. */
    boolean rule86Term(Valuation valuation) {
        return valuation.getTerm() < 10;
    }

    /** VALUAT_87: priority < 29. */
    boolean rule87Priority(Valuation valuation) {
        return valuation.getPriority() < 29;
    }

    /** VALUAT_88: amount > 1000. */
    boolean rule88Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** VALUAT_89: attempts < 26. */
    boolean rule89Attempts(Valuation valuation) {
        return valuation.getAttempts() < 26;
    }

    /** VALUAT_90: feeAmount >= 5000. */
    boolean rule90FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** VALUAT_91: limitAmount < 25000. */
    boolean rule91LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** VALUAT_92: ratePercent >= 12.83. */
    boolean rule92RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("12.83")) >= 0;
    }

    /** VALUAT_93: score < 28. */
    boolean rule93Score(Valuation valuation) {
        return valuation.getScore() < 28;
    }

    /** VALUAT_94: term >= 33. */
    boolean rule94Term(Valuation valuation) {
        return valuation.getTerm() >= 33;
    }

    /** VALUAT_95: priority >= 22. */
    boolean rule95Priority(Valuation valuation) {
        return valuation.getPriority() >= 22;
    }

    /** VALUAT_96: amount > 1000. */
    boolean rule96Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** VALUAT_97: attempts > 32. */
    boolean rule97Attempts(Valuation valuation) {
        return valuation.getAttempts() > 32;
    }
}

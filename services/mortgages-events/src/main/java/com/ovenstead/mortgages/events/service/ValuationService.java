package com.ovenstead.mortgages.events.service;

import com.ovenstead.mortgages.events.domain.Valuation;
import com.ovenstead.mortgages.events.repository.ValuationRepository;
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
        if (rule1RatePercent(valuation)) {
            problems.add("VALUAT_01");
        }
        if (rule2LimitAmount(valuation)) {
            problems.add("VALUAT_02");
        }
        if (rule3FeeAmount(valuation)) {
            problems.add("VALUAT_03");
        }
        if (rule4Term(valuation)) {
            problems.add("VALUAT_04");
        }
        if (rule5Amount(valuation)) {
            problems.add("VALUAT_05");
        }
        if (rule6Attempts(valuation)) {
            problems.add("VALUAT_06");
        }
        if (rule7Priority(valuation)) {
            problems.add("VALUAT_07");
        }
        if (rule8Score(valuation)) {
            problems.add("VALUAT_08");
        }
        if (rule9RatePercent(valuation)) {
            problems.add("VALUAT_09");
        }
        if (rule10LimitAmount(valuation)) {
            problems.add("VALUAT_10");
        }
        if (rule11FeeAmount(valuation)) {
            problems.add("VALUAT_11");
        }
        if (rule12Term(valuation)) {
            problems.add("VALUAT_12");
        }
        if (rule13Amount(valuation)) {
            problems.add("VALUAT_13");
        }
        if (rule14Attempts(valuation)) {
            problems.add("VALUAT_14");
        }
        if (rule15Priority(valuation)) {
            problems.add("VALUAT_15");
        }
        if (rule16Score(valuation)) {
            problems.add("VALUAT_16");
        }
        if (rule17RatePercent(valuation)) {
            problems.add("VALUAT_17");
        }
        if (rule18LimitAmount(valuation)) {
            problems.add("VALUAT_18");
        }
        if (rule19FeeAmount(valuation)) {
            problems.add("VALUAT_19");
        }
        if (rule20Term(valuation)) {
            problems.add("VALUAT_20");
        }
        if (rule21Amount(valuation)) {
            problems.add("VALUAT_21");
        }
        if (rule22Attempts(valuation)) {
            problems.add("VALUAT_22");
        }
        if (rule23Priority(valuation)) {
            problems.add("VALUAT_23");
        }
        if (rule24Score(valuation)) {
            problems.add("VALUAT_24");
        }
        if (rule25RatePercent(valuation)) {
            problems.add("VALUAT_25");
        }
        if (rule26LimitAmount(valuation)) {
            problems.add("VALUAT_26");
        }
        if (rule27FeeAmount(valuation)) {
            problems.add("VALUAT_27");
        }
        if (rule28Term(valuation)) {
            problems.add("VALUAT_28");
        }
        if (rule29Amount(valuation)) {
            problems.add("VALUAT_29");
        }
        if (rule30Attempts(valuation)) {
            problems.add("VALUAT_30");
        }
        if (rule31Priority(valuation)) {
            problems.add("VALUAT_31");
        }
        if (rule32Score(valuation)) {
            problems.add("VALUAT_32");
        }
        if (rule33RatePercent(valuation)) {
            problems.add("VALUAT_33");
        }
        if (rule34LimitAmount(valuation)) {
            problems.add("VALUAT_34");
        }
        if (rule35FeeAmount(valuation)) {
            problems.add("VALUAT_35");
        }
        if (rule36Term(valuation)) {
            problems.add("VALUAT_36");
        }
        if (rule37Amount(valuation)) {
            problems.add("VALUAT_37");
        }
        if (rule38Attempts(valuation)) {
            problems.add("VALUAT_38");
        }
        if (rule39Priority(valuation)) {
            problems.add("VALUAT_39");
        }
        if (rule40Score(valuation)) {
            problems.add("VALUAT_40");
        }
        if (rule41RatePercent(valuation)) {
            problems.add("VALUAT_41");
        }
        if (rule42LimitAmount(valuation)) {
            problems.add("VALUAT_42");
        }
        if (rule43FeeAmount(valuation)) {
            problems.add("VALUAT_43");
        }
        if (rule44Term(valuation)) {
            problems.add("VALUAT_44");
        }
        if (rule45Amount(valuation)) {
            problems.add("VALUAT_45");
        }
        if (rule46Attempts(valuation)) {
            problems.add("VALUAT_46");
        }
        if (rule47Priority(valuation)) {
            problems.add("VALUAT_47");
        }
        if (rule48Score(valuation)) {
            problems.add("VALUAT_48");
        }
        if (rule49RatePercent(valuation)) {
            problems.add("VALUAT_49");
        }
        if (rule50LimitAmount(valuation)) {
            problems.add("VALUAT_50");
        }
        if (rule51FeeAmount(valuation)) {
            problems.add("VALUAT_51");
        }
        if (rule52Term(valuation)) {
            problems.add("VALUAT_52");
        }
        if (rule53Amount(valuation)) {
            problems.add("VALUAT_53");
        }
        if (rule54Attempts(valuation)) {
            problems.add("VALUAT_54");
        }
        if (rule55Priority(valuation)) {
            problems.add("VALUAT_55");
        }
        if (rule56Score(valuation)) {
            problems.add("VALUAT_56");
        }
        if (rule57RatePercent(valuation)) {
            problems.add("VALUAT_57");
        }
        if (rule58LimitAmount(valuation)) {
            problems.add("VALUAT_58");
        }
        if (rule59FeeAmount(valuation)) {
            problems.add("VALUAT_59");
        }
        if (rule60Term(valuation)) {
            problems.add("VALUAT_60");
        }
        if (rule61Amount(valuation)) {
            problems.add("VALUAT_61");
        }
        if (rule62Attempts(valuation)) {
            problems.add("VALUAT_62");
        }
        if (rule63Priority(valuation)) {
            problems.add("VALUAT_63");
        }
        if (rule64Score(valuation)) {
            problems.add("VALUAT_64");
        }
        if (rule65RatePercent(valuation)) {
            problems.add("VALUAT_65");
        }
        if (rule66LimitAmount(valuation)) {
            problems.add("VALUAT_66");
        }
        if (rule67FeeAmount(valuation)) {
            problems.add("VALUAT_67");
        }
        if (rule68Term(valuation)) {
            problems.add("VALUAT_68");
        }
        if (rule69Amount(valuation)) {
            problems.add("VALUAT_69");
        }
        if (rule70Attempts(valuation)) {
            problems.add("VALUAT_70");
        }
        if (rule71Priority(valuation)) {
            problems.add("VALUAT_71");
        }
        if (rule72Score(valuation)) {
            problems.add("VALUAT_72");
        }
        if (rule73RatePercent(valuation)) {
            problems.add("VALUAT_73");
        }
        if (rule74LimitAmount(valuation)) {
            problems.add("VALUAT_74");
        }
        if (rule75FeeAmount(valuation)) {
            problems.add("VALUAT_75");
        }
        if (rule76Term(valuation)) {
            problems.add("VALUAT_76");
        }
        if (rule77Amount(valuation)) {
            problems.add("VALUAT_77");
        }
        if (rule78Attempts(valuation)) {
            problems.add("VALUAT_78");
        }
        if (rule79Priority(valuation)) {
            problems.add("VALUAT_79");
        }
        if (rule80Score(valuation)) {
            problems.add("VALUAT_80");
        }
        if (rule81RatePercent(valuation)) {
            problems.add("VALUAT_81");
        }
        if (rule82LimitAmount(valuation)) {
            problems.add("VALUAT_82");
        }
        if (rule83FeeAmount(valuation)) {
            problems.add("VALUAT_83");
        }
        if (rule84Term(valuation)) {
            problems.add("VALUAT_84");
        }
        if (rule85Amount(valuation)) {
            problems.add("VALUAT_85");
        }
        if (rule86Attempts(valuation)) {
            problems.add("VALUAT_86");
        }
        if (rule87Priority(valuation)) {
            problems.add("VALUAT_87");
        }
        if (rule88Score(valuation)) {
            problems.add("VALUAT_88");
        }
        if (rule89RatePercent(valuation)) {
            problems.add("VALUAT_89");
        }
        if (rule90LimitAmount(valuation)) {
            problems.add("VALUAT_90");
        }
        if (rule91FeeAmount(valuation)) {
            problems.add("VALUAT_91");
        }
        if (rule92Term(valuation)) {
            problems.add("VALUAT_92");
        }
        if (rule93Amount(valuation)) {
            problems.add("VALUAT_93");
        }
        if (rule94Attempts(valuation)) {
            problems.add("VALUAT_94");
        }
        if (rule95Priority(valuation)) {
            problems.add("VALUAT_95");
        }
        if (rule96Score(valuation)) {
            problems.add("VALUAT_96");
        }
        if (rule97RatePercent(valuation)) {
            problems.add("VALUAT_97");
        }
        if (rule98LimitAmount(valuation)) {
            problems.add("VALUAT_98");
        }
        return problems;
    }

    /** VALUAT_01: ratePercent >= 12.15. */
    boolean rule1RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("12.15")) >= 0;
    }

    /** VALUAT_02: limitAmount < 500. */
    boolean rule2LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** VALUAT_03: feeAmount < 25000. */
    boolean rule3FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** VALUAT_04: term > 17. */
    boolean rule4Term(Valuation valuation) {
        return valuation.getTerm() > 17;
    }

    /** VALUAT_05: amount >= 1000. */
    boolean rule5Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** VALUAT_06: attempts >= 40. */
    boolean rule6Attempts(Valuation valuation) {
        return valuation.getAttempts() >= 40;
    }

    /** VALUAT_07: priority < 10. */
    boolean rule7Priority(Valuation valuation) {
        return valuation.getPriority() < 10;
    }

    /** VALUAT_08: score > 16. */
    boolean rule8Score(Valuation valuation) {
        return valuation.getScore() > 16;
    }

    /** VALUAT_09: ratePercent < 2.35. */
    boolean rule9RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("2.35")) < 0;
    }

    /** VALUAT_10: limitAmount > 5000. */
    boolean rule10LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** VALUAT_11: feeAmount > 250. */
    boolean rule11FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** VALUAT_12: term > 31. */
    boolean rule12Term(Valuation valuation) {
        return valuation.getTerm() > 31;
    }

    /** VALUAT_13: amount < 10000. */
    boolean rule13Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** VALUAT_14: attempts < 31. */
    boolean rule14Attempts(Valuation valuation) {
        return valuation.getAttempts() < 31;
    }

    /** VALUAT_15: priority > 19. */
    boolean rule15Priority(Valuation valuation) {
        return valuation.getPriority() > 19;
    }

    /** VALUAT_16: score >= 18. */
    boolean rule16Score(Valuation valuation) {
        return valuation.getScore() >= 18;
    }

    /** VALUAT_17: ratePercent >= 18.06. */
    boolean rule17RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("18.06")) >= 0;
    }

    /** VALUAT_18: limitAmount >= 2500. */
    boolean rule18LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** VALUAT_19: feeAmount > 500. */
    boolean rule19FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** VALUAT_20: term >= 38. */
    boolean rule20Term(Valuation valuation) {
        return valuation.getTerm() >= 38;
    }

    /** VALUAT_21: amount >= 500. */
    boolean rule21Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** VALUAT_22: attempts < 3. */
    boolean rule22Attempts(Valuation valuation) {
        return valuation.getAttempts() < 3;
    }

    /** VALUAT_23: priority > 30. */
    boolean rule23Priority(Valuation valuation) {
        return valuation.getPriority() > 30;
    }

    /** VALUAT_24: score >= 20. */
    boolean rule24Score(Valuation valuation) {
        return valuation.getScore() >= 20;
    }

    /** VALUAT_25: ratePercent > 2.43. */
    boolean rule25RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("2.43")) > 0;
    }

    /** VALUAT_26: limitAmount < 25000. */
    boolean rule26LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** VALUAT_27: feeAmount < 500. */
    boolean rule27FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** VALUAT_28: term > 24. */
    boolean rule28Term(Valuation valuation) {
        return valuation.getTerm() > 24;
    }

    /** VALUAT_29: amount >= 25000. */
    boolean rule29Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** VALUAT_30: attempts < 37. */
    boolean rule30Attempts(Valuation valuation) {
        return valuation.getAttempts() < 37;
    }

    /** VALUAT_31: priority >= 19. */
    boolean rule31Priority(Valuation valuation) {
        return valuation.getPriority() >= 19;
    }

    /** VALUAT_32: score > 9. */
    boolean rule32Score(Valuation valuation) {
        return valuation.getScore() > 9;
    }

    /** VALUAT_33: ratePercent < 13.45. */
    boolean rule33RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("13.45")) < 0;
    }

    /** VALUAT_34: limitAmount >= 25000. */
    boolean rule34LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** VALUAT_35: feeAmount >= 250. */
    boolean rule35FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** VALUAT_36: term < 19. */
    boolean rule36Term(Valuation valuation) {
        return valuation.getTerm() < 19;
    }

    /** VALUAT_37: amount >= 10000. */
    boolean rule37Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** VALUAT_38: attempts < 2. */
    boolean rule38Attempts(Valuation valuation) {
        return valuation.getAttempts() < 2;
    }

    /** VALUAT_39: priority < 2. */
    boolean rule39Priority(Valuation valuation) {
        return valuation.getPriority() < 2;
    }

    /** VALUAT_40: score >= 6. */
    boolean rule40Score(Valuation valuation) {
        return valuation.getScore() >= 6;
    }

    /** VALUAT_41: ratePercent > 20.0. */
    boolean rule41RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("20.0")) > 0;
    }

    /** VALUAT_42: limitAmount < 2500. */
    boolean rule42LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** VALUAT_43: feeAmount >= 10000. */
    boolean rule43FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** VALUAT_44: term >= 39. */
    boolean rule44Term(Valuation valuation) {
        return valuation.getTerm() >= 39;
    }

    /** VALUAT_45: amount >= 250. */
    boolean rule45Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** VALUAT_46: attempts > 14. */
    boolean rule46Attempts(Valuation valuation) {
        return valuation.getAttempts() > 14;
    }

    /** VALUAT_47: priority >= 33. */
    boolean rule47Priority(Valuation valuation) {
        return valuation.getPriority() >= 33;
    }

    /** VALUAT_48: score >= 23. */
    boolean rule48Score(Valuation valuation) {
        return valuation.getScore() >= 23;
    }

    /** VALUAT_49: ratePercent >= 4.95. */
    boolean rule49RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("4.95")) >= 0;
    }

    /** VALUAT_50: limitAmount > 2500. */
    boolean rule50LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** VALUAT_51: feeAmount < 250. */
    boolean rule51FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** VALUAT_52: term > 40. */
    boolean rule52Term(Valuation valuation) {
        return valuation.getTerm() > 40;
    }

    /** VALUAT_53: amount >= 500. */
    boolean rule53Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** VALUAT_54: attempts > 27. */
    boolean rule54Attempts(Valuation valuation) {
        return valuation.getAttempts() > 27;
    }

    /** VALUAT_55: priority >= 18. */
    boolean rule55Priority(Valuation valuation) {
        return valuation.getPriority() >= 18;
    }

    /** VALUAT_56: score < 32. */
    boolean rule56Score(Valuation valuation) {
        return valuation.getScore() < 32;
    }

    /** VALUAT_57: ratePercent > 5.93. */
    boolean rule57RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("5.93")) > 0;
    }

    /** VALUAT_58: limitAmount < 1000. */
    boolean rule58LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** VALUAT_59: feeAmount >= 5000. */
    boolean rule59FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** VALUAT_60: term >= 17. */
    boolean rule60Term(Valuation valuation) {
        return valuation.getTerm() >= 17;
    }

    /** VALUAT_61: amount >= 500. */
    boolean rule61Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** VALUAT_62: attempts > 24. */
    boolean rule62Attempts(Valuation valuation) {
        return valuation.getAttempts() > 24;
    }

    /** VALUAT_63: priority >= 31. */
    boolean rule63Priority(Valuation valuation) {
        return valuation.getPriority() >= 31;
    }

    /** VALUAT_64: score > 6. */
    boolean rule64Score(Valuation valuation) {
        return valuation.getScore() > 6;
    }

    /** VALUAT_65: ratePercent < 19.86. */
    boolean rule65RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("19.86")) < 0;
    }

    /** VALUAT_66: limitAmount < 5000. */
    boolean rule66LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** VALUAT_67: feeAmount < 500. */
    boolean rule67FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** VALUAT_68: term < 9. */
    boolean rule68Term(Valuation valuation) {
        return valuation.getTerm() < 9;
    }

    /** VALUAT_69: amount < 500. */
    boolean rule69Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** VALUAT_70: attempts > 28. */
    boolean rule70Attempts(Valuation valuation) {
        return valuation.getAttempts() > 28;
    }

    /** VALUAT_71: priority > 18. */
    boolean rule71Priority(Valuation valuation) {
        return valuation.getPriority() > 18;
    }

    /** VALUAT_72: score > 30. */
    boolean rule72Score(Valuation valuation) {
        return valuation.getScore() > 30;
    }

    /** VALUAT_73: ratePercent < 15.0. */
    boolean rule73RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("15.0")) < 0;
    }

    /** VALUAT_74: limitAmount > 1000. */
    boolean rule74LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** VALUAT_75: feeAmount >= 10000. */
    boolean rule75FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** VALUAT_76: term > 35. */
    boolean rule76Term(Valuation valuation) {
        return valuation.getTerm() > 35;
    }

    /** VALUAT_77: amount >= 2500. */
    boolean rule77Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** VALUAT_78: attempts < 28. */
    boolean rule78Attempts(Valuation valuation) {
        return valuation.getAttempts() < 28;
    }

    /** VALUAT_79: priority < 11. */
    boolean rule79Priority(Valuation valuation) {
        return valuation.getPriority() < 11;
    }

    /** VALUAT_80: score > 4. */
    boolean rule80Score(Valuation valuation) {
        return valuation.getScore() > 4;
    }

    /** VALUAT_81: ratePercent > 6.59. */
    boolean rule81RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("6.59")) > 0;
    }

    /** VALUAT_82: limitAmount < 250. */
    boolean rule82LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** VALUAT_83: feeAmount < 5000. */
    boolean rule83FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** VALUAT_84: term > 38. */
    boolean rule84Term(Valuation valuation) {
        return valuation.getTerm() > 38;
    }

    /** VALUAT_85: amount > 25000. */
    boolean rule85Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** VALUAT_86: attempts > 26. */
    boolean rule86Attempts(Valuation valuation) {
        return valuation.getAttempts() > 26;
    }

    /** VALUAT_87: priority >= 33. */
    boolean rule87Priority(Valuation valuation) {
        return valuation.getPriority() >= 33;
    }

    /** VALUAT_88: score < 11. */
    boolean rule88Score(Valuation valuation) {
        return valuation.getScore() < 11;
    }

    /** VALUAT_89: ratePercent > 14.65. */
    boolean rule89RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("14.65")) > 0;
    }

    /** VALUAT_90: limitAmount >= 250. */
    boolean rule90LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** VALUAT_91: feeAmount >= 1000. */
    boolean rule91FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** VALUAT_92: term > 23. */
    boolean rule92Term(Valuation valuation) {
        return valuation.getTerm() > 23;
    }

    /** VALUAT_93: amount < 5000. */
    boolean rule93Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** VALUAT_94: attempts >= 12. */
    boolean rule94Attempts(Valuation valuation) {
        return valuation.getAttempts() >= 12;
    }

    /** VALUAT_95: priority < 31. */
    boolean rule95Priority(Valuation valuation) {
        return valuation.getPriority() < 31;
    }

    /** VALUAT_96: score >= 8. */
    boolean rule96Score(Valuation valuation) {
        return valuation.getScore() >= 8;
    }

    /** VALUAT_97: ratePercent >= 18.81. */
    boolean rule97RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("18.81")) >= 0;
    }

    /** VALUAT_98: limitAmount >= 2500. */
    boolean rule98LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }
}

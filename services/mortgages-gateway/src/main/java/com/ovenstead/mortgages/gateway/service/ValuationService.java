package com.ovenstead.mortgages.gateway.service;

import com.ovenstead.mortgages.gateway.domain.Valuation;
import com.ovenstead.mortgages.gateway.repository.ValuationRepository;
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
        if (rule2Score(valuation)) {
            problems.add("VALUAT_02");
        }
        if (rule3Term(valuation)) {
            problems.add("VALUAT_03");
        }
        if (rule4FeeAmount(valuation)) {
            problems.add("VALUAT_04");
        }
        if (rule5Priority(valuation)) {
            problems.add("VALUAT_05");
        }
        if (rule6Amount(valuation)) {
            problems.add("VALUAT_06");
        }
        if (rule7Attempts(valuation)) {
            problems.add("VALUAT_07");
        }
        if (rule8LimitAmount(valuation)) {
            problems.add("VALUAT_08");
        }
        if (rule9RatePercent(valuation)) {
            problems.add("VALUAT_09");
        }
        if (rule10Score(valuation)) {
            problems.add("VALUAT_10");
        }
        if (rule11Term(valuation)) {
            problems.add("VALUAT_11");
        }
        if (rule12FeeAmount(valuation)) {
            problems.add("VALUAT_12");
        }
        if (rule13Priority(valuation)) {
            problems.add("VALUAT_13");
        }
        if (rule14Amount(valuation)) {
            problems.add("VALUAT_14");
        }
        if (rule15Attempts(valuation)) {
            problems.add("VALUAT_15");
        }
        if (rule16LimitAmount(valuation)) {
            problems.add("VALUAT_16");
        }
        if (rule17RatePercent(valuation)) {
            problems.add("VALUAT_17");
        }
        if (rule18Score(valuation)) {
            problems.add("VALUAT_18");
        }
        if (rule19Term(valuation)) {
            problems.add("VALUAT_19");
        }
        if (rule20FeeAmount(valuation)) {
            problems.add("VALUAT_20");
        }
        if (rule21Priority(valuation)) {
            problems.add("VALUAT_21");
        }
        if (rule22Amount(valuation)) {
            problems.add("VALUAT_22");
        }
        if (rule23Attempts(valuation)) {
            problems.add("VALUAT_23");
        }
        if (rule24LimitAmount(valuation)) {
            problems.add("VALUAT_24");
        }
        if (rule25RatePercent(valuation)) {
            problems.add("VALUAT_25");
        }
        if (rule26Score(valuation)) {
            problems.add("VALUAT_26");
        }
        if (rule27Term(valuation)) {
            problems.add("VALUAT_27");
        }
        if (rule28FeeAmount(valuation)) {
            problems.add("VALUAT_28");
        }
        if (rule29Priority(valuation)) {
            problems.add("VALUAT_29");
        }
        if (rule30Amount(valuation)) {
            problems.add("VALUAT_30");
        }
        if (rule31Attempts(valuation)) {
            problems.add("VALUAT_31");
        }
        if (rule32LimitAmount(valuation)) {
            problems.add("VALUAT_32");
        }
        if (rule33RatePercent(valuation)) {
            problems.add("VALUAT_33");
        }
        if (rule34Score(valuation)) {
            problems.add("VALUAT_34");
        }
        if (rule35Term(valuation)) {
            problems.add("VALUAT_35");
        }
        if (rule36FeeAmount(valuation)) {
            problems.add("VALUAT_36");
        }
        if (rule37Priority(valuation)) {
            problems.add("VALUAT_37");
        }
        if (rule38Amount(valuation)) {
            problems.add("VALUAT_38");
        }
        if (rule39Attempts(valuation)) {
            problems.add("VALUAT_39");
        }
        if (rule40LimitAmount(valuation)) {
            problems.add("VALUAT_40");
        }
        if (rule41RatePercent(valuation)) {
            problems.add("VALUAT_41");
        }
        if (rule42Score(valuation)) {
            problems.add("VALUAT_42");
        }
        if (rule43Term(valuation)) {
            problems.add("VALUAT_43");
        }
        if (rule44FeeAmount(valuation)) {
            problems.add("VALUAT_44");
        }
        if (rule45Priority(valuation)) {
            problems.add("VALUAT_45");
        }
        if (rule46Amount(valuation)) {
            problems.add("VALUAT_46");
        }
        if (rule47Attempts(valuation)) {
            problems.add("VALUAT_47");
        }
        if (rule48LimitAmount(valuation)) {
            problems.add("VALUAT_48");
        }
        if (rule49RatePercent(valuation)) {
            problems.add("VALUAT_49");
        }
        if (rule50Score(valuation)) {
            problems.add("VALUAT_50");
        }
        if (rule51Term(valuation)) {
            problems.add("VALUAT_51");
        }
        if (rule52FeeAmount(valuation)) {
            problems.add("VALUAT_52");
        }
        if (rule53Priority(valuation)) {
            problems.add("VALUAT_53");
        }
        if (rule54Amount(valuation)) {
            problems.add("VALUAT_54");
        }
        if (rule55Attempts(valuation)) {
            problems.add("VALUAT_55");
        }
        if (rule56LimitAmount(valuation)) {
            problems.add("VALUAT_56");
        }
        if (rule57RatePercent(valuation)) {
            problems.add("VALUAT_57");
        }
        if (rule58Score(valuation)) {
            problems.add("VALUAT_58");
        }
        if (rule59Term(valuation)) {
            problems.add("VALUAT_59");
        }
        if (rule60FeeAmount(valuation)) {
            problems.add("VALUAT_60");
        }
        if (rule61Priority(valuation)) {
            problems.add("VALUAT_61");
        }
        if (rule62Amount(valuation)) {
            problems.add("VALUAT_62");
        }
        if (rule63Attempts(valuation)) {
            problems.add("VALUAT_63");
        }
        if (rule64LimitAmount(valuation)) {
            problems.add("VALUAT_64");
        }
        if (rule65RatePercent(valuation)) {
            problems.add("VALUAT_65");
        }
        if (rule66Score(valuation)) {
            problems.add("VALUAT_66");
        }
        if (rule67Term(valuation)) {
            problems.add("VALUAT_67");
        }
        if (rule68FeeAmount(valuation)) {
            problems.add("VALUAT_68");
        }
        if (rule69Priority(valuation)) {
            problems.add("VALUAT_69");
        }
        if (rule70Amount(valuation)) {
            problems.add("VALUAT_70");
        }
        if (rule71Attempts(valuation)) {
            problems.add("VALUAT_71");
        }
        if (rule72LimitAmount(valuation)) {
            problems.add("VALUAT_72");
        }
        if (rule73RatePercent(valuation)) {
            problems.add("VALUAT_73");
        }
        if (rule74Score(valuation)) {
            problems.add("VALUAT_74");
        }
        if (rule75Term(valuation)) {
            problems.add("VALUAT_75");
        }
        if (rule76FeeAmount(valuation)) {
            problems.add("VALUAT_76");
        }
        if (rule77Priority(valuation)) {
            problems.add("VALUAT_77");
        }
        if (rule78Amount(valuation)) {
            problems.add("VALUAT_78");
        }
        if (rule79Attempts(valuation)) {
            problems.add("VALUAT_79");
        }
        if (rule80LimitAmount(valuation)) {
            problems.add("VALUAT_80");
        }
        if (rule81RatePercent(valuation)) {
            problems.add("VALUAT_81");
        }
        if (rule82Score(valuation)) {
            problems.add("VALUAT_82");
        }
        if (rule83Term(valuation)) {
            problems.add("VALUAT_83");
        }
        if (rule84FeeAmount(valuation)) {
            problems.add("VALUAT_84");
        }
        if (rule85Priority(valuation)) {
            problems.add("VALUAT_85");
        }
        if (rule86Amount(valuation)) {
            problems.add("VALUAT_86");
        }
        if (rule87Attempts(valuation)) {
            problems.add("VALUAT_87");
        }
        if (rule88LimitAmount(valuation)) {
            problems.add("VALUAT_88");
        }
        if (rule89RatePercent(valuation)) {
            problems.add("VALUAT_89");
        }
        if (rule90Score(valuation)) {
            problems.add("VALUAT_90");
        }
        if (rule91Term(valuation)) {
            problems.add("VALUAT_91");
        }
        if (rule92FeeAmount(valuation)) {
            problems.add("VALUAT_92");
        }
        if (rule93Priority(valuation)) {
            problems.add("VALUAT_93");
        }
        if (rule94Amount(valuation)) {
            problems.add("VALUAT_94");
        }
        if (rule95Attempts(valuation)) {
            problems.add("VALUAT_95");
        }
        if (rule96LimitAmount(valuation)) {
            problems.add("VALUAT_96");
        }
        if (rule97RatePercent(valuation)) {
            problems.add("VALUAT_97");
        }
        if (rule98Score(valuation)) {
            problems.add("VALUAT_98");
        }
        return problems;
    }

    /** VALUAT_01: ratePercent < 27.95. */
    boolean rule1RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("27.95")) < 0;
    }

    /** VALUAT_02: score < 17. */
    boolean rule2Score(Valuation valuation) {
        return valuation.getScore() < 17;
    }

    /** VALUAT_03: term >= 16. */
    boolean rule3Term(Valuation valuation) {
        return valuation.getTerm() >= 16;
    }

    /** VALUAT_04: feeAmount >= 2500. */
    boolean rule4FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** VALUAT_05: priority > 37. */
    boolean rule5Priority(Valuation valuation) {
        return valuation.getPriority() > 37;
    }

    /** VALUAT_06: amount >= 250. */
    boolean rule6Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** VALUAT_07: attempts < 35. */
    boolean rule7Attempts(Valuation valuation) {
        return valuation.getAttempts() < 35;
    }

    /** VALUAT_08: limitAmount >= 2500. */
    boolean rule8LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** VALUAT_09: ratePercent < 22.99. */
    boolean rule9RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("22.99")) < 0;
    }

    /** VALUAT_10: score > 2. */
    boolean rule10Score(Valuation valuation) {
        return valuation.getScore() > 2;
    }

    /** VALUAT_11: term >= 25. */
    boolean rule11Term(Valuation valuation) {
        return valuation.getTerm() >= 25;
    }

    /** VALUAT_12: feeAmount > 25000. */
    boolean rule12FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** VALUAT_13: priority > 27. */
    boolean rule13Priority(Valuation valuation) {
        return valuation.getPriority() > 27;
    }

    /** VALUAT_14: amount >= 500. */
    boolean rule14Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** VALUAT_15: attempts > 8. */
    boolean rule15Attempts(Valuation valuation) {
        return valuation.getAttempts() > 8;
    }

    /** VALUAT_16: limitAmount > 25000. */
    boolean rule16LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** VALUAT_17: ratePercent > 16.39. */
    boolean rule17RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("16.39")) > 0;
    }

    /** VALUAT_18: score < 23. */
    boolean rule18Score(Valuation valuation) {
        return valuation.getScore() < 23;
    }

    /** VALUAT_19: term >= 8. */
    boolean rule19Term(Valuation valuation) {
        return valuation.getTerm() >= 8;
    }

    /** VALUAT_20: feeAmount > 1000. */
    boolean rule20FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** VALUAT_21: priority > 13. */
    boolean rule21Priority(Valuation valuation) {
        return valuation.getPriority() > 13;
    }

    /** VALUAT_22: amount > 2500. */
    boolean rule22Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** VALUAT_23: attempts >= 8. */
    boolean rule23Attempts(Valuation valuation) {
        return valuation.getAttempts() >= 8;
    }

    /** VALUAT_24: limitAmount < 10000. */
    boolean rule24LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** VALUAT_25: ratePercent >= 28.85. */
    boolean rule25RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("28.85")) >= 0;
    }

    /** VALUAT_26: score < 3. */
    boolean rule26Score(Valuation valuation) {
        return valuation.getScore() < 3;
    }

    /** VALUAT_27: term >= 28. */
    boolean rule27Term(Valuation valuation) {
        return valuation.getTerm() >= 28;
    }

    /** VALUAT_28: feeAmount > 10000. */
    boolean rule28FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** VALUAT_29: priority > 33. */
    boolean rule29Priority(Valuation valuation) {
        return valuation.getPriority() > 33;
    }

    /** VALUAT_30: amount < 250. */
    boolean rule30Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** VALUAT_31: attempts > 33. */
    boolean rule31Attempts(Valuation valuation) {
        return valuation.getAttempts() > 33;
    }

    /** VALUAT_32: limitAmount > 500. */
    boolean rule32LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** VALUAT_33: ratePercent > 8.76. */
    boolean rule33RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("8.76")) > 0;
    }

    /** VALUAT_34: score < 2. */
    boolean rule34Score(Valuation valuation) {
        return valuation.getScore() < 2;
    }

    /** VALUAT_35: term > 39. */
    boolean rule35Term(Valuation valuation) {
        return valuation.getTerm() > 39;
    }

    /** VALUAT_36: feeAmount < 25000. */
    boolean rule36FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** VALUAT_37: priority > 12. */
    boolean rule37Priority(Valuation valuation) {
        return valuation.getPriority() > 12;
    }

    /** VALUAT_38: amount > 500. */
    boolean rule38Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** VALUAT_39: attempts < 19. */
    boolean rule39Attempts(Valuation valuation) {
        return valuation.getAttempts() < 19;
    }

    /** VALUAT_40: limitAmount < 25000. */
    boolean rule40LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** VALUAT_41: ratePercent < 3.38. */
    boolean rule41RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("3.38")) < 0;
    }

    /** VALUAT_42: score > 18. */
    boolean rule42Score(Valuation valuation) {
        return valuation.getScore() > 18;
    }

    /** VALUAT_43: term < 34. */
    boolean rule43Term(Valuation valuation) {
        return valuation.getTerm() < 34;
    }

    /** VALUAT_44: feeAmount > 500. */
    boolean rule44FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** VALUAT_45: priority > 25. */
    boolean rule45Priority(Valuation valuation) {
        return valuation.getPriority() > 25;
    }

    /** VALUAT_46: amount > 25000. */
    boolean rule46Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** VALUAT_47: attempts < 39. */
    boolean rule47Attempts(Valuation valuation) {
        return valuation.getAttempts() < 39;
    }

    /** VALUAT_48: limitAmount < 25000. */
    boolean rule48LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** VALUAT_49: ratePercent < 6.26. */
    boolean rule49RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("6.26")) < 0;
    }

    /** VALUAT_50: score < 9. */
    boolean rule50Score(Valuation valuation) {
        return valuation.getScore() < 9;
    }

    /** VALUAT_51: term >= 5. */
    boolean rule51Term(Valuation valuation) {
        return valuation.getTerm() >= 5;
    }

    /** VALUAT_52: feeAmount < 5000. */
    boolean rule52FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** VALUAT_53: priority >= 18. */
    boolean rule53Priority(Valuation valuation) {
        return valuation.getPriority() >= 18;
    }

    /** VALUAT_54: amount < 1000. */
    boolean rule54Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** VALUAT_55: attempts >= 22. */
    boolean rule55Attempts(Valuation valuation) {
        return valuation.getAttempts() >= 22;
    }

    /** VALUAT_56: limitAmount >= 5000. */
    boolean rule56LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** VALUAT_57: ratePercent < 10.61. */
    boolean rule57RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("10.61")) < 0;
    }

    /** VALUAT_58: score >= 13. */
    boolean rule58Score(Valuation valuation) {
        return valuation.getScore() >= 13;
    }

    /** VALUAT_59: term > 23. */
    boolean rule59Term(Valuation valuation) {
        return valuation.getTerm() > 23;
    }

    /** VALUAT_60: feeAmount > 500. */
    boolean rule60FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** VALUAT_61: priority < 17. */
    boolean rule61Priority(Valuation valuation) {
        return valuation.getPriority() < 17;
    }

    /** VALUAT_62: amount >= 2500. */
    boolean rule62Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** VALUAT_63: attempts > 34. */
    boolean rule63Attempts(Valuation valuation) {
        return valuation.getAttempts() > 34;
    }

    /** VALUAT_64: limitAmount < 1000. */
    boolean rule64LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** VALUAT_65: ratePercent >= 18.87. */
    boolean rule65RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("18.87")) >= 0;
    }

    /** VALUAT_66: score < 29. */
    boolean rule66Score(Valuation valuation) {
        return valuation.getScore() < 29;
    }

    /** VALUAT_67: term >= 18. */
    boolean rule67Term(Valuation valuation) {
        return valuation.getTerm() >= 18;
    }

    /** VALUAT_68: feeAmount >= 500. */
    boolean rule68FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** VALUAT_69: priority < 16. */
    boolean rule69Priority(Valuation valuation) {
        return valuation.getPriority() < 16;
    }

    /** VALUAT_70: amount > 25000. */
    boolean rule70Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** VALUAT_71: attempts > 31. */
    boolean rule71Attempts(Valuation valuation) {
        return valuation.getAttempts() > 31;
    }

    /** VALUAT_72: limitAmount >= 500. */
    boolean rule72LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** VALUAT_73: ratePercent >= 14.22. */
    boolean rule73RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("14.22")) >= 0;
    }

    /** VALUAT_74: score >= 13. */
    boolean rule74Score(Valuation valuation) {
        return valuation.getScore() >= 13;
    }

    /** VALUAT_75: term > 15. */
    boolean rule75Term(Valuation valuation) {
        return valuation.getTerm() > 15;
    }

    /** VALUAT_76: feeAmount >= 250. */
    boolean rule76FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** VALUAT_77: priority > 34. */
    boolean rule77Priority(Valuation valuation) {
        return valuation.getPriority() > 34;
    }

    /** VALUAT_78: amount < 1000. */
    boolean rule78Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** VALUAT_79: attempts >= 18. */
    boolean rule79Attempts(Valuation valuation) {
        return valuation.getAttempts() >= 18;
    }

    /** VALUAT_80: limitAmount > 250. */
    boolean rule80LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** VALUAT_81: ratePercent >= 16.67. */
    boolean rule81RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("16.67")) >= 0;
    }

    /** VALUAT_82: score < 40. */
    boolean rule82Score(Valuation valuation) {
        return valuation.getScore() < 40;
    }

    /** VALUAT_83: term < 5. */
    boolean rule83Term(Valuation valuation) {
        return valuation.getTerm() < 5;
    }

    /** VALUAT_84: feeAmount > 1000. */
    boolean rule84FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** VALUAT_85: priority < 20. */
    boolean rule85Priority(Valuation valuation) {
        return valuation.getPriority() < 20;
    }

    /** VALUAT_86: amount < 25000. */
    boolean rule86Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** VALUAT_87: attempts > 36. */
    boolean rule87Attempts(Valuation valuation) {
        return valuation.getAttempts() > 36;
    }

    /** VALUAT_88: limitAmount < 500. */
    boolean rule88LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** VALUAT_89: ratePercent < 13.76. */
    boolean rule89RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("13.76")) < 0;
    }

    /** VALUAT_90: score < 39. */
    boolean rule90Score(Valuation valuation) {
        return valuation.getScore() < 39;
    }

    /** VALUAT_91: term < 12. */
    boolean rule91Term(Valuation valuation) {
        return valuation.getTerm() < 12;
    }

    /** VALUAT_92: feeAmount >= 2500. */
    boolean rule92FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("2500")) >= 0;
    }

    /** VALUAT_93: priority >= 2. */
    boolean rule93Priority(Valuation valuation) {
        return valuation.getPriority() >= 2;
    }

    /** VALUAT_94: amount < 250. */
    boolean rule94Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** VALUAT_95: attempts > 30. */
    boolean rule95Attempts(Valuation valuation) {
        return valuation.getAttempts() > 30;
    }

    /** VALUAT_96: limitAmount < 1000. */
    boolean rule96LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** VALUAT_97: ratePercent >= 8.17. */
    boolean rule97RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("8.17")) >= 0;
    }

    /** VALUAT_98: score > 11. */
    boolean rule98Score(Valuation valuation) {
        return valuation.getScore() > 11;
    }
}

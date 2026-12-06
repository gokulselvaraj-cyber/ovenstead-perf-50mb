package com.ovenstead.mortgages.rules3.service;

import com.ovenstead.mortgages.rules3.domain.Valuation;
import com.ovenstead.mortgages.rules3.repository.ValuationRepository;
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
        if (rule1Score(valuation)) {
            problems.add("VALUAT_01");
        }
        if (rule2Priority(valuation)) {
            problems.add("VALUAT_02");
        }
        if (rule3RatePercent(valuation)) {
            problems.add("VALUAT_03");
        }
        if (rule4LimitAmount(valuation)) {
            problems.add("VALUAT_04");
        }
        if (rule5Amount(valuation)) {
            problems.add("VALUAT_05");
        }
        if (rule6Term(valuation)) {
            problems.add("VALUAT_06");
        }
        if (rule7Attempts(valuation)) {
            problems.add("VALUAT_07");
        }
        if (rule8FeeAmount(valuation)) {
            problems.add("VALUAT_08");
        }
        if (rule9Score(valuation)) {
            problems.add("VALUAT_09");
        }
        if (rule10Priority(valuation)) {
            problems.add("VALUAT_10");
        }
        if (rule11RatePercent(valuation)) {
            problems.add("VALUAT_11");
        }
        if (rule12LimitAmount(valuation)) {
            problems.add("VALUAT_12");
        }
        if (rule13Amount(valuation)) {
            problems.add("VALUAT_13");
        }
        if (rule14Term(valuation)) {
            problems.add("VALUAT_14");
        }
        if (rule15Attempts(valuation)) {
            problems.add("VALUAT_15");
        }
        if (rule16FeeAmount(valuation)) {
            problems.add("VALUAT_16");
        }
        if (rule17Score(valuation)) {
            problems.add("VALUAT_17");
        }
        if (rule18Priority(valuation)) {
            problems.add("VALUAT_18");
        }
        if (rule19RatePercent(valuation)) {
            problems.add("VALUAT_19");
        }
        if (rule20LimitAmount(valuation)) {
            problems.add("VALUAT_20");
        }
        if (rule21Amount(valuation)) {
            problems.add("VALUAT_21");
        }
        if (rule22Term(valuation)) {
            problems.add("VALUAT_22");
        }
        if (rule23Attempts(valuation)) {
            problems.add("VALUAT_23");
        }
        if (rule24FeeAmount(valuation)) {
            problems.add("VALUAT_24");
        }
        if (rule25Score(valuation)) {
            problems.add("VALUAT_25");
        }
        if (rule26Priority(valuation)) {
            problems.add("VALUAT_26");
        }
        if (rule27RatePercent(valuation)) {
            problems.add("VALUAT_27");
        }
        if (rule28LimitAmount(valuation)) {
            problems.add("VALUAT_28");
        }
        if (rule29Amount(valuation)) {
            problems.add("VALUAT_29");
        }
        if (rule30Term(valuation)) {
            problems.add("VALUAT_30");
        }
        if (rule31Attempts(valuation)) {
            problems.add("VALUAT_31");
        }
        if (rule32FeeAmount(valuation)) {
            problems.add("VALUAT_32");
        }
        if (rule33Score(valuation)) {
            problems.add("VALUAT_33");
        }
        if (rule34Priority(valuation)) {
            problems.add("VALUAT_34");
        }
        if (rule35RatePercent(valuation)) {
            problems.add("VALUAT_35");
        }
        if (rule36LimitAmount(valuation)) {
            problems.add("VALUAT_36");
        }
        if (rule37Amount(valuation)) {
            problems.add("VALUAT_37");
        }
        if (rule38Term(valuation)) {
            problems.add("VALUAT_38");
        }
        if (rule39Attempts(valuation)) {
            problems.add("VALUAT_39");
        }
        if (rule40FeeAmount(valuation)) {
            problems.add("VALUAT_40");
        }
        if (rule41Score(valuation)) {
            problems.add("VALUAT_41");
        }
        if (rule42Priority(valuation)) {
            problems.add("VALUAT_42");
        }
        if (rule43RatePercent(valuation)) {
            problems.add("VALUAT_43");
        }
        if (rule44LimitAmount(valuation)) {
            problems.add("VALUAT_44");
        }
        if (rule45Amount(valuation)) {
            problems.add("VALUAT_45");
        }
        if (rule46Term(valuation)) {
            problems.add("VALUAT_46");
        }
        if (rule47Attempts(valuation)) {
            problems.add("VALUAT_47");
        }
        if (rule48FeeAmount(valuation)) {
            problems.add("VALUAT_48");
        }
        if (rule49Score(valuation)) {
            problems.add("VALUAT_49");
        }
        if (rule50Priority(valuation)) {
            problems.add("VALUAT_50");
        }
        if (rule51RatePercent(valuation)) {
            problems.add("VALUAT_51");
        }
        if (rule52LimitAmount(valuation)) {
            problems.add("VALUAT_52");
        }
        if (rule53Amount(valuation)) {
            problems.add("VALUAT_53");
        }
        if (rule54Term(valuation)) {
            problems.add("VALUAT_54");
        }
        if (rule55Attempts(valuation)) {
            problems.add("VALUAT_55");
        }
        if (rule56FeeAmount(valuation)) {
            problems.add("VALUAT_56");
        }
        if (rule57Score(valuation)) {
            problems.add("VALUAT_57");
        }
        if (rule58Priority(valuation)) {
            problems.add("VALUAT_58");
        }
        if (rule59RatePercent(valuation)) {
            problems.add("VALUAT_59");
        }
        if (rule60LimitAmount(valuation)) {
            problems.add("VALUAT_60");
        }
        if (rule61Amount(valuation)) {
            problems.add("VALUAT_61");
        }
        if (rule62Term(valuation)) {
            problems.add("VALUAT_62");
        }
        if (rule63Attempts(valuation)) {
            problems.add("VALUAT_63");
        }
        if (rule64FeeAmount(valuation)) {
            problems.add("VALUAT_64");
        }
        if (rule65Score(valuation)) {
            problems.add("VALUAT_65");
        }
        if (rule66Priority(valuation)) {
            problems.add("VALUAT_66");
        }
        if (rule67RatePercent(valuation)) {
            problems.add("VALUAT_67");
        }
        if (rule68LimitAmount(valuation)) {
            problems.add("VALUAT_68");
        }
        if (rule69Amount(valuation)) {
            problems.add("VALUAT_69");
        }
        if (rule70Term(valuation)) {
            problems.add("VALUAT_70");
        }
        if (rule71Attempts(valuation)) {
            problems.add("VALUAT_71");
        }
        if (rule72FeeAmount(valuation)) {
            problems.add("VALUAT_72");
        }
        if (rule73Score(valuation)) {
            problems.add("VALUAT_73");
        }
        if (rule74Priority(valuation)) {
            problems.add("VALUAT_74");
        }
        if (rule75RatePercent(valuation)) {
            problems.add("VALUAT_75");
        }
        if (rule76LimitAmount(valuation)) {
            problems.add("VALUAT_76");
        }
        if (rule77Amount(valuation)) {
            problems.add("VALUAT_77");
        }
        if (rule78Term(valuation)) {
            problems.add("VALUAT_78");
        }
        if (rule79Attempts(valuation)) {
            problems.add("VALUAT_79");
        }
        if (rule80FeeAmount(valuation)) {
            problems.add("VALUAT_80");
        }
        if (rule81Score(valuation)) {
            problems.add("VALUAT_81");
        }
        if (rule82Priority(valuation)) {
            problems.add("VALUAT_82");
        }
        if (rule83RatePercent(valuation)) {
            problems.add("VALUAT_83");
        }
        if (rule84LimitAmount(valuation)) {
            problems.add("VALUAT_84");
        }
        if (rule85Amount(valuation)) {
            problems.add("VALUAT_85");
        }
        if (rule86Term(valuation)) {
            problems.add("VALUAT_86");
        }
        if (rule87Attempts(valuation)) {
            problems.add("VALUAT_87");
        }
        if (rule88FeeAmount(valuation)) {
            problems.add("VALUAT_88");
        }
        if (rule89Score(valuation)) {
            problems.add("VALUAT_89");
        }
        if (rule90Priority(valuation)) {
            problems.add("VALUAT_90");
        }
        if (rule91RatePercent(valuation)) {
            problems.add("VALUAT_91");
        }
        if (rule92LimitAmount(valuation)) {
            problems.add("VALUAT_92");
        }
        if (rule93Amount(valuation)) {
            problems.add("VALUAT_93");
        }
        if (rule94Term(valuation)) {
            problems.add("VALUAT_94");
        }
        if (rule95Attempts(valuation)) {
            problems.add("VALUAT_95");
        }
        if (rule96FeeAmount(valuation)) {
            problems.add("VALUAT_96");
        }
        if (rule97Score(valuation)) {
            problems.add("VALUAT_97");
        }
        return problems;
    }

    /** VALUAT_01: score >= 25. */
    boolean rule1Score(Valuation valuation) {
        return valuation.getScore() >= 25;
    }

    /** VALUAT_02: priority >= 18. */
    boolean rule2Priority(Valuation valuation) {
        return valuation.getPriority() >= 18;
    }

    /** VALUAT_03: ratePercent < 14.35. */
    boolean rule3RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("14.35")) < 0;
    }

    /** VALUAT_04: limitAmount > 2500. */
    boolean rule4LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** VALUAT_05: amount < 250. */
    boolean rule5Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** VALUAT_06: term >= 14. */
    boolean rule6Term(Valuation valuation) {
        return valuation.getTerm() >= 14;
    }

    /** VALUAT_07: attempts < 34. */
    boolean rule7Attempts(Valuation valuation) {
        return valuation.getAttempts() < 34;
    }

    /** VALUAT_08: feeAmount > 2500. */
    boolean rule8FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** VALUAT_09: score > 37. */
    boolean rule9Score(Valuation valuation) {
        return valuation.getScore() > 37;
    }

    /** VALUAT_10: priority > 10. */
    boolean rule10Priority(Valuation valuation) {
        return valuation.getPriority() > 10;
    }

    /** VALUAT_11: ratePercent >= 23.87. */
    boolean rule11RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("23.87")) >= 0;
    }

    /** VALUAT_12: limitAmount > 500. */
    boolean rule12LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** VALUAT_13: amount < 5000. */
    boolean rule13Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** VALUAT_14: term >= 11. */
    boolean rule14Term(Valuation valuation) {
        return valuation.getTerm() >= 11;
    }

    /** VALUAT_15: attempts > 7. */
    boolean rule15Attempts(Valuation valuation) {
        return valuation.getAttempts() > 7;
    }

    /** VALUAT_16: feeAmount < 1000. */
    boolean rule16FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** VALUAT_17: score < 13. */
    boolean rule17Score(Valuation valuation) {
        return valuation.getScore() < 13;
    }

    /** VALUAT_18: priority >= 13. */
    boolean rule18Priority(Valuation valuation) {
        return valuation.getPriority() >= 13;
    }

    /** VALUAT_19: ratePercent < 0.93. */
    boolean rule19RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("0.93")) < 0;
    }

    /** VALUAT_20: limitAmount > 2500. */
    boolean rule20LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** VALUAT_21: amount > 10000. */
    boolean rule21Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** VALUAT_22: term > 27. */
    boolean rule22Term(Valuation valuation) {
        return valuation.getTerm() > 27;
    }

    /** VALUAT_23: attempts < 39. */
    boolean rule23Attempts(Valuation valuation) {
        return valuation.getAttempts() < 39;
    }

    /** VALUAT_24: feeAmount > 10000. */
    boolean rule24FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** VALUAT_25: score >= 27. */
    boolean rule25Score(Valuation valuation) {
        return valuation.getScore() >= 27;
    }

    /** VALUAT_26: priority < 34. */
    boolean rule26Priority(Valuation valuation) {
        return valuation.getPriority() < 34;
    }

    /** VALUAT_27: ratePercent >= 27.93. */
    boolean rule27RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("27.93")) >= 0;
    }

    /** VALUAT_28: limitAmount > 2500. */
    boolean rule28LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** VALUAT_29: amount >= 250. */
    boolean rule29Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** VALUAT_30: term >= 16. */
    boolean rule30Term(Valuation valuation) {
        return valuation.getTerm() >= 16;
    }

    /** VALUAT_31: attempts >= 6. */
    boolean rule31Attempts(Valuation valuation) {
        return valuation.getAttempts() >= 6;
    }

    /** VALUAT_32: feeAmount < 2500. */
    boolean rule32FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("2500")) < 0;
    }

    /** VALUAT_33: score > 3. */
    boolean rule33Score(Valuation valuation) {
        return valuation.getScore() > 3;
    }

    /** VALUAT_34: priority < 16. */
    boolean rule34Priority(Valuation valuation) {
        return valuation.getPriority() < 16;
    }

    /** VALUAT_35: ratePercent >= 11.14. */
    boolean rule35RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("11.14")) >= 0;
    }

    /** VALUAT_36: limitAmount < 10000. */
    boolean rule36LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** VALUAT_37: amount > 500. */
    boolean rule37Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("500")) > 0;
    }

    /** VALUAT_38: term >= 12. */
    boolean rule38Term(Valuation valuation) {
        return valuation.getTerm() >= 12;
    }

    /** VALUAT_39: attempts >= 28. */
    boolean rule39Attempts(Valuation valuation) {
        return valuation.getAttempts() >= 28;
    }

    /** VALUAT_40: feeAmount > 10000. */
    boolean rule40FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** VALUAT_41: score < 35. */
    boolean rule41Score(Valuation valuation) {
        return valuation.getScore() < 35;
    }

    /** VALUAT_42: priority < 29. */
    boolean rule42Priority(Valuation valuation) {
        return valuation.getPriority() < 29;
    }

    /** VALUAT_43: ratePercent >= 22.76. */
    boolean rule43RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("22.76")) >= 0;
    }

    /** VALUAT_44: limitAmount >= 10000. */
    boolean rule44LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** VALUAT_45: amount >= 10000. */
    boolean rule45Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** VALUAT_46: term > 20. */
    boolean rule46Term(Valuation valuation) {
        return valuation.getTerm() > 20;
    }

    /** VALUAT_47: attempts > 8. */
    boolean rule47Attempts(Valuation valuation) {
        return valuation.getAttempts() > 8;
    }

    /** VALUAT_48: feeAmount > 10000. */
    boolean rule48FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** VALUAT_49: score > 8. */
    boolean rule49Score(Valuation valuation) {
        return valuation.getScore() > 8;
    }

    /** VALUAT_50: priority < 16. */
    boolean rule50Priority(Valuation valuation) {
        return valuation.getPriority() < 16;
    }

    /** VALUAT_51: ratePercent < 9.68. */
    boolean rule51RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("9.68")) < 0;
    }

    /** VALUAT_52: limitAmount < 250. */
    boolean rule52LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** VALUAT_53: amount >= 250. */
    boolean rule53Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** VALUAT_54: term > 32. */
    boolean rule54Term(Valuation valuation) {
        return valuation.getTerm() > 32;
    }

    /** VALUAT_55: attempts > 12. */
    boolean rule55Attempts(Valuation valuation) {
        return valuation.getAttempts() > 12;
    }

    /** VALUAT_56: feeAmount >= 25000. */
    boolean rule56FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** VALUAT_57: score >= 36. */
    boolean rule57Score(Valuation valuation) {
        return valuation.getScore() >= 36;
    }

    /** VALUAT_58: priority >= 39. */
    boolean rule58Priority(Valuation valuation) {
        return valuation.getPriority() >= 39;
    }

    /** VALUAT_59: ratePercent >= 7.16. */
    boolean rule59RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("7.16")) >= 0;
    }

    /** VALUAT_60: limitAmount < 500. */
    boolean rule60LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** VALUAT_61: amount < 10000. */
    boolean rule61Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** VALUAT_62: term < 27. */
    boolean rule62Term(Valuation valuation) {
        return valuation.getTerm() < 27;
    }

    /** VALUAT_63: attempts > 23. */
    boolean rule63Attempts(Valuation valuation) {
        return valuation.getAttempts() > 23;
    }

    /** VALUAT_64: feeAmount > 1000. */
    boolean rule64FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** VALUAT_65: score > 37. */
    boolean rule65Score(Valuation valuation) {
        return valuation.getScore() > 37;
    }

    /** VALUAT_66: priority < 10. */
    boolean rule66Priority(Valuation valuation) {
        return valuation.getPriority() < 10;
    }

    /** VALUAT_67: ratePercent >= 16.17. */
    boolean rule67RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("16.17")) >= 0;
    }

    /** VALUAT_68: limitAmount < 250. */
    boolean rule68LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** VALUAT_69: amount >= 500. */
    boolean rule69Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** VALUAT_70: term >= 29. */
    boolean rule70Term(Valuation valuation) {
        return valuation.getTerm() >= 29;
    }

    /** VALUAT_71: attempts > 4. */
    boolean rule71Attempts(Valuation valuation) {
        return valuation.getAttempts() > 4;
    }

    /** VALUAT_72: feeAmount > 250. */
    boolean rule72FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** VALUAT_73: score > 31. */
    boolean rule73Score(Valuation valuation) {
        return valuation.getScore() > 31;
    }

    /** VALUAT_74: priority > 18. */
    boolean rule74Priority(Valuation valuation) {
        return valuation.getPriority() > 18;
    }

    /** VALUAT_75: ratePercent < 25.38. */
    boolean rule75RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("25.38")) < 0;
    }

    /** VALUAT_76: limitAmount > 10000. */
    boolean rule76LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** VALUAT_77: amount < 1000. */
    boolean rule77Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** VALUAT_78: term >= 32. */
    boolean rule78Term(Valuation valuation) {
        return valuation.getTerm() >= 32;
    }

    /** VALUAT_79: attempts < 27. */
    boolean rule79Attempts(Valuation valuation) {
        return valuation.getAttempts() < 27;
    }

    /** VALUAT_80: feeAmount >= 250. */
    boolean rule80FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("250")) >= 0;
    }

    /** VALUAT_81: score < 25. */
    boolean rule81Score(Valuation valuation) {
        return valuation.getScore() < 25;
    }

    /** VALUAT_82: priority > 23. */
    boolean rule82Priority(Valuation valuation) {
        return valuation.getPriority() > 23;
    }

    /** VALUAT_83: ratePercent < 4.68. */
    boolean rule83RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("4.68")) < 0;
    }

    /** VALUAT_84: limitAmount < 500. */
    boolean rule84LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** VALUAT_85: amount >= 10000. */
    boolean rule85Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** VALUAT_86: term >= 17. */
    boolean rule86Term(Valuation valuation) {
        return valuation.getTerm() >= 17;
    }

    /** VALUAT_87: attempts > 21. */
    boolean rule87Attempts(Valuation valuation) {
        return valuation.getAttempts() > 21;
    }

    /** VALUAT_88: feeAmount < 250. */
    boolean rule88FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** VALUAT_89: score >= 27. */
    boolean rule89Score(Valuation valuation) {
        return valuation.getScore() >= 27;
    }

    /** VALUAT_90: priority > 20. */
    boolean rule90Priority(Valuation valuation) {
        return valuation.getPriority() > 20;
    }

    /** VALUAT_91: ratePercent > 19.58. */
    boolean rule91RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("19.58")) > 0;
    }

    /** VALUAT_92: limitAmount > 10000. */
    boolean rule92LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("10000")) > 0;
    }

    /** VALUAT_93: amount < 500. */
    boolean rule93Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** VALUAT_94: term >= 9. */
    boolean rule94Term(Valuation valuation) {
        return valuation.getTerm() >= 9;
    }

    /** VALUAT_95: attempts >= 19. */
    boolean rule95Attempts(Valuation valuation) {
        return valuation.getAttempts() >= 19;
    }

    /** VALUAT_96: feeAmount >= 25000. */
    boolean rule96FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** VALUAT_97: score < 12. */
    boolean rule97Score(Valuation valuation) {
        return valuation.getScore() < 12;
    }
}

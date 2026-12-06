package com.ovenstead.mortgages.rules2.service;

import com.ovenstead.mortgages.rules2.domain.Valuation;
import com.ovenstead.mortgages.rules2.repository.ValuationRepository;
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
        if (rule2Term(valuation)) {
            problems.add("VALUAT_02");
        }
        if (rule3RatePercent(valuation)) {
            problems.add("VALUAT_03");
        }
        if (rule4LimitAmount(valuation)) {
            problems.add("VALUAT_04");
        }
        if (rule5Priority(valuation)) {
            problems.add("VALUAT_05");
        }
        if (rule6FeeAmount(valuation)) {
            problems.add("VALUAT_06");
        }
        if (rule7Score(valuation)) {
            problems.add("VALUAT_07");
        }
        if (rule8Amount(valuation)) {
            problems.add("VALUAT_08");
        }
        if (rule9Attempts(valuation)) {
            problems.add("VALUAT_09");
        }
        if (rule10Term(valuation)) {
            problems.add("VALUAT_10");
        }
        if (rule11RatePercent(valuation)) {
            problems.add("VALUAT_11");
        }
        if (rule12LimitAmount(valuation)) {
            problems.add("VALUAT_12");
        }
        if (rule13Priority(valuation)) {
            problems.add("VALUAT_13");
        }
        if (rule14FeeAmount(valuation)) {
            problems.add("VALUAT_14");
        }
        if (rule15Score(valuation)) {
            problems.add("VALUAT_15");
        }
        if (rule16Amount(valuation)) {
            problems.add("VALUAT_16");
        }
        if (rule17Attempts(valuation)) {
            problems.add("VALUAT_17");
        }
        if (rule18Term(valuation)) {
            problems.add("VALUAT_18");
        }
        if (rule19RatePercent(valuation)) {
            problems.add("VALUAT_19");
        }
        if (rule20LimitAmount(valuation)) {
            problems.add("VALUAT_20");
        }
        if (rule21Priority(valuation)) {
            problems.add("VALUAT_21");
        }
        if (rule22FeeAmount(valuation)) {
            problems.add("VALUAT_22");
        }
        if (rule23Score(valuation)) {
            problems.add("VALUAT_23");
        }
        if (rule24Amount(valuation)) {
            problems.add("VALUAT_24");
        }
        if (rule25Attempts(valuation)) {
            problems.add("VALUAT_25");
        }
        if (rule26Term(valuation)) {
            problems.add("VALUAT_26");
        }
        if (rule27RatePercent(valuation)) {
            problems.add("VALUAT_27");
        }
        if (rule28LimitAmount(valuation)) {
            problems.add("VALUAT_28");
        }
        if (rule29Priority(valuation)) {
            problems.add("VALUAT_29");
        }
        if (rule30FeeAmount(valuation)) {
            problems.add("VALUAT_30");
        }
        if (rule31Score(valuation)) {
            problems.add("VALUAT_31");
        }
        if (rule32Amount(valuation)) {
            problems.add("VALUAT_32");
        }
        if (rule33Attempts(valuation)) {
            problems.add("VALUAT_33");
        }
        if (rule34Term(valuation)) {
            problems.add("VALUAT_34");
        }
        if (rule35RatePercent(valuation)) {
            problems.add("VALUAT_35");
        }
        if (rule36LimitAmount(valuation)) {
            problems.add("VALUAT_36");
        }
        if (rule37Priority(valuation)) {
            problems.add("VALUAT_37");
        }
        if (rule38FeeAmount(valuation)) {
            problems.add("VALUAT_38");
        }
        if (rule39Score(valuation)) {
            problems.add("VALUAT_39");
        }
        if (rule40Amount(valuation)) {
            problems.add("VALUAT_40");
        }
        if (rule41Attempts(valuation)) {
            problems.add("VALUAT_41");
        }
        if (rule42Term(valuation)) {
            problems.add("VALUAT_42");
        }
        if (rule43RatePercent(valuation)) {
            problems.add("VALUAT_43");
        }
        if (rule44LimitAmount(valuation)) {
            problems.add("VALUAT_44");
        }
        if (rule45Priority(valuation)) {
            problems.add("VALUAT_45");
        }
        if (rule46FeeAmount(valuation)) {
            problems.add("VALUAT_46");
        }
        if (rule47Score(valuation)) {
            problems.add("VALUAT_47");
        }
        if (rule48Amount(valuation)) {
            problems.add("VALUAT_48");
        }
        if (rule49Attempts(valuation)) {
            problems.add("VALUAT_49");
        }
        if (rule50Term(valuation)) {
            problems.add("VALUAT_50");
        }
        if (rule51RatePercent(valuation)) {
            problems.add("VALUAT_51");
        }
        if (rule52LimitAmount(valuation)) {
            problems.add("VALUAT_52");
        }
        if (rule53Priority(valuation)) {
            problems.add("VALUAT_53");
        }
        if (rule54FeeAmount(valuation)) {
            problems.add("VALUAT_54");
        }
        if (rule55Score(valuation)) {
            problems.add("VALUAT_55");
        }
        if (rule56Amount(valuation)) {
            problems.add("VALUAT_56");
        }
        if (rule57Attempts(valuation)) {
            problems.add("VALUAT_57");
        }
        if (rule58Term(valuation)) {
            problems.add("VALUAT_58");
        }
        if (rule59RatePercent(valuation)) {
            problems.add("VALUAT_59");
        }
        if (rule60LimitAmount(valuation)) {
            problems.add("VALUAT_60");
        }
        if (rule61Priority(valuation)) {
            problems.add("VALUAT_61");
        }
        if (rule62FeeAmount(valuation)) {
            problems.add("VALUAT_62");
        }
        if (rule63Score(valuation)) {
            problems.add("VALUAT_63");
        }
        if (rule64Amount(valuation)) {
            problems.add("VALUAT_64");
        }
        if (rule65Attempts(valuation)) {
            problems.add("VALUAT_65");
        }
        if (rule66Term(valuation)) {
            problems.add("VALUAT_66");
        }
        if (rule67RatePercent(valuation)) {
            problems.add("VALUAT_67");
        }
        if (rule68LimitAmount(valuation)) {
            problems.add("VALUAT_68");
        }
        if (rule69Priority(valuation)) {
            problems.add("VALUAT_69");
        }
        if (rule70FeeAmount(valuation)) {
            problems.add("VALUAT_70");
        }
        if (rule71Score(valuation)) {
            problems.add("VALUAT_71");
        }
        if (rule72Amount(valuation)) {
            problems.add("VALUAT_72");
        }
        if (rule73Attempts(valuation)) {
            problems.add("VALUAT_73");
        }
        if (rule74Term(valuation)) {
            problems.add("VALUAT_74");
        }
        if (rule75RatePercent(valuation)) {
            problems.add("VALUAT_75");
        }
        if (rule76LimitAmount(valuation)) {
            problems.add("VALUAT_76");
        }
        if (rule77Priority(valuation)) {
            problems.add("VALUAT_77");
        }
        if (rule78FeeAmount(valuation)) {
            problems.add("VALUAT_78");
        }
        if (rule79Score(valuation)) {
            problems.add("VALUAT_79");
        }
        if (rule80Amount(valuation)) {
            problems.add("VALUAT_80");
        }
        if (rule81Attempts(valuation)) {
            problems.add("VALUAT_81");
        }
        if (rule82Term(valuation)) {
            problems.add("VALUAT_82");
        }
        if (rule83RatePercent(valuation)) {
            problems.add("VALUAT_83");
        }
        if (rule84LimitAmount(valuation)) {
            problems.add("VALUAT_84");
        }
        if (rule85Priority(valuation)) {
            problems.add("VALUAT_85");
        }
        if (rule86FeeAmount(valuation)) {
            problems.add("VALUAT_86");
        }
        if (rule87Score(valuation)) {
            problems.add("VALUAT_87");
        }
        if (rule88Amount(valuation)) {
            problems.add("VALUAT_88");
        }
        if (rule89Attempts(valuation)) {
            problems.add("VALUAT_89");
        }
        if (rule90Term(valuation)) {
            problems.add("VALUAT_90");
        }
        if (rule91RatePercent(valuation)) {
            problems.add("VALUAT_91");
        }
        if (rule92LimitAmount(valuation)) {
            problems.add("VALUAT_92");
        }
        if (rule93Priority(valuation)) {
            problems.add("VALUAT_93");
        }
        if (rule94FeeAmount(valuation)) {
            problems.add("VALUAT_94");
        }
        if (rule95Score(valuation)) {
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

    /** VALUAT_01: attempts > 10. */
    boolean rule1Attempts(Valuation valuation) {
        return valuation.getAttempts() > 10;
    }

    /** VALUAT_02: term >= 5. */
    boolean rule2Term(Valuation valuation) {
        return valuation.getTerm() >= 5;
    }

    /** VALUAT_03: ratePercent > 6.13. */
    boolean rule3RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("6.13")) > 0;
    }

    /** VALUAT_04: limitAmount < 10000. */
    boolean rule4LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** VALUAT_05: priority > 10. */
    boolean rule5Priority(Valuation valuation) {
        return valuation.getPriority() > 10;
    }

    /** VALUAT_06: feeAmount < 10000. */
    boolean rule6FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** VALUAT_07: score < 11. */
    boolean rule7Score(Valuation valuation) {
        return valuation.getScore() < 11;
    }

    /** VALUAT_08: amount < 5000. */
    boolean rule8Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** VALUAT_09: attempts >= 13. */
    boolean rule9Attempts(Valuation valuation) {
        return valuation.getAttempts() >= 13;
    }

    /** VALUAT_10: term > 33. */
    boolean rule10Term(Valuation valuation) {
        return valuation.getTerm() > 33;
    }

    /** VALUAT_11: ratePercent > 3.67. */
    boolean rule11RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("3.67")) > 0;
    }

    /** VALUAT_12: limitAmount < 1000. */
    boolean rule12LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** VALUAT_13: priority >= 28. */
    boolean rule13Priority(Valuation valuation) {
        return valuation.getPriority() >= 28;
    }

    /** VALUAT_14: feeAmount < 250. */
    boolean rule14FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** VALUAT_15: score > 10. */
    boolean rule15Score(Valuation valuation) {
        return valuation.getScore() > 10;
    }

    /** VALUAT_16: amount >= 10000. */
    boolean rule16Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** VALUAT_17: attempts >= 16. */
    boolean rule17Attempts(Valuation valuation) {
        return valuation.getAttempts() >= 16;
    }

    /** VALUAT_18: term > 39. */
    boolean rule18Term(Valuation valuation) {
        return valuation.getTerm() > 39;
    }

    /** VALUAT_19: ratePercent > 16.26. */
    boolean rule19RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("16.26")) > 0;
    }

    /** VALUAT_20: limitAmount >= 1000. */
    boolean rule20LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("1000")) >= 0;
    }

    /** VALUAT_21: priority > 29. */
    boolean rule21Priority(Valuation valuation) {
        return valuation.getPriority() > 29;
    }

    /** VALUAT_22: feeAmount < 10000. */
    boolean rule22FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** VALUAT_23: score > 17. */
    boolean rule23Score(Valuation valuation) {
        return valuation.getScore() > 17;
    }

    /** VALUAT_24: amount < 25000. */
    boolean rule24Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** VALUAT_25: attempts < 14. */
    boolean rule25Attempts(Valuation valuation) {
        return valuation.getAttempts() < 14;
    }

    /** VALUAT_26: term < 32. */
    boolean rule26Term(Valuation valuation) {
        return valuation.getTerm() < 32;
    }

    /** VALUAT_27: ratePercent < 18.91. */
    boolean rule27RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("18.91")) < 0;
    }

    /** VALUAT_28: limitAmount < 500. */
    boolean rule28LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** VALUAT_29: priority >= 3. */
    boolean rule29Priority(Valuation valuation) {
        return valuation.getPriority() >= 3;
    }

    /** VALUAT_30: feeAmount < 250. */
    boolean rule30FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** VALUAT_31: score >= 17. */
    boolean rule31Score(Valuation valuation) {
        return valuation.getScore() >= 17;
    }

    /** VALUAT_32: amount < 10000. */
    boolean rule32Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** VALUAT_33: attempts > 13. */
    boolean rule33Attempts(Valuation valuation) {
        return valuation.getAttempts() > 13;
    }

    /** VALUAT_34: term >= 28. */
    boolean rule34Term(Valuation valuation) {
        return valuation.getTerm() >= 28;
    }

    /** VALUAT_35: ratePercent >= 16.51. */
    boolean rule35RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("16.51")) >= 0;
    }

    /** VALUAT_36: limitAmount > 1000. */
    boolean rule36LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** VALUAT_37: priority > 40. */
    boolean rule37Priority(Valuation valuation) {
        return valuation.getPriority() > 40;
    }

    /** VALUAT_38: feeAmount < 250. */
    boolean rule38FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("250")) < 0;
    }

    /** VALUAT_39: score < 17. */
    boolean rule39Score(Valuation valuation) {
        return valuation.getScore() < 17;
    }

    /** VALUAT_40: amount >= 500. */
    boolean rule40Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** VALUAT_41: attempts > 13. */
    boolean rule41Attempts(Valuation valuation) {
        return valuation.getAttempts() > 13;
    }

    /** VALUAT_42: term < 38. */
    boolean rule42Term(Valuation valuation) {
        return valuation.getTerm() < 38;
    }

    /** VALUAT_43: ratePercent >= 23.79. */
    boolean rule43RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("23.79")) >= 0;
    }

    /** VALUAT_44: limitAmount >= 500. */
    boolean rule44LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("500")) >= 0;
    }

    /** VALUAT_45: priority < 39. */
    boolean rule45Priority(Valuation valuation) {
        return valuation.getPriority() < 39;
    }

    /** VALUAT_46: feeAmount > 1000. */
    boolean rule46FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("1000")) > 0;
    }

    /** VALUAT_47: score < 31. */
    boolean rule47Score(Valuation valuation) {
        return valuation.getScore() < 31;
    }

    /** VALUAT_48: amount < 5000. */
    boolean rule48Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("5000")) < 0;
    }

    /** VALUAT_49: attempts >= 27. */
    boolean rule49Attempts(Valuation valuation) {
        return valuation.getAttempts() >= 27;
    }

    /** VALUAT_50: term >= 3. */
    boolean rule50Term(Valuation valuation) {
        return valuation.getTerm() >= 3;
    }

    /** VALUAT_51: ratePercent < 20.37. */
    boolean rule51RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("20.37")) < 0;
    }

    /** VALUAT_52: limitAmount < 500. */
    boolean rule52LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("500")) < 0;
    }

    /** VALUAT_53: priority > 13. */
    boolean rule53Priority(Valuation valuation) {
        return valuation.getPriority() > 13;
    }

    /** VALUAT_54: feeAmount >= 5000. */
    boolean rule54FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** VALUAT_55: score < 26. */
    boolean rule55Score(Valuation valuation) {
        return valuation.getScore() < 26;
    }

    /** VALUAT_56: amount > 250. */
    boolean rule56Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("250")) > 0;
    }

    /** VALUAT_57: attempts > 21. */
    boolean rule57Attempts(Valuation valuation) {
        return valuation.getAttempts() > 21;
    }

    /** VALUAT_58: term > 22. */
    boolean rule58Term(Valuation valuation) {
        return valuation.getTerm() > 22;
    }

    /** VALUAT_59: ratePercent > 16.17. */
    boolean rule59RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("16.17")) > 0;
    }

    /** VALUAT_60: limitAmount >= 25000. */
    boolean rule60LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** VALUAT_61: priority < 39. */
    boolean rule61Priority(Valuation valuation) {
        return valuation.getPriority() < 39;
    }

    /** VALUAT_62: feeAmount < 1000. */
    boolean rule62FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** VALUAT_63: score >= 21. */
    boolean rule63Score(Valuation valuation) {
        return valuation.getScore() >= 21;
    }

    /** VALUAT_64: amount >= 5000. */
    boolean rule64Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("5000")) >= 0;
    }

    /** VALUAT_65: attempts < 3. */
    boolean rule65Attempts(Valuation valuation) {
        return valuation.getAttempts() < 3;
    }

    /** VALUAT_66: term < 18. */
    boolean rule66Term(Valuation valuation) {
        return valuation.getTerm() < 18;
    }

    /** VALUAT_67: ratePercent < 16.4. */
    boolean rule67RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("16.4")) < 0;
    }

    /** VALUAT_68: limitAmount < 25000. */
    boolean rule68LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("25000")) < 0;
    }

    /** VALUAT_69: priority >= 19. */
    boolean rule69Priority(Valuation valuation) {
        return valuation.getPriority() >= 19;
    }

    /** VALUAT_70: feeAmount < 1000. */
    boolean rule70FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("1000")) < 0;
    }

    /** VALUAT_71: score > 21. */
    boolean rule71Score(Valuation valuation) {
        return valuation.getScore() > 21;
    }

    /** VALUAT_72: amount > 25000. */
    boolean rule72Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** VALUAT_73: attempts < 15. */
    boolean rule73Attempts(Valuation valuation) {
        return valuation.getAttempts() < 15;
    }

    /** VALUAT_74: term < 13. */
    boolean rule74Term(Valuation valuation) {
        return valuation.getTerm() < 13;
    }

    /** VALUAT_75: ratePercent > 28.47. */
    boolean rule75RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("28.47")) > 0;
    }

    /** VALUAT_76: limitAmount > 5000. */
    boolean rule76LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** VALUAT_77: priority >= 13. */
    boolean rule77Priority(Valuation valuation) {
        return valuation.getPriority() >= 13;
    }

    /** VALUAT_78: feeAmount >= 25000. */
    boolean rule78FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** VALUAT_79: score > 22. */
    boolean rule79Score(Valuation valuation) {
        return valuation.getScore() > 22;
    }

    /** VALUAT_80: amount > 5000. */
    boolean rule80Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("5000")) > 0;
    }

    /** VALUAT_81: attempts > 24. */
    boolean rule81Attempts(Valuation valuation) {
        return valuation.getAttempts() > 24;
    }

    /** VALUAT_82: term > 33. */
    boolean rule82Term(Valuation valuation) {
        return valuation.getTerm() > 33;
    }

    /** VALUAT_83: ratePercent < 21.72. */
    boolean rule83RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("21.72")) < 0;
    }

    /** VALUAT_84: limitAmount < 10000. */
    boolean rule84LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** VALUAT_85: priority >= 40. */
    boolean rule85Priority(Valuation valuation) {
        return valuation.getPriority() >= 40;
    }

    /** VALUAT_86: feeAmount > 2500. */
    boolean rule86FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("2500")) > 0;
    }

    /** VALUAT_87: score < 3. */
    boolean rule87Score(Valuation valuation) {
        return valuation.getScore() < 3;
    }

    /** VALUAT_88: amount >= 25000. */
    boolean rule88Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("25000")) >= 0;
    }

    /** VALUAT_89: attempts > 39. */
    boolean rule89Attempts(Valuation valuation) {
        return valuation.getAttempts() > 39;
    }

    /** VALUAT_90: term >= 28. */
    boolean rule90Term(Valuation valuation) {
        return valuation.getTerm() >= 28;
    }

    /** VALUAT_91: ratePercent < 20.51. */
    boolean rule91RatePercent(Valuation valuation) {
        return valuation.getRatePercent() != null && valuation.getRatePercent().compareTo(new BigDecimal("20.51")) < 0;
    }

    /** VALUAT_92: limitAmount > 25000. */
    boolean rule92LimitAmount(Valuation valuation) {
        return valuation.getLimitAmount() != null && valuation.getLimitAmount().compareTo(new BigDecimal("25000")) > 0;
    }

    /** VALUAT_93: priority > 23. */
    boolean rule93Priority(Valuation valuation) {
        return valuation.getPriority() > 23;
    }

    /** VALUAT_94: feeAmount >= 10000. */
    boolean rule94FeeAmount(Valuation valuation) {
        return valuation.getFeeAmount() != null && valuation.getFeeAmount().compareTo(new BigDecimal("10000")) >= 0;
    }

    /** VALUAT_95: score > 8. */
    boolean rule95Score(Valuation valuation) {
        return valuation.getScore() > 8;
    }

    /** VALUAT_96: amount < 10000. */
    boolean rule96Amount(Valuation valuation) {
        return valuation.getAmount() != null && valuation.getAmount().compareTo(new BigDecimal("10000")) < 0;
    }

    /** VALUAT_97: attempts < 24. */
    boolean rule97Attempts(Valuation valuation) {
        return valuation.getAttempts() < 24;
    }
}
